"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_empresa-breadcrumb_ticket-empresa_ticket-empresa_module_ts"],{

/***/ 11969:
/*!******************************************************************************************!*\
  !*** ./src/app/pages/empresa-breadcrumb/ticket-empresa/ticket-empresa-routing.module.ts ***!
  \******************************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   TicketEmpresaPageRoutingModule: () => (/* binding */ TicketEmpresaPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _ticket_empresa_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./ticket-empresa.page */ 71171);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _TicketEmpresaPageRoutingModule;




const routes = [{
  path: '',
  component: _ticket_empresa_page__WEBPACK_IMPORTED_MODULE_0__.TicketEmpresaPage
}];
class TicketEmpresaPageRoutingModule {}
_TicketEmpresaPageRoutingModule = TicketEmpresaPageRoutingModule;
_TicketEmpresaPageRoutingModule.ɵfac = function TicketEmpresaPageRoutingModule_Factory(t) {
  return new (t || _TicketEmpresaPageRoutingModule)();
};
_TicketEmpresaPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _TicketEmpresaPageRoutingModule
});
_TicketEmpresaPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](TicketEmpresaPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 95224:
/*!**********************************************************************************!*\
  !*** ./src/app/pages/empresa-breadcrumb/ticket-empresa/ticket-empresa.module.ts ***!
  \**********************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   TicketEmpresaPageModule: () => (/* binding */ TicketEmpresaPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _ticket_empresa_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./ticket-empresa-routing.module */ 11969);
/* harmony import */ var _ticket_empresa_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./ticket-empresa.page */ 71171);
/* harmony import */ var src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/services/utils/breadcrum-empresa */ 39110);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @angular/core */ 37580);
var _TicketEmpresaPageModule;





class TicketEmpresaPageModule {}
_TicketEmpresaPageModule = TicketEmpresaPageModule;
_TicketEmpresaPageModule.ɵfac = function TicketEmpresaPageModule_Factory(t) {
  return new (t || _TicketEmpresaPageModule)();
};
_TicketEmpresaPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineNgModule"]({
  type: _TicketEmpresaPageModule
});
_TicketEmpresaPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineInjector"]({
  providers: [src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__.breadcrumEmpresaProvider],
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _ticket_empresa_routing_module__WEBPACK_IMPORTED_MODULE_1__.TicketEmpresaPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵsetNgModuleScope"](TicketEmpresaPageModule, {
    declarations: [_ticket_empresa_page__WEBPACK_IMPORTED_MODULE_2__.TicketEmpresaPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _ticket_empresa_routing_module__WEBPACK_IMPORTED_MODULE_1__.TicketEmpresaPageRoutingModule]
  });
})();

/***/ }),

/***/ 71171:
/*!********************************************************************************!*\
  !*** ./src/app/pages/empresa-breadcrumb/ticket-empresa/ticket-empresa.page.ts ***!
  \********************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   TicketEmpresaPage: () => (/* binding */ TicketEmpresaPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/app/services/utils/breadcrum-empresa */ 39110);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/utils/menu */ 13562);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/common */ 60316);

var _TicketEmpresaPage;










