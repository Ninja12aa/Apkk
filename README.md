# Monedero Naranja (FastAPI + web)

```bash
pip install -r requirements.txt
cp .env.example .env     # y pega tus 3 valores (ver abajo)
uvicorn main:app --host 127.0.0.1 --port 8000   # abre http://127.0.0.1:8000
```

## Credenciales (.env)
Salen de los headers de tus HAR:
- `LACOMER_TOKEN`    = valor de `authorization` sin la palabra `Bearer`
- `LACOMER_APPKEY`   = `x-vtex-api-appkey`
- `LACOMER_APPTOKEN` = `x-vtex-api-apptoken`

El Bearer dura ~15 min (exp - iat = 900 s) y el de tus capturas ya expiró: hay que usar uno vigente.
El login de la app que lo emite no estaba en las capturas.

## Flujo real
1. Web → `POST /api/monedero/consulta-monederos {id_user}` → La Comer `consulta-monederos {idCliente}`
2. Web → `POST /api/monedero/consulta-saldo` → La Comer `consulta-saldo` (saldo tipo 1, timbres tipo 2)
3. Web → `POST /api/monedero/generar-qr` → La Comer `pagar` → `<monedero>-<8 dígitos>`, que la web dibuja como QR (renueva cada 25 s)

`peticiones/peticiones.sh` ejecuta las 3 llamadas reales con curl. No subas `.env` a git.
