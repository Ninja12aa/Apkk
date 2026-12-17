import math, random, sys, os, json
import bpy
from mathutils import Vector
import scene3d as S
from scene3d import *
import skin as SKN
from mmodels import *

FPS = 24
FORCE = set()


def ease(t): t = max(0, min(1, t)); return t * t * (3 - 2 * t)
def lerp(a, b, t): return a + (b - a) * t


def water(size=500, z=0.0, col=(26, 96, 112), alpha=.6):
    bpy.ops.mesh.primitive_plane_add(size=size, location=(0, 0, z)); o = bpy.context.active_object
    m = bpy.data.materials.new('wat'); m.use_nodes = True; nt = m.node_tree; b = nt.nodes['Principled BSDF']
    b.inputs['Base Color'].default_value = (*lin(col), 1); b.inputs['Roughness'].default_value = .03; b.inputs['Alpha'].default_value = alpha
    tc = nt.nodes.new('ShaderNodeTexCoord'); mp = nt.nodes.new('ShaderNodeMapping'); nz = nt.nodes.new('ShaderNodeTexNoise')
    nz.inputs['Scale'].default_value = .35; nz.inputs['Detail'].default_value = 3
    bp = nt.nodes.new('ShaderNodeBump'); bp.inputs['Strength'].default_value = .3; bp.inputs['Distance'].default_value = 1.0
    nt.links.new(tc.outputs['Object'], mp.inputs[0]); nt.links.new(mp.outputs[0], nz.inputs['Vector']); nt.links.new(nz.outputs['Fac'], bp.inputs['Height']); nt.links.new(bp.outputs['Normal'], b.inputs['Normal'])
    o.data.materials.append(m)
    return o, mp


def pond(sunset=True, reeds=True, seed=1, bank=30):
    if sunset:
        wd = world((70, 40, 120), (255, 140, 80), 1.0); sun((-.9, -.25, -.28), (255, 170, 110), 6.0); sun((.5, -.4, -.4), (150, 120, 190), 1.2)
    else:
        wd = world((70, 150, 240), (200, 232, 255), 1.0); sun((-.4, -.3, -.8), (255, 244, 224), 5.0)
    wo, mp = water()
    bpy.ops.mesh.primitive_plane_add(size=600, location=(0, 0, -10)); bt = bpy.context.active_object; bt.data.materials.append(TM((66, 54, 38), .6, 1.2, .5))
    r = random.Random(seed)
    if reeds:
        for i in range(70):
            x = r.uniform(-60, 80); y = r.choice([-1, 1]) * r.uniform(bank, bank + 40)
            if r.random() < .35: x = r.uniform(-60, -10); y = r.uniform(18, 40)
            h = r.uniform(14, 30)
            for k in range(4): prim('cone', (x + r.uniform(-1.5, 1.5), y + r.uniform(-1.5, 1.5), h / 2 - 8), (.35, .35, h / 2), (r.uniform(-.2, .2), r.uniform(-.2, .2), 0), M((70, 110, 50) if k % 2 else (94, 128, 60), .7), v=4)
    return wd, mp, wo


def sun_disk(pos, rad=40, col=(255, 190, 110), em=9):
    return prim('sphere', pos, (rad,) * 3, mat=M(col, 1, em), sub=3, smooth=True)


# ---------------------------------------------------------------- scenes
def s_hook(T, MM):
    wd, mp, _ = pond(True)
    sun_disk((-330, 50, 38))
    mo = make_mosq(1.0); cam = camera(28)

    def upd(t):
        mp.inputs['Location'].default_value = (t * .5, t * .3, 0)
        k = ease(t / T)
        mo.R.location = (0, 0, 5.5 + .4 * math.sin(t * 2.2)); mo.R.rotation_euler = (0, .12 * math.sin(t * 1.7), .15 * math.sin(t * 1.3) + .1)
        mosq_fly(mo, t)
        aim(cam, (lerp(30, 12.5, k), lerp(-5, -3, k), 5.8), (0, 0, 5.6))
    return upd


