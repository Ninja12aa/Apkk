import math
from PIL import Image, ImageDraw
from lib import *
from scenes import sparkle


def ov_hook(c, t, T, M):
    s = ease_back(t / 0.6)
    text(c, 'DINOSAURIOS', 540, 480, 124, (255, 255, 255), stroke=10, scale=s, shadow=10)
    n = int(165 * ease_out(t / 3.2))
    text(c, f'{n} MILLONES DE AÑOS', 540, 600, 58, (255, 226, 70), stroke=7, scale=ease_back((t - .3) / .5))
    text(c, 'DE REINADO EN LA TIERRA', 540, 676, 44, (255, 255, 255), stroke=6, scale=ease_back((t - .5) / .5))


def ov_trias(c, t, T, M):
    text(c, 'Tamaño: como un perro', 540, 520, 62, (255, 255, 255), stroke=7, scale=ease_back((t - 1.8) / .5))


def ov_juras(c, t, T, M):
    a = clamp((t - 2.0) / .6)
    if a > 0:
        d = ImageDraw.Draw(c)
        x0, x1, yy = 80, 80 + int(930 * ease_out(a)), 530
        d.line([(x0, yy), (x1, yy)], fill=(255, 255, 255), width=8)
        d.line([(x0, yy - 24), (x0, yy + 24)], fill=(255, 255, 255), width=8)
        d.line([(x1, yy - 24), (x1, yy + 24)], fill=(255, 255, 255), width=8)
        text(c, '+30 METROS', 540, 440, 90, (255, 232, 60), stroke=9, scale=ease_back((t - 2.2) / .5), shadow=6)
    b = ease_back((t - 5.2) / .5)
    if b > 0: text(c, '= 10 ELEFANTES', 540, 630, 66, (255, 255, 255), stroke=8, scale=b, shadow=6)


def ov_creta(c, t, T, M):
    particles(c, 30, 5, t, (255, 190, 90), (-50, -20), (2, 5), 60, 190)
    text(c, 'MORDIDA: ~6 TONELADAS', 540, 400, 60, (255, 255, 255), stroke=8, scale=ease_back((t - 2.2) / .5), shadow=6)
    b = clamp((t - 6.6) / .5)
    if b > 0:
        lay = Image.new('RGBA', (W, 400), (0, 0, 0, 0))
        ImageDraw.Draw(lay).rounded_rectangle([40, 0, W - 40, 380], radius=40, fill=(10, 10, 30, int(215 * b)))
        c.alpha_composite(lay, (0, 440))
        x_s, x_t, x_h = 150, 640, 940; yy = 640
        prog = ease_out((t - 6.8) / 1.0)
        d = ImageDraw.Draw(c)
        d.line([(x_s, yy), (x_s + (x_h - x_s) * prog, yy)], fill=(255, 255, 255), width=8)
        for (x, lab, col) in [(x_s, 'ESTEGOSAURIO', (255, 140, 100)), (x_t, 'T. REX', (255, 226, 70)), (x_h, 'HOY', (120, 230, 255))]:
            if (x - x_s) <= (x_h - x_s) * prog + 1:
                d.ellipse([x - 20, yy - 20, x + 20, yy + 20], fill=col)
                text(c, lab, x, yy - 60, 36, col, stroke=5)
        if prog > .9:
            text(c, '82 M. DE AÑOS', (x_s + x_t) // 2, yy + 62, 38, (255, 255, 255), stroke=5)
            text(c, '68 M.', (x_t + x_h) // 2, yy + 62, 38, (255, 255, 255), stroke=5)
            text(c, '¡El Rex está más cerca de ti!', 540, yy + 150, 50, (255, 226, 70), stroke=7, scale=ease_back((t - 8.2) / .5))


def ov_ptero(c, t, T, M):
    text(c, 'PTEROSAURIO', 540, 420, 90, (255, 255, 255), stroke=9, scale=ease_back((t - 1.2) / .5), shadow=6)
    b = ease_back((t - 3.0) / .45)
    if b > 0:
        text(c, '¡NO ERAN', 540, 950, 100, (255, 255, 255), stroke=10, scale=b, shadow=8, rot=-4)
        text(c, 'DINOSAURIOS!', 540, 1070, 100, (255, 80, 70), stroke=10, scale=b, shadow=8, rot=-4)


def ov_aster(c, t, T, M):
    ti = M['impact']; after = t - ti
    text(c, 'HACE 66 MILLONES DE AÑOS', 540, 400, 52, (255, 226, 70), stroke=7, scale=ease_back((t - .5) / .5))
    if after < 0:
        text(c, 'ASTEROIDE: 10 KM', 540, 500, 70, (255, 255, 255), stroke=8, scale=ease_back((t - 2.8) / .5), shadow=6)
    else:
        text(c, '¡IMPACTO!', 540, 560, 140, (255, 90, 60), stroke=12, scale=ease_back(after / .4), shadow=10, rot=-4)
        particles(c, 70, 12, after, (255, 160, 60), (-300, -120), (3, 7), 80, 200)
        if after < 0.18:
            c.alpha_composite(Image.new('RGBA', (W, H), (255, 255, 255, int(235 * (1 - after / 0.18)))))


def ov_birds(c, t, T, M):
    a = ease_back((t - 3.6) / .5)
    if a > 0:
        text(c, '¡LAS AVES SON', 540, 440, 90, (255, 255, 255), stroke=10, scale=a, shadow=8)
        text(c, 'DINOSAURIOS!', 540, 550, 100, (255, 226, 70), stroke=10, scale=a, shadow=8)
        for i in range(6):
            ang = i * 1.05 + t * 2; r = 360 + 15 * math.sin(t * 6 + i)
            sparkle(c, 540 + r * math.cos(ang), 495 + r * .25 * math.sin(ang), 22 + 8 * math.sin(t * 6 + i))


def ov_cta(c, t, T, M):
    text(c, 'SÍGUEME', 540, 420, 160, (255, 255, 255), stroke=12, scale=ease_back(t / .6), shadow=10)
    text(c, 'PARA MÁS HISTORIAS', 540, 560, 64, (255, 226, 70), stroke=8, scale=ease_back((t - .3) / .5))
    pul = 1 + 0.06 * math.sin(t * 7)
    pill(c, 540, 760, int(520 * pul), int(130 * pul), (255, 40, 80), 255)
    text(c, '+ SEGUIR', 540, 760, int(70 * pul), (255, 255, 255), stroke=0)
    for i in range(7):
        ph = (t * .35 + i * .15) % 1
        heart(c, 160 + i * 130 + math.sin(t * 2 + i) * 30, 1000 - ph * 760, 24 + (i % 3) * 8, (255, 70, 110), int(255 * (1 - ph)))


OV = dict(hook=ov_hook, trias=ov_trias, juras=ov_juras, creta=ov_creta, ptero=ov_ptero, aster=ov_aster, birds=ov_birds, cta=ov_cta)
