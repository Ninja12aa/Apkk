class_name Ally
extends Actor
# Aliado controlado por IA: sigue al jugador y dispara a los zombis.
var wkey := "rifle"
var fire_t := 0.0
var offset := Vector3.ZERO
var path := PackedVector3Array()
var path_i := 0
var repath_t := 0.0
var tgt: Zombie
var think_t := 0.0
var kills := 0

func init(n: String, tint: Color, w: String, ang: float) -> void:
	pname = n; wkey = w; setup_body(); rig = Gfx.survivor(tint.lightened(.55)); add_child(rig); rig.set_gun(w); max_hp = 100; hp = 100; armor = 50
	offset = Vector3(cos(ang), 0, sin(ang)) * 3.2; add_to_group("humans")

func take_hit(d: float, _head: bool, _by: Actor, _pos: Vector3) -> void:
	if not alive: return
	apply_damage(d)
	if hp <= 0: alive = false; collision_layer = 0; g.sfx.play("hurt", global_position, 0.0, .8); g.on_human_down(self)

func revive(pos: Vector3) -> void:
	alive = true; hp = max_hp; armor = 50; global_position = pos; velocity = Vector3.ZERO; collision_layer = 2

func _physics_process(dt: float) -> void:
	rig.animate(velocity, alive, false, dt, 0.0)
	if not alive: return
	if g.phase == "over": return
	fire_t -= dt; think_t -= dt
	if think_t <= 0:
		think_t = .25; tgt = null; var best := 1e9
		for z in get_tree().get_nodes_in_group("zombies"):
			var d: float = global_position.distance_to(z.global_position)
			if d < 45 and d < best and g.los(global_position + Vector3(0, 1.5, 0), z.global_position + Vector3(0, 1.2, 0)): best = d; tgt = z
	var wish := Vector3.ZERO
	var pl: Actor = g.player if (g.player and g.player.alive) else null
	if tgt and is_instance_valid(tgt) and tgt.alive:
		var to := tgt.global_position - global_position; to.y = 0; yaw = lerp_angle(yaw, face_dir(to), minf(1.0, dt * 10.0))
		var dist := to.length()
		if dist < 7.0: wish = -to.normalized() * .8
		if fire_t <= 0 and absf(angle_difference(yaw, face_dir(to))) < .12:
			fire_t = D.weapons[wkey].rate * 1.8 + randf() * .1; g.ally_shoot(self, tgt); rig.kick = 1.0
	if wish == Vector3.ZERO:
		var goal: Vector3 = (pl.global_position + offset) if pl else global_position
		var to := goal - global_position; to.y = 0
		if to.length() > 2.2:
			repath_t -= dt
			if repath_t <= 0 or path_i >= path.size(): repath_t = 1.2; path = g.world.path(global_position, goal); path_i = 0
			while path_i < path.size() and Vector2(path[path_i].x - global_position.x, path[path_i].z - global_position.z).length() < 1.0: path_i += 1
			if path_i < path.size(): wish = (path[path_i] - global_position); wish.y = 0; wish = wish.normalized() * minf(1.0, to.length() / 4.0 + .3)
			if not (tgt and is_instance_valid(tgt) and tgt.alive) and wish.length() > .1: yaw = lerp_angle(yaw, face_dir(wish), minf(1.0, dt * 8.0))
	rotation.y = yaw
	velocity.x = lerpf(velocity.x, wish.x * 5.5, minf(1.0, dt * 10.0)); velocity.z = lerpf(velocity.z, wish.z * 5.5, minf(1.0, dt * 10.0))
	velocity.y = velocity.y - GRAV * dt if not is_on_floor() else 0.0
	move_and_slide()
