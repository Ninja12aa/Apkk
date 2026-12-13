"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_reports_detail-report_detail-report_module_ts"],{

/***/ 61423:
/*!*****************************************************************************!*\
  !*** ./src/app/pages/reports/detail-report/detail-report-routing.module.ts ***!
  \*****************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DetailReportPageRoutingModule: () => (/* binding */ DetailReportPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _detail_report_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./detail-report.page */ 80961);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _DetailReportPageRoutingModule;




const routes = [{
  path: '',
  component: _detail_report_page__WEBPACK_IMPORTED_MODULE_0__.DetailReportPage
}];
class DetailReportPageRoutingModule {}
_DetailReportPageRoutingModule = DetailReportPageRoutingModule;
_DetailReportPageRoutingModule.ɵfac = function DetailReportPageRoutingModule_Factory(t) {
  return new (t || _DetailReportPageRoutingModule)();
};
_DetailReportPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _DetailReportPageRoutingModule
});
_DetailReportPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](DetailReportPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 76222:
/*!*********************************************************************!*\
  !*** ./src/app/pages/reports/detail-report/detail-report.module.ts ***!
  \*********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DetailReportPageModule: () => (/* binding */ DetailReportPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _detail_report_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./detail-report-routing.module */ 61423);
/* harmony import */ var _detail_report_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./detail-report.page */ 80961);
/* harmony import */ var _awesome_cordova_plugins_file_opener_ngx__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @awesome-cordova-plugins/file-opener/ngx */ 15173);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @angular/core */ 37580);
var _DetailReportPageModule;





class DetailReportPageModule {}
_DetailReportPageModule = DetailReportPageModule;
_DetailReportPageModule.ɵfac = function DetailReportPageModule_Factory(t) {
  return new (t || _DetailReportPageModule)();
};
_DetailReportPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineNgModule"]({
  type: _DetailReportPageModule
});
_DetailReportPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineInjector"]({
  providers: [_awesome_cordova_plugins_file_opener_ngx__WEBPACK_IMPORTED_MODULE_3__.FileOpener],
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _detail_report_routing_module__WEBPACK_IMPORTED_MODULE_1__.DetailReportPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵsetNgModuleScope"](DetailReportPageModule, {
    declarations: [_detail_report_page__WEBPACK_IMPORTED_MODULE_2__.DetailReportPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _detail_report_routing_module__WEBPACK_IMPORTED_MODULE_1__.DetailReportPageRoutingModule]
  });
})();

/***/ }),

/***/ 80961:
/*!*******************************************************************!*\
  !*** ./src/app/pages/reports/detail-report/detail-report.page.ts ***!
  \*******************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DetailReportPage: () => (/* binding */ DetailReportPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../../../../environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _awesome_cordova_plugins_file_opener_ngx__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @awesome-cordova-plugins/file-opener/ngx */ 15173);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var src_app_services_descargas_descargas_service__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! src/app/services/descargas/descargas.service */ 961);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @angular/common */ 60316);

var _DetailReportPage;









