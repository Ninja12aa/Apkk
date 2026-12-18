"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [4301],
  {
    99656: function (n, t, e) {
      e.d(t, {
        W: function () {
          return o;
        },
      });
      var i = e(88720);
      let o = (() => {
        class n {
          transform(n) {
            return n
              ? n
                  .toUpperCase()
                  .replace(/./g, (n) =>
                    String.fromCodePoint(127397 + n.charCodeAt(0)),
                  )
              : "";
          }
        }
        return (
          (n.ɵfac = function (t) {
            return new (t || n)();
          }),
          (n.ɵpipe = i.Yjl({ name: "flagEmoji", type: n, pure: !0 })),
          n
        );
      })();
    },
    14301: function (n, t, e) {
      (e.r(t),
        e.d(t, {
          EsimHistoryPageModule: function () {
            return cn;
          },
        }));
      var i = e(38583),
        o = e(3679),
        a = e(94490),
        r = e(34481),
        l = e(97582),
        s = e(79765),
        c = e(46782),
        p = e(85650),
        g = e(96537),
        d = e(74452),
        m = e(88720),
        u = e(5469),
        f = e(88270),
        x = e(14077);
      function h(n, t) {
        if (
          (1 & n &&
            (m.TgZ(0, "div", 25),
            m.TgZ(1, "div", 26),
            m._UZ(2, "div", 27),
            m.qZA(),
            m.qZA()),
          2 & n)
        ) {
          const n = m.oxw().ngIf;
          (m.xp6(2),
            m.Q6J(
              "innerHTML",
              null == n || null == n.price ? null : n.price.display_price,
              m.oJD,
            ));
        }
      }
      function _(n, t) {
        if (
          (1 & n &&
            (m.TgZ(0, "div", 17),
            m.TgZ(1, "div", 18),
            m.TgZ(2, "span", 19),
            m._uU(3, "Plan"),
            m.qZA(),
            m.TgZ(4, "h3", 20),
            m.TgZ(5, "span", 21),
            m._uU(6),
            m.qZA(),
            m.TgZ(7, "span", 22),
            m._uU(8, "/"),
            m.qZA(),
            m.TgZ(9, "span", 23),
            m._uU(10),
            m.qZA(),
            m.qZA(),
            m.qZA(),
            m.YNc(11, h, 3, 1, "div", 24),
            m.qZA()),
          2 & n)
        ) {
          const n = t.ngIf,
            e = m.oxw();
          (m.xp6(6),
            m.Oqu(e.getPlanLeftLabel(n)),
            m.xp6(4),
            m.Oqu(e.getPlanRightLabel(n)),
            m.xp6(1),
            m.Q6J(
              "ngIf",
              null == n || null == n.price ? null : n.price.display_price,
            ));
        }
      }
      function b(n, t) {
        if (1 & n) {
          const n = m.EpF();
          (m.TgZ(0, "app-esim-info-row", 28),
            m.NdJ("copy", function (t) {
              return (m.CHM(n), m.oxw().copyIccid(t));
            }),
            m.ALo(1, "translate"),
            m.qZA());
        }
        if (2 & n) {
          const n = m.oxw();
          m.Q6J("label", m.lcZ(1, 4, "esim_history.iccid_label"))(
            "value",
            n.esim.iccid,
          )("monoValue", !0)("copyable", !0);
        }
      }
      function C(n, t) {
        if (1 & n) {
          const n = m.EpF();
          (m.TgZ(0, "button", 10),
            m.NdJ("click", function () {
              return (m.CHM(n), m.oxw().setDetailTab("terms"));
            }),
            m._uU(1),
            m.ALo(2, "translate"),
            m.qZA());
        }
        if (2 & n) {
          const n = m.oxw();
          (m.ekj("active", "terms" === n.detailTab),
            m.xp6(1),
            m.hij(" ", m.lcZ(2, 3, "esim_history.terms_tab"), " "));
        }
      }
      function O(n, t) {
        1 & n && m._UZ(0, "ion-icon", 43);
      }
      function M(n, t) {
        if (1 & n) {
          const n = m.EpF();
          (m.TgZ(0, "div", 35),
            m.NdJ("click", function () {
              m.CHM(n);
              const t = m.oxw(2).ngIf,
                e = m.oxw(2);
              return e.onCoverageClick(e.esim, t);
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
            m.YNc(9, O, 1, 0, "ion-icon", 42),
            m.qZA(),
            m.qZA(),
            m.qZA());
        }
        if (2 & n) {
          const n = m.oxw().$implicit,
            t = m.oxw().ngIf,
            e = m.oxw(2);
          (m.ekj("clickable", e.isRegionalOffer(t)),
            m.xp6(2),
            m.Q6J("name", n.icon),
            m.xp6(3),
            m.Oqu(n.label),
            m.xp6(3),
            m.Oqu(e.getCoverageDisplay(e.esim, t)),
            m.xp6(1),
            m.Q6J("ngIf", e.isRegionalOffer(t)));
        }
      }
      function P(n, t) {
        if ((1 & n && m._UZ(0, "app-esim-info-row", 44), 2 & n)) {
          const n = m.oxw().$implicit;
          m.Q6J("iconName", n.icon)("label", n.label)("value", n.text)(
            "subtext",
            n.subtext ? "(" + n.subtext + ")" : null,
          );
        }
      }
      function y(n, t) {
        if (
          (1 & n &&
            (m.ynx(0),
            m.YNc(1, M, 10, 6, "div", 33),
            m.YNc(2, P, 1, 4, "app-esim-info-row", 34),
            m.BQk()),
          2 & n)
        ) {
          const n = t.$implicit,
            e = m.oxw(3);
          (m.xp6(1),
            m.Q6J("ngIf", e.isCoverageFeature(n)),
            m.xp6(1),
            m.Q6J("ngIf", !e.isCoverageFeature(n)));
        }
      }
      function v(n, t) {
        if (
          (1 & n &&
            (m.ynx(0),
            m.TgZ(1, "div", 31),
            m.YNc(2, y, 3, 2, "ng-container", 32),
            m.qZA(),
            m.BQk()),
          2 & n)
        ) {
          const n = t.ngIf,
            e = m.oxw(2);
          (m.xp6(2),
            m.Q6J("ngForOf", null == n ? null : n.features)(
              "ngForTrackBy",
              e.trackByIndex,
            ));
        }
      }
      function w(n, t) {
        if (
          (1 & n &&
            (m.TgZ(0, "div", 29),
            m.YNc(1, v, 3, 2, "ng-container", 30),
            m.qZA()),
          2 & n)
        ) {
          const n = m.oxw();
          (m.xp6(1),
            m.Q6J("ngIf", null == n.esim ? null : n.esim.esim_product_info));
        }
      }
      function k(n, t) {
        1 & n && m._UZ(0, "div", 53);
      }
      function Z(n, t) {
        if (
          (1 & n &&
            (m.ynx(0),
            m.TgZ(1, "div", 47),
            m.TgZ(2, "div", 48),
            m._UZ(3, "ion-icon", 49),
            m.TgZ(4, "div", 50),
            m._uU(5),
            m.qZA(),
            m.qZA(),
            m.TgZ(6, "p", 51),
            m._uU(7),
            m.qZA(),
            m.qZA(),
            m.YNc(8, k, 1, 0, "div", 52),
            m.BQk()),
          2 & n)
        ) {
          const n = t.ngIf,
            e = m.oxw(2);
          (m.xp6(5),
            m.Oqu(
              (null == e.esim || null == e.esim.refund_policy
                ? null
                : e.esim.refund_policy.badge) ||
                (null == e.esim || null == e.esim.esim_product_info
                  ? null
                  : e.esim.esim_product_info.guarantee_badge),
            ),
            m.xp6(2),
            m.Oqu(n),
            m.xp6(1),
            m.Q6J(
              "ngIf",
              null == e.esim || null == e.esim.terms
                ? null
                : e.esim.terms.length,
            ));
        }
      }
      function F(n, t) {
        1 & n && m._UZ(0, "div", 53);
      }
      function A(n, t) {
        if (
          (1 & n &&
            (m.ynx(0),
            m.TgZ(1, "div", 47),
            m.TgZ(2, "div", 48),
            m._UZ(3, "ion-icon", 54),
            m.TgZ(4, "div", 50),
            m._uU(5),
            m.qZA(),
            m.qZA(),
            m.TgZ(6, "p", 51),
            m._uU(7),
            m.qZA(),
            m.qZA(),
            m.YNc(8, F, 1, 0, "div", 52),
            m.BQk()),
          2 & n)
        ) {
          const n = t.$implicit,
            e = t.last;
          (m.xp6(3),
            m.Q6J(
              "name",
              (null == n ? null : n.icon) || "information-circle-outline",
            ),
            m.xp6(2),
            m.Oqu(null == n ? null : n.title),
            m.xp6(2),
            m.Oqu(null == n ? null : n.text),
            m.xp6(1),
            m.Q6J("ngIf", !e));
        }
      }
      function T(n, t) {
        if (
          (1 & n &&
            (m.TgZ(0, "div", 45),
            m.TgZ(1, "div", 46),
            m.YNc(2, Z, 9, 3, "ng-container", 30),
            m.YNc(3, A, 9, 4, "ng-container", 32),
            m.qZA(),
            m.qZA()),
          2 & n)
        ) {
          const n = m.oxw();
          (m.xp6(2),
            m.Q6J(
              "ngIf",
              (null == n.esim || null == n.esim.refund_policy
                ? null
                : n.esim.refund_policy.summary) ||
                (null == n.esim || null == n.esim.esim_product_info
                  ? null
                  : n.esim.esim_product_info.refund_policy_summary),
            ),
            m.xp6(1),
            m.Q6J("ngForOf", null == n.esim ? null : n.esim.terms)(
              "ngForTrackBy",
              n.trackByIndex,
            ));
        }
      }
      let E = (() => {
        class n {
          constructor(n, t, e, i) {
            ((this.modalCtrl = n),
              (this.translate = t),
              (this.utils = e),
              (this.cdr = i),
              (this.esim = null),
              (this.canInstall = !1),
              (this.detailTab = "plan"));
          }
          setDetailTab(n) {
            this.detailTab !== n &&
              ((this.detailTab = n), this.cdr.markForCheck());
          }
          dismiss(n) {
            this.modalCtrl.dismiss({ action: n || "close" });
          }
          onInstallClick() {
            !this.canInstall || this.dismiss("install");
          }
          isCoverageFeature(n) {
            if (!n) return !1;
            if (
              "coverage" ===
              String((null == n ? void 0 : n.key) || "").toLowerCase()
            )
              return !0;
            const t = String((null == n ? void 0 : n.icon) || "").toLowerCase();
            return (
              t.includes("location") || t.includes("globe") || t.includes("pin")
            );
          }
          isRegionalOffer(n) {
            const t = String((null == n ? void 0 : n.country) || "")
              .trim()
              .toUpperCase();
            return !t || "GLOBAL" === t;
          }
          getPlanLeftLabel(n) {
            if (!n) return "";
            if (n.unlimited) {
              const t = Number(n.duration) || 0;
              return `${t} ${this.translate.instant(1 === t ? "esim_plans_page.day_singular" : "esim_plans_page.days_plural")}`;
            }
            return n.title || "";
          }
          getPlanRightLabel(n) {
            if (!n) return "";
            if (n.unlimited)
              return (
                n.title || this.translate.instant("esim_plans_page.unlimited")
              );
            const t = Number(n.duration) || 0;
            return `${t} ${this.translate.instant(1 === t ? "esim_plans_page.day_singular" : "esim_plans_page.days_plural")}`;
          }
          getCoverageDisplay(n, t) {
            if (!this.isRegionalOffer(t) && (null == t ? void 0 : t.country))
              return this.utils.countryDisplayName(
                String(t.country),
                this.translate.currentLang || "en",
              );
            const e = Array.isArray(null == n ? void 0 : n.roaming)
                ? n.roaming.length
                : 0,
              i = (null == t ? void 0 : t.region) || "Global";
            return e
              ? `${i} (${e} ${this.translate.instant("esim_plans_page.countries").toLowerCase()})`
              : i;
          }
          onCoverageClick(n, t) {
            return (0, l.mG)(this, void 0, void 0, function* () {
              if (!this.isRegionalOffer(t)) return;
              const e = Array.isArray(null == n ? void 0 : n.roaming)
                  ? n.roaming
                  : [],
                i = this.translate.currentLang || "en",
                o = e
                  .map((n) => (null == n ? void 0 : n.iso))
                  .filter(Boolean)
                  .map((n) => ({
                    code: n,
                    name: this.utils.countryDisplayName(n, i),
                  }))
                  .sort((n, t) =>
                    n.name.localeCompare(t.name, i, { sensitivity: "base" }),
                  );
              yield (yield this.modalCtrl.create({
                component: g.o,
                componentProps: {
                  modalTitle: this.translate.instant(
                    "esim_plans_page.countries",
                  ),
                  modalSubtitle: `${o.length} ${this.translate.instant("esim_plans_page.countries")}`,
                  countryList: o,
                },
                cssClass: "add-card-sheet custom-transparent-modal",
              })).present();
            });
          }
          copyIccid(n) {
            var t;
            return (0, l.mG)(this, void 0, void 0, function* () {
              if (n)
                try {
                  try {
                    yield d.T.write({ string: n });
                  } catch (e) {
                    (null ===
                      (t = null == navigator ? void 0 : navigator.clipboard) ||
                    void 0 === t
                      ? void 0
                      : t.writeText) &&
                      (yield navigator.clipboard.writeText(n));
                  }
                  yield this.utils.showToast(
                    "bottom",
                    this.translate.instant("utils_service.pin_copied"),
                    [],
                    1600,
                  );
                } catch (e) {}
            });
          }
          trackByIndex(n) {
            return n;
          }
        }
        return (
          (n.ɵfac = function (t) {
            return new (t || n)(
              m.Y36(a.IN),
              m.Y36(u.sK),
              m.Y36(f.F),
              m.Y36(m.sBO),
            );
          }),
          (n.ɵcmp = m.Xpm({
            type: n,
            selectors: [["app-esim-history-details-modal"]],
            inputs: { esim: "esim", canInstall: "canInstall" },
            decls: 21,
            vars: 14,
            consts: [
              ["fullscreen", ""],
              [
                1,
                "esim-history-details-sheet",
                "modal-sheet-large",
                "plan-info-block",
              ],
              ["aria-hidden", "true", 1, "sheet-handle"],
              [1, "acf-close", 3, "click"],
              ["name", "close-outline"],
              ["class", "acf-header", 4, "ngIf"],
              [1, "acf-scroll"],
              [1, "acf-body"],
              [
                "layout",
                "stacked",
                "iconName",
                "qr-code-outline",
                3,
                "label",
                "value",
                "monoValue",
                "copyable",
                "copy",
                4,
                "ngIf",
              ],
              [1, "plan-sheet__tabs"],
              ["type", "button", 1, "plan-sheet__tab", 3, "click"],
              [
                "type",
                "button",
                "class",
                "plan-sheet__tab",
                3,
                "active",
                "click",
                4,
                "ngIf",
              ],
              ["class", "plan-sheet__tab-panel", 4, "ngIf"],
              ["class", "plan-sheet__tab-panel terms-panel", 4, "ngIf"],
              [1, "ehd-footer"],
              [
                "expand",
                "block",
                1,
                "rr-btn",
                "rr-btn--primary",
                3,
                "disabled",
                "click",
              ],
              ["slot", "end", "name", "download-outline"],
              [1, "acf-header"],
              [1, "plan-sheet__name-container"],
              [1, "hint"],
              [1, "plan-sheet__name"],
              [1, "days-label"],
              [1, "separator"],
              [1, "data-label"],
              ["class", "plan-sheet__price-container", 4, "ngIf"],
              [1, "plan-sheet__price-container"],
              [1, "price-wrapper"],
              [1, "plan-sheet__price", 3, "innerHTML"],
              [
                "layout",
                "stacked",
                "iconName",
                "qr-code-outline",
                3,
                "label",
                "value",
                "monoValue",
                "copyable",
                "copy",
              ],
              [1, "plan-sheet__tab-panel"],
              [4, "ngIf"],
              [1, "plan-sheet__features"],
              [4, "ngFor", "ngForOf", "ngForTrackBy"],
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
              [1, "plan-sheet__tab-panel", "terms-panel"],
              [1, "terms-list"],
              [1, "term-item"],
              [1, "term-header"],
              ["name", "shield-checkmark-outline", 1, "term-icon"],
              [1, "term-title"],
              [1, "term-text"],
              ["class", "term-divider", 4, "ngIf"],
              [1, "term-divider"],
              [1, "term-icon", 3, "name"],
            ],
            template: function (n, t) {
              (1 & n &&
                (m.TgZ(0, "ion-content", 0),
                m.TgZ(1, "div", 1),
                m._UZ(2, "div", 2),
                m.TgZ(3, "button", 3),
                m.NdJ("click", function () {
                  return t.dismiss("close");
                }),
                m._UZ(4, "ion-icon", 4),
                m.qZA(),
                m.YNc(5, _, 12, 3, "div", 5),
                m.TgZ(6, "div", 6),
                m.TgZ(7, "div", 7),
                m.YNc(8, b, 2, 6, "app-esim-info-row", 8),
                m.TgZ(9, "div", 9),
                m.TgZ(10, "button", 10),
                m.NdJ("click", function () {
                  return t.setDetailTab("plan");
                }),
                m._uU(11),
                m.ALo(12, "translate"),
                m.qZA(),
                m.YNc(13, C, 3, 5, "button", 11),
                m.qZA(),
                m.YNc(14, w, 2, 1, "div", 12),
                m.YNc(15, T, 4, 3, "div", 13),
                m.qZA(),
                m.qZA(),
                m.qZA(),
                m.qZA(),
                m.TgZ(16, "ion-footer", 14),
                m.TgZ(17, "ion-button", 15),
                m.NdJ("click", function () {
                  return t.onInstallClick();
                }),
                m._uU(18),
                m.ALo(19, "translate"),
                m._UZ(20, "ion-icon", 16),
                m.qZA(),
                m.qZA()),
                2 & n &&
                  (m.xp6(5),
                  m.Q6J(
                    "ngIf",
                    null == t.esim ? null : t.esim.esim_product_info,
                  ),
                  m.xp6(3),
                  m.Q6J("ngIf", null == t.esim ? null : t.esim.iccid),
                  m.xp6(2),
                  m.ekj("active", "plan" === t.detailTab),
                  m.xp6(1),
                  m.hij(
                    " ",
                    m.lcZ(12, 10, "esim_history.plan_details_tab"),
                    " ",
                  ),
                  m.xp6(2),
                  m.Q6J(
                    "ngIf",
                    (null == t.esim || null == t.esim.terms
                      ? null
                      : t.esim.terms.length) ||
                      (null == t.esim || null == t.esim.refund_policy
                        ? null
                        : t.esim.refund_policy.summary) ||
                      (null == t.esim || null == t.esim.esim_product_info
                        ? null
                        : t.esim.esim_product_info.refund_policy_summary),
                  ),
                  m.xp6(1),
                  m.Q6J("ngIf", "plan" === t.detailTab),
                  m.xp6(1),
                  m.Q6J(
                    "ngIf",
                    "terms" === t.detailTab &&
                      ((null == t.esim || null == t.esim.terms
                        ? null
                        : t.esim.terms.length) ||
                        (null == t.esim || null == t.esim.refund_policy
                          ? null
                          : t.esim.refund_policy.summary) ||
                        (null == t.esim || null == t.esim.esim_product_info
                          ? null
                          : t.esim.esim_product_info.refund_policy_summary)),
                  ),
                  m.xp6(2),
                  m.Q6J("disabled", !t.canInstall),
                  m.xp6(1),
                  m.hij(" ", m.lcZ(19, 12, "esim_history.install_esim"), " ")));
            },
            directives: [a.W2, a.gu, i.O5, a.fr, a.YG, x.W, i.sg],
            pipes: [u.X$],
            styles: [
              '@charset "UTF-8";.modal-sheet-small[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-small);height:var(--modal-height-small)}.modal-sheet-small[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-small[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-medium[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-medium);height:var(--modal-height-medium)}.modal-sheet-medium[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-medium[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-large[_ngcontent-%COMP%], .esim-history-details-sheet[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-large);height:var(--modal-height-large)}.modal-sheet-large[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .esim-history-details-sheet[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .esim-history-details-sheet[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .esim-history-details-sheet[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%], .esim-history-details-sheet[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-large[_ngcontent-%COMP%], .esim-history-details-sheet[_ngcontent-%COMP%]{padding:10px 18px 0}}.sheet-handle[_ngcontent-%COMP%]{width:44px;height:5px;border-radius:9999px;background:#e3e6ef;margin:4px auto 12px;flex-shrink:0;z-index:3}.acf-close[_ngcontent-%COMP%]{position:absolute;right:12px;top:12px;width:30px;height:30px;border-radius:999px;border:0;background:#f3f4f8;box-shadow:0 2px 6px #0f1f440f;display:grid;place-items:center;z-index:4}.acf-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#5e6d8d}.acf-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:2px 2px 0;flex-shrink:0;margin-bottom:.8em}.acf-header[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#6a6cec;background:#f5f6ff;border-radius:10px;padding:6px}.acf-header[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{margin:0;font-size:16px;font-weight:700;color:#1d1f28}.custom-toolbar-searchbar[_ngcontent-%COMP%]{padding-left:0!important;padding-right:0!important}.plan-info-block[_ngcontent-%COMP%]   .acf-header[_ngcontent-%COMP%]{margin-bottom:0;justify-content:space-between;align-items:center;grid-gap:12px;gap:12px;padding:1.5em 0 1.2em}.plan-info-block[_ngcontent-%COMP%]   .plan-sheet__name-container[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:4px;gap:4px;flex:1}.plan-info-block[_ngcontent-%COMP%]   .plan-sheet__name-container[_ngcontent-%COMP%]   .hint[_ngcontent-%COMP%]{font-weight:500;font-size:12px;color:#8b8d9e;text-transform:uppercase;letter-spacing:.5px}.plan-info-block[_ngcontent-%COMP%]   .plan-sheet__name[_ngcontent-%COMP%]{font-size:16px;font-weight:700;letter-spacing:.2px;color:#1d1f28;margin:0;flex:1}.plan-info-block[_ngcontent-%COMP%]   .plan-sheet__name[_ngcontent-%COMP%]   .separator[_ngcontent-%COMP%]{margin:0 .2em;font-weight:400;color:#455876;font-size:13px}.plan-info-block[_ngcontent-%COMP%]   .plan-sheet__name[_ngcontent-%COMP%]   .data-label[_ngcontent-%COMP%]{font-weight:400;color:#455876;font-size:13px}.plan-info-block[_ngcontent-%COMP%]   .plan-sheet__price-container[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:flex-end;grid-gap:2px;gap:2px;flex-shrink:0}.plan-info-block[_ngcontent-%COMP%]   .plan-sheet__price-container[_ngcontent-%COMP%]   .price-wrapper[_ngcontent-%COMP%]{display:flex;align-items:baseline;grid-gap:4px;gap:4px}.plan-info-block[_ngcontent-%COMP%]   .plan-sheet__price-container[_ngcontent-%COMP%]   .price-wrapper[_ngcontent-%COMP%]   .plan-sheet__price[_ngcontent-%COMP%]{font-size:14px;font-weight:600;color:#6a6cec;letter-spacing:.2px}.plan-info-block[_ngcontent-%COMP%]   .plan-sheet__features[_ngcontent-%COMP%]{border-bottom:1px solid rgba(0,0,0,.05);border-top:1px solid rgba(0,0,0,.05);display:flex;flex-direction:column;grid-gap:0;gap:0}.plan-info-block[_ngcontent-%COMP%]   .plan-sheet__features[_ngcontent-%COMP%]     app-esim-info-row:last-of-type .einfo-row--stacked{border-bottom:none}.plan-info-block[_ngcontent-%COMP%]   .feature-item[_ngcontent-%COMP%]{display:flex;align-items:flex-start;padding:12px 0;border-bottom:1px solid rgba(0,0,0,.05)}.plan-info-block[_ngcontent-%COMP%]   .feature-item.clickable[_ngcontent-%COMP%]{cursor:pointer;transition:background-color .2s ease}.plan-info-block[_ngcontent-%COMP%]   .feature-item.clickable[_ngcontent-%COMP%]:active{background-color:#0000000d}.plan-info-block[_ngcontent-%COMP%]   .feature-item[_ngcontent-%COMP%]:last-child{border-bottom:none}.plan-info-block[_ngcontent-%COMP%]   .feature-item[_ngcontent-%COMP%]   .feature-icon[_ngcontent-%COMP%]{flex-shrink:0;width:40px;height:40px;display:flex;align-items:center;justify-content:center;margin-right:12px;background:rgba(0,0,0,.05);border-radius:8px}.plan-info-block[_ngcontent-%COMP%]   .feature-item[_ngcontent-%COMP%]   .feature-icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#3880ff;color:var(--ion-color-primary, #3880ff)}.plan-info-block[_ngcontent-%COMP%]   .feature-item[_ngcontent-%COMP%]   .feature-content[_ngcontent-%COMP%]{flex:1;display:flex;flex-direction:column;grid-gap:4px;gap:4px}.plan-info-block[_ngcontent-%COMP%]   .feature-item[_ngcontent-%COMP%]   .feature-content[_ngcontent-%COMP%]   .feature-label[_ngcontent-%COMP%]{font-size:11px;font-weight:600;color:#8b8d9e;text-transform:uppercase;letter-spacing:.5px}.plan-info-block[_ngcontent-%COMP%]   .feature-item[_ngcontent-%COMP%]   .feature-content[_ngcontent-%COMP%]   .feature-value[_ngcontent-%COMP%]{font-size:14px;font-weight:600;color:#000000de;display:flex;align-items:center;grid-gap:4px;gap:4px}.plan-info-block[_ngcontent-%COMP%]   .feature-item[_ngcontent-%COMP%]   .feature-content[_ngcontent-%COMP%]   .feature-value[_ngcontent-%COMP%]   .chevron-icon[_ngcontent-%COMP%]{font-size:18px;color:#0006;margin-left:4px}.plan-info-block[_ngcontent-%COMP%]   .feature-item[_ngcontent-%COMP%]   .feature-content[_ngcontent-%COMP%]   .feature-value[_ngcontent-%COMP%]   .feature-title[_ngcontent-%COMP%]{white-space:normal}.plan-info-block[_ngcontent-%COMP%]   .refund-policy-section[_ngcontent-%COMP%]{margin-top:24px;padding:14px;background:#FFFBEB;border:1px solid #FDE68A;border-radius:12px;display:flex;grid-gap:12px;gap:12px;align-items:flex-start}.plan-info-block[_ngcontent-%COMP%]   .refund-policy-section[_ngcontent-%COMP%]   .refund-policy-icon[_ngcontent-%COMP%]{flex-shrink:0;width:32px;height:32px;border-radius:50%;background:#FEF3C7;display:flex;align-items:center;justify-content:center}.plan-info-block[_ngcontent-%COMP%]   .refund-policy-section[_ngcontent-%COMP%]   .refund-policy-icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#92400e}.plan-info-block[_ngcontent-%COMP%]   .refund-policy-section[_ngcontent-%COMP%]   .refund-policy-content[_ngcontent-%COMP%]{flex:1;min-width:0}.plan-info-block[_ngcontent-%COMP%]   .refund-policy-section[_ngcontent-%COMP%]   .refund-policy-content[_ngcontent-%COMP%]   .refund-policy-title[_ngcontent-%COMP%]{font-size:14px;font-weight:700;color:#92400e;margin-bottom:4px}.plan-info-block[_ngcontent-%COMP%]   .refund-policy-section[_ngcontent-%COMP%]   .refund-policy-content[_ngcontent-%COMP%]   .refund-policy-text[_ngcontent-%COMP%]{font-size:12px;color:#78350f;line-height:1.45}ion-content[_ngcontent-%COMP%]{--background: transparent;position:relative}.acf-close[_ngcontent-%COMP%]{z-index:10}.acf-body[_ngcontent-%COMP%]{padding:0 2px 40px}.plan-sheet__tabs[_ngcontent-%COMP%]{display:flex;grid-gap:16px;gap:16px;margin:16px 0 4px;border-bottom:1px solid #E3E6EF}.plan-sheet__tab[_ngcontent-%COMP%]{position:relative;padding:6px 0 10px;background:transparent;border:none;font-size:15px;font-weight:600;color:#9aa2bc;cursor:pointer}.plan-sheet__tab.active[_ngcontent-%COMP%]{color:#6a6cec}.plan-sheet__tab.active[_ngcontent-%COMP%]:after{content:"";position:absolute;left:0;right:0;bottom:-1px;height:3px;border-radius:999px;background:#6A6CEC}.plan-sheet__tab-panel[_ngcontent-%COMP%]{padding-top:10px}.terms-list[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:12px;gap:12px;padding:4px 0 8px}.term-item[_ngcontent-%COMP%]{background:#FFFFFF;border-radius:14px;border:1px solid #E1E5F5;padding:12px 14px;box-shadow:0 2px 6px #00000005}.term-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:8px;gap:8px;margin-bottom:6px}.term-icon[_ngcontent-%COMP%]{font-size:18px;color:#6a6cec}.term-title[_ngcontent-%COMP%]{font-size:14px;font-weight:700;color:#1e1946}.term-text[_ngcontent-%COMP%]{margin:0;font-size:13px;line-height:1.5;color:#5e6d8d}.term-divider[_ngcontent-%COMP%]{height:1px;background:transparent}.ehd-footer[_ngcontent-%COMP%]{background:#ffffff}@media screen and (min-width: 670px){.esim-history-details-sheet[_ngcontent-%COMP%]{max-width:600px;left:50%;transform:translate(-50%)}}',
            ],
            changeDetection: 0,
          })),
          n
        );
      })();
      var I = e(61637);
      let q = (() => {
        class n {
          normalize(n) {
            return String(n || "")
              .trim()
              .toUpperCase();
          }
          getItemStatus(n) {
            return this.normalize(null == n ? void 0 : n.esimStatus);
          }
          hasUsageSnapshot(n) {
            return !!(null == n ? void 0 : n.usage_updated_at);
          }
          isExpiredFamily(n) {
            const t = this.normalize(n);
            return "EXPIRED" === t || "CANCELLED" === t;
          }
          isInactiveFamily(n) {
            const t = this.normalize(n);
            return "CREATED" === t || "INACTIVE" === t;
          }
          isAvailableItem(n) {
            const t = this.getItemStatus(n);
            return (
              "CREATED" === t ||
              "INACTIVE" === t ||
              "ACTIVE" === t ||
              (this.hasUsageSnapshot(n) && !this.isExpiredFamily(t))
            );
          }
          isExpiredItem(n) {
            return this.isExpiredFamily(this.getItemStatus(n));
          }
          isInstallableItem(n) {
            const t = this.getItemStatus(n);
            return "ACTIVE" === t || "INACTIVE" === t || "CREATED" === t;
          }
          isReadyToInstall(n) {
            return "INACTIVE" === this.getItemStatus(n);
          }
          isPreparingItem(n) {
            return "CREATED" === this.getItemStatus(n);
          }
          getStatusLabelKey(n) {
            const t = this.normalize(n);
            return "ACTIVE" === t
              ? "esim_history.status_active"
              : "INACTIVE" === t
                ? "esim_history.status_ready"
                : "CREATED" === t
                  ? "esim_history.status_preparing"
                  : this.isExpiredFamily(t)
                    ? "esim_history.status_expired"
                    : "esim_history.status_active";
          }
        }
        return (
          (n.ɵfac = function (t) {
            return new (t || n)();
          }),
          (n.ɵprov = m.Yz7({ token: n, factory: n.ɵfac, providedIn: "root" })),
          n
        );
      })();
      var z = e(48129),
        S = e(60682),
        U = e(99656);
      function L(n, t) {
        1 & n &&
          (m.TgZ(0, "div", 20),
          m.TgZ(1, "div", 21),
          m._UZ(2, "div", 22),
          m._UZ(3, "div", 23),
          m._UZ(4, "div", 24),
          m.qZA(),
          m.TgZ(5, "div", 25),
          m._UZ(6, "div", 26),
          m.TgZ(7, "div", 27),
          m._UZ(8, "div", 28),
          m._UZ(9, "div", 28),
          m.qZA(),
          m.TgZ(10, "div", 29),
          m._UZ(11, "div", 30),
          m.qZA(),
          m.qZA(),
          m.TgZ(12, "div", 31),
          m._UZ(13, "div", 32),
          m._UZ(14, "div", 32),
          m.qZA(),
          m.qZA());
      }
      const N = function () {
        return [0, 1, 2];
      };
      function B(n, t) {
        if (
          (1 & n &&
            (m.TgZ(0, "div", 16),
            m.TgZ(1, "div", 17),
            m._UZ(2, "div", 18),
            m._UZ(3, "div", 18),
            m.qZA(),
            m.YNc(4, L, 15, 0, "div", 19),
            m.qZA()),
          2 & n)
        ) {
          const n = m.oxw();
          (m.xp6(4),
            m.Q6J("ngForOf", m.DdM(2, N))("ngForTrackBy", n.trackByIndex));
        }
      }
      function J(n, t) {
        if (1 & n) {
          const n = m.EpF();
          (m.TgZ(0, "div", 33),
            m.TgZ(1, "button", 34),
            m.NdJ("click", function () {
              return (m.CHM(n), m.oxw().setFilter("AVAILABLE"));
            }),
            m._uU(2),
            m.ALo(3, "translate"),
            m.qZA(),
            m.TgZ(4, "button", 35),
            m.NdJ("click", function () {
              return (m.CHM(n), m.oxw().setFilter("EXPIRED"));
            }),
            m._uU(5),
            m.ALo(6, "translate"),
            m.qZA(),
            m.qZA());
        }
        if (2 & n) {
          const n = m.oxw();
          (m.xp6(1),
            m.ekj("active", "AVAILABLE" === n.activeFilter),
            m.xp6(1),
            m.hij(" ", m.lcZ(3, 6, "esim_history.filter_available"), " "),
            m.xp6(2),
            m.ekj("active", "EXPIRED" === n.activeFilter),
            m.xp6(1),
            m.hij(" ", m.lcZ(6, 8, "esim_history.filter_expired"), " "));
        }
      }
      function Q(n, t) {
        if (
          (1 & n &&
            (m.TgZ(0, "div", 50),
            m._UZ(1, "span", 51),
            m.TgZ(2, "span", 52),
            m._uU(3),
            m.qZA(),
            m.qZA()),
          2 & n)
        ) {
          const n = m.oxw().$implicit,
            t = m.oxw(2);
          (m.ekj("expired", t.isExpiredStatus(n))(
            "ready",
            t.isReadyToInstall(n),
          )("preparing", t.isPreparingStatus(n)),
            m.xp6(3),
            m.hij(" ", t.getStatusLabel(null == n ? null : n.esimStatus), " "));
        }
      }
      function Y(n, t) {
        if ((1 & n && (m.TgZ(0, "div", 63), m._uU(1), m.qZA()), 2 & n)) {
          const n = t.ngIf;
          (m.xp6(1), m.hij(" ", n, " "));
        }
      }
      function j(n, t) {
        if (
          (1 & n &&
            (m.TgZ(0, "div", 68),
            m.TgZ(1, "span", 69),
            m._uU(2),
            m.ALo(3, "translate"),
            m.qZA(),
            m.qZA()),
          2 & n)
        ) {
          const n = m.oxw().$implicit;
          (m.xp6(2),
            m.AsE(
              " ",
              (null == n ? null : n.remainingDataGB) || 0,
              " ",
              m.lcZ(3, 2, "esim_history.gb_left"),
              "\n",
            ));
        }
      }
      function D(n, t) {
        if (
          (1 & n &&
            (m.TgZ(0, "div", 70),
            m.TgZ(1, "div", 71),
            m._UZ(2, "div", 72),
            m.qZA(),
            m.qZA()),
          2 & n)
        ) {
          const n = m.oxw().$implicit,
            t = m.oxw(5);
          (m.xp6(2),
            m.Udp("--p", (t.percent(n) || 0) / 100)(
              "background",
              t.barColor(t.percent(n)),
            ),
            m.ekj("animate", t.animateBars));
        }
      }
      const $ = function (n) {
        return { first: n };
      };
      function R(n, t) {
        if (
          (1 & n &&
            (m.TgZ(0, "div", 65),
            m.YNc(1, j, 4, 4, "div", 66),
            m.YNc(2, D, 3, 6, "div", 67),
            m.qZA()),
          2 & n)
        ) {
          const n = t.$implicit,
            e = m.oxw(3).$implicit,
            i = m.oxw(2);
          (m.Q6J("ngClass", m.VKq(3, $, n === e.bundlesUsage[0])),
            m.xp6(1),
            m.Q6J("ngIf", null !== i.percent(n)),
            m.xp6(1),
            m.Q6J("ngIf", null !== i.percent(n)));
        }
      }
      function H(n, t) {
        if (
          (1 & n && (m.ynx(0), m.YNc(1, R, 3, 5, "div", 64), m.BQk()), 2 & n)
        ) {
          const n = m.oxw(2).$implicit,
            t = m.oxw(2);
          (m.xp6(1),
            m.Q6J("ngForOf", n.bundlesUsage)("ngForTrackBy", t.trackByIndex));
        }
      }
      function V(n, t) {
        if (
          (1 & n &&
            (m.TgZ(0, "div", 53),
            m.TgZ(1, "div", 54),
            m._uU(2),
            m.ALo(3, "translate"),
            m.qZA(),
            m.YNc(4, Y, 2, 1, "div", 55),
            m.TgZ(5, "div", 56),
            m.TgZ(6, "div", 57),
            m.TgZ(7, "div", 58),
            m._UZ(8, "ion-icon", 59),
            m.TgZ(9, "span"),
            m._uU(10),
            m.ALo(11, "translate"),
            m.qZA(),
            m.qZA(),
            m._UZ(12, "div", 60),
            m.qZA(),
            m.TgZ(13, "div", 57),
            m.TgZ(14, "div", 58),
            m._UZ(15, "ion-icon", 61),
            m.TgZ(16, "span"),
            m._uU(17),
            m.ALo(18, "translate"),
            m.qZA(),
            m.qZA(),
            m._UZ(19, "div", 60),
            m.qZA(),
            m.qZA(),
            m.YNc(20, H, 2, 2, "ng-container", 62),
            m.qZA()),
          2 & n)
        ) {
          const n = m.oxw().$implicit,
            t = m.oxw(2);
          (m.xp6(2),
            m.Oqu(m.lcZ(3, 7, "esim_history.package_title")),
            m.xp6(2),
            m.Q6J(
              "ngIf",
              t.usageUpdatedLabel(null == n ? null : n.usage_updated_at),
            ),
            m.xp6(6),
            m.Oqu(m.lcZ(11, 9, "esim_history.data_label")),
            m.xp6(2),
            m.Q6J("innerHTML", null == n ? null : n.data_display, m.oJD),
            m.xp6(5),
            m.Oqu(m.lcZ(18, 11, "esim_history.validity_label")),
            m.xp6(2),
            m.Q6J(
              "innerHTML",
              null == n ? null : n.duration_days_display,
              m.oJD,
            ),
            m.xp6(1),
            m.Q6J(
              "ngIf",
              !(null != n && n.dataUnlimited) &&
                (null == n || null == n.bundlesUsage
                  ? null
                  : n.bundlesUsage.length),
            ));
        }
      }
      function G(n, t) {
        (1 & n &&
          (m.TgZ(0, "div", 73),
          m.TgZ(1, "div", 74),
          m.TgZ(2, "div", 75),
          m._UZ(3, "ion-icon", 76),
          m.qZA(),
          m.TgZ(4, "div", 77),
          m.TgZ(5, "div", 78),
          m._uU(6),
          m.ALo(7, "translate"),
          m.qZA(),
          m.qZA(),
          m.qZA(),
          m.TgZ(8, "div", 79),
          m._UZ(9, "div", 80),
          m.qZA(),
          m.qZA()),
          2 & n &&
            (m.xp6(6),
            m.hij(
              " ",
              m.lcZ(7, 1, "esim_history.preparing_esim_subtitle"),
              " ",
            )));
      }
      function X(n, t) {
        if (1 & n) {
          const n = m.EpF();
          (m.TgZ(0, "ion-button", 81),
            m.NdJ("click", function () {
              m.CHM(n);
              const t = m.oxw().$implicit;
              return m.oxw(2).goToInstall(t);
            }),
            m._UZ(1, "ion-icon", 82),
            m._uU(2),
            m.ALo(3, "translate"),
            m.qZA());
        }
        2 & n &&
          (m.xp6(2), m.hij(" ", m.lcZ(3, 1, "esim_history.install_esim"), " "));
      }
      function K(n, t) {
        if (1 & n) {
          const n = m.EpF();
          (m.TgZ(0, "div", 38),
            m.TgZ(1, "div", 39),
            m.TgZ(2, "div", 40),
            m.TgZ(3, "div", 41),
            m.TgZ(4, "span"),
            m._uU(5),
            m.ALo(6, "flagEmoji"),
            m.qZA(),
            m.qZA(),
            m.TgZ(7, "div", 42),
            m.TgZ(8, "div", 43),
            m._uU(9),
            m.qZA(),
            m.qZA(),
            m.qZA(),
            m.YNc(10, Q, 4, 7, "div", 44),
            m.qZA(),
            m.YNc(11, V, 21, 13, "div", 45),
            m.YNc(12, G, 10, 3, "div", 46),
            m.TgZ(13, "div", 47),
            m.TgZ(14, "ion-button", 48),
            m.NdJ("click", function () {
              const t = m.CHM(n).$implicit;
              return m.oxw(2).openSheet(t);
            }),
            m._uU(15),
            m.ALo(16, "translate"),
            m.qZA(),
            m.YNc(17, X, 4, 3, "ion-button", 49),
            m.qZA(),
            m.qZA());
        }
        if (2 & n) {
          const n = t.$implicit,
            e = m.oxw(2);
          (m.xp6(5),
            m.Oqu(m.lcZ(6, 7, null == n ? null : n.country_code)),
            m.xp6(4),
            m.hij(" ", e.eSimDestinationName(n), " "),
            m.xp6(1),
            m.Q6J("ngIf", e.showReadyContent(n)),
            m.xp6(1),
            m.Q6J("ngIf", e.showReadyContent(n)),
            m.xp6(1),
            m.Q6J("ngIf", !e.showReadyContent(n)),
            m.xp6(3),
            m.hij(" ", m.lcZ(16, 9, "esim_history.view_details"), " "),
            m.xp6(2),
            m.Q6J("ngIf", e.canInstallEsim(n)));
        }
      }
      function W(n, t) {
        if (
          (1 & n &&
            (m.TgZ(0, "div", 36), m.YNc(1, K, 18, 11, "div", 37), m.qZA()),
          2 & n)
        ) {
          const n = m.oxw();
          (m.xp6(1),
            m.Q6J("ngForOf", n.historyFiltered)(
              "ngForTrackBy",
              n.trackByIccid,
            ));
        }
      }
      const nn = function (n) {
          return { "header-bg": n };
        },
        tn = [
          {
            path: "",
            component: (() => {
              class n {
                constructor(n, t, e, i, o, a, r, l, c) {
                  ((this.navCtrl = n),
                    (this.modalCtrl = t),
                    (this.platform = e),
                    (this.utils = i),
                    (this.translate = o),
                    (this.eSimService = a),
                    (this.esimStatusService = r),
                    (this._translate = l),
                    (this._analyticsService = c),
                    (this.destroy$ = new s.xQ()),
                    (this.viewLeave$ = new s.xQ()),
                    (this.scrollHeader = !1),
                    (this.animateBars = !1),
                    (this.isLoading = !0),
                    (this.history = []),
                    (this.historyFiltered = []),
                    (this.activeFilter = "AVAILABLE"),
                    (this.onBackButtonEvent = null),
                    (this.selectedEsim = null),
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
                  this.fetchHistory();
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
                  (requestAnimationFrame(() => (this.animateBars = !0)),
                    this._analyticsService.setFirebaseScreenName(
                      "esim_history",
                      "EsimHistoryPage",
                    ),
                    this._analyticsService.logFirebaseEvent(
                      this._analyticsService.CUSTOM_EVENTS
                        .RR_PAGE_VIEW_ESIM_HISTORY,
                    ));
                }
                showEmptyHistoryAnimation() {
                  setTimeout(function () {
                    lottie.loadAnimation({
                      container: document.getElementById(
                        "empty-history-animation",
                      ),
                      renderer: "svg",
                      loop: !0,
                      autoplay: !0,
                      path: "../../../assets/animations/empty_esim.json",
                    });
                  }, 100);
                }
                fetchHistory() {
                  ((this.isLoading = !0),
                    this.eSimService
                      .getEsimHistory({ limit: 200, offset: 0 })
                      .pipe((0, c.R)(this.viewLeave$))
                      .subscribe({
                        next: (n) => {
                          ((this.history = (null == n ? void 0 : n.data) || []),
                            this.applyFilter(),
                            (this.isLoading = !1));
                        },
                        error: () => {
                          ((this.history = []),
                            this.applyFilter(),
                            (this.isLoading = !1),
                            this.showGeneralError());
                        },
                      }));
                }
                setFilter(n) {
                  this.activeFilter !== n &&
                    ((this.activeFilter = n), this.applyFilter());
                }
                applyFilter() {
                  if (!Array.isArray(this.history))
                    return (
                      (this.historyFiltered = []),
                      void this.showEmptyHistoryAnimation()
                    );
                  ((this.historyFiltered = this.history.filter(
                    "AVAILABLE" === this.activeFilter
                      ? (n) => this.esimStatusService.isAvailableItem(n)
                      : (n) => this.esimStatusService.isExpiredItem(n),
                  )),
                    0 === this.historyFiltered.length &&
                      this.showEmptyHistoryAnimation());
                }
                percent(n) {
                  if (
                    !n ||
                    null == n.initialQuantity ||
                    null == n.remainingQuantity
                  )
                    return null;
                  const t = Number(n.initialQuantity),
                    e = Number(n.remainingQuantity);
                  return !isFinite(t) || t <= 0 || !isFinite(e)
                    ? null
                    : Math.max(0, Math.min(100, Math.round((e / t) * 100)));
                }
                barColor(n) {
                  return null == n
                    ? "#6C63FF"
                    : n > 80
                      ? "linear-gradient(90deg, #6C63FF, #8E79FF)"
                      : n > 30
                        ? "linear-gradient(90deg, #8E79FF, #D473FF)"
                        : "linear-gradient(90deg, #FF8A80, #E57373)";
                }
                usageUpdatedLabel(n) {
                  if (!n) return "";
                  const t = new Date(n);
                  if (Number.isNaN(t.getTime())) return "";
                  const e = new Date().getTime() - t.getTime();
                  if (e < 0) return "";
                  const i = Math.floor(e / 6e4),
                    o = Math.floor(i / 60),
                    a = Math.floor(o / 24);
                  return i < 1
                    ? this._translate.instant(
                        "esim_history.usage_updated_seconds",
                      )
                    : i < 60
                      ? this._translate.instant(
                          "esim_history.usage_updated_minutes",
                          { value: i },
                        )
                      : o < 24
                        ? this._translate.instant(
                            "esim_history.usage_updated_hours",
                            { value: o },
                          )
                        : this._translate.instant(
                            "esim_history.usage_updated_days",
                            { value: a },
                          );
                }
                showReadyContent(n) {
                  return (
                    !1 !== (null == n ? void 0 : n.isReady) ||
                    this.esimStatusService.hasUsageSnapshot(n)
                  );
                }
                canInstallEsim(n) {
                  return !!n && this.esimStatusService.isInstallableItem(n);
                }
                getActiveTab() {
                  return "esims";
                }
                getFlagEmoji(n) {
                  return n ? this.utils.getFlagEmoji(n) : "\ud83c\udf10";
                }
                eSimDestinationName(n) {
                  return n
                    ? n.country_code
                      ? this.utils.countryDisplayName(
                          n.country_code,
                          this.translate.currentLang || "es",
                        )
                      : n.region || ""
                    : "";
                }
                getStatusLabel(n) {
                  return this._translate.instant(
                    this.esimStatusService.getStatusLabelKey(n),
                  );
                }
                isExpiredStatus(n) {
                  return this.esimStatusService.isExpiredItem(n);
                }
                isReadyToInstall(n) {
                  return this.esimStatusService.isReadyToInstall(n);
                }
                isPreparingStatus(n) {
                  return this.esimStatusService.isPreparingItem(n);
                }
                isInactiveStatus(n) {
                  return this.esimStatusService.isInactiveFamily(
                    this.esimStatusService.getItemStatus(n),
                  );
                }
                goBack() {
                  this.navCtrl.navigateBack("/home");
                }
                goToBuyEsim() {
                  this.navCtrl.navigateForward("/esim-search");
                }
                onScroll(n) {
                  this.scrollHeader = n.detail.scrollTop >= p.V;
                }
                goToInstall(n) {
                  const t = this.eSimDestinationName(n) || "Your eSIM";
                  this.navCtrl.navigateForward("/esim-install", {
                    queryParams: {
                      esimName: t,
                      transaction_id: null == n ? void 0 : n.transaction_id,
                      data_display: null == n ? void 0 : n.data_display,
                      duration_days_display:
                        null == n ? void 0 : n.duration_days_display,
                      country_code:
                        (null == n ? void 0 : n.country_code) || null,
                    },
                  });
                }
                openSheet(n) {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    this.selectedEsim = n;
                    const t = yield this.modalCtrl.create({
                      component: E,
                      componentProps: {
                        esim: n,
                        canInstall: this.canInstallEsim(n),
                      },
                      cssClass: "add-card-sheet custom-transparent-modal",
                      backdropDismiss: !0,
                    });
                    yield t.present();
                    const { data: e } = yield t.onDidDismiss();
                    ((this.selectedEsim = null),
                      e && "install" === e.action && this.goToInstall(n));
                  });
                }
                openAllCountriesModal(n) {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    const t = (Array.isArray(n) ? n : [])
                        .map((n) =>
                          String((null == n ? void 0 : n.country) || "")
                            .trim()
                            .toUpperCase(),
                        )
                        .filter((n) => !!n),
                      e = Array.from(new Set(t))
                        .map((n) => ({
                          code: n,
                          name: this.utils.countryDisplayName(
                            n,
                            this.translate.currentLang || "es",
                          ),
                          flag: this.getFlagEmoji(n),
                        }))
                        .sort((n, t) => n.name.localeCompare(t.name));
                    yield (yield this.modalCtrl.create({
                      component: g.o,
                      showBackdrop: !1,
                      swipeToClose: !0,
                      cssClass:
                        "countries-plain-modal custom-transparent-modal",
                      componentProps: {
                        modalTitle: "Countries (" + e.length + ")",
                        countryList: e,
                      },
                      backdropDismiss: !0,
                    })).present();
                  });
                }
                trackByIndex(n) {
                  return n;
                }
                trackByIccid(n, t) {
                  return (null == t ? void 0 : t.iccid) || n;
                }
                showGeneralError() {
                  var n;
                  this.utils.showErrorAlert(
                    (null === (n = this.utils.messages) || void 0 === n
                      ? void 0
                      : n.GENERAL_ERROR) || "Error",
                  );
                }
              }
              return (
                (n.ɵfac = function (t) {
                  return new (t || n)(
                    m.Y36(a.SH),
                    m.Y36(a.IN),
                    m.Y36(a.t4),
                    m.Y36(f.F),
                    m.Y36(u.sK),
                    m.Y36(I.R),
                    m.Y36(q),
                    m.Y36(u.sK),
                    m.Y36(z.y),
                  );
                }),
                (n.ɵcmp = m.Xpm({
                  type: n,
                  selectors: [["app-esim-history"]],
                  decls: 23,
                  vars: 18,
                  consts: [
                    [3, "ngClass"],
                    ["slot", "start"],
                    ["menu", "main-content", 1, "menu-btn"],
                    ["src", "assets/imgs/menu_outline.svg"],
                    [2, "padding-right", "3em", "padding-left", "0"],
                    [1, "ion-padding", 3, "scrollEvents", "ionScroll"],
                    [1, "no-results-container", 3, "hidden"],
                    [
                      "id",
                      "empty-history-animation",
                      1,
                      "no-results-animation",
                      "show-with-fade-in",
                    ],
                    [1, "data-notfound-text"],
                    [
                      1,
                      "rr-btn",
                      "rr-btn--primary",
                      "no-results-cta",
                      3,
                      "click",
                    ],
                    ["name", "bag-add-outline", "slot", "start"],
                    ["class", "esims-skeleton", 4, "ngIf"],
                    ["class", "filters-bar", 4, "ngIf"],
                    ["class", "esims-list", 4, "ngIf"],
                    [1, "esim-bottom-tabs"],
                    [3, "active"],
                    [1, "esims-skeleton"],
                    [1, "s-filters"],
                    [1, "s-pill", "skel-bg"],
                    ["class", "s-esim", 4, "ngFor", "ngForOf", "ngForTrackBy"],
                    [1, "s-esim"],
                    [1, "s-main"],
                    [1, "s-flag", "skel-bg"],
                    [1, "s-country", "skel-bg"],
                    [1, "s-status", "skel-bg"],
                    [1, "s-body"],
                    [1, "s-package-title", "skel-bg"],
                    [1, "s-cells"],
                    [1, "s-cell", "skel-bg"],
                    [1, "s-usage"],
                    [1, "s-usage-bar", "skel-bg"],
                    [1, "s-actions"],
                    [1, "s-btn", "skel-bg"],
                    [1, "filters-bar"],
                    [1, "filter-pill", 2, "min-width", "6em", 3, "click"],
                    [1, "filter-pill", 3, "click"],
                    [1, "esims-list"],
                    [
                      "class",
                      "esim-card",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [1, "esim-card"],
                    [1, "esim-card-header"],
                    [1, "country-info"],
                    [1, "flag-circle"],
                    [1, "country-text"],
                    [1, "country-name"],
                    [
                      "class",
                      "esim-status-pill",
                      3,
                      "expired",
                      "ready",
                      "preparing",
                      4,
                      "ngIf",
                    ],
                    ["class", "esim-card-body", 4, "ngIf"],
                    ["class", "esim-card-body esim-pending", 4, "ngIf"],
                    [1, "esim-card-footer"],
                    [
                      "fill",
                      "outline",
                      "size",
                      "small",
                      1,
                      "secondary-action",
                      "btn-view-details",
                      3,
                      "click",
                    ],
                    [
                      "class",
                      "rr-btn rr-btn--primary primary-action",
                      "size",
                      "small",
                      3,
                      "click",
                      4,
                      "ngIf",
                    ],
                    [1, "esim-status-pill"],
                    [1, "dot"],
                    [1, "label"],
                    [1, "esim-card-body"],
                    [1, "package-title"],
                    ["class", "usage-updated-text", 4, "ngIf"],
                    [1, "package-grid"],
                    [1, "package-cell"],
                    [1, "cell-label"],
                    [
                      "name",
                      "swap-vertical-outline",
                      1,
                      "cell-icon",
                      "data-icon",
                    ],
                    [1, "cell-value", 3, "innerHTML"],
                    [
                      "name",
                      "calendar-outline",
                      1,
                      "cell-icon",
                      "validity-icon",
                    ],
                    [4, "ngIf"],
                    [1, "usage-updated-text"],
                    [
                      "class",
                      "usage-row",
                      3,
                      "ngClass",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [1, "usage-row", 3, "ngClass"],
                    ["class", "usage-text", 4, "ngIf"],
                    ["class", "usage-progress", 4, "ngIf"],
                    [1, "usage-text"],
                    [1, "of"],
                    [1, "usage-progress"],
                    [1, "usage-track"],
                    [1, "usage-bar"],
                    [1, "esim-card-body", "esim-pending"],
                    [1, "pending-header"],
                    [1, "pending-icon-circle"],
                    ["name", "time-outline"],
                    [1, "pending-texts"],
                    [1, "pending-subtitle"],
                    [1, "pending-progress"],
                    [1, "pending-bar", "skel-bg"],
                    [
                      "size",
                      "small",
                      1,
                      "rr-btn",
                      "rr-btn--primary",
                      "primary-action",
                      3,
                      "click",
                    ],
                    ["name", "download-outline", 1, "icon-install"],
                  ],
                  template: function (n, t) {
                    (1 & n &&
                      (m.TgZ(0, "ion-header", 0),
                      m.TgZ(1, "ion-toolbar"),
                      m.TgZ(2, "ion-buttons", 1),
                      m.TgZ(3, "ion-menu-button", 2),
                      m._UZ(4, "ion-icon", 3),
                      m.qZA(),
                      m.qZA(),
                      m.TgZ(5, "ion-title", 4),
                      m._uU(6),
                      m.ALo(7, "translate"),
                      m.qZA(),
                      m.qZA(),
                      m.qZA(),
                      m.TgZ(8, "ion-content", 5),
                      m.NdJ("ionScroll", function (n) {
                        return t.onScroll(n);
                      }),
                      m.TgZ(9, "div", 6),
                      m._UZ(10, "div", 7),
                      m.TgZ(11, "span", 8),
                      m._uU(12),
                      m.ALo(13, "translate"),
                      m.qZA(),
                      m.TgZ(14, "ion-button", 9),
                      m.NdJ("click", function () {
                        return t.goToBuyEsim();
                      }),
                      m._UZ(15, "ion-icon", 10),
                      m._uU(16),
                      m.ALo(17, "translate"),
                      m.qZA(),
                      m.qZA(),
                      m.YNc(18, B, 5, 3, "div", 11),
                      m.YNc(19, J, 7, 10, "div", 12),
                      m.YNc(20, W, 2, 2, "div", 13),
                      m.qZA(),
                      m.TgZ(21, "ion-footer", 14),
                      m._UZ(22, "app-esim-tabs", 15),
                      m.qZA()),
                      2 & n &&
                        (m.Q6J("ngClass", m.VKq(16, nn, t.scrollHeader)),
                        m.xp6(6),
                        m.hij(
                          " ",
                          m.lcZ(7, 10, "esim_history.page_title"),
                          " ",
                        ),
                        m.xp6(2),
                        m.Q6J("scrollEvents", !0),
                        m.xp6(1),
                        m.Q6J(
                          "hidden",
                          t.isLoading ||
                            (null == t.history ? null : t.history.length),
                        ),
                        m.xp6(3),
                        m.hij(
                          " ",
                          m.lcZ(13, 12, "esim_history.no_esims_found"),
                          " ",
                        ),
                        m.xp6(4),
                        m.hij(" ", m.lcZ(17, 14, "esim_history.buy_esim"), " "),
                        m.xp6(2),
                        m.Q6J("ngIf", t.isLoading),
                        m.xp6(1),
                        m.Q6J(
                          "ngIf",
                          !t.isLoading &&
                            (null == t.history ? null : t.history.length),
                        ),
                        m.xp6(1),
                        m.Q6J(
                          "ngIf",
                          (null == t.historyFiltered
                            ? null
                            : t.historyFiltered.length) > 0,
                        ),
                        m.xp6(2),
                        m.Q6J("active", t.getActiveTab())));
                  },
                  directives: [
                    a.Gu,
                    i.mk,
                    a.sr,
                    a.Sm,
                    a.fG,
                    a.gu,
                    a.wd,
                    a.W2,
                    a.YG,
                    i.O5,
                    a.fr,
                    S.K,
                    i.sg,
                  ],
                  pipes: [u.X$, U.W],
                  styles: [
                    '@charset "UTF-8";.modal-sheet-small[_ngcontent-%COMP%], .plan-sheet[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-small);height:var(--modal-height-small)}.modal-sheet-small[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .plan-sheet[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .plan-sheet[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .plan-sheet[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%], .plan-sheet[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-small[_ngcontent-%COMP%], .plan-sheet[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-medium[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-medium);height:var(--modal-height-medium)}.modal-sheet-medium[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-medium[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-large[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-large);height:var(--modal-height-large)}.modal-sheet-large[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-large[_ngcontent-%COMP%]{padding:10px 18px 0}}.sheet-handle[_ngcontent-%COMP%], .plan-sheet__handle[_ngcontent-%COMP%]{width:44px;height:5px;border-radius:9999px;background:#e3e6ef;margin:4px auto 12px;flex-shrink:0;z-index:3}.acf-close[_ngcontent-%COMP%]{position:absolute;right:12px;top:12px;width:30px;height:30px;border-radius:999px;border:0;background:#f3f4f8;box-shadow:0 2px 6px #0f1f440f;display:grid;place-items:center;z-index:4}.acf-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#5e6d8d}.acf-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:2px 2px 0;flex-shrink:0;margin-bottom:.8em}.acf-header[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#6a6cec;background:#f5f6ff;border-radius:10px;padding:6px}.acf-header[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{margin:0;font-size:16px;font-weight:700;color:#1d1f28}.custom-toolbar-searchbar[_ngcontent-%COMP%]{padding-left:0!important;padding-right:0!important}@keyframes shimmer{0%{background-position:100% 0}to{background-position:-100% 0}}.skel-bg[_ngcontent-%COMP%]{background:linear-gradient(90deg,#F3F4F8 25%,#ECEEF6 37%,#F3F4F8 63%);background-size:400% 100%;animation:shimmer 1.2s infinite linear;border-radius:10px}.esims-skeleton[_ngcontent-%COMP%]{padding-top:8px;display:flex;flex-direction:column;grid-gap:16px;gap:16px}.esims-skeleton[_ngcontent-%COMP%]   .s-filters[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:8px;gap:8px;margin-bottom:8px}.esims-skeleton[_ngcontent-%COMP%]   .s-pill[_ngcontent-%COMP%]{height:34px;min-width:96px;border-radius:999px}.esims-skeleton[_ngcontent-%COMP%]   .s-esim[_ngcontent-%COMP%]{border-radius:22px;background:#FFFFFF;border:1px solid #E7EBF1;box-shadow:0 4px 10px #0000000a;padding:14px 14px 12px;display:flex;flex-direction:column;grid-gap:12px;gap:12px}.esims-skeleton[_ngcontent-%COMP%]   .s-main[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;grid-gap:10px;gap:10px}.esims-skeleton[_ngcontent-%COMP%]   .s-flag[_ngcontent-%COMP%]{width:36px;height:36px;border-radius:50%}.esims-skeleton[_ngcontent-%COMP%]   .s-country[_ngcontent-%COMP%]{flex:1;height:16px;max-width:150px;border-radius:999px;margin-left:8px}.esims-skeleton[_ngcontent-%COMP%]   .s-status[_ngcontent-%COMP%]{width:80px;height:18px;border-radius:999px}.esims-skeleton[_ngcontent-%COMP%]   .s-body[_ngcontent-%COMP%]{margin-top:4px;padding:12px;border-radius:18px;background:#FBFCFF;display:flex;flex-direction:column;grid-gap:10px;gap:10px}.esims-skeleton[_ngcontent-%COMP%]   .s-package-title[_ngcontent-%COMP%]{width:90px;height:10px;border-radius:999px}.esims-skeleton[_ngcontent-%COMP%]   .s-cells[_ngcontent-%COMP%]{display:grid;grid-template-columns:repeat(2,minmax(0,1fr));grid-gap:12px;gap:12px}.esims-skeleton[_ngcontent-%COMP%]   .s-cell[_ngcontent-%COMP%]{height:52px;border-radius:14px}.esims-skeleton[_ngcontent-%COMP%]   .s-usage[_ngcontent-%COMP%]{margin-top:4px}.esims-skeleton[_ngcontent-%COMP%]   .s-usage-bar[_ngcontent-%COMP%]{width:100%;height:8px;border-radius:999px}.esims-skeleton[_ngcontent-%COMP%]   .s-actions[_ngcontent-%COMP%]{margin-top:4px;display:flex;flex-direction:row;align-items:stretch;grid-gap:8px;gap:8px}.esims-skeleton[_ngcontent-%COMP%]   .s-btn[_ngcontent-%COMP%]{flex:0 0 calc(50% - 4px);max-width:calc(50% - 4px);width:100%;min-width:0;height:40px;border-radius:999px}.no-results-cta[_ngcontent-%COMP%]{margin-top:14px;min-width:220px}.no-results-cta[_ngcontent-%COMP%]::part(native){min-height:44px;padding:0 20px;border-radius:999px}.no-results-container[_ngcontent-%COMP%]{min-height:calc(100dvh - 230px);display:flex;flex-direction:column;align-items:center;justify-content:center;text-align:center;padding:0 16px;transform:translateY(-45px)}.icon-install[_ngcontent-%COMP%]{margin-right:5px;font-size:18px}.install-and-active-btn[_ngcontent-%COMP%]::part(native){width:12em!important}.esims-list[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:18px;gap:18px}.esim-card[_ngcontent-%COMP%]{border-radius:18px;background:#FFFFFF;border:1px solid #E7EBF1;box-shadow:0 4px 10px #0000000a;padding:14px 14px 12px}.esim-card-header[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;grid-gap:12px;gap:12px;margin-bottom:10px}.country-info[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px}.flag-circle[_ngcontent-%COMP%]{width:36px;height:36px;border-radius:50%;background:#F5F6FF;display:flex;align-items:center;justify-content:center;color:#f39c3d;font-weight:700;font-size:16px}.country-text[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:4px;gap:4px}.country-name[_ngcontent-%COMP%]{font-size:16px;font-weight:600;color:#1e1946}.esim-status-pill[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:6px;gap:6px;padding:4px 10px;border-radius:999px;background:#E9F8EF;color:#188a42;font-size:11px;font-weight:500}.esim-status-pill[_ngcontent-%COMP%]   .dot[_ngcontent-%COMP%]{width:6px;height:6px;border-radius:50%;background:#188A42}.esim-status-pill.expired[_ngcontent-%COMP%]{background:#FDECEE;color:#cc1d3a}.esim-status-pill.expired[_ngcontent-%COMP%]   .dot[_ngcontent-%COMP%]{background:#CC1D3A}.esim-status-pill.ready[_ngcontent-%COMP%]{background:#EEF0FF;color:#4b4ee0}.esim-status-pill.ready[_ngcontent-%COMP%]   .dot[_ngcontent-%COMP%]{background:#4B4EE0}.esim-status-pill.preparing[_ngcontent-%COMP%], .esim-status-pill.inactive[_ngcontent-%COMP%]{background:#F3F4F7;color:#7a8499}.esim-status-pill.preparing[_ngcontent-%COMP%]   .dot[_ngcontent-%COMP%], .esim-status-pill.inactive[_ngcontent-%COMP%]   .dot[_ngcontent-%COMP%]{background:#B0B6C8}.esim-card-body[_ngcontent-%COMP%]{border-radius:14px;background:#FBFCFF;padding:12px 12px 10px}.esim-card-body.esim-pending[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:12px;gap:12px}.pending-header[_ngcontent-%COMP%]{display:flex;align-items:flex-start;grid-gap:10px;gap:10px}.pending-icon-circle[_ngcontent-%COMP%]{width:32px;height:32px;border-radius:50%;background:#FFFFFF;border:1px solid #E1E5F5;display:flex;align-items:center;justify-content:center;box-shadow:0 2px 6px #0000000a}.pending-icon-circle[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#6a6cec}.pending-texts[_ngcontent-%COMP%]{flex:1;min-width:0;display:flex;flex-direction:column}.pending-title[_ngcontent-%COMP%]{font-size:14px;font-weight:600;color:#1e1946;margin-bottom:4px;white-space:normal;word-break:normal}.pending-subtitle[_ngcontent-%COMP%]{font-size:13px;color:#5e6d8d;line-height:1.4;white-space:normal;word-break:normal}.pending-progress[_ngcontent-%COMP%]{margin-top:4px}.pending-bar[_ngcontent-%COMP%]{width:100%;height:10px;border-radius:999px;overflow:hidden}.pending-hint[_ngcontent-%COMP%]{margin-top:8px;font-size:12px;color:#7a8499;white-space:normal;word-break:normal}.package-title[_ngcontent-%COMP%]{font-size:12px;font-weight:600;color:#7a8499;margin-bottom:8px;text-transform:uppercase;letter-spacing:.04em}.usage-updated-text[_ngcontent-%COMP%]{margin:-2px 0 10px;font-size:11px;color:#7a8499}.package-grid[_ngcontent-%COMP%]{display:grid;grid-template-columns:repeat(2,minmax(0,1fr));grid-gap:12px;gap:12px;margin-bottom:10px}.package-cell[_ngcontent-%COMP%]{padding:10px 12px;border-radius:12px;border:1px solid #E7EBF1;background:#FFFFFF}.cell-label[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:6px;gap:6px;font-size:11px;color:#a1aac6}.cell-label[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{width:15px;height:15px;display:inline-flex;align-items:center;justify-content:center;color:#c0c6da}.cell-value[_ngcontent-%COMP%]{position:relative;top:2px;font-size:15px;font-weight:600;color:#1e1946}.usage-row[_ngcontent-%COMP%]{margin-top:1em}.usage-text[_ngcontent-%COMP%]{display:flex;align-items:baseline;grid-gap:4px;gap:4px;margin-bottom:4px;font-size:12px}.usage-text[_ngcontent-%COMP%]   .left[_ngcontent-%COMP%]{font-weight:600;color:#1e1946}.usage-text[_ngcontent-%COMP%]   .of[_ngcontent-%COMP%]{color:#7a8499}.usage-progress[_ngcontent-%COMP%]{margin:4px 0 8px}.renewals-row[_ngcontent-%COMP%]{margin-top:6px;padding-top:6px;border-top:1px dashed #E1E5F0;display:flex;align-items:center;justify-content:space-between;grid-gap:8px;gap:8px}.renewals-row[_ngcontent-%COMP%]   .renewals-label[_ngcontent-%COMP%]{font-size:12px;font-weight:500;color:#5e6d8d}.esim-card-footer[_ngcontent-%COMP%]{--footer-gap: 8px;margin-top:10px;margin-bottom:10px;display:flex;flex-direction:row;align-items:stretch;grid-gap:var(--footer-gap);gap:var(--footer-gap)}.esim-card-footer[_ngcontent-%COMP%] > ion-button[_ngcontent-%COMP%]{flex:0 0 calc(50% - (var(--footer-gap) / 2));max-width:calc(50% - (var(--footer-gap) / 2));width:100%;min-width:0;margin:0}.esim-card-footer[_ngcontent-%COMP%] > ion-button[_ngcontent-%COMP%]:only-child{flex:1 1 auto;max-width:100%}.esim-card-footer[_ngcontent-%COMP%]   ion-button.secondary-action[_ngcontent-%COMP%]{--border-radius: 999px;--background: #ffffff;--border-color: #D1D6E5;--color: #1E1946;--padding-start: 18px;--padding-end: 18px;--box-shadow: 0 2px 6px rgba(0, 0, 0, .04)}.esim-card-footer[_ngcontent-%COMP%]   ion-button.secondary-action[_ngcontent-%COMP%]::part(native){height:40px;font-size:13px;font-weight:500;text-transform:none}.esim-card-footer[_ngcontent-%COMP%]   ion-button.primary-action[_ngcontent-%COMP%]{--border-radius: 999px;--background: var(--ion-color-primary);--color: #ffffff;--padding-start: 22px;--padding-end: 22px;--box-shadow: 0 6px 14px rgba(88, 86, 214, .35)}.esim-card-footer[_ngcontent-%COMP%]   ion-button.primary-action[_ngcontent-%COMP%]::part(native){height:40px;font-size:13px;font-weight:600;text-transform:none}.esim-card-footer[_ngcontent-%COMP%]   ion-button.secondary-action[_ngcontent-%COMP%], .esim-card-footer[_ngcontent-%COMP%]   ion-button.primary-action[_ngcontent-%COMP%]{flex:initial}.filters-bar[_ngcontent-%COMP%]{display:flex;grid-gap:8px;gap:8px;margin:0 0 1.5em}.filter-pill[_ngcontent-%COMP%]{padding:6px 14px;border-radius:9999px;background:#F3F4F7;color:#5e6d8d;border:none;font-weight:500;font-size:13px;line-height:2}.filter-pill.active[_ngcontent-%COMP%]{background:var(--ion-color-primary);border-color:var(--ion-color-primary);color:#fff;box-shadow:0 4px 12px #5856d640;box-shadow:0 4px 12px rgba(var(--ion-color-primary-rgb, 88, 86, 214),.25);font-weight:500}.usage-progress[_ngcontent-%COMP%]{margin:5px 0}.usage-track[_ngcontent-%COMP%]{height:10px;width:100%;border-radius:9999px;overflow:hidden;background:rgba(93,107,141,.1);box-shadow:inset 0 1px 2px #0000000d}.usage-bar[_ngcontent-%COMP%]{height:100%;width:100%;transform-origin:left center;transform:scaleX(1);transform:scaleX(var(--p, 1));border-radius:9999px;box-shadow:0 2px 6px #6c63ff40,0 0 8px #6c63ff26}.usage-bar.animate[_ngcontent-%COMP%]{transition:transform .6s cubic-bezier(.25,.8,.25,1),background .6s ease-in-out}@media (prefers-reduced-motion: reduce){.usage-bar.animate[_ngcontent-%COMP%]{transition:none}}.plan-sheet[_ngcontent-%COMP%]{z-index:31;max-height:90.5vh;min-height:90.5vh;display:grid;grid-template-rows:auto 1fr auto;padding-bottom:env(safe-area-inset-bottom);transform:translateY(100%);opacity:0;will-change:transform,opacity,height;backface-visibility:hidden;transition:transform .36s cubic-bezier(.22,.61,.36,1),opacity .28s ease,height .25s cubic-bezier(.33,1,.68,1)}.plan-sheet.open[_ngcontent-%COMP%]{transform:translateY(0);opacity:1}.plan-sheet__header[_ngcontent-%COMP%]{position:relative;padding:12px 16px 4px}.plan-sheet__close[_ngcontent-%COMP%]{position:absolute;right:12px;top:12px;width:30px;height:30px;border-radius:50%;background:#F3F4F8;box-shadow:0 2px 6px #0f1f440f;border:0;display:grid;place-items:center}.plan-sheet__close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#5e6d8d}.plan-sheet__main[_ngcontent-%COMP%]{overflow-y:auto;padding:0 1.2em 24px;-webkit-overflow-scrolling:touch;margin-top:0;min-height:0}.plan-sheet__title-row[_ngcontent-%COMP%]{display:flex;justify-content:space-between;align-items:center;grid-gap:12px;gap:12px}.plan-sheet__name[_ngcontent-%COMP%]{font-size:20px;font-weight:700;letter-spacing:.1px;color:#1e1946;flex:1;min-width:0}.plan-sheet__meta[_ngcontent-%COMP%]{margin-top:4px;display:flex;flex-wrap:wrap;grid-gap:10px;gap:10px;font-size:13px;color:#7a8499}.plan-sheet__meta[_ngcontent-%COMP%]   strong[_ngcontent-%COMP%]{color:#1e1946;font-weight:600}.plan-sheet__price[_ngcontent-%COMP%]{font-size:18px;font-weight:700;color:#6a6cec;letter-spacing:.2px;opacity:.95}.plan-sheet__status[_ngcontent-%COMP%]{font-size:11px;padding:4px 10px;white-space:nowrap}.plan-sheet__tabs[_ngcontent-%COMP%]{display:flex;grid-gap:16px;gap:16px;margin:16px 0 4px;border-bottom:1px solid #E3E6EF}.plan-sheet__tab[_ngcontent-%COMP%]{position:relative;padding:6px 0 10px;background:transparent;border:none;font-size:15px;font-weight:600;color:#9aa2bc;cursor:pointer}.plan-sheet__tab.active[_ngcontent-%COMP%]{color:#6a6cec}.plan-sheet__tab.active[_ngcontent-%COMP%]:after{content:"";position:absolute;left:0;right:0;bottom:-1px;height:3px;border-radius:999px;background:#6A6CEC}.plan-sheet__tab-panel[_ngcontent-%COMP%]{padding-top:10px}.plan-info-block[_ngcontent-%COMP%]   .acf-header[_ngcontent-%COMP%]{margin-bottom:0;justify-content:space-between;align-items:center;grid-gap:12px;gap:12px;padding:1.5em 0 1.2em}.plan-info-block[_ngcontent-%COMP%]   .plan-sheet__name-container[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:4px;gap:4px;flex:1}.plan-info-block[_ngcontent-%COMP%]   .plan-sheet__name-container[_ngcontent-%COMP%]   .hint[_ngcontent-%COMP%]{font-weight:500;font-size:12px;color:#8b8d9e;text-transform:uppercase;letter-spacing:.5px}.plan-info-block[_ngcontent-%COMP%]   .plan-sheet__name[_ngcontent-%COMP%]{font-size:16px;font-weight:700;letter-spacing:.2px;color:#1d1f28;margin:0;flex:1}.plan-info-block[_ngcontent-%COMP%]   .plan-sheet__name[_ngcontent-%COMP%]   .separator[_ngcontent-%COMP%]{margin:0 .2em;font-weight:400;color:#455876;font-size:13px}.plan-info-block[_ngcontent-%COMP%]   .plan-sheet__name[_ngcontent-%COMP%]   .data-label[_ngcontent-%COMP%]{font-weight:400;color:#455876;font-size:13px}.plan-info-block[_ngcontent-%COMP%]   .plan-sheet__price-container[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:flex-end;grid-gap:2px;gap:2px;flex-shrink:0}.plan-info-block[_ngcontent-%COMP%]   .plan-sheet__price-container[_ngcontent-%COMP%]   .price-wrapper[_ngcontent-%COMP%]{display:flex;align-items:baseline;grid-gap:4px;gap:4px}.plan-info-block[_ngcontent-%COMP%]   .plan-sheet__price-container[_ngcontent-%COMP%]   .price-wrapper[_ngcontent-%COMP%]   .plan-sheet__price[_ngcontent-%COMP%]{font-size:14px;font-weight:600;color:#6a6cec;letter-spacing:.2px}.plan-info-block[_ngcontent-%COMP%]   .plan-sheet__features[_ngcontent-%COMP%]{border-bottom:1px solid rgba(0,0,0,.05);border-top:1px solid rgba(0,0,0,.05);display:flex;flex-direction:column;grid-gap:0;gap:0}.plan-info-block[_ngcontent-%COMP%]   .plan-sheet__features[_ngcontent-%COMP%]     app-esim-info-row:last-of-type .einfo-row--stacked{border-bottom:none}.plan-info-block[_ngcontent-%COMP%]   .feature-item[_ngcontent-%COMP%]{display:flex;align-items:flex-start;padding:12px 0;border-bottom:1px solid rgba(0,0,0,.05)}.plan-info-block[_ngcontent-%COMP%]   .feature-item.clickable[_ngcontent-%COMP%]{cursor:pointer;transition:background-color .2s ease}.plan-info-block[_ngcontent-%COMP%]   .feature-item.clickable[_ngcontent-%COMP%]:active{background-color:#0000000d}.plan-info-block[_ngcontent-%COMP%]   .feature-item[_ngcontent-%COMP%]:last-child{border-bottom:none}.plan-info-block[_ngcontent-%COMP%]   .feature-item[_ngcontent-%COMP%]   .feature-icon[_ngcontent-%COMP%]{flex-shrink:0;width:40px;height:40px;display:flex;align-items:center;justify-content:center;margin-right:12px;background:rgba(0,0,0,.05);border-radius:8px}.plan-info-block[_ngcontent-%COMP%]   .feature-item[_ngcontent-%COMP%]   .feature-icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#3880ff;color:var(--ion-color-primary, #3880ff)}.plan-info-block[_ngcontent-%COMP%]   .feature-item[_ngcontent-%COMP%]   .feature-content[_ngcontent-%COMP%]{flex:1;display:flex;flex-direction:column;grid-gap:4px;gap:4px}.plan-info-block[_ngcontent-%COMP%]   .feature-item[_ngcontent-%COMP%]   .feature-content[_ngcontent-%COMP%]   .feature-label[_ngcontent-%COMP%]{font-size:11px;font-weight:600;color:#8b8d9e;text-transform:uppercase;letter-spacing:.5px}.plan-info-block[_ngcontent-%COMP%]   .feature-item[_ngcontent-%COMP%]   .feature-content[_ngcontent-%COMP%]   .feature-value[_ngcontent-%COMP%]{font-size:14px;font-weight:600;color:#000000de;display:flex;align-items:center;grid-gap:4px;gap:4px}.plan-info-block[_ngcontent-%COMP%]   .feature-item[_ngcontent-%COMP%]   .feature-content[_ngcontent-%COMP%]   .feature-value[_ngcontent-%COMP%]   .chevron-icon[_ngcontent-%COMP%]{font-size:18px;color:#0006;margin-left:4px}.plan-info-block[_ngcontent-%COMP%]   .feature-item[_ngcontent-%COMP%]   .feature-content[_ngcontent-%COMP%]   .feature-value[_ngcontent-%COMP%]   .feature-title[_ngcontent-%COMP%]{white-space:normal}.plan-info-block[_ngcontent-%COMP%]   .refund-policy-section[_ngcontent-%COMP%]{margin-top:24px;padding:14px;background:#FFFBEB;border:1px solid #FDE68A;border-radius:12px;display:flex;grid-gap:12px;gap:12px;align-items:flex-start}.plan-info-block[_ngcontent-%COMP%]   .refund-policy-section[_ngcontent-%COMP%]   .refund-policy-icon[_ngcontent-%COMP%]{flex-shrink:0;width:32px;height:32px;border-radius:50%;background:#FEF3C7;display:flex;align-items:center;justify-content:center}.plan-info-block[_ngcontent-%COMP%]   .refund-policy-section[_ngcontent-%COMP%]   .refund-policy-icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#92400e}.plan-info-block[_ngcontent-%COMP%]   .refund-policy-section[_ngcontent-%COMP%]   .refund-policy-content[_ngcontent-%COMP%]{flex:1;min-width:0}.plan-info-block[_ngcontent-%COMP%]   .refund-policy-section[_ngcontent-%COMP%]   .refund-policy-content[_ngcontent-%COMP%]   .refund-policy-title[_ngcontent-%COMP%]{font-size:14px;font-weight:700;color:#92400e;margin-bottom:4px}.plan-info-block[_ngcontent-%COMP%]   .refund-policy-section[_ngcontent-%COMP%]   .refund-policy-content[_ngcontent-%COMP%]   .refund-policy-text[_ngcontent-%COMP%]{font-size:12px;color:#78350f;line-height:1.45}.plan-sheet__details-list[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:0;gap:0;padding-top:4px;border-top:1px solid rgba(0,0,0,.05);border-bottom:1px solid rgba(0,0,0,.05)}.plan-sheet__details-list[_ngcontent-%COMP%]     app-esim-info-row:last-of-type .einfo-row--stacked{border-bottom:none}.ps-row[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;grid-gap:10px;gap:10px;padding:12px 14px;border-bottom:1px solid rgba(0,0,0,.05);min-height:52px}.ps-row-left[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px}.ps-icon-circle[_ngcontent-%COMP%]{width:32px;height:32px;border-radius:50%;background:#FFFFFF;display:flex;align-items:center;justify-content:center}.ps-icon-circle[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#6a6cec}.ps-row-label[_ngcontent-%COMP%]{font-size:14px;font-weight:400;color:#1e1946}.ps-row-label.iccid[_ngcontent-%COMP%]{font-weight:600}.ps-row-value[_ngcontent-%COMP%]{font-size:14px;font-weight:700;color:#1e1946}.ps-row-link[_ngcontent-%COMP%]{border:none;padding:6px 12px;margin:-4px 0;border-radius:999px;background:#F3F4F8;color:#5856d6;font-size:13px;font-weight:600;display:inline-flex;align-items:center;grid-gap:6px;gap:6px;cursor:pointer}.ps-row-link-text[_ngcontent-%COMP%]{white-space:nowrap}.ps-row-link-icon[_ngcontent-%COMP%]{font-size:16px;color:#5856d6}.ps-row-link[_ngcontent-%COMP%]:active{transform:scale(.97);box-shadow:0 1px 3px #0f1f441f}.ps-row-main--mono[_ngcontent-%COMP%]{font-family:ui-monospace,SFMono-Regular,Menlo,Monaco,Consolas,"Liberation Mono","Courier New",monospace;font-size:13px;letter-spacing:.03em}.ps-row-main--skeleton[_ngcontent-%COMP%]{display:inline-block;width:160px;height:14px;border-radius:999px}.ps-row--iccid[_ngcontent-%COMP%]{border-radius:16px}.ps-row--iccid[_ngcontent-%COMP%]   .ps-row-right[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:8px;gap:8px}.ps-iccid-copy-btn[_ngcontent-%COMP%]{width:32px;height:32px;border-radius:999px;border:none;background:transparent;display:flex;align-items:center;justify-content:center;padding:0}.ps-iccid-copy-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#6a6cec}.ps-help[_ngcontent-%COMP%]{font-size:13px;color:#7a8499;margin:4px 0 10px}.ps-country-list[_ngcontent-%COMP%]{display:flex;flex-wrap:wrap;grid-gap:8px;gap:8px}.ps-country-chip[_ngcontent-%COMP%]{padding:6px 10px;border-radius:999px;background:#F3F4F8;font-size:12px;color:#1e1946}.plan-sheet__cta[_ngcontent-%COMP%]{background:#ffffff;padding:12px 16px 18px;z-index:10;flex-shrink:0}.plan-sheet__cta[_ngcontent-%COMP%]   ion-button[_ngcontent-%COMP%]{margin:0}.plan-sheet__tab-panel.terms-panel[_ngcontent-%COMP%]{padding-top:10px}.plan-sheet__tab-panel.terms-panel[_ngcontent-%COMP%]   .terms-list[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:12px;gap:12px;padding:4px 0 8px}.plan-sheet__tab-panel.terms-panel[_ngcontent-%COMP%]   .term-item[_ngcontent-%COMP%]{background:#FFFFFF;border-radius:14px;border:1px solid #E1E5F5;padding:12px 14px;box-shadow:0 2px 6px #00000005}.plan-sheet__tab-panel.terms-panel[_ngcontent-%COMP%]   .term-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:8px;gap:8px;margin-bottom:6px}.plan-sheet__tab-panel.terms-panel[_ngcontent-%COMP%]   .term-icon[_ngcontent-%COMP%]{font-size:18px;color:#6a6cec}.plan-sheet__tab-panel.terms-panel[_ngcontent-%COMP%]   .term-title[_ngcontent-%COMP%]{font-size:14px;font-weight:700;color:#1e1946}.plan-sheet__tab-panel.terms-panel[_ngcontent-%COMP%]   .term-text[_ngcontent-%COMP%]{margin:0;font-size:13px;line-height:1.5;color:#5e6d8d}.plan-sheet__tab-panel.terms-panel[_ngcontent-%COMP%]   .term-divider[_ngcontent-%COMP%]{height:1px;background:transparent}ion-footer.esim-bottom-tabs[_ngcontent-%COMP%]{padding:0;min-height:auto}ion-footer.esim-bottom-tabs[_ngcontent-%COMP%]   app-esim-tabs[_ngcontent-%COMP%]{width:100%}',
                  ],
                })),
                n
              );
            })(),
          },
        ];
      let en = (() => {
        class n {}
        return (
          (n.ɵfac = function (t) {
            return new (t || n)();
          }),
          (n.ɵmod = m.oAB({ type: n })),
          (n.ɵinj = m.cJS({ imports: [[r.Bz.forChild(tn)], r.Bz] })),
          n
        );
      })();
      var on = e(43727),
        an = e(22522),
        rn = e(34155),
        ln = e(87329);
      let sn = (() => {
          class n {}
          return (
            (n.ɵfac = function (t) {
              return new (t || n)();
            }),
            (n.ɵmod = m.oAB({ type: n })),
            (n.ɵinj = m.cJS({
              imports: [
                [i.ez, a.Pc, u.aw, ln.U, rn.EsimCountriesListModalPageModule],
              ],
            })),
            n
          );
        })(),
        cn = (() => {
          class n {}
          return (
            (n.ɵfac = function (t) {
              return new (t || n)();
            }),
            (n.ɵmod = m.oAB({ type: n })),
            (n.ɵinj = m.cJS({
              imports: [
                [
                  i.ez,
                  o.u5,
                  a.Pc,
                  en,
                  on.G,
                  u.aw,
                  an.D,
                  rn.EsimCountriesListModalPageModule,
                  ln.U,
                  sn,
                ],
              ],
            })),
            n
          );
        })();
    },
    61637: function (n, t, e) {
      e.d(t, {
        R: function () {
          return l;
        },
      });
      var i = e(91841),
        o = e(88002),
        a = e(50970),
        r = e(88720);
      let l = (() => {
        class n {
          constructor(n) {
            this.http = n;
          }
          getESimOffers(n) {
            let t = new i.LE();
            const e = (n, e) => {
              null != e &&
                "" !== e &&
                "null" !== e &&
                (t = t.set(n, String(e)));
            };
            return (
              e("country", n.country),
              e("region", n.region),
              this.http.get(`${a.y.BASE_HOST}/esim/offers`, { params: t })
            );
          }
          getEsimHistory(n) {
            var t, e;
            let r = new i.LE();
            const l = (n, t) => {
              null != t &&
                "" !== t &&
                "null" !== t &&
                (r = r.set(n, String(t)));
            };
            return (
              l("limit", null !== (t = n.limit) && void 0 !== t ? t : 10),
              l("offset", null !== (e = n.offset) && void 0 !== e ? e : 0),
              l("status", n.status),
              l("eSimId", n.eSimId),
              this.http
                .get(`${a.y.BASE_HOST}/esim/history`, { params: r })
                .pipe(
                  (0, o.U)((n) =>
                    Object.assign(Object.assign({}, n || {}), {
                      data: Array.isArray(null == n ? void 0 : n.data)
                        ? null == n
                          ? void 0
                          : n.data
                        : [],
                    }),
                  ),
                )
            );
          }
          getInstallDetails(n) {
            let t = new i.LE();
            return (
              n && (t = t.set("transactionId", n)),
              this.http.get(`${a.y.BASE_HOST}/esim/install/details`, {
                params: t,
              })
            );
          }
          getSupportedEsimDevices() {
            return this.http.get(
              `${a.y.BASE_HOST}/esim/supported/esim/devices`,
            );
          }
        }
        return (
          (n.ɵfac = function (t) {
            return new (t || n)(r.LFG(i.eN));
          }),
          (n.ɵprov = r.Yz7({ token: n, factory: n.ɵfac, providedIn: "root" })),
          n
        );
      })();
    },
  },
]);
