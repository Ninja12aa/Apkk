"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_empresa-breadcrumb_datos-empresa_datos-empresa_module_ts"],{

/***/ 13619:
/*!****************************************************************************************!*\
  !*** ./src/app/pages/empresa-breadcrumb/datos-empresa/datos-empresa-routing.module.ts ***!
  \****************************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DatosEmpresaPageRoutingModule: () => (/* binding */ DatosEmpresaPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _datos_empresa_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./datos-empresa.page */ 61397);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _DatosEmpresaPageRoutingModule;




const routes = [{
  path: '',
  component: _datos_empresa_page__WEBPACK_IMPORTED_MODULE_0__.DatosEmpresaPage
}];
class DatosEmpresaPageRoutingModule {}
_DatosEmpresaPageRoutingModule = DatosEmpresaPageRoutingModule;
_DatosEmpresaPageRoutingModule.ɵfac = function DatosEmpresaPageRoutingModule_Factory(t) {
  return new (t || _DatosEmpresaPageRoutingModule)();
};
_DatosEmpresaPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _DatosEmpresaPageRoutingModule
});
_DatosEmpresaPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](DatosEmpresaPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 83890:
/*!********************************************************************************!*\
  !*** ./src/app/pages/empresa-breadcrumb/datos-empresa/datos-empresa.module.ts ***!
  \********************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DatosEmpresaPageModule: () => (/* binding */ DatosEmpresaPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _datos_empresa_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./datos-empresa-routing.module */ 13619);
/* harmony import */ var _datos_empresa_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./datos-empresa.page */ 61397);
/* harmony import */ var src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/services/utils/breadcrum-empresa */ 39110);
/* harmony import */ var _maskito_angular__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @maskito/angular */ 58041);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @angular/core */ 37580);
var _DatosEmpresaPageModule;






class DatosEmpresaPageModule {}
_DatosEmpresaPageModule = DatosEmpresaPageModule;
_DatosEmpresaPageModule.ɵfac = function DatosEmpresaPageModule_Factory(t) {
  return new (t || _DatosEmpresaPageModule)();
};
_DatosEmpresaPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineNgModule"]({
  type: _DatosEmpresaPageModule
});
_DatosEmpresaPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineInjector"]({
  providers: [src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__.breadcrumEmpresaProvider],
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _datos_empresa_routing_module__WEBPACK_IMPORTED_MODULE_1__.DatosEmpresaPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵsetNgModuleScope"](DatosEmpresaPageModule, {
    declarations: [_datos_empresa_page__WEBPACK_IMPORTED_MODULE_2__.DatosEmpresaPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _datos_empresa_routing_module__WEBPACK_IMPORTED_MODULE_1__.DatosEmpresaPageRoutingModule, _maskito_angular__WEBPACK_IMPORTED_MODULE_5__.MaskitoDirective]
  });
})();

/***/ }),

/***/ 61397:
/*!******************************************************************************!*\
  !*** ./src/app/pages/empresa-breadcrumb/datos-empresa/datos-empresa.page.ts ***!
  \******************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DatosEmpresaPage: () => (/* binding */ DatosEmpresaPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _capacitor_camera__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @capacitor/camera */ 54982);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! ../../../services/utils/breadcrum-empresa */ 39110);
/* harmony import */ var _services_utils_menu__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! ../../../services/utils/menu */ 13562);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! ../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var src_app_services_google_maps_google_maps_service__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! src/app/services/google-maps/google-maps.service */ 70221);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _maskito_angular__WEBPACK_IMPORTED_MODULE_14__ = __webpack_require__(/*! @maskito/angular */ 58041);

var _DatosEmpresaPage;














