import math, random, sys, os, json
import bpy
from mathutils import Vector
import scene3d as S
from scene3d import *
from dinos2 import make_biped, make_quad, make_ptero, make_chicken, pose_biped, pose_quad, pose_chicken
from scene3d import pose_ptero


def ease(t): t = max(0, min(1, t)); return t * t * (3 - 2 * t)
def lerp(a, b, t): return a + (b - a) * t


# ---------------------------------------------------------------- 1 hook
def s_hook(T, M_):
    wd = world((34, 18, 92), (255, 130, 80), 1.0)
    sun((0.25, -1, -0.2), (255, 170, 110), 5.0); sun((-0.3, 1, -0.45), (210, 160, 220), 2.4)
    stars3d(60, 3)
    ground((46, 22, 60), (56, 28, 72)); mountains(10, (-120, 160), (90, 160), (80, 38, 96), 1, 10, 30)
    disk = prim('sphere', (0, 180, 40), (26, 26, 26), mat=M((255, 205, 130), 1, 9), sub=3, smooth=True)
    r = random.Random(4)
    for i in range(16): palm_tree(r.uniform(-30, 60), r.uniform(9, 22), r.uniform(7, 12), (34, 16, 52), (30, 14, 44), r.uniform(-.2, .2), i)
    scatter('rock', 30, (-30, 70), (-4, 18), 5, (60, 30, 76), (.5, 1.5), avoid=2.5)
    d = make_biped('trex', 1.0); cam = camera(26); v = 2.4

    def upd(t):
        x = -4 + t * v; d.R.location = (x, 0, 0); pose_biped(d, t, v, roar=0.0)
        disk.location = (x - 30 + 14 * math.sin(t * .2), 180, 44)
        aim(cam, (x + 3.2, -10 + t * .25, 1.2 + .25 * math.sin(t * .8)), (x + 1.4, 0, 2.7))
    return upd


# ---------------------------------------------------------------- 2 triasico
def s_trias(T, M_):
    wd = world((255, 190, 120), (255, 236, 190), 1.0)
    sun((-0.4, -0.6, -0.8), (255, 232, 190), 5.5)
    ground((232, 184, 112), (222, 172, 100))
    scatter('dune', 14, (-60, 160), (12, 60), 2, (226, 170, 100), (3, 7))
    mountains(8, (-60, 160), (70, 130), (200, 118, 72), 3, 12, 30)
    scatter('cactus', 24, (-30, 120), (-9, 16), 4, (76, 130, 64), (1.0, 2.2), avoid=3)
    scatter('rock', 30, (-30, 120), (-12, 16), 6, (176, 120, 80), (.4, 1.2), avoid=3)
    sunD = prim('sphere', (60, 150, 60), (12, 12, 12), mat=M((255, 244, 200), 1, 8), sub=3, smooth=True)
    ds = [make_biped('raptor', .8) for _ in range(3)]
    cam = camera(26); v = 7.0
    offs = [(0, 0, 0), (-4.2, 1.8, .37), (-8.0, -1.4, .7)]

    def upd(t):
        base = 0 + t * v
        for d, (ox, oy, ph) in zip(ds, offs):
            d.R.location = (base + ox, oy, 0); pose_biped(d, t, v, off=ph, sway=2)
        sunD.location = (base + 90, 150, 48)
        aim(cam, (base + 2.0 + 5.0 * math.sin(t * .3), -9.0 - 1.0 * math.sin(t * .5), 1.8 + .3 * math.sin(t * .9)), (base - 3.0, 0, 1.3))
    return upd


