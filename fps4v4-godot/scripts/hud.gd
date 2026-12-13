extends CanvasLayer
var g
var c: Control
var font: Font
var shop_open := false
var paused := false
var banner_t := 0.0; var banner_a := ""; var banner_b := ""
var msg_t := 0.0; var msg_s := ""
var hit_t := 0.0; var hit_head := false
var hurt_t := 0.0
var over_panel: Control; var shop_panel: Control; var pause_panel: Control
var shop_btns := {}
var shop_money: Label
var touches := {}          # índice -> rol
var stick_o := Vector2.ZERO; var stick_p := Vector2.ZERO
var look_last := {}
var sprint_on := false
var hot_rects: Array[Rect2] = []
var btns := {}
const BTN := {"fire": "FUEGO", "ads": "APUNTAR", "jump": "SALTO", "crouch": "AGACH", "reload": "RECARG", "cycle": "ARMA", "shop": "COMPRAR", "cam": "CAMARA", "sprint": "CORRER", "grenade": "GRANADA"}

func _ready() -> void:
	layer = 5; font = ThemeDB.fallback_font
	c = Control.new(); c.set_anchors_preset(Control.PRESET_FULL_RECT); c.mouse_filter = Control.MOUSE_FILTER_IGNORE; add_child(c); c.draw.connect(_draw_hud)
	_build_panels()

func _build_panels() -> void:
	shop_panel = _panel("TIENDA DE SUPERVIVIENTES"); var vb: VBoxContainer = shop_panel.get_meta("vb")
	shop_money = Label.new(); shop_money.add_theme_font_size_override("font_size", 26); vb.add_child(shop_money)
	for k in ["armor", "health", "damage"]:
		var b := Button.new(); b.custom_minimum_size = Vector2(420, 54); b.add_theme_font_size_override("font_size", 22); vb.add_child(b); shop_btns[k] = b
		b.pressed.connect(func(): g.buy(k); _refresh_shop())
	var cb := Button.new(); cb.text = "Cerrar (B)"; cb.custom_minimum_size = Vector2(420, 48); cb.add_theme_font_size_override("font_size", 20); vb.add_child(cb); cb.pressed.connect(close_shop)
	pause_panel = _panel("PAUSA"); vb = pause_panel.get_meta("vb")
	for it in [["Continuar", func(): toggle_pause()], ["Salir al menú", func(): Input.mouse_mode = Input.MOUSE_MODE_VISIBLE; g.finished.emit()]]:
		var b := Button.new(); b.text = it[0]; b.custom_minimum_size = Vector2(380, 56); b.add_theme_font_size_override("font_size", 22); vb.add_child(b); b.pressed.connect(it[1])
	over_panel = _panel("EL EQUIPO HA CAIDO"); vb = over_panel.get_meta("vb")
	var ol := Label.new(); ol.name = "txt"; ol.add_theme_font_size_override("font_size", 26); ol.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER; vb.add_child(ol)
	var b := Button.new(); b.text = "Volver al menú"; b.custom_minimum_size = Vector2(380, 60); b.add_theme_font_size_override("font_size", 24); vb.add_child(b); b.pressed.connect(func(): g.finished.emit())

func _panel(title: String) -> Control:
	var root := Control.new(); root.set_anchors_preset(Control.PRESET_FULL_RECT); root.visible = false; add_child(root)
	var bg := ColorRect.new(); bg.color = Color(0, 0, 0, .55); bg.set_anchors_preset(Control.PRESET_FULL_RECT); root.add_child(bg)
	var cc := CenterContainer.new(); cc.set_anchors_preset(Control.PRESET_FULL_RECT); root.add_child(cc)
	var pc := PanelContainer.new(); cc.add_child(pc); var mg := MarginContainer.new(); for s in ["left", "right", "top", "bottom"]: mg.add_theme_constant_override("margin_" + s, 24)
	pc.add_child(mg); var vb := VBoxContainer.new(); vb.add_theme_constant_override("separation", 12); mg.add_child(vb)
	var t := Label.new(); t.text = title; t.add_theme_font_size_override("font_size", 32); t.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER; vb.add_child(t)
	root.set_meta("vb", vb); return root

