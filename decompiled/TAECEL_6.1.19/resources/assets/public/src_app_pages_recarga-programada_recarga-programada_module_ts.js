"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_recarga-programada_recarga-programada_module_ts"],{

/***/ 24741:
/*!*******************************************************************************!*\
  !*** ./src/app/pages/recarga-programada/recarga-programada-routing.module.ts ***!
  \*******************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   RecargaProgramadaPageRoutingModule: () => (/* binding */ RecargaProgramadaPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _recarga_programada_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./recarga-programada.page */ 92327);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _RecargaProgramadaPageRoutingModule;




const routes = [{
  path: '',
  component: _recarga_programada_page__WEBPACK_IMPORTED_MODULE_0__.RecargaProgramadaPage
}, {
  path: 'detalle',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-node_modules_date-fns_esm_format_index_js-node_modules_date-fns_esm_parseISO_index_js"), __webpack_require__.e("default-node_modules_date-fns_esm_addMonths_index_js-node_modules_date-fns_esm_parse_index_js"), __webpack_require__.e("default-src_app_pages_recarga-programada_detalle_detalle-routing_module_ts"), __webpack_require__.e("src_app_pages_recarga-programada_detalle_detalle_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./detalle/detalle.module */ 62167)).then(m => m.DetallePageModule)
}, {
  path: 'nuevo',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-node_modules_date-fns_esm_format_index_js-node_modules_date-fns_esm_parseISO_index_js"), __webpack_require__.e("default-node_modules_date-fns_esm_addMonths_index_js-node_modules_date-fns_esm_parse_index_js"), __webpack_require__.e("default-src_app_pages_recarga-programada_nuevo_nuevo-routing_module_ts"), __webpack_require__.e("src_app_pages_recarga-programada_nuevo_nuevo_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./nuevo/nuevo.module */ 59991)).then(m => m.NuevoPageModule)
}];
class RecargaProgramadaPageRoutingModule {}
_RecargaProgramadaPageRoutingModule = RecargaProgramadaPageRoutingModule;
_RecargaProgramadaPageRoutingModule.ɵfac = function RecargaProgramadaPageRoutingModule_Factory(t) {
  return new (t || _RecargaProgramadaPageRoutingModule)();
};
_RecargaProgramadaPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _RecargaProgramadaPageRoutingModule
});
_RecargaProgramadaPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](RecargaProgramadaPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 8236:
/*!***********************************************************************!*\
  !*** ./src/app/pages/recarga-programada/recarga-programada.module.ts ***!
  \***********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   RecargaProgramadaPageModule: () => (/* binding */ RecargaProgramadaPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../shared/shared.module */ 93887);
/* harmony import */ var _recarga_programada_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./recarga-programada-routing.module */ 24741);
/* harmony import */ var _recarga_programada_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./recarga-programada.page */ 92327);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _RecargaProgramadaPageModule;




class RecargaProgramadaPageModule {}
_RecargaProgramadaPageModule = RecargaProgramadaPageModule;
_RecargaProgramadaPageModule.ɵfac = function RecargaProgramadaPageModule_Factory(t) {
  return new (t || _RecargaProgramadaPageModule)();
};
_RecargaProgramadaPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _RecargaProgramadaPageModule
});
_RecargaProgramadaPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _recarga_programada_routing_module__WEBPACK_IMPORTED_MODULE_1__.RecargaProgramadaPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](RecargaProgramadaPageModule, {
    declarations: [_recarga_programada_page__WEBPACK_IMPORTED_MODULE_2__.RecargaProgramadaPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _recarga_programada_routing_module__WEBPACK_IMPORTED_MODULE_1__.RecargaProgramadaPageRoutingModule]
  });
})();

/***/ }),

/***/ 92327:
/*!*********************************************************************!*\
  !*** ./src/app/pages/recarga-programada/recarga-programada.page.ts ***!
  \*********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   RecargaProgramadaPage: () => (/* binding */ RecargaProgramadaPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @angular/router */ 95072);

var _RecargaProgramadaPage;







