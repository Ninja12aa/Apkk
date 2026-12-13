"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_user_login_login_module_ts"],{

/***/ 61711:
/*!**********************************************************!*\
  !*** ./src/app/pages/user/login/login-routing.module.ts ***!
  \**********************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   LoginPageRoutingModule: () => (/* binding */ LoginPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _login_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./login.page */ 74369);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _LoginPageRoutingModule;




const routes = [{
  path: '',
  component: _login_page__WEBPACK_IMPORTED_MODULE_0__.LoginPage
}, {
  path: 'login-modal',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_user_login_login-modal_login-modal_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./login-modal/login-modal.module */ 89284)).then(m => m.LoginModalPageModule)
}];
class LoginPageRoutingModule {}
_LoginPageRoutingModule = LoginPageRoutingModule;
_LoginPageRoutingModule.ɵfac = function LoginPageRoutingModule_Factory(t) {
  return new (t || _LoginPageRoutingModule)();
};
_LoginPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _LoginPageRoutingModule
});
_LoginPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](LoginPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 57118:
/*!**************************************************!*\
  !*** ./src/app/pages/user/login/login.module.ts ***!
  \**************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   LoginPageModule: () => (/* binding */ LoginPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _login_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./login-routing.module */ 61711);
/* harmony import */ var _login_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./login.page */ 74369);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _LoginPageModule;




// import { RecaptchaModule, RECAPTCHA_LOADER_OPTIONS } from "ng-recaptcha";
class LoginPageModule {}
_LoginPageModule = LoginPageModule;
_LoginPageModule.ɵfac = function LoginPageModule_Factory(t) {
  return new (t || _LoginPageModule)();
};
_LoginPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _LoginPageModule
});
_LoginPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _login_routing_module__WEBPACK_IMPORTED_MODULE_1__.LoginPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](LoginPageModule, {
    declarations: [_login_page__WEBPACK_IMPORTED_MODULE_2__.LoginPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _login_routing_module__WEBPACK_IMPORTED_MODULE_1__.LoginPageRoutingModule]
  });
})();

/***/ }),

/***/ 74369:
/*!************************************************!*\
  !*** ./src/app/pages/user/login/login.page.ts ***!
  \************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   LoginPage: () => (/* binding */ LoginPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var src_app_services_biometric_biometric_service__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/biometric/biometric.service */ 15405);
/* harmony import */ var src_app_services_chatwoot_chatwoot_service__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! src/app/services/chatwoot/chatwoot.service */ 87233);
/* harmony import */ var src_app_services_captcha_captcha_service__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! src/app/services/captcha/captcha.service */ 50981);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var _shared_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! ../../../shared/solo-numeros.directive */ 52548);

var _LoginPage;