func _refresh_shop() -> void:
	var p: Player = g.player; shop_money.text = "Dinero: $%d" % p.money
	shop_btns.armor.text = "Armadura  ($%d)" % D.SHOP.armor; shop_btns.health.text = "Botiquín  ($%d)" % D.SHOP.health
	shop_btns.damage.text = ("Mejora de daño +15%%  nivel %d/5  ($%d)" % [p.dmg_lvl, D.damage_cost(p.dmg_lvl)]) if p.dmg_lvl < 5 else "Daño al máximo"
func toggle_shop() -> void:
	if shop_open: close_shop(); return
	if g.phase != "prep": msg("La tienda abre entre oleadas", 1.5); return
	shop_open = true; shop_panel.visible = true; _refresh_shop(); Input.mouse_mode = Input.MOUSE_MODE_VISIBLE
func close_shop() -> void:
	if not shop_open: return
	shop_open = false; shop_panel.visible = false
	if not Ctl.touch and g.phase != "over" and not paused: Input.mouse_mode = Input.MOUSE_MODE_CAPTURED
func toggle_pause() -> void:
	if g.phase == "over": return
	paused = not paused; pause_panel.visible = paused; get_tree().paused = false
	if paused: Input.mouse_mode = Input.MOUSE_MODE_VISIBLE
	elif not Ctl.touch: Input.mouse_mode = Input.MOUSE_MODE_CAPTURED
func game_over(wave: int, kills: int) -> void:
	over_panel.visible = true; (over_panel.get_meta("vb") as Node).get_node("txt").text = "Llegaste hasta la oleada %d\nZombis abatidos: %d" % [wave, kills]
func banner(a: String, b: String, t: float) -> void: banner_a = a; banner_b = b; banner_t = t
func msg(s: String, t: float) -> void: msg_s = s; msg_t = t
func hitmark(head: bool) -> void: hit_t = .15; hit_head = head
func hurt(_p: Vector3) -> void: hurt_t = .45
func refresh_hotbar() -> void: pass

func _process(dt: float) -> void:
	banner_t = maxf(0.0, banner_t - dt); msg_t = maxf(0.0, msg_t - dt); hit_t = maxf(0.0, hit_t - dt); hurt_t = maxf(0.0, hurt_t - dt)
	if shop_open: _refresh_shop()
	c.queue_redraw()

# ---------------- Dibujo ----------------
func _t(s: String, p: Vector2, size: int, col := Color.WHITE, align := HORIZONTAL_ALIGNMENT_LEFT, w := -1.0) -> void:
	if align == HORIZONTAL_ALIGNMENT_CENTER: p.x -= 400.0; w = 800.0
	elif align == HORIZONTAL_ALIGNMENT_RIGHT: p.x -= 800.0; w = 800.0
	c.draw_string_outline(font, p, s, align, w, size, maxi(2, size / 8), Color(0, 0, 0, .8)); c.draw_string(font, p, s, align, w, size, col)

