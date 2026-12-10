$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot
function Require-Tool($name, $package, $url) {
    if (Get-Command $name -ErrorAction SilentlyContinue) { return }
    Write-Host "Dependencia nao encontrada: $name"
    if ((Read-Host "Autoriza iniciar a instalacao de $package? [s/N]") -notmatch '^[sS]$') { Write-Host "Instalacao recusada."; exit 0 }
    if (Get-Command winget -ErrorAction SilentlyContinue) {
        winget install --id $package --exact --source winget
        if ($LASTEXITCODE -ne 0) { Write-Host "Instalacao nao concluida. Consulte $url" }
    } else { Start-Process $url }
    Write-Host "Conclua a instalacao e abra um novo terminal antes de executar novamente."; exit 0
}
Require-Tool java 'EclipseAdoptium.Temurin.17.JDK' 'https://adoptium.net/'
Require-Tool javac 'EclipseAdoptium.Temurin.17.JDK' 'https://adoptium.net/'
$maven = Get-Command mvn -ErrorAction SilentlyContinue
if ($maven) { $mavenPath = $maven.Source } else {
    $version = '3.9.11'
    $base = Join-Path $env:LOCALAPPDATA 'CarrollStudios\tools'
    $mavenPath = Join-Path $base "apache-maven-$version\bin\mvn.cmd"
    if (!(Test-Path $mavenPath)) {
        if ((Read-Host "Autoriza baixar Apache Maven $version para sua pasta pessoal? [s/N]") -notmatch '^[sS]
if (-not (Test-NetConnection localhost -Port 3306 -InformationLevel Quiet -WarningAction SilentlyContinue)) {
    Write-Host 'MySQL local nao respondeu na porta 3306.'
    if ((Read-Host 'Deseja abrir a pagina oficial para instalar ou configurar o MySQL? [s/N]') -match '^[sS]$') {
        Start-Process 'https://dev.mysql.com/downloads/installer/'
    }
    Write-Host 'Conclua a configuracao do servidor MySQL e execute novamente.'; exit 0
}
if (!(Test-Path config.properties) -and !(Test-Path (Join-Path $HOME '.carrollstudios/config.properties'))) {
    Copy-Item config.properties.example config.properties
    Start-Process notepad.exe -ArgumentList 'config.properties' -Wait
    Write-Host 'Confira as credenciais locais antes de continuar.'
    if ((Read-Host 'Configuracao concluida? [s/N]') -notmatch '^[sS]$') { exit 1 }
}
& $mavenPath compile org.codehaus.mojo:exec-maven-plugin:3.5.0:java '-Dexec.mainClass=br.com.carrollstudios.integrador.Main'
exit $LASTEXITCODE
) { Write-Host 'Download recusado.'; exit 0 }
        New-Item -ItemType Directory -Force -Path $base | Out-Null
        $zip = Join-Path $base "apache-maven-$version-bin.zip"
        $url = "https://archive.apache.org/dist/maven/maven-3/$version/binaries/apache-maven-$version-bin.zip"
        try {
            Invoke-WebRequest -UseBasicParsing -Uri $url -OutFile $zip
            Invoke-WebRequest -UseBasicParsing -Uri "$url.sha512" -OutFile "$zip.sha512"
            $expected = ((Get-Content "$zip.sha512" -Raw).Trim() -split '\s+')[0]
            if ($expected -notmatch '^[a-fA-F0-9]{128}
if (-not (Test-NetConnection localhost -Port 3306 -InformationLevel Quiet -WarningAction SilentlyContinue)) {
    Write-Host 'MySQL local nao respondeu na porta 3306.'
    if ((Read-Host 'Deseja abrir a pagina oficial para instalar ou configurar o MySQL? [s/N]') -match '^[sS]$') {
        Start-Process 'https://dev.mysql.com/downloads/installer/'
    }
    throw 'Conclua a configuracao do servidor MySQL e execute novamente.'
}
if (!(Test-Path config.properties) -and !(Test-Path (Join-Path $HOME '.carrollstudios/config.properties'))) {
    Copy-Item config.properties.example config.properties
    Start-Process notepad.exe -ArgumentList 'config.properties' -Wait
    Write-Host 'Confira as credenciais locais antes de continuar.'
    if ((Read-Host 'Configuracao concluida? [s/N]') -notmatch '^[sS]$') { exit 1 }
}
mvn compile org.codehaus.mojo:exec-maven-plugin:3.5.0:java '-Dexec.mainClass=br.com.carrollstudios.integrador.Main'
exit $LASTEXITCODE
 -or (Get-FileHash $zip -Algorithm SHA512).Hash -ne $expected) { throw 'Checksum SHA512 invalido.' }
            Expand-Archive -Path $zip -DestinationPath $base -Force
        } finally { Remove-Item $zip,"$zip.sha512" -ErrorAction SilentlyContinue }
    }
}
if (!(Test-Path $mavenPath)) { throw 'Maven nao encontrado apos preparacao.' }
Write-Host 'Maven disponivel.'
if (-not (Test-NetConnection localhost -Port 3306 -InformationLevel Quiet -WarningAction SilentlyContinue)) {
    Write-Host 'MySQL local nao respondeu na porta 3306.'
    if ((Read-Host 'Deseja abrir a pagina oficial para instalar ou configurar o MySQL? [s/N]') -match '^[sS]$') {
        Start-Process 'https://dev.mysql.com/downloads/installer/'
    }
    throw 'Conclua a configuracao do servidor MySQL e execute novamente.'
}
if (!(Test-Path config.properties) -and !(Test-Path (Join-Path $HOME '.carrollstudios/config.properties'))) {
    Copy-Item config.properties.example config.properties
    Start-Process notepad.exe -ArgumentList 'config.properties' -Wait
    Write-Host 'Confira as credenciais locais antes de continuar.'
    if ((Read-Host 'Configuracao concluida? [s/N]') -notmatch '^[sS]$') { exit 1 }
}
mvn compile org.codehaus.mojo:exec-maven-plugin:3.5.0:java '-Dexec.mainClass=br.com.carrollstudios.integrador.Main'
exit $LASTEXITCODE
