#!/usr/bin/env python3
"""
petco_guest_token.py — PoC de lo que hace SplashActivity.F() ANTES de
mostrar el login: pedir un token de invitado (grant_type=client_credentials)
usando el consumer_key/consumer_secret "guest" embebidos en el APK.

Documentado en docs/08-login-tokens.md. Ver el análisis de SplashActivity
en la conversación: es la primera llamada de red que hace la app al abrir,
independientemente de si el usuario va a loguearse o no.

    POST /authorizationserver/oauth/token
    Authorization: Basic base64(consumer_key_guest:consumer_secret_guest)
    grant_type=client_credentials

No incluye login de usuario ni carrito ni pago: solo este paso.

Por defecto es DRY-RUN: arma e imprime la petición, sin enviarla.
Con --live la envía de verdad (no hace falta usuario/contraseña: es un
token de la aplicación, no de una persona).

Las credenciales de cliente se leen de poc/output/findings.json (generado
por extract_secrets.py); este script no trae ningún secreto embebido.

Uso:
    python3 poc/petco_guest_token.py
    python3 poc/petco_guest_token.py --live
"""
import argparse
import base64
import json
import os
import sys

HERE = os.path.dirname(os.path.abspath(__file__))
FINDINGS_PATH = os.path.join(HERE, "output", "findings.json")

BASE_URLS = {
    "prod": "https://www.petco.com.mx",
    "qa": "https://ecqa.petco.com.mx",
}


def load_oauth_client(env):
    if not os.path.exists(FINDINGS_PATH):
        sys.exit(
            f"[!] No existe {FINDINGS_PATH}.\n"
            "    Corre primero: python3 poc/extract_secrets.py --strings-xml ... --sources-dir ...\n"
            "    (ver poc/README.md)"
        )
    data = json.load(open(FINDINGS_PATH, encoding="utf-8"))
    for entry in data.get("oauth_clients", []):
        if entry["pair"]["env"] == env:
            return entry["pair"]["consumer_key"], entry["pair"]["consumer_secret"]
    sys.exit(f"[!] No se encontró el entorno '{env}' en {FINDINGS_PATH}")


def describe(method, url, headers, data):
    lines = [f"{method} {url}"]
    for k, v in headers.items():
        shown = v if k.lower() != "authorization" else v[:20] + "…(redactado)…"
        lines.append(f"  {k}: {shown}")
    lines.append(f"  body (form): {data}")
    return "\n".join(lines)


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--env", choices=["prod", "qa"], default="prod")
    ap.add_argument("--oauth-env", default="production_guest",
                     help="Entorno del findings.json a usar (production_guest, development, ...)")
    ap.add_argument("--live", action="store_true", help="Envía la petición de verdad. Sin esto, solo se imprime.")
    args = ap.parse_args()

    base_url = BASE_URLS[args.env]
    client_key, client_secret = load_oauth_client(args.oauth_env)
    basic = base64.b64encode(f"{client_key}:{client_secret}".encode()).decode()

    url = f"{base_url}/authorizationserver/oauth/token"
    headers = {"Authorization": f"Basic {basic}", "Content-Type": "application/x-www-form-urlencoded"}
    data = {"grant_type": "client_credentials"}

    print(f"[i] Modo: {'DRY-RUN (no se envía nada)' if not args.live else 'LIVE'}")
    print("\n== Token de invitado (SplashActivity.F) ==")
    print(describe("POST", url, headers, data))

    if not args.live:
        print("\n[=] No enviado (dry-run). Usa --live para pedirlo de verdad.")
        return 0

    import requests
    resp = requests.post(url, headers=headers, data=data, timeout=20)
    print(f"\n  -> HTTP {resp.status_code}")
    try:
        body = resp.json()
        shown = dict(body)
        for k in ("access_token", "refresh_token", "id_token"):
            if k in shown:
                shown[k] = shown[k][:12] + "…(redactado)…"
        print(f"  -> {json.dumps(shown, ensure_ascii=False)}")
    except ValueError:
        print(f"  -> {resp.text[:400]}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
