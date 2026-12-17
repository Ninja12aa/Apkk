import math, random, sys, os, json
import bpy
from mathutils import Vector
import scene3d as S
from scene3d import *
import skin as SKN
from wmodels import *
from wmodels import MWorm as Worm

FPS = 24; FORCE = set()
SIN = math.sin


def vcurve(A=.5, k=.55, w=2.2, x0=0.0, t=0.0, ph=0.0):
    return lambda u: Vector((x0 + A * SIN(k * u - w * t + ph), 0, u))


def s_hook(T, MM):
    soil_scene(1); cr = crumbs(40, ((-3, 3), (-4, 1), (-4, 24)), 2)
    W = Worm(160, 16, .6, 26); rig = Rig(); cam = camera(50)
    def upd(t):
        uh = lerp(1.0, 20.0, ease(t / (T * .95)))
        W.set(curve_pts(vcurve(.5, .5, 2.4, 0, t), uh, 16, 160))
        for c, ph, sp in cr: c.location.x += 0; c.rotation_euler = (t * sp, ph, 0)
        k = ease(t / T); zc = uh - 1.8
        rig.at((0, 0, zc), (-4, -6, 4), (5, 3, 2))
        cam.location = (lerp(1.6, -.6, k), -9.5, zc); aim(cam, (lerp(1.6, -.6, k), -9.5, zc), (0, 0, zc + .6 + 1.0 * k)); focus(cam, (0, 0, zc + .6), 2.2)
    return upd


def s_egg(T, MM):
    soil_scene(2); cr = crumbs(30, ((-3, 3), (-4, 1), (-3, 3)), 3)
    amber = bpy.data.materials.new('amb'); amber.use_nodes = True; b = amber.node_tree.nodes['Principled BSDF']
    b.inputs['Base Color'].default_value = (*lin((220, 150, 60)), 1); b.inputs['Roughness'].default_value = .15
    b.inputs['Emission Color'].default_value = (*lin((255, 150, 40)), 1); b.inputs['Emission Strength'].default_value = .5
    try: b.inputs['Subsurface Weight'].default_value = .5; b.inputs['Subsurface Scale'].default_value = .2
    except Exception: pass
    coc = prim('sphere', (0, 0, 0), (.55, .55, .9), (0, 0, 0), amber, sub=4, smooth=True)
    tipc = prim('cone', (0, 0, .95), (.12, .12, .25), mat=amber, v=12)
    W = Worm(90, 12, .09, 22, key='baby'); rig = Rig(ek=250, er=200); cam = camera(70)
    def upd(t):
        a = ease((t - 1.6) / 2.6); uh = lerp(.5, 4.2, a)
        W.set(curve_pts(vcurve(.12 + .1 * a, 1.6, 3.0, 0, t), uh, 4.6, 90))
        coc.scale = (.55 + .015 * SIN(t * 9) * (1 - a), .55, .9)
        for c, ph, sp in cr: c.rotation_euler = (t * sp * .3, ph, 0)
        k = ease(t / T); zc = lerp(.4, 1.8, k)
        rig.at((0, 0, zc), (-2, -4, 2.5), (3, 2, 1.5))
        cam.location = (.4 - .6 * k, -5.2, zc); aim(cam, cam.location, (0, 0, zc + .3)); focus(cam, (0, 0, zc), 2.4)
    return upd


