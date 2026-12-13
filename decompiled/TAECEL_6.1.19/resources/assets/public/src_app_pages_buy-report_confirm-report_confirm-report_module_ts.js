"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_buy-report_confirm-report_confirm-report_module_ts"],{

/***/ 4841:
/*!**********************************************************************************!*\
  !*** ./src/app/pages/buy-report/confirm-report/confirm-report-routing.module.ts ***!
  \**********************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ConfirmReportPageRoutingModule: () => (/* binding */ ConfirmReportPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _confirm_report_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./confirm-report.page */ 74331);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _ConfirmReportPageRoutingModule;




const routes = [{
  path: '',
  component: _confirm_report_page__WEBPACK_IMPORTED_MODULE_0__.ConfirmReportPage
}];
class ConfirmReportPageRoutingModule {}
_ConfirmReportPageRoutingModule = ConfirmReportPageRoutingModule;
_ConfirmReportPageRoutingModule.ɵfac = function ConfirmReportPageRoutingModule_Factory(t) {
  return new (t || _ConfirmReportPageRoutingModule)();
};
_ConfirmReportPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _ConfirmReportPageRoutingModule
});
_ConfirmReportPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](ConfirmReportPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 76928:
/*!**************************************************************************!*\
  !*** ./src/app/pages/buy-report/confirm-report/confirm-report.module.ts ***!
  \**************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ConfirmReportPageModule: () => (/* binding */ ConfirmReportPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _confirm_report_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./confirm-report-routing.module */ 4841);
/* harmony import */ var _confirm_report_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./confirm-report.page */ 74331);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _ConfirmReportPageModule;




class ConfirmReportPageModule {}
_ConfirmReportPageModule = ConfirmReportPageModule;
_ConfirmReportPageModule.ɵfac = function ConfirmReportPageModule_Factory(t) {
  return new (t || _ConfirmReportPageModule)();
};
_ConfirmReportPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _ConfirmReportPageModule
});
_ConfirmReportPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _confirm_report_routing_module__WEBPACK_IMPORTED_MODULE_1__.ConfirmReportPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](ConfirmReportPageModule, {
    declarations: [_confirm_report_page__WEBPACK_IMPORTED_MODULE_2__.ConfirmReportPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _confirm_report_routing_module__WEBPACK_IMPORTED_MODULE_1__.ConfirmReportPageRoutingModule]
  });
})();

/***/ }),

/***/ 74331:
/*!************************************************************************!*\
  !*** ./src/app/pages/buy-report/confirm-report/confirm-report.page.ts ***!
  \************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ConfirmReportPage: () => (/* binding */ ConfirmReportPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../../../../environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _services_utils_menu__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! ../../../services/utils/menu */ 13562);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var src_app_services_api_api_service__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! src/app/services/api/api.service */ 46929);
/* harmony import */ var src_app_services_conversiones_conversiones_service__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! src/app/services/conversiones/conversiones.service */ 1435);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @angular/forms */ 34456);

var _ConfirmReportPage;











