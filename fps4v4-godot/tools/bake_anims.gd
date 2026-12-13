extends SceneTree
# Retarget de animaciones MotusMan_v55 (FBX) al esqueleto Valve de Rochelle. Genera res://assets/survivor_anims.res
const CLIPS := {
	"idle": "In-Place/W1_Stand_Aim_Idle_IPC", "walk": "In-Place/W1_Walk_Aim_F_Loop_IPC", "jog": "In-Place/W1_Jog_Aim_F_Loop_IPC",
	"crouch_idle": "In-Place/W1_Crouch_Aim_Idle_IPC", "crouch_walk": "In-Place/W1_CrouchWalk_Aim_F_Loop_IPC", "relaxed": "In-Place/W1_Stand_Relaxed_Idle_IPC",
	"jump_air": "In-Place/Split_Jumps/W1_Stand_Aim_Jump_Air_IPC", "jump_start": "In-Place/Split_Jumps/W1_Stand_Aim_Jump_Start_IPC", "jump_end": "In-Place/Split_Jumps/W1_Stand_Aim_Jump_End_IPC",
	"fire": "Fire/W1_Stand_Fire_Single", "crouch_fire": "Fire/W1_Crouch_Fire_Single",
}
# fuente (Motus) -> destino (Valve)
const MAP := {"Hips": "Pelvis", "Spine": "Spine", "Spine1": "Spine1", "Spine2": "Spine2", "Neck": "Neck1", "Head": "Head1",
	"LeftShoulder": "L_Clavicle", "LeftArm": "L_UpperArm", "LeftForeArm": "L_Forearm", "LeftHand": "L_Hand",
	"RightShoulder": "R_Clavicle", "RightArm": "R_UpperArm", "RightForeArm": "R_Forearm", "RightHand": "R_Hand",
	"LeftUpLeg": "L_Thigh", "LeftLeg": "L_Calf", "LeftFoot": "L_Foot", "LeftToeBase": "L_Toe0",
	"RightUpLeg": "R_Thigh", "RightLeg": "R_Calf", "RightFoot": "R_Foot", "RightToeBase": "R_Toe0"}
# huesos "dirigidos": fuente -> hijo fuente (dirección del hueso)
const DIRECTED := {"LeftArm": "LeftForeArm", "LeftForeArm": "LeftHand", "RightArm": "RightForeArm", "RightForeArm": "RightHand",
	"LeftUpLeg": "LeftLeg", "LeftLeg": "LeftFoot", "LeftFoot": "LeftToeBase", "RightUpLeg": "RightLeg", "RightLeg": "RightFoot", "RightFoot": "RightToeBase"}
const SCALE := 65.3 / 1.8

