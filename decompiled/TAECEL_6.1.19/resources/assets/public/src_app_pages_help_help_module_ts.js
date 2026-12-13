"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_help_help_module_ts"],{

/***/ 51103:
/*!***************************************************!*\
  !*** ./src/app/pages/help/help-routing.module.ts ***!
  \***************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   HelpPageRoutingModule: () => (/* binding */ HelpPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _help_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./help.page */ 92593);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _HelpPageRoutingModule;




const routes = [{
  path: '',
  component: _help_page__WEBPACK_IMPORTED_MODULE_0__.HelpPage
}];
class HelpPageRoutingModule {}
_HelpPageRoutingModule = HelpPageRoutingModule;
_HelpPageRoutingModule.ɵfac = function HelpPageRoutingModule_Factory(t) {
  return new (t || _HelpPageRoutingModule)();
};
_HelpPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _HelpPageRoutingModule
});
_HelpPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](HelpPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 22222:
/*!*******************************************!*\
  !*** ./src/app/pages/help/help.module.ts ***!
  \*******************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   HelpPageModule: () => (/* binding */ HelpPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../shared/shared.module */ 93887);
/* harmony import */ var _help_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./help-routing.module */ 51103);
/* harmony import */ var _help_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./help.page */ 92593);
/* harmony import */ var _components_components_module__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! ../../components/components.module */ 55553);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @angular/core */ 37580);
var _HelpPageModule;





class HelpPageModule {}
_HelpPageModule = HelpPageModule;
_HelpPageModule.ɵfac = function HelpPageModule_Factory(t) {
  return new (t || _HelpPageModule)();
};
_HelpPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineNgModule"]({
  type: _HelpPageModule
});
_HelpPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _help_routing_module__WEBPACK_IMPORTED_MODULE_1__.HelpPageRoutingModule, _components_components_module__WEBPACK_IMPORTED_MODULE_3__.ComponentsModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵsetNgModuleScope"](HelpPageModule, {
    declarations: [_help_page__WEBPACK_IMPORTED_MODULE_2__.HelpPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _help_routing_module__WEBPACK_IMPORTED_MODULE_1__.HelpPageRoutingModule, _components_components_module__WEBPACK_IMPORTED_MODULE_3__.ComponentsModule]
  });
})();

/***/ }),

/***/ 92593:
/*!*****************************************!*\
  !*** ./src/app/pages/help/help.page.ts ***!
  \*****************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   HelpPage: () => (/* binding */ HelpPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var src_app_services_chatwoot_chatwoot_service__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/chatwoot/chatwoot.service */ 87233);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _components_tabs_tabs_component__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! ../../components/tabs/tabs.component */ 62075);

var _HelpPage;









