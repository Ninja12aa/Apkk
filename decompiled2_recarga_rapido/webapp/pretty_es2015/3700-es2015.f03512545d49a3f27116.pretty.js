"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [3700, 7311],
  {
    18692: function (t, e, n) {
      n.d(e, {
        K: function () {
          return d;
        },
      });
      var i = n(38583),
        r = n(3679),
        a = n(5469),
        o = n(94490),
        s = n(22522),
        c = n(88720);
      let d = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = c.oAB({ type: t })),
          (t.ɵinj = c.cJS({ imports: [[i.ez, r.u5, r.UX, a.aw, o.Pc, s.D]] })),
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
        r = n(3679),
        a = n(5469),
        o = n(94490),
        s = n(22522),
        c = n(57311),
        d = n(18692),
        l = n(88720);
      let p = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = l.oAB({ type: t })),
          (t.ɵinj = l.cJS({
            imports: [
              [i.ez, r.u5, r.UX, a.aw, o.Pc, s.D, c.AddCardModalModule, d.K],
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
            return y;
          },
        }));
      var i = n(38583),
        r = n(3679),
        a = n(5469),
        o = n(94490),
        s = n(34481),
        c = n(96750),
        d = n(88720);
      const l = [{ path: "", component: c.l }];
      let p = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = d.oAB({ type: t })),
          (t.ɵinj = d.cJS({ imports: [[s.Bz.forChild(l)], s.Bz] })),
          t
        );
      })();
      var u = n(80680),
        _ = n(93319),
        h = n(22522),
        g = n(18692);
      let y = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = d.oAB({ type: t })),
          (t.ɵinj = d.cJS({
            imports: [[i.ez, r.u5, r.UX, a.aw, o.Pc, p, u.J7, _.UV, h.D, g.K]],
          })),
          t
        );
      })();
    },
    23700: function (t, e, n) {
      (n.r(e),
        n.d(e, {
          GiftCardPaymentPageModule: function () {
            return D;
          },
        }));
      var i = n(38583),
        r = n(3679),
        a = n(94490),
        o = n(34481),
        s = n(97582),
        c = n(85650),
        d = n(50970),
        l = n(29478),
        p = n(88720),
        u = n(71276),
        _ = n(5469),
        h = n(48129),
        g = n(51863),
        y = n(88270),
        f = n(77466),
        m = n(49723);
      function v(t, e) {
        if ((1 & t && (p.TgZ(0, "span", 34), p._uU(1), p.qZA()), 2 & t)) {
          const t = p.oxw().$implicit;
          (p.xp6(1), p.Oqu(t.countryName));
        }
      }
      function C(t, e) {
        if ((1 & t && p._UZ(0, "span", 35), 2 & t)) {
          const t = p.oxw().$implicit;
          p.Q6J("innerHTML", t.display_text, p.oJD);
        }
      }
      function b(t, e) {
        if (
          (1 & t &&
            (p.TgZ(0, "div", 26),
            p.TgZ(1, "div", 27),
            p._UZ(2, "ion-img", 6),
            p.qZA(),
            p.TgZ(3, "div", 28),
            p.TgZ(4, "span", 29),
            p._uU(5),
            p.qZA(),
            p.YNc(6, v, 2, 1, "span", 30),
            p.TgZ(7, "span", 31),
            p._uU(8),
            p.qZA(),
            p.YNc(9, C, 1, 1, "span", 32),
            p.qZA(),
            p.TgZ(10, "div", 33),
            p._uU(11),
            p.qZA(),
            p.qZA()),
          2 & t)
        ) {
          const t = e.$implicit;
          (p.xp6(2),
            p.Q6J("src", t.brand_logo),
            p.xp6(3),
            p.Oqu(t.brand_name),
            p.xp6(1),
            p.Q6J("ngIf", t.countryName),
            p.xp6(2),
            p.Oqu(t.display_value),
            p.xp6(1),
            p.Q6J("ngIf", t.display_text),
            p.xp6(2),
            p.Oqu(t.display_price));
        }
      }
      function P(t, e) {
        if (
          (1 & t &&
            (p.TgZ(0, "div", 17),
            p.TgZ(1, "h3", 18),
            p._uU(2),
            p.ALo(3, "translate"),
            p.qZA(),
            p.TgZ(4, "div", 19),
            p.TgZ(5, "div", 20),
            p.TgZ(6, "span", 21),
            p._uU(7),
            p.ALo(8, "translate"),
            p.qZA(),
            p.TgZ(9, "span", 22),
            p._uU(10),
            p.ALo(11, "number"),
            p.qZA(),
            p.qZA(),
            p.YNc(12, b, 12, 6, "div", 23),
            p.TgZ(13, "p", 24),
            p._UZ(14, "ion-icon", 25),
            p._uU(15),
            p.ALo(16, "translate"),
            p.qZA(),
            p.qZA(),
            p.qZA()),
          2 & t)
        ) {
          const t = p.oxw();
          (p.xp6(2),
            p.hij("", p.lcZ(3, 7, "gift_card_summary_page.order_resume"), ":"),
            p.xp6(5),
            p.Oqu(p.lcZ(8, 9, "gift_card_summary_page.total_to_pay")),
            p.xp6(3),
            p.lnq(
              "",
              (null == t.giftCardsInCart[0]
                ? null
                : t.giftCardsInCart[0].currency_symbol) || "$",
              "",
              p.xi3(11, 11, t.totalPay, "1.2-2"),
              " ",
              t.currency,
              "",
            ),
            p.xp6(2),
            p.Q6J("ngForOf", t.giftCardsInCart),
            p.xp6(3),
            p.hij(
              " ",
              p.lcZ(16, 14, "gift_card_summary_page.payment_guarantee_note"),
              " ",
            ));
        }
      }
      function S(t, e) {
        if (1 & t) {
          const t = p.EpF();
          (p.TgZ(0, "payment-gateway", 36),
            p.NdJ("onPaymentGatewaySelected", function (e) {
              return (p.CHM(t), p.oxw().onPaymentGatewaySelected(e));
            })("onPaymentGatewayGoToSummary", function () {
              return (p.CHM(t), p.oxw().returnToGiftCardsSummary());
            })("addCardModeChange", function (e) {
              return (p.CHM(t), (p.oxw().isAddCardOpen = e));
            }),
            p.qZA());
        }
        if (2 & t) {
          const t = p.oxw();
          p.Q6J("totalPay", t.totalPay)(
            "currency",
            null == t.giftCardsInCart[0] ? null : t.giftCardsInCart[0].currency,
          )(
            "currencySymbol",
            null == t.giftCardsInCart[0]
              ? null
              : t.giftCardsInCart[0].currency_symbol,
          )("content", t.content)("procedence", t.procedence)(
            "compactMode",
            !0,
          );
        }
      }
      function E(t, e) {
        if ((1 & t && p._UZ(0, "ion-icon", 42), 2 & t)) {
          const t = p.oxw(2);
          p.Q6J("src", t.buttonConfig.icon);
        }
      }
      function A(t, e) {
        if (1 & t) {
          const t = p.EpF();
          (p.TgZ(0, "ion-footer", 37),
            p.TgZ(1, "div", 38),
            p.TgZ(2, "ion-button", 39),
            p.NdJ("click", function () {
              return (p.CHM(t), p.oxw().onClickToPay());
            }),
            p.YNc(3, E, 1, 1, "ion-icon", 40),
            p._uU(4),
            p.ALo(5, "translate"),
            p.qZA(),
            p._UZ(6, "span", 41),
            p.qZA(),
            p.qZA());
        }
        if (2 & t) {
          const t = p.oxw();
          (p.xp6(1),
            p.ekj(
              "rr-btn-shine-wrap--muted",
              t.isPaymentDisabled() || t.isProcessingPayment,
            ),
            p.xp6(1),
            p.Udp(
              "--background",
              null == t.buttonConfig ? null : t.buttonConfig.background,
            )("--color", null == t.buttonConfig ? null : t.buttonConfig.color)(
              "--dynamic-shadow",
              null == t.buttonConfig ? null : t.buttonConfig.shadow,
            )(
              "--dynamic-before-display",
              null == t.buttonConfig ? null : t.buttonConfig.beforeDisplay,
            ),
            p.Q6J("disabled", t.isPaymentDisabled()),
            p.xp6(1),
            p.Q6J("ngIf", null == t.buttonConfig ? null : t.buttonConfig.icon),
            p.xp6(1),
            p.hij(
              " ",
              p.lcZ(5, 13, "gift_card_payment_page.finish_and_pay"),
              " ",
            ));
        }
      }
      const I = function (t) {
          return { "header-bg": t };
        },
        T = function (t) {
          return { "pg-addcard-open": t };
        },
        O = [
          {
            path: "",
            component: (() => {
              class t {
                constructor(t, e, n, i, r, a, o, s, c, d) {
                  ((this.navCtrl = t),
                    (this.modalCtrl = e),
                    (this.platform = n),
                    (this._topupService = i),
                    (this._translate = r),
                    (this._analyticsService = a),
                    (this._paymentService = o),
                    (this._utilsService = s),
                    (this._giftCardsService = c),
                    (this._paypalService = d),
                    (this.scrollHeader = !1),
                    (this.isAddCardOpen = !1),
                    (this.isProcessingPayment = !1),
                    (this.purchaseCompleted = !1),
                    (this.procedence = ""),
                    (this.giftCardsInCart = []),
                    (this.totalPay = 0),
                    (this.currency = ""),
                    (this.currency_symbol = ""),
                    (this.newCardProvider = "CONVERGE"),
                    (this.cardProvider = null),
                    (this.cardSelectedId = null),
                    (this.cardSelectedBrand = null),
                    (this.cardData3dsLookup = null),
                    (this.cardData3dsCompleted = null),
                    (this.walletPayResult = null),
                    (this.buttonConfig = null),
                    (this.onBackButtonEvent = null),
                    (this.onCardVerificationSuccess = null),
                    (this.onCardVerification3dsSuccess = null));
                }
                ngOnDestroy() {
                  (this.onBackButtonEvent.unsubscribe(),
                    this.onCardVerificationSuccess.unsubscribe(),
                    this.onCardVerification3dsSuccess.unsubscribe());
                }
                ionViewWillEnter() {
                  (this.platform.ready().then(() => {
                    this.onBackButtonEvent =
                      this.platform.backButton.subscribeWithPriority(1, (t) => {
                        this.returnToGiftCardsSummary();
                      });
                  }),
                    this._analyticsService.trackCustomerIoEvent(
                      "cart_payment_started",
                      { product_type: "egift", amount: this.getTotalPay() },
                    ),
                    (this.onCardVerificationSuccess =
                      this._paymentService.onCardVerificationSuccess.subscribe(
                        (t) =>
                          (0, s.mG)(this, void 0, void 0, function* () {
                            yield this.processPayment();
                          }),
                      )),
                    (this.onCardVerification3dsSuccess =
                      this._paymentService.onCardVerification3dsSuccess.subscribe(
                        (t) => {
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
                        },
                      )),
                    this.loadData());
                }
                ionViewDidEnter() {
                  (this._analyticsService.setFirebaseScreenName(
                    "eGift_payment",
                    "GiftCardPage_Payment",
                  ),
                    this._analyticsService.logFirebaseEvent(
                      this._analyticsService.CUSTOM_EVENTS
                        .RR_PAGE_VIEW_EGIFT_PAYMENT,
                    ),
                    this.logBeginCheckoutEvent());
                }
                onScroll(t) {
                  this.scrollHeader = t.detail.scrollTop >= c.V;
                }
                loadData() {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    (this._utilsService.getConfig().subscribe((t) => {
                      ((this.currency = t.currency),
                        (this.currency_symbol = t.currency_symbol),
                        (this.newCardProvider = t.cardProvider
                          ? t.cardProvider
                          : d.y.cardProviders.CONVERGE));
                    }),
                      this._giftCardsService.getGiftCardsInCart().then((t) => {
                        ((this.giftCardsInCart = t), this.updateTotalPay());
                      }));
                  });
                }
                getTotalPay() {
                  let t = 0;
                  for (let e = 0; e < this.giftCardsInCart.length; e++)
                    t += parseFloat(this.giftCardsInCart[e].final_price);
                  return Number(t.toFixed(2));
                }
                updateTotalPay() {
                  this.totalPay = this.getTotalPay();
                }
                onPaymentGatewaySelected(t) {
                  null != t
                    ? ((this.cardProvider = t.provider),
                      (this.cardData3dsLookup = t.cardData3dsLookup),
                      (this.cardSelectedId = t.card_id),
                      (this.cardSelectedBrand = t.card_brand),
                      (this.buttonConfig = t.buttonConfig),
                      (this.walletPayResult = t.walletPayResult),
                      (this.cardData3dsCompleted = null),
                      "clickToPay" == t.action && this.processPayment())
                    : ((this.cardProvider = null),
                      (this.cardData3dsLookup = null),
                      (this.cardSelectedId = null),
                      (this.cardSelectedBrand = null),
                      (this.cardData3dsCompleted = null),
                      (this.walletPayResult = null),
                      (this.buttonConfig = null));
                }
                goToPaymentCompleted(t, e) {
                  var n;
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    this.purchaseCompleted = !0;
                    const i =
                        (null === (n = this.giftCardsInCart) || void 0 === n
                          ? void 0
                          : n[0]) || {},
                      r = {
                        queryParams: {
                          total: t,
                          type: "voucher",
                          orderId: e,
                          deliveryInfo: i.delivery_info
                            ? JSON.stringify(i.delivery_info)
                            : "",
                          brandName: i.brand_name || "",
                          brandLogo: i.brand_logo || "",
                          brandColor: i.brand_color || i.brandColor || "",
                          displayValue: i.display_value || "",
                          countryName: i.countryName || "",
                        },
                      };
                    yield this.navCtrl.navigateForward(
                      "gift-card-payment-completed",
                      r,
                    );
                  });
                }
                ionViewWillLeave() {
                  this.purchaseCompleted ||
                    (this._analyticsService.logFirebaseEvent(
                      this._analyticsService.CUSTOM_EVENTS
                        .RR_CHECKOUT_ABANDONED,
                      {
                        product_type: "Voucher",
                        currency: this.currency,
                        value: this.getTotalPay(),
                      },
                    ),
                    this._analyticsService.trackCustomerIoEvent(
                      "payment_abandoned",
                      { product_type: "egift", total: this.getTotalPay() },
                    ));
                }
                processPayment() {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    if (this.isProcessingPayment) return;
                    const t = this;
                    ((this.isProcessingPayment = !0),
                      this.logAddPaymentInfoEvent());
                    const e = this.cardSelectedId;
                    if (!e)
                      return (
                        (this.isProcessingPayment = !1),
                        this._utilsService.dismissLoading(),
                        void (yield this._utilsService.showErrorAlert(
                          this._translate.instant(
                            "gift_card_payment_page.payment_err_1",
                          ),
                          this._translate.instant(
                            "gift_card_payment_page.payment_err_2",
                          ),
                        ))
                      );
                    const n = yield this._utilsService.showPaymentLoading([
                      this._translate.instant(
                        "gift_card_payment_page.payment_step_1",
                      ),
                      this._translate.instant(
                        "gift_card_payment_page.payment_step_2",
                      ),
                      this._translate.instant(
                        "gift_card_payment_page.payment_step_3",
                      ),
                    ]);
                    let i = {
                      cardProvider: this.cardProvider,
                      cardData3dsCompleted: null,
                      cardData3dsLookup: null,
                      type: "voucher",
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
                      } catch (r) {
                        i.cardData3dsLookup = null;
                      }
                    for (let a = 0; a < this.giftCardsInCart.length; a++)
                      i.topupData.push({
                        vendor: this.giftCardsInCart[a].vendor,
                        provider_code: this.giftCardsInCart[a].provider_code,
                        sku_code: this.giftCardsInCart[a].sku_code,
                        country_code: this.giftCardsInCart[a].region_code,
                        face_value: this.giftCardsInCart[a].face_value,
                        requiredFields: this.giftCardsInCart[a].requiredFields,
                      });
                    try {
                      let e;
                      if (this.cardProvider === d.y.cardProviders.PAYPAL) {
                        const r =
                          yield this._paypalService.initiateAndWaitForApproval(
                            i,
                          );
                        if (!r.approved)
                          return (
                            n(),
                            this._utilsService.dismissLoading(),
                            void (r.action
                              ? yield this._paymentService.handleCommonPaymentAction(
                                  {
                                    response: r,
                                    modalCtrl: this.modalCtrl,
                                    cardData3dsLookup: t.cardData3dsLookup,
                                    declinedTitle: this._translate.instant(
                                      "gift_card_payment_page.payment_declined",
                                    ),
                                    translate: this._translate,
                                    setIsProcessing: (t) =>
                                      (this.isProcessingPayment = t),
                                    onCardDeclined: (t) =>
                                      this._analyticsService.logFirebaseEvent(
                                        this._analyticsService.CUSTOM_EVENTS
                                          .RR_EGIFT_PAYMENT_DECLINED,
                                        {
                                          error_code:
                                            (null == t
                                              ? void 0
                                              : t.error_code) || "",
                                          error_reason:
                                            (null == t
                                              ? void 0
                                              : t.error_reason) || "",
                                        },
                                      ),
                                    onCardBlocked: () => {
                                      ((this.cardSelectedId = null),
                                        (this.cardSelectedBrand = null),
                                        (this.cardData3dsLookup = null),
                                        (this.cardData3dsCompleted = null),
                                        this.PaymentGatewayComponentChild &&
                                          "function" ==
                                            typeof this
                                              .PaymentGatewayComponentChild
                                              .loadCards &&
                                          this.PaymentGatewayComponentChild.loadCards(
                                            !1,
                                          ));
                                    },
                                  },
                                )
                              : (this.isProcessingPayment = !1))
                          );
                        e = yield this._paypalService.captureAndComplete(
                          i,
                          r.paypalOrderId,
                          r.rrOrderId,
                        );
                      } else
                        e = yield this._giftCardsService.topup(i).toPromise();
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
                              is_first_giftcard_order:
                                e.is_first_giftcard_order,
                            }),
                            this._analyticsService.trackCustomerIoEvent(
                              "payment_completed",
                              {
                                product_type: "egift",
                                order_id: e.order_id,
                                total: e.total,
                              },
                            ),
                            yield t.goToPaymentCompleted(e.total, e.order_id));
                          break;
                        default:
                          yield this._paymentService.handleCommonPaymentAction({
                            response: e,
                            modalCtrl: this.modalCtrl,
                            cardData3dsLookup: t.cardData3dsLookup,
                            declinedTitle: this._translate.instant(
                              "gift_card_payment_page.payment_declined",
                            ),
                            translate: this._translate,
                            setIsProcessing: (t) =>
                              (this.isProcessingPayment = t),
                            onCardDeclined: (t) =>
                              this._analyticsService.logFirebaseEvent(
                                this._analyticsService.CUSTOM_EVENTS
                                  .RR_EGIFT_PAYMENT_DECLINED,
                                {
                                  error_code:
                                    (null == t ? void 0 : t.error_code) || "",
                                  error_reason:
                                    (null == t ? void 0 : t.error_reason) || "",
                                },
                              ),
                          });
                      }
                    } catch (r) {
                      (n(),
                        this._utilsService.dismissLoading(),
                        yield this._utilsService.showErrorAlert(
                          this._utilsService.messages.GENERAL_ERROR,
                        ),
                        (this.isProcessingPayment = !1));
                    }
                  });
                }
                returnToGiftCardsSummary() {
                  this.navCtrl.navigateBack("/gift-card-summary", {
                    queryParams: {},
                  });
                }
                resolvePaymentType() {
                  return this.walletPayResult
                    ? this.platform.is("ios")
                      ? "apple_pay"
                      : "google_pay"
                    : this.cardProvider === d.y.cardProviders.PAYPAL
                      ? "paypal"
                      : "card";
                }
                logAddPaymentInfoEvent() {
                  const t = this.resolvePaymentType(),
                    e = [];
                  for (let i = 0; i < this.giftCardsInCart.length; i++)
                    e.push(
                      this._giftCardsService.getVoucherInfoForAnalyticService(
                        this.giftCardsInCart[i],
                        "FIREBASE",
                      ),
                    );
                  this._analyticsService.logFirebaseEvent("add_payment_info", {
                    currency: this.currency,
                    value: this.getTotalPay(),
                    payment_type: t,
                    items: e,
                  });
                  const n = {
                    _valueToSum: this.getTotalPay(),
                    fb_content_id: [],
                    fb_content: [],
                    fb_content_type: [],
                    fb_price: [],
                    fb_quantity: [],
                    fb_currency: this.currency,
                    payment_type: t,
                  };
                  for (let i = 0; i < this.giftCardsInCart.length; i++) {
                    const t =
                      this._giftCardsService.getVoucherInfoForAnalyticService(
                        this.giftCardsInCart[i],
                        "FACEBOOK",
                      );
                    (n.fb_content_id.push(t.fb_content_id),
                      n.fb_content.push(t.fb_content),
                      n.fb_content_type.push(t.fb_content_type),
                      n.fb_price.push(t.fb_price),
                      n.fb_quantity.push(t.fb_quantity),
                      t.fb_currency && (n.fb_currency = t.fb_currency));
                  }
                  this._analyticsService.logFacebookEvent(
                    this._analyticsService.FACEBOOK_EVENTS.ADD_PAYMENT_INFO,
                    n,
                  );
                }
                logBeginCheckoutEvent() {
                  let t = {
                    currency: this.currency,
                    value: this.getTotalPay(),
                    items: [],
                  };
                  for (let n = 0; n < this.giftCardsInCart.length; n++)
                    t.items.push(
                      this._giftCardsService.getVoucherInfoForAnalyticService(
                        this.giftCardsInCart[n],
                        "FIREBASE",
                      ),
                    );
                  this._analyticsService.logFirebaseEvent(
                    this._analyticsService.FIREBASE_EVENTS.BEGIN_CHECKOUT,
                    t,
                  );
                  let e = {
                    fb_content_id: [],
                    fb_content: [],
                    fb_content_type: [],
                    fb_price: [],
                    discount: [],
                    discount_code: [],
                    fb_quantity: [],
                    fb_currency: null,
                  };
                  for (let n = 0; n < this.giftCardsInCart.length; n++) {
                    let t =
                      this._giftCardsService.getVoucherInfoForAnalyticService(
                        this.giftCardsInCart[n],
                        "FACEBOOK",
                      );
                    (e.fb_content_id.push(t.fb_content_id),
                      e.fb_content.push(t.fb_content),
                      e.fb_content_type.push(t.fb_content_type),
                      e.fb_price.push(t.fb_price),
                      e.discount.push(t.discount),
                      e.discount_code.push(t.discount_code),
                      e.fb_quantity.push(t.fb_quantity),
                      (e.fb_currency = t.fb_currency));
                  }
                  this._analyticsService.logFacebookEvent(
                    this._analyticsService.FACEBOOK_EVENTS.INITIATED_CHECKOUT,
                    e,
                  );
                }
                logPurchaseEvent(t = {}) {
                  try {
                    let e = {
                      currency: this.currency,
                      value: this.getTotalPay(),
                      transaction_id: t.order_id,
                      items: [],
                    };
                    for (let t = 0; t < this.giftCardsInCart.length; t++)
                      e.items.push(
                        this._giftCardsService.getVoucherInfoForAnalyticService(
                          this.giftCardsInCart[t],
                          "FIREBASE",
                        ),
                      );
                    (this._analyticsService.logFirebaseEvent(
                      this._analyticsService.CUSTOM_EVENTS
                        .RR_EGIFT_PAYMENT_COMPLETED,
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
                        affiliation: "gift_card",
                        contentIds: this.giftCardsInCart
                          .map((t) => (null == t ? void 0 : t.id))
                          .filter((t) => null != t),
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
                    for (let i = 0; i < this.giftCardsInCart.length; i++) {
                      let e =
                        this._giftCardsService.getVoucherInfoForAnalyticService(
                          this.giftCardsInCart[i],
                          "FACEBOOK",
                        );
                      (n.fb_content_id.push(e.fb_content_id),
                        n.fb_content.push(e.fb_content),
                        n.fb_content_type.push(e.fb_content_type),
                        n.fb_price.push(e.fb_price),
                        n.discount.push(e.discount),
                        n.discount_code.push(e.discount_code),
                        n.fb_quantity.push(e.fb_quantity),
                        (n.fb_currency = e.fb_currency),
                        (n.fb_order_id = t.order_id),
                        (n.fb_receipt_id = t.order_id),
                        (n.fb_revenue += e.price_after_discount));
                    }
                    (this._analyticsService.logFacebookEvent(
                      this._analyticsService.FACEBOOK_EVENTS.PURCHASE,
                      n,
                    ),
                      t.is_first_giftcard_order &&
                        this._analyticsService.logFacebookEvent(
                          this._analyticsService.FACEBOOK_EVENTS.FIRST_PURCHASE,
                          n,
                        ));
                  } catch (e) {}
                }
                onClickToAddCard() {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    yield this.PaymentGatewayComponentChild.showAddCardForm();
                  });
                }
                onClickToPay() {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    this.isProcessingPayment ||
                      (yield this.PaymentGatewayComponentChild.clickToPay());
                  });
                }
                isPaymentDisabled() {
                  return this.isProcessingPayment || !this.cardSelectedId;
                }
                goToSupportChat() {
                  this._utilsService.openSupportChat();
                }
              }
              return (
                (t.ɵfac = function (e) {
                  return new (e || t)(
                    p.Y36(a.SH),
                    p.Y36(a.IN),
                    p.Y36(a.t4),
                    p.Y36(u.F),
                    p.Y36(_.sK),
                    p.Y36(h.y),
                    p.Y36(g.t),
                    p.Y36(y.F),
                    p.Y36(f.M),
                    p.Y36(m.a),
                  );
                }),
                (t.ɵcmp = p.Xpm({
                  type: t,
                  selectors: [["app-gift-card-payment"]],
                  viewQuery: function (t, e) {
                    if ((1 & t && (p.Gf(l.$, 5), p.Gf(a.W2, 5)), 2 & t)) {
                      let t;
                      (p.iGM((t = p.CRH())) &&
                        (e.PaymentGatewayComponentChild = t.first),
                        p.iGM((t = p.CRH())) && (e.content = t.first));
                    }
                  },
                  decls: 24,
                  vars: 15,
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
                    ["slot", "end", 1, "cart-badge"],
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
                      "onPaymentGatewaySelected",
                      "onPaymentGatewayGoToSummary",
                      "addCardModeChange",
                      4,
                      "ngIf",
                    ],
                    [
                      "id",
                      "footer-add-topup",
                      "class",
                      "ion-no-border",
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
                    [1, "os"],
                    [1, "section-title"],
                    [1, "os-card"],
                    [1, "os-total"],
                    [1, "os-total-label"],
                    [1, "os-total-amount"],
                    ["class", "os-item", 4, "ngFor", "ngForOf"],
                    [1, "os-support"],
                    ["src", "assets/imgs/user_search_red.svg"],
                    [1, "os-item"],
                    [1, "os-item-logo"],
                    [1, "os-item-info"],
                    [1, "os-item-brand"],
                    ["class", "os-item-country", 4, "ngIf"],
                    [1, "os-item-value"],
                    ["class", "os-item-text", 3, "innerHTML", 4, "ngIf"],
                    [1, "os-item-price"],
                    [1, "os-item-country"],
                    [1, "os-item-text", 3, "innerHTML"],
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
                    ["id", "footer-add-topup", 1, "ion-no-border"],
                    [1, "rr-btn-shine-wrap"],
                    [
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
                  template: function (t, e) {
                    (1 & t &&
                      (p.TgZ(0, "ion-header", 0),
                      p.TgZ(1, "ion-toolbar"),
                      p.TgZ(2, "ion-buttons", 1),
                      p.TgZ(3, "ion-button", 2),
                      p.NdJ("click", function () {
                        return e.returnToGiftCardsSummary();
                      }),
                      p._UZ(4, "ion-icon", 3),
                      p.qZA(),
                      p.qZA(),
                      p.TgZ(5, "ion-title"),
                      p.TgZ(6, "span"),
                      p._uU(7),
                      p.ALo(8, "translate"),
                      p.qZA(),
                      p.qZA(),
                      p.TgZ(9, "ion-buttons", 4),
                      p.TgZ(10, "ion-button", 5),
                      p.NdJ("click", function () {
                        return e.returnToGiftCardsSummary();
                      }),
                      p.TgZ(11, "div"),
                      p._UZ(12, "ion-icon", 6),
                      p.TgZ(13, "ion-badge", 7),
                      p._uU(14),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.TgZ(15, "ion-content", 8),
                      p.NdJ("ionScroll", function (t) {
                        return e.onScroll(t);
                      }),
                      p.YNc(16, P, 17, 16, "div", 9),
                      p.TgZ(17, "ion-row", 10),
                      p.TgZ(18, "ion-col", 11),
                      p.YNc(19, S, 1, 6, "payment-gateway", 12),
                      p.qZA(),
                      p.qZA(),
                      p.qZA(),
                      p.YNc(20, A, 7, 15, "ion-footer", 13),
                      p.TgZ(21, "ion-fab", 14),
                      p.TgZ(22, "ion-fab-button", 15),
                      p.NdJ("click", function () {
                        return e.goToSupportChat();
                      }),
                      p._UZ(23, "img", 16),
                      p.qZA(),
                      p.qZA()),
                      2 & t &&
                        (p.Q6J("ngClass", p.VKq(11, I, e.scrollHeader)),
                        p.xp6(7),
                        p.hij(
                          " ",
                          p.lcZ(8, 9, "gift_card_payment_page.payment_form"),
                          " ",
                        ),
                        p.xp6(5),
                        p.Q6J(
                          "src",
                          e.giftCardsInCart.length
                            ? "assets/imgs/cart_added.svg"
                            : "assets/imgs/cart.svg",
                        ),
                        p.xp6(2),
                        p.hij(" ", e.giftCardsInCart.length, " "),
                        p.xp6(1),
                        p.Q6J("scrollEvents", !0)(
                          "ngClass",
                          p.VKq(13, T, e.isAddCardOpen),
                        ),
                        p.xp6(1),
                        p.Q6J("ngIf", e.giftCardsInCart.length),
                        p.xp6(3),
                        p.Q6J("ngIf", "CONVERGE" == e.newCardProvider),
                        p.xp6(1),
                        p.Q6J("ngIf", !e.isAddCardOpen)));
                  },
                  directives: [
                    a.Gu,
                    i.mk,
                    a.sr,
                    a.Sm,
                    a.YG,
                    a.gu,
                    a.wd,
                    a.yp,
                    a.W2,
                    i.O5,
                    a.Nd,
                    a.wI,
                    a.IJ,
                    a.W4,
                    i.sg,
                    a.Xz,
                    l.$,
                    a.fr,
                  ],
                  pipes: [_.X$, i.JJ],
                  styles: [
                    '@charset "UTF-8";.os[_ngcontent-%COMP%]{margin-bottom:12px}.os[_ngcontent-%COMP%] > .section-title[_ngcontent-%COMP%]{margin:0 0 12px 2px;font-size:16px;font-weight:700;color:var(--ion-color-dark);letter-spacing:.2px}.os-card[_ngcontent-%COMP%]{background:#fff;border-radius:18px;border:1px solid #E9ECF4;box-shadow:0 2px 8px #0000000f;padding:16px;display:flex;flex-direction:column;grid-gap:12px;gap:12px}.os-total[_ngcontent-%COMP%]{display:flex;align-items:baseline;justify-content:space-between}.os-total-label[_ngcontent-%COMP%]{font-size:16px;font-weight:800;color:var(--ion-color-dark);text-transform:uppercase;letter-spacing:.3px}.os-total-amount[_ngcontent-%COMP%]{font-size:18px;font-weight:800;color:var(--ion-color-dark)}.os-item[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:12px;gap:12px;padding:14px 0 0;border-top:1px dashed #D5D7E3}.os-item[_ngcontent-%COMP%] + .os-item[_ngcontent-%COMP%]{border-top:1px solid #ECEEF4}.os-item-logo[_ngcontent-%COMP%]{width:40px;height:40px;border-radius:10px;border:1px solid #E9ECF4;display:flex;align-items:center;justify-content:center;overflow:hidden;padding:4px;box-sizing:border-box;flex-shrink:0}.os-item-logo[_ngcontent-%COMP%]   ion-img[_ngcontent-%COMP%]{width:100%;height:100%;-o-object-fit:contain;object-fit:contain}.os-item-info[_ngcontent-%COMP%]{flex:1;display:flex;flex-direction:column;grid-gap:2px;gap:2px;min-width:0}.os-item-brand[_ngcontent-%COMP%]{font-size:15px;font-weight:700;color:#1d1f28;white-space:nowrap;overflow:hidden;text-overflow:ellipsis}.os-item-country[_ngcontent-%COMP%]{font-size:12px;color:var(--ion-color-gray-alt)}.os-item-value[_ngcontent-%COMP%]{font-size:15px;font-weight:700;color:var(--ion-color-primary)}.os-item-text[_ngcontent-%COMP%]{font-size:12px;color:#1d1f28;line-height:1.35}.os-item-price[_ngcontent-%COMP%]{font-size:13px;font-weight:700;color:var(--ion-color-dark);flex-shrink:0;opacity:.7}.os-support[_ngcontent-%COMP%]{font-size:13px;color:#7a7d90;display:flex;align-items:center;grid-gap:6px;gap:6px;margin:4px 0 0;padding-top:10px;border-top:1px dashed #D5D7E3;line-height:1.35}.os-support[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;flex-shrink:0}',
                  ],
                })),
                t
              );
            })(),
          },
        ];
      let w = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = p.oAB({ type: t })),
          (t.ɵinj = p.cJS({ imports: [[o.Bz.forChild(O)], o.Bz] })),
          t
        );
      })();
      var x = n(39449);
      let D = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = p.oAB({ type: t })),
          (t.ɵinj = p.cJS({ imports: [[i.ez, r.u5, a.Pc, w, x.S, _.aw]] })),
          t
        );
      })();
    },
    49723: function (t, e, n) {
      n.d(e, {
        a: function () {
          return l;
        },
      });
      var i = n(97582),
        r = n(91841),
        a = n(42138),
        o = n(28427),
        s = n(68384),
        c = n(50970),
        d = n(88720);
      let l = (() => {
        class t {
          constructor(e) {
            ((this.http = e),
              (this.pendingResolve = null),
              (this.pendingRrOrderId = null),
              (this.pendingResume = null),
              a.g.addListener("appUrlOpen", (e) => {
                if (e.url.includes("paypal/return"))
                  try {
                    const n = new URL(e.url).searchParams.get("token");
                    if (n && this.pendingResolve)
                      (localStorage.removeItem(t.STORAGE_KEY),
                        o.A.close(),
                        (this.pendingRrOrderId = null),
                        this.pendingResolve({ approved: !0, paypalOrderId: n }),
                        (this.pendingResolve = null));
                    else if (n && !this.pendingResolve) {
                      const e = localStorage.getItem(t.STORAGE_KEY);
                      (e &&
                        ((this.pendingResume = {
                          paypalOrderId: n,
                          rrOrderId: parseInt(e, 10),
                        }),
                        localStorage.removeItem(t.STORAGE_KEY)),
                        o.A.close());
                    }
                  } catch (n) {
                    this.pendingResolve &&
                      (localStorage.removeItem(t.STORAGE_KEY),
                      o.A.close(),
                      this._abandonPendingOrder(),
                      this.pendingResolve({ approved: !1 }),
                      (this.pendingResolve = null));
                  }
                else
                  e.url.includes("paypal/cancel") &&
                    (localStorage.removeItem(t.STORAGE_KEY),
                    this.pendingResolve &&
                      (o.A.close(),
                      this._abandonPendingOrder(),
                      this.pendingResolve({ approved: !1 }),
                      (this.pendingResolve = null)));
              }),
              o.A.addListener("browserFinished", () => {
                setTimeout(() => {
                  this.pendingResolve &&
                    (localStorage.removeItem(t.STORAGE_KEY),
                    this._abandonPendingOrder(),
                    this.pendingResolve({ approved: !1 }),
                    (this.pendingResolve = null));
                }, 800);
              }));
          }
          _abandonPendingOrder() {
            const t = this.pendingRrOrderId;
            if (((this.pendingRrOrderId = null), !t)) return;
            const e = new r.WM({ "Content-Type": "application/json" });
            this.http
              .post(
                c.y.BASE_HOST + "/topups/paypals/abandons",
                { rr_order_id: t },
                { headers: e },
              )
              .subscribe({ next: () => {}, error: () => {} });
          }
          getVaultInfo() {
            return (0, i.mG)(this, void 0, void 0, function* () {
              try {
                const t = yield this.http
                  .get(c.y.BASE_HOST + "/topup/paypal/vault")
                  .toPromise();
                return {
                  hasVault: !!(null == t ? void 0 : t.has_vault),
                  vaultEmail: (null == t ? void 0 : t.vault_email) || null,
                };
              } catch (t) {
                return { hasVault: !1, vaultEmail: null };
              }
            });
          }
          initiateAndWaitForApproval(e, n = !1) {
            return (0, i.mG)(this, void 0, void 0, function* () {
              const i = s.Capacitor.isNativePlatform(),
                a = new r.WM({ "Content-Type": "application/json" }),
                d = Object.assign(Object.assign({}, e), {
                  cardProvider: c.y.cardProviders.PAYPAL,
                  paymentData: Object.assign(
                    Object.assign(Object.assign({}, e.paymentData), {
                      cardId: "paypal",
                      paypalWebMode: !i,
                    }),
                    n ? { paypalForceNewVault: !0 } : {},
                  ),
                });
              let l;
              try {
                l = yield this.http
                  .post(
                    c.y.BASE_HOST + "/topups/creates/internationals/v3s",
                    d,
                    { headers: a },
                  )
                  .toPromise();
              } catch (p) {
                return { approved: !1 };
              }
              return "PAYPAL_VAULT_READY" === (null == l ? void 0 : l.action)
                ? {
                    approved: !0,
                    paypalOrderId: "USE_VAULT",
                    rrOrderId: l.rr_order_id,
                  }
                : l && "PAYPAL_REDIRECT" === l.action
                  ? i
                    ? new Promise((e) => {
                        ((this.pendingResolve = e),
                          (this.pendingRrOrderId = l.rr_order_id),
                          localStorage.setItem(
                            t.STORAGE_KEY,
                            String(l.rr_order_id),
                          ),
                          o.A.open({
                            url: l.approve_url,
                            presentationStyle: "popover",
                          }));
                        const n = setTimeout(() => {
                            this.pendingResolve &&
                              (localStorage.removeItem(t.STORAGE_KEY),
                              o.A.close(),
                              this._abandonPendingOrder(),
                              this.pendingResolve({ approved: !1 }),
                              (this.pendingResolve = null));
                          }, 3e5),
                          i = this.pendingResolve;
                        this.pendingResolve = (t) => {
                          (clearTimeout(n), i(t));
                        };
                      }).then((t) =>
                        Object.assign(Object.assign({}, t), {
                          rrOrderId: l.rr_order_id,
                        }),
                      )
                    : this._waitForWebApproval(l)
                  : Object.assign({ approved: !1 }, l);
            });
          }
          _waitForWebApproval(t) {
            return (
              (this.pendingRrOrderId = t.rr_order_id),
              new Promise((e) => {
                const n = window.open(
                    t.approve_url,
                    "_blank",
                    "width=500,height=700",
                  ),
                  i = (t) => {
                    t.data &&
                      t.data.paypalToken &&
                      (window.removeEventListener("message", i),
                      clearInterval(r),
                      clearTimeout(a),
                      (this.pendingRrOrderId = null),
                      e({ approved: !0, paypalOrderId: t.data.paypalToken }));
                  },
                  r = setInterval(() => {
                    n &&
                      n.closed &&
                      (window.removeEventListener("message", i),
                      clearInterval(r),
                      clearTimeout(a),
                      this._abandonPendingOrder(),
                      e({ approved: !1 }));
                  }, 500),
                  a = setTimeout(() => {
                    (window.removeEventListener("message", i),
                      clearInterval(r),
                      n && !n.closed && n.close(),
                      this._abandonPendingOrder(),
                      e({ approved: !1 }));
                  }, 3e5);
                window.addEventListener("message", i);
              }).then((e) =>
                Object.assign(Object.assign({}, e), {
                  rrOrderId: t.rr_order_id,
                }),
              )
            );
          }
          captureAndComplete(t, e, n) {
            const i = new r.WM({ "Content-Type": "application/json" }),
              a = Object.assign(Object.assign({}, t), {
                cardProvider: c.y.cardProviders.PAYPAL,
                paymentData: Object.assign(Object.assign({}, t.paymentData), {
                  cardId: "paypal",
                  paypalOrderId: e,
                  rrOrderId: n,
                }),
              });
            return this.http
              .post(c.y.BASE_HOST + "/topups/creates/internationals/v3s", a, {
                headers: i,
              })
              .toPromise();
          }
        }
        return (
          (t.STORAGE_KEY = "paypal_pending_rr_order_id"),
          (t.ɵfac = function (e) {
            return new (e || t)(d.LFG(r.eN));
          }),
          (t.ɵprov = d.Yz7({ token: t, factory: t.ɵfac, providedIn: "root" })),
          t
        );
      })();
    },
  },
]);
