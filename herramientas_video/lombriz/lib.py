import math, random
from functools import lru_cache
import numpy as np
from PIL import Image, ImageDraw, ImageFont

W, H = 1080, 1920
FPS = 24
FD = '/usr/share/fonts/opentype/inter/'
S = 3  # supersample for sprites


@lru_cache(maxsize=None)
def font(sz, w='ExtraBold'):
    return ImageFont.truetype(FD + f'Inter-{w}.otf', sz)


def lerp(a, b, t): return a + (b - a) * t
def clamp(x, a=0.0, b=1.0): return max(a, min(b, x))
def ease_out(t): t = clamp(t); return 1 - (1 - t) ** 3
def ease_io(t): t = clamp(t); return t * t * (3 - 2 * t)
def ease_back(t):
    t = clamp(t); c1 = 1.70158; c3 = c1 + 1
    return 1 + c3 * (t - 1) ** 3 + c1 * (t - 1) ** 2


@lru_cache(maxsize=None)
def gradient(stops, h=H):
    ys = np.linspace(0, 1, h)
    pos = [s[0] for s in stops]
    cols = np.array([s[1] for s in stops], dtype=float)
    arr = np.stack([np.interp(ys, pos, cols[:, i]) for i in range(3)], axis=1)
    arr = np.repeat(arr[:, None, :], W, axis=1).astype(np.uint8)
    return Image.fromarray(arr, 'RGB').convert('RGBA')


def bez(p0, p1, p2, n=28):
    out = []
    for i in range(n):
        t = i / (n - 1)
        out.append(((1 - t) ** 2 * p0[0] + 2 * (1 - t) * t * p1[0] + t * t * p2[0],
                    (1 - t) ** 2 * p0[1] + 2 * (1 - t) * t * p1[1] + t * t * p2[1]))
    return out


class Dr:
    def __init__(s, w, h):
        s.im = Image.new('RGBA', (w * S, h * S), (0, 0, 0, 0))
        s.d = ImageDraw.Draw(s.im)

    def poly(s, pts, c): s.d.polygon([(x * S, y * S) for x, y in pts], fill=c)

    def ell(s, cx, cy, rx, ry, c):
        s.d.ellipse([(cx - rx) * S, (cy - ry) * S, (cx + rx) * S, (cy + ry) * S], fill=c)

    def rell(s, cx, cy, rx, ry, ang, c, n=44):
        pts = []
        for i in range(n):
            a = 2 * math.pi * i / n
            x = rx * math.cos(a); y = ry * math.sin(a)
            pts.append((cx + x * math.cos(ang) - y * math.sin(ang), cy + x * math.sin(ang) + y * math.cos(ang)))
        s.poly(pts, c)

    def limb(s, p0, p1, w, c):
        s.d.line([(p0[0] * S, p0[1] * S), (p1[0] * S, p1[1] * S)], fill=c, width=int(w * S))
        s.ell(p0[0], p0[1], w / 2, w / 2, c)
        s.ell(p1[0], p1[1], w / 2, w / 2, c)

    def tube(s, pts, w0, w1, c):
        n = len(pts)
        for i, p in enumerate(pts):
            w = lerp(w0, w1, i / (n - 1))
            s.ell(p[0], p[1], w / 2, w / 2, c)


def leg(d, hip, phase, L1, L2, gy, SL, w, col, foot=40, lift=40, xoff=0, toes=True):
    p = phase % 1
    if p < 0.5:
        fx = hip[0] + xoff + SL / 2 - SL * (p / 0.5); fy = gy
    else:
        u = (p - 0.5) / 0.5
        fx = hip[0] + xoff - SL / 2 + SL * u; fy = gy - lift * math.sin(math.pi * u)
    dx, dy = fx - hip[0], fy - hip[1]
    dist = min(math.hypot(dx, dy), L1 + L2 - 0.5)
    a = math.atan2(dy, dx)
    cosk = (L1 * L1 + dist * dist - L2 * L2) / (2 * L1 * dist)
    k = math.acos(max(-1, min(1, cosk)))
    kx = hip[0] + L1 * math.cos(a - k); ky = hip[1] + L1 * math.sin(a - k)
    fx = hip[0] + dist * math.cos(a); fy = hip[1] + dist * math.sin(a)
    d.limb(hip, (kx, ky), w, col)
    d.limb((kx, ky), (fx, fy), w * 0.8, col)
    if toes:
        d.limb((fx - 3, fy - w * 0.3), (fx + foot, fy - w * 0.3 + (2 if fy >= gy - 1 else 8)), w * 0.65, col)


