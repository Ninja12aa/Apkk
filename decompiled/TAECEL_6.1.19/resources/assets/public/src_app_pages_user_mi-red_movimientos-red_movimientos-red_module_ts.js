"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_user_mi-red_movimientos-red_movimientos-red_module_ts"],{

/***/ 3498:
/*!*************************************************************************************!*\
  !*** ./src/app/pages/user/mi-red/movimientos-red/movimientos-red-routing.module.ts ***!
  \*************************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   MovimientosRedPageRoutingModule: () => (/* binding */ MovimientosRedPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _movimientos_red_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./movimientos-red.page */ 83964);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _MovimientosRedPageRoutingModule;




const routes = [{
  path: '',
  component: _movimientos_red_page__WEBPACK_IMPORTED_MODULE_0__.MovimientosRedPage
}];
class MovimientosRedPageRoutingModule {}
_MovimientosRedPageRoutingModule = MovimientosRedPageRoutingModule;
_MovimientosRedPageRoutingModule.ɵfac = function MovimientosRedPageRoutingModule_Factory(t) {
  return new (t || _MovimientosRedPageRoutingModule)();
};
_MovimientosRedPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _MovimientosRedPageRoutingModule
});
_MovimientosRedPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](MovimientosRedPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 65363:
/*!*****************************************************************************!*\
  !*** ./src/app/pages/user/mi-red/movimientos-red/movimientos-red.module.ts ***!
  \*****************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   MovimientosRedPageModule: () => (/* binding */ MovimientosRedPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../../shared/shared.module */ 93887);
/* harmony import */ var _movimientos_red_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./movimientos-red-routing.module */ 3498);
/* harmony import */ var _movimientos_red_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./movimientos-red.page */ 83964);
/* harmony import */ var src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/services/utils/breadcrum-empresa */ 39110);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @angular/core */ 37580);
var _MovimientosRedPageModule;





class MovimientosRedPageModule {}
_MovimientosRedPageModule = MovimientosRedPageModule;
_MovimientosRedPageModule.ɵfac = function MovimientosRedPageModule_Factory(t) {
  return new (t || _MovimientosRedPageModule)();
};
_MovimientosRedPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineNgModule"]({
  type: _MovimientosRedPageModule
});
_MovimientosRedPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineInjector"]({
  providers: [src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__.breadcrumEmpresaProvider],
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _movimientos_red_routing_module__WEBPACK_IMPORTED_MODULE_1__.MovimientosRedPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵsetNgModuleScope"](MovimientosRedPageModule, {
    declarations: [_movimientos_red_page__WEBPACK_IMPORTED_MODULE_2__.MovimientosRedPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _movimientos_red_routing_module__WEBPACK_IMPORTED_MODULE_1__.MovimientosRedPageRoutingModule]
  });
})();

/***/ }),

/***/ 83964:
/*!***************************************************************************!*\
  !*** ./src/app/pages/user/mi-red/movimientos-red/movimientos-red.page.ts ***!
  \***************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   MovimientosRedPage: () => (/* binding */ MovimientosRedPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var rxjs__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! rxjs */ 10819);
/* harmony import */ var rxjs_operators__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! rxjs/operators */ 33900);
/* harmony import */ var _environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../../../../../environments/environment */ 45312);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/app/services/utils/breadcrum-empresa */ 39110);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! ../../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! @angular/common */ 60316);

var _MovimientosRedPage;













