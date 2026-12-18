"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [5213],
  {
    5213: function (t, e, n) {
      (n.r(e),
        n.d(e, {
          EsimPaymentSuccessPageModule: function () {
            return b;
          },
        }));
      var i = n(38583),
        o = n(3679),
        r = n(94490),
        a = n(34481),
        s = n(97582),
        c = n(28594),
        p = n(88720),
        l = n(88270),
        d = n(73071),
        u = n(48129),
        g = n(5469);
      function m(t, e) {
        if (
          (1 & t &&
            (p.TgZ(0, "p", 20),
            p._uU(1),
            p.ALo(2, "translate"),
            p.TgZ(3, "strong"),
            p._uU(4),
            p.qZA(),
            p.qZA()),
          2 & t)
        ) {
          const t = p.oxw();
          (p.xp6(1),
            p.hij(" ", p.lcZ(2, 2, "esim_payment_success.sent_to"), " "),
            p.xp6(3),
            p.Oqu(t.userProfile.email));
        }
      }
      function f(t, e) {
        if (
          (1 & t &&
            (p.TgZ(0, "div", 21),
            p._UZ(1, "div", 22),
            p.TgZ(2, "p", 23),
            p._UZ(3, "ion-icon", 24),
            p.TgZ(4, "span"),
            p._uU(5),
            p.ALo(6, "translate"),
            p.qZA(),
            p.qZA(),
            p.qZA()),
          2 & t)
        ) {
          const t = p.oxw();
          (p.xp6(5), p.Oqu(p.lcZ(6, 1, t.hintKey)));
        }
      }
      const h = function (t) {
          return { name: t };
        },
        _ = function (t, e, n, i) {
          return { data: t, days: e, amount: n, last4: i };
        },
        y = [
          {
            path: "",
            component: (() => {
              class t {
                constructor(t, e, n, i, o, r, a) {
                  ((this.route = t),
                    (this.navCtrl = e),
                    (this._utilsService = n),
                    (this._userService = i),
                    (this._analyticsService = o),
                    (this._translate = r),
                    (this._platform = a),
                    (this.userProfile = null),
                    (this.orderId = ""),
                    (this.amount = ""),
                    (this.currency = "USD"),
                    (this.offerId = ""),
                    (this.isFirstPurchase = !1),
                    (this.countryCode = null),
                    (this.countryName = null),
                    (this.dataDisplay = null),
                    (this.durationDisplay = null),
                    (this.isTopup = !1),
                    (this.iccidLast4 = ""),
                    (this.paymentCompletedAnimation = null),
                    (this.prefersReducedMotion = !1),
                    (this.backButtonSub = null),
                    (this.prefersReducedMotion = window.matchMedia(
                      "(prefers-reduced-motion: reduce)",
                    ).matches),
                    this.route.queryParams.subscribe((t) =>
                      (0, s.mG)(this, void 0, void 0, function* () {
                        ((this.orderId = t.orderId || ""),
                          (this.amount = t.amount || ""),
                          (this.currency = String(
                            t.currency || "USD",
                          ).toUpperCase()),
                          (this.offerId = t.offerId || ""),
                          (this.isFirstPurchase =
                            "true" === t.isFirstPurchase ||
                            !0 === t.isFirstPurchase),
                          (this.isTopup = "1" === String(t.topup || "")),
                          (this.iccidLast4 = String(t.iccidLast4 || "")),
                          (this.countryCode = t.country_code || null),
                          (this.countryName = t.country_name || null),
                          (this.dataDisplay = t.data_display || null),
                          (this.durationDisplay = t.duration_display || null),
                          this.orderId
                            ? this._userService
                                .getUserProfileData()
                                .subscribe((t) => {
                                  this.userProfile =
                                    (null == t ? void 0 : t.data) || null;
                                })
                            : yield this.navCtrl.navigateBack("home"));
                      }),
                    ));
                }
                ionViewWillEnter() {
                  this.backButtonSub =
                    this._platform.backButton.subscribeWithPriority(
                      9999,
                      () => {},
                    );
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
                      "esim_payment_success",
                      "EsimPaymentSuccessPage",
                    ),
                    this._analyticsService.logFirebaseEvent(
                      this._analyticsService.CUSTOM_EVENTS
                        .RR_PAGE_VIEW_ESIM_PAYMENT_SUCCESS,
                      { flow_type: this.isTopup ? "topup" : "new" },
                    ),
                    this._analyticsService.logFacebookEvent(
                      this._analyticsService.FACEBOOK_EVENTS
                        .PURCHASE_CONFIRMATION_VIEWED,
                      {
                        transaction_id: this.orderId,
                        transaction_type: "eSIM",
                        flow_type: this.isTopup ? "topup" : "new",
                        fb_currency: this.currency,
                        _valueToSum: parseFloat(this.amount) || 0,
                        offer_id: this.offerId,
                        iccid_last4: this.iccidLast4 || void 0,
                      },
                    ));
                }
                showPaymentCompletedAnimation() {
                  if (!this.paymentCompletedAnimation) {
                    if (this.prefersReducedMotion) {
                      const t = document.getElementById(
                        "esim-completed-animation",
                      );
                      return void (
                        t &&
                        (t.innerHTML =
                          '<div class="epc-static-check">\u2713</div>')
                      );
                    }
                    setTimeout(() => {
                      this.paymentCompletedAnimation = lottie.loadAnimation({
                        container: document.getElementById(
                          "esim-completed-animation",
                        ),
                        renderer: "svg",
                        loop: !1,
                        autoplay: !0,
                        path: "../../../assets/animations/payment_completed.json",
                      });
                    }, 100);
                  }
                }
                launchConfetti() {
                  if (this.isTopup || this.prefersReducedMotion) return;
                  const t = "rr_first_purchase_celebrated";
                  localStorage.getItem(t) ||
                    (localStorage.setItem(t, "1"),
                    setTimeout(() => {
                      c({
                        particleCount: 60,
                        spread: 55,
                        origin: { y: 0.65 },
                        colors: ["#6466E9", "#ffd700", "#ffffff", "#2dd36f"],
                        disableForReducedMotion: !0,
                      });
                    }, 600));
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
                  const e = t.split(/\s+/)[0];
                  return e.charAt(0).toUpperCase() + e.slice(1).toLowerCase();
                }
                get titleKey() {
                  return this.isTopup
                    ? this.firstName
                      ? "esim_payment_success.data_added_personal"
                      : "esim_payment_success.data_added"
                    : this.firstName
                      ? "esim_payment_success.ready_personal"
                      : "esim_payment_success.ready";
                }
                get amountKey() {
                  return this.isTopup
                    ? "esim_payment_success.topup_amount"
                    : "esim_payment_success.purchase_amount";
                }
                get formattedAmount() {
                  return `$${(Number(this.amount) || 0).toFixed(2)} ${this.currency}`.trim();
                }
                get brandName() {
                  return this.isTopup && this.iccidLast4
                    ? `eSIM \u2022\u2022\u2022\u2022${this.iccidLast4}`
                    : this.countryName ||
                        this._translate.instant(
                          "esim_payment_success.global_esim",
                        );
                }
                get planSummary() {
                  const t = [];
                  return (
                    this.dataDisplay && t.push(this.dataDisplay),
                    this.durationDisplay && t.push(this.durationDisplay),
                    t.join(" \xb7 ")
                  );
                }
                get flagEmoji() {
                  return this.countryCode
                    ? this._utilsService.getFlagEmoji(this.countryCode)
                    : "\ud83c\udf10";
                }
                get hintKey() {
                  return this.isTopup
                    ? "esim_payment_success.hint_topup_auto_activate"
                    : "esim_payment_success.hint_when_to_install";
                }
                goToMyESIMs() {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    yield this.navCtrl.navigateRoot("/esim-history", {
                      queryParams: { from: "payment_completed" },
                    });
                  });
                }
              }
              return (
                (t.ɵfac = function (e) {
                  return new (e || t)(
                    p.Y36(a.gz),
                    p.Y36(r.SH),
                    p.Y36(l.F),
                    p.Y36(d.K),
                    p.Y36(u.y),
                    p.Y36(g.sK),
                    p.Y36(r.t4),
                  );
                }),
                (t.ɵcmp = p.Xpm({
                  type: t,
                  selectors: [["app-esim-payment-success"]],
                  viewQuery: function (t, e) {
                    if ((1 & t && p.Gf(r.W2, 5), 2 & t)) {
                      let t;
                      p.iGM((t = p.CRH())) && (e.ionContent = t.first);
                    }
                  },
                  decls: 29,
                  vars: 24,
                  consts: [
                    ["fullscreen", "true", 1, "epc-content", 3, "scrollY"],
                    [
                      "menu",
                      "main-content",
                      "auto-hide",
                      "false",
                      1,
                      "floating-menu-btn",
                    ],
                    ["src", "assets/imgs/menu_outline.svg"],
                    [1, "epc-wrap"],
                    [1, "epc-hero"],
                    [1, "epc-anim-wrap"],
                    ["id", "esim-completed-animation"],
                    [1, "epc-title"],
                    [1, "epc-amount"],
                    ["class", "epc-confirmation", 4, "ngIf"],
                    [1, "epc-card"],
                    [1, "epc-card-brand"],
                    [1, "epc-brand-flag"],
                    [1, "epc-brand-info"],
                    [1, "epc-brand-name"],
                    [1, "epc-brand-value"],
                    ["class", "epc-reveal", 4, "ngIf"],
                    [1, "epc-footer"],
                    [1, "actions-container"],
                    [1, "custom-btn", "custom-blue-btn", 3, "click"],
                    [1, "epc-confirmation"],
                    [1, "epc-reveal"],
                    [1, "epc-reveal-divider"],
                    [1, "epc-hint"],
                    ["name", "bulb-outline"],
                  ],
                  template: function (t, e) {
                    (1 & t &&
                      (p.TgZ(0, "ion-content", 0),
                      p.TgZ(1, "ion-menu-button", 1),
                      p._UZ(2, "ion-icon", 2),
                      p.qZA(),
                      p.TgZ(3, "div", 3),
                      p.TgZ(4, "div", 4),
                      p.TgZ(5, "div", 5),
                      p._UZ(6, "div", 6),
                      p.qZA(),
                      p.TgZ(7, "h1", 7),
                      p._uU(8),
                      p.ALo(9, "translate"),
                      p.qZA(),
                      p.TgZ(10, "p", 8),
                      p._uU(11),
                      p.ALo(12, "translate"),
                      p.qZA(),
                      p.YNc(13, m, 5, 4, "p", 9),
                      p.qZA(),
                      p.TgZ(14, "div", 10),
                      p.TgZ(15, "div", 11),
                      p.TgZ(16, "div", 12),
                      p._uU(17),
                      p.qZA(),
                      p.TgZ(18, "div", 13),
                      p.TgZ(19, "span", 14),
                      p._uU(20),
                      p.qZA(),
                      p.TgZ(21, "span", 15),
                      p._uU(22),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.YNc(23, f, 7, 3, "div", 16),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.TgZ(24, "ion-footer", 17),
                      p.TgZ(25, "div", 18),
                      p.TgZ(26, "ion-button", 19),
                      p.NdJ("click", function () {
                        return e.goToMyESIMs();
                      }),
                      p._uU(27),
                      p.ALo(28, "translate"),
                      p.qZA(),
                      p.qZA(),
                      p.qZA()),
                      2 & t &&
                        (p.Q6J("scrollY", !0),
                        p.xp6(8),
                        p.Oqu(
                          p.xi3(9, 9, e.titleKey, p.VKq(17, h, e.firstName)),
                        ),
                        p.xp6(3),
                        p.hij(
                          " ",
                          p.xi3(
                            12,
                            12,
                            e.amountKey,
                            p.l5B(
                              19,
                              _,
                              e.dataDisplay,
                              e.durationDisplay,
                              e.formattedAmount,
                              e.iccidLast4,
                            ),
                          ),
                          " ",
                        ),
                        p.xp6(2),
                        p.Q6J(
                          "ngIf",
                          null == e.userProfile ? null : e.userProfile.email,
                        ),
                        p.xp6(4),
                        p.Oqu(e.flagEmoji),
                        p.xp6(3),
                        p.Oqu(e.brandName),
                        p.xp6(2),
                        p.Oqu(e.planSummary),
                        p.xp6(1),
                        p.Q6J("ngIf", e.hintKey),
                        p.xp6(4),
                        p.hij(
                          " ",
                          p.lcZ(28, 15, "esim_payment_success.view_my_esim"),
                          " \u2192 ",
                        )));
                  },
                  directives: [r.W2, r.fG, r.gu, i.O5, r.fr, r.YG],
                  pipes: [g.X$],
                  styles: [
                    '@charset "UTF-8";.epc-content[_ngcontent-%COMP%]{--background: #FAFAFC}.epc-wrap[_ngcontent-%COMP%]{flex:1;min-height:100%;padding:calc(env(safe-area-inset-top) + 12px) 20px 20px;display:flex;flex-direction:column;justify-content:center;grid-gap:20px;gap:20px}.epc-hero[_ngcontent-%COMP%]{text-align:center;padding-top:12px}.epc-anim-wrap[_ngcontent-%COMP%]{width:110px;height:110px;margin:0 auto 8px;display:flex;align-items:center;justify-content:center}.epc-anim-wrap[_ngcontent-%COMP%]   .epc-static-check[_ngcontent-%COMP%]{font-size:72px;color:#2dd36f;color:var(--ion-color-success, #2dd36f);font-weight:700;line-height:1}.epc-title[_ngcontent-%COMP%]{font-size:24px;font-weight:800;color:var(--ion-color-primary);margin:0 0 6px;letter-spacing:-.3px}.epc-amount[_ngcontent-%COMP%]{font-size:16px;font-weight:700;color:var(--ion-color-dark);margin:0 0 6px;letter-spacing:-.2px}.epc-confirmation[_ngcontent-%COMP%]{font-size:13px;color:var(--ion-color-gray-alt);margin:0}.epc-confirmation[_ngcontent-%COMP%]   strong[_ngcontent-%COMP%]{color:var(--ion-color-dark);font-weight:600}.epc-card[_ngcontent-%COMP%]{background:#ffffff;border-radius:16px;border:1px solid #E9ECF4;box-shadow:0 1px 6px #0000000d;padding:16px;display:flex;flex-direction:column;grid-gap:14px;gap:14px}.epc-card-brand[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:14px;gap:14px}.epc-brand-flag[_ngcontent-%COMP%]{flex:0 0 56px;width:56px;height:56px;border-radius:12px;background-color:#f8f9fc;border:1px solid #E9ECF4;display:flex;align-items:center;justify-content:center;font-size:32px;line-height:1}.epc-brand-info[_ngcontent-%COMP%]{flex:1;display:flex;flex-direction:column;grid-gap:2px;gap:2px;min-width:0}.epc-brand-name[_ngcontent-%COMP%]{font-size:16px;font-weight:700;color:#1d1f28;white-space:nowrap;overflow:hidden;text-overflow:ellipsis}.epc-brand-value[_ngcontent-%COMP%]{font-size:14px;font-weight:700;color:var(--ion-color-primary)}.epc-status-row[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:8px;gap:8px;border-top:1px solid #E9ECF4;padding-top:14px}.epc-status-dot[_ngcontent-%COMP%]{width:8px;height:8px;border-radius:50%;background:#2dd36f;box-shadow:0 0 #2dd36f80;animation:epcPulse 1.8s ease-out infinite;flex-shrink:0}@keyframes epcPulse{0%{box-shadow:0 0 #2dd36f80}70%{box-shadow:0 0 0 8px #2dd36f00}to{box-shadow:0 0 #2dd36f00}}.epc-status-text[_ngcontent-%COMP%]{flex:1;font-size:14px;font-weight:700;color:#1d1f28}.epc-progress[_ngcontent-%COMP%]{width:100%;height:4px;border-radius:999px;background:#ECEEF4;overflow:hidden}.epc-progress-fill[_ngcontent-%COMP%]{height:100%;background:linear-gradient(90deg,var(--ion-color-primary),var(--ion-color-primary-tint));border-radius:999px;transition:width .6s cubic-bezier(.22,1,.36,1);position:relative;overflow:hidden}.epc-progress-fill[_ngcontent-%COMP%]:after{content:"";position:absolute;inset:0;background:linear-gradient(90deg,transparent 0%,rgba(255,255,255,.55) 50%,transparent 100%);transform:translate(-100%);animation:epcProgressShimmer 1.6s linear infinite}@keyframes epcProgressShimmer{0%{transform:translate(-100%)}to{transform:translate(100%)}}@media (prefers-reduced-motion: reduce){.epc-progress-fill[_ngcontent-%COMP%]:after{animation:none}.epc-status-dot[_ngcontent-%COMP%]{animation:none}}.epc-order[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:6px;gap:6px;align-self:flex-start;background:rgba(var(--ion-color-primary-rgb),.1);border-radius:999px;padding:6px 12px;font-size:12px;font-weight:700;color:var(--ion-color-primary)}.epc-order[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:14px}.epc-reveal[_ngcontent-%COMP%]{animation:epcSlideUp .45s cubic-bezier(.22,1,.36,1) both}@keyframes epcSlideUp{0%{opacity:0;transform:translateY(8px)}to{opacity:1;transform:translateY(0)}}.epc-reveal-divider[_ngcontent-%COMP%]{height:1px;background:#E9ECF4;margin-bottom:12px}.epc-hint[_ngcontent-%COMP%]{display:flex;align-items:flex-start;grid-gap:8px;gap:8px;font-size:13px;line-height:1.5;color:var(--ion-color-darkgray-alt);margin:0}.epc-hint[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:var(--ion-color-primary);flex-shrink:0;margin-top:1px}.epc-hint[_ngcontent-%COMP%]   span[_ngcontent-%COMP%]{flex:1}.epc-footer[_ngcontent-%COMP%]{background:transparent;--background: transparent;padding:16px}.epc-footer[_ngcontent-%COMP%]   .actions-container[_ngcontent-%COMP%]{display:flex;flex-direction:column;width:100%;align-items:center;grid-gap:8px;gap:8px}.epc-history-link[_ngcontent-%COMP%]{display:block;font-size:14px;font-weight:600;color:var(--ion-color-darkgray-alt);text-decoration:none;cursor:pointer;padding:4px;text-align:center}ion-content[_ngcontent-%COMP%]::part(scroll){min-height:100%;display:flex;flex-direction:column;padding-bottom:100px}',
                  ],
                })),
                t
              );
            })(),
          },
        ];
      let x = (() => {
          class t {}
          return (
            (t.ɵfac = function (e) {
              return new (e || t)();
            }),
            (t.ɵmod = p.oAB({ type: t })),
            (t.ɵinj = p.cJS({ imports: [[a.Bz.forChild(y)], a.Bz] })),
            t
          );
        })(),
        b = (() => {
          class t {}
          return (
            (t.ɵfac = function (e) {
              return new (e || t)();
            }),
            (t.ɵmod = p.oAB({ type: t })),
            (t.ɵinj = p.cJS({ imports: [[i.ez, o.u5, r.Pc, x, g.aw]] })),
            t
          );
        })();
    },
  },
]);
