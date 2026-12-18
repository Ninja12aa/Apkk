"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [1172, 6782],
  {
    46782: function (t, e, i) {
      i.d(e, {
        R: function () {
          return o;
        },
      });
      var n = i(85345);
      function o(t) {
        return (e) => e.lift(new s(t));
      }
      class s {
        constructor(t) {
          this.notifier = t;
        }
        call(t, e) {
          const i = new r(t),
            o = (0, n.ft)(this.notifier, new n.IY(i));
          return o && !i.seenValue ? (i.add(o), e.subscribe(i)) : i;
        }
      }
      class r extends n.Ds {
        constructor(t) {
          (super(t), (this.seenValue = !1));
        }
        notifyNext() {
          ((this.seenValue = !0), this.complete());
        }
        notifyComplete() {}
      }
    },
    81172: function (t, e, i) {
      (i.r(e),
        i.d(e, {
          StepThreePageModule: function () {
            return b;
          },
        }));
      var n = i(38583),
        o = i(3679),
        s = i(5469),
        r = i(94490),
        a = i(34481),
        c = i(97582),
        l = i(79765),
        u = i(46782),
        h = i(88720),
        d = i(71155),
        g = i(75489),
        p = i(73071),
        m = i(88270),
        v = i(48129),
        w = i(52165);
      const f = ["turnstileContainer"];
      function _(t, e) {
        1 & t &&
          (h.TgZ(0, "ion-row"),
          h.TgZ(1, "ion-col", 12),
          h._UZ(2, "div", 25, 26),
          h.qZA(),
          h.qZA());
      }
      function Z(t, e) {
        if (1 & t) {
          const t = h.EpF();
          (h.TgZ(0, "ion-fab", 27),
            h.TgZ(1, "ion-fab-button", 28),
            h.NdJ("click", function () {
              return (h.CHM(t), h.oxw().goToSupportChat());
            }),
            h._UZ(2, "img", 29),
            h.qZA(),
            h.qZA());
        }
      }
      const S = [
        {
          path: "",
          component: (() => {
            class t {
              constructor(t, e, i, n, s, r, a, u, h, d, g, p, m) {
                ((this.navCtrl = t),
                  (this.actionSheetCtrl = e),
                  (this.platform = i),
                  (this.formBuilder = n),
                  (this.menuCtrl = s),
                  (this._translate = r),
                  (this._languageService = a),
                  (this.authService = u),
                  (this._userService = h),
                  (this._utilsService = d),
                  (this._analyticsService = g),
                  (this.route = p),
                  (this._turnstileService = m),
                  (this.newPasswordForm = null),
                  (this.loading = null),
                  (this.hiddenChat = !1),
                  (this.showPassword = !1),
                  (this.onBackButtonEvent = null),
                  (this.captchaRequired = !1),
                  (this.captchaToken = null),
                  (this.turnstileContainerEl = null),
                  (this.destroy$ = new l.xQ()),
                  (this.newPasswordForm = this.formBuilder.group({
                    password: ["", [o.kI.required, o.kI.minLength(4)]],
                    token: [""],
                    email: [""],
                  })),
                  this.route.queryParams.subscribe((t) =>
                    (0, c.mG)(this, void 0, void 0, function* () {
                      (this.newPasswordForm.patchValue({ email: t.email }),
                        this.newPasswordForm.patchValue({ token: t.token }));
                    }),
                  ),
                  this.platform.ready().then(() => {
                    this.onBackButtonEvent =
                      this.platform.backButton.subscribeWithPriority(1, (t) =>
                        (0, c.mG)(this, void 0, void 0, function* () {}),
                      );
                  }));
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
                    .RR_PAGE_VIEW_FORGOT_PASSWORD_3,
                ),
                  this._analyticsService.setFirebaseScreenName(
                    "forgot_password/step-three",
                    "StepThreePage",
                  ));
              }
              checkIsCaptchaRequired() {
                this.authService
                  .isCaptchaRequired()
                  .pipe((0, u.R)(this.destroy$))
                  .subscribe((t) => {
                    ((this.captchaRequired = t.require_turnstile),
                      this.captchaRequired &&
                        this.turnstileContainerEl &&
                        !this.captchaToken &&
                        this.renderTurnstile());
                  });
              }
              renderTurnstile() {
                !this.turnstileContainerEl ||
                  this._turnstileService.render(
                    this.turnstileContainerEl.nativeElement,
                    (t) => {
                      this.captchaToken = t;
                    },
                  );
              }
              resetTurnstile() {
                ((this.captchaToken = null), this._turnstileService.reset());
              }
              waitForCaptchaToken(t = 5e3) {
                return (0, c.mG)(this, void 0, void 0, function* () {
                  if (!this.captchaRequired) return null;
                  if (this.captchaToken) return this.captchaToken;
                  const e = Date.now();
                  for (; !this.captchaToken && Date.now() - e < t; )
                    yield new Promise((t) => setTimeout(t, 100));
                  return this.captchaToken;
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
              changePassword() {
                return (0, c.mG)(this, void 0, void 0, function* () {
                  (yield this._utilsService.showLoading(),
                    this.authService
                      .changeForgotPassword(
                        {
                          recoverPasswordData: {
                            plainPassword:
                              this.newPasswordForm.controls.password.value,
                            token: this.newPasswordForm.controls.token.value,
                          },
                        },
                        this._languageService.getLanguage(),
                      )
                      .subscribe(
                        (t) =>
                          (0, c.mG)(this, void 0, void 0, function* () {
                            if (
                              this.captchaRequired &&
                              !(yield this.waitForCaptchaToken())
                            )
                              return (
                                yield this._utilsService.dismissLoading(),
                                yield this._utilsService.showSuccessAlert(
                                  this._translate.instant(
                                    "utils_service.password_changed",
                                  ),
                                ),
                                void (yield this.navCtrl.navigateRoot("login"))
                              );
                            this.login({
                              username:
                                this.newPasswordForm.controls.email.value,
                              password:
                                this.newPasswordForm.controls.password.value,
                            });
                          }),
                        (t) =>
                          (0, c.mG)(this, void 0, void 0, function* () {
                            (this._utilsService.dismissLoading(),
                              yield this._utilsService.showErrorAlert(
                                this._translate.instant(
                                  "forgot_page.err_alert_msg_3",
                                ),
                              ));
                          }),
                      ));
                });
              }
              login(t) {
                this.authService
                  .login(
                    t,
                    this._languageService.getLanguage(),
                    this.captchaToken,
                  )
                  .subscribe(
                    (e) =>
                      (0, c.mG)(this, void 0, void 0, function* () {
                        (yield this.authService.storeToken(e),
                          this.authService.onLoginSuccess.emit({}),
                          this._userService.updateAppVersion(),
                          this._userService
                            .setUserLastAccess()
                            .subscribe((t) => {}),
                          this._userService
                            .storeUserIpAddress()
                            .subscribe((t) => {}),
                          this._userService
                            .updateLanguage({
                              language: this._languageService.getLanguage(),
                            })
                            .subscribe((t) => {}),
                          this._utilsService.dismissLoading(),
                          this._analyticsService.setFirebaseUserId(e.unique_id),
                          yield this.handleCredentialSavePostLogin(
                            t.username,
                            t.password,
                          ),
                          yield this._utilsService.showSuccessAlert(
                            this._translate.instant(
                              "utils_service.password_changed",
                            ),
                          ),
                          yield this.navCtrl.navigateRoot("home"));
                      }),
                    (t) =>
                      (0, c.mG)(this, void 0, void 0, function* () {
                        (yield this._utilsService.dismissLoading(),
                          this.resetTurnstile(),
                          this.checkIsCaptchaRequired(),
                          yield this._utilsService.showErrorAlert(
                            this._translate.instant(
                              "utils_service.general_error",
                            ),
                          ));
                      }),
                  );
              }
              goToLoginPage() {
                return (0, c.mG)(this, void 0, void 0, function* () {
                  yield this.navCtrl.navigateRoot("login");
                });
              }
              goToSupportChat() {
                this._utilsService.openSupportChat(!1, !0);
              }
              ngOnDestroy() {
                (this.onBackButtonEvent.unsubscribe(),
                  this._turnstileService.remove(),
                  this.destroy$.next(),
                  this.destroy$.complete());
              }
              handleCredentialSavePostLogin(t, e) {
                return (0, c.mG)(this, void 0, void 0, function* () {
                  if (!t || !e) return;
                  const i = yield this.authService.storeCredentialsForLogin(
                    t,
                    e,
                  );
                  (yield this.authService.saveCredentialsLocalWithConsent(t, e),
                    "saved" === i &&
                      this.platform.is("android") &&
                      (yield new Promise((t) => setTimeout(t, 1200))));
                });
              }
            }
            return (
              (t.ɵfac = function (e) {
                return new (e || t)(
                  h.Y36(r.SH),
                  h.Y36(r.BX),
                  h.Y36(r.t4),
                  h.Y36(o.qu),
                  h.Y36(r._q),
                  h.Y36(s.sK),
                  h.Y36(d.T),
                  h.Y36(g.e),
                  h.Y36(p.K),
                  h.Y36(m.F),
                  h.Y36(v.y),
                  h.Y36(a.gz),
                  h.Y36(w.J),
                );
              }),
              (t.ɵcmp = h.Xpm({
                type: t,
                selectors: [["app-step-three"]],
                viewQuery: function (t, e) {
                  if ((1 & t && h.Gf(f, 5), 2 & t)) {
                    let t;
                    h.iGM((t = h.CRH())) && (e.turnstileContainer = t.first);
                  }
                },
                decls: 44,
                vars: 26,
                consts: [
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
                    "autocomplete",
                    "on",
                    1,
                    "custom-form",
                    "auth-form",
                    3,
                    "formGroup",
                    "ngSubmit",
                  ],
                  [
                    "type",
                    "email",
                    "tabindex",
                    "-1",
                    "aria-hidden",
                    "true",
                    "name",
                    "username",
                    "autocomplete",
                    "username",
                    2,
                    "display",
                    "none",
                    3,
                    "value",
                  ],
                  [1, "step-three-container"],
                  ["id", "login-title-container"],
                  ["size", "12", 1, "ion-text-center"],
                  [1, "login-title", "pageTitle"],
                  ["size", "12"],
                  [1, "step-container"],
                  ["mode", "ios", 1, "ion-text-wrap", "ion-text-left"],
                  [1, "step_desc"],
                  ["size", "12", 1, "ion-text-left"],
                  [1, "rr-acf-input", "rr-acf-input-password"],
                  [
                    "type",
                    "password",
                    "formControlName",
                    "password",
                    "name",
                    "new-password",
                    "id",
                    "recover-new-password",
                    "autocomplete",
                    "new-password",
                    "autocapitalize",
                    "off",
                    "autocorrect",
                    "off",
                    "spellcheck",
                    "false",
                    "enterkeyhint",
                    "go",
                    1,
                    "data-input",
                    "password",
                    3,
                    "type",
                    "placeholder",
                    "keyup.enter",
                    "ionFocus",
                    "ionBlur",
                  ],
                  ["slot", "start", "src", "../assets/imgs/unlock.svg"],
                  ["slot", "end", 1, "visibility-toggle", 3, "name", "click"],
                  [4, "ngIf"],
                  [2, "margin-top", "10px"],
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
                  [1, "turnstile-container"],
                  ["turnstileContainer", ""],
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
                    (h.TgZ(0, "ion-header"),
                    h.TgZ(1, "ion-toolbar"),
                    h._UZ(2, "ion-title", 0),
                    h.TgZ(3, "ion-buttons", 1),
                    h.TgZ(4, "ion-chip", 2),
                    h.NdJ("click", function () {
                      return e.onLanguageSelection();
                    }),
                    h.TgZ(5, "ion-avatar"),
                    h._UZ(6, "img", 3),
                    h.qZA(),
                    h.TgZ(7, "ion-label"),
                    h._uU(8),
                    h.ALo(9, "uppercase"),
                    h.qZA(),
                    h._UZ(10, "ion-icon", 4),
                    h.qZA(),
                    h.qZA(),
                    h.qZA(),
                    h.qZA(),
                    h.TgZ(11, "ion-content", 5),
                    h.TgZ(12, "form", 6),
                    h.NdJ("ngSubmit", function () {
                      return e.newPasswordForm.controls.password.invalid
                        ? null
                        : e.changePassword();
                    }),
                    h._UZ(13, "input", 7),
                    h.TgZ(14, "ion-grid", 8),
                    h.TgZ(15, "ion-row", 9),
                    h.TgZ(16, "ion-col", 10),
                    h.TgZ(17, "h2", 11),
                    h.TgZ(18, "strong"),
                    h._uU(19),
                    h.ALo(20, "translate"),
                    h.qZA(),
                    h.qZA(),
                    h.qZA(),
                    h.qZA(),
                    h.TgZ(21, "ion-row"),
                    h.TgZ(22, "ion-col", 12),
                    h.TgZ(23, "div", 13),
                    h.TgZ(24, "ion-badge", 14),
                    h._uU(25),
                    h.ALo(26, "translate"),
                    h.qZA(),
                    h.qZA(),
                    h.TgZ(27, "p", 15),
                    h._uU(28),
                    h.ALo(29, "translate"),
                    h.qZA(),
                    h.qZA(),
                    h.qZA(),
                    h.TgZ(30, "ion-row"),
                    h.TgZ(31, "ion-col", 16),
                    h.TgZ(32, "div", 17),
                    h.TgZ(33, "ion-input", 18),
                    h.NdJ("keyup.enter", function () {
                      return e.newPasswordForm.controls.password.invalid
                        ? null
                        : e.changePassword();
                    })("ionFocus", function () {
                      return (e.hiddenChat = !0);
                    })("ionBlur", function () {
                      return (e.hiddenChat = !1);
                    }),
                    h.ALo(34, "translate"),
                    h._UZ(35, "ion-icon", 19),
                    h.qZA(),
                    h.TgZ(36, "ion-icon", 20),
                    h.NdJ("click", function () {
                      return (e.showPassword = !e.showPassword);
                    }),
                    h.qZA(),
                    h.qZA(),
                    h.qZA(),
                    h.qZA(),
                    h.YNc(37, _, 4, 0, "ion-row", 21),
                    h.TgZ(38, "ion-row", 22),
                    h.TgZ(39, "ion-col", 12),
                    h.TgZ(40, "ion-button", 23),
                    h._uU(41),
                    h.ALo(42, "translate"),
                    h.qZA(),
                    h.qZA(),
                    h.qZA(),
                    h.qZA(),
                    h.qZA(),
                    h.qZA(),
                    h.YNc(43, Z, 3, 0, "ion-fab", 24)),
                    2 & t &&
                      (h.xp6(6),
                      h.Q6J(
                        "src",
                        "assets/imgs/lang_" + e.getLanguageSelected() + ".svg",
                        h.LSH,
                      ),
                      h.xp6(2),
                      h.Oqu(h.lcZ(9, 14, e.getLanguageSelected())),
                      h.xp6(4),
                      h.Q6J("formGroup", e.newPasswordForm),
                      h.xp6(1),
                      h.Q6J(
                        "value",
                        e.newPasswordForm.controls.email.value || "",
                      ),
                      h.xp6(6),
                      h.Oqu(h.lcZ(20, 16, "forgot_page.forgot_password")),
                      h.xp6(6),
                      h.hij(" ", h.lcZ(26, 18, "forgot_page.step_3"), " "),
                      h.xp6(3),
                      h.hij(" ", h.lcZ(29, 20, "forgot_page.step_3_desc"), " "),
                      h.xp6(5),
                      h.s9C(
                        "placeholder",
                        h.lcZ(34, 22, "forgot_page.new_password"),
                      ),
                      h.Q6J("type", e.showPassword ? "text" : "password"),
                      h.xp6(3),
                      h.Q6J(
                        "name",
                        e.showPassword ? "eye-off-outline" : "eye-outline",
                      ),
                      h.xp6(1),
                      h.Q6J("ngIf", e.captchaRequired),
                      h.xp6(3),
                      h.Q6J(
                        "disabled",
                        e.newPasswordForm.controls.password.invalid,
                      ),
                      h.xp6(1),
                      h.hij(" ", h.lcZ(42, 24, "forgot_page.finish"), " "),
                      h.xp6(2),
                      h.Q6J("ngIf", !e.hiddenChat)));
                },
                directives: [
                  r.Gu,
                  r.sr,
                  r.wd,
                  r.Sm,
                  r.hM,
                  r.BJ,
                  r.Q$,
                  r.gu,
                  r.W2,
                  o._Y,
                  o.JL,
                  o.sg,
                  r.jY,
                  r.Nd,
                  r.wI,
                  r.yp,
                  r.pK,
                  r.j9,
                  o.JJ,
                  o.u,
                  n.O5,
                  r.YG,
                  r.IJ,
                  r.W4,
                ],
                pipes: [n.gd, s.X$],
                styles: [
                  "ion-content.auth-content[_ngcontent-%COMP%]{--offset-top: 0px !important}ion-content.auth-content[_ngcontent-%COMP%]::part(scroll){min-height:calc(100dvh - 70px);display:flex;flex-direction:column;justify-content:flex-start;padding-top:clamp(10px,6vh,56px)}.auth-form[_ngcontent-%COMP%]{width:100%}.auth-form[_ngcontent-%COMP%]   ion-grid[_ngcontent-%COMP%]{width:100%;margin:0}@media (max-height: 760px){ion-content.auth-content[_ngcontent-%COMP%]::part(scroll){min-height:auto;justify-content:flex-start;padding-top:12px}}.login-title[_ngcontent-%COMP%]{color:#1e1946;font-weight:700;font-size:28px;margin-bottom:0;margin-top:0!important}#login-title-container[_ngcontent-%COMP%]{display:block;margin-bottom:.8em!important}.step-container[_ngcontent-%COMP%]{width:100%;text-align:center;margin-top:0}.step-container[_ngcontent-%COMP%]   ion-badge[_ngcontent-%COMP%]{background-color:#dce2eb;color:#1e1946;font-size:16px;padding:5px 13px;border-radius:14px}.step_desc[_ngcontent-%COMP%]{margin-top:1em;margin-bottom:1.4em;color:#455876}p.text-error[_ngcontent-%COMP%]{margin-bottom:0}",
                ],
              })),
              t
            );
          })(),
        },
      ];
      let T = (() => {
          class t {}
          return (
            (t.ɵfac = function (e) {
              return new (e || t)();
            }),
            (t.ɵmod = h.oAB({ type: t })),
            (t.ɵinj = h.cJS({ imports: [[a.Bz.forChild(S)], a.Bz] })),
            t
          );
        })(),
        b = (() => {
          class t {}
          return (
            (t.ɵfac = function (e) {
              return new (e || t)();
            }),
            (t.ɵmod = h.oAB({ type: t })),
            (t.ɵinj = h.cJS({ imports: [[n.ez, o.u5, o.UX, s.aw, r.Pc, T]] })),
            t
          );
        })();
    },
  },
]);
