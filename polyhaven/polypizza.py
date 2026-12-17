#!/usr/bin/env python3
"""Cliente de Poly Pizza (https://poly.pizza): modelos low-poly CC0 y CC-BY (.glb).

Requiere API key gratuita (poly.pizza/settings/api) en la variable POLY_PIZZA_KEY.
NOTA: escrito según la documentación pública; no se pudo probar con una clave real.
Los modelos CC-BY exigen atribución: `search` la muestra y `download` la guarda en un .txt.

Uso:
  python polypizza.py search dinosaur [--category Animals] [--animated] [--limit 10]
  python polypizza.py info <id>
  python polypizza.py download <id> --out ./assets
"""
import argparse, json, os, sys, urllib.error, urllib.parse, urllib.request

API = "https://api.poly.pizza/v1.1"
UA = "apkk-polypizza-client"


def _key():
    k = os.environ.get("POLY_PIZZA_KEY")
    if not k:
        raise SystemExit("Falta POLY_PIZZA_KEY (API key gratuita de poly.pizza).")
    return k


def _get(path, **params):
    q = {k: v for k, v in params.items() if v not in (None, "", False)}
    url = f"{API}{path}" + (f"?{urllib.parse.urlencode(q)}" if q else "")
    req = urllib.request.Request(url, headers={"User-Agent": UA, "x-auth-token": _key()})
    try:
        with urllib.request.urlopen(req, timeout=30) as r:
            return json.load(r)
    except urllib.error.HTTPError as e:
        raise SystemExit(f"Poly Pizza respondió {e.code}: {e.read()[:200].decode(errors='replace')}")


def search(keyword, category=None, animated=False, limit=10, page=0):
    d = _get(f"/search/{urllib.parse.quote(keyword)}", Category=category,
             Animated="true" if animated else None, Limit=limit, Page=page)
    return d.get("results", d if isinstance(d, list) else [])


def info(model_id):
    return _get(f"/model/{model_id}")


def download(model_id, out="assets"):
    m = info(model_id)
    url = m.get("Download")
    if not url:
        raise SystemExit("El modelo no trae URL de descarga.")
    dest = os.path.join(out, model_id)
    os.makedirs(dest, exist_ok=True)
    # el archivo está en un CDN: sin la cabecera de la API key
    with urllib.request.urlopen(urllib.request.Request(url, headers={"User-Agent": UA}), timeout=120) as r:
        data = r.read()
    with open(os.path.join(dest, f"{model_id}.glb"), "wb") as f:
        f.write(data)
    with open(os.path.join(dest, "LICENSE.txt"), "w") as f:
        f.write(f"{m.get('Title','')}\nLicencia: {m.get('Licence','?')}\nAtribucion: {m.get('Attribution','')}\n")
    return dest


def main():
    p = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    s = p.add_subparsers(dest="cmd", required=True)
    a = s.add_parser("search"); a.add_argument("keyword"); a.add_argument("--category"); a.add_argument("--animated", action="store_true"); a.add_argument("--limit", type=int, default=10)
    i = s.add_parser("info"); i.add_argument("id")
    d = s.add_parser("download"); d.add_argument("id"); d.add_argument("--out", default="assets")
    a = p.parse_args()
    if a.cmd == "search":
        for m in search(a.keyword, a.category, a.animated, a.limit):
            print(f"{m.get('ID','?'):12} {str(m.get('Title',''))[:35]:35} {m.get('Licence','?')}")
    elif a.cmd == "info":
        print(json.dumps(info(a.id), indent=2))
    else:
        print("Guardado en", download(a.id, a.out))


if __name__ == "__main__":
    sys.exit(main())