def s_egg(T, MM):
    wd, mp, _ = pond(True, seed=2)
    sun_disk((-330, 80, 30))
    raft = make_egg_raft(12, 5, 1.0); raft.location = (0, 0, 0.1)
    mom = make_mosq(1.0); cam = camera(28)

    def upd(t):
        mp.inputs['Location'].default_value = (t * .4, t * .2, 0)
        raft.rotation_euler = (0, 0, .15 * math.sin(t * .5)); raft.location = (0, 0, .15 + .08 * math.sin(t * 1.3))
        tm = max(0, t - 3.6)
        mom.R.location = (-3 + tm * 9, 4 + tm * 3, 6 + tm * 4 + .3 * math.sin(t * 3)); mom.R.rotation_euler = (0, -.15, .2)
        mosq_fly(mom, t); hide(mom.R if False else mom.R, False)
        k = ease(t / T)
        aim(cam, (lerp(-6, 4, k), -16, lerp(3.2, 4.5, k)), (0, 0, 1.0))
    return upd


def s_larva(T, MM):
    wd, mp, _ = pond(False, seed=3)
    wsurf = None
    L = []
    for (x, y, s, ph) in [(0, 0, 2.2, 0), (-8, 6, 1.4, 1.5), (7, 5, 1.2, 3.0), (-5, -7, 1.3, 4.2), (9, -6, 1.5, 2.2)]:
        d = make_larva(s); d.R.location = (x, y, -1.2 * s - 0.3); d.R.rotation_euler = (0, 1.1, ph); L.append((d, ph, x, y, s))
    r = random.Random(4); alg = [prim('sphere', (r.uniform(-20, 20), r.uniform(-14, 14), r.uniform(-6, -.4)), (.22, .22, .22), mat=M((90, 170, 70), .5, .6), sub=1) for _ in range(60)]
    ap = [(a.location.x, a.location.y, a.location.z) for a in alg]
    cam = camera(28)

    def upd(t):
        mp.inputs['Location'].default_value = (t * .4, t * .25, 0)
        for d, ph, x, y, s in L:
            larva_pose(d, t, off=ph); d.R.location = (x + .4 * math.sin(t * .8 + ph), y + .4 * math.cos(t * .7 + ph), -1.0 * s + .25 * math.sin(t * 2.2 + ph) - .2)
            d.R.rotation_euler = (0, 1.15 + .1 * math.sin(t * 1.3 + ph), ph + .2 * math.sin(t * .6))
        for a, p in zip(alg, ap): a.location = (p[0] + math.sin(t * .6 + p[1]) * .6, p[1] + math.cos(t * .5 + p[0]) * .5, p[2] + .25 * math.sin(t + p[0]))
        k = ease(t / T)
        aim(cam, (lerp(-3, 3, k), lerp(-17, -13, k), lerp(14, 11, k)), (0, 0, -2.2))
    return upd


def s_pupa(T, MM):
    wd, mp, _ = pond(True, seed=5)
    sun_disk((-330, 60, 34))
    pu = make_pupa(1.6); mo = make_mosq(1.0); cam = camera(28)
    em = 2.3; fly = 3.7

    def upd(t):
        mp.inputs['Location'].default_value = (t * .5, t * .3, 0)
        for i, e in enumerate(pu.segs): e.rotation_euler = (0, .35 if i else .1, .25 * math.sin(t * 5 - i * .6) if t < em else 0)
        pu.R.location = (0, 0, -.6 + .12 * math.sin(t * 2)); pu.R.rotation_euler = (0, .25, .4)
        if t < em:
            hide(mo.R if False else mo.R, False); mo.R.scale = (.001,) * 3; mo.R.location = (0, 0, 3)
        else:
            a = ease((t - em) / .9); s = max(.001, a)
            if t < fly:
                mosq_rest(mo, wings=ease((t - em - .5) / 1.0))
                mo.R.scale = (s, s, s); mo.R.location = (-.2, 0, 1.8 + .3 * (1 - a)); mo.R.rotation_euler = (0, 0, .4)
            else:
                tf = t - fly; mosq_fly(mo, t); mo.R.scale = (1, 1, 1)
                mo.R.location = (-.2 + tf * 7, tf * 2.5, 1.8 + tf * 7 + .5 * math.sin(t * 6)); mo.R.rotation_euler = (0, -.3, .4)
        k = ease(t / T)
        aim(cam, (lerp(-3, 1, k), -11, lerp(2.6, 3.6, k)), (0, 0, lerp(1.0, 2.6, k)))
    return upd