function MovimientosRedPage_ng_container_52_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](1, "ion-item", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("innerHTML", ctx_r0.validarCamposHtml("cantidad").res, _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵsanitizeHtml"]);
  }
}
function MovimientosRedPage_ng_container_52_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, MovimientosRedPage_ng_container_52_ng_container_1_Template, 2, 1, "ng-container", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", !ctx_r0.validarCamposHtml("cantidad").valid);
  }
}
function MovimientosRedPage_ng_container_58_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](1, "ion-item", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("innerHTML", ctx_r0.validarCamposHtml("nota").res, _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵsanitizeHtml"]);
  }
}
function MovimientosRedPage_ng_container_58_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, MovimientosRedPage_ng_container_58_ng_container_1_Template, 2, 1, "ng-container", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", !ctx_r0.validarCamposHtml("nota").valid);
  }
}
function MovimientosRedPage_ng_container_64_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](1, "ion-item", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("innerHTML", ctx_r0.validarCamposHtml("folio").res, _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵsanitizeHtml"]);
  }
}
function MovimientosRedPage_ng_container_64_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, MovimientosRedPage_ng_container_64_ng_container_1_Template, 2, 1, "ng-container", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", !ctx_r0.validarCamposHtml("folio").valid);
  }
}
class MovimientosRedPage {
  constructor(breadcrumEmpresa, storage, authService, loadingCtrl, alertCtrl, navCtrl, activatedRoute, commonUtils) {
    this.breadcrumEmpresa = breadcrumEmpresa;
    this.storage = storage;
    this.authService = authService;
    this.loadingCtrl = loadingCtrl;
    this.alertCtrl = alertCtrl;
    this.navCtrl = navCtrl;
    this.activatedRoute = activatedRoute;
    this.commonUtils = commonUtils;
    this.destroy$ = new rxjs__WEBPACK_IMPORTED_MODULE_7__.Subject();
    this.enviando = false;
    this.application = _environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
    this.activatedRoute.queryParams.pipe((0,rxjs_operators__WEBPACK_IMPORTED_MODULE_8__.takeUntil)(this.destroy$)).subscribe({
      next: params => {
        if (params) {
          console.log("params", params);
          this.cuentaData = params;
          this.movi = params.movi;
        }
      },
      error: e => console.error(e)
    });
    this.via = this.application == "taecel" ? "1" : "2";
  }
  ngOnDestroy() {
    this.destroy$.next();
    this.destroy$.complete();
  }
  hacerOperacion() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        yield loading.present();
        const [key, nip] = yield Promise.all([_this.storage.get('key'), _this.storage.get('nipc')]);
        const params = {
          key,
          nip,
          tipo_bolsa: _this.bolsa,
          clienteID: _this.cuentaData.cuentaID,
          tipo: _this.movi,
          folio: _this.folio,
          monto: _this.cantidad,
          nota: _this.nota,
          via: _this.via
        };
        const uri = _this.commonUtils.serializeParams(params);
        const result = yield _this.authService.postData(uri, 'traspasoPago');
        loading.dismiss();
        if (result.success == false) {
          yield _this.commonUtils.mensajeAlert('Error de Operación', `Error: ${result.error} - ${result.message}`);
        } else {
          const message = _this.movi == 3 ? "Traspaso Exitoso" : "Retiro en proceso";
          yield _this.commonUtils.mensajeAlert('Transacción Exitosa', message, '/mi-red');
        }
      } catch (error) {
        loading.dismiss();
        console.error('Error ->', error);
        // Tras un timeout no se sabe si el servidor aplicó el movimiento: se pide revisar antes de repetirlo.
        const message = 'No se pudo confirmar si la operación se aplicó. Revisa tu saldo y tus movimientos antes de intentarlo de nuevo.';
        yield _this.commonUtils.mensajeAlert('Ups... ocurrio un error', message, '/mi-red');
      }
    })();
  }
  //valida errores inputs
  validarCamposHtml(campo) {
    if (this.cambiarform.get(campo).errors) return this.breadcrumEmpresa.validarCampos(this.cambiarform.get(campo).errors);else return {
      valid: "",
      res: true
    };
  }
  transaccion() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this2.enviando) return;
      const cantidad = parseFloat(_this2.cantidad);
      let saldoDisponible, mensajeError;
      if (_this2.movi == 3 || _this2.movi == 2) {
        const esBolsaDos = _this2.bolsa == 2;
        const saldoKey = _this2.movi == 3 ? esBolsaDos ? 'saldosv' : 'saldost' : esBolsaDos ? 'serv' : 'tae';
        saldoDisponible = parseFloat(_this2.cuentaData[saldoKey].replace(/,/g, ""));
        mensajeError = _this2.movi == 3 ? 'Por favor Verifique la cantidad, no debe ser mayor al saldo disponible' : 'Por favor Verifique la cantidad, no debe ser mayor al saldo disponible del cliente';
      } else {
        console.warn("Valor de movi no soportado:", _this2.movi);
        return;
      }
      if (cantidad > saldoDisponible) {
        _this2.commonUtils.mensajeAlert('Ups... ocurrio un error', mensajeError);
        return;
      }
      _this2.enviando = true;
      try {
        const esTraspaso = _this2.movi == 3;
        const nombreBolsa = _this2.bolsa == 2 ? 'Pago de Servicios' : 'Tiempo Aire';
        const destino = `${_this2.cuentaData.nombre} (cuenta ${_this2.cuentaData.noCuenta})`;
        const confirmacion = yield _this2.alertCtrl.create({
          header: esTraspaso ? 'Confirmar traspaso' : 'Confirmar retiro',
          message: esTraspaso ? `Vas a transferir $${_this2.cantidad} de tu saldo de ${nombreBolsa} a ${destino}. Folio: ${_this2.folio}.` : `Vas a retirar $${_this2.cantidad} del saldo de ${nombreBolsa} de ${destino}. Folio: ${_this2.folio}.`,
          buttons: [{
            text: 'Cancelar',
            role: 'cancel'
          }, {
            text: esTraspaso ? 'Transferir' : 'Retirar',
            role: 'confirm'
          }]
        });
        yield confirmacion.present();
        const {
          role
        } = yield confirmacion.onDidDismiss();
        if (role === 'confirm') yield _this2.hacerOperacion();
      } finally {
        _this2.enviando = false;
      }
    })();
  }
  ngOnInit() {
    this.cambiarform = new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormGroup({
      bolsa: new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]),
      movi: new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]),
      cantidad: new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]),
      nota: new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.minLength(5), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.maxLength(200), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]),
      folio: new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.minLength(1), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.maxLength(20), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required])
    });
  }
}
_MovimientosRedPage = MovimientosRedPage;
_MovimientosRedPage.ɵfac = function MovimientosRedPage_Factory(t) {
  return new (t || _MovimientosRedPage)(_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_2__.breadcrumEmpresaProvider), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_10__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_10__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_angular_router__WEBPACK_IMPORTED_MODULE_12__.ActivatedRoute), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__.commonUtilsProvider));
};
_MovimientosRedPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdefineComponent"]({
  type: _MovimientosRedPage,
  selectors: [["app-movimientos-red"]],
  decls: 74,
  vars: 20,
  consts: [["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "", "text", "", 3, "click"], [1, "ion-text-md-center"], [1, "pt-home"], [1, "ion-text-center", "margin-sm", 2, "padding-bottom", "0px"], [1, "margin-sm"], [2, "padding", "0"], ["size", "12"], [1, "pd-10", "text-black", 2, "margin-top", "0px"], [2, "font-size", "medium"], ["novalidate", "", "id", "datos-form8", 3, "ngSubmit", "formGroup"], [1, "my-2"], ["id", "datos-select2", 1, "nobg"], ["name", "bolsa", "formControlName", "bolsa", "text-center", "", "text-wrap", "", 1, "inputs", 2, "white-space", "pre-line", "width", "100%", 3, "ngModelChange", "ngModel"], ["value", "1", 1, "u-pre-line"], ["value", "2", 1, "u-pre-line"], ["name", "movi", "formControlName", "movi", 1, "inputs", "u-w-full", 3, "ngModelChange", "ngModel"], ["value", "2"], ["value", "3"], [1, "nobg"], ["aria-label", "Cantidad", "type", "number", "name", "cantidad", "formControlName", "cantidad", 1, "inputs", "u-label-bold-center-lg", 3, "ngModelChange", "ngModel"], [4, "ngIf"], ["aria-label", "Nota", "type", "text", "name", "nota", "formControlName", "nota", 1, "inputs", "u-label-bold-center-lg", 3, "ngModelChange", "ngModel"], ["aria-label", "Folio", "type", "text", "name", "folio", "formControlName", "folio", 1, "inputs", "u-label-bold-center-lg", 3, "ngModelChange", "ngModel"], ["size", "12", 1, "ion-text-center"], ["id", "datos-button86", "type", "submit", "expand", "block", 1, "text-center", 3, "disabled"], [2, "color", "var(--ion-color-danger)", "white-space", "pre-line"], [1, "nobg", "nomp", 3, "innerHTML"]],
  template: function MovimientosRedPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 0)(2, "ion-buttons", 1)(3, "ion-back-button", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function MovimientosRedPage_Template_ion_back_button_click_3_listener() {
        return ctx.navCtrl.back();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](4, "ion-title", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](5, " Transferir y Retiro");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](6, "ion-content", 4)(7, "ion-card-header", 5)(8, "ion-card-subtitle");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](9, "Saldos Disponibles");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](10, "ion-card-subtitle");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](11);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](12, "ion-grid", 6)(13, "ion-row", 7)(14, "ion-col", 8)(15, "ion-card", 9)(16, "p");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](17, "Movimiento a: ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](18, "b", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](19);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](20, "p");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](21);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](22, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](23);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](24, "p");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](25);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](26, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](27);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](28, "ion-col", 8)(29, "form", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ngSubmit", function MovimientosRedPage_Template_form_ngSubmit_29_listener() {
        return ctx.transaccion();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](30, "ion-label", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](31, " Tipo de Bolsa: ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](32, "ion-item", 13)(33, "ion-select", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayListener"]("ngModelChange", function MovimientosRedPage_Template_ion_select_ngModelChange_33_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayBindingSet"](ctx.bolsa, $event) || (ctx.bolsa = $event);
        return $event;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](34, "ion-select-option", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](35, "Tiempo Aire");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](36, "ion-select-option", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](37, "Pago de Servicios");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](38, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](39, "ion-label", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](40, " Movimiento: ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](41, "ion-item", 13)(42, "ion-select", 17);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayListener"]("ngModelChange", function MovimientosRedPage_Template_ion_select_ngModelChange_42_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayBindingSet"](ctx.movi, $event) || (ctx.movi = $event);
        return $event;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](43, "ion-select-option", 18);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](44, "Retirar");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](45, "ion-select-option", 19);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](46, "Transferir Saldo");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](47, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](48, "ion-label", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](49, " Cantidad: ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](50, "ion-item", 20)(51, "ion-input", 21);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayListener"]("ngModelChange", function MovimientosRedPage_Template_ion_input_ngModelChange_51_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayBindingSet"](ctx.cantidad, $event) || (ctx.cantidad = $event);
        return $event;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](52, MovimientosRedPage_ng_container_52_Template, 2, 1, "ng-container", 22);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](53, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](54, "ion-label", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](55, " Nota: ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](56, "ion-item", 20)(57, "ion-input", 23);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayListener"]("ngModelChange", function MovimientosRedPage_Template_ion_input_ngModelChange_57_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayBindingSet"](ctx.nota, $event) || (ctx.nota = $event);
        return $event;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](58, MovimientosRedPage_ng_container_58_Template, 2, 1, "ng-container", 22);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](59, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](60, "ion-label", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](61, " Folio: ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](62, "ion-item", 20)(63, "ion-input", 24);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayListener"]("ngModelChange", function MovimientosRedPage_Template_ion_input_ngModelChange_63_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayBindingSet"](ctx.folio, $event) || (ctx.folio = $event);
        return $event;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](64, MovimientosRedPage_ng_container_64_Template, 2, 1, "ng-container", 22);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](65, "ion-row")(66, "ion-col", 25)(67, "ion-button", 26);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](68);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](69, "ion-col", 8)(70, "p");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](71, "Nota:");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](72, "p", 27);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](73, "En caso de retiro es necesario enviar correo a soporte@taecel.com indicando la CuentaID y motivo de retiro para ser autorizado.");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](11);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate2"]("Tiempo Aire $", ctx.cuentaData.saldost, " / Servicios $", ctx.cuentaData.saldosv, "");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](ctx.cuentaData.nombre);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"](" No. Cuenta: ", ctx.cuentaData.noCuenta, " ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"](" No. ID ", ctx.cuentaData.cuentaID, "");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"](" Saldo TAE: $", ctx.cuentaData.tae, " ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"](" Saldo Servicios: $", ctx.cuentaData.serv, " ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("formGroup", ctx.cambiarform);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayProperty"]("ngModel", ctx.bolsa);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](9);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayProperty"]("ngModel", ctx.movi);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](9);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵclassProp"]("error1", !ctx.cambiarform.controls.cantidad.valid && ctx.cambiarform.controls.cantidad.dirty);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayProperty"]("ngModel", ctx.cantidad);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.cambiarform && ctx.cambiarform.get("cantidad").errors && ctx.cambiarform.get("cantidad").touched);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayProperty"]("ngModel", ctx.nota);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.cambiarform && ctx.cambiarform.get("nota").errors && ctx.cambiarform.get("nota").touched);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayProperty"]("ngModel", ctx.folio);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.cambiarform && ctx.cambiarform.get("folio").errors && ctx.cambiarform.get("folio").touched);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("disabled", ctx.cambiarform.invalid || ctx.enviando);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"](" ", ctx.movi == 3 ? "Transferir" : ctx.movi == 2 ? "Retirar" : "Continuar", " ");
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_13__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_9__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_9__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonCardHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonCardSubtitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonSelect, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonSelectOption, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.NumericValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.SelectValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonBackButton],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ }),

