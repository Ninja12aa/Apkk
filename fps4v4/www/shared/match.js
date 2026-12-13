// Lógica autoritativa de partida: BOMBA TÁCTICA 4v4 (atacantes vs defensores).
// La usa el servidor dedicado y también el modo entrenamiento offline.
import { DT, WEAPONS, WEAPON_LIST, ARMOR_COST, MAP, P, stepPlayer, rayBox, rayMap, lineClear, hitZones, heightOf, eyeY, clamp, findPath } from './sim.js';

export const FREE_KEYS = ['rifle', 'smg', 'shotgun', 'pistol', 'sniper']; // orden de la barra de armas
export const ZTYPES = {
  1: { name: 'Caminante', hp: 90,   speed: 3.1, dmg: 14, atk: .9,  reward: 70,   scale: 1 },
  2: { name: 'Corredor',  hp: 60,   speed: 5.4, dmg: 10, atk: .7,  reward: 90,   scale: .95 },
  3: { name: 'Tanque',    hp: 480,  speed: 2.3, dmg: 36, atk: 1.2, reward: 220,  scale: 1.35 },
  4: { name: 'Jefe',      hp: 2600, speed: 3.0, dmg: 55, atk: 1.1, reward: 1200, scale: 1.8 },
};
export const ZSHOP = { armor: 300, health: 200, damage: lvl => 800 * (lvl + 1) };
const ZSPAWNS = [[46, -32], [46, 32], [46, 0], [30, -39], [30, 39], [-20, -39], [-20, 39], [0, -30], [0, 30], [40, -8], [40, 8], [14, -4], [14, 4], [-30, -30], [-30, 30], [20, -20], [20, 20]];
export const RULES = {
  buyTime: 10, roundTime: 100, postTime: 5, plantTime: 3.2, defuseTime: 5, bombTime: 35,
  halfRounds: 6, winRounds: 7, startMoney: 800, maxMoney: 9000, winBonus: 3000, lossBase: 1400, lossStep: 500, plantBonus: 300,
  respawnless: true, endedTime: 12,
};
const DIFF = {
  easy:   { react: .65, err: .07,  turn: 4,  aimHead: .1, acc: .6 },
  normal: { react: .38, err: .035, turn: 7,  aimHead: .25, acc: .85 },
  hard:   { react: .2,  err: .015, turn: 11, aimHead: .4, acc: 1 },
};
const rnd = (a, b) => a + Math.random() * (b - a);
const dir = (yaw, pitch) => [-Math.sin(yaw) * Math.cos(pitch), Math.sin(pitch), -Math.cos(yaw) * Math.cos(pitch)];

export class Match {
  constructor(opts = {}) {
    this.difficulty = opts.difficulty || 'normal';
    this.zm = opts.mode !== 'bomb';          // modo por defecto: 4 jugadores vs zombis por oleadas
    this.maxHumans = this.zm ? 4 : 8;
    this.free = this.zm || opts.loadout !== 'buy';   // arsenal libre: las 5 armas siempre disponibles y cambiables
    this.players = new Map(); this.nextId = 1;
    this.time = 0; this.tick = 0; this.events = [];
    this.history = [];           // historial de rondas
    this.resetMatch();
  }
  // ---------- Gestión de jugadores ----------
  addPlayer(name, bot = false, squad = null) {
    if (squad === null && this.zm) squad = 0;
    if (squad === null) {
      const c = [0, 0]; for (const p of this.players.values()) c[p.squad]++;
      squad = c[0] <= c[1] ? 0 : 1;
      if (c[squad] >= 4) squad = 1 - squad;
    }
    const p = {
      id: this.nextId++, name, bot, squad, token: Math.random().toString(36).slice(2),
      x: 0, y: 0, z: 0, vx: 0, vy: 0, vz: 0, yaw: 0, pitch: 0, onGround: true, crouch: false,
      hp: 100, armor: 0, alive: false, money: RULES.startMoney, kills: 0, deaths: 0, assists: 0, score: 0,
      primary: null, wkey: 'pistol', dmgLvl: 0, ammo: {}, cool: 0, reloadT: 0, equipT: 0, spreadAdd: 0, fireHeld: false,
      useT: 0, queue: [], lastIn: null, ack: 0, hist: [], dmgBy: new Map(), connected: true, lastSeen: 0,
    };
    p.ammo.pistol = { mag: WEAPONS.pistol.mag, res: WEAPONS.pistol.reserve };
    this.players.set(p.id, p);
    if (bot) p.ai = this.newAI();
    return p;
  }
  removePlayer(id) { this.players.delete(id); }
  fillBots() { // mantiene 4 por equipo
    for (const sq of (this.zm ? [0] : [0, 1])) {
      let mem = [...this.players.values()].filter(p => p.squad === sq);
      while (mem.length > 4 && mem.some(p => p.bot)) { const b = mem.filter(p => p.bot).pop(); this.removePlayer(b.id); mem = mem.filter(p => p !== b); }
      for (let i = mem.length; i < 4; i++) { const b = this.addPlayer('Bot ' + (sq ? 'R' : 'A') + (this.nextId), true, sq); this.spawnIfBetween(b); }
    }
  }
  humanCount() { let n = 0; for (const p of this.players.values()) if (!p.bot && p.connected) n++; return n; }
  side(p) { return (p.squad ^ this.swapped) ; } // 0 = atacante, 1 = defensor
  spawnIfBetween(p) { if (this.phase === 'buy') this.spawn(p); }

