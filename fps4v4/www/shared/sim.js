// Simulación compartida (cliente + servidor). Sin dependencias de Three.js.
export const TICK = 30, DT = 1 / TICK;
export const P = { r: 0.4, hStand: 1.8, hCrouch: 1.2, eyeStand: 1.65, eyeCrouch: 1.05 };
export const GRAV = 26, JUMP = 8.2;

// ---------- Armas ----------
export const WEAPON_LIST = ['pistol', 'rifle', 'smg', 'shotgun', 'sniper', 'vector', 'pdw'];
export const WEAPONS = {
  pistol:  { name: 'Pistola P9',     slot: 2, cost: 0,    dmg: 28,  head: 2.6, rate: .17, mag: 15, reserve: 60, reload: 1.5, spread: .004, moveSpread: .012, recoil: .004, auto: false, pellets: 1, speed: 1.0,  range: 60,  pen: .55, reward: 300, zoom: 1.3 },
  rifle:   { name: 'Fusil AR-7',     slot: 1, cost: 2700, dmg: 29,  head: 3.6, rate: .1,  mag: 30, reserve: 90, reload: 2.3, spread: .003, moveSpread: .03,  recoil: .006, auto: true,  pellets: 1, speed: .92,  range: 120, pen: .75, reward: 300, zoom: 1.6 },
  smg:     { name: 'Subfusil K-9',   slot: 1, cost: 1500, dmg: 20,  head: 3.0, rate: .075,mag: 30, reserve: 120,reload: 1.9, spread: .006, moveSpread: .018, recoil: .005, auto: true,  pellets: 1, speed: 1.0,  range: 60,  pen: .5,  reward: 600, zoom: 1.4 },
  shotgun: { name: 'Escopeta M-12',  slot: 1, cost: 1800, dmg: 11,  head: 1.6, rate: .9,  mag: 6,  reserve: 30, reload: 2.8, spread: .045, moveSpread: .02,  recoil: .03,  auto: false, pellets: 9, speed: .95,  range: 25,  pen: .45, reward: 900, zoom: 1.2 },
  vector:  { name: 'Subfusil Vortex V-9', slot: 1, cost: 1700, dmg: 17, head: 2.8, rate: .055, mag: 33, reserve: 99, reload: 1.8, spread: .007, moveSpread: .015, recoil: .004, auto: true, pellets: 1, speed: 1.0, range: 55, pen: .45, reward: 600, zoom: 1.4 },
  pdw:     { name: 'Subfusil PDW-90',   slot: 1, cost: 2350, dmg: 23, head: 3.2, rate: .07,  mag: 50, reserve: 100, reload: 2.6, spread: .005, moveSpread: .02,  recoil: .005, auto: true, pellets: 1, speed: .97, range: 80, pen: .7,  reward: 600, zoom: 1.5 },
  sniper:  { name: 'Francotirador V-50', slot: 1, cost: 4700, dmg: 105, head: 2, rate: 1.5, mag: 5, reserve: 20, reload: 3.2, spread: .001, moveSpread: .12,  recoil: .02,  auto: false, pellets: 1, speed: .85,  range: 300, pen: .85, reward: 100, zoom: 3.5, scope: true },
};
export const ARMOR_COST = 650;

