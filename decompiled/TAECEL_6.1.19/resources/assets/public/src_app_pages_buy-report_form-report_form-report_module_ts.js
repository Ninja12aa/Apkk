"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_buy-report_form-report_form-report_module_ts"],{

/***/ 65301:
/*!****************************************************************************!*\
  !*** ./src/app/pages/buy-report/form-report/form-report-routing.module.ts ***!
  \****************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   FormReportPageRoutingModule: () => (/* binding */ FormReportPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _form_report_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./form-report.page */ 77367);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _FormReportPageRoutingModule;




const routes = [{
  path: '',
  component: _form_report_page__WEBPACK_IMPORTED_MODULE_0__.FormReportPage
}];
class FormReportPageRoutingModule {}
_FormReportPageRoutingModule = FormReportPageRoutingModule;
_FormReportPageRoutingModule.ɵfac = function FormReportPageRoutingModule_Factory(t) {
  return new (t || _FormReportPageRoutingModule)();
};
_FormReportPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _FormReportPageRoutingModule
});
_FormReportPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](FormReportPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 97820:
/*!********************************************************************!*\
  !*** ./src/app/pages/buy-report/form-report/form-report.module.ts ***!
  \********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   FormReportPageModule: () => (/* binding */ FormReportPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _form_report_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./form-report-routing.module */ 65301);
/* harmony import */ var _form_report_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./form-report.page */ 77367);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _FormReportPageModule;





class FormReportPageModule {}
_FormReportPageModule = FormReportPageModule;
_FormReportPageModule.ɵfac = function FormReportPageModule_Factory(t) {
  return new (t || _FormReportPageModule)();
};
_FormReportPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _FormReportPageModule
});
_FormReportPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  providers: [_angular_common__WEBPACK_IMPORTED_MODULE_4__.DatePipe],
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _form_report_routing_module__WEBPACK_IMPORTED_MODULE_1__.FormReportPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](FormReportPageModule, {
    declarations: [_form_report_page__WEBPACK_IMPORTED_MODULE_2__.FormReportPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _form_report_routing_module__WEBPACK_IMPORTED_MODULE_1__.FormReportPageRoutingModule]
  });
})();

/***/ }),

/***/ 77367:
/*!******************************************************************!*\
  !*** ./src/app/pages/buy-report/form-report/form-report.page.ts ***!
  \******************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   FormReportPage: () => (/* binding */ FormReportPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../../../../environments/environment */ 45312);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var date_fns__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! date-fns */ 50094);
/* harmony import */ var date_fns__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! date-fns */ 30417);
/* harmony import */ var date_fns__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! date-fns */ 58266);
/* harmony import */ var _calendar_modal_calendar_modal_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ../../calendar-modal/calendar-modal.page */ 55143);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/utils/menu */ 13562);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);

var _FormReportPage;












