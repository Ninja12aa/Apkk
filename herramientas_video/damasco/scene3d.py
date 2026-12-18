import bpy, math, json, sys, os, random
from mathutils import Vector

WD = os.path.dirname(os.path.abspath(__file__))
FPS = 24
sc = bpy.context.scene
MATS = {}


def lin(c): return tuple((v / 255.0) ** 2.2 for v in c)


def M(col, rough=.8, emit=0.0):
    key = (col, rough, emit)
    if key in MATS: return MATS[key]
    m = bpy.data.materials.new('m%d' % len(MATS)); m.use_nodes = True
    b = m.node_tree.nodes['Principled BSDF']
    b.inputs['Base Color'].default_value = (*lin(col), 1)
    b.inputs['Roughness'].default_value = rough
    if emit > 0:
        b.inputs['Emission Color'].default_value = (*lin(col), 1)
        b.inputs['Emission Strength'].default_value = emit
    MATS[key] = m
    return m


def TM(col, scale=2.5, bump=.6, var=.35, rough=.9):
    key = ('tm', col, scale, bump)
    if key in MATS: return MATS[key]
    m = bpy.data.materials.new('tm'); m.use_nodes = True; nt = m.node_tree; b = nt.nodes['Principled BSDF']
    b.inputs['Roughness'].default_value = rough
    tc = nt.nodes.new('ShaderNodeTexCoord'); n1 = nt.nodes.new('ShaderNodeTexNoise'); n1.inputs['Scale'].default_value = scale; n1.inputs['Detail'].default_value = 8
    nt.links.new(tc.outputs['Object'], n1.inputs['Vector'])
    bp = nt.nodes.new('ShaderNodeBump'); bp.inputs['Strength'].default_value = bump; nt.links.new(n1.outputs['Fac'], bp.inputs['Height']); nt.links.new(bp.outputs['Normal'], b.inputs['Normal'])
    mx = nt.nodes.new('ShaderNodeMix'); mx.data_type = 'RGBA'; mx.blend_type = 'MULTIPLY'; mx.inputs[0].default_value = var
    mx.inputs[6].default_value = (*lin(col), 1); nt.links.new(n1.outputs['Color'], mx.inputs[7]); nt.links.new(mx.outputs[2], b.inputs['Base Color'])
    MATS[key] = m
    return m


def prim(kind, loc=(0, 0, 0), scale=(1, 1, 1), rot=(0, 0, 0), mat=None, parent=None, v=8, sub=2, smooth=False):
    if kind == 'sphere': bpy.ops.mesh.primitive_ico_sphere_add(subdivisions=sub, radius=1)
    elif kind == 'cone': bpy.ops.mesh.primitive_cone_add(vertices=v, radius1=1, radius2=0, depth=2)
    elif kind == 'cyl': bpy.ops.mesh.primitive_cylinder_add(vertices=v, radius=1, depth=2)
    elif kind == 'cube': bpy.ops.mesh.primitive_cube_add(size=2)
    elif kind == 'torus': bpy.ops.mesh.primitive_torus_add(major_radius=1, minor_radius=0.012, major_segments=48, minor_segments=8)
    o = bpy.context.active_object
    o.location = loc; o.scale = scale; o.rotation_euler = rot
    if mat: o.data.materials.append(mat)
    if smooth:
        for p in o.data.polygons: p.use_smooth = True
    if parent: o.parent = parent
    return o


def empty(loc=(0, 0, 0), parent=None, rot=(0, 0, 0)):
    o = bpy.data.objects.new('e', None)
    bpy.context.collection.objects.link(o)
    o.location = loc; o.rotation_euler = rot
    if parent: o.parent = parent
    return o


def mesh_obj(verts, faces, mat, parent=None, loc=(0, 0, 0)):
    me = bpy.data.meshes.new('mm'); me.from_pydata(verts, [], faces); me.update()
    o = bpy.data.objects.new('mo', me); bpy.context.collection.objects.link(o)
    o.data.materials.append(mat); o.location = loc
    if parent: o.parent = parent
    return o


