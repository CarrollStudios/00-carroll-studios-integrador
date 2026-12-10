#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

case "$(uname -s)" in
  Linux) plataforma=linux ;;
  Darwin) plataforma=macos ;;
  *) echo "Use empacotar-windows.ps1 no Windows."; exit 1 ;;
esac

for ferramenta in java javac jpackage mvn; do
  if ! command -v "$ferramenta" >/dev/null 2>&1; then
    echo "Dependencia ausente: $ferramenta. Instale JDK 17 completo e Maven."
    echo "https://adoptium.net/ | https://maven.apache.org/install.html"
    exit 1
  fi
done
mvn clean package
mkdir -p target/package-input target/distribuicao
jar=integrador-1.0.0-SNAPSHOT-app.jar
cp "target/$jar" target/package-input/
logo=src/main/resources/images/logo-simbolo.png

# Preserva as proporcoes e a transparencia do simbolo oficial.
java ferramentas/GerarIcone.java "$logo" target/CarrollStudios.png 1024
icone=target/CarrollStudios.png
if [ "$plataforma" = macos ]; then
  mkdir -p target/CarrollStudios.iconset
  for tamanho in 16 32 128 256 512; do
    sips -z "$tamanho" "$tamanho" "$icone" --out "target/CarrollStudios.iconset/icon_${tamanho}x${tamanho}.png" >/dev/null
    dobro=$((tamanho * 2))
    sips -z "$dobro" "$dobro" "$icone" --out "target/CarrollStudios.iconset/icon_${tamanho}x${tamanho}@2x.png" >/dev/null
  done
  iconutil -c icns target/CarrollStudios.iconset -o target/CarrollStudios.icns
  icone=target/CarrollStudios.icns
fi

jpackage --type app-image --name CarrollStudios --input target/package-input \
  --dest target/distribuicao --main-jar "$jar" \
  --main-class br.com.carrollstudios.integrador.Main --app-version 1.1.0 \
  --icon "$icone" --add-modules java.se,jdk.crypto.ec

if [ "$plataforma" = linux ]; then
  echo "Aplicativo: target/distribuicao/CarrollStudios/bin/CarrollStudios"
  # Atalho local para gerenciadores de arquivos que aceitam .desktop.
  pasta="$(cd target/distribuicao/CarrollStudios && pwd)"
  cp target/CarrollStudios.png "$pasta/CarrollStudios.png"
  # Escapa caracteres especiais de Exec no formato Desktop Entry.
  executavel="$(printf '%s' "$pasta/bin/CarrollStudios" | sed -e 's/\\/\\\\\\\\/g' -e 's/["$\x60]/\\\\&/g' -e 's/%/%%/g')"
  cat > "$pasta/CarrollStudios.desktop" <<EOF
[Desktop Entry]
Type=Application
Name=Carroll Studios
Comment=Login, agenda e jogo
Exec="$executavel"
Icon=$pasta/CarrollStudios.png
Terminal=false
Categories=Utility;Education;
EOF
  chmod +x "$pasta/CarrollStudios.desktop"
  echo "Atalho: $pasta/CarrollStudios.desktop"
  echo "Se necessario, permita a execucao no gerenciador de arquivos."

else
  echo "Aplicativo: target/distribuicao/CarrollStudios.app"
fi
echo "MySQL local continua necessario para a agenda e o progresso no banco."
