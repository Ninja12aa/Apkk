#!/usr/bin/env python3
"""Cliente de Objaverse 1.0 (dataset de ~800k modelos .glb de Sketchfab, en Hugging Face allenai/objaverse). Sin clave.

Licencias mezcladas (campo `license`: by, by-sa, by-nc, by-nc-sa, cc0...): casi todo exige atribución
y parte prohíbe uso comercial. Filtra con --license cc0 si necesitas libre de restricciones.

Los metadatos vienen en 160 fragmentos de ~4 MB; `search` los baja con caché en ~/.cache/apkk-objaverse
y recorre solo los que pidas (--shards), así no hace falta bajar los ~600 MB enteros.

Uso:
  python objaverse.py search dinosaur [--license cc0] [--shards 20] [--count 10]
  python objaverse.py download <uid> --out ./assets     # .glb + LICENSE.txt
"""
import argparse, gzip, json, os, re, sys, urllib.parse, urllib.request

HF = "https://huggingface.co/datasets/allenai/objaverse/resolve/main"
UA = "apkk-objaverse-client"
CACHE = os.path.expanduser("~/.cache/apkk-objaverse")


def _fetch(rel, cache=True):
    dest = os.path.join(CACHE, rel.replace("/", "_"))
    if cache and os.path.exists(dest):
        return open(dest, "rb").read()
    with urllib.request.urlopen(urllib.request.Request(f"{HF}/{rel}", headers={"User-Agent": UA}), timeout=300) as r:
        data = r.read()
    if cache:
        os.makedirs(CACHE, exist_ok=True)
        with open(dest, "wb") as f:
            f.write(data)
    return data


def paths():
    """uid -> ruta relativa del .glb en el dataset (≈20 MB, cacheado)."""
    return json.loads(gzip.decompress(_fetch("object-paths.json.gz")))


def shard_names():
    return sorted({p.split("/")[1] for p in paths().values()})


def shard(name):
    return json.loads(gzip.decompress(_fetch(f"metadata/{name}.json.gz")))


def search(term, license=None, shards=20, count=10):
    words = term.lower().split()
    out = []
    for name in shard_names()[:shards]:
        for uid, m in shard(name).items():
            if license and m.get("license") != license:
                continue
            hay = (m.get("name", "") + " " + " ".join(t.get("name", "") for t in m.get("tags", []))).lower()
            if all(w in hay for w in words):
                out.append(m)
                if len(out) >= count:
                    return out
    return out


def download(uid, out="assets"):
    if not re.fullmatch(r"[0-9a-f]{32}", uid):
        raise SystemExit("uid inválido (32 caracteres hexadecimales).")
    p = paths().get(uid)
    if not p:
        raise SystemExit("Ese uid no está en Objaverse.")
    meta = shard(p.split("/")[1]).get(uid, {})
    dest = os.path.join(out, uid)
    os.makedirs(dest, exist_ok=True)
    with open(os.path.join(dest, f"{uid}.glb"), "wb") as f:
        f.write(_fetch(p, cache=False))
    with open(os.path.join(dest, "LICENSE.txt"), "w") as f:
        f.write(f"{meta.get('name','')}\nAutor: {(meta.get('user') or {}).get('displayName','?')}\n"
                f"Licencia: {meta.get('license','?')}\nFuente: {meta.get('viewerUrl','')}\n")
    return dest


def main():
    p = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    s = p.add_subparsers(dest="cmd", required=True)
    a = s.add_parser("search"); a.add_argument("term"); a.add_argument("--license"); a.add_argument("--shards", type=int, default=20); a.add_argument("--count", type=int, default=10)
    d = s.add_parser("download"); d.add_argument("uid"); d.add_argument("--out", default="assets")
    a = p.parse_args()
    if a.cmd == "search":
        for m in search(a.term, a.license, a.shards, a.count):
            print(f"{m['uid']}  {m.get('name','')[:40]:40}  {m.get('license','?'):9} {m.get('viewerUrl','')}")
    else:
        print("Guardado en", download(a.uid, a.out))


if __name__ == "__main__":
    sys.exit(main())
