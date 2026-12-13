extends SceneTree
func _init():
	var ps: PackedScene = load("res://assets/rochelle.glb"); var r := ps.instantiate()
	root.add_child(r); await process_frame
	var sk: Skeleton3D = r.find_children("*", "Skeleton3D", true, false)[0]
	print("skeleton path: ", r.get_path_to(sk), " bones ", sk.get_bone_count())
	var n: Node = sk
	while n != null and n != root:
		print("  node ", n.name, " ", n.get("transform"))
		n = n.get_parent()
	var names := ["Pelvis", "Head", "R_Foot", "L_Foot", "R_Toe0", "R_Hand", "R_UpperArm", "R_Thigh", "R_Calf", "R_Forearm", "Spine", "Neck", "L_UpperArm", "L_Thigh"]
	for i in sk.get_bone_count():
		var bn := sk.get_bone_name(i)
		for k in names:
			if bn.ends_with(k) or bn.contains("Bip01_" + k):
				var gt: Transform3D = sk.global_transform * sk.get_bone_global_rest(i)
				print(bn, " parent=", sk.get_bone_parent(i), " pos=", gt.origin)
	for m in r.find_children("*", "MeshInstance3D", true, false):
		var mi := m as MeshInstance3D
		var ab := mi.global_transform * mi.get_aabb()
		print("mesh ", mi.name, " aabb ", ab.position, ab.size, " mat ", mi.mesh.get_surface_count())
	quit()
