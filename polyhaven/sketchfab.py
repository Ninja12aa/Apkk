#!/usr/bin/env python3
"""Cliente de Sketchfab (https://api.sketchfab.com/v3): modelos 3D.

Buscar no requiere clave. Descargar requiere un API token (sketchfab.com/settings#password)
en la variable de entorno SKETCHFAB_TOKEN. Cada modelo tiene su propia licencia: revísala.

Uso:
  python sketchfab.py search "wooden chair" [--license by] [--count 10]
  python sketchfab.py info <uid>
  python sketchfab.py download <uid> --fmt gltf --out ./assets
"""
import argparse, io, json, os, sys, urllib.error, urllib.parse, urllib.request, zipfile

API = "https://api.sketchfab.com/v3"
UA = "apkk-sketchfab-client"


def _req(url, token=None):
    h = {"User-Agent": UA}
    if token:
        h["Authorization"] = f"Token {token}"
    return urllib.request.Request(url, headers=h)


def get(path, token=None, **params):
    q = {k: v for k, v in params.items() if v not in (None, "")}
    url = f"{API}{path}" + (f"?{urllib.parse.urlencode(q)}" if q else "")
    with urllib.request.urlopen(_req(url, token), timeout=30) as r:
        return json.load(r)


def search(q, license=None, count=10, downloadable=True):
    """license: by, by-sa, by-nd, by-nc, by-nc-sa, by-nc-nd, cc0, ..."""
    d = get("/search", type="models", q=q, license=license, count=count,
            downloadable="true" if downloadable else None)
    return d["results"]


def info(uid):
    return get(f"/models/{uid}")


def download(uid, fmt="gltf", out="assets", token=None):
    token = token or os.environ.get("SKETCHFAB_TOKEN")
    if not token:
        raise SystemExit("Falta SKETCHFAB_TOKEN (la descarga requiere token de API).")
    try:
        links = get(f"/models/{uid}/download", token=token)
    except urllib.error.HTTPError as e:
        raise SystemExit(f"Sketchfab respondió {e.code}: modelo no descargable o token inválido.")
    if fmt not in links:
        raise SystemExit(f"Formato '{fmt}' no disponible; hay: {', '.join(links)}")
    dest = os.path.join(out, uid)
    os.makedirs(dest, exist_ok=True)
    # la URL firmada va a otro host: sin cabecera Authorization
    with urllib.request.urlopen(_req(links[fmt]["url"]), timeout=300) as r:
        blob = r.read()
    if zipfile.is_zipfile(io.BytesIO(blob)):
        with zipfile.ZipFile(io.BytesIO(blob)) as z:
            root = os.path.realpath(dest)
            for n in z.namelist():  # evita path traversal
                if not os.path.realpath(os.path.join(dest, n)).startswith(root + os.sep) and not n.endswith("/"):
                    raise SystemExit(f"Entrada de zip sospechosa: {n}")
            z.extractall(dest)
    else:
        with open(os.path.join(dest, f"{uid}.{fmt}"), "wb") as f:
            f.write(blob)
    return dest


def main():
    p = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    s = p.add_subparsers(dest="cmd", required=True)
    a = s.add_parser("search"); a.add_argument("query"); a.add_argument("--license"); a.add_argument("--count", type=int, default=10)
    i = s.add_parser("info"); i.add_argument("uid")
    d = s.add_parser("download"); d.add_argument("uid"); d.add_argument("--fmt", default="gltf", choices=["gltf", "glb", "usdz", "source"]); d.add_argument("--out", default="assets")
    a = p.parse_args()
    if a.cmd == "search":
        for m in search(a.query, a.license, a.count):
            print(f"{m['uid']}  {m['name'][:40]:40}  {(m.get('license') or {}).get('label','?')}")
    elif a.cmd == "info":
        print(json.dumps(info(a.uid), indent=2))
    else:
        print("Guardado en", download(a.uid, a.fmt, a.out))


if __name__ == "__main__":
    sys.exit(main())
