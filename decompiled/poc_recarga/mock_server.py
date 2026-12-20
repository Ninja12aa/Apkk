#!/usr/bin/env python3
"""
mock_server.py
----------------
Servidor HTTP local que SIMULA el backend de ClaroID/Telcel, reproduciendo
el shape de request/response documentado en el análisis estático del APK
(ANALISIS_FLUJO_AUTH_RECARGA.md). No se conecta a ningún servidor real de
Telcel/Claro: es un doble (mock) para fines didácticos y de reproducción
del flujo, sin usar credenciales, API-keys ni endpoints reales.

Endpoints simulados:
  POST /claroID/oauth2/token            -> login con usuario/password
  POST /claroID/telcel/oauth2/token     -> token/refresh anónimo
  POST /recharge                        -> recarga (requiere Bearer válido)

Uso:
  python3 mock_server.py
  (escucha en http://127.0.0.1:8765)
"""

import json
import secrets
import time
from http.server import BaseHTTPRequestHandler, HTTPServer

HOST, PORT = "127.0.0.1", 8765
FAKE_API_KEY = "demo-x-api-key-0000"  # valor ficticio, solo para el mock

# "Base de datos" en memoria de tokens emitidos (simula el storage del backend)
ISSUED_TOKENS = {}          # access_token -> {exp, anonymous, refresh_token}
ANON_SEED_REFRESH = "anon-seed-refresh-000"  # refresh_token "semilla" simulado
ISSUED_TOKENS_BY_REFRESH = {ANON_SEED_REFRESH: {"anonymous": True}}


def _issue_token(anonymous: bool) -> dict:
    access_token = f"acc_{secrets.token_hex(8)}"
    refresh_token = f"ref_{secrets.token_hex(8)}"
    ISSUED_TOKENS[access_token] = {
        "exp": time.time() + 300,
        "anonymous": anonymous,
    }
    ISSUED_TOKENS_BY_REFRESH[refresh_token] = {"anonymous": anonymous}
    return {
        "access_token": access_token,
        "expires_in": 300,
        "id_token": f"id_{secrets.token_hex(4)}",
        "refresh_token": refresh_token,
        "token_type": "Bearer",
        "tokenOperation": "LOGIN" if not anonymous else "ANONYMOUS",
        "isAnonymousToken": anonymous,
        "level": "FULL" if not anonymous else "ANON",
    }


class Handler(BaseHTTPRequestHandler):
    def log_message(self, fmt, *args):
        print(f"[mock-server] {self.address_string()} - {fmt % args}")

    def _send_json(self, code, payload):
        body = json.dumps(payload).encode("utf-8")
        self.send_response(code)
        self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)

    def _read_json_body(self):
        length = int(self.headers.get("Content-Length", 0))
        raw = self.rfile.read(length) if length else b"{}"
        try:
            return json.loads(raw or b"{}")
        except json.JSONDecodeError:
            return {}

    def _check_api_key(self):
        return self.headers.get("x-api-key") == FAKE_API_KEY

    def do_POST(self):
        if self.path == "/claroID/oauth2/token":
            return self._handle_login()
        if self.path == "/claroID/telcel/oauth2/token":
            return self._handle_anonymous()
        if self.path == "/recharge":
            return self._handle_recharge()
        self._send_json(404, {"responseCode": -1, "responseMessage": "not found"})

    # --- /claroID/oauth2/token --------------------------------------
    def _handle_login(self):
        if not self._check_api_key():
            return self._send_json(401, {"responseCode": -1, "responseMessage": "x-api-key inválida"})
        body = self._read_json_body()
        username = body.get("username")
        password = body.get("password")
        if not username or not password:
            return self._send_json(400, {"responseCode": -1, "responseMessage": "username/password requeridos"})
        # En este mock aceptamos cualquier credencial no vacía (fines didácticos).
        return self._send_json(200, _issue_token(anonymous=False))

    # --- /claroID/telcel/oauth2/token ---------------------------------
    def _handle_anonymous(self):
        if not self._check_api_key():
            return self._send_json(401, {"responseCode": -1, "responseMessage": "x-api-key inválida"})
        body = self._read_json_body()
        if body.get("grant_type") != "refresh_token":
            return self._send_json(400, {"responseCode": -1, "responseMessage": "grant_type inválido"})
        refresh_token = body.get("refresh_token")
        if refresh_token not in ISSUED_TOKENS_BY_REFRESH:
            return self._send_json(401, {"responseCode": -1, "responseMessage": "Refresh Token Anonymous has been revoked"})
        return self._send_json(200, _issue_token(anonymous=True))

    # --- /recharge ----------------------------------------------------
    def _handle_recharge(self):
        if not self._check_api_key():
            return self._send_json(401, {"responseCode": -1, "responseMessage": "x-api-key inválida"})
        auth = self.headers.get("Authorization", "")
        if not auth.startswith("Bearer "):
            return self._send_json(401, {"responseCode": -1, "responseMessage": "Authorization requerido"})
        token = auth.removeprefix("Bearer ")
        info = ISSUED_TOKENS.get(token)
        if not info:
            return self._send_json(401, {
                "responseCode": -1, "responseMessage": "Ocurrio un error inesperado",
                "responseSubject": "Error", "timeStamp": "", "externalId": "",
                "transId": "", "messageType": 0, "requestBodyErrors": [], "pendingAmount": None,
            })
        if info["exp"] < time.time():
            return self._send_json(401, {"responseCode": -1, "responseMessage": "Token expired"})

        body = self._read_json_body()
        amount = body.get("amount") or body.get("monto")
        msisdn = body.get("msisdn") or body.get("phoneNumber")
        if amount is None or msisdn is None:
            return self._send_json(400, {
                "responseCode": -1, "responseMessage": "amount/msisdn requeridos",
                "requestBodyErrors": ["amount", "msisdn"],
            })

        # Nota: aquí reproducimos el hallazgo del análisis: la validación
        # del token NO depende del monto/plan elegido -- solo se valida
        # que el Bearer sea válido, sin importar qué "amount" venga.
        return self._send_json(200, {
            "responseCode": 0,
            "responseMessage": "Recarga exitosa (simulada)",
            "responseSubject": "OK",
            "timeStamp": str(time.time()),
            "externalId": secrets.token_hex(6),
            "transId": secrets.token_hex(6),
            "messageType": 1,
            "requestBodyErrors": [],
            "pendingAmount": None,
            "amountCharged": amount,
            "msisdn": msisdn,
            "usedTokenWasAnonymous": info["anonymous"],
        })


def main():
    server = HTTPServer((HOST, PORT), Handler)
    print(f"[mock-server] escuchando en http://{HOST}:{PORT}")
    print(f"[mock-server] x-api-key esperada: {FAKE_API_KEY}")
    print(f"[mock-server] refresh_token anónimo semilla (para pruebas): {ANON_SEED_REFRESH}")
    try:
        server.serve_forever()
    except KeyboardInterrupt:
        pass


if __name__ == "__main__":
    main()