# ---------------------------------------------------------------- sprites
def d_trex(d, ph, mouth):
    gy = 492
    body = (118, 150, 74); dark = (82, 108, 52); belly = (216, 206, 142); stripe = (92, 120, 58)
    hip = (330, 300)
    leg(d, hip, ph + .5, 120, 120, gy, 120, 40, dark, foot=50, lift=55, xoff=-10)
    d.tube(bez((250, 250), (120, 255), (8, 345)), 104, 10, body)
    d.rell(345, 258, 172, 100, -0.12, body)
    d.rell(350, 305, 140, 55, -0.1, belly)
    for i in range(5):
        x = 230 + i * 45
        d.poly([(x, 175 + i * -4), (x + 28, 168 + i * -4), (x + 18, 215)], stripe)
    d.tube(bez((440, 240), (480, 195), (525, 145)), 96, 74, body)
    # jaw
    jw = mouth * 0.42
    d.rell(590 + 6 * jw, 150 + 38 * mouth, 82, 22, 0.1 + jw, belly)
    d.rell(578, 125, 100, 56, 0.12, body)
    d.rell(600, 120, 62, 36, 0.12, body)
    # mouth
    if mouth > 0.1:
        d.poly([(530, 156), (655, 160 + 30 * mouth), (665, 150), (540, 148)], (150, 40, 50))
    for i in range(6):
        x = 565 + i * 15
        d.poly([(x, 152 + i), (x + 8, 152 + i), (x + 4, 168 + i + 12 * mouth)], (250, 250, 240))
    d.ell(572, 108, 11, 11, (255, 230, 80)); d.ell(574, 108, 5, 7, (20, 20, 20))
    d.ell(655, 118, 4, 3, (50, 70, 30))
    # arm
    d.limb((448, 270), (482, 305), 13, dark)
    d.limb((482, 305), (498, 300), 8, (240, 240, 230))
    leg(d, (345, 305), ph, 120, 120, gy, 120, 46, body, foot=55, lift=55, xoff=-10)


def d_brachio(d, ph, mouth):
    gy = 680
    body = (96, 150, 120); dark = (64, 108, 86); belly = (200, 214, 160)
    L = lambda hip, p, c: leg(d, hip, p, 140, 140, gy, 70, 66, c, foot=36, lift=28, xoff=0)
    L((330, 440), ph + .5, dark); L((600, 440), ph, dark)
    d.tube(bez((260, 380), (140, 410), (14, 500)), 150, 10, body)
    d.rell(450, 390, 215, 112, 0, body)
    d.rell(450, 440, 170, 55, 0, belly)
    d.tube(bez((580, 370), (730, 330), (745, 100)), 150, 46, body)
    d.rell(790, 78, 54, 30, 0.25, body)
    d.ell(775, 66, 8, 8, (255, 255, 255)); d.ell(777, 67, 4, 5, (20, 20, 20))
    d.ell(822, 90, 4, 3, (60, 90, 70))
    L((380, 440), ph, body); L((650, 440), ph + .5, body)
    for i in range(6):
        x = 330 + i * 50
        d.ell(x, 330 - (i % 2) * 6, 14, 10, (74, 124, 98))


def d_trike(d, ph, mouth):
    gy = 452
    body = (150, 124, 92); dark = (106, 86, 62); belly = (224, 205, 160)
    leg(d, (210, 290), ph + .5, 85, 85, gy, 80, 46, dark, foot=36, lift=32)
    leg(d, (440, 290), ph, 85, 85, gy, 80, 46, dark, foot=36, lift=32)
    d.tube(bez((180, 250), (90, 260), (4, 330)), 110, 8, body)
    d.rell(330, 280, 190, 110, 0, body)
    d.rell(330, 330, 150, 50, 0, belly)
    # frill
    d.rell(505, 235, 96, 118, 0.35, (210, 108, 84))
    d.rell(505, 235, 74, 96, 0.35, (230, 160, 100))
    for a in range(7):
        ang = -1.6 + a * 0.5
        d.ell(505 + 102 * math.cos(ang + 0.35), 235 + 124 * math.sin(ang + 0.35), 12, 12, (250, 220, 130))
    d.rell(575, 305, 96, 66, 0.12, body)
    d.rell(645, 330, 52, 40, 0.2, body)
    # beak
    d.poly([(665, 300), (730, 330), (690, 360), (650, 345)], (235, 205, 120))
    # horns
    d.poly([(585, 270), (610, 262), (720, 150), (700, 175)], (250, 245, 225))
    d.poly([(545, 262), (572, 260), (640, 130), (620, 150)], (250, 245, 225))
    d.poly([(690, 312), (715, 312), (735, 280)], (250, 245, 225))
    d.ell(600, 282, 11, 11, (255, 255, 255)); d.ell(603, 283, 5, 7, (20, 20, 20))
    leg(d, (225, 292), ph, 85, 85, gy, 80, 52, body, foot=38, lift=32)
    leg(d, (455, 292), ph + .5, 85, 85, gy, 80, 52, body, foot=38, lift=32)


