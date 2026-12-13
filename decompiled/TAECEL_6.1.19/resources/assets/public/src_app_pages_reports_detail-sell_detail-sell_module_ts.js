"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_reports_detail-sell_detail-sell_module_ts"],{

/***/ 47819:
/*!*************************************************************************!*\
  !*** ./src/app/pages/reports/detail-sell/detail-sell-routing.module.ts ***!
  \*************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DetailSellPageRoutingModule: () => (/* binding */ DetailSellPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _detail_sell_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./detail-sell.page */ 80509);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _DetailSellPageRoutingModule;




const routes = [{
  path: '',
  component: _detail_sell_page__WEBPACK_IMPORTED_MODULE_0__.DetailSellPage
}];
class DetailSellPageRoutingModule {}
_DetailSellPageRoutingModule = DetailSellPageRoutingModule;
_DetailSellPageRoutingModule.ɵfac = function DetailSellPageRoutingModule_Factory(t) {
  return new (t || _DetailSellPageRoutingModule)();
};
_DetailSellPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _DetailSellPageRoutingModule
});
_DetailSellPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](DetailSellPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 62954:
/*!*****************************************************************!*\
  !*** ./src/app/pages/reports/detail-sell/detail-sell.module.ts ***!
  \*****************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DetailSellPageModule: () => (/* binding */ DetailSellPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _detail_sell_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./detail-sell-routing.module */ 47819);
/* harmony import */ var _detail_sell_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./detail-sell.page */ 80509);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _DetailSellPageModule;




class DetailSellPageModule {}
_DetailSellPageModule = DetailSellPageModule;
_DetailSellPageModule.ɵfac = function DetailSellPageModule_Factory(t) {
  return new (t || _DetailSellPageModule)();
};
_DetailSellPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _DetailSellPageModule
});
_DetailSellPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _detail_sell_routing_module__WEBPACK_IMPORTED_MODULE_1__.DetailSellPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](DetailSellPageModule, {
    declarations: [_detail_sell_page__WEBPACK_IMPORTED_MODULE_2__.DetailSellPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _detail_sell_routing_module__WEBPACK_IMPORTED_MODULE_1__.DetailSellPageRoutingModule]
  });
})();

/***/ }),

/***/ 80509:
/*!***************************************************************!*\
  !*** ./src/app/pages/reports/detail-sell/detail-sell.page.ts ***!
  \***************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   DetailSellPage: () => (/* binding */ DetailSellPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _capacitor_share__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @capacitor/share */ 74334);
/* harmony import */ var capacitor_screenshot__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! capacitor-screenshot */ 85878);
/* harmony import */ var _capacitor_filesystem__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @capacitor/filesystem */ 63474);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @angular/common */ 60316);

var _DetailSellPage;









