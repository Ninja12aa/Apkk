import math, bpy
import scene3d as S
from scene3d import (M, prim, empty, mesh_obj, ik, gait, walk_phase, Dino, lin)
from skin import loft, skin

P2 = math.pi / 2


def eye(parent, loc, r=.14, col=(255, 214, 70)):
    prim('sphere', loc, (r, r * .8, r), mat=M(col, .2), parent=parent, sub=2, smooth=True)
    prim('sphere', (loc[0] + r * .35, loc[1] * 1.03, loc[2]), (r * .5, r * .45, r * .75), mat=M((20, 18, 16), .3), parent=parent, sub=1, smooth=True)


def teeth(parent, xs, y, z, size, flip=True):
    for x in xs:
        prim('cone', (x, y, z), (size * .45, size * .45, size), (0, math.pi if flip else 0, 0), M((250, 248, 235)), parent, v=5)


class Leg:
    def __init__(s, parent, pos, L1, L2, w, mat, foot=.6, claws=True, thick=1.0):
        s.L1, s.L2, s.hz = L1, L2, pos[2]
        s.hip = empty(pos, parent)
        loft([(-.2 * L1, 0, 0, w * 1.0 * thick, w * 1.15), (.2 * L1, 0, 0, w * 1.12 * thick, w * 1.3), (.65 * L1, 0, 0, w * .8, w * .85), (L1 + .05, 0, 0, w * .6, w * .62)],
             mat, s.hip, ring=12, rot=(0, P2, 0))
        s.knee = empty((0, 0, -L1), s.hip)
        loft([(-.05, 0, 0, w * .62, w * .64), (.35 * L2, 0, 0, w * .5, w * .55), (L2 + .05, 0, 0, w * .36, w * .38)], mat, s.knee, ring=12, rot=(0, P2, 0))
        s.ank = empty((0, 0, -L2), s.knee)
        loft([(-w * .5, 0, w * .35, w * .34, w * .3), (foot * .45, 0, w * .26, w * .42, w * .26), (foot, 0, w * .18, w * .3, w * .16), (foot * 1.12, 0, w * .12, w * .14, w * .1)],
             mat, s.ank, ring=10)
        if claws:
            for k in (-1, 0, 1):
                prim('cone', (foot * 1.1, k * w * .26, w * .12), (w * .1, w * .1, w * .36), (0, P2, 0), M((60, 52, 44), .5), s.ank, v=5)

    def pose(s, p, SL, lift, scale=1.0):
        fx, fz = gait(p, SL, lift)
        t1, t2 = ik(s.L1, s.L2, (0, s.hz), (fx, fz))
        s.hip.rotation_euler = (0, t1, 0); s.knee.rotation_euler = (0, t2, 0); s.ank.rotation_euler = (0, -(t1 + t2), 0)


S.Leg = Leg


