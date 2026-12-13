"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_reports_consult-reports_consult-reports_module_ts"],{

/***/ 3691:
/*!*********************************************************************************!*\
  !*** ./src/app/pages/reports/consult-reports/consult-reports-routing.module.ts ***!
  \*********************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ConsultReportsPageRoutingModule: () => (/* binding */ ConsultReportsPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _consult_reports_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./consult-reports.page */ 54013);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _ConsultReportsPageRoutingModule;




const routes = [{
  path: '',
  component: _consult_reports_page__WEBPACK_IMPORTED_MODULE_0__.ConsultReportsPage
}];
class ConsultReportsPageRoutingModule {}
_ConsultReportsPageRoutingModule = ConsultReportsPageRoutingModule;
_ConsultReportsPageRoutingModule.ɵfac = function ConsultReportsPageRoutingModule_Factory(t) {
  return new (t || _ConsultReportsPageRoutingModule)();
};
_ConsultReportsPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _ConsultReportsPageRoutingModule
});
_ConsultReportsPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](ConsultReportsPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 20906:
/*!*************************************************************************!*\
  !*** ./src/app/pages/reports/consult-reports/consult-reports.module.ts ***!
  \*************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ConsultReportsPageModule: () => (/* binding */ ConsultReportsPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _consult_reports_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./consult-reports-routing.module */ 3691);
/* harmony import */ var _consult_reports_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./consult-reports.page */ 54013);
/* harmony import */ var src_app_components_components_module__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/components/components.module */ 55553);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @angular/core */ 37580);
var _ConsultReportsPageModule;





class ConsultReportsPageModule {}
_ConsultReportsPageModule = ConsultReportsPageModule;
_ConsultReportsPageModule.ɵfac = function ConsultReportsPageModule_Factory(t) {
  return new (t || _ConsultReportsPageModule)();
};
_ConsultReportsPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineNgModule"]({
  type: _ConsultReportsPageModule
});
_ConsultReportsPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _consult_reports_routing_module__WEBPACK_IMPORTED_MODULE_1__.ConsultReportsPageRoutingModule, src_app_components_components_module__WEBPACK_IMPORTED_MODULE_3__.ComponentsModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵsetNgModuleScope"](ConsultReportsPageModule, {
    declarations: [_consult_reports_page__WEBPACK_IMPORTED_MODULE_2__.ConsultReportsPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _consult_reports_routing_module__WEBPACK_IMPORTED_MODULE_1__.ConsultReportsPageRoutingModule, src_app_components_components_module__WEBPACK_IMPORTED_MODULE_3__.ComponentsModule]
  });
})();

/***/ }),

/***/ 54013:
/*!***********************************************************************!*\
  !*** ./src/app/pages/reports/consult-reports/consult-reports.page.ts ***!
  \***********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ConsultReportsPage: () => (/* binding */ ConsultReportsPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var date_fns__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! date-fns */ 30417);
/* harmony import */ var date_fns__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! date-fns */ 58266);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/utils/menu */ 13562);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var src_app_services_api_api_service__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! src/app/services/api/api.service */ 46929);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _components_tabs_tabs_component__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! ../../../components/tabs/tabs.component */ 62075);

var _ConsultReportsPage;