function DetailSellPage_ion_item_19_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-item", 13)(1, "ion-label", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](2, "TransID:");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](3, "ion-label", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx_r0.sale.TransID);
  }
}
function DetailSellPage_ion_item_20_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-item", 13)(1, "ion-label", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](2, "Folio:");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](3, "ion-label", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx_r0.sale.folio);
  }
}
function DetailSellPage_ion_item_21_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-item", 13)(1, "ion-label", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](2, "Pin:");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](3, "ion-label", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx_r0.sale.pin);
  }
}
function DetailSellPage_div_66_ion_button_1_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-button", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function DetailSellPage_div_66_ion_button_1_Template_ion_button_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r3);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r0.confirmPrint());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](1, "ion-icon", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
}
function DetailSellPage_div_66_ion_button_4_Template(rf, ctx) {
  if (rf & 1) {
    const _r4 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-button", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function DetailSellPage_div_66_ion_button_4_Template_ion_button_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r4);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r0.getPicture());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](1, "ion-icon", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
}
function DetailSellPage_div_66_Template(rf, ctx) {
  if (rf & 1) {
    const _r2 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "div", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](1, DetailSellPage_div_66_ion_button_1_Template, 2, 0, "ion-button", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](2, "ion-button", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function DetailSellPage_div_66_Template_ion_button_click_2_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r2);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r0.sendMail());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](3, "ion-icon", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](4, DetailSellPage_div_66_ion_button_4_Template, 2, 0, "ion-button", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("hidden", ctx_r0.hiddenss);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r0.platform.is("android"));
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r0.canShare);
  }
}
class DetailSellPage {
  constructor(alertCtrl, navCtrl, loadingCtrl, authService, platform, storage, commonUtils, routerOutlet) {
    this.alertCtrl = alertCtrl;
    this.navCtrl = navCtrl;
    this.loadingCtrl = loadingCtrl;
    this.authService = authService;
    this.platform = platform;
    this.storage = storage;
    this.commonUtils = commonUtils;
    this.routerOutlet = routerOutlet;
    this.sale = {};
    this.sum = 0.00;
    this.hiddenss = false;
    // Solo mientras se toma la captura para compartir (hiddenss también oculta datos de ventas fallidas).
    this.capturando = false;
    this.canShare = false;
  }
  ionViewWillEnter() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const [infoApp, pData, device] = yield Promise.all([
      // Solo da el dominio para "Enviar correo": si falla, el ticket se muestra igual.
      _this.authService.getInfoApp().catch(error => {
        console.error('getInfoApp', error);
        return null;
      }), _this.storage.get('processData'), _this.storage.get('printerData')]);
      console.log("Impresora:", device);
      _this.device = device;
      _this.dominio = (infoApp === null || infoApp === void 0 ? void 0 : infoApp.dominio) || '';
      if (!pData) _this.commonUtils.mensajeAlert('Validación', 'No se encontrarón Datos');else {
        console.log("pData:", pData);
        if (pData.data) {
          _this.origin = 'sale';
          _this.sale = pData.data;
          _this.message = pData.message;
          _this.sale.bolsa = _this.getBolsa(_this.sale.bolsa);
          const printTicket = _this.getStatus(_this.sale.status);
          if (printTicket) _this.autoPrint();
        } else {
          var _pData$finalBalance$r, _pData$finalBalance;
          _this.origin = 'detail';
          _this.sale = {
            TransID: pData.id,
            fecha: pData.date,
            carrier: pData.carrier,
            colorIcon: pData.colorIcon,
            icon: pData.status,
            referencia: pData.telephone,
            folio: pData.folio,
            status: pData.estatus.trim(),
            monto: pData.ammount.replace('$', ''),
            cargo: pData.charge.replace('$', ''),
            abono: pData.bonus.replace('$', ''),
            via: pData.via,
            area: pData.area,
            timeout: pData.timeout,
            ip: pData.ip,
            bolsa: pData.balanceBag,
            saldo_final: (_pData$finalBalance$r = pData === null || pData === void 0 || (_pData$finalBalance = pData.finalBalance) === null || _pData$finalBalance === void 0 ? void 0 : _pData$finalBalance.replace('$', '')) !== null && _pData$finalBalance$r !== void 0 ? _pData$finalBalance$r : '',
            comision: pData.commission.replace('$', ''),
            note: pData.note,
            logo: pData.logoCarrier,
            pin: pData.pin
          };
        }
        console.log("sale:", _this.sale);
      }
      const shareScreenshot = yield _capacitor_share__WEBPACK_IMPORTED_MODULE_1__.Share.canShare();
      _this.canShare = shareScreenshot.value;
      console.log('canShare', _this.canShare);
    })();
  }
  autoPrint() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const [count] = yield Promise.all([_this2.storage.get('countPrinter')]);
      if (_this2.device && _this2.device.autoprint == true && _this2.origin == 'sale' && count != 1) {
        _this2.storage.set('countPrinter', 1);
        console.log("Impresion automatica venta");
        _this2.print();
      }
    })();
  }
  /**
   * Obtiene status de ventas
   * @param status Id de estatus
  */
  getStatus(status) {
    switch (status) {
      case '1':
        this.sale.status = 'Exitosa';
        this.sale.icon = 'checkmark-circle';
        this.sale.colorIcon = 'success';
        this.hiddenss = false;
        return true;
      case '2':
        this.sale.status = 'Fracasada';
        this.sale.icon = 'close-circle';
        this.sale.colorIcon = 'danger';
        this.hiddenss = true;
        return false;
      case '3':
        this.sale.status = 'En proceso';
        this.sale.icon = 'sync';
        this.sale.colorIcon = 'warning';
        this.hiddenss = true;
        return false;
      default:
        this.sale.status = 'Desconocido';
        this.sale.icon = 'help-circle';
        this.sale.colorIcon = 'medium';
        this.hiddenss = true;
        return false;
    }
  }
  /**
   * Obtiene nombre bolsa
   * @param bag Id de bolsa
   * @return string nombre bolsa
  */
  getBolsa(bag) {
    let bolsa = "";
    switch (bag) {
      case '1':
        bolsa = 'Tiempo Aire';
        break;
      case '2':
        bolsa = 'Servicios';
        break;
      case '3':
        bolsa = 'Timbres CFDI';
        break;
    }
    return bolsa;
  }
  confirmPrint() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const title = _this3.device ? 'Imprimir Comprobante' : 'Configurar Impresora';
      const message = _this3.device ? '¿Desea imprimir el ticket?' : 'No cuenta con una impresora registrada. Para esta función es necesario registrar una impresora.';
      const textButton = _this3.device ? 'Imprimir' : 'Configurar Impresora';
      const alert = yield _this3.alertCtrl.create({
        cssClass: 'my-custom-class',
        header: title,
        message,
        backdropDismiss: false,
        buttons: [{
          text: 'Cancelar',
          role: 'cancel'
        }, {
          text: textButton,
          handler: function () {
            var _ref = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
              if (_this3.device) yield _this3.print();else _this3.navCtrl.navigateRoot('/printers');
            });
            return function handler() {
              return _ref.apply(this, arguments);
            };
          }()
        }]
      });
      alert.present();
    })();
  }
  print() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const printData = {
        origin: _this4.origin,
        sale: _this4.sale
      };
      yield _this4.storage.set('printData', printData);
      _this4.navCtrl.navigateRoot('/printers/print');
    })();
  }
  sendMail() {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const prompt = yield _this5.alertCtrl.create({
        cssClass: 'prompt_alert',
        header: 'Enviar Comprobante',
        message: "Ingrese la siguiente datos para poder enviar el comprobante.",
        inputs: [{
          name: 'email',
          placeholder: 'Ingresa correo.',
          type: 'email'
        }, {
          name: 'NombreEmail',
          placeholder: 'Ingresa el nombre.',
          type: 'text'
        }],
        buttons: [{
          text: 'Cancelar',
          role: 'cancel',
          handler: () => {}
        }, {
          text: 'Enviar',
          handler: function () {
            var _ref2 = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (data) {
              const isValidEmail = /(.+)@(.+){2,}\.(.+){2,}/.test(data.email);
              const isValidName = data.NombreEmail.length > 0;
              if (!isValidEmail) {
                _this5.commonUtils.mensajeAlert('Error', 'Por favor, ingresa un correo electrónico válido.');
              } else if (!isValidName) {
                _this5.commonUtils.mensajeAlert('Error', 'Por favor, ingresa un nombre válido.');
              } else {
                const loading = yield _this5.loadingCtrl.create({
                  message: 'Validando información...'
                });
                loading.present();
                try {
                  const [key, nip] = yield Promise.all([_this5.storage.get('key'), _this5.storage.get('nipc')]);
                  const params = {
                    key,
                    nip,
                    nombre: data.NombreEmail,
                    correo: data.email,
                    transID: _this5.sale.TransID,
                    dominio: _this5.dominio
                  };
                  const uri = _this5.commonUtils.serializeParams(params);
                  const res = yield _this5.authService.postData(uri, 'enviarTicket');
                  console.log("RESULT EMAIL::", res);
                  loading.dismiss();
                  if (res.validate == false) {
                    _this5.commonUtils.mensajeAlert('Error', `Error: ${res.error} - ${res.message}`);
                  } else {
                    _this5.commonUtils.mensajeAlert('Comprobante Enviado', 'El comprobante fue enviado al correo ' + data.email);
                  }
                } catch (error) {
                  loading.dismiss();
                  console.error('Error:', error);
                  _this5.commonUtils.mensajeAlert('Error', '¡Hubo un error al enviar el comprobante! Intenta de nuevo.');
                }
              }
            });
            return function handler(_x) {
              return _ref2.apply(this, arguments);
            };
          }()
        }]
      });
      prompt.present();
    })();
  }
  //valida el tipo de dispositivo para compartir ss
  getPicture() {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this6.hiddenss = true;
      _this6.capturando = true;
      yield _this6.compartir();
      _this6.capturando = false;
    })();
  }
  //permisos para compartir ss
  getPermissionFiles() {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log('getPermissionFiles');
      try {
        const checkPermission = yield _capacitor_filesystem__WEBPACK_IMPORTED_MODULE_3__.Filesystem.checkPermissions();
        console.log('checkPermission', checkPermission);
        if (checkPermission.publicStorage != 'granted') {
          const permission = yield _capacitor_filesystem__WEBPACK_IMPORTED_MODULE_3__.Filesystem.requestPermissions();
          if (permission.publicStorage != 'granted') {
            _this7.commonUtils.mensajeAlert('Validación', 'No se otorgaron los permisos necesarios para compartir.');
            return false;
          }
        }
        return true;
      } catch (error) {
        console.log('Error al obtener permisos', error);
        return false;
      }
    })();
  }
  //compartir ss
  compartir() {
    var _this8 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log('compartir');
      try {
        const permission = yield _this8.getPermissionFiles();
        if (!permission) {
          _this8.hiddenss = false;
          return;
        }
        console.log("permisos ok");
        const resultURL = yield _this8.createScreenShot();
        if (!resultURL) {
          _this8.commonUtils.mensajeAlert('Error', 'Error al crear screenShot');
          _this8.hiddenss = false;
          return;
        }
        console.log('result', resultURL.uri);
        yield _capacitor_share__WEBPACK_IMPORTED_MODULE_1__.Share.share({
          title: `Ticket de Venta #${_this8.sale.TransID}`,
          url: resultURL.uri,
          dialogTitle: 'Compartir ticket'
        });
        _this8.hiddenss = false;
      } catch (error) {
        console.error('Error al compartir', error);
        _this8.hiddenss = false;
      }
    })();
  }
  createScreenShot() {
    var _this9 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log('createScreenShot');
      try {
        const date = Date.now();
        const fileName = `Ticket-venta-${_this9.sale.TransID}-${date}`;
        const location = _this9.platform.is('android') ? _capacitor_filesystem__WEBPACK_IMPORTED_MODULE_3__.Directory.Cache : _capacitor_filesystem__WEBPACK_IMPORTED_MODULE_3__.Directory.Documents;
        //const directoryPath = `screensShots-Taecel`;
        let screen;
        // Espera a que se pinte la vista sin los datos ocultos (saldo, IP, botones):
        // la captura no debe llevarlos.
        yield new Promise(resolve => setTimeout(resolve, 300));
        yield capacitor_screenshot__WEBPACK_IMPORTED_MODULE_2__.Screenshot.take().then(ret => {
          // `data:image/png;base64,${ret.base64}`
          screen = ret.base64;
        });
        // await Filesystem.mkdir({
        //   path: directoryPath,
        //   directory: Directory.ExternalStorage,
        //   recursive: true, // This option ensures that parent directories are created if they don't exist
        // });
        const resultURL = yield _capacitor_filesystem__WEBPACK_IMPORTED_MODULE_3__.Filesystem.writeFile({
          path: `${fileName}.png`,
          data: screen,
          directory: location
        });
        if (resultURL) {
          console.log('resultURL', resultURL);
          return resultURL;
        }
        return false;
      } catch (error) {
        console.error('Error create screenshot', error);
        return false;
      }
    })();
  }
  /**
   * Regresa a la pantalla anterior, dependiendo de la ruta de origen
   */
  goBack() {
    var _this$routerOutlet;
    if (this.origin == 'sale') {
      this.storage.remove('message');
      this.navCtrl.navigateForward('/inicio', {
        animated: true,
        animationDirection: 'forward'
      });
    } else if ((_this$routerOutlet = this.routerOutlet) !== null && _this$routerOutlet !== void 0 && _this$routerOutlet.canGoBack()) {
      this.navCtrl.back();
    } else {
      // Se llegó como raíz (p. ej. al volver de imprimir): no hay lista a la cual regresar.
      this.navCtrl.navigateRoot('/consulta-ventas');
    }
  }
}
_DetailSellPage = DetailSellPage;
_DetailSellPage.ɵfac = function DetailSellPage_Factory(t) {
  return new (t || _DetailSellPage)(_angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.Platform), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_5__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_6__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonRouterOutlet, 8));
};
_DetailSellPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdefineComponent"]({
  type: _DetailSellPage,
  selectors: [["app-detail-sell"]],
  decls: 73,
  vars: 28,
  consts: [["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start", 3, "hidden"], ["aria-label", "Regresar", 3, "click"], ["slot", "icon-only", "name", "chevron-back-outline"], [1, "ion-text-center"], [1, "page-detail-report", "pt-home"], [1, "ion-text-center", "pt-2", "margin-sm-2"], [1, "float-right", 3, "color"], ["alt", "Logo del operador", 1, "ion-text-center", "logo-bag", 3, "src"], ["no-padding", ""], [1, "ion-text-center", "u-fs-small-center"], ["item-start", "", 1, "ion-text-center", 3, "name", "color"], ["class", "mp-0", 4, "ngIf"], [1, "mp-0"], ["item-left", "", "no-padding", ""], ["item-right", "", "text-right", "", "text-wrap", ""], ["item-right", "", "text-right", ""], [1, "mp-0", 3, "hidden"], ["size", "6"], ["size", "12"], ["class", "pt-2", 3, "hidden", 4, "ngIf"], [1, "ion-text-center", 3, "hidden"], ["size", "large", "expand", "block", 3, "click"], ["name", "arrow-back-outline"], ["item-right", "", "text-right", "", 1, "ion-text-wrap"], [1, "pt-2", 3, "hidden"], ["class", "btn-print", "ion-fab", "", "color", "light", "aria-label", "Imprimir", 3, "click", 4, "ngIf"], ["ion-fab", "", "color", "light", "aria-label", "Enviar correo", 1, "btn-share", 3, "click"], ["name", "mail-outline"], ["class", "btn-share2", "ion-fab", "", "color", "light", "aria-label", "Compartir", 3, "click", 4, "ngIf"], ["ion-fab", "", "color", "light", "aria-label", "Imprimir", 1, "btn-print", 3, "click"], ["name", "print-outline"], ["ion-fab", "", "color", "light", "aria-label", "Compartir", 1, "btn-share2", 3, "click"], ["name", "share-outline"]],
  template: function DetailSellPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 0)(2, "ion-buttons", 1)(3, "ion-button", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function DetailSellPage_Template_ion_button_click_3_listener() {
        return ctx.goBack();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](4, "ion-icon", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](5, "ion-title", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](6, "Detalle de Venta");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](7, "ion-content", 5)(8, "ion-card", 6)(9, "ion-badge", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](10);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](11, "br")(12, "img", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](13, "ion-card-content", 9)(14, "ion-label", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](15, "ion-icon", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](16);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](17, "h2", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](18);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](19, DetailSellPage_ion_item_19_Template, 5, 1, "ion-item", 12)(20, DetailSellPage_ion_item_20_Template, 5, 1, "ion-item", 12)(21, DetailSellPage_ion_item_21_Template, 5, 1, "ion-item", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](22, "ion-item", 13)(23, "ion-label", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](24, "Fecha:");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](25, "ion-label", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](26);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](27, "ion-item", 13)(28, "ion-label", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](29, "Monto:");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](30, "ion-label", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](31);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](32, "ion-item", 17)(33, "ion-label", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](34, "Cargo:");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](35, "ion-label", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](36);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](37, "ion-item", 17)(38, "ion-label", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](39, "Abono:");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](40, "ion-label", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](41);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](42, "ion-item", 17)(43, "ion-label", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](44, "Bolsa:");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](45, "ion-label", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](46);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](47, "ion-item", 17)(48, "ion-label", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](49, "Saldo Final:");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](50, "ion-label", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](51);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](52, "ion-item", 13)(53, "ion-label", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](54, "Comisi\u00F3n:");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](55, "ion-label", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](56);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](57, "ion-item", 17)(58, "ion-grid")(59, "ion-row", 4)(60, "ion-col", 18);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](61);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](62, "ion-col", 18);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](63);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](64, "ion-col", 19);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](65);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](66, DetailSellPage_div_66_Template, 5, 3, "div", 20);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](67, "ion-grid", 21)(68, "ion-row")(69, "ion-col", 19)(70, "ion-button", 22);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function DetailSellPage_Template_ion_button_click_70_listener() {
        return ctx.goBack();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](71, "ion-icon", 23);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](72, " Salir ");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()()()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("hidden", ctx.capturando);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](7);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("color", ctx.sale.colorIcon);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx.sale.status);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵpropertyInterpolate"]("src", ctx.sale.logo, _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵsanitizeUrl"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("name", ctx.sale.icon)("color", ctx.sale.colorIcon);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"](" ", ctx.message, " ");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"](" ", ctx.sale.referencia, " ");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx.sale.TransID);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx.sale.folio);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx.sale.pin);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx.sale.fecha);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"]("$", ctx.sale.monto, "");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("hidden", ctx.hiddenss);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"]("$", ctx.sale.cargo, "");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("hidden", ctx.hiddenss);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"]("$", ctx.sale.abono, "");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("hidden", ctx.hiddenss);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx.sale.bolsa);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("hidden", ctx.hiddenss);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"]("$", ctx.sale.saldo_final, "");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"]("$", ctx.sale.comision, "");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("hidden", ctx.hiddenss);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"](" V\u00EDa: ", ctx.sale.via, " ");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"](" Tiempo: ", ctx.sale.timeout, " ");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"](" IP: ", ctx.sale.ip, " ");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx.sale.status == "Exitosa");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("hidden", ctx.capturando);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_10__.NgIf, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonBadge, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonCardContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonToolbar],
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