function RecargaProgramadaPage_ion_grid_7_ion_col_2_Template(rf, ctx) {
  if (rf & 1) {
    const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](0, "ion-col", 9)(1, "ion-row", 10)(2, "ion-col", 11)(3, "h3", 12);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtext"](4, "Aviso");
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](5, "div", 13)(6, "h6");
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtext"](7, "Estimado Usuario, para el uso de este m\u00F3dulo debes de contar la verificaci\u00F3n de 2 pasos activada.");
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](8, "ion-col", 14)(9, "ion-button", 15);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵlistener"]("click", function RecargaProgramadaPage_ion_grid_7_ion_col_2_Template_ion_button_click_9_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵrestoreView"](_r1);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵresetView"](ctx_r1.activate2FA());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtext"](10, "Activar verificaci\u00F3n");
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]()()()();
  }
}
function RecargaProgramadaPage_ion_grid_7_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](0, "ion-grid", 7)(1, "ion-row");
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtemplate"](2, RecargaProgramadaPage_ion_grid_7_ion_col_2_Template, 11, 0, "ion-col", 8);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵproperty"]("ngIf", ctx_r1.programadas.length == 0);
  }
}
function RecargaProgramadaPage_ion_grid_8_ion_col_13_div_1_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](0, "div", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵlistener"]("click", function RecargaProgramadaPage_ion_grid_8_ion_col_13_div_1_Template_div_click_0_listener() {
      const item_r4 = _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵrestoreView"](_r3).$implicit;
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵnextContext"](3);
      return _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵresetView"](ctx_r1.goToEdit(item_r4));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](1, "ion-row")(2, "ion-col", 22)(3, "div", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelement"](4, "img", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](5, "ion-col", 25)(6, "ion-label")(7, "h3");
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtext"](8);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](9, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtext"](10);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](11, "p", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtext"](12, "Frecuencia: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](13, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtext"](14);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](15, "ion-badge", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtext"](16);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](17, "ion-col", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelement"](18, "ion-icon", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]()()();
  }
  if (rf & 2) {
    const item_r4 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵproperty"]("src", item_r4.logo, _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵsanitizeUrl"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtextInterpolate2"]("", item_r4.carrier, " - $", item_r4.monto, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtextInterpolate"](item_r4.referencia);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtextInterpolate"](item_r4.periodo);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵproperty"]("color", item_r4.color);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtextInterpolate"](item_r4.status);
  }
}
function RecargaProgramadaPage_ion_grid_8_ion_col_13_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](0, "ion-col", 9);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtemplate"](1, RecargaProgramadaPage_ion_grid_8_ion_col_13_div_1_Template, 19, 7, "div", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵproperty"]("ngForOf", ctx_r1.programadas);
  }
}
function RecargaProgramadaPage_ion_grid_8_ion_col_14_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](0, "ion-col", 9)(1, "ion-row", 10)(2, "ion-col", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelement"](3, "ion-icon", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](4, "ion-col", 30)(5, "h3", 12);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtext"](6, "No tienes ventas programadas");
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]()()()();
  }
}
function RecargaProgramadaPage_ion_grid_8_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](0, "ion-grid", 7)(1, "ion-row")(2, "ion-col", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtext"](3, " Programa una ");
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](4, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtext"](5, "venta");
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelement"](6, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtext"](7, " de tiempo aire, paquetes o giftcards ");
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](8, "ion-col", 17)(9, "ion-button", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelement"](10, "ion-icon", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtext"](11, "Agregar nueva");
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](12, "ion-row");
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtemplate"](13, RecargaProgramadaPage_ion_grid_8_ion_col_13_Template, 2, 1, "ion-col", 8)(14, RecargaProgramadaPage_ion_grid_8_ion_col_14_Template, 7, 0, "ion-col", 8);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵadvance"](13);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵproperty"]("ngIf", ctx_r1.programadas.length != 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵproperty"]("ngIf", ctx_r1.programadas.length == 0);
  }
}
function RecargaProgramadaPage_ion_infinite_scroll_9_Template(rf, ctx) {
  if (rf & 1) {
    const _r5 = _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](0, "ion-infinite-scroll", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵlistener"]("ionInfinite", function RecargaProgramadaPage_ion_infinite_scroll_9_Template_ion_infinite_scroll_ionInfinite_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵrestoreView"](_r5);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵresetView"](ctx_r1.doInfinite($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelement"](1, "ion-infinite-scroll-content");
    _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]();
  }
}
class RecargaProgramadaPage {
  constructor(storage, authService, loadingController, commonUtils, navCtrl, toastCtrl) {
    this.storage = storage;
    this.authService = authService;
    this.loadingController = loadingController;
    this.commonUtils = commonUtils;
    this.navCtrl = navCtrl;
    this.toastCtrl = toastCtrl;
    this.programadas = [];
    this.scroll = true;
    this.auth = 'nok';
  }
  ionViewWillEnter() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      yield _this.validate2FA();
    })();
  }
  validate2FA() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const [is2fa, FAvalue] = yield Promise.all([_this2.storage.get('is2fa'), _this2.storage.get('2FAvalue')]);
      if (is2fa == 1) {
        _this2.auth = 'ok';
        yield _this2.initGetProgramadas();
      } else {
        _this2.auth = 'nok';
      }
    })();
  }
  activate2FA() {
    this.navCtrl.navigateForward('/two-fa', {
      queryParams: {
        origin: 'perfil'
      }
    });
  }
  initGetProgramadas() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this3.loadingController.create({
        message: 'Cargando...'
      });
      try {
        loading.present();
        const [key, nip] = yield Promise.all([_this3.storage.get('key'), _this3.storage.get('nipc')]);
        const res = yield _this3.authService.postData(`key=${key}&nip=${nip}`, 'getRecargasProgramada');
        loading.dismiss();
        console.log('getProgramadas', res);
        if (!res.success) {
          return _this3.commonUtils.mensajeAlert('Error', res.message);
        }
        if (res.data.length > 0) {
          // 0: En Borrador, 1: Activada, 2: Pausada, 3: En Progreso, 4: Cancelada, 5: Terminada
          _this3.programadas = res.data.map(item => ({
            ...item,
            color: _this3.getColorForStatus(item.statusID)
          }));
          _this3.lastId = res.data[res.data.length - 1].id;
        }
      } catch (error) {
        console.error('getProgramadas', error);
        loading.dismiss();
      }
    })();
  }
  getProgramadas() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this4.loadingController.create({
        message: 'Cargando...'
      });
      try {
        loading.present();
        const [key, nip] = yield Promise.all([_this4.storage.get('key'), _this4.storage.get('nipc')]);
        console.log("lastID", _this4.lastId);
        const res = yield _this4.authService.postData(`key=${key}&nip=${nip}${_this4.lastId ? '&lastId=' + _this4.lastId : ''}`, 'getRecargasProgramada');
        loading.dismiss();
        console.log('getProgramadas', res);
        if (!res.success) {
          _this4.presentToast();
          _this4.scroll = false;
        }
        if (res.data.length > 0) {
          // 0: En Borrador, 1: Activada, 2: Pausada, 3: En Progreso, 4: Cancelada, 5: Terminada
          for (let item of res.data) {
            _this4.programadas.push({
              ...item,
              color: _this4.getColorForStatus(item.statusID)
            });
          }
          _this4.lastId = res.data[res.data.length - 1].id;
        } else {
          _this4.presentToast();
          _this4.scroll = false;
        }
      } catch (error) {
        console.error('getProgramadas', error);
        loading.dismiss();
      }
    })();
  }
  getColorForStatus(statusID) {
    switch (statusID) {
      case '0':
        return 'medium';
      case '1':
        return 'success';
      case '2':
      case '3':
        return 'warning';
      case '4':
        return 'danger';
      case '5':
        return 'primary';
      default:
        return '';
    }
  }
  goToEdit(item) {
    this.navCtrl.navigateForward(`/programada-detalle`, {
      queryParams: item
    });
  }
  doInfinite(infiniteScroll) {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      yield _this5.getProgramadas();
      yield infiniteScroll.target.complete();
    })();
  }
  presentToast() {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const toast = yield _this6.toastCtrl.create({
        message: 'No se encontraron mas recarcas programadas.',
        position: 'bottom',
        duration: 2500
      });
      toast.present();
    })();
  }
}
_RecargaProgramadaPage = RecargaProgramadaPage;
_RecargaProgramadaPage.ɵfac = function RecargaProgramadaPage_Factory(t) {
  return new (t || _RecargaProgramadaPage)(_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_1__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_5__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_3__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_6__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_5__.ToastController));
};
_RecargaProgramadaPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineComponent"]({
  type: _RecargaProgramadaPage,
  selectors: [["app-recarga-programada"]],
  decls: 10,
  vars: 5,
  consts: [["mode", "ios", 3, "translucent"], ["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "/inicio", "text", ""], [1, "pt-home", 3, "fullscreen"], ["class", "margin-sm-2", 4, "ngIf"], [3, "ionInfinite", 4, "ngIf"], [1, "margin-sm-2"], ["size", "12", 4, "ngIf"], ["size", "12"], [1, "ion-justify-content-center"], ["size", "12", 1, "ion-text-center", "pt-3"], [1, "text-color-theme"], [1, "pt-3"], ["size", "12", 1, "pt-4", "ion-text-center"], [3, "click"], ["size", "12", 1, "ion-text-center", "text-color-theme", "h6"], ["size", "12", 1, "ion-text-center", "mb-2"], ["expand", "block", "routerLink", "/programada-nueva"], ["slot", "start", "name", "add-outline"], ["role", "button", "tabindex", "0", "class", "card mb-1", 3, "click", 4, "ngFor", "ngForOf"], ["role", "button", "tabindex", "0", 1, "card", "mb-1", 3, "click"], ["size", "2", 1, "ion-align-self-center", "ion-justify-content-center", "d-flex"], [1, "avatar", "avatar-programadas", "shadow-sm", "rounded-10"], ["alt", "Logo del operador", 3, "src"], ["size", "7", 1, "ion-align-self-center"], [1, "fs-13", "mb-1"], ["size", "small", "id", "", "clear", "", 3, "color"], ["size", "3", 1, "ion-text-end", "ion-align-self-center"], ["name", "chevron-forward-outline", 1, "me-2"], ["size", "12", 1, "ion-text-center"], ["name", "alert-circle-outline", 1, "fs-40", "text-color-theme"], [3, "ionInfinite"]],
  template: function RecargaProgramadaPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](0, "ion-header", 0)(1, "ion-toolbar", 1)(2, "ion-buttons", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelement"](3, "ion-back-button", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](4, "ion-title");
      _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtext"](5, "Programar ventas");
      _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementStart"](6, "ion-content", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵtemplate"](7, RecargaProgramadaPage_ion_grid_7_Template, 3, 1, "ion-grid", 5)(8, RecargaProgramadaPage_ion_grid_8_Template, 15, 2, "ion-grid", 5)(9, RecargaProgramadaPage_ion_infinite_scroll_9_Template, 2, 0, "ion-infinite-scroll", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵelementEnd"]();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵproperty"]("translucent", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵproperty"]("fullscreen", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵproperty"]("ngIf", ctx.auth == "nok");
      _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵproperty"]("ngIf", ctx.auth == "ok");
      _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵproperty"]("ngIf", ctx.scroll);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_7__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_7__.NgIf, _ionic_angular__WEBPACK_IMPORTED_MODULE_5__.IonBadge, _ionic_angular__WEBPACK_IMPORTED_MODULE_5__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_5__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_5__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_5__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_5__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_5__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_5__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_5__.IonInfiniteScroll, _ionic_angular__WEBPACK_IMPORTED_MODULE_5__.IonInfiniteScrollContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_5__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_5__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_5__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_5__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_5__.IonBackButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_5__.RouterLinkDelegate, _angular_router__WEBPACK_IMPORTED_MODULE_8__.RouterLink],
  styles: [".avatar-programadas[_ngcontent-%COMP%] {\n  line-height: 44px;\n  height: 44px;\n  width: 44px;\n  display: flex;\n  align-items: center;\n}\n\n.avatar.avatar-programadas[_ngcontent-%COMP%]   img[_ngcontent-%COMP%] {\n  height: auto;\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvcGFnZXMvcmVjYXJnYS1wcm9ncmFtYWRhL3JlY2FyZ2EtcHJvZ3JhbWFkYS5wYWdlLnNjc3MiXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IkFBQUE7RUFDSSxpQkFBQTtFQUNBLFlBQUE7RUFDQSxXQUFBO0VBQ0EsYUFBQTtFQUNBLG1CQUFBO0FBQ0o7O0FBQ0E7RUFDSSxZQUFBO0FBRUoiLCJzb3VyY2VzQ29udGVudCI6WyIuYXZhdGFyLXByb2dyYW1hZGFze1xuICAgIGxpbmUtaGVpZ2h0OiA0NHB4O1xuICAgIGhlaWdodDogNDRweDtcbiAgICB3aWR0aDogNDRweDtcbiAgICBkaXNwbGF5OiBmbGV4O1xuICAgIGFsaWduLWl0ZW1zOiBjZW50ZXI7XG59XG4uYXZhdGFyLmF2YXRhci1wcm9ncmFtYWRhcyBpbWd7XG4gICAgaGVpZ2h0OiBhdXRvO1xuXG59Il0sInNvdXJjZVJvb3QiOiIifQ== */"]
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
//# sourceMappingURL=src_app_pages_recarga-programada_recarga-programada_module_ts.js.map