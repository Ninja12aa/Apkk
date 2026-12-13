class_name Actor
extends CharacterBody3D
var g: Node            # Game
var hp := 100.0
var max_hp := 100.0
var armor := 0.0
var alive := true
var height := 1.8
var rig: Gfx.Rig
var crouch := false
var yaw := 0.0
var pname := ""
var shape: CapsuleShape3D
const GRAV := 26.0

func setup_body(h := 1.8) -> void:
	collision_layer = 2; collision_mask = 1
	var cs := CollisionShape3D.new(); shape = CapsuleShape3D.new(); shape.radius = .4; shape.height = h; cs.shape = shape; cs.position.y = h / 2; add_child(cs)
	height = h

func take_hit(_dmg: float, _head: bool, _by: Actor, _pos: Vector3) -> void: pass

func apply_damage(d: float) -> void:
	if armor > 0:
		var ab := minf(armor, d * .5); armor -= ab; d -= ab * .5
	hp -= d

static func face_dir(dir: Vector3) -> float: return atan2(-dir.x, -dir.z)
