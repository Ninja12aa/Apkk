"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_printers_print_print_module_ts"],{

/***/ 51297:
/*!**************************************************************!*\
  !*** ./src/app/pages/printers/print/print-routing.module.ts ***!
  \**************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   PrintPageRoutingModule: () => (/* binding */ PrintPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _print_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./print.page */ 45603);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _PrintPageRoutingModule;




const routes = [{
  path: '',
  component: _print_page__WEBPACK_IMPORTED_MODULE_0__.PrintPage
}];
class PrintPageRoutingModule {}
_PrintPageRoutingModule = PrintPageRoutingModule;
_PrintPageRoutingModule.ɵfac = function PrintPageRoutingModule_Factory(t) {
  return new (t || _PrintPageRoutingModule)();
};
_PrintPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _PrintPageRoutingModule
});
_PrintPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](PrintPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 6680:
/*!******************************************************!*\
  !*** ./src/app/pages/printers/print/print.module.ts ***!
  \******************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   PrintPageModule: () => (/* binding */ PrintPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _print_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./print-routing.module */ 51297);
/* harmony import */ var _print_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./print.page */ 45603);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _PrintPageModule;




class PrintPageModule {}
_PrintPageModule = PrintPageModule;
_PrintPageModule.ɵfac = function PrintPageModule_Factory(t) {
  return new (t || _PrintPageModule)();
};
_PrintPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _PrintPageModule
});
_PrintPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _print_routing_module__WEBPACK_IMPORTED_MODULE_1__.PrintPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](PrintPageModule, {
    declarations: [_print_page__WEBPACK_IMPORTED_MODULE_2__.PrintPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _print_routing_module__WEBPACK_IMPORTED_MODULE_1__.PrintPageRoutingModule]
  });
})();

/***/ }),

/***/ 45603:
/*!****************************************************!*\
  !*** ./src/app/pages/printers/print/print.page.ts ***!
  \****************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   PrintPage: () => (/* binding */ PrintPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/app/pages/printers/printer/printer-commands */ 87811);
/* harmony import */ var src_app_services_numberstring_numberstring__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/app/services/numberstring/numberstring */ 450);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! ../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var src_app_pages_printers_printer_printer_android__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/pages/printers/printer/printer_android */ 68312);
/* harmony import */ var _services_utils_common_utils__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! ../../../services/utils/common-utils */ 31860);

var _PrintPage;