def hide(o, h=True):
    o.hide_render = h; o.hide_viewport = h


# ---------------------------------------------------------------- IK legs
def ik(L1, L2, hip, foot):
    dx, dz = foot[0] - hip[0], foot[1] - hip[1]
    d = min(math.hypot(dx, dz), L1 + L2 - 1e-3); a = math.atan2(dz, dx)
    k = math.acos(max(-1, min(1, (L1 * L1 + d * d - L2 * L2) / (2 * L1 * d))))
    t1 = a + k
    kx = hip[0] + L1 * math.cos(t1); kz = hip[1] + L1 * math.sin(t1)
    fx = hip[0] + d * math.cos(a); fz = hip[1] + d * math.sin(a)
    phi1 = math.atan2(kx - hip[0], -(kz - hip[1]))
    phi2 = math.atan2(fx - kx, -(fz - kz))
    return -phi1, phi1 - phi2


def gait(p, SL, lift):
    p %= 1
    if p < .5: return SL / 2 - SL * (p / .5), 0.0
    u = (p - .5) / .5
    return -SL / 2 + SL * u, lift * math.sin(math.pi * u)


class Leg:
    def __init__(s, parent, pos, L1, L2, w, mat, foot=0.5, fmat=None):
        s.L1, s.L2, s.hz = L1, L2, pos[2]
        s.hip = empty(pos, parent)
        prim('sphere', (0, 0, -L1 / 2), (w, w, L1 / 2 + w * .5), mat=mat, parent=s.hip)
        s.knee = empty((0, 0, -L1), s.hip)
        prim('sphere', (0, 0, -L2 / 2), (w * .85, w * .85, L2 / 2 + w * .4), mat=mat, parent=s.knee)
        s.ank = empty((0, 0, -L2), s.knee)
        prim('sphere', (foot * .4, 0, w * .35), (foot * .7, w * 1.05, w * .55), mat=fmat or mat, parent=s.ank)
        for k in (-1, 0, 1):
            prim('cone', (foot * 1.0, k * w * .45, w * .3), (w * .22, w * .22, w * .5), (0, math.pi / 2, 0), M((240, 236, 220)), s.ank, v=5)

    def pose(s, p, SL, lift, scale=1.0):
        fx, fz = gait(p, SL, lift)
        t1, t2 = ik(s.L1, s.L2, (0, s.hz), (fx, fz))
        s.hip.rotation_euler = (0, t1, 0); s.knee.rotation_euler = (0, t2, 0)
        s.ank.rotation_euler = (0, -(t1 + t2), 0)


def walk_phase(t, v, SL, S): return t * v / (2 * SL * S) if v > 0 else 0.0


# ---------------------------------------------------------------- dinos
class Dino: pass


