"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_empresa-breadcrumb_metodo-pago_metodo-pago_module_ts"],{

/***/ 63759:
/*!************************************************************************************!*\
  !*** ./src/app/pages/empresa-breadcrumb/metodo-pago/metodo-pago-routing.module.ts ***!
  \************************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   MetodoPagoPageRoutingModule: () => (/* binding */ MetodoPagoPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _metodo_pago_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./metodo-pago.page */ 87489);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _MetodoPagoPageRoutingModule;




const routes = [{
  path: '',
  component: _metodo_pago_page__WEBPACK_IMPORTED_MODULE_0__.MetodoPagoPage
}];
class MetodoPagoPageRoutingModule {}
_MetodoPagoPageRoutingModule = MetodoPagoPageRoutingModule;
_MetodoPagoPageRoutingModule.ɵfac = function MetodoPagoPageRoutingModule_Factory(t) {
  return new (t || _MetodoPagoPageRoutingModule)();
};
_MetodoPagoPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _MetodoPagoPageRoutingModule
});
_MetodoPagoPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](MetodoPagoPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 80414:
/*!****************************************************************************!*\
  !*** ./src/app/pages/empresa-breadcrumb/metodo-pago/metodo-pago.module.ts ***!
  \****************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   MetodoPagoPageModule: () => (/* binding */ MetodoPagoPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _metodo_pago_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./metodo-pago-routing.module */ 63759);
/* harmony import */ var _awesome_cordova_plugins_chooser_ngx__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @awesome-cordova-plugins/chooser/ngx */ 32950);
/* harmony import */ var _metodo_pago_page__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! ./metodo-pago.page */ 87489);
/* harmony import */ var src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/utils/breadcrum-empresa */ 39110);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @angular/core */ 37580);
var _MetodoPagoPageModule;






class MetodoPagoPageModule {}
_MetodoPagoPageModule = MetodoPagoPageModule;
_MetodoPagoPageModule.ɵfac = function MetodoPagoPageModule_Factory(t) {
  return new (t || _MetodoPagoPageModule)();
};
_MetodoPagoPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineNgModule"]({
  type: _MetodoPagoPageModule
});
_MetodoPagoPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineInjector"]({
  providers: [src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_4__.breadcrumEmpresaProvider, _awesome_cordova_plugins_chooser_ngx__WEBPACK_IMPORTED_MODULE_2__.Chooser],
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _metodo_pago_routing_module__WEBPACK_IMPORTED_MODULE_1__.MetodoPagoPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵsetNgModuleScope"](MetodoPagoPageModule, {
    declarations: [_metodo_pago_page__WEBPACK_IMPORTED_MODULE_3__.MetodoPagoPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _metodo_pago_routing_module__WEBPACK_IMPORTED_MODULE_1__.MetodoPagoPageRoutingModule]
  });
})();

/***/ }),

/***/ 87489:
/*!**************************************************************************!*\
  !*** ./src/app/pages/empresa-breadcrumb/metodo-pago/metodo-pago.page.ts ***!
  \**************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   MetodoPagoPage: () => (/* binding */ MetodoPagoPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _capacitor_camera__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @capacitor/camera */ 54982);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/services/utils/breadcrum-empresa */ 39110);
/* harmony import */ var src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/utils/menu */ 13562);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _awesome_cordova_plugins_chooser_ngx__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @awesome-cordova-plugins/chooser/ngx */ 32950);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! @angular/common */ 60316);

var _MetodoPagoPage;













