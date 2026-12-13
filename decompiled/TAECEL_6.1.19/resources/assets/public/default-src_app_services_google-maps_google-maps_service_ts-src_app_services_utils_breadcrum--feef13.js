"use strict";
(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["default-src_app_services_google-maps_google-maps_service_ts-src_app_services_utils_breadcrum--feef13"],{

/***/ 70221:
/*!*************************************************************!*\
  !*** ./src/app/services/google-maps/google-maps.service.ts ***!
  \*************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   GoogleMapsService: () => (/* binding */ GoogleMapsService)
/* harmony export */ });
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! @angular/core */ 37580);
var _GoogleMapsService;

// Antes iba como <script> en index.html: cada arranque de la app (las 3 marcas) esperaba a
// descargarlo, aunque solo lo usa el autocompletado de dirección del alta de empresa.
// La llave es la que ya estaba en index.html (ver SEC-15 de SECURITY-AUDIT.md).
const URL_MAPS = 'https://maps.googleapis.com/maps/api/js?libraries=places&key=AIzaSyBP6apq6ACr9Ti0I674Mw7F1z4zxNgXiTo';
class GoogleMapsService {
  constructor() {
    this.carga = null;
  }
  /** Descarga Google Maps (con places) la primera vez que se pide; después regresa al instante. */
  cargar() {
    var _window$google;
    if ((_window$google = window.google) !== null && _window$google !== void 0 && (_window$google = _window$google.maps) !== null && _window$google !== void 0 && _window$google.places) return Promise.resolve();
    if (!this.carga) {
      this.carga = new Promise((resolve, reject) => {
        const script = document.createElement('script');
        script.src = URL_MAPS;
        script.async = true;
        script.onload = () => resolve();
        script.onerror = () => {
          this.carga = null;
          script.remove();
          reject(new Error('No se pudo cargar Google Maps'));
        };
        document.head.appendChild(script);
      });
    }
    return this.carga;
  }
}
_GoogleMapsService = GoogleMapsService;
_GoogleMapsService.ɵfac = function GoogleMapsService_Factory(t) {
  return new (t || _GoogleMapsService)();
};
_GoogleMapsService.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵdefineInjectable"]({
  token: _GoogleMapsService,
  factory: _GoogleMapsService.ɵfac,
  providedIn: 'root'
});

/***/ }),

/***/ 39110:
/*!*****************************************************!*\
  !*** ./src/app/services/utils/breadcrum-empresa.ts ***!
  \*****************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   breadcrumEmpresaProvider: () => (/* binding */ breadcrumEmpresaProvider)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _auth_service_auth_service__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../auth-service/auth-service */ 74154);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @ionic/storage */ 60850);

var _breadcrumEmpresaProvider;