function HelpPage_ion_col_50_Template(rf, ctx) {
  if (rf & 1) {
    const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-col", 26)(1, "ion-chip", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function HelpPage_ion_col_50_Template_ion_chip_click_1_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r1);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r1.abrirChat());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](2, "ion-icon", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](3, "ion-label");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](4, "Chat en l\u00EDnea");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
  }
}
function HelpPage_ng_container_61_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](1, "ion-col", 17)(2, "ion-chip", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function HelpPage_ng_container_61_Template_ion_chip_click_2_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r1.navigateToLink("whatsappSupport"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](3, "ion-icon", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](4, "ion-label");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](5, "Soporte");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](6, "ion-col", 17)(7, "ion-chip", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function HelpPage_ng_container_61_Template_ion_chip_click_7_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r1.navigateToLink("whatsapp"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](8, "ion-icon", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](9, "ion-label");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](10, "Ventas");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerEnd"]();
  }
}
function HelpPage_ion_row_62_Template(rf, ctx) {
  if (rf & 1) {
    const _r4 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-row", 31)(1, "ion-col", 17)(2, "ion-chip", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function HelpPage_ion_row_62_Template_ion_chip_click_2_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r4);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r1.navigateToLink("sms"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](3, "ion-icon", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](4, "ion-label");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](5, "Ayuda sms");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()();
  }
}
class HelpPage {
  constructor(authService, storage, alertCtrl, platform, chatwoot) {
    this.authService = authService;
    this.storage = storage;
    this.alertCtrl = alertCtrl;
    this.platform = platform;
    this.chatwoot = chatwoot;
    this.nombre = '';
    this.email = '';
    this.noCuenta = '';
    this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
  }
  abrirChat() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        yield _this.chatwoot.abrir();
      } catch {
        const alert = yield _this.alertCtrl.create({
          header: 'Sin conexión',
          message: 'No pudimos abrir el chat. Revisa tu conexión a internet e inténtalo de nuevo.',
          buttons: ['Aceptar']
        });
        alert.present();
      }
    })();
  }
  navigateToLink(type) {
    const whathref = this.application == 'pagolatino' ? 'whatsapp://send?phone=+1' : 'whatsapp://send?phone=+521';
    let url = '';
    let complement = '';
    switch (type) {
      case 'call':
        url = "tel:" + (this.telefono || '').replace(/\s+/g, '');
        break;
      case 'whatsapp':
        url = whathref + (this.whatsapp || '').replace(/\s+/g, '');
        complement = '&text=' + encodeURIComponent(`Hola, deseo más informacion sobre ${this.application}.`);
        break;
      case 'whatsappSupport':
        url = whathref + (this.whatsappSupport || '').replace(/\s+/g, '');
        complement = '&text=' + encodeURIComponent(`Hola, necesito ayuda con mi app ${this.application}.`);
        break;
      case 'sms':
        url = "sms:" + (this.telefono || '').replace(/\s+/g, '');
        complement = '?&body=' + encodeURIComponent(`Hola, necesito ayuda con mi app ${this.application}.`);
        break;
    }
    window.location.href = url + complement;
  }
  emailLink() {
    window.open('mailto:info@' + this.dominio, '_blank');
  }
  ngOnInit() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const [perfil, cuenta, infoApp] = yield Promise.all([_this2.storage.get('perfil'), _this2.storage.get('cuenta'), _this2.authService.getInfoApp()]);
      if (perfil) {
        _this2.nombre = perfil.nombre;
        _this2.email = perfil.mail;
      }
      ;
      if (cuenta) _this2.noCuenta = cuenta.uid;
      if (infoApp) {
        _this2.telefono = infoApp.telefono;
        _this2.dominio = infoApp.dominio;
        _this2.whatsapp = infoApp.whatsapp;
        _this2.whatsappSupport = infoApp.whatsappSupport;
        const horarios = infoApp.horario.horario;
        _this2.horarios = horarios.replace(/\|/g, '<br>');
      }
      ;
    })();
  }
  califica() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const alert = yield _this3.alertCtrl.create({
        header: 'Ayudanos a Mejorar',
        message: '¡Por favor danos una calificación y escríbenos un comentario, solo te tomara unos segundos!',
        buttons: [{
          text: 'En otro momento',
          role: 'cancel'
        }, {
          text: 'Calificar app',
          handler: () => _this3.goToRate()
        }]
      });
      alert.present();
    })();
  }
  goToRate() {
    const appStoreUrl = this.platform.is("ios") ? `itms-apps://itunes.apple.com/app/id${src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLE_ID}?action=write-review` : `market://details?id=${src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.ANDROID_ID}`;
    window.location.href = appStoreUrl;
  }
}
_HelpPage = HelpPage;
_HelpPage.ɵfac = function HelpPage_Factory(t) {
  return new (t || _HelpPage)(_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_7__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.Platform), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_chatwoot_chatwoot_service__WEBPACK_IMPORTED_MODULE_4__.ChatwootService));
};
_HelpPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdefineComponent"]({
  type: _HelpPage,
  selectors: [["app-help"]],
  decls: 69,
  vars: 11,
  consts: [["mode", "ios", 3, "translucent"], ["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "/inicio", "text", ""], [1, "pt-home", 3, "fullscreen"], [1, "margin-sm"], ["size", "12", 1, "ion-text-center", "mb-1"], [1, "fs-12"], ["role", "button", "tabindex", "0", "size", "6", "routerLink", "/slides"], [1, "help-card"], ["size", "6", 1, "help-content"], ["alt", "", 1, "logo-carrier", 3, "src"], [1, "small", "ion-text-wrap", "nomp"], ["role", "button", "tabindex", "0", "size", "6", "routerLink", "/help-videos"], ["role", "button", "tabindex", "0", "size", "6", "routerLink", "/help-faq"], ["role", "button", "tabindex", "0", "size", "6", 3, "click"], ["size", "12", "class", "ion-text-center col-center pt-2", 4, "ngIf"], ["size", "6", 1, "ion-text-center", "col-center", "pt-2"], ["role", "button", "tabindex", "0", "outline", "true", "color", "primary", 1, "u-chip-boton", 3, "click"], ["name", "call-outline"], ["role", "button", "tabindex", "0", "outline", "true", "color", "black", 1, "u-chip-boton", 3, "click"], ["name", "mail-outline"], [4, "ngIf"], ["class", "full-width ion-justify-content-center", 4, "ngIf"], ["size", "12", 1, "pt-3", "pb-6", "mb-5", "ion-text-center"], [1, "mp-0", 3, "innerHTML"], ["size", "12", 1, "ion-text-center", "col-center", "pt-2"], ["role", "button", "tabindex", "0", 1, "chip-chat", "u-chip-boton", 3, "click"], ["name", "chatbubbles-outline"], ["role", "button", "tabindex", "0", "color", "success", 1, "whatsapp", "u-chip-boton", 3, "click"], ["name", "logo-whatsapp"], [1, "full-width", "ion-justify-content-center"], ["name", "chatbox-ellipses-outline"]],
  template: function HelpPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-header", 0)(1, "ion-toolbar", 1)(2, "ion-buttons", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](3, "ion-back-button", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](4, "ion-title");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](5, "Centro de ayuda");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](6, "ion-content", 4)(7, "ion-grid", 5)(8, "ion-row")(9, "ion-col", 6)(10, "p", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](11, "Ponemos a tu disposicion estas opciones para ayudarte a conocer la aplicaci\u00F3n. ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](12, "ion-col", 8)(13, "ion-card", 9)(14, "ion-row")(15, "ion-col", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](16, "img", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](17, "ion-col", 10)(18, "p", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](19, "Como empezar");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](20, "ion-col", 13)(21, "ion-card", 9)(22, "ion-row")(23, "ion-col", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](24, "img", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](25, "ion-col", 10)(26, "p", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](27, "Video");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](28, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](29, "Tutoriales");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](30, "ion-col", 14)(31, "ion-card", 9)(32, "ion-row")(33, "ion-col", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](34, "img", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](35, "ion-col", 10)(36, "p", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](37, "Preguntas");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](38, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](39, "Frecuentes");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](40, "ion-col", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function HelpPage_Template_ion_col_click_40_listener() {
        return ctx.califica();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](41, "ion-card", 9)(42, "ion-row")(43, "ion-col", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](44, "img", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](45, "ion-col", 10)(46, "p", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](47, "Califica");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](48, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](49, "la App");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](50, HelpPage_ion_col_50_Template, 5, 0, "ion-col", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](51, "ion-col", 17)(52, "ion-chip", 18);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function HelpPage_Template_ion_chip_click_52_listener() {
        return ctx.navigateToLink("call");
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](53, "ion-icon", 19);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](54, "ion-label");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](55, "Llamar ahora");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](56, "ion-col", 17)(57, "ion-chip", 20);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function HelpPage_Template_ion_chip_click_57_listener() {
        return ctx.emailLink();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](58, "ion-icon", 21);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](59, "ion-label");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](60);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](61, HelpPage_ng_container_61_Template, 11, 0, "ng-container", 22)(62, HelpPage_ion_row_62_Template, 6, 0, "ion-row", 23);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](63, "ion-col", 24)(64, "p")(65, "b");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](66, "Horarios de atenci\u00F3n");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](67, "p", 25);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](68, "app-tabs");
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("translucent", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("fullscreen", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](10);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("src", "assets/icon/menuN/slide-" + ctx.application + ".png", _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵsanitizeUrl"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("src", "assets/icon/menuN/video-" + ctx.application + ".png", _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵsanitizeUrl"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](10);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("src", "assets/icon/menuN/faq-" + ctx.application + ".png", _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵsanitizeUrl"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](10);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("src", "assets/icon/menuN/" + ctx.application + "-calificar.png", _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵsanitizeUrl"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.chatwoot.disponible);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](10);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"]("info@", ctx.dominio, "");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", !ctx.chatwoot.disponible);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.application == "pagolatino");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("innerHTML", ctx.horarios, _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵsanitizeHtml"]);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_9__.NgIf, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonChip, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonBackButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.RouterLinkDelegate, _angular_router__WEBPACK_IMPORTED_MODULE_10__.RouterLink, _components_tabs_tabs_component__WEBPACK_IMPORTED_MODULE_5__.TabsComponent],
  styles: ["@charset \"UTF-8\";\nion-card.help-card[_ngcontent-%COMP%] {\n  display: flex;\n  flex-direction: column;\n  flex-wrap: nowrap;\n  justify-content: center;\n  align-items: center;\n  margin: 5px 10px;\n  padding: 10px;\n  align-content: center;\n  border-radius: 10px;\n  height: 90px;\n}\n\nion-col.help-content[_ngcontent-%COMP%], ion-chip[_ngcontent-%COMP%], .col-center[_ngcontent-%COMP%] {\n  display: flex;\n  flex-direction: row;\n  flex-wrap: nowrap;\n  align-content: center;\n  justify-content: center;\n  align-items: center;\n  text-align: center;\n}\n\nion-col.help-content[_ngcontent-%COMP%]   img[_ngcontent-%COMP%] {\n  width: 90%;\n}\n\nion-chip[_ngcontent-%COMP%] {\n  width: 85%;\n  height: 100%;\n}\n\n@media (max-width: 350px) {\n  ion-col.help-content[_ngcontent-%COMP%]   p[_ngcontent-%COMP%] {\n    font-size: 0.75em;\n  }\n  ion-chip[_ngcontent-%COMP%] {\n    width: 100%;\n    height: 100%;\n  }\n}\n@media (max-width: 360px) {\n  ion-chip[_ngcontent-%COMP%] {\n    width: 100%;\n    height: 100%;\n  }\n}\n.full-width[_ngcontent-%COMP%] {\n  width: 100%;\n}\n\n\n\nion-chip.chip-chat[_ngcontent-%COMP%] {\n  background: var(--ion-color-primary);\n  color: var(--ion-color-primary-contrast, #ffffff);\n}\n\nion-chip.chip-chat[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%] {\n  color: var(--ion-color-primary-contrast, #ffffff);\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvcGFnZXMvaGVscC9oZWxwLnBhZ2Uuc2NzcyJdLCJuYW1lcyI6W10sIm1hcHBpbmdzIjoiQUFBQSxnQkFBZ0I7QUFBaEI7RUFDSSxhQUFBO0VBQ0Esc0JBQUE7RUFDQSxpQkFBQTtFQUNBLHVCQUFBO0VBQ0EsbUJBQUE7RUFDQSxnQkFBQTtFQUNBLGFBQUE7RUFDQSxxQkFBQTtFQUNBLG1CQUFBO0VBQ0EsWUFBQTtBQUVKOztBQUFBO0VBQ0ksYUFBQTtFQUNBLG1CQUFBO0VBQ0EsaUJBQUE7RUFDQSxxQkFBQTtFQUNBLHVCQUFBO0VBQ0EsbUJBQUE7RUFDQSxrQkFBQTtBQUdKOztBQURBO0VBQ0ksVUFBQTtBQUlKOztBQUZBO0VBQ0ksVUFBQTtFQUNBLFlBQUE7QUFLSjs7QUFIQTtFQUNJO0lBQ0ksaUJBQUE7RUFNTjtFQUpFO0lBQ0ksV0FBQTtJQUNBLFlBQUE7RUFNTjtBQUNGO0FBSkE7RUFDSTtJQUNJLFdBQUE7SUFDQSxZQUFBO0VBTU47QUFDRjtBQUhBO0VBQ0UsV0FBQTtBQUtGOztBQUZBLDBHQUFBO0FBQ0E7RUFDRSxvQ0FBQTtFQUNBLGlEQUFBO0FBS0Y7O0FBSEE7RUFDRSxpREFBQTtBQU1GIiwic291cmNlc0NvbnRlbnQiOlsiaW9uLWNhcmQuaGVscC1jYXJke1xuICAgIGRpc3BsYXk6IGZsZXg7XG4gICAgZmxleC1kaXJlY3Rpb246IGNvbHVtbjtcbiAgICBmbGV4LXdyYXA6IG5vd3JhcDtcbiAgICBqdXN0aWZ5LWNvbnRlbnQ6IGNlbnRlcjtcbiAgICBhbGlnbi1pdGVtczogY2VudGVyO1xuICAgIG1hcmdpbjogNXB4IDEwcHg7XG4gICAgcGFkZGluZzogMTBweDtcbiAgICBhbGlnbi1jb250ZW50OiBjZW50ZXI7XG4gICAgYm9yZGVyLXJhZGl1czogMTBweDtcbiAgICBoZWlnaHQ6IDkwcHg7XG59XG5pb24tY29sLmhlbHAtY29udGVudCwgaW9uLWNoaXAsIC5jb2wtY2VudGVye1xuICAgIGRpc3BsYXk6IGZsZXg7XG4gICAgZmxleC1kaXJlY3Rpb246IHJvdztcbiAgICBmbGV4LXdyYXA6IG5vd3JhcDtcbiAgICBhbGlnbi1jb250ZW50OiBjZW50ZXI7XG4gICAganVzdGlmeS1jb250ZW50OiBjZW50ZXI7XG4gICAgYWxpZ24taXRlbXM6IGNlbnRlcjtcbiAgICB0ZXh0LWFsaWduOiBjZW50ZXI7XG59XG5pb24tY29sLmhlbHAtY29udGVudCBpbWd7XG4gICAgd2lkdGg6IDkwJTtcbn1cbmlvbi1jaGlwe1xuICAgIHdpZHRoOiA4NSU7XG4gICAgaGVpZ2h0OiAxMDAlO1xufVxuQG1lZGlhIChtYXgtd2lkdGg6IDM1MHB4KSB7XG4gICAgaW9uLWNvbC5oZWxwLWNvbnRlbnQgcHtcbiAgICAgICAgZm9udC1zaXplOiAwLjc1ZW07XG4gICAgfVxuICAgIGlvbi1jaGlwe1xuICAgICAgICB3aWR0aDogMTAwJTtcbiAgICAgICAgaGVpZ2h0OiAxMDAlO1xuICAgIH1cbn1cbkBtZWRpYSAobWF4LXdpZHRoOiAzNjBweCkge1xuICAgIGlvbi1jaGlwe1xuICAgICAgICB3aWR0aDogMTAwJTtcbiAgICAgICAgaGVpZ2h0OiAxMDAlO1xuICAgIH1cbn1cblxuLmZ1bGwtd2lkdGgge1xuICB3aWR0aDogMTAwJTtcbiB9XG5cbi8qIMOCwqtDaGF0IGVuIGzDg8KtbmVhw4LCuzogcmVsbGVubyBjb24gZWwgcHJpbWFyaW8gZGUgbGEgbWFyY2EgKGNvbW8gLndoYXRzYXBwLCBwZXJvIGNvbiBlbCBjb2xvciBkZSBsYSBtYXJjYSkuICovXG5pb24tY2hpcC5jaGlwLWNoYXQge1xuICBiYWNrZ3JvdW5kOiB2YXIoLS1pb24tY29sb3ItcHJpbWFyeSk7XG4gIGNvbG9yOiB2YXIoLS1pb24tY29sb3ItcHJpbWFyeS1jb250cmFzdCwgI2ZmZmZmZik7XG59XG5pb24tY2hpcC5jaGlwLWNoYXQgaW9uLWljb24ge1xuICBjb2xvcjogdmFyKC0taW9uLWNvbG9yLXByaW1hcnktY29udHJhc3QsICNmZmZmZmYpO1xufVxuIl0sInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ })

}]);
//# sourceMappingURL=src_app_pages_help_help_module_ts.js.map