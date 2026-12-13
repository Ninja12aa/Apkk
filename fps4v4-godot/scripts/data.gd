class_name D
# Datos compartidos: armas, zombis, mapa (exportados del simulador original).
const ORDER := ["rifle", "smg", "shotgun", "pistol", "sniper"]
const ZT := {
	1: {"name": "Caminante", "hp": 90, "speed": 3.1, "dmg": 14, "atk": 0.9, "reward": 70, "scale": 1.0},
	2: {"name": "Corredor", "hp": 60, "speed": 5.4, "dmg": 10, "atk": 0.7, "reward": 90, "scale": 0.95},
	3: {"name": "Tanque", "hp": 480, "speed": 2.3, "dmg": 36, "atk": 1.2, "reward": 220, "scale": 1.35},
	4: {"name": "Jefe", "hp": 2600, "speed": 3.0, "dmg": 55, "atk": 1.1, "reward": 1200, "scale": 1.8},
}
const SHOP := {"armor": 300, "health": 200}
static func damage_cost(lvl: int) -> int: return 800 * (lvl + 1)
static var weapons: Dictionary
static var map: Dictionary
static func load_all() -> void:
	weapons = JSON.parse_string(FileAccess.get_file_as_string("res://data/weapons.json"))
	map = JSON.parse_string(FileAccess.get_file_as_string("res://data/map.json"))
