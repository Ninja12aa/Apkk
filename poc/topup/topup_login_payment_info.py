#!/usr/bin/env python3
"""
PoC: flujo de login y consulta de informacion de pago/facturacion
de la app TopUp / KeepCalling (com.topup.ui), reconstruido a partir
del codigo decompilado (ver docs/topup/*.md).

Diferencia importante frente a Petco: esta app NO tiene un endpoint
de "metodos de pago guardados" (no existe nada equivalente a
availablePayments/paymentdetails). El unico dato de "pago" que el
backend expone es informacion de facturacion/perfil (getCustomer ->
BillingInfoDto: address, city, country, currencyCode, customerId,
email, first_name, last_name, obfuscatedId, otherState, phone,
state, storeId, zip). El pago real ocurre fuera de este backend,
via Google Play Billing, y solo se "confirma" aqui con
createGoogleOrder (packageName + paymentToken de Google). Este PoC
por eso implementa:

  1) login         -> method=authenticate
  2) billing_info   -> method=getCustomer  (lo mas cercano a "metodos de pago")

y dejamos explicito, en vez de simular un endpoint que no existe,
que no hay paso 3 de "pagar" dentro de esta API (ver seccion final).

Seguridad / privacidad:
  - Dry-run por defecto: solo imprime las requests (headers
    redactados), no las envia. Usar --live para enviarlas de verdad.
  - La contrasena del usuario SOLO se pide con getpass si --live y no
    se paso por variable de entorno (TOPUP_PASSWORD) o --password.
  - El Authorization Basic de la app (compartido por las 11 marcas,
    ver docs/topup/05-headers-auth.md) NUNCA se hardcodea aqui. Se
    debe pasar con --basic-auth "Basic xxxx" o la variable de entorno
    TOPUP_BASIC_AUTH. Este script no lo trae embebido ni lo publica.
  - No hay ningun paso que gaste dinero real: no existe tal endpoint
    en esta API para el flujo de login/consulta de pago.

Endpoint real (unico, generico, segun RemoteDataSourceImpl/InterfaceAPI):
  POST {BASE_URL}/{path}/mobile_app_api.php
  body: {"method": "<nombre>", "params": {...}}

BASE_URL de produccion (docs/topup/03-backends.md): https://mobileapi.keepcalling.net
El segmento {path} se resuelve en tiempo de ejecucion con
Useful.getBaseApiPath(context) (no es una constante literal fija que
hayamos podido confirmar en el codigo estatico); para sandbox el
codigo si trae un literal: SANDBOX_API_PATH = "mobile_api_sandbox".
Por eso --path es un argumento explicito (con ese valor de sandbox
como default) y no algo que el script "adivine".

Los nombres exactos de las claves dentro de "params" para
"authenticate" no se pudieron confirmar con certeza: los metodos que
las arman (LoginViewModel.i/j, AuthenticationRepositoryImpl$authenticate$2)
vienen como bytecode no decompilable por R8/kotlinx-coroutines
("Method dump skipped"). Se usan aqui los nombres mas probables
segun los DTOs de perfil observados (email, password); si el
backend real espera otras claves, se debe ajustar con --param.
"""

import argparse
import base64
import getpass
import json
import os
import sys
from urllib.parse import urljoin

import requests

BASE_URL_PROD = "https://mobileapi.keepcalling.net"
BASE_URL_SANDBOX = "https://sandbox.keepcalling.net"
SANDBOX_API_PATH = "mobile_api_sandbox"

REDACT_HEADERS = {"authorization", "x-session-token"}


def redact_headers(headers):
    out = {}
    for k, v in headers.items():
        out[k] = "***redacted***" if k.lower() in REDACT_HEADERS else v
    return out


def redact_params(method, params):
    if method == "authenticate" and isinstance(params, dict):
        redacted = dict(params)
        for key in list(redacted):
            if "pass" in key.lower():
                redacted[key] = "***redacted***"
        return redacted
    return params


class Step:
    def __init__(self, name, url, headers, body):
        self.name = name
        self.url = url
        self.headers = headers
        self.body = body

    def describe(self):
        print(f"\n--- {self.name} ---")
        print(f"POST {self.url}")
        print("Headers:")
        for k, v in redact_headers(self.headers).items():
            print(f"  {k}: {v}")
        print("Body:")
        safe_body = dict(self.body)
        safe_body["params"] = redact_params(self.body.get("method"), self.body.get("params"))
        print(json.dumps(safe_body, indent=2, ensure_ascii=False))

    def run(self):
        resp = requests.post(self.url, headers=self.headers, json=self.body, timeout=30)
        return resp


def build_headers(basic_auth, session_token, flavor, language, build_number, user_agent):
    headers = {
        "Content-Type": "application/json",
        "Authorization": basic_auth,
        "X-App-Flavor": flavor,
        "X-App-Language": language,
        "X-App-Build-Number": build_number,
        "User-Agent": user_agent,
    }
    if session_token:
        headers["X-Session-Token"] = session_token
    return headers


def build_login_step(base_url, path, headers, username, password):
    url = urljoin(base_url.rstrip("/") + "/", f"{path}/mobile_app_api.php")
    body = {
        "method": "authenticate",
        "params": {
            "email": username,
            "password": password,
        },
    }
    return Step("1. Login (authenticate)", url, headers, body)


def build_billing_info_step(base_url, path, headers):
    url = urljoin(base_url.rstrip("/") + "/", f"{path}/mobile_app_api.php")
    body = {
        "method": "getCustomer",
        "params": {},
    }
    return Step("2. Consultar informacion de facturacion (getCustomer)", url, headers, body)


