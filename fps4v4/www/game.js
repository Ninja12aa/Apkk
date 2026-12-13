// Cliente: renderizado, entrada, predicción/interpolación de red, HUD y audio.
import * as THREE from './three.module.js';
import { createWorldMaterials } from './pbr.js';
import { tex, texBox, skyDome, buildCharacter, animateChar, buildZombie, animateZombie, createFX, buildViewmodel, updateViewmodel } from './assets.js';
import { DT, WEAPONS, WEAPON_LIST, MAP, ARMOR_COST, P, stepPlayer, lineClear, rayMap } from './shared/sim.js';
import { Match, FREE_KEYS, ZSHOP } from './shared/match.js';

const $ = id => document.getElementById(id);
const isTouch = matchMedia('(pointer:coarse)').matches || 'ontouchstart' in window;
const cfg = JSON.parse(localStorage.getItem('fps4v4') || '{}');
for (const k of ['name', 'server', 'room', 'diff', 'quality', 'assist', 'fireads', 'camera', 'loadout', 'mode']) if (cfg[k]) $(k).value = cfg[k];
if (cfg.sens) $('sens').value = cfg.sens;
if (!$('server').value && location.protocol.startsWith('http') && location.hostname !== 'localhost' && !location.hostname.endsWith('.localhost') && location.port) $('server').value = location.host;
if (!cfg.assist) $('assist').value = isTouch ? 'mid' : 'off';
const save = () => localStorage.setItem('fps4v4', JSON.stringify(Object.fromEntries(['name', 'server', 'room', 'diff', 'quality', 'sens', 'assist', 'fireads', 'camera', 'loadout', 'mode'].map(k => [k, $(k).value]))));

// ---------- Render ----------
const renderer = new THREE.WebGLRenderer({ canvas: $('gl'), antialias: true });
renderer.shadowMap.enabled = true; renderer.shadowMap.type = THREE.PCFSoftShadowMap; renderer.toneMapping = THREE.ACESFilmicToneMapping; renderer.toneMappingExposure = 1.25;
const scene = new THREE.Scene(); scene.background = new THREE.Color(0x9ec9ee); scene.fog = new THREE.Fog(0xa9cde8, 70, 230);
const camera = new THREE.PerspectiveCamera(75, innerWidth / innerHeight, 0.05, 400); camera.rotation.order = 'YXZ'; scene.add(camera);
const dome = skyDome(); scene.add(dome);
{ const pm = new THREE.PMREMGenerator(renderer), es = new THREE.Scene(); es.add(skyDome()); scene.environment = pm.fromScene(es, .04).texture; scene.environmentIntensity = 1.0; }
scene.add(new THREE.HemisphereLight(0xeaf2ff, 0x7a7a72, 1.15));
const sun = new THREE.DirectionalLight(0xfff2dd, 2.4); sun.position.set(40, 80, 25); sun.castShadow = true;
Object.assign(sun.shadow.camera, { left: -75, right: 75, top: 75, bottom: -75, far: 250 }); sun.shadow.bias = -.0004; scene.add(sun);
function applyQuality() {
  const q = $('quality').value;
  renderer.setPixelRatio(q === 'low' ? .7 : q === 'mid' ? Math.min(devicePixelRatio, 1.25) : Math.min(devicePixelRatio, 2));
  renderer.shadowMap.enabled = q !== 'low'; sun.shadow.mapSize.set(q === 'high' ? 2048 : 1024, q === 'high' ? 2048 : 1024);
  if (sun.shadow.map) { sun.shadow.map.dispose(); sun.shadow.map = null; }
  renderer.setSize(innerWidth, innerHeight);
}
addEventListener('resize', () => { camera.aspect = innerWidth / innerHeight; camera.updateProjectionMatrix(); renderer.setSize(innerWidth, innerHeight); });
applyQuality();

// Mundo (materiales PBR procedurales; se genera al empezar para usar la calidad elegida)
const ground = new THREE.Mesh(new THREE.PlaneGeometry(700, 700), new THREE.MeshStandardMaterial({ map: tex.grass, roughness: 1 })); ground.rotation.x = -Math.PI / 2; ground.position.y = -.05; scene.add(ground);
let worldBuilt = false;
function buildWorld() {
  if (worldBuilt) return; worldBuilt = true;
  const M = createWorldMaterials($('quality').value, renderer.capabilities.getMaxAnisotropy(), MAP);
  const floor = new THREE.Mesh(new THREE.PlaneGeometry(104, 84), M.floor); floor.rotation.x = -Math.PI / 2; floor.receiveShadow = true; scene.add(floor);
  const decal = new THREE.Mesh(new THREE.PlaneGeometry(104, 84), M.floorDecal); decal.rotation.x = -Math.PI / 2; decal.position.y = .012; decal.receiveShadow = true; scene.add(decal);
  let ci = 0;
  for (const b of MAP.boxes) {
    const w = b.x1 - b.x0, h = b.y1 - b.y0, d = b.z1 - b.z0;
    const mat = b.kind === 'crate' ? ((ci++ % 2) ? M.crateGreen : M.crate) : M[b.kind];
    const m = new THREE.Mesh(texBox(w, h, d, b.kind === 'crate' ? Math.min(w, d, h, 3) : 4), mat);
    m.position.set((b.x0 + b.x1) / 2, (b.y0 + b.y1) / 2, (b.z0 + b.z1) / 2); m.castShadow = m.receiveShadow = true; scene.add(m);
  }
}
// Marcas de los sitios A/B
function siteDecal(letter, s) {
  const c = document.createElement('canvas'); c.width = c.height = 256; const x = c.getContext('2d');
  x.strokeStyle = '#ffd24a'; x.lineWidth = 12; x.beginPath(); x.arc(128, 128, 112, 0, 7); x.stroke();
  x.setLineDash([22, 18]); x.lineWidth = 6; x.beginPath(); x.arc(128, 128, 92, 0, 7); x.stroke();
  x.setLineDash([]); x.fillStyle = '#ffd24a'; x.font = 'bold 120px sans-serif'; x.textAlign = 'center'; x.textBaseline = 'middle'; x.fillText(letter, 128, 136);
  const m = new THREE.Mesh(new THREE.PlaneGeometry(s.r * 2, s.r * 2), new THREE.MeshBasicMaterial({ map: new THREE.CanvasTexture(c), transparent: true, opacity: .85, depthWrite: false, polygonOffset: true, polygonOffsetFactor: -2 }));
  m.rotation.x = -Math.PI / 2; m.position.set(s.x, .02, s.z); scene.add(m);
}
siteDecal('A', MAP.sites.A); siteDecal('B', MAP.sites.B);

// Bomba
const bombMesh = new THREE.Group();
{ const body = new THREE.Mesh(new THREE.BoxGeometry(.5, .22, .3), new THREE.MeshStandardMaterial({ color: 0x22262b, roughness: .6, metalness: .4 }));
  const led = new THREE.Mesh(new THREE.SphereGeometry(.04, 8, 8), new THREE.MeshBasicMaterial({ color: 0xff2222 })); led.position.set(.15, .13, 0); led.name = 'led';
  body.position.y = .11; bombMesh.add(body, led); bombMesh.visible = false; scene.add(bombMesh); }
const fx = createFX(scene);
const vmRig = buildViewmodel(camera); vmRig.vm.scale.setScalar(.6);
const vmState = { bob: 0, kick: 0, swap: 0, flash: 0, ads: 0, sway: { x: 0, y: 0 }, dyaw: 0, dpitch: 0 };
const tracers = [];

