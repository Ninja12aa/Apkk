"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [8894],
  {
    63997: function (e, t, n) {
      n.d(t, {
        O: function () {
          return s;
        },
      });
      var o = n(88720),
        i = n(3679),
        r = n(38583);
      const a = ["cell"];
      function l(e, t) {
        if (1 & e) {
          const e = o.EpF();
          (o.TgZ(0, "input", 2, 3),
            o.NdJ("input", function (t) {
              const n = o.CHM(e).$implicit;
              return o.oxw().onInput(t, n);
            })("keydown", function (t) {
              const n = o.CHM(e).$implicit;
              return o.oxw().onKeydown(t, n);
            })("paste", function (t) {
              const n = o.CHM(e).$implicit;
              return o.oxw().onPaste(t, n);
            })("focus", function () {
              const t = o.CHM(e).$implicit;
              return o.oxw().onFocus(t);
            })("blur", function () {
              return (o.CHM(e), o.oxw().onBlur());
            }),
            o.qZA());
        }
        if (2 & e) {
          const e = t.$implicit,
            n = o.oxw();
          (o.ekj("code-input__cell--filled", !!n.values[e]),
            o.Q6J("disabled", n.disabled)("value", n.values[e]),
            o.uIk("inputmode", n.inputMode)(
              "autocomplete",
              0 === e ? "one-time-code" : "off",
            )("aria-label", n.ariaLabel + " " + (e + 1))(
              "maxlength",
              0 === e ? n.length : 1,
            ));
        }
      }
      let s = (() => {
        class e {
          constructor(e) {
            ((this.cdr = e),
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
          ngOnChanges(e) {
            e.length && this.rebuild();
          }
          ngAfterViewInit() {
            this.autoFocus &&
              !this.disabled &&
              setTimeout(() => this.focusIndex(0), 200);
          }
          writeValue(e) {
            const t = this.sanitize(e || "");
            ((this.values = Array.from(
              { length: this.length },
              (e, n) => t[n] || "",
            )),
              this.cdr.markForCheck());
          }
          registerOnChange(e) {
            this.onChange = e;
          }
          registerOnTouched(e) {
            this.onTouched = e;
          }
          setDisabledState(e) {
            ((this.disabled = e), this.cdr.markForCheck());
          }
          onInput(e, t) {
            const n = e.target,
              o = this.sanitize(n.value || "");
            o.length > 1
              ? this.distribute(o, t)
              : ((this.values[t] = o),
                (n.value = o),
                this.emit(),
                o && t < this.length - 1 && this.focusIndex(t + 1));
          }
          onKeydown(e, t) {
            const n = e.key;
            return "Backspace" === n
              ? this.values[t]
                ? ((this.values[t] = ""), this.emit(), void e.preventDefault())
                : void (
                    t > 0 &&
                    ((this.values[t - 1] = ""),
                    this.emit(),
                    this.focusIndex(t - 1),
                    e.preventDefault())
                  )
              : "ArrowLeft" === n && t > 0
                ? (e.preventDefault(), void this.focusIndex(t - 1))
                : "ArrowRight" === n && t < this.length - 1
                  ? (e.preventDefault(), void this.focusIndex(t + 1))
                  : void (
                      "numeric" === this.inputMode &&
                      1 === n.length &&
                      !/^\d$/.test(n) &&
                      !e.metaKey &&
                      !e.ctrlKey &&
                      e.preventDefault()
                    );
          }
          onPaste(e, t) {
            e.preventDefault();
            const n = e.clipboardData ? e.clipboardData.getData("text") : "",
              o = this.sanitize(n);
            !o || this.distribute(o, t);
          }
          focus() {
            this.focusIndex(0);
          }
          onFocus(e) {
            const t = this.getCell(e);
            t && setTimeout(() => t.select(), 0);
          }
          onBlur() {
            this.onTouched();
          }
          distribute(e, t) {
            const n = e.slice(0, this.length - t);
            for (let i = 0; i < n.length; i++) this.values[t + i] = n[i];
            ((this.cells ? this.cells.toArray() : []).forEach((e, t) => {
              e &&
                e.nativeElement &&
                (e.nativeElement.value = this.values[t] || "");
            }),
              this.emit());
            const o = Math.min(t + n.length, this.length - 1);
            (this.focusIndex(o), this.cdr.markForCheck());
          }
          emit() {
            const e = this.values.join("");
            (this.onChange(e),
              this.codeChange.emit(e),
              e.length === this.length &&
                this.values.every((e) => "" !== e) &&
                this.complete.emit(e));
          }
          focusIndex(e) {
            const t = this.getCell(e);
            t && (t.focus(), setTimeout(() => t.select(), 0));
          }
          getCell(e) {
            if (!this.cells) return null;
            const t = this.cells.toArray()[e];
            return t ? t.nativeElement : null;
          }
          sanitize(e) {
            return "numeric" === this.inputMode
              ? (e || "").replace(/\D/g, "")
              : (e || "").trim();
          }
          rebuild() {
            this.slots = Array.from({ length: this.length }, (e, t) => t);
            const e = this.values.join("");
            this.values = Array.from(
              { length: this.length },
              (t, n) => e[n] || "",
            );
          }
          trackByIndex(e) {
            return e;
          }
        }
        return (
          (e.ɵfac = function (t) {
            return new (t || e)(o.Y36(o.sBO));
          }),
          (e.ɵcmp = o.Xpm({
            type: e,
            selectors: [["app-code-input"]],
            viewQuery: function (e, t) {
              if ((1 & e && o.Gf(a, 5), 2 & e)) {
                let e;
                o.iGM((e = o.CRH())) && (t.cells = e);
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
                { provide: i.JU, useExisting: (0, o.Gpc)(() => e), multi: !0 },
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
            template: function (e, t) {
              (1 & e &&
                (o.TgZ(0, "div", 0), o.YNc(1, l, 2, 8, "input", 1), o.qZA()),
                2 & e &&
                  (o.ekj("code-input--disabled", t.disabled),
                  o.uIk("aria-label", t.ariaLabel),
                  o.xp6(1),
                  o.Q6J("ngForOf", t.slots)("ngForTrackBy", t.trackByIndex)));
            },
            directives: [r.sg],
            styles: [
              "[_nghost-%COMP%]{display:block;width:100%;box-sizing:border-box}.code-input[_ngcontent-%COMP%]{display:flex;justify-content:center;align-items:center;grid-gap:8px;gap:8px;width:100%;max-width:320px;margin:0 auto;box-sizing:border-box}.code-input--disabled[_ngcontent-%COMP%]{opacity:.6;pointer-events:none}.code-input__cell[_ngcontent-%COMP%]{flex:1 1 0;min-width:0;width:100%;max-width:56px;aspect-ratio:1/1;height:auto;padding:0;margin:0;box-sizing:border-box;text-align:center;font-family:inherit;font-size:22px;font-weight:700;line-height:1;color:#1e1946;color:var(--ion-color-dark, #1E1946);background:#ffffff;border:2px solid #E1E5EE;border-radius:12px;caret-color:#6466e9;caret-color:var(--ion-color-primary, #6466E9);transition:border-color .15s ease;-moz-appearance:textfield;appearance:textfield;-webkit-appearance:none}.code-input__cell[_ngcontent-%COMP%]::-webkit-outer-spin-button, .code-input__cell[_ngcontent-%COMP%]::-webkit-inner-spin-button{-webkit-appearance:none;margin:0}.code-input__cell[_ngcontent-%COMP%]:focus{outline:none;border-color:#6466e9;border-color:var(--ion-color-primary, #6466E9)}.code-input__cell--filled[_ngcontent-%COMP%]{border-color:#6466e9;border-color:var(--ion-color-primary, #6466E9)}.code-input__cell[_ngcontent-%COMP%]:disabled{background:#F5F6FA}@media (max-width: 360px){.code-input[_ngcontent-%COMP%]{grid-gap:6px;gap:6px}.code-input__cell[_ngcontent-%COMP%]{font-size:18px;border-radius:10px}}",
            ],
            changeDetection: 0,
          })),
          e
        );
      })();
    },
    89039: function (e, t, n) {
      n.d(t, {
        o: function () {
          return a;
        },
      });
      var o = n(38583),
        i = n(3679),
        r = n(88720);
      let a = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = r.oAB({ type: e })),
          (e.ɵinj = r.cJS({ imports: [[o.ez, i.u5, i.UX]] })),
          e
        );
      })();
    },
    98894: function (e, t, n) {
      (n.r(t),
        n.d(t, {
          ValidatePhoneNumberPageModule: function () {
            return m;
          },
        }));
      var o = n(38583),
        i = n(3679),
        r = n(5469),
        a = n(94490),
        l = n(34481),
        s = n(19115),
        c = n(88720);
      const d = [{ path: "", component: s.l }];
      let h = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = c.oAB({ type: e })),
          (e.ɵinj = c.cJS({ imports: [[l.Bz.forChild(d)], l.Bz] })),
          e
        );
      })();
      var u = n(80680),
        p = n(89039);
      let m = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = c.oAB({ type: e })),
          (e.ɵinj = c.cJS({
            imports: [[o.ez, i.u5, i.UX, r.aw, a.Pc, h, u.J7, p.o]],
          })),
          e
        );
      })();
    },
    19115: function (e, t, n) {
      n.d(t, {
        l: function () {
          return O;
        },
      });
      var o = n(97582),
        i = n(87730),
        r = n(3679),
        a = n(80680),
        l = n(43649),
        s = n(88720),
        c = n(94490),
        d = n(5469),
        h = n(88270),
        u = n(49736),
        p = n(48129),
        m = n(38583),
        g = n(63997);
      const f = ["verificationCodeInput"];
      function _(e, t) {
        if (1 & e) {
          const e = s.EpF();
          (s.TgZ(0, "button", 29),
            s.NdJ("click", function () {
              return (s.CHM(e), s.oxw().dismiss());
            }),
            s._UZ(1, "ion-icon", 30),
            s.qZA());
        }
      }
      function v(e, t) {
        (1 & e &&
          (s.TgZ(0, "span", 31),
          s._UZ(1, "ion-icon", 32),
          s._uU(2),
          s.ALo(3, "translate"),
          s.qZA()),
          2 & e &&
            (s.xp6(2),
            s.hij(
              " ",
              s.lcZ(
                3,
                1,
                "validate_phone_number_modal.enter_valid_phone_number",
              ),
              " ",
            )));
      }
      function b(e, t) {
        if ((1 & e && (s.TgZ(0, "span", 33), s._uU(1), s.qZA()), 2 & e)) {
          const e = s.oxw();
          (s.xp6(1), s.hij("(", e.countdown, "s)"));
        }
      }
      function x(e, t) {
        if (1 & e) {
          const e = s.EpF();
          (s.TgZ(0, "ion-button", 35),
            s.NdJ("click", function () {
              return (s.CHM(e), s.oxw(2).updatePhoneNumber());
            }),
            s._uU(1),
            s.ALo(2, "translate"),
            s.qZA());
        }
        if (2 & e) {
          const e = s.oxw(2);
          (s.Q6J(
            "disabled",
            !e.validatePhoneNumberForm.valid || !e.isPhoneNumberValid(),
          ),
            s.xp6(1),
            s.hij(
              " ",
              s.lcZ(2, 2, "validate_phone_number_modal.continue"),
              " ",
            ));
        }
      }
      function C(e, t) {
        if (
          (1 & e &&
            (s.TgZ(0, "div"), s.YNc(1, x, 3, 4, "ion-button", 34), s.qZA()),
          2 & e)
        ) {
          const e = s.oxw();
          (s.xp6(1),
            s.Q6J(
              "ngIf",
              e.validatePhoneNumberData.canSkipVerification ||
                e.showValidatePhoneNumberCodeForm,
            ));
        }
      }
      function P(e, t) {
        if (1 & e) {
          const e = s.EpF();
          (s.TgZ(0, "div"),
            s.TgZ(1, "ion-button", 36),
            s.NdJ("click", function () {
              return (s.CHM(e), s.oxw().validateCode());
            }),
            s._uU(2),
            s.ALo(3, "translate"),
            s.qZA(),
            s.qZA());
        }
        if (2 & e) {
          const e = s.oxw();
          (s.xp6(1),
            s.Q6J("disabled", !e.validatePhoneNumberCodeForm.valid),
            s.xp6(1),
            s.hij(
              " ",
              s.lcZ(3, 2, "validate_phone_number_modal.continue"),
              " ",
            ));
        }
      }
      const w = function (e) {
        return [e];
      };
      let O = (() => {
        class e {
          constructor(e, t, n, o, i, s, c, d) {
            ((this.modalCtrl = e),
              (this.formBuilder = t),
              (this.platform = n),
              (this._translate = o),
              (this._utilsService = i),
              (this._callService = s),
              (this._analyticsService = c),
              (this.cdr = d),
              (this.showValidatePhoneNumberForm = !0),
              (this.showValidatePhoneNumberCodeForm = !1),
              (this.animateStep2 = !1),
              (this.onBackButtonEvent = null),
              (this.canResend = !1),
              (this.countdown = 30),
              (this.countdownInterval = null),
              (this.intlTelInputOptions = {
                searchCountryField: a.wX,
                phoneNumberFormat: a.M9,
                selectedCountryISO: a.HT.UnitedStates,
                preferredCountries: [a.HT.UnitedStates],
              }),
              (this.phoneNumberUtil = l.PhoneNumberUtil.getInstance()),
              (this.validatePhoneNumberForm = this.formBuilder.group({
                phone: ["", [r.kI.required]],
              })),
              (this.validatePhoneNumberCodeForm = this.formBuilder.group({
                verification_code: [
                  "",
                  [r.kI.required, r.kI.pattern(/^\d{4}$/)],
                ],
              })),
              this.platform.ready().then(() => {
                this.onBackButtonEvent =
                  this.platform.backButton.subscribeWithPriority(101, (e) => {
                    this.showValidatePhoneNumberCodeForm
                      ? this.resentCode()
                      : this.dismiss(!0);
                  });
              }));
          }
          ngOnInit() {
            ((this.validatePhoneNumberData = this.data),
              (this.intlTelInputOptions.selectedCountryISO =
                this.data.countryCode.toLowerCase()),
              this.data.countryCode.toLowerCase() !== a.HT.UnitedStates &&
                this.intlTelInputOptions.preferredCountries.push(
                  this.data.countryCode.toLowerCase(),
                ));
          }
          ionViewDidEnter() {
            this._analyticsService.logFirebaseEvent(
              this._analyticsService.CUSTOM_EVENTS
                .RR_VALIDATE_PHONE_NUMBER_MODAL_OPEN,
            );
          }
          ngOnDestroy() {
            (this.onBackButtonEvent.unsubscribe(),
              this.countdownInterval &&
                (clearInterval(this.countdownInterval),
                (this.countdownInterval = null)));
          }
          updatePhoneNumber() {
            return (0, o.mG)(this, void 0, void 0, function* () {
              yield this._utilsService.showLoading();
              const e = {
                data: {
                  phone_code:
                    this.validatePhoneNumberForm.controls.phone.value.dialCode.replace(
                      /^\D+/g,
                      "",
                    ),
                  phone_number:
                    this.validatePhoneNumberForm.controls.phone.value.e164Number.replace(
                      /^\D+/g,
                      "",
                    ),
                  country:
                    this.validatePhoneNumberForm.controls.phone.value.countryCode.toLowerCase(),
                  skip_duplicate_validation: !0,
                },
              };
              this._callService.updatePhoneNumber(e).subscribe(
                (e) =>
                  (0, o.mG)(this, void 0, void 0, function* () {
                    if ((this._utilsService.dismissLoading(), "ok" == e.status))
                      ((this.showValidatePhoneNumberForm = !1),
                        (this.showValidatePhoneNumberCodeForm = !0),
                        (this.animateStep2 = !1),
                        setTimeout(() => {
                          ((this.animateStep2 = !0), this.cdr.markForCheck());
                        }),
                        this.startCountdown(),
                        this.focusVerificationInput());
                    else {
                      const t = {
                        verification_limit_daily: "verification_limit_daily",
                        verification_limit_hour: "verification_limit_hour",
                        verification_limit_week: "verification_limit_hour",
                        verification_limit_month: "verification_limit_hour",
                        verification_limit_year: "verification_limit_hour",
                        verification_blacklisted_temporary:
                          "verification_limit_hour",
                      };
                      if (t[e.error_code])
                        yield this._utilsService.showErrorAlert(
                          this._translate.instant(
                            "validate_phone_number_modal." + t[e.error_code],
                          ),
                          "ERROR",
                          !0,
                        );
                      else {
                        const t =
                          e.form_errors && e.form_errors.phone_number
                            ? e.form_errors.phone_number
                            : this._translate.instant(
                                "validate_phone_number_modal.err_msg_1",
                              );
                        yield this._utilsService.showErrorAlert(t);
                      }
                    }
                    this.cdr.markForCheck();
                  }),
                (e) =>
                  (0, o.mG)(this, void 0, void 0, function* () {
                    (this._utilsService.dismissLoading(),
                      yield this._utilsService.showErrorAlert(
                        this._utilsService.messages.GENERAL_ERROR,
                      ));
                  }),
              );
            });
          }
          startCountdown() {
            ((this.canResend = !1),
              (this.countdown = 30),
              this.countdownInterval && clearInterval(this.countdownInterval),
              (this.countdownInterval = setInterval(() => {
                (this.countdown--,
                  this.countdown <= 0 &&
                    ((this.canResend = !0),
                    clearInterval(this.countdownInterval),
                    (this.countdownInterval = null)),
                  this.cdr.markForCheck());
              }, 1e3)));
          }
          focusVerificationInput() {
            setTimeout(
              () =>
                (0, o.mG)(this, void 0, void 0, function* () {
                  if (this.verificationCodeInput) {
                    this.verificationCodeInput.focus();
                    try {
                      yield i.N1.show();
                    } catch (e) {}
                  }
                }),
              300,
            );
          }
          resendCode() {
            !this.canResend ||
              ((this.showValidatePhoneNumberCodeForm = !1),
              (this.showValidatePhoneNumberForm = !0),
              (this.animateStep2 = !1),
              this.countdownInterval &&
                (clearInterval(this.countdownInterval),
                (this.countdownInterval = null)),
              (this.canResend = !1),
              (this.countdown = 30),
              this.validatePhoneNumberCodeForm.controls.verification_code.setValue(
                "",
              ),
              this.validatePhoneNumberCodeForm.controls.verification_code.reset());
          }
          validateCode() {
            return (0, o.mG)(this, void 0, void 0, function* () {
              yield this._utilsService.showLoading();
              const e = {
                  data: {
                    phone_code:
                      this.validatePhoneNumberForm.controls.phone.value.dialCode.replace(
                        /^\D+/g,
                        "",
                      ),
                    phone_number:
                      this.validatePhoneNumberForm.controls.phone.value.e164Number.replace(
                        /^\D+/g,
                        "",
                      ),
                    country:
                      this.validatePhoneNumberForm.controls.phone.value.countryCode.toLowerCase(),
                    verification_code:
                      this.validatePhoneNumberCodeForm.controls
                        .verification_code.value,
                    skip_duplicate_validation: !0,
                  },
                },
                t = this._translate.instant(
                  "validate_phone_number_modal.err_msg_2",
                );
              this._callService.validateCode(e).subscribe(
                (n) =>
                  (0, o.mG)(this, void 0, void 0, function* () {
                    (this._utilsService.dismissLoading(),
                      "ok" == n.status
                        ? (this._analyticsService.logFacebookEvent(
                            this._analyticsService.FACEBOOK_EVENTS
                              .UPDATE_USER_PROFILE,
                            { field_updated: "phone_number" },
                          ),
                          this._callService.onValidatePhoneNumberSuccess.emit({
                            userPhoneNumber: e.data.phone_number,
                          }),
                          yield this.dismiss())
                        : yield this._utilsService.showErrorAlert(t),
                      this.cdr.markForCheck());
                  }),
                (e) =>
                  (0, o.mG)(this, void 0, void 0, function* () {
                    (this._utilsService.dismissLoading(),
                      yield this._utilsService.showErrorAlert(t));
                  }),
              );
            });
          }
          resentCode() {
            ((this.showValidatePhoneNumberForm = !0),
              (this.showValidatePhoneNumberCodeForm = !1),
              this.countdownInterval &&
                (clearInterval(this.countdownInterval),
                (this.countdownInterval = null)),
              (this.canResend = !1),
              (this.countdown = 30),
              this.validatePhoneNumberForm.controls.phone.setValue(""),
              this.validatePhoneNumberForm.controls.phone.reset(),
              this.validatePhoneNumberCodeForm.controls.verification_code.setValue(
                "",
              ),
              this.validatePhoneNumberCodeForm.controls.verification_code.reset());
          }
          dismiss(e = !0) {
            return (0, o.mG)(this, void 0, void 0, function* () {
              (e && this._callService.onValidatePhoneNumberClose.emit({}),
                yield this.modalCtrl.dismiss());
            });
          }
          isPhoneNumberValid() {
            const e = this.validatePhoneNumberForm.controls.phone.value;
            if (!e || !e.countryCode || !e.e164Number) return !1;
            const t = this.phoneNumberUtil.parse(e.e164Number, e.countryCode);
            return this.phoneNumberUtil.isValidNumberForRegion(
              t,
              e.countryCode,
            );
          }
          getFormattedNumber() {
            const e = this.validatePhoneNumberForm.controls.phone.value;
            return e && e.e164Number ? e.e164Number.replace(/^\D+/g, "") : "";
          }
          goToSupportChat() {
            this._utilsService.openSupportChat();
          }
        }
        return (
          (e.ɵfac = function (t) {
            return new (t || e)(
              s.Y36(c.IN),
              s.Y36(r.qu),
              s.Y36(c.t4),
              s.Y36(d.sK),
              s.Y36(h.F),
              s.Y36(u.M),
              s.Y36(p.y),
              s.Y36(s.sBO),
            );
          }),
          (e.ɵcmp = s.Xpm({
            type: e,
            selectors: [["ng-component"]],
            viewQuery: function (e, t) {
              if ((1 & e && s.Gf(f, 5), 2 & e)) {
                let e;
                s.iGM((e = s.CRH())) && (t.verificationCodeInput = e.first);
              }
            },
            inputs: { data: "data" },
            decls: 53,
            vars: 57,
            consts: [
              ["fullscreen", ""],
              [1, "validate-phone-sheet", "modal-sheet-small"],
              ["aria-hidden", "true", 1, "sheet-handle"],
              [
                "type",
                "button",
                "class",
                "vpf-close",
                "aria-label",
                "Close",
                3,
                "click",
                4,
                "ngIf",
              ],
              [1, "vpf-header"],
              ["name", "call-outline", "aria-hidden", "true"],
              [1, "vpf-scroll"],
              [
                "id",
                "validatePhoneNumberForm",
                "novalidate",
                "",
                1,
                "vpf-form",
                3,
                "formGroup",
                "hidden",
              ],
              [1, "rr-form-body"],
              [1, "vpf-step-badge"],
              [1, "rr-form-label-row"],
              [1, "rr-form-label"],
              [1, "rr-form-input"],
              [1, "custom-ngx-intl-tel-input"],
              [1, "wrapper"],
              [
                "name",
                "phone",
                "formControlName",
                "phone",
                3,
                "cssClass",
                "searchCountryPlaceholder",
                "separateDialCode",
                "enableAutoCountrySelect",
                "enablePlaceholder",
                "searchCountryFlag",
                "selectFirstCountry",
                "phoneValidation",
                "maxLength",
                "numberFormat",
                "selectedCountryISO",
                "searchCountryField",
                "preferredCountries",
              ],
              ["class", "text-error color-danger", 4, "ngIf"],
              ["novalidate", "", 1, "vpf-form", 3, "formGroup", "hidden"],
              [1, "vpf-intro"],
              [1, "rr-form-label-row", "rr-form-label-row--center"],
              [1, "rr-form-input", "rr-code-input-wrap"],
              [
                "formControlName",
                "verification_code",
                3,
                "length",
                "autoFocus",
                "complete",
              ],
              ["verificationCodeInput", ""],
              [1, "resend-col"],
              [1, "stronger", "resend-link", 3, "click"],
              ["name", "refresh-outline"],
              ["class", "resend-countdown", 4, "ngIf"],
              [1, "modal-sheet-footer"],
              [4, "ngIf"],
              [
                "type",
                "button",
                "aria-label",
                "Close",
                1,
                "vpf-close",
                3,
                "click",
              ],
              ["name", "close-outline"],
              [1, "text-error", "color-danger"],
              ["name", "close-circle"],
              [1, "resend-countdown"],
              [
                "class",
                "rr-btn rr-btn--primary",
                3,
                "disabled",
                "click",
                4,
                "ngIf",
              ],
              [1, "rr-btn", "rr-btn--primary", 3, "disabled", "click"],
              [
                1,
                "rr-btn",
                "rr-btn--primary",
                "custom-btn-separator",
                3,
                "disabled",
                "click",
              ],
            ],
            template: function (e, t) {
              (1 & e &&
                (s.TgZ(0, "ion-content", 0),
                s.TgZ(1, "div", 1),
                s._UZ(2, "div", 2),
                s.YNc(3, _, 2, 0, "button", 3),
                s.TgZ(4, "div", 4),
                s._UZ(5, "ion-icon", 5),
                s.TgZ(6, "h3"),
                s._uU(7),
                s.ALo(8, "translate"),
                s.qZA(),
                s.qZA(),
                s.TgZ(9, "div", 6),
                s.TgZ(10, "form", 7),
                s.TgZ(11, "div", 8),
                s.TgZ(12, "span", 9),
                s._uU(13),
                s.ALo(14, "translate"),
                s.qZA(),
                s.TgZ(15, "div", 10),
                s.TgZ(16, "label", 11),
                s._uU(17),
                s.ALo(18, "translate"),
                s.qZA(),
                s.qZA(),
                s.TgZ(19, "div", 12),
                s.TgZ(20, "div", 13),
                s.TgZ(21, "div", 14),
                s._UZ(22, "ngx-intl-tel-input", 15),
                s.ALo(23, "translate"),
                s.qZA(),
                s.qZA(),
                s.qZA(),
                s.YNc(24, v, 4, 3, "span", 16),
                s.qZA(),
                s.qZA(),
                s.TgZ(25, "form", 17),
                s.TgZ(26, "div", 8),
                s.TgZ(27, "span", 9),
                s._uU(28),
                s.ALo(29, "translate"),
                s.qZA(),
                s.TgZ(30, "p", 18),
                s._uU(31),
                s.ALo(32, "translate"),
                s.TgZ(33, "strong"),
                s._uU(34),
                s.qZA(),
                s._uU(35),
                s.ALo(36, "translate"),
                s.qZA(),
                s.TgZ(37, "div", 19),
                s.TgZ(38, "label", 11),
                s._uU(39),
                s.ALo(40, "translate"),
                s.qZA(),
                s.qZA(),
                s.TgZ(41, "div", 20),
                s.TgZ(42, "app-code-input", 21, 22),
                s.NdJ("complete", function () {
                  return t.validateCode();
                }),
                s.qZA(),
                s.qZA(),
                s.TgZ(44, "div", 23),
                s.TgZ(45, "a", 24),
                s.NdJ("click", function () {
                  return t.resendCode();
                }),
                s._UZ(46, "ion-icon", 25),
                s._uU(47),
                s.ALo(48, "translate"),
                s.qZA(),
                s.YNc(49, b, 2, 1, "span", 26),
                s.qZA(),
                s.qZA(),
                s.qZA(),
                s.qZA(),
                s.qZA(),
                s.qZA(),
                s.TgZ(50, "ion-footer", 27),
                s.YNc(51, C, 2, 1, "div", 28),
                s.YNc(52, P, 4, 4, "div", 28),
                s.qZA()),
                2 & e &&
                  (s.xp6(3),
                  s.Q6J(
                    "ngIf",
                    (null == t.validatePhoneNumberData
                      ? null
                      : t.validatePhoneNumberData.canSkipVerification) ||
                      t.showValidatePhoneNumberCodeForm,
                  ),
                  s.xp6(4),
                  s.Oqu(
                    s.lcZ(8, 37, "validate_phone_number_modal.phone_number"),
                  ),
                  s.xp6(3),
                  s.Q6J("formGroup", t.validatePhoneNumberForm)(
                    "hidden",
                    !t.showValidatePhoneNumberForm,
                  ),
                  s.xp6(3),
                  s.hij(
                    "",
                    s.lcZ(14, 39, "validate_phone_number_modal.step"),
                    " 1/2",
                  ),
                  s.xp6(4),
                  s.hij(
                    " ",
                    s.lcZ(
                      18,
                      41,
                      "validate_phone_number_modal.write_phone_number",
                    ),
                    " ",
                  ),
                  s.xp6(5),
                  s.Q6J(
                    "cssClass",
                    "custom phoneNumber tel-input validatePhone",
                  )(
                    "searchCountryPlaceholder",
                    s.lcZ(23, 43, "validate_phone_number_modal.search_country"),
                  )("separateDialCode", !0)("enableAutoCountrySelect", !0)(
                    "enablePlaceholder",
                    !1,
                  )("searchCountryFlag", !0)("selectFirstCountry", !0)(
                    "phoneValidation",
                    !0,
                  )("maxLength", 20)(
                    "numberFormat",
                    t.intlTelInputOptions.phoneNumberFormat.International,
                  )(
                    "selectedCountryISO",
                    t.intlTelInputOptions.selectedCountryISO,
                  )(
                    "searchCountryField",
                    s.VKq(55, w, t.intlTelInputOptions.searchCountryField.All),
                  )(
                    "preferredCountries",
                    t.intlTelInputOptions.preferredCountries,
                  ),
                  s.xp6(2),
                  s.Q6J(
                    "ngIf",
                    t.validatePhoneNumberForm.controls.phone.touched &&
                      (!t.validatePhoneNumberForm.controls.phone.valid ||
                        !t.isPhoneNumberValid()),
                  ),
                  s.xp6(1),
                  s.Q6J("formGroup", t.validatePhoneNumberCodeForm)(
                    "hidden",
                    !t.showValidatePhoneNumberCodeForm,
                  ),
                  s.xp6(1),
                  s.ekj("vpf-animate-in", t.animateStep2),
                  s.xp6(2),
                  s.hij(
                    "",
                    s.lcZ(29, 45, "validate_phone_number_modal.step"),
                    " 2/2",
                  ),
                  s.xp6(3),
                  s.hij(
                    " ",
                    s.lcZ(
                      32,
                      47,
                      "validate_phone_number_modal.send_sms_desc_1",
                    ),
                    " ",
                  ),
                  s.xp6(3),
                  s.hij("+", t.getFormattedNumber(), ""),
                  s.xp6(1),
                  s.hij(
                    " ",
                    s.lcZ(
                      36,
                      49,
                      "validate_phone_number_modal.send_sms_desc_2",
                    ),
                    " ",
                  ),
                  s.xp6(4),
                  s.hij(
                    " ",
                    s.lcZ(
                      40,
                      51,
                      "validate_phone_number_modal.write_code_here",
                    ),
                    " ",
                  ),
                  s.xp6(3),
                  s.Q6J("length", 4)(
                    "autoFocus",
                    t.showValidatePhoneNumberCodeForm,
                  ),
                  s.xp6(3),
                  s.ekj("disabled-link", !t.canResend),
                  s.xp6(2),
                  s.hij(
                    " ",
                    s.lcZ(48, 53, "validate_phone_number_modal.send_new_code"),
                    " ",
                  ),
                  s.xp6(2),
                  s.Q6J("ngIf", !t.canResend),
                  s.xp6(2),
                  s.Q6J("ngIf", t.showValidatePhoneNumberForm),
                  s.xp6(1),
                  s.Q6J("ngIf", t.showValidatePhoneNumberCodeForm)));
            },
            directives: [
              c.W2,
              m.O5,
              c.gu,
              r._Y,
              r.JL,
              r.sg,
              a.FV,
              r.JJ,
              r.u,
              a.mh,
              g.O,
              c.fr,
              c.YG,
            ],
            pipes: [d.X$],
            styles: [
              '@charset "UTF-8";.modal-sheet-small[_ngcontent-%COMP%], .validate-phone-sheet[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-small);height:var(--modal-height-small)}.modal-sheet-small[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .validate-phone-sheet[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .validate-phone-sheet[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .validate-phone-sheet[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .vpf-scroll[_ngcontent-%COMP%], .validate-phone-sheet[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%], .validate-phone-sheet[_ngcontent-%COMP%]   .vpf-scroll[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-small[_ngcontent-%COMP%], .validate-phone-sheet[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-medium[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-medium);height:var(--modal-height-medium)}.modal-sheet-medium[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .vpf-scroll[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-medium[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-large[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-large);height:var(--modal-height-large)}.modal-sheet-large[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .vpf-scroll[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-large[_ngcontent-%COMP%]{padding:10px 18px 0}}.sheet-handle[_ngcontent-%COMP%]{width:44px;height:5px;border-radius:9999px;background:#e3e6ef;margin:4px auto 12px;flex-shrink:0;z-index:3}.acf-close[_ngcontent-%COMP%]{position:absolute;right:12px;top:12px;width:30px;height:30px;border-radius:999px;border:0;background:#f3f4f8;box-shadow:0 2px 6px #0f1f440f;display:grid;place-items:center;z-index:4}.acf-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#5e6d8d}.acf-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:2px 2px 0;flex-shrink:0;margin-bottom:.8em}.acf-header[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#6a6cec;background:#f5f6ff;border-radius:10px;padding:6px}.acf-header[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{margin:0;font-size:16px;font-weight:700;color:#1d1f28}.custom-toolbar-searchbar[_ngcontent-%COMP%]{padding-left:0!important;padding-right:0!important}ion-content[_ngcontent-%COMP%]{--background: transparent;position:relative}.vpf-close[_ngcontent-%COMP%]{position:absolute;right:12px;top:12px;width:30px;height:30px;border-radius:999px;border:0;background:#f3f4f8;box-shadow:0 2px 6px #0f1f440f;display:grid;place-items:center;z-index:4}.vpf-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#5e6d8d}.vpf-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:2px 2px 0;flex-shrink:0;margin-bottom:.8em}.vpf-header[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#6a6cec;background:#f5f6ff;border-radius:10px;padding:6px}.vpf-header[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{margin:0;font-size:16px;font-weight:700;color:#1d1f28}.vpf-form[_ngcontent-%COMP%]{display:flex;flex-direction:column;min-height:100%}.rr-form-body[_ngcontent-%COMP%]{display:grid;grid-gap:10px;gap:10px;padding:4px 2px 6px}@keyframes vpf-slide-in{0%{opacity:0;transform:translate(40px)}to{opacity:1;transform:translate(0)}}@keyframes vpf-slide-out{0%{opacity:1;transform:translate(0)}to{opacity:0;transform:translate(-40px)}}.vpf-animate-in[_ngcontent-%COMP%]   .vpf-step-badge[_ngcontent-%COMP%], .vpf-animate-in[_ngcontent-%COMP%]   .vpf-intro[_ngcontent-%COMP%], .vpf-animate-in[_ngcontent-%COMP%]   .rr-form-label-row[_ngcontent-%COMP%], .vpf-animate-in[_ngcontent-%COMP%]   .rr-form-input[_ngcontent-%COMP%], .vpf-animate-in[_ngcontent-%COMP%]   .resend-col[_ngcontent-%COMP%]{animation:vpf-slide-in .4s cubic-bezier(.22,1,.36,1) both}.vpf-animate-in[_ngcontent-%COMP%]   .vpf-step-badge[_ngcontent-%COMP%]{animation-delay:0ms}.vpf-animate-in[_ngcontent-%COMP%]   .vpf-intro[_ngcontent-%COMP%]{animation-delay:50ms}.vpf-animate-in[_ngcontent-%COMP%]   .rr-form-label-row[_ngcontent-%COMP%]{animation-delay:.1s}.vpf-animate-in[_ngcontent-%COMP%]   .rr-form-input[_ngcontent-%COMP%]{animation-delay:.15s}.vpf-animate-in[_ngcontent-%COMP%]   .resend-col[_ngcontent-%COMP%]{animation-delay:.2s}.rr-form-input.rr-code-input-wrap[_ngcontent-%COMP%]{background:transparent;border:0;box-shadow:none;padding:0}.rr-form-label-row--center[_ngcontent-%COMP%]{justify-content:center}.vpf-step-badge[_ngcontent-%COMP%]{justify-self:center;display:inline-block;width:auto;font-size:11px;font-weight:700;text-transform:uppercase;letter-spacing:.6px;color:#6a6cec;background:#f0f0ff;padding:3px 10px;border-radius:20px}.rr-form-label[_ngcontent-%COMP%]{font-size:14px;font-weight:600;color:#6a7386;letter-spacing:.2px}.rr-form-label-row[_ngcontent-%COMP%]{display:flex;align-items:center;margin:6px 2px 0}.rr-form-label-row[_ngcontent-%COMP%]   .rr-form-label[_ngcontent-%COMP%]{margin:0}.vpf-intro[_ngcontent-%COMP%]{font-size:16px;text-align:center;margin:0 0 10px;color:#1d1f28}.custom-ngx-intl-tel-input[_ngcontent-%COMP%]{background:transparent;border-radius:0;padding:0;width:100%}.custom-ngx-intl-tel-input[_ngcontent-%COMP%]   .wrapper[_ngcontent-%COMP%]{padding-left:0}.custom-ngx-intl-tel-input[_ngcontent-%COMP%]   .phoneNumber[_ngcontent-%COMP%]{background:none;box-shadow:none;border:0}.custom-ngx-intl-tel-input[_ngcontent-%COMP%]   .tel-input[_ngcontent-%COMP%], .custom-ngx-intl-tel-input[_ngcontent-%COMP%]   .tel-input[_ngcontent-%COMP%]   input[_ngcontent-%COMP%]{border:0;box-shadow:none;outline:none;height:1.5em}[_nghost-%COMP%]     ngx-intl-tel-input input, [_nghost-%COMP%]     ngx-intl-tel-input .form-control, [_nghost-%COMP%]     ngx-intl-tel-input .tel-input{border:0!important;box-shadow:none!important;outline:none!important;padding-left:5em!important;letter-spacing:1px}[_nghost-%COMP%]     .iti--allow-dropdown .iti__flag-container{left:-.5em}[_nghost-%COMP%]     .iti--allow-dropdown .iti__flag-container:hover .iti__selected-flag{background-color:transparent!important}[_nghost-%COMP%]     .iti{width:100%}[_nghost-%COMP%]     .dropdown-menu{position:relative!important;top:.5em!important;width:100%!important;min-width:0!important;left:0!important;right:0!important;max-width:100%!important}[_nghost-%COMP%]     .iti__country-list{width:100%!important;max-width:100%!important}.text-error[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:6px;gap:6px;font-size:12px;margin:2px 2px 6px}.resend-col[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:center;grid-gap:6px;gap:6px;margin-top:10px;font-size:14px}.resend-link[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:6px;gap:6px;font-weight:bold}.disabled-link[_ngcontent-%COMP%]{pointer-events:none;opacity:.5;cursor:default}.resend-countdown[_ngcontent-%COMP%]{color:#666;font-size:14px}ion-input[_ngcontent-%COMP%]{height:1.5em;letter-spacing:1px}[_nghost-%COMP%]     ngx-intl-tel-input input, [_nghost-%COMP%]     ngx-intl-tel-input .form-control, [_nghost-%COMP%]     ngx-intl-tel-input .tel-input{height:2em;width:100%}@media (max-width: 380px){.validate-phone-sheet[_ngcontent-%COMP%]{padding:10px 18px 0}}',
            ],
            changeDetection: 0,
          })),
          e
        );
      })();
    },
  },
]);
