"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_sales_confirmar-venta_confirmar-venta_module_ts"],{

/***/ 3930:
/*!*******************************************************************************!*\
  !*** ./src/app/pages/sales/confirmar-venta/confirmar-venta-routing.module.ts ***!
  \*******************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ConfirmarVentaPageRoutingModule: () => (/* binding */ ConfirmarVentaPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _confirmar_venta_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./confirmar-venta.page */ 98956);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _ConfirmarVentaPageRoutingModule;




const routes = [{
  path: '',
  component: _confirmar_venta_page__WEBPACK_IMPORTED_MODULE_0__.ConfirmarVentaPage
}];
class ConfirmarVentaPageRoutingModule {}
_ConfirmarVentaPageRoutingModule = ConfirmarVentaPageRoutingModule;
_ConfirmarVentaPageRoutingModule.ɵfac = function ConfirmarVentaPageRoutingModule_Factory(t) {
  return new (t || _ConfirmarVentaPageRoutingModule)();
};
_ConfirmarVentaPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _ConfirmarVentaPageRoutingModule
});
_ConfirmarVentaPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](ConfirmarVentaPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 93731:
/*!***********************************************************************!*\
  !*** ./src/app/pages/sales/confirmar-venta/confirmar-venta.module.ts ***!
  \***********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ConfirmarVentaPageModule: () => (/* binding */ ConfirmarVentaPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _confirmar_venta_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./confirmar-venta-routing.module */ 3930);
/* harmony import */ var _confirmar_venta_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./confirmar-venta.page */ 98956);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _ConfirmarVentaPageModule;




class ConfirmarVentaPageModule {}
_ConfirmarVentaPageModule = ConfirmarVentaPageModule;
_ConfirmarVentaPageModule.ɵfac = function ConfirmarVentaPageModule_Factory(t) {
  return new (t || _ConfirmarVentaPageModule)();
};
_ConfirmarVentaPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _ConfirmarVentaPageModule
});
_ConfirmarVentaPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _confirmar_venta_routing_module__WEBPACK_IMPORTED_MODULE_1__.ConfirmarVentaPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](ConfirmarVentaPageModule, {
    declarations: [_confirmar_venta_page__WEBPACK_IMPORTED_MODULE_2__.ConfirmarVentaPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _confirmar_venta_routing_module__WEBPACK_IMPORTED_MODULE_1__.ConfirmarVentaPageRoutingModule]
  });
})();

/***/ }),

/***/ 98956:
/*!*********************************************************************!*\
  !*** ./src/app/pages/sales/confirmar-venta/confirmar-venta.page.ts ***!
  \*********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ConfirmarVentaPage: () => (/* binding */ ConfirmarVentaPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../../../../environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _services_utils_menu__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! ../../../services/utils/menu */ 13562);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @angular/common */ 60316);

var _ConfirmarVentaPage;