def d_raptor(d, ph, mouth):
    gy = 282
    body = (214, 150, 76); dark = (160, 100, 50); belly = (244, 222, 170)
    leg(d, (190, 150), ph + .5, 62, 62, gy, 70, 22, dark, foot=26, lift=34)
    d.tube(bez((120, 130), (50, 130), (6, 200)), 38, 4, body)
    d.rell(205, 125, 90, 40, -0.2, body)
    d.rell(215, 140, 70, 20, -0.2, belly)
    d.tube(bez((270, 105), (300, 75), (318, 55)), 36, 28, body)
    d.rell(342, 48, 40, 22, 0.2, body)
    d.ell(336, 40, 7, 7, (255, 255, 255)); d.ell(338, 40, 3.5, 4.5, (20, 20, 20))
    d.limb((270, 135), (298, 160), 8, dark)
    leg(d, (200, 152), ph, 62, 62, gy, 70, 25, body, foot=28, lift=34)


def d_ptero(d, ph, mouth):
    body = (200, 120, 90); dark = (140, 74, 60); mem = (225, 160, 110)
    th = math.sin(2 * math.pi * ph)
    def wing(dx, col, k):
        sh = (440 + dx, 250)
        tip = (330 + dx - 40 * (1 - abs(th)), 250 - 300 * th * k)
        d.poly([sh, (470 + dx, 262), tip, (385 + dx, 270), (300 + dx, 300 - 60 * th)], col)
        d.limb(sh, tip, 9, dark)
    wing(-14, (190, 120, 90), 0.9)
    d.rell(450, 272, 82, 30, -0.12, body)
    d.tube(bez((510, 262), (560, 245), (640, 262)), 36, 14, body)
    d.poly([(640, 258), (730, 268), (642, 268)], (235, 190, 120))
    d.poly([(520, 245), (440, 190), (505, 262)], (230, 80, 70))
    d.ell(585, 252, 7, 7, (255, 255, 255)); d.ell(587, 252, 3.5, 4.5, (20, 20, 20))
    d.limb((380, 285), (310, 320), 8, dark)
    wing(0, mem, 1.0)


def d_chicken(d, ph, mouth):
    gy = 492
    white = (250, 246, 236); red = (222, 52, 56); org = (250, 170, 40)
    p = ph % 1
    leg(d, (255, 400), p + .5, 45, 45, gy, 50, 11, org, foot=30, lift=24)
    d.tube(bez((160, 330), (90, 300), (70, 220)), 30, 14, (170, 90, 60))
    d.tube(bez((160, 340), (80, 340), (50, 280)), 28, 14, (200, 120, 70))
    d.tube(bez((165, 320), (100, 270), (110, 190)), 26, 12, (130, 70, 50))
    d.rell(255, 335, 128, 98, 0.15, white)
    d.tube(bez((340, 290), (365, 250), (360, 215)), 70, 52, white)
    d.ell(360, 205, 55, 52, white)
    d.ell(345, 150, 17, 22, red); d.ell(368, 142, 17, 24, red); d.ell(390, 152, 15, 20, red)
    d.poly([(410, 200), (468, 222), (410, 240)], org)
    d.ell(392, 250, 16, 22, red)
    d.ell(380, 190, 8, 8, (20, 20, 20)); d.ell(382, 188, 2.5, 2.5, (255, 255, 255))
    d.rell(235, 345, 74, 48, 0.2, (232, 226, 214))
    leg(d, (270, 402), p, 45, 45, gy, 50, 13, org, foot=32, lift=24)


def d_human(d, ph, mouth):
    d.ell(20, 12, 10, 10, (30, 30, 40)); d.limb((20, 22), (20, 70), 14, (30, 30, 40))
    d.limb((20, 70), (10, 112), 9, (30, 30, 40)); d.limb((20, 70), (30, 112), 9, (30, 30, 40))
    d.limb((20, 30), (6, 62), 7, (30, 30, 40)); d.limb((20, 30), (34, 62), 7, (30, 30, 40))


