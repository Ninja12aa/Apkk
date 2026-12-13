extends Node3D
func _ready():
	var env := WorldEnvironment.new(); var e := Environment.new(); e.background_mode = Environment.BG_COLOR; e.background_color = Color("#556"); e.ambient_light_source = Environment.AMBIENT_SOURCE_COLOR; e.ambient_light_color = Color.WHITE; e.ambient_light_energy = .5; env.environment = e; add_child(env)
	var l := DirectionalLight3D.new(); l.rotation_degrees = Vector3(-40, 30, 0); add_child(l)
	var xs := {"m16": 0.0, "machete": 0.0, "spas": 0.0}
	for f in xs:
		var n: Node3D = (load("res://assets/%s.glb" % f) as PackedScene).instantiate(); n.position = Vector3(0, {"m16": 2.6, "machete": -0.5, "spas": -2.2}[f], 0); add_child(n)
		# ejes: X rojo, Y verde, Z azul
		for ax in [[Vector3.RIGHT, Color.RED], [Vector3.UP, Color.GREEN], [Vector3.BACK, Color.BLUE]]:
			var m := MeshInstance3D.new(); var b := BoxMesh.new(); b.size = Vector3(.02, .02, .02) + ax[0] * .3; m.mesh = b; var mt := StandardMaterial3D.new(); mt.albedo_color = ax[1]; mt.shading_mode = BaseMaterial3D.SHADING_MODE_UNSHADED; m.material_override = mt; m.position = n.position + ax[0] * .15; add_child(m)
	var c := Camera3D.new(); add_child(c); c.projection = Camera3D.PROJECTION_ORTHOGONAL; c.size = 7.5; c.position = Vector3(8, 0, .4); c.look_at(Vector3(0, 0, .4))
	await get_tree().create_timer(1.0).timeout
	get_viewport().get_texture().get_image().save_png("res://preview.png"); get_tree().quit()