class breadcrumEmpresaProvider {
  constructor(loadingCtrl, alertCtrl, authService, storage) {
    this.loadingCtrl = loadingCtrl;
    this.alertCtrl = alertCtrl;
    this.authService = authService;
    this.storage = storage;
    this.patternNumero = /^[0-9]*$/i;
    this.patternEmail = /^[\w._%+-]+@[\w.-]+\.([a-zA-Z]{2,4})*$/i;
    this.patternRfc = /^([A-ZÑ\x26]{3,4}([0-9]{2})(0[1-9]|1[0-2])(0[1-9]|1[0-9]|2[0-9]|3[0-1]))([A-Z\d]{3})?$/i;
    this.valorActualProgreso = 13;
    this.guardarPaso2 = false;
    this.guardarPaso3 = false;
    this.guardarPaso4 = false;
    this.guardarPaso5 = false;
    this.guardarPaso6 = false;
    this.guardarPaso7 = false;
  }
  /**
   * Validar campos de reactive forms
   * @param errorsForm Propiedad errors de un formcontrol de un fromgroup
   * @returns Texto en html de acuerdo a la validación
   */
  validarCampos(errorsForm) {
    let res;
    let valid = true;
    for (const element in errorsForm) {
      if (Object.prototype.hasOwnProperty.call(errorsForm, element)) {
        if (element == "required") {
          res = '<p class="error-campo">Por favor no dejes este valor en blanco.</p>';
        }
        if (element == "minlength") {
          res = `<p class="error-campo">Escribe por lo menos ${errorsForm[element]['requiredLength']} caracteres.</p>`;
        }
        if (element == "maxlength") {
          res = `<p class="error-campo">Escribe sólo ${errorsForm[element]['requiredLength']} caracteres.</p>`;
        }
        if (element == "pattern") {
          res = '<p class="error-campo">Formato no válido.</p>';
        }
        valid = false;
      }
    }
    return {
      valid,
      res
    };
  }
  guardarForm(_x, _x2, _x3, _x4, _x5) {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (form, key, nip, formData, endpoint, extraData = {}) {
      if (form.invalid) {
        // Si el formulario es invalido
        const controls = form.controls;
        for (const element in controls) {
          if (Object.prototype.hasOwnProperty.call(controls, element)) {
            controls[element].markAsTouched();
          }
        }
        _this.mostrarMensajeAlert("Validación", "Complete los campos correctamente.");
        return false;
      }
      const loading = yield _this.loadingCtrl.create({
        message: 'Cargando...'
      });
      try {
        yield loading.present();
        let uri = `key=${key}&nip=${nip}`;
        for (const key in formData) {
          if (formData.hasOwnProperty(key) && formData[key] !== undefined) uri += `&${key}=${formData[key]}`;
        }
        for (const key in extraData) {
          if (extraData.hasOwnProperty(key) && extraData[key] !== undefined) uri += `&${key}=${extraData[key]}`;
        }
        const res = yield _this.authService.postData(uri, endpoint);
        console.log("RES::", res);
        yield loading.dismiss();
        if (res.success == false) {
          _this.mostrarMensajeAlert("Error", 'Error #' + res.error + ':' + res.message);
          return false;
        }
        if (res.validate || res.success) {
          if (res.notas) yield _this.storage.set('nota', res.notas);
          _this.mostrarMensajeAlert("Éxito", "Cambios guardados correctamente.");
          return true;
        }
        _this.mostrarMensajeAlert("Error", "Ocurrió un error al guardar la información");
        return false;
      } catch (err) {
        loading.dismiss();
        console.error(`Error ${endpoint}`, err);
        _this.mostrarMensajeAlert("Error", "Ocurrió un error al guardar la información");
        return false;
      }
    }).apply(this, arguments);
  }
  /**
   * Mostrar mensaje de tipo alert
   * @param title Titulo de alert
   * @param subTitle Subtitulo de alert
  */
  mostrarMensajeAlert(title, subTitle) {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const alerta = yield _this2.alertCtrl.create({
        header: title,
        message: subTitle,
        buttons: ['Aceptar']
      });
      alerta.present();
    })();
  }
  /**
   * Pide confirmación antes de omitir un paso con datos capturados
   * @param conCambios true si el usuario capturó algo que no se ha guardado
   * @returns true si se puede omitir
   */
  confirmarOmitir(conCambios) {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (!conCambios) return true;
      const alerta = yield _this3.alertCtrl.create({
        header: '¿Omitir sin guardar?',
        message: 'Se perderán los datos que capturaste en este paso.',
        buttons: [{
          text: 'Cancelar',
          role: 'cancel'
        }, {
          text: 'Omitir',
          role: 'destructive'
        }]
      });
      yield alerta.present();
      const {
        role
      } = yield alerta.onDidDismiss();
      return role === 'destructive';
    })();
  }
  /**
   * Obtener los datos de select para negocio
   * @param uri Uri con los parámetros
   * @param method String del método a llamar
   * @returns @interface
   */
  obtenerCatalogo(uri, method) {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const res = yield _this4.authService.postData(uri, method);
      console.log("RES::", res);
      try {
        if (!res.success) return {
          error: 1,
          mensaje: res.message,
          code: res.code
        };else return {
          error: 0,
          mensaje: res,
          code: res.code
        };
      } catch (error) {
        return {
          error: 1,
          mensaje: error.message || 'Ocurrio un error',
          code: error.code
        };
      }
    })();
  }
}
_breadcrumEmpresaProvider = breadcrumEmpresaProvider;
_breadcrumEmpresaProvider.ɵfac = function breadcrumEmpresaProvider_Factory(t) {
  return new (t || _breadcrumEmpresaProvider)(_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_4__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_4__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵinject"](_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_1__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵinject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_2__.Storage));
};
_breadcrumEmpresaProvider.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjectable"]({
  token: _breadcrumEmpresaProvider,
  factory: _breadcrumEmpresaProvider.ɵfac
});

/***/ }),

/***/ 76746:
/*!*************************************************!*\
  !*** ./node_modules/@maskito/core/index.esm.js ***!
  \*************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   MASKITO_DEFAULT_ELEMENT_PREDICATE: () => (/* binding */ MASKITO_DEFAULT_ELEMENT_PREDICATE),
