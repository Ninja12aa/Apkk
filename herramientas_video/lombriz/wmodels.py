import math, random, bpy
from mathutils import Vector
import scene3d as S
from scene3d import M, prim, empty, hide, lin, TM
from skin import skin, loft


class O: pass


def worm_skin(key='worm', base=(168, 92, 98), belly=(214, 150, 146), alpha=1.0):
    m = skin(key, base, belly, None, scale=90, bump=.14, rough=.28)
    try:
        b = [n for n in m.node_tree.nodes if n.type == 'BSDF_PRINCIPLED'][0]
        b.inputs['Subsurface Weight'].default_value = .25
        b.inputs['Subsurface Radius'].default_value = (1.0, .3, .25)
        b.inputs['Subsurface Scale'].default_value = .08
        if alpha < 1: b.inputs['Alpha'].default_value = alpha
    except Exception: pass
    return m


def clit_mat():
    m = bpy.data.materials.new('clit'); m.use_nodes = True; b = m.node_tree.nodes['Principled BSDF']
    b.inputs['Base Color'].default_value = (*lin((222, 166, 150)), 1); b.inputs['Roughness'].default_value = .25
    try: b.inputs['Subsurface Weight'].default_value = .3; b.inputs['Subsurface Scale'].default_value = .08
    except Exception: pass
    return m