// ---------- Mapa: INDUSTRIAL DISTRICT (simétrico en Z para equilibrio) ----------
export function buildMap() {
  const boxes = [];
  const add = (x0, z0, x1, z1, h, kind, y0 = 0) => boxes.push({ x0: Math.min(x0, x1), z0: Math.min(z0, z1), x1: Math.max(x0, x1), z1: Math.max(z0, z1), y0, y1: y0 + h, kind });
  const addM = (x0, z0, x1, z1, h, kind) => { add(x0, z0, x1, z1, h, kind); add(x0, -z1, x1, -z0, h, kind); };
  // Perímetro
  add(-54, -43.2, 54, -42, 7, 'concrete'); add(-54, 42, 54, 43.2, 7, 'concrete');
  add(-53.2, -43.2, -52, 43.2, 7, 'concrete'); add(52, -43.2, 53.2, 43.2, 7, 'concrete');
  // Muros de aparición (3 salidas: norte, centro, sur)
  for (const x of [-38, 38]) { addM(x - .6, -42, x + .6, -28, 5, 'concrete'); addM(x - .6, -22, x + .6, -4, 5, 'concrete'); }
  // Decoración en zonas de aparición
  addM(-50, -26, -47, -23, 1.4, 'crate'); addM(-44, -14, -41, -12, 2.4, 'c1'); addM(-50, -36, -44, -34, 2.6, 'c2');
  addM(50, -26, 47, -23, 1.4, 'crate'); addM(44, -14, 41, -12, 2.4, 'c1'); addM(50, -36, 44, -34, 2.6, 'c2');
  // Carril norte (largo, con coberturas)
  addM(-36, -24.6, -24, -23.4, 4, 'brick'); addM(-16, -24.6, -6, -23.4, 4, 'brick');
  addM(-31, -35, -28, -32, 2, 'crate'); addM(-22, -39, -18, -37, 1.3, 'crate'); addM(-10, -35, -6, -31, 2.4, 'crate');
  addM(0, -38, 7, -36, 3, 'c1'); addM(-16, -30, -8, -27.6, 2.6, 'c0'); addM(-36, -41.6, -27, -40.6, 1, 'c1');
  // Oficinas (interior explorable, dos puertas)
  addM(-32, -19, -20, -18, 4, 'brick'); addM(-32, -19, -31, -9, 4, 'brick'); addM(-32, -10, -20, -9, 4, 'brick');
  addM(-21, -19, -20, -15, 4, 'brick'); addM(-21, -12, -20, -9, 4, 'brick');
  addM(-28, -16, -26, -14, 1.2, 'crate');
  // Corredor medio (oeste)
  addM(-24, -4, -21, -2, 1.3, 'crate'); addM(-16, 5, -14, 8, 2.2, 'crate');
  // Almacén central (interior, puertas E/O)
  addM(-10, -12.6, 10, -11.4, 5, 'concrete');
  addM(-10.6, -12, -9.4, -2.5, 5, 'concrete'); addM(9.4, -12, 10.6, -2.5, 5, 'concrete');
  addM(-3, -6, -1, -4, 5, 'concrete'); addM(3, -8, 6, -5, 1.4, 'crate'); addM(-7, -9, -5, -7, 2.4, 'crate');
  add(-1.5, -1.5, 1.5, 1.5, 1.2, 'crate');
  // Sitio A / B (x 14..34, z ±16..±36)
  addM(12, -16.6, 22, -15.4, 4, 'brick'); addM(28, -16.6, 34, -15.4, 4, 'brick');
  addM(16, -24, 26, -21.6, 2.6, 'c0'); addM(28, -34, 30.4, -27, 2.6, 'c2');
  addM(19, -30, 22, -27, 2.2, 'crate'); addM(30, -24, 33, -21, 2.2, 'crate'); addM(12, -36, 13.2, -30, 4, 'concrete');
  addM(15, -39, 20, -37, 1.4, 'crate');
  // Mid este (zona defensores)
  addM(18, -9, 22, -6, 1.4, 'crate'); addM(28, -6, 31, -2, 2.4, 'crate'); addM(14, -10.6, 20, -9.4, 3, 'concrete'); addM(24, -12, 27, -11, 1, 'c1');
  const spawns = [
    [[-46, -6], [-46, -2], [-46, 2], [-46, 6]],  // atacantes (mirando +X)
    [[46, -6], [46, -2], [46, 2], [46, 6]],      // defensores (mirando -X)
  ];
  const sites = { A: { x: 24, z: -28, r: 5.5 }, B: { x: 24, z: 28, r: 5.5 } };
  return { bounds: { x0: -52, x1: 52, z0: -42, z1: 42 }, boxes, spawns, sites };
}
export const MAP = buildMap();