function ConfirmarVentaPage_ion_col_10_ion_col_27_Template(rf, ctx) {
  if (rf & 1) {
    const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-col", 32)(1, "ion-button", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function ConfirmarVentaPage_ion_col_10_ion_col_27_Template_ion_button_click_1_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r1);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r1.gotoDatos());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](2, "ion-icon", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
}
function ConfirmarVentaPage_ion_col_10_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-col", 15)(1, "ion-list", 16)(2, "ion-item-sliding")(3, "ion-item", 17)(4, "h4", 18)(5, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](6, "Revisa y Autoriza");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](7, "hr");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](8, "ion-card")(9, "ion-grid")(10, "ion-row")(11, "ion-col", 19)(12, "div", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](13, "img", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](14, "ion-col", 22)(15, "p", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](17, "p", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](18);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](19, "ion-grid")(20, "ion-row", 25)(21, "ion-col", 26)(22, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](23, "Monto:");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](24, "ion-col", 28)(25, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](26);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](27, ConfirmarVentaPage_ion_col_10_ion_col_27_Template, 3, 0, "ion-col", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](28, "ion-col", 30)(29, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](30, "Fecha:");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](31, "ion-col", 31)(32, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](33);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()()()();
  }
  if (rf & 2) {
    const item_r3 = ctx.$implicit;
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngClass", "text-" + ctx_r1.iconconfig);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](9);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpropertyInterpolate"]("src", ctx_r1.carrier.Logotipo, _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵsanitizeUrl"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](ctx_r1.carrier.Nombre);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](item_r3.data1);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵattribute"]("size", ctx_r1.editAmount ? "5" : "6");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"]("$", item_r3.product, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r1.editAmount);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"](" ", item_r3.date, "");
  }
}
class ConfirmarVentaPage {
  constructor(navCtrl, alertCtrl, authService, loadingCtrl, storage, menuCtrl, menuProvider, commonUtils, platform, route) {
    this.navCtrl = navCtrl;
    this.alertCtrl = alertCtrl;
    this.authService = authService;
    this.loadingCtrl = loadingCtrl;
    this.storage = storage;
    this.menuCtrl = menuCtrl;
    this.menuProvider = menuProvider;
    this.commonUtils = commonUtils;
    this.platform = platform;
    this.route = route;
    this.items = [];
    this.userData = {
      "Bolsa": "",
      "Saldo": ""
    };
    this.titleErr = 'Ups... ocurrió un error';
    this.mensajesDinamicos = ["Seguimos trabajando en ello...", "Faltan unos segundos...", "Casi finalizamos...", "Estamos por finalizar..."];
    this.contador_tiempo = 0;
    this.editAmount = false;
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        _this.iconconfig = _environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
        const paramas = _this.route.snapshot.queryParams;
        if (paramas.origin == 'favorites') _this.editAmount = true;
        yield _this.authService.checkSession(true);
        [_this.k, _this.n, _this.data, _this.product, _this.monto, _this.carrier] = yield Promise.all([_this.storage.get('key'), _this.storage.get('nipc'), _this.storage.get('dato1'), _this.storage.get('product'), _this.storage.get('monto'), _this.storage.get('CarrierSelect')]);
        if (!_this.data || !_this.product || !_this.monto) {
          yield _this.storage.remove('transKey');
          _this.commonUtils.mensajeAlert('Validación', 'No hay datos de Transacción.<br>Intenta nuevamente.', '/inicio');
          return;
        }
        const dateFormat = new Date().toLocaleDateString();
        _this.items.push({
          data1: _this.data,
          carrier: _this.product,
          product: _this.monto,
          date: dateFormat
        });
      } catch (error) {
        console.error('Error al obtener datos de la venta', error);
        _this.commonUtils.mensajeAlert(_this.titleErr, 'No se puede completar la operación. Por favor, inténtelo de nuevo.', '/inicio');
      }
    })();
  }
  gotoDatos() {
    this.navCtrl.navigateRoot("/datos", {
      queryParams: {
        origin: 'favorites',
        referencia: this.data
      }
    });
  }
  goToVentaRealizada() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this2.disabled) return;
      _this2.disabled = true;
      const loader = yield _this2.loadingCtrl.create({
        message: 'Procesando...'
      });
      loader.present();
      try {
        const transKey = yield _this2.storage.get('transKey');
        if (typeof transKey != 'number' || transKey <= Date.now() - 60000) {
          throw {
            name: 'TimeoutError',
            timeoutError: true,
            message: 'Tiempo de espera agotado'
          };
        }
        const keyToRemove = ['transKey', 'transID', 'message', 'processData', 'printData'];
        yield Promise.all(keyToRemove.map(key => _this2.storage.remove(key)));
        // via 14 android, via 13 ios
        const via = _this2.platform.is('android') ? 14 : 13;
        const refCte = (Date.now() / 1000).toFixed(0);
        const params = {
          key: _this2.k,
          nip: _this2.n,
          via,
          producto: _this2.product,
          referencia: _this2.data,
          monto: _this2.monto,
          refCte
        };
        const uri = _this2.commonUtils.buildQueryParams(params);
        const result = yield _this2.authService.postData(uri, 'RequestTXN', 20000);
        console.log('RequestTXN', result);
        _this2.intervalMensajes = _this2.mensajesProceso(loader, 10); // Mensajes aleatorios
        if (result.success != true || !result.data.transID) {
          throw {
            error: result.error,
            message: result.message || 'Ocurrió un error en la solicitud'
          };
        }
        _this2.transID = result.data.transID;
        _this2.authService.tiempo_inicio = Date.now(); // Obtener milisegundos actuales
        _this2.authService.totalEspera = 75000; // Se va a cambiar de 60000 a 70000 el tiempo total de espera y el tiempo en milisegundos para la primer peticion es de 15000 solo para pruebas es de 3000
        const paramsStatus = {
          key: _this2.k,
          nip: _this2.n,
          transID: _this2.transID,
          refCte
        };
        const uriStatus = _this2.commonUtils.buildQueryParams(paramsStatus);
        const response = yield _this2.authService.postDataRepeatRecursiva(uriStatus, 'StatusTXN', 15000);
        console.log('StatusTXN', response);
        loader.dismiss();
        clearInterval(_this2.intervalMensajes);
        // if (!response.success) {
        //   throw { error: response.error || 'desconocido', message: response.message || 'Ocurrió un error en la solicitud' };
        // }
        // if (response.timeoutError) {
        //   throw { name: 'TimeoutError', timeoutError: true, message: 'La solicitud ha tardado demasiado en completarse.' };
        // }
        if (['En proceso', '3'].includes(response.data.status)) {
          return _this2.commonUtils.mensajeAlert('Procesando ...', `Recarga en Proceso: Validar el Reporte de Ventas TransID: ${_this2.transID}`, '/consulta-ventas');
        }
        yield _this2.storage.set('processData', response);
        _this2.navCtrl.navigateRoot('/detail-sell');
      } catch (error) {
        loader.dismiss();
        console.error('Error al procesar la venta realizada', error);
        clearInterval(_this2.intervalMensajes);
        _this2.storage.remove('transKey');
        if (error.name == 'TimeoutError' || error.timeoutError) {
          _this2.commonUtils.mensajeAlert(_this2.titleErr, 'No se puede completar la operación. Por favor, inténtelo de nuevo.', '/inicio');
        } else if (error.errStatusTXN) {
          _this2.commonUtils.mensajeAlert(_this2.titleErr, 'Error al Confirmar Transacción Validar en el Reporte de Ventas TransID: ' + _this2.transID, '/consulta-ventas');
        } else if (error.errorno == 500) {
          _this2.commonUtils.mensajeAlert(_this2.titleErr, 'Error 500: No se puede completar la operación. Por favor, inténtelo de nuevo.', '/inicio');
        } else {
          const message = error.message || 'Error al Iniciar Transacción Intente nuevamente.';
          _this2.commonUtils.mensajeAlert(_this2.titleErr, message, '/inicio');
        }
      }
    })();
  }
  goToDatos() {
    this.navCtrl.navigateRoot('/datos');
  }
  showMenu() {
    this.menuProvider.showMenu();
  }
  // setLoadingText(text: string) {
  //     console.log("Texto " + text);
  //     const elem = document.querySelector(
  //         "div.loading-wrapper div.loading-content");
  //     if (elem) elem.innerHTML = text;
  // }
  /**
   * Mostar de manera aleatoria los mensajes personalizados
   * @param loader Objeto loader
   * @param tiempoEntreMensajes Tiempo entre los mensajes que se muestran en segundos
   * @returns loader
   */
  mensajesProceso(loader, tiempoEntreMensajes) {
    this.contador_tiempo = 0;
    let contadorMensaje = 0;
    return setInterval(() => {
      // console.log("Tiempo " + this.contador_tiempo);
      this.contador_tiempo++;
      if (this.contador_tiempo == tiempoEntreMensajes && this.mensajesDinamicos[contadorMensaje]) {
        console.log("Mensaje " + this.mensajesDinamicos);
        loader.message = this.mensajesDinamicos[contadorMensaje];
        //this.setLoadingText(this.mensajesDinamicos[contadorMensaje]);
        this.contador_tiempo = 0;
        contadorMensaje++;
      }
      // console.log(this.contador_tiempo, contadorMensaje);
    }, 1000);
  }
}
_ConfirmarVentaPage = ConfirmarVentaPage;
_ConfirmarVentaPage.ɵfac = function ConfirmarVentaPage_Factory(t) {
  return new (t || _ConfirmarVentaPage)(_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_7__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.MenuController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_services_utils_menu__WEBPACK_IMPORTED_MODULE_4__.MenuProvider), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_7__.Platform), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_angular_router__WEBPACK_IMPORTED_MODULE_9__.ActivatedRoute));
};
_ConfirmarVentaPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdefineComponent"]({
  type: _ConfirmarVentaPage,
  selectors: [["app-confirmar-venta"]],
  decls: 20,
  vars: 4,
  consts: [["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "", "text", "", 3, "click"], ["slot", "primary"], ["auto-hide", "false", "color", "royal", 3, "click"], ["slot", "", 1, "logo-small", "ion-text-center"], ["alt", "Logo", 1, "logo-white", 3, "src"], ["id", "page14", 1, "pt-home"], ["id", "confirmarVenta-list13"], ["id", "confirmarVenta-card28", "class", "cardstyle", 4, "ngFor", "ngForOf"], ["text-wrap", "", "id", "confirmarVenta-heading9", 1, "ion-text-center"], ["id", "confirmarVenta-spacer17", 1, "spacer", "ion-text-center", 2, "width", "300px", "height", "6.98611px"], [1, "ion-text-center", "margin-sm"], ["id", "confirmarVenta-button87", "ion-button", "", "large", "", "icon-right", "", 1, "round", "btn-default", 2, "border-radius", "10px 10px 10px 10px !important", "text-align", "center", "width", "90%", 3, "click", "disabled", "ngClass"], [1, "pt-4", "mleft"], ["id", "confirmarVenta-card28", 1, "cardstyle"], [1, "margin-sm"], ["color", "none", "id", "confirmarVenta-list-item35", 1, "nobg"], ["text-wrap", "", 3, "ngClass"], ["size", "2", 2, "align-self", "center", "text-align", "center", "margin-right", "10px"], [1, "avatar", "avatar-50", "shadow", "rounded-10"], ["alt", "Logo del operador", 2, "margin-top", "15px", "height", "auto", 3, "src"], ["size", "8"], ["color", "primary", 1, "text-color-theme", "mb0"], [1, "mb0"], [1, "align-items-center"], ["size", "6"], [1, "text-color-theme"], [1, "io-align-end"], ["size", "1", "class", "button-top-left", 4, "ngIf"], ["size", "7"], ["size", "5", 1, "io-align-end"], ["size", "1", 1, "button-top-left"], ["size", "small", "fill", "clear", "aria-label", "Editar", 3, "click"], ["name", "create-outline"]],
  template: function ConfirmarVentaPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 0)(2, "ion-buttons", 1)(3, "ion-back-button", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function ConfirmarVentaPage_Template_ion_back_button_click_3_listener() {
        return ctx.navCtrl.back();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](4, "ion-buttons", 3)(5, "ion-menu-button", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function ConfirmarVentaPage_Template_ion_menu_button_click_5_listener() {
        return ctx.showMenu();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](6, "div", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](7, "img", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](8, "ion-content", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](9, "ion-list", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](10, ConfirmarVentaPage_ion_col_10_Template, 34, 8, "ion-col", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](11, "p", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](12, " \u00A1Recuerda cobrar antes de confirmar! ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](13, "br")(14, "div", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](15, "div", 12)(16, "button", 13);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function ConfirmarVentaPage_Template_button_click_16_listener() {
        return ctx.goToVentaRealizada();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](17, " Confirmar venta ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](18, "div", 14)(19, "div", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](7);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("src", "assets/img/logo_" + ctx.iconconfig + ".svg", _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵsanitizeUrl"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngForOf", ctx.items);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("disabled", ctx.disabled)("ngClass", "btnA" + ctx.iconconfig);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_10__.NgClass, _angular_common__WEBPACK_IMPORTED_MODULE_10__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_10__.NgIf, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonItemSliding, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonList, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonMenuButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonBackButton],
  styles: [".button-top-left[_ngcontent-%COMP%] {\n  position: relative;\n}\n\n.button-top-left[_ngcontent-%COMP%]   ion-button[_ngcontent-%COMP%] {\n  position: absolute;\n  top: 0;\n  left: 0;\n  margin-inline-start: 0;\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvcGFnZXMvc2FsZXMvY29uZmlybWFyLXZlbnRhL2NvbmZpcm1hci12ZW50YS5wYWdlLnNjc3MiXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IkFBQUE7RUFDRSxrQkFBQTtBQUNGOztBQUVBO0VBQ0Usa0JBQUE7RUFDQSxNQUFBO0VBQ0EsT0FBQTtFQUNBLHNCQUFBO0FBQ0YiLCJzb3VyY2VzQ29udGVudCI6WyIuYnV0dG9uLXRvcC1sZWZ0IHtcbiAgcG9zaXRpb246IHJlbGF0aXZlO1xufVxuXG4uYnV0dG9uLXRvcC1sZWZ0IGlvbi1idXR0b24ge1xuICBwb3NpdGlvbjogYWJzb2x1dGU7XG4gIHRvcDogMDtcbiAgbGVmdDogMDtcbiAgbWFyZ2luLWlubGluZS1zdGFydDogMDtcbn1cbiJdLCJzb3VyY2VSb290IjoiIn0= */"]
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
//# sourceMappingURL=src_app_pages_sales_confirmar-venta_confirmar-venta_module_ts.js.map