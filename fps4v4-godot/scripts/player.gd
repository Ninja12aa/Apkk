class_name Player
extends Actor
var money := 500
var dmg_lvl := 0
var wkey := "rifle"
var ammo := {}
var reload_t := 0.0
var fire_t := 0.0
var spread_add := 0.0
var view_yaw := -PI / 2   # mira hacia +X
var view_pitch := 0.0
var kills := 0
var was_fire := false
var step_d := 0.0
var jump_vel := 0.0
var swings := 0
var grenades := 3
var burst_left := 0

func init(n: String) -> void:
	pname = n; setup_body(); rig = Gfx.survivor(Color.WHITE); add_child(rig); add_to_group("humans")
	refill(); rig.set_gun(wkey); armor = 0

func refill() -> void:
	grenades = 3; burst_left = 0
	for k in D.ORDER: ammo[k] = {"mag": D.weapons[k].mag, "res": D.weapons[k].reserve}

func w() -> Dictionary: return D.weapons[wkey]
func select(k: String) -> void:
	if k == wkey or not alive: return
	wkey = k; reload_t = 0.0; rig.set_gun(k); g.sfx.play2d("click", -6.0, 1.4); g.hud.refresh_hotbar()

func take_hit(d: float, _head: bool, _by: Actor, _pos: Vector3) -> void:
	if not alive: return
	apply_damage(d); g.on_player_hurt(_by)
	if hp <= 0:
		alive = false
		hp = 0
		collision_layer = 0
		g.on_human_down(self)

func revive(pos: Vector3) -> void:
	alive = true; hp = max_hp; armor = maxf(armor, 0.0); global_position = pos; velocity = Vector3.ZERO; collision_layer = 2; refill(); reload_t = 0.0; rig.set_gun(wkey)

func _physics_process(dt: float) -> void:
	view_yaw -= Ctl.look.x; view_pitch = clampf(view_pitch - Ctl.look.y, -1.25, 1.25); Ctl.look = Vector2.ZERO
	yaw = view_yaw; rotation.y = yaw
	crouch = Ctl.crouch
	if alive and g.phase != "over":
		var f := Ctl.move.y; var s := Ctl.move.x
		var sy := sin(yaw); var cy := cos(yaw)
		var wish := Vector3(-sy * f + cy * s, 0, -cy * f - sy * s)
		if wish.length() > 1.0: wish = wish.normalized()
		var base := 3.0 if crouch else (8.0 if Ctl.sprint and f > .3 else 6.0)
		var sp := base * (.65 if Ctl.ads else 1.0) * float(w().speed)
		var k := minf(1.0, (14.0 if is_on_floor() else 3.0) * dt)
		velocity.x += (wish.x * sp - velocity.x) * k; velocity.z += (wish.z * sp - velocity.z) * k
		if Ctl.jump and is_on_floor() and not crouch: velocity.y = 8.2
		if Ctl.slot > 0:
			select(D.ORDER[Ctl.slot - 1])
			Ctl.slot = 0
		if Ctl.cycle != 0:
			var i := (D.ORDER.find(wkey) + Ctl.cycle + D.ORDER.size()) % D.ORDER.size(); Ctl.cycle = 0; select(D.ORDER[i])
		if Ctl.reload_req:
			Ctl.reload_req = false
			start_reload("key")
		if Ctl.grenade:
			Ctl.grenade = false
			g.throw_grenade(self)
		fire_t -= dt; spread_add = maxf(0.0, spread_add - dt * .05)
		var ww := w()
		if reload_t > 0:
			reload_t -= dt
			if reload_t <= 0:
				var a: Dictionary = ammo[wkey]; var take := mini(ww.mag - a.mag, a.res); a.mag += take; a.res -= take; g.hud.refresh_hotbar()
		if burst_left > 0 and fire_t <= 0 and reload_t <= 0:
			shoot_one()
			burst_left -= 1
			fire_t = ww.burst_gap if burst_left == 0 else ww.rate
		var want: bool = Ctl.fire and (ww.auto or not was_fire) and burst_left == 0
		if want and fire_t <= 0 and reload_t <= 0 and g.cursor_ok(): try_fire()
		was_fire = Ctl.fire
		if is_on_floor() and Vector2(velocity.x, velocity.z).length() > 4.5 and not crouch:
			step_d += Vector2(velocity.x, velocity.z).length() * dt
			if step_d > 2.2:
				step_d = 0
				g.sfx.play("step", global_position, -8.0)
	else:
		velocity.x = move_toward(velocity.x, 0, 20 * dt); velocity.z = move_toward(velocity.z, 0, 20 * dt)
	velocity.y = velocity.y - GRAV * dt if not is_on_floor() else minf(velocity.y, 0.0)
	move_and_slide()
	rig.reloading = reload_t > 0
	rig.animate(velocity, alive, crouch, dt, view_pitch)

func start_reload(tag: String = "") -> void:
	var a: Dictionary = ammo[wkey]
	if reload_t > 0 or a.mag >= w().mag or a.res <= 0: return
	reload_t = w().reload * (0.78 if a.mag > 0 else 1.0); burst_left = 0; g.sfx.play2d("reload", -4.0)

func try_fire() -> void:
	if fire_t > 0.0: return
	if w().get("melee", false):
		fire_t = w().rate; rig.kick = 1.0; swings += 1; g.melee(self); return
	var a0: Dictionary = ammo[wkey]
	if a0.mag <= 0:
		fire_t = .25; g.sfx.play2d("click"); start_reload("empty"); return
	shoot_one()
	if w().has("burst"):
		burst_left = int(w().burst) - 1
		fire_t = w().rate
	else: fire_t = w().rate

func shoot_one() -> void:
	var a: Dictionary = ammo[wkey]
	if a.mag <= 0:
		burst_left = 0
		start_reload("shot0")
		return
	a.mag -= 1; rig.kick = 1.0
	var sp: float = w().spread + w().moveSpread * minf(1.0, Vector2(velocity.x, velocity.z).length() / 6.0) + spread_add
	if Ctl.ads: sp *= .5
	if crouch: sp *= .7
	if not is_on_floor(): sp += .03
	spread_add += w().recoil * .4
	view_pitch += w().recoil * (3.0 if Ctl.ads else 4.5) * (.7 + randf() * .6); view_yaw += randf_range(-1, 1) * w().recoil * .8
	g.player_shoot(self, sp)
	if a.mag == 0:
		burst_left = 0
		start_reload("last")
