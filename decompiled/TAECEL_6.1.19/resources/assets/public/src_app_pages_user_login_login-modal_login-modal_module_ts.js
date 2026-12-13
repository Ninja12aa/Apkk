"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_user_login_login-modal_login-modal_module_ts"],{

/***/ 8989:
/*!****************************************************************************!*\
  !*** ./src/app/pages/user/login/login-modal/login-modal-routing.module.ts ***!
  \****************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   LoginModalPageRoutingModule: () => (/* binding */ LoginModalPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _login_modal_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./login-modal.page */ 55247);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _LoginModalPageRoutingModule;




const routes = [{
  path: '',
  component: _login_modal_page__WEBPACK_IMPORTED_MODULE_0__.LoginModalPage
}];
class LoginModalPageRoutingModule {}
_LoginModalPageRoutingModule = LoginModalPageRoutingModule;
_LoginModalPageRoutingModule.ɵfac = function LoginModalPageRoutingModule_Factory(t) {
  return new (t || _LoginModalPageRoutingModule)();
};
_LoginModalPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _LoginModalPageRoutingModule
});
_LoginModalPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](LoginModalPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 89284:
/*!********************************************************************!*\
  !*** ./src/app/pages/user/login/login-modal/login-modal.module.ts ***!
  \********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   LoginModalPageModule: () => (/* binding */ LoginModalPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../../shared/shared.module */ 93887);
/* harmony import */ var _login_modal_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./login-modal-routing.module */ 8989);
/* harmony import */ var _login_modal_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./login-modal.page */ 55247);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _LoginModalPageModule;




class LoginModalPageModule {}
_LoginModalPageModule = LoginModalPageModule;
_LoginModalPageModule.ɵfac = function LoginModalPageModule_Factory(t) {
  return new (t || _LoginModalPageModule)();
};
_LoginModalPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _LoginModalPageModule
});
_LoginModalPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _login_modal_routing_module__WEBPACK_IMPORTED_MODULE_1__.LoginModalPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](LoginModalPageModule, {
    declarations: [_login_modal_page__WEBPACK_IMPORTED_MODULE_2__.LoginModalPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _login_modal_routing_module__WEBPACK_IMPORTED_MODULE_1__.LoginModalPageRoutingModule]
  });
})();

/***/ }),

/***/ 55247:
/*!******************************************************************!*\
  !*** ./src/app/pages/user/login/login-modal/login-modal.page.ts ***!
  \******************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   LoginModalPage: () => (/* binding */ LoginModalPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var src_app_services_captcha_captcha_service__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/captcha/captcha.service */ 50981);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _shared_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! ../../../../shared/solo-numeros.directive */ 52548);

var _LoginModalPage;










