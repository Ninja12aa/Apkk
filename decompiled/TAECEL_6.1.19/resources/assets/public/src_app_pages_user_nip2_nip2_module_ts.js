"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_user_nip2_nip2_module_ts"],{

/***/ 24091:
/*!********************************************************!*\
  !*** ./src/app/pages/user/nip2/nip2-routing.module.ts ***!
  \********************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   Nip2PageRoutingModule: () => (/* binding */ Nip2PageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _nip2_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./nip2.page */ 34381);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _Nip2PageRoutingModule;




const routes = [{
  path: '',
  component: _nip2_page__WEBPACK_IMPORTED_MODULE_0__.Nip2Page
}];
class Nip2PageRoutingModule {}
_Nip2PageRoutingModule = Nip2PageRoutingModule;
_Nip2PageRoutingModule.ɵfac = function Nip2PageRoutingModule_Factory(t) {
  return new (t || _Nip2PageRoutingModule)();
};
_Nip2PageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _Nip2PageRoutingModule
});
_Nip2PageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](Nip2PageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 25210:
/*!************************************************!*\
  !*** ./src/app/pages/user/nip2/nip2.module.ts ***!
  \************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   Nip2PageModule: () => (/* binding */ Nip2PageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _nip2_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./nip2-routing.module */ 24091);
/* harmony import */ var _nip2_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./nip2.page */ 34381);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _Nip2PageModule;




class Nip2PageModule {}
_Nip2PageModule = Nip2PageModule;
_Nip2PageModule.ɵfac = function Nip2PageModule_Factory(t) {
  return new (t || _Nip2PageModule)();
};
_Nip2PageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _Nip2PageModule
});
_Nip2PageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _nip2_routing_module__WEBPACK_IMPORTED_MODULE_1__.Nip2PageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](Nip2PageModule, {
    declarations: [_nip2_page__WEBPACK_IMPORTED_MODULE_2__.Nip2Page],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _nip2_routing_module__WEBPACK_IMPORTED_MODULE_1__.Nip2PageRoutingModule]
  });
})();

/***/ }),

/***/ 34381:
/*!**********************************************!*\
  !*** ./src/app/pages/user/nip2/nip2.page.ts ***!
  \**********************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   Nip2Page: () => (/* binding */ Nip2Page)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var rxjs__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! rxjs */ 10819);
/* harmony import */ var rxjs_operators__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! rxjs/operators */ 33900);
/* harmony import */ var ts_md5__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ts-md5 */ 96466);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var src_app_services_biometric_biometric_service__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! src/app/services/biometric/biometric.service */ 15405);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! @angular/common */ 60316);

var _Nip2Page;












