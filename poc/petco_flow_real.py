#!/usr/bin/env python3
"""
petco_flow_real.py — PoC fiel a una captura de tráfico real (HAR) del flujo:
    Login (OAuth2 Authorization Code + PKCE) -> Agregar al carrito
    (eligiendo sucursal por stock) -> Ver métodos de pago -> paga / no paga.

Documentado en:
    docs/08-login-tokens.md  (sección "Corrección a partir de una captura real")
    docs/09-flows-cart-payment.md (idem)

A diferencia de petco_flow.py / petco_flow_no_login.py (que usaban el
password grant directo, presente en el código pero no visto en tráfico
real), este script reproduce EXACTAMENTE la secuencia observada:

  1. GET  /authorizationserver/oauth/authorize?...code_challenge=S256...
  2. POST /authorizationserver/login          (username, password, _csrf)
  3. GET  /authorizationserver/oauth/authorize  (ya autenticado -> redirige
          a com.wallia.petco://oauth/callback?code=...)
  4. POST /authorizationserver/oauth/token    (code + code_verifier, SIN
          client_secret: PKCE es para clientes públicos)
  5. GET  users/current?fields=FULL           (obtiene idClubPetco)
  6. GET  products/{sku}/stock?latitude=&longitude=   (elige sucursal)
  7. GET/POST carts...                         (obtiene/crea carrito)
  8. POST carts/{cartId}/entries               (agrega producto + pickupStore)
  9. GET  carts/{cartId}/availablePayments
 10. GET  users/{email}/paymentdetails?saved=true   -> ¿tiene tarjeta guardada?
     SI  -> PUT carts/{cartId}/paymentdetails?paymentDetailsId=...
            -> POST users/{email}/orders   (PAGO REAL)
     NO  -> se detiene, no paga.

Por defecto corre en DRY-RUN: arma e imprime cada petición, sin enviarla.
Con --live las envía de verdad, pidiendo tu usuario/contraseña con
getpass (oculto, local, nunca pasa por ningún chat ni queda en el
historial de la shell). El paso de pago real exige además
--confirm-real-purchase y escribir "CONFIRMO PAGO REAL" en la terminal.

Nota de lo observado en la captura real: el servidor puede responder
HTTP 400 "Pago bloqueado por Decision Manager" aunque todo lo demás sea
válido — es el motor antifraude rechazando la orden del lado del
servidor, no un error del cliente.

Uso (solo mirar las peticiones, sin red):
    python3 poc/petco_flow_real.py --sku 104805 --qty 1 --latitude 20.45839 --longitude -97.69331

Uso real (contra tu propia cuenta):
    python3 poc/petco_flow_real.py --live --sku 104805 --qty 1 \
        --latitude 20.45839 --longitude -97.69331
"""
import argparse
import base64
import getpass
import hashlib
import json
import os
import re
import secrets
import sys
from urllib.parse import urlencode, urlparse, parse_qs

AUTH_HOST = "https://www.petco.com.mx"
API_HOST = "https://api-p1.y.petco.com.mx/petcows/v2/petco"
CLIENT_ID = "mobile_app_pkce"
REDIRECT_URI = "com.wallia.petco://oauth/callback"
SCOPE = "basic openid profile email"
NATIVE_USER_AGENT = "mxand_petmx"  # visto literalmente en la captura real


def b64url(raw: bytes) -> str:
    return base64.urlsafe_b64encode(raw).rstrip(b"=").decode()


def make_pkce_pair():
    verifier = b64url(secrets.token_bytes(32))
    challenge = b64url(hashlib.sha256(verifier.encode()).digest())
    return verifier, challenge


class Step:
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
            shown = v if k.lower() not in ("authorization",) else v[:20] + "…(redactado)…"
            lines.append(f"  {k}: {shown}")
        if self.data is not None:
            shown_data = dict(self.data)
            if "password" in shown_data:
                shown_data["password"] = "…(redactado)…"
            lines.append(f"  body (form): {shown_data}")
        if self.json_body is not None:
            lines.append(f"  body (json): {json.dumps(self.json_body, ensure_ascii=False)}")
        return "\n".join(lines)