const _c0 = ["popover"];
function FormReportPage_form_16_div_8_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Por favor no dejes este valor en blanco. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function FormReportPage_form_16_div_8_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " El monto ingresado no es v\u00E1lido. Por favor, ingrese un monto v\u00E1lido, solo N\u00FAmeros y sin espacios en blanco. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function FormReportPage_form_16_div_8_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, FormReportPage_form_16_div_8_div_1_Template, 2, 0, "div", 33)(2, FormReportPage_form_16_div_8_div_2_Template, 2, 0, "div", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r2.cambiarform.get("ammount").hasError("required") && ctx_r2.cambiarform.get("ammount").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r2.cambiarform.get("ammount").hasError("pattern") && ctx_r2.cambiarform.get("ammount").touched);
  }
}
function FormReportPage_form_16_ion_col_9_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    const _r4 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-item", 36)(1, "ion-label", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](2, "ion-icon", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](3, "span", 38);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](5, " de tu recibo. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](6, "ion-input", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayListener"]("ngModelChange", function FormReportPage_form_16_ion_col_9_ion_item_1_Template_ion_input_ngModelChange_6_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r4);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayBindingSet"](ctx_r2.folioReq, $event) || (ctx_r2.folioReq = $event);
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"]($event);
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const item2_r5 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]().$implicit;
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"](" ", item2_r5.title, " ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("type", ctx_r2.typeInpunt);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayProperty"]("ngModel", ctx_r2.folioReq);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵattribute"]("aria-label", item2_r5.title + " de tu recibo");
  }
}
function FormReportPage_form_16_ion_col_9_div_2_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Por favor no dejes este valor en blanco. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function FormReportPage_form_16_ion_col_9_div_2_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Sin Letras \u00F3 Caracteres especiales, Solo N\u00FAmeros, Sin espacios en blanco. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function FormReportPage_form_16_ion_col_9_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, FormReportPage_form_16_ion_col_9_div_2_div_1_Template, 2, 0, "div", 33)(2, FormReportPage_form_16_ion_col_9_div_2_div_2_Template, 2, 0, "div", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r2.cambiarform.get("folioReq").hasError("required") && ctx_r2.cambiarform.get("folioReq").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r2.cambiarform.get("folioReq").hasError("pattern") && ctx_r2.cambiarform.get("folioReq").touched);
  }
}
function FormReportPage_form_16_ion_col_9_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-col", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, FormReportPage_form_16_ion_col_9_ion_item_1_Template, 7, 4, "ion-item", 35)(2, FormReportPage_form_16_ion_col_9_div_2_Template, 3, 2, "div", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const item2_r5 = ctx.$implicit;
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", item2_r5.title != null);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", (ctx_r2.cambiarform.get("folioReq").hasError("pattern") || ctx_r2.cambiarform.get("folioReq").hasError("required")) && ctx_r2.cambiarform.get("folioReq").touched);
  }
}
function FormReportPage_form_16_ion_col_10_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    const _r6 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-item", 36)(1, "ion-label", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](2, "ion-icon", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](3, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](5, " de tu recibo. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](6, "ion-input", 41);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayListener"]("ngModelChange", function FormReportPage_form_16_ion_col_10_ion_item_1_Template_ion_input_ngModelChange_6_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r6);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayBindingSet"](ctx_r2.folioAdt, $event) || (ctx_r2.folioAdt = $event);
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"]($event);
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const item3_r7 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]().$implicit;
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"](" ", item3_r7.title, " ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("type", ctx_r2.typeAdi);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayProperty"]("ngModel", ctx_r2.folioAdt);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵattribute"]("aria-label", item3_r7.title + " de tu recibo");
  }
}
function FormReportPage_form_16_ion_col_10_div_2_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Por favor no dejes este valor en blanco. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function FormReportPage_form_16_ion_col_10_div_2_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Sin Letras \u00F3 Caracteres especiales, Solo N\u00FAmeros, Sin espacios en blanco. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function FormReportPage_form_16_ion_col_10_div_2_div_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Sin espacios en blanco. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function FormReportPage_form_16_ion_col_10_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, FormReportPage_form_16_ion_col_10_div_2_div_1_Template, 2, 0, "div", 33)(2, FormReportPage_form_16_ion_col_10_div_2_div_2_Template, 2, 0, "div", 33)(3, FormReportPage_form_16_ion_col_10_div_2_div_3_Template, 2, 0, "div", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r2.cambiarform.get("folioAdt").hasError("required") && ctx_r2.cambiarform.get("folioAdt").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r2.foliotext == false && ctx_r2.cambiarform.get("folioAdt").hasError("pattern") && ctx_r2.cambiarform.get("folioAdt").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r2.foliotext == true && ctx_r2.cambiarform.get("folioAdt").hasError("pattern") && ctx_r2.cambiarform.get("folioAdt").touched);
  }
}
function FormReportPage_form_16_ion_col_10_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-col", 40);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, FormReportPage_form_16_ion_col_10_ion_item_1_Template, 7, 4, "ion-item", 35)(2, FormReportPage_form_16_ion_col_10_div_2_Template, 4, 3, "div", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const item3_r7 = ctx.$implicit;
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", item3_r7.title != "0" && item3_r7.title != null);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", (ctx_r2.cambiarform.get("folioAdt").hasError("pattern") || ctx_r2.cambiarform.get("folioAdt").hasError("required")) && ctx_r2.cambiarform.get("folioAdt").touched);
  }
}
function FormReportPage_form_16_div_17_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 43);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Por favor selecciona una fecha. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function FormReportPage_form_16_div_17_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, FormReportPage_form_16_div_17_div_1_Template, 2, 0, "div", 42);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r2.cambiarform.get("calendar").hasError("calendar") && ctx_r2.cambiarform.get("calendar").touched);
  }
}
function FormReportPage_form_16_div_24_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 43);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Por favor selecciona una hora. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function FormReportPage_form_16_div_24_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, FormReportPage_form_16_div_24_div_1_Template, 2, 0, "div", 42);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r2.cambiarform.get("time").hasError("calendar") && ctx_r2.cambiarform.get("time").touched);
  }
}
function FormReportPage_form_16_Template(rf, ctx) {
  if (rf & 1) {
    const _r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "form", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ngSubmit", function FormReportPage_form_16_Template_form_ngSubmit_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r2);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r2.goToFacturacion(ctx_r2.ammount, ctx_r2.folioReq, ctx_r2.folioAdt, ctx_r2.date1, ctx_r2.time));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](1, "ion-row")(2, "ion-col", 17)(3, "ion-item", 18)(4, "ion-label", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](5, "ion-icon", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](6, " Monto depositado ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](7, "ion-input", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayListener"]("ngModelChange", function FormReportPage_form_16_Template_ion_input_ngModelChange_7_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r2);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayBindingSet"](ctx_r2.ammount, $event) || (ctx_r2.ammount = $event);
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"]($event);
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](8, FormReportPage_form_16_div_8_Template, 3, 2, "div", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](9, FormReportPage_form_16_ion_col_9_Template, 3, 2, "ion-col", 23)(10, FormReportPage_form_16_ion_col_10_Template, 3, 2, "ion-col", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](11, "ion-col", 17)(12, "ion-item", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function FormReportPage_form_16_Template_ion_item_click_12_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r2);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r2.abrirCalendario());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](13, "ion-label", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](14, "ion-icon", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](15, "Elige la fecha de tu recibo ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](16, "ion-input", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayListener"]("ngModelChange", function FormReportPage_form_16_Template_ion_input_ngModelChange_16_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r2);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayBindingSet"](ctx_r2.date1, $event) || (ctx_r2.date1 = $event);
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"]($event);
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](17, FormReportPage_form_16_div_17_Template, 2, 1, "div", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](18, "ion-col", 17)(19, "ion-item", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function FormReportPage_form_16_Template_ion_item_click_19_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r2);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r2.presentPopover($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](20, "ion-label", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](21, "ion-icon", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](22, "Elige la hora de tu recibo ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](23, "ion-input", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayListener"]("ngModelChange", function FormReportPage_form_16_Template_ion_input_ngModelChange_23_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r2);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayBindingSet"](ctx_r2.time, $event) || (ctx_r2.time = $event);
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"]($event);
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](24, FormReportPage_form_16_div_24_Template, 2, 1, "div", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](25, "ion-col", 30)(26, "ion-button", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](27, "Continuar");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](28, "br")(29, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("formGroup", ctx_r2.cambiarform);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayProperty"]("ngModel", ctx_r2.ammount);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", (ctx_r2.cambiarform.get("ammount").hasError("pattern") || ctx_r2.cambiarform.get("ammount").hasError("required")) && ctx_r2.cambiarform.get("ammount").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngForOf", ctx_r2.items2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngForOf", ctx_r2.items3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("value", ctx_r2.dateValue2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayProperty"]("ngModel", ctx_r2.date1);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r2.cambiarform.get("calendar").hasError("required") && ctx_r2.cambiarform.get("calendar").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("value", ctx_r2.dateValue3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayProperty"]("ngModel", ctx_r2.time);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r2.cambiarform.get("time").hasError("required") && ctx_r2.cambiarform.get("time").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("disabled", ctx_r2.cambiarform.invalid || ctx_r2.enviando);
  }
}
function FormReportPage_ng_template_18_Template(rf, ctx) {
  if (rf & 1) {
    const _r8 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-datetime", 44, 1);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ionChange", function FormReportPage_ng_template_18_Template_ion_datetime_ionChange_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r8);
      const date_r9 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵreference"](1);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r2.dateValue2 = ctx_r2.formatDate(date_r9.value));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("min", ctx_r2.minDate)("max", ctx_r2.maxDate);
  }
}
function FormReportPage_ng_template_21_Template(rf, ctx) {
  if (rf & 1) {
    const _r10 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-datetime", 45, 2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayListener"]("ngModelChange", function FormReportPage_ng_template_21_Template_ion_datetime_ngModelChange_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r10);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayBindingSet"](ctx_r2.timeInput, $event) || (ctx_r2.timeInput = $event);
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"]($event);
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ionChange", function FormReportPage_ng_template_21_Template_ion_datetime_ionChange_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r10);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r2.formatTime());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("max", ctx_r2.maxDate);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayProperty"]("ngModel", ctx_r2.timeInput);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("showDefaultButtons", true);
  }
}
class FormReportPage {
  constructor(navCtrl, storage, menuProvider, datePipe, commonUtils, popCtrl) {
    this.navCtrl = navCtrl;
    this.storage = storage;
    this.menuProvider = menuProvider;
    this.datePipe = datePipe;
    this.commonUtils = commonUtils;
    this.popCtrl = popCtrl;
    this.items2 = [];
    this.items3 = [];
    this.dateValue2 = '';
    this.dateValue3 = '';
    this.typeInpunt = 'number';
    this.typeAdi = 'tel';
    this.timeFormat = 'HH:mm:ss';
    this.folioReq = '-';
    this.folioAdt = '-';
    this.timeInput = (0,date_fns__WEBPACK_IMPORTED_MODULE_7__["default"])(new Date());
    this.inputchacher = false;
    this.inputRequired = false;
    this.foliotext = false;
    this.hasfolioadt = false;
    this.hasfolioreq = false;
    this.PasosReporte = '';
    this.BolsaActual = 1;
    this.isLoading = false;
    this.enviando = false;
    this.isModalOpen = false;
    this.isOpen = false;
    this.canDismiss = false;
    this.popoverShow = false;
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this.isLoading = true;
      _this.application = _environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
      _this.popoverShow = false;
      try {
        const [pasosRP, bolsa, TipoPago, banco, formatoPago] = yield Promise.all([_this.storage.get('RP_Pasos'), _this.storage.get('RP_Bolsa'), _this.storage.get('RP_TipoPago'), _this.storage.get('RP_Banco'), _this.storage.get('RP_FormatoPago')]);
        console.log('Tipo de banco', TipoPago);
        console.log('Banco', banco);
        _this.TipoPago_arr = TipoPago;
        const itemsReporte = pasosRP.split('>');
        for (let i = 0; i < 3; i++) {
          _this.PasosReporte += itemsReporte[i] + ' > ';
        }
        if (bolsa && bolsa.id == 2) _this.BolsaActual = 2;
        _this.getDate();
        yield _this.getDataPago();
        _this.initializeFormData(formatoPago, banco, TipoPago);
        const keyss = ['ammount', 'folioReq', 'folioAdt'];
        const [ammount_v, folioReq_v, folioAdt_v] = yield Promise.all(keyss.map(k => _this.storage.get(k)));
        if (ammount_v != null) _this.ammount = ammount_v;
        if (folioReq_v != null) _this.folioReq = folioReq_v;
        if (folioAdt_v != null) _this.folioAdt = folioAdt_v;
        _this.isLoading = false;
      } catch (error) {
        console.error('Error:', error);
        _this.commonUtils.mensajeAlert('Error', 'Error inesperado, intente más tarde', '/inicio');
        _this.isLoading = false;
      }
    })();
  }
  getDate() {
    const currentDate = new Date();
    const hours = currentDate.getHours().toString().padStart(2, '0');
    const minutes = currentDate.getMinutes().toString().padStart(2, '0');
    this.currentTime2 = `${hours}:${minutes}`;
  }
  getDataPago() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const [ammount, folioReq, folioAdt, date1, time] = yield Promise.all([_this2.storage.get('ammount'), _this2.storage.get('folioReq'), _this2.storage.get('folioAdt'), _this2.storage.get('date1'), _this2.storage.get('time')]);
      if (ammount) {
        //this.ammount = ammount
        _this2.folioReq = folioReq;
        _this2.folioAdt = folioAdt;
        _this2.date1 = date1;
        _this2.time = time;
      }
    })();
  }
  initializeFormData(formatoPago, banco, TipoPago) {
    formatoPago.forEach(formato => {
      if (formato.banco == banco.id_banco && formato.forma_pago == TipoPago.id) {
        console.log('Formato de pago', formato);
        this.storage.set('RP_imgReq', formato.img_requerido);
        this.processFormatoPago(formato, banco);
      }
    });
  }
  processFormatoPago(formato, banco) {
    this.setupInputSettings(formato, banco);
    this.setupFormLabels(formato);
    this.setupFormFields(formato, banco);
  }
  setupInputSettings(formato, banco) {
    this.folioReq = '';
    if (formato.Label_requerido == 'Hora-HHmmss' || formato.Label_requerido == 'Hora-HHmm') {
      this.inputchacher = true;
      this.hasfolioreq = true;
    } else {
      this.inputchacher = false;
      this.hasfolioreq = false;
    }
    if (formato.Label_adicional != null) {
      this.inputRequired = true;
      this.hasfolioadt = true;
      this.folioAdt = '';
    } else this.hasfolioadt = false;
    this.typeInpunt = 'text';
    if (banco.id_banco == 14 && (this.TipoPago_arr.id == 10 || this.TipoPago_arr.id == 2)) {
      this.typeInpunt = 'number';
    }
    if (banco.id_banco == 6) {
      this.typeInpunt = 'number';
      if (this.TipoPago_arr.id == 3) this.typeInpunt = 'text';
    }
    this.typeAdi = this.typeInpunt;
    this.foliotext = ['Motivo de Pago', 'Beneficiario', 'Concepto'].includes(formato.Label_adicional);
  }
  setupFormLabels(formato) {
    this.items2.push({
      id: formato.id,
      title: formato.Label_requerido
    });
    this.fieldname1 = formato.Label_requerido == 'Hora-HHmmss' || formato.Label_requerido == 'Hora-HHmm' ? null : formato.Label_requerido;
    this.items3.push({
      id: formato.id,
      title: formato.Label_adicional
    });
    this.fieldname2 = formato.Label_adicional === '0' ? null : formato.Label_adicional;
    this.timeFormat = formato.formato_hora;
    this.imgUri = formato.img;
    this.imgUri2 = formato.img2;
  }
  setupFormFields(formato, banco) {
    const numbersanddots = /^(0|[1-9]\d*)(\.\d{1,2})?$/;
    const regexRef = /^[a-zA-Z0-9]+$/i;
    if (banco.id_banco == 4) this.typeInpunt = 'text';
    const concatbooleans = String(this.hasfolioreq) + String(this.hasfolioadt) + String(this.foliotext);
    console.log('concatbooleans', concatbooleans);
    this.cambiarform = new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormGroup({
      ammount: new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.pattern(numbersanddots)]),
      folioReq: new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl('', this.hasfolioreq ? [_angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.minLength(1), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.maxLength(40), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.pattern(regexRef)] : []),
      folioAdt: new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl('', this.hasfolioadt ? [_angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.required] : []),
      calendar: new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.required]),
      time: new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.required])
    });
  }
  dateLimit() {
    //para sumar o restar dias --> (1000 * 60 * 60 * 24 * numerodias)
    const fechaAct = new Date().valueOf();
    const fechaMin = fechaAct - 1000 * 60 * 60 * 24 * 20;
    this.maxDate = this.datePipe.transform(fechaAct, 'yyyy-MM-dd');
    this.minDate = this.datePipe.transform(fechaMin, 'yyyy-MM-dd');
  }
  goToFacturacion(ammount, folioReq, folioAdd, date1, time) {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this3.enviando) return;
      _this3.enviando = true;
      const resHour = yield _this3.validateHour();
      if (!resHour) {
        _this3.getDate();
        _this3.commonUtils.mensajeAlert('Hora Seleccionada', 'La hora que seleccionó es incorrecta, no es posible reportar a futuro de la hora actual, inténtelo de nuevo');
        _this3.enviando = false;
        return;
      }
      if (folioAdd != '-' && _this3.inputRequired == true) _this3.inputRequired = false;
      if (!ammount || !folioReq || !folioAdd || !date1 || !time) {
        console.log("ammount", ammount);
        console.log("folioReq", folioReq);
        console.log("folioAdd", folioAdd);
        console.log("date1", date1);
        console.log("time", time);
        const title = folioReq == 0 ? 'Clave de Rastreo' : 'Campos vacíos';
        const message = folioReq == 0 ? 'Debe ser un valor mayor a 0' : 'Llene los campos faltantes';
        _this3.commonUtils.mensajeAlert(title, message);
        _this3.enviando = false;
      } else if (_this3.inputRequired == true || _this3.inputchacher == false && folioReq == '-') {
        _this3.commonUtils.mensajeAlert('Campos vacíos', 'Llene los campos faltantes');
        _this3.enviando = false;
      } else {
        const resDate = yield _this3.validateDate(date1);
        if (!resDate) {
          _this3.commonUtils.mensajeAlert('Fecha Incorrecta', 'Por favor ingresa una fecha valida, esta debe tener el formato AAAA-MM-DD. Ejemplo: 2026-05-28');
          _this3.enviando = false;
          return;
        }
        if (_this3.inputchacher == true) {
          let timeinputFinal = '';
          let timeinput = time.split(':');
          for (let i = 0; i < timeinput.length; i++) {
            timeinputFinal += timeinput[i];
          }
          folioReq = timeinputFinal;
        }
        _this3.PasosReporte += ammount;
        _this3.storage.set('ammount', ammount);
        _this3.storage.set('folioReq', folioReq);
        _this3.storage.set('folioAdt', folioAdd);
        _this3.storage.set('date1', date1);
        _this3.storage.set('time', time);
        const fechaAct = new Date().valueOf();
        const mesAct = _this3.datePipe.transform(fechaAct, 'MM');
        const mesSel = _this3.datePipe.transform(date1, 'MM');
        if (_this3.BolsaActual == 1 && mesAct == mesSel && _this3.application != 'pagolatino') {
          _this3.commonUtils.mensajeAlert('Aviso', 'Recuerda que solo puedes facturar tus compras en el mes que realizo el deposito.', '/rfc');
          yield _this3.storage.set('facturable', true);
        } else {
          _this3.PasosReporte += ' > No Facturable';
          yield _this3.storage.set('facturable', false);
          if (_this3.BolsaActual == 1 && _this3.application != 'pagolatino') {
            _this3.commonUtils.mensajeAlert('Esta compra ya no es facturable', 'Solo puedes facturar tus compras en el mes en que hiciste el depósito.', '/file');
          } else {
            _this3.navCtrl.navigateRoot('/file');
          }
        }
        yield _this3.storage.set('RP_Pasos', _this3.PasosReporte);
      }
    })();
  }
  showMenu() {
    this.menuProvider.showMenu();
  }
  formatTime() {
    const date = new Date(this.timeInput);
    const hora = date.getHours();
    const minutos = date.getMinutes();
    // Agregar un 0 delante de los minutos si es necesario
    this.time = `${hora.toString().padStart(2, '0')}:${minutos.toString().padStart(2, '0')}`;
  }
  formatDate(value) {
    this.canDismiss = true;
    const fecha = (0,date_fns__WEBPACK_IMPORTED_MODULE_9__["default"])((0,date_fns__WEBPACK_IMPORTED_MODULE_10__["default"])(value), 'yyyy-MM-dd');
    this.date1 = fecha;
    this.setOpen(false);
    setTimeout(() => {
      this.canDismiss = false;
    }, 100);
    return fecha;
  }
  helpAlert() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this4.fieldname1 === null && _this4.fieldname2 === null) {
        _this4.commonUtils.mensajeAlert('Ayuda', 'No hay imagenes de ayuda para este metodo de pago.');
      } else {
        const datos = {
          'imgParams': _this4.imgUri,
          'imgParams2': _this4.imgUri2,
          'fieldname1': _this4.fieldname1,
          'fieldname2': _this4.fieldname2
        };
        // Al volver de la ayuda la página se crea de nuevo y ngOnInit restaura estos datos.
        yield Promise.all([_this4.storage.set('imgAyuda', datos), _this4.storage.set('ammount', _this4.ammount), _this4.storage.set('folioReq', _this4.folioReq), _this4.storage.set('folioAdt', _this4.folioAdt), _this4.storage.set('date1', _this4.date1), _this4.storage.set('time', _this4.time)]);
        _this4.navCtrl.navigateRoot('/form-report-modal');
      }
    })();
  }
  validateHour() {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const [timeHours, timeMinutes] = _this5.time.split(':').map(Number);
      const [currentTime2Hours, currentTime2Minutes] = _this5.currentTime2.split(':').map(Number);
      const timeInMinutes = timeHours * 60 + timeMinutes;
      const currentTime2InMinutes = currentTime2Hours * 60 + currentTime2Minutes;
      const minuteDifference = timeInMinutes - currentTime2InMinutes;
      if (_this5.maxDate === _this5.date1 && minuteDifference > 120) return false;
      return true;
    })();
  }
  validateDate(value) {
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const regexFecha = /^\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12]\d|3[01])$/;
      const formatValid = regexFecha.test(value);
      if (!formatValid) {
        return false;
      }
      const [anio, mes, dia] = value.split('-').map(Number);
      const fechaTest = new Date(anio, mes - 1, dia);
      const fechaReal = fechaTest.getFullYear() === anio && fechaTest.getMonth() === mes - 1 && fechaTest.getDate() === dia;
      return fechaReal ? true : false;
    })();
  }
  setOpen(isOpen) {
    this.isModalOpen = isOpen;
    if (isOpen) this.dateLimit();
    // else this.canDismiss = false;
  }
  presentPopover(e) {
    this.popover.event = e;
    this.isOpen = true;
  }
  abrirCalendario() {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this6.popoverShow == false) {
        _this6.popoverShow = true;
        _this6.dateLimit();
        const popover = yield _this6.popCtrl.create({
          component: _calendar_modal_calendar_modal_page__WEBPACK_IMPORTED_MODULE_2__.CalendarModalPage,
          componentProps: {
            min: _this6.minDate,
            max: _this6.maxDate
          },
          size: 'cover',
          cssClass: 'modal-calendar'
        });
        popover.present();
        const result = yield popover.onWillDismiss();
        const closed = yield popover.onDidDismiss();
        if (closed) _this6.popoverShow = false;
        let infoModal = result;
        if (infoModal.data && infoModal.data.date && infoModal.data.date != '') {
          _this6.dateValue2 = infoModal.data.date;
          _this6.date1 = infoModal.data.date;
          _this6.cambiarform.get('calendar').setValue(infoModal.data.date);
        }
      }
    })();
  }
}
_FormReportPage = FormReportPage;
_FormReportPage.ɵfac = function FormReportPage_Factory(t) {
  return new (t || _FormReportPage)(_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_4__.MenuProvider), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_angular_common__WEBPACK_IMPORTED_MODULE_12__.DatePipe), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_13__.PopoverController));
};
_FormReportPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdefineComponent"]({
  type: _FormReportPage,
  selectors: [["app-form-report"]],
  viewQuery: function FormReportPage_Query(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵviewQuery"](_ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonDatetime, 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵviewQuery"](_c0, 5);
    }
    if (rf & 2) {
      let _t;
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵloadQuery"]()) && (ctx.datetime = _t.first);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵloadQuery"]()) && (ctx.popover = _t.first);
    }
  },
  decls: 22,
  vars: 5,
  consts: [["popover", ""], ["date", ""], ["time", ""], ["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "", "text", "", 3, "click"], ["slot", "primary"], ["float-right", "", "fixed", "", 3, "click"], ["name", "bulb-outline", 1, "small", 2, "border-radius", "50%", "background", "#ff8100", "color", "#fff", "padding", "2px", "margin-right", "5px"], [1, "small"], [1, "pt-home"], [1, "ion-no-margin", "ion-margin-horizontal", "card", "ion-padding-horizontal", "small"], [1, "margin-sm"], [3, "formGroup", "ngSubmit", 4, "ngIf"], [3, "isOpen", "canDismiss"], ["side", "top", "alignment", "center", "size", "cover", 3, "didDismiss", "isOpen"], [3, "ngSubmit", "formGroup"], ["size", "10", "offset", "1"], ["id", "ammount-input1", 1, "input", "pt-2"], ["position", "floating", 1, "position-label-inside"], ["name", "logo-usd", 1, "me-2"], ["aria-label", "Monto depositado", "type", "number", "formControlName", "ammount", "name", "ammount", "required", "", "maxlength", "30", 1, "u-label-bold-center", 3, "ngModelChange", "ngModel"], ["no-lines", "", "class", "ion-text-center", 4, "ngIf"], ["size", "10", "offset", "1", 4, "ngFor", "ngForOf"], ["size", "10", "offset", "1", "id", "folioAdt-input1", 4, "ngFor", "ngForOf"], [1, "input", 3, "click"], ["name", "calendar-outline", 1, "me-2"], ["aria-label", "Elige la fecha de tu recibo", "readonly", "true", "formControlName", "calendar", 1, "u-label-bold-center", 3, "ngModelChange", "value", "ngModel"], ["name", "time-outline", 1, "me-2"], ["aria-label", "Elige la hora de tu recibo", "readonly", "true", "formControlName", "time", 1, "u-label-bold-center", 3, "ngModelChange", "value", "ngModel"], ["size", "10", "offset", "1", 1, "ion-text-center", "pt-3"], ["id", "datos-button86", "type", "submit", "expand", "block", 3, "disabled"], ["no-lines", "", 1, "ion-text-center"], ["class", "error-campo", 4, "ngIf"], [1, "error-campo"], ["class", "input pt-1", 4, "ngIf"], [1, "input", "pt-1"], ["name", "receipt-outline", 1, "me-2"], [2, "font-weight", "bold"], ["required", "", "formControlName", "folioReq", "minlength", "1", "name", "folioReq", 2, "font-size", "100% !important", "font-weight", "bold", "align-content", "center", 3, "ngModelChange", "type", "ngModel"], ["size", "10", "offset", "1", "id", "folioAdt-input1"], ["required", "", "maxlength", "30", "minlength", "1", "formControlName", "folioAdt", "name", "folioAdt", 1, "u-label-bold-center", 3, "ngModelChange", "type", "ngModel"], ["class", "error", 4, "ngIf"], [1, "error"], ["presentation", "date", "displayFormat", "YYYY/MM/DD", 3, "ionChange", "min", "max"], ["mode", "ios", "id", "datetime-mode-ios", "presentation", "time", "cancelText", "Cancelar", "doneText", "Confirmar", 1, "custom-datetime", 3, "ngModelChange", "ionChange", "max", "ngModel", "showDefaultButtons"]],
  template: function FormReportPage_Template(rf, ctx) {
    if (rf & 1) {
      const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 3)(2, "ion-buttons", 4)(3, "ion-back-button", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function FormReportPage_Template_ion_back_button_click_3_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx.navCtrl.back());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](4, "ion-buttons", 6)(5, "ion-button", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function FormReportPage_Template_ion_button_click_5_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx.helpAlert());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](6, "ion-icon", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](7, "span", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](8, "Ayuda");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](9, "ion-title");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](10, "Datos del Pago");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](11, "ion-content", 10)(12, "p", 11)(13, "ion-label", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](14);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](15, "ion-grid", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](16, FormReportPage_form_16_Template, 30, 12, "form", 13);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](17, "ion-modal", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](18, FormReportPage_ng_template_18_Template, 2, 2, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](19, "ion-popover", 15, 0);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("didDismiss", function FormReportPage_Template_ion_popover_didDismiss_19_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx.isOpen = false);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](21, FormReportPage_ng_template_21_Template, 2, 3, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](14);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](ctx.PasosReporte);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", !ctx.isLoading);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("isOpen", ctx.isModalOpen)("canDismiss", ctx.canDismiss);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("isOpen", ctx.isOpen);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_12__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_12__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_8__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_8__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.RequiredValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.MinLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.MaxLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.NgModel, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonDatetime, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonModal, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonPopover, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.NumericValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.SelectValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonBackButton],
  styles: ["ion-modal[_ngcontent-%COMP%] {\n  --width: 290px;\n  --height: 382px;\n  --border-radius: 8px;\n}\n\nion-modal[_ngcontent-%COMP%]   ion-datetime[_ngcontent-%COMP%] {\n  height: 382px;\n}\n\n#timer[_ngcontent-%COMP%] {\n  --width: 200px;\n  --height: 250px;\n  --border-radius: 8px;\n}\n\n#timerContent[_ngcontent-%COMP%] {\n  --overflow: hidden;\n}\n\nion-popover[_ngcontent-%COMP%] {\n  --height: 250px;\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvcGFnZXMvYnV5LXJlcG9ydC9mb3JtLXJlcG9ydC9mb3JtLXJlcG9ydC5wYWdlLnNjc3MiXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IkFBQUE7RUFDSSxjQUFBO0VBQ0EsZUFBQTtFQUNBLG9CQUFBO0FBQ0o7O0FBRUU7RUFDRSxhQUFBO0FBQ0o7O0FBRUU7RUFDRSxjQUFBO0VBQ0EsZUFBQTtFQUNBLG9CQUFBO0FBQ0o7O0FBR0U7RUFDRSxrQkFBQTtBQUFKOztBQUdFO0VBQ0UsZUFBQTtBQUFKIiwic291cmNlc0NvbnRlbnQiOlsiaW9uLW1vZGFsIHtcbiAgICAtLXdpZHRoOiAyOTBweDtcbiAgICAtLWhlaWdodDogMzgycHg7XG4gICAgLS1ib3JkZXItcmFkaXVzOiA4cHg7XG4gIH1cblxuICBpb24tbW9kYWwgaW9uLWRhdGV0aW1lIHtcbiAgICBoZWlnaHQ6IDM4MnB4O1xuICB9XG5cbiAgI3RpbWVyIHtcbiAgICAtLXdpZHRoOiAyMDBweDtcbiAgICAtLWhlaWdodDogMjUwcHg7XG4gICAgLS1ib3JkZXItcmFkaXVzOiA4cHg7XG4gICAgXG4gIH1cblxuICAjdGltZXJDb250ZW50e1xuICAgIC0tb3ZlcmZsb3c6IGhpZGRlbjtcbiAgfVxuXG4gIGlvbi1wb3BvdmVye1xuICAgIC0taGVpZ2h0OiAyNTBweDtcbiAgfVxuXG4vLyAgIGlvbi1tb2RhbCBpb24tZGF0ZXRpbWUge1xuLy8gICAgIGhlaWdodDogMzgycHg7XG4vLyAgIH0iXSwic291cmNlUm9vdCI6IiJ9 */"]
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