# ---------------------------------------------------------------- 3 jurasico
def s_juras(T, M_):
    wd = world((70, 160, 250), (200, 238, 255), 1.0)
    sun((-0.5, -0.4, -0.75), (255, 244, 220), 5.0)
    ground((86, 156, 74), (78, 146, 66))
    mountains(12, (-80, 160), (80, 140), (100, 160, 130), 1, 14, 36, snow=None)
    r = random.Random(9)
    for i in range(34): palm_tree(r.uniform(-40, 110), r.choice([-1, 1]) * r.uniform(7, 24), r.uniform(8, 15), (36, 118, 62), (110, 80, 52), r.uniform(-.25, .25), i)
    scatter('fern', 40, (-30, 100), (-10, 14), 3, (50, 140, 70), (1.2, 2.2), avoid=3)
    scatter('rock', 14, (-30, 100), (-12, 16), 6, (130, 150, 120), (.5, 1.3), avoid=3.5)
    clouds(8, (-40, 120), (60, 110), (30, 55), 2)
    d = make_quad('brachio', 1.0); cam = camera(24); v = 1.7

    def upd(t):
        x = -2 + t * v; d.R.location = (x, 0, 0); pose_quad(d, t, v)
        k = ease(t / 6.0)
        aim(cam, (lerp(x + 4.5, x - 1.5, k), lerp(-6.5, -21, k), lerp(0.7, 4.5, k)), (lerp(x + 1.5, x, k), 0, lerp(7.0, 4.8, k)))
    return upd


# ---------------------------------------------------------------- 4 cretacico
def s_creta(T, M_):
    wd = world((74, 18, 56), (255, 126, 66), 1.0)
    sun((0.5, -0.7, -0.35), (255, 150, 90), 5.0)
    ground((122, 70, 54), (112, 62, 48))
    mountains(8, (-90, 110), (80, 120), (88, 40, 54), 2, 10, 24)
    prim('cone', (0, 70, 20), (38, 30, 21), mat=M((70, 30, 40)), v=14)
    prim('cone', (0, 70, 38), (7, 6, 3.4), (0, 0, 0), M((255, 140, 40), 1, 7), v=14)
    prim('cone', (6, 56, 12), (2.4, 2.4, 12), (-0.55, 0.12, 0), M((255, 110, 40), 1, 5), v=5)
    smoke = [prim('sphere', (0, 70, 42), (3, 3, 3), mat=M((60, 48, 56), 1), sub=2) for _ in range(9)]
    scatter('rock', 40, (-30, 40), (-8, 30), 7, (88, 48, 44), (.5, 1.6), avoid=3.5)
    scatter('tuft', 40, (-30, 40), (-8, 30), 8, (90, 60, 40), (.8, 1.6), avoid=3)
    emb = [prim('sphere', (0, 0, 0), (.12, .12, .12), mat=M((255, 180, 70), 1, 15), sub=1) for _ in range(30)]
    rx = random.Random(3); eparams = [(rx.uniform(-12, 14), rx.uniform(-6, 10), rx.uniform(.4, 1.4), rx.random() * 6) for _ in emb]
    rex = make_biped('trex', 1.05); tri = make_quad('trike', 1.0)
    cam = camera(26)

    def upd(t):
        rex.R.location = (1.5, 0, 0); roar = 1.0 if (t % 2.6) < 1.1 else 0.0
        pose_biped(rex, t, 0, roar=roar * (0.5 + 0.5 * math.sin((t % 2.6) * 6)) if roar else 0)
        rex.R.location.z += 0.05 * math.sin(t * 40) * roar
        tx = -10 + min(t, 9) * .6; tri.R.location = (tx, 3.0, 0); pose_quad(tri, t, .6, .3)
        for i, e in enumerate(emb):
            ex, ey, sp, ph = eparams[i]; z = ((t * sp + ph) % 6)
            e.location = (ex + math.sin(t + ph) * .8, ey, 1 + z * 1.6); e.scale = [max(.01, .13 * (1 - z / 6))] * 3
        for i, s_ in enumerate(smoke):
            q = ((t * .12 + i / 9) % 1); s_.location = (math.sin(i * 2) * 5 + q * 8, 70, 42 + q * 36); sc_ = 2 + q * 5; s_.scale = (sc_, sc_, sc_)
        th = lerp(0.1, 0.85, ease(t / T))
        aim(cam, (-1.0 + 20 * math.sin(th), -20 * math.cos(th), 2.8), (-1.0, 0, 2.2))
    return upd