/* harmony export */   MASKITO_DEFAULT_OPTIONS: () => (/* binding */ MASKITO_DEFAULT_OPTIONS),
/* harmony export */   Maskito: () => (/* binding */ Maskito),
/* harmony export */   maskitoAdaptContentEditable: () => (/* binding */ maskitoAdaptContentEditable),
/* harmony export */   maskitoInitialCalibrationPlugin: () => (/* binding */ maskitoInitialCalibrationPlugin),
/* harmony export */   maskitoPipe: () => (/* binding */ maskitoPipe),
/* harmony export */   maskitoStrictCompositionPlugin: () => (/* binding */ maskitoStrictCompositionPlugin),
/* harmony export */   maskitoTransform: () => (/* binding */ maskitoTransform),
/* harmony export */   maskitoUpdateElement: () => (/* binding */ maskitoUpdateElement)
/* harmony export */ });
function getContentEditableSelection(element) {
  const {
    anchorOffset = 0,
    focusOffset = 0
  } = element.ownerDocument.getSelection() || {};
  const from = Math.min(anchorOffset, focusOffset);
  const to = Math.max(anchorOffset, focusOffset);
  return [from, to];
}
function setContentEditableSelection(element, [from, to]) {
  var _a, _b;
  const document = element.ownerDocument;
  const range = document.createRange();
  range.setStart(element.firstChild || element, Math.min(from, ((_a = element.textContent) === null || _a === void 0 ? void 0 : _a.length) || 0));
  range.setEnd(element.lastChild || element, Math.min(to, ((_b = element.textContent) === null || _b === void 0 ? void 0 : _b.length) || 0));
  const selection = document.getSelection();
  if (selection) {
    selection.removeAllRanges();
    selection.addRange(range);
  }
}
class ContentEditableAdapter {
  constructor(element) {
    this.element = element;
    this.maxLength = Infinity;
  }
  get value() {
    return this.element.innerText.replace(/\n\n$/, '\n');
  }
  set value(value) {
    // Setting into innerHTML of element with `white-space: pre;` style
    this.element.innerHTML = value.replace(/\n$/, '\n\n');
  }
  get selectionStart() {
    return getContentEditableSelection(this.element)[0];
  }
  get selectionEnd() {
    return getContentEditableSelection(this.element)[1];
  }
  setSelectionRange(from, to) {
    setContentEditableSelection(this.element, [from || 0, to || 0]);
  }
  select() {
    this.setSelectionRange(0, this.value.length);
  }
}
function maskitoAdaptContentEditable(element) {
  const adapter = new ContentEditableAdapter(element);
  return new Proxy(element, {
    get(target, prop) {
      if (prop in adapter) {
        return adapter[prop];
      }
      const nativeProperty = target[prop];
      return typeof nativeProperty === 'function' ? nativeProperty.bind(target) : nativeProperty;
    },
    set(target, prop, val, receiver) {
      return Reflect.set(prop in adapter ? adapter : target, prop, val, receiver);
    }
  });
}
const MASKITO_DEFAULT_ELEMENT_PREDICATE = e => e.isContentEditable ? maskitoAdaptContentEditable(e) : e.querySelector('input,textarea') || e;
const MASKITO_DEFAULT_OPTIONS = {
  mask: /^.*$/,
  preprocessors: [],
  postprocessors: [],
  plugins: [],
  overwriteMode: 'shift'
};
class MaskHistory {
  constructor() {
    this.now = null;
    this.past = [];
    this.future = [];
  }
  undo() {
    const state = this.past.pop();
    if (state && this.now) {
      this.future.push(this.now);
      this.updateElement(state, 'historyUndo');
    }
  }
  redo() {
    const state = this.future.pop();
    if (state && this.now) {
      this.past.push(this.now);
      this.updateElement(state, 'historyRedo');
    }
  }
  updateHistory(state) {
    if (!this.now) {
      this.now = state;
      return;
    }
    const isValueChanged = this.now.value !== state.value;
    const isSelectionChanged = this.now.selection.some((item, index) => item !== state.selection[index]);
    if (!isValueChanged && !isSelectionChanged) {
      return;
    }
    if (isValueChanged) {
      this.past.push(this.now);
      this.future = [];
    }
    this.now = state;
  }
  updateElement(state, inputType) {
    this.now = state;
    this.updateElementState(state, {
      inputType,
      data: null
    });
  }
}
function areElementValuesEqual(sampleState, ...states) {
  return states.every(({
    value
  }) => value === sampleState.value);
}
function areElementStatesEqual(sampleState, ...states) {
  return states.every(({
    value,
    selection
  }) => value === sampleState.value && selection[0] === sampleState.selection[0] && selection[1] === sampleState.selection[1]);
}
function applyOverwriteMode({
  value,
  selection
}, newCharacters, mode) {
  const [from, to] = selection;
  const computedMode = typeof mode === 'function' ? mode({
    value,
    selection
  }) : mode;
  return {
    value,
    selection: computedMode === 'replace' ? [from, from + newCharacters.length] : [from, to]
  };
}
function isFixedCharacter(char) {
  return typeof char === 'string';
}
function getLeadingFixedCharacters(mask, validatedValuePart, newCharacter, initialElementState) {
  let leadingFixedCharacters = '';
  for (let i = validatedValuePart.length; i < mask.length; i++) {
    const charConstraint = mask[i];
    const isInitiallyExisted = (initialElementState === null || initialElementState === void 0 ? void 0 : initialElementState.value[i]) === charConstraint;
    if (!isFixedCharacter(charConstraint) || charConstraint === newCharacter && !isInitiallyExisted) {
      return leadingFixedCharacters;
    }
    leadingFixedCharacters += charConstraint;
  }
  return leadingFixedCharacters;
}
function validateValueWithMask(value, maskExpression) {
  if (Array.isArray(maskExpression)) {
    return value.length === maskExpression.length && Array.from(value).every((char, i) => {
      const charConstraint = maskExpression[i];
      return isFixedCharacter(charConstraint) ? char === charConstraint : char.match(charConstraint);
    });
  }
  return maskExpression.test(value);
}
function guessValidValueByPattern(elementState, mask, initialElementState) {
  let maskedFrom = null;
  let maskedTo = null;
  const maskedValue = Array.from(elementState.value).reduce((validatedCharacters, char, charIndex) => {
    const leadingCharacters = getLeadingFixedCharacters(mask, validatedCharacters, char, initialElementState);
    const newValidatedChars = validatedCharacters + leadingCharacters;
    const charConstraint = mask[newValidatedChars.length];
    if (isFixedCharacter(charConstraint)) {
      return newValidatedChars + charConstraint;
    }
    if (!char.match(charConstraint)) {
      return newValidatedChars;
    }
    if (maskedFrom === null && charIndex >= elementState.selection[0]) {
      maskedFrom = newValidatedChars.length;
    }
    if (maskedTo === null && charIndex >= elementState.selection[1]) {
      maskedTo = newValidatedChars.length;
    }
    return newValidatedChars + char;
  }, '');
  const trailingFixedCharacters = getLeadingFixedCharacters(mask, maskedValue, '', initialElementState);
  return {
    value: validateValueWithMask(maskedValue + trailingFixedCharacters, mask) ? maskedValue + trailingFixedCharacters : maskedValue,
    selection: [maskedFrom !== null && maskedFrom !== void 0 ? maskedFrom : maskedValue.length, maskedTo !== null && maskedTo !== void 0 ? maskedTo : maskedValue.length]
  };
}
function guessValidValueByRegExp({
  value,
  selection
}, maskRegExp) {
  const [from, to] = selection;
  let newFrom = from;
  let newTo = to;
  const validatedValue = Array.from(value).reduce((validatedValuePart, char, i) => {
    const newPossibleValue = validatedValuePart + char;
    if (from === i) {
      newFrom = validatedValuePart.length;
    }
    if (to === i) {
      newTo = validatedValuePart.length;
    }
    return newPossibleValue.match(maskRegExp) ? newPossibleValue : validatedValuePart;
  }, '');
  return {
    value: validatedValue,
    selection: [newFrom, newTo]
  };
}
function calibrateValueByMask(elementState, mask, initialElementState = null) {
  if (validateValueWithMask(elementState.value, mask)) {
    return elementState;
  }
  const {
    value,
    selection
  } = Array.isArray(mask) ? guessValidValueByPattern(elementState, mask, initialElementState) : guessValidValueByRegExp(elementState, mask);
  return {
    selection,
    value: Array.isArray(mask) ? value.slice(0, mask.length) : value
  };
}
function removeFixedMaskCharacters(initialElementState, mask) {
  if (!Array.isArray(mask)) {
    return initialElementState;
  }
  const [from, to] = initialElementState.selection;
  const selection = [];
  const unmaskedValue = Array.from(initialElementState.value).reduce((rawValue, char, i) => {
    const charConstraint = mask[i];
    if (i === from) {
      selection.push(rawValue.length);
    }
    if (i === to) {
      selection.push(rawValue.length);
    }
    return isFixedCharacter(charConstraint) && charConstraint === char ? rawValue : rawValue + char;
  }, '');
  if (selection.length < 2) {
    selection.push(...new Array(2 - selection.length).fill(unmaskedValue.length));
  }
  return {
    value: unmaskedValue,
    selection: [selection[0], selection[1]]
  };
}
class MaskModel {
  constructor(initialElementState, maskOptions) {
    this.initialElementState = initialElementState;
    this.maskOptions = maskOptions;
    this.value = '';
    this.selection = [0, 0];
    const {
      value,
      selection
    } = calibrateValueByMask(this.initialElementState, this.getMaskExpression(this.initialElementState));
    this.value = value;
    this.selection = selection;
  }
  addCharacters([from, to], newCharacters) {
    const {
      value
    } = this;
    const maskExpression = this.getMaskExpression({
      value: value.slice(0, from) + newCharacters + value.slice(to),
      selection: [from + newCharacters.length, from + newCharacters.length]
    });
    const initialElementState = {
      value,
      selection: [from, to]
    };
    const unmaskedElementState = removeFixedMaskCharacters(initialElementState, maskExpression);
    const [unmaskedFrom, unmaskedTo] = applyOverwriteMode(unmaskedElementState, newCharacters, this.maskOptions.overwriteMode).selection;
    const newUnmaskedLeadingValuePart = unmaskedElementState.value.slice(0, unmaskedFrom) + newCharacters;
    const newCaretIndex = newUnmaskedLeadingValuePart.length;
    const maskedElementState = calibrateValueByMask({
      value: newUnmaskedLeadingValuePart + unmaskedElementState.value.slice(unmaskedTo),
      selection: [newCaretIndex, newCaretIndex]
    }, maskExpression, initialElementState);
    const isInvalidCharsInsertion =
    // eslint-disable-next-line @typescript-eslint/prefer-string-starts-ends-with
    value.slice(0, unmaskedFrom) === calibrateValueByMask({
      value: newUnmaskedLeadingValuePart,
      selection: [newCaretIndex, newCaretIndex]
    }, maskExpression, initialElementState).value;
    if (isInvalidCharsInsertion || areElementStatesEqual(this, maskedElementState) // If typing new characters does not change value
    ) {
      throw new Error('Invalid mask value');
    }
    this.value = maskedElementState.value;
    this.selection = maskedElementState.selection;
  }
  deleteCharacters([from, to]) {
    if (from === to || !to) {
      return;
    }
    const {
      value
    } = this;
    const maskExpression = this.getMaskExpression({
      value: value.slice(0, from) + value.slice(to),
      selection: [from, from]
    });
    const initialElementState = {
      value,
      selection: [from, to]
    };
    const unmaskedElementState = removeFixedMaskCharacters(initialElementState, maskExpression);
    const [unmaskedFrom, unmaskedTo] = unmaskedElementState.selection;
    const newUnmaskedValue = unmaskedElementState.value.slice(0, unmaskedFrom) + unmaskedElementState.value.slice(unmaskedTo);
    const maskedElementState = calibrateValueByMask({
      value: newUnmaskedValue,
      selection: [unmaskedFrom, unmaskedFrom]
    }, maskExpression, initialElementState);
    this.value = maskedElementState.value;
    this.selection = maskedElementState.selection;
  }
  getMaskExpression(elementState) {
    const {
      mask
    } = this.maskOptions;
    return typeof mask === 'function' ? mask(elementState) : mask;
  }
}
class EventListener {
  constructor(element) {
    this.element = element;
    this.listeners = [];
  }
  listen(eventType, fn, options) {
    const untypedFn = fn;
    this.element.addEventListener(eventType, untypedFn, options);
    this.listeners.push(() => this.element.removeEventListener(eventType, untypedFn));
  }
  destroy() {
    this.listeners.forEach(stopListen => stopListen());
  }
}
const HotkeyModifier = {
  CTRL: 1 << 0,
  ALT: 1 << 1,
  SHIFT: 1 << 2,
  META: 1 << 3
};
// TODO add variants that can be processed correctly
const HotkeyCode = {
  Y: 89,
  Z: 90
};
/**
 * Checks if the passed keyboard event match the required hotkey.
 *
 * @example
 * input.addEventListener('keydown', (event) => {
 *     if (isHotkey(event, HotkeyModifier.CTRL | HotkeyModifier.SHIFT, HotkeyCode.Z)) {
 *         // redo hotkey pressed
 *     }
 * })
 *
 * @return will return `true` only if the {@link HotkeyCode} matches and only the necessary
 * {@link HotkeyModifier modifiers} have been pressed
 */
