class_name Gfx
# Modelos procedurales (cajas con materiales PBR) para soldados, zombis y armas, con animación.

static func mat(c: Color, rough := 0.8, metal := 0.0, emis := Color.BLACK) -> StandardMaterial3D:
	var m := StandardMaterial3D.new(); m.albedo_color = c; m.roughness = rough; m.metallic = metal
	if emis != Color.BLACK: m.emission_enabled = true; m.emission = emis
	return m
static func box(parent: Node3D, size: Vector3, m: Material, pos := Vector3.ZERO) -> MeshInstance3D:
	var mi := MeshInstance3D.new(); var b := BoxMesh.new(); b.size = size; mi.mesh = b; mi.material_override = m; mi.position = pos; parent.add_child(mi); return mi

static func _glb(g: Node3D, path: String, sc: float, off: Vector3, roty: float) -> void:
	var holder := Node3D.new(); holder.rotation.y = roty; holder.scale = Vector3.ONE * sc; g.add_child(holder)
	var inst: Node3D = (load(path) as PackedScene).instantiate(); inst.position = off; holder.add_child(inst)

static func gun(key: String) -> Node3D:
	var g := Node3D.new()
	if key == "rifle" or key == "shotgun" or key == "machete" or key == "burst":
		if key == "rifle" or key == "burst": _glb(g, "res://assets/m16.glb", 1.0, Vector3(0, -.05, -.02), PI)
		elif key == "shotgun": _glb(g, "res://assets/spas.glb", .6, Vector3(.09, .0, -.12), PI)
		else: _glb(g, "res://assets/machete.glb", 1.0, Vector3(-.2, -1.14, 0.0), PI / 2)
		var mf0 := Node3D.new(); mf0.name = "muzzle"; mf0.position = Vector3(0, .03, {"rifle": -.82, "burst": -.82, "shotgun": -1.0, "machete": -.8}[key]); g.add_child(mf0)
		return g
	var dark := mat(Color("#1c1d20"), .5, .7); var acc := mat(Color("#3a3d44"), .6, .5)
	match key:
		"pistol": box(g, Vector3(.06, .1, .22), dark, Vector3(0, 0, -.11)); box(g, Vector3(.05, .12, .06), acc, Vector3(0, -.09, -.03))
		"rifle":
			box(g, Vector3(.07, .1, .62), dark, Vector3(0, 0, -.3)); box(g, Vector3(.05, .05, .35), acc, Vector3(0, .02, -.75))
			box(g, Vector3(.06, .2, .09), acc, Vector3(0, -.14, -.28)); box(g, Vector3(.06, .09, .22), dark, Vector3(0, -.01, .08))
		"lmg":
			box(g, Vector3(.09, .13, .9), dark, Vector3(0, 0, -.35)); box(g, Vector3(.05, .05, .5), acc, Vector3(0, .03, -1.0)); box(g, Vector3(.12, .18, .2), mat(Color("#2d3a2a"), .6, .3), Vector3(0, -.15, -.1)); box(g, Vector3(.06, .1, .25), dark, Vector3(0, -.02, .25)); box(g, Vector3(.05, .22, .03), acc, Vector3(.08, -.1, -.75))
		"smg": box(g, Vector3(.07, .12, .42), dark, Vector3(0, 0, -.2)); box(g, Vector3(.04, .04, .2), acc, Vector3(0, .02, -.5)); box(g, Vector3(.05, .22, .07), acc, Vector3(0, -.15, -.2))
		"shotgun": box(g, Vector3(.07, .1, .7), dark, Vector3(0, 0, -.3)); box(g, Vector3(.08, .07, .35), mat(Color("#6b4a26")), Vector3(0, -.05, -.45)); box(g, Vector3(.06, .1, .25), mat(Color("#6b4a26")), Vector3(0, -.02, .15))
		"sniper": box(g, Vector3(.07, .1, .95), dark, Vector3(0, 0, -.4)); box(g, Vector3(.06, .06, .4), acc, Vector3(0, .01, -1.05)); box(g, Vector3(.07, .08, .3), mat(Color("#14151a")), Vector3(0, .1, -.4)); box(g, Vector3(.07, .1, .3), dark, Vector3(0, -.02, .2))
	var mf := Node3D.new(); mf.name = "muzzle"; mf.position = Vector3(0, .02, -.95 if key == "sniper" else (-1.25 if key == "lmg" else (-.9 if key == "rifle" else -.6))); g.add_child(mf)
	return g