// ---------- Audio (WebAudio sintetizado, espacial con oclusión) ----------
let actx, noiseBuf;
function audio() {
  if (!actx) { try { actx = new (window.AudioContext || window.webkitAudioContext)(); const n = actx.sampleRate; noiseBuf = actx.createBuffer(1, n, n); const d = noiseBuf.getChannelData(0); for (let i = 0; i < n; i++) d[i] = Math.random() * 2 - 1; } catch (e) { } }
  if (actx && actx.state === 'suspended') actx.resume(); return actx;
}
function setListener() {
  if (!actx) return; const l = actx.listener, p = camera.position, f = new THREE.Vector3(0, 0, -1).applyQuaternion(camera.quaternion);
  if (l.positionX) { l.positionX.value = p.x; l.positionY.value = p.y; l.positionZ.value = p.z; l.forwardX.value = f.x; l.forwardY.value = f.y; l.forwardZ.value = f.z; l.upX.value = 0; l.upY.value = 1; l.upZ.value = 0; }
}
// Sonido posicional: ruido filtrado + tono, con atenuación por distancia y oclusión por muros
function sound(pos, { dur = .2, freq = 200, noise = 1, tone = 0, vol = .5, lp = 6000, hp = 40, ref = 8 } = {}) {
  const c = audio(); if (!c) return;
  const g = c.createGain(), f = c.createBiquadFilter(), h = c.createBiquadFilter(); f.type = 'lowpass'; h.type = 'highpass'; h.frequency.value = hp;
  let cut = lp, v = vol;
  let node = g;
  if (pos) {
    const eye = camera.position, occ = !lineClear(eye.x, eye.y, eye.z, pos.x, pos.y, pos.z);
    if (occ) { cut = Math.min(lp, 900); v *= .55; }
    const pan = c.createPanner(); pan.panningModel = 'HRTF'; pan.distanceModel = 'inverse'; pan.refDistance = ref; pan.rolloffFactor = 1.1; pan.maxDistance = 200;
    if (pan.positionX) { pan.positionX.value = pos.x; pan.positionY.value = pos.y; pan.positionZ.value = pos.z; } else pan.setPosition(pos.x, pos.y, pos.z);
    g.connect(pan); pan.connect(c.destination);
  } else g.connect(c.destination);
  f.frequency.value = cut; v = Math.min(1, v);
  g.gain.setValueAtTime(v, c.currentTime); g.gain.exponentialRampToValueAtTime(.0001, c.currentTime + dur);
  if (noise) { const s = c.createBufferSource(); s.buffer = noiseBuf; s.playbackRate.value = .6 + Math.random() * .4; const ng = c.createGain(); ng.gain.value = noise; s.connect(ng); ng.connect(h); s.start(0, Math.random() * .5, dur + .05); }
  if (tone) { const o = c.createOscillator(); o.type = 'square'; o.frequency.setValueAtTime(freq, c.currentTime); o.frequency.exponentialRampToValueAtTime(Math.max(30, freq * .4), c.currentTime + dur); const og = c.createGain(); og.gain.value = tone; o.connect(og); og.connect(h); o.start(); o.stop(c.currentTime + dur + .02); }
  h.connect(f); f.connect(node);
}
const GUNSND = [
  { dur: .16, freq: 300, noise: .8, tone: .25, vol: .55, lp: 5000 },  // pistola
  { dur: .22, freq: 180, noise: 1, tone: .35, vol: .75, lp: 4500 },  // rifle
  { dur: .14, freq: 260, noise: .9, tone: .2, vol: .55, lp: 6000 },   // subfusil
  { dur: .4, freq: 90, noise: 1.2, tone: .4, vol: 1, lp: 3000 },     // escopeta
  { dur: .6, freq: 70, noise: 1.2, tone: .5, vol: 1, lp: 2500, ref: 14 }, // francotirador
  { dur: .09, freq: 340, noise: .9, tone: .15, vol: .45, lp: 7000 },  // Vortex
  { dur: .13, freq: 230, noise: .9, tone: .3, vol: .6, lp: 5500 },   // PDW
];

// ---------- Estado de red / partida ----------
const S = {
  link: null, myId: 0, mySquad: 0, started: false, players: new Map(), roster: new Map(), hist: [],
  snap: null, srvT: 0, recvT: 0, ph: 'buy', pt: 0, rd: 1, sc: [0, 0], sw: 0, bomb: { st: 'none' }, bomber: 0, you: null,
  me: { x: 0, y: 0, z: 0, vx: 0, vy: 0, vz: 0, onGround: true, crouch: false },
  pending: [], seq: 0, acc: 0, wasAlive: false, init: false, spectate: 0, lastEv: 0, ended: false,
};
const view = { yaw: 0, pitch: 0, recoil: 0 };
const keys = {}, btn = { fire: false, ads: false, use: false, jump: false, crouch: false, sprint: false };
let reloadFlag = false, swFlag = 0;
const srvNow = () => S.srvT + (performance.now() - S.recvT) / 1000;
const curKey = () => !S.you ? 'pistol' : WEAPON_LIST[S.you.wk] || 'pistol';
S.tps = $('camera').value !== 'fps'; S.free = true;
// Barra de armas: libre = las 5 en orden fijo; con compra = pistola + arma comprada
const hotKeys = () => S.free ? FREE_KEYS : [(S.you && S.you.primary) || null, 'pistol'].filter(Boolean);
const selectSlot = n => { const k = hotKeys()[n]; if (k) swFlag = WEAPON_LIST.indexOf(k) + 1; };
const cycleWeapon = d => { const h = hotKeys(), i = h.indexOf(curKey()); selectSlot(((i < 0 ? 0 : i) + d + h.length) % h.length); };

class WSLink {
  constructor(url, onmsg, onclose) { this.ws = new WebSocket(url); this.ws.onmessage = e => onmsg(JSON.parse(e.data)); this.ws.onclose = onclose; this.ws.onerror = () => { }; }
  set onopen(f) { this.ws.onopen = f; }
  send(o) { if (this.ws.readyState === 1) this.ws.send(JSON.stringify(o)); }
  close() { this.ws.onclose = null; this.ws.close(); }
}
class LocalLink { // servidor local con el MISMO código de partida (entrenamiento offline)
  constructor(onmsg, name, difficulty) {
    this.m = new Match({ difficulty, loadout: $('loadout').value, mode: $('mode').value }); this.h = this.m.addPlayer(name, false, 0); this.m.fillBots(); this.m.round = 0; this.m.startRound(true);
    this.onmsg = onmsg; this.acc = 0; this.last = performance.now(); this.iv = setInterval(() => this.run(), 8);
    setTimeout(() => { onmsg({ t: 'welcome', id: this.h.id, token: '', room: 'LOCAL', free: this.m.free, zm: this.m.zm, st: this.m.time }); onmsg(this.m.roster()); }, 0);
  }
  run() {
    const now = performance.now(); this.acc += Math.min(250, now - this.last); this.last = now;
    while (this.acc >= 1000 / 30) { this.acc -= 1000 / 30; this.m.tickAll(); const s = this.m.snapshot(this.h.id); s.ev = this.m.flushEvents(); this.onmsg(s); if (this.m.tick % 30 === 0) this.onmsg(this.m.roster()); }
  }
  send(o) { if (o.t === 'in') this.m.queueInput(this.h, o); else if (o.t === 'buy') this.m.buy(this.h, o.item); }
  close() { clearInterval(this.iv); }
}

