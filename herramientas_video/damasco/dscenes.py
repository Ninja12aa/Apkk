import math, random, sys, os, json
import numpy as np
import bpy
from mathutils import Vector
import scene3d as S
from scene3d import prim, hide, M, TM, lin, camera, aim
from dmodels import *
import timing

FPS = 24; FORCE = set()
SIN = math.sin
def fl(t, a=.12): return 1 + a * SIN(t * 13.1) + a * .7 * SIN(t * 23.7 + 1.3) + a * .5 * SIN(t * 41.0)
def cam_look(cam, loc, tgt, f=None, fo=2.8):
    aim(cam, loc, tgt)
    if f: focus(cam, f, fo)
def grid_mesh(nu, nv, name='cl'):
    verts = [(0, 0, 0)] * ((nu + 1) * (nv + 1)); faces = []
    for i in range(nu):
        for j in range(nv):
            a = i * (nv + 1) + j; faces.append((a, a + 1, a + nv + 2, a + nv + 1))
    me = bpy.data.meshes.new(name); me.from_pydata(verts, [], faces); me.update()
    o = bpy.data.objects.new(name, me); bpy.context.collection.objects.link(o)
    return o
def set_verts(o, arr):
    o.data.vertices.foreach_set('co', arr.astype(np.float32).ravel()); o.data.update()

# ------------------------------------------------------------------ 1. GANCHO
def s_hook(T, MM, tl):
    smithy(1); tc = MM['cut']; L = 1.5
    em = embers(36, ((-.9, .9), (-1.2, .8), (0, 3)), 7)
    mat, ct = pattern_steel('b1'); base = .55
    sw, parts = sword(L, mat); sw.location = (0, 0, base); sw.rotation_euler = (math.pi / 2, -math.pi / 2, 0)
    prim('cube', (0, 0, .22), (.38, .38, .22), mat=TM((70, 62, 58), 3, .8, .5, .8))
    tip = base + L
    cloth_m = M((190, 24, 48), .38)
    n = 20
    halves = [grid_mesh(n, n, 'h%d' % i) for i in range(2)]
    for h in halves: h.data.materials.append(cloth_m)
    U = np.linspace(0, .5, n + 1); V = np.linspace(-.5, .5, n + 1)
    UU, VV = np.meshgrid(U, V, indexing='ij')
    key = area((-3, -4, 2.6), (0, 0, 1.5), 700, (255, 200, 150), 4); rim = area((2.5, 3.0, 1.2), (0, 0, 1.4), 900, (255, 120, 40), 3)
    cam = camera(50)
    def upd(t):
        heat = .52 + .06 * SIN(t * 1.7) + .05 * SIN(t * 6.2); set_heat(ct, heat, 6)
        ct['front'].default_value = 99
        embers_at(em, t, 3.2)
        k = fl(t); key.data.energy = 700 * k; rim.data.energy = 900 * (.8 + .5 * heat) * k
        zc = tip + 1.35 * (1 - (t / tc) ** 2) if t < tc else tip - 1.6 * ((t - tc) / 1.4) ** 2
        tcut = tc + .22; sp = ease((t - tcut) / .9)
        for si, h in enumerate(halves):
            sg = -1 if si == 0 else 1
            X = sg * (UU + .014 + .22 * sp * UU * 0 + .25 * sp * ease((t - tcut) / 1.2) * UU)
            rip = .02 * np.sin(7 * UU + 4 * t + si) * (1 + 2 * ease((t - tc) / 1.0))
            if t < tcut:
                if t < tc: Z = zc + rip * 0 + .012 * np.sin(7 * UU + 4 * t) + .03 * np.sin(5 * VV + 3 * t)
                else: Z = zc + (tip - zc) * np.exp(-UU * 5.5) + rip * .5
            else:
                Z = zc + (tip - zc) * np.exp(-UU * 5.5) * (1 - sp) + rip
            Y = VV * (1 - .06 * ease((t - tcut) / 1.5))
            Xr = X * (1 + .18 * sp)
            set_verts(h, np.stack([Xr, Y, Z], -1).reshape(-1, 3))
        zz = 1.55 + .12 * ease(t / T)
        d = 3.7 - .5 * ease(t / T)
        cam.location = (.05 * SIN(t * .4), -d, zz); cam_look(cam, cam.location, (0, 0, zz - .02), (0, 0, tip), 3.5)
    return upd

