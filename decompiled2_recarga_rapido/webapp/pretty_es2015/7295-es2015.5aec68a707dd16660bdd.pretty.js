"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [7295],
  {
    87295: function (t, n, e) {
      (e.r(n),
        e.d(n, {
          GiftCardPaymentCompletedPageModule: function () {
            return Z;
          },
        }));
      var o = e(38583),
        i = e(3679),
        r = e(5469),
        a = e(94490),
        c = e(34481),
        s = e(97582),
        l = e(28594),
        g = e(88720),
        p = e(88270),
        d = e(73071),
        u = e(48129),
        f = e(77466);
      function m(t, n) {
        if (
          (1 & t &&
            (g.TgZ(0, "p", 25),
            g._uU(1),
            g.ALo(2, "translate"),
            g.TgZ(3, "strong"),
            g._uU(4),
            g.qZA(),
            g.qZA()),
          2 & t)
        ) {
          const t = g.oxw();
          (g.xp6(1),
            g.hij(" ", g.lcZ(2, 2, "payment_completed_page.sent_to"), " "),
            g.xp6(3),
            g.Oqu(t.userProfile.email));
        }
      }
      function h(t, n) {
        if ((1 & t && g._UZ(0, "ion-img", 26), 2 & t)) {
          const t = g.oxw();
          g.Q6J("src", t.brandLogo);
        }
      }
      function x(t, n) {
        if ((1 & t && (g.TgZ(0, "span", 27), g._uU(1), g.qZA()), 2 & t)) {
          const t = g.oxw();
          (g.xp6(1), g.Oqu(t.countryName));
        }
      }
      function _(t, n) {
        if (
          (1 & t &&
            (g.TgZ(0, "div", 28),
            g._UZ(1, "div", 29),
            g.TgZ(2, "p", 30),
            g._UZ(3, "ion-icon", 31),
            g.TgZ(4, "span"),
            g._uU(5),
            g.qZA(),
            g.qZA(),
            g.qZA()),
          2 & t)
        ) {
          const t = g.oxw();
          (g.xp6(5), g.Oqu(t.hintText));
        }
      }
      const y = function (t) {
          return { name: t };
        },
        b = function (t) {
          return { brand: t };
        },
        v = [
          {
            path: "",
            component: (() => {
              class t {
                constructor(t, n, e, o, i, r, a, c) {
                  ((this.route = t),
                    (this.navCtrl = n),
                    (this._utilsService = e),
                    (this._userService = o),
                    (this._analyticsService = i),
                    (this._translate = r),
                    (this._platform = a),
                    (this._giftCardsService = c),
                    (this.userProfile = null),
                    (this.total = 0),
                    (this.orderId = null),
                    (this.deliveryInfo = {}),
                    (this.currency = ""),
                    (this.currency_symbol = ""),
                    (this.brandName = ""),
                    (this.brandLogo = ""),
                    (this.brandColor = ""),
                    (this.displayValue = ""),
                    (this.countryName = ""),
                    (this.paymentCompletedAnimation = null),
                    (this.showNextSteps = !1),
                    (this.backButtonSub = null),
                    this.route.queryParams.subscribe((t) =>
                      (0, s.mG)(this, void 0, void 0, function* () {
                        if (
                          ((this.total = t.total ? t.total : 0),
                          (this.orderId = t.orderId ? t.orderId : null),
                          t.deliveryInfo)
                        )
                          try {
                            this.deliveryInfo = JSON.parse(
                              String(t.deliveryInfo),
                            );
                          } catch (n) {
                            this.deliveryInfo = {};
                          }
                        ((this.brandName = t.brandName
                          ? String(t.brandName)
                          : ""),
                          (this.brandLogo = t.brandLogo
                            ? String(t.brandLogo)
                            : ""),
                          (this.brandColor = t.brandColor
                            ? String(t.brandColor)
                            : ""),
                          (this.displayValue = t.displayValue
                            ? String(t.displayValue)
                            : ""),
                          (this.countryName = t.countryName
                            ? String(t.countryName)
                            : ""),
                          this.total
                            ? (this._utilsService.getConfig().subscribe((t) => {
                                ((this.currency = t.currency),
                                  (this.currency_symbol = t.currency_symbol));
                              }),
                              this._userService
                                .getUserProfileData()
                                .subscribe((t) => {
                                  ((this.userProfile = t.data),
                                    this.revealNextSteps());
                                }))
                            : yield this.navCtrl.navigateBack("home"));
                      }),
                    ));
                }
                ionViewWillEnter() {
                  ((this._giftCardsService.giftCardsInCart = []),
                    (this.backButtonSub =
                      this._platform.backButton.subscribeWithPriority(
                        9999,
                        () => {},
                      )));
                }
                ionViewWillLeave() {
                  this.backButtonSub &&
                    (this.backButtonSub.unsubscribe(),
                    (this.backButtonSub = null));
                }
                ionViewDidEnter() {
                  if (this.ionContent)
                    try {
                      this.ionContent.scrollToTop(0);
                    } catch (t) {}
                  (this.showPaymentCompletedAnimation(),
                    this.launchConfetti(),
                    this._analyticsService.setFirebaseScreenName(
                      "gift_card_payment_completed",
                      "GiftCardPaymentCompletedPage",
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
                        transaction_type: "voucher",
                        fb_currency: this.currency || "USD",
                        _valueToSum: Number(this.total) || 0,
                      },
                    ));
                }
                showPaymentCompletedAnimation() {
                  const t = this;
                  this.paymentCompletedAnimation ||
                    setTimeout(() => {
                      t.paymentCompletedAnimation = lottie.loadAnimation({
                        container: document.getElementById(
                          "gift-card-completed-animation",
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
                      l({
                        particleCount: 60,
                        spread: 55,
                        origin: { y: 0.65 },
                        colors: ["#6466E9", "#ffd700", "#ffffff", "#2dd36f"],
                        disableForReducedMotion: !0,
                      });
                    }, 600));
                }
                revealNextSteps() {
                  setTimeout(() => {
                    this.showNextSteps = !0;
                  }, 400);
                }
                get hintText() {
                  var t;
                  return (
                    (null === (t = this.deliveryInfo) || void 0 === t
                      ? void 0
                      : t.completed_hint) || ""
                  );
                }
                get cardColor() {
                  if (
                    this.brandColor &&
                    /^#?[0-9A-Fa-f]{3,8}$/.test(this.brandColor.trim())
                  ) {
                    const t = this.brandColor.trim();
                    return t.startsWith("#") ? t : `#${t}`;
                  }
                  return "#6466E9";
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
                  const n = t.split(/\s+/)[0];
                  return n.charAt(0).toUpperCase() + n.slice(1).toLowerCase();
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
                goToHistory() {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    yield this.navCtrl.navigateRoot("/gift-card-history", {
                      queryParams: { from: "payment_completed" },
                    });
                  });
                }
              }
              return (
                (t.ɵfac = function (n) {
                  return new (n || t)(
                    g.Y36(c.gz),
                    g.Y36(a.SH),
                    g.Y36(p.F),
                    g.Y36(d.K),
                    g.Y36(u.y),
                    g.Y36(r.sK),
                    g.Y36(a.t4),
                    g.Y36(f.M),
                  );
                }),
                (t.ɵcmp = g.Xpm({
                  type: t,
                  selectors: [["app-gift-card-payment-completed"]],
                  viewQuery: function (t, n) {
                    if ((1 & t && g.Gf(a.W2, 5), 2 & t)) {
                      let t;
                      g.iGM((t = g.CRH())) && (n.ionContent = t.first);
                    }
                  },
                  decls: 37,
                  vars: 28,
                  consts: [
                    ["fullscreen", "true", 1, "gcc-content", 3, "scrollY"],
                    [
                      "menu",
                      "main-content",
                      "auto-hide",
                      "false",
                      1,
                      "floating-menu-btn",
                    ],
                    ["src", "assets/imgs/menu_outline.svg"],
                    [1, "gcc-wrap"],
                    [1, "gcc-hero"],
                    [1, "gcc-anim-wrap"],
                    ["id", "gift-card-completed-animation"],
                    [1, "gcc-title"],
                    [1, "gcc-amount"],
                    ["class", "gcc-confirmation", 4, "ngIf"],
                    [1, "gcc-card"],
                    [1, "gcc-card-brand"],
                    [1, "gcc-brand-logo"],
                    [3, "src", 4, "ngIf"],
                    [1, "gcc-brand-info"],
                    [1, "gcc-brand-name"],
                    ["class", "gcc-brand-country", 4, "ngIf"],
                    [1, "gcc-brand-value"],
                    [1, "gcc-total-row"],
                    [1, "gcc-total-label"],
                    [1, "gcc-total-amount"],
                    ["class", "gcc-reveal", 4, "ngIf"],
                    [1, "gcc-footer"],
                    [1, "actions-container"],
                    [1, "custom-btn", "custom-blue-btn", 3, "click"],
                    [1, "gcc-confirmation"],
                    [3, "src"],
                    [1, "gcc-brand-country"],
                    [1, "gcc-reveal"],
                    [1, "gcc-reveal-divider"],
                    [1, "gcc-hint"],
                    ["name", "bulb-outline"],
                  ],
                  template: function (t, n) {
                    (1 & t &&
                      (g.TgZ(0, "ion-content", 0),
                      g.TgZ(1, "ion-menu-button", 1),
                      g._UZ(2, "ion-icon", 2),
                      g.qZA(),
                      g.TgZ(3, "div", 3),
                      g.TgZ(4, "div", 4),
                      g.TgZ(5, "div", 5),
                      g._UZ(6, "div", 6),
                      g.qZA(),
                      g.TgZ(7, "h1", 7),
                      g._uU(8),
                      g.ALo(9, "translate"),
                      g.qZA(),
                      g.TgZ(10, "p", 8),
                      g._uU(11),
                      g.ALo(12, "translate"),
                      g.ALo(13, "translate"),
                      g.qZA(),
                      g.YNc(14, m, 5, 4, "p", 9),
                      g.qZA(),
                      g.TgZ(15, "div", 10),
                      g.TgZ(16, "div", 11),
                      g.TgZ(17, "div", 12),
                      g.YNc(18, h, 1, 1, "ion-img", 13),
                      g.qZA(),
                      g.TgZ(19, "div", 14),
                      g.TgZ(20, "span", 15),
                      g._uU(21),
                      g.qZA(),
                      g.YNc(22, x, 2, 1, "span", 16),
                      g.TgZ(23, "span", 17),
                      g._uU(24),
                      g.qZA(),
                      g.qZA(),
                      g.qZA(),
                      g.TgZ(25, "div", 18),
                      g.TgZ(26, "span", 19),
                      g._uU(27),
                      g.ALo(28, "translate"),
                      g.qZA(),
                      g.TgZ(29, "span", 20),
                      g._uU(30),
                      g.qZA(),
                      g.qZA(),
                      g.YNc(31, _, 6, 1, "div", 21),
                      g.qZA(),
                      g.qZA(),
                      g.qZA(),
                      g.TgZ(32, "ion-footer", 22),
                      g.TgZ(33, "div", 23),
                      g.TgZ(34, "ion-button", 24),
                      g.NdJ("click", function () {
                        return n.goToHistory();
                      }),
                      g._uU(35),
                      g.ALo(36, "translate"),
                      g.qZA(),
                      g.qZA(),
                      g.qZA()),
                      2 & t &&
                        (g.Q6J("scrollY", !0),
                        g.xp6(8),
                        g.Oqu(
                          g.xi3(9, 12, n.titleKey, g.VKq(24, y, n.firstName)),
                        ),
                        g.xp6(3),
                        g.hij(
                          " ",
                          n.brandName
                            ? g.xi3(
                                12,
                                15,
                                "payment_completed_page.egift_sent",
                                g.VKq(26, b, n.brandName),
                              )
                            : g.lcZ(
                                13,
                                18,
                                "payment_completed_page.egift_sent_generic",
                              ),
                          " ",
                        ),
                        g.xp6(3),
                        g.Q6J(
                          "ngIf",
                          null == n.userProfile ? null : n.userProfile.email,
                        ),
                        g.xp6(4),
                        g.Q6J("ngIf", n.brandLogo),
                        g.xp6(3),
                        g.Oqu(n.brandName || "eGift"),
                        g.xp6(1),
                        g.Q6J("ngIf", n.countryName),
                        g.xp6(2),
                        g.Oqu(n.displayValue || n.formattedAmount),
                        g.xp6(3),
                        g.Oqu(
                          g.lcZ(28, 20, "payment_completed_page.total_paid"),
                        ),
                        g.xp6(3),
                        g.Oqu(n.formattedAmount),
                        g.xp6(1),
                        g.Q6J("ngIf", n.showNextSteps && n.hintText),
                        g.xp6(4),
                        g.hij(
                          " ",
                          g.lcZ(
                            36,
                            22,
                            "payment_completed_page.go_to_my_egifts",
                          ),
                          " \u2192 ",
                        )));
                  },
                  directives: [a.W2, a.fG, a.gu, o.O5, a.fr, a.YG, a.Xz],
                  pipes: [r.X$],
                  styles: [
                    '@charset "UTF-8";.gcc-content[_ngcontent-%COMP%]{--background: #FAFAFC}.gcc-wrap[_ngcontent-%COMP%]{flex:1;min-height:100%;padding:calc(env(safe-area-inset-top) + 12px) 20px 20px;display:flex;flex-direction:column;justify-content:center;grid-gap:20px;gap:20px}.gcc-hero[_ngcontent-%COMP%]{text-align:center;padding-top:12px}.gcc-anim-wrap[_ngcontent-%COMP%]{width:110px;height:110px;margin:0 auto 8px}.gcc-title[_ngcontent-%COMP%]{font-size:24px;font-weight:800;color:var(--ion-color-primary);margin:0 0 6px;letter-spacing:-.3px}.gcc-amount[_ngcontent-%COMP%]{font-size:18px;font-weight:700;color:var(--ion-color-dark);margin:0 0 6px;letter-spacing:-.2px}.gcc-confirmation[_ngcontent-%COMP%]{font-size:13px;color:var(--ion-color-gray-alt);margin:0}.gcc-confirmation[_ngcontent-%COMP%]   strong[_ngcontent-%COMP%]{color:var(--ion-color-dark);font-weight:600}.gcc-card[_ngcontent-%COMP%]{background:#ffffff;border-radius:16px;border:1px solid #E9ECF4;box-shadow:0 1px 6px #0000000d;padding:16px;display:flex;flex-direction:column;grid-gap:14px;gap:14px}.gcc-card-brand[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:14px;gap:14px}.gcc-brand-logo[_ngcontent-%COMP%]{flex:0 0 56px;width:56px;height:56px;border-radius:12px;border:1px solid #E9ECF4;display:flex;align-items:center;justify-content:center;overflow:hidden;padding:6px;box-sizing:border-box}.gcc-brand-logo[_ngcontent-%COMP%]   ion-img[_ngcontent-%COMP%]{width:100%;height:100%;-o-object-fit:contain;object-fit:contain}.gcc-brand-info[_ngcontent-%COMP%]{flex:1;display:flex;flex-direction:column;grid-gap:2px;gap:2px;min-width:0}.gcc-brand-name[_ngcontent-%COMP%]{font-size:16px;font-weight:700;color:#1d1f28;white-space:nowrap;overflow:hidden;text-overflow:ellipsis}.gcc-brand-country[_ngcontent-%COMP%]{font-size:12px;color:var(--ion-color-gray-alt)}.gcc-brand-value[_ngcontent-%COMP%]{font-size:14px;font-weight:700;color:var(--ion-color-primary)}.gcc-total-row[_ngcontent-%COMP%]{display:flex;justify-content:space-between;align-items:baseline;grid-gap:12px;gap:12px;padding:12px 0;margin-top:12px;border-top:1px solid #E9ECF4}.gcc-total-label[_ngcontent-%COMP%]{font-size:13px;font-weight:600;color:var(--ion-color-darkgray-alt);text-transform:uppercase;letter-spacing:.04em}.gcc-total-amount[_ngcontent-%COMP%]{font-size:16px;font-weight:800;color:var(--ion-color-primary);letter-spacing:-.01em}.gcc-reveal[_ngcontent-%COMP%]{animation:gccSlideUp .45s cubic-bezier(.22,1,.36,1) both}@keyframes gccSlideUp{0%{opacity:0;transform:translateY(8px)}to{opacity:1;transform:translateY(0)}}.gcc-reveal-divider[_ngcontent-%COMP%]{height:1px;background:#E9ECF4;margin-bottom:12px}.gcc-hint[_ngcontent-%COMP%]{display:flex;align-items:flex-start;grid-gap:8px;gap:8px;font-size:13px;line-height:1.5;color:var(--ion-color-darkgray-alt);margin:0}.gcc-hint[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:var(--ion-color-primary);flex-shrink:0;margin-top:1px}.gcc-hint[_ngcontent-%COMP%]   span[_ngcontent-%COMP%]{flex:1}.gcc-footer[_ngcontent-%COMP%]{background:transparent;--background: transparent;padding:16px}.gcc-footer[_ngcontent-%COMP%]   .actions-container[_ngcontent-%COMP%]{display:flex;flex-direction:column;width:100%;align-items:center;grid-gap:8px;gap:8px}.gcc-history-link[_ngcontent-%COMP%]{display:block;font-size:14px;font-weight:600;color:var(--ion-color-darkgray-alt);text-decoration:none;cursor:pointer;padding:4px;text-align:center}ion-content[_ngcontent-%COMP%]::part(scroll){min-height:100%;display:flex;flex-direction:column;padding-bottom:100px}',
                  ],
                })),
                t
              );
            })(),
          },
        ];
      let C = (() => {
          class t {}
          return (
            (t.ɵfac = function (n) {
              return new (n || t)();
            }),
            (t.ɵmod = g.oAB({ type: t })),
            (t.ɵinj = g.cJS({ imports: [[c.Bz.forChild(v)], c.Bz] })),
            t
          );
        })(),
        Z = (() => {
          class t {}
          return (
            (t.ɵfac = function (n) {
              return new (n || t)();
            }),
            (t.ɵmod = g.oAB({ type: t })),
            (t.ɵinj = g.cJS({ imports: [[o.ez, i.u5, r.aw, a.Pc, C]] })),
            t
          );
        })();
    },
  },
]);
