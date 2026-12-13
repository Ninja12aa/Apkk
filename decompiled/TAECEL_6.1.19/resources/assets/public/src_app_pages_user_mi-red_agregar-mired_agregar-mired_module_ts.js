"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_user_mi-red_agregar-mired_agregar-mired_module_ts"],{

/***/ 35466:
/*!*********************************************************************************!*\
  !*** ./src/app/pages/user/mi-red/agregar-mired/agregar-mired-routing.module.ts ***!
  \*********************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   AgregarMiredPageRoutingModule: () => (/* binding */ AgregarMiredPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _agregar_mired_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./agregar-mired.page */ 97756);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _AgregarMiredPageRoutingModule;




const routes = [{
  path: '',
  component: _agregar_mired_page__WEBPACK_IMPORTED_MODULE_0__.AgregarMiredPage
}];
class AgregarMiredPageRoutingModule {}
_AgregarMiredPageRoutingModule = AgregarMiredPageRoutingModule;
_AgregarMiredPageRoutingModule.ɵfac = function AgregarMiredPageRoutingModule_Factory(t) {
  return new (t || _AgregarMiredPageRoutingModule)();
};
_AgregarMiredPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _AgregarMiredPageRoutingModule
});
_AgregarMiredPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](AgregarMiredPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 61651:
/*!*************************************************************************!*\
  !*** ./src/app/pages/user/mi-red/agregar-mired/agregar-mired.module.ts ***!
  \*************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   AgregarMiredPageModule: () => (/* binding */ AgregarMiredPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../../shared/shared.module */ 93887);
/* harmony import */ var _agregar_mired_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./agregar-mired-routing.module */ 35466);
/* harmony import */ var _agregar_mired_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./agregar-mired.page */ 97756);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _AgregarMiredPageModule;




class AgregarMiredPageModule {}
_AgregarMiredPageModule = AgregarMiredPageModule;
_AgregarMiredPageModule.ɵfac = function AgregarMiredPageModule_Factory(t) {
  return new (t || _AgregarMiredPageModule)();
};
_AgregarMiredPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _AgregarMiredPageModule
});
_AgregarMiredPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _agregar_mired_routing_module__WEBPACK_IMPORTED_MODULE_1__.AgregarMiredPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](AgregarMiredPageModule, {
    declarations: [_agregar_mired_page__WEBPACK_IMPORTED_MODULE_2__.AgregarMiredPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _agregar_mired_routing_module__WEBPACK_IMPORTED_MODULE_1__.AgregarMiredPageRoutingModule]
  });
})();

/***/ }),

/***/ 97756:
/*!***********************************************************************!*\
  !*** ./src/app/pages/user/mi-red/agregar-mired/agregar-mired.page.ts ***!
  \***********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   AgregarMiredPage: () => (/* binding */ AgregarMiredPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var _environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../../../../../environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ../../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _shared_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! ../../../../shared/solo-numeros.directive */ 52548);

var _AgregarMiredPage;