def make_biped(col=(118, 150, 74), dark=(84, 108, 52), belly=(216, 206, 142), S=1.0, slim=1.0, hs=1.0, hz=2.2, arms=0.35, tail=1.0, snout=0.0):
    d = Dino(); R = empty(); d.R = R; d.S = S; R.scale = (S, S, S); d.hz = hz
    mb, md, mbl = M(col), M(dark), M(belly)
    d.SL = hz * 1.0
    prim('sphere', (0.3, 0, hz + 0.35), (1.9, 1.05 * slim, 1.15), mat=mb, parent=R, sub=3)
    prim('sphere', (0.4, 0, hz + 0.0), (1.55, .86 * slim, .75), mat=mbl, parent=R, sub=2)
    for i in range(6):  # back spikes
        prim('cone', (-0.9 + i * 0.35, 0, hz + 1.42 - abs(i - 2.5) * 0.04), (0.16, 0.12, 0.34), (0, 0, 0), md, R, v=4)
    N = empty((1.5, 0, hz + 0.9), R, (0, -0.6, 0)); d.N = N
    prim('sphere', (0.45, 0, 0), (.95, .58 * slim, .62), mat=mb, parent=N)
    Hd = empty((0.95, 0, 0.1), N, (0, 0.55, 0)); d.Hd = Hd
    prim('sphere', (0.5 * hs, 0, 0.05), (1.0 * hs + snout, .62 * slim * hs, .55 * hs), mat=mb, parent=Hd, sub=3)
    prim('sphere', (1.15 * hs + snout * .7, 0, -0.02), (.7 * hs + snout, .46 * slim * hs, .36 * hs), mat=mb, parent=Hd)
    for sgn in (-1, 1):
        prim('sphere', (0.62 * hs, sgn * .5 * slim * hs, .34 * hs), (.16 * hs, .1 * hs, .16 * hs), mat=M((255, 232, 90)), parent=Hd, sub=1)
        prim('sphere', (0.66 * hs, sgn * .56 * slim * hs, .35 * hs), (.08 * hs, .06 * hs, .1 * hs), mat=M((15, 15, 15)), parent=Hd, sub=1)
        for i in range(5):
            prim('cone', ((0.55 + i * .22) * hs + snout * .5, sgn * .34 * slim * hs, -.3 * hs), (.05 * hs, .05 * hs, .13 * hs), (0, math.pi, 0), M((250, 248, 235)), Hd, v=4)
    J = empty((0.25 * hs, 0, -0.22 * hs), Hd); d.J = J
    prim('sphere', (0.65 * hs + snout * .5, 0, -.06 * hs), (.85 * hs + snout * .7, .42 * slim * hs, .15 * hs), mat=mbl, parent=J)
    prim('sphere', (0.65 * hs + snout * .5, 0, .04 * hs), (.78 * hs + snout * .7, .34 * slim * hs, .06 * hs), mat=M((160, 40, 55)), parent=J, sub=1)
    for sgn in (-1, 1):
        a = empty((1.15, sgn * .62 * slim, hz + .35), R, (0, 0.5, 0)); d.arm = a
        prim('sphere', (0, 0, -0.3), (.14, .14, .4 * arms / .35), mat=md, parent=a, sub=1)
    d.tail = []; prev = R; off = (-1.5, 0, hz + 0.3)
    nseg = 7
    for i in range(nseg):
        e = empty(off if i == 0 else (-0.85 * tail, 0, -0.02), prev); d.tail.append(e)
        tp = 1 - i / (nseg + 1)
        prim('sphere', (-0.42 * tail, 0, 0), (0.85 * tail + .2 * tp, .78 * tp * slim + .12, .72 * tp + .12), mat=mb, parent=e)
        prev = e
    r = hz * 0.62
    d.legs = [Leg(R, (0, sgn * .62 * slim + (0.0), hz), r, r, .38 * (0.9 if slim < 1 else 1) if S > 0.8 else .3, mb if sgn > 0 else md, foot=.7)
              for sgn in (1, -1)]
    return d


def pose_biped(d, t, v, off=0.0, roar=0.0, sway=1.0):
    p = walk_phase(t, v, d.SL, d.S) + off
    d.legs[0].pose(p, d.SL, d.hz * .22); d.legs[1].pose(p + .5, d.SL, d.hz * .22)
    for i, e in enumerate(d.tail): e.rotation_euler = (0, 0, 0.13 * sway * math.sin(t * 2.4 - i * .55) + (0.05 if i == 0 else 0))
    d.N.rotation_euler = (0, -0.6 + 0.04 * math.sin(t * 2.4 * 2), 0.05 * math.sin(t * 2.2))
    d.J.rotation_euler = (0, 0.75 * roar, 0)
    d.Hd.rotation_euler = (0, 0.55 - 0.3 * roar, 0)
    d.R.location.z = (0.07 * d.S * math.sin(p * 4 * math.pi)) if v > 0 else 0.03 * d.S * math.sin(t * 2)


