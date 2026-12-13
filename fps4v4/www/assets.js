// Texturas procedurales (canvas), personajes animados, armas y efectos. Sin archivos externos.
import * as THREE from './three.module.js';

const R = (a, b) => a + Math.random() * (b - a);

function mk(size, draw, { repeat = true, srgb = true } = {}) {
  const c = document.createElement('canvas'); c.width = c.height = size;
  const x = c.getContext('2d'); draw(x, size);
  const t = new THREE.CanvasTexture(c);
  if (repeat) t.wrapS = t.wrapT = THREE.RepeatWrapping;
  if (srgb) t.colorSpace = THREE.SRGBColorSpace;
  t.anisotropy = 4;
  return t;
}
// Dibuja un círculo "envolvente" para que la textura repita sin costuras
function blob(x, s, px, py, r, color) {
  x.fillStyle = color;
  for (const ox of [-s, 0, s]) for (const oy of [-s, 0, s]) {
    x.beginPath(); x.arc(px + ox, py + oy, r, 0, 7); x.fill();
  }
}
function speckle(x, s, n, alpha, dark = false) {
  for (let i = 0; i < n; i++) {
    const v = dark ? 0 : 255;
    x.fillStyle = `rgba(${v},${v},${v},${R(0, alpha)})`;
    x.fillRect(R(0, s), R(0, s), R(1, 3), R(1, 3));
  }
}

