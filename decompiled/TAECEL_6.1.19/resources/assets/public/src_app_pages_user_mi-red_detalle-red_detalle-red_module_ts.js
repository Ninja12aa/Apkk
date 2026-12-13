"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_user_mi-red_detalle-red_detalle-red_module_ts"],{

/***/ 22602:
/*!*****************************************************************************!*\
  !*** ./src/app/pages/user/mi-red/detalle-red/detalle-red-routing.module.ts ***!
  \*****************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DetalleRedPageRoutingModule: () => (/* binding */ DetalleRedPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _detalle_red_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./detalle-red.page */ 81180);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _DetalleRedPageRoutingModule;




const routes = [{
  path: '',
  component: _detalle_red_page__WEBPACK_IMPORTED_MODULE_0__.DetalleRedPage
}];
class DetalleRedPageRoutingModule {}
_DetalleRedPageRoutingModule = DetalleRedPageRoutingModule;
_DetalleRedPageRoutingModule.ɵfac = function DetalleRedPageRoutingModule_Factory(t) {
  return new (t || _DetalleRedPageRoutingModule)();
};
_DetalleRedPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _DetalleRedPageRoutingModule
});
_DetalleRedPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](DetalleRedPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 10067:
/*!*********************************************************************!*\
  !*** ./src/app/pages/user/mi-red/detalle-red/detalle-red.module.ts ***!
  \*********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DetalleRedPageModule: () => (/* binding */ DetalleRedPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../../shared/shared.module */ 93887);
/* harmony import */ var _detalle_red_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./detalle-red-routing.module */ 22602);
/* harmony import */ var _detalle_red_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./detalle-red.page */ 81180);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _DetalleRedPageModule;




class DetalleRedPageModule {}
_DetalleRedPageModule = DetalleRedPageModule;
_DetalleRedPageModule.ɵfac = function DetalleRedPageModule_Factory(t) {
  return new (t || _DetalleRedPageModule)();
};
_DetalleRedPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _DetalleRedPageModule
});
_DetalleRedPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _detalle_red_routing_module__WEBPACK_IMPORTED_MODULE_1__.DetalleRedPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](DetalleRedPageModule, {
    declarations: [_detalle_red_page__WEBPACK_IMPORTED_MODULE_2__.DetalleRedPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _detalle_red_routing_module__WEBPACK_IMPORTED_MODULE_1__.DetalleRedPageRoutingModule]
  });
})();

/***/ }),

/***/ 81180:
/*!*******************************************************************!*\
  !*** ./src/app/pages/user/mi-red/detalle-red/detalle-red.page.ts ***!
  \*******************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DetalleRedPage: () => (/* binding */ DetalleRedPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var rxjs__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! rxjs */ 10819);
/* harmony import */ var rxjs_operators__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! rxjs/operators */ 33900);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ../../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var src_app_services_api_api_service__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/api/api.service */ 46929);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! @angular/common */ 60316);

var _DetalleRedPage;












