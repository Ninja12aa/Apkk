"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["default-src_app_pages_tab-cupones_cupones_cupones_module_ts"],{

/***/ 66691:
/*!*********************************************************************!*\
  !*** ./src/app/pages/tab-cupones/cupones/cupones-routing.module.ts ***!
  \*********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   CuponesPageRoutingModule: () => (/* binding */ CuponesPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _cupones_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./cupones.page */ 29509);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _CuponesPageRoutingModule;




const routes = [{
  path: '',
  component: _cupones_page__WEBPACK_IMPORTED_MODULE_0__.CuponesPage
}, {
  path: 'cupones-v',
  loadChildren: () => __webpack_require__.e(/*! import() */ "common").then(__webpack_require__.bind(__webpack_require__, /*! ./cupones-v/cupones-v.module */ 60816)).then(m => m.CuponesVPageModule)
}, {
  path: 'cupones-d',
  loadChildren: () => __webpack_require__.e(/*! import() */ "common").then(__webpack_require__.bind(__webpack_require__, /*! ./cupones-d/cupones-d.module */ 69244)).then(m => m.CuponesDPageModule)
}, {
  path: 'terminos',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("common"), __webpack_require__.e("src_app_pages_tab-cupones_cupones_terminos_terminos_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./terminos/terminos.module */ 7792)).then(m => m.TerminosPageModule)
}];
class CuponesPageRoutingModule {}
_CuponesPageRoutingModule = CuponesPageRoutingModule;
_CuponesPageRoutingModule.ɵfac = function CuponesPageRoutingModule_Factory(t) {
  return new (t || _CuponesPageRoutingModule)();
};
_CuponesPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _CuponesPageRoutingModule
});
_CuponesPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](CuponesPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 14082:
/*!*************************************************************!*\
  !*** ./src/app/pages/tab-cupones/cupones/cupones.module.ts ***!
  \*************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   CuponesPageModule: () => (/* binding */ CuponesPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _cupones_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./cupones-routing.module */ 66691);
/* harmony import */ var _cupones_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./cupones.page */ 29509);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _CuponesPageModule;




class CuponesPageModule {}
_CuponesPageModule = CuponesPageModule;
_CuponesPageModule.ɵfac = function CuponesPageModule_Factory(t) {
  return new (t || _CuponesPageModule)();
};
_CuponesPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _CuponesPageModule
});
_CuponesPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _cupones_routing_module__WEBPACK_IMPORTED_MODULE_1__.CuponesPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](CuponesPageModule, {
    declarations: [_cupones_page__WEBPACK_IMPORTED_MODULE_2__.CuponesPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _cupones_routing_module__WEBPACK_IMPORTED_MODULE_1__.CuponesPageRoutingModule]
  });
})();

/***/ }),

/***/ 29509:
/*!***********************************************************!*\
  !*** ./src/app/pages/tab-cupones/cupones/cupones.page.ts ***!
  \***********************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   CuponesPage: () => (/* binding */ CuponesPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var _cuponera_terminos_cuponera_terminos_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ../../cuponera-terminos/cuponera-terminos.page */ 86089);
/* harmony import */ var _cupones_v_cupones_v_page__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! ./cupones-v/cupones-v.page */ 75563);
/* harmony import */ var _cupones_d_cupones_d_page__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! ./cupones-d/cupones-d.page */ 52247);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @angular/common */ 60316);

var _CuponesPage;












