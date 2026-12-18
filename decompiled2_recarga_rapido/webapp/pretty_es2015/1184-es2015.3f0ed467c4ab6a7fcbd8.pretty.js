"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [1184, 7311],
  {
    99656: function (e, t, n) {
      n.d(t, {
        W: function () {
          return i;
        },
      });
      var o = n(88720);
      let i = (() => {
        class e {
          transform(e) {
            return e
              ? e
                  .toUpperCase()
                  .replace(/./g, (e) =>
                    String.fromCodePoint(127397 + e.charCodeAt(0)),
                  )
              : "";
          }
        }
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵpipe = o.Yjl({ name: "flagEmoji", type: e, pure: !0 })),
          e
        );
      })();
    },
    18692: function (e, t, n) {
      n.d(t, {
        K: function () {
          return l;
        },
      });
      var o = n(38583),
        i = n(3679),
        a = n(5469),
        r = n(94490),
        s = n(22522),
        c = n(88720);
      let l = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = c.oAB({ type: e })),
          (e.ɵinj = c.cJS({ imports: [[o.ez, i.u5, i.UX, a.aw, r.Pc, s.D]] })),
          e
        );
      })();
    },
    39449: function (e, t, n) {
      n.d(t, {
        S: function () {
          return d;
        },
      });
      var o = n(38583),
        i = n(3679),
        a = n(5469),
        r = n(94490),
        s = n(22522),
        c = n(57311),
        l = n(18692),
        p = n(88720);
      let d = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = p.oAB({ type: e })),
          (e.ɵinj = p.cJS({
            imports: [
              [o.ez, i.u5, i.UX, a.aw, r.Pc, s.D, c.AddCardModalModule, l.K],
            ],
          })),
          e
        );
      })();
    },
    57311: function (e, t, n) {
      (n.r(t),
        n.d(t, {
          AddCardModalModule: function () {
            return y;
          },
        }));
      var o = n(38583),
        i = n(3679),
        a = n(5469),
        r = n(94490),
        s = n(34481),
        c = n(96750),
        l = n(88720);
      const p = [{ path: "", component: c.l }];
      let d = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = l.oAB({ type: e })),
          (e.ɵinj = l.cJS({ imports: [[s.Bz.forChild(p)], s.Bz] })),
          e
        );
      })();
      var u = n(80680),
        h = n(93319),
        _ = n(22522),
        g = n(18692);
      let y = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = l.oAB({ type: e })),
          (e.ɵinj = l.cJS({
            imports: [[o.ez, i.u5, i.UX, a.aw, r.Pc, d, u.J7, h.UV, _.D, g.K]],
          })),
          e
        );
      })();
    },
    51184: function (e, t, n) {
      (n.r(t),
        n.d(t, {
          TopupPaymentPageModule: function () {
            return N;
          },
        }));
      var o = n(38583),
        i = n(3679),
        a = n(94490),
        r = n(34481),
        s = n(97582),
        c = n(29478),
        l = n(50970),
        p = n(85650),
        d = n(88720),
        u = n(51863),
        h = n(88270),
        _ = n(5469),
        g = n(71276),
        y = n(48129),
        f = n(49723),
        m = n(99656);
      function v(e, t) {
        if ((1 & e && (d.TgZ(0, "ion-badge", 17), d._uU(1), d.qZA()), 2 & e)) {
          const e = d.oxw();
          (d.xp6(1), d.hij(" ", e.topups.length, " "));
        }
      }
      function P(e, t) {
        if ((1 & e && (d.TgZ(0, "span", 46), d._uU(1), d.qZA()), 2 & e)) {
          const e = d.oxw().$implicit;
          (d.xp6(1), d.Oqu(e.contactSelected.name));
        }
      }
      function b(e, t) {
        if ((1 & e && d._UZ(0, "span", 47), 2 & e)) {
          const e = d.oxw().$implicit;
          d.Q6J("innerHTML", e.faceValueSelected.display_receive, d.oJD);
        }
      }
      function S(e, t) {
        if (
          (1 & e &&
            (d.TgZ(0, "span", 48),
            d._UZ(1, "ion-icon", 49),
            d._UZ(2, "span", 50),
            d.qZA()),
          2 & e)
        ) {
          const e = d.oxw().$implicit;
          (d.xp6(2),
            d.Q6J(
              "innerHTML",
              e.faceValueSelected.display_receive_bonus,
              d.oJD,
            ));
        }
      }
      function C(e, t) {
        if (
          (1 & e &&
            (d.TgZ(0, "span", 51),
            d._UZ(1, "ion-icon", 52),
            d._UZ(2, "span", 50),
            d.qZA()),
          2 & e)
        ) {
          const e = d.oxw().$implicit;
          (d.xp6(2),
            d.Q6J(
              "innerHTML",
              e.faceValueSelected.display_unavailable_bonus,
              d.oJD,
            ));
        }
      }
      function E(e, t) {
        if (
          (1 & e && (d.TgZ(0, "span", 51), d._UZ(1, "span", 50), d.qZA()),
          2 & e)
        ) {
          const e = d.oxw().$implicit;
          (d.xp6(1),
            d.Q6J(
              "innerHTML",
              e.faceValueSelected.display_receive_bonus_disabled_reservation,
              d.oJD,
            ));
        }
      }
      function O(e, t) {
        if ((1 & e && d._UZ(0, "span", 53), 2 & e)) {
          const e = d.oxw().$implicit;
          d.Q6J("innerHTML", e.faceValueSelected.display_discount, d.oJD);
        }
      }
      function T(e, t) {
        if (
          (1 & e &&
            (d.TgZ(0, "div", 35),
            d.TgZ(1, "div", 36),
            d.TgZ(2, "div", 37),
            d.YNc(3, P, 2, 1, "span", 38),
            d.TgZ(4, "span", 39),
            d._uU(5),
            d.qZA(),
            d.YNc(6, b, 1, 1, "span", 40),
            d.YNc(7, S, 3, 1, "span", 41),
            d.YNc(8, C, 3, 1, "span", 42),
            d.YNc(9, E, 2, 1, "span", 42),
            d.qZA(),
            d.TgZ(10, "div", 43),
            d.YNc(11, O, 1, 1, "span", 44),
            d.TgZ(12, "span", 45),
            d._uU(13),
            d.qZA(),
            d.qZA(),
            d.qZA(),
            d.qZA()),
          2 & e)
        ) {
          const e = t.$implicit;
          (d.xp6(3),
            d.Q6J(
              "ngIf",
              null == e.contactSelected ? null : e.contactSelected.name,
            ),
            d.xp6(2),
            d.Oqu(
              null != e.contactSelected && e.contactSelected.phone_code
                ? "+" + e.contactSelected.phone_number
                : null == e.contactSelected
                  ? null
                  : e.contactSelected.phone_number,
            ),
            d.xp6(1),
            d.Q6J(
              "ngIf",
              null == e.faceValueSelected
                ? null
                : e.faceValueSelected.display_receive,
            ),
            d.xp6(1),
            d.Q6J(
              "ngIf",
              (null == e.faceValueSelected
                ? null
                : e.faceValueSelected.display_receive_bonus) &&
                (!(
                  null != e.faceValueSelected &&
                  e.faceValueSelected.isOnPreReservation
                ) ||
                  (null == e.faceValueSelected
                    ? null
                    : e.faceValueSelected.isPreReservationConfirmed)),
            ),
            d.xp6(1),
            d.Q6J(
              "ngIf",
              !(
                null != e.faceValueSelected &&
                e.faceValueSelected.isOnPreReservation
              ) &&
                !(
                  null != e.faceValueSelected &&
                  e.faceValueSelected.isOnPromotion
                ) &&
                (null == e.faceValueSelected
                  ? null
                  : e.faceValueSelected.display_unavailable_bonus),
            ),
            d.xp6(1),
            d.Q6J(
              "ngIf",
              (null == e.faceValueSelected
                ? null
                : e.faceValueSelected.isOnPreReservation) &&
                !(
                  null != e.faceValueSelected &&
                  e.faceValueSelected.isPreReservationConfirmed
                ) &&
                (null == e.faceValueSelected
                  ? null
                  : e.faceValueSelected
                      .display_receive_bonus_disabled_reservation),
            ),
            d.xp6(2),
            d.Q6J(
              "ngIf",
              null == e.faceValueSelected
                ? null
                : e.faceValueSelected.display_discount,
            ),
            d.xp6(2),
            d.Oqu(
              null == e.faceValueSelected
                ? null
                : e.faceValueSelected.display_price,
            ));
        }
      }
      function x(e, t) {
        if (1 & e) {
          const e = d.EpF();
          (d.TgZ(0, "div", 27),
            d.TgZ(1, "button", 28),
            d.NdJ("click", function () {
              const t = d.CHM(e).$implicit;
              return (t.open = !t.open);
            }),
            d.TgZ(2, "span", 29),
            d._uU(3),
            d.ALo(4, "flagEmoji"),
            d.qZA(),
            d.TgZ(5, "span", 30),
            d._uU(6),
            d.qZA(),
            d._UZ(7, "ion-icon", 31),
            d.qZA(),
            d.TgZ(8, "div", 32),
            d.TgZ(9, "div", 33),
            d.YNc(10, T, 14, 8, "div", 34),
            d.qZA(),
            d.qZA(),
            d.qZA());
        }
        if (2 & e) {
          const e = t.$implicit,
            n = d.oxw(2);
          (d.xp6(3),
            d.Oqu(d.lcZ(4, 8, e.code)),
            d.xp6(3),
            d.lnq(
              "",
              e.countryName,
              " \xb7 ",
              e.topups.length,
              " ",
              1 === e.topups.length ? "recarga" : "recargas",
              "",
            ),
            d.xp6(2),
            d.ekj("expanded", e.open),
            d.xp6(2),
            d.Q6J("ngForOf", e.topups)("ngForTrackBy", n.trackByFn));
        }
      }
      function A(e, t) {
        if (
          (1 & e &&
            (d.TgZ(0, "div", 18),
            d.TgZ(1, "h3", 19),
            d._uU(2),
            d.ALo(3, "translate"),
            d.qZA(),
            d.TgZ(4, "div", 20),
            d.TgZ(5, "div", 21),
            d.TgZ(6, "span", 22),
            d._uU(7),
            d.ALo(8, "translate"),
            d.qZA(),
            d.TgZ(9, "span", 23),
            d._uU(10),
            d.ALo(11, "number"),
            d.qZA(),
            d.qZA(),
            d.YNc(12, x, 11, 10, "div", 24),
            d.TgZ(13, "p", 25),
            d._UZ(14, "ion-icon", 26),
            d._uU(15),
            d.ALo(16, "translate"),
            d.qZA(),
            d.qZA(),
            d.qZA()),
          2 & e)
        ) {
          const e = d.oxw();
          (d.xp6(2),
            d.hij("", d.lcZ(3, 8, "cell_topup_page.order_resume"), ":"),
            d.xp6(5),
            d.Oqu(d.lcZ(8, 10, "cell_topup_page.total_to_pay")),
            d.xp6(3),
            d.lnq(
              "",
              null == e.topups[0] || null == e.topups[0].faceValueSelected
                ? null
                : e.topups[0].faceValueSelected.currency_symbol,
              "",
              d.xi3(11, 12, e.getTotalPay(), "1.2-2"),
              " ",
              null == e.topups[0] || null == e.topups[0].faceValueSelected
                ? null
                : e.topups[0].faceValueSelected.local_currency,
              "",
            ),
            d.xp6(2),
            d.Q6J("ngForOf", e.topupGroups)("ngForTrackBy", e.trackByFn),
            d.xp6(3),
            d.hij(
              " ",
              d.lcZ(16, 15, "cell_topup_page.payment_guarantee_note"),
              " ",
            ));
        }
      }
      function w(e, t) {
        if (1 & e) {
          const e = d.EpF();
          (d.TgZ(0, "payment-gateway", 54),
            d.NdJ("onPaymentGatewaySelected", function (t) {
              return (d.CHM(e), d.oxw().onPaymentGatewaySelected(t));
            })("onPaymentGatewayGoToSummary", function () {
              return (d.CHM(e), d.oxw().returnToSummary());
            })("addCardModeChange", function (t) {
              return (d.CHM(e), d.oxw().onAddCardModeChange(t));
            })("changePaypalVault", function () {
              return (d.CHM(e), d.oxw().onChangePaypalVault());
            }),
            d.qZA());
        }
        if (2 & e) {
          const e = d.oxw();
          d.Q6J("totalPay", e.totalPay)(
            "currency",
            null == e.topups[0]
              ? null
              : e.topups[0].faceValueSelected.local_currency,
          )(
            "currencySymbol",
            null == e.topups[0]
              ? null
              : e.topups[0].faceValueSelected.currency_symbol,
          )("content", e.content)("procedence", e.procedence)(
            "compactMode",
            !0,
          )("paypalVaultEmail", e.paypalVaultEmail);
        }
      }
      function M(e, t) {
        if ((1 & e && d._UZ(0, "ion-icon", 59), 2 & e)) {
          const e = d.oxw(2);
          d.Q6J("src", e.buttonConfig.icon);
        }
      }
      function R(e, t) {
        if (1 & e) {
          const e = d.EpF();
          (d.TgZ(0, "ion-footer"),
            d.TgZ(1, "div", 55),
            d.TgZ(2, "ion-button", 56),
            d.NdJ("click", function () {
              return (d.CHM(e), d.oxw().onClickToPay());
            }),
            d.YNc(3, M, 1, 1, "ion-icon", 57),
            d._uU(4),
            d.ALo(5, "translate"),
            d.qZA(),
            d._UZ(6, "span", 58),
            d.qZA(),
            d.qZA());
        }
        if (2 & e) {
          const e = d.oxw();
          (d.xp6(1),
            d.ekj(
              "rr-btn-shine-wrap--muted",
              e.isPaymentDisabled() || e.isProcessingPayment,
            ),
            d.xp6(1),
            d.Udp(
              "--background",
              null == e.buttonConfig ? null : e.buttonConfig.background,
            )("--color", null == e.buttonConfig ? null : e.buttonConfig.color)(
              "--dynamic-shadow",
              null == e.buttonConfig ? null : e.buttonConfig.shadow,
            )(
              "--dynamic-before-display",
              null == e.buttonConfig ? null : e.buttonConfig.beforeDisplay,
            ),
            d.Q6J("disabled", e.isPaymentDisabled()),
            d.xp6(1),
            d.Q6J("ngIf", null == e.buttonConfig ? null : e.buttonConfig.icon),
            d.xp6(1),
            d.hij(" ", d.lcZ(5, 13, "cell_topup_page.finish_and_pay"), " "));
        }
      }
      const I = function (e) {
          return { "header-bg": e };
        },
        k = function (e, t) {
          return { "pg-addcard-open": e, "pg-blocked": t };
        },
        V = [
          {
            path: "",
            component: (() => {
              class e {
                constructor(e, t, n, o, i, a, r, s, c, l, p) {
                  ((this.route = e),
                    (this._paymentService = t),
                    (this._utilsService = n),
                    (this.navCtrl = o),
                    (this.modalCtrl = i),
                    (this._translate = a),
                    (this._topupService = r),
                    (this.alertCtrl = s),
                    (this._analyticsService = c),
                    (this.platform = l),
                    (this._paypalService = p),
                    (this.scrollHeader = !1),
                    (this.isAddCardOpen = !1),
                    (this.isProcessingPayment = !1),
                    (this.purchaseCompleted = !1),
                    (this.topupGroups = []),
                    (this.procedence = ""),
                    (this.topups = []),
                    (this.totalPay = 0),
                    (this.currency = ""),
                    (this.currency_symbol = ""),
                    (this.topupTypes = {
                      MOBILE: { type: "MOBILE" },
                      NAUTA: { type: "NAUTA" },
                      TOPUP: { type: "TOPUP" },
                      BUNDLE: { type: "BUNDLE" },
                    }),
                    (this.currentTopupType = this.topupTypes.MOBILE),
                    (this.newCardProvider = "CONVERGE"),
                    (this.cardProvider = null),
                    (this.cardSelectedId = null),
                    (this.cardSelectedBrand = null),
                    (this.cardData3dsLookup = null),
                    (this.cardData3dsCompleted = null),
                    (this.walletPayResult = null),
                    (this.buttonConfig = null),
                    (this.paypalVaultEmail = null),
                    (this.paypalVaultEnabled = !1),
                    (this.onBackButtonEvent = null),
                    (this.onCardVerificationSuccess = null),
                    (this.onCardVerification3dsSuccess = null));
                }
                ngOnInit() {}
                ionViewWillEnter() {
                  (this.route.queryParams.subscribe((e) => {
                    this.currentTopupType =
                      "NAUTA" === e.type
                        ? this.topupTypes.NAUTA
                        : this.topupTypes.MOBILE;
                  }),
                    this.platform.ready().then(() => {
                      this.onBackButtonEvent =
                        this.platform.backButton.subscribeWithPriority(
                          1,
                          (e) => {
                            this.returnToSummary();
                          },
                        );
                    }),
                    (this.onCardVerificationSuccess =
                      this._paymentService.onCardVerificationSuccess.subscribe(
                        (e) => {
                          this.processPayment();
                        },
                      )),
                    (this.onCardVerification3dsSuccess =
                      this._paymentService.onCardVerification3dsSuccess.subscribe(
                        (e) => {
                          e &&
                          void 0 !== e.challengeCancel &&
                          !1 !== e.challengeCancel &&
                          "Y" !== e.transStatus
                            ? (this._utilsService.dismissLoading(),
                              this._utilsService.showErrorAlert(
                                this._utilsService.messages
                                  .CANCELLED_3DS_CHALLENGE,
                                this._translate.instant(
                                  "cell_topup_page.payment_declined",
                                ),
                              ))
                            : ((this.cardData3dsCompleted = e),
                              this.processPayment());
                        },
                      )),
                    this.loadData(),
                    this.paypalVaultEnabled &&
                      this._paypalService.getVaultInfo().then((e) => {
                        this.paypalVaultEmail = e.vaultEmail;
                      }),
                    this.checkPayPalResume());
                }
                ionViewDidEnter() {
                  (this._analyticsService.setFirebaseScreenName(
                    "topup_payment",
                    "CellTopupPage_Payment",
                  ),
                    this._analyticsService.logFirebaseEvent(
                      this._analyticsService.CUSTOM_EVENTS
                        .RR_PAGE_VIEW_TOPUP_PAYMENT,
                    ),
                    this.logBeginCheckoutEvent());
                }
                loadData() {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    (this._utilsService.getConfig().subscribe((e) => {
                      ((this.currency = e.currency),
                        (this.currency_symbol = e.currency_symbol),
                        (this.paypalVaultEnabled =
                          !!e.merchant_paypal_vault_enabled),
                        (this.newCardProvider = e.cardProvider
                          ? e.cardProvider
                          : l.y.cardProviders.CONVERGE));
                    }),
                      this._topupService.getTopups().then((e) => {
                        e.length
                          ? ((this.topups = e),
                            this.buildTopupGroups(),
                            this.updateTotalPay())
                          : this.navCtrl.navigateRoot("/home");
                      }));
                  });
                }
                getTotalPay() {
                  let e = 0;
                  for (var t = 0; t < this.topups.length; t++)
                    e += parseFloat(
                      this.topups[t].faceValueSelected.price_after_discount,
                    );
                  return Number(e.toFixed(2));
                }
                updateTotalPay() {
                  this.totalPay = this.getTotalPay();
                }
                onPaymentGatewaySelected(e) {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    null != e
                      ? ((this.cardProvider = e.provider),
                        (this.cardData3dsLookup = e.cardData3dsLookup),
                        (this.cardSelectedId = e.card_id),
                        (this.cardSelectedBrand = e.card_brand),
                        (this.buttonConfig = e.buttonConfig),
                        (this.walletPayResult = e.walletPayResult),
                        (this.cardData3dsCompleted = null),
                        "clickToPay" == e.action &&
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
                      (yield this.PaymentGatewayComponentChild.clickToPay());
                  });
                }
                goToPaymentCompleted(e) {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    this.purchaseCompleted = !0;
                    const t = { total: e, type: this.currentTopupType.type },
                      n = this.buildRecipientsPayload();
                    if (1 === n.length) {
                      const e = n[0];
                      (e.name && (t.recipientName = e.name),
                        e.phone && (t.recipientPhone = e.phone),
                        e.carrier && (t.carrier = e.carrier),
                        e.country && (t.country = e.country));
                    } else if (n.length > 1)
                      try {
                        t.recipients = JSON.stringify(n);
                      } catch (o) {}
                    (this.isAllAwaitingPromotion() &&
                      (t.awaitingPromotion = "1"),
                      yield this.navCtrl.navigateForward(
                        "topup-payment-completed",
                        { queryParams: t },
                      ));
                  });
                }
                buildRecipientsPayload() {
                  return this.topups && 0 !== this.topups.length
                    ? this.topups.map((e) => {
                        const t =
                            (null == e ? void 0 : e.contactSelected) || {},
                          n = (null == e ? void 0 : e.providerSelected) || {},
                          o = (null == e ? void 0 : e.faceValueSelected) || {},
                          i = t.phone_code ? String(t.phone_code) : "",
                          a = t.phone_number ? String(t.phone_number) : "";
                        return {
                          name: t.name ? String(t.name) : "",
                          phone: i || a ? `+${i}${a}` : "",
                          carrier: n.name ? String(n.name) : "",
                          amount: Number(o.send_value || o.amount || 0),
                          currency:
                            o.send_currency ||
                            o.currency ||
                            this.currency ||
                            "",
                          country: t.country_code
                            ? String(t.country_code).toLowerCase()
                            : "",
                        };
                      })
                    : [];
                }
                isAllAwaitingPromotion() {
                  return (
                    !(!this.topups || 0 === this.topups.length) &&
                    this.topups.every((e) => {
                      const t = null == e ? void 0 : e.faceValueSelected;
                      return (
                        !!t &&
                        !!t.isOnPreReservation &&
                        !!t.isPreReservationConfirmed
                      );
                    })
                  );
                }
                ionViewWillLeave() {
                  if (!this.purchaseCompleted) {
                    this._analyticsService.logFirebaseEvent(
                      this._analyticsService.CUSTOM_EVENTS
                        .RR_CHECKOUT_ABANDONED,
                      {
                        product_type: "CellTopup",
                        currency: this.currency,
                        value: this.getTotalPay(),
                      },
                    );
                    const e = (this.topups || []).map((e) => ({
                      topup_type: e.sendTopupTypeSelected || "TOPUP",
                      country: e.contactSelected.country_code,
                      amount: e.faceValueSelected.face_value,
                      receive_amount: e.faceValueSelected.received_value,
                      received_text: e.faceValueSelected.received_message || "",
                      sku_code: e.faceValueSelected.sku_code || "",
                      operator: e.providerSelected.name,
                    }));
                    this._analyticsService.trackCustomerIoEvent(
                      "payment_abandoned",
                      {
                        product_type: "topup",
                        products: e,
                        product_count: e.length,
                        total: this.getTotalPay(),
                      },
                    );
                  }
                }
                processPayment() {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    if (this.isProcessingPayment) return;
                    if (this.cardProvider === l.y.cardProviders.PAYPAL)
                      return void (yield this.processPayPalPayment());
                    const e = this;
                    this.isProcessingPayment = !0;
                    const t = this.cardSelectedId;
                    if (!t)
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
                    let o = {
                      cardProvider: this.cardProvider,
                      cardData3dsCompleted: null,
                      cardData3dsLookup: null,
                      type: "cell_topup",
                      paymentData: {
                        cardProvider: this.cardProvider,
                        cardId: t,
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
                      ((o.cardData3dsCompleted = this.cardData3dsCompleted),
                        (o.cardData3dsCompleted.lookupFullResponse =
                          this.cardData3dsLookup.lookupData),
                        (o.cardData3dsCompleted.browserInfo =
                          this.cardData3dsLookup.browserInfo));
                    else if (
                      this.cardData3dsLookup &&
                      !this.cardData3dsCompleted
                    )
                      try {
                        o.cardData3dsLookup = {
                          threeDSServerTransID:
                            e.cardData3dsLookup.lookupData.threeDSServerTransID,
                          token3ds: e.cardData3dsLookup.tokenData.token_3ds,
                          browserInfo: e.cardData3dsLookup.browserInfo,
                          version3ds: e.cardData3dsLookup.lookupData.version3ds,
                          lookupFullResponse: this.cardData3dsLookup.lookupData,
                        };
                      } catch (i) {
                        o.cardData3dsLookup = null;
                      }
                    for (let a = 0; a < this.topups.length; a++)
                      o.topupData.push({
                        provider_code:
                          this.topups[a].faceValueSelected.provider_code,
                        sku_code: this.topups[a].faceValueSelected.sku_code,
                        country_code:
                          this.topups[a].contactSelected.country_code,
                        phone_code: this.topups[a].contactSelected.phone_code,
                        phone_number:
                          this.topups[a].contactSelected.phone_number,
                        face_value: this.topups[a].faceValueSelected.face_value,
                        isOnPromotion:
                          this.topups[a].faceValueSelected.isOnPromotion,
                        isOnPreReservation:
                          this.topups[a].faceValueSelected.isOnPreReservation,
                        preReservationConfirmed:
                          this.topups[a].faceValueSelected
                            .isPreReservationConfirmed,
                      });
                    try {
                      const t = yield this._topupService.topup(o).toPromise();
                      switch (
                        ("PAYMENT_COMPLETED" !== t.action &&
                          (n(), this._utilsService.dismissLoading()),
                        t.action)
                      ) {
                        case "DUPLICATED_TOPUP":
                          (yield this.presentDuplicatedTopupAlert(
                            t.phone_number,
                          ),
                            (this.isProcessingPayment = !1));
                          break;
                        case "LATE_TOPUP_ON_PROMOTION":
                          (yield this._utilsService.showErrorAlert(
                            this._utilsService.messages.LATE_TOPUP_ON_PROMOTION,
                            this._translate.instant(
                              "cell_topup_page.offer_expired",
                            ),
                          ),
                            this.resetForm(),
                            (this.isProcessingPayment = !1));
                          break;
                        case "PAYMENT_COMPLETED":
                          (n(),
                            this._utilsService.dismissLoading(),
                            this.logPurchaseEvent({
                              order_id: t.order_id,
                              is_first_topup_order: t.is_first_topup_order,
                            }),
                            this._analyticsService.trackCustomerIoEvent(
                              "payment_completed",
                              {
                                product_type: "topup",
                                order_id: t.order_id,
                                total: t.total,
                              },
                            ),
                            yield e.goToPaymentCompleted(t.total));
                          break;
                        default:
                          yield this._paymentService.handleCommonPaymentAction({
                            response: t,
                            modalCtrl: this.modalCtrl,
                            cardData3dsLookup: e.cardData3dsLookup,
                            declinedTitle: this._translate.instant(
                              "cell_topup_page.payment_declined",
                            ),
                            translate: this._translate,
                            setIsProcessing: (e) =>
                              (this.isProcessingPayment = e),
                            onCardDeclined: (e) =>
                              this._analyticsService.logFirebaseEvent(
                                this._analyticsService.CUSTOM_EVENTS
                                  .RR_TOPUP_PAYMENT_DECLINED,
                                {
                                  error_code:
                                    (null == e ? void 0 : e.error_code) || "",
                                  error_reason:
                                    (null == e ? void 0 : e.error_reason) || "",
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
                    } catch (i) {
                      (n(),
                        this._utilsService.dismissLoading(),
                        yield this._utilsService.showErrorAlert(
                          this._utilsService.messages.GENERAL_ERROR,
                        ),
                        (this.isProcessingPayment = !1));
                    }
                  });
                }
                buildCellTopupV3Payload() {
                  const e = [];
                  for (let t = 0; t < this.topups.length; t++)
                    e.push({
                      provider_code:
                        this.topups[t].faceValueSelected.provider_code,
                      sku_code: this.topups[t].faceValueSelected.sku_code,
                      country_code: this.topups[t].contactSelected.country_code,
                      phone_code: this.topups[t].contactSelected.phone_code,
                      phone_number: this.topups[t].contactSelected.phone_number,
                      face_value: this.topups[t].faceValueSelected.face_value,
                      isOnPromotion:
                        this.topups[t].faceValueSelected.isOnPromotion,
                      isOnPreReservation:
                        this.topups[t].faceValueSelected.isOnPreReservation,
                      preReservationConfirmed:
                        this.topups[t].faceValueSelected
                          .isPreReservationConfirmed,
                    });
                  return {
                    cardProvider: l.y.cardProviders.PAYPAL,
                    type: "cell_topup",
                    paymentData: {
                      cardProvider: l.y.cardProviders.PAYPAL,
                      cardId: "paypal",
                      walletPayResult: null,
                      source: "APP",
                      platform: this.platform.is("ios")
                        ? "ios"
                        : this.platform.is("android")
                          ? "android"
                          : null,
                    },
                    topupData: e,
                  };
                }
                onChangePaypalVault() {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    yield this._utilsService.showLoading(!1);
                    const e =
                      yield this._paypalService.initiateAndWaitForApproval(
                        this.buildCellTopupV3Payload(),
                        !0,
                      );
                    (this._utilsService.dismissLoading(),
                      e.approved &&
                        ((this.paypalVaultEmail = null),
                        this._paypalService.getVaultInfo().then((e) => {
                          this.paypalVaultEmail = e.vaultEmail;
                        })));
                  });
                }
                checkPayPalResume() {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    const e = this._paypalService.pendingResume;
                    e &&
                      ((this._paypalService.pendingResume = null),
                      (yield this._topupService.getTopups()).length
                        ? yield this.resumePayPalPhase2(e)
                        : yield this._utilsService.showErrorAlert(
                            "Tu pago fue aprobado en PayPal pero la sesi\xf3n expir\xf3. Inicia el proceso de pago nuevamente.",
                            this._translate.instant(
                              "cell_topup_page.payment_declined",
                            ),
                          ));
                  });
                }
                resumePayPalPhase2(e) {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    this.isProcessingPayment = !0;
                    try {
                      yield this._utilsService.showLoading(!1);
                      const t = yield this._paypalService.captureAndComplete(
                        this.buildCellTopupV3Payload(),
                        e.paypalOrderId,
                        e.rrOrderId,
                      );
                      if ((this._utilsService.dismissLoading(), !t))
                        return (
                          yield this._utilsService.showErrorAlert(
                            this._utilsService.messages.GENERAL_ERROR,
                          ),
                          void (this.isProcessingPayment = !1)
                        );
                      "PAYMENT_COMPLETED" === t.action
                        ? (this.logPurchaseEvent({
                            order_id: t.order_id,
                            is_first_topup_order: t.is_first_topup_order,
                          }),
                          this._analyticsService.trackCustomerIoEvent(
                            "payment_completed",
                            {
                              product_type: "topup",
                              order_id: t.order_id,
                              total: t.total,
                            },
                          ),
                          yield this.goToPaymentCompleted(t.total))
                        : yield this._paymentService.handleCommonPaymentAction({
                            response: t,
                            modalCtrl: this.modalCtrl,
                            cardData3dsLookup: null,
                            declinedTitle: this._translate.instant(
                              "cell_topup_page.payment_declined",
                            ),
                            translate: this._translate,
                            setIsProcessing: (e) => {
                              this.isProcessingPayment = e;
                            },
                            onCardDeclined: (e) =>
                              this._analyticsService.logFirebaseEvent(
                                this._analyticsService.CUSTOM_EVENTS
                                  .RR_TOPUP_PAYMENT_DECLINED,
                                {
                                  error_code:
                                    (null == e ? void 0 : e.error_code) || "",
                                  error_reason:
                                    (null == e ? void 0 : e.error_reason) || "",
                                },
                              ),
                          });
                    } catch (t) {
                      (this._utilsService.dismissLoading(),
                        yield this._utilsService.showErrorAlert(
                          this._utilsService.messages.GENERAL_ERROR,
                        ),
                        (this.isProcessingPayment = !1));
                    }
                  });
                }
                processPayPalPayment() {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    this.isProcessingPayment = !0;
                    try {
                      yield this._utilsService.showLoading(!1);
                      const e = this.buildCellTopupV3Payload(),
                        t =
                          yield this._paypalService.initiateAndWaitForApproval(
                            e,
                          );
                      if (!t.approved)
                        return (
                          this._utilsService.dismissLoading(),
                          void (t.action
                            ? yield this._paymentService.handleCommonPaymentAction(
                                {
                                  response: t,
                                  modalCtrl: this.modalCtrl,
                                  cardData3dsLookup: null,
                                  declinedTitle: this._translate.instant(
                                    "cell_topup_page.payment_declined",
                                  ),
                                  translate: this._translate,
                                  setIsProcessing: (e) => {
                                    this.isProcessingPayment = e;
                                  },
                                  onCardDeclined: (e) =>
                                    this._analyticsService.logFirebaseEvent(
                                      this._analyticsService.CUSTOM_EVENTS
                                        .RR_TOPUP_PAYMENT_DECLINED,
                                      {
                                        error_code:
                                          (null == e ? void 0 : e.error_code) ||
                                          "",
                                        error_reason:
                                          (null == e
                                            ? void 0
                                            : e.error_reason) || "",
                                      },
                                    ),
                                },
                              )
                            : (this.isProcessingPayment = !1))
                        );
                      const n = yield this._paypalService.captureAndComplete(
                        e,
                        t.paypalOrderId,
                        t.rrOrderId,
                      );
                      if ((this._utilsService.dismissLoading(), !n))
                        return (
                          yield this._utilsService.showErrorAlert(
                            this._utilsService.messages.GENERAL_ERROR,
                          ),
                          void (this.isProcessingPayment = !1)
                        );
                      "PAYMENT_COMPLETED" === n.action
                        ? (this.logPurchaseEvent({
                            order_id: n.order_id,
                            is_first_topup_order: n.is_first_topup_order,
                          }),
                          this._analyticsService.trackCustomerIoEvent(
                            "payment_completed",
                            {
                              product_type: "topup",
                              order_id: n.order_id,
                              total: n.total,
                            },
                          ),
                          yield this.goToPaymentCompleted(n.total))
                        : yield this._paymentService.handleCommonPaymentAction({
                            response: n,
                            modalCtrl: this.modalCtrl,
                            cardData3dsLookup: null,
                            declinedTitle: this._translate.instant(
                              "cell_topup_page.payment_declined",
                            ),
                            translate: this._translate,
                            setIsProcessing: (e) => {
                              this.isProcessingPayment = e;
                            },
                            onCardDeclined: (e) =>
                              this._analyticsService.logFirebaseEvent(
                                this._analyticsService.CUSTOM_EVENTS
                                  .RR_TOPUP_PAYMENT_DECLINED,
                                {
                                  error_code:
                                    (null == e ? void 0 : e.error_code) || "",
                                  error_reason:
                                    (null == e ? void 0 : e.error_reason) || "",
                                },
                              ),
                          });
                    } catch (e) {
                      (this._utilsService.dismissLoading(),
                        yield this._utilsService.showErrorAlert(
                          this._utilsService.messages.GENERAL_ERROR,
                        ),
                        (this.isProcessingPayment = !1));
                    }
                  });
                }
                onAddCardModeChange(e) {
                  this.isAddCardOpen = e;
                }
                isPaymentDisabled() {
                  return this.isProcessingPayment || !this.cardSelectedId;
                }
                presentDuplicatedTopupAlert(e) {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    yield (yield this.alertCtrl.create({
                      cssClass: "custom-alert",
                      header: this._translate.instant(
                        "cell_topup_page.duplicated_topup_header",
                      ),
                      message:
                        this._translate.instant(
                          "cell_topup_page.duplicated_topup_msg_1",
                        ) +
                        e +
                        this._translate.instant(
                          "cell_topup_page.duplicated_topup_msg_2",
                        ),
                      buttons: [
                        {
                          text: this._translate.instant(
                            "cell_topup_page.duplicated_topup_btn_1",
                          ),
                          cssClass: "custom-alert-accept-btn",
                          handler: () =>
                            (0, s.mG)(this, void 0, void 0, function* () {
                              yield this.navCtrl.navigateRoot("topup-contact", {
                                queryParams: {
                                  type: "MOBILE",
                                  view: "history",
                                },
                              });
                            }),
                        },
                      ],
                    })).present();
                  });
                }
                goToSupportChat() {
                  this._utilsService.openSupportChat();
                }
                returnToSummary() {
                  this.navCtrl.navigateBack("/topup-summary", {
                    queryParams: { type: this.currentTopupType.type },
                  });
                }
                returnToContacts() {
                  this.navCtrl.navigateBack("/topup-contact", {
                    queryParams: { type: this.currentTopupType.type },
                  });
                }
                goBack() {}
                resetForm() {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    this.returnToContacts();
                  });
                }
                ngOnDestroy() {
                  (this.onBackButtonEvent.unsubscribe(),
                    this.onCardVerificationSuccess.unsubscribe(),
                    this.onCardVerification3dsSuccess.unsubscribe());
                }
                getFlagEmoji(e) {
                  return this._utilsService.getFlagEmoji(e);
                }
                buildTopupGroups() {
                  const e = {},
                    t = [];
                  let n;
                  try {
                    n = new Intl.DisplayNames(["en"], { type: "region" });
                  } catch (o) {}
                  (this.topups.forEach((o) => {
                    var i;
                    const a = (
                      (null === (i = o.contactSelected) || void 0 === i
                        ? void 0
                        : i.country_code) || ""
                    ).toLowerCase();
                    if (!e[a]) {
                      let o = a.toUpperCase();
                      try {
                        n && (o = n.of(a.toUpperCase()) || o);
                      } catch (r) {}
                      ((e[a] = {
                        code: a,
                        countryName: o,
                        topups: [],
                        open: !1,
                      }),
                        t.push(a));
                    }
                    e[a].topups.push(o);
                  }),
                    (this.topupGroups = t.map((t) => e[t])));
                }
                onScroll(e) {
                  this.scrollHeader = e.detail.scrollTop >= p.V;
                }
                logBeginCheckoutEvent() {
                  let e = {
                    currency: this.currency,
                    value: this.getTotalPay(),
                    items: [],
                  };
                  for (let n = 0; n < this.topups.length; n++)
                    e.items.push(
                      this._topupService.getTopupInfoForAnalyticService(
                        this.topups[n],
                        "FIREBASE",
                      ),
                    );
                  this._analyticsService.logFirebaseEvent(
                    this._analyticsService.FIREBASE_EVENTS.BEGIN_CHECKOUT,
                    e,
                  );
                  let t = {
                    fb_content_id: [],
                    fb_content: [],
                    fb_content_type: [],
                    fb_price: [],
                    discount: [],
                    discount_code: [],
                    fb_quantity: [],
                    fb_currency: null,
                  };
                  for (let n = 0; n < this.topups.length; n++) {
                    let e = this._topupService.getTopupInfoForAnalyticService(
                      this.topups[n],
                      "FACEBOOK",
                    );
                    (t.fb_content_id.push(e.fb_content_id),
                      t.fb_content.push(e.fb_content),
                      t.fb_content_type.push(e.fb_content_type),
                      t.fb_price.push(e.fb_price),
                      t.discount.push(e.discount),
                      t.discount_code.push(e.discount_code),
                      t.fb_quantity.push(e.fb_quantity),
                      (t.fb_currency = e.fb_currency));
                  }
                  this._analyticsService.logFacebookEvent(
                    this._analyticsService.FACEBOOK_EVENTS.INITIATED_CHECKOUT,
                    t,
                  );
                }
                logPurchaseEvent(e = {}) {
                  try {
                    let t = {
                      currency: this.currency,
                      value: this.getTotalPay(),
                      transaction_id: e.order_id,
                      items: [],
                    };
                    for (let e = 0; e < this.topups.length; e++)
                      t.items.push(
                        this._topupService.getTopupInfoForAnalyticService(
                          this.topups[e],
                          "FIREBASE",
                        ),
                      );
                    (this._analyticsService.logFirebaseEvent(
                      this._analyticsService.CUSTOM_EVENTS
                        .RR_TOPUP_PAYMENT_COMPLETED,
                      t,
                    ),
                      this._analyticsService.logFirebaseEvent(
                        this._analyticsService.FIREBASE_EVENTS.PURCHASE,
                        Object.assign(
                          Object.assign({}, t),
                          this._analyticsService.getAttributionEventParams(),
                        ),
                      ),
                      this._analyticsService.logBranchPurchase({
                        revenue: this.getTotalPay(),
                        currency: this.currency,
                        transactionId: e.order_id,
                        affiliation: "topup",
                        contentIds: this.topups
                          .map((e) => (null == e ? void 0 : e.id))
                          .filter((e) => null != e),
                      }));
                    let n = {
                      fb_content_id: [],
                      fb_content: [],
                      fb_content_type: [],
                      fb_price: [],
                      discount: [],
                      discount_code: [],
                      fb_quantity: [],
                      fb_currency: null,
                      fb_order_id: null,
                      fb_receipt_id: null,
                      fb_revenue: 0,
                    };
                    for (let o = 0; o < this.topups.length; o++) {
                      let t = this._topupService.getTopupInfoForAnalyticService(
                        this.topups[o],
                        "FACEBOOK",
                      );
                      (n.fb_content_id.push(t.fb_content_id),
                        n.fb_content.push(t.fb_content),
                        n.fb_content_type.push(t.fb_content_type),
                        n.fb_price.push(t.fb_price),
                        n.discount.push(t.discount),
                        n.discount_code.push(t.discount_code),
                        n.fb_quantity.push(t.fb_quantity),
                        (n.fb_currency = t.fb_currency),
                        (n.fb_order_id = e.order_id),
                        (n.fb_receipt_id = e.order_id),
                        (n.fb_revenue += t.price_after_discount));
                    }
                    (this._analyticsService.logFacebookEvent(
                      this._analyticsService.FACEBOOK_EVENTS.PURCHASE,
                      n,
                    ),
                      e.is_first_topup_order &&
                        this._analyticsService.logFacebookEvent(
                          this._analyticsService.FACEBOOK_EVENTS.FIRST_PURCHASE,
                          n,
                        ));
                  } catch (t) {
                    console.log(t);
                  }
                }
                trackByFn(e, t) {
                  return (null == t ? void 0 : t.id) || e;
                }
              }
              return (
                (e.ɵfac = function (t) {
                  return new (t || e)(
                    d.Y36(r.gz),
                    d.Y36(u.t),
                    d.Y36(h.F),
                    d.Y36(a.SH),
                    d.Y36(a.IN),
                    d.Y36(_.sK),
                    d.Y36(g.F),
                    d.Y36(a.Br),
                    d.Y36(y.y),
                    d.Y36(a.t4),
                    d.Y36(f.a),
                  );
                }),
                (e.ɵcmp = d.Xpm({
                  type: e,
                  selectors: [["app-topup-payment"]],
                  viewQuery: function (e, t) {
                    if ((1 & e && (d.Gf(c.$, 5), d.Gf(a.W2, 5)), 2 & e)) {
                      let e;
                      (d.iGM((e = d.CRH())) &&
                        (t.PaymentGatewayComponentChild = e.first),
                        d.iGM((e = d.CRH())) && (t.content = e.first));
                    }
                  },
                  decls: 23,
                  vars: 16,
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
                    ["slot", "end"],
                    [1, "cart-button", 3, "click"],
                    [3, "src"],
                    ["slot", "end", "class", "cart-badge", 4, "ngIf"],
                    [
                      1,
                      "ion-padding",
                      3,
                      "scrollEvents",
                      "ngClass",
                      "ionScroll",
                    ],
                    ["class", "os", 4, "ngIf"],
                    [1, "select-payment"],
                    ["size", "12", 1, "ion-no-padding"],
                    [
                      3,
                      "totalPay",
                      "currency",
                      "currencySymbol",
                      "content",
                      "procedence",
                      "compactMode",
                      "paypalVaultEmail",
                      "onPaymentGatewaySelected",
                      "onPaymentGatewayGoToSummary",
                      "addCardModeChange",
                      "changePaypalVault",
                      4,
                      "ngIf",
                    ],
                    [4, "ngIf"],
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
                    ["slot", "end", 1, "cart-badge"],
                    [1, "os"],
                    [1, "section-title"],
                    [1, "os-card"],
                    [1, "os-total"],
                    [1, "os-total-label"],
                    [1, "os-total-amount"],
                    [
                      "class",
                      "os-group",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [1, "os-support"],
                    ["src", "assets/imgs/user_search_red.svg"],
                    [1, "os-group"],
                    [1, "os-group-header", 3, "click"],
                    [1, "os-group-flag"],
                    [1, "os-group-label"],
                    ["name", "chevron-down-outline", 1, "os-group-chevron"],
                    [1, "os-group-body"],
                    [1, "os-group-body-inner"],
                    [
                      "class",
                      "os-contact",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [1, "os-contact"],
                    [1, "os-contact-row"],
                    [1, "os-contact-left"],
                    ["class", "os-contact-name", 4, "ngIf"],
                    [1, "os-contact-phone"],
                    ["class", "os-contact-receive", 3, "innerHTML", 4, "ngIf"],
                    ["class", "os-contact-bonus", 4, "ngIf"],
                    ["class", "os-contact-warning", 4, "ngIf"],
                    [1, "os-contact-right"],
                    ["class", "os-contact-discount", 3, "innerHTML", 4, "ngIf"],
                    [1, "os-contact-price"],
                    [1, "os-contact-name"],
                    [1, "os-contact-receive", 3, "innerHTML"],
                    [1, "os-contact-bonus"],
                    ["name", "gift-outline"],
                    [3, "innerHTML"],
                    [1, "os-contact-warning"],
                    ["name", "warning-outline"],
                    [1, "os-contact-discount", 3, "innerHTML"],
                    [
                      3,
                      "totalPay",
                      "currency",
                      "currencySymbol",
                      "content",
                      "procedence",
                      "compactMode",
                      "paypalVaultEmail",
                      "onPaymentGatewaySelected",
                      "onPaymentGatewayGoToSummary",
                      "addCardModeChange",
                      "changePaypalVault",
                    ],
                    [1, "rr-btn-shine-wrap"],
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
                  template: function (e, t) {
                    (1 & e &&
                      (d.TgZ(0, "ion-header", 0),
                      d.TgZ(1, "ion-toolbar"),
                      d.TgZ(2, "ion-buttons", 1),
                      d.TgZ(3, "ion-button", 2),
                      d.NdJ("click", function () {
                        return t.returnToSummary();
                      }),
                      d._UZ(4, "ion-icon", 3),
                      d.qZA(),
                      d.qZA(),
                      d.TgZ(5, "ion-title"),
                      d.TgZ(6, "span"),
                      d._uU(7),
                      d.ALo(8, "translate"),
                      d.qZA(),
                      d.qZA(),
                      d.TgZ(9, "ion-buttons", 4),
                      d.TgZ(10, "ion-button", 5),
                      d.NdJ("click", function () {
                        return t.returnToSummary();
                      }),
                      d.TgZ(11, "div"),
                      d._UZ(12, "ion-icon", 6),
                      d.YNc(13, v, 2, 1, "ion-badge", 7),
                      d.qZA(),
                      d.qZA(),
                      d.qZA(),
                      d.qZA(),
                      d.qZA(),
                      d.TgZ(14, "ion-content", 8),
                      d.NdJ("ionScroll", function (e) {
                        return t.onScroll(e);
                      }),
                      d.YNc(15, A, 17, 17, "div", 9),
                      d.TgZ(16, "ion-row", 10),
                      d.TgZ(17, "ion-col", 11),
                      d.YNc(18, w, 1, 7, "payment-gateway", 12),
                      d.qZA(),
                      d.qZA(),
                      d.qZA(),
                      d.YNc(19, R, 7, 15, "ion-footer", 13),
                      d.TgZ(20, "ion-fab", 14),
                      d.TgZ(21, "ion-fab-button", 15),
                      d.NdJ("click", function () {
                        return t.goToSupportChat();
                      }),
                      d._UZ(22, "img", 16),
                      d.qZA(),
                      d.qZA()),
                      2 & e &&
                        (d.Q6J("ngClass", d.VKq(11, I, t.scrollHeader)),
                        d.xp6(7),
                        d.hij(
                          " ",
                          d.lcZ(8, 9, "cell_topup_page.payment_form"),
                          " ",
                        ),
                        d.xp6(5),
                        d.Q6J(
                          "src",
                          t.topups.length
                            ? "assets/imgs/cart_added.svg"
                            : "assets/imgs/cart.svg",
                        ),
                        d.xp6(1),
                        d.Q6J("ngIf", t.topups.length),
                        d.xp6(1),
                        d.Q6J("scrollEvents", !0)(
                          "ngClass",
                          d.WLB(13, k, t.isAddCardOpen, t.isProcessingPayment),
                        ),
                        d.xp6(1),
                        d.Q6J("ngIf", t.topups.length),
                        d.xp6(3),
                        d.Q6J("ngIf", "CONVERGE" == t.newCardProvider),
                        d.xp6(1),
                        d.Q6J("ngIf", !t.isAddCardOpen)));
                  },
                  directives: [
                    a.Gu,
                    o.mk,
                    a.sr,
                    a.Sm,
                    a.YG,
                    a.gu,
                    a.wd,
                    o.O5,
                    a.W2,
                    a.Nd,
                    a.wI,
                    a.IJ,
                    a.W4,
                    a.yp,
                    o.sg,
                    c.$,
                    a.fr,
                  ],
                  pipes: [_.X$, o.JJ, m.W],
                  styles: [
                    '@charset "UTF-8";ion-content[_ngcontent-%COMP%]{--padding-bottom: calc(140px + env(safe-area-inset-bottom))}.add-another-btn[_ngcontent-%COMP%]{margin-bottom:2em}ion-footer[_ngcontent-%COMP%]{--border-width: 0;border-top:none!important;background:transparent;box-shadow:none;position:relative}ion-footer[_ngcontent-%COMP%]:before, .footer-ios[_ngcontent-%COMP%]:before, .footer-md[_ngcontent-%COMP%]:before{content:none!important;display:none!important;background:transparent!important;height:0!important}.checkout-footer[_ngcontent-%COMP%]{border-radius:18px 18px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;display:flex;flex-direction:column;grid-gap:10px;gap:10px;padding:12px 16px calc(18px + env(safe-area-inset-bottom));z-index:10;margin-top:-1px}.checkout-footer[_ngcontent-%COMP%]:before{content:"";display:block;width:40px;height:5px;border-radius:9999px;background:#E3E6EF;margin:6px auto}.cf-total[_ngcontent-%COMP%]{display:flex;align-items:baseline;justify-content:space-between;padding:10px 14px;border-radius:14px}.cf-total-label[_ngcontent-%COMP%]{font-size:15px;font-weight:600;color:#555770;letter-spacing:.2px}.cf-total-amount[_ngcontent-%COMP%]{font-size:15px;font-weight:700;color:#6466e9;letter-spacing:.2px;white-space:nowrap}.cf-btn[_ngcontent-%COMP%]{width:100%;--background: linear-gradient(90deg, #6769ED 0%, #3E34C3 100%);--box-shadow: 0 10px 22px rgba(106, 108, 236, .28);--border-radius: 16px;--padding-top: 15px;--padding-bottom: 15px;font-weight:700;font-size:15px;letter-spacing:.3px;text-transform:none;color:#fff;transition:transform .15s ease,box-shadow .25s ease;margin-bottom:.2em}.cf-btn[_ngcontent-%COMP%]   ion-icon[slot=start][_ngcontent-%COMP%]{font-size:18px;margin-right:4px;filter:brightness(0) invert(1)}.cf-btn[_ngcontent-%COMP%]:active{transform:translateY(1px);box-shadow:0 4px 12px #6a6cec33}.cf-btn[disabled][_ngcontent-%COMP%]{opacity:.55;box-shadow:none}.pg-addcard-open[_ngcontent-%COMP%]   ion-content[_ngcontent-%COMP%]{--padding-bottom: calc(260px + env(safe-area-inset-bottom))}.pg-addcard-open[_ngcontent-%COMP%]   ion-footer[_ngcontent-%COMP%]{opacity:0;transform:translateY(16px);pointer-events:none;transition:opacity .2s ease,transform .28s cubic-bezier(.22,.61,.36,1);z-index:1}.pg-addcard-open[_ngcontent-%COMP%]   ion-footer[_ngcontent-%COMP%]   .checkout-footer[_ngcontent-%COMP%]{visibility:hidden}.pg-addcard-open[_ngcontent-%COMP%]   ion-content[_ngcontent-%COMP%]::part(scroll){overflow:visible}@media (max-height: 680px){.pg-addcard-open[_ngcontent-%COMP%]   ion-content[_ngcontent-%COMP%]{--padding-bottom: calc(220px + env(safe-area-inset-bottom))}}.pg-blocked[_ngcontent-%COMP%]{pointer-events:none}.os[_ngcontent-%COMP%]{margin-bottom:16px}.os[_ngcontent-%COMP%] > .section-title[_ngcontent-%COMP%]{margin:0 0 12px 2px;font-size:16px;font-weight:700;color:var(--ion-color-dark);letter-spacing:.2px}.os-card[_ngcontent-%COMP%]{background:#fff;border-radius:18px;border:1px solid #E9ECF4;box-shadow:0 2px 8px #0000000f;padding:16px;display:flex;flex-direction:column;grid-gap:12px;gap:12px}.os-total[_ngcontent-%COMP%]{display:flex;align-items:baseline;justify-content:space-between}.os-total-label[_ngcontent-%COMP%]{font-size:16px;font-weight:800;color:var(--ion-color-dark);text-transform:uppercase;letter-spacing:.3px}.os-total-amount[_ngcontent-%COMP%]{font-size:18px;font-weight:800;color:var(--ion-color-dark)}.os-group[_ngcontent-%COMP%]{border-top:1px dashed #D5D7E3;padding-top:10px}.os-group-header[_ngcontent-%COMP%]{display:flex;align-items:center;width:100%;padding:0;background:none;border:none;cursor:pointer;grid-gap:10px;gap:10px;-webkit-tap-highlight-color:transparent}.os-group-header[_ngcontent-%COMP%]:has( + .os-group-body.expanded)[_ngcontent-%COMP%]{padding:0 0 10px}.os-group-flag[_ngcontent-%COMP%]{font-size:22px;background:#fff;border-radius:50%;width:40px;height:40px;display:flex;align-items:center;justify-content:center;box-shadow:0 1px 4px #00000014;flex-shrink:0}.plt-android[_nghost-%COMP%]   .os-group-flag[_ngcontent-%COMP%], .plt-android   [_nghost-%COMP%]   .os-group-flag[_ngcontent-%COMP%]{font-size:18px}.os-group-label[_ngcontent-%COMP%]{flex:1;font-size:15px;font-weight:600;color:#1d1f28;text-align:left}.os-group-chevron[_ngcontent-%COMP%]{font-size:18px;color:#b4b6c8;transition:transform .25s cubic-bezier(.4,0,.2,1)}.os-group-header[_ngcontent-%COMP%]:has( + .os-group-body.expanded)[_ngcontent-%COMP%]   .os-group-chevron[_ngcontent-%COMP%]{transform:rotate(180deg)}.os-group-body[_ngcontent-%COMP%]{display:grid;grid-template-rows:0fr;opacity:0;transition:grid-template-rows .28s cubic-bezier(.4,0,.2,1),opacity .2s ease-out;will-change:grid-template-rows}.os-group-body.expanded[_ngcontent-%COMP%]{grid-template-rows:1fr;opacity:1}.os-group-body-inner[_ngcontent-%COMP%]{min-height:0;overflow:hidden;padding:4px 0;border-top:1px dashed #E0E2EE}.os-contact[_ngcontent-%COMP%]{padding:10px 0}.os-contact[_ngcontent-%COMP%] + .os-contact[_ngcontent-%COMP%]{border-top:1px solid #ECEEF4}.os-contact-row[_ngcontent-%COMP%]{display:flex;justify-content:space-between;align-items:flex-start;grid-gap:10px;gap:10px}.os-contact-left[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:2px;gap:2px;min-width:0}.os-contact-name[_ngcontent-%COMP%]{font-size:14px;font-weight:600;color:#1d1f28}.os-contact-phone[_ngcontent-%COMP%]{font-size:14px;color:#555770}.os-contact-receive[_ngcontent-%COMP%]{font-size:13px;color:#555770;margin-top:2px;line-height:1.3}.os-contact-bonus[_ngcontent-%COMP%]{font-size:13px;color:#2c9b69;display:inline-flex;align-items:center;grid-gap:4px;gap:4px;margin-top:2px}.os-contact-bonus[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:14px}.os-contact-warning[_ngcontent-%COMP%]{font-size:13px;color:var(--ion-color-danger);font-style:italic;display:inline-flex;align-items:center;grid-gap:4px;gap:4px;margin-top:2px}.os-contact-warning[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:14px}.os-contact-right[_ngcontent-%COMP%]{flex-shrink:0;text-align:right;display:flex;flex-direction:column;align-items:flex-end}.os-contact-discount[_ngcontent-%COMP%]{font-size:12px;color:#999;text-decoration:line-through}.os-contact-price[_ngcontent-%COMP%]{font-size:15px;font-weight:700;color:var(--ion-color-dark)}.os-support[_ngcontent-%COMP%]{font-size:13px;color:#7a7d90;display:flex;align-items:center;grid-gap:6px;gap:6px;margin:4px 0 0;padding-top:10px;border-top:1px dashed #D5D7E3}.os-support[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;flex-shrink:0}',
                  ],
                })),
                e
              );
            })(),
          },
        ];
      let D = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = d.oAB({ type: e })),
          (e.ɵinj = d.cJS({ imports: [[r.Bz.forChild(V)], r.Bz] })),
          e
        );
      })();
      var Z = n(39449),
        L = n(22522);
      let N = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = d.oAB({ type: e })),
          (e.ɵinj = d.cJS({
            imports: [[o.ez, i.u5, a.Pc, _.aw, D, Z.S, L.D]],
          })),
          e
        );
      })();
    },
    49723: function (e, t, n) {
      n.d(t, {
        a: function () {
          return p;
        },
      });
      var o = n(97582),
        i = n(91841),
        a = n(42138),
        r = n(28427),
        s = n(68384),
        c = n(50970),
        l = n(88720);
      let p = (() => {
        class e {
          constructor(t) {
            ((this.http = t),
              (this.pendingResolve = null),
              (this.pendingRrOrderId = null),
              (this.pendingResume = null),
              a.g.addListener("appUrlOpen", (t) => {
                if (t.url.includes("paypal/return"))
                  try {
                    const n = new URL(t.url).searchParams.get("token");
                    if (n && this.pendingResolve)
                      (localStorage.removeItem(e.STORAGE_KEY),
                        r.A.close(),
                        (this.pendingRrOrderId = null),
                        this.pendingResolve({ approved: !0, paypalOrderId: n }),
                        (this.pendingResolve = null));
                    else if (n && !this.pendingResolve) {
                      const t = localStorage.getItem(e.STORAGE_KEY);
                      (t &&
                        ((this.pendingResume = {
                          paypalOrderId: n,
                          rrOrderId: parseInt(t, 10),
                        }),
                        localStorage.removeItem(e.STORAGE_KEY)),
                        r.A.close());
                    }
                  } catch (n) {
                    this.pendingResolve &&
                      (localStorage.removeItem(e.STORAGE_KEY),
                      r.A.close(),
                      this._abandonPendingOrder(),
                      this.pendingResolve({ approved: !1 }),
                      (this.pendingResolve = null));
                  }
                else
                  t.url.includes("paypal/cancel") &&
                    (localStorage.removeItem(e.STORAGE_KEY),
                    this.pendingResolve &&
                      (r.A.close(),
                      this._abandonPendingOrder(),
                      this.pendingResolve({ approved: !1 }),
                      (this.pendingResolve = null)));
              }),
              r.A.addListener("browserFinished", () => {
                setTimeout(() => {
                  this.pendingResolve &&
                    (localStorage.removeItem(e.STORAGE_KEY),
                    this._abandonPendingOrder(),
                    this.pendingResolve({ approved: !1 }),
                    (this.pendingResolve = null));
                }, 800);
              }));
          }
          _abandonPendingOrder() {
            const e = this.pendingRrOrderId;
            if (((this.pendingRrOrderId = null), !e)) return;
            const t = new i.WM({ "Content-Type": "application/json" });
            this.http
              .post(
                c.y.BASE_HOST + "/topups/paypals/abandons",
                { rr_order_id: e },
                { headers: t },
              )
              .subscribe({ next: () => {}, error: () => {} });
          }
          getVaultInfo() {
            return (0, o.mG)(this, void 0, void 0, function* () {
              try {
                const e = yield this.http
                  .get(c.y.BASE_HOST + "/topup/paypal/vault")
                  .toPromise();
                return {
                  hasVault: !!(null == e ? void 0 : e.has_vault),
                  vaultEmail: (null == e ? void 0 : e.vault_email) || null,
                };
              } catch (e) {
                return { hasVault: !1, vaultEmail: null };
              }
            });
          }
          initiateAndWaitForApproval(t, n = !1) {
            return (0, o.mG)(this, void 0, void 0, function* () {
              const o = s.Capacitor.isNativePlatform(),
                a = new i.WM({ "Content-Type": "application/json" }),
                l = Object.assign(Object.assign({}, t), {
                  cardProvider: c.y.cardProviders.PAYPAL,
                  paymentData: Object.assign(
                    Object.assign(Object.assign({}, t.paymentData), {
                      cardId: "paypal",
                      paypalWebMode: !o,
                    }),
                    n ? { paypalForceNewVault: !0 } : {},
                  ),
                });
              let p;
              try {
                p = yield this.http
                  .post(
                    c.y.BASE_HOST + "/topups/creates/internationals/v3s",
                    l,
                    { headers: a },
                  )
                  .toPromise();
              } catch (d) {
                return { approved: !1 };
              }
              return "PAYPAL_VAULT_READY" === (null == p ? void 0 : p.action)
                ? {
                    approved: !0,
                    paypalOrderId: "USE_VAULT",
                    rrOrderId: p.rr_order_id,
                  }
                : p && "PAYPAL_REDIRECT" === p.action
                  ? o
                    ? new Promise((t) => {
                        ((this.pendingResolve = t),
                          (this.pendingRrOrderId = p.rr_order_id),
                          localStorage.setItem(
                            e.STORAGE_KEY,
                            String(p.rr_order_id),
                          ),
                          r.A.open({
                            url: p.approve_url,
                            presentationStyle: "popover",
                          }));
                        const n = setTimeout(() => {
                            this.pendingResolve &&
                              (localStorage.removeItem(e.STORAGE_KEY),
                              r.A.close(),
                              this._abandonPendingOrder(),
                              this.pendingResolve({ approved: !1 }),
                              (this.pendingResolve = null));
                          }, 3e5),
                          o = this.pendingResolve;
                        this.pendingResolve = (e) => {
                          (clearTimeout(n), o(e));
                        };
                      }).then((e) =>
                        Object.assign(Object.assign({}, e), {
                          rrOrderId: p.rr_order_id,
                        }),
                      )
                    : this._waitForWebApproval(p)
                  : Object.assign({ approved: !1 }, p);
            });
          }
          _waitForWebApproval(e) {
            return (
              (this.pendingRrOrderId = e.rr_order_id),
              new Promise((t) => {
                const n = window.open(
                    e.approve_url,
                    "_blank",
                    "width=500,height=700",
                  ),
                  o = (e) => {
                    e.data &&
                      e.data.paypalToken &&
                      (window.removeEventListener("message", o),
                      clearInterval(i),
                      clearTimeout(a),
                      (this.pendingRrOrderId = null),
                      t({ approved: !0, paypalOrderId: e.data.paypalToken }));
                  },
                  i = setInterval(() => {
                    n &&
                      n.closed &&
                      (window.removeEventListener("message", o),
                      clearInterval(i),
                      clearTimeout(a),
                      this._abandonPendingOrder(),
                      t({ approved: !1 }));
                  }, 500),
                  a = setTimeout(() => {
                    (window.removeEventListener("message", o),
                      clearInterval(i),
                      n && !n.closed && n.close(),
                      this._abandonPendingOrder(),
                      t({ approved: !1 }));
                  }, 3e5);
                window.addEventListener("message", o);
              }).then((t) =>
                Object.assign(Object.assign({}, t), {
                  rrOrderId: e.rr_order_id,
                }),
              )
            );
          }
          captureAndComplete(e, t, n) {
            const o = new i.WM({ "Content-Type": "application/json" }),
              a = Object.assign(Object.assign({}, e), {
                cardProvider: c.y.cardProviders.PAYPAL,
                paymentData: Object.assign(Object.assign({}, e.paymentData), {
                  cardId: "paypal",
                  paypalOrderId: t,
                  rrOrderId: n,
                }),
              });
            return this.http
              .post(c.y.BASE_HOST + "/topups/creates/internationals/v3s", a, {
                headers: o,
              })
              .toPromise();
          }
        }
        return (
          (e.STORAGE_KEY = "paypal_pending_rr_order_id"),
          (e.ɵfac = function (t) {
            return new (t || e)(l.LFG(i.eN));
          }),
          (e.ɵprov = l.Yz7({ token: e, factory: e.ɵfac, providedIn: "root" })),
          e
        );
      })();
    },
  },
]);
