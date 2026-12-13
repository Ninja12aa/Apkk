"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_sales_datos_datos_module_ts"],{

/***/ 68190:
/*!***********************************************************!*\
  !*** ./src/app/pages/sales/datos/datos-routing.module.ts ***!
  \***********************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DatosPageRoutingModule: () => (/* binding */ DatosPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _datos_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./datos.page */ 15648);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _DatosPageRoutingModule;




const routes = [{
  path: '',
  component: _datos_page__WEBPACK_IMPORTED_MODULE_0__.DatosPage
}];
class DatosPageRoutingModule {}
_DatosPageRoutingModule = DatosPageRoutingModule;
_DatosPageRoutingModule.ɵfac = function DatosPageRoutingModule_Factory(t) {
  return new (t || _DatosPageRoutingModule)();
};
_DatosPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _DatosPageRoutingModule
});
_DatosPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](DatosPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 55495:
/*!***************************************************!*\
  !*** ./src/app/pages/sales/datos/datos.module.ts ***!
  \***************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DatosPageModule: () => (/* binding */ DatosPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _datos_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./datos-routing.module */ 68190);
/* harmony import */ var _datos_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./datos.page */ 15648);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _DatosPageModule;




class DatosPageModule {}
_DatosPageModule = DatosPageModule;
_DatosPageModule.ɵfac = function DatosPageModule_Factory(t) {
  return new (t || _DatosPageModule)();
};
_DatosPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _DatosPageModule
});
_DatosPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _datos_routing_module__WEBPACK_IMPORTED_MODULE_1__.DatosPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](DatosPageModule, {
    declarations: [_datos_page__WEBPACK_IMPORTED_MODULE_2__.DatosPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _datos_routing_module__WEBPACK_IMPORTED_MODULE_1__.DatosPageRoutingModule]
  });
})();

/***/ }),

/***/ 15648:
/*!*************************************************!*\
  !*** ./src/app/pages/sales/datos/datos.page.ts ***!
  \*************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DatosPage: () => (/* binding */ DatosPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _capacitor_mlkit_barcode_scanning__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @capacitor-mlkit/barcode-scanning */ 89265);
/* harmony import */ var _tab_cupones_cupones_terminos_terminos_page__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! ../../tab-cupones/cupones/terminos/terminos.page */ 95531);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! src/app/services/utils/menu */ 13562);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_14__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _shared_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! ../../../shared/solo-numeros.directive */ 52548);

var _DatosPage;