function isHotkey(event, modifiers, hotkeyCode) {
  return event.ctrlKey === !!(modifiers & HotkeyModifier.CTRL) && event.altKey === !!(modifiers & HotkeyModifier.ALT) && event.shiftKey === !!(modifiers & HotkeyModifier.SHIFT) && event.metaKey === !!(modifiers & HotkeyModifier.META) &&
  /**
   * We intentionally use legacy {@link KeyboardEvent#keyCode `keyCode`} property. It is more
   * "keyboard-layout"-independent than {@link KeyboardEvent#key `key`} or {@link KeyboardEvent#code `code`} properties.
   * @see {@link https://github.com/taiga-family/maskito/issues/315 `KeyboardEvent#code` issue}
   */
  event.keyCode === hotkeyCode;
}
function isRedo(event) {
  return isHotkey(event, HotkeyModifier.CTRL, HotkeyCode.Y) ||
  // Windows
  isHotkey(event, HotkeyModifier.CTRL | HotkeyModifier.SHIFT, HotkeyCode.Z) ||
  // Windows & Android
  isHotkey(event, HotkeyModifier.META | HotkeyModifier.SHIFT, HotkeyCode.Z) // macOS & iOS
  ;
}
function isUndo(event) {
  return isHotkey(event, HotkeyModifier.CTRL, HotkeyCode.Z) ||
  // Windows & Android
  isHotkey(event, HotkeyModifier.META, HotkeyCode.Z) // macOS & iOS
  ;
}

