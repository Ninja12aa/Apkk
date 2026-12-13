"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["default-src_app_pages_tab-cupones_cupones_cupones-d_cupones-d_page_ts"],{

/***/ 86089:
/*!*******************************************************************!*\
  !*** ./src/app/pages/cuponera-terminos/cuponera-terminos.page.ts ***!
  \*******************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   CuponeraTerminosPage: () => (/* binding */ CuponeraTerminosPage)
/* harmony export */ });
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @ionic/angular */ 37401);
var _CuponeraTerminosPage;


class CuponeraTerminosPage {
  constructor(modalCtrl) {
    this.modalCtrl = modalCtrl;
  }
  ngOnInit() {
    // Sin bypassSecurityTrustHtml: Angular limpia el HTML (quita scripts y eventos) antes de
    // pintarlo; los términos vienen del servidor y no deben ejecutar código (SEC-14).
    this.terms = this.terminos;
  }
  dismiss() {
    this.modalCtrl.dismiss();
  }
}
_CuponeraTerminosPage = CuponeraTerminosPage;
_CuponeraTerminosPage.ɵfac = function CuponeraTerminosPage_Factory(t) {
  return new (t || _CuponeraTerminosPage)(_angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_1__.ModalController));
};
_CuponeraTerminosPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵdefineComponent"]({
  type: _CuponeraTerminosPage,
  selectors: [["app-cuponera-terminos"]],
  inputs: {
    concepto: "concepto",
    title: "title",
    terminos: "terminos"
  },
  decls: 12,
  vars: 2,
  consts: [["slot", "start"], ["aria-label", "Cerrar", 3, "click"], ["name", "close"], ["id", "terminos-condicion", 1, "innerhtmls", 3, "innerHTML"]],
  template: function CuponeraTerminosPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar")(2, "ion-title");
      _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵtext"](3, "T\u00E9rminos y Condiciones ");
      _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵelementStart"](4, "ion-buttons", 0)(5, "ion-button", 1);
      _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵlistener"]("click", function CuponeraTerminosPage_Template_ion_button_click_5_listener() {
        return ctx.dismiss();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵelement"](6, "ion-icon", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵelementStart"](7, "ion-content")(8, "ion-card")(9, "ion-card-header");
      _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵtext"](10);
      _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵelement"](11, "ion-card-content", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵelementEnd"]()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵadvance"](10);
      _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵtextInterpolate1"](" Cupon ", ctx.title, " ");
      _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵproperty"]("innerHTML", ctx.terms, _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵsanitizeHtml"]);
    }
  },
  dependencies: [_ionic_angular__WEBPACK_IMPORTED_MODULE_1__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_1__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_1__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_1__.IonCardContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_1__.IonCardHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_1__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_1__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_1__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_1__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_1__.IonToolbar],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ }),

/***/ 52247:
/*!***********************************************************************!*\
  !*** ./src/app/pages/tab-cupones/cupones/cupones-d/cupones-d.page.ts ***!
  \***********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   CuponesDPage: () => (/* binding */ CuponesDPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var _cuponera_terminos_cuponera_terminos_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ../../../cuponera-terminos/cuponera-terminos.page */ 86089);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @angular/common */ 60316);

var _CuponesDPage;










