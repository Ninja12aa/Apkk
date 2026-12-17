import math, random, sys, os, json
import bpy
from mathutils import Vector
import scene3d as S
from scene3d import *
import skin as SKN
from fmodels import *

FPS = 24; FORCE = set()
def ease(t): t = max(0, min(1, t)); return t * t * (3 - 2 * t)
def lerp(a, b, t): return a + (b - a) * t

GOLD = (255, 196, 12)


def s_hook(T, MM):
    jungle(1, .6); leaf = make_leaf(0, 0, -.05, 6, .3, 0, (44, 128, 52))
    fr = make_frog(GOLD, sc=1.0); fr.R.location = (0, 0, .15); fr.R.rotation_euler = (0, 0, .5)
    cam = camera(60)
    def upd(t):
        frog_pose(fr, t); k = ease(t / T)
        aim(cam, (lerp(6, 3.4, k), lerp(-5, -3.2, k), lerp(1.2, .9, k)), (0, 0, .6))
    return upd


def s_where(T, MM):
    jungle(2, 1.0, ((-30, 30), (6, 140)), warm=True)
    cam = camera(26)
    def upd(t):
        k = t / T
        aim(cam, (math.sin(t * .6) * 2, lerp(-30, 40, ease(k)), lerp(4, 11, ease(k))), (0, lerp(0, 90, ease(k)), 11 + 6 * k))
    return upd


def s_frog(T, MM):
    jungle(3, .5)
    specs = [(GOLD, None, None, -4), ((255, 120, 20), (20, 16, 16), None, 0), ((20, 18, 20), (20, 18, 20), (255, 210, 30), 4)]
    F = []
    for i, (b, l, st, x) in enumerate(specs):
        make_leaf(x, 0, -.05, 3.2, .2 * i, 0, (44, 128, 52))
        f = make_frog(b, l, st, key=f'fr{i}'); f.R.location = (x, 0, .12); f.R.rotation_euler = (0, 0, -.5 + .1 * i); F.append(f)
    cam = camera(50); s1 = MM['gold_t']
    def upd(t):
        for f in F: frog_pose(f, t)
        k = ease(t / s1)
        if t < s1: aim(cam, (lerp(4, -4, k), -9, 2.4), (lerp(4, -4, k) + .3, 0, .8))
        else:
            kk = ease((t - s1) / (T - s1)); aim(cam, (lerp(-4, -3.0, kk), lerp(-8, -4.6, kk), lerp(2.4, 1.3, kk)), (-4, 0, .7))
    return upd