  // ---------- Partida ----------
  resetMatch() {
    this.swapped = 0; this.score = [0, 0]; this.round = 0; this.lossStreak = [0, 0]; this.history.length = 0; this.ended = false; this.winner = -1;
    this.zkills = 0; this.zqueue = []; this.zTotal = 0; this.zSpawnT = 0; this.bestWave = 0;
    for (const p of [...this.players.values()]) if (p.zombie) this.players.delete(p.id);
    for (const p of this.players.values()) { p.dmgLvl = 0; p.money = this.zm ? 500 : RULES.startMoney; p.kills = p.deaths = p.assists = p.score = 0; p.primary = null; p.armor = 0; p.alive = false; }
    this.startRound(true);
  }
  startRound(fresh = false) {
    if (this.zm) return this.startWave();
    this.round++;
    if (this.round === RULES.halfRounds + 1) { this.swapped ^= 1; for (const p of this.players.values()) { p.primary = null; p.armor = 0; p.money = RULES.startMoney; } this.lossStreak = [0, 0]; }
    this.phase = 'buy'; this.phaseT = RULES.buyTime;
    this.bomb = { st: 'none', x: 0, z: 0, t: 0, site: null };
    this.roundWinner = -1; this.roundReason = '';
    for (const p of this.players.values()) this.spawn(p);
    // el portador de la bomba: un atacante al azar
    const atk = [...this.players.values()].filter(p => this.side(p) === 0);
    this.bomber = atk.length ? atk[Math.floor(Math.random() * atk.length)].id : 0;
    this.planAI();
    this.events.push({ e: 'round', n: this.round });
  }
  spawn(p) {
    const side = this.side(p), idx = [...this.players.values()].filter(q => q.squad === p.squad).indexOf(p) % 4;
    const sp = MAP.spawns[side][idx];
    // los que sobrevivieron conservan equipo; los muertos vuelven con pistola
    const keep = p.alive && !p.respawnFlag;
    if (this.free) {
      p.primary = null; if (!keep) p.armor = 0; p.ammo = {};
      for (const k of FREE_KEYS) p.ammo[k] = { mag: WEAPONS[k].mag, res: WEAPONS[k].reserve };
      if (p.bot || !keep || !FREE_KEYS.includes(p.wkey)) p.wkey = p.bot ? FREE_KEYS[Math.floor(Math.random() * 5)] : 'rifle';
    } else {
      if (!keep) { p.primary = null; p.armor = 0; p.ammo = { pistol: { mag: WEAPONS.pistol.mag, res: WEAPONS.pistol.reserve } }; }
      for (const k of Object.keys(p.ammo)) { p.ammo[k].mag = WEAPONS[k].mag; p.ammo[k].res = WEAPONS[k].reserve; }
      p.wkey = p.primary || 'pistol';
    }
    p.x = sp[0]; p.z = sp[1]; p.y = 0; p.vx = p.vy = p.vz = 0; p.yaw = side === 0 ? -Math.PI / 2 : Math.PI / 2; p.pitch = 0;
    p.hp = 100; p.alive = true; p.cool = .5; p.reloadT = 0; p.useT = 0; p.spreadAdd = 0; p.dmgBy.clear(); p.hist.length = 0; p.crouch = false; p.respawnFlag = false;
    if (p.bot) { p.ai.path = []; p.ai.target = null; }
  }
  weaponKey(p) { return p.wkey; }
  owns(p, k) { return !!p.ammo[k] && (this.free ? FREE_KEYS.includes(k) : (k === 'pistol' || p.primary === k)); }

  buy(p, item) {
    if (this.phase !== 'buy' || !p.alive) return false;
    if (this.zm) {
      if (item === 'armor') { if (p.money < ZSHOP.armor || p.armor >= 100) return false; p.money -= ZSHOP.armor; p.armor = 100; return true; }
      if (item === 'health') { if (p.money < ZSHOP.health || p.hp >= 100) return false; p.money -= ZSHOP.health; p.hp = 100; return true; }
      if (item === 'damage') { const c = ZSHOP.damage(p.dmgLvl); if (p.dmgLvl >= 5 || p.money < c) return false; p.money -= c; p.dmgLvl++; return true; }
      return false;
    }
    if (item === 'armor') { if (p.money < ARMOR_COST || p.armor >= 100) return false; p.money -= ARMOR_COST; p.armor = 100; return true; }
    if (this.free) return false;
    const w = WEAPONS[item]; if (!w || w.slot !== 1 || p.money < w.cost) return false;
    p.money -= w.cost; p.primary = item; p.ammo[item] = { mag: w.mag, res: w.reserve }; p.wkey = item; return true;
  }

  // ---------- Entrada de jugadores ----------
  queueInput(p, raw) {
    if (!raw || typeof raw !== 'object') return;
    const i = {
      seq: raw.seq | 0, f: clamp(raw.f, -1, 1), s: clamp(raw.s, -1, 1), yaw: clamp(raw.yaw, -1e4, 1e4), pitch: clamp(raw.pitch, -1.55, 1.55),
      jump: !!raw.jump, crouch: !!raw.crouch, sprint: !!raw.sprint, fire: !!raw.fire, ads: !!raw.ads, use: !!raw.use, reload: !!raw.reload,
      sw: Number.isInteger(raw.sw) && raw.sw >= 1 && raw.sw <= WEAPON_LIST.length ? raw.sw : 0, vt: clamp(raw.vt, 0, 1e9),
    };
    if (i.seq <= (p.qseq || 0)) return;
    p.qseq = i.seq; if (p.queue.length < 8) p.queue.push(i);
  }