SPR = {
    'trex': (d_trex, (760, 520), (330, 492)),
    'brachio': (d_brachio, (1000, 700), (500, 680)),
    'trike': (d_trike, (760, 470), (330, 452)),
    'raptor': (d_raptor, (420, 300), (190, 282)),
    'ptero': (d_ptero, (900, 500), (450, 262)),
    'chicken': (d_chicken, (520, 520), (255, 492)),
    'human': (d_human, (40, 120), (20, 112)),
}


@lru_cache(maxsize=2048)
def get_sprite(name, ph16, m4, sc100, tint):
    fn, size, anchor = SPR[name]
    dr = Dr(*size)
    fn(dr, ph16 / 16.0, m4 / 4.0)
    sc = sc100 / 100.0
    im = dr.im.resize((max(1, int(size[0] * sc)), max(1, int(size[1] * sc))), Image.LANCZOS)
    if tint:
        a = im.getchannel('A')
        im = Image.new('RGBA', im.size, tint + (255,))
        im.putalpha(a)
    return im, anchor[0] * sc, anchor[1] * sc


def place(c, name, x, y, scale, phase=0.0, mouth=0.0, tint=None, alpha=1.0, flip=False):
    im, ax, ay = get_sprite(name, int(phase % 1 * 16) % 16, int(round(mouth * 4)), int(round(scale * 100)), tint)
    if flip:
        im = im.transpose(Image.FLIP_LEFT_RIGHT); ax = im.width - ax
    if alpha < 1:
        im = im.copy(); a = im.getchannel('A').point(lambda v: int(v * alpha)); im.putalpha(a)
    c.paste(im, (int(x - ax), int(y - ay)), im)


# ---------------------------------------------------------------- scenery
def hills(c, color, base, amp, wl, off, ph=0.0):
    d = ImageDraw.Draw(c)
    pts = [(0, H)]
    for x in range(0, W + 12, 12):
        y = base + amp * math.sin((x + off) / wl + ph) + amp * 0.5 * math.sin((x + off) / (wl * 0.43) + ph * 2)
        pts.append((x, y))
    pts.append((W, H))
    d.polygon(pts, fill=color)


@lru_cache(maxsize=64)
def glow_layer(r, col):
    n = 2 * r * 2 + 4
    lay = Image.new('RGBA', (n, n), (0, 0, 0, 0))
    d = ImageDraw.Draw(lay)
    for k in range(8, -1, -1):
        rr = r * (1 + k * 0.28)
        a = int(34 * (1 - k / 9))
        d.ellipse([n / 2 - rr, n / 2 - rr, n / 2 + rr, n / 2 + rr], fill=col + (a,)) if rr < n / 2 else None
    d.ellipse([n / 2 - r, n / 2 - r, n / 2 + r, n / 2 + r], fill=col + (255,))
    return lay


def sun(c, cx, cy, r, col):
    lay = glow_layer(r, col)
    c.paste(lay, (int(cx - lay.width / 2), int(cy - lay.height / 2)), lay)


