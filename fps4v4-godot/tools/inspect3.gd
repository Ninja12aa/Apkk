extends SceneTree
func _init():
	for f in ["m16", "machete", "spas"]:
		var r: Node3D = (load("res://assets/%s.glb" % f) as PackedScene).instantiate(); root.add_child(r); await process_frame
		var mn := Vector3(1e9, 1e9, 1e9); var mx := -mn
		for m in r.find_children("*", "MeshInstance3D", true, false):
			var mi := m as MeshInstance3D; var ab := mi.global_transform * mi.get_aabb()
			mn = mn.min(ab.position); mx = mx.max(ab.end)
		print(f, " min ", mn, " max ", mx, " size ", mx - mn)
		r.queue_free()
	quit()
