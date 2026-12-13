"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_reports_consulta-ventas-usuarios_consulta-ventas-usuarios_module_ts"],{

/***/ 16739:
/*!***************************************************************************************************!*\
  !*** ./src/app/pages/reports/consulta-ventas-usuarios/consulta-ventas-usuarios-routing.module.ts ***!
  \***************************************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ConsultaVentasUsuariosPageRoutingModule: () => (/* binding */ ConsultaVentasUsuariosPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _consulta_ventas_usuarios_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./consulta-ventas-usuarios.page */ 73029);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _ConsultaVentasUsuariosPageRoutingModule;





const routes = [{
  path: '',
  component: _consulta_ventas_usuarios_page__WEBPACK_IMPORTED_MODULE_0__.ConsultaVentasUsuariosPage
}];
class ConsultaVentasUsuariosPageRoutingModule {}
_ConsultaVentasUsuariosPageRoutingModule = ConsultaVentasUsuariosPageRoutingModule;
_ConsultaVentasUsuariosPageRoutingModule.ɵfac = function ConsultaVentasUsuariosPageRoutingModule_Factory(t) {
  return new (t || _ConsultaVentasUsuariosPageRoutingModule)();
};
_ConsultaVentasUsuariosPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _ConsultaVentasUsuariosPageRoutingModule
});
_ConsultaVentasUsuariosPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_common__WEBPACK_IMPORTED_MODULE_2__.CommonModule, _angular_router__WEBPACK_IMPORTED_MODULE_3__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_3__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](ConsultaVentasUsuariosPageRoutingModule, {
    imports: [_angular_common__WEBPACK_IMPORTED_MODULE_2__.CommonModule, _angular_router__WEBPACK_IMPORTED_MODULE_3__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_3__.RouterModule]
  });
})();

/***/ }),

/***/ 27074:
/*!*******************************************************************************************!*\
  !*** ./src/app/pages/reports/consulta-ventas-usuarios/consulta-ventas-usuarios.module.ts ***!
  \*******************************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ConsultaVentasUsuariosPageModule: () => (/* binding */ ConsultaVentasUsuariosPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _consulta_ventas_usuarios_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./consulta-ventas-usuarios-routing.module */ 16739);
/* harmony import */ var _consulta_ventas_usuarios_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./consulta-ventas-usuarios.page */ 73029);
/* harmony import */ var src_app_components_components_module__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/components/components.module */ 55553);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @angular/core */ 37580);
var _ConsultaVentasUsuariosPageModule;





class ConsultaVentasUsuariosPageModule {}
_ConsultaVentasUsuariosPageModule = ConsultaVentasUsuariosPageModule;
_ConsultaVentasUsuariosPageModule.ɵfac = function ConsultaVentasUsuariosPageModule_Factory(t) {
  return new (t || _ConsultaVentasUsuariosPageModule)();
};
_ConsultaVentasUsuariosPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineNgModule"]({
  type: _ConsultaVentasUsuariosPageModule
});
_ConsultaVentasUsuariosPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _consulta_ventas_usuarios_routing_module__WEBPACK_IMPORTED_MODULE_1__.ConsultaVentasUsuariosPageRoutingModule, src_app_components_components_module__WEBPACK_IMPORTED_MODULE_3__.ComponentsModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵsetNgModuleScope"](ConsultaVentasUsuariosPageModule, {
    declarations: [_consulta_ventas_usuarios_page__WEBPACK_IMPORTED_MODULE_2__.ConsultaVentasUsuariosPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _consulta_ventas_usuarios_routing_module__WEBPACK_IMPORTED_MODULE_1__.ConsultaVentasUsuariosPageRoutingModule, src_app_components_components_module__WEBPACK_IMPORTED_MODULE_3__.ComponentsModule]
  });
})();

/***/ }),