const _c0 = () => [0, 1, 2];
const _c1 = () => [1, 2, 3];
function Nip2Page_ion_col_14_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-col", 17)(1, "ion-item");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](2, "ion-img", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const hidden_r1 = ctx.$implicit;
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("src", "assets/img/circle_" + ctx_r1.application + ".png")("hidden", hidden_r1);
  }
}
function Nip2Page_ion_row_18_ion_col_1_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-col")(1, "ion-item", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function Nip2Page_ion_row_18_ion_col_1_Template_ion_item_click_1_listener() {
      const col_r4 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r3).$implicit;
      const row_r5 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]().$implicit;
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r1.numbers(row_r5 * 3 + col_r4));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](2, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
  }
  if (rf & 2) {
    const col_r4 = ctx.$implicit;
    const row_r5 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]().$implicit;
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("color", ctx_r1.colors[row_r5 * 3 + col_r4]);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](row_r5 * 3 + col_r4);
  }
}
function Nip2Page_ion_row_18_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-row");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](1, Nip2Page_ion_row_18_ion_col_1_Template, 4, 2, "ion-col", 13);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngForOf", _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵpureFunction0"](1, _c1));
  }
}
class Nip2Page {
  constructor(navCtrl, authService, loadingCtrl, storage, activateRoute, platform, menuCtrl, commonUtils, biometric) {
    this.navCtrl = navCtrl;
    this.authService = authService;
    this.loadingCtrl = loadingCtrl;
    this.storage = storage;
    this.activateRoute = activateRoute;
    this.platform = platform;
    this.menuCtrl = menuCtrl;
    this.commonUtils = commonUtils;
    this.biometric = biometric;
    this.destroy$ = new rxjs__WEBPACK_IMPORTED_MODULE_8__.Subject();
    this.userData = {
      "nip2": ""
    };
    this.nip1 = '';
    // 'cambio' cuando viene de "Cambiar NIP" del menú (usuario ya logueado): usa cambioNip
    // en vez de registroNip, que requiere el nipTemp de un login/signup reciente.
    this.modo = '';
    this.nipActual = '';
    this.colors = Array(10).fill("light");
    this.colorRemove = "light";
    this.hiddentitle = false;
    this.hiddenStates = [true, true, true, true];
    this.menuCtrl.swipeGesture(false);
    this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_2__.environment.APPLICATION;
    this.activateRoute.params.pipe((0,rxjs_operators__WEBPACK_IMPORTED_MODULE_9__.takeUntil)(this.destroy$)).subscribe({
      next: params => {
        this.nip1 = params.nip;
        this.modo = params.modo || '';
        this.nipActual = params.nipActual || '';
      },
      error: e => console.error(e)
    });
    if (this.modo !== 'cambio') this.storage.remove('nipc');
  }
  // En Cambiar NIP, Atrás no debe regresar a /nip mientras se confirma el cambio (11 gana al 10 de app.component).
  ionViewWillEnter() {
    if (this.modo === 'cambio' && !this.bloqueoAtras) {
      this.bloqueoAtras = this.platform.backButton.subscribeWithPriority(11, () => {});
    }
  }
  ionViewWillLeave() {
    this.liberarAtras();
  }
  ngOnDestroy() {
    this.liberarAtras();
    this.destroy$.next();
    this.destroy$.complete();
  }
  liberarAtras() {
    var _this$bloqueoAtras;
    (_this$bloqueoAtras = this.bloqueoAtras) === null || _this$bloqueoAtras === void 0 || _this$bloqueoAtras.unsubscribe();
    this.bloqueoAtras = undefined;
  }
  resetNip() {
    this.userData.nip2 = "";
    this.hiddentitle = false;
    this.hiddenStates.fill(true);
  }
  numbers(numb) {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this.loadingCtrl.create({
        message: 'Cargando...'
      });
      if (_this.userData.nip2.length >= 4) return;
      try {
        _this.hiddentitle = true;
        _this.changeRed(numb);
        setTimeout(() => _this.changeColor(), 150);
        _this.userData.nip2 += String(numb);
        const nipLength = _this.userData.nip2.length;
        if (nipLength === 4) {
          _this.hiddenStates[3] = false;
          if (_this.nip1 != _this.userData.nip2) {
            const rutaNip = _this.modo === 'cambio' ? `/nip?modo=cambio&nipActual=${_this.nipActual}` : '/nip';
            return _this.commonUtils.mensajeAlert('NIP', 'No coincide el NIP, intenta nuevamente.', rutaNip);
          }
          const hash = ts_md5__WEBPACK_IMPORTED_MODULE_1__.Md5.hashStr(_this.nip1);
          if (_this.modo === 'cambio') {
            return _this.cambiarNipExistente(hash, loading);
          }
          yield _this.storage.set('nipc', hash);
          const [key, nipTemp] = yield Promise.all([_this.storage.get('key'), _this.storage.get('nipTemp')]);
          loading.present();
          try {
            const res = yield _this.authService.postData(`key=${key}&nip=${hash}&nipTemp=${nipTemp}`, 'registroNip');
            loading.dismiss();
            console.log('datos registroNip', res);
            if (res.validate == false) throw new Error(res.message);
            const availableBio = yield _this.biometric.isAvailable();
            if (!_this.platform.is("capacitor") || !availableBio) {
              console.log('No se pudo guardar credenciales en biometricos');
            } else {
              const credentials = {
                username: key,
                password: hash,
                server: `www.${_this.application}.com`
              };
              const result = yield _this.biometric.setCredentials(credentials);
              if (!result) console.error('Error al guardar credenciales en biometricos');
            }
            const biometricStorage = yield _this.storage.get('biometric');
            console.log('biometricStorage', biometricStorage);
            _this.goToNip(res);
          } catch (error) {
            console.error('error guardar NIPC', error);
            loading.dismiss();
            _this.resetNip();
            const message = error.message || 'Error al Registrar el Nip';
            _this.commonUtils.mensajeAlert('Error nip', message, '/home');
          }
        } else _this.hiddenStates[nipLength - 1] = false;
      } catch (code) {
        loading.dismiss();
        console.error('error guardar NIPC', code);
        const message = code['message'] || 'Error al Registrar el Nip<br>Intenta Nuevamente';
        _this.resetNip();
        _this.commonUtils.mensajeAlert('Ups... Ocurrio un Error', message, '/home');
      }
    })();
  }
  /** Cambio de NIP de un usuario ya logueado: usa cambioNip (requiere sesión), no registroNip. */
  cambiarNipExistente(hash, loading) {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      loading.present();
      let rechazado = false;
      try {
        const key = yield _this2.storage.get('key');
        const res = yield _this2.authService.postData(`key=${key}&nip=${_this2.nipActual}&new_nip=${hash}`, 'cambioNip');
        console.log('datos cambioNip', res);
        if (!res || res.validate !== true) {
          rechazado = !!res && (res.validate === false || res.success === false);
          throw new Error((res === null || res === void 0 ? void 0 : res.message) || 'Error al cambiar el NIP');
        }
        yield _this2.storage.set('nipc', hash);
        const availableBio = yield _this2.biometric.isAvailable();
        if (_this2.platform.is('capacitor') && availableBio) {
          const credentials = {
            username: key,
            password: hash,
            server: `www.${_this2.application}.com`
          };
          const result = yield _this2.biometric.setCredentials(credentials);
          if (!result) console.error('Error al actualizar credenciales en biometricos');
        }
        loading.dismiss();
        _this2.commonUtils.mensajeAlert(res.title || 'NIP actualizado', res.message || 'Tu NIP se cambió correctamente.', '/inicio');
      } catch (error) {
        loading.dismiss();
        _this2.resetNip();
        // Sin respuesta no se sabe qué NIP quedó en el servidor: se pide entrar de nuevo.
        if (!rechazado) {
          yield _this2.storage.remove('nipc').catch(() => undefined);
          _this2.commonUtils.mensajeAlert('No pudimos confirmar el cambio', 'Inicia sesión de nuevo para continuar.', '/home');
          return;
        }
        if (_this2.nipActual) yield _this2.storage.set('nipc', _this2.nipActual);
        const message = error.message || 'Error al cambiar el NIP';
        _this2.commonUtils.mensajeAlert('Error', message, '/inicio');
      }
    })();
  }
  goToNip(res) {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        yield _this3.storage.remove('nipTemp');
        yield Promise.all([_this3.storage.set('cuenta', res.data.cuenta), _this3.storage.set('usuario', res.data.usuario), _this3.storage.set('perfil', res.data.perfil), _this3.storage.set('config', res.data.info)]);
        _this3.authService.sesionIniciada$.next();
        setTimeout(() => {
          _this3.navCtrl.navigateForward('/advice-nip', {
            animated: false,
            animationDirection: 'forward'
          });
        }, 500);
      } catch (error) {
        console.error('error goToNip', error);
        _this3.commonUtils.mensajeAlert('Error', 'Error al guardar datos de la cuenta, limpie cache y vuelva a intentarlo.', '/home');
      }
    })();
  }
  changeColor() {
    this.colors.fill("light");
    this.colorRemove = 'light';
  }
  changeRed(numb) {
    const color = this.application === 'taecel' ? 'dark' : 'orange';
    if (numb >= 0 && numb <= 9) {
      this.colors[numb] = color;
    } else if (numb === -1) {
      this.colorRemove = "light";
    }
  }
  removeNumber() {
    this.changeRed(-1);
    setTimeout(() => this.changeColor(), 400);
    const nipLength = this.userData.nip2.length;
    if (nipLength > 0) {
      this.userData.nip2 = this.userData.nip2.slice(0, -1);
      this.hiddenStates[nipLength - 1] = true;
      if (nipLength === 1) this.resetNip();
    } else {
      this.commonUtils.mensajeAlert('Vacío', 'No hay ningún número en el NIP.');
      this.resetNip();
    }
  }
}
_Nip2Page = Nip2Page;
_Nip2Page.ɵfac = function Nip2Page_Factory(t) {
  return new (t || _Nip2Page)(_angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_10__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_3__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_4__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_angular_router__WEBPACK_IMPORTED_MODULE_12__.ActivatedRoute), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_10__.Platform), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.MenuController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](src_app_services_biometric_biometric_service__WEBPACK_IMPORTED_MODULE_6__.BiometricService));
};
_Nip2Page.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdefineComponent"]({
  type: _Nip2Page,
  selectors: [["app-nip2"]],
  decls: 28,
  vars: 9,
  consts: [["slot", "", 1, "logo-small", "ion-text-center", "pt-2"], ["alt", "Logo", 3, "src"], [1, "nip-page2"], [1, "margin-sm-nip"], ["size", "12", 1, "ion-text-center"], [1, "u-fs-lg", 3, "ngClass"], ["size", "12"], [1, "gridpadding2", "col-nip"], [1, "nip-password"], ["class", "col-nip", 4, "ngFor", "ngForOf"], [1, "nip-page", "ion-margin-bottom"], [1, "nip", "ion-text-center", "margin-sm-nip"], [3, "ngClass"], [4, "ngFor", "ngForOf"], ["lines", "none", "text-center", "", "button", "true", "detail", "false", 3, "click", "color"], ["lines", "none", "text-center", "", "button", "true", "detail", "false", "aria-label", "Borrar \u00FAltimo d\u00EDgito", 3, "click", "color", "ngClass"], ["name", "backspace", 2, "zoom", "0", "font-size", "38px", "color", "inherit"], [1, "col-nip"], [3, "src", "hidden"], ["lines", "none", "button", "true", "detail", "false", 1, "numberclass", 3, "click", "color"]],
  template: function Nip2Page_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar")(2, "div", 0);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](3, "img", 1);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](4, "ion-content", 2)(5, "ion-grid", 3)(6, "ion-row")(7, "ion-col", 4)(8, "ion-label", 5)(9, "strong");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](10, "Confirma tu NIP de 4 n\u00FAmeros");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](11, "ion-col", 6)(12, "ion-grid", 7)(13, "ion-row", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](14, Nip2Page_ion_col_14_Template, 3, 2, "ion-col", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](15, "ion-footer", 10)(16, "div", 11)(17, "ion-grid", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](18, Nip2Page_ion_row_18_Template, 2, 2, "ion-row", 13);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](19, "ion-row");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](20, "ion-col");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](21, "ion-col")(22, "ion-item", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function Nip2Page_Template_ion_item_click_22_listener() {
        return ctx.numbers(0);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](23, "strong");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](24, "0");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](25, "ion-col")(26, "ion-item", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function Nip2Page_Template_ion_item_click_26_listener() {
        return ctx.removeNumber();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](27, "ion-icon", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()()()()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("src", "assets/img/logo_" + ctx.application + ".svg", _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵsanitizeUrl"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngClass", "txtA" + ctx.application);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngForOf", ctx.hiddenStates);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngClass", "text-nip-" + ctx.application);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngForOf", _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵpureFunction0"](8, _c0));
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("color", ctx.colors[0]);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("color", ctx.colorRemove)("ngClass", "text2-" + ctx.application);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_13__.NgClass, _angular_common__WEBPACK_IMPORTED_MODULE_13__.NgForOf, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonFooter, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonImg, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonToolbar],
  styles: [".gridpadding[_ngcontent-%COMP%] {\n  padding-top: 3px;\n}\n\n.gridpadding2[_ngcontent-%COMP%] {\n  padding-top: 3px;\n}\n\n.rowsize[_ngcontent-%COMP%] {\n  height: 80px;\n}\n\n.col-nip[_ngcontent-%COMP%] {\n  display: grid;\n  align-items: end;\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvcGFnZXMvdXNlci9uaXAyL25pcDIucGFnZS5zY3NzIl0sIm5hbWVzIjpbXSwibWFwcGluZ3MiOiJBQUFBO0VBQ0ksZ0JBQUE7QUFDSjs7QUFDQTtFQUNJLGdCQUFBO0FBRUo7O0FBQUE7RUFDSSxZQUFBO0FBR0o7O0FBQUE7RUFDRSxhQUFBO0VBQ0EsZ0JBQUE7QUFHRiIsInNvdXJjZXNDb250ZW50IjpbIi5ncmlkcGFkZGluZ3tcbiAgICBwYWRkaW5nLXRvcDogM3B4O1xufVxuLmdyaWRwYWRkaW5nMntcbiAgICBwYWRkaW5nLXRvcDogM3B4O1xufVxuLnJvd3NpemV7XG4gICAgaGVpZ2h0OjgwcHg7XG4gIH1cblxuLmNvbC1uaXAge1xuICBkaXNwbGF5OiBncmlkO1xuICBhbGlnbi1pdGVtczogZW5kO1xufVxuIl0sInNvdXJjZVJvb3QiOiIifQ== */"]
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
//# sourceMappingURL=src_app_pages_user_nip2_nip2_module_ts.js.map