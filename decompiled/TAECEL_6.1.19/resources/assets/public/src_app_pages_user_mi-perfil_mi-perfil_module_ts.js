"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_user_mi-perfil_mi-perfil_module_ts"],{

/***/ 55523:
/*!******************************************************************!*\
  !*** ./src/app/pages/user/mi-perfil/mi-perfil-routing.module.ts ***!
  \******************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   MiPerfilPageRoutingModule: () => (/* binding */ MiPerfilPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _mi_perfil_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./mi-perfil.page */ 61317);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _MiPerfilPageRoutingModule;




const routes = [{
  path: '',
  component: _mi_perfil_page__WEBPACK_IMPORTED_MODULE_0__.MiPerfilPage
}];
class MiPerfilPageRoutingModule {}
_MiPerfilPageRoutingModule = MiPerfilPageRoutingModule;
_MiPerfilPageRoutingModule.ɵfac = function MiPerfilPageRoutingModule_Factory(t) {
  return new (t || _MiPerfilPageRoutingModule)();
};
_MiPerfilPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _MiPerfilPageRoutingModule
});
_MiPerfilPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](MiPerfilPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 88802:
/*!**********************************************************!*\
  !*** ./src/app/pages/user/mi-perfil/mi-perfil.module.ts ***!
  \**********************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   MiPerfilPageModule: () => (/* binding */ MiPerfilPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _mi_perfil_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./mi-perfil-routing.module */ 55523);
/* harmony import */ var _mi_perfil_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./mi-perfil.page */ 61317);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _MiPerfilPageModule;




class MiPerfilPageModule {}
_MiPerfilPageModule = MiPerfilPageModule;
_MiPerfilPageModule.ɵfac = function MiPerfilPageModule_Factory(t) {
  return new (t || _MiPerfilPageModule)();
};
_MiPerfilPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _MiPerfilPageModule
});
_MiPerfilPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _mi_perfil_routing_module__WEBPACK_IMPORTED_MODULE_1__.MiPerfilPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](MiPerfilPageModule, {
    declarations: [_mi_perfil_page__WEBPACK_IMPORTED_MODULE_2__.MiPerfilPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _mi_perfil_routing_module__WEBPACK_IMPORTED_MODULE_1__.MiPerfilPageRoutingModule]
  });
})();

/***/ }),

/***/ 61317:
/*!********************************************************!*\
  !*** ./src/app/pages/user/mi-perfil/mi-perfil.page.ts ***!
  \********************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   MiPerfilPage: () => (/* binding */ MiPerfilPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../../../../environments/environment */ 45312);
/* harmony import */ var _capacitor_camera__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @capacitor/camera */ 54982);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var src_app_services_auth_service_events_service__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/services/auth-service/events.service */ 97570);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/common */ 60316);

var _MiPerfilPage;








