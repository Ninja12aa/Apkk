"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["src_app_pages_tab-cupones_cupones_terminos_terminos_module_ts"],{

/***/ 99769:
/*!*******************************************************************************!*\
  !*** ./src/app/pages/tab-cupones/cupones/terminos/terminos-routing.module.ts ***!
  \*******************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   TerminosPageRoutingModule: () => (/* binding */ TerminosPageRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _terminos_page__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./terminos.page */ 95531);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _TerminosPageRoutingModule;




const routes = [{
  path: '',
  component: _terminos_page__WEBPACK_IMPORTED_MODULE_0__.TerminosPage
}];
class TerminosPageRoutingModule {}
_TerminosPageRoutingModule = TerminosPageRoutingModule;
_TerminosPageRoutingModule.ɵfac = function TerminosPageRoutingModule_Factory(t) {
  return new (t || _TerminosPageRoutingModule)();
};
_TerminosPageRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineNgModule"]({
  type: _TerminosPageRoutingModule
});
_TerminosPageRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule.forChild(routes), _angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵsetNgModuleScope"](TerminosPageRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_2__.RouterModule]
  });
})();

/***/ }),

/***/ 7792:
/*!***********************************************************************!*\
  !*** ./src/app/pages/tab-cupones/cupones/terminos/terminos.module.ts ***!
  \***********************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   TerminosPageModule: () => (/* binding */ TerminosPageModule)
/* harmony export */ });
/* harmony import */ var _shared_shared_module__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ../../../../shared/shared.module */ 93887);
/* harmony import */ var _terminos_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./terminos-routing.module */ 99769);
/* harmony import */ var _terminos_page__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./terminos.page */ 95531);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
var _TerminosPageModule;




class TerminosPageModule {}
_TerminosPageModule = TerminosPageModule;
_TerminosPageModule.ɵfac = function TerminosPageModule_Factory(t) {
  return new (t || _TerminosPageModule)();
};
_TerminosPageModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineNgModule"]({
  type: _TerminosPageModule
});
_TerminosPageModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjector"]({
  imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _terminos_routing_module__WEBPACK_IMPORTED_MODULE_1__.TerminosPageRoutingModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsetNgModuleScope"](TerminosPageModule, {
    declarations: [_terminos_page__WEBPACK_IMPORTED_MODULE_2__.TerminosPage],
    imports: [_shared_shared_module__WEBPACK_IMPORTED_MODULE_0__.SharedModule, _terminos_routing_module__WEBPACK_IMPORTED_MODULE_1__.TerminosPageRoutingModule]
  });
})();

/***/ })

}]);
//# sourceMappingURL=src_app_pages_tab-cupones_cupones_terminos_terminos_module_ts.js.map