// ---------- Geometría ----------
export function rayBox(ox, oy, oz, dx, dy, dz, b, maxT = 1e9) {
  let t0 = 0, t1 = maxT;
  const o = [ox, oy, oz], d = [dx, dy, dz], lo = [b.x0, b.y0, b.z0], hi = [b.x1, b.y1, b.z1];
  for (let i = 0; i < 3; i++) {
    if (Math.abs(d[i]) < 1e-9) { if (o[i] < lo[i] || o[i] > hi[i]) return -1; continue; }
    let a = (lo[i] - o[i]) / d[i], c = (hi[i] - o[i]) / d[i];
    if (a > c) { const t = a; a = c; c = t; }
    if (a > t0) t0 = a; if (c < t1) t1 = c;
    if (t0 > t1) return -1;
  }
  return t0;
}
// Distancia al primer impacto con el mapa (o maxT si no hay)
export function rayMap(ox, oy, oz, dx, dy, dz, maxT) {
  let best = maxT, nb = null;
  for (const b of MAP.boxes) { const t = rayBox(ox, oy, oz, dx, dy, dz, b, best); if (t >= 0 && t < best) { best = t; nb = b; } }
  return { t: best, box: nb };
}
export function lineClear(ax, ay, az, bx, by, bz) {
  const dx = bx - ax, dy = by - ay, dz = bz - az, l = Math.hypot(dx, dy, dz) || 1e-6;
  return rayMap(ax, ay, az, dx / l, dy / l, dz / l, l).t >= l - 1e-4;
}
export const heightOf = p => p.crouch ? P.hCrouch : P.hStand;
export const eyeY = p => p.y + (p.crouch ? P.eyeCrouch : P.eyeStand);
// Zonas de daño: piernas, torso y cabeza (AABB)
export function hitZones(x, y, z, crouch) {
  const h = crouch ? P.hCrouch : P.hStand, w = .32;
  const hh = .28, torsoTop = h - hh;
  return [
    { z: 'legs', b: { x0: x - w, x1: x + w, y0: y, y1: y + torsoTop * .42, z0: z - w, z1: z + w } },
    { z: 'torso', b: { x0: x - w, x1: x + w, y0: y + torsoTop * .42, y1: y + torsoTop, z0: z - w, z1: z + w } },
    { z: 'head', b: { x0: x - .2, x1: x + .2, y0: y + torsoTop, y1: y + h, z0: z - .2, z1: z + .2 } },
  ];
}

// ---------- Movimiento ----------
function collideXZ(pos, r, h) {
  for (const b of MAP.boxes) {
    if (pos.y + h <= b.y0 || pos.y >= b.y1 - 1e-3) continue;
    const cx = Math.max(b.x0, Math.min(pos.x, b.x1)), cz = Math.max(b.z0, Math.min(pos.z, b.z1));
    const dx = pos.x - cx, dz = pos.z - cz, d2 = dx * dx + dz * dz;
    if (d2 < r * r) {
      if (d2 > 1e-8) { const d = Math.sqrt(d2), p = r - d; pos.x += dx / d * p; pos.z += dz / d * p; }
      else {
        const ox = Math.min(pos.x - b.x0, b.x1 - pos.x), oz = Math.min(pos.z - b.z0, b.z1 - pos.z);
        if (ox < oz) pos.x += (pos.x - b.x0 < b.x1 - pos.x ? -ox - r : ox + r); else pos.z += (pos.z - b.z0 < b.z1 - pos.z ? -oz - r : oz + r);
      }
    }
  }
}
function groundAt(pos, r) {
  let g = 0;
  for (const b of MAP.boxes)
    if (pos.x > b.x0 - r * .5 && pos.x < b.x1 + r * .5 && pos.z > b.z0 - r * .5 && pos.z < b.z1 + r * .5 && pos.y >= b.y1 - .6 && b.y1 > g) g = b.y1;
  return g;
}
// p: {x,y,z,vx,vy,vz,onGround,crouch}; inp: {f,s,yaw,jump,crouch,sprint,ads}; speedMult: del arma
export function stepPlayer(p, inp, dt, speedMult = 1, frozen = false) {
  p.crouch = !!inp.crouch;
  let f = frozen ? 0 : clamp(inp.f, -1, 1), s = frozen ? 0 : clamp(inp.s, -1, 1);
  const sy = Math.sin(inp.yaw), cy = Math.cos(inp.yaw);
  let wx = -sy * f + cy * s, wz = -cy * f - sy * s;
  const l = Math.hypot(wx, wz); if (l > 1) { wx /= l; wz /= l; }
  const base = p.crouch ? 3 : inp.sprint && f > 0 ? 8 : 6;
  const speed = base * speedMult * (inp.ads ? .65 : 1);
  const acc = p.onGround ? 14 : 3;
  const k = Math.min(1, acc * dt);
  p.vx += (wx * speed - p.vx) * k; p.vz += (wz * speed - p.vz) * k;
  if (!frozen && inp.jump && p.onGround && !p.crouch) { p.vy = JUMP; p.onGround = false; }
  p.vy -= GRAV * dt;
  p.x += p.vx * dt; p.y += p.vy * dt; p.z += p.vz * dt;
  collideXZ(p, P.r, heightOf(p));
  const g = groundAt(p, P.r);
  if (p.y <= g) { p.y = g; if (p.vy < 0) p.vy = 0; p.onGround = true; } else p.onGround = false;
  const B = MAP.bounds;
  p.x = clamp(p.x, B.x0 + P.r, B.x1 - P.r); p.z = clamp(p.z, B.z0 + P.r, B.z1 - P.r);
}
export function clamp(v, a, b) { v = +v; if (!(v === v)) return 0; return v < a ? a : v > b ? b : v; }