const _c0 = ["calleInput"];
const _c1 = a0 => ({
  "centro": a0
});
function DatosEmpresaPage_ng_container_10_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0, 12);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](1, "ion-card", 13)(2, "ion-card-content", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](3, "ion-spinner", 15);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngClass", _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵpureFunction1"](1, _c1, ctx_r1.cargando));
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_9_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("nombreComercial").res, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeHtml"]);
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_9_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosEmpresaPage_ng_template_11_ng_container_9_ng_container_1_Template, 2, 1, "ng-container", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("nombreComercial").valid);
  }
}
function DatosEmpresaPage_ng_template_11_ion_item_10_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-item", 19)(1, "ion-label", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](2, "ion-icon", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](3, " EIN ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](4, "ion-text", 40);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](5, "*");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](6, "ion-input", 41);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("maskito", ctx_r1.einMask)("maskitoElement", ctx_r1.predicateMask);
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_11_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("ein").res, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeHtml"]);
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_11_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosEmpresaPage_ng_template_11_ng_container_11_ng_container_1_Template, 2, 1, "ng-container", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("ein").valid);
  }
}
function DatosEmpresaPage_ng_template_11_ion_item_12_ion_select_option_5_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-select-option", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const comercioD_r4 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("value", comercioD_r4.status);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtextInterpolate1"](" ", comercioD_r4.descripcion, "");
  }
}
function DatosEmpresaPage_ng_template_11_ion_item_12_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-item", 19)(1, "ion-label", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](2, "ion-icon", 42);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](3, "Tipo de Comercio ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](4, "ion-select", 43);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](5, DatosEmpresaPage_ng_template_11_ion_item_12_ion_select_option_5_Template, 2, 2, "ion-select-option", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngForOf", ctx_r1.listaComercio);
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_13_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("tipoComercio").res, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeHtml"]);
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_13_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosEmpresaPage_ng_template_11_ng_container_13_ng_container_1_Template, 2, 1, "ng-container", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("tipoComercio").valid);
  }
}
function DatosEmpresaPage_ng_template_11_ion_item_14_ion_select_option_5_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-select-option", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const establecimientoD_r5 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("value", establecimientoD_r5.status);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtextInterpolate1"](" ", establecimientoD_r5.descripcion, "");
  }
}
function DatosEmpresaPage_ng_template_11_ion_item_14_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-item", 19)(1, "ion-label", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](2, "ion-icon", 45);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](3, "Cantidad de empleados ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](4, "ion-select", 46);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](5, DatosEmpresaPage_ng_template_11_ion_item_14_ion_select_option_5_Template, 2, 2, "ion-select-option", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngForOf", ctx_r1.listaEstablecimiento);
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_15_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("establecimiento").res, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeHtml"]);
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_15_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosEmpresaPage_ng_template_11_ng_container_15_ng_container_1_Template, 2, 1, "ng-container", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("establecimiento").valid);
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_22_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("calle").res, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeHtml"]);
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_22_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosEmpresaPage_ng_template_11_ng_container_22_ng_container_1_Template, 2, 1, "ng-container", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("calle").valid);
  }
}
function DatosEmpresaPage_ng_template_11_ion_item_23_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-item", 19)(1, "ion-label", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](2, "ion-icon", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](3, " Direccion 2 ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](4, "ion-input", 47);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_24_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("direccion").res, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeHtml"]);
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_24_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosEmpresaPage_ng_template_11_ng_container_24_ng_container_1_Template, 2, 1, "ng-container", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("direccion").valid);
  }
}
function DatosEmpresaPage_ng_template_11_ion_row_25_ng_container_7_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("numeroExterior").res, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeHtml"]);
  }
}
function DatosEmpresaPage_ng_template_11_ion_row_25_ng_container_7_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosEmpresaPage_ng_template_11_ion_row_25_ng_container_7_ng_container_1_Template, 2, 1, "ng-container", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("numeroExterior").valid);
  }
}
function DatosEmpresaPage_ng_template_11_ion_row_25_ng_container_14_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("numeroInterior").res, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeHtml"]);
  }
}
function DatosEmpresaPage_ng_template_11_ion_row_25_ng_container_14_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosEmpresaPage_ng_template_11_ion_row_25_ng_container_14_ng_container_1_Template, 2, 1, "ng-container", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("numeroInterior").valid);
  }
}
function DatosEmpresaPage_ng_template_11_ion_row_25_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-row")(1, "ion-col", 48)(2, "ion-item", 19)(3, "ion-label", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](4, "ion-icon", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](5, " No. Exterior ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](6, "ion-input", 49);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](7, DatosEmpresaPage_ng_template_11_ion_row_25_ng_container_7_Template, 2, 1, "ng-container", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](8, "ion-col", 48)(9, "ion-item", 19)(10, "ion-label", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](11, "ion-icon", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](12, "No. Interior ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](13, "ion-input", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](14, DatosEmpresaPage_ng_template_11_ion_row_25_ng_container_14_Template, 2, 1, "ng-container", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.formDatos && ctx_r1.formDatos.get("numeroExterior").errors && ctx_r1.formDatos.get("numeroExterior").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.formDatos && ctx_r1.formDatos.get("numeroInterior").errors && ctx_r1.formDatos.get("numeroInterior").touched);
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_31_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("cp").res, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeHtml"]);
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_31_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosEmpresaPage_ng_template_11_ng_container_31_ng_container_1_Template, 2, 1, "ng-container", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("cp").valid);
  }
}
function DatosEmpresaPage_ng_template_11_ion_select_option_37_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-select-option", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const estadoD_r6 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("value", estadoD_r6.codigo);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtextInterpolate1"](" ", estadoD_r6.nombre, " ");
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_38_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("estado").res, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeHtml"]);
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_38_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosEmpresaPage_ng_template_11_ng_container_38_ng_container_1_Template, 2, 1, "ng-container", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("estado").valid);
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_43_ion_select_option_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-select-option", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const municipioD_r7 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("value", municipioD_r7.codigo);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtextInterpolate1"](" ", municipioD_r7.nombre, " ");
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_43_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](1, "ion-select", 51);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](2, DatosEmpresaPage_ng_template_11_ng_container_43_ion_select_option_2_Template, 2, 2, "ion-select-option", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngForOf", ctx_r1.listaMunicipio);
  }
}
function DatosEmpresaPage_ng_template_11_ng_template_44_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](0, "ion-input", 52);
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵattribute"]("aria-label", ctx_r1.labelCiudad);
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_46_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("municipio").res, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeHtml"]);
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_46_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosEmpresaPage_ng_template_11_ng_container_46_ng_container_1_Template, 2, 1, "ng-container", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("municipio").valid);
  }
}
function DatosEmpresaPage_ng_template_11_ion_item_47_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-item", 19)(1, "ion-label", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](2, "ion-icon", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](3, " Colonia ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](4, "ion-input", 53);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_48_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("nombreColonia").res, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeHtml"]);
  }
}
function DatosEmpresaPage_ng_template_11_ng_container_48_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosEmpresaPage_ng_template_11_ng_container_48_ng_container_1_Template, 2, 1, "ng-container", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("nombreColonia").valid);
  }
}
function DatosEmpresaPage_ng_template_11_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-grid", 16)(1, "ion-row")(2, "ion-col", 17)(3, "form", 18)(4, "ion-item", 19)(5, "ion-label", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](6, "ion-icon", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](7, " Nombre comercial ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](8, "ion-input", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](9, DatosEmpresaPage_ng_template_11_ng_container_9_Template, 2, 1, "ng-container", 23)(10, DatosEmpresaPage_ng_template_11_ion_item_10_Template, 7, 2, "ion-item", 24)(11, DatosEmpresaPage_ng_template_11_ng_container_11_Template, 2, 1, "ng-container", 23)(12, DatosEmpresaPage_ng_template_11_ion_item_12_Template, 6, 1, "ion-item", 24)(13, DatosEmpresaPage_ng_template_11_ng_container_13_Template, 2, 1, "ng-container", 23)(14, DatosEmpresaPage_ng_template_11_ion_item_14_Template, 6, 1, "ion-item", 24)(15, DatosEmpresaPage_ng_template_11_ng_container_15_Template, 2, 1, "ng-container", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](16, "ion-item", 19)(17, "ion-label", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](18, "ion-icon", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](19);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](20, "ion-input", 26, 1);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](22, DatosEmpresaPage_ng_template_11_ng_container_22_Template, 2, 1, "ng-container", 23)(23, DatosEmpresaPage_ng_template_11_ion_item_23_Template, 5, 0, "ion-item", 24)(24, DatosEmpresaPage_ng_template_11_ng_container_24_Template, 2, 1, "ng-container", 23)(25, DatosEmpresaPage_ng_template_11_ion_row_25_Template, 15, 2, "ion-row", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](26, "ion-item", 19)(27, "ion-label", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](28, "ion-icon", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](29, " C\u00F3digo Postal ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](30, "ion-input", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](31, DatosEmpresaPage_ng_template_11_ng_container_31_Template, 2, 1, "ng-container", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](32, "ion-item", 19)(33, "ion-label", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](34, "ion-icon", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](35, " Estado ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](36, "ion-select", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("ionChange", function DatosEmpresaPage_ng_template_11_Template_ion_select_ionChange_36_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx_r1.cambioEstado());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](37, DatosEmpresaPage_ng_template_11_ion_select_option_37_Template, 2, 2, "ion-select-option", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](38, DatosEmpresaPage_ng_template_11_ng_container_38_Template, 2, 1, "ng-container", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](39, "ion-item", 19)(40, "ion-label", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](41, "ion-icon", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](42);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](43, DatosEmpresaPage_ng_template_11_ng_container_43_Template, 3, 1, "ng-container", 32)(44, DatosEmpresaPage_ng_template_11_ng_template_44_Template, 1, 1, "ng-template", null, 2, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplateRefExtractor"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](46, DatosEmpresaPage_ng_template_11_ng_container_46_Template, 2, 1, "ng-container", 23)(47, DatosEmpresaPage_ng_template_11_ion_item_47_Template, 5, 0, "ion-item", 24)(48, DatosEmpresaPage_ng_template_11_ng_container_48_Template, 2, 1, "ng-container", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](49, "ion-grid", 33)(50, "ion-row", 34)(51, "ion-col", 35)(52, "ion-button", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function DatosEmpresaPage_ng_template_11_Template_ion_button_click_52_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx_r1.guardarForm());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](53, " Continuar ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](54, "ion-icon", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](55, "ion-button", 38);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function DatosEmpresaPage_ng_template_11_Template_ion_button_click_55_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx_r1.omitirPaso());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](56, "Omitir paso");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](57, "br")(58, "br")(59, "br");
  }
  if (rf & 2) {
    const pagolatinoInput_r8 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵreference"](45);
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("formGroup", ctx_r1.formDatos);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.formDatos && ctx_r1.formDatos.get("nombreComercial").errors && ctx_r1.formDatos.get("nombreComercial").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.application == "pagolatino");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.application == "pagolatino" && ctx_r1.formDatos && ctx_r1.formDatos.get("ein").errors && ctx_r1.formDatos.get("ein").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.application != "pagolatino");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.application != "pagolatino" && ctx_r1.formDatos && ctx_r1.formDatos.get("tipoComercio").errors && ctx_r1.formDatos.get("tipoComercio").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.application != "pagolatino");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.application != "pagolatino" && ctx_r1.formDatos && ctx_r1.formDatos.get("establecimiento").errors && ctx_r1.formDatos.get("establecimiento").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtextInterpolate1"](" ", ctx_r1.labelCalle, " ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵattribute"]("aria-label", ctx_r1.labelCalle);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.formDatos && ctx_r1.formDatos.get("calle").errors && ctx_r1.formDatos.get("calle").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.application == "pagolatino");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.application == "pagolatino" && ctx_r1.formDatos && ctx_r1.formDatos.get("direccion").errors && ctx_r1.formDatos.get("direccion").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.application != "pagolatino");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.formDatos && ctx_r1.formDatos.get("cp").errors && ctx_r1.formDatos.get("cp").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngForOf", ctx_r1.listaEstado);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.formDatos && ctx_r1.formDatos.get("estado").errors && ctx_r1.formDatos.get("estado").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtextInterpolate1"](" ", ctx_r1.labelCiudad, " ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.application !== "pagolatino")("ngIfElse", pagolatinoInput_r8);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.formDatos && ctx_r1.formDatos.get("municipio").errors && ctx_r1.formDatos.get("municipio").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.application != "pagolatino");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.application != "pagolatino" && ctx_r1.formDatos && ctx_r1.formDatos.get("nombreColonia").errors && ctx_r1.formDatos.get("nombreColonia").touched);
  }
}
class DatosEmpresaPage {
  constructor(breadcrumEmpresa, menuProvider, authService, navCtrl, storage, commonUtils, googleMaps) {
    this.breadcrumEmpresa = breadcrumEmpresa;
    this.menuProvider = menuProvider;
    this.authService = authService;
    this.navCtrl = navCtrl;
    this.storage = storage;
    this.commonUtils = commonUtils;
    this.googleMaps = googleMaps;
    this.einMask = {
      mask: [/\d/, /\d/, '-', /\d/, /\d/, /\d/, /\d/, /\d/, /\d/, /\d/]
    };
    this.predicateMask = element => element.getInputElement();
    this.cargando = false;
    this.listaEstablecimiento = [];
    this.listaComercio = [];
    this.listaPais = [];
    this.listaEstado = [];
    this.listaMunicipio = [];
    this.image = null;
    this.existImg = false;
    this.abreviaturas = {
      AGS: "AGU",
      QRO: "QUE",
      BC: 'BCN',
      CAM: 'CAMP',
      CHIH: 'CHH',
      CHIS: 'CHP',
      COAH: 'COA',
      CDMX: 'DIF',
      DGO: 'DUR',
      GTO: 'GUA',
      HGO: 'HID',
      NL: 'NLE',
      QR: 'ROO',
      TAMPS: 'TAM'
    };
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_2__.environment.APPLICATION;
      _this.cargando = true;
      _this.labelCiudad = _this.application === 'pagolatino' ? 'Ciudad' : 'Municipio';
      _this.labelCalle = _this.application === 'pagolatino' ? 'Dirección' : 'Calle';
      _this.loadForm();
      _this.cargando = false;
      yield _this.obtenerInfo();
    })();
  }
  ngAfterViewInit() {
    setTimeout(/*#__PURE__*/(0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      // pendiente permisos localhost a key de google
      // await this.initAutocomplete();
    }), 0);
  }
  loadForm() {
    const commonFields = {
      'nombreComercial': new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.minLength(4), _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.maxLength(50), _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required]),
      'calle': new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.minLength(3), _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.maxLength(50), _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required]),
      'estado': new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required]),
      'municipio': new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required])
    };
    let especificFields = {};
    if (this.application === 'pagolatino') {
      const regexEIN = /^[0-9]{2}-[0-9]{7}$/;
      const regexZipCode = /^\d{5}(?:[-\s]\d{4})?$/;
      especificFields = {
        'ein': new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.pattern(regexEIN)]),
        'direccion': new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.minLength(3), _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.maxLength(50)]),
        'cp': new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.pattern(regexZipCode), _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required])
      };
    } else {
      especificFields = {
        'tipoComercio': new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl(''),
        'establecimiento': new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl(''),
        'cp': new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.minLength(5), _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.maxLength(5), _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required]),
        'numeroExterior': new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.minLength(1), _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.maxLength(15), _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required]),
        'numeroInterior': new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.minLength(1), _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.maxLength(15)]),
        'nombreColonia': new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.minLength(3), _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.maxLength(150), _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required])
      };
    }
    this.formDatos = new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormGroup({
      ...commonFields,
      ...especificFields
    });
  }
  initAutocomplete() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      // Google Maps se descarga hasta aquí; sin él (p. ej. sin red) el campo de calle
      // sigue funcionando, solo sin sugerencias.
      try {
        yield _this2.googleMaps.cargar();
      } catch (error) {
        console.warn('Autocompletado de dirección no disponible', error);
        return;
      }
      const country = _this2.application === 'pagolatino' ? 'us' : 'mx';
      const calleField = yield _this2.calleInput.getInputElement();
      _this2.autocomplete = new google.maps.places.Autocomplete(calleField, {
        componentRestrictions: {
          country
        },
        fields: ['address_components', 'geometry'],
        types: ['address']
      });
      _this2.autocomplete.addListener('place_changed', () => _this2.fillInAddress());
    })();
  }
  fillInAddress() {
    const place = this.autocomplete.getPlace();
    const addressComponents = this.extractAddressComponents(place.address_components);
    if (this.application === 'pagolatino') {
      this.formDatos.patchValue({
        'calle': addressComponents.calle,
        'estado': addressComponents.estado,
        'municipio': addressComponents.municipio,
        'cp': addressComponents.cp
      });
    } else {
      const abreviatura = this.abreviaturas[addressComponents.estado.toUpperCase()] || addressComponents.estado;
      this.formDatos.patchValue({
        'calle': addressComponents.calle,
        'numeroExterior': addressComponents.numeroExterior,
        'nombreColonia': addressComponents.colonia,
        'estado': abreviatura,
        'cp': addressComponents.cp
      });
      this.cambioEstado();
    }
  }
  extractAddressComponents(components) {
    let addressData = {
      calle: '',
      numeroExterior: '',
      cp: '',
      municipio: '',
      estado: '',
      pais: '',
      colonia: ''
    };
    for (const component of components) {
      const componentType = component.types[0];
      switch (componentType) {
        case 'street_number':
          addressData.numeroExterior = component.long_name;
          addressData.calle = `${component.long_name} ${addressData.calle}`;
          break;
        case 'route':
          addressData.calle += component.long_name;
          break;
        case 'locality':
        case 'sublocality_level_1':
          // Usado para México como colonia
          addressData.municipio = component.long_name;
          if (componentType === 'sublocality_level_1') {
            addressData.colonia = component.long_name;
          }
          break;
        case 'administrative_area_level_1':
          addressData.estado = component.short_name.replace(/\./g, '');
          break;
        case 'postal_code':
          addressData.cp = component.long_name;
          break;
        case 'postal_code_suffix':
          // Usado para USA
          addressData.cp = `${addressData.cp}-${component.long_name}`;
          break;
        case 'country':
          addressData.pais = component.short_name;
          break;
      }
    }
    return addressData;
  }
  siguiente() {
    this.navCtrl.navigateRoot('/ticket-empresa');
  }
  omitirPaso() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (yield _this3.breadcrumEmpresa.confirmarOmitir(_this3.formDatos.dirty)) _this3.siguiente();
    })();
  }
  showMenu() {
    this.menuProvider.showMenu();
  }
  validarCamposHtml(campo) {
    if (this.formDatos.get(campo).errors) return this.breadcrumEmpresa.validarCampos(this.formDatos.get(campo).errors);else return {
      valid: "",
      res: true
    };
  }
  //obtiene municipios del estado seleccionado
  cambioEstado() {
    if (this.formDatos.get('estado').value != "") {
      console.log("Estado:", this.formDatos.get('estado').value);
      this.listaMunicipio = [];
      this.formDatos.get('municipio').setValue('');
      if (this.application !== 'pagolatino') this.obtenerCatalogo(2, this.formDatos.get('estado').value);
    }
  }
  //obtiene estados del pais seleccionado
  cambioPais() {
    if (this.formDatos.get('pais').value != "") {
      //         console.log("Pais:",this.formDatos.get('pais').value);
      //         this.listaEstado = [];
      //         this.formDatos.get('estado').setValue('');
      //         this.obtenerCatalogo(1, this.formDatos.get('pais').value, "0");
    }
  }
  //envia informacion del formulario a API si es valida la informacion
  guardarForm() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const form = _this4.formDatos.value;
      /* const resImg = this.image && !this.existImg ?
        await this.commonUtils.uploadFile(this.image, this.extension, 'logo', 'logo')
        : this.image; */
      const formDataBase = {
        nomComercial: form.nombreComercial,
        calle: form.calle,
        codigo_postal: form.cp,
        estado: form.estado,
        municipio: form.municipio,
        pais: _this4.application === 'pagolatino' ? 'USA' : 'MEX',
        colonia: _this4.application === 'pagolatino' ? form.direccion : form.nombreColonia
      };
      const formData = {
        ...formDataBase,
        ...(_this4.application === 'pagolatino' ? {
          ein: form.ein
        } : {
          tipoComercio: form.tipoComercio,
          tamEmpresa: form.establecimiento,
          noExterior: form.numeroExterior,
          noInterior: form.numeroInterior
        })
      };
      const extraData = {
        medioRef: yield _this4.storage.get('medio_form')
        // logotipo: resImg
      };
      const res = yield _this4.breadcrumEmpresa.guardarForm(_this4.formDatos, _this4.key, _this4.nip, formData, 'registroNegocio', extraData);
      if (res) _this4.siguiente();
    })();
  }
  /**
   * Obtiene archivo para CIF
   * @param type Tipo de archivo a seleccionar
   */
  getFile(type) {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        const permisos = yield _this5.checkPermissions(type);
        if (!permisos) {
          _this5.breadcrumEmpresa.mostrarMensajeAlert('Permisos', 'Es necesario aceptar los permisos para poder acceder.');
          return;
        }
        const options = {
          quality: 90,
          resultType: _capacitor_camera__WEBPACK_IMPORTED_MODULE_1__.CameraResultType.DataUrl,
          source: type === 'camera' ? _capacitor_camera__WEBPACK_IMPORTED_MODULE_1__.CameraSource.Camera : _capacitor_camera__WEBPACK_IMPORTED_MODULE_1__.CameraSource.Photos,
          ...(type === 'camera' && {
            allowEditing: false
          })
        };
        const image = yield _capacitor_camera__WEBPACK_IMPORTED_MODULE_1__.Camera.getPhoto(options);
        if (!image) {
          _this5.breadcrumEmpresa.mostrarMensajeAlert('Error', 'No se obtuvo imagen');
          return;
        }
        _this5.extension = image.format;
        _this5.image = image.dataUrl;
      } catch (error) {
        console.error("Error getFile", error);
        _this5.breadcrumEmpresa.mostrarMensajeAlert('Error', 'No se obtuvo imagen ');
      }
    })();
  }
  //revisa permisos camara/galeria
  checkPermissions(type) {
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log("checkPermissions: ", type);
      try {
        const {
          camera,
          photos
        } = yield _capacitor_camera__WEBPACK_IMPORTED_MODULE_1__.Camera.checkPermissions();
        const permission = type === 'camera' ? camera : photos;
        if (permission != 'granted') {
          const {
            camera: cameraPermission,
            photos: photosPermission
          } = yield _capacitor_camera__WEBPACK_IMPORTED_MODULE_1__.Camera.requestPermissions();
          const newPermission = type === 'camera' ? cameraPermission : photosPermission;
          if (newPermission != 'granted') return false;
        }
        return type;
      } catch (error) {
        console.error("Error checking or requesting permissions:", error);
        return false;
      }
    })();
  }
  //Limpiar variables al cambiar fotos
  cambiarFoto() {
    this.image = null;
    this.extension = null;
    this.existImg = false;
  }
  // obtiene informacion previamente almecenada
  obtenerInfo() {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        [_this6.key, _this6.nip] = yield Promise.all([_this6.storage.get('key'), _this6.storage.get('nipc')]);
        // const res:any = await this.authService.postData(`key=${this.key}&nip=${this.nip}`, 'getPaises');
        // if (res.success == false) {
        //   this.breadcrumEmpresa.mostrarMensajeAlert("Aviso", `Error ${res.error}: ${res.message}`)
        //   this.navCtrl.navigateRoot('/inicio', { animated: true, animationDirection: 'forward' });
        //   return;
        // }
        // this.listaPais = res.data.paises;
        yield _this6.obtenerCatalogo(4, "1");
        const getWizard = yield _this6.authService.postData(`key=${_this6.key}&nip=${_this6.nip}`, 'obtenerDatosWizard');
        if (getWizard.validate == false || getWizard.success == false) {
          _this6.breadcrumEmpresa.mostrarMensajeAlert("Error", getWizard.error + ':' + getWizard.message);
        } else {
          if (getWizard.GetDatosNegocio) {
            console.log("getWizard:", getWizard.GetDatosNegocio);
            _this6.image = getWizard.GetDatosNegocio.logotipo;
            _this6.existImg = _this6.image ? true : false;
            _this6.formDatos.get('nombreComercial').setValue(getWizard.GetDatosNegocio.nomComercial);
            _this6.formDatos.get('calle').setValue(getWizard.GetDatosNegocio.calle);
            _this6.formDatos.get('cp').setValue(getWizard.GetDatosNegocio.codigo_postal);
            if (_this6.application === 'pagolatino') {
              _this6.formDatos.get('ein').setValue(getWizard.GetDatosNegocio.rfc);
            } else {
              _this6.formDatos.get('numeroExterior').setValue(getWizard.GetDatosNegocio.noExterior);
              _this6.formDatos.get('numeroInterior').setValue(getWizard.GetDatosNegocio.noInterior);
              _this6.formDatos.get('nombreColonia').setValue(getWizard.GetDatosNegocio.colonia);
            }
            // this.formDatos.get('pais').setValue(getWizard.GetDatosNegocio.pais);
            // if (this.formDatos.get('pais').value != "") {
            //     this.obtenerCatalogo(1, this.formDatos.get('pais').value, "0");
            // }
            //cargamos por default el pais correspondiente por app
            const codigo = _this6.application != 'pagolatino' ? 'MEX' : 'USA';
            _this6.obtenerCatalogo(1, codigo, "0");
            _this6.formDatos.get('estado').setValue(getWizard.GetDatosNegocio.estado);
            if (_this6.formDatos.get('estado').value != "" && _this6.application !== 'pagolatino') {
              _this6.obtenerCatalogo(2, _this6.formDatos.get('estado').value);
            }
            _this6.formDatos.get('municipio').setValue(getWizard.GetDatosNegocio.municipio);
          }
          if (getWizard.GetDatosOtros && _this6.application !== 'pagolatino') {
            _this6.formDatos.get('tipoComercio').setValue(getWizard.GetDatosOtros.tipoComercio);
            _this6.formDatos.get('establecimiento').setValue(getWizard.GetDatosOtros.tamEmpresa);
          }
        }
      } catch (error) {
        console.error("Error:", error);
      }
    })();
  }
  //obtiene lista de tipo de comercio
  obtenerCatalogo(_x) {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (numeroCatalogo, valor = "", valorPais = "") {
      try {
        const params = {
          key: _this7.key,
          nip: _this7.nip,
          numeroCatalogo,
          valor,
          ...(valorPais && {
            valorPais: valorPais
          })
        };
        const uri = _this7.commonUtils.buildQueryParams(params);
        const res = yield _this7.breadcrumEmpresa.obtenerCatalogo(uri, 'obtenerCatalogo');
        console.log("tipo:", numeroCatalogo + ' ' + valor + ' ' + ' ' + valorPais);
        console.log("res obtener catalogo:", res);
        if (res.error == 1) {
          _this7.breadcrumEmpresa.mostrarMensajeAlert("Error", res.mensaje);
          return;
        }
        if (res.mensaje) {
          if (res.mensaje.est) {
            _this7.listaEstablecimiento = res.mensaje.est;
            _this7.listaComercio = res.mensaje.comercios;
          }
          if (res.mensaje.data) {
            if (numeroCatalogo == 1) _this7.listaEstado = res.mensaje.data;else if (numeroCatalogo == 2) _this7.listaMunicipio = res.mensaje.data;
          }
        } else {
          _this7.breadcrumEmpresa.mostrarMensajeAlert("Error", "Ocurrio un error al obtener la información");
        }
      } catch (error) {
        console.error("Error obtenerCatalogo", error);
        _this7.breadcrumEmpresa.mostrarMensajeAlert("Error", "Error inesperado, intenten más tarde.");
      }
    }).apply(this, arguments);
  }
}
_DatosEmpresaPage = DatosEmpresaPage;
_DatosEmpresaPage.ɵfac = function DatosEmpresaPage_Factory(t) {
  return new (t || _DatosEmpresaPage)(_angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__.breadcrumEmpresaProvider), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_services_utils_menu__WEBPACK_IMPORTED_MODULE_4__.MenuProvider), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_5__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_6__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_7__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](src_app_services_google_maps_google_maps_service__WEBPACK_IMPORTED_MODULE_8__.GoogleMapsService));
};
_DatosEmpresaPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdefineComponent"]({
  type: _DatosEmpresaPage,
  selectors: [["app-datos-empresa"]],
  viewQuery: function DatosEmpresaPage_Query(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵviewQuery"](_c0, 5);
    }
    if (rf & 2) {
      let _t;
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵloadQuery"]()) && (ctx.calleInput = _t.first);
    }
  },
  decls: 13,
  vars: 2,
  consts: [["noLoad", ""], ["calleInput", ""], ["pagolatinoInput", ""], ["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "", "text", "", 3, "click"], [1, "ion-text-md-center"], ["slot", "end", 1, "notification"], ["icon-only", "", "aria-label", "Men\u00FA", 3, "click"], ["name", "menu"], [1, "pt-home"], ["class", "ion-text-center margin-sm", 4, "ngIf", "ngIfElse"], [1, "ion-text-center", "margin-sm"], [1, "ion-text-center"], [1, "u-h-auto", 3, "ngClass"], ["name", "bubbles"], [1, "margin-sm"], ["size", "12"], [3, "formGroup"], [1, "input"], ["position", "floating", 1, "position-label-inside"], ["name", "business-outline", 1, "me-2"], ["aria-label", "Nombre comercial", "type", "text", "formControlName", "nombreComercial", "minlength", "3", "maxlength", "50"], [4, "ngIf"], ["class", "input", 4, "ngIf"], ["name", "locate", 1, "me-2"], ["type", "text", "formControlName", "calle", "minlength", "3", "maxlength", "50", "placeholder", "Ingresa una ubicaci\u00F3n", "autocomplete", "off"], ["name", "pin", 1, "me-2"], ["aria-label", "C\u00F3digo Postal", "type", "text", "formControlName", "cp", "maxlength", "5"], ["name", "map", 1, "me-2"], ["text-center", "", "formControlName", "estado", 1, "w100", 3, "ionChange"], [3, "value", 4, "ngFor", "ngForOf"], [4, "ngIf", "ngIfElse"], [1, "margin-sm", "ion-text-center"], [1, "pt-2"], ["size", "12", 1, "u-p-0"], ["expand", "block", 3, "click"], ["slot", "end", "name", "chevron-forward-outline"], ["expand", "block", "fill", "clear", 3, "click"], [1, "nobg", "nomp", 3, "innerHTML"], ["color", "danger"], ["aria-label", "EIN", "type", "text", "formControlName", "ein", "placeholder", "12-1234567", "minlength", "10", "maxlength", "10", 3, "maskito", "maskitoElement"], ["name", "storefront-outline", 1, "me-2"], ["formControlName", "tipoComercio", 1, "w100"], [3, "value"], ["name", "man-outline", 1, "me-2"], ["formControlName", "establecimiento", 1, "w100"], ["aria-label", "Direccion 2", "type", "text", "formControlName", "direccion", "minlength", "3", "maxlength", "50"], ["size", "6"], ["aria-label", "No. Exterior", "type", "text", "formControlName", "numeroExterior", "maxlength", "15"], ["aria-label", "No. Interior", "type", "text", "formControlName", "numeroInterior", "maxlength", "15"], ["text-center", "", "formControlName", "municipio", 1, "w100"], ["type", "text", "formControlName", "municipio", "minlength", "3", "maxlength", "50"], ["aria-label", "Colonia", "text-center", "", "type", "text", "formControlName", "nombreColonia", "minlength", "3", "maxlength", "150"]],
  template: function DatosEmpresaPage_Template(rf, ctx) {
    if (rf & 1) {
      const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵgetCurrentView"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 3)(2, "ion-buttons", 4)(3, "ion-back-button", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function DatosEmpresaPage_Template_ion_back_button_click_3_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx.navCtrl.back());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](4, "ion-title", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](5, "Datos de negocio");
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](6, "ion-buttons", 7)(7, "ion-button", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function DatosEmpresaPage_Template_ion_button_click_7_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx.showMenu());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](8, "ion-icon", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](9, "ion-content", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](10, DatosEmpresaPage_ng_container_10_Template, 4, 3, "ng-container", 11)(11, DatosEmpresaPage_ng_template_11_Template, 60, 23, "ng-template", null, 0, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplateRefExtractor"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    }
    if (rf & 2) {
      const noLoad_r9 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵreference"](12);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](10);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx.cargando)("ngIfElse", noLoad_r9);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_12__.NgClass, _angular_common__WEBPACK_IMPORTED_MODULE_12__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_12__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_10__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_10__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.MinLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.MaxLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonCardContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonSelect, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonSelectOption, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonSpinner, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonText, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.SelectValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonBackButton, _maskito_angular__WEBPACK_IMPORTED_MODULE_14__.MaskitoDirective],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ })

}]);
//# sourceMappingURL=src_app_pages_empresa-breadcrumb_datos-empresa_datos-empresa_module_ts.js.map