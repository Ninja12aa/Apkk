class_name Game
extends Node3D
signal finished
var world: World
var sfx: Sfx
var hud
var cam: Camera3D
var player: Player
var allies: Array[Ally] = []
var phase := "prep"      # prep | live | over
var wave := 0
var prep_t := 0.0
var queue: Array = []
var total := 0
var spawn_t := 0.0
var zkills := 0
var diff := 1.0
var tps := true
var ads_blend := 0.0
var ads_hold := 0.0
var shake := 0.0
var muzzle_light: OmniLight3D
var cam_dist := 3.0
var spectate_i := 0
var sniper_scope := false
var horde_alert := false
var live_t := 0.0
var dbg_top := "--top" in OS.get_cmdline_user_args()
var dbg_side := "--side" in OS.get_cmdline_user_args()
var dbg_face := "--face" in OS.get_cmdline_user_args()

func start(name_: String, difficulty: float, third: bool) -> void:
	diff = difficulty; tps = third
	D.load_all()
	world = World.new(); add_child(world); world.build()
	sfx = Sfx.new(); add_child(sfx)
	cam = Camera3D.new(); cam.fov = 75; cam.near = .05; cam.far = 260; add_child(cam); cam.make_current()
	muzzle_light = OmniLight3D.new(); muzzle_light.light_color = Color("#ffcc66"); muzzle_light.omni_range = 7; muzzle_light.light_energy = 0.0; add_child(muzzle_light)
	player = Player.new(); player.g = self; add_child(player); player.init(name_)
	var sp = D.map.spawns[0]
	player.global_position = Vector3(sp[0][0], .05, sp[0][1]); player.view_yaw = spawn_yaw(); player.yaw = spawn_yaw()
	var names := ["Bot Rex", "Bot Nova", "Bot Kilo"]; var ws := ["rifle", "smg", "shotgun"]; var cols := [Color("#2f6fd0"), Color("#2fa0c0"), Color("#5a58c8")]
	for i in 3:
		var a := Ally.new(); a.g = self; add_child(a); a.init(names[i], cols[i], ws[i], i * 2.1 + .5); allies.append(a)
		a.global_position = Vector3(sp[i + 1][0], .05, sp[i + 1][1]); a.yaw = spawn_yaw()
	var HudS = load("res://scripts/hud.gd")
	hud = HudS.new(); hud.g = self; add_child(hud)
	Input.mouse_mode = Input.MOUSE_MODE_CAPTURED if not Ctl.touch else Input.MOUSE_MODE_VISIBLE
	for a in OS.get_cmdline_user_args():
		if a.begins_with("--weapon="): player.select(a.substr(9))
		if a.begins_with("--at="):
			var xy := a.substr(5).split(","); player.global_position = Vector3(float(xy[0]), .05, float(xy[1])); player.view_yaw = float(xy[2]) if xy.size() > 2 else player.view_yaw
	start_wave()
	if "--meleetest" in OS.get_cmdline_user_args():
		await get_tree().process_frame
		var z := Zombie.new(); z.g = self; add_child(z); z.init(1, 1.0); z.set_physics_process(false); z.global_position = player.global_position + Vector3(-sin(player.view_yaw), 0, -cos(player.view_yaw)) * 1.6
		print("before hp=", z.hp); melee(player); print("after hp=", z.hp, " alive=", z.alive)
	if "--showcase" in OS.get_cmdline_user_args():
		for i in 4:
			var z := Zombie.new(); z.g = self; add_child(z); z.init(i + 1, 1.0); z.global_position = Vector3(-40 + 0.0, .05, -6 + (i - 1.5) * 2.2 - 0.0); z.yaw = PI / 2; z.set_physics_process(false); z.rig.animate(Vector3(0, 0, 3), true, false, .3)
			var fw := Vector3(-sin(player.view_yaw), 0, -cos(player.view_yaw)); var rt := Vector3(fw.z * -1, 0, fw.x)
			z.global_position = player.global_position + fw * 4.5 + rt * (i - 1.5) * 1.6; z.rotation.y = player.view_yaw + PI; z.yaw = z.rotation.y
			for k in 8: z.rig.animate(Vector3(0, 0, 3), true, false, .1)

func spawn_yaw() -> float: return float(D.map.get("spawn_yaw", -PI / 2))

# ---------------- Oleadas ----------------
func humans() -> Array:
	var a: Array = []
	if player.alive: a.append(player)
	for al in allies:
		if al.alive: a.append(al)
	return a
