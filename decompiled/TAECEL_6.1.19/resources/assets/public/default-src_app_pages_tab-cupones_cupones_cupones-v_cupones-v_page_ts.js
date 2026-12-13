"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["default-src_app_pages_tab-cupones_cupones_cupones-v_cupones-v_page_ts"],{

/***/ 75563:
/*!***********************************************************************!*\
  !*** ./src/app/pages/tab-cupones/cupones/cupones-v/cupones-v.page.ts ***!
  \***********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   CuponesVPage: () => (/* binding */ CuponesVPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../../../../../environments/environment */ 45312);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var _cuponera_terminos_cuponera_terminos_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ../../../cuponera-terminos/cuponera-terminos.page */ 86089);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! ../../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @angular/common */ 60316);

var _CuponesVPage;










function CuponesVPage_ion_label_13_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-label", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](ctx_r0.msgcupon);
  }
}
function CuponesVPage_a_25_Template(rf, ctx) {
  if (rf & 1) {
    const _r2 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "a", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function CuponesVPage_a_25_Template_a_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r2);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r0.terminosPage(ctx_r0.msgcuponfinded));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, "T\u00E9rminos y Condiciones");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function CuponesVPage_div_26_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Por favor no dejes este valor en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function CuponesVPage_div_26_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Minimo de 3 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function CuponesVPage_div_26_div_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Maximo de 20 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function CuponesVPage_div_26_div_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, " Sin espacios en blanco y \u00F3 caracteres especiales ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function CuponesVPage_div_26_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](1, CuponesVPage_div_26_div_1_Template, 2, 0, "div", 26)(2, CuponesVPage_div_26_div_2_Template, 2, 0, "div", 26)(3, CuponesVPage_div_26_div_3_Template, 2, 0, "div", 26)(4, CuponesVPage_div_26_div_4_Template, 2, 0, "div", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("cupon").hasError("required") && ctx_r0.cambiarform.get("cupon").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("cupon").hasError("minlength") && ctx_r0.cambiarform.get("cupon").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("cupon").hasError("maxlength") && ctx_r0.cambiarform.get("cupon").touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.get("cupon").hasError("pattern") && ctx_r0.cambiarform.get("cupon").touched);
  }
}
function CuponesVPage_ion_card_31_p_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "p", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](1, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](2, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](3, "Canjeado");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
}
function CuponesVPage_ion_card_31_p_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "p", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](1, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](2, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](3, "No Canjeado");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
}
function CuponesVPage_ion_card_31_p_14_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "p", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, "Hasta el d\u00EDa: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](2, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const cupon_r4 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]().$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](cupon_r4.validity);
  }
}
function CuponesVPage_ion_card_31_p_15_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "p", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, "\u00A1Ganaste! ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](2, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const cupon_r4 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]().$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate2"]("", cupon_r4.comisionCant, "", cupon_r4.concepto, "");
  }
}
function CuponesVPage_ion_card_31_p_16_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "p", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, "\u00A1Pudiste ganar! ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](2, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const cupon_r4 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]().$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate2"]("", cupon_r4.comisionCant, "", cupon_r4.concepto, "");
  }
}
function CuponesVPage_ion_card_31_p_17_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](1, "\u00A1Espera m\u00E1s Promociones!");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
  }
}
function CuponesVPage_ion_card_31_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-card")(1, "ion-item", 13);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](2, CuponesVPage_ion_card_31_p_2_Template, 4, 0, "p", 28)(3, CuponesVPage_ion_card_31_p_3_Template, 4, 0, "p", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](4, "ion-grid")(5, "ion-row")(6, "ion-col", 29)(7, "p", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](8, "Cupon: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](9, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](10);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](11, "p", 30)(12, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](13);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](14, CuponesVPage_ion_card_31_p_14_Template, 4, 1, "p", 31)(15, CuponesVPage_ion_card_31_p_15_Template, 4, 2, "p", 31)(16, CuponesVPage_ion_card_31_p_16_Template, 4, 2, "p", 31)(17, CuponesVPage_ion_card_31_p_17_Template, 2, 0, "p", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](18, "ion-col", 29)(19, "a", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("click", function CuponesVPage_ion_card_31_Template_a_click_19_listener() {
      const cupon_r4 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵrestoreView"](_r3).$implicit;
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵresetView"](ctx_r0.drawershowdata(cupon_r4));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](20, "Terminos y Condiciones");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()()()();
  }
  if (rf & 2) {
    const cupon_r4 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", cupon_r4.canjeado != false);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", cupon_r4.canjeado != true);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](cupon_r4.title);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate"](cupon_r4.bolsa);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", cupon_r4.canjeado == false);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", cupon_r4.canjeado == true);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", cupon_r4.canjeado == false);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", cupon_r4.canjeado == false);
  }
}
function CuponesVPage_div_32_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "div", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](1, "img", 36)(2, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](3, "h4");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](4, "\u00A1Nada por aca!");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](5, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](6, "No tienes Cupones Vencidos.");
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("src", "assets/icon/empty/boleto-" + ctx_r0.application + ".png", _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵsanitizeUrl"]);
  }
}
class CuponesVPage {
  constructor(navCtrl, authService, storage, loadingCtrl, modalCtrl, commonUtils) {
    this.navCtrl = navCtrl;
    this.authService = authService;
    this.storage = storage;
    this.loadingCtrl = loadingCtrl;
    this.modalCtrl = modalCtrl;
    this.commonUtils = commonUtils;
    this.mostrados = 0;
    this.canjeando = false;
    this.shouldBounce = true;
    this.dockedHeight = 150;
    this.distanceTop = 0;
    // drawerState = DrawerState.Bottom;
    // states = DrawerState;
    this.minimumHeight = 0;
    this.disableDrag = true;
    this.available = [];
    this.drawobjectcupon = [];
    this.application = _environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
    this.getAvailableCupons();
  }
  dismiss() {
    this.navCtrl.pop();
  }
  goTocupones() {
    this.navCtrl.navigateRoot('/cupones');
  }
  ngOnInit() {
    this.cambiarform = new _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormGroup({
      cupon: new _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.minLength(4), _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.maxLength(20), _angular_forms__WEBPACK_IMPORTED_MODULE_7__.Validators.pattern(this.commonUtils.pattern)])
    });
  }
  doRefreshV(refresher) {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        yield _this.getAvailableCupons();
      } finally {
        refresher.target.complete();
      }
    })();
  }
  getAvailableCupons() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log("Entrando en Cupones 3");
      const loading = yield _this2.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        loading.present();
        const [key, nip] = yield Promise.all([_this2.storage.get('key'), _this2.storage.get('nipc')]);
        const result = yield _this2.authService.postDataLoading('key=' + key + '&nip=' + nip, 'misCupones');
        loading.dismiss();
        console.log("Cupones", result.data);
        for (let i = 0; i < result.data.length; i++) {
          if (result.data[i].canjeado == false && result.data[i].caducado == false) {
            console.log("Disponibles");
          } else {
            _this2.mostrados = result.data.length;
            console.log("Canjeados");
          }
        }
        if (result.exito == false) {} else {
          _this2.available = [];
          for (let i = 0; i < result.data.length; i++) {
            if (result.data[i].caducado != false) {
              if (result.data[i].bolsaID == 3) {
                _this2.concepto = ' Folios CFDI';
              } else if (result.data[i].tipoCom == 1) {
                _this2.concepto = '%';
              } else {
                _this2.concepto = ' PESOS';
              }
              if (result.data[i].bolsaID != 3 && result.data[i].tipoCom == 2) {
                _this2.comisionescant = '$' + result.data[i].comision;
              } else {
                _this2.comisionescant = result.data[i].comision;
              }
              if (result.data[i].comision2 > 0) {
                if (result.data[i].comision3 == 0) {
                  if (result.data[i].tipoCom == 1) {
                    _this2.comisionescant += ', ó Hasta El ' + result.data[i].comision2;
                  } else {
                    _this2.comisionescant += ', ó Hasta ' + result.data[i].comision2;
                  }
                } else {
                  if (result.data[i].bolsaID != 3 && result.data[i].tipoCom == 2) {
                    _this2.comisionescant += ', $' + result.data[i].comision2;
                  } else {
                    _this2.comisionescant += ', ' + result.data[i].comision2;
                  }
                }
              }
              if (result.data[i].comision3 > 0) {
                if (result.data[i].comision4 == 0) {
                  if (result.data[i].tipoCom == 1) {
                    _this2.comisionescant += ', ó Hasta El ' + result.data[i].comision3;
                  } else {
                    _this2.comisionescant += ', ó Hasta ' + result.data[i].comision3;
                  }
                } else {
                  if (result.data[i].bolsaID != 3 && result.data[i].tipoCom == 2) {
                    _this2.comisionescant += ', $' + result.data[i].comision3;
                  } else {
                    _this2.comisionescant += ', ' + result.data[i].comision3;
                  }
                }
              }
              if (result.data[i].comision4 > 0) {
                if (result.data[i].tipoCom == 1) {
                  _this2.comisionescant += ', ó Hasta El ' + result.data[i].comision4;
                } else {
                  if (result.data[i].bolsaID != 3 && result.data[i].tipoCom == 2) {
                    _this2.comisionescant += ', ó Hasta $' + result.data[i].comision4;
                  } else {
                    _this2.comisionescant += ', ó Hasta ' + result[i].comision4;
                  }
                }
              }
              _this2.available.push({
                title: result.data[i].cupon,
                validity: result.data[i].vigFormato,
                terms: result.data[i].descripcion,
                canjeado: result.data[i].canjeado,
                caducado: result.data[i].caducado,
                comision: result.data[i].comision,
                comisionCant: _this2.comisionescant,
                concepto: _this2.concepto,
                bolsa: result.data[i].bolsa
              });
            }
          }
        }
      } catch (error) {
        loading.dismiss();
        console.error("Error en Cupones", error);
        const message = error['message'] ? error['message'] : 'Error al obtener cupones,<br>inténtalo de nuevo';
        _this2.commonUtils.mensajeAlert('Error', message);
      }
    })();
  }
  limpiarCupon() {
    this.cupon = '';
    this.cambiarform.reset();
    this.statusRes = null;
    this.msgcupon = '';
    this.msgcuponfinded = null;
  }
  terminosPage(msgcuponfinded) {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const modal = yield _this3.modalCtrl.create({
        component: _cuponera_terminos_cuponera_terminos_page__WEBPACK_IMPORTED_MODULE_2__.CuponeraTerminosPage,
        componentProps: {
          title: _this3.cupon,
          terminos: msgcuponfinded
        }
      });
      modal.present();
    })();
  }
  CanjearCupon() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this4.canjeando) return;
      _this4.canjeando = true;
      const loading = yield _this4.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        const [key, nip] = yield Promise.all([_this4.storage.get('key'), _this4.storage.get('nipc')]);
        yield loading.present();
        const result = yield _this4.authService.postDataLoading('key=' + key + '&nip=' + nip + '&cupon=' + _this4.cupon, 'canjeCupon');
        loading.dismiss();
        if (result.exito == false) {
          _this4.commonUtils.mensajeAlert('Mensaje', result.mgs);
        } else {
          _this4.commonUtils.mensajeAlert('Mensaje', result.mgs);
          _this4.limpiarCupon();
          _this4.getAvailableCupons();
        }
      } catch (error) {
        console.error("Error en Cupones", error);
        loading.dismiss();
        const message = error['message'] ? error['message'] : 'Error al canjear el cupón,<br>inténtalo de nuevo';
        _this4.commonUtils.mensajeAlert('Ups... ocurrio un error', message);
      } finally {
        _this4.canjeando = false;
      }
    })();
  }
  keyupper(ev) {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this5.cupon = ev.target.value.toLocaleUpperCase();
      const codigo = _this5.cupon;
      if (_this5.cupon.length >= 4) {
        const [key, nip] = yield Promise.all([_this5.storage.get('key'), _this5.storage.get('nipc')]);
        const result = yield _this5.authService.postData('key=' + key + '&nip=' + nip + '&cupon=' + codigo, 'GetCuponTerminos');
        if ((ev.target.value || '').toLocaleUpperCase() !== codigo) return;
        if (result.success == false) {
          _this5.statusRes = result.success;
          _this5.msgcupon = result.msg;
        } else {
          _this5.statusRes = result.success;
          _this5.msgcupon = '';
          _this5.msgcuponfinded = result.msg;
        }
      } else if (_this5.cupon.length < 4) _this5.msgcupon = '';
    })();
  }
  dismissdragger() {
    // this.drawerState = DrawerState.Bottom;
  }
  drawComponent() {
    // this.drawerState = DrawerState.Top;
  }
  drawershowdata(cupon) {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this6.drawobjectcupon = cupon;
      // this.drawComponent();
      let modal = yield _this6.modalCtrl.create({
        component: _cuponera_terminos_cuponera_terminos_page__WEBPACK_IMPORTED_MODULE_2__.CuponeraTerminosPage,
        cssClass: 'popover-contact',
        componentProps: {
          concepto: cupon.concepto,
          title: cupon.title,
          terminos: cupon.terms
        },
        animated: true,
        initialBreakpoint: 0.60,
        breakpoints: [0.7, 0.9]
      });
      modal.present();
    })();
  }
}
_CuponesVPage = CuponesVPage;
_CuponesVPage.ɵfac = function CuponesVPage_Factory(t) {
  return new (t || _CuponesVPage)(_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_3__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_4__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.ModalController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__.commonUtilsProvider));
};
_CuponesVPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdefineComponent"]({
  type: _CuponesVPage,
  selectors: [["app-cupones-v"]],
  decls: 33,
  vars: 10,
  consts: [["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], ["defaultHref", "/inicio", "text", ""], [1, "ion-text-md-center"], [1, "page-cuponesD", "pt-home"], ["slot", "fixed", 3, "ionRefresh"], [1, "sizecardcoupon", "margin-sm-2"], [3, "ngSubmit", "formGroup"], [1, "ion-text-center"], ["class", "poslabel error u-text-red", 4, "ngIf"], ["size", "4", 1, "io-align-center"], ["alt", "Cupon", 1, "u-w-70", 3, "src"], ["size", "8"], [1, "nobg"], ["placeholder", "Ingresa el cup\u00F3n", "label", "Ingresa el cup\u00F3n", "labelPlacement", "stacked", "text-center", "", "required", "", "type", "text", "maxlength", "20", "formControlName", "cupon", "name", "cupon", 1, "inputs", "u-fs-1-1em", 3, "ngModelChange", "ionInput", "ngModel"], ["size", "12", 1, "ion-text-center"], ["ion-button", "", "color", "primary", "type", "submit", 1, "cuponbotton", "u-card-94", 3, "disabled"], ["class", "validations u-enlace-accion", "role", "button", "tabindex", "0", "text-center", "", 3, "click", 4, "ngIf"], ["no-textwrap", "", "class", "validations ion-text-center", "no-lines", "", 4, "ngIf"], [1, "ion-text-end", "ion-padding-horizontal"], [1, "list-card", "margin-sm-2"], [4, "ngFor", "ngForOf"], ["class", "vertical-align-content-cupon", 4, "ngIf"], [1, "poslabel", "error", "u-text-red"], ["role", "button", "tabindex", "0", "text-center", "", 1, "validations", "u-enlace-accion", 3, "click"], ["no-textwrap", "", "no-lines", "", 1, "validations", "ion-text-center"], ["notext-wrap", "", "class", "error", 4, "ngIf"], ["notext-wrap", "", 1, "error"], ["text-right", "", "text-wrap", "", "class", "cupontextbutton", 4, "ngIf"], ["size", "12"], ["text-wrap", ""], ["text-wrap", "", 4, "ngIf"], [4, "ngIf"], ["role", "button", "tabindex", "0", "text-center", "", 1, "posterminos", "u-enlace-accion", 3, "click"], ["text-right", "", "text-wrap", "", 1, "cupontextbutton"], [1, "vertical-align-content-cupon"], ["alt", "", 3, "src"]],
  template: function CuponesVPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 0)(2, "ion-buttons", 1);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](3, "ion-back-button", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](4, "ion-title", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](5, "Cupones vencidos");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](6, "ion-content", 4)(7, "ion-refresher", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ionRefresh", function CuponesVPage_Template_ion_refresher_ionRefresh_7_listener($event) {
        return ctx.doRefreshV($event);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](8, "ion-refresher-content");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](9, "ion-list", 6)(10, "ion-card")(11, "form", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ngSubmit", function CuponesVPage_Template_form_ngSubmit_11_listener() {
        return ctx.cambiarform.valid && ctx.CanjearCupon();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](12, "ion-grid", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](13, CuponesVPage_ion_label_13_Template, 2, 1, "ion-label", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](14, "ion-row")(15, "ion-col", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelement"](16, "img", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](17, "ion-col", 12)(18, "ion-item", 13)(19, "ion-input", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayListener"]("ngModelChange", function CuponesVPage_Template_ion_input_ngModelChange_19_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayBindingSet"](ctx.cupon, $event) || (ctx.cupon = $event);
        return $event;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵlistener"]("ionInput", function CuponesVPage_Template_ion_input_ionInput_19_listener($event) {
        return ctx.keyupper($event);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](20, "ion-col", 15)(21, "ion-button", 16);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](22, " Canjear cup\u00F3n ");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](23, "ion-row")(24, "ion-col", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](25, CuponesVPage_a_25_Template, 2, 0, "a", 17);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](26, CuponesVPage_div_26_Template, 5, 4, "div", 18);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](27, "div", 19)(28, "ion-note");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtext"](29);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementStart"](30, "ion-list", 20);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](31, CuponesVPage_ion_card_31_Template, 21, 8, "ion-card", 21);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtemplate"](32, CuponesVPage_div_32_Template, 7, 1, "div", 22);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵelementEnd"]();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](11);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("formGroup", ctx.cambiarform);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.statusRes == false);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("src", "assets/icon/menuN/cupon-" + ctx.application + ".png", _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵsanitizeUrl"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtwoWayProperty"]("ngModel", ctx.cupon);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("disabled", ctx.cambiarform.invalid || ctx.canjeando);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.statusRes == true);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", (ctx.cambiarform.get("cupon").hasError("minlength") || ctx.cambiarform.get("cupon").hasError("pattern") || ctx.cambiarform.get("cupon").hasError("maxlength") || ctx.cambiarform.get("cupon").hasError("required")) && ctx.cambiarform.get("cupon").touched);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵtextInterpolate1"]("Total: ", ctx.mostrados, "");
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngForOf", ctx.available);
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵproperty"]("ngIf", ctx.available.length == 0);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_10__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_10__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_7__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_7__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.RequiredValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.MaxLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_7__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonList, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonNote, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonRefresher, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonRefresherContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_9__.IonBackButton],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ })

}]);
//# sourceMappingURL=default-src_app_pages_tab-cupones_cupones_cupones-v_cupones-v_page_ts.js.map