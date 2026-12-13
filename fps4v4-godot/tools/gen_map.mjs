// Genera data/map.json: "Calle Muerta", mapa propio estilo apocalipsis zombi (calle, edificios con interior, gasolinera, casa segura).
import { writeFileSync } from 'fs';
const boxes = []; const lights = [];
const add = (x0, z0, x1, z1, h, kind, y0 = 0) => boxes.push({ x0: Math.min(x0, x1), z0: Math.min(z0, z1), x1: Math.max(x0, x1), z1: Math.max(z0, z1), y0, y1: y0 + h, kind });
// muro a lo largo de X (z fijo) con huecos: [centro, ancho, 'door'|'window']
function wallX(z, xa, xb, h, kind, gaps = [], t = .5) {
  const gs = gaps.map(g => ({ a: g[0] - g[1] / 2, b: g[0] + g[1] / 2, type: g[2] || 'door' })).sort((p, q) => p.a - q.a);
  let cur = xa;
  for (const g of gs) {
    if (g.a > cur) add(cur, z - t / 2, g.a, z + t / 2, h, kind);
    if (g.type === 'window') { add(g.a, z - t / 2, g.b, z + t / 2, 1.0, kind); if (h > 2.3) add(g.a, z - t / 2, g.b, z + t / 2, h - 2.3, kind, 2.3); }
    else if (h > 2.7) add(g.a, z - t / 2, g.b, z + t / 2, h - 2.7, kind, 2.7);
    cur = g.b;
  }
  if (xb > cur) add(cur, z - t / 2, xb, z + t / 2, h, kind);
}
function wallZ(x, za, zb, h, kind, gaps = [], t = .5) {
  const gs = gaps.map(g => ({ a: g[0] - g[1] / 2, b: g[0] + g[1] / 2, type: g[2] || 'door' })).sort((p, q) => p.a - q.a);
  let cur = za;
  for (const g of gs) {
    if (g.a > cur) add(x - t / 2, cur, x + t / 2, g.a, h, kind);
    if (g.type === 'window') { add(x - t / 2, g.a, x + t / 2, g.b, 1.0, kind); if (h > 2.3) add(x - t / 2, g.a, x + t / 2, g.b, h - 2.3, kind, 2.3); }
    else if (h > 2.7) add(x - t / 2, g.a, x + t / 2, g.b, h - 2.7, kind, 2.7);
    cur = g.b;
  }
  if (zb > cur) add(x - t / 2, cur, x + t / 2, zb, h, kind);
}
// edificio: n = lado z0, s = lado z1, w = lado x0, e = lado x1
function building(x0, z0, x1, z1, h, kind, d = {}, t = .5) {
  wallX(z0, x0 - t / 2, x1 + t / 2, h, kind, d.n || [], t); wallX(z1, x0 - t / 2, x1 + t / 2, h, kind, d.s || [], t);
  wallZ(x0, z0 + t / 2, z1 - t / 2, h, kind, d.w || [], t); wallZ(x1, z0 + t / 2, z1 - t / 2, h, kind, d.e || [], t);
  add(x0 - t / 2, z0 - t / 2, x1 + t / 2, z1 + t / 2, .3, 'metal', h);   // techo (no bloquea la navegación)
  const nl = Math.max(1, Math.round(Math.max(x1 - x0, z1 - z0) / 12)), alongX = (x1 - x0) >= (z1 - z0);
  for (let k = 0; k < nl; k++) { const f = (k + .5) / nl; lights.push([alongX ? x0 + (x1 - x0) * f : (x0 + x1) / 2, Math.min(h - .6, 3.4), alongX ? (z0 + z1) / 2 : z0 + (z1 - z0) * f, Math.max(7, Math.min(x1 - x0, z1 - z0) * .9)]); }
}
const car = (x, z, alongX, kind) => { const L = 4.4, W = 1.9; const [a, b] = alongX ? [L, W] : [W, L]; add(x - a / 2, z - b / 2, x + a / 2, z + b / 2, 1.0, kind); add(x - (alongX ? 1.2 : W / 2 - .1), z - (alongX ? W / 2 - .1 : 1.2), x + (alongX ? 1.0 : W / 2 - .1), z + (alongX ? W / 2 - .1 : 1.0), .6, 'metal', 1.0); };
const dumpster = (x, z, alongX = true) => alongX ? add(x - 1.1, z - .6, x + 1.1, z + .6, 1.3, 'c2') : add(x - .6, z - 1.1, x + .6, z + 1.1, 1.3, 'c2');
const container = (x, z, alongX, kind) => alongX ? add(x - 3, z - 1.2, x + 3, z + 1.2, 2.6, kind) : add(x - 1.2, z - 3, x + 1.2, z + 3, 2.6, kind);
const crate = (x, z, s = 1.2, h = 1.2) => add(x - s / 2, z - s / 2, x + s / 2, z + s / 2, h, 'crate');
const barrier = (x, z, alongX = true) => alongX ? add(x - 1.5, z - .35, x + 1.5, z + .35, .9, 'concrete') : add(x - .35, z - 1.5, x + .35, z + 1.5, .9, 'concrete');
const tree = (x, z) => { add(x - .25, z - .25, x + .25, z + .25, 3.2, 'wood'); add(x - 1.5, z - 1.5, x + 1.5, z + 1.5, 1.4, 'c2', 3.0); };

