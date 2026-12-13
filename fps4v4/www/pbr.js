// Materiales PBR procedurales: albedo + normal + rugosidad generados por código (tileables).
import * as THREE from './three.module.js';

function rng(seed) { let a = seed >>> 0; return () => { a |= 0; a = a + 0x6D2B79F5 | 0; let t = Math.imul(a ^ a >>> 15, 1 | a); t = t + Math.imul(t ^ t >>> 7, 61 | t) ^ t; return ((t ^ t >>> 14) >>> 0) / 4294967296; }; }
// Ruido de valor tileable con rejilla fx × fy (permite ruido anisótropo: vetas, vetas de óxido…)
function makeNoise(seed) {
  const tabs = new Map();
  return (x, y, fx, fy = fx) => {
    fx = Math.max(1, Math.round(fx)); fy = Math.max(1, Math.round(fy));
    const key = fx * 4096 + fy; let t = tabs.get(key);
    if (!t) { t = new Float32Array(fx * fy); const r = rng(seed * 7919 + key); for (let i = 0; i < t.length; i++) t[i] = r(); tabs.set(key, t); }
    const gx = x * fx, gy = y * fy, x0 = Math.floor(gx), y0 = Math.floor(gy), tx = gx - x0, ty = gy - y0;
    const sx = tx * tx * (3 - 2 * tx), sy = ty * ty * (3 - 2 * ty);
    const i0 = ((x0 % fx) + fx) % fx, i1 = (i0 + 1) % fx, j0 = ((y0 % fy) + fy) % fy, j1 = (j0 + 1) % fy;
    const a = t[j0 * fx + i0], b = t[j0 * fx + i1], c = t[j1 * fx + i0], d = t[j1 * fx + i1];
    return a + (b - a) * sx + (c - a + (a - b - c + d) * sx) * sy;
  };
}
const fbm = (n, x, y, base, oct, gain = .5) => { let a = 1, s = 0, tot = 0, f = base; for (let o = 0; o < oct; o++) { s += a * n(x, y, f); tot += a; a *= gain; f *= 2; } return s / tot; };
const clamp01 = v => v < 0 ? 0 : v > 1 ? 1 : v;
const mix = (a, b, t) => a + (b - a) * t;
const hash = (i, j, s = 0) => { let h = (i * 374761393 + j * 668265263 + s * 2147483647) | 0; h = (h ^ (h >>> 13)) * 1274126177 | 0; return ((h ^ (h >>> 16)) >>> 0) / 4294967296; };

// fn(u,v,x,y) -> [r,g,b (0..1), height (0..1), roughness (0..1)]
function bake(size, fn, { normalStrength = 3, post, aniso = 8 } = {}) {
  const alb = document.createElement('canvas'); alb.width = alb.height = size;
  const actx = alb.getContext('2d'), img = actx.createImageData(size, size), H = new Float32Array(size * size), Rg = new Float32Array(size * size);
  for (let y = 0; y < size; y++) for (let x = 0; x < size; x++) {
    const o = fn(x / size, y / size, x, y), i = y * size + x;
    img.data[i * 4] = clamp01(o[0]) * 255; img.data[i * 4 + 1] = clamp01(o[1]) * 255; img.data[i * 4 + 2] = clamp01(o[2]) * 255; img.data[i * 4 + 3] = 255;
    H[i] = o[3]; Rg[i] = o[4];
  }
  actx.putImageData(img, 0, 0); if (post) post(actx, size);
  const nc = document.createElement('canvas'); nc.width = nc.height = size; const nctx = nc.getContext('2d'), nimg = nctx.createImageData(size, size);
  const rc = document.createElement('canvas'); rc.width = rc.height = size; const rctx = rc.getContext('2d'), rimg = rctx.createImageData(size, size);
  for (let y = 0; y < size; y++) for (let x = 0; x < size; x++) {
    const xm = (x - 1 + size) % size, xp = (x + 1) % size, ym = (y - 1 + size) % size, yp = (y + 1) % size;
    const dx = (H[y * size + xp] - H[y * size + xm]) * normalStrength * size / 256, dy = (H[yp * size + x] - H[ym * size + x]) * normalStrength * size / 256;
    const nx = -dx, ny = dy, nz = 1, l = Math.hypot(nx, ny, nz), i = (y * size + x) * 4;
    nimg.data[i] = (nx / l * .5 + .5) * 255; nimg.data[i + 1] = (ny / l * .5 + .5) * 255; nimg.data[i + 2] = (nz / l * .5 + .5) * 255; nimg.data[i + 3] = 255;
    const r = clamp01(Rg[y * size + x]) * 255; rimg.data[i] = rimg.data[i + 1] = rimg.data[i + 2] = r; rimg.data[i + 3] = 255;
  }
  nctx.putImageData(nimg, 0, 0); rctx.putImageData(rimg, 0, 0);
  const T = (c, srgb) => { const t = new THREE.CanvasTexture(c); t.wrapS = t.wrapT = THREE.RepeatWrapping; t.anisotropy = aniso; t.generateMipmaps = true; t.minFilter = THREE.LinearMipmapLinearFilter; if (srgb) t.colorSpace = THREE.SRGBColorSpace; return t; };
  return { map: T(alb, true), normalMap: T(nc, false), roughnessMap: T(rc, false) };
}