def run_step(session, step, allow_redirects=True):
    import requests  # import perezoso: solo hace falta en modo --live
    kwargs = {"headers": step.headers, "allow_redirects": allow_redirects, "timeout": 20}
    if step.data is not None:
        kwargs["data"] = step.data
    if step.json_body is not None:
        kwargs["json"] = step.json_body
    resp = session.request(step.method, step.url, **kwargs)
    print(f"  -> HTTP {resp.status_code}" + (f"  Location: {resp.headers.get('Location')}" if "Location" in resp.headers else ""))
    return resp


def do_login_pkce(session, username, password, dry_run):
    """Pasos 1-4: Authorization Code + PKCE. Devuelve access_token (o un
    valor de ejemplo en dry-run)."""
    verifier, challenge = make_pkce_pair()
    state = b64url(secrets.token_bytes(16))
    nonce = b64url(secrets.token_bytes(16))

    authorize_params = {
        "client_id": CLIENT_ID,
        "code_challenge": challenge,
        "code_challenge_method": "S256",
        "ctx": "petco",
        "nonce": nonce,
        "redirect_uri": REDIRECT_URI,
        "response_type": "code",
        "scope": SCOPE,
        "state": state,
    }
    authorize_url = f"{AUTH_HOST}/authorizationserver/oauth/authorize?{urlencode(authorize_params)}"

    step1 = Step("1. GET /oauth/authorize (inicia el login)", "GET", authorize_url)
    print(step1.describe())
    if dry_run:
        print("  -> (dry-run) no se llama al servidor; se simula el formulario de login.")
        login_step = Step(
            "2. POST /authorizationserver/login",
            "POST",
            f"{AUTH_HOST}/authorizationserver/login",
            headers={"Content-Type": "application/x-www-form-urlencoded"},
            data={"username": username, "password": password, "_csrf": "CSRF_DE_EJEMPLO"},
        )
        print(login_step.describe())
        step3 = Step("3. GET /oauth/authorize (ya autenticado -> redirige con ?code=...)", "GET", authorize_url)
        print(step3.describe())
        token_step = Step(
            "4. POST /oauth/token (code + code_verifier, sin client_secret)",
            "POST",
            f"{AUTH_HOST}/authorizationserver/oauth/token",
            headers={"Content-Type": "application/x-www-form-urlencoded", "Accept": "application/json"},
            data={
                "code": "CODE_DE_EJEMPLO",
                "grant_type": "authorization_code",
                "redirect_uri": REDIRECT_URI,
                "code_verifier": verifier,
                "client_id": CLIENT_ID,
            },
        )
        print(token_step.describe())
        return "TOKEN_DE_EJEMPLO"

    resp1 = run_step(session, step1)
    # resp1 normalmente es la página HTML de login; extrae el _csrf.
    m = re.search(r'name="_csrf"\s+value="([^"]+)"', resp1.text)
    if not m:
        sys.exit("[!] No se encontró el token _csrf en la página de login. ¿Cambió el formulario?")
    csrf = m.group(1)

    login_step = Step(
        "2. POST /authorizationserver/login",
        "POST",
        f"{AUTH_HOST}/authorizationserver/login",
        headers={"Content-Type": "application/x-www-form-urlencoded"},
        data={"username": username, "password": password, "_csrf": csrf},
    )
    print(login_step.describe())
    run_step(session, login_step, allow_redirects=False)

    step3 = Step("3. GET /oauth/authorize (ya autenticado)", "GET", authorize_url)
    print(step3.describe())
    resp3 = run_step(session, step3, allow_redirects=False)

    # Sigue redirects http(s) manualmente hasta llegar al esquema propio de la app.
    location = resp3.headers.get("Location")
    hops = 0
    while location and location.startswith(("http://", "https://")) and hops < 5:
        hop = session.get(location, allow_redirects=False, timeout=20)
        location = hop.headers.get("Location")
        hops += 1

    if not location or not location.startswith(REDIRECT_URI):
        sys.exit(f"[!] No se obtuvo el redirect final esperado ({REDIRECT_URI}?code=...). Último Location: {location}")

    code = parse_qs(urlparse(location).query).get("code", [None])[0]
    if not code:
        sys.exit(f"[!] El redirect final no trae 'code': {location}")

    token_step = Step(
        "4. POST /oauth/token (code + code_verifier, sin client_secret)",
        "POST",
        f"{AUTH_HOST}/authorizationserver/oauth/token",
        headers={"Content-Type": "application/x-www-form-urlencoded", "Accept": "application/json"},
        data={
            "code": code,
            "grant_type": "authorization_code",
            "redirect_uri": REDIRECT_URI,
            "code_verifier": verifier,
            "client_id": CLIENT_ID,
        },
    )
    print(token_step.describe())
    resp4 = run_step(session, token_step)
    if resp4.status_code != 200:
        sys.exit("[!] El intercambio de code por token falló.")
    return resp4.json()["access_token"]


