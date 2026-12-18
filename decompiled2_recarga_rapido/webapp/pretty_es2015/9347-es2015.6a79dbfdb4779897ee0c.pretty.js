"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [9347, 7311],
  {
    18692: function (n, t, e) {
      e.d(t, {
        K: function () {
          return d;
        },
      });
      var o = e(38583),
        i = e(3679),
        a = e(5469),
        c = e(94490),
        r = e(22522),
        s = e(88720);
      let d = (() => {
        class n {}
        return (
          (n.ɵfac = function (t) {
            return new (t || n)();
          }),
          (n.ɵmod = s.oAB({ type: n })),
          (n.ɵinj = s.cJS({ imports: [[o.ez, i.u5, i.UX, a.aw, c.Pc, r.D]] })),
          n
        );
      })();
    },
    39449: function (n, t, e) {
      e.d(t, {
        S: function () {
          return m;
        },
      });
      var o = e(38583),
        i = e(3679),
        a = e(5469),
        c = e(94490),
        r = e(22522),
        s = e(57311),
        d = e(18692),
        l = e(88720);
      let m = (() => {
        class n {}
        return (
          (n.ɵfac = function (t) {
            return new (t || n)();
          }),
          (n.ɵmod = l.oAB({ type: n })),
          (n.ɵinj = l.cJS({
            imports: [
              [o.ez, i.u5, i.UX, a.aw, c.Pc, r.D, s.AddCardModalModule, d.K],
            ],
          })),
          n
        );
      })();
    },
    57311: function (n, t, e) {
      (e.r(t),
        e.d(t, {
          AddCardModalModule: function () {
            return p;
          },
        }));
      var o = e(38583),
        i = e(3679),
        a = e(5469),
        c = e(94490),
        r = e(34481),
        s = e(96750),
        d = e(88720);
      const l = [{ path: "", component: s.l }];
      let m = (() => {
        class n {}
        return (
          (n.ɵfac = function (t) {
            return new (t || n)();
          }),
          (n.ɵmod = d.oAB({ type: n })),
          (n.ɵinj = d.cJS({ imports: [[r.Bz.forChild(l)], r.Bz] })),
          n
        );
      })();
      var g = e(80680),
        u = e(93319),
        _ = e(22522),
        C = e(18692);
      let p = (() => {
        class n {}
        return (
          (n.ɵfac = function (t) {
            return new (t || n)();
          }),
          (n.ɵmod = d.oAB({ type: n })),
          (n.ɵinj = d.cJS({
            imports: [[o.ez, i.u5, i.UX, a.aw, c.Pc, m, g.J7, u.UV, _.D, C.K]],
          })),
          n
        );
      })();
    },
    29347: function (n, t, e) {
      (e.r(t),
        e.d(t, {
          PaymentMethodsPageModule: function () {
            return O;
          },
        }));
      var o = e(38583),
        i = e(3679),
        a = e(5469),
        c = e(94490),
        r = e(34481),
        s = e(97582),
        d = e(85650),
        l = e(29478),
        m = e(88720),
        g = e(51863),
        u = e(88270),
        _ = e(48129);
      function C(n, t) {
        if (1 & n) {
          const n = m.EpF();
          (m.TgZ(0, "ion-button", 16),
            m.NdJ("click", function () {
              return (m.CHM(n), m.oxw().onClickToAddCard());
            }),
            m._UZ(1, "ion-icon", 17),
            m._uU(2),
            m.ALo(3, "translate"),
            m.qZA());
        }
        2 & n &&
          (m.xp6(2),
          m.hij(" ", m.lcZ(3, 1, "payment_methods_page.add_new_card"), " "));
      }
      const p = function (n) {
          return { "header-bg": n };
        },
        h = function (n) {
          return { "pg-addcard-open": n };
        },
        P = [
          {
            path: "",
            component: (() => {
              class n {
                constructor(n, t, e, o, i, a, c) {
                  ((this.navCtrl = n),
                    (this.alertCtrl = t),
                    (this.platform = e),
                    (this._translate = o),
                    (this._paymentService = i),
                    (this._utilsService = a),
                    (this._analyticsService = c),
                    (this.isAddCardOpen = !1),
                    (this.cardsList = null),
                    (this.scrollHeader = !1),
                    (this.procedence = "payment_methods_page"),
                    (this.onCardVerificationSuccess = null),
                    (this.onBackButtonEvent = null),
                    (this.emptyPaymentMethodsAnimation = null),
                    (this.currency = ""),
                    (this.currency_symbol = ""),
                    (this.onCardVerificationSuccess =
                      this._paymentService.onCardVerificationSuccess.subscribe(
                        (n) =>
                          (0, s.mG)(this, void 0, void 0, function* () {
                            const t = n;
                            (this.cardsList.forEach((n, e) => {
                              n.card_id === t.card_id &&
                                (this.cardsList[e].is_hard_risk = !1);
                            }),
                              yield this.presentCardVerifiedAlert());
                          }),
                      )),
                    this.platform.ready().then(() => {
                      this.onBackButtonEvent =
                        this.platform.backButton.subscribeWithPriority(1, (n) =>
                          (0, s.mG)(this, void 0, void 0, function* () {
                            yield this.goToHome();
                          }),
                        );
                    }));
                }
                ngOnInit() {
                  const n = this;
                  setTimeout(function () {
                    n.showEmptyPaymentMethodsAnimation();
                  });
                }
                ionViewDidEnter() {
                  (this._analyticsService.logFirebaseEvent(
                    this._analyticsService.CUSTOM_EVENTS
                      .RR_PAGE_VIEW_PAYMENT_METHODS,
                  ),
                    this._analyticsService.setFirebaseScreenName(
                      "payment_methods",
                      "PaymentMethodsPage",
                    ));
                }
                ngOnDestroy() {
                  (this.onCardVerificationSuccess.unsubscribe(),
                    this.onBackButtonEvent.unsubscribe());
                }
                onPaymentGatewaySelected(n) {
                  this._utilsService.dismissLoading();
                }
                returnToSummary() {}
                getTotalPay() {
                  return 0;
                }
                showEmptyPaymentMethodsAnimation() {
                  const n = this;
                  this.emptyPaymentMethodsAnimation ||
                    setTimeout(function () {
                      n.emptyPaymentMethodsAnimation = lottie.loadAnimation({
                        container: document.getElementById(
                          "empty-payment-methods-animation",
                        ),
                        renderer: "svg",
                        loop: !0,
                        autoplay: !0,
                        path: "../../../assets/animations/empty_payment_methods.json",
                      });
                    }, 100);
                }
                onScroll(n) {
                  this.scrollHeader = n.detail.scrollTop >= d.V;
                }
                presentCardVerifiedAlert() {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    yield (yield this.alertCtrl.create({
                      cssClass: "custom-alert",
                      header: this._translate.instant(
                        "payment_methods_page.card_verified_header",
                      ),
                      message: this._translate.instant(
                        "payment_methods_page.card_verified_msg",
                      ),
                      buttons: [
                        {
                          text: this._translate.instant(
                            "payment_methods_page.card_verified_btn_1",
                          ),
                          cssClass: "custom-alert-accept-btn",
                          handler: () => {},
                        },
                      ],
                    })).present();
                  });
                }
                onClickToAddCard() {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    yield this.PaymentGatewayComponentChild.showAddCardForm();
                  });
                }
                goToSupportChat() {
                  this._utilsService.openSupportChat();
                }
                goToHome() {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    yield this.navCtrl.navigateRoot("home");
                  });
                }
              }
              return (
                (n.ɵfac = function (t) {
                  return new (t || n)(
                    m.Y36(c.SH),
                    m.Y36(c.Br),
                    m.Y36(c.t4),
                    m.Y36(a.sK),
                    m.Y36(g.t),
                    m.Y36(u.F),
                    m.Y36(_.y),
                  );
                }),
                (n.ɵcmp = m.Xpm({
                  type: n,
                  selectors: [["app-payment-methods"]],
                  viewQuery: function (n, t) {
                    if ((1 & n && (m.Gf(c.W2, 5), m.Gf(l.$, 5)), 2 & n)) {
                      let n;
                      (m.iGM((n = m.CRH())) && (t.content = n.first),
                        m.iGM((n = m.CRH())) &&
                          (t.PaymentGatewayComponentChild = n.first));
                    }
                  },
                  decls: 23,
                  vars: 23,
                  consts: [
                    [3, "ngClass"],
                    ["slot", "start"],
                    ["menu", "main-content", 1, "menu-btn"],
                    ["src", "assets/imgs/menu_outline.svg"],
                    [2, "padding", "0px"],
                    ["slot", "end"],
                    [
                      1,
                      "ion-padding",
                      3,
                      "scrollEvents",
                      "ngClass",
                      "ionScroll",
                    ],
                    [1, "no-results-container", 3, "hidden"],
                    [
                      "id",
                      "empty-payment-methods-animation",
                      1,
                      "no-results-animation",
                    ],
                    [2, "position", "relative", "top", "-1em"],
                    [
                      3,
                      "currency",
                      "totalPay",
                      "currencySymbol",
                      "content",
                      "procedence",
                      "onPaymentGatewaySelected",
                      "onPaymentGatewayGoToSummary",
                      "addCardModeChange",
                    ],
                    [1, "ion-no-border", 3, "ngClass"],
                    [
                      "class",
                      "custom-btn custom-blue-btn add-another-btn",
                      3,
                      "click",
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
                    [
                      1,
                      "custom-btn",
                      "custom-blue-btn",
                      "add-another-btn",
                      3,
                      "click",
                    ],
                    ["name", "card-outline", "slot", "start"],
                  ],
                  template: function (n, t) {
                    (1 & n &&
                      (m.TgZ(0, "ion-header", 0),
                      m.TgZ(1, "ion-toolbar"),
                      m.TgZ(2, "ion-buttons", 1),
                      m.TgZ(3, "ion-menu-button", 2),
                      m._UZ(4, "ion-icon", 3),
                      m.qZA(),
                      m.qZA(),
                      m.TgZ(5, "ion-title", 4),
                      m._uU(6),
                      m.ALo(7, "translate"),
                      m.qZA(),
                      m.TgZ(8, "ion-buttons", 5),
                      m._UZ(9, "ion-button"),
                      m.qZA(),
                      m.qZA(),
                      m.qZA(),
                      m.TgZ(10, "ion-content", 6),
                      m.NdJ("ionScroll", function (n) {
                        return t.onScroll(n);
                      }),
                      m.TgZ(11, "div", 7),
                      m._UZ(12, "div", 8),
                      m.TgZ(13, "span", 9),
                      m._uU(14),
                      m.ALo(15, "translate"),
                      m.qZA(),
                      m.qZA(),
                      m.TgZ(16, "ion-row"),
                      m.TgZ(17, "payment-gateway", 10),
                      m.NdJ("onPaymentGatewaySelected", function (n) {
                        return t.onPaymentGatewaySelected(n);
                      })("onPaymentGatewayGoToSummary", function () {
                        return t.returnToSummary();
                      })("addCardModeChange", function (n) {
                        return (t.isAddCardOpen = n);
                      }),
                      m.qZA(),
                      m.qZA(),
                      m.qZA(),
                      m.TgZ(18, "ion-footer", 11),
                      m.YNc(19, C, 4, 3, "ion-button", 12),
                      m.qZA(),
                      m.TgZ(20, "ion-fab", 13),
                      m.TgZ(21, "ion-fab-button", 14),
                      m.NdJ("click", function () {
                        return t.goToSupportChat();
                      }),
                      m._UZ(22, "img", 15),
                      m.qZA(),
                      m.qZA()),
                      2 & n &&
                        (m.Q6J("ngClass", m.VKq(17, p, t.scrollHeader)),
                        m.xp6(6),
                        m.hij(
                          " ",
                          m.lcZ(7, 13, "payment_methods_page.payment_methods"),
                          " ",
                        ),
                        m.xp6(4),
                        m.Q6J("scrollEvents", !0)(
                          "ngClass",
                          m.VKq(19, h, t.isAddCardOpen),
                        ),
                        m.xp6(1),
                        m.Q6J(
                          "hidden",
                          !(
                            null != t.PaymentGatewayComponentChild &&
                            t.PaymentGatewayComponentChild.cardsLoaded
                          ) ||
                            t.isAddCardOpen ||
                            ((null == t.PaymentGatewayComponentChild
                              ? null
                              : t.PaymentGatewayComponentChild.cardsLoaded) &&
                              (null == t.PaymentGatewayComponentChild
                                ? null
                                : t.PaymentGatewayComponentChild.cards.length)),
                        ),
                        m.xp6(3),
                        m.hij(
                          " ",
                          m.lcZ(15, 15, "payment_methods_page.no_cards_stored"),
                          " ",
                        ),
                        m.xp6(3),
                        m.Q6J("currency", t.currency)(
                          "totalPay",
                          t.getTotalPay(),
                        )("currencySymbol", t.currency_symbol)(
                          "content",
                          t.content,
                        )("procedence", t.procedence),
                        m.xp6(1),
                        m.Q6J("ngClass", m.VKq(21, h, t.isAddCardOpen)),
                        m.xp6(1),
                        m.Q6J("ngIf", !t.isAddCardOpen)));
                  },
                  directives: [
                    c.Gu,
                    o.mk,
                    c.sr,
                    c.Sm,
                    c.fG,
                    c.gu,
                    c.wd,
                    c.YG,
                    c.W2,
                    c.Nd,
                    l.$,
                    c.fr,
                    o.O5,
                    c.IJ,
                    c.W4,
                  ],
                  pipes: [a.X$],
                  styles: [
                    '@charset "UTF-8";.cards-section[_ngcontent-%COMP%]   ion-list[_ngcontent-%COMP%]{background:transparent}.cards-section[_ngcontent-%COMP%]   ion-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]{--inner-padding-end: 0}.cards-section[_ngcontent-%COMP%]   ion-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]::part(native){background:transparent;padding-inline-start:0;padding-inline-end:0}.cards-section[_ngcontent-%COMP%]   ion-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]{margin:0}.cards-section[_ngcontent-%COMP%]   ion-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   ion-card[_ngcontent-%COMP%]{height:70px;border-radius:15px;margin:.4em 1em .8em 0;box-shadow:var(--default-btn-shadow)}.cards-section[_ngcontent-%COMP%]   ion-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   ion-card[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]:last-child{align-items:center;justify-content:center;display:flex}.cards-section[_ngcontent-%COMP%]   ion-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   ion-card[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]:last-child   ion-button[_ngcontent-%COMP%]{text-transform:none}.cards-section[_ngcontent-%COMP%]   ion-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   ion-card[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]:first-child{align-items:center;justify-content:flex-start;display:flex;padding-left:1em}.cards-section[_ngcontent-%COMP%]   ion-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   ion-card[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]:first-child   img[_ngcontent-%COMP%]{width:50px}.cards-section[_ngcontent-%COMP%]   ion-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   ion-card[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]:first-child   .card-numbers[_ngcontent-%COMP%]{color:var(--ion-color-gray-alt);font-size:18px;font-weight:500;margin-left:.1em}.cards-section[_ngcontent-%COMP%]   ion-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   ion-card[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]:first-child   div[_ngcontent-%COMP%]{display:flex;align-items:center}.cards-section[_ngcontent-%COMP%]   ion-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]{padding:0;padding-inline-start:0;margin-inline-start:0;height:100%;align-items:center;display:flex}.cards-section[_ngcontent-%COMP%]   ion-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]   ion-button[_ngcontent-%COMP%]{width:48px;height:48px;border-radius:15px}.cards-section[_ngcontent-%COMP%]   ion-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]   ion-button.remove-btn[_ngcontent-%COMP%]{--background: white;margin-right:.5em;color:var(--ion-color-gray-alt)}.cards-section[_ngcontent-%COMP%]   ion-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]   ion-button[_ngcontent-%COMP%]::part(native){border-radius:15px;box-shadow:var(--default-btn-shadow)}.cards-section[_ngcontent-%COMP%]   ion-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]   p[_ngcontent-%COMP%]{margin-top:5px;font-size:11px;text-align:center}payment-gateway[_ngcontent-%COMP%]{width:100%}.fake-avatar-list[_ngcontent-%COMP%]{margin:0}.fake-avatar-list[_ngcontent-%COMP%]   ion-note[_ngcontent-%COMP%]{margin-left:0;padding-left:.6em}.fake-avatar-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]::part(native){--border-color: transparent!important}.fake-avatar-item[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{height:4.3em;margin-top:0;margin-bottom:0}.fake-avatar-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]   ion-note[_ngcontent-%COMP%]   .fake-btn[_ngcontent-%COMP%]{position:relative;top:-2px}.data-notfound-text[_ngcontent-%COMP%]{animation-delay:1s}',
                  ],
                })),
                n
              );
            })(),
          },
        ];
      let y = (() => {
        class n {}
        return (
          (n.ɵfac = function (t) {
            return new (t || n)();
          }),
          (n.ɵmod = m.oAB({ type: n })),
          (n.ɵinj = m.cJS({ imports: [[r.Bz.forChild(P)], r.Bz] })),
          n
        );
      })();
      var M = e(39449);
      let O = (() => {
        class n {}
        return (
          (n.ɵfac = function (t) {
            return new (t || n)();
          }),
          (n.ɵmod = m.oAB({ type: n })),
          (n.ɵinj = m.cJS({ imports: [[o.ez, i.u5, a.aw, c.Pc, y, M.S]] })),
          n
        );
      })();
    },
  },
]);