/**
 * Sets value to element, and dispatches input event
 * if you passed ELementState, it also sets selection range
 *
 * @example
 * maskitoUpdateElement(input, newValue);
 * maskitoUpdateElement(input, elementState);
 *
 * @see {@link https://github.com/taiga-family/maskito/issues/804 issue}
 *
 * @return void
 */
function maskitoUpdateElement(element, valueOrElementState) {
  var _a;
  const initialValue = element.value;
  if (typeof valueOrElementState === 'string') {
    element.value = valueOrElementState;
  } else {
    const [from, to] = valueOrElementState.selection;
    element.value = valueOrElementState.value;
    if (element.matches(':focus')) {
      (_a = element.setSelectionRange) === null || _a === void 0 ? void 0 : _a.call(element, from, to);
    }
  }
  if (element.value !== initialValue) {
    element.dispatchEvent(new Event('input',
    /**
     * React handles this event only on bubbling phase
     *
     * here is the list of events that are processed in the capture stage, others are processed in the bubbling stage
     * https://github.com/facebook/react/blob/cb2439624f43c510007f65aea5c50a8bb97917e4/packages/react-dom-bindings/src/events/DOMPluginEventSystem.js#L222
     */
    {
      bubbles: true
    }));
  }
}
function getLineSelection({
  value,
  selection
}, isForward) {
  const [from, to] = selection;
  if (from !== to) {
    return [from, to];
  }
  const nearestBreak = isForward ? value.slice(from).indexOf('\n') + 1 || value.length : value.slice(0, to).lastIndexOf('\n') + 1;
  const selectFrom = isForward ? from : nearestBreak;
  const selectTo = isForward ? nearestBreak : to;
  return [selectFrom, selectTo];
}
function getNotEmptySelection({
  value,
  selection
}, isForward) {
  const [from, to] = selection;
  if (from !== to) {
    return [from, to];
  }
  const notEmptySelection = isForward ? [from, to + 1] : [from - 1, to];
  return notEmptySelection.map(x => Math.min(Math.max(x, 0), value.length));
}
const TRAILING_SPACES_REG = /\s+$/g;
const LEADING_SPACES_REG = /^\s+/g;
const SPACE_REG = /\s/;
function getWordSelection({
  value,
  selection
}, isForward) {
  const [from, to] = selection;
  if (from !== to) {
    return [from, to];
  }
  if (isForward) {
    const valueAfterSelectionStart = value.slice(from);
    const [leadingSpaces] = valueAfterSelectionStart.match(LEADING_SPACES_REG) || [''];
    const nearestWordEndIndex = valueAfterSelectionStart.trimStart().search(SPACE_REG);
    return [from, nearestWordEndIndex !== -1 ? from + leadingSpaces.length + nearestWordEndIndex : value.length];
  }
  const valueBeforeSelectionEnd = value.slice(0, to);
  const [trailingSpaces] = valueBeforeSelectionEnd.match(TRAILING_SPACES_REG) || [''];
  const selectedWordLength = valueBeforeSelectionEnd.trimEnd().split('').reverse().findIndex(char => char.match(SPACE_REG));
  return [selectedWordLength !== -1 ? to - trailingSpaces.length - selectedWordLength : 0, to];
}

/* eslint-disable @typescript-eslint/ban-types */
/**
 * @internal
 */