  tickAll() {
    this.time += DT; this.tick++;
    this.updatePhase();
    for (const p of this.players.values()) {
      if (!p.connected && !p.bot) { p.ai = p.ai || this.newAI(); }
      let inp;
      if (p.zombie) inp = this.zombieThink(p);
      else if (p.bot || !p.connected) inp = this.botThink(p);
      else {
        inp = p.queue.shift();
        if (!inp) { inp = p.lastIn ? { ...p.lastIn, jump: false, fire: false, reload: false, sw: 0 } : null; if (inp) inp.seq = p.ack; }
        else if (p.queue.length > 3) { const extra = p.queue.shift(); if (extra) { this.processInput(p, inp); inp = extra; } }
      }
      if (inp) { this.processInput(p, inp); p.lastIn = inp; p.ack = inp.seq; }
      p.hist.push({ t: this.time, x: p.x, y: p.y, z: p.z, c: p.crouch }); if (p.hist.length > 20) p.hist.shift();
    }
    if (this.zm) for (const p of [...this.players.values()]) if (p.zombie && p.removeAt && this.time > p.removeAt) this.players.delete(p.id);
    this.updateBomb();
    this.checkRoundEnd();
  }

  // ---------- Modo zombis: oleadas ----------
  buildWave(n) {
    const q = [], total = 6 + Math.round(n * 3.5);
    for (let i = 0; i < total; i++) { const r = Math.random(); q.push(n >= 5 && r < .12 ? 3 : n >= 3 && r < .4 ? 2 : 1); }
    if (n % 5 === 0) for (let i = 0; i < n / 5; i++) q.push(4);
    return q;
  }
  startWave() {
    this.round++; this.phase = 'buy'; this.phaseT = this.round === 1 ? 20 : 15; this.ended = false; this.winner = -1;
    this.bomb = { st: 'none', x: 0, z: 0, t: 0, site: null }; this.bomber = 0; this.roundWinner = -1; this.roundReason = '';
    for (const p of [...this.players.values()]) if (p.zombie) this.players.delete(p.id);
    for (const p of this.players.values()) { const hp0 = p.hp; this.spawn(p); if (p.alive && p.armor > 0) { /* conserva armadura */ } }
    this.zqueue = this.buildWave(this.round); this.zTotal = this.zqueue.length; this.zSpawnT = 0;
    this.bestWave = Math.max(this.bestWave, this.round);
    this.events.push({ e: 'round', n: this.round });
  }
  zombieLeft() { let n = this.zqueue ? this.zqueue.length : 0; for (const p of this.players.values()) if (p.zombie && p.alive) n++; return n; }
  spawnZombies() {
    if (!this.zqueue.length) return;
    this.zSpawnT -= DT; if (this.zSpawnT > 0) return;
    let alive = 0; for (const p of this.players.values()) if (p.zombie && p.alive) alive++;
    const diffK = this.difficulty === 'easy' ? .8 : this.difficulty === 'hard' ? 1.25 : 1, cap = Math.min(24, 10 + this.round * 2);
    if (alive >= cap) return;
    const humans = [...this.players.values()].filter(p => !p.zombie && p.alive);
    // punto de aparición lejos de los jugadores y fuera de su línea de visión
    let best = null, bs = -1;
    for (const [x, z] of ZSPAWNS.sort(() => Math.random() - .5).slice(0, 8)) {
      let dmin = 1e9, seen = false;
      for (const h of humans) { dmin = Math.min(dmin, Math.hypot(h.x - x, h.z - z)); if (!seen && Math.hypot(h.x - x, h.z - z) < 40 && lineClear(h.x, eyeY(h), h.z, x, 1.2, z)) seen = true; }
      const sc = dmin - (seen ? 40 : 0); if (sc > bs) { bs = sc; best = [x, z]; }
    }
    const t = this.zqueue.shift(), T = ZTYPES[t], k = 1 + .1 * (this.round - 1);
    const z = this.addPlayer('Zombi', true, 1); z.zombie = true; z.zt = t; z.hp = Math.round(T.hp * k * diffK); z.zspeed = T.speed * Math.min(1.5, 1 + .035 * (this.round - 1)) * (this.difficulty === 'hard' ? 1.1 : 1);
    z.zdmg = T.dmg * (this.difficulty === 'easy' ? .8 : this.difficulty === 'hard' ? 1.2 : 1); z.atkCool = 0; z.alive = true; z.money = 0; z.x = best[0]; z.z = best[1]; z.y = 0; z.yaw = Math.random() * 6.28; z.ai = this.newAI(); z.ai.repath = Math.random();
    this.zSpawnT = Math.max(.35, 1.4 - this.round * .06);
  }
  zombieThink(p) {
    const ai = p.ai, inp = { seq: p.ack + 1, f: 0, s: 0, yaw: p.yaw, pitch: 0, jump: false, crouch: false, sprint: false, fire: false, ads: false, use: false, reload: false, sw: 0, vt: this.time };
    if (!p.alive) return inp;
    p.atkCool -= DT; ai.repath -= DT;
    let tgt = null, bd = 1e9;
    for (const q of this.players.values()) if (!q.zombie && q.alive) { const d = Math.hypot(q.x - p.x, q.z - p.z); if (d < bd) { bd = d; tgt = q; } }
    if (!tgt) return inp;
    let mx = 0, mz = 0;
    const direct = bd < 9 && lineClear(p.x, p.y + 1.2, p.z, tgt.x, tgt.y + 1.2, tgt.z);
    if (direct) { const l = bd || 1; mx = (tgt.x - p.x) / l; mz = (tgt.z - p.z) / l; ai.path = []; }
    else {
      if (ai.repath <= 0 || !ai.path.length) { ai.path = findPath(p.x, p.z, tgt.x, tgt.z); ai.pi = 1; ai.repath = 1 + Math.random() * .8; }
      while (ai.path.length > ai.pi && Math.hypot(ai.path[ai.pi].x - p.x, ai.path[ai.pi].z - p.z) < .9) ai.pi++;
      const n = ai.path[Math.min(ai.pi, ai.path.length - 1)];
      if (n) { const dx = n.x - p.x, dz = n.z - p.z, l = Math.hypot(dx, dz) || 1; mx = dx / l; mz = dz / l; }
    }
    // separación entre zombis (evita que se apilen)
    for (const o of this.players.values()) if (o.zombie && o !== p && o.alive) { const dx = p.x - o.x, dz = p.z - o.z, d = Math.hypot(dx, dz); if (d < 1.0 && d > .01) { mx += dx / d * .6; mz += dz / d * .6; } }
    const lenm = Math.hypot(mx, mz); if (lenm > 1) { mx /= lenm; mz /= lenm; }
    // mirar al objetivo (o a donde va)
    const wantYaw = bd < 12 ? Math.atan2(-(tgt.x - p.x), -(tgt.z - p.z)) : Math.atan2(-mx, -mz);
    let dy = wantYaw - p.yaw; dy = Math.atan2(Math.sin(dy), Math.cos(dy)); inp.yaw = p.yaw + clamp(dy, -9 * DT, 9 * DT);
    // ataque cuerpo a cuerpo
    if (bd < 1.5 && Math.abs(tgt.y - p.y) < 1.6) {
      mx = mz = 0;
      if (p.atkCool <= 0) { p.atkCool = ZTYPES[p.zt].atk; this.events.push({ e: 'zatk', id: p.id }); this.damage(tgt, p.zdmg, p, 'pistol', false, [tgt.x, 1.2, tgt.z], true); }
    }
    const sy = Math.sin(inp.yaw), cy = Math.cos(inp.yaw);
    inp.f = clamp(-sy * mx - cy * mz, -1, 1); inp.s = clamp(cy * mx - sy * mz, -1, 1);
    ai.stuckT += DT; if (ai.stuckT > .8) { if (Math.hypot(p.x - ai.lastPos[0], p.z - ai.lastPos[1]) < .2 && lenm > .1 && bd > 1.8) { inp.jump = true; ai.repath = 0; } ai.lastPos = [p.x, p.z]; ai.stuckT = 0; }
    return inp;
  }
  endWave(win) {
    if (this.phase !== 'live') return;
    this.phase = 'post'; this.phaseT = win ? 4 : RULES.postTime;
    if (win) {
      const bonus = 200 + 60 * this.round;
      for (const p of this.players.values()) if (!p.zombie) p.money += bonus;
      this.events.push({ e: 'rend', w: 0, side: 0, reason: 'Oleada superada (+$' + bonus + ')', sc: [this.round, this.zkills] });
    } else {
      this.ended = true; this.winner = -1; this.events.push({ e: 'rend', w: 1, side: 1, reason: 'El equipo ha caído', sc: [this.round, this.zkills] }); this.events.push({ e: 'mend', w: -1 });
    }
  }

