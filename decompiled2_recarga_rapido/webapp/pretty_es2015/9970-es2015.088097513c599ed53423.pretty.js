"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [9970, 6782],
  {
    46782: function (e, n, t) {
      t.d(n, {
        R: function () {
          return i;
        },
      });
      var o = t(85345);
      function i(e) {
        return (n) => n.lift(new a(e));
      }
      class a {
        constructor(e) {
          this.notifier = e;
        }
        call(e, n) {
          const t = new r(e),
            i = (0, o.ft)(this.notifier, new o.IY(t));
          return i && !t.seenValue ? (t.add(i), n.subscribe(t)) : t;
        }
      }
      class r extends o.Ds {
        constructor(e) {
          (super(e), (this.seenValue = !1));
        }
        notifyNext() {
          ((this.seenValue = !0), this.complete());
        }
        notifyComplete() {}
      }
    },
    19970: function (e, n, t) {
      (t.r(n),
        t.d(n, {
          ProfilePageModule: function () {
            return E;
          },
        }));
      var o = t(38583),
        i = t(3679),
        a = t(5469),
        r = t(94490),
        s = t(34481),
        l = t(97582),
        c = t(1272),
        p = t(19115),
        g = t(58393),
        d = t(85650),
        u = t(50970),
        f = t(79765),
        h = t(46782),
        _ = t(88720),
        m = t(73071),
        v = t(75489),
        x = t(88270),
        b = t(49736),
        Z = t(56046),
        w = t(71155),
        C = t(48129);
      function P(e, n) {
        1 & e &&
          (_.TgZ(0, "div", 19),
          _._UZ(1, "div", 20),
          _._UZ(2, "div", 21),
          _._UZ(3, "div", 22),
          _.qZA());
      }
      const k = function () {
        return [1, 2, 3, 4];
      };
      function A(e, n) {
        (1 & e &&
          (_.TgZ(0, "div", 12),
          _._UZ(1, "div", 13),
          _._UZ(2, "div", 14),
          _._UZ(3, "div", 15),
          _._UZ(4, "div", 16),
          _.TgZ(5, "div", 17),
          _.YNc(6, P, 4, 0, "div", 18),
          _.qZA(),
          _.qZA()),
          2 & e && (_.xp6(6), _.Q6J("ngForOf", _.DdM(1, k))));
      }
      function q(e, n) {
        if (
          (1 & e &&
            (_.TgZ(0, "span", 56), _._uU(1), _.ALo(2, "number"), _.qZA()),
          2 & e)
        ) {
          const e = _.oxw(3);
          (_.xp6(1),
            _.AsE(
              " ",
              e.currency_symbol,
              "",
              _.xi3(2, 2, e.balance, "1.2-2"),
              " ",
            ));
        }
      }
      function O(e, n) {
        1 & e && _._UZ(0, "span", 57);
      }
      function y(e, n) {
        if (1 & e) {
          const e = _.EpF();
          (_.TgZ(0, "div", 49),
            _.TgZ(1, "div", 50),
            _.TgZ(2, "span", 51),
            _._uU(3),
            _.ALo(4, "translate"),
            _.qZA(),
            _.YNc(5, q, 3, 5, "span", 52),
            _.YNc(6, O, 1, 0, "span", 53),
            _.qZA(),
            _.TgZ(7, "ion-button", 54),
            _.NdJ("click", function () {
              return (_.CHM(e), _.oxw(2).openAddFundsModal());
            }),
            _._UZ(8, "ion-icon", 55),
            _.qZA(),
            _.qZA());
        }
        if (2 & e) {
          const e = _.oxw(2);
          (_.xp6(3),
            _.Oqu(_.lcZ(4, 3, "home_page.balance")),
            _.xp6(2),
            _.Q6J("ngIf", null !== e.balance),
            _.xp6(1),
            _.Q6J("ngIf", null === e.balance));
        }
      }
      function M(e, n) {
        if (1 & e) {
          const e = _.EpF();
          (_.TgZ(0, "button", 58),
            _.NdJ("click", function () {
              return (_.CHM(e), _.oxw(2).removeAcc());
            }),
            _._UZ(1, "ion-icon", 59),
            _._uU(2),
            _.ALo(3, "translate"),
            _.qZA());
        }
        2 & e &&
          (_.xp6(2),
          _.hij(" ", _.lcZ(3, 1, "profile_page.remove_acc_btn_confirm"), " "));
      }
      function S(e, n) {
        if (1 & e) {
          const e = _.EpF();
          (_.TgZ(0, "div", 23),
            _.TgZ(1, "div", 24),
            _.TgZ(2, "div", 25),
            _.TgZ(3, "span", 26),
            _._uU(4),
            _.qZA(),
            _.qZA(),
            _.TgZ(5, "h2", 27),
            _._uU(6),
            _.qZA(),
            _.TgZ(7, "p", 28),
            _._uU(8),
            _.qZA(),
            _.qZA(),
            _.YNc(9, y, 9, 5, "div", 29),
            _.TgZ(10, "div", 30),
            _.TgZ(11, "span", 31),
            _._uU(12),
            _.ALo(13, "translate"),
            _.qZA(),
            _.TgZ(14, "div", 32),
            _.TgZ(15, "div", 33),
            _._UZ(16, "ion-icon", 34),
            _.TgZ(17, "div", 35),
            _.TgZ(18, "span", 36),
            _._uU(19),
            _.ALo(20, "translate"),
            _.qZA(),
            _.TgZ(21, "span", 37),
            _._uU(22),
            _.qZA(),
            _.qZA(),
            _.qZA(),
            _.TgZ(23, "div", 38),
            _.NdJ("click", function () {
              return (_.CHM(e), _.oxw().copyEmail());
            }),
            _._UZ(24, "ion-icon", 39),
            _.TgZ(25, "div", 35),
            _.TgZ(26, "span", 36),
            _._uU(27),
            _.ALo(28, "translate"),
            _.qZA(),
            _.TgZ(29, "span", 37),
            _._uU(30),
            _.qZA(),
            _.qZA(),
            _._UZ(31, "ion-icon", 40),
            _.qZA(),
            _.TgZ(32, "div", 38),
            _.NdJ("click", function () {
              return (_.CHM(e), _.oxw().openChangePhoneNumberModal());
            }),
            _._UZ(33, "ion-icon", 41),
            _.TgZ(34, "div", 35),
            _.TgZ(35, "span", 36),
            _._uU(36),
            _.ALo(37, "translate"),
            _.qZA(),
            _.TgZ(38, "span", 37),
            _._uU(39),
            _.ALo(40, "translate"),
            _.qZA(),
            _.qZA(),
            _._UZ(41, "ion-icon", 42),
            _.qZA(),
            _.TgZ(42, "div", 33),
            _._UZ(43, "ion-icon", 43),
            _.TgZ(44, "div", 35),
            _.TgZ(45, "span", 36),
            _._uU(46),
            _.ALo(47, "translate"),
            _.qZA(),
            _.TgZ(48, "span", 37),
            _._uU(49),
            _.qZA(),
            _.qZA(),
            _.qZA(),
            _.qZA(),
            _.qZA(),
            _.TgZ(50, "div", 30),
            _.TgZ(51, "span", 31),
            _._uU(52),
            _.ALo(53, "translate"),
            _.qZA(),
            _.TgZ(54, "div", 32),
            _.TgZ(55, "div", 44),
            _.NdJ("click", function () {
              return (_.CHM(e), _.oxw().languageSelection());
            }),
            _._UZ(56, "ion-icon", 45),
            _.TgZ(57, "span", 36),
            _._uU(58),
            _.ALo(59, "translate"),
            _.qZA(),
            _.TgZ(60, "span", 37),
            _._uU(61),
            _.qZA(),
            _._UZ(62, "ion-icon", 42),
            _.qZA(),
            _.qZA(),
            _.qZA(),
            _.TgZ(63, "div", 30),
            _.TgZ(64, "span", 31),
            _._uU(65),
            _.ALo(66, "translate"),
            _.qZA(),
            _.TgZ(67, "div", 32),
            _.TgZ(68, "div", 44),
            _.NdJ("click", function () {
              return (_.CHM(e), _.oxw().openChangePasswordModal());
            }),
            _._UZ(69, "ion-icon", 46),
            _.TgZ(70, "span", 36),
            _._uU(71),
            _.ALo(72, "translate"),
            _.qZA(),
            _.TgZ(73, "span", 37),
            _._uU(74, "\u2022\u2022\u2022\u2022\u2022\u2022"),
            _.qZA(),
            _._UZ(75, "ion-icon", 42),
            _.qZA(),
            _.qZA(),
            _.qZA(),
            _.YNc(76, M, 4, 3, "button", 47),
            _.TgZ(77, "p", 48),
            _._uU(78),
            _.ALo(79, "translate"),
            _.qZA(),
            _.qZA());
        }
        if (2 & e) {
          const e = _.oxw();
          (_.xp6(4),
            _.Oqu(e.getInitials()),
            _.xp6(2),
            _.Oqu(e.userProfile.name),
            _.xp6(2),
            _.Oqu(e.userProfile.email),
            _.xp6(1),
            _.Q6J("ngIf", e.canSeeCallingCardService),
            _.xp6(3),
            _.Oqu(_.lcZ(13, 21, "profile_page.account_section")),
            _.xp6(7),
            _.Oqu(_.lcZ(20, 23, "profile_page.name_label")),
            _.xp6(3),
            _.Oqu(e.userProfile.name),
            _.xp6(5),
            _.Oqu(_.lcZ(28, 25, "profile_page.email_label")),
            _.xp6(3),
            _.Oqu(e.userProfile.email),
            _.xp6(6),
            _.Oqu(_.lcZ(37, 27, "profile_page.phone_label")),
            _.xp6(3),
            _.Oqu(
              e.userProfile.phone
                ? "+" + e.userProfile.phone
                : _.lcZ(40, 29, "profile_page.added_phone"),
            ),
            _.xp6(7),
            _.Oqu(_.lcZ(47, 31, "profile_page.country_label")),
            _.xp6(3),
            _.Oqu(e.userProfile.country),
            _.xp6(3),
            _.Oqu(_.lcZ(53, 33, "profile_page.preferences_section")),
            _.xp6(6),
            _.Oqu(_.lcZ(59, 35, "profile_page.lng_label")),
            _.xp6(3),
            _.Oqu(e.getLanguageNameSelected()),
            _.xp6(4),
            _.Oqu(_.lcZ(66, 37, "profile_page.security_section")),
            _.xp6(6),
            _.Oqu(_.lcZ(72, 39, "profile_page.pass_label")),
            _.xp6(5),
            _.Q6J("ngIf", e.allow_remove_acc),
            _.xp6(2),
            _.AsE(
              "",
              _.lcZ(79, 41, "profile_page.version_label"),
              " ",
              e.appVersion,
              "",
            ));
        }
      }
      const T = function (e) {
          return { "header-bg": e };
        },
        U = [
          {
            path: "",
            component: (() => {
              class e {
                constructor(e, n, t, o, i, a, r, s, c, p, g, d) {
                  ((this.navCtrl = e),
                    (this.platform = n),
                    (this._translate = t),
                    (this._userService = o),
                    (this._authService = i),
                    (this._utilsService = a),
                    (this._callService = r),
                    (this._fundsService = s),
                    (this._languageService = c),
                    (this._analyticsService = p),
                    (this.alertCtrl = g),
                    (this.modalCtrl = d),
                    (this.userProfile = null),
                    (this.scrollHeader = !1),
                    (this.onBackButtonEvent = null),
                    (this.onValidatePhoneNumberSuccess = null),
                    (this.onRefreshBalance = null),
                    (this.languages = []),
                    (this.selectedLng = ""),
                    (this.allow_remove_acc = !1),
                    (this.balance = null),
                    (this.currency_symbol = ""),
                    (this.canSeeCallingCardService = !1),
                    (this.appVersion = ""),
                    (this.viewLeave$ = new f.xQ()),
                    (this.languages = this._languageService.getLanguages()),
                    (this.selectedLng = this._languageService.selected),
                    (this.compareLang = this.compareLanguageFn),
                    (this.onValidatePhoneNumberSuccess =
                      this._callService.onValidatePhoneNumberSuccess.subscribe(
                        (e) =>
                          (0, l.mG)(this, void 0, void 0, function* () {
                            (this.loadProfileData(),
                              yield this._utilsService.showSuccessAlert(
                                this._translate.instant(
                                  "profile_page.number_updated",
                                ),
                              ));
                          }),
                      )),
                    (this.onRefreshBalance =
                      this._fundsService.onRefreshBalance.subscribe(() => {
                        this.loadBalance(!0);
                      })),
                    this.platform.ready().then(() => {
                      ((this.onBackButtonEvent =
                        this.platform.backButton.subscribeWithPriority(1, (e) =>
                          (0, l.mG)(this, void 0, void 0, function* () {
                            yield this.goToHome();
                          }),
                        )),
                        (this.appVersion = this.platform.is("ios")
                          ? String(u.y.app_versions.ios.version)
                          : String(u.y.app_versions.android.version)));
                    }));
                }
                ngOnInit() {}
                ionViewWillEnter() {
                  (this.loadProfileData(),
                    this.loadBalance(),
                    this._utilsService
                      .getConfig()
                      .pipe((0, h.R)(this.viewLeave$))
                      .subscribe((e) => {
                        ((this.allow_remove_acc = e.allow_remove_acc),
                          (this.currency_symbol = e.currency_symbol),
                          (this.canSeeCallingCardService =
                            e.canSeeCallingCardService));
                      }));
                }
                ionViewWillLeave() {
                  this.viewLeave$.next();
                }
                ionViewDidEnter() {
                  (this._analyticsService.logFirebaseEvent(
                    this._analyticsService.CUSTOM_EVENTS.RR_PAGE_VIEW_PROFILE,
                  ),
                    this._analyticsService.setFirebaseScreenName(
                      "profile",
                      "ProfilePage",
                    ));
                }
                ngOnDestroy() {
                  var e;
                  (this.onBackButtonEvent.unsubscribe(),
                    this.onValidatePhoneNumberSuccess.unsubscribe(),
                    null === (e = this.onRefreshBalance) ||
                      void 0 === e ||
                      e.unsubscribe(),
                    this.viewLeave$.next(),
                    this.viewLeave$.complete());
                }
                loadProfileData() {
                  this._userService
                    .getUserProfileData(!0)
                    .pipe((0, h.R)(this.viewLeave$))
                    .subscribe((e) => {
                      this.userProfile = e.data;
                    });
                }
                loadBalance(e = !1) {
                  this._fundsService
                    .getBalance(e)
                    .pipe((0, h.R)(this.viewLeave$))
                    .subscribe((e) => {
                      this.balance = parseFloat(e.balance);
                    });
                }
                openAddFundsModal() {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    yield (yield this.modalCtrl.create({
                      component: g.n,
                      cssClass: "addFundsModal custom-transparent-modal",
                      componentProps: { data: {} },
                    })).present();
                  });
                }
                openChangePasswordModal() {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    (yield this._utilsService.showLoading(!0),
                      yield (yield this.modalCtrl.create({
                        component: c.w,
                        cssClass: "addFundsModal custom-transparent-modal",
                        componentProps: {
                          data: { username: this.userProfile.email },
                        },
                      })).present(),
                      yield this._utilsService.dismissLoading());
                  });
                }
                openChangePhoneNumberModal() {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    (yield this._utilsService.showLoading(!0),
                      yield (yield this.modalCtrl.create({
                        component: p.l,
                        cssClass: "addFundsModal custom-transparent-modal",
                        componentProps: {
                          data: {
                            countryCode: this.userProfile.country_code,
                            canSkipVerification: !0,
                          },
                        },
                      })).present(),
                      yield this._utilsService.dismissLoading());
                  });
                }
                goToSupportChat() {
                  this._utilsService.openSupportChat();
                }
                goToHome() {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    yield this.navCtrl.navigateRoot("home");
                  });
                }
                compareLanguageFn(e, n) {
                  return e === n;
                }
                copyEmail() {
                  var e;
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    if (
                      null === (e = this.userProfile) || void 0 === e
                        ? void 0
                        : e.email
                    ) {
                      try {
                        yield navigator.clipboard.writeText(
                          this.userProfile.email,
                        );
                      } catch (n) {}
                      yield this._utilsService.showToast(
                        "bottom",
                        this.userProfile.email,
                        [],
                        2e3,
                      );
                    }
                  });
                }
                getInitials() {
                  var e;
                  return (
                    null === (e = this.userProfile) || void 0 === e
                      ? void 0
                      : e.name
                  )
                    ? this.userProfile.name
                        .split(" ")
                        .filter((e) => e.length > 0)
                        .slice(0, 2)
                        .map((e) => e[0].toUpperCase())
                        .join("")
                    : "";
                }
                getLanguageNameSelected() {
                  return this._languageService.getLanguageName();
                }
                languageSelection() {
                  return this._languageService.languageSelection();
                }
                onScroll(e) {
                  this.scrollHeader = e.detail.scrollTop >= d.V;
                }
                removeAcc() {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    yield (yield this.alertCtrl.create({
                      cssClass: "custom-alert",
                      header: this._translate.instant(
                        "profile_page.remove_acc_confirm",
                      ),
                      message: this._translate.instant(
                        "profile_page.remove_acc_text",
                      ),
                      buttons: [
                        {
                          text: this._translate.instant(
                            "profile_page.remove_acc_btn_cancel",
                          ),
                          cssClass: "custom-alert-cancel-btn",
                          handler: () => {},
                        },
                        {
                          text: this._translate.instant(
                            "profile_page.remove_acc_btn_confirm",
                          ),
                          cssClass: "custom-alert-accept-btn",
                          handler: () =>
                            (0, l.mG)(this, void 0, void 0, function* () {
                              (this._analyticsService.trackCustomerIoEvent(
                                "account_removal_requested",
                              ),
                                yield this._utilsService.showLoading(),
                                yield this._userService.removeAcc().subscribe(),
                                yield this._utilsService.dismissLoading(),
                                yield this._utilsService.showSuccessAlert(
                                  this._translate.instant(
                                    "profile_page.remove_acc_success_text",
                                  ),
                                  this._translate.instant(
                                    "profile_page.remove_acc_success_header",
                                  ),
                                ),
                                yield this._authService.logout(!0),
                                yield this.navCtrl.navigateRoot("login"));
                            }),
                        },
                      ],
                    })).present();
                  });
                }
              }
              return (
                (e.ɵfac = function (n) {
                  return new (n || e)(
                    _.Y36(r.SH),
                    _.Y36(r.t4),
                    _.Y36(a.sK),
                    _.Y36(m.K),
                    _.Y36(v.e),
                    _.Y36(x.F),
                    _.Y36(b.M),
                    _.Y36(Z.B),
                    _.Y36(w.T),
                    _.Y36(C.y),
                    _.Y36(r.Br),
                    _.Y36(r.IN),
                  );
                }),
                (e.ɵcmp = _.Xpm({
                  type: e,
                  selectors: [["app-profile"]],
                  decls: 16,
                  vars: 9,
                  consts: [
                    [3, "ngClass"],
                    ["slot", "start"],
                    ["menu", "main-content", 1, "menu-btn"],
                    ["src", "assets/imgs/menu_outline.svg"],
                    [2, "padding", "0px"],
                    ["slot", "end"],
                    [1, "ion-padding", 3, "scrollEvents", "ionScroll"],
                    ["class", "pf-skeleton", 4, "ngIf"],
                    ["class", "pf", 4, "ngIf"],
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
                    [1, "pf-skeleton"],
                    [1, "pf-skeleton-avatar", "skel-shimmer"],
                    [1, "pf-skeleton-name", "skel-shimmer"],
                    [1, "pf-skeleton-email", "skel-shimmer"],
                    [
                      1,
                      "pf-skeleton-section",
                      "skel-shimmer",
                      2,
                      "margin-top",
                      "24px",
                    ],
                    [1, "pf-skeleton-card"],
                    ["class", "pf-skeleton-row", 4, "ngFor", "ngForOf"],
                    [1, "pf-skeleton-row"],
                    [1, "pf-skeleton-icon", "skel-shimmer"],
                    [1, "pf-skeleton-label", "skel-shimmer"],
                    [1, "pf-skeleton-value", "skel-shimmer"],
                    [1, "pf"],
                    [1, "pf-header"],
                    [1, "pf-avatar"],
                    [1, "pf-avatar-initials"],
                    [1, "pf-name"],
                    [1, "pf-email"],
                    ["class", "pf-balance-card", 4, "ngIf"],
                    [1, "pf-section"],
                    [1, "pf-section-label"],
                    [1, "pf-card"],
                    [1, "pf-row", "pf-row--stacked"],
                    ["name", "person-outline", 1, "pf-row-icon"],
                    [1, "pf-row-content"],
                    [1, "pf-row-label"],
                    [1, "pf-row-value"],
                    [1, "pf-row", "pf-row--stacked", 3, "click"],
                    ["name", "mail-outline", 1, "pf-row-icon"],
                    ["name", "copy-outline", 1, "pf-row-arrow"],
                    ["name", "call-outline", 1, "pf-row-icon"],
                    ["name", "chevron-forward-outline", 1, "pf-row-arrow"],
                    ["name", "globe-outline", 1, "pf-row-icon"],
                    [1, "pf-row", 3, "click"],
                    ["name", "language-outline", 1, "pf-row-icon"],
                    ["name", "lock-closed-outline", 1, "pf-row-icon"],
                    ["class", "pf-logout-btn", 3, "click", 4, "ngIf"],
                    [1, "pf-app-version"],
                    [1, "pf-balance-card"],
                    [1, "pf-balance-info"],
                    [1, "pf-balance-label"],
                    ["class", "pf-balance-amount", 4, "ngIf"],
                    ["class", "pf-balance-amount-skel skel-shimmer", 4, "ngIf"],
                    ["shape", "round", 1, "pf-balance-refill", 3, "click"],
                    ["slot", "icon-only", "src", "assets/imgs/wallet-add.svg"],
                    [1, "pf-balance-amount"],
                    [1, "pf-balance-amount-skel", "skel-shimmer"],
                    [1, "pf-logout-btn", 3, "click"],
                    ["name", "log-out-outline"],
                  ],
                  template: function (e, n) {
                    (1 & e &&
                      (_.TgZ(0, "ion-header", 0),
                      _.TgZ(1, "ion-toolbar"),
                      _.TgZ(2, "ion-buttons", 1),
                      _.TgZ(3, "ion-menu-button", 2),
                      _._UZ(4, "ion-icon", 3),
                      _.qZA(),
                      _.qZA(),
                      _.TgZ(5, "ion-title", 4),
                      _._uU(6),
                      _.ALo(7, "translate"),
                      _.qZA(),
                      _.TgZ(8, "ion-buttons", 5),
                      _._UZ(9, "ion-button"),
                      _.qZA(),
                      _.qZA(),
                      _.qZA(),
                      _.TgZ(10, "ion-content", 6),
                      _.NdJ("ionScroll", function (e) {
                        return n.onScroll(e);
                      }),
                      _.YNc(11, A, 7, 2, "div", 7),
                      _.YNc(12, S, 80, 43, "div", 8),
                      _.qZA(),
                      _.TgZ(13, "ion-fab", 9),
                      _.TgZ(14, "ion-fab-button", 10),
                      _.NdJ("click", function () {
                        return n.goToSupportChat();
                      }),
                      _._UZ(15, "img", 11),
                      _.qZA(),
                      _.qZA()),
                      2 & e &&
                        (_.Q6J("ngClass", _.VKq(7, T, n.scrollHeader)),
                        _.xp6(6),
                        _.hij(" ", _.lcZ(7, 5, "profile_page.title"), " "),
                        _.xp6(4),
                        _.Q6J("scrollEvents", !0),
                        _.xp6(1),
                        _.Q6J("ngIf", !n.userProfile),
                        _.xp6(1),
                        _.Q6J("ngIf", n.userProfile)));
                  },
                  directives: [
                    r.Gu,
                    o.mk,
                    r.sr,
                    r.Sm,
                    r.fG,
                    r.gu,
                    r.wd,
                    r.YG,
                    r.W2,
                    o.O5,
                    r.IJ,
                    r.W4,
                    o.sg,
                  ],
                  pipes: [a.X$, o.JJ],
                  styles: [
                    '@charset "UTF-8";.pf-skeleton[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:center;padding-top:16px}.pf-skeleton-avatar[_ngcontent-%COMP%]{width:80px;height:80px;border-radius:50%}.pf-skeleton-name[_ngcontent-%COMP%]{width:160px;height:16px;margin-top:14px}.pf-skeleton-email[_ngcontent-%COMP%]{width:200px;height:12px;margin-top:8px}.pf-skeleton-section[_ngcontent-%COMP%]{width:80px;height:12px;align-self:flex-start;margin-top:16px}.pf-skeleton-card[_ngcontent-%COMP%]{width:100%;background:#fff;border-radius:16px;border:1px solid #E9ECF4;margin-top:8px;overflow:hidden}.pf-skeleton-row[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:12px;gap:12px;padding:16px}.pf-skeleton-row[_ngcontent-%COMP%] + .pf-skeleton-row[_ngcontent-%COMP%]{border-top:1px solid #F3F4F8}.pf-skeleton-icon[_ngcontent-%COMP%]{width:24px;height:24px;border-radius:8px;flex-shrink:0}.pf-skeleton-label[_ngcontent-%COMP%]{width:70px;height:14px}.pf-skeleton-value[_ngcontent-%COMP%]{width:120px;height:14px;margin-left:auto}.pf[_ngcontent-%COMP%]{padding-bottom:80px}.pf-header[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:center;padding:16px 0 24px}.pf-avatar[_ngcontent-%COMP%]{width:80px;height:80px;border-radius:50%;background:var(--rr-btn-primary-bg);display:flex;align-items:center;justify-content:center;box-shadow:0 4px 16px #5550e24d}.pf-avatar-initials[_ngcontent-%COMP%]{font-size:28px;font-weight:700;color:#fff;letter-spacing:1px}.pf-name[_ngcontent-%COMP%]{font-size:20px;font-weight:700;color:var(--ion-color-dark);margin:12px 0 2px;text-align:center}.pf-email[_ngcontent-%COMP%]{font-size:14px;color:#7a7d90;margin:0;text-align:center}.pf-balance-card[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;grid-gap:12px;gap:12px;margin:0 0 20px;padding:16px 18px;border-radius:18px;background:linear-gradient(135deg,var(--rr-btn-primary-bg) 0%,#7a7fff 100%);box-shadow:0 8px 20px #5550e247;color:#fff}.pf-balance-info[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:4px;gap:4px;min-width:0;flex:1}.pf-balance-label[_ngcontent-%COMP%]{font-size:12px;font-weight:600;text-transform:uppercase;letter-spacing:.8px;color:#ffffffbf}.pf-balance-amount[_ngcontent-%COMP%]{font-size:26px;font-weight:800;letter-spacing:-.4px;line-height:1;color:#fff;white-space:nowrap}.pf-balance-amount-skel[_ngcontent-%COMP%]{width:100px;height:24px;border-radius:6px;background:rgba(255,255,255,.28)}.pf-balance-refill[_ngcontent-%COMP%]{--background: rgba(255, 255, 255, .18);--background-hover: rgba(255, 255, 255, .24);--background-activated: rgba(255, 255, 255, .3);--background-focused: rgba(255, 255, 255, .24);--color: #fff;--padding-start: 0;--padding-end: 0;--box-shadow: none;width:44px;height:44px;margin:0;flex-shrink:0}.pf-balance-refill[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:24px;color:#fff}.pf-section[_ngcontent-%COMP%]{margin-bottom:16px}.pf-section-label[_ngcontent-%COMP%]{display:block;font-size:12px;font-weight:700;color:#7a7d90;text-transform:uppercase;letter-spacing:.8px;margin:0 0 8px 4px}.pf-card[_ngcontent-%COMP%]{background:#fff;border-radius:16px;border:1px solid #E9ECF4;box-shadow:0 1px 4px #0000000a;overflow:hidden}.pf-row[_ngcontent-%COMP%]{display:flex;align-items:center;padding:15px 16px;grid-gap:12px;gap:12px;cursor:default;transition:background .15s ease}.pf-row[_ngcontent-%COMP%] + .pf-row[_ngcontent-%COMP%]{border-top:1px solid #F3F4F8}.pf-row[_ngcontent-%COMP%]:has(.pf-row-arrow){cursor:pointer}.pf-row[_ngcontent-%COMP%]:has(.pf-row-arrow):active{background:#FAFAFF}.pf-row-icon[_ngcontent-%COMP%]{font-size:22px;color:var(--rr-btn-primary-bg);flex-shrink:0}.pf-row-label[_ngcontent-%COMP%]{font-size:15px;font-weight:500;color:#555770;white-space:nowrap}.pf-row-value[_ngcontent-%COMP%]{font-size:15px;font-weight:600;color:var(--ion-color-dark);margin-left:auto;text-align:right;min-width:0}.pf-row-value--truncate[_ngcontent-%COMP%]{overflow:hidden;text-overflow:ellipsis;white-space:nowrap;max-width:180px}.pf-row-arrow[_ngcontent-%COMP%]{font-size:16px;color:#b4b6c8;flex-shrink:0}.pf-row--stacked[_ngcontent-%COMP%]{align-items:center}.pf-row--stacked[_ngcontent-%COMP%]   .pf-row-content[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:2px;gap:2px;flex:1;min-width:0}.pf-row--stacked[_ngcontent-%COMP%]   .pf-row-label[_ngcontent-%COMP%]{font-size:12px;font-weight:600;color:#7a7d90;text-transform:uppercase;letter-spacing:.4px}.pf-row--stacked[_ngcontent-%COMP%]   .pf-row-value[_ngcontent-%COMP%]{margin-left:0;text-align:left;word-break:break-word}.pf-logout-btn[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:center;grid-gap:8px;gap:8px;width:100%;padding:16px;margin-top:8px;border-radius:16px;border:1px solid #FCCACA;background:#FFF5F5;color:#e74c3c;font-size:15px;font-weight:700;cursor:pointer;transition:background .15s ease;-webkit-tap-highlight-color:transparent}.pf-logout-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px}.pf-logout-btn[_ngcontent-%COMP%]:active{background:#FFE8E8}.pf-app-version[_ngcontent-%COMP%]{margin-top:16px;margin-bottom:24px;text-align:center;font-size:12px;color:#9aa0a6}',
                  ],
                })),
                e
              );
            })(),
          },
        ];
      let L = (() => {
        class e {}
        return (
          (e.ɵfac = function (n) {
            return new (n || e)();
          }),
          (e.ɵmod = _.oAB({ type: e })),
          (e.ɵinj = _.cJS({ imports: [[s.Bz.forChild(U)], s.Bz] })),
          e
        );
      })();
      var F = t(98894),
        N = t(76256);
      let E = (() => {
        class e {}
        return (
          (e.ɵfac = function (n) {
            return new (n || e)();
          }),
          (e.ɵmod = _.oAB({ type: e })),
          (e.ɵinj = _.cJS({
            imports: [
              [
                o.ez,
                i.u5,
                a.aw,
                r.Pc,
                L,
                F.ValidatePhoneNumberPageModule,
                N.ChangePasswordPageModule,
              ],
            ],
          })),
          e
        );
      })();
    },
  },
]);