const _c0 = a0 => ({
  "centro": a0
});
function MetodoPagoPage_ng_container_10_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0, 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](1, "ion-card", 12)(2, "ion-card-content", 13);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](3, "ion-spinner", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngClass", _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵpureFunction1"](1, _c0, ctx_r1.cargando));
  }
}
function MetodoPagoPage_ng_template_11_ng_container_14_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "ion-item", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("tipoNegocio").res, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeHtml"]);
  }
}
function MetodoPagoPage_ng_template_11_ng_container_14_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, MetodoPagoPage_ng_template_11_ng_container_14_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("tipoNegocio").valid);
  }
}
function MetodoPagoPage_ng_template_11_ng_container_22_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "ion-item", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("nombre").res, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeHtml"]);
  }
}
function MetodoPagoPage_ng_template_11_ng_container_22_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, MetodoPagoPage_ng_template_11_ng_container_22_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("nombre").valid);
  }
}
function MetodoPagoPage_ng_template_11_ng_container_30_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "ion-item", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("numeroRuta").res, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeHtml"]);
  }
}
function MetodoPagoPage_ng_template_11_ng_container_30_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, MetodoPagoPage_ng_template_11_ng_container_30_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("numeroRuta").valid);
  }
}
function MetodoPagoPage_ng_template_11_ng_container_38_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "ion-item", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("numeroCuenta").res, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeHtml"]);
  }
}
function MetodoPagoPage_ng_template_11_ng_container_38_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, MetodoPagoPage_ng_template_11_ng_container_38_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("numeroCuenta").valid);
  }
}
function MetodoPagoPage_ng_template_11_ng_container_46_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "ion-item", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("confirmarNumeroCuenta").res, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeHtml"]);
  }
}
function MetodoPagoPage_ng_template_11_ng_container_46_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, MetodoPagoPage_ng_template_11_ng_container_46_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("confirmarNumeroCuenta").valid);
  }
}
function MetodoPagoPage_ng_template_11_span_50_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1, " Cheque cancelado");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
}
function MetodoPagoPage_ng_template_11_span_53_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtextInterpolate"](ctx_r1.nameCheque);
  }
}
function MetodoPagoPage_ng_template_11_ng_container_66_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "ion-item", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("tipoCuenta").res, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeHtml"]);
  }
}
function MetodoPagoPage_ng_template_11_ng_container_66_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, MetodoPagoPage_ng_template_11_ng_container_66_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("tipoCuenta").valid);
  }
}
function MetodoPagoPage_ng_template_11_ng_container_72_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "ion-item", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("terms").res, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeHtml"]);
  }
}
function MetodoPagoPage_ng_template_11_ng_container_72_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, MetodoPagoPage_ng_template_11_ng_container_72_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("terms").valid);
  }
}
function MetodoPagoPage_ng_template_11_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-grid", 15)(1, "ion-row")(2, "ion-col", 16)(3, "form", 17)(4, "ion-item", 18)(5, "ion-label", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](6, " Tipo de titular ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](7, "ion-text", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](8, "*");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](9, "ion-select", 21)(10, "ion-select-option", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](11, "Personal");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](12, "ion-select-option", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](13, "Empresa o negocio");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](14, MetodoPagoPage_ng_template_11_ng_container_14_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](15, "ion-item", 18)(16, "ion-label", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](17, "ion-icon", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](18, " Nombre de la cuenta ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](19, "ion-text", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](20, "*");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](21, "ion-input", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](22, MetodoPagoPage_ng_template_11_ng_container_22_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](23, "ion-item", 18)(24, "ion-label", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](25, "ion-icon", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](26, " Numero de ruta ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](27, "ion-text", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](28, "*");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](29, "ion-input", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](30, MetodoPagoPage_ng_template_11_ng_container_30_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](31, "ion-item", 18)(32, "ion-label", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](33, "ion-icon", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](34, " N\u00FAmero de cuenta ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](35, "ion-text", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](36, "*");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](37, "ion-input", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](38, MetodoPagoPage_ng_template_11_ng_container_38_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](39, "ion-item", 18)(40, "ion-label", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](41, "ion-icon", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](42, " Confirmar n\u00FAmero de cuenta ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](43, "ion-text", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](44, "*");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](45, "ion-input", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](46, MetodoPagoPage_ng_template_11_ng_container_46_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](47, "ion-item", 18)(48, "ion-label", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function MetodoPagoPage_ng_template_11_Template_ion_label_click_48_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx_r1.selectFile());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](49, "ion-icon", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](50, MetodoPagoPage_ng_template_11_span_50_Template, 2, 0, "span", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](51, "ion-text", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](52, "*");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](53, MetodoPagoPage_ng_template_11_span_53_Template, 2, 1, "span", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](54, "ion-button", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function MetodoPagoPage_ng_template_11_Template_ion_button_click_54_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx_r1.setOpen(true));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](55, "ion-icon", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](56, "ion-item", 18)(57, "ion-label", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](58, " Tipo de cuenta ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](59, "ion-text", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](60, "*");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](61, "ion-select", 35)(62, "ion-select-option", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](63, "Cuenta de cheques");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](64, "ion-select-option", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](65, "Cuenta de ahorro");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](66, MetodoPagoPage_ng_template_11_ng_container_66_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](67, "ion-item")(68, "ion-checkbox", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](69, " Acepto el ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](70, "a", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function MetodoPagoPage_ng_template_11_Template_a_click_70_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r3);
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"]($event.stopPropagation());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](71, "aviso de privacidad");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](72, MetodoPagoPage_ng_template_11_ng_container_72_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](73, "ion-grid", 38)(74, "ion-row", 39)(75, "ion-col", 40)(76, "ion-button", 41);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function MetodoPagoPage_ng_template_11_Template_ion_button_click_76_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx_r1.guardarForm());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](77, " Continuar ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](78, "ion-icon", 42);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](79, "ion-button", 43);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function MetodoPagoPage_ng_template_11_Template_ion_button_click_79_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx_r1.omitirPaso());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](80, "Omitir paso");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()()()();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("formGroup", ctx_r1.formMetodoPago);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](11);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.formMetodoPago && ctx_r1.formMetodoPago.get("tipoNegocio").errors && ctx_r1.formMetodoPago.get("tipoNegocio").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](8);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.formMetodoPago && ctx_r1.formMetodoPago.get("nombre").errors && ctx_r1.formMetodoPago.get("nombre").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](8);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.formMetodoPago && ctx_r1.formMetodoPago.get("numeroRuta").errors && ctx_r1.formMetodoPago.get("numeroRuta").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](8);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.formMetodoPago && ctx_r1.formMetodoPago.get("numeroCuenta").errors && ctx_r1.formMetodoPago.get("numeroCuenta").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](8);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.formMetodoPago && ctx_r1.formMetodoPago.get("confirmarNumeroCuenta").errors && ctx_r1.formMetodoPago.get("confirmarNumeroCuenta").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !ctx_r1.isLoadCheque);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.isLoadCheque);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](13);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.formMetodoPago && ctx_r1.formMetodoPago.get("tipoCuenta").errors && ctx_r1.formMetodoPago.get("tipoCuenta").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r1.formMetodoPago && ctx_r1.formMetodoPago.get("terms").errors && ctx_r1.formMetodoPago.get("terms").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("disabled", ctx_r1.enviando);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("disabled", ctx_r1.enviando);
  }
}
function MetodoPagoPage_ng_template_14_Template(rf, ctx) {
  if (rf & 1) {
    const _r4 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar")(2, "ion-title");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](3, "Ayuda");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](4, "ion-buttons", 2)(5, "ion-button", 45);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function MetodoPagoPage_ng_template_14_Template_ion_button_click_5_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r4);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx_r1.setOpen(false));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](6, "Cerrar");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](7, "ion-content", 46);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](8, "img", 47);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](8);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("src", ctx_r1.helpImageUrl, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeUrl"]);
  }
}
class MetodoPagoPage {
  constructor(breadcrumEmpresa, menuProvider, authService, navCtrl, alertCtrl, loadingCtrl, chooser, storage, commonUtils) {
    this.breadcrumEmpresa = breadcrumEmpresa;
    this.menuProvider = menuProvider;
    this.authService = authService;
    this.navCtrl = navCtrl;
    this.alertCtrl = alertCtrl;
    this.loadingCtrl = loadingCtrl;
    this.chooser = chooser;
    this.storage = storage;
    this.commonUtils = commonUtils;
    this.cargando = false;
    this.isLoadCheque = false;
    this.helpImageUrl = 'https://app.pagolatino.com/assets/img/reporte/cheque2.png';
    this.isModalOpen = false;
    this.enviando = false;
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
      _this.cargando = true;
      _this.formMetodoPago = new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormGroup({
        tipoNegocio: new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl('', _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required),
        nombre: new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl('', _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required),
        numeroRuta: new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl('', _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required),
        numeroCuenta: new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl('', _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required),
        confirmarNumeroCuenta: new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl('', _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required),
        tipoCuenta: new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl('', _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required),
        terms: new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl(false, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.requiredTrue)
      });
      yield _this.obtenerInfo();
      _this.cargando = false;
    })();
  }
  validarCamposHtml(campo) {
    if (this.formMetodoPago.get(campo).errors) return this.breadcrumEmpresa.validarCampos(this.formMetodoPago.get(campo).errors);else return {
      valid: "",
      res: true
    };
  }
  obtenerInfo() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        const [key, nip] = yield Promise.all([_this2.storage.get('key'), _this2.storage.get('nipc')]);
        const getWizard = yield _this2.authService.postData(`key=${key}&nip=${nip}`, 'obtenerDatosWizard');
        if (getWizard.validate == false || getWizard.success == false) {
          _this2.breadcrumEmpresa.mostrarMensajeAlert("Error", getWizard.error + ':' + getWizard.message);
        } else if (getWizard.GetDatosSolicitud) {
          _this2.formMetodoPago.get('tipoNegocio').setValue(getWizard.GetDatosSolicitud.tipocuenta);
          _this2.formMetodoPago.get('nombre').setValue(getWizard.GetDatosSolicitud.nomCuenta);
          _this2.formMetodoPago.get('numeroRuta').setValue(getWizard.GetDatosSolicitud.numRuta);
          _this2.formMetodoPago.get('numeroCuenta').setValue(getWizard.GetDatosSolicitud.numCuenta);
          _this2.formMetodoPago.get('confirmarNumeroCuenta').setValue(getWizard.GetDatosSolicitud.numCuenta);
          _this2.formMetodoPago.get('tipoCuenta').setValue(getWizard.GetDatosSolicitud.cuenta);
        }
      } catch (error) {
        _this2.cargando = false;
        console.error("Error:", error);
      }
    })();
  }
  siguiente() {
    this.storage.remove('nota');
    this.navCtrl.navigateRoot('/inicio');
  }
  omitirPaso() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (yield _this3.breadcrumEmpresa.confirmarOmitir(_this3.formMetodoPago.dirty || _this3.isLoadCheque)) _this3.siguiente();
    })();
  }
  guardarForm() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this4.enviando) return;
      console.log('cargando data...');
      if (_this4.formMetodoPago.invalid) {
        _this4.formMetodoPago.markAllAsTouched();
        _this4.breadcrumEmpresa.mostrarMensajeAlert('Aviso', 'Por favor, llena todos los campos correctamente');
        return;
      }
      const {
        numeroCuenta,
        confirmarNumeroCuenta
      } = _this4.formMetodoPago.value;
      if (String(numeroCuenta) !== String(confirmarNumeroCuenta)) {
        _this4.breadcrumEmpresa.mostrarMensajeAlert('Aviso', 'Los números de cuenta no coinciden. Revísalos e intenta de nuevo.');
        return;
      }
      if (!_this4.isLoadCheque) {
        _this4.breadcrumEmpresa.mostrarMensajeAlert('Aviso', 'Por favor, sube una imagen del cheque');
        return;
      }
      _this4.enviando = true;
      let loading;
      try {
        loading = yield _this4.loadingCtrl.create({
          message: 'Guardando...'
        });
        yield loading.present();
        const [key, nip, nota] = yield Promise.all([_this4.storage.get('key'), _this4.storage.get('nipc'), _this4.storage.get('nota')]);
        const resCheque = yield _this4.commonUtils.uploadFile(_this4.baseCheque, _this4.extCheque, 'notas', _this4.nameCheque);
        if (!resCheque) return;
        const form = _this4.formMetodoPago.value;
        const formData = {
          key,
          nip,
          nota,
          tipo: 2,
          numCuenta: form.numeroCuenta,
          numRuta: form.numeroRuta,
          nomCuenta: form.nombre,
          cuenta: form.tipoCuenta,
          tipocuenta: form.tipoNegocio,
          docCheque: resCheque
        };
        const uri = _this4.commonUtils.serializeParams(formData);
        const res = yield _this4.authService.postData(uri, 'registroMetodoPago');
        console.log("res", res);
        if (!res.success) {
          _this4.breadcrumEmpresa.mostrarMensajeAlert('Error', res.message);
          return;
        }
        _this4.breadcrumEmpresa.mostrarMensajeAlert('Aviso', res.message);
        _this4.siguiente();
      } catch (error) {
        console.error('Error registroMetodoPago', error);
        const message = (error === null || error === void 0 ? void 0 : error.message) || 'No se pudo guardar el método de pago. Revisa tu conexión e intenta de nuevo.';
        _this4.breadcrumEmpresa.mostrarMensajeAlert('Error', message);
      } finally {
        var _loading;
        (_loading = loading) === null || _loading === void 0 || _loading.dismiss();
        _this4.enviando = false;
      }
    })();
  }
  selectFile() {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const options = [{
        text: "Cámara",
        action: 'camera'
      }, {
        text: "Foto",
        action: 'gallery'
      }, {
        text: "Documento",
        action: 'pdf'
      }];
      const buttons = options.map(option => ({
        text: option.text,
        handler: () => _this5.getFile(option.action)
      }));
      buttons.push({
        text: 'Cancelar',
        role: 'cancel'
      });
      const alerta = yield _this5.alertCtrl.create({
        header: "Seleccionar",
        message: "Elija una opción",
        buttons: buttons
      });
      alerta.present();
    })();
  }
  /**
   * Obtiene archivos
   * @param type Tipo de archivo a seleccionar
   * @param file Documento a seleccionar
   */
  getFile(type) {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        if (type === 'pdf') {
          // Seleccionar archivo PDF
          const options = {
            mimeTypes: 'application/pdf',
            maxFileSize: 5 * 1024 * 1024 // 5MB
          };
          const fileUri = yield _this6.chooser.getFile(options);
          if (!fileUri) {
            return;
          } else if (fileUri.mimeType !== 'application/pdf') {
            _this6.breadcrumEmpresa.mostrarMensajeAlert('Aviso', 'El archivo seleccionado no es un PDF');
            return;
          }
          console.log("Obteniendo archivo PDF...", fileUri);
          _this6.actualizarCheque(fileUri);
        } else {
          // Seleccionar imagen
          const permisos = yield _this6.checkPermissions(type);
          if (!permisos) {
            _this6.breadcrumEmpresa.mostrarMensajeAlert('Permisos', 'Es necesario aceptar los permisos para poder acceder.');
            return;
          }
          const options = {
            quality: 90,
            resultType: _capacitor_camera__WEBPACK_IMPORTED_MODULE_2__.CameraResultType.DataUrl,
            source: type === 'camera' ? _capacitor_camera__WEBPACK_IMPORTED_MODULE_2__.CameraSource.Camera : _capacitor_camera__WEBPACK_IMPORTED_MODULE_2__.CameraSource.Photos,
            ...(type === 'camera' && {
              allowEditing: false
            })
          };
          const image = yield _capacitor_camera__WEBPACK_IMPORTED_MODULE_2__.Camera.getPhoto(options);
          if (!image) {
            _this6.breadcrumEmpresa.mostrarMensajeAlert('Error', 'No se obtuvo imagen');
            return;
          }
          console.log("Obteniendo imagen...", image);
          const dataImg = {
            displayName: `Imagen_cheque.${image.format}`,
            dataURI: image.dataUrl,
            extension: image.format
          };
          _this6.actualizarCheque(dataImg);
        }
      } catch (error) {
        console.error("Error getFile", error);
        if (/cancel/i.test((error === null || error === void 0 ? void 0 : error.message) || String(error))) return;
        _this6.breadcrumEmpresa.mostrarMensajeAlert('Error', 'No se obtuvo el archivo, intenta de nuevo.');
      }
    })();
  }
  actualizarCheque(data) {
    this.nameCheque = data.displayName;
    this.baseCheque = data.dataURI;
    this.extCheque = data.extension;
    this.isLoadCheque = true;
  }
  checkPermissions(type) {
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log("checkPermissions: ", type);
      try {
        const permission = yield _capacitor_camera__WEBPACK_IMPORTED_MODULE_2__.Camera.checkPermissions();
        const namePermission = type === 'camera' ? permission.camera : permission.photos;
        if (namePermission != 'granted') {
          const check = yield _capacitor_camera__WEBPACK_IMPORTED_MODULE_2__.Camera.requestPermissions();
          const grantedPermission = type === 'camera' ? check.camera : check.photos;
          if (grantedPermission != 'granted') return false;
        }
        return type;
      } catch (error) {
        console.error("Error checking or requesting permissions:", error);
        return false;
      }
    })();
  }
  showMenu() {
    this.menuProvider.showMenu();
  }
  setOpen(isOpen) {
    this.isModalOpen = isOpen;
  }
}
_MetodoPagoPage = MetodoPagoPage;
_MetodoPagoPage.ɵfac = function MetodoPagoPage_Factory(t) {
  return new (t || _MetodoPagoPage)(_angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__.breadcrumEmpresaProvider), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_4__.MenuProvider), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_5__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_12__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_12__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_awesome_cordova_plugins_chooser_ngx__WEBPACK_IMPORTED_MODULE_6__.Chooser), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_7__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_8__.commonUtilsProvider));
};
_MetodoPagoPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdefineComponent"]({
  type: _MetodoPagoPage,
  selectors: [["app-metodo-pago"]],
  decls: 15,
  vars: 3,
  consts: [["noLoad", ""], ["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "", "text", "", 3, "click"], [1, "ion-text-md-center"], ["slot", "end", 1, "notification"], ["icon-only", "", "aria-label", "Men\u00FA", 3, "click"], ["name", "menu"], [1, "pt-home"], ["class", "ion-text-center margin-sm", 4, "ngIf", "ngIfElse"], [3, "didDismiss", "isOpen"], [1, "ion-text-center", "margin-sm"], [1, "ion-text-center"], [1, "u-h-auto", 3, "ngClass"], ["name", "bubbles"], [1, "margin-sm"], ["size", "12"], [3, "formGroup"], [1, "input"], ["position", "floating", 1, "position-label-inside"], ["color", "danger"], ["formControlName", "tipoNegocio", "placeholder", "Seleccione un tipo de titular"], ["value", "1"], ["value", "2"], [4, "ngIf"], ["name", "person"], ["aria-label", "Nombre de la cuenta", "formControlName", "nombre", "type", "text", "placeholder", "Nombre de la cuenta"], ["name", "card"], ["aria-label", "Numero de ruta", "formControlName", "numeroRuta", "type", "text", "inputmode", "numeric", "placeholder", "Numero de ruta"], ["aria-label", "Numero de cuenta", "formControlName", "numeroCuenta", "type", "text", "inputmode", "numeric", "placeholder", "Numero de cuenta"], ["aria-label", "Confirmar n\u00FAmero de cuenta", "formControlName", "confirmarNumeroCuenta", "type", "text", "inputmode", "numeric", "placeholder", "Confirmar n\u00FAmero de cuenta"], ["role", "button", "tabindex", "0", "position", "floating", 1, "position-label-inside", 3, "click"], ["name", "cloud-upload"], ["fill", "clear", "slot", "end", "aria-label", "Informaci\u00F3n", 3, "click"], ["slot", "icon-only", "name", "information-circle-outline"], ["formControlName", "tipoCuenta", "placeholder", "Seleccione un tipo de cuenta"], ["formControlName", "terms"], ["href", "https://pagolatino.com/aviso-de-privacidad/", 1, "u-enlace-en-linea", "u-enlace-accion", 3, "click"], [1, "margin-sm", "ion-text-center"], [1, "pt-2"], ["size", "12", 1, "u-p-0"], ["expand", "block", 3, "click", "disabled"], ["slot", "end", "name", "chevron-forward-outline"], ["expand", "block", "fill", "clear", 3, "click", "disabled"], [1, "nobg", "nomp", 3, "innerHTML"], [3, "click"], [1, "ion-padding"], ["alt", "Imagen de ayuda", 1, "u-w-full-h-auto", 3, "src"]],
  template: function MetodoPagoPage_Template(rf, ctx) {
    if (rf & 1) {
      const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵgetCurrentView"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 1)(2, "ion-buttons", 2)(3, "ion-back-button", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function MetodoPagoPage_Template_ion_back_button_click_3_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx.navCtrl.back());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](4, "ion-title", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](5, "Metodo de pago");
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](6, "ion-buttons", 5)(7, "ion-button", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function MetodoPagoPage_Template_ion_button_click_7_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx.showMenu());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](8, "ion-icon", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](9, "ion-content", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](10, MetodoPagoPage_ng_container_10_Template, 4, 3, "ng-container", 9)(11, MetodoPagoPage_ng_template_11_Template, 81, 12, "ng-template", null, 0, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplateRefExtractor"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](13, "ion-modal", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("didDismiss", function MetodoPagoPage_Template_ion_modal_didDismiss_13_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx.setOpen(false));
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](14, MetodoPagoPage_ng_template_14_Template, 9, 1, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
    }
    if (rf & 2) {
      const noLoad_r5 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵreference"](12);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](10);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx.cargando)("ngIfElse", noLoad_r5);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("isOpen", ctx.isModalOpen);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_13__.NgClass, _angular_common__WEBPACK_IMPORTED_MODULE_13__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_10__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_10__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonCardContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonCheckbox, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonSelect, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonSelectOption, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonSpinner, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonText, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonModal, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.BooleanValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.SelectValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonBackButton],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ }),

/***/ 39110:
/*!*****************************************************!*\
  !*** ./src/app/services/utils/breadcrum-empresa.ts ***!
  \*****************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   breadcrumEmpresaProvider: () => (/* binding */ breadcrumEmpresaProvider)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _auth_service_auth_service__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @ionic/storage */ 60850);

var _breadcrumEmpresaProvider;




class breadcrumEmpresaProvider {
  constructor(loadingCtrl, alertCtrl, authService, storage) {
    this.loadingCtrl = loadingCtrl;
    this.alertCtrl = alertCtrl;
    this.authService = authService;
    this.storage = storage;
    this.patternNumero = /^[0-9]*$/i;
    this.patternEmail = /^[\w._%+-]+@[\w.-]+\.([a-zA-Z]{2,4})*$/i;
    this.patternRfc = /^([A-ZÑ\x26]{3,4}([0-9]{2})(0[1-9]|1[0-2])(0[1-9]|1[0-9]|2[0-9]|3[0-1]))([A-Z\d]{3})?$/i;
    this.valorActualProgreso = 13;
    this.guardarPaso2 = false;
    this.guardarPaso3 = false;
    this.guardarPaso4 = false;
    this.guardarPaso5 = false;
    this.guardarPaso6 = false;
    this.guardarPaso7 = false;
  }
  /**
   * Validar campos de reactive forms
   * @param errorsForm Propiedad errors de un formcontrol de un fromgroup
   * @returns Texto en html de acuerdo a la validación
   */
  validarCampos(errorsForm) {
    let res;
    let valid = true;
    for (const element in errorsForm) {
      if (Object.prototype.hasOwnProperty.call(errorsForm, element)) {
        if (element == "required") {
          res = '<p class="error-campo">Por favor no dejes este valor en blanco.</p>';
        }
        if (element == "minlength") {
          res = `<p class="error-campo">Escribe por lo menos ${errorsForm[element]['requiredLength']} caracteres.</p>`;
        }
        if (element == "maxlength") {
          res = `<p class="error-campo">Escribe sólo ${errorsForm[element]['requiredLength']} caracteres.</p>`;
        }
        if (element == "pattern") {
          res = '<p class="error-campo">Formato no válido.</p>';
        }
        valid = false;
      }
    }
    return {
      valid,
      res
    };
  }
  guardarForm(_x, _x2, _x3, _x4, _x5) {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (form, key, nip, formData, endpoint, extraData = {}) {
      if (form.invalid) {
        // Si el formulario es invalido
        const controls = form.controls;
        for (const element in controls) {
          if (Object.prototype.hasOwnProperty.call(controls, element)) {
            controls[element].markAsTouched();
          }
        }
        _this.mostrarMensajeAlert("Validación", "Complete los campos correctamente.");
        return false;
      }
      const loading = yield _this.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        yield loading.present();
        let uri = `key=${key}&nip=${nip}`;
        for (const key in formData) {
          if (formData.hasOwnProperty(key) && formData[key] !== undefined) uri += `&${key}=${formData[key]}`;
        }
        for (const key in extraData) {
          if (extraData.hasOwnProperty(key) && extraData[key] !== undefined) uri += `&${key}=${extraData[key]}`;
        }
        const res = yield _this.authService.postData(uri, endpoint);
        console.log("RES::", res);
        yield loading.dismiss();
        if (res.success == false) {
          _this.mostrarMensajeAlert("Error", 'Error #' + res.error + ':' + res.message);
          return false;
        }
        if (res.validate || res.success) {
          if (res.notas) yield _this.storage.set('nota', res.notas);
          _this.mostrarMensajeAlert("Éxito", "Cambios guardados correctamente.");
          return true;
        }
        _this.mostrarMensajeAlert("Error", "Ocurrió un error al guardar la información");
        return false;
      } catch (err) {
        loading.dismiss();
        console.error(`Error ${endpoint}`, err);
        _this.mostrarMensajeAlert("Error", "Ocurrió un error al guardar la información");
        return false;
      }
    }).apply(this, arguments);
  }
  /**
   * Mostrar mensaje de tipo alert
   * @param title Titulo de alert
   * @param subTitle Subtitulo de alert
  */
  mostrarMensajeAlert(title, subTitle) {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const alerta = yield _this2.alertCtrl.create({
        header: title,
        message: subTitle,
        buttons: ['Aceptar']
      });
      alerta.present();
    })();
  }
  /**
   * Pide confirmación antes de omitir un paso con datos capturados
   * @param conCambios true si el usuario capturó algo que no se ha guardado
   * @returns true si se puede omitir
   */
  confirmarOmitir(conCambios) {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (!conCambios) return true;
      const alerta = yield _this3.alertCtrl.create({
        header: '¿Omitir sin guardar?',
        message: 'Se perderán los datos que capturaste en este paso.',
        buttons: [{
          text: 'Cancelar',
          role: 'cancel'
        }, {
          text: 'Omitir',
          role: 'destructive'
        }]
      });
      yield alerta.present();
      const {
        role
      } = yield alerta.onDidDismiss();
      return role === 'destructive';
    })();
  }
  /**
   * Obtener los datos de select para negocio
   * @param uri Uri con los parámetros
   * @param method String del método a llamar
   * @returns @interface
   */
  obtenerCatalogo(uri, method) {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const res = yield _this4.authService.postData(uri, method);
      console.log("RES::", res);
      try {
        if (!res.success) return {
          error: 1,
          mensaje: res.message,
          code: res.code
        };else return {
          error: 0,
          mensaje: res,
          code: res.code
        };
      } catch (error) {
        return {
          error: 1,
          mensaje: error.message || 'Ocurrio un error',
          code: error.code
        };
      }
    })();
  }
}
_breadcrumEmpresaProvider = breadcrumEmpresaProvider;
_breadcrumEmpresaProvider.ɵfac = function breadcrumEmpresaProvider_Factory(t) {
  return new (t || _breadcrumEmpresaProvider)(_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_4__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_4__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵinject"](_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_1__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵinject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_2__.Storage));
};
_breadcrumEmpresaProvider.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjectable"]({
  token: _breadcrumEmpresaProvider,
  factory: _breadcrumEmpresaProvider.ɵfac
});

