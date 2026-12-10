#!/usr/bin/env python3
"""Cambia el limite de FPS de Fortnite Mobile editando GameUserSettings.ini por ADB.

Uso:
    python unlock_fps.py            # pone 120 FPS
    python unlock_fps.py --fps 90
    python unlock_fps.py --restore  # vuelve a la copia de seguridad

Requisitos: Python 3, adb (platform-tools) en el PATH, depuracion USB activada.
"""
import argparse
import re
import subprocess
import sys
from pathlib import Path

PKG = "com.epicgames.fortnite"
BASE = f"/sdcard/Android/data/{PKG}/files"
SECTION = "[/Script/FortniteGame.FortGameUserSettings]"
KEYS = ("FrameRateLimit", "MobileFrameRateLimit")
BACKUP = Path(__file__).with_name("GameUserSettings.ini.bak")


def adb(*args, check=True):
    try:
        r = subprocess.run(["adb", *args], capture_output=True, text=True)
    except FileNotFoundError:
        sys.exit("No encuentro 'adb'. Instala platform-tools de Google y ponlo en el PATH.")
    if check and r.returncode != 0:
        sys.exit(f"adb {' '.join(args)} fallo:\n{r.stderr or r.stdout}")
    return r.stdout.strip()


def find_ini():
    out = adb("shell", f"find {BASE} -name GameUserSettings.ini 2>/dev/null", check=False)
    paths = [p.strip() for p in out.splitlines() if p.strip()]
    if not paths:
        sys.exit(
            "No encontre GameUserSettings.ini. Abre Fortnite una vez, entra a Ajustes y "
            "cambia algo de Video para que se genere, y vuelve a ejecutar."
        )
    android = [p for p in paths if "/Android/" in p]
    return (android or paths)[0]


def set_fps(text, fps):
    nl = "\r\n" if "\r\n" in text else "\n"
    lines = text.splitlines()
    value = f"{fps}.000000"
    for key in KEYS:
        pat = re.compile(rf"^{key}\s*=", re.I)
        hit = False
        for i, line in enumerate(lines):
            if pat.match(line):
                lines[i] = f"{key}={value}"
                hit = True
        if not hit and key == "FrameRateLimit":
            if SECTION in lines:
                lines.insert(lines.index(SECTION) + 1, f"{key}={value}")
            else:
                lines += ["", SECTION, f"{key}={value}"]
    return nl.join(lines) + nl


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--fps", type=int, default=120)
    ap.add_argument("--restore", action="store_true")
    a = ap.parse_args()

    if "device" not in adb("devices").split("\n", 1)[-1]:
        sys.exit("No veo el telefono. Conectalo, activa Depuracion USB y acepta el aviso.")

    remote = find_ini()
    print("Archivo:", remote)
    adb("shell", f"am force-stop {PKG}", check=False)

    if a.restore:
        if not BACKUP.exists():
            sys.exit("No hay copia de seguridad.")
        adb("push", str(BACKUP), remote)
        print("Restaurado.")
        return

    work = Path(__file__).with_name("GameUserSettings.ini")
    adb("pull", remote, str(work))
    original = work.read_text(encoding="utf-8", errors="replace")
    if not BACKUP.exists():
        BACKUP.write_text(original, encoding="utf-8", newline="")
        print("Copia de seguridad:", BACKUP)

    work.write_text(set_fps(original, a.fps), encoding="utf-8", newline="")
    adb("push", str(work), remote)
    print(f"Listo: limite de {a.fps} FPS. Abre Fortnite y mira Ajustes > Video.")


if __name__ == "__main__":
    main()
