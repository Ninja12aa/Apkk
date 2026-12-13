"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_user_misdatos-fiscales_detalle-fiscal_detalle-fiscal_module_ts"],{

/***/ 66529:
/*!**********************************************************************************************!*\
  !*** ./src/app/pages/user/misdatos-fiscales/detalle-fiscal/detalle-fiscal-routing.module.ts ***!
  \**********************************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DetalleFiscalPageRoutingModule: () => (/* binding */ DetalleFiscalPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _detalle_fiscal_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./detalle-fiscal.page */ 17827);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _DetalleFiscalPageRoutingModule;




const routes = [{
  path: '',
  component: _detalle_fiscal_page__WEBPACK_IMPORTED_MODULE_0__.DetalleFiscalPage
}];
class DetalleFiscalPageRoutingModule {}
_DetalleFiscalPageRoutingModule = DetalleFiscalPageRoutingModule;
_DetalleFiscalPageRoutingModule.ɵfac = function DetalleFiscalPageRoutingModule_Factory(t) {
  return new (t || _DetalleFiscalPageRoutingModule)();
};
_DetalleFiscalPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _DetalleFiscalPageRoutingModule
});
_DetalleFiscalPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](DetalleFiscalPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 43192:
/*!**************************************************************************************!*\
  !*** ./src/app/pages/user/misdatos-fiscales/detalle-fiscal/detalle-fiscal.module.ts ***!
  \**************************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DetalleFiscalPageModule: () => (/* binding */ DetalleFiscalPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../../shared/shared.module */ 93887);
/* harmony import */ var _detalle_fiscal_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./detalle-fiscal-routing.module */ 66529);
/* harmony import */ var _detalle_fiscal_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./detalle-fiscal.page */ 17827);
/* harmony import */ var src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/services/utils/breadcrum-empresa */ 39110);
/* harmony import */ var _awesome_cordova_plugins_chooser_ngx__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @awesome-cordova-plugins/chooser/ngx */ 32950);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @angular/core */ 37580);
var _DetalleFiscalPageModule;






class DetalleFiscalPageModule {}
_DetalleFiscalPageModule = DetalleFiscalPageModule;
_DetalleFiscalPageModule.ɵfac = function DetalleFiscalPageModule_Factory(t) {
  return new (t || _DetalleFiscalPageModule)();
};
_DetalleFiscalPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineNgModule"]({
  type: _DetalleFiscalPageModule
});
_DetalleFiscalPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineInjector"]({
  providers: [src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__.breadcrumEmpresaProvider, _awesome_cordova_plugins_chooser_ngx__WEBPACK_IMPORTED_MODULE_4__.Chooser],
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _detalle_fiscal_routing_module__WEBPACK_IMPORTED_MODULE_1__.DetalleFiscalPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵsetNgModuleScope"](DetalleFiscalPageModule, {
    declarations: [_detalle_fiscal_page__WEBPACK_IMPORTED_MODULE_2__.DetalleFiscalPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _detalle_fiscal_routing_module__WEBPACK_IMPORTED_MODULE_1__.DetalleFiscalPageRoutingModule]
  });
})();

/***/ }),

/***/ 17827:
/*!************************************************************************************!*\
  !*** ./src/app/pages/user/misdatos-fiscales/detalle-fiscal/detalle-fiscal.page.ts ***!
  \************************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DetalleFiscalPage: () => (/* binding */ DetalleFiscalPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var rxjs__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! rxjs */ 10819);
/* harmony import */ var rxjs_operators__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! rxjs/operators */ 33900);
/* harmony import */ var _environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../../../../../environments/environment */ 45312);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var pdf_qr__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! pdf-qr */ 4609);
/* harmony import */ var pdf_qr__WEBPACK_IMPORTED_MODULE_2___default = /*#__PURE__*/__webpack_require__.n(pdf_qr__WEBPACK_IMPORTED_MODULE_2__);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/services/utils/breadcrum-empresa */ 39110);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! ../../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_14__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _awesome_cordova_plugins_chooser_ngx__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @awesome-cordova-plugins/chooser/ngx */ 32950);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_15__ = __webpack_require__(/*! @angular/common */ 60316);

var _DetalleFiscalPage;