# ------------------------------------------------------------------ 2. EL ACERO
def s_steel(T, MM, tl):
    smithy(2); se = tl['sents']
    dm = metal((62, 64, 72), .6, 'dk'); lm = metal((200, 206, 216), .22, 'lt')
    prim('cube', (0, 0, .04), (1.3, .8, .04), mat=TM((70, 62, 58), 3, .8, .5, .8))
    area((0, -1.5, 2.2), (0, 0, .2), 380, (255, 255, 255), 3)
    A = prim('cube', (-.5, 0, .3), (.4, .3, .05), mat=dm); B = prim('cube', (.5, 0, .3), (.4, .3, .05), mat=lm)
    em = embers(20, ((-1, 1), (-.6, .6), (0, 2.5)), 3)
    key = area((-2.4, -3.2, 2.8), (0, 0, .2), 520, (255, 215, 170), 3.5); rim = area((2.5, 2.5, 1.6), (0, 0, .2), 640, (120, 170, 255), 3)
    cam = camera(36)
    c0 = se[2]['start']
    def upd(t):
        bob = .03 * SIN(t * 2.2)
        mv = ease((t - c0 - .2) / 1.4)
        A.location = (lerp(-.5, 0, mv), 0, .13 + (.08 + bob) * (1 - mv) ** .5); B.location = (lerp(.5, 0, mv), 0, lerp(.28 + bob, .13 + .1, mv))
        A.rotation_euler = (0, 0, .06 * SIN(t * .8) * (1 - mv)); B.rotation_euler = (0, 0, -.06 * SIN(t * .9) * (1 - mv))
        # el acero duro brilla en frase 1.x, el blando en 1.y
        embers_at(em, t, 2.8)
        a = 28 + 22 * ease(t / T); r = math.radians(a); D = 2.3 - .35 * ease(t / T)
        cam.location = (D * SIN(r * .7), -D * math.cos(r * .7), 1.0 + .12 * SIN(t * .5)); cam_look(cam, cam.location, (0, 0, .18 + .1 * mv), (0, 0, .2), 3.2)
    return upd

# ------------------------------------------------------------------ 3. LA FORJA
def s_forge(T, MM, tl):
    S.world((10, 8, 10), (30, 16, 10), .25)
    r = random.Random(4)
    bpy.ops.mesh.primitive_plane_add(size=40, location=(0, 0, 0)); f = bpy.context.active_object; f.data.materials.append(TM((40, 36, 34), 2.5, .9, .6, .8))
    br = TM((70, 48, 40), 6, 1.1, .6, .9)
    prim('cube', (-1.35, 1.6, 1.2), (.55, .55, 1.2), mat=br); prim('cube', (1.35, 1.6, 1.2), (.55, .55, 1.2), mat=br)
    prim('cube', (0, 1.6, 2.55), (1.9, .55, .35), mat=br); prim('cube', (0, 2.5, 1.2), (2.2, .2, 1.3), mat=M((255, 70, 15), 1, 1.3))
    prim('cube', (0, 1.5, .1), (.82, .5, .1), mat=M((20, 14, 12), 1))
    cm = [M((255, 80, 15), 1, 2.2), M((255, 120, 30), 1, 3.2), M((200, 40, 10), 1, 1.5)]
    for i in range(120):
        s_ = r.uniform(.05, .11)
        prim('sphere', (r.uniform(-.8, .8), r.uniform(1.05, 1.95), r.uniform(.17, .32)), (s_, s_, s_ * .8), (r.random(), r.random(), 0), r.choice(cm), sub=1)
    fm = glow((255, 120, 30), .16, 2); fl_ = []
    for i in range(9):
        o = prim('cone', (r.uniform(-.7, .7), r.uniform(1.2, 1.8), .55), (.13, .13, .45), mat=fm, v=8); fl_.append((o, r.uniform(0, 6)))
    mat, ct = stripe_steel('fb'); ct['n'].default_value = 2
    bil = prim('cube', (0, 1.5, .62), (.42, .15, .06), mat=mat)
    tg = [prim('cube', (0, 0, 0), (.4, .02, .02), mat=metal((40, 42, 48), .5)) for _ in range(2)]
    key = area((0, -.4, 1.2), (0, 1.5, .6), 300, (255, 140, 50), 3); fill = area((-2.5, -2.5, 2), (0, 1.5, 1), 240, (120, 150, 230), 3)
    em = embers(40, ((-.9, .9), (1.0, 2.0), (.3, 2.6)), 9)
    cam = camera(40); out = MM['out']
    def upd(t):
        k = fl(t, .18); key.data.energy = 380 * k * (.55 + .5 * ease(t / (T * .5)))
        heat = ease(t / (out - .3)) * .85; set_heat_stripe(ct, heat, 4)
        mv = ease((t - out) / 1.6)
        bil.location = (lerp(0, -.1, mv), lerp(1.5, .55, mv), lerp(.62, .72, mv)); bil.scale = (.42, .15, .06)
        bil.rotation_euler = (0, 0, lerp(0, .22, mv))
        for j, o in enumerate(tg):
            o.location = (bil.location.x + .62 + .1 * mv, bil.location.y + (.06 if j else -.06), bil.location.z + (.02 if j else -.02)); o.rotation_euler = (0, 0, .06 * (1 if j else -1) + .22 * mv)
        for o, ph in fl_:
            h = .35 + .25 * SIN(t * 9 + ph) + .15 * SIN(t * 17.3 + ph * 2); o.scale = (.12 + .03 * SIN(t * 11 + ph), .12, max(.1, h)); o.location.z = .22 + h * .9
        embers_at(em, t, 2.6)
        d = 3.4 - .45 * ease(t / T)
        cam.location = (.06 * SIN(t * .5), -d + 1.1, 1.05); cam_look(cam, cam.location, (0, 1.5, .85), (0, 1.5 - .55 * mv, .65), 3.2)
    return upd