func _draw_hud() -> void:
	var sz := c.size; var p: Player = g.player
	if p == null: return
	if hurt_t > 0:
		var a := hurt_t / .45 * .35
		c.draw_rect(Rect2(0, 0, sz.x, 60), Color(.8, 0, 0, a)); c.draw_rect(Rect2(0, sz.y - 60, sz.x, 60), Color(.8, 0, 0, a)); c.draw_rect(Rect2(0, 0, 60, sz.y), Color(.8, 0, 0, a)); c.draw_rect(Rect2(sz.x - 60, 0, 60, sz.y), Color(.8, 0, 0, a))
	if g.sniper_scope:
		c.draw_rect(Rect2(0, 0, sz.x, sz.y), Color(0, 0, 0, .0)); var r := sz.y * .46; var cen := sz / 2
		c.draw_arc(cen, r, 0, TAU, 96, Color.BLACK, sz.x); c.draw_line(Vector2(cen.x - r, cen.y), Vector2(cen.x + r, cen.y), Color(0, 0, 0, .9), 2); c.draw_line(Vector2(cen.x, cen.y - r), Vector2(cen.x, cen.y + r), Color(0, 0, 0, .9), 2)
	else:
		var cen := sz / 2; var gap := 7.0 + p.spread_add * 600.0 + (6.0 if Vector2(p.velocity.x, p.velocity.z).length() > 1 else 0.0)
		var col := Color(1, 1, 1, .9)
		c.draw_line(cen + Vector2(-gap - 9, 0), cen + Vector2(-gap, 0), col, 2); c.draw_line(cen + Vector2(gap, 0), cen + Vector2(gap + 9, 0), col, 2)
		c.draw_line(cen + Vector2(0, -gap - 9), cen + Vector2(0, -gap), col, 2); c.draw_line(cen + Vector2(0, gap), cen + Vector2(0, gap + 9), col, 2); c.draw_circle(cen, 1.5, col)
	if hit_t > 0:
		var cen := sz / 2; var col := Color(1, .3, .3) if hit_head else Color.WHITE
		for dv: Vector2 in [Vector2(1, 1), Vector2(-1, 1), Vector2(1, -1), Vector2(-1, -1)]: c.draw_line(cen + dv * 8, cen + dv * 16, col, 3)
	# Oleada
	c.draw_rect(Rect2(sz.x / 2 - 170, 8, 340, 62), Color(0, 0, 0, .45))
	_t("OLEADA %d" % g.wave, Vector2(sz.x / 2 - 160, 42), 30, Color("#7fb8ff"))
	_t("Zombis: %d" % g.zombies_left(), Vector2(sz.x / 2 + 10, 34), 22, Color("#8fe060"))
	var ph: String = "PREPARACION %ds (B = tienda)" % int(ceil(g.prep_t)) if g.phase == "prep" else ("EN COMBATE · bajas %d" % g.zkills if g.phase == "live" else "FIN DE LA PARTIDA")
	_t(ph, Vector2(sz.x / 2, 62), 15, Color("#ddd"), HORIZONTAL_ALIGNMENT_CENTER, 0)
	# Vitales
	var bx := 18.0; var by := sz.y - 70
	c.draw_rect(Rect2(bx, by, 240, 16), Color(0, 0, 0, .5)); c.draw_rect(Rect2(bx, by, 240 * clampf(p.hp / p.max_hp, 0, 1), 16), Color("#4ccf4c") if p.hp > 35 else Color("#e04040"))
	c.draw_rect(Rect2(bx, by + 22, 240, 10), Color(0, 0, 0, .5)); c.draw_rect(Rect2(bx, by + 22, 240 * clampf(p.armor / 100.0, 0, 1), 10), Color("#5aa0ff"))
	_t("VIDA %d   ESCUDO %d" % [int(p.hp), int(p.armor)], Vector2(bx, by - 6), 16); _t("$%d" % p.money, Vector2(bx, by + 56), 24, Color("#ffd24a"))
	# Arma
	var a: Dictionary = p.ammo[p.wkey]
	_t(p.w().name + (" · recargando" if p.reload_t > 0 else ""), Vector2(sz.x - 18, sz.y - 70), 18, Color.WHITE, HORIZONTAL_ALIGNMENT_RIGHT, 0)
	if p.w().get("melee", false): _t("CUERPO A CUERPO", Vector2(sz.x - 18, sz.y - 30), 26, Color("#8fe060"), HORIZONTAL_ALIGNMENT_RIGHT, 0)
	else: _t("%d / %d" % [a.mag, a.res], Vector2(sz.x - 18, sz.y - 30), 38, Color("#ffd24a") if a.mag > 0 else Color("#ff5050"), HORIZONTAL_ALIGNMENT_RIGHT, 0)
	_t("GRANADAS  %d  [G]" % p.grenades, Vector2(sz.x - 18, sz.y - 100), 16, Color("#ffb060"), HORIZONTAL_ALIGNMENT_RIGHT, 0)
	# Barra de armas
	hot_rects.clear(); var hw := 86.0; var hx := sz.x / 2 - hw * D.ORDER.size() / 2.0; var hy := sz.y - 62
	for i in D.ORDER.size():
		var k: String = D.ORDER[i]; var r := Rect2(hx + i * hw, hy, hw - 6, 52); hot_rects.append(r)
		c.draw_rect(r, Color(0, 0, 0, .55)); if k == p.wkey: c.draw_rect(r, Color("#ffd24a"), false, 2)
		_t("%d" % (i + 1), r.position + Vector2(5, 15), 13, Color("#aaa")); _t(String(D.weapons[k].name).split(" ")[0], r.position + Vector2(5, 33), 14)
		_t("%d/%d" % [p.ammo[k].mag, p.ammo[k].res] if not D.weapons[k].get("melee", false) else "melee", r.position + Vector2(5, 48), 11, Color("#ccc"))
	# Minimapa
	var ms := 2.4; var mo := Vector2(10, 10); var B: Dictionary = D.map.bounds
	c.draw_rect(Rect2(mo, Vector2((B.x1 - B.x0) * ms + 8, (B.z1 - B.z0) * ms + 8)), Color(0, 0, 0, .55))
	for b in D.map.boxes:
		if b.y0 >= 1.8 or b.y1 <= .1: continue
		c.draw_rect(Rect2(mo + Vector2((b.x0 - B.x0) * ms + 4, (b.z0 - B.z0) * ms + 4), Vector2(maxf(1.2, (b.x1 - b.x0) * ms), maxf(1.2, (b.z1 - b.z0) * ms))), Color(.5, .5, .5, .8))
	for z in get_tree().get_nodes_in_group("zombies"): c.draw_circle(mo + Vector2((z.global_position.x - B.x0) * ms + 4, (z.global_position.z - B.z0) * ms + 4), 2.6 if z.type < 3 else 4.0, Color("#6ccf3a"))
	for al in g.allies: if al.alive: c.draw_circle(mo + Vector2((al.global_position.x - B.x0) * ms + 4, (al.global_position.z - B.z0) * ms + 4), 3, Color("#4aa3ff"))
	var pp := mo + Vector2((p.global_position.x - B.x0) * ms + 4, (p.global_position.z - B.z0) * ms + 4)
	var fw := Vector2(-sin(p.view_yaw), -cos(p.view_yaw)); var rg := Vector2(fw.y * -1, fw.x)
	c.draw_colored_polygon(PackedVector2Array([pp + fw * 7, pp - fw * 4 + rg * 4, pp - fw * 4 - rg * 4]), Color.WHITE)
	# Escuadra
	var sy: float = mo.y + (B.z1 - B.z0) * ms + 24.0
	for al in g.allies:
		_t(al.pname, Vector2(12, sy), 14, Color.WHITE if al.alive else Color("#777")); c.draw_rect(Rect2(100, sy - 11, 70 * clampf(al.hp / al.max_hp, 0, 1), 8), Color("#4ccf4c") if al.alive else Color("#555")); sy += 20
	if banner_t > 0:
		var al := clampf(banner_t, 0, 1); _t(banner_a, Vector2(sz.x / 2, sz.y * .3), 54, Color(1, .85, .3, al), HORIZONTAL_ALIGNMENT_CENTER, 0); _t(banner_b, Vector2(sz.x / 2, sz.y * .3 + 36), 24, Color(1, 1, 1, al), HORIZONTAL_ALIGNMENT_CENTER, 0)
	if msg_t > 0: _t(msg_s, Vector2(sz.x / 2, sz.y * .62), 22, Color(1, 1, 1, clampf(msg_t * 2, 0, 1)), HORIZONTAL_ALIGNMENT_CENTER, 0)
	if not p.alive and g.phase != "over": _t("Has caído — observando a un aliado", Vector2(sz.x / 2, sz.y * .8), 22, Color("#ff8a7a"), HORIZONTAL_ALIGNMENT_CENTER, 0)
	if Ctl.touch: _draw_touch(sz)