// ---------- Texturas del mapa ----------
const grass = mk(512, (x, s) => {
  x.fillStyle = '#5d7c3c'; x.fillRect(0, 0, s, s);
  for (let i = 0; i < 260; i++) blob(x, s, R(0, s), R(0, s), R(10, 40), `hsla(${R(78, 110)},${R(25, 45)}%,${R(28, 42)}%,.22)`);
  for (let i = 0; i < 12; i++) blob(x, s, R(0, s), R(0, s), R(20, 50), 'rgba(110,85,50,.22)');
  for (let i = 0; i < 5000; i++) {
    const px = R(0, s), py = R(0, s), a = R(-.5, .5) - Math.PI / 2, l = R(4, 9);
    x.strokeStyle = `hsla(${R(70, 115)},${R(35, 60)}%,${R(22, 52)}%,.6)`; x.lineWidth = 1;
    x.beginPath(); x.moveTo(px, py); x.lineTo(px + Math.cos(a) * l, py + Math.sin(a) * l); x.stroke();
  }
});
const concrete = mk(256, (x, s) => {
  x.fillStyle = '#8b8e93'; x.fillRect(0, 0, s, s);
  speckle(x, s, 3000, .18); speckle(x, s, 3000, .22, true);
  for (let i = 0; i < 20; i++) blob(x, s, R(0, s), R(0, s), R(10, 35), `rgba(60,60,60,${R(.03, .09)})`);
  // manchas verticales de humedad
  for (let i = 0; i < 8; i++) { const g = x.createLinearGradient(0, 0, 0, s); const px = R(0, s); g.addColorStop(0, 'rgba(40,40,40,.0)'); g.addColorStop(1, 'rgba(40,40,40,.16)'); x.fillStyle = g; x.fillRect(px, 0, R(4, 14), s); }
  x.strokeStyle = 'rgba(0,0,0,.45)'; x.lineWidth = 3;
  x.strokeRect(1, 1, s - 2, s - 2); x.beginPath(); x.moveTo(s / 2, 0); x.lineTo(s / 2, s); x.stroke();
  x.fillStyle = 'rgba(0,0,0,.5)';
  for (const [px, py] of [[14, 14], [s - 14, 14], [14, s - 14], [s - 14, s - 14], [s / 2 + 12, 14], [s / 2 - 12, 14]]) { x.beginPath(); x.arc(px, py, 3, 0, 7); x.fill(); }
});
const brick = mk(256, (x, s) => {
  x.fillStyle = '#a39b8e'; x.fillRect(0, 0, s, s);
  const rows = 8, bh = s / rows, bw = s / 4;
  for (let r = 0; r < rows; r++) for (let c = -1; c < 5; c++) {
    const ox = (r % 2) * bw / 2;
    x.fillStyle = `hsl(${R(5, 18)},${R(40, 55)}%,${R(30, 42)}%)`;
    x.fillRect(c * bw + ox + 2, r * bh + 2, bw - 4, bh - 4);
  }
  speckle(x, s, 2500, .15); speckle(x, s, 2500, .2, true);
});
const crate = mk(256, (x, s) => {
  x.fillStyle = '#a9783f'; x.fillRect(0, 0, s, s);
  for (let p = 0; p < 4; p++) {
    x.fillStyle = `hsl(32,${R(40, 50)}%,${R(36, 46)}%)`; x.fillRect(p * s / 4 + 1, 0, s / 4 - 2, s);
    for (let i = 0; i < 14; i++) { x.strokeStyle = 'rgba(60,35,10,.3)'; x.lineWidth = 1; const gx = p * s / 4 + R(4, s / 4 - 4); x.beginPath(); x.moveTo(gx, 0); x.bezierCurveTo(gx + 4, s / 3, gx - 4, 2 * s / 3, gx, s); x.stroke(); }
  }
  x.strokeStyle = '#5a3a18'; x.lineWidth = 16; x.strokeRect(8, 8, s - 16, s - 16);
  x.lineWidth = 12; x.beginPath(); x.moveTo(12, 12); x.lineTo(s - 12, s - 12); x.moveTo(s - 12, 12); x.lineTo(12, s - 12); x.stroke();
  x.fillStyle = '#c8c8c8';
  for (const [px, py] of [[12, 12], [s - 12, 12], [12, s - 12], [s - 12, s - 12]]) { x.beginPath(); x.arc(px, py, 4, 0, 7); x.fill(); }
  speckle(x, s, 1500, .12, true);
});
function container(base, dark) {
  return mk(256, (x, s) => {
    x.fillStyle = base; x.fillRect(0, 0, s, s);
    for (let i = 0; i < s; i += 8) { x.fillStyle = 'rgba(0,0,0,.22)'; x.fillRect(i, 0, 3, s); x.fillStyle = 'rgba(255,255,255,.08)'; x.fillRect(i + 3, 0, 2, s); }
    for (let i = 0; i < 25; i++) blob(x, s, R(0, s), R(0, s), R(3, 16), `rgba(${dark},${R(.1, .3)})`);
    speckle(x, s, 1500, .15, true);
    x.fillStyle = 'rgba(0,0,0,.35)'; x.fillRect(0, 0, s, 10); x.fillRect(0, s - 10, s, 10);
  });
}
const sky = mk(1024, (x, s) => {
  const g = x.createLinearGradient(0, 0, 0, s); g.addColorStop(0, '#2f6fc0'); g.addColorStop(.55, '#8fc4ec'); g.addColorStop(1, '#d6ecf8');
  x.fillStyle = g; x.fillRect(0, 0, s, s);
  for (let i = 0; i < 70; i++) { const px = R(0, s), py = R(s * .15, s * .6); for (let k = 0; k < 6; k++) blob(x, s, px + R(-40, 40), py + R(-10, 10), R(15, 40), 'rgba(255,255,255,.12)'); }
}, { repeat: false });
const gunMetal = mk(64, (x, s) => { x.fillStyle = '#2a2c30'; x.fillRect(0, 0, s, s); speckle(x, s, 300, .25); speckle(x, s, 300, .3, true); });
const wood = mk(64, (x, s) => {
  x.fillStyle = '#6b4423'; x.fillRect(0, 0, s, s);
  for (let i = 0; i < 12; i++) { x.strokeStyle = `rgba(30,15,5,${R(.15, .4)})`; x.beginPath(); const y = R(0, s); x.moveTo(0, y); x.lineTo(s, y + R(-3, 3)); x.stroke(); }
});
export const tex = {
  grass, concrete, brick, crate, sky,
  containers: [container('#3d5a80', '20,30,50'), container('#8b3a2a', '60,20,10'), container('#4b6b3c', '20,40,15')],
};
grass.repeat.set(32, 32);

// Caja con UV proporcional al tamaño (la textura no se estira)
export function texBox(w, h, d, tile = 4) {
  const g = new THREE.BoxGeometry(w, h, d), uv = g.attributes.uv;
  const dims = [[d, h], [d, h], [w, d], [w, d], [w, h], [w, h]];
  for (let f = 0; f < 6; f++) for (let k = 0; k < 4; k++) {
    const i = f * 4 + k; uv.setXY(i, uv.getX(i) * dims[f][0] / tile, uv.getY(i) * dims[f][1] / tile);
  }
  return g;
}
export function skyDome() {
  const m = new THREE.Mesh(new THREE.SphereGeometry(280, 32, 16),
    new THREE.MeshBasicMaterial({ map: sky, side: THREE.BackSide, fog: false, depthWrite: false }));
  m.renderOrder = -1; return m;
}