class Rig extends Node3D:
	var body: Node3D; var upper: Node3D; var head: Node3D; var legL: Node3D; var legR: Node3D; var armL: Node3D; var armR: Node3D; var hand: Node3D
	var reloading := false; var stagger := 0.0; var phase := randf() * 6.0; var zombie := false; var dead_t := 0.0; var kick := 0.0; var gun_node: Node3D; var gun_key := ""
	func set_gun(key: String) -> void:
		if gun_key == key: return
		gun_key = key
		if gun_node: gun_node.queue_free()
		gun_node = null
		if key == "" or hand == null: return
		gun_node = Gfx.gun(key); hand.add_child(gun_node)
	func muzzle_pos() -> Vector3:
		if gun_node: return (gun_node.get_node("muzzle") as Node3D).global_position
		return global_position + Vector3(0, 1.4, 0)
	func animate(vel: Vector3, alive: bool, crouch: bool, dt: float, pitch := 0.0) -> void:
		kick = maxf(0.0, kick - dt * (2.5 if zombie else 7.0))
		var sp := Vector2(vel.x, vel.z).length(); var amp := minf(1.0, sp / (3.0 if zombie else 5.0))
		phase += dt * (2.0 + sp * (1.3 if zombie else 1.7)); var s := sin(phase)
		if alive:
			dead_t = 0.0; body.rotation.x = 0; body.position.y = 0
			legL.rotation.x = s * .7 * amp; legR.rotation.x = -s * .7 * amp
			if zombie and stagger > 0:
				stagger -= dt; upper.rotation = Vector3(.55, 0, .1); head.rotation = Vector3(-.5, 0, 0); armL.rotation = Vector3(2.3, .2, 0); armR.rotation = Vector3(2.0, -.2, 0)
			elif zombie:
				upper.position.y = .92 + absf(cos(phase)) * .04 * amp; upper.rotation = Vector3(-.22 - kick * .4, s * .15 * amp, s * .1 * amp)
				head.rotation = Vector3(.25 + sin(phase * .5) * .08, 0, sin(phase * .7) * .12)
				var reach := PI / 2 - .1 + sin(phase * 1.3) * .12 - kick * 1.1
				armL.rotation = Vector3(reach, .12, 0); armR.rotation = Vector3(reach + sin(phase) * .1, -.12, 0)
			else:
				body.position.y = -.5 * float(crouch) * 0.6
				upper.rotation = Vector3(-pitch * .3 + kick * .05, s * .06 * amp, 0); head.rotation.x = pitch * .6
				armR.rotation = Vector3(PI / 2 + pitch * .6 + kick * .15, -.05, 0); armL.rotation = Vector3(PI / 2 - .1 + pitch * .6, .55, 0)
				if crouch: legL.rotation.x = -.9; legR.rotation.x = -.9
		else:
			dead_t += dt; var e := minf(1.0, dead_t / .6); var ee := 1.0 - (1.0 - e) * (1.0 - e)
			body.rotation.x = ee * (PI / 2 - .05); body.position.y = ee * .13
			armL.rotation = Vector3(PI / 2 + ee * 1.2, -.3, 0); armR.rotation = Vector3(PI / 2 + ee * 1.5, .4, 0)

static func _limb(parent: Node3D, pos: Vector3, size: Vector3, m: Material, off: float) -> Node3D:
	var j := Node3D.new(); j.position = pos; parent.add_child(j); box(j, size, m, Vector3(0, off, 0)); return j

static func soldier(tint: Color) -> Rig:
	var r := Rig.new(); r.body = Node3D.new(); r.add_child(r.body)
	var skin := mat(Color("#d9a982"), .7); var cloth := mat(tint, .85); var dark := mat(Color("#222428"), .9); var helm := mat(tint.darkened(.3), .6)
	r.legL = _limb(r.body, Vector3(-.12, .85, 0), Vector3(.2, .85, .22), dark, -.42); r.legR = _limb(r.body, Vector3(.12, .85, 0), Vector3(.2, .85, .22), dark, -.42)
	r.upper = Node3D.new(); r.upper.position = Vector3(0, .85, 0); r.body.add_child(r.upper)
	box(r.upper, Vector3(.5, .62, .28), cloth, Vector3(0, .31, 0)); box(r.upper, Vector3(.52, .14, .3), mat(Color("#2d2f33")), Vector3(0, .12, 0))
	r.head = Node3D.new(); r.head.position = Vector3(0, .66, 0); r.upper.add_child(r.head)
	box(r.head, Vector3(.24, .26, .24), skin, Vector3(0, .13, 0)); box(r.head, Vector3(.27, .12, .27), helm, Vector3(0, .26, 0))
	box(r.head, Vector3(.2, .05, .02), mat(Color("#101010")), Vector3(0, .15, -.125))
	r.armL = _limb(r.upper, Vector3(-.34, .55, 0), Vector3(.15, .6, .15), cloth, -.25); r.armR = _limb(r.upper, Vector3(.34, .55, 0), Vector3(.15, .6, .15), cloth, -.25)
	r.hand = Node3D.new(); r.hand.position = Vector3(0, -.55, -.02); r.armR.add_child(r.hand); r.hand.rotation.x = -PI / 2
	return r