function DetailReportPage_div_74_div_1_h3_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "h3", 23)(1, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](2, "Motivo de rechazo");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
}
function DetailReportPage_div_74_div_1_h4_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "h4", 15)(1, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](2, "Observaciones");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
}
function DetailReportPage_div_74_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "div");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](1, DetailReportPage_div_74_div_1_h3_1_Template, 3, 0, "h3", 19)(2, DetailReportPage_div_74_div_1_h4_2_Template, 3, 0, "h4", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](3, "h3", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](4, "div", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r0.purchase.status == "Rechazado");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r0.purchase.status == "Aplicado");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵstyleMap"](ctx_r0.purchase.status == "Rechazado" ? "text-align: center;font-size: 1.4em !important;" : "text-align: center;");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("innerHTML", ctx_r0.purchase.nota_cte, _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵsanitizeHtml"]);
  }
}
function DetailReportPage_div_74_ion_button_7_Template(rf, ctx) {
  if (rf & 1) {
    const _r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-button", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function DetailReportPage_div_74_ion_button_7_Template_ion_button_click_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r2);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r0.changeBag(ctx_r0.purchase.Movimiento, ctx_r0.purchase.tipo_bolsa, $event, ctx_r0.purchase.Bolsa));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](1, "ion-icon", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](2, " Cambiar bolsa ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
}
function DetailReportPage_div_74_ion_row_8_ion_col_8_Template(rf, ctx) {
  if (rf & 1) {
    const _r4 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-col", 32)(1, "ion-button", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function DetailReportPage_div_74_ion_row_8_ion_col_8_Template_ion_button_click_1_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r4);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](3);
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r0.confirmSendMail());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](2, "ion-icon", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
}
function DetailReportPage_div_74_ion_row_8_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-row", 15)(1, "ion-col", 26)(2, "ion-label", 27)(3, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](5, "ion-col", 28)(6, "ion-button", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function DetailReportPage_div_74_ion_row_8_Template_ion_button_click_6_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r3);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r0.functionsfactura(ctx_r0.btnmetodo));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](7, "ion-icon", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](8, DetailReportPage_div_74_ion_row_8_ion_col_8_Template, 3, 0, "ion-col", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("size", ctx_r0.btnmetodo == "solicitarFactuProceso" ? 12 : 6)("offset", ctx_r0.btnmetodo == "solicitarFactuProceso" ? 0 : ctx_r0.enviarFactura ? 0 : 1);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx_r0.btntitulo);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("size", ctx_r0.enviarFactura ? 3 : 5)("hidden", ctx_r0.btnmetodo == "solicitarFactuProceso" ? true : false);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵattribute"]("aria-label", ctx_r0.btntitulo);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵpropertyInterpolate"]("name", ctx_r0.btnicono);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r0.enviarFactura);
  }
}
function DetailReportPage_div_74_ng_template_9_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-col", 15)(1, "ion-label", 27)(2, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](3, "Esta compra no es facturable");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
  }
}
function DetailReportPage_div_74_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "div");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](1, DetailReportPage_div_74_div_1_Template, 5, 5, "div", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](2, "hr");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](3, "div", 15);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](4, "hr");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](5, "ion-row")(6, "ion-col", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](7, DetailReportPage_div_74_ion_button_7_Template, 3, 0, "ion-button", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](8, DetailReportPage_div_74_ion_row_8_Template, 9, 8, "ion-row", 18)(9, DetailReportPage_div_74_ng_template_9_Template, 4, 0, "ng-template", null, 0, _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplateRefExtractor"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const elseBlock_r5 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵreference"](10);
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r0.purchase.nota_cte != "" && ctx_r0.purchase.nota_cte != undefined);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r0.purchase.avaibleChanges);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r0.purchase.tipo_bolsa == "1" && ctx_r0.purchase.tipo_mov == "1" && ctx_r0.purchase.statusID == "1" && ctx_r0.validateDate)("ngIfElse", elseBlock_r5);
  }
}
class DetailReportPage {
  constructor(navCtrl, alertCtrl, authService, loadingCtrl, storage, platform, fileOpener, commonUtils, descargas) {
    var _this = this;
    this.navCtrl = navCtrl;
    this.alertCtrl = alertCtrl;
    this.authService = authService;
    this.loadingCtrl = loadingCtrl;
    this.storage = storage;
    this.platform = platform;
    this.fileOpener = fileOpener;
    this.commonUtils = commonUtils;
    this.descargas = descargas;
    this.purchase = {};
    this.btnicono = '';
    this.enviarFactura = false;
    this.validateDate = false;
    this.application = _environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
    this.storage.get('detalleCompra').then(/*#__PURE__*/function () {
      var _ref = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (pData) {
        if (!pData) {
          _this.commonUtils.mensajeAlert("Validación", "No se encontrarón Datos", "inicio");
        } else {
          _this.idMovement = pData.Movimiento;
          _this.purchase = pData;
          // this.purchase = {
          //     mov: pData.Movimiento, bag: pData.Bolsa,
          //     ammount: ammountF, account: pData.Cuenta_Banco,
          //     destiny: pData.Destino, date: pData.Fecha_registro,
          //     folio1: pData.Folio_requerido, folio2: pData.Folio_adicional,
          //     noFact: pData.No_Factura, status: pData.Status.trim(),
          //     type: pData.Tipo, unity: unidadesf, cfdi: pData.id_uso_de_cfdi,
          //     note: pData.nota_cte, statusFactura: pData.statusFactura,
          //     statusFacturaDesc: pData.statusFacturaDesc, Fecha_Factura: pData.Fecha_Factura,
          // };
          if (pData.statusFactura == 1) {
            _this.btntitulo = 'Descargar Factura';
            _this.btncolor = 'application';
            _this.btnmetodo = 'downFact';
            _this.btnicono = 'cloud-download-outline';
            _this.enviarFactura = true;
          } else if (pData.Fecha_Factura && pData.perfil_factura) {
            _this.btntitulo = 'Factura en Proceso';
            _this.btncolor = 'application';
            _this.btnmetodo = 'solicitarFactuProceso';
            _this.btnicono = 'receipt-outline';
          } else {
            console.log('otro caso');
            _this.btntitulo = 'Solicitar Factura';
            _this.btncolor = 'application';
            _this.btnmetodo = 'solicitarFactu';
            _this.btnicono = 'receipt-outline';
          }
          const fecha = pData.Fecha_pago ? pData.Fecha_pago : pData.Fecha_registro;
          const mouthPurchase = new Date(fecha).getMonth();
          const mouthNow = new Date().getMonth();
          if (mouthPurchase == mouthNow || pData.statusFactura == 1) {
            _this.validateDate = true;
          } else {
            _this.validateDate = false;
            _this.btntitulo = 'No facturable';
            _this.btncolor = 'application';
            _this.btnicono = 'close-outline';
            _this.enviarFactura = false;
          }
        }
      });
      return function (_x) {
        return _ref.apply(this, arguments);
      };
    }());
  }
  getColor(status) {
    let color = "";
    switch (status) {
      case '1':
        color = 'success';
        break;
      case '2':
      case '4':
        color = 'danger';
        break;
      default:
        color = 'warning';
        break;
    }
    return color;
  }
  functionsfactura(param) {
    switch (param) {
      case 'solicitarFactu':
        {
          this.solicitarFactu();
          break;
        }
      case 'downFact':
        {
          this.downFact();
          break;
        }
    }
  }
  solicitarFactu() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const alert = yield _this2.alertCtrl.create({
        header: 'Factura',
        message: '¿Desea solicitar una factura?',
        buttons: [{
          text: 'Cancelar',
          role: 'cancel'
        }, {
          text: 'Solicitar',
          handler: function () {
            var _ref2 = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
              yield _this2.storage.set('FacturaData', {
                idMovement: _this2.idMovement
              });
              _this2.navCtrl.navigateRoot(['/detail-report-invoice', {
                CompraID: _this2.idMovement
              }]);
            });
            return function handler() {
              return _ref2.apply(this, arguments);
            };
          }()
        }]
      });
      alert.present();
    })();
  }
  downFact() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const alert = yield _this3.alertCtrl.create({
        header: 'Factura',
        message: '¿Desea descargar su factura?',
        buttons: [{
          text: 'Cancelar',
          role: 'cancel'
        }, {
          text: 'Descargar',
          handler: () => _this3.downfact()
        }]
      });
      alert.present();
    })();
  }
  // obtiene urls de la factura
  downfact() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this4.loadingCtrl.create({
        message: 'Solicitando...'
      });
      try {
        loading.present();
        const [key, nip] = yield Promise.all([_this4.storage.get('key'), _this4.storage.get('nipc')]);
        const result = yield _this4.authService.postData(`key=${key}&nip=${nip}&idMovimiento=${_this4.idMovement}`, 'downFact');
        loading.dismiss();
        if (result.success == false) {
          //alert(JSON.stringify("false"+result))
          _this4.commonUtils.mensajeAlert('Validación', `Error: ${result.error} - ${result.mgs}`);
        } else {
          //alert("success"+(JSON.stringify(result)))
          _this4.invoicePdfUri = result.pdf;
          _this4.invoicePdfXml = result.xml;
          _this4.invoiceMessage = result.mgs;
          yield _this4.downloadpdf();
        }
      } catch (error) {
        console.error('error downfact', error);
        loading.dismiss();
        const message = error['message'] || 'Error al Solicitar Factura,<br>Intentalo de Nuevo';
        _this4.commonUtils.mensajeAlert('Error', message, '/inicio');
      }
    })();
  }
  //descarga factura a una carpeta en el dispositivo
  downloadpdf() {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (!_this5.platform.is('capacitor')) {
        _this5.commonUtils.mensajeAlert('Error', 'La descarga no es compatible en este dispositivo.');
        return;
      }
      const time = Date.now();
      const PDF_FILENAME = `FacturaMov-${_this5.idMovement}-${time}.pdf`;
      const XML_FILENAME = `XMLMov-${_this5.idMovement}-${time}.xml`;
      try {
        const permission = yield _this5.descargas.pedirPermiso();
        if (!permission) {
          _this5.commonUtils.mensajeAlert('Error', 'Los permisos de almacenamiento son necesarios para descargar el archivo');
          return;
        }
        ;
        const pdfPath = yield _this5.descargas.descargar(_this5.invoicePdfUri, PDF_FILENAME);
        const xmlPath = yield _this5.descargas.descargar(_this5.invoicePdfXml, XML_FILENAME);
        _this5.commonUtils.mensajeAlert('Factura', _this5.invoiceMessage + '\n\nLos documentos se guardaron en la carpeta Documentos de su dispositivo.');
        yield _this5.fileOpener.open(pdfPath, 'application/pdf');
      } catch (error) {
        console.error('Error al descargar archivo(s)', error);
        _this5.commonUtils.mensajeAlert('Error', 'Error al descargar archivo(s)');
      }
    })();
  }
  confirmSendMail() {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log('enviarFacturaCorreo::: ', _this6.purchase.No_Factura);
      const alert = yield _this6.alertCtrl.create({
        header: 'Enviar Factura',
        message: 'Ingrese el correo electrónico y nombre al que desea enviar la factura',
        inputs: [{
          name: 'email',
          type: 'email',
          placeholder: 'Correo electrónico'
        }, {
          name: 'name',
          type: 'text',
          placeholder: 'Nombre'
        }],
        buttons: [{
          text: 'Cancelar',
          role: 'cancel',
          handler: () => {}
        }, {
          text: 'Enviar',
          handler: data => {
            _this6.sendMail(data);
          }
        }]
      });
      yield alert.present();
    })();
  }
  sendMail(data) {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const isValidEmail = /(.+)@(.+){2,}\.(.+){2,}/.test(data.email);
      const isValidName = data.name.length > 0;
      if (!isValidEmail) {
        _this7.commonUtils.mensajeAlert('Error', 'Por favor, ingresa un correo electrónico válido.');
      } else if (!isValidName) {
        _this7.commonUtils.mensajeAlert('Error', 'Por favor, ingresa un nombre válido.');
      } else {
        const loading = yield _this7.loadingCtrl.create({
          message: 'Enviando factura...'
        });
        loading.present();
        try {
          const [key, nip] = yield Promise.all([_this7.storage.get('key'), _this7.storage.get('nipc')]);
          const params = {
            key,
            nip,
            factura: _this7.purchase.No_Factura,
            correo: data.email,
            nombre: data.name
          };
          const uri = _this7.commonUtils.serializeParams(params);
          const res = yield _this7.authService.postData(uri, 'reenvioFact');
          loading.dismiss();
          console.log('result', res);
          if (!res.success) {
            const message = res.msg || `Error ${res.error} - ${res.message}`;
            _this7.commonUtils.mensajeAlert('Error', message);
          } else {
            _this7.commonUtils.mensajeAlert('Factura enviada', `${res.msg} Favor de revisar la bandeja de entrada de ${data.email}.`);
          }
        } catch (error) {
          loading.dismiss();
          console.error('error sendMail', error);
          const message = error['message'] || 'Error al enviar la factura, intentalo de nuevo';
          _this7.commonUtils.mensajeAlert('Error', message);
        }
      }
    })();
  }
  /**
   * Funcion para cambio de bolsa aplicada al movimiento
   * @param idMov id del movimiento
   * @param bolsa bolsa actual del movimiento
  */
  changeBag(idMov, bolsa, event, nombre_str) {
    var _this8 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      event.stopPropagation();
      console.log('changeBag', idMov, bolsa);
      const bolsaCambio = nombre_str == 'Tiempo Aire' ? 'Servicios' : 'Tiempo Aire';
      const confirm = yield _this8.confirmChangeBag(idMov, bolsaCambio);
      if (!confirm) return;
      const loading = yield _this8.loadingCtrl.create({
        message: 'Cargando...',
        spinner: 'bubbles'
      });
      try {
        loading.present();
        const [key, nip] = yield Promise.all([_this8.storage.get('key'), _this8.storage.get('nipc')]);
        const uri = `key=${key}&nip=${nip}&idMov=${idMov}&bolsa=${bolsa}`;
        const res = yield _this8.authService.postData(uri, 'cambioBolsa');
        console.log('res: ', res);
        loading.dismiss();
        if (res.success) {
          yield _this8.storage.set('comprasDesactualizadas', true);
          _this8.commonUtils.mensajeAlert('Cambio de Bolsa', res.message);
        } else {
          _this8.commonUtils.mensajeAlert('Cambio de Bolsa', 'Error: ' + res.error + ' - ' + res.message);
        }
      } catch (error) {
        console.error('Error: ', error);
        loading.dismiss();
        const message = error.message || 'Error al Cambiar Bolsa<br>Intentalo de Nuevo';
        _this8.commonUtils.mensajeAlert('Cambio de Bolsa', 'Error: ' + message);
      }
    })();
  }
  confirmChangeBag(idMov, bolsaCambio) {
    var _this9 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const alert = yield _this9.alertCtrl.create({
        header: 'Cambio de Bolsa',
        message: `¿Estás seguro de cambiar la bolsa del movimiento #${idMov} a ${bolsaCambio}? \nEl cambio de bolsa no se puede deshacer.`,
        buttons: [{
          text: 'Politicas',
          handler: () => {
            window.location.href = 'https://taecel.com/portal/politicas-de-devolucion';
          }
        }, {
          text: 'Cancelar',
          role: 'cancel',
          handler: () => false
        }, {
          text: 'Cambiar',
          role: 'destructive',
          handler: () => true
        }]
      });
      alert.present();
      const result = yield alert.onDidDismiss();
      return (result === null || result === void 0 ? void 0 : result.role) == 'destructive';
    })();
  }
}
_DetailReportPage = DetailReportPage;
_DetailReportPage.ɵfac = function DetailReportPage_Factory(t) {
  return new (t || _DetailReportPage)(_angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.Platform), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_awesome_cordova_plugins_file_opener_ngx__WEBPACK_IMPORTED_MODULE_4__.FileOpener), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](src_app_services_descargas_descargas_service__WEBPACK_IMPORTED_MODULE_6__.DescargasService));
};
_DetailReportPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdefineComponent"]({
  type: _DetailReportPage,
  selectors: [["app-detail-report"]],
  decls: 75,
  vars: 17,
  consts: [["elseBlock", ""], ["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "", "text", "", 3, "click"], [1, "ion-text-md-center"], [1, "page-detail-report", "pt-home"], [1, "margin-sm-2"], ["no-padding", ""], ["no-padding", "", 1, "ion-text-center"], [2, "font-size", "2rem", 3, "name", "color"], [3, "color"], ["item-left", "", "no-padding", ""], ["item-right", "", "text-right", ""], ["item-right", "", "text-right", "", "text-wrap", ""], [4, "ngIf"], [1, "ion-text-center"], ["size", "12", 1, "ion-text-md-center"], ["size", "small", 3, "click", 4, "ngIf"], ["class", "ion-text-center", 4, "ngIf", "ngIfElse"], ["style", "text-align: center;font-size: 1.4em !important;", 4, "ngIf"], ["class", "ion-text-center", 4, "ngIf"], ["text-wrap", ""], [2, "font-size", "1.1rem!important", 3, "innerHTML"], [2, "text-align", "center", "font-size", "1.4em !important"], ["size", "small", 3, "click"], ["slot", "start", "name", "repeat-outline"], [1, "io-align-center", 3, "size", "offset"], [1, "u-fs-1-2"], [3, "size", "hidden"], [3, "click"], ["slot", "icon-only", 3, "name"], ["size", "2", 4, "ngIf"], ["size", "2"], ["aria-label", "Enviar correo", 3, "click"], ["slot", "icon-only", "name", "mail-outline"]],
  template: function DetailReportPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 1)(2, "ion-buttons", 2)(3, "ion-back-button", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function DetailReportPage_Template_ion_back_button_click_3_listener() {
        return ctx.navCtrl.back();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](4, "ion-title", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](5, " Detalle de compra");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](6, "ion-content", 5)(7, "ion-card", 6)(8, "ion-card-content", 7)(9, "ion-card-title", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](10, "ion-icon", 9)(11, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](12, "ion-badge", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](13);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](14, "ion-item")(15, "ion-label", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](16, "Movimiento");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](17, "ion-label", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](18);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](19, "ion-item")(20, "ion-label", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](21, "Fecha");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](22, "ion-label", 13);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](23);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](24, "ion-item")(25, "ion-label", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](26, "Bolsa");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](27, "ion-label", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](28);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](29, "ion-item")(30, "ion-label", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](31, "Tipo");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](32, "ion-label", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](33);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](34, "ion-item")(35, "ion-label", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](36, "Monto");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](37, "ion-label", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](38);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](39, "ion-item")(40, "ion-label", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](41, "Unidades");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](42, "ion-label", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](43);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](44, "ion-item")(45, "ion-label", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](46, "Banco");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](47, "ion-label", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](48);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](49, "ion-item")(50, "ion-label", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](51, "Folio 1");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](52, "ion-label", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](53);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](54, "ion-item")(55, "ion-label", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](56, "Folio 2");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](57, "ion-label", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](58);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](59, "ion-item")(60, "ion-label", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](61, "Destino");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](62, "ion-label", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](63);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](64, "ion-item")(65, "ion-label", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](66, "Factura");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](67, "ion-label", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](68);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](69, "ion-item")(70, "ion-label", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](71, "Uso CFDI");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](72, "ion-label", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](73);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](74, DetailReportPage_div_74_Template, 11, 4, "div", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](10);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("name", ctx.purchase.statusID == "1" ? "checkmark-circle" : "close-circle")("color", ctx.getColor(ctx.purchase.statusID));
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("color", ctx.getColor(ctx.purchase.statusID));
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx.purchase.Status);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx.purchase.Movimiento);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx.purchase.Fecha_registro);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx.purchase.Bolsa);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx.purchase.Tipo);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx.purchase.Cantidad);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx.purchase.Unidades);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx.purchase.Cuenta_Banco);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx.purchase.Folio_requerido);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx.purchase.Folio_adicional);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx.purchase.Destino);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx.purchase.No_Factura);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx.purchase.id_uso_de_cfdi);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx.purchase.status != "Rechazado" && ctx.purchase.status != "En revisi\u00F3n" && ctx.purchase.account != "NC - Cup\u00F3n");
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_10__.NgIf, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonBadge, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonCardContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonCardTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonBackButton],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ })

}]);
//# sourceMappingURL=src_app_pages_reports_detail-report_detail-report_module_ts.js.map