function CuponesDPage_ion_label_13_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-label", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](ctx_r0.msgcupon);
  }
}
function CuponesDPage_a_25_Template(rf, ctx) {
  if (rf & 1) {
    const _r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "a", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function CuponesDPage_a_25_Template_a_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r2);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r0.terminosPage(ctx_r0.msgcuponfinded));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, "T\u00E9rminos y Condiciones");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function CuponesDPage_div_26_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Por favor no dejes este valor en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function CuponesDPage_div_26_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Minimo de 3 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function CuponesDPage_div_26_div_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Maximo de 20 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function CuponesDPage_div_26_div_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Sin espacios en blanco y \u00F3 caracteres especiales ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function CuponesDPage_div_26_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, CuponesDPage_div_26_div_1_Template, 2, 0, "div", 25)(2, CuponesDPage_div_26_div_2_Template, 2, 0, "div", 25)(3, CuponesDPage_div_26_div_3_Template, 2, 0, "div", 25)(4, CuponesDPage_div_26_div_4_Template, 2, 0, "div", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("cupon").hasError("required") && ctx_r0.cambiarform.get("cupon").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("cupon").hasError("minlength") && ctx_r0.cambiarform.get("cupon").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("cupon").hasError("maxlength") && ctx_r0.cambiarform.get("cupon").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("cupon").hasError("pattern") && ctx_r0.cambiarform.get("cupon").touched);
  }
}
function CuponesDPage_ion_card_30_p_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "p", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](1, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](2, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](3, "Canjeado");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
}
function CuponesDPage_ion_card_30_p_14_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "p", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, "Hasta el d\u00EDa: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](2, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const cupon_r4 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]().$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](cupon_r4.validity);
  }
}
function CuponesDPage_ion_card_30_p_15_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "p", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, "\u00A1Ganaste! ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](2, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const cupon_r4 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]().$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate2"]("", cupon_r4.comisionCant, "", cupon_r4.concepto, "");
  }
}
function CuponesDPage_ion_card_30_p_16_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "p", 28)(1, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](2, "\u00A1Gana!");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const cupon_r4 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]().$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate2"](" ", cupon_r4.comisionCant, "", cupon_r4.concepto, "");
  }
}
function CuponesDPage_ion_card_30_ion_col_17_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](0, "ion-col", 35);
  }
}
function CuponesDPage_ion_card_30_ion_col_18_Template(rf, ctx) {
  if (rf & 1) {
    const _r5 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-col", 35)(1, "ion-button", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function CuponesDPage_ion_card_30_ion_col_18_Template_ion_button_click_1_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r5);
      const cupon_r4 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]().$implicit;
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r0.CanjearCupon(cupon_r4.title));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](2, "Canjear");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngClass", "btn-" + ctx_r0.application)("disabled", ctx_r0.canjeando);
  }
}
function CuponesDPage_ion_card_30_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-card")(1, "ion-item", 13);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](2, CuponesDPage_ion_card_30_p_2_Template, 4, 0, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](3, "ion-grid")(4, "ion-row")(5, "ion-col", 12)(6, "p", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](7, "Cupon: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](8, "span", 29)(9, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](10);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](11, "p", 28)(12, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](13);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](14, CuponesDPage_ion_card_30_p_14_Template, 4, 1, "p", 30)(15, CuponesDPage_ion_card_30_p_15_Template, 4, 2, "p", 30)(16, CuponesDPage_ion_card_30_p_16_Template, 4, 2, "p", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](17, CuponesDPage_ion_card_30_ion_col_17_Template, 1, 0, "ion-col", 31)(18, CuponesDPage_ion_card_30_ion_col_18_Template, 3, 2, "ion-col", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](19, "ion-col", 32)(20, "a", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function CuponesDPage_ion_card_30_Template_a_click_20_listener() {
      const cupon_r4 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r3).$implicit;
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r0.drawershowdata(cupon_r4));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](21, "Terminos y Condiciones");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()()()();
  }
  if (rf & 2) {
    const cupon_r4 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", cupon_r4.canjeado != false);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](8);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](cupon_r4.title);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"]("", cupon_r4.bolsa, " ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", cupon_r4.canjeado == false);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", cupon_r4.canjeado == true);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", cupon_r4.canjeado == false);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", cupon_r4.canjeado == true);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", cupon_r4.canjeado == false);
  }
}
function CuponesDPage_div_31_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](1, "img", 38)(2, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](3, "h4");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](4, "\u00A1Nada por aqu\u00ED!");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](5, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](6, "No tienes Cupones Disponibles.");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("src", "assets/icon/empty/boleto2-" + ctx_r0.application + ".png", _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵsanitizeUrl"]);
  }
}
class CuponesDPage {
  constructor(navCtrl, authService, storage, loadingCtrl, modalCtrl, commonUtils) {
    this.navCtrl = navCtrl;
    this.authService = authService;
    this.storage = storage;
    this.loadingCtrl = loadingCtrl;
    this.modalCtrl = modalCtrl;
    this.commonUtils = commonUtils;
    this.shouldBounce = true;
    this.dockedHeight = 150;
    this.distanceTop = 0;
    // drawerState = DrawerState.Bottom;
    // states = DrawerState;
    this.minimumHeight = 0;
    this.disableDrag = true;
    this.available = [];
    this.drawobjectcupon = [];
    this.mostrados = 0;
    this.total = 0;
    this.canjeando = false;
    this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
    this.getAvailableCupons();
  }
  doRefreshD(refresher) {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        yield _this.getAvailableCupons();
      } finally {
        refresher.target.complete();
      }
    })();
  }
  dismiss() {
    this.navCtrl.pop();
  }
  goTocupones() {
    this.navCtrl.navigateRoot('/cupones');
  }
  ngOnInit() {
    this.cambiarform = new _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormGroup({
      cupon: new _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.minLength(4), _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.maxLength(20), _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.pattern(this.commonUtils.pattern)])
    });
  }
  getAvailableCupons() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log("Entrando en Cupones 2");
      const loading = yield _this2.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        loading.present();
        const [key, nip] = yield Promise.all([_this2.storage.get('key'), _this2.storage.get('nipc')]);
        const result = yield _this2.authService.postDataLoading('key=' + key + '&nip=' + nip, 'misCupones');
        loading.dismiss();
        console.log("Cupones", result.data);
        for (let i = 0; i < result.data.length; i++) {
          if (result.data[i].canjeado == false && result.data[i].caducado == false) {
            console.log("Disponibles");
            _this2.mostrados = result.data.length;
          } else {
            console.log("Canjeados");
          }
        }
        if (result.exito == false) {} else {
          _this2.available = [];
          for (let i = 0; i < result.data.length; i++) {
            if (result.data[i].caducado != true) {
              if (result.data[i].bolsaID == 3) {
                _this2.concepto = ' Folios CFDI';
              } else if (result.data[i].tipoCom == 1) {
                _this2.concepto = '%';
              } else {
                _this2.concepto = ' PESOS';
              }
              if (result.data[i].bolsaID != 3 && result.data[i].tipoCom == 2) {
                _this2.comisionescant = '$' + result.data[i].comision;
              } else {
                _this2.comisionescant = result.data[i].comision;
              }
              if (result.data[i].comision2 > 0) {
                if (result.data[i].comision3 == 0) {
                  if (result.data[i].tipoCom == 1) {
                    _this2.comisionescant += ', ó Hasta El ' + result.data[i].comision2;
                  } else {
                    _this2.comisionescant += ', ó Hasta ' + result.data[i].comision2;
                  }
                } else {
                  if (result.data[i].bolsaID != 3 && result.data[i].tipoCom == 2) {
                    _this2.comisionescant += ', $' + result.data[i].comision2;
                  } else {
                    _this2.comisionescant += ', ' + result.data[i].comision2;
                  }
                }
              }
              if (result.data[i].comision3 > 0) {
                if (result.data[i].comision4 == 0) {
                  if (result.data[i].tipoCom == 1) {
                    _this2.comisionescant += ', ó Hasta El ' + result.data[i].comision3;
                  } else {
                    _this2.comisionescant += ', ó Hasta ' + result.data[i].comision3;
                  }
                } else {
                  if (result.data[i].bolsaID != 3 && result.data[i].tipoCom == 2) {
                    _this2.comisionescant += ', $' + result.data[i].comision3;
                  } else {
                    _this2.comisionescant += ', ' + result.data[i].comision3;
                  }
                }
              }
              if (result.data[i].comision4 > 0) {
                if (result.data[i].tipoCom == 1) {
                  _this2.comisionescant += ', ó Hasta El ' + result.data[i].comision4;
                } else {
                  if (result.data[i].bolsaID != 3 && result.data[i].tipoCom == 2) {
                    _this2.comisionescant += ', ó Hasta $' + result.data[i].comision4;
                  } else {
                    _this2.comisionescant += ', ó Hasta ' + result.data[i].comision4;
                  }
                }
              }
              _this2.available.push({
                title: result.data[i].cupon,
                validity: result.data[i].vigFormato,
                terms: result.data[i].descripcion,
                canjeado: result.data[i].canjeado,
                caducado: result.data[i].caducado,
                comision: result.data[i].comision,
                comisionCant: _this2.comisionescant,
                concepto: _this2.concepto,
                bolsa: result.data[i].bolsa
              });
            }
          }
        }
      } catch (error) {
        console.error('Error en Cupones', error);
        loading.dismiss();
        const message = error['message'] ? error['message'] : 'Error al obtener cupones,<br>inténtalo de nuevo';
        _this2.commonUtils.mensajeAlert('Error', message);
      }
    })();
  }
  CanjearCupon(canje) {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this3.canjeando) return;
      _this3.canjeando = true;
      _this3.cupon = canje;
      console.log("varCupon::", _this3.cupon);
      const loading = yield _this3.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        yield loading.present();
        const [key, nip] = yield Promise.all([_this3.storage.get('key'), _this3.storage.get('nipc')]);
        const result = yield _this3.authService.postDataLoading('key=' + key + '&nip=' + nip + '&cupon=' + _this3.cupon, 'canjeCupon');
        loading.dismiss();
        console.log("Canjeando:...", result);
        if (result.exito == false) {
          _this3.commonUtils.mensajeAlert('Mensaje', result.mgs);
        } else {
          _this3.commonUtils.mensajeAlert('Mensaje', result.mgs);
          _this3.limpiarCupon();
          _this3.getAvailableCupons();
        }
      } catch (error) {
        console.error('Error en Cupones', error);
        loading.dismiss();
        const message = error['message'] ? error['message'] : 'Error al canjear el cupón,<br>inténtalo de nuevo';
        _this3.commonUtils.mensajeAlert('Ups... ocurrio un error', message);
      } finally {
        _this3.canjeando = false;
      }
    })();
  }
  limpiarCupon() {
    this.cupon = '';
    this.cambiarform.reset();
    this.statusRes = null;
    this.msgcupon = '';
    this.msgcuponfinded = null;
  }
  terminosPage(msgcuponfinded) {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const modal = yield _this4.modalCtrl.create({
        component: _cuponera_terminos_cuponera_terminos_page__WEBPACK_IMPORTED_MODULE_2__.CuponeraTerminosPage,
        componentProps: {
          title: _this4.cupon,
          terminos: msgcuponfinded
        }
      });
      modal.present();
    })();
  }
  keyupper(ev) {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this5.cupon = ev.target.value.toLocaleUpperCase();
      const codigo = _this5.cupon;
      if (_this5.cupon.length >= 4) {
        try {
          const [key, nip] = yield Promise.all([_this5.storage.get('key'), _this5.storage.get('nipc')]);
          const result = yield _this5.authService.postData('key=' + key + '&nip=' + nip + '&cupon=' + codigo, 'GetCuponTerminos');
          if ((ev.target.value || '').toLocaleUpperCase() !== codigo) return;
          if (result.success == false) {
            _this5.statusRes = result.success;
            _this5.msgcupon = result.msg;
          } else {
            _this5.statusRes = result.success;
            _this5.msgcupon = '';
            _this5.msgcuponfinded = result.msg;
          }
        } catch (error) {
          console.error('Error en Cupones', error);
          const message = error['message'] ? error['message'] : 'Error al Obtener Terminos y condiciones,<br>Intentalo de Nuevo';
          _this5.commonUtils.mensajeAlert('Error', message);
        }
      } else if (_this5.cupon.length < 4) {
        _this5.msgcupon = '';
      }
    })();
  }
  dismissdragger() {
    // this.drawerState = DrawerState.Bottom;
  }
  drawComponent() {
    // this.drawerState = DrawerState.Top;
  }
  drawershowdata(cupon) {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this6.drawobjectcupon = cupon;
      // this.drawComponent();
      let modal = yield _this6.modalCtrl.create({
        component: _cuponera_terminos_cuponera_terminos_page__WEBPACK_IMPORTED_MODULE_2__.CuponeraTerminosPage,
        cssClass: 'popover-contact',
        componentProps: {
          concepto: cupon.concepto,
          title: cupon.title,
          terminos: cupon.terms
        },
        animated: true,
        initialBreakpoint: 0.60,
        breakpoints: [0.7, 0.9]
      });
      modal.present();
      console.log("Terminos", cupon);
    })();
  }
}
_CuponesDPage = CuponesDPage;
_CuponesDPage.ɵfac = function CuponesDPage_Factory(t) {
  return new (t || _CuponesDPage)(_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_3__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_4__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.ModalController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__.commonUtilsProvider));
};
_CuponesDPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdefineComponent"]({
  type: _CuponesDPage,
  selectors: [["app-cupones-d"]],
  decls: 32,
  vars: 10,
  consts: [["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "/inicio", "text", ""], [1, "ion-text-md-center"], [1, "page-cuponesD", "pt-home"], ["slot", "fixed", 3, "ionRefresh"], [1, "sizecardcoupon", "margin-sm-2"], [3, "ngSubmit", "formGroup"], [1, "ion-text-center"], ["class", "poslabel error u-text-red", 4, "ngIf"], ["size", "4", 1, "io-align-center"], ["alt", "Cupon", 1, "u-w-70", 3, "src"], ["size", "8"], [1, "nobg"], ["placeholder", "Ingresa el cup\u00F3n", "label", "Ingresa el cup\u00F3n", "labelPlacement", "stacked", "text-center", "", "required", "", "type", "text", "maxlength", "20", "formControlName", "cupon", "name", "cupon", 1, "inputs", "u-fs-1-1em", 3, "ngModelChange", "ionInput", "ngModel"], ["size", "12", 1, "ion-text-center"], ["ion-button", "", "color", "primary", "type", "submit", 1, "cuponbotton", "u-card-94", 3, "disabled"], ["class", "validations u-enlace-accion", "role", "button", "tabindex", "0", "text-center", "", 3, "click", 4, "ngIf"], ["no-textwrap", "", "class", "validations ion-text-center", "no-lines", "", 4, "ngIf"], [1, "ion-text-end", "ion-padding-horizontal"], [4, "ngFor", "ngForOf"], ["class", "vertical-align-content-cupon", 4, "ngIf"], [1, "poslabel", "error", "u-text-red"], ["role", "button", "tabindex", "0", "text-center", "", 1, "validations", "u-enlace-accion", 3, "click"], ["no-textwrap", "", "no-lines", "", 1, "validations", "ion-text-center"], ["notext-wrap", "", "class", "error", 4, "ngIf"], ["notext-wrap", "", 1, "error"], ["class", "ion-text-end cupontextbutton", "style", "font-size: 0.8em !important;", 4, "ngIf"], [1, "ion-text-wrap"], [2, "color", "var(--ion-color-tertiary)"], ["class", "ion-text-wrap", 4, "ngIf"], ["size", "4", 4, "ngIf"], ["size", "12"], ["role", "button", "tabindex", "0", "text-center", "", 1, "posterminos", "u-enlace-accion", 3, "click"], [1, "ion-text-end", "cupontextbutton", 2, "font-size", "0.8em !important"], ["size", "4"], ["size", "small", "item-end", "", "ion-button", "", 1, "cuponbotton", 3, "click", "ngClass", "disabled"], [1, "vertical-align-content-cupon"], ["alt", "", 3, "src"]],
  template: function CuponesDPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 0)(2, "ion-buttons", 1);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](3, "ion-back-button", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](4, "ion-title", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](5, "Cupones disponibles");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](6, "ion-content", 4)(7, "ion-refresher", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ionRefresh", function CuponesDPage_Template_ion_refresher_ionRefresh_7_listener($event) {
        return ctx.doRefreshD($event);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](8, "ion-refresher-content");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](9, "ion-list", 6)(10, "ion-card")(11, "form", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ngSubmit", function CuponesDPage_Template_form_ngSubmit_11_listener() {
        return ctx.cambiarform.valid && ctx.CanjearCupon(ctx.cupon);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](12, "ion-grid", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](13, CuponesDPage_ion_label_13_Template, 2, 1, "ion-label", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](14, "ion-row")(15, "ion-col", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](16, "img", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](17, "ion-col", 12)(18, "ion-item", 13)(19, "ion-input", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayListener"]("ngModelChange", function CuponesDPage_Template_ion_input_ngModelChange_19_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayBindingSet"](ctx.cupon, $event) || (ctx.cupon = $event);
        return $event;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ionInput", function CuponesDPage_Template_ion_input_ionInput_19_listener($event) {
        return ctx.keyupper($event);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](20, "ion-col", 15)(21, "ion-button", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](22, " Canjear cup\u00F3n ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](23, "ion-row")(24, "ion-col", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](25, CuponesDPage_a_25_Template, 2, 0, "a", 17);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](26, CuponesDPage_div_26_Template, 5, 4, "div", 18);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](27, "div", 19)(28, "ion-note");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](29);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](30, CuponesDPage_ion_card_30_Template, 22, 8, "ion-card", 20);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](31, CuponesDPage_div_31_Template, 7, 1, "div", 21);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](11);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("formGroup", ctx.cambiarform);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.statusRes == false);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("src", "assets/icon/menuN/cupon-" + ctx.application + ".png", _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵsanitizeUrl"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayProperty"]("ngModel", ctx.cupon);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("disabled", ctx.cambiarform.invalid || ctx.canjeando);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.statusRes == true);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", (ctx.cambiarform.get("cupon").hasError("minlength") || ctx.cambiarform.get("cupon").hasError("pattern") || ctx.cambiarform.get("cupon").hasError("maxlength") || ctx.cambiarform.get("cupon").hasError("required")) && ctx.cambiarform.get("cupon").touched);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"]("Total: ", ctx.mostrados, "");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngForOf", ctx.available);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.available.length == 0);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_10__.NgClass, _angular_common__WEBPACK_IMPORTED_MODULE_10__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_10__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_7__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_7__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.RequiredValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.MaxLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonList, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonNote, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonRefresher, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonRefresherContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonBackButton],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ })

}]);
//# sourceMappingURL=default-src_app_pages_tab-cupones_cupones_cupones-d_cupones-d_page_ts.js.map