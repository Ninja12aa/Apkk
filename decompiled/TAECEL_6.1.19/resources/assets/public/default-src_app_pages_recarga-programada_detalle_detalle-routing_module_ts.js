"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["default-src_app_pages_recarga-programada_detalle_detalle-routing_module_ts"],{

/***/ 68590:
/*!****************************************************************************!*\
  !*** ./src/app/pages/recarga-programada/detalle/detalle-routing.module.ts ***!
  \****************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DetallePageRoutingModule: () => (/* binding */ DetallePageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _detalle_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./detalle.page */ 22064);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _DetallePageRoutingModule;




const routes = [{
  path: '',
  component: _detalle_page__WEBPACK_IMPORTED_MODULE_0__.DetallePage
}];
class DetallePageRoutingModule {}
_DetallePageRoutingModule = DetallePageRoutingModule;
_DetallePageRoutingModule.ɵfac = function DetallePageRoutingModule_Factory(t) {
  return new (t || _DetallePageRoutingModule)();
};
_DetallePageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _DetallePageRoutingModule
});
_DetallePageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](DetallePageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 22064:
/*!******************************************************************!*\
  !*** ./src/app/pages/recarga-programada/detalle/detalle.page.ts ***!
  \******************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DetallePage: () => (/* binding */ DetallePage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var rxjs__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! rxjs */ 10819);
/* harmony import */ var rxjs_operators__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! rxjs/operators */ 33900);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var date_fns__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! date-fns */ 30417);
/* harmony import */ var date_fns__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! date-fns */ 18973);
/* harmony import */ var date_fns__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! date-fns */ 58266);
/* harmony import */ var date_fns__WEBPACK_IMPORTED_MODULE_14__ = __webpack_require__(/*! date-fns */ 68266);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_15__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_17__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_16__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var src_app_services_api_api_service__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/api/api.service */ 46929);
/* harmony import */ var src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/utils/menu */ 13562);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_18__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _shared_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! ../../../shared/solo-numeros.directive */ 52548);

var _DetallePage;















