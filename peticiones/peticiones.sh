#!/usr/bin/env bash
# Las 3 peticiones reales de la app (lee .env). Uso: bash peticiones/peticiones.sh [ID_CLIENTE] [MONEDERO]
cd "$(dirname "$0")/.." && set -a && . ./.env && set +a
ID=${1:-1690494}; MON=${2:-9500001016904942}
B=https://mwapp03.lacomer.com.mx/cache/giftcards/monedero-naranja/api/monedero
req(){ curl -s -X POST "$B/$1" -H 'User-Agent: Dart/3.11 (dart:io)' -H 'Content-Type: application/json' \
  -H "Authorization: Bearer $LACOMER_TOKEN" -H "x-vtex-api-appkey: $LACOMER_APPKEY" \
  -H "x-vtex-api-apptoken: $LACOMER_APPTOKEN" -d "$2"; echo; }
echo "# 1 consulta-monederos"; req consulta-monederos "{\"idCliente\":$ID}"
echo "# 2 consulta-saldo";     req consulta-saldo "{\"force\":true,\"ticket\":null,\"idCliente\":$ID,\"monederoNaranja\":\"$MON\"}"
echo "# 3 pagar (genera QR)";  req pagar "{\"force\":false,\"ticket\":null,\"idCliente\":$ID,\"monederoNaranja\":\"$MON\"}"