def app_version_header(version_code, id_club_petco):
    return base64.b64encode(f"{version_code}:{id_club_petco}".encode()).decode()


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--username")
    ap.add_argument("--password")
    ap.add_argument("--sku", default="104805")
    ap.add_argument("--qty", type=int, default=1)
    ap.add_argument("--latitude", type=float, default=19.4326)
    ap.add_argument("--longitude", type=float, default=-99.1332)
    ap.add_argument("--store", help="Código de tienda a forzar; si no, se toma la primera con stock de /stock")
    ap.add_argument("--version-code", default="1164", help="versionCode de la app, visto en la cabecera App-Version")
    ap.add_argument("--security-code", default="000")
    ap.add_argument("--live", action="store_true")
    ap.add_argument("--confirm-real-purchase", action="store_true")
    ap.add_argument("--simulate-has-payment", action="store_true",
                     help="Solo en dry-run: simula que SÍ hay tarjeta guardada, para ver la rama 'paga'.")
    args = ap.parse_args()

    dry_run = not args.live
    print(f"[i] Modo: {'DRY-RUN (nada se envía)' if dry_run else 'LIVE'}")

    username = args.username
    password = args.password
    if args.live and not username:
        username = input("Usuario/correo de Petco: ")
    if args.live and not password:
        password = getpass.getpass("Contraseña de Petco (no se muestra): ")
    username = username or "usuario@ejemplo.com"
    password = password or "********"

    session = None
    if args.live:
        import requests
        session = requests.Session()

    # --- 1-4. Login PKCE ---
    token = do_login_pkce(session, username, password, dry_run)

    uid = username
    id_club_petco = "0000000000000"
    hdr = {"Authorization": f"Bearer {token}"}

    # --- 5. Datos del usuario (idClubPetco) ---
    me_step = Step("5. Obtener datos del usuario", "GET", f"{API_HOST}/users/current?fields=FULL", headers=hdr)
    print(me_step.describe())
    if args.live:
        resp = requests.request(me_step.method, me_step.url, headers=me_step.headers, timeout=20)
        print(f"  -> HTTP {resp.status_code}")
        if resp.status_code == 200:
            me = resp.json()
            uid = me.get("uid", uid)
            id_club_petco = me.get("idClubPetco", id_club_petco)

    app_version = app_version_header(args.version_code, id_club_petco)
    hdr_full = {"Authorization": f"Bearer {token}", "App-Version": app_version, "User-Agent": NATIVE_USER_AGENT}

    def live_call(method, url, **kwargs):
        resp = requests.request(method, url, timeout=20, **kwargs)
        print(f"  -> HTTP {resp.status_code}")
        try:
            body = resp.json()
            print(f"  -> {json.dumps(body, ensure_ascii=False)[:400]}")
        except ValueError:
            body = {}
        return resp, body

    # --- 6. Elegir sucursal según stock cercano ---
    stock_step = Step(
        "6. Buscar sucursales con stock (elegir sucursal)",
        "GET",
        f"{API_HOST}/products/{args.sku}/stock?location=&latitude={args.latitude}&longitude={args.longitude}&pageSize=200&fields=FULL",
        headers=hdr_full,
    )
    print(stock_step.describe())
    store_code = args.store or "STORE_DE_EJEMPLO"
    if args.live:
        resp, body = live_call(stock_step.method, stock_step.url, headers=stock_step.headers)
        stores = body.get("stores", [])
        if not args.store and stores:
            store_code = stores[0].get("name", store_code)
            print(f"  -> sucursal elegida automáticamente: {store_code} ({stores[0].get('displayName')})")

    # --- 7. Carrito ---
    get_carts_step = Step("7. Obtener carritos", "GET", f"{API_HOST}/users/{uid}/carts?fields=FULL", headers=hdr_full)
    print(get_carts_step.describe())
    cart_id = "CART_DE_EJEMPLO"
    if args.live:
        resp, body = live_call(get_carts_step.method, get_carts_step.url, headers=get_carts_step.headers)
        carts = body.get("carts", [])
        if carts:
            cart_id = carts[0]["code"]
        else:
            create_step = Step("7b. Crear carrito", "POST", f"{API_HOST}/users/{uid}/carts", headers=hdr_full)
            print(create_step.describe())
            resp, body = live_call(create_step.method, create_step.url, headers=create_step.headers)
            cart_id = body.get("code", cart_id)

    # --- 8. Agregar al carrito con la sucursal elegida ---
    add_entry_step = Step(
        "8. Agregar producto al carrito (con pickupStore)",
        "POST",
        f"{API_HOST}/users/{uid}/carts/{cart_id}/entries",
        headers={**hdr_full, "Content-Type": "application/x-www-form-urlencoded"},
        data={"code": args.sku, "qty": args.qty, "pickupStore": store_code},
    )
    print(add_entry_step.describe())
    if args.live:
        live_call(add_entry_step.method, add_entry_step.url, headers=add_entry_step.headers, data=add_entry_step.data)

    # --- 9. Ver métodos de pago soportados ---
    avail_step = Step(
        "9. Ver métodos de pago disponibles",
        "GET",
        f"{API_HOST}/users/{uid}/carts/{cart_id}/availablePayments?fields=FULL&salesApp=AppAndroid_{args.version_code}",
        headers=hdr_full,
    )
    print(avail_step.describe())
    if args.live:
        live_call(avail_step.method, avail_step.url, headers=avail_step.headers)

    # --- 10. ¿Tiene tarjeta guardada? ---
    saved_step = Step(
        "10. Ver si tiene tarjeta/método de pago guardado",
        "GET",
        f"{API_HOST}/users/{uid}/paymentdetails?saved=true&fields=FULL",
        headers=hdr_full,
    )
    print(saved_step.describe())
    payment_id = None
    if args.live:
        resp, body = live_call(saved_step.method, saved_step.url, headers=saved_step.headers)
        payments = body.get("payments", [])
        has_payment = resp.status_code == 200 and len(payments) > 0
        if has_payment:
            payment_id = payments[0]["id"]
    else:
        has_payment = args.simulate_has_payment
        if has_payment:
            payment_id = "PAYMENT_ID_DE_EJEMPLO"
        print(f"  -> (dry-run) simulando has_payment={has_payment}; usa --simulate-has-payment para ver la otra rama.")

    if not has_payment:
        print("\n[=] No tiene un método de pago guardado -> NO SE PAGA. Flujo terminado aquí.")
        return 0

    print(f"\n[=] Sí tiene método de pago guardado (id={payment_id}) -> continúa a pagar.")

    # --- 11. Asociar la tarjeta al carrito ---
    attach_step = Step(
        "11. Asociar la tarjeta guardada al carrito",
        "PUT",
        f"{API_HOST}/users/{uid}/carts/{cart_id}/paymentdetails?paymentDetailsId={payment_id}",
        headers=hdr_full,
    )
    print(attach_step.describe())
    if args.live:
        live_call(attach_step.method, attach_step.url, headers=attach_step.headers)

    # --- 12. Crear la orden (PAGO REAL) ---
    order_step = Step(
        "12. Crear la orden (PAGO REAL)",
        "POST",
        f"{API_HOST}/users/{uid}/orders",
        headers={**hdr_full, "Content-Type": "application/x-www-form-urlencoded"},
        data={"cartId": cart_id, "fields": "FULL", "securityCode": args.security_code, "salesApp": f"AppAndroid_{args.version_code}"},
    )
    print(order_step.describe())
    print("\n[!] Este paso crea una orden real: COBRA dinero de verdad en tu tarjeta.")
    print("[i] Nota: en la captura real este paso puede responder 400 'Pago bloqueado por Decision Manager'")
    print("    (motor antifraude del lado del servidor), aun con credenciales y tarjeta válidas.")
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
    live_call(order_step.method, order_step.url, headers=order_step.headers, data=order_step.data)
    return 0


if __name__ == "__main__":
    sys.exit(main())
