#!/usr/bin/env python3
"""Flujo del Monedero Naranja (La Comer) recreado a partir de los HAR capturados.

1) consulta-monederos -> lista monederos del cliente
2) consulta-saldo     -> saldo / timbres del monedero
3) pagar              -> genera el código de pago ("<monedero>-<8 dígitos>")

Credenciales: archivo .env junto al script o variables de entorno:
  LACOMER_TOKEN      Bearer JWT de la app
  LACOMER_APPKEY     valor de x-vtex-api-appkey
  LACOMER_APPTOKEN   valor de x-vtex-api-apptoken
Uso: python3 lacomer_client.py ID_CLIENTE [--pagar]
"""
import json, os, sys, urllib.request, urllib.error



def _load_env(path=os.path.join(os.path.dirname(os.path.abspath(__file__)), ".env")):
    """Lee .env (CLAVE=valor) sin pisar variables ya definidas."""
    if os.path.exists(path):
        for line in open(path, encoding="utf-8"):
            k, sep, v = line.strip().partition("=")
            if sep and not k.startswith("#"):
                os.environ.setdefault(k.strip(), v.strip())


_load_env()
BASE = "https://mwapp03.lacomer.com.mx/cache/giftcards/monedero-naranja/api/monedero"


class UpstreamError(Exception):
    pass


def post(path, body):
    req = urllib.request.Request(
        f"{BASE}/{path}",
        data=json.dumps(body).encode(),
        method="POST",
        headers={
            "User-Agent": "Dart/3.11 (dart:io)",
            "Content-Type": "application/json",
            "Authorization": f"Bearer {os.environ['LACOMER_TOKEN']}",
            "x-vtex-api-appkey": os.environ["LACOMER_APPKEY"],
            "x-vtex-api-apptoken": os.environ["LACOMER_APPTOKEN"],
        },
    )
    try:
        with urllib.request.urlopen(req, timeout=30) as r:
            res = json.load(r)
    except urllib.error.HTTPError as e:
        raise UpstreamError(f"HTTP {e.code} en {path}: {e.read().decode(errors='replace')[:200]}")
    except (urllib.error.URLError, TimeoutError) as e:
        raise UpstreamError(f"sin conexión ({e})")
    if res.get("hasError"):
        raise UpstreamError(res.get("message") or "error desconocido")
    return res


def consulta_monederos(id_cliente):
    return post("consulta-monederos", {"idCliente": id_cliente})["data"]


def consulta_saldo(id_cliente, monedero, force=True):
    return post("consulta-saldo", {"force": force, "ticket": None,
                                   "idCliente": id_cliente, "monederoNaranja": monedero})["data"]


def pagar(id_cliente, monedero):
    return post("pagar", {"force": False, "ticket": None,
                          "idCliente": id_cliente, "monederoNaranja": monedero})["data"]


def _cli(cid):
    monederos = consulta_monederos(cid)
    print("Monederos:", json.dumps(monederos, indent=2, ensure_ascii=False))
    mon = next((m for m in monederos if m.get("favorito")), monederos[0])["numeroMonedero"]
    for s in consulta_saldo(cid, mon):
        print(f"{s['descripcion']}: {s['saldo']} (timbres={s['timbres']})")
    if "--pagar" in sys.argv:
        print("Código de pago:", pagar(cid, mon))


if __name__ == "__main__":
    if len(sys.argv) < 2:
        sys.exit(__doc__)
    try:
        _cli(int(sys.argv[1]))
    except UpstreamError as e:
        sys.exit(str(e))