function connect(mode) {
  save(); audio(); applyQuality();
  $('status').textContent = 'Generando texturas…';
  setTimeout(() => { buildWorld(); connect2(mode); }, 30);
}
function connect2(mode) {
  const name = $('name').value.trim() || 'Jugador';
  $('status').textContent = 'Conectando…';
  const onmsg = onMsg;
  if (mode === 'local') { S.link = new LocalLink(onmsg, name, $('diff').value); return; }
  let host = $('server').value.trim() || (location.protocol.startsWith('http') ? location.host : '');
  if (!host) { $('status').textContent = 'Escribe la dirección del servidor (ej. 192.168.1.20:8080)'; return; }
  const url = /^wss?:\/\//.test(host) ? host : (location.protocol === 'https:' ? 'wss://' : 'ws://') + host.replace(/\/ws$/, '') + '/ws';
  const room = $('room').value.trim();
  let opened = false;
  S.link = new WSLink(url, onmsg, () => { if (!opened) $('status').textContent = 'No se pudo conectar a ' + url; else if (S.started) { showMsg('Conexión perdida', 5000); backToMenu(); $('status').textContent = 'Conexión perdida'; } });
  S.link.onopen = () => { opened = true; S.link.send({ t: 'join', name, room: room || undefined, difficulty: $('diff').value, loadout: $('loadout').value, mode: $('mode').value, token: S.token }); };
}
function backToMenu() {
  if (S.link) S.link.close(); S.link = null; S.started = false; S.init = false; $('menu').style.display = 'flex'; $('hud').style.display = 'none'; $('touch').style.display = 'none'; $('zone').style.display = 'none';
  for (const p of S.players.values()) if (p.char) scene.remove(p.char.root); S.players.clear(); document.exitPointerLock?.();
}

// ---------- Mensajes del servidor ----------
function onMsg(m) {
  if (m.t === 'welcome') { S.free = m.free !== false; S.zm = !!m.zm; S.myId = m.id; S.token = m.token; S.started = true; $('menu').style.display = 'none'; $('hud').style.display = 'block'; $('status').textContent = ''; if (isTouch) { $('touch').style.display = 'block'; $('zone').style.display = 'block'; try { document.documentElement.requestFullscreen(); } catch (e) { } } else renderer.domElement.requestPointerLock(); showMsg('Sala ' + m.room, 2500); lastT = performance.now(); }
  else if (m.t === 'roster') { S.roster.clear(); for (const r of m.pl) S.roster.set(r.id, r); S.hist = m.hist || []; const r = S.roster.get(S.myId); if (r) S.mySquad = r.squad; }
  else if (m.t === 'snap') onSnap(m);
  else if (m.t === 'error') { $('status').textContent = m.msg; }
}
function onSnap(s) {
  S.snap = s; S.srvT = s.st; S.recvT = performance.now();
  const prevPh = S.ph; S.ph = s.ph; S.pt = s.pt; S.rd = s.rd; S.sc = s.sc; S.sw = s.sw; S.bomb = s.bomb; S.bomber = s.bomber; S.you = s.you || S.you; S.ended = s.ended; S.zinfo = s.zm;
  const seen = new Set();
  for (const a of s.pl) {
    const id = a[0]; seen.add(id);
    let p = S.players.get(id);
    if (!p) { p = { id, buf: [], av: { vel: { x: 0, z: 0 }, onGround: true, crouch: false, pitch: 0, reloadT: 0, w: { reload: 1 }, wi: 0, alive: true, kick: 0, flashT: 0, deadT: 0 }, char: null, vis: true, stepD: 0 }; S.players.set(id, p); }
    p.squad = a[10]; p.hp = a[6]; p.alive = !!a[7]; p.crouch = !!a[8]; p.wi = a[9]; p.armor = a[12]; p.vx = a[13]; p.vz = a[14]; p.og = !!a[15]; p.zt = a[16] || 0; p.reloading = !!a[11]; p.vis = true;
    p.buf.push({ t: s.st, x: a[1], y: a[2], z: a[3], yaw: a[4], pitch: a[5] }); if (p.buf.length > 30) p.buf.shift();
    p.x = a[1]; p.y = a[2]; p.z = a[3]; p.yaw = a[4]; p.pitch = a[5];
  }
  for (const [id, p] of S.players) if (!seen.has(id)) { p.vis = false; if (!S.roster.has(id) && s.tick % 60 === 0) { if (p.char) scene.remove(p.char.root); S.players.delete(id); } }
  // reconciliación de mi propio jugador
  const mine = S.players.get(S.myId);
  if (mine && s.you) {
    if (mine.alive && (!S.init || !S.wasAlive)) { Object.assign(S.me, { x: mine.x, y: mine.y, z: mine.z, vx: s.you.vx, vy: s.you.vy, vz: s.you.vz, onGround: true, crouch: false }); S.pending.length = 0; S.init = true; if (!S.wasAlive) { view.yaw = mine.yaw; view.pitch = 0; } }
    else if (mine.alive) {
      const r = { x: mine.x, y: mine.y, z: mine.z, vx: s.you.vx, vy: s.you.vy, vz: s.you.vz, onGround: mine.og, crouch: mine.crouch };
      S.pending = S.pending.filter(i => i.seq > s.ack);
      const frozen = (S.ph === 'buy' && !S.zm) || S.ph === 'ended', spd = WEAPONS[curKey()].speed;
      for (const i of S.pending) stepPlayer(r, i, DT, spd, frozen);
      const e = Math.hypot(r.x - S.me.x, r.y - S.me.y, r.z - S.me.z);
      if (e > 1.5) Object.assign(S.me, r); else if (e > .015) { S.me.x += (r.x - S.me.x) * .5; S.me.y += (r.y - S.me.y) * .5; S.me.z += (r.z - S.me.z) * .5; S.me.vx = r.vx; S.me.vz = r.vz; S.me.vy = r.vy; }
    }
    S.wasAlive = mine.alive;
  }
  if (prevPh !== s.ph && s.ph === 'buy') { $('buy').style.display = 'none'; showMsg(S.zm ? 'OLEADA ' + s.rd + ' — prepárate, compra con B' : 'Ronda ' + s.rd + ' — Fase de compra (B)', 2500); }
  if (prevPh === 'buy' && s.ph === 'live') { $('buy').style.display = 'none'; showMsg(S.zm ? '¡LLEGAN LOS ZOMBIS!' : '¡EMPIEZA LA RONDA!', 1800); beep(700, .25); }
  for (const e of s.ev || []) handleEvent(e);
}

