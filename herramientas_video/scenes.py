import math, random
from PIL import Image, ImageDraw
from lib import *

GY = 1130  # ground line


def walk_phase(t, v, sc, SL):
    T = 2 * SL * sc / v
    return (t / T) % 1


# ------------------------------------------------------------------ scenes
def sc_hook(c, t, T, M):
    c.alpha_composite(gradient(((0, (28, 14, 70)), (.45, (140, 44, 110)), (.7, (255, 120, 70)), (1, (255, 190, 100)))))
    stars(c, 70, 3, t=t, ymax=700)
    sun(c, 540, 860, 250, (255, 196, 110))
    hills(c, (60, 24, 70), 1010, 40, 160, t * 40)
    ground(c, GY + 20, (46, 20, 56), (30, 12, 40), t * 220, tuft=(30, 12, 40))
    x = lerp(-420, 1500, clamp(t / T))
    ph = walk_phase(t, (1500 + 420) / T, 1.0, 120)
    place(c, 'trex', x, GY + 40, 1.0, ph, mouth=0.0 if int(t * 1.2) % 3 else 1.0, tint=(26, 10, 36))
    # title
    s = ease_back(t / 0.6)
    text(c, 'DINOSAURIOS', 540, 480, 124, (255, 255, 255), stroke=10, scale=s, shadow=10)
    n = int(165 * ease_out(t / 3.2))
    text(c, f'{n} MILLONES DE AÑOS', 540, 600, 58, (255, 226, 70), stroke=7, scale=ease_back((t - .3) / .5))
    text(c, 'DE REINADO EN LA TIERRA', 540, 676, 44, (255, 255, 255), stroke=6, scale=ease_back((t - .5) / .5))


def sc_trias(c, t, T, M):
    c.alpha_composite(gradient(((0, (255, 226, 150)), (.55, (255, 176, 96)), (1, (230, 120, 70)))))
    sun(c, 780, 520, 130, (255, 246, 200))
    off = t * 60
    hills(c, (214, 136, 84), 900, 50, 200, off, 1)
    hills(c, (196, 112, 70), 1010, 40, 150, off * 2, 3)
    sp = 560
    ground(c, GY, (232, 184, 112), (200, 146, 84), t * sp)
    for i in range(-1, 5):  # horsetail plants
        x = i * 300 - (t * sp * 1.0) % 300 + 100
        d = ImageDraw.Draw(c)
        for k in range(5):
            d.line([(x + k * 9, GY + 4), (x + k * 9 + (k - 2) * 5, GY - 120 - k * 6)], fill=(70, 130, 60), width=8)
    for (xo, yo, sc, dl) in [(760, GY + 40, 1.5, 0.0), (440, GY + 5, 1.25, 0.37), (150, GY - 25, 1.05, 0.7)]:
        ph = walk_phase(t, sp * sc / 1.5, sc, 70) + dl
        place(c, 'raptor', xo, yo, sc, ph)
    # size label
    a = ease_back((t - 1.8) / .5)
    text(c, 'Tamaño: como un perro', 540, 520, 62, (255, 255, 255), stroke=7, scale=a)


def sc_juras(c, t, T, M):
    c.alpha_composite(gradient(((0, (80, 170, 250)), (.6, (190, 236, 255)), (1, (230, 250, 240)))))
    sun(c, 220, 400, 100, (255, 244, 160))
    for i, (x, y, w) in enumerate([(100, 500, 360), (620, 380, 300), (860, 620, 280)]):
        cloud(c, (x - t * (10 + i * 5)) % (W + 500) - 400, y, w)
    off = t * 50
    hills(c, (116, 190, 130), 880, 60, 240, off, 0)
    hills(c, (70, 150, 90), 990, 50, 170, off * 2, 2)
    for i in range(6):
        x = (i * 330 - (t * 140) % 330) + 40
        palm(c, x, GY - 30, 360 + (i % 3) * 60, math.sin(t * 1.5 + i) * 1.2, leaf=(36, 118, 62))
    ground(c, GY, (86, 156, 74), (54, 118, 52), t * 190)
    sc = 0.95
    ph = walk_phase(t, 190, sc, 70)
    place(c, 'brachio', 560, GY + 40, sc, ph)
    place(c, 'human', 130, GY + 60, 1.0, 0)
    text(c, 'tú', 130, GY + 110, 34, (255, 255, 255), stroke=5)
    a = clamp((t - 2.0) / .6)
    if a > 0:
        d = ImageDraw.Draw(c)
        x0, x1, yy = 80, 80 + int(930 * ease_out(a)), 530
        d.line([(x0, yy), (x1, yy)], fill=(255, 255, 255), width=8)
        d.line([(x0, yy - 24), (x0, yy + 24)], fill=(255, 255, 255), width=8)
        d.line([(x1, yy - 24), (x1, yy + 24)], fill=(255, 255, 255), width=8)
        text(c, '+30 METROS', 540, 440, 90, (255, 232, 60), stroke=9, scale=ease_back((t - 2.2) / .5), shadow=6)
    b = ease_back((t - 5.2) / .5)
    if b > 0:
        text(c, '= 10 ELEFANTES', 540, 630, 66, (255, 255, 255), stroke=8, scale=b, shadow=6)