func nearest_human(p: Vector3) -> Actor:
	var best: Actor = null; var bd := 1e9
	for h in humans():
		var d: float = p.distance_squared_to(h.global_position)
		if d < bd: bd = d; best = h
	return best
func zombie_count() -> int: return get_tree().get_nodes_in_group("zombies").size()
func zombies_left() -> int: return queue.size() + zombie_count()

func start_wave() -> void:
	horde_alert = false; live_t = 0.0
	wave += 1; phase = "prep"; prep_t = 20.0 if wave == 1 else 15.0
	if "--fast" in OS.get_cmdline_user_args(): prep_t = 2.0
	for z in get_tree().get_nodes_in_group("zombies"): z.queue_free()
	var sp = D.map.spawns[0]
	if not player.alive: player.revive(Vector3(sp[0][0], .05, sp[0][1]))
	player.hp = player.max_hp; player.refill(); player.reload_t = 0
	for i in allies.size():
		var a := allies[i]
		if not a.alive: a.revive(Vector3(sp[i + 1][0], .05, sp[i + 1][1])); a.yaw = spawn_yaw()
		a.hp = a.max_hp
	queue = build_wave(wave); total = queue.size()
	hud.banner("OLEADA %d" % wave, "Prepárate · compra con B", 3.0); sfx.play2d("wave", -2.0)
	hud.refresh_hotbar()

func build_wave(n: int) -> Array:
	var cnt := 6 + int(round(3.5 * n)); var q: Array = []
	for i in cnt:
		var r := randf(); var t := 1
		if n >= 2 and r < .22: t = 2
		elif n >= 3 and r < .30: t = 5
		elif n >= 4 and r > .93 - .01 * n: t = 3
		q.append(t)
	if n % 5 == 0: q.append(4)
	q.shuffle(); return q

func pick_spawn() -> Vector3:
	var best := Vector3.ZERO
	for k in 40:
		var p := world.random_walkable(); var ok := true
		for h in humans():
			if p.distance_to(h.global_position) < 30: ok = false; break
			if los(h.global_position + Vector3(0, 1.5, 0), p + Vector3(0, 1.5, 0)): ok = false; break
		if ok: return p
		best = p
	return best

func spawn_zombie() -> void:
	var t: int = queue.pop_back()
	var z := Zombie.new(); z.g = self; add_child(z)
	var s := (1.0 + .1 * (wave - 1)) * diff; z.init(t, s)
	z.global_position = pick_spawn() + Vector3(0, .05, 0); z.yaw = randf() * TAU
	z.groan_t = randf() * 3.0
	if t == 4: hud.banner("¡JEFE!", "Un zombi enorme se acerca", 3.0); sfx.play2d("wave", 2.0, .6)

func _process(dt: float) -> void:
	read_input(dt)
	if phase == "prep":
		prep_t -= dt
		if prep_t <= 0: phase = "live"; spawn_t = 0.0; hud.banner("¡LLEGAN LOS ZOMBIS!", "", 1.6); hud.close_shop()
	elif phase == "live":
		live_t += dt
		if live_t > 25.0 and not horde_alert: horde_alert = true; hud.msg("¡Los zombis os han localizado!", 2.5)
		spawn_t -= dt
		if queue.size() > 0 and spawn_t <= 0 and zombie_count() < mini(24, 10 + 2 * wave): spawn_zombie(); spawn_t = maxf(.35, 1.1 - .05 * wave)
		if queue.is_empty() and zombie_count() == 0: end_wave()
	muzzle_light.light_energy = maxf(0.0, muzzle_light.light_energy - dt * 60.0)
	if dbg_face and player.alive:
		var nz: Actor = null; var bd := 1e9
		for z in get_tree().get_nodes_in_group("zombies"):
			var dd: float = player.global_position.distance_to(z.global_position)
			if dd < bd: bd = dd; nz = z
		if nz:
			var to := nz.global_position + Vector3(0, 1, 0) - (player.global_position + Vector3(0, 1.5, 0)); player.view_yaw = atan2(-to.x, -to.z); player.view_pitch = asin(to.normalized().y)
	aim_assist(dt)
	update_camera(dt)

func end_wave() -> void:
	var bonus := 200 + 60 * wave; player.money += bonus
	hud.banner("OLEADA SUPERADA", "+$%d" % bonus, 2.5); sfx.play2d("wave", -4.0, 1.4)
	await get_tree().create_timer(2.5).timeout
	if phase != "over": start_wave()

