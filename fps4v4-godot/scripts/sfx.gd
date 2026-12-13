class_name Sfx
extends Node
# Sonido sintetizado (sin archivos): WAV 16-bit generado en código + reproductores 3D en pool.
var lib := {}
var pool: Array[AudioStreamPlayer3D] = []
var ui: AudioStreamPlayer
var idx := 0
const SR := 22050

func _make(dur: float, f: Callable) -> AudioStreamWAV:
	var n := int(dur * SR); var data := PackedByteArray(); data.resize(n * 2)
	for i in n:
		var t := float(i) / SR; var v := clampf(f.call(t, dur), -1.0, 1.0)
		data.encode_s16(i * 2, int(v * 30000))
	var w := AudioStreamWAV.new(); w.format = AudioStreamWAV.FORMAT_16_BITS; w.mix_rate = SR; w.stereo = false; w.data = data
	return w

func _ready() -> void:
	seed(7)
	var lp := 0.0
	var shot := func(vol: float, tone: float, dur: float, lpk: float) -> AudioStreamWAV:
		lp = 0.0
		return _make(dur, func(t, d):
			var env := exp(-t * (6.0 / dur)) ; lp += (randf_range(-1, 1) - lp) * lpk
			return (lp * 1.6 + sin(t * tone * TAU * exp(-t * 20.0)) * .6) * env * vol)
	lib["rifle"] = shot.call(.9, 140.0, .28, .5); lib["smg"] = shot.call(.7, 190.0, .16, .6); lib["pistol"] = shot.call(.7, 230.0, .18, .65)
	lib["shotgun"] = shot.call(1.0, 90.0, .45, .35); lib["sniper"] = shot.call(1.0, 70.0, .7, .25)
	lib["groan"] = _make(.8, func(t, d): var f: float = 85.0 + sin(t * 9.0) * 14.0 - t * 25.0; return (sin(t * f * TAU) * .5 + sign(sin(t * f * TAU * .5)) * .2) * sin(PI * t / d) * .6)
	lib["roar"] = _make(1.2, func(t, d): var f: float = 48.0 + sin(t * 7.0) * 8.0; return (sign(sin(t * f * TAU)) * .45 + randf_range(-.2, .2)) * sin(PI * t / d) * .8)
	lib["thump"] = _make(.18, func(t, d): return (sin(t * 70.0 * TAU) + randf_range(-.3, .3)) * exp(-t * 28.0) * .9)
	lib["hit"] = _make(.1, func(t, d): return (randf_range(-1, 1) * .6 + sin(t * 300.0 * TAU)) * exp(-t * 40.0) * .6)
	lib["hurt"] = _make(.25, func(t, d): return (randf_range(-1, 1) * .5 + sin(t * 110.0 * TAU) * .6) * exp(-t * 12.0) * .8)
	lib["click"] = _make(.05, func(t, d): return randf_range(-1, 1) * exp(-t * 90.0) * .5)
	lib["reload"] = _make(.3, func(t, d): return (randf_range(-1, 1) * (1.0 if fmod(t, .15) < .02 else .0) + sin(t * 1200.0 * TAU) * .1) * .7 * exp(-fmod(t, .15) * 40.0))
	lib["step"] = _make(.09, func(t, d): return randf_range(-1, 1) * exp(-t * 50.0) * .4)
	lib["beep"] = _make(.18, func(t, d): return sin(t * 880.0 * TAU) * exp(-t * 14.0) * .5)
	lib["hitmark"] = _make(.07, func(t, d): return sin(t * 1400.0 * TAU) * exp(-t * 45.0) * .5)
	lib["wave"] = _make(1.0, func(t, d): return (sin(t * 220.0 * TAU) * .4 + sin(t * 330.0 * TAU) * .3) * sin(PI * t / d) * .7)
	for i in 20:
		var p := AudioStreamPlayer3D.new(); p.unit_size = 8.0; p.max_distance = 90; p.attenuation_model = AudioStreamPlayer3D.ATTENUATION_INVERSE_DISTANCE; add_child(p); pool.append(p)
	ui = AudioStreamPlayer.new(); add_child(ui)

func play(name: String, pos: Vector3, vol_db := 0.0, pitch := 1.0) -> void:
	if not lib.has(name): return
	var p := pool[idx]; idx = (idx + 1) % pool.size()
	p.stream = lib[name]; p.global_position = pos; p.volume_db = vol_db; p.pitch_scale = pitch * randf_range(.95, 1.05); p.play()
func play2d(name: String, vol_db := 0.0, pitch := 1.0) -> void:
	if not lib.has(name): return
	ui.stream = lib[name]; ui.volume_db = vol_db; ui.pitch_scale = pitch; ui.play()