function playerPos(id) { const p = S.players.get(id); return p ? new THREE.Vector3(p.x, p.y + 1.4, p.z) : null; }
function handleEvent(e) {
  const myId = S.myId;
  if (e.e === 'shot') {
    const wi = e.w, from = new THREE.Vector3(...e.o), pl = S.players.get(e.id);
    if (e.id === myId) { vmState.kick = 1; vmState.flash = .06; view.recoil += (WEAPONS[WEAPON_LIST[wi]].recoil * 6); S.shotT = performance.now(); sound(null, { ...GUNSND[wi], vol: GUNSND[wi].vol * .8 }); if (isTouch) try { navigator.vibrate(12); } catch (x) { } }
    else { if (pl) { pl.av.kick = 1; pl.av.flashT = .06; } sound(from, GUNSND[wi]); }
    const dirv = e.id === myId && !(S.tps && tpsOn()) ? new THREE.Vector3(0, -.12, -.6).applyQuaternion(camera.quaternion) : new THREE.Vector3(0, -.2, 0);
    const start = from.clone().add(dirv);
    if (e.id === myId) { selfAv.kick = 1; selfAv.flashT = .06; }
    for (const t of e.t) { const end = new THREE.Vector3(...t); const line = new THREE.Line(new THREE.BufferGeometry().setFromPoints([start, end]), new THREE.LineBasicMaterial({ color: 0xffe08a, transparent: true })); scene.add(line); tracers.push({ line, t: .07 }); }
  } else if (e.e === 'imp') { const n = impactNormal(new THREE.Vector3(...e.p)); fx.burst(new THREE.Vector3(...e.p), n, 0xffd27a, 4, 4); fx.burst(new THREE.Vector3(...e.p), n, 0x999999, 3, 2); fx.decal(new THREE.Vector3(...e.p), n); sound(new THREE.Vector3(...e.p), { dur: .1, noise: .6, vol: .25, lp: 3000, hp: 800 }); }
  else if (e.e === 'hit') {
    fx.burst(new THREE.Vector3(...e.p), new THREE.Vector3(0, 1, 0), e.id !== myId && S.players.get(e.id)?.zt ? 0x4a8a1a : 0xb01818, e.h ? 14 : 8, 3);
    if (e.by === myId) { $('hitm').style.opacity = 1; $('hitm').style.color = e.h ? '#f55' : '#fff'; setTimeout(() => $('hitm').style.opacity = 0, 130); beep(e.h ? 1100 : 700, .07, .12); }
    if (e.id === myId) { $('hit').style.opacity = 1; setTimeout(() => $('hit').style.opacity = 0, 250); damageDir(e.by); sound(null, { dur: .15, noise: .5, tone: .4, freq: 120, vol: .4, lp: 1500 }); }
  } else if (e.e === 'kill') {
    const k = S.roster.get(e.k), v = S.roster.get(e.v), name = r => r ? r.name : (S.zm ? 'Zombi' : e.k === 0 ? 'Bomba' : '?');
    if (S.zm && !v && e.k !== myId) return;
    const wn = e.w >= 0 ? WEAPONS[WEAPON_LIST[e.w]].name : '💥';
    const d = document.createElement('div'); const kc = k && k.squad === S.mySquad ? '#7fb8ff' : '#ff8a7a', vc = v && v.squad === S.mySquad ? '#7fb8ff' : '#ff8a7a';
    d.innerHTML = `<b style="color:${kc}">${name(k)}</b> [${wn}${e.h ? ' 🎯' : ''}] <b style="color:${vc}">${name(v)}</b>`; if (e.k === myId || e.v === myId) d.style.outline = '1px solid #fff';
    $('feed').prepend(d); setTimeout(() => d.remove(), 6000); while ($('feed').children.length > 6) $('feed').lastChild.remove();
    if (e.v === myId) showMsg('Has muerto', 3000);
  } else if (e.e === 'plant') { const r = S.roster.get(e.id); showMsg('¡Bomba plantada en ' + e.site + '!', 3000); beep(500, .3, .2); }
  else if (e.e === 'defuse') showMsg('Bomba desactivada', 3000);
  else if (e.e === 'boom') { const p = new THREE.Vector3(e.x, 1, e.z); for (let i = 0; i < 6; i++) fx.burst(p.clone().add(new THREE.Vector3((Math.random() - .5) * 4, Math.random() * 3, (Math.random() - .5) * 4)), new THREE.Vector3(0, 1, 0), i % 2 ? 0xff8a1a : 0x444444, 18, 10); sound(p, { dur: 1.4, freq: 50, noise: 1.5, tone: .6, vol: 1, lp: 1800, ref: 30 }); shake = 1; }
  else if (e.e === 'zatk') { const z = S.players.get(e.id); if (z) z.av.kick = 1; const zp = z ? new THREE.Vector3(z.x, 1, z.z) : null; sound(zp, { dur: .12, noise: .5, tone: .5, freq: 90, vol: .35, lp: 900 }); }
  else if (e.e === 'rend' && S.zm) showMsg(e.w === S.mySquad ? e.reason : 'GAME OVER — ' + e.reason, 4500);
  else if (e.e === 'rend') { const win = e.w === S.mySquad; showMsg((win ? 'RONDA GANADA' : 'RONDA PERDIDA') + ' — ' + e.reason, 4000); }
  else if (e.e === 'mend') { /* mostrado por el banner final */ }
}
function impactNormal(p) { // normal aproximada de la cara de caja más cercana al punto
  let best = 1e9, n = new THREE.Vector3(0, 1, 0);
  for (const b of MAP.boxes) {
    const c = [[Math.abs(p.x - b.x0), -1, 0, 0], [Math.abs(p.x - b.x1), 1, 0, 0], [Math.abs(p.z - b.z0), 0, 0, -1], [Math.abs(p.z - b.z1), 0, 0, 1], [Math.abs(p.y - b.y1), 0, 1, 0]];
    if (p.x < b.x0 - .05 || p.x > b.x1 + .05 || p.z < b.z0 - .05 || p.z > b.z1 + .05 || p.y > b.y1 + .05) continue;
    for (const [d, x, y, z] of c) if (d < best) { best = d; n.set(x, y, z); }
  }
  if (p.y < .06) n.set(0, 1, 0); return n;
}
let shake = 0;
function beep(f, d, v = .1) { const c = audio(); if (!c) return; const o = c.createOscillator(), g = c.createGain(); o.type = 'sine'; o.frequency.value = f; g.gain.value = v; g.gain.exponentialRampToValueAtTime(.0001, c.currentTime + d); o.connect(g).connect(c.destination); o.start(); o.stop(c.currentTime + d); }
function damageDir(byId) {
  const a = S.players.get(byId); if (!a) return;
  const ang = Math.atan2(-(a.x - S.me.x), -(a.z - S.me.z)) - view.yaw;
  const i = document.createElement('i'); i.style.transform = `rotate(${-ang}rad)`; i.style.opacity = 1; i.style.transition = 'opacity .9s'; $('dmg').appendChild(i);
  requestAnimationFrame(() => i.style.opacity = 0); setTimeout(() => i.remove(), 1000);
}
let msgT;
function showMsg(t, ms = 2000) { $('msg').textContent = t; clearTimeout(msgT); msgT = setTimeout(() => $('msg').textContent = '', ms); }

// ---------- Entrada ----------
const inGame = () => S.started && !S.paused;
addEventListener('keydown', e => {
  if (!S.started || e.target.tagName === 'INPUT') return;
  keys[e.code] = true;
  if (e.code === 'KeyR') reloadFlag = true;
  if (e.code.startsWith('Digit') && $('buy').style.display !== 'flex') selectSlot(+e.code.slice(5) - 1);
  if (e.code === 'KeyQ') cycleWeapon(1);
  if (e.code === 'KeyV') { S.tps = !S.tps; $('camera').value = S.tps ? 'tps' : 'fps'; save(); }
  if (e.code === 'KeyB') toggleBuy();
  if (e.code === 'Tab') { e.preventDefault(); showScore(true); }
  if ($('buy').style.display === 'flex') { const n = +e.key; const L = S.zm ? ZBUY : BUY; if (n >= 1 && n <= L.length) buyItem(L[n - 1][0]); }
});
addEventListener('keyup', e => { keys[e.code] = false; if (e.code === 'Tab') showScore(false); });
addEventListener('mousedown', e => { if (!document.pointerLockElement) return; if (e.button === 0) btn.fire = true; if (e.button === 2) btn.ads = true; });
addEventListener('mouseup', e => { if (e.button === 0) btn.fire = false; if (e.button === 2) btn.ads = false; });
addEventListener('contextmenu', e => e.preventDefault());
addEventListener('wheel', e => { if (S.started) cycleWeapon(e.deltaY > 0 ? 1 : -1); });
addEventListener('mousemove', e => {
  if (document.pointerLockElement !== renderer.domElement) return;
  const k = $('sens').value / 80 * .0022 * (adsOn() && scoped() ? .35 : 1) * lookScale;
  view.yaw -= e.movementX * k; view.pitch = Math.max(-1.5, Math.min(1.5, view.pitch - e.movementY * k)); vmState.dyaw += e.movementX * .00005;
});
document.addEventListener('pointerlockchange', () => { if (!isTouch && S.started) { const locked = document.pointerLockElement === renderer.domElement; $('pause').style.display = locked || $('buy').style.display === 'flex' || $('score').style.display === 'flex' ? 'none' : 'flex'; } });
$('resume').onclick = () => { renderer.domElement.requestPointerLock(); $('pause').style.display = 'none'; };
$('leave').onclick = () => { $('pause').style.display = 'none'; backToMenu(); };
$('bQuick').onclick = () => connect('online'); $('bPractice').onclick = () => connect('local');
$('quality').onchange = () => { applyQuality(); save(); };

