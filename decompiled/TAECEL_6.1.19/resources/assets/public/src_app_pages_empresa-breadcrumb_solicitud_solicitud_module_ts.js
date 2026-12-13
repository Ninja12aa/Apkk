"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_empresa-breadcrumb_solicitud_solicitud_module_ts"],{

/***/ 8123:
/*!********************************************************************************!*\
  !*** ./src/app/pages/empresa-breadcrumb/solicitud/solicitud-routing.module.ts ***!
  \********************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   SolicitudPageRoutingModule: () => (/* binding */ SolicitudPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _solicitud_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./solicitud.page */ 55693);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _SolicitudPageRoutingModule;




const routes = [{
  path: '',
  component: _solicitud_page__WEBPACK_IMPORTED_MODULE_0__.SolicitudPage
}];
class SolicitudPageRoutingModule {}
_SolicitudPageRoutingModule = SolicitudPageRoutingModule;
_SolicitudPageRoutingModule.ɵfac = function SolicitudPageRoutingModule_Factory(t) {
  return new (t || _SolicitudPageRoutingModule)();
};
_SolicitudPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _SolicitudPageRoutingModule
});
_SolicitudPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](SolicitudPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 30074:
/*!************************************************************************!*\
  !*** ./src/app/pages/empresa-breadcrumb/solicitud/solicitud.module.ts ***!
  \************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   SolicitudPageModule: () => (/* binding */ SolicitudPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _solicitud_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./solicitud-routing.module */ 8123);
/* harmony import */ var _solicitud_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./solicitud.page */ 55693);
/* harmony import */ var src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/services/utils/breadcrum-empresa */ 39110);
/* harmony import */ var _awesome_cordova_plugins_chooser_ngx__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @awesome-cordova-plugins/chooser/ngx */ 32950);
/* harmony import */ var _maskito_angular__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @maskito/angular */ 58041);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @angular/core */ 37580);
var _SolicitudPageModule;







class SolicitudPageModule {}
_SolicitudPageModule = SolicitudPageModule;
_SolicitudPageModule.ɵfac = function SolicitudPageModule_Factory(t) {
  return new (t || _SolicitudPageModule)();
};
_SolicitudPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineNgModule"]({
  type: _SolicitudPageModule
});
_SolicitudPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineInjector"]({
  providers: [src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__.breadcrumEmpresaProvider, _awesome_cordova_plugins_chooser_ngx__WEBPACK_IMPORTED_MODULE_4__.Chooser],
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _solicitud_routing_module__WEBPACK_IMPORTED_MODULE_1__.SolicitudPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵsetNgModuleScope"](SolicitudPageModule, {
    declarations: [_solicitud_page__WEBPACK_IMPORTED_MODULE_2__.SolicitudPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _solicitud_routing_module__WEBPACK_IMPORTED_MODULE_1__.SolicitudPageRoutingModule, _maskito_angular__WEBPACK_IMPORTED_MODULE_6__.MaskitoDirective]
  });
})();

/***/ }),

/***/ 55693:
/*!**********************************************************************!*\
  !*** ./src/app/pages/empresa-breadcrumb/solicitud/solicitud.page.ts ***!
  \**********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   SolicitudPage: () => (/* binding */ SolicitudPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _capacitor_camera__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @capacitor/camera */ 54982);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! ../../../services/utils/breadcrum-empresa */ 39110);
/* harmony import */ var _services_utils_menu__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! ../../../services/utils/menu */ 13562);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! ../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _awesome_cordova_plugins_chooser_ngx__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @awesome-cordova-plugins/chooser/ngx */ 32950);
/* harmony import */ var src_app_services_google_maps_google_maps_service__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! src/app/services/google-maps/google-maps.service */ 70221);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_14__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _maskito_angular__WEBPACK_IMPORTED_MODULE_15__ = __webpack_require__(/*! @maskito/angular */ 58041);

var _SolicitudPage;