// ---------- Armas (modelo 3D) ----------
const gm = new THREE.MeshStandardMaterial({ map: gunMetal, roughness: .45, metalness: .5 });
const wm = new THREE.MeshStandardMaterial({ map: wood, roughness: .8 });
const dm = new THREE.MeshStandardMaterial({ color: 0x15171a, roughness: .5, metalness: .3 });
const glass = new THREE.MeshStandardMaterial({ color: 0x4aa0ff, roughness: .1, metalness: .8 });
function part(g, geo, mat, x, y, z, rx = 0) { const m = new THREE.Mesh(geo, mat); m.position.set(x, y, z); m.rotation.x = rx; m.castShadow = true; g.add(m); return m; }
const B = (w, h, d) => new THREE.BoxGeometry(w, h, d);
const flashTex = (() => mk(64, (x, s) => {
  const g = x.createRadialGradient(s / 2, s / 2, 0, s / 2, s / 2, s / 2);
  g.addColorStop(0, 'rgba(255,255,220,1)'); g.addColorStop(.3, 'rgba(255,200,80,.9)'); g.addColorStop(1, 'rgba(255,120,0,0)');
  x.fillStyle = g; x.fillRect(0, 0, s, s);
  x.strokeStyle = 'rgba(255,230,150,.9)'; x.lineWidth = 3;
  for (let i = 0; i < 6; i++) { const a = i * Math.PI / 3; x.beginPath(); x.moveTo(s / 2, s / 2); x.lineTo(s / 2 + Math.cos(a) * s / 2, s / 2 + Math.sin(a) * s / 2); x.stroke(); }
}, { repeat: false }))();

// Devuelve un grupo con el arma apuntando a -Z; userData.muzzle = punta del cañón
export function buildGun(idx) {
  const i = [1, 0, 4, 2, 3, 5, 6][idx]; // pistola,rifle,subfusil,escopeta,francotirador -> modelo
  const g = new THREE.Group(); let mz = -.5, lh = [-.04, -.07, -.3];
  if (i === 5) { // Vortex: compacto, cargador largo y empuñadura vertical
    part(g, B(.055, .085, .3), gm, 0, 0, 0); part(g, B(.03, .03, .14), dm, 0, .01, -.21); part(g, B(.045, .2, .05), dm, 0, -.15, .03, .05);
    part(g, B(.04, .1, .04), dm, 0, -.08, -.14); part(g, B(.045, .05, .16), dm, 0, .03, .22); part(g, B(.03, .03, .06), dm, 0, .07, -.08); mz = -.29; lh = [-.02, -.1, -.14];
  } else if (i === 6) { // PDW-90: bullpup con cargador superior
    part(g, B(.07, .1, .4), dm, 0, 0, .02); part(g, B(.03, .03, .12), gm, 0, .0, -.24); part(g, B(.05, .035, .24), gm, 0, .075, -.02); part(g, B(.06, .12, .05), dm, 0, -.1, -.05, .1); mz = -.31; lh = [-.02, -.08, -.14];
  } else if (i === 4) { // Subfusil
    part(g, B(.06, .09, .34), gm, 0, 0, 0); part(g, B(.03, .03, .16), dm, 0, .01, -.25); part(g, B(.05, .16, .06), dm, 0, -.12, .04, .1); part(g, B(.05, .08, .14), dm, 0, -.01, .22); mz = -.34; lh = [-.02, -.07, -.18];
  } else if (i === 0) { // Rifle
    part(g, B(.07, .1, .5), gm, 0, 0, 0); part(g, B(.035, .035, .28), dm, 0, .01, -.38); part(g, B(.06, .11, .22), wm, 0, -.02, .34);
    part(g, B(.05, .16, .07), dm, 0, -.12, -.02, .2); part(g, B(.03, .04, .08), dm, 0, .07, -.1); mz = -.55; lh = [-.02, -.08, -.32];
  } else if (i === 1) { // Pistola
    part(g, B(.05, .065, .24), gm, 0, 0, 0); part(g, B(.045, .13, .06), dm, 0, -.09, .08, -.25); mz = -.13; lh = [-.02, -.08, .06];
  } else if (i === 2) { // Escopeta
    part(g, B(.04, .04, .65), gm, 0, .02, -.3); part(g, B(.07, .07, .2), wm, 0, -.02, -.28); part(g, B(.065, .09, .3), wm, 0, -.02, .25); part(g, B(.05, .08, .2), gm, 0, 0, 0); mz = -.63; lh = [-.02, -.07, -.28];
  } else { // Francotirador
    part(g, B(.06, .09, .55), dm, 0, 0, 0); part(g, B(.03, .03, .55), gm, 0, .01, -.55); part(g, B(.06, .1, .28), wm, 0, -.02, .4);
    const sc = part(g, new THREE.CylinderGeometry(.03, .03, .26, 12), dm, 0, .09, -.05); sc.rotation.x = Math.PI / 2;
    part(g, new THREE.CylinderGeometry(.034, .034, .01, 12), glass, 0, .09, -.18).rotation.x = Math.PI / 2; mz = -.83; lh = [-.02, -.08, -.4];
  }
  g.userData.muzzle = new THREE.Vector3(0, .01, mz); g.userData.lhand = lh;
  return g;
}
function makeFlash() {
  const s = new THREE.Sprite(new THREE.SpriteMaterial({ map: flashTex, blending: THREE.AdditiveBlending, depthWrite: false, transparent: true, fog: false }));
  s.scale.set(.35, .35, 1); s.visible = false; return s;
}