/***/ }),

/***/ 32950:
/*!********************************************************************!*\
  !*** ./node_modules/@awesome-cordova-plugins/chooser/ngx/index.js ***!
  \********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   Chooser: () => (/* binding */ Chooser)
/* harmony export */ });
/* harmony import */ var tslib__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! tslib */ 24398);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _awesome_cordova_plugins_core__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! @awesome-cordova-plugins/core */ 92456);




var Chooser = /** @class */function (_super) {
  (0,tslib__WEBPACK_IMPORTED_MODULE_1__.__extends)(Chooser, _super);
  function Chooser() {
    return _super !== null && _super.apply(this, arguments) || this;
  }
  Chooser.prototype.getFile = function (options) {
    return (0,_awesome_cordova_plugins_core__WEBPACK_IMPORTED_MODULE_0__.cordova)(this, "getFile", {}, arguments);
  };
  Chooser.ɵfac = /* @__PURE__ */(() => {
    let ɵChooser_BaseFactory;
    return function Chooser_Factory(t) {
      return (ɵChooser_BaseFactory || (ɵChooser_BaseFactory = _angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵɵgetInheritedFactory"](Chooser)))(t || Chooser);
    };
  })();
  Chooser.ɵprov = /* @__PURE__ */_angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵɵdefineInjectable"]({
    token: Chooser,
    factory: Chooser.ɵfac
  });
  Chooser.pluginName = "Chooser";
  Chooser.plugin = "cordova-plugin-chooser";
  Chooser.pluginRef = "chooser";
  Chooser.repo = "https://github.com/MaximBelov/cordova-plugin-chooser";
  Chooser.platforms = ["Android", "iOS"];
  Chooser.install = "ionic cordova plugin add http://github.com/MaximBelov/cordova-plugin-chooser.git";
  Chooser = (0,tslib__WEBPACK_IMPORTED_MODULE_1__.__decorate)([], Chooser);
  return Chooser;
}(_awesome_cordova_plugins_core__WEBPACK_IMPORTED_MODULE_0__.AwesomeCordovaNativePlugin);

(() => {
  (typeof ngDevMode === "undefined" || ngDevMode) && _angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵsetClassMetadata"](Chooser, [{
    type: _angular_core__WEBPACK_IMPORTED_MODULE_2__.Injectable
  }], null, {
    getFile: []
  });
})();

/***/ })

}]);
//# sourceMappingURL=src_app_pages_empresa-breadcrumb_metodo-pago_metodo-pago_module_ts.js.map