function ConfirmReportPage_ion_row_53_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-row", 11)(1, "ion-col", 12);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](2, "Factura:");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](3, "ion-col", 12)(4, "b", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](ctx_r0.labelRFC);
  }
}
function ConfirmReportPage_ion_row_54_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-row", 11)(1, "ion-col", 12);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](2, "Uso del CFDI:");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](3, "ion-col", 12)(4, "b", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](ctx_r0.labelusoCFDI);
  }
}
function ConfirmReportPage_ion_col_79_img_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](0, "img", 25);
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("src", ctx_r0.imagenB64, _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵsanitizeUrl"]);
  }
}
function ConfirmReportPage_ion_col_79_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-col", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, ConfirmReportPage_ion_col_79_img_1_Template, 1, 1, "img", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.imagenB64 != "");
  }
}
class ConfirmReportPage {
  constructor(navCtrl, alertCtrl, authService, loadingCtrl, storage, menuProvider, platform, commonUtils, api, conversiones) {
    this.navCtrl = navCtrl;
    this.alertCtrl = alertCtrl;
    this.authService = authService;
    this.loadingCtrl = loadingCtrl;
    this.storage = storage;
    this.menuProvider = menuProvider;
    this.platform = platform;
    this.commonUtils = commonUtils;
    this.api = api;
    this.conversiones = conversiones;
    this.cancelar = true;
    this.selected = false;
    this.acceptCheck = false;
    this.items = [];
    this.image = null;
    this.imagenURL = '';
    this.imagenB64 = '';
    this.extension = '';
    this.fileName = '';
    this.imagenUpload = '';
    this.isNeeded = false;
    this.rfc = '';
    this.cfdi = '';
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this.application = _environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
      yield _this.authService.checkSession(true);
      yield _this.getformdata();
    })();
  }
  getformdata() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        const keys = ['key', 'nipc', 'RP_Bolsa', 'folioReq', 'RP_Banco', 'ammount', 'folioAdt', 'RP_TipoPago', 'date1', 'time', 'RP_imgBese64', 'RP_Factura'];
        const [key, nip, bolsa, folioReq, banco, ammount, folioAdt, tipoPago, fechaPago, horaPago, imgBese64, rfcData] = yield Promise.all(keys.map(k => _this2.storage.get(k)));
        Object.assign(_this2, {
          key,
          nip,
          bag: bolsa === null || bolsa === void 0 ? void 0 : bolsa.id,
          folioReq,
          ammount,
          account: banco === null || banco === void 0 ? void 0 : banco.id_cuenta,
          tipoPago: tipoPago === null || tipoPago === void 0 ? void 0 : tipoPago.id,
          folioAdt,
          fechaPago,
          horaPago,
          labelbolsa: bolsa === null || bolsa === void 0 ? void 0 : bolsa.title,
          labelbanco: banco === null || banco === void 0 ? void 0 : banco.nombre,
          labelcuenta: banco === null || banco === void 0 ? void 0 : banco.num_cuenta,
          labelformapago: tipoPago === null || tipoPago === void 0 ? void 0 : tipoPago.title
        });
        if (imgBese64) {
          _this2.extension = imgBese64.extension;
          _this2.imagenUpload = imgBese64.data;
          if (imgBese64.extension == 'pdf') _this2.labelfoto = 'Archivo cargado: ' + imgBese64.name;else {
            // si es una imagen
            _this2.imagenB64 = imgBese64.data;
            _this2.labelfoto = "Imagen Cargada";
          }
        } else _this2.labelfoto = "SIN IMAGEN";
        if (rfcData) {
          Object.assign(_this2, {
            rfc: rfcData.idRFC,
            cfdi: rfcData.idUsoCFDI,
            labelRFC: rfcData.rfc,
            labelusoCFDI: rfcData.usoCFDI
          });
        } else _this2.labelRFC = "SIN FACTURA";
      } catch (error) {
        console.error('Error:', error);
        _this2.commonUtils.mensajeAlert('Error', 'Error inesperado, intente más tarde', '/inicio');
      }
    })();
  }
  finish() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this3.disabled) return;
      if (!_this3.acceptCheck) {
        _this3.commonUtils.mensajeAlert('Validación', 'Marca la casilla para confirmar que los datos son correctos');
        return;
      }
      _this3.disabled = true;
      let enviado = false;
      try {
        // Se decide por el rol al cerrar: un doble toque en "Enviar" no corre el envío dos veces.
        const confirmAlert = yield _this3.alertCtrl.create({
          header: 'Confirmar reporte',
          message: '¿Enviar estos datos a validación?',
          buttons: [{
            text: 'Cancelar',
            role: 'cancel'
          }, {
            text: 'Enviar',
            role: 'confirm'
          }]
        });
        yield confirmAlert.present();
        const {
          role
        } = yield confirmAlert.onDidDismiss();
        if (role !== 'confirm') return;
        if (_this3.imagenUpload != '') {
          const loading = yield _this3.loadingCtrl.create({
            message: 'Subiendo comprobante...'
          });
          loading.present();
          console.log('Subiendo Imagen, tipo: ' + _this3.extension);
          const result = yield _this3.uploadFile(_this3.imagenUpload);
          loading.dismiss();
          if (!result) return;
          _this3.imagenURL = result;
        }
        enviado = yield _this3.reportePost();
      } finally {
        if (!enviado) _this3.disabled = false;
      }
    })();
  }
  reportePost() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const result = yield _this4.api.call('reportePago', {
        monto: _this4.ammount,
        tipo_bolsa: _this4.bag,
        cuenta_bancaria: _this4.account,
        folio: _this4.folioReq,
        folio2: _this4.folioAdt,
        fecha_pago: _this4.fechaPago,
        tipo_pago: _this4.tipoPago,
        hora: _this4.horaPago,
        imagen: _this4.imagenURL,
        datos_factura: _this4.rfc,
        uso_de_cfdi: _this4.cfdi
      }, {
        loadingText: 'Reportando compra...'
      });
      if (!result) return false; // error ya alertado
      _this4.conversiones.reporteCompraSaldo(_this4.ammount); // sin await: no demora la confirmación
      _this4.commonUtils.mensajeAlert('Gracias', result.message, '/inicio');
      return true;
    })();
  }
  uploadFile(image) {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const allowedExtensions = ['jpeg', 'jpg', 'png', 'gif', 'pdf'];
      if (!allowedExtensions.includes(_this5.extension)) {
        _this5.commonUtils.mensajeAlert('Archivo no Permitido', 'El tipo de archivo que intenta cargar no es permitido, por favor carga una imagen o PDF');
        return;
      }
      const res = yield _this5.commonUtils.uploadFile(image, _this5.extension, 'ficha', 'file');
      return res;
    })();
  }
  showMenu() {
    this.menuProvider.showMenu();
  }
}
_ConfirmReportPage = ConfirmReportPage;
_ConfirmReportPage.ɵfac = function ConfirmReportPage_Factory(t) {
  return new (t || _ConfirmReportPage)(_angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_10__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_10__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_services_utils_menu__WEBPACK_IMPORTED_MODULE_4__.MenuProvider), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.Platform), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](src_app_services_api_api_service__WEBPACK_IMPORTED_MODULE_6__.ApiService), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](src_app_services_conversiones_conversiones_service__WEBPACK_IMPORTED_MODULE_7__.ConversionesService));
};
_ConfirmReportPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdefineComponent"]({
  type: _ConfirmReportPage,
  selectors: [["app-confirm-report"]],
  decls: 90,
  vars: 17,
  consts: [["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "", "text", "", 3, "click"], ["slot", "primary"], ["auto-hide", "false", "color", "royal", 3, "click"], [1, "pt-home"], [1, "ion-no-margin", "ion-margin-horizontal", "ion-padding-horizontal", "small"], [1, "margin-sm"], ["size", "12"], [1, "card", "mb-4", "ion-padding", 2, "font-size", "13px"], [1, "card-body"], [1, "ion-justify-content-between", "fs-13", "border-bottom", "py-1"], ["size", "auto"], [1, "animaInfo", 3, "ngClass"], [1, "animaInfo"], ["size", "auto", 1, "ion-text-nowrap"], [1, "formaPagosize", "animaInfo"], ["class", "ion-justify-content-between fs-13 border-bottom py-1", 4, "ngIf"], ["float-right", "", 1, "animaInfo"], ["size", "12", "class", "ion-text-center", 4, "ngIf"], [1, "ion-no-margin", "ion-no-padding", "nobg", "ion-text-nowrap"], ["justify", "space-between", "color", "success", 2, "font-size", "13px", 3, "ngModelChange", "ngModel", "ngClass"], ["size", "12", 1, "ion-text-center"], ["expand", "block", "size", "large", 1, "round", 2, "border-radius", "10px 10px 10px 10px !important", 3, "click", "disabled"], ["class", "u-img-cap", "alt", "Comprobante", 3, "src", 4, "ngIf"], ["alt", "Comprobante", 1, "u-img-cap", 3, "src"]],
  template: function ConfirmReportPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 0)(2, "ion-buttons", 1)(3, "ion-back-button", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function ConfirmReportPage_Template_ion_back_button_click_3_listener() {
        return ctx.navCtrl.back();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](4, "ion-buttons", 3)(5, "ion-menu-button", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function ConfirmReportPage_Template_ion_menu_button_click_5_listener() {
        return ctx.showMenu();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](6, "ion-title");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](7, "Verifique los Datos");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](8, "ion-content", 5)(9, "p", 6)(10, "ion-label");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](11, " Revisa detenidamente que los datos de tu reporte sean correctos para evitar atrasos en la aplicaci\u00F3n de tu compra.");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](12, "ion-grid", 7)(13, "ion-row")(14, "ion-col", 8)(15, "div", 9)(16, "div", 10)(17, "ion-row", 11)(18, "ion-col", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](19, "Bolsa:");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](20, "ion-col", 12)(21, "b", 13);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](22);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](23, "ion-row", 11)(24, "ion-col", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](25, "Fecha de Pago:");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](26, "ion-col", 12)(27, "b", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](28);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](29, "ion-row", 11)(30, "ion-col", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](31, "Hora de Pago");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](32, "ion-col", 12)(33, "b", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](34);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](35, "ion-row", 11)(36, "ion-col", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](37, "Banco:");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](38, "ion-col", 12)(39, "b", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](40);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](41, "ion-row", 11)(42, "ion-col", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](43, "Cuenta:");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](44, "ion-col", 12)(45, "b", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](46);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](47, "ion-row", 11)(48, "ion-col", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](49, "Forma de pago:");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](50, "ion-col", 15)(51, "b", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](52);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](53, ConfirmReportPage_ion_row_53_Template, 6, 1, "ion-row", 17)(54, ConfirmReportPage_ion_row_54_Template, 6, 1, "ion-row", 17);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](55, "ion-row", 11)(56, "ion-col", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](57, "Monto:");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](58, "ion-col", 12)(59, "b", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](60);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](61, "ion-row", 11)(62, "ion-col", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](63, "Folio:");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](64, "ion-col", 12)(65, "b", 18);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](66);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](67, "ion-row", 11)(68, "ion-col", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](69, "Folio Adicional:");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](70, "ion-col", 12)(71, "b", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](72);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](73, "ion-row", 11)(74, "ion-col", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](75, "Foto del recibo:");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](76, "ion-col", 12)(77, "b", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](78);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](79, ConfirmReportPage_ion_col_79_Template, 2, 1, "ion-col", 19);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](80, "ion-row")(81, "ion-col", 8)(82, "ion-item", 20)(83, "ion-checkbox", 21);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtwoWayListener"]("ngModelChange", function ConfirmReportPage_Template_ion_checkbox_ngModelChange_83_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtwoWayBindingSet"](ctx.acceptCheck, $event) || (ctx.acceptCheck = $event);
        return $event;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](84, "Marca la casilla si los datos son correctos");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()()()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](85, "ion-col", 22)(86, "ion-button", 23);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function ConfirmReportPage_Template_ion_button_click_86_listener() {
        return ctx.finish();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](87, " Enviar reporte ");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](88, "br")(89, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](21);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngClass", ctx.acceptCheck ? "colorNormal" : "colorWarning");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](ctx.labelbolsa);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](ctx.fechaPago);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](ctx.horaPago);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](ctx.labelbanco);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](ctx.labelcuenta);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](ctx.labelformapago);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx.application != "pagolatino");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx.application != "pagolatino");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](ctx.ammount);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](ctx.folioReq);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](ctx.folioAdt);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](ctx.labelfoto);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx.extension == "png" || ctx.extension == "jpg" || ctx.extension == "gif" || ctx.extension == "jpeg");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtwoWayProperty"]("ngModel", ctx.acceptCheck);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngClass", ctx.acceptCheck ? "colorNormal" : "colorWarning");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx.disabled);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_11__.NgClass, _angular_common__WEBPACK_IMPORTED_MODULE_11__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_12__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_12__.NgModel, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonCheckbox, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonMenuButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.BooleanValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonBackButton],
  styles: ["ion-checkbox[_ngcontent-%COMP%]::part(label) {\n  white-space: normal;\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvcGFnZXMvYnV5LXJlcG9ydC9jb25maXJtLXJlcG9ydC9jb25maXJtLXJlcG9ydC5wYWdlLnNjc3MiXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IkFBQ0E7RUFDRSxtQkFBQTtBQUFGIiwic291cmNlc0NvbnRlbnQiOlsiLy8gRWwgdGV4dG8gZGUgbGEgY2FzaWxsYSBlcyBsYXJnbzogcXVlIGJhamUgZGUgcmVuZ2zDg8KzbiBlbiB2ZXogZGUgY29ydGFyc2UgY29uIFwiw6LCgMKmXCIuXG5pb24tY2hlY2tib3g6OnBhcnQobGFiZWwpIHtcbiAgd2hpdGUtc3BhY2U6IG5vcm1hbDtcbn1cbiJdLCJzb3VyY2VSb290IjoiIn0= */"]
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
//# sourceMappingURL=src_app_pages_buy-report_confirm-report_confirm-report_module_ts.js.map