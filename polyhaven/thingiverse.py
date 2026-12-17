#!/usr/bin/env python3
"""Cliente de Thingiverse (https://api.thingiverse.com): modelos para impresión 3D (STL, a veces OBJ/3MF).

Requiere un App Token (thingiverse.com/apps/create) en la variable THINGIVERSE_TOKEN.
NOTA: escrito según la documentación pública; no se pudo probar con un token real
(sin token el servidor devuelve un desafío de Cloudflare). Cada cosa tiene su licencia: revísala.

Uso:
  python thingiverse.py search dinosaur [--count 10] [--sort popular]
  python thingiverse.py info <thing_id>
  python thingiverse.py download <thing_id> --out ./assets [--ext stl]
"""
import argparse, json, os, re, sys, urllib.error, urllib.parse, urllib.request

API = "https://api.thingiverse.com"
UA = "apkk-thingiverse-client"


def _token():
    t = os.environ.get("THINGIVERSE_TOKEN")
    if not t:
        raise SystemExit("Falta THINGIVERSE_TOKEN (App Token de thingiverse.com/apps/create).")
    return t


def _get(path, **params):
    q = {k: v for k, v in params.items() if v not in (None, "")}
    url = f"{API}{path}" + (f"?{urllib.parse.urlencode(q)}" if q else "")
    req = urllib.request.Request(url, headers={"User-Agent": UA, "Authorization": f"Bearer {_token()}"})
    try:
        with urllib.request.urlopen(req, timeout=30) as r:
            return json.load(r)
    except urllib.error.HTTPError as e:
        raise SystemExit(f"Thingiverse respondió {e.code}: token inválido o recurso no disponible.")


def search(term, count=10, page=1, sort="relevant"):
    d = _get(f"/search/{urllib.parse.quote(term)}", per_page=count, page=page, sort=sort, type="things")
    return d.get("hits", [])


def info(thing_id):
    return _get(f"/things/{thing_id}")


def files(thing_id):
    return _get(f"/things/{thing_id}/files")


def download(thing_id, out="assets", ext=None):
    t = info(thing_id)
    dest = os.path.join(out, str(thing_id))
    os.makedirs(dest, exist_ok=True)
    n = 0
    for f in files(thing_id):
        name = os.path.basename(f.get("name", "")) or f"{f['id']}"  # sin rutas del servidor
        name = re.sub(r"[^\w.\- ]", "_", name)
        if ext and not name.lower().endswith("." + ext.lower()):
            continue
        url = f.get("direct_url") or f.get("download_url")
        if not url:
            continue
        # el archivo va a un CDN/redirección: sin la cabecera Authorization
        req = urllib.request.Request(url, headers={"User-Agent": UA})
        if "api.thingiverse.com" in url:
            req.add_header("Authorization", f"Bearer {_token()}")
        with urllib.request.urlopen(req, timeout=300) as r, open(os.path.join(dest, name), "wb") as fh:
            fh.write(r.read())
        n += 1
    with open(os.path.join(dest, "LICENSE.txt"), "w") as fh:
        fh.write(f"{t.get('name','')}\nAutor: {(t.get('creator') or {}).get('name','?')}\n"
                 f"Licencia: {t.get('license','?')}\nFuente: {t.get('public_url','')}\n")
    return dest, n


def main():
    p = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    s = p.add_subparsers(dest="cmd", required=True)
    a = s.add_parser("search"); a.add_argument("term"); a.add_argument("--count", type=int, default=10); a.add_argument("--sort", default="relevant")
    i = s.add_parser("info"); i.add_argument("id")
    d = s.add_parser("download"); d.add_argument("id"); d.add_argument("--out", default="assets"); d.add_argument("--ext")
    a = p.parse_args()
    if a.cmd == "search":
        for h in search(a.term, a.count, sort=a.sort):
            print(f"{h.get('id','?'):10} {str(h.get('name',''))[:45]:45} {h.get('public_url','')}")
    elif a.cmd == "info":
        t = info(a.id)
        print(json.dumps({k: t.get(k) for k in ("id", "name", "license", "public_url", "like_count")}, indent=2))
    else:
        dest, n = download(a.id, a.out, a.ext)
        print(f"{n} archivos en {dest}")


if __name__ == "__main__":
    sys.exit(main())