# ------------------------------------------------------------------ 4. DOBLAR Y REPETIR
def s_fold(T, MM, tl):
    smithy(3); folds = MM['folds']; strikes = MM['strikes']; hund = MM['hundreds']
    am = metal((50, 52, 58), .5, 'an'); anv = make_anvil(am); anv.location = (0, 0, 0); anv.scale = (1, 1, 1)
    mat, ct = stripe_steel('fo')
    bar = prim('cube', (0, 0, .6), (.3, .1, .05), mat=mat)
    ham = Hammer(metal((70, 72, 78), .4), M((90, 60, 34), .7)); sp = Sparks(70, 4); em = embers(24, ((-1, 1), (-.5, .5), (.4, 2.4)), 4)
    key = area((-2.2, -3, 2.6), (0, 0, .6), 480, (255, 190, 130), 3.5); rim = area((2.5, 2.2, 1.3), (0, 0, .6), 600, (255, 110, 40), 3); glowl = area((0, -.8, 1.0), (0, 0, .55), 200, (255, 110, 30), 1.5)
    cam = camera(40); Lb = .62
    def state(t):
        n = 2.0; L = Lb; lastF = -9
        for F, c in folds:
            if t >= F - .2:
                n = c
                lastF = F
        # longitud: estirar por golpes desde el último pliegue
        nstr = sum(1 for s in strikes if lastF + .25 < s <= t - .02 and (not folds or True))
        # golpes del pliegue siguiente
        nxt = [F for F, c in folds if F > lastF]
        L = Lb + .075 * min(nstr, 6)
        if nxt and t > nxt[0] - .2: L = Lb + .075 * 2 + (Lb - (Lb + .15)) * ease((t - (nxt[0] - .2)) / .4)
        bump = 0
        for F, c in folds: bump = max(bump, math.exp(-((t - F) / .2) ** 2))
        if t > hund: n = lerp(32, 300, ease((t - hund) / 1.6))
        return n, L, bump
    def upd(t):
        n, L, bump = state(t)
        ct['n'].default_value = n * .5
        h = .1 * (Lb / L) ** .6 * (1 + .5 * bump)
        bar.scale = (L / 2, .11, h / 2 + .005); bar.location = (0, 0, .52 + h / 2 + .06 * bump)
        set_heat_stripe(ct, .6 + .08 * SIN(t * 2), 9)
        a = hammer_angle(t, strikes); top = .52 + h + .05
        ham.pose(0, top + ham.L + .07, a)
        near = [s for s in strikes if 0 <= t - s < 1.2]
        sp.at(t, strikes, (0, -.03, top))
        embers_at(em, t, 2.6)
        pulse = sum(math.exp(-((t - s) / .08) ** 2) for s in strikes)
        key.data.energy = 480 * (1 + .3 * pulse); glowl.data.energy = 200 * (1 + 1.5 * pulse)
        sh = sum(.012 * math.exp(-(t - s) / .12) * SIN(80 * (t - s)) for s in strikes if 0 <= t - s < .5)
        cam.location = (.12 * SIN(t * .35) + sh, -3.4 + .25 * SIN(t * .25), 1.25 + sh); cam_look(cam, cam.location, (0, 0, .62), (0, 0, .62), 3.0)
    return upd

