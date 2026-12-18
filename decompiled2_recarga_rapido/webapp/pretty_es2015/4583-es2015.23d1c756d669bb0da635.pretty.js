"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [4583],
  {
    99656: function (t, e, n) {
      n.d(e, {
        W: function () {
          return i;
        },
      });
      var o = n(88720);
      let i = (() => {
        class t {
          transform(t) {
            return t
              ? t
                  .toUpperCase()
                  .replace(/./g, (t) =>
                    String.fromCodePoint(127397 + t.charCodeAt(0)),
                  )
              : "";
          }
        }
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵpipe = o.Yjl({ name: "flagEmoji", type: t, pure: !0 })),
          t
        );
      })();
    },
    69930: function (t, e, n) {
      n.d(e, {
        r: function () {
          return i;
        },
      });
      var o = n(88720);
      let i = (() => {
        class t {
          transform(t) {
            return (
              t &&
              t
                .toString()
                .toLowerCase()
                .replace(/\b\p{L}/gu, (t) => t.toUpperCase())
            );
          }
        }
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵpipe = o.Yjl({ name: "titleCase", type: t, pure: !0 })),
          t
        );
      })();
    },
    54583: function (t, e, n) {
      (n.r(e),
        n.d(e, {
          TopupSummaryPageModule: function () {
            return V;
          },
        }));
      var o = n(38583),
        i = n(3679),
        a = n(94490),
        c = n(34481),
        r = n(97582),
        s = n(85650),
        l = n(11745),
        p = n(88720),
        m = n(71276),
        g = n(5469),
        u = n(88270),
        d = n(48129),
        _ = n(99656),
        h = n(69930);
      function C(t, e) {
        if (
          (1 & t &&
            (p.TgZ(0, "span", 30),
            p.TgZ(1, "span", 31),
            p._uU(2),
            p.qZA(),
            p.qZA()),
          2 & t)
        ) {
          const t = p.oxw();
          (p.xp6(2), p.Oqu(t.topups.length));
        }
      }
      function f(t, e) {
        if (
          (1 & t &&
            (p.TgZ(0, "ion-text"),
            p._UZ(1, "ion-icon", 54),
            p._UZ(2, "span", 55),
            p.qZA()),
          2 & t)
        ) {
          const t = p.oxw().$implicit;
          (p.xp6(2),
            p.Q6J("innerHTML", t.faceValueSelected.display_receive, p.oJD));
        }
      }
      function P(t, e) {
        if (
          (1 & t &&
            (p.TgZ(0, "ion-text"),
            p._UZ(1, "ion-icon", 54),
            p._UZ(2, "span", 55),
            p.qZA()),
          2 & t)
        ) {
          const t = p.oxw().$implicit;
          (p.xp6(2),
            p.Q6J(
              "innerHTML",
              t.faceValueSelected.display_receive_disabled_reservation,
              p.oJD,
            ));
        }
      }
      function y(t, e) {
        if (
          (1 & t &&
            (p.TgZ(0, "ion-text", 56),
            p._UZ(1, "ion-icon", 57),
            p._UZ(2, "span", 55),
            p.qZA()),
          2 & t)
        ) {
          const t = p.oxw().$implicit;
          (p.xp6(2),
            p.Q6J(
              "innerHTML",
              t.faceValueSelected.display_unavailable_bonus,
              p.oJD,
            ));
        }
      }
      function O(t, e) {
        if (
          (1 & t && (p.TgZ(0, "ion-text", 56), p._UZ(1, "span", 55), p.qZA()),
          2 & t)
        ) {
          const t = p.oxw().$implicit;
          (p.xp6(1),
            p.Q6J(
              "innerHTML",
              t.faceValueSelected.display_receive_bonus_disabled_reservation,
              p.oJD,
            ));
        }
      }
      function M(t, e) {
        if (
          (1 & t &&
            (p.TgZ(0, "ion-text", 58),
            p._UZ(1, "ion-icon", 59),
            p._UZ(2, "span", 55),
            p.qZA()),
          2 & t)
        ) {
          const t = p.oxw().$implicit;
          (p.xp6(2),
            p.Q6J(
              "innerHTML",
              t.faceValueSelected.display_receive_bonus,
              p.oJD,
            ));
        }
      }
      function x(t, e) {
        if (
          (1 & t &&
            (p.TgZ(0, "div", 60),
            p._UZ(1, "ion-badge", 61),
            p.TgZ(2, "div", 62),
            p._UZ(3, "h2", 63),
            p.TgZ(4, "h2", 64),
            p._uU(5),
            p.qZA(),
            p.qZA(),
            p.qZA()),
          2 & t)
        ) {
          const t = p.oxw().$implicit;
          (p.xp6(1),
            p.Q6J("innerHTML", t.faceValueSelected.discount_label, p.oJD),
            p.xp6(2),
            p.Q6J("innerHTML", t.faceValueSelected.display_discount, p.oJD),
            p.xp6(2),
            p.Oqu(t.faceValueSelected.display_price));
        }
      }
      function b(t, e) {
        if ((1 & t && (p.TgZ(0, "h2", 65), p._uU(1), p.qZA()), 2 & t)) {
          const t = p.oxw().$implicit;
          (p.xp6(1), p.hij(" ", t.faceValueSelected.display_price, " "));
        }
      }
      const v = function (t) {
        return { preReservationLabelDisabled: t };
      };
      function k(t, e) {
        if (1 & t) {
          const t = p.EpF();
          (p.TgZ(0, "div", 66),
            p.NdJ("click", function () {
              p.CHM(t);
              const e = p.oxw(),
                n = e.$implicit,
                o = e.index;
              return p.oxw().onPreReservationConfirmed(n.faceValueSelected, o);
            }),
            p.TgZ(1, "div", 67),
            p._UZ(2, "ion-icon", 18),
            p.qZA(),
            p._UZ(3, "ion-label", 68),
            p.qZA());
        }
        if (2 & t) {
          const t = p.oxw().$implicit;
          (p.ekj("checked", t.faceValueSelected.isPreReservationConfirmed),
            p.xp6(1),
            p.ekj("active", t.faceValueSelected.isPreReservationConfirmed),
            p.xp6(2),
            p.Q6J(
              "ngClass",
              p.VKq(6, v, !t.faceValueSelected.isPreReservationConfirmed),
            )(
              "innerHTML",
              t.faceValueSelected.display_reservation_date_start_full,
              p.oJD,
            ));
        }
      }
      const Z = function (t) {
        return { nauta: t };
      };
      function T(t, e) {
        if (1 & t) {
          const t = p.EpF();
          (p.TgZ(0, "ion-item", 32),
            p.NdJ("click", function () {
              return null;
            }),
            p.TgZ(1, "div", 33),
            p.TgZ(2, "ion-avatar", 34),
            p.TgZ(3, "span", 35),
            p._uU(4),
            p.ALo(5, "flagEmoji"),
            p.qZA(),
            p.qZA(),
            p.TgZ(6, "ion-label", 36),
            p.TgZ(7, "div", 37),
            p.TgZ(8, "div", 38),
            p.TgZ(9, "h2", 39),
            p._uU(10),
            p.ALo(11, "titleCase"),
            p.qZA(),
            p.TgZ(12, "p", 40),
            p._uU(13),
            p.qZA(),
            p.TgZ(14, "p", 41),
            p._UZ(15, "ion-icon", 42),
            p.TgZ(16, "span"),
            p._uU(17),
            p.ALo(18, "uppercase"),
            p.qZA(),
            p.qZA(),
            p.TgZ(19, "p", 43),
            p.YNc(20, f, 3, 1, "ion-text", 44),
            p.YNc(21, P, 3, 1, "ion-text", 44),
            p.qZA(),
            p.TgZ(22, "p", 45),
            p.YNc(23, y, 3, 1, "ion-text", 46),
            p.YNc(24, O, 2, 1, "ion-text", 46),
            p.YNc(25, M, 3, 1, "ion-text", 47),
            p.qZA(),
            p.qZA(),
            p.TgZ(26, "div", 48),
            p.YNc(27, x, 6, 3, "div", 49),
            p.YNc(28, b, 2, 1, "h2", 50),
            p.TgZ(29, "button", 51),
            p.NdJ("click", function () {
              const e = p.CHM(t).$implicit;
              return p.oxw().removeTopup(e.contactSelected, !1);
            }),
            p._UZ(30, "ion-icon", 52),
            p.TgZ(31, "span"),
            p._uU(32),
            p.ALo(33, "translate"),
            p.qZA(),
            p.qZA(),
            p.qZA(),
            p.qZA(),
            p.qZA(),
            p.YNc(34, k, 4, 8, "div", 53),
            p.qZA(),
            p.qZA());
        }
        if (2 & t) {
          const t = e.$implicit;
          (p.xp6(4),
            p.Oqu(
              p.lcZ(
                5,
                14,
                null == t.contactSelected
                  ? null
                  : t.contactSelected.country_code,
              ),
            ),
            p.xp6(6),
            p.Oqu(p.lcZ(11, 16, t.contactSelected.name)),
            p.xp6(2),
            p.Q6J("ngClass", p.VKq(22, Z, !t.contactSelected.phone_code)),
            p.xp6(1),
            p.Oqu(
              t.contactSelected.phone_code
                ? "+" + t.contactSelected.phone_number
                : t.contactSelected.phone_number,
            ),
            p.xp6(4),
            p.Oqu(p.lcZ(18, 18, t.providerSelected.short_name)),
            p.xp6(3),
            p.Q6J(
              "ngIf",
              !t.faceValueSelected.isOnPreReservation ||
                (t.faceValueSelected.isOnPreReservation &&
                  t.faceValueSelected.isPreReservationConfirmed),
            ),
            p.xp6(1),
            p.Q6J(
              "ngIf",
              t.faceValueSelected.isOnPreReservation &&
                !t.faceValueSelected.isPreReservationConfirmed,
            ),
            p.xp6(2),
            p.Q6J(
              "ngIf",
              !t.faceValueSelected.isOnPreReservation &&
                !t.faceValueSelected.isOnPromotion &&
                t.faceValueSelected.display_unavailable_bonus,
            ),
            p.xp6(1),
            p.Q6J(
              "ngIf",
              t.faceValueSelected.isOnPreReservation &&
                !t.faceValueSelected.isPreReservationConfirmed &&
                t.faceValueSelected.display_receive_bonus_disabled_reservation,
            ),
            p.xp6(1),
            p.Q6J(
              "ngIf",
              t.faceValueSelected.display_receive_bonus &&
                (!t.faceValueSelected.isOnPreReservation ||
                  (t.faceValueSelected.isOnPreReservation &&
                    t.faceValueSelected.isPreReservationConfirmed)),
            ),
            p.xp6(2),
            p.Q6J("ngIf", t.faceValueSelected.display_discount),
            p.xp6(1),
            p.Q6J("ngIf", !t.faceValueSelected.display_discount),
            p.xp6(4),
            p.Oqu(p.lcZ(33, 20, "cell_topup_page.delete")),
            p.xp6(2),
            p.Q6J(
              "ngIf",
              t.faceValueSelected.isOnPreReservation &&
                t.faceValueSelected.display_reservation_date_start_full,
            ));
        }
      }
      function S(t, e) {
        1 & t && p._UZ(0, "ion-spinner", 69);
      }
      const w = function (t) {
          return { "header-bg": t };
        },
        A = [
          {
            path: "",
            component: (() => {
              class t {
                constructor(t, e, n, o, i, a, c, r, s) {
                  ((this.route = t),
                    (this._topupService = e),
                    (this._translate = n),
                    (this.alertCtrl = o),
                    (this._utilsService = i),
                    (this.navCtrl = a),
                    (this._analyticsService = c),
                    (this.platform = r),
                    (this.cdr = s),
                    (this.onBackButtonEvent = null),
                    (this.scrollHeader = !1),
                    (this.topups = []),
                    (this.totalPay = 0),
                    (this.blink = null),
                    (this.isTopupConfirmed = !0),
                    (this.isPaymentLoading = !1),
                    (this.topupTypes = {
                      MOBILE: { type: "MOBILE" },
                      NAUTA: { type: "NAUTA" },
                      TOPUP: { type: "TOPUP" },
                      BUNDLE: { type: "BUNDLE" },
                    }),
                    (this.currentTopupType = this.topupTypes.MOBILE));
                }
                ngOnInit() {}
                ionViewWillEnter() {
                  (this.route.queryParams.subscribe((t) => {
                    ((this.currentTopupType =
                      "NAUTA" === t.type
                        ? this.topupTypes.NAUTA
                        : this.topupTypes.MOBILE),
                      this.cdr.markForCheck());
                  }),
                    (this.isPaymentLoading = !1),
                    this.loadTopups(),
                    this.platform.ready().then(() => {
                      this.onBackButtonEvent =
                        this.platform.backButton.subscribeWithPriority(
                          1,
                          (t) => {
                            this.returnToContacts();
                          },
                        );
                    }));
                }
                ionViewDidEnter() {
                  (this._analyticsService.setFirebaseScreenName(
                    "topup_summary",
                    "CellTopupPage_Summary",
                  ),
                    this._analyticsService.logFirebaseEvent(
                      this._analyticsService.CUSTOM_EVENTS
                        .RR_PAGE_VIEW_TOPUP_SUMMARY,
                    ),
                    this.bumpCartBadge());
                }
                bumpCartBadge() {
                  !sessionStorage.getItem("rr_cart_added") ||
                    (sessionStorage.removeItem("rr_cart_added"),
                    !window.matchMedia("(prefers-reduced-motion: reduce)")
                      .matches &&
                      setTimeout(() => {
                        const t = document.querySelector(".cart-icon-el"),
                          e = document.querySelector(".cart-badge-el"),
                          n = document.querySelector(".cart-badge-num");
                        t &&
                          e &&
                          n &&
                          (l.p8.set(e, { scale: 0 }),
                          l.p8.set(n, { opacity: 0, scale: 0.3 }),
                          l.p8
                            .timeline()
                            .to(t, {
                              y: -14,
                              rotation: -8,
                              duration: 0.2,
                              ease: "power2.out",
                            })
                            .to(t, {
                              y: 0,
                              rotation: 0,
                              duration: 0.25,
                              ease: "bounce.out",
                            })
                            .to(
                              e,
                              {
                                scale: 1,
                                duration: 0.3,
                                ease: "back.out(2.5)",
                              },
                              "-=0.15",
                            )
                            .to(
                              n,
                              {
                                opacity: 1,
                                scale: 1,
                                duration: 0.2,
                                ease: "back.out(2)",
                              },
                              "-=0.1",
                            ));
                      }, 100));
                }
                ngOnDestroy() {
                  this.onBackButtonEvent.unsubscribe();
                }
                loadTopups() {
                  this._topupService.getTopups().then((t) => {
                    (t.length
                      ? ((this.topups = t),
                        this.updateTotalPay(),
                        t.length > 1 && this.scrollToBottom())
                      : this.navCtrl.navigateRoot("/home"),
                      this.cdr.markForCheck());
                  });
                }
                onPreReservationConfirmed(t, e) {
                  return (0, r.mG)(this, void 0, void 0, function* () {
                    if (!t.isPreReservationConfirmed)
                      return (
                        (t.isPreReservationConfirmed = !0),
                        (this.blink = e),
                        void this.cdr.markForCheck()
                      );
                    ((t.isPreReservationConfirmed = !1),
                      this.cdr.markForCheck(),
                      yield (yield this.alertCtrl.create({
                        cssClass: "custom-alert",
                        header: this._translate.instant(
                          "cell_topup_page.prereservation_header",
                        ),
                        message: this._translate.instant(
                          "cell_topup_page.prereservation_msg",
                        ),
                        buttons: [
                          {
                            text: this._translate.instant(
                              "cell_topup_page.prereservation_btn_1",
                            ),
                            cssClass: "custom-alert-cancel-btn",
                            handler: () => {
                              this.blink = e;
                            },
                          },
                          {
                            text: this._translate.instant(
                              "cell_topup_page.prereservation_btn_2",
                            ),
                            cssClass: "custom-alert-accept-btn",
                            handler: () => {
                              ((t.isPreReservationConfirmed = !0),
                                (this.blink = e),
                                this.cdr.markForCheck());
                            },
                          },
                        ],
                      })).present());
                  });
                }
                removeTopup(t, e) {
                  return (0, r.mG)(this, void 0, void 0, function* () {
                    e
                      ? this._topupService.removeTopup(t)
                      : yield (yield this.alertCtrl.create({
                          cssClass: "custom-alert",
                          header: this._translate.instant(
                            "cell_topup_page.remove_topup_header",
                          ),
                          message: this._translate.instant(
                            "cell_topup_page.remove_topup_msg",
                          ),
                          buttons: [
                            {
                              text: this._translate.instant(
                                "cell_topup_page.remove_topup_btn_1",
                              ),
                              cssClass: "custom-alert-cancel-btn",
                              handler: () => {},
                            },
                            {
                              text: this._translate.instant(
                                "cell_topup_page.remove_topup_btn_2",
                              ),
                              cssClass: "custom-alert-accept-btn",
                              handler: () => {
                                this._topupService.removeTopup(t).then((t) => {
                                  this._topupService.getTopups().then((t) => {
                                    (this.updateTotalPay(),
                                      0 == t.length && this.returnToContacts(),
                                      this.cdr.markForCheck());
                                  });
                                });
                              },
                            },
                          ],
                        })).present();
                  });
                }
                getTotalPay() {
                  let t = 0;
                  for (var e = 0; e < this.topups.length; e++)
                    t += parseFloat(
                      this.topups[e].faceValueSelected.price_after_discount,
                    );
                  return Number(t.toFixed(2));
                }
                updateTotalPay() {
                  this.totalPay = this.getTotalPay();
                }
                returnToContacts() {
                  this.navCtrl.navigateBack("/topup-contact", {
                    queryParams: { type: this.currentTopupType.type },
                  });
                }
                goToPayment() {
                  return (0, r.mG)(this, void 0, void 0, function* () {
                    ((this.isPaymentLoading = !0), this.cdr.markForCheck());
                    try {
                      if (!(yield this.revalidateCartOperatorStatus()))
                        return (
                          (this.isPaymentLoading = !1),
                          void this.cdr.markForCheck()
                        );
                    } catch (e) {
                      return (
                        (this.isPaymentLoading = !1),
                        void this.cdr.markForCheck()
                      );
                    }
                    const t = this._topupService.topups.map((t) => ({
                      topup_type: t.sendTopupTypeSelected || "TOPUP",
                      country: t.contactSelected.country_code,
                      amount: t.faceValueSelected.face_value,
                      receive_amount: t.faceValueSelected.received_value,
                      received_text: t.faceValueSelected.received_message || "",
                      sku_code: t.faceValueSelected.sku_code || "",
                      operator: t.providerSelected.name,
                    }));
                    (this._analyticsService.trackCustomerIoEvent(
                      "cart_payment_started",
                      {
                        product_type: "topup",
                        products: t,
                        product_count: t.length,
                      },
                    ),
                      this.navCtrl.navigateForward("/topup-payment", {
                        queryParams: { type: this.currentTopupType.type },
                      }));
                  });
                }
                revalidateCartOperatorStatus() {
                  return (0, r.mG)(this, void 0, void 0, function* () {
                    if (!this._topupService.topups.length) return !0;
                    const t = {},
                      e = [];
                    this._topupService.topups.forEach((n) => {
                      const o =
                        n.contactSelected && n.contactSelected.phone_number;
                      !o || t[o] || ((t[o] = !0), e.push(o));
                    });
                    const n = {};
                    try {
                      (yield Promise.all(
                        e.map((t) =>
                          this._topupService
                            .getNumberInfo({ phone_number: t })
                            .toPromise()
                            .then((e) => ({ phone: t, data: e }))
                            .catch(() => ({ phone: t, data: null })),
                        ),
                      )).forEach((t) => {
                        !t.data ||
                          !Array.isArray(t.data) ||
                          t.data.forEach((e) => {
                            const o = e && e.provider;
                            if (!o) return;
                            const i = String(o.provider_code || "");
                            n[t.phone + "||" + i] = o.status || null;
                          });
                      });
                    } catch (c) {
                      return !0;
                    }
                    const o = [];
                    if (
                      (this._topupService.topups.forEach((t) => {
                        const e =
                            t.contactSelected && t.contactSelected.phone_number,
                          i =
                            t.providerSelected &&
                            t.providerSelected.provider_code;
                        if (!e || !i) return;
                        const a = n[e + "||" + String(i)];
                        a &&
                          a.is_disconnected &&
                          o.push({ topup: t, status: a });
                      }),
                      !o.length)
                    )
                      return !0;
                    const i = o
                        .map((t) => {
                          const e =
                            (t.topup.providerSelected &&
                              t.topup.providerSelected.name) ||
                            "";
                          return (
                            "\u2022 " +
                            (t.topup.contactSelected.phone_number || "") +
                            (e ? " (" + e + ")" : "")
                          );
                        })
                        .join("<br>"),
                      a = this._translate.instant(
                        "cell_topup_page.cart_item_unavailable_msg",
                      );
                    yield new Promise((t) => {
                      this.alertCtrl
                        .create({
                          cssClass: "custom-alert",
                          header: this._translate.instant(
                            "cell_topup_page.cart_item_unavailable_title",
                          ),
                          message: a + "<br><br>" + i,
                          backdropDismiss: !1,
                          buttons: [
                            {
                              text: this._translate.instant(
                                "cell_topup_page.cart_item_unavailable_remove",
                              ),
                              cssClass: "custom-alert-accept-btn",
                              handler: () => {
                                t();
                              },
                            },
                          ],
                        })
                        .then((t) => t.present());
                    });
                    for (const r of o)
                      yield this._topupService.removeTopup(
                        r.topup.contactSelected,
                      );
                    return (
                      (this.topups = yield this._topupService.getTopups()),
                      this.updateTotalPay(),
                      0 === this.topups.length && this.returnToContacts(),
                      this.cdr.markForCheck(),
                      !1
                    );
                  });
                }
                onScroll(t) {
                  ((this.scrollHeader = t.detail.scrollTop >= s.V),
                    this.cdr.markForCheck());
                }
                scrollToBottom() {
                  setTimeout(
                    () =>
                      (0, r.mG)(this, void 0, void 0, function* () {
                        this.content.scrollToBottom &&
                          (yield this.content.scrollToBottom(400));
                      }),
                    600,
                  );
                }
                goToSupportChat() {
                  this._utilsService.openSupportChat();
                }
                getFlagEmoji(t) {
                  return this._utilsService.getFlagEmoji(t);
                }
                trackByIndex(t) {
                  return t;
                }
              }
              return (
                (t.ɵfac = function (e) {
                  return new (e || t)(
                    p.Y36(c.gz),
                    p.Y36(m.F),
                    p.Y36(g.sK),
                    p.Y36(a.Br),
                    p.Y36(u.F),
                    p.Y36(a.SH),
                    p.Y36(d.y),
                    p.Y36(a.t4),
                    p.Y36(p.sBO),
                  );
                }),
                (t.ɵcmp = p.Xpm({
                  type: t,
                  selectors: [["app-topup-summary"]],
                  viewQuery: function (t, e) {
                    if ((1 & t && p.Gf(a.W2, 5), 2 & t)) {
                      let t;
                      p.iGM((t = p.CRH())) && (e.content = t.first);
                    }
                  },
                  decls: 45,
                  vars: 35,
                  consts: [
                    [3, "ngClass"],
                    ["slot", "start"],
                    ["menu", "main-content", 1, "menu-btn"],
                    ["src", "assets/imgs/menu_outline.svg"],
                    [2, "padding", "0px"],
                    [
                      "slot",
                      "end",
                      1,
                      "cart-button",
                      "cart-anim-target",
                      2,
                      "display",
                      "flex",
                      "align-items",
                      "center",
                      "justify-content",
                      "center",
                      "margin-right",
                      "10px",
                    ],
                    [1, "cart-circle"],
                    [1, "cart-icon-el", 3, "src"],
                    ["class", "cart-badge-el", 4, "ngIf"],
                    [
                      "fullscreen",
                      "true",
                      1,
                      "ion-padding",
                      3,
                      "scrollEvents",
                      "ionScroll",
                    ],
                    ["size", "12", 1, "ion-no-padding"],
                    [1, "summary-list"],
                    [
                      "class",
                      "summary-item",
                      "lines",
                      "none",
                      3,
                      "click",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [1, "ts-total-card"],
                    [1, "ts-total-label"],
                    [1, "ts-total-amount"],
                    [1, "ts-terms-card", 3, "click"],
                    [1, "ts-terms-check"],
                    ["name", "checkmark-outline", 1, "check-icon"],
                    [1, "ts-terms-text"],
                    [1, "footer-spacer"],
                    ["id", "footer-add-topup", 1, "ion-no-border"],
                    [1, "actions-container"],
                    [
                      1,
                      "custom-btn",
                      "custom-white-btn",
                      "custom-sm-btn",
                      "add-another-btn",
                      3,
                      "click",
                    ],
                    ["name", "add", "slot", "start"],
                    [
                      1,
                      "custom-btn",
                      "custom-blue-btn",
                      3,
                      "disabled",
                      "click",
                    ],
                    [
                      "name",
                      "crescent",
                      "slot",
                      "start",
                      "class",
                      "pay-btn-spinner",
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
                    [1, "cart-badge-el"],
                    [1, "cart-badge-num"],
                    ["lines", "none", 1, "summary-item", 3, "click"],
                    [1, "summary-item-content"],
                    [1, "rr-avatar", "rr-avatar--list"],
                    [1, "rr-avatar-flag"],
                    [1, "ion-text-wrap"],
                    [1, "ts-row"],
                    [1, "ts-left"],
                    [1, "ts-name"],
                    [1, "ts-phone", 3, "ngClass"],
                    [1, "ts-meta-line", "ts-carrier"],
                    ["name", "globe-outline"],
                    [1, "ts-meta-line", "ts-receive"],
                    [4, "ngIf"],
                    [1, "ts-meta-line", "ts-bonus"],
                    ["color", "danger", 4, "ngIf"],
                    ["style", "color: #2c9b69", 4, "ngIf"],
                    [1, "ts-right"],
                    ["class", "ts-discount-container", 4, "ngIf"],
                    ["class", "price ts-price-plain", 4, "ngIf"],
                    ["type", "button", 1, "ts-remove-link", 3, "click"],
                    ["name", "trash-outline"],
                    [
                      "class",
                      "reservation-checkbox",
                      3,
                      "checked",
                      "click",
                      4,
                      "ngIf",
                    ],
                    ["src", "assets/imgs/topups_action.svg"],
                    [3, "innerHTML"],
                    ["color", "danger"],
                    ["name", "warning-outline"],
                    [2, "color", "#2c9b69"],
                    ["name", "gift-outline"],
                    [1, "ts-discount-container"],
                    ["color", "warning", 3, "innerHTML"],
                    [1, "ts-price-container"],
                    [1, "price", "price-before-discount", 3, "innerHTML"],
                    [1, "price"],
                    [1, "price", "ts-price-plain"],
                    [1, "reservation-checkbox", 3, "click"],
                    [1, "reservation-check"],
                    [3, "ngClass", "innerHTML"],
                    ["name", "crescent", "slot", "start", 1, "pay-btn-spinner"],
                  ],
                  template: function (t, e) {
                    (1 & t &&
                      (p.TgZ(0, "ion-header", 0),
                      p.TgZ(1, "ion-toolbar"),
                      p.TgZ(2, "ion-buttons", 1),
                      p.TgZ(3, "ion-menu-button", 2),
                      p._UZ(4, "ion-icon", 3),
                      p.qZA(),
                      p.qZA(),
                      p.TgZ(5, "ion-title", 4),
                      p.TgZ(6, "span"),
                      p._uU(7),
                      p.ALo(8, "translate"),
                      p.qZA(),
                      p.qZA(),
                      p.TgZ(9, "div", 5),
                      p.TgZ(10, "div", 6),
                      p._UZ(11, "ion-icon", 7),
                      p.YNc(12, C, 3, 1, "span", 8),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.TgZ(13, "ion-content", 9),
                      p.NdJ("ionScroll", function (t) {
                        return e.onScroll(t);
                      }),
                      p.TgZ(14, "ion-row"),
                      p.TgZ(15, "ion-col", 10),
                      p.TgZ(16, "ion-list", 11),
                      p.YNc(17, T, 35, 24, "ion-item", 12),
                      p.qZA(),
                      p.TgZ(18, "div", 13),
                      p.TgZ(19, "span", 14),
                      p._uU(20),
                      p.ALo(21, "translate"),
                      p.qZA(),
                      p.TgZ(22, "span", 15),
                      p._uU(23),
                      p.ALo(24, "number"),
                      p.qZA(),
                      p.qZA(),
                      p.TgZ(25, "div", 16),
                      p.NdJ("click", function () {
                        return (e.isTopupConfirmed = !e.isTopupConfirmed);
                      }),
                      p.TgZ(26, "div", 17),
                      p._UZ(27, "ion-icon", 18),
                      p.qZA(),
                      p.TgZ(28, "span", 19),
                      p._uU(29),
                      p.ALo(30, "translate"),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p._UZ(31, "div", 20),
                      p.qZA(),
                      p.TgZ(32, "ion-footer", 21),
                      p.TgZ(33, "div", 22),
                      p.TgZ(34, "ion-button", 23),
                      p.NdJ("click", function () {
                        return e.returnToContacts();
                      }),
                      p._UZ(35, "ion-icon", 24),
                      p._uU(36),
                      p.ALo(37, "translate"),
                      p.qZA(),
                      p.TgZ(38, "ion-button", 25),
                      p.NdJ("click", function () {
                        return e.goToPayment();
                      }),
                      p.YNc(39, S, 1, 0, "ion-spinner", 26),
                      p._uU(40),
                      p.ALo(41, "translate"),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.TgZ(42, "ion-fab", 27),
                      p.TgZ(43, "ion-fab-button", 28),
                      p.NdJ("click", function () {
                        return e.goToSupportChat();
                      }),
                      p._UZ(44, "img", 29),
                      p.qZA(),
                      p.qZA()),
                      2 & t &&
                        (p.Q6J("ngClass", p.VKq(33, w, e.scrollHeader)),
                        p.xp6(7),
                        p.hij(
                          " ",
                          p.lcZ(8, 20, "cell_topup_page.order_resume"),
                          " ",
                        ),
                        p.xp6(4),
                        p.Q6J(
                          "src",
                          e.topups.length
                            ? "assets/imgs/cart_added.svg"
                            : "assets/imgs/cart.svg",
                        ),
                        p.xp6(1),
                        p.Q6J("ngIf", e.topups.length),
                        p.xp6(1),
                        p.Q6J("scrollEvents", !0),
                        p.xp6(4),
                        p.Q6J("ngForOf", e.topups)(
                          "ngForTrackBy",
                          e.trackByIndex,
                        ),
                        p.xp6(3),
                        p.Oqu(p.lcZ(21, 22, "cell_topup_page.total_to_pay")),
                        p.xp6(3),
                        p.lnq(
                          "",
                          null == e.topups[0] ||
                            null == e.topups[0].faceValueSelected
                            ? null
                            : e.topups[0].faceValueSelected.currency_symbol,
                          "",
                          p.xi3(24, 24, e.totalPay, "1.2-2"),
                          " ",
                          null == e.topups[0] ||
                            null == e.topups[0].faceValueSelected
                            ? null
                            : e.topups[0].faceValueSelected.local_currency,
                          "",
                        ),
                        p.xp6(2),
                        p.ekj("checked", e.isTopupConfirmed),
                        p.xp6(1),
                        p.ekj("active", e.isTopupConfirmed),
                        p.xp6(3),
                        p.Oqu(p.lcZ(30, 27, "cell_topup_page.accept_terms")),
                        p.xp6(7),
                        p.hij(
                          " ",
                          p.lcZ(37, 29, "cell_topup_page.add_another"),
                          " ",
                        ),
                        p.xp6(2),
                        p.Q6J(
                          "disabled",
                          !e.isTopupConfirmed || e.isPaymentLoading,
                        ),
                        p.xp6(1),
                        p.Q6J("ngIf", e.isPaymentLoading),
                        p.xp6(1),
                        p.hij(
                          " ",
                          p.lcZ(41, 31, "cell_topup_page.go_to_pay"),
                          " ",
                        )));
                  },
                  directives: [
                    a.Gu,
                    o.mk,
                    a.sr,
                    a.Sm,
                    a.fG,
                    a.gu,
                    a.wd,
                    o.O5,
                    a.W2,
                    a.Nd,
                    a.wI,
                    a.q_,
                    o.sg,
                    a.fr,
                    a.YG,
                    a.IJ,
                    a.W4,
                    a.Ie,
                    a.BJ,
                    a.Q$,
                    a.yW,
                    a.yp,
                    a.PQ,
                  ],
                  pipes: [g.X$, o.JJ, _.W, h.r, o.gd],
                  styles: [
                    ".pay-btn-spinner[_ngcontent-%COMP%]{width:18px;height:18px;color:currentColor;margin-right:6px}.footer-spacer[_ngcontent-%COMP%]{height:120px}.summary-list[_ngcontent-%COMP%]{background:transparent;padding-top:0;margin-top:5px}.summary-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]{border-bottom:1px solid var(--rr-ds-hairline)}.summary-list[_ngcontent-%COMP%]   ion-item[_ngcontent-%COMP%]::part(native){padding-inline-start:0;background:transparent}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]{position:relative;--inner-padding-end: 0px;--padding-top: 15px;--padding-bottom: 15px;--padding-start: 0}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]:first-of-type{--padding-top: 0}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]{display:flex;flex-wrap:wrap;width:100%;align-items:flex-start}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   h2[_ngcontent-%COMP%]{font-size:16px;font-weight:bold}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   h2.ts-name[_ngcontent-%COMP%]{font-size:16px;font-weight:700;color:#1a1d2e;line-height:1.2;letter-spacing:-.1px;margin:0}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   p[_ngcontent-%COMP%]{font-size:16px;margin-bottom:.5em}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-avatar.rr-avatar[_ngcontent-%COMP%]{margin-top:4px;margin-inline-end:15px;align-self:flex-start}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]{flex:1}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   .ts-row[_ngcontent-%COMP%]{display:flex;align-items:flex-start;justify-content:space-between;grid-gap:12px;gap:12px}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   .ts-left[_ngcontent-%COMP%]{flex:1;min-width:0}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   .ts-right[_ngcontent-%COMP%]{flex-shrink:0;width:35%;display:flex;flex-direction:column;align-items:center;justify-content:flex-start;align-self:flex-start;text-align:center;position:relative}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   p.ts-phone[_ngcontent-%COMP%]{margin:4px 0 0;display:inline-flex;align-items:center;grid-gap:6px;gap:6px;font-size:14px;font-weight:500;color:var(--ion-color-primary);letter-spacing:.1px}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   p.ts-phone.nauta[_ngcontent-%COMP%]{font-size:13px}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   p.ts-meta-line[_ngcontent-%COMP%]{margin:6px 0 0;display:flex;align-items:flex-start;grid-gap:7px;gap:7px;font-size:13.5px;line-height:1.35;color:var(--ion-color-darkgray-alt);font-weight:400}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   p.ts-meta-line[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:15px;color:var(--ion-color-gray-alt);flex-shrink:0;margin-top:1px}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   p.ts-meta-line[_ngcontent-%COMP%]   ion-text[_ngcontent-%COMP%]{display:inline-flex;align-items:flex-start;grid-gap:7px;gap:7px}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   p.ts-meta-line.ts-carrier[_ngcontent-%COMP%]{color:var(--ion-color-darkgray-alt)}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   p.ts-meta-line.ts-receive[_ngcontent-%COMP%]{font-weight:700;color:#1a1d2e}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   p.ts-meta-line.ts-bonus[_ngcontent-%COMP%]{font-size:12.5px;font-style:italic;color:var(--ion-color-gray-alt)}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   p.ts-meta-line[_ngcontent-%COMP%]:empty{display:none}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   .ts-discount-container[_ngcontent-%COMP%]{text-align:center;width:100%;margin-top:-14px}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   .ts-discount-container[_ngcontent-%COMP%]   ion-badge[_ngcontent-%COMP%]{font-size:9px;border-radius:10px;padding:5px 7px;margin-bottom:-.8em;position:relative;z-index:1;top:9px}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   .ts-discount-container[_ngcontent-%COMP%]   .ts-price-container[_ngcontent-%COMP%]{background:#f0f0f0;border-radius:7px;padding:.9em .4em .5em}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   .ts-discount-container[_ngcontent-%COMP%]   .ts-price-container[_ngcontent-%COMP%]   .price[_ngcontent-%COMP%]{font-size:14px;font-weight:bold;color:var(--ion-color-primary);text-align:center;white-space:nowrap;margin:0}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   .ts-discount-container[_ngcontent-%COMP%]   .ts-price-container[_ngcontent-%COMP%]   .price.price-before-discount[_ngcontent-%COMP%]{font-size:11px;text-decoration:line-through;color:var(--ion-color-darkgray-alt);font-weight:500;margin-bottom:3px}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   .ts-price-plain[_ngcontent-%COMP%]{font-size:14px;font-weight:bold;color:var(--ion-color-primary);white-space:nowrap;margin:0;text-align:center;width:100%}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   .ts-remove-link[_ngcontent-%COMP%]{margin-top:8px;display:inline-flex;align-items:center;grid-gap:4px;gap:4px;background:none;border:none;padding:4px 6px;font-size:12px;font-weight:500;color:var(--ion-color-gray-alt);cursor:pointer;-webkit-tap-highlight-color:transparent;letter-spacing:.1px}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   .ts-remove-link[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:14px;color:var(--ion-color-gray-alt)}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   .ts-remove-link[_ngcontent-%COMP%]:active{opacity:.6}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   .reservation-checkbox[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:12px;gap:12px;margin-top:5px;width:100%;padding:10px 16px;border-radius:20px;cursor:pointer;-webkit-tap-highlight-color:transparent;margin-bottom:15px;background:#f6f2ff;border-color:#ebe7ff}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   .reservation-checkbox[_ngcontent-%COMP%]   .reservation-check[_ngcontent-%COMP%]{flex-shrink:0;width:22px;height:22px;border-radius:6px;background:#6a6cec;display:flex;align-items:center;justify-content:center}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   .reservation-checkbox[_ngcontent-%COMP%]   .reservation-check[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:14px;color:#fff}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   .reservation-checkbox[_ngcontent-%COMP%]   .reservation-check[_ngcontent-%COMP%]:not(.active){background:#C4C7D4}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   .reservation-checkbox[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]{white-space:normal;font-size:14px;font-weight:500;color:#4f4db2;margin:0;flex:1;line-height:1.5}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]   .summary-item-content[_ngcontent-%COMP%]   .reservation-checkbox[_ngcontent-%COMP%]   ion-label.preReservationLabelDisabled[_ngcontent-%COMP%]{text-decoration:line-through;color:#8a8fa8}.summary-list[_ngcontent-%COMP%]   ion-item.summary-item[_ngcontent-%COMP%]::part(native){min-height:8em}.summary-list[_ngcontent-%COMP%]   .remove-btn-legacy[_ngcontent-%COMP%]{position:absolute;right:.4em;bottom:.6em;width:32px;height:32px;border-radius:12px;--background: transparent;--background-hover: rgba(0, 0, 0, .04);--background-activated: rgba(0, 0, 0, .06);color:#b8bfce}.summary-list[_ngcontent-%COMP%]   .remove-btn-legacy[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:16px}.summary-list[_ngcontent-%COMP%]   .remove-btn-legacy[_ngcontent-%COMP%]::part(native){border-radius:12px;box-shadow:none}.summary-list[_ngcontent-%COMP%]   ion-item.total-item[_ngcontent-%COMP%]{margin-bottom:1em;padding-right:3px;--inner-padding-end: 0px;--padding-end: 0px}.summary-list[_ngcontent-%COMP%]   ion-item.total-item[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]{display:flex;justify-content:flex-end;margin:0;flex:1}.summary-list[_ngcontent-%COMP%]   ion-item.total-item[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   .left-container[_ngcontent-%COMP%]{font-weight:bold;font-size:15px;margin-right:.5em;padding-top:.15em}.summary-list[_ngcontent-%COMP%]   ion-item.total-item[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   .right-container[_ngcontent-%COMP%]   .total-amount[_ngcontent-%COMP%]{font-size:16px;font-weight:bold}.summary-list[_ngcontent-%COMP%]   ion-item.total-item[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]   .right-container[_ngcontent-%COMP%]   .total-currency[_ngcontent-%COMP%]{font-size:146px}.summary-list[_ngcontent-%COMP%]   ion-item.legals-item[_ngcontent-%COMP%]{margin-top:10px;margin-bottom:15px;align-items:center;border-bottom:0;--background: transparent}.summary-list[_ngcontent-%COMP%]   ion-item.legals-item[_ngcontent-%COMP%]   ion-toggle[_ngcontent-%COMP%]{--handle-background: #fff;--background: #e7e8f4;--background-checked: #6a6cec;margin-inline:3px;zoom:.8;width:3.5em}.summary-list[_ngcontent-%COMP%]   ion-item.legals-item[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]{margin:0 0 0 2px;font-size:12px;color:#6a7386;--color: #6a7386}.ts-total-card[_ngcontent-%COMP%]{display:flex;align-items:baseline;justify-content:space-between;background:#fff;border:1px solid #E9ECF4;border-radius:16px;box-shadow:0 2px 8px #0000000f;padding:16px 18px;margin:8px 0 12px}.ts-total-label[_ngcontent-%COMP%]{font-size:16px;font-weight:800;color:var(--ion-color-dark);text-transform:uppercase;letter-spacing:.3px}.ts-total-amount[_ngcontent-%COMP%]{font-size:18px;font-weight:800}.ts-terms-card[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:12px;gap:12px;background:#fff;border-radius:20px;box-shadow:0 2px 8px #0000000f;padding:14px 16px;margin-bottom:16px;cursor:pointer;-webkit-tap-highlight-color:transparent}.ts-terms-check[_ngcontent-%COMP%]{flex-shrink:0;width:22px;height:22px;border-radius:6px;border:2px solid #C4C7D4;display:flex;align-items:center;justify-content:center;transition:background .15s ease,border-color .15s ease}.ts-terms-check[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:14px;color:#fff;font-weight:bold}.ts-terms-check.active[_ngcontent-%COMP%]{background:#6a6cec;border-color:#6a6cec}.ts-terms-text[_ngcontent-%COMP%]{font-size:12px;font-weight:400;color:#5c6788;line-height:1.4}.actions-container[_ngcontent-%COMP%]{display:flex;flex-direction:column;width:100%;align-items:center;justify-content:center;grid-gap:8px;gap:8px}.ts-terms-check[_ngcontent-%COMP%]   .check-icon[_ngcontent-%COMP%], .reservation-check[_ngcontent-%COMP%]   .check-icon[_ngcontent-%COMP%]{display:block;opacity:0;transform:scale(.4);transition:opacity .15s ease-out,transform .15s cubic-bezier(.34,1.56,.64,1)}.ts-terms-check.active[_ngcontent-%COMP%]   .check-icon[_ngcontent-%COMP%], .reservation-check.active[_ngcontent-%COMP%]   .check-icon[_ngcontent-%COMP%]{opacity:1;transform:scale(1)}@media (prefers-reduced-motion: reduce){.ts-terms-check[_ngcontent-%COMP%]   .check-icon[_ngcontent-%COMP%], .reservation-check[_ngcontent-%COMP%]   .check-icon[_ngcontent-%COMP%]{transition:none}}.cart-circle[_ngcontent-%COMP%]{width:50px;height:50px;background:white;box-shadow:var(--default-btn-shadow);border-radius:50%;position:relative;display:flex;justify-content:center;align-items:center}.cart-circle[_ngcontent-%COMP%]   ion-icon.cart-icon-el[_ngcontent-%COMP%]{width:20px;height:20px;color:var(--ion-color-primary)}.cart-circle[_ngcontent-%COMP%]   .cart-badge-el[_ngcontent-%COMP%]{position:absolute;top:38px;background:var(--ion-color-secondary);color:#fff;border-radius:50%;width:20px;height:20px;font-size:11px;font-weight:600;display:flex;align-items:center;justify-content:center}.cart-circle[_ngcontent-%COMP%]   .cart-badge-num[_ngcontent-%COMP%]{display:block}",
                  ],
                  changeDetection: 0,
                })),
                t
              );
            })(),
          },
        ];
      let q = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = p.oAB({ type: t })),
          (t.ɵinj = p.cJS({ imports: [[c.Bz.forChild(A)], c.Bz] })),
          t
        );
      })();
      var U = n(22522);
      let V = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = p.oAB({ type: t })),
          (t.ɵinj = p.cJS({ imports: [[o.ez, i.u5, a.Pc, q, g.aw, U.D]] })),
          t
        );
      })();
    },
  },
]);
