"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_bank-account_bag-list_bag-list_module_ts"],{

/***/ 50454:
/*!************************************************************************!*\
  !*** ./src/app/pages/bank-account/bag-list/bag-list-routing.module.ts ***!
  \************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   BagListPageRoutingModule: () => (/* binding */ BagListPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _bag_list_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./bag-list.page */ 53992);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _BagListPageRoutingModule;




const routes = [{
  path: '',
  component: _bag_list_page__WEBPACK_IMPORTED_MODULE_0__.BagListPage
}];
class BagListPageRoutingModule {}
_BagListPageRoutingModule = BagListPageRoutingModule;
_BagListPageRoutingModule.ɵfac = function BagListPageRoutingModule_Factory(t) {
  return new (t || _BagListPageRoutingModule)();
};
_BagListPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _BagListPageRoutingModule
});
_BagListPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](BagListPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 4607:
/*!****************************************************************!*\
  !*** ./src/app/pages/bank-account/bag-list/bag-list.module.ts ***!
  \****************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   BagListPageModule: () => (/* binding */ BagListPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _bag_list_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./bag-list-routing.module */ 50454);
/* harmony import */ var _awesome_cordova_plugins_file_opener_ngx__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @awesome-cordova-plugins/file-opener/ngx */ 15173);
/* harmony import */ var _bag_list_page__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! ./bag-list.page */ 53992);
/* harmony import */ var src_app_components_components_module__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/components/components.module */ 55553);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @angular/core */ 37580);
var _BagListPageModule;






class BagListPageModule {}
_BagListPageModule = BagListPageModule;
_BagListPageModule.ɵfac = function BagListPageModule_Factory(t) {
  return new (t || _BagListPageModule)();
};
_BagListPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineNgModule"]({
  type: _BagListPageModule
});
_BagListPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineInjector"]({
  providers: [_awesome_cordova_plugins_file_opener_ngx__WEBPACK_IMPORTED_MODULE_2__.FileOpener],
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _bag_list_routing_module__WEBPACK_IMPORTED_MODULE_1__.BagListPageRoutingModule, src_app_components_components_module__WEBPACK_IMPORTED_MODULE_4__.ComponentsModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵsetNgModuleScope"](BagListPageModule, {
    declarations: [_bag_list_page__WEBPACK_IMPORTED_MODULE_3__.BagListPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _bag_list_routing_module__WEBPACK_IMPORTED_MODULE_1__.BagListPageRoutingModule, src_app_components_components_module__WEBPACK_IMPORTED_MODULE_4__.ComponentsModule]
  });
})();

/***/ }),

/***/ 53992:
/*!**************************************************************!*\
  !*** ./src/app/pages/bank-account/bag-list/bag-list.page.ts ***!
  \**************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   BagListPage: () => (/* binding */ BagListPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _capacitor_clipboard__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @capacitor/clipboard */ 1);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/utils/menu */ 13562);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _awesome_cordova_plugins_file_opener_ngx__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @awesome-cordova-plugins/file-opener/ngx */ 15173);
/* harmony import */ var src_app_services_crashlytics_crashlytics_service__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! src/app/services/crashlytics/crashlytics.service */ 93525);
/* harmony import */ var src_app_services_descargas_descargas_service__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! src/app/services/descargas/descargas.service */ 961);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_14__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _components_tabs_tabs_component__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! ../../../components/tabs/tabs.component */ 62075);

var _BagListPage;