static func zombie(type: int) -> Rig:
	var z: Dictionary = D.ZT[type]; var sc: float = z.scale
	var r := Rig.new(); r.zombie = true; r.scale = Vector3.ONE * sc; r.body = Node3D.new(); r.add_child(r.body)
	var tone: Color = [Color("#7a9a5a"), Color("#8fa860"), Color("#5f8a58"), Color("#6a7a4a"), Color("#b0683a")][type - 1]
	var skin := mat(tone.lightened(.12), .85, 0, tone * .12); var shirt := mat([Color("#4a4034"), Color("#5a3a3a"), Color("#33404a"), Color("#2a2228"), Color("#3a2a20")][type - 1], .95); var pants := mat(Color("#2e2b26"), .95)
	var bulk := 1.35 if type == 3 else 1.0
	r.legL = _limb(r.body, Vector3(-.12 * bulk, .85, 0), Vector3(.2 * bulk, .85, .22), pants, -.42); r.legR = _limb(r.body, Vector3(.12 * bulk, .85, 0), Vector3(.2 * bulk, .85, .22), pants, -.42)
	r.upper = Node3D.new(); r.upper.position = Vector3(0, .92, 0); r.body.add_child(r.upper)
	box(r.upper, Vector3(.5 * bulk, .62, .28 * bulk), shirt, Vector3(0, .31, 0))
	r.head = Node3D.new(); r.head.position = Vector3(0, .72, 0); r.upper.add_child(r.head)
	box(r.head, Vector3(.24, .26, .24), skin, Vector3(0, .13, 0))
	box(r.head, Vector3(.05, .05, .02), mat(Color("#ffe040"), .3, 0, Color("#ffd000")), Vector3(-.06, .16, -.125)); box(r.head, Vector3(.05, .05, .02), mat(Color("#ffe040"), .3, 0, Color("#ffd000")), Vector3(.06, .16, -.125))
	box(r.head, Vector3(.14, .04, .02), mat(Color("#2a0a0a")), Vector3(0, .06, -.125))
	if type == 3: box(r.upper, Vector3(.62, .14, .36), skin, Vector3(0, .62, 0))
	if type == 5:
		for sx in [-1, 0, 1]: box(r.upper, Vector3(.12, .24, .08), mat(Color("#ff5a1a"), .4, 0, Color("#ff4a00")), Vector3(sx * .16, .3, -.17))
		box(r.upper, Vector3(.5, .06, .3), mat(Color("#222")), Vector3(0, .12, -.01))
	if type == 4:
		for sx in [-1, 1]:
			var c := MeshInstance3D.new(); var cm := CylinderMesh.new(); cm.top_radius = 0.0; cm.bottom_radius = .07; cm.height = .3; c.mesh = cm; c.material_override = skin; c.position = Vector3(sx * .3, .75, 0); r.upper.add_child(c)
	r.armL = _limb(r.upper, Vector3(-.34 * bulk, .55, 0), Vector3(.15, .6, .15), skin, -.25); r.armR = _limb(r.upper, Vector3(.34 * bulk, .55, 0), Vector3(.15, .6, .15), skin, -.25)
	return r