/***/ 39110:
/*!*****************************************************!*\
  !*** ./src/app/services/utils/breadcrum-empresa.ts ***!
  \*****************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   breadcrumEmpresaProvider: () => (/* binding */ breadcrumEmpresaProvider)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _auth_service_auth_service__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @ionic/storage */ 60850);

var _breadcrumEmpresaProvider;




class breadcrumEmpresaProvider {
  constructor(loadingCtrl, alertCtrl, authService, storage) {
    this.loadingCtrl = loadingCtrl;
    this.alertCtrl = alertCtrl;
    this.authService = authService;
    this.storage = storage;
    this.patternNumero = /^[0-9]*$/i;
    this.patternEmail = /^[\w._%+-]+@[\w.-]+\.([a-zA-Z]{2,4})*$/i;
    this.patternRfc = /^([A-ZÑ\x26]{3,4}([0-9]{2})(0[1-9]|1[0-2])(0[1-9]|1[0-9]|2[0-9]|3[0-1]))([A-Z\d]{3})?$/i;
    this.valorActualProgreso = 13;
    this.guardarPaso2 = false;
    this.guardarPaso3 = false;
    this.guardarPaso4 = false;
    this.guardarPaso5 = false;
    this.guardarPaso6 = false;
    this.guardarPaso7 = false;
  }
  /**
   * Validar campos de reactive forms
   * @param errorsForm Propiedad errors de un formcontrol de un fromgroup
   * @returns Texto en html de acuerdo a la validación
   */
  validarCampos(errorsForm) {
    let res;
    let valid = true;
    for (const element in errorsForm) {
      if (Object.prototype.hasOwnProperty.call(errorsForm, element)) {
        if (element == "required") {
          res = '<p class="error-campo">Por favor no dejes este valor en blanco.</p>';
        }
        if (element == "minlength") {
          res = `<p class="error-campo">Escribe por lo menos ${errorsForm[element]['requiredLength']} caracteres.</p>`;
        }
        if (element == "maxlength") {
          res = `<p class="error-campo">Escribe sólo ${errorsForm[element]['requiredLength']} caracteres.</p>`;
        }
        if (element == "pattern") {
          res = '<p class="error-campo">Formato no válido.</p>';
        }
        valid = false;
      }
    }
    return {
      valid,
      res
    };
  }
  guardarForm(_x, _x2, _x3, _x4, _x5) {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (form, key, nip, formData, endpoint, extraData = {}) {
      if (form.invalid) {
        // Si el formulario es invalido
        const controls = form.controls;
        for (const element in controls) {
          if (Object.prototype.hasOwnProperty.call(controls, element)) {
            controls[element].markAsTouched();
          }
        }
        _this.mostrarMensajeAlert("Validación", "Complete los campos correctamente.");
        return false;
      }
      const loading = yield _this.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        yield loading.present();
        let uri = `key=${key}&nip=${nip}`;
        for (const key in formData) {
          if (formData.hasOwnProperty(key) && formData[key] !== undefined) uri += `&${key}=${formData[key]}`;
        }
        for (const key in extraData) {
          if (extraData.hasOwnProperty(key) && extraData[key] !== undefined) uri += `&${key}=${extraData[key]}`;
        }
        const res = yield _this.authService.postData(uri, endpoint);
        console.log("RES::", res);
        yield loading.dismiss();
        if (res.success == false) {
          _this.mostrarMensajeAlert("Error", 'Error #' + res.error + ':' + res.message);
          return false;
        }
        if (res.validate || res.success) {
          if (res.notas) yield _this.storage.set('nota', res.notas);
          _this.mostrarMensajeAlert("Éxito", "Cambios guardados correctamente.");
          return true;
        }
        _this.mostrarMensajeAlert("Error", "Ocurrió un error al guardar la información");
        return false;
      } catch (err) {
        loading.dismiss();
        console.error(`Error ${endpoint}`, err);
        _this.mostrarMensajeAlert("Error", "Ocurrió un error al guardar la información");
        return false;
      }
    }).apply(this, arguments);
  }
  /**
   * Mostrar mensaje de tipo alert
   * @param title Titulo de alert
   * @param subTitle Subtitulo de alert
  */
  mostrarMensajeAlert(title, subTitle) {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const alerta = yield _this2.alertCtrl.create({
        header: title,
        message: subTitle,
        buttons: ['Aceptar']
      });
      alerta.present();
    })();
  }
  /**
   * Pide confirmación antes de omitir un paso con datos capturados
   * @param conCambios true si el usuario capturó algo que no se ha guardado
   * @returns true si se puede omitir
   */
  confirmarOmitir(conCambios) {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (!conCambios) return true;
      const alerta = yield _this3.alertCtrl.create({
        header: '¿Omitir sin guardar?',
        message: 'Se perderán los datos que capturaste en este paso.',
        buttons: [{
          text: 'Cancelar',
          role: 'cancel'
        }, {
          text: 'Omitir',
          role: 'destructive'
        }]
      });
      yield alerta.present();
      const {
        role
      } = yield alerta.onDidDismiss();
      return role === 'destructive';
    })();
  }
  /**
   * Obtener los datos de select para negocio
   * @param uri Uri con los parámetros
   * @param method String del método a llamar
   * @returns @interface
   */
  obtenerCatalogo(uri, method) {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const res = yield _this4.authService.postData(uri, method);
      console.log("RES::", res);
      try {
        if (!res.success) return {
          error: 1,
          mensaje: res.message,
          code: res.code
        };else return {
          error: 0,
          mensaje: res,
          code: res.code
        };
      } catch (error) {
        return {
          error: 1,
          mensaje: error.message || 'Ocurrio un error',
          code: error.code
        };
      }
    })();
  }
}
_breadcrumEmpresaProvider = breadcrumEmpresaProvider;
_breadcrumEmpresaProvider.ɵfac = function breadcrumEmpresaProvider_Factory(t) {
  return new (t || _breadcrumEmpresaProvider)(_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_4__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_4__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵinject"](_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_1__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵinject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_2__.Storage));
};
_breadcrumEmpresaProvider.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjectable"]({
  token: _breadcrumEmpresaProvider,
  factory: _breadcrumEmpresaProvider.ɵfac
});

/***/ })

}]);
//# sourceMappingURL=src_app_pages_user_mi-red_movimientos-red_movimientos-red_module_ts.js.map