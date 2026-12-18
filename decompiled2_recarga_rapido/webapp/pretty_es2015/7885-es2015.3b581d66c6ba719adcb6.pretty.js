"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [7885],
  {
    37885: function (t, e, i) {
      (i.r(e),
        i.d(e, {
          StepOnePageModule: function () {
            return S;
          },
        }));
      var n = i(38583),
        o = i(3679),
        r = i(5469),
        a = i(94490),
        s = i(34481),
        c = i(97582),
        l = i(88720),
        u = i(77668),
        g = i(71155),
        h = i(75489),
        p = i(88270),
        d = i(48129),
        m = i(52165);
      const f = ["turnstileContainer"];
      function _(t, e) {
        (1 & t &&
          (l.TgZ(0, "p", 27),
          l._UZ(1, "ion-icon", 28),
          l._uU(2),
          l.ALo(3, "translate"),
          l.qZA()),
          2 & t &&
            (l.xp6(2),
            l.hij(" ", l.lcZ(3, 1, "forgot_page.must_write_email"), " ")));
      }
      function v(t, e) {
        if (
          (1 & t &&
            (l.TgZ(0, "p", 32), l._UZ(1, "ion-icon", 28), l._uU(2), l.qZA()),
          2 & t)
        ) {
          const t = l.oxw(2);
          (l.xp6(2), l.hij(" ", t.captchaErrorMsg, " "));
        }
      }
      function Z(t, e) {
        if (
          (1 & t &&
            (l.TgZ(0, "ion-row", 29),
            l._UZ(1, "div", null, 30),
            l.YNc(3, v, 3, 1, "p", 31),
            l.qZA()),
          2 & t)
        ) {
          const t = l.oxw();
          (l.xp6(3), l.Q6J("ngIf", t.captchaErrorMsg));
        }
      }
      function b(t, e) {
        if (1 & t) {
          const t = l.EpF();
          (l.TgZ(0, "ion-fab", 33),
            l.TgZ(1, "ion-fab-button", 34),
            l.NdJ("click", function () {
              return (l.CHM(t), l.oxw().goToSupportChat());
            }),
            l._UZ(2, "img", 35),
            l.qZA(),
            l.qZA());
        }
      }
      const x = [
        {
          path: "",
          component: (() => {
            class t {
              constructor(t, e, i, n, r, a, s, l, u, g, h, p) {
                ((this.navCtrl = t),
                  (this.platform = e),
                  (this.formBuilder = i),
                  (this.menuCtrl = n),
                  (this.device = r),
                  (this._translate = a),
                  (this._languageService = s),
                  (this.authService = l),
                  (this._utilsService = u),
                  (this._analyticsService = g),
                  (this._turnstileService = h),
                  (this.zone = p),
                  (this.loading = null),
                  (this.hiddenChat = !1),
                  (this.captchaRequired = !1),
                  (this.captchaToken = null),
                  (this.captchaErrorMsg = null),
                  (this.turnstileContainerEl = null),
                  (this.isSubmitting = !1),
                  (this.onResumeEvent = null),
                  (this.emailForm = this.formBuilder.group({
                    email: ["", [o.kI.required, o.kI.email]],
                  })),
                  (this.onResumeEvent = this.platform.resume.subscribe(() =>
                    (0, c.mG)(this, void 0, void 0, function* () {
                      this.zone.run(() => {
                        this.checkIsCaptchaRequired();
                      });
                    }),
                  )));
              }
              set turnstileContainer(t) {
                ((this.turnstileContainerEl = t || null),
                  t &&
                    this.captchaRequired &&
                    !this.captchaToken &&
                    this.renderTurnstile());
              }
              ionViewWillEnter() {
                this.checkIsCaptchaRequired();
              }
              ionViewDidEnter() {
                (this._analyticsService.logFirebaseEvent(
                  this._analyticsService.CUSTOM_EVENTS
                    .RR_PAGE_VIEW_FORGOT_PASSWORD_1,
                ),
                  this._analyticsService.setFirebaseScreenName(
                    "forgot_password/step-one",
                    "StepOnePage",
                  ));
              }
              ngOnDestroy() {
                (this.onResumeEvent.unsubscribe(),
                  this._turnstileService.remove());
              }
              onLanguageSelection() {
                return this._languageService.languageSelection();
              }
              getLanguageSelected() {
                return this._languageService.getLanguage();
              }
              requestNewPassword() {
                return (0, c.mG)(this, void 0, void 0, function* () {
                  !this.isSubmitting &&
                    this.validateCaptcha() &&
                    ((this.isSubmitting = !0),
                    yield this._utilsService.showLoading(),
                    this.authService
                      .requestNewPassword(
                        {
                          emailData: {
                            email: this.emailForm.controls.email.value,
                          },
                        },
                        this._languageService.getLanguage(),
                        this.captchaToken,
                        this.getDeviceFingerprint(),
                      )
                      .subscribe(
                        (t) => {
                          ((this.isSubmitting = !1),
                            this._utilsService.dismissLoading(),
                            this.navCtrl.navigateForward(
                              "/forgot-password/step-two",
                              {
                                queryParams: {
                                  email: this.emailForm.controls.email.value,
                                },
                              },
                            ));
                        },
                        (t) =>
                          (0, c.mG)(this, void 0, void 0, function* () {
                            ((this.isSubmitting = !1),
                              this._utilsService.dismissLoading(),
                              this.resetTurnstile(),
                              this.checkIsCaptchaRequired(),
                              t.error.error_code
                                ? yield this._utilsService.showErrorAlert(
                                    this._translate.instant(
                                      "forgot_page." + t.error.error_code,
                                    ),
                                    "ERROR",
                                    !0,
                                  )
                                : yield this._utilsService.showErrorAlert(
                                    this._translate.instant(
                                      "forgot_page.err_alert_msg_1",
                                    ) +
                                      this.emailForm.controls.email.value +
                                      " </strong>",
                                  ));
                          }),
                      ));
                });
              }
              goBack() {
                this.goToLoginPage();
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
              checkIsCaptchaRequired() {
                this.authService.isCaptchaRequired().subscribe((t) => {
                  this.captchaRequired = t.require_turnstile;
                });
              }
              validateCaptcha() {
                return (
                  (this.captchaErrorMsg = null),
                  !(
                    this.captchaRequired &&
                    !this.captchaToken &&
                    ((this.captchaErrorMsg = this._translate.instant(
                      "login_page.captcha_error_msg",
                    )),
                    1)
                  )
                );
              }
              renderTurnstile() {
                !this.turnstileContainerEl ||
                  this._turnstileService.render(
                    this.turnstileContainerEl.nativeElement,
                    (t) => {
                      ((this.captchaToken = t), (this.captchaErrorMsg = null));
                    },
                  );
              }
              getDeviceFingerprint() {
                const t = [
                  this.platform.platforms().join(","),
                  this.device.uuid || "",
                  this.device.model || "",
                  this.device.platform || "",
                  this.device.version || "",
                  this.device.manufacturer || "",
                  navigator.userAgent || "",
                ];
                try {
                  return btoa(
                    unescape(encodeURIComponent(t.join("|"))),
                  ).substring(0, 512);
                } catch (e) {
                  return "";
                }
              }
              resetTurnstile() {
                ((this.captchaToken = null), this._turnstileService.reset());
              }
            }
            return (
              (t.ɵfac = function (e) {
                return new (e || t)(
                  l.Y36(a.SH),
                  l.Y36(a.t4),
                  l.Y36(o.qu),
                  l.Y36(a._q),
                  l.Y36(u.A),
                  l.Y36(r.sK),
                  l.Y36(g.T),
                  l.Y36(h.e),
                  l.Y36(p.F),
                  l.Y36(d.y),
                  l.Y36(m.J),
                  l.Y36(l.R0b),
                );
              }),
              (t.ɵcmp = l.Xpm({
                type: t,
                selectors: [["app-step-one"]],
                viewQuery: function (t, e) {
                  if ((1 & t && l.Gf(f, 5), 2 & t)) {
                    let t;
                    l.iGM((t = l.CRH())) && (e.turnstileContainer = t.first);
                  }
                },
                decls: 46,
                vars: 24,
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
                  [1, "step-one-container"],
                  ["id", "login-title-container"],
                  ["size", "12", 1, "ion-text-center"],
                  [1, "login-title", "pageTitle"],
                  ["size", "12"],
                  [1, "step-container"],
                  ["mode", "ios", 1, "ion-text-wrap", "ion-text-left"],
                  [1, "step_desc"],
                  ["size", "12", 1, "ion-text-left"],
                  [1, "rr-acf-input"],
                  [
                    "type",
                    "email",
                    "inputmode",
                    "email",
                    "enterkeyhint",
                    "go",
                    "autocapitalize",
                    "off",
                    "autocorrect",
                    "off",
                    "spellcheck",
                    "false",
                    "autocomplete",
                    "email",
                    "formControlName",
                    "email",
                    1,
                    "data-input",
                    3,
                    "placeholder",
                    "keyup",
                    "keyup.enter",
                    "ionFocus",
                    "ionBlur",
                  ],
                  ["slot", "start", "src", "../assets/imgs/email.svg"],
                  ["class", "text-error color-danger", 4, "ngIf"],
                  [
                    "class",
                    "ion-justify-content-center ion-align-items-center ion-padding-top",
                    4,
                    "ngIf",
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
                  [1, "text-error", "color-danger"],
                  ["name", "close-circle"],
                  [
                    1,
                    "ion-justify-content-center",
                    "ion-align-items-center",
                    "ion-padding-top",
                  ],
                  ["turnstileContainer", ""],
                  [
                    "class",
                    "text-error",
                    "style",
                    "width: 100%; padding: 0 10px; margin: 5px 0; text-align: left;",
                    4,
                    "ngIf",
                  ],
                  [
                    1,
                    "text-error",
                    2,
                    "width",
                    "100%",
                    "padding",
                    "0 10px",
                    "margin",
                    "5px 0",
                    "text-align",
                    "left",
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
                      return e.emailForm.controls.email.invalid
                        ? null
                        : e.requestNewPassword();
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
                    l.qZA(),
                    l.qZA(),
                    l.qZA(),
                    l.TgZ(32, "ion-row"),
                    l.TgZ(33, "ion-col", 18),
                    l.TgZ(34, "div", 19),
                    l.TgZ(35, "ion-input", 20),
                    l.NdJ("keyup", function (t) {
                      return e._utilsService.onEmailKeyUp(
                        t,
                        e.emailForm,
                        "email",
                      );
                    })("keyup.enter", function () {
                      return e.emailForm.controls.email.invalid
                        ? null
                        : e.requestNewPassword();
                    })("ionFocus", function () {
                      return (e.hiddenChat = !0);
                    })("ionBlur", function () {
                      return (e.hiddenChat = !1);
                    }),
                    l.ALo(36, "translate"),
                    l._UZ(37, "ion-icon", 21),
                    l.qZA(),
                    l.qZA(),
                    l.YNc(38, _, 4, 3, "p", 22),
                    l.qZA(),
                    l.qZA(),
                    l.YNc(39, Z, 4, 1, "ion-row", 23),
                    l.TgZ(40, "ion-row", 24),
                    l.TgZ(41, "ion-col", 14),
                    l.TgZ(42, "ion-button", 25),
                    l._uU(43),
                    l.ALo(44, "translate"),
                    l.qZA(),
                    l.qZA(),
                    l.qZA(),
                    l.qZA(),
                    l.qZA(),
                    l.qZA(),
                    l.YNc(45, b, 3, 0, "ion-fab", 26)),
                    2 & t &&
                      (l.xp6(9),
                      l.Q6J(
                        "src",
                        "assets/imgs/lang_" + e.getLanguageSelected() + ".svg",
                        l.LSH,
                      ),
                      l.xp6(2),
                      l.Oqu(l.lcZ(12, 12, e.getLanguageSelected())),
                      l.xp6(4),
                      l.Q6J("formGroup", e.emailForm),
                      l.xp6(6),
                      l.Oqu(l.lcZ(22, 14, "forgot_page.forgot_password")),
                      l.xp6(6),
                      l.hij(" ", l.lcZ(28, 16, "forgot_page.step_1"), " "),
                      l.xp6(3),
                      l.hij(" ", l.lcZ(31, 18, "forgot_page.step_1_desc"), " "),
                      l.xp6(5),
                      l.s9C("placeholder", l.lcZ(36, 20, "forgot_page.email")),
                      l.xp6(3),
                      l.Q6J(
                        "ngIf",
                        e.emailForm.controls.email.dirty &&
                          !e.emailForm.controls.email.valid,
                      ),
                      l.xp6(1),
                      l.Q6J("ngIf", e.captchaRequired),
                      l.xp6(3),
                      l.Q6J("disabled", e.emailForm.controls.email.invalid),
                      l.xp6(1),
                      l.hij(
                        " ",
                        l.lcZ(44, 22, "forgot_page.recover_password"),
                        " ",
                      ),
                      l.xp6(2),
                      l.Q6J("ngIf", !e.hiddenChat)));
                },
                directives: [
                  a.Gu,
                  a.sr,
                  a.Sm,
                  a.YG,
                  a.gu,
                  a.wd,
                  a.hM,
                  a.BJ,
                  a.Q$,
                  a.W2,
                  o._Y,
                  o.JL,
                  o.sg,
                  a.jY,
                  a.Nd,
                  a.wI,
                  a.yp,
                  a.pK,
                  a.j9,
                  o.JJ,
                  o.u,
                  n.O5,
                  a.IJ,
                  a.W4,
                ],
                pipes: [n.gd, r.X$],
                styles: [
                  "ion-content.auth-content[_ngcontent-%COMP%]{--offset-top: 0px !important}ion-content.auth-content[_ngcontent-%COMP%]::part(scroll){min-height:calc(100dvh - 70px);display:flex;flex-direction:column;justify-content:flex-start;padding-top:clamp(10px,6vh,56px)}.auth-form[_ngcontent-%COMP%]{width:100%}.auth-form[_ngcontent-%COMP%]   ion-grid[_ngcontent-%COMP%]{width:100%;margin:0}@media (max-height: 760px){ion-content.auth-content[_ngcontent-%COMP%]::part(scroll){min-height:auto;justify-content:flex-start;padding-top:12px}}.login-title[_ngcontent-%COMP%]{color:#1e1946;font-weight:700;font-size:28px;margin-bottom:0;margin-top:0!important}#login-title-container[_ngcontent-%COMP%]{display:block;margin-bottom:.8em!important}.step-container[_ngcontent-%COMP%]{width:100%;text-align:center;margin-top:0}.step-container[_ngcontent-%COMP%]   ion-badge[_ngcontent-%COMP%]{background-color:#dce2eb;color:#1e1946;font-size:16px;padding:5px 13px;border-radius:14px}.step_desc[_ngcontent-%COMP%]{margin-top:1em;margin-bottom:1.4em;color:#455876}p.text-error[_ngcontent-%COMP%]{margin-bottom:0}",
                ],
              })),
              t
            );
          })(),
        },
      ];
      let q = (() => {
          class t {}
          return (
            (t.ɵfac = function (e) {
              return new (e || t)();
            }),
            (t.ɵmod = l.oAB({ type: t })),
            (t.ɵinj = l.cJS({ imports: [[s.Bz.forChild(x)], s.Bz] })),
            t
          );
        })(),
        S = (() => {
          class t {}
          return (
            (t.ɵfac = function (e) {
              return new (e || t)();
            }),
            (t.ɵmod = l.oAB({ type: t })),
            (t.ɵinj = l.cJS({ imports: [[n.ez, o.u5, o.UX, r.aw, a.Pc, q]] })),
            t
          );
        })();
    },
  },
]);
