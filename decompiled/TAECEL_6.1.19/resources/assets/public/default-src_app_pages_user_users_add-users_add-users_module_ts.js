"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["default-src_app_pages_user_users_add-users_add-users_module_ts"],{

/***/ 63174:
/*!************************************************************************!*\
  !*** ./src/app/pages/user/users/add-users/add-users-routing.module.ts ***!
  \************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   AddUsersPageRoutingModule: () => (/* binding */ AddUsersPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _add_users_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./add-users.page */ 44472);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _AddUsersPageRoutingModule;




const routes = [{
  path: '',
  component: _add_users_page__WEBPACK_IMPORTED_MODULE_0__.AddUsersPage
}];
class AddUsersPageRoutingModule {}
_AddUsersPageRoutingModule = AddUsersPageRoutingModule;
_AddUsersPageRoutingModule.ɵfac = function AddUsersPageRoutingModule_Factory(t) {
  return new (t || _AddUsersPageRoutingModule)();
};
_AddUsersPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _AddUsersPageRoutingModule
});
_AddUsersPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](AddUsersPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 64495:
/*!****************************************************************!*\
  !*** ./src/app/pages/user/users/add-users/add-users.module.ts ***!
  \****************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   AddUsersPageModule: () => (/* binding */ AddUsersPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../../shared/shared.module */ 93887);
/* harmony import */ var _add_users_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./add-users-routing.module */ 63174);
/* harmony import */ var _add_users_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./add-users.page */ 44472);
/* harmony import */ var src_app_components_components_module__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/components/components.module */ 55553);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @angular/core */ 37580);
var _AddUsersPageModule;





class AddUsersPageModule {}
_AddUsersPageModule = AddUsersPageModule;
_AddUsersPageModule.ɵfac = function AddUsersPageModule_Factory(t) {
  return new (t || _AddUsersPageModule)();
};
_AddUsersPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineNgModule"]({
  type: _AddUsersPageModule
});
_AddUsersPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _add_users_routing_module__WEBPACK_IMPORTED_MODULE_1__.AddUsersPageRoutingModule, src_app_components_components_module__WEBPACK_IMPORTED_MODULE_3__.ComponentsModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵsetNgModuleScope"](AddUsersPageModule, {
    declarations: [_add_users_page__WEBPACK_IMPORTED_MODULE_2__.AddUsersPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _add_users_routing_module__WEBPACK_IMPORTED_MODULE_1__.AddUsersPageRoutingModule, src_app_components_components_module__WEBPACK_IMPORTED_MODULE_3__.ComponentsModule]
  });
})();

/***/ }),

/***/ 44472:
/*!**************************************************************!*\
  !*** ./src/app/pages/user/users/add-users/add-users.page.ts ***!
  \**************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   AddUsersPage: () => (/* binding */ AddUsersPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var rxjs__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! rxjs */ 10819);
/* harmony import */ var rxjs_operators__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! rxjs/operators */ 33900);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ../../../../services/auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! src/app/services/utils/common-utils */ 31860);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @angular/common */ 60316);

var _AddUsersPage;