function DetalleFiscalPage_span_10_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Subir CIF");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_span_11_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate1"]("Archivo cargado: ", ctx_r0.nameFile, "");
  }
}
function DetalleFiscalPage_p_12_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "p", 10);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Favor de subir su archivo para continuar con el registro de datos fiscales. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_form_13_ion_item_6_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Por favor no dejes este valor en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_form_13_ion_item_6_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Minimo de 4 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_form_13_ion_item_6_div_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " M\u00E1ximo de 70 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_form_13_ion_item_6_div_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Solo ingrese letras ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_form_13_ion_item_6_div_5_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Sin espacios en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_form_13_ion_item_6_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-item", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, DetalleFiscalPage_form_13_ion_item_6_div_1_Template, 2, 0, "div", 36)(2, DetalleFiscalPage_form_13_ion_item_6_div_2_Template, 2, 0, "div", 36)(3, DetalleFiscalPage_form_13_ion_item_6_div_3_Template, 2, 0, "div", 36)(4, DetalleFiscalPage_form_13_ion_item_6_div_4_Template, 2, 0, "div", 36)(5, DetalleFiscalPage_form_13_ion_item_6_div_5_Template, 2, 0, "div", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("nombre").hasError("required") && ctx_r0.cambiarform.get("nombre").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("nombre").hasError("minlength") && ctx_r0.cambiarform.get("nombre").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("nombre").hasError("maxlength") && ctx_r0.cambiarform.get("nombre").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("nombre").hasError("pattern") && ctx_r0.cambiarform.get("nombre").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("nombre").hasError("pattern") && ctx_r0.cambiarform.get("nombre").touched);
  }
}
function DetalleFiscalPage_form_13_ion_item_12_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Por favor no dejes este valor en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_form_13_ion_item_12_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Minimo de 11 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_form_13_ion_item_12_div_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " M\u00E1ximo de 14 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_form_13_ion_item_12_div_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Solo ingrese letras ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_form_13_ion_item_12_div_5_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Sin espacios en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_form_13_ion_item_12_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-item", 38);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, DetalleFiscalPage_form_13_ion_item_12_div_1_Template, 2, 0, "div", 36)(2, DetalleFiscalPage_form_13_ion_item_12_div_2_Template, 2, 0, "div", 36)(3, DetalleFiscalPage_form_13_ion_item_12_div_3_Template, 2, 0, "div", 36)(4, DetalleFiscalPage_form_13_ion_item_12_div_4_Template, 2, 0, "div", 36)(5, DetalleFiscalPage_form_13_ion_item_12_div_5_Template, 2, 0, "div", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("rfc").hasError("required") && ctx_r0.cambiarform.get("rfc").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("rfc").hasError("minlength") && ctx_r0.cambiarform.get("rfc").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("rfc").hasError("maxlength") && ctx_r0.cambiarform.get("rfc").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("rfc").hasError("pattern") && ctx_r0.cambiarform.get("rfc").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("rfc").hasError("pattern") && ctx_r0.cambiarform.get("rfc").touched);
  }
}
function DetalleFiscalPage_form_13_ion_item_18_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Sin espacios en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_form_13_ion_item_18_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, DetalleFiscalPage_form_13_ion_item_18_div_1_Template, 2, 0, "div", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("nomComercial").hasError("pattern"));
  }
}
function DetalleFiscalPage_form_13_ion_select_option_24_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-select-option", 40);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const regi_r3 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵpropertyInterpolate"]("value", regi_r3.id_regimen);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate1"](" ", regi_r3.nombre, " ");
  }
}
function DetalleFiscalPage_form_13_ion_item_25_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Sin espacios en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_form_13_ion_item_25_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, DetalleFiscalPage_form_13_ion_item_25_div_1_Template, 2, 0, "div", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("tipoRegimen").hasError("pattern"));
  }
}
function DetalleFiscalPage_form_13_ion_item_31_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Escriba una direcci\u00F3n ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_form_13_ion_item_31_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, DetalleFiscalPage_form_13_ion_item_31_div_1_Template, 2, 0, "div", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("calle").hasError("pattern"));
  }
}
function DetalleFiscalPage_form_13_ion_item_39_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Escriba un N\u00FAmero ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_form_13_ion_item_39_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, DetalleFiscalPage_form_13_ion_item_39_div_1_Template, 2, 0, "div", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("noExterior").hasError("pattern"));
  }
}
function DetalleFiscalPage_form_13_ion_item_46_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Escriba un N\u00FAmero ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_form_13_ion_item_46_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, DetalleFiscalPage_form_13_ion_item_46_div_1_Template, 2, 0, "div", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("noInterior").hasError("pattern"));
  }
}
function DetalleFiscalPage_form_13_ion_select_option_54_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-select-option", 40);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const estad_r4 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵpropertyInterpolate"]("value", estad_r4.codigo);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate1"](" ", estad_r4.nombre, " ");
  }
}
function DetalleFiscalPage_form_13_ion_item_55_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Seleccione una Opci\u00F3n ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_form_13_ion_item_55_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, DetalleFiscalPage_form_13_ion_item_55_div_1_Template, 2, 0, "div", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("estado").hasError("pattern"));
  }
}
function DetalleFiscalPage_form_13_ion_select_option_63_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-select-option", 40);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const muni_r5 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵpropertyInterpolate"]("value", muni_r5.codigo);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate1"]("", muni_r5.nombre, " ");
  }
}
function DetalleFiscalPage_form_13_ion_item_64_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Seleccione una Opci\u00F3n ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_form_13_ion_item_64_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, DetalleFiscalPage_form_13_ion_item_64_div_1_Template, 2, 0, "div", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("municipio").hasError("pattern"));
  }
}
function DetalleFiscalPage_form_13_ion_item_70_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Escibra un N\u00FAmero ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_form_13_ion_item_70_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, DetalleFiscalPage_form_13_ion_item_70_div_1_Template, 2, 0, "div", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("cp").hasError("pattern"));
  }
}
function DetalleFiscalPage_form_13_ion_item_76_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Escriba una direccion ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function DetalleFiscalPage_form_13_ion_item_76_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-item", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, DetalleFiscalPage_form_13_ion_item_76_div_1_Template, 2, 0, "div", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("colonia").hasError("pattern"));
  }
}
function DetalleFiscalPage_form_13_ion_grid_77_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-grid")(1, "ion-row")(2, "ion-col", 25)(3, "ion-item", 18)(4, "ion-label", 41);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](5, "ion-icon", 42);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](6, " Estatus: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](7, "ion-col", 25)(8, "ion-item", 18)(9, "ion-select", 43)(10, "ion-select-option", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](11, "Activo");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](12, "ion-select-option", 45);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](13, "Bloqueado");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()()()()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](9);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵpropertyInterpolate"]("placeholder", ctx_r0.status);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r0.readonly)("value", ctx_r0.status);
  }
}
function DetalleFiscalPage_form_13_Template(rf, ctx) {
  if (rf & 1) {
    const _r2 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "form", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("ngSubmit", function DetalleFiscalPage_form_13_Template_form_ngSubmit_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵrestoreView"](_r2);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵresetView"](ctx_r0.cambiarInfo());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](1, "ion-item", 12)(2, "ion-label", 5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](3, "ion-icon", 13);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](4, " Razon Social: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](5, "ion-textarea", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](6, DetalleFiscalPage_form_13_ion_item_6_Template, 6, 5, "ion-item", 15);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](7, "ion-item", 12)(8, "ion-label", 5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](9, "ion-icon", 13);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](10, " RFC: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](11, "ion-input", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](12, DetalleFiscalPage_form_13_ion_item_12_Template, 6, 5, "ion-item", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](13, "ion-item", 18)(14, "ion-label", 5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](15, "ion-icon", 13);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](16, " Nombre Comercial: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](17, "ion-textarea", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](18, DetalleFiscalPage_form_13_ion_item_18_Template, 2, 1, "ion-item", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](19, "ion-item", 12)(20, "ion-label", 5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](21, "ion-icon", 13);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](22, " Regimen Fiscal: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](23, "ion-select", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](24, DetalleFiscalPage_form_13_ion_select_option_24_Template, 2, 2, "ion-select-option", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](25, DetalleFiscalPage_form_13_ion_item_25_Template, 2, 1, "ion-item", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](26, "ion-item", 12)(27, "ion-label", 5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](28, "ion-icon", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](29, " Calle: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](30, "ion-input", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](31, DetalleFiscalPage_form_13_ion_item_31_Template, 2, 1, "ion-item", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](32, "ion-row")(33, "ion-col", 25)(34, "ion-item", 12)(35, "ion-label", 5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](36, "ion-icon", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](37, " No. Exterior: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](38, "ion-input", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](39, DetalleFiscalPage_form_13_ion_item_39_Template, 2, 1, "ion-item", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](40, "ion-col", 25)(41, "ion-item", 12)(42, "ion-label", 5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](43, "ion-icon", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](44, " No. Interior: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](45, "ion-input", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](46, DetalleFiscalPage_form_13_ion_item_46_Template, 2, 1, "ion-item", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](47, "ion-item", 12)(48, "ion-label", 5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](49, "ion-icon", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](50, " Estado: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](51, "ion-select", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("ionChange", function DetalleFiscalPage_form_13_Template_ion_select_ionChange_51_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵrestoreView"](_r2);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵresetView"](ctx_r0.cambioEstado($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](52, "ion-select-option");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](53, "...");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](54, DetalleFiscalPage_form_13_ion_select_option_54_Template, 2, 2, "ion-select-option", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](55, DetalleFiscalPage_form_13_ion_item_55_Template, 2, 1, "ion-item", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](56, "ion-item", 12)(57, "ion-label", 5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](58, "ion-icon", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](59, " Municipio: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](60, "ion-select", 29)(61, "ion-select-option");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](62, "...");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](63, DetalleFiscalPage_form_13_ion_select_option_63_Template, 2, 2, "ion-select-option", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](64, DetalleFiscalPage_form_13_ion_item_64_Template, 2, 1, "ion-item", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](65, "ion-item", 12)(66, "ion-label", 5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](67, "ion-icon", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](68, " C\u00F3digo Postal: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](69, "ion-input", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](70, DetalleFiscalPage_form_13_ion_item_70_Template, 2, 1, "ion-item", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](71, "ion-item", 12)(72, "ion-label", 5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](73, "ion-icon", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](74, " Escriba Colonia: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](75, "ion-input", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](76, DetalleFiscalPage_form_13_ion_item_76_Template, 2, 1, "ion-item", 20)(77, DetalleFiscalPage_form_13_ion_grid_77_Template, 14, 3, "ion-grid", 7);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](78, "ion-grid", 32)(79, "ion-row", 33)(80, "ion-col")(81, "ion-button", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](82);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()()()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("formGroup", ctx_r0.cambiarform);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r0.readonly);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵclassProp"]("error1", !ctx_r0.cambiarform.controls.nombre.valid && ctx_r0.cambiarform.controls.nombre.dirty);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", (ctx_r0.cambiarform.get("nombre").hasError("minlength") || ctx_r0.cambiarform.get("nombre").hasError("pattern") || ctx_r0.cambiarform.get("nombre").hasError("maxlength") || ctx_r0.cambiarform.get("nombre").hasError("pattern") || ctx_r0.cambiarform.get("nombre").hasError("required")) && ctx_r0.cambiarform.get("nombre").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r0.readonly);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵclassProp"]("error1", !ctx_r0.cambiarform.controls.rfc.valid && ctx_r0.cambiarform.controls.rfc.dirty);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", (ctx_r0.cambiarform.get("rfc").hasError("minlength") || ctx_r0.cambiarform.get("rfc").hasError("pattern") || ctx_r0.cambiarform.get("rfc").hasError("maxlength") || ctx_r0.cambiarform.get("rfc").hasError("pattern") || ctx_r0.cambiarform.get("rfc").hasError("required")) && ctx_r0.cambiarform.get("rfc").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵclassProp"]("error1", !ctx_r0.cambiarform.controls.nomComercial.valid && ctx_r0.cambiarform.controls.nomComercial.dirty);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("nomComercial").hasError("pattern"));
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r0.disabledRegimen);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵclassProp"]("error1", !ctx_r0.cambiarform.controls.tipoRegimen.valid && ctx_r0.cambiarform.controls.tipoRegimen.dirty);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngForOf", ctx_r0.ListaRegimen);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("tipoRegimen").hasError("pattern"));
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r0.readonly);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵclassProp"]("error1", !ctx_r0.cambiarform.controls.calle.valid && ctx_r0.cambiarform.controls.calle.dirty);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("calle").hasError("pattern"));
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r0.readonly);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵclassProp"]("error1", !ctx_r0.cambiarform.controls.noExterior.valid && ctx_r0.cambiarform.controls.noExterior.dirty);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", (ctx_r0.cambiarform.get("noExterior").hasError("minlength") || ctx_r0.cambiarform.get("noExterior").hasError("pattern") || ctx_r0.cambiarform.get("noExterior").hasError("maxlength") || ctx_r0.cambiarform.get("noExterior").hasError("pattern") || ctx_r0.cambiarform.get("noExterior").hasError("required")) && ctx_r0.cambiarform.get("noExterior").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r0.readonly);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵclassProp"]("error1", !ctx_r0.cambiarform.controls.noInterior.valid && ctx_r0.cambiarform.controls.noInterior.dirty);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", (ctx_r0.cambiarform.get("noInterior").hasError("minlength") || ctx_r0.cambiarform.get("noInterior").hasError("pattern") || ctx_r0.cambiarform.get("noInterior").hasError("maxlength") || ctx_r0.cambiarform.get("noInterior").hasError("pattern") || ctx_r0.cambiarform.get("noInterior").hasError("required")) && ctx_r0.cambiarform.get("noInterior").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r0.readonly);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵclassProp"]("error1", !ctx_r0.cambiarform.controls.estado.valid && ctx_r0.cambiarform.controls.estado.dirty);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngForOf", ctx_r0.ListaEstado);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("estado").hasError("pattern"));
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r0.readonlyMunicipio);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵclassProp"]("error1", !ctx_r0.cambiarform.controls.municipio.valid && ctx_r0.cambiarform.controls.municipio.dirty);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngForOf", ctx_r0.ListaMunicipio);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("municipio").hasError("pattern"));
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r0.readonly);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵclassProp"]("error1", !ctx_r0.cambiarform.controls.cp.valid && ctx_r0.cambiarform.controls.cp.dirty);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", (ctx_r0.cambiarform.get("cp").hasError("minlength") || ctx_r0.cambiarform.get("cp").hasError("pattern") || ctx_r0.cambiarform.get("cp").hasError("maxlength") || ctx_r0.cambiarform.get("cp").hasError("pattern") || ctx_r0.cambiarform.get("cp").hasError("required")) && ctx_r0.cambiarform.get("cp").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r0.readonly);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵclassProp"]("error1", !ctx_r0.cambiarform.controls.colonia.valid && ctx_r0.cambiarform.controls.colonia.dirty);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("colonia").hasError("pattern"));
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.idFiscal);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx_r0.cambiarform.invalid);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate1"]("", ctx_r0.accion, " ");
  }
}
pdf_qr__WEBPACK_IMPORTED_MODULE_2__.PDF_JS.GlobalWorkerOptions.workerSrc = '../../../../../assets/js/pdf.worker.min.js';
class DetalleFiscalPage {
  constructor(breadcrumEmpresa, navCtrl, alertCtrl, authService, loadingCtrl, storage, activatedRoute, commonUtils, chooser) {
    this.breadcrumEmpresa = breadcrumEmpresa;
    this.navCtrl = navCtrl;
    this.alertCtrl = alertCtrl;
    this.authService = authService;
    this.loadingCtrl = loadingCtrl;
    this.storage = storage;
    this.activatedRoute = activatedRoute;
    this.commonUtils = commonUtils;
    this.chooser = chooser;
    this.destroy$ = new rxjs__WEBPACK_IMPORTED_MODULE_9__.Subject();
    //codMuni: string;
    //cpval: string;
    this.cargando = true;
    // cargandoColonias: boolean = false;
    // codigoPostalConsulta: string;
    // escribirColonia: boolean = false;
    this.ListaEstado = [];
    this.ListaMunicipio = [];
    this.ListaColonia = [];
    this.accion = 'Agregar';
    this.accion2 = 'Cancelar';
    this.razon1 = true;
    this.readonly = true;
    this.readonlyMunicipio = false;
    this.disabledRegimen = false;
    this.existFile = false;
    this.showForm = false;
    this.confirmando = false;
    this.nameFile = '';
    this.dataParams = {};
  }
  ngOnDestroy() {
    this.destroy$.next();
    this.destroy$.complete();
  }
  ngOnInit() {
    this.application = _environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
    this.readonly = true;
    this.readonlyMunicipio = true;
    this.disabledRegimen = true;
    this.pais = 'MEX';
    this.obtenerCatalogo(1, this.pais, "0");
    this.obtenerRegimenFiscal();
    this.activatedRoute.queryParams.pipe((0,rxjs_operators__WEBPACK_IMPORTED_MODULE_10__.takeUntil)(this.destroy$)).subscribe({
      next: params => {
        console.log("PARAMS", params);
        if (params && Object.keys(params).length > 0) {
          this.dataParams = params;
          this.colonia_id = params.colonia_id;
          this.idFiscal = params.idFiscal;
          this.status = params.status;
          this.accion = 'Actualizar';
          this.razon1 = false;
          this.showForm = true;
          this.obtenerCatalogo(2, this.dataParams.estado, "0");
        }
        this.pathFile = "";
        this.nameFile = "";
        this.existFile = false;
        this.showForm = true;
      },
      error: e => console.error(e)
    });
    this.cambiarform = new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormGroup({
      nombre: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl(this.dataParams.nombre || '', [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.minLength(4), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.maxLength(70), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.pattern(this.commonUtils.nonWhitespaceRegExp)]),
      rfc: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl(this.dataParams.rfc || '', [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.minLength(11), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.maxLength(14), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.pattern(this.commonUtils.nonWhitespaceRegExp)]),
      calle: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl(this.dataParams.calle || '', [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.minLength(3), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.maxLength(150)]),
      noExterior: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl(this.dataParams.noExterior || '', [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.minLength(1), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.maxLength(30)]),
      noInterior: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl(this.dataParams.noInterior || '', [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.minLength(1), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.maxLength(30)]),
      colonia: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl(this.dataParams.colonia || '', [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.minLength(4), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.maxLength(100)]),
      tipoRegimen: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl(this.dataParams.tipoRegimen || '', [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.required]),
      municipio: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl(this.dataParams.municipio || '', [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.required]),
      estado: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl(this.dataParams.estado || '', [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.required]),
      cp: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl(this.dataParams.codigo_postal || '', [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.minLength(5), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.maxLength(5)]),
      nomComercial: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl(this.dataParams.nomComercial || '', [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.minLength(3), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.maxLength(150)]),
      pais: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl(this.dataParams.pais || 'MEX', [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.required])
    });
  }
  obtenerRegimenFiscal() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const [key, nip] = yield Promise.all([_this.storage.get('key'), _this.storage.get('nipc')]);
      const resp = yield _this.authService.postData2(`key=${key}&nip=${nip}`, 'regimenesFiscales');
      console.log("ObtenerRegimenFISCAL::", resp);
      _this.ListaRegimen = resp.data;
      //console.log("ObtenerREgimenFISCAL::", this.ListaRegimen);
    })();
  }
  cambioEstado($event) {
    const codEstado = $event.target.value;
    console.log("ESTADO_IF", codEstado);
    this.obtenerCatalogo(2, codEstado, "0");
    this.cambiarform.patchValue({
      municipio: ''
    });
  }
  // cambioMunicipio($event) {
  //   this.codMuni = $event.target.value;
  //   if (this.cambiarform.get('municipio').value == this.municipio) {
  //     console.log("ESTADO_IF", this.codMuni);
  //     this.obtenerCatalogo(3, this.codMuni, "0");
  //     this.buscarClick();
  //   }
  // }
  // buscarClick() {
  //   if (this.cp) this.obtenerCatalogo(3, this.cp, "0");
  // }
  // buscarColonia(cp) {
  //   this.cpval = cp.target.value;
  //   console.log("CP:", this.cpval);
  //   if ((this.cpval.length) == 5) {
  //     this.cargandoColonias = true;
  //     this.codigoPostalConsulta = this.cambiarform.get('cp').value;
  //     this.obtenerCatalogo(3, this.cpval, "0");
  //   }
  // }
  // obtenerNombreColonia() {
  //   if (this.ListaColonia != null) {
  //     for (let index = 0; index < this.ListaColonia.length; index++) {
  //       if (this.ListaColonia[index].clave == this.cambiarform.get('colonia').value) {
  //         this.escribirColonia = false;
  //         this.cambiarform.get('colonia').setValue(this.ListaColonia[index].asentamiento);
  //       }
  //     }
  //   }
  //   if (this.cambiarform.get('colonia').value == 'otra' || (this.cambiarform.get('colonia').value == "" && this.cambiarform.get('colonia').value != "")) {
  //     this.escribirColonia = true;
  //   } else this.escribirColonia = false;
  // }
  changestatus(eve) {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const status = eve.detail.value;
      const alert = yield _this2.alertCtrl.create({
        header: 'Cambio de estatus',
        message: '¿Desea cambiar el estatus de este Perfil Fiscal?',
        backdropDismiss: false,
        buttons: ['Cancelar', {
          text: 'Aceptar',
          handler: function () {
            var _ref = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
              const loading = yield _this2.loadingCtrl.create({
                message: 'Cargando...'
              });
              try {
                loading.present();
                const [key, nip] = yield Promise.all([_this2.storage.get('key'), _this2.storage.get('nipc')]);
                const result = yield _this2.authService.postData2(`key=${key}&nip=${nip}`, 'getDatosConfigurarFac');
                loading.dismiss();
                if (result.success == false) _this2.commonUtils.mensajeAlert('Validación', `Error: ${result.error} - ${result.message}`, '/misdatos-fiscales');else {
                  const rfcDefault = result.data.defRFC;
                  const cfdiDefault = result.data.defUso;
                  if (rfcDefault === _this2.idFiscal) {
                    _this2.commonUtils.mensajeAlert('Error al desactivar RFC', "Este RFC está ligado con su Facturación Automática, para desactivarlo primero elimínelo o cámbielo de su Facturación Automática");
                  } else {
                    const statusChange = status === '1' ? '1' : '2';
                    const res = yield _this2.authService.postData(`key=${key}&nip=${nip}&idPerfil=${_this2.idFiscal}&status=${statusChange}`, 'statusPerfil');
                    if (res.success == false) {
                      _this2.commonUtils.mensajeAlert('Validación', `Error: ${res.error} - ${res.message}`);
                    } else {
                      _this2.status = statusChange;
                      _this2.commonUtils.mensajeAlert('Listo', res.message, '/misdatos-fiscales');
                    }
                  }
                }
              } catch (error) {
                loading.dismiss();
                console.error("Error al cambiar estatus", error);
                const message = error.message || 'Error al Obtener Informacion del perfil,<br>Intentalo de Nuevo';
                _this2.commonUtils.mensajeAlert('Ups... ocurrio un error', message, '/misdatos-fiscales');
              }
            });
            return function handler() {
              return _ref.apply(this, arguments);
            };
          }()
        }]
      });
      alert.present();
    })();
  }
  obtenerCatalogo(_x) {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (catalogo, valor = "", valorPais = "") {
      console.log("CodigoEnCatalogo", catalogo + '\n VAL: ' + valor + '\n PAIS: ' + valorPais);
      try {
        const [key, nip] = yield Promise.all([_this3.storage.get('key'), _this3.storage.get('nipc')]);
        const params = {
          key,
          nip,
          numeroCatalogo: catalogo,
          valor,
          valorPais
        };
        const uri = _this3.commonUtils.serializeParams(params);
        const resp = yield _this3.breadcrumEmpresa.obtenerCatalogo(uri, 'obtenerCatalogo');
        if (resp.error == "1") _this3.cargando = false;else {
          if (resp.mensaje.data && resp.mensaje) {
            if (catalogo == 1) _this3.ListaEstado = resp.mensaje.data;else if (catalogo == 2) {
              _this3.ListaMunicipio = resp.mensaje.data;
              // this.codigoPostalConsulta = this.cambiarform.get('cp').value;
            } else if (catalogo == 3) {
              // this.ListaColonia = resp.mensaje.data;
              // if (this.ListaColonia.length > 0 && this.cargandoColonias == true) {
              //   this.escribirColonia = false;
              //   this.cambiarform.get('colonia').setValue("");
              // } else if (this.ListaColonia.length == 0 && this.cargandoColonias == true) {
              //   this.cambiarform.get('colonia').setValue("");
              //   this.escribirColonia = true;
              // }
              // if (this.ListaColonia.length > 0 && this.cargandoColonias == false) this.obtenerNombreColonia();
              // this.cargando = false;
              // this.cargandoColonias = false;
            }
          } else if (resp.mensaje.pais) _this3.cargando = false;else {
            _this3.cargando = false;
            // this.cargandoColonias = false;
          }
        }
      } catch (error) {
        console.error("Error al obtener catalogo", error);
        _this3.commonUtils.mensajeAlert('Ups... ocurrio un error', 'Error al Obtener Informacion del perfil,<br>Intentalo de Nuevo');
      }
    }).apply(this, arguments);
  }
  cambiarInfo() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const title = _this4.razon1 ? 'Agregar Perfil' : 'Actualizar Perfil';
      const message = _this4.razon1 ? '¿Esta seguro de guardar este nuevo perfil?' : '¿Esta seguro de cambiar su informacion actual?';
      const method = _this4.razon1 ? 'insertarDatosFiscales' : 'actualizarDatosFiscales';
      if (_this4.confirmando) return;
      _this4.confirmando = true;
      try {
        const confirm = yield _this4.alertCtrl.create({
          header: title,
          message: message + 'Al guardar tu información y tu archivo CIF, la "Facturación Automática" se activará. Para modificarla, por favor contacta a soporte.',
          buttons: [{
            text: 'Cancelar',
            role: 'cancel'
          }, {
            text: _this4.razon1 ? 'Agregar' : 'Actualizar',
            role: 'confirm'
          }]
        });
        yield confirm.present();
        const {
          role
        } = yield confirm.onDidDismiss();
        if (role === 'confirm') yield _this4.guardarPerfilFiscal(method);
      } finally {
        _this4.confirmando = false;
      }
    })();
  }
  guardarPerfilFiscal(method) {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this5.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        loading.present();
        let loadCIF;
        if (_this5.existFile) {
          loadCIF = yield _this5.uploadCIF();
          if (!loadCIF) {
            yield loading.dismiss();
            return;
          }
        }
        const [key, nip] = yield Promise.all([_this5.storage.get('key'), _this5.storage.get('nipc')]);
        const form = _this5.cambiarform.value;
        const params = {
          key,
          nip,
          calle: form.calle,
          colonia: form.colonia,
          codigo_postal: form.cp,
          estado: form.estado,
          municipio: form.municipio,
          regimen_fiscal: form.tipoRegimen,
          razon_social: form.nombre.toUpperCase(),
          nomComercial: form.nomComercial,
          noExterior: form.noExterior,
          noInterior: form.noInterior,
          rfc: form.rfc,
          pais: form.pais,
          logo: _this5.existFile ? loadCIF : ''
        };
        console.log("SEND DATA", params);
        let uri = _this5.commonUtils.serializeParams(params);
        if (!_this5.razon1) uri += `&colonia_id=${_this5.colonia_id}&perfil=${_this5.idFiscal}`;
        console.log("idPerfil", _this5.idFiscal);
        console.log("colonia_id", _this5.colonia_id);
        const result = yield _this5.authService.postData2(uri, method);
        loading.dismiss();
        if (result.success == false) _this5.commonUtils.mensajeAlert('Validación', `Error: ${result.error} - ${result.message}`);else _this5.commonUtils.mensajeAlert('Datos Guardados', result.message, '/misdatos-fiscales');
      } catch (error) {
        loading.dismiss();
        console.error("Error al cambiar estatus", error);
        const message = error['message'] ? error['message'] : 'Error al Obtener Informacion del perfil,<br>Intentalo de Nuevo';
        _this5.commonUtils.mensajeAlert('Ups... ocurrio un error', message);
      }
    })();
  }
  uploadCIF() {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const res = yield _this6.commonUtils.uploadFile(_this6.pathFile, 'pdf', 'negocio', _this6.nameFile);
      return res;
    })();
  }
  deletePerfil() {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this7.razon1) {
        const alert = yield _this7.alertCtrl.create({
          header: 'Cancelar registro',
          message: '¿Esta seguro de cancelar el registro actual?',
          buttons: ['Cancelar', {
            text: 'Aceptar',
            handler: () => _this7.navCtrl.navigateRoot(['/misdatos-fiscales'])
          }]
        });
        alert.present();
      }
    })();
  }
  uploadFile() {
    var _this8 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log("Subir archivo");
      try {
        const options = {
          mimeTypes: 'application/pdf',
          maxFileSize: 3 * 1024 * 1024
        };
        const fileUri = yield _this8.chooser.getFile(options);
        if (!fileUri) {
          _this8.commonUtils.mensajeAlert('Error', 'No se obtuvo ningun archivo');
          return;
        } else if (fileUri.mimeType !== 'application/pdf') {
          _this8.breadcrumEmpresa.mostrarMensajeAlert('Aviso', 'El archivo seleccionado no es un PDF');
          return;
        }
        const resultFile = fileUri.dataURI;
        _this8.pathFile = fileUri.dataURI;
        _this8.nameFile = fileUri.displayName;
        _this8.existFile = true;
        _this8.showForm = true;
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
              _this8.getDataCIF(result.codes[0]);
            } else {
              _this8.cleanFile();
              console.error("Error al leer archivo", result.message);
              _this8.commonUtils.mensajeAlert('Error', 'No fue posible leer su Cédula por favor asegurese de seleccionar el archivo correcto.');
            }
            ;
          } else {
            _this8.cleanFile();
            console.error("Error al leer archivo", result);
            _this8.commonUtils.mensajeAlert('Error', 'Error desconocido al leer el archivo');
          }
          ;
        };
        pdf_qr__WEBPACK_IMPORTED_MODULE_2__.PDF_QR_JS.decodeSinglePage(resultFile, 1, configs, callback);
      } catch (error) {
        _this8.cleanFile();
        console.error("Error al subir archivo", error);
        if (error.code_name === '"FILE_SIZE_EXCEEDED"') {
          _this8.commonUtils.mensajeAlert('Error', 'El archivo excede el tamaño permitido, por favor seleccione un archivo menor a 3MB');
        } else {
          _this8.commonUtils.mensajeAlert('Error', 'No fue posible leer su Cédula por favor asegurese de seleccionar el archivo correcto.');
        }
      }
    })();
  }
  getDataCIF(url) {
    var _this9 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log("URL CIF", url);
      const loading = yield _this9.loadingCtrl.create({
        message: 'Validando CIF...'
      });
      try {
        loading.present();
        const [key, nip] = yield Promise.all([_this9.storage.get('key'), _this9.storage.get('nipc')]);
        const encodedUrl = encodeURIComponent(url);
        const uri = `key=${key}&nip=${nip}&url_siat=${encodedUrl}`;
        const result = yield _this9.authService.postData(uri, 'validarSiat');
        console.log("Result CIF", result);
        loading.dismiss();
        if (result.data.rfc == _this9.dataParams.rfc || _this9.dataParams.rfc == '' || !_this9.dataParams.rfc) {
          if (!result.success) {
            if (result.data && result.data.siat_error && result.data.siat_error == 1) throw new Error('Por favor, intenta nuevamente en unos minutos. Si el problema continúa, nuestro equipo de soporte podrá ayudarte.');else throw new Error(result.message);
          }
          const regimenId = result.data.regimen;
          _this9.disabledRegimen = regimenId;
          _this9.cambiarform.patchValue({
            nombre: result.data.razon_social,
            rfc: result.data.rfc,
            tipoRegimen: regimenId || '',
            calle: result.data.direccion.calle,
            noExterior: result.data.direccion.exterior,
            noInterior: result.data.direccion.interior,
            estado: result.data.direccion.estado,
            municipio: result.data.direccion.municipio,
            cp: result.data.direccion.cp,
            colonia: result.data.direccion.colonia
          });
          if (result.data.direccion.municipio == '') {
            _this9.cambiarform.patchValue({
              municipio: ''
            });
            _this9.readonlyMunicipio = false;
          } else _this9.readonlyMunicipio = true;
          _this9.colonia_id = result.data.direccion.clave_colonia;
          _this9.obtenerCatalogo(2, result.data.direccion.estado, "0");
        } else {
          _this9.pathFile = "";
          _this9.nameFile = "";
          _this9.existFile = false;
          _this9.showForm = true;
          if (result.data && result.data.siat_error && result.data.siat_error == 1) throw new Error('Por favor, intente nuevamente en unos minutos. Si el problema continúa, nuestro equipo de soporte podrá ayudarte.');else _this9.commonUtils.mensajeAlert('Error', 'El RFC del archivo CIF no corresponde al rfc a editar');
        }
      } catch (error) {
        console.error("Error al obtener CIF", error);
        loading.dismiss();
        const message = error.message || 'Error al obtener información fiscal,<br>Intentalo de Nuevo';
        _this9.commonUtils.mensajeAlert('Error', message);
      }
    })();
  }
  cleanFile() {
    this.pathFile = "";
    this.nameFile = "";
    this.existFile = false;
    this.showForm = true;
  }
}
_DetalleFiscalPage = DetalleFiscalPage;
_DetalleFiscalPage.ɵfac = function DetalleFiscalPage_Factory(t) {
  return new (t || _DetalleFiscalPage)(_angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__.breadcrumEmpresaProvider), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_12__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_13__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_13__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_5__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_angular_router__WEBPACK_IMPORTED_MODULE_14__.ActivatedRoute), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_6__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_awesome_cordova_plugins_chooser_ngx__WEBPACK_IMPORTED_MODULE_7__.Chooser));
};
_DetalleFiscalPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdefineComponent"]({
  type: _DetalleFiscalPage,
  selectors: [["app-detalle-fiscal"]],
  decls: 14,
  vars: 4,
  consts: [["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "", "text", "", 3, "click"], [1, "pt-home"], ["button", "", "detail", "false", 1, "input", 3, "click"], ["position", "floating", 1, "position-label-inside"], ["name", "cloud-upload-outline"], [4, "ngIf"], ["style", "margin-left: 16px; margin-right: 16px;", 4, "ngIf"], ["novalidate", "", "class", "pt-2 margin-sm", 3, "formGroup", "ngSubmit", 4, "ngIf"], [2, "margin-left", "16px", "margin-right", "16px"], ["novalidate", "", 1, "pt-2", "margin-sm", 3, "ngSubmit", "formGroup"], [1, "input", 3, "disabled"], ["name", "business-outline", 1, "me-2"], ["rows", "2", "formControlName", "nombre", 1, "u-pre-line"], ["class", "nobg nomp", 4, "ngIf"], ["maxlength", "14", "minlength", "11", "formControlName", "rfc", "aria-label", "RFC"], ["lines", "none", "class", "nobg", 4, "ngIf"], [1, "input"], ["rows", "1", "formControlName", "nomComercial", 1, "u-pre-line"], ["class", "nobg", 4, "ngIf"], ["formControlName", "tipoRegimen", 1, "u-w-fill"], [3, "value", 4, "ngFor", "ngForOf"], ["name", "map-outline", 1, "me-2"], ["formControlName", "calle", "aria-label", "Calle"], ["size", "6"], ["type", "text", "formControlName", "noExterior", "maxlength", "30", "aria-label", "No. Exterior"], ["type", "text", "formControlName", "noInterior", "aria-label", "No. Interior"], ["formControlName", "estado", 1, "u-w-fill", 3, "ionChange"], ["formControlName", "municipio", 1, "u-w-fill"], ["type", "number", "formControlName", "cp", "maxlength", "5", "aria-label", "C\u00F3digo Postal"], ["formControlName", "colonia", "aria-label", "Escriba Colonia", "requiered", "true"], [1, "ion-margin-bottom"], [1, "ion-text-center"], ["type", "submit", "expand", "block", 3, "disabled"], [1, "nobg", "nomp"], ["class", "error", 4, "ngIf"], [1, "error"], ["lines", "none", 1, "nobg"], [1, "nobg"], [3, "value"], [1, "position-label-inside"], ["name", "bag-check-outline", 1, "me-2", "pt-1"], [1, "u-w-fill", 3, "disabled", "value", "placeholder"], ["value", "1"], ["value", "2"]],
  template: function DetalleFiscalPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 0)(2, "ion-buttons", 1)(3, "ion-back-button", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function DetalleFiscalPage_Template_ion_back_button_click_3_listener() {
        return ctx.navCtrl.back();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](4, "ion-title");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](5, " Perfil Fiscal");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](6, "ion-content", 3)(7, "ion-item", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function DetalleFiscalPage_Template_ion_item_click_7_listener() {
        return ctx.uploadFile();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](8, "ion-label", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](9, "ion-icon", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](10, DetalleFiscalPage_span_10_Template, 2, 0, "span", 7)(11, DetalleFiscalPage_span_11_Template, 2, 1, "span", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](12, DetalleFiscalPage_p_12_Template, 2, 0, "p", 8)(13, DetalleFiscalPage_form_13_Template, 83, 50, "form", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](10);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", !ctx.existFile);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx.existFile);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", !ctx.existFile);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx.showForm);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_15__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_15__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_11__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_11__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.MinLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.MaxLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonSelect, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonSelectOption, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonTextarea, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.NumericValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.SelectValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonBackButton],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ })

}]);
//# sourceMappingURL=src_app_pages_user_misdatos-fiscales_detalle-fiscal_detalle-fiscal_module_ts.js.map