const _c0 = ["datosformView"];
const _c1 = ["select"];
const _c2 = ["campoHtml.Campo"];
function DatosPage_img_17_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](0, "img", 42);
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵpropertyInterpolate"]("src", ctx_r0.carrier.Logotipo, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeUrl"]);
  }
}
function DatosPage_div_36_ion_item_1_ion_select_option_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-select-option", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const item_r3 = ctx.$implicit;
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵpropertyInterpolate"]("value", item_r3.Codigo);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtextInterpolate"](item_r3.Nombre === "" ? "$" + item_r3.Monto + " " + ctx_r0.moneda : item_r3.Nombre);
  }
}
function DatosPage_div_36_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    const _r2 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-item", 47)(1, "ion-select", 48, 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("ionChange", function DatosPage_div_36_ion_item_1_Template_ion_select_ionChange_1_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r2);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx_r0.infProduct($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](3, DatosPage_div_36_ion_item_1_ion_select_option_3_Template, 2, 2, "ion-select-option", 49);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("hidden", ctx_r0.hidden2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngForOf", ctx_r0.items);
  }
}
function DatosPage_div_36_ng_container_2_ng_container_1_ion_item_1_p_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "p", 54);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1, " Por favor no dejes este valor en blanco. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
}
function DatosPage_div_36_ng_container_2_ng_container_1_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-item", 52);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosPage_div_36_ng_container_2_ng_container_1_ion_item_1_p_1_Template, 2, 0, "p", 53);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r0.formDatos.get("product").errors["required"] && ctx_r0.formDatos.get("product").touched);
  }
}
function DatosPage_div_36_ng_container_2_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosPage_div_36_ng_container_2_ng_container_1_ion_item_1_Template, 2, 1, "ion-item", 51);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", (ctx_r0.formDatos.get("product").errors["required"] || ctx_r0.formDatos.get("product").errors["minlength"] || ctx_r0.formDatos.get("product").errors["maxlength"]) && ctx_r0.formDatos.get("product").touched);
  }
}
function DatosPage_div_36_ng_container_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosPage_div_36_ng_container_2_ng_container_1_Template, 2, 1, "ng-container", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r0.formDatos.get("product").errors);
  }
}
function DatosPage_div_36_ng_container_3_ion_label_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-label", 58);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtextInterpolate1"](" ", ctx_r0.ladaInfo, " ");
  }
}
function DatosPage_div_36_ng_container_3_ng_container_5_ion_item_1_p_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "p", 54);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1, " Por favor no dejes este valor en blanco. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
}
function DatosPage_div_36_ng_container_3_ng_container_5_ion_item_1_p_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "p", 54);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const campoHtml_r5 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3).$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtextInterpolate2"](" Escribe entre ", campoHtml_r5.Min, " y ", campoHtml_r5.Max, " d\u00EDgitos. ");
  }
}
function DatosPage_div_36_ng_container_3_ng_container_5_ion_item_1_p_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "p", 54);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const campoHtml_r5 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3).$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtextInterpolate1"](" Escribe s\u00F3lo ", campoHtml_r5.Max, " d\u00EDgitos. ");
  }
}
function DatosPage_div_36_ng_container_3_ng_container_5_ion_item_1_p_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "p", 54);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const campoHtml_r5 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3).$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtextInterpolate1"](" El formato ingresado no es correcto, ", campoHtml_r5.Formato == 1 ? "s\u00F3lo se permiten numeros." : campoHtml_r5.Formato == 2 ? "s\u00F3lo se permiten valores alfanumericos." : "escriba un correo electr\u00F3nico correcto.", ". ");
  }
}
function DatosPage_div_36_ng_container_3_ng_container_5_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-item", 52);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosPage_div_36_ng_container_3_ng_container_5_ion_item_1_p_1_Template, 2, 0, "p", 53)(2, DatosPage_div_36_ng_container_3_ng_container_5_ion_item_1_p_2_Template, 2, 2, "p", 53)(3, DatosPage_div_36_ng_container_3_ng_container_5_ion_item_1_p_3_Template, 2, 1, "p", 53)(4, DatosPage_div_36_ng_container_3_ng_container_5_ion_item_1_p_4_Template, 2, 1, "p", 53);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const campoHtml_r5 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2).$implicit;
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r0.formDatos.get(campoHtml_r5.Campo).errors["required"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r0.formDatos.get(campoHtml_r5.Campo).errors["minlength"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r0.formDatos.get(campoHtml_r5.Campo).errors["maxlength"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r0.formDatos.get(campoHtml_r5.Campo).errors["pattern"] && !ctx_r0.formDatos.get(campoHtml_r5.Campo).errors["minlength"]);
  }
}
function DatosPage_div_36_ng_container_3_ng_container_5_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosPage_div_36_ng_container_3_ng_container_5_ion_item_1_Template, 5, 4, "ion-item", 51);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const campoHtml_r5 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]().$implicit;
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r0.formDatos.get(campoHtml_r5.Campo).errors && ctx_r0.formDatos.get(campoHtml_r5.Campo).touched);
  }
}
function DatosPage_div_36_ng_container_3_Template(rf, ctx) {
  if (rf & 1) {
    const _r4 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](1, "ion-item", 55, 1)(3, "ion-input", 56);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("keypress", function DatosPage_div_36_ng_container_3_Template_ion_input_keypress_3_listener($event) {
      const campoHtml_r5 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r4).$implicit;
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx_r0.callDinamicFunction("key" + campoHtml_r5.numCampo, $event));
    })("keyup", function DatosPage_div_36_ng_container_3_Template_ion_input_keyup_3_listener($event) {
      const campoHtml_r5 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r4).$implicit;
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx_r0.callDinamicFunction("keyup" + campoHtml_r5.numCampo, $event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](4, DatosPage_div_36_ng_container_3_ion_label_4_Template, 2, 1, "ion-label", 57);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](5, DatosPage_div_36_ng_container_3_ng_container_5_Template, 2, 1, "ng-container", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const campoHtml_r5 = ctx.$implicit;
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵclassMapInterpolate1"]("widthinput ", campoHtml_r5.Campo, " inputs");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵpropertyInterpolate"]("type", ctx_r0.tipoCampo[campoHtml_r5.Formato - 1]);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵpropertyInterpolate"]("placeholder", campoHtml_r5.Nombre);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("id", campoHtml_r5.Campo)("appSoloNumeros", campoHtml_r5.Formato == 1)("formControlName", campoHtml_r5.Campo)("minlength", campoHtml_r5.Min)("maxlength", campoHtml_r5.Max);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵattribute"]("aria-label", campoHtml_r5.Nombre);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r0.countries);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r0.formDatos && ctx_r0.formDatos.get(campoHtml_r5.Campo).errors);
  }
}
function DatosPage_div_36_ion_item_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-item", 59);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](1, "ion-input", 60);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("hidden", ctx_r0.hidden1);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("type", ctx_r0.hidden)("disabled", ctx_r0.disabledAmmount);
  }
}
function DatosPage_div_36_ng_container_5_ng_container_1_ion_item_1_p_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "p", 54);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1, " Por favor no dejes este valor en blanco. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
}
function DatosPage_div_36_ng_container_5_ng_container_1_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-item", 52);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosPage_div_36_ng_container_5_ng_container_1_ion_item_1_p_1_Template, 2, 0, "p", 53);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r0.formDatos.get("ammountSale").errors["required"] && ctx_r0.formDatos.get("ammountSale").touched);
  }
}
function DatosPage_div_36_ng_container_5_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosPage_div_36_ng_container_5_ng_container_1_ion_item_1_Template, 2, 1, "ion-item", 51);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", (ctx_r0.formDatos.get("ammountSale").errors["required"] || ctx_r0.formDatos.get("ammountSale").errors["minlength"] || ctx_r0.formDatos.get("ammountSale").errors["maxlength"]) && ctx_r0.formDatos.get("ammountSale").touched);
  }
}
function DatosPage_div_36_ng_container_5_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosPage_div_36_ng_container_5_ng_container_1_Template, 2, 1, "ng-container", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r0.formDatos && ctx_r0.formDatos.get("ammountSale").errors);
  }
}
function DatosPage_div_36_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "div", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosPage_div_36_ion_item_1_Template, 4, 2, "ion-item", 43)(2, DatosPage_div_36_ng_container_2_Template, 2, 1, "ng-container", 44)(3, DatosPage_div_36_ng_container_3_Template, 6, 13, "ng-container", 45)(4, DatosPage_div_36_ion_item_4_Template, 2, 3, "ion-item", 46)(5, DatosPage_div_36_ng_container_5_Template, 2, 1, "ng-container", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](6, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r0.formDatos.get("product"));
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r0.formDatos && ctx_r0.formDatos.get("product"));
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngForOf", ctx_r0.camposData);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r0.formDatos.get("ammountSale") && ctx_r0.consultaHidden);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r0.formDatos && ctx_r0.formDatos.get("ammountSale") && ctx_r0.consultaHidden);
  }
}
function DatosPage_ion_row_38_ng_container_6_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](1, "ion-item", 66)(2, "p", 54);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](3, " No tienes deudas pendientes por el momento ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementContainerEnd"]();
  }
}
function DatosPage_ion_row_38_Template(rf, ctx) {
  if (rf & 1) {
    const _r6 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-row", 61)(1, "ion-col", 62);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](2, "ion-input", 63);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](3, "ion-col", 64)(4, "ion-button", 65);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function DatosPage_ion_row_38_Template_ion_button_click_4_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r6);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx_r0.consultarReferencia());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](5, " Consultar ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](6, DatosPage_ion_row_38_ng_container_6_Template, 4, 0, "ng-container", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵpropertyInterpolate"]("value", ctx_r0.saldoGet);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngClass", "btnA" + ctx_r0.application);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r0.saldoGet == 0);
  }
}
function DatosPage_ion_button_40_Template(rf, ctx) {
  if (rf & 1) {
    const _r7 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-button", 67);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function DatosPage_ion_button_40_Template_ion_button_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r7);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx_r0.goToConfirmarVenta());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1, " Continuar ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngClass", "btnA" + ctx_r0.application);
  }
}
function DatosPage_ion_col_42_Template(rf, ctx) {
  if (rf & 1) {
    const _r8 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-col", 68)(1, "ion-item", 69)(2, "ion-grid", 70)(3, "ion-row")(4, "ion-col", 71);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](5, "ion-icon", 72);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](6, "ion-col", 73);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](7, " Al dar click en el bot\u00F3n \"Continuar\", usted acepta nuestros ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](8, "a", 74);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function DatosPage_ion_col_42_Template_a_click_8_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r8);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx_r0.VerTerminos());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](9, "T\u00E9rminos y Condiciones");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](10, ". ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](11, "ion-row")(12, "ion-col", 71);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](13, "ion-icon", 75);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](14, "ion-col", 73)(15, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](16, "Costo del Producto:");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](17);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](18, "ion-row")(19, "ion-col", 71);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](20, "ion-icon", 76);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](21, "ion-col", 73)(22, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](23, "Comisi\u00F3n por Servicio:");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](24);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](25, "ion-row")(26, "ion-col", 71);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](27, "ion-icon", 77);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](28, "ion-col", 73)(29, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](30, "Vigencia:");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](31);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](32, "ion-row")(33, "ion-col", 71);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](34, "ion-icon", 78);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](35, "ion-col", 73)(36, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](37, "Descripci\u00F3n:");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](38);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()()()()();
  }
  if (rf & 2) {
    const itemss_r9 = ctx.$implicit;
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](17);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtextInterpolate2"](" $", itemss_r9.monto, " ", ctx_r0.moneda, ". ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtextInterpolate1"](" $", itemss_r9.comission, ". ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtextInterpolate1"](" ", itemss_r9.expiration, " ");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtextInterpolate1"](" ", itemss_r9.description, ". ");
  }
}
function DatosPage_ng_template_49_ion_list_9_ion_item_1_ion_avatar_1_ion_img_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](0, "ion-img", 85);
  }
  if (rf & 2) {
    const myContact_r12 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2).$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵpropertyInterpolate"]("src", myContact_r12.image);
  }
}
function DatosPage_ng_template_49_ion_list_9_ion_item_1_ion_avatar_1_ion_img_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](0, "ion-img", 86);
  }
}
function DatosPage_ng_template_49_ion_list_9_ion_item_1_ion_avatar_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-avatar", 58);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosPage_ng_template_49_ion_list_9_ion_item_1_ion_avatar_1_ion_img_1_Template, 1, 1, "ion-img", 83)(2, DatosPage_ng_template_49_ion_list_9_ion_item_1_ion_avatar_1_ion_img_2_Template, 1, 0, "ion-img", 84);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const myContact_r12 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]().$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", myContact_r12.image);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !myContact_r12.image);
  }
}
function DatosPage_ng_template_49_ion_list_9_ion_item_1_h2_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "h2");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const myContact_r12 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]().$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtextInterpolate"](myContact_r12.name);
  }
}
function DatosPage_ng_template_49_ion_list_9_ion_item_1_h2_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "h2");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](1, "Sin nombre");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
}
function DatosPage_ng_template_49_ion_list_9_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    const _r11 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-item", 82);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function DatosPage_ng_template_49_ion_list_9_ion_item_1_Template_ion_item_click_0_listener() {
      const myContact_r12 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r11).$implicit;
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](3);
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx_r0.selectContact(myContact_r12.phone));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosPage_ng_template_49_ion_list_9_ion_item_1_ion_avatar_1_Template, 3, 2, "ion-avatar", 57);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](2, "ion-label");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](3, DatosPage_ng_template_49_ion_list_9_ion_item_1_h2_3_Template, 2, 1, "h2", 44)(4, DatosPage_ng_template_49_ion_list_9_ion_item_1_h2_4_Template, 2, 0, "h2", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](5, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()()();
  }
  if (rf & 2) {
    const myContact_r12 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", myContact_r12.phone);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", myContact_r12.name);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", !myContact_r12.name);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtextInterpolate"](myContact_r12.phone);
  }
}
function DatosPage_ng_template_49_ion_list_9_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-list");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](1, DatosPage_ng_template_49_ion_list_9_ion_item_1_Template, 7, 4, "ion-item", 81);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngForOf", ctx_r0.filteredContacts);
  }
}
function DatosPage_ng_template_49_ion_list_10_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-list")(1, "h5", 87);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](2, "Sin contactos disponibles");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
  }
}
function DatosPage_ng_template_49_Template(rf, ctx) {
  if (rf & 1) {
    const _r10 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar")(2, "ion-title");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](3, "Selecciona un contacto");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](4, "ion-buttons", 58)(5, "ion-button", 79);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function DatosPage_ng_template_49_Template_ion_button_click_5_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r10);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx_r0.setModal(false));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](6, "Cerrar");
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](7, "ion-content")(8, "ion-searchbar", 80);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("ionChange", function DatosPage_ng_template_49_Template_ion_searchbar_ionChange_8_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵrestoreView"](_r10);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵresetView"](ctx_r0.searchContact($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](9, DatosPage_ng_template_49_ion_list_9_Template, 2, 1, "ion-list", 44)(10, DatosPage_ng_template_49_ion_list_10_Template, 3, 0, "ion-list", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](9);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r0.filteredContacts.length > 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx_r0.filteredContacts.length == 0);
  }
}
class DatosPage {
  constructor(navCtrl, authService, loadingCtrl, storage, menuProvider, modalCtrl, commonUtils, platform, route) {
    var _this = this;
    this.navCtrl = navCtrl;
    this.authService = authService;
    this.loadingCtrl = loadingCtrl;
    this.storage = storage;
    this.menuProvider = menuProvider;
    this.modalCtrl = modalCtrl;
    this.commonUtils = commonUtils;
    this.platform = platform;
    this.route = route;
    this.camposData = [];
    this.tipoCampo = ["tel", "text", "email"];
    this.consultaHidden = true;
    this.letras = "QWERTYUIOPASDFGHJKLZXCVBNM";
    this.items = [];
    this.carrier = {};
    this.itemss = [];
    this.isScanning = false;
    this.scanHidden = true;
    this.contactHidden = true;
    this.myContacts = [];
    this.filteredContacts = this.myContacts;
    this.isModalOpen = false;
    this.PasosVenta = '';
    this.loadingF = this.loadingCtrl.create({
      message: 'Consultando Saldo',
      spinner: 'bubbles'
    });
    this.saldoConsultado = false;
    this.disabledAmmount = false;
    this.ladaInfo = '';
    this.stopScan = /*#__PURE__*/(0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (!_this.scanHidden) {
        var _document$querySelect;
        _this.isScanning = false;
        (_document$querySelect = document.querySelector('body')) === null || _document$querySelect === void 0 || _document$querySelect.classList.remove('scanner-active');
        if (_this.platform.is('capacitor')) {
          yield _capacitor_mlkit_barcode_scanning__WEBPACK_IMPORTED_MODULE_2__.BarcodeScanner.removeAllListeners();
          yield _capacitor_mlkit_barcode_scanning__WEBPACK_IMPORTED_MODULE_2__.BarcodeScanner.stopScan();
        }
      }
    });
    this.checkPermission = /*#__PURE__*/(0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const {
        supported
      } = yield _capacitor_mlkit_barcode_scanning__WEBPACK_IMPORTED_MODULE_2__.BarcodeScanner.isSupported();
      if (!supported) {
        _this.commonUtils.mensajeAlert('Permisos', 'El escaneo de códigos de barras no es soportado en este dispositivo.');
        return false;
      }
      console.log("supported", supported);
      const {
        camera
      } = yield _capacitor_mlkit_barcode_scanning__WEBPACK_IMPORTED_MODULE_2__.BarcodeScanner.checkPermissions();
      console.log("camera", camera);
      if (camera !== 'granted') {
        const permission = yield _capacitor_mlkit_barcode_scanning__WEBPACK_IMPORTED_MODULE_2__.BarcodeScanner.requestPermissions();
        console.log("permission", permission);
        if (permission.camera === 'denied') {
          const c = confirm('Para poder escanear códigos de barras, necesitamos acceder a la cámara de tu dispositivo. ¿Deseas otorgar los permisos?');
          if (c) {
            _capacitor_mlkit_barcode_scanning__WEBPACK_IMPORTED_MODULE_2__.BarcodeScanner.openSettings();
          }
        }
        return permission.camera;
      }
      return camera;
    });
    this.formDatos = new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormGroup({});
  }
  ngOnInit() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this2.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
      _this2.moneda = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.MONEDA == 'MXN' ? 'Pesos' : 'Dollars';
      _this2.logoAPP = 'assets/img/logo_' + _this2.application + '.svg';
      const loading = yield _this2.loadingCtrl.create({
        message: 'Cargando producto...'
      });
      try {
        yield Promise.all([_this2.storage.remove('img'), _this2.storage.remove('message')]);
        const params = _this2.route.snapshot.queryParams;
        let [ventas, idCarr, pasosV] = yield Promise.all([_this2.storage.get('ProductosTAE'), _this2.storage.get('idCarr'), _this2.storage.get('V_PASOS')]);
        if (!ventas) {
          yield loading.present();
          ventas = yield _this2.authService.getProductosCarriers();
          yield loading.dismiss();
        }
        _this2.PasosVenta = pasosV;
        _this2.items = [];
        if (ventas.productos) {
          _this2.items = ventas.productos.filter(producto => producto.CarrierID === idCarr);
        }
        if (_this2.items.length == 0) {
          yield loading.present();
          _this2.items = yield _this2.authService.getProductos(idCarr);
          yield loading.dismiss();
        }
        const primerProducto = _this2.items.find(producto => producto.Monto === '0.00');
        _this2.codeProduct = primerProducto ? primerProducto.Codigo : '';
        _this2.hidden1 = primerProducto ? false : true;
        _this2.hidden2 = primerProducto ? true : false;
        _this2.hidden = primerProducto ? 'number' : 'hidden';
        _this2.carrier = ventas.carriers.find(carrier => carrier.ID === idCarr);
        _this2.scanHidden = ['1', '2'].includes(_this2.carrier.CategoriaID) || _this2.carrier.ScanQrName == '1' ? false : true;
        _this2.saldoConsultado = _this2.carrier.getSaldo == '1' ? false : true;
        _this2.contactHidden = ['1', '2'].includes(_this2.carrier.CategoriaID) ? false : true;
        if (_this2.carrier.CategoriaID == "3") _this2.getDetProd();
        console.log("carrier", _this2.carrier);
        _this2.crearFormDatos(_this2.carrier.Campos, params.referencia);
        yield _this2.storage.set('CarrierSelect', _this2.carrier);
        yield _this2.getLada();
      } catch (error) {
        loading.dismiss();
        console.error('Error en ngOnInit', error);
        _this2.commonUtils.mensajeAlert('Error', 'Error al cargar la página, inténtalo nuevamente.', '/inicio');
      }
    })();
  }
  // Atrás de Android sale de la página sin pasar por los botones de la cabecera.
  ionViewWillLeave() {
    if (this.isScanning) this.stopScan();
  }
  getLada() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const [paises, pais] = yield Promise.all([_this3.storage.get('PaisesTAE'), _this3.storage.get('countrySelect')]);
      console.log("DATA Pais", pais);
      if (pais && pais.prefijo) {
        _this3.ladaInfo = `+${pais.prefijo}`;
      } else {
        _this3.ladaInfo = '';
      }
      _this3.countries = Array.isArray(paises) && paises.length > 1;
      console.log("countries", _this3.countries);
    })();
  }
  crearFormDatos(campos, referencia) {
    var _this$formDatos$get;
    const ref = referencia || '';
    this.camposData = [];
    const objControl = {};
    if (!this.hidden2) objControl["product"] = new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl("", [_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required]);
    campos.forEach((campo, indice) => {
      console.log(indice);
      objControl[campo.Campo] = new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl(ref, this.obtenerValidacionCampo(campo));
      let data = campo;
      data['numCampo'] = 1;
      this.camposData.push(data);
      if (campo.Confirmar == 1) {
        objControl[campo.Campo + "-2"] = new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl(ref, this.obtenerValidacionCampo(campo));
        this.camposData.push({
          ...campo,
          Campo: campo.Campo + "-2",
          numCampo: 2
        });
      }
    });
    if (!this.hidden1) {
      objControl["ammountSale"] = new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl("", [_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.minLength(1), _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.maxLength(12)]);
    }
    this.formDatos = new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormGroup(objControl);
    // El saldo consultado es de una referencia: si cambia, hay que volver a consultar.
    // Se compara en el siguiente ciclo: Ionic emite el valor antes de que appSoloNumeros lo limpie.
    (_this$formDatos$get = this.formDatos.get('referencia')) === null || _this$formDatos$get === void 0 || _this$formDatos$get.valueChanges.subscribe(() => {
      setTimeout(() => {
        var _this$formDatos$get2;
        const referencia = (_this$formDatos$get2 = this.formDatos.get('referencia')) === null || _this$formDatos$get2 === void 0 ? void 0 : _this$formDatos$get2.value;
        if (this.carrier.getSaldo == '1' && this.saldoConsultado && referencia !== this.refConsultada) {
          this.reiniciarConsulta();
        }
      });
    });
  }
  reiniciarConsulta() {
    var _this$formDatos$get3;
    this.saldoConsultado = false;
    this.refConsultada = undefined;
    this.saldoGet = undefined;
    this.disabledAmmount = false;
    (_this$formDatos$get3 = this.formDatos.get('ammountSale')) === null || _this$formDatos$get3 === void 0 || _this$formDatos$get3.setValue('');
  }
  goToPage(page) {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      yield _this4.storage.remove('idCarr');
      _this4.navCtrl.navigateRoot(page, {
        animated: true,
        animationDirection: 'back'
      });
    })();
  }
  goToConfirmarVenta() {
    const formData = this.formDatos.value;
    const referencia = formData.referencia || '';
    const referencia2 = formData['referencia-2'] || '';
    const campos = this.carrier.Campos[0];
    Object.keys(this.formDatos.controls).forEach(key => {
      this.formDatos.get(key).markAsTouched();
    });
    if (!referencia || !referencia2) {
      return this.commonUtils.mensajeAlert('Campos vacíos', 'Llena el formulario');
    }
    const refLength = referencia.length;
    if (refLength < campos.Min || referencia2.length < campos.Min) {
      const message = campos.Min != campos.Max ? `Escribe entre ${campos.Min} y ${campos.Max} dígitos` : `Escribe sólo ${campos.Max} dígitos`;
      return this.commonUtils.mensajeAlert('Referencia', message);
    }
    if (referencia !== referencia2) {
      return this.commonUtils.mensajeAlert(`${campos.Nombre}`, `Los ${campos.Nombre} son diferentes`);
    }
    if (this.hidden1 && !formData.product) {
      return this.commonUtils.mensajeAlert('Campos vacíos', 'Elige un Producto');
    }
    if (this.hidden2 && !(parseFloat(formData.ammountSale) > 0)) {
      return this.commonUtils.mensajeAlert('Campos vacíos', 'Ingresa un Monto');
    }
    if (!this.saldoConsultado) {
      return this.commonUtils.mensajeAlert('Acción requerida', 'Por favor consulta el saldo antes de continuar');
    }
    if (campos.iniCero == '0' && referencia.startsWith('0')) {
      return this.commonUtils.mensajeAlert('Validación', `Tu ${campos.Nombre} no puede iniciar con 0`);
    }
    this.next();
  }
  next() {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const formData = _this5.formDatos.value;
      if (_this5.formDatos.invalid) {
        _this5.commonUtils.mensajeAlert('Validación', 'Por favor revisa los campos');
        return;
      }
      ;
      formData.product = formData.product || _this5.codeProduct;
      yield Promise.all([_this5.storage.set('transKey', Date.now()), _this5.storage.set('product', formData.product), _this5.storage.set('dato1', formData.referencia)]);
      const product = _this5.items.find(producto => producto.Codigo == formData.product);
      const monto = _this5.hidden1 && product && product.Monto != '0.00' ? product.Monto : formData.ammountSale;
      try {
        yield _this5.storage.set('monto', monto);
        _this5.navCtrl.navigateForward('/confirmar-venta', {
          animated: true,
          animationDirection: 'forward'
        });
      } catch (error) {
        console.error("Error", error);
        _this5.commonUtils.mensajeAlert('Ups... ocurrió un error', 'No se puede completar la operación.<br>Por favor libere espacio e inténtelo de nuevo.', '/inicio');
      }
    })();
  }
  infProduct(event) {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log("SelectVal::.", event.detail);
      const [pais] = yield Promise.all([_this6.storage.get('countrySelect')]);
      const idPais = pais ? pais.codigo : 'MEX';
      const ventas = yield _this6.storage.get(`ProductosTAE_${idPais}`);
      const selectedProduct = ventas.productos.find(producto => producto.Codigo === _this6.formDatos.value['product']);
      console.log("selectedProduct", selectedProduct);
      if (selectedProduct) _this6.addItemss(selectedProduct);
    })();
  }
  getDetProd() {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const [pais] = yield Promise.all([_this7.storage.get('countrySelect')]);
      const idPais = pais ? pais.codigo : 'MEX';
      const ventas = (yield _this7.storage.get(`ProductosTAE_${idPais}`)) || (yield _this7.authService.getProductos(_this7.items[0].CarrierID, true));
      let selectedProduct;
      if (ventas.productos) {
        selectedProduct = ventas.productos.find(producto => producto.Codigo === _this7.items[0].Codigo);
      }
      if (!ventas.productos || !selectedProduct.Descripcion || ventas.productos.length == 0) {
        ventas.productos = yield _this7.authService.getProductos(_this7.items[0].CarrierID, true);
        selectedProduct = ventas.productos.find(producto => producto.Codigo === _this7.items[0].Codigo);
      }
      if (selectedProduct) _this7.addItemss(selectedProduct);
    })();
  }
  addItemss(selectedProduct) {
    this.itemss = [{
      description: selectedProduct.Descripcion,
      expiration: selectedProduct.Vigencia,
      comission: this.carrier.Comision.ComisionCliente.slice(0, -2),
      monto: selectedProduct.Monto
    }];
  }
  helpAlert() {
    var _this8 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const datos = {
        'imgParams': _this8.carrier.Promos,
        'fieldname1': _this8.carrier.Campos[0].Nombre
      };
      yield _this8.storage.set('imgAyuda', datos);
      _this8.navCtrl.navigateForward('/form-report-modal');
    })();
  }
  VerTerminos() {
    var _this9 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const modalCrt = yield _this9.modalCtrl.create({
        component: _tab_cupones_cupones_terminos_terminos_page__WEBPACK_IMPORTED_MODULE_3__.TerminosPage
      });
      modalCrt.present();
    })();
  }
  showMenu() {
    this.menuProvider.showMenu();
  }
  scanCode() {
    var _this0 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        var _document$querySelect2;
        const permission = yield _this0.checkPermission();
        if (!permission || permission === 'denied') {
          if (permission === 'denied') _this0.commonUtils.mensajeAlert('Permisos', 'No se han otorgado los permisos para acceder a la cámara.');
          return;
        }
        _this0.isScanning = true;
        (_document$querySelect2 = document.querySelector('body')) === null || _document$querySelect2 === void 0 || _document$querySelect2.classList.add('scanner-active');
        const codeFormats = {
          formats: [_capacitor_mlkit_barcode_scanning__WEBPACK_IMPORTED_MODULE_2__.BarcodeFormat.Codabar, _capacitor_mlkit_barcode_scanning__WEBPACK_IMPORTED_MODULE_2__.BarcodeFormat.Code128, _capacitor_mlkit_barcode_scanning__WEBPACK_IMPORTED_MODULE_2__.BarcodeFormat.Code39, _capacitor_mlkit_barcode_scanning__WEBPACK_IMPORTED_MODULE_2__.BarcodeFormat.Code93, _capacitor_mlkit_barcode_scanning__WEBPACK_IMPORTED_MODULE_2__.BarcodeFormat.Ean13, _capacitor_mlkit_barcode_scanning__WEBPACK_IMPORTED_MODULE_2__.BarcodeFormat.Ean8, _capacitor_mlkit_barcode_scanning__WEBPACK_IMPORTED_MODULE_2__.BarcodeFormat.Itf, _capacitor_mlkit_barcode_scanning__WEBPACK_IMPORTED_MODULE_2__.BarcodeFormat.UpcA, _capacitor_mlkit_barcode_scanning__WEBPACK_IMPORTED_MODULE_2__.BarcodeFormat.UpcE],
          lensFacing: _capacitor_mlkit_barcode_scanning__WEBPACK_IMPORTED_MODULE_2__.LensFacing.Back
        };
        if (_this0.carrier.CategoriaID == "1" || _this0.carrier.CategoriaID == "2") codeFormats.formats.push(_capacitor_mlkit_barcode_scanning__WEBPACK_IMPORTED_MODULE_2__.BarcodeFormat.QrCode);
        const listener = yield _capacitor_mlkit_barcode_scanning__WEBPACK_IMPORTED_MODULE_2__.BarcodeScanner.addListener('barcodeScanned', /*#__PURE__*/function () {
          var _ref3 = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (event) {
            console.log('Barcode data', event);
            yield listener.remove();
            yield _this0.stopScan();
            _this0.validarScanApi(event.barcode);
          });
          return function (_x) {
            return _ref3.apply(this, arguments);
          };
        }());
        yield _capacitor_mlkit_barcode_scanning__WEBPACK_IMPORTED_MODULE_2__.BarcodeScanner.startScan(codeFormats);
      } catch (error) {
        console.error("Error", error);
        _this0.stopScan();
        // Antes esto quedaba solo en consola => el boton parecia "muerto".
        // Mostramos la causa real (plugin no disponible, permiso, etc.).
        const detalle = error && error.message ? error.message : JSON.stringify(error);
        _this0.commonUtils.mensajeAlert('Escáner', 'No se pudo iniciar el escáner: ' + detalle);
      }
    })();
  }
  getContacts() {
    var _this1 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this1.loadingCtrl.create({
        message: 'Obteniendo contactos',
        spinner: 'bubbles'
      });
      loading.present();
      console.log('Obteniendo contactos...');
      try {
        const res = yield _this1.commonUtils.getContacts();
        if (res) {
          _this1.myContacts = res.contacts.map(contact => {
            var _contact$name, _contact$phones, _contact$image;
            return {
              'name': (_contact$name = contact.name) === null || _contact$name === void 0 ? void 0 : _contact$name.display,
              'phone': (_contact$phones = contact.phones) === null || _contact$phones === void 0 || (_contact$phones = _contact$phones[0]) === null || _contact$phones === void 0 ? void 0 : _contact$phones.number,
              'image': (_contact$image = contact.image) === null || _contact$image === void 0 ? void 0 : _contact$image.base64String
            };
          });
          _this1.filteredContacts = _this1.myContacts;
        }
        loading.dismiss();
        if (res) _this1.setModal(true);
      } catch (error) {
        loading.dismiss();
        _this1.setModal(false);
        console.error('Error en getContacts', error);
        const message = error.message || 'No se pueden mostrar contactos';
        _this1.commonUtils.mensajeAlert('Error', message);
      }
    })();
  }
  setModal(isOpen) {
    this.isModalOpen = isOpen;
  }
  searchContact($event) {
    this.filteredContacts = this.commonUtils.searchContact($event, this.myContacts);
  }
  selectContact(contact) {
    const onlyNumbers = contact.replace(/\D/g, '').slice(-10);
    this.formDatos.get("referencia").setValue(onlyNumbers);
    this.formDatos.get("referencia-2").setValue(onlyNumbers);
    this.setModal(false);
  }
  /**
   * Revisar validaciones de campos y setearlos en form
   * @param campo Campos del producto o servicio
   * @returns Validaciones
   */
  obtenerValidacionCampo(campo) {
    let validaciones = [];
    if (campo.Obligatorio == 1) validaciones.push(_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required);
    if (campo.Max > 0) validaciones.push(_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.maxLength(parseInt(campo.Max)));
    if (campo.Min > 0) validaciones.push(_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.minLength(parseInt(campo.Min)));
    if (campo.Formato == 1) validaciones.push(_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.pattern(this.commonUtils.patternPhone));
    if (campo.Formato == 3) validaciones.push(_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.pattern(this.commonUtils.EMAILPATTERN));
    return validaciones;
  }
  callDinamicFunction(name, params) {
    if (!this[name]) return;
    if (params.target.value.length == 10) console.log("Son 10 Digitos");
    return this[name](params);
  }
  consultarReferencia() {
    var _this10 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const nameRef = _this10.carrier.Campos[0].Nombre;
      const formData = _this10.formDatos.value;
      formData.product = formData.product || _this10.codeProduct;
      if (!formData.referencia) {
        return _this10.commonUtils.mensajeAlert('Referencia', 'Ingrese un numero para consultar el Saldo.');
      }
      if (formData.referencia.invalid) {
        return _this10.commonUtils.mensajeAlert('Referencia', 'La referencia debe ser correcta.');
      }
      if (_this10.carrier.Campos[0].iniCero == '0' && formData.referencia[0] == '0') {
        return _this10.commonUtils.mensajeAlert('Validación', `Tu ${nameRef} no puede iniciar con 0`);
      }
      if (formData.referencia != formData['referencia-2']) {
        return _this10.commonUtils.mensajeAlert('Validación', `Los ${nameRef} son diferentes`);
      }
      if (!formData.product) {
        return _this10.commonUtils.mensajeAlert('Producto', 'El producto es obligatorio.');
      }
      const loading = yield _this10.loadingCtrl.create({
        message: 'Consultando Saldo',
        spinner: 'bubbles'
      });
      yield loading.present();
      try {
        const [key, nip, idCarr] = yield Promise.all([_this10.storage.get('key'), _this10.storage.get('nipc'), _this10.storage.get('idCarr')]);
        const params = {
          key,
          nip,
          carrier: idCarr,
          producto: formData.product,
          referencia: formData.referencia
        };
        const uri = _this10.commonUtils.buildQueryParams(params);
        const result = yield _this10.authService.postData(uri, 'consultarSaldo');
        _this10.saldoConsultado = true;
        _this10.refConsultada = formData.referencia;
        yield loading.dismiss();
        console.log("consultadoSaldo", result);
        if (!result) throw new Error('No se pudo consultar el saldo');
        if (!result.success) {
          _this10.disabledAmmount = false;
          _this10.formDatos.get('ammountSale').setValue(0);
          const error = result.error || result.code;
          const message = `Error ${error} <br> ${result.message} <br> intentalo de nuevo o ingresa la información manualmente para continuar.`;
          _this10.commonUtils.mensajeAlert('Consulta', message);
          return;
        }
        _this10.saldoGet = result.data.saldo;
        _this10.formDatos.get('ammountSale').setValue(result.data.saldo);
        _this10.consultaHidden = true;
        _this10.disabledAmmount = _this10.carrier.pagoTotal == '1';
      } catch (error) {
        loading.dismiss();
        console.error("Error", error);
        // Si la consulta no responde, se permite capturar el monto a mano, igual que con success=false o respuesta vacía.
        _this10.saldoConsultado = true;
        _this10.refConsultada = formData.referencia;
        _this10.disabledAmmount = false;
        _this10.formDatos.get('ammountSale').setValue(0);
        const causa = error && error.message ? String(error.message).replace(/[.\s]+$/, '') : 'Ocurrió un error al consultar el saldo';
        const message = `${causa}. Intenta de nuevo o ingresa el monto manualmente.`;
        _this10.commonUtils.mensajeAlert('Error consulta', message);
      }
    })();
  }
  /**
   * @description Valida el codigo de barras escaneado
   * @param objScan Objeto con la información del codigo de barras
  */
  validarScanApi(objScan) {
    var _this11 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      (yield _this11.loadingF).present();
      console.log("CodigoEscaneado", objScan);
      const [key, nip, idCarrier] = yield Promise.all([_this11.storage.get('key'), _this11.storage.get('nipc'), _this11.storage.get('idCarr')]);
      const isPhone = _this11.carrier.CategoriaID == "1" || _this11.carrier.CategoriaID == "2";
      try {
        const params = {
          key,
          nip,
          idCarrier,
          text: objScan.displayValue,
          format: objScan.format,
          ...(isPhone && {
            isPhone
          })
        };
        const uri = _this11.commonUtils.buildQueryParams(params);
        const result = yield _this11.authService.postData(uri, 'validarBarcodeMode');
        console.log("validarScanApi", result);
        if (!result.success) {
          (yield _this11.loadingF).dismiss();
          _this11.commonUtils.mensajeAlert('Respuesta', result.message);
          return;
        }
        _this11.validarScanResult(result.scan.toString());
      } catch (error) {
        console.error("Error", error);
        (yield _this11.loadingF).dismiss();
        _this11.formDatos.get("referencia").setValue("");
        _this11.formDatos.get("referencia-2").setValue("");
        const message = error.message ? error.message : 'Ocurrio un error al validar el codigo de barras';
        _this11.commonUtils.mensajeAlert('Ups... ocurrio un error', message);
      }
    })();
  }
  validarScanResult(scanResult) {
    var _this12 = this;
    this.formDatos.get("referencia").setValue("");
    this.formDatos.get("referencia-2").setValue("");
    // Validar si contiene letras la respuesta
    const letras = scanResult.split('').some(letra => this.letras.includes(letra));
    // Cambiar tipo de campo si es necesario
    this.camposData.forEach(campo => {
      if (campo.Campo.includes("referencia")) {
        if (this.carrier.Campos[0].Max < scanResult.length) {
          campo.Max = scanResult.length;
          console.log("CAMPOS:");
        }
        if (letras && campo.Formato !== 2) {
          console.log("CAMPOS_IF:");
          campo.Formato = 2;
        }
      }
    });
    // Cambiar validación de longitud de la captura del codigo
    if (this.carrier.Campos[0].Max < scanResult.length) {
      const validatorsRef = [_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.minLength(this.carrier.Campos[0].Min), _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.maxLength(scanResult.length)];
      this.formDatos.get("referencia").setValidators(validatorsRef);
      this.formDatos.get("referencia-2").setValidators(validatorsRef);
      this.formDatos.updateValueAndValidity();
    }
    setTimeout(/*#__PURE__*/(0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      (yield _this12.loadingF).dismiss();
      const referencia = _this12.formDatos.get("referencia");
      const referencia2 = _this12.formDatos.get("referencia-2");
      if (referencia && referencia2) {
        referencia.setValue(scanResult);
        referencia2.setValue(scanResult);
      } else alert("Error al insertar el código al campo de referencia.");
    }), 300);
  }
}
_DatosPage = DatosPage;
_DatosPage.ɵfac = function DatosPage_Factory(t) {
  return new (t || _DatosPage)(_angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_12__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_5__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_6__.MenuProvider), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_12__.ModalController), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_7__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.Platform), _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdirectiveInject"](_angular_router__WEBPACK_IMPORTED_MODULE_13__.ActivatedRoute));
};
_DatosPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdefineComponent"]({
  type: _DatosPage,
  selectors: [["app-datos"]],
  viewQuery: function DatosPage_Query(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵviewQuery"](_c0, 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵviewQuery"](_c1, 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵviewQuery"](_c2, 5);
    }
    if (rf & 2) {
      let _t;
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵloadQuery"]()) && (ctx.formViewToUse = _t.first);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵloadQuery"]()) && (ctx.select = _t.first);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵloadQuery"]()) && (ctx.myInput = _t.first);
    }
  },
  decls: 53,
  vars: 16,
  consts: [["select", ""], ["datosformView", ""], [1, "container-header"], ["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start", 3, "click"], ["defaultHref", "", "text", "", 3, "click"], ["slot", "primary", 3, "click"], ["auto-hide", "false", "color", "royal", 3, "click"], ["slot", "", 1, "logo-small", "ion-text-center"], ["alt", "Logo", 1, "logo-white", 3, "src"], ["id", "datos-list12", 1, "pt-home"], [1, "ion-no-margin", "ion-margin-horizontal", "card", "ion-padding-horizontal", "small"], [1, "small"], ["lines", "none", "color", "none", "id", "datos-list-item30", 1, "ion-text-center", "carriers"], ["size", "12"], ["style", "max-height: 50px", "alt", "Logo del operador", 3, "src", 4, "ngIf"], [2, "font-weight", "bold"], ["lines", "none", "id", "scan", 1, "ion-text-center", "nobg"], [3, "hidden"], ["outline", "", "fill", "outline", 3, "click", "color"], ["name", "barcode-outline", 1, "me-2"], ["outline", "", "fill", "outline", "aria-label", "Contactos", 3, "click", "color"], ["slot", "icon-only", "name", "people-outline"], ["outline", "", "fill", "outline", "aria-label", "Favoritos", 3, "click", "color"], ["slot", "icon-only", "name", "star-outline"], [1, "margin-sm"], ["id", "datos-form8", 3, "formGroup"], ["class", "buildInput", 4, "ngIf"], [1, "buildInput", "ion-text-center"], ["class", "mx-15", 4, "ngIf"], [1, "pt-2"], ["expand", "block", 3, "ngClass", "click", 4, "ngIf"], [1, "buildInput"], ["size", "12", "class", "boxshadow", 4, "ngFor", "ngForOf"], [1, "pt-4", "mleft"], ["slot", "fixed", "vertical", "bottom", "horizontal", "end"], ["aria-label", "Ayuda", 3, "click"], ["name", "help"], [3, "didDismiss", "isOpen"], [1, "cancel-button-container", 3, "hidden"], ["color", "danger", "aria-label", "Cerrar", 3, "click"], ["slot", "icon-only", "name", "close-outline"], ["alt", "Logo del operador", 2, "max-height", "50px", 3, "src"], ["lines", "none", "id", "datos-select2", "class", "nobg", 3, "hidden", 4, "ngIf"], [4, "ngIf"], [4, "ngFor", "ngForOf"], ["class", "nobg", 3, "hidden", 4, "ngIf"], ["lines", "none", "id", "datos-select2", 1, "nobg", 3, "hidden"], ["name", "product", "okText", "Aceptar", "cancelText", "Cancelar", "interface", "action-sheet", "formControlName", "product", "text-center", "", "text-wrap", "", "placeholder", "Elige un producto", 1, "inputs", 2, "width", "100% !important", "max-width", "100% !important", "font-size", "105% !important", "font-weight", "bold", "align-content", "center", 3, "ionChange"], [3, "value", 4, "ngFor", "ngForOf"], [3, "value"], ["lines", "none", 4, "ngIf"], ["lines", "none"], ["class", "error-campo", 4, "ngIf"], [1, "error-campo"], ["contentId", "datosformView", 1, "nobg"], ["text-center", "", 2, "font-size", "170% !important", "font-weight", "bold", "align-items", "center", 3, "keypress", "keyup", "id", "type", "appSoloNumeros", "formControlName", "minlength", "maxlength", "placeholder"], ["slot", "start", 4, "ngIf"], ["slot", "start"], [1, "nobg", 3, "hidden"], ["aria-label", "Monto a pagar", "formControlName", "ammountSale", "minlength", "1", "maxlength", "12", "placeholder", "Monto a pagar", 1, "inputs", 2, "font-size", "170% !important", "font-weight", "bold", "align-content", "center", 3, "type", "disabled"], [1, "mx-15"], ["size", "7"], ["aria-label", "Saldo", "type", "text", "placeholder", "Saldo", "disabled", "true", 1, "inputs", 2, "font-size", "170% !important", "font-weight", "bold", "align-content", "center", "margin-top", "0px", 3, "value"], ["size", "5"], ["fill", "clear", "expand", "block", 3, "click", "ngClass"], ["lines", "none", 2, "padding", "0%"], ["expand", "block", 3, "click", "ngClass"], ["size", "12", 1, "boxshadow"], ["text-wrap", "", 1, "nobg", "small"], ["fixed", ""], ["size", "1"], ["color", "primary", "name", "checkbox-outline"], ["size", "11"], ["role", "button", "tabindex", "0", 1, "link-clickable", "u-enlace-accion", "u-enlace-en-linea", 3, "click"], ["color", "secondary", "md", "cash-outline"], ["color", "secondary", "name", "logo-usd"], ["color", "danger", "name", "timer"], ["color", "primary", "name", "information-circle"], [3, "click"], ["placeholder", "Buscar contacto", 3, "ionChange"], ["button", "true", "detail", "false", "class", "border-0", 3, "click", 4, "ngFor", "ngForOf"], ["button", "true", "detail", "false", 1, "border-0", 3, "click"], [3, "src", 4, "ngIf"], ["src", "assets/icon/user.png", 4, "ngIf"], [3, "src"], ["src", "assets/icon/user.png"], [1, "ion-text-center"]],
  template: function DatosPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](0, "ion-header", 2)(1, "ion-toolbar", 3)(2, "ion-buttons", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function DatosPage_Template_ion_buttons_click_2_listener() {
        return ctx.stopScan();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](3, "ion-back-button", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function DatosPage_Template_ion_back_button_click_3_listener() {
        return ctx.navCtrl.back();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](4, "ion-buttons", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function DatosPage_Template_ion_buttons_click_4_listener() {
        return ctx.stopScan();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](5, "ion-menu-button", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function DatosPage_Template_ion_menu_button_click_5_listener() {
        return ctx.showMenu();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](6, "div", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](7, "img", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](8, "ion-content")(9, "ion-list", 10)(10, "p", 11)(11, "ion-label", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](12);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](13, "ion-item", 13)(14, "ion-grid")(15, "ion-row")(16, "ion-col", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](17, DatosPage_img_17_Template, 1, 1, "img", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](18, "ion-col", 14)(19, "p", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](20);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()()()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](21, "ion-item", 17)(22, "ion-col", 18)(23, "ion-button", 19);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function DatosPage_Template_ion_button_click_23_listener() {
        return ctx.scanCode();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](24, "ion-icon", 20);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtext"](25, " Escanear ");
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](26, "ion-col", 18)(27, "ion-button", 21);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function DatosPage_Template_ion_button_click_27_listener() {
        return ctx.getContacts();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](28, "ion-icon", 22);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](29, "ion-col")(30, "ion-button", 23);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function DatosPage_Template_ion_button_click_30_listener() {
        return ctx.goToPage("/favorites");
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](31, "ion-icon", 24);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](32, "ion-grid", 25)(33, "ion-row")(34, "ion-col", 14)(35, "form", 26);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](36, DatosPage_div_36_Template, 7, 5, "div", 27);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](37, "div", 28);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](38, DatosPage_ion_row_38_Template, 7, 3, "ion-row", 29);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](39, "div", 30);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](40, DatosPage_ion_button_40_Template, 2, 1, "ion-button", 31);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](41, "div", 32);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](42, DatosPage_ion_col_42_Template, 39, 5, "ion-col", 33);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](43, "div", 34)(44, "div", 34);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](45, "ion-fab", 35)(46, "ion-fab-button", 36);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function DatosPage_Template_ion_fab_button_click_46_listener() {
        return ctx.helpAlert();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](47, "ion-icon", 37);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](48, "ion-modal", 38);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("didDismiss", function DatosPage_Template_ion_modal_didDismiss_48_listener() {
        return ctx.isModalOpen = false;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtemplate"](49, DatosPage_ng_template_49_Template, 11, 2, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementStart"](50, "div", 39)(51, "ion-button", 40);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵlistener"]("click", function DatosPage_Template_ion_button_click_51_listener() {
        return ctx.stopScan();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelement"](52, "ion-icon", 41);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵelementEnd"]()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](7);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵpropertyInterpolate"]("src", ctx.logoAPP, _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsanitizeUrl"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtextInterpolate"](ctx.PasosVenta);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx.carrier.Logotipo);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵtextInterpolate1"](" ", ctx.carrier.Nombre, " ");
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("hidden", ctx.scanHidden);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("color", ctx.application);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("hidden", ctx.contactHidden);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("color", ctx.application);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("color", ctx.application);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("formGroup", ctx.formDatos);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx.formDatos);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx.carrier.getSaldo == 1);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngIf", ctx.consultaHidden);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("ngForOf", ctx.itemss);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("isOpen", ctx.isModalOpen);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵproperty"]("hidden", !ctx.isScanning);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_14__.NgClass, _angular_common__WEBPACK_IMPORTED_MODULE_14__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_14__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_10__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_10__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.MinLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.MaxLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonAvatar, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonFab, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonFabButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonImg, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonList, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonMenuButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonSearchbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonSelect, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonSelectOption, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonModal, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.SelectValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonBackButton, _shared_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_8__.SoloNumerosDirective],
  styles: [".cancel-button-container[_ngcontent-%COMP%] {\n  visibility: visible;\n  display: flex;\n  justify-content: center;\n  align-items: flex-end;\n  position: absolute;\n  bottom: calc(20px + var(--ion-safe-area-bottom, 0px));\n  left: 0;\n  right: 0;\n}\n\n.container-header[_ngcontent-%COMP%] {\n  visibility: visible;\n}\n\n.link-clickable[_ngcontent-%COMP%] {\n  color: #007bff;\n  cursor: pointer;\n}\n\n.link-clickable[_ngcontent-%COMP%]:hover {\n  color: var(--ion-color-primary);\n}\n\n.link-clickable[_ngcontent-%COMP%]:active {\n  opacity: 0.7;\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvcGFnZXMvc2FsZXMvZGF0b3MvZGF0b3MucGFnZS5zY3NzIl0sIm5hbWVzIjpbXSwibWFwcGluZ3MiOiJBQUFBO0VBQ0UsbUJBQUE7RUFDQSxhQUFBO0VBQ0EsdUJBQUE7RUFDQSxxQkFBQTtFQUNBLGtCQUFBO0VBQ0EscURBQUE7RUFDQSxPQUFBO0VBQ0EsUUFBQTtBQUNGOztBQUVBO0VBQ0UsbUJBQUE7QUFDRjs7QUFFQTtFQUNFLGNBQUE7RUFDQSxlQUFBO0FBQ0Y7O0FBRUE7RUFDRSwrQkFBQTtBQUNGOztBQUVBO0VBQ0UsWUFBQTtBQUNGIiwic291cmNlc0NvbnRlbnQiOlsiLmNhbmNlbC1idXR0b24tY29udGFpbmVyIHtcbiAgdmlzaWJpbGl0eTogdmlzaWJsZTtcbiAgZGlzcGxheTogZmxleDtcbiAganVzdGlmeS1jb250ZW50OiBjZW50ZXI7XG4gIGFsaWduLWl0ZW1zOiBmbGV4LWVuZDtcbiAgcG9zaXRpb246IGFic29sdXRlO1xuICBib3R0b206IGNhbGMoMjBweCArIHZhcigtLWlvbi1zYWZlLWFyZWEtYm90dG9tLCAwcHgpKTtcbiAgbGVmdDogMDtcbiAgcmlnaHQ6IDA7XG59XG5cbi5jb250YWluZXItaGVhZGVyIHtcbiAgdmlzaWJpbGl0eTogdmlzaWJsZTtcbn1cblxuLmxpbmstY2xpY2thYmxlIHtcbiAgY29sb3I6ICMwMDdiZmY7XG4gIGN1cnNvcjogcG9pbnRlcjtcbn1cblxuLmxpbmstY2xpY2thYmxlOmhvdmVyIHtcbiAgY29sb3I6IHZhcigtLWlvbi1jb2xvci1wcmltYXJ5KTtcbn1cblxuLmxpbmstY2xpY2thYmxlOmFjdGl2ZSB7XG4gIG9wYWNpdHk6IDAuNztcbn1cblxuXG4iXSwic291cmNlUm9vdCI6IiJ9 */"]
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