function BagListPage_ion_grid_7_ion_col_16_Template(rf, ctx) {
  if (rf & 1) {
    const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](0, "ion-col", 17)(1, "div", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelement"](2, "img", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](3, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](4, "Referencia de Pago");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelement"](5, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](6, "de ");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](7, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](8);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelement"](9, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](10, "ion-badge", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](11);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelement"](12, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](13, "a", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵlistener"]("click", function BagListPage_ion_grid_7_ion_col_16_Template_a_click_13_listener() {
      const bag_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵrestoreView"](_r1).$implicit;
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵresetView"](ctx_r2.clipboardCopy("Referencia", bag_r2.refPgo));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](14, "Copiar");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]()()()();
  }
  if (rf & 2) {
    const bag_r2 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵproperty"]("src", bag_r2.icon, _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵsanitizeUrl"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtextInterpolate"](bag_r2.title);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtextInterpolate"](bag_r2.refPgo);
  }
}
function BagListPage_ion_grid_7_ion_row_17_Template(rf, ctx) {
  if (rf & 1) {
    const _r4 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](0, "ion-row", 22)(1, "ion-button", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵlistener"]("click", function BagListPage_ion_grid_7_ion_row_17_Template_ion_button_click_1_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵrestoreView"](_r4);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵresetView"](ctx_r2.downPDF());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelement"](2, "ion-icon", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](3, " Descargar cuentas ");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]()();
  }
}
function BagListPage_ion_grid_7_ion_card_18_ion_card_content_4_p_3_Template(rf, ctx) {
  if (rf & 1) {
    const _r5 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](0, "p", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](1, "Cuenta: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](2, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](4, "a", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵlistener"]("click", function BagListPage_ion_grid_7_ion_card_18_ion_card_content_4_p_3_Template_a_click_4_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵrestoreView"](_r5);
      const cuenta_r6 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"]().$implicit;
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"](3);
      return _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵresetView"](ctx_r2.clipboardCopy("Cuenta", cuenta_r6.num_cuenta));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](5, "Copiar");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const cuenta_r6 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"]().$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtextInterpolate1"]("", cuenta_r6.num_cuenta, " ");
  }
}
function BagListPage_ion_grid_7_ion_card_18_ion_card_content_4_p_4_Template(rf, ctx) {
  if (rf & 1) {
    const _r7 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](0, "p", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](1, "Tarjeta: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](2, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](4, "a", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵlistener"]("click", function BagListPage_ion_grid_7_ion_card_18_ion_card_content_4_p_4_Template_a_click_4_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵrestoreView"](_r7);
      const cuenta_r6 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"]().$implicit;
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"](3);
      return _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵresetView"](ctx_r2.clipboardCopy("Tarjeta", cuenta_r6.tarjeta));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](5, "Copiar");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const cuenta_r6 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"]().$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtextInterpolate1"]("", cuenta_r6.tarjeta, " ");
  }
}
function BagListPage_ion_grid_7_ion_card_18_ion_card_content_4_p_5_Template(rf, ctx) {
  if (rf & 1) {
    const _r8 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](0, "p", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](1, "Clabe: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](2, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](4, "a", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵlistener"]("click", function BagListPage_ion_grid_7_ion_card_18_ion_card_content_4_p_5_Template_a_click_4_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵrestoreView"](_r8);
      const cuenta_r6 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"]().$implicit;
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"](3);
      return _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵresetView"](ctx_r2.clipboardCopy("Clabe", cuenta_r6.clabe));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](5, "Copiar");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const cuenta_r6 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"]().$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtextInterpolate1"]("", cuenta_r6.clabe, " ");
  }
}
function BagListPage_ion_grid_7_ion_card_18_ion_card_content_4_p_6_Template(rf, ctx) {
  if (rf & 1) {
    const _r9 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](0, "p", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](1, "RFC: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](2, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](4, "a", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵlistener"]("click", function BagListPage_ion_grid_7_ion_card_18_ion_card_content_4_p_6_Template_a_click_4_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵrestoreView"](_r9);
      const cuenta_r6 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"]().$implicit;
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"](3);
      return _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵresetView"](ctx_r2.clipboardCopy("RFC", cuenta_r6.rfc));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](5, "Copiar");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const cuenta_r6 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"]().$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtextInterpolate1"]("", cuenta_r6.rfc, " ");
  }
}
function BagListPage_ion_grid_7_ion_card_18_ion_card_content_4_p_7_Template(rf, ctx) {
  if (rf & 1) {
    const _r10 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](0, "p", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](1, "Razon Social: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](2, "b", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](4, "a", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵlistener"]("click", function BagListPage_ion_grid_7_ion_card_18_ion_card_content_4_p_7_Template_a_click_4_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵrestoreView"](_r10);
      const cuenta_r6 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"]().$implicit;
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"](3);
      return _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵresetView"](ctx_r2.clipboardCopy("Razon Social", cuenta_r6.razon));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](5, "Copiar");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const cuenta_r6 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"]().$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtextInterpolate1"]("", cuenta_r6.razon, " ");
  }
}
function BagListPage_ion_grid_7_ion_card_18_ion_card_content_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](0, "ion-card-content", 28)(1, "h2", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtemplate"](3, BagListPage_ion_grid_7_ion_card_18_ion_card_content_4_p_3_Template, 6, 1, "p", 29)(4, BagListPage_ion_grid_7_ion_card_18_ion_card_content_4_p_4_Template, 6, 1, "p", 29)(5, BagListPage_ion_grid_7_ion_card_18_ion_card_content_4_p_5_Template, 6, 1, "p", 29)(6, BagListPage_ion_grid_7_ion_card_18_ion_card_content_4_p_6_Template, 6, 1, "p", 29)(7, BagListPage_ion_grid_7_ion_card_18_ion_card_content_4_p_7_Template, 6, 1, "p", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelement"](8, "hr");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const cuenta_r6 = ctx.$implicit;
    const banco_r11 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"]().$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtextInterpolate2"]("", banco_r11.nombre, " - ", cuenta_r6.numCorto, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵproperty"]("ngIf", cuenta_r6.num_cuenta != "");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵproperty"]("ngIf", cuenta_r6.tarjeta != "");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵproperty"]("ngIf", cuenta_r6.clabe != "");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵproperty"]("ngIf", cuenta_r6.rfc != "");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵproperty"]("ngIf", cuenta_r6.razon != "");
  }
}
function BagListPage_ion_grid_7_ion_card_18_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](0, "ion-card", 25)(1, "div")(2, "div", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelement"](3, "img", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtemplate"](4, BagListPage_ion_grid_7_ion_card_18_ion_card_content_4_Template, 9, 7, "ion-card-content", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const banco_r11 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵproperty"]("src", banco_r11.imagen, _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵsanitizeUrl"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵproperty"]("ngForOf", banco_r11.cuentas);
  }
}
function BagListPage_ion_grid_7_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](0, "ion-grid", 8)(1, "ion-row")(2, "ion-col", 9)(3, "div", 10)(4, "h6", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](5, "\u00A1IMPORTANTE!");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](6, "p", 12);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](7, "Recuerda que puedes ingresar tu ");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](8, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](9, "Referencia de Pago");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](10, " al hacer tu dep\u00F3sito bancario, para que tu compra de saldo se refleje m\u00E1s r\u00E1pido y no tengas que reportar el pago en el sistema.");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](11, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](12, "Puedes escribirla en los campos: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](13, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](14, "Referencia, Concepto de pago, Referencia Alfan\u00FAmerica \u00F3 Motivo de Pago.");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]()()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](15, "ion-row", 13);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtemplate"](16, BagListPage_ion_grid_7_ion_col_16_Template, 15, 3, "ion-col", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtemplate"](17, BagListPage_ion_grid_7_ion_row_17_Template, 4, 0, "ion-row", 15)(18, BagListPage_ion_grid_7_ion_card_18_Template, 5, 2, "ion-card", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"](16);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵproperty"]("ngForOf", ctx_r2.listBags);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵproperty"]("ngIf", ctx_r2.urlPDF);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵproperty"]("ngForOf", ctx_r2.CuentasBanco);
  }
}
function BagListPage_ion_grid_8_ion_card_1_ion_card_content_4_Template(rf, ctx) {
  if (rf & 1) {
    const _r13 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](0, "ion-card-content", 28)(1, "h2", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](2, "Deposita o transfiere");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](3, "p", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](4, "Banco: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](5, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](7, "p", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](8, " Nombre: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](9, "b", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](10);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](11, "a", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵlistener"]("click", function BagListPage_ion_grid_8_ion_card_1_ion_card_content_4_Template_a_click_11_listener() {
      const cuenta_r14 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵrestoreView"](_r13).$implicit;
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"](3);
      return _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵresetView"](ctx_r2.clipboardCopy("Nombre", cuenta_r14.razon));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](12, "Copiar");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](13, "p", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](14, " No. de Ruta: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](15, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](16);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](17, "a", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵlistener"]("click", function BagListPage_ion_grid_8_ion_card_1_ion_card_content_4_Template_a_click_17_listener() {
      const cuenta_r14 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵrestoreView"](_r13).$implicit;
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"](3);
      return _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵresetView"](ctx_r2.clipboardCopy("Ruta", cuenta_r14.clabe));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](18, "Copiar");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](19, "p", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](20, " No. de Cuenta: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](21, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](22);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](23, "a", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵlistener"]("click", function BagListPage_ion_grid_8_ion_card_1_ion_card_content_4_Template_a_click_23_listener() {
      const cuenta_r14 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵrestoreView"](_r13).$implicit;
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"](3);
      return _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵresetView"](ctx_r2.clipboardCopy("Cuenta", cuenta_r14.num_cuenta));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](24, "Copiar");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](25, "p", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](26, " Direccion: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](27, "b", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](28, "17291 Irvine Blvd, Suite 425. Tustin, CA 92780 ");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](29, "a", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵlistener"]("click", function BagListPage_ion_grid_8_ion_card_1_ion_card_content_4_Template_a_click_29_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵrestoreView"](_r13);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"](3);
      return _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵresetView"](ctx_r2.clipboardCopy("Direccion", "17291 Irvine Blvd, Suite 425. Tustin, CA 92780"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](30, "Copiar");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelement"](31, "hr");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](32, "div", 11)(33, "ion-button", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵlistener"]("click", function BagListPage_ion_grid_8_ion_card_1_ion_card_content_4_Template_ion_button_click_33_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵrestoreView"](_r13);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"](3);
      return _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵresetView"](ctx_r2.goToPage("/bag-sales-report"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](34, "Reportar compra");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]()()();
  }
  if (rf & 2) {
    const cuenta_r14 = ctx.$implicit;
    const banco_r15 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"]().$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtextInterpolate"](banco_r15.nombre);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtextInterpolate1"]("", cuenta_r14.razon, " ");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtextInterpolate1"]("", cuenta_r14.clabe, " ");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtextInterpolate1"]("", cuenta_r14.num_cuenta, " ");
  }
}
function BagListPage_ion_grid_8_ion_card_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](0, "ion-card", 25)(1, "div")(2, "div", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelement"](3, "img", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtemplate"](4, BagListPage_ion_grid_8_ion_card_1_ion_card_content_4_Template, 35, 4, "ion-card-content", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const banco_r15 = ctx.$implicit;
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵproperty"]("src", ctx_r2.cardIcon, _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵsanitizeUrl"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵproperty"]("ngForOf", banco_r15.cuentas);
  }
}
function BagListPage_ion_grid_8_Template(rf, ctx) {
  if (rf & 1) {
    const _r12 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](0, "ion-grid", 8);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtemplate"](1, BagListPage_ion_grid_8_ion_card_1_Template, 5, 2, "ion-card", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](2, "ion-card")(3, "div", 11)(4, "ion-card-content", 28)(5, "h2", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](6, "Zelle");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](7, "div", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelement"](8, "img", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](9, "p", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](10, "Escanea el c\u00F3digo QR para realizar tu pago o info@pagolatino.com");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](11, "ion-card", 25)(12, "div", 11)(13, "ion-card-content", 28)(14, "h2", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](15, "Solicitar saldo (eCheck)");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](16, "h2");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](17, "Realiza el registro para solicitar saldo para tu cuenta, recuerda leer los terminos y condiciones");
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](18, "ion-button", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵlistener"]("click", function BagListPage_ion_grid_8_Template_ion_button_click_18_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵrestoreView"](_r12);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵresetView"](ctx_r2.goToPage("/solicitud"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](19);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]()()()()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵproperty"]("ngForOf", ctx_r2.CuentasBanco);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵproperty"]("src", ctx_r2.imgQR, _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵsanitizeUrl"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"](10);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵproperty"]("disabled", !ctx_r2.registroAvaible);
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtextInterpolate1"](" ", ctx_r2.registroAvaible ? "Registro" : "Tienes una solicitud en proceso", " ");
  }
}
class BagListPage {
  constructor(navCtrl, loadingCtrl, authService, storage, menuProvider, toastController, commonUtils, fileOpener, crashlytics, descargas) {
    this.navCtrl = navCtrl;
    this.loadingCtrl = loadingCtrl;
    this.authService = authService;
    this.storage = storage;
    this.menuProvider = menuProvider;
    this.toastController = toastController;
    this.commonUtils = commonUtils;
    this.fileOpener = fileOpener;
    this.crashlytics = crashlytics;
    this.descargas = descargas;
    this.CuentasBanco = [];
    this.listBags = [];
    this.cardIcon = 'assets/icon/menuN/recarga-saldo.png';
    this.imgQR = 'assets/icon/menuN/qrzeller.jpeg';
    this.registroAvaible = false;
    this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
    this.storage.get('cuenta').then(cuenta => {
      this.reference = cuenta.referencia;
      this.reference2 = cuenta.referencia2;
    });
  }
  ionViewWillEnter() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      yield _this.crashlytics.setCustomKey({
        key: 'view',
        value: 'bag-list',
        type: 'string'
      });
      yield _this.getBanks();
      /*
      const datos = await this.storage.get('CuentasBanco');
      const pdf = await this.storage.get('pdf_bancos');
      console.log("Datos en CuentasBanco", datos);
      if (!pdf || !datos) await this.getBanks();
      else {
        this.CuentasBanco = datos.filter((cuenta: any) => cuenta.cuentas.length > 0);
        this.urlPDF = pdf;
      }
      */
      _this.listBags = [{
        id: 1,
        title: "Tiempo Aire",
        refPgo: _this.reference,
        icon: 'assets/icon/menuN/recharge.png'
      }, {
        id: 2,
        title: "Pago de Servicios",
        refPgo: _this.reference2,
        icon: 'assets/icon/menuN/services.png'
      }];
      if (_this.application === 'pagolatino') yield _this.getStatusSolicitud();
    })();
  }
  getStatusSolicitud() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        const [key, nip] = yield Promise.all([_this2.storage.get('key'), _this2.storage.get('nipc')]);
        yield _this2.crashlytics.logFirebase('init getStatusSolicitud');
        const res = yield _this2.authService.postDataLoading(`key=${key}&nip=${nip}`, 'obtenerDatosWizard');
        yield _this2.crashlytics.logFirebase(`Res obtenerDatosWizard - success: ${res.success} - validate: ${res.validate}`);
        if (res.validate == false || res.success == false) {
          _this2.commonUtils.mensajeAlert('Error', `Error: ${res.error} - ${res.message}`);
        } else {
          console.log("getStatusSolicitud", res);
          if (res.GetDatosSolicitud.confirmado == 0 || !res.GetDatosSolicitud.confirmado) {
            _this2.registroAvaible = true;
          } else _this2.registroAvaible = false;
        }
        yield _this2.crashlytics.deleteUnsentReports();
      } catch (error) {
        console.error('Error en getStatusSolicitud', error);
        const message = `Error en getStatusSolicitud - ${error.message}`;
        yield _this2.crashlytics.sendError(message, error);
        _this2.commonUtils.mensajeAlert('Error', 'Error al obtener el estatus de la solicitud, intente más tarde', '/inicio');
      }
    })();
  }
  downPDF() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this3.loadingCtrl.create({
        message: 'Cargando...',
        spinner: 'bubbles'
      });
      loading.present();
      console.log('Descargar PDF...');
      _this3.crashlytics.logFirebase('init downPDF: Descargar PDF...');
      console.log(_this3.urlPDF);
      try {
        const time = Date.now();
        const PDF_FILENAME = `Cuentas-${time}.pdf`;
        const permission = yield _this3.descargas.pedirPermiso();
        if (!permission) {
          loading.dismiss();
          _this3.commonUtils.mensajeAlert('Error', 'Los permisos de almacenamiento son necesarios para descargar el archivo');
          return;
        }
        const pdfPath = yield _this3.descargas.descargar(_this3.urlPDF, PDF_FILENAME);
        loading.dismiss();
        _this3.commonUtils.mensajeAlert('Cuentas bancarias', 'Los documentos se guardaron en la carpeta Documentos de su dispositivo.');
        yield _this3.fileOpener.open(pdfPath, 'application/pdf');
        yield _this3.crashlytics.deleteUnsentReports();
      } catch (error) {
        loading.dismiss();
        console.error("Error al Descargar PDF", error);
        const message = `Error al Descargar PDF - ${error.message}`;
        yield _this3.crashlytics.sendError(message, error);
        _this3.commonUtils.mensajeAlert('Error', 'No se puede completar la operación. Por favor libere espacio e inténtelo de nuevo.');
      }
    })();
  }
  getBanks() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this4.crashlytics.logFirebase('init getBanks');
      try {
        const [key, nip] = yield Promise.all([_this4.storage.get('key'), _this4.storage.get('nipc')]);
        const res = yield _this4.authService.postDataLoading(`key=${key}&nip=${nip}`, 'getBancosCte');
        console.log("getBanks", res);
        if (!res.success) {
          _this4.commonUtils.mensajeAlert('Error', `Error: ${res.error} - ${res.message}`, '/inicio');
        } else {
          _this4.CuentasBanco = _this4.soloCuentasDeVista(res.data);
          _this4.urlPDF = res.extra.descarga.pdf;
          yield Promise.all([_this4.storage.set('CuentasBanco', res.data), _this4.storage.set('pdf_bancos', res.extra.descarga.pdf)]);
        }
      } catch (error) {
        console.error('Error en getBanks', error);
        const message = `Error en getBanks - ${error.message}`;
        yield _this4.crashlytics.sendError(message, error);
        _this4.commonUtils.mensajeAlert('Error', 'Error al obtener los bancos, intente más tarde', '/inicio');
      }
    })();
  }
  /**
   * getBancosCte manda `view`: 1 = Vista y Reporte, 2 = Solo en Reporte.
   * "¿Dónde depositar?" solo muestra lo de view 1; lo de view 2 sigue disponible en
   * Reporte de compra (/banks), que usa la lista completa guardada en CuentasBanco.
   * `view` viene en cada cuenta y como texto ("1"/"2"). Sin `view` (API anterior) se muestra.
   */
  soloCuentasDeVista(bancos) {
    return (bancos || []).map(banco => ({
      ...banco,
      cuentas: (banco.cuentas || []).filter(cuenta => Number(cuenta.view) !== 2)
    })).filter(banco => banco.cuentas.length > 0);
  }
  clipboardCopy(copy, value) {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      yield _capacitor_clipboard__WEBPACK_IMPORTED_MODULE_2__.Clipboard.write({
        string: value
      });
      const toast = yield _this5.toastController.create({
        message: 'Se copio ' + copy + ' en el portapapeles',
        duration: 2500
      });
      toast.present();
    })();
  }
  goToPage(page) {
    this.navCtrl.navigateForward(page);
  }
  showMenu() {
    this.menuProvider.showMenu();
  }
}
_BagListPage = BagListPage;
_BagListPage.ɵfac = function BagListPage_Factory(t) {
  return new (t || _BagListPage)(_angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_12__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_13__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_3__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_4__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵdirectiveInject"](src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_5__.MenuProvider), _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_13__.ToastController), _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_6__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵdirectiveInject"](_awesome_cordova_plugins_file_opener_ngx__WEBPACK_IMPORTED_MODULE_7__.FileOpener), _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵdirectiveInject"](src_app_services_crashlytics_crashlytics_service__WEBPACK_IMPORTED_MODULE_8__.CrashlyticsService), _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵdirectiveInject"](src_app_services_descargas_descargas_service__WEBPACK_IMPORTED_MODULE_9__.DescargasService));
};
_BagListPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵdefineComponent"]({
  type: _BagListPage,
  selectors: [["app-bag-list"]],
  decls: 10,
  vars: 4,
  consts: [["mode", "ios", 3, "translucent"], ["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "/inicio", "text", ""], [1, "ion-text-md-center"], [1, "pt-home", 3, "fullscreen"], ["class", "margin-sm-2", 4, "ngIf"], [1, "mt-35"], [1, "margin-sm-2"], ["size", "12", 1, "mb-2"], [1, "alert-info"], [1, "ion-text-center"], [1, "mb-1"], [1, "pt-2"], ["size", "6", "class", "ion-text-center", 4, "ngFor", "ngForOf"], ["class", "ion-justify-content-center", 4, "ngIf"], ["class", "u-pt-10", 4, "ngFor", "ngForOf"], ["size", "6", 1, "ion-text-center"], ["text-center", ""], ["alt", "", 1, "logo-bag", 3, "src"], ["color", "tertiary", 2, "font-size", "16px", "margin", "5px"], ["role", "button", "tabindex", "0", 1, "u-enlace-accion", "u-enlace-en-linea", 3, "click"], [1, "ion-justify-content-center"], [3, "click"], ["slot", "start", "name", "document-outline"], [1, "u-pt-10"], ["alt", "Logo del banco", 1, "logo-bank", 3, "src"], ["class", "cuenta", 4, "ngFor", "ngForOf"], [1, "cuenta"], ["text-wrap", "", 4, "ngIf"], ["text-wrap", ""], ["float-right", "", "role", "button", "tabindex", "0", 1, "u-enlace-accion", "u-enlace-en-linea", 3, "click"], [1, "u-fs-xs"], ["alt", "C\u00F3digo QR", 3, "src"], [3, "click", "disabled"]],
  template: function BagListPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](0, "ion-header", 0)(1, "ion-toolbar", 1)(2, "ion-buttons", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelement"](3, "ion-back-button", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](4, "ion-title", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtext"](5, "Cuentas bancarias");
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementStart"](6, "ion-content", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵtemplate"](7, BagListPage_ion_grid_7_Template, 19, 3, "ion-grid", 6)(8, BagListPage_ion_grid_8_Template, 20, 4, "ion-grid", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵelement"](9, "app-tabs", 7);
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵproperty"]("translucent", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵproperty"]("fullscreen", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵproperty"]("ngIf", ctx.application != "pagolatino");
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵproperty"]("ngIf", ctx.application == "pagolatino");
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_14__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_14__.NgIf, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonBadge, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonCardContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonBackButton, _components_tabs_tabs_component__WEBPACK_IMPORTED_MODULE_10__.TabsComponent],
  styles: [".alert-simple[_ngcontent-%COMP%] {\n  background-color: #fffbf0;\n  border: 1px solid #ffc409;\n  padding: 10px;\n  border-radius: 12px;\n  font-size: small;\n  margin: 10px;\n  margin-bottom: 0px;\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvcGFnZXMvYmFuay1hY2NvdW50L2JhZy1saXN0L2JhZy1saXN0LnBhZ2Uuc2NzcyJdLCJuYW1lcyI6W10sIm1hcHBpbmdzIjoiQUFBQTtFQUNJLHlCQUFBO0VBQ0EseUJBQUE7RUFDQSxhQUFBO0VBQ0EsbUJBQUE7RUFDQSxnQkFBQTtFQUNBLFlBQUE7RUFDQSxrQkFBQTtBQUNKIiwic291cmNlc0NvbnRlbnQiOlsiLmFsZXJ0LXNpbXBsZSB7XG4gICAgYmFja2dyb3VuZC1jb2xvcjogI2ZmZmJmMDtcbiAgICBib3JkZXI6IDFweCBzb2xpZCAjZmZjNDA5O1xuICAgIHBhZGRpbmc6IDEwcHg7XG4gICAgYm9yZGVyLXJhZGl1czogMTJweDtcbiAgICBmb250LXNpemU6IHNtYWxsO1xuICAgIG1hcmdpbjogMTBweDtcbiAgICBtYXJnaW4tYm90dG9tOiAwcHg7XG59Il0sInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ })

}]);
//# sourceMappingURL=src_app_pages_bank-account_bag-list_bag-list_module_ts.js.map