/***/ 50094:
/*!******************************************************!*\
  !*** ./node_modules/date-fns/esm/formatISO/index.js ***!
  \******************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   "default": () => (/* binding */ formatISO)
/* harmony export */ });
/* harmony import */ var _toDate_index_js__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../toDate/index.js */ 59103);
/* harmony import */ var _lib_addLeadingZeros_index_js__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ../_lib/addLeadingZeros/index.js */ 53459);
/* harmony import */ var _lib_requiredArgs_index_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../_lib/requiredArgs/index.js */ 64507);



/**
 * @name formatISO
 * @category Common Helpers
 * @summary Format the date according to the ISO 8601 standard (https://support.sas.com/documentation/cdl/en/lrdict/64316/HTML/default/viewer.htm#a003169814.htm).
 *
 * @description
 * Return the formatted date string in ISO 8601 format. Options may be passed to control the parts and notations of the date.
 *
 * @param {Date|Number} date - the original date
 * @param {Object} [options] - an object with options.
 * @param {'extended'|'basic'} [options.format='extended'] - if 'basic', hide delimiters between date and time values.
 * @param {'complete'|'date'|'time'} [options.representation='complete'] - format date, time with local time zone, or both.
 * @returns {String} the formatted date string (in local time zone)
 * @throws {TypeError} 1 argument required
 * @throws {RangeError} `date` must not be Invalid Date
 * @throws {RangeError} `options.format` must be 'extended' or 'basic'
 * @throws {RangeError} `options.representation` must be 'date', 'time' or 'complete'
 *
 * @example
 * // Represent 18 September 2019 in ISO 8601 format (local time zone is UTC):
 * const result = formatISO(new Date(2019, 8, 18, 19, 0, 52))
 * //=> '2019-09-18T19:00:52Z'
 *
 * @example
 * // Represent 18 September 2019 in ISO 8601, short format (local time zone is UTC):
 * const result = formatISO(new Date(2019, 8, 18, 19, 0, 52), { format: 'basic' })
 * //=> '20190918T190052'
 *
 * @example
 * // Represent 18 September 2019 in ISO 8601 format, date only:
 * const result = formatISO(new Date(2019, 8, 18, 19, 0, 52), { representation: 'date' })
 * //=> '2019-09-18'
 *
 * @example
 * // Represent 18 September 2019 in ISO 8601 format, time only (local time zone is UTC):
 * const result = formatISO(new Date(2019, 8, 18, 19, 0, 52), { representation: 'time' })
 * //=> '19:00:52Z'
 */
