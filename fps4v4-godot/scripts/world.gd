class_name World
extends Node3D
# Construye el mapa con el motor: StaticBody3D + materiales PBR triplanares, luz, sombras, cielo y niebla.
var walk: AStarGrid2D
const NC := 1.0
var nx0: float; var nz0: float
var mats := {}

func _noise_tex(freq: float, normal: bool, ramp: Array, seed_: int, oct := 4) -> NoiseTexture2D:
	var n := FastNoiseLite.new(); n.noise_type = FastNoiseLite.TYPE_SIMPLEX_SMOOTH; n.frequency = freq; n.seed = seed_
	n.fractal_octaves = oct
	var t := NoiseTexture2D.new(); t.width = 512; t.height = 512; t.seamless = true; t.noise = n
	if normal:
		t.as_normal_map = true; t.bump_strength = 3.0
	else:
		var g := Gradient.new(); g.offsets = PackedFloat32Array(ramp.map(func(r): return r[0])); g.colors = PackedColorArray(ramp.map(func(r): return r[1]))
		t.color_ramp = g
	return t

func _mat(key: String, ramp: Array, freq: float, scale: float, rough: float, metal := 0.0, seed_ := 1) -> StandardMaterial3D:
	var m := StandardMaterial3D.new()
	m.albedo_texture = _noise_tex(freq, false, ramp, seed_)
	m.normal_enabled = true; m.normal_texture = _noise_tex(freq * 1.6, true, [], seed_ + 7, 5); m.normal_scale = .55
	m.roughness = rough; m.metallic = metal
	m.uv1_triplanar = true; m.uv1_world_triplanar = true; m.uv1_scale = Vector3.ONE * scale
	m.texture_filter = BaseMaterial3D.TEXTURE_FILTER_LINEAR_WITH_MIPMAPS_ANISOTROPIC
	mats[key] = m
	return m

func build() -> void:
	var C := func(h: String) -> Color: return Color(h)
	_mat("concrete", [[0.0, C.call("#6d6d6a")], [0.5, C.call("#8b8a85")], [1.0, C.call("#b2b0a8")]], 0.02, 0.18, 0.92, 0, 3)
	_mat("brick", [[0.0, C.call("#7a3b2a")], [0.5, C.call("#a2503a")], [1.0, C.call("#c4806a")]], 0.06, 0.35, 0.85, 0, 5)
	_mat("crate", [[0.0, C.call("#6b4a26")], [0.5, C.call("#9a6e3a")], [1.0, C.call("#b88c52")]], 0.05, 0.5, 0.8, 0, 9)
	_mat("c0", [[0.0, C.call("#8a1f1a")], [1.0, C.call("#c0342a")]], 0.08, 0.4, 0.45, 0.6, 11)
	_mat("c1", [[0.0, C.call("#1f4c86")], [1.0, C.call("#3a78c4")]], 0.08, 0.4, 0.45, 0.6, 12)
	_mat("c2", [[0.0, C.call("#2b6a3a")], [1.0, C.call("#4aa05a")]], 0.08, 0.4, 0.45, 0.6, 13)
	_mat("plaster", [[0.0, C.call("#a89a82")], [0.5, C.call("#c2b59c")], [1.0, C.call("#d8ccb4")]], 0.03, 0.25, 0.9, 0, 15)
	_mat("wood", [[0.0, C.call("#4a3320")], [0.5, C.call("#6e4e30")], [1.0, C.call("#8a6a44")]], 0.09, 0.6, 0.8, 0, 17)
	_mat("metal", [[0.0, C.call("#3b3d40")], [0.5, C.call("#55585c")], [1.0, C.call("#7a7e82")]], 0.07, 0.5, 0.5, 0.6, 19)
	_mat("marking", [[0.0, C.call("#d8d2b0")], [1.0, C.call("#f0ead0")]], 0.1, 0.5, 0.9, 0, 23)
	_mat("floor", [[0.0, C.call("#3a3a3c")], [0.6, C.call("#4b4b4d")], [1.0, C.call("#626264")]], 0.015, 0.12, 0.95, 0, 21)
	var floor_body := StaticBody3D.new(); add_child(floor_body)
	var fm := MeshInstance3D.new(); var pm := PlaneMesh.new(); pm.size = Vector2(D.map.bounds.x1 - D.map.bounds.x0 + 4, D.map.bounds.z1 - D.map.bounds.z0 + 4); fm.mesh = pm; fm.material_override = mats["floor"]; floor_body.add_child(fm)
	var fc := CollisionShape3D.new(); var fb := BoxShape3D.new(); fb.size = Vector3(D.map.bounds.x1 - D.map.bounds.x0 + 4, 1, D.map.bounds.z1 - D.map.bounds.z0 + 4); fc.shape = fb; fc.position.y = -.5; floor_body.add_child(fc)
	for b in D.map.boxes:
		var sx: float = b.x1 - b.x0; var sy: float = b.y1 - b.y0; var sz: float = b.z1 - b.z0
		var body := StaticBody3D.new(); body.position = Vector3((b.x0 + b.x1) / 2, (b.y0 + b.y1) / 2, (b.z0 + b.z1) / 2); add_child(body)
		var mi := MeshInstance3D.new(); var bm := BoxMesh.new(); bm.size = Vector3(sx, sy, sz); mi.mesh = bm; mi.material_override = mats[b.kind]; body.add_child(mi)
		var cs := CollisionShape3D.new(); var sh := BoxShape3D.new(); sh.size = Vector3(sx, sy, sz); cs.shape = sh; body.add_child(cs)
	for l in D.map.get("lights", []):
		var ol := OmniLight3D.new(); ol.position = Vector3(l[0], l[1], l[2]); ol.omni_range = l[3]; ol.light_color = Color("#ffd9a0"); ol.light_energy = 1.6; ol.shadow_enabled = false; add_child(ol)
	_env()
	_nav()

