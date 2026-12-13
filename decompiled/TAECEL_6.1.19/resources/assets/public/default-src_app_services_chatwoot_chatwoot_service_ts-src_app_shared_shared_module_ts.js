"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["default-src_app_services_chatwoot_chatwoot_service_ts-src_app_shared_shared_module_ts"],{

/***/ 87233:
/*!*******************************************************!*\
  !*** ./src/app/services/chatwoot/chatwoot.service.ts ***!
  \*******************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ChatwootService: () => (/* binding */ ChatwootService)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var rxjs_operators__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! rxjs/operators */ 51567);
/* harmony import */ var _capacitor_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @capacitor/core */ 14070);
/* harmony import */ var _capacitor_keyboard__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @capacitor/keyboard */ 90004);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _session_rutas_sin_sesion__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! ../session/rutas-sin-sesion */ 33892);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _session_session_service__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! ../session/session.service */ 16893);
/* harmony import */ var _api_api_service__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! ../api/api.service */ 46929);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @ionic/angular */ 37401);

var _ChatwootService;











// _v2: la primera versión perdía la identificación (ver identificar()); el cambio de clave limpia una vez.
const CLAVE_ULTIMO_USUARIO = 'chatwoot_ultimo_usuario_v2';
const CHAT = src_environments_environment__WEBPACK_IMPORTED_MODULE_3__.environment.CHATWOOT;
class ChatwootService {
  constructor(session, api, router, platform, alertCtrl, toastCtrl) {
    this.session = session;
    this.api = api;
    this.router = router;
    this.alertCtrl = alertCtrl;
    this.toastCtrl = toastCtrl;
    /** key de la sesión con la que se abrió el chat (solo en memoria). Vacía = chat anónimo o de otra sesión. */
    this.sesionDelChat = '';
    /** Mensajes nuevos que el cliente aún no ve en el chat (para el contador del Inicio). */
    this.pendientes = 0;
    /** Cambia en cada apertura para que el # siempre sea distinto (ver irAConversacion). */
    this.vecesAbierto = 0;
    router.events.pipe((0,rxjs_operators__WEBPACK_IMPORTED_MODULE_7__.filter)(e => e instanceof _angular_router__WEBPACK_IMPORTED_MODULE_8__.NavigationEnd)).subscribe(e => this.ajustarAlNavegar(e.urlAfterRedirects));
    // «Atrás» de Android con el chat abierto: primero cierra el chat en vez de cambiar de pantalla por debajo.
    // Prioridad 110: arriba de la navegación de app.component (10) y de los overlays de Ionic (100).
    // Con el chat cerrado pasa el toque al siguiente (la navegación de siempre).
    platform.backButton.subscribeWithPriority(110, siguiente => {
      var _this$sdk;
      if ((_this$sdk = this.sdk) !== null && _this$sdk !== void 0 && _this$sdk.isOpen) this.sdk.toggle('close');else siguiente();
    });
  }
  /** ¿Esta marca tiene chat en línea? (para mostrar u ocultar el botón). */
  get disponible() {
    return !!(CHAT !== null && CHAT !== void 0 && CHAT.WEBSITE_TOKEN);
  }
  /** Mensajes de soporte sin ver (para el contador del ícono del chat en el Inicio). */
  get sinLeer() {
    return this.pendientes;
  }
  /** Abre el chat desde un botón; si no carga (sin internet) avisa con una alerta. Para usar en las pantallas. */
  abrirOAvisar() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        yield _this.abrir();
      } catch {
        const alerta = yield _this.alertCtrl.create({
          header: 'Sin conexión',
          message: 'No pudimos abrir el chat. Revisa tu conexión a internet e inténtalo de nuevo.',
          buttons: ['Aceptar']
        });
        yield alerta.present();
      }
    })();
  }
  /** Abre la ventana del chat (la carga la primera vez). */
  abrir() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      var _usuario$identificado;
      if (!_this2.disponible) return;
      const usuario = yield _this2.datosDelUsuario();
      const actual = (_usuario$identificado = usuario === null || usuario === void 0 ? void 0 : usuario.identificador) !== null && _usuario$identificado !== void 0 ? _usuario$identificado : '';
      const cambioDeUsuario = _this2.leerUltimo() !== actual;
      const yaCargado = !!_this2.carga;
      if (cambioDeUsuario && !yaCargado) {
        _this2.borrarCookiesWidget(); // antes de cargar: arranca limpio sin reset()
      }
      yield _this2.cargar();
      _this2.cerrarAlTocarFuera(); // por si la caja aún no existía en 'chatwoot:ready' (no repite)
      if (cambioDeUsuario && yaCargado) {
        yield _this2.reiniciar(); // el widget ya estaba cargado con otro usuario
      }
      _this2.guardarUltimo(actual);
      _this2.identificar(usuario);
      _this2.sesionDelChat = String((yield _this2.session.getKey()) || '');
      _this2.sdk.toggle('open');
      _this2.pendientes = 0;
      _this2.irAConversacion();
      _this2.saltarALaConversacion();
    })();
  }
  /**
   * Sin portada (= clic automático en «Iniciar conversación»): el widget usa el # de su URL para saber en qué
   * pantalla está (router de Vue con historial por hash), y ese botón solo hace router.replace({name:'messages'}).
   * Cambiar solo el # del iframe no lo recarga: el widget recibe el cambio y pasa a la conversación aunque el
   * cliente aún no tenga mensajes. El número del final hace que el # cambie aunque el cliente haya vuelto a la
   * portada con «<». (Si la bandeja algún día pide formulario previo, este atajo se lo saltaría.)
   */
  irAConversacion() {
    const iframe = document.getElementById('chatwoot_live_chat_widget');
    if (!(iframe !== null && iframe !== void 0 && iframe.src)) return;
    iframe.src = `${iframe.src.split('#')[0]}#/messages?abierto=${++this.vecesAbierto}`;
  }
  /**
   * Sin portada: el widget decide la pantalla AL ABRIRSE (si ya tiene mensajes va a la conversación; si no, a la
   * portada «Continuar conversación»). Como se abre justo después de identificar, los mensajes aún no llegan y se
   * queda en la portada. Se le repite el aviso de «abierto» cuando ya cargó: es el mismo mensaje que manda el SDK
   * (verificado en sdk.js y en el widget de chat.desiteg.com). Si ya está en la conversación, o el cliente no tiene
   * mensajes, no cambia nada.
   */
  saltarALaConversacion() {
    for (const ms of [1000, 3000]) {
      setTimeout(() => {
        var _this$sdk2, _iframe$contentWindow;
        if (!((_this$sdk2 = this.sdk) !== null && _this$sdk2 !== void 0 && _this$sdk2.isOpen)) return;
        const iframe = document.getElementById('chatwoot_live_chat_widget');
        iframe === null || iframe === void 0 || (_iframe$contentWindow = iframe.contentWindow) === null || _iframe$contentWindow === void 0 || _iframe$contentWindow.postMessage('chatwoot-widget:' + JSON.stringify({
          event: 'toggle-open',
          isOpen: true
        }), CHAT.BASE_URL);
      }, ms);
    }
  }
  /**
   * En cada cambio de pantalla: sin sesión → cierra el chat. Con sesión → si el chat se abrió con OTRA sesión
   * (o anónimo, desde login), lo cierra y olvida sus pendientes: no se le muestra el chat del anterior.
   */
  ajustarAlNavegar(url) {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      var _this3$sdk;
      if (!_this3.carga || !((_this3$sdk = _this3.sdk) !== null && _this3$sdk !== void 0 && _this3$sdk.hasLoaded)) return; // el chat no se ha abierto en esta ejecución de la app
      const ruta = url.split('?')[0];
      if (_session_rutas_sin_sesion__WEBPACK_IMPORTED_MODULE_4__.RUTAS_SIN_SESION.includes(ruta)) {
        _this3.cerrar();
        return;
      }
      const key = String((yield _this3.session.getKey()) || '');
      if (!_this3.sesionDelChat || key !== _this3.sesionDelChat) {
        _this3.cerrar();
        _this3.sesionDelChat = '';
        _this3.pendientes = 0;
      }
    })();
  }
  /**
   * ¿El chat cargado es de lo que se ve ahora? En pantallas sin sesión solo se avisa de un chat anónimo (el que
   * se abre desde login o registro); así, con la app bloqueada (/nip3), no se avisa ni se abre el chat de la cuenta.
   */
  esDeEstaSesion() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const key = String((yield _this4.session.getKey()) || '');
      const sinSesion = _session_rutas_sin_sesion__WEBPACK_IMPORTED_MODULE_4__.RUTAS_SIN_SESION.includes(_this4.router.url.split('?')[0]);
      return sinSesion ? _this4.sesionDelChat === '' : !!_this4.sesionDelChat && key === _this4.sesionDelChat;
    })();
  }
  /**
   * El widget avisa cuántos mensajes sin leer hay ({event:'handleNotificationDot', unreadMessageCount}; verificado
   * en el widget de chat.desiteg.com). El SDK lo ignora porque usamos hideMessageBubble, así que aquí se lleva la
   * cuenta para el contador del Inicio y se avisa cuando llega uno nuevo con el chat cerrado.
   */
  escucharNoLeidos() {
    var _this5 = this;
    window.addEventListener('message', /*#__PURE__*/function () {
      var _ref = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (e) {
        var _datos, _this5$sdk, _this5$sdk2;
        if (e.origin !== CHAT.BASE_URL || typeof e.data !== 'string' || !e.data.startsWith('chatwoot-widget:')) return;
        let datos;
        try {
          datos = JSON.parse(e.data.slice('chatwoot-widget:'.length));
        } catch {
          return;
        }
        if (((_datos = datos) === null || _datos === void 0 ? void 0 : _datos.event) !== 'handleNotificationDot') return;
        const n = Number(datos.unreadMessageCount) || 0;
        if (n === 0) {
          // ya los vio (abrió el chat) o no hay ninguno
          _this5.pendientes = 0;
          return;
        }
        if ((_this5$sdk = _this5.sdk) !== null && _this5$sdk !== void 0 && _this5$sdk.isOpen) return; // los está viendo
        const propio = yield _this5.esDeEstaSesion();
        // Mientras se leía la sesión pudo abrirse el chat: entonces ya los vio y no se cuentan.
        if (!propio || (_this5$sdk2 = _this5.sdk) !== null && _this5$sdk2 !== void 0 && _this5$sdk2.isOpen) return;
        if (n > _this5.pendientes) _this5.avisarMensajeNuevo();
        _this5.pendientes = n;
      });
      return function (_x) {
        return _ref.apply(this, arguments);
      };
    }());
    window.addEventListener('chatwoot:opened', () => {
      var _this$aviso;
      this.pendientes = 0;
      (_this$aviso = this.aviso) === null || _this$aviso === void 0 || _this$aviso.dismiss();
    });
  }
  /**
   * Aviso cuando soporte responde con el chat cerrado; «Ver» abre el chat. Uno a la vez.
   * Va DEBAJO del encabezado de la pantalla que se ve: encima tapaba el menú y los botones los 6 s que dura
   * (captura de iOS del 2026-12-02). Si la pantalla no tiene encabezado, sale arriba.
   */
  avisarMensajeNuevo() {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this6.aviso) return;
      // Se ancla a la barra (ion-toolbar) y no al ion-header: en varias pantallas la barra va con position: fixed
      // y el ion-header queda con alto cero, así que anclado a él el aviso seguía saliendo encima.
      const pagina = 'ion-router-outlet > .ion-page:not(.ion-page-hidden) > ion-header';
      const barras = document.querySelectorAll(`${pagina} ion-toolbar`);
      const ancla = barras.length ? barras[barras.length - 1] : document.querySelector(pagina);
      const aviso = yield _this6.toastCtrl.create({
        message: 'Soporte te respondió en el chat',
        position: 'top',
        positionAnchor: ancla !== null && ancla !== void 0 ? ancla : undefined,
        duration: 6000,
        buttons: [{
          text: 'Ver',
          handler: () => {
            _this6.abrirOAvisar();
          }
        }]
      });
      _this6.aviso = aviso;
      aviso.onDidDismiss().then(() => {
        if (_this6.aviso === aviso) _this6.aviso = undefined;
      });
      yield aviso.present();
    })();
  }
  cerrar() {
    var _this$sdk3;
    if ((_this$sdk3 = this.sdk) !== null && _this$sdk3 !== void 0 && _this$sdk3.isOpen) this.sdk.toggle('close');
  }
  /**
   * Que el campo para escribir quede justo arriba del teclado (solo en celular; en web el plugin no avisa).
   * El chat sube lo que el teclado tapa y la página NO se encogió: `--cw-teclado` = alto del teclado − lo que se
   * encogió la página (ver cargar()). Se recalcula con cada aviso del teclado y con cada cambio de tamaño, porque:
   * - iPhone (plugin en modo «native»): iOS avisa «ya salió» y encoge el WebView ~0.45 s DESPUÉS. Revisar solo al
   *   aviso hacía subir el chat el alto del teclado y luego encogerse la página también: el chat quedaba arriba
   *   y entre el campo y el teclado se veía la app (captura de TestFlight, 6.1.18).
   * - Android hasta el 14: la página se encoge con el teclado (a veces antes de que llegue el aviso a la página).
   * - Android 15 en adelante: la app va de borde a borde, la página NO se encoge y el chat sube todo el teclado.
   */
  escucharTeclado() {
    if (!_capacitor_core__WEBPACK_IMPORTED_MODULE_1__.Capacitor.isNativePlatform()) return;
    // Alto de la página sin teclado: el mayor visto con este ancho (el teclado solo la achica; al girar cambia el ancho).
    let ancho = window.innerWidth;
    let altoSinTeclado = window.innerHeight;
    let teclado = 0; // alto del teclado mientras está abierto; 0 = cerrado
    const ajustar = () => {
      if (window.innerWidth !== ancho) {
        ancho = window.innerWidth;
        altoSinTeclado = window.innerHeight;
      } else if (!teclado || window.innerHeight > altoSinTeclado) {
        altoSinTeclado = Math.max(altoSinTeclado, window.innerHeight);
      }
      const seEncogio = Math.max(0, altoSinTeclado - window.innerHeight);
      const subir = teclado ? Math.max(0, Math.round(teclado - seEncogio)) : 0;
      document.documentElement.style.setProperty('--cw-teclado', `${subir}px`);
      // Con el teclado arriba no hace falta el espacio del indicador de inicio (lo tapa el teclado).
      document.body.classList.toggle('cw-teclado', teclado > 0);
    };
    window.addEventListener('resize', ajustar);
    _capacitor_keyboard__WEBPACK_IMPORTED_MODULE_2__.Keyboard.addListener('keyboardWillShow', info => {
      teclado = info.keyboardHeight || 0;
      ajustar();
    });
    _capacitor_keyboard__WEBPACK_IMPORTED_MODULE_2__.Keyboard.addListener('keyboardDidShow', info => {
      teclado = info.keyboardHeight || teclado;
      ajustar();
    });
    _capacitor_keyboard__WEBPACK_IMPORTED_MODULE_2__.Keyboard.addListener('keyboardWillHide', () => {
      teclado = 0;
      ajustar();
    });
    _capacitor_keyboard__WEBPACK_IMPORTED_MODULE_2__.Keyboard.addListener('keyboardDidHide', () => {
      teclado = 0;
      ajustar();
    });
  }
  /**
   * En tablet el chat es una columna centrada sobre un fondo oscurecido (la caja del SDK ocupa toda la pantalla
   * y el iframe va en medio): tocar el fondo lo cierra, como un modal de Ionic. En teléfono no, porque ahí lo que
   * queda alrededor del iframe son solo las franjas de la barra de estado y del indicador de inicio.
   */
  cerrarAlTocarFuera() {
    const holder = document.querySelector('.woot-widget-holder');
    if (!holder || holder.dataset['cwFuera']) return;
    holder.dataset['cwFuera'] = '1'; // una sola vez
    holder.addEventListener('click', e => {
      if (e.target === holder && window.matchMedia('(min-width: 668px)').matches) this.sdk.toggle('close');
    });
  }
  // ---------------------------------------------------------------------------
  get sdk() {
    return window.$chatwoot;
  }
  cargar() {
    if (this.carga) return this.carga;
    this.carga = new Promise((resolve, reject) => {
      const w = window;
      // - enableEndConversation:false quita «Finalizar conversación» del menú del chat.
      // - showUnreadMessagesDialog:false quita la tarjeta de «mensajes nuevos» que el widget muestra con el chat
      //   cerrado; el widget sigue mandando el número de no leídos (ver escucharNoLeidos).
      // - Con hideMessageBubble el SDK no pinta su burbuja y el widget muestra su «X» de cerrar en cualquier ancho.
      w.chatwootSettings = {
        hideMessageBubble: true,
        showUnreadMessagesDialog: false,
        locale: 'es',
        position: 'right',
        enableEndConversation: false
      };
      window.addEventListener('chatwoot:ready', () => {
        this.cerrarAlTocarFuera();
        resolve();
      }, {
        once: true
      });
      // El SDK mete su <style> DESPUÉS de este, así que además de !important se usa más especificidad
      // (html body ... :not(.woot--hide)); con .woot--hide (chat cerrado) manda el estilo del SDK.
      // - Teléfono: la caja ocupa toda la pantalla. index.html usa viewport-fit=cover, así que se rellena con
      //   las zonas seguras (barra de estado, muesca, indicador de inicio) y esas franjas toman el color del
      //   encabezado del widget (#fdfdfd, mitad de arriba) y de su pie (#f9f9fb, mitad de abajo). En Android la
      //   de arriba va con el color de la marca (ver más abajo).
      // - Tablet (≥668px): columna centrada de 560px sobre un fondo oscurecido, como un modal de Ionic
      //   (tocar el fondo cierra, ver cerrarAlTocarFuera). El iframe lleva las esquinas redondeadas.
      // - Teclado: el borde de abajo de la caja sube lo que diga --cw-teclado (ver escucharTeclado).
      // - La burbuja del SDK no se usa: por si llegara a pintarla, se esconde.
      const estilo = document.createElement('style');
      estilo.textContent = 'html body .woot-widget-holder:not(.woot--hide){top:0!important;right:0!important;' + 'bottom:var(--cw-teclado,0px)!important;' + 'left:0!important;width:auto!important;height:auto!important;max-height:none!important;' + 'min-height:0!important;border-radius:0!important;box-shadow:none!important;box-sizing:border-box!important;' + 'padding:max(env(safe-area-inset-top),var(--app-zona-arriba,0px)) env(safe-area-inset-right) ' + 'env(safe-area-inset-bottom) ' + 'env(safe-area-inset-left)!important;background:linear-gradient(#fdfdfd 0 50%,#f9f9fb 50% 100%)!important}' + '@media (min-width:668px){' + 'html body .woot-widget-holder:not(.woot--hide){background:rgba(0,0,0,.45)!important;' + 'padding:max(24px,env(safe-area-inset-top),var(--app-zona-arriba,0px)) max(24px,calc((100vw - 560px)/2)) ' + 'max(24px,env(safe-area-inset-bottom))!important}' + 'html body .woot-widget-holder:not(.woot--hide) iframe{border-radius:16px!important}' + '}' +
      // Android (teléfono): la hora y los íconos de la barra de estado son blancos; sobre la franja clara no
      // se leían (capturas del 2026-12-02). Ahí la franja de arriba toma el color de la marca.
      '@media (max-width:667px){html.cw-android body .woot-widget-holder:not(.woot--hide){' + 'background:linear-gradient(var(--ion-color-primary,#092c9f) 0 50%,#f9f9fb 50% 100%)!important}}' +
      // Con el teclado arriba (ver escucharTeclado) no hace falta el espacio del indicador de inicio.
      'html body.cw-teclado .woot-widget-holder:not(.woot--hide){padding-bottom:0!important}' + '.woot--bubble-holder{display:none!important}';
      document.head.appendChild(estilo);
      document.documentElement.classList.toggle('cw-android', _capacitor_core__WEBPACK_IMPORTED_MODULE_1__.Capacitor.getPlatform() === 'android');
      this.escucharTeclado();
      this.escucharNoLeidos();
      const script = document.createElement('script');
      script.src = CHAT.BASE_URL + '/packs/js/sdk.js';
      script.async = true;
      script.onload = () => w.chatwootSDK.run({
        websiteToken: CHAT.WEBSITE_TOKEN,
        baseUrl: CHAT.BASE_URL
      });
      script.onerror = () => {
        this.carga = undefined; // sin internet: que lo intente otra vez al siguiente toque
        reject(new Error('No se pudo cargar el chat'));
      };
      document.body.appendChild(script);
    });
    return this.carga;
  }
  /**
   * Ojo con el SDK de Chatwoot (verificado en chat.desiteg.com/packs/js/sdk.js):
   * - reset() RECARGA el iframe; un setUser() mandado enseguida se pierde.
   * - setUser() guarda un hash en la cookie cw_user_<token> y, si coincide, ya no reenvía nada:
   *   un envío perdido no se recupera solo.
   * - Tras un reset() ya no se dispara 'chatwoot:ready'; hay que esperar el 'loaded' del iframe.
   * Por eso abrir() limpia ANTES de cargar o espera a reiniciar() antes de llamar aquí.
   */
  identificar(usuario) {
    var _usuario$atributos;
    if (!usuario) return; // sin sesión: chat anónimo
    this.sdk.setUser(usuario.identificador, {
      identifier_hash: usuario.hash,
      // Chatwoot comprueba la firma; sin ella la bandeja rechaza al usuario
      name: usuario.nombre,
      email: usuario.correo,
      phone_number: usuario.telefono
    });
    this.sdk.setCustomAttributes({
      marca: CHAT.MARCA,
      origen: 'app',
      version_app: src_environments_environment__WEBPACK_IMPORTED_MODULE_3__.environment.VERSION,
      ...((_usuario$atributos = usuario.atributos) !== null && _usuario$atributos !== void 0 ? _usuario$atributos : {})
    });
  }
  /**
   * Arma los datos del usuario con sesión, o null si no hay sesión.
   *
   * Disponibles (los mismos que usa la pantalla de ayuda):
   *   const perfil = await this.session.getPerfil();   // perfil.nombre, perfil.mail, ...
   *   const cuenta = await this.session.getCuenta();   // cuenta.uid, ...
   *   const usuario = await this.session.getUsuario();
   */
  datosDelUsuario() {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      var _firma$data, _firma$data2;
      const [perfil, cuenta] = yield Promise.all([_this7.session.getPerfil(), _this7.session.getCuenta()]);
      if (!(cuenta !== null && cuenta !== void 0 && cuenta.uid)) return null; // sin sesión: chat anónimo
      // La firma la da el servidor con la sesión (key/nip); sin firma válida no se identifica: chat anónimo.
      const firma = yield _this7.api.call('chatwootHash', {}, {
        autoAlertOnFail: false
      });
      const identificador = firma === null || firma === void 0 || (_firma$data = firma.data) === null || _firma$data === void 0 ? void 0 : _firma$data.identifier;
      const hash = firma === null || firma === void 0 || (_firma$data2 = firma.data) === null || _firma$data2 === void 0 ? void 0 : _firma$data2.identifier_hash;
      if (!identificador || !hash) return null;
      return {
        identificador: String(identificador),
        hash: String(hash),
        nombre: perfil === null || perfil === void 0 ? void 0 : perfil.nombre,
        CuentaID: cuenta === null || cuenta === void 0 ? void 0 : cuenta.CuentaID,
        correo: perfil === null || perfil === void 0 ? void 0 : perfil.mail,
        telefono: _this7.aE164(perfil === null || perfil === void 0 ? void 0 : perfil.telefono),
        atributos: {
          no_cuenta: String(cuenta.uid),
          ...(cuenta.id != null ? {
            cuenta_id: String(cuenta.id)
          } : {})
        }
      };
    })();
  }
  /** El perfil guarda 10 dígitos sin lada; Chatwoot exige E.164 (+52XXXXXXXXXX). Si no cuadra, no se manda. */
  aE164(telefono) {
    const digitos = String(telefono !== null && telefono !== void 0 ? telefono : '').replace(/\D/g, '');
    const lada = src_environments_environment__WEBPACK_IMPORTED_MODULE_3__.environment.APPLICATION === 'pagolatino' ? '+1' : '+52';
    return digitos.length === 10 ? lada + digitos : undefined;
  }
  /** reset() del SDK y espera a que el iframe nuevo avise 'loaded' (máx. 10 s). */
  reiniciar() {
    return new Promise(resolve => {
      const listo = e => {
        if (typeof e.data === 'string' && e.data.startsWith('chatwoot-widget:') && e.data.includes('"event":"loaded"')) {
          fin();
        }
      };
      const timer = setTimeout(() => fin(), 10000);
      const fin = () => {
        clearTimeout(timer);
        window.removeEventListener('message', listo);
        resolve();
      };
      window.addEventListener('message', listo);
      this.sdk.reset();
    });
  }
  /** Las mismas cookies que borra reset(): conversación y hash del usuario identificado. */
  borrarCookiesWidget() {
    for (const nombre of ['cw_conversation', 'cw_user_' + CHAT.WEBSITE_TOKEN]) {
      document.cookie = `${nombre}=; Max-Age=0; path=/; SameSite=Lax`;
    }
  }
  // localStorage puede fallar (modo privado, almacenamiento lleno): nunca debe romper el chat.
  leerUltimo() {
    try {
      var _localStorage$getItem;
      return (_localStorage$getItem = localStorage.getItem(CLAVE_ULTIMO_USUARIO)) !== null && _localStorage$getItem !== void 0 ? _localStorage$getItem : '';
    } catch {
      return '';
    }
  }
  guardarUltimo(valor) {
    try {
      localStorage.setItem(CLAVE_ULTIMO_USUARIO, valor);
    } catch {/* sin efecto */}
  }
}
_ChatwootService = ChatwootService;
_ChatwootService.ɵfac = function ChatwootService_Factory(t) {
  return new (t || _ChatwootService)(_angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵinject"](_session_session_service__WEBPACK_IMPORTED_MODULE_5__.SessionService), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵinject"](_api_api_service__WEBPACK_IMPORTED_MODULE_6__.ApiService), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵinject"](_angular_router__WEBPACK_IMPORTED_MODULE_8__.Router), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_10__.Platform), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.ToastController));
};
_ChatwootService.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdefineInjectable"]({
  token: _ChatwootService,
  factory: _ChatwootService.ɵfac,
  providedIn: 'root'
});

