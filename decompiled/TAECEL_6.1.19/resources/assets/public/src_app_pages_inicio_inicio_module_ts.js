"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_inicio_inicio_module_ts"],{

/***/ 69023:
/*!*******************************************************!*\
  !*** ./src/app/pages/inicio/inicio-routing.module.ts ***!
  \*******************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   InicioPageRoutingModule: () => (/* binding */ InicioPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _inicio_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./inicio.page */ 67217);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _InicioPageRoutingModule;




const routes = [{
  path: '',
  component: _inicio_page__WEBPACK_IMPORTED_MODULE_0__.InicioPage
}];
class InicioPageRoutingModule {}
_InicioPageRoutingModule = InicioPageRoutingModule;
_InicioPageRoutingModule.ɵfac = function InicioPageRoutingModule_Factory(t) {
  return new (t || _InicioPageRoutingModule)();
};
_InicioPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _InicioPageRoutingModule
});
_InicioPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](InicioPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 45678:
/*!***********************************************!*\
  !*** ./src/app/pages/inicio/inicio.module.ts ***!
  \***********************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   InicioPageModule: () => (/* binding */ InicioPageModule),
/* harmony export */   createTranslateLoader: () => (/* binding */ createTranslateLoader)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../shared/shared.module */ 93887);
/* harmony import */ var _inicio_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./inicio-routing.module */ 69023);
/* harmony import */ var _inicio_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./inicio.page */ 67217);
/* harmony import */ var _components_components_module__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! ../../components/components.module */ 55553);
/* harmony import */ var _angular_common_http__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @angular/common/http */ 46443);
/* harmony import */ var _ngx_translate_core__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @ngx-translate/core */ 90852);
/* harmony import */ var _ngx_translate_http_loader__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @ngx-translate/http-loader */ 18952);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @angular/core */ 37580);
var _InicioPageModule;









function createTranslateLoader(http) {
  return new _ngx_translate_http_loader__WEBPACK_IMPORTED_MODULE_4__.TranslateHttpLoader(http, "./assets/i18n/", ".json");
}
class InicioPageModule {}
_InicioPageModule = InicioPageModule;
_InicioPageModule.ɵfac = function InicioPageModule_Factory(t) {
  return new (t || _InicioPageModule)();
};
_InicioPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineNgModule"]({
  type: _InicioPageModule
});
_InicioPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _inicio_routing_module__WEBPACK_IMPORTED_MODULE_1__.InicioPageRoutingModule, _components_components_module__WEBPACK_IMPORTED_MODULE_3__.ComponentsModule, _ngx_translate_core__WEBPACK_IMPORTED_MODULE_6__.TranslateModule.forChild({
    loader: {
      provide: _ngx_translate_core__WEBPACK_IMPORTED_MODULE_6__.TranslateLoader,
      useFactory: createTranslateLoader,
      deps: [_angular_common_http__WEBPACK_IMPORTED_MODULE_7__.HttpClient]
    }
  })]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵsetNgModuleScope"](InicioPageModule, {
    declarations: [_inicio_page__WEBPACK_IMPORTED_MODULE_2__.InicioPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _inicio_routing_module__WEBPACK_IMPORTED_MODULE_1__.InicioPageRoutingModule, _components_components_module__WEBPACK_IMPORTED_MODULE_3__.ComponentsModule, _ngx_translate_core__WEBPACK_IMPORTED_MODULE_6__.TranslateModule]
  });
})();

/***/ }),

/***/ 67217:
/*!*********************************************!*\
  !*** ./src/app/pages/inicio/inicio.page.ts ***!
  \*********************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   InicioPage: () => (/* binding */ InicioPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var rxjs__WEBPACK_IMPORTED_MODULE_17__ = __webpack_require__(/*! rxjs */ 10819);
/* harmony import */ var rxjs_operators__WEBPACK_IMPORTED_MODULE_19__ = __webpack_require__(/*! rxjs/operators */ 33900);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _capacitor_splash_screen__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @capacitor/splash-screen */ 7661);
/* harmony import */ var src_app_services_utils_StorageKeys__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/services/utils/StorageKeys */ 20548);
/* harmony import */ var swiper__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! swiper */ 89971);
/* harmony import */ var swiper_modules__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! swiper/modules */ 91263);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_18__ = __webpack_require__(/*! @ionic/angular */ 3920);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_16__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _services_auth_service_events_service__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! ../../services/auth-service/events.service */ 97570);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_20__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_21__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! ../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_conversiones_conversiones_service__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! src/app/services/conversiones/conversiones.service */ 1435);
/* harmony import */ var src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! src/app/services/utils/menu */ 13562);
/* harmony import */ var src_app_services_ui_enlaces_service__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! src/app/services/ui/enlaces.service */ 45522);
/* harmony import */ var _ngx_translate_core__WEBPACK_IMPORTED_MODULE_22__ = __webpack_require__(/*! @ngx-translate/core */ 90852);
/* harmony import */ var src_app_services_languages_languages_service__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! src/app/services/languages/languages.service */ 55905);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var src_app_services_chatwoot_chatwoot_service__WEBPACK_IMPORTED_MODULE_14__ = __webpack_require__(/*! src/app/services/chatwoot/chatwoot.service */ 87233);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_23__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _components_tabs_tabs_component__WEBPACK_IMPORTED_MODULE_15__ = __webpack_require__(/*! ../../components/tabs/tabs.component */ 62075);