func on_human_down(a: Actor) -> void:
	if a == player: hud.msg("Has caído. Tus aliados siguen luchando…", 3.0)
	if humans().is_empty() and phase != "over":
		phase = "over"; Input.mouse_mode = Input.MOUSE_MODE_VISIBLE; hud.game_over(wave, zkills)

func on_player_hurt(by: Actor) -> void:
	hud.hurt(by.global_position if by else Vector3.ZERO); sfx.play2d("hurt", -4.0); shake = .25

func on_zombie_hit(z: Zombie, _d: float, head: bool, by: Actor, pos: Vector3) -> void:
	impact(pos, Color("#4a8a1a"), 10 if head else 6, true)
	if by == player: hud.hitmark(head); sfx.play2d("hitmark", -6.0, 1.4 if head else 1.0)
	sfx.play("hit", pos, -2.0)

func on_zombie_kill(z: Zombie, by: Actor, head: bool) -> void:
	zkills += 1
	var rw: float = z.reward * (1.3 if head else 1.0)
	if by == player: player.money += int(rw); player.kills += 1; hud.msg("+$%d" % int(rw), 1.0)
	elif by is Ally: player.money += int(rw * .35)
	sfx.play("hurt", z.global_position + Vector3(0, 1, 0), 0.0, .6)
	impact(z.global_position + Vector3(0, 1, 0), Color("#4a8a1a"), 16, true)

# ---------------- Disparo ----------------
func los(a: Vector3, b: Vector3) -> bool:
	var q := PhysicsRayQueryParameters3D.create(a, b, 1); return get_world_3d().direct_space_state.intersect_ray(q).is_empty()

func fire_ray(shooter: Actor, origin: Vector3, dir: Vector3, wk: String, mult: float, spread: float, tracer_from: Vector3) -> void:
	var w: Dictionary = D.weapons[wk]; var rng: float = w.range; var space := get_world_3d().direct_space_state
	var right := dir.cross(Vector3.UP).normalized(); var up := right.cross(dir).normalized()
	for i in int(w.pellets):
		var d := (dir + right * randfn(0, spread) + up * randfn(0, spread)).normalized()
		var q := PhysicsRayQueryParameters3D.create(origin, origin + d * rng, 3, [shooter.get_rid()])
		var r := space.intersect_ray(q); var end: Vector3 = origin + d * rng
		if not r.is_empty():
			end = r.position; var col = r.collider
			if col is Actor:
				var a: Actor = col; var head: bool = r.position.y > a.global_position.y + a.height * .84
				var dist := origin.distance_to(r.position); var fall := 1.0 - .4 * clampf(dist / rng, 0, 1)
				a.take_hit(w.dmg * (w.head if head else 1.0) * fall * mult, head, shooter, r.position)
			else: impact(r.position, Color("#c9c1b0"), 3, false, r.normal)
		tracer(tracer_from, end)

func tracer(a: Vector3, b: Vector3) -> void:
	if a.distance_to(b) < 1.0: return
	var mi := MeshInstance3D.new(); var cm := CylinderMesh.new(); cm.top_radius = .012; cm.bottom_radius = .012; cm.height = a.distance_to(b); mi.mesh = cm
	mi.material_override = Gfx.mat(Color("#ffe9a0"), 1, 0, Color("#ffd060")); mi.material_override.shading_mode = BaseMaterial3D.SHADING_MODE_UNSHADED
	add_child(mi); mi.global_position = (a + b) / 2; mi.look_at(b, Vector3.UP if absf((b - a).normalized().y) < .99 else Vector3.RIGHT); mi.rotate_object_local(Vector3.RIGHT, PI / 2)
	get_tree().create_timer(.06).timeout.connect(mi.queue_free)

func impact(p: Vector3, c: Color, n: int, blood: bool, normal := Vector3.UP) -> void:
	var cp := CPUParticles3D.new(); cp.emitting = true; cp.one_shot = true; cp.amount = n; cp.lifetime = .5 if blood else .35; cp.explosiveness = 1.0
	var sm := SphereMesh.new(); sm.radius = .035 if blood else .02; sm.height = sm.radius * 2; sm.radial_segments = 4; sm.rings = 2; cp.mesh = sm
	var m := Gfx.mat(c, 1.0); m.shading_mode = BaseMaterial3D.SHADING_MODE_UNSHADED; cp.material_override = m
	cp.direction = normal; cp.spread = 60.0; cp.initial_velocity_min = 1.5; cp.initial_velocity_max = 4.5; cp.gravity = Vector3(0, -9, 0)
	add_child(cp); cp.global_position = p; get_tree().create_timer(.8).timeout.connect(cp.queue_free)