def make_biped(kind='trex', S_=1.0, hz=2.2):
    d = Dino(); R = empty(); d.R = R; d.S = S_; R.scale = (S_, S_, S_); d.hz = hz; d.SL = hz
    if kind == 'trex':
        m = skin('trex', (92, 100, 56), (210, 190, 130), (46, 50, 28), scale=16, bump=.9, stripes=.75, banding=2.2, rough=.55)
        slim, hs, tl, arms, wl, snout = 1.0, 1.18, 1.0, .35, .5, 0
    else:
        m = skin('raptor', (196, 112, 52), (240, 214, 160), (60, 30, 18), scale=22, bump=.7, stripes=1.0, banding=3.5, rough=.55)
        slim, hs, tl, arms, wl, snout = .72, .78, 1.25, .5, .36, .35
    loft([(-1.7, 0, hz + .55, .4 * slim, .5), (-.9, 0, hz + .6, .78 * slim, .85), (0, 0, hz + .6, 1.0 * slim, 1.05), (1.0, 0, hz + .8, .95 * slim, 1.0), (1.8, 0, hz + 1.1, .68 * slim, .72)], m, R, ring=18)
    N = empty((1.55, 0, hz + 1.25), R, (0, -.62, 0)); d.N = N
    loft([(-.3, 0, 0, .62 * slim, .66), (.5, 0, 0, .5 * slim, .56), (1.05, 0, 0, .44 * slim, .5)], m, N, ring=14)
    Hd = empty((1.0, 0, .05), N, (0, .6, 0)); d.Hd = Hd
    hl = 1 + snout
    loft([(-.2 * hs, 0, 0, .5 * hs * slim, .52 * hs), (.45 * hs, 0, .06 * hs, .6 * hs * slim, .52 * hs), (1.0 * hs * hl, 0, .0, .44 * hs * slim, .4 * hs),
          (1.6 * hs * hl, 0, -.04 * hs, .34 * hs * slim, .3 * hs), (2.0 * hs * hl, 0, -.07 * hs, .26 * hs * slim, .22 * hs)], m, Hd, ring=14, sub=2)
    prim('sphere', (.55 * hs, 0, .42 * hs), (.4 * hs, .5 * hs * slim, .16 * hs), mat=m, parent=Hd, sub=2, smooth=True)
    for sg in (-1, 1):
        eye(Hd, (.62 * hs, sg * .5 * hs * slim, .3 * hs), .15 * hs)
        prim('sphere', (1.75 * hs * hl, sg * .12, .1 * hs), (.05, .04, .04), mat=M((20, 18, 16), .3), parent=Hd, sub=1)
    for sg in (-1, 1):
        teeth(Hd, [(.7 + i * .24) * hs * (hl if i > 2 else 1) for i in range(6)], sg * .3 * hs * slim, -.28 * hs, .1 * hs)
    J = empty((.4 * hs, 0, -.28 * hs), Hd); d.J = J
    loft([(0, 0, 0, .26 * hs * slim, .12 * hs), (.7 * hs, 0, -.02, .36 * hs * slim, .13 * hs), (1.4 * hs * hl, 0, 0, .27 * hs * slim, .1 * hs), (1.8 * hs * hl, 0, .02, .15 * hs, .07 * hs)],
         M((190, 70, 85), .4) if False else m, J, ring=12)
    for sg in (-1, 1):
        teeth(J, [(.5 + i * .22) * hs for i in range(5)], sg * .24 * hs * slim, .1 * hs, .08 * hs, flip=False)
        a = empty((1.2, sg * .66 * slim, hz + .5), R, (0, .45, 0))
        loft([(0, 0, 0, .15, .14), (.55 * arms / .35, 0, 0, .1, .1)], m, a, ring=8, rot=(0, P2, 0))
        for k in (-1, 1): prim('cone', (.5 * arms / .35 + .08, k * .05, 0), (.03, .03, .18), (0, P2 + 1.2, 0), M((250, 248, 235)), a, v=4)
    d.tail = []; prev = R; nseg = 7
    for i in range(nseg):
        e = empty((-1.65, 0, hz + .6) if i == 0 else (-.85 * tl, 0, -.02), prev); d.tail.append(e)
        r0 = (.52 - .46 * i / nseg) * 1.0; r1 = (.52 - .46 * (i + 1) / nseg)
        loft([(.1, 0, 0, r0 * (.85 if i == 0 else 1), r0 * 1.05), (-.85 * tl - .1, 0, -.02, r1 * .98, r1 * 1.0)], m, e, ring=12, sub=1)
        prev = e
    r = hz * .62
    d.legs = [Leg(R, (0, sg * .66 * slim, hz), r, r, wl, m, foot=.75 if kind == 'trex' else .6, thick=1.0) for sg in (1, -1)]
    return d


def pose_biped(d, t, v, off=0.0, roar=0.0, sway=1.0):
    p = walk_phase(t, v, d.SL, d.S) + off
    d.legs[0].pose(p, d.SL, d.hz * .22); d.legs[1].pose(p + .5, d.SL, d.hz * .22)
    for i, e in enumerate(d.tail): e.rotation_euler = (0, 0, .13 * sway * math.sin(t * 2.4 - i * .55) + (.05 if i == 0 else 0))
    d.N.rotation_euler = (0, -.62 + .04 * math.sin(t * 4.8), .05 * math.sin(t * 2.2))
    d.J.rotation_euler = (0, .75 * roar, 0); d.Hd.rotation_euler = (0, .6 - .3 * roar, 0)
    d.R.location.z = (.07 * d.S * math.sin(p * 4 * math.pi)) if v > 0 else .03 * d.S * math.sin(t * 2)


