"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_buy-report_file_file_module_ts"],{

/***/ 39007:
/*!**************************************************************!*\
  !*** ./src/app/pages/buy-report/file/file-routing.module.ts ***!
  \**************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   FilePageRoutingModule: () => (/* binding */ FilePageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _file_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./file.page */ 90225);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _FilePageRoutingModule;




const routes = [{
  path: '',
  component: _file_page__WEBPACK_IMPORTED_MODULE_0__.FilePage
}];
class FilePageRoutingModule {}
_FilePageRoutingModule = FilePageRoutingModule;
_FilePageRoutingModule.ɵfac = function FilePageRoutingModule_Factory(t) {
  return new (t || _FilePageRoutingModule)();
};
_FilePageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _FilePageRoutingModule
});
_FilePageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](FilePageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 76558:
/*!******************************************************!*\
  !*** ./src/app/pages/buy-report/file/file.module.ts ***!
  \******************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   FilePageModule: () => (/* binding */ FilePageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _file_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./file-routing.module */ 39007);
/* harmony import */ var _file_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./file.page */ 90225);
/* harmony import */ var _awesome_cordova_plugins_chooser_ngx__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @awesome-cordova-plugins/chooser/ngx */ 32950);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @angular/core */ 37580);
var _FilePageModule;





class FilePageModule {}
_FilePageModule = FilePageModule;
_FilePageModule.ɵfac = function FilePageModule_Factory(t) {
  return new (t || _FilePageModule)();
};
_FilePageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineNgModule"]({
  type: _FilePageModule
});
_FilePageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineInjector"]({
  providers: [_awesome_cordova_plugins_chooser_ngx__WEBPACK_IMPORTED_MODULE_3__.Chooser],
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _file_routing_module__WEBPACK_IMPORTED_MODULE_1__.FilePageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵsetNgModuleScope"](FilePageModule, {
    declarations: [_file_page__WEBPACK_IMPORTED_MODULE_2__.FilePage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _file_routing_module__WEBPACK_IMPORTED_MODULE_1__.FilePageRoutingModule]
  });
})();

/***/ }),

/***/ 90225:
/*!****************************************************!*\
  !*** ./src/app/pages/buy-report/file/file.page.ts ***!
  \****************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   FilePage: () => (/* binding */ FilePage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _capacitor_camera__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @capacitor/camera */ 54982);
/* harmony import */ var _environments_environment__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ../../../../environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! ../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _services_utils_menu__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! ../../../services/utils/menu */ 13562);
/* harmony import */ var _awesome_cordova_plugins_chooser_ngx__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @awesome-cordova-plugins/chooser/ngx */ 32950);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @angular/common */ 60316);

var _FilePage;