// Compra
const ZBUY = [['armor', 'Armadura', () => ZSHOP.armor], ['health', 'Botiquín (+vida)', () => ZSHOP.health], ['damage', 'Mejora de daño (+15%)', () => ZSHOP.damage((S.you && S.you.dl) || 0)]];
const BUY = [['rifle', 'Fusil AR-7'], ['smg', 'Subfusil K-9'], ['vector', 'Subfusil Vortex V-9'], ['pdw', 'Subfusil PDW-90'], ['shotgun', 'Escopeta M-12'], ['sniper', 'Francotirador V-50'], ['armor', 'Armadura']];
function toggleBuy() {
  if ($('buy').style.display === 'flex') { $('buy').style.display = 'none'; if (!isTouch) renderer.domElement.requestPointerLock(); return; }
  if (S.ph !== 'buy') { showMsg(S.zm ? 'La tienda abre entre oleadas' : 'Solo en la fase de compra', 1200); return; }
  renderBuy(); $('buy').style.display = 'flex'; if (!isTouch) document.exitPointerLock();
}
function renderBuy() {
  const m = S.you ? S.you.money : 0; S.lastBuyMoney = m; $('buymoney').textContent = '$' + m;
  $('buyitems').innerHTML = (S.zm ? ZBUY : BUY).map(([k, n, f], i) => { const c = f ? f() : k === 'armor' ? ARMOR_COST : WEAPONS[k].cost; return `<div class="item ${m < c ? 'no' : ''}" data-k="${k}"><span>${i + 1}. ${n}</span><span>$${c}</span></div>`; }).join('');
  for (const el of $('buyitems').children) el.onclick = () => buyItem(el.dataset.k);
}
function buyItem(k) { S.link.send({ t: 'buy', item: k }); setTimeout(() => { if ($('buy').style.display === 'flex') renderBuy(); }, 120); }
// Marcador
function showScore(on) {
  const el = $('score'); if (!on) { el.style.display = 'none'; return; }
  const row = r => `<tr class="${r.id === S.myId ? 'me' : ''}"><td>${r.name}${r.bot ? ' 🤖' : ''}</td><td>${r.k}</td><td>${r.d}</td><td>${r.a}</td><td>${r.sc}</td><td>$${r.money}</td></tr>`;
  const sq = q => [...S.roster.values()].filter(r => r.squad === q).sort((a, b) => b.sc - a.sc);
  const tbl = (q, cls, t) => `<h3 class="${cls}">${t} — ${S.sc[q]}</h3><table><tr><th>Jugador</th><th>K</th><th>M</th><th>A</th><th>Pts</th><th>$</th></tr>${sq(q).map(row).join('')}</table>`;
  $('scoretitle').textContent = S.zm ? `Oleada ${S.rd} · ${S.zinfo ? S.zinfo.kills : 0} zombis abatidos` : `Ronda ${S.rd} · ${S.sw ? 'Equipos cambiados' : 'Primera mitad'}`;
  $('scoretable').innerHTML = S.zm ? tbl(S.mySquad, 'a', 'Supervivientes').replace(/ — \d+<\/h3>/, '</h3>') : tbl(S.mySquad, 'a', 'Tu equipo') + tbl(1 - S.mySquad, 'b', 'Rivales') + `<div class="help">Historial: ${S.hist.map(h => (h.winSquad === S.mySquad ? '✔' : '✘')).join(' ')}</div>`;
  el.style.display = 'flex'; el.style.background = 'rgba(0,0,0,.35)';
}

// Táctil
if (isTouch) {
  let joyId = null, joyO = null, lookId = null, lookL = null; const tmove = { x: 0, y: 0 }; S.tmove = tmove;
  const zone = $('zone'), stick = $('stick'), knob = $('knob');
  zone.addEventListener('touchstart', e => { e.preventDefault(); audio(); for (const t of e.changedTouches) { if (t.clientX < innerWidth * .45 && joyId === null) { joyId = t.identifier; joyO = { x: t.clientX, y: t.clientY }; stick.style.cssText = `display:block;left:${t.clientX - 60}px;top:${t.clientY - 60}px`; knob.style.transform = ''; } else if (lookId === null) { lookId = t.identifier; lookL = { x: t.clientX, y: t.clientY }; } } }, { passive: false });
  zone.addEventListener('touchmove', e => { e.preventDefault(); for (const t of e.changedTouches) { if (t.identifier === joyId) { let dx = (t.clientX - joyO.x) / 55, dy = (t.clientY - joyO.y) / 55; const l = Math.hypot(dx, dy); if (l > 1) { dx /= l; dy /= l; } tmove.x = dx; tmove.y = dy; knob.style.transform = `translate(${dx * 45}px,${dy * 45}px)`; } else if (t.identifier === lookId) { const k = $('sens').value / 80 * .006 * (adsOn() && scoped() ? .4 : 1) * lookScale; view.yaw -= (t.clientX - lookL.x) * k; view.pitch = Math.max(-1.5, Math.min(1.5, view.pitch - (t.clientY - lookL.y) * k)); vmState.dyaw += (t.clientX - lookL.x) * .00005; lookL = { x: t.clientX, y: t.clientY }; } } }, { passive: false });
  const end = e => { for (const t of e.changedTouches) { if (t.identifier === joyId) { joyId = null; tmove.x = tmove.y = 0; stick.style.display = 'none'; } if (t.identifier === lookId) lookId = null; } };
  zone.addEventListener('touchend', end); zone.addEventListener('touchcancel', end);
  const hold = (id, k, toggle) => { const el = $(id); el.addEventListener('touchstart', e => { e.preventDefault(); e.stopPropagation(); audio(); if (toggle) { btn[k] = !btn[k]; el.classList.toggle('on', btn[k]); } else { btn[k] = true; el.classList.add('on'); } }, { passive: false }); if (!toggle) { const u = e => { e.preventDefault(); btn[k] = false; el.classList.remove('on'); }; el.addEventListener('touchend', u); el.addEventListener('touchcancel', u); } };
  const tap = (id, f) => $(id).addEventListener('touchstart', e => { e.preventDefault(); e.stopPropagation(); f(); }, { passive: false });
  hold('bFire', 'fire'); hold('bJump', 'jump'); hold('bUse', 'use'); hold('bAds', 'ads', true); hold('bCrouch', 'crouch', true); hold('bRun', 'sprint', true);
  tap('bReload', () => reloadFlag = true); tap('bSwap', () => cycleWeapon(1)); tap('bCam', () => { S.tps = !S.tps; $('camera').value = S.tps ? 'tps' : 'fps'; save(); }); tap('bBuy', toggleBuy);
}

