// Servidor dedicado autoritativo. Uso: node server.js [puerto]
// - Sirve el cliente web (../www) por HTTP y el juego por WebSocket (/ws).
// - Matchmaking rápido, salas privadas por código, reconexión con token, bots de relleno.
import http from 'http';
import fs from 'fs';
import path from 'path';
import { fileURLToPath } from 'url';
import { WebSocketServer } from 'ws';
import { Match } from '../www/shared/match.js';
import { TICK } from '../www/shared/sim.js';

const PORT = +process.argv[2] || +process.env.PORT || 8080;
const WWW = path.join(path.dirname(fileURLToPath(import.meta.url)), '../www');
const MIME = { '.html': 'text/html', '.js': 'text/javascript', '.json': 'application/json', '.png': 'image/png', '.css': 'text/css' };

const server = http.createServer((req, res) => {
  let u = decodeURIComponent((req.url || '/').split('?')[0]); if (u === '/') u = '/index.html';
  if (u === '/health') { res.end(JSON.stringify({ ok: true, rooms: rooms.size })); return; }
  const f = path.join(WWW, path.normalize(u).replace(/^(\.\.[/\\])+/, ''));
  if (!f.startsWith(WWW)) { res.statusCode = 403; return res.end(); }
  fs.readFile(f, (e, d) => { if (e) { res.statusCode = 404; return res.end('404'); } res.setHeader('Content-Type', MIME[path.extname(f)] || 'application/octet-stream'); res.end(d); });
});
const wss = new WebSocketServer({ server, path: '/ws', maxPayload: 4096 });

// ---------- Salas ----------
const rooms = new Map(); // code -> {code, match, clients:Map(id->ws), priv}
function makeRoom(code, priv, difficulty = 'normal', loadout = 'free', mode = 'zombies') {
  const match = new Match({ difficulty, loadout, mode }); match.fillBots(); match.round = 0; match.startRound(true);
  const r = { code, priv, match, clients: new Map(), lastActive: Date.now() }; rooms.set(code, r); return r;
}
function quickRoom(mode) {
  for (const r of rooms.values()) if (!r.priv && (r.match.zm ? 'zombies' : 'bomb') === mode && humansIn(r) < r.match.maxHumans) return r;
  return makeRoom('Q' + Math.random().toString(36).slice(2, 6).toUpperCase(), false, 'normal', 'free', mode);
}
const humansIn = r => [...r.match.players.values()].filter(p => !p.bot).length;
const send = (ws, o) => { if (ws.readyState === 1) ws.send(JSON.stringify(o)); };

wss.on('connection', ws => {
  ws.ctx = null; ws.msgs = 0; ws.rateT = Date.now();
  ws.on('message', raw => {
    // límite de mensajes por segundo (anti-flood)
    const now = Date.now(); if (now - ws.rateT > 1000) { ws.rateT = now; ws.msgs = 0; } if (++ws.msgs > 90) return;
    let m; try { m = JSON.parse(raw); } catch { return; }
    if (m.t === 'join' && !ws.ctx) {
      const name = String(m.name || 'Jugador').replace(/[^\w \-áéíóúñÁÉÍÓÚÑ]/g, '').slice(0, 14) || 'Jugador';
      let r;
      if (m.token) { // reconexión
        for (const rr of rooms.values()) for (const p of rr.match.players.values()) if (p.token === m.token && !p.bot) { r = rr; ws.ctx = { r, p }; p.connected = true; p.ai = null; rr.clients.set(p.id, ws); }
      }
      if (!ws.ctx) {
        if (m.room && /^[A-Za-z0-9]{3,8}$/.test(m.room)) { const c = m.room.toUpperCase(); r = rooms.get(c) || makeRoom(c, true, ['easy', 'normal', 'hard'].includes(m.difficulty) ? m.difficulty : 'normal', m.loadout === 'buy' ? 'buy' : 'free', m.mode === 'bomb' ? 'bomb' : 'zombies'); }
        else r = quickRoom(m.mode === 'bomb' ? 'bomb' : 'zombies');
        if (humansIn(r) >= r.match.maxHumans) return send(ws, { t: 'error', msg: 'Sala llena' });
        const mt = r.match, c = [0, 0]; for (const p of mt.players.values()) if (!p.bot) c[p.squad]++;
        const squad = mt.zm ? 0 : (c[0] <= c[1] ? 0 : 1);
        const bot = [...mt.players.values()].find(p => p.bot && p.squad === squad); if (bot) mt.removePlayer(bot.id);
        const p = mt.addPlayer(name, false, squad); mt.fillBots(); mt.spawnIfBetween(p);
        r.clients.set(p.id, ws); ws.ctx = { r, p };
      }
      const { r: rr, p } = ws.ctx;
      send(ws, { t: 'welcome', id: p.id, token: p.token, room: rr.code, free: rr.match.free, zm: rr.match.zm, tick: TICK, st: rr.match.time });
      send(ws, rr.match.roster());
      return;
    }
    if (!ws.ctx) return;
    const { r, p } = ws.ctx;
    if (m.t === 'in') r.match.queueInput(p, m);
    else if (m.t === 'buy') { if (typeof m.item === 'string') r.match.buy(p, m.item); }
    else if (m.t === 'chat') { const msg = String(m.msg || '').slice(0, 80); for (const [, c] of r.clients) send(c, { t: 'chat', from: p.name, squad: p.squad, msg }); }
    else if (m.t === 'ping') send(ws, { t: 'pong', c: m.c, st: r.match.time });
    r.lastActive = Date.now();
  });
  ws.on('close', () => {
    if (!ws.ctx) return; const { r, p } = ws.ctx;
    r.clients.delete(p.id); p.connected = false; // un bot toma el control; puede reconectar con su token
    setTimeout(() => { if (!p.connected && r.match.players.get(p.id) === p) { r.match.removePlayer(p.id); r.match.fillBots(); } }, 60000);
  });
});

// ---------- Bucle principal ----------
let last = Date.now(), acc = 0;
setInterval(() => {
  const now = Date.now(); acc += Math.min(250, now - last); last = now;
  const step = 1000 / TICK;
  while (acc >= step) {
    acc -= step;
    for (const [code, r] of rooms) {
      if (!r.clients.size && now - r.lastActive > 60000) { rooms.delete(code); continue; }
      if (!r.clients.size) continue;
      r.match.tickAll();
      const ev = r.match.flushEvents();
      for (const [id, ws] of r.clients) { const s = r.match.snapshot(id); s.ev = ev; send(ws, s); }
      if (r.match.tick % TICK === 0) { const ro = r.match.roster(); for (const [, ws] of r.clients) send(ws, ro); }
    }
  }
}, 8);

server.listen(PORT, () => console.log(`FPS 4v4 servidor en http://0.0.0.0:${PORT}  (ws://0.0.0.0:${PORT}/ws)`));
