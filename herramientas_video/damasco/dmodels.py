import math, random, bpy
from mathutils import Vector
import scene3d as S
from scene3d import M, prim, hide, lin, TM

def ease(t): t = max(0, min(1, t)); return t * t * (3 - 2 * t)
def lerp(a, b, t): return a + (b - a) * t
def clamp(x, a=0, b=1): return max(a, min(b, x))

def area(loc, target, energy, col, size=6, shape='DISK'):
    l = bpy.data.lights.new('a', 'AREA'); l.energy = energy; l.color = [c / 255 for c in col]; l.size = size; l.shape = shape
    o = bpy.data.objects.new('a', l); bpy.context.collection.objects.link(o); o.location = loc
    o.rotation_euler = (Vector(target) - Vector(loc)).to_track_quat('-Z', 'Y').to_euler()
    return o

def focus(cam, target, f=2.8):
    d = cam.data; d.dof.use_dof = True; d.dof.aperture_fstop = f
    d.dof.focus_distance = (Vector(target) - cam.location).length

def glow(col, alpha=.15, em=1.0):
    m = bpy.data.materials.new('gl'); m.use_nodes = True; b = m.node_tree.nodes['Principled BSDF']
    b.inputs['Base Color'].default_value = (*lin(col), 1); b.inputs['Alpha'].default_value = alpha
    b.inputs['Emission Color'].default_value = (*lin(col), 1); b.inputs['Emission Strength'].default_value = em
    return m

def metal(col, rough=.35, name='mt'):
    m = bpy.data.materials.new(name); m.use_nodes = True; b = m.node_tree.nodes['Principled BSDF']
    b.inputs['Base Color'].default_value = (*lin(col), 1); b.inputs['Metallic'].default_value = 1.0; b.inputs['Roughness'].default_value = rough
    return m

HOT = [(40, 10, 5), (160, 25, 5), (255, 80, 10), (255, 160, 40), (255, 215, 110)]
def hot_color(h):
    """h 0..1 -> color de acero al rojo (0 = frío)"""
    x = clamp(h) * (len(HOT) - 1); i = min(int(x), len(HOT) - 2); f = x - i
    return tuple(lerp(HOT[i][k], HOT[i + 1][k], f) for k in range(3))
def set_heat(ctrl, h, k=3.6):
    b = ctrl['b']; h = clamp(h)
    if h < .02:
        b.inputs['Emission Strength'].default_value = 0; return
    b.inputs['Emission Color'].default_value = (*lin(hot_color(h)), 1)
    b.inputs['Emission Strength'].default_value = k * h ** 1.7