# ------------------------------------------------------------------ 5. RETORCER
def s_twist(T, MM, tl):
    smithy(5); t0, t1, tf = MM['t0'], MM['t1'], MM['flat']
    mat, ct = stripe_steel('tw'); ct['n'].default_value = 44
    bar = prim('cube', (0, 0, .9), (.62, .09, .09), mat=mat)
    bpy.context.view_layer.objects.active = bar; bar.select_set(True)
    sub = bar.modifiers.new('sub', 'SUBSURF'); sub.subdivision_type = 'SIMPLE'; sub.levels = 6; sub.render_levels = 6
    tw = bar.modifiers.new('tw', 'SIMPLE_DEFORM'); tw.deform_method = 'TWIST'; tw.deform_axis = 'X'; tw.angle = 0
    tm = metal((38, 40, 46), .5, 'tg')
    tgL = prim('cube', (-.78, 0, .9), (.22, .035, .035), mat=tm); tgR = prim('cube', (.78, 0, .9), (.22, .035, .035), mat=tm)
    key = area((-2, -3, 2.4), (0, 0, .9), 460, (255, 195, 140), 3.5); rim = area((2.2, 2, 1.8), (0, 0, .9), 620, (255, 110, 40), 3)
    em = embers(30, ((-1, 1), (-.7, .7), (.2, 2.4)), 6); cam = camera(40)
    def upd(t):
        g = ease((t - t0) / (t1 - t0)); ang = 4 * math.pi * g
        tw.angle = ang
        fl_ = ease((t - tf) / 1.4)
        sy = lerp(1, 1.9, fl_); sz = lerp(1, .5, fl_)
        bar.scale = (.62, .09 * sy, .09 * sz)
        set_heat_stripe(ct, .5 + .06 * SIN(t * 1.5) + .08 * fl_, 4)
        tgR.rotation_euler = (ang, 0, 0); tgR.location = (.78, 0, .9)
        embers_at(em, t, 2.6)
        key.data.energy = 460 * fl(t, .08); rim.data.energy = 620 * fl(t + 2, .1)
        d = 2.35 - .25 * ease(t / T)
        cam.location = (.12 * SIN(t * .4), -d, 1.05); cam_look(cam, cam.location, (0, 0, .9), (0, 0, .9), 3.2)
    return upd