// ---------- Hormigón ----------
function concrete(size, aniso) {
  const n = makeNoise(11);
  return bake(size, (u, v, px, py) => {
    const large = fbm(n, u, v, 3, 4), mid = fbm(n, u, v, 16, 3), fine = n(u, v, size / 4) - .5, grain = n(u, v, size / 2) - .5;
    let g = .64 + (large - .5) * .28 + (mid - .5) * .12 + fine * .07 + grain * .05;
    let h = .6 + (mid - .5) * .25 + fine * .12, rough = .86 + (mid - .5) * .12 + grain * .08;
    // poros/cavidades
    const pit = n(u, v, 96, 96); if (pit > .83) { const k = (pit - .83) / .17; g *= 1 - .45 * k; h -= .5 * k; rough += .06; }
    // juntas de encofrado (paneles de 2 m) y orificios de tensores
    const fx = (u * 2) % 1, fy = (v * 2) % 1, dU = Math.min(fx, 1 - fx) * size / 2, dV = Math.min(fy, 1 - fy) * size / 2;
    if (dU < size / 230 || dV < size / 230) { g *= .66; h -= .45; }
    for (const [ax, ay] of [[.17, .17], [.83, .17], [.17, .83], [.83, .83]]) { const d = Math.hypot((fx - ax) * size / 2, (fy - ay) * size / 2); if (d < size / 90) { g *= .35; h -= .8; } else if (d < size / 70) g *= .75; }
    // manchas de humedad / vetas verticales
    const streak = n(u, v, 28, 3) * n(u + .3, v, 7, 2), sm = clamp01((streak - .22) * 3.2) * (1 - v * .6);
    g *= 1 - sm * .42; rough -= sm * .1;
    // grietas
    const cr = Math.abs(fbm(n, u + .1, v + .3, 5, 4) - .5), mask = n(u, v, 4);
    if (cr < .0045 && mask > .5) { g *= .25; h -= .9; }
    const tint = (n(u, v, 6) - .5) * .06;
    return [g + tint, g + tint * .6, g * (1 - tint * .5) + .01, h, rough];
  }, { normalStrength: 4, aniso });
}
// ---------- Ladrillo ----------
function brick(size, aniso) {
  const n = makeNoise(23), rows = 20, cols = 8;
  return bake(size, (u, v) => {
    const r = Math.floor(v * rows), off = (r % 2) * .5, cu = u * cols + off, c = Math.floor(cu), fu = cu - c, fv = v * rows - r;
    const edge = Math.min(fu, 1 - fu, fv * 1.4, (1 - fv) * 1.4), mortarW = .09;
    const id = hash(((c % cols) + cols) % cols, r, 3), grain = n(u, v, 220, 220) - .5, cloud = fbm(n, u, v, 12, 3) - .5;
    if (edge < mortarW) { // mortero
      const m = .60 + grain * .18 + cloud * .15;
      return [m * 1.02, m * .97, m * .88, .05 + grain * .04, .95];
    }
    const bevel = clamp01((edge - mortarW) / .1);
    let rr = mix(.42, .66, id) + cloud * .1 + grain * .10, gg = mix(.14, .24, id) + cloud * .05 + grain * .06, bb = mix(.1, .17, id) + cloud * .04 + grain * .05;
    if (id > .86) { rr *= .7; gg *= .8; bb *= .85; } // ladrillos quemados
    const sh = .75 + bevel * .25; rr *= sh; gg *= sh; bb *= sh;
    // suciedad inferior y hollín en vetas
    const dirt = clamp01(.55 - v * .6 + (n(u, v, 18, 3) - .5)) * .5 + clamp01((n(u, v, 26, 4) - .55) * 2) * .3 * (1 - v);
    rr *= 1 - dirt * .7; gg *= 1 - dirt * .6; bb *= 1 - dirt * .5;
    // eflorescencia
    const ef = clamp01((n(u, v, 9, 7) - .72) * 5) * .45; rr = mix(rr, .8, ef); gg = mix(gg, .78, ef); bb = mix(bb, .72, ef);
    const chip = hash(c, r, 9) > .94 && (fu < .15 || fu > .85) && fv < .3 ? .4 : 0;
    return [rr, gg, bb, .65 + bevel * .25 + grain * .1 - chip, .88 - ef * .05];
  }, { normalStrength: 5, aniso });
}
// ---------- Madera (caja) ----------
function crate(size, aniso, paint) {
  const n = makeNoise(paint ? 37 : 31);
  const brackets = (ctx, s) => { // herrajes y remaches
    ctx.fillStyle = 'rgba(70,72,76,.92)'; const b = s * .11;
    for (const [x, y, w, h] of [[0, 0, b, b * .28], [0, 0, b * .28, b], [s - b, 0, b, b * .28], [s - b * .28, 0, b * .28, b], [0, s - b * .28, b, b * .28], [0, s - b, b * .28, b], [s - b, s - b * .28, b, b * .28], [s - b * .28, s - b, b * .28, b]]) ctx.fillRect(x, y, w, h);
    ctx.fillStyle = 'rgba(150,150,150,.9)'; for (const [x, y] of [[.05, .05], [.95, .05], [.05, .95], [.95, .95], [.5, .05], [.5, .95], [.05, .5], [.95, .5]]) { ctx.beginPath(); ctx.arc(x * s, y * s, s * .011, 0, 7); ctx.fill(); }
    if (paint) { ctx.fillStyle = 'rgba(230,230,210,.82)'; ctx.font = `bold ${s * .1}px sans-serif`; ctx.textAlign = 'center'; ctx.fillText('MUNICIÓN', s * .5, s * .56); ctx.font = `${s * .06}px sans-serif`; ctx.fillText('LOTE 47-B · FRÁGIL', s * .5, s * .66); }
  };
  return bake(size, (u, v) => {
    const frame = .13, inFrame = u < frame || u > 1 - frame || v < frame || v > 1 - frame;
    const diag = Math.abs((u - v)) < .05 || Math.abs((u + v - 1)) < .05;
    // tablones: cada región con su orientación
    let pu, pv, plank;
    if (inFrame) { const horiz = v < frame || v > 1 - frame; pu = horiz ? u : v; pv = horiz ? v : u; plank = Math.floor(pv * 12); }
    else { pu = v; pv = u; plank = Math.floor((u - frame) / (1 - 2 * frame) * 4) + 20; }
    const warp = fbm(n, u, v, 4, 3) * 6;
    const ring = Math.sin((pv * 40 + warp + hash(plank, 1) * 9) * 1.3) * .5 + .5, fibre = n(pu * 1.0, pv, 6, 90), fine = n(u, v, size / 3) - .5;
    let w = .5 + ring * .14 + (fibre - .5) * .18 + fine * .05;
    const tone = hash(plank, 5) * .22 - .11; w += tone * .5;
    let r = w * 1.05, g = w * .66, b = w * .36, h = .6 + ring * .08 + (fibre - .5) * .1, rough = .78 - ring * .08;
    if (inFrame || diag) { r *= .8; g *= .8; b *= .82; h += .08; }
    // juntas entre tablones
    if (!inFrame) { const lu = ((u - frame) / (1 - 2 * frame) * 4) % 1; if (lu < .018 || lu > .982) { r *= .3; g *= .3; b *= .3; h -= .5; } }
    // nudos
    const kn = n(u, v, 7, 7); if (kn > .86) { const k = (kn - .86) / .14; r *= 1 - .5 * k; g *= 1 - .5 * k; b *= 1 - .5 * k; h -= .2 * k; }
    // suciedad en bordes y manchas
    const edgeD = clamp01(.12 - Math.min(u, v, 1 - u, 1 - v)) * 3; const stain = clamp01((fbm(n, u, v, 6, 4) - .5) * 2.4);
    const dk = 1 - edgeD * .5 - stain * .28; r *= dk; g *= dk; b *= dk;
    if (paint) { // pintura verde militar desgastada
      const wear = clamp01((fbm(n, u + .4, v, 9, 4) - .58) * 5 + edgeD * 1.2);
      const pr = .33 + fine * .06, pg = .39 + fine * .06, pb = .22 + fine * .04;
      r = mix(pr, r, wear); g = mix(pg, g, wear); b = mix(pb, b, wear); rough = mix(.62, rough, wear);
    }
    return [r, g, b, h, rough];
  }, { normalStrength: 4, aniso, post: brackets });
}
// ---------- Contenedor metálico corrugado ----------
function container(size, aniso, base, id) {
  const n = makeNoise(50 + id), ridges = 20;
  return bake(size, (u, v) => {
    const ph = u * ridges * Math.PI * 2, prof = Math.sin(ph) * .5 + .5, slope = Math.cos(ph);
    const fine = n(u, v, size / 3) - .5, cloud = fbm(n, u, v, 5, 4);
    const K = 1.45 * (.82 + prof * .22 + fine * .07); let r = base[0] * K, g = base[1] * K, b = base[2] * K;
    let h = .5 + prof * .5, rough = .5 + fine * .12 + (cloud - .5) * .2;
    // pintura saltada → óxido
    const wearN = fbm(n, u + .2, v, 9, 5), edge = clamp01((Math.abs(v - .5) - .42) * 14), wear = clamp01((wearN - .6) * 6 + edge * .8);
    if (wear > 0) { const rust = n(u, v, 30, 30), rr = .38 + rust * .22, rg = .17 + rust * .1, rb = .08 + rust * .05; r = mix(r, rr, wear); g = mix(g, rg, wear); b = mix(b, rb, wear); rough = mix(rough, .92, wear); h -= wear * .08; }
    // vetas de óxido que chorrean
    const stream = clamp01((n(u, v, 40, 3) * n(u + .6, v, 9, 2) - .2) * 3.5) * (1 - v) * (1 - v); r = mix(r, .35, stream * .45); g = mix(g, .16, stream * .45); b = mix(b, .08, stream * .45); rough = mix(rough, .9, stream * .4);
    // suciedad general
    const dirt = clamp01((cloud - .45) * 1.2) * .25 + (1 - v) * .06; r *= 1 - dirt; g *= 1 - dirt; b *= 1 - dirt;
    // marco superior e inferior
    if (v < .03 || v > .97) { r *= .55; g *= .55; b *= .55; h = .95; }
    return [r, g, b, h, rough];
  }, {
    normalStrength: 5, aniso, post: (ctx, s) => {
      ctx.fillStyle = 'rgba(235,235,225,.78)'; ctx.font = `bold ${s * .07}px monospace`; ctx.textAlign = 'left';
      ctx.fillText(['MSKU 482916-3', 'TGHU 773014-8', 'CMAU 120587-1'][id % 3], s * .08, s * .16); ctx.font = `${s * .035}px monospace`; ctx.fillText('22G1  MAX GROSS 30480 KG', s * .08, s * .21);
      ctx.fillStyle = 'rgba(0,0,0,.35)'; ctx.fillRect(s * .55, s * .62, s * .32, s * .012);
    },
  });
}
// ---------- Asfalto/hormigón del suelo ----------
function asphalt(size, aniso) {
  const n = makeNoise(77);
  return bake(size, (u, v, px, py) => {
    const large = fbm(n, u, v, 4, 4), fine = n(u, v, size / 2) - .5, mid = n(u, v, size / 8) - .5;
    let g = .3 + (large - .5) * .1 + fine * .06 + mid * .04, h = .55 + fine * .2 + mid * .1, rough = .9 + fine * .06;
    const agg = n(u, v, size / 3, size / 3); if (agg > .74) { const k = (agg - .74) / .26; g += .22 * k * (hash(px >> 1, py >> 1) * .6 + .4); h += .25 * k; rough -= .1 * k; }
    const cr = Math.abs(fbm(n, u + .5, v + .2, 4, 4) - .5), mask = n(u, v, 3);
    if (cr < .006 && mask > .45) { g *= .3; h -= .8; }
    const patch = clamp01((n(u, v, 3, 3) - .62) * 6); g = mix(g, g * 1.25, patch * .5);
    return [g * 1.0, g * .99, g * .97 + .005, h, rough];
  }, { normalStrength: 3, aniso });
}