def pattern_steel(name='dam', rough=.28, scale=14, dist=7):
    """Acero damasco: bandas onduladas. ctrl: front (barrido), level (0..1 nivel del dibujo), b (BSDF)."""
    m = bpy.data.materials.new(name); m.use_nodes = True; nt = m.node_tree; b = nt.nodes['Principled BSDF']
    b.inputs['Metallic'].default_value = 1.0; b.inputs['Roughness'].default_value = rough
    tc = nt.nodes.new('ShaderNodeTexCoord'); sep = nt.nodes.new('ShaderNodeSeparateXYZ')
    nt.links.new(tc.outputs['Object'], sep.inputs[0])
    wv = nt.nodes.new('ShaderNodeTexWave'); wv.wave_type = 'BANDS'; wv.bands_direction = 'Y'; wv.wave_profile = 'SIN'
    wv.inputs['Scale'].default_value = scale; wv.inputs['Distortion'].default_value = dist; wv.inputs['Detail'].default_value = 3; wv.inputs['Detail Scale'].default_value = 1.6; wv.inputs['Detail Roughness'].default_value = .6
    nt.links.new(tc.outputs['Object'], wv.inputs['Vector'])
    # variación extra con ruido para vetas finas
    nz = nt.nodes.new('ShaderNodeTexNoise'); nz.inputs['Scale'].default_value = 5; nz.inputs['Detail'].default_value = 6
    nt.links.new(tc.outputs['Object'], nz.inputs['Vector'])
    ad = nt.nodes.new('ShaderNodeMath'); ad.operation = 'ADD'; nt.links.new(wv.outputs['Fac'], ad.inputs[0]); nt.links.new(nz.outputs['Fac'], ad.inputs[1])
    mu = nt.nodes.new('ShaderNodeMath'); mu.operation = 'MULTIPLY'; mu.inputs[1].default_value = .5; nt.links.new(ad.outputs[0], mu.inputs[0])
    cr = nt.nodes.new('ShaderNodeValToRGB'); e = cr.color_ramp.elements
    e[0].position = .42; e[0].color = (*lin((22, 24, 30)), 1); e[1].position = .60; e[1].color = (*lin((190, 196, 206)), 1)
    nt.links.new(mu.outputs[0], cr.inputs[0])
    # factor de revelado barrido: clamp((front - x) * 5) * level
    fr = nt.nodes.new('ShaderNodeValue'); fr.outputs[0].default_value = 99
    sb = nt.nodes.new('ShaderNodeMath'); sb.operation = 'SUBTRACT'; nt.links.new(fr.outputs[0], sb.inputs[0]); nt.links.new(sep.outputs['X'], sb.inputs[1])
    m5 = nt.nodes.new('ShaderNodeMath'); m5.operation = 'MULTIPLY'; m5.inputs[1].default_value = 5; m5.use_clamp = True; nt.links.new(sb.outputs[0], m5.inputs[0])
    lv = nt.nodes.new('ShaderNodeValue'); lv.outputs[0].default_value = 1.0
    mlv = nt.nodes.new('ShaderNodeMath'); mlv.operation = 'MULTIPLY'; nt.links.new(m5.outputs[0], mlv.inputs[0]); nt.links.new(lv.outputs[0], mlv.inputs[1])
    mx = nt.nodes.new('ShaderNodeMix'); mx.data_type = 'RGBA'
    nt.links.new(mlv.outputs[0], mx.inputs[0]); mx.inputs[6].default_value = (*lin((150, 156, 164)), 1); nt.links.new(cr.outputs['Color'], mx.inputs[7])
    nt.links.new(mx.outputs[2], b.inputs['Base Color'])
    # rugosidad: el ácido deja las bandas oscuras más rugosas
    rr = nt.nodes.new('ShaderNodeMapRange'); rr.inputs['To Min'].default_value = rough; rr.inputs['To Max'].default_value = rough + .35
    nt.links.new(mlv.outputs[0], rr.inputs[0]); nt.links.new(rr.outputs[0], b.inputs['Roughness'])
    return m, dict(b=b, front=fr.outputs[0], level=lv.outputs[0])

def stripe_steel(name='str'):
    """Barra de capas (franjas por coordenada Generated Z). ctrl: n (nº de capas), k (brillo emisivo), b."""
    m = bpy.data.materials.new(name); m.use_nodes = True; nt = m.node_tree; b = nt.nodes['Principled BSDF']
    b.inputs['Metallic'].default_value = 1.0; b.inputs['Roughness'].default_value = .38
    tc = nt.nodes.new('ShaderNodeTexCoord'); sep = nt.nodes.new('ShaderNodeSeparateXYZ'); nt.links.new(tc.outputs['Generated'], sep.inputs[0])
    nn = nt.nodes.new('ShaderNodeValue'); nn.outputs[0].default_value = 4
    ml = nt.nodes.new('ShaderNodeMath'); ml.operation = 'MULTIPLY'; nt.links.new(sep.outputs['Z'], ml.inputs[0]); nt.links.new(nn.outputs[0], ml.inputs[1])
    fr = nt.nodes.new('ShaderNodeMath'); fr.operation = 'FRACT'; nt.links.new(ml.outputs[0], fr.inputs[0])
    gt = nt.nodes.new('ShaderNodeMath'); gt.operation = 'GREATER_THAN'; gt.inputs[1].default_value = .5; nt.links.new(fr.outputs[0], gt.inputs[0])
    mx = nt.nodes.new('ShaderNodeMix'); mx.data_type = 'RGBA'; nt.links.new(gt.outputs[0], mx.inputs[0])
    mx.inputs[6].default_value = (*lin((52, 55, 62)), 1); mx.inputs[7].default_value = (*lin((205, 211, 222)), 1)
    nt.links.new(mx.outputs[2], b.inputs['Base Color'])
    st = nt.nodes.new('ShaderNodeMath'); st.operation = 'MULTIPLY_ADD'; st.inputs[1].default_value = .65; st.inputs[2].default_value = .35
    nt.links.new(gt.outputs[0], st.inputs[0])
    kk = nt.nodes.new('ShaderNodeValue'); kk.outputs[0].default_value = 0.0
    es = nt.nodes.new('ShaderNodeMath'); es.operation = 'MULTIPLY'; nt.links.new(st.outputs[0], es.inputs[0]); nt.links.new(kk.outputs[0], es.inputs[1])
    nt.links.new(es.outputs[0], b.inputs['Emission Strength'])
    return m, dict(b=b, n=nn.outputs[0], k=kk.outputs[0], stripe=True)

