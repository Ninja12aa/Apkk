class_name Zombie
extends Actor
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

func init(t: int, scale_stats: float) -> void:
	type = t; var z: Dictionary = D.ZT[t]
	max_hp = z.hp * scale_stats; hp = max_hp; spd = z.speed * (1.0 + (scale_stats - 1.0) * .3); dmg = z.dmg * scale_stats; atk_cd = z.atk; reward = z.reward
	setup_body(1.8 * z.scale); pname = z.name
	rig = Gfx.zombie(t); add_child(rig)
	if z.scale != 1.0: shape.radius = .4  # el radio no escala: evita atascos
	add_to_group("zombies")

func take_hit(d: float, head: bool, by: Actor, pos: Vector3) -> void:
	if not alive: return
	hp -= d; g.on_zombie_hit(self, d, head, by, pos)
	var dirx := (global_position - by.global_position); dirx.y = 0; knock += dirx.normalized() * (0.5 if type >= 3 else 1.6)
	if hp <= 0:
		alive = false; remove_t = 3.5; remove_from_group("zombies"); collision_layer = 0
		g.on_zombie_kill(self, by, head)

func _physics_process(dt: float) -> void:
	rig.animate(velocity, alive, false, dt)
	if not alive:
		remove_t -= dt
		if remove_t < 0: queue_free()
		return
	groan_t -= dt
	if groan_t < 0 and g.player and global_position.distance_to(g.player.global_position) < 34:
		groan_t = 4.0 + randf() * 5.0; g.sfx.play("roar" if type >= 3 else "groan", global_position + Vector3(0, 1.6, 0), 2.0, 1.0 if type < 3 else .7)
	var tgt: Actor = g.nearest_human(global_position)
	var wish := Vector3.ZERO
	if tgt:
		var to := tgt.global_position - global_position; to.y = 0; var d := to.length()
		if d < 1.5 + .3 * D.ZT[type].scale:
			yaw = face_dir(to); atk_t -= dt
			if atk_t <= 0:
				atk_t = atk_cd; rig.kick = 1.0; g.sfx.play("thump", global_position + Vector3(0, 1, 0), 0.0, .8)
				tgt.take_hit(dmg, false, self, tgt.global_position)
		else:
			atk_t = minf(atk_t, atk_cd * .5)
			repath_t -= dt
			if d < 9.0 and g.los(global_position + Vector3(0, 1, 0), tgt.global_position + Vector3(0, 1, 0)):
				wish = to.normalized(); path = PackedVector3Array()
			else:
				if repath_t <= 0 or path_i >= path.size():
					repath_t = randf_range(1.0, 1.8); path = g.world.path(global_position, tgt.global_position); path_i = 0
				while path_i < path.size() and Vector2(path[path_i].x - global_position.x, path[path_i].z - global_position.z).length() < 1.0: path_i += 1
				if path_i < path.size(): wish = path[path_i] - global_position; wish.y = 0; wish = wish.normalized()
				else: wish = to.normalized()
			for z in get_tree().get_nodes_in_group("zombies"):
				if z != self:
					var o: Vector3 = global_position - z.global_position; o.y = 0; var dd := o.length()
					if dd < 1.1 and dd > .01: wish += o / dd * (1.1 - dd) * 1.6
			if wish.length() > .01: yaw = lerp_angle(yaw, face_dir(wish), minf(1.0, dt * 9.0)); wish = wish.normalized()
	rotation.y = yaw
	var target_v := wish * spd + knock; knock = knock.move_toward(Vector3.ZERO, dt * 14.0)
	velocity.x = lerpf(velocity.x, target_v.x, minf(1.0, dt * 10.0)); velocity.z = lerpf(velocity.z, target_v.z, minf(1.0, dt * 10.0))
	velocity.y = velocity.y - GRAV * dt if not is_on_floor() else 0.0
	move_and_slide()