function FilePage_ion_item_38_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-item", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](1, "ion-spinner", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](2, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](3, "Procesando imagen\u2026");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
  }
}
function FilePage_ion_item_39_p_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, "No se ha seleccionado ningun archivo.");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
}
function FilePage_ion_item_39_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-item", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, FilePage_ion_item_39_p_1_Template, 2, 0, "p", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", !ctx_r0.image);
  }
}
function FilePage_ion_item_40_h6_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "h6");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](1, "Imagen cargada: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](2, "span", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](ctx_r0.fileName);
  }
}
function FilePage_ion_item_40_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-item", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](1, FilePage_ion_item_40_h6_1_Template, 4, 1, "h6", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.image);
  }
}
function FilePage_ion_item_41_img_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](0, "img", 27);
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("src", ctx_r0.image, _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵsanitizeUrl"]);
  }
}
function FilePage_ion_item_41_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-item", 21)(1, "div", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](2, FilePage_ion_item_41_img_2_Template, 1, 1, "img", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx_r0.image);
  }
}
function FilePage_ion_item_42_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-item", 21)(1, "h6");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](2, "Archivo cargado: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](3, "span", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](ctx_r0.fileName);
  }
}
class FilePage {
  constructor(navCtrl, authService, storage, menuProvider, chooser, commonUtils) {
    this.navCtrl = navCtrl;
    this.authService = authService;
    this.storage = storage;
    this.menuProvider = menuProvider;
    this.chooser = chooser;
    this.commonUtils = commonUtils;
    this.image = '';
    this.existPDF = false;
    this.extension = '';
    this.fileName = '';
    this.isNeeded = false;
    this.PasosReporte = '';
    // true mientras Capacitor reduce la foto elegida: con imágenes pesadas tarda varios segundos
    // y, sin este estado, la vista mostraba "No se ha seleccionado ningun archivo" mientras tanto.
    this.procesandoImagen = false;
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this.application = _environments_environment__WEBPACK_IMPORTED_MODULE_2__.environment.APPLICATION;
      yield _this.authService.checkSession(true);
      const [pasosRP, imgBese64] = yield Promise.all([_this.storage.get('RP_Pasos'), _this.storage.get('RP_imgBese64')]);
      if (pasosRP) {
        const itemsReporte = pasosRP.split('>');
        _this.PasosReporte = itemsReporte.slice(0, 5).join(' > ');
      }
      if (imgBese64) {
        _this.extension = imgBese64.extension;
        if (imgBese64.extension != 'pdf') _this.image = imgBese64.data;else {
          _this.fileName = imgBese64.name;
          _this.existPDF = true;
        }
      }
      _this.getDatosPago();
    })();
  }
  //obtiene datos de banco
  getDatosPago() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        // const data = await this.storage.get('RP_FormatoPago');
        // const date = await this.storage.get('date1');
        const [TipoPago, banco, ammount, imgReq] = yield Promise.all([_this2.storage.get('RP_TipoPago'), _this2.storage.get('RP_Banco'), _this2.storage.get('ammount'), _this2.storage.get('RP_imgReq')]);
        _this2.monto = ammount;
        _this2.banco = banco === null || banco === void 0 ? void 0 : banco.id_banco;
        _this2.pagoTipo = TipoPago;
        if (!banco || !TipoPago) {
          _this2.commonUtils.mensajeAlert('Validación', 'No se encontró Banco, Forma de pago. Intente nuevamente.', '/inicio');
        } else {
          const montodec = parseFloat(_this2.monto).toFixed(2);
          const decimalpart = montodec - Math.floor(montodec);
          const multi100 = _this2.monto % 100;
          if (decimalpart <= 0 && multi100 == 0 || imgReq == 1) {
            console.log('Se requiere ficha de pago');
            _this2.hid = false;
            _this2.isNeeded = true;
          } else {
            _this2.hid = true;
            _this2.isNeeded = false;
          }
        }
      } catch (error) {
        console.error('Error al obtener los datos de pago:', error);
        _this2.commonUtils.mensajeAlert('Validación', 'Ocurrió un error al obtener los datos de pago. Intente nuevamente.', '/inicio');
      }
    })();
  }
  //selecciona el archivo segun su origen
  getFile(origin) {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log("getFile...");
      if (origin === 'pdf') {
        try {
          const options = {
            mimeTypes: 'application/pdf',
            maxFileSize: 10 * 1024 * 1024 // 10MB
          };
          const fileUri = yield _this3.chooser.getFile(options);
          if (!fileUri) {
            _this3.commonUtils.mensajeAlert('Aviso', 'No se obtuvo archivo PDF');
            return;
          }
          if (fileUri.mimeType !== 'application/pdf') {
            _this3.commonUtils.mensajeAlert('Aviso', 'El archivo seleccionado no es un PDF');
            return;
          }
          console.log("Obteniendo archivo PDF...", fileUri);
          _this3.fileName = fileUri.displayName;
          _this3.extension = fileUri.extension;
          _this3.existPDF = true;
          _this3.registerImage(fileUri.dataURI);
        } catch (error) {
          console.error("Error getFile pdf", error);
          let message = 'No se obtuvo archivo PDF';
          if (error.error && error.code_name === 'FILE_SIZE_EXCEEDED') {
            message = 'El archivo PDF no debe ser mayor a 10MB';
          }
          _this3.commonUtils.mensajeAlert("Error", message);
        }
      } else {
        try {
          var _image$dataUrl;
          const permission = yield _this3.checkPermissions(origin);
          if (!permission) {
            _this3.commonUtils.mensajeAlert('Permisos', 'Es necesario aceptar los permisos para poder acceder.');
            return;
          }
          // Se activa antes de abrir el selector: mientras está abierto no se ve la página, y al
          // volver muestra "Procesando imagen…" hasta que Capacitor entrega la foto reducida.
          _this3.procesandoImagen = true;
          const image = yield _capacitor_camera__WEBPACK_IMPORTED_MODULE_1__.Camera.getPhoto({
            // Reducir la imagen ANTES de subirla: a resolución completa una foto pesa varios MB y,
            // con mala señal, la subida a CargarArchivo excede el timeout de 60s o se corta
            // ("Failed to fetch"); además convertirla a Blob congela la app ("no responde").
            // 1600 px en el lado mayor deja el comprobante legible (~300 KB).
            quality: 80,
            width: 1600,
            height: 1600,
            allowEditing: false,
            resultType: _capacitor_camera__WEBPACK_IMPORTED_MODULE_1__.CameraResultType.DataUrl,
            source: origin === 'camera' ? _capacitor_camera__WEBPACK_IMPORTED_MODULE_1__.CameraSource.Camera : _capacitor_camera__WEBPACK_IMPORTED_MODULE_1__.CameraSource.Photos,
            ...(origin === 'camera' && {
              saveToGallery: true
            })
          });
          if (!image) {
            _this3.commonUtils.mensajeAlert('Aviso', 'No se obtuvo imagen');
            return;
          }
          // Solo el peso aproximado: imprimir el dataUrl completo (MB de base64) congela la consola.
          console.log("Imagen obtenida (KB aprox.):", Math.round((((_image$dataUrl = image.dataUrl) === null || _image$dataUrl === void 0 ? void 0 : _image$dataUrl.length) || 0) * 3 / 4 / 1024));
          const file = image.dataUrl;
          _this3.fileName = '';
          _this3.image = file;
          _this3.extension = image.format;
          console.log("extension", _this3.extension);
          _this3.registerImage(file);
          _this3.existPDF = false;
        } catch (error) {
          console.error("Error getFile", error);
          if (/cancel/i.test(error === null || error === void 0 ? void 0 : error.message)) return;
          _this3.commonUtils.mensajeAlert("Error", "No se obtuvo imagen");
        } finally {
          _this3.procesandoImagen = false;
        }
      }
    })();
  }
  //revisa permisos camara/galeria
  checkPermissions(type) {
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log("checkPermissions: ", type);
      try {
        const {
          camera,
          photos
        } = yield _capacitor_camera__WEBPACK_IMPORTED_MODULE_1__.Camera.checkPermissions();
        const permission = type === 'camera' ? camera : photos;
        if (permission !== 'granted') {
          const {
            camera: cameraPermission,
            photos: photosPermission
          } = yield _capacitor_camera__WEBPACK_IMPORTED_MODULE_1__.Camera.requestPermissions();
          const newPermission = type === 'camera' ? cameraPermission : photosPermission;
          if (newPermission !== 'granted') return false;
        }
        return type;
      } catch (error) {
        console.error("Error checking or requesting permissions:", error);
        return false;
      }
    })();
  }
  //agrega imagen a storage
  registerImage(data) {
    const dataImg = {
      name: this.fileName,
      data,
      extension: this.extension
    };
    this.storage.set('RP_imgBese64', dataImg);
  }
  // Envia imagen a siguiente view
  GotoConfirm() {
    this.disabled = true;
    if (this.isNeeded == true && this.image == '' && !this.existPDF) {
      this.commonUtils.mensajeAlert('Ficha de pago', 'Adjunta tu ficha de pago es requerida');
      this.disabled = false;
    } else this.navCtrl.navigateRoot('/confirm-report');
  }
  // muestra menu lateral
  showMenu() {
    this.menuProvider.showMenu();
  }
}
_FilePage = FilePage;
_FilePage.ɵfac = function FilePage_Factory(t) {
  return new (t || _FilePage)(_angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_3__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_4__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_services_utils_menu__WEBPACK_IMPORTED_MODULE_5__.MenuProvider), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](_awesome_cordova_plugins_chooser_ngx__WEBPACK_IMPORTED_MODULE_6__.Chooser), _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_7__.commonUtilsProvider));
};
_FilePage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵdefineComponent"]({
  type: _FilePage,
  selectors: [["app-file"]],
  decls: 48,
  vars: 15,
  consts: [["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "", "text", "", 3, "click"], ["slot", "primary"], ["auto-hide", "false", "color", "royal", 3, "click"], [1, "pt-home"], [1, "ion-no-margin", "ion-margin-horizontal", "card", "ion-padding-horizontal", "small"], [1, "small"], ["size", "12", "color", "none", "id", "ventas-list-item22", 1, "ion-text-center", "pt-3"], [1, "fs-13", "no-mp"], [2, "font-size", "14px", 3, "hidden", "ngClass"], ["size", "12"], ["lines", "none", "padding", ""], ["button", "", "detail", "false", 1, "nobg", "mx-15", "m-sm-button", 3, "click", "ngClass", "hidden"], [1, "me-2"], ["name", "camera", 1, "u-title-2em"], ["name", "folder", 1, "u-title-2em"], ["size", "12", "class", "ion-text-center", 4, "ngIf"], ["size", "12", 1, "pt-3"], [1, "ion-text-center", "margin-sm"], ["expand", "block", 3, "click", "disabled"], ["size", "12", 1, "ion-text-center"], ["name", "crescent", 1, "me-2"], [4, "ngIf"], [1, "u-bold"], [1, "vista-comprobante"], ["class", "u-img-cap", "alt", "Comprobante", 3, "src", 4, "ngIf"], ["alt", "Comprobante", 1, "u-img-cap", 3, "src"]],
  template: function FilePage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 0)(2, "ion-buttons", 1)(3, "ion-back-button", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function FilePage_Template_ion_back_button_click_3_listener() {
        return ctx.navCtrl.back();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](4, "ion-buttons", 3)(5, "ion-menu-button", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function FilePage_Template_ion_menu_button_click_5_listener() {
        return ctx.showMenu();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](6, "ion-title");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](7, "Ficha de pago");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](8, "ion-content", 5)(9, "ion-grid")(10, "ion-row")(11, "p", 6)(12, "ion-label", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](13);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](14, "ion-col", 8)(15, "p", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](16, "Sube la imagen de tu comprobante cuida que la imagen sea clara, puedes cargar cualquier tipo de Imagen ");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](17, "ion-label", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](18, "Comprobante Obligatorio!");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](19, "ion-col", 11)(20, "ion-list", 12)(21, "ion-item", 13);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function FilePage_Template_ion_item_click_21_listener() {
        return ctx.getFile("camera");
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](22, "ion-avatar", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](23, "ion-icon", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](24, "h6");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](25, "Tomar foto");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](26, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](27, "ion-item", 13);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function FilePage_Template_ion_item_click_27_listener() {
        return ctx.getFile("gallery");
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](28, "ion-avatar", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](29, "ion-icon", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](30, "h6");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](31, "Elegir imagen");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](32, "br");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](33, "ion-item", 13);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function FilePage_Template_ion_item_click_33_listener() {
        return ctx.getFile("pdf");
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](34, "ion-avatar", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](35, "ion-icon", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](36, "h6");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](37, "Elegir PDF");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtemplate"](38, FilePage_ion_item_38_Template, 4, 0, "ion-item", 17)(39, FilePage_ion_item_39_Template, 2, 1, "ion-item", 17)(40, FilePage_ion_item_40_Template, 2, 1, "ion-item", 17)(41, FilePage_ion_item_41_Template, 3, 1, "ion-item", 17)(42, FilePage_ion_item_42_Template, 5, 1, "ion-item", 17);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelement"](43, "hr");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementStart"](44, "ion-col", 18)(45, "div", 19)(46, "ion-button", 20);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵlistener"]("click", function FilePage_Template_ion_button_click_46_listener() {
        return ctx.GotoConfirm();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtext"](47, "Continuar");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵelementEnd"]()()()()()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](13);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵtextInterpolate"](ctx.PasosReporte);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("hidden", ctx.hid)("ngClass", "text-" + ctx.application);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngClass", "item-round btn2-" + ctx.application)("hidden", ctx.disabled);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngClass", "item-round btn2-" + ctx.application)("hidden", ctx.disabled);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngClass", "item-round btn2-" + ctx.application)("hidden", ctx.disabled);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx.procesandoImagen);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", !ctx.extension && !ctx.procesandoImagen);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx.extension && ctx.extension !== "pdf");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx.extension && ctx.extension !== "pdf");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("ngIf", ctx.extension == "pdf");
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_8__["ɵɵproperty"]("disabled", ctx.disabled);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_10__.NgClass, _angular_common__WEBPACK_IMPORTED_MODULE_10__.NgIf, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonAvatar, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonList, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonMenuButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonSpinner, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_11__.IonBackButton],
  styles: [".vista-comprobante[_ngcontent-%COMP%] {\n  width: 100%;\n  text-align: center;\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvcGFnZXMvYnV5LXJlcG9ydC9maWxlL2ZpbGUucGFnZS5zY3NzIl0sIm5hbWVzIjpbXSwibWFwcGluZ3MiOiJBQUVBO0VBQ0UsV0FBQTtFQUNBLGtCQUFBO0FBREYiLCJzb3VyY2VzQ29udGVudCI6WyIvLyBpb24taXRlbSBhY29tb2RhIHN1IGNvbnRlbmlkbyBlbiBmaWxhIGEgbGEgaXpxdWllcmRhOiBlbCBjb250ZW5lZG9yIG9jdXBhIHRvZG8gZWwgYW5jaG9cbi8vIHBhcmEgY2VudHJhciBsYSB2aXN0YSBwcmV2aWEgZGVsIGNvbXByb2JhbnRlIChpZ3VhbCBxdWUgZW4gY29uZmlybS1yZXBvcnQpLlxuLnZpc3RhLWNvbXByb2JhbnRlIHtcbiAgd2lkdGg6IDEwMCU7XG4gIHRleHQtYWxpZ246IGNlbnRlcjtcbn1cbiJdLCJzb3VyY2VSb290IjoiIn0= */"]
});