def make_quad(kind, S=1.0):
    d = Dino(); R = empty(); d.R = R; d.S = S; R.scale = (S, S, S)
    if kind == 'brachio':
        col, dark, belly = (96, 150, 120), (64, 108, 86), (200, 214, 160)
        mb, md, mbl = M(col), M(dark), M(belly)
        hz = 3.0; d.hz = hz; d.SL = 1.9
        prim('sphere', (0, 0, hz + .6), (2.7, 1.35, 1.4), mat=mb, parent=R, sub=3)
        prim('sphere', (0, 0, hz + .15), (2.2, 1.0, .9), mat=mbl, parent=R)
        for i in range(7): prim('cone', (-1.6 + i * .55, 0, hz + 1.9), (.22, .15, .4), mat=md, parent=R, v=4)
        d.neck = []; prev = R
        for i in range(8):
            e = empty((2.2, 0, hz + 1.2) if i == 0 else (.8, 0, 0), prev, (0, -.32 if i == 0 else -.1, 0)); d.neck.append(e)
            tp = 1 - i / 10
            prim('sphere', (.4, 0, 0), (.62 + .5 * tp, .4 + .5 * tp, .4 + .5 * tp), mat=mb, parent=e)
            prev = e
        hd = empty((.75, 0, 0), prev, (0, .75, 0)); d.hd = hd
        prim('sphere', (.35, 0, 0), (.75, .42, .38), mat=mb, parent=hd)
        for sgn in (-1, 1):
            prim('sphere', (.28, sgn * .34, .22), (.13, .08, .13), mat=M((255, 255, 255)), parent=hd, sub=1)
            prim('sphere', (.31, sgn * .39, .23), (.07, .05, .08), mat=M((15, 15, 15)), parent=hd, sub=1)
        d.tail = []; prev = R
        for i in range(9):
            e = empty((-2.5, 0, hz + .7) if i == 0 else (-.95, 0, 0), prev, (0, 0.05 if i == 0 else -0.015, 0)); d.tail.append(e)
            tp = 1 - i / 10
            prim('sphere', (-.45, 0, 0), (1.0 + 1.0 * tp, .15 + .95 * tp, .15 + .95 * tp), mat=mb, parent=e)
            prev = e
        L = 1.7
        d.legs = [Leg(R, (x, y, hz), L, L, .62, mb if y > 0 else md, foot=.7) for (x, y) in [(1.5, .95), (-1.5, .95), (1.5, -.95), (-1.5, -.95)]]
    else:  # trike
        col, dark, belly = (150, 124, 92), (106, 86, 62), (224, 205, 160)
        mb, md, mbl = M(col), M(dark), M(belly)
        hz = 1.35; d.hz = hz; d.SL = 1.1
        prim('sphere', (0, 0, hz + .4), (2.0, 1.15, 1.05), mat=mb, parent=R, sub=3)
        prim('sphere', (0, 0, hz + .0), (1.7, .95, .7), mat=mbl, parent=R)
        d.tail = []; prev = R
        for i in range(5):
            e = empty((-1.9, 0, hz + .3) if i == 0 else (-.7, 0, 0), prev); d.tail.append(e)
            tp = 1 - i / 6
            prim('sphere', (-.35, 0, 0), (.75 + .3 * tp, .55 * tp + .12, .5 * tp + .12), mat=mb, parent=e)
            prev = e
        hd = empty((2.0, 0, hz + .35), R); d.hd = hd
        prim('sphere', (.5, 0, 0), (1.0, .62, .55), mat=mb, parent=hd, sub=3)
        prim('sphere', (1.3, 0, -.1), (.6, .36, .34), mat=M((235, 205, 120)), parent=hd)
        prim('cone', (1.65, 0, .1), (.14, .14, .4), (0, math.pi / 2 - .2, 0), M((250, 245, 225)), hd, v=6)
        for sgn in (-1, 1):
            prim('cone', (.95, sgn * .38, .62), (.15, .15, .75), (sgn * .1, math.pi / 2 - .7, 0), M((250, 245, 225)), hd, v=6)
            prim('sphere', (.62, sgn * .53, .22), (.14, .09, .14), mat=M((255, 255, 255)), parent=hd, sub=1)
            prim('sphere', (.66, sgn * .58, .23), (.07, .05, .08), mat=M((15, 15, 15)), parent=hd, sub=1)
        fr = empty((0.3, 0, .55), hd, (0, -.35, 0))
        prim('sphere', (0, 0, 0), (.14, 1.5, 1.35), mat=M((205, 100, 80)), parent=fr, sub=3)
        prim('sphere', (.12, 0, 0), (.1, 1.12, 1.0), mat=M((236, 170, 105)), parent=fr, sub=3)
        for i in range(9):
            a = -math.pi / 2 + i * math.pi / 8 + .0
            prim('cone', (0, math.cos(a + math.pi / 2 - math.pi / 2) * -1.45 * math.cos(a) * 0 + math.sin(a) * 1.5 * -1 * 0 + (i - 4) * .36, 1.2 * math.cos((i - 4) * .38) - .05), (.12, .12, .22), (0, 0, 0), M((250, 222, 140)), fr, v=5)
        L = .8
        d.legs = [Leg(R, (x, y, hz), L, L, .42, mb if y > 0 else md, foot=.5) for (x, y) in [(1.1, .75), (-1.2, .75), (1.1, -.75), (-1.2, -.75)]]
    d.kind = kind
    return d