func _env() -> void:
	var we := WorldEnvironment.new(); var e := Environment.new()
	var sky := Sky.new(); var sm := ProceduralSkyMaterial.new()
	sm.sky_top_color = Color("#3a68b0"); sm.sky_horizon_color = Color("#e0b88c"); sm.ground_horizon_color = Color("#85705a"); sm.ground_bottom_color = Color("#2a2826")
	sm.sun_angle_max = 25.0; sky.sky_material = sm
	e.background_mode = Environment.BG_SKY; e.sky = sky
	e.ambient_light_source = Environment.AMBIENT_SOURCE_COLOR; e.ambient_light_color = Color("#8c8a92"); e.ambient_light_energy = 0.7
	e.tonemap_mode = Environment.TONE_MAPPER_ACES; e.tonemap_exposure = 1.1
	e.fog_enabled = true; e.fog_light_color = Color("#8d8a8a"); e.fog_density = 0.011
	e.glow_enabled = true; e.glow_intensity = 0.5; e.glow_bloom = 0.05
	we.environment = e; add_child(we)
	var sun := DirectionalLight3D.new(); sun.rotation_degrees = Vector3(-38, 140, 0); sun.light_color = Color("#ffe2bd"); sun.light_energy = 1.6
	sun.shadow_enabled = true; sun.directional_shadow_max_distance = 70; sun.directional_shadow_mode = DirectionalLight3D.SHADOW_PARALLEL_2_SPLITS
	add_child(sun)

func _nav() -> void:
	var B = D.map.bounds
	nx0 = B.x0; nz0 = B.z0
	var w := int(ceil((B.x1 - B.x0) / NC)); var h := int(ceil((B.z1 - B.z0) / NC))
	walk = AStarGrid2D.new(); walk.region = Rect2i(0, 0, w, h); walk.cell_size = Vector2(1, 1)
	walk.diagonal_mode = AStarGrid2D.DIAGONAL_MODE_ONLY_IF_NO_OBSTACLES; walk.update()
	for j in h:
		for i in w:
			var x: float = nx0 + (i + .5) * NC; var z: float = nz0 + (j + .5) * NC
			for b in D.map.boxes:
				if b.y1 <= .1 or b.y0 >= 1.8: continue
				if x > b.x0 - .5 and x < b.x1 + .5 and z > b.z0 - .5 and z < b.z1 + .5:
					walk.set_point_solid(Vector2i(i, j), true); break

func cell(x: float, z: float) -> Vector2i:
	return Vector2i(clampi(int(floor((x - nx0) / NC)), 0, walk.region.size.x - 1), clampi(int(floor((z - nz0) / NC)), 0, walk.region.size.y - 1))
func is_walkable(x: float, z: float) -> bool: return not walk.is_point_solid(cell(x, z))
func path(from: Vector3, to: Vector3) -> PackedVector3Array:
	var a := cell(from.x, from.z); var b := cell(to.x, to.z)
	if walk.is_point_solid(b):
		for r in range(1, 6):
			var found := false
			for dj in range(-r, r + 1):
				for di in range(-r, r + 1):
					var c := b + Vector2i(di, dj)
					if walk.region.has_point(c) and not walk.is_point_solid(c): b = c; found = true; break
				if found: break
			if found: break
	if walk.is_point_solid(a): return PackedVector3Array()
	var ids := walk.get_id_path(a, b); var out := PackedVector3Array()
	for p in ids: out.append(Vector3(nx0 + (p.x + .5) * NC, 0, nz0 + (p.y + .5) * NC))
	return out
func random_walkable() -> Vector3:
	for k in 200:
		var x := randf_range(D.map.bounds.x0 + 2, D.map.bounds.x1 - 2); var z := randf_range(D.map.bounds.z0 + 2, D.map.bounds.z1 - 2)
		if is_walkable(x, z): return Vector3(x, 0, z)
	return Vector3(0, 0, 8)