function maskitoPipe(processors = []) {
  return (initialData, ...readonlyArgs) => processors.reduce((data, fn) => Object.assign(Object.assign({}, data), fn(data, ...readonlyArgs)), initialData);
}
function maskitoTransform(valueOrState, maskitoOptions) {
  const options = Object.assign(Object.assign({}, MASKITO_DEFAULT_OPTIONS), maskitoOptions);
  const preprocessor = maskitoPipe(options.preprocessors);
  const postprocessor = maskitoPipe(options.postprocessors);
  const initialElementState = typeof valueOrState === 'string' ? {
    value: valueOrState,
    selection: [0, 0]
  } : valueOrState;
  const {
    elementState
  } = preprocessor({
    elementState: initialElementState,
    data: ''
  }, 'validation');
  const maskModel = new MaskModel(elementState, options);
  const {
    value,
    selection
  } = postprocessor(maskModel, initialElementState);
  return typeof valueOrState === 'string' ? value : {
    value,
    selection
  };
}
function maskitoInitialCalibrationPlugin(customOptions) {
  return (element, options) => {
    const from = element.selectionStart || 0;
    const to = element.selectionEnd || 0;
    maskitoUpdateElement(element, {
      value: maskitoTransform(element.value, customOptions || options),
      selection: [from, to]
    });
  };
}
function maskitoStrictCompositionPlugin() {
  return (element, maskitoOptions) => {
    const listener = event => {
      if (event.inputType !== 'insertCompositionText') {
        return;
      }
      const selection = [element.selectionStart || 0, element.selectionEnd || 0];
      const elementState = {
        selection,
        value: element.value
      };
      const validatedState = maskitoTransform(elementState, maskitoOptions);
      if (!areElementStatesEqual(elementState, validatedState)) {
        event.preventDefault();
        maskitoUpdateElement(element, validatedState);
      }
    };
    element.addEventListener('input', listener);
    return () => element.removeEventListener('input', listener);
  };
}
class Maskito extends MaskHistory {
  constructor(element, maskitoOptions) {
    super();
    this.element = element;
    this.maskitoOptions = maskitoOptions;
    this.isTextArea = this.element.nodeName === 'TEXTAREA';
    this.eventListener = new EventListener(this.element);
    this.options = Object.assign(Object.assign({}, MASKITO_DEFAULT_OPTIONS), this.maskitoOptions);
    this.preprocessor = maskitoPipe(this.options.preprocessors);
    this.postprocessor = maskitoPipe(this.options.postprocessors);
    this.teardowns = this.options.plugins.map(plugin => plugin(this.element, this.options));
    this.updateHistory(this.elementState);
    this.eventListener.listen('keydown', event => {
      if (isRedo(event)) {
        event.preventDefault();
        return this.redo();
      }
      if (isUndo(event)) {
        event.preventDefault();
        return this.undo();
      }
    });
    this.eventListener.listen('beforeinput', event => {
      var _a;
      const isForward = event.inputType.includes('Forward');
      this.updateHistory(this.elementState);
      switch (event.inputType) {
        // historyUndo/historyRedo will not be triggered if value was modified programmatically
        case 'historyUndo':
          event.preventDefault();
          return this.undo();
        case 'historyRedo':
          event.preventDefault();
          return this.redo();
        case 'deleteByCut':
        case 'deleteContentBackward':
        case 'deleteContentForward':
          return this.handleDelete({
            event,
            isForward,
            selection: getNotEmptySelection(this.elementState, isForward)
          });
        case 'deleteWordForward':
        case 'deleteWordBackward':
          return this.handleDelete({
            event,
            isForward,
            selection: getWordSelection(this.elementState, isForward),
            force: true
          });
        case 'deleteSoftLineBackward':
        case 'deleteSoftLineForward':
        case 'deleteHardLineBackward':
        case 'deleteHardLineForward':
          return this.handleDelete({
            event,
            isForward,
            selection: getLineSelection(this.elementState, isForward),
            force: true
          });
        case 'insertCompositionText':
          return;
        // will be handled inside `compositionend` event
        case 'insertReplacementText':
          /**
           * According {@link https://www.w3.org/TR/input-events-2 W3C specification}:
           * > `insertReplacementText` – insert or replace existing text by means of a spell checker,
           * > auto-correct, writing suggestions or similar.
           * ___
           * Firefox emits `insertReplacementText` event for its suggestion/autofill and for spell checker.
           * However, it is impossible to detect which part of the textfield value is going to be replaced
           * (`selectionStart` and `selectionEnd` just equal to the last caret position).
           * ___
           * Chrome does not fire `beforeinput` event for its suggestion/autofill.
           * It emits only `input` event with `inputType` and `data` set to `undefined`.
           * ___
           * All these browser limitations make us to validate the result value later in `input` event.
           */
          return;
        case 'insertLineBreak':
        case 'insertParagraph':
          return this.handleEnter(event);
        case 'insertFromPaste':
        case 'insertText':
        case 'insertFromDrop':
        default:
          return this.handleInsert(event, event.data || (
          // `event.data` for `contentEditable` is always `null` for paste/drop events
          (_a = event.dataTransfer) === null || _a === void 0 ? void 0 : _a.getData('text/plain')) || '');
      }
    });
    this.eventListener.listen('input', ({
      inputType
    }) => {
      if (inputType === 'insertCompositionText') {
        return; // will be handled inside `compositionend` event
      }
      this.ensureValueFitsMask();
      this.updateHistory(this.elementState);
    });
    this.eventListener.listen('compositionend', () => {
      this.ensureValueFitsMask();
      this.updateHistory(this.elementState);
    });
  }
  get elementState() {
    const {
      value,
      selectionStart,
      selectionEnd
    } = this.element;
    return {
      value,
      selection: [selectionStart || 0, selectionEnd || 0]
    };
  }
  get maxLength() {
    const {
      maxLength
    } = this.element;
    return maxLength === -1 ? Infinity : maxLength;
  }
  destroy() {
    this.eventListener.destroy();
    this.teardowns.forEach(teardown => teardown === null || teardown === void 0 ? void 0 : teardown());
  }
  updateElementState({
    value,
    selection
  }, eventInit = {
    inputType: 'insertText',
    data: null
  }) {
    const initialValue = this.elementState.value;
    this.updateValue(value);
    this.updateSelectionRange(selection);
    if (initialValue !== value) {
      this.dispatchInputEvent(eventInit);
    }
  }
  updateSelectionRange([from, to]) {
    var _a;
    const {
      element
    } = this;
    if (element.matches(':focus') && (element.selectionStart !== from || element.selectionEnd !== to)) {
      (_a = element.setSelectionRange) === null || _a === void 0 ? void 0 : _a.call(element, from, to);
    }
  }
  updateValue(value) {
    this.element.value = value;
  }
  ensureValueFitsMask() {
    this.updateElementState(maskitoTransform(this.elementState, this.options));
  }
  dispatchInputEvent(eventInit = {
    inputType: 'insertText',
    data: null
  }) {
    if (globalThis.InputEvent) {
      this.element.dispatchEvent(new InputEvent('input', Object.assign(Object.assign({}, eventInit), {
        bubbles: true,
        cancelable: false
      })));
    }
  }
  handleDelete({
    event,
    selection,
    isForward,
    force = false
  }) {
    const initialState = {
      value: this.elementState.value,
      selection
    };
    const [initialFrom, initialTo] = initialState.selection;
    const {
      elementState
    } = this.preprocessor({
      elementState: initialState,
      data: ''
    }, isForward ? 'deleteForward' : 'deleteBackward');
    const maskModel = new MaskModel(elementState, this.options);
    const [from, to] = elementState.selection;
    maskModel.deleteCharacters([from, to]);
    const newElementState = this.postprocessor(maskModel, initialState);
    const newPossibleValue = initialState.value.slice(0, initialFrom) + initialState.value.slice(initialTo);
    if (newPossibleValue === newElementState.value && !force && !this.element.isContentEditable) {
      return;
    }
    event.preventDefault();
    if (areElementValuesEqual(initialState, elementState, maskModel, newElementState)) {
      // User presses Backspace/Delete for the fixed value
      return this.updateSelectionRange(isForward ? [to, to] : [from, from]);
    }
    this.updateElementState(newElementState, {
      inputType: event.inputType,
      data: null
    });
    this.updateHistory(newElementState);
  }
  handleInsert(event, data) {
    const initialElementState = this.elementState;
    const {
      elementState,
      data: insertedText = data
    } = this.preprocessor({
      data,
      elementState: initialElementState
    }, 'insert');
    const maskModel = new MaskModel(elementState, this.options);
    try {
      maskModel.addCharacters(elementState.selection, insertedText);
    } catch (_a) {
      return event.preventDefault();
    }
    const [from, to] = elementState.selection;
    const newPossibleValue = initialElementState.value.slice(0, from) + data + initialElementState.value.slice(to);
    const newElementState = this.postprocessor(maskModel, initialElementState);
    if (newElementState.value.length > this.maxLength) {
      return event.preventDefault();
    }
    if (newPossibleValue !== newElementState.value || this.element.isContentEditable) {
      event.preventDefault();
      this.updateElementState(newElementState, {
        data,
        inputType: event.inputType
      });
      this.updateHistory(newElementState);
    }
  }
  handleEnter(event) {
    if (this.isTextArea || this.element.isContentEditable) {
      this.handleInsert(event, '\n');
    }
  }
}


