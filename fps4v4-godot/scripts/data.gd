class_name D
# Datos compartidos: armas, zombis, mapa (exportados del simulador original).
const ORDER := ["rifle", "burst", "smg", "shotgun", "pistol", "sniper", "lmg", "machete"]
const ZT := {
	1: {"name": "Caminante", "hp": 90, "speed": 3.1, "dmg": 14, "atk": 0.9, "reward": 70, "scale": 1.0},
	2: {"name": "Corredor", "hp": 60, "speed": 5.4, "dmg": 10, "atk": 0.7, "reward": 90, "scale": 0.95},
	3: {"name": "Tanque", "hp": 480, "speed": 2.3, "dmg": 36, "atk": 1.2, "reward": 220, "scale": 1.35},
	4: {"name": "Jefe", "hp": 2600, "speed": 3.0, "dmg": 55, "atk": 1.1, "reward": 1200, "scale": 1.8},
	5: {"name": "Explosivo", "hp": 70, "speed": 3.9, "dmg": 0, "atk": 1.0, "reward": 120, "scale": 1.0},
}
const SHOP := {"armor": 300, "health": 200}
static func damage_cost(lvl: int) -> int: return 800 * (lvl + 1)
static var weapons: Dictionary
static var map: Dictionary
static func load_all() -> void:
	weapons = JSON.parse_string(FileAccess.get_file_as_string("res://data/weapons.json"))
	weapons["lmg"] = {"name": "Ametralladora M60", "dmg": 24.0, "head": 2.5, "rate": 0.078, "mag": 100, "reserve": 200, "reload": 4.6, "spread": 0.008, "moveSpread": 0.04, "recoil": 0.007, "auto": true, "pellets": 1, "speed": 0.8, "range": 100.0, "pen": 0.7, "reward": 300, "zoom": 1.4, "noise": 42.0}
	weapons["burst"] = {"name": "Fusil Ráfaga FM-3", "dmg": 27.0, "head": 3.4, "rate": 0.065, "burst": 3, "burst_gap": 0.24, "mag": 30, "reserve": 120, "reload": 2.2, "spread": 0.003, "moveSpread": 0.025, "recoil": 0.005, "auto": false, "pellets": 1, "speed": 0.95, "range": 110.0, "pen": 0.7, "reward": 300, "zoom": 1.6, "noise": 40.0}
	weapons["machete"] = {"name": "Machete", "dmg": 120.0, "head": 1.5, "rate": 0.45, "mag": 0, "reserve": 0, "reload": 0.0, "spread": 0.0, "moveSpread": 0.0, "recoil": 0.01, "auto": true, "pellets": 1, "speed": 1.1, "range": 2.6, "pen": 0.0, "reward": 0, "zoom": 1.1, "melee": true}
	map = JSON.parse_string(FileAccess.get_file_as_string("res://data/map.json"))
