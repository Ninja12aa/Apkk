"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [7651],
  {
    27651: function (t, s, n) {
      (n.r(s),
        n.d(s, {
          SpamShieldSettingsPageModule: function () {
            return q;
          },
        }));
      var e = n(38583),
        i = n(3679),
        o = n(94490),
        a = n(5469),
        l = n(34481),
        r = n(97582),
        c = n(75319),
        d = n(28427),
        p = n(42138),
        _ = n(40620),
        g = n(88720),
        u = n(28407),
        h = n(81635),
        b = n(25942);
      function m(t, s) {
        if (
          (1 & t &&
            (g.TgZ(0, "div", 17),
            g.TgZ(1, "span", 18),
            g._uU(2),
            g.ALo(3, "translate"),
            g.qZA(),
            g.TgZ(4, "span", 19),
            g._uU(5),
            g.qZA(),
            g.qZA()),
          2 & t)
        ) {
          const t = g.oxw(2);
          (g.xp6(2),
            g.hij(
              " ",
              g.lcZ(
                3,
                2,
                "canceled" === t.entitlement.status
                  ? "spam_shield_settings.sub_access_until"
                  : "spam_shield_settings.sub_next_charge",
              ),
              " ",
            ),
            g.xp6(3),
            g.Oqu(t.nextChargeLabel));
        }
      }
      function x(t, s) {
        if (
          (1 & t &&
            (g.TgZ(0, "section", 15),
            g.TgZ(1, "h3", 11),
            g._uU(2),
            g.ALo(3, "translate"),
            g.qZA(),
            g.TgZ(4, "div", 16),
            g.TgZ(5, "div", 17),
            g.TgZ(6, "span", 18),
            g._uU(7),
            g.ALo(8, "translate"),
            g.qZA(),
            g.TgZ(9, "span", 19),
            g._uU(10),
            g.ALo(11, "translate"),
            g.qZA(),
            g.qZA(),
            g.TgZ(12, "div", 17),
            g.TgZ(13, "span", 18),
            g._uU(14),
            g.ALo(15, "translate"),
            g.qZA(),
            g.TgZ(16, "span", 19),
            g._uU(17),
            g.ALo(18, "translate"),
            g.qZA(),
            g.qZA(),
            g.YNc(19, m, 6, 4, "div", 20),
            g.qZA(),
            g.qZA()),
          2 & t)
        ) {
          const t = g.oxw();
          (g.xp6(2),
            g.Oqu(g.lcZ(3, 6, "spam_shield_settings.sub_title")),
            g.xp6(5),
            g.Oqu(g.lcZ(8, 8, "spam_shield_settings.sub_plan")),
            g.xp6(3),
            g.Oqu(g.lcZ(11, 10, t.planLabelKey)),
            g.xp6(4),
            g.Oqu(g.lcZ(15, 12, "spam_shield_settings.sub_status")),
            g.xp6(3),
            g.Oqu(g.lcZ(18, 14, t.statusLabelKey)),
            g.xp6(2),
            g.Q6J("ngIf", t.entitlement.nextChargeAt));
        }
      }
      function f(t, s) {
        if (1 & t) {
          const t = g.EpF();
          (g.TgZ(0, "section", 15),
            g.TgZ(1, "h3", 11),
            g._uU(2),
            g.ALo(3, "translate"),
            g.qZA(),
            g.TgZ(4, "p", 21),
            g._uU(5),
            g.ALo(6, "translate"),
            g.qZA(),
            g.TgZ(7, "button", 22),
            g.NdJ("click", function () {
              return (g.CHM(t), g.oxw().openPaywall());
            }),
            g._UZ(8, "ion-icon", 23),
            g.TgZ(9, "span"),
            g._uU(10),
            g.ALo(11, "translate"),
            g.qZA(),
            g.qZA(),
            g.qZA());
        }
        2 & t &&
          (g.xp6(2),
          g.Oqu(g.lcZ(3, 3, "spam_shield_settings.upsell_title")),
          g.xp6(3),
          g.Oqu(g.lcZ(6, 5, "spam_shield_settings.upsell_hint")),
          g.xp6(5),
          g.Oqu(g.lcZ(11, 7, "spam_shield_settings.upsell_cta")));
      }
      function w(t, s) {
        (1 & t &&
          (g.TgZ(0, "div", 30), g._uU(1), g.ALo(2, "translate"), g.qZA()),
          2 & t &&
            (g.xp6(1),
            g.hij(
              " ",
              g.lcZ(2, 1, "spam_shield_settings.allowed_empty"),
              " ",
            )));
      }
      function Z(t, s) {
        if (1 & t) {
          const t = g.EpF();
          (g.TgZ(0, "li", 33),
            g.TgZ(1, "span", 34),
            g._uU(2),
            g.qZA(),
            g.TgZ(3, "button", 35),
            g.NdJ("click", function () {
              const s = g.CHM(t).$implicit;
              return g.oxw(3).onRemoveAllow(s);
            }),
            g.ALo(4, "translate"),
            g._UZ(5, "ion-icon", 36),
            g.qZA(),
            g.qZA());
        }
        if (2 & t) {
          const t = s.$implicit;
          (g.xp6(2),
            g.Oqu(t.phone),
            g.xp6(1),
            g.uIk(
              "aria-label",
              g.lcZ(4, 2, "spam_shield_settings.allowed_remove"),
            ));
        }
      }
      function v(t, s) {
        if (
          (1 & t && (g.TgZ(0, "ul", 31), g.YNc(1, Z, 6, 4, "li", 32), g.qZA()),
          2 & t)
        ) {
          const t = g.oxw(2);
          (g.xp6(1),
            g.Q6J("ngForOf", t.allowList)("ngForTrackBy", t.trackAllowById));
        }
      }
      function C(t, s) {
        if (1 & t) {
          const t = g.EpF();
          (g.TgZ(0, "section", 10),
            g.TgZ(1, "h3", 11),
            g._uU(2),
            g.ALo(3, "translate"),
            g.qZA(),
            g.TgZ(4, "p", 21),
            g._uU(5),
            g.ALo(6, "translate"),
            g.qZA(),
            g.TgZ(7, "div", 24),
            g.TgZ(8, "input", 25),
            g.NdJ("ngModelChange", function (s) {
              return (g.CHM(t), (g.oxw().allowInput = s));
            })("keydown.enter", function () {
              return (g.CHM(t), g.oxw().onAddAllow());
            }),
            g.ALo(9, "translate"),
            g.qZA(),
            g.TgZ(10, "button", 26),
            g.NdJ("click", function () {
              return (g.CHM(t), g.oxw().onAddAllow());
            }),
            g._UZ(11, "ion-icon", 27),
            g.TgZ(12, "span"),
            g._uU(13),
            g.ALo(14, "translate"),
            g.qZA(),
            g.qZA(),
            g.qZA(),
            g.YNc(15, w, 3, 3, "div", 28),
            g.YNc(16, v, 2, 2, "ul", 29),
            g.qZA());
        }
        if (2 & t) {
          const t = g.oxw();
          (g.xp6(2),
            g.Oqu(g.lcZ(3, 9, "spam_shield_settings.allowed_title")),
            g.xp6(3),
            g.Oqu(g.lcZ(6, 11, "spam_shield_settings.allowed_hint")),
            g.xp6(3),
            g.Q6J("ngModel", t.allowInput)(
              "placeholder",
              g.lcZ(9, 13, "spam_shield_settings.allowed_placeholder"),
            )("disabled", t.isAddingAllow),
            g.xp6(2),
            g.Q6J("disabled", t.isAddingAllow || !t.allowInput),
            g.xp6(3),
            g.Oqu(
              g.lcZ(
                14,
                15,
                t.isAddingAllow
                  ? "spam_shield_settings.allowed_adding"
                  : "spam_shield_settings.allowed_add",
              ),
            ),
            g.xp6(2),
            g.Q6J("ngIf", 0 === t.allowList.length && !t.isLoadingAllow),
            g.xp6(1),
            g.Q6J("ngIf", t.allowList.length > 0));
        }
      }
      const A = function (t) {
        return { date: t };
      };
      function y(t, s) {
        if (1 & t) {
          const t = g.EpF();
          (g.TgZ(0, "section", 10),
            g.TgZ(1, "p", 21),
            g._uU(2),
            g.ALo(3, "translate"),
            g.qZA(),
            g.TgZ(4, "button", 37),
            g.NdJ("click", function () {
              return (g.CHM(t), g.oxw().onReactivate());
            }),
            g._UZ(5, "ion-icon", 38),
            g.TgZ(6, "span"),
            g._uU(7),
            g.ALo(8, "translate"),
            g.qZA(),
            g.qZA(),
            g.qZA());
        }
        if (2 & t) {
          const t = g.oxw();
          (g.xp6(2),
            g.hij(
              " ",
              g.xi3(
                3,
                3,
                "spam_shield_settings.reactivate_hint",
                g.VKq(8, A, t.nextChargeLabel),
              ),
              " ",
            ),
            g.xp6(2),
            g.Q6J("disabled", t.isReactivating),
            g.xp6(3),
            g.Oqu(
              g.lcZ(
                8,
                6,
                t.isReactivating
                  ? "spam_shield_settings.reactivate_processing"
                  : "spam_shield_settings.reactivate_cta",
              ),
            ));
        }
      }
      function O(t, s) {
        if (1 & t) {
          const t = g.EpF();
          (g.TgZ(0, "section", 10),
            g.TgZ(1, "p", 21),
            g._uU(2),
            g.ALo(3, "translate"),
            g.qZA(),
            g.TgZ(4, "button", 22),
            g.NdJ("click", function () {
              return (g.CHM(t), g.oxw().onResubscribe());
            }),
            g._UZ(5, "ion-icon", 23),
            g.TgZ(6, "span"),
            g._uU(7),
            g.ALo(8, "translate"),
            g.qZA(),
            g.qZA(),
            g.qZA());
        }
        2 & t &&
          (g.xp6(2),
          g.Oqu(g.lcZ(3, 2, "spam_shield_settings.resubscribe_hint")),
          g.xp6(5),
          g.Oqu(g.lcZ(8, 4, "spam_shield_settings.resubscribe_cta")));
      }
      function M(t, s) {
        if (1 & t) {
          const t = g.EpF();
          (g.TgZ(0, "section", 10),
            g.TgZ(1, "button", 39),
            g.NdJ("click", function () {
              return (g.CHM(t), g.oxw().onCancelSubscription());
            }),
            g._UZ(2, "ion-icon", 40),
            g.TgZ(3, "span"),
            g._uU(4),
            g.ALo(5, "translate"),
            g.qZA(),
            g.qZA(),
            g.qZA());
        }
        if (2 & t) {
          const t = g.oxw();
          (g.xp6(1),
            g.Q6J("disabled", t.isCanceling),
            g.xp6(3),
            g.Oqu(
              g.lcZ(
                5,
                2,
                t.isCanceling
                  ? "spam_shield_settings.cancel_processing"
                  : t.isPlaySub
                    ? "spam_shield_settings.cancel_cta_play"
                    : "spam_shield_settings.cancel_cta",
              ),
            ));
        }
      }
      const P = [
        {
          path: "",
          component: (() => {
            class t {
              constructor(t, s, n, e, i, o, a, l) {
                ((this.cdr = t),
                  (this.navCtrl = s),
                  (this.toastCtrl = n),
                  (this.alertCtrl = e),
                  (this.translate = i),
                  (this.spam = o),
                  (this.entitlements = a),
                  (this.subscriptionsApi = l),
                  (this.isCanceling = !1),
                  (this.isReactivating = !1),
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
                  (this.allowList = []),
                  (this.allowInput = ""),
                  (this.isLoadingAllow = !1),
                  (this.isAddingAllow = !1),
                  (this.subs = new c.w()));
              }
              ngOnInit() {
                (this.subs.add(
                  this.entitlements.observe("spam_shield").subscribe((t) => {
                    ((this.entitlement = t), this.cdr.markForCheck());
                  }),
                ),
                  this.entitlements.refreshAll(),
                  this.loadAllowList(),
                  p.g
                    .addListener("appStateChange", (t) => {
                      t.isActive && this.entitlements.refreshAll();
                    })
                    .then((t) => {
                      this.resumeListener = t;
                    }));
              }
              ngOnDestroy() {
                var t;
                (this.subs.unsubscribe(),
                  null === (t = this.resumeListener) ||
                    void 0 === t ||
                    t.remove());
              }
              get hasSubscription() {
                return (
                  this.entitlement.entitled ||
                  "canceled" === this.entitlement.status
                );
              }
              get canCancel() {
                return (
                  !!this.entitlement.id &&
                  ("trial" === this.entitlement.status ||
                    "active" === this.entitlement.status ||
                    "past_due" === this.entitlement.status)
                );
              }
              get canReactivate() {
                return (
                  !!this.entitlement.id &&
                  "canceled" === this.entitlement.status &&
                  this.entitlement.entitled
                );
              }
              get mustResubscribe() {
                return (
                  ("canceled" === this.entitlement.status &&
                    !this.entitlement.entitled) ||
                  "expired" === this.entitlement.status
                );
              }
              get planLabelKey() {
                return "annual" === this.entitlement.plan
                  ? "spam_shield_settings.plan_annual"
                  : "spam_shield_settings.plan_monthly";
              }
              get statusLabelKey() {
                return (
                  "spam_shield_settings.sub_status_" +
                  (this.entitlement.status || "none")
                );
              }
              get nextChargeLabel() {
                return this.entitlement.nextChargeAt
                  ? new Date(this.entitlement.nextChargeAt).toLocaleDateString()
                  : "\u2014";
              }
              openPaywall() {
                this.navCtrl.navigateForward("/spam-shield/paywall");
              }
              onCancelSubscription() {
                return (0, r.mG)(this, void 0, void 0, function* () {
                  if (this.canCancel && !this.isCanceling)
                    if ("play" !== this.entitlement.paymentSource)
                      yield (yield this.alertCtrl.create({
                        cssClass: "custom-alert",
                        header: this.translate.instant(
                          "spam_shield_settings.cancel_header",
                        ),
                        message: this.translate.instant(
                          "spam_shield_settings.cancel_msg",
                          { date: this.nextChargeLabel },
                        ),
                        buttons: [
                          {
                            text: this.translate.instant(
                              "spam_shield_settings.cancel_dismiss",
                            ),
                            role: "cancel",
                          },
                          {
                            text: this.translate.instant(
                              "spam_shield_settings.cancel_confirm",
                            ),
                            cssClass: "custom-alert-accept-btn",
                            handler: () => {
                              this.confirmCancel();
                            },
                          },
                        ],
                      })).present();
                    else {
                      const s = this.entitlement.playProductId || "",
                        n = "com.towerelite.recargarapido",
                        e = s
                          ? "https://play.google.com/store/account/subscriptions?sku=" +
                            encodeURIComponent(s) +
                            "&package=" +
                            encodeURIComponent(n)
                          : "https://play.google.com/store/account/subscriptions";
                      try {
                        yield _.h.openUrl({ url: e });
                      } catch (t) {
                        yield d.A.open({
                          url: e,
                          presentationStyle: "popover",
                        });
                      }
                    }
                });
              }
              get isPlaySub() {
                return "play" === this.entitlement.paymentSource;
              }
              confirmCancel() {
                return (0, r.mG)(this, void 0, void 0, function* () {
                  if (this.entitlement.id) {
                    ((this.isCanceling = !0), this.cdr.markForCheck());
                    try {
                      const t = yield this.subscriptionsApi
                        .cancelSubscription(this.entitlement.id)
                        .toPromise();
                      (t &&
                        t.subscription &&
                        this.entitlements.applySubscription(t.subscription),
                        yield this.showToast(
                          "spam_shield_settings.cancel_success",
                          "success",
                        ));
                    } catch (t) {
                      yield this.showToast(
                        "spam_shield_settings.cancel_failed",
                        "danger",
                      );
                    } finally {
                      ((this.isCanceling = !1), this.cdr.markForCheck());
                    }
                  }
                });
              }
              onReactivate() {
                return (0, r.mG)(this, void 0, void 0, function* () {
                  if (
                    this.canReactivate &&
                    !this.isReactivating &&
                    this.entitlement.id
                  ) {
                    ((this.isReactivating = !0), this.cdr.markForCheck());
                    try {
                      const t = yield this.subscriptionsApi
                        .reactivateSubscription(this.entitlement.id)
                        .toPromise();
                      (t &&
                        t.subscription &&
                        this.entitlements.applySubscription(t.subscription),
                        yield this.showToast(
                          "spam_shield_settings.reactivate_success",
                          "success",
                        ));
                    } catch (t) {
                      t && 410 === t.status
                        ? (this.entitlements.refresh("spam_shield"),
                          this.navCtrl.navigateForward("/spam-shield/paywall"))
                        : yield this.showToast(
                            "spam_shield_settings.reactivate_failed",
                            "danger",
                          );
                    } finally {
                      ((this.isReactivating = !1), this.cdr.markForCheck());
                    }
                  }
                });
              }
              onResubscribe() {
                this.navCtrl.navigateForward("/spam-shield/paywall");
              }
              back() {
                this.navCtrl.navigateBack("/spam-shield");
              }
              onOpenSystemSettings() {
                return (0, r.mG)(this, void 0, void 0, function* () {
                  try {
                    yield this.spam.openSettings();
                  } catch (t) {}
                });
              }
              trackAllowById(t, s) {
                return s.id;
              }
              loadAllowList() {
                return (0, r.mG)(this, void 0, void 0, function* () {
                  ((this.isLoadingAllow = !0), this.cdr.markForCheck());
                  try {
                    this.allowList = yield this.spam.listAllowlist();
                  } catch (t) {
                  } finally {
                    ((this.isLoadingAllow = !1), this.cdr.markForCheck());
                  }
                });
              }
              onAddAllow() {
                var t;
                return (0, r.mG)(this, void 0, void 0, function* () {
                  const s = (this.allowInput || "").trim();
                  if (s && !this.isAddingAllow) {
                    ((this.isAddingAllow = !0), this.cdr.markForCheck());
                    try {
                      const t = yield this.spam.addAllowlist(s);
                      ((this.allowList = [t, ...this.allowList]),
                        (this.allowInput = ""),
                        yield this.showToast(
                          "spam_shield_settings.allowed_add_success",
                          "success",
                        ));
                    } catch (n) {
                      const s =
                          null === (t = null == n ? void 0 : n.error) ||
                          void 0 === t
                            ? void 0
                            : t.error,
                        e =
                          "already_allowed" === s
                            ? "spam_shield_settings.allowed_already"
                            : "invalid_phone" === s
                              ? "spam_shield_settings.allowed_invalid"
                              : "spam_shield_settings.allowed_add_failed";
                      yield this.showToast(e, "danger");
                    } finally {
                      ((this.isAddingAllow = !1), this.cdr.markForCheck());
                    }
                  }
                });
              }
              onRemoveAllow(t) {
                return (0, r.mG)(this, void 0, void 0, function* () {
                  try {
                    (yield this.spam.removeAllowlist(t.id),
                      (this.allowList = this.allowList.filter(
                        (s) => s.id !== t.id,
                      )),
                      this.cdr.markForCheck(),
                      yield this.showToast(
                        "spam_shield_settings.allowed_remove_success",
                        "success",
                      ));
                  } catch (s) {
                    yield this.showToast(
                      "spam_shield_settings.allowed_remove_failed",
                      "danger",
                    );
                  }
                });
              }
              showToast(t, s) {
                return (0, r.mG)(this, void 0, void 0, function* () {
                  yield (yield this.toastCtrl.create({
                    message: this.translate.instant(t),
                    duration: 2400,
                    position: "top",
                    color: s,
                  })).present();
                });
              }
            }
            return (
              (t.ɵfac = function (s) {
                return new (s || t)(
                  g.Y36(g.sBO),
                  g.Y36(o.SH),
                  g.Y36(o.yF),
                  g.Y36(o.Br),
                  g.Y36(a.sK),
                  g.Y36(u.W),
                  g.Y36(h.W),
                  g.Y36(b.H),
                );
              }),
              (t.ɵcmp = g.Xpm({
                type: t,
                selectors: [["app-spam-shield-settings"]],
                decls: 27,
                vars: 15,
                consts: [
                  [1, "ion-no-border", "sss-header"],
                  [1, "sss-toolbar"],
                  ["slot", "start"],
                  ["fill", "clear", 1, "sss-back", 3, "click"],
                  ["name", "chevron-back-outline", "slot", "icon-only"],
                  [1, "sss-title"],
                  ["slot", "end"],
                  ["fullscreen", "", 1, "sss-content"],
                  [1, "sss"],
                  ["class", "sss__section sss__section--sub", 4, "ngIf"],
                  [1, "sss__section"],
                  [1, "sss__h3"],
                  ["type", "button", 1, "sss__btn", 3, "click"],
                  ["name", "settings-outline"],
                  ["class", "sss__section", 4, "ngIf"],
                  [1, "sss__section", "sss__section--sub"],
                  [1, "sss__sub-card"],
                  [1, "sss__sub-row"],
                  [1, "sss__sub-key"],
                  [1, "sss__sub-val"],
                  ["class", "sss__sub-row", 4, "ngIf"],
                  [1, "sss__hint"],
                  [
                    "type",
                    "button",
                    1,
                    "sss__btn",
                    "sss__btn--primary",
                    3,
                    "click",
                  ],
                  ["name", "star"],
                  [1, "sss__allow-form"],
                  [
                    "type",
                    "tel",
                    "inputmode",
                    "tel",
                    1,
                    "sss__allow-input",
                    3,
                    "ngModel",
                    "placeholder",
                    "disabled",
                    "ngModelChange",
                    "keydown.enter",
                  ],
                  [
                    "type",
                    "button",
                    1,
                    "sss__btn",
                    "sss__btn--sm",
                    3,
                    "disabled",
                    "click",
                  ],
                  ["name", "add-outline"],
                  ["class", "sss__allow-empty", 4, "ngIf"],
                  ["class", "sss__allow-list", 4, "ngIf"],
                  [1, "sss__allow-empty"],
                  [1, "sss__allow-list"],
                  [
                    "class",
                    "sss__allow-row",
                    4,
                    "ngFor",
                    "ngForOf",
                    "ngForTrackBy",
                  ],
                  [1, "sss__allow-row"],
                  [1, "sss__allow-phone"],
                  ["type", "button", 1, "sss__allow-del", 3, "click"],
                  ["name", "trash-outline"],
                  [
                    "type",
                    "button",
                    1,
                    "sss__btn",
                    "sss__btn--primary",
                    3,
                    "disabled",
                    "click",
                  ],
                  ["name", "refresh-outline"],
                  [
                    "type",
                    "button",
                    1,
                    "sss__btn",
                    "sss__btn--danger",
                    3,
                    "disabled",
                    "click",
                  ],
                  ["name", "close-circle-outline"],
                ],
                template: function (t, s) {
                  (1 & t &&
                    (g.TgZ(0, "ion-header", 0),
                    g.TgZ(1, "ion-toolbar", 1),
                    g.TgZ(2, "ion-buttons", 2),
                    g.TgZ(3, "ion-button", 3),
                    g.NdJ("click", function () {
                      return s.back();
                    }),
                    g._UZ(4, "ion-icon", 4),
                    g.qZA(),
                    g.qZA(),
                    g.TgZ(5, "ion-title", 5),
                    g._uU(6),
                    g.ALo(7, "translate"),
                    g.qZA(),
                    g.TgZ(8, "ion-buttons", 6),
                    g._UZ(9, "ion-button"),
                    g.qZA(),
                    g.qZA(),
                    g.qZA(),
                    g.TgZ(10, "ion-content", 7),
                    g.TgZ(11, "div", 8),
                    g.YNc(12, x, 20, 16, "section", 9),
                    g.YNc(13, f, 12, 9, "section", 9),
                    g.TgZ(14, "section", 10),
                    g.TgZ(15, "h3", 11),
                    g._uU(16),
                    g.ALo(17, "translate"),
                    g.qZA(),
                    g.TgZ(18, "button", 12),
                    g.NdJ("click", function () {
                      return s.onOpenSystemSettings();
                    }),
                    g._UZ(19, "ion-icon", 13),
                    g.TgZ(20, "span"),
                    g._uU(21),
                    g.ALo(22, "translate"),
                    g.qZA(),
                    g.qZA(),
                    g.qZA(),
                    g.YNc(23, C, 17, 17, "section", 14),
                    g.YNc(24, y, 9, 10, "section", 14),
                    g.YNc(25, O, 9, 6, "section", 14),
                    g.YNc(26, M, 6, 4, "section", 14),
                    g.qZA(),
                    g.qZA()),
                    2 & t &&
                      (g.xp6(6),
                      g.Oqu(g.lcZ(7, 9, "spam_shield_settings.header_title")),
                      g.xp6(6),
                      g.Q6J("ngIf", s.hasSubscription),
                      g.xp6(1),
                      g.Q6J("ngIf", !s.hasSubscription),
                      g.xp6(3),
                      g.Oqu(
                        g.lcZ(17, 11, "spam_shield_settings.actions_title"),
                      ),
                      g.xp6(5),
                      g.Oqu(
                        g.lcZ(
                          22,
                          13,
                          "spam_shield_settings.open_system_settings",
                        ),
                      ),
                      g.xp6(2),
                      g.Q6J("ngIf", s.hasSubscription),
                      g.xp6(1),
                      g.Q6J("ngIf", s.canReactivate),
                      g.xp6(1),
                      g.Q6J("ngIf", s.mustResubscribe),
                      g.xp6(1),
                      g.Q6J("ngIf", s.canCancel)));
                },
                directives: [
                  o.Gu,
                  o.sr,
                  o.Sm,
                  o.YG,
                  o.gu,
                  o.wd,
                  o.W2,
                  e.O5,
                  i.Fj,
                  i.JJ,
                  i.On,
                  e.sg,
                ],
                pipes: [a.X$],
                styles: [
                  '@charset "UTF-8";[_nghost-%COMP%]{--ss-bg: #fafbfd;--ss-surface: #ffffff;--ss-border: #E7EBF1;--ss-border-strong: #D7DDE7;--ss-text: #1E1946;--ss-text-dim: rgba(30, 25, 70, .6);--ss-brand: #6466E9;--ss-brand-soft: rgba(100, 102, 233, .1);--ss-danger: #eb445a;--ss-danger-soft: rgba(235, 68, 90, .08);--ss-success: #2dd36f}[_nghost-%COMP%]   ion-header[_ngcontent-%COMP%]{background:var(--ss-bg)}[_nghost-%COMP%]   ion-header[_ngcontent-%COMP%]:after{display:none!important}[_nghost-%COMP%]   ion-toolbar[_ngcontent-%COMP%]{--background: var(--ss-bg);--color: var(--ss-text);--border-color: transparent;--border-width: 0;--min-height: 52px;--padding-top: env(safe-area-inset-top, 0px)}[_nghost-%COMP%]   ion-toolbar[_ngcontent-%COMP%]   ion-title[_ngcontent-%COMP%], [_nghost-%COMP%]   ion-toolbar[_ngcontent-%COMP%]   ion-button[_ngcontent-%COMP%], [_nghost-%COMP%]   ion-toolbar[_ngcontent-%COMP%]   ion-back-button[_ngcontent-%COMP%]{--color: var(--ss-text);color:var(--ss-text)}.sss-title[_ngcontent-%COMP%]{font-weight:800;letter-spacing:.2px;color:var(--ss-text)}.sss-back[_ngcontent-%COMP%]{--color: var(--ss-text)}.sss-content[_ngcontent-%COMP%]{--background: var(--ss-bg);background:var(--ss-bg)}.sss[_ngcontent-%COMP%]{max-width:560px;margin:0 auto}.sss__section[_ngcontent-%COMP%]{margin-bottom:22px}.sss__h3[_ngcontent-%COMP%]{font-size:12px;font-weight:800;letter-spacing:1.4px;text-transform:uppercase;color:var(--ss-text-dim);margin:0 0 6px}.sss__hint[_ngcontent-%COMP%]{font-size:12px;color:var(--ss-text-dim);margin:0 0 12px}.sss__section--sub[_ngcontent-%COMP%]   .sss__h3[_ngcontent-%COMP%]{color:var(--ss-brand)}.sss__sub-card[_ngcontent-%COMP%]{padding:14px 16px;border-radius:16px;background:#ffffff;background:var(--ss-surface, #ffffff);border:1px solid #E7EBF1;border:1px solid var(--ss-border, #E7EBF1);box-shadow:0 2px 8px #1e19460a;margin-bottom:12px}.sss__sub-row[_ngcontent-%COMP%]{display:flex;justify-content:space-between;align-items:baseline;padding:8px 0;border-bottom:1px solid rgba(30,25,70,.06);font-size:13px}.sss__sub-row[_ngcontent-%COMP%]:first-child{padding-top:2px}.sss__sub-row[_ngcontent-%COMP%]:last-child{border-bottom:none;padding-bottom:2px}.sss__sub-key[_ngcontent-%COMP%]{color:#1e194699;color:var(--ss-text-dim, rgba(30, 25, 70, .6));font-weight:600}.sss__sub-val[_ngcontent-%COMP%]{color:#1e1946;color:var(--ss-text, #1E1946);font-weight:700;text-align:right}.sss__radio[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:8px;gap:8px}.sss__radio-opt[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:12px;gap:12px;padding:14px;border-radius:14px;background:var(--ss-surface);border:1px solid var(--ss-border);cursor:pointer;box-shadow:0 2px 6px #1e194608;transition:border-color .12s ease,box-shadow .12s ease}.sss__radio-opt.is-selected[_ngcontent-%COMP%]{border-color:var(--ss-brand);background:var(--ss-brand-soft);box-shadow:0 4px 12px #6466e924}.sss__radio-opt[_ngcontent-%COMP%]   input[type=radio][_ngcontent-%COMP%]{-moz-appearance:none;appearance:none;-webkit-appearance:none;width:20px;height:20px;border-radius:999px;border:2px solid var(--ss-border-strong);margin:0;flex-shrink:0;position:relative;background:#fff}.sss__radio-opt[_ngcontent-%COMP%]   input[type=radio][_ngcontent-%COMP%]:checked{border-color:var(--ss-brand)}.sss__radio-opt[_ngcontent-%COMP%]   input[type=radio][_ngcontent-%COMP%]:checked:after{content:"";position:absolute;inset:3px;border-radius:999px;background:var(--ss-brand)}.sss__radio-label[_ngcontent-%COMP%]{color:var(--ss-text);font-size:14px;font-weight:600}.sss__btn[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:12px;gap:12px;width:100%;padding:14px;background:var(--ss-surface);border:1px solid var(--ss-border);border-radius:14px;color:var(--ss-text);font-size:14px;font-weight:700;cursor:pointer;margin-bottom:8px;box-shadow:0 2px 6px #1e194608;transition:transform .12s ease}.sss__btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:var(--ss-brand)}.sss__btn[_ngcontent-%COMP%]:active{transform:scale(.99)}.sss__btn[_ngcontent-%COMP%]:disabled{opacity:.5}.sss__btn--danger[_ngcontent-%COMP%]{color:#b71c2c;background:var(--ss-danger-soft);border-color:#eb445a47}.sss__btn--danger[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{color:var(--ss-danger)}.sss__btn--primary[_ngcontent-%COMP%]{color:#fff;background:linear-gradient(135deg,var(--ss-brand-shade),var(--ss-brand));border-color:transparent;box-shadow:0 8px 20px var(--ss-brand-glow),0 2px 4px #0000000f}.sss__btn--primary[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{color:#fff}.sss__diag[_ngcontent-%COMP%]{padding:14px;background:var(--ss-surface);border:1px solid var(--ss-border);border-radius:14px;box-shadow:0 2px 6px #1e194608}.sss__diag-row[_ngcontent-%COMP%]{display:flex;justify-content:space-between;grid-gap:12px;gap:12px;padding:6px 0;border-bottom:1px dashed var(--ss-border)}.sss__diag-row[_ngcontent-%COMP%]:last-child{border-bottom:0}.sss__diag-key[_ngcontent-%COMP%]{color:var(--ss-text-dim);font-size:12px;font-family:SFMono-Regular,Menlo,Consolas,monospace}.sss__diag-value[_ngcontent-%COMP%]{color:var(--ss-text);font-size:12px;font-family:SFMono-Regular,Menlo,Consolas,monospace;text-align:right;overflow:hidden;text-overflow:ellipsis;max-width:60%}.sss__fine[_ngcontent-%COMP%]{margin:22px 0 0;text-align:center;color:var(--ss-text-dim);font-size:11px;line-height:1.5;padding:0 8px}.sss__allow-form[_ngcontent-%COMP%]{display:flex;grid-gap:8px;gap:8px;margin:8px 0 10px}.sss__allow-input[_ngcontent-%COMP%]{flex:1 1 auto;padding:10px 12px;border:1px solid var(--ss-border);border-radius:10px;font-size:14px;background:var(--ss-bg);color:var(--ss-text)}.sss__allow-input[_ngcontent-%COMP%]:focus{outline:none;border-color:var(--ss-brand)}.sss__allow-input[_ngcontent-%COMP%]:disabled{opacity:.6}.sss__btn--sm[_ngcontent-%COMP%]{flex:0 0 auto;padding:10px 14px;font-size:13px}.sss__allow-empty[_ngcontent-%COMP%]{padding:10px 0;color:var(--ss-text-dim);font-size:12px;text-align:center}.sss__allow-list[_ngcontent-%COMP%]{list-style:none;padding:0;margin:4px 0 0;border-top:1px solid var(--ss-border)}.sss__allow-row[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;padding:10px 2px;border-bottom:1px solid var(--ss-border)}.sss__allow-phone[_ngcontent-%COMP%]{font-size:14px;color:var(--ss-text);font-family:SFMono-Regular,Menlo,Consolas,monospace}.sss__allow-del[_ngcontent-%COMP%]{background:transparent;border:none;color:var(--ss-text-dim);padding:6px 8px;cursor:pointer}.sss__allow-del[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px}.sss__allow-del[_ngcontent-%COMP%]:hover{color:var(--ss-warn)}',
                ],
                changeDetection: 0,
              })),
              t
            );
          })(),
        },
      ];
      let k = (() => {
          class t {}
          return (
            (t.ɵfac = function (s) {
              return new (s || t)();
            }),
            (t.ɵmod = g.oAB({ type: t })),
            (t.ɵinj = g.cJS({ imports: [[l.Bz.forChild(P)], l.Bz] })),
            t
          );
        })(),
        q = (() => {
          class t {}
          return (
            (t.ɵfac = function (s) {
              return new (s || t)();
            }),
            (t.ɵmod = g.oAB({ type: t })),
            (t.ɵinj = g.cJS({ imports: [[e.ez, i.u5, o.Pc, a.aw, k]] })),
            t
          );
        })();
    },
  },
]);
