"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_sales_carrier_carrier_module_ts"],{

/***/ 44826:
/*!***************************************************************!*\
  !*** ./src/app/pages/sales/carrier/carrier-routing.module.ts ***!
  \***************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   CarrierPageRoutingModule: () => (/* binding */ CarrierPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _carrier_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./carrier.page */ 1676);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _CarrierPageRoutingModule;




const routes = [{
  path: '',
  component: _carrier_page__WEBPACK_IMPORTED_MODULE_0__.CarrierPage
}];
class CarrierPageRoutingModule {}
_CarrierPageRoutingModule = CarrierPageRoutingModule;
_CarrierPageRoutingModule.ɵfac = function CarrierPageRoutingModule_Factory(t) {
  return new (t || _CarrierPageRoutingModule)();
};
_CarrierPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _CarrierPageRoutingModule
});
_CarrierPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](CarrierPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 28899:
/*!*******************************************************!*\
  !*** ./src/app/pages/sales/carrier/carrier.module.ts ***!
  \*******************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   CarrierPageModule: () => (/* binding */ CarrierPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _carrier_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./carrier-routing.module */ 44826);
/* harmony import */ var _carrier_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./carrier.page */ 1676);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _CarrierPageModule;




class CarrierPageModule {}
_CarrierPageModule = CarrierPageModule;
_CarrierPageModule.ɵfac = function CarrierPageModule_Factory(t) {
  return new (t || _CarrierPageModule)();
};
_CarrierPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _CarrierPageModule
});
_CarrierPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _carrier_routing_module__WEBPACK_IMPORTED_MODULE_1__.CarrierPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](CarrierPageModule, {
    declarations: [_carrier_page__WEBPACK_IMPORTED_MODULE_2__.CarrierPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _carrier_routing_module__WEBPACK_IMPORTED_MODULE_1__.CarrierPageRoutingModule]
  });
})();

/***/ }),

/***/ 1676:
/*!*****************************************************!*\
  !*** ./src/app/pages/sales/carrier/carrier.page.ts ***!
  \*****************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   CarrierPage: () => (/* binding */ CarrierPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/services/utils/menu */ 13562);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/common */ 60316);

var _CarrierPage;