const _c0 = a0 => ({
  "centro": a0
});
function TicketEmpresaPage_ng_container_10_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerStart"](0, 10);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](1, "ion-card", 11)(2, "ion-card-content", 12);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](3, "ion-spinner", 13);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngClass", _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpureFunction1"](1, _c0, ctx_r1.cargando));
  }
}
function TicketEmpresaPage_ng_template_11_ng_container_9_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](1, "ion-item", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("cabecera").res, _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵsanitizeHtml"]);
  }
}
function TicketEmpresaPage_ng_template_11_ng_container_9_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, TicketEmpresaPage_ng_template_11_ng_container_9_ng_container_1_Template, 2, 1, "ng-container", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("cabecera").valid);
  }
}
function TicketEmpresaPage_ng_template_11_ng_container_15_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](1, "ion-item", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("pie").res, _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵsanitizeHtml"]);
  }
}
function TicketEmpresaPage_ng_template_11_ng_container_15_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, TicketEmpresaPage_ng_template_11_ng_container_15_ng_container_1_Template, 2, 1, "ng-container", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("pie").valid);
  }
}
function TicketEmpresaPage_ng_template_11_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-grid", 10)(1, "ion-row")(2, "ion-col", 14)(3, "form", 15)(4, "ion-item", 16)(5, "ion-label", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](6, "ion-icon", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](7, "Cabecera de Ticket ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](8, "ion-input", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](9, TicketEmpresaPage_ng_template_11_ng_container_9_Template, 2, 1, "ng-container", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](10, "ion-item", 16)(11, "ion-label", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](12, "ion-icon", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](13, "Pie de Ticket ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](14, "ion-input", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](15, TicketEmpresaPage_ng_template_11_ng_container_15_Template, 2, 1, "ng-container", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](16, "ion-row")(17, "ion-col", 22)(18, "ion-card", 23)(19, "ion-card-content", 24)(20, "ion-grid", 25)(21, "ion-row", 26)(22, "ion-col", 25)(23, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](24);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](25, "ion-row", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](26, "div", 29)(27, "div", 29)(28, "div", 29)(29, "div", 29)(30, "div", 29)(31, "div", 29)(32, "div", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](33, "ion-row", 26)(34, "ion-col", 30)(35, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](36);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()()()()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](37, "ion-grid", 31)(38, "ion-row", 32)(39, "ion-col", 33)(40, "ion-button", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function TicketEmpresaPage_ng_template_11_Template_ion_button_click_40_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r1.guardarForm());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](41, " Continuar ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](42, "ion-icon", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](43, "ion-button", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function TicketEmpresaPage_ng_template_11_Template_ion_button_click_43_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r1.omitirPaso());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](44, "Omitir paso");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](45, "br");
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("formGroup", ctx_r1.formTicket);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r1.formTicket && ctx_r1.formTicket.get("cabecera").errors && ctx_r1.formTicket.get("cabecera").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r1.formTicket && ctx_r1.formTicket.get("pie").errors && ctx_r1.formTicket.get("pie").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](9);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](ctx_r1.formTicket.get("cabecera").value);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](12);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](ctx_r1.formTicket.get("pie").value);
  }
}
class TicketEmpresaPage {
  constructor(breadcrumEmpresa, navCtrl, storage, menuProvider, authService) {
    this.breadcrumEmpresa = breadcrumEmpresa;
    this.navCtrl = navCtrl;
    this.storage = storage;
    this.menuProvider = menuProvider;
    this.authService = authService;
    this.cargando = false;
  }
  ngOnInit() {
    this.cargando = true;
    this.formTicket = new _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormGroup({
      'cabecera': new _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.minLength(3), _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.maxLength(50), _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required]),
      'pie': new _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.minLength(3), _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.maxLength(50), _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required])
    });
    this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
    this.obtenerInfo();
  }
  siguiente() {
    if (this.application == 'pagolatino') this.navCtrl.navigateRoot('/inicio');else this.navCtrl.navigateRoot('/facturacion-empresa');
  }
  omitirPaso() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (yield _this.breadcrumEmpresa.confirmarOmitir(_this.formTicket.dirty)) _this.siguiente();
    })();
  }
  //Mostrar menu
  showMenu() {
    this.menuProvider.showMenu();
  }
  validarCamposHtml(campo) {
    if (this.formTicket.get(campo).errors) {
      return this.breadcrumEmpresa.validarCampos(this.formTicket.get(campo).errors);
    } else {
      return {
        valid: "",
        res: true
      };
    }
  }
  //envia informacion del formulario a API si es valida la informacion
  guardarForm() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const formData = {
        ticketHead: _this2.formTicket.value.cabecera,
        ticketFooter: _this2.formTicket.value.pie
      };
      let res = yield _this2.breadcrumEmpresa.guardarForm(_this2.formTicket, _this2.key, _this2.nip, formData, 'registroTicktes');
      if (res) _this2.siguiente();
    })();
  }
  obtenerInfo() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        [_this3.key, _this3.nip] = yield Promise.all([_this3.storage.get('key'), _this3.storage.get('nipc')]);
        const res = yield _this3.authService.postData(`key=${_this3.key}&nip=${_this3.nip}`, 'obtenerDatosWizard');
        _this3.cargando = false;
        if (res.validate == false || res.success == false) {
          _this3.breadcrumEmpresa.mostrarMensajeAlert("Error", res.error + ':' + res.message);
          return;
        }
        if (res.GetDatosOtros) {
          _this3.formTicket.get('cabecera').setValue(res.GetDatosOtros.ticketHead);
          _this3.formTicket.get('pie').setValue(res.GetDatosOtros.ticketFooter);
        }
      } catch (err) {
        _this3.cargando = false;
        console.error("Error obtenerInfo", err);
      }
    })();
  }
}
_TicketEmpresaPage = TicketEmpresaPage;
_TicketEmpresaPage.ɵfac = function TicketEmpresaPage_Factory(t) {
  return new (t || _TicketEmpresaPage)(_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_2__.breadcrumEmpresaProvider), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_4__.MenuProvider), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_5__.AuthService));
};
_TicketEmpresaPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdefineComponent"]({
  type: _TicketEmpresaPage,
  selectors: [["app-ticket-empresa"]],
  decls: 13,
  vars: 2,
  consts: [["noLoad", ""], ["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "", "text", "", 3, "click"], [1, "ion-text-md-center"], ["slot", "end", 1, "notification"], ["icon-only", "", "aria-label", "Men\u00FA", 3, "click"], ["name", "menu"], [1, "pt-home"], ["class", "margin-sm", 4, "ngIf", "ngIfElse"], [1, "margin-sm"], [1, "ion-text-center"], [1, "u-h-auto", 3, "ngClass"], ["name", "bubbles"], ["size", "12"], [3, "formGroup"], [1, "input"], ["position", "floating", 1, "position-label-inside"], ["name", "list-outline", 1, "me-2"], ["aria-label", "Cabecera de Ticket", "text-center", "", "type", "text", "formControlName", "cabecera", "minlength", "3", "maxlength", "50"], [4, "ngIf"], ["aria-label", "Pie de Ticket", "text-center", "", "type", "text", "formControlName", "pie", "minlength", "3", "maxlength", "50"], ["size", "12", 1, "ion-align-center"], [1, "ticket-card"], [1, "border-load-img"], [1, "u-h-full"], [1, "u-h-30"], [2, "font-size", "12px !important"], [2, "height", "60%"], [1, "u-skeleton-bar"], ["text-center", "", 1, "u-h-full"], [1, "margin-sm", "ion-text-center"], [1, "pt-2"], ["size", "12", 1, "u-p-0"], ["expand", "block", 3, "click"], ["slot", "end", "name", "chevron-forward-outline"], ["expand", "block", "fill", "clear", 3, "click"], [1, "nobg", "nomp", 3, "innerHTML"]],
  template: function TicketEmpresaPage_Template(rf, ctx) {
    if (rf & 1) {
      const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 1)(2, "ion-buttons", 2)(3, "ion-back-button", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function TicketEmpresaPage_Template_ion_back_button_click_3_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx.navCtrl.back());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](4, "ion-title", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](5, "Ticket");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](6, "ion-buttons", 5)(7, "ion-button", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function TicketEmpresaPage_Template_ion_button_click_7_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx.showMenu());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](8, "ion-icon", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](9, "ion-content", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](10, TicketEmpresaPage_ng_container_10_Template, 4, 3, "ng-container", 9)(11, TicketEmpresaPage_ng_template_11_Template, 46, 5, "ng-template", null, 0, _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplateRefExtractor"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    }
    if (rf & 2) {
      const noLoad_r4 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵreference"](12);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](10);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.cargando)("ngIfElse", noLoad_r4);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_9__.NgClass, _angular_common__WEBPACK_IMPORTED_MODULE_9__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_7__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_7__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.MinLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.MaxLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonCardContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonSpinner, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonBackButton],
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

/***/ })

}]);
//# sourceMappingURL=src_app_pages_empresa-breadcrumb_ticket-empresa_ticket-empresa_module_ts.js.map