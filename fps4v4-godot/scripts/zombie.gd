class_name Zombie
extends Actor
# Zombi con máquina de estados: percepción (vista/proximidad/oído), búsqueda, investigación, tambaleo, ataque en grupo.
enum S { IDLE, PATROL, DETECT, CHASE, ATTACK, SEARCH, INVESTIGATE, STAGGER, DEAD }
var state := S.IDLE
var state_t := 0.0
var type := 1
var spd := 3.0
var dmg := 10.0
var atk_cd := .9
var atk_t := 0.0
var reward := 70
var path := PackedVector3Array()
var path_i := 0
var repath_t := 0.0
var remove_t := 0.0
var groan_t := randf() * 5.0
var knock := Vector3.ZERO
var target: Actor
var goal := Vector3.ZERO          # destino actual (último punto conocido / ruido / patrulla)
var lose_t := 0.0
var perceive_t := randf() * .25
var slot := randf() * TAU         # posición angular para rodear al objetivo
var look_dir := 0.0
var exploded := false

func init(t: int, scale_stats: float) -> void:
	type = t; var z: Dictionary = D.ZT[t]
	max_hp = z.hp * scale_stats; hp = max_hp; spd = z.speed * (1.0 + (scale_stats - 1.0) * .3); dmg = z.dmg * scale_stats; atk_cd = z.atk; reward = z.reward
	setup_body(1.8 * z.scale); pname = z.name
	rig = Gfx.zombie_skel(t); add_child(rig)
	add_to_group("zombies")
	state = S.IDLE if randf() < .35 else S.PATROL; state_t = randf_range(1.0, 4.0)

# ---------------- Eventos ----------------
func hear(pos: Vector3, radius: float) -> void:
	if state in [S.CHASE, S.ATTACK, S.STAGGER, S.DEAD, S.DETECT]: return
	if global_position.distance_to(pos) < radius and randf() < .8:
		goal = pos; go_state(S.INVESTIGATE)

func alert_to(t: Actor) -> void:
	if state in [S.CHASE, S.ATTACK, S.STAGGER, S.DEAD, S.DETECT]: return
	target = t; go_state(S.DETECT, false)

func take_hit(d: float, head: bool, by: Actor, pos: Vector3) -> void:
	if state == S.DEAD: return
	hp -= d; g.on_zombie_hit(self, d, head, by, pos)
	var dirx := (global_position - by.global_position); dirx.y = 0; knock += dirx.normalized() * (0.5 if type >= 3 else 1.6)
	if hp <= 0:
		_die(by, head); return
	if by is Actor and not (by is Zombie) and state != S.ATTACK and state != S.CHASE:
		target = by; go_state(S.DETECT); state_t = .15
	# tambaleo con impactos fuertes (no el jefe)
	var thr := 100.0 if type == 3 else 28.0
	if type != 4 and (d >= thr or (head and randf() < .6)) and state != S.STAGGER:
		go_state(S.STAGGER); rig.stagger = .45

func _die(by: Actor, head: bool) -> void:
	go_state(S.DEAD); remove_t = 3.5; remove_from_group("zombies"); collision_layer = 0
	g.on_zombie_kill(self, by, head)
	if type == 5 and not exploded: _explode(by)

func _explode(by: Actor) -> void:
	exploded = true; g.explode(global_position + Vector3(0, 1, 0), 5.5, 70.0, by, true, true)

func go_state(s: int, scream: bool = true) -> void:
	state = s; state_t = 0.0
	if s == S.DETECT and scream:
		g.sfx.play("roar" if type >= 3 else "groan", global_position + Vector3(0, 1.6, 0), 3.0, 1.2 if type == 2 else 1.0)
		for z in get_tree().get_nodes_in_group("zombies"):   # el grito alerta a los cercanos
			if z != self and z.global_position.distance_to(global_position) < 12.0 and target: z.alert_to(target)
	if s == S.SEARCH: look_dir = yaw

# ---------------- Percepción ----------------
func _sees(h: Actor) -> bool:
	var to := h.global_position - global_position; to.y = 0; var d := to.length()
	if g.horde_alert and d < 90.0: return true     # oleada ya alertada: saben dónde estáis
	if d < 5.0: return true                        # proximidad / olfato
	if d > 28.0: return false
	var fwd := Vector3(-sin(yaw), 0, -cos(yaw))
	if fwd.angle_to(to) > 1.25: return false       # cono de visión de ~140°
	return g.los(global_position + Vector3(0, 1.4, 0), h.global_position + Vector3(0, 1.3, 0))

func _best_seen() -> Actor:
	var best: Actor = null; var bd := 1e9
	for h in g.humans():
		var d: float = global_position.distance_squared_to(h.global_position)
		if d < bd and _sees(h): bd = d; best = h
	return best

# ---------------- Movimiento ----------------
func _steer(goal_pos: Vector3, dt: float, direct: bool) -> Vector3:
	var to := goal_pos - global_position; to.y = 0
	if direct: return to.normalized()
	repath_t -= dt
	if repath_t <= 0 or path_i >= path.size():
		repath_t = randf_range(1.0, 1.8); path = g.world.path(global_position, goal_pos); path_i = 0
	while path_i < path.size() and Vector2(path[path_i].x - global_position.x, path[path_i].z - global_position.z).length() < .8: path_i += 1
	if path_i < path.size():
		var w := path[path_i] - global_position; w.y = 0; return w.normalized()
	return to.normalized()