/***/ }),

/***/ 41407:
/*!********************************************************************************!*\
  !*** ./node_modules/@capacitor-mlkit/barcode-scanning/dist/esm/definitions.js ***!
  \********************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   BarcodeFormat: () => (/* binding */ BarcodeFormat),
/* harmony export */   BarcodeValueType: () => (/* binding */ BarcodeValueType),
/* harmony export */   GoogleBarcodeScannerModuleInstallState: () => (/* binding */ GoogleBarcodeScannerModuleInstallState),
/* harmony export */   LensFacing: () => (/* binding */ LensFacing)
/* harmony export */ });
/**
 * @since 0.0.1
 */
var BarcodeFormat;
(function (BarcodeFormat) {
  /**
   * Only available on Android and iOS.
   *
   * @since 0.0.1
   */
  BarcodeFormat["Aztec"] = "AZTEC";
  /**
   * Only available on Android and iOS.
   *
   * @since 0.0.1
   */
  BarcodeFormat["Codabar"] = "CODABAR";
  /**
   * Only available on Android and iOS.
   *
   * @since 0.0.1
   */
  BarcodeFormat["Code39"] = "CODE_39";
  /**
   * Only available on Android and iOS.
   *
   * @since 0.0.1
   */
  BarcodeFormat["Code93"] = "CODE_93";
  /**
   * Only available on Android and iOS.
   *
   * @since 0.0.1
   */
  BarcodeFormat["Code128"] = "CODE_128";
  /**
   * Only available on Android and iOS.
   *
   * @since 0.0.1
   */
  BarcodeFormat["DataMatrix"] = "DATA_MATRIX";
  /**
   * Only available on Android and iOS.
   *
   * @since 0.0.1
   */
  BarcodeFormat["Ean8"] = "EAN_8";
  /**
   * Only available on Android and iOS.
   *
   * @since 0.0.1
   */
  BarcodeFormat["Ean13"] = "EAN_13";
  /**
   * Only available on Android and iOS.
   *
   * @since 0.0.1
   */
  BarcodeFormat["Itf"] = "ITF";
  /**
   * Only available on Android and iOS.
   *
   * @since 0.0.1
   */
  BarcodeFormat["Pdf417"] = "PDF_417";
  /**
   * Only available on Android and iOS.
   *
   * @since 0.0.1
   */
  BarcodeFormat["QrCode"] = "QR_CODE";
  /**
   * Only available on Android and iOS.
   *
   * @since 0.0.1
   */
  BarcodeFormat["UpcA"] = "UPC_A";
  /**
   * Only available on Android and iOS.
   *
   * @since 0.0.1
   */
  BarcodeFormat["UpcE"] = "UPC_E";
})(BarcodeFormat || (BarcodeFormat = {}));
/**
 * @since 0.0.1
 */
