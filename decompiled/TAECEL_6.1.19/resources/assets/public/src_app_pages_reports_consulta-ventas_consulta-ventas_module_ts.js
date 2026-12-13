"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_reports_consulta-ventas_consulta-ventas_module_ts"],{

/***/ 35127:
/*!*********************************************************************************!*\
  !*** ./src/app/pages/reports/consulta-ventas/consulta-ventas-routing.module.ts ***!
  \*********************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ConsultaVentasPageRoutingModule: () => (/* binding */ ConsultaVentasPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _consulta_ventas_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./consulta-ventas.page */ 3737);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _ConsultaVentasPageRoutingModule;





const routes = [{
  path: '',
  component: _consulta_ventas_page__WEBPACK_IMPORTED_MODULE_0__.ConsultaVentasPage
}];
class ConsultaVentasPageRoutingModule {}
_ConsultaVentasPageRoutingModule = ConsultaVentasPageRoutingModule;
_ConsultaVentasPageRoutingModule.ɵfac = function ConsultaVentasPageRoutingModule_Factory(t) {
  return new (t || _ConsultaVentasPageRoutingModule)();
};
_ConsultaVentasPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _ConsultaVentasPageRoutingModule
});
_ConsultaVentasPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_common__WEBPACK_IMPORTED_MODULE_2__.CommonModule, _angular_router__WEBPACK_IMPORTED_MODULE_3__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_3__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](ConsultaVentasPageRoutingModule, {
    imports: [_angular_common__WEBPACK_IMPORTED_MODULE_2__.CommonModule, _angular_router__WEBPACK_IMPORTED_MODULE_3__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_3__.RouterModule]
  });
})();

/***/ }),

/***/ 35942:
/*!*************************************************************************!*\
  !*** ./src/app/pages/reports/consulta-ventas/consulta-ventas.module.ts ***!
  \*************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ConsultaVentasPageModule: () => (/* binding */ ConsultaVentasPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _consulta_ventas_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./consulta-ventas-routing.module */ 35127);
/* harmony import */ var _consulta_ventas_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./consulta-ventas.page */ 3737);
/* harmony import */ var src_app_components_components_module__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/components/components.module */ 55553);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @angular/core */ 37580);
var _ConsultaVentasPageModule;





class ConsultaVentasPageModule {}
_ConsultaVentasPageModule = ConsultaVentasPageModule;
_ConsultaVentasPageModule.ɵfac = function ConsultaVentasPageModule_Factory(t) {
  return new (t || _ConsultaVentasPageModule)();
};
_ConsultaVentasPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineNgModule"]({
  type: _ConsultaVentasPageModule
});
_ConsultaVentasPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _consulta_ventas_routing_module__WEBPACK_IMPORTED_MODULE_1__.ConsultaVentasPageRoutingModule, src_app_components_components_module__WEBPACK_IMPORTED_MODULE_3__.ComponentsModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵsetNgModuleScope"](ConsultaVentasPageModule, {
    declarations: [_consulta_ventas_page__WEBPACK_IMPORTED_MODULE_2__.ConsultaVentasPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _consulta_ventas_routing_module__WEBPACK_IMPORTED_MODULE_1__.ConsultaVentasPageRoutingModule, src_app_components_components_module__WEBPACK_IMPORTED_MODULE_3__.ComponentsModule]
  });
})();

/***/ }),

/***/ 3737:
/*!***********************************************************************!*\
  !*** ./src/app/pages/reports/consulta-ventas/consulta-ventas.page.ts ***!
  \***********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ConsultaVentasPage: () => (/* binding */ ConsultaVentasPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../../../../environments/environment */ 45312);
/* harmony import */ var date_fns__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! date-fns */ 30417);
/* harmony import */ var date_fns__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! date-fns */ 58266);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _services_utils_common_utils__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! ../../../services/utils/common-utils */ 31860);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @angular/forms */ 34456);

var _ConsultaVentasPage;