const B = { x0: -58, x1: 58, z0: -46, z1: 46 };
// perímetro
add(B.x0 - 1, B.z0 - 1, B.x1 + 1, B.z0, 6, 'concrete'); add(B.x0 - 1, B.z1, B.x1 + 1, B.z1 + 1, 6, 'concrete');
add(B.x0 - 1, B.z0, B.x0, B.z1, 6, 'concrete'); add(B.x1, B.z0, B.x1 + 1, B.z1, 6, 'concrete');
// aceras / marcas viales (planas, solo visuales)
add(-57, -9.3, 43, -8.1, .05, 'concrete'); add(-57, 8.1, 43, 9.3, .05, 'concrete');
for (let x = -54; x < 40; x += 8) add(x, -.12, x + 3.5, .12, .03, 'marking');

// ---- Norte (z negativo) ----
building(-52, -32, -32, -9, 5.5, 'brick', { s: [[-46, 3, 'door'], [-42, 1.6, 'window'], [-36.5, 1.6, 'window']], n: [[-40, 3.2, 'door']], w: [[-20, 1.6, 'window']], e: [[-14, 3, 'door']] });
wallX(-20, -51.75, -32.25, 5.5, 'brick', [[-46, 2.8, 'door'], [-36, 2.8, 'door']]);
crate(-48, -26); crate(-47, -27.3, 1.0, 1.0); add(-38, -30.5, -34, -29.5, 1.0, 'wood'); add(-50, -13, -47, -11.8, .9, 'wood'); add(-41, -14, -39, -12, 1.1, 'wood');
building(-28, -26, -10, -9, 4.5, 'plaster', { s: [[-19, 3.2, 'door'], [-25, 1.6, 'window'], [-13, 1.6, 'window']], n: [[-19, 3, 'door']] });
add(-26, -13, -14, -11.8, 1.1, 'wood'); add(-24, -22, -22, -20, 1.9, 'metal'); add(-16, -24, -13, -22.5, 1.0, 'wood');
// gasolinera
add(-6, -20, 10, -10, .4, 'metal', 4.2); for (const [x, z] of [[-5.6, -19.6], [9.6, -19.6], [-5.6, -10.4], [9.6, -10.4]]) add(x - .2, z - .2, x + .2, z + .2, 4.2, 'metal');
for (const x of [-1, 3]) for (const z of [-17, -13]) add(x - .4, z - .4, x + .4, z + .4, 1.5, 'c0');
building(11, -22, 20, -9, 3.8, 'plaster', { s: [[15.5, 3, 'door'], [12.5, 1.4, 'window']], w: [[-15.5, 2.6, 'door']] });
add(13, -18, 18, -17, 1.1, 'wood'); add(18, -21, 19.5, -19.5, 2.0, 'metal');
// almacén grande
building(24, -34, 42, -9, 6, 'concrete', { s: [[33, 4, 'door'], [27, 1.6, 'window']], n: [[30, 4, 'door']], w: [[-26, 3, 'door']], e: [[-15, 3, 'door']] });
container(30, -22, true, 'c0'); add(34, -28, 38, -25, 1.8, 'crate'); crate(27, -14); crate(28.3, -14.2, 1.1, 1.1); crate(38, -13.5, 1.5, 2.4);
// ---- Sur (z positivo) ----
building(-54, 9, -38, 24, 4.5, 'brick', { n: [[-46, 3, 'door'], [-41, 1.6, 'window']], s: [[-46, 3, 'door']], e: [[16, 2.6, 'door']] });
add(-52, 18, -49, 20, .9, 'wood'); add(-44, 12, -41, 13.2, 1.0, 'wood'); add(-47, 21, -44, 22.4, 1.0, 'metal');
building(-34, 9, -12, 30, 6, 'plaster', { n: [[-28, 3, 'door'], [-18, 3, 'door'], [-23, 1.6, 'window']], s: [[-23, 3, 'door']], w: [[19, 2.6, 'door']], e: [[22, 2.6, 'door']] });
wallX(20, -33.75, -12.25, 6, 'plaster', [[-28, 2.8, 'door'], [-18, 2.8, 'door']]);
add(-32, 11, -29, 12.2, 1.0, 'wood'); add(-22, 13, -15, 14.4, 1.0, 'wood'); add(-30, 24, -26, 26, 1.0, 'wood'); add(-18, 25, -14, 27, 2.0, 'metal');
// parque
add(-4, 18, 5.5, 20.6, 2.6, 'c1');    // autobús volcado
add(-8, 9.6, -7, 14, .8, 'concrete'); add(13, 9.6, 14, 14, .8, 'concrete'); add(-8, 29, 14, 30, .8, 'concrete');
tree(-2, 13); tree(9, 24); tree(1, 27); add(9, 13, 12, 14.2, .9, 'wood'); add(-6, 22, -4, 23.2, .9, 'wood');
// diner
building(18, 10, 34, 28, 4, 'plaster', { n: [[26, 3, 'door'], [21, 1.6, 'window'], [31, 1.6, 'window']], s: [[26, 3, 'door']], w: [[19, 2.6, 'door']] });
add(21, 15, 31, 16.2, 1.1, 'wood'); add(21, 20, 23, 22, .9, 'wood'); add(27, 20, 29, 22, .9, 'wood'); add(30, 23, 33, 24.4, 1.8, 'metal');
// ---- casa segura (este) ----
building(44, -9, 57, 9, 3.6, 'concrete', { w: [[0, 3, 'door'], [-6, 1.6, 'window'], [6, 1.6, 'window']], n: [[51, 1.6, 'window']], s: [[51, 1.6, 'window']] }, .6);
add(47, -8, 49, -6.4, .9, 'wood'); add(47, 6.4, 49, 8, .9, 'wood'); add(54, -8, 56, -5, 1.0, 'wood'); add(54, 5, 56, 8, 2.0, 'metal'); add(50, -1.2, 52, 1.2, .9, 'wood');
add(40, -4.5, 41.6, -2.7, 1.0, 'crate'); add(40, 2.7, 41.6, 4.5, 1.0, 'crate'); add(40, -2.7, 41.6, -2.6, 0.05, 'marking');
// ---- calle: coches y barricadas ----
const cars = [[-50, 4, true, 'c0'], [-44, -5, true, 'c1'], [-36, 3, false, 'metal'], [-30, -3, true, 'c0'], [-24, 5.5, true, 'c2'], [-14, -5, true, 'c1'], [-8, 2, false, 'metal'], [-2, -5.5, true, 'c0'], [6, 4, true, 'c1'], [12, -3, true, 'c2'], [20, 5, false, 'c0'], [27, -5, true, 'metal'], [33, 3, true, 'c1'], [38, -1, false, 'c0']];
for (const c of cars) car(...c);
barrier(-26, 0, false); barrier(-26, 2.5, false); barrier(16, 0, false); barrier(16, -2.6, false); barrier(-42, -1, false);
// ---- callejones y patios traseros (norte) ----
dumpster(-30, -24, false); crate(-30, -14); dumpster(22, -14, false); crate(22.5, -20); barrier(22, -26, false);
container(-14, -38, true, 'c1'); container(2, -40, true, 'c2'); crate(-4, -35); crate(-2.7, -35.5, 1.0, 1.0); container(46, -26, false, 'c0'); container(50, -38, true, 'c1'); crate(40, -44.5, 2, 2); barrier(10, -33, true); barrier(-20, -32, true); dumpster(34, -40, true); crate(14, -30);
// patios traseros (sur)
dumpster(-36, 26, false); crate(-36, 33); container(-20, 38, true, 'c2'); container(-2, 36, true, 'c0'); crate(6, 33); container(20, 38, true, 'c1'); dumpster(16, 22, false); barrier(0, 32, true); container(46, 28, false, 'c2'); container(50, 40, true, 'c0'); crate(40, 36, 2, 2); barrier(-48, 30, true); dumpster(34, 34, true); crate(10, 40);