// ---------- Decal grande del suelo (no repetitivo): manchas, marcas, líneas, franjas ----------
function floorDecal(MAP) {
  const S = 2048, W = S, Hh = Math.round(S * 84 / 104); const c = document.createElement('canvas'); c.width = W; c.height = Hh; const x = c.getContext('2d');
  const r = rng(5), px = m => (m + 52) / 104 * W, pz = m => (m + 42) / 84 * Hh, sc = W / 104;
  const blob = (X, Y, R, col, a) => { const g = x.createRadialGradient(X, Y, 0, X, Y, R); g.addColorStop(0, col.replace('A', a)); g.addColorStop(1, col.replace('A', 0)); x.fillStyle = g; x.fillRect(X - R, Y - R, R * 2, R * 2); };
  for (let i = 0; i < 90; i++) blob(r() * W, r() * Hh, (20 + r() * 80), 'rgba(15,12,10,A)', .18 + r() * .22);            // aceite/suciedad
  for (let i = 0; i < 40; i++) blob(r() * W, r() * Hh, (15 + r() * 40), 'rgba(110,100,80,A)', .1 + r() * .12);           // polvo
  // marcas de neumático
  x.lineCap = 'round'; for (let i = 0; i < 26; i++) { x.strokeStyle = `rgba(8,8,8,${.12 + r() * .15})`; x.lineWidth = 3 + r() * 4; x.beginPath(); const X = r() * W, Y = r() * Hh, a = r() * 6.28; x.moveTo(X, Y); x.bezierCurveTo(X + Math.cos(a) * 150, Y + Math.sin(a) * 80, X + Math.cos(a) * 300, Y + Math.sin(a) * 200, X + Math.cos(a + .6) * 480, Y + Math.sin(a + .6) * 300); x.stroke(); }
  // líneas pintadas: carriles y bordes de zonas
  const line = (x0, z0, x1, z1, col, w, dash) => { x.strokeStyle = col; x.lineWidth = w * sc; x.setLineDash(dash ? [dash * sc, dash * .7 * sc] : []); x.beginPath(); x.moveTo(px(x0), pz(z0)); x.lineTo(px(x1), pz(z1)); x.stroke(); x.setLineDash([]); };
  for (const s of [-1, 1]) { line(-36, s * 6.3, -12, s * 6.3, 'rgba(235,200,60,.55)', .18); line(-36, s * 6.6, -12, s * 6.6, 'rgba(235,200,60,.55)', .18); line(12, s * 6.4, 36, s * 6.4, 'rgba(235,235,235,.5)', .15, 1.5); }
  line(-36, 0, -11, 0, 'rgba(235,235,235,.35)', .15, 2); line(11, 0, 36, 0, 'rgba(235,235,235,.35)', .15, 2);
  // zonas de aparición (azul atacantes / rojo defensores)
  x.fillStyle = 'rgba(40,90,200,.16)'; x.fillRect(px(-52), pz(-12), 14 * sc, 24 * sc); x.fillStyle = 'rgba(200,50,40,.16)'; x.fillRect(px(38), pz(-12), 14 * sc, 24 * sc);
  x.strokeStyle = 'rgba(255,255,255,.4)'; x.lineWidth = .2 * sc; x.strokeRect(px(-50), pz(-10), 10 * sc, 20 * sc); x.strokeRect(px(40), pz(-10), 10 * sc, 20 * sc);
  // franjas de peligro alrededor de los sitios
  for (const s of Object.values(MAP.sites)) {
    x.save(); x.beginPath(); x.rect(px(s.x - s.r - 1.2), pz(s.z - s.r - 1.2), (s.r * 2 + 2.4) * sc, (s.r * 2 + 2.4) * sc); x.rect(px(s.x - s.r), pz(s.z - s.r), s.r * 2 * sc, s.r * 2 * sc); x.clip('evenodd');
    x.fillStyle = 'rgba(30,30,30,.8)'; x.fillRect(0, 0, W, Hh); x.strokeStyle = 'rgba(235,190,30,.85)'; x.lineWidth = .35 * sc; for (let k = -Hh; k < W + Hh; k += .75 * sc) { x.beginPath(); x.moveTo(k, 0); x.lineTo(k - Hh * .6, Hh); x.stroke(); } x.restore();
  }
  // flechas de dirección
  const arrow = (X, Z, dir, col) => { x.save(); x.translate(px(X), pz(Z)); x.rotate(dir); x.fillStyle = col; x.beginPath(); x.moveTo(0, -1.2 * sc); x.lineTo(1.2 * sc, .6 * sc); x.lineTo(.4 * sc, .6 * sc); x.lineTo(.4 * sc, 2 * sc); x.lineTo(-.4 * sc, 2 * sc); x.lineTo(-.4 * sc, .6 * sc); x.lineTo(-1.2 * sc, .6 * sc); x.closePath(); x.fill(); x.restore(); };
  arrow(-30, 0, Math.PI / 2, 'rgba(235,235,235,.35)'); arrow(-20, 0, Math.PI / 2, 'rgba(235,235,235,.35)'); arrow(30, 0, -Math.PI / 2, 'rgba(235,235,235,.35)');
  const t = new THREE.CanvasTexture(c); t.colorSpace = THREE.SRGBColorSpace; t.anisotropy = 8; return t;
}