def make_quad(kind, S_=1.0):
    d = Dino(); R = empty(); d.R = R; d.S = S_; R.scale = (S_, S_, S_); d.kind = kind
    if kind == 'brachio':
        m = skin('brachio', (112, 130, 98), (196, 192, 160), (70, 84, 62), scale=9, bump=1.1, stripes=.5, banding=1.6, rough=.75)
        hz = 3.0; d.hz = hz; d.SL = 1.9
        loft([(-2.5, 0, hz + .9, .55, .65), (-1.5, 0, hz + .75, 1.0, 1.1), (0, 0, hz + .65, 1.3, 1.35), (1.6, 0, hz + .85, 1.15, 1.2), (2.6, 0, hz + 1.15, .72, .8)], m, R, ring=20)
        d.neck = []; prev = R
        for i in range(8):
            e = empty((2.4, 0, hz + 1.25) if i == 0 else (.8, 0, 0), prev, (0, -.32 if i == 0 else -.1, 0)); d.neck.append(e)
            r0 = .78 - .06 * i; r1 = .78 - .06 * (i + 1)
            loft([(-.05, 0, 0, r0 * .95, r0), (.85, 0, 0, r1 * .95, r1)], m, e, ring=12, sub=1)
            prev = e
        hd = empty((.8, 0, 0), prev, (0, .75, 0)); d.hd = hd
        loft([(-.1, 0, 0, .34, .34), (.45, 0, .04, .38, .34), (.95, 0, -.02, .26, .24), (1.2, 0, -.04, .17, .16)], m, hd, ring=12)
        for sg in (-1, 1): eye(hd, (.45, sg * .34, .2), .1, (255, 255, 255))
        d.tail = []; prev = R
        for i in range(9):
            e = empty((-2.6, 0, hz + .8) if i == 0 else (-.95, 0, 0), prev, (0, .05 if i == 0 else -.015, 0)); d.tail.append(e)
            r0 = 1.0 - .095 * i; r1 = 1.0 - .095 * (i + 1)
            loft([(.1, 0, 0, r0 * .9, r0), (-1.0, 0, 0, r1 * .9, r1)], m, e, ring=12, sub=1)
            prev = e
        L = 1.7
        d.legs = [Leg(R, (x, y, hz), L, L, .62, m, foot=.75, thick=1.0) for (x, y) in [(1.5, .95), (-1.5, .95), (1.5, -.95), (-1.5, -.95)]]
    else:
        m = skin('trike', (142, 108, 76), (214, 192, 150), (82, 58, 38), scale=14, bump=1.0, stripes=.35, banding=2.4, rough=.7)
        mf = skin('frill', (196, 98, 70), (236, 170, 110), (120, 50, 40), scale=10, bump=.8, stripes=.0, rough=.7)
        hz = 1.35; d.hz = hz; d.SL = 1.1
        loft([(-2.0, 0, hz + .55, .45, .55), (-1.0, 0, hz + .55, .95, .98), (0, 0, hz + .5, 1.15, 1.1), (1.2, 0, hz + .6, 1.1, 1.05), (2.0, 0, hz + .8, .8, .8)], m, R, ring=18)
        d.tail = []; prev = R
        for i in range(5):
            e = empty((-1.9, 0, hz + .45) if i == 0 else (-.7, 0, 0), prev); d.tail.append(e)
            r0 = .5 - .08 * i; r1 = .5 - .08 * (i + 1)
            loft([(.05, 0, 0, r0, r0 * 1.0), (-.75, 0, 0, r1, r1)], m, e, ring=10, sub=1)
            prev = e
        hd = empty((1.9, 0, hz + .35), R); d.hd = hd
        loft([(-.2, 0, 0, .55, .55), (.5, 0, .02, .62, .56), (1.1, 0, -.05, .45, .42), (1.6, 0, -.1, .26, .3), (2.0, 0, -.18, .12, .22)], m, hd, ring=14)
        loft([(1.4, 0, -.2, .08, .2), (1.95, 0, -.22, .09, .24), (2.15, 0, -.3, .02, .12)], M((236, 208, 150), .5), hd, ring=10)
        hm = M((246, 240, 222), .35)
        loft([(0, 0, 0, .13, .13), (.6, 0, 0, .08, .08), (1.25, 0, 0, .02, .02)], hm, hd, loc=(1.55, 0, .1), rot=(0, -.75, 0), ring=8)
        for sg in (-1, 1):
            loft([(0, 0, 0, .15, .15), (.8, 0, 0, .1, .1), (1.6, 0, 0, .025, .025)], hm, hd, loc=(.8, sg * .4, .42), rot=(sg * .12, -.55, 0), ring=8)
            eye(hd, (.62, sg * .5, .2), .11, (255, 255, 255))
        fr = empty((.35, 0, .5), hd, (0, -.35, 0))
        loft([(-.07, 0, 0, 1.35, 1.2), (0, 0, 0, 1.5, 1.35), (.07, 0, 0, 1.35, 1.2)], mf, fr, ring=28)
        for i in range(11):
            a = -math.pi * .5 + (i + .5) * math.pi / 11 * 1.0
            prim('cone', (0, math.sin(a) * 1.52 * -1 * -1, math.cos(a) * 1.38), (.1, .1, .22), (0, 0, 0), M((250, 224, 150), .5), fr, v=5)
        L = .8
        d.legs = [Leg(R, (x, y, hz), L, L, .42, m, foot=.55, thick=1.0) for (x, y) in [(1.1, .75), (-1.2, .75), (1.1, -.75), (-1.2, -.75)]]
    return d


