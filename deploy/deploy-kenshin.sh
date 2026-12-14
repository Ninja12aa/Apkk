#!/usr/bin/env bash
# En el VPS, como root:  bash deploy-kenshin.sh kenshin-web.zip
# Publica /var/www/kenshin con un nombre NUEVO, sin tocar tu otro sitio (Kioto Pelis).
set -euo pipefail
ZIP="${1:-kenshin-web.zip}"; DEST=/var/www/kenshin; NAME=kenshin.147-182-214-102.sslip.io
command -v unzip >/dev/null || { apt-get update -y && apt-get install -y unzip; }
mkdir -p "$DEST"; unzip -oq "$ZIP" -d "$DEST"
# permisos mínimos: archivos solo lectura, dueño root
find "$DEST" -type d -exec chmod 755 {} \; ; find "$DEST" -type f -exec chmod 644 {} \;
chown -R root:root "$DEST"
echo "Archivos en $DEST"
if command -v nginx >/dev/null; then
  cp -n kenshin-limits.conf /etc/nginx/conf.d/kenshin-limits.conf
  cp nginx-kenshin.conf /etc/nginx/sites-available/kenshin
  ln -sf /etc/nginx/sites-available/kenshin /etc/nginx/sites-enabled/kenshin
  if nginx -t; then systemctl reload nginx; echo "nginx recargado. Para HTTPS: certbot --nginx -d $NAME"
  else echo "nginx -t falló: no recargué nada. Revisa el error de arriba."; rm -f /etc/nginx/sites-enabled/kenshin; fi
elif command -v caddy >/dev/null; then
  echo "Usas Caddy: agrega el contenido de Caddyfile.kenshin a tu Caddyfile y ejecuta: systemctl reload caddy"
else
  echo "No detecté nginx ni Caddy. Instala uno (apt install nginx) y vuelve a ejecutar."
fi
echo "Link: https://$NAME"
