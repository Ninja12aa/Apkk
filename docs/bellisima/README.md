# PoCs — Bellisima monedero electrónico v2.1.3.3

PoC del hallazgo #5 de `VULNERABILIDADES_BELLISIMA.md`. No contiene secretos
ni manda nada por sí solo.

## `poc_stepin_fake_distance.py` — Hallazgo #5 (check-in por GPS calculado en el cliente)
Construye (y, solo con `--send`, manda) la petición a `MovimientosCliente/StepIn`
con `distanciastepin: 0` y coordenadas arbitrarias, usando el `Token` de una
sesión YA autenticada (una cuenta de prueba real — este script no forja
ningún token, a diferencia de los PoCs de la app de Pakar).
```bash
python3 poc_stepin_fake_distance.py --token "<token de una cuenta de prueba>" \
    --clienteid 12345 --sucursalid 1 --empresaid 1
# o, para mandarla de verdad en staging:
python3 poc_stepin_fake_distance.py --token "<token>" --clienteid 12345 \
    --sucursalid 1 --empresaid 1 \
    --send --base-url http://staging.ejemplo.com:7080/Connection/api/
```
Si el movimiento/puntos se registra a pesar de la distancia y coordenadas
falsas, el hallazgo #5 queda confirmado: el backend confía en lo que manda
el cliente en vez de recalcular la distancia real.
