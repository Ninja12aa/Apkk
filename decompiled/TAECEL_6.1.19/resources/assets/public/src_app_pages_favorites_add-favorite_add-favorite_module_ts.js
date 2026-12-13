"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_favorites_add-favorite_add-favorite_module_ts"],{

/***/ 8759:
/*!*****************************************************************************!*\
  !*** ./src/app/pages/favorites/add-favorite/add-favorite-routing.module.ts ***!
  \*****************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   AddFavoritePageRoutingModule: () => (/* binding */ AddFavoritePageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _add_favorite_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./add-favorite.page */ 18745);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _AddFavoritePageRoutingModule;




const routes = [{
  path: '',
  component: _add_favorite_page__WEBPACK_IMPORTED_MODULE_0__.AddFavoritePage
}];
class AddFavoritePageRoutingModule {}
_AddFavoritePageRoutingModule = AddFavoritePageRoutingModule;
_AddFavoritePageRoutingModule.ɵfac = function AddFavoritePageRoutingModule_Factory(t) {
  return new (t || _AddFavoritePageRoutingModule)();
};
_AddFavoritePageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _AddFavoritePageRoutingModule
});
_AddFavoritePageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](AddFavoritePageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 95302:
/*!*********************************************************************!*\
  !*** ./src/app/pages/favorites/add-favorite/add-favorite.module.ts ***!
  \*********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   AddFavoritePageModule: () => (/* binding */ AddFavoritePageModule),
/* harmony export */   createTranslateLoader: () => (/* binding */ createTranslateLoader)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _add_favorite_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./add-favorite-routing.module */ 8759);
/* harmony import */ var _angular_common_http__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @angular/common/http */ 46443);
/* harmony import */ var _ngx_translate_core__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @ngx-translate/core */ 90852);
/* harmony import */ var _ngx_translate_http_loader__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ngx-translate/http-loader */ 18952);
/* harmony import */ var _add_favorite_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./add-favorite.page */ 18745);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @angular/core */ 37580);
var _AddFavoritePageModule;








function createTranslateLoader(http) {
  return new _ngx_translate_http_loader__WEBPACK_IMPORTED_MODULE_3__.TranslateHttpLoader(http, "./assets/i18n/", ".json");
}
class AddFavoritePageModule {}
_AddFavoritePageModule = AddFavoritePageModule;
_AddFavoritePageModule.ɵfac = function AddFavoritePageModule_Factory(t) {
  return new (t || _AddFavoritePageModule)();
};
_AddFavoritePageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineNgModule"]({
  type: _AddFavoritePageModule
});
_AddFavoritePageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _add_favorite_routing_module__WEBPACK_IMPORTED_MODULE_1__.AddFavoritePageRoutingModule, _ngx_translate_core__WEBPACK_IMPORTED_MODULE_5__.TranslateModule.forChild({
    loader: {
      provide: _ngx_translate_core__WEBPACK_IMPORTED_MODULE_5__.TranslateLoader,
      useFactory: createTranslateLoader,
      deps: [_angular_common_http__WEBPACK_IMPORTED_MODULE_6__.HttpClient]
    }
  })]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵsetNgModuleScope"](AddFavoritePageModule, {
    declarations: [_add_favorite_page__WEBPACK_IMPORTED_MODULE_2__.AddFavoritePage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _add_favorite_routing_module__WEBPACK_IMPORTED_MODULE_1__.AddFavoritePageRoutingModule, _ngx_translate_core__WEBPACK_IMPORTED_MODULE_5__.TranslateModule]
  });
})();

/***/ }),

/***/ 18745:
/*!*******************************************************************!*\
  !*** ./src/app/pages/favorites/add-favorite/add-favorite.page.ts ***!
  \*******************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   AddFavoritePage: () => (/* binding */ AddFavoritePage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/utils/menu */ 13562);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var src_app_services_api_api_service__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! src/app/services/api/api.service */ 46929);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _shared_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! ../../../shared/solo-numeros.directive */ 52548);
/* harmony import */ var _ngx_translate_core__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! @ngx-translate/core */ 90852);

var _AddFavoritePage;













