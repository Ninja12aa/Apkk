#!/usr/bin/env python3
"""
petco_flow.py — PoC del flujo completo:
    Login -> Agregar al carrito -> Ver métodos de pago -> ¿tiene? -> paga / no paga
documentado en docs/08-login-tokens.md y docs/09-flows-cart-payment.md.

Después del paso 4 (consultar métodos de pago) el script se bifurca:
  - Si el usuario tiene algún método de pago registrado -> sigue al paso 5 (pagar).
  - Si no tiene ninguno -> se detiene ahí, no intenta pagar.

Por defecto corre en modo DRY-RUN: arma cada petición HTTP (método, URL,
headers, body) y la IMPRIME, pero no la envía. Así se puede revisar el flujo
sin tocar ningún servidor.

Para enviar peticiones de verdad contra tu propia cuenta de Petco hace falta
--live, y además:
  - Login y carrito: se ejecutan con --live solo.
  - Crear la orden (PAGO REAL, con dinero real): requiere además
    --confirm-real-purchase y una confirmación escrita en la terminal.
    Sin ese flag, el script se detiene justo antes de pagar.

Este script NO trae ningún secreto embebido. Las credenciales de cliente
OAuth y la API key de Adyen se leen de poc/output/findings.json, que genera
poc/extract_secrets.py a partir de tu propia decompilación local (ver
poc/README.md). Nunca se suben a este repositorio.

Uso típico (solo mirar las peticiones, sin red):
    python3 poc/petco_flow.py --sku 123456 --qty 1

Uso real contra tu cuenta (requiere tu usuario y contraseña de Petco):
    python3 poc/petco_flow.py --live \
        --username tu_correo@ejemplo.com --password 'tu_password' \
        --sku 123456 --qty 1
"""
import argparse
import base64
import getpass
import json
import os
import sys

HERE = os.path.dirname(os.path.abspath(__file__))
FINDINGS_PATH = os.path.join(HERE, "output", "findings.json")

BASE_URLS = {
    "prod": "https://www.petco.com.mx",
    "qa": "https://ecqa.petco.com.mx",
}
HYBRIS_API_URLS = {
    "prod": "https://api-hybris.petco.com.mx",
    "qa": "https://api-hybris-dev.petco.com.mx",
}


def load_oauth_client(env="production"):
    """Lee consumer_key/consumer_secret del findings.json local (generado
    por extract_secrets.py). No hay ningún valor embebido en este archivo."""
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


class Step:
    """Representa una petición HTTP: la arma, la imprime y (si --live)
    la envía con `requests`."""

    def __init__(self, name, method, url, headers=None, data=None, json_body=None):
        self.name = name
        self.method = method
        self.url = url
        self.headers = headers or {}
        self.data = data
        self.json_body = json_body

    def describe(self):
        lines = [f"\n== {self.name} ==", f"{self.method} {self.url}"]
        for k, v in self.headers.items():
            shown = v if k.lower() != "authorization" else v[:20] + "…(redactado)…"
            lines.append(f"  {k}: {shown}")
        if self.data is not None:
            lines.append(f"  body (form): {self.data}")
        if self.json_body is not None:
            lines.append(f"  body (json): {json.dumps(self.json_body, ensure_ascii=False)}")
        return "\n".join(lines)

    def run(self):
        import requests  # import perezoso: no hace falta si solo se usa dry-run
        kwargs = {"headers": self.headers}
        if self.data is not None:
            kwargs["data"] = self.data
        if self.json_body is not None:
            kwargs["json"] = self.json_body
        resp = requests.request(self.method, self.url, timeout=20, **kwargs)
        print(f"  -> HTTP {resp.status_code}")
        try:
            print(f"  -> {json.dumps(resp.json(), ensure_ascii=False)[:500]}")
        except ValueError:
            print(f"  -> {resp.text[:500]}")
        return resp


def build_login_step(base_url, client_key, client_secret, username, password):
    basic = base64.b64encode(f"{client_key}:{client_secret}".encode()).decode()
    return Step(
        "1. Login (password grant)",
        "POST",
        f"{base_url}/authorizationserver/oauth/token",
        headers={"Authorization": f"Basic {basic}", "Content-Type": "application/x-www-form-urlencoded"},
        data={"grant_type": "password", "username": username, "password": password},
    )


def build_create_cart_step(hybris_url, user_id, token):
    return Step(
        "2. Crear carrito",
        "POST",
        f"{hybris_url}/petcows/v2/petco/users/{user_id}/carts",
        headers={"Authorization": f"Bearer {token}"},
    )


def build_add_entry_step(hybris_url, user_id, cart_id, token, sku, qty, store):
    return Step(
        "3. Agregar producto al carrito",
        "POST",
        f"{hybris_url}/petcows/v2/petco/users/{user_id}/carts/{cart_id}/entries",
        headers={"Authorization": f"Bearer {token}", "Content-Type": "application/x-www-form-urlencoded"},
        data={"code": sku, "qty": qty, "pickupStore": store},
    )


def build_available_payments_step(hybris_url, user_id, cart_id, token):
    return Step(
        "4. Consultar medios de pago disponibles",
        "GET",
        f"{hybris_url}/petcows/v2/petco/users/{user_id}/carts/{cart_id}/availablePayments",
        headers={"Authorization": f"Bearer {token}"},
    )


def has_any_payment_method(response_json):
    """Decide si el carrito/usuario tiene algún método de pago disponible a
    partir de la respuesta de /availablePayments. La API no documenta
    públicamente el nombre exacto del campo, así que se busca de forma
    genérica cualquier lista no vacía en el cuerpo de la respuesta."""
    if not isinstance(response_json, dict):
        return bool(response_json)
    for value in response_json.values():
        if isinstance(value, list) and len(value) > 0:
            return True
    return False