const _c0 = () => [0, 0.25, 0.5, 0.75];
function AddUsersPage_div_7_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 20)(1, "ion-grid")(2, "ion-row", 26)(3, "ion-col", 22)(4, "p", 27)(5, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()()()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate1"]("Usuario: ", ctx_r0.usuario, "");
  }
}
function AddUsersPage_ion_select_option_14_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-select-option", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const item_r2 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("value", item_r2.id_rol);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate1"](" ", item_r2.nombre, " ");
  }
}
function AddUsersPage_div_15_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " Por favor Selecciona un Rol ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_div_15_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](1, AddUsersPage_div_15_div_1_Template, 2, 0, "div", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.controls["rol"] == null ? null : ctx_r0.cambiarform.controls["rol"].errors == null ? null : ctx_r0.cambiarform.controls["rol"].errors["required"]);
  }
}
function AddUsersPage_div_17_div_5_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " Por favor no dejes este valor en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_div_17_div_5_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " Minimo de 6 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_div_17_div_5_div_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " Maximo de 30 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_div_17_div_5_div_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " Sin espacios en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_div_17_div_5_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](1, AddUsersPage_div_17_div_5_div_1_Template, 2, 0, "div", 30)(2, AddUsersPage_div_17_div_5_div_2_Template, 2, 0, "div", 30)(3, AddUsersPage_div_17_div_5_div_3_Template, 2, 0, "div", 30)(4, AddUsersPage_div_17_div_5_div_4_Template, 2, 0, "div", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.controls["usuario"] == null ? null : ctx_r0.cambiarform.controls["usuario"].errors == null ? null : ctx_r0.cambiarform.controls["usuario"].errors["required"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.controls["usuario"] == null ? null : ctx_r0.cambiarform.controls["usuario"].errors == null ? null : ctx_r0.cambiarform.controls["usuario"].errors["minlength"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.controls["usuario"] == null ? null : ctx_r0.cambiarform.controls["usuario"].errors == null ? null : ctx_r0.cambiarform.controls["usuario"].errors["maxlength"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", (ctx_r0.cambiarform.controls["usuario"] == null ? null : ctx_r0.cambiarform.controls["usuario"].errors == null ? null : ctx_r0.cambiarform.controls["usuario"].errors["pattern"]) || ctx_r0.validarEspacio());
  }
}
function AddUsersPage_div_17_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div")(1, "ion-label", 7);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](2, " Usuario");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](3, "ion-item", 8)(4, "ion-input", 32);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayListener"]("ngModelChange", function AddUsersPage_div_17_Template_ion_input_ngModelChange_4_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r3);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayBindingSet"](ctx_r0.usuario, $event) || (ctx_r0.usuario = $event);
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"]($event);
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](5, AddUsersPage_div_17_div_5_Template, 5, 4, "div", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](6, "hr");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("readonly", ctx_r0.readonlyuser);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayProperty"]("ngModel", ctx_r0.usuario);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.controls["usuario"] && ctx_r0.cambiarform.controls["usuario"].errors && ctx_r0.cambiarform.controls["usuario"].invalid && ctx_r0.cambiarform.controls["usuario"].touched);
  }
}
function AddUsersPage_div_22_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " Sin espacios en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_div_22_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " Por favor no dejes este valor en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_div_22_div_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " Minimo de 3 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_div_22_div_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " Maximo de 30 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_div_22_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](1, AddUsersPage_div_22_div_1_Template, 2, 0, "div", 30)(2, AddUsersPage_div_22_div_2_Template, 2, 0, "div", 30)(3, AddUsersPage_div_22_div_3_Template, 2, 0, "div", 30)(4, AddUsersPage_div_22_div_4_Template, 2, 0, "div", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.controls["nombre"] == null ? null : ctx_r0.cambiarform.controls["nombre"].errors == null ? null : ctx_r0.cambiarform.controls["nombre"].errors["pattern"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.controls["nombre"] == null ? null : ctx_r0.cambiarform.controls["nombre"].errors == null ? null : ctx_r0.cambiarform.controls["nombre"].errors["required"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.controls["nombre"] == null ? null : ctx_r0.cambiarform.controls["nombre"].errors == null ? null : ctx_r0.cambiarform.controls["nombre"].errors["minlength"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.controls["nombre"] == null ? null : ctx_r0.cambiarform.controls["nombre"].errors == null ? null : ctx_r0.cambiarform.controls["nombre"].errors["maxlength"]);
  }
}
function AddUsersPage_div_28_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " Sin espacios en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_div_28_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " Por favor no dejes este valor en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_div_28_div_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " Minimo de 3 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_div_28_div_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " Maximo de 30 caracteres ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_div_28_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](1, AddUsersPage_div_28_div_1_Template, 2, 0, "div", 30)(2, AddUsersPage_div_28_div_2_Template, 2, 0, "div", 30)(3, AddUsersPage_div_28_div_3_Template, 2, 0, "div", 30)(4, AddUsersPage_div_28_div_4_Template, 2, 0, "div", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.controls["apellidos"] == null ? null : ctx_r0.cambiarform.controls["apellidos"].errors == null ? null : ctx_r0.cambiarform.controls["apellidos"].errors["pattern"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.controls["apellidos"] == null ? null : ctx_r0.cambiarform.controls["apellidos"].errors == null ? null : ctx_r0.cambiarform.controls["apellidos"].errors["required"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.controls["apellidos"] == null ? null : ctx_r0.cambiarform.controls["apellidos"].errors == null ? null : ctx_r0.cambiarform.controls["apellidos"].errors["minlength"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.controls["apellidos"] == null ? null : ctx_r0.cambiarform.controls["apellidos"].errors == null ? null : ctx_r0.cambiarform.controls["apellidos"].errors["maxlength"]);
  }
}
function AddUsersPage_div_34_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " Sin espacios en blanco ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_div_34_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " Ingrese un correo electronico valido ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_div_34_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](1, AddUsersPage_div_34_div_1_Template, 2, 0, "div", 30)(2, AddUsersPage_div_34_div_2_Template, 2, 0, "div", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.controls["correo"] == null ? null : ctx_r0.cambiarform.controls["correo"].errors == null ? null : ctx_r0.cambiarform.controls["correo"].errors["required"]);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.controls["correo"] == null ? null : ctx_r0.cambiarform.controls["correo"].errors == null ? null : ctx_r0.cambiarform.controls["correo"].errors["email"]);
  }
}
function AddUsersPage_div_36_Template(rf, ctx) {
  if (rf & 1) {
    const _r4 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 21)(1, "ion-grid")(2, "ion-row")(3, "ion-col")(4, "ion-item", 8)(5, "ion-label", 7);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](6, "Cambiar Contrase\u00F1a");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](7, "ion-col")(8, "ion-button", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_div_36_Template_ion_button_click_8_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r4);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r0.changePassword(ctx_r0.action));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](9);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](9);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate1"](" ", ctx_r0.action, " ");
  }
}
function AddUsersPage_div_37_div_7_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " La contrase\u00F1a debe contener letras min\u00FAsculas, may\u00FAsculas, un n\u00FAmero y al menos un caracter especial ( $@!*.#= ). ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_div_37_div_7_div_2_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " Introduzca por lo menos 8 caracteres. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_div_37_div_7_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 29);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](1, AddUsersPage_div_37_div_7_div_1_Template, 2, 0, "div", 30)(2, AddUsersPage_div_37_div_7_div_2_Template, 2, 0, "div", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", (ctx_r0.cambiarform.controls["password"] == null ? null : ctx_r0.cambiarform.controls["password"].errors == null ? null : ctx_r0.cambiarform.controls["password"].errors["pattern"]) && !(ctx_r0.cambiarform.controls["password"] == null ? null : ctx_r0.cambiarform.controls["password"].errors == null ? null : ctx_r0.cambiarform.controls["password"].errors["minlength"]) || (ctx_r0.cambiarform.controls["password"] == null ? null : ctx_r0.cambiarform.controls["password"].errors == null ? null : ctx_r0.cambiarform.controls["password"].errors["required"]));
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", !(ctx_r0.cambiarform.controls["password"] == null ? null : ctx_r0.cambiarform.controls["password"].errors == null ? null : ctx_r0.cambiarform.controls["password"].errors["required"]) && (ctx_r0.cambiarform.controls["password"] == null ? null : ctx_r0.cambiarform.controls["password"].errors == null ? null : ctx_r0.cambiarform.controls["password"].errors["minlength"]));
  }
}
function AddUsersPage_div_37_div_15_div_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " Por favor, ingresa un valor igual al password ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_div_37_div_15_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 40);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](1, AddUsersPage_div_37_div_15_div_1_Template, 2, 0, "div", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.hasError("notSame") && !(ctx_r0.cambiarform.controls["password"] == null ? null : ctx_r0.cambiarform.controls["password"].errors == null ? null : ctx_r0.cambiarform.controls["password"].errors["minlength"]));
  }
}
function AddUsersPage_div_37_Template(rf, ctx) {
  if (rf & 1) {
    const _r5 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div")(1, "ion-label", 7);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](2, "Contrase\u00F1a");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](3, "ion-item", 8)(4, "ion-input", 34);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayListener"]("ngModelChange", function AddUsersPage_div_37_Template_ion_input_ngModelChange_4_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r5);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayBindingSet"](ctx_r0.password, $event) || (ctx_r0.password = $event);
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"]($event);
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](5, "button", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_div_37_Template_button_click_5_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r5);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r0.hideShowPassword());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](6, "ion-icon", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](7, AddUsersPage_div_37_div_7_Template, 3, 2, "div", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](8, "hr");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](9, "ion-label", 7);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](10, "Confirmar contrase\u00F1a");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](11, "ion-item", 8)(12, "ion-input", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayListener"]("ngModelChange", function AddUsersPage_div_37_Template_ion_input_ngModelChange_12_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r5);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayBindingSet"](ctx_r0.Rpassword, $event) || (ctx_r0.Rpassword = $event);
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"]($event);
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](13, "button", 38);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_div_37_Template_button_click_13_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r5);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r0.hideShowPassword2());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](14, "ion-icon", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](15, AddUsersPage_div_37_div_15_Template, 2, 1, "div", 39);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpropertyInterpolate"]("value", ctx_r0.password);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("type", ctx_r0.passwordType);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayProperty"]("ngModel", ctx_r0.password);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("name", ctx_r0.passwordIcon);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.controls["password"].errors && ctx_r0.cambiarform.controls["password"].invalid && ctx_r0.cambiarform.controls["password"].touched);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpropertyInterpolate"]("value", ctx_r0.Rpassword);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("type", ctx_r0.passwordType2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayProperty"]("ngModel", ctx_r0.Rpassword);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("name", ctx_r0.passwordIcon2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.cambiarform.invalid && ctx_r0.cambiarform.controls["Rpassword"].touched);
  }
}
function AddUsersPage_div_44_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 41);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, " Es usuario podr\u00E1 acceder en cualquier momento si no establece un horario. ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_ion_grid_46_p_3_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "p", 27)(1, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](2, "Sin horario");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
  }
}
function AddUsersPage_ion_grid_46_p_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "p", 27)(1, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](2, "Horario Actual");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
  }
}
function AddUsersPage_ion_grid_46_div_10_p_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const hours_r7 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate2"]("E: ", hours_r7.inicio, " / S: ", hours_r7.fin, "");
  }
}
function AddUsersPage_ion_grid_46_div_10_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 58);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](1, AddUsersPage_ion_grid_46_div_10_p_1_Template, 2, 2, "p", 59);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngForOf", ctx_r0.domingoHours);
  }
}
function AddUsersPage_ion_grid_46_p_11_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "p", 60);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, "Sin horarios");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_ion_grid_46_ion_button_17_Template(rf, ctx) {
  if (rf & 1) {
    const _r8 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-button", 61);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_ion_grid_46_ion_button_17_Template_ion_button_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r8);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r0.deleteInputs("domingo"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](1, "ion-icon", 62);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_ion_grid_46_div_24_p_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const hours_r9 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate2"]("E: ", hours_r9.inicio, " / S: ", hours_r9.fin, "");
  }
}
function AddUsersPage_ion_grid_46_div_24_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 58);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](1, AddUsersPage_ion_grid_46_div_24_p_1_Template, 2, 2, "p", 59);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngForOf", ctx_r0.lunesHours);
  }
}
function AddUsersPage_ion_grid_46_p_25_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "p", 60);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, "Sin horarios");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_ion_grid_46_ion_button_31_Template(rf, ctx) {
  if (rf & 1) {
    const _r10 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-button", 61);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_ion_grid_46_ion_button_31_Template_ion_button_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r10);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r0.deleteInputs("lunes"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](1, "ion-icon", 62);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_ion_grid_46_div_39_p_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const hours_r11 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate2"]("E: ", hours_r11.inicio, " / S: ", hours_r11.fin, "");
  }
}
function AddUsersPage_ion_grid_46_div_39_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 58);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](1, AddUsersPage_ion_grid_46_div_39_p_1_Template, 2, 2, "p", 59);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngForOf", ctx_r0.martesHours);
  }
}
function AddUsersPage_ion_grid_46_p_40_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "p", 60);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, "Sin horarios");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_ion_grid_46_ion_button_46_Template(rf, ctx) {
  if (rf & 1) {
    const _r12 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-button", 61);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_ion_grid_46_ion_button_46_Template_ion_button_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r12);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r0.deleteInputs("martes"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](1, "ion-icon", 62);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_ion_grid_46_div_53_p_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const hours_r13 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate2"]("E: ", hours_r13.inicio, " / S: ", hours_r13.fin, "");
  }
}
function AddUsersPage_ion_grid_46_div_53_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 58);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](1, AddUsersPage_ion_grid_46_div_53_p_1_Template, 2, 2, "p", 59);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngForOf", ctx_r0.miercolesHours);
  }
}
function AddUsersPage_ion_grid_46_p_54_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "p", 60);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, "Sin horarios");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_ion_grid_46_ion_button_60_Template(rf, ctx) {
  if (rf & 1) {
    const _r14 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-button", 61);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_ion_grid_46_ion_button_60_Template_ion_button_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r14);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r0.deleteInputs("miercoles"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](1, "ion-icon", 62);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_ion_grid_46_div_68_p_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const hours_r15 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate2"]("E: ", hours_r15.inicio, " / S: ", hours_r15.fin, "");
  }
}
function AddUsersPage_ion_grid_46_div_68_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 58);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](1, AddUsersPage_ion_grid_46_div_68_p_1_Template, 2, 2, "p", 59);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngForOf", ctx_r0.juevesHours);
  }
}
function AddUsersPage_ion_grid_46_p_69_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "p", 60);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, "Sin horarios");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_ion_grid_46_ion_button_75_Template(rf, ctx) {
  if (rf & 1) {
    const _r16 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-button", 61);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_ion_grid_46_ion_button_75_Template_ion_button_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r16);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r0.deleteInputs("jueves"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](1, "ion-icon", 62);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_ion_grid_46_div_82_p_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const hours_r17 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate2"]("E: ", hours_r17.inicio, " / S: ", hours_r17.fin, "");
  }
}
function AddUsersPage_ion_grid_46_div_82_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 58);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](1, AddUsersPage_ion_grid_46_div_82_p_1_Template, 2, 2, "p", 59);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngForOf", ctx_r0.viernesHours);
  }
}
function AddUsersPage_ion_grid_46_p_83_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "p", 60);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, "Sin horarios");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_ion_grid_46_ion_button_89_Template(rf, ctx) {
  if (rf & 1) {
    const _r18 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-button", 61);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_ion_grid_46_ion_button_89_Template_ion_button_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r18);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r0.deleteInputs("viernes"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](1, "ion-icon", 62);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_ion_grid_46_div_97_p_1_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "p");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const hours_r19 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate2"]("E: ", hours_r19.inicio, " / S: ", hours_r19.fin, "");
  }
}
function AddUsersPage_ion_grid_46_div_97_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "div", 58);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](1, AddUsersPage_ion_grid_46_div_97_p_1_Template, 2, 2, "p", 59);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngForOf", ctx_r0.sabadoHours);
  }
}
function AddUsersPage_ion_grid_46_p_98_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "p", 60);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](1, "Sin horarios");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_ion_grid_46_ion_button_104_Template(rf, ctx) {
  if (rf & 1) {
    const _r20 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-button", 61);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_ion_grid_46_ion_button_104_Template_ion_button_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r20);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r0.deleteInputs("sabado"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](1, "ion-icon", 62);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
}
function AddUsersPage_ion_grid_46_Template(rf, ctx) {
  if (rf & 1) {
    const _r6 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-grid")(1, "ion-row", 26)(2, "ion-col", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](3, AddUsersPage_ion_grid_46_p_3_Template, 3, 0, "p", 42)(4, AddUsersPage_ion_grid_46_p_4_Template, 3, 0, "p", 42);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](5, "ion-col", 43)(6, "div", 44)(7, "p", 45)(8, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](9, "Domingo");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](10, AddUsersPage_ion_grid_46_div_10_Template, 2, 1, "div", 46)(11, AddUsersPage_ion_grid_46_p_11_Template, 2, 0, "p", 47);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](12, "ion-col", 48)(13, "ion-item", 8)(14, "ion-buttons")(15, "ion-button", 49);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_ion_grid_46_Template_ion_button_click_15_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r6);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r0.addInputs("domingo"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](16, "ion-icon", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](17, AddUsersPage_ion_grid_46_ion_button_17_Template, 2, 0, "ion-button", 51);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](18, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](19, "ion-col", 43)(20, "div", 44)(21, "p", 45)(22, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](23, "Lunes");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](24, AddUsersPage_ion_grid_46_div_24_Template, 2, 1, "div", 46)(25, AddUsersPage_ion_grid_46_p_25_Template, 2, 0, "p", 47);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](26, "ion-col", 48)(27, "ion-item", 8)(28, "ion-buttons")(29, "ion-button", 52);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_ion_grid_46_Template_ion_button_click_29_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r6);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r0.addInputs("lunes"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](30, "ion-icon", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](31, AddUsersPage_ion_grid_46_ion_button_31_Template, 2, 0, "ion-button", 51);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](32, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](33, "ion-row")(34, "ion-col", 43)(35, "div", 44)(36, "p", 45)(37, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](38, "Martes");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](39, AddUsersPage_ion_grid_46_div_39_Template, 2, 1, "div", 46)(40, AddUsersPage_ion_grid_46_p_40_Template, 2, 0, "p", 47);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](41, "ion-col", 48)(42, "ion-item", 8)(43, "ion-buttons")(44, "ion-button", 53);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_ion_grid_46_Template_ion_button_click_44_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r6);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r0.addInputs("martes"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](45, "ion-icon", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](46, AddUsersPage_ion_grid_46_ion_button_46_Template, 2, 0, "ion-button", 51);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](47, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](48, "ion-col", 43)(49, "div", 44)(50, "p", 45)(51, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](52, "Miercoles");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](53, AddUsersPage_ion_grid_46_div_53_Template, 2, 1, "div", 46)(54, AddUsersPage_ion_grid_46_p_54_Template, 2, 0, "p", 47);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](55, "ion-col", 48)(56, "ion-item", 8)(57, "ion-buttons")(58, "ion-button", 54);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_ion_grid_46_Template_ion_button_click_58_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r6);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r0.addInputs("miercoles"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](59, "ion-icon", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](60, AddUsersPage_ion_grid_46_ion_button_60_Template, 2, 0, "ion-button", 51);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](61, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](62, "ion-row")(63, "ion-col", 43)(64, "div", 44)(65, "p", 45)(66, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](67, "Jueves");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](68, AddUsersPage_ion_grid_46_div_68_Template, 2, 1, "div", 46)(69, AddUsersPage_ion_grid_46_p_69_Template, 2, 0, "p", 47);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](70, "ion-col", 48)(71, "ion-item", 8)(72, "ion-buttons")(73, "ion-button", 55);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_ion_grid_46_Template_ion_button_click_73_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r6);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r0.addInputs("jueves"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](74, "ion-icon", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](75, AddUsersPage_ion_grid_46_ion_button_75_Template, 2, 0, "ion-button", 51);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](76, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](77, "ion-col", 43)(78, "div", 44)(79, "p", 45)(80, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](81, "Viernes");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](82, AddUsersPage_ion_grid_46_div_82_Template, 2, 1, "div", 46)(83, AddUsersPage_ion_grid_46_p_83_Template, 2, 0, "p", 47);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](84, "ion-col", 48)(85, "ion-item", 8)(86, "ion-buttons")(87, "ion-button", 56);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_ion_grid_46_Template_ion_button_click_87_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r6);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r0.addInputs("viernes"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](88, "ion-icon", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](89, AddUsersPage_ion_grid_46_ion_button_89_Template, 2, 0, "ion-button", 51);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](90, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](91, "ion-row")(92, "ion-col", 43)(93, "div", 44)(94, "p", 45)(95, "strong");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](96, "S\u00E1bado");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](97, AddUsersPage_ion_grid_46_div_97_Template, 2, 1, "div", 46)(98, AddUsersPage_ion_grid_46_p_98_Template, 2, 0, "p", 47);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](99, "ion-col", 48)(100, "ion-item", 8)(101, "ion-buttons")(102, "ion-button", 57);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_ion_grid_46_Template_ion_button_click_102_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r6);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r0.addInputs("sabado"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](103, "ion-icon", 50);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](104, AddUsersPage_ion_grid_46_ion_button_104_Template, 2, 0, "ion-button", 51);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](105, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.schedule == null);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.schedule != null);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.domingoHours.length > 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.domingoHours.length == 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.domingoHours.length > 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.lunesHours.length > 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.lunesHours.length == 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.lunesHours.length > 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](8);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.martesHours.length > 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.martesHours.length == 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.martesHours.length > 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.miercolesHours.length > 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.miercolesHours.length == 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.miercolesHours.length > 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](8);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.juevesHours.length > 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.juevesHours.length == 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.juevesHours.length > 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](7);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.viernesHours.length > 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.viernesHours.length == 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.viernesHours.length > 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](8);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.sabadoHours.length > 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.sabadoHours.length == 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx_r0.sabadoHours.length > 0);
  }
}
function AddUsersPage_ion_modal_57_ng_template_1_ng_template_25_Template(rf, ctx) {
  if (rf & 1) {
    const _r22 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-datetime", 77);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayListener"]("ngModelChange", function AddUsersPage_ion_modal_57_ng_template_1_ng_template_25_Template_ion_datetime_ngModelChange_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r22);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayBindingSet"](ctx_r0.entrada, $event) || (ctx_r0.entrada = $event);
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"]($event);
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayProperty"]("ngModel", ctx_r0.entrada);
  }
}
function AddUsersPage_ion_modal_57_ng_template_1_ng_template_37_Template(rf, ctx) {
  if (rf & 1) {
    const _r23 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-datetime", 77);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayListener"]("ngModelChange", function AddUsersPage_ion_modal_57_ng_template_1_ng_template_37_Template_ion_datetime_ngModelChange_0_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r23);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayBindingSet"](ctx_r0.salida, $event) || (ctx_r0.salida = $event);
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"]($event);
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayProperty"]("ngModel", ctx_r0.salida);
  }
}
function AddUsersPage_ion_modal_57_ng_template_1_Template(rf, ctx) {
  if (rf & 1) {
    const _r21 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar")(2, "ion-buttons", 64);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_ion_modal_57_ng_template_1_Template_ion_buttons_click_2_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r21);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r0.cancelModal());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](3, "ion-button", 65);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](4, "ion-icon", 66);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](5, "ion-title");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](6, "Configurar Horarios");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](7, "ion-content", 67)(8, "ion-list")(9, "ion-grid", 68)(10, "ion-row", 69)(11, "ion-col", 70)(12, "h3");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](13);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](14, "ion-col", 22)(15, "div", 21)(16, "ion-label", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](17, "Selecciona");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](18, "ion-item")(19, "ion-label");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](20, "Entrada: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](21, "ion-input", 71);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpipe"](22, "date");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](23, "ion-icon", 72);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](24, "ion-popover", 73);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](25, AddUsersPage_ion_modal_57_ng_template_1_ng_template_25_Template, 1, 1, "ng-template");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](26, "ion-col", 22)(27, "div", 21)(28, "ion-label", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](29, "Selecciona");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](30, "ion-item")(31, "ion-label");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](32, "Salida: ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](33, "ion-input", 74);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpipe"](34, "date");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](35, "ion-icon", 72);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](36, "ion-popover", 75);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](37, AddUsersPage_ion_modal_57_ng_template_1_ng_template_37_Template, 1, 1, "ng-template");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](38, "ion-row")(39, "ion-col", 22)(40, "ion-button", 76);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_ion_modal_57_ng_template_1_Template_ion_button_click_40_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵrestoreView"](_r21);
      const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵresetView"](ctx_r0.saveSchedule(ctx_r0.day));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](41, " Guardar Horario ");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()()()();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](13);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate"](ctx_r0.day);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](8);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpropertyInterpolate"]("value", _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpipeBind2"](22, 3, ctx_r0.entrada, "shortTime"));
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](12);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpropertyInterpolate"]("value", _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpipeBind2"](34, 6, ctx_r0.salida, "shortTime"));
  }
}
function AddUsersPage_ion_modal_57_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-modal", 63);
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](1, AddUsersPage_ion_modal_57_ng_template_1_Template, 42, 9, "ng-template");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const days_r24 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpropertyInterpolate1"]("trigger", "open-new-modal-", days_r24.day, "");
    _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("initialBreakpoint", 0.65)("breakpoints", _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpureFunction0"](4, _c0));
  }
}
class AddUsersPage {
  constructor(navCtrl, alertCtrl, authService, loadingCtrl, storage, modalCtrl, activatedRoute, commonUtils) {
    this.navCtrl = navCtrl;
    this.alertCtrl = alertCtrl;
    this.authService = authService;
    this.loadingCtrl = loadingCtrl;
    this.storage = storage;
    this.modalCtrl = modalCtrl;
    this.activatedRoute = activatedRoute;
    this.commonUtils = commonUtils;
    this.destroy$ = new rxjs__WEBPACK_IMPORTED_MODULE_6__.Subject();
    this.rolesList = [];
    this.accion = 'Agregar';
    this.razon1 = true;
    this.horarioToggle = false;
    this.schedule = [];
    this.scheduleArray = [];
    this.readonlyuser = false;
    this.domingoArray = [];
    this.lunesArray = [];
    this.martesArray = [];
    this.miercolesArray = [];
    this.juevesArray = [];
    this.viernesArray = [];
    this.sabadoArray = [];
    this.domingoHours = [];
    this.lunesHours = [];
    this.martesHours = [];
    this.miercolesHours = [];
    this.juevesHours = [];
    this.viernesHours = [];
    this.sabadoHours = [];
    this.scheduleDirty = [];
    this.userschedulenav = [];
    this.passwordType = 'password';
    this.passwordIcon = 'eye';
    this.passwordType2 = 'password';
    this.passwordIcon2 = 'eye';
    this.errorPass = false;
    this.validPass = false;
    this.week = [];
    this.semana = [{
      id: 1,
      day: 'domingo'
    }, {
      id: 2,
      day: 'lunes'
    }, {
      id: 3,
      day: 'martes'
    }, {
      id: 4,
      day: 'miercoles'
    }, {
      id: 5,
      day: 'jueves'
    }, {
      id: 6,
      day: 'viernes'
    }, {
      id: 7,
      day: 'sabado'
    }];
    this.action = 'Cambiar';
    this.changePass = false;
    this.guardando = false;
    this.modalOpen = false;
    this.nonWhitespaceRegExpU = /^\s*\S+\s*$/i;
    this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
    this.getRoles();
    this.activatedRoute.queryParams.pipe((0,rxjs_operators__WEBPACK_IMPORTED_MODULE_7__.takeUntil)(this.destroy$)).subscribe({
      next: params => {
        console.log("params: ", params);
        if (!params || Object.keys(params).length === 0) {
          this.actionUser = 'add';
          this.horarioToggle = false;
          this.changePass = true;
          this.ishidden = 'display: none';
          this.razon1 = true;
          this.title = 'Agregar Usuario';
        } else {
          this.usuarios = params;
          this.ishidden = '';
          this.actionUser = 'edit';
          this.title = 'Actualizar Usuario';
        }
      },
      error: e => console.error(e)
    });
  }
  ngOnDestroy() {
    this.destroy$.next();
    this.destroy$.complete();
  }
  get entrada() {
    let entradaVal = this.entradaValue;
    if (entradaVal == undefined || entradaVal.length == 0) {
      const now = new Date();
      const localISO = new Date(now.getTime() - now.getTimezoneOffset() * 60000).toISOString().slice(0, 16) + ':00';
      entradaVal = localISO;
      this.entradaValue = entradaVal;
    }
    return entradaVal;
  }
  set entrada(value) {
    this.entradaValue = value;
  }
  get salida() {
    let salidaVal = this.salidaValue;
    if (salidaVal == undefined || salidaVal.length == 0) {
      const now = new Date();
      const localISO = new Date(now.getTime() - now.getTimezoneOffset() * 60000).toISOString().slice(0, 16) + ':00';
      salidaVal = localISO;
      this.salidaValue = salidaVal;
    }
    return salidaVal;
  }
  set salida(value) {
    this.salidaValue = value;
  }
  cancelModal() {
    this.modalCtrl.dismiss();
  }
  goToBack() {
    this.navCtrl.back({
      animated: true,
      animationDirection: 'back'
    });
    this.storage.remove('scheduleUser');
  }
  getRoles() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        loading.present();
        const [key, nip] = yield Promise.all([_this.storage.get('key'), _this.storage.get('nipc')]);
        const result = yield _this.authService.postData(`key=${key}&nip=${nip}`, 'getRoles');
        loading.dismiss();
        if (result.success == false) {
          _this.commonUtils.mensajeAlert('Validación', `Error : ${result.error} - ${result.message}`, '/users');
        } else {
          _this.rolesList = result.data;
          _this.readUsers();
        }
      } catch (error) {
        loading.dismiss();
        console.error('getRoles', error);
        const message = error['message'] ? error['message'] : 'Error al Obtener Perfiles,<br>Intentalo de Nuevo';
        _this.commonUtils.mensajeAlert('Ups... ocurio un error', message, '/users');
      }
    })();
  }
  changePassword(data) {
    console.log("Accion", data);
    if (data === 'Cambiar') {
      // Se cambia la contraseña
      const validatorsPass = [_angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.pattern(this.commonUtils.myregex), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.minLength(8), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.pattern(this.commonUtils.nonWhitespaceRegExp)];
      this.action = 'No cambiar';
      this.changePass = true;
      this.cambiarform.addControl('password', new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl('', validatorsPass));
      this.cambiarform.addControl('Rpassword', new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl('', validatorsPass));
      this.validaPassFn = () => this.validaPass(this.cambiarform);
      this.cambiarform.addValidators(this.validaPassFn);
    } else {
      // No se cambia la contraseña
      this.action = 'Cambiar';
      this.changePass = false;
      this.cambiarform.removeControl('password');
      this.cambiarform.removeControl('Rpassword');
      this.cambiarform.removeValidators(this.validaPassFn);
      this.validaPassFn = null;
    }
    this.cambiarform.updateValueAndValidity();
  }
  hideShowPassword() {
    this.passwordType = this.passwordType === 'text' ? 'password' : 'text';
    this.passwordIcon = this.passwordIcon === 'eye-off' ? 'eye' : 'eye-off';
  }
  hideShowPassword2() {
    this.passwordType2 = this.passwordType2 === 'text' ? 'password' : 'text';
    this.passwordIcon2 = this.passwordIcon2 === 'eye-off' ? 'eye' : 'eye-off';
  }
  toggleSchedule(event) {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this2.horarioToggle = event.detail.checked;
      if (_this2.horarioToggle == true) {
        _this2.ishidden = '';
      } else if (_this2.horarioToggle == false) {
        const alert = _this2.alertCtrl.create({
          header: 'Alerta!',
          message: 'Al desactivar esta opción, el usuario tendrá acceso a la aplicación sin restricciones',
          buttons: [{
            text: 'Cancelar',
            role: 'cancel',
            handler: () => {
              _this2.horarioToggle = true;
            }
          }, {
            text: 'Desactivar',
            role: 'OK',
            handler: () => {
              _this2.ishidden = 'display: none';
            }
          }]
        });
        (yield alert).present();
      }
    })();
  }
  addInputs(data) {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const param = data;
      _this3.modalOpen = !_this3.modalOpen;
      _this3.day = param;
    })();
  }
  deleteInputs(data) {
    const param = data;
    this.day = param;
    if (data == 'domingo') {
      this.domingoArray.pop();
      this.readSchedule(this.day);
    } else if (data == 'lunes') {
      this.lunesArray.pop();
      this.readSchedule(this.day);
    } else if (data == 'martes') {
      this.martesArray.pop();
      this.readSchedule(this.day);
    } else if (data == 'miercoles') {
      this.miercolesArray.pop();
      this.readSchedule(this.day);
    } else if (data == 'jueves') {
      this.juevesArray.pop();
      this.readSchedule(this.day);
    } else if (data == 'viernes') {
      this.viernesArray.pop();
      this.readSchedule(this.day);
    } else if (data == 'sabado') {
      this.sabadoArray.pop();
      this.readSchedule(this.day);
    }
  }
  saveSchedule(data) {
    const intHours = new Date(this.entradaValue).getHours();
    const intMin = new Date(this.entradaValue).getMinutes();
    const outHours = new Date(this.salidaValue).getHours();
    const outMin = new Date(this.salidaValue).getMinutes();
    if (data == 'domingo') {
      this.domingoHours = [];
      this.domingoArray.push({
        inicio: '' + intHours + ':' + intMin,
        fin: '' + outHours + ':' + outMin
      });
      this.readSchedule(this.day);
    } else if (data == 'lunes') {
      this.lunesHours = [];
      this.lunesArray.push({
        inicio: '' + intHours + ':' + intMin,
        fin: '' + outHours + ':' + outMin
      });
      this.readSchedule(this.day);
    } else if (data == 'martes') {
      this.martesHours = [];
      this.martesArray.push({
        inicio: '' + intHours + ':' + intMin,
        fin: '' + outHours + ':' + outMin
      });
      this.readSchedule(this.day);
    } else if (data == 'miercoles') {
      this.miercolesHours = [];
      this.miercolesArray.push({
        inicio: '' + intHours + ':' + intMin,
        fin: '' + outHours + ':' + outMin
      });
      this.readSchedule(this.day);
    } else if (data == 'jueves') {
      this.juevesHours = [];
      this.juevesArray.push({
        inicio: '' + intHours + ':' + intMin,
        fin: '' + outHours + ':' + outMin
      });
      this.readSchedule(this.day);
    } else if (data == 'viernes') {
      this.viernesHours = [];
      this.viernesArray.push({
        inicio: '' + intHours + ':' + intMin,
        fin: '' + outHours + ':' + outMin
      });
      this.readSchedule(this.day);
    } else if (data == 'sabado') {
      this.sabadoHours = [];
      this.sabadoArray.push({
        inicio: '' + intHours + ':' + intMin,
        fin: '' + outHours + ':' + outMin
      });
      this.readSchedule(this.day);
    }
    this.modalCtrl.dismiss();
  }
  readSchedule(data) {
    if (data == 'domingo') {
      this.domingoHours = [];
      for (let i = 0; i < this.domingoArray.length; i++) {
        this.domingoHours.push({
          inicio: this.domingoArray[i].inicio,
          fin: this.domingoArray[i].fin
        });
      }
    } else if (data == 'lunes') {
      this.lunesHours = [];
      for (let i = 0; i < this.lunesArray.length; i++) {
        this.lunesHours.push({
          inicio: this.lunesArray[i].inicio,
          fin: this.lunesArray[i].fin
        });
      }
    } else if (data == 'martes') {
      this.martesHours = [];
      for (let i = 0; i < this.martesArray.length; i++) {
        this.martesHours.push({
          inicio: this.martesArray[i].inicio,
          fin: this.martesArray[i].fin
        });
      }
    } else if (data == 'miercoles') {
      this.miercolesHours = [];
      for (let i = 0; i < this.miercolesArray.length; i++) {
        this.miercolesHours.push({
          inicio: this.miercolesArray[i].inicio,
          fin: this.miercolesArray[i].fin
        });
      }
    } else if (data == 'jueves') {
      this.juevesHours = [];
      for (let i = 0; i < this.juevesArray.length; i++) {
        this.juevesHours.push({
          inicio: this.juevesArray[i].inicio,
          fin: this.juevesArray[i].fin
        });
      }
    } else if (data == 'viernes') {
      this.viernesHours = [];
      for (let i = 0; i < this.viernesArray.length; i++) {
        this.viernesHours.push({
          inicio: this.viernesArray[i].inicio,
          fin: this.viernesArray[i].fin
        });
      }
    } else if (data == 'sabado') {
      this.sabadoHours = [];
      for (let i = 0; i < this.sabadoArray.length; i++) {
        this.sabadoHours.push({
          inicio: this.sabadoArray[i].inicio,
          fin: this.sabadoArray[i].fin
        });
      }
    }
  }
  readUsers() {
    if (this.usuarios) {
      this.usuario = this.usuarios.usuario;
      this.id_usuario = this.usuarios.id_usuario;
      this.nombre = this.usuarios.nombre;
      this.apellidos = this.usuarios.apellidos;
      this.correo = this.usuarios.correo;
      this.telefono = this.usuarios.telefono;
      this.status = this.usuarios.status;
      this.sms_id = this.usuarios.sms_id;
      this.schedule = JSON.parse(this.usuarios.horario);
      this.rol = this.usuarios.idrol;
      this.accion = 'Actualizar';
      this.razon1 = false;
      for (let ix = 0; ix < this.rolesList.length; ix++) {
        if (this.rolesList[ix].id_rol == this.rol) {
          this.cambiarform.get('rol').setValue(this.rolesList[ix].id_rol);
          this.cambiarform.updateValueAndValidity();
        }
      }
      if (this.accion == 'Actualizar') {
        this.readonlyuser = true;
      }
      if (this.horarioToggle == false) {
        this.horarioToggle = true;
        this.ishidden = '';
      }
      if (this.schedule.length == 0) {
        this.horarioToggle = false;
        this.ishidden = 'display: none';
      } else {
        this.domingoArray = this.schedule[0];
        this.lunesArray = this.schedule[1];
        this.martesArray = this.schedule[2];
        this.miercolesArray = this.schedule[3];
        this.juevesArray = this.schedule[4];
        this.viernesArray = this.schedule[5];
        this.sabadoArray = this.schedule[6];
        for (let i = 0; i < this.domingoArray.length; i++) {
          this.domingoHours.push({
            inicio: this.domingoArray[i].inicio,
            fin: this.domingoArray[i].fin
          });
        }
        for (let i = 0; i < this.lunesArray.length; i++) {
          this.lunesHours.push({
            inicio: this.lunesArray[i].inicio,
            fin: this.lunesArray[i].fin
          });
        }
        for (let i = 0; i < this.martesArray.length; i++) {
          this.martesHours.push({
            inicio: this.martesArray[i].inicio,
            fin: this.martesArray[i].fin
          });
        }
        for (let i = 0; i < this.miercolesArray.length; i++) {
          this.miercolesHours.push({
            inicio: this.miercolesArray[i].inicio,
            fin: this.miercolesArray[i].fin
          });
        }
        for (let i = 0; i < this.juevesArray.length; i++) {
          this.juevesHours.push({
            inicio: this.juevesArray[i].inicio,
            fin: this.juevesArray[i].fin
          });
        }
        for (let i = 0; i < this.viernesArray.length; i++) {
          this.viernesHours.push({
            inicio: this.viernesArray[i].inicio,
            fin: this.viernesArray[i].fin
          });
        }
        for (let i = 0; i < this.sabadoArray.length; i++) {
          this.sabadoHours.push({
            inicio: this.sabadoArray[i].inicio,
            fin: this.sabadoArray[i].fin
          });
        }
      }
    }
  }
  repeatPassword(event) {
    const passRepeat = event.target.value;
    if (passRepeat == this.password) {
      this.validPass = true;
      this.errorPass = false;
    } else if (passRepeat.length > 7) {
      if (passRepeat != this.password) {
        this.validPass = false;
        this.errorPass = true;
      }
    }
  }
  saveUser() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      var _this4$nombre, _this4$apellidos, _this4$usuario, _this4$correo, _this4$cambiarform$ge, _this4$cambiarform$ge2, _this4$cambiarform$ge3, _this4$cambiarform$ge4;
      if (_this4.guardando) return;
      console.log("saveUser...");
      _this4.nombre = (_this4$nombre = _this4.nombre) === null || _this4$nombre === void 0 ? void 0 : _this4$nombre.trim();
      _this4.apellidos = (_this4$apellidos = _this4.apellidos) === null || _this4$apellidos === void 0 ? void 0 : _this4$apellidos.trim();
      _this4.usuario = (_this4$usuario = _this4.usuario) === null || _this4$usuario === void 0 ? void 0 : _this4$usuario.trim();
      _this4.correo = (_this4$correo = _this4.correo) === null || _this4$correo === void 0 ? void 0 : _this4$correo.trim();
      (_this4$cambiarform$ge = _this4.cambiarform.get('nombre')) === null || _this4$cambiarform$ge === void 0 || _this4$cambiarform$ge.setValue(_this4.nombre);
      (_this4$cambiarform$ge2 = _this4.cambiarform.get('apellidos')) === null || _this4$cambiarform$ge2 === void 0 || _this4$cambiarform$ge2.setValue(_this4.apellidos);
      (_this4$cambiarform$ge3 = _this4.cambiarform.get('usuario')) === null || _this4$cambiarform$ge3 === void 0 || _this4$cambiarform$ge3.setValue(_this4.usuario);
      (_this4$cambiarform$ge4 = _this4.cambiarform.get('correo')) === null || _this4$cambiarform$ge4 === void 0 || _this4$cambiarform$ge4.setValue(_this4.correo);
      /* if(this.scheduleArray.length != 0){
        console.log("shedule: ", this.scheduleArray.length); */
      _this4.scheduleArray = [{
        'domingo': _this4.domingoArray
      }, {
        'lunes': _this4.lunesArray
      }, {
        'martes': _this4.martesArray
      }, {
        'miercoles': _this4.miercolesArray
      }, {
        'jueves': _this4.juevesArray
      }, {
        'viernes': _this4.viernesArray
      }, {
        'sabado': _this4.sabadoArray
      }];
      // }
      if (_this4.validarEspacio()) {
        _this4.cambiarform.get('usuario').markAsTouched();
        return;
      }
      var arrayhorario = [];
      if (_this4.horarioToggle === false) {
        // arrayhorario.push(this.scheduleArray);
      } else {
        arrayhorario.push(_this4.scheduleArray);
      }
      const rol = _this4.cambiarform.get('rol').value;
      if (_this4.actionUser == 'add') {
        //usuario nuevo
        _this4.title = 'Agregar Usuario';
        _this4.message = '¿Esta seguro de guardar este nuevo usuario?';
        var passClean = encodeURIComponent(_this4.password);
        _this4.params = '&newUser=' + _this4.usuario + '&idRol=' + rol + '&nombres=' + encodeURIComponent(_this4.nombre) + '&apellidos=' + encodeURIComponent(_this4.apellidos) + '&correo=' + _this4.correo + '&password=' + passClean + '&horario=' + JSON.stringify(arrayhorario);
        _this4.method = 'saveUsers';
      } else if (_this4.actionUser == 'edit') {
        //editar usuario existente
        _this4.title = 'Actualizar Usuario';
        _this4.message = '¿Esta seguro de cambiar la información actual?';
        _this4.method = 'saveUsers';
        _this4.params = '&idEmp=' + _this4.id_usuario + '&idRol=' + rol + '&nombres=' + encodeURIComponent(_this4.nombre) + '&apellidos=' + encodeURIComponent(_this4.apellidos) + '&correo=' + _this4.correo + '&horario=' + JSON.stringify(arrayhorario);
        if (_this4.changePass) {
          //cambio de password
          console.log("PASS_CHANGE");
          var passClean = encodeURIComponent(_this4.password);
          _this4.params = _this4.params + '&password=' + passClean;
        }
      }
      console.log("params:", _this4.params);
      _this4.storage.remove('scheduleUser');
      _this4.guardando = true;
      try {
        const confirm = yield _this4.alertCtrl.create({
          header: _this4.title,
          message: _this4.message,
          buttons: [{
            text: 'Cancelar',
            role: 'cancel'
          }, {
            text: _this4.accion,
            role: 'confirm'
          }]
        });
        yield confirm.present();
        const {
          role
        } = yield confirm.onDidDismiss();
        if (role === 'confirm') yield _this4.enviarUsuario();
      } finally {
        _this4.guardando = false;
      }
    })();
  }
  enviarUsuario() {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this5.loadingCtrl.create({
        message: 'Cargando Información...'
      });
      try {
        loading.present();
        const [key, nip] = yield Promise.all([_this5.storage.get('key'), _this5.storage.get('nipc')]);
        const result = yield _this5.authService.postData('key=' + key + '&nip=' + nip + _this5.params, _this5.method);
        loading.dismiss();
        const header = result.validate == false ? 'Error' : 'Éxito';
        _this5.commonUtils.mensajeAlert(header, result.message, result.validate == false ? null : '/users');
      } catch (error) {
        loading.dismiss();
        console.error('saveUser', error);
        const message = error['message'] ? error['message'] : 'Error al Obtener Perfiles,<br>Intentalo de Nuevo';
        _this5.commonUtils.mensajeAlert('Ups... ocurio un error', message);
      }
    })();
  }
  validarEspacio() {
    if (this.cambiarform.get('usuario')) {
      if (this.cambiarform.get('usuario').value) {
        return this.cambiarform.get('usuario').value.includes(' ');
      } else {
        return false;
      }
    } else {
      return false;
    }
  }
  ngOnInit() {
    this.cambiarform = new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormGroup({
      'nombre': new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.minLength(3), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.maxLength(30), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.pattern(this.commonUtils.nonWhitespaceRegExp)]),
      'rol': new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.required]),
      'apellidos': new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.minLength(3), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.maxLength(30), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.pattern(this.commonUtils.nonWhitespaceRegExp)]),
      'correo': new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.email])
    });
    if (this.actionUser == 'add') {
      this.cambiarform.addControl('usuario', new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.minLength(3), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.maxLength(30), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.pattern(this.nonWhitespaceRegExpU)]));
      this.cambiarform.addControl('password', new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.pattern(this.commonUtils.myregex), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.minLength(8), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.pattern(this.commonUtils.nonWhitespaceRegExp)]));
      this.cambiarform.addControl('Rpassword', new _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControl('', [_angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.required, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.pattern(this.commonUtils.myregex), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.minLength(8), _angular_forms__WEBPACK_IMPORTED_MODULE_8__.Validators.pattern(this.commonUtils.nonWhitespaceRegExp)]));
      this.cambiarform.addValidators(() => this.validaPass(this.cambiarform));
      this.cambiarform.updateValueAndValidity();
    }
  }
  validaPass(group) {
    if (group.controls['password']) {
      const password = group.controls['password'].value;
      const Rpassword = group.controls['Rpassword'].value;
      return password === Rpassword ? null : {
        notSame: true
      };
    } else {
      return null;
    }
  }
}
_AddUsersPage = AddUsersPage;
_AddUsersPage.ɵfac = function AddUsersPage_Factory(t) {
  return new (t || _AddUsersPage)(_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_9__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_10__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_10__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_10__.ModalController), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](_angular_router__WEBPACK_IMPORTED_MODULE_11__.ActivatedRoute), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdirectiveInject"](src_app_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_4__.commonUtilsProvider));
};
_AddUsersPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineComponent"]({
  type: _AddUsersPage,
  selectors: [["app-add-users"]],
  decls: 58,
  vars: 26,
  consts: [["hideBackButton", "true", 1, "header", "position-fixed"], ["slot", "start"], ["defaultHref", "", "text", "", 3, "click"], [1, "ion-text-md-center"], [1, "pt-home"], ["class", "nobg ion-text-center", 4, "ngIf"], [1, "margin-sm-2", 3, "ngSubmit", "formGroup"], [1, "my-2"], [1, "nobg"], ["formControlName", "rol", "interface", "action-sheet", 1, "inputs", 2, "width", "100% !important", "align-content", "center", "text-overflow", "ellipsis", 3, "value"], [3, "value", 4, "ngFor", "ngForOf"], ["class", "nobg u-px-1", "no-lines", "", 4, "ngIf"], [4, "ngIf"], ["aria-label", "Nombre", "type", "text", "formControlName", "nombre", "name", "nombre", 1, "inputs", 3, "ngModelChange", "value", "ngModel"], ["aria-label", "Apellidos", "type", "text", "formControlName", "apellidos", "name", "apellidos", 1, "inputs", 3, "ngModelChange", "value", "ngModel"], ["aria-label", "Correo electronico", "type", "text", "formControlName", "correo", "name", "correo", 1, "inputs", "u-fs-17", 3, "ngModelChange", "value", "ngModel"], ["class", "ion-text-center", 4, "ngIf"], ["name", "calendar-number-outline", "slot", "start"], [3, "ionChange", "checked"], ["class", "error", "style", "padding: 1em;", 4, "ngIf"], [1, "nobg", "ion-text-center"], [1, "ion-text-center"], ["size", "12"], ["type", "submit", "expand", "block", 3, "disabled"], ["fill", "outline", "expand", "block", "type", "button", 3, "click"], ["mode", "ios", 3, "trigger", "initialBreakpoint", "breakpoints", 4, "ngFor", "ngForOf"], [1, "pt-2"], ["text-center", ""], [3, "value"], ["no-lines", "", 1, "nobg", "u-px-1"], ["class", "error", 4, "ngIf"], [1, "error"], ["aria-label", "Usuario", "text-center", "", "type", "text", "formControlName", "usuario", "name", "usuario", "maxlength", "25", "minlength", "6", 1, "inputs", 3, "ngModelChange", "readonly", "ngModel"], ["expand", "full", "fill", "outline", "color", "secondary", "shape", "round", 3, "click"], ["formControlName", "password", "aria-label", "Contrase\u00F1a", 1, "inputs", 3, "ngModelChange", "type", "ngModel", "value"], ["item-end", "", "no-lines", "", "type", "button", "aria-label", "Mostrar contrase\u00F1a", 1, "u-bg-transparent", 3, "click"], [1, "passwordIcon2", "u-fs-30", 3, "name"], ["formControlName", "Rpassword", "aria-label", "Confirmar contrase\u00F1a", 1, "inputs", 3, "ngModelChange", "type", "ngModel", "value"], ["item-end", "", "type", "button", "aria-label", "Mostrar confirmaci\u00F3n", 1, "u-bg-transparent", 3, "click"], ["class", "nogb", "no-lines", "", "style", "padding-left: 1em!important; padding-right: 1em;", 4, "ngIf"], ["no-lines", "", 1, "nogb", 2, "padding-left", "1em!important", "padding-right", "1em"], [1, "error", 2, "padding", "1em"], ["text-center", "", 4, "ngIf"], ["size", "6"], [1, "calendar"], [1, "title", "u-m-0"], ["no-lines", "", "class", "nobg schedule-header", 4, "ngIf"], ["no-lines", "", 4, "ngIf"], [1, "ion-text-end", "schedule-content"], ["id", "open-new-modal-domingo", "color", "primary", "aria-label", "Agregar horario", 3, "click"], ["name", "add-circle-outline", 1, "u-fs-2xl"], ["color", "danger", "aria-label", "Eliminar horario", 3, "click", 4, "ngIf"], ["id", "open-new-modal-lunes", "color", "primary", "aria-label", "Agregar horario", 3, "click"], ["id", "open-new-modal-martes", "color", "primary", "aria-label", "Agregar horario", 3, "click"], ["id", "open-new-modal-miercoles", "color", "primary", "aria-label", "Agregar horario", 3, "click"], ["id", "open-new-modal-jueves", "color", "primary", "aria-label", "Agregar horario", 3, "click"], ["id", "open-new-modal-viernes", "color", "primary", "aria-label", "Agregar horario", 3, "click"], ["id", "open-new-modal-sabado", "color", "primary", "aria-label", "Agregar horario", 3, "click"], ["no-lines", "", 1, "nobg", "schedule-header"], [4, "ngFor", "ngForOf"], ["no-lines", ""], ["color", "danger", "aria-label", "Eliminar horario", 3, "click"], ["name", "close-circle-outline", 1, "u-fs-2xl"], ["mode", "ios", 3, "trigger", "initialBreakpoint", "breakpoints"], ["slot", "start", 3, "click"], ["aria-label", "Cerrar"], ["name", "close"], [2, "overflow-y", "scroll !important"], ["fixed", ""], [1, "u-divider"], ["size", "12", 1, "io-align-title", "ion-text-center"], ["required", "", "readonly", "", "id", "entrada", "aria-label", "Entrada", 1, "ion-text-end", 3, "value"], ["slot", "end", "name", "time-outline"], ["trigger", "entrada", "mode", "ios"], ["required", "", "readonly", "", "id", "salida", "aria-label", "Salida", 1, "ion-text-end", 3, "value"], ["trigger", "salida", "mode", "ios"], ["expand", "block", 3, "click"], ["presentation", "time", 3, "ngModelChange", "ngModel"]],
  template: function AddUsersPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](0, "ion-header")(1, "ion-toolbar", 0)(2, "ion-buttons", 1)(3, "ion-back-button", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_Template_ion_back_button_click_3_listener() {
        return ctx.navCtrl.back();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](4, "ion-title", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](6, "ion-content", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](7, AddUsersPage_div_7_Template, 7, 1, "div", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](8, "form", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("ngSubmit", function AddUsersPage_Template_form_ngSubmit_8_listener() {
        return ctx.saveUser();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](9, "ion-list")(10, "ion-label", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](11, "Elige el rol del usuario");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](12, "ion-item", 8)(13, "ion-select", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](14, AddUsersPage_ion_select_option_14_Template, 2, 2, "ion-select-option", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](15, AddUsersPage_div_15_Template, 2, 1, "div", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](16, "hr");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](17, AddUsersPage_div_17_Template, 7, 3, "div", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](18, "ion-label", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](19, "Nombre");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](20, "ion-item", 8)(21, "ion-input", 13);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayListener"]("ngModelChange", function AddUsersPage_Template_ion_input_ngModelChange_21_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayBindingSet"](ctx.nombre, $event) || (ctx.nombre = $event);
        return $event;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](22, AddUsersPage_div_22_Template, 5, 4, "div", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](23, "hr");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](24, "ion-label", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](25, "Apellidos");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](26, "ion-item", 8)(27, "ion-input", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayListener"]("ngModelChange", function AddUsersPage_Template_ion_input_ngModelChange_27_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayBindingSet"](ctx.apellidos, $event) || (ctx.apellidos = $event);
        return $event;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](28, AddUsersPage_div_28_Template, 5, 4, "div", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](29, "hr");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](30, "ion-label", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](31, "Correo electronico");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](32, "ion-item", 8)(33, "ion-input", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayListener"]("ngModelChange", function AddUsersPage_Template_ion_input_ngModelChange_33_listener($event) {
        _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayBindingSet"](ctx.correo, $event) || (ctx.correo = $event);
        return $event;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](34, AddUsersPage_div_34_Template, 3, 2, "div", 11);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](35, "hr");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](36, AddUsersPage_div_36_Template, 10, 1, "div", 16)(37, AddUsersPage_div_37_Template, 16, 10, "div", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](38, "hr");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](39, "ion-item", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelement"](40, "ion-icon", 17);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](41, "ion-label");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](42, "Horarios");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](43, "ion-toggle", 18);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("ionChange", function AddUsersPage_Template_ion_toggle_ionChange_43_listener($event) {
        return ctx.toggleSchedule($event);
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](44, AddUsersPage_div_44_Template, 2, 0, "div", 19);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](45, "div", 20);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](46, AddUsersPage_ion_grid_46_Template, 106, 23, "ion-grid", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](47, "div", 21)(48, "ion-grid")(49, "ion-row")(50, "ion-col", 22)(51, "ion-button", 23);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](52);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementStart"](53, "ion-row")(54, "ion-col", 22)(55, "ion-button", 24);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵlistener"]("click", function AddUsersPage_Template_ion_button_click_55_listener() {
        return ctx.goToBack();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtext"](56, "Cancelar");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵelementEnd"]()()()()()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtemplate"](57, AddUsersPage_ion_modal_57_Template, 2, 5, "ion-modal", 25);
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate"](ctx.title);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.actionUser == "edit");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("formGroup", ctx.cambiarform);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("value", ctx.rol);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngForOf", ctx.rolesList);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.cambiarform.controls["rol"] && ctx.cambiarform.controls["rol"].errors && ctx.cambiarform.controls["rol"].invalid && ctx.cambiarform.controls["rol"].touched);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.actionUser == "add");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpropertyInterpolate"]("value", ctx.nombre);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayProperty"]("ngModel", ctx.nombre);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.cambiarform.controls["nombre"] && ctx.cambiarform.controls["nombre"].errors && ctx.cambiarform.controls["nombre"].invalid && ctx.cambiarform.controls["nombre"].touched);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpropertyInterpolate"]("value", ctx.apellidos);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayProperty"]("ngModel", ctx.apellidos);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.cambiarform.controls["apellidos"] && ctx.cambiarform.controls["apellidos"].errors && ctx.cambiarform.controls["apellidos"].invalid && ctx.cambiarform.controls["apellidos"].touched);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵpropertyInterpolate"]("value", ctx.correo);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtwoWayProperty"]("ngModel", ctx.correo);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.cambiarform.controls["correo"] && ctx.cambiarform.controls["correo"].errors && ctx.cambiarform.controls["correo"].invalid && ctx.cambiarform.controls["correo"].touched);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.actionUser == "edit");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.changePass);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("checked", ctx.horarioToggle);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.horarioToggle == false);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵstyleMap"](ctx.ishidden);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngIf", ctx.schedule != null && ctx.schedule != undefined);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("disabled", ctx.cambiarform.invalid || ctx.guardando);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵtextInterpolate1"]("", ctx.accion, " ");
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵproperty"]("ngForOf", ctx.semana);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_12__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_12__.NgIf, _angular_forms__WEBPACK_IMPORTED_MODULE_8__["ɵNgNoValidate"], _angular_forms__WEBPACK_IMPORTED_MODULE_8__.NgControlStatus, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.NgControlStatusGroup, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.MinLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.MaxLengthValidator, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.NgModel, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormGroupDirective, _angular_forms__WEBPACK_IMPORTED_MODULE_8__.FormControlName, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonButtons, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonCol, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonDatetime, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonGrid, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonInput, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonList, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonRow, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonSelect, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonSelectOption, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonTitle, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonToggle, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonToolbar, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonModal, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonPopover, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.BooleanValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.SelectValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.TextValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonBackButton, _angular_common__WEBPACK_IMPORTED_MODULE_12__.DatePipe],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ })

}]);
//# sourceMappingURL=default-src_app_pages_user_users_add-users_add-users_module_ts.js.map