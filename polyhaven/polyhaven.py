#!/usr/bin/env python3
"""Cliente de Poly Haven (https://api.polyhaven.com): texturas, modelos 3D y HDRIs CC0, sin API key.

Uso:
  python polyhaven.py list textures [--category brick] [--search wood]
  python polyhaven.py info rock_boulder_cracked
  python polyhaven.py download rock_boulder_cracked --res 1k --fmt jpg --out ./assets
"""
import argparse, json, os, sys, urllib.parse, urllib.request

API = "https://api.polyhaven.com"
UA = "apkk-polyhaven-client"  # Poly Haven pide un User-Agent identificable


def get(path, **params):
    q = {k: v for k, v in params.items() if v}
    url = f"{API}{path}" + (f"?{urllib.parse.urlencode(q)}" if q else "")
    req = urllib.request.Request(url, headers={"User-Agent": UA})
    with urllib.request.urlopen(req, timeout=30) as r:
        return json.load(r)


def list_assets(kind="textures", category=None):
    return get("/assets", t=kind, c=category)


def info(asset_id):
    return get(f"/info/{asset_id}")


def files(asset_id):
    return get(f"/files/{asset_id}")


def save(url, dest):
    os.makedirs(os.path.dirname(dest), exist_ok=True)
    req = urllib.request.Request(url, headers={"User-Agent": UA})
    with urllib.request.urlopen(req, timeout=120) as r, open(dest, "wb") as f:
        f.write(r.read())


def download(asset_id, res="1k", fmt="jpg", out="assets"):
    """Textura PBR: descarga cada mapa (Diffuse, Rough, nor_gl...). Modelo: gltf + recursos."""
    data = files(asset_id)
    base = os.path.join(out, asset_id)
    got = []
    if info(asset_id).get("type") == 2:  # modelo 3D (0=HDRI, 1=textura, 2=modelo)
        g = data["gltf"][res][("gltf")]
        save(g["url"], os.path.join(base, os.path.basename(g["url"])))
        got.append(g["url"])
        for rel, inc in g.get("include", {}).items():
            save(inc["url"], os.path.join(base, rel))
            got.append(inc["url"])
    else:  # textura
        for mapname, resolutions in data.items():
            if mapname in ("blend", "gltf", "usd", "fbx", "mtlx") or res not in resolutions:
                continue
            entry = resolutions[res].get(fmt)
            if entry:
                save(entry["url"], os.path.join(base, f"{mapname}_{res}.{fmt}"))
                got.append(entry["url"])
    return got


def main():
    p = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    s = p.add_subparsers(dest="cmd", required=True)
    l = s.add_parser("list"); l.add_argument("type", choices=["hdris", "textures", "models"])
    l.add_argument("--category"); l.add_argument("--search")
    i = s.add_parser("info"); i.add_argument("id")
    d = s.add_parser("download"); d.add_argument("id")
    d.add_argument("--res", default="1k"); d.add_argument("--fmt", default="jpg"); d.add_argument("--out", default="assets")
    a = p.parse_args()

    if a.cmd == "list":
        for k, v in list_assets(a.type, a.category).items():
            if not a.search or a.search.lower() in (k + v["name"]).lower():
                print(f"{k:35} {v['name']}")
    elif a.cmd == "info":
        print(json.dumps(info(a.id), indent=2))
    else:
        urls = download(a.id, a.res, a.fmt, a.out)
        print(f"{len(urls)} archivos en {os.path.join(a.out, a.id)}")


if __name__ == "__main__":
    sys.exit(main())
