"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_printers_printer-form_printer-form_module_ts"],{

/***/ 55181:
/*!****************************************************************************!*\
  !*** ./src/app/pages/printers/printer-form/printer-form-routing.module.ts ***!
  \****************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   PrinterFormPageRoutingModule: () => (/* binding */ PrinterFormPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _printer_form_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./printer-form.page */ 26015);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _PrinterFormPageRoutingModule;




const routes = [{
  path: '',
  component: _printer_form_page__WEBPACK_IMPORTED_MODULE_0__.PrinterFormPage
}];
class PrinterFormPageRoutingModule {}
_PrinterFormPageRoutingModule = PrinterFormPageRoutingModule;
_PrinterFormPageRoutingModule.ɵfac = function PrinterFormPageRoutingModule_Factory(t) {
  return new (t || _PrinterFormPageRoutingModule)();
};
_PrinterFormPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _PrinterFormPageRoutingModule
});
_PrinterFormPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](PrinterFormPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 62644:
/*!********************************************************************!*\
  !*** ./src/app/pages/printers/printer-form/printer-form.module.ts ***!
  \********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   PrinterFormPageModule: () => (/* binding */ PrinterFormPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _printer_form_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./printer-form-routing.module */ 55181);
/* harmony import */ var _printer_form_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./printer-form.page */ 26015);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _PrinterFormPageModule;




class PrinterFormPageModule {}
_PrinterFormPageModule = PrinterFormPageModule;
_PrinterFormPageModule.ɵfac = function PrinterFormPageModule_Factory(t) {
  return new (t || _PrinterFormPageModule)();
};
_PrinterFormPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _PrinterFormPageModule
});
_PrinterFormPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _printer_form_routing_module__WEBPACK_IMPORTED_MODULE_1__.PrinterFormPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](PrinterFormPageModule, {
    declarations: [_printer_form_page__WEBPACK_IMPORTED_MODULE_2__.PrinterFormPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _printer_form_routing_module__WEBPACK_IMPORTED_MODULE_1__.PrinterFormPageRoutingModule]
  });
})();

/***/ }),

/***/ 26015:
/*!******************************************************************!*\
  !*** ./src/app/pages/printers/printer-form/printer-form.page.ts ***!
  \******************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   PrinterFormPage: () => (/* binding */ PrinterFormPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var rxjs__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! rxjs */ 10819);
/* harmony import */ var rxjs_operators__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! rxjs/operators */ 33900);
/* harmony import */ var _environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../../../../environments/environment */ 45312);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/app/pages/printers/printer/printer-commands */ 87811);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! ../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var src_app_pages_printers_printer_printer_android__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/pages/printers/printer/printer_android */ 68312);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! @angular/common */ 60316);

var _PrinterFormPage;













