"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [8237, 7311, 6782],
  {
    46782: function (t, e, n) {
      n.d(e, {
        R: function () {
          return o;
        },
      });
      var i = n(85345);
      function o(t) {
        return (e) => e.lift(new a(t));
      }
      class a {
        constructor(t) {
          this.notifier = t;
        }
        call(t, e) {
          const n = new r(t),
            o = (0, i.ft)(this.notifier, new i.IY(n));
          return o && !n.seenValue ? (n.add(o), e.subscribe(n)) : n;
        }
      }
      class r extends i.Ds {
        constructor(t) {
          (super(t), (this.seenValue = !1));
        }
        notifyNext() {
          ((this.seenValue = !0), this.complete());
        }
        notifyComplete() {}
      }
    },
    18692: function (t, e, n) {
      n.d(e, {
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
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = c.oAB({ type: t })),
          (t.ɵinj = c.cJS({ imports: [[i.ez, o.u5, o.UX, a.aw, r.Pc, s.D]] })),
          t
        );
      })();
    },
    39449: function (t, e, n) {
      n.d(e, {
        S: function () {
          return p;
        },
      });
      var i = n(38583),
        o = n(3679),
        a = n(5469),
        r = n(94490),
        s = n(22522),
        c = n(57311),
        l = n(18692),
        d = n(88720);
      let p = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = d.oAB({ type: t })),
          (t.ɵinj = d.cJS({
            imports: [
              [i.ez, o.u5, o.UX, a.aw, r.Pc, s.D, c.AddCardModalModule, l.K],
            ],
          })),
          t
        );
      })();
    },
    57311: function (t, e, n) {
      (n.r(e),
        n.d(e, {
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
      const d = [{ path: "", component: c.l }];
      let p = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = l.oAB({ type: t })),
          (t.ɵinj = l.cJS({ imports: [[s.Bz.forChild(d)], s.Bz] })),
          t
        );
      })();
      var m = n(80680),
        g = n(93319),
        h = n(22522),
        u = n(18692);
      let _ = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = l.oAB({ type: t })),
          (t.ɵinj = l.cJS({
            imports: [[i.ez, o.u5, o.UX, a.aw, r.Pc, p, m.J7, g.UV, h.D, u.K]],
          })),
          t
        );
      })();
    },
    48237: function (t, e, n) {
      (n.r(e),
        n.d(e, {
          EsimPaymentPageModule: function () {
            return A;
          },
        }));
      var i = n(38583),
        o = n(3679),
        a = n(94490),
        r = n(34481),
        s = n(97582),
        c = n(29478),
        l = n(79765),
        d = n(46782),
        p = n(85650),
        m = n(50970),
        g = n(66071),
        h = n(88720),
        u = n(5469);
      function _(t, e) {
        if ((1 & t && h._UZ(0, "ion-icon", 15), 2 & t)) {
          const t = h.oxw();
          h.Q6J("src", t.buttonConfig.icon);
        }
      }
      let f = (() => {
        class t {
          constructor(t, e) {
            ((this.modalCtrl = t),
              (this.cdr = e),
              (this.esim_country_region = ""),
              (this.esim_data = ""),
              (this.esim_duration_days = ""),
              (this.displayTotal = ""),
              (this.esimCompatibility = null),
              (this.buttonConfig = null),
              (this.confirmed = !0));
          }
          toggleConfirm() {
            ((this.confirmed = !this.confirmed), this.cdr.markForCheck());
          }
          openCompatibilityHelp(t) {
            return (0, s.mG)(this, void 0, void 0, function* () {
              (t && t.stopPropagation(),
                yield (yield this.modalCtrl.create({
                  component: g.G,
                  componentProps: {
                    esimCompatibility: this.esimCompatibility || {},
                  },
                  cssClass: "add-card-sheet custom-transparent-modal",
                  backdropDismiss: !0,
                })).present());
            });
          }
          dismiss() {
            this.modalCtrl.dismiss({ confirmed: !1 });
          }
          confirmAndPay() {
            !this.confirmed || this.modalCtrl.dismiss({ confirmed: !0 });
          }
        }
        return (
          (t.ɵfac = function (e) {
            return new (e || t)(h.Y36(a.IN), h.Y36(h.sBO));
          }),
          (t.ɵcmp = h.Xpm({
            type: t,
            selectors: [["app-esim-compatibility-confirm-modal"]],
            inputs: {
              esim_country_region: "esim_country_region",
              esim_data: "esim_data",
              esim_duration_days: "esim_duration_days",
              displayTotal: "displayTotal",
              esimCompatibility: "esimCompatibility",
              buttonConfig: "buttonConfig",
            },
            decls: 24,
            vars: 22,
            consts: [
              ["fullscreen", ""],
              [1, "ecc-sheet", "modal-sheet-small"],
              ["aria-hidden", "true", 1, "sheet-handle"],
              ["type", "button", 1, "acf-close", 3, "click"],
              ["name", "close-outline"],
              [1, "acf-header"],
              [1, "modal-title"],
              [1, "acf-scroll"],
              [1, "acf-body"],
              [1, "ecc-description"],
              [1, "ecc-help-link", 3, "click"],
              ["name", "phone-portrait-outline", "aria-hidden", "true"],
              [1, "ecc-footer"],
              [
                "expand",
                "block",
                1,
                "rr-btn",
                "rr-btn--primary",
                "rr-btn--dynamic",
                3,
                "disabled",
                "click",
              ],
              ["slot", "start", "class", "btn-pay-logo", 3, "src", 4, "ngIf"],
              ["slot", "start", 1, "btn-pay-logo", 3, "src"],
            ],
            template: function (t, e) {
              (1 & t &&
                (h.TgZ(0, "ion-content", 0),
                h.TgZ(1, "div", 1),
                h._UZ(2, "div", 2),
                h.TgZ(3, "button", 3),
                h.NdJ("click", function () {
                  return e.dismiss();
                }),
                h._UZ(4, "ion-icon", 4),
                h.qZA(),
                h.TgZ(5, "div", 5),
                h.TgZ(6, "h1", 6),
                h._uU(7),
                h.ALo(8, "translate"),
                h.qZA(),
                h.qZA(),
                h.TgZ(9, "div", 7),
                h.TgZ(10, "div", 8),
                h.TgZ(11, "p", 9),
                h._uU(12),
                h.ALo(13, "translate"),
                h.qZA(),
                h.TgZ(14, "a", 10),
                h.NdJ("click", function (t) {
                  return e.openCompatibilityHelp(t);
                }),
                h._UZ(15, "ion-icon", 11),
                h.TgZ(16, "span"),
                h._uU(17),
                h.ALo(18, "translate"),
                h.qZA(),
                h.qZA(),
                h.qZA(),
                h.qZA(),
                h.qZA(),
                h.qZA(),
                h.TgZ(19, "ion-footer", 12),
                h.TgZ(20, "ion-button", 13),
                h.NdJ("click", function () {
                  return e.confirmAndPay();
                }),
                h.YNc(21, _, 1, 1, "ion-icon", 14),
                h._uU(22),
                h.ALo(23, "translate"),
                h.qZA(),
                h.qZA()),
                2 & t &&
                  (h.xp6(7),
                  h.Oqu(h.lcZ(8, 14, "esim_compat_confirm_modal.title")),
                  h.xp6(5),
                  h.Oqu(h.lcZ(13, 16, "esim_compat_confirm_modal.description")),
                  h.xp6(5),
                  h.Oqu(
                    h.lcZ(18, 18, "esim_compat_confirm_modal.how_to_check"),
                  ),
                  h.xp6(3),
                  h.Udp(
                    "--background",
                    null == e.buttonConfig ? null : e.buttonConfig.background,
                  )(
                    "--color",
                    null == e.buttonConfig ? null : e.buttonConfig.color,
                  )(
                    "--dynamic-shadow",
                    null == e.buttonConfig ? null : e.buttonConfig.shadow,
                  )(
                    "--dynamic-before-display",
                    null == e.buttonConfig
                      ? null
                      : e.buttonConfig.beforeDisplay,
                  ),
                  h.Q6J("disabled", !e.confirmed),
                  h.xp6(1),
                  h.Q6J(
                    "ngIf",
                    null == e.buttonConfig ? null : e.buttonConfig.icon,
                  ),
                  h.xp6(1),
                  h.hij(
                    " ",
                    h.lcZ(23, 20, "esim_compat_confirm_modal.confirm_and_pay"),
                    " ",
                  )));
            },
            directives: [a.W2, a.gu, a.fr, a.YG, i.O5],
            pipes: [u.X$],
            styles: [
              '@charset "UTF-8";.modal-sheet-small[_ngcontent-%COMP%], .ecc-sheet[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-small);height:var(--modal-height-small)}.modal-sheet-small[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .ecc-sheet[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .ecc-sheet[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .ecc-sheet[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%], .ecc-sheet[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-small[_ngcontent-%COMP%], .ecc-sheet[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-medium[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-medium);height:var(--modal-height-medium)}.modal-sheet-medium[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-medium[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-large[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-large);height:var(--modal-height-large)}.modal-sheet-large[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-large[_ngcontent-%COMP%]{padding:10px 18px 0}}.sheet-handle[_ngcontent-%COMP%]{width:44px;height:5px;border-radius:9999px;background:#e3e6ef;margin:4px auto 12px;flex-shrink:0;z-index:3}.acf-close[_ngcontent-%COMP%]{position:absolute;right:12px;top:12px;width:30px;height:30px;border-radius:999px;border:0;background:#f3f4f8;box-shadow:0 2px 6px #0f1f440f;display:grid;place-items:center;z-index:4}.acf-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#5e6d8d}.acf-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:2px 2px 0;flex-shrink:0;margin-bottom:.8em}.acf-header[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#6a6cec;background:#f5f6ff;border-radius:10px;padding:6px}.acf-header[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{margin:0;font-size:16px;font-weight:700;color:#1d1f28}.custom-toolbar-searchbar[_ngcontent-%COMP%]{padding-left:0!important;padding-right:0!important}ion-content[_ngcontent-%COMP%]{--background: transparent;position:relative}.ecc-sheet[_ngcontent-%COMP%]{min-height:auto;height:auto}.acf-close[_ngcontent-%COMP%]{z-index:10}.acf-header[_ngcontent-%COMP%]{margin-bottom:12px;padding-right:40px}.modal-title[_ngcontent-%COMP%]{padding-right:0;font-size:14px;font-weight:700;color:#1a1a1a;margin:0}.acf-body[_ngcontent-%COMP%]{padding:0 2px;display:flex;flex-direction:column;grid-gap:12px;gap:12px}.ecc-description[_ngcontent-%COMP%]{font-size:12px;color:#4b5563;line-height:1.4;margin:0}.ecc-help-link[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:6px;gap:6px;color:#4338ca;font-size:12px;font-weight:600;cursor:pointer;text-decoration:none;margin-bottom:5px}.ecc-help-link[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:16px}.ecc-help-link[_ngcontent-%COMP%]:hover{text-decoration:underline}.ecc-footer[_ngcontent-%COMP%]{background:#ffffff!important;--background: #ffffff !important;padding:10px 16px calc(14px + env(safe-area-inset-bottom))}.ecc-footer[_ngcontent-%COMP%]   ion-button[_ngcontent-%COMP%]{margin:0}',
            ],
            changeDetection: 0,
          })),
          t
        );
      })();
      var y = n(51863),
        C = n(48129),
        b = n(88270),
        P = n(71276);
      function x(t, e) {
        if (1 & t) {
          const t = h.EpF();
          (h.TgZ(0, "payment-gateway", 28),
            h.NdJ("onPaymentGatewaySelected", function (e) {
              return (h.CHM(t), h.oxw().onPaymentGatewaySelected(e));
            })("onPaymentGatewayGoToSummary", function () {
              return (h.CHM(t), h.oxw().returnToSummary());
            })("addCardModeChange", function (e) {
              return (h.CHM(t), h.oxw().onAddCardModeChange(e));
            }),
            h.qZA());
        }
        if (2 & t) {
          const t = h.oxw();
          h.Q6J("totalPay", t.totalPay)("currency", t.currency)(
            "currencySymbol",
            t.currency_symbol,
          )("content", t.content)("procedence", t.procedence)(
            "compactMode",
            !0,
          );
        }
      }
      function v(t, e) {
        if ((1 & t && h._UZ(0, "ion-icon", 34), 2 & t)) {
          const t = h.oxw(2);
          h.Q6J("src", t.buttonConfig.icon);
        }
      }
      function M(t, e) {
        if (1 & t) {
          const t = h.EpF();
          (h.TgZ(0, "ion-footer", 29),
            h.TgZ(1, "div", 30),
            h.TgZ(2, "ion-button", 31),
            h.NdJ("click", function () {
              return (h.CHM(t), h.oxw().onClickToPay());
            }),
            h.YNc(3, v, 1, 1, "ion-icon", 32),
            h._uU(4),
            h.ALo(5, "translate"),
            h.qZA(),
            h._UZ(6, "span", 33),
            h.qZA(),
            h.qZA());
        }
        if (2 & t) {
          const t = h.oxw();
          (h.xp6(1),
            h.ekj(
              "rr-btn-shine-wrap--muted",
              t.isPaymentDisabled() || t.isProcessingPayment,
            ),
            h.xp6(1),
            h.Udp(
              "--background",
              null == t.buttonConfig ? null : t.buttonConfig.background,
            )("--color", null == t.buttonConfig ? null : t.buttonConfig.color)(
              "--dynamic-shadow",
              null == t.buttonConfig ? null : t.buttonConfig.shadow,
            )(
              "--dynamic-before-display",
              null == t.buttonConfig ? null : t.buttonConfig.beforeDisplay,
            ),
            h.Q6J("disabled", t.isPaymentDisabled()),
            h.xp6(1),
            h.Q6J("ngIf", null == t.buttonConfig ? null : t.buttonConfig.icon),
            h.xp6(1),
            h.hij(
              " ",
              h.lcZ(5, 13, "esim_payment_page.complete_payment_button"),
              " ",
            ));
        }
      }
      const O = function (t) {
          return { "header-bg": t };
        },
        S = [
          {
            path: "",
            component: (() => {
              class t {
                constructor(t, e, n, i, o, a, r, s, c) {
                  ((this.navCtrl = t),
                    (this.modalCtrl = e),
                    (this.route = n),
                    (this.platform = i),
                    (this._paymentService = o),
                    (this._analyticsService = a),
                    (this._utilsService = r),
                    (this._translate = s),
                    (this._topupService = c),
                    (this.destroy$ = new l.xQ()),
                    (this.viewLeave$ = new l.xQ()),
                    (this.scrollHeader = !1),
                    (this.isAddCardOpen = !1),
                    (this.isProcessingPayment = !1),
                    (this.purchaseCompleted = !1),
                    (this.eSIMDataLabel = ""),
                    (this.esim_country_region = ""),
                    (this.esim_data = ""),
                    (this.esim_duration_days = ""),
                    (this.esim_price = 0),
                    (this.esim_offerId = ""),
                    (this.esim_provider = ""),
                    (this.procedence = "esim"),
                    (this.newCardProvider = "CONVERGE"),
                    (this.cardProvider = null),
                    (this.cardSelectedId = null),
                    (this.cardSelectedBrand = null),
                    (this.cardData3dsLookup = null),
                    (this.cardData3dsCompleted = null),
                    (this.walletPayResult = null),
                    (this.buttonConfig = null),
                    (this.currency = ""),
                    (this.currency_symbol = ""),
                    (this.totalPay = 0),
                    (this.displayTotal = ""),
                    (this.deviceCompatibilityConfirmed = !1),
                    (this.esimCompatibility = null),
                    (this.onBackButtonEvent = null),
                    (this.onCardVerificationSuccess = null),
                    (this.onCardVerification3dsSuccess = null));
                }
                ngOnInit() {
                  ((this.eSIMDataLabel =
                    this.route.snapshot.queryParamMap.get("label") || ""),
                    (this.esim_country_region =
                      this.route.snapshot.queryParamMap.get(
                        "esim_country_region",
                      )),
                    (this.esim_data =
                      this.route.snapshot.queryParamMap.get("esim_data")),
                    (this.esim_duration_days =
                      this.route.snapshot.queryParamMap.get(
                        "esim_duration_days",
                      )),
                    (this.esim_price =
                      Number(
                        this.route.snapshot.queryParamMap.get("esim_price"),
                      ) || 0),
                    (this.esim_offerId =
                      this.route.snapshot.queryParamMap.get("esim_offerId")),
                    (this.esim_provider =
                      this.route.snapshot.queryParamMap.get("esim_provider")),
                    (this.currency = String(
                      this.route.snapshot.queryParamMap.get("esim_currency") ||
                        "USD",
                    ).toUpperCase()));
                  const t = String(
                    this.route.snapshot.queryParamMap.get(
                      "esim_currency_symbol",
                    ) || "",
                  ).trim();
                  ((this.currency_symbol =
                    t || this.getCurrencySymbol(this.currency)),
                    this.updateTotalPay(),
                    this.fetchCompatibilityConfig());
                }
                fetchCompatibilityConfig() {
                  this._utilsService
                    .getConfig()
                    .pipe((0, d.R)(this.viewLeave$))
                    .subscribe({
                      next: (t) => {
                        t &&
                          t.esimCompatibility &&
                          (this.esimCompatibility = t.esimCompatibility);
                      },
                      error: () => {},
                    });
                }
                toggleCompatibilityConfirm() {
                  this.deviceCompatibilityConfirmed =
                    !this.deviceCompatibilityConfirmed;
                }
                openCompatibilityModal(t) {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    (t && t.stopPropagation(),
                      yield (yield this.modalCtrl.create({
                        component: g.G,
                        componentProps: {
                          esimCompatibility: this.esimCompatibility || {},
                        },
                        cssClass: "add-card-sheet custom-transparent-modal",
                        backdropDismiss: !0,
                      })).present());
                  });
                }
                getCurrencySymbol(t) {
                  try {
                    return (
                      new Intl.NumberFormat("en", {
                        style: "currency",
                        currency: t,
                      })
                        .format(0)
                        .replace(/[\d\s.,]/g, "") || "$"
                    );
                  } catch (e) {
                    return "$";
                  }
                }
                ionViewWillEnter() {
                  (this.platform.ready().then(() => {
                    this.onBackButtonEvent =
                      this.platform.backButton.subscribeWithPriority(1, () => {
                        this.goBack();
                      });
                  }),
                    this._analyticsService.trackCustomerIoEvent(
                      "cart_payment_started",
                      {
                        product_type: "esim",
                        country: this.esim_country_region,
                        amount: this.esim_price,
                        data: this.esim_data,
                        duration_days: this.esim_duration_days,
                      },
                    ),
                    (this.onCardVerificationSuccess =
                      this._paymentService.onCardVerificationSuccess
                        .pipe((0, d.R)(this.destroy$))
                        .subscribe((t) =>
                          (0, s.mG)(this, void 0, void 0, function* () {
                            yield this.processPayment();
                          }),
                        )),
                    (this.onCardVerification3dsSuccess =
                      this._paymentService.onCardVerification3dsSuccess
                        .pipe((0, d.R)(this.destroy$))
                        .subscribe((t) => {
                          t &&
                          void 0 !== t.challengeCancel &&
                          !1 !== t.challengeCancel &&
                          "Y" !== t.transStatus
                            ? (this._utilsService.dismissLoading(),
                              this._utilsService.showErrorAlert(
                                this._utilsService.messages
                                  .CANCELLED_3DS_CHALLENGE,
                                this._translate.instant(
                                  "gift_card_payment_page.payment_declined",
                                ),
                              ))
                            : ((this.cardData3dsCompleted = t),
                              this.processPayment());
                        })));
                }
                ionViewDidEnter() {
                  (this._analyticsService.setFirebaseScreenName(
                    "esim_payment",
                    "EsimPaymentPage",
                  ),
                    this._analyticsService.logFirebaseEvent(
                      this._analyticsService.CUSTOM_EVENTS
                        .RR_PAGE_VIEW_ESIM_PAYMENT,
                    ));
                }
                ngOnDestroy() {
                  (this.destroy$.next(),
                    this.destroy$.complete(),
                    this.viewLeave$.next(),
                    this.viewLeave$.complete(),
                    this.onBackButtonEvent &&
                      this.onBackButtonEvent.unsubscribe(),
                    this.onCardVerificationSuccess &&
                      this.onCardVerificationSuccess.unsubscribe(),
                    this.onCardVerification3dsSuccess &&
                      this.onCardVerification3dsSuccess.unsubscribe());
                }
                goBack() {
                  this.returnToSummary();
                }
                onPaymentGatewaySelected(t) {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    null != t
                      ? ((this.cardProvider = t.provider),
                        (this.cardData3dsLookup = t.cardData3dsLookup),
                        (this.cardSelectedId = t.card_id),
                        (this.cardSelectedBrand = t.card_brand),
                        (this.buttonConfig = t.buttonConfig),
                        (this.walletPayResult = t.walletPayResult),
                        (this.cardData3dsCompleted = null),
                        "clickToPay" == t.action &&
                          (yield this.processPayment()))
                      : ((this.cardProvider = null),
                        (this.cardData3dsLookup = null),
                        (this.cardSelectedId = null),
                        (this.cardSelectedBrand = null),
                        (this.cardData3dsCompleted = null),
                        (this.walletPayResult = null),
                        (this.buttonConfig = null));
                  });
                }
                onClickToPay() {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    this.isProcessingPayment ||
                      !(yield this.openConfirmSheet()) ||
                      ((this.deviceCompatibilityConfirmed = !0),
                      yield this.PaymentGatewayComponentChild.clickToPay());
                  });
                }
                openConfirmSheet() {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    const t = yield this.modalCtrl.create({
                      component: f,
                      componentProps: {
                        esim_country_region: this.esim_country_region,
                        esim_data: this.esim_data,
                        esim_duration_days: this.esim_duration_days,
                        displayTotal: this.displayTotal,
                        esimCompatibility: this.esimCompatibility || {},
                        buttonConfig: this.buttonConfig,
                      },
                      cssClass: "add-card-sheet custom-transparent-modal",
                      backdropDismiss: !0,
                    });
                    yield t.present();
                    const { data: e } = yield t.onDidDismiss();
                    return !(!e || !e.confirmed);
                  });
                }
                returnToSummary() {
                  (console.log("* return-to-summary *"),
                    this.navCtrl.navigateBack("/esim-plans", {
                      queryParams: {},
                      replaceUrl: !0,
                      state: {},
                    }));
                }
                logBeginCheckoutEvent() {
                  (this._analyticsService.logFirebaseEvent(
                    this._analyticsService.FIREBASE_EVENTS.BEGIN_CHECKOUT,
                    {
                      currency: this.currency,
                      value: this.getTotalPay(),
                      items: [
                        {
                          item_id: this.esim_offerId,
                          item_name: "eSIM " + this.esim_country_region,
                          item_category: "eSIM",
                          price: this.esim_price,
                          quantity: 1,
                        },
                      ],
                    },
                  ),
                    this._analyticsService.logFacebookEvent(
                      this._analyticsService.FACEBOOK_EVENTS.INITIATED_CHECKOUT,
                      {
                        _valueToSum: this.esim_price || 0,
                        fb_content_type: "eSIM",
                        fb_content_id: this.esim_offerId,
                        fb_currency: this.currency,
                        destination: this.esim_country_region,
                      },
                    ));
                }
                resolvePaymentType() {
                  return this.walletPayResult
                    ? this.platform.is("ios")
                      ? "apple_pay"
                      : "google_pay"
                    : this.cardProvider === m.y.cardProviders.PAYPAL
                      ? "paypal"
                      : "card";
                }
                logAddPaymentInfoEvent() {
                  const t = this.resolvePaymentType();
                  (this._analyticsService.logFirebaseEvent("add_payment_info", {
                    currency: this.currency,
                    value: this.getTotalPay(),
                    payment_type: t,
                    items: [
                      {
                        item_id: this.esim_offerId,
                        item_name: "eSIM " + this.esim_country_region,
                        item_category: "eSIM",
                        price: this.esim_price,
                        quantity: 1,
                      },
                    ],
                  }),
                    this._analyticsService.logFacebookEvent(
                      this._analyticsService.FACEBOOK_EVENTS.ADD_PAYMENT_INFO,
                      {
                        _valueToSum: this.esim_price || 0,
                        fb_content_type: "eSIM",
                        fb_content_id: this.esim_offerId,
                        fb_currency: this.currency,
                        payment_type: t,
                        destination: this.esim_country_region,
                      },
                    ));
                }
                getTotalPay() {
                  return this.esim_price;
                }
                getDisplayTotal() {
                  const t = this.currency || "USD";
                  return `${this.currency_symbol || this.getCurrencySymbol(t)}${new Intl.NumberFormat("en-US", { minimumFractionDigits: 2, maximumFractionDigits: 2 }).format(this.getTotalPay() || 0)} ${t}`;
                }
                updateTotalPay() {
                  ((this.totalPay = this.getTotalPay()),
                    (this.displayTotal = this.getDisplayTotal()));
                }
                processPayment() {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    if (this.isProcessingPayment) return;
                    const t = this;
                    ((this.isProcessingPayment = !0),
                      this.logBeginCheckoutEvent(),
                      this.logAddPaymentInfoEvent());
                    const e = this.cardSelectedId;
                    if (!e)
                      return (
                        (this.isProcessingPayment = !1),
                        this._utilsService.dismissLoading(),
                        void (yield this._utilsService.showErrorAlert(
                          this._translate.instant(
                            "cell_topup_page.payment_err_1",
                          ),
                          this._translate.instant(
                            "cell_topup_page.payment_err_2",
                          ),
                        ))
                      );
                    const n = yield this._utilsService.showPaymentLoading([
                      this._translate.instant("cell_topup_page.payment_step_1"),
                      this._translate.instant("cell_topup_page.payment_step_2"),
                      this._translate.instant("cell_topup_page.payment_step_3"),
                    ]);
                    let i = {
                      cardProvider: this.cardProvider,
                      cardData3dsCompleted: null,
                      cardData3dsLookup: null,
                      type: "esim",
                      paymentData: {
                        cardProvider: this.cardProvider,
                        cardId: e,
                        walletPayResult: this.walletPayResult,
                        source: "APP",
                        platform: this.platform.is("ios")
                          ? "ios"
                          : this.platform.is("android")
                            ? "android"
                            : null,
                      },
                      topupData: [],
                    };
                    if (
                      this.cardData3dsCompleted &&
                      !this.cardData3dsCompleted.error
                    )
                      ((i.cardData3dsCompleted = this.cardData3dsCompleted),
                        (i.cardData3dsCompleted.lookupFullResponse =
                          this.cardData3dsLookup.lookupData),
                        (i.cardData3dsCompleted.browserInfo =
                          this.cardData3dsLookup.browserInfo));
                    else if (
                      this.cardData3dsLookup &&
                      !this.cardData3dsCompleted
                    )
                      try {
                        i.cardData3dsLookup = {
                          threeDSServerTransID:
                            t.cardData3dsLookup.lookupData.threeDSServerTransID,
                          token3ds: t.cardData3dsLookup.tokenData.token_3ds,
                          browserInfo: t.cardData3dsLookup.browserInfo,
                          version3ds: t.cardData3dsLookup.lookupData.version3ds,
                          lookupFullResponse: this.cardData3dsLookup.lookupData,
                        };
                      } catch (o) {
                        i.cardData3dsLookup = null;
                      }
                    i.topupData.push({
                      offerId: this.esim_offerId,
                      provider: this.esim_provider,
                    });
                    try {
                      const e = yield this._topupService.topup(i).toPromise();
                      switch (
                        ("PAYMENT_COMPLETED" !== e.action &&
                          (n(), this._utilsService.dismissLoading()),
                        e.action)
                      ) {
                        case "DUPLICATED_TOPUP":
                          this.isProcessingPayment = !1;
                          break;
                        case "PAYMENT_COMPLETED":
                          (n(),
                            this._utilsService.dismissLoading(),
                            this.logPurchaseEvent({
                              order_id: e.order_id,
                              is_first_esim_order: e.is_first_esim_order,
                            }),
                            this._analyticsService.trackCustomerIoEvent(
                              "payment_completed",
                              {
                                product_type: "esim",
                                order_id: e.order_id,
                                total: this.esim_price,
                                country: this.esim_country_region,
                              },
                            ),
                            yield t.goToPaymentCompleted(
                              e.order_id,
                              e.is_first_esim_order,
                            ));
                          break;
                        default:
                          yield this._paymentService.handleCommonPaymentAction({
                            response: e,
                            modalCtrl: this.modalCtrl,
                            cardData3dsLookup: t.cardData3dsLookup,
                            declinedTitle: this._translate.instant(
                              "cell_topup_page.payment_declined",
                            ),
                            translate: this._translate,
                            setIsProcessing: (t) =>
                              (this.isProcessingPayment = t),
                            onCardDeclined: (t) =>
                              this._analyticsService.logFirebaseEvent(
                                this._analyticsService.CUSTOM_EVENTS
                                  .RR_ESIM_PAYMENT_DECLINED,
                                {
                                  error_code:
                                    (null == t ? void 0 : t.error_code) || "",
                                  error_reason:
                                    (null == t ? void 0 : t.error_reason) || "",
                                },
                              ),
                            onCardBlocked: () => {
                              ((this.cardSelectedId = null),
                                (this.cardSelectedBrand = null),
                                (this.cardData3dsLookup = null),
                                (this.cardData3dsCompleted = null),
                                this.PaymentGatewayComponentChild &&
                                  "function" ==
                                    typeof this.PaymentGatewayComponentChild
                                      .loadCards &&
                                  this.PaymentGatewayComponentChild.loadCards(
                                    !1,
                                  ));
                            },
                          });
                      }
                    } catch (o) {
                      (n(),
                        this._utilsService.dismissLoading(),
                        yield this._utilsService.showErrorAlert(
                          this._utilsService.messages.GENERAL_ERROR,
                        ),
                        (this.isProcessingPayment = !1));
                    }
                  });
                }
                goToPaymentCompleted(t, e) {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    this.purchaseCompleted = !0;
                    const n = {
                      queryParams: {
                        orderId: t,
                        amount: this.esim_price,
                        currency: this.currency,
                        offerId: this.esim_offerId,
                        isFirstPurchase: e,
                      },
                    };
                    yield this.navCtrl.navigateForward(
                      "esim-payment-success",
                      n,
                    );
                  });
                }
                ionViewWillLeave() {
                  (this.viewLeave$.next(),
                    this.purchaseCompleted ||
                      (this._analyticsService.logFirebaseEvent(
                        this._analyticsService.CUSTOM_EVENTS
                          .RR_CHECKOUT_ABANDONED,
                        {
                          product_type: "eSIM",
                          currency: this.currency,
                          value: this.getTotalPay(),
                        },
                      ),
                      this._analyticsService.trackCustomerIoEvent(
                        "payment_abandoned",
                        {
                          product_type: "esim",
                          country: this.esim_country_region,
                          amount: this.esim_price,
                          data: this.esim_data,
                          duration_days: this.esim_duration_days,
                          total: this.getTotalPay(),
                        },
                      )));
                }
                logPurchaseEvent(t = {}) {
                  try {
                    let e = {
                      currency: this.currency,
                      value: this.getTotalPay(),
                      transaction_id: t.order_id,
                      items: [
                        {
                          item_id: this.esim_offerId,
                          item_name: "eSIM " + this.esim_country_region,
                          item_category: "eSIM",
                          price: this.esim_price,
                          quantity: 1,
                        },
                      ],
                    };
                    (this._analyticsService.logFirebaseEvent(
                      this._analyticsService.CUSTOM_EVENTS
                        .RR_ESIM_PAYMENT_COMPLETED,
                      e,
                    ),
                      this._analyticsService.logFirebaseEvent(
                        this._analyticsService.FIREBASE_EVENTS.PURCHASE,
                        Object.assign(
                          Object.assign({}, e),
                          this._analyticsService.getAttributionEventParams(),
                        ),
                      ),
                      this._analyticsService.logBranchPurchase({
                        revenue: this.getTotalPay(),
                        currency: this.currency,
                        transactionId: t.order_id,
                        affiliation: "esim",
                        contentIds: [this.esim_offerId],
                        description: "eSIM " + this.esim_country_region,
                      }));
                    let n = {
                      _valueToSum: this.esim_price,
                      fb_content_type: "eSIM",
                      fb_content_id: this.esim_offerId,
                      fb_currency: this.currency,
                      fb_revenue: this.esim_price,
                      transaction_id: t.order_id,
                    };
                    (this._analyticsService.logFacebookEvent(
                      this._analyticsService.FACEBOOK_EVENTS.PURCHASE,
                      n,
                    ),
                      t.is_first_esim_order &&
                        this._analyticsService.logFacebookEvent(
                          this._analyticsService.FACEBOOK_EVENTS.FIRST_PURCHASE,
                          n,
                        ));
                  } catch (e) {
                    console.log(e);
                  }
                }
                onAddCardModeChange(t) {
                  this.isAddCardOpen = t;
                }
                isPaymentDisabled() {
                  return this.isProcessingPayment || !this.cardSelectedId;
                }
                onScroll(t) {
                  this.scrollHeader = t.detail.scrollTop >= p.V;
                }
              }
              return (
                (t.ɵfac = function (e) {
                  return new (e || t)(
                    h.Y36(a.SH),
                    h.Y36(a.IN),
                    h.Y36(r.gz),
                    h.Y36(a.t4),
                    h.Y36(y.t),
                    h.Y36(C.y),
                    h.Y36(b.F),
                    h.Y36(u.sK),
                    h.Y36(P.F),
                  );
                }),
                (t.ɵcmp = h.Xpm({
                  type: t,
                  selectors: [["app-esim-payment"]],
                  viewQuery: function (t, e) {
                    if ((1 & t && (h.Gf(c.$, 5), h.Gf(a.W2, 5)), 2 & t)) {
                      let t;
                      (h.iGM((t = h.CRH())) &&
                        (e.PaymentGatewayComponentChild = t.first),
                        h.iGM((t = h.CRH())) && (e.content = t.first));
                    }
                  },
                  decls: 44,
                  vars: 33,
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
                    [2, "padding-right", "3em", "padding-left", "0px"],
                    [3, "scrollEvents", "ionScroll"],
                    ["role", "group", "aria-label", "eSIM Plan", 1, "os"],
                    [1, "section-title"],
                    [1, "os-card"],
                    [1, "os-total"],
                    [1, "os-total-label"],
                    [1, "os-total-amount"],
                    [1, "os-item"],
                    [1, "os-item-logo"],
                    [
                      "src",
                      "assets/imgs/circle_icon_esim.svg",
                      "aria-hidden",
                      "true",
                    ],
                    [1, "os-item-info"],
                    [1, "os-item-brand"],
                    [1, "os-item-value"],
                    [
                      "role",
                      "group",
                      "aria-label",
                      "eSIM compatibility confirmation",
                      1,
                      "compat-confirm",
                    ],
                    ["type", "button", 1, "compat-row", 3, "click"],
                    [1, "compat-check"],
                    ["name", "checkmark-outline", "aria-hidden", "true"],
                    [1, "compat-label"],
                    [1, "compat-link", 3, "click"],
                    ["name", "phone-portrait-outline", "aria-hidden", "true"],
                    ["size", "12", 1, "ion-no-padding"],
                    [
                      3,
                      "totalPay",
                      "currency",
                      "currencySymbol",
                      "content",
                      "procedence",
                      "compactMode",
                      "onPaymentGatewaySelected",
                      "onPaymentGatewayGoToSummary",
                      "addCardModeChange",
                      4,
                      "ngIf",
                    ],
                    ["class", "ion-no-border", 4, "ngIf"],
                    [
                      3,
                      "totalPay",
                      "currency",
                      "currencySymbol",
                      "content",
                      "procedence",
                      "compactMode",
                      "onPaymentGatewaySelected",
                      "onPaymentGatewayGoToSummary",
                      "addCardModeChange",
                    ],
                    [1, "ion-no-border"],
                    [1, "rr-btn-shine-wrap"],
                    [
                      "expand",
                      "block",
                      1,
                      "rr-btn",
                      "rr-btn--primary",
                      "rr-btn--dynamic",
                      "cf-btn",
                      3,
                      "disabled",
                      "click",
                    ],
                    [
                      "slot",
                      "start",
                      "class",
                      "btn-pay-logo",
                      3,
                      "src",
                      4,
                      "ngIf",
                    ],
                    ["aria-hidden", "true", 1, "rr-btn-shine"],
                    ["slot", "start", 1, "btn-pay-logo", 3, "src"],
                  ],
                  template: function (t, e) {
                    (1 & t &&
                      (h.TgZ(0, "ion-header", 0),
                      h.TgZ(1, "ion-toolbar"),
                      h.TgZ(2, "ion-buttons", 1),
                      h.TgZ(3, "ion-button", 2),
                      h.NdJ("click", function () {
                        return e.goBack();
                      }),
                      h.ALo(4, "translate"),
                      h._UZ(5, "ion-icon", 3),
                      h.qZA(),
                      h.qZA(),
                      h.TgZ(6, "ion-title", 4),
                      h._uU(7),
                      h.ALo(8, "translate"),
                      h.qZA(),
                      h.qZA(),
                      h.qZA(),
                      h.TgZ(9, "ion-content", 5),
                      h.NdJ("ionScroll", function (t) {
                        return e.onScroll(t);
                      }),
                      h.TgZ(10, "div", 6),
                      h.TgZ(11, "h3", 7),
                      h._uU(12),
                      h.ALo(13, "translate"),
                      h.qZA(),
                      h.TgZ(14, "div", 8),
                      h.TgZ(15, "div", 9),
                      h.TgZ(16, "span", 10),
                      h._uU(17),
                      h.ALo(18, "translate"),
                      h.qZA(),
                      h.TgZ(19, "span", 11),
                      h._uU(20),
                      h.qZA(),
                      h.qZA(),
                      h.TgZ(21, "div", 12),
                      h.TgZ(22, "div", 13),
                      h._UZ(23, "ion-icon", 14),
                      h.qZA(),
                      h.TgZ(24, "div", 15),
                      h.TgZ(25, "span", 16),
                      h._uU(26),
                      h.qZA(),
                      h.TgZ(27, "span", 17),
                      h._uU(28),
                      h.qZA(),
                      h.qZA(),
                      h.qZA(),
                      h.qZA(),
                      h.qZA(),
                      h.TgZ(29, "div", 18),
                      h.TgZ(30, "button", 19),
                      h.NdJ("click", function () {
                        return e.toggleCompatibilityConfirm();
                      }),
                      h.TgZ(31, "div", 20),
                      h._UZ(32, "ion-icon", 21),
                      h.qZA(),
                      h.TgZ(33, "span", 22),
                      h._uU(34),
                      h.ALo(35, "translate"),
                      h.qZA(),
                      h.qZA(),
                      h.TgZ(36, "a", 23),
                      h.NdJ("click", function (t) {
                        return e.openCompatibilityModal(t);
                      }),
                      h._UZ(37, "ion-icon", 24),
                      h.TgZ(38, "span"),
                      h._uU(39),
                      h.ALo(40, "translate"),
                      h.qZA(),
                      h.qZA(),
                      h.qZA(),
                      h.TgZ(41, "ion-col", 25),
                      h.YNc(42, x, 1, 6, "payment-gateway", 26),
                      h.qZA(),
                      h.qZA(),
                      h.YNc(43, M, 7, 15, "ion-footer", 27)),
                      2 & t &&
                        (h.Q6J("ngClass", h.VKq(31, O, e.scrollHeader)),
                        h.xp6(3),
                        h.uIk(
                          "aria-label",
                          h.lcZ(4, 19, "esim_payment_page.back_button_label"),
                        ),
                        h.xp6(4),
                        h.Oqu(h.lcZ(8, 21, "esim_payment_page.page_title")),
                        h.xp6(2),
                        h.Q6J("scrollEvents", !0),
                        h.xp6(3),
                        h.hij(
                          "",
                          h.lcZ(13, 23, "esim_payment_page.package_title"),
                          ":",
                        ),
                        h.xp6(5),
                        h.Oqu(h.lcZ(18, 25, "esim_payment_page.total_label")),
                        h.xp6(3),
                        h.Oqu(e.displayTotal),
                        h.xp6(6),
                        h.hij(
                          "eSIM \xb7 ",
                          e.esim_country_region || "\u2014",
                          "",
                        ),
                        h.xp6(2),
                        h.AsE(
                          "",
                          e.esim_data || "\u2014",
                          " \xb7 ",
                          e.esim_duration_days || "\u2014",
                          "",
                        ),
                        h.xp6(1),
                        h.ekj("checked", e.deviceCompatibilityConfirmed),
                        h.xp6(1),
                        h.uIk("aria-pressed", e.deviceCompatibilityConfirmed),
                        h.xp6(1),
                        h.ekj("active", e.deviceCompatibilityConfirmed),
                        h.xp6(3),
                        h.Oqu(
                          h.lcZ(
                            35,
                            27,
                            "esim_payment_page.confirm_esim_compatibility",
                          ),
                        ),
                        h.xp6(5),
                        h.Oqu(
                          h.lcZ(
                            40,
                            29,
                            "esim_payment_page.how_to_check_device",
                          ),
                        ),
                        h.xp6(3),
                        h.Q6J("ngIf", "CONVERGE" == e.newCardProvider),
                        h.xp6(1),
                        h.Q6J("ngIf", !e.isAddCardOpen)));
                  },
                  directives: [
                    a.Gu,
                    i.mk,
                    a.sr,
                    a.Sm,
                    a.YG,
                    a.gu,
                    a.wd,
                    a.W2,
                    a.wI,
                    i.O5,
                    c.$,
                    a.fr,
                  ],
                  pipes: [u.X$],
                  styles: [
                    '@charset "UTF-8";ion-content[_ngcontent-%COMP%]{--background: #FAFAFC;--padding-bottom: calc(140px + env(safe-area-inset-bottom))}.os[_ngcontent-%COMP%]{margin-top:16px;margin-bottom:12px}.os[_ngcontent-%COMP%] > .section-title[_ngcontent-%COMP%]{margin:0 0 12px 2px;font-size:16px;font-weight:700;color:var(--ion-color-dark);letter-spacing:.2px}.os-card[_ngcontent-%COMP%]{background:#fff;border-radius:18px;border:1px solid #E9ECF4;box-shadow:0 2px 8px #0000000f;padding:16px;display:flex;flex-direction:column;grid-gap:12px;gap:12px}.os-total[_ngcontent-%COMP%]{display:flex;align-items:baseline;justify-content:space-between}.os-total-label[_ngcontent-%COMP%]{font-size:16px;font-weight:800;color:var(--ion-color-dark);text-transform:uppercase;letter-spacing:.3px}.os-total-amount[_ngcontent-%COMP%]{font-size:16px;font-weight:800;color:var(--ion-color-dark)}.os-item[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:12px;gap:12px;padding:14px 0 0;border-top:1px dashed #D5D7E3}.os-item-logo[_ngcontent-%COMP%]{width:40px;height:40px;border-radius:10px;background:#F5F6FF;border:1px solid #E9ECF4;display:flex;align-items:center;justify-content:center;flex-shrink:0}.os-item-logo[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:22px;color:#6a6cec}.os-item-info[_ngcontent-%COMP%]{flex:1;display:flex;flex-direction:column;grid-gap:2px;gap:2px;min-width:0}.os-item-brand[_ngcontent-%COMP%]{font-size:13px;font-weight:400;color:#1d1f28;white-space:nowrap;overflow:hidden;text-overflow:ellipsis}.os-item-value[_ngcontent-%COMP%]{font-size:13px;font-weight:400;color:var(--ion-color-primary)}.compat-confirm[_ngcontent-%COMP%]{background:#fff;border-radius:18px;border:1px solid #E9ECF4;box-shadow:0 2px 8px #0000000f;padding:14px 16px;display:flex;flex-direction:column;grid-gap:10px;gap:10px;margin:0 0 12px;transition:border-color .15s ease,background .15s ease}.compat-confirm.checked[_ngcontent-%COMP%]{border-color:#c7d2fe;background:#F8F9FF}.compat-confirm[_ngcontent-%COMP%]   .compat-row[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:12px;gap:12px;background:transparent;border:none;padding:0;text-align:left;cursor:pointer;width:100%}.compat-confirm[_ngcontent-%COMP%]   .compat-check[_ngcontent-%COMP%]{width:22px;height:22px;border-radius:6px;border:2px solid #C7CBDA;background:#fff;display:flex;align-items:center;justify-content:center;flex-shrink:0;transition:all .15s ease}.compat-confirm[_ngcontent-%COMP%]   .compat-check[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:14px;color:transparent;transition:color .15s ease}.compat-confirm[_ngcontent-%COMP%]   .compat-check.active[_ngcontent-%COMP%]{border-color:#6a6cec;background:#6a6cec}.compat-confirm[_ngcontent-%COMP%]   .compat-check.active[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{color:#fff}.compat-confirm[_ngcontent-%COMP%]   .compat-label[_ngcontent-%COMP%]{flex:1;font-size:13px;font-weight:600;color:#1d1f28;line-height:1.35}.compat-confirm[_ngcontent-%COMP%]   .compat-link[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:6px;gap:6px;margin-left:34px;color:#4338ca;font-size:12px;font-weight:600;cursor:pointer;text-decoration:none}.compat-confirm[_ngcontent-%COMP%]   .compat-link[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:15px}.compat-confirm[_ngcontent-%COMP%]   .compat-link[_ngcontent-%COMP%]:hover{text-decoration:underline}.cards-section[_ngcontent-%COMP%]{margin-top:2.5em}.cards-section.cards-section-sticky[_ngcontent-%COMP%]{margin-top:0}.cards-section[_ngcontent-%COMP%]   .cards-col[_ngcontent-%COMP%]{padding:0}.cards-section[_ngcontent-%COMP%]   .section-title[_ngcontent-%COMP%]{margin:0 0 .75rem;font:700 16px/1.2 system-ui;color:var(--ion-color-dark);letter-spacing:.2px}.cards-section[_ngcontent-%COMP%]   .cards-list[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:.6em;gap:.6em}.cards-section[_ngcontent-%COMP%]   .card-select[_ngcontent-%COMP%]   .card-left[_ngcontent-%COMP%]   .brand-logo[_ngcontent-%COMP%]{max-width:38px;max-height:26px;display:block}.cards-section[_ngcontent-%COMP%]   .card-select[_ngcontent-%COMP%]   .card-left[_ngcontent-%COMP%]   .brand-fallback[_ngcontent-%COMP%]{font-weight:600;color:#2f3148;letter-spacing:.2px}.cards-section[_ngcontent-%COMP%]   .card-select[_ngcontent-%COMP%]   .card-left[_ngcontent-%COMP%]   .card-numbers[_ngcontent-%COMP%]{font-size:14px;color:var(--ion-color-dark);white-space:nowrap}ion-item[_ngcontent-%COMP%], ion-list[_ngcontent-%COMP%]{--border-color: transparent !important;--inner-border-width: 0 !important}.end-btn-container[_ngcontent-%COMP%]{display:none!important}ion-footer[_ngcontent-%COMP%]{--background: transparent !important;--border-width: 0 !important;--border-style: none !important;--box-shadow: none !important;border:none!important;border-top:none!important;background:transparent!important;background-color:transparent!important;box-shadow:none!important;position:relative;padding:0}ion-footer[_ngcontent-%COMP%]:before{content:none!important;display:none!important}ion-footer[_ngcontent-%COMP%]:before, .footer-ios[_ngcontent-%COMP%]:before, .footer-md[_ngcontent-%COMP%]:before{content:none!important;display:none!important;background:transparent!important;height:0!important}.checkout-footer[_ngcontent-%COMP%]{border-radius:18px 18px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;display:flex;flex-direction:column;grid-gap:10px;gap:10px;padding:12px 16px calc(18px + env(safe-area-inset-bottom));z-index:10;margin-top:-1px}.checkout-footer[_ngcontent-%COMP%]:before{content:"";display:block;width:40px;height:5px;border-radius:9999px;background:#E3E6EF;margin:6px auto}.cf-total[_ngcontent-%COMP%]{display:flex;align-items:baseline;justify-content:space-between;padding:10px 14px;border-radius:14px}.cf-total-label[_ngcontent-%COMP%]{font-size:15px;font-weight:600;color:#555770;letter-spacing:.2px}.cf-total-amount[_ngcontent-%COMP%]{font-size:15px;font-weight:700;color:#6466e9;letter-spacing:.2px;white-space:nowrap}.pg-addcard-open[_ngcontent-%COMP%]   ion-content[_ngcontent-%COMP%]{--padding-bottom: calc(260px + env(safe-area-inset-bottom))}.pg-addcard-open[_ngcontent-%COMP%]   ion-footer[_ngcontent-%COMP%]{opacity:0;transform:translateY(16px);pointer-events:none;transition:opacity .2s ease,transform .28s cubic-bezier(.22,.61,.36,1);z-index:1}.pg-addcard-open[_ngcontent-%COMP%]   ion-footer[_ngcontent-%COMP%]   .checkout-footer[_ngcontent-%COMP%]{visibility:hidden}.pg-addcard-open[_ngcontent-%COMP%]   ion-content[_ngcontent-%COMP%]::part(scroll){overflow:visible}@media (max-height: 680px){.pg-addcard-open[_ngcontent-%COMP%]   ion-content[_ngcontent-%COMP%]{--padding-bottom: calc(220px + env(safe-area-inset-bottom))}}.pg-blocked[_ngcontent-%COMP%]{pointer-events:none}',
                  ],
                })),
                t
              );
            })(),
          },
        ];
      let k = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = h.oAB({ type: t })),
          (t.ɵinj = h.cJS({ imports: [[r.Bz.forChild(S)], r.Bz] })),
          t
        );
      })();
      var w = n(39449),
        E = n(26995);
      let T = (() => {
          class t {}
          return (
            (t.ɵfac = function (e) {
              return new (e || t)();
            }),
            (t.ɵmod = h.oAB({ type: t })),
            (t.ɵinj = h.cJS({
              imports: [
                [i.ez, o.u5, a.Pc, u.aw, E.EsimCompatibilityModalPageModule],
              ],
            })),
            t
          );
        })(),
        A = (() => {
          class t {}
          return (
            (t.ɵfac = function (e) {
              return new (e || t)();
            }),
            (t.ɵmod = h.oAB({ type: t })),
            (t.ɵinj = h.cJS({
              imports: [
                [
                  i.ez,
                  o.u5,
                  a.Pc,
                  k,
                  w.S,
                  u.aw,
                  E.EsimCompatibilityModalPageModule,
                  T,
                ],
              ],
            })),
            t
          );
        })();
    },
  },
]);