function AgregarMiredPage_ion_item_13_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Por favor no dejes este valor en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function AgregarMiredPage_ion_item_13_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Minimo de 4 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function AgregarMiredPage_ion_item_13_div_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Maximo de 30 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function AgregarMiredPage_ion_item_13_div_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Solo ingrese letras ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function AgregarMiredPage_ion_item_13_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-item", 6);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, AgregarMiredPage_ion_item_13_div_1_Template, 2, 0, "div", 15)(2, AgregarMiredPage_ion_item_13_div_2_Template, 2, 0, "div", 15)(3, AgregarMiredPage_ion_item_13_div_3_Template, 2, 0, "div", 15)(4, AgregarMiredPage_ion_item_13_div_4_Template, 2, 0, "div", 15);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("nombre").hasError("required") && ctx_r0.cambiarform.get("nombre").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("nombre").hasError("minlength") && ctx_r0.cambiarform.get("nombre").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("nombre").hasError("maxlength") && ctx_r0.cambiarform.get("nombre").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("nombre").hasError("pattern") && ctx_r0.cambiarform.get("nombre").touched);
  }
}
function AgregarMiredPage_ion_item_19_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Por favor no dejes este valor en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function AgregarMiredPage_ion_item_19_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Minimo de 4 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function AgregarMiredPage_ion_item_19_div_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Maximo de 30 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function AgregarMiredPage_ion_item_19_div_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Solo ingrese letras ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function AgregarMiredPage_ion_item_19_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-item", 6);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, AgregarMiredPage_ion_item_19_div_1_Template, 2, 0, "div", 15)(2, AgregarMiredPage_ion_item_19_div_2_Template, 2, 0, "div", 15)(3, AgregarMiredPage_ion_item_19_div_3_Template, 2, 0, "div", 15)(4, AgregarMiredPage_ion_item_19_div_4_Template, 2, 0, "div", 15);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("apellidos").hasError("required") && ctx_r0.cambiarform.get("apellidos").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("apellidos").hasError("minlength") && ctx_r0.cambiarform.get("apellidos").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("apellidos").hasError("maxlength") && ctx_r0.cambiarform.get("apellidos").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("apellidos").hasError("pattern") && ctx_r0.cambiarform.get("apellidos").touched);
  }
}
function AgregarMiredPage_ion_item_25_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Por favor ingresa un correo ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function AgregarMiredPage_ion_item_25_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Ingrese un correo electronico valido ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function AgregarMiredPage_ion_item_25_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-item", 6);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, AgregarMiredPage_ion_item_25_div_1_Template, 2, 0, "div", 15)(2, AgregarMiredPage_ion_item_25_div_2_Template, 2, 0, "div", 15);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("email").hasError("required") && ctx_r0.cambiarform.get("email").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("email").hasError("pattern") && ctx_r0.cambiarform.get("email").touched);
  }
}
function AgregarMiredPage_ion_item_31_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Por favor ingrese su telefono ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function AgregarMiredPage_ion_item_31_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Por Favor Ingrese 10 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function AgregarMiredPage_ion_item_31_div_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Por Favor Ingrese 10 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function AgregarMiredPage_ion_item_31_div_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Solo ingrese solo numeros ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function AgregarMiredPage_ion_item_31_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-item", 6);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, AgregarMiredPage_ion_item_31_div_1_Template, 2, 0, "div", 15)(2, AgregarMiredPage_ion_item_31_div_2_Template, 2, 0, "div", 15)(3, AgregarMiredPage_ion_item_31_div_3_Template, 2, 0, "div", 15)(4, AgregarMiredPage_ion_item_31_div_4_Template, 2, 0, "div", 15);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("telefono").hasError("required") && ctx_r0.cambiarform.get("telefono").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("telefono").hasError("minlength") && ctx_r0.cambiarform.get("telefono").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("telefono").hasError("maxlength") && ctx_r0.cambiarform.get("telefono").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("telefono").hasError("pattern") && ctx_r0.cambiarform.get("telefono").touched);
  }
}
function AgregarMiredPage_ion_item_37_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Por favor no dejes este valor en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function AgregarMiredPage_ion_item_37_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Minimo de 4 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function AgregarMiredPage_ion_item_37_div_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Maximo de 30 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function AgregarMiredPage_ion_item_37_div_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Solo ingrese letras, n\u00FAmeros, punto, & o guion ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function AgregarMiredPage_ion_item_37_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-item", 6);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, AgregarMiredPage_ion_item_37_div_1_Template, 2, 0, "div", 15)(2, AgregarMiredPage_ion_item_37_div_2_Template, 2, 0, "div", 15)(3, AgregarMiredPage_ion_item_37_div_3_Template, 2, 0, "div", 15)(4, AgregarMiredPage_ion_item_37_div_4_Template, 2, 0, "div", 15);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("nombreComercial").hasError("required") && ctx_r0.cambiarform.get("nombreComercial").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("nombreComercial").hasError("minlength") && ctx_r0.cambiarform.get("nombreComercial").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("nombreComercial").hasError("maxlength") && ctx_r0.cambiarform.get("nombreComercial").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("nombreComercial").hasError("pattern") && ctx_r0.cambiarform.get("nombreComercial").touched);
  }
}
class AgregarMiredPage {
  constructor(navCtrl, alertCtrl, authService, loadingCtrl, storage, commonUtils) {
    this.navCtrl = navCtrl;
    this.alertCtrl = alertCtrl;
    this.authService = authService;
    this.loadingCtrl = loadingCtrl;
    this.storage = storage;
    this.commonUtils = commonUtils;
    this.enviando = false;
    this.via = this.application == "taecel" ? "1" : "2";
    this.application = _environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
  }
  agregarPerfil() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this.enviando) return;
      _this.enviando = true;
      const loading = yield _this.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        yield loading.present();
        const [key, nip] = yield Promise.all([_this.storage.get('key'), _this.storage.get('nipc')]);
        const params = {
          key: key,
          nip: nip,
          nombre: _this.nombre,
          nombreComercial: _this.nombreComercial,
          apellidos: _this.apellidos,
          telefono: _this.telefono,
          email: _this.email,
          via: _this.via
        };
        const uri = _this.commonUtils.serializeParams(params);
        const result = yield _this.authService.postData2(uri, 'agregarContacto');
        loading.dismiss();
        if (result.success == false) {
          _this.commonUtils.mensajeAlert('Validación', `Error : ${result.error} - ${result.message}`);
        } else {
          _this.commonUtils.mensajeAlert('Listo', result.message, '/mi-red');
        }
      } catch (error) {
        console.error('Error ->', error);
        loading.dismiss();
        const message = error.message || 'Error al Obtener red del perfil,<br>Intentalo de Nuevo';
        _this.commonUtils.mensajeAlert('Ups... ocurrio un error', message);
      } finally {
        _this.enviando = false;
      }
    })();
  }
  ngOnInit() {
    this.cambiarform = new _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormGroup({
      nombreComercial: new _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.pattern(/^[a-zA-ZÀ-ÿñÑ\s0-9.&-]*$/), _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.minLength(4), _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.maxLength(30)]),
      nombre: new _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.pattern(this.commonUtils.patternNames), _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.minLength(4), _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.maxLength(30)]),
      apellidos: new _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.pattern(this.commonUtils.patternNames), _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.minLength(4), _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.maxLength(30)]),
      telefono: new _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.minLength(10), _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.maxLength(10), _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.pattern(/^-?(0|[1-9]\d*)?$/)]),
      email: new _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.pattern(this.commonUtils.EMAILPATTERN)])
    });
  }
}
_AgregarMiredPage = AgregarMiredPage;
_AgregarMiredPage.ɵfac = function AgregarMiredPage_Factory(t) {
  return new (t || _AgregarMiredPage)(_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_4__.commonUtilsProvider));
};
_AgregarMiredPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdefineComponent"]({
  type: _AgregarMiredPage,
  selectors: [["app-agregar-mired"]],
  decls: 43,
  vars: 22,
  consts: [[1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "", "text", "", 3, "click"], [1, "pt-home"], ["novalidate", "", 1, "margin-sm", 3, "ngSubmit", "formGroup"], [1, "my-2"], [1, "nobg"], ["formControlName", "nombre", "aria-label", "Nombre", 1, "inputs", 3, "ngModelChange", "ngModel"], ["class", "nobg", 4, "ngIf"], ["formControlName", "apellidos", "aria-label", "Apellidos", 1, "inputs", 3, "ngModelChange", "ngModel"], ["formControlName", "email", "aria-label", "Correo", 1, "inputs", 3, "ngModelChange", "ngModel"], ["type", "tel", "appSoloNumeros", "", "maxlength", "10", "minlength", "10", "formControlName", "telefono", "aria-label", "Telefono", 1, "inputs", 3, "ngModelChange", "ngModel"], ["formControlName", "nombreComercial", "aria-label", "Nombre comercial", 1, "inputs", 3, "ngModelChange", "ngModel"], ["size", "12", 1, "ion-text-center"], ["ion-button", "", "round", "", "type", "submit", "expand", "block", 3, "disabled"], ["class", "error", 4, "ngIf"], [1, "error"]],
  template: function AgregarMiredPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 0)(2, "ion-buttons", 1)(3, "ion-back-button", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function AgregarMiredPage_Template_ion_back_button_click_3_listener() {
        return ctx.navCtrl.back();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](4, "ion-title");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](5, " Agregar Contacto");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](6, "ion-content", 3)(7, "form", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ngSubmit", function AgregarMiredPage_Template_form_ngSubmit_7_listener() {
        return ctx.agregarPerfil();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](8, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](9, "ion-label", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](10, "Nombre: ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](11, "ion-item", 6)(12, "ion-input", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayListener"]("ngModelChange", function AgregarMiredPage_Template_ion_input_ngModelChange_12_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayBindingSet"](ctx.nombre, $event) || (ctx.nombre = $event);
        return $event;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](13, AgregarMiredPage_ion_item_13_Template, 5, 4, "ion-item", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](14, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](15, "ion-label", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](16, "Apellidos: ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](17, "ion-item", 6)(18, "ion-input", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayListener"]("ngModelChange", function AgregarMiredPage_Template_ion_input_ngModelChange_18_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayBindingSet"](ctx.apellidos, $event) || (ctx.apellidos = $event);
        return $event;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](19, AgregarMiredPage_ion_item_19_Template, 5, 4, "ion-item", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](20, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](21, "ion-label", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](22, "Correo: ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](23, "ion-item", 6)(24, "ion-input", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayListener"]("ngModelChange", function AgregarMiredPage_Template_ion_input_ngModelChange_24_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayBindingSet"](ctx.email, $event) || (ctx.email = $event);
        return $event;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](25, AgregarMiredPage_ion_item_25_Template, 3, 2, "ion-item", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](26, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](27, "ion-label", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](28, "Telefono: ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](29, "ion-item", 6)(30, "ion-input", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayListener"]("ngModelChange", function AgregarMiredPage_Template_ion_input_ngModelChange_30_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayBindingSet"](ctx.telefono, $event) || (ctx.telefono = $event);
        return $event;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](31, AgregarMiredPage_ion_item_31_Template, 5, 4, "ion-item", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](32, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](33, "ion-label", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](34, "Nombre comercial: ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](35, "ion-item", 6)(36, "ion-input", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayListener"]("ngModelChange", function AgregarMiredPage_Template_ion_input_ngModelChange_36_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayBindingSet"](ctx.nombreComercial, $event) || (ctx.nombreComercial = $event);
        return $event;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](37, AgregarMiredPage_ion_item_37_Template, 5, 4, "ion-item", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](38, "ion-row")(39, "ion-col", 13)(40, "ion-button", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](41, "Agregar");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](42, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](7);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("formGroup", ctx.cambiarform);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵclassProp"]("error1", !ctx.cambiarform.controls.nombre.valid && ctx.cambiarform.controls.nombre.dirty);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayProperty"]("ngModel", ctx.nombre);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", (ctx.cambiarform.get("nombre").hasError("minlength") || ctx.cambiarform.get("nombre").hasError("maxlength") || ctx.cambiarform.get("nombre").hasError("pattern") || ctx.cambiarform.get("nombre").hasError("required")) && ctx.cambiarform.get("nombre").touched);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵclassProp"]("error1", !ctx.cambiarform.controls.apellidos.valid && ctx.cambiarform.controls.apellidos.dirty);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayProperty"]("ngModel", ctx.apellidos);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", (ctx.cambiarform.get("apellidos").hasError("minlength") || ctx.cambiarform.get("apellidos").hasError("maxlength") || ctx.cambiarform.get("apellidos").hasError("pattern") || ctx.cambiarform.get("apellidos").hasError("required")) && ctx.cambiarform.get("apellidos").touched);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵclassProp"]("error1", !ctx.cambiarform.controls.email.valid && ctx.cambiarform.controls.email.dirty);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayProperty"]("ngModel", ctx.email);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", (ctx.cambiarform.get("email").hasError("minlength") || ctx.cambiarform.get("email").hasError("maxlength") || ctx.cambiarform.get("email").hasError("pattern") || ctx.cambiarform.get("email").hasError("required")) && ctx.cambiarform.get("email").touched);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵclassProp"]("error1", !ctx.cambiarform.controls.telefono.valid && ctx.cambiarform.controls.telefono.dirty);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayProperty"]("ngModel", ctx.telefono);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", (ctx.cambiarform.get("telefono").hasError("minlength") || ctx.cambiarform.get("telefono").hasError("maxlength") || ctx.cambiarform.get("telefono").hasError("pattern") || ctx.cambiarform.get("telefono").hasError("required")) && ctx.cambiarform.get("telefono").touched);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵclassProp"]("error1", !ctx.cambiarform.controls.nombre.valid && ctx.cambiarform.controls.nombre.dirty);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayProperty"]("ngModel", ctx.nombreComercial);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", (ctx.cambiarform.get("nombreComercial").hasError("minlength") || ctx.cambiarform.get("nombreComercial").hasError("maxlength") || ctx.cambiarform.get("nombreComercial").hasError("pattern") || ctx.cambiarform.get("nombreComercial").hasError("required")) && ctx.cambiarform.get("nombreComercial").touched);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("disabled", ctx.cambiarform.invalid || ctx.enviando);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_10__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_7__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_7__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.MinLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.MaxLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonBackButton, _shared_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_5__.SoloNumerosDirective],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ })

}]);
//# sourceMappingURL=src_app_pages_user_mi-red_agregar-mired_agregar-mired_module_ts.js.map