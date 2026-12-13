"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_user_editar-perfil_editar-perfil_module_ts"],{

/***/ 41095:
/*!**************************************************************************!*\
  !*** ./src/app/pages/user/editar-perfil/editar-perfil-routing.module.ts ***!
  \**************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   EditarPerfilPageRoutingModule: () => (/* binding */ EditarPerfilPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _editar_perfil_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./editar-perfil.page */ 70345);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _EditarPerfilPageRoutingModule;




const routes = [{
  path: '',
  component: _editar_perfil_page__WEBPACK_IMPORTED_MODULE_0__.EditarPerfilPage
}];
class EditarPerfilPageRoutingModule {}
_EditarPerfilPageRoutingModule = EditarPerfilPageRoutingModule;
_EditarPerfilPageRoutingModule.ɵfac = function EditarPerfilPageRoutingModule_Factory(t) {
  return new (t || _EditarPerfilPageRoutingModule)();
};
_EditarPerfilPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _EditarPerfilPageRoutingModule
});
_EditarPerfilPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](EditarPerfilPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 73046:
/*!******************************************************************!*\
  !*** ./src/app/pages/user/editar-perfil/editar-perfil.module.ts ***!
  \******************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   EditarPerfilPageModule: () => (/* binding */ EditarPerfilPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../shared/shared.module */ 93887);
/* harmony import */ var _editar_perfil_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./editar-perfil-routing.module */ 41095);
/* harmony import */ var _editar_perfil_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./editar-perfil.page */ 70345);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _EditarPerfilPageModule;




class EditarPerfilPageModule {}
_EditarPerfilPageModule = EditarPerfilPageModule;
_EditarPerfilPageModule.ɵfac = function EditarPerfilPageModule_Factory(t) {
  return new (t || _EditarPerfilPageModule)();
};
_EditarPerfilPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _EditarPerfilPageModule
});
_EditarPerfilPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _editar_perfil_routing_module__WEBPACK_IMPORTED_MODULE_1__.EditarPerfilPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](EditarPerfilPageModule, {
    declarations: [_editar_perfil_page__WEBPACK_IMPORTED_MODULE_2__.EditarPerfilPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _editar_perfil_routing_module__WEBPACK_IMPORTED_MODULE_1__.EditarPerfilPageRoutingModule]
  });
})();

/***/ }),

/***/ 70345:
/*!****************************************************************!*\
  !*** ./src/app/pages/user/editar-perfil/editar-perfil.page.ts ***!
  \****************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   EditarPerfilPage: () => (/* binding */ EditarPerfilPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var src_app_services_auth_service_events_service__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/auth-service/events.service */ 97570);
/* harmony import */ var src_app_services_api_api_service__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! src/app/services/api/api.service */ 46929);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @angular/common */ 60316);
/* harmony import */ var _shared_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! ../../../shared/solo-numeros.directive */ 52548);

var _EditarPerfilPage;












