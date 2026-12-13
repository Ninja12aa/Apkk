"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_user_misdatos-fiscales_misdatos-fiscales_module_ts"],{

/***/ 35963:
/*!**********************************************************************************!*\
  !*** ./src/app/pages/user/misdatos-fiscales/misdatos-fiscales-routing.module.ts ***!
  \**********************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   MisdatosFiscalesPageRoutingModule: () => (/* binding */ MisdatosFiscalesPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _misdatos_fiscales_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./misdatos-fiscales.page */ 43341);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _MisdatosFiscalesPageRoutingModule;




const routes = [{
  path: '',
  component: _misdatos_fiscales_page__WEBPACK_IMPORTED_MODULE_0__.MisdatosFiscalesPage
}, {
  path: 'detalle-fiscal',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_services_utils_breadcrum-empresa_ts-node_modules_awesome-cordova-plugins_choo-117fea"), __webpack_require__.e("src_app_pages_user_misdatos-fiscales_detalle-fiscal_detalle-fiscal_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./detalle-fiscal/detalle-fiscal.module */ 43192)).then(m => m.DetalleFiscalPageModule)
}];
class MisdatosFiscalesPageRoutingModule {}
_MisdatosFiscalesPageRoutingModule = MisdatosFiscalesPageRoutingModule;
_MisdatosFiscalesPageRoutingModule.ɵfac = function MisdatosFiscalesPageRoutingModule_Factory(t) {
  return new (t || _MisdatosFiscalesPageRoutingModule)();
};
_MisdatosFiscalesPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _MisdatosFiscalesPageRoutingModule
});
_MisdatosFiscalesPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](MisdatosFiscalesPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 69178:
/*!**************************************************************************!*\
  !*** ./src/app/pages/user/misdatos-fiscales/misdatos-fiscales.module.ts ***!
  \**************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   MisdatosFiscalesPageModule: () => (/* binding */ MisdatosFiscalesPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _misdatos_fiscales_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./misdatos-fiscales-routing.module */ 35963);
/* harmony import */ var _misdatos_fiscales_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./misdatos-fiscales.page */ 43341);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _MisdatosFiscalesPageModule;




class MisdatosFiscalesPageModule {}
_MisdatosFiscalesPageModule = MisdatosFiscalesPageModule;
_MisdatosFiscalesPageModule.ɵfac = function MisdatosFiscalesPageModule_Factory(t) {
  return new (t || _MisdatosFiscalesPageModule)();
};
_MisdatosFiscalesPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _MisdatosFiscalesPageModule
});
_MisdatosFiscalesPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _misdatos_fiscales_routing_module__WEBPACK_IMPORTED_MODULE_1__.MisdatosFiscalesPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](MisdatosFiscalesPageModule, {
    declarations: [_misdatos_fiscales_page__WEBPACK_IMPORTED_MODULE_2__.MisdatosFiscalesPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _misdatos_fiscales_routing_module__WEBPACK_IMPORTED_MODULE_1__.MisdatosFiscalesPageRoutingModule]
  });
})();

/***/ }),

/***/ 43341:
/*!************************************************************************!*\
  !*** ./src/app/pages/user/misdatos-fiscales/misdatos-fiscales.page.ts ***!
  \************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   MisdatosFiscalesPage: () => (/* binding */ MisdatosFiscalesPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../../../../environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @angular/common */ 60316);

var _MisdatosFiscalesPage;







