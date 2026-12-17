import math, random, bpy
from mathutils import Vector
import scene3d as S
from scene3d import M, prim, empty, hide, lin, TM
from skin import loft, skin


class O: pass


def limb(p0, p1, r0, r1, mat, parent=None):
    a = Vector(p0); b = Vector(p1); v = b - a; L = v.length
    o = prim('cyl', tuple((a + b) / 2), (1, 1, L / 2), mat=mat, parent=parent, v=10)
    o.rotation_euler = v.to_track_quat('Z', 'Y').to_euler(); o.scale = ((r0 + r1) / 2, (r0 + r1) / 2, L / 2)
    return o


def make_frog(body=(255, 196, 12), leg=None, stripe=None, sc=1.0, key='frog'):
    d = O(); R = empty(); d.R = R; R.scale = (sc, sc, sc)
    leg = leg or body
    m = skin(key, body, tuple(min(255, c + 25) for c in body), None, scale=60, bump=.06, rough=.2)
    ml = skin(key + 'l', leg, leg, None, scale=60, bump=.06, rough=.2)
    loft([(-1.05, 0, .38, .32, .34), (-.55, 0, .52, .62, .56), (0, 0, .56, .62, .56), (.55, 0, .5, .5, .44), (1.05, 0, .36, .26, .24)], m, R, ring=16, sub=2)
    # head bulge
    prim('sphere', (.6, 0, .55), (.55, .5, .42), mat=m, parent=R, sub=3, smooth=True)
    eye = M((8, 8, 10), .05)
    for s in (-1, 1):
        prim('sphere', (.72, s * .3, .92), (.17, .17, .17), mat=eye, parent=R, sub=2, smooth=True)
        prim('sphere', (.76, s * .27, .98), (.04, .04, .04), mat=M((255, 255, 255), .1, 3), parent=R, sub=1)
        H = (-.55, s * .5, .4); K = (.15, s * .95, .3); A = (-.4, s * 1.0, .12); T = (.4, s * .95, .05)
        for (a, b, r0, r1) in ((H, K, .24, .18), (K, A, .17, .12), (A, T, .1, .08)): limb(a, b, r0, r1, ml, R)
        for pnt, r in ((K, .19), (A, .13)): prim('sphere', pnt, (r, r, r), mat=ml, parent=R, sub=2, smooth=True)
        prim('sphere', T, (.17, .17, .05), mat=ml, parent=R, sub=2)
        Sh = (.5, s * .38, .4); E = (.58, s * .52, .2); Hd = (.82, s * .42, .04)
        limb(Sh, E, .12, .09, ml, R); limb(E, Hd, .09, .07, ml, R)
        prim('sphere', Hd, (.14, .14, .04), mat=ml, parent=R, sub=2)
        if stripe: prim('sphere', (.05, s * .3, .98), (.85, .07, .05), (0, 0, 0), M(stripe, .3), R, sub=2, smooth=True)
    d.throat = prim('sphere', (.8, 0, .27), (.32, .3, .2), mat=m, parent=R, sub=2, smooth=True)
    return d


def frog_pose(d, t, breathe=1.0, bob=0.0):
    k = 1 + .18 * breathe * (.5 + .5 * math.sin(t * 6.0)); d.throat.scale = (.32 * k, .3 * k, .2 * k)
    d.R.rotation_euler = (0, 0, bob * math.sin(t * .8))


def make_leaf(x, y, z, s, rot=0.0, tilt=.15, col=(50, 130, 50)):
    return prim('sphere', (x, y, z), (s, s * .55, .05 * s), (tilt, 0, rot), M(col, .5), sub=3, smooth=True)


def make_dart(L=7.0):
    R = empty()
    prim('cyl', (L / 2, 0, 0), (.08, .08, L / 2), (0, 1.5708, 0), M((196, 160, 100), .6), R, v=6)
    prim('cone', (L + .45, 0, 0), (.1, .1, .5), (0, 1.5708, 0), M((200, 180, 140), .5), R, v=6)
    return R


def make_blowgun(L=30):
    R = empty()
    prim('cyl', (L / 2, 0, 0), (.32, .32, L / 2), (0, 1.5708, 0), M((92, 62, 38), .6), R, v=10)
    prim('cyl', (-.1, 0, 0), (.42, .42, .45), (0, 1.5708, 0), M((60, 40, 28), .6), R, v=10)
    return R