def s_venom(T, MM):
    jungle(4, .5); make_leaf(0, 0, -.05, 6, .3, 0, (44, 128, 52))
    fr = make_frog(GOLD, sc=1.0); fr.R.location = (0, 0, .15); fr.R.rotation_euler = (0, 0, 1.0)
    bar = prim('cube', (0, 8, 9.5), (8, .3, .3), mat=M((90, 60, 36), .7))
    darts = []
    for i in range(24):
        dd = make_dart(3.4); dd.rotation_euler = (0, -1.5708, 0); dd.location = (-7 + (i % 12) * 1.27, 8 + (i // 12) * -.0, 9.2 - (i // 12) * 1.9); darts.append(dd)
    glow = prim('sphere', (0, 0, .6), (1.6, 1.0, .9), mat=M((200, 255, 80), .2, 1.2), sub=2); hide(glow)
    cam = camera(50)
    def upd(t):
        frog_pose(fr, t, 1.6)
        for i, dd in enumerate(darts):
            a = ease((t - 2.8 - i * .09) / .3); dd.scale = (max(.001, a),) * 3
        k = ease(t / T)
        aim(cam, (lerp(4, 4.2, k), lerp(-6.5, -9, k), lerp(1.5, 3.4, k)), (0, lerp(1, 6, k), lerp(.8, 5.0, k)))
    return upd


def s_prep(T, MM):
    jungle(5, .5, warm=True); make_leaf(0, 0, -.05, 6, .3, 0, (44, 128, 52))
    fr = make_frog(GOLD, sc=1.0); fr.R.location = (0, 0, .15); fr.R.rotation_euler = (0, 0, 1.57)
    dart = make_dart(6.0); skinm = M((96, 62, 42), .6)
    hand = make_hand(); hand.scale = (.15, .15, .15)
    fire = []
    fm = M((255, 140, 40), .3, 6)
    for i in range(5):
        fire.append(prim('cone', (6 + i * .25 - .5, -1, 0.4), (.45, .45, 1.2), mat=fm, v=6))
    logs = [prim('cyl', (5.4 + i * .5, -1, .15), (.18, .18, 1.2), (0, 1.5708, i), M((60, 40, 30), .8)) for i in range(3)]
    lt = bpy.data.lights.new('fl', 'POINT'); lt.energy = 600; lt.color = (1, .55, .2); lo = bpy.data.objects.new('fl', lt); bpy.context.collection.objects.link(lo); lo.location = (6, -1.5, 1.6)
    cam = camera(40); s1 = MM['fire_t']
    def upd(t):
        frog_pose(fr, t)
        for i, f in enumerate(fire): f.scale = (.45, .45, 1.0 + .4 * math.sin(t * 13 + i * 2)); f.location.z = .4
        lt.energy = 600 + 160 * math.sin(t * 17)
        if t < s1:
            sw = math.sin(t * 5) * .6
            dart.location = (-3.2, sw, 1.28); dart.rotation_euler = (0, 0, 0)
            hand.location = (-3.7, sw, 1.5); hand.rotation_euler = (0, 0, 0)
        else:
            k = ease((t - s1) / 1.0); dart.location = (lerp(-3.2, 4.2, k), lerp(0, -1.0, k), lerp(1.28, 1.0, k)); dart.rotation_euler = (0, 0, 0)
            hand.location = (dart.location.x - .5, dart.location.y, dart.location.z + .22); hand.rotation_euler = (0, 0, 0)
        k = ease(t / T)
        aim(cam, (lerp(-1, 1, k), -8, lerp(3.0, 2.4, k)), (lerp(0, .6, k), -.5, .9))
    return upd


def s_hunt(T, MM):
    shot = MM['shot']
    S.world((255, 150, 80), (255, 210, 130), 1.0); S.sun((-.6, .2, -.35), (255, 190, 120), 6.0)
    bpy.ops.mesh.primitive_plane_add(size=600, location=(0, 0, -.05)); g = bpy.context.active_object; g.data.materials.append(TM((50, 66, 34), .6, 1.0, .5, .9))
    r = random.Random(7)
    for i in range(12):
        make_tree(r.uniform(-60, 150), r.uniform(40, 90), r.uniform(80, 140), r.uniform(1.4, 2.6), seed=i)
    for i in range(10): prim('sphere', (r.uniform(-60, 150), r.uniform(60, 110), r.uniform(40, 80)), (r.uniform(10, 20),) * 3, mat=M((40, 80, 40), .8), sub=2, smooth=True)
    br = prim('cyl', (60, 0, 25.0), (.9, .9, 14), (0, 1.5708, 0), M((70, 48, 34), .8), v=8)
    h = make_hunter(); h.R.location = (-8, 0, 0)
    gun = make_blowgun(18); gun.location = (-8 + 4.2, 0, 16.8); gun.rotation_euler = (0, -.2, 0)
    mk = make_monkey(2.2); mk.location = (62, 0, 28.0)
    dart = make_dart(2.2); dart.location = (-8 + 3.3, 0, 16.9)
    dist = 70.0; fl = .55
    cam = camera(40)
    def upd(t):
        tip = (-8 + 4.2 + 18 * math.cos(.2), 0, 16.8 + 18 * math.sin(.2))
        if t < shot:
            k = ease(t / shot); aim(cam, (lerp(-1, 3, k), lerp(-52, -46, k), 16.0), (lerp(-1, 3, k), 0, 15.5))
            dart.scale = (.001,) * 3
        elif t < shot + fl:
            a = (t - shot) / fl
            x = lerp(tip[0], 61, a); z = lerp(tip[2], 28.0, a) + math.sin(a * math.pi) * 2
            dart.scale = (1.5, 1.5, 1.5); dart.location = (x, 0, z); dart.rotation_euler = (0, -.2 + .15 * a, 0)
            aim(cam, (x - 3, lerp(-30, -12, a), z), (x + 4, 0, z))
        else:
            a = ease((t - shot - fl) / (T - shot - fl)); dart.scale = (1.5,) * 3; dart.location = (60, 0, 28)
            mk.rotation_euler = (0, .55 * a, 0); mk.location = (62, 0, 28.0 - 3.0 * a)
            aim(cam, (lerp(56, 60, a), lerp(-16, -9, a), lerp(29, 27, a)), (62, 0, 27.5 - 2 * a))
    return upd


def s_secret(T, MM):
    jungle(8, .5); make_leaf(0, 0, -.05, 6, .3, 0, (44, 128, 52))
    fr = make_frog(GOLD, sc=1.0); fr.R.location = (0, 0, .15); fr.R.rotation_euler = (0, 0, 1.2)
    ants = []; am = M((20, 14, 12), .4)
    r = random.Random(3)
    for i in range(14):
        a = prim('sphere', (0, 0, 0), (.14, .09, .08), mat=am, sub=1); ants.append((a, r.uniform(0, 6), r.uniform(1.2, 2.8), r.uniform(.4, 1)))
    tongue = prim('cyl', (0, 0, .5), (.06, .06, .5), mat=M((230, 90, 110), .4)); hide(tongue)
    aura = [prim('torus', (0, 0, .75), (1.6, 1.6, 1.6), mat=M((220, 255, 80), .2, 2.5)) for _ in range(3)]
    cam = camera(50)
    def upd(t):
        frog_pose(fr, t, 1.2)
        for a, ph, sp, ra in ants:
            u = (t * .22 * sp + ph) % 1.0; a.location = (lerp(-4, 2.4, u), math.sin(u * 9 + ph) * .5 * ra + 2.0 * (1 - u) - 1.0, .1); a.rotation_euler = (0, 0, .3)
        # tongue flick on a cycle
        c = (t % 2.2) / 2.2
        hide(tongue, not (c > .8 and c < .92))
        if c > .8 and c < .92:
            L = math.sin((c - .8) / .12 * math.pi) * 2.2; tongue.scale = (.08, .08, L / 2 + .01)
            tongue.location = (.9 + L / 2 * .9, 0, .5); tongue.rotation_euler = (0, 1.57 - .1, 0)
        hide(aura[0], False)
        for i, a in enumerate(aura):
            u = ((t * .5 + i / 3) % 1.0); a.scale = (.8 + u * 2.4,) * 3; a.location = (0, 0, .75 + u * .3)
        k = ease(t / T)
        aim(cam, (lerp(5, 3, k), lerp(-6, -4.5, k), lerp(2.2, 1.3, k)), (0, .5, .5))
    return upd


def s_end(T, MM):
    jungle(9, 1.0, warm=True, sun_dir=(-.8, .2, -.3)); make_leaf(0, 0, -.05, 6, .3, 0, (44, 128, 52))
    fr = make_frog(GOLD, sc=1.0); fr.R.location = (0, 0, .15); fr.R.rotation_euler = (0, 0, 1.0)
    cam = camera(55)
    def upd(t):
        frog_pose(fr, t); k = ease(t / T)
        aim(cam, (lerp(3.4, 18, k), lerp(-3, -22, k), lerp(1.0, 7, k)), (0, 0, lerp(.6, 3, k)))
    return upd


SCN = dict(hook=s_hook, where=s_where, frog=s_frog, venom=s_venom, prep=s_prep, hunt=s_hunt, secret=s_secret, end=s_end)


def run(key, idxs, outdir, T, MM, scale):
    S.clear(); SKN.SK.clear(); S.setup_render(scale)
    upd = SCN[key](T, MM)
    os.makedirs(outdir, exist_ok=True)
    for i in idxs:
        if os.path.exists(f'{outdir}/{i:05d}.png') and i not in FORCE: continue
        upd(i / FPS)
        S.sc.render.filepath = f'{outdir}/{i:05d}.png'
        bpy.ops.render.render(write_still=True)


if __name__ == '__main__':
    WD = os.path.dirname(os.path.abspath(__file__))
    key, w, nw, scale = sys.argv[1], int(sys.argv[2]), int(sys.argv[3]), int(sys.argv[4])
    tl = json.load(open(f'{WD}/timeline.json'))
    sc_ = [s for s in tl['scenes'] if s['key'] == key][0]
    T = sc_['dur']; nfr = int(math.ceil(T * FPS)) + 1
    MM = {}
    se = sc_['sents']
    if key == 'hunt': MM['shot'] = se[1]['start'] + 1.0
    if key == 'frog': MM['gold_t'] = se[1]['start'] - .1
    if key == 'prep': MM['fire_t'] = se[1]['start'] - .1
    extra = [int(a) for a in sys.argv[5:]]
    idxs = extra if extra else [i for i in range(nfr) if i % nw == w]
    FORCE.update(extra)
    run(key, idxs, f'{WD}/f3d/{key}', T, MM, scale)
