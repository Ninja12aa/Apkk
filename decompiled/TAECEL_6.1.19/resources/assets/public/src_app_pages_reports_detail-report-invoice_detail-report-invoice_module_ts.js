"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_reports_detail-report-invoice_detail-report-invoice_module_ts"],{

/***/ 75339:
/*!*********************************************************************************************!*\
  !*** ./src/app/pages/reports/detail-report-invoice/detail-report-invoice-routing.module.ts ***!
  \*********************************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DetailReportInvoicePageRoutingModule: () => (/* binding */ DetailReportInvoicePageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _detail_report_invoice_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./detail-report-invoice.page */ 2109);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _DetailReportInvoicePageRoutingModule;




const routes = [{
  path: '',
  component: _detail_report_invoice_page__WEBPACK_IMPORTED_MODULE_0__.DetailReportInvoicePage
}];
class DetailReportInvoicePageRoutingModule {}
_DetailReportInvoicePageRoutingModule = DetailReportInvoicePageRoutingModule;
_DetailReportInvoicePageRoutingModule.ɵfac = function DetailReportInvoicePageRoutingModule_Factory(t) {
  return new (t || _DetailReportInvoicePageRoutingModule)();
};
_DetailReportInvoicePageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _DetailReportInvoicePageRoutingModule
});
_DetailReportInvoicePageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](DetailReportInvoicePageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 1802:
/*!*************************************************************************************!*\
  !*** ./src/app/pages/reports/detail-report-invoice/detail-report-invoice.module.ts ***!
  \*************************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DetailReportInvoicePageModule: () => (/* binding */ DetailReportInvoicePageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _detail_report_invoice_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./detail-report-invoice-routing.module */ 75339);
/* harmony import */ var _detail_report_invoice_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./detail-report-invoice.page */ 2109);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _DetailReportInvoicePageModule;




class DetailReportInvoicePageModule {}
_DetailReportInvoicePageModule = DetailReportInvoicePageModule;
_DetailReportInvoicePageModule.ɵfac = function DetailReportInvoicePageModule_Factory(t) {
  return new (t || _DetailReportInvoicePageModule)();
};
_DetailReportInvoicePageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _DetailReportInvoicePageModule
});
_DetailReportInvoicePageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _detail_report_invoice_routing_module__WEBPACK_IMPORTED_MODULE_1__.DetailReportInvoicePageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](DetailReportInvoicePageModule, {
    declarations: [_detail_report_invoice_page__WEBPACK_IMPORTED_MODULE_2__.DetailReportInvoicePage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _detail_report_invoice_routing_module__WEBPACK_IMPORTED_MODULE_1__.DetailReportInvoicePageRoutingModule]
  });
})();

/***/ }),

/***/ 2109:
/*!***********************************************************************************!*\
  !*** ./src/app/pages/reports/detail-report-invoice/detail-report-invoice.page.ts ***!
  \***********************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DetailReportInvoicePage: () => (/* binding */ DetailReportInvoicePage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/forms */ 34456);

var _DetailReportInvoicePage;