// ---------- Personajes ----------
const camoCache = {};
function camo(team) {
  if (camoCache[team]) return camoCache[team];
  const pal = team === 0 ? ['#25446e', '#1c3357', '#3b6aa6', '#10203a'] : ['#7a2a22', '#5a1d17', '#a8473a', '#2b0f0c'];
  return camoCache[team] = mk(128, (x, s) => {
    x.fillStyle = pal[0]; x.fillRect(0, 0, s, s);
    for (let i = 0; i < 40; i++) blob(x, s, R(0, s), R(0, s), R(6, 18), pal[1 + (i % 3)]);
    speckle(x, s, 300, .12);
  });
}
const faceTex = mk(64, (x, s) => {
  x.fillStyle = '#e0b48c'; x.fillRect(0, 0, s, s);
  x.fillStyle = '#fff'; x.fillRect(12, 24, 14, 8); x.fillRect(38, 24, 14, 8);
  x.fillStyle = '#2a1a10'; x.fillRect(18, 25, 6, 7); x.fillRect(40, 25, 6, 7);
  x.fillRect(10, 18, 18, 3); x.fillRect(36, 18, 18, 3); // cejas
  x.fillStyle = '#a0574a'; x.fillRect(24, 44, 16, 4);
  x.fillStyle = 'rgba(90,55,30,.35)'; x.fillRect(0, 50, s, 14);
}, { repeat: false });
const skinMat = new THREE.MeshStandardMaterial({ color: 0xe0b48c, roughness: .9 });
const faceMat = new THREE.MeshStandardMaterial({ map: faceTex, roughness: .9 });
const pantsMat = new THREE.MeshStandardMaterial({ color: 0x2c3036, roughness: .95 });
const bootMat = new THREE.MeshStandardMaterial({ color: 0x14110f, roughness: .8 });

