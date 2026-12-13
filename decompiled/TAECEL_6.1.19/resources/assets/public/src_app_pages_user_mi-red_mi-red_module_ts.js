"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_user_mi-red_mi-red_module_ts"],{

/***/ 85717:
/*!************************************************************!*\
  !*** ./src/app/pages/user/mi-red/mi-red-routing.module.ts ***!
  \************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   MiRedPageRoutingModule: () => (/* binding */ MiRedPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _mi_red_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./mi-red.page */ 53655);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _MiRedPageRoutingModule;




const routes = [{
  path: '',
  component: _mi_red_page__WEBPACK_IMPORTED_MODULE_0__.MiRedPage
}, {
  path: 'agregar-mired',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_user_mi-red_agregar-mired_agregar-mired_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./agregar-mired/agregar-mired.module */ 61651)).then(m => m.AgregarMiredPageModule)
}, {
  path: 'movimientos-red',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_user_mi-red_movimientos-red_movimientos-red_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./movimientos-red/movimientos-red.module */ 65363)).then(m => m.MovimientosRedPageModule)
}, {
  path: 'detalle-red',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_user_mi-red_detalle-red_detalle-red_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./detalle-red/detalle-red.module */ 10067)).then(m => m.DetalleRedPageModule)
}];
class MiRedPageRoutingModule {}
_MiRedPageRoutingModule = MiRedPageRoutingModule;
_MiRedPageRoutingModule.ɵfac = function MiRedPageRoutingModule_Factory(t) {
  return new (t || _MiRedPageRoutingModule)();
};
_MiRedPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _MiRedPageRoutingModule
});
_MiRedPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](MiRedPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 38108:
/*!****************************************************!*\
  !*** ./src/app/pages/user/mi-red/mi-red.module.ts ***!
  \****************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   MiRedPageModule: () => (/* binding */ MiRedPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _mi_red_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./mi-red-routing.module */ 85717);
/* harmony import */ var _mi_red_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./mi-red.page */ 53655);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _MiRedPageModule;




class MiRedPageModule {}
_MiRedPageModule = MiRedPageModule;
_MiRedPageModule.ɵfac = function MiRedPageModule_Factory(t) {
  return new (t || _MiRedPageModule)();
};
_MiRedPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _MiRedPageModule
});
_MiRedPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _mi_red_routing_module__WEBPACK_IMPORTED_MODULE_1__.MiRedPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](MiRedPageModule, {
    declarations: [_mi_red_page__WEBPACK_IMPORTED_MODULE_2__.MiRedPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _mi_red_routing_module__WEBPACK_IMPORTED_MODULE_1__.MiRedPageRoutingModule]
  });
})();

/***/ }),

/***/ 53655:
/*!**************************************************!*\
  !*** ./src/app/pages/user/mi-red/mi-red.page.ts ***!
  \**************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   MiRedPage: () => (/* binding */ MiRedPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../../../../environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! ../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/forms */ 34456);

var _MiRedPage;