function DetalleRedPage_ion_col_66_Template(rf, ctx) {
  if (rf & 1) {
    const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-col", 14)(1, "ion-button", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function DetalleRedPage_ion_col_66_Template_ion_button_click_1_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r1);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r1.navCtrl.back());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](2, " Cancelar ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
}
class DetalleRedPage {
  constructor(activatedRoute, navCtrl, alertCtrl, loadingCtrl, authService, toastCtrl, storage, commonUtils, api) {
    this.activatedRoute = activatedRoute;
    this.navCtrl = navCtrl;
    this.alertCtrl = alertCtrl;
    this.loadingCtrl = loadingCtrl;
    this.authService = authService;
    this.toastCtrl = toastCtrl;
    this.storage = storage;
    this.commonUtils = commonUtils;
    this.api = api;
    this.destroy$ = new rxjs__WEBPACK_IMPORTED_MODULE_7__.Subject();
    this.form = true;
    this.cancel = false;
    this.disabledBtn = false;
    this.confirmando = false;
    this.estadoBtn = 'Editar Perfil';
    this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
    this.activatedRoute.queryParams.pipe((0,rxjs_operators__WEBPACK_IMPORTED_MODULE_8__.takeUntil)(this.destroy$)).subscribe({
      next: params => {
        if (params) {
          this.cuenta = params;
          this.isChecked = params.status == 'Activo' ? true : false;
        }
      },
      error: e => console.error(e)
    });
  }
  ngOnDestroy() {
    this.destroy$.next();
    this.destroy$.complete();
  }
  cambiarStatus(estado, usuario) {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        loading.present();
        const [key, nip] = yield Promise.all([_this.storage.get('key'), _this.storage.get('nipc')]);
        const params = {
          key: key,
          nip: nip,
          status: estado,
          usuario: usuario
        };
        const uri = _this.commonUtils.serializeParams(params);
        const result = yield _this.authService.postData2(uri, 'cambiarStatusContact');
        loading.dismiss();
        if (result.success == false) {
          _this.commonUtils.mensajeAlert('Validación', `Error : ${result.error} - ${result.message}`);
          return false;
        } else {
          _this.navCtrl.back();
          return true;
        }
      } catch (error) {
        loading.dismiss();
        console.error('Error ->', error);
        const message = error.message || 'Error al Obtener red del perfil,<br>Intentalo de Nuevo';
        _this.commonUtils.mensajeAlert('Ups... ocurrio un error', message);
        return false;
      }
    })();
  }
  changeInformation() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this2.form = false;
      _this2.cancel = true;
      _this2.estadoBtn = 'Guardar';
      if (_this2.correo_m != null || _this2.nomComercial_m != null) {
        _this2.changeInfo();
      } else {
        _this2.disabledBtn = true;
      }
    })();
  }
  changeComision() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const prompt = _this3.alertCtrl.create({
        header: 'Tu comisión actual es: ' + _this3.cuenta.comisionPadre.slice(0, 4) + '%',
        cssClass: 'prompt_alert',
        inputs: [{
          name: 'comision',
          label: 'Comision:',
          placeholder: 'Comisión este perfil: ' + _this3.cuenta.comisionActual.slice(0, 4) + '%',
          type: 'number',
          id: 'comi'
        }],
        buttons: [{
          text: 'Cancelar',
          role: 'cancel'
        }, {
          text: 'Guardar',
          handler: function () {
            var _ref = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (data) {
              if (_this3.cuenta.comisionPadre < parseFloat(data.comision)) {
                const toast = yield _this3.toastCtrl.create({
                  message: 'Introduzca una Comisión menor a la actual',
                  position: 'bottom',
                  duration: 3000
                });
                toast.present();
                return false;
              }
              if (!data.comision) {
                const toast = yield _this3.toastCtrl.create({
                  message: 'Ingresa un valor, no puede estar vacio este campo',
                  position: 'bottom',
                  duration: 3000
                });
                toast.present();
                return false;
              }
              const loading = yield _this3.loadingCtrl.create({
                message: 'Cargando...'
              });
              try {
                loading.present();
                const [key, nip] = yield Promise.all([_this3.storage.get('key'), _this3.storage.get('nipc')]);
                const params = {
                  key: key,
                  nip: nip,
                  comision: data.comision,
                  idHijo: _this3.cuenta.cuentaID
                };
                const uri = _this3.commonUtils.serializeParams(params);
                const result = yield _this3.authService.postData2(uri, 'comisionRed');
                loading.dismiss();
                if (result.success == false) {
                  _this3.commonUtils.mensajeAlert('Validación', `Error : ${result.error} - ${result.message}`);
                } else {
                  _this3.commonUtils.mensajeAlert('Cambios Guardados', result.message, '/mi-red');
                }
              } catch (error) {
                loading.dismiss();
                console.error('Error ->', error);
                const message = error['message'] ? error['message'] : 'Error al Obtener red del perfil,<br>Intentalo de Nuevo';
                _this3.commonUtils.mensajeAlert('Ups... ocurrio un error', message);
              }
            });
            return function handler(_x) {
              return _ref.apply(this, arguments);
            };
          }()
        }]
      });
      (yield prompt).present();
    })();
  }
  // actualiza estatus desde toggle
  checkToggle(event) {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const toggle = event.target;
      const isChecked = event.detail.checked;
      console.log("Status toggle:", isChecked);
      const accion = isChecked ? 'activar' : 'bloquear';
      const status = isChecked ? "1" : "2";
      // Si no se confirma o falla, el interruptor vuelve a mostrar el estatus real de la cuenta.
      const revertir = () => {
        toggle.checked = !isChecked;
      };
      (yield _this4.alertCtrl.create({
        header: 'Precaución',
        message: `¿Esta seguro de querer ${accion} a este usuario?`,
        buttons: [{
          text: 'Cancelar',
          role: 'cancel',
          handler: revertir
        }, {
          text: isChecked ? 'Activar' : 'Bloquear',
          role: isChecked ? undefined : 'destructive',
          handler: () => {
            _this4.cambiarStatus(status, _this4.cuenta.noCuenta).then(ok => {
              if (!ok) revertir();
            });
          }
        }]
      })).present();
    })();
  }
  changeInfo() {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const params = {
        idContacto: _this5.cuenta.idContacto,
        nombre: _this5.cuenta.nombre,
        apellidos: _this5.cuenta.apellidos,
        // correo: this.correo_m.trim(),
        correo: _this5.cuenta.correo,
        nombreComercial: _this5.nomComercial_m.trim(),
        idPerfil: _this5.cuenta.idPerfil
      };
      if (_this5.confirmando) return;
      _this5.confirmando = true;
      try {
        const confirm = yield _this5.alertCtrl.create({
          header: 'Actualizar Informacion',
          message: '¿Esta seguro de cambiar la información actual?',
          buttons: [{
            text: 'Cancelar',
            role: 'cancel'
          }, {
            text: 'Guardar',
            role: 'confirm'
          }]
        });
        yield confirm.present();
        const {
          role
        } = yield confirm.onDidDismiss();
        if (role === 'confirm') {
          const result = yield _this5.api.call('changeInfoRedPerfil', params, {
            base: 'new',
            loadingText: 'Actualizando Datos...'
          });
          if (!result) return; // error ya alertado
          _this5.commonUtils.mensajeAlert('Cambios Guardados', result.message, '/mi-red');
        }
      } finally {
        _this5.confirmando = false;
      }
    })();
  }
  transferir() {
    const params = {
      nombre: this.cuenta.nombre,
      noCuenta: this.cuenta.noCuenta,
      tae: this.cuenta.tae,
      cuentaID: this.cuenta.cuentaID,
      serv: this.cuenta.serv,
      saldost: this.cuenta.saldost,
      saldosv: this.cuenta.saldosv,
      'movi': 3
    };
    this.navCtrl.navigateRoot(['/mi-red/movimientos-red'], {
      queryParams: params
    });
  }
  detectChanged(event) {
    if (event.target.id == 'nomComercial') {
      this.nomComercial_m = event.target.value;
    } else if (event.target.id == 'correo') {
      this.correo_m = event.target.value;
    }
    this.nomComercial_m = this.nomComercial_m || this.cuenta.nomComercial;
    this.correo_m = this.correo_m || this.cuenta.correo;
    this.disabledBtn = !(this.cuenta.correo != this.correo_m || this.cuenta.nomComercial != this.nomComercial_m);
  }
  ngOnInit() {
    this.cambiarform = new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormGroup({
      numCuenta: new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.minLength(3), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.maxLength(30), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.pattern(this.commonUtils.nonWhitespaceRegExp)]),
      correo: new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.pattern(this.commonUtils.EMAILPATTERN), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.pattern(this.commonUtils.nonWhitespaceRegExp)])
    });
  }
}
_DetalleRedPage = DetalleRedPage;
_DetalleRedPage.ɵfac = function DetalleRedPage_Factory(t) {
  return new (t || _DetalleRedPage)(_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_angular_router__WEBPACK_IMPORTED_MODULE_10__.ActivatedRoute), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_12__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_12__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_12__.ToastController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_4__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_api_api_service__WEBPACK_IMPORTED_MODULE_5__.ApiService));
};
_DetalleRedPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdefineComponent"]({
  type: _DetalleRedPage,
  selectors: [["app-detalle-red"]],
  decls: 67,
  vars: 21,
  consts: [["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "", "text", "", 3, "click"], [1, "ion-text-md-center"], [1, "pt-4"], [3, "ngClass"], [1, "margin-sm-2", 2, "margin", "1.0em"], [1, "w100", "card"], ["size", "2", 1, "io-align-center"], ["src", "assets/icon/avatar.svg", "alt", "Foto de perfil", 1, "avatar", "avatar-44", "shadow", "rounded-50"], ["size", "7", 1, "ion-text-start", "pd0", "pd-0"], [1, "nomp", "fs-13"], ["size", "3", 1, "ion-text-center", "ion-align-items-center", "d-flex"], ["color", "success", "size", "small", "aria-label", "Cuenta activa", "labelPlacement", "stacked", "alignment", "center", 3, "ionChange", "checked"], ["size", "12", 1, "ion-text-center"], ["color", "primary"], ["name", "phone-portrait-outline"], ["name", "receipt-outline"], ["fill", "outline", "size", "small", 3, "click"], ["name", "cash-outline", "size", "medium", 1, "me-2"], ["size", "12", 1, "pt-2"], [1, "input"], ["position", "stacked", 1, "position-label-inside"], ["type", "text", "aria-label", "Nombre", 2, "color", "#b3b3b3", 3, "disabled"], ["size", "12"], ["id", "nomComercial", "type", "text", "aria-label", "Nombre Comercial", 3, "ionInput", "value", "disabled"], ["id", "correo", "type", "email", "disabled", "true", "aria-label", "Correo", 3, "ionChange", "value"], ["fill", "clear", "expand", "block", 3, "click"], ["name", "create-outline", "slot", "end"], [1, "fs-13"], ["expand", "block", 3, "click", "disabled"], ["name", "create-outline", 1, "me-2"], ["size", "12", "class", "ion-text-center", 4, "ngIf"], ["fill", "outline", "ion-button", "", "round", "", "icon-right", "", "expand", "block", 3, "click"]],
  template: function DetalleRedPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 0)(2, "ion-buttons", 1)(3, "ion-back-button", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function DetalleRedPage_Template_ion_back_button_click_3_listener() {
        return ctx.navCtrl.back();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](4, "ion-title", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](5, " Detalle usuario");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](6, "ion-content", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](7, "div", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](8, "div", 6)(9, "ion-grid")(10, "ion-row")(11, "div", 7)(12, "ion-row")(13, "ion-col", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](14, "img", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](15, "ion-col", 10)(16, "p", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](17);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](18, "p", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](19);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](20, "ion-col", 12)(21, "ion-toggle", 13);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ionChange", function DetalleRedPage_Template_ion_toggle_ionChange_21_listener($event) {
        return ctx.checkToggle($event);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](22, "Activa");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](23, "ion-col", 14)(24, "ion-chip", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](25, "ion-icon", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](26, "ion-label");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](27);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](28, "ion-chip", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](29, "ion-icon", 17);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](30, "ion-label");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](31);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](32, "ion-button", 18);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function DetalleRedPage_Template_ion_button_click_32_listener() {
        return ctx.transferir();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](33, "ion-icon", 19);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](34, " Transferir / Retirar ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](35, "ion-col", 20)(36, "ion-item", 21)(37, "ion-label", 22);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](38, " Nombre: ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](39, "ion-input", 23);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](40);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](41, "ion-col", 24)(42, "ion-item", 21)(43, "ion-label", 22);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](44, " Nombre Comercial: ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](45, "ion-input", 25);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ionInput", function DetalleRedPage_Template_ion_input_ionInput_45_listener($event) {
        return ctx.detectChanged($event);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](46, "ion-col", 24)(47, "ion-item", 21)(48, "ion-label", 22);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](49, " Corrreo: ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](50, "ion-input", 26);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ionChange", function DetalleRedPage_Template_ion_input_ionChange_50_listener($event) {
        return ctx.detectChanged($event);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](51, "ion-col", 24)(52, "ion-item", 21)(53, "ion-label", 22);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](54, " Comisi\u00F3n Asignada: ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](55, "ion-button", 27);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function DetalleRedPage_Template_ion_button_click_55_listener() {
        return ctx.changeComision();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](56);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpipe"](57, "slice");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](58, "ion-icon", 28);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](59, "ion-col", 24)(60, "ion-label", 29);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](61);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](62, "ion-col", 14)(63, "ion-button", 30);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function DetalleRedPage_Template_ion_button_click_63_listener() {
        return ctx.changeInformation();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](64, "ion-icon", 31);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](65);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](66, DetalleRedPage_ion_col_66_Template, 3, 0, "ion-col", 32);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](7);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngClass", "ds-top" + ctx.application);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](10);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"]("Cuenta: ", ctx.cuenta.noCuenta, "");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"]("ID: ", ("00000" + ctx.cuenta.cuentaID).slice(-6), "");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("checked", ctx.isChecked);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"]("TAE: $ ", ctx.cuenta.tae, "");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"]("Servicios: $", ctx.cuenta.serv, "");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("disabled", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate2"]("", ctx.cuenta.nombre, " ", ctx.cuenta.apellidos, "");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpropertyInterpolate"]("value", ctx.cuenta.nomComercial);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("disabled", ctx.form);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpropertyInterpolate"]("value", ctx.cuenta.correo);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"](" ", _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpipeBind3"](57, 17, ctx.cuenta.comisionActual, 0, 4), " % ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"]("Creado: ", ctx.cuenta.fecha, "");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("disabled", ctx.disabledBtn);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"](" ", ctx.estadoBtn, " ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.cancel);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_13__.NgClass, _angular_common__WEBPACK_IMPORTED_MODULE_13__.NgIf, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonChip, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonToggle, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.BooleanValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonBackButton, _angular_common__WEBPACK_IMPORTED_MODULE_13__.SlicePipe],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ })

}]);
//# sourceMappingURL=src_app_pages_user_mi-red_detalle-red_detalle-red_module_ts.js.map