# ---------- Superviviente con modelo 3D riggeado (Rochelle, glb) animado por código ----------
class Surv extends Rig:
	var sk: Skeleton3D
	var inst: Node3D
	var M := Basis.IDENTITY
	var bid := {}
	var rq := {}
	var gbas := {}
	var reload_t := 0.0
	const HEIGHT_UNITS := 65.3
	func setup(tint: Color) -> void:
		var ps: PackedScene = load("res://assets/rochelle.glb"); inst = ps.instantiate()
		body = Node3D.new(); add_child(body)
		var holder := Node3D.new(); holder.scale = Vector3.ONE * (1.8 / HEIGHT_UNITS); holder.rotation.y = PI; body.add_child(holder); holder.add_child(inst)
		sk = inst.find_children("*", "Skeleton3D", true, false)[0]
		var n: Node = sk; var t := Transform3D.IDENTITY
		while n != inst and n != null:
			if n is Node3D: t = (n as Node3D).transform * t
			n = n.get_parent()
		M = t.basis.orthonormalized()
		for i in sk.get_bone_count():
			var bn := sk.get_bone_name(i); bid[bn] = i
			rq[i] = sk.get_bone_rest(i).basis.get_rotation_quaternion(); gbas[i] = sk.get_bone_global_rest(i).basis.orthonormalized()
		for mi in inst.find_children("*", "MeshInstance3D", true, false):
			var m := mi as MeshInstance3D; m.cast_shadow = GeometryInstance3D.SHADOW_CASTING_SETTING_ON
			for s in m.mesh.get_surface_count():
				var mat := m.get_active_material(s)
				if mat is StandardMaterial3D:
					var d := (mat as StandardMaterial3D).duplicate() as StandardMaterial3D; d.albedo_color = tint; m.set_surface_override_material(s, d)
		upper = Node3D.new(); head = Node3D.new(); legL = Node3D.new(); legR = Node3D.new(); armL = Node3D.new(); armR = Node3D.new()
	func find(part: String) -> int:
		for k in bid: if String(k).contains(part): return bid[k]
		return -1
	func rot(part: String, axes: Array) -> void:   # axes: [[eje_modelo, ángulo], ...]
		var i := find(part)
		if i < 0: return
		var q := Quaternion.IDENTITY
		for a in axes:
			var al: Vector3 = ((gbas[i] as Basis).inverse() * (M.inverse() * (a[0] as Vector3))).normalized()
			q = q * Quaternion(al, a[1])
		sk.set_bone_pose_rotation(i, (rq[i] as Quaternion) * q)
	func set_gun(key: String) -> void:
		if gun_key == key: return
		gun_key = key
		if gun_node: gun_node.queue_free()
		gun_node = null
		if key == "": return
		gun_node = Gfx.gun(key); add_child(gun_node)
	var ap: AnimationPlayer
	var cur := ""
	var yaw_off := 0.0
	func _ensure_ap() -> void:
		if ap != null: return
		ap = AnimationPlayer.new(); inst.add_child(ap); ap.callback_mode_process = AnimationMixer.ANIMATION_CALLBACK_MODE_PROCESS_MANUAL
		ap.add_animation_library("", load("res://assets/survivor_anims.res"))
	func add_rot(part: String, axes: Array) -> void:   # rotación adicional sobre la pose animada
		var i := find(part)
		if i < 0: return
		var q := Quaternion.IDENTITY
		for a in axes:
			var al: Vector3 = ((gbas[i] as Basis).inverse() * (M.inverse() * (a[0] as Vector3))).normalized()
			q = q * Quaternion(al, a[1])
		sk.set_bone_pose_rotation(i, sk.get_bone_pose_rotation(i) * q)
	func animate(vel: Vector3, alive: bool, crouch: bool, dt: float, pitch := 0.0) -> void:
		kick = maxf(0.0, kick - dt * 7.0)
		_ensure_ap()
		var X := Vector3.RIGHT
		if alive:
			dead_t = 0.0; body.rotation.x = 0; body.position.y = 0.0
			var lv := global_transform.basis.inverse() * vel
			var sp := Vector2(lv.x, lv.z).length(); var fwd := -lv.z; var right := lv.x
			var air := absf(vel.y) > 2.0
			var clip := "idle"; var spd := 1.0
			var off := 0.0
			if sp > .5:
				var a := atan2(right, fwd)          # 0 = hacia delante
				var back := absf(a) > PI * .5
				off = a - signf(a) * PI if back else a
				off = clampf(off, -1.1, 1.1)
				spd = (-1.0 if back else 1.0) * clampf(sp / (3.2 if crouch else 6.0), .5, 1.5)
				clip = "crouch_walk" if crouch else ("walk" if sp < 4.6 else "jog")
			else: clip = "crouch_idle" if crouch else "idle"
			if air: clip = "jump_air"; spd = 1.0; off = 0.0
			if clip != cur: cur = clip; ap.play(clip, .18)
			ap.speed_scale = spd; ap.advance(dt)
			yaw_off = lerp_angle(yaw_off, off, minf(1.0, dt * 10.0)); (body.get_child(0) as Node3D).rotation.y = PI + yaw_off
			var p := pitch
			if gun_key == "machete" and kick > 0: add_rot("R_UpperArm", [[X, kick * 1.5], [Vector3.UP, -kick * .6]]); add_rot("Spine1", [[Vector3.UP, kick * .5]])
			add_rot("R_UpperArm", [[X, -p * .85]]); add_rot("L_UpperArm", [[X, -p * .85]])
			if gun_key != "machete" and gun_key != "":
				if kick > 0: add_rot("R_UpperArm", [[X, kick * .22]]); add_rot("L_UpperArm", [[X, kick * .18]]); add_rot("Spine2", [[X, kick * .05]])   # retroceso del disparo
				if reloading:
					reload_t += dt; var rk := sin(minf(reload_t * 2.2, PI))
					add_rot("L_UpperArm", [[X, .55 * rk]]); add_rot("L_Forearm", [[X, -.9 * rk]]); add_rot("Spine1", [[X, .12 * rk]]); add_rot("Head1", [[X, .2 * rk]])
				else: reload_t = 0.0
			add_rot("Spine1", [[X, -p * .15 - kick * .05]]); add_rot("Spine2", [[X, -p * .15]]); add_rot("Neck1", [[X, -p * .15]]); add_rot("Head1", [[X, -p * .25]])
			if gun_node:
				var hi := find("R_Hand")
				var hand_local: Vector3 = to_local((sk.global_transform * sk.get_bone_global_pose(hi)).origin)
				gun_node.position = hand_local + Vector3(0, .02, -.02); gun_node.rotation = Vector3(pitch + (.5 * sin(minf(reload_t * 2.2, PI)) if reloading else 0.0), yaw_off * .0, 0); gun_node.visible = true
		else:
			dead_t += dt; var e := minf(1.0, dead_t / .6); var ee := 1.0 - (1.0 - e) * (1.0 - e)
			body.rotation.x = ee * (PI / 2 - .05); body.position.y = ee * .13
			if gun_node: gun_node.visible = false

