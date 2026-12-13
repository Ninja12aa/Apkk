// Exporta el mapa y las armas del simulador JS a data/*.json para el proyecto Godot.
import { MAP, WEAPONS } from '../../fps4v4/www/shared/sim.js';
import { writeFileSync } from 'fs';
writeFileSync(new URL('../data/map_industrial.json', import.meta.url), JSON.stringify({ bounds: MAP.bounds, boxes: MAP.boxes, spawns: MAP.spawns }));
writeFileSync(new URL('../data/weapons.json', import.meta.url), JSON.stringify(WEAPONS));