export function buildCharacter(team, owner) {
  const uni = new THREE.MeshStandardMaterial({ map: camo(team), roughness: .9 });
  const vestMat = new THREE.MeshStandardMaterial({ color: team === 0 ? 0x172233 : 0x2a1512, roughness: .8 });
  const root = new THREE.Group(), body = new THREE.Group(); root.add(body);
  const hit = [];
  const tag = (m, head = false) => { m.userData.player = owner; if (head) m.userData.head = true; m.castShadow = true; hit.push(m); return m; };

  // Piernas (pivote en la cadera)
  const mkLeg = x => {
    const p = new THREE.Group(); p.position.set(x, .92, 0);
    const leg = tag(new THREE.Mesh(B(.2, .9, .22), pantsMat)); leg.position.y = -.45; p.add(leg);
    const boot = new THREE.Mesh(B(.22, .16, .3), bootMat); boot.position.set(0, -.84, -.04); boot.castShadow = true; p.add(boot);
    body.add(p); return p;
  };
  const legL = mkLeg(-.13), legR = mkLeg(.13);

  // Torso superior (pivote en la cintura)
  const upper = new THREE.Group(); upper.position.y = .92; body.add(upper);
  const torso = tag(new THREE.Mesh(B(.5, .6, .28), uni)); torso.position.y = .3; upper.add(torso);
  const vest = tag(new THREE.Mesh(B(.54, .38, .32), vestMat)); vest.position.y = .36; upper.add(vest);
  const pack = new THREE.Mesh(B(.34, .4, .14), vestMat); pack.position.set(0, .34, .2); pack.castShadow = true; upper.add(pack);
  const belt = new THREE.Mesh(B(.52, .07, .3), bootMat); belt.position.y = .03; upper.add(belt);

  // Cabeza + casco
  const head = new THREE.Group(); head.position.y = .72; upper.add(head);
  const skull = tag(new THREE.Mesh(B(.24, .26, .24), [skinMat, skinMat, skinMat, skinMat, skinMat, faceMat]), true); skull.position.y = .13; head.add(skull);
  const helmet = tag(new THREE.Mesh(B(.28, .13, .28), uni), true); helmet.position.set(0, .27, .005); head.add(helmet);
  const brim = new THREE.Mesh(B(.28, .03, .08), vestMat); brim.position.set(0, .22, -.15); head.add(brim);

  // Brazos (hombro en upper): apuntan hacia delante sosteniendo el arma
  const mkArm = x => {
    const p = new THREE.Group(); p.position.set(x, .52, 0); p.rotation.order = 'YXZ';
    const a = tag(new THREE.Mesh(B(.15, .34, .15), uni)); a.position.y = -.17; p.add(a);
    const f = tag(new THREE.Mesh(B(.13, .3, .13), skinMat)); f.position.y = -.47; p.add(f);
    upper.add(p); return p;
  };
  const armL = mkArm(-.34), armR = mkArm(.34);

  // Arma (las 4, se muestra la activa)
  const guns = [], flashes = [];
  for (let i = 0; i < 7; i++) {
    const g = buildGun(i); g.position.set(.17, .38, -.33); g.visible = false; upper.add(g); guns.push(g);
    const f = makeFlash(); f.position.copy(g.userData.muzzle); g.add(f); flashes.push(f);
  }
  return { root, body, upper, head, legL, legR, armL, armR, guns, flashes, hit, phase: Math.random() * 6, lean: 0 };
}

// Animación procedural: caminar/correr, salto, apuntado, retroceso, recarga y muerte
export function animateChar(c, p, dt) {
  const sp = Math.hypot(p.vel.x, p.vel.z), amp = Math.min(1, sp / 6);
  c.phase += dt * (3 + sp * 1.4);
  const s = Math.sin(c.phase);
  if (p.alive) {
    c.body.rotation.x = 0; c.body.position.y = 0;
    c.crouchK = (c.crouchK || 0) + ((p.crouch ? 1 : 0) - (c.crouchK || 0)) * Math.min(1, 12 * dt); c.body.scale.y = 1 - c.crouchK * .3;
    const air = !p.onGround;
    c.legL.rotation.x = air ? -.7 : s * .85 * amp; c.legR.rotation.x = air ? .35 : -s * .85 * amp;
    c.upper.position.y = .92 + Math.abs(Math.cos(c.phase)) * .05 * amp - (air ? .03 : 0);
    c.upper.rotation.y = s * .08 * amp;
    c.upper.rotation.z = s * .03 * amp;
    p.kick = Math.max(0, (p.kick || 0) - dt * 7);
    const reload = p.reloadT > 0 ? Math.sin(Math.min(1, 1 - p.reloadT / p.w.reload) * Math.PI) : 0;
    c.upper.rotation.x = p.pitch * .5 + p.kick * .12;
    c.head.rotation.x = p.pitch * .3 - p.kick * .1;
    // Brazos hacia delante (arma); la izquierda sostiene el guardamano
    c.armR.rotation.set(Math.PI / 2 + .05 + reload * .5, .2, 0);
    c.armL.rotation.set(Math.PI / 2 + .1 - reload * .9, -.55 + reload * .3, 0);
    for (let i = 0; i < 7; i++) c.guns[i].visible = i === p.wi;
    const g = c.guns[p.wi];
    g.position.z = -.33 + p.kick * .1; g.rotation.x = reload * -.7 + p.kick * .08;
    for (let i = 0; i < 7; i++) c.flashes[i].visible = i === p.wi && (p.flashT || 0) > 0;
    p.flashT = Math.max(0, (p.flashT || 0) - dt);
    c.flashes[p.wi].material.rotation = Math.random() * 6; c.flashes[p.wi].scale.setScalar(R(.25, .5));
    p.deadT = 0;
  } else {
    c.body.scale.y = 1;
    p.deadT = (p.deadT || 0) + dt;
    const e = Math.min(1, p.deadT / .5), ee = 1 - (1 - e) * (1 - e);
    c.body.rotation.x = ee * (Math.PI / 2 - .05);      // cae de espaldas
    c.body.position.y = ee * .13;
    c.legL.rotation.x = ee * -.2; c.legR.rotation.x = ee * .25;
    c.armL.rotation.set(Math.PI / 2 + ee * 1.2, -.4, 0); c.armR.rotation.set(Math.PI / 2 + ee * 1.6, .5, 0);
    c.head.rotation.x = ee * .35;
    c.flashes.forEach(f => f.visible = false);
  }
}

