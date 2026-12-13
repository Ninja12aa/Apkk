"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_user_token_token_module_ts"],{

/***/ 69479:
/*!**********************************************************!*\
  !*** ./src/app/pages/user/token/token-routing.module.ts ***!
  \**********************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   TokenPageRoutingModule: () => (/* binding */ TokenPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _token_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./token.page */ 46153);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _TokenPageRoutingModule;




const routes = [{
  path: '',
  component: _token_page__WEBPACK_IMPORTED_MODULE_0__.TokenPage
}];
class TokenPageRoutingModule {}
_TokenPageRoutingModule = TokenPageRoutingModule;
_TokenPageRoutingModule.ɵfac = function TokenPageRoutingModule_Factory(t) {
  return new (t || _TokenPageRoutingModule)();
};
_TokenPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _TokenPageRoutingModule
});
_TokenPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](TokenPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 72022:
/*!**************************************************!*\
  !*** ./src/app/pages/user/token/token.module.ts ***!
  \**************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   TokenPageModule: () => (/* binding */ TokenPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _token_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./token-routing.module */ 69479);
/* harmony import */ var _token_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./token.page */ 46153);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _TokenPageModule;




class TokenPageModule {}
_TokenPageModule = TokenPageModule;
_TokenPageModule.ɵfac = function TokenPageModule_Factory(t) {
  return new (t || _TokenPageModule)();
};
_TokenPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _TokenPageModule
});
_TokenPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _token_routing_module__WEBPACK_IMPORTED_MODULE_1__.TokenPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](TokenPageModule, {
    declarations: [_token_page__WEBPACK_IMPORTED_MODULE_2__.TokenPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _token_routing_module__WEBPACK_IMPORTED_MODULE_1__.TokenPageRoutingModule]
  });
})();

/***/ }),

/***/ 46153:
/*!************************************************!*\
  !*** ./src/app/pages/user/token/token.page.ts ***!
  \************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   TokenPage: () => (/* binding */ TokenPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var ts_md5__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ts-md5 */ 96466);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var _capacitor_splash_screen__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @capacitor/splash-screen */ 7661);
/* harmony import */ var src_app_services_utils_StorageKeys__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/utils/StorageKeys */ 20548);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_14__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var src_app_services_chatwoot_chatwoot_service__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! src/app/services/chatwoot/chatwoot.service */ 87233);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_15__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _shared_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! ../../../shared/solo-numeros.directive */ 52548);

var _TokenPage;















