$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot

$jpackage = Get-Command jpackage -ErrorAction SilentlyContinue
if (!$jpackage) { throw 'jpackage nao encontrado. Use o JDK 17 completo.' }

# JDK 17 usa candle.exe e light.exe do WiX 3.
if (!(Get-Command candle.exe -ErrorAction SilentlyContinue) -or !(Get-Command light.exe -ErrorAction SilentlyContinue)) {
    $locais = @()
    if ($env:WIX) { $locais += (Join-Path $env:WIX 'bin') }
    foreach ($base in @($env:ProgramFiles, ${env:ProgramFiles(x86)})) {
        if ($base) {
            $locais += @(Get-ChildItem -LiteralPath $base -Directory -Filter 'WiX Toolset v3*' -ErrorAction SilentlyContinue | ForEach-Object { Join-Path $_.FullName 'bin' })
        }
    }
    foreach ($local in $locais) {
        if ((Test-Path (Join-Path $local 'candle.exe')) -and (Test-Path (Join-Path $local 'light.exe'))) {
            $env:Path = "$local;$env:Path"
            break
        }
    }
}
if (!(Get-Command candle.exe -ErrorAction SilentlyContinue) -or !(Get-Command light.exe -ErrorAction SilentlyContinue)) {
    throw 'WiX Toolset 3 nao encontrado. Instale o WiX 3 na maquina de desenvolvimento e execute novamente.'
}

& (Join-Path $PSScriptRoot 'empacotar-windows.ps1')

$image = Join-Path $PSScriptRoot 'target/distribuicao/CarrollStudios'
$destino = Join-Path $PSScriptRoot 'target/instalador'
New-Item -ItemType Directory -Force -Path $destino | Out-Null
& $jpackage.Source --type exe --name CarrollStudios --app-image $image --dest $destino --app-version 1.1.0 --vendor 'Carroll Studios' --win-per-user-install --win-dir-chooser --win-menu --win-menu-group 'Carroll Studios' --win-shortcut --win-upgrade-uuid 'c95fdf32-1c19-4e5f-9c67-84d81704e95d'
if ($LASTEXITCODE -ne 0) { throw 'Falha ao gerar o instalador Windows.' }

Get-ChildItem -LiteralPath $destino -Filter '*.exe' | Select-Object Name, Length
Write-Host "Instalador gerado em $destino"
Write-Host 'O usuario final nao precisa instalar Java, Maven ou Git. MySQL local continua necessario.'