const _c0 = ["pwifi"];
const _c1 = ["pblue"];
let EscPosEncoder = __webpack_require__(/*! esc-pos-encoder */ 80010);
let encoder = new EscPosEncoder();
class PrintPage {
  constructor(storage, authService, navCtrl, loadingCtrl, printer, commonUtils) {
    this.storage = storage;
    this.authService = authService;
    this.navCtrl = navCtrl;
    this.loadingCtrl = loadingCtrl;
    this.printer = printer;
    this.commonUtils = commonUtils;
    this.sale = {};
    this.sum = 0.0;
    this.statusPrint = 'Imprimiendo...';
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        console.log("Iniciando controlador print");
        const infoApp = yield _this.authService.getInfoApp();
        if (infoApp) _this.dominio = infoApp.dominio;
        //obtenemos datos para imprimir y revisamos si el bluetooth esta activo
        const [device, data, isEnabled] = yield Promise.all([_this.storage.get("printerData"), _this.storage.get("printData"), _this.checkBluetoothEnabled()]);
        //si no esta activo el bluetooth lo activamos
        if (!isEnabled) {
          const res = yield _this.enableBT();
          if (!res) {
            _this.commonUtils.mensajeAlert('Error', 'Es necesario activar el bluetooth para imprimir.', '/detail-sell');
            return;
          }
        }
        console.log("Datos para imprimir::: ", data);
        _this.device = device;
        _this.sale = data.sale;
        _this.origin = data.origin;
        yield _this.getImprimir();
      } catch (error) {
        console.error('Err:', error);
        _this.commonUtils.mensajeAlert('Error', '¡Hubo un error al imprimir intenta de nuevo!.', '/detail-sell');
      }
    })();
  }
  checkBluetoothEnabled() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        yield _this2.printer.isEnabled();
        return true;
      } catch (error) {
        console.error('Err:', error);
        return false;
      }
    })();
  }
  enableBT() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        yield _this3.printer.enable();
        return true;
      } catch (error) {
        console.error('Err:', error);
        return false;
      }
    })();
  }
  getImprimir() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log("OBTENIENDO DATOS PARA IMPRIMIR");
      // Los textos del ticket llegan de getReImprimir con un prefijo de 15 caracteres (así se recortan desde
      // 2024-11) y un renglón por salto de línea o «|». Se quitan los renglones vacíos del principio y del final.
      const cleanAndSplitTicketData = data => {
        const renglones = String(data || '').substring(15).replace(/(\r\n|\n|\r)/gm, "|").split("|").map(renglon => renglon.trimEnd());
        while (renglones.length && !renglones[0].trim()) renglones.shift();
        while (renglones.length && !renglones[renglones.length - 1].trim()) renglones.pop();
        return renglones;
      };
      const {
        ticket_header,
        ticket_carrier,
        ticket_footer
      } = _this4.sale;
      const existTicket = ticket_header || ticket_carrier || ticket_footer;
      if (existTicket) {
        _this4.ticket_headerPipe = cleanAndSplitTicketData(ticket_header);
        _this4.ticket_carrierPipe = cleanAndSplitTicketData(ticket_carrier);
        _this4.ticket_footerPipe = cleanAndSplitTicketData(ticket_footer);
      } else {
        try {
          const [key, nip] = yield Promise.all([_this4.storage.get('key'), _this4.storage.get('nipc')]);
          const res = yield _this4.authService.postData(`key=${key}&nip=${nip}&transID=${_this4.sale.TransID}`, 'getReImprimir');
          console.log("Respuesta getReImprimir::: ", res);
          _this4.ticket_headerPipe = cleanAndSplitTicketData(res.ticket_header);
          _this4.ticket_carrierPipe = cleanAndSplitTicketData(res.ticket_carrier);
          _this4.ticket_footerPipe = cleanAndSplitTicketData(res.ticket_footer);
        } catch (error) {
          console.error('Err:', error);
          _this4.prepareToPrint();
          return;
        }
      }
      console.log("HEADER::: ", _this4.ticket_headerPipe);
      console.log("CARRIER::: ", _this4.ticket_carrierPipe);
      console.log("FOOTER::: ", _this4.ticket_footerPipe);
      _this4.prepareToPrint();
    })();
  }
  //organiza data segun origen y datos para imprimir
  prepareToPrint() {
    console.log("PREPARANDO DATOS PARA IMPRIMIR");
    const result = encoder.initialize();
    const a = +parseFloat(this.sale.monto.replace(/,/g, ''));
    const c = +parseFloat(this.sale.comision.replace(/,/g, ''));
    this.sum = a + c;
    /* const addCommas = (value = 0, fixed = 0) => value.toFixed(fixed).replace(/./g, (c, i, a) => {
      return i && c !== '.' && ((a.length - i) % 3) === 0 ? ',' + c : c;
    }); */
    let total = this.sum.toString();
    let total2 = parseFloat(total).toFixed(2);
    let cantidadString = (0,src_app_services_numberstring_numberstring__WEBPACK_IMPORTED_MODULE_2__.NumberAsString)(this.sum, true, 'PESOS');
    result.codepage('cp936').align('center').raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.TEXT_FORMAT.TXT_NORMAL).raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.TEXT_FORMAT.TXT_ALIGN_CT);
    // Todos los renglones de cada bloque: antes solo salían 3 del encabezado y 1 de la compañía y del pie
    // («no se imprime el ticket completo»). Punto de Venta imprime los bloques completos.
    this.renglones(result, this.ticket_headerPipe);
    if (this.origin == 'detail') {
      result.newline().raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.TEXT_FORMAT.TXT_2HEIGHT).line('=== REIMPRESION ===').raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.TEXT_FORMAT.TXT_NORMAL).raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.TEXT_FORMAT.TXT_ALIGN_CT);
    }
    result.text(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.HORIZONTAL_LINE.HR_58MM).newline().raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.TEXT_FORMAT.TXT_ALIGN_CT).raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.TEXT_FORMAT.TXT_2HEIGHT).line(this.sale.status).raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.TEXT_FORMAT.TXT_NORMAL).raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.TEXT_FORMAT.TXT_ALIGN_LT).line('Fecha:       ' + this.sale.fecha).line('TransID:     ' + this.sale.TransID).line('Folio:       ' + this.sale.folio).line('Carrier:     ' + this.sale.carrier).line('Referencia:  ' + this.sale.referencia).line('Monto:       $' + this.sale.monto).line('Comision:    $' + this.sale.comision);
    if (this.sale.pin && this.sale.pin != "") {
      result.line('Pin:         ' + this.sale.pin);
    }
    result.raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.TEXT_FORMAT.TXT_ALIGN_CT).line(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.HORIZONTAL_LINE.HR_58MM).raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.TEXT_FORMAT.TXT_ALIGN_RT).line('Total:    $' + total2).raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.TEXT_FORMAT.TXT_ALIGN_LT).line(cantidadString + ' 00/100 M.N.').raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.TEXT_FORMAT.TXT_ALIGN_CT).line(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.HORIZONTAL_LINE.HR_58MM).raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.TEXT_FORMAT.TXT_ALIGN_LT);
    this.renglones(result, this.ticket_carrierPipe);
    result.newline().raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.TEXT_FORMAT.TXT_ALIGN_CT);
    this.renglones(result, this.ticket_footerPipe);
    result.newline()
    // Dominio empresa
    // .text(this.dominio.toUpperCase())
    // .newline()
    .raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.TEXT_FORMAT.TXT_NORMAL).raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.TEXT_FORMAT.TXT_ALIGN_CT).text(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.HORIZONTAL_LINE.HR_58MM).newline().newline().newline().newline().raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_1__.commands.PAPER.PAPER_FULL_CUT);
    this.imprimirTicket(result.encode());
  }
  /** Imprime cada renglón de un bloque del ticket (encabezado, compañía o pie). */
  renglones(result, renglones = []) {
    for (const renglon of renglones || []) result.line(renglon);
  }
  /**
   * funcion para imprimir ticket
   * @param data formato de datos para imprimir
   */
  imprimirTicket(data) {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const load = yield _this5.loadingCtrl.create({
        message: 'Imprimiendo...',
        spinner: 'bubbles'
      });
      load.present();
      console.log("Mandando a imprimir::: ", _this5.device);
      console.log("Data a imprimir::: ", data);
      try {
        const resPrint = yield _this5.printer.print(_this5.device.selectedPrinter.address, data);
        console.log("Status print ", resPrint);
        if (!resPrint) {
          _this5.statusPrint = 'Hubo un error al imprimir';
          _this5.commonUtils.mensajeAlert('Error', '¡Hubo un error al imprimir intenta de nuevo!.', '/detail-sell');
        } else {
          _this5.statusPrint = 'Impresión exitosa';
          _this5.commonUtils.mensajeAlert('Exito', '¡Impresión exitosa!.', '/detail-sell');
        }
        load.dismiss();
      } catch (error) {
        console.error("Error imprimirTicket:", error);
        load.dismiss();
        _this5.commonUtils.mensajeAlert('Error', '¡Hubo un error al imprimir intenta de nuevo!.', '/detail-sell');
      }
    })();
  }
  goBack() {
    this.navCtrl.navigateRoot('/detail-sell');
  }
}
_PrintPage = PrintPage;
_PrintPage.ɵfac = function PrintPage_Factory(t) {
  return new (t || _PrintPage)(_angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](src_app_pages_printers_printer_printer_android__WEBPACK_IMPORTED_MODULE_5__.PrinterProvider), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_6__.commonUtilsProvider));
};
_PrintPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdefineComponent"]({
  type: _PrintPage,
  selectors: [["app-print"]],
  viewQuery: function PrintPage_Query(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵviewQuery"](_c0, 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵviewQuery"](_c1, 5);
    }
    if (rf & 2) {
      let _t;
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵloadQuery"]()) && (ctx.pwifi = _t.first);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵloadQuery"]()) && (ctx.pblue = _t.first);
    }
  },
  decls: 16,
  vars: 1,
  consts: [["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "/detail-sell", "text", ""], [1, "ion-text-md-center"], [1, "pt-home"], [1, "ion-text-center", "pt-2", "margin-sm-2"], [1, "ion-text-center", "u-fs-small-center"], [1, "ion-text-center"], ["size", "12"], ["size", "large", "expand", "block", 3, "click"], ["name", "arrow-back-outline"]],
  template: function PrintPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 0)(2, "ion-buttons", 1);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](3, "ion-back-button", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](4, "ion-title", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](5, "Impresion de ticket");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](6, "ion-content", 4)(7, "ion-card", 5)(8, "ion-label", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](9);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](10, "ion-grid", 7)(11, "ion-row")(12, "ion-col", 8)(13, "ion-button", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function PrintPage_Template_ion_button_click_13_listener() {
        return ctx.goBack();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](14, "ion-icon", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](15, " Regresar ");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()()()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](9);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"](" ", ctx.statusPrint, " ");
    }
  },
  dependencies: [_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonBackButton],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ }),