def s_fly(T, MM):
    wd = world((70, 40, 120), (255, 140, 80), 1.0); sun((-.9, -.25, -.28), (255, 170, 110), 6.0); sun((.5, -.4, -.4), (150, 120, 190), 1.2)
    wo, mp = water(); sun_disk((480, 70, 40), 55)
    r = random.Random(6)
    for i in range(90):
        x = r.uniform(-20, 200); y = r.choice([-1, 1]) * r.uniform(6, 30); h = r.uniform(14, 34)
        for k in range(3): prim('cone', (x + r.uniform(-1.5, 1.5), y + r.uniform(-1.5, 1.5), h / 2 - 3), (.3, .3, h / 2), (r.uniform(-.15, .15), r.uniform(-.15, .15), 0), M((60, 98, 46), .7), v=4)
    mo = make_mosq(1.0); cam = camera(28); v = 11.0

    def upd(t):
        mp.inputs['Location'].default_value = (t * .5, t * .3, 0)
        x = t * v; z = 7 + math.sin(t * 1.5) * 1.5; y = math.sin(t * .8) * 3
        mo.R.location = (x, y, z); mo.R.rotation_euler = (0, -.1 + .05 * math.sin(t * 2), .1 * math.sin(t * 1.1)); mosq_fly(mo, t)
        aim(cam, (x + 11 - 4 * ease(t / T), -9 + 2 * math.sin(t * .5), z - .5 + 1.5 * ease(t / T)), (x + 1.5, y, z))
    return upd


def s_bite(T, MM):
    cut = MM['cut']
    wd = world((70, 40, 120), (255, 150, 90), 1.0); sun((-.7, -.4, -.45), (255, 190, 130), 6.0); sun((.5, .3, -.4), (150, 120, 190), 1.3)
    wo = bpy.ops.mesh.primitive_plane_add(size=900, location=(0, 0, -.4)); gp = bpy.context.active_object; gp.data.materials.append(TM((196, 132, 104), .5, 1, .4))
    sun_disk((-380, 80, 40), 50)
    fl = make_flower(1.0); fl.location = (0, 0, 0); fl.rotation_euler = (0, -.25, 0)
    male = make_mosq(1.0, female=False)
    arm = make_arm(); arm.location = (200, 0, 0)
    fem = make_mosq(1.0); cam = camera(30)
    co = [prim('sphere', (0, 0, 0), (.45, .45, .45), mat=M((120, 200, 255), .2, 3.0), sub=1) for _ in range(26)]
    rr = random.Random(8); cp = [(rr.uniform(-.5, .5), rr.uniform(-.5, .5), rr.uniform(0, 1)) for _ in co]

    def upd(t):
        if t < cut:
            for c in co: hide(c)
            male.R.location = (-.2, 0, 3.0 - .1); male.R.rotation_euler = (0, .15, .2); mosq_rest(male, prob=1.0 + .06 * math.sin(t * 3), abd_down=.35)
            male.R.location = (-.8 + .05 * math.sin(t * 2), 0.0, 3.3)
            hide(fem.R, True) if False else None
            fem.R.location = (200, 0, 80)
            k = ease(t / cut)
            aim(cam, (lerp(14, 8, k), lerp(-14, -10, k), lerp(5, 4.5, k)), (-.3, 0, 3.0))
        else:
            tt = t - cut
            for c in co: hide(c, False)
            ap = ease((tt - .4) / 1.5)
            if tt < 1.8:
                z = lerp(32, 1.75, ap); x = 200 - 6 * (1 - ap) + math.sin(tt * 4) * (1 - ap); y = 7 * (1 - ap)
                mosq_fly(fem, t); fem.R.location = (x, y, z); fem.R.rotation_euler = (0, .1, 0)
            else:
                mosq_rest(fem, prob=1.35 if tt > 2.6 else lerp(.15, 1.35, ease((tt - 1.8) / .8)), abd_down=-.22 if tt > 2.6 else .1)
                fem.R.location = (200, 0, 1.85); fem.R.rotation_euler = (0, 0, 0)
                f = ease((tt - 2.8) / (T - cut - 3.2)); d_ = fem.blood; d_.outputs[0].default_value = f
                fem.abd.scale = (1 + .35 * f, 1 + .5 * f, 1 + .5 * f)
            for i, (c, p) in enumerate(zip(co, cp)):
                q = ((tt * .35 + p[2]) % 1); c.location = (200 - 40 + q * 40 + p[0] * 4, -26 + q * 26 + p[1] * 4, 38 - q * 36); c.scale = (.45 * (1 - q * .6),) * 3
            k = ease(tt / (T - cut))
            aim(cam, (lerp(212, 207, k), lerp(-12, -8, k), lerp(5.0, 3.0, k)), (200, 0, 1.4))
    return upd


