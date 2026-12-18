"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [8393],
  {
    58393: function (e, t, n) {
      n.d(t, {
        n: function () {
          return D;
        },
      });
      var a = n(97582),
        i = n(94490),
        o = n(29478),
        r = n(85650),
        s = n(17238),
        c = n(7887),
        l = n(81953),
        d = n(50970),
        p = n(88720),
        h = n(51863),
        u = n(88270),
        g = n(56046),
        _ = n(5469),
        m = n(48129),
        f = n(49723),
        y = n(38583);
      let v = (() => {
        class e {
          transform(e, ...t) {
            return e && e[0].toUpperCase() + e.substr(1).toLowerCase();
          }
        }
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵpipe = p.Yjl({ name: "capitalize", type: e, pure: !0 })),
          e
        );
      })();
      function C(e, t) {
        if (1 & e) {
          const e = p.EpF();
          (p.TgZ(0, "ion-buttons", 14),
            p.TgZ(1, "ion-button", 15),
            p.NdJ("click", function () {
              return (p.CHM(e), p.oxw().goBackFrom());
            }),
            p._UZ(2, "ion-icon", 16),
            p.qZA(),
            p.qZA());
        }
      }
      function P(e, t) {
        (1 & e && (p.TgZ(0, "p", 17), p._uU(1), p.ALo(2, "translate"), p.qZA()),
          2 & e &&
            (p.xp6(1), p.Oqu(p.lcZ(2, 1, "add_funds_modal.funds_hint"))));
      }
      function b(e, t) {
        1 & e && (p.TgZ(0, "ion-col", 21), p._UZ(1, "div", 22), p.qZA());
      }
      function x(e, t) {
        if (
          (1 & e &&
            (p.TgZ(0, "ion-row", 19),
            p.YNc(1, b, 2, 0, "ion-col", 20),
            p.qZA()),
          2 & e)
        ) {
          const e = p.oxw(2);
          (p.xp6(1),
            p.Q6J("ngForOf", e.faceValues)("ngForTrackBy", e.trackByIndex));
        }
      }
      const O = function (e) {
        return { active: e };
      };
      function S(e, t) {
        if (1 & e) {
          const e = p.EpF();
          (p.TgZ(0, "ion-col", 29),
            p.TgZ(1, "ion-card", 30),
            p.NdJ("click", function () {
              const t = p.CHM(e).$implicit;
              return p.oxw(4).changeFaceValue(t);
            }),
            p.TgZ(2, "ion-card-content", 31),
            p._UZ(3, "ion-icon", 32),
            p.TgZ(4, "div", 33),
            p.TgZ(5, "span", 34),
            p._uU(6),
            p.qZA(),
            p.TgZ(7, "span", 35),
            p._uU(8),
            p.qZA(),
            p.qZA(),
            p.qZA(),
            p.qZA(),
            p.qZA());
        }
        if (2 & e) {
          const e = t.$implicit,
            n = p.oxw(4);
          (p.Q6J("ngClass", p.VKq(6, O, n.isSelectedFaceValue(e))),
            p.xp6(3),
            p.s9C(
              "name",
              n.isSelectedFaceValue(e) ? "radio-button-on" : "radio-button-off",
            ),
            p.Q6J("color", n.isSelectedFaceValue(e) ? "primary" : "medium"),
            p.xp6(3),
            p.AsE("", n.currency_symbol, "", e, ""),
            p.xp6(2),
            p.Oqu(n.currency));
        }
      }
      function E(e, t) {
        if (
          (1 & e &&
            (p.TgZ(0, "ion-row", 27),
            p.YNc(1, S, 9, 8, "ion-col", 28),
            p.qZA()),
          2 & e)
        ) {
          const e = p.oxw(3);
          (p.xp6(1),
            p.Q6J("ngForOf", e.faceValues)("ngForTrackBy", e.trackByIndex));
        }
      }
      function A(e, t) {
        if (
          (1 & e &&
            (p.TgZ(0, "ion-row"),
            p.TgZ(1, "ion-col"),
            p.YNc(2, E, 2, 2, "ion-row", 23),
            p.TgZ(3, "ion-row", 24),
            p.TgZ(4, "div", 25),
            p._UZ(5, "ion-icon", 26),
            p.TgZ(6, "div"),
            p._uU(7),
            p.ALo(8, "translate"),
            p.qZA(),
            p.qZA(),
            p.qZA(),
            p.qZA(),
            p.qZA()),
          2 & e)
        ) {
          const e = p.oxw(2);
          (p.xp6(2),
            p.Q6J("ngIf", e.faceValues.length),
            p.xp6(5),
            p.Oqu(p.lcZ(8, 2, "add_funds_modal.funds_desc_3")));
        }
      }
      function w(e, t) {
        if (
          (1 & e &&
            (p.TgZ(0, "div"),
            p.YNc(1, x, 2, 2, "ion-row", 18),
            p.YNc(2, A, 9, 4, "ion-row", 12),
            p.qZA()),
          2 & e)
        ) {
          const e = p.oxw();
          (p.Q6J("@slideBackAnimation", e.isGoingBack),
            p.xp6(1),
            p.Q6J("ngIf", e.isLoadingConfig),
            p.xp6(1),
            p.Q6J("ngIf", !e.isLoadingConfig));
        }
      }
      function M(e, t) {
        if (1 & e) {
          const e = p.EpF();
          (p.TgZ(0, "div"),
            p.TgZ(1, "div", 36),
            p.TgZ(2, "div", 37),
            p.TgZ(3, "span", 38),
            p._uU(4),
            p.ALo(5, "translate"),
            p.qZA(),
            p.TgZ(6, "span", 39),
            p._uU(7),
            p.ALo(8, "number"),
            p.qZA(),
            p.qZA(),
            p.TgZ(9, "p", 40),
            p._UZ(10, "ion-icon", 41),
            p._uU(11),
            p.ALo(12, "translate"),
            p.qZA(),
            p.qZA(),
            p.TgZ(13, "ion-row"),
            p.TgZ(14, "ion-col", 42),
            p.TgZ(15, "payment-gateway", 43),
            p.NdJ("onPaymentGatewaySelected", function (t) {
              return (p.CHM(e), p.oxw().onPaymentGatewaySelected(t));
            })("addCardModeChange", function (t) {
              return (p.CHM(e), (p.oxw().isAddCardOpen = t));
            }),
            p.qZA(),
            p.qZA(),
            p.qZA(),
            p.qZA());
        }
        if (2 & e) {
          const e = p.oxw();
          (p.Q6J("@slideAnimation", !e.isGoingBack),
            p.xp6(4),
            p.Oqu(p.lcZ(5, 12, "add_funds_modal.total_label")),
            p.xp6(3),
            p.lnq(
              "",
              e.currency_symbol,
              "",
              p.xi3(8, 14, e.totalPay, "1.2-2"),
              " ",
              e.currency,
              "",
            ),
            p.xp6(4),
            p.hij(" ", p.lcZ(12, 17, "add_funds_modal.funds_hint"), " "),
            p.xp6(4),
            p.Q6J("totalPay", e.totalPay)("currency", e.currency)(
              "currencySymbol",
              e.currency_symbol,
            )("content", e.content)("procedence", e.procedence)(
              "compactMode",
              !0,
            ));
        }
      }
      function T(e, t) {
        if (1 & e) {
          const e = p.EpF();
          (p.TgZ(0, "div", 47),
            p.TgZ(1, "ion-button", 48),
            p.NdJ("click", function () {
              return (p.CHM(e), p.oxw(2).goToPayment());
            }),
            p._uU(2),
            p.ALo(3, "capitalize"),
            p.ALo(4, "translate"),
            p.qZA(),
            p.qZA());
        }
        if (2 & e) {
          const e = p.oxw(2);
          (p.xp6(1),
            p.Q6J("disabled", null == e.faceValueSelected),
            p.xp6(1),
            p.hij(
              " ",
              p.lcZ(3, 2, p.lcZ(4, 4, "add_funds_modal.go_to_payment")),
              " ",
            ));
        }
      }
      function R(e, t) {
        if ((1 & e && p._UZ(0, "ion-icon", 52), 2 & e)) {
          const e = p.oxw(3);
          p.Q6J("src", e.buttonConfig.icon);
        }
      }
      function k(e, t) {
        if (1 & e) {
          const e = p.EpF();
          (p.TgZ(0, "div", 49),
            p.TgZ(1, "ion-button", 50),
            p.NdJ("click", function () {
              return (p.CHM(e), p.oxw(2).onClickToPay());
            }),
            p.YNc(2, R, 1, 1, "ion-icon", 51),
            p._uU(3),
            p.ALo(4, "translate"),
            p.qZA(),
            p.qZA());
        }
        if (2 & e) {
          const e = p.oxw(2);
          (p.xp6(1),
            p.Udp(
              "--background",
              null == e.buttonConfig ? null : e.buttonConfig.background,
            )("--color", null == e.buttonConfig ? null : e.buttonConfig.color)(
              "--dynamic-shadow",
              null == e.buttonConfig ? null : e.buttonConfig.shadow,
            )(
              "--dynamic-before-display",
              null == e.buttonConfig ? null : e.buttonConfig.beforeDisplay,
            ),
            p.Q6J("disabled", e.isPaymentDisabled()),
            p.xp6(1),
            p.Q6J("ngIf", null == e.buttonConfig ? null : e.buttonConfig.icon),
            p.xp6(1),
            p.hij(" ", p.lcZ(4, 11, "add_funds_modal.finish_and_pay"), " "));
        }
      }
      function I(e, t) {
        if (
          (1 & e &&
            (p.TgZ(0, "ion-footer", 44),
            p.YNc(1, T, 5, 6, "div", 45),
            p.YNc(2, k, 5, 13, "div", 46),
            p.qZA()),
          2 & e)
        ) {
          const e = p.oxw();
          (p.xp6(1),
            p.Q6J("ngIf", !e.showPaymentComponent),
            p.xp6(1),
            p.Q6J("ngIf", e.showPaymentComponent));
        }
      }
      const L = function (e) {
        return { "pg-addcard-open": e };
      };
      let D = (() => {
        class e {
          constructor(e, t, n, a, i, o, r, s) {
            ((this.modalCtrl = e),
              (this.platform = t),
              (this._paymentService = n),
              (this._utilsService = a),
              (this._fundsService = i),
              (this._translate = o),
              (this._analyticsService = r),
              (this._paypalService = s),
              (this.isGoingBack = !1),
              (this.isAddCardOpen = !1),
              (this.isProcessingPayment = !1),
              (this.scrollHeader = !1),
              (this.procedence = "home"),
              (this.faceValues = [5, 10, 20, 30, 50]),
              (this.totalPay = 0),
              (this.faceValueSelected = null),
              (this.showPaymentComponent = !1),
              (this.isLoadingConfig = !0),
              (this.currency = ""),
              (this.currency_symbol = ""),
              (this.country_code = ""),
              (this.canSeeCallingCardService = !1),
              (this.cardProvider = null),
              (this.cardSelectedId = null),
              (this.cardSelectedBrand = null),
              (this.cardData3dsLookup = null),
              (this.cardData3dsCompleted = null),
              (this.walletPayResult = null),
              (this.buttonConfig = null),
              (this.onBackButtonEvent = null),
              (this.onCardVerificationSuccess = null),
              (this.onCardVerification3dsSuccess = null),
              (this.totalPayRequestSeq = 0),
              this.getTranslations(),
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
                          this._utilsService.messages.CANCELLED_3DS_CHALLENGE,
                          this._translate.instant(
                            "add_funds_modal.payment_declined",
                          ),
                        ))
                      : ((this.cardData3dsCompleted = e),
                        this.processPayment());
                  },
                )),
              this.platform.ready().then(() => {
                this.onBackButtonEvent =
                  this.platform.backButton.subscribeWithPriority(101, (e) => {
                    this.showPaymentComponent ? this.goBackToOrder() : e();
                  });
              }));
          }
          ionViewDidEnter() {
            (this._analyticsService.setFirebaseScreenName(
              "balance_refill",
              "BalanceRefill",
            ),
              this._analyticsService.logFirebaseEvent(
                this._analyticsService.CUSTOM_EVENTS
                  .RR_BALANCE_REFILL_MODAL_OPEN,
              ),
              this.logContentViewEvent());
          }
          ngAfterViewInit() {
            return (0, a.mG)(this, void 0, void 0, function* () {
              this._utilsService.getConfig().subscribe(
                (e) => {
                  (this.changeFaceValue(10),
                    (this.currency = e.currency),
                    (this.currency_symbol = e.currency_symbol),
                    (this.canSeeCallingCardService =
                      e.canSeeCallingCardService),
                    (this.country_code = e.country_code),
                    (this.isLoadingConfig = !1));
                },
                (e) =>
                  (0, a.mG)(this, void 0, void 0, function* () {
                    ((this.isLoadingConfig = !1), yield this.dismiss());
                  }),
              );
            });
          }
          ngOnDestroy() {
            (this.onBackButtonEvent.unsubscribe(),
              this.onCardVerificationSuccess.unsubscribe(),
              this.onCardVerification3dsSuccess.unsubscribe());
          }
          ionViewWillLeave() {
            this._fundsService.notifyBalanceRefresh();
          }
          onScroll(e) {
            this.scrollHeader = e.detail.scrollTop >= r.V;
          }
          onPaymentGatewaySelected(e) {
            return (0, a.mG)(this, void 0, void 0, function* () {
              null != e
                ? ((this.cardProvider = e.provider),
                  (this.cardData3dsLookup = e.cardData3dsLookup),
                  (this.cardSelectedId = e.card_id),
                  (this.cardSelectedBrand = e.card_brand),
                  (this.buttonConfig = e.buttonConfig),
                  (this.walletPayResult = e.walletPayResult),
                  (this.cardData3dsCompleted = null),
                  "clickToPay" == e.action && (yield this.processPayment()))
                : ((this.cardProvider = null),
                  (this.cardData3dsLookup = null),
                  (this.cardSelectedId = null),
                  (this.cardSelectedBrand = null),
                  (this.cardData3dsCompleted = null),
                  (this.walletPayResult = null),
                  (this.buttonConfig = null));
            });
          }
          processPayment() {
            return (0, a.mG)(this, void 0, void 0, function* () {
              if (this.cardProvider === d.y.cardProviders.PAYPAL)
                return void (yield this.processPayPalPayment());
              const e = this;
              this.isProcessingPayment = !0;
              const t = this.cardSelectedId;
              if (!t)
                return (
                  (this.isProcessingPayment = !1),
                  this._utilsService.dismissLoading(),
                  void (yield this._utilsService.showErrorAlert(
                    this._translate.instant("add_funds_modal.select_card"),
                    this._translate.instant("add_funds_modal.card_required"),
                  ))
                );
              yield this._utilsService.showLoading(
                !1,
                this._translate.instant("cell_topup_page.payment_in_progress"),
              );
              let n = {
                type: "balance_refill",
                data: { amount: this.faceValueSelected },
                paymentData: {
                  cardProvider: this.cardProvider,
                  cardId: t,
                  cardData3dsCompleted: null,
                  cardData3dsLookup: null,
                  walletPayResult: this.walletPayResult,
                  amount: this.faceValueSelected,
                  source: "APP",
                  platform: this.platform.is("ios")
                    ? "ios"
                    : this.platform.is("android")
                      ? "android"
                      : null,
                },
              };
              if (this.cardData3dsCompleted && !this.cardData3dsCompleted.error)
                ((n.paymentData.cardData3dsCompleted =
                  this.cardData3dsCompleted),
                  (n.paymentData.cardData3dsCompleted.lookupFullResponse =
                    this.cardData3dsLookup.lookupData),
                  (n.paymentData.cardData3dsCompleted.browserInfo =
                    this.cardData3dsLookup.browserInfo));
              else if (this.cardData3dsLookup && !this.cardData3dsCompleted)
                try {
                  n.paymentData.cardData3dsLookup = {
                    threeDSServerTransID:
                      e.cardData3dsLookup.lookupData.threeDSServerTransID,
                    token3ds: e.cardData3dsLookup.tokenData.token_3ds,
                    browserInfo: e.cardData3dsLookup.browserInfo,
                    version3ds: e.cardData3dsLookup.lookupData.version3ds,
                    lookupFullResponse: this.cardData3dsLookup.lookupData,
                  };
                } catch (i) {
                  n.paymentData.cardData3dsLookup = null;
                }
              this._fundsService.addFunds(n).subscribe(
                (t) =>
                  (0, a.mG)(this, void 0, void 0, function* () {
                    switch (
                      ("PAYMENT_COMPLETED" !== t.action &&
                        this._utilsService.dismissLoading(),
                      t.action)
                    ) {
                      case "REQUIRE_CARD_VERIFICATION":
                        (yield this._utilsService.showLoading(!0),
                          yield (yield this.modalCtrl.create({
                            component: c.N,
                            componentProps: { verificationData: t },
                          })).present(),
                          yield this._utilsService.dismissLoading());
                        break;
                      case "REQUIRE_CARD_VERIFICATION_3DS":
                        (yield this._utilsService.showLoading(!0),
                          yield (yield this.modalCtrl.create({
                            component: l.R,
                            componentProps: {
                              token3ds: e.cardData3dsLookup.tokenData.token_3ds,
                              baseUrl: e.cardData3dsLookup.tokenData.base_url,
                              version3ds: t.version3ds,
                              authData3ds: t.data,
                            },
                          })).present(),
                          yield this._utilsService.dismissLoading());
                        break;
                      case "CARD_DECLINED":
                        ("NOT_SUFFICIENT_FUNDS" ===
                        (this._analyticsService.logFirebaseEvent(
                          this._analyticsService.CUSTOM_EVENTS
                            .RR_BALANCE_REFILL_PAYMENT_DECLINED,
                          {
                            error_code: t.error_code || "CARD_DECLINED",
                            error_reason: t.message || "",
                          },
                        ),
                        t.error_code)
                          ? yield this._utilsService.showErrorAlert(
                              this._utilsService.messages.NOT_SUFFICIENT_FUNDS,
                              this._translate.instant(
                                "add_funds_modal.payment_declined",
                              ),
                            )
                          : yield this._utilsService.showErrorAlert(
                              t.message,
                              this._translate.instant(
                                "add_funds_modal.payment_declined",
                              ),
                            ),
                          (this.isProcessingPayment = !1));
                        break;
                      case "CARD_BLOCKED":
                        (yield this._utilsService.showErrorAlert(
                          t.message,
                          this._translate.instant(
                            "add_funds_modal.payment_declined",
                          ),
                        ),
                          this.PaymentGatewayComponentChild &&
                            "function" ==
                              typeof this.PaymentGatewayComponentChild
                                .loadCards &&
                            this.PaymentGatewayComponentChild.loadCards(!1),
                          (this.isProcessingPayment = !1));
                        break;
                      case "USER_BLOCKED":
                      case "TOPUP_BLACKLIST":
                      case "CUSTOM_ERROR":
                        (yield this._utilsService.showErrorAlert(t.message),
                          (this.isProcessingPayment = !1));
                        break;
                      case "PAYMENT_COMPLETED":
                        (this.logPurchaseEvent({
                          order_id: t.order_id,
                          is_first_order: t.is_first_order,
                        }),
                          this._analyticsService.trackCustomerIoEvent(
                            "payment_completed",
                            {
                              product_type: "refill",
                              order_id: t.order_id,
                              amount: this.faceValueSelected,
                            },
                          ),
                          e._utilsService.dismissLoading(),
                          e._fundsService.notifyBalanceRefresh(),
                          yield e._utilsService.showSuccessAlert(t.message),
                          yield e.dismiss());
                        break;
                      default:
                        (yield this._utilsService.showErrorAlert(
                          this._utilsService.messages.GENERAL_ERROR,
                        ),
                          (this.isProcessingPayment = !1));
                    }
                  }),
                (e) =>
                  (0, a.mG)(this, void 0, void 0, function* () {
                    (console.error("[Add Funds] Backend error:", e),
                      this._utilsService.dismissLoading(),
                      yield this._utilsService.showErrorAlert(
                        this._utilsService.messages.GENERAL_ERROR,
                      ),
                      (this.isProcessingPayment = !1));
                  }),
              );
            });
          }
          buildBalanceRefillV3Payload() {
            return {
              cardProvider: d.y.cardProviders.PAYPAL,
              type: "balance_refill",
              data: { amount: this.faceValueSelected },
              paymentData: {
                cardProvider: d.y.cardProviders.PAYPAL,
                cardId: "paypal",
                walletPayResult: null,
                amount: this.faceValueSelected,
                source: "APP",
                platform: this.platform.is("ios")
                  ? "ios"
                  : this.platform.is("android")
                    ? "android"
                    : null,
              },
            };
          }
          processPayPalPayment() {
            return (0, a.mG)(this, void 0, void 0, function* () {
              this.isProcessingPayment = !0;
              try {
                yield this._utilsService.showLoading(
                  !1,
                  this._translate.instant(
                    "cell_topup_page.payment_in_progress",
                  ),
                );
                const e = this.buildBalanceRefillV3Payload(),
                  t = yield this._paypalService.initiateAndWaitForApproval(e);
                if (!t.approved)
                  return (
                    this._utilsService.dismissLoading(),
                    void (this.isProcessingPayment = !1)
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
                      is_first_order: n.is_first_order,
                    }),
                    this._analyticsService.trackCustomerIoEvent(
                      "payment_completed",
                      {
                        product_type: "refill",
                        order_id: n.order_id,
                        amount: this.faceValueSelected,
                      },
                    ),
                    this._fundsService.notifyBalanceRefresh(),
                    yield this._utilsService.showSuccessAlert(n.message),
                    yield this.dismiss())
                  : "CARD_DECLINED" === n.action
                    ? (this._analyticsService.logFirebaseEvent(
                        this._analyticsService.CUSTOM_EVENTS
                          .RR_BALANCE_REFILL_PAYMENT_DECLINED,
                        {
                          error_code: n.error_code || "CARD_DECLINED",
                          error_reason: n.message || "",
                        },
                      ),
                      yield this._utilsService.showErrorAlert(
                        n.message,
                        this._translate.instant(
                          "add_funds_modal.payment_declined",
                        ),
                      ),
                      (this.isProcessingPayment = !1))
                    : (yield this._utilsService.showErrorAlert(
                        n.message || this._utilsService.messages.GENERAL_ERROR,
                      ),
                      (this.isProcessingPayment = !1));
              } catch (e) {
                (this._utilsService.dismissLoading(),
                  yield this._utilsService.showErrorAlert(
                    this._utilsService.messages.GENERAL_ERROR,
                  ),
                  (this.isProcessingPayment = !1));
              }
            });
          }
          goToPayment() {
            ((this.isGoingBack = !1),
              (this.showPaymentComponent = !0),
              this.logAddToCartEvent(),
              this.logBeginCheckoutEvent());
          }
          getTotalPay() {
            const e = ++this.totalPayRequestSeq;
            this._paymentService
              .getTotalPay({ amount: this.faceValueSelected })
              .subscribe(
                (t) => {
                  e === this.totalPayRequestSeq &&
                    t &&
                    t.total_pay &&
                    (this.totalPay = t.total_pay);
                },
                (t) => {
                  e === this.totalPayRequestSeq &&
                    this._utilsService.showToast(
                      "top",
                      this._utilsService.messages.GENERAL_ERROR,
                      [],
                      3e3,
                    );
                },
              );
          }
          isSelectedFaceValue(e) {
            return !(!this.faceValueSelected || e != this.faceValueSelected);
          }
          changeFaceValue(e) {
            ((this.faceValueSelected = e),
              (this.totalPay = e),
              this.getTotalPay());
          }
          goBackToOrder() {
            ((this.isGoingBack = !0),
              (this.showPaymentComponent = !1),
              (this.isAddCardOpen = !1));
          }
          goBackFrom() {
            this.showPaymentComponent && this.goBackToOrder();
          }
          onClickToAddCard() {
            return (0, a.mG)(this, void 0, void 0, function* () {
              yield this.PaymentGatewayComponentChild.showAddCardForm();
            });
          }
          onClickToPay() {
            return (0, a.mG)(this, void 0, void 0, function* () {
              yield this.PaymentGatewayComponentChild.clickToPay();
            });
          }
          isPaymentDisabled() {
            return this.isProcessingPayment || !this.cardSelectedId;
          }
          dismiss() {
            return (0, a.mG)(this, void 0, void 0, function* () {
              yield this.modalCtrl.dismiss();
            });
          }
          getTranslations() {
            (this._translate
              .get("add_funds_modal.add_balance")
              .subscribe((e) => {
                this.addFundsTxt = e;
              }),
              this._translate
                .get("add_funds_modal.payment_form")
                .subscribe((e) => {
                  this.paymentFormTxt = e;
                }),
              this._translate
                .get("add_funds_modal.make_calls")
                .subscribe((e) => {
                  this.makeCallsTxt = e;
                }));
          }
          logContentViewEvent() {
            (this._analyticsService.logFirebaseEvent(
              this._analyticsService.FIREBASE_EVENTS.VIEW_ITEM,
              {
                currency: "USD",
                items: [
                  {
                    item_id: "balance_refill",
                    item_name: "Balance Refill",
                    item_category: "BalanceRefill",
                    quantity: 1,
                  },
                ],
              },
            ),
              this._analyticsService.logFacebookEvent(
                this._analyticsService.FACEBOOK_EVENTS.CONTENT_VIEW,
                { fb_content_type: "BalanceRefill" },
              ));
          }
          logAddToCartEvent() {
            (this._analyticsService.logFirebaseEvent(
              this._analyticsService.FIREBASE_EVENTS.ADD_TO_CART,
              {
                currency: this.currency,
                value: this.totalPay,
                items: [
                  {
                    item_id: this.faceValueSelected,
                    item_name: this.faceValueSelected,
                    item_category: "BalanceRefill",
                    price: this.totalPay,
                    quantity: 1,
                  },
                ],
              },
            ),
              this._analyticsService.logFacebookEvent(
                this._analyticsService.FACEBOOK_EVENTS.ADD_TO_CART,
                {
                  fb_content_id: this.faceValueSelected,
                  fb_content: this.faceValueSelected,
                  fb_content_type: "BalanceRefill",
                  fb_price: this.totalPay,
                  fb_quantity: 1,
                  fb_currency: this.currency,
                },
              ));
          }
          logBeginCheckoutEvent() {
            (this._analyticsService.logFirebaseEvent(
              this._analyticsService.FIREBASE_EVENTS.BEGIN_CHECKOUT,
              {
                currency: this.currency,
                value: this.totalPay,
                items: [
                  {
                    item_id: this.faceValueSelected,
                    item_name: this.faceValueSelected,
                    item_category: "BalanceRefill",
                    price: this.totalPay,
                    quantity: 1,
                  },
                ],
              },
            ),
              this._analyticsService.logFacebookEvent(
                this._analyticsService.FACEBOOK_EVENTS.INITIATED_CHECKOUT,
                {
                  fb_content_id: [this.faceValueSelected],
                  fb_content: [this.faceValueSelected],
                  fb_content_type: ["BalanceRefill"],
                  fb_price: [this.totalPay],
                  fb_quantity: [1],
                  fb_currency: this.currency,
                },
              ));
          }
          logPurchaseEvent(e = {}) {
            try {
              let t = {
                currency: this.currency,
                value: this.totalPay,
                transaction_id: e.order_id,
                items: [
                  {
                    item_id: this.faceValueSelected,
                    item_name: this.faceValueSelected,
                    item_category: "BalanceRefill",
                    price: this.totalPay,
                    quantity: 1,
                  },
                ],
              };
              (this._analyticsService.logFirebaseEvent(
                this._analyticsService.CUSTOM_EVENTS
                  .RR_BALANCE_REFILL_PAYMENT_COMPLETED,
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
                  revenue: this.totalPay,
                  currency: this.currency,
                  transactionId: e.order_id,
                  affiliation: "balance_refill",
                  contentIds: [this.faceValueSelected],
                }));
              let n = {
                fb_content_id: [this.faceValueSelected],
                fb_content: [this.faceValueSelected],
                fb_content_type: ["BalanceRefill"],
                fb_price: [this.totalPay],
                fb_quantity: [1],
                fb_currency: this.currency,
                fb_order_id: e.order_id,
                fb_receipt_id: e.order_id,
                fb_revenue: this.totalPay,
              };
              (this._analyticsService.logFacebookEvent(
                this._analyticsService.FACEBOOK_EVENTS.PURCHASE,
                n,
              ),
                e.is_first_order &&
                  this._analyticsService.logFacebookEvent(
                    this._analyticsService.FACEBOOK_EVENTS.FIRST_PURCHASE,
                    n,
                  ));
            } catch (t) {
              console.error(t);
            }
          }
          trackByIndex(e) {
            return e;
          }
        }
        return (
          (e.ɵfac = function (t) {
            return new (t || e)(
              p.Y36(i.IN),
              p.Y36(i.t4),
              p.Y36(h.t),
              p.Y36(u.F),
              p.Y36(g.B),
              p.Y36(_.sK),
              p.Y36(m.y),
              p.Y36(f.a),
            );
          }),
          (e.ɵcmp = p.Xpm({
            type: e,
            selectors: [["ng-component"]],
            viewQuery: function (e, t) {
              if ((1 & e && (p.Gf(i.W2, 5), p.Gf(o.$, 5)), 2 & e)) {
                let e;
                (p.iGM((e = p.CRH())) && (t.content = e.first),
                  p.iGM((e = p.CRH())) &&
                    (t.PaymentGatewayComponentChild = e.first));
              }
            },
            decls: 17,
            vars: 14,
            consts: [
              ["fullscreen", ""],
              [1, "add-card-sheet", "modal-sheet-medium", 3, "ngClass"],
              ["aria-hidden", "true", 1, "sheet-handle"],
              [
                "type",
                "button",
                "aria-label",
                "Close",
                1,
                "acf-close",
                3,
                "click",
              ],
              ["name", "close-outline"],
              [1, "acf-header"],
              ["slot", "start", 4, "ngIf"],
              [1, "header-icon-container"],
              ["aria-hidden", "true", 3, "name"],
              ["class", "acf-hint", 4, "ngIf"],
              [1, "acf-scroll"],
              [1, "acf-body", 2, "position", "relative"],
              [4, "ngIf"],
              ["class", "modal-sheet-footer", 4, "ngIf"],
              ["slot", "start"],
              ["shape", "round", "fill", "solid", 1, "circle-btn", 3, "click"],
              ["src", "assets/imgs/arrow_back.svg"],
              [1, "acf-hint"],
              [
                "class",
                "acf-skeleton-grid ion-margin-top",
                "aria-hidden",
                "true",
                4,
                "ngIf",
              ],
              ["aria-hidden", "true", 1, "acf-skeleton-grid", "ion-margin-top"],
              [
                "class",
                "topup-face-value-container acf-skeleton-cell",
                4,
                "ngFor",
                "ngForOf",
                "ngForTrackBy",
              ],
              [1, "topup-face-value-container", "acf-skeleton-cell"],
              [1, "acf-skeleton-card", "skel-shimmer"],
              ["class", "ion-margin-top", 4, "ngIf"],
              [1, "small-text-container"],
              [1, "small-text"],
              ["name", "information-circle-outline", "color", "medium"],
              [1, "ion-margin-top"],
              [
                "class",
                "topup-face-value-container",
                3,
                "ngClass",
                4,
                "ngFor",
                "ngForOf",
                "ngForTrackBy",
              ],
              [1, "topup-face-value-container", 3, "ngClass"],
              [1, "topup-face-value-selector", 3, "click"],
              [1, "small-box-content"],
              [3, "color", "name"],
              [1, "inner"],
              [1, "regularText"],
              [1, "currency"],
              [1, "af-order-card"],
              [1, "af-order-row"],
              [1, "af-order-label"],
              [1, "af-order-amount"],
              [1, "af-order-desc"],
              ["name", "call-outline"],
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
                "addCardModeChange",
              ],
              [1, "modal-sheet-footer"],
              ["class", "checkout-footer", 4, "ngIf"],
              ["class", "checkout-footer payment-footer-sheet", 4, "ngIf"],
              [1, "checkout-footer"],
              [1, "rr-btn", "rr-btn--primary", 3, "disabled", "click"],
              [1, "checkout-footer", "payment-footer-sheet"],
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
            template: function (e, t) {
              (1 & e &&
                (p.TgZ(0, "ion-content", 0),
                p.TgZ(1, "div", 1),
                p._UZ(2, "div", 2),
                p.TgZ(3, "button", 3),
                p.NdJ("click", function () {
                  return t.dismiss();
                }),
                p._UZ(4, "ion-icon", 4),
                p.qZA(),
                p.TgZ(5, "div", 5),
                p.YNc(6, C, 3, 0, "ion-buttons", 6),
                p.TgZ(7, "div", 7),
                p._UZ(8, "ion-icon", 8),
                p.qZA(),
                p.TgZ(9, "h3"),
                p._uU(10),
                p.qZA(),
                p.YNc(11, P, 3, 3, "p", 9),
                p.qZA(),
                p.TgZ(12, "div", 10),
                p.TgZ(13, "div", 11),
                p.YNc(14, w, 3, 3, "div", 12),
                p.YNc(15, M, 16, 19, "div", 12),
                p.qZA(),
                p.qZA(),
                p.qZA(),
                p.qZA(),
                p.YNc(16, I, 3, 2, "ion-footer", 13)),
                2 & e &&
                  (p.xp6(1),
                  p.Q6J("ngClass", p.VKq(12, L, t.isAddCardOpen)),
                  p.xp6(5),
                  p.Q6J("ngIf", t.showPaymentComponent),
                  p.xp6(1),
                  p.Udp(
                    "background",
                    t.showPaymentComponent ? "#f5f6ff" : "#e8f5e9",
                  ),
                  p.xp6(1),
                  p.Udp(
                    "color",
                    t.showPaymentComponent ? "#6a6cec" : "#4caf50",
                  ),
                  p.Q6J(
                    "name",
                    t.showPaymentComponent ? "card-outline" : "wallet-outline",
                  ),
                  p.xp6(2),
                  p.Oqu(
                    t.showPaymentComponent ? t.paymentFormTxt : t.addFundsTxt,
                  ),
                  p.xp6(1),
                  p.Q6J("ngIf", !t.showPaymentComponent),
                  p.xp6(3),
                  p.Q6J("ngIf", !t.showPaymentComponent),
                  p.xp6(1),
                  p.Q6J("ngIf", t.showPaymentComponent),
                  p.xp6(1),
                  p.Q6J("ngIf", !t.showPaymentComponent || !t.isAddCardOpen)));
            },
            directives: [
              i.W2,
              y.mk,
              i.gu,
              y.O5,
              i.Sm,
              i.YG,
              i.Nd,
              y.sg,
              i.wI,
              i.PM,
              i.FN,
              o.$,
              i.fr,
            ],
            pipes: [_.X$, y.JJ, v],
            styles: [
              '@charset "UTF-8";.modal-sheet-small[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-small);height:var(--modal-height-small)}.modal-sheet-small[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-small[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-medium[_ngcontent-%COMP%], .add-card-sheet[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-medium);height:var(--modal-height-medium)}.modal-sheet-medium[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .add-card-sheet[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .add-card-sheet[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .add-card-sheet[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%], .add-card-sheet[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-medium[_ngcontent-%COMP%], .add-card-sheet[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-large[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-large);height:var(--modal-height-large)}.modal-sheet-large[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-large[_ngcontent-%COMP%]{padding:10px 18px 0}}.sheet-handle[_ngcontent-%COMP%]{width:44px;height:5px;border-radius:9999px;background:#e3e6ef;margin:4px auto 12px;flex-shrink:0;z-index:3}.acf-close[_ngcontent-%COMP%]{position:absolute;right:12px;top:12px;width:30px;height:30px;border-radius:999px;border:0;background:#f3f4f8;box-shadow:0 2px 6px #0f1f440f;display:grid;place-items:center;z-index:4}.acf-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#5e6d8d}.acf-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:2px 2px 0;flex-shrink:0;margin-bottom:.8em}.acf-header[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#6a6cec;background:#f5f6ff;border-radius:10px;padding:6px}.acf-header[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{margin:0;font-size:16px;font-weight:700;color:#1d1f28}.custom-toolbar-searchbar[_ngcontent-%COMP%]{padding-left:0!important;padding-right:0!important}.acf-skeleton-grid[_ngcontent-%COMP%]{padding:0}.acf-skeleton-cell[_ngcontent-%COMP%]{padding:5px}.acf-skeleton-card[_ngcontent-%COMP%]{height:56px;width:100%;border-radius:10px}.topup-face-value-container[_ngcontent-%COMP%]{color:var(--ion-color-gray-alt);flex-basis:50%;max-width:50%;padding:5px}.topup-face-value-container[_ngcontent-%COMP%]   .topup-face-value-selector[_ngcontent-%COMP%]{margin:0;width:auto!important;text-align:center!important;border-radius:10px;border:1px solid var(--ion-color-light);box-shadow:none;color:#2b2b2b!important;font-size:1.4em}.topup-face-value-container[_ngcontent-%COMP%]   .topup-face-value-selector[_ngcontent-%COMP%]   .small-box-content[_ngcontent-%COMP%]{padding:1em .8em;align-items:center;display:flex;justify-content:flex-start}.topup-face-value-container[_ngcontent-%COMP%]   .topup-face-value-selector[_ngcontent-%COMP%]   .small-box-content[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:1.2em}.topup-face-value-container[_ngcontent-%COMP%]   .topup-face-value-selector[_ngcontent-%COMP%]   .small-box-content[_ngcontent-%COMP%]   .inner[_ngcontent-%COMP%]{font-size:1em;margin-left:.5em}.topup-face-value-container[_ngcontent-%COMP%]   .topup-face-value-selector[_ngcontent-%COMP%]   .small-box-content[_ngcontent-%COMP%]   .inner[_ngcontent-%COMP%]   .regularText[_ngcontent-%COMP%]{font-weight:bold}.topup-face-value-container[_ngcontent-%COMP%]   .topup-face-value-selector[_ngcontent-%COMP%]   .small-box-content[_ngcontent-%COMP%]   .inner[_ngcontent-%COMP%]   .currency[_ngcontent-%COMP%]{margin-left:.2em;font-size:.8em;font-weight:bold;color:var(--ion-color-darkgray-alt)}.topup-face-value-container[_ngcontent-%COMP%]   .topup-face-value-selector[_ngcontent-%COMP%]   .small-box-content[_ngcontent-%COMP%] > *[_ngcontent-%COMP%]{display:inline-block}.topup-face-value-container.active[_ngcontent-%COMP%]   .topup-face-value-selector[_ngcontent-%COMP%]{box-shadow:var(--default-btn-shadow);border:2px solid var(--ion-color-tertiary)}.small-text-container[_ngcontent-%COMP%]{margin-top:1em;margin-bottom:.5em;font-size:12px;color:var(--ion-color-gray-alt);padding:1em .7em;background:#e9eafc;border-radius:10px;box-sizing:border-box}.small-text-container[_ngcontent-%COMP%]   .small-text[_ngcontent-%COMP%]{color:var(--ion-color-darkgray-alt);display:flex;align-items:flex-start;grid-gap:8px;gap:8px}.small-text-container[_ngcontent-%COMP%]   .small-text[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{flex-shrink:0;font-size:1.3em}.small-text-container[_ngcontent-%COMP%]   .small-text[_ngcontent-%COMP%]   div[_ngcontent-%COMP%]{flex:1}.small-text-container[_ngcontent-%COMP%]   .small-text[_ngcontent-%COMP%]   div[_ngcontent-%COMP%]   .highlight[_ngcontent-%COMP%]{font-weight:bold;color:var(--ion-color-tertiary)}ion-content[_ngcontent-%COMP%]{--background: transparent;position:relative}.add-card-sheet.pg-addcard-open[_ngcontent-%COMP%]{overflow:visible}.add-card-sheet.pg-addcard-open[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%]{padding-bottom:0}.acf-header[_ngcontent-%COMP%]{flex-wrap:wrap}.acf-header[_ngcontent-%COMP%]   .header-icon-container[_ngcontent-%COMP%]{border-radius:10px;padding:6px;display:flex;align-items:center;justify-content:center}.acf-header[_ngcontent-%COMP%]   .header-icon-container[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;background:transparent;padding:0;border-radius:0}.acf-header[_ngcontent-%COMP%]   ion-buttons[_ngcontent-%COMP%]{margin-left:-5px}.acf-header[_ngcontent-%COMP%]   ion-buttons[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{background:none;padding:0;border-radius:0}.acf-header[_ngcontent-%COMP%]   .acf-hint[_ngcontent-%COMP%]{flex-basis:100%;margin:-4px 0 0;font-size:13px;color:var(--ion-color-gray-alt);line-height:1.4}.acf-scroll[_ngcontent-%COMP%]{padding-bottom:0}.acf-body[_ngcontent-%COMP%]{display:grid;grid-gap:10px;gap:10px;padding:4px 2px 6px;overflow-x:hidden}.payment-footer-sheet[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:10px;gap:10px}.af-order-card[_ngcontent-%COMP%]{background:#fff;border-radius:18px;border:1px solid #E9ECF4;box-shadow:0 2px 8px #0000000f;padding:16px;margin-bottom:12px;display:flex;flex-direction:column;grid-gap:10px;gap:10px;margin-top:17px}.af-order-row[_ngcontent-%COMP%]{display:flex;align-items:baseline;justify-content:space-between}.af-order-label[_ngcontent-%COMP%]{font-size:16px;font-weight:800;color:var(--ion-color-dark);text-transform:uppercase;letter-spacing:.3px}.af-order-amount[_ngcontent-%COMP%]{font-size:18px;font-weight:800;color:var(--ion-color-dark)}.af-order-desc[_ngcontent-%COMP%]{display:flex;align-items:flex-start;grid-gap:8px;gap:8px;margin:0;padding-top:12px;border-top:1px dashed #E0E2EE;font-size:13px;font-weight:500;color:#555770;line-height:1.4}.af-order-desc[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{flex-shrink:0;font-size:16px;color:#6a6cec;margin-top:1px}.af-order-note[_ngcontent-%COMP%]{display:flex;align-items:flex-start;grid-gap:8px;gap:8px;margin:0;font-size:12px;font-weight:500;color:#7a7d90;line-height:1.4}.af-order-note[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{flex-shrink:0;font-size:15px;color:#b4b6c8;margin-top:1px}',
            ],
            data: {
              animation: [
                (0, s.X$)("slideAnimation", [
                  (0, s.eR)(":enter", [
                    (0, s.oB)({ transform: "translateX(100%)", opacity: 0 }),
                    (0, s.jt)(
                      "300ms ease-out",
                      (0, s.oB)({ transform: "translateX(0%)", opacity: 1 }),
                    ),
                  ]),
                  (0, s.eR)(":leave", [
                    (0, s.oB)({
                      position: "absolute",
                      width: "100%",
                      "z-index": 1,
                    }),
                    (0, s.jt)(
                      "300ms ease-in",
                      (0, s.oB)({ transform: "translateX(-100%)", opacity: 0 }),
                    ),
                  ]),
                ]),
                (0, s.X$)("slideBackAnimation", [
                  (0, s.eR)(":enter", [
                    (0, s.oB)({ transform: "translateX(-100%)", opacity: 0 }),
                    (0, s.jt)(
                      "300ms ease-out",
                      (0, s.oB)({ transform: "translateX(0%)", opacity: 1 }),
                    ),
                  ]),
                  (0, s.eR)(":leave", [
                    (0, s.oB)({
                      position: "absolute",
                      width: "100%",
                      "z-index": 1,
                    }),
                    (0, s.jt)(
                      "300ms ease-in",
                      (0, s.oB)({ transform: "translateX(100%)", opacity: 0 }),
                    ),
                  ]),
                ]),
              ],
            },
          })),
          e
        );
      })();
    },
    49723: function (e, t, n) {
      n.d(t, {
        a: function () {
          return d;
        },
      });
      var a = n(97582),
        i = n(91841),
        o = n(42138),
        r = n(28427),
        s = n(68384),
        c = n(50970),
        l = n(88720);
      let d = (() => {
        class e {
          constructor(t) {
            ((this.http = t),
              (this.pendingResolve = null),
              (this.pendingRrOrderId = null),
              (this.pendingResume = null),
              o.g.addListener("appUrlOpen", (t) => {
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
            return (0, a.mG)(this, void 0, void 0, function* () {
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
            return (0, a.mG)(this, void 0, void 0, function* () {
              const a = s.Capacitor.isNativePlatform(),
                o = new i.WM({ "Content-Type": "application/json" }),
                l = Object.assign(Object.assign({}, t), {
                  cardProvider: c.y.cardProviders.PAYPAL,
                  paymentData: Object.assign(
                    Object.assign(Object.assign({}, t.paymentData), {
                      cardId: "paypal",
                      paypalWebMode: !a,
                    }),
                    n ? { paypalForceNewVault: !0 } : {},
                  ),
                });
              let d;
              try {
                d = yield this.http
                  .post(
                    c.y.BASE_HOST + "/topups/creates/internationals/v3s",
                    l,
                    { headers: o },
                  )
                  .toPromise();
              } catch (p) {
                return { approved: !1 };
              }
              return "PAYPAL_VAULT_READY" === (null == d ? void 0 : d.action)
                ? {
                    approved: !0,
                    paypalOrderId: "USE_VAULT",
                    rrOrderId: d.rr_order_id,
                  }
                : d && "PAYPAL_REDIRECT" === d.action
                  ? a
                    ? new Promise((t) => {
                        ((this.pendingResolve = t),
                          (this.pendingRrOrderId = d.rr_order_id),
                          localStorage.setItem(
                            e.STORAGE_KEY,
                            String(d.rr_order_id),
                          ),
                          r.A.open({
                            url: d.approve_url,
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
                          a = this.pendingResolve;
                        this.pendingResolve = (e) => {
                          (clearTimeout(n), a(e));
                        };
                      }).then((e) =>
                        Object.assign(Object.assign({}, e), {
                          rrOrderId: d.rr_order_id,
                        }),
                      )
                    : this._waitForWebApproval(d)
                  : Object.assign({ approved: !1 }, d);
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
                  a = (e) => {
                    e.data &&
                      e.data.paypalToken &&
                      (window.removeEventListener("message", a),
                      clearInterval(i),
                      clearTimeout(o),
                      (this.pendingRrOrderId = null),
                      t({ approved: !0, paypalOrderId: e.data.paypalToken }));
                  },
                  i = setInterval(() => {
                    n &&
                      n.closed &&
                      (window.removeEventListener("message", a),
                      clearInterval(i),
                      clearTimeout(o),
                      this._abandonPendingOrder(),
                      t({ approved: !1 }));
                  }, 500),
                  o = setTimeout(() => {
                    (window.removeEventListener("message", a),
                      clearInterval(i),
                      n && !n.closed && n.close(),
                      this._abandonPendingOrder(),
                      t({ approved: !1 }));
                  }, 3e5);
                window.addEventListener("message", a);
              }).then((t) =>
                Object.assign(Object.assign({}, t), {
                  rrOrderId: e.rr_order_id,
                }),
              )
            );
          }
          captureAndComplete(e, t, n) {
            const a = new i.WM({ "Content-Type": "application/json" }),
              o = Object.assign(Object.assign({}, e), {
                cardProvider: c.y.cardProviders.PAYPAL,
                paymentData: Object.assign(Object.assign({}, e.paymentData), {
                  cardId: "paypal",
                  paypalOrderId: t,
                  rrOrderId: n,
                }),
              });
            return this.http
              .post(c.y.BASE_HOST + "/topups/creates/internationals/v3s", o, {
                headers: a,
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