def pose_quad(d, t, v, off=0.0):
    p = walk_phase(t, v, d.SL, d.S) + off
    ph = [p, p + .5, p + .5, p]
    for lg, q in zip(d.legs, ph): lg.pose(q, d.SL, d.hz * .12)
    for i, e in enumerate(d.tail): e.rotation_euler = (0, e.rotation_euler[1], 0.1 * math.sin(t * 1.6 - i * .5))
    if d.kind == 'brachio':
        for i, e in enumerate(d.neck): e.rotation_euler = (0, (-.32 if i == 0 else -.1) + .04 * math.sin(t * 1.4 - i * .5), 0.05 * math.sin(t * 1.1 - i * .4))
        d.R.location.z = .05 * d.S * math.sin(p * 2 * math.pi)
    else:
        d.hd.rotation_euler = (0, .05 * math.sin(t * 2), .05 * math.sin(t * 1.5))
        d.R.location.z = .04 * d.S * math.sin(p * 4 * math.pi) if v > 0 else 0


def make_ptero(S=1.0):
    d = Dino(); R = empty(); d.R = R; R.scale = (S, S, S)
    mb, md, mw = M((200, 120, 90)), M((140, 74, 60)), M((232, 150, 100), rough=.9)
    prim('sphere', (0, 0, 0), (1.0, .45, .4), mat=mb, parent=R, sub=3)
    prim('cone', (1.9, 0, .05), (.28, .28, 1.0), (0, math.pi / 2, 0), M((235, 190, 120)), R, v=6)
    prim('sphere', (1.1, 0, .12), (.5, .3, .3), mat=mb, parent=R)
    prim('cone', (.7, 0, .55), (.12, .12, .7), (0, math.pi / 2 + .9, 0), M((230, 80, 70)), R, v=4)
    for sgn in (-1, 1):
        prim('sphere', (1.2, sgn * .26, .2), (.1, .06, .1), mat=M((255, 255, 255)), parent=R, sub=1)
        prim('sphere', (1.24, sgn * .3, .2), (.05, .04, .06), mat=M((15, 15, 15)), parent=R, sub=1)
    d.w = []
    for sgn in (1, -1):
        inner = empty((0.3, sgn * .35, .1), R)
        mesh_obj([(.5, 0, 0), (-.9, 0, 0), (-1.3, sgn * 2.6, -.1), (.2, sgn * 2.6, .2)], [(0, 1, 2, 3)] if sgn > 0 else [(3, 2, 1, 0)], mw, inner)
        prim('cyl', (-.1, sgn * 1.3, .05), (.07, .07, 1.35), (math.pi / 2, 0, 0), md, inner, v=5)
        outer = empty((0, sgn * 2.6, 0.05), inner)
        mesh_obj([(.2, 0, .15), (-1.3, 0, -.1), (-1.2, sgn * 3.0, -.15), (-.5, sgn * 3.8, -.2)], [(0, 1, 2, 3)] if sgn > 0 else [(3, 2, 1, 0)], mw, outer)
        d.w.append((inner, outer, sgn))
    return d