def s_swat(T, MM):
    ti = MM['impact']
    wd = world((70, 40, 120), (255, 150, 90), 1.0); sun((-.5, -.4, -.5), (255, 190, 130), 6.0); sun((.5, .3, -.4), (150, 120, 190), 1.3)
    sun_disk((-380, 80, 40), 50)
    bpy.ops.mesh.primitive_plane_add(size=900, location=(0, 0, -.4)); gp = bpy.context.active_object; gp.data.materials.append(TM((196, 132, 104), .5, 1, .4))
    arm = make_arm(); hand = make_hand(); mo = make_mosq(1.0); cam = camera(28)
    smear = prim('sphere', (0, 0, .05), (1.6, 1.1, .06), mat=M((110, 10, 16), .4), sub=2); hide(smear)

    def upd(t):
        after = t - ti
        hand.rotation_euler = (math.pi, 0, 0)  # palm down
        if after < 0:
            p = ease((t - .5) / (ti - .5)); hz = lerp(60, 3.2, p ** 2.2)
            hand.location = (-8 + 1.5 * (1 - p), -5.2, hz); hand.rotation_euler = (math.pi, -.15 * (1 - p), .0)
            hide(mo.R, False)
            mosq_fly(mo, t); mo.R.location = (math.sin(t * 3.1) * 3, math.cos(t * 2.3) * 2, 6 + math.sin(t * 4.5) * 1.2 + (0 if after < -.4 else -3 * (after + .4) / .4))
            mo.R.rotation_euler = (0, 0, .5 * math.sin(t * 2))
            hide(smear)
        else:
            hand.location = (-6.5, -5.2, 3.2 + max(0, after - .5) * 6); hand.rotation_euler = (math.pi, 0, 0)
            hide(mo.R); hide(smear, after < .6)
        sh = max(0, 1 - after / .8) * 1.2 if after > 0 else 0
        aim(cam, (-2 + 5 + math.sin(after * 80) * sh * .5, -26 + 4 * ease(t / T), 12 + math.cos(after * 67) * sh * .4), (-3, 0, 5))
    return upd


def s_end(T, MM):
    wd = world((46, 24, 96), (255, 120, 70), 1.0); sun((-.95, -.2, -.22), (255, 150, 90), 6.5); sun((.5, -.4, -.4), (130, 110, 190), 1.2)
    wo, mp = water(); sun_disk((420, 40, 34), 50, (255, 160, 80), 10)
    r = random.Random(9)
    for i in range(80):
        x = r.uniform(-30, 160); y = r.choice([-1, 1]) * r.uniform(12, 50); h = r.uniform(12, 30)
        for k in range(3): prim('cone', (x + r.uniform(-1.5, 1.5), y + r.uniform(-1.5, 1.5), h / 2 - 3), (.3, .3, h / 2), (r.uniform(-.15, .15), r.uniform(-.15, .15), 0), M((52, 70, 50), .7), v=4)
    mo = make_mosq(1.0); cam = camera(28); v = 6.0

    def upd(t):
        mp.inputs['Location'].default_value = (t * .5, t * .3, 0)
        x = t * v; z = 9 + t * .15 + math.sin(t * 1.4) * 1.0
        mo.R.location = (x, math.sin(t * .6) * 2, z); mo.R.rotation_euler = (0, -.05, 0); mosq_fly(mo, t)
        aim(cam, (x - 12, -7 + 2 * ease(t / T), z - 1.2), (x + 20, 0, z + 1.5))
    return upd


SCN = dict(hook=s_hook, egg=s_egg, larva=s_larva, pupa=s_pupa, fly=s_fly, bite=s_bite, swat=s_swat, end=s_end)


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
    if key == 'swat': MM['impact'] = sc_['sents'][1]['start'] + .6 * sc_['sents'][1]['dur']
    if key == 'bite': MM['cut'] = sc_['sents'][1]['start'] - .15
    extra = [int(a) for a in sys.argv[5:]]
    idxs = extra if extra else [i for i in range(nfr) if i % nw == w]
    run(key, idxs, f'{WD}/f3d/{key}', T, MM, scale)