/***/ }),

/***/ 93887:
/*!*****************************************!*\
  !*** ./src/app/shared/shared.module.ts ***!
  \*****************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   SharedModule: () => (/* binding */ SharedModule)
/* harmony export */ });
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ngx_translate_core__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @ngx-translate/core */ 90852);
/* harmony import */ var _solo_numeros_directive__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./solo-numeros.directive */ 52548);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _SharedModule;






/**
 * SharedModule — agrupa los imports que hoy se repiten en los 79 `*.module.ts`
 * (CommonModule, IonicModule, FormsModule, TranslateModule).
 *
 * Migración: en cada `<page>.module.ts` reemplazar
 *   imports: [CommonModule, FormsModule, IonicModule, TranslateModule, ...Routing]
 * por
 *   imports: [SharedModule, ...Routing]
 *
 * Aquí también se declararán/ exportarán los componentes y pipes compartidos
 * (p.ej. pipes de moneda/fecha que hoy están duplicados como helpers).
 *
 * Directivas compartidas: appSoloNumeros (campos de teléfono/referencia numérica).
 */
class SharedModule {}
_SharedModule = SharedModule;
_SharedModule.ɵfac = function SharedModule_Factory(t) {
  return new (t || _SharedModule)();
};
_SharedModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _SharedModule
});
_SharedModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_common__WEBPACK_IMPORTED_MODULE_2__.CommonModule, _angular_forms__WEBPACK_IMPORTED_MODULE_3__.FormsModule, _angular_forms__WEBPACK_IMPORTED_MODULE_3__.ReactiveFormsModule, _ionic_angular__WEBPACK_IMPORTED_MODULE_4__.IonicModule, _ngx_translate_core__WEBPACK_IMPORTED_MODULE_5__.TranslateModule, _angular_common__WEBPACK_IMPORTED_MODULE_2__.CommonModule, _angular_forms__WEBPACK_IMPORTED_MODULE_3__.FormsModule, _angular_forms__WEBPACK_IMPORTED_MODULE_3__.ReactiveFormsModule, _ionic_angular__WEBPACK_IMPORTED_MODULE_4__.IonicModule, _ngx_translate_core__WEBPACK_IMPORTED_MODULE_5__.TranslateModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](SharedModule, {
    declarations: [_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_0__.SoloNumerosDirective],
    imports: [_angular_common__WEBPACK_IMPORTED_MODULE_2__.CommonModule, _angular_forms__WEBPACK_IMPORTED_MODULE_3__.FormsModule, _angular_forms__WEBPACK_IMPORTED_MODULE_3__.ReactiveFormsModule, _ionic_angular__WEBPACK_IMPORTED_MODULE_4__.IonicModule, _ngx_translate_core__WEBPACK_IMPORTED_MODULE_5__.TranslateModule],
    exports: [_angular_common__WEBPACK_IMPORTED_MODULE_2__.CommonModule, _angular_forms__WEBPACK_IMPORTED_MODULE_3__.FormsModule, _angular_forms__WEBPACK_IMPORTED_MODULE_3__.ReactiveFormsModule, _ionic_angular__WEBPACK_IMPORTED_MODULE_4__.IonicModule, _ngx_translate_core__WEBPACK_IMPORTED_MODULE_5__.TranslateModule, _solo_numeros_directive__WEBPACK_IMPORTED_MODULE_0__.SoloNumerosDirective]
  });
})();