// ---------- Cámara en tercera persona (sobre el hombro) ----------
const tpsOn = () => S.tps && !(adsOn() && scoped()); // con francotirador apuntando se usa la mira en primera persona
function camRig() {
  const m = S.me, eh = S.eyeH || P.eyeStand, pv = { x: m.x, y: m.y + eh, z: m.z };
  const cy = Math.cos(view.yaw), sy = Math.sin(view.yaw), cp = Math.cos(view.pitch), sp = Math.sin(view.pitch);
  const fwd = { x: -sy * cp, y: sp, z: -cy * cp }, right = { x: cy, y: 0, z: -sy };
  const ads = adsOn(), dist = ads ? 1.7 : 3.3, side = ads ? .45 : .7, up = .18;
  let ox = right.x * side - fwd.x * dist, oy = up - fwd.y * dist, oz = right.z * side - fwd.z * dist;
  const len = Math.hypot(ox, oy, oz), dx = ox / len, dy = oy / len, dz = oz / len;
  const hit = rayMap(pv.x, pv.y, pv.z, dx, dy, dz, len).t, t = Math.min(len, Math.max(.45, hit - .3)); // la cámara no atraviesa paredes
  return { pos: { x: pv.x + dx * t, y: pv.y + dy * t, z: pv.z + dz * t }, fwd, pv };
}
// Punto al que apunta el centro de la pantalla -> yaw/pitch del disparo desde los ojos del personaje
function tpsAim() {
  const { pos, fwd, pv } = camRig();
  const far = rayMap(pos.x, pos.y, pos.z, fwd.x, fwd.y, fwd.z, 200).t;
  let px = pos.x + fwd.x * far, py = pos.y + fwd.y * far, pz = pos.z + fwd.z * far;
  if (Math.hypot(px - pv.x, py - pv.y, pz - pv.z) < 1.5) { px = pv.x + fwd.x * 40; py = pv.y + fwd.y * 40; pz = pv.z + fwd.z * 40; }
  const dx = px - pv.x, dy = py - pv.y, dz = pz - pv.z;
  return { yaw: Math.atan2(-dx, -dz), pitch: Math.atan2(dy, Math.hypot(dx, dz)) };
}
// ---------- Bucle de entrada fijo (30 Hz) y predicción ----------
// Al tocar FUEGO en pantalla táctil se activa la mira (ADS) automáticamente
const adsOn = () => btn.ads || (isTouch && $('fireads').value === 'yes' && btn.fire);
let lookScale = 1;
// Asistencia de puntería (solo mueve la vista del jugador; el servidor sigue validando cada disparo)
const ASSIST = { off: 0, low: .45, mid: 1, high: 1.8 };
function aimAssist(dt, alive) {
  lookScale = 1; const st = ASSIST[$('assist').value] || 0; if (!st || !alive || S.ph === 'buy') return;
  const W = WEAPONS[curKey()], firing = btn.fire || adsOn();
  const ex = S.me.x, ey = S.me.y + (S.eyeH || P.eyeStand), ez = S.me.z;
  const cone = (.045 + (adsOn() ? .02 : 0) + (W.scope ? .02 : 0)) * st, range = W.range;
  let best = null, bd = 1e9;
  for (const p of S.players.values()) {
    if (p.id === S.myId || !p.alive || !p.vis || p.squad === S.mySquad || !p.char) continue;
    const q = p.char.root.position, tx = q.x, ty = q.y + (p.crouch ? .85 : 1.3), tz = q.z;
    const dx = tx - ex, dz = tz - ez, dy = ty - ey, hd = Math.hypot(dx, dz), dist = Math.hypot(hd, dy); if (dist > range) continue;
    let dyaw = Math.atan2(-dx, -dz) - view.yaw; dyaw = Math.atan2(Math.sin(dyaw), Math.cos(dyaw));
    const dpit = Math.atan2(dy, hd) - view.pitch, ang = Math.hypot(dyaw, dpit);
    const size = cone * Math.min(2.2, 14 / Math.max(6, dist) + .5); // más tolerancia cuanto más cerca
    if (ang > size || ang > bd) continue; if (!lineClear(ex, ey, ez, tx, ty, tz)) continue;
    best = { dyaw, dpit, ang, size }; bd = ang;
  }
  if (!best) return;
  lookScale = 1 - .45 * Math.min(1, st) * (1 - best.ang / best.size * .5); // fricción: la vista se frena sobre el enemigo
  if (firing) { const k = Math.min(1, 5 * st * dt); view.yaw += best.dyaw * k; view.pitch = Math.max(-1.5, Math.min(1.5, view.pitch + best.dpit * k)); } // imán suave hacia el pecho
}
const scoped = () => !!WEAPONS[curKey()].scope;
function readMove() {
  let f = 0, s = 0;
  if (keys.KeyW) f += 1; if (keys.KeyS) f -= 1; if (keys.KeyD) s += 1; if (keys.KeyA) s -= 1;
  if (isTouch && S.tmove) { f += -S.tmove.y; s += S.tmove.x; }
  return [Math.max(-1, Math.min(1, f)), Math.max(-1, Math.min(1, s))];
}
function stepInput() {
  const mine = S.players.get(S.myId); if (!mine || !S.init) return;
  let [f, s] = readMove(), yaw = view.yaw, pitch = view.pitch;
  const typing = false;
  if (mine.alive && tpsOn()) { // en 3ª persona el personaje mira al punto de la mira; el movimiento sigue la cámara
    const a = tpsAim(), wx = -Math.sin(view.yaw) * f + Math.cos(view.yaw) * s, wz = -Math.cos(view.yaw) * f - Math.sin(view.yaw) * s;
    f = -Math.sin(a.yaw) * wx - Math.cos(a.yaw) * wz; s = Math.cos(a.yaw) * wx - Math.sin(a.yaw) * wz; yaw = a.yaw; pitch = a.pitch;
  }
  S.aimYaw = yaw; S.aimPitch = pitch;
  const inp = {
    seq: ++S.seq, f, s, yaw, pitch, jump: !!(keys.Space || btn.jump), crouch: !!(keys.ControlLeft || keys.KeyC || btn.crouch), sprint: !!(keys.ShiftLeft || btn.sprint),
    fire: btn.fire && !typing && $('buy').style.display !== 'flex', ads: adsOn(), use: !!(keys.KeyE || btn.use), reload: reloadFlag, sw: swFlag, vt: srvNow() - 0.1,
  };
  reloadFlag = false; swFlag = 0;
  S.link.send({ t: 'in', ...inp });
  if (mine.alive) { stepPlayer(S.me, inp, DT, WEAPONS[curKey()].speed, (S.ph === 'buy' && !S.zm) || S.ph === 'ended'); S.pending.push(inp); if (S.pending.length > 90) S.pending.shift(); }
}

