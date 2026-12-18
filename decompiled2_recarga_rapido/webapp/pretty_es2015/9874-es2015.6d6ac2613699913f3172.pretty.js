"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [9874],
  {
    9874: function (t, e, s) {
      (s.r(e),
        s.d(e, {
          RatesPageModule: function () {
            return S;
          },
        }));
      var n = s(38583),
        i = s(3679),
        a = s(5469),
        r = s(94490),
        o = s(34481),
        l = s(97582),
        c = s(85650),
        g = s(88720),
        h = s(9531),
        u = s(49736),
        d = s(88270),
        m = s(48129);
      const p = ["clickToCall"];
      function v(t, e) {
        1 & t &&
          (g.TgZ(0, "div", 24),
          g.TgZ(1, "div", 25),
          g._UZ(2, "div", 26),
          g._UZ(3, "div", 27),
          g.qZA(),
          g._UZ(4, "div", 28),
          g.qZA());
      }
      function Z(t, e) {
        if (
          (1 & t &&
            (g.TgZ(0, "ion-item", 29),
            g.TgZ(1, "ion-label"),
            g.TgZ(2, "span"),
            g._UZ(3, "img", 30),
            g._uU(4),
            g.qZA(),
            g.qZA(),
            g.TgZ(5, "span", 5),
            g.TgZ(6, "strong"),
            g._uU(7),
            g.ALo(8, "number"),
            g.qZA(),
            g.TgZ(9, "span", 31),
            g._uU(10, " /min"),
            g.qZA(),
            g.qZA(),
            g.qZA()),
          2 & t)
        ) {
          const t = e.$implicit,
            s = g.oxw(2);
          (g.xp6(3),
            g.s9C("src", null == t ? null : t.country.flag, g.LSH),
            g.xp6(1),
            g.hij(" ", null == t ? null : t.country_name, " "),
            g.xp6(3),
            g.AsE(
              " ",
              s.currency_symbol,
              "",
              g.xi3(8, 4, t.talk_rate, "1.2-2"),
              " ",
            ));
        }
      }
      const _ = function () {
        return [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12];
      };
      function R(t, e) {
        if (
          (1 & t &&
            (g.TgZ(0, "div"),
            g.TgZ(1, "div", 18),
            g._UZ(2, "ion-icon", 19),
            g._uU(3),
            g.ALo(4, "translate"),
            g.qZA(),
            g.TgZ(5, "div", 20),
            g.YNc(6, v, 5, 0, "div", 21),
            g.qZA(),
            g.TgZ(7, "ion-list", 22),
            g.YNc(8, Z, 11, 7, "ion-item", 23),
            g.qZA(),
            g.qZA()),
          2 & t)
        ) {
          const t = g.oxw();
          (g.xp6(1),
            g.Q6J("hidden", null == t.callRates || t.callRates.length),
            g.xp6(2),
            g.hij(" ", g.lcZ(4, 8, "rates_page.no_calls_rates"), " "),
            g.xp6(2),
            g.Q6J("hidden", null !== t.callRates),
            g.xp6(1),
            g.Q6J("ngForOf", g.DdM(10, _))("ngForTrackBy", t.trackByIndex),
            g.xp6(1),
            g.Q6J("hidden", null == t.callRates || !t.callRates.length),
            g.xp6(1),
            g.Q6J("ngForOf", t.callRates)("ngForTrackBy", t.trackByFn));
        }
      }
      function f(t, e) {
        1 & t &&
          (g.TgZ(0, "div", 24),
          g.TgZ(1, "div", 25),
          g._UZ(2, "div", 26),
          g._UZ(3, "div", 27),
          g.qZA(),
          g._UZ(4, "div", 28),
          g.qZA());
      }
      function w(t, e) {
        if (
          (1 & t &&
            (g.TgZ(0, "ion-item", 29),
            g.TgZ(1, "ion-label"),
            g.TgZ(2, "span"),
            g._UZ(3, "img", 30),
            g._uU(4),
            g.qZA(),
            g.TgZ(5, "span", 33),
            g._uU(6),
            g.qZA(),
            g.qZA(),
            g.TgZ(7, "span", 5),
            g.TgZ(8, "strong"),
            g._uU(9),
            g.ALo(10, "number"),
            g.qZA(),
            g.TgZ(11, "span", 31),
            g._uU(12, " /sms"),
            g.qZA(),
            g.qZA(),
            g.qZA()),
          2 & t)
        ) {
          const t = e.$implicit,
            s = g.oxw(2);
          (g.xp6(3),
            g.s9C("src", null == t ? null : t.country.flag, g.LSH),
            g.xp6(1),
            g.hij(" ", t.country_name, " "),
            g.xp6(2),
            g.hij(" ", t.description, " "),
            g.xp6(3),
            g.AsE(
              "",
              s.currency_symbol,
              "",
              g.xi3(10, 5, t.talk_rate, "1.2-2"),
              "",
            ));
        }
      }
      function C(t, e) {
        if (
          (1 & t &&
            (g.TgZ(0, "div"),
            g.TgZ(1, "div", 18),
            g._UZ(2, "ion-icon", 19),
            g._uU(3),
            g.ALo(4, "translate"),
            g.qZA(),
            g.TgZ(5, "div", 20),
            g.YNc(6, f, 5, 0, "div", 21),
            g.qZA(),
            g.TgZ(7, "ion-list", 22),
            g.YNc(8, w, 13, 8, "ion-item", 32),
            g.qZA(),
            g.qZA()),
          2 & t)
        ) {
          const t = g.oxw();
          (g.xp6(1),
            g.Q6J("hidden", null == t.smsRates || t.smsRates.length),
            g.xp6(2),
            g.hij(" ", g.lcZ(4, 8, "rates_page.no_sms_rates"), " "),
            g.xp6(2),
            g.Q6J("hidden", null !== t.smsRates),
            g.xp6(1),
            g.Q6J("ngForOf", g.DdM(10, _))("ngForTrackBy", t.trackByIndex),
            g.xp6(1),
            g.Q6J("hidden", null == t.smsRates || !t.smsRates.length),
            g.xp6(1),
            g.Q6J("ngForOf", t.smsRates)("ngForTrackBy", t.trackByFn));
        }
      }
      const x = function (t) {
          return { "header-bg": t };
        },
        b = [
          {
            path: "",
            component: (() => {
              class t {
                constructor(t, e, s, n, i, a, r) {
                  ((this.navCtrl = t),
                    (this.platform = e),
                    (this._smsService = s),
                    (this._callService = n),
                    (this._utilsService = i),
                    (this._analyticsService = a),
                    (this.cdr = r),
                    (this.views = {
                      callRates: { view: "callRates" },
                      smsRates: { view: "smsRates" },
                    }),
                    (this.searchString = ""),
                    (this.currentView = this.views.smsRates.view),
                    (this.callRates = null),
                    (this.smsRates = null),
                    (this.callRatesFull = []),
                    (this.smsRatesFull = []),
                    (this.loadedSmsRates = !1),
                    (this.currency_symbol = ""),
                    (this.canSeeCallingCardService = !1),
                    (this.scrollHeader = !1),
                    (this.onBackButtonEvent = null),
                    this._utilsService.getConfig(!0).subscribe((t) => {
                      ((this.currency_symbol = t.currency_symbol),
                        (this.canSeeCallingCardService =
                          t.canSeeCallingCardService),
                        this.canSeeCallingCardService
                          ? ((this.currentView = this.views.callRates.view),
                            this.loadCallRates())
                          : ((this.currentView = this.views.smsRates.view),
                            this.loadSmsRates()),
                        this.cdr.markForCheck());
                    }),
                    this.platform.ready().then(() => {
                      this.onBackButtonEvent =
                        this.platform.backButton.subscribeWithPriority(1, (t) =>
                          (0, l.mG)(this, void 0, void 0, function* () {
                            this.currentView == this.views.smsRates.view
                              ? (this.currentView = this.views.callRates.view)
                              : yield this.goToHome();
                          }),
                        );
                    }),
                    this._analyticsService.trackCustomerIoEvent(
                      "viewed_rates",
                    ));
                }
                ionViewDidEnter() {
                  (this._analyticsService.logFirebaseEvent(
                    this._analyticsService.CUSTOM_EVENTS.RR_PAGE_VIEW_RATES,
                  ),
                    this._analyticsService.setFirebaseScreenName(
                      "rates",
                      "RatesPage",
                    ));
                }
                ngOnDestroy() {
                  this.onBackButtonEvent.unsubscribe();
                }
                onSegmentChange(t) {
                  "callRates" == t
                    ? ((this.smsRates = null), this.loadCallRates())
                    : ((this.callRates = null), this.loadSmsRates());
                }
                onScroll(t) {
                  ((this.scrollHeader = t.detail.scrollTop >= c.V),
                    this.cdr.markForCheck());
                }
                onSearch(t) {
                  if (!t.target.value)
                    return (
                      (this.callRates = this.callRatesFull),
                      void (this.smsRates = this.smsRatesFull)
                    );
                  const e = t.target.value.toLowerCase();
                  (this.searchString.toLowerCase(),
                    e.length > 0
                      ? ((this.callRates = this.callRatesFull),
                        (this.callRates = this.callRates.filter((t) => {
                          if (t.country_name)
                            return t.country_name.toLowerCase().includes(e);
                        })),
                        (this.smsRates = this.smsRatesFull),
                        (this.smsRates = this.smsRates.filter((t) => {
                          if (t.country_name)
                            return t.country_name.toLowerCase().includes(e);
                        })))
                      : ((this.callRates = this.callRatesFull),
                        (this.smsRates = this.smsRatesFull)));
                }
                onCancel(t) {
                  ((this.callRates = this.callRatesFull),
                    (this.smsRates = this.smsRatesFull));
                }
                loadCallRates() {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    this._callService.getCallRates().subscribe((t) => {
                      ((this.callRates = t.data),
                        (this.callRatesFull = t.data),
                        this.cdr.markForCheck());
                    });
                  });
                }
                loadSmsRates() {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    this._smsService.getSmsRates().subscribe((t) => {
                      ((this.smsRates = t.data),
                        (this.smsRatesFull = this.smsRates),
                        (this.loadedSmsRates = !0),
                        this.cdr.markForCheck());
                    });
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
                trackByFn(t, e) {
                  return (null == e ? void 0 : e.country_code) || t;
                }
                trackByIndex(t) {
                  return t;
                }
              }
              return (
                (t.ɵfac = function (e) {
                  return new (e || t)(
                    g.Y36(r.SH),
                    g.Y36(r.t4),
                    g.Y36(h.t),
                    g.Y36(u.M),
                    g.Y36(d.F),
                    g.Y36(m.y),
                    g.Y36(g.sBO),
                  );
                }),
                (t.ɵcmp = g.Xpm({
                  type: t,
                  selectors: [["app-rates"]],
                  viewQuery: function (t, e) {
                    if ((1 & t && g.Gf(p, 5), 2 & t)) {
                      let t;
                      g.iGM((t = g.CRH())) && (e.clickToCallLink = t.first);
                    }
                  },
                  decls: 29,
                  vars: 27,
                  consts: [
                    [3, "ngClass"],
                    ["slot", "start"],
                    ["menu", "main-content", 1, "menu-btn"],
                    ["src", "assets/imgs/menu_outline.svg"],
                    [2, "padding", "0px"],
                    ["slot", "end"],
                    [1, "segment-toolbar", 3, "hidden"],
                    ["size", "12", 1, "ion-no-padding"],
                    [1, "rr-segmented"],
                    ["type", "button", 1, "rr-seg-item", 3, "click"],
                    ["mode", "ios", 1, "custom-toolbar-searchbar"],
                    [
                      "search-icon",
                      "assets/imgs/search.svg",
                      "show-clear-button",
                      "always",
                      1,
                      "custom-searchbar",
                      3,
                      "ngModel",
                      "placeholder",
                      "ngModelChange",
                      "ionInput",
                      "ionCancel",
                    ],
                    [
                      1,
                      "ion-padding",
                      "extended",
                      3,
                      "scrollEvents",
                      "ionScroll",
                    ],
                    [1, "switchCurrentView", 3, "ngSwitch"],
                    [4, "ngSwitchCase"],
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
                    [1, "no-results-container", 3, "hidden"],
                    ["name", "notifications"],
                    [1, "rates-skeleton", 3, "hidden"],
                    ["class", "rs-item", 4, "ngFor", "ngForOf", "ngForTrackBy"],
                    [1, "rates-list", 3, "hidden"],
                    [
                      "lines",
                      "none",
                      "class",
                      "item-transparent",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [1, "rs-item"],
                    [1, "rs-left"],
                    [1, "rs-flag", "skel-shimmer"],
                    [1, "rs-name", "skel-shimmer"],
                    [1, "rs-price", "skel-shimmer"],
                    ["lines", "none", 1, "item-transparent"],
                    ["width", "15px", 3, "src"],
                    [1, "small-text"],
                    [
                      "class",
                      "item-transparent",
                      "lines",
                      "none",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [1, "description"],
                  ],
                  template: function (t, e) {
                    (1 & t &&
                      (g.TgZ(0, "ion-header", 0),
                      g.TgZ(1, "ion-toolbar"),
                      g.TgZ(2, "ion-buttons", 1),
                      g.TgZ(3, "ion-menu-button", 2),
                      g._UZ(4, "ion-icon", 3),
                      g.qZA(),
                      g.qZA(),
                      g.TgZ(5, "ion-title", 4),
                      g._uU(6),
                      g.ALo(7, "translate"),
                      g.qZA(),
                      g.TgZ(8, "ion-buttons", 5),
                      g._UZ(9, "ion-button"),
                      g.qZA(),
                      g.qZA(),
                      g.TgZ(10, "ion-toolbar", 6),
                      g.TgZ(11, "ion-col", 7),
                      g.TgZ(12, "div", 8),
                      g.TgZ(13, "button", 9),
                      g.NdJ("click", function () {
                        return (
                          (e.currentView = e.views.callRates.view),
                          e.onSegmentChange(e.views.callRates.view)
                        );
                      }),
                      g._uU(14),
                      g.ALo(15, "translate"),
                      g.qZA(),
                      g.TgZ(16, "button", 9),
                      g.NdJ("click", function () {
                        return (
                          (e.currentView = e.views.smsRates.view),
                          e.onSegmentChange(e.views.smsRates.view)
                        );
                      }),
                      g._uU(17),
                      g.ALo(18, "translate"),
                      g.qZA(),
                      g.qZA(),
                      g.qZA(),
                      g.qZA(),
                      g.TgZ(19, "ion-toolbar", 10),
                      g.TgZ(20, "ion-searchbar", 11),
                      g.NdJ("ngModelChange", function (t) {
                        return (e.searchString = t);
                      })("ionInput", function (t) {
                        return e.onSearch(t);
                      })("ionCancel", function (t) {
                        return e.onCancel(t);
                      }),
                      g.ALo(21, "translate"),
                      g.qZA(),
                      g.qZA(),
                      g.qZA(),
                      g.TgZ(22, "ion-content", 12),
                      g.NdJ("ionScroll", function (t) {
                        return e.onScroll(t);
                      }),
                      g.TgZ(23, "div", 13),
                      g.YNc(24, R, 9, 11, "div", 14),
                      g.YNc(25, C, 9, 11, "div", 14),
                      g.qZA(),
                      g.qZA(),
                      g.TgZ(26, "ion-fab", 15),
                      g.TgZ(27, "ion-fab-button", 16),
                      g.NdJ("click", function () {
                        return e.goToSupportChat();
                      }),
                      g._UZ(28, "img", 17),
                      g.qZA(),
                      g.qZA()),
                      2 & t &&
                        (g.Q6J("ngClass", g.VKq(25, x, e.scrollHeader)),
                        g.xp6(6),
                        g.hij(" ", g.lcZ(7, 17, "rates_page.rates"), " "),
                        g.xp6(4),
                        g.Q6J("hidden", !e.canSeeCallingCardService),
                        g.xp6(2),
                        g.Udp(
                          "--seg-x",
                          e.currentView === e.views.smsRates.view
                            ? "100%"
                            : "0%",
                        ),
                        g.xp6(1),
                        g.ekj(
                          "active",
                          e.currentView === e.views.callRates.view,
                        ),
                        g.xp6(1),
                        g.hij(" ", g.lcZ(15, 19, "rates_page.calls"), " "),
                        g.xp6(2),
                        g.ekj(
                          "active",
                          e.currentView === e.views.smsRates.view,
                        ),
                        g.xp6(1),
                        g.hij(" ", g.lcZ(18, 21, "rates_page.messages"), " "),
                        g.xp6(3),
                        g.Q6J("ngModel", e.searchString)(
                          "placeholder",
                          g.lcZ(21, 23, "rates_page.search_country"),
                        ),
                        g.xp6(2),
                        g.Q6J("scrollEvents", !0),
                        g.xp6(1),
                        g.Q6J("ngSwitch", e.currentView),
                        g.xp6(1),
                        g.Q6J("ngSwitchCase", e.views.callRates.view),
                        g.xp6(1),
                        g.Q6J("ngSwitchCase", e.views.smsRates.view)));
                  },
                  directives: [
                    r.Gu,
                    n.mk,
                    r.sr,
                    r.Sm,
                    r.fG,
                    r.gu,
                    r.wd,
                    r.YG,
                    r.wI,
                    r.VI,
                    r.j9,
                    i.JJ,
                    i.On,
                    r.W2,
                    n.RF,
                    n.n9,
                    r.IJ,
                    r.W4,
                    n.sg,
                    r.q_,
                    r.Ie,
                    r.Q$,
                  ],
                  pipes: [a.X$, n.JJ],
                  styles: [
                    "ion-content[_ngcontent-%COMP%]{--padding-top: 1px !important;--background: var(--default-gray-gradient) !important}.rates-list[_ngcontent-%COMP%]{background:transparent;margin-top:1em}.rates-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]{border-bottom:1px dashed var(--ion-color-light-alt)}.rates-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]   .description[_ngcontent-%COMP%]{font-size:12px;color:var(--ion-color-gray-alt);display:block}.rates-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]   .small-text[_ngcontent-%COMP%]{font-size:12px;color:var(--ion-color-gray-alt)}.rates-skeleton[_ngcontent-%COMP%]{margin:1em 0;display:flex;flex-direction:column}.rs-item[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;padding:14px 4px;border-bottom:1px dashed var(--ion-color-light-alt)}.rs-left[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px}.rs-flag[_ngcontent-%COMP%]{width:18px;height:14px;border-radius:3px;flex-shrink:0}.rs-name[_ngcontent-%COMP%]{width:120px;height:14px}.rs-item[_ngcontent-%COMP%]:nth-child(odd)   .rs-name[_ngcontent-%COMP%]{width:140px}.rs-item[_ngcontent-%COMP%]:nth-child(3n)   .rs-name[_ngcontent-%COMP%]{width:100px}.rs-price[_ngcontent-%COMP%]{width:60px;height:14px;flex-shrink:0}.segment-toolbar[_ngcontent-%COMP%]{--min-height: 54px;margin-bottom:12px}",
                  ],
                  changeDetection: 0,
                })),
                t
              );
            })(),
          },
        ];
      let y = (() => {
          class t {}
          return (
            (t.ɵfac = function (e) {
              return new (e || t)();
            }),
            (t.ɵmod = g.oAB({ type: t })),
            (t.ɵinj = g.cJS({ imports: [[o.Bz.forChild(b)], o.Bz] })),
            t
          );
        })(),
        S = (() => {
          class t {}
          return (
            (t.ɵfac = function (e) {
              return new (e || t)();
            }),
            (t.ɵmod = g.oAB({ type: t })),
            (t.ɵinj = g.cJS({ imports: [[n.ez, i.u5, a.aw, r.Pc, y]] })),
            t
          );
        })();
    },
  },
]);