var BarcodeValueType;
(function (BarcodeValueType) {
  /**
   * @since 0.0.1
   */
  BarcodeValueType["CalendarEvent"] = "CALENDAR_EVENT";
  /**
   * @since 0.0.1
   */
  BarcodeValueType["ContactInfo"] = "CONTACT_INFO";
  /**
   * @since 0.0.1
   */
  BarcodeValueType["DriversLicense"] = "DRIVERS_LICENSE";
  /**
   * @since 0.0.1
   */
  BarcodeValueType["Email"] = "EMAIL";
  /**
   * @since 0.0.1
   */
  BarcodeValueType["Geo"] = "GEO";
  /**
   * @since 0.0.1
   */
  BarcodeValueType["Isbn"] = "ISBN";
  /**
   * @since 0.0.1
   */
  BarcodeValueType["Phone"] = "PHONE";
  /**
   * @since 0.0.1
   */
  BarcodeValueType["Product"] = "PRODUCT";
  /**
   * @since 0.0.1
   */
  BarcodeValueType["Sms"] = "SMS";
  /**
   * @since 0.0.1
   */
  BarcodeValueType["Text"] = "TEXT";
  /**
   * @since 0.0.1
   */
  BarcodeValueType["Url"] = "URL";
  /**
   * @since 0.0.1
   */
  BarcodeValueType["Wifi"] = "WIFI";
  /**
   * @since 0.0.1
   */
  BarcodeValueType["Unknown"] = "UNKNOWN";
})(BarcodeValueType || (BarcodeValueType = {}));
/**
 * @since 0.0.1
 */
