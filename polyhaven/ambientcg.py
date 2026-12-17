#!/usr/bin/env python3
"""Cliente de ambientCG (https://ambientcg.com/api/v2): materiales PBR, HDRIs y modelos CC0. Sin API key.

Uso:
  python ambientcg.py search brick [--type Material|HDRI|3DModel] [--count 10]
  python ambientcg.py download Bricks011 --attr 1K-JPG --out ./assets
"""
import argparse, io, json, os, sys, urllib.parse, urllib.request, zipfile

API = "https://ambientcg.com/api/v2/full_json"
UA = "apkk-ambientcg-client"


def _open(url):
    return urllib.request.urlopen(urllib.request.Request(url, headers={"User-Agent": UA}), timeout=300)


def search(q="", type="Material", count=10, asset_id=None):
    p = {"type": type, "limit": count, "include": "downloadData"}
    if asset_id:
        p["id"] = asset_id
    elif q:
        p["q"] = q
    with _open(f"{API}?{urllib.parse.urlencode(p)}") as r:
        return json.load(r).get("foundAssets", [])


def downloads(asset):
    z = asset["downloadFolders"]["default"]["downloadFiletypeCategories"]
    return {d["attribute"]: d for cat in z.values() for d in cat["downloads"]}


def download(asset_id, attr="1K-JPG", out="assets"):
    found = [a for a in search(asset_id=asset_id, type="") if a["assetId"] == asset_id]
    if not found:
        raise SystemExit(f"No existe el asset {asset_id}")
    dl = downloads(found[0])
    if attr not in dl:
        raise SystemExit(f"'{attr}' no disponible; hay: {', '.join(dl)}")
    with _open(dl[attr]["fullDownloadPath"]) as r:
        blob = r.read()
    dest = os.path.join(out, asset_id)
    os.makedirs(dest, exist_ok=True)
    root = os.path.realpath(dest)
    with zipfile.ZipFile(io.BytesIO(blob)) as z:
        for n in z.namelist():  # evita path traversal
            if not os.path.realpath(os.path.join(dest, n)).startswith(root + os.sep):
                raise SystemExit(f"Entrada de zip sospechosa: {n}")
        z.extractall(dest)
    return dest


def main():
    p = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    s = p.add_subparsers(dest="cmd", required=True)
    a = s.add_parser("search"); a.add_argument("query"); a.add_argument("--type", default="Material"); a.add_argument("--count", type=int, default=10)
    d = s.add_parser("download"); d.add_argument("id"); d.add_argument("--attr", default="1K-JPG"); d.add_argument("--out", default="assets")
    a = p.parse_args()
    if a.cmd == "search":
        for x in search(a.query, a.type, a.count):
            print(f"{x['assetId']:25} {x['displayName']:30} {', '.join(list(downloads(x))[:4])}")
    else:
        print("Guardado en", download(a.id, a.attr, a.out))


if __name__ == "__main__":
    sys.exit(main())
