import math, random, bpy
import scene3d as S
from scene3d import M, prim, empty, mesh_obj, hide, lin, TM
from skin import loft, skin


class O: pass


def _alpha_mat(col, alpha, key):
    m = bpy.data.materials.new('al' + key); m.use_nodes = True
    b = m.node_tree.nodes['Principled BSDF']
    b.inputs['Base Color'].default_value = (*lin(col), 1); b.inputs['Roughness'].default_value = .15; b.inputs['Alpha'].default_value = alpha
    return m


def blood_mat():
    m = bpy.data.materials.new('abd'); m.use_nodes = True; nt = m.node_tree; N = nt.nodes; L = nt.links
    b = N['Principled BSDF']; b.inputs['Roughness'].default_value = .35
    tc = N.new('ShaderNodeTexCoord'); wv = N.new('ShaderNodeTexWave'); wv.wave_type = 'BANDS'; wv.bands_direction = 'X'
    wv.inputs['Scale'].default_value = 3.2; wv.inputs['Distortion'].default_value = 1.5
    L.new(tc.outputs['Object'], wv.inputs['Vector'])
    rp = N.new('ShaderNodeValToRGB'); rp.color_ramp.elements[0].position = .45; rp.color_ramp.elements[1].position = .6
    rp.color_ramp.elements[0].color = (*lin((176, 152, 120)), 1); rp.color_ramp.elements[1].color = (*lin((58, 46, 38)), 1)
    L.new(wv.outputs['Color'], rp.inputs[0])
    val = N.new('ShaderNodeValue'); val.outputs[0].default_value = 0.0
    mx = N.new('ShaderNodeMix'); mx.data_type = 'RGBA'; mx.inputs[7].default_value = (*lin((150, 8, 14)), 1)
    L.new(val.outputs[0], mx.inputs[0]); L.new(rp.outputs[0], mx.inputs[6]); L.new(mx.outputs[2], b.inputs['Base Color'])
    nz = N.new('ShaderNodeTexNoise'); nz.inputs['Scale'].default_value = 40; bp = N.new('ShaderNodeBump'); bp.inputs['Strength'].default_value = .3
    L.new(tc.outputs['Object'], nz.inputs['Vector']); L.new(nz.outputs['Fac'], bp.inputs['Height']); L.new(bp.outputs['Normal'], b.inputs['Normal'])
    return m, val


def wing_mesh(sg, mat, parent, rotz):
    n = 14; verts = []
    for k in range(n):
        a = 2 * math.pi * k / n
        verts.append((-.15 + .36 * math.cos(a), sg * (1.3 + 1.3 * math.sin(a)), 0))
    verts.append((-.15, sg * 1.3, 0))
    faces = [(k, (k + 1) % n, n) for k in range(n)]
    o = mesh_obj(verts, faces, mat, parent); o.rotation_euler = (0, 0, rotz)
    return o


def make_mosq(S_=1.0, female=True, tint=None):
    d = O(); R = empty(); d.R = R; R.scale = (S_, S_, S_)
    mb = skin('mosq', (78, 62, 50), (150, 130, 108), (22, 18, 16), scale=30, bump=.5, stripes=.8, banding=6, rough=.5)
    dk = M((26, 22, 20), .4)
    loft([(-.45, 0, 0, .2, .22), (0, 0, .06, .32, .34), (.45, 0, 0, .22, .24)], mb, R, ring=14)
    loft([(.4, 0, -.02, .17, .17), (.7, 0, -.05, .17, .16), (.88, 0, -.07, .1, .1)], mb, R, ring=10)
    for sg in (-1, 1):
        prim('sphere', (.66, sg * .14, .01), (.11, .1, .12), mat=M((12, 10, 10), .1), parent=R, sub=2, smooth=True)
        loft([(0, 0, 0, .018, .018), (1.0, 0, 0, .012, .012)], dk, R, loc=(.82, sg * .05, .08), rot=(0, -.5, sg * .25), ring=5, sub=0)
    d.prob = empty((.84, 0, -.08), R)
    loft([(0, 0, 0, .035, .035), (1.3, 0, 0, .02, .02)], dk, d.prob, ring=6, sub=0)
    d.abd = empty((-.4, 0, 0), R)
    am, d.blood = blood_mat(); d.am = am
    loft([(0, 0, 0, .2, .22), (-.6, 0, -.02, .26, .28), (-1.3, 0, -.05, .24, .26), (-1.9, 0, -.1, .1, .11)], am, d.abd, ring=14)
    legm = M((34, 28, 24), .5)
    d.legs = []
    for sg in (-1, 1):
        for i, x in enumerate((.28, 0.0, -.28)):
            root = empty((x, sg * .12, -.2), R); L = (.95, 1.25, 1.05); j = []; prev = root
            for k in range(3):
                e = empty((0, 0, 0) if k == 0 else (L[k - 1], 0, 0), prev)
                loft([(0, 0, 0, .05 - .012 * k, .05 - .012 * k), (L[k], 0, 0, .04 - .012 * k, .04 - .012 * k)], legm, e, ring=5, sub=0)
                j.append(e); prev = e
            d.legs.append((root, j, sg, i))
    wm = [_alpha_mat((225, 232, 245), .45, 'a'), _alpha_mat((225, 232, 245), .2, 'b')]
    d.wings = []
    for sg in (-1, 1):
        piv = empty((.02, sg * .14, .3), R)
        ws = [wing_mesh(sg, wm[1], piv, sg * .35), wing_mesh(sg, wm[0], piv, sg * .35), wing_mesh(sg, wm[1], piv, sg * .35)]
        sub = [empty((0, 0, 0), piv) for _ in ws]
        for w in ws: w.parent = piv
        d.wings.append((piv, ws, sg))
    return d


