"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_user_signup_signup_module_ts"],{

/***/ 15256:
/*!***************************************************************!*\
  !*** ./src/app/pages/user/signup/confirmar/confirmar.page.ts ***!
  \***************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ConfirmarPage: () => (/* binding */ ConfirmarPage)
/* harmony export */ });
/* harmony import */ var rxjs__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! rxjs */ 10819);
/* harmony import */ var rxjs_operators__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! rxjs/operators */ 33900);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var src_app_services_captcha_captcha_service__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/app/services/captcha/captcha.service */ 50981);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/common */ 60316);
var _ConfirmarPage;









const _c0 = ["turnstileIframe"];
function ConfirmarPage_ng_container_0_div_51_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](0, "div", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](1, "iframe", 18, 1);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]();
  }
}
function ConfirmarPage_ng_container_0_div_52_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](0, "div", 19)(1, "ion-note", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](2, " No se pudo cargar la validaci\u00F3n de seguridad. Revisa tu conexi\u00F3n. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](3, "ion-button", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵlistener"]("click", function ConfirmarPage_ng_container_0_div_52_Template_ion_button_click_3_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵresetView"](ctx_r1.reintentar());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](4, "ion-icon", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](5, " Reintentar validaci\u00F3n ");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()();
  }
}
function ConfirmarPage_ng_container_0_Template(rf, ctx) {
  if (rf & 1) {
    const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](1, "ion-header")(2, "ion-toolbar", 4)(3, "ion-buttons", 5)(4, "ion-button", 6);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵlistener"]("click", function ConfirmarPage_ng_container_0_Template_ion_button_click_4_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵrestoreView"](_r1);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵresetView"](ctx_r1.dismiss());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](5, "Cancelar");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](6, "ion-title", 7);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](7, "Confirmar Datos");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](8, "ion-content", 8)(9, "ion-card")(10, "ion-card-content", 9)(11, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](12, " Por favor verifique que los ");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](13, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](14, "DATOS");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](15, " que se muestran son los correctos. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](16, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](17, "ion-label")(18, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](19, "Datos de Registo");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](20, "ion-grid")(21, "ion-row")(22, "ion-col", 10)(23, "ion-label", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](24, "Nombre: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](25, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](26, "span", 12)(27, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](28);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](29, "ion-col", 10)(30, "ion-label", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](31, "Apellidos: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](32, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](33, "span", 12)(34, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](35);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](36, "ion-col", 10)(37, "ion-label", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](38, "Correo: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](39, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](40, "span", 12)(41, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](42);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](43, "ion-col", 10)(44, "ion-label", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](45, "Tel\u00E9fono: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](46, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](47, "span", 12)(48, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](49);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](50, "ion-col", 10);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtemplate"](51, ConfirmarPage_ng_container_0_div_51_Template, 3, 0, "div", 13)(52, ConfirmarPage_ng_container_0_div_52_Template, 6, 0, "div", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](53, "div", 7)(54, "p", 15);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](55, "Estas a punto de crear tu cuenta, el n\u00FAmero debe de ser v\u00E1lido ya que te llegar\u00E1 un mensaje para la activaci\u00F3n de cuenta");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](56, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](57, "\u00BFSeguro que tus datos son los correctos?");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](58, "ion-grid")(59, "ion-row")(60, "ion-col", 10)(61, "ion-button", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵlistener"]("click", function ConfirmarPage_ng_container_0_Template_ion_button_click_61_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵrestoreView"](_r1);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵresetView"](ctx_r1.validateToken());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](62, "Crear cuenta");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()()()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"](28);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtextInterpolate"](ctx_r1.nombre);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtextInterpolate"](ctx_r1.apellidos);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtextInterpolate"](ctx_r1.correo);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtextInterpolate1"](" ", ctx_r1.telefono, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵproperty"]("ngIf", ctx_r1.statusTurnstile);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵproperty"]("ngIf", ctx_r1.turnstileError);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"](9);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵproperty"]("disabled", !ctx_r1.turnstileReady);
  }
}
function ConfirmarPage_ng_template_2_ng_container_14_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](1, "ion-spinner", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementContainerEnd"]();
  }
}
function ConfirmarPage_ng_template_2_ng_template_15_ion_grid_0_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](0, "ion-grid")(1, "ion-row")(2, "ion-col", 32)(3, "ion-label", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](4, "Hola: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](5, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](6, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](8, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](9, "ion-label", 33)(10, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](11, "Tu Cuenta ha sido Activada Exitosamente ");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](12, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](13, " No olvides memorizar tus accesos:");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](14, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](15, "ion-label", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](16, "N\u00FAmero Celular: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](17, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](18, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](19);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](20, "ion-label", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](21, "Usuario: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](22, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](23, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](24);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](25, "ion-label", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](26, "Contrase\u00F1a: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](27, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](28, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](29);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](30, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](31, "ion-label", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](32, "Por favor revisa nuevamente tu correo electr\u00F3nico, ahi te hemos enviado tus datos de acceso e instrucciones de como iniciar la Venta de Tiempo Aire y Pago de Servicios.");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](33, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](34, "ion-label", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](35, "En caso de no llegar en tu bandeja de entrada, por favor revisa Correo no Deseado o la bandeja de SPAM");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](36, "br")(37, "ion-icon", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()()();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtextInterpolate"](ctx_r1.userDataConfirmar.NombreCompleto);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"](12);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtextInterpolate"](ctx_r1.userDataConfirmar.NumeroCuenta);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtextInterpolate"](ctx_r1.userDataConfirmar.Usuario);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtextInterpolate"](ctx_r1.userDataConfirmar.Password);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"](8);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵproperty"]("name", "checkmark-circle");
  }
}
function ConfirmarPage_ng_template_2_ng_template_15_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtemplate"](0, ConfirmarPage_ng_template_2_ng_template_15_ion_grid_0_Template, 38, 5, "ion-grid", 3);
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵproperty"]("ngIf", ctx_r1.userDataConfirmar);
  }
}
function ConfirmarPage_ng_template_2_Template(rf, ctx) {
  if (rf & 1) {
    const _r4 = _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 4)(2, "ion-title", 7);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](3, "Datos de Acceso");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](4, "ion-buttons", 23)(5, "ion-button", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵlistener"]("click", function ConfirmarPage_ng_template_2_Template_ion_button_click_5_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵrestoreView"](_r4);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵresetView"](ctx_r1.dismiss());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](6, "ion-icon", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](7, "ion-content", 8)(8, "ion-card", 9)(9, "ion-card-header", 26)(10, "ion-label")(11, "b");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](12, "Cuenta Activada!");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](13, "ion-card-content", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtemplate"](14, ConfirmarPage_ng_template_2_ng_container_14_Template, 2, 0, "ng-container", 3)(15, ConfirmarPage_ng_template_2_ng_template_15_Template, 1, 1, "ng-template", null, 2, _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtemplateRefExtractor"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](17, "ion-footer", 28)(18, "ion-toolbar", 29)(19, "ion-button", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵlistener"]("click", function ConfirmarPage_ng_template_2_Template_ion_button_click_19_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵrestoreView"](_r4);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵresetView"](ctx_r1.goToInicio());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](20, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](21, "Continuar");
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()()()();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"](9);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵproperty"]("ngClass", "border-" + ctx_r1.application);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵproperty"]("ngIf", ctx_r1.cargando);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵproperty"]("color", ctx_r1.application);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵproperty"]("ngClass", "btnA" + ctx_r1.application);
  }
}
class ConfirmarPage {
  set iframeCaptcha(ref) {
    if (ref) this.captcha.cargar(this, ref.nativeElement, () => this.ngZone.run(() => this.onTurnstileError())).catch(() => undefined);
  }
  onMessage(event) {
    if (!this.captcha.aceptarMensaje(this, event)) return;
    // El mensaje viene de un iframe cross-origin dentro de un modal: forzamos que el
    // cambio ocurra dentro de la zona de Angular para que el botón se refresque solo
    // (sin depender de que el usuario toque algún campo).
    this.ngZone.run(() => {
      if (event.data.type === 'turnstile-token') {
        this.tokenTurnstile = event.data.token;
        this.turnstileReady = true; // habilita el botón: Turnstile entregó token
        this.turnstileError = false; // limpia cualquier error previo
      }
      if (event.data.type === 'turnstile-error') {
        console.error('Turns token error', event.data.error);
        this.onTurnstileError();
      }
    });
  }
  constructor(modalCtrl, navCtrl, storage, loadingCtrl, activatedRoute, menuCtrl, ngZone, captcha) {
    this.modalCtrl = modalCtrl;
    this.navCtrl = navCtrl;
    this.storage = storage;
    this.loadingCtrl = loadingCtrl;
    this.activatedRoute = activatedRoute;
    this.menuCtrl = menuCtrl;
    this.ngZone = ngZone;
    this.captcha = captcha;
    this.destroy$ = new rxjs__WEBPACK_IMPORTED_MODULE_4__.Subject();
    //newData: any;
    this.tokenTurnstile = null;
    this.statusTurnstile = false;
    this.turnstileReady = false; // true solo cuando el iframe ya entregó un token válido
    this.turnstileError = false; // true cuando el iframe reporta un error de carga
    this.mostrarConfirmacionModal = false;
    this.cargando = true;
    this.userData = {
      "correo": "",
      "nombre": "",
      "apellidos": "",
      "telefono": ""
    };
    this.menuCtrl.swipeGesture(false);
    this.cargando = true;
    this.mostrarConfirmacionModal = true;
    this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_0__.environment.APPLICATION;
    this.activatedRoute.params.pipe((0,rxjs_operators__WEBPACK_IMPORTED_MODULE_5__.takeUntil)(this.destroy$)).subscribe({
      next: params => {
        this.userData = params['userData'];
        if (this.userData) {
          console.log(this.userData);
          this.mostrarConfirmacionModal = true;
        }
      },
      error: e => console.error(e)
    });
    this.storage.get('userRegistro').then(val => {
      if (val != undefined) {
        this.userDataConfirmar = val; // Guadrar data del storage
        // console.log(val);
      }
      this.cargando = false;
    }).catch(code => {
      console.log(code);
    });
  }
  ngOnDestroy() {
    this.captcha.liberar(this);
    this.destroy$.next();
    this.destroy$.complete();
  }
  validateToken() {
    if (!this.tokenTurnstile) {
      console.log('error en el token');
      return;
    } else {
      this.continuar(this.tokenTurnstile);
    }
  }
  dismiss() {
    this.tokenTurnstile = '';
    this.statusTurnstile = false;
    this.modalCtrl.dismiss({
      continuar: 'false'
    });
  }
  continuar(token_str) {
    this.statusTurnstile = false;
    this.modalCtrl.dismiss({
      continuar: 'true',
      token: token_str
    });
  }
  goToInicio() {
    this.modalCtrl.dismiss();
    this.navCtrl.navigateRoot(['/inicio']);
  }
  ngAfterViewInit() {
    this.statusTurnstile = true;
  }
  recargarIframe() {
    this.tokenTurnstile = null;
    this.turnstileReady = false; // el iframe se reinicia: hay que esperar un token nuevo
    this.turnstileError = false; // partimos de un estado limpio en cada intento
    this.statusTurnstile = false;
    setTimeout(() => {
      this.statusTurnstile = true;
    }, 50);
  }
  /** Se invoca cuando el iframe reporta un error de Turnstile: muestra el reintento manual. */
  onTurnstileError() {
    this.turnstileError = true;
  }
  /** El usuario decide reintentar: recarga el iframe (que limpia banderas). */
  reintentar() {
    this.recargarIframe();
  }
}
_ConfirmarPage = ConfirmarPage;
_ConfirmarPage.ɵfac = function ConfirmarPage_Factory(t) {
  return new (t || _ConfirmarPage)(_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_6__.ModalController), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_7__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_1__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_6__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdirectiveInject"](_angular_router__WEBPACK_IMPORTED_MODULE_8__.ActivatedRoute), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_6__.MenuController), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdirectiveInject"](_angular_core__WEBPACK_IMPORTED_MODULE_3__.NgZone), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdirectiveInject"](src_app_services_captcha_captcha_service__WEBPACK_IMPORTED_MODULE_2__.CaptchaService));
};
_ConfirmarPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineComponent"]({
  type: _ConfirmarPage,
  selectors: [["app-confirmar"]],
  viewQuery: function ConfirmarPage_Query(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵviewQuery"](_c0, 5);
    }
    if (rf & 2) {
      let _t;
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵloadQuery"]()) && (ctx.iframeCaptcha = _t.first);
    }
  },
  hostBindings: function ConfirmarPage_HostBindings(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵlistener"]("message", function ConfirmarPage_message_HostBindingHandler($event) {
        return ctx.onMessage($event);
      }, false, _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵresolveWindow"]);
    }
  },
  inputs: {
    nombre: "nombre",
    apellidos: "apellidos",
    correo: "correo",
    telefono: "telefono",
    telefonoC: "telefonoC"
  },
  decls: 4,
  vars: 1,
  consts: [["mostrarAccesos", ""], ["turnstileIframe", ""], ["dataCargada", ""], [4, "ngIf"], ["hideBackButton", "true", 1, "toolbar-background", "position-fixed"], ["slot", "start"], [3, "click"], [1, "ion-text-center"], [1, "pt-home"], [1, "ion-text-center", "u-p-5pct"], ["size", "12"], [1, "ion-text-wrap"], [1, "text-color-theme"], ["class", "captcha-wrapper", 4, "ngIf"], ["class", "ion-text-center p-2", 4, "ngIf"], [1, "mb-1"], ["type", "button", 2, "display", "block", "margin-left", "auto !important", "margin-right", "auto !important", 3, "click", "disabled"], [1, "captcha-wrapper"], ["name", "captcha-registro", "allowtransparency", "true", 1, "u-turnstile"], [1, "ion-text-center", "p-2"], ["color", "danger", "aria-live", "polite", 1, "u-field-error"], ["fill", "outline", "size", "small", 1, "mt-2", 3, "click"], ["name", "refresh-outline", "slot", "start"], ["slot", "end"], ["icon-only", "", "aria-label", "Cerrar", 3, "click"], ["name", "close-outline"], [3, "ngClass"], [1, "u-p-5pct"], ["no-shadow", "", "no-border", ""], ["no-shadow", "", "no-border", "", 2, "border-radius", "20px 20px 0px 0px !important", "padding-bottom", "10px !important", 3, "color"], ["type", "button", 1, "round", 2, "display", "block", "margin-left", "auto !important", "margin-right", "auto !important", 3, "click", "ngClass"], ["name", "dots", "color", "light"], ["size", "12", 1, "ion-text-center"], [1, "ion-text", "wrap"], [1, "ion-text", "center"], ["color", "danger", 1, "ion-text-center"], [2, "font-size", "50px", "color", "limegreen", 3, "name"]],
  template: function ConfirmarPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtemplate"](0, ConfirmarPage_ng_container_0_Template, 63, 7, "ng-container", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementContainerStart"](1);
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtemplate"](2, ConfirmarPage_ng_template_2_Template, 22, 4, "ng-template", null, 0, _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtemplateRefExtractor"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementContainerEnd"]();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵproperty"]("ngIf", ctx.mostrarConfirmacionModal);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_9__.NgClass, _angular_common__WEBPACK_IMPORTED_MODULE_9__.NgIf, _ionic_angular__WEBPACK_IMPORTED_MODULE_6__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_6__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_6__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_6__.IonCardContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_6__.IonCardHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_6__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_6__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_6__.IonFooter, _ionic_angular__WEBPACK_IMPORTED_MODULE_6__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_6__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_6__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_6__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_6__.IonNote, _ionic_angular__WEBPACK_IMPORTED_MODULE_6__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_6__.IonSpinner, _ionic_angular__WEBPACK_IMPORTED_MODULE_6__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_6__.IonToolbar],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ }),