def pose_quad(d, t, v, off=0.0):
    p = walk_phase(t, v, d.SL, d.S) + off
    for lg, q in zip(d.legs, [p, p + .5, p + .5, p]): lg.pose(q, d.SL, d.hz * .12)
    for i, e in enumerate(d.tail): e.rotation_euler = (0, e.rotation_euler[1], .1 * math.sin(t * 1.6 - i * .5))
    if d.kind == 'brachio':
        for i, e in enumerate(d.neck): e.rotation_euler = (0, (-.32 if i == 0 else -.1) + .04 * math.sin(t * 1.4 - i * .5), .05 * math.sin(t * 1.1 - i * .4))
        d.R.location.z = .05 * d.S * math.sin(p * 2 * math.pi)
    else:
        d.hd.rotation_euler = (0, .05 * math.sin(t * 2), .05 * math.sin(t * 1.5))
        d.R.location.z = .04 * d.S * math.sin(p * 4 * math.pi) if v > 0 else 0


def make_ptero(S_=1.0):
    d = Dino(); R = empty(); d.R = R; R.scale = (S_, S_, S_)
    m = skin('ptero', (176, 110, 86), (226, 190, 150), (90, 50, 40), scale=20, bump=.5, stripes=.5, banding=2.5)
    mw = skin('wing', (224, 160, 112), (236, 190, 140), (120, 60, 50), scale=6, bump=.08, stripes=0, rough=.8)
    loft([(-.9, 0, 0, .2, .26), (-.2, 0, 0, .42, .42), (.7, 0, 0, .38, .38), (1.1, 0, .05, .26, .26)], m, R, ring=12)
    loft([(1.0, 0, .08, .26, .24), (1.7, 0, .12, .2, .18), (2.5, 0, .1, .12, .1), (3.2, 0, .05, .06, .06)], M((225, 185, 120), .5), R, ring=10)
    loft([(.9, 0, .1, .3, .24), (1.3, 0, .15, .28, .24)], m, R, ring=10)
    loft([(0, 0, 0, .05, .05), (.7, 0, .0, .03, .12), (1.1, 0, .0, .02, .01)], M((222, 70, 62), .5), R, loc=(.9, 0, .22), rot=(0, -2.3, 0), ring=6)
    for sg in (-1, 1): eye(R, (1.35, sg * .21, .2), .08, (255, 255, 255))
    d.w = []
    for sg in (1, -1):
        inner = empty((0.3, sg * .35, .1), R)
        mesh_obj([(.5, 0, 0), (-.9, 0, 0), (-1.3, sg * 2.6, -.1), (.2, sg * 2.6, .2)], [(0, 1, 2, 3)] if sg > 0 else [(3, 2, 1, 0)], mw, inner)
        loft([(0, 0, 0, .06, .06), (2.6, 0, 0, .05, .05)], m, inner, ring=6, sub=0, loc=(.0, 0, .05), rot=(0, 0, sg * P2))
        outer = empty((0, sg * 2.6, .05), inner)
        mesh_obj([(.2, 0, .15), (-1.3, 0, -.1), (-1.2, sg * 3.0, -.15), (-.5, sg * 3.8, -.2)], [(0, 1, 2, 3)] if sg > 0 else [(3, 2, 1, 0)], mw, outer)
        loft([(0, 0, 0, .05, .05), (3.0, 0, 0, .04, .04)], m, outer, ring=6, sub=0, loc=(.2, 0, .1), rot=(0, 0, sg * P2 - sg * .15))
        d.w.append((inner, outer, sg))
    return d


