"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [8741],
  {
    88741: function (t, e, s) {
      (s.r(e),
        s.d(e, {
          SpamShieldPaywallPageModule: function () {
            return E;
          },
        }));
      var n = s(38583),
        i = s(3679),
        a = s(94490),
        r = s(5469),
        o = s(34481),
        p = s(97582),
        l = s(17238),
        c = s(75319),
        d = s(28427),
        g = s(42138),
        _ = s(68384),
        h = s(88720),
        u = s(81635),
        m = s(25942);
      let f = (() => {
        class t {
          constructor() {
            ((this.initPromise = null),
              (this.registeredIds = new Set()),
              (this.pendingResolvers = new Map()));
          }
          isAvailable() {
            return (
              _.Capacitor.isNativePlatform() &&
              "android" === _.Capacitor.getPlatform() &&
              void 0 !== window.CdvPurchase
            );
          }
          init(t) {
            return (0, p.mG)(this, void 0, void 0, function* () {
              if (!this.isAvailable()) return;
              const {
                  store: e,
                  ProductType: s,
                  Platform: n,
                } = window.CdvPurchase,
                i = t
                  .filter((t) => !this.registeredIds.has(t))
                  .map((t) => ({
                    id: t,
                    type: s.PAID_SUBSCRIPTION,
                    platform: n.GOOGLE_PLAY,
                  }));
              return (
                i.length > 0 &&
                  (e.register(i),
                  i.forEach((t) => this.registeredIds.add(t.id))),
                this.initPromise ||
                  (this.initPromise = new Promise((t, s) => {
                    (e
                      .when()
                      .approved((t) => this.onApproved(t))
                      .verified((t) => {
                        try {
                          t.finish();
                        } catch (e) {}
                      })
                      .productUpdated(() => {})
                      .receiptsReady(() => {}),
                      e
                        .initialize([n.GOOGLE_PLAY])
                        .then((e) => {
                          e && e.length > 0
                            ? s(
                                new Error(
                                  "Play Billing init failed: " +
                                    JSON.stringify(e[0]),
                                ),
                              )
                            : t();
                        })
                        .catch((t) => s(t)));
                  })),
                this.initPromise
              );
            });
          }
          getProductInfo(t) {
            if (!this.isAvailable()) return null;
            const { store: e } = window.CdvPurchase,
              s = e.get(t);
            if (!s) return null;
            const n = s.getOffer(),
              i = n && n.pricingPhases && n.pricingPhases[0];
            return {
              productId: s.id,
              title: s.title || "",
              description: s.description || "",
              priceString: i ? i.price : "",
              priceMicros: i ? i.priceMicros : void 0,
              currency: i ? i.currency : void 0,
            };
          }
          purchase(t) {
            return (0, p.mG)(this, void 0, void 0, function* () {
              if (!this.isAvailable())
                throw new Error("Play Billing not available on this platform");
              yield this.init([t]);
              const { store: e } = window.CdvPurchase,
                s = e.get(t);
              if (!s) throw new Error("Product not loaded from Play: " + t);
              const n = s.getOffer();
              if (!n) throw new Error("No offer available for product: " + t);
              return new Promise((e, s) => {
                (this.pendingResolvers.set(t, { resolve: e, reject: s }),
                  n
                    .order()
                    .then((e) => {
                      e &&
                        (this.pendingResolvers.delete(t),
                        s(
                          new Error(
                            e.message ||
                              "Play order failed: " + JSON.stringify(e),
                          ),
                        ));
                    })
                    .catch((e) => {
                      (this.pendingResolvers.delete(t),
                        s(e instanceof Error ? e : new Error(String(e))));
                    }));
              });
            });
          }
          restorePurchases(t = 12e3) {
            return (0, p.mG)(this, void 0, void 0, function* () {
              if (!this.isAvailable()) return [];
              yield this.init(Array.from(this.registeredIds));
              const { store: e } = window.CdvPurchase,
                s = [],
                n = new Map();
              for (const t of e.localReceipts || []) {
                const e = this.parseReceipt(t);
                e && n.set(e.purchaseToken, e);
              }
              yield Promise.race([
                e.restorePurchases(),
                new Promise((e) => setTimeout(e, t)),
              ]);
              for (const t of e.localReceipts || []) {
                const e = this.parseReceipt(t);
                e && s.push(e);
              }
              return s;
            });
          }
          onApproved(t) {
            const e = this.parseTransaction(t);
            if (!e) return;
            const s = this.pendingResolvers.get(e.productId);
            s && (this.pendingResolvers.delete(e.productId), s.resolve(e));
          }
          parseTransaction(t) {
            if (!t) return null;
            const e = t.parentReceipt || t,
              s = (t.products || [])[0];
            return s && e.purchaseToken
              ? {
                  productId: String(s.id),
                  purchaseToken: String(e.purchaseToken),
                  orderId: e.orderId ? String(e.orderId) : void 0,
                  transactionState: t.state ? String(t.state) : void 0,
                }
              : null;
          }
          parseReceipt(t) {
            if (!t || !t.purchaseToken) return null;
            const e = t.transactions && t.transactions[0],
              s = e && e.products && e.products[0];
            return s
              ? {
                  productId: String(s.id),
                  purchaseToken: String(t.purchaseToken),
                  orderId: t.orderId ? String(t.orderId) : void 0,
                  transactionState: e && e.state ? String(e.state) : void 0,
                }
              : null;
          }
        }
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵprov = h.Yz7({ token: t, factory: t.ɵfac, providedIn: "root" })),
          t
        );
      })();
      var x = s(28407),
        b = s(48129);
      function v(t, e) {
        if (
          (1 & t &&
            (h.TgZ(0, "div", 28),
            h.TgZ(1, "div", 29),
            h._UZ(2, "ion-icon", 30),
            h.qZA(),
            h.TgZ(3, "h3", 31),
            h._uU(4),
            h.ALo(5, "translate"),
            h.qZA(),
            h.TgZ(6, "p", 32),
            h._uU(7),
            h.ALo(8, "translate"),
            h.qZA(),
            h.qZA()),
          2 & t)
        ) {
          const t = e.$implicit;
          (h.xp6(2),
            h.Q6J("name", t.icon),
            h.xp6(2),
            h.Oqu(h.lcZ(5, 3, t.titleKey)),
            h.xp6(3),
            h.Oqu(h.lcZ(8, 5, t.descKey)));
        }
      }
      function y(t, e) {
        if (
          (1 & t &&
            (h.TgZ(0, "div", 33),
            h._UZ(1, "ion-icon", 30),
            h.TgZ(2, "span"),
            h._uU(3),
            h.ALo(4, "translate"),
            h.qZA(),
            h.qZA()),
          2 & t)
        ) {
          const t = e.$implicit;
          (h.xp6(1),
            h.Q6J("name", t.icon),
            h.xp6(2),
            h.Oqu(h.lcZ(4, 2, t.labelKey)));
        }
      }
      function P(t, e) {
        if (
          (1 & t &&
            (h.TgZ(0, "span", 48), h._uU(1), h.ALo(2, "translate"), h.qZA()),
          2 & t)
        ) {
          const t = h.oxw().$implicit;
          (h.xp6(1), h.Oqu(h.lcZ(2, 1, t.badgeKey)));
        }
      }
      function w(t, e) {
        if ((1 & t && (h.TgZ(0, "span", 49), h._uU(1), h.qZA()), 2 & t)) {
          const t = h.oxw().$implicit;
          (h.xp6(1), h.Oqu(t.savingsText));
        }
      }
      function k(t, e) {
        if (1 & t) {
          const t = h.EpF();
          (h.TgZ(0, "button", 41),
            h.NdJ("click", function () {
              const e = h.CHM(t).$implicit;
              return h.oxw(2).selectPlan(e.id);
            }),
            h.YNc(1, P, 3, 3, "span", 42),
            h.TgZ(2, "span", 43),
            h._uU(3),
            h.ALo(4, "translate"),
            h.qZA(),
            h.TgZ(5, "span", 44),
            h.TgZ(6, "span", 45),
            h._uU(7),
            h.qZA(),
            h.TgZ(8, "span", 46),
            h._uU(9),
            h.ALo(10, "translate"),
            h.qZA(),
            h.qZA(),
            h.YNc(11, w, 2, 1, "span", 47),
            h.qZA());
        }
        if (2 & t) {
          const t = e.$implicit,
            s = h.oxw(2);
          (h.ekj("is-selected", s.selectedPlanId === t.id)(
            "is-highlight",
            t.highlight,
          ),
            h.xp6(1),
            h.Q6J("ngIf", t.badgeKey),
            h.xp6(2),
            h.Oqu(h.lcZ(4, 10, t.labelKey)),
            h.xp6(4),
            h.Oqu(t.price),
            h.xp6(2),
            h.AsE(
              "",
              t.perMonthPrice,
              " ",
              h.lcZ(10, 12, "spam_shield_paywall.per_month"),
              "",
            ),
            h.xp6(2),
            h.Q6J("ngIf", t.savingsText));
        }
      }
      function C(t, e) {
        if (
          (1 & t &&
            (h.ynx(0),
            h._uU(1),
            h.ALo(2, "translate"),
            h._UZ(3, "ion-icon", 50),
            h.BQk()),
          2 & t)
        ) {
          const t = h.oxw(2);
          (h.xp6(1), h.hij(" ", h.lcZ(2, 1, t.ctaTextKey), " "));
        }
      }
      function O(t, e) {
        (1 & t &&
          (h.ynx(0),
          h._UZ(1, "span", 51),
          h._uU(2),
          h.ALo(3, "translate"),
          h.BQk()),
          2 & t &&
            (h.xp6(2),
            h.hij(
              " ",
              h.lcZ(3, 1, "spam_shield_paywall.cta_processing"),
              " ",
            )));
      }
      function Z(t, e) {
        if (1 & t) {
          const t = h.EpF();
          (h.TgZ(0, "div", 34),
            h.TgZ(1, "div", 35),
            h.YNc(2, k, 12, 14, "button", 36),
            h.qZA(),
            h.TgZ(3, "button", 37),
            h.NdJ("click", function () {
              return (h.CHM(t), h.oxw().onPurchase());
            }),
            h.YNc(4, C, 4, 3, "ng-container", 38),
            h.YNc(5, O, 4, 3, "ng-container", 38),
            h.qZA(),
            h.TgZ(6, "p", 39),
            h._uU(7),
            h.ALo(8, "translate"),
            h.qZA(),
            h.TgZ(9, "p", 40),
            h._uU(10),
            h.ALo(11, "translate"),
            h.qZA(),
            h.qZA());
        }
        if (2 & t) {
          const t = h.oxw();
          (h.Q6J("@fadeSwap", void 0),
            h.xp6(2),
            h.Q6J("ngForOf", t.plans),
            h.xp6(1),
            h.Q6J("disabled", t.isProcessing),
            h.xp6(1),
            h.Q6J("ngIf", !t.isProcessing),
            h.xp6(1),
            h.Q6J("ngIf", t.isProcessing),
            h.xp6(2),
            h.Oqu(
              h.lcZ(
                8,
                7,
                t.trialConsumed
                  ? "spam_shield_paywall.fine_no_trial"
                  : "spam_shield_paywall.fine",
              ),
            ),
            h.xp6(3),
            h.Oqu(h.lcZ(11, 9, "spam_shield_paywall.coverage_disclaimer")));
        }
      }
      function M(t, e) {
        (1 & t && h._UZ(0, "ion-skeleton-text", 64),
          2 & t && h.Q6J("animated", !0));
      }
      function A(t, e) {
        (1 & t && h._UZ(0, "ion-skeleton-text", 65),
          2 & t && h.Q6J("animated", !0));
      }
      function T(t, e) {
        if (
          (1 & t &&
            (h.TgZ(0, "div", 57),
            h.YNc(1, M, 1, 1, "ion-skeleton-text", 58),
            h._UZ(2, "ion-skeleton-text", 59),
            h.TgZ(3, "div", 60),
            h._UZ(4, "ion-skeleton-text", 61),
            h._UZ(5, "ion-skeleton-text", 62),
            h.qZA(),
            h.YNc(6, A, 1, 1, "ion-skeleton-text", 63),
            h.qZA()),
          2 & t)
        ) {
          const t = e.$implicit;
          (h.xp6(1),
            h.Q6J("ngIf", 1 === t),
            h.xp6(1),
            h.Q6J("animated", !0),
            h.xp6(2),
            h.Q6J("animated", !0),
            h.xp6(1),
            h.Q6J("animated", !0),
            h.xp6(1),
            h.Q6J("ngIf", 1 === t));
        }
      }
      const I = function () {
        return [0, 1];
      };
      function q(t, e) {
        (1 & t &&
          (h.TgZ(0, "div", 52),
          h.TgZ(1, "div", 53),
          h.YNc(2, T, 7, 5, "div", 54),
          h.qZA(),
          h._UZ(3, "ion-skeleton-text", 55),
          h._UZ(4, "ion-skeleton-text", 56),
          h.qZA()),
          2 & t &&
            (h.Q6J("@fadeSwap", void 0),
            h.xp6(2),
            h.Q6J("ngForOf", h.DdM(4, I)),
            h.xp6(1),
            h.Q6J("animated", !0),
            h.xp6(1),
            h.Q6J("animated", !0)));
      }
      function L(t, e) {
        if (1 & t) {
          const t = h.EpF();
          (h.TgZ(0, "button", 66),
            h.NdJ("click", function () {
              return (h.CHM(t), h.oxw().onRestore());
            }),
            h._uU(1),
            h.ALo(2, "translate"),
            h.qZA());
        }
        if (2 & t) {
          const t = h.oxw();
          (h.Q6J("disabled", t.isProcessing),
            h.xp6(1),
            h.hij(" ", h.lcZ(2, 2, "spam_shield_paywall.restore_cta"), " "));
        }
      }
      const U = [
        {
          path: "",
          component: (() => {
            class t {
              constructor(t, e, s, n, i, a, r, o, p) {
                ((this.cdr = t),
                  (this.navCtrl = e),
                  (this.toastCtrl = s),
                  (this.translate = n),
                  (this.entitlements = i),
                  (this.api = a),
                  (this.playBilling = r),
                  (this.spam = o),
                  (this.analytics = p),
                  (this.selectedPlanId = "annual"),
                  (this.isProcessing = !1),
                  (this.entitlement = {
                    id: null,
                    entitled: !1,
                    status: null,
                    plan: null,
                    trialEndsAt: null,
                    nextChargeAt: null,
                    trialEligible: null,
                    paymentSource: "elavon",
                    playProductId: null,
                    pausedResumeAt: null,
                  }),
                  (this.plans = []),
                  (this.isPricingLoaded = !1),
                  (this.steps = [
                    {
                      icon: "call-outline",
                      titleKey: "spam_shield_paywall.step_1_title",
                      descKey: "spam_shield_paywall.step_1_desc",
                    },
                    {
                      icon: "shield-checkmark",
                      titleKey: "spam_shield_paywall.step_2_title",
                      descKey: "spam_shield_paywall.step_2_desc",
                    },
                    {
                      icon: "refresh-outline",
                      titleKey: "spam_shield_paywall.step_3_title",
                      descKey: "spam_shield_paywall.step_3_desc",
                    },
                  ]),
                  (this.trustBadges = [
                    {
                      icon: "checkmark-circle-outline",
                      labelKey: "spam_shield_paywall.trust_source",
                    },
                    {
                      icon: "flash-outline",
                      labelKey: "spam_shield_paywall.trust_realtime",
                    },
                    {
                      icon: "eye-off-outline",
                      labelKey: "spam_shield_paywall.trust_privacy",
                    },
                    {
                      icon: "close-circle-outline",
                      labelKey: "spam_shield_paywall.trust_cancel",
                    },
                  ]),
                  (this.sub = new c.w()),
                  (this.pricingLoadStart = 0));
              }
              ngOnInit() {
                (this.sub.add(
                  this.entitlements.observe("spam_shield").subscribe((t) => {
                    ((this.entitlement = t), this.cdr.markForCheck());
                  }),
                ),
                  this.entitlements.refresh("spam_shield").then(() => {
                    this.entitlements.isEntitled("spam_shield") &&
                      this.navCtrl.navigateRoot("/spam-shield");
                  }),
                  this.loadPricing());
              }
              loadPricing() {
                ((this.pricingLoadStart = Date.now()),
                  this.sub.add(
                    this.api.getProduct("spam_shield").subscribe(
                      (t) => {
                        ((this.plans = this.mapPricingToPlans(t)),
                          this.commitPricingLoaded());
                      },
                      () => {
                        ((this.isPricingLoaded = !1), this.cdr.markForCheck());
                      },
                    ),
                  ));
              }
              commitPricingLoaded() {
                const e = Date.now() - this.pricingLoadStart,
                  s = t.MIN_SKELETON_MS - e;
                s > 0
                  ? setTimeout(() => {
                      ((this.isPricingLoaded = !0), this.cdr.markForCheck());
                    }, s)
                  : ((this.isPricingLoaded = !0), this.cdr.markForCheck());
              }
              mapPricingToPlans(t) {
                var e;
                const s = [];
                for (const n of t.plans || []) {
                  const t = "annual" === n.id,
                    i =
                      "number" == typeof n.savings_pct && n.savings_pct > 0
                        ? this.translate.instant(
                            "spam_shield_paywall.plan_annual_savings",
                            { pct: n.savings_pct },
                          )
                        : void 0;
                  s.push({
                    id: n.id,
                    labelKey: t
                      ? "spam_shield_paywall.plan_annual_label"
                      : "spam_shield_paywall.plan_monthly_label",
                    price: n.amount_display,
                    perMonthPrice: n.per_month_display,
                    savingsText: i,
                    badgeKey: t
                      ? "spam_shield_paywall.plan_annual_badge"
                      : void 0,
                    highlight: t,
                    playProductId:
                      null !== (e = n.play_product_id) && void 0 !== e
                        ? e
                        : null,
                  });
                }
                if (this.playBilling.isAvailable()) {
                  const t = s.map((t) => t.playProductId).filter((t) => !!t);
                  t.length > 0 && this.playBilling.init(t).catch(() => {});
                }
                return s;
              }
              ngOnDestroy() {
                var t;
                (this.sub.unsubscribe(),
                  null === (t = this.deepLinkListener) ||
                    void 0 === t ||
                    t.remove());
              }
              selectPlan(t) {
                ((this.selectedPlanId = t), this.cdr.markForCheck());
              }
              get canRestore() {
                return (
                  this.entitlement.entitled ||
                  "canceled" === this.entitlement.status
                );
              }
              get ctaTextKey() {
                return this.entitlement.entitled
                  ? "spam_shield_paywall.cta_already_premium"
                  : !1 === this.entitlement.trialEligible
                    ? "spam_shield_paywall.cta_subscribe_now"
                    : "spam_shield_paywall.cta_start_trial";
              }
              get trialConsumed() {
                return !1 === this.entitlement.trialEligible;
              }
              onPurchase() {
                return (0, p.mG)(this, void 0, void 0, function* () {
                  if (!this.isProcessing) {
                    if (this.entitlement.entitled)
                      return void this.navCtrl.navigateBack("/spam-shield");
                    ((this.isProcessing = !0),
                      this.cdr.markForCheck(),
                      this.analytics
                        .logFacebookEvent("subscription_purchase_initiated", {
                          product_key: "spam_shield",
                          plan: this.selectedPlanId,
                          platform: _.Capacitor.getPlatform(),
                        })
                        .catch(() => {}));
                    try {
                      const t = _.Capacitor.getPlatform(),
                        e = this.plans.find(
                          (t) => t.id === this.selectedPlanId,
                        );
                      if ("android" === t) {
                        if (
                          !this.playBilling.isAvailable() ||
                          !(null == e ? void 0 : e.playProductId)
                        )
                          throw new Error("play_unavailable");
                        yield this.runPlayPurchase(e.playProductId);
                      } else yield this.runElavonWebPurchase();
                    } catch (t) {
                      (this.analytics
                        .logFacebookEvent("subscription_purchase_failed", {
                          product_key: "spam_shield",
                          plan: this.selectedPlanId,
                          platform: _.Capacitor.getPlatform(),
                          reason:
                            t && t.message
                              ? String(t.message).slice(0, 80)
                              : "unknown",
                        })
                        .catch(() => {}),
                        yield (yield this.toastCtrl.create({
                          message: this.translate.instant(
                            "spam_shield_paywall.checkout_open_failed",
                          ),
                          duration: 2400,
                          position: "top",
                          color: "danger",
                        })).present());
                    } finally {
                      ((this.isProcessing = !1), this.cdr.markForCheck());
                    }
                  }
                });
              }
              runPlayPurchase(t) {
                return (0, p.mG)(this, void 0, void 0, function* () {
                  const e = yield this.playBilling.purchase(t),
                    s = yield this.api
                      .verifyPlayPurchase(
                        "spam_shield",
                        this.selectedPlanId,
                        e.purchaseToken,
                        e.productId,
                      )
                      .toPromise();
                  if ((null == s ? void 0 : s.ok) && s.entitled)
                    return (
                      this.analytics
                        .logFacebookEvent("subscription_purchase_completed", {
                          product_key: "spam_shield",
                          plan: this.selectedPlanId,
                          platform: "android",
                          payment_source: "play",
                        })
                        .catch(() => {}),
                      yield this.entitlements.refresh("spam_shield"),
                      this.spam.requestEnable().catch(() => {}),
                      void this.navCtrl.navigateRoot("/spam-shield")
                    );
                  yield (yield this.toastCtrl.create({
                    message: this.translate.instant(
                      "spam_shield_paywall.play_pending",
                    ),
                    duration: 3200,
                    position: "top",
                    color: "medium",
                  })).present();
                });
              }
              runElavonWebPurchase() {
                return (0, p.mG)(this, void 0, void 0, function* () {
                  const t = yield this.api
                    .createCheckoutSession("spam_shield", this.selectedPlanId)
                    .toPromise();
                  this.deepLinkListener = yield g.g.addListener(
                    "appUrlOpen",
                    (t) =>
                      (0, p.mG)(this, void 0, void 0, function* () {
                        var e, s;
                        if (
                          null === (e = null == t ? void 0 : t.url) ||
                          void 0 === e
                            ? void 0
                            : e.startsWith(
                                "recargarapido://spam-shield/activated",
                              )
                        ) {
                          try {
                            yield d.A.close();
                          } catch (n) {}
                          (yield null === (s = this.deepLinkListener) ||
                          void 0 === s
                            ? void 0
                            : s.remove(),
                            (this.deepLinkListener = void 0));
                        }
                      }),
                  );
                  const e = (
                      this.translate.currentLang ||
                      this.translate.defaultLang ||
                      "en"
                    )
                      .toLowerCase()
                      .split("-")[0],
                    s = -1 === t.checkout_url.indexOf("?") ? "?" : "&",
                    n = t.checkout_url + s + "lang=" + encodeURIComponent(e);
                  yield d.A.open({
                    url: n,
                    presentationStyle: "popover",
                    toolbarColor: "#0d0a1f",
                  });
                });
              }
              onRestore() {
                return (0, p.mG)(this, void 0, void 0, function* () {
                  if (!this.isProcessing) {
                    ((this.isProcessing = !0), this.cdr.markForCheck());
                    try {
                      if (this.playBilling.isAvailable()) {
                        const e = yield this.playBilling.restorePurchases();
                        for (const s of e)
                          try {
                            const t = this.plans.find(
                              (t) => t.playProductId === s.productId,
                            );
                            if (!t) continue;
                            yield this.api
                              .verifyPlayPurchase(
                                "spam_shield",
                                t.id,
                                s.purchaseToken,
                                s.productId,
                              )
                              .toPromise();
                          } catch (t) {}
                      }
                      if (
                        (yield this.entitlements.refresh("spam_shield"),
                        this.entitlement.entitled)
                      )
                        return void this.navCtrl.navigateBack("/spam-shield");
                      yield (yield this.toastCtrl.create({
                        message: this.translate.instant(
                          "spam_shield_paywall.restore_none_found",
                        ),
                        duration: 2600,
                        position: "top",
                        color: "medium",
                      })).present();
                    } catch (e) {
                      yield (yield this.toastCtrl.create({
                        message: this.translate.instant(
                          "spam_shield_paywall.restore_failed",
                        ),
                        duration: 2600,
                        position: "top",
                        color: "danger",
                      })).present();
                    } finally {
                      ((this.isProcessing = !1), this.cdr.markForCheck());
                    }
                  }
                });
              }
              back() {
                this.navCtrl.navigateBack(
                  this.entitlement.entitled ? "/spam-shield" : "/home",
                );
              }
            }
            return (
              (t.MIN_SKELETON_MS = 600),
              (t.ɵfac = function (e) {
                return new (e || t)(
                  h.Y36(h.sBO),
                  h.Y36(a.SH),
                  h.Y36(a.yF),
                  h.Y36(r.sK),
                  h.Y36(u.W),
                  h.Y36(m.H),
                  h.Y36(f),
                  h.Y36(x.W),
                  h.Y36(b.y),
                );
              }),
              (t.ɵcmp = h.Xpm({
                type: t,
                selectors: [["app-spam-shield-paywall"]],
                decls: 40,
                vars: 21,
                consts: [
                  ["mode", "md", 1, "ion-no-border", "ssp-header"],
                  [1, "ssp-toolbar"],
                  ["slot", "start"],
                  ["fill", "clear", 1, "ssp-back", 3, "click"],
                  ["name", "chevron-back-outline", "slot", "icon-only"],
                  [1, "ssp-title"],
                  ["slot", "end"],
                  [1, "ssp-content", 3, "scrollY"],
                  [1, "ssp"],
                  [1, "ssp__hero"],
                  [1, "ssp__hero-icon"],
                  ["src", "assets/imgs/spam-shield/call-block.svg"],
                  [1, "ssp__hero-title"],
                  [1, "ssp__hero-sub"],
                  [1, "ssp__section"],
                  [1, "ssp__section-head"],
                  [1, "ssp__section-eyebrow"],
                  [1, "ssp__section-title"],
                  [1, "ssp__steps"],
                  ["class", "ssp__step", 4, "ngFor", "ngForOf"],
                  [1, "ssp__trust-grid"],
                  ["class", "ssp__trust-badge", 4, "ngFor", "ngForOf"],
                  ["aria-hidden", "true", 1, "ssp__footer-spacer"],
                  [1, "ssp__cta-wrap"],
                  [1, "ssp__pricing-shell"],
                  ["class", "ssp__pricing-block", 4, "ngIf"],
                  [
                    "class",
                    "ssp__pricing-block",
                    "aria-busy",
                    "true",
                    "aria-live",
                    "polite",
                    4,
                    "ngIf",
                  ],
                  [
                    "class",
                    "ssp__restore",
                    "type",
                    "button",
                    3,
                    "disabled",
                    "click",
                    4,
                    "ngIf",
                  ],
                  [1, "ssp__step"],
                  [1, "ssp__step-icon"],
                  [3, "name"],
                  [1, "ssp__step-title"],
                  [1, "ssp__step-desc"],
                  [1, "ssp__trust-badge"],
                  [1, "ssp__pricing-block"],
                  [1, "ssp__plans"],
                  [
                    "class",
                    "ssp__plan",
                    "type",
                    "button",
                    3,
                    "is-selected",
                    "is-highlight",
                    "click",
                    4,
                    "ngFor",
                    "ngForOf",
                  ],
                  ["type", "button", 1, "ssp__cta", 3, "disabled", "click"],
                  [4, "ngIf"],
                  [1, "ssp__fine"],
                  [1, "ssp__fine", "ssp__fine--muted"],
                  ["type", "button", 1, "ssp__plan", 3, "click"],
                  ["class", "ssp__plan-badge", 4, "ngIf"],
                  [1, "ssp__plan-label"],
                  [1, "ssp__plan-price-row"],
                  [1, "ssp__plan-price"],
                  [1, "ssp__plan-per"],
                  ["class", "ssp__plan-savings", 4, "ngIf"],
                  [1, "ssp__plan-badge"],
                  [1, "ssp__plan-savings"],
                  ["name", "arrow-forward"],
                  [1, "ssp__cta-spinner"],
                  [
                    "aria-busy",
                    "true",
                    "aria-live",
                    "polite",
                    1,
                    "ssp__pricing-block",
                  ],
                  [1, "ssp__plans", "ssp__plans--skeleton"],
                  [
                    "class",
                    "ssp__plan ssp__plan--skeleton",
                    4,
                    "ngFor",
                    "ngForOf",
                  ],
                  ["aria-hidden", "true", 1, "ssp__sk-cta", 3, "animated"],
                  ["aria-hidden", "true", 1, "ssp__sk-fine", 3, "animated"],
                  [1, "ssp__plan", "ssp__plan--skeleton"],
                  ["class", "ssp__sk-badge", 3, "animated", 4, "ngIf"],
                  [1, "ssp__sk-label", 3, "animated"],
                  [1, "ssp__sk-price-row"],
                  [1, "ssp__sk-price", 3, "animated"],
                  [1, "ssp__sk-per", 3, "animated"],
                  ["class", "ssp__sk-savings", 3, "animated", 4, "ngIf"],
                  [1, "ssp__sk-badge", 3, "animated"],
                  [1, "ssp__sk-savings", 3, "animated"],
                  ["type", "button", 1, "ssp__restore", 3, "disabled", "click"],
                ],
                template: function (t, e) {
                  (1 & t &&
                    (h.TgZ(0, "ion-header", 0),
                    h.TgZ(1, "ion-toolbar", 1),
                    h.TgZ(2, "ion-buttons", 2),
                    h.TgZ(3, "ion-button", 3),
                    h.NdJ("click", function () {
                      return e.back();
                    }),
                    h._UZ(4, "ion-icon", 4),
                    h.qZA(),
                    h.qZA(),
                    h.TgZ(5, "ion-title", 5),
                    h._uU(6),
                    h.ALo(7, "translate"),
                    h.qZA(),
                    h.TgZ(8, "ion-buttons", 6),
                    h._UZ(9, "ion-button"),
                    h.qZA(),
                    h.qZA(),
                    h.qZA(),
                    h.TgZ(10, "ion-content", 7),
                    h.TgZ(11, "div", 8),
                    h.TgZ(12, "section", 9),
                    h.TgZ(13, "div", 10),
                    h._UZ(14, "ion-icon", 11),
                    h.qZA(),
                    h.TgZ(15, "h1", 12),
                    h._uU(16),
                    h.ALo(17, "translate"),
                    h.qZA(),
                    h.TgZ(18, "p", 13),
                    h._uU(19),
                    h.ALo(20, "translate"),
                    h.qZA(),
                    h.qZA(),
                    h.TgZ(21, "section", 14),
                    h.TgZ(22, "div", 15),
                    h.TgZ(23, "span", 16),
                    h._uU(24),
                    h.ALo(25, "translate"),
                    h.qZA(),
                    h.TgZ(26, "h2", 17),
                    h._uU(27),
                    h.ALo(28, "translate"),
                    h.qZA(),
                    h.qZA(),
                    h.TgZ(29, "div", 18),
                    h.YNc(30, v, 9, 7, "div", 19),
                    h.qZA(),
                    h.qZA(),
                    h.TgZ(31, "section", 14),
                    h.TgZ(32, "div", 20),
                    h.YNc(33, y, 5, 4, "div", 21),
                    h.qZA(),
                    h.qZA(),
                    h._UZ(34, "div", 22),
                    h.qZA(),
                    h.qZA(),
                    h.TgZ(35, "footer", 23),
                    h.TgZ(36, "div", 24),
                    h.YNc(37, Z, 12, 11, "div", 25),
                    h.YNc(38, q, 5, 5, "div", 26),
                    h.qZA(),
                    h.YNc(39, L, 3, 4, "button", 27),
                    h.qZA()),
                    2 & t &&
                      (h.xp6(6),
                      h.Oqu(h.lcZ(7, 11, "spam_shield_paywall.header_title")),
                      h.xp6(4),
                      h.Q6J("scrollY", !0),
                      h.xp6(6),
                      h.Oqu(h.lcZ(17, 13, "spam_shield_paywall.hero_title")),
                      h.xp6(3),
                      h.Oqu(h.lcZ(20, 15, "spam_shield_paywall.hero_sub")),
                      h.xp6(5),
                      h.Oqu(h.lcZ(25, 17, "spam_shield_paywall.how_eyebrow")),
                      h.xp6(3),
                      h.Oqu(h.lcZ(28, 19, "spam_shield_paywall.how_title")),
                      h.xp6(3),
                      h.Q6J("ngForOf", e.steps),
                      h.xp6(3),
                      h.Q6J("ngForOf", e.trustBadges),
                      h.xp6(4),
                      h.Q6J("ngIf", e.isPricingLoaded),
                      h.xp6(1),
                      h.Q6J("ngIf", !e.isPricingLoaded),
                      h.xp6(1),
                      h.Q6J("ngIf", e.canRestore)));
                },
                directives: [
                  a.Gu,
                  a.sr,
                  a.Sm,
                  a.YG,
                  a.gu,
                  a.wd,
                  a.W2,
                  n.sg,
                  n.O5,
                  a.CK,
                ],
                pipes: [r.X$],
                styles: [
                  '@charset "UTF-8";[_nghost-%COMP%]{--ssp-bg: #fafbfd;--ssp-surface: #ffffff;--ssp-border: #E7EBF1;--ssp-border-strong: #D7DDE7;--ssp-text: #1E1946;--ssp-text-dim: rgba(30, 25, 70, .6);--ssp-text-mute: rgba(30, 25, 70, .42);--ssp-brand: #6466E9;--ssp-brand-shade: #585acd;--ssp-brand-soft: rgba(100, 102, 233, .1);--ssp-brand-glow: rgba(100, 102, 233, .28);--ssp-success: #10D17C}[_nghost-%COMP%]   ion-header[_ngcontent-%COMP%]{background:var(--ssp-bg)}[_nghost-%COMP%]   ion-header[_ngcontent-%COMP%]:after{display:none!important}[_nghost-%COMP%]   ion-toolbar[_ngcontent-%COMP%]{--background: var(--ssp-bg);--color: var(--ssp-text);--border-color: transparent;--border-width: 0;--min-height: 52px;--padding-top: env(safe-area-inset-top, 0px)}.ssp-title[_ngcontent-%COMP%]{font-weight:800;letter-spacing:.2px;color:var(--ssp-text)}.ssp-back[_ngcontent-%COMP%]{--color: var(--ssp-text)}.ssp-content[_ngcontent-%COMP%]{--background: var(--ssp-bg);background:var(--ssp-bg)}.ssp[_ngcontent-%COMP%]{padding:12px 12px 60px;max-width:620px;margin:0 auto}.ssp__hero[_ngcontent-%COMP%]{text-align:center;padding:8px 0 20px}.ssp__hero-icon[_ngcontent-%COMP%]{width:88px;height:88px;margin:0 auto 14px;border-radius:26px;background:linear-gradient(135deg,rgba(100,102,233,.14),rgba(100,102,233,.04));border:1px solid rgba(100,102,233,.22);display:flex;align-items:center;justify-content:center;box-shadow:0 12px 26px var(--ssp-brand-glow),0 2px 6px #0000000a}.ssp__hero-icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:42px;color:var(--ssp-brand)}.ssp__hero-eyebrow[_ngcontent-%COMP%]{display:inline-block;padding:5px 12px;border-radius:999px;background:var(--ssp-brand-soft);border:1px solid rgba(100,102,233,.28);color:var(--ssp-brand);font-size:10px;font-weight:800;letter-spacing:1.4px;text-transform:uppercase;margin-bottom:10px}.ssp__hero-title[_ngcontent-%COMP%]{font-size:26px;font-weight:800;letter-spacing:-.4px;color:var(--ssp-text);margin:0 0 8px;line-height:1.15}.ssp__hero-sub[_ngcontent-%COMP%]{font-size:14px;color:var(--ssp-text-dim);line-height:1.5;max-width:380px;margin:0 auto}.ssp__section[_ngcontent-%COMP%]{margin:22px 0 4px}.ssp__section-head[_ngcontent-%COMP%]{text-align:center;margin-bottom:14px}.ssp__section-eyebrow[_ngcontent-%COMP%]{display:block;color:var(--ssp-brand);font-size:10px;font-weight:800;letter-spacing:1.4px;text-transform:uppercase;margin-bottom:4px}.ssp__section-title[_ngcontent-%COMP%]{color:var(--ssp-text);font-size:18px;font-weight:800;letter-spacing:-.2px;margin:0}.ssp__steps[_ngcontent-%COMP%]{display:grid;grid-template-columns:1fr;grid-gap:10px;gap:10px}@media (min-width: 480px){.ssp__steps[_ngcontent-%COMP%]{grid-template-columns:repeat(3,1fr)}}.ssp__step[_ngcontent-%COMP%]{position:relative;padding:10px 12px;border-radius:14px;background:rgba(30,25,70,.03);border:0;box-shadow:none;display:grid;grid-template-columns:36px 1fr;grid-column-gap:12px;-moz-column-gap:12px;column-gap:12px;align-items:center}.ssp__step-icon[_ngcontent-%COMP%]{grid-row:1/span 2;width:36px;height:36px;border-radius:10px;background:var(--ssp-brand-soft);display:flex;align-items:center;justify-content:center}.ssp__step-icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:var(--ssp-brand)}.ssp__step-title[_ngcontent-%COMP%]{color:var(--ssp-text);font-size:13px;font-weight:700;margin:0;line-height:1.25}.ssp__step-desc[_ngcontent-%COMP%]{color:var(--ssp-text-dim);font-size:12px;line-height:1.35;margin:2px 0 0}.ssp__table[_ngcontent-%COMP%]{border-radius:16px;background:var(--ssp-surface);border:1px solid var(--ssp-border);overflow:hidden;box-shadow:0 2px 8px #1e19460a}.ssp__row[_ngcontent-%COMP%]{display:grid;grid-template-columns:1.3fr 1fr 1fr;align-items:center;padding:12px 14px;border-bottom:1px solid var(--ssp-border);font-size:13px;color:var(--ssp-text)}.ssp__row[_ngcontent-%COMP%]:last-child{border-bottom:none}.ssp__row--head[_ngcontent-%COMP%]{background:rgba(100,102,233,.04);font-size:11px;font-weight:800;letter-spacing:.6px;text-transform:uppercase;color:var(--ssp-text-dim)}.ssp__feature[_ngcontent-%COMP%]{font-weight:600}.ssp__col[_ngcontent-%COMP%]{text-align:center;color:var(--ssp-text-dim);font-size:12px}.ssp__col--accent[_ngcontent-%COMP%]{color:var(--ssp-brand);font-weight:700}.ssp__trust-grid[_ngcontent-%COMP%]{display:grid;grid-template-columns:repeat(2,1fr);grid-gap:8px;gap:8px}.ssp__trust-badge[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:8px;gap:8px;padding:12px 14px;border-radius:14px;background:var(--ssp-surface);border:1px solid var(--ssp-border);color:var(--ssp-text);font-size:12px;font-weight:600}.ssp__trust-badge[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:var(--ssp-brand);flex-shrink:0}.ssp__footer-spacer[_ngcontent-%COMP%]{height:120px}.ssp__cta-wrap[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;padding:20px 16px calc(14px + env(safe-area-inset-bottom));background:linear-gradient(180deg,rgba(250,251,253,.92) 0%,var(--ssp-bg) 40%,var(--ssp-bg) 100%);backdrop-filter:saturate(1.4) blur(12px);border-top:1px solid var(--ssp-border);z-index:10}.ssp__plans[_ngcontent-%COMP%]{display:grid;grid-template-columns:1fr 1fr;grid-gap:10px;gap:10px;margin-bottom:12px}.ssp__plan[_ngcontent-%COMP%]{position:relative;padding:10px 12px;border-radius:16px;background:var(--ssp-surface);border:2px solid var(--ssp-border-strong);display:flex;flex-direction:column;align-items:flex-start;justify-content:center;grid-gap:2px;gap:2px;cursor:pointer;text-align:left;transition:border-color .12s ease,transform .12s ease,box-shadow .12s ease}.ssp__plan[_ngcontent-%COMP%]:active{transform:scale(.98)}.ssp__plan.is-selected[_ngcontent-%COMP%]{border-color:var(--ssp-brand);box-shadow:0 6px 18px var(--ssp-brand-glow)}.ssp__plan.is-highlight[_ngcontent-%COMP%]{border-color:#6466e94d}.ssp__plan.is-highlight.is-selected[_ngcontent-%COMP%]{border-color:var(--ssp-brand)}.ssp__plan--skeleton[_ngcontent-%COMP%]{height:86px;min-height:86px;background:var(--ssp-surface);border:1.5px solid var(--ssp-border-strong);cursor:default;pointer-events:none;padding:10px 12px;grid-gap:6px;gap:6px;justify-content:flex-start}.ssp__plan--skeleton[_ngcontent-%COMP%]   ion-skeleton-text[_ngcontent-%COMP%]{--background: rgba(18, 35, 72, .1);--background-rgb: 18, 35, 72;border-radius:6px;margin:0}.ssp__plans[_ngcontent-%COMP%]:not(.ssp__plans--skeleton)   .ssp__plan[_ngcontent-%COMP%]{min-height:86px}.ssp__sk-badge[_ngcontent-%COMP%]{--background: rgba(100, 102, 233, .28);--background-rgb: 100, 102, 233;position:absolute;top:-8px;right:10px;width:66px;height:16px;border-radius:999px!important;margin:0}.ssp__sk-label[_ngcontent-%COMP%]{width:44%;height:11px;margin-top:2px!important}.ssp__sk-price-row[_ngcontent-%COMP%]{display:flex;align-items:baseline;grid-gap:8px;gap:8px;width:100%;margin-top:4px}.ssp__sk-price[_ngcontent-%COMP%]{width:46%;height:22px}.ssp__sk-per[_ngcontent-%COMP%]{flex:1;height:10px}.ssp__sk-savings[_ngcontent-%COMP%]{width:40%;height:11px;margin-top:4px!important}.ssp__sk-cta[_ngcontent-%COMP%]{--background: rgba(100, 102, 233, .28);--background-rgb: 100, 102, 233;display:block;width:100%;height:56px;border-radius:18px;margin:0}.ssp__sk-fine[_ngcontent-%COMP%]{--background: rgba(18, 35, 72, .1);--background-rgb: 18, 35, 72;display:block;width:70%;height:14px;border-radius:4px;margin:8px auto 0}.ssp__pricing-shell[_ngcontent-%COMP%]{display:grid;grid-template-columns:1fr}.ssp__pricing-shell[_ngcontent-%COMP%] > *[_ngcontent-%COMP%]{grid-row:1;grid-column:1}.ssp__plan-badge[_ngcontent-%COMP%]{position:absolute;top:-8px;right:10px;padding:3px 8px;border-radius:999px;background:linear-gradient(135deg,var(--ssp-brand-shade),var(--ssp-brand));color:#fff;font-size:9px;font-weight:800;letter-spacing:.8px;text-transform:uppercase}.ssp__plan-label[_ngcontent-%COMP%]{font-size:12px;font-weight:700;color:var(--ssp-text-dim);text-transform:uppercase;letter-spacing:.8px;margin-bottom:4px}.ssp__plan-price-row[_ngcontent-%COMP%]{display:flex;align-items:baseline;grid-gap:6px;gap:6px}.ssp__plan-price[_ngcontent-%COMP%]{font-size:22px;font-weight:800;color:var(--ssp-text);letter-spacing:-.4px}.ssp__plan-per[_ngcontent-%COMP%]{font-size:11px;color:var(--ssp-text-mute)}.ssp__plan-savings[_ngcontent-%COMP%]{color:var(--ssp-success);font-size:11px;font-weight:700}.ssp__cta[_ngcontent-%COMP%]{width:100%;padding:16px 18px;border:none;border-radius:18px;background:linear-gradient(135deg,var(--ssp-brand-shade),var(--ssp-brand));color:#fff;font-size:15px;font-weight:800;letter-spacing:.2px;cursor:pointer;box-shadow:0 12px 26px var(--ssp-brand-glow),0 2px 6px #00000014;display:flex;align-items:center;justify-content:center;grid-gap:8px;gap:8px;transition:transform .12s ease}.ssp__cta[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px}.ssp__cta[_ngcontent-%COMP%]:active{transform:scale(.98)}.ssp__cta[_ngcontent-%COMP%]:disabled{opacity:.55;box-shadow:none;cursor:not-allowed}.ssp__cta-spinner[_ngcontent-%COMP%]{width:18px;height:18px;border-radius:999px;border:2px solid rgba(255,255,255,.4);border-top-color:#fff;animation:ssp-spin .9s linear infinite}@keyframes ssp-spin{to{transform:rotate(360deg)}}.ssp__fine[_ngcontent-%COMP%]{margin:8px 0 0;text-align:center;color:var(--ssp-text-mute);font-size:11px;line-height:1.4}.ssp__fine--muted[_ngcontent-%COMP%]{opacity:.7;font-style:italic;margin-top:4px}.ssp__restore[_ngcontent-%COMP%]{display:block;margin:6px auto 0;padding:6px 12px;background:transparent;border:none;color:var(--ssp-brand);font-size:12px;font-weight:700;cursor:pointer}.ssp__restore[_ngcontent-%COMP%]:disabled{opacity:.55;cursor:not-allowed}',
                ],
                data: {
                  animation: [
                    (0, l.X$)("fadeSwap", [
                      (0, l.eR)(":enter", [
                        (0, l.oB)({ opacity: 0 }),
                        (0, l.jt)("220ms 60ms ease", (0, l.oB)({ opacity: 1 })),
                      ]),
                      (0, l.eR)(":leave", [
                        (0, l.jt)("160ms ease", (0, l.oB)({ opacity: 0 })),
                      ]),
                    ]),
                  ],
                },
                changeDetection: 0,
              })),
              t
            );
          })(),
        },
      ];
      let S = (() => {
          class t {}
          return (
            (t.ɵfac = function (e) {
              return new (e || t)();
            }),
            (t.ɵmod = h.oAB({ type: t })),
            (t.ɵinj = h.cJS({ imports: [[o.Bz.forChild(U)], o.Bz] })),
            t
          );
        })(),
        E = (() => {
          class t {}
          return (
            (t.ɵfac = function (e) {
              return new (e || t)();
            }),
            (t.ɵmod = h.oAB({ type: t })),
            (t.ɵinj = h.cJS({ imports: [[n.ez, i.u5, a.Pc, r.aw, S]] })),
            t
          );
        })();
    },
  },
]);