def s_body(T, MM):
    soil_scene(3)
    W = Worm(150, 16, .55, 26); rig = Rig(); cam = camera(45)
    beam = prim('cone', (0, -.5, 0), (1, 1, 1), mat=glow((255, 244, 200), .08, 1.2), v=24); hide(beam)
    sp = bpy.data.lights.new('sp', 'SPOT'); sp.energy = 6000; sp.spot_size = .5; sp.spot_blend = .3; sp.color = (1, .96, .8)
    spo = bpy.data.objects.new('sp', sp); bpy.context.collection.objects.link(spo)
    drops = [prim('sphere', (0, -.8, 0), (.05, .05, .08), mat=M((190, 230, 255), .05, .3), sub=1) for _ in range(40)]
    rd = random.Random(5)
    dp = [(rd.uniform(-1, 1), rd.uniform(2, 14)) for _ in drops]
    def upd(t):
        ts = 2.4
        sh = ease((t - ts) / .5)
        uh = 9.0 + 2.0 * ease(t / ts) - 6.0 * sh * ease((t - ts - .3) / 1.6) if True else 9
        L = lerp(15, 10.5, sh)
        W.set(curve_pts(vcurve(.5, .5, 2.4 if t < ts else 5, 0, t), uh, L, 150))
        for d, (dx, dz) in zip(drops, dp): d.location = (dx * .5, -.65, uh - 2 - dz * .5 + .4 * SIN(t + dz))
        on = t > ts - .8
        spo.location = (lerp(-9, -1.5, ease((t - 1.2) / 1.1)), -8, uh + 6); spo.rotation_euler = (Vector((0, -.2, uh - 1)) - spo.location).to_track_quat('-Z', 'Y').to_euler()
        sp.energy = 6000 if on else 0
        hide(beam, not on); beam.location = spo.location; L2 = (Vector((0, -.2, uh - 1)) - spo.location); beam.rotation_euler = L2.to_track_quat('-Z', 'Y').to_euler()
        beam.rotation_euler = L2.to_track_quat('-Z', 'Y').to_euler(); beam.location = spo.location + L2 / 2; beam.scale = (2.2, 2.2, L2.length / 2)
        beam.rotation_euler = L2.to_track_quat('Z', 'Y').to_euler()
        zc = uh - 2.5; rig.at((0, 0, zc), (-4, -6, 3), (5, 3, 2))
        cam.location = (0, -10, zc); aim(cam, cam.location, (0, 0, zc)); focus(cam, (0, 0, zc), 3)
    return upd


def s_hearts(T, MM):
    soil_scene(4)
    W = Worm(150, 16, .62, 26, alpha=.4, key='ghost'); rig = Rig(ek=1000); cam = camera(50)
    hm = M((255, 40, 60), .25, 5.0)
    H = [(prim('sphere', (0, 0, 0), (.3, .3, .3), mat=hm, sub=2, smooth=True), prim('sphere', (0, 0, 0), (.3, .3, .3), mat=hm, sub=2, smooth=True)) for _ in range(5)]
    tube = M((200, 30, 50), .3, 2.0)
    def upd(t):
        W.set(curve_pts(vcurve(.18, .5, 1.5, 0, t), 9.5, 15, 150)); pts = curve_pts(vcurve(.18, .5, 1.5, 0, t), 9.5, 15, 150)
        for i, (a, b) in enumerate(H):
            s = .04 + .045 * i; p = Vector(pts[int(s * 150)]); on = ease((t - .6 - i * .35) / .3)
            pu = 1 + .35 * max(0, SIN(t * 7 - i * .5)) ** 2
            for o, sg in ((a, -1), (b, 1)): o.location = p + Vector((sg * .17, -.05, 0)); o.scale = (.13 * on * pu,) * 3
        zc = lerp(9.0, 9.6, ease(t / T)); rig.at((0, 0, zc), (-4, -6, 3), (5, 4, 2))
        cam.location = (0, -9, zc); aim(cam, cam.location, (0, 0, lerp(zc, zc, 0))); focus(cam, (0, 0, zc), 3)
    return upd