# ------------------------------------------------------------------ 6. EL TEMPLE
def s_quench(T, MM, tl):
    smithy(6, wall_col=(40, 28, 26)); td = MM['dip']; L = 1.5; WZ = .95
    wood = TM((92, 58, 32), 8, 1.2, .5, .8)
    prim('cyl', (0, 0, WZ / 2), (.55, .55, WZ / 2), mat=wood, v=40, smooth=True)
    bnd = metal((60, 62, 70), .45, 'bd')
    for z in (.12, .5, WZ - .1): prim('cyl', (0, 0, z), (.575, .575, .03), mat=bnd, v=40)
    prim('cyl', (0, 0, WZ - .005), (.5, .5, .01), mat=M((8, 6, 6), 1), v=40)
    wm = bpy.data.materials.new('wa'); wm.use_nodes = True; b = wm.node_tree.nodes['Principled BSDF']
    b.inputs['Base Color'].default_value = (*lin((14, 48, 62)), 1); b.inputs['Roughness'].default_value = .04; b.inputs['Metallic'].default_value = .0; b.inputs['IOR'].default_value = 1.33
    NW = 48; water = grid_mesh(NW, NW, 'water'); water.data.materials.append(wm)
    xs = np.linspace(-.47, .47, NW + 1); XX, YY = np.meshgrid(xs, xs, indexing='ij'); RR = np.sqrt(XX ** 2 + YY ** 2)
    mask = RR <= .5
    mat, ct = pattern_steel('b6'); sw, parts = sword(L, mat); sw.rotation_euler = (math.pi / 2, math.pi / 2, 0)
    steam = glow((235, 235, 240), .035, .35); stm = []
    r = random.Random(8)
    for i in range(30):
        o = prim('sphere', (0, 0, -9), (.1, .1, .1), mat=steam, sub=2, smooth=True)
        stm.append((o, r.uniform(-.28, .28), r.uniform(-.28, .28), r.uniform(0, .9), r.uniform(.5, 1.1)))
    key = area((-2, -3, 2.8), (0, 0, WZ), 380, (255, 220, 190), 3.5); rim = area((2.2, 2.2, 2.2), (0, 0, WZ), 330, (130, 170, 255), 3); hl = area((0, -1.2, 1.6), (0, 0, WZ), 500, (255, 100, 30), 2)
    cam = camera(40)
    def upd(t):
        if t < td: tipz = lerp(WZ + .95, WZ + .35, ease(t / td))
        else: tipz = lerp(WZ + .35, WZ - .62, ease((t - td) / .45))
        sw.location = (0.02 * SIN(t * 30) * (1 if t < td else 0), 0, tipz + L)
        heat = .8 - .05 * ease(t / td)
        if t >= td: heat = .8 * (1 - ease((t - td - .15) / 1.7))
        set_heat(ct, heat, 4); ct['front'].default_value = 99
        hl.data.energy = 600 * heat ** 1.5 * (1 if tipz > WZ - .1 else .25)
        a = 0.03 * math.exp(-(max(0, t - td)) * 1.0) * (1 if t > td else 0) + .002
        Z = WZ - .045 + a * np.sin(RR * 26 - (t - td) * 11) * (np.where(mask, 1, 0))
        set_verts(water, np.stack([XX, YY, Z], -1).reshape(-1, 3))
        for o, ox, oy, dl, sp in stm:
            tt = t - td - dl * .6
            if tt > 0:
                h = tt * sp * .8; o.location = (ox * (1 + tt * .5) + .06 * SIN(tt * 3 + ox * 9), oy * (1 + tt * .5), WZ + h); s_ = .05 + .2 * min(1, tt / 1.4)
                fade = 1 - ease((tt - 1.4) / 1.6); s_ *= max(.001, fade); o.scale = (s_, s_, s_ * 1.2)
            else: o.scale = (.001, .001, .001); o.location = (0, 0, -9)
        sh = .02 * math.exp(-(max(0, t - td)) * 6) * SIN(90 * t) * (1 if t > td else 0)
        zc = lerp(WZ + .85, WZ + .35, ease(t / T)); d = 3.3 - .5 * ease(t / T)
        cam.location = (sh, -d, WZ + .55 + sh); cam_look(cam, cam.location, (0, 0, zc), (0, 0, WZ + .1), 3.0)
    return upd