  processInput(p, inp) {
    if (!p.alive) return;
    const frozen = (this.phase === 'buy' && !this.zm) || this.phase === 'ended';
    const w = WEAPONS[this.weaponKey(p)];
    p.yaw = inp.yaw; p.pitch = inp.pitch;
    stepPlayer(p, inp, DT, p.zombie ? p.zspeed / 6 : w.speed, frozen);
    p.cool -= DT; p.equipT -= DT; p.spreadAdd = Math.max(0, p.spreadAdd - DT * .05);
    if (inp.sw) { const k = WEAPON_LIST[inp.sw - 1]; if (k && k !== p.wkey && this.owns(p, k)) { p.wkey = k; p.cool = .35; p.reloadT = 0; p.fireHeld = true; } }
    const key = this.weaponKey(p), W = WEAPONS[key], a = p.ammo[key];
    if (p.reloadT > 0) { p.reloadT -= DT; if (p.reloadT <= 0) { const need = W.mag - a.mag, take = Math.min(need, a.res); a.mag += take; a.res -= take; } }
    if (inp.reload && p.reloadT <= 0 && a.mag < W.mag && a.res > 0) p.reloadT = W.reload;
    // uso (plantar / desactivar)
    this.updateUse(p, inp);
    if (!inp.fire) p.fireHeld = false;
    if (inp.fire && !frozen && !inp.use && p.cool <= 0 && p.reloadT <= 0 && (W.auto || !p.fireHeld)) {
      if (a.mag > 0) { this.shoot(p, inp, key, W, a); p.fireHeld = true; } else if (a.res > 0) p.reloadT = W.reload;
    }
    if (a.mag <= 0 && a.res > 0 && p.reloadT <= 0 && p.cool <= 0) p.reloadT = W.reload;
  }

