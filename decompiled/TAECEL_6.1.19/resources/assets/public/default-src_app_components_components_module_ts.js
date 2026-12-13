"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["default-src_app_components_components_module_ts"],{

/***/ 55553:
/*!*************************************************!*\
  !*** ./src/app/components/components.module.ts ***!
  \*************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ComponentsModule: () => (/* binding */ ComponentsModule),
/* harmony export */   createTranslateLoader: () => (/* binding */ createTranslateLoader)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../shared/shared.module */ 93887);
/* harmony import */ var _tabs_tabs_component__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./tabs/tabs.component */ 62075);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _angular_common_http__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @angular/common/http */ 46443);
/* harmony import */ var _ngx_translate_core__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @ngx-translate/core */ 90852);
/* harmony import */ var _ngx_translate_http_loader__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @ngx-translate/http-loader */ 18952);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _ComponentsModule;








function createTranslateLoader(http) {
  return new _ngx_translate_http_loader__WEBPACK_IMPORTED_MODULE_2__.TranslateHttpLoader(http, "./assets/i18n/", ".json");
}
class ComponentsModule {}
_ComponentsModule = ComponentsModule;
_ComponentsModule.ɵfac = function ComponentsModule_Factory(t) {
  return new (t || _ComponentsModule)();
};
_ComponentsModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _ComponentsModule
});
_ComponentsModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _angular_router__WEBPACK_IMPORTED_MODULE_4__.RouterModule, _ngx_translate_core__WEBPACK_IMPORTED_MODULE_5__.TranslateModule.forChild({
    loader: {
      provide: _ngx_translate_core__WEBPACK_IMPORTED_MODULE_5__.TranslateLoader,
      useFactory: createTranslateLoader,
      deps: [_angular_common_http__WEBPACK_IMPORTED_MODULE_6__.HttpClient]
    }
  })]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](ComponentsModule, {
    declarations: [_tabs_tabs_component__WEBPACK_IMPORTED_MODULE_1__.TabsComponent],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _angular_router__WEBPACK_IMPORTED_MODULE_4__.RouterModule, _ngx_translate_core__WEBPACK_IMPORTED_MODULE_5__.TranslateModule],
    exports: [_tabs_tabs_component__WEBPACK_IMPORTED_MODULE_1__.TabsComponent]
  });
})();

/***/ }),

/***/ 62075:
/*!***************************************************!*\
  !*** ./src/app/components/tabs/tabs.component.ts ***!
  \***************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   TabsComponent: () => (/* binding */ TabsComponent)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var src_app_services_utils_StorageKeys__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/app/services/utils/StorageKeys */ 20548);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _ngx_translate_core__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @ngx-translate/core */ 90852);

var _TabsComponent;