func flash(pos: Vector3) -> void: muzzle_light.global_position = pos; muzzle_light.light_energy = 6.0

func player_shoot(p: Player, spread: float) -> void:
	var cd := -cam.global_transform.basis.z; var cpos := cam.global_position; var w := p.w()
	var origin := p.global_position + Vector3(0, 1.05 if p.crouch else 1.55, 0)
	var target := cpos + cd * 200.0
	var q := PhysicsRayQueryParameters3D.create(cpos + cd * (cam_dist if tps_active() else 0.0), cpos + cd * 200.0, 3, [p.get_rid()])
	var r := get_world_3d().direct_space_state.intersect_ray(q)
	if not r.is_empty(): target = r.position
	var dir := (target - origin).normalized()
	if tps_active() and (target - origin).length() < 1.5: dir = cd
	var from := p.rig.muzzle_pos() if tps_active() else (cpos + cd * .8 + cam.global_transform.basis.y * -.15 + cam.global_transform.basis.x * .2)
	fire_ray(p, origin, dir, p.wkey, 1.0 + .15 * p.dmg_lvl, spread, from)
	make_noise(p.global_position, float(p.w().get("noise", 38.0)))
	sfx.play("sniper" if p.wkey == "sniper" else p.wkey, p.global_position + Vector3(0, 1.5, 0), 2.0); flash(from); shake = maxf(shake, .06 if p.wkey != "shotgun" else .14)

func make_noise(pos: Vector3, radius: float) -> void:
	for z in get_tree().get_nodes_in_group("zombies"): z.hear(pos, radius)

# Explosión con daño por distancia, línea de visión y efectos
func explode(pos: Vector3, radius: float, dmg: float, src: Actor, hurt_zombies: bool, hurt_humans: bool) -> void:
	impact(pos, Color("#ff8a1a"), 40, false); impact(pos + Vector3(0, .5, 0), Color("#555555"), 24, true)
	sfx.play("boom", pos, 6.0); flash(pos + Vector3(0, 1, 0)); muzzle_light.light_energy = 14.0; muzzle_light.omni_range = radius * 2.0
	if player: shake = maxf(shake, clampf(1.0 - player.global_position.distance_to(pos) / 25.0, 0.0, 1.0) * .6)
	make_noise(pos, 60.0)
	var targets: Array = []
	if hurt_zombies: targets.append_array(get_tree().get_nodes_in_group("zombies"))
	if hurt_humans: targets.append_array(humans())
	for t in targets:
		if t == src and not (t is Player): continue
		var c: Vector3 = t.global_position + Vector3(0, 1.0, 0); var d := pos.distance_to(c)
		if d > radius: continue
		var k := 1.0 - d / radius; if not los(pos + Vector3(0, .3, 0), c): k *= .5
		if t is Zombie: (t as Zombie).take_hit(dmg * 3.0 * k, false, src if src else player, c)
		elif t is Player and src is Player: (t as Player).take_hit(dmg * k * .35, false, src, c)     # daño propio reducido
		elif t is Actor and src is Zombie: (t as Actor).take_hit(dmg * k, false, src, c)

func throw_grenade(p: Player) -> void:
	if p.grenades <= 0 or not p.alive: return
	p.grenades -= 1; sfx.play("click", p.global_position + Vector3(0, 1.5, 0), 0.0, .7)
	var gr := RigidBody3D.new(); gr.collision_layer = 0; gr.collision_mask = 1
	var cs := CollisionShape3D.new(); var sh := SphereShape3D.new(); sh.radius = .12; cs.shape = sh; gr.add_child(cs)
	var mi := MeshInstance3D.new(); var sm := SphereMesh.new(); sm.radius = .11; sm.height = .22; mi.mesh = sm; mi.material_override = Gfx.mat(Color("#33422a"), .6, .4); gr.add_child(mi)
	var pm := PhysicsMaterial.new(); pm.bounce = .35; pm.friction = .7; gr.physics_material_override = pm
	add_child(gr)
	var fwd := -cam.global_transform.basis.z
	gr.global_position = p.global_position + Vector3(0, 1.6, 0) + fwd * .6
	gr.linear_velocity = fwd * 15.0 + Vector3(0, 4.5, 0)
	get_tree().create_timer(2.2).timeout.connect(func():
		if is_instance_valid(gr): var pos := gr.global_position; gr.queue_free(); explode(pos, 7.0, 220.0, p, true, true))