def s_work(T, MM):
    soil_scene(5); W = Worm(140, 16, .5, 26); rig = Rig(); cam = camera(30)
    pm = M((82, 52, 30), .6, .15); gm = M((255, 200, 70), .3, 1.5)
    r = random.Random(7); P = []
    for i in range(26):
        P.append((prim('sphere', (0, 0, 0), (.16, .16, .11), (r.random(), r.random(), 0), pm, sub=1, smooth=True), .5 + i * .22, r.uniform(-.7, .7), r.uniform(-.3, .3)))
    stem = prim('cyl', (0, -.2, -3.4), (.05, .05, 1), mat=M((80, 170, 60), .5), v=6)
    lv = [prim('sphere', (0, -.2, 0), (.5, .08, .22), (0, 0, s * .5), M((90, 190, 70), .4), sub=2, smooth=True) for s in (-1, 1)]
    def pos(u): return Vector((-6 + u, 0, 1.8 + .25 * SIN(.6 * u)))
    def upd(t):
        pts = curve_pts(lambda u: Vector((u, 0, 1.2 + .22 * SIN(.9 * u - 3 * t))), 2.0 + .3 * SIN(t * 2.5), 8, 140)
        W.set(pts, lambda s: 1 + .1 * SIN(s * 50 - t * 9))
        tail = Vector(pts[-1])
        for o, t0, dx, dy in P:
            a = t - t0
            if a < 0: o.location = (0, 0, -20); continue
            fall = min(1, a / .7); gz = -3.4 + 1.2 * ((P.index((o, t0, dx, dy)) / 26)) ** .6 * 1.0
            o.location = (lerp(tail.x, -4.2 + dx, fall), -.2 + dy, lerp(tail.z, gz, fall * fall))
        g = ease((t - 3.8) / 3.0); stem.scale = (.05, .05, max(.01, 1.8 * g)); stem.location = (-4.2, -.2, -3.4 + 1.8 * g)
        for l, sg in zip(lv, (-1, 1)): l.location = (-4.2 + sg * .45 * g, -.2, -3.4 + 3.6 * g); l.scale = (.5 * g + .001, .08, .22 * g + .001)
        sc = ease((t - 4.6) / .6)
        rig.at((-3, 0, 0), (-4, -6, 4), (5, 4, 3))
        cam.location = (-2.0, -13, -.2); aim(cam, cam.location, (-2.0, 0, -.2)); focus(cam, (-2.0, 0, 0), 4)
    return upd


def s_danger(T, MM):
    S.world((54, 64, 82), (120, 136, 150), .9); S.sun((.3, .3, -.8), (190, 205, 230), 2.2)
    bpy.ops.mesh.primitive_plane_add(size=80, location=(0, 4, 0)); g = bpy.context.active_object; g.data.materials.append(TM((52, 44, 34), 3, 1.2, .6, .25))
    r = random.Random(9)
    for i in range(120):
        x = r.uniform(-14, 14); y = r.uniform(1, 22); h = r.uniform(.8, 2.4)
        prim('cone', (x, y, h / 2 - .1), (.06, .06, h / 2), (r.uniform(-.2, .2), r.uniform(-.2, .2), 0), M((60, 120, 50) if r.random() < .6 else (82, 140, 60), .6), v=4)
    hole = prim('cyl', (2.4, 0, .01), (.7, .5, .02), mat=M((6, 4, 3), 1), v=16)
    W = Worm(130, 16, .38, 26); rig = Rig((200, 215, 240), (120, 150, 200), 700, 300)
    drops = [prim('cyl', (0, 0, 0), (.015, .015, .3), mat=M((200, 225, 255), .1, .6), v=4) for _ in range(90)]
    rd = random.Random(1); dp = [(rd.uniform(-5, 6), rd.uniform(-3, 3), rd.uniform(0, 8)) for _ in drops]
    bird = empty(); bird.scale = (.55, .55, .55); dk = M((40, 34, 40), .7)
    prim('sphere', (0, 0, 0), (1.5, 1, .9), mat=dk, parent=bird, sub=2, smooth=True); prim('sphere', (1.3, 0, .5), (.55, .5, .5), mat=dk, parent=bird, sub=2, smooth=True)
    prim('cone', (2.2, 0, .5), (.18, .18, .8), (0, 1.5708, 0), M((255, 160, 40), .4), bird, v=8)
    shadow = prim('sphere', (0, 0, .02), (1.8, 1.2, .01), mat=M((6, 6, 8), 1), sub=2)
    cam = camera(40); tb = 3.6
    def upd(t):
        ph = ease((t - 4.4) / 1.3)
        uh = lerp(-4.0, 3.0, ease(t / 4.3)) + (4.5 * ph if t > 4.4 else 0)
        def f(u):
            if u < 2.4: return Vector((u, 0 + .12 * SIN(u * 1.3 - 3 * t), .4))
            d = u - 2.4; return Vector((2.4 + d * .2, 0, .4 - d * .75))
        W.set(curve_pts(f, uh, 11, 130))
        for d, (dx, dy, dz) in zip(drops, dp): d.location = (dx + t * 0, dy - 1, (4 - (t * 9 + dz * 2.3) % 8)); d.rotation_euler = (0, .12, 0)
        ba = ease((t - 3.0) / 1.8); bird.location = (lerp(-9, -.2, ba), -1, lerp(9, 2.4, ba)); bird.rotation_euler = (0, .5 * ba, 0)
        shadow.location = (bird.location.x, bird.location.y, .02); shadow.scale = (lerp(.5, 1.8, ba), lerp(.5, 1.2, ba), .01)
        rig.at((0, 0, 1), (-4, -6, 5), (6, 4, 4))
        cam.location = (0, -10, 2.2); aim(cam, cam.location, (.2, 0, 1.0)); focus(cam, (0, 0, .6), 4)
    return upd