const _c0 = ["select", "select2"];
const _c1 = ["select2"];
function DetailReportInvoicePage_ion_label_10_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-label", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " Elige el RFC ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function DetailReportInvoicePage_ion_label_11_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-label", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " No tiene Ningun RFC Registrado y \u00F3 Activo ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function DetailReportInvoicePage_ion_select_option_15_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-select-option", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const item_r2 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpropertyInterpolate"]("value", item_r2.id_perfil);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate1"](" ", item_r2.rfc, " ");
  }
}
function DetailReportInvoicePage_ion_select_option_23_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-select-option", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const cdfi_r3 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpropertyInterpolate"]("value", cdfi_r3.clave);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate2"](" ", cdfi_r3.clave, " - ", cdfi_r3.descripcion, " ");
  }
}
class DetailReportInvoicePage {
  constructor(navCtrl, storage, loadingCtrl, authService, commonUtils) {
    this.navCtrl = navCtrl;
    this.storage = storage;
    this.loadingCtrl = loadingCtrl;
    this.authService = authService;
    this.commonUtils = commonUtils;
    this.rfcs = [];
    this.cfdiList = [];
    this.cfdiTodos = [];
    this.cancelar = true;
    this.enviando = false;
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this.hiddenCFDI = true;
      _this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
      const loading = yield _this.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        loading.present();
        [_this.key, _this.nip] = yield Promise.all([_this.storage.get('key'), _this.storage.get('nipc')]);
        const result = yield _this.authService.postData2(`key=${_this.key}&nip=${_this.nip}`, 'getDatosConfigurarFac');
        loading.dismiss();
        console.log('response getdatosconfigurar', result);
        if (result.success == false) {
          console.error('error getDatosConfigurarFac');
          _this.commonUtils.mensajeAlert('Validación', `Error : ${result.error} - ${result.message}`, '/inicio');
        } else {
          _this.rfcDefault = result.data.defRFC;
          _this.cfdiDefault = result.data.defUso;
          _this.storage.set('facturaData', {
            rfcDefaltu: _this.rfcDefault,
            cfdiDefault: _this.cfdiDefault
          });
          if (_this.rfcDefault == '0') _this.cancelar = false;
          _this.rfcs = result.data.perfiles;
          _this.cfdiTodos = result.data.uso_de_cfdi.filter(cfdi => cfdi.status == 1);
          _this.cfdiList = _this.cfdiTodos;
        }
      } catch (error) {
        console.error('error getDatosConfigurarFac', error);
        loading.dismiss();
        const message = error['message'] || 'Error al Obtener Informacion del perfil,<br>Intentalo de Nuevo';
        _this.commonUtils.mensajeAlert('Error', message, '/inicio');
      }
    })();
  }
  goBack() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      yield _this2.storage.remove('FacturaData');
      _this2.navCtrl.navigateRoot('/consult-reports');
    })();
  }
  determinarTipoRFC(event) {
    const id = event.detail.value.trim().toUpperCase();
    const {
      rfc
    } = this.rfcs.find(rfc => rfc.id_perfil == id);
    const regexPersonaMoral = /^[A-Z&Ñ]{3}[0-9]{6}[A-Z0-9]{3}$/;
    const regexPersonaFisica = /^[A-Z&Ñ]{4}[0-9]{6}[A-Z0-9]{3}$/;
    if (regexPersonaMoral.test(rfc)) {
      this.cfdiList = this.cfdiTodos.filter(cfdi => cfdi.persona_moral == 1);
    } else if (regexPersonaFisica.test(rfc)) {
      this.cfdiList = this.cfdiTodos.filter(cfdi => cfdi.persona_fisica == 1);
    } else {
      console.log('RFC inválido');
    }
    this.hiddenCFDI = false;
  }
  postfactura() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this3.enviando) return;
      if (_this3.rfcDefault != '0' && _this3.cfdiDefault != '') {
        _this3.enviando = true;
        const loading = yield _this3.loadingCtrl.create({
          message: 'Solicitando...'
        });
        try {
          loading.present();
          const dataf = yield _this3.storage.get('FacturaData');
          _this3.idMovement = dataf.idMovement;
          console.log('idMovimiento: ', _this3.idMovement);
          console.log('rfc: ', _this3.rfcDefault);
          console.log('cfdi: ', _this3.cfdiDefault);
          const result = yield _this3.authService.postData('key=' + _this3.key + '&nip=' + _this3.nip + '&rfc=' + _this3.rfcDefault + '&cfdi=' + _this3.cfdiDefault + '&idMovimiento=' + _this3.idMovement, 'solicitarFact');
          loading.dismiss();
          console.log("facturando... respuesta: ", result);
          _this3.storage.remove('FacturaData');
          if (result.success == false) {
            //alert(JSON.stringify("false"+this.responseData))
            console.error('error metodo');
            _this3.enviando = false;
            _this3.commonUtils.mensajeAlert('Validación', `Status : ${result.status} - ${result.msg}`, '/consult-reports');
          } else {
            //alert("success"+(JSON.stringify(this.responseData)))
            _this3.commonUtils.mensajeAlert('Factura', result.msg, '/consult-reports');
          }
        } catch (error) {
          console.error('error metodo', error);
          loading.dismiss();
          _this3.enviando = false;
          const message = error['message'] ? error['message'] : 'Error al Solicitar Factura,<br>Intentalo de Nuevo';
          _this3.commonUtils.mensajeAlert('Error', message, '/inicio');
        }
      } else {
        _this3.commonUtils.mensajeAlert('Validación', 'Seleccione los datos correspondientes para continuar con la Facturación');
      }
    })();
  }
}
_DetailReportInvoicePage = DetailReportInvoicePage;
_DetailReportInvoicePage.ɵfac = function DetailReportInvoicePage_Factory(t) {
  return new (t || _DetailReportInvoicePage)(_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_6__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_2__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_7__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_3__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_4__.commonUtilsProvider));
};
_DetailReportInvoicePage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineComponent"]({
  type: _DetailReportInvoicePage,
  selectors: [["app-detail-report-invoice"]],
  viewQuery: function DetailReportInvoicePage_Query(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵviewQuery"](_c0, 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵviewQuery"](_c1, 5);
    }
    if (rf & 2) {
      let _t;
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵloadQuery"]()) && (ctx.select = _t.first);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵloadQuery"]()) && (ctx.select2 = _t.first);
    }
  },
  decls: 33,
  vars: 8,
  consts: [["select", ""], ["select2", ""], ["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "/consult-reports", "text", ""], [1, "page-items-card", "pt-home"], ["id", "factForm"], [1, "pt-2"], ["position", "stacked", "class", "u-label-bold-gray", 4, "ngIf"], ["position", "stacked", "text-wrap", "", "class", "u-label-bold-gray", 4, "ngIf"], [1, "nobg"], ["name", "rfc", "interface", "popover", "okText", "Aceptar", "cancelText", "Cancelar", 1, "inputs", "expand-select", "u-bold", 3, "ngModelChange", "ionChange", "ngModel"], ["text-wrap", "", 3, "value", 4, "ngFor", "ngForOf"], [3, "hidden"], ["floating", "", 1, "u-label-bold-gray"], ["name", "cfdi", "interface", "action-sheet", "okText", "Aceptar", "cancelText", "Cancelar", 1, "inputs", "expand-select", "u-bold-ellipsis", 3, "ngModelChange", "ngModel"], ["width-50", "", 1, "ion-text-center"], ["round", "", "fill", "outline", "icon-right", "", 3, "click"], ["color", "primary", "icon-right", "", 1, "u-texto-grande", 3, "click", "disabled"], ["position", "stacked", 1, "u-label-bold-gray"], ["position", "stacked", "text-wrap", "", 1, "u-label-bold-gray"], ["text-wrap", "", 3, "value"]],
  template: function DetailReportInvoicePage_Template(rf, ctx) {
    if (rf & 1) {
      const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 2)(2, "ion-buttons", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](3, "ion-back-button", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](4, "ion-title");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](5, "Datos de Facturaci\u00F3n");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](6, "ion-content", 5)(7, "form", 6)(8, "ion-row")(9, "ion-col", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](10, DetailReportInvoicePage_ion_label_10_Template, 2, 0, "ion-label", 8)(11, DetailReportInvoicePage_ion_label_11_Template, 2, 0, "ion-label", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](12, "ion-item", 10)(13, "ion-select", 11, 0);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayListener"]("ngModelChange", function DetailReportInvoicePage_Template_ion_select_ngModelChange_13_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r1);
        _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayBindingSet"](ctx.rfcDefault, $event) || (ctx.rfcDefault = $event);
        return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"]($event);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("ionChange", function DetailReportInvoicePage_Template_ion_select_ionChange_13_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx.determinarTipoRFC($event));
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](15, DetailReportInvoicePage_ion_select_option_15_Template, 2, 2, "ion-select-option", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](16, "ion-row")(17, "ion-col", 13)(18, "ion-label", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](19, " Elige el CFDI ");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](20, "ion-item", 10)(21, "ion-select", 15, 1);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayListener"]("ngModelChange", function DetailReportInvoicePage_Template_ion_select_ngModelChange_21_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r1);
        _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayBindingSet"](ctx.cfdiDefault, $event) || (ctx.cfdiDefault = $event);
        return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"]($event);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](23, DetailReportInvoicePage_ion_select_option_23_Template, 2, 3, "ion-select-option", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](24, "ion-row");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](25, "ion-col");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](26, "ion-row")(27, "ion-col", 16)(28, "ion-button", 17);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function DetailReportInvoicePage_Template_ion_button_click_28_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx.goBack());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](29, " Cancelar ");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](30, "ion-col", 16)(31, "ion-button", 18);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function DetailReportInvoicePage_Template_ion_button_click_31_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx.postfactura());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](32, " Solicitar ");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](10);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.rfcs.length != 0);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.rfcs.length == 0);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayProperty"]("ngModel", ctx.rfcDefault);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngForOf", ctx.rfcs);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("hidden", ctx.hiddenCFDI);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayProperty"]("ngModel", ctx.cfdiDefault);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngForOf", ctx.cfdiList);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](8);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("disabled", ctx.enviando);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_8__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_8__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_9__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_9__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.NgModel, _angular_forms__WEBPACK_IMPORTED_MODULE_9__.NgForm, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonSelect, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonSelectOption, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.SelectValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_7__.IonBackButton],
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
//# sourceMappingURL=src_app_pages_reports_detail-report-invoice_detail-report-invoice_module_ts.js.map