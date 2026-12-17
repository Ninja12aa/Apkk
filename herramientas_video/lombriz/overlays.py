import math
from PIL import Image, ImageDraw
from lib import *
from scenes import sparkle


def ov_hook(c, t, T, M):
    s = ease_back(t / 0.6)
    text(c, '¿Y SI FUERAS', 540, 470, 108, (255, 255, 255), stroke=10, scale=s, shadow=10)
    text(c, 'UNA LOMBRIZ?', 540, 600, 120, (255, 226, 70), stroke=10, scale=ease_back((t - .3) / .5), shadow=10)
    a = ease_back((t - 6.4) / .5)
    if a > 0: text(c, '¿MITO O VERDAD?', 540, 720, 70, (255, 90, 70), stroke=9, scale=a, shadow=7, rot=-3)


def ov_egg(c, t, T, M):
    text(c, 'GRANO DE ARROZ', 540, 440, 78, (255, 255, 255), stroke=9, scale=ease_back((t - .8) / .5), shadow=7)
    a = ease_back((t - 4.6) / .5)
    if a > 0: text(c, '¡YA SABES CAVAR!', 540, 540, 66, (255, 226, 70), stroke=8, scale=a, shadow=6)


def ov_body(c, t, T, M):
    text(c, 'SIN OJOS', 540, 440, 92, (255, 255, 255), stroke=9, scale=ease_back((t - .4) / .5), shadow=7)
    a = ease_back((t - 3.4) / .5)
    if a > 0: text(c, 'RESPIRAS POR LA PIEL', 540, 540, 62, (120, 230, 255), stroke=8, scale=a, shadow=6)


def ov_hearts(c, t, T, M):
    n = min(5, int(max(0, t - .6) / .35))
    text(c, '5 CORAZONES', 540, 440, 96, (255, 80, 100), stroke=10, scale=ease_back((t - .5) / .5), shadow=8)
    if n > 0: text(c, '♥ ' * n, 540, 540, 70, (255, 80, 100), stroke=7)
    a = ease_back((t - 5.2) / .5)
    if a > 0: text(c, '(5 PARES DE VASOS)', 540, 630, 46, (255, 255, 255), stroke=6, scale=a)


def ov_work(c, t, T, M):
    text(c, 'TU CACA = ABONO', 540, 440, 78, (255, 226, 70), stroke=9, scale=ease_back((t - 1.2) / .5), shadow=7)
    a = ease_back((t - 5.0) / .5)
    if a > 0: text(c, '¡ORO PARA LAS PLANTAS!', 540, 540, 56, (255, 255, 255), stroke=8, scale=a, shadow=6)


def ov_danger(c, t, T, M):
    text(c, '¡CUIDADO ARRIBA!', 540, 440, 84, (255, 90, 70), stroke=10, scale=ease_back((t - .6) / .5), shadow=8, rot=-3)
    a = ease_back((t - 3.0) / .5)
    if a > 0: text(c, 'AVES · SOL · PISADAS', 540, 540, 54, (255, 255, 255), stroke=8, scale=a, shadow=6)


def ov_myth(c, t, T, M):
    cut = M['cut']
    if t < cut:
        text(c, '¿SALEN DOS?', 540, 440, 100, (255, 226, 70), stroke=10, scale=ease_back((t - .4) / .5), shadow=8)
    else:
        a = t - cut
        text(c, 'MITO FALSO', 540, 450, 110, (255, 80, 70), stroke=11, scale=ease_back(a / .3), shadow=9, rot=-4)
        if a < .15: c.alpha_composite(Image.new('RGBA', (W, H), (255, 255, 255, int(200 * (1 - a / .15)))))
        b = ease_back((a - 3.2) / .5)
        if b > 0: text(c, 'LA CABEZA REGENERA LA COLA', 540, 560, 46, (255, 255, 255), stroke=7, scale=b, shadow=6)


def ov_end(c, t, T, M):
    text(c, '¿QUÉ DATO NO SABÍAS?', 540, 430, 64, (255, 255, 255), stroke=9, scale=ease_back((t - 3.4) / .5), shadow=7)
    b = ease_back((t - 7.8) / .5)
    if b > 0:
        pul = 1 + 0.06 * math.sin(t * 7)
        text(c, 'SÍGUEME', 540, 640, 130, (255, 255, 255), stroke=12, scale=b, shadow=10)
        pill(c, 540, 800, int(520 * pul), int(120 * pul), (255, 40, 80), 255)
        text(c, '+ SEGUIR', 540, 800, int(66 * pul), (255, 255, 255), stroke=0)
    for i in range(7):
        ph = (t * .35 + i * .15) % 1
        if t > 4.5: heart(c, 160 + i * 130 + math.sin(t * 2 + i) * 30, 1100 - ph * 600, 24 + (i % 3) * 8, (255, 70, 110), int(255 * (1 - ph)))


OV = dict(hook=ov_hook, egg=ov_egg, body=ov_body, hearts=ov_hearts, work=ov_work, danger=ov_danger, myth=ov_myth, end=ov_end)