/***/ 450:
/*!*******************************************************!*\
  !*** ./src/app/services/numberstring/numberstring.ts ***!
  \*******************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   NumberAsString: () => (/* binding */ NumberAsString)
/* harmony export */ });
const Unidades = num => {
  switch (num) {
    case 1:
      return 'UN';
    case 2:
      return 'DOS';
    case 3:
      return 'TRES';
    case 4:
      return 'CUATRO';
    case 5:
      return 'CINCO';
    case 6:
      return 'SEIS';
    case 7:
      return 'SIETE';
    case 8:
      return 'OCHO';
    case 9:
      return 'NUEVE';
    default:
      return '';
  }
};
const Decenas = num => {
  let decena = Math.floor(num / 10);
  let unidad = num - decena * 10;
  switch (decena) {
    case 1:
      switch (unidad) {
        case 0:
          return 'DIEZ';
        case 1:
          return 'ONCE';
        case 2:
          return 'DOCE';
        case 3:
          return 'TRECE';
        case 4:
          return 'CATORCE';
        case 5:
          return 'QUINCE';
        default:
          return 'DIECI' + Unidades(unidad);
      }
    case 2:
      switch (unidad) {
        case 0:
          return 'VEINTE';
        default:
          return 'VEINTI' + Unidades(unidad);
      }
    case 3:
      return DecenasY('TREINTA', unidad);
    case 4:
      return DecenasY('CUARENTA', unidad);
    case 5:
      return DecenasY('CINCUENTA', unidad);
    case 6:
      return DecenasY('SESENTA', unidad);
    case 7:
      return DecenasY('SETENTA', unidad);
    case 8:
      return DecenasY('OCHENTA', unidad);
    case 9:
      return DecenasY('NOVENTA', unidad);
    case 0:
      return Unidades(unidad);
  }
};
const DecenasY = (strSin, numUnidades) => numUnidades > 0 ? strSin + ' Y ' + Unidades(numUnidades) : strSin;
const Centenas = num => {
  let centenas = Math.floor(num / 100);
  let decenas = num - centenas * 100;
  switch (centenas) {
    case 1:
      if (decenas > 0) return 'CIENTO ' + Decenas(decenas);
      return 'CIEN';
    case 2:
      return 'DOSCIENTOS ' + Decenas(decenas);
    case 3:
      return 'TRESCIENTOS ' + Decenas(decenas);
    case 4:
      return 'CUATROCIENTOS ' + Decenas(decenas);
    case 5:
      return 'QUINIENTOS ' + Decenas(decenas);
    case 6:
      return 'SEISCIENTOS ' + Decenas(decenas);
    case 7:
      return 'SETECIENTOS ' + Decenas(decenas);
    case 8:
      return 'OCHOCIENTOS ' + Decenas(decenas);
    case 9:
      return 'NOVECIENTOS ' + Decenas(decenas);
    default:
      return Decenas(decenas);
  }
};
const Seccion = (num, divisor, strSingular, strPlural) => {
  let cientos = Math.floor(num / divisor);
  let resto = num - cientos * divisor;
  let letras = '';
  if (cientos > 0) {
    letras = cientos > 1 ? Centenas(cientos) + ' ' + strPlural : strSingular;
  } else {
    letras = strSingular;
  }
  if (resto > 0) {
    letras += '';
  }
  return letras;
};
const Miles = num => {
  let divisor = 1000;
  let cientos = Math.floor(num / divisor);
  let resto = num - cientos * divisor;
  let strMiles = Seccion(num, divisor, 'UN MIL', 'MIL');
  let strCentenas = Centenas(resto);
  return strMiles == '' || cientos === 0 ? strCentenas : strMiles + ' ' + strCentenas;
};
const Millones = num => {
  let divisor = 1000000;
  let cientos = Math.floor(num / divisor);
  let resto = num - cientos * divisor;
  let strMillones = Seccion(num, divisor, millon(num, true), millon(num, false));
  let strMiles = Miles(resto);
  return strMillones == '' || cientos === 0 ? strMiles : strMillones + ' ' + strMiles;
};
const millon = (num, singular) => {
  let letraMillon = singular ? 'UN MILLON' : 'MILLONES';
  if (num % 1000000 == 0) {
    letraMillon = letraMillon + ' DE';
  }
  return letraMillon;
};
const NumberAsString = (num, centavos = false, currency) => {
  currency = currency || {};
  let data = {
    numero: num,
    enteros: Math.floor(num),
    centavos: centavos ? Math.round(num * 100) - Math.floor(num) * 100 : 0,
    letrasCentavos: '',
    letrasMonedaPlural: currency.plural || 'PESOS',
    letrasMonedaSingular: currency.singular || 'PESO',
    letrasMonedaCentavoPlural: currency.centPlural || 'CENTAVOS',
    letrasMonedaCentavoSingular: currency.centSingular || 'CENTAVO'
  };
  if (data.centavos > 0) {
    let centavos = data.centavos == 1 ? Millones(data.centavos) + ' ' + data.letrasMonedaCentavoSingular : Millones(data.centavos) + ' ' + data.letrasMonedaCentavoPlural;
    data.letrasCentavos = 'CON ' + centavos;
  }
  if (data.enteros == 0) {
    return 'CERO ' + data.letrasMonedaPlural + ' ' + data.letrasCentavos;
  }
  if (data.enteros == 1) {
    return Millones(data.enteros) + ' ' + data.letrasMonedaSingular + ' ' + data.letrasCentavos;
  } else {
    return Millones(data.enteros) + ' ' + data.letrasMonedaPlural + ' ' + data.letrasCentavos;
  }
};

/***/ })

}]);
//# sourceMappingURL=src_app_pages_printers_print_print_module_ts.js.map