def volcano(c, t):
    d = ImageDraw.Draw(c)
    d.polygon([(380, 1010), (640, 560), (700, 560), (980, 1010)], fill=(70, 30, 40))
    d.polygon([(640, 560), (700, 560), (672, 640)], fill=(255, 150, 50))
    # lava streams
    d.polygon([(660, 600), (672, 700), (650, 800), (640, 700)], fill=(255, 110, 40))
    for i in range(10):
        ph = (t * 0.35 + i * 0.1) % 1
        x = 670 + math.sin(i * 7) * 60 * ph
        y = 560 - ph * 380
        r = 26 + ph * 70
        lay = Image.new('RGBA', (int(r * 2), int(r * 2)), (0, 0, 0, 0))
        ImageDraw.Draw(lay).ellipse([0, 0, r * 2 - 1, r * 2 - 1], fill=(70, 50, 60, int(190 * (1 - ph))))
        c.paste(lay, (int(x - r), int(y - r)), lay)


def sc_creta(c, t, T, M):
    c.alpha_composite(gradient(((0, (70, 16, 50)), (.45, (200, 60, 60)), (.8, (255, 150, 70)), (1, (255, 190, 100)))))
    volcano(c, t)
    off = t * 60
    hills(c, (110, 46, 50), 980, 40, 180, off, 2)
    ground(c, GY, (122, 70, 54), (84, 44, 38), t * 260, tuft=(84, 44, 38))
    particles(c, 40, 5, t, (255, 190, 90), (-50, -20), (2, 5), 60, 190)
    # T-rex + trike
    sc = 0.98
    ph = walk_phase(t, 260, sc, 120)
    roar = 1.0 if (t % 2.2) < 1.0 else 0.0
    bob = math.sin(t * 40) * 3 if roar else 0
    place(c, 'trike', 150, GY + 30, 0.92, walk_phase(t, 260, .92, 80) + .3)
    place(c, 'trex', 700, GY + 50 + bob, sc, ph, mouth=roar)
    # bite stat
    a = ease_back((t - 2.2) / .5)
    text(c, 'MORDIDA: ~6 TONELADAS', 540, 400, 60, (255, 255, 255), stroke=8, scale=a, shadow=6)
    # timeline
    b = clamp((t - 6.6) / .5)
    if b > 0:
        ImageDraw.Draw(c)
        lay = Image.new('RGBA', (W, 400), (0, 0, 0, 0))
        d = ImageDraw.Draw(lay)
        d.rounded_rectangle([40, 0, W - 40, 380], radius=40, fill=(10, 10, 30, int(215 * b)))
        c.alpha_composite(lay, (0, 440))
        x_s, x_t, x_h = 150, 640, 940
        yy = 640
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
            text(c, '¡El Rex está más cerca de ti!', 540, yy + 150, 50, (255, 226, 70), stroke=7,
                 scale=ease_back((t - 8.2) / .5))