function TabsComponent_button_23_Template(rf, ctx) {
  if (rf & 1) {
    const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "button", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function TabsComponent_button_23_Template_button_click_0_listener() {
      const button_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r1).$implicit;
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r2.goToCarrier(button_r2.carrierId));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](1, "ion-icon", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](2, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const button_r2 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("name", button_r2.icon);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](button_r2.text);
  }
}
function TabsComponent_li_24_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "li", 3)(1, "a", 21)(2, "span", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](3, "ion-icon", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](4, "span", 6);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpipe"](6, "translate");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()();
  }
  if (rf & 2) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpipeBind1"](6, 1, "TABS.CUPONS"));
  }
}
function TabsComponent_li_25_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "li", 3)(1, "a", 24)(2, "span");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](3, "ion-icon", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](4, "span", 6);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpipe"](6, "translate");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](7, "ion-badge", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](8);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()();
  }
  if (rf & 2) {
    const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpipeBind1"](6, 2, "TABS.CUPONS"));
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"](" ", ctx_r2.quantitynoti, " ");
  }
}
class TabsComponent {
  constructor(navCtrl, storage, authService, loadingCtrl, commonUtils) {
    this.navCtrl = navCtrl;
    this.storage = storage;
    this.authService = authService;
    this.loadingCtrl = loadingCtrl;
    this.commonUtils = commonUtils;
    this.is_active = "";
    this.quantitynoti = 0;
    this.buttons = [];
    this.codesCountry = [];
    this.categorias = [];
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
      _this.getProducts();
      _this.codesCountry = yield _this.authService.getCountries();
    })();
  }
  getProducts() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log('getProducts');
      const productos = yield _this2.authService.getProductosCarriers();
      if (productos && productos.categorias && productos.categorias.length) {
        _this2.setCategorias(productos.categorias);
      } else {
        // Fallback: si no cargan los productos, mostrar carriers por defecto para que el
        // menú central no quede vacío (antes de la migración eran 4 botones fijos).
        _this2.setDefaultButtons();
      }
    })();
  }
  setDefaultButtons() {
    this.buttons = [{
      icon: 'phone-portrait-outline',
      text: 'Tiempo aire',
      carrierId: 1
    }, {
      icon: 'globe-outline',
      text: 'Paquetes',
      carrierId: 2
    }, {
      icon: 'barcode-outline',
      text: 'Servicios',
      carrierId: 3
    }, {
      icon: 'card-outline',
      text: 'Giftcards',
      carrierId: 4
    }];
  }
  setCategorias(productos) {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const cuenta = yield _this3.storage.get('cuenta');
      _this3.buttons = productos.map(({
        ID,
        Nombre
      }) => ({
        icon: _this3.getIcon(parseInt(ID, 10)),
        text: Nombre,
        carrierId: parseInt(ID, 10)
      }));
      if (_this3.application == 'pagolatino') _this3.getCategorias();
      console.log('categorias', _this3.buttons);
      // OCULTAR GIFT CARDS DE LA CUENTA TEST DE IOS
      if (cuenta.uid == '2211221122') _this3.buttons = _this3.buttons.filter(item => item.text != 'GiftCards');
    })();
  }
  getCategorias() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      let countrySelected = yield _this4.getCountry();
      const loading = yield _this4.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        loading.present();
        const [key, nip] = yield Promise.all([_this4.storage.get('key'), _this4.storage.get('nipc')]);
        const result = yield _this4.authService.postData(`key=${key}&nip=${nip}&pais=${countrySelected ? countrySelected.codigo : ''}`, 'getCategorias');
        loading.dismiss();
        if (result.validate == true) {
          _this4.categorias = [];
          for (let index = 1; index <= 4; index++) {
            if (result.categorias[index]) _this4.categorias.push(result.categorias[index]);
          }
          let buttons_ok = [];
          _this4.buttons.forEach(element => {
            const items = _this4.categorias.filter(x => x.ID.includes(element.carrierId));
            if (items.length > 0) buttons_ok.push(element);
          });
          _this4.buttons = buttons_ok;
        }
      } catch (error) {
        loading.dismiss();
        console.error('Error getCategorias', error);
        const message = error['message'] || 'Error al Obtener Perfiles,<br>Intentalo de Nuevo';
        _this4.commonUtils.mensajeAlert('Ups... ocurrió un error', message);
      }
    })();
  }
  getCountry() {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const {
        PAIS_SELECTED
      } = src_app_services_utils_StorageKeys__WEBPACK_IMPORTED_MODULE_2__.storageKeys.CATALOG;
      let pais = yield _this5.storage.get(PAIS_SELECTED);
      if (!pais) {
        pais = _this5.codesCountry.find(pais => pais.codigo == 'MEX');
        yield _this5.storage.set(PAIS_SELECTED, pais);
      }
      return pais;
    })();
  }
  getIcon(idCat) {
    switch (idCat) {
      case 1:
        return 'phone-portrait-outline';
      case 2:
        return 'globe-outline';
      case 3:
        return 'barcode-outline';
      case 4:
        return 'card-outline';
      default:
        return 'albums-outline';
    }
  }
  toggleNav() {
    this.is_active = this.is_active ? "" : "active";
  }
  goToCarrier(idCat) {
    this.storage.set('idCat', idCat);
    this.navCtrl.navigateForward('/carrier');
  }
}
_TabsComponent = TabsComponent;
_TabsComponent.ɵfac = function TabsComponent_Factory(t) {
  return new (t || _TabsComponent)(_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_7__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__.commonUtilsProvider));
};
_TabsComponent.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdefineComponent"]({
  type: _TabsComponent,
  selectors: [["app-tabs"]],
  decls: 33,
  vars: 16,
  consts: [[1, "mt-3"], [1, "footer"], [1, "nav", "nav-pills", "nav-justified"], [1, "nav-item"], ["routerLink", "/inicio", "routerLinkActive", "tab-selected", "ariaCurrentWhenActive", "page", 1, "nav-link"], ["name", "home-outline", 1, "nav-icon"], [1, "nav-text"], ["routerLink", "/favorites", "routerLinkActive", "tab-selected", "ariaCurrentWhenActive", "page", 1, "nav-link"], ["name", "star-outline", 1, "nav-icon"], [1, "nav-item", "centerbutton"], ["role", "button", "tabindex", "0", "aria-label", "Vender", 3, "click"], [1, "theme-radial-gradient"], ["name", "close-outline", 1, "close"], ["src", "../../../assets/img/centerbutton.svg", "alt", "", 1, "nav-icon"], [1, "nav-menu-popover", "justify-content-between"], ["type", "button", "class", "btn btn-lg btn-icon-text nobg", 3, "click", 4, "ngFor", "ngForOf"], ["class", "nav-item ", 4, "ngIf"], ["routerLink", "/help", "routerLinkActive", "tab-selected", "ariaCurrentWhenActive", "page", 1, "nav-link"], ["name", "information-circle-outline", 1, "nav-icon"], ["type", "button", 1, "btn", "btn-lg", "btn-icon-text", "nobg", 3, "click"], [3, "name"], ["routerLink", "/cuponera", "routerLinkActive", "tab-selected", "ariaCurrentWhenActive", "page", 1, "nav-link"], ["ios", "notifications-outline", "md", "notifications-outline"], ["name", "ticket-outline", 1, "nav-icon"], ["routerLink", "/tab-cupones/cupones-d", "routerLinkActive", "tab-selected", "ariaCurrentWhenActive", "page", 1, "nav-link"], ["name", "ticket-outline"], ["slot", "end", 1, "badgeCupon"]],
  template: function TabsComponent_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-footer", 0)(1, "div", 1)(2, "ul", 2)(3, "li", 3)(4, "a", 4)(5, "span");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](6, "ion-icon", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](7, "span", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpipe"](9, "translate");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](10, "li", 3)(11, "a", 7)(12, "span");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](13, "ion-icon", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](14, "span", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](15);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpipe"](16, "translate");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](17, "li", 9)(18, "div", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function TabsComponent_Template_div_click_18_listener() {
        return ctx.toggleNav();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](19, "span", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](20, "ion-icon", 12)(21, "img", 13);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](22, "div", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](23, TabsComponent_button_23_Template, 4, 2, "button", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](24, TabsComponent_li_24_Template, 7, 3, "li", 16)(25, TabsComponent_li_25_Template, 9, 4, "li", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](26, "li", 3)(27, "a", 17)(28, "span");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](29, "ion-icon", 18);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](30, "span", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](31);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpipe"](32, "translate");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()()()()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpipeBind1"](9, 10, "TABS.HOME"));
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](7);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpipeBind1"](16, 12, "TABS.FAVORITES"));
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵclassMapInterpolate1"]("nav-link ", ctx.is_active, "");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵattribute"]("aria-expanded", !!ctx.is_active);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngForOf", ctx.buttons);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.quantitynoti == 0);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.quantitynoti != 0);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpipeBind1"](32, 14, "TABS.HELP"));
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_9__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_9__.NgIf, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonBadge, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonFooter, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.RouterLinkWithHrefDelegate, _angular_router__WEBPACK_IMPORTED_MODULE_10__.RouterLink, _angular_router__WEBPACK_IMPORTED_MODULE_10__.RouterLinkActive, _ngx_translate_core__WEBPACK_IMPORTED_MODULE_11__.TranslatePipe],
  styles: [".footer[_ngcontent-%COMP%]   .nav[_ngcontent-%COMP%]   .nav-item[_ngcontent-%COMP%]   .nav-link.tab-selected[_ngcontent-%COMP%] {\n  color: var(--footer-text-active, var(--ion-color-primary));\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvY29tcG9uZW50cy90YWJzL3RhYnMuY29tcG9uZW50LnNjc3MiXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IkFBQUE7RUFDSSwwREFBQTtBQUNKIiwic291cmNlc0NvbnRlbnQiOlsiLmZvb3RlciAubmF2IC5uYXYtaXRlbSAubmF2LWxpbmsudGFiLXNlbGVjdGVkIHtcbiAgICBjb2xvcjogdmFyKC0tZm9vdGVyLXRleHQtYWN0aXZlLCB2YXIoLS1pb24tY29sb3ItcHJpbWFyeSkpO1xufSJdLCJzb3VyY2VSb290IjoiIn0= */"]
});

/***/ })

}]);
//# sourceMappingURL=default-src_app_components_components_module_ts.js.map