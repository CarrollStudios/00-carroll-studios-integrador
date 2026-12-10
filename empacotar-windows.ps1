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
& $jpackage.Source --type app-image --name CarrollStudios --input $inputDir --dest $outputDir --main-jar $jar.Name --main-class br.com.carrollstudios.integrador.Main --app-version 1.0.0 --add-modules java.se,jdk.crypto.ec
if ($LASTEXITCODE -ne 0) { throw 'Falha no empacotamento.' }
Write-Host "Aplicativo gerado em $outputDir\CarrollStudios\CarrollStudios.exe"
Write-Host 'Esta versao de teste ainda requer MySQL local e config.properties na pasta pessoal .carrollstudios.'