def pose_ptero(d, t, rate=1.6, off=0.0):
    a = math.sin(2 * math.pi * rate * t + off)
    for inner, outer, sgn in d.w:
        inner.rotation_euler = (sgn * (-0.1 + 0.62 * a) * -1, 0, 0)
        outer.rotation_euler = (sgn * (0.35 * math.sin(2 * math.pi * rate * t + off - 1.0)) * -1, 0, 0)
    d.R.location.z += 0  # base set externally


def make_chicken(S=1.0):
    d = Dino(); R = empty(); d.R = R; R.scale = (S, S, S); d.S = S
    white, red, org = M((250, 246, 236)), M((222, 52, 56)), M((250, 170, 40))
    prim('sphere', (0, 0, 1.0), (.95, .65, .8), mat=white, parent=R, sub=3)
    d.head = empty((.75, 0, 1.55), R)
    prim('sphere', (.15, 0, .35), (.4, .34, .42), mat=white, parent=d.head, sub=3)
    prim('sphere', (.1, 0, .0), (.32, .3, .5), mat=white, parent=d.head)
    for i, (x, z) in enumerate([(.05, .85), (.2, .93), (.35, .82)]):
        prim('sphere', (x, 0, z), (.12, .08, .15), mat=red, parent=d.head, sub=1)
    prim('cone', (.62, 0, .32), (.12, .12, .3), (0, math.pi / 2, 0), org, d.head, v=4)
    prim('sphere', (.52, 0, .0), (.1, .08, .17), mat=red, parent=d.head, sub=1)
    for sgn in (-1, 1):
        prim('sphere', (.35, sgn * .26, .45), (.07, .05, .07), mat=M((15, 15, 15)), parent=d.head, sub=1)
        prim('sphere', (-.05, sgn * .62, 1.0), (.5, .14, .4), (0, 0, 0), M((236, 230, 218)), R, sub=2)
    for k, (z, ang) in enumerate([(1.6, .3), (1.35, 0.0), (1.1, -.3)]):
        prim('sphere', (-1.1, 0, z), (.55, .12, .15), (0, ang, 0), M((176, 90, 60)) if k != 1 else M((210, 120, 70)), R)
    d.legs = [Leg(R, (0, sgn * .3, .5), .27, .27, .07, org, foot=.3) for sgn in (1, -1)]
    d.SL = .35
    return d


def pose_chicken(d, t, v=0, off=0.0, peck=True):
    p = walk_phase(t, v, d.SL, d.S) + off
    d.legs[0].pose(p, d.SL, .1); d.legs[1].pose(p + .5, d.SL, .1)
    d.head.rotation_euler = (0, 0.35 * (math.sin(t * 5) ** 4 if peck else 0), 0)
    d.R.location.z = .03 * d.S * abs(math.sin(p * 2 * math.pi)) if v > 0 else 0


# ---------------------------------------------------------------- environment
def world(zen, hor, strength=1.0, mid=None):
    w = bpy.data.worlds.new('w'); sc.world = w; w.use_nodes = True
    nt = w.node_tree; nt.nodes.clear()
    tc = nt.nodes.new('ShaderNodeTexCoord'); sp = nt.nodes.new('ShaderNodeSeparateXYZ')
    mr = nt.nodes.new('ShaderNodeMapRange'); mr.inputs['From Min'].default_value = -0.05; mr.inputs['From Max'].default_value = 0.8
    cr = nt.nodes.new('ShaderNodeValToRGB'); bg = nt.nodes.new('ShaderNodeBackground'); out = nt.nodes.new('ShaderNodeOutputWorld')
    nt.links.new(tc.outputs['Generated'], sp.inputs[0]); nt.links.new(sp.outputs['Z'], mr.inputs[0])
    nt.links.new(mr.outputs[0], cr.inputs[0]); nt.links.new(cr.outputs[0], bg.inputs[0]); nt.links.new(bg.outputs[0], out.inputs[0])
    e = cr.color_ramp.elements; e[0].position = 0.0; e[1].position = 1.0
    e[0].color = (*lin(hor), 1); e[1].color = (*lin(zen), 1)
    bg.inputs['Strength'].default_value = strength
    return dict(bg=bg, ramp=cr.color_ramp)