var LensFacing;
(function (LensFacing) {
  /**
   * @since 0.0.1
   */
  LensFacing["Front"] = "FRONT";
  /**
   * @since 0.0.1
   */
  LensFacing["Back"] = "BACK";
})(LensFacing || (LensFacing = {}));
/**
 * @since 5.1.0
 */
var GoogleBarcodeScannerModuleInstallState;
(function (GoogleBarcodeScannerModuleInstallState) {
  /**
   * @since 5.1.0
   */
  GoogleBarcodeScannerModuleInstallState[GoogleBarcodeScannerModuleInstallState["UNKNOWN"] = 0] = "UNKNOWN";
  /**
   * @since 5.1.0
   */
  GoogleBarcodeScannerModuleInstallState[GoogleBarcodeScannerModuleInstallState["PENDING"] = 1] = "PENDING";
  /**
   * @since 5.1.0
   */
  GoogleBarcodeScannerModuleInstallState[GoogleBarcodeScannerModuleInstallState["DOWNLOADING"] = 2] = "DOWNLOADING";
  /**
   * @since 5.1.0
   */
  GoogleBarcodeScannerModuleInstallState[GoogleBarcodeScannerModuleInstallState["CANCELED"] = 3] = "CANCELED";
  /**
   * @since 5.1.0
   */
  GoogleBarcodeScannerModuleInstallState[GoogleBarcodeScannerModuleInstallState["COMPLETED"] = 4] = "COMPLETED";
  /**
   * @since 5.1.0
   */
  GoogleBarcodeScannerModuleInstallState[GoogleBarcodeScannerModuleInstallState["FAILED"] = 5] = "FAILED";
  /**
   * @since 5.1.0
   */
  GoogleBarcodeScannerModuleInstallState[GoogleBarcodeScannerModuleInstallState["INSTALLING"] = 6] = "INSTALLING";
  /**
   * @since 5.1.0
   */
  GoogleBarcodeScannerModuleInstallState[GoogleBarcodeScannerModuleInstallState["DOWNLOAD_PAUSED"] = 7] = "DOWNLOAD_PAUSED";
})(GoogleBarcodeScannerModuleInstallState || (GoogleBarcodeScannerModuleInstallState = {}));