def s_myth(T, MM):
    cut = MM['cut']
    S.world((10, 10, 18), (18, 18, 30), .6)
    bpy.ops.mesh.primitive_plane_add(size=60, location=(0, 0, -.5)); fl = bpy.context.active_object; fl.data.materials.append(M((26, 26, 40), .25))
    WA = Worm(120, 16, .55, 26); WB = Worm(70, 16, .55, 26, mat=worm_skin('dead', (104, 90, 92), (140, 126, 126)), clit=False, key='dead')
    rig = Rig((255, 230, 190), (110, 150, 255), 900, 700); cam = camera(50)
    ql = [prim('sphere', (0, 0, 0), (.001,) * 3, mat=M((255, 226, 70), .3, 2.0), sub=3, smooth=True) for _ in range(6)]
    laser = prim('cube', (0, -.2, 0), (6, .03, .03), mat=M((255, 80, 60), .2, 8.0)); hide(laser)
    def upd(t):
        tail = 16
        if t < cut:
            pts = curve_pts(vcurve(.3, .5, 1.6, 0, t), 9, 16, 120)
            WA.set(pts); WB.hide(); zc = 5.5
            for i, q in enumerate(ql):
                a = t * 1.3 + i * 1.05; q.location = (1.4 * math.cos(a), -.3 + 1.0 * SIN(a), 4.8 + 2.5 * SIN(a * .5 + i)); q.scale = (.28 * ease((t - 1 - i * .3) / .4),) * 3
            hide(laser, not (cut - .8 < t < cut + .2))
            laser.location = (0, -.2, 5.8 - 1.8 * ease((t - cut + .8) / .8)) if t < cut else laser.location
        else:
            a = t - cut; ga = ease(a / .6)
            hide(laser, a > .3); laser.location = (0, -.2, 4.0)
            f = vcurve(.3, .5, 1.6, 0, t)
            ptsA = curve_pts(f, 9, 16 * .55 + 16 * .35 * ease((a - .6) / 4.0), 120); WA.set(ptsA)
            WB.hide(False)
            bz = 4.0 - lerp(0, 1.2, ease(a / 1.2)) - .8 * ease((a - 1.2) / 3); bx = lerp(0, 2.4, ease(a / 1.5))
            WB.set([Vector((bx + .3 * SIN(.5 * (i * .13) - 1 * t) * (1 - ease(a / 2)), 0, bz - i * (16 * .45 / 70))) for i in range(71)], lambda s: 1 - .2 * ease(a / 3))
            for q in ql: q.scale = (.001,) * 3
            zc = 5.0
        rig.at((0, 0, 5), (-4, -6, 4), (5, 4, 3))
        cam.location = (0, -10, 5.2); aim(cam, cam.location, (0, 0, 5.2)); focus(cam, (0, 0, 5.2), 3)
    return upd