def make_chicken(S_=1.0):
    d = Dino(); R = empty(); d.R = R; R.scale = (S_, S_, S_); d.S = S_
    wm = skin('feather', (250, 246, 236), (240, 232, 216), None, scale=11, bump=.8, rough=.9)
    rd = skin('comb', (214, 44, 50), (190, 36, 44), None, scale=30, bump=.3, rough=.5)
    org = M((244, 160, 40), .5)
    loft([(-1.0, 0, .95, .28, .3), (-.4, 0, 1.0, .6, .66), (.3, 0, 1.0, .7, .78), (.9, 0, 1.2, .5, .6)], wm, R, ring=16)
    d.head = empty((.75, 0, 1.6), R)
    loft([(-.2, 0, -.2, .3, .4), (.15, 0, .15, .34, .36), (.5, 0, .35, .3, .3)], wm, d.head, ring=12)
    for i, (x, z) in enumerate([(.0, .78), (.15, .85), (.3, .76)]): prim('sphere', (x, 0, z), (.1, .07, .13), mat=rd, parent=d.head, sub=2, smooth=True)
    loft([(.35, 0, .28, .1, .1), (.62, 0, .26, .04, .05)], org, d.head, ring=6)
    prim('sphere', (.45, 0, .0), (.09, .07, .15), mat=rd, parent=d.head, sub=2, smooth=True)
    for sg in (-1, 1):
        prim('sphere', (.3, sg * .26, .42), (.06, .05, .06), mat=M((20, 18, 16), .3), parent=d.head, sub=1)
        prim('sphere', (-.1, sg * .62, 1.0), (.5, .14, .4), (0, 0, 0), M((238, 232, 218), .9), R, sub=2, smooth=True)
    for k, (z, ang) in enumerate([(1.55, .35), (1.3, 0.0), (1.05, -.3)]):
        loft([(0, 0, 0, .1, .02), (.9, 0, 0, .16, .02), (1.2, 0, 0, .02, .01)], M((150, 78, 52), .7) if k != 1 else M((90, 44, 32), .7), R, loc=(-.9, 0, z), rot=(0, ang + 3.14, 0), ring=6)
    d.legs = [Leg(R, (0, sg * .3, .5), .27, .27, .07, org, foot=.3, claws=False) for sg in (1, -1)]
    d.SL = .35
    return d


def pose_chicken(d, t, v=0, off=0.0, peck=True):
    p = walk_phase(t, v, d.SL, d.S) + off
    d.legs[0].pose(p, d.SL, .1); d.legs[1].pose(p + .5, d.SL, .1)
    d.head.rotation_euler = (0, .35 * (math.sin(t * 5) ** 4 if peck else 0), 0)
    d.R.location.z = .03 * d.S * abs(math.sin(p * 2 * math.pi)) if v > 0 else 0
