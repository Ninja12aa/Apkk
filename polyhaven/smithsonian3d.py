#!/usr/bin/env python3
"""Cliente de Smithsonian Open Access 3D (api.si.edu + 3d-api.si.edu): escaneos de museo, mayormente CC0.

Clave: api.data.gov (gratis, https://api.data.gov/signup). Se lee de SMITHSONIAN_API_KEY;
sin ella usa DEMO_KEY (compartida, con límite muy bajo: unas 30 peticiones/hora).

Uso:
  python smithsonian3d.py search triceratops [--rows 20]
  python smithsonian3d.py info <id>               # lista los archivos disponibles
  python smithsonian3d.py download <id> --category "Low resolution" --type gltf --out ./assets
"""
import argparse, io, json, os, sys, urllib.error, urllib.parse, urllib.request, zipfile

API = "https://api.si.edu/openaccess/api/v1.0"
UA = "apkk-smithsonian-client"


def _get(path, **params):
    key = os.environ.get("SMITHSONIAN_API_KEY", "DEMO_KEY")
    q = {k: v for k, v in params.items() if v not in (None, "")}
    url = f"{API}{path}" + (f"?{urllib.parse.urlencode(q)}" if q else "")
    req = urllib.request.Request(url, headers={"User-Agent": UA, "X-Api-Key": key})
    try:
        with urllib.request.urlopen(req, timeout=60) as r:
            d = json.load(r)
    except urllib.error.HTTPError as e:
        d = json.load(e) if e.headers.get("content-type", "").startswith("application/json") else {}
        if e.code == 429 or d.get("error", {}).get("code") == "OVER_RATE_LIMIT":
            raise SystemExit("Límite de peticiones excedido (DEMO_KEY es compartida). Usa tu propia SMITHSONIAN_API_KEY.")
        raise SystemExit(f"Smithsonian respondió {e.code}")
    if "error" in d:
        raise SystemExit(f"Smithsonian: {d['error'].get('message', d['error'])}")
    return d


def _models(row):
    c = row["content"]["descriptiveNonRepeating"]
    return [m for m in c.get("online_media", {}).get("media", []) if m.get("type") == "3d_voyager"]


def search(q, rows=20, start=0):
    """Devuelve solo registros que tienen modelo 3D (filtro del lado del cliente)."""
    d = _get("/search", q=q, rows=rows, start=start)
    return [r for r in d["response"]["rows"] if _models(r)]


def info(record_id):
    row = _get(f"/content/{record_id}")["response"]
    ms = _models(row)
    if not ms:
        raise SystemExit("Ese registro no tiene modelo 3D.")
    return row, ms[0]


def download(record_id, category="Low resolution", ftype="gltf", out="assets"):
    row, m = info(record_id)
    lic = m.get("usage", {}).get("access", "?")
    cands = [r for r in m.get("resources", []) if r.get("category") == category
             and r.get("type") == "3D mesh"
             and (r.get("attributes") or [{}])[0].get("MODEL_FILE_TYPE", "").lower() == ftype]
    if not cands:
        raise SystemExit("No hay archivo con esa combinación. Mira `info` para las opciones.")
    res = cands[0]
    dest = os.path.join(out, record_id)
    os.makedirs(dest, exist_ok=True)
    req = urllib.request.Request(res["url"], headers={"User-Agent": UA})
    with urllib.request.urlopen(req, timeout=600) as r:
        blob = r.read()
    if zipfile.is_zipfile(io.BytesIO(blob)):
        root = os.path.realpath(dest)
        with zipfile.ZipFile(io.BytesIO(blob)) as z:
            for n in z.namelist():  # evita path traversal
                if not os.path.realpath(os.path.join(dest, n)).startswith(root + os.sep) and not n.endswith("/"):
                    raise SystemExit(f"Entrada de zip sospechosa: {n}")
            z.extractall(dest)
    else:
        with open(os.path.join(dest, res["filename"]), "wb") as f:
            f.write(blob)
    with open(os.path.join(dest, "LICENSE.txt"), "w") as f:
        f.write(f"{res.get('name','')}\nLicencia: {lic}\nFuente: {row['content']['descriptiveNonRepeating'].get('record_link','')}\n")
    return dest


def main():
    p = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    s = p.add_subparsers(dest="cmd", required=True)
    a = s.add_parser("search"); a.add_argument("query"); a.add_argument("--rows", type=int, default=20)
    i = s.add_parser("info"); i.add_argument("id")
    d = s.add_parser("download"); d.add_argument("id"); d.add_argument("--category", default="Low resolution")
    d.add_argument("--type", default="gltf"); d.add_argument("--out", default="assets")
    a = p.parse_args()
    if a.cmd == "search":
        for r in search(a.query, a.rows):
            m = _models(r)[0]
            print(f"{r['id']:48} {r['title'][:45]:45} {m.get('usage',{}).get('access','?')}")
    elif a.cmd == "info":
        row, m = info(a.id)
        print(row["title"], "|", m.get("usage", {}).get("access"))
        for r in m.get("resources", []):
            at = (r.get("attributes") or [{}])
            size = next((x["FILE_SIZE"] for x in r.get("attributes", []) if "FILE_SIZE" in x), 0)
            print(f"  {r.get('category','?'):16} {at[0].get('MODEL_FILE_TYPE','?'):6} {size/1e6:8.1f} MB  {r.get('type')}")
    else:
        print("Guardado en", download(a.id, a.category, a.type, a.out))


if __name__ == "__main__":
    sys.exit(main())
