"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [1100, 6782],
  {
    46782: function (t, n, e) {
      e.d(n, {
        R: function () {
          return i;
        },
      });
      var a = e(85345);
      function i(t) {
        return (n) => n.lift(new r(t));
      }
      class r {
        constructor(t) {
          this.notifier = t;
        }
        call(t, n) {
          const e = new o(t),
            i = (0, a.ft)(this.notifier, new a.IY(e));
          return i && !e.seenValue ? (e.add(i), n.subscribe(e)) : e;
        }
      }
      class o extends a.Ds {
        constructor(t) {
          (super(t), (this.seenValue = !1));
        }
        notifyNext() {
          ((this.seenValue = !0), this.complete());
        }
        notifyComplete() {}
      }
    },
    66781: function (t, n, e) {
      e.d(n, {
        p: function () {
          return o;
        },
      });
      var a = e(40825),
        i = e(88720),
        r = e(39075);
      let o = (() => {
        class t {
          constructor(t) {
            ((this.sanitizer = t), (this.cardsList = a));
          }
          transform(t) {
            if (!t) return "";
            const n = t.toUpperCase();
            if ("APPLE_PAY" === n) return "assets/imgs/apple-pay.svg";
            if ("GOOGLE_PAY" === n) return "assets/imgs/google-pay2.svg";
            if ("PAYPAL" === n) return "assets/imgs/paypal-logo.svg";
            const e = [
              "AMEX",
              "AMERICAN EXPRESS",
              "AMERICANEXPRESS",
              "AMERICAN-EXPRESS",
              "AMERICAN_EXPRESS",
            ].includes(n)
              ? "AMEX"
              : n;
            return this.sanitizer.bypassSecurityTrustResourceUrl(
              this.cardsList[e],
            );
          }
        }
        return (
          (t.ɵfac = function (n) {
            return new (n || t)(i.Y36(r.H7, 16));
          }),
          (t.ɵpipe = i.Yjl({ name: "cardIcon", type: t, pure: !0 })),
          t
        );
      })();
    },
    11100: function (t, n, e) {
      (e.r(n),
        e.d(n, {
          PaymentHistoryPageModule: function () {
            return S;
          },
        }));
      var a = e(38583),
        i = e(3679),
        r = e(5469),
        o = e(94490),
        s = e(34481),
        c = e(97582),
        l = e(40825),
        p = e(85650),
        d = e(79765),
        g = e(46782),
        h = e(88720),
        u = e(56046),
        _ = e(88270),
        x = e(68132),
        y = e(39075),
        m = e(48129),
        b = e(66781);
      function f(t, n) {
        (1 & t &&
          (h.TgZ(0, "div", 19),
          h._UZ(1, "ion-skeleton-text", 20),
          h.TgZ(2, "div", 21),
          h._UZ(3, "ion-skeleton-text", 22),
          h._UZ(4, "ion-skeleton-text", 23),
          h.qZA(),
          h.TgZ(5, "div", 24),
          h._UZ(6, "ion-skeleton-text", 22),
          h._UZ(7, "ion-skeleton-text", 25),
          h.qZA(),
          h.qZA()),
          2 & t &&
            (h.xp6(1),
            h.Q6J("animated", !0),
            h.xp6(2),
            h.Q6J("animated", !0),
            h.xp6(1),
            h.Q6J("animated", !0),
            h.xp6(2),
            h.Q6J("animated", !0),
            h.xp6(1),
            h.Q6J("animated", !0)));
      }
      function C(t, n) {
        if (1 & t) {
          const t = h.EpF();
          (h.TgZ(0, "ion-badge", 40),
            h.NdJ("click", function () {
              h.CHM(t);
              const n = h.oxw().$implicit;
              return h.oxw().presentStatusHelp("CANCELLED", n);
            }),
            h._UZ(1, "ion-icon", 41),
            h._uU(2),
            h.ALo(3, "translate"),
            h.qZA());
        }
        2 & t &&
          (h.xp6(2),
          h.hij(" ", h.lcZ(3, 1, "payment_history_page.cancelled"), " "));
      }
      function v(t, n) {
        if ((1 & t && (h.TgZ(0, "span", 42), h._uU(1), h.qZA()), 2 & t)) {
          const t = h.oxw().$implicit;
          (h.xp6(1), h.hij(" \xb7", t.card_last4, " "));
        }
      }
      function A(t, n) {
        if (
          (1 & t && (h.TgZ(0, "span", 43), h._uU(1), h.ALo(2, "date"), h.qZA()),
          2 & t)
        ) {
          const t = h.oxw().$implicit;
          (h.xp6(1),
            h.hij(" ", h.xi3(2, 1, t.created_at, "MMM d, h:mm a"), " "));
        }
      }
      function Z(t, n) {
        if (
          (1 & t && (h.TgZ(0, "span", 43), h._uU(1), h.ALo(2, "date"), h.qZA()),
          2 & t)
        ) {
          const t = h.oxw().$implicit;
          (h.xp6(1), h.hij(" ", h.xi3(2, 1, t.created_at, "MMM d, yyyy"), " "));
        }
      }
      function P(t, n) {
        if (1 & t) {
          const t = h.EpF();
          (h.TgZ(0, "article", 26),
            h.TgZ(1, "div", 27),
            h._UZ(2, "ion-icon", 28),
            h.qZA(),
            h.TgZ(3, "div", 21),
            h.TgZ(4, "span", 29),
            h._uU(5),
            h.ALo(6, "translate"),
            h.qZA(),
            h.TgZ(7, "span", 30),
            h._uU(8),
            h.TgZ(9, "span", 31),
            h._uU(10),
            h.qZA(),
            h.qZA(),
            h.YNc(11, C, 4, 3, "ion-badge", 32),
            h.qZA(),
            h.TgZ(12, "div", 24),
            h.TgZ(13, "span", 33),
            h._uU(14),
            h.TgZ(15, "span", 31),
            h._uU(16),
            h.qZA(),
            h.qZA(),
            h.TgZ(17, "span", 34),
            h._UZ(18, "img", 35),
            h.ALo(19, "cardIcon"),
            h.YNc(20, v, 2, 1, "span", 36),
            h.qZA(),
            h.YNc(21, A, 3, 4, "span", 37),
            h.ALo(22, "date"),
            h.YNc(23, Z, 3, 4, "span", 37),
            h.ALo(24, "date"),
            h.qZA(),
            h.TgZ(25, "ion-button", 38),
            h.NdJ("click", function () {
              const n = h.CHM(t).$implicit;
              return h.oxw().hideHistory(n.id);
            }),
            h.ALo(26, "translate"),
            h._UZ(27, "ion-icon", 39),
            h.qZA(),
            h.qZA());
        }
        if (2 & t) {
          const t = n.$implicit,
            e = h.oxw();
          (h.xp6(5),
            h.hij(" ", h.lcZ(6, 13, "payment_history_page.balance_added"), " "),
            h.xp6(3),
            h.AsE(" +", t.currency_symbol, "", t.amount, " "),
            h.xp6(2),
            h.Oqu(t.currency),
            h.xp6(1),
            h.Q6J(
              "ngIf",
              ("CANCELLED" == t.status || "REFUNDED" == t.status) &&
                "balance_refill" == t.type,
            ),
            h.xp6(3),
            h.AsE(" ", t.currency_symbol, "", t.total_charge, " "),
            h.xp6(2),
            h.Oqu(t.currency),
            h.xp6(2),
            h.Q6J("src", h.lcZ(19, 15, t.brand), h.LSH),
            h.xp6(2),
            h.Q6J(
              "ngIf",
              t.card_last4 &&
                "APPLE_PAY" !=
                  (null == t.brand ? null : t.brand.toUpperCase()) &&
                "GOOGLE_PAY" !=
                  (null == t.brand ? null : t.brand.toUpperCase()) &&
                "PAYPAL" != (null == t.brand ? null : t.brand.toUpperCase()),
            ),
            h.xp6(1),
            h.Q6J("ngIf", h.xi3(22, 17, t.created_at, "yyyy") == e.currentYear),
            h.xp6(2),
            h.Q6J("ngIf", h.xi3(24, 20, t.created_at, "yyyy") != e.currentYear),
            h.xp6(2),
            h.uIk("aria-label", h.lcZ(26, 23, "payment_history_page.hide")));
        }
      }
      const M = function (t) {
          return { "header-bg": t };
        },
        k = function () {
          return [0, 1, 2];
        },
        O = [
          {
            path: "",
            component: (() => {
              class t {
                constructor(t, n, e, a, i, r, o, s, p, g) {
                  ((this.navCtrl = t),
                    (this.alertCtrl = n),
                    (this.platform = e),
                    (this._translate = a),
                    (this._fundsService = i),
                    (this._utilsService = r),
                    (this._orderService = o),
                    (this._sanitizer = s),
                    (this._analyticsService = p),
                    (this.cdr = g),
                    (this.scrollHeader = !1),
                    (this.cardsList = l),
                    (this.currentYear = null),
                    (this.history = null),
                    (this.historyLimit = 10),
                    (this.historyOffset = 0),
                    (this.onBackButtonEvent = null),
                    (this.emptyBalanceHistoryAnimation = null),
                    (this.viewLeave$ = new d.xQ()),
                    (this.currentYear = new Date().getFullYear()),
                    this.platform.ready().then(() => {
                      this.onBackButtonEvent =
                        this.platform.backButton.subscribeWithPriority(1, (t) =>
                          (0, c.mG)(this, void 0, void 0, function* () {
                            yield this.goToHome();
                          }),
                        );
                    }));
                }
                ionViewWillLeave() {
                  this.viewLeave$.next();
                }
                ngOnDestroy() {
                  (this.onBackButtonEvent.unsubscribe(),
                    this.viewLeave$.next(),
                    this.viewLeave$.complete());
                }
                ionViewWillEnter() {
                  this._fundsService
                    .getPaymentHistory(this.historyLimit, this.historyOffset)
                    .pipe((0, g.R)(this.viewLeave$))
                    .subscribe((t) => {
                      ((this.history = t.data),
                        this.showEmptyBalanceHistoryAnimation(),
                        this.cdr.markForCheck());
                    });
                }
                ionViewDidEnter() {
                  (this._analyticsService.logFirebaseEvent(
                    this._analyticsService.CUSTOM_EVENTS
                      .RR_PAGE_VIEW_PAYMENT_HISTORY,
                  ),
                    this._analyticsService.setFirebaseScreenName(
                      "payment_history",
                      "PaymentHistoryPage",
                    ));
                }
                showEmptyBalanceHistoryAnimation() {
                  const t = this;
                  this.emptyBalanceHistoryAnimation ||
                    setTimeout(function () {
                      ((t.emptyBalanceHistoryAnimation = lottie.loadAnimation({
                        container: document.getElementById(
                          "empty-balance-history-animation",
                        ),
                        renderer: "svg",
                        loop: !0,
                        autoplay: !0,
                        path: "../../../assets/animations/empty_balance_history.json",
                      })),
                        t.cdr.markForCheck());
                    }, 100);
                }
                loadMoreHistory(t) {
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    ((this.historyOffset = this.history.length),
                      this._fundsService
                        .getPaymentHistory(
                          2 * this.historyLimit,
                          this.historyOffset,
                        )
                        .pipe((0, g.R)(this.viewLeave$))
                        .subscribe(
                          (n) => {
                            (this.history.push(...n.data),
                              t.target.complete(),
                              this.history.length >= n.total &&
                                (t.target.disabled = !0),
                              this.cdr.markForCheck());
                          },
                          (t) =>
                            (0, c.mG)(this, void 0, void 0, function* () {
                              yield this._utilsService.showErrorAlert(
                                this._utilsService.messages.GENERAL_ERROR,
                              );
                            }),
                        ));
                  });
                }
                getCardIcon(t) {
                  let n;
                  return (
                    (n =
                      "AMEX" == t ||
                      "AMERICAN EXPRESS" == t ||
                      "AMERICANEXPRESS" == t ||
                      "AMERICAN-EXPRESS" == t ||
                      "AMERICAN_EXPRESS" == t
                        ? "AMEX"
                        : t),
                    this._sanitizer.bypassSecurityTrustResourceUrl(
                      this.cardsList[n],
                    )
                  );
                }
                onScroll(t) {
                  ((this.scrollHeader = t.detail.scrollTop >= p.V),
                    this.cdr.markForCheck());
                }
                goToSupportChat() {
                  this._utilsService.openSupportChat();
                }
                goToHome() {
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    yield this.navCtrl.navigateBack("home");
                  });
                }
                hideHistory(t) {
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    const n = this;
                    yield (yield this.alertCtrl.create({
                      header: this._translate.instant(
                        "payment_history_page.hide_history_header",
                      ),
                      message: this._translate.instant(
                        "payment_history_page.hide_history_msg",
                      ),
                      cssClass: "custom-alert",
                      buttons: [
                        {
                          text: this._translate.instant(
                            "payment_history_page.hide_history_btn_1",
                          ),
                          cssClass: "custom-alert-cancel-btn",
                          handler: () => {},
                        },
                        {
                          text: this._translate.instant(
                            "payment_history_page.hide_history_btn_2",
                          ),
                          cssClass: "custom-alert-accept-btn",
                          handler: () =>
                            (0, c.mG)(this, void 0, void 0, function* () {
                              (yield n._utilsService.showLoading(),
                                n._orderService.archiveOrder(t).subscribe(
                                  (e) => {
                                    (n._utilsService.dismissLoading(),
                                      n.history.forEach((e, a) => {
                                        e.id === t && n.history.splice(a, 1);
                                      }),
                                      n.cdr.markForCheck());
                                  },
                                  (t) =>
                                    (0, c.mG)(
                                      this,
                                      void 0,
                                      void 0,
                                      function* () {
                                        (n._utilsService.dismissLoading(),
                                          yield n._utilsService.showErrorAlert(
                                            n._utilsService.messages
                                              .GENERAL_ERROR,
                                          ));
                                      },
                                    ),
                                ));
                            }),
                        },
                      ],
                    })).present();
                  });
                }
                trackByIndex(t) {
                  return t;
                }
                trackByFn(t, n) {
                  return (null == n ? void 0 : n.id) || t;
                }
                presentStatusHelp(t, n) {
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    let e = "";
                    ("CANCELLED" === t &&
                      (e =
                        this._translate.instant(
                          "payment_history_page.cancelled_msg_1",
                        ) +
                        n.brand.toUpperCase() +
                        " - " +
                        n.card_last4 +
                        "</strong>" +
                        this._translate.instant(
                          "payment_history_page.cancelled_msg_2",
                        )),
                      yield (yield this.alertCtrl.create({
                        cssClass: "custom-alert",
                        header: this._translate.instant(
                          "payment_history_page.status_help_header",
                        ),
                        message: e,
                        buttons: [
                          {
                            text: this._translate.instant(
                              "payment_history_page.status_help_btn_1",
                            ),
                            cssClass: "custom-alert-accept-btn",
                          },
                        ],
                      })).present());
                  });
                }
              }
              return (
                (t.ɵfac = function (n) {
                  return new (n || t)(
                    h.Y36(o.SH),
                    h.Y36(o.Br),
                    h.Y36(o.t4),
                    h.Y36(r.sK),
                    h.Y36(u.B),
                    h.Y36(_.F),
                    h.Y36(x.p),
                    h.Y36(y.H7),
                    h.Y36(m.y),
                    h.Y36(h.sBO),
                  );
                }),
                (t.ɵcmp = h.Xpm({
                  type: t,
                  selectors: [["app-payment-history"]],
                  decls: 25,
                  vars: 16,
                  consts: [
                    [3, "ngClass"],
                    ["slot", "start"],
                    ["menu", "main-content", 1, "menu-btn"],
                    ["src", "assets/imgs/menu_outline.svg"],
                    [2, "padding", "0px"],
                    ["slot", "end"],
                    [1, "ion-padding", 3, "scrollEvents", "ionScroll"],
                    [1, "no-results-container", 3, "hidden"],
                    [
                      "id",
                      "empty-balance-history-animation",
                      1,
                      "no-results-animation",
                    ],
                    [1, "data-notfound-text"],
                    [1, "rr-balance-skeleton", 3, "hidden"],
                    [
                      "class",
                      "rr-balance-row rr-balance-row--sk",
                      4,
                      "ngFor",
                      "ngForOf",
                    ],
                    [1, "rr-balance-list"],
                    [
                      "class",
                      "rr-balance-row",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    ["threshold", "30%", 3, "ionInfinite"],
                    ["loadingSpinner", "dots"],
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
                    [1, "rr-balance-row", "rr-balance-row--sk"],
                    [1, "rr-balance-icon", 3, "animated"],
                    [1, "rr-balance-col", "rr-balance-col--left"],
                    [1, "sk-w60", "sk-h11", 3, "animated"],
                    [1, "sk-w45", "sk-h14", 3, "animated"],
                    [1, "rr-balance-col", "rr-balance-col--right"],
                    [1, "sk-w45", "sk-h11", 3, "animated"],
                    [1, "rr-balance-row"],
                    [1, "rr-balance-icon"],
                    ["name", "wallet-outline"],
                    [1, "rr-balance-label"],
                    [1, "rr-balance-amount"],
                    [1, "rr-balance-currency"],
                    [
                      "class",
                      "rr-balance-status",
                      "mode",
                      "ios",
                      "color",
                      "dark",
                      3,
                      "click",
                      4,
                      "ngIf",
                    ],
                    [1, "rr-balance-total"],
                    [1, "rr-balance-card"],
                    ["alt", "", 1, "rr-balance-card-icon", 3, "src"],
                    ["class", "rr-balance-card-last4", 4, "ngIf"],
                    ["class", "rr-balance-date", 4, "ngIf"],
                    ["fill", "clear", 1, "rr-balance-hide", 3, "click"],
                    ["slot", "icon-only", "name", "eye-off-outline"],
                    [
                      "mode",
                      "ios",
                      "color",
                      "dark",
                      1,
                      "rr-balance-status",
                      3,
                      "click",
                    ],
                    ["name", "alert-circle-outline"],
                    [1, "rr-balance-card-last4"],
                    [1, "rr-balance-date"],
                  ],
                  template: function (t, n) {
                    (1 & t &&
                      (h.TgZ(0, "ion-header", 0),
                      h.TgZ(1, "ion-toolbar"),
                      h.TgZ(2, "ion-buttons", 1),
                      h.TgZ(3, "ion-menu-button", 2),
                      h._UZ(4, "ion-icon", 3),
                      h.qZA(),
                      h.qZA(),
                      h.TgZ(5, "ion-title", 4),
                      h._uU(6),
                      h.ALo(7, "translate"),
                      h.qZA(),
                      h.TgZ(8, "ion-buttons", 5),
                      h._UZ(9, "ion-button"),
                      h.qZA(),
                      h.qZA(),
                      h.qZA(),
                      h.TgZ(10, "ion-content", 6),
                      h.NdJ("ionScroll", function (t) {
                        return n.onScroll(t);
                      }),
                      h.TgZ(11, "div", 7),
                      h._UZ(12, "div", 8),
                      h.TgZ(13, "span", 9),
                      h._uU(14),
                      h.ALo(15, "translate"),
                      h.qZA(),
                      h.qZA(),
                      h.TgZ(16, "div", 10),
                      h.YNc(17, f, 8, 5, "div", 11),
                      h.qZA(),
                      h.TgZ(18, "div", 12),
                      h.YNc(19, P, 28, 25, "article", 13),
                      h.qZA(),
                      h.TgZ(20, "ion-infinite-scroll", 14),
                      h.NdJ("ionInfinite", function (t) {
                        return n.loadMoreHistory(t);
                      }),
                      h._UZ(21, "ion-infinite-scroll-content", 15),
                      h.qZA(),
                      h.qZA(),
                      h.TgZ(22, "ion-fab", 16),
                      h.TgZ(23, "ion-fab-button", 17),
                      h.NdJ("click", function () {
                        return n.goToSupportChat();
                      }),
                      h._UZ(24, "img", 18),
                      h.qZA(),
                      h.qZA()),
                      2 & t &&
                        (h.Q6J("ngClass", h.VKq(13, M, n.scrollHeader)),
                        h.xp6(6),
                        h.hij(
                          " ",
                          h.lcZ(7, 9, "payment_history_page.balance_history"),
                          " ",
                        ),
                        h.xp6(4),
                        h.Q6J("scrollEvents", !0),
                        h.xp6(1),
                        h.Q6J("hidden", null == n.history || n.history.length),
                        h.xp6(3),
                        h.hij(
                          " ",
                          h.lcZ(
                            15,
                            11,
                            "payment_history_page.dont_have_balance_history",
                          ),
                          " ",
                        ),
                        h.xp6(2),
                        h.Q6J("hidden", null !== n.history),
                        h.xp6(1),
                        h.Q6J("ngForOf", h.DdM(15, k)),
                        h.xp6(2),
                        h.Q6J("ngForOf", n.history)(
                          "ngForTrackBy",
                          n.trackByFn,
                        )));
                  },
                  directives: [
                    o.Gu,
                    a.mk,
                    o.sr,
                    o.Sm,
                    o.fG,
                    o.gu,
                    o.wd,
                    o.YG,
                    o.W2,
                    a.sg,
                    o.ju,
                    o.MB,
                    o.IJ,
                    o.W4,
                    o.CK,
                    a.O5,
                    o.yp,
                  ],
                  pipes: [r.X$, b.p, a.uU],
                  styles: [
                    '.rr-balance-list[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:12px;gap:12px;padding:4px 0 16px;margin-top:-.6em}.rr-balance-row[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:12px;gap:12px;padding:18px 12px 18px 16px;background:#ffffff;border-radius:16px;box-shadow:0 1px 2px #1a1d2e0a,0 6px 18px #1a1d2e0d}.rr-balance-icon[_ngcontent-%COMP%]{flex:0 0 44px;width:44px;height:44px;border-radius:50%;background:var(--rr-ds-vessel-neutral);box-shadow:inset 0 0 0 1px #0f17280a;display:inline-flex;align-items:center;justify-content:center}.rr-balance-icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:22px;color:var(--rr-ds-brand)}.rr-balance-col[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:6px;gap:6px;min-width:0}.rr-balance-col--left[_ngcontent-%COMP%]{flex:1 1 auto;align-items:flex-start;grid-gap:5px;gap:5px}.rr-balance-col--right[_ngcontent-%COMP%]{flex:0 0 auto;align-items:flex-end;text-align:right;grid-gap:7px;gap:7px}.rr-balance-label[_ngcontent-%COMP%]{font-size:11.5px;font-weight:600;color:var(--rr-ds-text-muted);letter-spacing:.2px;text-transform:uppercase;line-height:1}.rr-balance-amount[_ngcontent-%COMP%]{display:inline-flex;align-items:baseline;grid-gap:3px;gap:3px;font-size:17px;font-weight:700;color:var(--rr-ds-text-strong);letter-spacing:-.2px;line-height:1.2}.rr-balance-total[_ngcontent-%COMP%]{display:inline-flex;align-items:baseline;grid-gap:3px;gap:3px;font-size:13px;font-weight:600;color:var(--rr-ds-text-muted);letter-spacing:0;line-height:1}.rr-balance-currency[_ngcontent-%COMP%]{font-size:10px;font-weight:600;color:var(--ion-color-gray-alt)}.rr-balance-card[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:5px;gap:5px;padding:4px 10px 4px 4px;background:#f3f4f8;border-radius:999px;line-height:1}.rr-balance-card[_ngcontent-%COMP%]   .rr-balance-card-icon[_ngcontent-%COMP%]{display:block;width:36px;height:24px;-o-object-fit:contain;object-fit:contain}.rr-balance-card[_ngcontent-%COMP%]   .rr-balance-card-icon[src$="paypal-logo.svg"][_ngcontent-%COMP%]{width:48px}.rr-balance-card[_ngcontent-%COMP%]   .rr-balance-card-icon[src$="google-pay2.svg"][_ngcontent-%COMP%]{width:40px}.rr-balance-card[_ngcontent-%COMP%]   .rr-balance-card-icon[src$="apple-pay.svg"][_ngcontent-%COMP%]{width:40px}.rr-balance-card[_ngcontent-%COMP%]   .rr-balance-card-last4[_ngcontent-%COMP%]{font-size:13px;font-weight:600;color:var(--rr-ds-text-strong);line-height:1}.rr-balance-date[_ngcontent-%COMP%]{font-size:11.5px;font-weight:500;color:var(--rr-ds-text-muted);line-height:1;white-space:nowrap}.rr-balance-status[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:4px;gap:4px;padding:3px 8px;font-size:10.5px;font-weight:600;line-height:1.2;letter-spacing:.2px;border-radius:999px}.rr-balance-status[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:12px}.rr-balance-hide[_ngcontent-%COMP%]{--color: var(--ion-color-gray-alt);--padding-start: 4px;--padding-end: 4px;--background: transparent;height:36px;width:32px;flex-shrink:0;margin:0}.rr-balance-hide[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px}.rr-balance-skeleton[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:12px;gap:12px;padding:4px 0 16px;margin-top:-.6em}.rr-balance-skeleton[_ngcontent-%COMP%]   .rr-balance-row--sk[_ngcontent-%COMP%]{padding:14px 10px 14px 14px}.rr-balance-skeleton[_ngcontent-%COMP%]   .rr-balance-icon[_ngcontent-%COMP%]{background:transparent;box-shadow:none;overflow:hidden}.rr-balance-skeleton[_ngcontent-%COMP%]   .rr-balance-icon[_ngcontent-%COMP%]   ion-skeleton-text[_ngcontent-%COMP%]{width:100%;height:100%;border-radius:50%;margin:0}.rr-balance-skeleton[_ngcontent-%COMP%]   .rr-balance-col[_ngcontent-%COMP%]   ion-skeleton-text[_ngcontent-%COMP%]{border-radius:8px;margin:0}.rr-balance-skeleton[_ngcontent-%COMP%]   .rr-balance-col[_ngcontent-%COMP%]   ion-skeleton-text.sk-w60[_ngcontent-%COMP%]{width:90px}.rr-balance-skeleton[_ngcontent-%COMP%]   .rr-balance-col[_ngcontent-%COMP%]   ion-skeleton-text.sk-w45[_ngcontent-%COMP%]{width:70px}.rr-balance-skeleton[_ngcontent-%COMP%]   .rr-balance-col[_ngcontent-%COMP%]   ion-skeleton-text.sk-h14[_ngcontent-%COMP%]{height:14px}.rr-balance-skeleton[_ngcontent-%COMP%]   .rr-balance-col[_ngcontent-%COMP%]   ion-skeleton-text.sk-h11[_ngcontent-%COMP%]{height:11px}',
                  ],
                  changeDetection: 0,
                })),
                t
              );
            })(),
          },
        ];
      let w = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = h.oAB({ type: t })),
          (t.ɵinj = h.cJS({ imports: [[s.Bz.forChild(O)], s.Bz] })),
          t
        );
      })();
      var E = e(22522);
      let S = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = h.oAB({ type: t })),
          (t.ɵinj = h.cJS({ imports: [[a.ez, i.u5, r.aw, o.Pc, w, E.D]] })),
          t
        );
      })();
    },
  },
]);