def s_end(T, MM):
    S.world((255, 170, 120), (255, 226, 170), 1.0); S.sun((-.6, .3, -.35), (255, 200, 140), 6.0)
    r = random.Random(3)
    bpy.ops.mesh.primitive_plane_add(size=80, location=(0, 5, -40), rotation=(math.pi / 2, 0, 0)); wl = bpy.context.active_object; wl.data.materials.append(TM((92, 62, 40), 2.2, 1.4, .8, .95))
    bpy.ops.mesh.primitive_plane_add(size=80, location=(0, 5, 0)); gp = bpy.context.active_object; gp.data.materials.append(TM((70, 130, 54), 4, 1.0, .5, .7))
    for i in range(200):
        x = r.uniform(-14, 14); y = r.uniform(-4, 14); h = r.uniform(.6, 2.2)
        prim('cone', (x, y, h / 2), (.07, .07, h / 2), (r.uniform(-.2, .2), r.uniform(-.2, .2), 0), M((70, 150, 50) if r.random() < .6 else (110, 170, 60), .6), v=4)
    plants = []
    for i in range(6):
        x = (i - 2.5) * 1.5; st = prim('cyl', (x, 1.4, 0), (.07, .07, 1), mat=M((80, 170, 60), .5), v=6)
        lf = [prim('sphere', (x, 1.4, 0), (.6, .1, .26), (0, 0, s * .6), M((90, 190, 70), .4), sub=2, smooth=True) for s in (-1, 1)]
        plants.append((x, st, lf))
    for i in range(16):
        x = r.uniform(-8, 8); z = r.uniform(-8, -.4)
        prim('sphere', (x, 2.6, z), (r.uniform(.3, 1), .5, r.uniform(.3, .8)), mat=TM((120, 112, 100), 4, .6, .5, .8), sub=2, smooth=True)
    tun = [prim('cyl', (0, 2.3, -3.2 - 2.0 * i), (.9, .9, 6.0), (0, 1.5708, 0), M((22, 14, 10), 1), v=24) for i in range(2)]
    tun[0].location.z = -2.6; tun[1].location.z = -5.6
    Ws = [Worm(110, 16, .34, 22, key=f'w{i}') for i in range(2)]
    rig = Rig(ek=1200); cam = camera(40)
    def upd(t):
        for j, Wm in enumerate(Ws):
            z0 = -2.6 if j == 0 else -5.6
            Wm.set(curve_pts(lambda u: Vector((u, 1.5, z0 + .14 * SIN(u * .9 - 3 * t + j))), lerp(-3, 3, .5 + .5 * SIN(t * .6 + j)) + 2, 8, 110))
        for x, st, lf in plants:
            g = ease((t - 1.0 - abs(x) * .15) / 2.5); st.scale = (.07, .07, max(.01, 1.4 * g)); st.location = (x, 1.4, 1.4 * g)
            for l, sg in zip(lf, (-1, 1)): l.location = (x + sg * .5 * g, 1.4, 2.2 * g); l.scale = (.6 * g + .001, .1, .26 * g + .001)
        k = ease(t / (T * .9)); zc = lerp(-3.6, 2.2, k); rig.at((0, 0, zc), (-4, -6, 3), (5, 4, 3))
        cam.location = (0, -10, zc); aim(cam, cam.location, (0, 0, zc)); focus(cam, (0, 1.5, zc), 6)
    return upd


SCN = dict(hook=s_hook, egg=s_egg, body=s_body, hearts=s_hearts, work=s_work, danger=s_danger, myth=s_myth, end=s_end)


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
    if key == 'myth': MM['cut'] = se[1]['start'] - .1
    extra = [int(a) for a in sys.argv[5:]]
    idxs = extra if extra else [i for i in range(nfr) if i % nw == w]
    FORCE.update(extra)
    run(key, idxs, f'{WD}/f3d/{key}', T, MM, scale)