def mosq_fly(d, t, flap=1.0, wingscale=1.0, hover=True):
    for piv, ws, sg in d.wings:
        c = .35 + .12 * math.sin(t * 50)
        for w, off in zip(ws, (-.75, 0, .75)): hide(w, False)
        ws[0].rotation_euler = (sg * (c + .75) * 0 + 0, 0, sg * .35); piv.rotation_euler = (0, 0, 0)
        for w, off in zip(ws, (-.75, 0, .75)):
            w.rotation_euler = (sg * (c + off) * 1.0, 0, sg * .35)
            w.scale = (wingscale, wingscale, wingscale)
    for root, j, sg, i in d.legs:
        yaw = sg * math.radians((55, 90, 125)[i]); root.rotation_euler = (0, 0, yaw)
        sw = .08 * math.sin(t * 6 + i)
        j[0].rotation_euler = (0, .5 + sw, 0); j[1].rotation_euler = (0, .75 + sw, 0); j[2].rotation_euler = (0, .5, 0)
    d.abd.rotation_euler = (0, .12 + .05 * math.sin(t * 9), 0)
    d.prob.rotation_euler = (0, .15, 0)


def mosq_rest(d, t=0.0, wings=1.0, prob=0.0, abd_down=0.1):
    for piv, ws, sg in d.wings:
        hide(ws[0]); hide(ws[2]); hide(ws[1], False)
        ws[1].rotation_euler = (sg * .12, 0, sg * (1.35 - .1)); ws[1].scale = (wings,) * 3
    for root, j, sg, i in d.legs:
        yaw = sg * math.radians((50, 90, 130)[i]); root.rotation_euler = (0, 0, yaw)
        j[0].rotation_euler = (0, -.7, 0); j[1].rotation_euler = (0, 2.0, 0); j[2].rotation_euler = (0, -.2, 0)
    d.abd.rotation_euler = (0, abd_down, 0); d.prob.rotation_euler = (0, prob, 0)


def make_larva(S_=1.0):
    d = O(); R = empty(); d.R = R; R.scale = (S_, S_, S_)
    m = skin('larva', (205, 190, 150), (226, 216, 182), (150, 130, 92), scale=14, bump=.4, stripes=.5, banding=7, rough=.4)
    dk = M((60, 44, 30), .5)
    prim('sphere', (0, 0, 0), (.62, .55, .55), mat=m, parent=R, sub=3, smooth=True)
    for sg in (-1, 1):
        prim('sphere', (.25, sg * .3, .22), (.1, .08, .1), mat=M((10, 8, 8), .1), parent=R, sub=1)
        prim('cone', (.62, sg * .22, -.2), (.1, .1, .35), (0, 1.7, sg * .5), M((170, 140, 90), .7), R, v=5)
    d.segs = []; prev = R
    for i in range(10):
        e = empty((-.62, 0, 0) if i == 0 else (-.5, 0, 0), prev); d.segs.append(e)
        r = (.72 if i == 0 else .46 - .025 * i)
        loft([(.3, 0, 0, r + .06, r + .06), (-.25, 0, 0, r, r)], m, e, ring=10, sub=1)
        prev = e
    sip = empty((-.3, 0, .1), prev); d.sip = sip
    loft([(0, 0, 0, .1, .1), (.9, 0, 0, .07, .07)], dk, sip, ring=6, sub=0, rot=(0, -1.0, 0))
    return d