  // posición de un jugador rebobinada en el tiempo t (compensación de latencia)
  posAt(q, t) {
    const h = q.hist; if (!h.length) return { x: q.x, y: q.y, z: q.z, c: q.crouch };
    if (t >= h[h.length - 1].t) return h[h.length - 1];
    if (t <= h[0].t) return h[0];
    for (let i = h.length - 1; i > 0; i--) if (h[i - 1].t <= t) {
      const a = h[i - 1], b = h[i], k = (t - a.t) / (b.t - a.t || 1);
      return { x: a.x + (b.x - a.x) * k, y: a.y + (b.y - a.y) * k, z: a.z + (b.z - a.z) * k, c: b.c };
    }
    return h[0];
  }
  shoot(p, inp, key, W, a) {
    a.mag--; p.cool = W.rate;
    const sp = Math.hypot(p.vx, p.vz);
    let spread = W.spread + sp / 8 * W.moveSpread + (p.onGround ? 0 : .06) + p.spreadAdd;
    if (inp.ads) spread *= W.scope ? .05 : .45;
    if (p.crouch) spread *= .75;
    p.spreadAdd = Math.min(.05, p.spreadAdd + W.recoil * .35);
    const ox = p.x, oy = eyeY(p), oz = p.z;
    const lag = clamp(this.time - (inp.vt || this.time), 0, .25), tRewind = this.time - lag;
    const pellets = [];
    for (let n = 0; n < W.pellets; n++) {
      const r = Math.sqrt(Math.random()) * spread, th = Math.random() * 6.283;
      const d = dir(p.yaw + Math.cos(th) * r, p.pitch + Math.sin(th) * r);
      const wall = rayMap(ox, oy, oz, d[0], d[1], d[2], W.range);
      let best = wall.t, victim = null, zone = null;
      for (const q of this.players.values()) {
        if (q === p || !q.alive || q.squad === p.squad) continue;
        const pos = this.posAt(q, tRewind);
        for (const hz of hitZones(pos.x, pos.y, pos.z, pos.c)) {
          const t = rayBox(ox, oy, oz, d[0], d[1], d[2], hz.b, best);
          if (t >= 0 && t < best) { best = t; victim = q; zone = hz.z; }
        }
      }
      const end = [ox + d[0] * best, oy + d[1] * best, oz + d[2] * best];
      pellets.push(end);
      if (victim) {
        let dmg = W.dmg * (zone === 'head' ? W.head : zone === 'legs' ? .75 : 1);
        dmg *= Math.max(.55, 1 - best / W.range * .45) * (1 + .15 * (p.dmgLvl || 0));
        this.damage(victim, dmg, p, key, zone === 'head', end);
      } else if (wall.box) this.events.push({ e: 'imp', p: end, k: wall.box.kind });
    }
    this.events.push({ e: 'shot', id: p.id, o: [ox, oy, oz], w: WEAPON_LIST.indexOf(key), t: pellets.length > 3 ? [pellets[0]] : pellets });
  }
  damage(q, dmg, by, key, head, pt, isBomb = false) {
    if (!q.alive) return;
    let hpDmg = dmg;
    if (q.armor > 0 && (!head || isBomb)) { const pen = isBomb ? .5 : WEAPONS[key].pen; hpDmg = dmg * pen; q.armor = Math.max(0, q.armor - dmg * (1 - pen) * .5); }
    else if (q.armor > 0 && head) { hpDmg = dmg * .9; }
    q.hp -= hpDmg;
    if (by && by !== q) q.dmgBy.set(by.id, (q.dmgBy.get(by.id) || 0) + hpDmg);
    this.events.push({ e: 'hit', by: by ? by.id : 0, id: q.id, d: Math.round(hpDmg), h: head ? 1 : 0, p: pt });
    if (q.hp <= 0) {
      q.alive = false; q.hp = 0; q.deaths++; q.useT = 0;
      if (q.zombie) { q.removeAt = this.time + 3.5; this.zkills++; if (by && !by.zombie) { by.kills++; by.score += 1; by.money = Math.min(99999, by.money + Math.round(ZTYPES[q.zt].reward * (head ? 1.3 : 1))); } }
      else if (by && !by.zombie && by !== q) {
        by.kills++; by.score += 2; by.money = Math.min(RULES.maxMoney, by.money + (isBomb ? 0 : WEAPONS[key].reward));
        for (const [id, d] of q.dmgBy) if (id !== by.id && d >= 40) { const as = this.players.get(id); if (as) { as.assists++; as.score++; } }
      }
      this.events.push({ e: 'kill', k: by ? by.id : 0, v: q.id, w: isBomb ? -1 : WEAPON_LIST.indexOf(key), h: head ? 1 : 0 });
    }
  }

  // ---------- Objetivo: bomba ----------
  updateUse(p, inp) {
    if (this.phase !== 'live' || !inp.use || !p.alive) { p.useT = 0; return; }
    const moving = Math.hypot(p.vx, p.vz) > 1.2;
    if (this.side(p) === 0 && this.bomb.st === 'none' && p.id === this.bomber) {
      const site = Object.entries(MAP.sites).find(([, s]) => Math.hypot(p.x - s.x, p.z - s.z) <= s.r);
      if (site && p.onGround && !moving) {
        p.useT += DT; this.useInfo = { id: p.id, t: p.useT, need: RULES.plantTime };
        if (p.useT >= RULES.plantTime) { this.bomb = { st: 'planted', x: p.x, z: p.z, t: RULES.bombTime, site: site[0] }; p.useT = 0; p.money = Math.min(RULES.maxMoney, p.money + RULES.plantBonus); p.score += 3; this.events.push({ e: 'plant', id: p.id, site: site[0] }); }
        return;
      }
    } else if (this.side(p) === 1 && this.bomb.st === 'planted' && Math.hypot(p.x - this.bomb.x, p.z - this.bomb.z) <= 2.2 && !moving) {
      p.useT += DT;
      if (p.useT >= RULES.defuseTime) { this.bomb.st = 'defused'; p.useT = 0; p.score += 3; this.events.push({ e: 'defuse', id: p.id }); }
      return;
    }
    p.useT = 0;
  }
  updateBomb() {
    const b = this.bomb;
    if (b.st !== 'planted') return;
    b.t -= DT;
    if (b.t <= 0) {
      b.st = 'exploded'; this.events.push({ e: 'boom', x: b.x, z: b.z });
      for (const q of this.players.values()) if (q.alive) { const d = Math.hypot(q.x - b.x, q.z - b.z); if (d < 16) this.damage(q, 400 * (1 - d / 16) + 20, null, 'pistol', false, [q.x, 1, q.z], true); }
    }
  }

