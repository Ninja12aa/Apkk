/**
 * Monedero Naranja — backend de ejemplo (Node puro, sin dependencias).
 *
 * Implementa el contrato que usan la app Android y la página web:
 *   POST /api/auth/login                  {"usuario","password"}                 -> {"token"}
 *   POST /api/auth/registro               {"correo","password"}                  -> {"token"}
 *   POST /api/monedero/consulta-monederos {"id_user"}                 + Bearer   -> {"numero_monedero"}
 *   POST /api/monedero/consulta-saldo     {"id_user","numero_monedero"} + Bearer -> {"saldo","timbres","tarjeta"}
 *   POST /api/monedero/generar-qr         {"id_user","numero_monedero"} + Bearer -> {"qr","expira_en"}
 *
 * Datos en memoria, solo para desarrollo y pruebas: se reinician al apagar el servidor.
 * Reemplaza las funciones marcadas "TODO" por tu propia lógica (base de datos, reglas de negocio, etc.).
 *
 * Arrancar:  node server.js   (o PORT=4000 node server.js)
 */
"use strict";

const http = require("http");
const crypto = require("crypto");

const PORT = process.env.PORT || 3000;

// ---------- "Base de datos" en memoria ----------

/** usuario/correo -> { password } */
const usuarios = new Map();

/** token -> usuario (correo o nombre de usuario) */
const sesiones = new Map();

/** id_user -> numero_monedero */
const monederos = new Map([
  ["1690494", "9500001016904975"],
  ["1000001", "9500001016900001"],
]);

/** numero_monedero -> { saldo, timbres } */
const saldos = new Map([
  ["9500001016904975", { saldo: 125.5, timbres: 3 }],
  ["9500001016900001", { saldo: 0, timbres: 0 }],
]);

function token() {
  return crypto.randomBytes(24).toString("hex");
}

function numeroDeMonedero(idUser) {
  // TODO: sustituir por tu consulta real (base de datos, otro servicio, etc.)
  if (!monederos.has(idUser)) {
    // da de alta un monedero nuevo la primera vez que se consulta ese ID
    const numero = "9500" + String(1000000000 + Math.floor(Math.random() * 999999999)).slice(0, 12);
    monederos.set(idUser, numero);
    saldos.set(numero, { saldo: 0, timbres: 0 });
  }
  return monederos.get(idUser);
}

// ---------- Utilidades HTTP ----------

function send(res, status, body) {
  const json = JSON.stringify(body);
  res.writeHead(status, {
    "Content-Type": "application/json; charset=utf-8",
    "Access-Control-Allow-Origin": "*",
    "Access-Control-Allow-Headers": "Content-Type, Authorization",
    "Access-Control-Allow-Methods": "GET, POST, OPTIONS",
  });
  res.end(json);
}

function error(res, status, mensaje) {
  send(res, status, { hasError: true, mensaje });
}

function readBody(req) {
  return new Promise((resolve, reject) => {
    let data = "";
    req.on("data", (chunk) => {
      data += chunk;
      if (data.length > 1e6) req.destroy();
    });
    req.on("end", () => {
      if (!data) return resolve({});
      try {
        resolve(JSON.parse(data));
      } catch (e) {
        reject(e);
      }
    });
    req.on("error", reject);
  });
}

function requireToken(req) {
  const h = req.headers["authorization"] || "";
  const m = /^Bearer (.+)$/.exec(h);
  if (!m || !sesiones.has(m[1])) return null;
  return sesiones.get(m[1]);
}

// ---------- Servidor ----------

const server = http.createServer(async (req, res) => {
  if (req.method === "OPTIONS") return send(res, 204, {});

  const url = new URL(req.url, "http://localhost");
  const path = url.pathname;

  try {
    // ----- POST /api/auth/login -----
    if (req.method === "POST" && path === "/api/auth/login") {
      const b = await readBody(req);
      if (!b.usuario || !b.password) return error(res, 400, "Datos incompletos");
      // TODO: validar contra tu base de datos real
      const t = token();
      sesiones.set(t, b.usuario);
      if (!usuarios.has(b.usuario)) usuarios.set(b.usuario, { password: b.password });
      return send(res, 200, { token: t });
    }

    // ----- POST /api/auth/registro -----
    if (req.method === "POST" && path === "/api/auth/registro") {
      const b = await readBody(req);
      if (!b.correo || !b.password) return error(res, 400, "Datos incompletos");
      if (usuarios.has(b.correo)) return error(res, 409, "Correo ya registrado");
      usuarios.set(b.correo, { password: b.password });
      const t = token();
      sesiones.set(t, b.correo);
      return send(res, 200, { token: t });
    }

    // A partir de aquí, todos los endpoints requieren sesión
    const usuario = requireToken(req);

    // ----- 1) POST /api/monedero/consulta-monederos -----
    if (req.method === "POST" && path === "/api/monedero/consulta-monederos") {
      if (!usuario) return error(res, 401, "Sesión no válida");
      const b = await readBody(req);
      if (!b.id_user) return error(res, 400, "Falta id_user");
      const numero = numeroDeMonedero(String(b.id_user));
      return send(res, 200, { numero_monedero: numero });
    }

    // ----- 2) POST /api/monedero/consulta-saldo -----
    if (req.method === "POST" && path === "/api/monedero/consulta-saldo") {
      if (!usuario) return error(res, 401, "Sesión no válida");
      const b = await readBody(req);
      if (!b.id_user || !b.numero_monedero) return error(res, 400, "Faltan datos");
      const info = saldos.get(b.numero_monedero) || { saldo: 0, timbres: 0 };
      return send(res, 200, {
        saldo: info.saldo,
        timbres: info.timbres,
        tarjeta: b.numero_monedero + " - Digital",
      });
    }

    // ----- 3) POST /api/monedero/generar-qr -----
    if (req.method === "POST" && path === "/api/monedero/generar-qr") {
      if (!usuario) return error(res, 401, "Sesión no válida");
      const b = await readBody(req);
      if (!b.id_user || !b.numero_monedero) return error(res, 400, "Faltan datos");
      // TODO: sustituir por el folio/token real que tu sistema de cobro necesite
      const folio = b.numero_monedero + "-" + Date.now().toString(36).toUpperCase();
      return send(res, 200, { qr: folio, expira_en: 25 });
    }

    return error(res, 404, "No encontrado");
  } catch (e) {
    return error(res, 400, "Cuerpo inválido");
  }
});

server.listen(PORT, () => {
  console.log("Monedero Naranja backend escuchando en http://localhost:" + PORT);
  console.log("Endpoints bajo /api ...");
});