def sc_ptero(c, t, T, M):
    c.alpha_composite(gradient(((0, (60, 150, 255)), (.6, (170, 225, 255)), (1, (230, 245, 255)))))
    sun(c, 860, 360, 90, (255, 246, 190))
    for i, (x, y, w) in enumerate([(60, 470, 380), (700, 700, 320), (300, 900, 280), (900, 300, 240)]):
        cloud(c, (x - t * (60 + i * 30)) % (W + 600) - 450, y, w)
    hills(c, (100, 170, 140), 1030, 40, 200, t * 80, 0)
    ground(c, GY + 40, (80, 150, 90), (50, 110, 60), t * 300)
    y = 700 + math.sin(t * 1.8) * 70
    x = lerp(-300, 1000, 0.5 + 0.5 * math.sin(t * .7 - 1))
    place(c, 'ptero', x, y, 0.95, (t * 1.5) % 1)
    place(c, 'ptero', (x + 700) % 1500 - 200, y - 260 + math.cos(t * 2) * 40, 0.5, (t * 1.8 + .3) % 1)
    a = ease_back((t - 1.2) / .5)
    text(c, 'PTEROSAURIO', 540, 420, 90, (255, 255, 255), stroke=9, scale=a, shadow=6)
    b = ease_back((t - 3.0) / .45)
    if b > 0:
        text(c, '¡NO ERAN', 540, 1010 - 60, 100, (255, 255, 255), stroke=10, scale=b, shadow=8, rot=-4)
        text(c, 'DINOSAURIOS!', 540, 1010 + 60, 100, (255, 80, 70), stroke=10, scale=b, shadow=8, rot=-4)


def sc_asteroid(c, t, T, M):
    ti = M.get('impact', T * .6)
    after = t - ti
    # sky
    if after < 0:
        c.alpha_composite(gradient(((0, (8, 8, 30)), (.5, (70, 30, 80)), (1, (220, 110, 80)))))
        stars(c, 60, 9, t=t, ymax=900)
    else:
        k = clamp(after / 3.0)
        top = tuple(int(lerp(a, b, k)) for a, b in zip((8, 8, 30), (40, 20, 22)))
        mid = tuple(int(lerp(a, b, k)) for a, b in zip((70, 30, 80), (120, 40, 30)))
        bot = tuple(int(lerp(a, b, k)) for a, b in zip((220, 110, 80), (255, 120, 40)))
        c.alpha_composite(gradient(((0, top), (.5, mid), (1, bot))))
    hills(c, (30, 16, 30), 1010, 40, 180, 0, 1)
    ground(c, GY + 20, (36, 18, 28), (22, 10, 18), 0, tuft=(22, 10, 18))
    # dinos watching
    place(c, 'trex', 260, GY + 40, 0.7, 0, mouth=1.0 if after < 0 else 0, tint=(14, 8, 20))
    place(c, 'brachio', 800, GY + 40, 0.55, 0, tint=(14, 8, 20))
    ix, iy = 420, GY + 10
    if after < 0:
        p = clamp(t / ti)
        p = p ** 1.6
        ax = lerp(1200, ix, p); ay = lerp(-200, iy, p)
        # trail
        for i in range(30):
            q = i / 30
            tx = ax + (1200 - ix) * 0.18 * q * (1 + q); ty = ay - (iy + 200) * 0.18 * q * (1 + q)
            r = lerp(60, 8, q) * (0.5 + p)
            lay = Image.new('RGBA', (int(r * 2) + 2, int(r * 2) + 2), (0, 0, 0, 0))
            ImageDraw.Draw(lay).ellipse([0, 0, int(r * 2), int(r * 2)], fill=(255, int(200 - q * 120), int(60), int(210 * (1 - q))))
            c.paste(lay, (int(tx - r), int(ty - r)), lay)
        r = 40 + 80 * p
        sun(c, ax, ay, int(r), (255, 190, 90))
        d = ImageDraw.Draw(c)
        d.ellipse([ax - r * .85, ay - r * .85, ax + r * .85, ay + r * .85], fill=(110, 70, 50))
        d.ellipse([ax - r * .4, ay - r * .5, ax - r * .1, ay - r * .2], fill=(80, 50, 40))
        d.ellipse([ax + r * .1, ay + r * .1, ax + r * .45, ay + r * .45], fill=(80, 50, 40))
    else:
        # fireball + shockwave
        r = 150 + 500 * ease_out(after / 1.6)
        al = int(255 * (1 - clamp(after / 2.5)))
        lay = Image.new('RGBA', (W, H), (0, 0, 0, 0))
        d = ImageDraw.Draw(lay)
        d.ellipse([ix - r, iy - r * .9, ix + r, iy + r * .3], fill=(255, 110, 30, int(al * .8)))
        d.ellipse([ix - r * .72, iy - r * .75, ix + r * .72, iy + r * .25], fill=(255, 180, 60, int(al * .9)))
        d.ellipse([ix - r * .4, iy - r * .55, ix + r * .4, iy + r * .15], fill=(255, 240, 170, al))
        rr = 80 + 1300 * ease_out(after / 2.2)
        d.ellipse([ix - rr, iy - rr * .4, ix + rr, iy + rr * .4], outline=(255, 230, 190, int(al)), width=14)
        c.alpha_composite(lay)
        particles(c, 120, 11, after, (60, 50, 50), (80, 260), (4, 14), 40, 190)
        particles(c, 70, 12, after, (255, 160, 60), (-300, -120), (3, 7), 80, 230)
        if after < 0.2:
            fl = Image.new('RGBA', (W, H), (255, 255, 255, int(255 * (1 - after / 0.2))))
            c.alpha_composite(fl)
    # texts
    a = ease_back((t - 0.5) / .5)
    text(c, 'HACE 66 MILLONES DE AÑOS', 540, 400, 52, (255, 226, 70), stroke=7, scale=a)
    b = ease_back((t - 2.8) / .5)
    if after < 0:
        text(c, 'ASTEROIDE: 10 KM', 540, 500, 70, (255, 255, 255), stroke=8, scale=b, shadow=6)
    else:
        text(c, '¡IMPACTO!', 540, 560, 140, (255, 90, 60), stroke=12, scale=ease_back(after / .4), shadow=10, rot=-4)


