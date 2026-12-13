"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_empresa-breadcrumb_facturacion-empresa_facturacion-empresa_module_ts"],{

/***/ 87971:
/*!****************************************************************************************************!*\
  !*** ./src/app/pages/empresa-breadcrumb/facturacion-empresa/facturacion-empresa-routing.module.ts ***!
  \****************************************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   FacturacionEmpresaPageRoutingModule: () => (/* binding */ FacturacionEmpresaPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _facturacion_empresa_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./facturacion-empresa.page */ 837);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _FacturacionEmpresaPageRoutingModule;




const routes = [{
  path: '',
  component: _facturacion_empresa_page__WEBPACK_IMPORTED_MODULE_0__.FacturacionEmpresaPage
}];
class FacturacionEmpresaPageRoutingModule {}
_FacturacionEmpresaPageRoutingModule = FacturacionEmpresaPageRoutingModule;
_FacturacionEmpresaPageRoutingModule.ɵfac = function FacturacionEmpresaPageRoutingModule_Factory(t) {
  return new (t || _FacturacionEmpresaPageRoutingModule)();
};
_FacturacionEmpresaPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _FacturacionEmpresaPageRoutingModule
});
_FacturacionEmpresaPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](FacturacionEmpresaPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 2082:
/*!********************************************************************************************!*\
  !*** ./src/app/pages/empresa-breadcrumb/facturacion-empresa/facturacion-empresa.module.ts ***!
  \********************************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   FacturacionEmpresaPageModule: () => (/* binding */ FacturacionEmpresaPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _facturacion_empresa_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./facturacion-empresa-routing.module */ 87971);
/* harmony import */ var _facturacion_empresa_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./facturacion-empresa.page */ 837);
/* harmony import */ var _services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! ../../../services/utils/breadcrum-empresa */ 39110);
/* harmony import */ var _awesome_cordova_plugins_chooser_ngx__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @awesome-cordova-plugins/chooser/ngx */ 32950);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @angular/core */ 37580);
var _FacturacionEmpresaPageModule;






class FacturacionEmpresaPageModule {}
_FacturacionEmpresaPageModule = FacturacionEmpresaPageModule;
_FacturacionEmpresaPageModule.ɵfac = function FacturacionEmpresaPageModule_Factory(t) {
  return new (t || _FacturacionEmpresaPageModule)();
};
_FacturacionEmpresaPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineNgModule"]({
  type: _FacturacionEmpresaPageModule
});
_FacturacionEmpresaPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineInjector"]({
  providers: [_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__.breadcrumEmpresaProvider, _awesome_cordova_plugins_chooser_ngx__WEBPACK_IMPORTED_MODULE_4__.Chooser],
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _facturacion_empresa_routing_module__WEBPACK_IMPORTED_MODULE_1__.FacturacionEmpresaPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵsetNgModuleScope"](FacturacionEmpresaPageModule, {
    declarations: [_facturacion_empresa_page__WEBPACK_IMPORTED_MODULE_2__.FacturacionEmpresaPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _facturacion_empresa_routing_module__WEBPACK_IMPORTED_MODULE_1__.FacturacionEmpresaPageRoutingModule]
  });
})();

/***/ }),

/***/ 837:
/*!******************************************************************************************!*\
  !*** ./src/app/pages/empresa-breadcrumb/facturacion-empresa/facturacion-empresa.page.ts ***!
  \******************************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   FacturacionEmpresaPage: () => (/* binding */ FacturacionEmpresaPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var pdf_qr__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! pdf-qr */ 4609);
/* harmony import */ var pdf_qr__WEBPACK_IMPORTED_MODULE_1___default = /*#__PURE__*/__webpack_require__.n(pdf_qr__WEBPACK_IMPORTED_MODULE_1__);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ../../../services/utils/breadcrum-empresa */ 39110);
/* harmony import */ var _services_utils_menu__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! ../../../services/utils/menu */ 13562);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! ../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _awesome_cordova_plugins_chooser_ngx__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @awesome-cordova-plugins/chooser/ngx */ 32950);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @angular/common */ 60316);

var _FacturacionEmpresaPage;












