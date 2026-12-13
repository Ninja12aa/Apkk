"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["default-src_app_pages_recarga-programada_nuevo_nuevo-routing_module_ts"],{

/***/ 85582:
/*!************************************************************************!*\
  !*** ./src/app/pages/recarga-programada/nuevo/nuevo-routing.module.ts ***!
  \************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   NuevoPageRoutingModule: () => (/* binding */ NuevoPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _nuevo_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./nuevo.page */ 79120);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _NuevoPageRoutingModule;




const routes = [{
  path: '',
  component: _nuevo_page__WEBPACK_IMPORTED_MODULE_0__.NuevoPage
}];
class NuevoPageRoutingModule {}
_NuevoPageRoutingModule = NuevoPageRoutingModule;
_NuevoPageRoutingModule.ɵfac = function NuevoPageRoutingModule_Factory(t) {
  return new (t || _NuevoPageRoutingModule)();
};
_NuevoPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _NuevoPageRoutingModule
});
_NuevoPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](NuevoPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 79120:
/*!**************************************************************!*\
  !*** ./src/app/pages/recarga-programada/nuevo/nuevo.page.ts ***!
  \**************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   NuevoPage: () => (/* binding */ NuevoPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var date_fns__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! date-fns */ 58266);
/* harmony import */ var date_fns__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! date-fns */ 30417);
/* harmony import */ var date_fns__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! date-fns */ 68266);
/* harmony import */ var date_fns__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! date-fns */ 18973);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/utils/menu */ 13562);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _shared_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! ../../../shared/solo-numeros.directive */ 52548);

var _NuevoPage;