def sparkle(c, x, y, r):
    d = ImageDraw.Draw(c)
    d.polygon([(x, y - r), (x + r * .25, y - r * .25), (x + r, y), (x + r * .25, y + r * .25),
               (x, y + r), (x - r * .25, y + r * .25), (x - r, y), (x - r * .25, y - r * .25)], fill=(255, 240, 120))


def shake(img, t, ti):
    a = t - ti
    if 0 <= a < 0.9:
        amp = 26 * (1 - a / 0.9)
        dx = int(math.sin(a * 90) * amp); dy = int(math.cos(a * 73) * amp)
        out = Image.new('RGBA', img.size, (0, 0, 0, 255))
        out.paste(img, (dx, dy))
        return out
    return img


def sc_birds(c, t, T, M):
    c.alpha_composite(gradient(((0, (255, 170, 190)), (.45, (255, 214, 160)), (1, (255, 240, 200)))))
    sun(c, 540, 700, 190, (255, 250, 210))
    for i, (x, y, w) in enumerate([(100, 380, 340), (700, 520, 300)]):
        cloud(c, (x - t * 15 * (i + 1)) % (W + 500) - 400, y, w)
    hills(c, (150, 200, 120), 960, 50, 220, t * 40, 0)
    hills(c, (110, 180, 90), 1040, 40, 180, t * 70, 2)
    ground(c, GY + 20, (110, 180, 80), (80, 150, 60), t * 180)
    m = ease_io((t - 1.5) / 1.5)  # morph trex -> chicken
    ph = walk_phase(t, 180, 1.2, 120)
    place(c, 'trex', 560, GY + 60, 1.1, ph, alpha=1 - m)
    place(c, 'chicken', 560, GY + 60, 1.45, (t * 1.4) % 1 if m > 0 else 0, alpha=m)
    a = ease_back((t - 3.6) / .5)
    if a > 0:
        text(c, '¡LAS AVES SON', 540, 440, 90, (255, 255, 255), stroke=10, scale=a, shadow=8)
        text(c, 'DINOSAURIOS!', 540, 550, 100, (255, 226, 70), stroke=10, scale=a, shadow=8)
        for i in range(6):
            ang = i * 1.05 + t * 2
            r = 360 + 15 * math.sin(t * 6 + i)
            xx = 540 + r * math.cos(ang) * 1.0; yy = 495 + r * .25 * math.sin(ang)
            sparkle(c, xx, yy, 22 + 8 * math.sin(t * 6 + i))