# ---------------------------------------------------------------- 5 ptero
def s_ptero(T, M_):
    wd = world((54, 140, 255), (214, 238, 255), 1.0)
    sun((-0.3, -0.5, -0.8), (255, 246, 225), 5.0)
    ground((80, 150, 90), (72, 140, 82)); mountains(16, (-100, 300), (60, 160), (92, 150, 120), 5, 18, 50)
    cl = clouds(12, (-40, 220), (20, 120), (-2, 30), 8)
    p1 = make_ptero(1.5); p2 = make_ptero(.8); p3 = make_ptero(.6)
    cam = camera(26); v = 7.5

    def upd(t):
        x = t * v; z = 11 + math.sin(t * 1.5) * 1.2
        p1.R.location = (x, 0, z); p1.R.rotation_euler = (math.sin(t * 1.2) * .12, -.05 + math.cos(t * 1.5) * .08, 0)
        pose_ptero(p1, t, 1.5)
        p2.R.location = (x - 9, 6, z + 4 + math.cos(t * 2) * 1.0); pose_ptero(p2, t, 1.8, 1.0)
        p3.R.location = (x - 16, -4, z - 3 + math.cos(t * 1.7)); pose_ptero(p3, t, 2.0, 2.0)
        aim(cam, (x - 7 + 3 * ease(t / T), -6.5 + 2 * math.sin(t * .4), z + 3.0 - 1.0 * ease(t / T)), (x + 1.5, 0, z))
    return upd


# ---------------------------------------------------------------- 6 asteroide
def s_aster(T, M_):
    ti = M_['impact']
    wd = world((8, 8, 30), (110, 50, 90), 1.2)
    s_ = sun((-0.3, -0.5, -0.5), (150, 170, 255), 3.2); sun((0.2, 1, -0.4), (150, 120, 200), 1.8)
    stars3d(120, 9)
    ground((36, 18, 28), (30, 14, 24)); mountains(10, (-120, 140), (110, 170), (46, 22, 34), 4, 12, 36)
    scatter('rock', 30, (-30, 50), (-6, 30), 5, (50, 30, 40), (.6, 1.6), avoid=4)
    rex = make_biped('trex', 1.0); bra = make_quad('brachio', .9)
    rex.R.location = (-6.5, 0, 0); rex.R.rotation_euler = (0, 0, 0); bra.R.location = (8, 8, 0)
    ast = prim('sphere', (0, 0, 0), (1, 1, 1), mat=M((110, 70, 50), .9), sub=3)
    for vtx in ast.data.vertices:
        f = 1 + random.Random(vtx.index).uniform(-.18, .18); vtx.co *= f
    glow = prim('sphere', (0, 0, 0), (1.5, 1.5, 1.5), mat=M((255, 170, 70), 1, 6), sub=3)
    trail = prim('cone', (0, 0, 0), (1, 1, 1), mat=M((255, 150, 50), 1, 5), v=12)
    trail2 = prim('cone', (0, 0, 0), (1, 1, 1), mat=M((255, 230, 140), 1, 8), v=12)
    pl = bpy.data.lights.new('pl', 'POINT'); pl.energy = 30000; pl.color = (1, .6, .3); plo = bpy.data.objects.new('pl', pl); bpy.context.collection.objects.link(plo)
    IMP = Vector((14, 70, 0)); START = Vector((120, 230, 150))
    fire = prim('sphere', (0, 0, 0), (1, 1, 1), mat=M((255, 130, 40), 1, 2.2), sub=3)
    core = prim('sphere', (0, 0, 0), (1, 1, 1), mat=M((255, 220, 140), 1, 3.5), sub=3)
    ring = prim('torus', (0, 0, .3), (1, 1, 1), mat=M((255, 200, 140), 1, 3))
    smk = [prim('sphere', (0, 0, 0), (1, 1, 1), mat=M((52, 42, 44), 1), sub=2) for _ in range(8)]
    rr = random.Random(11); sparks = [(rr.uniform(-1, 1), rr.uniform(-1, 1), rr.uniform(.6, 1.4), rr.uniform(10, 26)) for _ in range(40)]
    sp = [prim('sphere', (0, 0, 0), (.4, .4, .4), mat=M((255, 190, 80), 1, 12), sub=1) for _ in sparks]
    cam = camera(24)

    def upd(t):
        after = t - ti
        rex.R.location = (-6.5, 0, 0); pose_biped(rex, t, 0, roar=1.0 if (after < 0 and t % 3 < 1.2) else 0)
        pose_quad(bra, t, 0)
        if after < 0:
            p = max(0, t / ti) ** 1.5; pos = START.lerp(IMP, p); sz = 3.0 + 6.0 * p
            ast.location = pos; ast.scale = (sz, sz, sz); glow.location = pos; glow.scale = (sz * 1.5,) * 3
            away = (START - IMP).normalized(); q = away.to_track_quat('Z', 'Y')
            for tr, ln, wd_ in ((trail, 30 + 40 * p, sz * 1.25), (trail2, 20 + 25 * p, sz * .8)):
                tr.rotation_euler = q.to_euler(); tr.scale = (wd_, wd_, ln / 2); tr.location = pos + away * (ln / 2); hide(tr, False)
            plo.location = pos; pl.energy = 20000 + 120000 * p
            for o in (fire, core, ring, *smk, *sp): hide(o)
            hide(ast, False); hide(glow, False)
            sky_set(wd, (8, 8, 30), (110, 50, 90), 1.2)
        else:
            for o in (ast, glow, trail, trail2): hide(o)
            k = max(0, min(1, after / 3.0))
            sky_set(wd, tuple(int(lerp(a, b, k)) for a, b in zip((8, 8, 30), (50, 20, 22))), tuple(int(lerp(a, b, k)) for a, b in zip((110, 50, 90), (230, 90, 40))), lerp(1.2, 1.3, k) + 1.5 * max(0, 1 - after / .25))
            r_ = 2 + 22 * ease(after / 2.4); fire.location = IMP + Vector((0, 0, r_ * .6)); fire.scale = (r_, r_, r_ * .9); hide(fire, False)
            r2 = r_ * .55 * max(0, 1 - after / 3.2); core.location = IMP + Vector((0, 0, r_ * .6)); core.scale = (r2 + .01,) * 3; hide(core, False)
            rg = 3 + 62 * ease(after / 2.2); ring.location = IMP + Vector((0, 0, .4)); ring.scale = (rg, rg, rg * .6); hide(ring, False)
            plo.location = IMP + Vector((0, -6, 8)); pl.energy = 30000 * max(0, 1 - after / 2.5) + 5000
            for i, o in enumerate(smk):
                q = min(1, after / 4.5); o.location = IMP + Vector((math.sin(i * 2.1) * 8 * q, math.cos(i * 1.7) * 6 * q, 8 + q * (14 + i * 3))); s2 = 3 + 8 * q + i * .6
                o.scale = (s2, s2, s2); hide(o, False)
            for (ux, uy, up, sp_), o in zip(sparks, sp):
                x = IMP.x + ux * sp_ * after; y = IMP.y + uy * sp_ * after * .6; z = max(0, up * sp_ * after - 6 * after * after)
                o.location = (x, y, z); o.scale = (.4 * max(.02, 1 - after / 2.6),) * 3; hide(o, False)
        shake = max(0, 1 - after / .9) * .9 if after > 0 else 0
        sx = math.sin(after * 90) * shake * .4; sz2 = math.cos(after * 77) * shake * .3
        aim(cam, (-1 + sx, -17 + 2.5 * ease(t / T), 1.8 + sz2), (6, 70, 6.5 + (3 if after > 0 else 0)))
    return upd


