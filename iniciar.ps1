$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot
function Require-Tool($name, $package, $url) {
    if (Get-Command $name -ErrorAction SilentlyContinue) { return }
    Write-Host "Dependencia nao encontrada: $name"
    if ((Read-Host "Autoriza iniciar a instalacao de $package? [s/N]") -notmatch '^[sS]$') { throw "Instalacao recusada." }
    if (Get-Command winget -ErrorAction SilentlyContinue) {
        winget install --id $package --exact --source winget
        if ($LASTEXITCODE -ne 0) { Write-Host "Instalacao nao concluida. Consulte $url" }
    } else { Start-Process $url }
    throw "Conclua a instalacao e abra um novo terminal antes de executar novamente."
}
Require-Tool java 'EclipseAdoptium.Temurin.17.JDK' 'https://adoptium.net/'
Require-Tool javac 'EclipseAdoptium.Temurin.17.JDK' 'https://adoptium.net/'
Require-Tool mvn 'Apache.Maven' 'https://maven.apache.org/install.html'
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