/***/ }),

/***/ 58041:
/*!********************************************************************!*\
  !*** ./node_modules/@maskito/angular/fesm2020/maskito-angular.mjs ***!
  \********************************************************************/
/***/ ((__unused_webpack___webpack_module__, __webpack_exports__, __webpack_require__) => {

__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   MaskitoCVA: () => (/* binding */ MaskitoCVA),
/* harmony export */   MaskitoDirective: () => (/* binding */ MaskitoDirective),
/* harmony export */   MaskitoModule: () => (/* binding */ MaskitoModule),
/* harmony export */   MaskitoPipe: () => (/* binding */ MaskitoPipe)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _angular_forms__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/forms */ 34456);
/* harmony import */ var _maskito_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @maskito/core */ 76746);





class MaskitoDirective {
  constructor() {
    this.elementRef = (0,_angular_core__WEBPACK_IMPORTED_MODULE_2__.inject)(_angular_core__WEBPACK_IMPORTED_MODULE_2__.ElementRef).nativeElement;
    this.ngZone = (0,_angular_core__WEBPACK_IMPORTED_MODULE_2__.inject)(_angular_core__WEBPACK_IMPORTED_MODULE_2__.NgZone);
    this.maskedElement = null;
    this.options = null;
    this.elementPredicate = _maskito_core__WEBPACK_IMPORTED_MODULE_1__.MASKITO_DEFAULT_ELEMENT_PREDICATE;
    const accessor = (0,_angular_core__WEBPACK_IMPORTED_MODULE_2__.inject)(_angular_forms__WEBPACK_IMPORTED_MODULE_3__.DefaultValueAccessor, {
      self: true,
      optional: true
    });
    if (accessor) {
      const original = accessor.writeValue.bind(accessor);
      accessor.writeValue = value => {
        original(this.options ? (0,_maskito_core__WEBPACK_IMPORTED_MODULE_1__.maskitoTransform)(String(value !== null && value !== void 0 ? value : ''), this.options) : value);
      };
    }
  }
  ngOnChanges() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      var _this$maskedElement;
      const {
        elementPredicate,
        options
      } = _this;
      (_this$maskedElement = _this.maskedElement) === null || _this$maskedElement === void 0 || _this$maskedElement.destroy();
      if (!options) {
        return;
      }
      const predicateResult = yield elementPredicate(_this.elementRef);
      if (_this.elementPredicate !== elementPredicate) {
        // Ignore the result of the predicate if the
        // maskito element has changed before the predicate was resolved.
        return;
      }
      _this.ngZone.runOutsideAngular(() => {
        _this.maskedElement = new _maskito_core__WEBPACK_IMPORTED_MODULE_1__.Maskito(predicateResult, options);
      });
    })();
  }
  ngOnDestroy() {
    var _this$maskedElement2;
    (_this$maskedElement2 = this.maskedElement) === null || _this$maskedElement2 === void 0 || _this$maskedElement2.destroy();
  }
}
MaskitoDirective.ɵfac = function MaskitoDirective_Factory(t) {
  return new (t || MaskitoDirective)();
};
MaskitoDirective.ɵdir = /* @__PURE__ */_angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵɵdefineDirective"]({
  type: MaskitoDirective,
  selectors: [["", "maskito", ""]],
  inputs: {
    options: [_angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵɵInputFlags"].None, "maskito", "options"],
    elementPredicate: [_angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵɵInputFlags"].None, "maskitoElement", "elementPredicate"]
  },
  standalone: true,
  features: [_angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵɵNgOnChangesFeature"]]
});
(() => {
  (typeof ngDevMode === "undefined" || ngDevMode) && _angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵsetClassMetadata"](MaskitoDirective, [{
    type: _angular_core__WEBPACK_IMPORTED_MODULE_2__.Directive,
    args: [{
      standalone: true,
      selector: '[maskito]'
    }]
  }], function () {
    return [];
  }, {
    options: [{
      type: _angular_core__WEBPACK_IMPORTED_MODULE_2__.Input,
      args: ['maskito']
    }],
    elementPredicate: [{
      type: _angular_core__WEBPACK_IMPORTED_MODULE_2__.Input,
      args: ['maskitoElement']
    }]
  });
})();
class MaskitoPipe {
  transform(value, maskitoOptions) {
    return (0,_maskito_core__WEBPACK_IMPORTED_MODULE_1__.maskitoTransform)(String(value !== null && value !== void 0 ? value : ''), maskitoOptions !== null && maskitoOptions !== void 0 ? maskitoOptions : _maskito_core__WEBPACK_IMPORTED_MODULE_1__.MASKITO_DEFAULT_OPTIONS);
  }
}
MaskitoPipe.ɵfac = function MaskitoPipe_Factory(t) {
  return new (t || MaskitoPipe)();
};
MaskitoPipe.ɵpipe = /* @__PURE__ */_angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵɵdefinePipe"]({
  name: "maskito",
  type: MaskitoPipe,
  pure: true,
  standalone: true
});
(() => {
  (typeof ngDevMode === "undefined" || ngDevMode) && _angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵsetClassMetadata"](MaskitoPipe, [{
    type: _angular_core__WEBPACK_IMPORTED_MODULE_2__.Pipe,
    args: [{
      standalone: true,
      name: 'maskito'
    }]
  }], null, null);
})();