class Worm:
    def __init__(self, n=140, ring=16, R=.6, nseg=30, mat=None, clit=True, alpha=1.0, key='worm'):
        self.n, self.ring, self.R, self.nseg = n, ring, R, nseg
        me = bpy.data.meshes.new('worm'); faces = []
        for i in range(n):
            for k in range(ring):
                faces.append((i * ring + k, i * ring + (k + 1) % ring, (i + 1) * ring + (k + 1) % ring, (i + 1) * ring + k))
        me.from_pydata([(0, 0, 0)] * ((n + 1) * ring), [], faces); me.update()
        for p in me.polygons: p.use_smooth = True
        self.me = me
        self.o = bpy.data.objects.new('worm', me); bpy.context.collection.objects.link(self.o)
        me.materials.append(mat or worm_skin(key, alpha=alpha))
        if clit:
            me.materials.append(clit_mat())
            for i, p in enumerate(me.polygons):
                s = (i // ring) / n
                if .2 < s < .32: p.material_index = 1
        self.bulge = None

    def set(self, pts, bulge=None):
        n, ring = self.n, self.ring
        co = []
        for i in range(n + 1):
            s = i / n
            a = Vector(pts[max(0, i - 1)]); b = Vector(pts[min(n, i + 1)])
            T = (b - a).normalized(); ref = Vector((0, 1, 0))
            u = T.cross(ref)
            if u.length < 1e-4: u = Vector((1, 0, 0))
            u.normalize(); v = T.cross(u).normalized()
            hd = min(1, s / .05) ** .5; tl = min(1, ((1 - s) / .12)) ** .6
            r = self.R * hd * tl * (1 + .045 * math.cos(2 * math.pi * s * self.nseg))
            if .2 < s < .32: r *= 1.12
            if bulge: r *= bulge(s)
            r = max(r, .004)
            c = Vector(pts[i])
            for k in range(ring):
                ang = 2 * math.pi * k / ring
                q = c + u * (r * math.cos(ang)) + v * (r * .92 * math.sin(ang))
                co.append(q)
        flat = []
        for q in co: flat += [q.x, q.y, q.z]
        self.me.vertices.foreach_set('co', flat); self.me.update()

    def hide(self, h=True): hide(self.o, h)


def curve_pts(f, u_head, L, n):
    return [f(u_head - L * i / n) for i in range(n + 1)]


def area(loc, target, energy, col, size=6, shape='DISK'):
    l = bpy.data.lights.new('a', 'AREA'); l.energy = energy; l.color = [c / 255 for c in col]; l.size = size; l.shape = shape
    o = bpy.data.objects.new('a', l); bpy.context.collection.objects.link(o); o.location = loc
    o.rotation_euler = (Vector(target) - Vector(loc)).to_track_quat('-Z', 'Y').to_euler()
    return o


def focus(cam, target, f=2.4):
    d = cam.data; d.dof.use_dof = True; d.dof.aperture_fstop = f
    d.dof.focus_distance = (Vector(target) - cam.location).length


def soil_scene(seed=1, wall_y=3.0, w=70, dark=True):
    """Fondo de tierra: pared con textura, guijarros, raíces y motas."""
    S.world((18, 12, 9), (30, 20, 14), .5)
    bpy.ops.mesh.primitive_plane_add(size=w, location=(0, wall_y, 0), rotation=(math.pi / 2, 0, 0)); wl = bpy.context.active_object
    wl.data.materials.append(TM((92, 62, 40), 2.2, 1.6, .8, .95))
    r = random.Random(seed)
    for i in range(60):
        x = r.uniform(-w / 2, w / 2); z = r.uniform(-w / 2, w / 2); s = r.uniform(.4, 2.2)
        p = prim('sphere', (x, wall_y - s * .3, z), (s, s * .6, s * .8), (r.random(), r.random(), r.random()), TM(r.choice([(120, 112, 100), (96, 86, 74), (140, 120, 98)]), 4, .6, .5, .8), sub=2, smooth=True)
    for i in range(14):
        x = r.uniform(-14, 14); z0 = r.uniform(-14, 14)
        pts = [(x + math.sin(j * .7 + i) * .6, wall_y - .4 - j * .02, z0 + j * 1.2) for j in range(8)]
        for a, b in zip(pts, pts[1:]):
            L = (Vector(b) - Vector(a)).length; o = prim('cyl', tuple((Vector(a) + Vector(b)) / 2), (.1 * (1 - .06 * pts.index(a)), .1, L / 2 + .02), mat=M((190, 170, 130), .8), v=5)
            o.rotation_euler = (Vector(b) - Vector(a)).to_track_quat('Z', 'Y').to_euler()
    return r


def crumbs(n, box, seed=2, size=(.05, .2), col=(96, 64, 40)):
    r = random.Random(seed); out = []
    for i in range(n):
        s = r.uniform(*size)
        out.append((prim('sphere', (r.uniform(*box[0]), r.uniform(*box[1]), r.uniform(*box[2])), (s, s, s * .8), (r.random(), r.random(), 0), TM(col, 5, .6, .5, .9), sub=2, smooth=True), r.uniform(0, 6.28), r.uniform(.3, 1)))
    return out


def glow(col, alpha=.15, em=1.0):
    m = bpy.data.materials.new('gl'); m.use_nodes = True; b = m.node_tree.nodes['Principled BSDF']
    b.inputs['Base Color'].default_value = (*lin(col), 1); b.inputs['Alpha'].default_value = alpha
    b.inputs['Emission Color'].default_value = (*lin(col), 1); b.inputs['Emission Strength'].default_value = em
    return m


class Rig:
    def __init__(self, key=(255, 205, 150), rim=(120, 170, 255), ek=900, er=500):
        self.k = area((0, 0, 0), (0, 0, 0), ek, key, 6); self.r = area((0, 0, 0), (0, 0, 0), er, rim, 5)
    def at(self, tgt, ko=(-4, -6, 4), ro=(5, 4, 3)):
        t = Vector(tgt)
        for l, off in ((self.k, ko), (self.r, ro)):
            l.location = t + Vector(off); l.rotation_euler = (t - l.location).to_track_quat('-Z', 'Y').to_euler()


def ease(t): t = max(0, min(1, t)); return t * t * (3 - 2 * t)
def lerp(a, b, t): return a + (b - a) * t


# ------------------------------------------------------------------ modelo Meshy
import numpy as np
GLB = '/tmp/claude-0/s/265203206470/scratchpad/assets/worm.glb'


def mworm_mat(alpha=1.0, dead=False):
    m = bpy.data.materials.new('mw'); m.use_nodes = True; nt = m.node_tree; b = nt.nodes['Principled BSDF']
    top, bel, cl = ((168, 92, 98), (214, 150, 146), (226, 172, 156)) if not dead else ((104, 90, 92), (140, 126, 126), (150, 134, 130))
    a1 = nt.nodes.new('ShaderNodeAttribute'); a1.attribute_name = 'bel'; a2 = nt.nodes.new('ShaderNodeAttribute'); a2.attribute_name = 'cl'
    n = nt.nodes.new('ShaderNodeTexNoise'); n.inputs['Scale'].default_value = 25; n.inputs['Detail'].default_value = 6
    tc = nt.nodes.new('ShaderNodeTexCoord'); nt.links.new(tc.outputs['Object'], n.inputs['Vector'])
    def mix(f, A, B, blend='MIX'):
        x = nt.nodes.new('ShaderNodeMix'); x.data_type = 'RGBA'; x.blend_type = blend
        if isinstance(f, (int, float)): x.inputs[0].default_value = f
        else: nt.links.new(f, x.inputs[0])
        for i, v in ((6, A), (7, B)):
            if isinstance(v, tuple): x.inputs[i].default_value = (*lin(v), 1)
            else: nt.links.new(v, x.inputs[i])
        return x.outputs[2]
    c1 = mix(a1.outputs['Fac'], top, bel)
    c2 = mix(n.outputs['Fac'], c1, (60, 24, 30), 'MULTIPLY') if False else c1
    c3 = mix(a2.outputs['Fac'], c2, cl)
    nt.links.new(c3, b.inputs['Base Color'])
    b.inputs['Roughness'].default_value = .3
    for k, v in (('Subsurface Weight', .3), ('Subsurface Scale', .06), ('Coat Weight', .4), ('Coat Roughness', .1)):
        try: b.inputs[k].default_value = v
        except Exception: pass
    try: b.inputs['Subsurface Radius'].default_value = (1.0, .3, .25)
    except Exception: pass
    bp = nt.nodes.new('ShaderNodeBump'); bp.inputs['Strength'].default_value = .12; bp.inputs['Distance'].default_value = .01
    n2 = nt.nodes.new('ShaderNodeTexNoise'); n2.inputs['Scale'].default_value = 600; nt.links.new(tc.outputs['Object'], n2.inputs['Vector'])
    nt.links.new(n2.outputs['Fac'], bp.inputs['Height']); nt.links.new(bp.outputs['Normal'], b.inputs['Normal'])
    if alpha < 1: b.inputs['Alpha'].default_value = alpha
    return m


class MWorm:
    def __init__(self, n=140, ring=16, R=.6, nseg=30, mat=None, clit=True, alpha=1.0, key='worm'):
        before = set(bpy.context.scene.objects)
        bpy.ops.import_scene.gltf(filepath=GLB)
        o = [x for x in bpy.context.scene.objects if x not in before and x.type == 'MESH'][0]
        me = o.data; N = len(me.vertices)
        co = np.empty(N * 3, np.float64); me.vertices.foreach_get('co', co); co = co.reshape(N, 3)
        Mw = np.array(o.matrix_world); co = co @ Mw[:3, :3].T + Mw[:3, 3]
        o.parent = None; o.matrix_world = __import__('mathutils').Matrix.Identity(4)
        bpy.ops.object.select_all(action='DESELECT'); bpy.context.view_layer.objects.active = o; o.select_set(True)
        try: bpy.ops.mesh.customdata_custom_splitnormals_clear()
        except Exception: pass
        bpy.ops.object.shade_smooth()
        self.o, self.me, self.n, self.R = o, me, n, R
        ymin, ymax = co[:, 1].min(), co[:, 1].max(); NB = 200
        bi = np.clip(((co[:, 1] - ymin) / (ymax - ymin) * NB).astype(int), 0, NB - 1)
        cnt = np.bincount(bi, minlength=NB).astype(float) + 1e-9
        cen = np.stack([np.bincount(bi, co[:, k], NB) / cnt for k in range(3)], 1)
        ker = np.ones(7) / 7; cen = np.stack([np.convolve(np.pad(cen[:, k], 3, mode='edge'), ker, 'valid') for k in range(3)], 1)
        nn = np.empty(N, int)
        for c0 in range(0, N, 20000):
            d = ((co[c0:c0 + 20000, None, :] - cen[None, :, :]) ** 2).sum(2); nn[c0:c0 + 20000] = d.argmin(1)
        seg = np.linalg.norm(np.diff(cen, axis=0), axis=1); arc = np.concatenate([[0], np.cumsum(seg)]); self.arc0 = arc[-1]; af = arc / arc[-1]
        Tc = np.gradient(cen, axis=0); Tc /= np.linalg.norm(Tc, axis=1, keepdims=True) + 1e-9
        # parametro continuo: indice mas cercano + proyeccion
        j0 = nn.astype(float); Tj = Tc[nn]; sl = np.maximum(np.r_[seg, seg[-1]][nn], 1e-6)
        proj = np.clip(((co - cen[nn]) * Tj).sum(1) / sl, -1, 1)
        jf = np.clip(j0 + proj, 0, NB - 1)
        s = np.interp(jf, np.arange(NB), af)
        C = np.stack([np.interp(jf, np.arange(NB), cen[:, k]) for k in range(3)], 1)
        T0 = np.stack([np.interp(jf, np.arange(NB), Tc[:, k]) for k in range(3)], 1); T0 /= np.linalg.norm(T0, axis=1, keepdims=True) + 1e-9
        Z = np.array([0, 0, 1.0]); U0 = np.cross(T0, Z); U0 /= np.linalg.norm(U0, axis=1, keepdims=True) + 1e-9
        off = co - C
        self.a = (off * T0).sum(1) * .0; self.b = (off * U0).sum(1); self.c = off[:, 2]
        rad = np.sqrt(self.b ** 2 + self.c ** 2); self.rad_nat = np.percentile(rad, 85)
        self.s = s
        bel = np.clip(-self.c / self.rad_nat * .5 + .5, 0, 1)
        y0, y1 = ymin + .32 * (ymax - ymin), ymin + .43 * (ymax - ymin)
        s0, s1 = np.interp(y0, cen[:, 1], af), np.interp(y1, cen[:, 1], af)
        cl = np.clip(np.minimum((s - s0) / .015, (s1 - s) / .015), 0, 1) if clit else np.zeros(N)
        for nm, arr in (('bel', bel), ('cl', cl)):
            at = me.attributes.new(nm, 'FLOAT', 'POINT'); at.data.foreach_set('value', arr.astype(np.float32))
        me.materials.clear(); me.materials.append(mat or mworm_mat(alpha, dead=(key == 'dead')))
        self.n = n

    def set(self, pts, bulge=None):
        n = self.n; P = np.array([[q[0], q[1], q[2]] for q in pts], float)
        Tn = np.zeros_like(P); Un = np.zeros_like(P); Vn = np.zeros_like(P); ref = np.array([0, 1.0, 0])
        for i in range(n + 1):
            T = P[min(n, i + 1)] - P[max(0, i - 1)]; T /= np.linalg.norm(T) + 1e-9
            u = np.cross(T, ref)
            if np.linalg.norm(u) < 1e-4: u = np.array([1.0, 0, 0])
            u /= np.linalg.norm(u); v = np.cross(T, u); v /= np.linalg.norm(v)
            Tn[i], Un[i], Vn[i] = T, u, v
        Lw = np.linalg.norm(np.diff(P, axis=0), axis=1).sum(); k = Lw / self.arc0
        th = self.R / (self.rad_nat * k) if self.R else 1.0
        idx = self.s * n; i0 = np.clip(idx.astype(int), 0, n - 1); fr = (idx - i0)[:, None]
        def itp(A): return A[i0] * (1 - fr) + A[i0 + 1] * fr
        Pv, Tv, Uv, Vv = itp(P), itp(Tn), itp(Un), itp(Vn)
        bl = 1.0
        if bulge: bl = np.interp(self.s, np.linspace(0, 1, 120), [bulge(x) for x in np.linspace(0, 1, 120)])[:, None]
        new = Pv + k * self.a[:, None] * Tv + k * th * bl * (self.b[:, None] * Uv + self.c[:, None] * Vv)
        self.me.vertices.foreach_set('co', new.astype(np.float32).ravel()); self.me.update()

    def hide(self, h=True): hide(self.o, h)
