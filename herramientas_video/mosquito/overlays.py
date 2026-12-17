import math
from PIL import Image, ImageDraw
from lib import *
from scenes import sparkle


def ov_hook(c, t, T, M):
    s = ease_back(t / 0.6)
    text(c, '¿Y SI FUERAS', 540, 470, 112, (255, 255, 255), stroke=10, scale=s, shadow=10)
    text(c, 'UN MOSQUITO?', 540, 600, 122, (255, 226, 70), stroke=10, scale=ease_back((t - .3) / .5), shadow=10)


def ov_egg(c, t, T, M):
    text(c, '0,5 mm', 540, 440, 120, (255, 226, 70), stroke=10, scale=ease_back((t - 1.0) / .5), shadow=8)
    text(c, '¡Cientos de huevos!', 540, 560, 56, (255, 255, 255), stroke=7, scale=ease_back((t - 2.4) / .5))


def ov_larva(c, t, T, M):
    text(c, '7 DÍAS COMIENDO', 540, 450, 82, (255, 255, 255), stroke=9, scale=ease_back((t - 2.5) / .5), shadow=7)


def ov_pupa(c, t, T, M):
    text(c, '2 DÍAS', 540, 450, 120, (255, 226, 70), stroke=10, scale=ease_back((t - .8) / .5), shadow=8)
    a = ease_back((t - 3.7) / .4)
    if a > 0:
        text(c, '¡A VOLAR!', 540, 600, 100, (255, 255, 255), stroke=10, scale=a, shadow=8, rot=-4)


def ov_fly(c, t, T, M):
    text(c, '~2 MILIGRAMOS', 540, 440, 78, (255, 255, 255), stroke=9, scale=ease_back((t - 1.2) / .5), shadow=7)
    text(c, '+ 300 ALETEOS/SEG', 540, 540, 62, (255, 226, 70), stroke=8, scale=ease_back((t - 2.6) / .5))
    if t > 4.2:
        text(c, 'BZZZZ', 540, 660, 110, (255, 90, 70), stroke=10, scale=ease_back((t - 4.2) / .4) * (1 + .05 * math.sin(t * 30)), rot=-5)


def ov_bite(c, t, T, M):
    cut = M['cut']
    if t < cut:
        text(c, 'MACHOS: NÉCTAR', 540, 440, 74, (255, 255, 255), stroke=9, scale=ease_back((t - .3) / .5), shadow=7)
    else:
        a = t - cut
        text(c, 'HEMBRAS: SANGRE', 540, 440, 74, (255, 80, 90), stroke=9, scale=ease_back(a / .5), shadow=7)
        text(c, 'detectan tu CO₂', 540, 540, 56, (255, 255, 255), stroke=7, scale=ease_back((a - 3.0) / .5))


def ov_swat(c, t, T, M):
    ti = M['impact']; after = t - ti
    if after < 0:
        text(c, '¡CUIDADO!', 540, 450, 110, (255, 226, 70), stroke=10, scale=ease_back((t - .2) / .4), shadow=8)
    else:
        text(c, '¡PLAF!', 540, 520, 170, (255, 80, 60), stroke=12, scale=ease_back(after / .3), shadow=10, rot=-5)
        if after < .15:
            c.alpha_composite(Image.new('RGBA', (W, H), (255, 255, 255, int(220 * (1 - after / .15)))))


def ov_end(c, t, T, M):
    text(c, 'ANIMAL MÁS MORTAL', 540, 430, 72, (255, 80, 70), stroke=9, scale=ease_back((t - 1.2) / .5), shadow=7)
    text(c, '~700.000 muertes al año', 540, 530, 54, (255, 255, 255), stroke=7, scale=ease_back((t - 2.4) / .5))
    b = ease_back((t - 6.6) / .5)
    if b > 0:
        pul = 1 + 0.06 * math.sin(t * 7)
        text(c, 'SÍGUEME', 540, 700, 130, (255, 255, 255), stroke=12, scale=b, shadow=10)
        pill(c, 540, 860, int(520 * pul), int(120 * pul), (255, 40, 80), 255)
        text(c, '+ SEGUIR', 540, 860, int(66 * pul), (255, 255, 255), stroke=0)


OV = dict(hook=ov_hook, egg=ov_egg, larva=ov_larva, pupa=ov_pupa, fly=ov_fly, bite=ov_bite, swat=ov_swat, end=ov_end)