function CuponesPage_ion_label_11_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-label", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](ctx_r0.msgcupon);
  }
}
function CuponesPage_a_23_Template(rf, ctx) {
  if (rf & 1) {
    const _r2 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "a", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function CuponesPage_a_23_Template_a_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵrestoreView"](_r2);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵresetView"](ctx_r0.terminosPage(ctx_r0.msgcuponfinded));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, "T\u00E9rminos y Condiciones");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function CuponesPage_div_24_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Por favor no dejes este valor en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function CuponesPage_div_24_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Minimo de 3 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function CuponesPage_div_24_div_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Maximo de 20 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function CuponesPage_div_24_div_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, " Sin espacios en blanco y \u00F3 caracteres especiales ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function CuponesPage_div_24_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "div", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, CuponesPage_div_24_div_1_Template, 2, 0, "div", 20)(2, CuponesPage_div_24_div_2_Template, 2, 0, "div", 20)(3, CuponesPage_div_24_div_3_Template, 2, 0, "div", 20)(4, CuponesPage_div_24_div_4_Template, 2, 0, "div", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("cupon").hasError("required") && ctx_r0.cambiarform.get("cupon").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("cupon").hasError("minlength") && ctx_r0.cambiarform.get("cupon").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("cupon").hasError("maxlength") && ctx_r0.cambiarform.get("cupon").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("cupon").hasError("pattern") && ctx_r0.cambiarform.get("cupon").touched);
  }
}
class CuponesPage {
  constructor(navCtrl, authService, loadingCtrl, storage, modalCtrl, commonUtils
  // private events: Events,
  ) {
    this.navCtrl = navCtrl;
    this.authService = authService;
    this.loadingCtrl = loadingCtrl;
    this.storage = storage;
    this.modalCtrl = modalCtrl;
    this.commonUtils = commonUtils;
    this.canjeando = false;
    this.tab2 = _cupones_d_cupones_d_page__WEBPACK_IMPORTED_MODULE_4__.CuponesDPage;
    this.tab3 = _cupones_v_cupones_v_page__WEBPACK_IMPORTED_MODULE_3__.CuponesVPage;
    this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
  }
  dismiss() {
    this.navCtrl.pop();
  }
  ngOnInit() {
    this.cambiarform = new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormGroup({
      cupon: new _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.minLength(4), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.maxLength(20), _angular_forms__WEBPACK_IMPORTED_MODULE_9__.Validators.pattern(this.commonUtils.pattern)])
    });
  }
  CanjearCupon() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this.canjeando) return;
      _this.canjeando = true;
      const loading = yield _this.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        yield loading.present();
        const [key, nip] = yield Promise.all([_this.storage.get('key'), _this.storage.get('nipc')]);
        const result = yield _this.authService.postData('key=' + key + '&nip=' + nip + '&cupon=' + _this.cupon, 'canjeCupon');
        loading.dismiss();
        if (result.exito == false) {
          _this.commonUtils.mensajeAlert('Mensaje', result.mgs);
        } else {
          _this.commonUtils.mensajeAlert('Mensaje', result.mgs, '/tab-cupones/cupones-d');
        }
      } catch (error) {
        console.error('CanjearCupon', error);
        loading.dismiss();
        const message = error['message'] ? error['message'] : 'Error al canjear el cupón,<br>inténtalo de nuevo';
        _this.commonUtils.mensajeAlert('Error', message);
      } finally {
        _this.canjeando = false;
      }
    })();
  }
  terminosPage(msgcuponfinded) {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const modal = yield _this2.modalCtrl.create({
        component: _cuponera_terminos_cuponera_terminos_page__WEBPACK_IMPORTED_MODULE_2__.CuponeraTerminosPage,
        componentProps: {
          title: _this2.cupon,
          terminos: msgcuponfinded
        }
      });
      modal.present();
    })();
  }
  keyupper(ev) {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this3.cupon = ev.target.value.toLocaleUpperCase();
      const codigo = _this3.cupon;
      if (_this3.cupon.length >= 4) {
        try {
          const [key, nip] = yield Promise.all([_this3.storage.get('key'), _this3.storage.get('nipc')]);
          const result = yield _this3.authService.postData('key=' + key + '&nip=' + nip + '&cupon=' + codigo, 'GetCuponTerminos');
          if ((ev.target.value || '').toLocaleUpperCase() !== codigo) return;
          _this3.statusRes = result.success;
          if (result.success == false) {
            _this3.msgcupon = result.msg;
          } else {
            _this3.msgcupon = '';
            _this3.msgcuponfinded = result.msg;
          }
        } catch (error) {
          console.error('keyupper', error);
          const message = error['message'] ? error['message'] : 'Error al Obtener Terminos y condiciones,<br>Intentalo de Nuevo';
          _this3.commonUtils.mensajeAlert('Error', message);
        }
      } else if (_this3.cupon.length < 4) {
        _this3.msgcupon = '';
      }
    })();
  }
}
_CuponesPage = CuponesPage;
_CuponesPage.ɵfac = function CuponesPage_Factory(t) {
  return new (t || _CuponesPage)(_angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_10__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_5__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_6__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.ModalController), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_7__.commonUtilsProvider));
};
_CuponesPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdefineComponent"]({
  type: _CuponesPage,
  selectors: [["app-cupones"]],
  decls: 25,
  vars: 6,
  consts: [["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "/inicio", "text", ""], [1, "pt-home"], [1, "sizecardcoupon", "margin-sm"], [3, "ngSubmit", "formGroup"], ["class", "poslabel error u-text-red", 4, "ngIf"], ["size", "3", 1, "io-align-center"], ["name", "ticket-outline", "color", "tertiary", 2, "font-size", "3.2rem"], ["size", "9"], [1, "nobg"], ["placeholder", "Ingresa el cup\u00F3n", "label", "Ingresa el cup\u00F3n", "labelPlacement", "stacked", "text-center", "", "required", "", "type", "text", "maxlength", "20", "formControlName", "cupon", "name", "cupon", 1, "inputs", "u-fs-1-1em", 3, "ngModelChange", "ionInput", "ngModel"], ["size", "12", 1, "ion-text-center"], ["ion-button", "", "color", "primary", "type", "submit", 1, "cuponbotton", "u-card-94", 3, "disabled"], [1, "pt-2", "ion-text-center"], ["class", "validations u-enlace-accion", "role", "button", "tabindex", "0", "text-center", "", 3, "click", 4, "ngIf"], ["no-textwrap", "", "class", "validations ion-text-center", "no-lines", "", 4, "ngIf"], [1, "poslabel", "error", "u-text-red"], ["role", "button", "tabindex", "0", "text-center", "", 1, "validations", "u-enlace-accion", 3, "click"], ["no-textwrap", "", "no-lines", "", 1, "validations", "ion-text-center"], ["notext-wrap", "", "class", "error", 4, "ngIf"], ["notext-wrap", "", 1, "error"]],
  template: function CuponesPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 0)(2, "ion-buttons", 1);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](3, "ion-back-button", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](4, "ion-title");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](5, " Cuponera");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](6, "ion-content", 3)(7, "ion-list", 4)(8, "ion-card")(9, "form", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("ngSubmit", function CuponesPage_Template_form_ngSubmit_9_listener() {
        return ctx.cambiarform.valid && ctx.CanjearCupon();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](10, "ion-grid");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](11, CuponesPage_ion_label_11_Template, 2, 1, "ion-label", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](12, "ion-row")(13, "ion-col", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](14, "ion-icon", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](15, "ion-col", 9)(16, "ion-item", 10)(17, "ion-input", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtwoWayListener"]("ngModelChange", function CuponesPage_Template_ion_input_ngModelChange_17_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtwoWayBindingSet"](ctx.cupon, $event) || (ctx.cupon = $event);
        return $event;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("ionInput", function CuponesPage_Template_ion_input_ionInput_17_listener($event) {
        return ctx.keyupper($event);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](18, "ion-col", 12)(19, "ion-button", 13);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](20, " Canjear cup\u00F3n ");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](21, "ion-row", 14)(22, "ion-col");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](23, CuponesPage_a_23_Template, 2, 0, "a", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](24, CuponesPage_div_24_Template, 5, 4, "div", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](9);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("formGroup", ctx.cambiarform);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx.statusRes == false);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtwoWayProperty"]("ngModel", ctx.cupon);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx.cambiarform.invalid || ctx.canjeando);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx.statusRes == true);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", (ctx.cambiarform.get("cupon").hasError("minlength") || ctx.cambiarform.get("cupon").hasError("pattern") || ctx.cambiarform.get("cupon").hasError("maxlength") || ctx.cambiarform.get("cupon").hasError("required")) && ctx.cambiarform.get("cupon").touched);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_12__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_9__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_9__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.RequiredValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.MaxLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonList, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonBackButton],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ })

}]);
//# sourceMappingURL=default-src_app_pages_tab-cupones_cupones_cupones_module_ts.js.map