def sc_cta(c, t, T, M):
    c.alpha_composite(gradient(((0, (60, 20, 120)), (.5, (200, 50, 120)), (1, (255, 140, 80)))))
    sun(c, 540, 760, 200, (255, 214, 130))
    stars(c, 50, 4, t=t, ymax=600)
    ground(c, GY + 20, (60, 24, 80), (40, 14, 60), t * 240, tuft=(40, 14, 60))
    order = ['raptor', 'trike', 'trex', 'brachio', 'raptor', 'trike']
    scs = {'raptor': 1.0, 'trike': .6, 'trex': .62, 'brachio': .42}
    for i, nm in enumerate(order):
        x = (i * 380 - t * 240) % (6 * 380 + 400) - 300
        s = scs[nm]
        sl = {'raptor': 70, 'trike': 80, 'trex': 120, 'brachio': 70}[nm]
        place(c, nm, x, GY + 40, s, walk_phase(t, 240, s, sl) + i * .13, tint=(24, 8, 40))
    s = ease_back(t / .6)
    text(c, 'SÍGUEME', 540, 420, 160, (255, 255, 255), stroke=12, scale=s, shadow=10)
    text(c, 'PARA MÁS HISTORIAS', 540, 560, 64, (255, 226, 70), stroke=8, scale=ease_back((t - .3) / .5))
    pul = 1 + 0.06 * math.sin(t * 7)
    bw, bh = int(520 * pul), int(130 * pul)
    pill(c, 540, 760, bw, bh, (255, 40, 80), 255)
    text(c, '+ SEGUIR', 540, 760, int(70 * pul), (255, 255, 255), stroke=0)
    for i in range(7):
        ph = (t * .35 + i * .15) % 1
        heart(c, 160 + i * 130 + math.sin(t * 2 + i) * 30, 1000 - ph * 760, 24 + (i % 3) * 8, (255, 70, 110), int(255 * (1 - ph)))


SCENES = [
    dict(key='hook', fn=sc_hook, chip=('DINOSAURIOS', 'La historia en 1 minuto'),
         sents=['¿Sabías que los dinosaurios dominaron la Tierra durante 165 millones de años?',
                'Hoy te cuento su historia, ¡en un minuto!']),
    dict(key='trias', fn=sc_trias, chip=('TRIÁSICO', 'Hace 230 millones de años'),
         sents=['Todo empezó hace 230 millones de años, en el Triásico.',
                'Eran pequeños, veloces, y corrían sobre dos patas.']),
    dict(key='juras', fn=sc_juras, chip=('JURÁSICO', 'La era de los gigantes'),
         sents=['Después llegó el Jurásico: ¡la era de los gigantes!',
                'Algunos medían más de 30 metros, y pesaban como diez elefantes.']),
    dict(key='creta', fn=sc_creta, chip=('CRETÁCICO', 'Hace 68 millones de años'),
         sents=['En el Cretácico apareció el rey: el Tiranosaurio Rex, con una mordida capaz de triturar huesos.',
                'Y dato loco: ¡el Rex vivió más cerca de nosotros, que del Estegosaurio!']),
    dict(key='ptero', fn=sc_ptero, chip=('EN EL CIELO', 'Pterosaurios'),
         sents=['Mientras tanto, en el cielo volaban los pterosaurios.',
                'Pero ojo: ¡ellos no eran dinosaurios!']),
    dict(key='aster', fn=sc_asteroid, chip=('EL FINAL', 'Hace 66 millones de años'),
         sents=['Hasta que, hace 66 millones de años, un asteroide de 10 kilómetros chocó contra la Tierra.',
                'El cielo se oscureció, y el mundo cambió para siempre.']),
    dict(key='birds', fn=sc_birds, chip=('¿Y DESPUÉS?', 'Los sobrevivientes'),
         sents=['¿Y los dinosaurios? Sobrevivieron... ¡como aves!',
                'Sí: esa gallina de tu patio es un dinosaurio.']),
    dict(key='cta', fn=sc_cta, chip=('HOY', 'Los dinosaurios siguen aquí'),
         sents=['Así que, en realidad, los dinosaurios nunca se fueron.',
                'Sígueme para más historias increíbles.']),
]