  // ---------- Fases / rondas ----------
  updatePhase() {
    if (this.phase === 'buy') { this.phaseT -= DT; if (this.phaseT <= 0) { this.phase = 'live'; this.phaseT = this.zm ? 0 : RULES.roundTime; this.events.push({ e: 'live' }); } }
    else if (this.phase === 'live' && this.zm) { this.phaseT += DT; this.spawnZombies(); }
    else if (this.phase === 'live') {
      if (this.bomb.st !== 'planted') this.phaseT -= DT;
      if (this.phaseT <= 0 && this.bomb.st === 'none') this.endRound(1, 'Tiempo agotado');
    } else if (this.phase === 'post') {
      this.phaseT -= DT;
      if (this.phaseT <= 0) { if (this.ended) { this.phase = 'ended'; this.phaseT = RULES.endedTime; } else this.startRound(); }
    } else if (this.phase === 'ended') { this.phaseT -= DT; if (this.phaseT <= 0) this.resetMatch(); }
  }
  checkRoundEnd() {
    if (this.phase !== 'live') return;
    if (this.zm) {
      let humans = 0, zs = 0; for (const p of this.players.values()) { if (p.zombie) { if (p.alive) zs++; } else if (p.alive) humans++; }
      if (!humans) return this.endWave(false);
      if (!this.zqueue.length && !zs) this.endWave(true);
      return;
    }
    if (this.bomb.st === 'none') { const cur = this.players.get(this.bomber); if (!cur || !cur.alive) { const c = [...this.players.values()].filter(q => q.alive && this.side(q) === 0); if (c.length) this.bomber = c[Math.floor(Math.random() * c.length)].id; } }
    const alive = [0, 0]; for (const p of this.players.values()) if (p.alive) alive[this.side(p)]++;
    const b = this.bomb.st;
    if (b === 'defused') return this.endRound(1, 'Bomba desactivada');
    if (b === 'exploded') return this.endRound(0, 'Bomba detonada');
    if (alive[0] === 0 && b === 'none') return this.endRound(1, 'Atacantes eliminados');
    if (alive[1] === 0) return this.endRound(0, 'Defensores eliminados');
  }
  endRound(winnerSide, reason) {
    if (this.phase !== 'live') return;
    this.phase = 'post'; this.phaseT = RULES.postTime; this.roundWinner = winnerSide; this.roundReason = reason;
    const winSquad = winnerSide ^ this.swapped; // side→squad (swapped invierte)
    this.score[winSquad]++; this.lossStreak[winSquad] = 0; this.lossStreak[1 - winSquad]++;
    this.history.push({ r: this.round, winSquad, side: winnerSide, reason });
    for (const p of this.players.values()) {
      const win = p.squad === winSquad;
      p.money = Math.min(RULES.maxMoney, p.money + (win ? RULES.winBonus : RULES.lossBase + RULES.lossStep * Math.min(4, this.lossStreak[p.squad] - 1)));
      p.respawnFlag = !p.alive; // los muertos reaparecen con equipo básico
      if (!p.alive) p.alive = false;
    }
    this.events.push({ e: 'rend', w: winSquad, side: winnerSide, reason, sc: [...this.score] });
    const total = this.round;
    if (this.score[winSquad] >= RULES.winRounds || (total >= RULES.halfRounds * 2 && this.score[0] !== this.score[1]) || total >= RULES.halfRounds * 2 + 1) {
      this.ended = true; this.winner = this.score[0] === this.score[1] ? -1 : this.score[0] > this.score[1] ? 0 : 1;
      this.events.push({ e: 'mend', w: this.winner });
    }
  }

