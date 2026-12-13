extends Node
# Menú principal + arranque de partida.
var menu: Control
var game: Game
var name_edit: LineEdit; var diff_opt: OptionButton; var cam_opt: OptionButton; var sens: HSlider; var assist_cb: CheckBox; var fireads_cb: CheckBox

func _ready() -> void:
	Ctl.touch = OS.has_feature("android") or OS.has_feature("ios") or DisplayServer.is_touchscreen_available()
	if "--touch" in OS.get_cmdline_user_args(): Ctl.touch = true
	_menu()
	if "--autostart" in OS.get_cmdline_user_args(): _play()
	if "--fire" in OS.get_cmdline_user_args(): Ctl.tfire = true
	if "--gren" in OS.get_cmdline_user_args(): get_tree().create_timer(4.0, true, false, true).timeout.connect(func(): Ctl.grenade = true)
	_debug_shots()

func _menu() -> void:
	var cl := CanvasLayer.new(); cl.layer = 10; add_child(cl); menu = Control.new(); menu.set_anchors_preset(Control.PRESET_FULL_RECT); cl.add_child(menu)
	var bg := ColorRect.new(); bg.color = Color("#10160c"); bg.set_anchors_preset(Control.PRESET_FULL_RECT); menu.add_child(bg)
	var cc := CenterContainer.new(); cc.set_anchors_preset(Control.PRESET_FULL_RECT); menu.add_child(cc)
	var vb := VBoxContainer.new(); vb.custom_minimum_size = Vector2(520, 0); vb.add_theme_constant_override("separation", 10); cc.add_child(vb)
	var t := Label.new(); t.text = "ZOMBIE SQUAD"; t.add_theme_font_size_override("font_size", 52); t.add_theme_color_override("font_color", Color("#8fe060")); t.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER; vb.add_child(t)
	var st := Label.new(); st.text = "4 supervivientes contra oleadas de zombis · motor Godot 4"; st.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER; vb.add_child(st)
	name_edit = LineEdit.new(); name_edit.text = "Jugador"; name_edit.placeholder_text = "Tu nombre"; vb.add_child(name_edit)
	diff_opt = OptionButton.new(); for d in ["Fácil", "Normal", "Difícil"]: diff_opt.add_item(d)
	diff_opt.select(1); vb.add_child(_row("Dificultad", diff_opt))
	cam_opt = OptionButton.new(); cam_opt.add_item("Tercera persona"); cam_opt.add_item("Primera persona"); vb.add_child(_row("Cámara", cam_opt))
	sens = HSlider.new(); sens.min_value = .3; sens.max_value = 3.0; sens.step = .05; sens.value = 1.0; sens.custom_minimum_size = Vector2(220, 24); vb.add_child(_row("Sensibilidad", sens))
	assist_cb = CheckBox.new(); assist_cb.text = "Asistencia de puntería"; assist_cb.button_pressed = true; vb.add_child(assist_cb)
	fireads_cb = CheckBox.new(); fireads_cb.text = "Al disparar (táctil) se activa la mira"; fireads_cb.button_pressed = true; vb.add_child(fireads_cb)
	var b := Button.new(); b.text = "JUGAR"; b.custom_minimum_size = Vector2(0, 64); b.add_theme_font_size_override("font_size", 28); b.pressed.connect(_play); vb.add_child(b)
	var cr := Label.new(); cr.text = "Modelo 3D: «Rochelle - L4D2» por xXarchiXx (Sketchfab), licencia CC BY 4.0\nM16 y Machete: jance (Sketchfab), CC BY-SA 4.0 · Escopeta SPAS: ~Drift~ (Sketchfab), CC BY 4.0"; cr.add_theme_font_size_override("font_size", 12); cr.modulate = Color(1, 1, 1, .55); vb.add_child(cr)
	var h := Label.new(); h.text = "PC: WASD mover · ratón apuntar/disparar · clic der. mira · 1-5 / Q / rueda armas · R recargar · V cámara · B tienda · Esc pausa\nMóvil: joystick izquierdo, arrastra a la derecha para girar, botones en pantalla."; h.autowrap_mode = TextServer.AUTOWRAP_WORD_SMART; h.add_theme_font_size_override("font_size", 13); h.modulate = Color(1, 1, 1, .7); vb.add_child(h)

func _row(label: String, ctl: Control) -> Control:
	var hb := HBoxContainer.new(); var l := Label.new(); l.text = label; l.custom_minimum_size = Vector2(160, 0); hb.add_child(l); hb.add_child(ctl); ctl.size_flags_horizontal = Control.SIZE_EXPAND_FILL; return hb

func _play() -> void:
	menu.get_parent().visible = false
	Ctl.sens = sens.value; Ctl.assist = assist_cb.button_pressed; Ctl.fireads = fireads_cb.button_pressed
	Ctl.tmove = Vector2.ZERO; Ctl.tfire = false; Ctl.tads = false; Ctl.crouch = false; Ctl.sprint = false
	game = Game.new(); add_child(game); game.finished.connect(_back)
	game.start(name_edit.text.strip_edges() if name_edit.text.strip_edges() != "" else "Jugador", [.8, 1.0, 1.3][diff_opt.selected], cam_opt.selected == 0)

func _back() -> void:
	if game: game.queue_free(); game = null
	Input.mouse_mode = Input.MOUSE_MODE_VISIBLE; menu.get_parent().visible = true

func _debug_shots() -> void:  # solo para pruebas: --shot=<ruta>,<segundos>
	for a in OS.get_cmdline_user_args():
		if a.begins_with("--shot="):
			var parts := a.substr(7).split(",")
			await get_tree().create_timer(float(parts[1])).timeout
			get_viewport().get_texture().get_image().save_png(parts[0]); print("SHOT saved")
			if game: print("swings=", game.player.swings, " kills=", game.zkills, " pkills=", game.player.kills, " wave=", game.wave, " phase=", game.phase, " zombies=", game.zombie_count(), " hp=", game.player.hp, " ammo=", game.player.ammo[game.player.wkey], " rt=", game.player.reload_t)
			get_tree().quit()