def set_heat_stripe(ctrl, h, k=4.0):
    h = clamp(h)
    ctrl['b'].inputs['Emission Color'].default_value = (*lin(hot_color(max(h, .05))), 1)
    ctrl['k'].default_value = 0.0 if h < .02 else k * h ** 1.5

def rust_steel(name='rust'):
    m = bpy.data.materials.new(name); m.use_nodes = True; nt = m.node_tree; b = nt.nodes['Principled BSDF']
    b.inputs['Metallic'].default_value = .55; b.inputs['Roughness'].default_value = .75
    tc = nt.nodes.new('ShaderNodeTexCoord'); nz = nt.nodes.new('ShaderNodeTexNoise'); nz.inputs['Scale'].default_value = 9; nz.inputs['Detail'].default_value = 10
    nt.links.new(tc.outputs['Object'], nz.inputs['Vector'])
    cr = nt.nodes.new('ShaderNodeValToRGB'); e = cr.color_ramp.elements
    e[0].position = .38; e[0].color = (*lin((36, 26, 22)), 1); e[1].position = .62; e[1].color = (*lin((96, 52, 28)), 1)
    nt.links.new(nz.outputs['Fac'], cr.inputs[0]); nt.links.new(cr.outputs['Color'], b.inputs['Base Color'])
    bp = nt.nodes.new('ShaderNodeBump'); bp.inputs['Strength'].default_value = .8; nt.links.new(nz.outputs['Fac'], bp.inputs['Height']); nt.links.new(bp.outputs['Normal'], b.inputs['Normal'])
    return m

def smooth_by_angle(o, ang=.6):
    bpy.context.view_layer.objects.active = o
    for ob in bpy.context.selected_objects: ob.select_set(False)
    o.select_set(True)
    try: bpy.ops.object.shade_smooth_by_angle(angle=ang)
    except Exception:
        for p in o.data.polygons: p.use_smooth = True

def blade_obj(L=1.5, w0=.065, t0=.011, mat=None, curve=0.0):
    """Hoja a lo largo de +X (base en x=0). Sección hexagonal aplanada, punta afilada."""
    N = 60; verts = []; faces = []
    for i in range(N + 1):
        u = i / N; x = u * L
        wf = 1 - .22 * u
        if u > .86: wf *= max(0.0, (1 - u) / .14) ** .8
        tf = 1 - .35 * u
        if u > .90: tf *= max(0.0, (1 - u) / .10)
        w = w0 * wf; t = t0 * tf
        yo = curve * u * u * L
        for (yy, zz) in ((-w, 0), (-w * .42, t), (w * .42, t), (w, 0), (w * .42, -t), (-w * .42, -t)):
            verts.append((x, yy + yo, zz))
    for i in range(N):
        a = i * 6; b = (i + 1) * 6
        for k in range(6):
            faces.append((a + k, a + (k + 1) % 6, b + (k + 1) % 6, b + k))
    faces.append((0, 5, 4, 3, 2, 1))
    me = bpy.data.meshes.new('blade'); me.from_pydata(verts, [], faces); me.update()
    o = bpy.data.objects.new('blade', me); bpy.context.collection.objects.link(o)
    if mat: o.data.materials.append(mat)
    smooth_by_angle(o, .7)
    return o

def sword(L=1.5, mat=None, hilt=True, hilt_mat=None, curve=0.0):
    root = bpy.data.objects.new('swroot', None); bpy.context.collection.objects.link(root)
    bl = blade_obj(L, mat=mat, curve=curve); bl.parent = root
    parts = [bl]
    if hilt:
        hm = hilt_mat or metal((120, 90, 40), .35)
        lm = M((38, 24, 16), .7)
        g = prim('cube', (-.015, 0, 0), (.02, .17, .025), mat=hm); g.parent = root
        gp = prim('cyl', (-.17, 0, 0), (.026, .026, .15), (0, 1.5708, 0), lm, v=16, smooth=True); gp.parent = root
        pm = prim('sphere', (-.34, 0, 0), (.045, .045, .045), mat=hm, sub=3, smooth=True); pm.parent = root
        for c in (g, gp, pm): parts.append(c)
        for k in range(5):
            r = prim('torus', (-.1 - k * .05, 0, 0), (.03, .03, .03), (0, 1.5708, 0), hm); r.parent = root; parts.append(r)
    return root, parts

