class_name Ctl
# Estado de entrada unificado (teclado/ratón y táctil escriben aquí; el jugador lo lee).
static var move := Vector2.ZERO   # x = lateral, y = adelante(+)
static var look := Vector2.ZERO   # acumulado de giro (radianes)
static var fire := false
static var ads := false
static var jump := false
static var crouch := false
static var sprint := false
static var reload_req := false
static var slot := 0              # 1..5 pedir arma
static var cycle := 0
static var shop := false
static var cam := false
static var touch := false
static var tmove := Vector2.ZERO
static var tfire := false
static var tads := false
static var fireads := true
static var assist := true
static var sens := 1.0
static var grenade := false
static var autofire := false
static var ui_scale := 1.0
static var btn_off := {}