// ---------- Minimapa ----------
const mini = $('mini'), mctx = mini.getContext('2d'), MS = 1.38, MW = mini.width, MH = mini.height;
const miniBase = document.createElement('canvas'); miniBase.width = MW; miniBase.height = MH;
{ const x = miniBase.getContext('2d'); x.fillStyle = 'rgba(30,36,46,.9)'; x.fillRect(0, 0, MW, MH); const col = { concrete: '#8a8f99', brick: '#a05a40', crate: '#b58442', c0: '#4d6e99', c1: '#a04a35', c2: '#557a45' };
  for (const b of MAP.boxes) { x.fillStyle = col[b.kind] || '#888'; x.fillRect((b.x0 + 52) * MS + 4, (b.z0 + 42) * MS + 4, Math.max(1.2, (b.x1 - b.x0) * MS), Math.max(1.2, (b.z1 - b.z0) * MS)); }
  x.fillStyle = '#ffd24a'; x.font = 'bold 12px sans-serif'; x.textAlign = 'center'; for (const [k, s] of Object.entries(MAP.sites)) x.fillText(k, (s.x + 52) * MS + 4, (s.z + 42) * MS + 8); }
function drawMini() {
  mctx.drawImage(miniBase, 0, 0);
  const dot = (x, z, c, r = 3) => { mctx.fillStyle = c; mctx.beginPath(); mctx.arc((x + 52) * MS + 4, (z + 42) * MS + 4, r, 0, 7); mctx.fill(); };
  for (const p of S.players.values()) {
    if (!p.alive || !p.vis || p.id === S.myId) continue;
    dot(p.x, p.z, p.zt ? '#6ccf3a' : p.squad === S.mySquad ? '#4aa3ff' : '#ff4a3d');
  }
  if (S.bomb.st === 'planted' && (Math.floor(performance.now() / 300) % 2)) dot(S.bomb.x, S.bomb.z, '#ffd24a', 4);
  const m = S.me; mctx.save(); mctx.translate((m.x + 52) * MS + 4, (m.z + 42) * MS + 4); mctx.rotate(-view.yaw); mctx.fillStyle = '#fff'; mctx.beginPath(); mctx.moveTo(0, -6); mctx.lineTo(4, 4); mctx.lineTo(-4, 4); mctx.fill(); mctx.restore();
}