function MiRedPage_ng_template_18_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-content", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " Comisi\u00F3n por defecto al dar de alta una cuenta. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function MiRedPage_ion_col_29_Template(rf, ctx) {
  if (rf & 1) {
    const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-col", 30)(1, "ion-card", 31)(2, "ion-card-content", 32)(3, "ion-item", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function MiRedPage_ion_col_29_Template_ion_item_click_3_listener() {
      const r_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r1).$implicit;
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r2.navigateToDetails(r_r2));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](4, "ion-avatar", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](5, "img", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](6, "ion-badge", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](8, "ion-label", 37)(9, "h3");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](10);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](11, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](12);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](13, "p", 38);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](14, "Saldo TAE: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](15, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](16);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](17, "p", 38);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](18, "Saldo Servicios: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](19, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](20);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()()()()();
  }
  if (rf & 2) {
    const r_r2 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpropertyInterpolate"]("color", r_r2.color);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpropertyInterpolate"]("id", r_r2.color);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate"](r_r2.status);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate2"]("", r_r2.nombre, " ", r_r2.apellidos, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate1"]("ID: ", ("00000" + r_r2.cuentaID).slice(-6), "");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate"](r_r2.tae);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate"](r_r2.serv);
  }
}
function MiRedPage_ion_infinite_scroll_30_Template(rf, ctx) {
  if (rf & 1) {
    const _r4 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-infinite-scroll", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("ionInfinite", function MiRedPage_ion_infinite_scroll_30_Template_ion_infinite_scroll_ionInfinite_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r4);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r2.doInfinite($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](1, "ion-infinite-scroll-content");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
class MiRedPage {
  constructor(navCtrl, storage, alertCtrl, authService, loadingCtrl, commonUtils) {
    this.navCtrl = navCtrl;
    this.storage = storage;
    this.alertCtrl = alertCtrl;
    this.authService = authService;
    this.loadingCtrl = loadingCtrl;
    this.commonUtils = commonUtils;
    this.red = [];
    this.scroll = true;
    this.estadoBtn = 'Cambiar';
    this.inputActive = true;
    this.comi = '';
    this.listaCargada = true;
    this.lastCuenta = 0;
    this.application = _environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
  }
  ionViewWillEnter() {
    this.listaCargada = true;
    this.lastCuenta = 0;
    this.obtenerLista();
  }
  obtenerLista() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (lastId = '0') {
      const loading = yield _this.loadingCtrl.create({
        message: 'Cargando...',
        backdropDismiss: false
      });
      try {
        const [key, nip] = yield Promise.all([_this.storage.get('key'), _this.storage.get('nipc')]);
        loading.present();
        const uri = _this.commonUtils.buildQueryParams({
          key,
          nip,
          last: lastId,
          version: 2
        });
        const result = yield _this.authService.postData2(uri, 'getMiRed');
        console.log(result);
        if (!result.success) {
          loading.dismiss();
          _this.commonUtils.mensajeAlert('Validación', `Error: ${result.error} - ${result.message}`, '/inicio');
          return;
        }
        _this.responseData = result.data;
        _this.comisionPadre = _this.responseData.InfoPrin.comisiones[0].comision;
        _this.comision = _this.responseData.InfoPrin.comisiones[0].def_comision;
        if (_this.inputActive) _this.comi = _this.comision;
        if (_this.responseData.miRed.length == 0) {
          _this.scroll = false;
          loading.dismiss();
          return;
        }
        yield _this.addRedItem(_this.responseData.miRed);
        if (_this.listaCargada == true) {
          loading.dismiss();
        }
      } catch (error) {
        console.error('Error en obtenerLista', error);
        loading.dismiss();
        const message = error.message || 'Error al Obtener red del perfil,<br>Intentalo de Nuevo';
        _this.commonUtils.mensajeAlert('Ups... ocurrio un error', message, '/inicio');
      }
    }).apply(this, arguments);
  }
  getStatus(status) {
    const statusMap = {
      '1': {
        status: 'Activo',
        color: 'success'
      },
      '2': {
        status: 'Bloqueado',
        color: 'danger'
      }
    };
    const defaultStatus = {
      status: 'N.C.',
      color: 'primary'
    };
    const selectedStatus = statusMap[status] || defaultStatus;
    Object.assign(this, selectedStatus);
  }
  agregarContacto() {
    this.navCtrl.navigateRoot('/mi-red/agregar-mired');
  }
  refresh(refresher) {
    this.red = [];
    this.scroll = true;
    this.obtenerLista();
    refresher.target.complete();
    this.listaCargada = true;
    this.lastCuenta = 0;
  }
  changeComision(data) {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (data == 'Cambiar') {
        _this2.inputActive = false;
        _this2.estadoBtn = 'Guardar';
      } else {
        _this2.inputActive = true;
        _this2.estadoBtn = 'Guardando...';
        if (parseFloat(_this2.comi) === parseFloat(String(_this2.comision))) {
          _this2.commonUtils.mensajeAlert('Alerta', 'Debe ingresar una comisión diferente. Actualmente su comisión es: ' + _this2.comision);
        } else if (parseFloat(_this2.comi) > parseFloat(_this2.comisionPadre)) {
          _this2.commonUtils.mensajeAlert('Alerta', 'La comision debe ser menor que la comisión Padre. \n Comision Padre: ' + _this2.comisionPadre);
          _this2.comi = _this2.comision;
        } else {
          const loading = yield _this2.loadingCtrl.create({
            message: 'Cargando...'
          });
          try {
            loading.present();
            const [key, nip] = yield Promise.all([_this2.storage.get('key'), _this2.storage.get('nipc')]);
            const uri = _this2.commonUtils.buildQueryParams({
              key,
              nip,
              comision: _this2.comi
            });
            const response = yield _this2.authService.postData2(uri, 'changeComisionDef');
            loading.dismiss();
            if (response.success == true) {
              _this2.commonUtils.mensajeAlert('Alerta', response.message + '\n <br> Esta comisión se aplicará a los nuevos contactos a partir de esta modificación');
            } else {
              _this2.comi = _this2.comision;
              _this2.commonUtils.mensajeAlert('Error', response.message);
            }
          } catch (error) {
            loading.dismiss();
            console.error('Error en changeComision', error);
            _this2.commonUtils.mensajeAlert('Ups... ocurrio un error', 'Error al cambiar la comisión, intentalo de nuevo');
          }
        }
        _this2.estadoBtn = 'Cambiar';
      }
    })();
  }
  doInfinite(infiniteScroll) {
    setTimeout(() => {
      const lastId = this.red[this.red.length - 1].cuentaID;
      if (this.listaCargada == true) {
        this.listaCargada = false;
        this.obtenerLista(this.lastCuenta + '');
      }
      infiniteScroll.target.complete();
    }, 500);
  }
  addRedItem(items) {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this3.loadingCtrl.create({
        message: 'Cargando...',
        backdropDismiss: false
      });
      console.log('items Red', items);
      items.forEach(miRedItem => {
        _this3.getStatus(miRedItem.status);
        if (_this3.lastCuenta == 0 || _this3.lastCuenta > parseFloat(miRedItem.cuentaID)) {
          console.log('no error ---->' + _this3.lastCuenta + 'error', parseFloat(miRedItem.cuentaID), miRedItem);
          _this3.red.push({
            ...miRedItem,
            nomComercial: miRedItem.Comercio.nomComercial,
            idPerfil: miRedItem.Comercio.idPerfil,
            status: _this3.status,
            color: _this3.color,
            tae: _this3.commonUtils.truncateDecimals(miRedItem.bolsa[0].saldo, 2),
            serv: _this3.commonUtils.truncateDecimals(miRedItem.bolsa[1].saldo, 2)
          });
        } else {
          console.log('Ocurrio un error al realizar la carga', 'last:', _this3.lastCuenta, 'miRedItem.cuentaID', miRedItem.cuentaID, miRedItem);
          loading.dismiss();
        }
        if (miRedItem.Comercio.nomComercial == items[items.length - 1].Comercio.nomComercial) {
          _this3.listaCargada = true;
          _this3.lastCuenta = parseFloat(miRedItem.cuentaID);
          loading.dismiss();
        }
      });
      _this3.mostrados = _this3.red.length;
    })();
  }
  navigateToDetails(cuenta) {
    const params = {
      ...cuenta,
      saldost: this.responseData.InfoPrin.tae,
      saldosv: this.responseData.InfoPrin.servicios,
      comisionPadre: this.comision
    };
    this.navCtrl.navigateRoot(['/mi-red/detalle-red'], {
      animated: true,
      animationDirection: 'forward',
      queryParams: params
    });
  }
  buscar() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const alert = yield _this4.alertCtrl.create({
        header: 'Buscar por:',
        inputs: [{
          name: 'rfecha',
          type: 'radio',
          label: 'Fecha',
          value: 'fecha',
          checked: false
        }, {
          name: 'rCuentaID',
          type: 'radio',
          label: 'CuentaID/Telefono',
          value: 'cuenta',
          checked: false
        }, {
          name: 'rCorreo',
          type: 'radio',
          label: 'Correo',
          value: 'mail',
          checked: false
        }],
        buttons: [{
          text: 'Cancelar',
          role: 'cancel'
        }, {
          text: 'Continuar',
          handler: function () {
            var _ref = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (data) {
              _this4.showPromt(data);
            });
            return function handler(_x) {
              return _ref.apply(this, arguments);
            };
          }()
        }]
      });
      yield alert.present();
    })();
  }
  showPromt(data) {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      let inputType;
      let headerText;
      if (data === 'fecha') {
        inputType = 'date';
        headerText = 'Buscar por Fecha';
      } else if (data === 'mail') {
        inputType = 'email';
        headerText = 'Buscar por Correo';
      } else {
        inputType = 'number';
        headerText = 'Buscar por CuentaID/Telefono';
      }
      const resByData = yield _this5.alertCtrl.create({
        header: headerText,
        cssClass: 'prompr_alert',
        inputs: [{
          name: 'filtro',
          type: inputType
        }],
        buttons: [{
          text: 'Cancelar',
          role: 'cancel'
        }, {
          text: 'Buscar',
          handler: function () {
            var _ref2 = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (data1) {
              yield _this5.requestSearch(data, data1);
            });
            return function handler(_x2) {
              return _ref2.apply(this, arguments);
            };
          }()
        }]
      });
      yield resByData.present();
    })();
  }
  requestSearch(data, data1) {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this6.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        yield loading.present();
        const [key, nip] = yield Promise.all([_this6.storage.get('key'), _this6.storage.get('nipc')]);
        const uri = _this6.commonUtils.buildQueryParams({
          key,
          nip,
          tipo: data,
          filtro: data1.filtro
        });
        const result = yield _this6.authService.postData2(uri, 'buscarContactoRed');
        loading.dismiss();
        _this6.responseData = result;
        if (_this6.responseData.success == false) {
          _this6.commonUtils.mensajeAlert('Validación', 'No se encontraron datos con esos filtros de busqueda');
        } else {
          _this6.listaCargada = true;
          _this6.lastCuenta = 0;
          _this6.red = [];
          _this6.comision = _this6.responseData.data.InfoPrin.comisionPadre;
          const miRed = _this6.responseData.data.miRed;
          _this6.responseData = _this6.responseData.data;
          _this6.addRedItem(miRed);
        }
      } catch (error) {
        loading.dismiss();
        console.error('Error en buscar', error);
        const message = error.message || 'Error al Obtener red del perfil,<br>Intentalo de Nuevo';
        _this6.commonUtils.mensajeAlert('Ups... ocurrio un error', message);
      }
    })();
  }
}
_MiRedPage = MiRedPage;
_MiRedPage.ɵfac = function MiRedPage_Factory(t) {
  return new (t || _MiRedPage)(_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_6__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_2__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_7__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_3__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_7__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_4__.commonUtilsProvider));
};
_MiRedPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineComponent"]({
  type: _MiRedPage,
  selectors: [["app-mi-red"]],
  decls: 39,
  vars: 7,
  consts: [["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "/inicio", "text", ""], [1, "ion-text-md-center"], ["slot", "end", 1, "indicatorUser"], ["slot", "start", 1, "red-note"], [1, "pt-home"], ["slot", "fixed", 3, "ionRefresh"], [1, "margin-sm-2"], [1, "w100"], ["fill", "clear", "size", "small", "id", "left-start", "aria-label", "Ayuda", 1, "red-help"], ["name", "help-circle-outline", "color", "primary"], ["trigger", "left-start", "side", "left", "alignment", "start"], ["size", "12"], [1, "fw-normal", "text-color-theme", "mx-2"], ["size", "8", 1, "ion-text-center", "ion-align-self-center"], ["type", "tel", "placeholder", "Comision Actual: 0.00 %", "aria-label", "Comision Actual: 0.00 %", 1, "red-input", "mx-2", 3, "ngModelChange", "disabled", "ngModel"], ["size", "4", 1, "ion-text-center", "ion-align-self-center"], ["fill", "clear", 1, "m-auto1", 3, "click", "disabled"], ["size", "12", "sizeMd", "6", 4, "ngFor", "ngForOf"], [3, "ionInfinite", 4, "ngIf"], ["slot", "fixed", "vertical", "bottom", "horizontal", "end"], ["aria-label", "M\u00E1s acciones"], ["name", "chevron-up-circle"], ["side", "top"], ["aria-label", "Agregar contacto", 3, "click"], ["color", "secondary", "name", "add-outline"], ["aria-label", "Buscar", 3, "click"], ["color", "primary", "name", "search"], [1, "ion-padding", 2, "font-size", "13px"], ["size", "12", "sizeMd", "6"], [1, "red-card"], [1, "card-content"], ["button", "", "detail", "true", 1, "nobg", 3, "click"], ["slot", "start", 1, "ion-text-center", "mb-2"], ["src", "assets/icon/avatar.svg", "alt", "Foto de perfil"], ["size", "small", 1, "red-badge", 3, "color", "id"], [1, "label"], [1, "fs-13"], [3, "ionInfinite"]],
  template: function MiRedPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 0)(2, "ion-buttons", 1);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](3, "ion-back-button", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](4, "ion-title", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](5, "Mi Red");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](6, "ion-buttons", 4)(7, "ion-note", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](8);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](9, "ion-content", 6)(10, "ion-refresher", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("ionRefresh", function MiRedPage_Template_ion_refresher_ionRefresh_10_listener($event) {
        return ctx.refresh($event);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](11, "ion-refresher-content");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](12, "ion-grid")(13, "ion-row", 8)(14, "ion-card", 9)(15, "ion-button", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](16, "ion-icon", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](17, "ion-popover", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](18, MiRedPage_ng_template_18_Template, 2, 0, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](19, "ion-row")(20, "ion-col", 13)(21, "p", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](22, "Comisi\u00F3n predeterminada");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](23, "ion-col", 15)(24, "ion-input", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayListener"]("ngModelChange", function MiRedPage_Template_ion_input_ngModelChange_24_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayBindingSet"](ctx.comi, $event) || (ctx.comi = $event);
        return $event;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](25, "ion-col", 17)(26, "ion-button", 18);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function MiRedPage_Template_ion_button_click_26_listener() {
        return ctx.changeComision(ctx.estadoBtn);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](27);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](28, "ion-row");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](29, MiRedPage_ion_col_29_Template, 21, 8, "ion-col", 19);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](30, MiRedPage_ion_infinite_scroll_30_Template, 2, 0, "ion-infinite-scroll", 20);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](31, "ion-fab", 21)(32, "ion-fab-button", 22);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](33, "ion-icon", 23);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](34, "ion-fab-list", 24)(35, "ion-fab-button", 25);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function MiRedPage_Template_ion_fab_button_click_35_listener() {
        return ctx.agregarContacto();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](36, "ion-icon", 26);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](37, "ion-fab-button", 27);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function MiRedPage_Template_ion_fab_button_click_37_listener() {
        return ctx.buscar();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](38, "ion-icon", 28);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](8);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate1"]("Mostrados:", ctx.mostrados, "");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](16);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("disabled", ctx.inputActive);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayProperty"]("ngModel", ctx.comi);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("disabled", ctx.estadoBtn === "Guardando...");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate1"](" ", ctx.estadoBtn, " ");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngForOf", ctx.red);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.scroll);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_8__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_8__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.NgModel, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonAvatar, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonBadge, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonCardContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonFab, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonFabButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonFabList, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonInfiniteScroll, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonInfiniteScrollContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonNote, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonRefresher, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonRefresherContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonPopover, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonBackButton],
  styles: [".ion-color-hola[_ngcontent-%COMP%] {\n  --ion-color-base: var(--ion-color-hola, #43413e) !important;\n  --ion-color-base-rgb: var(--ion-color-hola-rgb, 235, 68, 90) !important;\n  --ion-color-contrast: var(--ion-color-hola-contrast, #fff) !important;\n  --ion-color-contrast-rgb: var(--ion-color-hola-contrast-rgb, 255, 255, 255) !important;\n  --ion-color-shade: var(--ion-color-hola-shade, #6c6768) !important;\n  --ion-color-tint: var(--ion-color-hola-tint, #bcb8b9) !important;\n}\n\n.card-content[_ngcontent-%COMP%] {\n  padding-top: 0%;\n  padding-bottom: 0%;\n  padding-left: 0.5rem;\n}\n\n.label[_ngcontent-%COMP%] {\n  margin-left: 1rem;\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvcGFnZXMvdXNlci9taS1yZWQvbWktcmVkLnBhZ2Uuc2NzcyJdLCJuYW1lcyI6W10sIm1hcHBpbmdzIjoiQUFBQTtFQUNJLDJEQUFBO0VBQ0EsdUVBQUE7RUFDQSxxRUFBQTtFQUNBLHNGQUFBO0VBQ0Esa0VBQUE7RUFDQSxnRUFBQTtBQUNKOztBQUVBO0VBQ0ksZUFBQTtFQUNBLGtCQUFBO0VBQ0Esb0JBQUE7QUFDSjs7QUFFQTtFQUNFLGlCQUFBO0FBQ0YiLCJzb3VyY2VzQ29udGVudCI6WyIuaW9uLWNvbG9yLWhvbGEge1xuICAgIC0taW9uLWNvbG9yLWJhc2U6IHZhcigtLWlvbi1jb2xvci1ob2xhLCAjNDM0MTNlKSAhaW1wb3J0YW50O1xuICAgIC0taW9uLWNvbG9yLWJhc2UtcmdiOiB2YXIoLS1pb24tY29sb3ItaG9sYS1yZ2IsIDIzNSwgNjgsIDkwKSAhaW1wb3J0YW50O1xuICAgIC0taW9uLWNvbG9yLWNvbnRyYXN0OiB2YXIoLS1pb24tY29sb3ItaG9sYS1jb250cmFzdCwgI2ZmZikgIWltcG9ydGFudDtcbiAgICAtLWlvbi1jb2xvci1jb250cmFzdC1yZ2I6IHZhcigtLWlvbi1jb2xvci1ob2xhLWNvbnRyYXN0LXJnYiwgMjU1LCAyNTUsIDI1NSkgIWltcG9ydGFudDtcbiAgICAtLWlvbi1jb2xvci1zaGFkZTogdmFyKC0taW9uLWNvbG9yLWhvbGEtc2hhZGUsICM2YzY3NjgpICFpbXBvcnRhbnQ7XG4gICAgLS1pb24tY29sb3ItdGludDogdmFyKC0taW9uLWNvbG9yLWhvbGEtdGludCwgI2JjYjhiOSkgIWltcG9ydGFudDtcbn1cblxuLmNhcmQtY29udGVudCB7XG4gICAgcGFkZGluZy10b3A6IDAlO1xuICAgIHBhZGRpbmctYm90dG9tOiAwJTtcbiAgICBwYWRkaW5nLWxlZnQ6IDAuNXJlbTtcbn1cblxuLmxhYmVsIHtcbiAgbWFyZ2luLWxlZnQ6IDFyZW07XG59XG4iXSwic291cmNlUm9vdCI6IiJ9 */"]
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
//# sourceMappingURL=src_app_pages_user_mi-red_mi-red_module_ts.js.map