function ConsultaVentasPage_ion_fab_button_12_Template(rf, ctx) {
  if (rf & 1) {
    const _r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-fab-button", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function ConsultaVentasPage_ion_fab_button_12_Template_ion_fab_button_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r2);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r2.showfilter());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](1, "ion-icon", 10);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function ConsultaVentasPage_ion_select_18_ion_select_option_5_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-select-option", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const selectedUser_r5 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate2"]("", selectedUser_r5.nombre, " ", selectedUser_r5.apellidos, "");
  }
}
function ConsultaVentasPage_ion_select_18_Template(rf, ctx) {
  if (rf & 1) {
    const _r4 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-select", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayListener"]("ngModelChange", function ConsultaVentasPage_ion_select_18_Template_ion_select_ngModelChange_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r4);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayBindingSet"](ctx_r2.optionSelected, $event) || (ctx_r2.optionSelected = $event);
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"]($event);
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("ionChange", function ConsultaVentasPage_ion_select_18_Template_ion_select_ionChange_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r4);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r2.selectChange($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](1, "ion-select-option", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](2, " Mis ventas");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](3, "ion-select-option", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](4, "Otro Usuario");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](5, ConsultaVentasPage_ion_select_18_ion_select_option_5_Template, 2, 2, "ion-select-option", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayProperty"]("ngModel", ctx_r2.optionSelected);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngForOf", ctx_r2.ionSelectedUser);
  }
}
function ConsultaVentasPage_div_19_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 32)(1, "h4", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](2, "Mis ventas");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
  }
}
function ConsultaVentasPage_div_22_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](1, "img", 35)(2, "br")(3, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](4, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](5, "No se encontr\u00F3 ninguna venta");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("src", "assets/icon/empty/sale-" + ctx_r2.application + ".png", _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵsanitizeUrl"]);
  }
}
function ConsultaVentasPage_ion_row_24_Template(rf, ctx) {
  if (rf & 1) {
    const _r6 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-row", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function ConsultaVentasPage_ion_row_24_Template_ion_row_click_0_listener() {
      const item_r7 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r6).$implicit;
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r2.detail(item_r7));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](1, "ion-col", 37)(2, "div", 38);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](3, "img", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](4, "ion-col", 40)(5, "p", 41);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](7, "p", 42);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](8);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](9, "p", 43);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](10);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](11, "ion-col", 44)(12, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](13);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](14, "br", 45);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](15, "ion-badge", 46);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](16);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()();
  }
  if (rf & 2) {
    const item_r7 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("src", item_r7.logoCarrier, _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵsanitizeUrl"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate"](item_r7.carrier);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate"](item_r7.telephone);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate"](item_r7.date);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate"](item_r7.ammount);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpropertyInterpolate"]("color", item_r7.colorIcon);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate"](item_r7.estatus);
  }
}
function ConsultaVentasPage_ion_infinite_scroll_25_Template(rf, ctx) {
  if (rf & 1) {
    const _r8 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-infinite-scroll", 47);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("ionInfinite", function ConsultaVentasPage_ion_infinite_scroll_25_Template_ion_infinite_scroll_ionInfinite_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r8);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r2.doInfinite($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](1, "ion-infinite-scroll-content");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function ConsultaVentasPage_ng_template_27_Template(rf, ctx) {
  if (rf & 1) {
    const _r9 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-content")(1, "ion-datetime", 48, 1);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("ionChange", function ConsultaVentasPage_ng_template_27_Template_ion_datetime_ionChange_1_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r9);
      const date_r10 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵreference"](2);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r2.formatDate(date_r10.value));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("min", ctx_r2.minDate)("max", ctx_r2.maxDate);
  }
}
function ConsultaVentasPage_ng_template_29_Template(rf, ctx) {
  if (rf & 1) {
    const _r11 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-content")(1, "ion-datetime", 49, 1);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("ionChange", function ConsultaVentasPage_ng_template_29_Template_ion_datetime_ionChange_1_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r11);
      const date_r12 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵreference"](2);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r2.confirm(date_r12.value));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("min", ctx_r2.minDate)("max", ctx_r2.maxDate)("showDefaultButtons", true);
  }
}
class ConsultaVentasPage {
  constructor(navCtrl, alertCtrl, authService, storage, modalCtrl, toastCtrl, loadingCtrl, commonUtils) {
    this.navCtrl = navCtrl;
    this.alertCtrl = alertCtrl;
    this.authService = authService;
    this.storage = storage;
    this.modalCtrl = modalCtrl;
    this.toastCtrl = toastCtrl;
    this.loadingCtrl = loadingCtrl;
    this.commonUtils = commonUtils;
    this.showMsgEmpty = false;
    this.items = [];
    this.optionSelected = '1';
    this.ionSelectedUser = [];
    this.userWasSelected = '';
    this.permiso = false;
    this.rangeDateActive = false;
    this.startDate = '';
    this.endDate = '';
    this.bolsaBusqueda = 0;
    this.minDate = (0,date_fns__WEBPACK_IMPORTED_MODULE_6__["default"])(new Date().setMonth(new Date().getMonth() - 3), 'yyyy-MM-dd');
    this.maxDate = (0,date_fns__WEBPACK_IMPORTED_MODULE_6__["default"])(new Date(), 'yyyy-MM-dd');
    this.inputsBolsas = ['Tiempo Aire', 'Servicios', 'Ambas'];
    this.isOpen = false;
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this.application = _environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
      const config = yield _this.storage.get('config');
      _this.permiso = config['show-all-sales'];
      _this.initItems();
    })();
  }
  callSalesService(_x, _x2) {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (uri, serviceName, conLoading = true) {
      const loading = conLoading ? yield _this2.loadingCtrl.create({
        message: 'Cargando...'
      }) : null;
      try {
        loading === null || loading === void 0 || loading.present();
        const result = yield _this2.authService.postData(uri, serviceName);
        console.log("URI: ", uri);
        console.log(`Result method ${serviceName}`, result);
        loading === null || loading === void 0 || loading.dismiss();
        if (result.success == false) {
          _this2.commonUtils.mensajeAlert('Validación', 'Error ' + result.error + ': ' + result.message);
        } else {
          if (result.data.length > 0) {
            _this2.setSells(result.data);
            _this2.scroll = serviceName == 'lastSales';
          } else {
            _this2.presentToast();
            _this2.scroll = false;
          }
        }
        console.log("Scroll: ", _this2.scroll);
        _this2.showMsgEmpty = !(_this2.items.length > 0);
      } catch (error) {
        loading === null || loading === void 0 || loading.dismiss();
        console.error(`Error en ${serviceName}: `, error);
        const message = error.message || 'Error al Obtener Ventas<br>Intentalo de Nuevo';
        _this2.commonUtils.mensajeAlert('Error', message, '/inicio');
      }
    }).apply(this, arguments);
  }
  // POR MODIFICAR
  formatDate(value) {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log('formatDate', value);
      const fechaSelect = (0,date_fns__WEBPACK_IMPORTED_MODULE_6__["default"])((0,date_fns__WEBPACK_IMPORTED_MODULE_7__["default"])(value), 'yyyy-MM-dd');
      const [key, nip] = yield Promise.all([_this3.storage.get('key'), _this3.storage.get('nipc')]);
      const alertbolsa = yield _this3.alertCtrl.create({
        header: 'Bolsa venta programada',
        inputs: _this3.inputsBolsas.map((bolsa, index) => {
          return {
            type: 'radio',
            label: bolsa,
            value: index
          };
        }),
        buttons: [{
          text: 'Cancelar',
          role: 'cancel'
        }, {
          text: 'Aceptar',
          handler: function () {
            var _ref = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (data) {
              const bolsaBusqueda = data === 0 ? '1' : data === 1 ? '2' : '0';
              const params = new URLSearchParams();
              params.append('key', key);
              params.append('nip', nip);
              params.append('fecha', fechaSelect);
              params.append('fechaFin', fechaSelect);
              params.append('bolsa', bolsaBusqueda);
              params.append('version', `1`);
              let serviceName = 'getSales';
              if (_this3.optionSelected == '3') {
                params.append('usuarioID', _this3.userWasSelected);
                serviceName = 'getSalesUsers';
              }
              const uri = params.toString();
              _this3.items = [];
              _this3.callSalesService(uri, serviceName);
            });
            return function handler(_x3) {
              return _ref.apply(this, arguments);
            };
          }()
        }]
      });
      alertbolsa.present();
      _this3.modalCtrl.dismiss({
        'dismissed': true
      });
    })();
  }
  presentToast() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const toast = yield _this4.toastCtrl.create({
        message: 'No se encontraron mas ventas.',
        position: 'top',
        duration: 1800
      });
      toast.present();
    })();
  }
  setSells(ventas) {
    console.log('Data ventas: ', ventas);
    console.log('#Filtro: ', this.bolsaBusqueda);
    let icon, color;
    for (let i = 0; i < ventas.length; i++) {
      const venta = ventas[i];
      if (this.bolsaBusqueda === 0 || this.bolsaBusqueda === 1 && venta.Bolsa === 'Tiempo Aire' || this.bolsaBusqueda === 2 && venta.Bolsa === 'Pago de Servicios') {
        switch (venta.Status.trim()) {
          case 'No Procesada':
          case 'Fracasada':
            icon = 'remove-circle';
            color = 'danger';
            break;
          case 'Exitosa':
            icon = 'checkmark-circle';
            color = 'success';
            break;
          case 'En proceso':
            icon = 'refresh-circle';
            color = 'warning';
            break;
          default:
            break;
        }
        this.items.push({
          id: venta.TransID,
          carrier: venta.Carrier,
          date: venta.Fecha,
          telephone: venta.Telefono,
          ammount: venta.Monto,
          status: icon,
          estatus: venta.Status,
          colorIcon: color,
          folio: venta.Folio,
          charge: venta.Cargo,
          bonus: venta.Abono,
          via: venta.Via,
          area: venta.Región,
          timeout: venta.Timeout,
          ip: venta.IP,
          balanceBag: venta.Bolsa,
          finalBalance: venta['Saldo Final'],
          commission: venta.Comision,
          note: venta.Nota,
          pin: venta.pin ? venta.pin : '',
          logoCarrier: venta.logo
        });
      }
    }
    // this.items.sort((a, b) => {
    //   const dateA = new Date(a.date);
    //   const dateB = new Date(b.date);
    //   return dateB.getTime() - dateA.getTime();
    // });
    console.log("length ventas: ", this.items.length);
    // console.log("ventas order: ", this.items);
    this.scroll = !this.showMsgEmpty;
  }
  initItems() {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (fechaCalendarioEnUso = null) {
      _this5.items = [];
      const [key, nip] = yield Promise.all([_this5.storage.get('key'), _this5.storage.get('nipc')]);
      let uri = `key=${key}&nip=${nip}&bolsa=${_this5.bolsaBusqueda}`;
      if (fechaCalendarioEnUso) uri += `&fecha=${fechaCalendarioEnUso}&fechaFin=${fechaCalendarioEnUso}`;
      _this5.callSalesService(uri, 'lastSales');
    }).apply(this, arguments);
  }
  detail(params) {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        yield _this6.storage.remove('printData');
        yield _this6.storage.set('processData', params);
        _this6.navCtrl.navigateForward('/detail-sell');
      } catch (error) {
        console.error('Error detail', error);
        _this6.commonUtils.mensajeAlert('Error', 'No se puede completar la operación.<br>Por favor libere espacio e inténtelo de nuevo.', '/inicio');
      }
    })();
  }
  showfilter() {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const checked = _this7.bolsaBusqueda === 1 ? 0 : _this7.bolsaBusqueda === 2 ? 1 : 2;
      const alert = yield _this7.alertCtrl.create({
        header: 'Filtrar ultimas ventas por:',
        inputs: _this7.inputsBolsas.map((bolsa, index) => {
          return {
            type: 'radio',
            label: bolsa,
            value: index,
            checked: checked === index ? true : false
          };
        }),
        buttons: [{
          text: 'Cancelar',
          role: 'cancel',
          cssClass: 'secondary'
        }, {
          text: 'Aceptar',
          handler: data => {
            _this7.bolsaBusqueda = data === 0 ? 1 : data === 1 ? 2 : 0;
            _this7.scroll = true;
            if (_this7.optionSelected == '3') {
              _this7.userWasSelected = _this7.ionSelectedUser[0].id_usuario;
              _this7.initItemsSelectedUser(_this7.userWasSelected);
            } else {
              _this7.initItems();
            }
          }
        }]
      });
      alert.present();
    })();
  }
  openCalendar() {
    var _this8 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this8.application == 'pagolatino') {
        _this8.bolsaBusqueda = 1;
        _this8.selectDates();
      } else {
        const alertbolsa = yield _this8.alertCtrl.create({
          header: 'Selecciona un tipo de bolsa',
          backdropDismiss: false,
          inputs: _this8.inputsBolsas.map((bolsa, index) => {
            return {
              type: 'radio',
              label: bolsa,
              value: index
            };
          }),
          buttons: [{
            text: 'Cancelar',
            role: 'cancel'
          }, {
            text: 'Aceptar',
            handler: function () {
              var _ref2 = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (data) {
                _this8.bolsaBusqueda = data === 0 ? 1 : data === 1 ? 2 : 0;
                _this8.selectDates();
              });
              return function handler(_x4) {
                return _ref2.apply(this, arguments);
              };
            }()
          }]
        });
        alertbolsa.present();
      }
    })();
  }
  selectDates() {
    var _this9 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const periodos = [{
        label: 'Hoy',
        value: 'hoy'
      }, {
        label: 'Ayer',
        value: 'ayer'
      },
      //{ label: 'Últimos 7 días', value: 'semana' },
      //{ label: 'Este mes', value: 'mes' },
      {
        label: 'Otro',
        value: 'calendar'
      }];
      const dateAlert = yield _this9.alertCtrl.create({
        header: 'Buscar por fecha',
        backdropDismiss: false,
        inputs: periodos.map(periodo => {
          return {
            type: 'radio',
            label: periodo.label,
            value: periodo.value
          };
        }),
        buttons: [{
          text: 'Cancelar',
          role: 'cancel'
        }, {
          text: 'Aceptar',
          handler: function () {
            var _ref3 = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (data) {
              let myDate = new Date();
              let anterior = new Date();
              if (data == 'ayer') {
                myDate.setDate(myDate.getDate() - 1);
                anterior = myDate;
              } /*else if (data == 'semana') {
                anterior.setDate(anterior.getDate() - 7);
                } else if (data == 'mes') {
                anterior = new Date(myDate.getFullYear(), myDate.getMonth(), 1);
                } */else if (data == 'calendar') {
                // await this.showCalendar(myDate, anterior);
                _this9.isOpen = true;
                //return;
              }
              if (data != 'calendar') _this9.show(myDate, anterior);
            });
            return function handler(_x5) {
              return _ref3.apply(this, arguments);
            };
          }()
        }]
      });
      dateAlert.present();
    })();
  }
  showCalendar(myDate, anterior) {
    var _this0 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const currentYear = myDate.getFullYear();
      const currentMonth = myDate.getMonth();
      const monthNames = ['Enero', 'Febrero', 'Marzo', 'Abril', 'Mayo', 'Junio', 'Julio', 'Agosto', 'Septiembre', 'Octubre', 'Noviembre', 'Diciembre', 'Enero', 'Febrero', 'Marzo'];
      let startMonth = Math.max(currentMonth - 3, 0);
      let availableMonths = monthNames.slice(startMonth, currentMonth);
      if (currentMonth < 3) {
        startMonth = Math.max(currentMonth + 12 - 3, 0);
        availableMonths = monthNames.slice(startMonth, currentMonth + 12);
      }
      const calendarAlert = yield _this0.alertCtrl.create({
        header: 'Selecciona un mes',
        backdropDismiss: false,
        inputs: availableMonths.map((month, index) => {
          return {
            type: 'radio',
            label: month,
            value: startMonth + index
          };
        }),
        buttons: ['Cancelar', {
          text: 'Aceptar',
          handler: function () {
            var _ref4 = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (data) {
              let year = currentMonth < 3 ? currentYear - 1 : currentYear;
              myDate = new Date(year, data + 1, 0);
              anterior = new Date(year, data, 1);
              yield _this0.show(myDate, anterior);
            });
            return function handler(_x6) {
              return _ref4.apply(this, arguments);
            };
          }()
        }]
      });
      calendarAlert.present();
    })();
  }
  show(_x7) {
    var _this1 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (date, enddate = null) {
      _this1.startDate = yield _this1.getDate(date);
      _this1.endDate = enddate ? yield _this1.getDate(enddate) : _this1.startDate;
      _this1.rangeDateActive = true;
      yield _this1.getSalesByDate();
    }).apply(this, arguments);
  }
  confirm(date) {
    var _this10 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this10.isOpen = false;
      _this10.startDate = (0,date_fns__WEBPACK_IMPORTED_MODULE_6__["default"])((0,date_fns__WEBPACK_IMPORTED_MODULE_7__["default"])(date), 'yyyy-MM-dd');
      _this10.endDate = (0,date_fns__WEBPACK_IMPORTED_MODULE_6__["default"])((0,date_fns__WEBPACK_IMPORTED_MODULE_7__["default"])(date), 'yyyy-MM-dd');
      _this10.modalCtrl.dismiss();
      _this10.rangeDateActive = true;
      yield _this10.getSalesByDate();
    })();
  }
  getSalesByDate() {
    var _this11 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (lastId = null, conLoading = true) {
      console.log("lastId: ", lastId);
      const [key, nip] = yield Promise.all([_this11.storage.get('key'), _this11.storage.get('nipc')]);
      const params = new URLSearchParams();
      params.append('key', key);
      params.append('nip', nip);
      params.append('fecha', _this11.startDate);
      params.append('bolsa', _this11.bolsaBusqueda.toString());
      params.append('version', `1`);
      let serviceName = 'getSales';
      if (_this11.startDate != _this11.endDate) {
        params.append('fechaFin', _this11.endDate);
        _this11.scroll = false;
      }
      ;
      if (_this11.optionSelected == '3') {
        serviceName = 'getSalesUsers';
        params.append('usuarioID', _this11.userWasSelected);
      }
      if (!lastId) _this11.items = [];else params.append('last', lastId);
      const uri = params.toString();
      yield _this11.callSalesService(uri, serviceName, conLoading);
    }).apply(this, arguments);
  }
  getSales() {
    var _this12 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (conLoading = true) {
      const [key, nip] = yield Promise.all([_this12.storage.get('key'), _this12.storage.get('nipc')]);
      const lastId = _this12.items[_this12.items.length - 1].id;
      console.log("lastId: ", lastId);
      let uri = `key=${key}&nip=${nip}&bolsa=${_this12.bolsaBusqueda}&last=${lastId}`;
      let method = 'lastSales';
      if (_this12.optionSelected == '3') {
        const usuarioID = _this12.ionSelectedUser[0].id_usuario;
        uri += '&usuarioID=' + usuarioID;
        method = 'lastSalesUsers';
      }
      yield _this12.callSalesService(uri, method, conLoading);
    }).apply(this, arguments);
  }
  getDate(date) {
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const y = date.getFullYear();
      let m = date.getMonth() + 1;
      let d = date.getDate();
      if (d < 10) {
        d = '0' + d;
      }
      ;
      if (m < 10) {
        m = '0' + m;
      }
      ;
      date = y + '-' + m + '-' + d;
      return date;
    })();
  }
  refresh(refresher) {
    this.rangeDateActive = false;
    this.bolsaBusqueda = 0;
    if (this.optionSelected == '3') {
      const id_usuario = this.ionSelectedUser[0].id_usuario;
      this.initItemsSelectedUser(id_usuario);
    } else this.initItems();
    refresher.target.complete();
    this.scroll = true;
  }
  doInfinite(infiniteScroll) {
    var _this13 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this13.rangeDateActive) {
        console.log('RANGE DATE ACTIVE');
        const lastId = _this13.items[_this13.items.length - 1].id;
        yield _this13.getSalesByDate(lastId, false);
      } else {
        console.log('RANGE DATE INACTIVE');
        yield _this13.getSales(false);
      }
      yield infiniteScroll.target.complete();
    })();
  }
  selectChange(ev) {
    const selected = ev.detail.value;
    if (selected == '2') {
      this.navCtrl.navigateRoot('/consta-venta-filtro');
    } else {
      this.bolsaBusqueda = 0;
      if (selected == '1') this.initItems();else {
        this.userWasSelected = this.ionSelectedUser[0].id_usuario;
        this.initItemsSelectedUser(this.userWasSelected);
      }
    }
  }
  initItemsSelectedUser(_x8) {
    var _this14 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (id_usuario, fechaCalendarioEnUso = null) {
      console.log("USERS SELECT: ", id_usuario);
      _this14.items = [];
      const [key, nip] = yield Promise.all([_this14.storage.get('key'), _this14.storage.get('nipc')]);
      let uri = `key=${key}&nip=${nip}&usuarioID=${id_usuario}&bolsa=${_this14.bolsaBusqueda}`;
      if (fechaCalendarioEnUso) uri += `&fecha=${fechaCalendarioEnUso}&fechaFin=${fechaCalendarioEnUso}`;
      _this14.callSalesService(uri, 'lastSalesUsers');
    }).apply(this, arguments);
  }
}
_ConsultaVentasPage = ConsultaVentasPage;
_ConsultaVentasPage.ɵfac = function ConsultaVentasPage_Factory(t) {
  return new (t || _ConsultaVentasPage)(_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.ModalController), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.ToastController), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_4__.commonUtilsProvider));
};
_ConsultaVentasPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineComponent"]({
  type: _ConsultaVentasPage,
  selectors: [["app-consulta-ventas"]],
  decls: 30,
  vars: 9,
  consts: [["fab", ""], ["date", ""], ["mode", "ios", 3, "translucent"], ["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "/inicio", "text", ""], [1, "ion-text-md-center"], [1, "page-items-card", "pt-home", 3, "fullscreen"], ["vertical", "top", "horizontal", "end", "slot", "fixed", "size", "small"], ["aria-label", "Filtros"], ["name", "filter-outline"], ["side", "bottom"], ["ion-fab", "", "aria-label", "Filtrar por bolsa", 3, "click", 4, "ngIf"], ["ion-fab", "", "aria-label", "Elegir fechas", 3, "click"], ["name", "calendar-number-outline"], [1, "margin-sm"], ["size", "12", 1, "ion-text-center"], ["okText", "Aceptar", "cancelText", "Cancelar", "class", "inputs", 3, "ngModel", "ngModelChange", "ionChange", 4, "ngIf"], ["text-center", "", 4, "ngIf"], ["slot", "fixed", 3, "ionRefresh"], ["class", "vertical-align-content ion-text-center pt-3", 4, "ngIf"], [1, "margin-sm", "pt-sm-2"], ["role", "button", "tabindex", "0", "class", "border-bottom mb-1", 3, "click", 4, "ngFor", "ngForOf"], [3, "ionInfinite", 4, "ngIf"], ["trigger", "open-modalDate"], [3, "willDismiss", "isOpen"], ["ion-fab", "", "aria-label", "Filtrar por bolsa", 3, "click"], ["okText", "Aceptar", "cancelText", "Cancelar", 1, "inputs", 3, "ngModelChange", "ionChange", "ngModel"], ["value", "1", "selected", ""], ["value", "2"], ["value", "3", 4, "ngFor", "ngForOf"], ["value", "3"], ["text-center", ""], [1, "u-fs-17"], [1, "vertical-align-content", "ion-text-center", "pt-3"], ["alt", "", 1, "u-w-30", 3, "src"], ["role", "button", "tabindex", "0", 1, "border-bottom", "mb-1", 3, "click"], ["size", "2", 1, "io-align-center"], [1, "avatar", "avatar-50", "shadow", "rounded-10", "bgwhite"], ["alt", "", 2, "height", "auto", "vertical-align", "middle", 3, "src"], ["size", "7"], ["color", "primary", 1, "text-color-theme", "mb0"], [1, "mb0"], [1, "mb0", "small", "text-muted"], ["size", "3", 1, "io-align-center"], [1, "d-sm-block"], [3, "color"], [3, "ionInfinite"], ["presentation", "date", 3, "ionChange", "min", "max"], ["presentation", "date", "cancelText", "Cancelar", "doneText", "Aceptar", 3, "ionChange", "min", "max", "showDefaultButtons"]],
  template: function ConsultaVentasPage_Template(rf, ctx) {
    if (rf & 1) {
      const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-header", 2)(1, "ion-toolbar", 3)(2, "ion-buttons", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](3, "ion-back-button", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](4, "ion-title", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](5, "Consultar ventas");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](6, "ion-content", 7)(7, "ion-fab", 8)(8, "ion-fab-button", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](9, "ion-icon", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](10, "ion-fab-list", 11, 0);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](12, ConsultaVentasPage_ion_fab_button_12_Template, 2, 0, "ion-fab-button", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](13, "ion-fab-button", 13);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function ConsultaVentasPage_Template_ion_fab_button_click_13_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx.openCalendar());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](14, "ion-icon", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](15, "ion-grid", 15)(16, "ion-row")(17, "ion-col", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](18, ConsultaVentasPage_ion_select_18_Template, 6, 2, "ion-select", 17)(19, ConsultaVentasPage_div_19_Template, 3, 0, "div", 18);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](20, "ion-refresher", 19);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("ionRefresh", function ConsultaVentasPage_Template_ion_refresher_ionRefresh_20_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx.refresh($event));
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](21, "ion-refresher-content");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](22, ConsultaVentasPage_div_22_Template, 6, 1, "div", 20);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](23, "ion-grid", 21);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](24, ConsultaVentasPage_ion_row_24_Template, 17, 7, "ion-row", 22);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](25, ConsultaVentasPage_ion_infinite_scroll_25_Template, 2, 0, "ion-infinite-scroll", 23);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](26, "ion-modal", 24);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](27, ConsultaVentasPage_ng_template_27_Template, 3, 2, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](28, "ion-modal", 25);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("willDismiss", function ConsultaVentasPage_Template_ion_modal_willDismiss_28_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx.isOpen = false);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](29, ConsultaVentasPage_ng_template_29_Template, 3, 3, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("translucent", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("fullscreen", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.application != "pagolatino");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.permiso);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", !ctx.permiso);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.showMsgEmpty);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngForOf", ctx.items);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.scroll);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("isOpen", ctx.isOpen);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_10__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_10__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.NgModel, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonBadge, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonDatetime, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonFab, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonFabButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonFabList, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonInfiniteScroll, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonInfiniteScrollContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonRefresher, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonRefresherContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonSelect, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonSelectOption, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonModal, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.SelectValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonBackButton],
  styles: ["ion-modal[_ngcontent-%COMP%] {\n  --width: 290px;\n  --height: 382px;\n  --border-radius: 8px;\n}\n\nion-modal[_ngcontent-%COMP%]   ion-datetime[_ngcontent-%COMP%] {\n  height: 382px;\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvcGFnZXMvcmVwb3J0cy9jb25zdWx0YS12ZW50YXMvY29uc3VsdGEtdmVudGFzLnBhZ2Uuc2NzcyJdLCJuYW1lcyI6W10sIm1hcHBpbmdzIjoiQUFBQTtFQUNJLGNBQUE7RUFDQSxlQUFBO0VBQ0Esb0JBQUE7QUFDSjs7QUFFRTtFQUNFLGFBQUE7QUFDSiIsInNvdXJjZXNDb250ZW50IjpbImlvbi1tb2RhbCB7XG4gICAgLS13aWR0aDogMjkwcHg7XG4gICAgLS1oZWlnaHQ6IDM4MnB4O1xuICAgIC0tYm9yZGVyLXJhZGl1czogOHB4O1xuICB9XG5cbiAgaW9uLW1vZGFsIGlvbi1kYXRldGltZSB7XG4gICAgaGVpZ2h0OiAzODJweDtcbiAgfSJdLCJzb3VyY2VSb290IjoiIn0= */"]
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
//# sourceMappingURL=src_app_pages_reports_consulta-ventas_consulta-ventas_module_ts.js.map