"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [9180],
  {
    69180: function (e, t, n) {
      (n.r(t),
        n.d(t, {
          RegisterPageModule: function () {
            return U;
          },
        }));
      var i = n(38583),
        o = n(3679),
        r = n(5469),
        s = n(94490),
        a = n(34481),
        c = n(97582),
        l = n(9980),
        g = n(94185),
        u = n(85650),
        h = n(88720),
        p = n(73287),
        d = n(77668),
        m = n(71155),
        f = n(73071),
        _ = n(75489),
        v = n(88270),
        Z = n(48129),
        A = n(52165);
      const w = ["turnstileContainer"];
      function x(e, t) {
        (1 & e &&
          (h.TgZ(0, "p", 46),
          h._UZ(1, "ion-icon", 47),
          h._uU(2),
          h.ALo(3, "translate"),
          h.qZA()),
          2 & e &&
            (h.xp6(2), h.hij(" ", h.lcZ(3, 1, "login_page.write_name"), " ")));
      }
      function C(e, t) {
        (1 & e &&
          (h.TgZ(0, "p", 46),
          h._UZ(1, "ion-icon", 47),
          h._uU(2),
          h.ALo(3, "translate"),
          h.qZA()),
          2 & e &&
            (h.xp6(2), h.hij(" ", h.lcZ(3, 1, "login_page.write_email"), " ")));
      }
      function S(e, t) {
        if (
          (1 & e &&
            (h.TgZ(0, "p", 46), h._UZ(1, "ion-icon", 47), h._uU(2), h.qZA()),
          2 & e)
        ) {
          const e = h.oxw();
          (h.xp6(2), h.hij(" ", e.formErrors.email, " "));
        }
      }
      function T(e, t) {
        (1 & e &&
          (h.TgZ(0, "p", 48),
          h._UZ(1, "ion-icon", 47),
          h.TgZ(2, "span"),
          h._uU(3),
          h.ALo(4, "translate"),
          h.qZA(),
          h.qZA()),
          2 & e &&
            (h.xp6(3),
            h.hij(" ", h.lcZ(4, 1, "login_page.write_password"), " ")));
      }
      function b(e, t) {
        if (
          (1 & e &&
            (h.TgZ(0, "p", 46), h._UZ(1, "ion-icon", 47), h._uU(2), h.qZA()),
          2 & e)
        ) {
          const e = h.oxw();
          (h.xp6(2), h.hij(" ", e.formErrors.plainPassword, " "));
        }
      }
      function y(e, t) {
        if (1 & e) {
          const e = h.EpF();
          (h.TgZ(0, "p", 49),
            h._UZ(1, "ion-icon", 47),
            h._uU(2),
            h.ALo(3, "translate"),
            h.TgZ(4, "span", 50),
            h._uU(5),
            h.ALo(6, "translate"),
            h.TgZ(7, "a", 51),
            h.NdJ("click", function () {
              return (h.CHM(e), h.oxw().goToForgotPassword());
            }),
            h._uU(8),
            h.ALo(9, "translate"),
            h.qZA(),
            h._uU(10),
            h.ALo(11, "translate"),
            h.qZA(),
            h.qZA());
        }
        if (2 & e) {
          const e = h.oxw();
          (h.xp6(2),
            h.hij(" ", h.lcZ(3, 5, "login_page.wrong_email_password"), " "),
            h.xp6(2),
            h.Q6J("hidden", e.invalidLoginAttempts <= 2),
            h.xp6(1),
            h.hij(" ", h.lcZ(6, 7, "login_page.forgot_desc_1"), " "),
            h.xp6(3),
            h.Oqu(h.lcZ(9, 9, "login_page.forgot_desc_2")),
            h.xp6(2),
            h.hij(" ", h.lcZ(11, 11, "login_page.forgot_desc_3"), " "));
        }
      }
      function q(e, t) {
        if (
          (1 & e &&
            (h.TgZ(0, "p", 55), h._UZ(1, "ion-icon", 47), h._uU(2), h.qZA()),
          2 & e)
        ) {
          const e = h.oxw(2);
          (h.xp6(2), h.hij(" ", e.captchaErrorMsg, " "));
        }
      }
      function E(e, t) {
        if (
          (1 & e &&
            (h.TgZ(0, "ion-row", 52),
            h._UZ(1, "div", null, 53),
            h.YNc(3, q, 3, 1, "p", 54),
            h.qZA()),
          2 & e)
        ) {
          const e = h.oxw();
          (h.xp6(3), h.Q6J("ngIf", e.captchaErrorMsg));
        }
      }
      function P(e, t) {
        if (1 & e) {
          const e = h.EpF();
          (h.TgZ(0, "ion-col", 56),
            h.TgZ(1, "ion-button", 57),
            h.NdJ("click", function () {
              return (h.CHM(e), h.oxw().loginWithApple());
            }),
            h._UZ(2, "ion-icon", 58),
            h._uU(3),
            h.ALo(4, "translate"),
            h.qZA(),
            h.qZA());
        }
        2 & e &&
          (h.xp6(3), h.hij(" ", h.lcZ(4, 1, "login_page.apple_btn"), " "));
      }
      const k = function (e) {
          return { "header-bg": e };
        },
        L = [
          {
            path: "",
            component: (() => {
              class e {
                constructor(e, t, n, i, r, s, a, l, g, u, h, p, d, m, f, _) {
                  ((this.storage = e),
                    (this.navCtrl = t),
                    (this.actionSheetCtrl = n),
                    (this.formBuilder = i),
                    (this.menuCtrl = r),
                    (this.platform = s),
                    (this.device = a),
                    (this.signInWithApple = l),
                    (this._languageService = g),
                    (this._translate = u),
                    (this.userService = h),
                    (this.authService = p),
                    (this._utilsService = d),
                    (this._analyticsService = m),
                    (this._turnstileService = f),
                    (this.zone = _),
                    (this.scrollHeader = !1),
                    (this.formErrors = { email: "", plainPassword: "" }),
                    (this.showSignApple = !1),
                    (this.loading = null),
                    (this.hiddenChat = !1),
                    (this.showPassword = !1),
                    (this.invalidLoginAttempts = 0),
                    (this.captchaRequired = !1),
                    (this.captchaToken = null),
                    (this.captchaErrorMsg = null),
                    (this.turnstileContainerEl = null),
                    (this.onBackButtonEvent = null),
                    (this.onResumeEvent = null),
                    this.storage.ready().then(() => {
                      e.get("profile")
                        .then((e) => {
                          this.user = String(e);
                        })
                        .catch(console.log);
                    }),
                    (this.form = this.formBuilder.group({
                      full_name: ["", [o.kI.required]],
                      username: ["", [o.kI.required, o.kI.email]],
                      password: ["", [o.kI.required, o.kI.min(4)]],
                    })),
                    (this.onResumeEvent = this.platform.resume.subscribe(() =>
                      (0, c.mG)(this, void 0, void 0, function* () {
                        this.zone.run(() => {
                          this.checkIsCaptchaRequired();
                        });
                      }),
                    )));
                }
                set turnstileContainer(e) {
                  ((this.turnstileContainerEl = e || null),
                    e &&
                      this.captchaRequired &&
                      !this.captchaToken &&
                      this.renderTurnstile());
                }
                ionViewWillEnter() {
                  (this.checkIsCaptchaRequired(),
                    this.platform.ready().then(() => {
                      this.platform.is("ios") &&
                        this.device.version &&
                        parseFloat(this.device.version) >= 13 &&
                        (this.showSignApple = !0);
                    }));
                }
                ionViewDidEnter() {
                  (this._analyticsService.logFirebaseEvent(
                    this._analyticsService.CUSTOM_EVENTS.RR_PAGE_VIEW_LOGIN,
                  ),
                    this._analyticsService.setFirebaseScreenName(
                      "login",
                      "LoginPage",
                    ));
                }
                ngOnDestroy() {
                  (this.onResumeEvent.unsubscribe(),
                    this._turnstileService.remove());
                }
                authenticate() {
                  !this.validateCaptcha() ||
                    ((this.error = ""),
                    (this.formErrors.email = ""),
                    (this.formErrors.plainPassword = ""),
                    this.signup(this.form.value));
                }
                login(e) {
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    (yield this._utilsService.showLoading(),
                      this.authService
                        .login(e, this._languageService.getLanguage())
                        .subscribe(
                          (t) =>
                            (0, c.mG)(this, void 0, void 0, function* () {
                              ((this.error = null),
                                yield this.authService.storeToken(t),
                                this.authService.onLoginSuccess.emit({}),
                                this._analyticsService
                                  .reconcileAttributionSync()
                                  .catch(() => {}),
                                this.userService.updateAppVersion(),
                                this.userService
                                  .setUserLastAccess()
                                  .subscribe((e) => {}),
                                this.userService
                                  .storeUserIpAddress()
                                  .subscribe((e) => {}),
                                this.userService
                                  .updateLanguage({
                                    language:
                                      this._languageService.getLanguage(),
                                  })
                                  .subscribe((e) => {}),
                                yield this._utilsService.dismissLoading(),
                                this._analyticsService.setFirebaseUserId(
                                  t.unique_id,
                                ),
                                yield this.handleCredentialSavePostLogin(
                                  e.username,
                                  e.password,
                                ),
                                e.isThirdPartyUser
                                  ? (this.logLoginEvent(
                                      e.thirdPartyProvider.toLowerCase(),
                                    ),
                                    yield this.navCtrl.navigateRoot("home", {
                                      animationDirection: "forward",
                                    }))
                                  : (this.logLoginEvent("email"),
                                    yield this.navCtrl.navigateRoot("home", {
                                      animationDirection: "forward",
                                    })));
                            }),
                          (e) => {
                            (this.invalidLoginAttempts++,
                              (this.error = e),
                              e.form_errors &&
                                (this.formErrors = e.form_errors),
                              this._utilsService.dismissLoading());
                          },
                        ));
                  });
                }
                loginWithFacebook() {
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    yield g.J.login({
                      permissions: ["email", "public_profile"],
                    });
                    const e = yield g.J.getProfile({
                      fields: ["id", "email", "name"],
                    });
                    this.signup(
                      {
                        full_name: e.name,
                        username: e.email,
                        password: Math.random().toString(36).slice(-8),
                        oauth_id: e.id,
                      },
                      !0,
                      "FACEBOOK",
                    );
                  });
                }
                loginWithApple() {
                  const e = this;
                  this.signInWithApple
                    .signin({
                      requestedScopes: [
                        l.Y.ASAuthorizationScopeFullName,
                        l.Y.ASAuthorizationScopeEmail,
                      ],
                    })
                    .then((t) => {
                      e.signup(
                        {
                          full_name:
                            t.fullName.givenName + " " + t.fullName.familyName,
                          username: t.email,
                          password: Math.random().toString(36).slice(-8),
                          oauth_id: t.user,
                        },
                        !0,
                        "APPLE",
                      );
                    })
                    .catch((e) => {
                      console.error(e);
                    });
                }
                signup(e, t = !1, n = null) {
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    (yield this._utilsService.showLoading(),
                      this.authService
                        .register(
                          {
                            form: {
                              full_name: e.full_name,
                              email: e.username,
                              plainPassword: e.password,
                              oauth_id: e.oauth_id,
                            },
                            extra: {
                              country: null,
                              isThirdPartyUser: t,
                              thirdPartyProvider: n,
                            },
                          },
                          this._languageService.getLanguage(),
                          this.captchaToken,
                          this.getDeviceFingerprint(),
                        )
                        .subscribe(
                          (i) => {
                            "ok" == i.status
                              ? (this._utilsService.dismissLoading(),
                                this.logSignUpEvent(
                                  t ? n.toLowerCase() : "email",
                                ),
                                this.login({
                                  username: e.username,
                                  password: e.password,
                                }))
                              : t &&
                                "FACEBOOK_REGISTERED" == i.status &&
                                (this._utilsService.dismissLoading(),
                                this.login({
                                  username: i.email,
                                  isThirdPartyUser: t,
                                  thirdPartyProvider: n,
                                  oauth_id: e.oauth_id,
                                }));
                          },
                          (e) => {
                            (this.resetTurnstile(),
                              this.checkIsCaptchaRequired(),
                              this._utilsService.dismissLoading(),
                              e.form_errors
                                ? (this.formErrors = e.form_errors)
                                : (this.error = e));
                          },
                        ));
                  });
                }
                requestPhoneNumber() {}
                showLoginForm() {
                  ((this.formErrors.email = ""),
                    (this.formErrors.plainPassword = ""),
                    this.navCtrl.navigateBack("/login"));
                }
                goToForgotPassword() {
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    yield this.navCtrl.navigateRoot("forgot-password", {
                      animationDirection: "forward",
                    });
                  });
                }
                goToSupportChat() {
                  this._utilsService.openSupportChat(!1, !0);
                }
                goToTermsAndConditions() {
                  this._utilsService.openTermsAndConditions();
                }
                goToPrivacyPolicy() {
                  this._utilsService.openExternalPage(
                    "https://www.recargarapido.com/politicas-de-privacidad?hideNavbar=true&hideNavbar=true",
                    !0,
                  );
                }
                onKeyupEnter() {
                  this.form.controls.full_name.valid &&
                    this.form.controls.username.valid &&
                    this.form.controls.password.valid &&
                    this.authenticate();
                }
                logLoginEvent(e) {
                  (this._analyticsService.logFirebaseEvent(
                    this._analyticsService.FIREBASE_EVENTS.LOGIN,
                    { method: e },
                  ),
                    this._analyticsService.logFacebookEvent(
                      this._analyticsService.FACEBOOK_EVENTS.LOGIN,
                      { fb_login_method: e },
                    ));
                }
                logSignUpEvent(e) {
                  (this._analyticsService.logFirebaseEvent(
                    this._analyticsService.FIREBASE_EVENTS.SIGN_UP,
                    { method: e },
                  ),
                    this._analyticsService.logFacebookEvent(
                      this._analyticsService.FACEBOOK_EVENTS
                        .COMPLETE_REGISTRATION,
                      { fb_registration_method: e, action_source: "app" },
                    ),
                    this._analyticsService.logBranchCompleteRegistration(e));
                }
                onScroll(e) {
                  this.scrollHeader = e.detail.scrollTop >= u.V;
                }
                onLanguageSelection() {
                  return this._languageService.languageSelection();
                }
                getLanguageSelected() {
                  return this._languageService.getLanguage();
                }
                checkIsCaptchaRequired() {
                  this.authService.isCaptchaRequired().subscribe((e) => {
                    this.captchaRequired = e.require_turnstile;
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
                      (e) => {
                        ((this.captchaToken = e),
                          (this.captchaErrorMsg = null));
                      },
                    );
                }
                getDeviceFingerprint() {
                  const e = [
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
                      unescape(encodeURIComponent(e.join("|"))),
                    ).substring(0, 512);
                  } catch (t) {
                    return "";
                  }
                }
                resetTurnstile() {
                  ((this.captchaToken = null), this._turnstileService.reset());
                }
                handleCredentialSavePostLogin(e, t) {
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    if (!e || !t) return;
                    const n = yield this.authService.storeCredentialsForLogin(
                      e,
                      t,
                    );
                    (yield this.authService.saveCredentialsLocalWithConsent(
                      e,
                      t,
                    ),
                      "saved" === n &&
                        this.platform.is("android") &&
                        (yield new Promise((e) => setTimeout(e, 1200))));
                  });
                }
              }
              return (
                (e.ɵfac = function (t) {
                  return new (t || e)(
                    h.Y36(p.Ke),
                    h.Y36(s.SH),
                    h.Y36(s.BX),
                    h.Y36(o.qu),
                    h.Y36(s._q),
                    h.Y36(s.t4),
                    h.Y36(d.A),
                    h.Y36(l.s),
                    h.Y36(m.T),
                    h.Y36(r.sK),
                    h.Y36(f.K),
                    h.Y36(_.e),
                    h.Y36(v.F),
                    h.Y36(Z.y),
                    h.Y36(A.J),
                    h.Y36(h.R0b),
                  );
                }),
                (e.ɵcmp = h.Xpm({
                  type: e,
                  selectors: [["app-register"]],
                  viewQuery: function (e, t) {
                    if ((1 & e && h.Gf(w, 5), 2 & e)) {
                      let e;
                      h.iGM((e = h.CRH())) && (t.turnstileContainer = e.first);
                    }
                  },
                  decls: 91,
                  vars: 62,
                  consts: [
                    [3, "ngClass"],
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
                    [
                      1,
                      "ion-padding",
                      "auth-content",
                      3,
                      "scrollEvents",
                      "ionScroll",
                    ],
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
                    [1, "register-container"],
                    ["id", "login-title-container"],
                    ["size", "12", 1, "ion-text-center"],
                    [1, "login-title", "pageTitle", "ion-text-center"],
                    [1, "login-subtitle", 3, "click"],
                    [
                      "color",
                      "primary",
                      2,
                      "text-decoration",
                      "underline",
                      "font-weight",
                      "bold",
                    ],
                    ["size", "12"],
                    [1, "rr-acf-input"],
                    [
                      "type",
                      "text",
                      "formControlName",
                      "full_name",
                      "name",
                      "name",
                      "autocomplete",
                      "name",
                      "id",
                      "register-full-name",
                      "enterkeyhint",
                      "next",
                      3,
                      "placeholder",
                      "ionFocus",
                      "ionBlur",
                      "keyup.enter",
                    ],
                    ["slot", "start", "src", "../assets/imgs/user.svg"],
                    ["class", "text-error", 4, "ngIf"],
                    [
                      "type",
                      "email",
                      "inputmode",
                      "email",
                      "autocapitalize",
                      "off",
                      "autocorrect",
                      "off",
                      "spellcheck",
                      "false",
                      "autocomplete",
                      "username",
                      "name",
                      "username",
                      "id",
                      "register-username",
                      "enterkeyhint",
                      "next",
                      "formControlName",
                      "username",
                      3,
                      "placeholder",
                      "keyup",
                      "keyup.enter",
                      "ionFocus",
                      "ionBlur",
                    ],
                    ["slot", "start", "src", "../assets/imgs/email.svg"],
                    [1, "rr-acf-input", "rr-acf-input-password"],
                    [
                      "formControlName",
                      "password",
                      "name",
                      "new-password",
                      "autocomplete",
                      "new-password",
                      "autocapitalize",
                      "off",
                      "autocorrect",
                      "off",
                      "spellcheck",
                      "false",
                      "id",
                      "register-password",
                      "enterkeyhint",
                      "go",
                      1,
                      "password",
                      3,
                      "type",
                      "placeholder",
                      "ionFocus",
                      "ionBlur",
                      "keyup",
                      "keyup.enter",
                    ],
                    ["slot", "start", "src", "../assets/imgs/unlock.svg"],
                    ["slot", "end", 1, "visibility-toggle", 3, "name", "click"],
                    ["class", "text-error color-danger", 4, "ngIf"],
                    [
                      "class",
                      "text-error color-danger ion-margin-top login-error-message",
                      4,
                      "ngIf",
                    ],
                    [
                      "class",
                      "ion-justify-content-center ion-align-items-center ion-padding-top",
                      4,
                      "ngIf",
                    ],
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
                    [1, "social-login", "ion-margin-bottom", 3, "hidden"],
                    [1, "ion-margin-top"],
                    ["size", "3", 1, "border-container"],
                    ["size", "6", 1, "start-session"],
                    [3, "size"],
                    [
                      "expand",
                      "block",
                      1,
                      "rr-btn",
                      "rr-btn--surface",
                      "fb-btn",
                      3,
                      "click",
                    ],
                    ["slot", "start", "src", "../assets/imgs/facebook.svg"],
                    ["size", "6", 4, "ngIf"],
                    [1, "agreement"],
                    [1, "stronger", 3, "click"],
                    [
                      "vertical",
                      "bottom",
                      "horizontal",
                      "end",
                      "edge",
                      "",
                      "slot",
                      "fixed",
                      3,
                      "hidden",
                    ],
                    [1, "chat-fab-button", "collapsed", 3, "click"],
                    ["src", "../../assets/imgs/user_search.svg"],
                    [1, "text-error"],
                    ["name", "close-circle"],
                    [1, "text-error", "color-danger"],
                    [
                      1,
                      "text-error",
                      "color-danger",
                      "ion-margin-top",
                      "login-error-message",
                    ],
                    [3, "hidden"],
                    [3, "click"],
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
                      "width: 100%; padding: 0 10px; margin: 5px 0;",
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
                    ],
                    ["size", "6"],
                    [
                      "expand",
                      "block",
                      1,
                      "rr-btn",
                      "rr-btn--surface",
                      "apple-btn",
                      3,
                      "click",
                    ],
                    ["slot", "start", "src", "../assets/imgs/apple.svg"],
                  ],
                  template: function (e, t) {
                    (1 & e &&
                      (h.TgZ(0, "ion-header", 0),
                      h.TgZ(1, "ion-toolbar"),
                      h.TgZ(2, "ion-buttons", 1),
                      h.TgZ(3, "ion-button", 2),
                      h.NdJ("click", function () {
                        return t.showLoginForm();
                      }),
                      h._UZ(4, "ion-icon", 3),
                      h.qZA(),
                      h.qZA(),
                      h._UZ(5, "ion-title", 4),
                      h.TgZ(6, "ion-buttons", 5),
                      h.TgZ(7, "ion-chip", 6),
                      h.NdJ("click", function () {
                        return t.onLanguageSelection();
                      }),
                      h.TgZ(8, "ion-avatar"),
                      h._UZ(9, "img", 7),
                      h.qZA(),
                      h.TgZ(10, "ion-label"),
                      h._uU(11),
                      h.ALo(12, "uppercase"),
                      h.qZA(),
                      h._UZ(13, "ion-icon", 8),
                      h.qZA(),
                      h.qZA(),
                      h.qZA(),
                      h.qZA(),
                      h.TgZ(14, "ion-content", 9),
                      h.NdJ("ionScroll", function (e) {
                        return t.onScroll(e);
                      }),
                      h.TgZ(15, "form", 10),
                      h.NdJ("ngSubmit", function () {
                        return t.authenticate();
                      }),
                      h.TgZ(16, "ion-grid", 11),
                      h.TgZ(17, "ion-row", 12),
                      h.TgZ(18, "ion-col", 13),
                      h.TgZ(19, "h2", 14),
                      h.TgZ(20, "strong"),
                      h._uU(21),
                      h.ALo(22, "translate"),
                      h.qZA(),
                      h.qZA(),
                      h.TgZ(23, "p", 15),
                      h.NdJ("click", function () {
                        return t.showLoginForm();
                      }),
                      h._uU(24),
                      h.ALo(25, "translate"),
                      h.TgZ(26, "ion-text", 16),
                      h._uU(27),
                      h.ALo(28, "translate"),
                      h.qZA(),
                      h.qZA(),
                      h.qZA(),
                      h.qZA(),
                      h.TgZ(29, "ion-row"),
                      h.TgZ(30, "ion-col", 17),
                      h.TgZ(31, "div", 18),
                      h.TgZ(32, "ion-input", 19),
                      h.NdJ("ionFocus", function () {
                        return (t.hiddenChat = !0);
                      })("ionBlur", function () {
                        return (t.hiddenChat = !1);
                      })("keyup.enter", function () {
                        return t.onKeyupEnter();
                      }),
                      h.ALo(33, "translate"),
                      h._UZ(34, "ion-icon", 20),
                      h.qZA(),
                      h.qZA(),
                      h.YNc(35, x, 4, 3, "p", 21),
                      h.qZA(),
                      h.TgZ(36, "ion-col", 17),
                      h.TgZ(37, "div", 18),
                      h.TgZ(38, "ion-input", 22),
                      h.NdJ("keyup", function (e) {
                        return t._utilsService.onEmailKeyUp(
                          e,
                          t.form,
                          "username",
                        );
                      })("keyup.enter", function () {
                        return t.onKeyupEnter();
                      })("ionFocus", function () {
                        return (t.hiddenChat = !0);
                      })("ionBlur", function () {
                        return (t.hiddenChat = !1);
                      }),
                      h.ALo(39, "translate"),
                      h._UZ(40, "ion-icon", 23),
                      h.qZA(),
                      h.qZA(),
                      h.YNc(41, C, 4, 3, "p", 21),
                      h.YNc(42, S, 3, 1, "p", 21),
                      h.qZA(),
                      h.TgZ(43, "ion-col", 17),
                      h.TgZ(44, "div", 24),
                      h.TgZ(45, "ion-input", 25),
                      h.NdJ("ionFocus", function () {
                        return (t.hiddenChat = !0);
                      })("ionBlur", function () {
                        return (t.hiddenChat = !1);
                      })("keyup", function () {
                        return (t.error = "");
                      })("keyup.enter", function () {
                        return t.onKeyupEnter();
                      }),
                      h.ALo(46, "translate"),
                      h._UZ(47, "ion-icon", 26),
                      h.qZA(),
                      h.TgZ(48, "ion-icon", 27),
                      h.NdJ("click", function () {
                        return (t.showPassword = !t.showPassword);
                      }),
                      h.qZA(),
                      h.qZA(),
                      h.YNc(49, T, 5, 3, "p", 28),
                      h.YNc(50, b, 3, 1, "p", 21),
                      h.qZA(),
                      h.qZA(),
                      h.YNc(51, y, 12, 13, "p", 29),
                      h.YNc(52, E, 4, 1, "ion-row", 30),
                      h.TgZ(53, "ion-row", 31),
                      h.TgZ(54, "ion-col", 17),
                      h.TgZ(55, "ion-button", 32),
                      h._uU(56),
                      h.ALo(57, "translate"),
                      h.qZA(),
                      h.qZA(),
                      h.qZA(),
                      h.TgZ(58, "ion-grid", 33),
                      h.TgZ(59, "ion-row", 34),
                      h.TgZ(60, "ion-col", 35),
                      h._UZ(61, "div"),
                      h.qZA(),
                      h.TgZ(62, "ion-col", 36),
                      h.TgZ(63, "span"),
                      h._uU(64),
                      h.ALo(65, "translate"),
                      h.qZA(),
                      h.qZA(),
                      h.TgZ(66, "ion-col", 35),
                      h._UZ(67, "div"),
                      h.qZA(),
                      h.qZA(),
                      h.TgZ(68, "ion-row", 34),
                      h.TgZ(69, "ion-col", 37),
                      h.TgZ(70, "ion-button", 38),
                      h.NdJ("click", function () {
                        return t.loginWithFacebook();
                      }),
                      h._UZ(71, "ion-icon", 39),
                      h._uU(72),
                      h.ALo(73, "translate"),
                      h.qZA(),
                      h.qZA(),
                      h.YNc(74, P, 5, 3, "ion-col", 40),
                      h.qZA(),
                      h.TgZ(75, "p", 41),
                      h._uU(76),
                      h.ALo(77, "translate"),
                      h._UZ(78, "br"),
                      h.TgZ(79, "span", 42),
                      h.NdJ("click", function () {
                        return t.goToTermsAndConditions();
                      }),
                      h._uU(80),
                      h.ALo(81, "translate"),
                      h.qZA(),
                      h.TgZ(82, "span"),
                      h._uU(83),
                      h.ALo(84, "translate"),
                      h.qZA(),
                      h.TgZ(85, "span", 42),
                      h.NdJ("click", function () {
                        return t.goToPrivacyPolicy();
                      }),
                      h._uU(86),
                      h.ALo(87, "translate"),
                      h.qZA(),
                      h.qZA(),
                      h.qZA(),
                      h.qZA(),
                      h.qZA(),
                      h.qZA(),
                      h.TgZ(88, "ion-fab", 43),
                      h.TgZ(89, "ion-fab-button", 44),
                      h.NdJ("click", function () {
                        return t.goToSupportChat();
                      }),
                      h._UZ(90, "img", 45),
                      h.qZA(),
                      h.qZA()),
                      2 & e &&
                        (h.Q6J("ngClass", h.VKq(60, k, t.scrollHeader)),
                        h.xp6(9),
                        h.Q6J(
                          "src",
                          "assets/imgs/lang_" +
                            t.getLanguageSelected() +
                            ".svg",
                          h.LSH,
                        ),
                        h.xp6(2),
                        h.Oqu(h.lcZ(12, 32, t.getLanguageSelected())),
                        h.xp6(3),
                        h.Q6J("scrollEvents", !0),
                        h.xp6(1),
                        h.Q6J("formGroup", t.form),
                        h.xp6(6),
                        h.Oqu(h.lcZ(22, 34, "login_page.create_acc_title")),
                        h.xp6(3),
                        h.hij(" ", h.lcZ(25, 36, "login_page.have_acc"), " "),
                        h.xp6(3),
                        h.hij(" ", h.lcZ(28, 38, "login_page.have_acc_2"), " "),
                        h.xp6(5),
                        h.s9C(
                          "placeholder",
                          h.lcZ(33, 40, "login_page.full_name"),
                        ),
                        h.xp6(3),
                        h.Q6J(
                          "ngIf",
                          t.form.controls.full_name.dirty &&
                            !t.form.controls.full_name.valid,
                        ),
                        h.xp6(3),
                        h.s9C("placeholder", h.lcZ(39, 42, "login_page.email")),
                        h.xp6(3),
                        h.Q6J(
                          "ngIf",
                          t.form.controls.username.dirty &&
                            !t.form.controls.username.valid &&
                            !t.formErrors.email,
                        ),
                        h.xp6(1),
                        h.Q6J("ngIf", t.formErrors.email),
                        h.xp6(3),
                        h.s9C(
                          "placeholder",
                          h.lcZ(46, 44, "login_page.password"),
                        ),
                        h.Q6J("type", t.showPassword ? "text" : "password"),
                        h.xp6(3),
                        h.Q6J(
                          "name",
                          t.showPassword ? "eye-off-outline" : "eye-outline",
                        ),
                        h.xp6(1),
                        h.Q6J(
                          "ngIf",
                          t.form.controls.password.dirty &&
                            !t.form.controls.password.valid &&
                            !t.formErrors.plainPassword,
                        ),
                        h.xp6(1),
                        h.Q6J("ngIf", t.formErrors.plainPassword),
                        h.xp6(1),
                        h.Q6J("ngIf", t.error),
                        h.xp6(1),
                        h.Q6J("ngIf", t.captchaRequired),
                        h.xp6(3),
                        h.Q6J("disabled", t.form.invalid),
                        h.xp6(1),
                        h.hij(" ", h.lcZ(57, 46, "login_page.create"), " "),
                        h.xp6(2),
                        h.Q6J("hidden", t.hiddenChat),
                        h.xp6(6),
                        h.Oqu(h.lcZ(65, 48, "login_page.continue_with")),
                        h.xp6(5),
                        h.Q6J("size", t.showSignApple ? "6" : "12"),
                        h.xp6(3),
                        h.hij(" ", h.lcZ(73, 50, "login_page.fb_btn"), " "),
                        h.xp6(2),
                        h.Q6J("ngIf", t.showSignApple),
                        h.xp6(2),
                        h.hij("", h.lcZ(77, 52, "login_page.agreement_1"), " "),
                        h.xp6(4),
                        h.Oqu(h.lcZ(81, 54, "login_page.agreement_2")),
                        h.xp6(3),
                        h.Oqu(h.lcZ(84, 56, "login_page.agreement_3")),
                        h.xp6(3),
                        h.Oqu(h.lcZ(87, 58, "login_page.agreement_4")),
                        h.xp6(2),
                        h.Q6J("hidden", t.hiddenChat)));
                  },
                  directives: [
                    s.Gu,
                    i.mk,
                    s.sr,
                    s.Sm,
                    s.YG,
                    s.gu,
                    s.wd,
                    s.hM,
                    s.BJ,
                    s.Q$,
                    s.W2,
                    o._Y,
                    o.JL,
                    o.sg,
                    s.jY,
                    s.Nd,
                    s.wI,
                    s.yW,
                    s.pK,
                    s.j9,
                    o.JJ,
                    o.u,
                    i.O5,
                    s.IJ,
                    s.W4,
                  ],
                  pipes: [i.gd, r.X$],
                  styles: [
                    "ion-content.auth-content[_ngcontent-%COMP%]::part(scroll){min-height:calc(100dvh - 0px);min-height:calc(100dvh - var(--offset-top, 0px));display:flex;flex-direction:column;justify-content:center}.auth-form[_ngcontent-%COMP%]{width:100%}.auth-form[_ngcontent-%COMP%]   ion-grid[_ngcontent-%COMP%]{width:100%;margin:0}@media (max-height: 760px){ion-content.auth-content[_ngcontent-%COMP%]::part(scroll){min-height:auto;justify-content:flex-start}}.login-title[_ngcontent-%COMP%]{color:#1e1946;font-weight:700;font-size:28px;margin-bottom:0;margin-top:0!important}.login-subtitle[_ngcontent-%COMP%]{color:var(--ion-color-darkgray-alt);font-size:16px;margin:.7em}.custom-form[_ngcontent-%COMP%]   .text-error[_ngcontent-%COMP%]{color:var(--ion-color-danger)}.custom-form[_ngcontent-%COMP%]   .forgot-password[_ngcontent-%COMP%]{color:var(--ion-color-tertiary);font-size:14px;text-align:right;margin-top:0;margin-bottom:0;font-weight:600}.custom-form[_ngcontent-%COMP%]   .border-container[_ngcontent-%COMP%]{display:flex;align-items:center}.custom-form[_ngcontent-%COMP%]   .border-container[_ngcontent-%COMP%]   div[_ngcontent-%COMP%]{width:100%;border:1px dashed var(--ion-color-light-alt)}.custom-form[_ngcontent-%COMP%]   .start-session[_ngcontent-%COMP%]{font-size:17px;color:#1e1946;text-align:center}.custom-form[_ngcontent-%COMP%]   .social-login[_ngcontent-%COMP%]{margin-top:30px;padding:0}.custom-form[_ngcontent-%COMP%]   .social-login[_ngcontent-%COMP%]   .fb-btn[_ngcontent-%COMP%]{color:#1c78f1;font-weight:bold}.custom-form[_ngcontent-%COMP%]   .social-login[_ngcontent-%COMP%]   .apple-btn[_ngcontent-%COMP%]{color:#000;font-weight:bold}.login-message[_ngcontent-%COMP%]{font-size:14px;color:var(--ion-color-dark)}.login-message[_ngcontent-%COMP%]   .stronger[_ngcontent-%COMP%]{font-weight:bold;text-decoration:underline;font-size:15px}.login-error-message[_ngcontent-%COMP%]   a[_ngcontent-%COMP%]{height:20px;text-decoration:underline}.agreement[_ngcontent-%COMP%]{margin-top:3em!important;font-size:13px;color:var(--ion-color-gray-alt);text-align:center}.agreement[_ngcontent-%COMP%]   .stronger[_ngcontent-%COMP%]{color:var(--ion-color-tertiary);text-decoration:underline;margin-left:5px;margin-right:5px}#login-title-container[_ngcontent-%COMP%]{display:block;margin-bottom:.8em!important}",
                  ],
                })),
                e
              );
            })(),
          },
        ];
      let O = (() => {
          class e {}
          return (
            (e.ɵfac = function (t) {
              return new (t || e)();
            }),
            (e.ɵmod = h.oAB({ type: e })),
            (e.ɵinj = h.cJS({ imports: [[a.Bz.forChild(L)], a.Bz] })),
            e
          );
        })(),
        U = (() => {
          class e {}
          return (
            (e.ɵfac = function (t) {
              return new (t || e)();
            }),
            (e.ɵmod = h.oAB({ type: e })),
            (e.ɵinj = h.cJS({ imports: [[i.ez, o.u5, o.UX, r.aw, s.Pc, O]] })),
            e
          );
        })();
    },
  },
]);
