#!/usr/bin/env bash
# Uso (en el VPS, como root):  bash deploy-kenshin.sh kenshin-web.zip
# Publica el sitio en /var/www/kenshin SIN tocar tu otro sitio (Kioto Pelis).
set -euo pipefail
ZIP="${1:-kenshin-web.zip}"
DEST=/var/www/kenshin
mkdir -p "$DEST"
command -v unzip >/dev/null || { apt-get update -y && apt-get install -y unzip; }
unzip -oq "$ZIP" -d "$DEST"
chown -R www-data:www-data "$DEST" 2>/dev/null || true
echo "Archivos en $DEST"
echo
echo "Ahora configura tu servidor web para servir $DEST con un nombre NUEVO, por ejemplo:"
echo "  kenshin.147-182-214-102.sslip.io"
echo
echo "--- nginx (/etc/nginx/sites-available/kenshin) ---"
cat <<'NGINX'
server {
    listen 80;
    server_name kenshin.147-182-214-102.sslip.io;
    root /var/www/kenshin;
    index index.html;
    types { model/gltf-binary glb; }
    gzip on; gzip_types text/css application/javascript;
    location / { try_files $uri $uri/ =404; }
}
NGINX
echo "  ln -s /etc/nginx/sites-available/kenshin /etc/nginx/sites-enabled/ && nginx -t && systemctl reload nginx"
echo "  certbot --nginx -d kenshin.147-182-214-102.sslip.io   # HTTPS"
echo
echo "--- o Caddy (HTTPS automático), en el Caddyfile ---"
echo "kenshin.147-182-214-102.sslip.io { root * /var/www/kenshin; file_server }"