func melee(p: Player) -> void:
	var fwd := Vector3(-sin(p.view_yaw), 0, -cos(p.view_yaw)); var hits := 0; var mult := 1.0 + .15 * p.dmg_lvl
	sfx.play("thump", p.global_position + Vector3(0, 1, 0), 2.0, 1.4)
	for z in get_tree().get_nodes_in_group("zombies"):
		var to: Vector3 = z.global_position - p.global_position; to.y = 0; var d := to.length()
		if d < 2.7 and (d < .8 or fwd.angle_to(to) < 1.05) and hits < 3:
			hits += 1; var head: bool = randf() < .15
			(z as Zombie).take_hit(D.weapons.machete.dmg * mult * (1.5 if head else 1.0), head, p, z.global_position + Vector3(0, 1.2, 0))
	shake = maxf(shake, .08)

func ally_shoot(a: Ally, z: Zombie) -> void:
	var origin := a.global_position + Vector3(0, 1.5, 0); var tgt := z.global_position + Vector3(0, 1.1 * z.rig.scale.y, 0)
	var dir := (tgt - origin).normalized(); var from := a.rig.muzzle_pos()
	a.rig.kick = 1.0
	fire_ray(a, origin, dir, a.wkey, .55, .035, from)
	make_noise(a.global_position, 28.0)
	sfx.play(a.wkey, a.global_position + Vector3(0, 1.5, 0), -2.0)

# ---------------- Cámara y entrada ----------------
func tps_active() -> bool:
	if player.alive and player.wkey == "sniper" and ads_blend > .5: return false
	return tps
func read_input(dt: float) -> void:
	if not Ctl.touch:
		var f := float(Input.is_physical_key_pressed(KEY_W) or Input.is_physical_key_pressed(KEY_UP)) - float(Input.is_physical_key_pressed(KEY_S) or Input.is_physical_key_pressed(KEY_DOWN))
		var s := float(Input.is_physical_key_pressed(KEY_D)) - float(Input.is_physical_key_pressed(KEY_A))
		Ctl.move = Vector2(s, f)
		Ctl.sprint = Input.is_physical_key_pressed(KEY_SHIFT); Ctl.crouch = Input.is_physical_key_pressed(KEY_CTRL) or Input.is_physical_key_pressed(KEY_C)
		Ctl.jump = Input.is_physical_key_pressed(KEY_SPACE)
	else:
		Ctl.move = Ctl.tmove
	var cap := Input.mouse_mode == Input.MOUSE_MODE_CAPTURED
	var mf := cap and Input.is_mouse_button_pressed(MOUSE_BUTTON_LEFT); var ma := cap and Input.is_mouse_button_pressed(MOUSE_BUTTON_RIGHT)
	Ctl.fire = mf or Ctl.tfire
	if Ctl.tfire: ads_hold = .35
	else: ads_hold = maxf(0.0, ads_hold - dt)
	Ctl.ads = ma or Ctl.tads or (Ctl.fireads and ads_hold > 0 and Ctl.touch)
	ads_blend = move_toward(ads_blend, 1.0 if Ctl.ads else 0.0, dt * 8.0)

func _unhandled_input(e: InputEvent) -> void:
	if e is InputEventMouseMotion and Input.mouse_mode == Input.MOUSE_MODE_CAPTURED: Ctl.look += e.relative * 0.0022 * Ctl.sens
	elif e is InputEventMouseButton and e.pressed:
		if e.button_index == MOUSE_BUTTON_WHEEL_UP: Ctl.cycle = -1
		elif e.button_index == MOUSE_BUTTON_WHEEL_DOWN: Ctl.cycle = 1
		elif Input.mouse_mode != Input.MOUSE_MODE_CAPTURED and phase != "over" and not hud.shop_open and not hud.paused: Input.mouse_mode = Input.MOUSE_MODE_CAPTURED
	elif e is InputEventKey and e.pressed and not e.echo:
		match e.physical_keycode:
			KEY_1: Ctl.slot = 1
			KEY_2: Ctl.slot = 2
			KEY_3: Ctl.slot = 3
			KEY_4: Ctl.slot = 4
			KEY_5: Ctl.slot = 5
			KEY_6: Ctl.slot = 6
			KEY_7: Ctl.slot = 7
			KEY_8: Ctl.slot = 8
			KEY_G: Ctl.grenade = true
			KEY_Q: Ctl.cycle = 1
			KEY_R: Ctl.reload_req = true
			KEY_V: tps = not tps
			KEY_B: hud.toggle_shop()
			KEY_ESCAPE: hud.toggle_pause()

