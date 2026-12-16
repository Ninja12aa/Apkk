#!/usr/bin/env python3
"""
petco_flow_no_login.py — Igual que petco_flow.py pero SIN el paso de login.

Flujo:
    Agregar al carrito -> Ver métodos de pago -> ¿tiene? -> paga / no paga

Asume que ya tienes un access_token válido (por ejemplo, obtenido corriendo
petco_flow.py por separado, o por cualquier otro medio tuyo). Este script
nunca pide usuario/contraseña ni hace la petición de login.

Por defecto corre en modo DRY-RUN: arma cada petición HTTP (método, URL,
headers, body) y la IMPRIME, pero no la envía.

Para enviar peticiones de verdad hace falta --live, y el token se pasa por
--token o por la variable de entorno PETCO_TOKEN (mejor esto último, para
que no quede en el historial de la shell).

El paso de pago (crear la orden = dinero real) sigue con las mismas
barreras que en petco_flow.py: --confirm-real-purchase + escribir
"CONFIRMO PAGO REAL" en la terminal.

Uso típico (solo mirar las peticiones, sin red):
    python3 poc/petco_flow_no_login.py --sku 123456 --qty 1

Uso real (requiere un token tuyo, ya autenticado):
    export PETCO_TOKEN="tu_access_token"
    python3 poc/petco_flow_no_login.py --live --sku 123456 --qty 1
"""
import argparse
import json
import os
import sys

HYBRIS_API_URLS = {
    "prod": "https://api-hybris.petco.com.mx",
    "qa": "https://api-hybris-dev.petco.com.mx",
}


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


def build_create_cart_step(hybris_url, user_id, token):
    return Step(
        "1. Crear carrito",
        "POST",
        f"{hybris_url}/petcows/v2/petco/users/{user_id}/carts",
        headers={"Authorization": f"Bearer {token}"},
    )


def build_add_entry_step(hybris_url, user_id, cart_id, token, sku, qty, store):
    return Step(
        "2. Agregar producto al carrito",
        "POST",
        f"{hybris_url}/petcows/v2/petco/users/{user_id}/carts/{cart_id}/entries",
        headers={"Authorization": f"Bearer {token}", "Content-Type": "application/x-www-form-urlencoded"},
        data={"code": sku, "qty": qty, "pickupStore": store},
    )


def build_available_payments_step(hybris_url, user_id, cart_id, token):
    return Step(
        "3. Consultar medios de pago disponibles",
        "GET",
        f"{hybris_url}/petcows/v2/petco/users/{user_id}/carts/{cart_id}/availablePayments",
        headers={"Authorization": f"Bearer {token}"},
    )


def build_place_order_step(hybris_url, user_id, cart_id, token, security_code):
    return Step(
        "4. Crear la orden (PAGO REAL)",
        "POST",
        f"{hybris_url}/petcows/v2/petco/users/{user_id}/orders",
        headers={"Authorization": f"Bearer {token}", "Content-Type": "application/x-www-form-urlencoded"},
        data={"cartId": cart_id, "fields": "FULL", "securityCode": security_code, "salesApp": "Android"},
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


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--env", choices=["prod", "qa"], default="prod")
    ap.add_argument("--user-id", default="current", help="userId de Hybris; 'current' usa al usuario dueño del token.")
    ap.add_argument("--token", default=os.environ.get("PETCO_TOKEN"),
                     help="access_token ya obtenido. Mejor pasarlo por la variable de entorno PETCO_TOKEN.")
    ap.add_argument("--sku", default="SKU-EJEMPLO", help="Código de producto a agregar al carrito")
    ap.add_argument("--qty", type=int, default=1)
    ap.add_argument("--store", default="0000", help="Código de tienda para reservar stock")
    ap.add_argument("--security-code", default="000", help="CVV de la tarjeta registrada (solo si llegas al paso 4 con --confirm-real-purchase)")
    ap.add_argument("--live", action="store_true", help="Envía las peticiones de verdad. Sin esto, solo se imprimen.")
    ap.add_argument("--confirm-real-purchase", action="store_true", help="Permite llegar al paso de pago (PAGO REAL). Pide confirmación extra en terminal.")
    ap.add_argument("--simulate-has-payment", action="store_true", help="Solo en dry-run (sin --live): simula que SÍ hay método de pago, para ver la rama 'paga'. Por defecto se simula que NO hay (rama 'no paga').")
    args = ap.parse_args()

    if args.live and not args.token:
        sys.exit("[!] --live requiere un token: pásalo con --token o con la variable de entorno PETCO_TOKEN.")

    hybris_url = HYBRIS_API_URLS[args.env]
    token = args.token or "TOKEN_DE_EJEMPLO"
    user_id = args.user_id

    print(f"[i] Entorno: {args.env}  |  user_id={user_id}  |  live={args.live}")
    print("[i] Modo DRY-RUN: ninguna petición se envía." if not args.live else "[i] Modo LIVE: las peticiones se enviarán de verdad.")
    print("[i] Este script NO hace login: asume que --token/PETCO_TOKEN ya es válido.")

    # --- 1. Crear carrito ---
    create_cart_step = build_create_cart_step(hybris_url, user_id, token)
    print(create_cart_step.describe())
    cart_id = "CART_DE_EJEMPLO"
    if args.live:
        resp = create_cart_step.run()
        cart_id = resp.json().get("code", cart_id) if resp.status_code == 200 else cart_id

    # --- 2. Agregar producto ---
    add_entry_step = build_add_entry_step(hybris_url, user_id, cart_id, token, args.sku, args.qty, args.store)
    print(add_entry_step.describe())
    if args.live:
        add_entry_step.run()

    # --- 3. Medios de pago disponibles ---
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

    print("\n[=] Sí tiene método de pago registrado -> continúa al paso de pago.")

    # --- 4. Crear la orden (pago real) ---
    order_step = build_place_order_step(hybris_url, user_id, cart_id, token, args.security_code)
    print(order_step.describe())
    print("\n[!] Este paso crea una orden real: esto COBRA dinero de verdad en tu método de pago.")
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
