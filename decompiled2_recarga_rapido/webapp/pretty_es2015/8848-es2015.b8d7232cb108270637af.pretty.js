"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [8848],
  {
    8848: function (t, n, e) {
      (e.r(n),
        e.d(n, {
          GiftCardSummaryPageModule: function () {
            return T;
          },
        }));
      var r = e(38583),
        i = e(3679),
        o = e(94490),
        a = e(34481),
        s = e(97582),
        c = e(88720),
        d = e(34081),
        l = e(85650),
        g = e(48129),
        p = e(5469),
        u = e(88270),
        f = e(73071),
        h = e(77466);
      const m = ["requiredFormSection"];
      function _(t, n) {
        if ((1 & t && (c.TgZ(0, "span", 41), c._uU(1), c.qZA()), 2 & t)) {
          const t = c.oxw().$implicit;
          (c.xp6(1), c.Oqu(t.countryName));
        }
      }
      function x(t, n) {
        if ((1 & t && c._UZ(0, "span", 42), 2 & t)) {
          const t = c.oxw().$implicit;
          c.Q6J("innerHTML", t.display_text, c.oJD);
        }
      }
      function C(t, n) {
        if (
          (1 & t && (c.TgZ(0, "div", 50), c._UZ(1, "span", 51), c.qZA()), 2 & t)
        ) {
          const t = c.oxw(2).$implicit;
          (c.xp6(1), c.Q6J("innerHTML", t.display_discount, c.oJD));
        }
      }
      function y(t, n) {
        if ((1 & t && c._UZ(0, "ion-badge", 52), 2 & t)) {
          const t = c.oxw(2).$implicit;
          c.Q6J("innerHTML", t.discount_label, c.oJD);
        }
      }
      function b(t, n) {
        if (
          (1 & t &&
            (c.TgZ(0, "div", 43),
            c.YNc(1, C, 2, 1, "div", 44),
            c.TgZ(2, "div", 45),
            c.TgZ(3, "span", 46),
            c._uU(4),
            c.ALo(5, "translate"),
            c.qZA(),
            c.TgZ(6, "div", 47),
            c.YNc(7, y, 1, 1, "ion-badge", 48),
            c.TgZ(8, "span", 49),
            c._uU(9),
            c.qZA(),
            c.qZA(),
            c.qZA(),
            c.qZA()),
          2 & t)
        ) {
          const t = c.oxw().$implicit,
            n = c.oxw();
          (c.xp6(1),
            c.Q6J("ngIf", t.display_discount),
            c.xp6(3),
            c.Oqu(c.lcZ(5, 4, "gift_card_summary_page.you_pay")),
            c.xp6(3),
            c.Q6J("ngIf", t.discount_label),
            c.xp6(2),
            c.Oqu(n.formatPayAmount(t)));
        }
      }
      function v(t, n) {
        if (
          (1 & t &&
            (c.TgZ(0, "div", 59),
            c.TgZ(1, "label", 60),
            c._uU(2),
            c.qZA(),
            c.TgZ(3, "div", 61),
            c._UZ(4, "ion-input", 62),
            c.qZA(),
            c.qZA()),
          2 & t)
        ) {
          const t = n.$implicit,
            e = n.index,
            r = c.oxw(3);
          (c.xp6(2),
            c.Oqu(r.getFieldLabel(t)),
            c.xp6(2),
            c.Q6J(
              "formControlName",
              t.requiredField || t.label || "field_" + e,
            )("type", t.type || "text"));
        }
      }
      function O(t, n) {
        if (
          (1 & t &&
            (c.ynx(0),
            c.TgZ(1, "div", 53, 54),
            c.TgZ(3, "h4", 55),
            c._uU(4),
            c.ALo(5, "translate"),
            c.TgZ(6, "span", 56),
            c._uU(7, "*"),
            c.qZA(),
            c.qZA(),
            c.TgZ(8, "form", 57),
            c.YNc(9, v, 5, 3, "div", 58),
            c.qZA(),
            c.qZA(),
            c.BQk()),
          2 & t)
        ) {
          const t = c.oxw(2);
          (c.xp6(1),
            c.ekj("flash", t.highlightRequired),
            c.xp6(3),
            c.hij(
              " ",
              c.lcZ(5, 6, "gift_card_summary_page.required_info"),
              " ",
            ),
            c.xp6(4),
            c.Q6J("formGroup", t.dynamicForm),
            c.xp6(1),
            c.Q6J("ngForOf", t.giftCardsInCart[0].requiredFields)(
              "ngForTrackBy",
              t.trackByIndex,
            ));
        }
      }
      function M(t, n) {
        if (
          (1 & t &&
            (c.TgZ(0, "div", 63),
            c.TgZ(1, "h4", 32),
            c._uU(2),
            c.ALo(3, "translate"),
            c.qZA(),
            c.TgZ(4, "div", 64),
            c._UZ(5, "ion-icon", 65),
            c.TgZ(6, "span", 66),
            c._uU(7),
            c.qZA(),
            c.qZA(),
            c.TgZ(8, "p", 67),
            c._uU(9),
            c.qZA(),
            c.qZA()),
          2 & t)
        ) {
          const t = n.ngIf;
          (c.xp6(2),
            c.Oqu(c.lcZ(3, 4, "gift_card_summary_page.delivery_method")),
            c.xp6(3),
            c.Q6J("name", t.icon),
            c.xp6(2),
            c.Oqu(t.title),
            c.xp6(2),
            c.Oqu(t.description));
        }
      }
      function P(t, n) {
        if (1 & t) {
          const t = c.EpF();
          (c.TgZ(0, "div", 17),
            c.TgZ(1, "div", 18),
            c.TgZ(2, "div", 19),
            c.TgZ(3, "div", 20),
            c._UZ(4, "ion-img", 7),
            c.qZA(),
            c.TgZ(5, "div", 21),
            c.TgZ(6, "span", 22),
            c._uU(7),
            c.qZA(),
            c.YNc(8, _, 2, 1, "span", 23),
            c.TgZ(9, "span", 24),
            c._uU(10),
            c.qZA(),
            c.YNc(11, x, 1, 1, "span", 25),
            c.qZA(),
            c.TgZ(12, "ion-button", 26),
            c.NdJ("click", function () {
              const n = c.CHM(t).$implicit;
              return c.oxw().removeGiftCard(n.contactSelected, !1);
            }),
            c._UZ(13, "ion-icon", 27),
            c.qZA(),
            c.qZA(),
            c.YNc(14, b, 10, 6, "div", 28),
            c.qZA(),
            c.YNc(15, O, 10, 8, "ng-container", 29),
            c.YNc(16, M, 10, 6, "div", 30),
            c.TgZ(17, "div", 31),
            c.TgZ(18, "h4", 32),
            c._uU(19),
            c.ALo(20, "translate"),
            c.qZA(),
            c.TgZ(21, "div", 33),
            c.NdJ("click", function () {
              return (c.CHM(t), c.oxw().toggleInstructions());
            }),
            c.qZA(),
            c.qZA(),
            c.TgZ(22, "div", 34),
            c.TgZ(23, "div", 35),
            c.TgZ(24, "div", 36),
            c._UZ(25, "ion-icon", 37),
            c.qZA(),
            c.TgZ(26, "span"),
            c._uU(27),
            c.ALo(28, "translate"),
            c.qZA(),
            c.qZA(),
            c.TgZ(29, "div", 35),
            c.TgZ(30, "div", 36),
            c._UZ(31, "ion-icon", 38),
            c.qZA(),
            c.TgZ(32, "span"),
            c._uU(33),
            c.ALo(34, "translate"),
            c.qZA(),
            c.qZA(),
            c.TgZ(35, "div", 35),
            c.TgZ(36, "div", 36),
            c._UZ(37, "ion-icon", 39),
            c.qZA(),
            c.TgZ(38, "span"),
            c._uU(39),
            c.ALo(40, "translate"),
            c.qZA(),
            c.qZA(),
            c.qZA(),
            c.TgZ(41, "button", 40),
            c.NdJ("click", function () {
              const n = c.CHM(t).$implicit;
              return c.oxw().showDetails(n);
            }),
            c._uU(42),
            c.ALo(43, "translate"),
            c.qZA(),
            c.qZA());
        }
        if (2 & t) {
          const t = n.$implicit,
            e = n.index,
            r = c.oxw();
          (c.xp6(4),
            c.Q6J("src", t.brand_logo),
            c.xp6(3),
            c.Oqu(t.brand_name),
            c.xp6(1),
            c.Q6J("ngIf", t.countryName),
            c.xp6(2),
            c.Oqu(t.display_value),
            c.xp6(1),
            c.Q6J("ngIf", t.display_text),
            c.xp6(3),
            c.Q6J("ngIf", null != t.final_price || t.display_price),
            c.xp6(1),
            c.Q6J(
              "ngIf",
              0 === e &&
                (null == r.giftCardsInCart[0] ||
                null == r.giftCardsInCart[0].requiredFields
                  ? null
                  : r.giftCardsInCart[0].requiredFields.length) > 0,
            ),
            c.xp6(1),
            c.Q6J("ngIf", r.getDeliveryInfo(t)),
            c.xp6(3),
            c.Oqu(c.lcZ(20, 14, "gift_card_summary_page.redeem_instructions")),
            c.xp6(2),
            c.Q6J("innerHTML", r.getRedemptionInstructions(t), c.oJD),
            c.xp6(6),
            c.Oqu(c.lcZ(28, 16, "gift_card_summary_page.trust_instant")),
            c.xp6(6),
            c.Oqu(c.lcZ(34, 18, "gift_card_summary_page.trust_secure")),
            c.xp6(6),
            c.Oqu(c.lcZ(40, 20, "gift_card_summary_page.trust_certified")),
            c.xp6(3),
            c.hij(
              " ",
              c.lcZ(43, 22, "gift_card_summary_page.brand_terms"),
              " ",
            ));
        }
      }
      const Z = function (t) {
          return { "header-bg": t };
        },
        q = [
          {
            path: "",
            component: (() => {
              class t {
                constructor(t, n, e, r, o, a, s, c, d, l) {
                  ((this.alertCtrl = t),
                    (this.modalCtrl = n),
                    (this.navCtrl = e),
                    (this.platform = r),
                    (this._analyticsService = o),
                    (this._translate = a),
                    (this._utilsService = s),
                    (this._userService = c),
                    (this._giftCardService = d),
                    (this.cdr = l),
                    (this.onBackButtonEvent = null),
                    (this.scrollHeader = !1),
                    (this.giftCardsInCart = []),
                    (this.dynamicForm = new i.cw({})),
                    (this.highlightRequired = !1),
                    (this.highlightTimer = null),
                    (this.payCurrency = "USD"),
                    (this.paySymbol = "$"),
                    (this.isOrderConfirmed = !0),
                    (this.userFirstName = ""),
                    (this.userLastName = ""),
                    (this.isExpanded = !1));
                }
                ionViewWillEnter() {
                  (this._userService.getUserProfileData().subscribe(
                    (t) => {
                      (this.captureUserName(t && t.data),
                        this.loadGiftCardsInCart());
                    },
                    () => {
                      this.loadGiftCardsInCart();
                    },
                  ),
                    this.loadPayCurrency(),
                    this.platform.ready().then(() => {
                      this.onBackButtonEvent =
                        this.platform.backButton.subscribeWithPriority(
                          1,
                          (t) => {
                            this.returnToGiftCards();
                          },
                        );
                    }));
                }
                captureUserName(t) {
                  if (!t) return;
                  const n = (t.first_name || "").toString().trim(),
                    e = (t.last_name || "").toString().trim();
                  if (n || e)
                    return (
                      (this.userFirstName = n),
                      void (this.userLastName = e)
                    );
                  const r = (t.name || t.full_name || "").toString().trim();
                  if (!r) return;
                  const i = r.split(/\s+/);
                  ((this.userFirstName = i.shift() || ""),
                    (this.userLastName = i.join(" ")));
                }
                loadPayCurrency() {
                  const t = this._utilsService.config;
                  if (t && t.currency)
                    return (
                      (this.payCurrency = t.currency),
                      (this.paySymbol = t.currency_symbol || "$"),
                      void this.cdr.markForCheck()
                    );
                  this._utilsService.getConfig().subscribe((t) => {
                    t &&
                      ((this.payCurrency = t.currency || "USD"),
                      (this.paySymbol = t.currency_symbol || "$"),
                      this.cdr.markForCheck());
                  });
                }
                ionViewDidEnter() {
                  (this._analyticsService.setFirebaseScreenName(
                    "eGift_summary",
                    "GiftCardPage_Summary",
                  ),
                    this._analyticsService.logFirebaseEvent(
                      this._analyticsService.CUSTOM_EVENTS
                        .RR_PAGE_VIEW_EGIFT_SUMMARY,
                    ));
                }
                ngOnDestroy() {
                  (this.onBackButtonEvent.unsubscribe(),
                    this.highlightTimer && clearTimeout(this.highlightTimer));
                }
                flashRequiredSection() {
                  var t;
                  const n =
                    null === (t = this.requiredFormSection) || void 0 === t
                      ? void 0
                      : t.nativeElement;
                  if (n) {
                    try {
                      n.scrollIntoView({ behavior: "smooth", block: "center" });
                    } catch (e) {}
                    ((this.highlightRequired = !1),
                      this.cdr.markForCheck(),
                      this.highlightTimer && clearTimeout(this.highlightTimer),
                      requestAnimationFrame(() => {
                        ((this.highlightRequired = !0),
                          this.cdr.markForCheck(),
                          (this.highlightTimer = setTimeout(() => {
                            ((this.highlightRequired = !1),
                              this.cdr.markForCheck());
                          }, 1800)));
                      }));
                  }
                }
                loadGiftCardsInCart() {
                  this._giftCardService.getGiftCardsInCart().then((t) => {
                    if (
                      ((this.giftCardsInCart = t),
                      t.length > 0 && t[0].requiredFields)
                    ) {
                      const n = {};
                      (t[0].requiredFields.forEach((e, r) => {
                        const o = e.requiredField || e.label || `field_${r}`,
                          a = t[0].requiredFields.find(
                            (t) => t.requiredField === e.requiredField,
                          );
                        let s = a && a.value ? a.value : "";
                        if (!s) {
                          const t = (o || "").toLowerCase();
                          "recipient.firstname" === t && this.userFirstName
                            ? (s = this.userFirstName)
                            : "recipient.lastname" === t &&
                              this.userLastName &&
                              (s = this.userLastName);
                        }
                        n[o] = new i.NI(s, i.kI.required);
                      }),
                        (this.dynamicForm = new i.cw(n)));
                    }
                    this.cdr.markForCheck();
                  });
                }
                removeGiftCard(t, n) {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    n
                      ? this._giftCardService.removeGiftCardFromCart(t)
                      : yield (yield this.alertCtrl.create({
                          cssClass: "custom-alert",
                          header: this._translate.instant(
                            "gift_card_summary_page.remove_topup_header",
                          ),
                          buttons: [
                            {
                              text: this._translate.instant(
                                "gift_card_summary_page.remove_topup_btn_1",
                              ),
                              cssClass: "custom-alert-cancel-btn",
                              handler: () => {},
                            },
                            {
                              text: this._translate.instant(
                                "gift_card_summary_page.remove_topup_btn_2",
                              ),
                              cssClass: "custom-alert-accept-btn",
                              handler: () =>
                                (0, s.mG)(this, void 0, void 0, function* () {
                                  (yield this._giftCardService.removeGiftCardFromCart(
                                    t,
                                  ),
                                    (yield this._giftCardService.isCartEmpty()) &&
                                      setTimeout(() =>
                                        (0, s.mG)(
                                          this,
                                          void 0,
                                          void 0,
                                          function* () {
                                            this.returnToGiftCards();
                                          },
                                        ),
                                      ));
                                }),
                            },
                          ],
                        })).present();
                  });
                }
                onScroll(t) {
                  ((this.scrollHeader = t.detail.scrollTop >= l.V),
                    this.cdr.markForCheck());
                }
                scrollToBottom() {
                  setTimeout(
                    () =>
                      (0, s.mG)(this, void 0, void 0, function* () {
                        this.content.scrollToBottom &&
                          (yield this.content.scrollToBottom(400));
                      }),
                    600,
                  );
                }
                returnToGiftCards() {
                  const t = this.giftCardsInCart && this.giftCardsInCart[0],
                    n = t && t.region_code,
                    e = t && t.provider_code,
                    r = t && t.vendor;
                  this.navCtrl.navigateBack(
                    n && e && r ? `/gift-card/${n}/${e}/${r}` : "/gift-card",
                  );
                }
                goToPayment() {
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    if (this.dynamicForm && this.dynamicForm.invalid) {
                      const t = yield this.alertCtrl.create({
                        cssClass: "custom-alert",
                        header: this._translate.instant(
                          "gift_card_summary_page.form_validation_error_header",
                        ),
                        message: this._translate.instant(
                          "gift_card_summary_page.form_validation_error_message",
                        ),
                        buttons: [
                          {
                            text: this._translate.instant(
                              "gift_card_summary_page.close",
                            ),
                            cssClass: "custom-alert-cancel-btn",
                            handler: () => {},
                          },
                        ],
                      });
                      return (
                        yield t.present(),
                        yield t.onDidDismiss(),
                        void this.flashRequiredSection()
                      );
                    }
                    const t = Object.keys(this.dynamicForm.value).map((t) => ({
                      field: t,
                      value: this.dynamicForm.value[t],
                    }));
                    (this._giftCardService.updateGiftCardFieldsInCart(0, t),
                      this.navCtrl.navigateForward("/gift-card-payment", {
                        queryParams: {},
                      }));
                  });
                }
                goToSupportChat() {
                  this._utilsService.openSupportChat();
                }
                getRedemptionInstructions(t) {
                  var n, e;
                  const r =
                    (null ===
                      (e =
                        null ===
                          (n =
                            null == t ? void 0 : t.redemption_instructions) ||
                        void 0 === n
                          ? void 0
                          : n[0]) || void 0 === e
                      ? void 0
                      : e.redemptionInstructions) || "";
                  return this.isExpanded || r.length <= 100
                    ? r +
                        '<span class="toggle">... ' +
                        this._translate.instant(
                          "gift_card_summary_page.view_less",
                        ) +
                        "</span>"
                    : this.truncateHtml(r, 100) +
                        '<span class="toggle">... ' +
                        this._translate.instant(
                          "gift_card_summary_page.view_more",
                        ) +
                        "</span>";
                }
                truncateHtml(t, n) {
                  const e = document.createElement("div");
                  e.innerHTML = t;
                  let r = "",
                    i = 0;
                  const o = (t) => {
                    if (!(i >= n))
                      if (t.nodeType === Node.TEXT_NODE) {
                        const e = t.nodeValue || "",
                          o = n - i;
                        e.length <= o
                          ? ((r += e), (i += e.length))
                          : ((r += e.slice(0, o)), (i = n));
                      } else if (t.nodeType === Node.ELEMENT_NODE) {
                        const n = t.nodeName.toLowerCase();
                        ((r += `<${n}${this.getAttributes(t)}>`),
                          t.childNodes.forEach(o),
                          (r += `</${n}>`));
                      }
                  };
                  return (o(e), r.trim());
                }
                getAttributes(t) {
                  return Array.from(t.attributes)
                    .filter((t) => "aria-label" !== t.name)
                    .map((t) => ` ${t.name}="${t.value}"`)
                    .join("");
                }
                toggleInstructions() {
                  this.isExpanded = !this.isExpanded;
                }
                trackByIndex(t) {
                  return t;
                }
                getFieldLabel(t) {
                  const n = (
                      ((null == t ? void 0 : t.requiredField) || "") + ""
                    ).toLowerCase(),
                    e = {
                      "recipient.firstname":
                        "gift_card_summary_page.field_recipient_first_name",
                      "recipient.lastname":
                        "gift_card_summary_page.field_recipient_last_name",
                      "recipient.email":
                        "gift_card_summary_page.field_recipient_email",
                      "recipient.msisdn":
                        "gift_card_summary_page.field_recipient_phone",
                      "recipient.phone":
                        "gift_card_summary_page.field_recipient_phone",
                    };
                  return e[n]
                    ? this._translate.instant(e[n])
                    : (null == t ? void 0 : t.label) ||
                        (null == t ? void 0 : t.name) ||
                        (null == t ? void 0 : t.requiredField) ||
                        "";
                }
                showDetails(t) {
                  var n;
                  return (0, s.mG)(this, void 0, void 0, function* () {
                    const e =
                        (null ===
                          (n =
                            null == t ? void 0 : t.redemption_instructions) ||
                        void 0 === n
                          ? void 0
                          : n[0]) || {},
                      r = (null == t ? void 0 : t.brand_description) || "",
                      i = e.redemptionInstructions || "",
                      o = e.terms || "";
                    (r || i || o) &&
                      (yield (yield this.modalCtrl.create({
                        component: d.k,
                        cssClass:
                          "gift-card-info-modal custom-transparent-modal",
                        componentProps: {
                          title: this._translate.instant(
                            "gift_card_item_page.how_it_works",
                          ),
                          brandName: (null == t ? void 0 : t.brand_name) || "",
                          brandLogo: (null == t ? void 0 : t.brand_logo) || "",
                          description: r,
                          instructions: i,
                          terms: o,
                        },
                      })).present());
                  });
                }
                formatPayAmount(t) {
                  if (!t) return "";
                  if (null != t.final_price) {
                    const n = Number(t.final_price).toFixed(2);
                    return `${this.paySymbol}${n} ${this.payCurrency}`.trim();
                  }
                  return t.display_price
                    ? `${t.display_price} ${this.payCurrency}`.trim()
                    : "";
                }
                getDeliveryInfo(t) {
                  const n = t && t.delivery_info;
                  return n && n.title && n.description
                    ? {
                        icon: n.icon || "hourglass-outline",
                        title: n.title,
                        description: n.description,
                      }
                    : null;
                }
              }
              return (
                (t.ɵfac = function (n) {
                  return new (n || t)(
                    c.Y36(o.Br),
                    c.Y36(o.IN),
                    c.Y36(o.SH),
                    c.Y36(o.t4),
                    c.Y36(g.y),
                    c.Y36(p.sK),
                    c.Y36(u.F),
                    c.Y36(f.K),
                    c.Y36(h.M),
                    c.Y36(c.sBO),
                  );
                }),
                (t.ɵcmp = c.Xpm({
                  type: t,
                  selectors: [["app-gift-card-summary"]],
                  viewQuery: function (t, n) {
                    if ((1 & t && (c.Gf(o.W2, 5), c.Gf(m, 5, c.SBq)), 2 & t)) {
                      let t;
                      (c.iGM((t = c.CRH())) && (n.content = t.first),
                        c.iGM((t = c.CRH())) &&
                          (n.requiredFormSection = t.first));
                    }
                  },
                  decls: 25,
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
                    [2, "padding", "0px"],
                    ["slot", "end"],
                    [1, "cart-button"],
                    [3, "src"],
                    ["slot", "end", 1, "cart-badge"],
                    [
                      "fullscreen",
                      "true",
                      1,
                      "ion-padding",
                      3,
                      "scrollEvents",
                      "ionScroll",
                    ],
                    [
                      "class",
                      "rr-fade-in",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [1, "ion-no-border"],
                    [1, "actions-container"],
                    [
                      1,
                      "custom-btn",
                      "custom-blue-btn",
                      3,
                      "disabled",
                      "click",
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
                    [1, "rr-fade-in"],
                    [1, "hero-card"],
                    [1, "hero-content"],
                    [1, "brand-logo-wrap"],
                    [1, "brand-info"],
                    [1, "brand-name"],
                    ["class", "country-name", 4, "ngIf"],
                    [1, "display-value"],
                    ["class", "display-text", 3, "innerHTML", 4, "ngIf"],
                    ["fill", "clear", 1, "delete-icon", 3, "click"],
                    ["name", "trash-outline"],
                    ["class", "hero-pay-wrap", 4, "ngIf"],
                    [4, "ngIf"],
                    ["class", "delivery-card", 4, "ngIf"],
                    [1, "instructions-card"],
                    [1, "section-label"],
                    [1, "instructions-body", 3, "innerHTML", "click"],
                    [1, "trust-row"],
                    [1, "trust-item"],
                    [1, "trust-icon"],
                    ["name", "flash-outline"],
                    ["name", "shield-checkmark-outline"],
                    ["name", "ribbon-outline"],
                    ["type", "button", 1, "brand-terms-link", 3, "click"],
                    [1, "country-name"],
                    [1, "display-text", 3, "innerHTML"],
                    [1, "hero-pay-wrap"],
                    ["class", "hero-pay-before-row", 4, "ngIf"],
                    [1, "hero-pay-row"],
                    [1, "hero-pay-label"],
                    [1, "hero-pay-amounts"],
                    [
                      "color",
                      "warning",
                      "class",
                      "hero-pay-badge",
                      3,
                      "innerHTML",
                      4,
                      "ngIf",
                    ],
                    [1, "hero-pay-amount"],
                    [1, "hero-pay-before-row"],
                    [1, "hero-pay-before", 3, "innerHTML"],
                    ["color", "warning", 1, "hero-pay-badge", 3, "innerHTML"],
                    [1, "required-section"],
                    ["requiredFormSection", ""],
                    [1, "section-label", "section-label--required"],
                    [1, "required-mark"],
                    [1, "required-form", "fade-in-elements", 3, "formGroup"],
                    [
                      "class",
                      "required-field",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [1, "required-field"],
                    [1, "required-label"],
                    [1, "required-input"],
                    [3, "formControlName", "type"],
                    [1, "delivery-card"],
                    [1, "delivery-header"],
                    [3, "name"],
                    [1, "delivery-title"],
                    [1, "delivery-desc"],
                  ],
                  template: function (t, n) {
                    (1 & t &&
                      (c.TgZ(0, "ion-header", 0),
                      c.TgZ(1, "ion-toolbar"),
                      c.TgZ(2, "ion-buttons", 1),
                      c.TgZ(3, "ion-button", 2),
                      c.NdJ("click", function () {
                        return n.returnToGiftCards();
                      }),
                      c._UZ(4, "ion-icon", 3),
                      c.qZA(),
                      c.qZA(),
                      c.TgZ(5, "ion-title", 4),
                      c.TgZ(6, "span"),
                      c._uU(7),
                      c.ALo(8, "translate"),
                      c.qZA(),
                      c.qZA(),
                      c.TgZ(9, "ion-buttons", 5),
                      c.TgZ(10, "ion-button", 6),
                      c.TgZ(11, "div"),
                      c._UZ(12, "ion-icon", 7),
                      c.TgZ(13, "ion-badge", 8),
                      c._uU(14),
                      c.qZA(),
                      c.qZA(),
                      c.qZA(),
                      c.qZA(),
                      c.qZA(),
                      c.qZA(),
                      c.TgZ(15, "ion-content", 9),
                      c.NdJ("ionScroll", function (t) {
                        return n.onScroll(t);
                      }),
                      c.YNc(16, P, 44, 24, "div", 10),
                      c.qZA(),
                      c.TgZ(17, "ion-footer", 11),
                      c.TgZ(18, "div", 12),
                      c.TgZ(19, "ion-button", 13),
                      c.NdJ("click", function () {
                        return n.goToPayment();
                      }),
                      c._uU(20),
                      c.ALo(21, "translate"),
                      c.qZA(),
                      c.qZA(),
                      c.qZA(),
                      c.TgZ(22, "ion-fab", 14),
                      c.TgZ(23, "ion-fab-button", 15),
                      c.NdJ("click", function () {
                        return n.goToSupportChat();
                      }),
                      c._UZ(24, "img", 16),
                      c.qZA(),
                      c.qZA()),
                      2 & t &&
                        (c.Q6J("ngClass", c.VKq(13, Z, n.scrollHeader)),
                        c.xp6(7),
                        c.Oqu(
                          c.lcZ(8, 9, "gift_card_summary_page.order_resume"),
                        ),
                        c.xp6(5),
                        c.Q6J(
                          "src",
                          n.giftCardsInCart.length
                            ? "assets/imgs/cart_added.svg"
                            : "assets/imgs/cart.svg",
                        ),
                        c.xp6(2),
                        c.Oqu(n.giftCardsInCart.length),
                        c.xp6(1),
                        c.Q6J("scrollEvents", !0),
                        c.xp6(1),
                        c.Q6J("ngForOf", n.giftCardsInCart)(
                          "ngForTrackBy",
                          n.trackByIndex,
                        ),
                        c.xp6(3),
                        c.Q6J("disabled", !n.isOrderConfirmed),
                        c.xp6(1),
                        c.hij(
                          " ",
                          c.lcZ(21, 11, "gift_card_summary_page.go_to_pay"),
                          " ",
                        )));
                  },
                  directives: [
                    o.Gu,
                    r.mk,
                    o.sr,
                    o.Sm,
                    o.YG,
                    o.gu,
                    o.wd,
                    o.yp,
                    o.W2,
                    r.sg,
                    o.fr,
                    o.IJ,
                    o.W4,
                    o.Xz,
                    r.O5,
                    i._Y,
                    i.JL,
                    i.sg,
                    o.pK,
                    o.j9,
                    i.JJ,
                    i.u,
                  ],
                  pipes: [p.X$],
                  styles: [
                    '@charset "UTF-8";.section-label[_ngcontent-%COMP%]{font-size:11px;font-weight:700;color:var(--ion-color-darkgray-alt);text-transform:uppercase;letter-spacing:.8px;margin:20px 4px 10px}.hero-card[_ngcontent-%COMP%]{background:#ffffff;border-radius:16px;border:1px solid #E9ECF4;box-shadow:0 1px 6px #0000000d;padding:16px;margin-bottom:15px}.hero-card[_ngcontent-%COMP%]   .hero-content[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:14px;gap:14px}.hero-card[_ngcontent-%COMP%]   .hero-content[_ngcontent-%COMP%]   .brand-logo-wrap[_ngcontent-%COMP%]{flex:0 0 64px;width:64px;height:64px;border-radius:12px;border:1px solid #E9ECF4;display:flex;align-items:center;justify-content:center;overflow:hidden}.hero-card[_ngcontent-%COMP%]   .hero-content[_ngcontent-%COMP%]   .brand-logo-wrap[_ngcontent-%COMP%]   ion-img[_ngcontent-%COMP%]{width:100%;height:100%;-o-object-fit:contain;object-fit:contain}.hero-card[_ngcontent-%COMP%]   .hero-content[_ngcontent-%COMP%]   .brand-info[_ngcontent-%COMP%]{flex:1;display:flex;flex-direction:column;grid-gap:2px;gap:2px;min-width:0}.hero-card[_ngcontent-%COMP%]   .hero-content[_ngcontent-%COMP%]   .brand-info[_ngcontent-%COMP%]   .brand-name[_ngcontent-%COMP%]{font-size:16px;font-weight:700;color:#1d1f28;white-space:nowrap;overflow:hidden;text-overflow:ellipsis}.hero-card[_ngcontent-%COMP%]   .hero-content[_ngcontent-%COMP%]   .brand-info[_ngcontent-%COMP%]   .display-value[_ngcontent-%COMP%]{font-size:14px;font-weight:700;color:var(--ion-color-primary)}.hero-card[_ngcontent-%COMP%]   .hero-content[_ngcontent-%COMP%]   .brand-info[_ngcontent-%COMP%]   .display-text[_ngcontent-%COMP%]{font-size:12px;color:#1d1f28;line-height:1.35}.hero-card[_ngcontent-%COMP%]   .hero-content[_ngcontent-%COMP%]   .brand-info[_ngcontent-%COMP%]   .country-name[_ngcontent-%COMP%]{font-size:12px;color:var(--ion-color-gray-alt)}.hero-card[_ngcontent-%COMP%]   .hero-content[_ngcontent-%COMP%]   .delete-icon[_ngcontent-%COMP%]{--padding-start: 6px;--padding-end: 6px;--color: var(--ion-color-gray-alt);--background: transparent;--background-hover: rgba(235, 68, 90, .08);--background-activated: rgba(235, 68, 90, .12);--box-shadow: none;margin:0;height:32px;min-height:32px}.hero-card[_ngcontent-%COMP%]   .hero-content[_ngcontent-%COMP%]   .delete-icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px}.hero-card[_ngcontent-%COMP%]   .hero-content[_ngcontent-%COMP%]   .delete-icon[_ngcontent-%COMP%]:hover{--color: var(--ion-color-danger)}.hero-card[_ngcontent-%COMP%]   .hero-pay-wrap[_ngcontent-%COMP%]{margin-top:12px;padding-top:12px;border-top:1px dashed #E9ECF4}.hero-card[_ngcontent-%COMP%]   .hero-pay-before-row[_ngcontent-%COMP%]{display:flex;justify-content:flex-end;margin-bottom:2px}.hero-card[_ngcontent-%COMP%]   .hero-pay-before-row[_ngcontent-%COMP%]   .hero-pay-before[_ngcontent-%COMP%]{font-size:13px;color:var(--ion-color-gray-alt);text-decoration:line-through}.hero-card[_ngcontent-%COMP%]   .hero-pay-row[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;grid-gap:8px;gap:8px}.hero-card[_ngcontent-%COMP%]   .hero-pay-row[_ngcontent-%COMP%]   .hero-pay-label[_ngcontent-%COMP%]{font-size:12px;font-weight:600;color:#6a7386;text-transform:uppercase;letter-spacing:.3px}.hero-card[_ngcontent-%COMP%]   .hero-pay-row[_ngcontent-%COMP%]   .hero-pay-amounts[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:8px;gap:8px}.hero-card[_ngcontent-%COMP%]   .hero-pay-row[_ngcontent-%COMP%]   .hero-pay-badge[_ngcontent-%COMP%]{font-size:10px;font-weight:700;padding:3px 7px;border-radius:999px}.hero-card[_ngcontent-%COMP%]   .hero-pay-row[_ngcontent-%COMP%]   .hero-pay-amount[_ngcontent-%COMP%]{font-size:16px;font-weight:800;color:#1d1f28}.delivery-card[_ngcontent-%COMP%]{background:#F1F2FF;border:0;border-radius:14px;padding:14px 16px;box-shadow:none;margin-top:12px}.delivery-card[_ngcontent-%COMP%]   .section-label[_ngcontent-%COMP%]{margin:0 0 10px}.delivery-card[_ngcontent-%COMP%]   .delivery-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;margin-bottom:6px}.delivery-card[_ngcontent-%COMP%]   .delivery-header[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:var(--ion-color-primary);flex-shrink:0}.delivery-card[_ngcontent-%COMP%]   .delivery-header[_ngcontent-%COMP%]   .delivery-title[_ngcontent-%COMP%]{font-size:16px;font-weight:700;color:#1d1f28}.delivery-card[_ngcontent-%COMP%]   .delivery-desc[_ngcontent-%COMP%]{font-size:13px;color:var(--ion-color-darkgray-alt);line-height:1.55;margin:0;padding-left:30px}.instructions-card[_ngcontent-%COMP%]{background:#ffffff;border:1px solid #E9ECF4;border-radius:14px;padding:14px 16px;box-shadow:none;margin-top:12px}.instructions-card[_ngcontent-%COMP%]   .section-label[_ngcontent-%COMP%]{margin:0 0 10px}.instructions-card[_ngcontent-%COMP%]   .instructions-body[_ngcontent-%COMP%]{font-size:14px;color:#1d1f28;line-height:1.6;margin:0}.instructions-card[_ngcontent-%COMP%]   .instructions-body[_ngcontent-%COMP%]     ol, .instructions-card[_ngcontent-%COMP%]   .instructions-body[_ngcontent-%COMP%]     ul{padding-left:20px;margin:0}.instructions-card[_ngcontent-%COMP%]   .instructions-body[_ngcontent-%COMP%]     li{margin-bottom:6px}.instructions-card[_ngcontent-%COMP%]   .instructions-body[_ngcontent-%COMP%]     .toggle{color:var(--ion-color-primary);font-weight:600;cursor:pointer}.trust-row[_ngcontent-%COMP%]{display:flex;justify-content:space-around;align-items:flex-start;grid-gap:8px;gap:8px;margin:24px 0 8px;padding:4px 8px}.trust-row[_ngcontent-%COMP%]   .trust-item[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:center;grid-gap:8px;gap:8px;flex:1;text-align:center}.trust-row[_ngcontent-%COMP%]   .trust-item[_ngcontent-%COMP%]   .trust-icon[_ngcontent-%COMP%]{width:44px;height:44px;border-radius:50%;background:rgba(var(--ion-color-primary-rgb),.08);display:flex;align-items:center;justify-content:center}.trust-row[_ngcontent-%COMP%]   .trust-item[_ngcontent-%COMP%]   .trust-icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:22px;color:var(--ion-color-primary)}.trust-row[_ngcontent-%COMP%]   .trust-item[_ngcontent-%COMP%]   span[_ngcontent-%COMP%]{font-size:11px;font-weight:600;color:#1d1f28;line-height:1.3;max-width:90px}.brand-store-row[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:12px;gap:12px;width:100%;background:#ffffff;border:1px solid #E9ECF4;border-radius:14px;box-shadow:0 1px 6px #0000000a;padding:12px 14px;cursor:pointer;text-align:left}.brand-store-row[_ngcontent-%COMP%]:active{transform:scale(.99);background:#FAFBFF}.brand-store-row[_ngcontent-%COMP%]   .brand-logo-mini[_ngcontent-%COMP%]{flex:0 0 44px;width:44px;height:44px;border-radius:10px;background:#F8F9FC;border:1px solid #E9ECF4;display:flex;align-items:center;justify-content:center;padding:4px;box-sizing:border-box}.brand-store-row[_ngcontent-%COMP%]   .brand-logo-mini[_ngcontent-%COMP%]   ion-img[_ngcontent-%COMP%]{width:100%;height:100%;-o-object-fit:contain;object-fit:contain}.brand-store-row[_ngcontent-%COMP%]   .brand-store-name[_ngcontent-%COMP%]{flex:1;font-size:15px;font-weight:600;color:#1d1f28}.brand-store-row[_ngcontent-%COMP%]   .chevron[_ngcontent-%COMP%]{font-size:18px;color:var(--ion-color-gray-alt)}.brand-terms-link[_ngcontent-%COMP%]{display:block;width:100%;background:transparent;border:none;padding:16px 0;margin:0 auto;font-size:14px;font-weight:600;color:var(--ion-color-primary);text-align:center;cursor:pointer}.section-label--required[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:4px;gap:4px}.section-label--required[_ngcontent-%COMP%]   .required-mark[_ngcontent-%COMP%]{color:var(--ion-color-danger);font-weight:800}.required-section[_ngcontent-%COMP%]{position:relative;background:#ffffff;border:1px solid #E9ECF4;border-radius:14px;box-shadow:0 4px 14px #0000000f;padding:14px 16px;margin-bottom:12px;transition:box-shadow .25s ease}.required-section[_ngcontent-%COMP%]   .section-label--required[_ngcontent-%COMP%]{margin:0 0 10px}.required-section.flash[_ngcontent-%COMP%]{animation:requiredFlash 1.8s ease-out}.required-section.flash[_ngcontent-%COMP%]   .required-input[_ngcontent-%COMP%]{animation:requiredInputShake .45s ease-in-out;border-color:var(--ion-color-danger);box-shadow:0 0 0 2px rgba(var(--ion-color-danger-rgb),.18)}.required-section.flash[_ngcontent-%COMP%]   .section-label--required[_ngcontent-%COMP%]{color:var(--ion-color-danger)}@keyframes requiredFlash{0%{box-shadow:0 0 0 0 rgba(var(--ion-color-danger-rgb),0)}15%{box-shadow:0 0 0 6px rgba(var(--ion-color-danger-rgb),.28)}45%{box-shadow:0 0 0 4px rgba(var(--ion-color-danger-rgb),.18)}to{box-shadow:0 0 0 0 rgba(var(--ion-color-danger-rgb),0)}}@keyframes requiredInputShake{0%,to{transform:translate(0)}20%{transform:translate(-5px)}40%{transform:translate(5px)}60%{transform:translate(-3px)}80%{transform:translate(3px)}}.required-form[_ngcontent-%COMP%]{display:grid;grid-gap:8px;gap:8px;margin-bottom:4px}.required-field[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:4px;gap:4px}.required-label[_ngcontent-%COMP%]{font-size:12px;font-weight:600;color:#6a7386;letter-spacing:.2px;margin-left:4px}.required-input[_ngcontent-%COMP%]{background:#ffffff;border:1px solid #E9ECF4;border-radius:12px;box-shadow:0 1px 4px #0000000a;padding:0 12px;height:42px;display:flex;align-items:center}.required-input[_ngcontent-%COMP%]   ion-input[_ngcontent-%COMP%]{--background: transparent;--padding-start: 0;--padding-end: 0;--color: var(--ion-color-dark);font-size:14px;min-height:38px;height:38px}.gift-required-field[_ngcontent-%COMP%]{margin-bottom:10px}ion-content[_ngcontent-%COMP%]::part(scroll){padding-bottom:100px}.actions-container[_ngcontent-%COMP%]{display:flex;flex-direction:column;width:100%;align-items:center;justify-content:center;grid-gap:8px;gap:8px}',
                  ],
                  changeDetection: 0,
                })),
                t
              );
            })(),
          },
        ];
      let w = (() => {
          class t {}
          return (
            (t.ɵfac = function (n) {
              return new (n || t)();
            }),
            (t.ɵmod = c.oAB({ type: t })),
            (t.ɵinj = c.cJS({ imports: [[a.Bz.forChild(q)], a.Bz] })),
            t
          );
        })(),
        T = (() => {
          class t {}
          return (
            (t.ɵfac = function (n) {
              return new (n || t)();
            }),
            (t.ɵmod = c.oAB({ type: t })),
            (t.ɵinj = c.cJS({ imports: [[r.ez, i.u5, o.Pc, w, p.aw, i.UX]] })),
            t
          );
        })();
    },
  },
]);
