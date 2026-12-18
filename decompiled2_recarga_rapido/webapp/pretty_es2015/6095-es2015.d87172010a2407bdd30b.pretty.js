"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [6095],
  {
    63997: function (t, e, i) {
      i.d(e, {
        O: function () {
          return c;
        },
      });
      var o = i(88720),
        n = i(3679),
        s = i(38583);
      const r = ["cell"];
      function a(t, e) {
        if (1 & t) {
          const t = o.EpF();
          (o.TgZ(0, "input", 2, 3),
            o.NdJ("input", function (e) {
              const i = o.CHM(t).$implicit;
              return o.oxw().onInput(e, i);
            })("keydown", function (e) {
              const i = o.CHM(t).$implicit;
              return o.oxw().onKeydown(e, i);
            })("paste", function (e) {
              const i = o.CHM(t).$implicit;
              return o.oxw().onPaste(e, i);
            })("focus", function () {
              const e = o.CHM(t).$implicit;
              return o.oxw().onFocus(e);
            })("blur", function () {
              return (o.CHM(t), o.oxw().onBlur());
            }),
            o.qZA());
        }
        if (2 & t) {
          const t = e.$implicit,
            i = o.oxw();
          (o.ekj("code-input__cell--filled", !!i.values[t]),
            o.Q6J("disabled", i.disabled)("value", i.values[t]),
            o.uIk("inputmode", i.inputMode)(
              "autocomplete",
              0 === t ? "one-time-code" : "off",
            )("aria-label", i.ariaLabel + " " + (t + 1))(
              "maxlength",
              0 === t ? i.length : 1,
            ));
        }
      }
      let c = (() => {
        class t {
          constructor(t) {
            ((this.cdr = t),
              (this.length = 6),
              (this.autoFocus = !0),
              (this.disabled = !1),
              (this.inputMode = "numeric"),
              (this.ariaLabel = "Verification code"),
              (this.complete = new o.vpe()),
              (this.codeChange = new o.vpe()),
              (this.slots = []),
              (this.values = []),
              (this.onChange = () => {}),
              (this.onTouched = () => {}),
              this.rebuild());
          }
          ngOnChanges(t) {
            t.length && this.rebuild();
          }
          ngAfterViewInit() {
            this.autoFocus &&
              !this.disabled &&
              setTimeout(() => this.focusIndex(0), 200);
          }
          writeValue(t) {
            const e = this.sanitize(t || "");
            ((this.values = Array.from(
              { length: this.length },
              (t, i) => e[i] || "",
            )),
              this.cdr.markForCheck());
          }
          registerOnChange(t) {
            this.onChange = t;
          }
          registerOnTouched(t) {
            this.onTouched = t;
          }
          setDisabledState(t) {
            ((this.disabled = t), this.cdr.markForCheck());
          }
          onInput(t, e) {
            const i = t.target,
              o = this.sanitize(i.value || "");
            o.length > 1
              ? this.distribute(o, e)
              : ((this.values[e] = o),
                (i.value = o),
                this.emit(),
                o && e < this.length - 1 && this.focusIndex(e + 1));
          }
          onKeydown(t, e) {
            const i = t.key;
            return "Backspace" === i
              ? this.values[e]
                ? ((this.values[e] = ""), this.emit(), void t.preventDefault())
                : void (
                    e > 0 &&
                    ((this.values[e - 1] = ""),
                    this.emit(),
                    this.focusIndex(e - 1),
                    t.preventDefault())
                  )
              : "ArrowLeft" === i && e > 0
                ? (t.preventDefault(), void this.focusIndex(e - 1))
                : "ArrowRight" === i && e < this.length - 1
                  ? (t.preventDefault(), void this.focusIndex(e + 1))
                  : void (
                      "numeric" === this.inputMode &&
                      1 === i.length &&
                      !/^\d$/.test(i) &&
                      !t.metaKey &&
                      !t.ctrlKey &&
                      t.preventDefault()
                    );
          }
          onPaste(t, e) {
            t.preventDefault();
            const i = t.clipboardData ? t.clipboardData.getData("text") : "",
              o = this.sanitize(i);
            !o || this.distribute(o, e);
          }
          focus() {
            this.focusIndex(0);
          }
          onFocus(t) {
            const e = this.getCell(t);
            e && setTimeout(() => e.select(), 0);
          }
          onBlur() {
            this.onTouched();
          }
          distribute(t, e) {
            const i = t.slice(0, this.length - e);
            for (let n = 0; n < i.length; n++) this.values[e + n] = i[n];
            ((this.cells ? this.cells.toArray() : []).forEach((t, e) => {
              t &&
                t.nativeElement &&
                (t.nativeElement.value = this.values[e] || "");
            }),
              this.emit());
            const o = Math.min(e + i.length, this.length - 1);
            (this.focusIndex(o), this.cdr.markForCheck());
          }
          emit() {
            const t = this.values.join("");
            (this.onChange(t),
              this.codeChange.emit(t),
              t.length === this.length &&
                this.values.every((t) => "" !== t) &&
                this.complete.emit(t));
          }
          focusIndex(t) {
            const e = this.getCell(t);
            e && (e.focus(), setTimeout(() => e.select(), 0));
          }
          getCell(t) {
            if (!this.cells) return null;
            const e = this.cells.toArray()[t];
            return e ? e.nativeElement : null;
          }
          sanitize(t) {
            return "numeric" === this.inputMode
              ? (t || "").replace(/\D/g, "")
              : (t || "").trim();
          }
          rebuild() {
            this.slots = Array.from({ length: this.length }, (t, e) => e);
            const t = this.values.join("");
            this.values = Array.from(
              { length: this.length },
              (e, i) => t[i] || "",
            );
          }
          trackByIndex(t) {
            return t;
          }
        }
        return (
          (t.ɵfac = function (e) {
            return new (e || t)(o.Y36(o.sBO));
          }),
          (t.ɵcmp = o.Xpm({
            type: t,
            selectors: [["app-code-input"]],
            viewQuery: function (t, e) {
              if ((1 & t && o.Gf(r, 5), 2 & t)) {
                let t;
                o.iGM((t = o.CRH())) && (e.cells = t);
              }
            },
            inputs: {
              length: "length",
              autoFocus: "autoFocus",
              disabled: "disabled",
              inputMode: "inputMode",
              ariaLabel: "ariaLabel",
            },
            outputs: { complete: "complete", codeChange: "codeChange" },
            features: [
              o._Bn([
                { provide: n.JU, useExisting: (0, o.Gpc)(() => t), multi: !0 },
              ]),
              o.TTD,
            ],
            decls: 2,
            vars: 5,
            consts: [
              ["role", "group", 1, "code-input"],
              [
                "class",
                "code-input__cell",
                "type",
                "tel",
                3,
                "code-input__cell--filled",
                "disabled",
                "value",
                "input",
                "keydown",
                "paste",
                "focus",
                "blur",
                4,
                "ngFor",
                "ngForOf",
                "ngForTrackBy",
              ],
              [
                "type",
                "tel",
                1,
                "code-input__cell",
                3,
                "disabled",
                "value",
                "input",
                "keydown",
                "paste",
                "focus",
                "blur",
              ],
              ["cell", ""],
            ],
            template: function (t, e) {
              (1 & t &&
                (o.TgZ(0, "div", 0), o.YNc(1, a, 2, 8, "input", 1), o.qZA()),
                2 & t &&
                  (o.ekj("code-input--disabled", e.disabled),
                  o.uIk("aria-label", e.ariaLabel),
                  o.xp6(1),
                  o.Q6J("ngForOf", e.slots)("ngForTrackBy", e.trackByIndex)));
            },
            directives: [s.sg],
            styles: [
              "[_nghost-%COMP%]{display:block;width:100%;box-sizing:border-box}.code-input[_ngcontent-%COMP%]{display:flex;justify-content:center;align-items:center;grid-gap:8px;gap:8px;width:100%;max-width:320px;margin:0 auto;box-sizing:border-box}.code-input--disabled[_ngcontent-%COMP%]{opacity:.6;pointer-events:none}.code-input__cell[_ngcontent-%COMP%]{flex:1 1 0;min-width:0;width:100%;max-width:56px;aspect-ratio:1/1;height:auto;padding:0;margin:0;box-sizing:border-box;text-align:center;font-family:inherit;font-size:22px;font-weight:700;line-height:1;color:#1e1946;color:var(--ion-color-dark, #1E1946);background:#ffffff;border:2px solid #E1E5EE;border-radius:12px;caret-color:#6466e9;caret-color:var(--ion-color-primary, #6466E9);transition:border-color .15s ease;-moz-appearance:textfield;appearance:textfield;-webkit-appearance:none}.code-input__cell[_ngcontent-%COMP%]::-webkit-outer-spin-button, .code-input__cell[_ngcontent-%COMP%]::-webkit-inner-spin-button{-webkit-appearance:none;margin:0}.code-input__cell[_ngcontent-%COMP%]:focus{outline:none;border-color:#6466e9;border-color:var(--ion-color-primary, #6466E9)}.code-input__cell--filled[_ngcontent-%COMP%]{border-color:#6466e9;border-color:var(--ion-color-primary, #6466E9)}.code-input__cell[_ngcontent-%COMP%]:disabled{background:#F5F6FA}@media (max-width: 360px){.code-input[_ngcontent-%COMP%]{grid-gap:6px;gap:6px}.code-input__cell[_ngcontent-%COMP%]{font-size:18px;border-radius:10px}}",
            ],
            changeDetection: 0,
          })),
          t
        );
      })();
    },
    89039: function (t, e, i) {
      i.d(e, {
        o: function () {
          return r;
        },
      });
      var o = i(38583),
        n = i(3679),
        s = i(88720);
      let r = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = s.oAB({ type: t })),
          (t.ɵinj = s.cJS({ imports: [[o.ez, n.u5, n.UX]] })),
          t
        );
      })();
    },
    86095: function (t, e, i) {
      (i.r(e),
        i.d(e, {
          StepTwoPageModule: function () {
            return x;
          },
        }));
      var o = i(38583),
        n = i(3679),
        s = i(5469),
        r = i(94490),
        a = i(34481),
        c = i(97582),
        l = i(88720),
        d = i(71155),
        u = i(75489),
        g = i(88270),
        h = i(48129),
        p = i(63997);
      function m(t, e) {
        if ((1 & t && (l.TgZ(0, "span", 28), l._uU(1), l.qZA()), 2 & t)) {
          const t = l.oxw();
          (l.xp6(1), l.hij("(", t.countdown, "s)"));
        }
      }
      function f(t, e) {
        if (1 & t) {
          const t = l.EpF();
          (l.TgZ(0, "ion-fab", 29),
            l.TgZ(1, "ion-fab-button", 30),
            l.NdJ("click", function () {
              return (l.CHM(t), l.oxw().goToSupportChat());
            }),
            l._UZ(2, "img", 31),
            l.qZA(),
            l.qZA());
        }
      }
      const v = [
        {
          path: "",
          component: (() => {
            class t {
              constructor(t, e, i, o, s, r, a, l, d, u) {
                ((this.navCtrl = t),
                  (this.platform = e),
                  (this.formBuilder = i),
                  (this.menuCtrl = o),
                  (this._translate = s),
                  (this._languageService = r),
                  (this.authService = a),
                  (this._utilsService = l),
                  (this._analyticsService = d),
                  (this.route = u),
                  (this.loading = null),
                  (this.isValidatingCode = !1),
                  (this.activeValidationCode = null),
                  (this.lastAutoValidationCode = null),
                  (this.hiddenChat = !1),
                  (this.canResend = !1),
                  (this.countdown = 60),
                  this.route.queryParams.subscribe((t) =>
                    (0, c.mG)(this, void 0, void 0, function* () {
                      this.email = t.email;
                    }),
                  ),
                  (this.codeForm = this.formBuilder.group({
                    code: ["", [n.kI.required, n.kI.pattern(/^\d{6}$/)]],
                  })),
                  this.codeForm.controls.code.valueChanges.subscribe(() => {
                    this.onCodeInput();
                  }),
                  this.startCountdown());
              }
              ionViewDidEnter() {
                (this._analyticsService.logFirebaseEvent(
                  this._analyticsService.CUSTOM_EVENTS
                    .RR_PAGE_VIEW_FORGOT_PASSWORD_2,
                ),
                  this._analyticsService.setFirebaseScreenName(
                    "forgot_password/step-two",
                    "StepTwoPage",
                  ));
              }
              startCountdown() {
                this.canResend = !1;
                const t = setInterval(() => {
                  (this.countdown--,
                    this.countdown <= 0 &&
                      ((this.canResend = !0), clearInterval(t)));
                }, 1e3);
              }
              resendCode() {
                return (0, c.mG)(this, void 0, void 0, function* () {
                  this.canResend &&
                    (yield this._utilsService.showLoading(),
                    this.authService
                      .requestNewPassword(
                        { emailData: { email: this.email } },
                        this._languageService.getLanguage(),
                      )
                      .subscribe(
                        (t) =>
                          (0, c.mG)(this, void 0, void 0, function* () {
                            (this._utilsService.dismissLoading(),
                              yield this._utilsService.showSuccessAlert(
                                this._translate.instant(
                                  "forgot_page.code_resent_success",
                                ),
                              ),
                              this.startCountdown());
                          }),
                        (t) =>
                          (0, c.mG)(this, void 0, void 0, function* () {
                            (this._utilsService.dismissLoading(),
                              t.error && t.error.error_code
                                ? yield this._utilsService.showErrorAlert(
                                    this._translate.instant(
                                      "forgot_page." + t.error.error_code,
                                    ),
                                  )
                                : yield this._utilsService.showErrorAlert(
                                    this._translate.instant(
                                      "forgot_page.err_alert_msg_1",
                                    ) +
                                      this.email +
                                      " </strong>",
                                  ));
                          }),
                      ));
                });
              }
              onLanguageSelection() {
                return this._languageService.languageSelection();
              }
              getLanguageSelected() {
                return this._languageService.getLanguage();
              }
              goBack() {
                this.navCtrl.pop();
              }
              onPaste(t) {
                let e = t.clipboardData
                  .getData("text")
                  .replace(/\D/g, "")
                  .slice(0, 6);
                setTimeout(() => {
                  (this.codeForm.controls.code.setValue(e), this.onCodeInput());
                }, 0);
              }
              onCodeInput() {
                const t = (this.codeForm.controls.code.value || "")
                  .toString()
                  .replace(/\D/g, "")
                  .slice(0, 6);
                (this.codeForm.controls.code.value !== t &&
                  this.codeForm.controls.code.setValue(t, { emitEvent: !1 }),
                  t.length < 6 && (this.lastAutoValidationCode = null),
                  6 === t.length &&
                    !this.isValidatingCode &&
                    this.lastAutoValidationCode !== t &&
                    ((this.lastAutoValidationCode = t), this.validateCode()));
              }
              validateCode() {
                return (0, c.mG)(this, void 0, void 0, function* () {
                  const t = (this.codeForm.controls.code.value || "")
                    .toString()
                    .replace(/\D/g, "")
                    .slice(0, 6);
                  if (
                    (this.codeForm.controls.code.value !== t &&
                      this.codeForm.controls.code.setValue(t, {
                        emitEvent: !1,
                      }),
                    this.isValidatingCode ||
                      6 !== t.length ||
                      this.codeForm.controls.code.invalid)
                  )
                    return;
                  ((this.isValidatingCode = !0),
                    (this.activeValidationCode = t),
                    yield this._utilsService.showLoading());
                  const e = t;
                  this.authService
                    .validatePasswordCode(
                      e,
                      this._languageService.getLanguage(),
                    )
                    .subscribe(
                      (t) => {
                        const i = (this.codeForm.controls.code.value || "")
                          .toString()
                          .replace(/\D/g, "")
                          .slice(0, 6);
                        if (this.activeValidationCode !== e || i !== e)
                          return (
                            this._utilsService.dismissLoading(),
                            (this.isValidatingCode = !1),
                            void (this.activeValidationCode = null)
                          );
                        let o = { email: this.email, token: e };
                        (this._utilsService.dismissLoading(),
                          this.navCtrl.navigateForward(
                            "forgot-password/step-three",
                            { queryParams: o },
                          ),
                          (this.isValidatingCode = !1),
                          (this.activeValidationCode = null));
                      },
                      (t) =>
                        (0, c.mG)(this, void 0, void 0, function* () {
                          const t = (this.codeForm.controls.code.value || "")
                            .toString()
                            .replace(/\D/g, "")
                            .slice(0, 6);
                          (this._utilsService.dismissLoading(),
                            (this.isValidatingCode = !1),
                            this.activeValidationCode === e && t === e
                              ? ((this.activeValidationCode = null),
                                yield this._utilsService.showErrorAlert(
                                  this._translate.instant(
                                    "forgot_page.err_alert_msg_2",
                                  ),
                                ))
                              : (this.activeValidationCode = null));
                        }),
                    );
                });
              }
              goToLoginPage() {
                return (0, c.mG)(this, void 0, void 0, function* () {
                  yield this.navCtrl.navigateRoot("login", {
                    animationDirection: "back",
                  });
                });
              }
              goToSupportChat() {
                this._utilsService.openSupportChat(!1, !0);
              }
            }
            return (
              (t.ɵfac = function (e) {
                return new (e || t)(
                  l.Y36(r.SH),
                  l.Y36(r.t4),
                  l.Y36(n.qu),
                  l.Y36(r._q),
                  l.Y36(s.sK),
                  l.Y36(d.T),
                  l.Y36(u.e),
                  l.Y36(g.F),
                  l.Y36(h.y),
                  l.Y36(a.gz),
                );
              }),
              (t.ɵcmp = l.Xpm({
                type: t,
                selectors: [["app-step-two"]],
                decls: 53,
                vars: 31,
                consts: [
                  ["slot", "start"],
                  [
                    "shape",
                    "round",
                    "fill",
                    "solid",
                    1,
                    "circle-btn",
                    3,
                    "click",
                  ],
                  ["src", "assets/imgs/arrow_back.svg"],
                  ["mode", "ios"],
                  ["slot", "end"],
                  [1, "lang-selector", 3, "click"],
                  [
                    "onError",
                    "this.onError=null;this.src='../../assets/imgs/lang_placeholder.png';",
                    3,
                    "src",
                  ],
                  ["name", "chevron-down-outline"],
                  [1, "ion-padding", "ion-text-center", "auth-content"],
                  [
                    "novalidate",
                    "",
                    1,
                    "custom-form",
                    "auth-form",
                    3,
                    "formGroup",
                    "ngSubmit",
                  ],
                  [1, "step-two-container"],
                  ["id", "login-title-container"],
                  ["size", "12", 1, "ion-text-center"],
                  [1, "login-title", "pageTitle"],
                  ["size", "12"],
                  [1, "step-container"],
                  ["mode", "ios", 1, "ion-text-wrap", "ion-text-left"],
                  [1, "step_desc"],
                  [2, "color", "#6466E9", "font-weight", "600"],
                  [1, "rr-code-input-wrap"],
                  [
                    "formControlName",
                    "code",
                    3,
                    "length",
                    "autoFocus",
                    "complete",
                  ],
                  [1, "ion-margin-top"],
                  [
                    "type",
                    "submit",
                    "expand",
                    "block",
                    1,
                    "rr-btn",
                    "rr-btn--primary",
                    3,
                    "disabled",
                  ],
                  [
                    "size",
                    "12",
                    1,
                    "ion-text-center",
                    "resend-col",
                    2,
                    "margin-top",
                    "2em",
                  ],
                  [
                    "color",
                    "primary",
                    1,
                    "stronger",
                    "resend-link",
                    3,
                    "click",
                  ],
                  ["name", "refresh-outline"],
                  [
                    "style",
                    "margin-left: 0; color: #666; font-size: 16px;",
                    4,
                    "ngIf",
                  ],
                  [
                    "vertical",
                    "bottom",
                    "horizontal",
                    "end",
                    "edge",
                    "",
                    "slot",
                    "fixed",
                    4,
                    "ngIf",
                  ],
                  [2, "margin-left", "0", "color", "#666", "font-size", "16px"],
                  [
                    "vertical",
                    "bottom",
                    "horizontal",
                    "end",
                    "edge",
                    "",
                    "slot",
                    "fixed",
                  ],
                  [1, "chat-fab-button", "collapsed", 3, "click"],
                  ["src", "../../assets/imgs/user_search.svg"],
                ],
                template: function (t, e) {
                  (1 & t &&
                    (l.TgZ(0, "ion-header"),
                    l.TgZ(1, "ion-toolbar"),
                    l.TgZ(2, "ion-buttons", 0),
                    l.TgZ(3, "ion-button", 1),
                    l.NdJ("click", function () {
                      return e.goBack();
                    }),
                    l._UZ(4, "ion-icon", 2),
                    l.qZA(),
                    l.qZA(),
                    l._UZ(5, "ion-title", 3),
                    l.TgZ(6, "ion-buttons", 4),
                    l.TgZ(7, "ion-chip", 5),
                    l.NdJ("click", function () {
                      return e.onLanguageSelection();
                    }),
                    l.TgZ(8, "ion-avatar"),
                    l._UZ(9, "img", 6),
                    l.qZA(),
                    l.TgZ(10, "ion-label"),
                    l._uU(11),
                    l.ALo(12, "uppercase"),
                    l.qZA(),
                    l._UZ(13, "ion-icon", 7),
                    l.qZA(),
                    l.qZA(),
                    l.qZA(),
                    l.qZA(),
                    l.TgZ(14, "ion-content", 8),
                    l.TgZ(15, "form", 9),
                    l.NdJ("ngSubmit", function () {
                      return e.codeForm.controls.code.invalid
                        ? null
                        : e.validateCode();
                    }),
                    l.TgZ(16, "ion-grid", 10),
                    l.TgZ(17, "ion-row", 11),
                    l.TgZ(18, "ion-col", 12),
                    l.TgZ(19, "h2", 13),
                    l.TgZ(20, "strong"),
                    l._uU(21),
                    l.ALo(22, "translate"),
                    l.qZA(),
                    l.qZA(),
                    l.qZA(),
                    l.qZA(),
                    l.TgZ(23, "ion-row"),
                    l.TgZ(24, "ion-col", 14),
                    l.TgZ(25, "div", 15),
                    l.TgZ(26, "ion-badge", 16),
                    l._uU(27),
                    l.ALo(28, "translate"),
                    l.qZA(),
                    l.qZA(),
                    l.TgZ(29, "p", 17),
                    l._uU(30),
                    l.ALo(31, "translate"),
                    l.TgZ(32, "span", 18),
                    l._uU(33),
                    l.qZA(),
                    l._uU(34),
                    l.ALo(35, "translate"),
                    l.qZA(),
                    l.qZA(),
                    l.qZA(),
                    l.TgZ(36, "ion-row"),
                    l.TgZ(37, "ion-col", 14),
                    l.TgZ(38, "div", 19),
                    l.TgZ(39, "app-code-input", 20),
                    l.NdJ("complete", function () {
                      return e.validateCode();
                    }),
                    l.qZA(),
                    l.qZA(),
                    l.qZA(),
                    l.qZA(),
                    l.TgZ(40, "ion-row", 21),
                    l.TgZ(41, "ion-col", 14),
                    l.TgZ(42, "ion-button", 22),
                    l._uU(43),
                    l.ALo(44, "translate"),
                    l.qZA(),
                    l.qZA(),
                    l.qZA(),
                    l.TgZ(45, "ion-row"),
                    l.TgZ(46, "ion-col", 23),
                    l.TgZ(47, "a", 24),
                    l.NdJ("click", function () {
                      return e.resendCode();
                    }),
                    l._UZ(48, "ion-icon", 25),
                    l._uU(49),
                    l.ALo(50, "translate"),
                    l.qZA(),
                    l.YNc(51, m, 2, 1, "span", 26),
                    l.qZA(),
                    l.qZA(),
                    l.qZA(),
                    l.qZA(),
                    l.qZA(),
                    l.YNc(52, f, 3, 0, "ion-fab", 27)),
                    2 & t &&
                      (l.xp6(9),
                      l.Q6J(
                        "src",
                        "assets/imgs/lang_" + e.getLanguageSelected() + ".svg",
                        l.LSH,
                      ),
                      l.xp6(2),
                      l.Oqu(l.lcZ(12, 17, e.getLanguageSelected())),
                      l.xp6(4),
                      l.Q6J("formGroup", e.codeForm),
                      l.xp6(6),
                      l.Oqu(l.lcZ(22, 19, "forgot_page.forgot_password")),
                      l.xp6(6),
                      l.hij(" ", l.lcZ(28, 21, "forgot_page.step_2"), " "),
                      l.xp6(3),
                      l.hij(
                        " ",
                        l.lcZ(31, 23, "forgot_page.step_2_desc_1"),
                        " ",
                      ),
                      l.xp6(3),
                      l.Oqu(e.email),
                      l.xp6(1),
                      l.hij(
                        " ",
                        l.lcZ(35, 25, "forgot_page.step_2_desc_2"),
                        " ",
                      ),
                      l.xp6(5),
                      l.Q6J("length", 6)("autoFocus", !0),
                      l.xp6(3),
                      l.Q6J("disabled", e.codeForm.controls.code.invalid),
                      l.xp6(1),
                      l.hij(" ", l.lcZ(44, 27, "forgot_page.continue"), " "),
                      l.xp6(4),
                      l.ekj("disabled-link", !e.canResend),
                      l.xp6(2),
                      l.hij(" ", l.lcZ(50, 29, "forgot_page.resend_code"), " "),
                      l.xp6(2),
                      l.Q6J("ngIf", !e.canResend),
                      l.xp6(1),
                      l.Q6J("ngIf", !e.hiddenChat)));
                },
                directives: [
                  r.Gu,
                  r.sr,
                  r.Sm,
                  r.YG,
                  r.gu,
                  r.wd,
                  r.hM,
                  r.BJ,
                  r.Q$,
                  r.W2,
                  n._Y,
                  n.JL,
                  n.sg,
                  r.jY,
                  r.Nd,
                  r.wI,
                  r.yp,
                  p.O,
                  n.JJ,
                  n.u,
                  o.O5,
                  r.IJ,
                  r.W4,
                ],
                pipes: [o.gd, s.X$],
                styles: [
                  "ion-content.auth-content[_ngcontent-%COMP%]{--offset-top: 0px !important}ion-content.auth-content[_ngcontent-%COMP%]::part(scroll){min-height:calc(100dvh - 70px);display:flex;flex-direction:column;justify-content:flex-start;padding-top:clamp(10px,6vh,56px)}.auth-form[_ngcontent-%COMP%]{width:100%}.auth-form[_ngcontent-%COMP%]   ion-grid[_ngcontent-%COMP%]{width:100%;margin:0}@media (max-height: 760px){ion-content.auth-content[_ngcontent-%COMP%]::part(scroll){min-height:auto;justify-content:flex-start;padding-top:12px}}.login-title[_ngcontent-%COMP%]{color:#1e1946;font-weight:700;font-size:28px;margin-bottom:0;margin-top:0!important}#login-title-container[_ngcontent-%COMP%]{display:block;margin-bottom:.8em!important}.step-container[_ngcontent-%COMP%]{width:100%;text-align:center;margin-top:0}.step-container[_ngcontent-%COMP%]   ion-badge[_ngcontent-%COMP%]{background-color:#dce2eb;color:#1e1946;font-size:16px;padding:5px 13px;border-radius:14px}.step_desc[_ngcontent-%COMP%]{margin-top:1em;margin-bottom:1.4em;color:#455876}p.text-error[_ngcontent-%COMP%]{margin-bottom:0}.disabled-link[_ngcontent-%COMP%]{pointer-events:none;opacity:.5;cursor:default}.resend-link[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:6px;gap:6px;font-weight:bold}.resend-col[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:center;grid-gap:6px;gap:6px}.rr-code-input-wrap[_ngcontent-%COMP%]{padding:0 4px;margin-top:4px}",
                ],
              })),
              t
            );
          })(),
        },
      ];
      let _ = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = l.oAB({ type: t })),
          (t.ɵinj = l.cJS({ imports: [[a.Bz.forChild(v)], a.Bz] })),
          t
        );
      })();
      var b = i(89039);
      let x = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = l.oAB({ type: t })),
          (t.ɵinj = l.cJS({
            imports: [[o.ez, n.u5, n.UX, s.aw, r.Pc, _, b.o]],
          })),
          t
        );
      })();
    },
  },
]);