// ---------- Efectos (chispas, sangre, agujeros de bala) ----------
export function createFX(scene) {
  const pool = [], sparkGeo = new THREE.BoxGeometry(.05, .05, .05);
  for (let i = 0; i < 120; i++) {
    const m = new THREE.Mesh(sparkGeo, new THREE.MeshBasicMaterial({ color: 0xffffff, transparent: true }));
    m.visible = false; m.userData = { v: new THREE.Vector3(), life: 0 }; scene.add(m); pool.push(m);
  }
  let pi = 0;
  const decalGeo = new THREE.CircleGeometry(.07, 10);
  const decalMat = new THREE.MeshBasicMaterial({ color: 0x0b0b0b, transparent: true, opacity: .75, polygonOffset: true, polygonOffsetFactor: -4, depthWrite: false });
  const decals = []; let di = 0;
  const up = new THREE.Vector3(0, 0, 1);
  return {
    burst(pt, normal, color, n = 8, speed = 4) {
      for (let k = 0; k < n; k++) {
        const m = pool[pi++ % pool.length], u = m.userData;
        m.position.copy(pt); m.material.color.setHex(color); m.material.opacity = 1; m.visible = true;
        u.v.set(R(-1, 1), R(-.2, 1.2), R(-1, 1)).addScaledVector(normal, 1.5).normalize().multiplyScalar(R(speed * .4, speed));
        u.life = R(.25, .55); m.scale.setScalar(R(.6, 1.4));
      }
    },
    decal(pt, normal) {
      let d = decals[di % 50];
      if (!d) { d = new THREE.Mesh(decalGeo, decalMat); scene.add(d); decals[di % 50] = d; }
      di++; d.position.copy(pt).addScaledVector(normal, .012);
      d.quaternion.setFromUnitVectors(up, normal);
    },
    update(dt) {
      for (const m of pool) {
        if (!m.visible) continue; const u = m.userData; u.life -= dt;
        if (u.life <= 0) { m.visible = false; continue; }
        u.v.y -= 14 * dt; m.position.addScaledVector(u.v, dt); m.material.opacity = Math.min(1, u.life * 4);
      }
    },
  };
}

// ---------- Armas en primera persona (con brazos) ----------
export function buildViewmodel(camera) {
  const vm = new THREE.Group(); camera.add(vm);
  const sleeve = new THREE.MeshStandardMaterial({ color: 0x25446e, roughness: .9 });
  const guns = [], lhands = [];
  for (let i = 0; i < 7; i++) {
    const g = buildGun(i); g.visible = false; vm.add(g); guns.push(g);
    const f = makeFlash(); f.position.copy(g.userData.muzzle); f.scale.setScalar(.35); g.add(f); g.userData.flash = f;
  }
  // Mano derecha (empuñadura) y mano izquierda (guardamano)
  const mkHand = () => {
    const h = new THREE.Group();
    const fa = new THREE.Mesh(B(.075, .075, .38), sleeve); fa.position.z = .22; h.add(fa);
    const hand = new THREE.Mesh(B(.08, .08, .1), skinMat); h.add(hand);
    return h;
  };
  const hr = mkHand(), hl = mkHand(); vm.add(hr, hl);
  hr.position.set(.02, -.1, .12); hr.rotation.set(-.3, 0, .15);
  return { vm, guns, hr, hl };
}

