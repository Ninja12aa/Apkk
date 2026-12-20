/* Monedero Naranja — lógica web.
 * Mismo contrato de backend que la app Android (ver README.md):
 *   POST /auth/login                  {"usuario","password"}              -> {"token"}
 *   POST /auth/registro                {"correo","password"}               -> {"token"}
 *   POST /monedero/consulta-monederos  {"id_user"} + Bearer                -> {"numero_monedero"}
 *   POST /monedero/consulta-saldo      {"id_user","numero_monedero"}+Bearer-> {"saldo","timbres","tarjeta"}
 *   POST /monedero/generar-qr          {"id_user","numero_monedero"}+Bearer-> {"qr","expira_en"}
 *
 * Cambia BASE_URL y USE_MOCK más abajo cuando tengas tu backend real.
 */
(function () {
  "use strict";

  var CONFIG = {
    BASE_URL: "https://tu-servidor.com/api",
    USE_MOCK: true, // true = funciona sin servidor, con datos de prueba
    PATH_LOGIN: "/auth/login",
    PATH_REGISTER: "/auth/registro",
    PATH_CONSULTA_MONEDEROS: "/monedero/consulta-monederos",
    PATH_BALANCE: "/monedero/consulta-saldo",
    PATH_QR: "/monedero/generar-qr",
  };

  // ---------- Sesión (localStorage) ----------
  var Session = {
    token: function () { return localStorage.getItem("mn_token"); },
    saveToken: function (t) { localStorage.setItem("mn_token", t); },
    idUser: function () { return localStorage.getItem("mn_id_user") || ""; },
    card: function () { return localStorage.getItem("mn_card") || ""; },
    saveProfile: function (id, card) {
      localStorage.setItem("mn_id_user", id);
      localStorage.setItem("mn_card", card);
    },
    hasProfile: function () { return !!this.idUser() && !!this.card(); },
    isLogged: function () { return !!this.token(); },
    clearToken: function () { localStorage.removeItem("mn_token"); },
    clearAll: function () {
      localStorage.removeItem("mn_token");
      localStorage.removeItem("mn_id_user");
      localStorage.removeItem("mn_card");
    },
  };

  // ---------- Cliente API ----------
  function apiRequest(method, path, body) {
    if (CONFIG.USE_MOCK) return mockRequest(method, path, body);
    var headers = { Accept: "application/json" };
    var token = Session.token();
    if (token) headers["Authorization"] = "Bearer " + token;
    var opts = { method: method, headers: headers };
    if (body !== undefined && body !== null) {
      headers["Content-Type"] = "application/json";
      opts.body = JSON.stringify(body);
    }
    return fetch(CONFIG.BASE_URL + path, opts).then(function (res) {
      return res.text().then(function (text) {
        var json = {};
        try { json = text ? JSON.parse(text) : {}; } catch (e) {}
        if (res.status === 401) {
          var err = new Error("Sesión no válida");
          err.unauthorized = true;
          throw err;
        }
        if (!res.ok) throw new Error(json.mensaje || ("Error " + res.status));
        return json;
      });
    }).catch(function (e) {
      if (e instanceof TypeError) throw new Error("No se pudo conectar con el servidor");
      throw e;
    });
  }

  function mockRequest(method, path, body) {
    return new Promise(function (resolve, reject) {
      setTimeout(function () {
        if (path === CONFIG.PATH_LOGIN) {
          if (!body.usuario || !body.password) return reject(new Error("Datos incompletos"));
          return resolve({ token: "mock-token" });
        }
        if (path === CONFIG.PATH_REGISTER) {
          return resolve({ token: "mock-token" });
        }
        if (path === CONFIG.PATH_CONSULTA_MONEDEROS) {
          if (!body.id_user) return reject(new Error("Escribe tu ID de usuario"));
          return resolve({ numero_monedero: "9500001016904975" });
        }
        if (path === CONFIG.PATH_BALANCE) {
          return resolve({ saldo: 0, timbres: 0, tarjeta: body.numero_monedero + " - Digital" });
        }
        if (path === CONFIG.PATH_QR) {
          return resolve({ qr: "MOCK|" + body.id_user + "|" + body.numero_monedero + "|" + Date.now(), expira_en: 25 });
        }
        reject(new Error("Ruta no implementada"));
      }, 400 + Math.random() * 300);
    });
  }

  var Api = {
    login: function (usuario, password) {
      return apiRequest("POST", CONFIG.PATH_LOGIN, { usuario: usuario, password: password });
    },
    registrar: function (correo, password) {
      return apiRequest("POST", CONFIG.PATH_REGISTER, { correo: correo, password: password });
    },
    consultaMonederos: function (idUser) {
      return apiRequest("POST", CONFIG.PATH_CONSULTA_MONEDEROS, { id_user: idUser });
    },
    balance: function (idUser, card) {
      return apiRequest("POST", CONFIG.PATH_BALANCE, { id_user: idUser, numero_monedero: card });
    },
    generarQr: function (idUser, card) {
      return apiRequest("POST", CONFIG.PATH_QR, { id_user: idUser, numero_monedero: card });
    },
  };

  function onUnauthorized() {
    Session.clearToken();
    showScreen("login");
  }

  // ---------- Navegación entre pantallas ----------
  function showScreen(name) {
    document.querySelectorAll(".screen").forEach(function (s) { s.classList.remove("active"); });
    document.getElementById("screen-" + name).classList.add("active");
    if (name === "main") refreshMain();
    if (name === "profile") fillProfile();
  }
  window.showScreen = showScreen;

  // ---------- Login ----------
  function setupLogin() {
    var form = document.getElementById("loginForm");
    var err = document.getElementById("loginError");
    var btn = document.getElementById("loginBtn");
    form.addEventListener("submit", function (e) {
      e.preventDefault();
      var u = document.getElementById("loginUser").value.trim();
      var p = document.getElementById("loginPass").value;
      err.style.display = "none";
      if (!u || !p) { err.textContent = "Escribe tu usuario y contraseña"; err.style.display = "block"; return; }
      setBusy(btn, true, "Iniciar sesión");
      Api.login(u, p).then(function (r) {
        Session.saveToken(r.token);
        showScreen("main");
      }).catch(function (e) {
        err.textContent = e.unauthorized ? "Usuario o contraseña incorrectos" : e.message;
        err.style.display = "block";
      }).finally(function () { setBusy(btn, false, "Iniciar sesión"); });
    });
  }

  // ---------- Registro ----------
  function setupRegister() {
    var form = document.getElementById("registerForm");
    var err = document.getElementById("registerError");
    var btn = document.getElementById("registerBtn");
    form.addEventListener("submit", function (e) {
      e.preventDefault();
      var email = document.getElementById("regEmail").value.trim();
      var p = document.getElementById("regPass").value;
      var p2 = document.getElementById("regPass2").value;
      err.style.display = "none";
      var msg = null;
      if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) msg = "Escribe un correo válido";
      else if (p.length < 6) msg = "La contraseña debe tener al menos 6 caracteres";
      else if (p !== p2) msg = "Las contraseñas no coinciden";
      if (msg) { err.textContent = msg; err.style.display = "block"; return; }
      setBusy(btn, true, "Crear cuenta");
      Api.registrar(email, p).then(function (r) {
        Session.saveToken(r.token);
        showScreen("main");
      }).catch(function (e) {
        err.textContent = e.message; err.style.display = "block";
      }).finally(function () { setBusy(btn, false, "Crear cuenta"); });
    });
  }

  function setBusy(btn, busy, label) {
    btn.disabled = busy;
    btn.textContent = busy ? "" : label;
    btn.parentElement.querySelector(".spinner").style.display = busy ? "inline-block" : "none";
  }

  // ---------- Perfil ----------
  var monederoEncontrado = null;

  function fillProfile() {
    document.getElementById("profileId").value = Session.idUser();
    monederoEncontrado = Session.hasProfile() ? Session.card() : null;
    var box = document.getElementById("cardFound");
    var saveBtn = document.getElementById("profileSaveBtn");
    if (monederoEncontrado) {
      document.getElementById("cardNumber").textContent = monederoEncontrado;
      box.style.display = "block";
      saveBtn.disabled = false; saveBtn.classList.remove("disabled");
    } else {
      box.style.display = "none";
      saveBtn.disabled = true; saveBtn.classList.add("disabled");
    }
    document.getElementById("profileMsg").style.display = "none";
  }

  function setupProfile() {
    var msg = document.getElementById("profileMsg");
    var searchBtn = document.getElementById("profileSearchBtn");
    var saveBtn = document.getElementById("profileSaveBtn");

    searchBtn.addEventListener("click", function () {
      var id = document.getElementById("profileId").value.trim();
      msg.style.display = "none";
      if (!id) { msg.textContent = "Escribe tu ID de usuario"; msg.style.display = "block"; return; }
      document.getElementById("cardFound").style.display = "none";
      saveBtn.disabled = true; saveBtn.classList.add("disabled");
      setBusy(searchBtn, true, "Buscar monedero");
      Api.consultaMonederos(id).then(function (r) {
        monederoEncontrado = r.numero_monedero;
        document.getElementById("cardNumber").textContent = monederoEncontrado;
        document.getElementById("cardFound").style.display = "block";
        saveBtn.disabled = false; saveBtn.classList.remove("disabled");
      }).catch(function (e) {
        if (e.unauthorized) return onUnauthorized();
        msg.textContent = e.message; msg.style.display = "block";
      }).finally(function () { setBusy(searchBtn, false, "Buscar monedero"); });
    });

    saveBtn.addEventListener("click", function () {
      var id = document.getElementById("profileId").value.trim();
      if (!id || !monederoEncontrado) return;
      Session.saveProfile(id, monederoEncontrado);
      showScreen("main");
    });

    document.getElementById("profileBack").addEventListener("click", function () { showScreen("main"); });
    document.getElementById("profileLogout").addEventListener("click", function () {
      Session.clearToken();
      showScreen("login");
    });
  }

  // ---------- Pantalla principal ----------
  var timerInterval = null;
  var secsLeft = 25;
  var qrLoading = false;
  var updBusy = false;

  function refreshMain() {
    stopTimer();
    if (!Session.hasProfile()) {
      document.getElementById("tarjeta").textContent = "Configura tu monedero en Mi cuenta";
      document.getElementById("saldo").textContent = "--";
      document.getElementById("timbres").textContent = "--";
      document.getElementById("qrImg").src = "";
      document.getElementById("qrImg").style.visibility = "hidden";
      document.getElementById("timer").textContent = "--:--";
      return;
    }
    document.getElementById("qrImg").style.visibility = "visible";
    loadBalance();
    loadQr();
  }

  function loadBalance() {
    if (updBusy) return;
    updBusy = true;
    var ico = document.getElementById("icoUpd");
    var txt = document.getElementById("txtUpd");
    ico.classList.add("spin");
    txt.textContent = "Actualizando...";
    Api.balance(Session.idUser(), Session.card()).then(function (r) {
      document.getElementById("saldo").textContent = fmtMoney(r.saldo);
      document.getElementById("timbres").textContent = r.timbres;
      if (r.tarjeta) document.getElementById("tarjeta").textContent = r.tarjeta;
    }).catch(function (e) {
      if (e.unauthorized) return onUnauthorized();
    }).finally(function () {
      ico.classList.remove("spin");
      txt.textContent = "Actualizar saldo";
      updBusy = false;
    });
  }

  function loadQr() {
    if (qrLoading) return;
    qrLoading = true;
    Api.generarQr(Session.idUser(), Session.card()).then(function (r) {
      drawQr(r.qr);
      secsLeft = r.expira_en || 25;
      updateTimerLabel();
      startTimer();
    }).catch(function (e) {
      qrLoading = false;
      if (e.unauthorized) return onUnauthorized();
      secsLeft = 5; updateTimerLabel(); startTimer();
    }).finally(function () { qrLoading = false; });
  }

  function drawQr(text) {
    var qr = qrcode(0, "M");
    qr.addData(text);
    qr.make();
    var img = document.getElementById("qrImg");
    img.src = qr.createDataURL(6, 4);
  }

  function fmtMoney(n) {
    return "$" + Number(n).toFixed(2) + " MXN";
  }

  function updateTimerLabel() {
    var s = Math.max(0, secsLeft);
    document.getElementById("timer").textContent = "00:" + String(s).padStart(2, "0");
  }

  function startTimer() {
    stopTimer();
    timerInterval = setInterval(function () {
      secsLeft--;
      if (secsLeft <= 0) { stopTimer(); loadQr(); return; }
      updateTimerLabel();
    }, 1000);
  }
  function stopTimer() { if (timerInterval) { clearInterval(timerInterval); timerInterval = null; } }

  function setupMain() {
    document.getElementById("btnUpd").addEventListener("click", loadBalance);
    document.getElementById("menuBtn").addEventListener("click", function () {
      document.getElementById("menuDropdown").classList.toggle("show");
    });
    document.getElementById("menuLogout").addEventListener("click", function () {
      Session.clearToken();
      showScreen("login");
    });
    document.getElementById("navCuenta").addEventListener("click", function () { showScreen("profile"); });
    document.getElementById("navMonedero").addEventListener("click", refreshMain);
    var scroll = document.getElementById("mainScroll");
    var fb = document.getElementById("fb");
    scroll.addEventListener("scroll", function () {
      fb.classList.toggle("min", scroll.scrollTop > 20);
    });
    document.addEventListener("click", function (e) {
      var dd = document.getElementById("menuDropdown");
      if (!dd.contains(e.target) && !e.target.closest("#menuBtn")) dd.classList.remove("show");
    });
  }

  // ---------- Arranque ----------
  document.addEventListener("DOMContentLoaded", function () {
    setupLogin();
    setupRegister();
    setupProfile();
    setupMain();
    showScreen(Session.isLogged() ? "main" : "login");
  });
})();
