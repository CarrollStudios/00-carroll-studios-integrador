$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot

$maven = Get-Command mvn -ErrorAction SilentlyContinue
if ($maven) { $mavenPath = $maven.Source } else {
    $mavenPath = Join-Path $env:LOCALAPPDATA 'CarrollStudios\tools\apache-maven-3.9.11\bin\mvn.cmd'
}
if (!(Test-Path $mavenPath)) { throw 'Maven nao encontrado. Execute iniciar.ps1 primeiro.' }
$jpackage = Get-Command jpackage -ErrorAction SilentlyContinue
if (!$jpackage) { throw 'jpackage nao encontrado. Use um JDK 17 completo no PATH.' }

& $mavenPath clean package
if ($LASTEXITCODE -ne 0) { throw 'Falha na compilacao.' }

$jar = Get-Item 'target/integrador-1.0.0-SNAPSHOT-app.jar'
$inputDir = Join-Path $PSScriptRoot 'target/package-input'
$outputDir = Join-Path $PSScriptRoot 'target/distribuicao'
New-Item -ItemType Directory -Force -Path $inputDir,$outputDir | Out-Null
Copy-Item $jar.FullName $inputDir

# Converte o simbolo oficial em ICO sem depender de programas adicionais.
Add-Type -AssemblyName System.Drawing
$logo = Join-Path $PSScriptRoot 'src/main/resources/images/logo-simbolo.png'
$icone = Join-Path $PSScriptRoot 'target/CarrollStudios.ico'
$imagem = [System.Drawing.Image]::FromFile($logo)
try {
    $frames = @()
    foreach ($lado in @(16,32,48,64,128,256)) {
        $bitmap = New-Object System.Drawing.Bitmap -ArgumentList $lado,$lado
        $grafico = [System.Drawing.Graphics]::FromImage($bitmap)
        $memoria = New-Object System.IO.MemoryStream
        try {
            $grafico.Clear([System.Drawing.Color]::Transparent)
            $grafico.InterpolationMode = [System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic
            $escala = [Math]::Min($lado / $imagem.Width, $lado / $imagem.Height)
            $w = [Math]::Max(1,[int][Math]::Round($imagem.Width * $escala))
            $h = [Math]::Max(1,[int][Math]::Round($imagem.Height * $escala))
            $grafico.DrawImage($imagem,[int](($lado-$w)/2),[int](($lado-$h)/2),$w,$h)
            $bitmap.Save($memoria,[System.Drawing.Imaging.ImageFormat]::Png)
            $frames += [pscustomobject]@{ Lado = $lado; Bytes = $memoria.ToArray() }
        } finally {
            $memoria.Dispose()
            $grafico.Dispose()
            $bitmap.Dispose()
        }
    }
    $arquivo = [System.IO.File]::Create($icone)
    $writer = New-Object System.IO.BinaryWriter -ArgumentList $arquivo
    try {
        $writer.Write([uint16]0)
        $writer.Write([uint16]1)
        $writer.Write([uint16]$frames.Count)
        $offset = 6 + 16 * $frames.Count
        foreach ($frame in $frames) {
            $dim = [byte]($frame.Lado % 256)
            $writer.Write($dim)
            $writer.Write($dim)
            $writer.Write([byte]0)
            $writer.Write([byte]0)
            $writer.Write([uint16]1)
            $writer.Write([uint16]32)
            $writer.Write([uint32]$frame.Bytes.Length)
            $writer.Write([uint32]$offset)
            $offset += $frame.Bytes.Length
        }
        foreach ($frame in $frames) { $writer.Write([byte[]]$frame.Bytes) }
    } finally { $writer.Dispose() }
} finally { $imagem.Dispose() }

& $jpackage.Source --type app-image --name CarrollStudios --input $inputDir --dest $outputDir --main-jar $jar.Name --main-class br.com.carrollstudios.integrador.Main --app-version 1.1.0 --icon $icone --add-modules java.se,jdk.crypto.ec
if ($LASTEXITCODE -ne 0) { throw 'Falha no empacotamento.' }
Write-Host "Aplicativo gerado em $outputDir\CarrollStudios\CarrollStudios.exe"
Write-Host 'O aplicativo requer MySQL local. A configuracao inicial e feita pela interface grafica.'