/**
 * @deprecated Just use `MaskitoDirective`, `MaskitoCVA` no longer needed.
 */
class MaskitoCVA {}
MaskitoCVA.ɵfac = function MaskitoCVA_Factory(t) {
  return new (t || MaskitoCVA)();
};
MaskitoCVA.ɵdir = /* @__PURE__ */_angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵɵdefineDirective"]({
  type: MaskitoCVA,
  selectors: [["input", "maskito", ""], ["textarea", "maskito", ""]],
  inputs: {
    maskito: "maskito"
  },
  standalone: true
});
(() => {
  (typeof ngDevMode === "undefined" || ngDevMode) && _angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵsetClassMetadata"](MaskitoCVA, [{
    type: _angular_core__WEBPACK_IMPORTED_MODULE_2__.Directive,
    args: [{
      standalone: true,
      selector: 'input[maskito], textarea[maskito]'
    }]
  }], null, {
    maskito: [{
      type: _angular_core__WEBPACK_IMPORTED_MODULE_2__.Input
    }]
  });
})();
/**
 * @deprecated Use standalone `MaskitoDirective` and `MaskitoPipe` instead.
 * Learn more: https://maskito.dev/frameworks/angular
 * ___
 * TODO: Delete it in v3.0 (after Taiga UI 4.0 will be released and bumped in this repository).
 * Taiga UI (3.x.x) uses Maskito (1.x.x) <=> Maskito (2.x.x) uses Taiga UI (3.x.x) to build demo application.
 * Also, NPM workspaces create symlinks for `@maskito/*` inside `node_modules`.
 * All this together don't allow us to build Maskito's demo without this legacy module.
 * ___
 * > nx build demo
 * ```
 * ./node_modules/@taiga-ui/kit/fesm2015/taiga-ui-kit-components-input-date.js:465:29-42 -
 * Error: export 'MaskitoModule' (imported as 'MaskitoModule') was not found in '@maskito/angular'
 * (possible exports: MaskitoCVA, MaskitoDirective, MaskitoPipe)
 * ```
 */
class MaskitoModule {}
MaskitoModule.ɵfac = function MaskitoModule_Factory(t) {
  return new (t || MaskitoModule)();
};
MaskitoModule.ɵmod = /* @__PURE__ */_angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵɵdefineNgModule"]({
  type: MaskitoModule
});
MaskitoModule.ɵinj = /* @__PURE__ */_angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵɵdefineInjector"]({});
(() => {
  (typeof ngDevMode === "undefined" || ngDevMode) && _angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵsetClassMetadata"](MaskitoModule, [{
    type: _angular_core__WEBPACK_IMPORTED_MODULE_2__.NgModule,
    args: [{
      imports: [MaskitoDirective, MaskitoCVA, MaskitoPipe],
      exports: [MaskitoDirective, MaskitoCVA, MaskitoPipe]
    }]
  }], null, null);
})();

/**
 * Generated bundle index. Do not edit.
 */



/***/ })

}]);
//# sourceMappingURL=default-src_app_services_google-maps_google-maps_service_ts-src_app_services_utils_breadcrum--feef13.js.map