function EditarPerfilPage_ng_container_10_ion_note_5_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-note", 13);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"](" ", ctx_r0.validarFormUser("nombre").message, " ");
  }
}
function EditarPerfilPage_ng_container_10_ion_note_10_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-note", 13);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"](" ", ctx_r0.validarFormUser("apellidos").message, " ");
  }
}
function EditarPerfilPage_ng_container_10_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](1, "ion-item", 8)(2, "ion-label", 9);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](3, "Nombre:");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](4, "ion-input", 10);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](5, EditarPerfilPage_ng_container_10_ion_note_5_Template, 2, 1, "ion-note", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](6, "ion-item", 8)(7, "ion-label", 9);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](8, "Apellidos:");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](9, "ion-input", 12);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](10, EditarPerfilPage_ng_container_10_ion_note_10_Template, 2, 1, "ion-note", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r0.formPerfil.controls["nombre"].errors && ctx_r0.formPerfil.controls["nombre"].touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r0.formPerfil.controls["apellidos"].errors && ctx_r0.formPerfil.controls["apellidos"].touched);
  }
}
function EditarPerfilPage_ng_container_11_ion_select_option_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-select-option", 18);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const item_r2 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("value", item_r2.id_carrier);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"](" ", item_r2.nombre, " ");
  }
}
function EditarPerfilPage_ng_container_11_ion_note_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-note", 13);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1, " Selecciona una compa\u00F1ia ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
}
function EditarPerfilPage_ng_container_11_ion_note_9_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-note", 13);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1, " Ingresa un tel\u00E9fono v\u00E1lido ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
}
function EditarPerfilPage_ng_container_11_ion_note_10_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-note", 19)(1, "label", 20)(2, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](3, "Tel\u00E9fono Actual: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](5, "p", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](6, " El n\u00FAmero se actualizar\u00E1 una vez verificado. Cuenta con un plazo de 24h para realizarlo, de lo contrario se mantendr\u00E1 el n\u00FAmero anterior. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"]("", ctx_r0.previous, " ");
  }
}
function EditarPerfilPage_ng_container_11_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](1, "ion-item", 8)(2, "ion-select", 14);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](3, EditarPerfilPage_ng_container_11_ion_select_option_3_Template, 2, 2, "ion-select-option", 15);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](4, EditarPerfilPage_ng_container_11_ion_note_4_Template, 2, 0, "ion-note", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](5, "ion-item", 8)(6, "ion-label", 9);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](7, "Tel\u00E9fono:");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](8, "ion-input", 16);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](9, EditarPerfilPage_ng_container_11_ion_note_9_Template, 2, 0, "ion-note", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](10, EditarPerfilPage_ng_container_11_ion_note_10_Template, 7, 1, "ion-note", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("compareWith", ctx_r0.compareCarrier);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngForOf", ctx_r0.carriers);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r0.formPerfil.controls["carrierID"].errors && ctx_r0.formPerfil.controls["carrierID"].touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r0.formPerfil.controls["telefono"].errors && ctx_r0.formPerfil.controls["telefono"].touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r0.dataPerfil.verify == 0 && ctx_r0.previous != null && ctx_r0.textBtn === "Guardar");
  }
}
function EditarPerfilPage_ng_container_12_ion_note_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-note", 19)(1, "label", 20)(2, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](3, "Correo Actual: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](5, "p", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](6, " El correo se actualizar\u00E1 una vez verificado. Cuenta con un plazo de 24h para realizarlo, de lo contrario se mantendr\u00E1 el correo anterior. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"]("", ctx_r0.previous, " ");
  }
}
function EditarPerfilPage_ng_container_12_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](1, "ion-item", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](2, "ion-input", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](3, EditarPerfilPage_ng_container_12_ion_note_3_Template, 7, 1, "ion-note", 17);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r0.dataPerfil.verify == 0 && ctx_r0.previous != null && ctx_r0.textBtn === "Guardar");
  }
}
function EditarPerfilPage_ng_container_13_ng_container_1_ion_note_6_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-note", 13);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const field_r5 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]().$implicit;
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"](" ", ctx_r0.validarCamposHtml(field_r5.formControlName).res, " ");
  }
}
function EditarPerfilPage_ng_container_13_ng_container_1_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](1, "ion-item", 8)(2, "ion-label", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](4, "ion-input", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("ionInput", function EditarPerfilPage_ng_container_13_ng_container_1_Template_ion_input_ionInput_4_listener() {
      const i_r4 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r3).index;
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r0.checkPassword(i_r4));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](5, "ion-icon", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function EditarPerfilPage_ng_container_13_ng_container_1_Template_ion_icon_click_5_listener() {
      const i_r4 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r3).index;
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r0.hideShowPassword(i_r4));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](6, EditarPerfilPage_ng_container_13_ng_container_1_ion_note_6_Template, 2, 1, "ion-note", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const field_r5 = ctx.$implicit;
    const i_r4 = ctx.index;
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"]("", field_r5.label, ":");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("type", ctx_r0.passwordType[i_r4])("formControlName", field_r5.formControlName);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵattribute"]("aria-label", field_r5.label);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("name", ctx_r0.passwordIcon[i_r4]);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r0.formPerfil.controls[field_r5.formControlName].errors && ctx_r0.formPerfil.controls[field_r5.formControlName].touched);
  }
}
function EditarPerfilPage_ng_container_13_ion_item_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-item", 29)(1, "ion-note", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](2, "ion-icon", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const item_r6 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("name", item_r6.icon)("color", item_r6.color);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"](" ", item_r6.name, " ");
  }
}
function EditarPerfilPage_ng_container_13_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](1, EditarPerfilPage_ng_container_13_ng_container_1_Template, 7, 6, "ng-container", 24)(2, EditarPerfilPage_ng_container_13_ion_item_2_Template, 4, 3, "ion-item", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngForOf", ctx_r0.passwordFields);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngForOf", ctx_r0.passwordCheckList);
  }
}
function EditarPerfilPage_ion_row_14_ion_button_4_Template(rf, ctx) {
  if (rf & 1) {
    const _r8 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-button", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function EditarPerfilPage_ion_row_14_ion_button_4_Template_ion_button_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r8);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r0.resendCode());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](1, " Reenviar ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](2, "ion-icon", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
  }
}
function EditarPerfilPage_ion_row_14_Template(rf, ctx) {
  if (rf & 1) {
    const _r7 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-row")(1, "ion-col", 32)(2, "ion-button", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function EditarPerfilPage_ion_row_14_Template_ion_button_click_2_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r7);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r0.textBtn === "Editar" ? ctx_r0.toggleEditMode() : ctx_r0.updatePerfil());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](4, EditarPerfilPage_ion_row_14_ion_button_4_Template, 3, 0, "ion-button", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("fill", ctx_r0.typeForm === "phone" && ctx_r0.dataPerfil.verify == 0 ? "outline" : "solid")("disabled", ctx_r0.textBtn === "Guardar" && ctx_r0.formPerfil.invalid);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtextInterpolate1"](" ", ctx_r0.textBtn, " ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx_r0.typeForm === "email" && ctx_r0.dataPerfil.verify == 0);
  }
}
function EditarPerfilPage_ion_row_15_Template(rf, ctx) {
  if (rf & 1) {
    const _r9 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-row", 37)(1, "ion-col", 38)(2, "ion-button", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function EditarPerfilPage_ion_row_15_Template_ion_button_click_2_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r9);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r0.updatePerfil());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](3, "Guardar");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("disabled", ctx_r0.formPerfil.invalid);
  }
}
function EditarPerfilPage_ng_container_16_Template(rf, ctx) {
  if (rf & 1) {
    const _r10 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](1, "ion-item", 40)(2, "ion-label", 41)(3, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](4, "C\u00F3digo");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](5, "ion-list", 5)(6, "ion-item", 8)(7, "ion-input", 42);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtwoWayListener"]("ngModelChange", function EditarPerfilPage_ng_container_16_Template_ion_input_ngModelChange_7_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r10);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtwoWayBindingSet"](ctx_r0.codigo, $event) || (ctx_r0.codigo = $event);
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"]($event);
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](8, "ion-button", 43);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function EditarPerfilPage_ng_container_16_Template_ion_button_click_8_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r10);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r0.resendCode());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](9, " Reenviar ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](10, "ion-icon", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](11, "ion-row")(12, "ion-col", 32)(13, "ion-button", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵlistener"]("click", function EditarPerfilPage_ng_container_16_Template_ion_button_click_13_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵrestoreView"](_r10);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵresetView"](ctx_r0.confirmCode());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](14, " Confirmar ");
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("inset", true);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtwoWayProperty"]("ngModel", ctx_r0.codigo);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("disabled", (ctx_r0.codigo == null ? null : ctx_r0.codigo.length) !== 5);
  }
}
class EditarPerfilPage {
  constructor(activatedRoute, commonUtils, authService, alertCtrl, loadingCtrl, storage, events, toastCtrl, api) {
    this.activatedRoute = activatedRoute;
    this.commonUtils = commonUtils;
    this.authService = authService;
    this.alertCtrl = alertCtrl;
    this.loadingCtrl = loadingCtrl;
    this.storage = storage;
    this.events = events;
    this.toastCtrl = toastCtrl;
    this.api = api;
    this.carriers = [];
    this.textBtn = 'Editar';
    this.confirmando = false;
    this.codigo = '';
    this.previous = '';
    this.passwordType = ['password', 'password', 'password'];
    this.passwordIcon = ['eye-off', 'eye-off', 'eye-off'];
    this.passwordFields = [{
      label: 'Contraseña actual',
      formControlName: 'password'
    }, {
      label: 'Nueva contraseña',
      formControlName: 'Newpassword'
    }, {
      label: 'Confirmar contraseña',
      formControlName: 'rPassword'
    }];
    this.passwordCheckList = [{
      name: 'Mínimo 8 caracteres',
      valid: false,
      icon: 'checkmark',
      color: 'medium'
    }, {
      name: 'Al menos una letra mayúscula',
      valid: false,
      icon: 'checkmark',
      color: 'medium'
    }, {
      name: 'Al menos una letra minúscula',
      valid: false,
      icon: 'checkmark',
      color: 'medium'
    }, {
      name: 'Al menos un número',
      valid: false,
      icon: 'checkmark',
      color: 'medium'
    }, {
      name: 'Un caracter especial ($@!.%*#=><{})',
      valid: false,
      icon: 'checkmark',
      color: 'medium'
    }, {
      name: 'No espacios en blanco',
      valid: false,
      icon: 'checkmark',
      color: 'medium'
    }, {
      name: 'La confirmacion coincide con la nueva contraseña',
      valid: false,
      icon: 'checkmark',
      color: 'medium'
    }];
    // Comparador para que ion-select preseleccione la compañía aunque el tipo difiera
    // (carrierID del perfil puede ser number y el id_carrier de la opción string, o viceversa).
    this.compareCarrier = (a, b) => a != null && b != null && String(a) === String(b);
  }
  ngOnInit() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const params = _this.activatedRoute.snapshot.queryParams;
      _this.dataPerfil = params.data;
      _this.typeForm = params.type;
      console.log("Params: ", params);
      if (params.type == 'name') {
        const validatorsName = [_angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.pattern(_this.commonUtils.patternNames), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.minLength(3), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.maxLength(50)];
        _this.formPerfil = new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormGroup({
          nombre: new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl(params.data.nombre, validatorsName),
          apellidos: new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl(params.data.apellidos, validatorsName)
        });
      } else if (params.type == 'phone') {
        _this.formPerfil = new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormGroup({
          telefono: new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl(params.data.telefono, [_angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.pattern(_this.commonUtils.patternPhone), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.minLength(10), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.maxLength(10)]),
          carrierID: new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl(params.data.carrierID, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.required)
        });
        yield _this.getCarriers();
      } else if (params.type == 'email') {
        _this.formPerfil = new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormGroup({
          email: new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl(params.data.email, [_angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.pattern(_this.commonUtils.EMAILPATTERN), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.email])
        });
      } else if (params.type == 'password') {
        const validatorsPassword = [_angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.pattern(_this.commonUtils.myregex), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.minLength(8), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.pattern(_this.commonUtils.nonWhitespaceRegExp)];
        _this.formPerfil = new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormGroup({
          password: new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.required]),
          Newpassword: new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl('', validatorsPassword),
          rPassword: new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl('', validatorsPassword)
        });
        _this.validaPassFn = () => _this.validaPass(_this.formPerfil);
        _this.formPerfil.addValidators(_this.validaPassFn);
      }
      if (params.type != 'password') {
        _this.formPerfil.disable();
      }
      if (params.type == 'email' || params.type == 'phone') {
        _this.validar_key();
      }
    })();
  }
  validar_key() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      let prev;
      [prev] = yield Promise.all([_this2.storage.get(_this2.typeForm + '_old')]);
      _this2.previous = prev;
      console.log('prev', prev);
    })();
  }
  validarFormUser(campo) {
    if (this.formPerfil.get(campo).errors) {
      return this.commonUtils.validarCampos(this.formPerfil.get(campo).errors, campo);
    } else return {
      valid: true,
      message: ''
    };
  }
  validaPass(group) {
    if (group.controls['Newpassword']) {
      const Newpassword = group.controls['Newpassword'].value;
      const rPassword = group.controls['rPassword'].value;
      return Newpassword === rPassword ? null : {
        notSame: true
      };
    } else return null;
  }
  getCarriers() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        const res = yield _this3.authService.postData(null, 'obtenerCompanias');
        if (res.success) _this3.carriers = res.data.carries[0];else _this3.commonUtils.mensajeAlert('Error', res.message, '/inicio');
      } catch (error) {
        console.error("ERROR getCarriers: ", error);
        const message = error.message || 'No se puedo obtener información, Por favor libere espacio e intentelo de nuevo';
        _this3.commonUtils.mensajeAlert('Error', message, '/inicio');
      }
    })();
  }
  toggleEditMode() {
    if (this.formPerfil.enabled) {
      this.formPerfil.disable();
      this.textBtn = 'Editar';
    } else {
      this.formPerfil.enable();
      this.textBtn = 'Guardar';
    }
  }
  updatePerfil() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      var _changesMap$_this4$ty;
      const data = _this4.formPerfil.value;
      const changesMap = {
        name: () => data.nombre !== _this4.dataPerfil.nombre || data.apellidos !== _this4.dataPerfil.apellidos,
        phone: () => data.telefono !== _this4.dataPerfil.telefono || data.carrierID !== _this4.dataPerfil.carrierID,
        email: () => data.email !== _this4.dataPerfil.email,
        password: () => data.password !== data.Newpassword
      };
      const detectChanges = ((_changesMap$_this4$ty = changesMap[_this4.typeForm]) === null || _changesMap$_this4$ty === void 0 ? void 0 : _changesMap$_this4$ty.call(changesMap)) || false;
      if (!detectChanges) {
        const alert = _this4.typeForm === 'password' ? 'La nueva contraseña no puede ser igual a la anterior' : 'No se detectaron cambios';
        _this4.commonUtils.mensajeAlert('Error', alert);
        return;
      }
      let message = `¿Desea guardar los cambios en su ${_this4.typeForm === 'name' ? 'nombre' : _this4.typeForm === 'phone' ? 'número de teléfono' : _this4.typeForm === 'email' ? 'correo electrónico' : 'contraseña'}?`;
      if (['phone', 'email'].includes(_this4.typeForm) && _this4.dataPerfil.verify == 1) {
        message += ` Debera verificar su ${_this4.typeForm === 'phone' ? 'número de teléfono' : 'correo electrónico'} nuevamente` + ` El ${_this4.typeForm === 'phone' ? 'número de teléfono' : 'correo electrónico'} se actualizará una vez verificado.` + ` Cuenta con un plazo de 24h para realizarlo, de lo contrario se mantendrá el ${_this4.typeForm === 'phone' ? 'número de teléfono' : 'correo electrónico'} anterior`;
      }
      const changeCarrier = _this4.typeForm === 'phone' && data.carrierID !== _this4.dataPerfil.carrierID;
      if (_this4.confirmando) return;
      _this4.confirmando = true;
      try {
        const confirm = yield _this4.alertCtrl.create({
          header: 'Actualizar Perfil',
          message,
          buttons: [{
            text: 'Cancelar',
            role: 'cancel'
          }, {
            text: 'Guardar',
            role: 'confirm'
          }]
        });
        yield confirm.present();
        const {
          role
        } = yield confirm.onDidDismiss();
        if (role === 'confirm') yield _this4.updatePerfilData(data, changeCarrier);
      } finally {
        _this4.confirmando = false;
      }
    })();
  }
  updatePerfilData(_x) {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (data, changeCarrier = false) {
      const loading = yield _this5.loadingCtrl.create({
        message: 'Actualizando Perfil...'
      });
      yield loading.present();
      try {
        const [key, nip, perfil] = yield Promise.all([_this5.storage.get('key'), _this5.storage.get('nipc'), _this5.storage.get('perfil')]);
        data.key = key;
        data.nip = nip;
        if (changeCarrier) {
          console.log("Change Carrier", data.carrierID);
          const paramsInfo = {
            key,
            nip,
            nombre: perfil.nombre,
            apellidos: perfil.apellidos,
            carrierID: data.carrierID
          };
          const carrierUpdate = {
            ...perfil,
            carrierID: data.carrierID
          };
          const uri = _this5.commonUtils.buildQueryParams(paramsInfo);
          const resCarrier = yield _this5.authService.postData2(uri, 'changeInfo');
          if (!resCarrier.success) {
            yield loading.dismiss();
            _this5.commonUtils.mensajeAlert('Error', `Error: ${resCarrier.error} - ${resCarrier.message}`);
            return;
          }
          yield _this5.storage.set('perfil', carrierUpdate);
          _this5.events.perfil$.next(carrierUpdate);
        }
        const params = _this5.commonUtils.buildQueryParams(data);
        console.log("Params: ", params);
        const endpointMap = {
          name: 'changeInfo',
          phone: 'changeTel',
          email: 'changeMail',
          password: 'ChangePassword'
        };
        const endpoint = endpointMap[_this5.typeForm];
        const res = _this5.typeForm === 'password' ? yield _this5.authService.postData(params, endpoint) : yield _this5.authService.postData2(params, endpoint);
        yield loading.dismiss();
        console.log("Res update: ", res);
        if (!res.success && !res.validate) {
          _this5.commonUtils.mensajeAlert('Error', `Error: ${res.error || res.code} - ${res.message}`);
        } else {
          if (['phone', 'email'].includes(_this5.typeForm) && _this5.dataPerfil.verify == 1) _this5.storage.set(_this5.typeForm + '_old', _this5.dataPerfil[_this5.typeForm == 'phone' ? 'telefono' : 'email']);
          let updateProfile = {
            ...perfil
          };
          if (endpoint == 'changeMail') {
            updateProfile.mail = data.email;
            updateProfile.verify_email = 0;
            _this5.dataPerfil.verify = 0;
          } else if (endpoint == 'changeTel') {
            updateProfile.telefono = data.telefono;
            updateProfile.verify_phone = 0;
            _this5.dataPerfil.verify = 0;
          } else if (endpoint == 'changeInfo') updateProfile = res.data;
          yield _this5.storage.set('perfil', updateProfile);
          _this5.events.perfil$.next(updateProfile);
          _this5.presentToast(res.message);
          if (_this5.typeForm !== 'password') _this5.toggleEditMode();
        }
      } catch (error) {
        console.error("Error updatePerfilData: ", error);
        yield loading.dismiss();
        _this5.commonUtils.mensajeAlert('Error', 'Error al actualizar la información, por favor intentelo de nuevo');
      }
    }).apply(this, arguments);
  }
  resendCode() {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const endpoint = _this6.typeForm === 'phone' ? 'enviarCodigo' : 'reenvioMail';
      const res = yield _this6.api.call(endpoint, {}, {
        base: 'new',
        loadingText: 'Reenviando codigo...'
      });
      if (!res) return; // error ya alertado
      _this6.presentToast(res.message);
    })();
  }
  confirmCode() {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const perfil = yield _this7.storage.get('perfil');
      const res = yield _this7.api.call('validarTelefonoPerfil', {
        codigo: _this7.codigo
      }, {
        base: 'new',
        loadingText: 'Verificando código...'
      });
      if (!res) return; // error ya alertado
      _this7.presentToast(res.message);
      _this7.dataPerfil.verify = 1;
      perfil.verify_phone = 1;
      yield _this7.storage.set('perfil', perfil);
      _this7.events.perfil$.next(perfil);
    })();
  }
  presentToast(message) {
    var _this8 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const toast = yield _this8.toastCtrl.create({
        duration: 2500,
        message,
        position: 'bottom'
      });
      yield toast.present();
    })();
  }
  hideShowPassword(origin) {
    this.passwordType[origin] = this.passwordType[origin] === 'text' ? 'password' : 'text';
    this.passwordIcon[origin] = this.passwordIcon[origin] === 'eye' ? 'eye-off' : 'eye';
  }
  checkPassword(index) {
    const {
      Newpassword,
      rPassword
    } = this.formPerfil.value;
    if (index === 2 || index === 1) this.passwordCheckList[6].valid = rPassword == Newpassword;
    if (index === 1) {
      this.passwordCheckList[0].valid = /^.{8,}$/.test(Newpassword);
      this.passwordCheckList[1].valid = /[A-Z]/.test(Newpassword);
      this.passwordCheckList[2].valid = /[a-z]/.test(Newpassword);
      this.passwordCheckList[3].valid = /\d/.test(Newpassword);
      this.passwordCheckList[4].valid = /[$@!.%*#=><{}]/.test(Newpassword);
      this.passwordCheckList[5].valid = !/\s/.test(Newpassword);
    }
    this.passwordCheckList.forEach(item => {
      item.color = item.valid ? 'success' : 'danger';
      item.icon = item.valid ? 'checkmark' : 'close';
    });
  }
  validarCamposHtml(campo) {
    console.log("validarCamposHtml", campo);
    if (this.formPerfil.get(campo).errors) {
      return this.commonUtils.validarPass(this.formPerfil.get(campo).errors);
    } else return {
      valid: true,
      res: ''
    };
  }
}
_EditarPerfilPage = EditarPerfilPage;
_EditarPerfilPage.ɵfac = function EditarPerfilPage_Factory(t) {
  return new (t || _EditarPerfilPage)(_angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_angular_router__WEBPACK_IMPORTED_MODULE_9__.ActivatedRoute), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_1__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_10__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_10__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](src_app_services_auth_service_events_service__WEBPACK_IMPORTED_MODULE_4__.EventsService), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_10__.ToastController), _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdirectiveInject"](src_app_services_api_api_service__WEBPACK_IMPORTED_MODULE_5__.ApiService));
};
_EditarPerfilPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵdefineComponent"]({
  type: _EditarPerfilPage,
  selectors: [["app-editar-perfil"]],
  decls: 17,
  vars: 9,
  consts: [["hideBackButton", "true", 1, "toolbar-background"], ["slot", "start"], ["defaultHref", "/mi-perfil", "text", ""], [1, "margin-sm"], ["novalidate", "", 3, "formGroup"], [3, "inset"], [4, "ngIf"], ["class", "ion-justify-content-center", 4, "ngIf"], [1, "input"], ["position", "floating"], ["fill", "outline", "formControlName", "nombre", "aria-label", "Nombre"], ["slot", "error", 4, "ngIf"], ["formControlName", "apellidos", "aria-label", "Apellidos"], ["slot", "error"], ["label", "Compa\u00F1\u00EDa:", "labelPlacement", "stacked", "interface", "popover", "placeholder", "Selecciona una compa\u00F1ia", "formControlName", "carrierID", 3, "compareWith"], [3, "value", 4, "ngFor", "ngForOf"], ["type", "tel", "appSoloNumeros", "", "maxlength", "10", "formControlName", "telefono", "aria-label", "Tel\u00E9fono"], ["color", "primary", "class", "ion-margin-horizontal", 4, "ngIf"], [3, "value"], ["color", "primary", 1, "ion-margin-horizontal"], [1, "fs-13"], [1, "pb-15"], ["lines", "none", 1, "input"], ["labelPlacement", "stacked", "label", "Email", "placeholder", "email@domain.com", "formControlName", "email", "errorText", "Ingresa un correo v\u00E1lido", "email", ""], [4, "ngFor", "ngForOf"], ["class", "mp-0", "lines", "none", "slot", "start", 4, "ngFor", "ngForOf"], ["position", "stacked"], [3, "ionInput", "type", "formControlName"], ["role", "button", "tabindex", "0", "aria-label", "Mostrar u ocultar contrase\u00F1a", "item-end", "", "slot", "end", 1, "passwordIcon2", 3, "click", "name"], ["lines", "none", "slot", "start", 1, "mp-0"], [1, "fs-13", "mp-0"], [3, "name", "color"], [1, "ion-text-center", "ion-padding-top"], ["expand", "block", "color", "primary", 3, "click", "fill", "disabled"], ["expand", "block", "fill", "outline", "color", "primary", 3, "click", 4, "ngIf"], ["expand", "block", "fill", "outline", "color", "primary", 3, "click"], ["slot", "end", "name", "send-outline", "aria-hidden", "true"], [1, "ion-justify-content-center"], ["size", "12", "size-md", "6"], ["expand", "block", "color", "primary", 3, "click", "disabled"], ["lines", "none"], ["color", "primary", 1, "u-fs-md"], ["labelPlacement", "stacked", "label", "C\u00F3digo:", "placeholder", "Ingresa tu codigo", "minLength", "5", "maxLength", "5", 3, "ngModelChange", "ngModel"], ["slot", "end", "fill", "clear", 3, "click"]],
  template: function EditarPerfilPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 0)(2, "ion-buttons", 1);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelement"](3, "ion-back-button", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](4, "ion-title");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtext"](5, "Mis datos personales");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementStart"](6, "ion-content")(7, "ion-grid", 3)(8, "form", 4)(9, "ion-list", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](10, EditarPerfilPage_ng_container_10_Template, 11, 2, "ng-container", 6)(11, EditarPerfilPage_ng_container_11_Template, 11, 5, "ng-container", 6)(12, EditarPerfilPage_ng_container_12_Template, 4, 1, "ng-container", 6)(13, EditarPerfilPage_ng_container_13_Template, 3, 2, "ng-container", 6)(14, EditarPerfilPage_ion_row_14_Template, 5, 4, "ion-row", 6)(15, EditarPerfilPage_ion_row_15_Template, 4, 1, "ion-row", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵtemplate"](16, EditarPerfilPage_ng_container_16_Template, 15, 3, "ng-container", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵelementEnd"]()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"](8);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("formGroup", ctx.formPerfil);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("inset", true);
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx.typeForm === "name");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx.typeForm === "phone");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx.typeForm === "email");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx.typeForm === "password");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx.typeForm !== "password");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx.typeForm === "password");
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_7__["ɵɵproperty"]("ngIf", ctx.typeForm == "phone" && ctx.dataPerfil.verify == 0);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_11__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_11__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_8__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_8__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.MaxLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.EmailValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.NgModel, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonList, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonNote, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonSelect, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonSelectOption, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.SelectValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonBackButton, _shared_solo_numeros_directive__WEBPACK_IMPORTED_MODULE_6__.SoloNumerosDirective],
  styles: [".pb-15[_ngcontent-%COMP%] {\n  padding-left: 15px;\n  padding-right: 15px;\n  font-size: 12.5px !important;\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvcGFnZXMvdXNlci9lZGl0YXItcGVyZmlsL2VkaXRhci1wZXJmaWwucGFnZS5zY3NzIl0sIm5hbWVzIjpbXSwibWFwcGluZ3MiOiJBQUFBO0VBQ0ksa0JBQUE7RUFDQSxtQkFBQTtFQUNBLDRCQUFBO0FBQ0oiLCJzb3VyY2VzQ29udGVudCI6WyIucGItMTV7XG4gICAgcGFkZGluZy1sZWZ0OiAxNXB4O1xuICAgIHBhZGRpbmctcmlnaHQ6IDE1cHg7XG4gICAgZm9udC1zaXplOiAxMi41cHggIWltcG9ydGFudDtcbn0iXSwic291cmNlUm9vdCI6IiJ9 */"]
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
//# sourceMappingURL=src_app_pages_user_editar-perfil_editar-perfil_module_ts.js.map