# ------------------------------------------------------------------ 7. EL ÁCIDO
def s_acid(T, MM, tl):
    S.world((10, 14, 14), (22, 30, 28), .45); tr = MM['reveal']; L = 1.5; se = tl['sents']
    bpy.ops.mesh.primitive_plane_add(size=30, location=(0, 0, 0)); f = bpy.context.active_object; f.data.materials.append(TM((22, 26, 28), 3, .8, .4, .5))
    tray = bpy.data.materials.new('tray'); tray.use_nodes = True; bb = tray.node_tree.nodes['Principled BSDF']
    bb.inputs['Base Color'].default_value = (*lin((70, 104, 90)), 1); bb.inputs['Roughness'].default_value = .55; bb.inputs['Metallic'].default_value = 0
    prim('cube', (0, 0, -.03), (.8, 1.35, .03), mat=tray)
    mat, ct = pattern_steel('b7'); sw, parts = sword(L, mat)
    sw.rotation_euler = (0, 0, math.radians(90)); sw.location = (0, -.95, .035)
    bub = [prim('sphere', (0, 0, -9), (.012, .012, .012), mat=M((190, 255, 210), .1, .6), sub=1) for _ in range(36)]
    r = random.Random(2); bp = [(r.uniform(-.3, .3), r.uniform(-1.1, .6), r.uniform(0, 3), r.uniform(.2, .5)) for _ in bub]
    key = area((-1.8, -1.2, 2.6), (0, 0, 0), 380, (230, 255, 240), 3); rim = area((1.8, 1.6, 1.4), (0, 0, 0), 300, (150, 200, 255), 2.5); flash = area((0, 0, 2.6), (0, 0, 0), 0, (255, 255, 255), 3)
    cam = camera(35)
    def upd(t):
        pre = ease((t - se[1]['start']) / se[1]['dur']) * .3
        if t < tr: ct['level'].default_value = pre; ct['front'].default_value = 99
        else:
            ct['level'].default_value = 1.0; ct['front'].default_value = -1.0 + (t - tr) * 1.5
        set_heat(ct, 0)
        for o, (bx, by, ph, sp) in zip(bub, bp):
            o.location = (bx, by + (t * .02 * sp + ph * .1) % .2, .045 + .03 * ((t * sp + ph) % 1))
            s_ = .008 + .01 * SIN(t * 2 + ph) ** 2; o.scale = (s_, s_, s_)
        pull = ease((t - tr + .2) / 2.4)
        k_ = max(0, 1 - (t - tr) / .35) if t >= tr else 0
        flash.data.energy = 5000 * k_ ** 2
        D = lerp(1.25, 3.0, pull)
        cam.location = (0, lerp(.55, 0, pull), D); cam.rotation_euler = (math.radians(lerp(6, 0, pull)), 0, 0)
        focus(cam, (0, cam.location.y, .04), 5.6)
    return upd

# ------------------------------------------------------------------ 8. LA VERDAD
def s_end(T, MM, tl):
    S.world((6, 6, 9), (18, 14, 14), .3); L = 1.55
    bpy.ops.mesh.primitive_plane_add(size=30, location=(0, 0, 0)); f = bpy.context.active_object; f.data.materials.append(metal((20, 20, 24), .3, 'fl'))
    bpy.ops.mesh.primitive_plane_add(size=30, location=(0, 4, 0), rotation=(math.pi / 2, 0, 0)); w = bpy.context.active_object; w.data.materials.append(TM((22, 22, 28), 3, .6, .5, .9))
    rm = rust_steel(); mat, ct = pattern_steel('b8'); ct['front'].default_value = 99
    old, po = sword(L, rm, hilt_mat=rust_steel('rh'), curve=.09); new, pn = sword(L, mat)
    for sw, x in ((old, -.5), (new, .5)):
        sw.rotation_euler = (math.pi / 2, -math.pi / 2, 0); sw.location = (x, 0, .55)
        prim('cube', (x, 0, .22), (.17, .17, .22), mat=TM((54, 50, 52), 3, .8, .5, .8))
    em = embers(36, ((-1.2, 1.2), (-.8, .8), (0, 3)), 12)
    for e in em: e[0].data.materials.clear(); e[0].data.materials.append(M((230, 230, 255), 1, 6))
    k1 = area((-1.8, -2.4, 3.2), (-.5, 0, 1.3), 760, (255, 220, 180), 2.5); k2 = area((1.8, -2.4, 3.2), (.5, 0, 1.3), 900, (200, 230, 255), 2.5); rim = area((0, 3, 2.5), (0, 0, 1.3), 500, (150, 180, 255), 4)
    cam = camera(40)
    def upd(t):
        embers_at(em, t, 3.2)
        a = math.radians(-16 + 32 * ease(t / T)); d = 3.5 - .5 * ease(t / T)
        cam.location = (d * SIN(a), -d * math.cos(a), 1.6); cam_look(cam, cam.location, (0, 0, 1.45), (0, 0, 1.3), 3.8)
    return upd

SCN = dict(hook=s_hook, steel=s_steel, forge=s_forge, fold=s_fold, twist=s_twist, quench=s_quench, acid=s_acid, end=s_end)

def run(key, idxs, outdir, T, MM, tl, scale):
    S.clear(); S.setup_render(scale)
    upd = SCN[key](T, MM, tl)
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
    MM = timing.marks(key, sc_['sents'])
    extra = [int(a) for a in sys.argv[5:]]
    idxs = extra if extra else [i for i in range(nfr) if i % nw == w]
    FORCE.update(extra)
    run(key, idxs, f'{WD}/f3d/{key}', T, MM, sc_, scale)
