"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [5835, 9990, 7311, 6782],
  {
    46782: function (e, t, n) {
      n.d(t, {
        R: function () {
          return o;
        },
      });
      var i = n(85345);
      function o(e) {
        return (t) => t.lift(new a(e));
      }
      class a {
        constructor(e) {
          this.notifier = e;
        }
        call(e, t) {
          const n = new r(e),
            o = (0, i.ft)(this.notifier, new i.IY(n));
          return o && !n.seenValue ? (n.add(o), t.subscribe(n)) : n;
        }
      }
      class r extends i.Ds {
        constructor(e) {
          (super(e), (this.seenValue = !1));
        }
        notifyNext() {
          ((this.seenValue = !0), this.complete());
        }
        notifyComplete() {}
      }
    },
    18692: function (e, t, n) {
      n.d(t, {
        K: function () {
          return l;
        },
      });
      var i = n(38583),
        o = n(3679),
        a = n(5469),
        r = n(94490),
        s = n(22522),
        c = n(88720);
      let l = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = c.oAB({ type: e })),
          (e.ɵinj = c.cJS({ imports: [[i.ez, o.u5, o.UX, a.aw, r.Pc, s.D]] })),
          e
        );
      })();
    },
    39449: function (e, t, n) {
      n.d(t, {
        S: function () {
          return d;
        },
      });
      var i = n(38583),
        o = n(3679),
        a = n(5469),
        r = n(94490),
        s = n(22522),
        c = n(57311),
        l = n(18692),
        p = n(88720);
      let d = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = p.oAB({ type: e })),
          (e.ɵinj = p.cJS({
            imports: [
              [i.ez, o.u5, o.UX, a.aw, r.Pc, s.D, c.AddCardModalModule, l.K],
            ],
          })),
          e
        );
      })();
    },
    57311: function (e, t, n) {
      (n.r(t),
        n.d(t, {
          AddCardModalModule: function () {
            return _;
          },
        }));
      var i = n(38583),
        o = n(3679),
        a = n(5469),
        r = n(94490),
        s = n(34481),
        c = n(96750),
        l = n(88720);
      const p = [{ path: "", component: c.l }];
      let d = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = l.oAB({ type: e })),
          (e.ɵinj = l.cJS({ imports: [[s.Bz.forChild(p)], s.Bz] })),
          e
        );
      })();
      var u = n(80680),
        g = n(93319),
        h = n(22522),
        m = n(18692);
      let _ = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = l.oAB({ type: e })),
          (e.ɵinj = l.cJS({
            imports: [[i.ez, o.u5, o.UX, a.aw, r.Pc, d, u.J7, g.UV, h.D, m.K]],
          })),
          e
        );
      })();
    },
    59990: function (e, t, n) {
      (n.r(t),
        n.d(t, {
          AddFundsPageModule: function () {
            return _;
          },
        }));
      var i = n(38583),
        o = n(3679),
        a = n(5469),
        r = n(94490),
        s = n(34481),
        c = n(58393),
        l = n(88720);
      const p = [{ path: "", component: c.n }];
      let d = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = l.oAB({ type: e })),
          (e.ɵinj = l.cJS({ imports: [[s.Bz.forChild(p)], s.Bz] })),
          e
        );
      })();
      var u = n(39449),
        g = n(22522),
        h = n(73814),
        m = n(76373);
      let _ = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = l.oAB({ type: e })),
          (e.ɵinj = l.cJS({
            imports: [
              [
                i.ez,
                o.u5,
                o.UX,
                a.aw,
                r.Pc,
                d,
                u.S,
                g.D,
                h.CardVerificationPageModule,
                m.CardVerification3dsPageModule,
              ],
            ],
          })),
          e
        );
      })();
    },
    75835: function (e, t, n) {
      (n.r(t),
        n.d(t, {
          HomePageModule: function () {
            return z;
          },
        }));
      var i = n(38583),
        o = n(3679),
        a = n(5469),
        r = n(94490),
        s = n(34481),
        c = n(97582),
        l = n(88720),
        p = n(11745),
        d = n(79765),
        u = n(46782),
        g = n(85650),
        h = n(48129);
      function m(e, t) {
        if (1 & e) {
          const e = l.EpF();
          (l.TgZ(0, "ion-item", 3),
            l.NdJ("click", function () {
              const t = l.CHM(e).$implicit;
              return l.oxw().onDismiss(t);
            }),
            l.TgZ(1, "ion-label"),
            l._uU(2),
            l.qZA(),
            l._UZ(3, "ion-icon", 4),
            l._UZ(4, "ion-ripple-effect"),
            l.qZA());
        }
        if (2 & e) {
          const e = t.$implicit;
          (l.xp6(2), l.Oqu(e.label));
        }
      }
      let _ = (() => {
        class e {
          constructor(e, t, n) {
            ((this.popoverCtrl = e),
              (this._analyticsService = t),
              (this.cdr = n));
          }
          ngOnInit() {
            console.log("options", this.options);
          }
          ionViewDidEnter() {
            this._analyticsService.logFirebaseEvent(
              this._analyticsService.CUSTOM_EVENTS.RR_KNOW_US_MODAL_SHOW,
            );
          }
          onDismiss(e) {
            return (0, c.mG)(this, void 0, void 0, function* () {
              (this._analyticsService.logFirebaseEvent(
                this._analyticsService.CUSTOM_EVENTS.RR_KNOW_US_SELECTED,
                { option: e },
              ),
                yield this.popoverCtrl.dismiss({ selected: e }));
            });
          }
        }
        return (
          (e.ɵfac = function (t) {
            return new (t || e)(l.Y36(r.Dh), l.Y36(h.y), l.Y36(l.sBO));
          }),
          (e.ɵcmp = l.Xpm({
            type: e,
            selectors: [["app-know-us-popover"]],
            inputs: { options: "options", title: "title" },
            decls: 5,
            vars: 2,
            consts: [
              [1, "ion-padding"],
              [1, "ion-text-center", 2, "font-size", "18px"],
              [
                "class",
                "ripple-parent",
                "lines",
                "none",
                "button",
                "",
                3,
                "click",
                4,
                "ngFor",
                "ngForOf",
              ],
              ["lines", "none", "button", "", 1, "ripple-parent", 3, "click"],
              ["name", "arrow-forward", "slot", "end", "color", "medium"],
            ],
            template: function (e, t) {
              (1 & e &&
                (l.TgZ(0, "div", 0),
                l.TgZ(1, "h2", 1),
                l._uU(2),
                l.qZA(),
                l.TgZ(3, "ion-list"),
                l.YNc(4, m, 5, 1, "ion-item", 2),
                l.qZA(),
                l.qZA()),
                2 & e &&
                  (l.xp6(2),
                  l.Oqu(t.title),
                  l.xp6(2),
                  l.Q6J("ngForOf", t.options)));
            },
            directives: [r.q_, i.sg, r.Ie, r.Q$, r.gu, r.H$],
            styles: [
              "h2[_ngcontent-%COMP%]{margin-top:.2em;margin-bottom:.1em;color:var(--ion-color-primary)}.subtitle[_ngcontent-%COMP%]{margin-top:0;font-size:.9em;color:var(--ion-color-darkgray-alt)}.close-btn[_ngcontent-%COMP%]{position:absolute;width:2em;height:2em;right:.5em;top:.5em;background:white;border-radius:50%;display:flex;align-items:center;justify-content:center;box-shadow:0 0 5px #0000004d}.close-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{color:var(--ion-color-darkgray-alt)}",
            ],
            changeDetection: 0,
          })),
          e
        );
      })();
      var f = n(58393),
        v = n(16380),
        b = n(50970),
        y = n(56046),
        S = n(88270),
        C = n(73071),
        w = n(75489),
        P = n(47293),
        M = n(77466),
        O = n(58009);
      const x = ["popover"],
        T = ["balanceQty"];
      function A(e, t) {
        1 & e && l._UZ(0, "ion-spinner", 29);
      }
      function Z(e, t) {
        if (1 & e) {
          const e = l.EpF();
          (l.TgZ(0, "div", 30),
            l.TgZ(1, "div", 31),
            l.TgZ(2, "span", 32),
            l._uU(3),
            l.ALo(4, "translate"),
            l.qZA(),
            l.TgZ(5, "span", 33, 34),
            l._uU(7),
            l.ALo(8, "number"),
            l.qZA(),
            l.qZA(),
            l.TgZ(9, "div"),
            l.TgZ(10, "ion-button", 35),
            l.NdJ("click", function () {
              return (l.CHM(e), l.oxw().openAddFundsModal());
            }),
            l._UZ(11, "ion-icon", 36),
            l.qZA(),
            l.qZA(),
            l.qZA());
        }
        if (2 & e) {
          const e = l.oxw();
          (l.xp6(3),
            l.Oqu(l.lcZ(4, 3, "home_page.balance")),
            l.xp6(4),
            l.AsE(
              "",
              e.currency_symbol,
              "",
              l.xi3(8, 5, e.balance, "1.2-2"),
              "",
            ));
        }
      }
      function k(e, t) {
        1 & e &&
          (l.TgZ(0, "div", 37),
          l._UZ(1, "ion-skeleton-text", 38),
          l._UZ(2, "ion-skeleton-text", 39),
          l.qZA());
      }
      function q(e, t) {
        1 & e &&
          (l.TgZ(0, "div", 40),
          l._UZ(1, "ion-skeleton-text", 41),
          l._UZ(2, "ion-skeleton-text", 42),
          l._UZ(3, "ion-skeleton-text", 43),
          l.qZA());
      }
      function I(e, t) {
        (1 & e &&
          (l.TgZ(0, "div", 48),
          l._UZ(1, "img", 49),
          l.TgZ(2, "span", 50),
          l._uU(3),
          l.ALo(4, "translate"),
          l.qZA(),
          l.qZA()),
          2 & e && (l.xp6(3), l.Oqu(l.lcZ(4, 1, "home_page.new"))));
      }
      function E(e, t) {
        if (1 & e) {
          const e = l.EpF();
          (l.TgZ(0, "div", 44),
            l.NdJ("click", function () {
              const t = l.CHM(e).$implicit;
              return l.oxw().goToPage(t.route);
            }),
            l.YNc(1, I, 5, 3, "div", 45),
            l.TgZ(2, "div", 46),
            l._UZ(3, "img", 47),
            l._UZ(4, "ion-ripple-effect"),
            l.qZA(),
            l.TgZ(5, "div", 32),
            l._uU(6),
            l.ALo(7, "translate"),
            l.qZA(),
            l.qZA());
        }
        if (2 & e) {
          const e = t.$implicit,
            n = l.oxw();
          (l.xp6(1),
            l.Q6J("ngIf", n.canSeeNewTag(e.type)),
            l.xp6(2),
            l.Q6J("src", e.iconSrc, l.LSH),
            l.xp6(3),
            l.hij(" ", l.lcZ(7, 3, e.labelTranslationKey), " "));
        }
      }
      function B(e, t) {
        (1 & e &&
          (l.TgZ(0, "div", 48),
          l._UZ(1, "img", 49),
          l.TgZ(2, "span", 50),
          l._uU(3),
          l.ALo(4, "translate"),
          l.qZA(),
          l.qZA()),
          2 & e && (l.xp6(3), l.Oqu(l.lcZ(4, 1, "home_page.new"))));
      }
      function N(e, t) {
        if (
          (1 & e &&
            (l.TgZ(0, "span", 54), l._uU(1), l.ALo(2, "translate"), l.qZA()),
          2 & e)
        ) {
          const e = l.oxw().$implicit;
          (l.xp6(1), l.hij(" ", l.lcZ(2, 1, e.descriptionTranslationKey), " "));
        }
      }
      function U(e, t) {
        if (1 & e) {
          const e = l.EpF();
          (l.TgZ(0, "div", 51),
            l.NdJ("click", function () {
              const t = l.CHM(e).$implicit;
              return l.oxw().onSquareOptionClick(t);
            }),
            l.YNc(1, B, 5, 3, "div", 45),
            l.TgZ(2, "div", 52),
            l._UZ(3, "img", 47),
            l.qZA(),
            l.TgZ(4, "div"),
            l._uU(5),
            l.ALo(6, "translate"),
            l.qZA(),
            l.YNc(7, N, 3, 3, "span", 53),
            l._UZ(8, "ion-ripple-effect"),
            l.qZA());
        }
        if (2 & e) {
          const e = t.$implicit,
            n = l.oxw();
          (l.Q6J("hidden", n.isSquareOptionHidden(e.type)),
            l.xp6(1),
            l.Q6J("ngIf", n.canSeeNewTag(e.type)),
            l.xp6(2),
            l.Q6J("src", e.iconSrc, l.LSH),
            l.xp6(2),
            l.Oqu(l.lcZ(6, 5, e.labelTranslationKey)),
            l.xp6(2),
            l.Q6J("ngIf", e.descriptionTranslationKey));
        }
      }
      function R(e, t) {
        if (
          (1 & e && (l.TgZ(0, "ion-slide"), l._UZ(1, "img", 57), l.qZA()),
          2 & e)
        ) {
          const e = t.$implicit;
          (l.xp6(1), l.Q6J("src", e.src, l.LSH));
        }
      }
      function F(e, t) {
        if (1 & e) {
          const e = l.EpF();
          (l.TgZ(0, "ion-slides", 55),
            l.NdJ("ionSlideTap", function () {
              return (l.CHM(e), l.oxw().ionSlideTap());
            }),
            l.YNc(1, R, 2, 1, "ion-slide", 56),
            l.qZA());
        }
        if (2 & e) {
          const e = l.oxw();
          (l.Q6J("options", e.slideOpts),
            l.xp6(1),
            l.Q6J("ngForOf", e.slides)("ngForTrackBy", e.trackByIndex));
        }
      }
      const G = function (e) {
          return { "header-bg": e };
        },
        H = function () {
          return [1, 2, 3, 4];
        },
        Y = [
          {
            path: "",
            component: (() => {
              class e {
                constructor(e, t, n, i, o, a, r, s, l, p, g, h, m, _, f, v) {
                  ((this.menuCtrl = e),
                    (this.platform = t),
                    (this.zone = n),
                    (this.route = i),
                    (this.router = o),
                    (this._fundsService = a),
                    (this._utilsService = r),
                    (this._userService = s),
                    (this._authService = l),
                    (this._translate = p),
                    (this.popoverController = g),
                    (this.modalCtrl = h),
                    (this._analyticsService = m),
                    (this._contactService = _),
                    (this._giftCardsService = f),
                    (this._appAlertsService = v),
                    (this.scrollHeader = !1),
                    (this.balance = null),
                    (this.previousBalance = null),
                    (this.currency = null),
                    (this.country_code = null),
                    (this.currency_symbol = ""),
                    (this.canSeeCallingCardService = !1),
                    (this.canSeeMarketService = !1),
                    (this.canSeeEsimService = !1),
                    (this.canSeeMarketNewTag = !1),
                    (this.canSeeGiftCardsNewTag = !1),
                    (this.canSeeGiftCardsService = !1),
                    (this.canSeeSpamBlockerService = !1),
                    (this.showAddBalanceInHome = !1),
                    (this.isCallServiceNew = !1),
                    (this.onResumeEvent = null),
                    (this.onBackButtonEvent = null),
                    (this.onRefreshBalance = null),
                    (this.onRequestPushNPermissionCompleted = null),
                    (this.destroy$ = new d.xQ()),
                    (this.viewLeave$ = new d.xQ()),
                    (this.showSkeleton = !1),
                    (this.homeOnboardingRan = !1),
                    (this.homeIsActive = !1),
                    (this.appAlertTimerId = null),
                    (this.slides = []),
                    (this.slideOpts = {
                      initialSlide: 1,
                      slidesPerView: 1.1,
                      spaceBetween: 10,
                      centeredSlides: !1,
                      speed: 800,
                      autoplay: { delay: 5e3, disableOnInteraction: !1 },
                      loop: !0,
                      pager: !1,
                      pagination: !1,
                    }),
                    (this.circleOptions = [
                      {
                        type: "topups",
                        labelTranslationKey: "home_page.send_mobile_recharge_1",
                        iconSrc: "../../assets/imgs/circle_icon_topups.svg",
                        route: "TopupContactPage",
                      },
                      {
                        type: "calls",
                        labelTranslationKey: "home_page.calls",
                        iconSrc: "../../assets/imgs/circle_icon_calls.svg",
                        route: "CallsPage",
                      },
                      {
                        type: "sms",
                        labelTranslationKey: "home_page.send_sms",
                        iconSrc: "../../assets/imgs/circle_icon_messages.svg",
                        route: "SmsPage",
                      },
                      {
                        type: "nauta_recharge",
                        labelTranslationKey: "home_page.send_nauta_recharge_1",
                        iconSrc: "../../assets/imgs/circle_icon_nauta.svg",
                        route: "TopupContactNautaPage",
                      },
                    ]),
                    (this.squareOptions = [
                      {
                        type: "gift_card",
                        labelTranslationKey: "home_page.giftCard",
                        iconSrc: "../../assets/imgs/circle_icon_gift_card.svg",
                        route: "GiftCardPage",
                      },
                      {
                        type: "esim_search",
                        labelTranslationKey: "home_page.esim",
                        descriptionTranslationKey: "home_page.esim_desc",
                        iconSrc: "../../assets/imgs/circle_icon_esim.svg",
                        route: "EsimSearchPage",
                      },
                      {
                        type: "spam_shield",
                        labelTranslationKey: "app_component.spam_shield",
                        descriptionTranslationKey: "home_page.spam_shield_desc",
                        iconSrc: "../../assets/imgs/spam-shield/call-block.svg",
                        route: "SpamShieldPage",
                      },
                      {
                        type: "market_products",
                        labelTranslationKey: "home_page.market",
                        iconSrc:
                          "../../assets/imgs/circle_icon_shopping_cart.svg",
                        route: "MarketPage",
                      },
                      {
                        type: "profile",
                        labelTranslationKey: "app_component.profile",
                        iconSrc:
                          "../../assets/imgs/circle_icon_user_profile.svg",
                        route: "ProfilePage",
                      },
                      {
                        type: "share_with_friends",
                        labelTranslationKey: "app_component.share_with_friends",
                        iconSrc: "../../assets/imgs/circle_icon_share.svg",
                        action: "share",
                      },
                    ]));
                  const b = null != this._utilsService.config;
                  ((this.canSeeCallingCardService =
                    b && this._utilsService.config.canSeeCallingCardService),
                    (this.canSeeMarketService =
                      b && this._utilsService.config.canSeeMarketService),
                    (this.canSeeMarketNewTag =
                      b && this._utilsService.config.canSeeMarketNewTag),
                    (this.canSeeGiftCardsNewTag =
                      b && this._utilsService.config.canSeeGiftCardsNewTag),
                    (this.canSeeGiftCardsService =
                      !b ||
                      !1 !== this._utilsService.config.canSeeGiftCardsService),
                    (this.canSeeSpamBlockerService =
                      b &&
                      !!this._utilsService.config.canSeeSpamBlockerService),
                    (this.showAddBalanceInHome =
                      b && this._utilsService.config.showAddBalanceInHome),
                    this.loadBalance(),
                    setTimeout(() => {
                      this._contactService
                        .findContacts(
                          {
                            order_by: "name",
                            order_direction: "ASC",
                            type: "MOBILE",
                          },
                          !0,
                        )
                        .pipe((0, u.R)(this.destroy$))
                        .subscribe();
                    }, 2e3),
                    setTimeout(() => {
                      this._contactService
                        .findContacts(
                          { order_by: "name", order_direction: "ASC" },
                          !0,
                        )
                        .pipe((0, u.R)(this.destroy$))
                        .subscribe();
                    }, 3e3),
                    setTimeout(() => {
                      this._contactService
                        .findContacts(
                          {
                            order_by: "name",
                            order_direction: "ASC",
                            type: "NAUTA",
                          },
                          !0,
                        )
                        .pipe((0, u.R)(this.destroy$))
                        .subscribe();
                    }, 4e3),
                    (this.onRefreshBalance =
                      this._fundsService.onRefreshBalance.subscribe((e) => {
                        this.loadBalance(!0);
                      })),
                    this.platform.ready().then(() =>
                      (0, c.mG)(this, void 0, void 0, function* () {
                        (this._authService.authenticated().then((e) =>
                          (0, c.mG)(this, void 0, void 0, function* () {
                            e &&
                              this._utilsService.onRequestPushNPermission.emit();
                          }),
                        ),
                          (this.onBackButtonEvent =
                            this.platform.backButton.subscribeWithPriority(
                              1,
                              (e) => {},
                            )),
                          (this.onResumeEvent = this.platform.resume.subscribe(
                            () => {
                              this.zone.run(() => {
                                this.loadBalance(!0);
                              });
                            },
                          )));
                      }),
                    ),
                    (this.onRequestPushNPermissionCompleted =
                      this._utilsService.onRequestPushNPermissionCompleted.subscribe(
                        (e) =>
                          (0, c.mG)(this, void 0, void 0, function* () {
                            this.homeIsActive &&
                              (yield this.maybeShowGdprConsent(),
                              this.homeIsActive) &&
                              (yield this.maybeRunAttStep(),
                              this.homeIsActive) &&
                              this.isDiscretionaryModalAllowed() &&
                              (yield this.showKnowUsPopover()) &&
                              this.stampDiscretionaryModalShown();
                          }),
                      )),
                    this.route.queryParams
                      .pipe((0, u.R)(this.destroy$))
                      .subscribe((e) => {
                        if (
                          (console.log(e),
                          !0 === e.forcePageReload ||
                            "true" === e.forcePageReload)
                        ) {
                          const e = this.router.url.split("?")[0];
                          this.router
                            .navigateByUrl(e, { replaceUrl: !0 })
                            .then(() => window.location.reload());
                        }
                      }));
                }
                ionViewWillEnter() {
                  (this._utilsService.config || (this.showSkeleton = !0),
                    this.loadConfig());
                }
                ionViewDidEnter() {
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    (this._analyticsService.setFirebaseScreenName(
                      "home",
                      "HomePage",
                    ),
                      this._analyticsService.logFirebaseEvent(
                        this._analyticsService.CUSTOM_EVENTS.RR_PAGE_VIEW_HOME,
                      ),
                      (this.homeIsActive = !0),
                      this.scheduleAppAlerts());
                  });
                }
                maybeShowGdprConsent() {
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    try {
                      yield this._analyticsService.showGdprConsentModalIfNeeded();
                    } catch (e) {}
                  });
                }
                maybeRunAttStep() {
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    try {
                      const t =
                        yield this._analyticsService.getAdsConsentSnapshot();
                      if (t.isEEA)
                        return void (
                          "granted" === t.state &&
                          (yield this._analyticsService.attemptAttPromptSafely())
                        );
                      const n = "att_prompt_home_v1";
                      try {
                        if (localStorage.getItem(n)) return;
                      } catch (e) {}
                      const i =
                        yield this._analyticsService.showAttConsentModalIfNeeded();
                      if (i && i.prompted)
                        try {
                          localStorage.setItem(n, "1");
                        } catch (e) {}
                    } catch (t) {}
                  });
                }
                scheduleAppAlerts() {
                  this.homeOnboardingRan ||
                    (null === this.appAlertTimerId &&
                      (this.appAlertTimerId = setTimeout(
                        () =>
                          (0, c.mG)(this, void 0, void 0, function* () {
                            if (
                              ((this.appAlertTimerId = null),
                              this.homeIsActive &&
                                this.isDiscretionaryModalAllowed())
                            )
                              try {
                                if (
                                  (yield this.modalCtrl.getTop()) ||
                                  !this.homeIsActive
                                )
                                  return;
                                ((this.homeOnboardingRan = !0),
                                  (yield this._appAlertsService.presentPending()) &&
                                    this.stampDiscretionaryModalShown());
                              } catch (e) {}
                          }),
                        2500,
                      )));
                }
                isDiscretionaryModalAllowed() {
                  try {
                    const t = localStorage.getItem(
                        e.HOME_DISCRETIONARY_LAST_AT_KEY,
                      ),
                      n = t ? parseInt(t, 10) : 0;
                    return (
                      !n || Date.now() - n >= e.HOME_DISCRETIONARY_WINDOW_MS
                    );
                  } catch (t) {
                    return !0;
                  }
                }
                stampDiscretionaryModalShown() {
                  try {
                    localStorage.setItem(
                      e.HOME_DISCRETIONARY_LAST_AT_KEY,
                      String(Date.now()),
                    );
                  } catch (t) {}
                }
                ionViewWillLeave() {
                  (this.viewLeave$.next(),
                    (this.homeIsActive = !1),
                    null !== this.appAlertTimerId &&
                      (clearTimeout(this.appAlertTimerId),
                      (this.appAlertTimerId = null)));
                }
                ngOnDestroy() {
                  var e;
                  (this.onResumeEvent.unsubscribe(),
                    this.onRefreshBalance.unsubscribe(),
                    this.onBackButtonEvent.unsubscribe(),
                    this.onRequestPushNPermissionCompleted.unsubscribe(),
                    this.destroy$.next(),
                    this.destroy$.complete(),
                    this.viewLeave$.next(),
                    this.viewLeave$.complete(),
                    null !== this.appAlertTimerId &&
                      (clearTimeout(this.appAlertTimerId),
                      (this.appAlertTimerId = null)),
                    p.p8.killTweensOf(
                      null === (e = this.balanceQtyEl) || void 0 === e
                        ? void 0
                        : e.nativeElement,
                    ));
                }
                goToPage(e) {
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    const t = {
                      TopupContactPage: "topup",
                      TopupContactNautaPage: "nauta",
                      CallsPage: "calls",
                      SmsPage: "sms",
                      RatesPage: "rates",
                      PaymentMethodsPage: "payment_methods",
                      PaymentHistoryPage: "payment_history",
                      ProfilePage: "profile",
                      EsimSearchPage: "esim",
                      SpamShieldPage: "spam_shield",
                    };
                    (t[e] &&
                      this._analyticsService.trackCustomerIoEvent(
                        "service_accessed",
                        { service: t[e] },
                      ),
                      yield this._utilsService.goToPage(e));
                  });
                }
                shareWithFriends() {
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    this._analyticsService.logFirebaseEvent(
                      this._analyticsService.CUSTOM_EVENTS
                        .RR_SHARE_WITH_FRIENDS,
                    );
                    const { value: e } = yield v.m.canShare();
                    e &&
                      (yield v.m.share({
                        title: this._translate.instant(
                          "app_component.share_with_friends_title",
                        ),
                        dialogTitle: this._translate.instant(
                          "app_component.share_with_friends_title",
                        ),
                        text: this._translate.instant(
                          "app_component.share_with_friends_text",
                        ),
                        url: "https://recargarapido.app.link/download_app",
                      }));
                  });
                }
                onSquareOptionClick(e) {
                  "share" === e.action
                    ? this.shareWithFriends()
                    : e.route && this.goToPage(e.route);
                }
                openAddFundsModal() {
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    yield (yield this.modalCtrl.create({
                      component: f.n,
                      cssClass: "addFundsModal custom-transparent-modal",
                      componentProps: { data: {} },
                    })).present();
                  });
                }
                loadBalance(e = !1) {
                  this._fundsService
                    .getBalance(e)
                    .pipe((0, u.R)(this.viewLeave$))
                    .subscribe((e) => {
                      const t = parseFloat(e.balance);
                      (null !== this.previousBalance &&
                        this.previousBalance !== t &&
                        !window.matchMedia("(prefers-reduced-motion: reduce)")
                          .matches &&
                        this.animateBalance(this.previousBalance, t),
                        (this.previousBalance = t),
                        (this.balance = t));
                    });
                }
                animateBalance(e, t) {
                  setTimeout(() => {
                    var n;
                    const i =
                      null === (n = this.balanceQtyEl) || void 0 === n
                        ? void 0
                        : n.nativeElement;
                    if (!i) return;
                    const o = { val: e };
                    p.p8.to(o, {
                      val: t,
                      duration: 0.6,
                      ease: "power2.out",
                      onUpdate: () => {
                        i.textContent = `${this.currency_symbol}${o.val.toFixed(2)}`;
                      },
                    });
                  }, 50);
                }
                goToSupportChat() {
                  this._utilsService.openSupportChat();
                }
                onScroll(e) {
                  this.scrollHeader = e.detail.scrollTop >= g.V;
                }
                showKnowUsPopover() {
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    const e = yield this._userService
                      .getUserProfileData()
                      .toPromise();
                    if (
                      !(yield this._utilsService.shouldShowKnowUsPopover(
                        e.data.created_at,
                        e.data.how_know_us,
                      ))
                    )
                      return null;
                    const t = {
                        title: this._translate.instant(
                          "app_component.know_us_popover_title",
                        ),
                        options: Object.values(e.data.how_know_us_options),
                      },
                      n = yield this.popoverController.create({
                        component: _,
                        cssClass: "know-us-popover",
                        translucent: !0,
                        componentProps: t,
                      });
                    return (
                      yield n.present(),
                      yield n.onDidDismiss().then((e) =>
                        (0, c.mG)(this, void 0, void 0, function* () {
                          if (e && e.data) {
                            console.log("*** Selection:", e.data.selected);
                            try {
                              (yield this._userService
                                .updateHowKnowUs({
                                  howKnowUs: e.data.selected.code,
                                })
                                .toPromise(),
                                yield this._utilsService.showToast(
                                  "top",
                                  '<ion-icon name="happy-outline"></ion-icon> ' +
                                    this._translate.instant(
                                      "app_component.know_us_popover_thanks",
                                    ),
                                  [],
                                ));
                            } catch (t) {
                              console.log("Error updating how know us: " + t);
                            }
                          } else
                            localStorage.setItem(
                              "how_know_use_last_time_show",
                              Date.now().toString(),
                            );
                        }),
                      ),
                      n
                    );
                  });
                }
                ionSlideTap() {
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    const e = yield this.slidesComponent.getActiveIndex(),
                      t = this.slides.length;
                    let n = (e % t) - (t - 1);
                    n < 0 && (n = t + n);
                    const i = this.slides[n];
                    switch (i.action) {
                      case "goToPage":
                        yield this.goToPage(i.action_url);
                        break;
                      case "goToExternal":
                        this._utilsService.openExternalPage(i.action_url, !0);
                    }
                  });
                }
                loadConfig() {
                  this._utilsService
                    .getConfig(!0)
                    .pipe((0, u.R)(this.viewLeave$))
                    .subscribe(
                      (e) => {
                        ((this.currency = e.currency),
                          (this.country_code = e.country_code),
                          (this.currency_symbol = e.currency_symbol),
                          (this.canSeeCallingCardService =
                            e.canSeeCallingCardService),
                          (this.canSeeMarketService = e.canSeeMarketService),
                          (this.canSeeMarketNewTag = e.canSeeMarketNewTag),
                          (this.canSeeGiftCardsNewTag =
                            e.canSeeGiftCardsNewTag),
                          (this.canSeeGiftCardsService =
                            !1 !== e.canSeeGiftCardsService),
                          (this.canSeeSpamBlockerService =
                            !!e.canSeeSpamBlockerService),
                          (this.showAddBalanceInHome = e.showAddBalanceInHome),
                          (this.isCallServiceNew = e.isCallServiceNew),
                          0 == this.slides.length &&
                            (this.slides = e.app_sliders),
                          (this.showSkeleton = !1),
                          this.prefetchGiftCards(e));
                      },
                      () => {
                        this.showSkeleton = !1;
                      },
                    );
                }
                prefetchGiftCards(e) {
                  var t;
                  if (
                    !(null === (t = b.y.features) || void 0 === t
                      ? void 0
                      : t.showGiftCards)
                  )
                    return;
                  const n = (
                      (null == e ? void 0 : e.country_code) || ""
                    ).toUpperCase(),
                    i = (
                      (null == e ? void 0 : e.voucherAvailableCountries) || []
                    ).map((e) => (e || "").toUpperCase());
                  n &&
                    i.includes(n) &&
                    this._giftCardsService.preloadForCountry(n);
                }
                canSeeNewTag(e) {
                  switch (e) {
                    case "market_products":
                      return this.canSeeMarketNewTag;
                    case "gift_card":
                      return this.canSeeGiftCardsNewTag;
                    case "spam_shield":
                      return !0;
                    default:
                      return !1;
                  }
                }
                isSquareOptionHidden(e) {
                  switch (e) {
                    case "gift_card":
                      return (
                        !b.y.features.showGiftCards ||
                        !this.canSeeGiftCardsService
                      );
                    case "esim_search":
                      return !b.y.features.showEsim;
                    case "market_products":
                      return !this.canSeeMarketService;
                    case "spam_shield":
                      return !this.canSeeSpamBlockerService;
                    case "profile":
                      return b.y.features.showEsim;
                    case "share_with_friends":
                      return this.canSeeSpamBlockerService;
                    default:
                      return !1;
                  }
                }
                trackByRoute(e, t) {
                  return (
                    (null == t ? void 0 : t.route) ||
                    (null == t ? void 0 : t.type) ||
                    e
                  );
                }
                trackByIndex(e) {
                  return e;
                }
              }
              return (
                (e.HOME_DISCRETIONARY_LAST_AT_KEY = "rr_home_onb_last_at"),
                (e.HOME_DISCRETIONARY_WINDOW_MS = 216e5),
                (e.ɵfac = function (t) {
                  return new (t || e)(
                    l.Y36(r._q),
                    l.Y36(r.t4),
                    l.Y36(l.R0b),
                    l.Y36(s.gz),
                    l.Y36(s.F0),
                    l.Y36(y.B),
                    l.Y36(S.F),
                    l.Y36(C.K),
                    l.Y36(w.e),
                    l.Y36(a.sK),
                    l.Y36(r.Dh),
                    l.Y36(r.IN),
                    l.Y36(h.y),
                    l.Y36(P.y),
                    l.Y36(M.M),
                    l.Y36(O.l),
                  );
                }),
                (e.ɵcmp = l.Xpm({
                  type: e,
                  selectors: [["app-home"]],
                  viewQuery: function (e, t) {
                    if (
                      (1 & e &&
                        (l.Gf(r.Hr, 5),
                        l.Gf(r.W2, 5),
                        l.Gf(x, 5),
                        l.Gf(T, 5, l.SBq)),
                      2 & e)
                    ) {
                      let e;
                      (l.iGM((e = l.CRH())) && (t.slidesComponent = e.first),
                        l.iGM((e = l.CRH())) && (t.content = e.first),
                        l.iGM((e = l.CRH())) && (t.popover = e.first),
                        l.iGM((e = l.CRH())) && (t.balanceQtyEl = e.first));
                    }
                  },
                  decls: 35,
                  vars: 25,
                  consts: [
                    [3, "ngClass"],
                    ["slot", "start"],
                    ["menu", "main-content", 1, "menu-btn"],
                    ["src", "assets/imgs/menu_outline.svg"],
                    ["slot", "end"],
                    ["name", "bubbles", "color", "light", 4, "ngIf"],
                    ["class", "balance-container", 4, "ngIf"],
                    [
                      1,
                      "profile-btn",
                      2,
                      "--icon-font-size",
                      "32px",
                      3,
                      "click",
                    ],
                    [
                      "slot",
                      "icon-only",
                      "name",
                      "person-circle-outline",
                      2,
                      "color",
                      "#1a1d2e",
                      "opacity",
                      "0.6",
                    ],
                    [3, "scrollEvents", "ionScroll"],
                    [2, "margin-top", "1em"],
                    [1, "skeleton-layer"],
                    [1, "skeleton-title"],
                    [
                      "animated",
                      "",
                      2,
                      "width",
                      "70%",
                      "height",
                      "1.5em",
                      "border-radius",
                      "8px",
                    ],
                    [1, "circles-menu-container"],
                    ["class", "circle-option", 4, "ngFor", "ngForOf"],
                    [1, "squares-menu-container"],
                    [
                      "class",
                      "square-option skeleton-square",
                      4,
                      "ngFor",
                      "ngForOf",
                    ],
                    [2, "padding", "0.5em 0"],
                    [
                      "animated",
                      "",
                      2,
                      "width",
                      "100%",
                      "height",
                      "120px",
                      "border-radius",
                      "12px",
                    ],
                    [1, "content-layer"],
                    [2, "display", "flex", "flex-direction", "column"],
                    [
                      2,
                      "font-size",
                      "1.5em",
                      "font-weight",
                      "500",
                      "margin-bottom",
                      "0.5em",
                    ],
                    [
                      "class",
                      "circle-option",
                      3,
                      "click",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [
                      "class",
                      "square-option rr-tappable ion-activatable",
                      3,
                      "hidden",
                      "click",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [
                      "class",
                      "banner-slider",
                      "pager",
                      "true",
                      3,
                      "options",
                      "ionSlideTap",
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
                    ],
                    [1, "chat-fab-button", "collapsed", 3, "click"],
                    ["src", "../../assets/imgs/user_search.svg"],
                    ["name", "bubbles", "color", "light"],
                    [1, "balance-container"],
                    [1, "balance-data"],
                    [1, "label"],
                    [1, "qty"],
                    ["balanceQty", ""],
                    ["shape", "circle", 1, "add-balance-btn", 3, "click"],
                    ["slot", "icon-only", "name", "add"],
                    [1, "circle-option"],
                    [
                      "animated",
                      "",
                      2,
                      "width",
                      "3em",
                      "height",
                      "3em",
                      "border-radius",
                      "50%",
                    ],
                    [
                      "animated",
                      "",
                      2,
                      "width",
                      "3.5em",
                      "height",
                      "0.75em",
                      "border-radius",
                      "4px",
                      "margin-top",
                      "0.25em",
                    ],
                    [1, "square-option", "skeleton-square"],
                    [
                      "animated",
                      "",
                      2,
                      "width",
                      "3em",
                      "height",
                      "3em",
                      "border-radius",
                      "50%",
                      "margin-bottom",
                      "1em",
                    ],
                    [
                      "animated",
                      "",
                      2,
                      "width",
                      "80%",
                      "height",
                      "0.9em",
                      "border-radius",
                      "4px",
                    ],
                    [
                      "animated",
                      "",
                      2,
                      "width",
                      "55%",
                      "height",
                      "0.7em",
                      "border-radius",
                      "4px",
                      "margin-top",
                      "0.4em",
                    ],
                    [1, "circle-option", 3, "click"],
                    ["class", "badge-nuevo-wrapper", 4, "ngIf"],
                    [
                      1,
                      "icon-container",
                      "rr-tappable",
                      "ion-activatable",
                      2,
                      "--ripple-color",
                      "rgba(255, 255, 255, 0.4)",
                    ],
                    ["alt", "circle-icon", 3, "src"],
                    [1, "badge-nuevo-wrapper"],
                    [
                      "src",
                      "assets/imgs/badge-nuevo.svg",
                      "alt",
                      "Nuevo badge fondo",
                    ],
                    [1, "badge-nuevo-text"],
                    [
                      1,
                      "square-option",
                      "rr-tappable",
                      "ion-activatable",
                      3,
                      "hidden",
                      "click",
                    ],
                    [1, "icon-container"],
                    ["style", "font-size: 12px; color: #5a5a5a", 4, "ngIf"],
                    [2, "font-size", "12px", "color", "#5a5a5a"],
                    [
                      "pager",
                      "true",
                      1,
                      "banner-slider",
                      3,
                      "options",
                      "ionSlideTap",
                    ],
                    [4, "ngFor", "ngForOf", "ngForTrackBy"],
                    [3, "src"],
                  ],
                  template: function (e, t) {
                    (1 & e &&
                      (l.TgZ(0, "ion-header", 0),
                      l.TgZ(1, "ion-toolbar"),
                      l.TgZ(2, "ion-buttons", 1),
                      l.TgZ(3, "ion-menu-button", 2),
                      l._UZ(4, "ion-icon", 3),
                      l.qZA(),
                      l.qZA(),
                      l.TgZ(5, "ion-buttons", 4),
                      l.YNc(6, A, 1, 0, "ion-spinner", 5),
                      l.YNc(7, Z, 12, 8, "div", 6),
                      l.TgZ(8, "ion-button", 7),
                      l.NdJ("click", function () {
                        return t.goToPage("ProfilePage");
                      }),
                      l.ALo(9, "translate"),
                      l._UZ(10, "ion-icon", 8),
                      l.qZA(),
                      l.qZA(),
                      l.qZA(),
                      l.qZA(),
                      l.TgZ(11, "ion-content", 9),
                      l.NdJ("ionScroll", function (e) {
                        return t.onScroll(e);
                      }),
                      l.TgZ(12, "div", 10),
                      l.TgZ(13, "div", 11),
                      l.TgZ(14, "div", 12),
                      l._UZ(15, "ion-skeleton-text", 13),
                      l.qZA(),
                      l.TgZ(16, "div", 14),
                      l.YNc(17, k, 3, 0, "div", 15),
                      l.qZA(),
                      l.TgZ(18, "div", 16),
                      l.YNc(19, q, 4, 0, "div", 17),
                      l.qZA(),
                      l.TgZ(20, "div", 18),
                      l._UZ(21, "ion-skeleton-text", 19),
                      l.qZA(),
                      l.qZA(),
                      l.TgZ(22, "div", 20),
                      l.TgZ(23, "div", 21),
                      l.TgZ(24, "div", 22),
                      l._uU(25),
                      l.ALo(26, "translate"),
                      l.qZA(),
                      l.qZA(),
                      l.TgZ(27, "div", 14),
                      l.YNc(28, E, 8, 5, "div", 23),
                      l.qZA(),
                      l.TgZ(29, "div", 16),
                      l.YNc(30, U, 9, 7, "div", 24),
                      l.qZA(),
                      l.YNc(31, F, 2, 3, "ion-slides", 25),
                      l.qZA(),
                      l.qZA(),
                      l.qZA(),
                      l.TgZ(32, "ion-fab", 26),
                      l.TgZ(33, "ion-fab-button", 27),
                      l.NdJ("click", function () {
                        return t.goToSupportChat();
                      }),
                      l._UZ(34, "img", 28),
                      l.qZA(),
                      l.qZA()),
                      2 & e &&
                        (l.Q6J("ngClass", l.VKq(21, G, t.scrollHeader)),
                        l.xp6(6),
                        l.Q6J(
                          "ngIf",
                          null === t.balance && t.showAddBalanceInHome,
                        ),
                        l.xp6(1),
                        l.Q6J(
                          "ngIf",
                          null !== t.balance &&
                            t.canSeeCallingCardService &&
                            t.showAddBalanceInHome,
                        ),
                        l.xp6(1),
                        l.uIk(
                          "aria-label",
                          l.lcZ(9, 17, "app_component.profile"),
                        ),
                        l.xp6(3),
                        l.Q6J("scrollEvents", !0),
                        l.xp6(2),
                        l.ekj("hidden", !t.showSkeleton),
                        l.xp6(4),
                        l.Q6J("ngForOf", l.DdM(23, H)),
                        l.xp6(2),
                        l.Q6J("ngForOf", l.DdM(24, H)),
                        l.xp6(3),
                        l.ekj("visible", !t.showSkeleton),
                        l.xp6(3),
                        l.hij(
                          " ",
                          l.lcZ(26, 19, "home_page.main_description"),
                          " ",
                        ),
                        l.xp6(3),
                        l.Q6J("ngForOf", t.circleOptions)(
                          "ngForTrackBy",
                          t.trackByRoute,
                        ),
                        l.xp6(2),
                        l.Q6J("ngForOf", t.squareOptions)(
                          "ngForTrackBy",
                          t.trackByRoute,
                        ),
                        l.xp6(1),
                        l.Q6J("ngIf", t.slides.length)));
                  },
                  directives: [
                    r.Gu,
                    i.mk,
                    r.sr,
                    r.Sm,
                    r.fG,
                    r.gu,
                    i.O5,
                    r.YG,
                    r.W2,
                    r.CK,
                    i.sg,
                    r.IJ,
                    r.W4,
                    r.PQ,
                    r.H$,
                    r.Hr,
                    r.A$,
                  ],
                  pipes: [a.X$, i.JJ],
                  styles: [
                    '@charset "UTF-8";ion-content[_ngcontent-%COMP%]::part(scroll){padding-bottom:75px}ion-slides[_ngcontent-%COMP%]{margin-top:.5em}  .banner-slider{margin-left:10px!important}  .banner-slider.swiper-container{padding-top:10px;padding-bottom:1em;--bullet-background: #1E1946;--bullet-background-active: #1E1946}  .banner-slider .swiper-wrapper{align-items:center}  .banner-slider .swiper-slide img{width:100%;height:100%;-o-object-fit:contain;object-fit:contain}  .banner-slider .swiper-pagination{display:flex;align-items:center;justify-content:center;bottom:1.3em}  .banner-slider .swiper-container-horizontal>.swiper-pagination-bullets .swiper-pagination-bullet{margin:0 3px}  .banner-slider .swiper-pagination-bullet-active{height:12px;width:12px;margin-bottom:-2px;opacity:1!important}  .banner-slider .swiper-pagination-bullet{opacity:.3}.menu-btn[_ngcontent-%COMP%]::part(native){background:none!important;box-shadow:none!important}.profile-btn[_ngcontent-%COMP%]{--background: transparent;--background-hover: transparent;--background-activated: transparent;--background-focused: transparent;--box-shadow: none;--padding-start: 6px;--padding-end: 6px;--icon-font-size: 32px;height:auto;min-height:48px;margin-inline-start:4px}.profile-btn[_ngcontent-%COMP%]::part(native){background:none!important;box-shadow:none!important;height:auto;min-height:48px}.profile-btn[_ngcontent-%COMP%]::part(icon){font-size:32px!important}.profile-btn[_ngcontent-%COMP%]   ion-icon[slot=icon-only][_ngcontent-%COMP%], .profile-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:32px!important;color:#1a1d2e;opacity:.6}ion-toolbar[_ngcontent-%COMP%]   ion-buttons[slot=end][_ngcontent-%COMP%]{--min-height: 48px}.home-header-title[_ngcontent-%COMP%]{padding-inline:0px;text-align:start}.balance-container[_ngcontent-%COMP%]{display:flex;justify-content:space-between;align-items:center;padding:5px;grid-gap:.25em;gap:.25em;border-radius:30px;background-color:#f3f4f7}.balance-container[_ngcontent-%COMP%]   .balance-data[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:flex-start;padding:0 10px}.balance-container[_ngcontent-%COMP%]   .balance-data[_ngcontent-%COMP%]   .label[_ngcontent-%COMP%]{font-size:smaller;font-weight:500;color:#122348}.balance-container[_ngcontent-%COMP%]   .balance-data[_ngcontent-%COMP%]   .qty[_ngcontent-%COMP%]{font-size:1em;font-weight:bold;display:inline-block}.balance-container[_ngcontent-%COMP%]   .add-balance-btn[shape=circle][_ngcontent-%COMP%]{border-radius:50%;background:#FFFFFF}.home-btn-line[_ngcontent-%COMP%]{margin-top:1em;width:100%;display:flex;align-items:center;justify-content:center}.home-btn-line[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]{display:flex;justify-content:center;align-items:center;position:relative;width:100%;height:9.8em}.home-btn-line[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]:before{content:"";display:block;padding-top:100%}@media (min-width: 450px){.home-btn-line[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]:before{padding-top:50%}}.home-btn-container[_ngcontent-%COMP%]{position:absolute;top:10px;left:10px;bottom:10px;right:10px;display:flex;align-items:center;justify-content:center;border-radius:20px;background:white;height:8.5em}.home-btn-container[_ngcontent-%COMP%]   div[_ngcontent-%COMP%]{text-align:center;padding:0 .5em}.home-btn-container[_ngcontent-%COMP%]   img[_ngcontent-%COMP%]{width:34px}.home-btn-container[_ngcontent-%COMP%]   p[_ngcontent-%COMP%]{margin:5px 0;font-size:14px}.home-btn-container[_ngcontent-%COMP%]   .new-tag[_ngcontent-%COMP%]{width:3.5em;position:absolute;right:-5px;top:1em}.circles-menu-container[_ngcontent-%COMP%]{display:flex;flex-direction:row;justify-content:space-between;align-items:flex-start;padding:1em 0}.circles-menu-container[_ngcontent-%COMP%]   .circle-option[_ngcontent-%COMP%]{position:relative;display:flex;flex:1;grid-gap:.25em;gap:.25em;flex-direction:column;justify-content:center;align-items:center}.circles-menu-container[_ngcontent-%COMP%]   .circle-option[_ngcontent-%COMP%]   .icon-container[_ngcontent-%COMP%]{display:flex;justify-content:center;align-items:center;height:3em;width:3em;border-radius:50%;background-color:#5550e2;--ripple-color: rgba(255, 255, 255, .3)}.circles-menu-container[_ngcontent-%COMP%]   .circle-option[_ngcontent-%COMP%]   .label[_ngcontent-%COMP%]{white-space:nowrap;display:flex;text-align:center;flex-wrap:wrap;font-size:smaller}.squares-menu-container[_ngcontent-%COMP%]{display:flex;flex-wrap:wrap;flex-direction:row}.squares-menu-container[_ngcontent-%COMP%]   .square-option[_ngcontent-%COMP%]{position:relative;display:flex;flex-direction:column;flex:45%;border-radius:16px;margin:.25em;padding:1.75em .5em 1.75em 1.75em;background-color:#fff}.squares-menu-container[_ngcontent-%COMP%]   .square-option[_ngcontent-%COMP%]   .icon-container[_ngcontent-%COMP%]{display:flex;justify-content:center;align-items:center;height:3em;width:3em;border:1px solid #122348;border-radius:50%;margin-bottom:1em}.squares-menu-container[_ngcontent-%COMP%]   .square-option[_ngcontent-%COMP%]   .icon-container[_ngcontent-%COMP%]   img[src*=spam-shield][_ngcontent-%COMP%]{width:20px;height:20px}.help-btn-container[_ngcontent-%COMP%]{display:flex;justify-content:center;align-items:center}.help-btn-container[_ngcontent-%COMP%]   .help-btn[_ngcontent-%COMP%]{display:flex;grid-gap:.3em;gap:.3em;justify-content:center;align-items:center;height:3.5em;width:11em;border-radius:26px;background-color:#ffdede}.help-btn-container[_ngcontent-%COMP%]   .help-btn[_ngcontent-%COMP%]   .icon-container[_ngcontent-%COMP%]{display:flex;justify-content:center;align-items:center;height:2.5em;width:2.5em;border:1px solid #122348;border-radius:50%;padding:.5em}.help-btn-container[_ngcontent-%COMP%]   .help-btn[_ngcontent-%COMP%]   .label[_ngcontent-%COMP%]{font-size:1em;font-weight:600}.square-option[_ngcontent-%COMP%], .circle-option[_ngcontent-%COMP%]{position:relative}.square-option[_ngcontent-%COMP%]   .badge-nuevo-wrapper[_ngcontent-%COMP%], .circle-option[_ngcontent-%COMP%]   .badge-nuevo-wrapper[_ngcontent-%COMP%]{position:absolute;width:52px;height:20px;z-index:10}.square-option[_ngcontent-%COMP%]   .badge-nuevo-wrapper[_ngcontent-%COMP%]   img[_ngcontent-%COMP%], .circle-option[_ngcontent-%COMP%]   .badge-nuevo-wrapper[_ngcontent-%COMP%]   img[_ngcontent-%COMP%]{width:100%;height:auto;display:block}.square-option[_ngcontent-%COMP%]   .badge-nuevo-wrapper[_ngcontent-%COMP%]   .badge-nuevo-text[_ngcontent-%COMP%], .circle-option[_ngcontent-%COMP%]   .badge-nuevo-wrapper[_ngcontent-%COMP%]   .badge-nuevo-text[_ngcontent-%COMP%]{position:absolute;transform:translate(-50%,-50%);font-size:10px;font-weight:600;font-family:"Arial",sans-serif;color:#fff;pointer-events:none;white-space:nowrap;line-height:1}.square-option[_ngcontent-%COMP%]   .badge-nuevo-wrapper[_ngcontent-%COMP%]{top:2.7em;right:12px}.square-option[_ngcontent-%COMP%]   .badge-nuevo-wrapper[_ngcontent-%COMP%]   .badge-nuevo-text[_ngcontent-%COMP%]{top:50%;left:calc(50% + 3px)}.circle-option[_ngcontent-%COMP%]   .badge-nuevo-wrapper[_ngcontent-%COMP%]{top:-12px;left:calc(50% - 3px);transform:translate(-50%)}.circle-option[_ngcontent-%COMP%]   .badge-nuevo-wrapper[_ngcontent-%COMP%]   .badge-nuevo-text[_ngcontent-%COMP%]{top:50%;left:calc(50% + 3px)}.skeleton-title[_ngcontent-%COMP%]{margin-bottom:.5em}.skeleton-square[_ngcontent-%COMP%]{min-height:8em}.skeleton-layer[_ngcontent-%COMP%]{opacity:1;transition:opacity .2s ease-out}.skeleton-layer.hidden[_ngcontent-%COMP%]{opacity:0;pointer-events:none;position:absolute;width:100%}.content-layer[_ngcontent-%COMP%]{opacity:0;transition:opacity .2s ease-out .1s}.content-layer.visible[_ngcontent-%COMP%]{opacity:1}@media (prefers-reduced-motion: reduce){.skeleton-layer[_ngcontent-%COMP%], .content-layer[_ngcontent-%COMP%]{transition:none}}',
                  ],
                })),
                e
              );
            })(),
          },
        ];
      let J = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = l.oAB({ type: e })),
          (e.ɵinj = l.cJS({ imports: [[s.Bz.forChild(Y)], s.Bz] })),
          e
        );
      })();
      var D = n(98894),
        K = n(59990);
      let z = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = l.oAB({ type: e })),
          (e.ɵinj = l.cJS({
            imports: [
              [
                i.ez,
                o.u5,
                o.UX,
                a.aw,
                r.Pc,
                J,
                D.ValidatePhoneNumberPageModule,
                K.AddFundsPageModule,
              ],
            ],
          })),
          e
        );
      })();
    },
  },
]);