const _c0 = ["popover"];
const _c1 = ["popover1"];
const _c2 = ["popover2"];
function DetallePage_ion_row_10_ion_select_option_7_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-select-option", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const item_r4 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵpropertyInterpolate"]("value", item_r4.ID);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](item_r4.Nombre);
  }
}
function DetallePage_ion_row_10_ion_item_8_Template(rf, ctx) {
  if (rf & 1) {
    const _r5 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-item", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function DetallePage_ion_row_10_ion_item_8_Template_ion_item_click_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r5);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r2.popoverCarrier($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](1, "ion-label", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](2, "Selecciona la compa\u00F1\u00EDa");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](3, "ion-input", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("disabled", ctx_r2.disableForm);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵpropertyInterpolate"]("value", ctx_r2.carrierText);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("disabled", true);
  }
}
function DetallePage_ion_row_10_div_9_div_1_ion_item_1_ion_select_option_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-select-option", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const item_r7 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵpropertyInterpolate2"]("value", "", item_r7.Codigo, "|", item_r7.Monto, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"]("$", item_r7.Monto, "");
  }
}
function DetallePage_ion_row_10_div_9_div_1_ion_item_1_ion_note_5_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-note", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1, " Selecciona un monto ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
}
function DetallePage_ion_row_10_div_9_div_1_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-item", 16)(1, "ion-label", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](2, "Seleccione un monto");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](3, "ion-select", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](4, DetallePage_ion_row_10_div_9_div_1_ion_item_1_ion_select_option_4_Template, 2, 4, "ion-select-option", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](5, DetallePage_ion_row_10_div_9_div_1_ion_item_1_ion_note_5_Template, 2, 0, "ion-note", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("disabled", ctx_r2.disableForm);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngForOf", ctx_r2.productsByCarrier);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.progForm.controls["producto"].touched);
  }
}
function DetallePage_ion_row_10_div_9_div_1_ion_item_2_ion_note_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-note", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1, " Ingresa un monto valido ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
}
function DetallePage_ion_row_10_div_9_div_1_ion_item_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-item", 16)(1, "ion-label", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](2, "Ingresa un monto");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](3, "ion-input", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](4, DetallePage_ion_row_10_div_9_div_1_ion_item_2_ion_note_4_Template, 2, 0, "ion-note", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("disabled", ctx_r2.disableForm);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.progForm.controls["monto"].errors && ctx_r2.progForm.controls["monto"].touched);
  }
}
function DetallePage_ion_row_10_div_9_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "div");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](1, DetallePage_ion_row_10_div_9_div_1_ion_item_1_Template, 6, 3, "ion-item", 33)(2, DetallePage_ion_row_10_div_9_div_1_ion_item_2_Template, 5, 2, "ion-item", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.productsByCarrier[0].Monto != "0.00");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.productsByCarrier[0].Monto == "0.00");
  }
}
function DetallePage_ion_row_10_div_9_ion_select_option_6_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-select-option", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const item_r8 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵpropertyInterpolate"]("value", item_r8.status);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](item_r8.descripcion);
  }
}
function DetallePage_ion_row_10_div_9_ion_note_11_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-note", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1, " Ingresa una referencia valida ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
}
function DetallePage_ion_row_10_div_9_Template(rf, ctx) {
  if (rf & 1) {
    const _r6 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "div");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](1, DetallePage_ion_row_10_div_9_div_1_Template, 3, 2, "div", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](2, "ion-item", 16)(3, "ion-label", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](4, "Frecuencia");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](5, "ion-select", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("ionChange", function DetallePage_ion_row_10_div_9_Template_ion_select_ionChange_5_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r6);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r2.selectFrecuecia());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](6, DetallePage_ion_row_10_div_9_ion_select_option_6_Template, 2, 2, "ion-select-option", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](7, "ion-item", 16)(8, "ion-label", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](9);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](10, "ion-input", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](11, DetallePage_ion_row_10_div_9_ion_note_11_Template, 2, 0, "ion-note", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.productsByCarrier[0]);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("disabled", ctx_r2.disableForm);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngForOf", ctx_r2.frecuencias);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("disabled", ctx_r2.disableForm);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx_r2.nombreRef);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵpropertyInterpolate1"]("placeholder", "Ingrese ", ctx_r2.nombreRef, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵpropertyInterpolate"]("minlength", ctx_r2.campos[0].Min);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵpropertyInterpolate"]("maxlength", ctx_r2.campos[0].Max);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("type", (ctx_r2.campos[0] == null ? null : ctx_r2.campos[0].Formato) == 1 ? "tel" : "text")("appSoloNumeros", (ctx_r2.campos[0] == null ? null : ctx_r2.campos[0].Formato) == 1);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵattribute"]("aria-label", "Ingrese " + ctx_r2.nombreRef);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.progForm.controls["referencia"].errors && ctx_r2.progForm.controls["referencia"].touched);
  }
}
function DetallePage_ion_row_10_div_10_ion_item_1_ion_select_option_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-select-option", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const day_r10 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵpropertyInterpolate"]("value", day_r10);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](day_r10);
  }
}
function DetallePage_ion_row_10_div_10_ion_item_1_ion_note_5_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-note", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1, " Selecciona un d\u00EDa del mes ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
}
function DetallePage_ion_row_10_div_10_ion_item_1_ion_note_6_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-note", 41)(1, "ion-text", 42);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](2, "*");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](3, " Nota: si el mes no cuenta con el d\u00EDa 29, 30 o 31, se tomara el ultimo dia del mes. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
}
function DetallePage_ion_row_10_div_10_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-item", 16)(1, "ion-label", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](2, "D\u00EDa del mes");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](3, "ion-select", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](4, DetallePage_ion_row_10_div_10_ion_item_1_ion_select_option_4_Template, 2, 2, "ion-select-option", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](5, DetallePage_ion_row_10_div_10_ion_item_1_ion_note_5_Template, 2, 0, "ion-note", 32)(6, DetallePage_ion_row_10_div_10_ion_item_1_ion_note_6_Template, 4, 0, "ion-note", 40);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("disabled", ctx_r2.disableForm);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngForOf", ctx_r2.daysInMonth);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.progForm.controls["diaMes"].errors && ctx_r2.progForm.controls["diaMes"].touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.progForm.value.diaMes > 28);
  }
}
function DetallePage_ion_row_10_div_10_ion_item_2_ion_select_option_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-select-option", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const day_r11 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵpropertyInterpolate"]("value", day_r11);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](day_r11);
  }
}
function DetallePage_ion_row_10_div_10_ion_item_2_ion_note_5_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-note", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1, " Selecciona un d\u00EDa de la primer quincena ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
}
function DetallePage_ion_row_10_div_10_ion_item_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-item", 16)(1, "ion-label", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](2, "Dia Primer Quincena");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](3, "ion-select", 43);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](4, DetallePage_ion_row_10_div_10_ion_item_2_ion_select_option_4_Template, 2, 2, "ion-select-option", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](5, DetallePage_ion_row_10_div_10_ion_item_2_ion_note_5_Template, 2, 0, "ion-note", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("disabled", ctx_r2.disableForm);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngForOf", ctx_r2.primerQuincena);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.progForm.controls["diaQ1"].errors && ctx_r2.progForm.controls["diaQ1"].touched);
  }
}
function DetallePage_ion_row_10_div_10_ion_item_3_ion_select_option_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-select-option", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const day_r12 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵpropertyInterpolate"]("value", day_r12);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](day_r12);
  }
}
function DetallePage_ion_row_10_div_10_ion_item_3_ion_note_5_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-note", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1, " Selecciona un d\u00EDa de la segunda quincena ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
}
function DetallePage_ion_row_10_div_10_ion_item_3_ion_note_6_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-note", 41)(1, "ion-text", 42);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](2, "*");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](3, " Nota: si el mes no cuenta con el d\u00EDa 29, 30 o 31, se tomara el ultimo dia del mes. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
}
function DetallePage_ion_row_10_div_10_ion_item_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-item", 16)(1, "ion-label", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](2, "Dia Segunda Quincena");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](3, "ion-select", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](4, DetallePage_ion_row_10_div_10_ion_item_3_ion_select_option_4_Template, 2, 2, "ion-select-option", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](5, DetallePage_ion_row_10_div_10_ion_item_3_ion_note_5_Template, 2, 0, "ion-note", 32)(6, DetallePage_ion_row_10_div_10_ion_item_3_ion_note_6_Template, 4, 0, "ion-note", 40);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("disabled", ctx_r2.disableForm);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngForOf", ctx_r2.segundaQuincena);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.progForm.controls["diaQ2"].errors && ctx_r2.progForm.controls["diaQ2"].touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.progForm.value.diaQ2 > 28);
  }
}
function DetallePage_ion_row_10_div_10_ion_item_4_ion_select_option_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-select-option", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const day_r13 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵpropertyInterpolate"]("value", day_r13.id);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](day_r13.name);
  }
}
function DetallePage_ion_row_10_div_10_ion_item_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-item", 16)(1, "ion-label", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](2, "D\u00EDa de la semana");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](3, "ion-select", 45);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](4, DetallePage_ion_row_10_div_10_ion_item_4_ion_select_option_4_Template, 2, 2, "ion-select-option", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("disabled", ctx_r2.disableForm);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngForOf", ctx_r2.daysInWeek);
  }
}
function DetallePage_ion_row_10_div_10_ion_item_9_Template(rf, ctx) {
  if (rf & 1) {
    const _r14 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-item", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function DetallePage_ion_row_10_div_10_ion_item_9_Template_ion_item_click_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r14);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](3);
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r2.popoverDate($event, "end"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](1, "ion-label", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](2, "Fecha de termino");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](3, "ion-input", 46);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("disabled", ctx_r2.disableForm);
  }
}
function DetallePage_ion_row_10_div_10_Template(rf, ctx) {
  if (rf & 1) {
    const _r9 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "div");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](1, DetallePage_ion_row_10_div_10_ion_item_1_Template, 7, 4, "ion-item", 33)(2, DetallePage_ion_row_10_div_10_ion_item_2_Template, 6, 3, "ion-item", 33)(3, DetallePage_ion_row_10_div_10_ion_item_3_Template, 7, 4, "ion-item", 33)(4, DetallePage_ion_row_10_div_10_ion_item_4_Template, 5, 2, "ion-item", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](5, "ion-item", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function DetallePage_ion_row_10_div_10_Template_ion_item_click_5_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r9);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r2.popoverDate($event, "init"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](6, "ion-label", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](7, "Fecha de inicio");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](8, "ion-input", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](9, DetallePage_ion_row_10_div_10_ion_item_9_Template, 4, 1, "ion-item", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](10, "ion-item", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function DetallePage_ion_row_10_div_10_Template_ion_item_click_10_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r9);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r2.popoverDate($event, "init"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](11, "ion-label", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](12, "Hora");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](13, "ion-input", 38);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.selectedFrecuencia == 1);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.selectedFrecuencia == 2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.selectedFrecuencia == 2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.selectedFrecuencia == 3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("disabled", ctx_r2.disableForm);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.selectedFrecuencia != 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("disabled", ctx_r2.disableForm);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("readonly", true);
  }
}
function DetallePage_ion_row_10_ion_col_15_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-col", 22)(1, "ion-label", 23)(2, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"]("Fecha programada ", ctx_r2.dataRecarga.fechaProg, "");
  }
}
function DetallePage_ion_row_10_ion_col_16_Template(rf, ctx) {
  if (rf & 1) {
    const _r15 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-col", 47)(1, "ion-button", 48);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function DetallePage_ion_row_10_ion_col_16_Template_ion_button_click_1_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r15);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r2.gestionActions(1));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("disabled", ctx_r2.guardando);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx_r2.btn1);
  }
}
function DetallePage_ion_row_10_ion_col_17_Template(rf, ctx) {
  if (rf & 1) {
    const _r16 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-col", 47)(1, "ion-button", 49);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function DetallePage_ion_row_10_ion_col_17_Template_ion_button_click_1_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r16);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r2.gestionActions(2));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("color", ctx_r2.btn2 == "Cancelar programaci\u00F3n" ? "danger" : "primary")("fill", ctx_r2.btn2 == "Cancelar programaci\u00F3n" ? "outline" : "solid")("disabled", ctx_r2.progForm.invalid || ctx_r2.guardando);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx_r2.btn2);
  }
}
function DetallePage_ion_row_10_Template(rf, ctx) {
  if (rf & 1) {
    const _r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-row", 14)(1, "ion-col")(2, "form", 15)(3, "ion-item", 16)(4, "ion-label", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](5, "Selecciona tipo de venta");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](6, "ion-select", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("ionChange", function DetallePage_ion_row_10_Template_ion_select_ionChange_6_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r2);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r2.getCarriers());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](7, DetallePage_ion_row_10_ion_select_option_7_Template, 2, 2, "ion-select-option", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](8, DetallePage_ion_row_10_ion_item_8_Template, 4, 3, "ion-item", 20)(9, DetallePage_ion_row_10_div_9_Template, 12, 13, "div", 21)(10, DetallePage_ion_row_10_div_10_Template, 14, 8, "div", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](11, "ion-col", 22)(12, "ion-label", 23)(13, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](14);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](15, DetallePage_ion_row_10_ion_col_15_Template, 4, 1, "ion-col", 24)(16, DetallePage_ion_row_10_ion_col_16_Template, 3, 2, "ion-col", 25)(17, DetallePage_ion_row_10_ion_col_17_Template, 3, 4, "ion-col", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("formGroup", ctx_r2.progForm);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("disabled", ctx_r2.disableForm);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngForOf", ctx_r2.categorias);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.carriersByCat.length > 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.enableRef && ctx_r2.productsByCarrier.length > 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.enableFreq);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"]("Recarga ", ctx_r2.dataRecarga.status, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.dataRecarga.fechaProg);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.isActiveActions);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r2.isActiveActions);
  }
}
function DetallePage_ng_template_13_ion_item_2_Template(rf, ctx) {
  if (rf & 1) {
    const _r17 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-item", 52);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function DetallePage_ng_template_13_ion_item_2_Template_ion_item_click_0_listener() {
      const item_r18 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r17).$implicit;
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r2.selectCarrier(item_r18));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](1, "img", 53);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const item_r18 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵpropertyInterpolate"]("src", item_r18.Logotipo, _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵsanitizeUrl"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"](" ", item_r18.Nombre, " ");
  }
}
function DetallePage_ng_template_13_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-content", 50)(1, "ion-list");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](2, DetallePage_ng_template_13_ion_item_2_Template, 3, 2, "ion-item", 51);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngForOf", ctx_r2.carriersByCat);
  }
}
function DetallePage_ng_template_17_Template(rf, ctx) {
  if (rf & 1) {
    const _r19 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-datetime", 54);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("ionChange", function DetallePage_ng_template_17_Template_ion_datetime_ionChange_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r19);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r2.selectDate($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](1, "span", 55);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](2, "Hora:");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("min", ctx_r2.minDate)("max", ctx_r2.maxDate)("showDefaultButtons", true);
  }
}
function DetallePage_ng_template_20_Template(rf, ctx) {
  if (rf & 1) {
    const _r20 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-datetime", 56, 3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("ionChange", function DetallePage_ng_template_20_Template_ion_datetime_ionChange_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r20);
      const date_r21 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵreference"](1);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r2.selectDateFin(date_r21.value));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("min", ctx_r2.minDate)("max", ctx_r2.maxDate);
  }
}
class DetallePage {
  constructor(authService, storage, commonUtils, loadingCtrl, formBuilder, activateRoute, alertCtrl, platform, api, menuProvider) {
    this.authService = authService;
    this.storage = storage;
    this.commonUtils = commonUtils;
    this.loadingCtrl = loadingCtrl;
    this.formBuilder = formBuilder;
    this.activateRoute = activateRoute;
    this.alertCtrl = alertCtrl;
    this.platform = platform;
    this.api = api;
    this.menuProvider = menuProvider;
    this.destroy$ = new rxjs__WEBPACK_IMPORTED_MODULE_8__.Subject();
    this.carriersByCat = [];
    this.products = [];
    this.productsByCarrier = [];
    this.progForm = new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormGroup({});
    this.isOpen = false;
    this.isOpen1 = false;
    this.isOpen2 = false;
    this.carrierText = 'Selecciona un carrier';
    this.isFirstExecution = true;
    this.enableFreq = false;
    this.enableRef = false;
    this.minDate = new Date().toISOString();
    this.maxDate = new Date(new Date().setFullYear(new Date().getFullYear() + 1)).toISOString();
    this.typeDate = 'init';
    this.daysInMonth = ['01', '02', '03', '04', '05', '06', '07', '08', '09', '10', '11', '12', '13', '14', '15', '16', '17', '18', '19', '20', '21', '22', '23', '24', '25', '26', '27', '28', '29', '30', '31'];
    this.primerQuincena = ['01', '02', '03', '04', '05', '06', '07', '08', '09', '10', '11', '12', '13', '14', '15'];
    this.segundaQuincena = ['16', '17', '18', '19', '20', '21', '22', '23', '24', '25', '26', '27', '28', '29', '30', '31'];
    this.daysInWeek = [{
      id: 0,
      name: 'Domingo'
    }, {
      id: 1,
      name: 'Lunes'
    }, {
      id: 2,
      name: 'Martes'
    }, {
      id: 3,
      name: 'Miércoles'
    }, {
      id: 4,
      name: 'Jueves'
    }, {
      id: 5,
      name: 'Viernes'
    }, {
      id: 6,
      name: 'Sábado'
    }];
    this.validationsRef = [];
    this.isLoading = true;
    this.btn1 = '';
    this.btn2 = '';
    this.isActiveActions = false;
    this.disableForm = true;
    this.guardando = false;
  }
  showMenu() {
    this.menuProvider.showMenu();
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        _this.isLoading = true;
        _this.activateRoute.queryParams.pipe((0,rxjs_operators__WEBPACK_IMPORTED_MODULE_10__.takeUntil)(_this.destroy$)).subscribe({
          next: params => {
            // console.log('params', params);
            if (params) _this.dataRecarga = params;
          },
          error: e => console.error(e)
        });
        loading.present();
        yield _this.getProductos();
        loading.dismiss();
        _this.carriersByCat = _this.carriers.filter(carrier => carrier.CategoriaID == _this.dataRecarga.categoria);
        _this.selectCarrier({
          ID: _this.dataRecarga.carrierID,
          Nombre: _this.dataRecarga.carrier
        });
        const fechaIni = (0,date_fns__WEBPACK_IMPORTED_MODULE_11__["default"])((0,date_fns__WEBPACK_IMPORTED_MODULE_12__["default"])(_this.dataRecarga.fechaIni, 'yyyy-MM-dd', new Date()), 'dd-MM-yyyy');
        _this.progForm = _this.formBuilder.group({
          categoria: [_this.dataRecarga.categoria, [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]],
          carrier: [_this.carrierText, [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]],
          fecha: [fechaIni, [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]],
          hora: [_this.dataRecarga.hora, [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]],
          referencia: [_this.dataRecarga.referencia, _this.validationsRef],
          frecuencia: [_this.dataRecarga.periodoID, [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]]
        });
        _this.selectFrecuecia(true);
        _this.addMontosForm(true);
        _this.getActions();
        _this.getDateCurrent();
        _this.isLoading = false;
      } catch (error) {
        console.error('Error en ngOnInit detalle', error);
        loading.dismiss();
        _this.isLoading = false;
      }
    })();
  }
  ngOnDestroy() {
    this.destroy$.next();
    this.destroy$.complete();
  }
  getDateCurrent() {
    const currentDate = new Date();
    currentDate.setMinutes(currentDate.getMinutes() + 15);
    const year = currentDate.getFullYear();
    const month = ('0' + (currentDate.getMonth() + 1)).slice(-2);
    const day = ('0' + currentDate.getDate()).slice(-2);
    const hours = ('0' + currentDate.getHours()).slice(-2);
    const minutes = ('0' + currentDate.getMinutes()).slice(-2);
    const seconds = ('0' + currentDate.getSeconds()).slice(-2);
    this.minDate = `${year}-${month}-${day}T${hours}:${minutes}:${seconds}`;
  }
  getActions() {
    switch (this.dataRecarga.statusID) {
      case '0':
        this.btn1 = 'Activar recarga';
        this.btn2 = 'Guardar cambios';
        break;
      case '1':
      case '2':
        this.btn1 = this.dataRecarga.statusID === '1' ? 'Pausar recarga' : 'Reanudar recarga';
        this.btn2 = 'Cancelar programación';
        break;
    }
    this.isActiveActions = this.dataRecarga.statusID <= 2;
    this.disableForm = this.dataRecarga.statusID > 0;
  }
  gestionActions(btnNumber) {
    if (btnNumber == 1) {
      if (this.btn1 == 'Activar recarga') this.editProg(1);else if (this.btn1 == 'Pausar recarga') this.changeStatusProg(2);else if (this.btn1 == 'Reanudar recarga') this.changeStatusProg(1);
    } else {
      if (this.btn2 == 'Guardar cambios') this.editProg(0);else if (this.btn2 == 'Cancelar programación') this.changeStatusProg(4);
    }
  }
  getProductos() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const productos = yield _this2.authService.getProductosCarriers();
      if (!productos) return;
      const {
        categorias,
        carriers,
        productos: productList
      } = productos;
      _this2.categorias = categorias.filter(categoria => categoria.ID != 3);
      _this2.carriers = carriers;
      _this2.products = productList && productList.length > 0 ? productList : [];
    })();
  }
  getCarriers() {
    this.carriersByCat = this.carriers.filter(carrier => carrier.CategoriaID == this.progForm.value.categoria);
    this.enableRef = false;
    this.enableFreq = false;
    this.resetForm(false);
  }
  selectCarrier(carrier) {
    this.progForm.patchValue({
      carrier: carrier.ID
    });
    this.carrierText = carrier.Nombre;
    this.carrierID = carrier.ID;
    this.popover.dismiss();
    this.getCodes();
  }
  selectDate(event) {
    const value = event.detail.value;
    const fechaInicial = (0,date_fns__WEBPACK_IMPORTED_MODULE_13__["default"])(value);
    const fecha = (0,date_fns__WEBPACK_IMPORTED_MODULE_11__["default"])(fechaInicial, 'dd-MM-yyyy');
    const timeInput = (0,date_fns__WEBPACK_IMPORTED_MODULE_11__["default"])(fechaInicial, 'HH:mm');
    this.progForm.controls.fecha.setValue(fecha);
    this.progForm.controls.hora.setValue(timeInput);
    if (this.selectedFrecuencia != 0) {
      const fecha2 = (0,date_fns__WEBPACK_IMPORTED_MODULE_14__["default"])(fechaInicial, 1);
      const fecha2Formateada = (0,date_fns__WEBPACK_IMPORTED_MODULE_11__["default"])(fecha2, 'dd-MM-yyyy');
      this.progForm.controls.fecha2.setValue(fecha2Formateada);
    }
  }
  selectDateFin(value) {
    const fecha = (0,date_fns__WEBPACK_IMPORTED_MODULE_11__["default"])((0,date_fns__WEBPACK_IMPORTED_MODULE_13__["default"])(value), 'dd-MM-yyyy');
    this.progForm.controls.fecha2.setValue(fecha);
    this.popover2.dismiss();
  }
  getCodes() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this3.resetForm(true); // reseteamos el formulario
      _this3.productsByCarrier = [];
      _this3.productsByCarrier = _this3.products.filter(product => product.CarrierID == _this3.carrierID);
      if (_this3.productsByCarrier.length == 0) {
        _this3.productsByCarrier = yield _this3.authService.getProductos(_this3.carrierID);
      }
      _this3.addMontosForm();
      const dataCarrier = _this3.carriersByCat.filter(carrier => carrier.ID == _this3.carrierID);
      _this3.campos = dataCarrier[0].Campos;
      _this3.addValidations();
      _this3.getFrecuencias();
    })();
  }
  getFrecuencias() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this4.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        loading.present();
        const [key, nip] = yield Promise.all([_this4.storage.get('key'), _this4.storage.get('nipc')]);
        const res = yield _this4.authService.postData(`key=${key}&nip=${nip}`, 'getFrecuenciasProgramada');
        loading.dismiss();
        if (!res.success) _this4.commonUtils.mensajeAlert('Error', `${res.error} - ${res.message}`);else _this4.frecuencias = res.data;
      } catch (error) {
        console.error('Error en getFrecuencias', error);
        loading.dismiss();
      }
    })();
  }
  selectFrecuecia(isInit = false) {
    this.selectedFrecuencia = this.progForm.value.frecuencia;
    this.progForm.removeControl('fecha2');
    this.progForm.removeControl('diaMes');
    this.progForm.removeControl('diaQ1');
    this.progForm.removeControl('diaQ2');
    this.progForm.removeControl('diaSemana');
    if (this.selectedFrecuencia != 0) {
      let fecha2 = false;
      if (isInit) fecha2 = (0,date_fns__WEBPACK_IMPORTED_MODULE_11__["default"])((0,date_fns__WEBPACK_IMPORTED_MODULE_12__["default"])(this.dataRecarga.fechaFin, 'yyyy-MM-dd', new Date()), 'dd-MM-yyyy');
      this.progForm.addControl('fecha2', this.formBuilder.control(isInit ? fecha2 : '', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]));
      if (this.selectedFrecuencia == 1) {
        this.progForm.addControl('diaMes', this.formBuilder.control(isInit ? this.dataRecarga.D1 : '', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]));
      } else if (this.selectedFrecuencia == 2) {
        this.progForm.addControl('diaQ1', this.formBuilder.control(isInit ? this.dataRecarga.D1 : '', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]));
        this.progForm.addControl('diaQ2', this.formBuilder.control(isInit ? this.dataRecarga.D2 : '', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]));
      } else if (this.selectedFrecuencia == 3) {
        this.progForm.addControl('diaSemana', this.formBuilder.control(isInit ? this.dataRecarga.D1 : '', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]));
      }
    }
    this.enableFreq = true;
    this.progForm.updateValueAndValidity();
  }
  resetForm(resetCat) {
    const formControls = Object.keys(this.progForm.controls);
    if (resetCat) {
      formControls.filter(key => key !== 'carrier' && key !== 'categoria').forEach(key => this.progForm.controls[key].setValue(null));
    } else {
      formControls.forEach(key => {
        var _this$progForm$get;
        if (key !== 'categoria') (_this$progForm$get = this.progForm.get(key)) === null || _this$progForm$get === void 0 || _this$progForm$get.reset();
      });
    }
  }
  addMontosForm(isInit = false) {
    if (!this.carrierID) return;
    if (this.productsByCarrier[0] && this.productsByCarrier[0].Monto == '0.00') {
      this.progForm.removeControl('producto');
      this.progForm.addControl('monto', this.formBuilder.control(isInit ? this.dataRecarga.monto : '', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]));
    } else {
      this.progForm.removeControl('monto');
      this.progForm.addControl('producto', this.formBuilder.control(isInit ? `${this.dataRecarga.productoID}|${this.dataRecarga.monto}` : '', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required]));
    }
    this.progForm.updateValueAndValidity();
  }
  addValidations() {
    this.validationsRef = [];
    if (this.campos[0].Obligatorio == 1) this.validationsRef.push(_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required);
    if (this.campos[0].Max > 0) this.validationsRef.push(_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.maxLength(parseInt(this.campos[0].Max)));
    if (this.campos[0].Min > 0) this.validationsRef.push(_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.minLength(parseInt(this.campos[0].Min)));
    if (this.campos[0].Formato == 1) {
      this.validationsRef.push(_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.pattern(this.commonUtils.patternPhone));
    } else if (this.campos[0].Formato == 3) {
      this.validationsRef.push(_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.pattern(this.commonUtils.EMAILPATTERN));
    }
    this.nombreRef = this.campos[0].Nombre === 'NÃºmero Celular' ? 'Número Celular' : this.campos[0].Nombre;
    if (this.isFirstExecution) this.isFirstExecution = false;else {
      // Reinicia las validaciones en cada llamada
      this.progForm.get('referencia').setValidators(this.validationsRef);
      this.progForm.updateValueAndValidity();
    }
    this.enableRef = true;
  }
  popoverCarrier(ev) {
    this.popover.event = ev;
    this.isOpen = true;
  }
  popoverDate(ev, type = 'init') {
    this.typeDate = type;
    if (type === 'end') {
      this.popover2.event = ev;
      this.isOpen2 = true;
    } else {
      this.popover1.event = ev;
      this.isOpen1 = true;
    }
  }
  editProg(status) {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this5.guardando) return;
      _this5.guardando = true;
      try {
        const form = _this5.progForm.value;
        let codigo, monto;
        if (_this5.productsByCarrier[0] && _this5.productsByCarrier[0].Monto == '0.00') {
          // codigo = this.productsByCarrier[0].Codigo;
          // monto = form.monto;
          _this5.commonUtils.mensajeAlert('Error', 'En este momento no es posible realizar recargas programadas con montos variables');
          return;
        } else [codigo, monto] = form.producto.split('|');
        form.carrier = _this5.carrierID;
        form.codigo = codigo;
        form.monto = monto;
        form.frecuencia = _this5.selectedFrecuencia;
        form.id = _this5.dataRecarga.id;
        console.log("fecha", form.fecha);
        form.fecha = (0,date_fns__WEBPACK_IMPORTED_MODULE_11__["default"])((0,date_fns__WEBPACK_IMPORTED_MODULE_12__["default"])(form.fecha, 'dd-MM-yyyy', new Date()), 'yyyy-MM-dd');
        if (form.fecha2) form.fecha2 = (0,date_fns__WEBPACK_IMPORTED_MODULE_11__["default"])((0,date_fns__WEBPACK_IMPORTED_MODULE_12__["default"])(form.fecha2, 'dd-MM-yyyy', new Date()), 'yyyy-MM-dd');
        const res = yield _this5.authService.handleProg(status, 'edit', form);
        if (!res) {
          form.fecha = (0,date_fns__WEBPACK_IMPORTED_MODULE_11__["default"])((0,date_fns__WEBPACK_IMPORTED_MODULE_12__["default"])(form.fecha, 'yyyy-MM-dd', new Date()), 'dd-MM-yyyy');
          if (form.fecha2) form.fecha2 = (0,date_fns__WEBPACK_IMPORTED_MODULE_11__["default"])((0,date_fns__WEBPACK_IMPORTED_MODULE_12__["default"])(form.fecha2, 'yyyy-MM-dd', new Date()), 'dd-MM-yyyy');
        }
        ;
      } finally {
        _this5.guardando = false;
      }
    })();
  }
  changeStatusProg(status) {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this6.guardando) return;
      _this6.guardando = true;
      try {
        const confirm = yield _this6.confirmChangeStatus(status);
        if (!confirm) return;
        const via = _this6.platform.is('android') ? 14 : 13;
        const res = yield _this6.api.call('changeStatusRecargaProgramada', {
          status,
          id: _this6.dataRecarga.id,
          via
        }, {
          loadingText: 'Cargando...'
        });
        if (!res) return; // error ya alertado
        _this6.commonUtils.mensajeAlert('Éxito', res.message, '/recarga-programada');
      } finally {
        _this6.guardando = false;
      }
    })();
  }
  confirmChangeStatus(status) {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const type = status == 1 ? 'reanudar' : status == 2 ? 'pausar' : 'cancelar';
      const cancelar = status == 4;
      const rolAceptar = cancelar ? 'destructive' : 'confirm';
      const alert = yield _this7.alertCtrl.create({
        header: 'Confirmar',
        message: `¿Estás seguro que deseas ${type} la recarga programada?`,
        buttons: [{
          text: cancelar ? 'Volver' : 'Cancelar',
          role: 'cancel'
        }, {
          text: cancelar ? 'Cancelar programación' : status == 1 ? 'Reanudar' : 'Pausar',
          role: rolAceptar
        }]
      });
      yield alert.present();
      const {
        role
      } = yield alert.onDidDismiss();
      // Tocar fuera o Atrás de Android (rol "backdrop") no confirma.
      return role === rolAceptar;
    })();
  }
}
_DetallePage = DetallePage;
_DetallePage.ɵfac = function DetallePage_Factory(t) {
  return new (t || _DetallePage)(_angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_1__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_2__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_3__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_15__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormBuilder), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_angular_router__WEBPACK_IMPORTED_MODULE_16__.ActivatedRoute), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_15__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_17__.Platform), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](src_app_services_api_api_service__WEBPACK_IMPORTED_MODULE_4__.ApiService), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_5__.MenuProvider));
};
_DetallePage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdefineComponent"]({
  type: _DetallePage,
  selectors: [["app-detalle"]],
  viewQuery: function DetallePage_Query(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵviewQuery"](_c0, 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵviewQuery"](_c1, 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵviewQuery"](_c2, 5);
    }
    if (rf & 2) {
      let _t;
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵloadQuery"]()) && (ctx.popover = _t.first);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵloadQuery"]()) && (ctx.popover1 = _t.first);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵloadQuery"]()) && (ctx.popover2 = _t.first);
    }
  },
  decls: 21,
  vars: 6,
  consts: [["popover", ""], ["popover1", ""], ["popover2", ""], ["date", ""], ["mode", "ios", 3, "translucent"], ["slot", "start"], ["defaultHref", "/recarga-programada", "text", ""], ["slot", "end"], ["auto-hide", "false", "color", "royal", 3, "click"], [3, "fullscreen"], [1, "margin-sm-2"], ["class", "mb-2", 4, "ngIf"], ["alignment", "center", "size", "cover", 3, "didDismiss", "isOpen"], ["side", "top", "size", "cover", 3, "didDismiss", "isOpen"], [1, "mb-2"], [3, "formGroup"], ["fill", "outline", 1, "input", 3, "disabled"], ["position", "floating"], ["interface", "popover", "formControlName", "categoria", "placeholder", "Tipo de Venta", 3, "ionChange"], [3, "value", 4, "ngFor", "ngForOf"], ["class", "input", "fill", "outline", 3, "disabled", "click", 4, "ngIf"], [4, "ngIf"], ["size", "12", 1, "ion-text-center"], [1, "u-fs-1-2"], ["size", "12", "class", "ion-text-center", 4, "ngIf"], ["size", "12", 4, "ngIf"], [3, "value"], ["fill", "outline", 1, "input", 3, "click", "disabled"], ["formControlName", "carrier", "aria-label", "Compa\u00F1ia", "placeholder", "Compa\u00F1ia", 3, "disabled", "value"], ["interface", "popover", "formControlName", "frecuencia", "placeholder", "Frecuencia", 3, "ionChange"], ["position", "stacked"], ["formControlName", "referencia", "required", "", 3, "type", "appSoloNumeros", "placeholder", "minlength", "maxlength"], ["slot", "error", 4, "ngIf"], ["class", "input", "fill", "outline", 3, "disabled", 4, "ngIf"], ["interface", "popover", "formControlName", "producto", "placeholder", "Monto"], ["slot", "error"], ["type", "number", "formControlName", "monto", "aria-label", "Ingresa un monto", "placeholder", "Ingresa un monto", "maxLength", "10", "required", ""], ["type", "text", "aria-label", "Fecha de inicio", "placeholder", "0000-00-00", "formControlName", "fecha"], ["type", "none", "aria-label", "Hora", "placeholder", "00:00", "formControlName", "hora", 3, "readonly"], ["interface", "popover", "formControlName", "diaMes", "placeholder", "D\u00EDa del mes"], ["slot", "helper", 4, "ngIf"], ["slot", "helper"], ["color", "danger"], ["interface", "popover", "formControlName", "diaQ1", "placeholder", "Dia Primer Quincena"], ["interface", "popover", "formControlName", "diaQ2", "placeholder", "Dia Segunda Quincena"], ["interface", "popover", "formControlName", "diaSemana", "placeholder", "D\u00EDa de la semana"], ["type", "text", "aria-label", "Fecha de termino", "placeholder", "0000-00-00", "formControlName", "fecha2"], ["size", "12"], ["expand", "block", "color", "secondary", "fill", "outline", 3, "click", "disabled"], ["expand", "block", 3, "click", "color", "fill", "disabled"], [1, "ion-padding"], ["button", "true", "detail", "false", 3, "click", 4, "ngFor", "ngForOf"], ["button", "true", "detail", "false", 3, "click"], ["alt", "Logo del operador", 1, "carrier-logo", 3, "src"], ["locale", "es-ES", "presentation", "date-time", "cancelText", "Cancelar", "doneText", "Confirmar", 3, "ionChange", "min", "max", "showDefaultButtons"], ["slot", "time-label"], ["presentation", "date", 3, "ionChange", "min", "max"]],
  template: function DetallePage_Template(rf, ctx) {
    if (rf & 1) {
      const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-header", 4)(1, "ion-toolbar")(2, "ion-buttons", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](3, "ion-back-button", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](4, "ion-title");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](5, "Editar programaci\u00F3n");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](6, "ion-buttons", 7)(7, "ion-menu-button", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function DetallePage_Template_ion_menu_button_click_7_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx.showMenu());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](8, "ion-content", 9)(9, "ion-grid", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](10, DetallePage_ion_row_10_Template, 18, 10, "ion-row", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](11, "ion-popover", 12, 0);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("didDismiss", function DetallePage_Template_ion_popover_didDismiss_11_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx.isOpen = false);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](13, DetallePage_ng_template_13_Template, 3, 1, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](14, "ion-footer");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](15, "ion-popover", 13, 1);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("didDismiss", function DetallePage_Template_ion_popover_didDismiss_15_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx.isOpen1 = false);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](17, DetallePage_ng_template_17_Template, 3, 3, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](18, "ion-popover", 13, 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("didDismiss", function DetallePage_Template_ion_popover_didDismiss_18_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx.isOpen2 = false);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](20, DetallePage_ng_template_20_Template, 2, 2, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("translucent", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](8);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("fullscreen", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", !ctx.isLoading);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("isOpen", ctx.isOpen);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("isOpen", ctx.isOpen1);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("isOpen", ctx.isOpen2);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_18__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_18__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_9__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_9__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.RequiredValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.MinLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.MaxLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonDatetime, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonFooter, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonList, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonMenuButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonNote, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonSelect, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonSelectOption, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonText, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonPopover, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.NumericValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.SelectValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_15__.IonBackButton, _shared_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_6__.SoloNumerosDirective],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ })

}]);
//# sourceMappingURL=default-src_app_pages_recarga-programada_detalle_detalle-routing_module_ts.js.map