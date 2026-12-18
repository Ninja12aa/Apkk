import math
from PIL import Image, ImageDraw
from lib import *
from scenes import sparkle

def appear(t, t0, d=.5): return ease_back((t - t0) / d)

def ov_hook(c, t, T, M):
    text(c, '¿CÓMO SE HACE', 540, 450, 96, (255, 255, 255), stroke=10, scale=appear(t, .1, .6), shadow=10)
    text(c, 'UNA ESPADA', 540, 560, 120, (255, 226, 70), stroke=10, scale=appear(t, .4), shadow=10)
    text(c, 'DE DAMASCO?', 540, 690, 112, (255, 226, 70), stroke=10, scale=appear(t, .7), shadow=10)
    cut = M['cut']
    a = appear(t, cut + .5)
    if a > 0 and t < M['sents'][1][0]: text(c, '¡CORTE LIMPIO!', 540, 800, 70, (255, 90, 70), stroke=9, scale=a, shadow=7, rot=-3)
    b = appear(t, M['sents'][2][0] + 3.3)
    if b > 0: text(c, '¿MITO O VERDAD?', 540, 800, 74, (255, 90, 70), stroke=9, scale=b, shadow=7, rot=-3)

def ov_steel(c, t, T, M):
    s = M['sents']
    a = appear(t, s[1][0] + .1)
    if a > 0 and t < s[2][0]: text(c, 'DURO · FRÁGIL', 540, 450, 78, (190, 200, 220), stroke=9, scale=a, shadow=7)
    b = appear(t, s[1][0] + s[1][1] * .5)
    if b > 0 and t < s[2][0]: text(c, 'BLANDO · FLEXIBLE', 540, 560, 66, (255, 226, 70), stroke=9, scale=b, shadow=7)
    d = appear(t, s[2][0] + 2.0)
    if d > 0: text(c, '¡OBRA MAESTRA!', 540, 460, 92, (255, 255, 255), stroke=10, scale=d, shadow=8, rot=-3)

def ov_forge(c, t, T, M):
    h = max(0.0, min(1.0, t / (M['out'] - .3)))
    temp = int(20 + (1250 - 20) * (h * h * (3 - 2 * h)))
    col = (255, int(255 - 140 * h), int(255 - 215 * h))
    text(c, f'{temp:,} °C'.replace(',', '.'), 540, 460, 120, col, stroke=11, scale=appear(t, .3), shadow=9)
    a = appear(t, M['sents'][1][0] + .3)
    if a > 0: text(c, 'SE SUELDA, NO SE FUNDE', 540, 570, 52, (255, 255, 255), stroke=8, scale=a, shadow=6)

def ov_fold(c, t, T, M):
    n = 2
    for F, cn in M['folds']:
        if t >= F: n = cn
    if t >= M['hundreds']: n = int(32 + (300 - 32) * min(1, (t - M['hundreds']) / 1.6))
    pulse = 1.0
    for F, cn in M['folds']: pulse = max(pulse, 1 + .25 * math.exp(-((t - F) / .15) ** 2))
    text(c, 'CAPAS', 540, 430, 56, (255, 255, 255), stroke=7, scale=appear(t, .3), shadow=6)
    col = (255, 226, 70) if t < M['hundreds'] else (255, 90, 70)
    text(c, f'{n}' + ('+' if t >= M['hundreds'] + 1.6 else ''), 540, 540, int(124 * pulse), col, stroke=11, scale=appear(t, .3), shadow=9)
    if t >= M['hundreds'] + .4: text(c, '¡YA SON CIENTOS!', 540, 660, 62, (255, 255, 255), stroke=9, scale=appear(t, M['hundreds'] + .4), shadow=7, rot=-3)

def ov_twist(c, t, T, M):
    text(c, 'RETORCER', 540, 450, 104, (255, 226, 70), stroke=10, scale=appear(t, .3), shadow=9)
    s = M['sents']
    a = appear(t, s[2][0] + .2)
    if a > 0: text(c, 'NO HAY DOS IGUALES', 540, 570, 62, (255, 255, 255), stroke=9, scale=a, shadow=7)

def ov_quench(c, t, T, M):
    s = M['sents']
    a = appear(t, s[1][0] + .2)
    if a > 0: text(c, '¡AGUA FRÍA!', 540, 440, 100, (120, 210, 255), stroke=10, scale=a, shadow=8)
    b = appear(t, s[2][0] + .1)
    if b > 0: text(c, '¿SE ROMPE O RESISTE?', 540, 560, 64, (255, 90, 70), stroke=9, scale=b, shadow=7, rot=-3)
    if t < s[1][0]: text(c, 'EL TEMPLE', 540, 450, 104, (255, 255, 255), stroke=10, scale=appear(t, .3), shadow=9)

def ov_acid(c, t, T, M):
    r = M['reveal']
    if t < r:
        text(c, 'ÁCIDO SUAVE', 540, 450, 96, (150, 255, 190), stroke=10, scale=appear(t, .3), shadow=8)
    else:
        a = t - r
        if a < .18: c.alpha_composite(Image.new('RGBA', (W, H), (255, 255, 255, int(220 * (1 - a / .18)))))
        text(c, '¡APARECE EL DIBUJO!', 540, 450, 80, (255, 255, 255), stroke=10, scale=ease_back(a / .35), shadow=9, rot=-3)
        b = appear(a, 2.2)
        if b > 0: text(c, 'ONDAS · RÍOS · MAPAS', 540, 560, 54, (255, 226, 70), stroke=8, scale=b, shadow=6)
        for i in range(5):
            if a > .1 + i * .15 and a < 1.8: sparkle(c, 200 + i * 170, 900 + 90 * math.sin(i * 2 + a * 4), int(34 * (1 - (a - .1 - i * .15) / 1.7)))

def ov_end(c, t, T, M):
    s = M['sents']
    text(c, 'WOOTZ · INDIA', 540, 440, 84, (255, 226, 70), stroke=9, scale=appear(t, .5), shadow=8)
    a = appear(t, s[1][0] + 3.6)
    if a > 0 and t < s[2][0]: text(c, '¿CORTA TODO? EXAGERADO', 540, 550, 52, (255, 90, 70), stroke=8, scale=a, shadow=6)
    b = appear(t, s[2][0] + .2)
    if b > 0 and t < s[3][0]: text(c, '¿LA VISTE EN VIVO?', 540, 440, 76, (255, 255, 255), stroke=10, scale=b, shadow=8)
    d = appear(t, s[3][0] + .1)
    if d > 0:
        pul = 1 + .06 * math.sin(t * 7)
        text(c, 'SÍGUEME', 540, 600, 130, (255, 255, 255), stroke=12, scale=d, shadow=10)
        pill(c, 540, 760, int(520 * pul), int(120 * pul), (255, 40, 80), 255)
        text(c, '+ SEGUIR', 540, 760, int(66 * pul), (255, 255, 255), stroke=0)
    if t > s[2][0]:
        for i in range(7):
            ph = ((t - s[2][0]) * .35 + i * .15) % 1
            heart(c, 160 + i * 130 + math.sin(t * 2 + i) * 30, 1100 - ph * 600, 24 + (i % 3) * 8, (255, 70, 110), int(255 * (1 - ph)))

OV = dict(hook=ov_hook, steel=ov_steel, forge=ov_forge, fold=ov_fold, twist=ov_twist, quench=ov_quench, acid=ov_acid, end=ov_end)