function ConsultReportsPage_ion_searchbar_4_Template(rf, ctx) {
  if (rf & 1) {
    const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-searchbar", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("ionInput", function ConsultReportsPage_ion_searchbar_4_Template_ion_searchbar_ionInput_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵrestoreView"](_r1);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵresetView"](ctx_r1.getItems($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function ConsultReportsPage_ion_title_5_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-title", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, "Compras");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function ConsultReportsPage_div_15_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](1, "img", 23)(2, "br")(3, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](4, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](5, "No se encontr\u00F3 ninguna compra");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("src", "assets/icon/empty/purchase-" + ctx_r1.application + ".png", _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵsanitizeUrl"]);
  }
}
function ConsultReportsPage_ion_card_16_ion_badge_20_Template(rf, ctx) {
  if (rf & 1) {
    const _r5 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-badge", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function ConsultReportsPage_ion_card_16_ion_badge_20_Template_ion_badge_click_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵrestoreView"](_r5);
      const item_r4 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]().$implicit;
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵresetView"](ctx_r1.changeBag(item_r4.Movimiento, item_r4.tipo_bolsa, $event, item_r4.Bolsa));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](1, "ion-icon", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](2, " Cambiar bolsa");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function ConsultReportsPage_ion_card_16_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-card", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function ConsultReportsPage_ion_card_16_Template_ion_card_click_0_listener() {
      const item_r4 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵrestoreView"](_r3).$implicit;
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵresetView"](ctx_r1.detail(item_r4));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](1, "ion-grid")(2, "ion-row")(3, "ion-col", 25)(4, "p", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](6, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](8, "p", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](9);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](10, "ion-col", 29)(11, "span", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](12);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](13, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](14, "span", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](15);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](16, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](17, "ion-badge", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](18);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](19, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](20, ConsultReportsPage_ion_card_16_ion_badge_20_Template, 3, 0, "ion-badge", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()()();
  }
  if (rf & 2) {
    const item_r4 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate1"]("# Mov.", item_r4.Movimiento, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate2"]("", item_r4.Tipo, " | ", item_r4.Bolsa, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](item_r4.Fecha_registro);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate1"]("Cantidad: ", item_r4.Cantidad, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate1"]("Unidades: ", item_r4.Unidades, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵpropertyInterpolate"]("color", item_r4.colorIcon);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](item_r4.Status);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", item_r4.avaibleChanges);
  }
}
function ConsultReportsPage_ion_infinite_scroll_17_Template(rf, ctx) {
  if (rf & 1) {
    const _r6 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-infinite-scroll", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("ionInfinite", function ConsultReportsPage_ion_infinite_scroll_17_Template_ion_infinite_scroll_ionInfinite_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵrestoreView"](_r6);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵresetView"](ctx_r1.doInfinite($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](1, "ion-infinite-scroll-content");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function ConsultReportsPage_ng_template_19_Template(rf, ctx) {
  if (rf & 1) {
    const _r7 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-content")(1, "ion-datetime", 37, 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("ionChange", function ConsultReportsPage_ng_template_19_Template_ion_datetime_ionChange_1_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵrestoreView"](_r7);
      const date_r8 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵreference"](2);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵresetView"](ctx_r1.confirm(date_r8.value));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("max", ctx_r1.maxDate)("showDefaultButtons", true);
  }
}
class ConsultReportsPage {
  constructor(alertCtrl, navCtrl, authService, storage, menuProvider, modalCtrl, commonUtils, loadingCtrl, toastCtrl, api) {
    this.alertCtrl = alertCtrl;
    this.navCtrl = navCtrl;
    this.authService = authService;
    this.storage = storage;
    this.menuProvider = menuProvider;
    this.modalCtrl = modalCtrl;
    this.commonUtils = commonUtils;
    this.loadingCtrl = loadingCtrl;
    this.toastCtrl = toastCtrl;
    this.api = api;
    this.showMsgEmpty = false;
    this.showSearchBar = false;
    this.noRefresh = false;
    this.items = [];
    this.itemsFilter = this.items;
    this.iconSearch = 'search';
    this.scroll = true;
    this.maxDate = (0,date_fns__WEBPACK_IMPORTED_MODULE_9__["default"])(new Date(), 'yyyy-MM-dd');
    // Sube con cada consulta nueva (inicio o fecha): las respuestas de una consulta anterior se descartan.
    this.consulta = 0;
    this.iniciada = false;
    this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      yield Promise.all([_this.storage.remove('detalleCompra'), _this.storage.remove('comprasDesactualizadas')]);
      [_this.key, _this.nip] = yield Promise.all([_this.storage.get('key'), _this.storage.get('nipc')]);
      _this.iniciada = true;
      yield _this.initItems();
    })();
  }
  // Al volver del detalle (la página sigue en la pila): solo recarga si ahí se cambió la bolsa.
  ionViewWillEnter() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (!_this2.iniciada || !(yield _this2.storage.get('comprasDesactualizadas'))) return;
      yield _this2.storage.remove('comprasDesactualizadas');
      _this2.scroll = true;
      yield _this2.initItems();
    })();
  }
  setReports(reports, agregar = false) {
    this.items = agregar ? this.itemsFilter : [];
    this.showMsgEmpty = !(reports.length > 0);
    for (let i = 0; i < reports.length; i++) {
      switch (reports[i].Status.trim()) {
        case 'En revisión':
          reports[i].colorIcon = 'warning';
          break;
        case 'Aplicado':
        case 'Aplicado Azteca':
          reports[i].colorIcon = 'success';
          break;
        case 'Cancelado':
        case 'Rechazado':
          reports[i].colorIcon = 'danger';
          break;
        default:
          break;
      }
      reports[i].mov = reports[i].Bolsa == 'Tiempo Aire';
      reports[i].avaibleChanges = reports[i].statusID != 1 ? false : this.validChanges(reports[i].Fecha_registro);
      this.items.push(reports[i]);
    }
    this.itemsFilter = this.items;
  }
  validChanges(date) {
    const formatDate = new Date(date);
    const today = new Date();
    const diffTime = Math.abs(today.getTime() - formatDate.getTime());
    const diffHours = Math.ceil(diffTime / (1000 * 60 * 60));
    return diffHours < 24;
  }
  initItems() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this3.consulta++;
      if (_this3.noRefresh) {
        console.log('entra noRefresh XX', _this3.noRefresh);
        _this3.noRefresh = false;
        const reports = yield _this3.storage.get('ultReports');
        if (!reports) {
          _this3.showMsgEmpty = true;
          return;
        }
        _this3.setReports(reports);
        return;
      }
      const params = `key=${_this3.key}&nip=${_this3.nip}`;
      yield _this3.callbuyService(params, 'ultimasCompras', false);
    })();
  }
  /**
   * Metodo que consume api para obtener reportes de compras
   * @param {string} uri parametros para consumir el servicio
   * @param {string} typeReport - Tipo de reporte ('ComprasXfecha', 'ultimasCompras' o null).
   * @param {boolean} loadStorage página siguiente (al bajar): se agrega a la lista y al storage, sin cargador de pantalla completa
   * @param {number} consulta valor de this.consulta al pedir; si cambió al llegar la respuesta, se descarta
   */
  callbuyService(_x, _x2, _x3) {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (uri, typeReport, loadStorage, consulta = _this4.consulta) {
      try {
        const result = loadStorage ? yield _this4.authService.postData(uri, 'getReportsApp') : yield _this4.authService.postDataLoading(uri, 'getReportsApp');
        if (consulta !== _this4.consulta) return;
        if (result.success == false) {
          _this4.commonUtils.mensajeAlert('Validación', 'Error ' + result.error + ':' + result.message, '/inicio');
        } else {
          console.log('Reportes: ', result.data);
          if (result.data.length > 0) {
            let reports = result.data;
            if (typeReport) yield _this4.storage.set('tipoReporte', typeReport);
            if (loadStorage) {
              reports = yield _this4.storage.get('ultReports');
              if (consulta !== _this4.consulta) return;
              reports = [].concat(reports, result.data);
              console.log('Actualizando Cache de Reportes');
            }
            yield _this4.storage.set('ultReports', reports);
            _this4.setReports(loadStorage ? result.data : reports, loadStorage);
          } else {
            _this4.showMsgEmpty = !(_this4.items.length > 0);
            const toast = yield _this4.toastCtrl.create({
              message: 'No hay más resultados',
              duration: 2000,
              position: 'bottom'
            });
            toast.present();
            _this4.scroll = false;
          }
        }
      } catch (error) {
        console.error('error: ', error);
        const message = error.message || 'Error al Obtener Reportes<br>Intentalo de Nuevo';
        _this4.commonUtils.mensajeAlert('Error:', message, '/inicio');
      }
    }).apply(this, arguments);
  }
  showMenu() {
    this.menuProvider.showMenu();
  }
  detail(datos) {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log('Datos de Compra', datos);
      yield _this5.storage.set('detalleCompra', datos);
      _this5.navCtrl.navigateForward(['/detail-report', {
        CompraID: datos.Movimiento
      }]);
    })();
  }
  getItems(ev) {
    const val = ev.target.value.trim().toLowerCase();
    console.log("Valor del filtro: ", val);
    if (val != '') {
      this.items = this.itemsFilter.filter(item => {
        return item.Cantidad.toLowerCase().indexOf(val) > -1 || item.Movimiento.toLowerCase().indexOf(val) > -1;
      });
      this.showMsgEmpty = !(this.items.length > 0);
    } else {
      this.noRefresh = true;
      this.initItems();
    }
  }
  confirm(date) {
    const fecha = (0,date_fns__WEBPACK_IMPORTED_MODULE_9__["default"])((0,date_fns__WEBPACK_IMPORTED_MODULE_10__["default"])(date), 'yyyy-MM-dd');
    console.log('Fecha de pago:', fecha);
    this.show(fecha);
    this.modalCtrl.dismiss({
      'dismissed': true
    });
  }
  show(date) {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this6.consulta++;
      yield _this6.storage.remove('ultReports');
      const params = `key=${_this6.key}&nip=${_this6.nip}&fecha=${date}`;
      _this6.fechaFiltro = date;
      _this6.itemsFilter = _this6.items = [];
      _this6.scroll = true;
      _this6.callbuyService(params, 'ComprasXfecha', false);
    })();
  }
  refresh(refresher) {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this7.scroll = true;
      yield _this7.initItems();
      refresher.target.complete();
    })();
  }
  displaySearchBar() {
    this.showSearchBar = !this.showSearchBar;
    this.iconSearch = this.showSearchBar ? 'close' : 'search';
    // Descarta la página que venga en camino; al cerrar se vuelve a pedir desde el último de itemsFilter.
    if (this.showSearchBar) {
      this.consulta++;
    } else {
      this.items = this.itemsFilter;
      this.showMsgEmpty = !this.items.length;
    }
  }
  porMovimiento(_index, item) {
    return item.Movimiento;
  }
  // complete() solo con la respuesta en mano: si se llama sin ella, el disparador se rearma y repite la página.
  doInfinite(infiniteScroll) {
    var _this8 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      var _this8$itemsFilter;
      const consulta = _this8.consulta;
      const lastId = (_this8$itemsFilter = _this8.itemsFilter[_this8.itemsFilter.length - 1]) === null || _this8$itemsFilter === void 0 ? void 0 : _this8$itemsFilter.Movimiento;
      console.log("Disparador: infiniteScroll", lastId);
      const tipoRep = yield _this8.storage.get('tipoReporte');
      const porFecha = tipoRep == 'ComprasXfecha' && _this8.fechaFiltro;
      if (lastId && consulta === _this8.consulta && (tipoRep == 'ultimasCompras' || porFecha)) {
        let params = `key=${_this8.key}&nip=${_this8.nip}&lastId=${lastId}`;
        if (porFecha) params += `&fecha=${_this8.fechaFiltro}`;
        yield _this8.callbuyService(params, null, true, consulta);
      }
      infiniteScroll.target.complete();
    })();
  }
  /**
   * Funcion para cambio de bolsa aplicada al movimiento
   * @param idMov id del movimiento
   * @param bolsa bolsa actual del movimiento
  */
  changeBag(idMov, bolsa, event, bolsa_str) {
    var _this9 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      event.stopPropagation();
      console.log('changeBag', idMov, bolsa);
      const bolsaCambio = bolsa_str == 'Tiempo Aire' ? 'Servicios' : 'Tiempo Aire';
      const confirm = yield _this9.confirmChangeBag(idMov, bolsaCambio);
      if (!confirm) return;
      const res = yield _this9.api.call('cambioBolsa', {
        idMov,
        bolsa
      }, {
        loadingText: 'Cargando...'
      });
      if (!res) return; // error ya alertado
      _this9.commonUtils.mensajeAlert('Cambio de Bolsa', res.message);
    })();
  }
  confirmChangeBag(idMov, bolsaCambio) {
    var _this0 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const alert = yield _this0.alertCtrl.create({
        header: 'Cambio de Bolsa',
        message: `¿Estás seguro de cambiar la bolsa del movimiento #${idMov} a ${bolsaCambio}? \nEl cambio de bolsa no se puede deshacer.`,
        buttons: [{
          text: 'Politicas',
          handler: () => {
            window.location.href = 'https://taecel.com/portal/politicas-de-devolucion';
          }
        }, {
          text: 'Cancelar',
          role: 'cancel',
          handler: () => false
        }, {
          text: 'Cambiar',
          role: 'destructive',
          handler: () => true
        }]
      });
      alert.present();
      const result = yield alert.onDidDismiss();
      return (result === null || result === void 0 ? void 0 : result.role) == 'destructive';
    })();
  }
}
_ConsultReportsPage = ConsultReportsPage;
_ConsultReportsPage.ɵfac = function ConsultReportsPage_Factory(t) {
  return new (t || _ConsultReportsPage)(_angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_12__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_4__.MenuProvider), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.ModalController), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.ToastController), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](src_app_services_api_api_service__WEBPACK_IMPORTED_MODULE_6__.ApiService));
};
_ConsultReportsPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdefineComponent"]({
  type: _ConsultReportsPage,
  selectors: [["app-consult-reports"]],
  decls: 21,
  vars: 10,
  consts: [["date", ""], ["mode", "ios", 3, "translucent"], ["hideBackButton", "true", 1, "header", "position-fixed"], ["slot", "start"], ["defaultHref", "/inicio", "text", ""], ["placeholder", "Buscar movimiento", 3, "ionInput", 4, "ngIf"], ["class", "ion-text-md-center u-titulo-2-botones", 4, "ngIf"], ["slot", "primary", 1, "me-2", 3, "hidden"], ["id", "open-modal", "aria-label", "Calendario"], ["slot", "icon-only", "name", "calendar-number-outline", 1, "pd6"], ["slot", "end"], ["aria-label", "Buscar", 3, "click"], ["slot", "icon-only", 1, "pd6", 3, "name"], [1, "page-items-card", "pt-home", 3, "fullscreen"], ["slot", "fixed", 3, "ionRefresh"], ["class", "vertical-align-content ion-text-center pt-3 margin-sm", 4, "ngIf"], ["role", "button", "tabindex", "0", "class", "margin-sm-compras", 3, "click", 4, "ngFor", "ngForOf", "ngForTrackBy"], [3, "ionInfinite", 4, "ngIf"], ["trigger", "open-modal"], [1, "pt-4"], ["placeholder", "Buscar movimiento", 3, "ionInput"], [1, "ion-text-md-center", "u-titulo-2-botones"], [1, "vertical-align-content", "ion-text-center", "pt-3", "margin-sm"], ["alt", "", 1, "u-w-30", 3, "src"], ["role", "button", "tabindex", "0", 1, "margin-sm-compras", 3, "click"], ["size", "6", 1, "ion-text-md-center"], [1, "text-color-theme", "mb0"], [1, "mb0", "small"], [1, "mb0", "small", "text-muted"], ["size", "6"], [1, "content-left"], [1, "content-right"], [1, "ion-text-center", 3, "color"], ["role", "button", "tabindex", "0", "class", "u-area-tactil", 3, "click", 4, "ngIf"], ["role", "button", "tabindex", "0", 1, "u-area-tactil", 3, "click"], ["name", "repeat-outline"], [3, "ionInfinite"], ["presentation", "date", "cancelText", "Cancelar", "doneText", "Aceptar", 3, "ionChange", "max", "showDefaultButtons"]],
  template: function ConsultReportsPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-header", 1)(1, "ion-toolbar", 2)(2, "ion-buttons", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](3, "ion-back-button", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](4, ConsultReportsPage_ion_searchbar_4_Template, 1, 0, "ion-searchbar", 5)(5, ConsultReportsPage_ion_title_5_Template, 2, 0, "ion-title", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](6, "ion-buttons", 7)(7, "ion-button", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](8, "ion-icon", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](9, "ion-buttons", 10)(10, "ion-button", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function ConsultReportsPage_Template_ion_button_click_10_listener() {
        return ctx.displaySearchBar();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](11, "ion-icon", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](12, "ion-content", 13)(13, "ion-refresher", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("ionRefresh", function ConsultReportsPage_Template_ion_refresher_ionRefresh_13_listener($event) {
        return ctx.refresh($event);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](14, "ion-refresher-content");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](15, ConsultReportsPage_div_15_Template, 6, 1, "div", 15)(16, ConsultReportsPage_ion_card_16_Template, 21, 9, "ion-card", 16)(17, ConsultReportsPage_ion_infinite_scroll_17_Template, 2, 0, "ion-infinite-scroll", 17);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](18, "ion-modal", 18);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](19, ConsultReportsPage_ng_template_19_Template, 3, 2, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](20, "app-tabs", 19);
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("translucent", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx.showSearchBar);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", !ctx.showSearchBar);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("hidden", ctx.showSearchBar);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("name", ctx.iconSearch);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("fullscreen", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx.showMsgEmpty);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngForOf", ctx.items)("ngForTrackBy", ctx.porMovimiento);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx.scroll && !ctx.showSearchBar);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_13__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_13__.NgIf, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonBadge, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonDatetime, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonInfiniteScroll, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonInfiniteScrollContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonRefresher, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonRefresherContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonSearchbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonModal, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.SelectValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonBackButton, _components_tabs_tabs_component__WEBPACK_IMPORTED_MODULE_7__.TabsComponent],
  styles: ["ion-modal[_ngcontent-%COMP%] {\n  --width: 290px;\n  --height: 382px;\n  --border-radius: 8px;\n}\n\nion-modal[_ngcontent-%COMP%]   ion-datetime[_ngcontent-%COMP%] {\n  height: 382px;\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvcGFnZXMvcmVwb3J0cy9jb25zdWx0LXJlcG9ydHMvY29uc3VsdC1yZXBvcnRzLnBhZ2Uuc2NzcyJdLCJuYW1lcyI6W10sIm1hcHBpbmdzIjoiQUFBQTtFQUNJLGNBQUE7RUFDQSxlQUFBO0VBQ0Esb0JBQUE7QUFDSjs7QUFFRTtFQUNFLGFBQUE7QUFDSiIsInNvdXJjZXNDb250ZW50IjpbImlvbi1tb2RhbCB7XG4gICAgLS13aWR0aDogMjkwcHg7XG4gICAgLS1oZWlnaHQ6IDM4MnB4O1xuICAgIC0tYm9yZGVyLXJhZGl1czogOHB4O1xuICB9XG5cbiAgaW9uLW1vZGFsIGlvbi1kYXRldGltZSB7XG4gICAgaGVpZ2h0OiAzODJweDtcbiAgfSJdLCJzb3VyY2VSb290IjoiIn0= */"]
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
//# sourceMappingURL=src_app_pages_reports_consult-reports_consult-reports_module_ts.js.map