function MisdatosFiscalesPage_ion_col_16_Template(rf, ctx) {
  if (rf & 1) {
    const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-col", 13)(1, "ion-card", 14)(2, "ion-card-content", 15)(3, "ion-item", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function MisdatosFiscalesPage_ion_col_16_Template_ion_item_click_3_listener() {
      const fiscal_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r1).$implicit;
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r2.navigateToDetails(fiscal_r2));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](4, "ion-avatar", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](5, "img", 18)(6, "ion-badge", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](7, "ion-label", 20)(8, "h3");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](9);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](10, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](11);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](12, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](13);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()()()();
  }
  if (rf & 2) {
    const fiscal_r2 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("color", fiscal_r2.style)("innerHTML", fiscal_r2.statusStr, _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵsanitizeHtml"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate"](fiscal_r2.nombre);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate"](fiscal_r2.rfc);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate"](fiscal_r2.nomComercial);
  }
}
function MisdatosFiscalesPage_ion_infinite_scroll_17_Template(rf, ctx) {
  if (rf & 1) {
    const _r4 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-infinite-scroll", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("ionInfinite", function MisdatosFiscalesPage_ion_infinite_scroll_17_Template_ion_infinite_scroll_ionInfinite_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r4);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r2.doInfinite($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](1, "ion-infinite-scroll-content");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function MisdatosFiscalesPage_ion_fab_18_Template(rf, ctx) {
  if (rf & 1) {
    const _r5 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-fab", 22)(1, "ion-fab-button", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function MisdatosFiscalesPage_ion_fab_18_Template_ion_fab_button_click_1_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r5);
      const ctx_r2 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r2.navigateToDetails());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](2, "ion-icon", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
  }
}
class MisdatosFiscalesPage {
  constructor(navCtrl, authService, loadingCtrl, storage, commonUtils) {
    this.navCtrl = navCtrl;
    this.authService = authService;
    this.loadingCtrl = loadingCtrl;
    this.storage = storage;
    this.commonUtils = commonUtils;
    this.fiscales = [];
    this.fiscalesclone = [];
    this.scroll = true;
    this.dominio = '';
    this.application = _environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
    this.obtenerLista();
    this.obtenerCorreo();
  }
  htmlEntities(str) {
    return String(str).replace('&ntilde;', 'ñ').replace('&Ntilde;', 'Ñ').replace('&amp;', '&').replace('&Ntilde;', 'Ñ').replace('&ntilde;', 'ñ').replace('&Ntilde;', 'Ñ').replace('&Agrave;', 'À').replace('&Aacute;', 'Á').replace('&Acirc;', 'Â').replace('&Atilde;', 'Ã').replace('&Auml;', 'Ä').replace('&Aring;', 'Å').replace('&AElig;', 'Æ').replace('&Ccedil;', 'Ç').replace('&Egrave;', 'È').replace('&Eacute;', 'É').replace('&Ecirc;', 'Ê').replace('&Euml;', 'Ë').replace('&Igrave;', 'Ì').replace('&Iacute;', 'Í').replace('&Icirc;', 'Î').replace('&Iuml;', 'Ï').replace('&ETH;', 'Ð').replace('&Ntilde;', 'Ñ').replace('&Ograve;', 'Ò').replace('&Oacute;', 'Ó').replace('&Ocirc;', 'Ô').replace('&Otilde;', 'Õ').replace('&Ouml;', 'Ö').replace('&Oslash;', 'Ø').replace('&Ugrave;', 'Ù').replace('&Uacute;', 'Ú').replace('&Ucirc;', 'Û').replace('&Uuml;', 'Ü').replace('&Yacute;', 'Ý').replace('&THORN;', 'Þ').replace('&szlig;', 'ß').replace('&agrave;', 'à').replace('&aacute;', 'á').replace('&acirc;', 'â').replace('&atilde;', 'ã').replace('&auml;', 'ä').replace('&aring;', 'å').replace('&aelig;', 'æ').replace('&ccedil;', 'ç').replace('&egrave;', 'è').replace('&eacute;', 'é').replace('&ecirc;', 'ê').replace('&euml;', 'ë').replace('&igrave;', 'ì').replace('&iacute;', 'í').replace('&icirc;', 'î').replace('&iuml;', 'ï').replace('&eth;', 'ð').replace('&ntilde;', 'ñ').replace('&ograve;', 'ò').replace('&oacute;', 'ó').replace('&ocirc;', 'ô').replace('&otilde;', 'õ').replace('&ouml;', 'ö').replace('&oslash;', 'ø').replace('&ugrave;', 'ù').replace('&uacute;', 'ú').replace('&ucirc;', 'û').replace('&uuml;', 'ü').replace('&yacute;', 'ý').replace('&thorn;', 'þ').replace('&yuml;', 'ÿ');
  }
  filterDatosFiscales(ev) {
    this.fiscales = this.fiscalesclone;
    const val = ev.target.value.trim().toLowerCase();
    if (val === '') return;
    this.fiscales = this.fiscales.filter(item => {
      return item.nomComercial.toLowerCase().includes(val) || item.rfc.toLowerCase().includes(val) || item.nombre.toLowerCase().includes(val);
    });
  }
  refresh(refresher) {
    this.fiscales = [];
    this.scroll = true;
    this.obtenerLista();
    refresher.target.complete();
  }
  doInfinite(infiniteScroll) {
    setTimeout(() => {
      const aux = this.responseData.length - this.contador;
      if (aux <= 0) {
        infiniteScroll.target.complete();
        this.scroll = false;
        return;
      }
      const itemsToLoad = Math.min(aux, 10);
      for (let i = this.contador; i < this.contador + itemsToLoad; i++) {
        const data = this.responseData[i];
        this.createFiscalObject(data);
      }
      this.contador += itemsToLoad;
      this.mostrados = this.fiscales.length;
      infiniteScroll.target.complete();
    }, 500);
  }
  createFiscalObject(data) {
    this.fiscales.push({
      ...data,
      calle: this.htmlEntities(data.calle),
      colonia: this.htmlEntities(data.colonia),
      nombre: this.htmlEntities(data.nombre),
      nombreEstado: this.htmlEntities(data.nombre_estado),
      nombreMunicipio: this.htmlEntities(data.nombre_municipio),
      nomRegimen: this.htmlEntities(data.nombre_regimen),
      nomComercial: data.nomComercial ? this.htmlEntities(data.nomComercial) : null,
      tipoRegimen: data.regimen_fiscal,
      numExterior: data.noExterior,
      numInterior: data.noInterior,
      coloniaId: data.colonia_id,
      codigopostal: data.codigo_postal,
      idFiscal: data.id_perfil,
      statusStr: data.status === '1' ? '<span style="color:green;">Activo</span>' : '<span style="color:red;">Bloqueado</span>',
      style: data.status === '1' ? 'success' : 'danger'
    });
  }
  obtenerLista() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        loading.present();
        const [key, nip] = yield Promise.all([_this.storage.get('key'), _this.storage.get('nipc')]);
        const result = yield _this.authService.postData2(`key=${key}&nip=${nip}`, 'misDatosFiscales');
        console.log('datos fiscales', result);
        loading.dismiss();
        if (result.success == false) {
          _this.commonUtils.mensajeAlert('Validación', `Error: ${result.error} - ${result.message}`, '/inicio');
        } else {
          _this.responseData = result.data.filter(item => item.status != '0');
          _this.total = _this.responseData.length;
          _this.contador = Math.min(_this.total, 10);
          for (let i = 0; i < _this.contador; i++) {
            const data = _this.responseData[i];
            _this.createFiscalObject(data);
          }
          _this.mostrados = _this.fiscales.length;
          _this.fiscalesclone = _this.fiscales;
        }
      } catch (error) {
        loading.dismiss();
        console.error('Error ->', error);
        const message = error.message || 'Error al Obtener Perfiles,<br>Intentalo de Nuevo';
        _this.commonUtils.mensajeAlert('Ups... ocurrio un error', message, '/inicio');
      }
    })();
  }
  obtenerCorreo() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const infoApp = yield _this2.authService.getInfoApp();
      if (infoApp) _this2.dominio = infoApp.dominio;
    })();
  }
  navigateToDetails(fiscal = null) {
    if (this.fiscales.length > 0 && fiscal == null) {
      this.commonUtils.mensajeAlert("Datos Fiscales Registrados", "Si requiere modificar su informacion por favor edite su registro subiendo su CIF, si desea cambiar su RFC por favor envie un correo a soporte@" + this.dominio);
    } else {
      if (fiscal) this.navCtrl.navigateRoot(['/misdatos-fiscales/detalle-fiscal'], {
        queryParams: fiscal
      });else this.navCtrl.navigateRoot(['/misdatos-fiscales/detalle-fiscal']);
    }
  }
}
_MisdatosFiscalesPage = MisdatosFiscalesPage;
_MisdatosFiscalesPage.ɵfac = function MisdatosFiscalesPage_Factory(t) {
  return new (t || _MisdatosFiscalesPage)(_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_6__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_7__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_4__.commonUtilsProvider));
};
_MisdatosFiscalesPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineComponent"]({
  type: _MisdatosFiscalesPage,
  selectors: [["app-misdatos-fiscales"]],
  decls: 19,
  vars: 5,
  consts: [["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "/inicio", "text", ""], [1, "ion-text-md-center"], ["slot", "end", 1, "indicatorUser"], ["slot", "start", 1, "red-note"], [1, "pt-home"], ["slot", "fixed", 3, "ionRefresh"], [1, "margin-sm"], ["placeholder", "Buscar", 3, "ionInput"], ["size", "12", "sizeMd", "6", "class", "pd10", 4, "ngFor", "ngForOf"], [3, "ionInfinite", 4, "ngIf"], ["vertical", "bottom", "horizontal", "end", "slot", "fixed", 4, "ngIf"], ["size", "12", "sizeMd", "6", 1, "pd10"], [1, "red-card"], [1, "card-content"], ["button", "", "detail", "true", 1, "nobg", 3, "click"], ["slot", "start", 1, "ion-text-center", "mb-2"], ["src", "assets/icon/avatar.svg", "alt", "Foto de perfil"], ["size", "small", "id", "", "clear", "", 1, "fiscales-badge", 3, "color", "innerHTML"], [1, "label"], [3, "ionInfinite"], ["vertical", "bottom", "horizontal", "end", "slot", "fixed"], ["aria-label", "Agregar datos fiscales", 3, "click"], ["name", "person-add-outline"]],
  template: function MisdatosFiscalesPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 0)(2, "ion-buttons", 1);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](3, "ion-back-button", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](4, "ion-title", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](5, " Mis Datos Fiscales");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](6, "ion-buttons", 4)(7, "ion-note", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](8);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](9, "ion-content", 6)(10, "ion-refresher", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("ionRefresh", function MisdatosFiscalesPage_Template_ion_refresher_ionRefresh_10_listener($event) {
        return ctx.refresh($event);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](11, "ion-refresher-content");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](12, "div", 8)(13, "ion-searchbar", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("ionInput", function MisdatosFiscalesPage_Template_ion_searchbar_ionInput_13_listener($event) {
        return ctx.filterDatosFiscales($event);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](14, "ion-grid")(15, "ion-row");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](16, MisdatosFiscalesPage_ion_col_16_Template, 14, 5, "ion-col", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](17, MisdatosFiscalesPage_ion_infinite_scroll_17_Template, 2, 0, "ion-infinite-scroll", 11)(18, MisdatosFiscalesPage_ion_fab_18_Template, 3, 0, "ion-fab", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](8);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate2"](" ", ctx.mostrados, " / ", ctx.total, " ");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](8);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngForOf", ctx.fiscales);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.scroll);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.total === 0);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_8__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_8__.NgIf, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonAvatar, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonBadge, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonCardContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonFab, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonFabButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonInfiniteScroll, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonInfiniteScrollContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonNote, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonRefresher, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonRefresherContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonSearchbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonBackButton],
  styles: [".card-content[_ngcontent-%COMP%] {\n  padding-top: 0%;\n  padding-bottom: 0%;\n  padding-left: 0.5rem;\n}\n\n.label[_ngcontent-%COMP%] {\n  margin-left: 1rem;\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvcGFnZXMvdXNlci9taXNkYXRvcy1maXNjYWxlcy9taXNkYXRvcy1maXNjYWxlcy5wYWdlLnNjc3MiXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IkFBQUE7RUFDRSxlQUFBO0VBQ0Esa0JBQUE7RUFDQSxvQkFBQTtBQUNGOztBQUVBO0VBQ0EsaUJBQUE7QUFDQSIsInNvdXJjZXNDb250ZW50IjpbIi5jYXJkLWNvbnRlbnQge1xuICBwYWRkaW5nLXRvcDogMCU7XG4gIHBhZGRpbmctYm90dG9tOiAwJTtcbiAgcGFkZGluZy1sZWZ0OiAwLjVyZW07XG59XG5cbi5sYWJlbCB7XG5tYXJnaW4tbGVmdDogMXJlbTtcbn1cbiJdLCJzb3VyY2VSb290IjoiIn0= */"]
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
//# sourceMappingURL=src_app_pages_user_misdatos-fiscales_misdatos-fiscales_module_ts.js.map