export function updateViewmodel(v, me, t, dt, st) {
  const sp = Math.hypot(me.vel.x, me.vel.z), amp = me.onGround ? Math.min(1, sp / 6) : 0;
  st.bob += dt * (6 + sp * .8) * (amp > .05 ? 1 : 0);
  const reload = me.reloadT > 0 ? Math.sin(Math.min(1, 1 - me.reloadT / me.w.reload) * Math.PI) : 0;
  st.kick = Math.max(0, st.kick - dt * 9);
  st.swap = Math.max(0, st.swap - dt * 4);
  st.sway.x += (st.dyaw - st.sway.x) * Math.min(1, 10 * dt); st.sway.y += (st.dpitch - st.sway.y) * Math.min(1, 10 * dt);
  st.dyaw = st.dpitch = 0;
  const g = v.guns[me.wi];
  v.guns.forEach((o, i) => o.visible = i === me.wi && me.alive && !(me.scoped));
  // posición base + balanceo al caminar + retroceso + recarga + cambio de arma
  const bx = Math.cos(st.bob) * .012 * amp, by = Math.abs(Math.sin(st.bob)) * .014 * amp;
  const ads = me.ads ? 1 : 0; st.ads += (ads - st.ads) * Math.min(1, 14 * dt);
  v.vm.position.set(.2 - st.ads * .2 + bx * (1 - st.ads) + st.sway.x * .5, -.19 + st.ads * .035 - by * (1 - st.ads) - reload * .22 - st.swap * .35 + st.sway.y * .5, -.42 + st.kick * .08);
  v.vm.rotation.set(st.kick * .12 + reload * -.5 + st.swap * .5, st.sway.x * 1.5, reload * .25);
  // manos
  const lh = g.userData.lhand;
  v.hl.position.set(lh[0] + .0, lh[1], lh[2]); v.hl.rotation.set(-.1, .25, -.25);
  v.hr.visible = v.hl.visible = me.alive && !me.scoped;
  // fogonazo
  const f = g.userData.flash; f.visible = st.flash > 0; st.flash -= dt;
  f.material.rotation = Math.random() * 6; f.scale.setScalar(R(.25, .5));
}