const _c0 = ["code1"];
const _c1 = ["code2"];
const _c2 = ["code3"];
const _c3 = ["code4"];
const _c4 = ["code5"];
const _c5 = ["code1", "code2", "code3", "code4", "code5"];
function TokenPage_ion_item_19_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "ion-item")(1, "ion-label", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](2, "N\u00FAmero de celular");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](3, "ion-input", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
}
class TokenPage {
  constructor(navCtrl, alertCtrl, authService, loadingCtrl, storage, menuCtrl, commonUtils, platform, route, chatwoot) {
    this.navCtrl = navCtrl;
    this.alertCtrl = alertCtrl;
    this.authService = authService;
    this.loadingCtrl = loadingCtrl;
    this.storage = storage;
    this.menuCtrl = menuCtrl;
    this.commonUtils = commonUtils;
    this.platform = platform;
    this.route = route;
    this.chatwoot = chatwoot;
    this.inputPhone = false;
    this.btnAction = 'Activa tu cuenta';
  }
  ionViewDidEnter() {
    _capacitor_splash_screen__WEBPACK_IMPORTED_MODULE_3__.SplashScreen.hide({
      fadeOutDuration: 1000
    });
  }
  goToNip() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this.disabled) return;
      _this.disabled = true;
      yield _this.activeAccount();
    })();
  }
  activeAccount() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const {
        code1,
        code2,
        code3,
        code4,
        code5
      } = _this2.codefilled.value;
      const params = `${code1}${code2}${code3}${code4}${code5}`;
      const loading = yield _this2.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        loading.present();
        const val = yield _this2.storage.get('key');
        const hash = ts_md5__WEBPACK_IMPORTED_MODULE_2__.Md5.hashStr(params).toString();
        const {
          telefono
        } = _this2.codefilled.value;
        const uri = _this2.inputPhone ? `codigo_activacion=${hash}&telefono=${telefono}` : `codigo_activacion=${hash}&key=${val}`;
        const result = yield _this2.authService.postData(uri, 'checkCode');
        loading.dismiss();
        console.log("CHECK CODE", result);
        if (!result.validate) {
          _this2.commonUtils.mensajeAlert(result.title, result.message);
          _this2.disabled = false;
        } else {
          yield _this2.storage.set('userRegistro', result.datos);
          _this2.userDataConfirmar = result.datos;
          _this2.storage.set('registroTutorial', 0), yield _this2.storage.remove('codeAct');
          // sign_up (Google Analytics) y CompleteRegistration (Meta) los manda el servidor al validar el
          // codigo (ConversionesMarketing): mandarlos tambien aqui los contaria dos veces.
          if (_this2.inputPhone) _this2.commonUtils.mensajeAlert(result.title, result.message, '/login');else _this2.navCtrl.navigateRoot('/nip', {
            animated: true,
            animationDirection: 'forward'
          });
        }
      } catch (error) {
        console.error("error goToNip", error);
        loading.dismiss();
        const message = error['message'] || 'Error al Confirmar Código<br>Intentalo de nuevo';
        _this2.commonUtils.mensajeAlert('Error', message);
        _this2.disabled = false;
      }
    })();
  }
  creaOtraCuenta() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const alert = yield _this3.alertCtrl.create({
        header: 'Salir de la verificación',
        message: '¿Seguro que quieres salir? Se borrarán de este equipo los datos de tu registro.',
        buttons: [{
          text: 'Cancelar',
          role: 'cancel'
        }, {
          text: 'Salir y borrar',
          role: 'destructive',
          handler: function () {
            var _ref = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
              yield _this3.storage.clear();
              _this3.navCtrl.navigateForward('/home', {
                animated: true,
                animationDirection: 'forward'
              });
            });
            return function handler() {
              return _ref.apply(this, arguments);
            };
          }()
        }]
      });
      alert.present();
    })();
  }
  /** Botones «Abrir chat»: chat de soporte (Chatwoot); la marca sin chat (PagoLatino) sigue con WhatsApp. */
  gotohref() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this4.chatwoot.disponible) {
        _this4.chatwoot.abrirOAvisar();
        return;
      }
      if (!_this4.whatsappSupport) yield _this4.cargarContacto();
      if (!_this4.whatsappSupport) return _this4.avisarSinContacto();
      const lada = _this4.application == 'pagolatino' ? "1" : "52";
      const message = 'Hola, necesito ayuda para acceder por codigo con mi cuenta en ' + _this4.application;
      window.location.href = `https://wa.me/${lada}${_this4.whatsappSupport}/?text=${message}`;
    })();
  }
  callCenter() {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (!_this5.telefono) yield _this5.cargarContacto();
      if (!_this5.telefono) return _this5.avisarSinContacto();
      window.location.href = "tel://" + _this5.telefono.replace(/\s+/g, '');
    })();
  }
  cargarContacto() {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        const infoApp = yield _this6.authService.getInfoApp();
        if (infoApp) {
          _this6.whatsappSupport = infoApp.whatsappSupport.replace(/\s+/g, '');
          _this6.telefono = infoApp.telefono.replace(/\s+/g, '');
        }
      } catch (error) {
        console.error('error getInfoApp', error);
      }
    })();
  }
  avisarSinContacto() {
    this.commonUtils.mensajeAlert('Sin conexión', 'No se pudo cargar el contacto de soporte. Revisa tu conexión e intenta de nuevo.');
  }
  ngOnInit() {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this7.menuCtrl.swipeGesture(false);
      _this7.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
      const validCode = [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.pattern(_this7.commonUtils.nonWhitespaceRegExp)];
      _this7.codefilled = new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormGroup({
        code1: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl('', validCode),
        code2: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl('', validCode),
        code3: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl('', validCode),
        code4: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl('', validCode),
        code5: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl('', validCode)
      });
      yield Promise.all([_this7.storage.remove(src_app_services_utils_StorageKeys__WEBPACK_IMPORTED_MODULE_4__.storageKeys.TOKEN.ACT_TOKEN), _this7.storage.remove(src_app_services_utils_StorageKeys__WEBPACK_IMPORTED_MODULE_4__.storageKeys.TOKEN.TELEFONO), _this7.storage.remove(src_app_services_utils_StorageKeys__WEBPACK_IMPORTED_MODULE_4__.storageKeys.TOKEN.INTENTOS), _this7.storage.remove(src_app_services_utils_StorageKeys__WEBPACK_IMPORTED_MODULE_4__.storageKeys.TOKEN.TIME)]);
      yield _this7.cargarContacto();
      const params = _this7.route.snapshot.queryParams;
      _this7.origin = params.origin;
      if (params.origin === 'home') {
        _this7.inputPhone = true;
        const validatorPhone = [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.pattern(_this7.commonUtils.patternPhone), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.minLength(10), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.maxLength(10)];
        _this7.codefilled.addControl('telefono', new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl('', validatorPhone));
      } else if (params.origin === 'signup') {
        _this7.celUser = params.telefono;
      }
    })();
  }
  pasteToken(event) {
    event.preventDefault();
    const pasteData = event.clipboardData.getData('text/plain').trim();
    if (pasteData.length === 5 && /^\d+$/.test(pasteData)) {
      this.inputs.forEach((input, index) => {
        input.nativeElement.value = pasteData[index];
        input.nativeElement.dispatchEvent(new Event('input'));
      });
      this.inputs.last.nativeElement.focus();
    }
  }
  nextdigit(ev) {
    const input = ev.target;
    const name = input.name;
    const value = input.value;
    const inputNames = ['code1', 'code2', 'code3', 'code4', 'code5'];
    const currentIndex = inputNames.indexOf(name);
    if (value.length === 1) {
      if (currentIndex >= 0 && currentIndex < inputNames.length - 1) this.focusInput(currentIndex + 2);
    } else if (value.length === 0 && currentIndex > 0) this.focusInput(currentIndex);
  }
  focusInput(inputValue) {
    const inputName = `focusinput${inputValue}`;
    const input = this[inputName];
    if (input && input.nativeElement) input.nativeElement.focus();
  }
}
_TokenPage = TokenPage;
_TokenPage.ɵfac = function TokenPage_Factory(t) {
  return new (t || _TokenPage)(_angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_12__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_13__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_5__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_13__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_6__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_13__.MenuController), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_7__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_12__.Platform), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_angular_router__WEBPACK_IMPORTED_MODULE_14__.ActivatedRoute), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](src_app_services_chatwoot_chatwoot_service__WEBPACK_IMPORTED_MODULE_8__.ChatwootService));
};
_TokenPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdefineComponent"]({
  type: _TokenPage,
  selectors: [["app-token"]],
  viewQuery: function TokenPage_Query(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵviewQuery"](_c0, 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵviewQuery"](_c1, 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵviewQuery"](_c2, 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵviewQuery"](_c3, 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵviewQuery"](_c4, 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵviewQuery"](_c5, 5);
    }
    if (rf & 2) {
      let _t;
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵloadQuery"]()) && (ctx.focusinput1 = _t.first);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵloadQuery"]()) && (ctx.focusinput2 = _t.first);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵloadQuery"]()) && (ctx.focusinput3 = _t.first);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵloadQuery"]()) && (ctx.focusinput4 = _t.first);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵloadQuery"]()) && (ctx.focusinput5 = _t.first);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵloadQuery"]()) && (ctx.inputs = _t);
    }
  },
  decls: 57,
  vars: 7,
  consts: [["code1", ""], ["code2", ""], ["code3", ""], ["code4", ""], ["code5", ""], ["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["aria-label", "Regresar", 3, "click"], ["slot", "icon-only", "name", "chevron-back-outline"], [1, "ion-text-center"], ["id", "page5", 1, "pt-home"], ["fixed", "", "size", "12", "sizeMd", "6"], ["size", "12"], ["id", "token-heading6", 1, "nobg", "ion-text-center", 3, "ngClass"], [1, "form_signup", "margin-sm", "ion-text-center", 3, "ngSubmit", "formGroup"], [4, "ngIf"], [1, "nobg"], [1, "fieldset"], [1, "box"], ["name", "code1", "aria-label", "D\u00EDgito 1 del c\u00F3digo", "formControlName", "code1", "autocomplete", "off", "type", "tel", "placeholder", "\u2022", "maxlength", "1", 1, "field", 3, "paste", "keyup"], ["name", "code2", "aria-label", "D\u00EDgito 2 del c\u00F3digo", "formControlName", "code2", "autocomplete", "off", "type", "tel", "placeholder", "\u2022", "maxlength", "1", 1, "field", 3, "paste", "keyup"], ["name", "code3", "aria-label", "D\u00EDgito 3 del c\u00F3digo", "formControlName", "code3", "autocomplete", "off", "type", "tel", "placeholder", "\u2022", "maxlength", "1", 1, "field", 3, "paste", "keyup"], ["name", "code4", "aria-label", "D\u00EDgito 4 del c\u00F3digo", "formControlName", "code4", "autocomplete", "off", "type", "tel", "placeholder", "\u2022", "maxlength", "1", 1, "field", 3, "paste", "keyup"], ["name", "code5", "aria-label", "D\u00EDgito 5 del c\u00F3digo", "formControlName", "code5", "autocomplete", "off", "type", "tel", "placeholder", "\u2022", "maxlength", "1", 1, "field", 3, "paste", "keyup"], ["type", "submit", "id", "token-button11", "expand", "block", 3, "disabled"], ["size", "12", 1, "name", "pt-3", "ion-text-center"], ["name", "bulb", 1, "iconclassInfo"], ["text-wrap", "", 1, "textstyle"], ["size", "12", 1, "ion-text-center"], ["aria-label", "Llamar", 3, "click", "ngClass"], ["name", "call-outline"], ["aria-label", "Abrir chat", 3, "click"], ["name", "chatbubbles-outline"], ["position", "floating"], ["type", "tel", "appSoloNumeros", "", "maxlength", "10", "formControlName", "telefono", "aria-label", "N\u00FAmero de celular"]],
  template: function TokenPage_Template(rf, ctx) {
    if (rf & 1) {
      const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵgetCurrentView"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 5)(2, "ion-buttons", 6)(3, "ion-button", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function TokenPage_Template_ion_button_click_3_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.creaOtraCuenta());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](4, "ion-icon", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](5, "ion-title", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](6, "Verifica tu cuenta");
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](7, "ion-content", 10)(8, "ion-grid", 11)(9, "ion-row")(10, "ion-col", 12)(11, "div", 9)(12, "p", 13);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](13);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](14, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](15, "ion-row")(16, "ion-col", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](17, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](18, "form", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("ngSubmit", function TokenPage_Template_form_ngSubmit_18_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.goToNip());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](19, TokenPage_ion_item_19_Template, 4, 0, "ion-item", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](20, "ion-item", 16)(21, "ion-label");
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](22, "Codigo:");
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](23, "ion-col", 9)(24, "div", 17)(25, "div", 18)(26, "input", 19, 0);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("paste", function TokenPage_Template_input_paste_26_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.pasteToken($event));
      })("keyup", function TokenPage_Template_input_keyup_26_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.nextdigit($event));
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](28, "div", 18)(29, "input", 20, 1);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("paste", function TokenPage_Template_input_paste_29_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.pasteToken($event));
      })("keyup", function TokenPage_Template_input_keyup_29_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.nextdigit($event));
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](31, "div", 18)(32, "input", 21, 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("paste", function TokenPage_Template_input_paste_32_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.pasteToken($event));
      })("keyup", function TokenPage_Template_input_keyup_32_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.nextdigit($event));
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](34, "div", 18)(35, "input", 22, 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("paste", function TokenPage_Template_input_paste_35_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.pasteToken($event));
      })("keyup", function TokenPage_Template_input_keyup_35_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.nextdigit($event));
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](37, "div", 18)(38, "input", 23, 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("paste", function TokenPage_Template_input_paste_38_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.pasteToken($event));
      })("keyup", function TokenPage_Template_input_keyup_38_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.nextdigit($event));
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](40, "br")(41, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](42, "div", 9)(43, "ion-button", 24);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](44);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](45, "div")(46, "ion-row")(47, "ion-col", 25);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](48, "ion-icon", 26);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](49, "ion-label", 27);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](50, "Si tiene problemas para activar su cuenta contacte a soporte mediante los botones de chat, si ya activo su cuenta regrese e inicie sesi\u00F3n");
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](51, "ion-row")(52, "ion-col", 28)(53, "ion-button", 29);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function TokenPage_Template_ion_button_click_53_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.callCenter());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](54, "ion-icon", 30);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](55, "ion-button", 31);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function TokenPage_Template_ion_button_click_55_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.gotohref());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](56, "ion-icon", 32);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()()()()()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](12);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngClass", "txtA" + ctx.application);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtextInterpolate1"](" Escribe el c\u00F3digo enviado por mensaje SMS a tu n\u00FAmero telef\u00F3nico ", ctx.celUser, " ");
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("formGroup", ctx.codefilled);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx.inputPhone);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](24);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("disabled", ctx.codefilled.invalid || ctx.disabled);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtextInterpolate1"](" ", ctx.btnAction, " ");
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](9);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngClass", ctx.application + "-colorb2");
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_15__.NgClass, _angular_common__WEBPACK_IMPORTED_MODULE_15__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_11__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_11__.DefaultValueAccessor, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.MaxLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.TextValueAccessor, _shared_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_9__.SoloNumerosDirective],
  styles: [".fieldset[_ngcontent-%COMP%] {\n  position: relative;\n  display: grid;\n  grid-auto-flow: column;\n  justify-content: center;\n  column-gap: 12px;\n  border-radius: 6px;\n  overflow: hidden;\n  \n\n  padding: 6px;\n  margin: -6px;\n}\n\n.field[_ngcontent-%COMP%] {\n  position: relative;\n  outline: 0;\n  font-size: 22.21px;\n  line-height: 42px;\n  background-color: transparent;\n  text-align: center;\n}\n\n.fab-color[_ngcontent-%COMP%] {\n  background-color: #f3f3f3;\n}\n\n.box[_ngcontent-%COMP%] {\n  position: relative;\n  display: flex;\n  align-items: center;\n  justify-content: center;\n  height: 48px;\n  width: 48px;\n  border-radius: 10px 10px 10px 10px;\n  box-shadow: 0 0 6px 1px 5px;\n  overflow: hidden;\n}\n\n.box[_ngcontent-%COMP%] {\n  box-shadow: rgba(99, 99, 99, 0.2) 0px 2px 8px 0px;\n  background-color: #f3f3f3;\n}\n\ntextstyle[_ngcontent-%COMP%] {\n  font-size: 13px;\n  color: #5a6273;\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvcGFnZXMvdXNlci90b2tlbi90b2tlbi5wYWdlLnNjc3MiXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IkFBQUE7RUFDSSxrQkFBQTtFQUNBLGFBQUE7RUFDQSxzQkFBQTtFQUNBLHVCQUFBO0VBQ0EsZ0JBQUE7RUFDQSxrQkFBQTtFQUNBLGdCQUFBO0VBQ0EsMkNBQUE7RUFDQSxZQUFBO0VBQ0EsWUFBQTtBQUNKOztBQUNBO0VBQ0ksa0JBQUE7RUFDQSxVQUFBO0VBQ0Esa0JBQUE7RUFDQSxpQkFBQTtFQUNBLDZCQUFBO0VBQ0Esa0JBQUE7QUFFSjs7QUFDRTtFQUNFLHlCQUFBO0FBRUo7O0FBQUU7RUFDRSxrQkFBQTtFQUNBLGFBQUE7RUFDQSxtQkFBQTtFQUNBLHVCQUFBO0VBQ0EsWUFBQTtFQUNBLFdBQUE7RUFDQSxrQ0FBQTtFQUNBLDJCQUFBO0VBQ0EsZ0JBQUE7QUFHSjs7QUFBRTtFQUNFLGlEQUFBO0VBQ0EseUJBQUE7QUFHSjs7QUFERTtFQUNFLGVBQUE7RUFDQSxjQUFBO0FBSUoiLCJzb3VyY2VzQ29udGVudCI6WyIuZmllbGRzZXQge1xuICAgIHBvc2l0aW9uOiByZWxhdGl2ZTtcbiAgICBkaXNwbGF5OiBncmlkO1xuICAgIGdyaWQtYXV0by1mbG93OiBjb2x1bW47XG4gICAganVzdGlmeS1jb250ZW50OiBjZW50ZXI7XG4gICAgY29sdW1uLWdhcDogMTJweDtcbiAgICBib3JkZXItcmFkaXVzOiA2cHg7XG4gICAgb3ZlcmZsb3c6IGhpZGRlbjtcbiAgICAvKiBtYWtlIHNoYWRvd3Mgb2YgaW5uZXIgZWxlbWVudHMgdmlzaWJsZSAqL1xuICAgIHBhZGRpbmc6IDZweDtcbiAgICBtYXJnaW46IC02cHg7XG4gIH1cbi5maWVsZCB7XG4gICAgcG9zaXRpb246IHJlbGF0aXZlOyAgXG4gICAgb3V0bGluZTogMDtcbiAgICBmb250LXNpemU6IDIyLjIxcHg7XG4gICAgbGluZS1oZWlnaHQ6IDQycHg7ICBcbiAgICBiYWNrZ3JvdW5kLWNvbG9yOiB0cmFuc3BhcmVudDtcbiAgICB0ZXh0LWFsaWduOiBjZW50ZXI7XG4gIH1cbiAgXG4gIC5mYWItY29sb3J7XG4gICAgYmFja2dyb3VuZC1jb2xvcjogI2YzZjNmMztcbiAgfVxuICAuYm94IHtcbiAgICBwb3NpdGlvbjogcmVsYXRpdmU7XG4gICAgZGlzcGxheTogZmxleDtcbiAgICBhbGlnbi1pdGVtczogY2VudGVyO1xuICAgIGp1c3RpZnktY29udGVudDogY2VudGVyO1xuICAgIGhlaWdodDogNDhweDtcbiAgICB3aWR0aDogNDhweDtcbiAgICBib3JkZXItcmFkaXVzOiAxMHB4IDEwcHggMTBweCAxMHB4O1xuICAgIGJveC1zaGFkb3c6IDAgMCA2cHggMXB4IDVweDtcbiAgICBvdmVyZmxvdzogaGlkZGVuO1xuICB9XG4gIFxuICAuYm94IHtcbiAgICBib3gtc2hhZG93OiByZ2JhKDk5LCA5OSwgOTksIDAuMikgMHB4IDJweCA4cHggMHB4O1xuICAgIGJhY2tncm91bmQtY29sb3I6ICNmM2YzZjM7XG4gIH1cbiAgdGV4dHN0eWxle1xuICAgIGZvbnQtc2l6ZTogMTNweDtcbiAgICBjb2xvcjogIzVhNjI3MztcbiAgfVxuICAiXSwic291cmNlUm9vdCI6IiJ9 */"]
});

/***/ })

}]);
//# sourceMappingURL=src_app_pages_user_token_token_module_ts.js.map