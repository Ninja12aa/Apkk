import bpy, math
from scene3d import lin, empty, hide
import scene3d as S

SK = {}


def loft(secs, mat, parent=None, ring=14, sub=2, loc=(0, 0, 0), rot=(0, 0, 0)):
    """secs: list of (x, cy, cz, ry, rz) along local +X."""
    verts = []; faces = []
    for (x, cy, cz, ry, rz) in secs:
        for k in range(ring):
            a = 2 * math.pi * k / ring
            verts.append((x, cy + ry * math.cos(a), cz + rz * math.sin(a)))
    n = len(secs)
    for i in range(n - 1):
        for k in range(ring):
            faces.append((i * ring + k, i * ring + (k + 1) % ring, (i + 1) * ring + (k + 1) % ring, (i + 1) * ring + k))
    for end, idx in ((0, 0), (1, n - 1)):
        x, cy, cz = secs[idx][0], secs[idx][1], secs[idx][2]
        verts.append((x + (-0.05 if end == 0 else 0.05) * 0, cy, cz)); c = len(verts) - 1
        for k in range(ring):
            a, b = idx * ring + k, idx * ring + (k + 1) % ring
            faces.append((c, b, a) if end == 0 else (c, a, b))
    me = bpy.data.meshes.new('lf'); me.from_pydata(verts, [], faces); me.update()
    o = bpy.data.objects.new('lf', me); bpy.context.collection.objects.link(o)
    for p in me.polygons: p.use_smooth = True
    if sub:
        md = o.modifiers.new('s', 'SUBSURF'); md.levels = 1; md.render_levels = sub
    o.data.materials.append(mat); o.location = loc; o.rotation_euler = rot
    if parent: o.parent = parent
    return o


def skin(key, base, belly, stripe=None, scale=34, bump=.5, stripes=.0, rough=.6, banding=3.0, back_k=1.0):
    if key in SK: return SK[key]
    m = bpy.data.materials.new('sk_' + key); m.use_nodes = True; nt = m.node_tree
    b = nt.nodes['Principled BSDF']; b.inputs['Roughness'].default_value = rough
    N = nt.nodes; L = nt.links
    tc = N.new('ShaderNodeTexCoord')
    vor = N.new('ShaderNodeTexVoronoi'); vor.inputs['Scale'].default_value = scale; vor.feature = 'F1'
    L.new(tc.outputs['Object'], vor.inputs['Vector'])
    ramp = N.new('ShaderNodeValToRGB'); ramp.color_ramp.elements[0].position = .3; ramp.color_ramp.elements[1].position = .8
    ramp.color_ramp.elements[0].color = (1, 1, 1, 1); ramp.color_ramp.elements[1].color = (.5, .5, .5, 1)
    L.new(vor.outputs['Distance'], ramp.inputs[0])
    nz = N.new('ShaderNodeTexNoise'); nz.inputs['Scale'].default_value = 7; nz.inputs['Detail'].default_value = 6
    L.new(tc.outputs['Object'], nz.inputs['Vector'])
    bp = N.new('ShaderNodeBump'); bp.inputs['Strength'].default_value = bump; bp.inputs['Distance'].default_value = .05
    mixh = N.new('ShaderNodeMath'); mixh.operation = 'ADD'
    L.new(ramp.outputs[0], mixh.inputs[0]); L.new(nz.outputs['Fac'], mixh.inputs[1])
    L.new(mixh.outputs[0], bp.inputs['Height']); L.new(bp.outputs['Normal'], b.inputs['Normal'])
    # belly mask from normal z
    geo = N.new('ShaderNodeNewGeometry'); sp = N.new('ShaderNodeSeparateXYZ'); L.new(geo.outputs['Normal'], sp.inputs[0])
    mr = N.new('ShaderNodeMapRange'); mr.inputs['From Min'].default_value = -.55; mr.inputs['From Max'].default_value = .35
    L.new(sp.outputs['Z'], mr.inputs[0])
    def rgb(c): return (*lin(c), 1)
    mix1 = N.new('ShaderNodeMix'); mix1.data_type = 'RGBA'
    mix1.inputs[6].default_value = rgb(belly); mix1.inputs[7].default_value = rgb(base)
    L.new(mr.outputs[0], mix1.inputs[0])
    col = mix1.outputs[2]
    if stripe and stripes > 0:
        wv = N.new('ShaderNodeTexWave'); wv.wave_type = 'BANDS'; wv.bands_direction = 'X'
        wv.inputs['Scale'].default_value = banding; wv.inputs['Distortion'].default_value = 4; wv.inputs['Detail'].default_value = 3
        L.new(tc.outputs['Object'], wv.inputs['Vector'])
        r2 = N.new('ShaderNodeValToRGB'); r2.color_ramp.elements[0].position = .52; r2.color_ramp.elements[1].position = .62
        L.new(wv.outputs['Color'], r2.inputs[0])
        mm = N.new('ShaderNodeMath'); mm.operation = 'MULTIPLY'; L.new(r2.outputs[0], mm.inputs[0]); L.new(mr.outputs[0], mm.inputs[1])
        mm2 = N.new('ShaderNodeMath'); mm2.operation = 'MULTIPLY'; mm2.inputs[1].default_value = stripes; L.new(mm.outputs[0], mm2.inputs[0])
        mix2 = N.new('ShaderNodeMix'); mix2.data_type = 'RGBA'; mix2.inputs[7].default_value = rgb(stripe)
        L.new(mm2.outputs[0], mix2.inputs[0]); L.new(col, mix2.inputs[6]); col = mix2.outputs[2]
    # darken in scale cracks, vary with noise
    mix3 = N.new('ShaderNodeMix'); mix3.data_type = 'RGBA'; mix3.blend_type = 'MULTIPLY'
    mix3.inputs[0].default_value = .5; L.new(col, mix3.inputs[6]); L.new(ramp.outputs[0], mix3.inputs[7])
    mix4 = N.new('ShaderNodeMix'); mix4.data_type = 'RGBA'; mix4.blend_type = 'OVERLAY'; mix4.inputs[0].default_value = .35
    L.new(mix3.outputs[2], mix4.inputs[6]); L.new(nz.outputs['Color'], mix4.inputs[7])
    L.new(mix4.outputs[2], b.inputs['Base Color'])
    SK[key] = m
    return m