func aim_assist(dt: float) -> void:
	if not Ctl.assist or not player.alive or not (Ctl.fire or Ctl.ads): return
	var from := cam.global_position; var fwd := -cam.global_transform.basis.z; var best: Zombie = null; var ba := .22
	for z in get_tree().get_nodes_in_group("zombies"):
		var tp: Vector3 = z.global_position + Vector3(0, .9 * z.rig.scale.y, 0); var to := tp - from; var d := to.length()
		if d > 70 or d < 2: continue
		var a := fwd.angle_to(to)
		if a < ba and los(from, tp): ba = a; best = z
	if best == null: return
	var tp: Vector3 = best.global_position + Vector3(0, .9 * best.rig.scale.y, 0); var to := (tp - from).normalized()
	var ty := atan2(-to.x, -to.z); var tpch := asin(clampf(to.y, -1, 1))
	var k := minf(1.0, dt * (5.0 if Ctl.ads else 2.5))
	player.view_yaw += angle_difference(player.view_yaw, ty) * k * .6; player.view_pitch += (tpch - player.view_pitch) * k * .6

func update_camera(dt: float) -> void:
	var tgt: Actor = player
	if not player.alive:
		var al := humans()
		if al.size() > 0: tgt = al[0]
	var yaw_: float = player.view_yaw if tgt == player else tgt.yaw
	var pit: float = player.view_pitch if tgt == player else -.15
	var eye := 1.05 if (tgt == player and player.crouch) else 1.55
	var pivot := tgt.global_position + Vector3(0, eye, 0)
	var zoom: float = 1.0
	if tgt == player: zoom = lerpf(1.0, D.weapons[player.wkey].zoom * (1.0 if player.wkey != "sniper" else 1.0), ads_blend)
	var fov_t := 75.0 / zoom
	sniper_scope = tgt == player and player.wkey == "sniper" and ads_blend > .85
	if tgt != player or tps_active():
		cam.rotation = Vector3(pit, yaw_, 0)
		var basis := cam.global_transform.basis
		var back: float = lerpf(3.1, 1.9, ads_blend) if tgt == player else 4.0; var side: float = lerpf(.75, .55, ads_blend) if tgt == player else 0.0
		var want := pivot + basis.x * side + basis.y * .15 - basis.z * -back * -1.0
		want = pivot + basis.x * side + basis.y * .15 + basis.z * back
		var q := PhysicsRayQueryParameters3D.create(pivot, want, 1); var r := get_world_3d().direct_space_state.intersect_ray(q)
		if not r.is_empty(): want = r.position + (pivot - want).normalized() * .25
		cam.global_position = want; cam_dist = pivot.distance_to(want)
		if dbg_side: cam.global_position = pivot + basis.x * 2.0 + basis.z * .5 - Vector3(0, .3, 0); cam.look_at(pivot + basis.x * 0.0 - basis.z * 0.6)
		if tgt == player: player.rig.visible = true
	else:
		cam.rotation = Vector3(pit, yaw_, 0); cam.global_position = pivot; cam_dist = 0.0; player.rig.visible = false
	if shake > 0:
		shake = maxf(0.0, shake - dt * 1.5); cam.rotation += Vector3(randf_range(-1, 1), randf_range(-1, 1), 0) * shake * .03
	cam.fov = lerpf(cam.fov, fov_t, minf(1.0, dt * 12.0))
	if dbg_top: cam.global_position = Vector3(0, 125, 0); cam.rotation = Vector3(-PI / 2, 0, 0); cam.fov = 42; cam.far = 400

# ---------------- Tienda ----------------
func buy(item: String) -> bool:
	if phase != "prep": return false
	match item:
		"armor":
			if player.money < D.SHOP.armor or player.armor >= 100: return false
			player.money -= D.SHOP.armor; player.armor = 100
		"health":
			if player.money < D.SHOP.health or player.hp >= player.max_hp: return false
			player.money -= D.SHOP.health; player.hp = player.max_hp
		"damage":
			var c := D.damage_cost(player.dmg_lvl)
			if player.dmg_lvl >= 5 or player.money < c: return false
			player.money -= c; player.dmg_lvl += 1
		_: return false
	sfx.play2d("beep", -2.0, 1.3); return true

func cursor_ok() -> bool: return Ctl.touch or "--fire" in OS.get_cmdline_user_args() or Input.mouse_mode == Input.MOUSE_MODE_CAPTURED