def main():
    parser = argparse.ArgumentParser(
        description="PoC login + consulta de info de pago/facturacion para TopUp/KeepCalling (dry-run por defecto)."
    )
    parser.add_argument("--sandbox", action="store_true", help="Usar el backend/ruta de sandbox en vez de produccion.")
    parser.add_argument("--base-url", default=None, help="Override de BASE_URL.")
    parser.add_argument("--path", default=None, help="Segmento {path} de la URL (ver docs/topup/03-backends.md).")
    parser.add_argument("--basic-auth", default=os.environ.get("TOPUP_BASIC_AUTH"),
                         help='Valor completo del header Authorization, p.ej. "Basic xxxx". '
                              "Tambien puede venir de la variable de entorno TOPUP_BASIC_AUTH. "
                              "Este script nunca trae un valor por defecto.")
    parser.add_argument("--username", default=os.environ.get("TOPUP_USERNAME"))
    parser.add_argument("--password", default=os.environ.get("TOPUP_PASSWORD"))
    parser.add_argument("--flavor", default="topup")
    parser.add_argument("--language", default="es")
    parser.add_argument("--build-number", default="246")
    parser.add_argument("--user-agent", default="TopUp-Android/3.2.16")
    parser.add_argument("--live", action="store_true", help="Enviar las requests de verdad (por defecto solo se imprimen).")
    args = parser.parse_args()

    if args.sandbox:
        base_url = args.base_url or BASE_URL_SANDBOX
        path = args.path or SANDBOX_API_PATH
    else:
        base_url = args.base_url or BASE_URL_PROD
        if not args.path:
            print("Advertencia: no se confirmo el segmento {path} de produccion en el codigo estatico "
                  "(se resuelve en runtime via Useful.getBaseApiPath). Debes pasarlo con --path, "
                  "o usar --sandbox para la ruta conocida.", file=sys.stderr)
            sys.exit(1)
        path = args.path

    if args.live and not args.basic_auth:
        print("Error: --live requiere --basic-auth o la variable TOPUP_BASIC_AUTH "
              "(el Authorization Basic embebido en la app; este script no lo trae por defecto).",
              file=sys.stderr)
        sys.exit(1)
    basic_auth = args.basic_auth or "Basic ***no-provisto***"

    username = args.username
    if args.live and not username:
        username = input("Usuario/email TopUp: ")

    password = args.password
    if args.live and not password:
        password = getpass.getpass("Password TopUp (no se muestra en pantalla): ")

    headers = build_headers(basic_auth, None, args.flavor, args.language, args.build_number, args.user_agent)

    step1 = build_login_step(base_url, path, headers, username or "<username>", password or "<password>")
    step1.describe()

    if not args.live:
        print("\n[dry-run] No se envio la request de login. Usa --live para enviarla de verdad.")
        print("\n--- 2. Consultar informacion de facturacion (getCustomer) ---")
        print("[dry-run] Este paso requiere el X-Session-Token devuelto por el login real; "
              "en dry-run se omite. Con --live se ejecuta tras un login exitoso.")
        print_no_payment_methods_notice()
        return 0

    resp1 = step1.run()
    print(f"HTTP {resp1.status_code}")
    try:
        data1 = resp1.json()
    except ValueError:
        print(resp1.text[:2000])
        return 1
    print(json.dumps(data1, indent=2, ensure_ascii=False))

    session_token = extract_session_token(data1)
    if not session_token:
        print("\nNo se encontro un token de sesion en la respuesta del login; no se continua con el paso 2.")
        return 1

    headers2 = build_headers(basic_auth, session_token, args.flavor, args.language, args.build_number, args.user_agent)
    step2 = build_billing_info_step(base_url, path, headers2)
    step2.describe()
    resp2 = step2.run()
    print(f"HTTP {resp2.status_code}")
    try:
        print(json.dumps(resp2.json(), indent=2, ensure_ascii=False))
    except ValueError:
        print(resp2.text[:2000])

    print_no_payment_methods_notice()
    return 0


def extract_session_token(response_json):
    """Busca un campo tipo token/session en la respuesta de authenticate.
    No se confirmo el nombre exacto del campo en el DTO AuthenticationInfo
    (solo se vio que existe un header de salida X-Session-Token que el
    interceptor reinyecta en llamadas posteriores); se intenta con los
    nombres mas comunes."""
    if not isinstance(response_json, dict):
        return None
    candidates = ["sessionToken", "session_token", "token", "sessionTokenPublic"]
    data = response_json.get("data", response_json)
    if isinstance(data, dict):
        for key in candidates:
            if key in data:
                return data[key]
    for key in candidates:
        if key in response_json:
            return response_json[key]
    return None


def print_no_payment_methods_notice():
    print(
        "\nNota: TopUp/KeepCalling no tiene un endpoint de 'metodos de pago "
        "guardados' como Petco (availablePayments/paymentdetails). El unico "
        "dato relacionado con pago que expone este backend es informacion de "
        "facturacion/perfil (getCustomer). El pago real se procesa fuera de "
        "esta API, via Google Play Billing, y solo se reporta/valida en el "
        "servidor con el metodo createGoogleOrder (packageName + "
        "paymentToken de Google) -- no implementado aqui porque gastaria "
        "dinero real y requiere un flujo completo de Google Play Billing, "
        "fuera del alcance de este PoC de solo lectura."
    )


if __name__ == "__main__":
    sys.exit(main())
