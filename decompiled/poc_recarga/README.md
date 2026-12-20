# PoC — Flujo de autenticación y recarga (simulado)

Reproduce, de forma **local y segura** (sin tocar servidores reales de Telcel/Claro),
el flujo documentado en `ANALISIS_FLUJO_AUTH_RECARGA.md` y
`FLUJO_TOKEN_SELECCION_MONTO_PLAN.md`:

1. Login (`claroID/oauth2/token`) **o** token anónimo (`claroID/telcel/oauth2/token`).
2. Selección de monto/plan — se confirma que **no genera ningún token**, solo arma el JSON.
3. Recarga (`/recharge`) — reutiliza el `access_token` obtenido en el paso 1/2.

## Por qué es simulado

No se usan credenciales, `x-api-key` ni URLs reales de Telcel/Claro: esos valores se
resuelven en runtime desde un servidor de configuración remoto (ver §4 del análisis
general) y no están hardcodeados en el APK, así que no hay forma de probar contra el
backend real sin acceso autorizado a esa infraestructura. Este PoC demuestra la
**lógica del flujo**, no ataca ni interactúa con ningún sistema de producción.

## Archivos

- `mock_server.py` — servidor HTTP local (`127.0.0.1:8765`) que simula los 3 endpoints,
  reproduciendo los campos de request/response documentados (`TokenDataChild`,
  shape de error de `/recharge`, etc.).
- `poc_client.py` — cliente que ejecuta 3 escenarios:
  - **A**: login → selección de monto → recarga.
  - **B**: token anónimo (sin login) → selección de monto → recarga.
  - **C**: recarga con un token inexistente/expirado (demuestra que la validación
    del token es independiente del monto/plan elegido).

## Cómo correrlo

```bash
# Terminal 1
python3 mock_server.py

# Terminal 2
python3 poc_client.py
```

## Resultado esperado (resumen)

| Escenario | Token usado | Resultado en /recharge |
|---|---|---|
| A — login | normal (`isAnonymousToken: false`) | `responseCode: 0` (éxito) |
| B — anónimo | anónimo (`isAnonymousToken: true`) | `responseCode: 0` (éxito) — el backend acepta el Bearer anónimo igual |
| C — token inválido | ninguno válido | `401` con el JSON de error documentado |

Esto confirma en código ejecutable el hallazgo central: **la recarga no depende de
cómo se obtuvo el token (login o anónimo), ni el monto/plan influye en su validación**
— solo importa que el `Authorization: Bearer` sea válido en el momento de la llamada.