/***/ 73029:
/*!*****************************************************************************************!*\
  !*** ./src/app/pages/reports/consulta-ventas-usuarios/consulta-ventas-usuarios.page.ts ***!
  \*****************************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ConsultaVentasUsuariosPage: () => (/* binding */ ConsultaVentasUsuariosPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../../../../environments/environment */ 45312);
/* harmony import */ var date_fns__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! date-fns */ 30417);
/* harmony import */ var date_fns__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! date-fns */ 58266);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! ../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @angular/forms */ 34456);

var _ConsultaVentasUsuariosPage;










const _c0 = () => [0.1, 0.5, 0.75];
function ConsultaVentasUsuariosPage_ion_select_21_ion_select_option_5_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-select-option", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const selectedUser_r4 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate2"]("", selectedUser_r4.nombre, " ", selectedUser_r4.apellidos, "");
  }
}
function ConsultaVentasUsuariosPage_ion_select_21_Template(rf, ctx) {
  if (rf & 1) {
    const _r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-select", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayListener"]("ngModelChange", function ConsultaVentasUsuariosPage_ion_select_21_Template_ion_select_ngModelChange_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r2);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayBindingSet"](ctx_r2.optionSelected, $event) || (ctx_r2.optionSelected = $event);
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"]($event);
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("ionChange", function ConsultaVentasUsuariosPage_ion_select_21_Template_ion_select_ionChange_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r2);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r2.selectChange($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](1, "ion-select-option", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](2, " Mis ventas");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](3, "ion-select-option", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](4, "Otro Usuario");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](5, ConsultaVentasUsuariosPage_ion_select_21_ion_select_option_5_Template, 2, 2, "ion-select-option", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayProperty"]("ngModel", ctx_r2.optionSelected);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngForOf", ctx_r2.ionSelectedUser);
  }
}
function ConsultaVentasUsuariosPage_div_22_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 31)(1, "h4", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](2, "Mis ventas");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
  }
}
function ConsultaVentasUsuariosPage_div_25_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](1, "img", 34)(2, "br")(3, "br");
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
function ConsultaVentasUsuariosPage_div_26_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](1, "img", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](2, "h4");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](3, "Algo sali\u00F3 mal, intentalo de nuevo");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
  }
}
function ConsultaVentasUsuariosPage_ion_row_28_Template(rf, ctx) {
  if (rf & 1) {
    const _r5 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-row", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function ConsultaVentasUsuariosPage_ion_row_28_Template_ion_row_click_0_listener() {
      const item_r6 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r5).$implicit;
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r2.detail(item_r6));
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
    const item_r6 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("src", item_r6.logoCarrier, _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵsanitizeUrl"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate"](item_r6.carrier);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate"](item_r6.telephone);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate"](item_r6.date);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate"](item_r6.ammount);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpropertyInterpolate"]("color", item_r6.colorIcon);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate"](item_r6.estatus);
  }
}
function ConsultaVentasUsuariosPage_ion_infinite_scroll_29_Template(rf, ctx) {
  if (rf & 1) {
    const _r7 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-infinite-scroll", 47);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("ionInfinite", function ConsultaVentasUsuariosPage_ion_infinite_scroll_29_Template_ion_infinite_scroll_ionInfinite_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r7);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r2.doInfinite($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](1, "ion-infinite-scroll-content");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function ConsultaVentasUsuariosPage_ng_template_31_Template(rf, ctx) {
  if (rf & 1) {
    const _r8 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar")(2, "ion-title");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](3, "Recargas programadas");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](4, "ion-buttons", 48)(5, "ion-button", 49);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function ConsultaVentasUsuariosPage_ng_template_31_Template_ion_button_click_5_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r8);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r2.closeModal());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](6, "ion-icon", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](7, "ion-content", 21)(8, "ion-grid")(9, "ion-row")(10, "ion-col", 51)(11, "ion-datetime", 52, 1);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("ionChange", function ConsultaVentasUsuariosPage_ng_template_31_Template_ion_datetime_ionChange_11_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r8);
      const date_r9 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵreference"](12);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r2.formatDate(date_r9.value));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](11);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("min", ctx_r2.minDate)("max", ctx_r2.maxDate);
  }
}
function ConsultaVentasUsuariosPage_ng_template_33_Template(rf, ctx) {
  if (rf & 1) {
    const _r10 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-content", 21)(1, "ion-grid")(2, "ion-row")(3, "ion-col", 51)(4, "ion-datetime", 53, 1);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("ionChange", function ConsultaVentasUsuariosPage_ng_template_33_Template_ion_datetime_ionChange_4_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r10);
      const date_r11 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵreference"](5);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r2.confirm(date_r11.value));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("min", ctx_r2.minDateUsuario)("max", ctx_r2.maxDateUsuario)("showDefaultButtons", true);
  }
}
class ConsultaVentasUsuariosPage {
  constructor(navCtrl, loadingCtrl, storage, authService, alertCtrl, modalCtrl, route, commonUtils, toastCtrl) {
    this.navCtrl = navCtrl;
    this.loadingCtrl = loadingCtrl;
    this.storage = storage;
    this.authService = authService;
    this.alertCtrl = alertCtrl;
    this.modalCtrl = modalCtrl;
    this.route = route;
    this.commonUtils = commonUtils;
    this.toastCtrl = toastCtrl;
    this.showSearchBar = false;
    this.showMsgEmpty = false;
    this.malirsal = false;
    this.items = [];
    this.scroll = true;
    this.optionSelected = '1';
    this.ionSelectedUser = [];
    this.userWasSelected = '';
    this.permiso = false;
    this.filterSelected = '1';
    this.tipobolsaFiltroServicio = '0';
    this.datecalendarSelected = false;
    this.startDate = '';
    this.endDate = '';
    this.inputsBolsas = ['Tiempo Aire', 'Servicios', 'Ambas'];
    this.minDate = (0,date_fns__WEBPACK_IMPORTED_MODULE_6__["default"])(new Date().setDate(new Date().getDate() + 1), 'yyyy-MM-dd');
    this.maxDate = (0,date_fns__WEBPACK_IMPORTED_MODULE_6__["default"])(new Date().setDate(new Date().getDate() + 5), 'yyyy-MM-dd');
    this.minDateUsuario = (0,date_fns__WEBPACK_IMPORTED_MODULE_6__["default"])(new Date().setMonth(new Date().getMonth() - 3), 'yyyy-MM-dd');
    this.maxDateUsuario = (0,date_fns__WEBPACK_IMPORTED_MODULE_6__["default"])(new Date(), 'yyyy-MM-dd');
    this.isOpen = false;
    this.application = _environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const config = yield _this.storage.get('config');
      _this.permiso = config['show-all-sales'];
      const params = _this.route.snapshot.queryParams;
      console.log("Params init::", params);
      if (params) {
        _this.user = params;
        _this.ionSelectedUser.push(_this.user);
        _this.optionSelected = '3';
        _this.initItemsSelectedUser(_this.user.id_usuario);
      } else _this.optionSelected = '1';
    })();
  }
  closeModal() {
    this.modalCtrl.dismiss();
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
          _this2.malirsal = true;
          _this2.commonUtils.mensajeAlert('Validación', 'Error ' + result.error + ': ' + result.message);
        } else {
          if (result.data.length > 0) {
            _this2.setSells(result.data);
            console.log(`long data`, result.data.length);
          } else {
            _this2.presentToast();
            _this2.scroll = false;
          }
        }
        _this2.showMsgEmpty = !(_this2.items.length > 0);
      } catch (error) {
        loading === null || loading === void 0 || loading.dismiss();
        console.error(`Error en ${serviceName}: `, error);
        const message = error.message || 'Error al Obtener Ventas<br>Intentalo de Nuevo';
        _this2.commonUtils.mensajeAlert('Error', message, '/inicio');
      }
    }).apply(this, arguments);
  }
  doInfinite(infiniteScroll) {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this3.datecalendarSelected) {
        const lastId = _this3.items[_this3.items.length - 1].id;
        yield _this3.getSalesByDate(_this3.tipobolsaFiltroServicio, lastId, false);
      } else {
        yield _this3.getSales(_this3.tipobolsaFiltroServicio, false);
      }
      yield infiniteScroll.target.complete();
    })();
  }
  formatDate(value) {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this4.modalCtrl.dismiss();
      const fechaSelect = (0,date_fns__WEBPACK_IMPORTED_MODULE_6__["default"])((0,date_fns__WEBPACK_IMPORTED_MODULE_7__["default"])(value), 'yyyy-MM-dd');
      const alertbolsa = yield _this4.alertCtrl.create({
        header: 'Bolsa venta programada',
        inputs: _this4.inputsBolsas.map((bolsa, index) => {
          return {
            type: 'radio',
            label: bolsa,
            value: index
          };
        }),
        buttons: [{
          text: 'Cancelar',
          role: 'cancel',
          cssClass: 'secondary'
        }, {
          text: 'Aceptar',
          handler: function () {
            var _ref = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (data) {
              const [key, nip] = yield Promise.all([_this4.storage.get('key'), _this4.storage.get('nipc')]);
              console.log('fecha = ' + fechaSelect);
              const bolsaBusqueda = data === 0 ? '1' : data === 1 ? '2' : '0';
              let uri = `key=${key}&nip=${nip}&fecha=${fechaSelect}&fechaFin=${fechaSelect}&bolsa=${bolsaBusqueda}`;
              let serviceName = 'getSales';
              if (_this4.optionSelected === '3') {
                _this4.userWasSelected = _this4.user.id_usuario;
                uri += '&usuarioID=' + _this4.userWasSelected;
                serviceName = 'getSalesUsers';
              }
              _this4.items = [];
              _this4.callSalesService(uri, serviceName);
            });
            return function handler(_x3) {
              return _ref.apply(this, arguments);
            };
          }()
        }]
      });
      alertbolsa.present();
    })();
  }
  selectChange(ev) {
    const selected = ev.detail.value;
    if (selected == '2') {
      this.navCtrl.navigateRoot('/consta-venta-filtro');
    } else {
      this.filterSelected = '1';
      this.tipobolsaFiltroServicio = '0';
      if (selected == '1') {
        this.initItems();
      } else {
        this.userWasSelected = this.ionSelectedUser[0].id_usuario;
        this.initItemsSelectedUser(this.userWasSelected);
      }
    }
  }
  presentToast() {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const toast = yield _this5.toastCtrl.create({
        message: 'No se encontraron mas ventas.',
        position: 'top',
        duration: 1800
      });
      toast.present();
    })();
  }
  setSells(ventas) {
    let icon, color;
    for (let i = 0; i < ventas.length; i++) {
      if (this.filterSelected == '1' || this.filterSelected == '2' && ventas[i].Bolsa == 'Tiempo Aire' || this.filterSelected == '3' && ventas[i].Bolsa == 'Pago de Servicios') {
        switch (ventas[i].Status.trim()) {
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
            color = 'siprel';
            break;
          default:
            break;
        }
        this.items.push({
          id: ventas[i].TransID,
          carrier: ventas[i].Carrier,
          date: ventas[i].Fecha,
          telephone: ventas[i].Telefono,
          ammount: ventas[i].Monto,
          status: icon,
          estatus: ventas[i].Status,
          colorIcon: color,
          folio: ventas[i].Folio,
          charge: ventas[i].Cargo,
          bonus: ventas[i].Abono,
          via: ventas[i].Via,
          area: ventas[i].Región,
          timeout: ventas[i].Timeout,
          ip: ventas[i].IP,
          balanceBag: ventas[i].Bolsa,
          finalBalance: ventas[i]['Saldo Final'],
          commission: ventas[i].Comision,
          note: ventas[i].Nota,
          pin: ventas[i].pin ? ventas[i].pin : "",
          logoCarrier: ventas[i].logo
        });
      }
    }
    this.items.sort((a, b) => {
      const dateA = new Date(a.date);
      const dateB = new Date(b.date);
      return dateB.getTime() - dateA.getTime();
    });
    this.showMsgEmpty === false ? this.scroll = true : this.scroll = false;
  }
  initItems() {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (fechaCalendarioEnUso = null) {
      _this6.malirsal = false;
      _this6.items = [];
      const [key, nip] = yield Promise.all([_this6.storage.get('key'), _this6.storage.get('nipc')]);
      let uri = `key=${key}&nip=${nip}&bolsa=${_this6.tipobolsaFiltroServicio}`;
      if (fechaCalendarioEnUso) uri += `&fecha=${fechaCalendarioEnUso}&fechaFin=${fechaCalendarioEnUso}`;
      _this6.callSalesService(uri, 'lastSales');
    }).apply(this, arguments);
  }
  detail(params) {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        yield Promise.all([_this7.storage.remove('printData'), _this7.storage.set('processData', params)]);
        _this7.navCtrl.navigateForward('/detail-sell');
      } catch (error) {
        console.error('Error::', error);
        _this7.commonUtils.mensajeAlert('Error', 'No se puede completar la operación.<br>Por favor libere espacio e inténtelo de nuevo.', '/inicio');
      }
    })();
  }
  showfilter() {
    var _this8 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const checked = _this8.filterSelected == '1' ? 0 : _this8.filterSelected == '2' ? 1 : 2;
      const alert = yield _this8.alertCtrl.create({
        header: 'Filtrar ultimas ventas por:',
        inputs: _this8.inputsBolsas.map((bolsa, index) => {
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
            if (data === 2) {
              _this8.filterSelected = '1';
              _this8.tipobolsaFiltroServicio = '0';
            } else if (data === 0) {
              _this8.filterSelected = '2';
              _this8.tipobolsaFiltroServicio = '1';
            } else if (data === 1) {
              _this8.filterSelected = '3';
              _this8.tipobolsaFiltroServicio = '2';
            }
            _this8.scroll = true;
            if (_this8.optionSelected == '3') {
              _this8.userWasSelected = _this8.ionSelectedUser[0].id_usuario;
              _this8.initItemsSelectedUser(_this8.userWasSelected);
            } else {
              _this8.initItems();
            }
          }
        }]
      });
      alert.present();
    })();
  }
  openCalendar() {
    var _this9 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const alertbolsa = yield _this9.alertCtrl.create({
        header: 'Selecciona un tipo de bolsa',
        inputs: _this9.inputsBolsas.map((bolsa, index) => {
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
              const bolsaBusqueda = data === 0 ? '1' : data === 1 ? '2' : '0';
              const periodos = [{
                label: 'Hoy',
                value: 'hoy'
              }, {
                label: 'Ayer',
                value: 'ayer'
              },
              // { label: 'Últimos 7 días', value: 'semana' },
              // { label: 'Este mes', value: 'mes' },
              {
                label: 'Otro',
                value: 'calendar'
              }];
              const alert = yield _this9.alertCtrl.create({
                header: 'Buscar por fecha',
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
                      _this9.filterSelected = '1';
                      _this9.tipobolsaFiltroServicio = '0';
                      const myDate = new Date();
                      let anterior = new Date();
                      if (data == 'hoy') {
                        _this9.show(myDate, anterior, bolsaBusqueda);
                      } else if (data == 'ayer') {
                        myDate.setDate(myDate.getDate() - 1);
                        anterior = myDate;
                        _this9.show(myDate, anterior, bolsaBusqueda);
                      } else if (data == 'mes') {
                        anterior = new Date(myDate.getFullYear(), myDate.getMonth(), 1);
                        _this9.show(myDate, anterior, bolsaBusqueda);
                      } else if (data == 'calendar') {
                        // await this.showCalendar(myDate, anterior, bolsaBusqueda);
                        _this9.isOpen = true;
                        //return;
                      }
                    });
                    return function handler(_x5) {
                      return _ref3.apply(this, arguments);
                    };
                  }()
                }]
              });
              alert.present();
            });
            return function handler(_x4) {
              return _ref2.apply(this, arguments);
            };
          }()
        }]
      });
      alertbolsa.present();
    })();
  }
  showCalendar(myDate, anterior, bolsaBusqueda) {
    var _this0 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const currentYear = myDate.getFullYear();
      const currentMonth = myDate.getMonth();
      const monthNames = ['Enero', 'Febrero', 'Marzo', 'Abril', 'Mayo', 'Junio', 'Julio', 'Agosto', 'Septiembre', 'Octubre', 'Noviembre', 'Diciembre'];
      const startMonth = Math.max(currentMonth - 3, 0);
      const availableMonths = monthNames.slice(startMonth, currentMonth);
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
        buttons: [{
          text: 'Cancelar',
          role: 'cancel'
        }, {
          text: 'Aceptar',
          handler: function () {
            var _ref4 = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (data) {
              myDate = new Date(currentYear, data + 1, 0);
              anterior = new Date(currentYear, data, 1);
              yield _this0.show(myDate, anterior, bolsaBusqueda);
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
  confirm(date) {
    var _this1 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this1.startDate = (0,date_fns__WEBPACK_IMPORTED_MODULE_6__["default"])((0,date_fns__WEBPACK_IMPORTED_MODULE_7__["default"])(date), 'yyyy-MM-dd');
      _this1.endDate = (0,date_fns__WEBPACK_IMPORTED_MODULE_6__["default"])((0,date_fns__WEBPACK_IMPORTED_MODULE_7__["default"])(date), 'yyyy-MM-dd');
      _this1.datecalendarSelected = true;
      _this1.isOpen = false;
      yield _this1.getSalesByDate(_this1.tipobolsaFiltroServicio);
    })();
  }
  show(_x7) {
    var _this10 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (date, enddate = null, bolsaBusqueda) {
      _this10.startDate = yield _this10.getDate(date);
      _this10.endDate = enddate ? yield _this10.getDate(enddate) : date;
      _this10.datecalendarSelected = true;
      yield _this10.getSalesByDate(bolsaBusqueda);
    }).apply(this, arguments);
  }
  getSalesByDate(_x8) {
    var _this11 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (bolsaBusqueda, lastId = null, conLoading = true) {
      const [key, nip] = yield Promise.all([_this11.storage.get('key'), _this11.storage.get('nipc')]);
      let uri = `key=${key}&nip=${nip}&fecha=${_this11.startDate}&fechaFin=${_this11.endDate}&bolsa=${bolsaBusqueda}`;
      let serviceName = 'getSales';
      if (_this11.optionSelected == '3') {
        _this11.userWasSelected = _this11.user.id_usuario;
        uri += '&usuarioID=' + _this11.userWasSelected;
        serviceName = 'getSalesUsers';
      }
      if (!lastId) _this11.items = [];else uri += '&last=' + lastId;
      yield _this11.callSalesService(uri, serviceName, conLoading);
    }).apply(this, arguments);
  }
  getSales(_x9) {
    var _this12 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (bolsaBusqueda, conLoading = true) {
      const [key, nip] = yield Promise.all([_this12.storage.get('key'), _this12.storage.get('nipc')]);
      const lastId = _this12.items[_this12.items.length - 1].id;
      let uri = `key=${key}&nip=${nip}&bolsa=${bolsaBusqueda}&last=${lastId}`;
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
    this.filterSelected = '1';
    this.tipobolsaFiltroServicio = '0';
    this.datecalendarSelected = false;
    if (this.optionSelected == '3') {
      const id_usuario = this.ionSelectedUser[0].id_usuario;
      this.initItemsSelectedUser(id_usuario);
    } else {
      this.initItems();
    }
    refresher.target.complete();
    this.scroll = true;
  }
  initItemsSelectedUser(_x0) {
    var _this13 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (id_usuario, fechaCalendarioEnUso = null) {
      _this13.malirsal = false;
      _this13.items = [];
      const [key, nip] = yield Promise.all([_this13.storage.get('key'), _this13.storage.get('nipc')]);
      let uri = `key=${key}&nip=${nip}&usuarioID=${id_usuario}&bolsa=${_this13.tipobolsaFiltroServicio}`;
      if (fechaCalendarioEnUso) uri += `&fecha=${fechaCalendarioEnUso}&fechaFin=${fechaCalendarioEnUso}`;
      _this13.callSalesService(uri, 'lastSalesUsers');
    }).apply(this, arguments);
  }
}
_ConsultaVentasUsuariosPage = ConsultaVentasUsuariosPage;
_ConsultaVentasUsuariosPage.ɵfac = function ConsultaVentasUsuariosPage_Factory(t) {
  return new (t || _ConsultaVentasUsuariosPage)(_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_2__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_3__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.ModalController), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_angular_router__WEBPACK_IMPORTED_MODULE_10__.ActivatedRoute), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_4__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.ToastController));
};
_ConsultaVentasUsuariosPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineComponent"]({
  type: _ConsultaVentasUsuariosPage,
  selectors: [["app-consulta-ventas-usuarios"]],
  decls: 34,
  vars: 14,
  consts: [["fab", ""], ["date", ""], ["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "", "text", "", 3, "click"], [1, "page-items-card", "pt-home"], ["vertical", "top", "horizontal", "end", "slot", "fixed"], ["aria-label", "Filtros"], ["name", "filter-outline"], ["side", "bottom"], ["ion-fab", "", "aria-label", "Filtrar", 3, "click"], ["ion-fab", "", "aria-label", "Elegir fechas", 3, "click"], ["name", "calendar-number-outline"], ["ion-fab", "", "id", "open-modal-filter", "aria-label", "Filtrar por horario", 3, "ngClass"], ["name", "time-outline"], [1, "margin-sm"], ["size", "12", 1, "ion-text-center"], ["okText", "Aceptar", "cancelText", "Cancelar", "class", "inputs", 3, "ngModel", "ngModelChange", "ionChange", 4, "ngIf"], ["text-center", "", 4, "ngIf"], ["slot", "fixed", 3, "ionRefresh"], ["class", "vertical-align-content ion-text-center pt-3", 4, "ngIf"], [1, "margin-sm", "pt-sm-2"], ["role", "button", "tabindex", "0", "class", "border-bottom mb-1", 3, "click", 4, "ngFor", "ngForOf"], [3, "ionInfinite", 4, "ngIf"], ["trigger", "open-modal-filter", 3, "breakpoints", "initialBreakpoint"], [3, "didDismiss", "isOpen", "breakpoints", "initialBreakpoint"], ["okText", "Aceptar", "cancelText", "Cancelar", 1, "inputs", 3, "ngModelChange", "ionChange", "ngModel"], ["value", "1", "selected", ""], ["value", "2"], ["value", "3", 4, "ngFor", "ngForOf"], ["value", "3"], ["text-center", ""], [1, "u-fs-17"], [1, "vertical-align-content", "ion-text-center", "pt-3"], ["alt", "", 1, "u-w-30", 3, "src"], ["src", "assets/icon/empty/nadamalirsalpuede.png", "alt", ""], ["role", "button", "tabindex", "0", 1, "border-bottom", "mb-1", 3, "click"], ["size", "2", 1, "io-align-center"], [1, "avatar", "avatar-50", "shadow", "rounded-10", "bgwhite"], ["alt", "", 2, "height", "auto", "vertical-align", "middle", 3, "src"], ["size", "7"], ["color", "primary", 1, "text-color-theme", "mb0"], [1, "mb0"], [1, "mb0", "small", "text-muted"], ["size", "3", 1, "io-align-center"], [1, "d-sm-block"], [3, "color"], [3, "ionInfinite"], ["slot", "end"], ["aria-label", "Cerrar", 3, "click"], ["slot", "icon-only", "name", "close-outline", 1, "pd6"], ["size", "12", 1, "io-align-center", "u-grid-center"], ["presentation", "date", 3, "ionChange", "min", "max"], ["presentation", "date", "cancelText", "Cancelar", "doneText", "Aceptar", 3, "ionChange", "min", "max", "showDefaultButtons"]],
  template: function ConsultaVentasUsuariosPage_Template(rf, ctx) {
    if (rf & 1) {
      const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 2)(2, "ion-buttons", 3)(3, "ion-back-button", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function ConsultaVentasUsuariosPage_Template_ion_back_button_click_3_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx.navCtrl.back());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](4, "ion-title");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](5, "Consultar ventas");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](6, "ion-content", 5)(7, "ion-fab", 6)(8, "ion-fab-button", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](9, "ion-icon", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](10, "ion-fab-list", 9, 0)(12, "ion-fab-button", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function ConsultaVentasUsuariosPage_Template_ion_fab_button_click_12_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx.showfilter());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](13, "ion-icon", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](14, "ion-fab-button", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function ConsultaVentasUsuariosPage_Template_ion_fab_button_click_14_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx.openCalendar());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](15, "ion-icon", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](16, "ion-fab-button", 13);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](17, "ion-icon", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](18, "ion-grid", 15)(19, "ion-row")(20, "ion-col", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](21, ConsultaVentasUsuariosPage_ion_select_21_Template, 6, 2, "ion-select", 17)(22, ConsultaVentasUsuariosPage_div_22_Template, 3, 0, "div", 18);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](23, "ion-refresher", 19);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("ionRefresh", function ConsultaVentasUsuariosPage_Template_ion_refresher_ionRefresh_23_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx.refresh($event));
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](24, "ion-refresher-content");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](25, ConsultaVentasUsuariosPage_div_25_Template, 6, 1, "div", 20)(26, ConsultaVentasUsuariosPage_div_26_Template, 4, 0, "div", 20);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](27, "ion-grid", 21);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](28, ConsultaVentasUsuariosPage_ion_row_28_Template, 17, 7, "ion-row", 22);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](29, ConsultaVentasUsuariosPage_ion_infinite_scroll_29_Template, 2, 0, "ion-infinite-scroll", 23);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](30, "ion-modal", 24);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](31, ConsultaVentasUsuariosPage_ng_template_31_Template, 13, 2, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](32, "ion-modal", 25);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("didDismiss", function ConsultaVentasUsuariosPage_Template_ion_modal_didDismiss_32_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx.isOpen = false);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](33, ConsultaVentasUsuariosPage_ng_template_33_Template, 6, 3, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](16);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngClass", "b-" + ctx.application);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.permiso);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", !ctx.permiso);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.showMsgEmpty);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.malirsal);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngForOf", ctx.items);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.scroll);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("breakpoints", _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpureFunction0"](12, _c0))("initialBreakpoint", 0.75);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("isOpen", ctx.isOpen)("breakpoints", _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpureFunction0"](13, _c0))("initialBreakpoint", 0.75);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_11__.NgClass, _angular_common__WEBPACK_IMPORTED_MODULE_11__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_11__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_12__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_12__.NgModel, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonBadge, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonDatetime, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonFab, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonFabButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonFabList, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonInfiniteScroll, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonInfiniteScrollContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonRefresher, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonRefresherContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonSelect, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonSelectOption, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonModal, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.SelectValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonBackButton],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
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
//# sourceMappingURL=src_app_pages_reports_consulta-ventas-usuarios_consulta-ventas-usuarios_module_ts.js.map