def sky_set(wd, zen, hor, strength=None):
    wd['ramp'].elements[0].color = (*lin(hor), 1); wd['ramp'].elements[1].color = (*lin(zen), 1)
    if strength is not None: wd['bg'].inputs['Strength'].default_value = strength


def sun(direction, color, energy, angle=0.08):
    l = bpy.data.lights.new('sun', 'SUN'); l.energy = energy; l.color = [c / 255 for c in color]; l.angle = angle
    o = bpy.data.objects.new('sun', l); bpy.context.collection.objects.link(o)
    o.rotation_euler = Vector(direction).to_track_quat('-Z', 'Y').to_euler()
    return o


def ground(c1, c2, size=1200, scale=0.12):
    bpy.ops.mesh.primitive_plane_add(size=size); o = bpy.context.active_object
    m = bpy.data.materials.new('g'); m.use_nodes = True; nt = m.node_tree
    b = nt.nodes['Principled BSDF']; b.inputs['Roughness'].default_value = .95
    tc = nt.nodes.new('ShaderNodeTexCoord'); mp = nt.nodes.new('ShaderNodeMapping'); ck = nt.nodes.new('ShaderNodeTexChecker')
    mp.inputs['Scale'].default_value = (scale, scale, scale)
    ck.inputs['Color1'].default_value = (*lin(c1), 1); ck.inputs['Color2'].default_value = (*lin(c2), 1); ck.inputs['Scale'].default_value = 1.0
    nt.links.new(tc.outputs['Object'], mp.inputs[0]); nt.links.new(mp.outputs[0], ck.inputs['Vector'])
    n1 = nt.nodes.new('ShaderNodeTexNoise'); n1.inputs['Scale'].default_value = 1.4; n1.inputs['Detail'].default_value = 10
    nt.links.new(tc.outputs['Object'], n1.inputs['Vector'])
    bp = nt.nodes.new('ShaderNodeBump'); bp.inputs['Strength'].default_value = .5; bp.inputs['Distance'].default_value = .3
    nt.links.new(n1.outputs['Fac'], bp.inputs['Height']); nt.links.new(bp.outputs['Normal'], b.inputs['Normal'])
    mx = nt.nodes.new('ShaderNodeMix'); mx.data_type = 'RGBA'; mx.blend_type = 'MULTIPLY'; mx.inputs[0].default_value = .45
    nt.links.new(ck.outputs['Color'], mx.inputs[6]); nt.links.new(n1.outputs['Color'], mx.inputs[7]); nt.links.new(mx.outputs[2], b.inputs['Base Color'])
    o.data.materials.append(m)
    return o


def mountains(n, xr, yr, col, seed, hmin=12, hmax=40, snow=None):
    r = random.Random(seed)
    for i in range(n):
        x = r.uniform(*xr); y = r.uniform(*yr); h = r.uniform(hmin, hmax); w = h * r.uniform(.9, 1.6)
        prim('cone', (x, y, h / 2 - 1), (w, w * .8, h / 2 + 1), (0, 0, r.random() * 6), TM(col, .35, 1.2, .5), v=7)
        if snow: prim('cone', (x, y, h * .87 - 1), (w * .26, w * .21, h * .14), (0, 0, 0), M(snow), v=6)


def palm_tree(x, y, h, col=(40, 120, 60), trunk=(112, 82, 52), lean=0.15, seed=0):
    r = random.Random(seed); R = empty((x, y, 0), None, (0, 0, r.random() * 6))
    prim('cone', (0, 0, h / 2), (h * .05, h * .05, h / 2), (0, lean, 0), M(trunk), R, v=6).rotation_euler = (0, lean, 0)
    top = (math.sin(lean) * h * .5, 0, h * .98)
    for k in range(7):
        a = k * 2 * math.pi / 7
        prim('sphere', (top[0] + math.cos(a) * h * .22, math.sin(a) * h * .22, top[2] - h * .04), (h * .26, h * .045, h * .02), (0, .35, a), M(col), R)
    return R