export function createWorldMaterials(quality, maxAniso, MAP) {
  const big = quality === 'high' ? 1024 : quality === 'mid' ? 512 : 256, small = quality === 'high' ? 512 : quality === 'mid' ? 256 : 128;
  const an = Math.min(maxAniso, quality === 'low' ? 2 : 8);
  const M = (t, o = {}) => new THREE.MeshStandardMaterial({ ...t, roughness: 1, metalness: 0, normalScale: new THREE.Vector2(1.1, 1.1), ...o });
  const mats = {
    concrete: M(concrete(big, an)), brick: M(brick(big, an)),
    crate: M(crate(small * 1, an, false)), crateGreen: M(crate(small * 1, an, true)),
    c0: M(container(small * 2, an, [.17, .3, .5], 0), { metalness: .45 }),
    c1: M(container(small * 2, an, [.5, .16, .1], 1), { metalness: .45 }),
    c2: M(container(small * 2, an, [.2, .38, .2], 2), { metalness: .45 }),
  };
  const fl = asphalt(big, an); fl.map.repeat.set(13, 10.5); fl.normalMap.repeat.set(13, 10.5); fl.roughnessMap.repeat.set(13, 10.5);
  mats.floor = M(fl, { color: 0xffffff });
  mats.floorDecal = new THREE.MeshStandardMaterial({ map: floorDecal(MAP), transparent: true, roughness: .8, depthWrite: false, polygonOffset: true, polygonOffsetFactor: -1 });
  return mats;
}