# ---------------------------------------------------------------- 7 aves
def s_birds(T, M_):
    wd = world((255, 150, 180), (255, 226, 170), 1.0)
    sun((-0.3, -0.5, -0.45), (255, 220, 170), 5.0)
    ground((110, 180, 80), (100, 170, 72))
    mountains(10, (-100, 120), (80, 140), (150, 200, 130), 6, 12, 28)
    prim('sphere', (-8, 140, 24), (22, 22, 22), mat=M((255, 244, 200), 1, 8), sub=3, smooth=True)
    scatter('tuft', 50, (-25, 30), (-8, 20), 9, (70, 140, 60), (.7, 1.4), avoid=3)
    r = random.Random(7)
    for i in range(10): palm_tree(r.uniform(-30, 30), r.uniform(10, 25), r.uniform(7, 12), (50, 140, 70), (110, 80, 52), r.uniform(-.2, .2), i)
    clouds(4, (-60, 80), (60, 120), (25, 45), 3, (255, 236, 236))
    rex = make_biped('trex', 1.0); ch = make_chicken(2.2); cam = camera(26)
    pf = [prim('sphere', (0, 0, 0), (.3, .3, .3), mat=M((255, 240, 120), 1, 10), sub=1) for _ in range(24)]
    rp = random.Random(5); pdir = [(rp.uniform(-1, 1), rp.uniform(-1, 1), rp.uniform(.4, 1.3)) for _ in pf]

    def upd(t):
        m = ease((t - 1.5) / 1.5)
        rex.R.location = (0, 0, 0); pose_biped(rex, t, 1.6 if m < .01 else 0)
        s1 = max(.001, 1 - m); rex.R.scale = (s1, s1, s1) if m < 1 else (.001,) * 3
        c = ease((t - 2.4) / .8); over = 1 + .25 * math.sin(min(1, (t - 2.4) / .8) * math.pi)
        s2 = max(.001, c * over); ch.R.scale = (s2 * 2.2, s2 * 2.2, s2 * 2.2); ch.R.location = (2.2, 0, 0); pose_chicken(ch, t, 0)
        q = t - 2.2
        for o, (dx, dy, dz) in zip(pf, pdir):
            if 0 < q < 1.6:
                o.location = (1.2 + dx * 6 * q, dy * 6 * q, 2.5 + dz * 5 * q - 3 * q * q); o.scale = (.3 * (1 - q / 1.6),) * 3; hide(o, False)
            else: hide(o)
        th = lerp(0.15, 0.9, ease(t / T))
        aim(cam, (1.5 + 12 * math.sin(th), -12 * math.cos(th), 2.2), (1.4, 0, 2.2))
    return upd