function AddFavoritePage_ion_select_option_16_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-select-option", 12);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const item_r1 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵpropertyInterpolate"]("value", item_r1.ID);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](item_r1.Nombre);
  }
}
function AddFavoritePage_ion_item_17_ion_select_option_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-select-option", 12);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const item_r4 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵpropertyInterpolate"]("value", item_r4.ID);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](item_r4.Nombre);
  }
}
function AddFavoritePage_ion_item_17_ion_note_5_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-note", 15);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Selecciona una compa\u00F1\u00EDa ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function AddFavoritePage_ion_item_17_Template(rf, ctx) {
  if (rf & 1) {
    const _r2 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-item", 5)(1, "ion-label", 6);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](2, "Selecciona una compa\u00F1\u00EDa");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](3, "ion-select", 13);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("ionChange", function AddFavoritePage_ion_item_17_Template_ion_select_ionChange_3_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵrestoreView"](_r2);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵresetView"](ctx_r2.getCodes($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](4, AddFavoritePage_ion_item_17_ion_select_option_4_Template, 2, 2, "ion-select-option", 8);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](5, AddFavoritePage_ion_item_17_ion_note_5_Template, 2, 0, "ion-note", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngForOf", ctx_r2.carriersByCat);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r2.addFavoriteForm.controls["carrier"].touched);
  }
}
function AddFavoritePage_div_18_div_1_ion_item_1_ion_select_option_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-select-option", 12);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const item_r5 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵpropertyInterpolate2"]("value", "", item_r5.Codigo, "|", item_r5.Monto, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate1"]("$", item_r5.Monto, "");
  }
}
function AddFavoritePage_div_18_div_1_ion_item_1_ion_note_5_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-note", 15);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Selecciona un monto ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function AddFavoritePage_div_18_div_1_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-item", 5)(1, "ion-label", 6);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](2, "Seleccione un monto");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](3, "ion-select", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](4, AddFavoritePage_div_18_div_1_ion_item_1_ion_select_option_4_Template, 2, 4, "ion-select-option", 8);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](5, AddFavoritePage_div_18_div_1_ion_item_1_ion_note_5_Template, 2, 0, "ion-note", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngForOf", ctx_r2.codigosByCarrier);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r2.addFavoriteForm.controls["producto"].touched);
  }
}
function AddFavoritePage_div_18_div_1_ion_item_2_ion_note_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-note", 15);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate1"](" ", ctx_r2.validarCamposHtml("monto").message, " ");
  }
}
function AddFavoritePage_div_18_div_1_ion_item_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-item", 5)(1, "ion-label", 6);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](2, "Ingresa un monto");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](3, "ion-input", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](4, AddFavoritePage_div_18_div_1_ion_item_2_ion_note_4_Template, 2, 1, "ion-note", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r2.addFavoriteForm.controls["monto"].errors && ctx_r2.addFavoriteForm.controls["monto"].touched);
  }
}
function AddFavoritePage_div_18_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, AddFavoritePage_div_18_div_1_ion_item_1_Template, 6, 2, "ion-item", 9)(2, AddFavoritePage_div_18_div_1_ion_item_2_Template, 5, 1, "ion-item", 9);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r2.codigosByCarrier[0].Monto != "0.00");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r2.codigosByCarrier[0].Monto == "0.00");
  }
}
function AddFavoritePage_div_18_ion_button_6_Template(rf, ctx) {
  if (rf & 1) {
    const _r6 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-button", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function AddFavoritePage_div_18_ion_button_6_Template_ion_button_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵrestoreView"](_r6);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵresetView"](ctx_r2.getContacts());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](1, "ion-icon", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function AddFavoritePage_div_18_ion_note_7_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-note", 15);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate1"](" ", ctx_r2.validarCamposHtml("referencia").message, " ");
  }
}
function AddFavoritePage_div_18_ion_note_12_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-note", 15);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate1"](" ", ctx_r2.validarCamposHtml("confirmRef").message, " ");
  }
}
function AddFavoritePage_div_18_ion_note_13_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-note", 15);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Las referencias no coinciden ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function AddFavoritePage_div_18_ion_note_18_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-note", 15);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate1"](" ", ctx_r2.validarCamposHtml("nombre").message, " ");
  }
}
function AddFavoritePage_div_18_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, AddFavoritePage_div_18_div_1_Template, 3, 2, "div", 10);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](2, "ion-item", 5)(3, "ion-label", 6);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](5, "ion-input", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](6, AddFavoritePage_div_18_ion_button_6_Template, 2, 0, "ion-button", 17)(7, AddFavoritePage_div_18_ion_note_7_Template, 2, 1, "ion-note", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](8, "ion-item", 5)(9, "ion-label", 6);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](10);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](11, "ion-input", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](12, AddFavoritePage_div_18_ion_note_12_Template, 2, 1, "ion-note", 14)(13, AddFavoritePage_div_18_ion_note_13_Template, 2, 0, "ion-note", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](14, "ion-item", 5)(15, "ion-label", 6);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](16, "Nombre favorito");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](17, "ion-input", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](18, AddFavoritePage_div_18_ion_note_18_Template, 2, 1, "ion-note", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](19, "div", 20)(20, "ion-button", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](21);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵpipe"](22, "translate");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r2.codigosByCarrier[0]);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate1"]("Ingresa ", ctx_r2.nombreRef, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵpropertyInterpolate"]("placeholder", ctx_r2.nombreRef);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵpropertyInterpolate"]("minlength", ctx_r2.campos[0].Min);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵpropertyInterpolate"]("maxlength", ctx_r2.campos[0].Max);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("type", (ctx_r2.campos[0] == null ? null : ctx_r2.campos[0].Formato) == 1 ? "tel" : "text")("appSoloNumeros", (ctx_r2.campos[0] == null ? null : ctx_r2.campos[0].Formato) == 1);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵattribute"]("aria-label", ctx_r2.nombreRef);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r2.categoriaSelect == 1 || ctx_r2.categoriaSelect == 2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r2.addFavoriteForm.controls["referencia"].errors && ctx_r2.addFavoriteForm.controls["referencia"].touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate1"](" Confirma ", ctx_r2.nombreRef, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵpropertyInterpolate1"]("placeholder", "Confirma ", ctx_r2.nombreRef, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵpropertyInterpolate"]("minlength", ctx_r2.campos[0].Min);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵpropertyInterpolate"]("maxlength", ctx_r2.campos[0].Max);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵattribute"]("aria-label", "Confirma " + ctx_r2.nombreRef);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", !ctx_r2.addFavoriteForm.hasError("notSame") && ctx_r2.addFavoriteForm.controls["confirmRef"].errors && ctx_r2.addFavoriteForm.controls["confirmRef"].touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r2.addFavoriteForm.hasError("notSame") && ctx_r2.addFavoriteForm.controls["confirmRef"].touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r2.addFavoriteForm.controls["nombre"].errors && ctx_r2.addFavoriteForm.controls["nombre"].touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r2.addFavoriteForm.invalid || ctx_r2.guardando);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](_angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵpipeBind1"](22, 21, "BUTTONS.SAVE"));
  }
}
function AddFavoritePage_ng_template_20_ion_list_9_ion_item_1_ion_avatar_1_ion_img_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](0, "ion-img", 33);
  }
  if (rf & 2) {
    const myContact_r9 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2).$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵpropertyInterpolate"]("src", myContact_r9.image);
  }
}
function AddFavoritePage_ng_template_20_ion_list_9_ion_item_1_ion_avatar_1_ion_img_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](0, "ion-img", 34);
  }
}
function AddFavoritePage_ng_template_20_ion_list_9_ion_item_1_ion_avatar_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-avatar", 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, AddFavoritePage_ng_template_20_ion_list_9_ion_item_1_ion_avatar_1_ion_img_1_Template, 1, 1, "ion-img", 31)(2, AddFavoritePage_ng_template_20_ion_list_9_ion_item_1_ion_avatar_1_ion_img_2_Template, 1, 0, "ion-img", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const myContact_r9 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]().$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", myContact_r9.image);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", !myContact_r9.image);
  }
}
function AddFavoritePage_ng_template_20_ion_list_9_ion_item_1_ion_label_2_h2_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "h2");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const myContact_r9 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2).$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](myContact_r9.name);
  }
}
function AddFavoritePage_ng_template_20_ion_list_9_ion_item_1_ion_label_2_h2_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "h2");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, "Sin nombre");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function AddFavoritePage_ng_template_20_ion_list_9_ion_item_1_ion_label_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-label");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, AddFavoritePage_ng_template_20_ion_list_9_ion_item_1_ion_label_2_h2_1_Template, 2, 1, "h2", 10)(2, AddFavoritePage_ng_template_20_ion_list_9_ion_item_1_ion_label_2_h2_2_Template, 2, 0, "h2", 10);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](3, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const myContact_r9 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]().$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", myContact_r9.name);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", !myContact_r9.name);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](myContact_r9.phone);
  }
}
function AddFavoritePage_ng_template_20_ion_list_9_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    const _r8 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-item", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function AddFavoritePage_ng_template_20_ion_list_9_ion_item_1_Template_ion_item_click_0_listener() {
      const myContact_r9 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵrestoreView"](_r8).$implicit;
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](3);
      return _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵresetView"](ctx_r2.selectContact(myContact_r9.phone));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, AddFavoritePage_ng_template_20_ion_list_9_ion_item_1_ion_avatar_1_Template, 3, 2, "ion-avatar", 30)(2, AddFavoritePage_ng_template_20_ion_list_9_ion_item_1_ion_label_2_Template, 5, 3, "ion-label", 10);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const myContact_r9 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", myContact_r9.phone);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", myContact_r9.phone);
  }
}
function AddFavoritePage_ng_template_20_ion_list_9_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-list");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, AddFavoritePage_ng_template_20_ion_list_9_ion_item_1_Template, 3, 2, "ion-item", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngForOf", ctx_r2.filteredContacts);
  }
}
function AddFavoritePage_ng_template_20_ion_list_10_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-list")(1, "ion-item", 35)(2, "ion-label")(3, "h2");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](4, "No hay contactos");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()()();
  }
}
function AddFavoritePage_ng_template_20_Template(rf, ctx) {
  if (rf & 1) {
    const _r7 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar")(2, "ion-title");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](3, "Mis Contactos:");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](4, "ion-buttons", 0)(5, "ion-button", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function AddFavoritePage_ng_template_20_Template_ion_button_click_5_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵrestoreView"](_r7);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵresetView"](ctx_r2.setModal(false));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](6, "Cerrar");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](7, "ion-content")(8, "ion-searchbar", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("ionInput", function AddFavoritePage_ng_template_20_Template_ion_searchbar_ionInput_8_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵrestoreView"](_r7);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵresetView"](ctx_r2.searchContact($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](9, AddFavoritePage_ng_template_20_ion_list_9_Template, 2, 1, "ion-list", 10)(10, AddFavoritePage_ng_template_20_ion_list_10_Template, 5, 0, "ion-list", 10);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](9);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r2.filteredContacts.length > 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r2.filteredContacts.length == 0);
  }
}
class AddFavoritePage {
  constructor(loadingCtrl, authService, storage, menuProvider, commonUtils, formBuilder, navCtrl, api) {
    this.loadingCtrl = loadingCtrl;
    this.authService = authService;
    this.storage = storage;
    this.menuProvider = menuProvider;
    this.commonUtils = commonUtils;
    this.formBuilder = formBuilder;
    this.navCtrl = navCtrl;
    this.api = api;
    this.addFavoriteForm = new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormGroup({});
    this.categorias = [];
    this.carriers = [];
    this.carriersByCat = [];
    this.codigos = [];
    this.codigosByCarrier = [];
    this.enableRef = false;
    this.myContacts = [];
    this.filteredContacts = this.myContacts;
    this.isModalOpen = false;
    this.isFirstExecution = true;
    this.guardando = false;
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      yield _this.presentLoading();
      _this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
      _this.addFavoriteForm = _this.formBuilder.group({
        nombre: ['', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.pattern(/^[a-zA-Z0-9\u00f1\u00d1\s]*$/i)]],
        carrier: ['', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]]
      });
      yield _this.getDataProd();
      yield _this.loading.dismiss();
    })();
  }
  showMenu() {
    this.menuProvider.showMenu();
  }
  presentLoading() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this2.loading = yield _this2.loadingCtrl.create({
        message: 'Cargando...',
        spinner: 'bubbles'
      });
      yield _this2.loading.present();
    })();
  }
  getDataProd() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const productos = yield _this3.authService.getProductosCarriers();
      if (productos) {
        yield _this3.storage.set('ProductosTAE', productos);
        _this3.categorias = productos.categorias;
        _this3.carriers = productos.carriers;
        _this3.codigos = productos.productos ? productos.productos : [];
      }
    })();
  }
  getCarriers($event) {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      yield _this4.presentLoading();
      _this4.categoriaSelect = $event.target.value;
      yield _this4.resetForm(false); // borramos contenido de campos posteriores
      // filtramos los carriers por categoria y ordenamos por nombre
      _this4.carriersByCat = _this4.carriers.filter(carrier => carrier.CategoriaID === _this4.categoriaSelect).sort((a, b) => a.Nombre.localeCompare(b.Nombre));
      _this4.loading.dismiss();
    })();
  }
  getCodes($event) {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      yield _this5.presentLoading();
      try {
        const carrierSelect = $event.target.value;
        yield _this5.resetForm(true); // reiniciamos el formulario
        _this5.codigosByCarrier = [];
        _this5.codigosByCarrier = _this5.codigos.filter(codigo => codigo.CarrierID === carrierSelect);
        if (_this5.codigosByCarrier.length == 0) {
          _this5.codigosByCarrier = yield _this5.authService.getProductos(carrierSelect);
        }
        yield _this5.addMontosForm(carrierSelect);
        yield _this5.addValidations();
        _this5.loading.dismiss();
      } catch (error) {
        console.error('Error en getCodes', error);
        _this5.loading.dismiss();
      }
    })();
  }
  addMontosForm(carrierSelect) {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      var _this6$codigosByCarri;
      if (!carrierSelect) return;
      const hasMonto = ((_this6$codigosByCarri = _this6.codigosByCarrier[0]) === null || _this6$codigosByCarri === void 0 ? void 0 : _this6$codigosByCarri.Monto) === '0.00';
      const controlName = hasMonto ? 'monto' : 'producto';
      const otherName = hasMonto ? 'producto' : 'monto';
      _this6.addFavoriteForm.removeControl(otherName);
      _this6.addFavoriteForm.addControl(controlName, _this6.formBuilder.control('', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]));
      const dataCarrier = _this6.carriersByCat.filter(carrier => carrier.ID === carrierSelect);
      _this6.campos = dataCarrier[0].Campos;
    })();
  }
  addValidations() {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const validations = [];
      if (_this7.campos[0].Obligatorio == 1) validations.push(_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required);
      if (_this7.campos[0].Max > 0) validations.push(_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.maxLength(parseInt(_this7.campos[0].Max)));
      if (_this7.campos[0].Min > 0) validations.push(_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.minLength(parseInt(_this7.campos[0].Min)));
      if (_this7.campos[0].Formato == 1) {
        validations.push(_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.pattern(_this7.commonUtils.patternPhone));
      } else if (_this7.campos[0].Formato == 3) {
        validations.push(_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.pattern(_this7.commonUtils.EMAILPATTERN));
      }
      _this7.nombreRef = _this7.campos[0].Nombre === 'NÃºmero Celular' ? 'Número Celular' : _this7.campos[0].Nombre;
      _this7.enableRef = true;
      //validaciones "referencia"
      if (_this7.isFirstExecution) {
        _this7.addFavoriteForm.addControl('referencia', _this7.formBuilder.control('', validations));
        _this7.addFavoriteForm.addControl('confirmRef', _this7.formBuilder.control('', validations));
        _this7.addFavoriteForm.addValidators(() => _this7.compareRefs(_this7.addFavoriteForm));
        _this7.isFirstExecution = false;
      } else {
        // Reinicia las validaciones en cada llamada
        _this7.addFavoriteForm.get('referencia').setValidators(validations);
        _this7.addFavoriteForm.get('confirmRef').setValidators(validations);
        _this7.addFavoriteForm.updateValueAndValidity();
      }
    })();
  }
  compareRefs(group) {
    const referencia = group.controls.referencia.value;
    const confirmRef = group.controls.confirmRef.value;
    return referencia === confirmRef ? null : {
      notSame: true
    };
  }
  resetForm(resetCat) {
    var _this8 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (resetCat) {
        Object.keys(_this8.addFavoriteForm.controls).forEach(key => {
          if (key !== 'carrier') _this8.addFavoriteForm.controls[key].setValue(null);
        });
      } else _this8.addFavoriteForm.reset();
    })();
  }
  validarCamposHtml(campo) {
    if (this.addFavoriteForm.controls[campo].invalid) {
      var _this$addFavoriteForm;
      return this.commonUtils.validarCampos((_this$addFavoriteForm = this.addFavoriteForm.controls[campo]) === null || _this$addFavoriteForm === void 0 ? void 0 : _this$addFavoriteForm.errors, campo);
    }
    return {
      valid: true,
      message: null
    };
  }
  saveFavorite() {
    var _this9 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this9.guardando) return;
      _this9.guardando = true;
      try {
        const dataForm = _this9.addFavoriteForm.value;
        const {
          carrier,
          referencia,
          nombre
        } = dataForm;
        let codigo, monto;
        if (_this9.codigosByCarrier[0] && _this9.codigosByCarrier[0].Monto == '0.00') {
          codigo = _this9.codigosByCarrier[0].Codigo;
          monto = dataForm.monto;
        } else {
          const product = dataForm.producto.split('|');
          codigo = product[0];
          monto = product[1];
        }
        const res = yield _this9.api.call('saveFavorite', {
          carrier,
          nombre,
          codProducto: codigo,
          monto,
          referencia
        }, {
          loadingText: 'Cargando...'
        });
        if (!res) return; // error ya alertado
        _this9.commonUtils.mensajeAlert(res.message, 'Se ha guardado favorito', '/favorites');
      } finally {
        _this9.guardando = false;
      }
    })();
  }
  getContacts() {
    var _this0 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      yield _this0.presentLoading();
      try {
        const res = yield _this0.commonUtils.getContacts();
        if (res) {
          _this0.myContacts = [];
          res.contacts.forEach(contact => {
            var _contact$name, _contact$phones, _contact$image;
            _this0.myContacts.push({
              'name': (_contact$name = contact.name) === null || _contact$name === void 0 ? void 0 : _contact$name.display,
              'phone': (_contact$phones = contact.phones) === null || _contact$phones === void 0 || (_contact$phones = _contact$phones[0]) === null || _contact$phones === void 0 ? void 0 : _contact$phones.number,
              'image': (_contact$image = contact.image) === null || _contact$image === void 0 ? void 0 : _contact$image.base64String
            });
          });
          _this0.filteredContacts = _this0.myContacts;
        }
        _this0.loadingCtrl.dismiss();
        if (res) _this0.setModal(true);
      } catch (error) {
        _this0.loadingCtrl.dismiss();
        _this0.setModal(false);
        console.error('Error en getContacts', error);
        const message = error.message || 'No se pueden mostrar contactos';
        _this0.commonUtils.mensajeAlert('Error', message);
      }
    })();
  }
  searchContact($event) {
    this.filteredContacts = this.commonUtils.searchContact($event, this.myContacts);
  }
  selectContact(contact) {
    const onlyNumbers = contact.replace(/\D/g, '').slice(-10);
    this.addFavoriteForm.controls.referencia.setValue(onlyNumbers);
    this.addFavoriteForm.controls.confirmRef.setValue(onlyNumbers);
    this.setModal(false);
  }
  setModal(isOpen) {
    this.isModalOpen = isOpen;
  }
}
_AddFavoritePage = AddFavoritePage;
_AddFavoritePage.ɵfac = function AddFavoritePage_Factory(t) {
  return new (t || _AddFavoritePage)(_angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_10__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_4__.MenuProvider), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormBuilder), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](src_app_services_api_api_service__WEBPACK_IMPORTED_MODULE_6__.ApiService));
};
_AddFavoritePage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdefineComponent"]({
  type: _AddFavoritePage,
  selectors: [["app-add-favorite"]],
  decls: 21,
  vars: 8,
  consts: [["slot", "start"], ["defaultHref", "", "text", "", 3, "click"], ["slot", "end"], ["auto-hide", "false", "color", "royal", 3, "click"], [3, "ngSubmit", "formGroup"], [1, "input"], ["position", "stacked"], ["interface", "popover", "placeholder", "-- Categoria --", 3, "ionChange"], [3, "value", 4, "ngFor", "ngForOf"], ["class", "input", 4, "ngIf"], [4, "ngIf"], [3, "didDismiss", "isOpen"], [3, "value"], ["interface", "popover", "placeholder", "Compa\u00F1\u00EDa", "formControlName", "carrier", 3, "ionChange"], ["slot", "error", 4, "ngIf"], ["slot", "error"], ["formControlName", "referencia", "required", "", 3, "type", "appSoloNumeros", "placeholder", "minlength", "maxlength"], ["slot", "end", "fill", "clear", "aria-label", "Contactos", 3, "click", 4, "ngIf"], ["type", "text", "formControlName", "confirmRef", "required", "", 3, "placeholder", "minlength", "maxlength"], ["type", "text", "aria-label", "Ingresa un nombre", "formControlName", "nombre", "placeholder", "Ingresa un nombre", "maxlength", "20", "required", ""], [1, "py-3"], ["type", "submit", "color", "primary", "expand", "block", 3, "disabled"], ["interface", "popover", "placeholder", "Monto", "formControlName", "producto"], ["type", "number", "aria-label", "Ingresa un monto", "placeholder", "Ingresa un monto", "formControlName", "monto", "maxLength", "10", "required", ""], ["slot", "end", "fill", "clear", "aria-label", "Contactos", 3, "click"], ["slot", "icon-only", "name", "list-outline"], [3, "click"], ["type", "text", "placeholder", "Buscar contacto...", "value", "", 3, "ionInput"], ["button", "true", "detail", "false", "class", "border-0", 3, "click", 4, "ngFor", "ngForOf"], ["button", "true", "detail", "false", 1, "border-0", 3, "click"], ["slot", "start", 4, "ngIf"], [3, "src", 4, "ngIf"], ["src", "assets/icon/user.png", 4, "ngIf"], [3, "src"], ["src", "assets/icon/user.png"], [1, "border-0"]],
  template: function AddFavoritePage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar")(2, "ion-buttons", 0)(3, "ion-back-button", 1);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function AddFavoritePage_Template_ion_back_button_click_3_listener() {
        return ctx.navCtrl.back();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](4, "ion-title");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵpipe"](6, "translate");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](7, "ion-buttons", 2)(8, "ion-menu-button", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function AddFavoritePage_Template_ion_menu_button_click_8_listener() {
        return ctx.showMenu();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](9, "ion-content")(10, "ion-grid")(11, "form", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("ngSubmit", function AddFavoritePage_Template_form_ngSubmit_11_listener() {
        return ctx.saveFavorite();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](12, "ion-item", 5)(13, "ion-label", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](14, "Selecciona categoria");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](15, "ion-select", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("ionChange", function AddFavoritePage_Template_ion_select_ionChange_15_listener($event) {
        return ctx.getCarriers($event);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](16, AddFavoritePage_ion_select_option_16_Template, 2, 2, "ion-select-option", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](17, AddFavoritePage_ion_item_17_Template, 6, 2, "ion-item", 9)(18, AddFavoritePage_div_18_Template, 23, 23, "div", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](19, "ion-modal", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("didDismiss", function AddFavoritePage_Template_ion_modal_didDismiss_19_listener() {
        return ctx.isModalOpen = false;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](20, AddFavoritePage_ng_template_20_Template, 11, 2, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](_angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵpipeBind1"](6, 6, "VIEWS.FAVORITES.ADD"));
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("formGroup", ctx.addFavoriteForm);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngForOf", ctx.categorias);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx.carriersByCat.length > 0);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx.enableRef && ctx.codigosByCarrier.length > 0);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("isOpen", ctx.isModalOpen);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_12__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_12__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_9__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_9__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.RequiredValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.MinLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.MaxLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonAvatar, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonImg, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonList, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonMenuButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonNote, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonSearchbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonSelect, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonSelectOption, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonModal, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.NumericValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.SelectValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonBackButton, _shared_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_7__.SoloNumerosDirective, _ngx_translate_core__WEBPACK_IMPORTED_MODULE_13__.TranslatePipe],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ })

}]);
//# sourceMappingURL=src_app_pages_favorites_add-favorite_add-favorite_module_ts.js.map