def make_hunter(sc=1.0):
    d = O(); R = empty(); d.R = R; R.scale = (sc, sc, sc)
    dk = M((176, 62, 44), .8); skn = M((120, 78, 52), .6)
    for s in (-1, 1): limb((0, s * 1.1, 0), (0, s * 1.2, 8), 1.0, .8, dk, R)
    loft([(0, 0, 8, 1.4, 1.3)], dk, R) if False else None
    prim('cyl', (0, 0, 11.5), (1.9, 1.5, 3.8), mat=dk, parent=R, v=12)
    prim('sphere', (.4, 0, 16.3), (1.35, 1.2, 1.5), mat=skn, parent=R, sub=3, smooth=True)
    prim('cyl', (.2, 0, 15.1), (.7, .7, .6), mat=skn, parent=R, v=8)
    prim('cyl', (.2, 0, 17.6), (1.45, 1.3, .3), mat=dk, parent=R, v=12)   # pelo
    d.arm_l = limb((0, 1.9, 13.5), (3.2, .9, 15.5), .55, .5, dk, R); d.arm_r = limb((0, -1.9, 13.5), (5.0, -.4, 15.6), .55, .5, dk, R)
    return d


def make_monkey(sc=1.0):
    R = empty(); R.scale = (sc, sc, sc); dk = M((50, 34, 24), .9)
    prim('sphere', (0, 0, 0), (1.2, .8, 1.6), mat=dk, parent=R, sub=3, smooth=True)
    prim('sphere', (0, 0, 2.0), (.9, .85, .9), mat=dk, parent=R, sub=3, smooth=True)
    prim('sphere', (.3, 0, 2.0), (.45, .45, .45), mat=M((190, 150, 120), .7), parent=R, sub=2, smooth=True)
    for s in (-1, 1): limb((0, s * .8, .8), (.4, s * 1.2, -1.4), .3, .25, dk, R)
    for i in range(8):
        a = i / 7; limb((-.7 - a * 1.4, 0, -.6 - math.sin(a * 2.4) * 1.1 + 0), (-.7 - (a + .15) * 1.4, 0, -.6 - math.sin((a + .15) * 2.4) * 1.1), .26, .2, dk, R)
    return R


def make_tree(x, y, h, r, col=(62, 44, 34), seed=0):
    prim('cyl', (x, y, h / 2 - 8), (r, r, h / 2), mat=TM(col, 3, .8, .5, .9), v=8)


def jungle(seed=1, dense=1.0, trunk_zone=((-60, 60), (14, 90)), sun_dir=(-.35, .25, -.9), warm=False):
    r = random.Random(seed)
    if warm: S.world((90, 150, 110), (255, 190, 120), 1.0)
    else: S.world((70, 150, 110), (210, 235, 170), 1.0)
    S.sun(sun_dir, (255, 232, 190) if not warm else (255, 190, 120), 5.0)
    bpy.ops.mesh.primitive_plane_add(size=600, location=(0, 0, -.05)); g = bpy.context.active_object; g.data.materials.append(TM((58, 82, 38), .6, 1.0, .5, .9))
    for i in range(int(60 * dense)):
        x = r.uniform(*trunk_zone[0]); y = r.uniform(*trunk_zone[1]) * r.choice([-1, 1]) if False else r.uniform(*trunk_zone[1])
        make_tree(x, y, r.uniform(80, 150), r.uniform(1.0, 2.2), seed=i)
    for i in range(int(90 * dense)):
        x = r.uniform(-60, 60); y = r.uniform(-20, 80)
        if abs(x) < 22 and y < 20: continue
        make_leaf(x, y, r.uniform(0, 1.0), r.uniform(2.5, 6.5), r.uniform(0, 6.28), r.uniform(-.3, .3), r.choice([(40, 120, 48), (60, 150, 52), (34, 96, 44)]))
    for i in range(int(120 * dense)):
        x = r.uniform(-60, 60); y = r.uniform(20, 120)
        prim('sphere', (x, y, r.uniform(30, 80)), (r.uniform(10, 24),) * 3, mat=M(r.choice([(36, 96, 40), (52, 128, 48)]), .8), sub=2, smooth=True)


def make_hand():
    R = empty()
    m = skin('hand', (224, 172, 140), (224, 172, 140), None, scale=34, bump=.5, rough=.55)
    loft([(0, 0, 0, 5.2, 1.4), (3, 0, 0, 6.2, 1.7), (7, 0, 0, 6.4, 1.5), (9.5, 0, 0, 5.8, 1.2)], m, R, ring=18)
    for y, L in ((-4.4, 8), (-1.5, 9.4), (1.5, 9.0), (4.3, 7.4)):
        loft([(9.0, y, 0, 1.35, 1.1), (9.0 + L * .5, y, 0, 1.25, 1.0), (9.0 + L, y, 0, .95, .8)], m, R, ring=10)
        prim('sphere', (9.0 + L, y, 0), (.95, .95, .8), mat=m, parent=R, sub=2, smooth=True)
    loft([(0, 0, 0, 1.5, 1.2), (3, 0, 0, 1.4, 1.1), (6.2, 0, 0, 1.0, .9)], m, R, loc=(2.0, 5.2, 0), rot=(0, 0, .85), ring=10)
    return R