const _c0 = ["calleInput"];
const _c1 = a0 => ({
  "centro": a0
});
function SolicitudPage_ng_container_10_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0, 12);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](1, "ion-card", 13)(2, "ion-card-content", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](3, "ion-spinner", 15);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngClass", _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵpureFunction1"](1, _c1, ctx_r1.cargando));
  }
}
function SolicitudPage_ng_template_11_ng_container_11_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](1, "ion-item", 45);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("nombreComercial").res, _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵsanitizeHtml"]);
  }
}
function SolicitudPage_ng_template_11_ng_container_11_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](1, SolicitudPage_ng_template_11_ng_container_11_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("nombreComercial").valid);
  }
}
function SolicitudPage_ng_template_11_ng_container_19_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](1, "ion-item", 45);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("ein").res, _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵsanitizeHtml"]);
  }
}
function SolicitudPage_ng_template_11_ng_container_19_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](1, SolicitudPage_ng_template_11_ng_container_19_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("ein").valid);
  }
}
function SolicitudPage_ng_template_11_ng_container_28_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](1, "ion-item", 45);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("calle").res, _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵsanitizeHtml"]);
  }
}
function SolicitudPage_ng_template_11_ng_container_28_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](1, SolicitudPage_ng_template_11_ng_container_28_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("calle").valid);
  }
}
function SolicitudPage_ng_template_11_ng_container_34_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](1, "ion-item", 45);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("direccion").res, _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵsanitizeHtml"]);
  }
}
function SolicitudPage_ng_template_11_ng_container_34_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](1, SolicitudPage_ng_template_11_ng_container_34_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("direccion").valid);
  }
}
function SolicitudPage_ng_template_11_ng_container_42_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](1, "ion-item", 45);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("cp").res, _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵsanitizeHtml"]);
  }
}
function SolicitudPage_ng_template_11_ng_container_42_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](1, SolicitudPage_ng_template_11_ng_container_42_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("cp").valid);
  }
}
function SolicitudPage_ng_template_11_ion_select_option_50_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "ion-select-option", 46);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const estadoD_r4 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("value", estadoD_r4.codigo);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtextInterpolate1"](" ", estadoD_r4.nombre, " ");
  }
}
function SolicitudPage_ng_template_11_ng_container_51_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](1, "ion-item", 45);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("estado").res, _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵsanitizeHtml"]);
  }
}
function SolicitudPage_ng_template_11_ng_container_51_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](1, SolicitudPage_ng_template_11_ng_container_51_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("estado").valid);
  }
}
function SolicitudPage_ng_template_11_ng_container_59_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](1, "ion-item", 45);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("municipio").res, _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵsanitizeHtml"]);
  }
}
function SolicitudPage_ng_template_11_ng_container_59_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](1, SolicitudPage_ng_template_11_ng_container_59_ng_container_1_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("municipio").valid);
  }
}
function SolicitudPage_ng_template_11_span_63_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1, " Comprobante de domicilio");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
}
function SolicitudPage_ng_template_11_span_64_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtextInterpolate1"](" ", ctx_r1.nameComprobante, "");
  }
}
function SolicitudPage_ng_template_11_span_70_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1, " Identificaci\u00F3n oficial");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
}
function SolicitudPage_ng_template_11_span_71_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtextInterpolate1"](" ", ctx_r1.nameIdentificacion, "");
  }
}
function SolicitudPage_ng_template_11_span_77_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1, " Tax ID");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
}
function SolicitudPage_ng_template_11_span_78_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtextInterpolate1"](" ", ctx_r1.nameTaxId, "");
  }
}
function SolicitudPage_ng_template_11_span_84_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1, " Certificado de formaci\u00F3n");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
}
function SolicitudPage_ng_template_11_span_85_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtextInterpolate1"](" ", ctx_r1.nameCertificado, "");
  }
}
function SolicitudPage_ng_template_11_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "ion-grid", 16)(1, "ion-row")(2, "ion-col", 17)(3, "form", 18)(4, "ion-item", 19)(5, "ion-label", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](6, "ion-icon", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](7, " Nombre comercial ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](8, "ion-text", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](9, "*");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](10, "ion-input", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](11, SolicitudPage_ng_template_11_ng_container_11_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](12, "ion-item", 19)(13, "ion-label", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](14, "ion-icon", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](15, " EIN ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](16, "ion-text", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](17, "*");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](18, "ion-input", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](19, SolicitudPage_ng_template_11_ng_container_19_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](20, "ion-item", 19)(21, "ion-label", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](22, "ion-icon", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](23, " Direccion ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](24, "ion-text", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](25, "*");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](26, "ion-input", 27, 1);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](28, SolicitudPage_ng_template_11_ng_container_28_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](29, "ion-item", 19)(30, "ion-label", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](31, "ion-icon", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](32, " Direccion 2 ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](33, "ion-input", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](34, SolicitudPage_ng_template_11_ng_container_34_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](35, "ion-item", 19)(36, "ion-label", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](37, "ion-icon", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](38, " C\u00F3digo Postal ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](39, "ion-text", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](40, "*");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](41, "ion-input", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](42, SolicitudPage_ng_template_11_ng_container_42_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](43, "ion-item", 19)(44, "ion-label", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](45, "ion-icon", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](46, " Estado ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](47, "ion-text", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](48, "*");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](49, "ion-select", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](50, SolicitudPage_ng_template_11_ion_select_option_50_Template, 2, 2, "ion-select-option", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](51, SolicitudPage_ng_template_11_ng_container_51_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](52, "ion-item", 19)(53, "ion-label", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](54, "ion-icon", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](55, " Ciudad ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](56, "ion-text", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](57, "*");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](58, "ion-input", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](59, SolicitudPage_ng_template_11_ng_container_59_Template, 2, 1, "ng-container", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](60, "ion-item", 19)(61, "ion-label", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function SolicitudPage_ng_template_11_Template_ion_label_click_61_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx_r1.selectFile("comprobante"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](62, "ion-icon", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](63, SolicitudPage_ng_template_11_span_63_Template, 2, 0, "span", 24)(64, SolicitudPage_ng_template_11_span_64_Template, 2, 1, "span", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](65, "ion-button", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function SolicitudPage_ng_template_11_Template_ion_button_click_65_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx_r1.showHelpImage("comprobante"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](66, "ion-icon", 38);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](67, "ion-item", 19)(68, "ion-label", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function SolicitudPage_ng_template_11_Template_ion_label_click_68_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx_r1.selectFile("identificacion"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](69, "ion-icon", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](70, SolicitudPage_ng_template_11_span_70_Template, 2, 0, "span", 24)(71, SolicitudPage_ng_template_11_span_71_Template, 2, 1, "span", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](72, "ion-button", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function SolicitudPage_ng_template_11_Template_ion_button_click_72_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx_r1.showHelpImage("identificacion"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](73, "ion-icon", 38);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](74, "ion-item", 19)(75, "ion-label", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function SolicitudPage_ng_template_11_Template_ion_label_click_75_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx_r1.selectFile("taxId"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](76, "ion-icon", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](77, SolicitudPage_ng_template_11_span_77_Template, 2, 0, "span", 24)(78, SolicitudPage_ng_template_11_span_78_Template, 2, 1, "span", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](79, "ion-button", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function SolicitudPage_ng_template_11_Template_ion_button_click_79_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx_r1.showHelpImage("tax"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](80, "ion-icon", 38);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](81, "ion-item", 19)(82, "ion-label", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function SolicitudPage_ng_template_11_Template_ion_label_click_82_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx_r1.selectFile("certificado"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](83, "ion-icon", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](84, SolicitudPage_ng_template_11_span_84_Template, 2, 0, "span", 24)(85, SolicitudPage_ng_template_11_span_85_Template, 2, 1, "span", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](86, "ion-button", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function SolicitudPage_ng_template_11_Template_ion_button_click_86_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx_r1.showHelpImage("certificado"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](87, "ion-icon", 38);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()()()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](88, "ion-grid", 39)(89, "ion-row", 40)(90, "ion-col", 41)(91, "ion-button", 42);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function SolicitudPage_ng_template_11_Template_ion_button_click_91_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx_r1.guardarForm());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](92, " Continuar ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](93, "ion-icon", 43);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](94, "ion-button", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function SolicitudPage_ng_template_11_Template_ion_button_click_94_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx_r1.omitirPaso());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](95, "Omitir paso");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](96, "br")(97, "br")(98, "br");
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("formGroup", ctx_r1.formDatos);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](8);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx_r1.formDatos && ctx_r1.formDatos.get("nombreComercial").errors && ctx_r1.formDatos.get("nombreComercial").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("maskito", ctx_r1.einMask)("maskitoElement", ctx_r1.predicateMask);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx_r1.formDatos && ctx_r1.formDatos.get("ein").errors && ctx_r1.formDatos.get("ein").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](9);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx_r1.formDatos && ctx_r1.formDatos.get("calle").errors && ctx_r1.formDatos.get("calle").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx_r1.formDatos && ctx_r1.formDatos.get("direccion").errors && ctx_r1.formDatos.get("direccion").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](8);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx_r1.formDatos && ctx_r1.formDatos.get("cp").errors && ctx_r1.formDatos.get("cp").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](8);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngForOf", ctx_r1.listaEstado);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx_r1.formDatos && ctx_r1.formDatos.get("estado").errors && ctx_r1.formDatos.get("estado").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](8);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx_r1.formDatos && ctx_r1.formDatos.get("municipio").errors && ctx_r1.formDatos.get("municipio").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", !ctx_r1.isLoadComprobante);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx_r1.isLoadComprobante);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", !ctx_r1.isLoadIdentificacion);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx_r1.isLoadIdentificacion);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", !ctx_r1.isLoadTaxId);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx_r1.isLoadTaxId);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", !ctx_r1.isLoadCertificado);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx_r1.isLoadCertificado);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("disabled", ctx_r1.guardando);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("disabled", ctx_r1.guardando);
  }
}
function SolicitudPage_ng_template_14_Template(rf, ctx) {
  if (rf & 1) {
    const _r5 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar")(2, "ion-title");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](3, "Ayuda");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](4, "ion-buttons", 3)(5, "ion-button", 47);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function SolicitudPage_ng_template_14_Template_ion_button_click_5_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r5);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx_r1.setOpen(false));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](6, "Cerrar");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](7, "ion-content", 48);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](8, "img", 49);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](8);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("src", ctx_r1.helpImageUrl, _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵsanitizeUrl"]);
  }
}
class SolicitudPage {
  constructor(breadcrumEmpresa, menuProvider, authService, navCtrl, storage, commonUtils, alertCtrl, loadingCtrl, chooser, googleMaps) {
    this.breadcrumEmpresa = breadcrumEmpresa;
    this.menuProvider = menuProvider;
    this.authService = authService;
    this.navCtrl = navCtrl;
    this.storage = storage;
    this.commonUtils = commonUtils;
    this.alertCtrl = alertCtrl;
    this.loadingCtrl = loadingCtrl;
    this.chooser = chooser;
    this.googleMaps = googleMaps;
    this.einMask = {
      mask: [/\d/, /\d/, '-', /\d/, /\d/, /\d/, /\d/, /\d/, /\d/, /\d/]
    };
    this.predicateMask = element => element.getInputElement();
    this.cargando = false;
    this.listaPais = [];
    this.listaEstado = [];
    this.listaMunicipio = [];
    this.isLoadComprobante = false;
    this.isLoadIdentificacion = false;
    this.isLoadCertificado = false;
    this.isLoadTaxId = false;
    this.isModalOpen = false;
    this.guardando = false;
  }
  ngOnInit() {
    this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_2__.environment.APPLICATION;
    this.cargando = true;
    this.loadForm();
    this.cargando = false;
    this.obtenerInfo();
  }
  ngAfterViewInit() {
    var _this = this;
    console.log("ngAfterViewInit");
    setTimeout(/*#__PURE__*/(0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      yield _this.initAutocomplete();
    }), 0);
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
      const calleField = yield _this2.calleInput.getInputElement();
      _this2.autocomplete = new google.maps.places.Autocomplete(calleField, {
        componentRestrictions: {
          country: 'us'
        },
        fields: ['address_components', 'geometry'],
        types: ['address']
      });
      _this2.autocomplete.addListener('place_changed', () => _this2.fillInAddress());
    })();
  }
  fillInAddress() {
    const place = this.autocomplete.getPlace();
    let calle = '';
    let cp = '';
    let municipio = '';
    let estado = '';
    for (const component of place.address_components) {
      const componentType = component.types[0];
      switch (componentType) {
        case "street_number":
          calle = `${component.long_name} ${calle}`;
          break;
        case 'route':
          calle += component.long_name;
          break;
        case "locality":
          municipio = component.long_name;
          break;
        case 'administrative_area_level_1':
          estado = component.short_name;
          break;
        case 'postal_code':
          cp = component.long_name;
          break;
        case "postal_code_suffix":
          cp = `${cp}-${component.long_name}`;
          break;
      }
    }
    estado = estado.replace(/\./g, '');
    const abreviatura = estado.toUpperCase();
    this.formDatos.patchValue({
      'calle': calle,
      'estado': abreviatura,
      'municipio': municipio,
      'cp': cp
    });
    // this.cambioEstado();
  }
  loadForm() {
    const regexEIN = /^[0-9]{2}-[0-9]{7}$/;
    const regexZipCode = /^\d{5}(?:[-\s]\d{4})?$/;
    this.formDatos = new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormGroup({
      'nombreComercial': new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.minLength(4), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.maxLength(50), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.required]),
      'ein': new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.minLength(10), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.maxLength(10), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.pattern(regexEIN)]),
      'calle': new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.minLength(3), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.maxLength(50), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.required]),
      'direccion': new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.minLength(3), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.maxLength(50)]),
      'cp': new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.pattern(regexZipCode), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.required]),
      //'pais': new FormControl('', [Validators.required]),
      'estado': new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.required]),
      'municipio': new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.required])
    });
  }
  siguiente() {
    this.navCtrl.navigateRoot('/metodo-pago');
  }
  omitirPaso() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const conCambios = _this3.formDatos.dirty || _this3.isLoadComprobante || _this3.isLoadIdentificacion || _this3.isLoadCertificado || _this3.isLoadTaxId;
      if (yield _this3.breadcrumEmpresa.confirmarOmitir(conCambios)) _this3.siguiente();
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
  //obtiene estados del pais seleccionado
  cambioPais() {
    if (this.formDatos.get('pais').value != "") {
      // console.log("Pais:",this.formDatos.get('pais').value);
      // this.listaEstado = [];
      // this.formDatos.get('estado').setValue('');
      // this.obtenerCatalogo(1, this.formDatos.get('pais').value, "0");
    }
  }
  //envia informacion del formulario a API si es valida la informacion
  guardarForm() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this4.guardando) return;
      // 1) Validar campos
      if (_this4.formDatos.invalid) {
        _this4.formDatos.markAllAsTouched();
        _this4.breadcrumEmpresa.mostrarMensajeAlert('Aviso', 'Por favor, llena todos los campos correctamente');
        return;
      }
      _this4.guardando = true;
      try {
        // 2) Validar documentos
        const documentos = [{
          base: _this4.baseComprobante,
          ext: _this4.extComprobante,
          tipo: 'notas',
          nombre: _this4.nameComprobante,
          condicion: _this4.isLoadComprobante
        }, {
          base: _this4.baseIdentificacion,
          ext: _this4.extIdentificacion,
          tipo: 'notas',
          nombre: _this4.nameIdentificacion,
          condicion: _this4.isLoadIdentificacion
        }, {
          base: _this4.baseCertificado,
          ext: _this4.extCertificado,
          tipo: 'notas',
          nombre: _this4.nameCertificado,
          condicion: _this4.isLoadCertificado
        }, {
          base: _this4.baseTaxId,
          ext: _this4.extTaxId,
          tipo: 'notas',
          nombre: _this4.nameTaxId,
          condicion: _this4.isLoadTaxId
        }];
        let resImg, resCert, resTax, resCom, resIdent;
        if (documentos.some(doc => doc.condicion)) {
          const loading = yield _this4.loadingCtrl.create({
            message: 'Subiendo archivos...'
          });
          yield loading.present();
          try {
            for (let doc of documentos) {
              if (!doc.condicion) continue;
              let res = yield _this4.commonUtils.uploadFile(doc.base, doc.ext, doc.tipo, doc.nombre);
              if (!res) return;
              switch (doc.nombre) {
                case _this4.nameComprobante:
                  resCom = res;
                  break;
                case _this4.nameIdentificacion:
                  resIdent = res;
                  break;
                case 'logo':
                  resImg = res;
                  break;
                case _this4.nameCertificado:
                  resCert = res;
                  break;
                case _this4.nameTaxId:
                  resTax = res;
                  break;
              }
            }
          } finally {
            loading.dismiss();
          }
        }
        const form = _this4.formDatos.value;
        // 3) Enviar información
        const formData = {
          nomComercial: form.nombreComercial,
          calle: form.calle,
          codigo_postal: form.cp,
          // pais: form.pais,
          pais: 'USA',
          estado: form.estado,
          municipio: form.municipio
        };
        const extraData = {
          logotipo: resImg,
          colonia: form.direccion,
          ein: form.ein,
          docDomicilio: resCom,
          docIdOficial: resIdent,
          docTax: resTax,
          docCertificado: resCert
        };
        const res = yield _this4.breadcrumEmpresa.guardarForm(_this4.formDatos, _this4.key, _this4.nip, formData, 'registroNegocio', extraData);
        if (res) _this4.siguiente();
      } finally {
        _this4.guardando = false;
      }
    })();
  }
  selectFile(file) {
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
        handler: () => _this5.getFile(option.action, file)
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
  getFile(type, file) {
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
          _this6.setFileData(fileUri, file);
        } else {
          // Seleccionar imagen
          const permisos = yield _this6.checkPermissions(type);
          if (!permisos) {
            _this6.breadcrumEmpresa.mostrarMensajeAlert('Permisos', 'Es necesario aceptar los permisos para poder acceder.');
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
            _this6.breadcrumEmpresa.mostrarMensajeAlert('Error', 'No se obtuvo imagen');
            return;
          }
          console.log("Obteniendo imagen...", image);
          const dataImg = {
            displayName: `Imagen_${file}`,
            dataURI: image.dataUrl,
            extension: image.format
          };
          _this6.setFileData(dataImg, file);
        }
      } catch (error) {
        console.error("Error getFile", error);
        if (/cancel/i.test((error === null || error === void 0 ? void 0 : error.message) || String(error))) return;
        _this6.breadcrumEmpresa.mostrarMensajeAlert('Error', 'No se obtuvo el archivo, intenta de nuevo.');
      }
    })();
  }
  setFileData(data, file) {
    switch (file) {
      case 'comprobante':
        this.nameComprobante = data.displayName;
        this.baseComprobante = data.dataURI;
        this.extComprobante = data.extension;
        this.isLoadComprobante = true;
        break;
      case 'identificacion':
        this.nameIdentificacion = data.displayName;
        this.baseIdentificacion = data.dataURI;
        this.extIdentificacion = data.extension;
        this.isLoadIdentificacion = true;
        break;
      case 'certificado':
        this.nameCertificado = data.displayName;
        this.baseCertificado = data.dataURI;
        this.extCertificado = data.extension;
        this.isLoadCertificado = true;
        break;
      case 'taxId':
        this.nameTaxId = data.displayName;
        this.baseTaxId = data.dataURI;
        this.extTaxId = data.extension;
        this.isLoadTaxId = true;
        break;
    }
  }
  //revisa permisos camara/galeria
  checkPermissions(type) {
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log("checkPermissions: ", type);
      try {
        const permission = yield _capacitor_camera__WEBPACK_IMPORTED_MODULE_1__.Camera.checkPermissions();
        const namePermission = type === 'camera' ? permission.camera : permission.photos;
        if (namePermission != 'granted') {
          const check = yield _capacitor_camera__WEBPACK_IMPORTED_MODULE_1__.Camera.requestPermissions();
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
  // obtiene informacion previamente almecenada
  obtenerInfo() {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        [_this7.key, _this7.nip] = yield Promise.all([_this7.storage.get('key'), _this7.storage.get('nipc')]);
        // const res:any = await this.authService.postData(`key=${this.key}&nip=${this.nip}`, 'getPaises');
        // if (res.success == false) {
        //   this.breadcrumEmpresa.mostrarMensajeAlert("Aviso", `Error ${res.error}: ${res.message}`)
        //   this.navCtrl.navigateRoot('/inicio', { animated: true, animationDirection: 'forward' });
        //   return;
        // }
        // this.listaPais = res.data.paises;
        const getWizard = yield _this7.authService.postData(`key=${_this7.key}&nip=${_this7.nip}`, 'obtenerDatosWizard');
        console.log("getWizard:", getWizard);
        if (getWizard.validate == false || getWizard.success == false) {
          _this7.breadcrumEmpresa.mostrarMensajeAlert("Error", getWizard.error + ':' + getWizard.message);
        } else {
          if (getWizard.GetDatosNegocio) {
            _this7.formDatos.get('nombreComercial').setValue(getWizard.GetDatosNegocio.nomComercial);
            _this7.formDatos.get('calle').setValue(getWizard.GetDatosNegocio.calle);
            _this7.formDatos.get('cp').setValue(getWizard.GetDatosNegocio.codigo_postal);
            // this.formDatos.get('pais').setValue(getWizard.GetDatosNegocio.pais);
            // if (this.formDatos.get('pais').value != "") {
            //     this.obtenerCatalogo(1, this.formDatos.get('pais').value, "0");
            // }
            //cargamos por default el pais correspondiente por app
            const codigo = _this7.application != 'pagolatino' ? 'MEX' : 'USA';
            _this7.obtenerCatalogo(1, codigo, "0");
            _this7.formDatos.get('estado').setValue(getWizard.GetDatosNegocio.estado);
            // if (this.formDatos.get('estado').value != "") this.obtenerCatalogo(2, this.formDatos.get('estado').value);
            _this7.formDatos.get('municipio').setValue(getWizard.GetDatosNegocio.municipio);
            _this7.formDatos.get('ein').setValue(getWizard.GetDatosNegocio.rfc);
          }
        }
      } catch (error) {
        console.error("Error:", error);
      }
    })();
  }
  //obtiene lista de tipo de comercio
  obtenerCatalogo(_x) {
    var _this8 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (numeroCatalogo, valor = "", valorPais = "") {
      try {
        var _res$mensaje;
        const params = {
          key: _this8.key,
          nip: _this8.nip,
          numeroCatalogo,
          valor,
          ...(valorPais && {
            valorPais
          })
        };
        const uri = _this8.commonUtils.buildQueryParams(params);
        const res = yield _this8.breadcrumEmpresa.obtenerCatalogo(uri, 'obtenerCatalogo');
        console.log("tipo:", numeroCatalogo + '-' + valor + '-' + valorPais + '-');
        console.log("res obtener catalogo:", res);
        if (!res.mensaje) throw new Error("Ocurrio un error al obtener la información");
        if (res.error == 1) throw new Error(res.mensaje);
        const data = ((_res$mensaje = res.mensaje) === null || _res$mensaje === void 0 ? void 0 : _res$mensaje.data) || [];
        if (numeroCatalogo == 1) _this8.listaEstado = data;else if (numeroCatalogo == 2) _this8.listaMunicipio = data;
      } catch (error) {
        console.error("Error obtenerCatalogo", error);
        const mensaje = error.message || "Error inesperado, inténtelo más tarde.";
        const noErr = error.error || 0;
        _this8.breadcrumEmpresa.mostrarMensajeAlert("Error", `Error ${noErr}: ${mensaje}`);
      }
    }).apply(this, arguments);
  }
  showHelpImage(type) {
    if (type === 'comprobante') {
      this.helpImageUrl = 'https://app.pagolatino.com/assets/img/reporte/domicilios.png';
    } else if (type === 'identificacion') {
      this.helpImageUrl = 'https://app.pagolatino.com/assets/img/reporte/licencias.jpg';
    } else if (type === 'tax') {
      this.helpImageUrl = 'https://app.pagolatino.com/assets/img/reporte/tax-id.png';
    } else if (type === 'certificado') {
      this.helpImageUrl = 'https://app.pagolatino.com/assets/img/reporte/certificado.png';
    }
    this.setOpen(true);
  }
  setOpen(isOpen) {
    this.isModalOpen = isOpen;
  }
}
_SolicitudPage = SolicitudPage;
_SolicitudPage.ɵfac = function SolicitudPage_Factory(t) {
  return new (t || _SolicitudPage)(_angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__.breadcrumEmpresaProvider), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_services_utils_menu__WEBPACK_IMPORTED_MODULE_4__.MenuProvider), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_5__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_12__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_6__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_7__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_13__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_13__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_awesome_cordova_plugins_chooser_ngx__WEBPACK_IMPORTED_MODULE_8__.Chooser), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](src_app_services_google_maps_google_maps_service__WEBPACK_IMPORTED_MODULE_9__.GoogleMapsService));
};
_SolicitudPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdefineComponent"]({
  type: _SolicitudPage,
  selectors: [["app-solicitud"]],
  viewQuery: function SolicitudPage_Query(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵviewQuery"](_c0, 5);
    }
    if (rf & 2) {
      let _t;
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵloadQuery"]()) && (ctx.calleInput = _t.first);
    }
  },
  decls: 15,
  vars: 3,
  consts: [["noLoad", ""], ["calleInput", ""], ["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "", "text", "", 3, "click"], [1, "ion-text-md-center"], ["slot", "end", 1, "notification"], ["icon-only", "", "aria-label", "Men\u00FA", 3, "click"], ["name", "menu"], [1, "pt-home"], ["class", "ion-text-center margin-sm", 4, "ngIf", "ngIfElse"], [3, "didDismiss", "isOpen"], [1, "ion-text-center", "margin-sm"], [1, "ion-text-center"], [1, "u-h-auto", 3, "ngClass"], ["name", "bubbles"], [1, "margin-sm"], ["size", "12"], [3, "formGroup"], [1, "input"], ["position", "floating", 1, "position-label-inside"], ["name", "business-outline", 1, "me-2"], ["color", "danger"], ["aria-label", "Nombre comercial", "type", "text", "formControlName", "nombreComercial", "minlength", "3", "maxlength", "50"], [4, "ngIf"], ["aria-label", "EIN", "type", "text", "formControlName", "ein", "placeholder", "12-1234567", "minlength", "10", "maxlength", "10", 3, "maskito", "maskitoElement"], ["name", "locate", 1, "me-2"], ["aria-label", "Direccion", "type", "text", "formControlName", "calle", "minlength", "3", "maxlength", "50"], ["aria-label", "Direccion 2", "type", "text", "formControlName", "direccion", "minlength", "3", "maxlength", "50"], ["name", "pin", 1, "me-2"], ["aria-label", "C\u00F3digo Postal", "type", "text", "formControlName", "cp", "maxlength", "5"], ["name", "map", 1, "me-2"], ["text-center", "", "formControlName", "estado", 1, "w100"], [3, "value", 4, "ngFor", "ngForOf"], ["aria-label", "Ciudad", "type", "text", "formControlName", "municipio", "minlength", "3", "maxlength", "50"], ["role", "button", "tabindex", "0", "position", "floating", 1, "position-label-inside", 3, "click"], ["name", "cloud-upload-outline"], ["fill", "clear", "slot", "end", "aria-label", "Informaci\u00F3n", 3, "click"], ["slot", "icon-only", "name", "information-circle-outline"], [1, "margin-sm", "ion-text-center"], [1, "pt-2"], ["size", "12", 1, "u-p-0"], ["expand", "block", 3, "click", "disabled"], ["slot", "end", "name", "chevron-forward-outline"], ["expand", "block", "fill", "clear", 3, "click", "disabled"], [1, "nobg", "nomp", 3, "innerHTML"], [3, "value"], [3, "click"], [1, "ion-padding"], ["alt", "Imagen de ayuda", 1, "u-w-full-h-auto", 3, "src"]],
  template: function SolicitudPage_Template(rf, ctx) {
    if (rf & 1) {
      const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵgetCurrentView"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 2)(2, "ion-buttons", 3)(3, "ion-back-button", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function SolicitudPage_Template_ion_back_button_click_3_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.navCtrl.back());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](4, "ion-title", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](5, "Datos de negocio");
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](6, "ion-buttons", 6)(7, "ion-button", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function SolicitudPage_Template_ion_button_click_7_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.showMenu());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](8, "ion-icon", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](9, "ion-content", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](10, SolicitudPage_ng_container_10_Template, 4, 3, "ng-container", 10)(11, SolicitudPage_ng_template_11_Template, 99, 21, "ng-template", null, 0, _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplateRefExtractor"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](13, "ion-modal", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("didDismiss", function SolicitudPage_Template_ion_modal_didDismiss_13_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.setOpen(false));
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](14, SolicitudPage_ng_template_14_Template, 9, 1, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
    }
    if (rf & 2) {
      const noLoad_r6 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵreference"](12);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](10);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx.cargando)("ngIfElse", noLoad_r6);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("isOpen", ctx.isModalOpen);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_14__.NgClass, _angular_common__WEBPACK_IMPORTED_MODULE_14__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_14__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_11__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_11__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.MinLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.MaxLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonCardContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonSelect, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonSelectOption, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonSpinner, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonText, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonModal, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.SelectValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonBackButton, _maskito_angular__WEBPACK_IMPORTED_MODULE_15__.MaskitoDirective],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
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
//# sourceMappingURL=src_app_pages_empresa-breadcrumb_solicitud_solicitud_module_ts.js.map