def make_anvil(mat):
    root = bpy.data.objects.new('anv', None); bpy.context.collection.objects.link(root)
    for loc, sc_ in (((0, 0, .12), (.55, .3, .12)), ((0, 0, .32), (.26, .17, .1)), ((0, 0, .46), (.62, .22, .06))):
        o = prim('cube', loc, sc_, mat=mat); o.parent = root
    h = prim('cone', (.82, 0, .46), (.2, .2, .32), (0, 1.5708, 0), mat, v=24, smooth=True); h.scale = (.2, .16, .32); h.parent = root
    h.rotation_euler = (0, -1.5708, 0)
    return root

class Hammer:
    def __init__(self, mat_head, mat_handle, L=.72):
        self.L = L
        self.piv = bpy.data.objects.new('piv', None); bpy.context.collection.objects.link(self.piv)
        hd = prim('cube', (0, 0, -L), (.07, .06, .06), mat=mat_head); hd.parent = self.piv
        hd2 = prim('cube', (0, 0, -L), (.045, .09, .035), mat=mat_head); hd2.parent = self.piv
        hd2.rotation_euler = (0, 0, 0); hd2.scale = (.18, .045, .045); hd2.location = (0, 0, -L)
        # cabeza larga a lo largo de Y
        hd.scale = (.05, .12, .05)
        hn = prim('cyl', (0, 0, -L / 2), (.018, .018, L / 2), mat=mat_handle, v=10); hn.parent = self.piv
    def pose(self, x, z, ang):
        self.piv.location = (x, 0, z); self.piv.rotation_euler = (0, ang, 0)

def hammer_angle(t, strikes, up=math.radians(72)):
    a = up
    for s in strikes:
        d = t - s
        if -.30 < d < 0: a = min(a, up * (1 - ease((d + .30) / .30) ** 1.4))
        elif 0 <= d < .36: a = min(a, up * ease(d / .36) ** 1.5)
    return a

class Sparks:
    def __init__(self, n=60, seed=3, size=.012):
        r = random.Random(seed); m = M((255, 190, 80), 1, 14)
        self.o = [prim('sphere', (0, 0, -50), (size, size, size), mat=m, sub=1) for _ in range(n)]
        self.v = [(r.uniform(-1.3, 1.3), r.uniform(-.8, .3), r.uniform(.4, 2.2)) for _ in range(n)]
        self.dur = [r.uniform(.4, 1.1) for _ in range(n)]
    def at(self, t, events, origin):
        k = len(events) or 1
        for j, (o, v, du) in enumerate(zip(self.o, self.v, self.dur)):
            if not events: hide(o); continue
            e = events[j % k]; tt = t - e
            if 0 <= tt < du:
                hide(o, False); sc_ = max(.001, 1 - tt / du) * .012
                o.location = (origin[0] + v[0] * tt, origin[1] + v[1] * tt, origin[2] + v[2] * tt - 3.2 * tt * tt)
                o.scale = (sc_, sc_, sc_)
            else: hide(o)

def embers(n, box, seed=5):
    r = random.Random(seed); m = M((255, 150, 50), 1, 10)
    out = []
    for i in range(n):
        s = r.uniform(.004, .011)
        o = prim('sphere', (0, 0, -50), (s, s, s), mat=m, sub=1)
        out.append((o, (r.uniform(*box[0]), r.uniform(*box[1]), r.uniform(*box[2])), r.uniform(.1, .4), r.uniform(0, 6.28), r.uniform(.5, 1.5)))
    return out
def embers_at(em, t, zspan=3.0):
    for o, p, sp, ph, fr in em:
        z = (p[2] + sp * t) % zspan - zspan * .3
        o.location = (p[0] + .08 * math.sin(t * fr + ph), p[1] + .05 * math.cos(t * fr * .8 + ph), z)

def smithy(seed=1, floor=True, wall_y=5.0, wall_col=(46, 30, 26), tone=1.0):
    S.world((10, 9, 12), (22, 14, 10), .35 * tone)
    if floor:
        bpy.ops.mesh.primitive_plane_add(size=60, location=(0, 0, 0)); f = bpy.context.active_object
        f.data.materials.append(TM((44, 38, 36), 2.5, .9, .6, .8))
    bpy.ops.mesh.primitive_plane_add(size=60, location=(0, wall_y, 0), rotation=(math.pi / 2, 0, 0)); w = bpy.context.active_object
    w.data.materials.append(TM(wall_col, 3.5, 2.0, .8, .9))
    r = random.Random(seed)
    for row in range(10):  # ladrillos de fondo
        for col in range(-8, 9):
            x = col * .9 + (.45 if row % 2 else 0); z = .2 + row * .42
            prim('cube', (x, wall_y - .06, z), (.42, .06, .19), mat=TM(r.choice([(66, 44, 38), (58, 40, 34), (74, 50, 42)]), 6, 1.0, .5, .9))
    return r
