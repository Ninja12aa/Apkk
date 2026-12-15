(function () {
  var $ = function (id) { return document.getElementById(id); };
  var K = { L: 37, U: 38, R: 39, D: 40, OK: 13, BACK: [461, 8, 27, 10009], PLAY: 415, PAUSE: 19, STOP: 413, REW: 412, FF: 417 };
  var server = localStorage.getItem('server') || '';
  var items = [], rows = [], cur = { r: 0, c: 0 }, mode = 'setup', hideT;
  var v = $('v');

  function show(m) {
    mode = m;
    ['setup', 'home', 'player'].forEach(function (s) { $(s).hidden = s !== m; });
  }
  function fmt(s) {
    s = Math.floor(s || 0);
    var h = Math.floor(s / 3600), m = Math.floor(s % 3600 / 60), x = s % 60;
    return (h ? h + ':' : '') + (h && m < 10 ? '0' : '') + m + ':' + (x < 10 ? '0' : '') + x;
  }

  // ---- conexion ----
  function connect(addr) {
    addr = addr.trim().replace(/\/+$/, '');
    if (!/^https?:\/\//.test(addr)) addr = 'http://' + addr;
    $('msg').textContent = 'Conectando...';
    var x = new XMLHttpRequest();
    x.open('GET', addr + '/catalogo.json');
    x.timeout = 8000;
    x.onload = function () {
      try {
        items = JSON.parse(x.responseText);
        server = addr; localStorage.setItem('server', addr);
        build(); show('home'); focusCard(0, 0);
      } catch (e) { $('msg').textContent = 'Respuesta no valida.'; }
    };
    x.onerror = x.ontimeout = function () {
      $('msg').textContent = 'No se pudo conectar. Revisa la IP y que servidor.py este abierto.';
    };
    x.send();
  }

  // ---- catalogo ----
  function build() {
    var groups = {}, order = [];
    items.forEach(function (it) {
      if (!groups[it.carpeta]) { groups[it.carpeta] = []; order.push(it.carpeta); }
      groups[it.carpeta].push(it);
    });
    var box = $('rows'); box.innerHTML = '';
    var inner = document.createElement('div'); inner.id = 'inner'; box.appendChild(inner);
    rows = [];
    order.forEach(function (name) {
      var row = document.createElement('div'); row.className = 'row';
      row.innerHTML = '<h2></h2><div class="strip"></div>';
      row.firstChild.textContent = name;
      var strip = row.lastChild, cards = [];
      groups[name].forEach(function (it) {
        var c = document.createElement('div');
        c.className = 'card'; c.tabIndex = 0;
        if (it.poster) c.style.backgroundImage = 'url("' + server + it.poster + '")';
        var s = document.createElement('span'); s.textContent = it.titulo; c.appendChild(s);
        c._it = it; strip.appendChild(c); cards.push(c);
      });
      inner.appendChild(row); rows.push(cards);
    });
    if (!rows.length) $('rows').innerHTML = '<h2 style="margin:40px 80px">No hay videos en la carpeta.</h2>';
  }
  function focusCard(r, c) {
    if (!rows.length) return;
    r = Math.max(0, Math.min(rows.length - 1, r));
    c = Math.max(0, Math.min(rows[r].length - 1, c));
    cur.r = r; cur.c = c;
    var el = rows[r][c]; el.focus();
    $('inner').style.top = (-r * 420) + 'px';
    el.parentNode.style.transform = 'translateX(' + (c > 4 ? -(c - 4) * 234 : 0) + 'px)';
  }

  // ---- reproductor ----
  function play(it) {
    show('player');
    $('title').textContent = it.titulo;
    v.src = server + it.url;
    var saved = parseFloat(localStorage.getItem('pos:' + it.id) || 0);
    v._it = it;
    v.onloadedmetadata = function () { if (saved > 5 && saved < v.duration - 10) v.currentTime = saved; };
    v.play(); showBar();
  }
  function stop() {
    save(); v.pause(); v.removeAttribute('src'); v.load();
    show('home'); focusCard(cur.r, cur.c);
  }
  function save() {
    if (!v._it || !v.duration) return;
    var key = 'pos:' + v._it.id;
    if (v.currentTime > v.duration - 15) localStorage.removeItem(key);
    else localStorage.setItem(key, v.currentTime);
  }
  function showBar() {
    $('bar').classList.remove('hide'); clearTimeout(hideT);
    hideT = setTimeout(function () { if (!v.paused) $('bar').classList.add('hide'); }, 4000);
  }
  function seek(d) { v.currentTime = Math.max(0, Math.min(v.duration || 0, v.currentTime + d)); showBar(); }
  function toggle() { if (v.paused) v.play(); else v.pause(); showBar(); }
  v.ontimeupdate = function () {
    $('fill').style.width = (v.duration ? v.currentTime / v.duration * 100 : 0) + '%';
    $('time').textContent = fmt(v.currentTime) + ' / ' + fmt(v.duration);
    if (Math.floor(v.currentTime) % 5 === 0) save();
  };
  v.onended = function () { save(); stop(); };
  v.onerror = function () { $('title').textContent = 'No se puede reproducir este formato'; showBar(); };

  // ---- teclas ----
  function back() {
    if (mode === 'player') stop();
    else if (mode === 'home') { show('setup'); $('addr').value = server; $('connect').focus(); }
    else if (window.webOS && webOS.platformBack) webOS.platformBack();
  }
  document.addEventListener('keydown', function (e) {
    var k = e.keyCode;
    if (K.BACK.indexOf(k) > -1 && !(k === 8 && document.activeElement === $('addr'))) { e.preventDefault(); return back(); }
    if (mode === 'setup') {
      if (k === K.D && document.activeElement === $('addr')) { e.preventDefault(); $('connect').focus(); }
      if (k === K.U && document.activeElement === $('connect')) { e.preventDefault(); $('addr').focus(); }
      return;
    }
    if (mode === 'home') {
      if (document.activeElement === $('change') && k === K.D) { e.preventDefault(); return focusCard(0, 0); }
      if (k === K.U && cur.r === 0) { e.preventDefault(); return $('change').focus(); }
      if (k === K.L) focusCard(cur.r, cur.c - 1);
      else if (k === K.R) focusCard(cur.r, cur.c + 1);
      else if (k === K.U) focusCard(cur.r - 1, Math.min(cur.c, rows[cur.r - 1] ? rows[cur.r - 1].length - 1 : 0));
      else if (k === K.D) focusCard(cur.r + 1, Math.min(cur.c, rows[cur.r + 1] ? rows[cur.r + 1].length - 1 : 0));
      else if (k === K.OK && rows[cur.r] && document.activeElement === rows[cur.r][cur.c]) play(rows[cur.r][cur.c]._it);
      return;
    }
    if (mode === 'player') {
      e.preventDefault();
      if (k === K.OK || k === K.PLAY || k === K.PAUSE || k === 32) toggle();
      else if (k === K.R || k === K.FF) seek(30);
      else if (k === K.L || k === K.REW) seek(-10);
      else if (k === K.U || k === K.D) showBar();
      else if (k === K.STOP) stop();
    }
  });
  $('connect').onclick = function () { connect($('addr').value); };
  $('change').onclick = back;
  $('addr').addEventListener('keydown', function (e) { if (e.keyCode === K.OK) connect($('addr').value); });

  show('setup');
  if (server) { $('addr').value = server; connect(server); } else $('addr').focus();
})();