# ---------------- Táctil ----------------
func _layout(sz: Vector2) -> void:
	var u := minf(sz.x, sz.y * 1.7) / 1280.0 * 1.0
	btns = {
		"fire": [Vector2(sz.x - 120 * u - 30, sz.y - 150 * u - 20), 80 * u], "ads": [Vector2(sz.x - 270 * u - 30, sz.y - 90 * u - 10), 52 * u],
		"jump": [Vector2(sz.x - 90 * u - 20, sz.y - 300 * u - 20), 48 * u], "crouch": [Vector2(sz.x - 215 * u - 20, sz.y - 230 * u - 20), 42 * u],
		"reload": [Vector2(sz.x - 330 * u - 20, sz.y - 170 * u - 20), 40 * u], "cycle": [Vector2(sz.x - 90 * u - 20, sz.y - 430 * u), 40 * u],
		"shop": [Vector2(sz.x - 60 * u, 110 * u), 38 * u], "cam": [Vector2(sz.x - 60 * u - 90 * u, 110 * u), 34 * u], "sprint": [Vector2(120 * u, sz.y * .5 - 10), 40 * u], "grenade": [Vector2(sz.x - 330 * u - 20, sz.y - 290 * u - 20), 40 * u]}
func _draw_touch(sz: Vector2) -> void:
	_layout(sz)
	for k in btns:
		var on: bool = (k == "fire" and Ctl.tfire) or (k == "ads" and Ctl.tads) or (k == "sprint" and sprint_on)
		c.draw_circle(btns[k][0], btns[k][1], Color(1, 1, 1, .28 if on else .12)); c.draw_arc(btns[k][0], btns[k][1], 0, TAU, 32, Color(1, 1, 1, .5), 2)
		_t(BTN[k], btns[k][0] + Vector2(0, 5), int(btns[k][1] * .3) + 5, Color(1, 1, 1, .85), HORIZONTAL_ALIGNMENT_CENTER, 0) if false else c.draw_string(font, btns[k][0] + Vector2(-btns[k][1], 5), BTN[k], HORIZONTAL_ALIGNMENT_CENTER, btns[k][1] * 2, int(btns[k][1] * .32) + 5, Color(1, 1, 1, .9))
	if stick_o != Vector2.ZERO:
		c.draw_circle(stick_o, 62, Color(1, 1, 1, .1)); c.draw_arc(stick_o, 62, 0, TAU, 32, Color(1, 1, 1, .4), 2); c.draw_circle(stick_o + (stick_p - stick_o).limit_length(50), 26, Color(1, 1, 1, .35))

