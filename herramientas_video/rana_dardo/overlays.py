import math
from PIL import Image, ImageDraw
from lib import *
from scenes import sparkle


def ov_hook(c, t, T, M):
    s = ease_back(t / 0.6)
    text(c, 'RANA DARDO', 540, 470, 118, (255, 226, 70), stroke=10, scale=s, shadow=10)
    text(c, '¿CÓMO LA USAN?', 540, 590, 70, (255, 255, 255), stroke=8, scale=ease_back((t - .3) / .5), shadow=8)


def ov_where(c, t, T, M):
    text(c, 'CHOCÓ, COLOMBIA', 540, 440, 76, (255, 255, 255), stroke=9, scale=ease_back((t - .4) / .5), shadow=7)
    text(c, 'PUEBLO EMBERÁ', 540, 545, 70, (255, 226, 70), stroke=9, scale=ease_back((t - 3.4) / .5), shadow=7)


def ov_frog(c, t, T, M):
    text(c, 'SOLO 3 ESPECIES', 540, 440, 80, (255, 255, 255), stroke=9, scale=ease_back((t - .8) / .5), shadow=7)
    a = ease_back((t - M['gold_t'] - .3) / .5)
    if a > 0: text(c, 'RANA DORADA', 540, 540, 84, (255, 226, 70), stroke=9, scale=a, shadow=7)
    b = ease_back((t - 8.0) / .4)
    if b > 0: text(c, '¡NO ME TOQUES!', 540, 650, 74, (255, 80, 70), stroke=9, scale=b, shadow=7, rot=-3)


def ov_venom(c, t, T, M):
    text(c, 'BATRACOTOXINA', 540, 440, 78, (200, 255, 80), stroke=9, scale=ease_back((t - .5) / .5), shadow=7)
    a = ease_back((t - 4.4) / .5)
    if a > 0: text(c, '~50 DARDOS POR RANA', 540, 540, 58, (255, 255, 255), stroke=8, scale=a, shadow=6)


def ov_prep(c, t, T, M):
    text(c, 'FROTAR · SECAR · LISTO', 540, 440, 58, (255, 255, 255), stroke=8, scale=ease_back((t - .8) / .5), shadow=6)
    if t > M['fire_t']: text(c, '🔥 FUEGO', 540, 540, 70, (255, 150, 50), stroke=9, scale=ease_back((t - M['fire_t']) / .4), shadow=6) if False else text(c, 'FUEGO', 540, 540, 78, (255, 150, 50), stroke=9, scale=ease_back((t - M['fire_t']) / .4), shadow=6)


def ov_hunt(c, t, T, M):
    sh = M['shot']
    if t < sh: text(c, 'CERBATANA', 540, 440, 84, (255, 255, 255), stroke=9, scale=ease_back((t - .5) / .5), shadow=7)
    elif t < sh + 1.2: text(c, '¡SOPLIDO!', 540, 480, 110, (255, 226, 70), stroke=10, scale=ease_back((t - sh) / .3), shadow=8, rot=-4)
    else: text(c, 'PARALIZADO EN MINUTOS', 540, 450, 58, (255, 255, 255), stroke=8, scale=ease_back((t - sh - 1.2) / .5), shadow=6)


def ov_secret(c, t, T, M):
    text(c, 'INSECTOS = VENENO', 540, 440, 76, (255, 255, 255), stroke=9, scale=ease_back((t - .8) / .5), shadow=7)
    a = ease_back((t - 6.2) / .5)
    if a > 0: text(c, 'SIN INSECTOS, SIN VENENO', 540, 540, 54, (255, 226, 70), stroke=8, scale=a, shadow=6)


def ov_end(c, t, T, M):
    text(c, 'EN PELIGRO', 540, 440, 90, (255, 90, 70), stroke=10, scale=ease_back((t - .6) / .5), shadow=8)
    b = ease_back((t - 6.0) / .5)
    if b > 0:
        pul = 1 + 0.06 * math.sin(t * 7)
        text(c, 'SÍGUEME', 540, 640, 130, (255, 255, 255), stroke=12, scale=b, shadow=10)
        pill(c, 540, 800, int(520 * pul), int(120 * pul), (255, 40, 80), 255)
        text(c, '+ SEGUIR', 540, 800, int(66 * pul), (255, 255, 255), stroke=0)
        for i in range(6):
            ph = (t * .35 + i * .17) % 1
            heart(c, 160 + i * 150 + math.sin(t * 2 + i) * 30, 1100 - ph * 500, 24 + (i % 3) * 8, (255, 70, 110), int(255 * (1 - ph)))


OV = dict(hook=ov_hook, where=ov_where, frog=ov_frog, venom=ov_venom, prep=ov_prep, hunt=ov_hunt, secret=ov_secret, end=ov_end)
