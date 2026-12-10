#!/usr/bin/env bash
set -eu
cd "$(dirname "$0")"
require_tool() {
  if command -v "$1" >/dev/null 2>&1; then return; fi
  printf 'Dependencia ausente: %s. Abrir instrucoes oficiais? [s/N] ' "$1"
  read -r answer
  case "$answer" in s|S)
    if command -v open >/dev/null 2>&1; then open "$2"; elif command -v xdg-open >/dev/null 2>&1; then xdg-open "$2"; else printf '%s\n' "$2"; fi;;
  esac
  exit 1
}
require_tool java https://adoptium.net/
require_tool javac https://adoptium.net/
require_tool mvn https://maven.apache.org/install.html
if ! (echo >/dev/tcp/localhost/3306) 2>/dev/null; then
  printf 'MySQL local nao respondeu. Abrir instrucoes oficiais? [s/N] '
  read -r answer
  case "$answer" in s|S)
    if command -v open >/dev/null 2>&1; then open https://dev.mysql.com/doc/refman/8.4/en/installing.html; elif command -v xdg-open >/dev/null 2>&1; then xdg-open https://dev.mysql.com/doc/refman/8.4/en/installing.html; else echo https://dev.mysql.com/doc/refman/8.4/en/installing.html; fi;;
  esac
  exit 1
fi
if [ ! -f config.properties ] && [ ! -f "$HOME/.carrollstudios/config.properties" ]; then
  (umask 077; cp config.properties.example config.properties)
  echo 'Edite config.properties com as credenciais locais e execute novamente.'
  exit 1
fi
exec mvn compile org.codehaus.mojo:exec-maven-plugin:3.5.0:java -Dexec.mainClass=br.com.carrollstudios.integrador.Main