/***/ }),

/***/ 89265:
/*!**************************************************************************!*\
  !*** ./node_modules/@capacitor-mlkit/barcode-scanning/dist/esm/index.js ***!
  \**************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   BarcodeFormat: () => (/* reexport safe */ _definitions__WEBPACK_IMPORTED_MODULE_1__.BarcodeFormat),
/* harmony export */   BarcodeScanner: () => (/* binding */ BarcodeScanner),
/* harmony export */   BarcodeValueType: () => (/* reexport safe */ _definitions__WEBPACK_IMPORTED_MODULE_1__.BarcodeValueType),
/* harmony export */   GoogleBarcodeScannerModuleInstallState: () => (/* reexport safe */ _definitions__WEBPACK_IMPORTED_MODULE_1__.GoogleBarcodeScannerModuleInstallState),
/* harmony export */   LensFacing: () => (/* reexport safe */ _definitions__WEBPACK_IMPORTED_MODULE_1__.LensFacing)
/* harmony export */ });
/* harmony import */ var _capacitor_core__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! @capacitor/core */ 14070);
/* harmony import */ var _definitions__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./definitions */ 41407);

const BarcodeScanner = (0,_capacitor_core__WEBPACK_IMPORTED_MODULE_0__.registerPlugin)('BarcodeScanner', {
  web: () => __webpack_require__.e(/*! import() */ "node_modules_capacitor-mlkit_barcode-scanning_dist_esm_web_js").then(__webpack_require__.bind(__webpack_require__, /*! ./web */ 92691)).then(m => new m.BarcodeScannerWeb())
});



/***/ })

}]);
//# sourceMappingURL=src_app_pages_sales_datos_datos_module_ts.js.map