const _c0 = ["pwifi"];
const _c1 = ["pblue"];
const _c2 = () => ({
  standalone: true
});
function PrinterFormPage_ion_col_12_div_1_Template(rf, ctx) {
  if (rf & 1) {
    const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "div")(1, "ion-button", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function PrinterFormPage_ion_col_12_div_1_Template_ion_button_click_1_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r1);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r1.BlueAndroidConfig());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](2, "ion-icon", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](3, "Activar Bluetooth ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
}
function PrinterFormPage_ion_col_12_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-col", 9);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](1, PrinterFormPage_ion_col_12_div_1_Template, 4, 0, "div", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r1.is_android);
  }
}
function PrinterFormPage_ion_note_19_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-note", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1, "Seleccionado : ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](2, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](3, " Ninguno");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
}
function PrinterFormPage_ion_note_20_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-note", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1, "Seleccionado : ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](2, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate"](ctx_r1.selectedPrinter.name);
  }
}
let EscPosEncoder = __webpack_require__(/*! esc-pos-encoder */ 80010);
let encoder = new EscPosEncoder();
class PrinterFormPage {
  constructor(storage, authService, alertCtrl, navCtrl, loadingCtrl, toastController, platform, printer, commonUtils) {
    this.storage = storage;
    this.authService = authService;
    this.alertCtrl = alertCtrl;
    this.navCtrl = navCtrl;
    this.loadingCtrl = loadingCtrl;
    this.toastController = toastController;
    this.platform = platform;
    this.printer = printer;
    this.commonUtils = commonUtils;
    this.destroy$ = new rxjs__WEBPACK_IMPORTED_MODULE_8__.Subject();
    this.isDisabled = true;
    this.isDisabled1 = false;
    this.isChecked = false;
    this.date = new Date().toISOString();
    this.printerData = {
      "printerExist": "",
      "printerName": "Impresora",
      "typePrinter": "",
      "autoprint": true,
      "date": "",
      "selectedPrinter": {
        "id": "",
        "name": "",
        "address": "",
        "class": ""
      }
    };
    this.hiddenTxt = true;
    this.blueCardHidden = true;
    this.blueCardHidden2 = true;
    this.myInputs = [];
    this.idPrinter = null;
    this.inputData = {};
    this.bt_enable = false;
    this.is_android = false;
    this.application = _environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
    this.platform.ready().then(readySource => {
      console.log('Platform ready from', readySource);
      if (this.platform.is('android')) {
        this.is_android = true;
        this.printer.getPermission().then(result => {
          if (!result) {
            commonUtils.mensajeAlert("Permisos denegados", "Es necesario activar los permisos de Bluetooth en su equipo para utilizar esta opción");
            return;
          }
        }).catch(err => {
          console.error("Error en permisos", err);
          const message = err.message || 'Error inesperado en solicitud de permisos, intente de nuevo';
          commonUtils.mensajeAlert("Error en permisos", message);
          this.bt_enable = false;
          return;
        });
        this.printer.isEnabled().then(data => {
          this.bt_enable = true;
          console.log("WWWWWWWWW----- Bluetooth is enabled");
        }).catch(err => {
          this.bt_enable = false;
          this.commonUtils.mensajeAlert("Bluetooth desactivado", "Es necesario activar primero el Bluetooth en su equipo para utilizar esta opción");
          // this.navCtrl.navigateRoot('/printers');
          console.error("The user did *not* enable Bluetooth", err);
        });
      }
    });
    this.authService.getInfoApp().then(infoApp => {
      this.dominio = infoApp.dominio;
    });
    this.storage.get('printerData').then(data => {
      if (data) {
        console.log('PrinterData del storage proter-form', data);
        this.printerData = data;
      }
    });
  }
  saveprinter() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this.printerData.typePrinter = 'Bluetooth';
      _this.hiddenTxt = true;
      _this.blueCardHidden = false;
      if (!_this.selectedPrinter || _this.printerData.typePrinter == "") {
        _this.commonUtils.mensajeAlert('Campos vacíos', 'Llena el formulario');
      } else if (_this.printerData.printerName.length < 3) {
        _this.commonUtils.mensajeAlert('El nombre de la impresora debe tener minimo 3 caracteres', 'Llena el formulario');
      } else if (_this.printerData.printerExist == false) {
        _this.commonUtils.mensajeAlert('Validación', 'Seleccione un dispositivo Bluetooth. Si no aparece en la lista, emparéjelo desde los ajustes de Bluetooth del teléfono y luego elíjalo con el botón Seleccionar.');
      } else {
        yield _this.storage.remove('printerData');
        _this.printerData.date = _this.date;
        _this.printerData.printerExist = true;
        if (_this.isDisabled1 == true) _this.printerData.autoprint = false;
        if (_this.printerData.typePrinter == "Bluetooth") {
          _this.printerData.selectedPrinter.id = _this.selectedPrinter.id;
          _this.printerData.selectedPrinter.name = _this.selectedPrinter.name;
          _this.printerData.selectedPrinter.address = _this.selectedPrinter.address;
          _this.printerData.selectedPrinter.class = _this.selectedPrinter.class;
          yield _this.storage.set('printerData', _this.printerData);
          _this.presentToast();
          _this.goToPrinters();
        } else if (_this.printerData.typePrinter == "Wifi") {
          yield _this.storage.set('printerData', _this.printerData);
          _this.presentToast();
          _this.goToPrinters();
        }
      }
    })();
  }
  presentToast() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const toast = yield _this2.toastController.create({
        message: 'Tu configuracion se guardó',
        duration: 3000
      });
      toast.present();
    })();
  }
  goToPrinters() {
    this.navCtrl.navigateRoot('/printers');
  }
  key1(ev) {
    const value = ev.target.value;
    if (value.length > 2) {
      this.isDisabled = false;
      this.isDisabled1 = false;
      this.isChecked = false;
      if (this.printerData.typePrinter == "Wifi") this.isDisabled1 = true;else this.isDisabled1 = false;
    } else this.isDisabled = true;
  }
  BlueAndroidConfig() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        yield _this3.printer.enable();
        _this3.bt_enable = true;
        console.log("YYYYYYYY----- Bluetooth is enabled");
      } catch (error) {
        console.error("Error en activación de Bluetooth", error);
        _this3.bt_enable = false;
        console.log("YYYYYYYY----- The user did *not* enable Bluetooth");
      }
    })();
  }
  selectPrinterBounded() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this4.bt_enable = yield _this4.printer.isEnabled().then(() => true, () => false);
      const loading = yield _this4.loadingCtrl.create({
        message: 'Buscando Dispositivos...',
        spinner: 'bubbles'
      });
      loading.present();
      if (_this4.bt_enable) {
        if (_this4.platform.is('ios')) {
          // let parametros = {
          //     "services": [
          //     ],
          //     "allowDuplicates": false,
          //     "scanMode": this.bluetoothle.SCAN_MODE_LOW_LATENCY,
          //     "matchMode": this.bluetoothle.MATCH_MODE_AGGRESSIVE,
          //     "matchNum": this.bluetoothle.MATCH_NUM_MAX_ADVERTISEMENT,
          //     "callbackType": this.bluetoothle.CALLBACK_TYPE_ALL_MATCHES,
          // };
          // //this.bluetoothle.startScan(startScanSuccess, startScanError, params);
          // this.bluetoothle.startScan(parametros).subscribe(async (datalist) => {
          //     console.log("Lista de dispositivos BT");
          //     console.log(datalist.advertisement);
          //     //this.createInputs(datalist.advertisement);
          //     loading.dismiss();
          // }, async err => {
          //     console.log("Error en listado", err);
          //     loading.dismiss();
          // });
          // // let params = [];
          // // this.bluetoothle.discover(params).then( async (datalist) => {
          // //     console.log("Lista de dispositivos::.", datalist);
          // // }, async err => {
          // //     console.log("Error en listado", err);
          // //     loading.dismiss();
          // // });
        } else {
          try {
            const datalist = yield _this4.printer.list();
            console.log("TTTTTTTTT Listado de equipos", datalist);
            if (JSON.stringify(datalist) === '[]') {
              loading.dismiss();
              _this4.commonUtils.mensajeAlert('Dispositivos', 'No hay dispositivos vinculados');
            } else {
              _this4.createInputs(datalist);
              console.log("CreandoListBT::.", datalist);
              loading.dismiss();
            }
          } catch (error) {
            console.error('Error en Listado', error);
            loading.dismiss();
            _this4.commonUtils.mensajeAlert('Error', `Error: ${error} - Error al obtener dispositivos`);
          }
        }
      } else {
        loading.dismiss();
        const toast = yield _this4.toastController.create({
          message: 'El Bluetooth no se encuentra activado',
          duration: 2500
        });
        toast.present();
      }
    })();
  }
  createInputs(datalist) {
    const devicelist = [];
    if (datalist === "" || datalist === null || datalist === undefined || datalist.length === 0) {
      devicelist.push({
        message: 'No hay dispositivos cerca'
      });
    } else {
      for (let i = 0; i < datalist.length; i++) {
        if (datalist[i].name == null || datalist[i].name == "" || datalist[i].name == undefined) {
          datalist[i].name = "Sin nombre";
          devicelist.push({
            type: 'radio',
            label: `${datalist[i].name} (${datalist[i].id})`,
            value: {
              "id": datalist[i].id,
              "name": datalist[i].name,
              "address": datalist[i].id,
              "class": datalist[i].class
            },
            checked: false
          });
        } else {
          devicelist.push({
            type: 'radio',
            label: `${datalist[i].name} (${datalist[i].id})`,
            value: {
              "id": datalist[i].id,
              "name": datalist[i].name,
              "address": datalist[i].id,
              "class": datalist[i].class
            },
            checked: false
          });
        }
      }
    }
    this.presentAlertCheckbox(devicelist);
    return devicelist;
  }
  presentAlertCheckbox(devicelist) {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log('lista de dospositivos::::::::::::::', devicelist);
      const alert = yield _this5.alertCtrl.create({
        message: "Dispositivos",
        inputs: devicelist,
        buttons: [{
          text: 'Cancelar',
          role: 'cancel'
        }, {
          text: 'Conectar',
          handler: function () {
            var _ref = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (data) {
              if (data) {
                const loading = yield _this5.loadingCtrl.create({
                  message: 'Conectando...',
                  spinner: 'bubbles'
                });
                loading.present();
                console.log('Data seleccionada: ', JSON.stringify(data));
                _this5.printer.connect(data.id).pipe((0,rxjs_operators__WEBPACK_IMPORTED_MODULE_9__.takeUntil)(_this5.destroy$)).subscribe(subsData => {
                  _this5.idPrinter = data.id;
                  console.log('id de la impresora:::::', _this5.idPrinter);
                  console.log('subdata::::::::::', subsData);
                  _this5.selectedPrinter = data;
                  _this5.blueCardHidden2 = false;
                  _this5.printerData.printerExist = true;
                  loading.dismiss();
                }, /*#__PURE__*/function () {
                  var _ref2 = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (err) {
                    console.error('Error en conexión', err);
                    loading.dismiss();
                    _this5.commonUtils.mensajeAlert('Error de Conexión', 'No se pudo establecer la conexión con el dispositivo');
                  });
                  return function (_x2) {
                    return _ref2.apply(this, arguments);
                  };
                }());
              }
            });
            return function handler(_x) {
              return _ref.apply(this, arguments);
            };
          }()
        }]
      });
      alert.present();
    })();
  }
  ngOnDestroy() {
    this.destroy$.next();
    this.destroy$.complete();
    this.printer.disconnect();
  }
  imprimirTicket(data) {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const load = yield _this6.loadingCtrl.create({
        message: 'Imprimiendo...',
        spinner: 'bubbles'
      });
      try {
        load.present();
        _this6.receipt = data;
        const device = yield _this6.storage.get('printerData');
        const print = device ? device.selectedPrinter : _this6.selectedPrinter;
        const diff = yield _this6.printer.print(print.address, _this6.receipt);
        load.dismiss();
        if (!diff) _this6.commonUtils.mensajeAlert('Error', '¡Hubo un error al imprimir intenta de nuevo!.');
      } catch (error) {
        console.error(error);
        load.dismiss();
        _this6.commonUtils.mensajeAlert('Error', '¡Hubo un error al imprimir intenta de nuevo!.');
      }
    })();
  }
  prepareToPrint() {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log('dentro del metodo ticket de prubas form');
      console.log("data selectedPrinter", _this7.selectedPrinter);
      if (_this7.selectedPrinter == null) {
        _this7.commonUtils.mensajeAlert('Validación', 'Aun No Tiene Un Dispositivo Seleccionado Para La Prueba.');
      } else {
        let data = {
          title: "Impresion de",
          title2: "Prueba",
          text: 'Su Impresora Esta Lista'
        };
        if (!data.title) data.title = 'Venta';
        const result = encoder.initialize();
        result.codepage('cp936').align('center').raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_2__.commands.TEXT_FORMAT.TXT_2WIDTH).line(data.title).raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_2__.commands.TEXT_FORMAT.TXT_2WIDTH).line(data.title2).raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_2__.commands.TEXT_FORMAT.TXT_NORMAL).text(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_2__.commands.HORIZONTAL_LINE.HR_58MM).newline().raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_2__.commands.TEXT_FORMAT.TXT_ALIGN_LT).text(data.text).newline().raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_2__.commands.TEXT_FORMAT.TXT_ALIGN_CT).text(data.text).newline().raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_2__.commands.TEXT_FORMAT.TXT_ALIGN_RT).text(data.text).newline().newline().raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_2__.commands.TEXT_FORMAT.TXT_ALIGN_RT).text('!"#$%&()*+,-./0123456789:;<=>?').newline().raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_2__.commands.TEXT_FORMAT.TXT_ALIGN_RT).text('@ABCDEFGHIJKMNÑOPQRSTUVWXYZ[^]').newline().raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_2__.commands.TEXT_FORMAT.TXT_ALIGN_RT).text('¨abcdefghijkmnñopqrstuvwxyz{"}þ').newline().raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_2__.commands.TEXT_FORMAT.TXT_ALIGN_CT).text(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_2__.commands.HORIZONTAL_LINE.HR_58MM).newline().raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_2__.commands.TEXT_FORMAT.TXT_4SQUARE).raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_2__.commands.TEXT_FORMAT.TXT_ALIGN_CT).text((_this7.dominio || '').toUpperCase()).newline().raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_2__.commands.TEXT_FORMAT.TXT_NORMAL).raw(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_2__.commands.TEXT_FORMAT.TXT_ALIGN_CT).text(src_app_pages_printers_printer_printer_commands__WEBPACK_IMPORTED_MODULE_2__.commands.HORIZONTAL_LINE.HR_58MM).newline().newline().newline();
        _this7.imprimirTicket(result.encode());
      }
    })();
  }
  ngOnInit() {
    this.cambiarform = new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormGroup({
      printerName: new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.minLength(3), _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.maxLength(30), _angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.pattern(this.commonUtils.nonWhitespaceRegExp)]),
      typePrinter: new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_10__.Validators.required]),
      date: new _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControl('', [])
    });
  }
}
_PrinterFormPage = PrinterFormPage;
_PrinterFormPage.ɵfac = function PrinterFormPage_Factory(t) {
  return new (t || _PrinterFormPage)(_angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_12__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_11__.ToastController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_12__.Platform), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](src_app_pages_printers_printer_printer_android__WEBPACK_IMPORTED_MODULE_5__.PrinterProvider), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_6__.commonUtilsProvider));
};
_PrinterFormPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdefineComponent"]({
  type: _PrinterFormPage,
  selectors: [["app-printer-form"]],
  viewQuery: function PrinterFormPage_Query(rf, ctx) {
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
  decls: 46,
  vars: 11,
  consts: [["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "", "text", "", 3, "click"], [1, "ion-text-md-center"], [1, "pt-home"], ["id", "printerForm", 1, "margin-sm", 3, "ngSubmit", "formGroup"], [1, "nobg"], ["fixed", ""], ["size", "12", 4, "ngIf"], ["size", "12"], ["expand", "block", "size", "default", "fill", "outline", 3, "click"], ["name", "link-outline", "is-active", "false", 1, "me-2"], [1, "nobg", "ion-text-center"], ["color", "primary", "class", "fs-13", 4, "ngIf"], ["color", "primary", 4, "ngIf"], [1, "nobg", 2, "display", "none"], ["name", "print", "slot", "start", "color", "tertiary"], ["aria-label", "Nombre de impresora", "formControlName", "printerName", "type", "text", "name", "printerName", "value", "", 1, "inputs", 2, "font-size", "110% !important", "font-weight", "bold", "align-content", "center", 3, "keyup"], [3, "hidden"], ["type", "button", "outline", "", "block", "", "round", "", "icon-start", "", 3, "click"], ["name", "receipt-outline", "is-active", "false", 1, "me-2"], ["text-wrap", ""], [3, "ngModelChange", "ngModel", "ngModelOptions", "disabled"], ["color", "dark", "text-wrap", "", 3, "hidden"], [1, "ion-text-center"], ["fill", "outline", "type", "button", 3, "click"], ["type", "submit", 3, "disabled"], [4, "ngIf"], ["expand", "block", "fill", "outline", "size", "default", 1, "bluetooth", 3, "click"], ["name", "bluetooth-outline", "is-active", "false", 1, "me-2"], ["color", "primary", 1, "fs-13"], ["color", "primary"]],
  template: function PrinterFormPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 0)(2, "ion-buttons", 1)(3, "ion-back-button", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function PrinterFormPage_Template_ion_back_button_click_3_listener() {
        return ctx.navCtrl.back();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](4, "ion-title", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](5, "Configurar impresora");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](6, "ion-content", 4)(7, "form", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("ngSubmit", function PrinterFormPage_Template_form_ngSubmit_7_listener() {
        return ctx.saveprinter();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](8, "ion-card")(9, "ion-item", 6)(10, "ion-grid", 7)(11, "ion-row");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](12, PrinterFormPage_ion_col_12_Template, 2, 1, "ion-col", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](13, "ion-col", 9)(14, "ion-button", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function PrinterFormPage_Template_ion_button_click_14_listener() {
        return ctx.selectPrinterBounded();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](15, "ion-icon", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](16, "Seleccionar ");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](17, "ion-row")(18, "ion-col", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](19, PrinterFormPage_ion_note_19_Template, 4, 0, "ion-note", 13)(20, PrinterFormPage_ion_note_20_Template, 4, 1, "ion-note", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](21, "ion-item", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](22, "ion-icon", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](23, "ion-input", 17);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("keyup", function PrinterFormPage_Template_ion_input_keyup_23_listener($event) {
        return ctx.key1($event);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](24, "hr");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](25, "div", 18)(26, "ion-item", 12)(27, "ion-buttons")(28, "ion-button", 19);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function PrinterFormPage_Template_ion_button_click_28_listener() {
        return ctx.prepareToPrint();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](29, "ion-icon", 20);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](30, " Imprimir Ticket Prueba ");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](31, "ion-item", 6)(32, "ion-label", 21);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](33, "Imprimir automatico despues de venta");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](34, "ion-toggle", 22);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtwoWayListener"]("ngModelChange", function PrinterFormPage_Template_ion_toggle_ngModelChange_34_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtwoWayBindingSet"](ctx.printerData.autoprint, $event) || (ctx.printerData.autoprint = $event);
        return $event;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](35, "ion-note", 23);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](36, "Impresion automatica solo disponible en Bluetooth ");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](37, "hr");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](38, "ion-grid")(39, "ion-row", 24)(40, "ion-col")(41, "ion-button", 25);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function PrinterFormPage_Template_ion_button_click_41_listener() {
        return ctx.goToPrinters();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](42, "Cancelar");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](43, "ion-col")(44, "ion-button", 26);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](45, "Guardar");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()()()()()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](7);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("formGroup", ctx.cambiarform);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", !ctx.bt_enable);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](7);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx.selectedPrinter == null);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx.selectedPrinter != null);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("hidden", ctx.blueCardHidden2);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](9);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtwoWayProperty"]("ngModel", ctx.printerData.autoprint);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngModelOptions", _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵpureFunction0"](10, _c2))("disabled", ctx.isDisabled1);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("hidden", ctx.hiddenTxt);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](9);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("disabled", !ctx.selectedPrinter);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_13__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_10__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_10__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.NgModel, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_10__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonNote, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonToggle, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.BooleanValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonBackButton],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ })

}]);
//# sourceMappingURL=src_app_pages_printers_printer-form_printer-form_module_ts.js.map