func _hit_btn(pos: Vector2) -> String:
	for k in btns: if pos.distance_to(btns[k][0]) <= btns[k][1] * 1.15: return k
	return ""

func _input(e: InputEvent) -> void:
	if not Ctl.touch or shop_open or paused or g.phase == "over": return
	if e is InputEventScreenTouch:
		if e.pressed:
			var hb := _hit_btn(e.position)
			if hb != "": touches[e.index] = "b:" + hb; _btn(hb, true)
			else:
				var hs := -1
				for i in hot_rects.size(): if hot_rects[i].has_point(e.position): hs = i
				if hs >= 0: Ctl.slot = hs + 1; touches[e.index] = "hot"
				elif e.position.x < c.size.x * .45: touches[e.index] = "stick"; stick_o = e.position; stick_p = e.position
				else: touches[e.index] = "look"; look_last[e.index] = e.position
		else:
			var r: String = touches.get(e.index, "")
			if r.begins_with("b:"): _btn(r.substr(2), false)
			elif r == "stick": stick_o = Vector2.ZERO; Ctl.tmove = Vector2.ZERO
			touches.erase(e.index); look_last.erase(e.index)
	elif e is InputEventScreenDrag:
		var r: String = touches.get(e.index, "")
		if r == "stick":
			stick_p = e.position; var d: Vector2 = (e.position - stick_o) / 55.0
			Ctl.tmove = Vector2(d.x, -d.y).limit_length(1.0)
		elif r == "look":
			var dlt: Vector2 = e.position - Vector2(look_last.get(e.index, e.position)); look_last[e.index] = e.position
			Ctl.look += dlt * 0.0045 * Ctl.sens
		elif r == "b:fire":
			var dlt2: Vector2 = e.relative; Ctl.look += dlt2 * 0.004 * Ctl.sens   # arrastrar desde FUEGO también gira
func _btn(k: String, down: bool) -> void:
	match k:
		"fire": Ctl.tfire = down
		"ads": if down: Ctl.tads = not Ctl.tads
		"jump": Ctl.jump = down
		"crouch": if down: Ctl.crouch = not Ctl.crouch
		"reload": if down: Ctl.reload_req = true
		"grenade": if down: Ctl.grenade = true
		"cycle": if down: Ctl.cycle = 1
		"shop": if down: toggle_shop()
		"cam": if down: g.tps = not g.tps
		"sprint": if down: sprint_on = not sprint_on; Ctl.sprint = sprint_on