func _physics_process(dt: float) -> void:
	rig.animate(velocity, state != S.DEAD, false, dt)
	if state == S.DEAD:
		remove_t -= dt
		if remove_t < 0: queue_free()
		return
	state_t += dt; groan_t -= dt; perceive_t -= dt
	if groan_t < 0 and g.player and global_position.distance_to(g.player.global_position) < 34:
		groan_t = 4.0 + randf() * 5.0; g.sfx.play("roar" if type >= 3 else "groan", global_position + Vector3(0, 1.6, 0), 2.0, 1.0 if type < 3 else .7)
	var wish := Vector3.ZERO; var speed_mul := 1.0
	var tvalid := target != null and is_instance_valid(target) and target.alive
	if not tvalid and state in [S.CHASE, S.ATTACK, S.DETECT]: target = null; go_state(S.SEARCH)
	# percepción periódica
	if perceive_t <= 0:
		perceive_t = .25
		if state in [S.IDLE, S.PATROL, S.SEARCH, S.INVESTIGATE]:
			var s := _best_seen()
			if s: target = s; go_state(S.DETECT)
		elif state == S.CHASE or state == S.ATTACK:
			var s2 := _best_seen()
			if s2:
				lose_t = 0.0; goal = s2.global_position
				if target == null or s2 != target and s2.global_position.distance_to(global_position) < target.global_position.distance_to(global_position) * .6: target = s2   # cambio de objetivo
			else: lose_t += .25
			if lose_t > 3.0 and target and target.global_position.distance_to(global_position) > 8.0: goal = target.global_position; go_state(S.SEARCH)
	match state:
		S.IDLE:
			if state_t > 3.0: go_state(S.PATROL); goal = _patrol_point()
		S.PATROL:
			speed_mul = .45
			if goal == Vector3.ZERO: goal = _patrol_point()
			if global_position.distance_to(goal) < 2.0 or state_t > 14.0: go_state(S.IDLE); goal = Vector3.ZERO
			else: wish = _steer(goal, dt, false)
		S.DETECT:
			var to := (target.global_position if target else global_position) - global_position; to.y = 0
			if to.length() > .1: yaw = lerp_angle(yaw, face_dir(to), minf(1.0, dt * 8.0))
			if state_t > .6: lose_t = 0.0; go_state(S.CHASE)
		S.CHASE:
			var to := target.global_position - global_position; to.y = 0; var d := to.length()
			var reach: float = 1.5 + .3 * D.ZT[type].scale
			if d < reach: go_state(S.ATTACK)
			else:
				goal = target.global_position
				if d < 9.0 and g.los(global_position + Vector3(0, 1, 0), target.global_position + Vector3(0, 1, 0)):
					# rodear: varios zombis se reparten alrededor del objetivo
					var ring := target.global_position + Vector3(cos(slot), 0, sin(slot)) * clampf(d * .35, 1.6, 3.2)
					wish = (ring - global_position); wish.y = 0; wish = wish.normalized() if d > 3.2 else to.normalized()
					path = PackedVector3Array()
				else: wish = _steer(goal, dt, false)
		S.ATTACK:
			var to := target.global_position - global_position; to.y = 0; var d := to.length()
			yaw = face_dir(to); atk_t -= dt
			if d > 1.5 + .3 * D.ZT[type].scale + .5: go_state(S.CHASE)
			elif atk_t <= 0:
				atk_t = atk_cd; rig.kick = 1.0; g.sfx.play("thump", global_position + Vector3(0, 1, 0), 0.0, .8)
				if type == 5: _explode(target); hp = 0; _die(target, false); return
				target.take_hit(dmg, false, self, target.global_position)
		S.SEARCH:
			speed_mul = .7
			if goal != Vector3.ZERO and global_position.distance_to(goal) > 2.0 and state_t < 8.0: wish = _steer(goal, dt, false)
			else:
				look_dir += dt * 1.6; yaw = look_dir     # mira alrededor
				if state_t > 11.0 or (goal != Vector3.ZERO and state_t > 4.0 and global_position.distance_to(goal) <= 2.0 and state_t > 6.0): goal = _patrol_point(); go_state(S.PATROL)
		S.INVESTIGATE:
			speed_mul = .85
			if global_position.distance_to(goal) > 2.0 and state_t < 10.0: wish = _steer(goal, dt, false)
			else: go_state(S.SEARCH)
		S.STAGGER:
			if state_t > .45: go_state(S.CHASE if target else S.SEARCH)
	if wish.length() > .01 and state != S.STAGGER:
		for z in get_tree().get_nodes_in_group("zombies"):
			if z != self:
				var o: Vector3 = global_position - z.global_position; o.y = 0; var dd := o.length()
				if dd < 1.1 and dd > .01: wish += o / dd * (1.1 - dd) * 1.6
		yaw = lerp_angle(yaw, face_dir(wish), minf(1.0, dt * 9.0)); wish = wish.normalized()
	elif state == S.STAGGER: wish = Vector3.ZERO
	rotation.y = yaw
	var move_speed := spd * speed_mul * (1.15 if g.horde_alert and state == S.CHASE else 1.0)
	var target_v := wish * move_speed + knock; knock = knock.move_toward(Vector3.ZERO, dt * 14.0)
	velocity.x = lerpf(velocity.x, target_v.x, minf(1.0, dt * 10.0)); velocity.z = lerpf(velocity.z, target_v.z, minf(1.0, dt * 10.0))
	velocity.y = velocity.y - GRAV * dt if not is_on_floor() else 0.0
	move_and_slide()

func _patrol_point() -> Vector3:
	for k in 12:
		var a := randf() * TAU; var r := randf_range(8.0, 22.0)
		var p := global_position + Vector3(cos(a), 0, sin(a)) * r
		if g.world.is_walkable(p.x, p.z): return Vector3(p.x, 0, p.z)
	return global_position
