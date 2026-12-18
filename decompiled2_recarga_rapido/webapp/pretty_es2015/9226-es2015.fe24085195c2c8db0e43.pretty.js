"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [9226],
  {
    49226: function (t, s, n) {
      (n.r(s),
        n.d(s, {
          SpamShieldPageModule: function () {
            return B;
          },
        }));
      var e = n(38583),
        i = n(3679),
        a = n(94490),
        o = n(5469),
        r = n(34481),
        c = n(97582),
        d = n(68384),
        l = n(28427),
        p = n(40620),
        _ = n(42138),
        g = n(75319),
        u = n(88720),
        h = n(28407),
        x = n(81635);
      function m(t, s) {
        (1 & t &&
          (u.TgZ(0, "div", 12),
          u.TgZ(1, "div", 13),
          u._UZ(2, "ion-icon", 14),
          u.qZA(),
          u.TgZ(3, "div", 15),
          u._uU(4),
          u.ALo(5, "translate"),
          u.qZA(),
          u.TgZ(6, "div", 16),
          u._uU(7),
          u.ALo(8, "translate"),
          u.qZA(),
          u.qZA()),
          2 & t &&
            (u.xp6(4),
            u.Oqu(u.lcZ(5, 2, "spam_shield.hero_title")),
            u.xp6(3),
            u.Oqu(u.lcZ(8, 4, "spam_shield.hero_sub"))));
      }
      function b(t, s) {
        (1 & t &&
          (u.TgZ(0, "div", 33),
          u._UZ(1, "ion-skeleton-text", 34),
          u.TgZ(2, "div", 35),
          u._UZ(3, "ion-skeleton-text", 36),
          u._UZ(4, "ion-skeleton-text", 37),
          u.qZA(),
          u.qZA()),
          2 & t &&
            (u.xp6(1),
            u.Q6J("animated", !0),
            u.xp6(2),
            u.Q6J("animated", !0),
            u.xp6(1),
            u.Q6J("animated", !0)));
      }
      const f = function () {
        return [0, 1];
      };
      function k(t, s) {
        (1 & t &&
          (u.ynx(0),
          u.TgZ(1, "div", 17),
          u._UZ(2, "ion-skeleton-text", 18),
          u._UZ(3, "ion-skeleton-text", 19),
          u._UZ(4, "ion-skeleton-text", 20),
          u._UZ(5, "ion-skeleton-text", 21),
          u.qZA(),
          u.TgZ(6, "div", 22),
          u._UZ(7, "ion-skeleton-text", 23),
          u.qZA(),
          u.TgZ(8, "div", 24),
          u.TgZ(9, "div", 25),
          u._UZ(10, "ion-skeleton-text", 26),
          u._UZ(11, "ion-skeleton-text", 27),
          u.qZA(),
          u.TgZ(12, "div", 28),
          u._UZ(13, "ion-skeleton-text", 29),
          u.qZA(),
          u.qZA(),
          u._UZ(14, "ion-skeleton-text", 30),
          u.TgZ(15, "div", 31),
          u.YNc(16, b, 5, 3, "div", 32),
          u.qZA(),
          u.BQk()),
          2 & t &&
            (u.xp6(2),
            u.Q6J("animated", !0),
            u.xp6(1),
            u.Q6J("animated", !0),
            u.xp6(1),
            u.Q6J("animated", !0),
            u.xp6(1),
            u.Q6J("animated", !0),
            u.xp6(2),
            u.Q6J("animated", !0),
            u.xp6(3),
            u.Q6J("animated", !0),
            u.xp6(1),
            u.Q6J("animated", !0),
            u.xp6(2),
            u.Q6J("animated", !0),
            u.xp6(1),
            u.Q6J("animated", !0),
            u.xp6(2),
            u.Q6J("ngForOf", u.DdM(10, f))));
      }
      function C(t, s) {
        1 & t && u._UZ(0, "ion-icon", 58);
      }
      function P(t, s) {
        1 & t && u._UZ(0, "ion-icon", 59);
      }
      function O(t, s) {
        1 & t && u._UZ(0, "ion-icon", 60);
      }
      const w = function (t) {
        return { date: t };
      };
      function Z(t, s) {
        if (
          (1 & t &&
            (u.TgZ(0, "span"), u._uU(1), u.ALo(2, "translate"), u.qZA()),
          2 & t)
        ) {
          const t = u.oxw(3);
          (u.xp6(1),
            u.Oqu(
              u.xi3(
                2,
                1,
                "spam_shield.pill_paused",
                u.VKq(4, w, t.pausedResumeShortLabel),
              ),
            ));
        }
      }
      const v = function (t) {
        return { days: t };
      };
      function M(t, s) {
        if (
          (1 & t &&
            (u.TgZ(0, "span"), u._uU(1), u.ALo(2, "translate"), u.qZA()),
          2 & t)
        ) {
          const t = u.oxw(3);
          (u.xp6(1),
            u.Oqu(
              u.xi3(
                2,
                1,
                "spam_shield.pill_trial",
                u.VKq(4, v, t.trialDaysLeft),
              ),
            ));
        }
      }
      function y(t, s) {
        if (
          (1 & t &&
            (u.TgZ(0, "span"), u._uU(1), u.ALo(2, "translate"), u.qZA()),
          2 & t)
        ) {
          const t = u.oxw(3);
          (u.xp6(1),
            u.Oqu(
              u.xi3(
                2,
                1,
                "spam_shield.pill_canceled",
                u.VKq(4, w, t.nextChargeShortLabel),
              ),
            ));
        }
      }
      function A(t, s) {
        (1 & t && (u.TgZ(0, "span"), u._uU(1), u.ALo(2, "translate"), u.qZA()),
          2 & t && (u.xp6(1), u.Oqu(u.lcZ(2, 1, "spam_shield.pill_premium"))));
      }
      function q(t, s) {
        if (
          (1 & t &&
            (u.TgZ(0, "div", 22),
            u.TgZ(1, "div", 53),
            u.YNc(2, C, 1, 0, "ion-icon", 54),
            u.YNc(3, P, 1, 0, "ion-icon", 55),
            u.YNc(4, O, 1, 0, "ion-icon", 56),
            u.YNc(5, Z, 3, 6, "span", 57),
            u.YNc(6, M, 3, 6, "span", 57),
            u.YNc(7, y, 3, 6, "span", 57),
            u.YNc(8, A, 3, 3, "span", 57),
            u.qZA(),
            u.qZA()),
          2 & t)
        ) {
          const t = u.oxw(2);
          (u.xp6(1),
            u.ekj("ss__premium-pill--canceled", t.isCanceled)(
              "ss__premium-pill--paused",
              t.isPaused,
            ),
            u.xp6(1),
            u.Q6J("ngIf", t.isPaused),
            u.xp6(1),
            u.Q6J("ngIf", t.isCanceled && !t.isPaused),
            u.xp6(1),
            u.Q6J("ngIf", !t.isCanceled && !t.isPaused),
            u.xp6(1),
            u.Q6J("ngIf", t.isPaused),
            u.xp6(1),
            u.Q6J("ngIf", t.isTrial && !t.isPaused),
            u.xp6(1),
            u.Q6J("ngIf", t.isCanceled && !t.isPaused),
            u.xp6(1),
            u.Q6J("ngIf", !t.isTrial && !t.isCanceled && !t.isPaused));
        }
      }
      function T(t, s) {
        1 & t && u._UZ(0, "ion-icon", 64);
      }
      function U(t, s) {
        1 & t && u._UZ(0, "span", 65);
      }
      function J(t, s) {
        if (1 & t) {
          const t = u.EpF();
          (u.TgZ(0, "button", 61),
            u.NdJ("click", function () {
              return (u.CHM(t), u.oxw(2).onEnableTap());
            }),
            u.YNc(1, T, 1, 0, "ion-icon", 62),
            u.YNc(2, U, 1, 0, "span", 63),
            u.TgZ(3, "span"),
            u._uU(4),
            u.ALo(5, "translate"),
            u.qZA(),
            u.qZA());
        }
        if (2 & t) {
          const t = u.oxw(2);
          (u.Q6J("disabled", t.isBusy),
            u.xp6(1),
            u.Q6J("ngIf", !t.isBusy),
            u.xp6(1),
            u.Q6J("ngIf", t.isBusy),
            u.xp6(2),
            u.Oqu(
              u.lcZ(
                5,
                4,
                t.isBusy
                  ? "spam_shield.enable_processing"
                  : "spam_shield.enable_cta",
              ),
            ));
        }
      }
      function I(t, s) {
        if (1 & t) {
          const t = u.EpF();
          (u.YNc(0, q, 9, 11, "div", 38),
            u.TgZ(1, "div", 39),
            u.TgZ(2, "div", 25),
            u.TgZ(3, "div", 40),
            u._uU(4),
            u.qZA(),
            u.TgZ(5, "div", 41),
            u._uU(6),
            u.ALo(7, "translate"),
            u.qZA(),
            u.qZA(),
            u.TgZ(8, "div", 28),
            u.TgZ(9, "button", 42),
            u.NdJ("click", function () {
              return (u.CHM(t), u.oxw().onToggleTap());
            }),
            u.TgZ(10, "span", 43),
            u.TgZ(11, "span", 44),
            u._uU(12),
            u.ALo(13, "translate"),
            u.qZA(),
            u._UZ(14, "span", 45),
            u.qZA(),
            u.qZA(),
            u.qZA(),
            u.qZA(),
            u.YNc(15, J, 6, 6, "button", 46),
            u.TgZ(16, "div", 31),
            u.TgZ(17, "button", 47),
            u.NdJ("click", function () {
              return (u.CHM(t), u.oxw().openHistory());
            }),
            u._UZ(18, "ion-icon", 48),
            u.TgZ(19, "div", 35),
            u.TgZ(20, "span", 49),
            u._uU(21),
            u.ALo(22, "translate"),
            u.qZA(),
            u.TgZ(23, "span", 50),
            u._uU(24),
            u.ALo(25, "translate"),
            u.qZA(),
            u.qZA(),
            u._UZ(26, "ion-icon", 51),
            u.qZA(),
            u.TgZ(27, "button", 47),
            u.NdJ("click", function () {
              u.CHM(t);
              const s = u.oxw();
              return s.isPlaySub
                ? s.openManageSubscription()
                : s.openSettingsPage();
            }),
            u._UZ(28, "ion-icon", 52),
            u.TgZ(29, "div", 35),
            u.TgZ(30, "span", 49),
            u._uU(31),
            u.ALo(32, "translate"),
            u.qZA(),
            u.TgZ(33, "span", 50),
            u._uU(34),
            u.ALo(35, "translate"),
            u.qZA(),
            u.qZA(),
            u._UZ(36, "ion-icon", 51),
            u.qZA(),
            u.qZA());
        }
        if (2 & t) {
          const t = u.oxw();
          (u.Q6J("ngIf", t.isPremium),
            u.xp6(4),
            u.Oqu(t.blockedCount30d),
            u.xp6(2),
            u.Oqu(u.lcZ(7, 14, "spam_shield.stat_blocked_30d")),
            u.xp6(3),
            u.ekj("ss__switch--on", "enabled" === t.status),
            u.Q6J("disabled", t.isBusy),
            u.uIk("aria-checked", "enabled" === t.status),
            u.xp6(3),
            u.hij(" ", u.lcZ(13, 16, "spam_shield.status_" + t.status), " "),
            u.xp6(3),
            u.Q6J("ngIf", "enabled" !== t.status),
            u.xp6(6),
            u.Oqu(u.lcZ(22, 18, "spam_shield.card_history")),
            u.xp6(3),
            u.Oqu(u.lcZ(25, 20, "spam_shield.card_history_sub")),
            u.xp6(4),
            u.Q6J("name", t.isPlaySub ? "card-outline" : "options-outline"),
            u.xp6(3),
            u.Oqu(
              u.lcZ(
                32,
                22,
                t.isPlaySub
                  ? "spam_shield.card_manage"
                  : "spam_shield.card_settings",
              ),
            ),
            u.xp6(3),
            u.Oqu(
              u.lcZ(
                35,
                24,
                t.isPlaySub
                  ? "spam_shield.card_manage_sub"
                  : "spam_shield.card_settings_sub",
              ),
            ));
        }
      }
      const S = [
        {
          path: "",
          component: (() => {
            class t {
              constructor(t, s, n, e, i, a, o, r) {
                ((this.spam = t),
                  (this.cdr = s),
                  (this.navCtrl = n),
                  (this.toastCtrl = e),
                  (this.alertCtrl = i),
                  (this.translate = a),
                  (this.entitlements = o),
                  (this.ngZone = r),
                  (this.status = "unknown"),
                  (this.blockedCount30d = 0),
                  (this.isBusy = !1),
                  (this.isCheckingEntitlement = !0),
                  (this.checkStart = 0),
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
                  (this.subs = new g.w()));
              }
              ngOnInit() {
                (this.subs.add(
                  this.spam.status$.subscribe((t) => {
                    ((this.status = t), this.cdr.markForCheck());
                  }),
                ),
                  this.subs.add(
                    this.spam.blockedCount30d$.subscribe((t) => {
                      ((this.blockedCount30d = t), this.cdr.markForCheck());
                    }),
                  ),
                  this.subs.add(
                    this.entitlements.observe("spam_shield").subscribe((t) => {
                      ((this.entitlement = t), this.cdr.markForCheck());
                    }),
                  ),
                  (this.checkStart = Date.now()),
                  this.spam.refreshStatus(),
                  this.spam.refreshBlockedCount(),
                  this.entitlements.refresh("spam_shield").then(() => {
                    const t = this.entitlements.get("spam_shield");
                    t.entitled || "paused" === t.status
                      ? this.revealHub()
                      : this.navCtrl.navigateRoot("/spam-shield/paywall");
                  }),
                  _.g
                    .addListener("appStateChange", (t) => {
                      t.isActive &&
                        this.ngZone.run(() => {
                          (this.spam.refreshStatus(),
                            this.entitlements.refresh("spam_shield"),
                            setTimeout(() => {
                              this.ngZone.run(() => {
                                this.entitlements.refresh("spam_shield");
                              });
                            }, 4e3));
                        });
                    })
                    .then((t) => {
                      this.resumeListener = t;
                    }));
              }
              revealHub() {
                const s = Date.now() - this.checkStart,
                  n = t.MIN_SKELETON_MS - s;
                n > 0
                  ? setTimeout(() => {
                      ((this.isCheckingEntitlement = !1),
                        this.cdr.markForCheck());
                    }, n)
                  : ((this.isCheckingEntitlement = !1),
                    this.cdr.markForCheck());
              }
              ngOnDestroy() {
                var t;
                (this.subs.unsubscribe(),
                  null === (t = this.resumeListener) ||
                    void 0 === t ||
                    t.remove());
              }
              onToggleTap() {
                return (0, c.mG)(this, void 0, void 0, function* () {
                  if (!this.isBusy) {
                    ((this.isBusy = !0), this.cdr.markForCheck());
                    try {
                      "enabled" === this.status ||
                      "ios" === d.Capacitor.getPlatform()
                        ? yield this.spam.openSettings()
                        : (yield this.spam.requestEnable()).granted
                          ? (yield this.spam.refreshBlocklist(),
                            yield this.showToast(
                              "spam_shield.enable_success",
                              "success",
                            ))
                          : yield this.showPermissionDeniedAlert();
                    } finally {
                      ((this.isBusy = !1), this.cdr.markForCheck());
                    }
                  }
                });
              }
              back() {
                this.navCtrl.navigateBack("/home");
              }
              onEnableTap() {
                return (0, c.mG)(this, void 0, void 0, function* () {
                  if (!this.isBusy) {
                    ((this.isBusy = !0), this.cdr.markForCheck());
                    try {
                      (yield this.spam.requestEnable()).granted
                        ? (yield this.spam.refreshBlocklist(),
                          yield this.showToast(
                            "spam_shield.enable_success",
                            "success",
                          ))
                        : yield this.showPermissionDeniedAlert();
                    } finally {
                      ((this.isBusy = !1), this.cdr.markForCheck());
                    }
                  }
                });
              }
              openHistory() {
                this.navCtrl.navigateForward("/spam-shield/history");
              }
              openSettingsPage() {
                this.navCtrl.navigateForward("/spam-shield/settings");
              }
              get isPlaySub() {
                return "play" === this.entitlement.paymentSource;
              }
              openManageSubscription() {
                return (0, c.mG)(this, void 0, void 0, function* () {
                  const t = this.entitlement.playProductId || "",
                    s = t
                      ? "https://play.google.com/store/account/subscriptions?sku=" +
                        encodeURIComponent(t) +
                        "&package=" +
                        encodeURIComponent("com.towerelite.recargarapido")
                      : "https://play.google.com/store/account/subscriptions";
                  try {
                    yield p.h.openUrl({ url: s });
                  } catch (n) {
                    yield l.A.open({ url: s, presentationStyle: "popover" });
                  }
                });
              }
              get isPremium() {
                return (
                  this.entitlement.entitled ||
                  "paused" === this.entitlement.status
                );
              }
              get isTrial() {
                return "trial" === this.entitlement.status;
              }
              get isCanceled() {
                return "canceled" === this.entitlement.status;
              }
              get isPaused() {
                return "paused" === this.entitlement.status;
              }
              get trialDaysLeft() {
                return this.entitlements.trialDaysLeft("spam_shield");
              }
              get nextChargeShortLabel() {
                if (!this.entitlement.nextChargeAt) return "";
                const t = new Date(this.entitlement.nextChargeAt);
                return t.getMonth() + 1 + "/" + t.getDate();
              }
              get pausedResumeShortLabel() {
                if (!this.entitlement.pausedResumeAt) return "";
                const t = new Date(this.entitlement.pausedResumeAt);
                return t.getMonth() + 1 + "/" + t.getDate();
              }
              showPermissionDeniedAlert() {
                return (0, c.mG)(this, void 0, void 0, function* () {
                  const t =
                    "ios" === d.Capacitor.getPlatform()
                      ? "spam_shield.permission_denied_ios"
                      : "spam_shield.permission_denied_android";
                  yield (yield this.alertCtrl.create({
                    header: this.translate.instant(
                      "spam_shield.permission_denied_title",
                    ),
                    message: this.translate.instant(t),
                    buttons: [
                      this.translate.instant(
                        "spam_shield.permission_denied_dismiss",
                      ),
                    ],
                  })).present();
                });
              }
              showToast(t, s) {
                return (0, c.mG)(this, void 0, void 0, function* () {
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
              (t.MIN_SKELETON_MS = 350),
              (t.ɵfac = function (s) {
                return new (s || t)(
                  u.Y36(h.W),
                  u.Y36(u.sBO),
                  u.Y36(a.SH),
                  u.Y36(a.yF),
                  u.Y36(a.Br),
                  u.Y36(o.sK),
                  u.Y36(x.W),
                  u.Y36(u.R0b),
                );
              }),
              (t.ɵcmp = u.Xpm({
                type: t,
                selectors: [["app-spam-shield"]],
                decls: 16,
                vars: 6,
                consts: [
                  [1, "ion-no-border", "ss-header"],
                  [1, "ss-toolbar"],
                  ["slot", "start"],
                  ["fill", "clear", 1, "ss-back", 3, "click"],
                  ["name", "chevron-back-outline", "slot", "icon-only"],
                  [1, "ss-title"],
                  ["slot", "end"],
                  ["fullscreen", "", 1, "ss-content"],
                  [1, "ss"],
                  ["class", "ss__hero", 4, "ngIf"],
                  [4, "ngIf", "ngIfElse"],
                  ["hubReady", ""],
                  [1, "ss__hero"],
                  [1, "ss__hero-icon"],
                  ["src", "assets/imgs/spam-shield/call-block.svg"],
                  [1, "ss__hero-title"],
                  [1, "ss__hero-sub"],
                  ["aria-hidden", "true", 1, "ss__hero", "ss__hero--skeleton"],
                  [1, "ss__sk-hero-icon", 3, "animated"],
                  [1, "ss__sk-hero-title", 3, "animated"],
                  [1, "ss__sk-hero-sub", 3, "animated"],
                  [1, "ss__sk-hero-sub", "ss__sk-hero-sub--2", 3, "animated"],
                  [1, "ss__status-row"],
                  [1, "ss__sk-pill", "ss__sk-pill--premium", 3, "animated"],
                  [1, "ss__panel", "ss__panel--skeleton"],
                  [1, "ss__panel-metric"],
                  [1, "ss__sk-value", 3, "animated"],
                  [1, "ss__sk-label", 3, "animated"],
                  [1, "ss__panel-chips"],
                  [1, "ss__sk-switch", 3, "animated"],
                  ["aria-hidden", "true", 1, "ss__sk-cta", 3, "animated"],
                  [1, "ss__cards"],
                  [
                    "class",
                    "ss__card ss__card--skeleton",
                    4,
                    "ngFor",
                    "ngForOf",
                  ],
                  [1, "ss__card", "ss__card--skeleton"],
                  [1, "ss__sk-card-icon", 3, "animated"],
                  [1, "ss__card-body"],
                  [1, "ss__sk-card-title", 3, "animated"],
                  [1, "ss__sk-card-sub", 3, "animated"],
                  ["class", "ss__status-row", 4, "ngIf"],
                  [1, "ss__panel"],
                  [1, "ss__panel-value"],
                  [1, "ss__panel-label"],
                  [
                    "type",
                    "button",
                    "role",
                    "switch",
                    1,
                    "ss__switch",
                    3,
                    "disabled",
                    "click",
                  ],
                  [1, "ss__switch-track"],
                  [1, "ss__switch-label"],
                  [1, "ss__switch-knob"],
                  [
                    "class",
                    "ss__cta",
                    "type",
                    "button",
                    3,
                    "disabled",
                    "click",
                    4,
                    "ngIf",
                  ],
                  ["type", "button", 1, "ss__card", 3, "click"],
                  ["name", "list-outline", 1, "ss__card-icon"],
                  [1, "ss__card-title"],
                  [1, "ss__card-sub"],
                  ["name", "chevron-forward", 1, "ss__card-chev"],
                  [1, "ss__card-icon", 3, "name"],
                  [1, "ss__premium-pill"],
                  ["name", "pause-circle-outline", 4, "ngIf"],
                  ["name", "time-outline", 4, "ngIf"],
                  ["name", "star", 4, "ngIf"],
                  [4, "ngIf"],
                  ["name", "pause-circle-outline"],
                  ["name", "time-outline"],
                  ["name", "star"],
                  ["type", "button", 1, "ss__cta", 3, "disabled", "click"],
                  ["name", "power", 4, "ngIf"],
                  ["class", "ss__cta-spinner", 4, "ngIf"],
                  ["name", "power"],
                  [1, "ss__cta-spinner"],
                ],
                template: function (t, s) {
                  if (
                    (1 & t &&
                      (u.TgZ(0, "ion-header", 0),
                      u.TgZ(1, "ion-toolbar", 1),
                      u.TgZ(2, "ion-buttons", 2),
                      u.TgZ(3, "ion-button", 3),
                      u.NdJ("click", function () {
                        return s.back();
                      }),
                      u._UZ(4, "ion-icon", 4),
                      u.qZA(),
                      u.qZA(),
                      u.TgZ(5, "ion-title", 5),
                      u._uU(6),
                      u.ALo(7, "translate"),
                      u.qZA(),
                      u.TgZ(8, "ion-buttons", 6),
                      u._UZ(9, "ion-button"),
                      u.qZA(),
                      u.qZA(),
                      u.qZA(),
                      u.TgZ(10, "ion-content", 7),
                      u.TgZ(11, "div", 8),
                      u.YNc(12, m, 9, 6, "div", 9),
                      u.YNc(13, k, 17, 11, "ng-container", 10),
                      u.YNc(14, I, 37, 26, "ng-template", null, 11, u.W1O),
                      u.qZA(),
                      u.qZA()),
                    2 & t)
                  ) {
                    const t = u.MAs(15);
                    (u.xp6(6),
                      u.Oqu(u.lcZ(7, 4, "spam_shield.header_title")),
                      u.xp6(6),
                      u.Q6J("ngIf", !s.isCheckingEntitlement),
                      u.xp6(1),
                      u.Q6J("ngIf", s.isCheckingEntitlement)("ngIfElse", t));
                  }
                },
                directives: [
                  a.Gu,
                  a.sr,
                  a.Sm,
                  a.YG,
                  a.gu,
                  a.wd,
                  a.W2,
                  e.O5,
                  a.CK,
                  e.sg,
                ],
                pipes: [o.X$],
                styles: [
                  '@charset "UTF-8";[_nghost-%COMP%]{--ss-bg: #fafbfd;--ss-surface: #ffffff;--ss-border: #E7EBF1;--ss-border-strong: #D7DDE7;--ss-text: #1E1946;--ss-text-dim: rgba(30, 25, 70, .6);--ss-brand: #6466E9;--ss-brand-shade: #585acd;--ss-brand-glow: rgba(100, 102, 233, .28);--ss-brand-soft: rgba(100, 102, 233, .1);--ss-success: #2dd36f;--ss-warn: #f0a500;--ss-danger: #eb445a;--ss-gold: #E9B84B}[_nghost-%COMP%]   ion-header[_ngcontent-%COMP%]{background:var(--ss-bg)}[_nghost-%COMP%]   ion-header[_ngcontent-%COMP%]:after{display:none!important}[_nghost-%COMP%]   ion-toolbar[_ngcontent-%COMP%]{--background: var(--ss-bg);--color: var(--ss-text);--border-color: transparent;--border-width: 0;--min-height: 52px;--padding-top: env(safe-area-inset-top, 0px)}[_nghost-%COMP%]   ion-toolbar[_ngcontent-%COMP%]   ion-title[_ngcontent-%COMP%], [_nghost-%COMP%]   ion-toolbar[_ngcontent-%COMP%]   ion-button[_ngcontent-%COMP%], [_nghost-%COMP%]   ion-toolbar[_ngcontent-%COMP%]   ion-back-button[_ngcontent-%COMP%]{--color: var(--ss-text);color:var(--ss-text)}.ss-title[_ngcontent-%COMP%]{font-weight:800;letter-spacing:.2px;color:var(--ss-text)}.ss-back[_ngcontent-%COMP%]{--color: var(--ss-text)}.ss-content[_ngcontent-%COMP%]{--background: var(--ss-bg);background:var(--ss-bg)}.ss[_ngcontent-%COMP%]{max-width:560px;margin:0 auto}.ss__hero[_ngcontent-%COMP%]{text-align:center;padding:8px 0 12px}.ss__hero-icon[_ngcontent-%COMP%]{width:84px;height:84px;margin:0 auto 12px;border-radius:26px;background:linear-gradient(135deg,rgba(100,102,233,.12),rgba(100,102,233,.04));border:1px solid rgba(100,102,233,.22);display:flex;align-items:center;justify-content:center;position:relative;isolation:isolate;box-shadow:0 12px 28px var(--ss-brand-glow),0 2px 6px #0000000a}.ss__hero-icon[_ngcontent-%COMP%]:before{content:"";position:absolute;inset:-30%;background:radial-gradient(circle,rgba(100,102,233,.2) 0%,transparent 65%);z-index:-1;pointer-events:none}.ss__hero-icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:40px;color:var(--ss-brand)}.ss__hero-title[_ngcontent-%COMP%]{font-size:22px;font-weight:800;letter-spacing:-.3px;color:var(--ss-text);margin-bottom:6px}.ss__hero-sub[_ngcontent-%COMP%]{font-size:13px;color:var(--ss-text-dim);line-height:1.5;max-width:320px;margin:0 auto}.ss__panel[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:14px;gap:14px;padding:18px 16px;margin:4px 0 18px;border-radius:20px;background:var(--ss-surface);border:1px solid var(--ss-border);box-shadow:0 4px 14px #1e19460f}.ss__panel-metric[_ngcontent-%COMP%]{flex:1;min-width:0}.ss__panel-value[_ngcontent-%COMP%]{font-size:34px;font-weight:800;letter-spacing:-.6px;line-height:1;color:var(--ss-text);margin-bottom:6px}.ss__panel-label[_ngcontent-%COMP%]{font-size:11px;color:var(--ss-text-dim);text-transform:uppercase;letter-spacing:1px;font-weight:700}.ss__panel-chips[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:flex-end;grid-gap:6px;gap:6px;flex-shrink:0}.ss__status-row[_ngcontent-%COMP%]{display:flex;justify-content:center;margin-bottom:10px}@media (max-width: 359px){.ss__panel[_ngcontent-%COMP%]{flex-direction:column;align-items:flex-start;grid-gap:12px;gap:12px}.ss__panel-chips[_ngcontent-%COMP%]{align-items:flex-start;flex-direction:row;flex-wrap:wrap}}.ss__premium-pill[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:6px;gap:6px;padding:6px 10px;border-radius:999px;background:linear-gradient(135deg,var(--ss-brand-shade),var(--ss-brand));color:#fff;font-size:11px;font-weight:700;letter-spacing:.4px;box-shadow:0 4px 12px var(--ss-brand-glow);white-space:nowrap}.ss__premium-pill[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:12px;color:var(--ss-gold)}.ss__premium-pill--canceled[_ngcontent-%COMP%]{background:var(--ss-bg);color:var(--ss-text-dim);border:1px solid var(--ss-border);box-shadow:none}.ss__premium-pill--canceled[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{color:var(--ss-warn)}.ss__premium-pill--paused[_ngcontent-%COMP%]{background:var(--ss-bg);color:var(--ss-text-dim);border:1px solid var(--ss-border);box-shadow:none}.ss__premium-pill--paused[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{color:var(--ss-brand)}.ss__status-pill[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:6px;gap:6px;padding:6px 10px;border-radius:999px;background:var(--ss-bg);border:1px solid var(--ss-border);font-size:11px;font-weight:700;letter-spacing:.4px;text-transform:uppercase;color:var(--ss-text-dim);white-space:nowrap}.ss__status-dot[_ngcontent-%COMP%]{width:8px;height:8px;border-radius:999px;background:#cbd2dc}.ss__status-pill[data-status=enabled][_ngcontent-%COMP%]{border-color:#2dd36f59;background:rgba(45,211,111,.1);color:#1a8c48}.ss__status-pill[data-status=enabled][_ngcontent-%COMP%]   .ss__status-dot[_ngcontent-%COMP%]{background:var(--ss-success);box-shadow:0 0 0 3px #2dd36f2e}.ss__status-pill[data-status=disabled][_ngcontent-%COMP%]{border-color:#f0a50059;background:rgba(240,165,0,.1);color:#8a5a00}.ss__status-pill[data-status=disabled][_ngcontent-%COMP%]   .ss__status-dot[_ngcontent-%COMP%]{background:var(--ss-warn)}.ss__switch[_ngcontent-%COMP%]{position:relative;width:60px;height:28px;background:transparent;border:none;padding:0;cursor:pointer;flex-shrink:0}.ss__switch[disabled][_ngcontent-%COMP%]{opacity:.5;cursor:not-allowed}.ss__switch-track[_ngcontent-%COMP%]{position:relative;display:block;width:100%;height:100%;border-radius:999px;background:#cbd2dc;transition:background .18s ease;overflow:hidden}.ss__switch-label[_ngcontent-%COMP%]{position:absolute;top:0;bottom:0;display:flex;align-items:center;right:7px;font-size:11px;font-weight:700;letter-spacing:.4px;text-transform:uppercase;color:#fff;white-space:nowrap;transition:left .18s ease,right .18s ease}.ss__switch-knob[_ngcontent-%COMP%]{position:absolute;top:3px;left:3px;width:22px;height:22px;border-radius:50%;background:#fff;box-shadow:0 2px 4px #00000040;transition:transform .18s ease}.ss__switch--on[_ngcontent-%COMP%]   .ss__switch-track[_ngcontent-%COMP%]{background:var(--ss-success)}.ss__switch--on[_ngcontent-%COMP%]   .ss__switch-knob[_ngcontent-%COMP%]{transform:translate(32px)}.ss__switch--on[_ngcontent-%COMP%]   .ss__switch-label[_ngcontent-%COMP%]{right:auto;left:7px}.ss__cta[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:center;grid-gap:8px;gap:8px;width:100%;padding:16px 22px;margin-bottom:8px;border:none;border-radius:18px;background:linear-gradient(135deg,var(--ss-brand-shade),var(--ss-brand));color:#fff;font-size:15px;font-weight:800;letter-spacing:.2px;box-shadow:0 12px 26px var(--ss-brand-glow),0 2px 6px #00000014;cursor:pointer;transition:transform .12s ease,box-shadow .12s ease}.ss__cta[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px}.ss__cta[_ngcontent-%COMP%]:active{transform:scale(.98)}.ss__cta[_ngcontent-%COMP%]:disabled{opacity:.55;box-shadow:none}.ss__cta--secondary[_ngcontent-%COMP%]{background:var(--ss-surface);color:var(--ss-text);box-shadow:0 2px 8px #1e19460f;border:1px solid var(--ss-border-strong)}.ss__cta--secondary[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{color:var(--ss-brand)}.ss__cta-spinner[_ngcontent-%COMP%]{width:18px;height:18px;border-radius:999px;border:2px solid rgba(255,255,255,.4);border-top-color:#fff;animation:ss-spin .9s linear infinite}.ss__cta--secondary[_ngcontent-%COMP%]   .ss__cta-spinner[_ngcontent-%COMP%]{border-color:#6466e940;border-top-color:var(--ss-brand)}@keyframes ss-spin{to{transform:rotate(360deg)}}.ss__meta[_ngcontent-%COMP%]{text-align:center;color:var(--ss-text-dim);font-size:11px;margin-bottom:18px}.ss__cards[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:10px;gap:10px;margin:18px 0 8px}.ss__card[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:12px;gap:12px;padding:14px;border-radius:16px;background:var(--ss-surface);border:1px solid var(--ss-border);color:var(--ss-text);text-align:left;cursor:pointer;box-shadow:0 2px 8px #1e19460a;transition:transform .12s ease,box-shadow .12s ease}.ss__card[_ngcontent-%COMP%]:active{transform:scale(.99);box-shadow:0 1px 4px #1e19460a}.ss__card--premium[_ngcontent-%COMP%]{border-color:#e9b84b59;background:linear-gradient(135deg,rgba(233,184,75,.1),var(--ss-surface))}.ss__card--premium[_ngcontent-%COMP%]   .ss__card-icon[_ngcontent-%COMP%]{color:var(--ss-gold)}.ss__card-icon[_ngcontent-%COMP%]{font-size:22px;color:var(--ss-brand);width:26px;text-align:center}.ss__card-body[_ngcontent-%COMP%]{flex:1;display:flex;flex-direction:column;grid-gap:2px;gap:2px}.ss__card-title[_ngcontent-%COMP%]{font-size:14px;font-weight:700;color:var(--ss-text)}.ss__card-sub[_ngcontent-%COMP%]{font-size:12px;color:var(--ss-text-dim)}.ss__card-chev[_ngcontent-%COMP%]{font-size:14px;color:#1e194659}.ss__fine[_ngcontent-%COMP%]{margin:22px 0 0;text-align:center;color:var(--ss-text-dim);font-size:11px;line-height:1.5;padding:0 8px}.ss__panel--skeleton[_ngcontent-%COMP%]   ion-skeleton-text[_ngcontent-%COMP%]{--background: rgba(30, 25, 70, .08);--background-rgb: 30, 25, 70;border-radius:6px;margin:0}.ss__sk-value[_ngcontent-%COMP%]{width:56px;height:32px;margin-bottom:6px!important}.ss__sk-label[_ngcontent-%COMP%]{width:88px;height:11px}.ss__sk-pill[_ngcontent-%COMP%]{width:96px;height:22px;border-radius:999px!important}.ss__sk-pill--premium[_ngcontent-%COMP%]{width:110px;height:24px}.ss__sk-switch[_ngcontent-%COMP%]{width:60px;height:28px;border-radius:999px!important}.ss__hero--skeleton[_ngcontent-%COMP%]   ion-skeleton-text[_ngcontent-%COMP%]{--background: rgba(100, 102, 233, .12);--background-rgb: 100, 102, 233;border-radius:6px}.ss__sk-hero-icon[_ngcontent-%COMP%]{width:84px;height:84px;margin:0 auto 12px!important;border-radius:26px!important}.ss__sk-hero-title[_ngcontent-%COMP%]{width:70%;max-width:240px;height:22px;margin:0 auto 10px!important}.ss__sk-hero-sub[_ngcontent-%COMP%]{width:85%;max-width:300px;height:11px;margin:0 auto 6px!important}.ss__sk-hero-sub--2[_ngcontent-%COMP%]{width:60%;max-width:220px;margin-bottom:0!important}.ss__sk-cta[_ngcontent-%COMP%]{--background: rgba(100, 102, 233, .2);--background-rgb: 100, 102, 233;display:block;width:100%;height:52px;border-radius:16px;margin:16px 0 0}.ss__card--skeleton[_ngcontent-%COMP%]{cursor:default;pointer-events:none}.ss__card--skeleton[_ngcontent-%COMP%]   ion-skeleton-text[_ngcontent-%COMP%]{--background: rgba(30, 25, 70, .08);--background-rgb: 30, 25, 70;border-radius:6px;margin:0}.ss__sk-card-icon[_ngcontent-%COMP%]{width:22px;height:22px;border-radius:6px!important;flex-shrink:0}.ss__sk-card-title[_ngcontent-%COMP%]{width:60%;height:12px;margin-bottom:4px!important}.ss__sk-card-sub[_ngcontent-%COMP%]{width:80%;height:10px}',
                ],
                changeDetection: 0,
              })),
              t
            );
          })(),
        },
      ];
      let Q = (() => {
          class t {}
          return (
            (t.ɵfac = function (s) {
              return new (s || t)();
            }),
            (t.ɵmod = u.oAB({ type: t })),
            (t.ɵinj = u.cJS({ imports: [[r.Bz.forChild(S)], r.Bz] })),
            t
          );
        })(),
        B = (() => {
          class t {}
          return (
            (t.ɵfac = function (s) {
              return new (s || t)();
            }),
            (t.ɵmod = u.oAB({ type: t })),
            (t.ɵinj = u.cJS({ imports: [[e.ez, i.u5, a.Pc, o.aw, Q]] })),
            t
          );
        })();
    },
  },
]);