// ---------- Zombis ----------
const zSkinTex = mk(128, (x, s) => {
  x.fillStyle = '#6f8062'; x.fillRect(0, 0, s, s);
  for (let i = 0; i < 40; i++) blob(x, s, R(0, s), R(0, s), R(4, 16), `rgba(${R(40, 90)},${R(60, 100)},${R(40, 70)},.25)`);
  x.strokeStyle = 'rgba(70,30,60,.5)'; x.lineWidth = 1; for (let i = 0; i < 14; i++) { x.beginPath(); let px = R(0, s), py = R(0, s); x.moveTo(px, py); for (let k = 0; k < 4; k++) { px += R(-10, 10); py += R(-10, 10); x.lineTo(px, py); } x.stroke(); }
  speckle(x, s, 300, .12, true);
});
const zFaceTex = mk(64, (x, s) => {
  x.fillStyle = '#718363'; x.fillRect(0, 0, s, s);
  blob(x, s, 20, 30, 12, 'rgba(60,20,50,.35)'); blob(x, s, 44, 30, 12, 'rgba(60,20,50,.35)');
  x.fillStyle = '#0b0b0b'; x.fillRect(10, 22, 16, 11); x.fillRect(38, 22, 16, 11);        // cuencas
  x.fillStyle = '#e8e23a'; x.fillRect(16, 26, 5, 5); x.fillRect(43, 26, 5, 5);             // ojos brillantes
  x.fillStyle = '#1a0606'; x.fillRect(18, 42, 28, 12);                                      // boca
  x.fillStyle = '#d8d2b0'; for (let i = 0; i < 6; i++) x.fillRect(19 + i * 4.5, 42, 3, 4 + (i % 2) * 2);
  x.fillStyle = 'rgba(150,10,10,.7)'; x.fillRect(22, 52, 5, 10); x.fillRect(36, 50, 4, 12);   // sangre
}, { repeat: false });
const zShirtTex = mk(128, (x, s) => {
  x.fillStyle = '#4b4a45'; x.fillRect(0, 0, s, s);
  for (let i = 0; i < 25; i++) blob(x, s, R(0, s), R(0, s), R(6, 20), `rgba(${R(20, 60)},${R(20, 50)},${R(20, 50)},.3)`);
  for (let i = 0; i < 6; i++) blob(x, s, R(0, s), R(0, s), R(6, 18), 'rgba(110,10,10,.5)');
  x.fillStyle = 'rgba(70,60,50,.9)'; for (let i = 0; i < 6; i++) x.fillRect(R(0, s), R(0, s), R(4, 14), R(8, 26)); // rotos
  speckle(x, s, 400, .15, true);
});
const zPantsMat = new THREE.MeshStandardMaterial({ color: 0x353a42, roughness: .95 });
const zMats = {};
function zombieMats(type) {
  if (zMats[type]) return zMats[type];
  const tint = [0, 0xffffff, 0xffd0d0, 0xb8c8a8, 0xc9b6d6][type] || 0xffffff;
  return zMats[type] = {
    skin: new THREE.MeshStandardMaterial({ map: zSkinTex, color: tint, roughness: .85 }),
    face: new THREE.MeshStandardMaterial({ map: zFaceTex, color: tint, roughness: .85, emissive: type === 2 ? 0x330000 : 0x111100, emissiveMap: zFaceTex, emissiveIntensity: .6 }),
    shirt: new THREE.MeshStandardMaterial({ map: zShirtTex, roughness: .95 }),
  };
}
// type: 1 caminante, 2 corredor, 3 tanque, 4 jefe
export function buildZombie(type) {
  const M = zombieMats(type), scale = [1, 1, .95, 1.35, 1.8][type] || 1, bulk = type === 3 ? 1.35 : type === 4 ? 1.2 : 1;
  const root = new THREE.Group(), body = new THREE.Group(); root.add(body); root.scale.setScalar(scale);
  const mkMesh = (geo, mat, x, y, z) => { const m = new THREE.Mesh(geo, mat); m.position.set(x, y, z); m.castShadow = true; return m; };
  const mkLeg = x => { const p = new THREE.Group(); p.position.set(x, .92, 0); p.add(mkMesh(B(.2 * bulk, .9, .22), zPantsMat, 0, -.45, 0)); p.add(mkMesh(B(.22, .14, .28), bootMat, 0, -.85, -.03)); body.add(p); return p; };
  const legL = mkLeg(-.13 * bulk), legR = mkLeg(.13 * bulk);
  const upper = new THREE.Group(); upper.position.y = .92; body.add(upper);
  upper.add(mkMesh(B(.5 * bulk, .62, .28 * bulk), M.shirt, 0, .31, 0));
  const head = new THREE.Group(); head.position.y = .72; upper.add(head);
  head.add(mkMesh(B(.24, .26, .24), [M.skin, M.skin, M.skin, M.skin, M.skin, M.face], 0, .13, 0));
  if (type === 3) upper.add(mkMesh(B(.62, .14, .36), M.skin, 0, .62, 0));   // hombros enormes
  if (type === 4) for (const sx of [-1, 1]) upper.add(mkMesh(new THREE.ConeGeometry(.07, .3, 6), M.skin, sx * .3, .75, 0)); // púas del jefe
  const mkArm = x => { const p = new THREE.Group(); p.position.set(x * bulk, .55, 0); p.rotation.order = 'YXZ'; p.add(mkMesh(B(.15, .34, .15), M.shirt, 0, -.17, 0)); p.add(mkMesh(B(.13, .32, .13), M.skin, 0, -.5, 0)); upper.add(p); return p; };
  const armL = mkArm(-.34), armR = mkArm(.34);
  return { root, body, upper, head, legL, legR, armL, armR, phase: Math.random() * 6, zombie: true };
}
export function animateZombie(c, p, dt, type) {
  const sp = Math.hypot(p.vel.x, p.vel.z), amp = Math.min(1, sp / 3);
  c.phase += dt * (2 + sp * 1.3);
  const s = Math.sin(c.phase);
  p.kick = Math.max(0, (p.kick || 0) - dt * 2.5);
  if (p.alive) {
    c.body.rotation.x = 0; c.body.position.y = 0;
    c.legL.rotation.x = s * .7 * amp; c.legR.rotation.x = -s * .7 * amp;
    c.upper.position.y = .92 + Math.abs(Math.cos(c.phase)) * .04 * amp;
    c.upper.rotation.z = s * .1 * amp; c.upper.rotation.y = s * .15 * amp;
    c.upper.rotation.x = -.22 - p.kick * .4;                         // encorvado hacia delante
    c.head.rotation.x = .25 + Math.sin(c.phase * .5) * .08; c.head.rotation.z = Math.sin(c.phase * .7) * .12;
    const reach = Math.PI / 2 - .1 + Math.sin(c.phase * 1.3) * .12 - p.kick * 1.1; // brazos extendidos; golpe al atacar
    c.armL.rotation.set(reach, .12, 0); c.armR.rotation.set(reach + Math.sin(c.phase) * .1, -.12, 0);
    p.deadT = 0;
  } else {
    p.deadT = (p.deadT || 0) + dt;
    const e = Math.min(1, p.deadT / .6), ee = 1 - (1 - e) * (1 - e);
    c.body.rotation.x = ee * (Math.PI / 2 - .05); c.body.position.y = ee * .13;
    c.armL.rotation.set(Math.PI / 2 + ee * 1.2, -.3, 0); c.armR.rotation.set(Math.PI / 2 + ee * 1.5, .4, 0);
    c.upper.rotation.x = 0; c.head.rotation.x = ee * .3;
  }
}
