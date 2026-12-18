"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [2902],
  {
    99656: function (t, e, n) {
      n.d(e, {
        W: function () {
          return o;
        },
      });
      var i = n(88720);
      let o = (() => {
        class t {
          transform(t) {
            return t
              ? t
                  .toUpperCase()
                  .replace(/./g, (t) =>
                    String.fromCodePoint(127397 + t.charCodeAt(0)),
                  )
              : "";
          }
        }
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵpipe = i.Yjl({ name: "flagEmoji", type: t, pure: !0 })),
          t
        );
      })();
    },
    63997: function (t, e, n) {
      n.d(e, {
        O: function () {
          return a;
        },
      });
      var i = n(88720),
        o = n(3679),
        r = n(38583);
      const c = ["cell"];
      function s(t, e) {
        if (1 & t) {
          const t = i.EpF();
          (i.TgZ(0, "input", 2, 3),
            i.NdJ("input", function (e) {
              const n = i.CHM(t).$implicit;
              return i.oxw().onInput(e, n);
            })("keydown", function (e) {
              const n = i.CHM(t).$implicit;
              return i.oxw().onKeydown(e, n);
            })("paste", function (e) {
              const n = i.CHM(t).$implicit;
              return i.oxw().onPaste(e, n);
            })("focus", function () {
              const e = i.CHM(t).$implicit;
              return i.oxw().onFocus(e);
            })("blur", function () {
              return (i.CHM(t), i.oxw().onBlur());
            }),
            i.qZA());
        }
        if (2 & t) {
          const t = e.$implicit,
            n = i.oxw();
          (i.ekj("code-input__cell--filled", !!n.values[t]),
            i.Q6J("disabled", n.disabled)("value", n.values[t]),
            i.uIk("inputmode", n.inputMode)(
              "autocomplete",
              0 === t ? "one-time-code" : "off",
            )("aria-label", n.ariaLabel + " " + (t + 1))(
              "maxlength",
              0 === t ? n.length : 1,
            ));
        }
      }
      let a = (() => {
        class t {
          constructor(t) {
            ((this.cdr = t),
              (this.length = 6),
              (this.autoFocus = !0),
              (this.disabled = !1),
              (this.inputMode = "numeric"),
              (this.ariaLabel = "Verification code"),
              (this.complete = new i.vpe()),
              (this.codeChange = new i.vpe()),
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
              (t, n) => e[n] || "",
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
            const n = t.target,
              i = this.sanitize(n.value || "");
            i.length > 1
              ? this.distribute(i, e)
              : ((this.values[e] = i),
                (n.value = i),
                this.emit(),
                i && e < this.length - 1 && this.focusIndex(e + 1));
          }
          onKeydown(t, e) {
            const n = t.key;
            return "Backspace" === n
              ? this.values[e]
                ? ((this.values[e] = ""), this.emit(), void t.preventDefault())
                : void (
                    e > 0 &&
                    ((this.values[e - 1] = ""),
                    this.emit(),
                    this.focusIndex(e - 1),
                    t.preventDefault())
                  )
              : "ArrowLeft" === n && e > 0
                ? (t.preventDefault(), void this.focusIndex(e - 1))
                : "ArrowRight" === n && e < this.length - 1
                  ? (t.preventDefault(), void this.focusIndex(e + 1))
                  : void (
                      "numeric" === this.inputMode &&
                      1 === n.length &&
                      !/^\d$/.test(n) &&
                      !t.metaKey &&
                      !t.ctrlKey &&
                      t.preventDefault()
                    );
          }
          onPaste(t, e) {
            t.preventDefault();
            const n = t.clipboardData ? t.clipboardData.getData("text") : "",
              i = this.sanitize(n);
            !i || this.distribute(i, e);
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
            const n = t.slice(0, this.length - e);
            for (let o = 0; o < n.length; o++) this.values[e + o] = n[o];
            ((this.cells ? this.cells.toArray() : []).forEach((t, e) => {
              t &&
                t.nativeElement &&
                (t.nativeElement.value = this.values[e] || "");
            }),
              this.emit());
            const i = Math.min(e + n.length, this.length - 1);
            (this.focusIndex(i), this.cdr.markForCheck());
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
              (e, n) => t[n] || "",
            );
          }
          trackByIndex(t) {
            return t;
          }
        }
        return (
          (t.ɵfac = function (e) {
            return new (e || t)(i.Y36(i.sBO));
          }),
          (t.ɵcmp = i.Xpm({
            type: t,
            selectors: [["app-code-input"]],
            viewQuery: function (t, e) {
              if ((1 & t && i.Gf(c, 5), 2 & t)) {
                let t;
                i.iGM((t = i.CRH())) && (e.cells = t);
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
              i._Bn([
                { provide: o.JU, useExisting: (0, i.Gpc)(() => t), multi: !0 },
              ]),
              i.TTD,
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
                (i.TgZ(0, "div", 0), i.YNc(1, s, 2, 8, "input", 1), i.qZA()),
                2 & t &&
                  (i.ekj("code-input--disabled", e.disabled),
                  i.uIk("aria-label", e.ariaLabel),
                  i.xp6(1),
                  i.Q6J("ngForOf", e.slots)("ngForTrackBy", e.trackByIndex)));
            },
            directives: [r.sg],
            styles: [
              "[_nghost-%COMP%]{display:block;width:100%;box-sizing:border-box}.code-input[_ngcontent-%COMP%]{display:flex;justify-content:center;align-items:center;grid-gap:8px;gap:8px;width:100%;max-width:320px;margin:0 auto;box-sizing:border-box}.code-input--disabled[_ngcontent-%COMP%]{opacity:.6;pointer-events:none}.code-input__cell[_ngcontent-%COMP%]{flex:1 1 0;min-width:0;width:100%;max-width:56px;aspect-ratio:1/1;height:auto;padding:0;margin:0;box-sizing:border-box;text-align:center;font-family:inherit;font-size:22px;font-weight:700;line-height:1;color:#1e1946;color:var(--ion-color-dark, #1E1946);background:#ffffff;border:2px solid #E1E5EE;border-radius:12px;caret-color:#6466e9;caret-color:var(--ion-color-primary, #6466E9);transition:border-color .15s ease;-moz-appearance:textfield;appearance:textfield;-webkit-appearance:none}.code-input__cell[_ngcontent-%COMP%]::-webkit-outer-spin-button, .code-input__cell[_ngcontent-%COMP%]::-webkit-inner-spin-button{-webkit-appearance:none;margin:0}.code-input__cell[_ngcontent-%COMP%]:focus{outline:none;border-color:#6466e9;border-color:var(--ion-color-primary, #6466E9)}.code-input__cell--filled[_ngcontent-%COMP%]{border-color:#6466e9;border-color:var(--ion-color-primary, #6466E9)}.code-input__cell[_ngcontent-%COMP%]:disabled{background:#F5F6FA}@media (max-width: 360px){.code-input[_ngcontent-%COMP%]{grid-gap:6px;gap:6px}.code-input__cell[_ngcontent-%COMP%]{font-size:18px;border-radius:10px}}",
            ],
            changeDetection: 0,
          })),
          t
        );
      })();
    },
    89039: function (t, e, n) {
      n.d(e, {
        o: function () {
          return c;
        },
      });
      var i = n(38583),
        o = n(3679),
        r = n(88720);
      let c = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = r.oAB({ type: t })),
          (t.ɵinj = r.cJS({ imports: [[i.ez, o.u5, o.UX]] })),
          t
        );
      })();
    },
    72902: function (t, e, n) {
      (n.r(e),
        n.d(e, {
          TopupPaymentCompletedPageModule: function () {
            return nt;
          },
        }));
      var i = n(38583),
        o = n(3679),
        r = n(5469),
        c = n(94490),
        s = n(34481),
        a = n(97582),
        l = n(16380),
        p = n(68384),
        u = (() => {
          return (
            ((t = u || (u = {})).Default = "DEFAULT"),
            (t.Destructive = "DESTRUCTIVE"),
            (t.Cancel = "CANCEL"),
            u
          );
          var t;
        })();
      const d = (0, p.registerPlugin)("ActionSheet", {
        web: () =>
          n
            .e(7390)
            .then(n.bind(n, 7390))
            .then((t) => new t.ActionSheetWeb()),
      });
      var h = n(17238),
        g = n(28594),
        m = n(88720),
        f = n(88270),
        _ = n(73071),
        b = n(48129),
        y = n(25917),
        x = n(88002),
        C = n(5304),
        v = n(50970),
        w = n(91841);
      const P = {
          topup: {
            id: "topup",
            route: "/topup-contact",
            title_key: "cross_sell.topup.title",
            description_key: "cross_sell.topup.description",
            cta_key: "cross_sell.topup.cta",
            icon: "phone-portrait",
            gradient: ["#6466E9", "#8B5CF6"],
          },
          gift_card: {
            id: "gift_card",
            route: "/gift-card",
            title_key: "cross_sell.gift_card.title",
            description_key: "cross_sell.gift_card.description",
            cta_key: "cross_sell.gift_card.cta",
            icon: "gift",
            gradient: ["#F59E0B", "#EF4444"],
          },
          esim: {
            id: "esim",
            route: "/esim-search",
            title_key: "cross_sell.esim.title",
            description_key: "cross_sell.esim.description",
            cta_key: "cross_sell.esim.cta",
            icon: "globe",
            gradient: ["#10B981", "#06B6D4"],
          },
          calls: {
            id: "calls",
            route: "/calls",
            title_key: "cross_sell.calls.title",
            description_key: "cross_sell.calls.description",
            cta_key: "cross_sell.calls.cta",
            icon: "call",
            gradient: ["#0EA5E9", "#6366F1"],
          },
        },
        O = {
          topup_success: ["gift_card", "esim", "calls"],
          esim_success: ["topup", "gift_card", "calls"],
          gift_card_success: ["topup", "esim", "calls"],
          add_funds_success: ["topup", "gift_card", "esim"],
          home: ["topup", "gift_card", "esim"],
        };
      let k = (() => {
        class t {
          constructor(t) {
            this.http = t;
          }
          getSuggestions(t) {
            const e = { trigger: t.trigger };
            return (
              t.country && (e.country = t.country),
              null != t.amount && (e.amount = String(t.amount)),
              this.http
                .get(v.y.BASE_HOST + "/cross-sell/suggestions", { params: e })
                .pipe(
                  (0, x.U)((e) =>
                    e && Array.isArray(e.items)
                      ? e.items
                      : this.getFallback(t.trigger),
                  ),
                  (0, C.K)(() => (0, y.of)(this.getFallback(t.trigger))),
                )
            );
          }
          getFallback(t) {
            const e = O[t] || O.home,
              n = [];
            for (const i of e) P[i] && n.push(P[i]);
            return n;
          }
        }
        return (
          (t.ɵfac = function (e) {
            return new (e || t)(m.LFG(w.eN));
          }),
          (t.ɵprov = m.Yz7({ token: t, factory: t.ɵfac, providedIn: "root" })),
          t
        );
      })();
      var S = n(87730),
        M = n(80680),
        Z = n(43649),
        T = n(49736),
        A = n(63997);
      const I = ["verificationCodeInput"];
      function E(t, e) {
        if (1 & t) {
          const t = m.EpF();
          (m.TgZ(0, "button", 26),
            m.NdJ("click", function () {
              return (m.CHM(t), m.oxw().onSkip());
            }),
            m._UZ(1, "ion-icon", 27),
            m.qZA());
        }
      }
      function F(t, e) {
        (1 & t &&
          (m.TgZ(0, "span", 28),
          m._UZ(1, "ion-icon", 29),
          m._uU(2),
          m.ALo(3, "translate"),
          m.qZA()),
          2 & t &&
            (m.xp6(2),
            m.hij(
              " ",
              m.lcZ(
                3,
                1,
                "validate_phone_number_modal.enter_valid_phone_number",
              ),
              " ",
            )));
      }
      function N(t, e) {
        if ((1 & t && (m.TgZ(0, "span", 30), m._uU(1), m.qZA()), 2 & t)) {
          const t = m.oxw();
          (m.xp6(1), m.hij("(", t.countdown, "s)"));
        }
      }
      const q = function (t) {
        return [t];
      };
      let U = (() => {
        class t {
          constructor(t, e, n, i, r, c) {
            ((this.formBuilder = t),
              (this._translate = e),
              (this._utilsService = n),
              (this._callService = i),
              (this._analyticsService = r),
              (this.cdr = c),
              (this.countryCode = "us"),
              (this.canSkip = !0),
              (this.source = "unknown"),
              (this.titleKey = "phone_capture.title"),
              (this.subtitleKey = "phone_capture.subtitle"),
              (this.success = new m.vpe()),
              (this.skip = new m.vpe()),
              (this.showPhoneStep = !0),
              (this.showCodeStep = !1),
              (this.animateStep2 = !1),
              (this.canResend = !1),
              (this.countdown = 30),
              (this.countdownInterval = null),
              (this.intlTelInputOptions = {
                searchCountryField: M.wX,
                phoneNumberFormat: M.M9,
                selectedCountryISO: M.HT.UnitedStates,
                preferredCountries: [M.HT.UnitedStates],
              }),
              (this.phoneNumberUtil = Z.PhoneNumberUtil.getInstance()),
              (this.phoneForm = this.formBuilder.group({
                phone: ["", [o.kI.required]],
              })),
              (this.codeForm = this.formBuilder.group({
                verification_code: [
                  "",
                  [o.kI.required, o.kI.pattern(/^\d{4}$/)],
                ],
              })));
          }
          ngOnInit() {
            const t = (this.countryCode || "us").toLowerCase();
            ((this.intlTelInputOptions.selectedCountryISO = t),
              t !== M.HT.UnitedStates &&
                this.intlTelInputOptions.preferredCountries.push(t),
              this.trackEvent(
                this._analyticsService.CUSTOM_EVENTS.RR_PHONE_CAPTURE_SHOWN,
              ));
          }
          ngOnDestroy() {
            this.countdownInterval &&
              (clearInterval(this.countdownInterval),
              (this.countdownInterval = null));
          }
          submitPhone() {
            return (0, a.mG)(this, void 0, void 0, function* () {
              if (!this.phoneForm.valid || !this.isPhoneNumberValid()) return;
              (this.trackEvent(
                this._analyticsService.CUSTOM_EVENTS.RR_PHONE_CAPTURE_SUBMITTED,
              ),
                yield this._utilsService.showLoading());
              const t = {
                data: {
                  phone_code:
                    this.phoneForm.controls.phone.value.dialCode.replace(
                      /^\D+/g,
                      "",
                    ),
                  phone_number:
                    this.phoneForm.controls.phone.value.e164Number.replace(
                      /^\D+/g,
                      "",
                    ),
                  country:
                    this.phoneForm.controls.phone.value.countryCode.toLowerCase(),
                  skip_duplicate_validation: !0,
                },
              };
              this._callService.updatePhoneNumber(t).subscribe(
                (t) =>
                  (0, a.mG)(this, void 0, void 0, function* () {
                    if (
                      (this._utilsService.dismissLoading(), "ok" === t.status)
                    )
                      ((this.showPhoneStep = !1),
                        (this.showCodeStep = !0),
                        (this.animateStep2 = !1),
                        setTimeout(() => {
                          ((this.animateStep2 = !0), this.cdr.markForCheck());
                        }),
                        this.startCountdown(),
                        this.focusVerificationInput());
                    else {
                      const e = {
                        verification_limit_daily: "verification_limit_daily",
                        verification_limit_hour: "verification_limit_hour",
                        verification_limit_week: "verification_limit_hour",
                        verification_limit_month: "verification_limit_hour",
                        verification_limit_year: "verification_limit_hour",
                        verification_blacklisted_temporary:
                          "verification_limit_hour",
                      };
                      if (e[t.error_code])
                        yield this._utilsService.showErrorAlert(
                          this._translate.instant(
                            "validate_phone_number_modal." + e[t.error_code],
                          ),
                          "ERROR",
                          !0,
                        );
                      else {
                        const e =
                          t.form_errors && t.form_errors.phone_number
                            ? t.form_errors.phone_number
                            : this._translate.instant(
                                "validate_phone_number_modal.err_msg_1",
                              );
                        yield this._utilsService.showErrorAlert(e);
                      }
                    }
                    this.cdr.markForCheck();
                  }),
                () =>
                  (0, a.mG)(this, void 0, void 0, function* () {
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
                (0, a.mG)(this, void 0, void 0, function* () {
                  if (this.verificationCodeInput) {
                    this.verificationCodeInput.focus();
                    try {
                      yield S.N1.show();
                    } catch (t) {}
                  }
                }),
              300,
            );
          }
          resendCode() {
            !this.canResend ||
              ((this.showCodeStep = !1),
              (this.showPhoneStep = !0),
              (this.animateStep2 = !1),
              this.countdownInterval &&
                (clearInterval(this.countdownInterval),
                (this.countdownInterval = null)),
              (this.canResend = !1),
              (this.countdown = 30),
              this.codeForm.controls.verification_code.setValue(""),
              this.codeForm.controls.verification_code.reset());
          }
          submitCode() {
            return (0, a.mG)(this, void 0, void 0, function* () {
              if (!this.codeForm.valid) return;
              yield this._utilsService.showLoading();
              const t = {
                  data: {
                    phone_code:
                      this.phoneForm.controls.phone.value.dialCode.replace(
                        /^\D+/g,
                        "",
                      ),
                    phone_number:
                      this.phoneForm.controls.phone.value.e164Number.replace(
                        /^\D+/g,
                        "",
                      ),
                    country:
                      this.phoneForm.controls.phone.value.countryCode.toLowerCase(),
                    verification_code:
                      this.codeForm.controls.verification_code.value,
                    skip_duplicate_validation: !0,
                  },
                },
                e = this._translate.instant(
                  "validate_phone_number_modal.err_msg_2",
                );
              this._callService.validateCode(t).subscribe(
                (n) =>
                  (0, a.mG)(this, void 0, void 0, function* () {
                    (this._utilsService.dismissLoading(),
                      "ok" === n.status
                        ? (this._analyticsService.logFacebookEvent(
                            this._analyticsService.FACEBOOK_EVENTS
                              .UPDATE_USER_PROFILE,
                            { field_updated: "phone_number" },
                          ),
                          this.trackEvent(
                            this._analyticsService.CUSTOM_EVENTS
                              .RR_PHONE_CAPTURE_VERIFIED,
                          ),
                          this._callService.onValidatePhoneNumberSuccess.emit({
                            userPhoneNumber: t.data.phone_number,
                          }),
                          this.success.emit({
                            userPhoneNumber: t.data.phone_number,
                          }))
                        : yield this._utilsService.showErrorAlert(e),
                      this.cdr.markForCheck());
                  }),
                () =>
                  (0, a.mG)(this, void 0, void 0, function* () {
                    (this._utilsService.dismissLoading(),
                      yield this._utilsService.showErrorAlert(e));
                  }),
              );
            });
          }
          onSkip() {
            (this.trackEvent(
              this._analyticsService.CUSTOM_EVENTS.RR_PHONE_CAPTURE_SKIPPED,
            ),
              this.skip.emit());
          }
          isPhoneNumberValid() {
            const t = this.phoneForm.controls.phone.value;
            if (!t || !t.countryCode || !t.e164Number) return !1;
            try {
              const e = this.phoneNumberUtil.parse(t.e164Number, t.countryCode);
              return this.phoneNumberUtil.isValidNumberForRegion(
                e,
                t.countryCode,
              );
            } catch (e) {
              return !1;
            }
          }
          getFormattedNumber() {
            const t = this.phoneForm.controls.phone.value;
            return t && t.e164Number ? t.e164Number.replace(/^\D+/g, "") : "";
          }
          trackEvent(t) {
            try {
              this._analyticsService.logFirebaseEvent(t, {
                source: this.source,
              });
            } catch (e) {}
          }
        }
        return (
          (t.ɵfac = function (e) {
            return new (e || t)(
              m.Y36(o.qu),
              m.Y36(r.sK),
              m.Y36(f.F),
              m.Y36(T.M),
              m.Y36(b.y),
              m.Y36(m.sBO),
            );
          }),
          (t.ɵcmp = m.Xpm({
            type: t,
            selectors: [["app-phone-capture"]],
            viewQuery: function (t, e) {
              if ((1 & t && m.Gf(I, 5), 2 & t)) {
                let t;
                m.iGM((t = m.CRH())) && (e.verificationCodeInput = t.first);
              }
            },
            inputs: {
              countryCode: "countryCode",
              canSkip: "canSkip",
              source: "source",
              titleKey: "titleKey",
              subtitleKey: "subtitleKey",
            },
            outputs: { success: "success", skip: "skip" },
            decls: 48,
            vars: 57,
            consts: [
              [1, "phone-capture"],
              [1, "pc-header"],
              ["name", "call-outline", "aria-hidden", "true"],
              [1, "pc-header-text"],
              [1, "pc-subtitle"],
              [
                "type",
                "button",
                "class",
                "pc-close",
                "aria-label",
                "Close",
                3,
                "click",
                4,
                "ngIf",
              ],
              [1, "pc-body"],
              ["novalidate", "", 1, "pc-form", 3, "formGroup", "hidden"],
              [1, "rr-form-body"],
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
              [
                1,
                "rr-btn",
                "rr-btn--primary",
                "rr-btn--sm",
                "pc-cta",
                3,
                "disabled",
                "click",
              ],
              [1, "pc-intro"],
              [1, "rr-form-label-row", "rr-form-label-row--center"],
              [1, "rr-form-label"],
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
              [
                1,
                "rr-btn",
                "rr-btn--primary",
                "pc-cta",
                3,
                "disabled",
                "click",
              ],
              [
                "type",
                "button",
                "aria-label",
                "Close",
                1,
                "pc-close",
                3,
                "click",
              ],
              ["name", "close-outline"],
              [1, "text-error", "color-danger"],
              ["name", "close-circle"],
              [1, "resend-countdown"],
            ],
            template: function (t, e) {
              (1 & t &&
                (m.TgZ(0, "div", 0),
                m.TgZ(1, "div", 1),
                m._UZ(2, "ion-icon", 2),
                m.TgZ(3, "div", 3),
                m.TgZ(4, "h3"),
                m._uU(5),
                m.ALo(6, "translate"),
                m.qZA(),
                m.TgZ(7, "p", 4),
                m._uU(8),
                m.ALo(9, "translate"),
                m.qZA(),
                m.qZA(),
                m.YNc(10, E, 2, 0, "button", 5),
                m.qZA(),
                m.TgZ(11, "div", 6),
                m.TgZ(12, "form", 7),
                m.TgZ(13, "div", 8),
                m.TgZ(14, "div", 9),
                m.TgZ(15, "div", 10),
                m.TgZ(16, "div", 11),
                m._UZ(17, "ngx-intl-tel-input", 12),
                m.ALo(18, "translate"),
                m.qZA(),
                m.qZA(),
                m.qZA(),
                m.YNc(19, F, 4, 3, "span", 13),
                m.TgZ(20, "ion-button", 14),
                m.NdJ("click", function () {
                  return e.submitPhone();
                }),
                m._uU(21),
                m.ALo(22, "translate"),
                m.qZA(),
                m.qZA(),
                m.qZA(),
                m.TgZ(23, "form", 7),
                m.TgZ(24, "div", 8),
                m.TgZ(25, "p", 15),
                m._uU(26),
                m.ALo(27, "translate"),
                m.TgZ(28, "strong"),
                m._uU(29),
                m.qZA(),
                m._uU(30),
                m.ALo(31, "translate"),
                m.qZA(),
                m.TgZ(32, "div", 16),
                m.TgZ(33, "label", 17),
                m._uU(34),
                m.ALo(35, "translate"),
                m.qZA(),
                m.qZA(),
                m.TgZ(36, "div", 18),
                m.TgZ(37, "app-code-input", 19, 20),
                m.NdJ("complete", function () {
                  return e.submitCode();
                }),
                m.qZA(),
                m.qZA(),
                m.TgZ(39, "div", 21),
                m.TgZ(40, "a", 22),
                m.NdJ("click", function () {
                  return e.resendCode();
                }),
                m._UZ(41, "ion-icon", 23),
                m._uU(42),
                m.ALo(43, "translate"),
                m.qZA(),
                m.YNc(44, N, 2, 1, "span", 24),
                m.qZA(),
                m.TgZ(45, "ion-button", 25),
                m.NdJ("click", function () {
                  return e.submitCode();
                }),
                m._uU(46),
                m.ALo(47, "translate"),
                m.qZA(),
                m.qZA(),
                m.qZA(),
                m.qZA(),
                m.qZA()),
                2 & t &&
                  (m.xp6(5),
                  m.Oqu(m.lcZ(6, 37, e.titleKey)),
                  m.xp6(3),
                  m.Oqu(m.lcZ(9, 39, e.subtitleKey)),
                  m.xp6(2),
                  m.Q6J("ngIf", e.canSkip),
                  m.xp6(2),
                  m.Q6J("formGroup", e.phoneForm)("hidden", !e.showPhoneStep),
                  m.xp6(5),
                  m.Q6J(
                    "cssClass",
                    "custom phoneNumber tel-input phoneCapture",
                  )(
                    "searchCountryPlaceholder",
                    m.lcZ(18, 41, "validate_phone_number_modal.search_country"),
                  )("separateDialCode", !0)("enableAutoCountrySelect", !0)(
                    "enablePlaceholder",
                    !0,
                  )("searchCountryFlag", !0)("selectFirstCountry", !0)(
                    "phoneValidation",
                    !0,
                  )("maxLength", 20)(
                    "numberFormat",
                    e.intlTelInputOptions.phoneNumberFormat.International,
                  )(
                    "selectedCountryISO",
                    e.intlTelInputOptions.selectedCountryISO,
                  )(
                    "searchCountryField",
                    m.VKq(55, q, e.intlTelInputOptions.searchCountryField.All),
                  )(
                    "preferredCountries",
                    e.intlTelInputOptions.preferredCountries,
                  ),
                  m.xp6(2),
                  m.Q6J(
                    "ngIf",
                    e.phoneForm.controls.phone.touched &&
                      (!e.phoneForm.controls.phone.valid ||
                        !e.isPhoneNumberValid()),
                  ),
                  m.xp6(1),
                  m.Q6J(
                    "disabled",
                    !e.phoneForm.valid || !e.isPhoneNumberValid(),
                  ),
                  m.xp6(1),
                  m.hij(" ", m.lcZ(22, 43, "phone_capture.verify_cta"), " "),
                  m.xp6(2),
                  m.Q6J("formGroup", e.codeForm)("hidden", !e.showCodeStep),
                  m.xp6(1),
                  m.ekj("pc-animate-in", e.animateStep2),
                  m.xp6(2),
                  m.hij(
                    " ",
                    m.lcZ(
                      27,
                      45,
                      "validate_phone_number_modal.send_sms_desc_1",
                    ),
                    " ",
                  ),
                  m.xp6(3),
                  m.hij("+", e.getFormattedNumber(), ""),
                  m.xp6(1),
                  m.hij(
                    " ",
                    m.lcZ(
                      31,
                      47,
                      "validate_phone_number_modal.send_sms_desc_2",
                    ),
                    " ",
                  ),
                  m.xp6(4),
                  m.hij(
                    " ",
                    m.lcZ(
                      35,
                      49,
                      "validate_phone_number_modal.write_code_here",
                    ),
                    " ",
                  ),
                  m.xp6(3),
                  m.Q6J("length", 4)("autoFocus", e.showCodeStep),
                  m.xp6(3),
                  m.ekj("disabled-link", !e.canResend),
                  m.xp6(2),
                  m.hij(
                    " ",
                    m.lcZ(43, 51, "validate_phone_number_modal.send_new_code"),
                    " ",
                  ),
                  m.xp6(2),
                  m.Q6J("ngIf", !e.canResend),
                  m.xp6(1),
                  m.Q6J("disabled", !e.codeForm.valid),
                  m.xp6(1),
                  m.hij(
                    " ",
                    m.lcZ(47, 53, "validate_phone_number_modal.continue"),
                    " ",
                  )));
            },
            directives: [
              c.gu,
              i.O5,
              o._Y,
              o.JL,
              o.sg,
              M.FV,
              o.JJ,
              o.u,
              M.mh,
              c.YG,
              A.O,
            ],
            pipes: [r.X$],
            styles: [
              ".phone-capture[_ngcontent-%COMP%]{background:#ffffff;border-radius:14px;padding:16px 14px 36px;box-shadow:0 6px 20px #0f1f4414;position:relative;border:1px solid rgba(100,102,233,.08)}.pc-header[_ngcontent-%COMP%]{display:flex;align-items:flex-start;grid-gap:10px;gap:10px;margin-bottom:10px;position:relative}.pc-header[_ngcontent-%COMP%] > ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#6a6cec;background:#f0f0ff;border-radius:8px;padding:6px;flex-shrink:0}.pc-header[_ngcontent-%COMP%]   .pc-header-text[_ngcontent-%COMP%]{flex:1;min-width:0;padding-right:28px}.pc-header[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{margin:0;font-size:14px;font-weight:700;color:#1d1f28;line-height:1.25}.pc-header[_ngcontent-%COMP%]   .pc-subtitle[_ngcontent-%COMP%]{margin:2px 0 0;font-size:12px;color:#6a7386;line-height:1.35}.pc-close[_ngcontent-%COMP%]{position:absolute;top:0;right:0;width:26px;height:26px;border-radius:999px;border:0;background:#f3f4f8;display:grid;place-items:center;flex-shrink:0}.pc-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:14px;color:#5e6d8d}.pc-body[_ngcontent-%COMP%]{display:block}.pc-form[_ngcontent-%COMP%]{display:block}.rr-form-body[_ngcontent-%COMP%]{display:grid;grid-gap:8px;gap:8px}@keyframes pc-slide-in{0%{opacity:0;transform:translate(30px)}to{opacity:1;transform:translate(0)}}.pc-animate-in[_ngcontent-%COMP%]   .pc-intro[_ngcontent-%COMP%], .pc-animate-in[_ngcontent-%COMP%]   .rr-form-label-row[_ngcontent-%COMP%], .pc-animate-in[_ngcontent-%COMP%]   .rr-form-input[_ngcontent-%COMP%], .pc-animate-in[_ngcontent-%COMP%]   .resend-col[_ngcontent-%COMP%], .pc-animate-in[_ngcontent-%COMP%]   .pc-cta[_ngcontent-%COMP%]{animation:pc-slide-in .38s cubic-bezier(.22,1,.36,1) both}.pc-animate-in[_ngcontent-%COMP%]   .pc-intro[_ngcontent-%COMP%]{animation-delay:0ms}.pc-animate-in[_ngcontent-%COMP%]   .rr-form-label-row[_ngcontent-%COMP%]{animation-delay:50ms}.pc-animate-in[_ngcontent-%COMP%]   .rr-form-input[_ngcontent-%COMP%]{animation-delay:.1s}.pc-animate-in[_ngcontent-%COMP%]   .resend-col[_ngcontent-%COMP%]{animation-delay:.15s}.pc-animate-in[_ngcontent-%COMP%]   .pc-cta[_ngcontent-%COMP%]{animation-delay:.2s}.pc-intro[_ngcontent-%COMP%]{font-size:14px;text-align:center;margin:0 0 6px;color:#1d1f28}.rr-form-label[_ngcontent-%COMP%]{font-size:13px;font-weight:600;color:#6a7386;letter-spacing:.2px}.rr-form-label-row[_ngcontent-%COMP%]{display:flex;align-items:center;margin:4px 2px 0}.rr-form-label-row[_ngcontent-%COMP%]   .rr-form-label[_ngcontent-%COMP%]{margin:0}.rr-form-label-row--center[_ngcontent-%COMP%]{justify-content:center}.rr-form-input.rr-code-input-wrap[_ngcontent-%COMP%]{background:transparent;border:0;box-shadow:none;padding:0}.custom-ngx-intl-tel-input[_ngcontent-%COMP%]{padding:2px 10px;width:100%;transition:border-color .16s ease,background .16s ease}.custom-ngx-intl-tel-input[_ngcontent-%COMP%]:focus-within{border-color:#6466e9;border-color:var(--ion-color-primary, #6466e9);background:#fff}.custom-ngx-intl-tel-input[_ngcontent-%COMP%]   .wrapper[_ngcontent-%COMP%]{padding-left:0}.custom-ngx-intl-tel-input[_ngcontent-%COMP%]   .phoneNumber[_ngcontent-%COMP%]{background:none;box-shadow:none;border:0}.custom-ngx-intl-tel-input[_ngcontent-%COMP%]   .tel-input[_ngcontent-%COMP%], .custom-ngx-intl-tel-input[_ngcontent-%COMP%]   .tel-input[_ngcontent-%COMP%]   input[_ngcontent-%COMP%]{border:0;box-shadow:none;outline:none;height:1.5em}[_nghost-%COMP%]     ngx-intl-tel-input input, [_nghost-%COMP%]     ngx-intl-tel-input .form-control, [_nghost-%COMP%]     ngx-intl-tel-input .tel-input{border:0!important;box-shadow:none!important;outline:none!important;padding-left:5em!important;letter-spacing:1px;background:transparent!important}[_nghost-%COMP%]     .iti--allow-dropdown .iti__flag-container{left:-.5em}[_nghost-%COMP%]     .iti--allow-dropdown .iti__flag-container:hover .iti__selected-flag{background-color:transparent!important}[_nghost-%COMP%]     .iti{width:100%}[_nghost-%COMP%]     .dropdown-menu{position:relative!important;top:.5em!important;width:100%!important;min-width:0!important;left:0!important;right:0!important;max-width:100%!important}[_nghost-%COMP%]     .iti__country-list{width:100%!important;max-width:100%!important}.text-error[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:6px;gap:6px;font-size:12px;margin:2px 2px 4px}.resend-col[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:center;grid-gap:6px;gap:6px;margin-top:6px;font-size:13px}.resend-link[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:6px;gap:6px;font-weight:700}.disabled-link[_ngcontent-%COMP%]{pointer-events:none;opacity:.5;cursor:default}.resend-countdown[_ngcontent-%COMP%]{color:#666;font-size:13px}ion-input[_ngcontent-%COMP%]{height:1.8em;letter-spacing:1px;border-radius:10px;padding-left:12px!important}[_nghost-%COMP%]     ngx-intl-tel-input input, [_nghost-%COMP%]     ngx-intl-tel-input .form-control, [_nghost-%COMP%]     ngx-intl-tel-input .tel-input{height:1.6em;width:100%}.pc-cta[_ngcontent-%COMP%]{margin-top:4px}.pc-cta.button-disabled[_ngcontent-%COMP%]{opacity:.55}.pc-cta[_ngcontent-%COMP%]::part(native){height:var(--rr-btn-height-sm);padding:0 var(--rr-btn-padding-x-sm)}",
            ],
            changeDetection: 0,
          })),
          t
        );
      })();
      var R = n(99656);
      function L(t, e) {
        1 & t &&
          (m.TgZ(0, "ion-header", 18),
          m.TgZ(1, "ion-toolbar"),
          m.TgZ(2, "ion-buttons", 19),
          m.TgZ(3, "ion-menu-button", 20),
          m._UZ(4, "ion-icon", 3),
          m.qZA(),
          m.qZA(),
          m.qZA(),
          m.qZA());
      }
      function z(t, e) {
        if (
          (1 & t &&
            (m.TgZ(0, "p", 21),
            m._uU(1),
            m.ALo(2, "translate"),
            m.TgZ(3, "strong"),
            m._uU(4),
            m.qZA(),
            m.qZA()),
          2 & t)
        ) {
          const t = m.oxw();
          (m.xp6(1),
            m.hij(" ", m.lcZ(2, 2, "payment_completed_page.sent_to"), " "),
            m.xp6(3),
            m.Oqu(t.userProfile.email));
        }
      }
      function J(t, e) {
        if (
          (1 & t &&
            (m.TgZ(0, "span", 33), m._uU(1), m.ALo(2, "flagEmoji"), m.qZA()),
          2 & t)
        ) {
          const t = m.oxw(2);
          (m.xp6(1), m.Oqu(m.lcZ(2, 1, t.displayCountry)));
        }
      }
      function Y(t, e) {
        1 & t && m._UZ(0, "ion-icon", 34);
      }
      function B(t, e) {
        if ((1 & t && (m.TgZ(0, "span", 35), m._uU(1), m.qZA()), 2 & t)) {
          const t = m.oxw(2);
          (m.xp6(1), m.Oqu(t.recipientSubtitle));
        }
      }
      function D(t, e) {
        if (
          (1 & t &&
            (m.TgZ(0, "div", 22),
            m.TgZ(1, "div", 23),
            m.TgZ(2, "div", 24),
            m.YNc(3, J, 3, 3, "span", 25),
            m.YNc(4, Y, 1, 0, "ng-template", null, 26, m.W1O),
            m.qZA(),
            m.TgZ(6, "div", 27),
            m.TgZ(7, "span", 28),
            m._uU(8),
            m.ALo(9, "translate"),
            m.qZA(),
            m.YNc(10, B, 2, 1, "span", 29),
            m.qZA(),
            m.qZA(),
            m.TgZ(11, "div", 30),
            m.TgZ(12, "span", 31),
            m._uU(13),
            m.ALo(14, "translate"),
            m.qZA(),
            m.TgZ(15, "span", 32),
            m._uU(16),
            m.qZA(),
            m.qZA(),
            m.qZA()),
          2 & t)
        ) {
          const t = m.MAs(5),
            e = m.oxw();
          (m.xp6(2),
            m.ekj("pc-recharge-icon--flag", e.displayCountry),
            m.xp6(1),
            m.Q6J("ngIf", e.displayCountry)("ngIfElse", t),
            m.xp6(5),
            m.Oqu(
              e.recipientName ||
                e.recipientPhone ||
                m.lcZ(
                  9,
                  8,
                  "payment_completed_page.recharge_card_recipient_fallback",
                ),
            ),
            m.xp6(2),
            m.Q6J("ngIf", e.recipientSubtitle),
            m.xp6(3),
            m.Oqu(m.lcZ(14, 10, "payment_completed_page.total_paid")),
            m.xp6(3),
            m.Oqu(e.formattedAmount));
        }
      }
      function j(t, e) {
        if (1 & t) {
          const t = m.EpF();
          (m.TgZ(0, "div", 36),
            m.TgZ(1, "app-phone-capture", 37),
            m.NdJ("success", function (e) {
              return (m.CHM(t), m.oxw().onPhoneCaptureSuccess(e));
            })("skip", function () {
              return (m.CHM(t), m.oxw().onPhoneCaptureSkip());
            }),
            m.qZA(),
            m.qZA());
        }
        if (2 & t) {
          const t = m.oxw();
          (m.Q6J("@phoneCaptureAnim", void 0),
            m.xp6(1),
            m.Q6J("countryCode", t.phoneCaptureCountry)("canSkip", !0));
        }
      }
      const V = function (t) {
        return { name: t };
      };
      function K(t, e) {
        if (1 & t) {
          const t = m.EpF();
          (m.TgZ(0, "button", 38),
            m.NdJ("click", function () {
              return (m.CHM(t), m.oxw().notifyRecipient());
            }),
            m.TgZ(1, "div", 39),
            m._UZ(2, "ion-icon", 40),
            m.qZA(),
            m.TgZ(3, "div", 41),
            m.TgZ(4, "h4"),
            m._uU(5),
            m.ALo(6, "translate"),
            m.qZA(),
            m.TgZ(7, "p"),
            m._uU(8),
            m.ALo(9, "translate"),
            m.qZA(),
            m.qZA(),
            m._UZ(10, "ion-icon", 42),
            m.qZA());
        }
        if (2 & t) {
          const t = m.oxw();
          (m.xp6(5),
            m.Oqu(
              m.xi3(6, 2, t.notifyTitleKey, m.VKq(7, V, t.recipientFirstName)),
            ),
            m.xp6(3),
            m.Oqu(m.lcZ(9, 5, "payment_completed_page.notify_card_desc")));
        }
      }
      function G(t, e) {
        if (1 & t) {
          const t = m.EpF();
          (m.TgZ(0, "button", 48),
            m.NdJ("click", function () {
              const e = m.CHM(t).$implicit;
              return m.oxw(2).onCrossSellTap(e);
            }),
            m.TgZ(1, "div", 49),
            m._UZ(2, "ion-icon", 50),
            m.qZA(),
            m.TgZ(3, "div", 51),
            m.TgZ(4, "h4", 52),
            m._uU(5),
            m.ALo(6, "translate"),
            m.qZA(),
            m.TgZ(7, "p", 53),
            m._uU(8),
            m.ALo(9, "translate"),
            m.qZA(),
            m.qZA(),
            m._UZ(10, "ion-icon", 54),
            m.qZA());
        }
        if (2 & t) {
          const t = e.$implicit,
            n = m.oxw(2);
          (m.xp6(1),
            m.Udp("background", n.crossSellGradient(t)),
            m.xp6(1),
            m.Q6J("name", t.icon),
            m.xp6(3),
            m.Oqu(m.lcZ(6, 5, t.title_key)),
            m.xp6(3),
            m.Oqu(m.lcZ(9, 7, t.description_key)));
        }
      }
      function H(t, e) {
        if (
          (1 & t &&
            (m.TgZ(0, "section", 43),
            m.TgZ(1, "span", 44),
            m._uU(2),
            m.ALo(3, "translate"),
            m.qZA(),
            m.TgZ(4, "h3", 45),
            m._uU(5),
            m.ALo(6, "translate"),
            m.qZA(),
            m.TgZ(7, "div", 46),
            m.YNc(8, G, 11, 9, "button", 47),
            m.qZA(),
            m.qZA()),
          2 & t)
        ) {
          const t = m.oxw();
          (m.Q6J("@crossSellFade", void 0),
            m.xp6(2),
            m.Oqu(m.lcZ(3, 5, "cross_sell.eyebrow")),
            m.xp6(3),
            m.Oqu(m.lcZ(6, 7, "cross_sell.heading")),
            m.xp6(3),
            m.Q6J("ngForOf", t.crossSellItems)(
              "ngForTrackBy",
              t.trackByCrossSellId,
            ));
        }
      }
      const Q = function (t) {
          return { amount: t };
        },
        $ = [
          {
            path: "",
            component: (() => {
              class t {
                constructor(t, e, n, i, o, r, c, s) {
                  ((this.route = t),
                    (this.navCtrl = e),
                    (this._utilsService = n),
                    (this._userService = i),
                    (this._analyticsService = o),
                    (this._translate = r),
                    (this._actionSheetCtrl = c),
                    (this._crossSellService = s),
                    (this.userProfile = null),
                    (this.total = 0),
                    (this.orderId = null),
                    (this.currency = ""),
                    (this.currency_symbol = ""),
                    (this.recipientName = ""),
                    (this.recipientPhone = ""),
                    (this.carrier = ""),
                    (this.country = ""),
                    (this.recipients = []),
                    (this.paymentCompletedAnimation = null),
                    (this.showPhoneCapture = !1),
                    (this.showNextSteps = !1),
                    (this.phoneCaptureCountry = "us"),
                    (this.crossSellItems = []),
                    (this.showCrossSell = !1),
                    (this.crossSellShownTracked = !1),
                    this.route.queryParams.subscribe((t) =>
                      (0, a.mG)(this, void 0, void 0, function* () {
                        ((this.total = t.total ? t.total : 0),
                          (this.orderId = t.orderId ? t.orderId : null),
                          (this.recipientName = t.recipientName
                            ? String(t.recipientName)
                            : ""),
                          (this.recipientPhone = t.recipientPhone
                            ? String(t.recipientPhone)
                            : ""),
                          (this.carrier = t.carrier ? String(t.carrier) : ""),
                          (this.country = t.country
                            ? String(t.country).toLowerCase()
                            : ""),
                          (this.recipients = this.parseRecipients(
                            t.recipients,
                          )),
                          this.total
                            ? (this._utilsService.getConfig().subscribe((t) => {
                                ((this.currency = t.currency),
                                  (this.currency_symbol = t.currency_symbol));
                              }),
                              this._userService
                                .getUserProfileData()
                                .subscribe((t) => {
                                  ((this.userProfile = t.data),
                                    this.evaluatePhoneCapture());
                                }))
                            : yield this.navCtrl.navigateBack("home"));
                      }),
                    ));
                }
                ionViewDidEnter() {
                  if (this.ionContent)
                    try {
                      this.ionContent.scrollToTop(0);
                    } catch (t) {}
                  (this.showPaymentCompletedAnimation(),
                    this.launchConfetti(),
                    this._analyticsService.setFirebaseScreenName(
                      "payment_completed",
                      "PaymentCompletedPage",
                    ),
                    this._analyticsService.logFirebaseEvent(
                      this._analyticsService.CUSTOM_EVENTS
                        .RR_PAGE_VIEW_PAYMENT_COMPLETED,
                    ),
                    this._analyticsService.logFacebookEvent(
                      this._analyticsService.FACEBOOK_EVENTS
                        .PURCHASE_CONFIRMATION_VIEWED,
                      {
                        transaction_id: this.orderId || "",
                        transaction_type: "topup",
                        fb_currency: this.currency || "USD",
                        _valueToSum: Number(this.total) || 0,
                      },
                    ),
                    this.loadCrossSell());
                }
                loadCrossSell() {
                  this._crossSellService
                    .getSuggestions({
                      trigger: "topup_success",
                      amount: Number(this.total) || void 0,
                    })
                    .subscribe((t) => {
                      ((this.crossSellItems = t || []),
                        this.crossSellItems.length &&
                          ((this.showCrossSell = !0),
                          this.trackCrossSellShown()));
                    });
                }
                trackCrossSellShown() {
                  if (!this.crossSellShownTracked) {
                    this.crossSellShownTracked = !0;
                    try {
                      this._analyticsService.logFirebaseEvent(
                        this._analyticsService.CUSTOM_EVENTS
                          .RR_CROSS_SELL_SHOWN,
                        {
                          trigger: "topup_success",
                          item_ids: this.crossSellItems
                            .map((t) => t.id)
                            .join(","),
                        },
                      );
                    } catch (t) {}
                  }
                }
                onCrossSellTap(t) {
                  if (t && t.route) {
                    try {
                      this._analyticsService.logFirebaseEvent(
                        this._analyticsService.CUSTOM_EVENTS
                          .RR_CROSS_SELL_CLICKED,
                        { trigger: "topup_success", target_product: t.id },
                      );
                    } catch (e) {}
                    this.navCtrl.navigateRoot(t.route);
                  }
                }
                trackByCrossSellId(t, e) {
                  return e ? e.id : String(t);
                }
                crossSellGradient(t) {
                  const e =
                    t && t.gradient ? t.gradient : ["#6466E9", "#8B5CF6"];
                  return `linear-gradient(135deg, ${e[0]} 0%, ${e[1]} 100%)`;
                }
                showPaymentCompletedAnimation() {
                  const t = this;
                  this.paymentCompletedAnimation ||
                    setTimeout(function () {
                      t.paymentCompletedAnimation = lottie.loadAnimation({
                        container: document.getElementById(
                          "payment-completed-animation",
                        ),
                        renderer: "svg",
                        loop: !1,
                        autoplay: !0,
                        path: "../../../assets/animations/payment_completed.json",
                      });
                    }, 100);
                }
                launchConfetti() {
                  const t = "rr_first_purchase_celebrated";
                  localStorage.getItem(t) ||
                    window.matchMedia("(prefers-reduced-motion: reduce)")
                      .matches ||
                    (localStorage.setItem(t, "1"),
                    setTimeout(() => {
                      g({
                        particleCount: 60,
                        spread: 55,
                        origin: { y: 0.65 },
                        colors: ["#6466E9", "#ffd700", "#ffffff", "#2dd36f"],
                        disableForReducedMotion: !0,
                      });
                    }, 600));
                }
                evaluatePhoneCapture() {
                  !this.userProfile ||
                    (this.revealNextSteps(),
                    !this.userProfile.phone &&
                      ((this.phoneCaptureCountry = (
                        this.userProfile.country_code || "us"
                      ).toLowerCase()),
                      setTimeout(() => {
                        this.showPhoneCapture = !0;
                      }, 400)));
                }
                revealNextSteps() {
                  setTimeout(() => {
                    this.showNextSteps = !0;
                  }, 400);
                }
                get isMultiRecipient() {
                  return !!(this.recipients && this.recipients.length > 1);
                }
                get displayCountry() {
                  if (this.country) return this.country;
                  if (this.recipients && this.recipients.length) {
                    if (
                      this.recipients.every(
                        (t) =>
                          t.country && t.country === this.recipients[0].country,
                      )
                    )
                      return this.recipients[0].country;
                    const t = this.recipients.find((t) => !!t.country);
                    return t ? t.country : "";
                  }
                  return "";
                }
                get recipientSubtitle() {
                  const t = [];
                  return (
                    this.carrier && t.push(this.carrier),
                    this.recipientPhone &&
                      this.recipientPhone !== this.recipientName &&
                      t.push(this.recipientPhone),
                    t.join(" \xb7 ")
                  );
                }
                onPhoneCaptureSuccess(t) {
                  (this.userProfile &&
                    t &&
                    t.userPhoneNumber &&
                    (this.userProfile.phone = t.userPhoneNumber),
                    this.showPhoneVerifiedToast(),
                    setTimeout(() => {
                      this.showPhoneCapture = !1;
                    }, 350));
                }
                showPhoneVerifiedToast() {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    try {
                      const t =
                        '<ion-icon name="checkmark-circle"></ion-icon> ' +
                        this._translate.instant("phone_capture.verified_toast");
                      yield this._utilsService.showToast("top", t, [], 2600);
                    } catch (t) {}
                  });
                }
                onPhoneCaptureSkip() {
                  this.showPhoneCapture = !1;
                }
                get firstName() {
                  if (!this.userProfile) return "";
                  const t = String(
                    this.userProfile.name ||
                      this.userProfile.full_name ||
                      this.userProfile.first_name ||
                      "",
                  ).trim();
                  if (!t) return "";
                  const e = t.split(/\s+/)[0];
                  return e.charAt(0).toUpperCase() + e.slice(1).toLowerCase();
                }
                get formattedAmount() {
                  const t = Number(this.total) || 0;
                  return `${this.currency_symbol}${t.toFixed(2)} ${this.currency}`.trim();
                }
                get titleKey() {
                  return this.firstName
                    ? "payment_completed_page.ready_personal"
                    : "payment_completed_page.ready";
                }
                get amountSentKey() {
                  return "payment_completed_page.recharge_sent";
                }
                get primaryCtaKey() {
                  return "payment_completed_page.view_topup";
                }
                onPrimaryCta() {
                  this.goToTopupHistory();
                }
                goToTopupHistory() {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    yield this.navCtrl.navigateRoot("topup-contact", {
                      queryParams: { type: "MOBILE", view: "history" },
                    });
                  });
                }
                get recipientFirstName() {
                  if (!this.recipientName) return "";
                  const t = this.recipientName.trim().split(/\s+/)[0];
                  return t
                    ? t.charAt(0).toUpperCase() + t.slice(1).toLowerCase()
                    : "";
                }
                get canNotifyRecipient() {
                  return (
                    !!(this.recipients && this.recipients.length > 0) ||
                    !(!this.recipientPhone && !this.recipientName)
                  );
                }
                get notifyTitleKey() {
                  return this.recipients && this.recipients.length > 1
                    ? "payment_completed_page.notify_card_title_multiple"
                    : this.recipientFirstName
                      ? "payment_completed_page.notify_card_title_with_name"
                      : "payment_completed_page.notify_card_title_default";
                }
                notifyRecipient() {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    if (this.recipients && this.recipients.length > 1)
                      return void (yield this.openRecipientPickerSheet());
                    const t = (this.recipients && this.recipients[0]) || {
                      name: this.recipientName,
                      phone: this.recipientPhone,
                      carrier: this.carrier,
                      amount: Number(this.total) || 0,
                      currency: this.currency,
                    };
                    yield this.shareToRecipient(t);
                  });
                }
                openRecipientPickerSheet() {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    const t = this.recipients.map((t) => {
                        const e =
                          `${this.currency_symbol}${(Number(t.amount) || 0).toFixed(2)} ${t.currency || ""}`.trim();
                        return t.name
                          ? `${t.name} \u2014 ${e}`
                          : `${t.phone || ""} \u2014 ${e}`;
                      }),
                      e = this._translate.instant(
                        "payment_completed_page.notify_picker_cancel",
                      ),
                      n = this._translate.instant(
                        "payment_completed_page.notify_picker_header",
                      );
                    if (p.Capacitor.isNativePlatform())
                      try {
                        const i = yield d.showActions({
                            title: n,
                            options: [
                              ...t.map((t) => ({ title: t, style: u.Default })),
                              { title: e, style: u.Cancel },
                            ],
                          }),
                          o = null == i ? void 0 : i.index;
                        "number" == typeof o &&
                          o >= 0 &&
                          o < this.recipients.length &&
                          (yield this.shareToRecipient(this.recipients[o]));
                      } catch (i) {}
                    else
                      try {
                        const i = this.recipients.map((e, n) => ({
                          text: t[n],
                          handler: () => {
                            this.shareToRecipient(e);
                          },
                        }));
                        (i.push({ text: e, handler: () => !0 }),
                          yield (yield this._actionSheetCtrl.create({
                            header: n,
                            buttons: i,
                            cssClass: "pc-recipient-picker",
                          })).present());
                      } catch (i) {}
                  });
                }
                shareToRecipient(t) {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    try {
                      const { value: n } = yield l.m.canShare();
                      if (!n) return;
                      const i =
                          null != t.amount
                            ? `${this.currency_symbol}${(Number(t.amount) || 0).toFixed(2)} ${t.currency || this.currency || ""}`.trim()
                            : this.formattedAmount,
                        o = this._translate.instant(
                          "payment_completed_page.notify_share_text",
                          {
                            amount: i,
                            carrier: t.carrier || "",
                            phone: t.phone || "",
                          },
                        ),
                        r = this._translate.instant(
                          "payment_completed_page.notify_share_title",
                        );
                      yield l.m.share({ title: r, dialogTitle: r, text: o });
                      try {
                        this._analyticsService.logFirebaseEvent(
                          "rr_notify_recipient",
                        );
                      } catch (e) {}
                    } catch (n) {}
                  });
                }
                parseRecipients(t) {
                  if (!t) return [];
                  try {
                    const e = "string" == typeof t ? JSON.parse(t) : t;
                    return Array.isArray(e)
                      ? e.map((t) => ({
                          name: (null == t ? void 0 : t.name)
                            ? String(t.name)
                            : "",
                          phone: (null == t ? void 0 : t.phone)
                            ? String(t.phone)
                            : "",
                          carrier: (null == t ? void 0 : t.carrier)
                            ? String(t.carrier)
                            : "",
                          amount: Number(null == t ? void 0 : t.amount) || 0,
                          currency: (null == t ? void 0 : t.currency)
                            ? String(t.currency)
                            : "",
                          country: (null == t ? void 0 : t.country)
                            ? String(t.country).toLowerCase()
                            : "",
                        }))
                      : [];
                  } catch (e) {
                    return [];
                  }
                }
              }
              return (
                (t.ɵfac = function (e) {
                  return new (e || t)(
                    m.Y36(s.gz),
                    m.Y36(c.SH),
                    m.Y36(f.F),
                    m.Y36(_.K),
                    m.Y36(b.y),
                    m.Y36(r.sK),
                    m.Y36(c.BX),
                    m.Y36(k),
                  );
                }),
                (t.ɵcmp = m.Xpm({
                  type: t,
                  selectors: [["app-topup-payment-completed"]],
                  viewQuery: function (t, e) {
                    if ((1 & t && m.Gf(c.W2, 5), 2 & t)) {
                      let t;
                      m.iGM((t = m.CRH())) && (e.ionContent = t.first);
                    }
                  },
                  decls: 24,
                  vars: 22,
                  consts: [
                    ["class", "pc-header-bar", 4, "ngIf"],
                    [1, "pc-content", 3, "scrollY"],
                    [
                      "menu",
                      "main-content",
                      "auto-hide",
                      "false",
                      1,
                      "floating-menu-btn",
                    ],
                    ["src", "assets/imgs/menu_outline.svg"],
                    [1, "pc-wrap"],
                    [1, "pc-hero"],
                    [1, "pc-animation-wrap"],
                    ["id", "payment-completed-animation"],
                    [1, "pc-title"],
                    [1, "pc-amount"],
                    ["class", "pc-confirmation", 4, "ngIf"],
                    ["class", "pc-recharge-card", 4, "ngIf"],
                    ["class", "phone-capture-slot", 4, "ngIf"],
                    [
                      "class",
                      "pc-notify-card",
                      "type",
                      "button",
                      3,
                      "click",
                      4,
                      "ngIf",
                    ],
                    ["class", "cs-strip", 4, "ngIf"],
                    [1, "pc-footer"],
                    [1, "actions-container"],
                    [1, "custom-btn", "custom-blue-btn", 3, "click"],
                    [1, "pc-header-bar"],
                    ["slot", "start"],
                    ["menu", "main-content", 1, "menu-btn"],
                    [1, "pc-confirmation"],
                    [1, "pc-recharge-card"],
                    [1, "pc-recharge-brand"],
                    [1, "pc-recharge-icon"],
                    ["class", "pc-recharge-flag", 4, "ngIf", "ngIfElse"],
                    ["iconTpl", ""],
                    [1, "pc-recharge-info"],
                    [1, "pc-recharge-name"],
                    ["class", "pc-recharge-sub", 4, "ngIf"],
                    [1, "pc-recharge-total-row"],
                    [1, "pc-recharge-total-label"],
                    [1, "pc-recharge-total-amount"],
                    [1, "pc-recharge-flag"],
                    ["name", "phone-portrait-outline"],
                    [1, "pc-recharge-sub"],
                    [1, "phone-capture-slot"],
                    [
                      "source",
                      "payment_completed",
                      "titleKey",
                      "phone_capture.title",
                      "subtitleKey",
                      "phone_capture.subtitle",
                      3,
                      "countryCode",
                      "canSkip",
                      "success",
                      "skip",
                    ],
                    ["type", "button", 1, "pc-notify-card", 3, "click"],
                    [1, "pc-notify-icon"],
                    ["name", "chatbubble-ellipses"],
                    [1, "pc-notify-text"],
                    ["name", "chevron-forward", 1, "pc-notify-chevron"],
                    [1, "cs-strip"],
                    [1, "cs-strip-eyebrow"],
                    [1, "cs-strip-title"],
                    [1, "cs-strip-track"],
                    [
                      "class",
                      "cs-card",
                      "type",
                      "button",
                      3,
                      "click",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    ["type", "button", 1, "cs-card", 3, "click"],
                    [1, "cs-card-icon"],
                    [3, "name"],
                    [1, "cs-card-text"],
                    [1, "cs-card-title"],
                    [1, "cs-card-desc"],
                    ["name", "chevron-forward", 1, "cs-card-chevron"],
                  ],
                  template: function (t, e) {
                    (1 & t &&
                      (m.YNc(0, L, 5, 0, "ion-header", 0),
                      m.TgZ(1, "ion-content", 1),
                      m.TgZ(2, "ion-menu-button", 2),
                      m._UZ(3, "ion-icon", 3),
                      m.qZA(),
                      m.TgZ(4, "div", 4),
                      m.TgZ(5, "div", 5),
                      m.TgZ(6, "div", 6),
                      m._UZ(7, "div", 7),
                      m.qZA(),
                      m.TgZ(8, "h1", 8),
                      m._uU(9),
                      m.ALo(10, "translate"),
                      m.qZA(),
                      m.TgZ(11, "p", 9),
                      m._uU(12),
                      m.ALo(13, "translate"),
                      m.qZA(),
                      m.YNc(14, z, 5, 4, "p", 10),
                      m.qZA(),
                      m.YNc(15, D, 17, 12, "div", 11),
                      m.YNc(16, j, 2, 3, "div", 12),
                      m.YNc(17, K, 11, 9, "button", 13),
                      m.YNc(18, H, 9, 9, "section", 14),
                      m.qZA(),
                      m.qZA(),
                      m.TgZ(19, "ion-footer", 15),
                      m.TgZ(20, "div", 16),
                      m.TgZ(21, "ion-button", 17),
                      m.NdJ("click", function () {
                        return e.onPrimaryCta();
                      }),
                      m._uU(22),
                      m.ALo(23, "translate"),
                      m.qZA(),
                      m.qZA(),
                      m.qZA()),
                      2 & t &&
                        (m.Q6J("ngIf", !1),
                        m.xp6(1),
                        m.Q6J("scrollY", !0),
                        m.xp6(8),
                        m.hij(
                          " ",
                          m.xi3(10, 10, e.titleKey, m.VKq(18, V, e.firstName)),
                          " ",
                        ),
                        m.xp6(3),
                        m.hij(
                          " ",
                          m.xi3(
                            13,
                            13,
                            e.amountSentKey,
                            m.VKq(20, Q, e.formattedAmount),
                          ),
                          " ",
                        ),
                        m.xp6(2),
                        m.Q6J(
                          "ngIf",
                          null == e.userProfile ? null : e.userProfile.email,
                        ),
                        m.xp6(1),
                        m.Q6J("ngIf", !e.isMultiRecipient),
                        m.xp6(1),
                        m.Q6J("ngIf", e.showPhoneCapture),
                        m.xp6(1),
                        m.Q6J(
                          "ngIf",
                          e.showNextSteps &&
                            e.canNotifyRecipient &&
                            !e.showPhoneCapture,
                        ),
                        m.xp6(1),
                        m.Q6J(
                          "ngIf",
                          e.showCrossSell && e.crossSellItems.length,
                        ),
                        m.xp6(4),
                        m.hij(
                          " ",
                          m.lcZ(23, 16, e.primaryCtaKey),
                          " \u2192 ",
                        )));
                  },
                  directives: [
                    i.O5,
                    c.W2,
                    c.fG,
                    c.gu,
                    c.fr,
                    c.YG,
                    c.Gu,
                    c.sr,
                    c.Sm,
                    U,
                    i.sg,
                  ],
                  pipes: [r.X$, R.W],
                  styles: [
                    '@charset "UTF-8";[_nghost-%COMP%]{--pc-bg: #fafbfd;--pc-brand: var(--ion-color-primary, #6466e9);--pc-brand-shadow: 0 8px 20px rgba(100, 102, 233, .28)}.pc-header-bar[_ngcontent-%COMP%]   ion-toolbar[_ngcontent-%COMP%]{--background: var(--pc-bg);--border-width: 0 !important;--border-color: transparent}.pc-header-bar[_ngcontent-%COMP%]   .menu-btn[_ngcontent-%COMP%]{--color: var(--ion-color-dark)}.pc-content[_ngcontent-%COMP%]{--background: var(--pc-bg);--padding-start: 20px;--padding-end: 20px;--padding-top: 8px;--padding-bottom: 0}.pc-wrap[_ngcontent-%COMP%]{display:flex;flex-direction:column;min-height:100%;padding:10px 0 16px;box-sizing:border-box}.pc-hero[_ngcontent-%COMP%]{text-align:center;padding:0;margin-bottom:1em}.pc-animation-wrap[_ngcontent-%COMP%]{display:inline-block;margin:0 auto;position:relative;isolation:isolate}.pc-animation-wrap[_ngcontent-%COMP%]:before{content:"";position:absolute;inset:-40%;background:radial-gradient(circle,rgba(100,102,233,.22) 0%,rgba(100,102,233,0) 65%);z-index:-1;pointer-events:none}#payment-completed-animation[_ngcontent-%COMP%]{width:104px;height:104px;display:inline-block}.pc-title[_ngcontent-%COMP%]{font-size:22px;font-weight:800;color:var(--pc-brand);margin:4px 0 6px;letter-spacing:-.3px;line-height:1.15}.pc-amount[_ngcontent-%COMP%]{font-size:15px;font-weight:600;color:var(--ion-color-dark);margin:0 0 6px;line-height:1.3}.pc-confirmation[_ngcontent-%COMP%]{font-size:12px;color:#6a7386;color:var(--ion-color-gray-alt, #6a7386);margin:0 0 8px;line-height:1.35;padding:0 4px}.pc-confirmation[_ngcontent-%COMP%]   strong[_ngcontent-%COMP%]{display:block;margin-top:2px;font-weight:600;color:var(--ion-color-dark);word-break:break-all}.phone-capture-slot[_ngcontent-%COMP%]{margin:.5em 0 0;text-align:left;animation:pc-slot-slide-up .38s cubic-bezier(.22,1,.36,1) both}.pc-recharge-card[_ngcontent-%COMP%]{margin:24px 0 0;background:#ffffff;border-radius:16px;border:1px solid #E9ECF4;box-shadow:0 1px 6px #0000000d;padding:16px;display:flex;flex-direction:column;grid-gap:14px;gap:14px;text-align:left;animation:pc-slot-slide-up .38s cubic-bezier(.22,1,.36,1) both}.pc-recharge-brand[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:14px;gap:14px}.pc-recharge-icon[_ngcontent-%COMP%]{flex:0 0 56px;width:56px;height:56px;border-radius:50%;background-color:#f8f9fc;border:1px solid #E9ECF4;display:grid;place-items:center;overflow:hidden}.pc-recharge-icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:26px;color:var(--pc-brand)}.pc-recharge-icon--flag[_ngcontent-%COMP%]{background-color:#fff}.pc-recharge-flag[_ngcontent-%COMP%]{font-size:34px;line-height:1;display:inline-block}.pc-recharge-info[_ngcontent-%COMP%]{flex:1;display:flex;flex-direction:column;grid-gap:2px;gap:2px;min-width:0}.pc-recharge-name[_ngcontent-%COMP%]{font-size:16px;font-weight:700;color:#1d1f28;white-space:nowrap;overflow:hidden;text-overflow:ellipsis}.pc-recharge-sub[_ngcontent-%COMP%]{font-size:12px;color:#6a7386;color:var(--ion-color-gray-alt, #6a7386);white-space:nowrap;overflow:hidden;text-overflow:ellipsis}.pc-recharge-total-row[_ngcontent-%COMP%]{display:flex;justify-content:space-between;align-items:baseline;grid-gap:12px;gap:12px;padding-top:12px;border-top:1px solid #E9ECF4}.pc-recharge-total-label[_ngcontent-%COMP%]{font-size:13px;font-weight:600;color:#6a7386;color:var(--ion-color-darkgray-alt, #6a7386);text-transform:uppercase;letter-spacing:.04em}.pc-recharge-total-amount[_ngcontent-%COMP%]{font-size:16px;font-weight:800;color:var(--pc-brand);letter-spacing:-.01em}.pc-notify-card[_ngcontent-%COMP%]{-moz-appearance:none;appearance:none;-webkit-appearance:none;margin:12px 0 0;padding:14px;width:100%;border:1px solid rgba(100,102,233,.14);border-radius:16px;background:#ffffff;box-shadow:0 4px 14px #0f1f440d;color:#1d1f28;display:flex;align-items:center;grid-gap:12px;gap:12px;text-align:left;cursor:pointer;position:relative;overflow:hidden;animation:pc-slot-slide-up .38s cubic-bezier(.22,1,.36,1) 80ms both;transition:transform .14s ease,box-shadow .2s ease}.pc-notify-card[_ngcontent-%COMP%]:active{transform:scale(.985);box-shadow:0 2px 8px #0f1f440a}.pc-notify-icon[_ngcontent-%COMP%]{width:38px;height:38px;border-radius:10px;background:#eef0ff;display:grid;place-items:center;flex-shrink:0}.pc-notify-icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:var(--pc-brand)}.pc-notify-text[_ngcontent-%COMP%]{flex:1;min-width:0}.pc-notify-text[_ngcontent-%COMP%]   h4[_ngcontent-%COMP%]{margin:0;font-size:14px;font-weight:700;color:#1d1f28;line-height:1.25;letter-spacing:-.1px}.pc-notify-text[_ngcontent-%COMP%]   p[_ngcontent-%COMP%]{margin:2px 0 0;font-size:12px;font-weight:500;color:#6a7386;line-height:1.35}.pc-notify-chevron[_ngcontent-%COMP%]{font-size:18px;color:#b9bccf;flex-shrink:0}@keyframes pc-slot-slide-up{0%{opacity:0;transform:translateY(16px)}to{opacity:1;transform:translateY(0)}}.pc-footer[_ngcontent-%COMP%]{--background: var(--pc-bg);background:var(--pc-bg)}.cs-strip[_ngcontent-%COMP%]{margin:28px 0 6px;padding:0}.cs-strip-eyebrow[_ngcontent-%COMP%]{display:block;margin:0 0 6px 4px;font-size:11px;font-weight:700;letter-spacing:.8px;text-transform:uppercase;color:#8b94a8}.cs-strip-title[_ngcontent-%COMP%]{margin:0 0 12px 4px;font-size:15px;font-weight:600;color:#1a1d2e;letter-spacing:-.1px}.cs-strip-track[_ngcontent-%COMP%]{display:flex;grid-gap:10px;gap:10px;overflow-x:auto;overflow-y:hidden;scroll-snap-type:x mandatory;-webkit-overflow-scrolling:touch;padding:2px 4px 12px;margin:0 -4px;scrollbar-width:none}.cs-strip-track[_ngcontent-%COMP%]::-webkit-scrollbar{display:none}.cs-card[_ngcontent-%COMP%]{flex:0 0 auto;width:280px;min-height:88px;scroll-snap-align:start;text-align:left;padding:12px 14px;border-radius:16px;background:#ffffff;border:1px solid rgba(15,31,68,.06);box-shadow:0 2px 8px #0f1f440d;transition:transform .14s ease,box-shadow .14s ease;display:flex;align-items:center;grid-gap:12px;gap:12px}.cs-card[_ngcontent-%COMP%]:active{transform:scale(.985);box-shadow:0 1px 4px #0f1f4414}.cs-card-icon[_ngcontent-%COMP%]{width:40px;height:40px;border-radius:11px;display:grid;place-items:center;flex-shrink:0;box-shadow:0 4px 10px #0f1f441f}.cs-card-icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{color:#fff;font-size:20px}.cs-card-text[_ngcontent-%COMP%]{flex:1;min-width:0}.cs-card-title[_ngcontent-%COMP%]{margin:0 0 3px;font-size:14px;font-weight:700;color:#1a1d2e;line-height:1.25;display:-webkit-box;-webkit-line-clamp:2;-webkit-box-orient:vertical;overflow:hidden;word-break:break-word}.cs-card-desc[_ngcontent-%COMP%]{margin:0;font-size:12px;color:#5f6a85;line-height:1.35;display:-webkit-box;-webkit-line-clamp:2;-webkit-box-orient:vertical;overflow:hidden;word-break:break-word}.cs-card-chevron[_ngcontent-%COMP%]{color:#a8b0c4;font-size:16px;flex-shrink:0}',
                  ],
                  data: {
                    animation: [
                      (0, h.X$)("phoneCaptureAnim", [
                        (0, h.eR)(":leave", [
                          (0, h.oB)({
                            opacity: 1,
                            transform: "translateY(0) scale(1)",
                            maxHeight: "600px",
                            marginTop: "14px",
                            overflow: "hidden",
                          }),
                          (0, h.jt)(
                            "520ms cubic-bezier(0.22, 1.0, 0.36, 1.0)",
                            (0, h.oB)({
                              opacity: 0,
                              transform: "translateY(-16px) scale(0.94)",
                              maxHeight: "0",
                              marginTop: "0",
                            }),
                          ),
                        ]),
                      ]),
                      (0, h.X$)("crossSellFade", [
                        (0, h.eR)(":enter", [
                          (0, h.oB)({
                            opacity: 0,
                            transform: "translateY(12px)",
                          }),
                          (0, h.jt)(
                            "420ms cubic-bezier(0.22, 1.0, 0.36, 1.0)",
                            (0, h.oB)({
                              opacity: 1,
                              transform: "translateY(0)",
                            }),
                          ),
                        ]),
                      ]),
                    ],
                  },
                })),
                t
              );
            })(),
          },
        ];
      let X = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = m.oAB({ type: t })),
          (t.ɵinj = m.cJS({ imports: [[s.Bz.forChild($)], s.Bz] })),
          t
        );
      })();
      var W = n(89039);
      let tt = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = m.oAB({ type: t })),
          (t.ɵinj = m.cJS({
            imports: [[i.ez, o.u5, o.UX, r.aw, c.Pc, M.J7, W.o]],
          })),
          t
        );
      })();
      var et = n(22522);
      let nt = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = m.oAB({ type: t })),
          (t.ɵinj = m.cJS({
            imports: [[i.ez, o.u5, r.aw, c.Pc, X, tt, et.D]],
          })),
          t
        );
      })();
    },
  },
]);