function CarrierPage_ion_button_5_Template(rf, ctx) {
  if (rf & 1) {
    const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-button", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function CarrierPage_ion_button_5_Template_ion_button_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r1);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r1.displaySearchBar());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](1, "ion-icon", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function CarrierPage_div_6_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](1, "img", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("src", "assets/img/logo_" + ctx_r1.application + ".svg", _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵsanitizeUrl"]);
  }
}
function CarrierPage_ion_searchbar_7_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-searchbar", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ionInput", function CarrierPage_ion_searchbar_7_Template_ion_searchbar_ionInput_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r1.filterUsuarios($event));
    })("ionCancel", function CarrierPage_ion_searchbar_7_Template_ion_searchbar_ionCancel_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r1.cerrarBusqueda());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngClass", ctx_r1.showSearchBar ? "efect" : "efect2");
  }
}
function CarrierPage_ion_col_19_Template(rf, ctx) {
  if (rf & 1) {
    const _r4 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-col", 21)(1, "ion-card", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function CarrierPage_ion_col_19_Template_ion_card_click_1_listener() {
      const item_r5 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r4).$implicit;
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r1.goToDatos(item_r5.id));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](2, "img", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](3, "p", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
  }
  if (rf & 2) {
    const item_r5 = ctx.$implicit;
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("src", item_r5.logo ? item_r5.logo : ctx_r1.loadingAnimation, _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵsanitizeUrl"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](item_r5.carrier);
  }
}
function CarrierPage_div_20_Template(rf, ctx) {
  if (rf & 1) {
    const _r6 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](1, "ion-icon", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](2, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](3, "No hay compa\u00F1\u00EDas disponibles en esta categor\u00EDa.");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](4, "ion-button", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function CarrierPage_div_20_Template_ion_button_click_4_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r6);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r1.navCtrl.back());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](5, "Elegir otra categor\u00EDa");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
}
class CarrierPage {
  constructor(navCtrl, storage, menuProvider, commonUtils, authService, loadingCtrl) {
    this.navCtrl = navCtrl;
    this.storage = storage;
    this.menuProvider = menuProvider;
    this.commonUtils = commonUtils;
    this.authService = authService;
    this.loadingCtrl = loadingCtrl;
    this.showSearchBar = false;
    this.items = [];
    this.itemsSinBusqueda = [];
    /** true cuando ya terminó de cargar (para mostrar el estado vacío). */
    this.cargado = false;
    this.loadingAnimation = 'assets/img/loader.gif';
    this.PasosVenta = '';
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
      const loading = yield _this.loadingCtrl.create({
        message: 'Cargando catalogo...'
      });
      try {
        let [pasosV, ventas, cat] = yield Promise.all([_this.storage.get('V_PASOS'), _this.storage.get('ProductosTAE'), _this.storage.get('idCat')]);
        _this.PasosVenta = pasosV;
        if (!ventas) {
          loading.present();
          ventas = yield _this.authService.getProductosCarriers();
          loading.dismiss();
        }
        _this.items = ventas.carriers.filter(carrier => carrier.CategoriaID == cat).map(carrier => ({
          id: carrier.ID,
          carrier: carrier.Nombre,
          logo: carrier.Logotipo
        }));
        _this.carriersClone = _this.items;
        const cuenta = yield _this.storage.get('cuenta');
        //OCULTAR PRODUCTOS DE GOOGLE PLAY EN CUENTA PRUBAS IOS
        if (cuenta.uid == '2211221122') _this.items = _this.items.filter(item => item.carrier != 'Google Play');
        _this.registros = _this.items.length;
        _this.cargado = true;
      } catch (error) {
        loading.dismiss();
        console.error('Error en ngOnInit', error);
        _this.commonUtils.mensajeAlert('Error', 'Error al cargar la página, inténtalo nuevamente.', '/ventas');
      }
    })();
  }
  displaySearchBar() {
    this.itemsSinBusqueda = this.items;
    this.showSearchBar = true;
  }
  // Al cerrar, el searchbar ya no avisa el texto borrado: se regresa la lista aquí.
  cerrarBusqueda() {
    this.showSearchBar = false;
    this.items = this.itemsSinBusqueda;
    this.registros = this.items.length;
  }
  filterUsuarios(ev) {
    this.items = this.carriersClone;
    const val = ev.target.value.trim().toLowerCase();
    if (val != '') {
      this.items = this.items.filter(item => {
        return item.carrier.toLowerCase().indexOf(val) > -1;
      });
      this.registros = this.items.length;
    } else {
      this.items = [];
      this.items = this.carriersClone;
      this.registros = this.items.length;
    }
  }
  goToDatos(params) {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      yield Promise.all([_this2.storage.remove('fields'), _this2.storage.set('idCarr', params)]);
      _this2.navCtrl.navigateRoot('/datos');
    })();
  }
  showMenu() {
    this.menuProvider.showMenu();
  }
}
_CarrierPage = CarrierPage;
_CarrierPage.ɵfac = function CarrierPage_Factory(t) {
  return new (t || _CarrierPage)(_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_7__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_2__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_utils_menu__WEBPACK_IMPORTED_MODULE_3__.MenuProvider), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_4__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_5__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.LoadingController));
};
_CarrierPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdefineComponent"]({
  type: _CarrierPage,
  selectors: [["app-carrier"]],
  decls: 21,
  vars: 8,
  consts: [["mode", "ios", 3, "translucent"], ["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "", "text", "", 3, "click"], ["slot", "primary"], ["aria-label", "Buscar", 3, "click", 4, "ngIf"], ["slot", "", "class", "logo-small ion-text-center", 4, "ngIf"], ["mode", "md", "showCancelButton", "always", "cancelButtonText", "Cancelar", "placeholder", "Buscar", 3, "ngClass", "ionInput", "ionCancel", 4, "ngIf"], [3, "fullscreen"], [1, "ion-no-margin", "ion-margin-horizontal", "card", "ion-padding-horizontal", "small", 2, "margin-top", "85px"], [1, "small"], [1, "text-color-theme", "h5", "text-center", 2, "margin-top", "20px", "text-align", "center"], ["cards", "", 2, "margin-top", "25px"], [1, "grid-col-50", "margin-sm"], ["size", "6", "sizeMd", "4", 4, "ngFor", "ngForOf"], ["class", "u-vacio", "role", "status", 4, "ngIf"], ["aria-label", "Buscar", 3, "click"], ["name", "search"], ["slot", "", 1, "logo-small", "ion-text-center"], ["alt", "Logo", 1, "logo-white", 3, "src"], ["mode", "md", "showCancelButton", "always", "cancelButtonText", "Cancelar", "placeholder", "Buscar", 3, "ionInput", "ionCancel", "ngClass"], ["size", "6", "sizeMd", "4"], ["role", "button", "tabindex", "0", 1, "card-1", 3, "click"], ["alt", "", 1, "logo-carrier-list", 3, "src"], ["text-center", "", "text-wrap", "", 2, "color", "rgb(0, 0, 0)", "font-size", "0.7rem !important"], ["role", "status", 1, "u-vacio"], ["name", "albums-outline", "aria-hidden", "true"], ["fill", "outline", 3, "click"]],
  template: function CarrierPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-header", 0)(1, "ion-toolbar", 1)(2, "ion-buttons", 2)(3, "ion-back-button", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function CarrierPage_Template_ion_back_button_click_3_listener() {
        return ctx.navCtrl.back();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](4, "ion-buttons", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](5, CarrierPage_ion_button_5_Template, 2, 0, "ion-button", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](6, CarrierPage_div_6_Template, 2, 1, "div", 6)(7, CarrierPage_ion_searchbar_7_Template, 1, 1, "ion-searchbar", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](8, "ion-content", 8)(9, "div", 9)(10, "ion-label", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](11);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](12, "div", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](13, " Selecciona una ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](14, "b");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](15, "Compa\u00F1\u00EDa");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](16, "div", 12)(17, "div", 13)(18, "ion-row");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](19, CarrierPage_ion_col_19_Template, 5, 2, "ion-col", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](20, CarrierPage_div_20_Template, 6, 0, "div", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("translucent", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", !ctx.showSearchBar);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", !ctx.showSearchBar);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.showSearchBar);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("fullscreen", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](ctx.PasosVenta);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngForOf", ctx.items);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.cargado && !ctx.items.length);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_9__.NgClass, _angular_common__WEBPACK_IMPORTED_MODULE_9__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_9__.NgIf, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonSearchbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonBackButton],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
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
//# sourceMappingURL=src_app_pages_sales_carrier_carrier_module_ts.js.map