const _c0 = ["turnstileIframe"];
function LoginPage_ion_note_17_span_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1, "La cuenta es requerida.");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
}
function LoginPage_ion_note_17_span_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1, "La cuenta debe tener 10 d\u00EDgitos.");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
}
function LoginPage_ion_note_17_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-note", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, LoginPage_ion_note_17_span_1_Template, 2, 0, "span", 30)(2, LoginPage_ion_note_17_span_2_Template, 2, 0, "span", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
    const account_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵreference"](16);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", account_r2.errors == null ? null : account_r2.errors["required"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !(account_r2.errors == null ? null : account_r2.errors["required"]));
  }
}
function LoginPage_ion_note_24_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-note", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1, " El usuario es requerido. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
}
function LoginPage_ion_note_32_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-note", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1, " La contrase\u00F1a es requerida. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
}
function LoginPage_div_37_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "div", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "iframe", 32, 4);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
}
function LoginPage_div_38_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "div", 33)(1, "ion-note", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](2, " No se pudo cargar la validaci\u00F3n de seguridad. Revisa tu conexi\u00F3n. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](3, "ion-button", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function LoginPage_div_38_Template_ion_button_click_3_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r3);
      const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx_r3.reintentar());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](4, "ion-icon", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](5, " Reintentar ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
  }
}
function LoginPage_ion_fab_41_Template(rf, ctx) {
  if (rf & 1) {
    const _r5 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-fab", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function LoginPage_ion_fab_41_Template_ion_fab_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r5);
      const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx_r3.chatwoot.abrirOAvisar());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](1, "ion-fab-button", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](2, "ion-icon", 38);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
  }
}
function LoginPage_ng_template_42_Template(rf, ctx) {
  if (rf & 1) {
    const _r6 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-fab", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function LoginPage_ng_template_42_Template_ion_fab_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r6);
      const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx_r3.whatsappLink());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](1, "ion-fab-button", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](2, "ion-icon", 40);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
  }
}
// import { RecaptchaErrorParameters } from "ng-recaptcha";
// import { ReCaptchaV3Service } from 'ng-recaptcha';
// import { finalize, catchError, take } from 'rxjs/operators';
// import { of } from 'rxjs';
class LoginPage {
  set iframeCaptcha(ref) {
    if (ref) this.captcha.cargar(this, ref.nativeElement, () => this.ngZone.run(() => this.onTurnstileError())).catch(() => undefined);
  }
  // Escuchamos el mensaje que viene desde el iframe
  onMessage(event) {
    if (!this.captcha.aceptarMensaje(this, event)) return;
    // El mensaje viene de un iframe cross-origin: forzamos que el cambio ocurra dentro
    // de la zona de Angular para que el botón se refresque solo (sin depender de que el
    // usuario toque algún campo).
    this.ngZone.run(() => {
      // Verificamos que el mensaje sea nuestro
      if (event.data.type === 'turnstile-token') {
        this.tokenTurnstile = event.data.token;
        this.turnstileReady = true; // habilita el botón: Turnstile cargó y entregó token
        this.turnstileError = false; // limpia cualquier error previo
      }
      if (event.data.type === 'turnstile-error') {
        console.error('Turns token error', event.data.error);
        this.onTurnstileError();
      }
    });
  }
  constructor(navCtrl, authService,
  //public modalCtrl: ModalController,
  loadingCtrl, storage, platform, commonUtils, biometric, ngZone, chatwoot, captcha) {
    this.navCtrl = navCtrl;
    this.authService = authService;
    this.loadingCtrl = loadingCtrl;
    this.storage = storage;
    this.platform = platform;
    this.commonUtils = commonUtils;
    this.biometric = biometric;
    this.ngZone = ngZone;
    this.chatwoot = chatwoot;
    this.captcha = captcha;
    this.userData = {
      uid: '',
      user: '',
      pass: ''
    };
    this.passwordType = 'password';
    this.passwordIcon = 'eye';
    this.biometrico = false;
    this.labelBio = 'biometrico';
    this.tokenTurnstile = null;
    this.statusTurnstile = false;
    this.statusLogin = true;
    this.turnstileReady = false; // true solo cuando el iframe ya entregó un token válido
    this.turnstileError = false; // true cuando el iframe reporta un error de carga
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
      _this.vApplication = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.VERSION;
      // this.keyCaptcha = ENV.RECAPTCHA;
      if (_this.platform.is("capacitor")) yield _this.biometricoActivo();
      _this.disabled = true;
      _this.statusTurnstile = true;
      _this.statusLogin = false;
    })();
  }
  ngOnDestroy() {
    this.captcha.liberar(this);
  }
  resolved(captchaResponse) {
    console.log(`Resolved captcha with response: ${captchaResponse}`);
    captchaResponse ? this.disabled = false : this.disabled = true;
    this.resCaptcha = captchaResponse;
  }
  // onError(errorDetails: RecaptchaErrorParameters): void {
  //   console.log(`reCAPTCHA error encountered; details:`, errorDetails);
  // }
  biometricoActivo() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const isBiometric = yield _this2.biometric.biometricAvailable();
      const existData = yield _this2.storage.get('biometric');
      console.log('existData', existData);
      if (!isBiometric || !existData) _this2.biometrico = false;else {
        _this2.biometrico = true;
        _this2.labelBio = isBiometric;
      }
    })();
  }
  whatsappLink() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const infoApp = yield _this3.authService.getInfoApp();
      if (infoApp) {
        const phone = infoApp.whatsappSupport.replace(/\s+/g, '');
        const url = _this3.application == 'pagolatino' ? "https://wa.me/1" : "https://wa.me/521";
        window.location.href = url + phone + "?text=Hola, necesito ayuda en mi app " + _this3.application;
      }
    })();
  }
  hideShowPassword() {
    this.passwordType = this.passwordType === 'text' ? 'password' : 'text';
    this.passwordIcon = this.passwordIcon === 'eye-off' ? 'eye' : 'eye-off';
  }
  validForm() {
    const invalidForm = this.userData.uid.length != 10 || !this.userData.user || !this.userData.pass;
    const emptyForm = !this.userData.uid && !this.userData.user && !this.userData.pass;
    if (invalidForm || emptyForm) {
      const title = emptyForm ? 'Campos vacíos' : 'Campo inválido';
      let message = '';
      if (emptyForm) message = 'Llena el formulario';else if (this.userData.uid.length != 10) message = 'La cuenta debe tener 10 dígitos';else if (!this.userData.user) message = 'El usuario es requerido';else if (!this.userData.pass) message = 'La contraseña es requerida';
      this.commonUtils.mensajeAlert(title, message);
      return false;
    }
    return true;
  }
  // async validCaptcha(): Promise<boolean> {
  //   return new Promise((resolve) => {
  //     this.recaptchaV3Service.execute('LOGIN').pipe(
  //       take(1),
  //       catchError((error) => {
  //         console.error('Error captcha', error);
  //         return of(null);
  //       }),
  //       finalize(() => console.log('Finalizó captcha'))
  //     ).subscribe((token) => {
  //       if (token) {
  //         console.log('Token generado:', token);
  //         this.resCaptcha = token;
  //         resolve(true);
  //       } else {
  //         console.error('Token no generado. Acción no permitida.');
  //         this.commonUtils.mensajeAlert('Error', 'No se pudo generar el token de seguridad. Por favor, inténtalo de nuevo.');
  //         resolve(false);
  //       }
  //     });
  //   });
  // }
  validateToken() {
    this.statusLogin = true;
    if (!this.tokenTurnstile) {
      this.statusLogin = false;
      this.commonUtils.mensajeAlert('Login invalido', 'Por favor completa la validación');
      return;
    } else {
      this.goToNip(this.tokenTurnstile);
    }
  }
  goToNip(token) {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (!_this4.validForm()) {
        _this4.statusLogin = false;
        return;
      }
      // const resCaptcha = await this.validCaptcha();
      // if (!resCaptcha) return;
      const loading = yield _this4.loadingCtrl.create({
        message: 'Cargando...'
      });
      loading.present();
      const passClean = encodeURIComponent(_this4.userData.pass);
      try {
        const params = {
          uid: _this4.userData.uid,
          user: _this4.userData.user,
          pass: passClean,
          recaptcha: _this4.resCaptcha
        };
        const uri = _this4.commonUtils.buildQueryParams(params);
        const result = yield _this4.authService.postData(uri + '&cf-turnstile=' + token, 'login');
        console.log('result login', result);
        if (!result.validate) {
          loading.dismiss();
          _this4.commonUtils.mensajeAlert('Login invalido', result.message);
          _this4.recargarIframe();
          _this4.statusLogin = false;
        } else {
          yield Promise.all([_this4.storage.set('nipTemp', result.nipTemp), _this4.storage.set('key', result.key)]);
          const res = yield _this4.authService.postData(`key=${result.key}&nip=${result.nipTemp}`, 'loginFast');
          console.log('res loginFast', res);
          const requires2FA = Number(res.data.usuario['2FA_obligatorio']);
          const is2fa = Number(res.data.usuario['2FA']);
          const access2fa = is2fa > 0 || [1, 2].includes(requires2FA);
          const destination = access2fa ? '/two-fa' : '/nip'; // '/two-fa';
          yield Promise.all([_this4.storage.set('cuenta', res.data.cuenta), _this4.storage.set('usuario', res.data.usuario), _this4.storage.set('perfil', res.data.perfil), _this4.storage.set('config', res.data.info), _this4.storage.set('is2fa', is2fa), _this4.storage.set('requires2FA', requires2FA), _this4.storage.set('2FAvalue', res.data.usuario['2FA'])]);
          if (access2fa) {
            yield _this4.storage.set('twoFaAct', true);
          }
          _this4.statusTurnstile = false;
          loading.dismiss();
          _this4.statusLogin = false;
          _this4.navCtrl.navigateRoot(destination, {
            animated: true,
            animationDirection: 'forward',
            queryParams: {
              origin: 'login'
            }
          });
        }
      } catch (error) {
        console.error('error goToNip', error);
        loading.dismiss();
        const message = error.message || 'Error de Logueo<br> Vuelva a Intentarlo';
        _this4.commonUtils.mensajeAlert('Error login', message);
        _this4.recargarIframe();
        _this4.statusLogin = false;
      }
    })();
  }
  validateEmail(data) {
    if (/(.+)@(.+){2,}\.(.+){2,}/.test(data)) return {
      isValid: true,
      message: ''
    };else return {
      isValid: false,
      message: 'Email address is required'
    };
  }
  key(ev) {
    const value = ev.target.value;
    if (value.length == 10) return false;
  }
  validarHuella() {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (!_this5.platform.is("capacitor")) {
        _this5.commonUtils.mensajeAlert('Error:', 'Esta funcionalidad solo está disponible en dispositivos móviles');
        return;
      }
      const credentials = yield _this5.biometric.validateBiometric(_this5.labelBio);
      if (!credentials) return;
      const key = credentials.username;
      const nip = credentials.password;
      yield Promise.all([_this5.storage.set('key', key), _this5.storage.set('nipc', nip), _this5.storage.set('biometric', true)]);
      _this5.authService.loginFastAPP(key, nip, true);
    })();
  }
  goLoginModal(origin) {
    this.statusTurnstile = false;
    if (origin == 'codigo') return;
    this.navCtrl.navigateRoot('/login/login-modal', {
      queryParams: {
        origin
      }
    });
  }
  recargarIframe() {
    this.tokenTurnstile = null;
    this.turnstileReady = false; // el iframe se reinicia: hay que esperar un token nuevo
    this.turnstileError = false; // partimos de un estado limpio en cada intento
    this.statusTurnstile = false;
    setTimeout(() => {
      this.statusTurnstile = true;
    }, 50);
  }
  /** Se invoca cuando el iframe reporta un error de Turnstile: muestra el reintento manual. */
  onTurnstileError() {
    this.turnstileError = true;
  }
  /** El usuario decide reintentar: recarga el iframe (que limpia banderas). */
  reintentar() {
    this.recargarIframe();
  }
}
_LoginPage = LoginPage;
_LoginPage.ɵfac = function LoginPage_Factory(t) {
  return new (t || _LoginPage)(_angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_10__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_10__.Platform), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_4__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](src_app_services_biometric_biometric_service__WEBPACK_IMPORTED_MODULE_5__.BiometricService), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_angular_core__WEBPACK_IMPORTED_MODULE_9__.NgZone), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](src_app_services_chatwoot_chatwoot_service__WEBPACK_IMPORTED_MODULE_6__.ChatwootService), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](src_app_services_captcha_captcha_service__WEBPACK_IMPORTED_MODULE_7__.CaptchaService));
};
_LoginPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdefineComponent"]({
  type: _LoginPage,
  selectors: [["app-login"]],
  viewQuery: function LoginPage_Query(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵviewQuery"](_c0, 5);
    }
    if (rf & 2) {
      let _t;
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵloadQuery"]()) && (ctx.iframeCaptcha = _t.first);
    }
  },
  hostBindings: function LoginPage_HostBindings(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("message", function LoginPage_message_HostBindingHandler($event) {
        return ctx.onMessage($event);
      }, false, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresolveWindow"]);
    }
  },
  decls: 45,
  vars: 14,
  consts: [["account", "ngModel"], ["user", "ngModel"], ["pass", "ngModel"], ["botonWhatsapp", ""], ["turnstileIframe", ""], ["slot", "start"], ["defaultHref", "/home", "text", ""], [1, "ion-text-center"], [1, "ion-text-center", "margin-sm"], ["size", "12"], ["id", "login-form4", 1, "was-validated", "needs-validation", 3, "ngSubmit"], ["id", "login-input8", 1, "text-{modifier}", "nobg"], ["position", "stacked"], ["name", "call-outline", "item-left", ""], ["placeholder", "N\u00FAmero Celular", "aria-label", "N\u00FAmero Celular", "text-center", "", "required", "", "type", "tel", "appSoloNumeros", "", "clearInput", "", "maxlength", "10", "minlength", "10", "name", "account", 1, "inputC", "form-control", "inputs", 3, "keypress", "ngModelChange", "maxlength", "ngModel"], ["color", "danger", "class", "u-field-error", "aria-live", "polite", 4, "ngIf"], ["id", "login-input10", 1, "text-{modifier}", "nobg"], ["name", "person-outline", "item-left", ""], ["required", "", "type", "text", "placeholder", "Usuario", "aria-label", "Usuario", "name", "username", 1, "inputs", 3, "ngModelChange", "ngModel"], ["id", "login-input11", 1, "text-{modifier}", "nobg"], ["name", "lock-closed-outline", "item-left", ""], ["required", "", "placeholder", "Contrase\u00F1a", "aria-label", "Contrase\u00F1a", "name", "password", "clearOnEdit", "false", 1, "inputs", 3, "ngModelChange", "type", "ngModel"], ["item-end", "", "slot", "end", "role", "button", "tabindex", "0", "aria-label", "Mostrar u ocultar contrase\u00F1a", 1, "passwordIcon", 3, "click", "name"], [1, "ion-text-right", "fs-13", "me-4"], ["role", "button", "tabindex", "0", 1, "u-enlace-accion", 3, "click"], ["class", "captcha-wrapper p-2", 4, "ngIf"], ["class", "ion-text-center p-2", 4, "ngIf"], ["type", "submit", "size", "large", "expand", "block", 1, "round", "ion", "ion-margin-bottom", "pt-2", 3, "disabled"], ["slot", "fixed", "vertical", "bottom", "horizontal", "end", 3, "click", 4, "ngIf", "ngIfElse"], ["color", "danger", "aria-live", "polite", 1, "u-field-error"], [4, "ngIf"], [1, "captcha-wrapper", "p-2"], ["name", "captcha-login", "allowtransparency", "true", 1, "u-turnstile"], [1, "ion-text-center", "p-2"], ["fill", "outline", "size", "small", 1, "mt-2", 3, "click"], ["name", "refresh-outline", "slot", "start"], ["slot", "fixed", "vertical", "bottom", "horizontal", "end", 3, "click"], ["color", "primary", "aria-label", "Abrir el chat de soporte"], ["name", "chatbubbles-outline"], ["color", "success", "aria-label", "Contactar por WhatsApp"], ["name", "logo-whatsapp"]],
  template: function LoginPage_Template(rf, ctx) {
    if (rf & 1) {
      const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵgetCurrentView"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar")(2, "ion-buttons", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](3, "ion-back-button", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](4, "ion-title", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](5, "Iniciar sesi\u00F3n");
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](6, "ion-content")(7, "ion-grid", 8)(8, "ion-row")(9, "ion-col", 9)(10, "form", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("ngSubmit", function LoginPage_Template_form_ngSubmit_10_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx.validateToken());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](11, "ion-item", 11)(12, "ion-label", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](13, "ion-icon", 13);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](14, " Escribe tu n\u00FAmero de cuenta ");
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](15, "ion-input", 14, 0);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("keypress", function LoginPage_Template_ion_input_keypress_15_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx.key($event));
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtwoWayListener"]("ngModelChange", function LoginPage_Template_ion_input_ngModelChange_15_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r1);
        _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtwoWayBindingSet"](ctx.userData.uid, $event) || (ctx.userData.uid = $event);
        return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"]($event);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](17, LoginPage_ion_note_17_Template, 3, 2, "ion-note", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](18, "ion-item", 16)(19, "ion-label", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](20, "ion-icon", 17);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](21, " Escribe tu nombre de usuario ");
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](22, "ion-input", 18, 1);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtwoWayListener"]("ngModelChange", function LoginPage_Template_ion_input_ngModelChange_22_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r1);
        _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtwoWayBindingSet"](ctx.userData.user, $event) || (ctx.userData.user = $event);
        return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"]($event);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](24, LoginPage_ion_note_24_Template, 2, 0, "ion-note", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](25, "ion-item", 19)(26, "ion-label", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](27, "ion-icon", 20);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](28, " Escribe tu contrase\u00F1a ");
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](29, "ion-input", 21, 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtwoWayListener"]("ngModelChange", function LoginPage_Template_ion_input_ngModelChange_29_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r1);
        _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtwoWayBindingSet"](ctx.userData.pass, $event) || (ctx.userData.pass = $event);
        return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"]($event);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](31, "ion-icon", 22);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function LoginPage_Template_ion_icon_click_31_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx.hideShowPassword());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](32, LoginPage_ion_note_32_Template, 2, 0, "ion-note", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](33, "p", 23)(34, "a", 24);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function LoginPage_Template_a_click_34_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx.goLoginModal("recuperar"));
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](35, "u");
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](36, "\u00BFOlvidaste tu contrase\u00F1a?");
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](37, LoginPage_div_37_Template, 3, 0, "div", 25)(38, LoginPage_div_38_Template, 6, 0, "div", 26);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](39, "ion-button", 27);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](40, " Iniciar sesi\u00F3n ");
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()()()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](41, LoginPage_ion_fab_41_Template, 3, 0, "ion-fab", 28)(42, LoginPage_ng_template_42_Template, 3, 0, "ng-template", null, 3, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplateRefExtractor"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](44, "ion-footer");
    }
    if (rf & 2) {
      const account_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵreference"](16);
      const user_r7 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵreference"](23);
      const pass_r8 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵreference"](30);
      const botonWhatsapp_r9 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵreference"](43);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](15);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("maxlength", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtwoWayProperty"]("ngModel", ctx.userData.uid);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", account_r2.invalid && (account_r2.dirty || account_r2.touched));
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtwoWayProperty"]("ngModel", ctx.userData.user);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", user_r7.invalid && (user_r7.dirty || user_r7.touched));
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("type", ctx.passwordType);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtwoWayProperty"]("ngModel", ctx.userData.pass);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("name", ctx.passwordIcon);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", pass_r8.invalid && (pass_r8.dirty || pass_r8.touched));
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx.statusTurnstile);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx.turnstileError);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("disabled", ctx.statusLogin || !ctx.turnstileReady);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx.chatwoot.disponible)("ngIfElse", botonWhatsapp_r9);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_12__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_13__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_13__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_13__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_13__.RequiredValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_13__.MinLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_13__.MaxLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_13__.NgModel, _angular_forms__WEBPACK_IMPORTED_MODULE_13__.NgForm, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonFab, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonFabButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonFooter, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonNote, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonBackButton, _shared_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_8__.SoloNumerosDirective],
  styles: [".custom-captcha-container[_ngcontent-%COMP%] {\n  width: 100%;\n  display: flex;\n  justify-content: center;\n  align-items: center;\n  margin-bottom: 1rem;\n}\n\niframe[_ngcontent-%COMP%] {\n  color-scheme: normal; \n\n}\n\n.pantalla-con-iframe[_ngcontent-%COMP%]   ion-content[_ngcontent-%COMP%] {\n  --background: transparent !important;\n  background: transparent !important;\n}\n.pantalla-con-iframe[_ngcontent-%COMP%]   iframe[_ngcontent-%COMP%] {\n  background-color: transparent !important;\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvcGFnZXMvdXNlci9sb2dpbi9sb2dpbi5wYWdlLnNjc3MiXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IkFBQUE7RUFDRSxXQUFBO0VBQ0EsYUFBQTtFQUNBLHVCQUFBO0VBQ0EsbUJBQUE7RUFDQSxtQkFBQTtBQUNGOztBQUNBO0VBQ0Usb0JBQUEsRUFBQSwwREFBQTtBQUVGOztBQUVFO0VBQ0Usb0NBQUE7RUFDQSxrQ0FBQTtBQUNKO0FBRUU7RUFDRSx3Q0FBQTtBQUFKIiwic291cmNlc0NvbnRlbnQiOlsiLmN1c3RvbS1jYXB0Y2hhLWNvbnRhaW5lciB7XG4gIHdpZHRoOiAxMDAlO1xuICBkaXNwbGF5OiBmbGV4O1xuICBqdXN0aWZ5LWNvbnRlbnQ6IGNlbnRlcjtcbiAgYWxpZ24taXRlbXM6IGNlbnRlcjtcbiAgbWFyZ2luLWJvdHRvbTogMXJlbTtcbn1cbmlmcmFtZSB7XG4gIGNvbG9yLXNjaGVtZTogbm9ybWFsOyAvKiBFdml0YSBxdWUgZWwgbmF2ZWdhZG9yIGZ1ZXJjZSBmb25kb3MgYmxhbmNvcyBvIG5lZ3JvcyAqL1xufVxuXG4ucGFudGFsbGEtY29uLWlmcmFtZSB7XG4gIGlvbi1jb250ZW50IHtcbiAgICAtLWJhY2tncm91bmQ6IHRyYW5zcGFyZW50ICFpbXBvcnRhbnQ7XG4gICAgYmFja2dyb3VuZDogdHJhbnNwYXJlbnQgIWltcG9ydGFudDtcbiAgfVxuICBcbiAgaWZyYW1lIHtcbiAgICBiYWNrZ3JvdW5kLWNvbG9yOiB0cmFuc3BhcmVudCAhaW1wb3J0YW50O1xuICB9XG59Il0sInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ })

}]);
//# sourceMappingURL=src_app_pages_user_login_login_module_ts.js.map