var _InicioPage;






















const _c0 = () => [0.1, 0.5, 1];
function InicioPage_ion_buttons_4_ion_badge_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "ion-badge", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate"](ctx_r2.chatwoot.sinLeer > 9 ? "9+" : ctx_r2.chatwoot.sinLeer);
  }
}
function InicioPage_ion_buttons_4_Template(rf, ctx) {
  if (rf & 1) {
    const _r2 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "ion-buttons", 32)(1, "ion-button", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function InicioPage_ion_buttons_4_Template_ion_button_click_1_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r2);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx_r2.chatwoot.abrirOAvisar());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](2, "ion-icon", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtemplate"](3, InicioPage_ion_buttons_4_ion_badge_3_Template, 2, 1, "ion-badge", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngIf", ctx_r2.chatwoot.sinLeer > 0);
  }
}
function InicioPage_ion_buttons_5_Template(rf, ctx) {
  if (rf & 1) {
    const _r4 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "ion-buttons", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function InicioPage_ion_buttons_5_Template_ion_buttons_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r4);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx_r2.verSaldos());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](1, "ion-button", 38);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](2, "ion-icon", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()();
  }
}
function InicioPage_ion_buttons_6_Template(rf, ctx) {
  if (rf & 1) {
    const _r5 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "ion-buttons", 40)(1, "ion-button", 41);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function InicioPage_ion_buttons_6_Template_ion_button_click_1_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r5);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx_r2.showNotification());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](2, "ion-icon", 42);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()();
  }
}
function InicioPage_ion_buttons_7_Template(rf, ctx) {
  if (rf & 1) {
    const _r6 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "ion-buttons", 40)(1, "ion-button", 41);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function InicioPage_ion_buttons_7_Template_ion_button_click_1_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r6);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx_r2.showNotification());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](2, "ion-icon", 42);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](3, "ion-badge", 43);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate1"](" ", ctx_r2.numNotificacion, " ");
  }
}
function InicioPage_img_15_Template(rf, ctx) {
  if (rf & 1) {
    const _r7 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "img", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("error", function InicioPage_img_15_Template_img_error_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r7);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx_r2.logo = "assets/icon/menuN/miperfil.png");
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("src", ctx_r2.logo, _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵsanitizeUrl"]);
  }
}
function InicioPage_ion_button_27_Template(rf, ctx) {
  if (rf & 1) {
    const _r8 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "ion-button", 45);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function InicioPage_ion_button_27_Template_ion_button_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r8);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx_r2.rechargeMyPhone());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](1, " Recargar n\u00FAmero ");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]();
  }
}
function InicioPage_ion_grid_28_ion_col_10_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "ion-col", 48)(1, "ion-chip", 49);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](2, "ion-icon", 53);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](3, "ion-label", 51);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate1"]("$", ctx_r2.saldoServicio, "");
  }
}
function InicioPage_ion_grid_28_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "ion-grid", 25)(1, "ion-row")(2, "ion-col", 46)(3, "ion-grid", 47)(4, "ion-row")(5, "ion-col", 48)(6, "ion-chip", 49);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](7, "ion-icon", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](8, "ion-label", 51);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](9);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtemplate"](10, InicioPage_ion_grid_28_ion_col_10_Template, 5, 1, "ion-col", 52);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()()()()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](9);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate1"]("$", ctx_r2.saldoRecarga, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngIf", ctx_r2.application !== "pagolatino");
  }
}
function InicioPage_ng_container_32_Template(rf, ctx) {
  if (rf & 1) {
    const _r9 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](1, "ion-col", 54);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function InicioPage_ng_container_32_Template_ion_col_click_1_listener() {
      const menu_r10 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r9).$implicit;
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx_r2.goToPage(menu_r10.page));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](2, "ion-card", 55)(3, "div", 56);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](4, "img", 57);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](5, "div", 58)(6, "p", 59);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const menu_r10 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("src", menu_r10.icon, _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵsanitizeUrl"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate"](menu_r10.title);
  }
}
function InicioPage_swiper_slide_39_Template(rf, ctx) {
  if (rf & 1) {
    const _r11 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "swiper-slide", 60)(1, "img", 61);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function InicioPage_swiper_slide_39_Template_img_click_1_listener() {
      const banner_r12 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r11).$implicit;
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx_r2.abrirLinkBanner(banner_r12.link));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const banner_r12 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpropertyInterpolate"]("id", banner_r12.id_banner);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("src", banner_r12.imagen, _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵsanitizeUrl"]);
  }
}
function InicioPage_ng_template_41_Template(rf, ctx) {
  if (rf & 1) {
    const _r13 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "div", 62)(1, "ion-card")(2, "ion-button", 63);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function InicioPage_ng_template_41_Template_ion_button_click_2_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r13);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx_r2.openLanguage(false));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](3, "ion-icon", 64);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementContainerStart"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](5, "hr");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](6, "p", 65);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipe"](8, "translate");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](9, "ion-item", 66)(10, "ion-select", 67);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("ionChange", function InicioPage_ng_template_41_Template_ion_select_ionChange_10_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r13);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx_r2.changeLanguage($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](11, "ion-select-option", 68);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](12);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipe"](13, "translate");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](14, "ion-select-option", 69);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](15);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipe"](16, "translate");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementContainerEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate"](_angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipeBind1"](8, 4, "HOME.CHANGE_LANGUAGE"));
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpropertyInterpolate"]("value", ctx_r2.language);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate"](_angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipeBind1"](13, 6, "LANGUAGE_EN"));
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate"](_angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipeBind1"](16, 8, "LANGUAGE_ES"));
  }
}
swiper__WEBPACK_IMPORTED_MODULE_4__["default"].use([swiper_modules__WEBPACK_IMPORTED_MODULE_5__.Pagination]);
class InicioPage {
  constructor(events, platform, navCtrl, menuCtrl, authService, alertCtrl, loadingCtrl, storage, conversiones, toastCtrl, menuProvider, enlaces, translate, languagesService, commonUtils, chatwoot) {
    this.events = events;
    this.platform = platform;
    this.navCtrl = navCtrl;
    this.menuCtrl = menuCtrl;
    this.authService = authService;
    this.alertCtrl = alertCtrl;
    this.loadingCtrl = loadingCtrl;
    this.storage = storage;
    this.conversiones = conversiones;
    this.toastCtrl = toastCtrl;
    this.menuProvider = menuProvider;
    this.enlaces = enlaces;
    this.translate = translate;
    this.languagesService = languagesService;
    this.commonUtils = commonUtils;
    this.chatwoot = chatwoot;
    this.destroy$ = new rxjs__WEBPACK_IMPORTED_MODULE_17__.Subject();
    this.config = {
      modules: [_ionic_angular__WEBPACK_IMPORTED_MODULE_18__.IonicSlides],
      pagination: {
        el: '.swiper-pagination',
        clickable: true
      },
      autoplay: {
        delay: 5000,
        pauseOnMouseEnter: true
      },
      breakpoints: {
        768: {
          slidesPerView: 1,
          spaceBetween: 10
        }
      }
    };
    this.saldoRecarga = '...';
    this.saldoServicio = '...';
    this.saldosHidden = true;
    this.permisoSaldos = false;
    this.numNotificacion = 0;
    this.CuentaID = '...';
    this.tipoUsuario = 2;
    this.banners = [];
    this.viewReport = false;
    this.language = this.translate.currentLang;
    this.modalLanguage = false;
    this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
    this.vApplication = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.VERSION;
    this.iconeviroment = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.ICONSNEW;
    this.menuCtrl.swipeGesture(true, 'main-menu');
    this.events.getCuenta$().pipe((0,rxjs_operators__WEBPACK_IMPORTED_MODULE_19__.takeUntil)(this.destroy$)).subscribe({
      next: cuenta => {
        this.CuentaID = cuenta.id;
        this.conversiones.identificar(cuenta); // user_id de Firebase = id de la cuenta
        this.NoCuenta = cuenta.uid;
      },
      error: e => console.error(e)
    });
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log('1 ngOnInit');
      _this.languagesService.languageChange$.pipe((0,rxjs_operators__WEBPACK_IMPORTED_MODULE_19__.takeUntil)(_this.destroy$)).subscribe({
        next: function () {
          var _ref = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
            return yield _this.updateVariables();
          });
          return function next() {
            return _ref.apply(this, arguments);
          };
        }(),
        error: e => console.error(e)
      });
      [_this.key, _this.nip] = yield Promise.all([_this.storage.get('key'), _this.storage.get('nipc')]);
      try {
        const config = yield _this.storage.get('config');
        _this.permisoSaldos = _this.tipoUsuario == 1 || config.verSaldo;
        yield Promise.all([_this.getSaldos(), _this.getNotificaciones(), _this.getCurrentLanguage()]);
      } catch (error) {
        console.error("Error al cargar inicio", error);
      }
      _capacitor_splash_screen__WEBPACK_IMPORTED_MODULE_2__.SplashScreen.hide({
        fadeOutDuration: 800
      });
    })();
  }
  ngOnDestroy() {
    this.destroy$.next();
    this.destroy$.complete();
  }
  updateVariables() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log('3.2 updateVariables');
      const homeTranslations = yield _this2.translate.get('HOME').toPromise();
      _this2.listMenuHome = [{
        title: homeTranslations.SELL,
        icon: _this2.iconeviroment.recharge,
        page: '/ventas'
      }, ...(_this2.rol != 4839 && (_this2.tipoUsuario == 1 || _this2.viewReport) ? [{
        title: homeTranslations.REPORT_BUY,
        icon: _this2.iconeviroment.reportascompra,
        page: '/bag-sales-report'
      }] : []), {
        title: homeTranslations.SALES,
        icon: _this2.iconeviroment.sale_report,
        page: '/consulta-ventas'
      }, ...(_this2.rol != 4839 ? [{
        title: homeTranslations.PURCHASES,
        icon: _this2.iconeviroment.purchase_report,
        page: '/consult-reports'
      }, {
        title: homeTranslations.DEPOSIT,
        icon: _this2.iconeviroment.bank_accounts,
        page: '/bag-list'
      }] : []), ...(_this2.application == 'pagolatino' ? [{
        title: homeTranslations.CHANGE_LANGUAGE,
        icon: _this2.iconeviroment.language,
        page: '/language'
      }] : [])];
    })();
  }
  ionViewWillEnter() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log('1.2 ionViewWillEnter');
      try {
        yield _this3.clearBuyReportData();
        const diff = yield _this3.authService.checkSession(false);
        if (diff > 0) {
          const [usuario, perfil, cuenta, config, vProductosTAE, vBancos] = yield Promise.all([_this3.storage.get('usuario'), _this3.storage.get('perfil'), _this3.storage.get('cuenta'), _this3.storage.get('config'), _this3.storage.get('vProductosTAE'), _this3.storage.get('vBancos')]);
          console.log('config:', config);
          _this3.tipoUsuario = usuario.tipo;
          _this3.nombre = perfil.nombre;
          _this3.carrier = perfil.carrierID;
          _this3.miTelefono = perfil.telefono;
          _this3.logo = perfil.avatar;
          _this3.NoCuenta = cuenta.uid;
          _this3.CuentaID = cuenta.id;
          _this3.rol = usuario.id_rol;
          _this3.viewReport = config.verReportePago;
          yield _this3.updateVariables();
          //validacion de version del catalogo de productos
          if (!vProductosTAE || vProductosTAE !== config.vProductos) {
            _this3.storage.get('PaisesTAE').then(paises => {
              if (paises) {
                paises.forEach(value => {
                  _this3.storage.remove(`ProductosTAE_${value.codigo}`);
                });
              }
            });
            const keysToRemove = ['ProductosTAE', 'PaisesTAE', 'countrySelect'];
            yield Promise.all(keysToRemove.map(key => _this3.storage.remove(key)));
          }
          // Validacion de version del Catalogo de Bancos
          if (!vBancos || vBancos !== config.vBancos) {
            const keysPay = ['RP_FormatoPago', 'RP_FormasPago'];
            yield Promise.all([keysPay.map(key => _this3.storage.remove(key))]);
          }
          if (_this3.esVersionMasNueva(config.vAPP, _this3.vApplication)) {
            setTimeout(() => _this3.avisarActualizacion(config.vAPP), 2000);
          }
          yield _this3.obtenerBanners();
        }
        yield _this3.authService.checkSession(true);
      } catch (error) {
        console.error("Error in ionViewWillEnter:", error);
        const keysCatch = ['ProductosTAE', 'PaisesTAE', 'countrySelect', 'RP_FormatoPago', 'RP_FormasPago'];
        yield Promise.all(keysCatch.map(key => _this3.storage.remove(key)));
        _this3.commonUtils.mensajeAlert('Error', 'Ocurrió un error al cargar la información, por favor intente de nuevo');
      }
    })();
  }
  toprofile() {
    this.navCtrl.navigateRoot('/mi-perfil');
  }
  getNotificaciones() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log('3 getNotificaciones');
      try {
        const listNotificaciones = yield _this4.authService.getNotify();
        if (Array.isArray(listNotificaciones) && listNotificaciones.length > 0) {
          _this4.numNotificacion = listNotificaciones.reduce((count, value) => count + (value['leido'] == 0 ? 1 : 0), 0);
        } else {
          _this4.numNotificacion = 0;
        }
      } catch (error) {
        console.error('Error in getNotificaciones:', error);
        _this4.numNotificacion = 0;
      }
    })();
  }
  /**
   * Clear buy report data from storage
   */
  clearBuyReportData() {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log('2.2 clearBuyReportData');
      const keysToRemove = ['RP_Bolsa', 'RP_Banco', 'RP_TipoPago', 'RP_Pasos', 'V_PASOS', 'RP_Factura', 'RP_imgReq', 'ammount', 'folioReq', 'folioAdt', 'date1', 'time', 'urlImg', 'RP_imgBese64',
      // Variables del Reporte de Compra
      'ultReports', 'processData', 'printData', 'countPrinter', 'tipoReporte',
      // Última transacción y datos del reporte
      'idCat', 'product', 'dato1', 'monto', 'idCarr',
      // Datos adicionales
      'registroTutotial', 'userRegistro', 'medio_form' // Registro y acceso del usuario
      ];
      yield Promise.all(keysToRemove.map(key => _this5.storage.remove(key)));
    })();
  }
  goToPage(page) {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (page == '/language') _this6.openLanguage(true);else _this6.navCtrl.navigateForward(page, {
        animated: true,
        animationDirection: 'forward'
      });
    })();
  }
  rechargeMyPhone() {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (!_this7.carrier || !_this7.miTelefono) _this7.commonUtils.mensajeAlert('Selecciona un operador', 'Debes seleccionar un operador para continuar', '/mi-perfil');else {
        const alert = yield _this7.alertCtrl.create({
          header: 'Recarga de Saldo',
          message: `¿Desea recargar al número ${_this7.miTelefono}?`,
          buttons: [{
            text: 'Cancelar',
            role: 'cancel'
          }, {
            text: 'Recargar',
            role: 'confirm',
            handler: function () {
              var _ref2 = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
                yield _this7.storage.set('idCarr', _this7.carrier);
                _this7.navCtrl.navigateForward('/datos', {
                  animated: true,
                  animationDirection: 'forward',
                  queryParams: {
                    referencia: _this7.miTelefono
                  }
                });
              });
              return function handler() {
                return _ref2.apply(this, arguments);
              };
            }()
          }]
        });
        yield alert.present();
      }
    })();
  }
  showNotification() {
    this.navCtrl.navigateRoot('/notification-list', {
      animated: true,
      animationDirection: 'forward'
    });
  }
  showMenu() {
    this.menuProvider.showMenu();
  }
  /** Un solo aviso de actualización a la vez, aunque el Inicio se vuelva a crear. */

  /**
   * true si la versión de la tienda (p. ej. "6.1.10") es MAYOR que la instalada ("6.1.9").
   * Antes se comparaba con !==: quien tenía una versión más nueva (pruebas internas)
   * también veía "Actualiza".
   */
  esVersionMasNueva(tienda, instalada) {
    const partes = v => String(v || '').split(/[^0-9]+/).filter(Boolean).map(Number);
    const a = partes(tienda),
      b = partes(instalada);
    for (let i = 0; i < Math.max(a.length, b.length); i++) {
      const x = a[i] || 0,
        y = b[i] || 0;
      if (x !== y) return x > y;
    }
    return false;
  }
  /**
   * Aviso de versión nueva en la tienda. "En otro momento" (o cerrarlo) lo pospone 24 h.
   * Antes, al volver al Inicio con el aviso pospuesto se borraba el plazo y el aviso
   * reaparecía en cada módulo.
   */
  avisarActualizacion(vTienda) {
    var _this8 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (InicioPage.avisoVersionAbierto) return;
      const pospuestoHasta = yield _this8.storage.get(src_app_services_utils_StorageKeys__WEBPACK_IMPORTED_MODULE_3__.storageKeys.UP_NOW);
      if (pospuestoHasta && pospuestoHasta > Date.now()) return;
      InicioPage.avisoVersionAbierto = true;
      try {
        yield _this8.storage.set(src_app_services_utils_StorageKeys__WEBPACK_IMPORTED_MODULE_3__.storageKeys.INFO_APP, false);
        const alert = yield _this8.alertCtrl.create({
          header: 'Versión ' + vTienda + ' ya disponible',
          message: '¡Ya está disponible una nueva versión! Actualiza la aplicación para tener las ultimas novedades.',
          buttons: [{
            text: 'En otro momento',
            role: 'cancel'
          }, {
            text: 'Actualizar',
            role: 'actualizar',
            handler: () => _this8.goToUpdate()
          }]
        });
        yield alert.present();
        const {
          role
        } = yield alert.onDidDismiss();
        if (role !== 'actualizar') {
          yield _this8.storage.set(src_app_services_utils_StorageKeys__WEBPACK_IMPORTED_MODULE_3__.storageKeys.UP_NOW, Date.now() + 1000 * 60 * 60 * 24);
        }
      } finally {
        InicioPage.avisoVersionAbierto = false;
      }
    })();
  }
  /** Toque en el logo: muestra la versión instalada (ya no toca el plazo del aviso). */
  mostrarVersion() {
    var _this9 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      yield _this9.storage.set(src_app_services_utils_StorageKeys__WEBPACK_IMPORTED_MODULE_3__.storageKeys.INFO_APP, false);
      const toast = yield _this9.toastCtrl.create({
        message: 'Versión actual: ' + _this9.application.toUpperCase() + ' v' + _this9.vApplication,
        position: 'top',
        duration: 10000,
        buttons: ['OK']
      });
      toast.present();
    })();
  }
  goToUpdate() {
    window.location.href = this.platform.is("ios") ? 'https://apps.apple.com/us/app/id' + src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLE_ID + '?action=update' : 'market://details?id=' + src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.ANDROID_ID;
  }
  reloadBalance() {
    var _this0 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this0.loadingCtrl.create({
        message: 'Cargando...',
        spinner: 'bubbles'
      });
      _this0.saldoRecarga = '......';
      _this0.saldoServicio = '......';
      loading.present();
      try {
        const result = yield _this0.authService.postData(`key=${_this0.key}&nip=${_this0.nip}`, 'getBalance');
        console.log('Saldos:', result);
        loading.dismiss();
        if (result.success) {
          const saldos = {
            tae: result.data.find(saldo => saldo.ID == 1),
            serv: result.data.find(saldo => saldo.ID == 2)
          };
          yield Promise.all([_this0.storage.set('saldos_storage', saldos)]);
          _this0.saldoRecarga = parseFloat(saldos.tae.Saldo.replace(/,/g, '')).toLocaleString(undefined, {
            minimumFractionDigits: 2,
            maximumFractionDigits: 2
          });
          if (_this0.application != "pagolatino") {
            _this0.saldoServicio = parseFloat(saldos.serv.Saldo.replace(/,/g, '')).toLocaleString(undefined, {
              minimumFractionDigits: 2,
              maximumFractionDigits: 2
            });
          }
        } else {
          _this0.saldoRecarga = '...';
          _this0.saldoServicio = '...';
        }
      } catch (error) {
        console.error("Error al cargar los saldos", error);
        loading.dismiss();
        _this0.saldoRecarga = '...';
        _this0.saldoServicio = '...';
      }
    })();
  }
  getSaldos() {
    var _this1 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log('2 Obteniendo saldos...');
      try {
        const time_init = Date.now();
        const [saldos, tiempoApp] = yield Promise.all([_this1.storage.get('saldos_storage'), _this1.storage.get('saldos_storage_time')]);
        const isExpired = !tiempoApp || tiempoApp < time_init;
        const currentSaldos = isExpired ? false : saldos;
        if (currentSaldos) {
          _this1.saldoRecarga = parseFloat(saldos.tae.Saldo.replace(/,/g, '')).toLocaleString(undefined, {
            minimumFractionDigits: 2
          });
          if (_this1.application !== "pagolatino") {
            _this1.saldoServicio = parseFloat(saldos.serv.Saldo.replace(/,/g, '')).toLocaleString(undefined, {
              minimumFractionDigits: 2
            });
          }
        } else _this1.reloadBalance();
      } catch (error) {
        console.error("Error al cargar los saldos", error);
        _this1.commonUtils.mensajeAlert('Error', 'Ocurrió un error al cargar saldos, por favor intente de nuevo');
      }
    })();
  }
  obtenerBanners() {
    var _this10 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log('4.2 Obteniendo banners...');
      _this10.banners = yield _this10.authService.getBanners('dash');
    })();
  }
  abrirLinkBanner(link) {
    this.enlaces.abrirBanner(link);
  }
  verSaldos() {
    this.saldosHidden = !this.saldosHidden;
    if (!this.saldosHidden) this.reloadBalance();
  }
  openLanguage(isOpen) {
    this.modalLanguage = isOpen;
  }
  changeLanguage(event) {
    var _this11 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this11.openLanguage(false);
      const language = event.target.value;
      console.log("Idioma seleccionado:", language);
      yield _this11.translate.use(language).toPromise();
      _this11.languagesService.notifyLanguageChange(language);
      yield _this11.getCurrentLanguage();
    })();
  }
  getCurrentLanguage() {
    var _this12 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this12.language = yield _this12.translate.get("LANGUAGE").toPromise();
      console.log("Idioma actual:", _this12.language);
    })();
  }
}
_InicioPage = InicioPage;
_InicioPage.avisoVersionAbierto = false;
_InicioPage.ɵfac = function InicioPage_Factory(t) {
  return new (t || _InicioPage)(_angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_services_auth_service_events_service__WEBPACK_IMPORTED_MODULE_6__.EventsService), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_20__.Platform), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_20__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_21__.MenuController), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_7__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_21__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_21__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_8__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](src_app_services_conversiones_conversiones_service__WEBPACK_IMPORTED_MODULE_9__.ConversionesService), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_21__.ToastController), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_10__.MenuProvider), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](src_app_services_ui_enlaces_service__WEBPACK_IMPORTED_MODULE_11__.EnlacesService), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_ngx_translate_core__WEBPACK_IMPORTED_MODULE_22__.TranslateService), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](src_app_services_languages_languages_service__WEBPACK_IMPORTED_MODULE_12__.LanguagesService), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_13__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](src_app_services_chatwoot_chatwoot_service__WEBPACK_IMPORTED_MODULE_14__.ChatwootService));
};
_InicioPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdefineComponent"]({
  type: _InicioPage,
  selectors: [["app-inicio"]],
  decls: 43,
  vars: 29,
  consts: [["swiper", ""], ["mode", "ios", 3, "translucent"], ["hideBackButton", "true", 1, "header", "position-fixed"], ["slot", "start"], ["auto-hide", "false", "color", "royal", 3, "click"], ["slot", "primary", "class", "me-2", 4, "ngIf"], ["slot", "primary", "class", "me-2", 3, "click", 4, "ngIf"], ["slot", "end", 4, "ngIf"], ["slot", "", "role", "button", "tabindex", "0", "aria-label", "Ver versi\u00F3n de la app", 1, "logo-small", "ion-text-center", "u-area-tactil", 3, "click"], [3, "src", "alt"], [3, "fullscreen"], [1, "margin-sm-2"], [1, "u-content-offset-top"], ["size", "4", "sizeMd", "5", 1, "ion-text-end", "my-sm-3", "ion-align-self-center"], ["role", "button", "tabindex", "0", "aria-label", "Mi perfil", 1, "avatar", "avatar-inicio", "shadow", "rounded-50", 3, "click"], ["alt", "Foto de perfil", 3, "src", "error", 4, "ngIf"], ["size", "8", "sizeMd", "7", 1, "ion-align-self-center", "ion-text-start"], [1, "text-color-theme", "h6"], [1, "fw-normal"], ["no-padding", "", 1, "ion-no-margin", "small", "pt-0"], ["fill", "outline", "color", "secondary", "size", "small", 3, "click", 4, "ngIf"], ["class", "ion-text-center margin-sm-2", 4, "ngIf"], ["cards", "", 1, "pt-0", "margin-sm-2", "margin-lg-menu"], [1, "u-w-full"], [4, "ngFor", "ngForOf"], [1, "ion-text-center", "margin-sm-2"], [1, "u-mb-2xl"], [1, "u-w-full-inset"], ["size", "12", "sizeMd", "12", 1, "card-style-img"], ["slides-per-view", "1", "space-between", "0", 3, "modules", "autoplay", "pagination", "breakpoints"], [3, "id", 4, "ngFor", "ngForOf"], [3, "willDismiss", "isOpen", "breakpoints", "initialBreakpoint"], ["slot", "primary", 1, "me-2"], ["aria-label", "Abrir el chat de soporte", 3, "click"], ["slot", "icon-only", "name", "chatbubbles-outline", 1, "pd6"], ["class", "contador-chat", "aria-label", "Mensajes de soporte sin leer", 4, "ngIf"], ["aria-label", "Mensajes de soporte sin leer", 1, "contador-chat"], ["slot", "primary", 1, "me-2", 3, "click"], ["size", "small", "aria-label", "Ver saldos"], ["slot", "icon-only", "src", "../../../assets/icon/saldos.svg", 1, "pd6"], ["slot", "end"], ["aria-label", "Ver notificaciones", 3, "click"], ["slot", "icon-only", "ios", "notifications-outline", "md", "notifications-outline", 1, "pd6"], [1, "badge"], ["alt", "Foto de perfil", 3, "error", "src"], ["fill", "outline", "color", "secondary", "size", "small", 3, "click"], ["size", "12"], [1, "nomp"], ["size", "6", 1, "ion-text-center", "nomp"], ["color", "primary"], ["name", "phone-portrait-outline", "color", "primary"], ["color", "secondary", 1, "pd-10", "fs-16"], ["size", "6", "class", "ion-text-center nomp", 4, "ngIf"], ["name", "receipt-outline", "color", "primary"], ["role", "button", "tabindex", "0", "size", "6", "sizeMd", "6", 3, "click"], [1, "card", "u-flex"], [1, "card-icon"], ["alt", "", 1, "logo-carrier", 3, "src"], [1, "card-title"], [1, "small", "ion-text-wrap"], [3, "id"], ["role", "button", "tabindex", "0", "alt", "Banner promocional", 3, "click", "src"], [1, "drawer-content", "dragstyles", "pt-2"], ["color", "light", "aria-label", "Cerrar", 1, "btn-dismiss", "float-right", 3, "click"], ["name", "close"], [1, "my-2", "u-text-base-dark"], [1, "preferencescls", "nobg"], ["interface", "popover", 1, "ion-text-center", "inputs", "expand-select", "u-align-center", 3, "ionChange", "value"], ["value", "en", "text-wrap", ""], ["value", "es", "text-wrap", ""]],
  template: function InicioPage_Template(rf, ctx) {
    if (rf & 1) {
      const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵgetCurrentView"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "ion-header", 1)(1, "ion-toolbar", 2)(2, "ion-buttons", 3)(3, "ion-menu-button", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function InicioPage_Template_ion_menu_button_click_3_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx.showMenu());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtemplate"](4, InicioPage_ion_buttons_4_Template, 4, 1, "ion-buttons", 5)(5, InicioPage_ion_buttons_5_Template, 3, 0, "ion-buttons", 6)(6, InicioPage_ion_buttons_6_Template, 3, 0, "ion-buttons", 7)(7, InicioPage_ion_buttons_7_Template, 5, 1, "ion-buttons", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](8, "div", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function InicioPage_Template_div_click_8_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx.mostrarVersion());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](9, "img", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](10, "ion-content", 10)(11, "ion-grid", 11)(12, "ion-row", 12)(13, "ion-col", 13)(14, "div", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function InicioPage_Template_div_click_14_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx.toprofile());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtemplate"](15, InicioPage_img_15_Template, 1, 1, "img", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](16, "ion-col", 16)(17, "div", 17)(18, "span");
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](19);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipe"](20, "translate");
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](21, ", ");
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](22, "span", 18);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](23);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](24, "p", 19);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](25);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipe"](26, "translate");
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtemplate"](27, InicioPage_ion_button_27_Template, 2, 0, "ion-button", 20);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtemplate"](28, InicioPage_ion_grid_28_Template, 11, 2, "ion-grid", 21);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](29, "div", 22)(30, "ion-grid")(31, "ion-row", 23);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtemplate"](32, InicioPage_ng_container_32_Template, 8, 2, "ng-container", 24);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](33, "div", 25)(34, "ion-grid", 26)(35, "ion-row", 27)(36, "ion-col", 28)(37, "swiper-container", 29, 0);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtemplate"](39, InicioPage_swiper_slide_39_Template, 2, 2, "swiper-slide", 30);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()()()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](40, "ion-modal", 31);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("willDismiss", function InicioPage_Template_ion_modal_willDismiss_40_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx.modalLanguage = false);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtemplate"](41, InicioPage_ng_template_41_Template, 17, 10, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](42, "app-tabs");
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("translucent", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngIf", ctx.chatwoot.disponible);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngIf", ctx.permisoSaldos);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngIf", ctx.numNotificacion === 0);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngIf", ctx.numNotificacion != 0);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("src", "assets/img/logo_" + ctx.application + ".svg", _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵsanitizeUrl"])("alt", "Logo " + ctx.application);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("fullscreen", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngIf", ctx.logo);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate"](_angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipeBind1"](20, 24, "VIEWS.HOME.GREETING"));
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate"](ctx.nombre);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate2"]("", _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipeBind1"](26, 26, "VIEWS.HOME.PHONE"), ": ", ctx.NoCuenta, "");
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngIf", ctx.application !== "pagolatino");
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngIf", !ctx.saldosHidden);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngForOf", ctx.listMenuHome);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("modules", ctx.config.modules)("autoplay", ctx.config.autoplay)("pagination", ctx.config.pagination)("breakpoints", ctx.config.breakpoints);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngForOf", ctx.banners);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("isOpen", ctx.modalLanguage)("breakpoints", _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpureFunction0"](28, _c0))("initialBreakpoint", 0.5);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_23__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_23__.NgIf, _ionic_angular__WEBPACK_IMPORTED_MODULE_21__.IonBadge, _ionic_angular__WEBPACK_IMPORTED_MODULE_21__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_21__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_21__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_21__.IonChip, _ionic_angular__WEBPACK_IMPORTED_MODULE_21__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_21__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_21__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_21__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_21__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_21__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_21__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_21__.IonMenuButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_21__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_21__.IonSelect, _ionic_angular__WEBPACK_IMPORTED_MODULE_21__.IonSelectOption, _ionic_angular__WEBPACK_IMPORTED_MODULE_21__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_21__.IonModal, _ionic_angular__WEBPACK_IMPORTED_MODULE_21__.SelectValueAccessor, _components_tabs_tabs_component__WEBPACK_IMPORTED_MODULE_15__.TabsComponent, _ngx_translate_core__WEBPACK_IMPORTED_MODULE_22__.TranslatePipe],
  styles: ["@charset \"UTF-8\";\n\n\n\n.contador-chat[_ngcontent-%COMP%] {\n  position: absolute;\n  top: 0;\n  right: 1px;\n  margin: 0;\n  padding: 3px;\n  min-width: 16px;\n  border-radius: 33%;\n  font-size: 0.6rem;\n}\n\n\n\n\n@media (max-width: 359px) {\n  .logo-small[_ngcontent-%COMP%]   img[_ngcontent-%COMP%] {\n    width: 72px;\n  }\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvcGFnZXMvaW5pY2lvL2luaWNpby5wYWdlLnNjc3MiXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IkFBQUEsZ0JBQWdCO0FBQWhCO3dHQUFBO0FBRUE7RUFDRSxrQkFBQTtFQUNBLE1BQUE7RUFDQSxVQUFBO0VBQ0EsU0FBQTtFQUNBLFlBQUE7RUFDQSxlQUFBO0VBQ0Esa0JBQUE7RUFDQSxpQkFBQTtBQUVGOztBQUNBO2dFQUFBO0FBRUE7RUFDRTtJQUNFLFdBQUE7RUFFRjtBQUNGIiwic291cmNlc0NvbnRlbnQiOlsiLyogQ29udGFkb3IgZGVsIMODwq1jb25vIGRlbCBjaGF0OiB2YSBlbiBsYSBlc3F1aW5hIGRlIFNVIGJvdMODwrNuLiBMYSBjbGFzZSBnbG9iYWwgLmJhZGdlIChsYSBkZSBsYVxuICAgY2FtcGFuYSkgdXNhIHBvc2l0aW9uOiBmaXhlZCB5IGNhZSBlbiBsYSBlc3F1aW5hIGRlIHRvZGEgbGEgYmFycmE6IHNvbG8gc2lydmUgcGFyYSBlbCDDg8K6bHRpbW8gYm90w4PCs24uICovXG4uY29udGFkb3ItY2hhdCB7XG4gIHBvc2l0aW9uOiBhYnNvbHV0ZTtcbiAgdG9wOiAwO1xuICByaWdodDogMXB4O1xuICBtYXJnaW46IDA7XG4gIHBhZGRpbmc6IDNweDtcbiAgbWluLXdpZHRoOiAxNnB4O1xuICBib3JkZXItcmFkaXVzOiAzMyU7XG4gIGZvbnQtc2l6ZTogMC42cmVtO1xufVxuXG4vKiBQYW50YWxsYXMgZGUgMzIwIGEgMzU5IHB4IGRlIGFuY2hvOiBjb24gZWwgYm90w4PCs24gZGVsIGNoYXQgeWEgc29uIGN1YXRybyBib3RvbmVzIHkgZWwgbG9nb1xuICAgZGUgOTAgcHggbm8gY2FiZSBlbnRyZSBlbCBtZW7Dg8K6IHkgZWxsb3MuIFNlIGFjaGljYSBzb2xvIGFow4PCrS4gKi9cbkBtZWRpYSAobWF4LXdpZHRoOiAzNTlweCkge1xuICAubG9nby1zbWFsbCBpbWcge1xuICAgIHdpZHRoOiA3MnB4O1xuICB9XG59XG4iXSwic291cmNlUm9vdCI6IiJ9 */"]
});

/***/ }),

/***/ 55905:
/*!*********************************************************!*\
  !*** ./src/app/services/languages/languages.service.ts ***!
  \*********************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   LanguagesService: () => (/* binding */ LanguagesService)
/* harmony export */ });
/* harmony import */ var rxjs__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! rxjs */ 10819);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _LanguagesService;


class LanguagesService {
  constructor() {
    this.languageSource = new rxjs__WEBPACK_IMPORTED_MODULE_0__.Subject();
    this.languageChange$ = this.languageSource.asObservable();
  }
  notifyLanguageChange(language) {
    this.languageSource.next(language);
  }
}
_LanguagesService = LanguagesService;
_LanguagesService.ɵfac = function LanguagesService_Factory(t) {
  return new (t || _LanguagesService)();
};
_LanguagesService.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjectable"]({
  token: _LanguagesService,
  factory: _LanguagesService.ɵfac,
  providedIn: 'root'
});

/***/ })

}]);
//# sourceMappingURL=src_app_pages_inicio_inicio_module_ts.js.map