/***/ 20821:
/*!************************************************************!*\
  !*** ./src/app/pages/user/signup/signup-routing.module.ts ***!
  \************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   SignupPageRoutingModule: () => (/* binding */ SignupPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _signup_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./signup.page */ 67703);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _SignupPageRoutingModule;




const routes = [{
  path: '',
  component: _signup_page__WEBPACK_IMPORTED_MODULE_0__.SignupPage
}, {
  path: 'confirmar',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_user_signup_confirmar_confirmar_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./confirmar/confirmar.module */ 9935)).then(m => m.ConfirmarPageModule)
}];
class SignupPageRoutingModule {}
_SignupPageRoutingModule = SignupPageRoutingModule;
_SignupPageRoutingModule.ɵfac = function SignupPageRoutingModule_Factory(t) {
  return new (t || _SignupPageRoutingModule)();
};
_SignupPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _SignupPageRoutingModule
});
_SignupPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](SignupPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 27996:
/*!****************************************************!*\
  !*** ./src/app/pages/user/signup/signup.module.ts ***!
  \****************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   SignupPageModule: () => (/* binding */ SignupPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _signup_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./signup-routing.module */ 20821);
/* harmony import */ var _signup_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./signup.page */ 67703);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _SignupPageModule;




//import { IonicStorageModule, Storage} from '@ionic/storage';
class SignupPageModule {}
_SignupPageModule = SignupPageModule;
_SignupPageModule.ɵfac = function SignupPageModule_Factory(t) {
  return new (t || _SignupPageModule)();
};
_SignupPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _SignupPageModule
});
_SignupPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule,
  //IonicStorageModule.forRoot(),
  _signup_routing_module__WEBPACK_IMPORTED_MODULE_1__.SignupPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](SignupPageModule, {
    declarations: [_signup_page__WEBPACK_IMPORTED_MODULE_2__.SignupPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule,
    //IonicStorageModule.forRoot(),
    _signup_routing_module__WEBPACK_IMPORTED_MODULE_1__.SignupPageRoutingModule]
  });
})();