const _c0 = ["turnstileIframe"];
function LoginModalPage_ion_item_13_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Por favor no dejes este valor en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function LoginModalPage_ion_item_13_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Minimo de 10 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function LoginModalPage_ion_item_13_div_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Solo numeros, sin espacios en blanco. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function LoginModalPage_ion_item_13_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-item", 7);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, LoginModalPage_ion_item_13_div_1_Template, 2, 0, "div", 18)(2, LoginModalPage_ion_item_13_div_2_Template, 2, 0, "div", 18)(3, LoginModalPage_ion_item_13_div_3_Template, 2, 0, "div", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("account").hasError("required") && ctx_r0.cambiarform.get("account").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("account").hasError("minlength") && ctx_r0.cambiarform.get("account").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("account").hasError("pattern") && ctx_r0.cambiarform.get("account").touched);
  }
}
function LoginModalPage_div_14_ion_item_6_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Por favor no dejes este valor en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function LoginModalPage_div_14_ion_item_6_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Por favor escribe un correo valido ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function LoginModalPage_div_14_ion_item_6_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-item", 7);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, LoginModalPage_div_14_ion_item_6_div_1_Template, 2, 0, "div", 18)(2, LoginModalPage_div_14_ion_item_6_div_2_Template, 2, 0, "div", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("mailto").hasError("required") && ctx_r0.cambiarform.get("mailto").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("mailto").hasError("pattern") && ctx_r0.cambiarform.get("mailto").touched);
  }
}
function LoginModalPage_div_14_Template(rf, ctx) {
  if (rf & 1) {
    const _r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div")(1, "ion-item", 7)(2, "ion-label", 8);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](3, "ion-icon", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](4, " Escribe tu correo electr\u00F3nico ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](5, "ion-input", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ionInput", function LoginModalPage_div_14_Template_ion_input_ionInput_5_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r2);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r0.limpiarEspaciosCorreo($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](6, LoginModalPage_div_14_ion_item_6_Template, 3, 2, "ion-item", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", (ctx_r0.cambiarform.get("mailto").hasError("pattern") || ctx_r0.cambiarform.get("mailto").hasError("required")) && ctx_r0.cambiarform.get("mailto").touched);
  }
}
function LoginModalPage_div_15_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 22)(1, "p", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](2, "Medio de recuperaci\u00F3n");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](3, "ion-item", 24)(4, "ion-select", 25)(5, "ion-select-option", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](6, "Email");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](7, "ion-select-option", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](8, "Tel\u00E9fono");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()();
  }
}
function LoginModalPage_div_16_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](1, "iframe", 29, 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function LoginModalPage_div_17_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 30)(1, "ion-note", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](2, " No se pudo cargar la validaci\u00F3n de seguridad. Revisa tu conexi\u00F3n. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](3, "ion-button", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function LoginModalPage_div_17_Template_ion_button_click_3_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r3);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r0.reintentar());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](4, "ion-icon", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](5, " Reintentar validaci\u00F3n ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
}
class LoginModalPage {
  set iframeCaptcha(ref) {
    if (ref) this.captcha.cargar(this, ref.nativeElement, () => this.ngZone.run(() => this.onTurnstileError())).catch(() => undefined);
  }
  onMessage(event) {
    if (!this.captcha.aceptarMensaje(this, event)) return;
    // El mensaje viene de un iframe cross-origin: forzamos que el cambio ocurra dentro
    // de la zona de Angular para que el botón se refresque solo.
    this.ngZone.run(() => {
      if (event.data.type === 'turnstile-token') {
        this.tokenTurnstile = event.data.token;
        this.turnstileReady = true; // habilita el botón: Turnstile entregó token
        this.turnstileError = false; // limpia cualquier error previo
      }
      if (event.data.type === 'turnstile-error') {
        console.error('Turns token error', event.data.error);
        this.onTurnstileError();
      }
    });
  }
  constructor(navCtrl, authService, loadingCtrl, commonUtils, ngZone, captcha) {
    this.navCtrl = navCtrl;
    this.authService = authService;
    this.loadingCtrl = loadingCtrl;
    this.commonUtils = commonUtils;
    this.ngZone = ngZone;
    this.captcha = captcha;
    this.title = 'Recuperar contraseña';
    this.tokenTurnstile = null;
    this.statusTurnstile = false;
    this.hideForm = true;
    this.turnstileReady = false; // true solo cuando el iframe ya entregó un token válido
    this.turnstileError = false; // true cuando el iframe reporta un error de carga
    this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
    this.via = this.application == "taecel" ? "1" : "2";
  }
  validateToken() {
    this.hideForm = true;
    if (!this.tokenTurnstile) {
      this.commonUtils.mensajeAlert('Captcha invalido', 'Por favor completa la validación');
      this.hideForm = false;
      return;
    } else {
      this.getCode(this.tokenTurnstile);
    }
  }
  getCode(token) {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const {
        account,
        mailto,
        medio
      } = _this.cambiarform.value;
      const loading = yield _this.loadingCtrl.create({
        message: 'Validando información...'
      });
      const params = `via=${_this.via}&uid=${account}&mail=${mailto}&medio=${medio}&cf-turnstile=${token}`;
      try {
        loading.present();
        const response = yield _this.authService.postData(params, 'forgotPassword');
        if (response.success == false) {
          _this.recargarIframe();
          _this.commonUtils.mensajeAlert('Ups... ocurrio un error', `Error: ${response.error} - ${response.message}`);
          loading.dismiss();
          _this.hideForm = false;
        } else {
          if (medio == 'tel') _this.commonUtils.mensajeAlert('Correcto', 'En breve recibiras un sms con los datos para recuperar tu cuenta.', '/login');else _this.commonUtils.mensajeAlert('Correcto', 'En breve recibiras un correo con los datos para recuperar tu cuenta.', '/login');
          loading.dismiss();
          _this.hideForm = false;
          _this.recargarIframe();
        }
      } catch (error) {
        _this.recargarIframe();
        console.error('Error en getCode', error);
        loading.dismiss();
        _this.hideForm = false;
        const message = error.error || 'Error en el servidor, intente mas tarde';
        _this.commonUtils.mensajeAlert('Ups... ocurrio un error', message, '/login');
      }
    })();
  }
  ngOnInit() {
    this.params = 'recuperar';
    this.title = 'Recuperar contraseña';
    const onlynumbers = /^\S[0-9]*$/i;
    this.cambiarform = new _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormGroup({
      account: new _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.minLength(10), _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.pattern(onlynumbers)]),
      mailto: new _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.pattern(this.commonUtils.EMAILPATTERN)]),
      medio: new _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required])
    });
    this.statusTurnstile = true;
    this.hideForm = false;
  }
  ngOnDestroy() {
    this.captcha.liberar(this);
  }
  dismiss() {
    this.navCtrl.pop();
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
  /** Quita espacios en blanco del correo en cada tecleo, no solo al enviar. */
  limpiarEspaciosCorreo(event) {
    var _event$detail$value, _event$detail, _this$cambiarform$get;
    const valor = (_event$detail$value = event === null || event === void 0 || (_event$detail = event.detail) === null || _event$detail === void 0 ? void 0 : _event$detail.value) !== null && _event$detail$value !== void 0 ? _event$detail$value : '';
    const sinEspacios = valor.replace(/\s+/g, '');
    if (sinEspacios !== valor) (_this$cambiarform$get = this.cambiarform.get('mailto')) === null || _this$cambiarform$get === void 0 || _this$cambiarform$get.setValue(sinEspacios);
  }
  validarStatus() {
    if (this.hideForm == false) {
      return this.cambiarform.invalid;
    } else return true;
  }
}
_LoginModalPage = LoginModalPage;
_LoginModalPage.ɵfac = function LoginModalPage_Factory(t) {
  return new (t || _LoginModalPage)(_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_3__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_angular_core__WEBPACK_IMPORTED_MODULE_6__.NgZone), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_captcha_captcha_service__WEBPACK_IMPORTED_MODULE_4__.CaptchaService));
};
_LoginModalPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdefineComponent"]({
  type: _LoginModalPage,
  selectors: [["app-login-modal"]],
  viewQuery: function LoginModalPage_Query(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵviewQuery"](_c0, 5);
    }
    if (rf & 2) {
      let _t;
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵloadQuery"]()) && (ctx.iframeCaptcha = _t.first);
    }
  },
  hostBindings: function LoginModalPage_HostBindings(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("message", function LoginModalPage_message_HostBindingHandler($event) {
        return ctx.onMessage($event);
      }, false, _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresolveWindow"]);
    }
  },
  decls: 22,
  vars: 12,
  consts: [["turnstileIframe", ""], ["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "/home", "text", ""], [1, "ion-text-md-center"], [1, "pt-home"], [1, "form_repass", "position2", "pt-2", "margin-sm", 3, "ngSubmit", "formGroup"], [1, "nobg"], ["position", "stacked"], ["name", "call-outline"], ["required", "", "type", "tel", "appSoloNumeros", "", "clearInput", "", "formControlName", "account", "name", "account", "maxlength", "10", "aria-label", "Escribe tu celular", 1, "inputC", "inputs"], ["class", "nobg", 4, "ngIf"], [4, "ngIf"], ["class", "drawer-content dragstyles pt-2", 4, "ngIf"], ["class", "pt-2 ion-text-center", 4, "ngIf"], ["class", "ion-text-center p-2", 4, "ngIf"], ["size", "12", 1, "ion-text-center"], ["size", "large", "expand", "block", "type", "submit", 3, "ngClass", "disabled"], ["class", "error", 4, "ngIf"], [1, "error"], ["name", "mail-outline"], ["required", "", "type", "text", "formControlName", "mailto", "name", "mailto", "aria-label", "Escribe tu correo electr\u00F3nico", 1, "inputs", 3, "ionInput"], [1, "drawer-content", "dragstyles", "pt-2"], [1, "my-2", "u-text-base-dark"], [1, "preferencescls", "nobg", "u-w-full"], ["formControlName", "medio", "name", "medio", "placeholder", "Elige email o tel\u00E9fono", "aria-label", "Medio de recuperaci\u00F3n", 1, "ion-text-center", "expand-select", "inputs", "u-align-center"], ["value", "email", "text-wrap", ""], ["value", "tel", "text-wrap", ""], [1, "pt-2", "ion-text-center"], ["name", "captcha-recuperar", "allowtransparency", "true", 1, "pt-2", "u-turnstile"], [1, "ion-text-center", "p-2"], ["color", "danger", "aria-live", "polite", 1, "u-field-error"], ["fill", "outline", "size", "small", 1, "mt-2", 3, "click"], ["name", "refresh-outline", "slot", "start"]],
  template: function LoginModalPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 1)(2, "ion-buttons", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](3, "ion-back-button", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](4, "ion-title", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](6, "ion-content", 5)(7, "form", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ngSubmit", function LoginModalPage_Template_form_ngSubmit_7_listener() {
        return ctx.validateToken();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](8, "ion-item", 7)(9, "ion-label", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](10, "ion-icon", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](11, " Escribe tu celular ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](12, "ion-input", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](13, LoginModalPage_ion_item_13_Template, 4, 3, "ion-item", 11)(14, LoginModalPage_div_14_Template, 7, 1, "div", 12)(15, LoginModalPage_div_15_Template, 9, 0, "div", 13)(16, LoginModalPage_div_16_Template, 3, 0, "div", 14)(17, LoginModalPage_div_17_Template, 6, 0, "div", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](18, "ion-col", 16)(19, "ion-button", 17)(20, "strong");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](21);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](ctx.title);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵclassMap"]("content-" + ctx.application);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("formGroup", ctx.cambiarform);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", (ctx.cambiarform.get("account").hasError("pattern") || ctx.cambiarform.get("account").hasError("minlength") || ctx.cambiarform.get("account").hasError("required")) && ctx.cambiarform.get("account").touched);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.params == "recuperar");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.params == "recuperar");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.statusTurnstile);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.turnstileError);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngClass", "btnA" + ctx.application)("disabled", ctx.validarStatus() || !ctx.turnstileReady);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](ctx.title);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_10__.NgClass, _angular_common__WEBPACK_IMPORTED_MODULE_10__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_7__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_7__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.RequiredValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.MaxLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonNote, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonSelect, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonSelectOption, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.SelectValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonBackButton, _shared_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_5__.SoloNumerosDirective],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ })

}]);
//# sourceMappingURL=src_app_pages_user_login_login-modal_login-modal_module_ts.js.map