def scatter(kind, n, xr, yr, seed, col, size=(.5, 1.4), avoid=None):
    r = random.Random(seed)
    for i in range(n):
        x = r.uniform(*xr); y = r.uniform(*yr)
        if avoid and abs(y) < avoid and True: continue
        s = r.uniform(*size)
        if kind == 'rock': prim('sphere', (x, y, s * .3), (s, s * .8, s * .6), (0, 0, r.random() * 6), TM(col, 3, 1.4, .5), sub=2)
        elif kind == 'tuft':
            for k in range(3): prim('cone', (x + k * .15, y, s * .5), (.06, .06, s * .6), (0, (k - 1) * .3, 0), M(col), v=4)
        elif kind == 'cactus':
            prim('cyl', (x, y, s), (.18 * s, .18 * s, s), mat=M(col), v=6)
            prim('cyl', (x + .3 * s, y, s * 1.1), (.1 * s, .1 * s, .35 * s), mat=M(col), v=6)
        elif kind == 'dune': prim('sphere', (x, y, -s * .25), (s * 4, s * 3, s), (0, 0, r.random() * 3), M(col, 1), sub=2)
        elif kind == 'fern':
            for k in range(6): prim('sphere', (x + math.cos(k) * s * .5, y + math.sin(k) * s * .5, s * .4), (s * .6, s * .09, s * .06), (0, -.5, k), M(col), sub=1)


def clouds(n, xr, yr, zr, seed, col=(255, 255, 255)):
    r = random.Random(seed); out = []
    for i in range(n):
        C = empty((r.uniform(*xr), r.uniform(*yr), r.uniform(*zr)))
        s = r.uniform(.8, 1.5)
        for dx, dz, k in [(0, 0, 4), (4, .5, 3.2), (-4, .2, 3), (1.5, 1.6, 3), (-1.5, 1.4, 2.6)]:
            prim('sphere', (dx * s, 0, dz * s), (k * s, k * .7 * s, k * .55 * s), mat=M(col, 1), parent=C)
        out.append(C)
    return out


def stars3d(n, seed, r_=500):
    r = random.Random(seed); m = M((255, 255, 255), 1, 12)
    for i in range(n):
        th = r.uniform(0, 2 * math.pi); ph = r.uniform(.08, 1.2)
        prim('sphere', (r_ * math.cos(th) * math.cos(ph), r_ * math.sin(th) * math.cos(ph) + 100, r_ * math.sin(ph)), (.9, .9, .9), mat=m, sub=1)


def camera(lens=26):
    c = bpy.data.cameras.new('cam'); c.lens = lens
    o = bpy.data.objects.new('cam', c); bpy.context.collection.objects.link(o); sc.camera = o
    return o


def aim(cam, loc, target, roll=0.0):
    cam.location = loc
    cam.rotation_euler = (Vector(target) - Vector(loc)).to_track_quat('-Z', 'Y').to_euler()


def setup_render(scale):
    sc.render.engine = 'CYCLES'; sc.cycles.device = 'CPU'
    sc.render.resolution_x = 1080; sc.render.resolution_y = 1920; sc.render.resolution_percentage = scale
    sc.cycles.samples = int(os.environ.get('SAMPLES', 20)); sc.cycles.use_denoising = True
    try: sc.cycles.denoiser = 'OPENIMAGEDENOISE'
    except Exception: pass
    sc.cycles.max_bounces = 3; sc.cycles.diffuse_bounces = 2; sc.cycles.glossy_bounces = 1
    sc.cycles.transmission_bounces = 0; sc.cycles.volume_bounces = 0
    sc.view_settings.view_transform = 'Standard'
    sc.render.image_settings.file_format = 'PNG'; sc.render.image_settings.color_mode = 'RGB'
    sc.render.threads_mode = 'FIXED'; sc.render.threads = int(os.environ.get('THREADS', 1))
    sc.cycles.use_adaptive_sampling = True
    sc.display_settings.display_device = 'sRGB'


def clear():
    bpy.ops.wm.read_factory_settings(use_empty=True)
    global sc; sc = bpy.context.scene; MATS.clear()
