#!/usr/bin/env python3
"""
poc_client.py
----------------
Cliente de prueba de concepto (PoC) que reproduce, contra el mock_server.py
local, el flujo documentado en:
  - ANALISIS_FLUJO_AUTH_RECARGA.md
  - FLUJO_TOKEN_SELECCION_MONTO_PLAN.md

Demuestra:
  1) Login normal   -> POST /claroID/oauth2/token
  2) Token anónimo  -> POST /claroID/telcel/oauth2/token (grant_type=refresh_token)
  3) "Selección de monto/plan" -> NO genera token nuevo, solo arma el JSON
  4) Recarga        -> POST /recharge reutilizando el access_token de sesión

Requiere: mock_server.py corriendo en http://127.0.0.1:8765
(no se conecta a ningún servidor real de Telcel/Claro)
"""

import json
import urllib.request
import urllib.error

BASE_URL = "http://127.0.0.1:8765"
API_KEY = "demo-x-api-key-0000"
ANON_SEED_REFRESH = "anon-seed-refresh-000"  # debe coincidir con mock_server.py


def _post(path: str, body: dict, token: str | None = None):
    url = f"{BASE_URL}{path}"
    data = json.dumps(body).encode("utf-8")
    req = urllib.request.Request(url, data=data, method="POST")
    req.add_header("Content-Type", "application/json")
    req.add_header("x-api-key", API_KEY)
    if token:
        req.add_header("Authorization", f"Bearer {token}")
    try:
        with urllib.request.urlopen(req) as resp:
            return resp.status, json.loads(resp.read())
    except urllib.error.HTTPError as e:
        return e.code, json.loads(e.read())


def paso_1_login(username: str, password: str) -> dict:
    """Login normal -> claroID/oauth2/token (emite TokenData con isAnonymousToken=false)."""
    print("\n== 1) LOGIN (claroID/oauth2/token) ==")
    body = {
        "username": username,
        "password": password,
        "newPassword": None,
        "device": {"deviceId": "poc-device-001", "model": "PixelPoC", "so": "Android"},
        "bundleVersion": "16.12.3",
    }
    status, resp = _post("/claroID/oauth2/token", body)
    print(f"status={status} response={resp}")
    return resp


def paso_2_token_anonimo(refresh_token_semilla: str) -> dict:
    """Token anónimo -> claroID/telcel/oauth2/token (grant_type=refresh_token)."""
    print("\n== 2) TOKEN ANÓNIMO (claroID/telcel/oauth2/token) ==")
    body = {
        "grant_type": "refresh_token",
        "refresh_token": refresh_token_semilla,
        "update_version": "update_version",
    }
    status, resp = _post("/claroID/telcel/oauth2/token", body)
    print(f"status={status} response={resp}")
    return resp


def paso_3_seleccionar_monto(monto: float, msisdn: str) -> dict:
    """
    Selección de monto/plan (capa UI).
    IMPORTANTE (hallazgo del análisis): este paso NO genera ningún token.
    Solo arma el JSON de negocio que luego se reenvía tal cual al backend.
    """
    print("\n== 3) SELECCIÓN DE MONTO/PLAN (solo arma el JSON; no toca el token) ==")
    recharge_json = {"amount": monto, "msisdn": msisdn, "plan": "DEMO-PLAN-1"}
    print(f"JSON de negocio armado en UI: {recharge_json}")
    return recharge_json


def paso_4_recarga(recharge_json: dict, access_token: str) -> dict:
    """
    Recarga -> POST /recharge
    Reutiliza el access_token obtenido en el paso 1 o 2 (busService.getToken()
    en el código real), nunca genera uno nuevo aquí.
    """
    print("\n== 4) RECARGA (POST /recharge) con el token de sesión reutilizado ==")
    status, resp = _post("/recharge", recharge_json, token=access_token)
    print(f"status={status} response={resp}")
    return resp


def demo_con_login():
    print("\n#################### ESCENARIO A: usuario logueado ####################")
    token_data = paso_1_login("5512345678", "password-demo")
    access_token = token_data["access_token"]

    recharge_json = paso_3_seleccionar_monto(monto=50.0, msisdn="5512345678")
    paso_4_recarga(recharge_json, access_token)


def demo_con_token_anonimo():
    print("\n#################### ESCENARIO B: sesión anónima (sin login) ####################")
    token_data = paso_2_token_anonimo(ANON_SEED_REFRESH)
    access_token = token_data["access_token"]

    recharge_json = paso_3_seleccionar_monto(monto=100.0, msisdn="5587654321")
    paso_4_recarga(recharge_json, access_token)


def demo_token_invalido():
    print("\n#################### ESCENARIO C: token inexistente/expirado ####################")
    recharge_json = paso_3_seleccionar_monto(monto=200.0, msisdn="5500000000")
    paso_4_recarga(recharge_json, access_token="token-que-no-existe")


if __name__ == "__main__":
    demo_con_login()
    demo_con_token_anonimo()
    demo_token_invalido()
