"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_empresa-breadcrumb_bienvenida_bienvenida_module_ts"],{

/***/ 98103:
/*!**********************************************************************************!*\
  !*** ./src/app/pages/empresa-breadcrumb/bienvenida/bienvenida-routing.module.ts ***!
  \**********************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   BienvenidaPageRoutingModule: () => (/* binding */ BienvenidaPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _bienvenida_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./bienvenida.page */ 46105);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _BienvenidaPageRoutingModule;




const routes = [{
  path: '',
  component: _bienvenida_page__WEBPACK_IMPORTED_MODULE_0__.BienvenidaPage
}];
class BienvenidaPageRoutingModule {}
_BienvenidaPageRoutingModule = BienvenidaPageRoutingModule;
_BienvenidaPageRoutingModule.ɵfac = function BienvenidaPageRoutingModule_Factory(t) {
  return new (t || _BienvenidaPageRoutingModule)();
};
_BienvenidaPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _BienvenidaPageRoutingModule
});
_BienvenidaPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](BienvenidaPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 29222:
/*!**************************************************************************!*\
  !*** ./src/app/pages/empresa-breadcrumb/bienvenida/bienvenida.module.ts ***!
  \**************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   BienvenidaPageModule: () => (/* binding */ BienvenidaPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _bienvenida_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./bienvenida-routing.module */ 98103);
/* harmony import */ var _bienvenida_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./bienvenida.page */ 46105);
/* harmony import */ var src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/services/utils/breadcrum-empresa */ 39110);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @angular/core */ 37580);
var _BienvenidaPageModule;





class BienvenidaPageModule {}
_BienvenidaPageModule = BienvenidaPageModule;
_BienvenidaPageModule.ɵfac = function BienvenidaPageModule_Factory(t) {
  return new (t || _BienvenidaPageModule)();
};
_BienvenidaPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineNgModule"]({
  type: _BienvenidaPageModule
});
_BienvenidaPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineInjector"]({
  providers: [src_app_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_3__.breadcrumEmpresaProvider],
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _bienvenida_routing_module__WEBPACK_IMPORTED_MODULE_1__.BienvenidaPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵsetNgModuleScope"](BienvenidaPageModule, {
    declarations: [_bienvenida_page__WEBPACK_IMPORTED_MODULE_2__.BienvenidaPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _bienvenida_routing_module__WEBPACK_IMPORTED_MODULE_1__.BienvenidaPageRoutingModule]
  });
})();

/***/ }),

/***/ 46105:
/*!************************************************************************!*\
  !*** ./src/app/pages/empresa-breadcrumb/bienvenida/bienvenida.page.ts ***!
  \************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   BienvenidaPage: () => (/* binding */ BienvenidaPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ../../../services/utils/breadcrum-empresa */ 39110);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _services_utils_menu__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! ../../../services/utils/menu */ 13562);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! ../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @angular/common */ 60316);

var _BienvenidaPage;