@lru_cache(maxsize=32)
def cloud_img(w):
    lay = Image.new('RGBA', (w + 40, w // 2 + 40), (0, 0, 0, 0))
    d = ImageDraw.Draw(lay)
    for dx, dy, r in [(0.2, 0.55, .22), (0.38, 0.4, .3), (0.62, 0.45, .27), (0.8, 0.6, .2), (0.5, 0.62, .3)]:
        d.ellipse([20 + w * dx - w * r, 20 + w * dy - w * r * .8, 20 + w * dx + w * r, 20 + w * dy + w * r * .8], fill=(255, 255, 255, 235))
    return lay


def cloud(c, x, y, w):
    im = cloud_img(w)
    c.paste(im, (int(x), int(y)), im)


def ground(c, gy, col, dark, off, tuft=None):
    d = ImageDraw.Draw(c)
    d.rectangle([0, gy, W, H], fill=col)
    d.rectangle([0, gy, W, gy + 14], fill=dark)
    for i, yy in enumerate(range(gy + 60, H, 140)):
        d.rectangle([0, yy, W, yy + 60 + i * 6], fill=tuple(int(v * 0.93) for v in col))
    tuft = tuft or dark
    sp = 120
    for i in range(-1, W // sp + 3):
        x = i * sp - (off % sp)
        d.polygon([(x, gy + 6), (x + 14, gy - 26), (x + 28, gy + 6)], fill=tuft)
        d.polygon([(x + 22, gy + 6), (x + 40, gy - 38), (x + 56, gy + 6)], fill=tuft)


def palm(c, x, gy, h, sway, leaf=(40, 120, 60), trunk=(112, 82, 52)):
    d = ImageDraw.Draw(c)
    top = (x + sway * 14, gy - h)
    pts = bez((x, gy), (x + 18, gy - h * .5), top, 22)
    for i, p in enumerate(pts):
        r = lerp(h * 0.045, h * 0.025, i / 21)
        d.ellipse([p[0] - r, p[1] - r, p[0] + r, p[1] + r], fill=trunk)
    for k in range(7):
        ang = -math.pi / 2 + (k - 3) * 0.55 + sway * 0.06
        ln = h * 0.5
        end = (top[0] + ln * math.cos(ang) * 1.1, top[1] + ln * math.sin(ang) * 0.45 + ln * 0.5)
        ctl = (top[0] + ln * 0.55 * math.cos(ang), top[1] + ln * 0.6 * math.sin(ang) - 20)
        lp = bez(top, ctl, end, 40)
        for i, p in enumerate(lp):
            r = lerp(h * 0.035, h * 0.008, i / 39)
            d.ellipse([p[0] - r, p[1] - r, p[0] + r, p[1] + r], fill=leaf)


def stars(c, n, seed, tw=0.0, t=0.0, ymax=1100):
    rnd = random.Random(seed)
    d = ImageDraw.Draw(c)
    for i in range(n):
        x = rnd.random() * W; y = rnd.random() * ymax; r = rnd.random() * 2.5 + 1
        a = int(140 + 115 * math.sin(t * 3 + i))
        d.ellipse([x - r, y - r, x + r, y + r], fill=(255, 255, 255, max(60, a)))


def text(c, txt, cx, cy, size, fill=(255, 255, 255), stroke=0, sfill=(0, 0, 0), weight='ExtraBold',
         scale=1.0, rot=0, alpha=1.0, shadow=0):
    f = font(size, weight)
    bb = f.getbbox(txt, stroke_width=stroke)
    w = bb[2] - bb[0] + 2 * stroke + 24; h = bb[3] - bb[1] + 2 * stroke + 24 + shadow
    lay = Image.new('RGBA', (w, h), (0, 0, 0, 0))
    d = ImageDraw.Draw(lay)
    if shadow:
        d.text((12 + stroke - bb[0], 12 + stroke - bb[1] + shadow), txt, font=f, fill=(0, 0, 0, 150),
               stroke_width=stroke, stroke_fill=(0, 0, 0, 150))
    d.text((12 + stroke - bb[0], 12 + stroke - bb[1]), txt, font=f, fill=fill, stroke_width=stroke, stroke_fill=sfill)
    if scale != 1:
        lay = lay.resize((max(1, int(w * scale)), max(1, int(h * scale))), Image.LANCZOS)
    if rot:
        lay = lay.rotate(rot, expand=True, resample=Image.BICUBIC)
    if alpha < 1:
        a = lay.getchannel('A').point(lambda v: int(v * alpha)); lay.putalpha(a)
    c.paste(lay, (int(cx - lay.width / 2), int(cy - lay.height / 2)), lay)


def pill(c, cx, cy, w, h, fill, alpha=210):
    lay = Image.new('RGBA', (w, h), (0, 0, 0, 0))
    ImageDraw.Draw(lay).rounded_rectangle([0, 0, w - 1, h - 1], radius=h // 2, fill=fill + (alpha,))
    c.paste(lay, (int(cx - w / 2), int(cy - h / 2)), lay)


def particles(c, n, seed, t, col, speed=(0, 60), size=(2, 6), drift=30, alpha=200):
    rnd = random.Random(seed)
    lay = Image.new('RGBA', (W, H), (0, 0, 0, 0))
    d = ImageDraw.Draw(lay)
    for i in range(n):
        x0 = rnd.random() * W; y0 = rnd.random() * H
        sp = lerp(speed[0], speed[1], rnd.random()); r = lerp(size[0], size[1], rnd.random())
        x = (x0 + math.sin(t + i) * drift) % W
        y = (y0 + sp * t) % (H + 40) - 20
        d.ellipse([x - r, y - r, x + r, y + r], fill=col + (alpha,))
    c.alpha_composite(lay)


def heart(c, cx, cy, s, col, alpha=255):
    lay = Image.new('RGBA', (int(s * 3), int(s * 3)), (0, 0, 0, 0))
    d = ImageDraw.Draw(lay)
    o = s * 1.5
    d.ellipse([o - s, o - s * 1.0, o, o], fill=col + (alpha,))
    d.ellipse([o, o - s * 1.0, o + s, o], fill=col + (alpha,))
    d.polygon([(o - s * 0.98, o - s * 0.22), (o + s * 0.98, o - s * 0.22), (o, o + s * 1.05)], fill=col + (alpha,))
    c.paste(lay, (int(cx - o), int(cy - o)), lay)
