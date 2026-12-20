#!/usr/bin/env python3
"""Backend del Monedero Naranja (stdlib, sin dependencias).

Sirve static/index.html y expone la API que espera el HTML:
  POST /api/auth/login              {usuario,password}            -> {token}
  POST /api/auth/registro           {correo,password}             -> {token}
  POST /api/monedero/consulta-monederos {id_user}        (Bearer) -> {numero_monedero}
  POST /api/monedero/consulta-saldo {id_user,numero_monedero}     -> {saldo,timbres,tarjeta}
  POST /api/monedero/generar-qr     {id_user,numero_monedero}     -> {qr,expira_en}

Las credenciales de La Comer viven solo en el servidor (variables de entorno):
  LACOMER_TOKEN, LACOMER_APPKEY, LACOMER_APPTOKEN
Opcional: PORT (8000), HOST (127.0.0.1), USERS_FILE (users.json)
"""
import hashlib, hmac, json, os, secrets, threading, time
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from pathlib import Path

import lacomer_client as lc

ROOT = Path(__file__).parent
USERS_FILE = Path(os.environ.get("USERS_FILE", ROOT / "users.json"))
SESSION_TTL = 7 * 24 * 3600
QR_TTL = 25
_lock = threading.Lock()
_sessions = {}  # token -> (email, expira)


def _load():
    return json.loads(USERS_FILE.read_text()) if USERS_FILE.exists() else {}


def _hash(pw, salt):
    return hashlib.scrypt(pw.encode(), salt=bytes.fromhex(salt), n=2**14, r=8, p=1).hex()


def register(email, pw):
    email = email.strip().lower()
    with _lock:
        users = _load()
        if email in users:
            raise ApiError(409, "Ese correo ya está registrado")
        salt = secrets.token_hex(16)
        users[email] = {"salt": salt, "hash": _hash(pw, salt)}
        USERS_FILE.write_text(json.dumps(users))
    return new_session(email)


def login(email, pw):
    u = _load().get(email.strip().lower())
    if not u or not hmac.compare_digest(u["hash"], _hash(pw, u["salt"])):
        raise ApiError(401, "Usuario o contraseña incorrectos")
    return new_session(email.strip().lower())


def new_session(email):
    t = secrets.token_urlsafe(32)
    _sessions[t] = (email, time.time() + SESSION_TTL)
    return {"token": t}


class ApiError(Exception):
    def __init__(self, code, msg):
        self.code, self.msg = code, msg


def _id(body):
    try:
        return int(str(body.get("id_user", "")).strip())
    except ValueError:
        raise ApiError(400, "ID de usuario inválido")


def _card(body):
    c = str(body.get("numero_monedero", "")).strip()
    if not c.isdigit():
        raise ApiError(400, "Número de monedero inválido")
    return c


def upstream(fn, *a):
    try:
        return fn(*a)
    except lc.UpstreamError as e:
        raise ApiError(502, f"La Comer: {e}")


def consulta_monederos(b):
    ms = upstream(lc.consulta_monederos, _id(b))
    if not ms:
        raise ApiError(404, "No se encontró ningún monedero para ese ID")
    m = next((x for x in ms if x.get("favorito")), ms[0])
    return {"numero_monedero": m["numeroMonedero"]}


def consulta_saldo(b):
    card = _card(b)
    rows = upstream(lc.consulta_saldo, _id(b), card)
    saldo = next((r["saldo"] for r in rows if r.get("tipo") == 1), 0)
    timbres = next((r["saldo"] for r in rows if r.get("tipo") == 2), 0)
    return {"saldo": saldo, "timbres": int(timbres), "tarjeta": f"{card} - Digital"}


def generar_qr(b):
    return {"qr": upstream(lc.pagar, _id(b), _card(b)), "expira_en": QR_TTL}


ROUTES = {
    "/api/monedero/consulta-monederos": consulta_monederos,
    "/api/monedero/consulta-saldo": consulta_saldo,
    "/api/monedero/generar-qr": generar_qr,
}


class H(BaseHTTPRequestHandler):
    def _send(self, code, obj=None, raw=None, ctype="application/json; charset=utf-8"):
        data = raw if raw is not None else json.dumps(obj, ensure_ascii=False).encode()
        self.send_response(code)
        self.send_header("Content-Type", ctype)
        self.send_header("Content-Length", str(len(data)))
        self.send_header("Cache-Control", "no-store")
        self.end_headers()
        self.wfile.write(data)

    def do_GET(self):
        if self.path in ("/", "/index.html"):
            return self._send(200, raw=(ROOT / "static/index.html").read_bytes(),
                              ctype="text/html; charset=utf-8")
        self._send(404, {"mensaje": "No encontrado"})

    def do_POST(self):
        try:
            n = int(self.headers.get("Content-Length") or 0)
            body = json.loads(self.rfile.read(n) or b"{}")
            if not isinstance(body, dict):
                raise ApiError(400, "JSON inválido")
            path = self.path.split("?")[0]
            if path == "/api/auth/login":
                res = login(str(body.get("usuario", "")), str(body.get("password", "")))
            elif path == "/api/auth/registro":
                res = register(str(body.get("correo", "")), str(body.get("password", "")))
            elif path in ROUTES:
                tok = self.headers.get("Authorization", "").removeprefix("Bearer ").strip()
                s = _sessions.get(tok)
                if not s or s[1] < time.time():
                    raise ApiError(401, "Sesión no válida")
                res = ROUTES[path](body)
            else:
                raise ApiError(404, "No encontrado")
            self._send(200, res)
        except ApiError as e:
            self._send(e.code, {"mensaje": e.msg})
        except (json.JSONDecodeError, UnicodeDecodeError):
            self._send(400, {"mensaje": "JSON inválido"})
        except KeyError as e:
            self._send(500, {"mensaje": f"Falta configurar {e.args[0]} en el servidor"})


if __name__ == "__main__":
    host, port = os.environ.get("HOST", "127.0.0.1"), int(os.environ.get("PORT", 8000))
    print(f"Monedero Naranja en http://{host}:{port}")
    ThreadingHTTPServer((host, port), H).serve_forever()