/***/ }),

/***/ 32950:
/*!********************************************************************!*\
  !*** ./node_modules/@awesome-cordova-plugins/chooser/ngx/index.js ***!
  \********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   Chooser: () => (/* binding */ Chooser)
/* harmony export */ });
/* harmony import */ var tslib__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! tslib */ 24398);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _awesome_cordova_plugins_core__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! @awesome-cordova-plugins/core */ 92456);




var Chooser = /** @class */function (_super) {
  (0,tslib__WEBPACK_IMPORTED_MODULE_1__.__extends)(Chooser, _super);
  function Chooser() {
    return _super !== null && _super.apply(this, arguments) || this;
  }
  Chooser.prototype.getFile = function (options) {
    return (0,_awesome_cordova_plugins_core__WEBPACK_IMPORTED_MODULE_0__.cordova)(this, "getFile", {}, arguments);
  };
  Chooser.ɵfac = /* @__PURE__ */(() => {
    let ɵChooser_BaseFactory;
    return function Chooser_Factory(t) {
      return (ɵChooser_BaseFactory || (ɵChooser_BaseFactory = _angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵɵgetInheritedFactory"](Chooser)))(t || Chooser);
    };
  })();
  Chooser.ɵprov = /* @__PURE__ */_angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵɵdefineInjectable"]({
    token: Chooser,
    factory: Chooser.ɵfac
  });
  Chooser.pluginName = "Chooser";
  Chooser.plugin = "cordova-plugin-chooser";
  Chooser.pluginRef = "chooser";
  Chooser.repo = "https://github.com/MaximBelov/cordova-plugin-chooser";
  Chooser.platforms = ["Android", "iOS"];
  Chooser.install = "ionic cordova plugin add http://github.com/MaximBelov/cordova-plugin-chooser.git";
  Chooser = (0,tslib__WEBPACK_IMPORTED_MODULE_1__.__decorate)([], Chooser);
  return Chooser;
}(_awesome_cordova_plugins_core__WEBPACK_IMPORTED_MODULE_0__.AwesomeCordovaNativePlugin);

(() => {
  (typeof ngDevMode === "undefined" || ngDevMode) && _angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵsetClassMetadata"](Chooser, [{
    type: _angular_core__WEBPACK_IMPORTED_MODULE_2__.Injectable
  }], null, {
    getFile: []
  });
})();

/***/ })

}]);
//# sourceMappingURL=src_app_pages_buy-report_file_file_module_ts.js.map