/***/ }),

/***/ 52548:
/*!**************************************************!*\
  !*** ./src/app/shared/solo-numeros.directive.ts ***!
  \**************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   SoloNumerosDirective: () => (/* binding */ SoloNumerosDirective)
/* harmony export */ });
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/forms */ 34456);
var _SoloNumerosDirective;


/**
 * appSoloNumeros — el campo solo acepta dígitos (teléfonos y referencias numéricas).
 *
 * Quita al momento cualquier letra o símbolo, también al pegar o dictar, y pide el
 * teclado numérico (inputmode="numeric"). `type="tel"` por sí solo no basta: en
 * Android deja escribir símbolos y pegar letras, y la validación con patternPhone
 * solo marca el error después.
 *
 *   <ion-input type="tel" appSoloNumeros formControlName="telefono" maxlength="10">
 *   <ion-input [appSoloNumeros]="campo.Formato == 1" ...>   <!-- según el formato de la API -->
 */
class SoloNumerosDirective {
  constructor(el, control) {
    this.el = el;
    this.control = control;
    /** false = no hace nada (campos dinámicos cuyo formato no es numérico). */
    this.appSoloNumeros = true;
  }
  get activo() {
    return this.appSoloNumeros !== false;
  }
  get modoTeclado() {
    return this.activo ? 'numeric' : null;
  }
  alEscribir(ev) {
    var _ev$detail$value, _ev$detail, _this$control, _this$control2;
    if (!this.activo) return;
    const valor = String((_ev$detail$value = (_ev$detail = ev.detail) === null || _ev$detail === void 0 ? void 0 : _ev$detail.value) !== null && _ev$detail$value !== void 0 ? _ev$detail$value : '');
    const limpio = valor.replace(/\D/g, '');
    if (limpio === valor) return;
    // Ionic actualiza el formulario con este mismo evento: se corrige el valor del
    // evento (por si su listener corre después) y el del control (por si ya corrió).
    if (ev.detail) ev.detail.value = limpio;
    this.el.nativeElement.value = limpio;
    (_this$control = this.control) === null || _this$control === void 0 || (_this$control = _this$control.control) === null || _this$control === void 0 || _this$control.setValue(limpio);
    (_this$control2 = this.control) === null || _this$control2 === void 0 || _this$control2.viewToModelUpdate(limpio);
  }
}
_SoloNumerosDirective = SoloNumerosDirective;
_SoloNumerosDirective.ɵfac = function SoloNumerosDirective_Factory(t) {
  return new (t || _SoloNumerosDirective)(_angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵdirectiveInject"](_angular_core__WEBPACK_IMPORTED_MODULE_0__.ElementRef), _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵdirectiveInject"](_angular_forms__WEBPACK_IMPORTED_MODULE_1__.NgControl, 10));
};
_SoloNumerosDirective.ɵdir = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵdefineDirective"]({
  type: _SoloNumerosDirective,
  selectors: [["", "appSoloNumeros", ""]],
  hostVars: 1,
  hostBindings: function SoloNumerosDirective_HostBindings(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵlistener"]("ionInput", function SoloNumerosDirective_ionInput_HostBindingHandler($event) {
        return ctx.alEscribir($event);
      });
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵattribute"]("inputmode", ctx.modoTeclado);
    }
  },
  inputs: {
    appSoloNumeros: "appSoloNumeros"
  }
});

/***/ })

}]);
//# sourceMappingURL=default-src_app_services_chatwoot_chatwoot_service_ts-src_app_shared_shared_module_ts.js.map