  // ---------- IA de bots ----------
  newAI() { return { path: [], pi: 0, repath: 0, goal: null, target: null, reactT: 0, strafe: 1, strafeT: 0, stuckT: 0, lastPos: [0, 0], hold: null, plantNeed: 0 }; }
  planAI() {
    this.atkSite = Math.random() < .5 ? 'A' : 'B';
    const defSpots = { A: [[20, -32], [34, -26], [26, -19]], B: [[20, 32], [34, 26], [26, 19]], mid: [[18, -3], [18, 3], [8, 0]] };
    this.defSpots = defSpots;
    let d = 0;
    for (const p of this.players.values()) if (this.side(p) === 1) {
      const slot = [defSpots.A[0], defSpots.B[0], defSpots.A[1], defSpots.B[1], defSpots.mid[0], defSpots.mid[1]][d++ % 6];
      p.ai = p.ai || this.newAI(); p.ai.hold = slot; p.ai.goal = null;
    }
  }
  botBuy(p) {
    if (p.money >= 2700 && Math.random() < .8) this.buy(p, 'rifle'); else if (p.money >= 1500 && !p.primary && Math.random() < .6) { const opts = ['smg', 'vector', 'pdw'].filter(k => WEAPONS[k].cost <= p.money); this.buy(p, opts[Math.floor(Math.random() * opts.length)]); }
    else if (p.money >= 4700 + 650 && Math.random() < .08) this.buy(p, 'sniper');
    if (p.money >= ARMOR_COST && Math.random() < .7) this.buy(p, 'armor');
  }
  botThink(p) {
    const ai = p.ai = p.ai || this.newAI(), D = DIFF[this.difficulty] || DIFF.normal;
    const inp = { seq: p.ack + 1, f: 0, s: 0, yaw: p.yaw, pitch: p.pitch, jump: false, crouch: false, sprint: false, fire: false, ads: false, use: false, reload: false, sw: 0, vt: this.time };
    if (!p.alive) return inp;
    if (this.phase === 'buy') { if (!ai.bought) { this.botBuy(p); ai.bought = true; } return inp; }
    ai.bought = false;
    if (this.phase === 'ended') return inp;
    ai.reactT -= DT; ai.strafeT -= DT; ai.repath -= DT;
    if (!ai.hold && this.defSpots) { const L = [this.defSpots.A[0], this.defSpots.B[0], this.defSpots.mid[0]]; ai.hold = L[Math.floor(Math.random() * 3)]; }
    const key = this.weaponKey(p), W = WEAPONS[key], ey = eyeY(p), side = this.side(p);
    // detectar enemigos (campo de visión + línea de visión)
    let best = null, bd = 1e9;
    for (const q of this.players.values()) {
      if (!q.alive || q.squad === p.squad) continue;
      const dx = q.x - p.x, dz = q.z - p.z, dist = Math.hypot(dx, dz); if (dist > 70 || dist > bd) continue;
      let da = Math.atan2(-dx, -dz) - p.yaw; da = Math.atan2(Math.sin(da), Math.cos(da));
      if (Math.abs(da) > 1.3 && dist > 6) continue;
      if (lineClear(p.x, ey, p.z, q.x, q.y + 1.2, q.z)) { best = q; bd = dist; }
    }
    if (best) { if (ai.target !== best.id) { ai.target = best.id; ai.reactT = D.react * rnd(.7, 1.3); ai.seenT = 2.5; } else ai.seenT = 2.5; }
    else if (ai.target) { ai.seenT = (ai.seenT || 0) - DT; if (ai.seenT <= 0) ai.target = null; }
    const tgt = ai.target ? this.players.get(ai.target) : null;
    let mx = 0, mz = 0, lookYaw = null, lookPitch = null;
    if (tgt && tgt.alive && best) {
      // combate: apuntar, moverse lateralmente, disparar
      const hy = tgt.y + (tgt.crouch ? .95 : 1.35) + (D.aimHead > Math.random() * 2 ? .2 : 0);
      const dx = tgt.x - p.x, dz = tgt.z - p.z, dy = hy - ey, dist = Math.hypot(dx, dz);
      lookYaw = Math.atan2(-dx, -dz); lookPitch = Math.atan2(dy, dist);
      if (ai.strafeT <= 0) { ai.strafe = Math.random() < .5 ? -1 : 1; ai.strafeT = rnd(.5, 1.4); }
      const range = key === 'shotgun' ? 8 : key === 'smg' ? 14 : 24;
      const fwd = dist > range + 5 ? 1 : dist < range - 8 ? -1 : 0;
      mx = (-dz / (dist || 1)) * ai.strafe * .8 + (dx / (dist || 1)) * fwd;
      mz = (dx / (dist || 1)) * ai.strafe * .8 + (dz / (dist || 1)) * fwd;
      const turn = D.turn * DT;
      let dyaw = lookYaw - p.yaw; dyaw = Math.atan2(Math.sin(dyaw), Math.cos(dyaw));
      const aimed = Math.abs(dyaw) < .06 + D.err;
      inp.yaw = p.yaw + clamp(dyaw, -turn, turn) + rnd(-D.err, D.err) * .15;
      inp.pitch = p.pitch + clamp(lookPitch - p.pitch, -turn, turn);
      inp.fire = ai.reactT <= 0 && aimed && Math.random() < D.acc;
      inp.ads = key === 'sniper' && dist > 15; inp.crouch = dist > 18 && key !== 'smg' && Math.random() < .02 ? true : p.crouch && Math.random() < .97;
    } else {
      // objetivo táctico
      let goal = null;
      if (this.zm) {
        const hs = [...this.players.values()].filter(q => !q.zombie && !q.bot && q.alive), L = hs.sort((a, b) => Math.hypot(a.x - p.x, a.z - p.z) - Math.hypot(b.x - p.x, b.z - p.z))[0], a = p.id * 2.3;
        goal = L ? { x: L.x + Math.cos(a) * 4, z: L.z + Math.sin(a) * 4 } : { x: -20 + Math.cos(a) * 5, z: Math.sin(a) * 5 };
        if (Math.hypot(goal.x - p.x, goal.z - p.z) < 3) goal = null;
      } else if (side === 0) {
        const bomber = p.id === this.bomber, site = MAP.sites[this.bomb.st === 'planted' ? this.bomb.site : this.atkSite];
        if (this.bomb.st === 'planted') {
          const a = Math.atan2(p.id * 7.3, 3); goal = { x: site.x + Math.cos(a) * 7, z: site.z + Math.sin(a) * 7 };
        } else if (bomber) {
          goal = { x: site.x, z: site.z };
          if (Math.hypot(p.x - site.x, p.z - site.z) < site.r - 1.5) { inp.use = true; goal = null; }
        } else { const a = Math.atan2(p.id * 3.1, 2); goal = { x: site.x - 4 + Math.cos(a) * 5, z: site.z + Math.sin(a) * 5 }; }
      } else {
        if (this.bomb.st === 'planted') {
          goal = { x: this.bomb.x, z: this.bomb.z };
          if (Math.hypot(p.x - this.bomb.x, p.z - this.bomb.z) < 1.6) { inp.use = true; goal = null; }
        } else goal = ai.hold ? { x: ai.hold[0], z: ai.hold[1] } : null;
      }
      if (this.bomb.st === 'defused' || this.bomb.st === 'exploded') goal = null;
      if (goal && Math.hypot(goal.x - p.x, goal.z - p.z) > 1.5) {
        if (ai.repath <= 0 || !ai.goal || Math.hypot(ai.goal.x - goal.x, ai.goal.z - goal.z) > 4) { ai.path = findPath(p.x, p.z, goal.x, goal.z); ai.pi = 1; ai.goal = goal; ai.repath = 1.5; }
        while (ai.path.length > ai.pi && Math.hypot(ai.path[ai.pi].x - p.x, ai.path[ai.pi].z - p.z) < 1.0) ai.pi++;
        const n = ai.path[Math.min(ai.pi, ai.path.length - 1)];
        if (n) { const dx = n.x - p.x, dz = n.z - p.z, l = Math.hypot(dx, dz) || 1; mx = dx / l; mz = dz / l; lookYaw = Math.atan2(-mx, -mz); lookPitch = 0; }
      } else if (side === 0 && this.bomb.st === 'planted') { /* vigila */ }
      const turn = 6 * DT; if (lookYaw !== null) { let dy = lookYaw - p.yaw; dy = Math.atan2(Math.sin(dy), Math.cos(dy)); inp.yaw = p.yaw + clamp(dy, -turn, turn); inp.pitch = p.pitch + clamp(-p.pitch, -turn, turn); }
      inp.sprint = !!goal && this.phase === 'live' && (side === 0 || this.bomb.st === 'planted');
    }
    // convertir dirección mundial -> local
    const sy = Math.sin(inp.yaw), cy = Math.cos(inp.yaw);
    inp.f = clamp(-sy * mx - cy * mz, -1, 1); inp.s = clamp(cy * mx - sy * mz, -1, 1);
    // atasco
    ai.stuckT += DT; if (ai.stuckT > .6) { if (Math.hypot(p.x - ai.lastPos[0], p.z - ai.lastPos[1]) < .25 && (Math.abs(mx) + Math.abs(mz) > .1) && !inp.use) { inp.jump = true; ai.strafe *= -1; ai.repath = 0; } ai.lastPos = [p.x, p.z]; ai.stuckT = 0; }
    if (p.ammo[key] && p.ammo[key].mag < W.mag * .3 && !best) inp.reload = true;
    return inp;
  }