// ---------- Navegación (rejilla + A*) para bots ----------
const NC = 1.5, NX0 = MAP.bounds.x0, NZ0 = MAP.bounds.z0;
const NW = Math.ceil((MAP.bounds.x1 - NX0) / NC), NH = Math.ceil((MAP.bounds.z1 - NZ0) / NC);
const walk = new Uint8Array(NW * NH);
for (let j = 0; j < NH; j++) for (let i = 0; i < NW; i++) {
  const x = NX0 + (i + .5) * NC, z = NZ0 + (j + .5) * NC; let ok = 1;
  for (const b of MAP.boxes) { if (b.y1 <= .1) continue; if (x > b.x0 - .55 && x < b.x1 + .55 && z > b.z0 - .55 && z < b.z1 + .55) { ok = 0; break; } }
  walk[j * NW + i] = ok;
}
const cellOf = (x, z) => [clamp(Math.floor((x - NX0) / NC), 0, NW - 1), clamp(Math.floor((z - NZ0) / NC), 0, NH - 1)];
function nearestWalk(i, j) {
  if (walk[j * NW + i]) return [i, j];
  for (let r = 1; r < 8; r++) for (let dj = -r; dj <= r; dj++) for (let di = -r; di <= r; di++) {
    const a = i + di, b = j + dj; if (a < 0 || b < 0 || a >= NW || b >= NH) continue;
    if (walk[b * NW + a]) return [a, b];
  } return null;
}
export function findPath(x0, z0, x1, z1) {
  const s = nearestWalk(...cellOf(x0, z0)), g = nearestWalk(...cellOf(x1, z1)); if (!s || !g) return [];
  const N = NW * NH, gS = new Float32Array(N).fill(1e9), from = new Int32Array(N).fill(-1), closed = new Uint8Array(N);
  const si = s[1] * NW + s[0], gi = g[1] * NW + g[0], open = [si]; gS[si] = 0;
  const hf = i => Math.hypot((i % NW) - g[0], ((i / NW) | 0) - g[1]);
  const fs = new Map([[si, hf(si)]]);
  let it = 0;
  while (open.length && it++ < 6000) {
    let bi = 0; for (let k = 1; k < open.length; k++) if (fs.get(open[k]) < fs.get(open[bi])) bi = k;
    const cur = open[bi]; open.splice(bi, 1); if (cur === gi) break; closed[cur] = 1;
    const cx = cur % NW, cy = (cur / NW) | 0;
    for (let dj = -1; dj <= 1; dj++) for (let di = -1; di <= 1; di++) {
      if (!di && !dj) continue; const nx = cx + di, ny = cy + dj; if (nx < 0 || ny < 0 || nx >= NW || ny >= NH) continue;
      const ni = ny * NW + nx; if (!walk[ni] || closed[ni]) continue;
      if (di && dj && (!walk[cy * NW + nx] || !walk[ny * NW + cx])) continue;
      const ng = gS[cur] + (di && dj ? 1.414 : 1);
      if (ng < gS[ni]) { gS[ni] = ng; from[ni] = cur; fs.set(ni, ng + hf(ni)); if (!open.includes(ni)) open.push(ni); }
    }
  }
  if (from[gi] < 0 && gi !== si) return [];
  const path = []; for (let c = gi; c !== -1; c = from[c]) path.push({ x: NX0 + ((c % NW) + .5) * NC, z: NZ0 + (((c / NW) | 0) + .5) * NC });
  path.reverse();
  return path;
}
export const navWalkable = (x, z) => { const [i, j] = cellOf(x, z); return !!walk[j * NW + i]; };