function formatISO(date, options) {
  var _options$format, _options$representati;
  (0,_lib_requiredArgs_index_js__WEBPACK_IMPORTED_MODULE_0__["default"])(1, arguments);
  var originalDate = (0,_toDate_index_js__WEBPACK_IMPORTED_MODULE_1__["default"])(date);
  if (isNaN(originalDate.getTime())) {
    throw new RangeError('Invalid time value');
  }
  var format = String((_options$format = options === null || options === void 0 ? void 0 : options.format) !== null && _options$format !== void 0 ? _options$format : 'extended');
  var representation = String((_options$representati = options === null || options === void 0 ? void 0 : options.representation) !== null && _options$representati !== void 0 ? _options$representati : 'complete');
  if (format !== 'extended' && format !== 'basic') {
    throw new RangeError("format must be 'extended' or 'basic'");
  }
  if (representation !== 'date' && representation !== 'time' && representation !== 'complete') {
    throw new RangeError("representation must be 'date', 'time', or 'complete'");
  }
  var result = '';
  var tzOffset = '';
  var dateDelimiter = format === 'extended' ? '-' : '';
  var timeDelimiter = format === 'extended' ? ':' : '';

  // Representation is either 'date' or 'complete'
  if (representation !== 'time') {
    var day = (0,_lib_addLeadingZeros_index_js__WEBPACK_IMPORTED_MODULE_2__["default"])(originalDate.getDate(), 2);
    var month = (0,_lib_addLeadingZeros_index_js__WEBPACK_IMPORTED_MODULE_2__["default"])(originalDate.getMonth() + 1, 2);
    var year = (0,_lib_addLeadingZeros_index_js__WEBPACK_IMPORTED_MODULE_2__["default"])(originalDate.getFullYear(), 4);

    // yyyyMMdd or yyyy-MM-dd.
    result = "".concat(year).concat(dateDelimiter).concat(month).concat(dateDelimiter).concat(day);
  }

  // Representation is either 'time' or 'complete'
  if (representation !== 'date') {
    // Add the timezone.
    var offset = originalDate.getTimezoneOffset();
    if (offset !== 0) {
      var absoluteOffset = Math.abs(offset);
      var hourOffset = (0,_lib_addLeadingZeros_index_js__WEBPACK_IMPORTED_MODULE_2__["default"])(Math.floor(absoluteOffset / 60), 2);
      var minuteOffset = (0,_lib_addLeadingZeros_index_js__WEBPACK_IMPORTED_MODULE_2__["default"])(absoluteOffset % 60, 2);
      // If less than 0, the sign is +, because it is ahead of time.
      var sign = offset < 0 ? '+' : '-';
      tzOffset = "".concat(sign).concat(hourOffset, ":").concat(minuteOffset);
    } else {
      tzOffset = 'Z';
    }
    var hour = (0,_lib_addLeadingZeros_index_js__WEBPACK_IMPORTED_MODULE_2__["default"])(originalDate.getHours(), 2);
    var minute = (0,_lib_addLeadingZeros_index_js__WEBPACK_IMPORTED_MODULE_2__["default"])(originalDate.getMinutes(), 2);
    var second = (0,_lib_addLeadingZeros_index_js__WEBPACK_IMPORTED_MODULE_2__["default"])(originalDate.getSeconds(), 2);

    // If there's also date, separate it with time with 'T'
    var separator = result === '' ? '' : 'T';

    // Creates a time string consisting of hour, minute, and second, separated by delimiters, if defined.
    var time = [hour, minute, second].join(timeDelimiter);

    // HHmmss or HH:mm:ss.
    result = "".concat(result).concat(separator).concat(time).concat(tzOffset);
  }
  return result;
}

/***/ })

}]);
//# sourceMappingURL=src_app_pages_buy-report_form-report_form-report_module_ts.js.map