function MiPerfilPage_img_10_Template(rf, ctx) {
  if (rf & 1) {
    const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "img", 12);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("error", function MiPerfilPage_img_10_Template_img_error_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r1);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r1.avatar = "assets/icon/menuN/miperfil.png");
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵpropertyInterpolate"]("src", ctx_r1.avatar, _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵsanitizeUrl"]);
  }
}
function MiPerfilPage_ng_container_14_ion_item_1_ion_icon_7_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](0, "ion-icon", 17);
  }
  if (rf & 2) {
    const item_r4 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"](2).$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("name", item_r4.checkIcon)("color", item_r4.checkColor);
  }
}
function MiPerfilPage_ng_container_14_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-item", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function MiPerfilPage_ng_container_14_ion_item_1_Template_ion_item_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r3);
      const item_r4 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]().$implicit;
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r1.editDataPerfil(item_r4.key));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](1, "ion-icon", 15);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](2, "ion-label")(3, "h3");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](5, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](7, MiPerfilPage_ng_container_14_ion_item_1_ion_icon_7_Template, 1, 2, "ion-icon", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const item_r4 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]().$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("button", true);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("name", item_r4.icon)("size", item_r4.size)("color", item_r4.color);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](item_r4.label);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](item_r4.value);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", item_r4.checkIcon);
  }
}
function MiPerfilPage_ng_container_14_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, MiPerfilPage_ng_container_14_ion_item_1_Template, 8, 7, "ion-item", 13);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const item_r4 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", item_r4.condition);
  }
}
class MiPerfilPage {
  constructor(events, navCtrl, alertCtrl, storage, toastCtrl, commonUtils) {
    this.events = events;
    this.navCtrl = navCtrl;
    this.alertCtrl = alertCtrl;
    this.storage = storage;
    this.toastCtrl = toastCtrl;
    this.commonUtils = commonUtils;
    this.editEmail = false;
    this.editPass = false;
    this.profileItems = [];
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this.application = _environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
      yield _this.initializeAppState();
    })();
  }
  ionViewWillEnter() {
    this.getDataForms();
  }
  editDataPerfil(type) {
    const dataMap = {
      name: {
        nombre: this.nombre,
        apellidos: this.apellidos
      },
      phone: {
        telefono: this.telefono,
        carrierID: this.carrierID,
        verify: this.verify_phone
      },
      email: {
        email: this.email,
        verify: this.verify_email
      }
    };
    if (type === 'twoFactor') {
      this.unsubscribe();
      this.navCtrl.navigateForward('/two-fa', {
        queryParams: {
          origin: 'perfil'
        }
      });
    } else {
      const data = dataMap[type] || {};
      this.navCtrl.navigateForward('/editar-perfil', {
        queryParams: {
          type,
          data
        }
      });
    }
  }
  unsubscribe() {
    if (this.perfilSubscription) this.perfilSubscription.unsubscribe();
  }
  ionViewWillLeave() {
    this.unsubscribe();
  }
  ngOnDestroy() {
    this.unsubscribe();
  }
  getDataForms() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log("getDataForms");
      // Evita acumular una nueva suscripcion por cada ionViewWillEnter
      _this2.unsubscribe();
      _this2.perfilSubscription = _this2.events.getPerfil$().subscribe({
        next: perfil => {
          console.log("Perfil: ", perfil);
          _this2.nombre = perfil.nombre;
          _this2.apellidos = perfil.apellidos;
          _this2.telefono = perfil.telefono;
          _this2.avatar = perfil.avatar;
          _this2.email = perfil.mail;
          _this2.carrierID = perfil.carrierID;
          _this2.verify_email = perfil.verify_email;
          _this2.verify_phone = perfil.verify_phone;
          _this2.iconCheckEmail = perfil.verify_email == 0 ? 'close-circle-outline' : 'checkmark-circle-outline';
          _this2.colorCheckEmail = perfil.verify_email == 0 ? 'danger' : 'success';
          _this2.iconCheckPhone = perfil.verify_phone == 0 ? 'close-circle-outline' : 'checkmark-circle-outline';
          _this2.colorCheckPhone = perfil.verify_phone == 0 ? 'danger' : 'success';
        },
        error: e => console.error(e)
      });
      const [perfil, is2fa, FAvalue] = yield Promise.all([_this2.storage.get('perfil'), _this2.storage.get('is2fa'), _this2.storage.get('2FAvalue')]);
      console.log('is2fa', is2fa);
      const twoFactor = is2fa > 0 ? 'Activado' : 'Desactivado';
      const iconCheck2fa = is2fa > 0 ? 'checkmark-circle-outline' : 'close-circle-outline';
      const colorCheck2fa = is2fa > 0 ? 'success' : 'danger';
      const condition2fa = _this2.application !== 'pagolatino' && (is2fa == 0 || is2fa == 1 && (FAvalue == 1 || FAvalue == '1'));
      _this2.events.perfil$.next(perfil);
      _this2.profileItems = [{
        key: 'name',
        icon: 'person-circle-outline',
        color: 'primary',
        size: 'large',
        label: 'Nombre completo',
        value: [_this2.nombre, _this2.apellidos].filter(Boolean).join(' '),
        condition: true
      }, {
        key: 'phone',
        icon: 'call-outline',
        label: 'Número celular',
        value: _this2.telefono,
        checkIcon: _this2.iconCheckPhone,
        checkColor: _this2.colorCheckPhone,
        condition: true
      }, {
        key: 'email',
        icon: 'mail-outline',
        label: 'Correo',
        value: _this2.email,
        condition: _this2.editEmail,
        checkIcon: _this2.iconCheckEmail,
        checkColor: _this2.colorCheckEmail
      }, {
        key: 'password',
        icon: 'key-outline',
        label: 'Cambiar contraseña',
        value: '********',
        condition: _this2.editPass
      }, {
        key: 'twoFactor',
        icon: 'lock-closed-outline',
        label: 'Autenticación de dos factores',
        value: twoFactor,
        condition: condition2fa,
        checkIcon: iconCheck2fa,
        checkColor: colorCheck2fa
      }];
    })();
  }
  initializeAppState() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        const [appState, extPerfil, config] = yield Promise.all([_this3.storage.get('appState'), _this3.storage.get('extPerfil'), _this3.storage.get('config')]);
        _this3.editEmail = config.EditarCorreo;
        _this3.editPass = config.EditarPass;
        if (appState && appState.imageUri) yield _this3.uploadImagenPerfil(appState.imageUri, extPerfil);
      } catch (error) {
        console.error("Error al cargar la pagina ", error);
        _this3.navCtrl.navigateRoot(['/inicio']);
      }
    })();
  }
  // Función para obtener la imagen de la cámara o galería //
  uploadPicture() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const alert = yield _this4.alertCtrl.create({
        header: 'Foto de Perfil',
        message: '¿Desea Cambiar su Foto de Perfil?',
        inputs: [{
          type: 'radio',
          label: 'Tomar Foto',
          value: 'Camara'
        }, {
          type: 'radio',
          label: 'Abrir Galeria',
          value: 'Galeria'
        }],
        buttons: [{
          text: 'Cancelar',
          role: 'cancel'
        }, {
          text: 'Continuar',
          handler: function () {
            var _ref = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (data) {
              if (!data) {
                _this4.presentToast('Selecciona una opción.');
                return false;
              }
              yield _this4.getFile(data);
            });
            return function handler(_x) {
              return _ref.apply(this, arguments);
            };
          }()
        }]
      });
      yield alert.present();
    })();
  }
  getFile(origin) {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const permission = yield _this5.checkPermissions(origin);
      if (!permission) {
        _this5.commonUtils.mensajeAlert('Permisos', 'Es necesario aceptar los permisos para poder acceder.');
        return;
      }
      const options = {
        quality: 85,
        allowEditing: origin === 'Camara' ? true : false,
        resultType: _capacitor_camera__WEBPACK_IMPORTED_MODULE_2__.CameraResultType.DataUrl,
        source: origin === 'Camara' ? _capacitor_camera__WEBPACK_IMPORTED_MODULE_2__.CameraSource.Camera : _capacitor_camera__WEBPACK_IMPORTED_MODULE_2__.CameraSource.Photos,
        width: 512,
        height: 512,
        ...(origin === 'Camara' && {
          saveToGallery: true,
          direction: _capacitor_camera__WEBPACK_IMPORTED_MODULE_2__.CameraDirection.Front
        })
      };
      let image;
      try {
        image = yield _capacitor_camera__WEBPACK_IMPORTED_MODULE_2__.Camera.getPhoto(options);
      } catch (error) {
        // Cerrar la cámara o la galería sin elegir foto también rechaza la promesa.
        console.warn('getPhoto', error);
        return;
      }
      if (!image) {
        _this5.commonUtils.mensajeAlert('Aviso', 'No se obtuvo imagen');
        return;
      }
      yield _this5.uploadImagenPerfil(image.dataUrl, image.format);
    })();
  }
  checkPermissions(type) {
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log("checkPermissions: ", type);
      try {
        const permissions = yield _capacitor_camera__WEBPACK_IMPORTED_MODULE_2__.Camera.checkPermissions();
        const permissionStatus = type === 'Camara' ? permissions.camera : permissions.photos;
        if (permissionStatus === 'prompt') {
          const requested = yield _capacitor_camera__WEBPACK_IMPORTED_MODULE_2__.Camera.requestPermissions();
          const updatedStatus = type === 'Camara' ? requested.camera : requested.photos;
          if (['granted', 'limited'].includes(updatedStatus)) return type;
        }
        if (['granted', 'limited'].includes(permissionStatus)) return type;
        return false;
      } catch (error) {
        console.error("Error checking or requesting permissions:", error);
        return false;
      }
    })();
  }
  uploadImagenPerfil(image, format) {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      yield _this6.storage.remove('appState');
      const res = yield _this6.commonUtils.uploadFile(image, format, 'perfil', 'imagenPerfil', true);
      if (res) {
        console.log("La Ruta es: " + res);
        const perfil = yield _this6.storage.get('perfil');
        perfil.avatar = res;
        yield Promise.all([_this6.storage.set('perfil', perfil), _this6.storage.set('extPerfil', format)]);
        _this6.events.perfil$.next(perfil);
        _this6.presentToast("Imagen cargada Exitosamente");
      }
    })();
  }
  presentToast(message) {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const toast = yield _this7.toastCtrl.create({
        duration: 2500,
        message,
        position: 'bottom'
      });
      yield toast.present();
    })();
  }
}
_MiPerfilPage = MiPerfilPage;
_MiPerfilPage.ɵfac = function MiPerfilPage_Factory(t) {
  return new (t || _MiPerfilPage)(_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_auth_service_events_service__WEBPACK_IMPORTED_MODULE_3__.EventsService), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_7__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_4__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.ToastController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__.commonUtilsProvider));
};
_MiPerfilPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdefineComponent"]({
  type: _MiPerfilPage,
  selectors: [["app-mi-perfil"]],
  decls: 15,
  vars: 3,
  consts: [["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "/inicio", "text", "", 3, "click"], ["ion-text-center", ""], [1, "home-devices"], [1, "margin-sm"], [1, "ion-text-center"], ["role", "button", "tabindex", "0", "aria-label", "Cambiar foto de perfil", "size", "12", 1, "ion-align-self-center", "ion-justify-content-center", 3, "click"], ["class", "avatar avatar-100 shadow rounded-50", "alt", "Foto de perfil", 3, "src", "error", 4, "ngIf"], ["name", "images-outline", "size", "md", "color", "primary", 1, "edit-photo"], [1, "mp-0", 3, "inset"], [4, "ngFor", "ngForOf"], ["alt", "Foto de perfil", 1, "avatar", "avatar-100", "shadow", "rounded-50", 3, "error", "src"], [3, "button", "click", 4, "ngIf"], [3, "click", "button"], ["aria-hidden", "true", "slot", "start", 3, "name", "size", "color"], ["slot", "end", 3, "name", "color", 4, "ngIf"], ["slot", "end", 3, "name", "color"]],
  template: function MiPerfilPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 0)(2, "ion-buttons", 1)(3, "ion-back-button", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function MiPerfilPage_Template_ion_back_button_click_3_listener() {
        return ctx.unsubscribe();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](4, "ion-title", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](5, " Mi informaci\u00F3n");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](6, "ion-content", 4)(7, "ion-grid", 5)(8, "ion-row", 6)(9, "ion-col", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function MiPerfilPage_Template_ion_col_click_9_listener() {
        return ctx.uploadPicture();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](10, MiPerfilPage_img_10_Template, 1, 1, "img", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](11, "ion-icon", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](12, "ion-card")(13, "ion-list", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](14, MiPerfilPage_ng_container_14_Template, 2, 1, "ng-container", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](10);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.avatar);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("inset", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngForOf", ctx.profileItems);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_9__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_9__.NgIf, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonList, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_8__.IonBackButton],
  styles: ["ion-item[_ngcontent-%COMP%] {\n  --background: transparent;\n  --ion-item-background: transparent;\n  --color: #000;\n}\n\nion-item[_ngcontent-%COMP%]:hover {\n  --background: rgba(0, 0, 0, 0.1);\n}\n\n.mx-1[_ngcontent-%COMP%] {\n  margin-left: 0.5rem;\n  margin-right: 0.5rem;\n}\n\n.edit-photo[_ngcontent-%COMP%] {\n  position: relative;\n  top: 35px;\n  right: 20px;\n  background-color: #ffffff;\n  padding: 5px;\n  border-radius: 50%;\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvcGFnZXMvdXNlci9taS1wZXJmaWwvbWktcGVyZmlsLnBhZ2Uuc2NzcyJdLCJuYW1lcyI6W10sIm1hcHBpbmdzIjoiQUFBQTtFQUNFLHlCQUFBO0VBQ0Esa0NBQUE7RUFDQSxhQUFBO0FBQ0Y7O0FBRUE7RUFDRSxnQ0FBQTtBQUNGOztBQUVBO0VBQ0UsbUJBQUE7RUFDQSxvQkFBQTtBQUNGOztBQUNBO0VBQ0Usa0JBQUE7RUFDQSxTQUFBO0VBQ0EsV0FBQTtFQUNBLHlCQUFBO0VBQ0EsWUFBQTtFQUNBLGtCQUFBO0FBRUYiLCJzb3VyY2VzQ29udGVudCI6WyJpb24taXRlbSB7XG4gIC0tYmFja2dyb3VuZDogdHJhbnNwYXJlbnQ7XG4gIC0taW9uLWl0ZW0tYmFja2dyb3VuZDogdHJhbnNwYXJlbnQ7XG4gIC0tY29sb3I6ICMwMDA7XG59XG5cbmlvbi1pdGVtOmhvdmVyIHtcbiAgLS1iYWNrZ3JvdW5kOiByZ2JhKDAsIDAsIDAsIDAuMSk7XG59XG5cbi5teC0xIHtcbiAgbWFyZ2luLWxlZnQ6IDAuNXJlbTtcbiAgbWFyZ2luLXJpZ2h0OiAwLjVyZW07XG59XG4uZWRpdC1waG90byB7XG4gIHBvc2l0aW9uOiByZWxhdGl2ZTtcbiAgdG9wOiAzNXB4O1xuICByaWdodDogMjBweDtcbiAgYmFja2dyb3VuZC1jb2xvcjogI2ZmZmZmZjtcbiAgcGFkZGluZzogNXB4O1xuICBib3JkZXItcmFkaXVzOiA1MCU7XG59XG4iXSwic291cmNlUm9vdCI6IiJ9 */"]
});

/***/ })

}]);
//# sourceMappingURL=src_app_pages_user_mi-perfil_mi-perfil_module_ts.js.map