// ---------- Bucle de render ----------
let selfChar = null; const selfAv = { vel: { x: 0, z: 0 }, onGround: true, crouch: false, pitch: 0, reloadT: 0, w: { reload: 1 }, wi: 0, alive: true, kick: 0, flashT: 0, deadT: 0 };
const _v = new THREE.Vector3(); let lastT = performance.now(), lastHud = 0;
function angLerp(a, b, k) { let d = b - a; d = Math.atan2(Math.sin(d), Math.cos(d)); return a + d * k; }
function frame(t) {
  requestAnimationFrame(frame);
  const dt = Math.min(.05, (t - lastT) / 1000); lastT = t;
  if (S.started && S.snap) update(dt, t);
  renderer.render(scene, camera);
}
function update(dt, t) {
  const paused = !isTouch && !document.pointerLockElement && $('buy').style.display !== 'flex' && $('score').style.display !== 'flex';
  S.acc += dt; if (S.acc > .25) S.acc = .25;
  while (S.acc >= DT) { S.acc -= DT; if (!paused || true) { if (paused) { btn.fire = false; } stepInput(); } }
  const rt = srvNow() - .1, mine = S.players.get(S.myId);
  // avatares remotos interpolados
  for (const p of S.players.values()) {
    if (p.id === S.myId) continue;
    if (!p.char && (S.roster.size || p.zt)) { p.char = p.zt ? buildZombie(p.zt) : buildCharacter(p.squad === S.mySquad ? 0 : 1, null); scene.add(p.char.root); }
    if (!p.char) continue;
    p.char.root.visible = p.vis;
    const b = p.buf; let i = b.length - 1; while (i > 0 && b[i - 1].t > rt) i--;
    const a = b[Math.max(0, i - 1)], c = b[i], k = a === c ? 1 : Math.max(0, Math.min(1.2, (rt - a.t) / (c.t - a.t || 1)));
    const px = a.x + (c.x - a.x) * k, py = a.y + (c.y - a.y) * k, pz = a.z + (c.z - a.z) * k;
    p.char.root.position.set(px, py, pz); p.char.root.rotation.y = angLerp(a.yaw, c.yaw, Math.min(1, k));
    const av = p.av; av.vel.x = p.vx; av.vel.z = p.vz; av.onGround = p.og; av.crouch = p.crouch; av.pitch = angLerp(a.pitch, c.pitch, Math.min(1, k)); av.alive = p.alive; av.wi = p.wi; av.reloadT = p.reloading ? .5 : 0; av.w.reload = 1; av.kick = Math.max(0, av.kick - dt * 7);
    if (p.zt) { animateZombie(p.char, av, dt, p.zt); if (p.alive && p.vis && (p.gT = (p.gT || Math.random() * 6) - dt) < 0) { p.gT = 4 + Math.random() * 5; const d = Math.hypot(px - S.me.x, pz - S.me.z); if (d < 32) sound(new THREE.Vector3(px, py + 1.5, pz), { dur: .7, freq: p.zt === 3 || p.zt === 4 ? 55 : 95, tone: .7, noise: .25, vol: .3, lp: 700, ref: 5 }); } continue; }
    animateChar(p.char, av, dt); av.flashT = Math.max(0, av.flashT - dt);
    if (p.alive && p.og && !p.crouch && Math.hypot(p.vx, p.vz) > 4.5) { p.stepD += Math.hypot(p.vx, p.vz) * dt; if (p.stepD > 2.1) { p.stepD = 0; sound(new THREE.Vector3(px, py + .1, pz), { dur: .08, noise: .5, vol: .18, lp: 1200, hp: 150, ref: 4 }); } }
  }
  // cámara: jugador, o espectador si estoy muerto
  const alive = mine && mine.alive;
  aimAssist(dt, alive);
  let eye;
  if (alive) {
    const m = S.me; S.eyeH = (S.eyeH || P.eyeStand) + ((m.crouch ? P.eyeCrouch : P.eyeStand) - (S.eyeH || P.eyeStand)) * Math.min(1, 14 * dt);
    eye = _v.set(m.x, m.y + S.eyeH, m.z);
    if (m.onGround && Math.hypot(m.vx, m.vz) > 4.5 && !m.crouch) { S.stepD = (S.stepD || 0) + Math.hypot(m.vx, m.vz) * dt; if (S.stepD > 2.1) { S.stepD = 0; sound(null, { dur: .07, noise: .4, vol: .08, lp: 900, hp: 150 }); } }
    if (tpsOn()) { const rg = camRig(); camera.position.set(rg.pos.x, rg.pos.y, rg.pos.z); }
    else camera.position.copy(eye);
    camera.rotation.set(view.pitch + view.recoil * .5, view.yaw, 0);
  } else {
    const allies = [...S.players.values()].filter(p => p.alive && p.squad === S.mySquad && p.id !== S.myId && p.char);
    const tgt = allies[S.spectate % (allies.length || 1)];
    if (tgt) { tgt.char.root.visible = false; camera.position.set(tgt.char.root.position.x, tgt.char.root.position.y + 1.6, tgt.char.root.position.z); camera.rotation.set(tgt.av.pitch, tgt.char.root.rotation.y, 0); }
    else { camera.position.set(S.me.x, S.me.y + 9, S.me.z + 5); camera.rotation.set(-1.1, 0, 0); }
  }
  view.recoil *= Math.pow(.0005, dt);
  if (shake > 0) { camera.position.x += (Math.random() - .5) * shake * .3; camera.position.y += (Math.random() - .5) * shake * .3; shake = Math.max(0, shake - dt * 1.2); }
  // zoom / ADS
  const W = WEAPONS[curKey()], tps = alive && tpsOn(), zoomT = alive && adsOn() ? 75 / (tps ? 1 + (W.zoom - 1) * .45 : W.zoom) : 75;
  if (Math.abs(camera.fov - zoomT) > .1) { camera.fov += (zoomT - camera.fov) * Math.min(1, 14 * dt); camera.updateProjectionMatrix(); }
  const isScoped = alive && adsOn() && W.scope && camera.fov < 35; $('scope').style.display = isScoped ? 'block' : 'none'; $('cross').style.display = isScoped ? 'none' : 'block';
  // modelo en primera persona
  const y = S.you || {};
  const meV = { vel: { x: S.me.vx, z: S.me.vz }, onGround: S.me.onGround, reloadT: y.reload || 0, w: WEAPONS[curKey()], wi: WEAPON_LIST.indexOf(curKey()), alive, ads: adsOn(), scoped: isScoped || tps };
  updateViewmodel(vmRig, meV, t / 1000, dt, vmState);
  // personaje propio visible en tercera persona (misma animación que los demás)
  if (!selfChar) { selfChar = buildCharacter(0, null); scene.add(selfChar.root); }
  selfChar.root.visible = !!tps;
  if (tps) {
    const m = S.me; selfChar.root.position.set(m.x, m.y, m.z); selfChar.root.rotation.y = S.aimYaw ?? view.yaw;
    selfAv.vel.x = m.vx; selfAv.vel.z = m.vz; selfAv.onGround = m.onGround; selfAv.crouch = m.crouch; selfAv.pitch = S.aimPitch ?? view.pitch; selfAv.alive = true;
    selfAv.wi = S.you ? S.you.wk : 0; selfAv.reloadT = y.reload > 0 ? .5 : 0; selfAv.w.reload = 1; selfAv.kick = Math.max(0, selfAv.kick - dt * 7);
    animateChar(selfChar, selfAv, dt); selfAv.flashT = Math.max(0, selfAv.flashT - dt);
  }
  fx.update(dt); dome.position.copy(camera.position); setListener();
  for (let i = tracers.length - 1; i >= 0; i--) { const tr = tracers[i]; tr.t -= dt; tr.line.material.opacity = Math.max(0, tr.t / .07); if (tr.t <= 0) { scene.remove(tr.line); tr.line.geometry.dispose(); tracers.splice(i, 1); } }
  // bomba
  const bm = S.bomb; bombMesh.visible = bm.st === 'planted' || bm.st === 'defused';
  if (bombMesh.visible) { bombMesh.position.set(bm.x, 0, bm.z); const rate = bm.st === 'planted' ? (bm.t < 10 ? 150 : 500) : 1e9; const on = Math.floor(performance.now() / rate) % 2 === 0; bombMesh.getObjectByName('led').visible = bm.st === 'planted' && on; if (bm.st === 'planted' && on && S.lastBeep !== Math.floor(performance.now() / rate)) { S.lastBeep = Math.floor(performance.now() / rate); sound(new THREE.Vector3(bm.x, .3, bm.z), { dur: .08, tone: .5, freq: 1800, noise: 0, vol: .35, lp: 4000, ref: 10 }); } }
  if (t - lastHud > 60) { lastHud = t; hud(mine, alive); drawMini(); }
}
function fmt(s) { s = Math.max(0, Math.ceil(s)); return Math.floor(s / 60) + ':' + String(s % 60).padStart(2, '0'); }
function hud(mine, alive) {
  const y = S.you || {}, atk = (S.mySquad ^ S.sw) === 0;
  const bm = S.bomb, zi = S.zinfo;
  if (S.zm) {
    $('s0').textContent = 'OLEADA ' + S.rd; $('s1').textContent = zi ? zi.left : 0;
    $('timer').textContent = S.ph === 'buy' ? fmt(S.pt) : '🧟 ' + (zi ? zi.left : 0);
    $('phase').textContent = S.ph === 'buy' ? 'PREPARACIÓN (B = tienda)' : S.ph === 'live' ? 'OLEADA ' + S.rd + ' · ' + (zi ? zi.kills : 0) + ' bajas' : S.ph === 'post' ? 'OLEADA SUPERADA' : 'FIN DE LA PARTIDA';
    if (S.ph === 'ended') $('msg').textContent = 'Sobreviviste hasta la oleada ' + S.rd;
    $('bombmsg').textContent = '';
  } else {
  $('s0').textContent = S.sc[S.mySquad]; $('s1').textContent = S.sc[1 - S.mySquad];
  $('timer').textContent = bm.st === 'planted' ? '💣 ' + Math.max(0, bm.t).toFixed(1) : fmt(S.pt);
  $('phase').textContent = (S.ph === 'buy' ? 'COMPRA' : S.ph === 'live' ? 'RONDA ' + S.rd : S.ph === 'post' ? 'FIN DE RONDA' : 'PARTIDA TERMINADA') + ' · ' + (atk ? 'ATACAS' : 'DEFIENDES');
  if (S.ph === 'ended') { const w = S.snap.winner; $('msg').textContent = w < 0 ? 'EMPATE' : w === S.mySquad ? '¡VICTORIA!' : 'DERROTA'; }
  const hk = hotKeys(), inv = new Map((y.inv || []).map(a => [a[0], a])), hs = hk.map((k, i) => { const wi = WEAPON_LIST.indexOf(k), a = inv.get(wi); return `<div class="slot ${k === curKey() ? 'cur' : ''} ${a ? '' : 'empty'}" data-i="${i}"><b>${i + 1}</b>${WEAPONS[k].name.split(' ')[0]}<br>${a ? a[1] + '/' + a[2] : '-'}</div>`; }).join('');
  if (hs !== S.hotHtml) { S.hotHtml = hs; $('hotbar').innerHTML = hs; for (const el of $('hotbar').children) { el.onclick = () => selectSlot(+el.dataset.i); el.ontouchstart = ev => { ev.preventDefault(); ev.stopPropagation(); selectSlot(+el.dataset.i); }; } }
  $('vitals').textContent = `❤ ${mine ? mine.hp : 0}   🛡 ${y.armor || 0}`;
  const k = curKey(), W = WEAPONS[k];
  $('wname').textContent = W.name + (y.reload > 0 ? ' · recargando' : ''); $('ammo').textContent = `${y.mag ?? 0} / ${y.res ?? 0}`; $('money').textContent = '$' + (y.money || 0);
  $('bombmsg').textContent = bm.st === 'planted' ? (atk ? 'Defiende la bomba (' + bm.site + ')' : '¡Desactiva la bomba en ' + bm.site + '!') : S.ph === 'live' ? (atk ? (S.bomber === S.myId ? 'Llevas la bomba: ve a un sitio (A/B) y mantén E' : 'Escolta al portador de la bomba') : 'Defiende los sitios A y B') : '';
  }
  const u = y.use || 0, need = atk ? 3.2 : 5; $('usebar').style.display = u > 0 ? 'block' : 'none'; $('usebar').firstChild.style.width = Math.min(100, u / need * 100) + '%'; $('usetxt').textContent = u > 0 ? (atk ? 'Plantando…' : 'Desactivando…') : '';
  $('squad').innerHTML = [...S.players.values()].filter(p => p.squad === S.mySquad).map(p => { const r = S.roster.get(p.id); return `<div style="opacity:${p.alive ? 1 : .4}">${r ? r.name : p.id}<i style="width:${Math.max(0, p.hp) * .5}px"></i></div>`; }).join('');
  if ($('buy').style.display === 'flex' && S.lastBuyMoney !== y.money) renderBuy();
}
requestAnimationFrame(frame);
window.__fps = { S, view, btn, keys, camera };
