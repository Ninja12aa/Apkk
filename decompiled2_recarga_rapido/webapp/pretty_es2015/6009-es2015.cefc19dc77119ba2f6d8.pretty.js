"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [6009],
  {
    6009: function (t, n, e) {
      (e.r(n),
        e.d(n, {
          EsimPlansPageModule: function () {
            return lt;
          },
        }));
      var i = e(38583),
        o = e(3679),
        a = e(94490),
        r = e(34481),
        l = e(97582),
        s = e(17238),
        c = e(79765),
        g = e(46782),
        d = e(85650),
        p = e(96537),
        f = e(66071),
        m = e(88720),
        u = e(5469),
        _ = e(88270),
        h = e(48129),
        x = e(14077);
      function C(t, n) {
        if (
          (1 & t &&
            (m.TgZ(0, "div", 25),
            m.TgZ(1, "span", 26),
            m._uU(2),
            m.ALo(3, "translate"),
            m.qZA(),
            m._UZ(4, "div", 27),
            m.qZA()),
          2 & t)
        ) {
          const t = m.oxw().ngIf;
          (m.xp6(2),
            m.Oqu(m.lcZ(3, 2, "esim_plans_page.was")),
            m.xp6(2),
            m.Q6J(
              "innerHTML",
              null == t.price ? null : t.price.display_price_before_discount,
              m.oJD,
            ));
        }
      }
      function O(t, n) {
        if (
          (1 & t &&
            (m.TgZ(0, "div", 14),
            m.TgZ(1, "div", 15),
            m.TgZ(2, "span", 16),
            m._uU(3, "Plan"),
            m.qZA(),
            m.TgZ(4, "h3", 17),
            m.TgZ(5, "span", 18),
            m._uU(6),
            m.qZA(),
            m.TgZ(7, "span", 19),
            m._uU(8, "/"),
            m.qZA(),
            m.TgZ(9, "span", 20),
            m._uU(10),
            m.qZA(),
            m.qZA(),
            m.qZA(),
            m.TgZ(11, "div", 21),
            m.YNc(12, C, 5, 4, "div", 22),
            m.TgZ(13, "div", 23),
            m._UZ(14, "div", 24),
            m.qZA(),
            m.qZA(),
            m.qZA()),
          2 & t)
        ) {
          const t = n.ngIf,
            e = m.oxw();
          (m.xp6(6),
            m.Oqu(e.leftLabel),
            m.xp6(4),
            m.Oqu(e.rightLabel),
            m.xp6(2),
            m.Q6J(
              "ngIf",
              null == t.price ? null : t.price.display_price_before_discount,
            ),
            m.xp6(2),
            m.Q6J(
              "innerHTML",
              null == t.price ? null : t.price.display_price,
              m.oJD,
            ));
        }
      }
      function M(t, n) {
        1 & t && m._UZ(0, "ion-icon", 43);
      }
      function P(t, n) {
        if (1 & t) {
          const t = m.EpF();
          (m.TgZ(0, "div", 35),
            m.NdJ("click", function () {
              m.CHM(t);
              const n = m.oxw(2).ngIf;
              return m.oxw().onCoverageClick(n);
            }),
            m.TgZ(1, "div", 36),
            m._UZ(2, "ion-icon", 37),
            m.qZA(),
            m.TgZ(3, "div", 38),
            m.TgZ(4, "div", 39),
            m._uU(5),
            m.qZA(),
            m.TgZ(6, "div", 40),
            m.TgZ(7, "span", 41),
            m._uU(8),
            m.qZA(),
            m.YNc(9, M, 1, 0, "ion-icon", 42),
            m.qZA(),
            m.qZA(),
            m.qZA());
        }
        if (2 & t) {
          const t = m.oxw().$implicit,
            n = m.oxw().ngIf,
            e = m.oxw();
          (m.ekj("clickable", e.isRegionalOffer(n)),
            m.xp6(2),
            m.Q6J("name", t.icon),
            m.xp6(3),
            m.Oqu(t.label),
            m.xp6(3),
            m.Oqu(e.getCoverageDisplay(n)),
            m.xp6(1),
            m.Q6J("ngIf", e.isRegionalOffer(n)));
        }
      }
      function v(t, n) {
        if ((1 & t && m._UZ(0, "app-esim-info-row", 44), 2 & t)) {
          const t = m.oxw().$implicit;
          m.Q6J("iconName", t.icon)("label", t.label)("value", t.text)(
            "subtext",
            t.subtext ? "(" + t.subtext + ")" : null,
          );
        }
      }
      function b(t, n) {
        if (
          (1 & t &&
            (m.ynx(0),
            m.YNc(1, P, 10, 6, "div", 33),
            m.YNc(2, v, 1, 4, "app-esim-info-row", 34),
            m.BQk()),
          2 & t)
        ) {
          const t = n.$implicit,
            e = m.oxw(2);
          (m.xp6(1),
            m.Q6J("ngIf", e.isCoverageFeature(t)),
            m.xp6(1),
            m.Q6J("ngIf", !e.isCoverageFeature(t)));
        }
      }
      function y(t, n) {
        if ((1 & t && m._UZ(0, "app-esim-info-row", 45), 2 & t)) {
          const t = m.oxw(2);
          m.Q6J("label", t.throttleLabel)("value", t.throttleCap)(
            "subtext",
            t.throttleSpeed ? "(" + t.throttleSpeed + ")" : null,
          );
        }
      }
      function w(t, n) {
        if (
          (1 & t &&
            (m.TgZ(0, "div", 28),
            m.TgZ(1, "div", 29),
            m.TgZ(2, "div", 30),
            m.YNc(3, b, 3, 2, "ng-container", 31),
            m.YNc(4, y, 1, 3, "app-esim-info-row", 32),
            m.qZA(),
            m.qZA(),
            m.qZA()),
          2 & t)
        ) {
          const t = n.ngIf,
            e = m.oxw();
          (m.xp6(3),
            m.Q6J("ngForOf", t.features)("ngForTrackBy", e.trackByIndex),
            m.xp6(1),
            m.Q6J("ngIf", e.throttleLabel));
        }
      }
      let A = (() => {
        class t {
          constructor(t, n, e, i, o, a) {
            ((this.modalCtrl = t),
              (this.navCtrl = n),
              (this.translate = e),
              (this.utils = i),
              (this._analyticsService = o),
              (this.cdr = a),
              (this.esimCompatibility = {}),
              (this.throttleLabel = null),
              (this.throttleCap = null),
              (this.throttleSpeed = null),
              (this.leftLabel = ""),
              (this.rightLabel = ""));
          }
          ngOnInit() {
            (this.computeThrottle(), this.computeTitleLabels());
          }
          computeTitleLabels() {
            const t = this.selectedOffer;
            if (!t) return;
            const n = this.formatDaysLabel(t);
            t.unlimited
              ? ((this.leftLabel = n), (this.rightLabel = t.title || ""))
              : ((this.leftLabel = t.title || ""), (this.rightLabel = n));
          }
          formatDaysLabel(t) {
            const n = (null == t ? void 0 : t.duration) || 0;
            return `${n} ${this.translate.instant(1 === n ? "esim_plans_page.day_singular" : "esim_plans_page.days_plural")}`;
          }
          computeThrottle() {
            const t = this.selectedOffer;
            !(null == t ? void 0 : t.fair_use_cap) ||
              !(null == t ? void 0 : t.fair_use_speed) ||
              ((this.throttleLabel = t.fair_use_label || null),
              (this.throttleCap = t.fair_use_cap),
              (this.throttleSpeed = t.fair_use_speed));
          }
          ionViewDidEnter() {
            (this._analyticsService.logFirebaseEvent(
              this._analyticsService.CUSTOM_EVENTS
                .RR_ESIM_PLAN_DETAILS_MODAL_OPEN,
            ),
              this.logViewItemEvent());
          }
          logViewItemEvent() {
            var t, n, e, i;
            const o = this.selectedOffer;
            if (!o) return;
            const a = this.translate.currentLang || "en";
            let r = "";
            r = (null == o ? void 0 : o.country)
              ? this.utils.countryDisplayName(String(o.country), a)
              : `${this.name || "Global"}`;
            const l = Number(
                null !==
                  (e =
                    null !==
                      (n =
                        null === (t = null == o ? void 0 : o.price) ||
                        void 0 === t
                          ? void 0
                          : t.price_after_discount) && void 0 !== n
                      ? n
                      : null == o
                        ? void 0
                        : o.final_price) && void 0 !== e
                  ? e
                  : 0,
              ),
              s = (
                (null === (i = null == o ? void 0 : o.price) || void 0 === i
                  ? void 0
                  : i.currency) || "USD"
              )
                .toString()
                .toUpperCase();
            (this._analyticsService.logFirebaseEvent(
              this._analyticsService.FIREBASE_EVENTS.VIEW_ITEM,
              {
                currency: s,
                value: l,
                items: [
                  {
                    item_id: String((null == o ? void 0 : o.offerId) || ""),
                    item_name: (null == o ? void 0 : o.title) || "",
                    item_category: "eSIM",
                    price: l,
                    quantity: 1,
                    destination: r,
                    data_amount: (null == o ? void 0 : o.unlimited)
                      ? "unlimited"
                      : `${(null == o ? void 0 : o.dataGB) || 0}GB`,
                    duration_days: Number(null == o ? void 0 : o.duration) || 0,
                  },
                ],
              },
            ),
              this._analyticsService.logFacebookEvent(
                this._analyticsService.FACEBOOK_EVENTS.CONTENT_VIEW,
                {
                  _valueToSum: l,
                  fb_content_type: "eSIM",
                  fb_content_id: String((null == o ? void 0 : o.offerId) || ""),
                  fb_currency: s,
                  destination: r,
                  data_amount: (null == o ? void 0 : o.unlimited)
                    ? "unlimited"
                    : `${(null == o ? void 0 : o.dataGB) || 0}GB`,
                  duration_days: Number(null == o ? void 0 : o.duration) || 0,
                },
              ));
          }
          dismiss() {
            this.modalCtrl.dismiss();
          }
          isRegionalOffer(t) {
            const n = String((null == t ? void 0 : t.country) || "")
              .trim()
              .toUpperCase();
            return !n || "GLOBAL" === n;
          }
          isCoverageFeature(t) {
            if (!t) return !1;
            if (
              "coverage" ===
              String((null == t ? void 0 : t.key) || "").toLowerCase()
            )
              return !0;
            const n = String((null == t ? void 0 : t.icon) || "").toLowerCase();
            return (
              n.includes("location") || n.includes("globe") || n.includes("pin")
            );
          }
          getCoverageDisplay(t) {
            const n = this.translate.currentLang || "en";
            if (!this.isRegionalOffer(t))
              return this.utils.countryDisplayName(String(t.country), n);
            const e = this.globalCountriesCount,
              i = this.translate
                .instant("esim_plans_page.countries")
                .toLowerCase();
            return e
              ? `${this.name || "Global"} (${e} ${i})`
              : `${this.name || "Global"}`;
          }
          trackByIndex(t) {
            return t;
          }
          onCoverageClick(t) {
            this.isRegionalOffer(t) &&
              this.modalCtrl.dismiss({ openCountriesModal: !0 });
          }
          goToPayment() {
            var t, n, e, i;
            const o = this.selectedOffer;
            if (!o) return;
            const a = this.translate.currentLang || "en";
            let r = "";
            if (null == o ? void 0 : o.country)
              r = this.utils.countryDisplayName(String(o.country), a);
            else {
              const t = this.globalCountriesCount,
                n = this.translate
                  .instant("esim_plans_page.countries")
                  .toLowerCase();
              r = `${this.name || "Global"} (${t} ${n})`;
            }
            const l = this.translate.instant("esim_plans_page.unlimited"),
              s = this.translate.instant("esim_plans_page.days_plural"),
              c = `${r} \u2022 ${(null == o ? void 0 : o.unlimited) ? l : ((null == o ? void 0 : o.dataGB) || 0) + " GB"} \u2022 ${(null == o ? void 0 : o.duration) || 0} ${s}`,
              g =
                null === (t = null == o ? void 0 : o.price) || void 0 === t
                  ? void 0
                  : t.price_after_discount,
              d = String(
                (null === (n = null == o ? void 0 : o.price) || void 0 === n
                  ? void 0
                  : n.currency) || "USD",
              ).toUpperCase(),
              p = String(
                (null === (e = null == o ? void 0 : o.price) || void 0 === e
                  ? void 0
                  : e.currency_symbol) ||
                  (null === (i = null == o ? void 0 : o.price) || void 0 === i
                    ? void 0
                    : i.symbol) ||
                  "",
              ).trim(),
              f = (null == o ? void 0 : o.duration) || 0,
              m = this.translate.instant(
                1 === f
                  ? "esim_plans_page.day_singular"
                  : "esim_plans_page.days_plural",
              );
            (this.logAddToCartEvent(o),
              this.modalCtrl.dismiss({ selectedOffer: o }),
              this.navCtrl.navigateForward("/esim-payment", {
                queryParams: {
                  label: c,
                  esim_country_region: r,
                  esim_data: `${null == o ? void 0 : o.title}`,
                  esim_duration_days: `${f} ${m}`,
                  esim_price: (g || 0).toFixed(2),
                  esim_currency: d,
                  esim_currency_symbol: p,
                  esim_offerId: o.offerId,
                  esim_provider: o.provider,
                },
              }));
          }
          openEsimCompatibilityModal(t) {
            return (0, l.mG)(this, void 0, void 0, function* () {
              (t.stopPropagation(),
                yield (yield this.modalCtrl.create({
                  component: f.G,
                  componentProps: { esimCompatibility: this.esimCompatibility },
                  cssClass: "add-card-sheet custom-transparent-modal",
                  backdropDismiss: !0,
                })).present());
            });
          }
          logAddToCartEvent(t) {
            var n, e;
            const i = this.translate.currentLang || "en";
            let o = "";
            if (null == t ? void 0 : t.country)
              o = this.utils.countryDisplayName(String(t.country), i);
            else {
              const t = this.globalCountriesCount,
                n = this.translate
                  .instant("esim_plans_page.countries")
                  .toLowerCase();
              o = `${this.name || "Global"} (${t} ${n})`;
            }
            const a =
                (null === (n = null == t ? void 0 : t.price) || void 0 === n
                  ? void 0
                  : n.price_after_discount) || 0,
              r = (null == t ? void 0 : t.duration) || 0,
              l =
                (null === (e = null == t ? void 0 : t.price) || void 0 === e
                  ? void 0
                  : e.currency) || "USD";
            (this._analyticsService.logFirebaseEvent(
              this._analyticsService.FIREBASE_EVENTS.ADD_TO_CART,
              {
                currency: l,
                value: a,
                items: [
                  {
                    item_id: t.offerId,
                    item_name: t.title || "",
                    item_category: "eSIM",
                    price: a,
                    quantity: 1,
                    destination: o,
                    data_amount: (null == t ? void 0 : t.unlimited)
                      ? "unlimited"
                      : `${(null == t ? void 0 : t.dataGB) || 0}GB`,
                    duration_days: r,
                  },
                ],
              },
            ),
              this._analyticsService.logFacebookEvent(
                this._analyticsService.FACEBOOK_EVENTS.ADD_TO_CART,
                {
                  _valueToSum: a,
                  fb_content_type: "eSIM",
                  fb_content_id: t.offerId,
                  fb_currency: l,
                  destination: o,
                  data_amount: (null == t ? void 0 : t.unlimited)
                    ? "unlimited"
                    : `${(null == t ? void 0 : t.dataGB) || 0}GB`,
                  duration_days: r,
                },
              ),
              this._analyticsService.trackCustomerIoEvent("cart_add_to_cart", {
                product_type: "esim",
                offer_id: t.offerId,
                provider: t.provider,
                country: o,
                country_code: (null == t ? void 0 : t.country) || null,
                data_amount: (null == t ? void 0 : t.unlimited)
                  ? "unlimited"
                  : `${(null == t ? void 0 : t.dataGB) || 0}GB`,
                duration_days: r,
                price: a,
                currency: l,
              }));
          }
        }
        return (
          (t.ɵfac = function (n) {
            return new (n || t)(
              m.Y36(a.IN),
              m.Y36(a.SH),
              m.Y36(u.sK),
              m.Y36(_.F),
              m.Y36(h.y),
              m.Y36(m.sBO),
            );
          }),
          (t.ɵcmp = m.Xpm({
            type: t,
            selectors: [["app-esim-plan-details-modal"]],
            inputs: {
              selectedOffer: "selectedOffer",
              name: "name",
              globalCountriesCount: "globalCountriesCount",
              esimCompatibility: "esimCompatibility",
            },
            decls: 18,
            vars: 5,
            consts: [
              ["fullscreen", ""],
              [1, "esim-plan-details-sheet", "modal-sheet-medium"],
              ["aria-hidden", "true", 1, "sheet-handle"],
              [1, "acf-close", 3, "click"],
              ["name", "close-outline"],
              ["class", "acf-header", 4, "ngIf"],
              ["class", "acf-scroll", 4, "ngIf"],
              [1, "compatibility-notice"],
              [1, "esim-check", 3, "click"],
              ["aria-hidden", "true", 1, "esim-check__icon"],
              ["name", "phone-portrait-outline"],
              [1, "esim-check__content"],
              [1, "esim-check__subtitle"],
              ["aria-hidden", "true", 1, "esim-check__chevron"],
              [1, "acf-header"],
              [1, "plan-sheet__name-container"],
              [1, "hint"],
              [1, "plan-sheet__name"],
              [1, "days-label"],
              [1, "separator"],
              [1, "data-label"],
              [1, "plan-sheet__price-container"],
              ["class", "original-price-wrapper", 4, "ngIf"],
              [1, "price-wrapper"],
              [1, "plan-sheet__price", 3, "innerHTML"],
              [1, "original-price-wrapper"],
              [1, "was-label"],
              [1, "plan-sheet__original-price", 3, "innerHTML"],
              [1, "acf-scroll"],
              [1, "acf-body"],
              [1, "plan-sheet__features"],
              [4, "ngFor", "ngForOf", "ngForTrackBy"],
              [
                "layout",
                "stacked",
                "iconName",
                "hourglass-outline",
                3,
                "label",
                "value",
                "subtext",
                4,
                "ngIf",
              ],
              ["class", "feature-item", 3, "clickable", "click", 4, "ngIf"],
              [
                "layout",
                "stacked",
                3,
                "iconName",
                "label",
                "value",
                "subtext",
                4,
                "ngIf",
              ],
              [1, "feature-item", 3, "click"],
              [1, "feature-icon"],
              [3, "name"],
              [1, "feature-content"],
              [1, "feature-label"],
              [1, "feature-value"],
              [1, "feature-title"],
              [
                "name",
                "chevron-forward-outline",
                "class",
                "chevron-icon",
                4,
                "ngIf",
              ],
              ["name", "chevron-forward-outline", 1, "chevron-icon"],
              ["layout", "stacked", 3, "iconName", "label", "value", "subtext"],
              [
                "layout",
                "stacked",
                "iconName",
                "hourglass-outline",
                3,
                "label",
                "value",
                "subtext",
              ],
            ],
            template: function (t, n) {
              (1 & t &&
                (m.TgZ(0, "ion-content", 0),
                m.TgZ(1, "div", 1),
                m._UZ(2, "div", 2),
                m.TgZ(3, "button", 3),
                m.NdJ("click", function () {
                  return n.dismiss();
                }),
                m._UZ(4, "ion-icon", 4),
                m.qZA(),
                m.YNc(5, O, 15, 4, "div", 5),
                m.YNc(6, w, 5, 3, "div", 6),
                m.qZA(),
                m.qZA(),
                m.TgZ(7, "ion-footer"),
                m.TgZ(8, "div", 7),
                m.TgZ(9, "a", 8),
                m.NdJ("click", function (t) {
                  return n.openEsimCompatibilityModal(t);
                }),
                m.TgZ(10, "span", 9),
                m._UZ(11, "ion-icon", 10),
                m.qZA(),
                m.TgZ(12, "span", 11),
                m.TgZ(13, "span", 12),
                m._uU(14),
                m.ALo(15, "translate"),
                m.qZA(),
                m.qZA(),
                m.TgZ(16, "span", 13),
                m._uU(17, "\u203a"),
                m.qZA(),
                m.qZA(),
                m.qZA(),
                m.qZA()),
                2 & t &&
                  (m.xp6(5),
                  m.Q6J("ngIf", n.selectedOffer),
                  m.xp6(1),
                  m.Q6J("ngIf", n.selectedOffer),
                  m.xp6(8),
                  m.Oqu(
                    m.lcZ(15, 3, "esim_plans_page.compatibility_title_check"),
                  )));
            },
            directives: [a.W2, a.gu, i.O5, a.fr, i.sg, x.W],
            pipes: [u.X$],
            styles: [
              '@charset "UTF-8";.modal-sheet-small[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-small);height:var(--modal-height-small)}.modal-sheet-small[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-small[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-medium[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-medium);height:var(--modal-height-medium)}.modal-sheet-medium[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-medium[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-large[_ngcontent-%COMP%], .esim-plan-details-sheet[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-large);height:var(--modal-height-large)}.modal-sheet-large[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .esim-plan-details-sheet[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .esim-plan-details-sheet[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .esim-plan-details-sheet[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%], .esim-plan-details-sheet[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-large[_ngcontent-%COMP%], .esim-plan-details-sheet[_ngcontent-%COMP%]{padding:10px 18px 0}}.sheet-handle[_ngcontent-%COMP%]{width:44px;height:5px;border-radius:9999px;background:#e3e6ef;margin:4px auto 12px;flex-shrink:0;z-index:3}.acf-close[_ngcontent-%COMP%]{position:absolute;right:12px;top:12px;width:30px;height:30px;border-radius:999px;border:0;background:#f3f4f8;box-shadow:0 2px 6px #0f1f440f;display:grid;place-items:center;z-index:4}.acf-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#5e6d8d}.acf-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:2px 2px 0;flex-shrink:0;margin-bottom:.8em}.acf-header[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#6a6cec;background:#f5f6ff;border-radius:10px;padding:6px}.acf-header[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{margin:0;font-size:16px;font-weight:700;color:#1d1f28}.custom-toolbar-searchbar[_ngcontent-%COMP%]{padding-left:0!important;padding-right:0!important}ion-content[_ngcontent-%COMP%]{--background: transparent;position:relative}.acf-body[_ngcontent-%COMP%]{padding:0 2px 40px}.acf-header[_ngcontent-%COMP%]{margin-bottom:0;justify-content:space-between;align-items:center;grid-gap:12px;gap:12px;padding:1.5em 0 1.2em}.plan-sheet__name-container[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:4px;gap:4px;flex:1}.plan-sheet__name-container[_ngcontent-%COMP%]   .hint[_ngcontent-%COMP%]{font-weight:500;font-size:12px;color:#8b8d9e;text-transform:uppercase;letter-spacing:.5px}.plan-sheet__name[_ngcontent-%COMP%]{font-size:16px;font-weight:700;letter-spacing:.2px;color:#1d1f28;margin:0;flex:1}.plan-sheet__name[_ngcontent-%COMP%]   .separator[_ngcontent-%COMP%]{margin:0 .2em;font-weight:400;color:#455876;font-size:13px}.plan-sheet__name[_ngcontent-%COMP%]   .data-label[_ngcontent-%COMP%]{font-weight:400;color:#455876;font-size:13px}.plan-sheet__price-container[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:flex-end;grid-gap:2px;gap:2px;flex-shrink:0}.plan-sheet__price-container[_ngcontent-%COMP%]   .original-price-wrapper[_ngcontent-%COMP%]{display:flex;align-items:baseline;grid-gap:4px;gap:4px}.plan-sheet__price-container[_ngcontent-%COMP%]   .original-price-wrapper[_ngcontent-%COMP%]   .was-label[_ngcontent-%COMP%]{font-size:11px;font-weight:400;color:#8b8d9e;letter-spacing:.1px}.plan-sheet__price-container[_ngcontent-%COMP%]   .original-price-wrapper[_ngcontent-%COMP%]   .plan-sheet__original-price[_ngcontent-%COMP%]{font-size:12px;font-weight:500;color:#8b8d9e;text-decoration:line-through;letter-spacing:.1px}.plan-sheet__price-container[_ngcontent-%COMP%]   .price-wrapper[_ngcontent-%COMP%]{display:flex;align-items:baseline;grid-gap:4px;gap:4px}.plan-sheet__price-container[_ngcontent-%COMP%]   .price-wrapper[_ngcontent-%COMP%]   .plan-sheet__price[_ngcontent-%COMP%]{font-size:14px;font-weight:600;color:#6a6cec;letter-spacing:.2px}.plan-sheet__price-container[_ngcontent-%COMP%]   .price-wrapper[_ngcontent-%COMP%]   .currency[_ngcontent-%COMP%]{color:#6a6cec;font-size:12px;font-weight:400;opacity:.8}.plan-sheet__features[_ngcontent-%COMP%]{border-bottom:1px solid rgba(0,0,0,.05);border-top:1px solid rgba(0,0,0,.05);display:flex;flex-direction:column;grid-gap:0;gap:0}.plan-sheet__features[_ngcontent-%COMP%]     app-esim-info-row:last-of-type .einfo-row--stacked{border-bottom:none}.feature-item[_ngcontent-%COMP%]{display:flex;align-items:flex-start;padding:12px 0;border-bottom:1px solid rgba(0,0,0,.05)}.feature-item.clickable[_ngcontent-%COMP%]{cursor:pointer;transition:background-color .2s ease}.feature-item.clickable[_ngcontent-%COMP%]:hover{background-color:#00000005}.feature-item.clickable[_ngcontent-%COMP%]:active{background-color:#0000000d}.feature-item[_ngcontent-%COMP%]:last-child{border-bottom:none}.feature-item[_ngcontent-%COMP%]   .feature-icon[_ngcontent-%COMP%]{flex-shrink:0;width:40px;height:40px;display:flex;align-items:center;justify-content:center;margin-right:12px;background:rgba(0,0,0,.05);border-radius:8px}.feature-item[_ngcontent-%COMP%]   .feature-icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#3880ff;color:var(--ion-color-primary, #3880ff)}.feature-item[_ngcontent-%COMP%]   .feature-content[_ngcontent-%COMP%]{flex:1;display:flex;flex-direction:column;grid-gap:4px;gap:4px}.feature-item[_ngcontent-%COMP%]   .feature-content[_ngcontent-%COMP%]   .feature-label[_ngcontent-%COMP%]{font-size:11px;font-weight:600;color:#8b8d9e;text-transform:uppercase;letter-spacing:.5px}.feature-item[_ngcontent-%COMP%]   .feature-content[_ngcontent-%COMP%]   .feature-value[_ngcontent-%COMP%]{font-size:14px;font-weight:600;color:#000000de;display:flex;align-items:center;grid-gap:4px;gap:4px}.feature-item[_ngcontent-%COMP%]   .feature-content[_ngcontent-%COMP%]   .feature-value[_ngcontent-%COMP%]   p[_ngcontent-%COMP%]{margin:0}.feature-item[_ngcontent-%COMP%]   .feature-content[_ngcontent-%COMP%]   .feature-value[_ngcontent-%COMP%]   .chevron-icon[_ngcontent-%COMP%]{font-size:18px;color:#0006;margin-left:4px}.feature-item[_ngcontent-%COMP%]   .feature-content[_ngcontent-%COMP%]   .feature-value[_ngcontent-%COMP%]   .feature-title[_ngcontent-%COMP%]{white-space:normal}.feature-item[_ngcontent-%COMP%]   .feature-content[_ngcontent-%COMP%]   .feature-hint[_ngcontent-%COMP%]{font-size:12px;font-weight:400;color:#00000080;line-height:1.35}ion-footer[_ngcontent-%COMP%]{background:white}ion-footer[_ngcontent-%COMP%]   .compatibility-notice[_ngcontent-%COMP%]{text-align:center;margin-bottom:1em}ion-footer[_ngcontent-%COMP%]   .compatibility-notice[_ngcontent-%COMP%]   .esim-check[_ngcontent-%COMP%]{width:100%;display:inline-flex;align-items:center;justify-content:center;grid-gap:8px;gap:8px;background:#ffffff;border:1px solid #E2E4F0;border-radius:999px;padding:12px 18px;font-size:14px;font-weight:600;color:#1d1f28;text-decoration:none;cursor:pointer;-webkit-tap-highlight-color:transparent;transition:background .15s ease,border-color .15s ease,opacity .15s ease}ion-footer[_ngcontent-%COMP%]   .compatibility-notice[_ngcontent-%COMP%]   .esim-check[_ngcontent-%COMP%]:active{background:#F4F5FB}ion-footer[_ngcontent-%COMP%]   .compatibility-notice[_ngcontent-%COMP%]   .esim-check__icon[_ngcontent-%COMP%]{display:inline-flex;align-items:center;justify-content:center;width:auto;height:auto;background:transparent;border-radius:0;flex:0 0 auto}ion-footer[_ngcontent-%COMP%]   .compatibility-notice[_ngcontent-%COMP%]   .esim-check__icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#6a6cec}ion-footer[_ngcontent-%COMP%]   .compatibility-notice[_ngcontent-%COMP%]   .esim-check__content[_ngcontent-%COMP%]{display:inline-flex;align-items:center;flex:0 1 auto;min-width:0}ion-footer[_ngcontent-%COMP%]   .compatibility-notice[_ngcontent-%COMP%]   .esim-check__title[_ngcontent-%COMP%]{font-size:14px;font-weight:600;line-height:1.2;color:#1d1f28}ion-footer[_ngcontent-%COMP%]   .compatibility-notice[_ngcontent-%COMP%]   .esim-check__subtitle[_ngcontent-%COMP%]{font-size:14px;font-weight:600;color:#1d1f28}ion-footer[_ngcontent-%COMP%]   .compatibility-notice[_ngcontent-%COMP%]   .esim-check__chevron[_ngcontent-%COMP%]{display:none}ion-footer[_ngcontent-%COMP%]   .compatibility-notice[_ngcontent-%COMP%]   .compatibility-btn[_ngcontent-%COMP%]{--background: #ffffff;--color: #2e2f45;--border-color: #E3E4ED;--border-style: solid;--border-width: 1px;--border-radius: 31px;--box-shadow: 0 2px 6px rgba(0,0,0,.04);font-weight:400;font-size:14px;margin:0;height:48px;text-transform:none}ion-footer[_ngcontent-%COMP%]   .compatibility-notice[_ngcontent-%COMP%]   .compatibility-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#6a6cec}ion-footer[_ngcontent-%COMP%]   .compatibility-notice[_ngcontent-%COMP%]   .compatibility-btn[_ngcontent-%COMP%]:active{--background: #F7F7FA}@media screen and (min-width: 670px){.esim-plan-details-sheet[_ngcontent-%COMP%]{max-width:600px;left:50%;transform:translate(-50%)}}',
            ],
            changeDetection: 0,
          })),
          t
        );
      })();
      var Z = e(61637);
      function T(t, n) {
        if (1 & t) {
          const t = m.EpF();
          (m.TgZ(0, "div", 16),
            m.TgZ(1, "button", 17),
            m.NdJ("click", function () {
              return (m.CHM(t), m.oxw(2).setFilter("STANDARD"));
            }),
            m._uU(2),
            m.ALo(3, "translate"),
            m.qZA(),
            m.TgZ(4, "button", 17),
            m.NdJ("click", function () {
              return (m.CHM(t), m.oxw(2).setFilter("UNLIMITED"));
            }),
            m._uU(5),
            m.ALo(6, "translate"),
            m.qZA(),
            m.qZA());
        }
        if (2 & t) {
          const t = m.oxw(2);
          (m.Udp("--seg-x", "STANDARD" === t.activeFilter ? "0%" : "100%"),
            m.xp6(1),
            m.ekj("active", "STANDARD" === t.activeFilter),
            m.uIk("aria-pressed", "STANDARD" === t.activeFilter),
            m.xp6(1),
            m.hij(" ", m.lcZ(3, 10, "esim_plans_page.standard"), " "),
            m.xp6(2),
            m.ekj("active", "UNLIMITED" === t.activeFilter),
            m.uIk("aria-pressed", "UNLIMITED" === t.activeFilter),
            m.xp6(1),
            m.hij(" ", m.lcZ(6, 12, "esim_plans_page.unlimited"), " "));
        }
      }
      function k(t, n) {
        if (
          (1 & t && (m.ynx(0), m.TgZ(1, "div", 24), m._uU(2), m.qZA(), m.BQk()),
          2 & t)
        ) {
          const t = n.$implicit;
          (m.xp6(2), m.Oqu(t));
        }
      }
      function E(t, n) {
        if (1 & t) {
          const t = m.EpF();
          (m.TgZ(0, "div", 18),
            m.NdJ("click", function () {
              return (m.CHM(t), m.oxw(2).openAllCountriesModal());
            }),
            m.TgZ(1, "div", 19),
            m.TgZ(2, "div", 20),
            m.YNc(3, k, 3, 1, "ng-container", 21),
            m.qZA(),
            m.TgZ(4, "span", 22),
            m.TgZ(5, "span"),
            m._uU(6),
            m.qZA(),
            m._uU(7),
            m.ALo(8, "translate"),
            m.qZA(),
            m.qZA(),
            m._UZ(9, "ion-icon", 23),
            m.qZA());
        }
        if (2 & t) {
          const t = m.oxw(2);
          (m.xp6(3),
            m.Q6J("ngForOf", t.topFlagEmojis)("ngForTrackBy", t.trackByIndex),
            m.xp6(3),
            m.hij("(", t.globalCountriesCount, ")"),
            m.xp6(1),
            m.hij(" ", m.lcZ(8, 4, "esim_plans_page.countries_included"), " "));
        }
      }
      function I(t, n) {
        if (
          (1 & t &&
            (m.TgZ(0, "div", 12),
            m.YNc(1, T, 7, 14, "div", 13),
            m.YNc(2, E, 10, 6, "div", 14),
            m.TgZ(3, "div", 15),
            m._uU(4),
            m.ALo(5, "translate"),
            m.qZA(),
            m.qZA()),
          2 & t)
        ) {
          const t = m.oxw();
          (m.xp6(1),
            m.Q6J(
              "ngIf",
              !t.isLoading &&
                (null == t.offers ? null : t.offers.length) &&
                t.hasUnlimitedPlans,
            ),
            m.xp6(1),
            m.Q6J("ngIf", t.showCountriesPill),
            m.xp6(2),
            m.hij("", m.lcZ(5, 3, "esim_plans_page.choose_data_plan"), ":"));
        }
      }
      function S(t, n) {
        1 & t &&
          (m.TgZ(0, "div", 25),
          m.TgZ(1, "div", 26),
          m._UZ(2, "ion-skeleton-text", 27),
          m._UZ(3, "ion-skeleton-text", 27),
          m.qZA(),
          m.qZA());
      }
      function F(t, n) {
        1 & t &&
          (m.TgZ(0, "div", 30),
          m.TgZ(1, "div", 31),
          m.TgZ(2, "div", 32),
          m._UZ(3, "ion-skeleton-text", 33),
          m.qZA(),
          m.TgZ(4, "div", 34),
          m.TgZ(5, "div", 35),
          m._UZ(6, "ion-skeleton-text", 36),
          m.qZA(),
          m.qZA(),
          m.qZA(),
          m.qZA());
      }
      const q = function () {
        return [0, 1];
      };
      function N(t, n) {
        if (
          (1 & t && (m.ynx(0), m.YNc(1, F, 7, 0, "div", 29), m.BQk()), 2 & t)
        ) {
          const t = m.oxw(2);
          (m.xp6(1),
            m.Q6J("ngForOf", m.DdM(2, q))("ngForTrackBy", t.trackByIndex));
        }
      }
      const U = function () {
        return [0, 1, 2];
      };
      function L(t, n) {
        if (
          (1 & t &&
            (m.TgZ(0, "div", 28),
            m.YNc(1, N, 2, 3, "ng-container", 21),
            m.qZA()),
          2 & t)
        ) {
          const t = m.oxw();
          (m.xp6(1),
            m.Q6J("ngForOf", m.DdM(2, U))("ngForTrackBy", t.trackByIndex));
        }
      }
      function B(t, n) {
        (1 & t && (m.TgZ(0, "p", 43), m._uU(1), m.ALo(2, "translate"), m.qZA()),
          2 & t &&
            (m.xp6(1),
            m.Oqu(m.lcZ(2, 1, "esim_plans_page.empty_state_country"))));
      }
      function D(t, n) {
        (1 & t && (m.TgZ(0, "p", 43), m._uU(1), m.ALo(2, "translate"), m.qZA()),
          2 & t &&
            (m.xp6(1),
            m.Oqu(m.lcZ(2, 1, "esim_plans_page.empty_state_region"))));
      }
      function $(t, n) {
        if (
          (1 & t &&
            (m.TgZ(0, "div", 37),
            m.TgZ(1, "ion-grid", 38),
            m.TgZ(2, "ion-row", 39),
            m._UZ(3, "img", 40),
            m.qZA(),
            m.TgZ(4, "ion-row", 41),
            m.YNc(5, B, 3, 3, "p", 42),
            m.YNc(6, D, 3, 3, "p", 42),
            m.qZA(),
            m.qZA(),
            m.qZA()),
          2 & t)
        ) {
          const t = m.oxw();
          (m.xp6(5),
            m.Q6J("ngIf", "country" == t.by),
            m.xp6(1),
            m.Q6J("ngIf", "country" != t.by));
        }
      }
      function z(t, n) {
        if (
          (1 & t &&
            (m.TgZ(0, "div", 55),
            m.TgZ(1, "span", 56),
            m._uU(2),
            m.ALo(3, "translate"),
            m.qZA(),
            m._UZ(4, "div", 57),
            m.qZA()),
          2 & t)
        ) {
          const t = m.oxw().$implicit;
          (m.xp6(2),
            m.Oqu(m.lcZ(3, 2, "esim_plans_page.was")),
            m.xp6(2),
            m.Q6J(
              "innerHTML",
              null == t.price ? null : t.price.display_price_before_discount,
              m.oJD,
            ));
        }
      }
      function R(t, n) {
        if ((1 & t && (m.TgZ(0, "div", 58), m._uU(1), m.qZA()), 2 & t)) {
          const t = n.ngIf;
          (m.xp6(1), m.Oqu(t));
        }
      }
      function J(t, n) {
        (1 & t &&
          (m.TgZ(0, "div", 64),
          m._UZ(1, "ion-icon", 65),
          m.TgZ(2, "span"),
          m._uU(3),
          m.ALo(4, "translate"),
          m.qZA(),
          m.qZA()),
          2 & t &&
            (m.xp6(3), m.Oqu(m.lcZ(4, 1, "esim_plans_page.hotspot_pill"))));
      }
      const G = function (t) {
        return { count: t };
      };
      function Y(t, n) {
        if (
          (1 & t &&
            (m.TgZ(0, "div", 66),
            m._UZ(1, "ion-icon", 67),
            m.TgZ(2, "span"),
            m._uU(3),
            m.ALo(4, "translate"),
            m.qZA(),
            m.qZA()),
          2 & t)
        ) {
          const t = n.ngIf;
          (m.xp6(3),
            m.Oqu(
              m.xi3(4, 1, "esim_plans_page.countries_pill", m.VKq(4, G, t)),
            ));
        }
      }
      function Q(t, n) {
        if (
          (1 & t &&
            (m.TgZ(0, "div", 59),
            m.TgZ(1, "div", 60),
            m._UZ(2, "ion-icon", 61),
            m.TgZ(3, "span"),
            m._uU(4),
            m.ALo(5, "translate"),
            m.qZA(),
            m.qZA(),
            m.YNc(6, J, 5, 3, "div", 62),
            m.YNc(7, Y, 5, 6, "div", 63),
            m.qZA()),
          2 & t)
        ) {
          const t = m.oxw().$implicit,
            n = m.oxw(2);
          (m.xp6(4),
            m.Oqu(m.lcZ(5, 3, "esim_plans_page.activation_window_pill")),
            m.xp6(2),
            m.Q6J("ngIf", t.hotspot_included),
            m.xp6(1),
            m.Q6J("ngIf", "region" === n.by && n.getOfferCountryCount(t)));
        }
      }
      function j(t, n) {
        if (1 & t) {
          const t = m.EpF();
          (m.TgZ(0, "div", 45),
            m.NdJ("click", function () {
              const n = m.CHM(t).$implicit;
              return m.oxw(2).selectOffer(n);
            }),
            m.TgZ(1, "div", 31),
            m.TgZ(2, "div", 32),
            m.TgZ(3, "div", 46),
            m.TgZ(4, "span", 47),
            m._uU(5),
            m.qZA(),
            m.TgZ(6, "span", 48),
            m._uU(7, "/"),
            m.qZA(),
            m.TgZ(8, "span", 49),
            m._uU(9),
            m.qZA(),
            m.qZA(),
            m.qZA(),
            m.TgZ(10, "div", 34),
            m.YNc(11, z, 5, 4, "div", 50),
            m.TgZ(12, "div", 51),
            m._UZ(13, "div", 52),
            m.qZA(),
            m.YNc(14, R, 2, 1, "div", 53),
            m.qZA(),
            m.qZA(),
            m.YNc(15, Q, 8, 5, "div", 54),
            m.qZA());
        }
        if (2 & t) {
          const t = n.$implicit,
            e = m.oxw(2);
          (m.ekj(
            "selected",
            (null == e.selectedOffer ? null : e.selectedOffer.offerId) ===
              t.offerId,
          ),
            m.xp6(5),
            m.Oqu(e.getLeftLabel(t)),
            m.xp6(4),
            m.Oqu(e.getRightLabel(t)),
            m.xp6(2),
            m.Q6J(
              "ngIf",
              null == t.price ? null : t.price.display_price_before_discount,
            ),
            m.xp6(2),
            m.Q6J(
              "innerHTML",
              null == t.price ? null : t.price.display_price,
              m.oJD,
            ),
            m.xp6(1),
            m.Q6J("ngIf", e.getPerDayLabel(t)),
            m.xp6(1),
            m.Q6J(
              "ngIf",
              (null == e.selectedOffer ? null : e.selectedOffer.offerId) ===
                t.offerId,
            ));
        }
      }
      function H(t, n) {
        if (
          (1 & t &&
            (m.TgZ(0, "div", 28), m.YNc(1, j, 16, 8, "div", 44), m.qZA()),
          2 & t)
        ) {
          const t = m.oxw();
          (m.xp6(1),
            m.Q6J("ngForOf", t.offersFiltered)(
              "ngForTrackBy",
              t.trackByOfferId,
            ));
        }
      }
      function V(t, n) {
        if (
          (1 & t &&
            (m.TgZ(0, "div", 76),
            m._UZ(1, "ion-icon", 77),
            m.TgZ(2, "span"),
            m._uU(3),
            m.qZA(),
            m.qZA()),
          2 & t)
        ) {
          const t = m.oxw(2);
          (m.xp6(3), m.Oqu(t.selectedOffer.guarantee_inline));
        }
      }
      function K(t, n) {
        if (1 & t) {
          const t = m.EpF();
          (m.TgZ(0, "ion-footer", 68),
            m.TgZ(1, "div", 69),
            m.TgZ(2, "button", 70),
            m.NdJ("click", function () {
              return (m.CHM(t), m.oxw().openDetails());
            }),
            m._UZ(3, "ion-icon", 71),
            m.TgZ(4, "span"),
            m._uU(5),
            m.ALo(6, "translate"),
            m.qZA(),
            m.qZA(),
            m.TgZ(7, "div", 72),
            m._UZ(8, "span", 73),
            m.qZA(),
            m.TgZ(9, "ion-button", 74),
            m.NdJ("click", function () {
              return (m.CHM(t), m.oxw().buyNow());
            }),
            m._uU(10),
            m.ALo(11, "translate"),
            m.qZA(),
            m.YNc(12, V, 4, 1, "div", 75),
            m.qZA(),
            m.qZA());
        }
        if (2 & t) {
          const t = m.oxw();
          (m.Q6J("@footerSlide", void 0),
            m.xp6(5),
            m.Oqu(m.lcZ(6, 5, "esim_plans_page.package_details")),
            m.xp6(3),
            m.Q6J(
              "innerHTML",
              null == t.selectedOffer.price
                ? null
                : t.selectedOffer.price.display_price,
              m.oJD,
            ),
            m.xp6(2),
            m.hij(" ", m.lcZ(11, 7, "esim_plans_page.buy_now"), " "),
            m.xp6(2),
            m.Q6J("ngIf", t.selectedOffer.guarantee_inline));
        }
      }
      const W = function (t) {
          return { "header-bg": t };
        },
        X = [
          {
            path: "",
            component: (() => {
              class t {
                constructor(t, n, e, i, o, a, r, l) {
                  ((this.route = t),
                    (this.navCtrl = n),
                    (this.platform = e),
                    (this.modalCtrl = i),
                    (this.utils = o),
                    (this.eSimService = a),
                    (this.translate = r),
                    (this._analyticsService = l),
                    (this.destroy$ = new c.xQ()),
                    (this.viewLeave$ = new c.xQ()),
                    (this.scrollHeader = !1),
                    (this.onBackButtonEvent = null),
                    (this.by = "country"),
                    (this.code = null),
                    (this.name = null),
                    (this.isLoading = !0),
                    (this.offers = []),
                    (this.offersFiltered = []),
                    (this.selectedOffer = null),
                    (this.activeFilter = "STANDARD"),
                    (this.hasUnlimitedPlans = !1),
                    (this.esimCompatibility = {}),
                    (this.TOP_TOURISM_BY_REGION = {
                      Global: [
                        "FR",
                        "ES",
                        "US",
                        "CN",
                        "IT",
                        "TR",
                        "MX",
                        "TH",
                        "DE",
                        "GB",
                      ],
                      Africa: [
                        "MA",
                        "EG",
                        "ZA",
                        "TN",
                        "KE",
                        "TZ",
                        "ET",
                        "NG",
                        "GH",
                        "SN",
                      ],
                      Antarctica: ["AQ"],
                      Asia: [
                        "TH",
                        "JP",
                        "CN",
                        "MY",
                        "SG",
                        "KR",
                        "ID",
                        "IN",
                        "VN",
                        "PH",
                      ],
                      Europe: [
                        "FR",
                        "ES",
                        "IT",
                        "DE",
                        "GB",
                        "TR",
                        "GR",
                        "NL",
                        "PT",
                        "AT",
                      ],
                      "Middle East": [
                        "AE",
                        "SA",
                        "IL",
                        "JO",
                        "QA",
                        "OM",
                        "BH",
                        "KW",
                        "LB",
                        "IQ",
                      ],
                      "North America": [
                        "US",
                        "CA",
                        "MX",
                        "GT",
                        "CR",
                        "DO",
                        "CU",
                        "JM",
                        "BS",
                        "PR",
                      ],
                      Oceania: [
                        "AU",
                        "NZ",
                        "FJ",
                        "PG",
                        "WS",
                        "TO",
                        "VU",
                        "NC",
                        "PF",
                        "GU",
                      ],
                      LATAM: [
                        "MX",
                        "BR",
                        "AR",
                        "CO",
                        "CL",
                        "PE",
                        "CR",
                        "UY",
                        "EC",
                        "PA",
                      ],
                      Caribbean: [
                        "DO",
                        "CU",
                        "JM",
                        "BS",
                        "PR",
                        "TT",
                        "BB",
                        "AW",
                        "AG",
                        "LC",
                      ],
                    }),
                    (this.trackByOfferId = (t, n) =>
                      null == n ? void 0 : n.offerId),
                    this.platform.ready().then(() => {
                      this.onBackButtonEvent =
                        this.platform.backButton.subscribeWithPriority(
                          1,
                          () => {
                            this.goBack();
                          },
                        );
                    }));
                }
                ngOnInit() {
                  const t = this.route.snapshot.queryParamMap,
                    n = t.get("by") || "country",
                    e = t.get("code"),
                    i = t.get("name");
                  ((this.by = n),
                    (this.code = e),
                    (this.name = i),
                    this.fetchOffers(),
                    this.fetchConfig());
                }
                ngOnDestroy() {
                  (this.destroy$.next(),
                    this.destroy$.complete(),
                    this.viewLeave$.next(),
                    this.viewLeave$.complete(),
                    this.onBackButtonEvent &&
                      (this.onBackButtonEvent.unsubscribe(),
                      (this.onBackButtonEvent = null)));
                }
                ionViewWillLeave() {
                  this.viewLeave$.next();
                }
                ionViewDidEnter() {
                  (this._analyticsService.setFirebaseScreenName(
                    "esim_plans",
                    "EsimPlansPage",
                  ),
                    this._analyticsService.logFirebaseEvent(
                      this._analyticsService.CUSTOM_EVENTS
                        .RR_PAGE_VIEW_ESIM_PLANS,
                    ),
                    this.logContentViewEvent());
                }
                fetchConfig() {
                  this.utils
                    .getConfig()
                    .pipe((0, g.R)(this.viewLeave$))
                    .subscribe({
                      next: (t) => {
                        t &&
                          t.esimCompatibility &&
                          (this.esimCompatibility = t.esimCompatibility);
                      },
                      error: () => {
                        this.showGeneralError();
                      },
                    });
                }
                get displayTitle() {
                  const t = this.name || (this.code || "").toUpperCase();
                  return this.code
                    ? `${this.iso2ToFlagEmoji(this.code)} ${t}`
                    : t;
                }
                goBack() {
                  this.navCtrl.navigateBack("/esim-search");
                }
                fetchOffers() {
                  this.isLoading = !0;
                  const t = {};
                  ("country" === this.by && this.code
                    ? (t.country = this.code)
                    : "region" === this.by &&
                      this.code &&
                      (t.region = this.code),
                    this.eSimService
                      .getESimOffers(t)
                      .pipe((0, g.R)(this.viewLeave$))
                      .subscribe({
                        next: (t) => {
                          ((this.offers = Array.isArray(t.list) ? t.list : []),
                            (this.hasUnlimitedPlans = this.offers.some((t) =>
                              this.hasUnlimitedSubType(t),
                            )),
                            !this.offers.some(
                              (t) => !this.hasUnlimitedSubType(t),
                            ) &&
                              this.hasUnlimitedPlans &&
                              (this.activeFilter = "UNLIMITED"),
                            this.applyFilter(),
                            this.logViewItemListEvent(),
                            (this.isLoading = !1));
                        },
                        error: () => {
                          ((this.offers = []),
                            (this.hasUnlimitedPlans = !1),
                            this.applyFilter(),
                            (this.isLoading = !1),
                            this.showGeneralError(),
                            this.goBack());
                        },
                      }));
                }
                hasUnlimitedSubType(t) {
                  return !0 === (null == t ? void 0 : t.unlimited);
                }
                setFilter(t) {
                  this.activeFilter !== t &&
                    ((this.activeFilter = t), this.applyFilter());
                }
                applyFilter() {
                  Array.isArray(this.offers)
                    ? ((this.offersFiltered = this.offers.filter(
                        "UNLIMITED" === this.activeFilter
                          ? (t) => this.hasUnlimitedSubType(t)
                          : (t) => !this.hasUnlimitedSubType(t),
                      )),
                      this.offersFiltered.sort((t, n) => {
                        const e = Number(null == t ? void 0 : t.duration) || 0,
                          i = Number(null == n ? void 0 : n.duration) || 0;
                        return e !== i
                          ? e - i
                          : (Number(null == t ? void 0 : t.final_price) || 0) -
                              (Number(null == n ? void 0 : n.final_price) || 0);
                      }),
                      this.selectedOffer &&
                        !this.offersFiltered.some(
                          (t) => t.offerId === this.selectedOffer.offerId,
                        ) &&
                        (this.selectedOffer = null))
                    : (this.offersFiltered = []);
                }
                formatDaysLabel(t) {
                  const n = (null == t ? void 0 : t.duration) || 0;
                  return `${n} ${this.translate.instant(1 === n ? "esim_plans_page.day_singular" : "esim_plans_page.days_plural")}`;
                }
                getLeftLabel(t) {
                  return (null == t ? void 0 : t.unlimited)
                    ? this.formatDaysLabel(t)
                    : (null == t ? void 0 : t.title) || "";
                }
                getRightLabel(t) {
                  return (null == t ? void 0 : t.unlimited)
                    ? (null == t ? void 0 : t.title) || ""
                    : this.formatDaysLabel(t);
                }
                getPerDayLabel(t) {
                  var n, e, i;
                  if (!(null == t ? void 0 : t.unlimited)) return null;
                  const o = Number(null == t ? void 0 : t.duration) || 0,
                    a = Number(
                      null === (n = null == t ? void 0 : t.price) ||
                        void 0 === n
                        ? void 0
                        : n.price_after_discount,
                    );
                  if (!o || !isFinite(a) || a <= 0) return null;
                  const r = a / o,
                    l =
                      (null === (e = null == t ? void 0 : t.price) ||
                      void 0 === e
                        ? void 0
                        : e.currency_symbol) || "$",
                    s =
                      (null === (i = null == t ? void 0 : t.price) ||
                      void 0 === i
                        ? void 0
                        : i.currency) || "";
                  return `${l}${r.toFixed(r < 1 ? 2 : r % 1 == 0 ? 0 : 2)} ${s}${this.translate.instant("esim_plans_page.per_day")}`.trim();
                }
                trackByIndex(t) {
                  return t;
                }
                onScroll(t) {
                  var n, e;
                  const i =
                    null !==
                      (e =
                        null === (n = t.detail) || void 0 === n
                          ? void 0
                          : n.scrollTop) && void 0 !== e
                      ? e
                      : 0;
                  this.scrollHeader = i >= d.V;
                }
                iso2ToFlagEmoji(t) {
                  const n = (t || "").toUpperCase();
                  if (!/^[A-Z]{2}$/.test(n)) return "";
                  const e = 127462;
                  return String.fromCodePoint(
                    e + (n.charCodeAt(0) - 65),
                    e + (n.charCodeAt(1) - 65),
                  );
                }
                selectOffer(t) {
                  var n;
                  (null === (n = this.selectedOffer) || void 0 === n
                    ? void 0
                    : n.offerId) !== (null == t ? void 0 : t.offerId)
                    ? ((this.selectedOffer = t), this.logSelectItemEvent(t))
                    : (this.selectedOffer = null);
                }
                openDetails() {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    const t = this.selectedOffer;
                    if (!t) return;
                    const n = yield this.modalCtrl.create({
                      component: A,
                      componentProps: {
                        selectedOffer: t,
                        name: this.name,
                        globalCountriesCount: this.globalCountriesCount,
                        esimCompatibility: this.esimCompatibility,
                      },
                      cssClass: "add-card-sheet custom-transparent-modal",
                    });
                    yield n.present();
                    const { data: e } = yield n.onDidDismiss();
                    (null == e ? void 0 : e.openCountriesModal) &&
                      this.openAllCountriesModal();
                  });
                }
                buyNow() {
                  var t, n, e, i;
                  const o = this.selectedOffer;
                  if (!o) return;
                  const a = this.translate.currentLang || "en";
                  let r = "";
                  if (null == o ? void 0 : o.country)
                    r = this.utils.countryDisplayName(String(o.country), a);
                  else {
                    const t = this.globalCountriesCount,
                      n = this.translate
                        .instant("esim_plans_page.countries")
                        .toLowerCase();
                    r = `${this.name || "Global"} (${t} ${n})`;
                  }
                  const l = this.translate.instant("esim_plans_page.unlimited"),
                    s = this.translate.instant("esim_plans_page.days_plural"),
                    c = `${r} \u2022 ${(null == o ? void 0 : o.unlimited) ? l : ((null == o ? void 0 : o.dataGB) || 0) + " GB"} \u2022 ${(null == o ? void 0 : o.duration) || 0} ${s}`,
                    g =
                      null === (t = null == o ? void 0 : o.price) ||
                      void 0 === t
                        ? void 0
                        : t.price_after_discount,
                    d = String(
                      (null === (n = null == o ? void 0 : o.price) ||
                      void 0 === n
                        ? void 0
                        : n.currency) || "USD",
                    ).toUpperCase(),
                    p = String(
                      (null === (e = null == o ? void 0 : o.price) ||
                      void 0 === e
                        ? void 0
                        : e.currency_symbol) ||
                        (null === (i = null == o ? void 0 : o.price) ||
                        void 0 === i
                          ? void 0
                          : i.symbol) ||
                        "",
                    ).trim(),
                    f = (null == o ? void 0 : o.duration) || 0,
                    m = this.translate.instant(
                      1 === f
                        ? "esim_plans_page.day_singular"
                        : "esim_plans_page.days_plural",
                    );
                  (this.logAddToCartEvent(o, r),
                    this.navCtrl.navigateForward("/esim-payment", {
                      queryParams: {
                        label: c,
                        esim_country_region: r,
                        esim_data: `${null == o ? void 0 : o.title}`,
                        esim_duration_days: `${f} ${m}`,
                        esim_price: (g || 0).toFixed(2),
                        esim_currency: d,
                        esim_currency_symbol: p,
                        esim_offerId: o.offerId,
                        esim_provider: o.provider,
                      },
                    }));
                }
                logAddToCartEvent(t, n) {
                  var e, i;
                  const o =
                      Number(
                        null === (e = null == t ? void 0 : t.price) ||
                          void 0 === e
                          ? void 0
                          : e.price_after_discount,
                      ) || 0,
                    a = Number(null == t ? void 0 : t.duration) || 0,
                    r = String(
                      (null === (i = null == t ? void 0 : t.price) ||
                      void 0 === i
                        ? void 0
                        : i.currency) || "USD",
                    ).toUpperCase();
                  (this._analyticsService.logFirebaseEvent(
                    this._analyticsService.FIREBASE_EVENTS.ADD_TO_CART,
                    {
                      currency: r,
                      value: o,
                      items: [
                        {
                          item_id: t.offerId,
                          item_name: t.title || "",
                          item_category: "eSIM",
                          price: o,
                          quantity: 1,
                          destination: n,
                          data_amount: (null == t ? void 0 : t.unlimited)
                            ? "unlimited"
                            : `${(null == t ? void 0 : t.dataGB) || 0}GB`,
                          duration_days: a,
                        },
                      ],
                    },
                  ),
                    this._analyticsService.logFacebookEvent(
                      this._analyticsService.FACEBOOK_EVENTS.ADD_TO_CART,
                      {
                        _valueToSum: o,
                        fb_content_type: "eSIM",
                        fb_content_id: t.offerId,
                        fb_currency: r,
                        destination: n,
                        data_amount: (null == t ? void 0 : t.unlimited)
                          ? "unlimited"
                          : `${(null == t ? void 0 : t.dataGB) || 0}GB`,
                        duration_days: a,
                      },
                    ));
                }
                normStr(t) {
                  return String(t || "")
                    .trim()
                    .toUpperCase();
                }
                normalizeRegionKey(t) {
                  const n = this.normStr(t);
                  return n && "GLOBAL" !== n
                    ? "AFRICA" === n
                      ? "Africa"
                      : "ANTARCTICA" === n
                        ? "Antarctica"
                        : "ASIA" === n
                          ? "Asia"
                          : "EUROPE" === n || "EUROPA" === n || "EU" === n
                            ? "Europe"
                            : "MIDDLE EAST" === n ||
                                "MIDDLEEAST" === n ||
                                "ME" === n
                              ? "Middle East"
                              : "NORTH AMERICA" === n ||
                                  "NORTHAMERICA" === n ||
                                  "NA" === n
                                ? "North America"
                                : "OCEANIA" === n
                                  ? "Oceania"
                                  : "LATAM" === n ||
                                      "LA" === n ||
                                      "LATINOAMERICA" === n ||
                                      "LATINAMERICA" === n
                                    ? "LATAM"
                                    : "CARIBBEAN" === n
                                      ? "Caribbean"
                                      : n
                    : "Global";
                }
                get showCountriesPill() {
                  return (
                    ("region" === this.by || !this.code) &&
                    this.globalCountriesCount > 0 &&
                    !this.isLoading
                  );
                }
                getUniqueRoamingCodes() {
                  const t = [];
                  return (
                    (this.offers || []).forEach((n) => {
                      (Array.isArray(null == n ? void 0 : n.roamingEnabled)
                        ? n.roamingEnabled
                        : []
                      ).forEach((n) => {
                        const e = this.normStr(null == n ? void 0 : n.iso);
                        e && -1 === t.indexOf(e) && t.push(e);
                      });
                    }),
                    t
                  );
                }
                pickTop3ForRegion(t) {
                  const n = this.normalizeRegionKey(
                      "region" === this.by ? this.code : "GLOBAL",
                    ),
                    e =
                      this.TOP_TOURISM_BY_REGION[n] ||
                      this.TOP_TOURISM_BY_REGION.GLOBAL,
                    i = new Set(t),
                    o = [];
                  for (const a of e)
                    if (i.has(a) && (o.push(a), 3 === o.length)) break;
                  if (o.length < 3)
                    for (const a of t)
                      if (!o.includes(a) && (o.push(a), 3 === o.length)) break;
                  return o;
                }
                get topFlagEmojis() {
                  const t = this.getUniqueRoamingCodes();
                  return this.pickTop3ForRegion(t)
                    .map((t) => this.iso2ToFlagEmoji(t))
                    .filter(Boolean);
                }
                get globalCountriesCount() {
                  return this.getUniqueRoamingCodes().length;
                }
                getOfferCountryCount(t) {
                  const n = Array.isArray(null == t ? void 0 : t.roamingEnabled)
                      ? t.roamingEnabled
                      : [],
                    e = new Set();
                  return (
                    n.forEach((t) => {
                      const n = this.normStr(null == t ? void 0 : t.iso);
                      n && e.add(n);
                    }),
                    e.size
                  );
                }
                openAllCountriesModal() {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    const t = this.getUniqueRoamingCodes(),
                      n = this.translate.currentLang || "es",
                      e = t
                        .map((t) => ({
                          code: t,
                          name: this.utils.countryDisplayName(t, n),
                          flag: this.iso2ToFlagEmoji(t),
                        }))
                        .sort((t, n) => t.name.localeCompare(n.name)),
                      i = this.displayTitle;
                    yield (yield this.modalCtrl.create({
                      component: p.o,
                      componentProps: {
                        modalTitle: `${i}`,
                        modalSubtitle: `${e.length} ${this.translate.instant("esim_plans_page.countries")}`,
                        countryList: e,
                      },
                      cssClass: "add-card-sheet custom-transparent-modal",
                      backdropDismiss: !0,
                    })).present();
                  });
                }
                logSelectItemEvent(t) {
                  var n, e, i, o;
                  if (!t) return;
                  const a =
                      "region" === this.by
                        ? `region_${this.code || "global"}`
                        : `country_${this.code || ""}`,
                    r =
                      this.name ||
                      (this.code || "").toUpperCase() ||
                      "eSIM Plans",
                    l = Array.isArray(this.offersFiltered)
                      ? this.offersFiltered.indexOf(t)
                      : -1,
                    s = Number(
                      null !==
                        (i =
                          null !==
                            (e =
                              null === (n = null == t ? void 0 : t.price) ||
                              void 0 === n
                                ? void 0
                                : n.price_after_discount) && void 0 !== e
                            ? e
                            : null == t
                              ? void 0
                              : t.final_price) && void 0 !== i
                        ? i
                        : 0,
                    ),
                    c = (
                      (null === (o = null == t ? void 0 : t.price) ||
                      void 0 === o
                        ? void 0
                        : o.currency) || "USD"
                    )
                      .toString()
                      .toUpperCase();
                  this._analyticsService.logFirebaseEvent("select_item", {
                    item_list_id: a,
                    item_list_name: r,
                    currency: c,
                    items: [
                      {
                        item_id: String((null == t ? void 0 : t.offerId) || ""),
                        item_name: (null == t ? void 0 : t.title) || "",
                        item_category: "eSIM",
                        item_list_id: a,
                        item_list_name: r,
                        index: l,
                        price: s,
                        quantity: 1,
                        data_amount: (null == t ? void 0 : t.unlimited)
                          ? "unlimited"
                          : `${(null == t ? void 0 : t.dataGB) || 0}GB`,
                        duration_days:
                          Number(null == t ? void 0 : t.duration) || 0,
                      },
                    ],
                  });
                }
                logViewItemListEvent() {
                  var t, n;
                  if (
                    !Array.isArray(this.offersFiltered) ||
                    0 === this.offersFiltered.length
                  )
                    return;
                  const e =
                      "region" === this.by
                        ? `region_${this.code || "global"}`
                        : `country_${this.code || ""}`,
                    i =
                      this.name ||
                      (this.code || "").toUpperCase() ||
                      "eSIM Plans",
                    o = (
                      (null ===
                        (n =
                          null === (t = this.offersFiltered[0]) || void 0 === t
                            ? void 0
                            : t.price) || void 0 === n
                        ? void 0
                        : n.currency) || "USD"
                    )
                      .toString()
                      .toUpperCase(),
                    a = this.offersFiltered.map((t, n) => {
                      var o, a, r;
                      return {
                        item_id: String((null == t ? void 0 : t.offerId) || ""),
                        item_name: (null == t ? void 0 : t.title) || "",
                        item_category: "eSIM",
                        item_list_id: e,
                        item_list_name: i,
                        index: n,
                        price: Number(
                          null !==
                            (r =
                              null !==
                                (a =
                                  null === (o = null == t ? void 0 : t.price) ||
                                  void 0 === o
                                    ? void 0
                                    : o.price_after_discount) && void 0 !== a
                                ? a
                                : null == t
                                  ? void 0
                                  : t.final_price) && void 0 !== r
                            ? r
                            : 0,
                        ),
                        quantity: 1,
                        data_amount: (null == t ? void 0 : t.unlimited)
                          ? "unlimited"
                          : `${(null == t ? void 0 : t.dataGB) || 0}GB`,
                        duration_days:
                          Number(null == t ? void 0 : t.duration) || 0,
                      };
                    });
                  this._analyticsService.logFirebaseEvent("view_item_list", {
                    item_list_id: e,
                    item_list_name: i,
                    currency: o,
                    items: a,
                  });
                }
                logContentViewEvent() {
                  (this._analyticsService.logFirebaseEvent(
                    this._analyticsService.FIREBASE_EVENTS.VIEW_ITEM,
                    {
                      currency: "USD",
                      items: [
                        {
                          item_id: this.code || "",
                          item_name: this.name || "",
                          item_category: "eSIM",
                          quantity: 1,
                          destination_type: this.by,
                          destination_code: this.code || "",
                          destination_name: this.name || "",
                        },
                      ],
                    },
                  ),
                    this._analyticsService.logFacebookEvent(
                      this._analyticsService.FACEBOOK_EVENTS.CONTENT_VIEW,
                      {
                        fb_content: this.name || "",
                        fb_content_id: this.code || "",
                        fb_content_type: "eSIM_Plans",
                        destination_type: this.by,
                        destination_code: this.code || "",
                        destination_name: this.name || "",
                        plans_count: this.offers ? this.offers.length : 0,
                      },
                    ));
                }
                showGeneralError() {
                  var t;
                  this.utils.showErrorAlert(
                    (null === (t = this.utils.messages) || void 0 === t
                      ? void 0
                      : t.GENERAL_ERROR) || "Error",
                  );
                }
              }
              return (
                (t.ɵfac = function (n) {
                  return new (n || t)(
                    m.Y36(r.gz),
                    m.Y36(a.SH),
                    m.Y36(a.t4),
                    m.Y36(a.IN),
                    m.Y36(_.F),
                    m.Y36(Z.R),
                    m.Y36(u.sK),
                    m.Y36(h.y),
                  );
                }),
                (t.ɵcmp = m.Xpm({
                  type: t,
                  selectors: [["app-esim-plans"]],
                  decls: 15,
                  vars: 11,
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
                    [1, "header-title", "centered"],
                    [1, "title-line"],
                    ["class", "plans-header", 4, "ngIf"],
                    ["class", "filter-segment-skeleton", 4, "ngIf"],
                    [1, "ion-padding", 3, "scrollEvents", "ionScroll"],
                    ["class", "esims-list", 4, "ngIf"],
                    ["class", "empty-state", 4, "ngIf"],
                    ["class", "plan-footer", 4, "ngIf"],
                    [1, "plans-header"],
                    ["class", "rr-segmented", 3, "--seg-x", 4, "ngIf"],
                    ["class", "countries-cta", 3, "click", 4, "ngIf"],
                    [1, "subtitle"],
                    [1, "rr-segmented"],
                    ["type", "button", 1, "rr-seg-item", 3, "click"],
                    [1, "countries-cta", 3, "click"],
                    [1, "left"],
                    [1, "flag-group"],
                    [4, "ngFor", "ngForOf", "ngForTrackBy"],
                    [1, "label"],
                    [
                      "name",
                      "chevron-forward-outline",
                      "aria-hidden",
                      "true",
                      1,
                      "chev",
                    ],
                    [1, "flag-circle"],
                    [1, "filter-segment-skeleton"],
                    [1, "fs-card"],
                    ["animated", "", 1, "fs-pill"],
                    [1, "esims-list"],
                    [
                      "class",
                      "esim-item skeleton",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [1, "esim-item", "skeleton"],
                    [1, "main-container"],
                    [1, "data"],
                    ["animated", "", 1, "sk-title"],
                    [1, "price-container"],
                    [1, "price"],
                    ["animated", "", 1, "sk-price"],
                    [1, "empty-state"],
                    ["fixed", ""],
                    [1, "ion-justify-content-center", "ion-align-items-center"],
                    ["src", "./../../../assets/imgs/empty_state.svg"],
                    [1, "ion-justify-content-center"],
                    ["class", "description", 4, "ngIf"],
                    [1, "description"],
                    [
                      "class",
                      "esim-item",
                      3,
                      "selected",
                      "click",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [1, "esim-item", 3, "click"],
                    [1, "title"],
                    [1, "days-label"],
                    [1, "separator"],
                    [1, "data-label"],
                    ["class", "original-price-wrapper", 4, "ngIf"],
                    [1, "price-wrapper"],
                    [1, "price", 3, "innerHTML"],
                    ["class", "per-day", 4, "ngIf"],
                    ["class", "selection-extras", 4, "ngIf"],
                    [1, "original-price-wrapper"],
                    [1, "was-label"],
                    [1, "original-price", 3, "innerHTML"],
                    [1, "per-day"],
                    [1, "selection-extras"],
                    [1, "activation-window-pill"],
                    ["name", "time-outline", "aria-hidden", "true"],
                    ["class", "hotspot-pill", 4, "ngIf"],
                    ["class", "countries-pill", 4, "ngIf"],
                    [1, "hotspot-pill"],
                    ["name", "wifi-outline", "aria-hidden", "true"],
                    [1, "countries-pill"],
                    ["name", "globe-outline", "aria-hidden", "true"],
                    [1, "plan-footer"],
                    [1, "footer-inner"],
                    ["type", "button", 1, "details-btn", 3, "click"],
                    ["name", "document-text-outline", "aria-hidden", "true"],
                    [1, "total-row"],
                    [1, "total-value", 3, "innerHTML"],
                    [
                      "expand",
                      "block",
                      1,
                      "rr-btn",
                      "rr-btn--primary",
                      3,
                      "click",
                    ],
                    ["class", "guarantee-inline", 4, "ngIf"],
                    [1, "guarantee-inline"],
                    ["name", "shield-checkmark-outline", "aria-hidden", "true"],
                  ],
                  template: function (t, n) {
                    (1 & t &&
                      (m.TgZ(0, "ion-header", 0),
                      m.TgZ(1, "ion-toolbar"),
                      m.TgZ(2, "ion-buttons", 1),
                      m.TgZ(3, "ion-button", 2),
                      m.NdJ("click", function () {
                        return n.goBack();
                      }),
                      m._UZ(4, "ion-icon", 3),
                      m.qZA(),
                      m.qZA(),
                      m.TgZ(5, "ion-title", 4),
                      m.TgZ(6, "div", 5),
                      m._uU(7),
                      m.qZA(),
                      m.qZA(),
                      m.qZA(),
                      m.YNc(8, I, 6, 5, "div", 6),
                      m.YNc(9, S, 4, 0, "div", 7),
                      m.qZA(),
                      m.TgZ(10, "ion-content", 8),
                      m.NdJ("ionScroll", function (t) {
                        return n.onScroll(t);
                      }),
                      m.YNc(11, L, 2, 3, "div", 9),
                      m.YNc(12, $, 7, 2, "div", 10),
                      m.YNc(13, H, 2, 2, "div", 9),
                      m.qZA(),
                      m.YNc(14, K, 13, 9, "ion-footer", 11)),
                      2 & t &&
                        (m.Q6J("ngClass", m.VKq(9, W, n.scrollHeader)),
                        m.xp6(7),
                        m.Oqu(n.displayTitle),
                        m.xp6(1),
                        m.Q6J(
                          "ngIf",
                          null == n.offers ? null : n.offers.length,
                        ),
                        m.xp6(1),
                        m.Q6J("ngIf", n.isLoading),
                        m.xp6(1),
                        m.Q6J("scrollEvents", !0),
                        m.xp6(1),
                        m.Q6J("ngIf", n.isLoading),
                        m.xp6(1),
                        m.Q6J(
                          "ngIf",
                          !n.isLoading && 0 === n.offersFiltered.length,
                        ),
                        m.xp6(1),
                        m.Q6J(
                          "ngIf",
                          !n.isLoading && n.offersFiltered.length > 0,
                        ),
                        m.xp6(1),
                        m.Q6J("ngIf", n.selectedOffer)));
                  },
                  directives: [
                    a.Gu,
                    i.mk,
                    a.sr,
                    a.Sm,
                    a.YG,
                    a.gu,
                    a.wd,
                    i.O5,
                    a.W2,
                    i.sg,
                    a.CK,
                    a.jY,
                    a.Nd,
                    a.fr,
                  ],
                  pipes: [u.X$],
                  styles: [
                    '@charset "UTF-8";.modal-sheet-small[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-small);height:var(--modal-height-small)}.modal-sheet-small[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-small[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-medium[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-medium);height:var(--modal-height-medium)}.modal-sheet-medium[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-medium[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-large[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-large);height:var(--modal-height-large)}.modal-sheet-large[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-large[_ngcontent-%COMP%]{padding:10px 18px 0}}.sheet-handle[_ngcontent-%COMP%]{width:44px;height:5px;border-radius:9999px;background:#e3e6ef;margin:4px auto 12px;flex-shrink:0;z-index:3}.acf-close[_ngcontent-%COMP%]{position:absolute;right:12px;top:12px;width:30px;height:30px;border-radius:999px;border:0;background:#f3f4f8;box-shadow:0 2px 6px #0f1f440f;display:grid;place-items:center;z-index:4}.acf-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#5e6d8d}.acf-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:2px 2px 0;flex-shrink:0;margin-bottom:.8em}.acf-header[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#6a6cec;background:#f5f6ff;border-radius:10px;padding:6px}.acf-header[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{margin:0;font-size:16px;font-weight:700;color:#1d1f28}.custom-toolbar-searchbar[_ngcontent-%COMP%]{padding-left:0!important;padding-right:0!important}.plans-header[_ngcontent-%COMP%]{margin:1.2em 16px .8em}.plans-header[_ngcontent-%COMP%]   .subtitle[_ngcontent-%COMP%]{margin-top:1.2em;font-size:16px;font-weight:600;color:#3a3a4a}ion-content[_ngcontent-%COMP%]{--background: #FAFAFC}.rr-segmented[_ngcontent-%COMP%], .filter-segment-skeleton[_ngcontent-%COMP%]{margin-left:0;margin-right:0;padding-left:16px;padding-left:var(--ion-padding, 16px);padding-right:16px;padding-right:var(--ion-padding, 16px)}.filter-segment-skeleton[_ngcontent-%COMP%]   .fs-card[_ngcontent-%COMP%]{margin:10px 0 16px}.group-title-skel[_ngcontent-%COMP%]{width:20%}.filter-segment-skeleton[_ngcontent-%COMP%]   .fs-card[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:8px;gap:8px;background:#F6F7FB;border-radius:48px;padding:.4em}.fs-pill[_ngcontent-%COMP%]{flex:1;height:48px;border-radius:32px;display:block}@keyframes fadeUp{0%{opacity:0;transform:translateY(6px)}to{opacity:1;transform:translateY(0)}}.esims-list[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:12px;gap:12px;margin-bottom:32px}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]{position:relative;display:flex;flex-direction:column;animation:fadeUp .25s ease-out;border-radius:14px;background:#ffffff;box-shadow:0 1px 4px #0000000a;transition:all .15s ease-in-out;margin:.3em 0}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]:active{transform:scale(.98)}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .main-container[_ngcontent-%COMP%]{display:flex;border-radius:14px;background:#ffffff;padding:.1em;align-items:center}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .main-container[_ngcontent-%COMP%]   .data[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:8px;gap:8px;padding:16px}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .main-container[_ngcontent-%COMP%]   .data[_ngcontent-%COMP%]   .title[_ngcontent-%COMP%]{font-size:16px;font-weight:600;color:#1d1f28;letter-spacing:.1px}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .main-container[_ngcontent-%COMP%]   .data[_ngcontent-%COMP%]   .title[_ngcontent-%COMP%]   .separator[_ngcontent-%COMP%]{margin:0 .2em;font-weight:400;color:#455876;font-size:13px}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .main-container[_ngcontent-%COMP%]   .data[_ngcontent-%COMP%]   .title[_ngcontent-%COMP%]   .data-label[_ngcontent-%COMP%]{font-weight:400;color:#455876;font-size:13px}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .main-container[_ngcontent-%COMP%]   .data[_ngcontent-%COMP%]   .subtitle[_ngcontent-%COMP%]{font-size:12px;color:#3a4056;opacity:.9}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .main-container[_ngcontent-%COMP%]   .data[_ngcontent-%COMP%]   .label[_ngcontent-%COMP%]{font-size:small;font-weight:400}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .main-container[_ngcontent-%COMP%]   .price-container[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:flex-end;margin-left:auto;margin-right:1em;grid-gap:2px;gap:2px}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .main-container[_ngcontent-%COMP%]   .price-container[_ngcontent-%COMP%]   .original-price-wrapper[_ngcontent-%COMP%]{display:flex;align-items:baseline;grid-gap:4px;gap:4px}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .main-container[_ngcontent-%COMP%]   .price-container[_ngcontent-%COMP%]   .original-price-wrapper[_ngcontent-%COMP%]   .was-label[_ngcontent-%COMP%]{font-size:11px;font-weight:400;color:#8b8d9e;letter-spacing:.1px}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .main-container[_ngcontent-%COMP%]   .price-container[_ngcontent-%COMP%]   .original-price-wrapper[_ngcontent-%COMP%]   .original-price[_ngcontent-%COMP%]{font-size:12px;font-weight:500;color:#8b8d9e;text-decoration:line-through;letter-spacing:.1px}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .main-container[_ngcontent-%COMP%]   .price-container[_ngcontent-%COMP%]   .price-wrapper[_ngcontent-%COMP%]{display:flex;align-items:baseline;grid-gap:4px;gap:4px}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .main-container[_ngcontent-%COMP%]   .price-container[_ngcontent-%COMP%]   .price-wrapper[_ngcontent-%COMP%]   .price[_ngcontent-%COMP%]{font-size:14px;font-weight:600;color:#6a6cec;letter-spacing:.2px;white-space:nowrap}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .main-container[_ngcontent-%COMP%]   .price-container[_ngcontent-%COMP%]   .price-wrapper[_ngcontent-%COMP%]   .currency[_ngcontent-%COMP%]{color:#6a6cec;font-size:12px;font-weight:400;opacity:.8}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .main-container[_ngcontent-%COMP%]   .price-container[_ngcontent-%COMP%]   .per-day[_ngcontent-%COMP%]{font-size:11px;font-weight:500;color:#8b8d9e;letter-spacing:.1px;margin-top:2px;white-space:nowrap}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .selection-extras[_ngcontent-%COMP%]{display:flex;flex-wrap:wrap;align-items:center;grid-gap:8px;gap:8px;padding:0 16px 14px}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .selection-extras[_ngcontent-%COMP%]   .activation-window-pill[_ngcontent-%COMP%], .esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .selection-extras[_ngcontent-%COMP%]   .hotspot-pill[_ngcontent-%COMP%], .esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .selection-extras[_ngcontent-%COMP%]   .countries-pill[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:5px;gap:5px;padding:4px 10px;border-radius:999px;font-size:11px;font-weight:600;letter-spacing:.1px}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .selection-extras[_ngcontent-%COMP%]   .activation-window-pill[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%], .esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .selection-extras[_ngcontent-%COMP%]   .hotspot-pill[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%], .esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .selection-extras[_ngcontent-%COMP%]   .countries-pill[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:13px}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .selection-extras[_ngcontent-%COMP%]   .activation-window-pill[_ngcontent-%COMP%]{background:#ECFDF5;color:#047857}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .selection-extras[_ngcontent-%COMP%]   .hotspot-pill[_ngcontent-%COMP%]{background:#EEF2FF;color:#4338ca}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .selection-extras[_ngcontent-%COMP%]   .countries-pill[_ngcontent-%COMP%]{background:#FFF7ED;color:#c2410c}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .info-container[_ngcontent-%COMP%]{margin:1em 0 0;padding:0 16px;display:flex;justify-content:space-between}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .info-container[_ngcontent-%COMP%]   .speeds[_ngcontent-%COMP%]{display:flex;grid-gap:6px;gap:6px;font-size:smaller;font-weight:600;white-space:nowrap}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .info-container[_ngcontent-%COMP%]   .speeds[_ngcontent-%COMP%]   .speed-text[_ngcontent-%COMP%]{font-weight:500}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .info-container[_ngcontent-%COMP%]   .speeds[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:1.3em}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .info-container[_ngcontent-%COMP%]   .details[_ngcontent-%COMP%]{display:flex;grid-gap:6px;gap:6px;font-weight:400;color:#6a6cec;font-size:small;text-decoration:none;margin:0 0 16px}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .info-container[_ngcontent-%COMP%]   .details[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{position:relative;top:.1em}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .info-message[_ngcontent-%COMP%], .esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .included-countries[_ngcontent-%COMP%]{display:inline-flex;grid-gap:8px;gap:8px;align-items:flex-start;margin:0 0 1em;padding:0 16px;font-size:13px}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .info-message[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%], .esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .included-countries[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:1.3em}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .included-countries[_ngcontent-%COMP%]   a[_ngcontent-%COMP%]{display:flex;align-items:center;text-decoration:none;font-size:13px}.esims-list[_ngcontent-%COMP%]   .esim-item[_ngcontent-%COMP%]   .included-countries[_ngcontent-%COMP%]   a[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{margin-right:.2em}.esims-list[_ngcontent-%COMP%]   .esim-btn-container[_ngcontent-%COMP%]{width:100%;display:flex;justify-content:center}.esims-list[_ngcontent-%COMP%]   .esim-btn-container[_ngcontent-%COMP%]   ion-button[_ngcontent-%COMP%]{position:absolute;bottom:-1em}.esim-item.skeleton[_ngcontent-%COMP%]{background:#fff}.esim-item.skeleton[_ngcontent-%COMP%]   .main-container[_ngcontent-%COMP%]{background:linear-gradient(0deg,#fff,#fff);border-radius:16px 16px 0 0}.sk-title[_ngcontent-%COMP%]{width:110px;height:18px;border-radius:8px;display:block;margin-bottom:8px}.sk-line[_ngcontent-%COMP%]{width:220px;height:12px;border-radius:8px;display:block}.sk-price[_ngcontent-%COMP%]{width:80px;height:18px;border-radius:8px;display:block;margin-right:8px}.sk-chip[_ngcontent-%COMP%]{width:120px;height:14px;border-radius:10px;display:block}.sk-link[_ngcontent-%COMP%]{width:90px;height:14px;border-radius:8px;display:block}.sk-msg[_ngcontent-%COMP%]{width:80%;height:12px;border-radius:8px;display:block}.esim-item.skeleton[_ngcontent-%COMP%]   .esim-btn-container[_ngcontent-%COMP%]   ion-skeleton-text.sk-btn[_ngcontent-%COMP%]{position:static;width:60%;height:44px;border-radius:9999px;display:block}.icon-white[_ngcontent-%COMP%]{width:22px;height:22px;margin-right:6px;filter:brightness(0) invert(1)}.empty-state[_ngcontent-%COMP%]{position:absolute;top:50%;left:50%;transform:translate(-50%,-50%);width:100%;text-align:center}.empty-state[_ngcontent-%COMP%]   ion-grid[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:center;justify-content:center}.empty-state[_ngcontent-%COMP%]   img[_ngcontent-%COMP%]{max-width:180px;margin-bottom:16px;opacity:.85}.empty-state[_ngcontent-%COMP%]   .description[_ngcontent-%COMP%]{font-size:15px;color:var(--ion-color-dark)}.group-title[_ngcontent-%COMP%]{color:#595b6e;font-weight:600;font-size:14px;letter-spacing:.1px;margin-top:1.2em}.esim-item.selected[_ngcontent-%COMP%]{outline:2px solid #6a6cec;outline-offset:0;border-radius:14px;box-shadow:0 4px 14px #6a6cec40;transform:translateY(-1px);transition:all .2s ease}.info-row.inline[_ngcontent-%COMP%] + .info-row.inline[_ngcontent-%COMP%]{position:relative}.info-row.inline[_ngcontent-%COMP%] + .info-row.inline[_ngcontent-%COMP%]:before{content:"";position:absolute;left:-5px;top:6px;bottom:6px;width:1px;background:#EDEEF6}ion-header[_ngcontent-%COMP%]{background:#FAFAFC}ion-header[_ngcontent-%COMP%]   .header-title.centered[_ngcontent-%COMP%]{position:absolute;left:0;right:0;top:0;height:100%;display:flex;flex-direction:column;align-items:center;justify-content:center;grid-gap:10px;gap:10px;text-align:center;pointer-events:auto}ion-header[_ngcontent-%COMP%]   .header-title.centered[_ngcontent-%COMP%]   .title-line[_ngcontent-%COMP%]{font-weight:700}.countries-cta[_ngcontent-%COMP%]{margin-top:20px;display:flex;align-items:center;justify-content:space-between;padding:8px 12px;border-radius:12px;background:#FFFFFF;border:1px solid #E3E4ED;box-shadow:0 .5px 1px #0000000a;transition:background .15s ease,transform .1s ease,box-shadow .2s ease;animation:fadeInUp .45s cubic-bezier(.22,.61,.36,1)}.countries-cta[_ngcontent-%COMP%]:hover{background:#f7f7ff;box-shadow:0 3px 10px #6a6cec14}.countries-cta[_ngcontent-%COMP%]:active{background:#ECECF5;box-shadow:inset 0 0 0 100vmax #00000005}.countries-cta[_ngcontent-%COMP%]   .left[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:12px;gap:12px;flex:1;overflow:hidden}.countries-cta[_ngcontent-%COMP%]   .label[_ngcontent-%COMP%]{font-size:14px;color:#242533;font-weight:500;letter-spacing:.1px}.countries-cta[_ngcontent-%COMP%]   .label[_ngcontent-%COMP%]   span[_ngcontent-%COMP%]{font-weight:700;color:#1d1f28}.countries-cta[_ngcontent-%COMP%]   .chev[_ngcontent-%COMP%]{font-size:18px;color:#6a6cec;flex-shrink:0}.flag-group[_ngcontent-%COMP%]{display:flex;flex-direction:row;align-items:center;justify-content:flex-start;grid-gap:0;gap:0;flex-wrap:nowrap;overflow:hidden;flex-shrink:0}.flag-circle[_ngcontent-%COMP%]{display:inline-flex;align-items:center;justify-content:center;width:24px;height:24px;border-radius:50%;background:#ffffff;border:1.5px solid #F7F7FA;box-shadow:0 1px 2px #0000000d;font-size:15px;line-height:1;flex:0 0 auto;transition:transform .15s ease,background .15s ease;transform:translateY(.5px);margin-left:-8px;position:relative;z-index:1}.flag-circle[_ngcontent-%COMP%]:active{transform:scale(1.1);background:#eef0fd}.flag-circle[_ngcontent-%COMP%]:first-child{margin-left:0}.flag-group[_ngcontent-%COMP%] > *[_ngcontent-%COMP%]{display:inline-flex!important}@keyframes fadeInUp{0%{opacity:0;transform:translateY(10px)}to{opacity:1;transform:translateY(0)}}.cards-section[_ngcontent-%COMP%]{margin-top:1.6em}.plan-footer[_ngcontent-%COMP%]{background:#ffffff;box-shadow:0 -2px 14px #0000000f;will-change:transform,opacity}.plan-footer[_ngcontent-%COMP%]:before{content:none}.plan-footer[_ngcontent-%COMP%]   .footer-inner[_ngcontent-%COMP%]{padding:5px 5px calc(14px + env(safe-area-inset-bottom));display:flex;flex-direction:column;grid-gap:12px;gap:12px}.plan-footer[_ngcontent-%COMP%]   .details-btn[_ngcontent-%COMP%]{align-self:stretch;display:inline-flex;align-items:center;justify-content:center;grid-gap:8px;gap:8px;background:#ffffff;border:1px solid #E2E4F0;border-radius:999px;padding:12px 18px;font-size:14px;font-weight:600;color:#1d1f28;transition:background .15s ease,border-color .15s ease,opacity .15s ease}.plan-footer[_ngcontent-%COMP%]   .details-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#6a6cec}.plan-footer[_ngcontent-%COMP%]   .details-btn[_ngcontent-%COMP%]:active{background:#F4F5FB}.plan-footer[_ngcontent-%COMP%]   .details-btn[disabled][_ngcontent-%COMP%]{opacity:.5;pointer-events:none}.plan-footer[_ngcontent-%COMP%]   .compatibility-disclaimer[_ngcontent-%COMP%]{margin:0;font-size:12px;line-height:1.4;color:#6b7280;text-align:center}.plan-footer[_ngcontent-%COMP%]   .total-row[_ngcontent-%COMP%]{display:flex;align-items:baseline;justify-content:center;padding-top:4px}.plan-footer[_ngcontent-%COMP%]   .total-row[_ngcontent-%COMP%]   .total-value[_ngcontent-%COMP%]{font-size:18px;font-weight:700;color:#1d1f28}.plan-footer[_ngcontent-%COMP%]   .guarantee-inline[_ngcontent-%COMP%]{margin-top:4px;top:16px;position:relative;display:flex;align-items:center;justify-content:center;grid-gap:6px;gap:6px;padding:0 8px;font-size:12px;line-height:1.4;color:#6b7280;text-align:center}.plan-footer[_ngcontent-%COMP%]   .guarantee-inline[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:14px;color:#6b7280;flex-shrink:0;align-self:center;display:block;line-height:1}.plan-footer[_ngcontent-%COMP%]   .guarantee-inline[_ngcontent-%COMP%]   span[_ngcontent-%COMP%]{align-self:center}.plan-footer[_ngcontent-%COMP%]   ion-button.rr-btn[_ngcontent-%COMP%]{margin:0}',
                  ],
                  data: {
                    animation: [
                      (0, s.X$)("footerSlide", [
                        (0, s.eR)(":enter", [
                          (0, s.oB)({
                            opacity: 0,
                            transform: "translateY(16px)",
                          }),
                          (0, s.jt)(
                            "220ms ease-out",
                            (0, s.oB)({
                              opacity: 1,
                              transform: "translateY(0)",
                            }),
                          ),
                        ]),
                        (0, s.eR)(":leave", [
                          (0, s.jt)(
                            "200ms ease-in",
                            (0, s.oB)({
                              opacity: 0,
                              transform: "translateY(16px)",
                            }),
                          ),
                        ]),
                      ]),
                    ],
                  },
                })),
                t
              );
            })(),
          },
        ];
      let tt = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = m.oAB({ type: t })),
          (t.ɵinj = m.cJS({ imports: [[r.Bz.forChild(X)], r.Bz] })),
          t
        );
      })();
      var nt = e(43727),
        et = e(1588),
        it = e(26995),
        ot = e(87329);
      let at = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = m.oAB({ type: t })),
          (t.ɵinj = m.cJS({
            imports: [
              [
                i.ez,
                o.u5,
                u.aw,
                a.Pc,
                it.EsimCompatibilityModalPageModule,
                ot.U,
              ],
            ],
          })),
          t
        );
      })();
      var rt = e(34155);
      let lt = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = m.oAB({ type: t })),
          (t.ɵinj = m.cJS({
            imports: [
              [
                i.ez,
                o.u5,
                a.Pc,
                tt,
                nt.G,
                et.AddContactPageModule,
                u.aw,
                at,
                rt.EsimCountriesListModalPageModule,
              ],
            ],
          })),
          t
        );
      })();
    },
  },
]);