def larva_pose(d, t, amp=.32, rate=4.2, off=0.0):
    for i, e in enumerate(d.segs): e.rotation_euler = (0, 0, amp * math.sin(t * rate - i * .65 + off))


def make_pupa(S_=1.0):
    d = O(); R = empty(); d.R = R; R.scale = (S_, S_, S_)
    m = skin('pupa', (122, 84, 52), (176, 130, 84), (70, 46, 30), scale=16, bump=.4, stripes=.5, banding=5, rough=.35)
    prim('sphere', (0, 0, 0), (1.1, .9, .9), mat=m, parent=R, sub=3, smooth=True)
    d.segs = []; prev = R
    for i in range(7):
        e = empty((-.9, 0, -.1) if i == 0 else (-.45, 0, 0), prev, (0, .35 if i else .1, 0)); d.segs.append(e)
        r = .7 - .07 * i
        loft([(.25, 0, 0, r, r), (-.25, 0, 0, r * .95, r * .95)], m, e, ring=10, sub=1)
        prev = e
    for sg in (-1, 1):
        prim('cone', (.2, sg * .45, .85), (.14, .14, .5), (0, .2, sg * .1), M((60, 40, 28), .4), R, v=6)
    return d


def make_egg_raft(nx=12, ny=5, sc=1.0, seed=1):
    r = random.Random(seed); R = empty(); m = M((34, 29, 27), .35)
    for i in range(nx):
        for j in range(ny):
            x = (i - nx / 2) * .72 * sc + r.uniform(-.08, .08); y = (j - ny / 2) * .72 * sc + (.36 * sc if i % 2 else 0) + r.uniform(-.08, .08)
            prim('sphere', (x, y, .35 * sc), (.2 * sc, .2 * sc, .62 * sc), (r.uniform(-.1, .1), r.uniform(-.1, .1), 0), m, R, sub=2, smooth=True)
    return R


def make_flower(sc=1.0):
    R = empty()
    g = M((60, 130, 60), .6)
    loft([(0, 0, -30, .5, .5), (0, 0, -15, .6, .6), (0, 0, 0, .8, .8)], g, R, ring=8, rot=(0, 0, 0))
    petal = skin('petal', (240, 110, 150), (252, 190, 210), None, scale=10, bump=.3, rough=.6)
    for k in range(9):
        a = k * 2 * math.pi / 9
        prim('sphere', (math.cos(a) * 3.2, math.sin(a) * 3.2, .1 + .2 * (k % 2)), (3.0, 1.35, .18), (0, 0, a), petal, R, sub=2, smooth=True)
    prim('sphere', (0, 0, .35), (1.4, 1.4, .8), mat=M((255, 205, 60), .7), parent=R, sub=2, smooth=True)
    return R


def make_arm(length=120):
    R = empty()
    m = skin('human', (222, 168, 136), (222, 168, 136), None, scale=34, bump=.55, rough=.55)
    loft([(-length / 2, 0, -13, 13, 13), (0, 0, -13, 13.5, 13.5), (length / 2, 0, -13, 12, 12)], m, R, ring=36, sub=1)
    r = random.Random(3); hm = M((70, 48, 34), .6)
    for i in range(260):
        x = r.uniform(-24, 24); y = r.uniform(-9, 9); z = -13 + math.sqrt(max(1, 13.4 ** 2 - y * y))
        prim('cone', (x, y, z + .8), (.07, .07, 1.0 + r.random() * .9), (r.uniform(-.6, .6), r.uniform(-.6, .6), 0), hm, R, v=4)
    return R


def make_hand():
    R = empty()
    m = skin('hand', (224, 172, 140), (224, 172, 140), None, scale=34, bump=.5, rough=.55)
    loft([(0, 0, 0, 5.2, 1.4), (3, 0, 0, 6.2, 1.7), (7, 0, 0, 6.4, 1.5), (9.5, 0, 0, 5.8, 1.2)], m, R, ring=18)
    for y, L in ((-4.4, 8), (-1.5, 9.4), (1.5, 9.0), (4.3, 7.4)):
        loft([(9.0, y, 0, 1.35, 1.1), (9.0 + L * .5, y, 0, 1.25, 1.0), (9.0 + L, y, 0, .95, .8)], m, R, ring=10)
        prim('sphere', (9.0 + L, y, 0), (.95, .95, .8), mat=m, parent=R, sub=2, smooth=True)
    loft([(0, 0, 0, 1.5, 1.2), (3, 0, 0, 1.4, 1.1), (6.2, 0, 0, 1.0, .9)], m, R, loc=(2.0, 5.2, 0), rot=(0, 0, .85), ring=10)
    return R