/***/ }),

/***/ 67703:
/*!**************************************************!*\
  !*** ./src/app/pages/user/signup/signup.page.ts ***!
  \**************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   SignupPage: () => (/* binding */ SignupPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _capacitor_device__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @capacitor/device */ 67801);
/* harmony import */ var _environments_environment__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ../../../../environments/environment */ 45312);
/* harmony import */ var _confirmar_confirmar_page__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! ./confirmar/confirmar.page */ 15256);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! ../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _services_utils_common_utils__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! ../../../services/utils/common-utils */ 31860);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_14__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var src_app_services_conversiones_conversiones_service__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! src/app/services/conversiones/conversiones.service */ 1435);
/* harmony import */ var src_app_services_chatwoot_chatwoot_service__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! src/app/services/chatwoot/chatwoot.service */ 87233);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_15__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _shared_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! ../../../shared/solo-numeros.directive */ 52548);

var _SignupPage;















const _c0 = ["popover"];
function SignupPage_ng_container_16_ion_item_1_p_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1, " Por favor no dejes este valor en blanco. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
}
function SignupPage_ng_container_16_ion_item_1_p_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1, " Escribe entre 3 y 50 caracteres. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
}
function SignupPage_ng_container_16_ion_item_1_p_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1, " Escribe un Nombre v\u00E1lido. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
}
function SignupPage_ng_container_16_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "ion-item", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](1, SignupPage_ng_container_16_ion_item_1_p_1_Template, 2, 0, "p", 26)(2, SignupPage_ng_container_16_ion_item_1_p_2_Template, 2, 0, "p", 26)(3, SignupPage_ng_container_16_ion_item_1_p_3_Template, 2, 0, "p", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx_r1.errorControl["nombre"].errors["required"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", (ctx_r1.errorControl["nombre"].errors == null ? null : ctx_r1.errorControl["nombre"].errors["minlength"]) || (ctx_r1.errorControl["nombre"].errors == null ? null : ctx_r1.errorControl["nombre"].errors["maxlength"]));
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", (ctx_r1.errorControl["nombre"].errors == null ? null : ctx_r1.errorControl["nombre"].errors["pattern"]) && !(ctx_r1.errorControl["nombre"].errors == null ? null : ctx_r1.errorControl["nombre"].errors["minlength"]));
  }
}
function SignupPage_ng_container_16_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](1, SignupPage_ng_container_16_ion_item_1_Template, 4, 3, "ion-item", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    let tmp_3_0;
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ((tmp_3_0 = ctx_r1.formSignup.get("nombre")) == null ? null : tmp_3_0.invalid) && ((tmp_3_0 = ctx_r1.formSignup.get("nombre")) == null ? null : tmp_3_0.dirty) || ((tmp_3_0 = ctx_r1.formSignup.get("nombre")) == null ? null : tmp_3_0.touched));
  }
}
function SignupPage_ng_container_19_ion_item_1_p_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1, " Por favor no dejes este valor en blanco. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
}
function SignupPage_ng_container_19_ion_item_1_p_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1, " Escribe entre 3 y 50 caracteres. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
}
function SignupPage_ng_container_19_ion_item_1_p_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1, " Escribe un apellido v\u00E1lido. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
}
function SignupPage_ng_container_19_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "ion-item", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](1, SignupPage_ng_container_19_ion_item_1_p_1_Template, 2, 0, "p", 26)(2, SignupPage_ng_container_19_ion_item_1_p_2_Template, 2, 0, "p", 26)(3, SignupPage_ng_container_19_ion_item_1_p_3_Template, 2, 0, "p", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx_r1.errorControl["apellidos"].errors["required"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", (ctx_r1.errorControl["apellidos"].errors == null ? null : ctx_r1.errorControl["apellidos"].errors["minlength"]) || (ctx_r1.errorControl["apellidos"].errors == null ? null : ctx_r1.errorControl["apellidos"].errors["maxlength"]));
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", (ctx_r1.errorControl["apellidos"].errors == null ? null : ctx_r1.errorControl["apellidos"].errors["pattern"]) && !(ctx_r1.errorControl["apellidos"].errors == null ? null : ctx_r1.errorControl["apellidos"].errors["minlength"]));
  }
}
function SignupPage_ng_container_19_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](1, SignupPage_ng_container_19_ion_item_1_Template, 4, 3, "ion-item", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    let tmp_3_0;
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ((tmp_3_0 = ctx_r1.formSignup.get("apellidos")) == null ? null : tmp_3_0.invalid) && ((tmp_3_0 = ctx_r1.formSignup.get("apellidos")) == null ? null : tmp_3_0.dirty) || ((tmp_3_0 = ctx_r1.formSignup.get("apellidos")) == null ? null : tmp_3_0.touched));
  }
}
function SignupPage_ng_container_22_ion_item_1_p_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1, " Por favor no dejes este valor en blanco. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
}
function SignupPage_ng_container_22_ion_item_1_p_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1, " El formato ingresado no es correcto, ingresa un email v\u00E1lido. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
}
function SignupPage_ng_container_22_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "ion-item", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](1, SignupPage_ng_container_22_ion_item_1_p_1_Template, 2, 0, "p", 26)(2, SignupPage_ng_container_22_ion_item_1_p_2_Template, 2, 0, "p", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx_r1.errorControl["email"].errors["required"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx_r1.errorControl["email"].errors["pattern"] || ctx_r1.errorControl["email"].errors["email"]);
  }
}
function SignupPage_ng_container_22_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](1, SignupPage_ng_container_22_ion_item_1_Template, 3, 2, "ion-item", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    let tmp_3_0;
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ((tmp_3_0 = ctx_r1.formSignup.get("email")) == null ? null : tmp_3_0.invalid) && ((tmp_3_0 = ctx_r1.formSignup.get("email")) == null ? null : tmp_3_0.dirty) || ((tmp_3_0 = ctx_r1.formSignup.get("email")) == null ? null : tmp_3_0.touched));
  }
}
function SignupPage_ng_container_25_ion_item_1_p_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1, " Por favor no dejes este valor en blanco. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
}
function SignupPage_ng_container_25_ion_item_1_p_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1, " Escribe s\u00F3lo 10 n\u00FAmeros. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
}
function SignupPage_ng_container_25_ion_item_1_p_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1, " Escribe s\u00F3lo n\u00FAmeros. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
}
function SignupPage_ng_container_25_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "ion-item", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](1, SignupPage_ng_container_25_ion_item_1_p_1_Template, 2, 0, "p", 26)(2, SignupPage_ng_container_25_ion_item_1_p_2_Template, 2, 0, "p", 26)(3, SignupPage_ng_container_25_ion_item_1_p_3_Template, 2, 0, "p", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx_r1.errorControl["telefono"].errors == null ? null : ctx_r1.errorControl["telefono"].errors["required"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", (ctx_r1.errorControl["telefono"].errors == null ? null : ctx_r1.errorControl["telefono"].errors["minlength"]) || (ctx_r1.errorControl["telefono"].errors == null ? null : ctx_r1.errorControl["telefono"].errors["maxlength"]));
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx_r1.errorControl["telefono"].errors == null ? null : ctx_r1.errorControl["telefono"].errors["pattern"]);
  }
}
function SignupPage_ng_container_25_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](1, SignupPage_ng_container_25_ion_item_1_Template, 4, 3, "ion-item", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    let tmp_3_0;
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ((tmp_3_0 = ctx_r1.formSignup.get("telefono")) == null ? null : tmp_3_0.invalid) && ((tmp_3_0 = ctx_r1.formSignup.get("telefono")) == null ? null : tmp_3_0.dirty) || ((tmp_3_0 = ctx_r1.formSignup.get("telefono")) == null ? null : tmp_3_0.touched));
  }
}
function SignupPage_ion_item_26_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "ion-item", 10)(1, "ion-input", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("ionInput", function SignupPage_ion_item_26_Template_ion_input_ionInput_1_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx_r1.validateNumber2($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("minlength", 10)("maxlength", 10);
  }
}
function SignupPage_ng_container_27_ion_item_1_p_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1, " Por favor no dejes este valor en blanco. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
}
function SignupPage_ng_container_27_ion_item_1_p_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1, " Escribe s\u00F3lo 10 d\u00EDgitos. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
}
function SignupPage_ng_container_27_ion_item_1_p_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](1, " Escribe s\u00F3lo n\u00FAmeros. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
}
function SignupPage_ng_container_27_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "ion-item", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](1, SignupPage_ng_container_27_ion_item_1_p_1_Template, 2, 0, "p", 26)(2, SignupPage_ng_container_27_ion_item_1_p_2_Template, 2, 0, "p", 26)(3, SignupPage_ng_container_27_ion_item_1_p_3_Template, 2, 0, "p", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx_r1.errorControl["telefono2"].errors == null ? null : ctx_r1.errorControl["telefono2"].errors["required"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", (ctx_r1.errorControl["telefono2"].errors == null ? null : ctx_r1.errorControl["telefono2"].errors["minlength"]) || (ctx_r1.errorControl["telefono2"].errors == null ? null : ctx_r1.errorControl["telefono2"].errors["maxlength"]));
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx_r1.errorControl["telefono2"].errors == null ? null : ctx_r1.errorControl["telefono2"].errors["pattern"]);
  }
}
function SignupPage_ng_container_27_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](1, SignupPage_ng_container_27_ion_item_1_Template, 4, 3, "ion-item", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    let tmp_3_0;
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ((tmp_3_0 = ctx_r1.formSignup.get("telefono2")) == null ? null : tmp_3_0.invalid) && ((tmp_3_0 = ctx_r1.formSignup.get("telefono2")) == null ? null : tmp_3_0.dirty) || ((tmp_3_0 = ctx_r1.formSignup.get("telefono2")) == null ? null : tmp_3_0.touched));
  }
}
function SignupPage_ng_container_28_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "ion-item", 25)(1, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](2, "Las referencias no coinciden");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
  }
}
function SignupPage_ng_container_28_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](1, SignupPage_ng_container_28_ion_item_1_Template, 3, 0, "ion-item", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    let tmp_3_0;
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx_r1.formSignup.hasError("notEqual") && ((tmp_3_0 = ctx_r1.formSignup.get("telefono2")) == null ? null : tmp_3_0.touched));
  }
}
function SignupPage_ion_item_29_Template(rf, ctx) {
  if (rf & 1) {
    const _r4 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "ion-item", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function SignupPage_ion_item_29_Template_ion_item_click_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r4);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx_r1.presentPopover($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](1, "ion-input", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵpropertyInterpolate"]("value", ctx_r1.carrierText);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("placeholder", ctx_r1.placeholderCarr);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵattribute"]("aria-label", ctx_r1.placeholderCarr);
  }
}
function SignupPage_ion_col_38_Template(rf, ctx) {
  if (rf & 1) {
    const _r5 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "ion-col", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function SignupPage_ion_col_38_Template_ion_col_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r5);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx_r1.chatwoot.abrirOAvisar());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](1, "ion-chip", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](2, "ion-icon", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](3, "ion-label");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](4, "Contactar a Ventas");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()()();
  }
}
function SignupPage_ng_template_39_Template(rf, ctx) {
  if (rf & 1) {
    const _r6 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "ion-col", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function SignupPage_ng_template_39_Template_ion_col_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r6);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx_r1.whatsappLink());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](1, "ion-chip", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](2, "ion-icon", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](3, "ion-label");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](4, "Contactar a Ventas");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()()();
  }
}
function SignupPage_ng_template_43_ion_item_2_Template(rf, ctx) {
  if (rf & 1) {
    const _r7 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "ion-item", 38);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function SignupPage_ng_template_43_ion_item_2_Template_ion_item_click_0_listener() {
      const item_r8 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r7).$implicit;
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx_r1.selectCarrier(item_r8));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](1, "img", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const item_r8 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵpropertyInterpolate"]("src", item_r8.logo, _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵsanitizeUrl"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtextInterpolate1"](" ", item_r8.nombre, " ");
  }
}
function SignupPage_ng_template_43_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "ion-content", 36)(1, "ion-list");
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](2, SignupPage_ng_template_43_ion_item_2_Template, 3, 2, "ion-item", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngForOf", ctx_r1.carriers);
  }
}
class SignupPage {
  constructor(navCtrl, authService, loadingCtrl, storage, modalController, platform, menuCtrl, commonUtils, route, conversiones, chatwoot) {
    this.navCtrl = navCtrl;
    this.authService = authService;
    this.loadingCtrl = loadingCtrl;
    this.storage = storage;
    this.modalController = modalController;
    this.platform = platform;
    this.menuCtrl = menuCtrl;
    this.commonUtils = commonUtils;
    this.route = route;
    this.conversiones = conversiones;
    this.chatwoot = chatwoot;
    this.isOpen = false;
    this.disabled = false;
    this.showPassword = false;
    this.showCompany = false;
    this.btnEnviar = "Crear cuenta";
    this.carriers = [];
    this.carrierText = 'Selecciona tu compañía';
    this.placeholderCarr = '';
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this.menuCtrl.swipeGesture(false);
      _this.application = _environments_environment__WEBPACK_IMPORTED_MODULE_2__.environment.APPLICATION;
      _this.currentversion = _environments_environment__WEBPACK_IMPORTED_MODULE_2__.environment.VERSION;
      _this.platformVersion = _this.platform.platforms();
      _this.via = _this.application == "taecel" ? "1" : "2";
      _this.OSv = _this.platformVersion[0];
      _this.placeholderCarr = _this.application === 'pagolatino' ? 'Selecciona tu compañia (opcional)' : 'Selecciona tu compañia';
      const validatorsNames = [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.minLength(3), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.maxLength(50), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.pattern(_this.commonUtils.patternNames)];
      const validatorsPhone = [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.minLength(10), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.maxLength(10), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.pattern(_this.commonUtils.patternPhone)];
      const {
        telefono
      } = _this.route.snapshot.queryParams;
      if (telefono) {
        _this.showCompany = true;
        _this.showPassword = true;
      }
      const reqCarrier = _this.application === 'pagolatino' ? [] : [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.required];
      _this.formSignup = new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormGroup({
        nombre: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl('', validatorsNames),
        apellidos: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl('', validatorsNames),
        email: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.pattern(_this.commonUtils.EMAILPATTERN), _angular_forms__WEBPACK_IMPORTED_MODULE_11__.Validators.email]),
        telefono: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl(telefono || '', validatorsPhone),
        telefono2: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl(telefono || '', validatorsPhone),
        carrier: new _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControl('', reqCarrier)
      });
      _this.formSignup.addValidators(() => _this.equalNumber(_this.formSignup));
      _this.getCarriers();
    })();
  }
  equalNumber(group) {
    const telefono = group.controls['telefono'].value;
    const telefono2 = group.controls['telefono2'].value;
    return telefono === telefono2 ? null : {
      notEqual: true
    };
  }
  validateNumber(event) {
    const number = event.target.value;
    if (number.length === 10) this.showPassword = true;else this.showPassword = false;
  }
  validateNumber2(event) {
    const number = event.target.value;
    if (number.length === 10) this.showCompany = true;else this.showCompany = false;
  }
  get errorControl() {
    return this.formSignup.controls;
  }
  getCarriers() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        const res = yield _this2.authService.postData(null, 'obtenerCompanias');
        console.log("res: ", res);
        if (res.success) _this2.carriers = res.data.carries[0];else {
          console.log("res.success == false: ", res);
          _this2.commonUtils.mensajeAlert('Error', res.message, '/home');
        }
      } catch (error) {
        console.error("ERROR getCarriers: ", error);
        const message = error.message || 'No se puede completar el registro, intente más tarde.';
        _this2.commonUtils.mensajeAlert('Error', message, '/home');
      }
    })();
  }
  whatsappLink() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log("go to what");
      const infoApp = yield _this3.authService.getInfoApp();
      if (infoApp) {
        const phone = infoApp.whatsapp.replace(/\s+/g, '');
        const url = _this3.application == 'pagolatino' ? "https://wa.me/1" : "https://wa.me/521";
        window.location.href = url + phone + "?text=Hola, necesito ayuda en mi app " + _this3.application;
      }
    })();
  }
  //confirma datos
  signup() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      var _result$data;
      if (_this4.disabled) return;
      _this4.disabled = true;
      const {
        nombre,
        apellidos,
        email,
        telefono,
        telefono2
      } = _this4.formSignup.value;
      const popover = yield _this4.modalController.create({
        component: _confirmar_confirmar_page__WEBPACK_IMPORTED_MODULE_3__.ConfirmarPage,
        componentProps: {
          nombre,
          apellidos,
          correo: email,
          telefono,
          telefonoC: telefono2
        },
        cssClass: 'popover-reference'
      });
      popover.present();
      //Esperar confirmación de modal
      const result = yield popover.onWillDismiss();
      _this4.siguiente = (_result$data = result.data) === null || _result$data === void 0 ? void 0 : _result$data['continuar'];
      console.log("RETURNDISMISS::", _this4.siguiente);
      if (_this4.siguiente == 'true') {
        _this4.userData = _this4.formSignup.value;
        _this4.continuar(result.data['token']);
      } else _this4.disabled = false;
    })();
  }
  continuar(token) {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this5.disabled = true;
      const loading = yield _this5.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        loading.present();
        const info = yield _capacitor_device__WEBPACK_IMPORTED_MODULE_1__.Device.getInfo();
        const id = yield _capacitor_device__WEBPACK_IMPORTED_MODULE_1__.Device.getId();
        let params = {
          correo: _this5.userData.email,
          nombre: _this5.userData.nombre,
          apellidos: _this5.userData.apellidos,
          telefono: _this5.userData.telefono,
          imei: id.identifier,
          name: info.model,
          // carrierID: this.carrierID,
          type: 1,
          via: _this5.via,
          'cf-turnstile': token
        };
        if (_this5.carrierID != undefined && _this5.carrierID.length > 0) params.carrierID = _this5.carrierID;
        // A la vez y con tiempo límite (ConversionesService): ninguno traba el registro.
        const [instancia, referrer, referrerMeta] = yield Promise.all([_this5.conversiones.instanciaFirebase(), _this5.conversiones.referrerInstalacion(), _this5.conversiones.referrerMeta()]);
        // Con el app_instance_id el servidor manda registro, activacion y primera compra a esta
        // instalacion (Google Analytics), aunque el cliente active o compre en otro dispositivo.
        if (instancia) params.app_instance_id = instancia;
        // Campaña con la que se instaló la app (Google Play, solo Android): la cuenta queda ligada a ella.
        // El plugin la guardó al primer arranque, así que llega aunque se registre días después.
        if (referrer) {
          // En hex: el de Meta trae decenas de % y comillas que el firewall del servidor y Cloudflare bloquean.
          params.install_referrer_hex = _this5.conversiones.hex(referrer.referrer.substring(0, 4000));
          if (referrer.clickTimestamp) params.install_click_ts = referrer.clickTimestamp;
        }
        // Anuncio de Meta (Facebook / Instagram) que Play no trae: vista o clic en otra sesión. El servidor
        // lo usa solo si el de Play no trae campaña.
        if (referrerMeta) params.meta_install_referrer_hex = referrerMeta;
        const uri = _this5.commonUtils.serializeParams(params);
        const result = yield _this5.authService.postData(uri, 'registro');
        loading.dismiss();
        if (result.validate == false || result.success == false) {
          _this5.commonUtils.mensajeAlert('Validación', result.message);
          _this5.disabled = false;
          return;
        }
        yield Promise.all([_this5.storage.set('key', result.key), _this5.storage.set('codeAct', result.codeAct), _this5.storage.set('nipTemp', result.nipTemp)]);
        const data = {
          origin: 'signup',
          telefono: _this5.userData.telefono
        };
        _this5.navCtrl.navigateForward('/token', {
          animated: true,
          animationDirection: 'forward',
          queryParams: data
        });
      } catch (error) {
        loading.dismiss();
        console.error("error", error);
        const message = error['message'] ? error['message'] : 'Error al Registrarte<br>Intentalo de Nuevo';
        _this5.commonUtils.mensajeAlert('Error', message);
        _this5.disabled = false;
      }
    })();
  }
  forgotPassword() {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this6.navCtrl.navigateRoot('/login/login-modal', {
        queryParams: {
          origin: 'recuperar'
        }
      });
    })();
  }
  presentPopover(e) {
    this.popover.event = e;
    this.isOpen = true;
  }
  selectCarrier(carrier) {
    this.formSignup.patchValue({
      carrier: carrier.id_carrier
    });
    this.carrierText = carrier.nombre;
    this.carrierID = carrier.id_carrier;
    this.popover.dismiss();
  }
}
_SignupPage = SignupPage;
_SignupPage.ɵfac = function SignupPage_Factory(t) {
  return new (t || _SignupPage)(_angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_12__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_13__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_5__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_13__.ModalController), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_12__.Platform), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_13__.MenuController), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_6__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](_angular_router__WEBPACK_IMPORTED_MODULE_14__.ActivatedRoute), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](src_app_services_conversiones_conversiones_service__WEBPACK_IMPORTED_MODULE_7__.ConversionesService), _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdirectiveInject"](src_app_services_chatwoot_chatwoot_service__WEBPACK_IMPORTED_MODULE_8__.ChatwootService));
};
_SignupPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵdefineComponent"]({
  type: _SignupPage,
  selectors: [["app-signup"]],
  viewQuery: function SignupPage_Query(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵviewQuery"](_c0, 5);
    }
    if (rf & 2) {
      let _t;
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵloadQuery"]()) && (ctx.popover = _t.first);
    }
  },
  decls: 45,
  vars: 23,
  consts: [["botonWhatsapp", ""], ["popover", ""], ["slot", "start"], ["defaultHref", "/home", "text", ""], ["slot", "", 1, "logo-small", "ion-text-center"], ["alt", "Logo", 1, "logo-white", 3, "src"], [1, "margin-sm"], ["alt", "Crear cuenta", 3, "src"], ["size", "12"], [1, "form_signup", 3, "ngSubmit", "formGroup"], [1, "nobg"], ["type", "text", "formControlName", "nombre", "placeholder", "Escribe tu nombre", "label", "Escribe tu nombre", "labelPlacement", "stacked", 1, "inputs", 3, "minlength", "maxlength"], [4, "ngIf"], ["type", "text", "formControlName", "apellidos", "placeholder", "Escribe tus apellidos", "label", "Escribe tus apellidos", "labelPlacement", "stacked", 1, "inputs", 3, "minlength", "maxlength"], ["type", "email", "formControlName", "email", "placeholder", "Escribe tu correo", "label", "Escribe tu correo", "labelPlacement", "stacked", 1, "inputs"], ["type", "tel", "appSoloNumeros", "", "clearInput", "", "formControlName", "telefono", "placeholder", "Escribe tu n\u00FAmero celular", "label", "Escribe tu n\u00FAmero celular", "labelPlacement", "stacked", 1, "inputs", 3, "ionInput", "minlength", "maxlength"], ["class", "nobg", 4, "ngIf"], ["class", "nobg", "button", "true", "detail", "true", 3, "click", 4, "ngIf"], [1, "pt-2", "ion-text-center"], ["type", "submit", "size", "large", "expand", "block", 1, "round", 3, "ngClass", "disabled"], [1, "ion-margin-bottom", "ion-margin-top", "ion-text-center"], ["role", "button", "tabindex", "0", 1, "u-enlace-accion", 3, "click"], ["role", "button", "tabindex", "0", "size", "12", "class", "ion-text-center", 3, "click", 4, "ngIf", "ngIfElse"], ["side", "top", "alignment", "center", "size", "cover", 1, "popover-carrier", 3, "didDismiss", "isOpen"], ["lines", "none", "class", "nomp", 4, "ngIf"], ["lines", "none", 1, "nomp"], ["class", "error-campo nomp", 4, "ngIf"], [1, "error-campo", "nomp"], ["type", "tel", "appSoloNumeros", "", "clearInput", "", "formControlName", "telefono2", "placeholder", "Confirma tu n\u00FAmero de celular", "label", "Confirma tu n\u00FAmero de celular", "labelPlacement", "stacked", 1, "inputs", 3, "ionInput", "minlength", "maxlength"], ["button", "true", "detail", "true", 1, "nobg", 3, "click"], ["formControlName", "carrier", "type", "text", "readonly", "", 1, "inputs", 3, "placeholder", "value"], ["role", "button", "tabindex", "0", "size", "12", 1, "ion-text-center", 3, "click"], [1, "chip-chat", "u-chip-boton"], ["name", "chatbubbles-outline"], ["color", "success", 1, "whatsapp", "u-chip-boton"], ["name", "logo-whatsapp"], [1, "ion-padding"], [3, "click", 4, "ngFor", "ngForOf"], [3, "click"], ["alt", "Logo del operador", 1, "carrier-logo", 3, "src"]],
  template: function SignupPage_Template(rf, ctx) {
    if (rf & 1) {
      const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵgetCurrentView"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar")(2, "ion-buttons", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](3, "ion-back-button", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](4, "ion-title")(5, "div", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](6, "img", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](7, "ion-content")(8, "ion-grid", 6)(9, "ion-row")(10, "ion-col");
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](11, "img", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](12, "ion-col", 8)(13, "form", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("ngSubmit", function SignupPage_Template_form_ngSubmit_13_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.signup());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](14, "ion-item", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](15, "ion-input", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](16, SignupPage_ng_container_16_Template, 2, 1, "ng-container", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](17, "ion-item", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](18, "ion-input", 13);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](19, SignupPage_ng_container_19_Template, 2, 1, "ng-container", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](20, "ion-item", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](21, "ion-input", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](22, SignupPage_ng_container_22_Template, 2, 1, "ng-container", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](23, "ion-item", 10)(24, "ion-input", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("ionInput", function SignupPage_Template_ion_input_ionInput_24_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.validateNumber($event));
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](25, SignupPage_ng_container_25_Template, 2, 1, "ng-container", 12)(26, SignupPage_ion_item_26_Template, 2, 2, "ion-item", 16)(27, SignupPage_ng_container_27_Template, 2, 1, "ng-container", 12)(28, SignupPage_ng_container_28_Template, 2, 1, "ng-container", 12)(29, SignupPage_ion_item_29_Template, 2, 3, "ion-item", 17);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](30, "div", 18)(31, "ion-button", 19);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](32);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](33, "p", 20)(34, "a", 21);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("click", function SignupPage_Template_a_click_34_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.forgotPassword());
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](35, " \u00BFYa tienes una cuenta?");
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](36, "u");
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtext"](37, " Recup\u00E9rala aqu\u00ED");
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](38, SignupPage_ion_col_38_Template, 5, 0, "ion-col", 22)(39, SignupPage_ng_template_39_Template, 5, 0, "ng-template", null, 0, _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplateRefExtractor"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementStart"](41, "ion-popover", 23, 1);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵlistener"]("didDismiss", function SignupPage_Template_ion_popover_didDismiss_41_listener() {
        _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵrestoreView"](_r1);
        return _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵresetView"](ctx.isOpen = false);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtemplate"](43, SignupPage_ng_template_43_Template, 3, 1, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵelement"](44, "ion-footer");
    }
    if (rf & 2) {
      let tmp_16_0;
      let tmp_17_0;
      const botonWhatsapp_r9 = _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵreference"](40);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("src", "assets/img/logo_" + ctx.application + ".svg", _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵsanitizeUrl"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("src", "assets/img/crear-cuenta-" + ctx.application + ".svg", _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵsanitizeUrl"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("formGroup", ctx.formSignup);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("minlength", 3)("maxlength", 50);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx.formSignup && ctx.formSignup.get("nombre").errors);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("minlength", 3)("maxlength", 50);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx.formSignup && ctx.formSignup.get("apellidos").errors);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx.formSignup && ctx.formSignup.get("email").errors);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("minlength", 10)("maxlength", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx.formSignup && ctx.formSignup.get("telefono").errors);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx.showPassword);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx.formSignup && ((tmp_16_0 = ctx.formSignup.get("telefono2")) == null ? null : tmp_16_0.errors) && ctx.showPassword);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx.formSignup && !((tmp_17_0 = ctx.formSignup.get("telefono2")) == null ? null : tmp_17_0.errors) && ctx.showPassword);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx.application !== "pagolatino" && ctx.showCompany && ctx.showPassword && !ctx.formSignup.hasError("notEqual"));
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngClass", "btnA" + ctx.application)("disabled", ctx.formSignup.invalid || ctx.disabled);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵtextInterpolate1"](" ", ctx.btnEnviar, " ");
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("ngIf", ctx.chatwoot.disponible)("ngIfElse", botonWhatsapp_r9);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_10__["ɵɵproperty"]("isOpen", ctx.isOpen);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_15__.NgClass, _angular_common__WEBPACK_IMPORTED_MODULE_15__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_15__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_11__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_11__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.MinLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.MaxLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_11__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonChip, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonFooter, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonList, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonPopover, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_13__.IonBackButton, _shared_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_9__.SoloNumerosDirective],
  styles: ["@charset \"UTF-8\";\n.popover-carrier[_ngcontent-%COMP%] {\n  height: 75%;\n}\n\n\n\nion-chip.chip-chat[_ngcontent-%COMP%] {\n  background: var(--ion-color-primary);\n  color: var(--ion-color-primary-contrast, #ffffff);\n}\n\nion-chip.chip-chat[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%] {\n  color: var(--ion-color-primary-contrast, #ffffff);\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvcGFnZXMvdXNlci9zaWdudXAvc2lnbnVwLnBhZ2Uuc2NzcyJdLCJuYW1lcyI6W10sIm1hcHBpbmdzIjoiQUFBQSxnQkFBZ0I7QUFBaEI7RUFDRSxXQUFBO0FBRUY7O0FBQ0EsZ0hBQUE7QUFDQTtFQUNFLG9DQUFBO0VBQ0EsaURBQUE7QUFFRjs7QUFBQTtFQUNFLGlEQUFBO0FBR0YiLCJzb3VyY2VzQ29udGVudCI6WyIucG9wb3Zlci1jYXJyaWVyIHtcbiAgaGVpZ2h0OiA3NSU7XG59XG5cbi8qIMOCwqtDb250YWN0YXIgYSBWZW50YXPDgsK7IHBvciBlbCBjaGF0OiByZWxsZW5vIGNvbiBlbCBwcmltYXJpbyBkZSBsYSBtYXJjYSAoaWd1YWwgcXVlIMOCwqtDaGF0IGVuIGzDg8KtbmVhw4LCuyBkZSBBeXVkYSkuICovXG5pb24tY2hpcC5jaGlwLWNoYXQge1xuICBiYWNrZ3JvdW5kOiB2YXIoLS1pb24tY29sb3ItcHJpbWFyeSk7XG4gIGNvbG9yOiB2YXIoLS1pb24tY29sb3ItcHJpbWFyeS1jb250cmFzdCwgI2ZmZmZmZik7XG59XG5pb24tY2hpcC5jaGlwLWNoYXQgaW9uLWljb24ge1xuICBjb2xvcjogdmFyKC0taW9uLWNvbG9yLXByaW1hcnktY29udHJhc3QsICNmZmZmZmYpO1xufVxuIl0sInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ })

}]);
//# sourceMappingURL=src_app_pages_user_signup_signup_module_ts.js.map