/***/ }),

/***/ 34868:
/*!********************************************************************!*\
  !*** ./node_modules/@capacitor/filesystem/dist/esm/definitions.js ***!
  \********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   Directory: () => (/* binding */ Directory),
/* harmony export */   Encoding: () => (/* binding */ Encoding),
/* harmony export */   FilesystemDirectory: () => (/* binding */ FilesystemDirectory),
/* harmony export */   FilesystemEncoding: () => (/* binding */ FilesystemEncoding)
/* harmony export */ });
var Directory;
(function (Directory) {
  /**
   * The Documents directory.
   * On iOS it's the app's documents directory.
   * Use this directory to store user-generated content.
   * On Android it's the Public Documents folder, so it's accessible from other apps.
   * It's not accesible on Android 10 unless the app enables legacy External Storage
   * by adding `android:requestLegacyExternalStorage="true"` in the `application` tag
   * in the `AndroidManifest.xml`.
   * On Android 11 or newer the app can only access the files/folders the app created.
   *
   * @since 1.0.0
   */
  Directory["Documents"] = "DOCUMENTS";
  /**
   * The Data directory.
   * On iOS it will use the Documents directory.
   * On Android it's the directory holding application files.
   * Files will be deleted when the application is uninstalled.
   *
   * @since 1.0.0
   */
  Directory["Data"] = "DATA";
  /**
   * The Library directory.
   * On iOS it will use the Library directory.
   * On Android it's the directory holding application files.
   * Files will be deleted when the application is uninstalled.
   *
   * @since 1.1.0
   */
  Directory["Library"] = "LIBRARY";
  /**
   * The Cache directory.
   * Can be deleted in cases of low memory, so use this directory to write app-specific files.
   * that your app can re-create easily.
   *
   * @since 1.0.0
   */
  Directory["Cache"] = "CACHE";
  /**
   * The external directory.
   * On iOS it will use the Documents directory.
   * On Android it's the directory on the primary shared/external
   * storage device where the application can place persistent files it owns.
   * These files are internal to the applications, and not typically visible
   * to the user as media.
   * Files will be deleted when the application is uninstalled.
   *
   * @since 1.0.0
   */
  Directory["External"] = "EXTERNAL";
  /**
   * The external storage directory.
   * On iOS it will use the Documents directory.
   * On Android it's the primary shared/external storage directory.
   * It's not accesible on Android 10 unless the app enables legacy External Storage
   * by adding `android:requestLegacyExternalStorage="true"` in the `application` tag
   * in the `AndroidManifest.xml`.
   * It's not accesible on Android 11 or newer.
   *
   * @since 1.0.0
   */
  Directory["ExternalStorage"] = "EXTERNAL_STORAGE";
})(Directory || (Directory = {}));
var Encoding;
(function (Encoding) {
  /**
   * Eight-bit UCS Transformation Format
   *
   * @since 1.0.0
   */
  Encoding["UTF8"] = "utf8";
  /**
   * Seven-bit ASCII, a.k.a. ISO646-US, a.k.a. the Basic Latin block of the
   * Unicode character set
   * This encoding is only supported on Android.
   *
   * @since 1.0.0
   */
  Encoding["ASCII"] = "ascii";
  /**
   * Sixteen-bit UCS Transformation Format, byte order identified by an
   * optional byte-order mark
   * This encoding is only supported on Android.
   *
   * @since 1.0.0
   */
  Encoding["UTF16"] = "utf16";
})(Encoding || (Encoding = {}));
/**
 * @deprecated Use `Directory`.
 * @since 1.0.0
 */
