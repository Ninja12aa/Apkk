extends SceneTree
func _init():
	var r: Node = (load("res://src_anims/MotusMan/MotusMan_v55.fbx") as PackedScene).instantiate(); root.add_child(r); await process_frame
	var sk: Skeleton3D = r.find_children("*", "Skeleton3D", true, false)[0]
	print("bones ", sk.get_bone_count(), " path ", r.get_path_to(sk))
	var s := ""
	for i in sk.get_bone_count(): s += "%d:%s(p%d) " % [i, sk.get_bone_name(i), sk.get_bone_parent(i)]
	print(s)
	var n: Node = sk
	while n != null and n != root: print(" xf ", n.name, " ", (n as Node3D).transform if n is Node3D else ""); n = n.get_parent()
	var a: Node = (load("res://src_anims/Animation/In-Place/W1_Jog_Aim_F_Loop_IPC.fbx") as PackedScene).instantiate(); root.add_child(a); await process_frame
	var ap: AnimationPlayer = a.find_children("*", "AnimationPlayer", true, false)[0]
	for an in ap.get_animation_list():
		var A := ap.get_animation(an); print("anim ", an, " len ", A.length, " tracks ", A.get_track_count(), " loop ", A.loop_mode)
		for t in range(0, min(6, A.get_track_count())): print("   ", A.track_get_path(t), " type ", A.track_get_type(t))
	var sk2: Skeleton3D = a.find_children("*", "Skeleton3D", true, false)[0]; print("anim skel ", a.get_path_to(sk2), " bones ", sk2.get_bone_count())
	var h := sk.find_bone("head"); print("head ", h)
	var mn := Vector3(1e9, 1e9, 1e9); var mx := -mn
	for i in sk.get_bone_count():
		var p := (sk.global_transform * sk.get_bone_global_rest(i)).origin; mn = mn.min(p); mx = mx.max(p)
	print("bone extents ", mn, mx)
	quit()