# ---------------------------------------------------------------- 8 cta
def s_cta(T, M_):
    wd = world((70, 22, 130), (255, 130, 110), 1.0)
    sun((.3, -1, -.3), (255, 170, 130), 5.0)
    stars3d(60, 4)
    ground((60, 26, 84), (70, 32, 96)); mountains(10, (-100, 120), (80, 140), (96, 44, 120), 8, 12, 30)
    prim('sphere', (0, 150, 36), (16, 16, 16), mat=M((255, 200, 140), 1, 6), sub=3, smooth=True)
    scatter('rock', 20, (-40, 60), (6, 20), 5, (80, 40, 100), (.6, 1.4))
    lst = [make_biped('raptor', .8),
           make_quad('trike', 1.0), make_biped('trex', .9), make_quad('brachio', .6),
           make_biped('raptor', .8), make_quad('trike', 1.0)]
    cam = camera(28); v = 5.2

    def upd(t):
        for i, d in enumerate(lst):
            x = -8 + t * v - i * 12
            d.R.location = (x, (i % 2) * 2.0 - .8, 0)
            if hasattr(d, 'legs') and len(d.legs) == 2: pose_biped(d, t, v, off=i * .2, sway=1.5)
            else: pose_quad(d, t, v, off=i * .2)
        aim(cam, (4 + 1.5 * math.sin(t * .4), -16, 2.4 + .4 * math.sin(t * .5)), (3, 0, 2.6))
    return upd


SCN = dict(hook=s_hook, trias=s_trias, juras=s_juras, creta=s_creta, ptero=s_ptero, aster=s_aster, birds=s_birds, cta=s_cta)


def run(key, idxs, outdir, T, M_, scale):
    S.clear(); S.setup_render(scale)
    upd = SCN[key](T, M_)
    os.makedirs(outdir, exist_ok=True)
    for i in idxs:
        upd(i / FPS)
        S.sc.render.filepath = f'{outdir}/{i:05d}.png'
        bpy.ops.render.render(write_still=True)


if __name__ == '__main__':
    # usage: key worker nworkers scale [frames...]
    key, w, nw, scale = sys.argv[1], int(sys.argv[2]), int(sys.argv[3]), int(sys.argv[4])
    tl = json.load(open(f'{WD}/timeline.json'))
    sc_ = [s for s in tl['scenes'] if s['key'] == key][0]
    T = sc_['dur']; nfr = int(math.ceil(T * FPS)) + 1
    M_ = {}
    if key == 'aster': M_['impact'] = sc_['sents'][1]['start'] - 0.35
    extra = [int(a) for a in sys.argv[5:]]
    idxs = extra if extra else [i for i in range(nfr) if i % nw == w]
    run(key, idxs, f'{WD}/f3d/{key}', T, M_, scale)