# ---------- Zombi con esqueleto real: mismo rig que el superviviente, pose encorvada, brazos al frente ----------
class ZSurv extends Surv:
	var t := 0.0
	var ztype := 1
	func animate(vel: Vector3, alive: bool, crouch: bool, dt: float, pitch := 0.0) -> void:
		kick = maxf(0.0, kick - dt * 3.5); _ensure_ap(); t += dt
		var X := Vector3.RIGHT; var Z := Vector3.BACK
		if alive:
			dead_t = 0.0; body.rotation.x = 0; body.position.y = 0.0
			var sp := Vector2(vel.x, vel.z).length()
			var clip := "idle"
			if sp > .4: clip = "walk" if sp < 3.4 else "jog"
			if clip != cur: cur = clip; ap.play(clip, .2)
			ap.speed_scale = clampf(sp / 3.2, .5, 1.4) if sp > .4 else .6
			ap.advance(dt)
			(body.get_child(0) as Node3D).rotation.y = PI
			var sw := sin(t * (3.0 if sp < 3.4 else 6.0)) * .18
			var lunge := kick if kick > 0 else 0.0
			var hunch := .35 + (.25 if ztype == 2 else 0.0) + lunge * .5
			if stagger > 0:
				stagger -= dt; hunch += .6; add_rot("Head1", [[X, .5]])
			# brazos extendidos al frente (+PI/2 sobre X) con vaivén, torso encorvado, cabeza ladeada
			add_rot("R_UpperArm", [[X, -(.5 + sw - lunge * .5)]]); add_rot("L_UpperArm", [[X, -(.4 - sw - lunge * .5)]])
			add_rot("R_Forearm", [[X, .55]]); add_rot("L_Forearm", [[X, .5]])
			add_rot("Spine1", [[X, hunch * .5], [Z, sw * .6]]); add_rot("Spine2", [[X, hunch * .5]])
			add_rot("Neck1", [[Z, .25 + sw * .5]]); add_rot("Head1", [[Z, .15], [X, .1]])
		else:
			dead_t += dt; var e := minf(1.0, dead_t / .7); var ee := 1.0 - (1.0 - e) * (1.0 - e)
			body.rotation.x = ee * (PI / 2 - .05); body.position.y = ee * .13

static func zombie_skel(type: int) -> Rig:
	var tints := [Color("#6f8a58"), Color("#8a9a50"), Color("#4a6a58"), Color("#6a6a44"), Color("#a86a3a")]
	var r := ZSurv.new(); r.zombie = true; r.ztype = type; r.setup(tints[type - 1])
	var sc: float = D.ZT[type].scale; r.scale = Vector3.ONE * sc * (1.12 if type == 3 else 1.0)
	if type == 3: r.scale.x *= 1.25; r.scale.z *= 1.25
	if type == 5:
		for sx in [-1, 0, 1]: box(r.body, Vector3(.1, .2, .06), mat(Color("#ff5a1a"), .4, 0, Color("#ff4a00")), Vector3(sx * .14, 1.3, -.17))
	return r

static func survivor(tint: Color) -> Rig:
	var r := Surv.new(); r.setup(tint); return r