const spawns = [[[52, -3], [52, -1], [52, 1], [52, 3]]];
writeFileSync(new URL('../data/map.json', import.meta.url), JSON.stringify({ name: 'Calle Muerta', bounds: B, boxes, lights, spawns, spawn_yaw: Math.PI / 2 }));
console.log('boxes', boxes.length);

// ---- comprobación de conectividad (misma rejilla que el juego) ----
const NC = 1.0, W = Math.ceil((B.x1 - B.x0) / NC), H = Math.ceil((B.z1 - B.z0) / NC), walk = new Uint8Array(W * H);
for (let j = 0; j < H; j++) for (let i = 0; i < W; i++) { const x = B.x0 + (i + .5) * NC, z = B.z0 + (j + .5) * NC; let ok = 1; for (const b of boxes) { if (b.y1 <= .1 || b.y0 >= 1.8) continue; if (x > b.x0 - .5 && x < b.x1 + .5 && z > b.z0 - .5 && z < b.z1 + .5) { ok = 0; break; } } walk[j * W + i] = ok; }
const cell = (x, z) => (Math.floor((z - B.z0) / NC)) * W + Math.floor((x - B.x0) / NC);
const seen = new Uint8Array(W * H), q = [cell(52, 0)]; seen[q[0]] = 1;
for (let k = 0; k < q.length; k++) { const c = q[k], cx = c % W, cy = (c / W) | 0; for (const [dx, dy] of [[1, 0], [-1, 0], [0, 1], [0, -1]]) { const nx = cx + dx, ny = cy + dy; if (nx < 0 || ny < 0 || nx >= W || ny >= H) continue; const n = ny * W + nx; if (walk[n] && !seen[n]) { seen[n] = 1; q.push(n); } } }
let tot = 0; for (const v of walk) tot += v; console.log('celdas caminables', tot, 'alcanzables desde la casa segura', q.length);
const probes = { 'calle oeste': [-54, 0], 'callejón A-B': [-30, -20], 'patio norte': [0, -40], 'patio sur': [0, 40], 'interior apartamentos': [-45, -25], 'interior oficina': [-22, 25], 'interior diner': [26, 19], 'interior almacén': [33, -20], 'gasolinera': [2, -15], 'parque': [4, 15], 'este norte': [50, -30], 'este sur': [50, 30] };
for (const [n, [x, z]] of Object.entries(probes)) console.log(n.padEnd(24), seen[cell(x, z)] ? 'OK' : (walk[cell(x, z)] ? 'AISLADO' : 'bloqueado'));