func _init() -> void:
	var tgt: Node = (load("res://assets/rochelle.glb") as PackedScene).instantiate(); root.add_child(tgt)
	var tsk: Skeleton3D = tgt.find_children("*", "Skeleton3D", true, false)[0]
	var spath := String(tgt.get_path_to(tsk))
	var n: Node = tsk; var t := Transform3D.IDENTITY
	while n != tgt and n != null:
		if n is Node3D: t = (n as Node3D).transform * t
		n = n.get_parent()
	var M := t.basis.orthonormalized(); var Mi := M.inverse()
	var nb := tsk.get_bone_count()
	var tidx := {}   # nombre fuente -> índice destino
	for sname in MAP:
		var re := RegEx.new(); re.compile("^ValveBiped_Bip01_" + MAP[sname] + "_\\d+$")
		for i in nb:
			if re.search(tsk.get_bone_name(i)): tidx[sname] = i
	print("mapeados ", tidx.size(), " de ", MAP.size())
	var Gr: Array[Basis] = []; var Gp: Array[Vector3] = []
	for i in nb: var g := tsk.get_bone_global_rest(i); Gr.append(g.basis.orthonormalized()); Gp.append(g.origin)
	var rest_loc: Array[Quaternion] = []; for i in nb: rest_loc.append(tsk.get_bone_rest(i).basis.get_rotation_quaternion())
	# esqueleto fuente en reposo (T-pose del modelo)
	var smodel: Node = (load("res://src_anims/MotusMan/MotusMan_v55.fbx") as PackedScene).instantiate(); root.add_child(smodel)
	var ssk: Skeleton3D = smodel.find_children("*", "Skeleton3D", true, false)[0]
	var srest := {}; var srestp := {}
	for sname in MAP:
		var i := ssk.find_bone(sname); var g := ssk.get_bone_global_rest(i); srest[sname] = g.basis.orthonormalized(); srestp[sname] = g.origin
	print("facing check: Motus foot->toe ", (srestp["LeftToeBase"] - srestp["LeftFoot"]).normalized(), "  Rochelle ", (M * (Gp[tidx["LeftToeBase"]] - Gp[tidx["LeftFoot"]])).normalized())
	await process_frame
	var lib := AnimationLibrary.new()
	for key in CLIPS:
		var inst: Node = (load("res://src_anims/Animation/" + CLIPS[key] + ".fbx") as PackedScene).instantiate(); root.add_child(inst); await process_frame
		var ap: AnimationPlayer = inst.find_children("*", "AnimationPlayer", true, false)[0]; var ask: Skeleton3D = inst.find_children("*", "Skeleton3D", true, false)[0]
		var an: Animation = ap.get_animation(ap.get_animation_list()[0]); var len_ := an.length
		var out := Animation.new(); out.length = len_; out.loop_mode = Animation.LOOP_LINEAR if key not in ["fire", "crouch_fire", "jump_start", "jump_end"] else Animation.LOOP_NONE
		var tracks := {}
		for i in nb:
			var tr := out.add_track(Animation.TYPE_ROTATION_3D); out.track_set_path(tr, spath + ":" + tsk.get_bone_name(i)); tracks[i] = tr
		var ptr := out.add_track(Animation.TYPE_POSITION_3D); out.track_set_path(ptr, spath + ":" + tsk.get_bone_name(tidx["Hips"]))
		var frames := int(ceil(len_ * 30.0)) + 1
		var hips0: Vector3 = srestp["Hips"]
		for f in frames:
			var tt := minf(f / 30.0, len_); ap.seek(tt, true)
			var sp := {}; var spos := {}
			for sname in MAP:
				var g := ask.get_bone_global_pose(ask.find_bone(sname)); sp[sname] = g.basis.orthonormalized(); spos[sname] = g.origin
			var Gpose: Array[Basis] = []; Gpose.resize(nb); var Gt_by := {}; var E := {}
			var pos_pose := {}
			var inv := {}
			for s2 in tidx: inv[tidx[s2]] = s2
			for i in nb:
				var par := tsk.get_bone_parent(i); var P: Basis = Gpose[par] if par >= 0 else Basis.IDENTITY
				var local := rest_loc[i]
				if inv.has(i):
					var s: String = inv[i]
					var D: Basis = sp[s] * (srest[s] as Basis).inverse()      # delta mundial de la fuente
					var Gt: Basis
					if DIRECTED.has(s):
						var c: String = DIRECTED[s]
						var ds: Vector3 = (spos[c] - spos[s]).normalized()
						var dr: Vector3 = (M * (Gp[tidx[c]] - Gp[i])).normalized()
						var q := Quaternion(dr, ds) if dr.dot(ds) > -0.999 else Quaternion(Vector3.UP, PI)
						Gt = M * Gr[i] * Basis.IDENTITY   # reposo en espacio modelo
						Gt = Basis(q) * (M * Gr[i])
						Gt = Mi * Gt
						# corrección heredada para hijos hoja
						E[s] = Basis(q) * (M * Gr[i]) * (M * Gr[i]).inverse() * D.inverse()
					else:
						var corr := Basis.IDENTITY
						var par_s := ""
						for k in DIRECTED:
							if DIRECTED[k] == s: par_s = k
						if par_s != "" and E.has(par_s): corr = E[par_s]
						Gt = Mi * (corr * D * (M * Gr[i]))
					local = (P.inverse() * Gt).get_rotation_quaternion()
				var lb := Basis(local); Gpose[i] = P * lb
				out.rotation_track_insert_key(tracks[i], f / 30.0, local)
			# traslación de la pelvis (rebote vertical), convertida al espacio del esqueleto destino
			var pi: int = tidx["Hips"]; var ppar := tsk.get_bone_parent(pi); var PP: Basis = Gpose[ppar] if ppar >= 0 else Basis.IDENTITY
			var dpos: Vector3 = (spos["Hips"] - hips0) * SCALE
			var lp := tsk.get_bone_rest(pi).origin + PP.inverse() * (Mi * dpos)
			out.position_track_insert_key(ptr, f / 30.0, lp)
		lib.add_animation(key, out); inst.queue_free(); print("baked ", key, " ", len_, "s ", frames, " frames")
	ResourceSaver.save(lib, "res://assets/survivor_anims.res"); print("saved")
	quit()