const _c0 = a0 => ({
  "centro": a0
});
function FacturacionEmpresaPage_ng_container_10_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0, 10);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](1, "ion-card")(2, "ion-card-content", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](3, "ion-spinner", 12);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngClass", _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵpureFunction1"](1, _c0, ctx_r1.cargando));
  }
}
function FacturacionEmpresaPage_ng_template_11_span_14_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Subir CIF");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function FacturacionEmpresaPage_ng_template_11_span_15_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate1"](" ", ctx_r1.name, "");
  }
}
function FacturacionEmpresaPage_ng_template_11_ng_container_21_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](1, "ion-item", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("rfc").res, _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵsanitizeHtml"]);
  }
}
function FacturacionEmpresaPage_ng_template_11_ng_container_21_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, FacturacionEmpresaPage_ng_template_11_ng_container_21_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("rfc").valid);
  }
}
function FacturacionEmpresaPage_ng_template_11_ng_container_27_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](1, "ion-item", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("razonSocial").res, _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵsanitizeHtml"]);
  }
}
function FacturacionEmpresaPage_ng_template_11_ng_container_27_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, FacturacionEmpresaPage_ng_template_11_ng_container_27_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("razonSocial").valid);
  }
}
function FacturacionEmpresaPage_ng_template_11_ion_select_option_33_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-select-option", 51);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const regimenD_r4 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("value", regimenD_r4.id_regimen);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate1"](" ", regimenD_r4.nombre, "");
  }
}
function FacturacionEmpresaPage_ng_template_11_ng_container_34_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](1, "ion-item", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("regimen").res, _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵsanitizeHtml"]);
  }
}
function FacturacionEmpresaPage_ng_template_11_ng_container_34_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, FacturacionEmpresaPage_ng_template_11_ng_container_34_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("regimen").valid);
  }
}
function FacturacionEmpresaPage_ng_template_11_ng_container_40_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](1, "ion-item", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("calle").res, _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵsanitizeHtml"]);
  }
}
function FacturacionEmpresaPage_ng_template_11_ng_container_40_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, FacturacionEmpresaPage_ng_template_11_ng_container_40_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("calle").valid);
  }
}
function FacturacionEmpresaPage_ng_template_11_ng_container_48_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](1, "ion-item", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("numeroExterior").res, _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵsanitizeHtml"]);
  }
}
function FacturacionEmpresaPage_ng_template_11_ng_container_48_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, FacturacionEmpresaPage_ng_template_11_ng_container_48_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("numeroExterior").valid);
  }
}
function FacturacionEmpresaPage_ng_template_11_ng_container_55_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](1, "ion-item", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("numeroInterior").res, _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵsanitizeHtml"]);
  }
}
function FacturacionEmpresaPage_ng_template_11_ng_container_55_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, FacturacionEmpresaPage_ng_template_11_ng_container_55_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("numeroInterior").valid);
  }
}
function FacturacionEmpresaPage_ng_template_11_ng_container_61_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](1, "ion-item", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("cp").res, _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵsanitizeHtml"]);
  }
}
function FacturacionEmpresaPage_ng_template_11_ng_container_61_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, FacturacionEmpresaPage_ng_template_11_ng_container_61_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("cp").valid);
  }
}
function FacturacionEmpresaPage_ng_template_11_ion_select_option_67_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-select-option", 52);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const estadoD_r5 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("value", estadoD_r5.codigo);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate1"](" ", estadoD_r5.nombre, " ");
  }
}
function FacturacionEmpresaPage_ng_template_11_ng_container_68_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](1, "ion-item", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("estado").res, _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵsanitizeHtml"]);
  }
}
function FacturacionEmpresaPage_ng_template_11_ng_container_68_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, FacturacionEmpresaPage_ng_template_11_ng_container_68_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("estado").valid);
  }
}
function FacturacionEmpresaPage_ng_template_11_ion_select_option_74_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-select-option", 52);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const municipioD_r6 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("value", municipioD_r6.codigo);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](municipioD_r6.nombre);
  }
}
function FacturacionEmpresaPage_ng_template_11_ng_container_75_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](1, "ion-item", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("municipio").res, _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵsanitizeHtml"]);
  }
}
function FacturacionEmpresaPage_ng_template_11_ng_container_75_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, FacturacionEmpresaPage_ng_template_11_ng_container_75_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("municipio").valid);
  }
}
function FacturacionEmpresaPage_ng_template_11_ng_container_81_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](1, "ion-item", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("nombreColonia").res, _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵsanitizeHtml"]);
  }
}
function FacturacionEmpresaPage_ng_template_11_ng_container_81_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, FacturacionEmpresaPage_ng_template_11_ng_container_81_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("nombreColonia").valid);
  }
}
function FacturacionEmpresaPage_ng_template_11_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-grid", 13)(1, "ion-row")(2, "ion-col", 14)(3, "form", 15)(4, "ion-item", 16)(5, "div", 17)(6, "div", 18)(7, "ion-item", 16)(8, "label", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](9, "Requiero Facturar");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](10, "ion-toggle", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("ionChange", function FacturacionEmpresaPage_ng_template_11_Template_ion_toggle_ionChange_10_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵresetView"](ctx_r1.validarDatos());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](11, "ion-item", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function FacturacionEmpresaPage_ng_template_11_Template_ion_item_click_11_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵresetView"](ctx_r1.uploadFile());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](12, "ion-label", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](13, "ion-icon", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](14, FacturacionEmpresaPage_ng_template_11_span_14_Template, 2, 0, "span", 24)(15, FacturacionEmpresaPage_ng_template_11_span_15_Template, 2, 1, "span", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](16, "ion-item", 25)(17, "ion-label", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](18, "ion-icon", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](19, " RFC ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](20, "ion-input", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](21, FacturacionEmpresaPage_ng_template_11_ng_container_21_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](22, "ion-item", 25)(23, "ion-label", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](24, "ion-icon", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](25, " Raz\u00F3n Social ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](26, "ion-input", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](27, FacturacionEmpresaPage_ng_template_11_ng_container_27_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](28, "ion-item", 25)(29, "ion-label", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](30, "ion-icon", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](31, "Elige un regimen fiscal ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](32, "ion-select", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](33, FacturacionEmpresaPage_ng_template_11_ion_select_option_33_Template, 2, 2, "ion-select-option", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](34, FacturacionEmpresaPage_ng_template_11_ng_container_34_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](35, "ion-item", 25)(36, "ion-label", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](37, "ion-icon", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](38, " Calle ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](39, "ion-input", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](40, FacturacionEmpresaPage_ng_template_11_ng_container_40_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](41, "ion-row")(42, "ion-col", 34)(43, "ion-item", 25)(44, "ion-label", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](45, "ion-icon", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](46, " No. Exterior ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](47, "ion-input", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](48, FacturacionEmpresaPage_ng_template_11_ng_container_48_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](49, "ion-col", 34)(50, "ion-item", 25)(51, "ion-label", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](52, "ion-icon", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](53, "No. Interior ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](54, "ion-input", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](55, FacturacionEmpresaPage_ng_template_11_ng_container_55_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](56, "ion-item", 25)(57, "ion-label", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](58, "ion-icon", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](59, " C\u00F3digo Postal ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](60, "ion-input", 38);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](61, FacturacionEmpresaPage_ng_template_11_ng_container_61_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](62, "ion-item", 25)(63, "ion-label", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](64, "ion-icon", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](65, " Estado ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](66, "ion-select", 40);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("ionChange", function FacturacionEmpresaPage_ng_template_11_Template_ion_select_ionChange_66_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵresetView"](ctx_r1.cambioEstado());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](67, FacturacionEmpresaPage_ng_template_11_ion_select_option_67_Template, 2, 2, "ion-select-option", 41);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](68, FacturacionEmpresaPage_ng_template_11_ng_container_68_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](69, "ion-item", 25)(70, "ion-label", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](71, "ion-icon", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](72, " Municipio ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](73, "ion-select", 42);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](74, FacturacionEmpresaPage_ng_template_11_ion_select_option_74_Template, 2, 2, "ion-select-option", 41);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](75, FacturacionEmpresaPage_ng_template_11_ng_container_75_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](76, "ion-item", 25)(77, "ion-label", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](78, "ion-icon", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](79, " Colonia ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](80, "ion-input", 43);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](81, FacturacionEmpresaPage_ng_template_11_ng_container_81_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](82, "ion-grid", 44)(83, "ion-row", 45)(84, "ion-col", 46)(85, "ion-button", 47);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function FacturacionEmpresaPage_ng_template_11_Template_ion_button_click_85_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵresetView"](ctx_r1.guardarForm());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](86, " Continuar ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](87, "ion-icon", 48);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](88, "ion-button", 49);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function FacturacionEmpresaPage_ng_template_11_Template_ion_button_click_88_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵresetView"](ctx_r1.omitirPaso());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](89, "Omitir paso");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](90, "br");
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("formGroup", ctx_r1.formFacturacion);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("checked", ctx_r1.check);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", !ctx_r1.check);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", !ctx_r1.base);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r1.extension == "pdf");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r1.readonly);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵclassMapInterpolate1"]("disabled", ctx_r1.check, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r1.formFacturacion && ctx_r1.formFacturacion.get("rfc").errors && ctx_r1.formFacturacion.get("rfc").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r1.readonly);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵclassMapInterpolate1"]("disabled", ctx_r1.check, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r1.formFacturacion && ctx_r1.formFacturacion.get("razonSocial").errors && ctx_r1.formFacturacion.get("razonSocial").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r1.disabledRegimen);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵclassMapInterpolate1"]("disabled", ctx_r1.check, " w100");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngForOf", ctx_r1.regimenList);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r1.formFacturacion && ctx_r1.formFacturacion.get("regimen").errors && ctx_r1.formFacturacion.get("regimen").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r1.readonly);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r1.formFacturacion && ctx_r1.formFacturacion.get("calle").errors && ctx_r1.formFacturacion.get("calle").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r1.readonly);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r1.formFacturacion && ctx_r1.formFacturacion.get("numeroExterior").errors && ctx_r1.formFacturacion.get("numeroExterior").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r1.readonly);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r1.formFacturacion && ctx_r1.formFacturacion.get("numeroInterior").errors && ctx_r1.formFacturacion.get("numeroInterior").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r1.readonly);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r1.formFacturacion && ctx_r1.formFacturacion.get("cp").errors && ctx_r1.formFacturacion.get("cp").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r1.readonly);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngForOf", ctx_r1.listaEstado);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r1.formFacturacion && ctx_r1.formFacturacion.get("estado").errors && ctx_r1.formFacturacion.get("estado").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r1.readonly);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngForOf", ctx_r1.listaMunicipio);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r1.formFacturacion && ctx_r1.formFacturacion.get("municipio").errors && ctx_r1.formFacturacion.get("municipio").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r1.readonly);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r1.formFacturacion && ctx_r1.formFacturacion.get("nombreColonia").errors && ctx_r1.formFacturacion.get("nombreColonia").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r1.check && ctx_r1.formFacturacion.invalid || ctx_r1.guardando);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r1.guardando);
  }
}
pdf_qr__WEBPACK_IMPORTED_MODULE_1__.PDF_JS.GlobalWorkerOptions.workerSrc = '../../../../assets/js/pdf.worker.min.js';
class FacturacionEmpresaPage {
  constructor(breadcrumEmpresa, menuProvider, authService, navCtrl, loadingCtrl, storage, chooser, commonUtils) {
    this.breadcrumEmpresa = breadcrumEmpresa;
    this.menuProvider = menuProvider;
    this.authService = authService;
    this.navCtrl = navCtrl;
    this.loadingCtrl = loadingCtrl;
    this.storage = storage;
    this.chooser = chooser;
    this.commonUtils = commonUtils;
    this.cargando = true;
    this.check = true;
    this.regimenList = [];
    this.listaPais = [];
    this.listaEstado = [];
    this.listaMunicipio = [];
    this.base = null;
    this.readonly = false;
    this.disabledRegimen = false;
    this.rfc_original = '';
    this.guardando = false;
  }
  ngOnInit() {
    this.cargando = true;
    // this.teniaDatos = false;
    this.readonly = true;
    this.disabledRegimen = true;
    this.formFacturacion = new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormGroup({
      'rfc': new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.pattern(this.breadcrumEmpresa.patternRfc), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]),
      'razonSocial': new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.minLength(3), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.maxLength(150), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]),
      'regimen': new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]),
      'calle': new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.minLength(3), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.maxLength(100), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]),
      'numeroExterior': new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.minLength(1), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.maxLength(30), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]),
      'numeroInterior': new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.minLength(1), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.maxLength(30)]),
      'cp': new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.minLength(5), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.maxLength(5), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]),
      'pais': new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControl('MEX'),
      'estado': new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]),
      'municipio': new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]),
      'nombreColonia': new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.minLength(3), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.maxLength(100), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required])
    });
    this.readonly = true;
    this.getRegimenList();
  }
  siguiente() {
    this.navCtrl.navigateRoot('/inicio');
  }
  omitirPaso() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (yield _this.breadcrumEmpresa.confirmarOmitir(_this.formFacturacion.dirty || !!_this.base)) _this.siguiente();
    })();
  }
  showMenu() {
    this.menuProvider.showMenu();
  }
  validarCamposHtml(campo) {
    if (this.formFacturacion.get(campo).errors) {
      return this.breadcrumEmpresa.validarCampos(this.formFacturacion.get(campo).errors);
    } else return {
      valid: "",
      res: true
    };
  }
  guardarForm() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this2.guardando) return;
      if (!_this2.check) {
        _this2.siguiente();
        return;
      }
      _this2.guardando = true;
      try {
        const {
          rfc,
          razonSocial,
          regimen,
          calle,
          numeroExterior,
          numeroInterior,
          nombreColonia,
          cp,
          pais,
          estado,
          municipio
        } = _this2.formFacturacion.value;
        const formData = {
          rfc,
          regimen_fiscal: regimen,
          nombre: razonSocial.toUpperCase(),
          calle,
          noExterior: numeroExterior,
          num_int: numeroInterior,
          colonia: nombreColonia,
          codigo_postal: cp,
          pais,
          estado,
          municipio
        };
        const extraData = {};
        if (_this2.base) {
          const loading = yield _this2.loadingCtrl.create({
            message: 'Subiendo archivo...'
          });
          yield loading.present();
          let resImg;
          try {
            resImg = yield _this2.uploadCIF();
          } finally {
            loading.dismiss();
          }
          if (!resImg) return;
          extraData['logotipo'] = resImg;
          extraData['ext'] = _this2.extension;
        }
        const res = yield _this2.breadcrumEmpresa.guardarForm(_this2.formFacturacion, _this2.key, _this2.nip, formData, 'registroFacturas', extraData);
        if (res) _this2.siguiente();
      } finally {
        _this2.guardando = false;
      }
    })();
  }
  uploadCIF() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const res = yield _this3.commonUtils.uploadFile(_this3.base, _this3.extension, 'logo', 'file');
      return res;
    })();
  }
  obtenerInfo() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        _this4.obtenerCatalogo(4, "1");
        _this4.obtenerCatalogo(1, "MEX", "0");
        const res = yield _this4.authService.postData(`key=${_this4.key}&nip=${_this4.nip}`, 'obtenerDatosWizard');
        console.log("GetDatosFactura", res.GetDatosFactura);
        console.log("GetDatosNegocio", res.GetDatosNegocio);
        if (res.validate == false || res.success == false) {
          _this4.breadcrumEmpresa.mostrarMensajeAlert("Error", res.error + ':' + res.message);
          return;
        }
        if (res.GetDatosFactura) {
          _this4.formFacturacion.get('rfc').setValue(res.GetDatosFactura.rfc);
          _this4.rfc_original = res.GetDatosFactura.rfc ? res.GetDatosFactura.rfc : '';
          _this4.formFacturacion.get('razonSocial').setValue(res.GetDatosFactura.nombre);
          _this4.formFacturacion.get('regimen').setValue(res.GetDatosFactura.regimen_fiscal);
          _this4.formFacturacion.get('calle').setValue(res.GetDatosFactura.calle);
          _this4.formFacturacion.get('numeroExterior').setValue(res.GetDatosFactura.noExterior);
          _this4.formFacturacion.get('numeroInterior').setValue(res.GetDatosFactura.noInterior);
          _this4.formFacturacion.get('cp').setValue(res.GetDatosFactura.codigo_postal);
          //this.formFacturacion.get('pais').setValue(resp.mensaje.GetDatosFactura.pais);
          _this4.formFacturacion.get('estado').setValue(res.GetDatosFactura.estado);
          if (_this4.formFacturacion.get('estado').value) {
            _this4.obtenerCatalogo(2, _this4.formFacturacion.get('estado').value);
          }
          _this4.formFacturacion.get('municipio').setValue(res.GetDatosFactura.municipio);
          _this4.formFacturacion.get('nombreColonia').setValue(res.GetDatosFactura.colonia);
        }
      } catch (err) {
        console.error("Error obtenerInfo", err);
        _this4.cargando = false;
      }
    })();
  }
  //obtiene lista de regimenes fiscales
  getRegimenList() {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        [_this5.key, _this5.nip] = yield Promise.all([_this5.storage.get('key'), _this5.storage.get('nipc')]);
        const result = yield _this5.authService.postData2(`key=${_this5.key}&nip=${_this5.nip}`, 'regimenesFiscales');
        if (result.success == false) {
          _this5.cargando = false;
          _this5.breadcrumEmpresa.mostrarMensajeAlert("Error", result.error + result.message);
          return;
        }
        if (result.data) _this5.regimenList = result.data;
        yield _this5.obtenerInfo();
        _this5.cargando = false;
      } catch (error) {
        _this5.cargando = false;
        console.error("Error getRegimenList", error);
        _this5.breadcrumEmpresa.mostrarMensajeAlert("Error", "Ocurrio un error al obtener regimenes fiscales.");
      }
    })();
  }
  //obtiene municipios del estado seleccionado
  cambioEstado() {
    if (this.formFacturacion.get('estado').value != null) {
      console.log("Municipio:", this.formFacturacion.get('estado').value);
      this.listaMunicipio = [];
      this.formFacturacion.get('municipio').setValue('');
      this.obtenerCatalogo(2, this.formFacturacion.get('estado').value);
    }
  }
  //obtiene lista de tipo de comercio
  obtenerCatalogo(_x) {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (catalogo, valor = "", valorPais = "") {
      try {
        const params = {
          key: _this6.key,
          nip: _this6.nip,
          numeroCatalogo: catalogo,
          valor,
          valorPais
        };
        const uri = _this6.commonUtils.buildQueryParams(params);
        const res = yield _this6.breadcrumEmpresa.obtenerCatalogo(uri, 'obtenerCatalogo');
        if (res.error == "1") {
          _this6.breadcrumEmpresa.mostrarMensajeAlert("Error", res.mensaje);
          return;
        }
        if (res.mensaje) {
          if (catalogo == 1) _this6.listaEstado = res.mensaje.data;else if (catalogo == 2) _this6.listaMunicipio = res.mensaje.data;
        } else _this6.breadcrumEmpresa.mostrarMensajeAlert("Error", "Ocurrio un error al obtener la información");
        _this6.cargando = false;
      } catch (err) {
        console.error("err catalogo", err);
        _this6.breadcrumEmpresa.mostrarMensajeAlert("Error", "Ocurrio un error al obtener la información");
        _this6.cargando = false;
      }
    }).apply(this, arguments);
  }
  validarDatos() {
    this.check = !this.check;
    if (!this.check) {
      this.name = null;
      this.base = null;
      this.extension = null;
      this.readonly = true;
    }
  }
  /**
   * Obtiene archivo para CIF
   * @param type Tipo de archivo a seleccionar
   */
  uploadFile() {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        const options = {
          mimeTypes: 'application/pdf',
          maxFileSize: 3 * 1024 * 1024 // 3MB
        };
        const fileUri = yield _this7.chooser.getFile(options);
        if (!fileUri) return;
        if (fileUri.mimeType !== 'application/pdf') {
          _this7.breadcrumEmpresa.mostrarMensajeAlert('Aviso', 'El archivo seleccionado no es un PDF');
          return;
        }
        console.log("Obteniendo archivo PDF...", fileUri);
        const resultFile = fileUri.dataURI;
        _this7.name = fileUri.displayName;
        _this7.base = fileUri.dataURI;
        _this7.extension = fileUri.extension;
        const configs = {
          scale: {
            once: true,
            value: 1
          },
          resultOpts: {
            singleCodeInPage: true
          },
          improve: true,
          jsQR: {}
        };
        const callback = result => {
          if (result.success) {
            console.log("Result CALLBACK", result);
            if (result.codes[0] && result.codes[0].includes('sat.gob.mx')) {
              console.log("CIF SAT", result.codes[0]);
              _this7.getDataCIF(result.codes[0]);
            } else {
              console.error("Error al leer archivo", result.message);
              _this7.commonUtils.mensajeAlert('Error', 'No fue posible leer su Cédula por favor asegurese de seleccionar el archivo correcto.');
            }
            ;
          } else {
            console.error("Error al leer archivo", result);
            _this7.commonUtils.mensajeAlert('Error', 'Error desconocido al leer el archivo');
          }
          ;
        };
        pdf_qr__WEBPACK_IMPORTED_MODULE_1__.PDF_QR_JS.decodeSinglePage(resultFile, 1, configs, callback);
      } catch (error) {
        console.error("Error al subir archivo", error);
        if (/cancel/i.test((error === null || error === void 0 ? void 0 : error.message) || String(error))) return;
        if ((error === null || error === void 0 ? void 0 : error.code_name) === 'FILE_SIZE_EXCEEDED') {
          _this7.commonUtils.mensajeAlert('Error', 'El archivo excede el tamaño permitido, por favor seleccione un archivo menor a 3MB');
        } else {
          _this7.commonUtils.mensajeAlert('Error', 'No fue posible leer su Cédula por favor asegurese de seleccionar el archivo correcto.');
        }
      }
    })();
  }
  getDataCIF(url) {
    var _this8 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this8.loadingCtrl.create({
        message: 'Validando CIF...'
      });
      try {
        loading.present();
        const encodedUrl = encodeURIComponent(url);
        const uri = `key=${_this8.key}&nip=${_this8.nip}&url_siat=${encodedUrl}`;
        const result = yield _this8.authService.postData(uri, 'validarSiat');
        console.log("Result CIF", result.data);
        loading.dismiss();
        if (!result.success) throw new Error(result.message);
        if (_this8.rfc_original.length == 0 || _this8.rfc_original.length > 0 && result.data.rfc == _this8.rfc_original) {
          const regimenId = result.data.regimen;
          _this8.disabledRegimen = regimenId;
          _this8.formFacturacion.patchValue({
            rfc: result.data.rfc,
            razonSocial: result.data.razon_social,
            regimen: regimenId,
            calle: result.data.direccion.calle,
            numeroExterior: result.data.direccion.exterior,
            numeroInterior: result.data.direccion.interior,
            cp: result.data.direccion.cp,
            estado: result.data.direccion.estado,
            municipio: result.data.direccion.municipio,
            nombreColonia: result.data.direccion.colonia
          });
          console.log("data form", _this8.formFacturacion.value);
          if (!regimenId) _this8.formFacturacion.get('regimen').enable();
        } else {
          _this8.name = "";
          _this8.base = "";
          _this8.extension = "";
          const message = 'El RFC del archivo CIF no corresponde al rfc a editar';
          _this8.commonUtils.mensajeAlert('Error', message);
        }
      } catch (error) {
        console.error("Error al obtener CIF", error);
        loading.dismiss();
        const message = error.message || 'Error al obtener información fiscal,<br>Intentalo de Nuevo';
        _this8.commonUtils.mensajeAlert('Error', message);
      }
    })();
  }
}
_FacturacionEmpresaPage = FacturacionEmpresaPage;
_FacturacionEmpresaPage.ɵfac = function FacturacionEmpresaPage_Factory(t) {
  return new (t || _FacturacionEmpresaPage)(_angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_2__.breadcrumEmpresaProvider), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_services_utils_menu__WEBPACK_IMPORTED_MODULE_3__.MenuProvider), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_10__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_5__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_awesome_cordova_plugins_chooser_ngx__WEBPACK_IMPORTED_MODULE_6__.Chooser), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_7__.commonUtilsProvider));
};
_FacturacionEmpresaPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdefineComponent"]({
  type: _FacturacionEmpresaPage,
  selectors: [["app-facturacion-empresa"]],
  decls: 13,
  vars: 2,
  consts: [["noLoad", ""], ["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "", "text", "", 3, "click"], [1, "ion-text-md-center"], ["slot", "end", 1, "notification"], ["icon-only", "", "aria-label", "Men\u00FA", 3, "click"], ["name", "menu"], [1, "pt-home"], ["class", "ion-text-center", 4, "ngIf", "ngIfElse"], [1, "ion-text-center"], [1, "u-h-auto", 3, "ngClass"], ["name", "bubbles"], [1, "margin-sm"], ["size", "12"], [3, "formGroup"], [1, "nobg"], [1, "switch_box", "box_4"], [1, "input_wrapper"], ["for", "check_factura"], [1, "my-2", 3, "ionChange", "checked"], ["button", "true", "detail", "false", 1, "input", 3, "click", "disabled"], ["position", "floating", 1, "position-label-inside"], ["name", "cloud-upload-outline"], [4, "ngIf"], [1, "input", 3, "disabled"], ["name", "reader-outline", 1, "me-2"], ["aria-label", "RFC", "type", "text", "formControlName", "rfc"], ["name", "business-outline", 1, "me-2"], ["aria-label", "Raz\u00F3n Social", "type", "text", "formControlName", "razonSocial"], ["text-center", "", "formControlName", "regimen"], ["text-wrap", "", 3, "value", 4, "ngFor", "ngForOf"], ["name", "locate", 1, "me-2"], ["aria-label", "Calle", "type", "text", "formControlName", "calle", "minlength", "3", "maxlength", "100"], ["size", "6"], ["name", "pin", 1, "me-2"], ["aria-label", "No. Exterior", "type", "text", "formControlName", "numeroExterior", "maxlength", "30"], ["aria-label", "No. Interior", "type", "text", "formControlName", "numeroInterior", "maxlength", "30"], ["aria-label", "C\u00F3digo Postal", "type", "text", "formControlName", "cp", "maxlength", "5"], ["name", "map", 1, "me-2"], ["text-center", "", "formControlName", "estado", 1, "w100", 3, "ionChange"], [3, "value", 4, "ngFor", "ngForOf"], ["text-center", "", "formControlName", "municipio", 1, "w100"], ["aria-label", "Colonia", "text-center", "", "type", "text", "formControlName", "nombreColonia", "minlength", "3", "maxlength", "100"], [1, "margin-sm", "ion-text-center"], [1, "pt-2"], ["size", "12", 1, "u-p-0"], ["expand", "block", 3, "click", "disabled"], ["slot", "end", "name", "chevron-forward-outline"], ["expand", "block", "fill", "clear", 3, "click", "disabled"], [1, "nobg", "nomp", 3, "innerHTML"], ["text-wrap", "", 3, "value"], [3, "value"]],
  template: function FacturacionEmpresaPage_Template(rf, ctx) {
    if (rf & 1) {
      const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵgetCurrentView"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 1)(2, "ion-buttons", 2)(3, "ion-back-button", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function FacturacionEmpresaPage_Template_ion_back_button_click_3_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵresetView"](ctx.navCtrl.back());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](4, "ion-title", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](5, "Facturaci\u00F3n");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](6, "ion-buttons", 5)(7, "ion-button", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function FacturacionEmpresaPage_Template_ion_button_click_7_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵresetView"](ctx.showMenu());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](8, "ion-icon", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](9, "ion-content", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](10, FacturacionEmpresaPage_ng_container_10_Template, 4, 3, "ng-container", 9)(11, FacturacionEmpresaPage_ng_template_11_Template, 91, 39, "ng-template", null, 0, _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplateRefExtractor"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    }
    if (rf & 2) {
      const noLoad_r7 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵreference"](12);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](10);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx.cargando)("ngIfElse", noLoad_r7);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_12__.NgClass, _angular_common__WEBPACK_IMPORTED_MODULE_12__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_12__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_9__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_9__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.MinLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.MaxLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonCardContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonSelect, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonSelectOption, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonSpinner, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonToggle, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.BooleanValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.SelectValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonBackButton],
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
//# sourceMappingURL=src_app_pages_empresa-breadcrumb_facturacion-empresa_facturacion-empresa_module_ts.js.map