function BienvenidaPage_ion_item_21_ion_select_option_5_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-select-option", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const medioD_r1 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("value", medioD_r1.status);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"](" ", medioD_r1.descripcion, "");
  }
}
function BienvenidaPage_ion_item_21_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-item", 17)(1, "ion-label", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](2, "ion-icon", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](3, "Medio por el que nos conociste ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](4, "ion-select", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](5, BienvenidaPage_ion_item_21_ion_select_option_5_Template, 2, 2, "ion-select-option", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngForOf", ctx_r1.listaMedio);
  }
}
function BienvenidaPage_ng_container_22_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](1, "ion-item", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("innerHTML", ctx_r1.validarCamposHtml("medio").res, _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵsanitizeHtml"]);
  }
}
function BienvenidaPage_ng_container_22_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](1, BienvenidaPage_ng_container_22_ng_container_1_Template, 2, 1, "ng-container", 13);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", !ctx_r1.validarCamposHtml("medio").valid);
  }
}
class BienvenidaPage {
  constructor(breadcrumEmpresa, loadingCtrl, menuProvider, navCtrl, authService, storage, commonUtils) {
    this.breadcrumEmpresa = breadcrumEmpresa;
    this.loadingCtrl = loadingCtrl;
    this.menuProvider = menuProvider;
    this.navCtrl = navCtrl;
    this.authService = authService;
    this.storage = storage;
    this.commonUtils = commonUtils;
    this.icon = "color-wand";
    this.banderaContinuar = false;
    this.banderaAtras = false;
    this.listaMedio = [];
  }
  ngOnInit() {
    this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
    this.avisoPrivacidad = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.AVISO_PRIVACIDAD;
    this.formOtros = new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormGroup({
      'medio': new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.required])
    });
    this.obtenerCatalogo();
  }
  obtenerCatalogo() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        yield loading.present();
        const usuario = yield _this.storage.get('usuario');
        if (usuario.tipo != "1") {
          yield loading.dismiss();
          _this.commonUtils.mensajeAlert("Acceso Denegado", "Esta sección es solo para Usuarios Administradores", "/inicio");
          return;
        }
        const [key, nip] = yield Promise.all([_this.storage.get('key'), _this.storage.get('nipc')]);
        const [res, result] = yield Promise.all([_this.authService.postData(`key=${key}&nip=${nip}`, 'obtenerDatosWizard'), _this.authService.postData(`key=${key}&nip=${nip}&numeroCatalogo=${4}&valor=${2}`, 'obtenerCatalogo')]);
        yield loading.dismiss();
        if (res.success == false || res.validate == false) {
          _this.commonUtils.mensajeAlert("Error", res.error + ':' + res.message);
        } else {
          _this.formOtros.get('medio').setValue(res.GetDatosOtros.medioRef);
        }
        if (result.validate == false || result.success == false) {
          _this.commonUtils.mensajeAlert("Error", result.error + ':' + result.message);
        } else {
          _this.listaMedio = result.medios;
        }
      } catch (error) {
        yield loading.dismiss();
        console.error("Error:", error);
        _this.commonUtils.mensajeAlert("Error", "Ocurrió un error al obtener la información");
      }
    })();
  }
  //valida errores inputs
  validarCamposHtml(campo) {
    if (this.formOtros.get(campo).errors) return this.breadcrumEmpresa.validarCampos(this.formOtros.get(campo).errors);else return {
      valid: "",
      res: true
    };
  }
  // Continuar flujo
  continuar() {
    if (this.formOtros.invalid && this.application != 'pagolatino') {
      let controls = this.formOtros.controls;
      for (const element in controls) {
        if (Object.prototype.hasOwnProperty.call(controls, element)) controls[element].markAsTouched();
      }
      this.commonUtils.mensajeAlert("Validación", "Complete los campos correctamente.");
    } else {
      this.storage.set('medio_form', this.formOtros.value.medio);
      this.navCtrl.navigateRoot('/datos-empresa');
    }
  }
  showMenu() {
    this.menuProvider.showMenu();
  }
}
_BienvenidaPage = BienvenidaPage;
_BienvenidaPage.ɵfac = function BienvenidaPage_Factory(t) {
  return new (t || _BienvenidaPage)(_angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_services_utils_breadcrum_empresa__WEBPACK_IMPORTED_MODULE_2__.breadcrumEmpresaProvider), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_services_utils_menu__WEBPACK_IMPORTED_MODULE_3__.MenuProvider), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_10__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_5__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_6__.commonUtilsProvider));
};
_BienvenidaPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdefineComponent"]({
  type: _BienvenidaPage,
  selectors: [["app-bienvenida"]],
  decls: 33,
  vars: 4,
  consts: [["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "/inicio", "text", ""], [1, "ion-text-md-center"], ["slot", "end", 1, "notification"], ["icon-only", "", "aria-label", "Men\u00FA", 3, "click"], ["name", "menu"], [1, "pt-home"], [1, "ion-text-center", "margin-sm"], ["size", "12"], ["color", "primary", 1, "u-fs-25"], [3, "formGroup"], ["class", "input", 4, "ngIf"], [4, "ngIf"], ["text-center", ""], [1, "u-enlace-en-linea", "u-enlace-accion", 3, "href"], ["size", "large", "expand", "block", "large", "", "icon-right", "", 1, "round", 2, "border-radius", "10px 10px 10px 10px !important", 3, "click"], [1, "input"], ["position", "floating", 1, "position-label-inside"], ["name", "pin", 1, "me-2"], ["formControlName", "medio", 1, "w100"], [3, "value", 4, "ngFor", "ngForOf"], [3, "value"], [1, "nobg", "nomp", 3, "innerHTML"]],
  template: function BienvenidaPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 0)(2, "ion-buttons", 1);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](3, "ion-back-button", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](4, "ion-title", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](5, "Bienvenido");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](6, "ion-buttons", 4)(7, "ion-button", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function BienvenidaPage_Template_ion_button_click_7_listener() {
        return ctx.showMenu();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](8, "ion-icon", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](9, "ion-content", 7)(10, "ion-grid", 8)(11, "ion-row")(12, "ion-col", 9)(13, "ion-label", 10)(14, "strong");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](15, "\u00A1Bienvenido!");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](16, "ion-row")(17, "ion-col", 9)(18, "ion-label");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](19, " Ahora te guiaremos en el proceso para configurar tu cuenta, recolectamos tus datos con el objetivo de brindarte un mejor servicio y atenci\u00F3n personalizada de acuerdo a tu tipo de establecimiento. ");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](20, "form", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](21, BienvenidaPage_ion_item_21_Template, 6, 1, "ion-item", 12)(22, BienvenidaPage_ng_container_22_Template, 2, 1, "ng-container", 13);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](23, "br")(24, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](25, "ion-label", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](26, "Consulta nuestro ");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](27, "a", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](28, "aviso de privacidad y protecci\u00F3n de datos personales.");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](29, "br")(30, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](31, "ion-button", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function BienvenidaPage_Template_ion_button_click_31_listener() {
        return ctx.continuar();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](32, " Continuar ");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](20);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("formGroup", ctx.formOtros);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx.application != "pagolatino");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx.formOtros && ctx.formOtros.get("medio").errors && ctx.formOtros.get("medio").touched);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵpropertyInterpolate"]("href", ctx.avisoPrivacidad, _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵsanitizeUrl"]);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_11__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_11__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_8__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_8__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonSelect, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonSelectOption, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.SelectValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonBackButton],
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
//# sourceMappingURL=src_app_pages_empresa-breadcrumb_bienvenida_bienvenida_module_ts.js.map