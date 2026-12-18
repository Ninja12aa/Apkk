"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [646, 6782],
  {
    46782: function (t, e, i) {
      i.d(e, {
        R: function () {
          return n;
        },
      });
      var o = i(85345);
      function n(t) {
        return (e) => e.lift(new r(t));
      }
      class r {
        constructor(t) {
          this.notifier = t;
        }
        call(t, e) {
          const i = new s(t),
            n = (0, o.ft)(this.notifier, new o.IY(i));
          return n && !i.seenValue ? (i.add(n), e.subscribe(i)) : i;
        }
      }
      class s extends o.Ds {
        constructor(t) {
          (super(t), (this.seenValue = !1));
        }
        notifyNext() {
          ((this.seenValue = !0), this.complete());
        }
        notifyComplete() {}
      }
    },
    50646: function (t, e, i) {
      (i.r(e),
        i.d(e, {
          LoginPageModule: function () {
            return R;
          },
        }));
      var o = i(38583),
        n = i(3679),
        r = i(5469),
        s = i(94490),
        a = i(34481),
        l = i(97582),
        c = i(9980),
        u = i(94185),
        h = i(85650),
        d = i(79765),
        g = i(46782),
        p = i(88720),
        m = i(73287),
        f = i(77668),
        v = i(71155),
        _ = i(73071),
        w = i(75489),
        A = i(88270),
        Z = i(47293),
        y = i(48129),
        S = i(52165);
      const C = ["turnstileContainer"];
      function T(t, e) {
        if (1 & t) {
          const t = p.EpF();
          (p.TgZ(0, "ion-buttons", 45),
            p.TgZ(1, "ion-button", 46),
            p.NdJ("click", function () {
              return (p.CHM(t), p.oxw().showRegisterForm());
            }),
            p._UZ(2, "ion-icon", 47),
            p.qZA(),
            p.qZA());
        }
      }
      function P(t, e) {
        (1 & t &&
          (p.TgZ(0, "p", 48),
          p._UZ(1, "ion-icon", 49),
          p._uU(2),
          p.ALo(3, "translate"),
          p.qZA()),
          2 & t &&
            (p.xp6(2), p.hij(" ", p.lcZ(3, 1, "login_page.write_email"), " ")));
      }
      function x(t, e) {
        if (
          (1 & t &&
            (p.TgZ(0, "p", 48), p._UZ(1, "ion-icon", 49), p._uU(2), p.qZA()),
          2 & t)
        ) {
          const t = p.oxw();
          (p.xp6(2), p.hij(" ", t.formErrors.email, " "));
        }
      }
      function b(t, e) {
        if (1 & t) {
          const t = p.EpF();
          (p.TgZ(0, "ion-icon", 50),
            p.NdJ("click", function (e) {
              return (p.CHM(t), p.oxw().onPasswordAutofillClick(e));
            }),
            p.qZA());
        }
        if (2 & t) {
          const t = p.oxw();
          p.ekj("with-eye", t.hasPasswordValue());
        }
      }
      function E(t, e) {
        if (1 & t) {
          const t = p.EpF();
          (p.TgZ(0, "ion-icon", 51),
            p.NdJ("click", function () {
              p.CHM(t);
              const e = p.oxw();
              return (e.showPassword = !e.showPassword);
            }),
            p.qZA());
        }
        if (2 & t) {
          const t = p.oxw();
          p.Q6J("name", t.showPassword ? "eye-off-outline" : "eye-outline");
        }
      }
      function k(t, e) {
        (1 & t &&
          (p.TgZ(0, "p", 52),
          p._UZ(1, "ion-icon", 49),
          p.TgZ(2, "span"),
          p._uU(3),
          p.ALo(4, "translate"),
          p.qZA(),
          p.qZA()),
          2 & t &&
            (p.xp6(3),
            p.hij(" ", p.lcZ(4, 1, "login_page.write_password_access"), " ")));
      }
      function q(t, e) {
        if (
          (1 & t &&
            (p.TgZ(0, "p", 48), p._UZ(1, "ion-icon", 49), p._uU(2), p.qZA()),
          2 & t)
        ) {
          const t = p.oxw();
          (p.xp6(2), p.hij(" ", t.formErrors.plainPassword, " "));
        }
      }
      function L(t, e) {
        if (1 & t) {
          const t = p.EpF();
          (p.TgZ(0, "p", 53),
            p._UZ(1, "ion-icon", 49),
            p._uU(2),
            p.ALo(3, "translate"),
            p.TgZ(4, "span", 54),
            p._uU(5),
            p.ALo(6, "translate"),
            p.TgZ(7, "a", 55),
            p.NdJ("click", function () {
              return (p.CHM(t), p.oxw().goToForgotPassword());
            }),
            p._uU(8),
            p.ALo(9, "translate"),
            p.qZA(),
            p._uU(10),
            p.ALo(11, "translate"),
            p.qZA(),
            p.qZA());
        }
        if (2 & t) {
          const t = p.oxw();
          (p.xp6(2),
            p.hij(" ", p.lcZ(3, 5, "login_page.wrong_email_password"), " "),
            p.xp6(2),
            p.Q6J("hidden", t.invalidLoginAttempts <= 2),
            p.xp6(1),
            p.hij(" ", p.lcZ(6, 7, "login_page.forgot_desc_1"), " "),
            p.xp6(3),
            p.Oqu(p.lcZ(9, 9, "login_page.forgot_desc_2")),
            p.xp6(2),
            p.hij(" ", p.lcZ(11, 11, "login_page.forgot_desc_3"), " "));
        }
      }
      function O(t, e) {
        if (
          (1 & t &&
            (p.TgZ(0, "p", 59), p._UZ(1, "ion-icon", 49), p._uU(2), p.qZA()),
          2 & t)
        ) {
          const t = p.oxw(2);
          (p.xp6(2), p.hij(" ", t.captchaErrorMsg, " "));
        }
      }
      function F(t, e) {
        if (
          (1 & t &&
            (p.TgZ(0, "ion-row", 56),
            p._UZ(1, "div", null, 57),
            p.YNc(3, O, 3, 1, "p", 58),
            p.qZA()),
          2 & t)
        ) {
          const t = p.oxw();
          (p.xp6(3), p.Q6J("ngIf", t.captchaErrorMsg));
        }
      }
      function I(t, e) {
        if (1 & t) {
          const t = p.EpF();
          (p.TgZ(0, "ion-col", 60),
            p.TgZ(1, "ion-button", 61),
            p.NdJ("click", function () {
              return (p.CHM(t), p.oxw().loginWithApple());
            }),
            p._UZ(2, "ion-icon", 62),
            p._uU(3),
            p.ALo(4, "translate"),
            p.qZA(),
            p.qZA());
        }
        2 & t &&
          (p.xp6(3), p.hij(" ", p.lcZ(4, 1, "login_page.apple_btn"), " "));
      }
      const M = function (t) {
          return { "header-bg": t };
        },
        N = [
          {
            path: "",
            component: (() => {
              class t {
                constructor(t, e, i, o, r, s, a, c, u, h, g, p, m, f, v, _, w) {
                  ((this.storage = t),
                    (this.navCtrl = e),
                    (this.actionSheetCtrl = i),
                    (this.formBuilder = o),
                    (this.menuCtrl = r),
                    (this.platform = s),
                    (this.device = a),
                    (this.signInWithApple = c),
                    (this._languageService = u),
                    (this._translate = h),
                    (this.userService = g),
                    (this.authService = p),
                    (this._utilsService = m),
                    (this._contactService = f),
                    (this._analyticsService = v),
                    (this._turnstileService = _),
                    (this.zone = w),
                    (this.scrollHeader = !1),
                    (this.formErrors = { email: "", plainPassword: "" }),
                    (this.showSignApple = !1),
                    (this.showRegister = !1),
                    (this.loading = null),
                    (this.hiddenChat = !1),
                    (this.showPassword = !1),
                    (this.invalidLoginAttempts = 0),
                    (this.onBackButtonEvent = null),
                    (this.onResumeEvent = null),
                    (this.captchaRequired = !1),
                    (this.captchaToken = null),
                    (this.captchaErrorMsg = null),
                    (this.turnstileContainerEl = null),
                    (this.lastAutofillLoginAttemptKey = null),
                    (this.showPasswordAutofillKeyAfterCancel = !1),
                    (this.hasLocalSavedCredentials = !1),
                    (this.passwordFocusAutofillTimer = null),
                    (this.passwordAutofillPending = !1),
                    (this.emailFocusAutofillTimer = null),
                    (this.emailAutofillPending = !1),
                    (this.emailPickerShownThisSession = !1),
                    (this.passwordPickerShownThisSession = !1),
                    (this.destroy$ = new d.xQ()),
                    this.storage.ready().then(() => {
                      t.get("profile")
                        .then((t) => {
                          this.user = String(t);
                        })
                        .catch(console.log);
                    }),
                    (this.form = this.formBuilder.group({
                      username: ["", [n.kI.required, n.kI.email]],
                      password: ["", [n.kI.required, n.kI.min(4)]],
                    })),
                    this._contactService.clearContactLists(),
                    (this.onResumeEvent = this.platform.resume.subscribe(() =>
                      (0, l.mG)(this, void 0, void 0, function* () {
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
                  (this.checkIsCaptchaRequired(),
                    this.platform.ready().then(() =>
                      (0, l.mG)(this, void 0, void 0, function* () {
                        this.platform.is("ios") &&
                          this.device.version &&
                          parseFloat(this.device.version) >= 13 &&
                          (this.showSignApple = !0);
                        const t =
                          yield this.authService.getLocalCredentialsForLogin();
                        ((this.hasLocalSavedCredentials = !(
                          !(null == t ? void 0 : t.username) ||
                          !(null == t ? void 0 : t.password)
                        )),
                          (null == t ? void 0 : t.username) &&
                            this.form.controls.username.setValue(t.username));
                      }),
                    ));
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
                    this._turnstileService.remove(),
                    this.clearPasswordFocusAutofillTimer(),
                    this.clearEmailFocusAutofillTimer(),
                    this.destroy$.next(),
                    this.destroy$.complete());
                }
                onPasswordInputFocus() {
                  if (
                    ((this.hiddenChat = !0),
                    !this.passwordPickerShownThisSession)
                  ) {
                    if (
                      ((this.passwordPickerShownThisSession = !0),
                      !this.platform.is("ios"))
                    )
                      return void this.requestAutofillCredentials("password");
                    (this.clearPasswordFocusAutofillTimer(),
                      (this.passwordFocusAutofillTimer = setTimeout(() => {
                        ((this.passwordFocusAutofillTimer = null),
                          !this.hasPasswordValue() &&
                            !this.passwordAutofillPending &&
                            ((this.passwordAutofillPending = !0),
                            this.requestAutofillCredentials("password").finally(
                              () => {
                                this.passwordAutofillPending = !1;
                              },
                            )));
                      }, 400)));
                  }
                }
                onPasswordInputBlur() {
                  ((this.hiddenChat = !1),
                    this.clearPasswordFocusAutofillTimer(),
                    this.syncNativeInputsIntoForm());
                }
                onEmailInputBlur() {
                  ((this.hiddenChat = !1),
                    this.clearEmailFocusAutofillTimer(),
                    this.syncNativeInputsIntoForm());
                }
                onEmailInputFocus() {
                  if (
                    ((this.hiddenChat = !0), !this.emailPickerShownThisSession)
                  ) {
                    if (
                      ((this.emailPickerShownThisSession = !0),
                      !this.platform.is("ios"))
                    )
                      return void this.requestAutofillCredentials("email");
                    (this.clearEmailFocusAutofillTimer(),
                      (this.emailFocusAutofillTimer = setTimeout(() => {
                        ((this.emailFocusAutofillTimer = null),
                          !(
                            this.emailAutofillPending ||
                            ((this.form.controls.username.value || "")
                              .toString()
                              .trim() &&
                              !this.form.controls.username.pristine)
                          ) &&
                            ((this.emailAutofillPending = !0),
                            this.requestAutofillCredentials("email").finally(
                              () => {
                                this.emailAutofillPending = !1;
                              },
                            )));
                      }, 400)));
                  }
                }
                clearEmailFocusAutofillTimer() {
                  this.emailFocusAutofillTimer &&
                    (clearTimeout(this.emailFocusAutofillTimer),
                    (this.emailFocusAutofillTimer = null));
                }
                syncNativeInputsIntoForm() {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    const t = this.readNativeInputValue("login-username"),
                      e = this.readNativeInputValue("login-password");
                    let i = !1;
                    (t &&
                      this.form.controls.username.value !== t &&
                      (this.zone.run(() =>
                        this.form.controls.username.setValue(t),
                      ),
                      (i = !0)),
                      e &&
                        this.form.controls.password.value !== e &&
                        (this.zone.run(() =>
                          this.form.controls.password.setValue(e),
                        ),
                        (i = !0)),
                      i &&
                        (yield this.zone.run(() =>
                          this.tryAutoLoginAfterAutofill(),
                        )));
                  });
                }
                readNativeInputValue(t) {
                  var e;
                  const i = document.getElementById(t);
                  if (!i) return null;
                  const o =
                    i.querySelector("input") ||
                    (i.shadowRoot ? i.shadowRoot.querySelector("input") : null);
                  return o && null !== (e = o.value) && void 0 !== e ? e : null;
                }
                clearPasswordFocusAutofillTimer() {
                  this.passwordFocusAutofillTimer &&
                    (clearTimeout(this.passwordFocusAutofillTimer),
                    (this.passwordFocusAutofillTimer = null));
                }
                onLanguageSelection() {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    yield this._languageService.languageSelection();
                  });
                }
                getLanguageSelected() {
                  return this._languageService.getLanguage();
                }
                authenticate() {
                  ((this.error = ""),
                    (this.formErrors.email = ""),
                    (this.formErrors.plainPassword = ""),
                    this.login(this.form.value));
                }
                login(t) {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    !this.validateCaptcha() ||
                      (yield this._utilsService.showLoading(),
                      this.authService
                        .login(
                          t,
                          this._languageService.getLanguage(),
                          this.captchaToken,
                          this.getDeviceFingerprint(),
                        )
                        .subscribe(
                          (e) =>
                            (0, l.mG)(this, void 0, void 0, function* () {
                              if (
                                ((this.error = null),
                                yield this.authService.storeToken(e),
                                this.authService.onLoginSuccess.emit({}),
                                this._analyticsService
                                  .reconcileAttributionSync()
                                  .catch(() => {}),
                                this.userService.updateAppVersion(),
                                this.userService
                                  .setUserLastAccess()
                                  .subscribe((t) => {}),
                                this.userService
                                  .storeUserIpAddress()
                                  .subscribe((t) => {}),
                                this.userService
                                  .updateLanguage({
                                    language:
                                      this._languageService.getLanguage(),
                                  })
                                  .subscribe((t) => {}),
                                yield this._utilsService.dismissLoading(),
                                this._analyticsService.setFirebaseUserId(
                                  e.unique_id,
                                ),
                                yield this.handleCredentialSavePostLogin(
                                  t.username,
                                  t.password,
                                ),
                                t.isThirdPartyUser)
                              ) {
                                const e = t.thirdPartyProvider.toLowerCase();
                                (yield this.navCtrl.navigateRoot("home", {
                                  animationDirection: "forward",
                                }),
                                  yield this.logLoginEvent(e));
                              } else
                                (yield this.navCtrl.navigateRoot("home", {
                                  animationDirection: "forward",
                                }),
                                  yield this.logLoginEvent("email"));
                            }),
                          (t) =>
                            (0, l.mG)(this, void 0, void 0, function* () {
                              (this.invalidLoginAttempts++,
                                (this.error = t),
                                t.form_errors &&
                                  (this.formErrors = t.form_errors),
                                this.shakeInputs(),
                                this.resetTurnstile(),
                                this.checkIsCaptchaRequired(),
                                yield this._utilsService.dismissLoading());
                            }),
                        ));
                  });
                }
                loginWithFacebook() {
                  var t, e, i, o, n;
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    try {
                      const r = ["email", "public_profile"],
                        s = yield u.J.login({ permissions: r }),
                        a =
                          (null === (t = null == s ? void 0 : s.accessToken) ||
                          void 0 === t
                            ? void 0
                            : t.token) ||
                          (null ===
                            (i =
                              null === (e = s) || void 0 === e
                                ? void 0
                                : e.authenticationToken) || void 0 === i
                            ? void 0
                            : i.token) ||
                          null;
                      if (!a) return;
                      const l = 2 === (a.match(/\./g) || []).length;
                      let c = "",
                        h = null,
                        d = null;
                      if (l) {
                        const t = this.decodeFacebookLimitedJwtPayload(a);
                        ((c = (null == t ? void 0 : t.name) || ""),
                          (h = (null == t ? void 0 : t.email) || null),
                          (d =
                            (null == t ? void 0 : t.sub) ||
                            (null ===
                              (o = null == s ? void 0 : s.accessToken) ||
                            void 0 === o
                              ? void 0
                              : o.userId) ||
                            null));
                      } else {
                        const t = yield u.J.getProfile({
                          fields: ["id", "email", "name"],
                        });
                        ((c = (null == t ? void 0 : t.name) || ""),
                          (h = (null == t ? void 0 : t.email) || null),
                          (d =
                            (null == t ? void 0 : t.id) ||
                            (null ===
                              (n = null == s ? void 0 : s.accessToken) ||
                            void 0 === n
                              ? void 0
                              : n.userId) ||
                            null));
                      }
                      if (!d)
                        return void (yield this._utilsService.showErrorAlert(
                          this._utilsService.messages.GENERAL_ERROR,
                        ));
                      this.signup(
                        {
                          full_name: c,
                          username: h,
                          password: Math.random().toString(36).slice(-8),
                          oauth_id: d,
                        },
                        !0,
                        "FACEBOOK",
                        a,
                      );
                    } catch (r) {
                      (console.error("[loginWithFacebook] error:", r),
                        yield this._utilsService.showErrorAlert(
                          this._utilsService.messages.GENERAL_ERROR,
                        ));
                    }
                  });
                }
                decodeFacebookLimitedJwtPayload(t) {
                  try {
                    const e = t.split(".");
                    if (3 !== e.length) return null;
                    let i = e[1].replace(/-/g, "+").replace(/_/g, "/");
                    const o = i.length % 4;
                    return (o && (i += "=".repeat(4 - o)), JSON.parse(atob(i)));
                  } catch (e) {
                    return null;
                  }
                }
                loginWithApple() {
                  const t = this;
                  this.signInWithApple
                    .signin({
                      requestedScopes: [
                        c.Y.ASAuthorizationScopeFullName,
                        c.Y.ASAuthorizationScopeEmail,
                      ],
                    })
                    .then((e) =>
                      (0, l.mG)(this, void 0, void 0, function* () {
                        var i, o;
                        const n = (
                          ((null === (i = e.fullName) || void 0 === i
                            ? void 0
                            : i.givenName) || "") +
                          " " +
                          ((null === (o = e.fullName) || void 0 === o
                            ? void 0
                            : o.familyName) || "")
                        ).trim();
                        e.identityToken
                          ? t.signup(
                              {
                                full_name: n,
                                username: e.email || null,
                                password: Math.random().toString(36).slice(-8),
                                oauth_id: e.user,
                              },
                              !0,
                              "APPLE",
                              e.identityToken,
                            )
                          : yield t._utilsService.showErrorAlert(
                              t._utilsService.messages.GENERAL_ERROR,
                            );
                      }),
                    )
                    .catch((e) =>
                      (0, l.mG)(this, void 0, void 0, function* () {
                        var i;
                        console.error("[loginWithApple] error:", e);
                        const o =
                          null === (i = e) || void 0 === i ? void 0 : i.code;
                        "1001" === o ||
                          1001 === o ||
                          (yield t._utilsService.showErrorAlert(
                            t._utilsService.messages.GENERAL_ERROR,
                          ));
                      }),
                    );
                }
                signup(t, e = !1, i = null, o = null) {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    (yield this._utilsService.showLoading(),
                      this.authService
                        .register(
                          {
                            form: {
                              full_name: t.full_name,
                              email: t.username,
                              plainPassword: t.password,
                              oauth_id: t.oauth_id,
                            },
                            extra: {
                              country: null,
                              isThirdPartyUser: e,
                              thirdPartyProvider: i,
                            },
                          },
                          this._languageService.getLanguage(),
                        )
                        .subscribe(
                          (n) => {
                            "ok" == n.status
                              ? (this._utilsService.dismissLoading(),
                                this.logSignUpEvent(
                                  e ? i.toLowerCase() : "email",
                                ),
                                this.login({
                                  username: t.username,
                                  password: t.password,
                                }))
                              : e &&
                                "FACEBOOK_REGISTERED" == n.status &&
                                (this._utilsService.dismissLoading(),
                                this.login({
                                  username: n.email,
                                  oauth_id: t.oauth_id,
                                  isThirdPartyUser: e,
                                  thirdPartyProvider: i,
                                  thirdPartyToken: o,
                                }));
                          },
                          (t) => {
                            (this._utilsService.dismissLoading(),
                              t.form_errors
                                ? (this.formErrors = t.form_errors)
                                : (this.error = t));
                          },
                        ));
                  });
                }
                requestPhoneNumber() {}
                showRegisterForm() {
                  ((this.formErrors.email = ""),
                    (this.formErrors.plainPassword = ""),
                    this.navCtrl.navigateForward("/register"));
                }
                goToForgotPassword() {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    yield this.navCtrl.navigateForward(
                      "forgot-password/step-one",
                    );
                  });
                }
                goToSupportChat() {
                  this._utilsService.openSupportChat(!1, !0);
                }
                onKeyupEnter() {
                  this.form.controls.username.valid &&
                    this.form.controls.password.valid &&
                    this.authenticate();
                }
                logLoginEvent(t) {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    this._analyticsService.logFirebaseEvent(
                      this._analyticsService.FIREBASE_EVENTS.LOGIN,
                      { method: t },
                    );
                    try {
                      yield this._analyticsService.logFacebookEvent(
                        this._analyticsService.FACEBOOK_EVENTS.LOGIN,
                        { login_method: t },
                      );
                    } catch (e) {
                      console.error("Error logging Facebook login event:", e);
                    }
                  });
                }
                logSignUpEvent(t) {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    this._analyticsService.logFirebaseEvent(
                      this._analyticsService.FIREBASE_EVENTS.SIGN_UP,
                      { method: t },
                    );
                    try {
                      yield this._analyticsService.logFacebookEvent(
                        this._analyticsService.FACEBOOK_EVENTS
                          .COMPLETE_REGISTRATION,
                        { fb_registration_method: t, action_source: "app" },
                      );
                    } catch (e) {
                      console.error(
                        "Error logging Facebook registration event:",
                        e,
                      );
                    }
                    this._analyticsService.logBranchCompleteRegistration(t);
                  });
                }
                onScroll(t) {
                  this.scrollHeader = t.detail.scrollTop >= h.V;
                }
                shakeInputs() {
                  window.matchMedia("(prefers-reduced-motion: reduce)")
                    .matches ||
                    ["login-input-email", "login-input-password"].forEach(
                      (t) => {
                        const e = document.getElementById(t);
                        !e ||
                          (e.classList.remove("rr-input-shake"),
                          e.classList.add("rr-input-shake"),
                          setTimeout(
                            () => e.classList.remove("rr-input-shake"),
                            400,
                          ));
                      },
                    );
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
                checkIsCaptchaRequired() {
                  this.authService
                    .isCaptchaRequired()
                    .pipe((0, g.R)(this.destroy$))
                    .subscribe((t) => {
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
                        ((this.captchaToken = t),
                          (this.captchaErrorMsg = null));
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
                requestAutofillCredentials(t, e = !1, i = !1) {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    const o = (this.form.controls.username.value || "")
                      .toString()
                      .trim()
                      .toLowerCase();
                    if (
                      ("email" === t &&
                        o &&
                        !e &&
                        !this.form.controls.username.pristine) ||
                      ("password" === t && this.hasPasswordValue() && !e)
                    )
                      return;
                    const n = this.authService.getCredentialsForLogin();
                    let r = yield this.platform.is("ios")
                      ? n
                      : Promise.race([
                          n,
                          new Promise((t) => setTimeout(() => t(null), 5e3)),
                        ]);
                    if (!r) {
                      if (
                        (this.authService.wasLastCredentialLookupCanceled() &&
                          (this.showPasswordAutofillKeyAfterCancel = !0),
                        !i ||
                          this.authService.wasLastCredentialLookupCanceled() ||
                          !this.hasLocalSavedCredentials)
                      )
                        return;
                      {
                        const t =
                          yield this.authService.getLocalCredentialsForLogin();
                        if (
                          !(null == t ? void 0 : t.username) ||
                          !(null == t ? void 0 : t.password)
                        )
                          return;
                        r = { username: t.username, password: t.password };
                      }
                    }
                    this.showPasswordAutofillKeyAfterCancel = !1;
                    const s = (r.username || "")
                        .toString()
                        .trim()
                        .toLowerCase(),
                      a = this.form.controls.username.pristine,
                      c = this.platform.is("ios");
                    yield this.zone.run(() =>
                      (0, l.mG)(this, void 0, void 0, function* () {
                        if (!o || e || (a && c))
                          return (
                            this.form.controls.username.setValue(r.username),
                            this.form.controls.password.setValue(r.password),
                            void (yield this.tryAutoLoginAfterAutofill())
                          );
                        o === s &&
                          ("email" === t &&
                            this.form.controls.username.setValue(r.username),
                          this.form.controls.password.setValue(r.password),
                          yield this.tryAutoLoginAfterAutofill());
                      }),
                    );
                  });
                }
                hasPasswordValue() {
                  return (
                    (this.form.controls.password.value || "").toString()
                      .length > 0
                  );
                }
                hasUsernameForPasswordAutofill() {
                  return !!(this.form.controls.username.value || "")
                    .toString()
                    .trim();
                }
                shouldShowPasswordAutofillIcon() {
                  return (
                    this.hasLocalSavedCredentials ||
                    this.showPasswordAutofillKeyAfterCancel ||
                    (this.authService.hasPositiveNativeCredentialAccess() &&
                      this.hasUsernameForPasswordAutofill())
                  );
                }
                onPasswordAutofillClick(t) {
                  (t.preventDefault(),
                    t.stopPropagation(),
                    this.requestAutofillCredentials("password", !0, !0));
                }
                tryAutoLoginAfterAutofill() {
                  var t;
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    if (
                      (this.captchaRequired && !this.captchaToken) ||
                      !this.form.controls.username.valid ||
                      !this.form.controls.password.valid
                    )
                      return;
                    const e = (this.form.controls.username.value || "")
                        .toString()
                        .trim()
                        .toLowerCase(),
                      i = (this.form.controls.password.value || "").toString();
                    if (!e || !i) return;
                    const o = `${e}::${i}`;
                    if (this.lastAutofillLoginAttemptKey === o) return;
                    this.lastAutofillLoginAttemptKey = o;
                    const n = document.activeElement;
                    (null === (t = null == n ? void 0 : n.blur) ||
                      void 0 === t ||
                      t.call(n),
                      this.authenticate());
                  });
                }
                handleCredentialSavePostLogin(t, e) {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    if (!t || !e) return;
                    const i = yield this.authService.storeCredentialsForLogin(
                      t,
                      e,
                    );
                    (yield this.authService.saveCredentialsLocalWithConsent(
                      t,
                      e,
                    ),
                      "saved" === i &&
                        this.platform.is("android") &&
                        (yield new Promise((t) => setTimeout(t, 1200))));
                  });
                }
              }
              return (
                (t.ɵfac = function (e) {
                  return new (e || t)(
                    p.Y36(m.Ke),
                    p.Y36(s.SH),
                    p.Y36(s.BX),
                    p.Y36(n.qu),
                    p.Y36(s._q),
                    p.Y36(s.t4),
                    p.Y36(f.A),
                    p.Y36(c.s),
                    p.Y36(v.T),
                    p.Y36(r.sK),
                    p.Y36(_.K),
                    p.Y36(w.e),
                    p.Y36(A.F),
                    p.Y36(Z.y),
                    p.Y36(y.y),
                    p.Y36(S.J),
                    p.Y36(p.R0b),
                  );
                }),
                (t.ɵcmp = p.Xpm({
                  type: t,
                  selectors: [["app-login"]],
                  viewQuery: function (t, e) {
                    if ((1 & t && p.Gf(C, 5), 2 & t)) {
                      let t;
                      p.iGM((t = p.CRH())) && (e.turnstileContainer = t.first);
                    }
                  },
                  decls: 89,
                  vars: 62,
                  consts: [
                    [3, "ngClass"],
                    ["slot", "start", 4, "ngIf"],
                    ["mode", "ios"],
                    ["src", "assets/imgs/logo-short-r.png", 1, "main-logo"],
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
                    [1, "login-container"],
                    ["id", "login-title-container"],
                    ["size", "12", 1, "ion-text-center"],
                    [1, "login-title"],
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
                    ["id", "login-input-email", 1, "rr-acf-input"],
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
                      "login-username",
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
                    ["class", "text-error", 4, "ngIf"],
                    [
                      "id",
                      "login-input-password",
                      1,
                      "rr-acf-input",
                      "rr-acf-input-password",
                    ],
                    [
                      "formControlName",
                      "password",
                      "name",
                      "password",
                      "autocomplete",
                      "current-password",
                      "autocapitalize",
                      "off",
                      "autocorrect",
                      "off",
                      "spellcheck",
                      "false",
                      "id",
                      "login-password",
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
                    [
                      "class",
                      "autofill-toggle icon-action",
                      "src",
                      "../assets/imgs/key-password.svg",
                      3,
                      "with-eye",
                      "click",
                      4,
                      "ngIf",
                    ],
                    [
                      "class",
                      "visibility-toggle icon-action",
                      "slot",
                      "end",
                      3,
                      "name",
                      "click",
                      4,
                      "ngIf",
                    ],
                    ["class", "text-error color-danger", 4, "ngIf"],
                    [1, "forgot-password", 3, "click"],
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
                    [1, "ion-margin-top", "ion-margin-bottom"],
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
                    [1, "social-login", "ion-margin-bottom"],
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
                    [1, "text-error"],
                    ["name", "close-circle"],
                    [
                      "src",
                      "../assets/imgs/key-password.svg",
                      1,
                      "autofill-toggle",
                      "icon-action",
                      3,
                      "click",
                    ],
                    [
                      "slot",
                      "end",
                      1,
                      "visibility-toggle",
                      "icon-action",
                      3,
                      "name",
                      "click",
                    ],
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
                  template: function (t, e) {
                    (1 & t &&
                      (p.TgZ(0, "ion-header", 0),
                      p.TgZ(1, "ion-toolbar"),
                      p.YNc(2, T, 3, 0, "ion-buttons", 1),
                      p.TgZ(3, "ion-title", 2),
                      p._UZ(4, "img", 3),
                      p.qZA(),
                      p.TgZ(5, "ion-buttons", 4),
                      p.TgZ(6, "ion-chip", 5),
                      p.NdJ("click", function () {
                        return e.onLanguageSelection();
                      }),
                      p.TgZ(7, "ion-avatar"),
                      p._UZ(8, "img", 6),
                      p.qZA(),
                      p.TgZ(9, "ion-label"),
                      p._uU(10),
                      p.ALo(11, "uppercase"),
                      p.qZA(),
                      p._UZ(12, "ion-icon", 7),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.TgZ(13, "ion-content", 8),
                      p.NdJ("ionScroll", function (t) {
                        return e.onScroll(t);
                      }),
                      p.TgZ(14, "form", 9),
                      p.NdJ("ngSubmit", function () {
                        return e.authenticate();
                      }),
                      p.TgZ(15, "ion-grid", 10),
                      p.TgZ(16, "ion-row", 11),
                      p.TgZ(17, "ion-col", 12),
                      p.TgZ(18, "h2", 13),
                      p._uU(19),
                      p.ALo(20, "translate"),
                      p.qZA(),
                      p.TgZ(21, "p", 14),
                      p.NdJ("click", function () {
                        return e.showRegisterForm();
                      }),
                      p._uU(22),
                      p.ALo(23, "translate"),
                      p.TgZ(24, "ion-text", 15),
                      p._uU(25),
                      p.ALo(26, "translate"),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.TgZ(27, "ion-row"),
                      p.TgZ(28, "ion-col", 16),
                      p.TgZ(29, "div", 17),
                      p.TgZ(30, "ion-input", 18),
                      p.NdJ("keyup", function (t) {
                        return e._utilsService.onEmailKeyUp(
                          t,
                          e.form,
                          "username",
                        );
                      })("keyup.enter", function () {
                        return e.onKeyupEnter();
                      })("ionFocus", function () {
                        return e.onEmailInputFocus();
                      })("ionBlur", function () {
                        return e.onEmailInputBlur();
                      }),
                      p.ALo(31, "translate"),
                      p._UZ(32, "ion-icon", 19),
                      p.qZA(),
                      p.qZA(),
                      p.YNc(33, P, 4, 3, "p", 20),
                      p.YNc(34, x, 3, 1, "p", 20),
                      p.qZA(),
                      p.TgZ(35, "ion-col", 16),
                      p.TgZ(36, "div", 21),
                      p.TgZ(37, "ion-input", 22),
                      p.NdJ("ionFocus", function () {
                        return e.onPasswordInputFocus();
                      })("ionBlur", function () {
                        return e.onPasswordInputBlur();
                      })("keyup", function () {
                        return (e.error = "");
                      })("keyup.enter", function () {
                        return e.onKeyupEnter();
                      }),
                      p.ALo(38, "translate"),
                      p._UZ(39, "ion-icon", 23),
                      p.qZA(),
                      p.YNc(40, b, 1, 2, "ion-icon", 24),
                      p.YNc(41, E, 1, 1, "ion-icon", 25),
                      p.qZA(),
                      p.YNc(42, k, 5, 3, "p", 26),
                      p.YNc(43, q, 3, 1, "p", 20),
                      p.qZA(),
                      p.qZA(),
                      p.TgZ(44, "ion-row"),
                      p.TgZ(45, "ion-col", 16),
                      p.TgZ(46, "p", 27),
                      p.NdJ("click", function () {
                        return e.goToForgotPassword();
                      }),
                      p._uU(47),
                      p.ALo(48, "translate"),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.YNc(49, L, 12, 13, "p", 28),
                      p.YNc(50, F, 4, 1, "ion-row", 29),
                      p.TgZ(51, "ion-row", 30),
                      p.TgZ(52, "ion-col", 16),
                      p.TgZ(53, "ion-button", 31),
                      p._uU(54),
                      p.ALo(55, "translate"),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.TgZ(56, "ion-grid", 32),
                      p.TgZ(57, "ion-row", 33),
                      p.TgZ(58, "ion-col", 34),
                      p._UZ(59, "div"),
                      p.qZA(),
                      p.TgZ(60, "ion-col", 35),
                      p.TgZ(61, "span"),
                      p._uU(62),
                      p.ALo(63, "translate"),
                      p.qZA(),
                      p.qZA(),
                      p.TgZ(64, "ion-col", 34),
                      p._UZ(65, "div"),
                      p.qZA(),
                      p.qZA(),
                      p.TgZ(66, "ion-row", 33),
                      p.TgZ(67, "ion-col", 36),
                      p.TgZ(68, "ion-button", 37),
                      p.NdJ("click", function () {
                        return e.loginWithFacebook();
                      }),
                      p._UZ(69, "ion-icon", 38),
                      p._uU(70),
                      p.ALo(71, "translate"),
                      p.qZA(),
                      p.qZA(),
                      p.YNc(72, I, 5, 3, "ion-col", 39),
                      p.qZA(),
                      p.TgZ(73, "p", 40),
                      p._uU(74),
                      p.ALo(75, "translate"),
                      p._UZ(76, "br"),
                      p.TgZ(77, "span", 41),
                      p.NdJ("click", function () {
                        return e.goToTermsAndConditions();
                      }),
                      p._uU(78),
                      p.ALo(79, "translate"),
                      p.qZA(),
                      p.TgZ(80, "span"),
                      p._uU(81),
                      p.ALo(82, "translate"),
                      p.qZA(),
                      p.TgZ(83, "span", 41),
                      p.NdJ("click", function () {
                        return e.goToPrivacyPolicy();
                      }),
                      p._uU(84),
                      p.ALo(85, "translate"),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.TgZ(86, "ion-fab", 42),
                      p.TgZ(87, "ion-fab-button", 43),
                      p.NdJ("click", function () {
                        return e.goToSupportChat();
                      }),
                      p._UZ(88, "img", 44),
                      p.qZA(),
                      p.qZA()),
                      2 & t &&
                        (p.Q6J("ngClass", p.VKq(60, M, e.scrollHeader)),
                        p.xp6(2),
                        p.Q6J("ngIf", e.showRegister),
                        p.xp6(6),
                        p.Q6J(
                          "src",
                          "assets/imgs/lang_" +
                            e.getLanguageSelected() +
                            ".svg",
                          p.LSH,
                        ),
                        p.xp6(2),
                        p.Oqu(p.lcZ(11, 32, e.getLanguageSelected())),
                        p.xp6(3),
                        p.Q6J("scrollEvents", !0),
                        p.xp6(1),
                        p.Q6J("formGroup", e.form),
                        p.xp6(5),
                        p.hij(
                          " ",
                          p.lcZ(20, 34, "login_page.access_acc_title"),
                          " ",
                        ),
                        p.xp6(3),
                        p.hij(" ", p.lcZ(23, 36, "login_page.create_acc"), " "),
                        p.xp6(3),
                        p.hij(
                          " ",
                          p.lcZ(26, 38, "login_page.create_acc_2"),
                          " ",
                        ),
                        p.xp6(5),
                        p.s9C("placeholder", p.lcZ(31, 40, "login_page.email")),
                        p.xp6(3),
                        p.Q6J(
                          "ngIf",
                          e.form.controls.username.dirty &&
                            !e.form.controls.username.valid &&
                            !e.formErrors.email,
                        ),
                        p.xp6(1),
                        p.Q6J("ngIf", e.formErrors.email),
                        p.xp6(3),
                        p.s9C(
                          "placeholder",
                          p.lcZ(38, 42, "login_page.password"),
                        ),
                        p.Q6J("type", e.showPassword ? "text" : "password"),
                        p.xp6(3),
                        p.Q6J("ngIf", e.shouldShowPasswordAutofillIcon()),
                        p.xp6(1),
                        p.Q6J("ngIf", e.hasPasswordValue()),
                        p.xp6(1),
                        p.Q6J(
                          "ngIf",
                          e.form.controls.password.dirty &&
                            !e.form.controls.password.valid &&
                            !e.formErrors.plainPassword,
                        ),
                        p.xp6(1),
                        p.Q6J("ngIf", e.formErrors.plainPassword),
                        p.xp6(4),
                        p.Oqu(p.lcZ(48, 44, "login_page.forgot_password")),
                        p.xp6(2),
                        p.Q6J("ngIf", e.error),
                        p.xp6(1),
                        p.Q6J("ngIf", e.captchaRequired),
                        p.xp6(3),
                        p.Q6J(
                          "disabled",
                          e.form.controls.username.invalid ||
                            e.form.controls.password.invalid,
                        ),
                        p.xp6(1),
                        p.hij(" ", p.lcZ(55, 46, "login_page.access"), " "),
                        p.xp6(8),
                        p.Oqu(p.lcZ(63, 48, "login_page.access_with")),
                        p.xp6(5),
                        p.Q6J("size", e.showSignApple ? "6" : "12"),
                        p.xp6(3),
                        p.hij(" ", p.lcZ(71, 50, "login_page.fb_btn"), " "),
                        p.xp6(2),
                        p.Q6J("ngIf", e.showSignApple),
                        p.xp6(2),
                        p.hij(
                          "",
                          p.lcZ(75, 52, "login_page.agreement_1_2"),
                          " ",
                        ),
                        p.xp6(4),
                        p.Oqu(p.lcZ(79, 54, "login_page.agreement_2")),
                        p.xp6(3),
                        p.Oqu(p.lcZ(82, 56, "login_page.agreement_3")),
                        p.xp6(3),
                        p.Oqu(p.lcZ(85, 58, "login_page.agreement_4")),
                        p.xp6(2),
                        p.Q6J("hidden", e.hiddenChat)));
                  },
                  directives: [
                    s.Gu,
                    o.mk,
                    s.sr,
                    o.O5,
                    s.wd,
                    s.Sm,
                    s.hM,
                    s.BJ,
                    s.Q$,
                    s.gu,
                    s.W2,
                    n._Y,
                    n.JL,
                    n.sg,
                    s.jY,
                    s.Nd,
                    s.wI,
                    s.yW,
                    s.pK,
                    s.j9,
                    n.JJ,
                    n.u,
                    s.YG,
                    s.IJ,
                    s.W4,
                  ],
                  pipes: [o.gd, r.X$],
                  styles: [
                    "ion-content.auth-content[_ngcontent-%COMP%]::part(scroll){min-height:calc(100dvh - 0px);min-height:calc(100dvh - var(--offset-top, 0px));display:flex;flex-direction:column;justify-content:center}.auth-form[_ngcontent-%COMP%]{width:100%}.auth-form[_ngcontent-%COMP%]   ion-grid[_ngcontent-%COMP%]{width:100%;margin:0}@media (max-height: 760px){ion-content.auth-content[_ngcontent-%COMP%]::part(scroll){min-height:auto;justify-content:flex-start}}.login-title[_ngcontent-%COMP%]{color:#1e1946;font-weight:700;font-size:28px;margin-bottom:0;margin-top:0!important}.login-subtitle[_ngcontent-%COMP%]{color:var(--ion-color-darkgray-alt);font-size:16px;margin:.7em}.custom-form[_ngcontent-%COMP%]   .text-error[_ngcontent-%COMP%]{color:var(--ion-color-danger)}.custom-form[_ngcontent-%COMP%]   .forgot-password[_ngcontent-%COMP%]{color:var(--ion-color-tertiary);font-size:14px;text-align:right;margin-top:0;margin-bottom:0;font-weight:600}.custom-form[_ngcontent-%COMP%]   .border-container[_ngcontent-%COMP%]{display:flex;align-items:center}.custom-form[_ngcontent-%COMP%]   .border-container[_ngcontent-%COMP%]   div[_ngcontent-%COMP%]{width:100%;border:1px dashed var(--ion-color-light-alt)}.custom-form[_ngcontent-%COMP%]   .start-session[_ngcontent-%COMP%]{font-size:17px;color:#1e1946;text-align:center}.custom-form[_ngcontent-%COMP%]   .social-login[_ngcontent-%COMP%]{margin-top:30px;padding:0}.custom-form[_ngcontent-%COMP%]   .social-login[_ngcontent-%COMP%]   .fb-btn[_ngcontent-%COMP%]{color:#1c78f1;font-weight:bold}.custom-form[_ngcontent-%COMP%]   .social-login[_ngcontent-%COMP%]   .apple-btn[_ngcontent-%COMP%]{color:#000;font-weight:bold}.login-message[_ngcontent-%COMP%]{font-size:14px;color:var(--ion-color-dark)}.login-message[_ngcontent-%COMP%]   .stronger[_ngcontent-%COMP%]{font-weight:bold;text-decoration:underline;font-size:15px}.login-error-message[_ngcontent-%COMP%]   a[_ngcontent-%COMP%]{height:20px;text-decoration:underline}.agreement[_ngcontent-%COMP%]{margin-top:3em!important;font-size:13px;color:var(--ion-color-gray-alt);text-align:center}.agreement[_ngcontent-%COMP%]   .stronger[_ngcontent-%COMP%]{color:var(--ion-color-tertiary);text-decoration:underline;margin-left:5px;margin-right:5px}#login-title-container[_ngcontent-%COMP%]{display:block;margin-bottom:.8em!important}.rr-acf-input-password[_ngcontent-%COMP%]   ion-input.password[_ngcontent-%COMP%]{--padding-end: 64px !important}.rr-acf-input-password[_ngcontent-%COMP%]   ion-icon.icon-action[_ngcontent-%COMP%]{width:22px;height:22px;border-radius:20px;display:flex;align-items:center;justify-content:center;font-size:14px!important;color:var(--ion-color-darkgray-alt)!important;line-height:1;-webkit-user-select:none;-moz-user-select:none;user-select:none;-webkit-tap-highlight-color:transparent;transition:transform .12s ease,opacity .12s ease}.rr-acf-input-password[_ngcontent-%COMP%]   ion-icon.icon-action[_ngcontent-%COMP%]:active{background:transparent;opacity:.72;transform:translateY(-50%) scale(.96)}.rr-acf-input-password[_ngcontent-%COMP%]   ion-icon.autofill-toggle[_ngcontent-%COMP%]{position:absolute;top:50%;right:14px;transform:translateY(-50%);color:var(--ion-color-medium);font-size:19px;cursor:pointer;z-index:3}.rr-acf-input-password[_ngcontent-%COMP%]   ion-icon.autofill-toggle.with-eye[_ngcontent-%COMP%]{right:44px}.rr-acf-input-password[_ngcontent-%COMP%]   ion-icon.autofill-toggle.disabled[_ngcontent-%COMP%]{opacity:.35;pointer-events:none}.rr-acf-input-password[_ngcontent-%COMP%]   ion-icon.visibility-toggle.icon-action[_ngcontent-%COMP%]{right:10px!important;top:50%!important;transform:translateY(-50%)}",
                  ],
                })),
                t
              );
            })(),
          },
        ];
      let U = (() => {
          class t {}
          return (
            (t.ɵfac = function (e) {
              return new (e || t)();
            }),
            (t.ɵmod = p.oAB({ type: t })),
            (t.ɵinj = p.cJS({ imports: [[a.Bz.forChild(N)], a.Bz] })),
            t
          );
        })(),
        R = (() => {
          class t {}
          return (
            (t.ɵfac = function (e) {
              return new (e || t)();
            }),
            (t.ɵmod = p.oAB({ type: t })),
            (t.ɵinj = p.cJS({ imports: [[o.ez, n.u5, n.UX, r.aw, s.Pc, U]] })),
            t
          );
        })();
    },
  },
]);