const FilesystemDirectory = Directory;
/**
 * @deprecated Use `Encoding`.
 * @since 1.0.0
 */
const FilesystemEncoding = Encoding;

/***/ }),

/***/ 63474:
/*!**************************************************************!*\
  !*** ./node_modules/@capacitor/filesystem/dist/esm/index.js ***!
  \**************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   Directory: () => (/* reexport safe */ _definitions__WEBPACK_IMPORTED_MODULE_1__.Directory),
/* harmony export */   Encoding: () => (/* reexport safe */ _definitions__WEBPACK_IMPORTED_MODULE_1__.Encoding),
/* harmony export */   Filesystem: () => (/* binding */ Filesystem),
/* harmony export */   FilesystemDirectory: () => (/* reexport safe */ _definitions__WEBPACK_IMPORTED_MODULE_1__.FilesystemDirectory),
/* harmony export */   FilesystemEncoding: () => (/* reexport safe */ _definitions__WEBPACK_IMPORTED_MODULE_1__.FilesystemEncoding)
/* harmony export */ });
/* harmony import */ var _capacitor_core__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! @capacitor/core */ 14070);
/* harmony import */ var _definitions__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./definitions */ 34868);

const Filesystem = (0,_capacitor_core__WEBPACK_IMPORTED_MODULE_0__.registerPlugin)('Filesystem', {
  web: () => __webpack_require__.e(/*! import() */ "node_modules_capacitor_filesystem_dist_esm_web_js").then(__webpack_require__.bind(__webpack_require__, /*! ./web */ 40936)).then(m => new m.FilesystemWeb())
});



/***/ }),

/***/ 97768:
/*!*******************************************************************!*\
  !*** ./node_modules/capacitor-screenshot/dist/esm/definitions.js ***!
  \*******************************************************************/
/***/ ((__unused_webpack___webpack_module__, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);


/***/ }),

/***/ 85878:
/*!*************************************************************!*\
  !*** ./node_modules/capacitor-screenshot/dist/esm/index.js ***!
  \*************************************************************/
/***/ ((__unused_webpack___webpack_module__, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   Screenshot: () => (/* binding */ Screenshot)
/* harmony export */ });
/* harmony import */ var _capacitor_core__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! @capacitor/core */ 14070);
/* harmony import */ var _definitions__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./definitions */ 97768);

const Screenshot = (0,_capacitor_core__WEBPACK_IMPORTED_MODULE_0__.registerPlugin)('Screenshot', {
  web: () => __webpack_require__.e(/*! import() */ "node_modules_capacitor-screenshot_dist_esm_web_js").then(__webpack_require__.bind(__webpack_require__, /*! ./web */ 41860)).then(m => new m.ScreenshotWeb())
});



/***/ })

}]);
//# sourceMappingURL=src_app_pages_reports_detail-sell_detail-sell_module_ts.js.map