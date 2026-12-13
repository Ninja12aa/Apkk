"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_user_signup_confirmar_confirmar_module_ts"],{

/***/ 38022:
/*!*************************************************************************!*\
  !*** ./src/app/pages/user/signup/confirmar/confirmar-routing.module.ts ***!
  \*************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ConfirmarPageRoutingModule: () => (/* binding */ ConfirmarPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _confirmar_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./confirmar.page */ 15256);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _ConfirmarPageRoutingModule;




const routes = [{
  path: '',
  component: _confirmar_page__WEBPACK_IMPORTED_MODULE_0__.ConfirmarPage
}];
class ConfirmarPageRoutingModule {}
_ConfirmarPageRoutingModule = ConfirmarPageRoutingModule;
_ConfirmarPageRoutingModule.ɵfac = function ConfirmarPageRoutingModule_Factory(t) {
  return new (t || _ConfirmarPageRoutingModule)();
};
_ConfirmarPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _ConfirmarPageRoutingModule
});
_ConfirmarPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](ConfirmarPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 9935:
/*!*****************************************************************!*\
  !*** ./src/app/pages/user/signup/confirmar/confirmar.module.ts ***!
  \*****************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ConfirmarPageModule: () => (/* binding */ ConfirmarPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../../shared/shared.module */ 93887);
/* harmony import */ var _confirmar_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./confirmar-routing.module */ 38022);
/* harmony import */ var _confirmar_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./confirmar.page */ 15256);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _ConfirmarPageModule;




class ConfirmarPageModule {}
_ConfirmarPageModule = ConfirmarPageModule;
_ConfirmarPageModule.ɵfac = function ConfirmarPageModule_Factory(t) {
  return new (t || _ConfirmarPageModule)();
};
_ConfirmarPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _ConfirmarPageModule
});
_ConfirmarPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _confirmar_routing_module__WEBPACK_IMPORTED_MODULE_1__.ConfirmarPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](ConfirmarPageModule, {
    declarations: [_confirmar_page__WEBPACK_IMPORTED_MODULE_2__.ConfirmarPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _confirmar_routing_module__WEBPACK_IMPORTED_MODULE_1__.ConfirmarPageRoutingModule]
  });
})();

/***/ })

}]);
//# sourceMappingURL=src_app_pages_user_signup_confirmar_confirmar_module_ts.js.map