  // ---------- Instantáneas ----------
  snapshot(forId) {
    const me = this.players.get(forId), pl = [];
    if (me) { me.seen = me.seen || new Map(); }
    for (const p of this.players.values()) {
      if (me && p.squad !== me.squad && p.alive) {
        let vis = false;
        for (const a of this.players.values()) if (a.squad === me.squad && a.alive && lineClear(a.x, eyeY(a), a.z, p.x, p.y + 1.2, p.z)) { vis = true; break; }
        if (vis) me.seen.set(p.id, this.time); else if (this.time - (me.seen.get(p.id) || -9) > .35) continue;
      }
      pl.push([p.id, +p.x.toFixed(2), +p.y.toFixed(2), +p.z.toFixed(2), +p.yaw.toFixed(3), +p.pitch.toFixed(3), Math.round(p.hp), p.alive ? 1 : 0, p.crouch ? 1 : 0, WEAPON_LIST.indexOf(this.weaponKey(p)), p.squad, p.reloadT > 0 ? 1 : 0, Math.round(p.armor), +p.vx.toFixed(2), +p.vz.toFixed(2), p.onGround ? 1 : 0, p.zombie ? p.zt : 0]);
    }
    const s = {
      t: 'snap', st: this.time, tick: this.tick, ph: this.phase, pt: +this.phaseT.toFixed(2), rd: this.round, sc: this.score, sw: this.swapped,
      bomb: { st: this.bomb.st, x: this.bomb.x, z: this.bomb.z, t: +this.bomb.t.toFixed(1), site: this.bomb.site }, bomber: this.bomber, zm: this.zm ? { left: this.zombieLeft(), total: this.zTotal, kills: this.zkills } : null, rw: this.roundWinner, rr: this.roundReason, ended: this.ended, winner: this.winner, pl,
    };
    if (me) {
      const key = this.weaponKey(me), a = me.ammo[key] || { mag: 0, res: 0 };
      s.ack = me.ack; s.you = { id: me.id, vx: me.vx, vy: me.vy, vz: me.vz, mag: a.mag, res: a.res, money: me.money, armor: Math.round(me.armor), dl: me.dmgLvl, wk: WEAPON_LIST.indexOf(me.wkey), primary: me.primary, inv: Object.keys(me.ammo).filter(k => this.owns(me, k)).map(k => [WEAPON_LIST.indexOf(k), me.ammo[k].mag, me.ammo[k].res]), reload: me.reloadT, use: me.useT, spread: me.spreadAdd };
    }
    return s;
  }
  roster() {
    return { t: 'roster', pl: [...this.players.values()].filter(p => !p.zombie).map(p => ({ id: p.id, name: p.name, squad: p.squad, bot: p.bot, k: p.kills, d: p.deaths, a: p.assists, sc: p.score, money: p.money, alive: p.alive })), hist: this.history };
  }
  flushEvents() { const e = this.events; this.events = []; return e; }
}