const _c0 = ["popover"];
const _c1 = ["popover1"];
const _c2 = ["popover2"];
function NuevoPage_ion_select_option_15_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-select-option", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const item_r2 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpropertyInterpolate"]("value", item_r2.ID);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](item_r2.Nombre);
  }
}
function NuevoPage_ion_item_16_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-item", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function NuevoPage_ion_item_16_Template_ion_item_click_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r3);
      const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r3.popoverCarrier($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](1, "ion-input", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpropertyInterpolate"]("value", ctx_r3.carrierText);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("disabled", true);
  }
}
function NuevoPage_div_17_div_1_ion_item_1_ion_select_option_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-select-option", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const item_r6 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpropertyInterpolate2"]("value", "", item_r6.Codigo, "|", item_r6.Monto, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"]("$", item_r6.Monto, "");
  }
}
function NuevoPage_div_17_div_1_ion_item_1_ion_note_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-note", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Selecciona un monto ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function NuevoPage_div_17_div_1_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-item", 14)(1, "ion-select", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](2, NuevoPage_div_17_div_1_ion_item_1_ion_select_option_2_Template, 2, 4, "ion-select-option", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](3, NuevoPage_div_17_div_1_ion_item_1_ion_note_3_Template, 2, 0, "ion-note", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngForOf", ctx_r3.productsByCarrier);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r3.progForm.controls["producto"].touched);
  }
}
function NuevoPage_div_17_div_1_ion_item_2_ion_note_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-note", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Ingresa un monto valido ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function NuevoPage_div_17_div_1_ion_item_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-item", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](1, "ion-input", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](2, NuevoPage_div_17_div_1_ion_item_2_ion_note_2_Template, 2, 0, "ion-note", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r3.progForm.controls["monto"].errors && ctx_r3.progForm.controls["monto"].touched);
  }
}
function NuevoPage_div_17_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, NuevoPage_div_17_div_1_ion_item_1_Template, 4, 2, "ion-item", 30)(2, NuevoPage_div_17_div_1_ion_item_2_Template, 3, 1, "ion-item", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r3.productsByCarrier[0].Monto != "0.00");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r3.productsByCarrier[0].Monto == "0.00");
  }
}
function NuevoPage_div_17_ion_select_option_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-select-option", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const item_r7 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpropertyInterpolate"]("value", item_r7.status);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](item_r7.descripcion);
  }
}
function NuevoPage_div_17_ion_note_7_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-note", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Ingresa una referencia valida ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function NuevoPage_div_17_Template(rf, ctx) {
  if (rf & 1) {
    const _r5 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, NuevoPage_div_17_div_1_Template, 3, 2, "div", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](2, "ion-item", 14)(3, "ion-select", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ionChange", function NuevoPage_div_17_Template_ion_select_ionChange_3_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r5);
      const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r3.selectFrecuecia());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](4, NuevoPage_div_17_ion_select_option_4_Template, 2, 2, "ion-select-option", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](5, "ion-item", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](6, "ion-input", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](7, NuevoPage_div_17_ion_note_7_Template, 2, 0, "ion-note", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r3.productsByCarrier[0]);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngForOf", ctx_r3.frecuencias);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpropertyInterpolate"]("label", ctx_r3.nombreRef);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpropertyInterpolate1"]("placeholder", "Ingrese ", ctx_r3.nombreRef, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpropertyInterpolate"]("minlength", ctx_r3.campos[0].Min);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpropertyInterpolate"]("maxlength", ctx_r3.campos[0].Max);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("type", (ctx_r3.campos[0] == null ? null : ctx_r3.campos[0].Formato) == 1 ? "tel" : "text")("appSoloNumeros", (ctx_r3.campos[0] == null ? null : ctx_r3.campos[0].Formato) == 1);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r3.progForm.controls["referencia"].errors && ctx_r3.progForm.controls["referencia"].touched);
  }
}
function NuevoPage_div_18_ion_item_1_ion_select_option_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-select-option", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const day_r9 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("value", day_r9);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](day_r9);
  }
}
function NuevoPage_div_18_ion_item_1_ion_note_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-note", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Selecciona un d\u00EDa del mes ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function NuevoPage_div_18_ion_item_1_ion_note_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-note", 38)(1, "ion-text", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](2, "*");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](3, " Nota: si el mes no cuenta con el d\u00EDa 29, 30 o 31, se tomara el ultimo dia del mes. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function NuevoPage_div_18_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-item", 14)(1, "ion-select", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](2, NuevoPage_div_18_ion_item_1_ion_select_option_2_Template, 2, 2, "ion-select-option", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](3, NuevoPage_div_18_ion_item_1_ion_note_3_Template, 2, 0, "ion-note", 29)(4, NuevoPage_div_18_ion_item_1_ion_note_4_Template, 4, 0, "ion-note", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngForOf", ctx_r3.daysInMonth);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r3.progForm.controls["diaMes"].errors && ctx_r3.progForm.controls["diaMes"].touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r3.progForm.value.diaMes > 28);
  }
}
function NuevoPage_div_18_ion_item_2_ion_select_option_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-select-option", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const day_r10 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("value", day_r10);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](day_r10);
  }
}
function NuevoPage_div_18_ion_item_2_ion_note_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-note", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Selecciona un d\u00EDa de la primer quincena ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function NuevoPage_div_18_ion_item_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-item", 14)(1, "ion-select", 40);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](2, NuevoPage_div_18_ion_item_2_ion_select_option_2_Template, 2, 2, "ion-select-option", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](3, NuevoPage_div_18_ion_item_2_ion_note_3_Template, 2, 0, "ion-note", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngForOf", ctx_r3.primerQuincena);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r3.progForm.controls["diaQ1"].errors && ctx_r3.progForm.controls["diaQ1"].touched);
  }
}
function NuevoPage_div_18_ion_item_3_ion_select_option_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-select-option", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const day_r11 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("value", day_r11);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](day_r11);
  }
}
function NuevoPage_div_18_ion_item_3_ion_note_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-note", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Selecciona un d\u00EDa de la segunda quincena ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function NuevoPage_div_18_ion_item_3_ion_note_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-note", 38)(1, "ion-text", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](2, "*");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](3, " Nota: si el mes no cuenta con el d\u00EDa 29, 30 o 31, se tomara el ultimo dia del mes. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function NuevoPage_div_18_ion_item_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-item", 14)(1, "ion-select", 41);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](2, NuevoPage_div_18_ion_item_3_ion_select_option_2_Template, 2, 2, "ion-select-option", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](3, NuevoPage_div_18_ion_item_3_ion_note_3_Template, 2, 0, "ion-note", 29)(4, NuevoPage_div_18_ion_item_3_ion_note_4_Template, 4, 0, "ion-note", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngForOf", ctx_r3.segundaQuincena);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r3.progForm.controls["diaQ2"].errors && ctx_r3.progForm.controls["diaQ2"].touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r3.progForm.value.diaQ2 > 28);
  }
}
function NuevoPage_div_18_ion_item_4_ion_select_option_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-select-option", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const day_r12 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("value", day_r12.id);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](day_r12.name);
  }
}
function NuevoPage_div_18_ion_item_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-item", 14)(1, "ion-select", 42);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](2, NuevoPage_div_18_ion_item_4_ion_select_option_2_Template, 2, 2, "ion-select-option", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngForOf", ctx_r3.daysInWeek);
  }
}
function NuevoPage_div_18_ion_item_7_Template(rf, ctx) {
  if (rf & 1) {
    const _r13 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-item", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function NuevoPage_div_18_ion_item_7_Template_ion_item_click_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r13);
      const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r3.popoverDate($event, "end"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](1, "ion-label", 43);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](2, "Fecha de termino");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](3, "ion-input", 44);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function NuevoPage_div_18_Template(rf, ctx) {
  if (rf & 1) {
    const _r8 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, NuevoPage_div_18_ion_item_1_Template, 5, 3, "ion-item", 30)(2, NuevoPage_div_18_ion_item_2_Template, 4, 2, "ion-item", 30)(3, NuevoPage_div_18_ion_item_3_Template, 5, 3, "ion-item", 30)(4, NuevoPage_div_18_ion_item_4_Template, 3, 1, "ion-item", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](5, "ion-item", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function NuevoPage_div_18_Template_ion_item_click_5_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r8);
      const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r3.popoverDate($event, "init"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](6, "ion-input", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](7, NuevoPage_div_18_ion_item_7_Template, 4, 0, "ion-item", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](8, "ion-item", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function NuevoPage_div_18_Template_ion_item_click_8_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r8);
      const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r3.popoverDate($event, "init"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](9, "ion-input", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r3.selectedFrecuencia == 1);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r3.selectedFrecuencia == 2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r3.selectedFrecuencia == 2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r3.selectedFrecuencia == 3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r3.selectedFrecuencia != 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("readonly", true);
  }
}
function NuevoPage_ng_template_27_ion_item_2_Template(rf, ctx) {
  if (rf & 1) {
    const _r14 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-item", 47);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function NuevoPage_ng_template_27_ion_item_2_Template_ion_item_click_0_listener() {
      const item_r15 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r14).$implicit;
      const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r3.selectCarrier(item_r15));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](1, "img", 48);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const item_r15 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpropertyInterpolate"]("src", item_r15.Logotipo, _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵsanitizeUrl"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"](" ", item_r15.Nombre, " ");
  }
}
function NuevoPage_ng_template_27_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-content", 45)(1, "ion-list");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](2, NuevoPage_ng_template_27_ion_item_2_Template, 3, 2, "ion-item", 46);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngForOf", ctx_r3.carriersByCat);
  }
}
function NuevoPage_ng_template_31_Template(rf, ctx) {
  if (rf & 1) {
    const _r16 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-datetime", 49);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ionChange", function NuevoPage_ng_template_31_Template_ion_datetime_ionChange_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r16);
      const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r3.selectDate($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](1, "span", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](2, "Hora:");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("min", ctx_r3.minDate)("max", ctx_r3.maxDate)("showDefaultButtons", true);
  }
}
function NuevoPage_ng_template_34_Template(rf, ctx) {
  if (rf & 1) {
    const _r17 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-datetime", 51, 3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ionChange", function NuevoPage_ng_template_34_Template_ion_datetime_ionChange_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r17);
      const date_r18 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵreference"](1);
      const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r3.selectDateFin(date_r18.value));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("min", ctx_r3.minDate)("max", ctx_r3.maxDate);
  }
}
class NuevoPage {
  constructor(storage, authService, loadingController, commonUtils, formBuilder, menuProvider) {
    this.storage = storage;
    this.authService = authService;
    this.loadingController = loadingController;
    this.commonUtils = commonUtils;
    this.formBuilder = formBuilder;
    this.menuProvider = menuProvider;
    this.carriersByCat = [];
    this.productsByCarrier = [];
    this.progForm = new _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormGroup({});
    this.isOpen = false;
    this.isOpen1 = false;
    this.isOpen2 = false;
    this.guardando = false;
    this.carrierText = 'Selecciona tu compañía';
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
  }
  showMenu() {
    this.menuProvider.showMenu();
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this.progForm = _this.formBuilder.group({
        categoria: ['', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required]],
        carrier: ['', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required]],
        fecha: ['', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required]],
        hora: ['', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required]]
      });
      _this.getDateCurrent();
      const loading = yield _this.loadingController.create({
        message: 'Cargando...'
      });
      try {
        loading.present();
        yield _this.getProducts();
        loading.dismiss();
      } catch (error) {
        console.error('Error en ngOnInit', error);
        loading.dismiss();
      }
    })();
  }
  getDateCurrent() {
    const currentDate = new Date();
    currentDate.setMinutes(currentDate.getMinutes() + 9);
    const remainder = 15 - currentDate.getMinutes() % 15;
    currentDate.setMinutes(currentDate.getMinutes() + remainder);
    const year = currentDate.getFullYear();
    const month = ('0' + (currentDate.getMonth() + 1)).slice(-2);
    const day = ('0' + currentDate.getDate()).slice(-2);
    const hours = ('0' + currentDate.getHours()).slice(-2);
    const minutes = ('0' + currentDate.getMinutes()).slice(-2);
    const seconds = ('0' + currentDate.getSeconds()).slice(-2);
    this.minDate = `${year}-${month}-${day}T${hours}:${minutes}:${seconds}`;
  }
  getProducts() {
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
    this.carriersByCat = this.carriers.filter(carrier => carrier.CategoriaID == this.progForm.value.categoria).sort((a, b) => a.Nombre.localeCompare(b.Nombre));
    this.enableRef = false;
    this.enableFreq = false;
    this.resetForm(false);
  }
  popoverCarrier(ev) {
    this.popover.event = ev;
    this.isOpen = true;
  }
  popoverDate(ev, type = 'init') {
    if (type === 'init') {
      this.popover1.event = ev;
      this.isOpen1 = true;
    } else {
      this.popover2.event = ev;
      this.isOpen2 = true;
    }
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
    const fechaInicial = (0,date_fns__WEBPACK_IMPORTED_MODULE_8__["default"])(value);
    const fecha = (0,date_fns__WEBPACK_IMPORTED_MODULE_9__["default"])(fechaInicial, 'dd-MM-yyyy');
    const timeInput = (0,date_fns__WEBPACK_IMPORTED_MODULE_9__["default"])(fechaInicial, 'HH:mm');
    this.progForm.controls.fecha.setValue(fecha);
    this.progForm.controls.hora.setValue(timeInput);
    if (this.selectedFrecuencia != 0) {
      const fecha2 = (0,date_fns__WEBPACK_IMPORTED_MODULE_10__["default"])(fechaInicial, 1);
      const fecha2Formateada = (0,date_fns__WEBPACK_IMPORTED_MODULE_9__["default"])(fecha2, 'dd-MM-yyyy');
      this.progForm.controls.fecha2.setValue(fecha2Formateada);
    }
  }
  selectDateFin(value) {
    const fecha = (0,date_fns__WEBPACK_IMPORTED_MODULE_9__["default"])((0,date_fns__WEBPACK_IMPORTED_MODULE_8__["default"])(value), 'dd-MM-yyyy');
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
      const dataCarrier = _this3.carriersByCat.filter(carrier => carrier.ID === _this3.carrierID);
      _this3.campos = dataCarrier[0].Campos;
      _this3.addValidations();
      _this3.getFrecuencias();
    })();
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
  addMontosForm() {
    if (!this.carrierID) return;
    if (this.productsByCarrier[0] && this.productsByCarrier[0].Monto == '0.00') {
      this.progForm.removeControl('producto');
      this.progForm.addControl('monto', this.formBuilder.control('', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required]));
    } else {
      this.progForm.removeControl('monto');
      this.progForm.addControl('producto', this.formBuilder.control('', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required]));
    }
    this.progForm.addControl('frecuencia', this.formBuilder.control('', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required]));
    this.progForm.updateValueAndValidity();
  }
  addValidations() {
    const validations = [];
    if (this.campos[0].Obligatorio == 1) validations.push(_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required);
    if (this.campos[0].Max > 0) validations.push(_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.maxLength(parseInt(this.campos[0].Max)));
    if (this.campos[0].Min > 0) validations.push(_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.minLength(parseInt(this.campos[0].Min)));
    if (this.campos[0].Formato == 1) validations.push(_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.pattern(this.commonUtils.patternPhone));else if (this.campos[0].Formato == 3) validations.push(_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.pattern(this.commonUtils.EMAILPATTERN));
    this.nombreRef = this.campos[0].Nombre === 'NÃºmero Celular' ? 'Número Celular' : this.campos[0].Nombre;
    this.enableRef = true;
    if (this.isFirstExecution) {
      this.progForm.addControl('referencia', this.formBuilder.control('', validations));
      this.isFirstExecution = false;
    } else {
      // Reinicia las validaciones en cada llamada
      this.progForm.get('referencia').setValidators(validations);
      this.progForm.updateValueAndValidity();
    }
  }
  getFrecuencias() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this4.loadingController.create({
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
  selectFrecuecia() {
    this.selectedFrecuencia = this.progForm.value.frecuencia;
    console.log('Frecuencia seleccionada: ', this.selectedFrecuencia);
    this.progForm.removeControl('fecha2');
    this.progForm.removeControl('diaMes');
    this.progForm.removeControl('diaQ1');
    this.progForm.removeControl('diaQ2');
    this.progForm.removeControl('diaSemana');
    if (this.selectedFrecuencia != 0) {
      this.progForm.addControl('fecha2', this.formBuilder.control('', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required]));
      if (this.selectedFrecuencia == 1) this.progForm.addControl('diaMes', this.formBuilder.control('', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required]));else if (this.selectedFrecuencia == 2) {
        this.progForm.addControl('diaQ1', this.formBuilder.control('', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required]));
        this.progForm.addControl('diaQ2', this.formBuilder.control('', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required]));
      } else if (this.selectedFrecuencia == 3) this.progForm.addControl('diaSemana', this.formBuilder.control('', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required]));
    }
    this.enableFreq = true;
    this.progForm.updateValueAndValidity();
  }
  saveProg(status) {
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
        form.fecha = (0,date_fns__WEBPACK_IMPORTED_MODULE_9__["default"])((0,date_fns__WEBPACK_IMPORTED_MODULE_11__["default"])(form.fecha, 'dd-MM-yyyy', new Date()), 'yyyy-MM-dd');
        if (form.fecha2) form.fecha2 = (0,date_fns__WEBPACK_IMPORTED_MODULE_9__["default"])((0,date_fns__WEBPACK_IMPORTED_MODULE_11__["default"])(form.fecha2, 'dd-MM-yyyy', new Date()), 'yyyy-MM-dd');
        const res = yield _this5.authService.handleProg(status, 'save', form);
        if (!res) {
          form.fecha = (0,date_fns__WEBPACK_IMPORTED_MODULE_9__["default"])((0,date_fns__WEBPACK_IMPORTED_MODULE_11__["default"])(form.fecha, 'yyyy-MM-dd', new Date()), 'dd-MM-yyyy');
          if (form.fecha2) form.fecha2 = (0,date_fns__WEBPACK_IMPORTED_MODULE_9__["default"])((0,date_fns__WEBPACK_IMPORTED_MODULE_11__["default"])(form.fecha2, 'yyyy-MM-dd', new Date()), 'dd-MM-yyyy');
        }
        ;
      } finally {
        _this5.guardando = false;
      }
    })();
  }
}
_NuevoPage = NuevoPage;
_NuevoPage.ɵfac = function NuevoPage_Factory(t) {
  return new (t || _NuevoPage)(_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_1__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_12__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_3__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormBuilder), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_4__.MenuProvider));
};
_NuevoPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdefineComponent"]({
  type: _NuevoPage,
  selectors: [["app-nuevo"]],
  viewQuery: function NuevoPage_Query(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵviewQuery"](_c0, 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵviewQuery"](_c1, 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵviewQuery"](_c2, 5);
    }
    if (rf & 2) {
      let _t;
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵloadQuery"]()) && (ctx.popover = _t.first);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵloadQuery"]()) && (ctx.popover1 = _t.first);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵloadQuery"]()) && (ctx.popover2 = _t.first);
    }
  },
  decls: 35,
  vars: 12,
  consts: [["popover", ""], ["popover1", ""], ["popover2", ""], ["date", ""], ["mode", "ios", 3, "translucent"], ["slot", "start"], ["defaultHref", "/recarga-programada", "text", ""], ["slot", "end"], ["auto-hide", "false", "color", "royal", 3, "click"], [3, "fullscreen"], [1, "margin-sm-2"], [1, "mb-2"], ["size", "12"], [3, "formGroup"], ["fill", "outline", 1, "input"], ["label", "Selecciona tipo de venta", "labelPlacement", "floating", "interface", "popover", "formControlName", "categoria", "placeholder", "Tipo de Venta", 3, "ionChange"], [3, "value", 4, "ngFor", "ngForOf"], ["class", "input", "fill", "outline", 3, "click", 4, "ngIf"], [4, "ngIf"], ["size", "6"], ["expand", "block", "color", "secondary", "fill", "outline", 3, "click", "disabled"], ["expand", "block", "color", "primary", 3, "click", "disabled"], ["alignment", "center", "size", "cover", 3, "didDismiss", "isOpen"], ["side", "top", "size", "cover", 3, "didDismiss", "isOpen"], [3, "value"], ["fill", "outline", 1, "input", 3, "click"], ["label", "Selecciona la compa\u00F1\u00EDa", "labelPlacement", "floating", "formControlName", "carrier", "placeholder", "Compa\u00F1ia", 3, "disabled", "value"], ["label", "Frecuencia", "labelPlacement", "floating", "interface", "popover", "formControlName", "frecuencia", "placeholder", "Frecuencia", 3, "ionChange"], ["labelPlacement", "floating", "formControlName", "referencia", "required", "", 3, "label", "type", "appSoloNumeros", "placeholder", "minlength", "maxlength"], ["slot", "error", 4, "ngIf"], ["class", "input", "fill", "outline", 4, "ngIf"], ["label", "Seleccione un monto", "labelPlacement", "floating", "interface", "popover", "formControlName", "producto", "placeholder", "Monto"], ["slot", "error"], ["label", "Ingresa un monto", "labelPlacement", "floating", "type", "number", "formControlName", "monto", "placeholder", "Ingresa un monto", "maxLength", "10", "required", ""], ["label", "Fecha de inicio", "labelPlacement", "floating", "type", "text", "placeholder", "0000-00-00", "formControlName", "fecha"], ["label", "Hora", "labelPlacement", "floating", "type", "none", "placeholder", "00:00", "formControlName", "hora", 3, "readonly"], ["label", "D\u00EDa del mes", "labelPlacement", "floating", "interface", "popover", "formControlName", "diaMes", "placeholder", "D\u00EDa del mes"], ["slot", "helper", 4, "ngIf"], ["slot", "helper"], ["color", "danger"], ["label", "Dia Primer Quincena", "labelPlacement", "floating", "interface", "popover", "formControlName", "diaQ1", "placeholder", "Dia Primer Quincena"], ["label", "Dia Segunda Quincena", "labelPlacement", "floating", "interface", "popover", "formControlName", "diaQ2", "placeholder", "Dia Segunda Quincena"], ["label", "D\u00EDa de la semana", "labelPlacement", "floating", "interface", "popover", "formControlName", "diaSemana", "placeholder", "D\u00EDa de la semana"], ["position", "floating"], ["type", "text", "aria-label", "Fecha de termino", "placeholder", "0000-00-00", "formControlName", "fecha2"], [1, "ion-padding"], ["button", "true", "detail", "false", 3, "click", 4, "ngFor", "ngForOf"], ["button", "true", "detail", "false", 3, "click"], ["alt", "Logo del operador", 1, "carrier-logo", 3, "src"], ["locale", "es-ES", "presentation", "date-time", "cancelText", "Cancelar", "doneText", "Confirmar", "minuteValues", "0,15,30,45", 3, "ionChange", "min", "max", "showDefaultButtons"], ["slot", "time-label"], ["presentation", "date", 3, "ionChange", "min", "max"]],
  template: function NuevoPage_Template(rf, ctx) {
    if (rf & 1) {
      const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-header", 4)(1, "ion-toolbar")(2, "ion-buttons", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](3, "ion-back-button", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](4, "ion-title");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](5, "Nueva programaci\u00F3n");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](6, "ion-buttons", 7)(7, "ion-menu-button", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function NuevoPage_Template_ion_menu_button_click_7_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx.showMenu());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](8, "ion-content", 9)(9, "ion-grid", 10)(10, "ion-row", 11)(11, "ion-col", 12)(12, "form", 13)(13, "ion-item", 14)(14, "ion-select", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ionChange", function NuevoPage_Template_ion_select_ionChange_14_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx.getCarriers());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](15, NuevoPage_ion_select_option_15_Template, 2, 2, "ion-select-option", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](16, NuevoPage_ion_item_16_Template, 2, 2, "ion-item", 17)(17, NuevoPage_div_17_Template, 8, 10, "div", 18)(18, NuevoPage_div_18_Template, 10, 6, "div", 18);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](19, "ion-col", 19)(20, "ion-button", 20);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function NuevoPage_Template_ion_button_click_20_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx.saveProg(0));
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](21, " Guardar ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](22, "ion-col", 19)(23, "ion-button", 21);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function NuevoPage_Template_ion_button_click_23_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx.saveProg(1));
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](24, " Guardar y activar ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](25, "ion-popover", 22, 0);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("didDismiss", function NuevoPage_Template_ion_popover_didDismiss_25_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx.isOpen = false);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](27, NuevoPage_ng_template_27_Template, 3, 1, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](28, "ion-footer");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](29, "ion-popover", 23, 1);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("didDismiss", function NuevoPage_Template_ion_popover_didDismiss_29_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx.isOpen1 = false);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](31, NuevoPage_ng_template_31_Template, 3, 3, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](32, "ion-popover", 23, 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("didDismiss", function NuevoPage_Template_ion_popover_didDismiss_32_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx.isOpen2 = false);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](34, NuevoPage_ng_template_34_Template, 2, 2, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("translucent", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("fullscreen", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("formGroup", ctx.progForm);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngForOf", ctx.categorias);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.carriersByCat.length > 0);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.enableRef && ctx.productsByCarrier.length > 0);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.enableFreq);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("disabled", ctx.progForm.invalid || ctx.guardando);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("disabled", ctx.progForm.invalid || ctx.guardando);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("isOpen", ctx.isOpen);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("isOpen", ctx.isOpen1);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("isOpen", ctx.isOpen2);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_13__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_13__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_7__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_7__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.RequiredValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.MinLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.MaxLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonDatetime, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonFooter, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonList, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonMenuButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonNote, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonSelect, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonSelectOption, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonText, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonPopover, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.NumericValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.SelectValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonBackButton, _shared_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_5__.SoloNumerosDirective],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ })

}]);
//# sourceMappingURL=default-src_app_pages_recarga-programada_nuevo_nuevo-routing_module_ts.js.map