def build_place_order_step(hybris_url, user_id, cart_id, token, security_code):
    return Step(
        "5. Crear la orden (PAGO REAL)",
        "POST",
        f"{hybris_url}/petcows/v2/petco/users/{user_id}/orders",
        headers={"Authorization": f"Bearer {token}", "Content-Type": "application/x-www-form-urlencoded"},
        data={"cartId": cart_id, "fields": "FULL", "securityCode": security_code, "salesApp": "Android"},
    )


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--env", choices=["prod", "qa"], default="prod")
    ap.add_argument("--oauth-env", default="production", help="Entorno del findings.json a usar (production, production_guest, development)")
    ap.add_argument("--username", help="Tu usuario/correo de Petco. Se pide por input si falta y hace falta (--live).")
    ap.add_argument("--password", help="Tu contraseña de Petco. Se pide oculta si falta y hace falta (--live). Nunca la pongas en el historial de la shell.")
    ap.add_argument("--sku", default="SKU-EJEMPLO", help="Código de producto a agregar al carrito")
    ap.add_argument("--qty", type=int, default=1)
    ap.add_argument("--store", default="0000", help="Código de tienda para reservar stock")
    ap.add_argument("--security-code", default="000", help="CVV de la tarjeta registrada (solo si llegas al paso 5 con --confirm-real-purchase)")
    ap.add_argument("--live", action="store_true", help="Envía las peticiones de verdad (login + carrito). Sin esto, solo se imprimen.")
    ap.add_argument("--confirm-real-purchase", action="store_true", help="Permite llegar al paso 5 (crear orden = PAGO REAL). Pide confirmación extra en terminal.")
    ap.add_argument("--simulate-has-payment", action="store_true", help="Solo en dry-run (sin --live): simula que SÍ hay método de pago, para ver la rama 'paga'. Por defecto se simula que NO hay (rama 'no paga').")
    args = ap.parse_args()

    base_url = BASE_URLS[args.env]
    hybris_url = HYBRIS_API_URLS[args.env]
    client_key, client_secret = load_oauth_client(args.oauth_env)

    print(f"[i] Entorno: {args.env}  |  oauth-env: {args.oauth_env}  |  live={args.live}")
    print("[i] Modo DRY-RUN: ninguna petición se envía." if not args.live else "[i] Modo LIVE: login y carrito se enviarán de verdad.")

    username = args.username
    password = args.password
    if args.live and not username:
        username = input("Usuario/correo de Petco: ")
    if args.live and not password:
        password = getpass.getpass("Contraseña de Petco (no se muestra): ")
    username = username or "usuario@ejemplo.com"
    password = password or "********"

    # --- 1. Login ---
    login_step = build_login_step(base_url, client_key, client_secret, username, password)
    print(login_step.describe())
    token = "TOKEN_DE_EJEMPLO"
    user_id = "current"
    if args.live:
        resp = login_step.run()
        if resp.status_code != 200:
            sys.exit("[!] Login falló, se detiene el flujo.")
        token = resp.json().get("access_token", token)

    # --- 2. Crear carrito ---
    create_cart_step = build_create_cart_step(hybris_url, user_id, token)
    print(create_cart_step.describe())
    cart_id = "CART_DE_EJEMPLO"
    if args.live:
        resp = create_cart_step.run()
        cart_id = resp.json().get("code", cart_id) if resp.status_code == 200 else cart_id

    # --- 3. Agregar producto ---
    add_entry_step = build_add_entry_step(hybris_url, user_id, cart_id, token, args.sku, args.qty, args.store)
    print(add_entry_step.describe())
    if args.live:
        add_entry_step.run()

    # --- 4. Medios de pago disponibles ---
    payments_step = build_available_payments_step(hybris_url, user_id, cart_id, token)
    print(payments_step.describe())
    if args.live:
        resp = payments_step.run()
        try:
            payments_json = resp.json()
        except ValueError:
            payments_json = {}
        has_payment = resp.status_code == 200 and has_any_payment_method(payments_json)
        print(f"  -> ¿tiene método de pago registrado? {has_payment}")
    else:
        has_payment = args.simulate_has_payment
        print(f"  -> (dry-run, no se llamó al servidor) simulando has_payment={has_payment};"
              f" usa --simulate-has-payment para ver la otra rama.")

    # --- Bifurcación: con método de pago -> paga; sin método -> no paga ---
    if not has_payment:
        print("\n[=] No tiene método de pago registrado -> NO SE PAGA. Flujo terminado aquí.")
        return 0

    print("\n[=] Sí tiene método de pago registrado -> continúa al paso 5 (pago).")

    # --- 5. Crear la orden (pago real) ---
    order_step = build_place_order_step(hybris_url, user_id, cart_id, token, args.security_code)
    print(order_step.describe())
    print("\n[!] El paso 5 crea una orden real: esto COBRA dinero de verdad en tu método de pago.")
    if not args.confirm_real_purchase:
        print("[=] No se ejecuta (falta --confirm-real-purchase). Flujo terminado en modo seguro.")
        return 0
    if not args.live:
        print("[=] --confirm-real-purchase sin --live no hace nada: solo se mostró la petición.")
        return 0
    ans = input("Escribe exactamente CONFIRMO PAGO REAL para continuar: ")
    if ans.strip() != "CONFIRMO PAGO REAL":
        print("[=] No confirmado. No se envía la orden.")
        return 0
    order_step.run()
    return 0


if __name__ == "__main__":
    sys.exit(main())
