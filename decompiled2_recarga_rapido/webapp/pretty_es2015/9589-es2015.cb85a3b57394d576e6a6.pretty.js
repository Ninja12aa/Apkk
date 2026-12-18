"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [9589, 6782],
  {
    46782: function (e, t, n) {
      n.d(t, {
        R: function () {
          return i;
        },
      });
      var o = n(85345);
      function i(e) {
        return (t) => t.lift(new c(e));
      }
      class c {
        constructor(e) {
          this.notifier = e;
        }
        call(e, t) {
          const n = new s(e),
            i = (0, o.ft)(this.notifier, new o.IY(n));
          return i && !n.seenValue ? (n.add(i), t.subscribe(n)) : n;
        }
      }
      class s extends o.Ds {
        constructor(e) {
          (super(e), (this.seenValue = !1));
        }
        notifyNext() {
          ((this.seenValue = !0), this.complete());
        }
        notifyComplete() {}
      }
    },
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
    79589: function (e, t, n) {
      (n.r(t),
        n.d(t, {
          TopupPricesPageModule: function () {
            return G;
          },
        }));
      var o = n(38583),
        i = n(3679),
        c = n(94490),
        s = n(34481),
        r = n(97582),
        a = n(85650),
        l = n(79765),
        p = n(46782),
        d = n(88720),
        u = n(5469),
        g = n(88270),
        h = n(71276),
        _ = n(48129);
      function f(e, t) {
        if ((1 & e && (d.TgZ(0, "strong", 6), d._uU(1), d.qZA()), 2 & e)) {
          const e = d.oxw(2);
          (d.xp6(1), d.Oqu(e.status.title));
        }
      }
      function b(e, t) {
        if (
          (1 & e &&
            (d.TgZ(0, "div", 1),
            d._UZ(1, "ion-icon", 2),
            d.TgZ(2, "div", 3),
            d.YNc(3, f, 2, 1, "strong", 4),
            d.TgZ(4, "span", 5),
            d._uU(5),
            d.qZA(),
            d.qZA(),
            d.qZA()),
          2 & e)
        ) {
          const e = d.oxw();
          (d.ekj("osb--info", "info" === e.effectiveSeverity)(
            "osb--warning",
            "warning" === e.effectiveSeverity,
          )("osb--error", "error" === e.effectiveSeverity)(
            "osb--compact",
            e.compact,
          ),
            d.uIk("data-flag-id", e.status.id || null),
            d.xp6(1),
            d.Q6J("name", e.iconName),
            d.xp6(2),
            d.Q6J("ngIf", e.status.title),
            d.xp6(2),
            d.Oqu(e.status.message));
        }
      }
      let m = (() => {
        class e {
          constructor() {
            ((this.status = null), (this.compact = !1));
          }
          get effectiveSeverity() {
            if (!this.status) return "info";
            if (this.status.is_disconnected) return "error";
            const e = this.status.severity;
            return "info" === e || "warning" === e || "error" === e
              ? e
              : "info";
          }
          get iconName() {
            switch (this.effectiveSeverity) {
              case "error":
                return "close-circle";
              case "warning":
                return "warning";
              default:
                return "information-circle";
            }
          }
        }
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵcmp = d.Xpm({
            type: e,
            selectors: [["app-operator-status-banner"]],
            inputs: { status: "status", compact: "compact" },
            decls: 1,
            vars: 1,
            consts: [
              [
                "class",
                "osb",
                "role",
                "alert",
                3,
                "osb--info",
                "osb--warning",
                "osb--error",
                "osb--compact",
                4,
                "ngIf",
              ],
              ["role", "alert", 1, "osb"],
              ["aria-hidden", "true", 1, "osb__icon", 3, "name"],
              [1, "osb__body"],
              ["class", "osb__title", 4, "ngIf"],
              [1, "osb__message"],
              [1, "osb__title"],
            ],
            template: function (e, t) {
              (1 & e && d.YNc(0, b, 6, 12, "div", 0),
                2 & e && d.Q6J("ngIf", t.status && t.status.message));
            },
            directives: [o.O5, c.gu],
            styles: [
              ".osb[_ngcontent-%COMP%]{display:flex;align-items:flex-start;grid-gap:10px;gap:10px;padding:10px 12px;border-radius:10px;border:1px solid transparent;margin-top:6px;font-size:13px;line-height:1.4}.osb__icon[_ngcontent-%COMP%]{flex:0 0 auto;font-size:20px;margin-top:1px}.osb__body[_ngcontent-%COMP%]{flex:1 1 auto;min-width:0;display:flex;flex-direction:column;grid-gap:2px;gap:2px}.osb__title[_ngcontent-%COMP%]{font-weight:700;font-size:13px}.osb__message[_ngcontent-%COMP%]{font-weight:500;font-size:13px;word-wrap:break-word}.osb--info[_ngcontent-%COMP%]{background:#eff6ff;border-color:#bfdbfe;color:#1e3a8a}.osb--info[_ngcontent-%COMP%]   .osb__icon[_ngcontent-%COMP%]{color:#2563eb}.osb--warning[_ngcontent-%COMP%]{background:#fffbeb;border-color:#fde68a;color:#78350f}.osb--warning[_ngcontent-%COMP%]   .osb__icon[_ngcontent-%COMP%]{color:#d97706}.osb--error[_ngcontent-%COMP%]{background:#fef2f2;border-color:#fecaca;color:#7f1d1d}.osb--error[_ngcontent-%COMP%]   .osb__icon[_ngcontent-%COMP%]{color:#dc2626}.osb--compact[_ngcontent-%COMP%]{padding:8px 10px;font-size:12px;border-radius:8px;margin:8px 12px}.osb--compact[_ngcontent-%COMP%]   .osb__icon[_ngcontent-%COMP%]{font-size:16px}.osb--compact[_ngcontent-%COMP%]   .osb__title[_ngcontent-%COMP%], .osb--compact[_ngcontent-%COMP%]   .osb__message[_ngcontent-%COMP%]{font-size:12px}",
            ],
            changeDetection: 0,
          })),
          e
        );
      })();
      var T = n(99656);
      function v(e, t) {
        if (
          (1 & e &&
            (d.TgZ(0, "span", 25), d._uU(1), d.ALo(2, "flagEmoji"), d.qZA()),
          2 & e)
        ) {
          const e = d.oxw();
          (d.xp6(1),
            d.hij(
              " ",
              d.lcZ(
                2,
                1,
                null == e.contactSelected
                  ? null
                  : e.contactSelected.country_code,
              ),
              " ",
            ));
        }
      }
      function x(e, t) {
        if ((1 & e && (d.TgZ(0, "ion-badge", 26), d._uU(1), d.qZA()), 2 & e)) {
          const e = d.oxw();
          (d.xp6(1), d.hij(" ", e.topups.length, " "));
        }
      }
      function y(e, t) {
        if (1 & e) {
          const e = d.EpF();
          (d.TgZ(0, "ion-toolbar", 27),
            d.TgZ(1, "ion-col", 28),
            d.TgZ(2, "div", 29),
            d.TgZ(3, "button", 30),
            d.NdJ("click", function () {
              d.CHM(e);
              const t = d.oxw();
              return (
                (t.sendTopupTypeSelected = t.topupTypes.TOPUP.type),
                t.segmentTopupTypeChanged({
                  detail: { value: t.topupTypes.TOPUP.type },
                })
              );
            }),
            d._uU(4),
            d.ALo(5, "translate"),
            d.qZA(),
            d.TgZ(6, "button", 30),
            d.NdJ("click", function () {
              d.CHM(e);
              const t = d.oxw();
              return (
                (t.sendTopupTypeSelected = t.topupTypes.BUNDLE.type),
                t.segmentTopupTypeChanged({
                  detail: { value: t.topupTypes.BUNDLE.type },
                })
              );
            }),
            d._uU(7),
            d.ALo(8, "translate"),
            d.qZA(),
            d.qZA(),
            d.qZA(),
            d.qZA());
        }
        if (2 & e) {
          const e = d.oxw();
          (d.xp6(2),
            d.Udp(
              "--seg-x",
              e.sendTopupTypeSelected === e.topupTypes.BUNDLE.type
                ? "100%"
                : "0%",
            ),
            d.xp6(1),
            d.ekj(
              "active",
              e.sendTopupTypeSelected === e.topupTypes.TOPUP.type,
            ),
            d.xp6(1),
            d.hij(" ", d.lcZ(5, 8, "cell_topup_page.send_balance"), " "),
            d.xp6(2),
            d.ekj(
              "active",
              e.sendTopupTypeSelected === e.topupTypes.BUNDLE.type,
            ),
            d.xp6(1),
            d.hij(" ", d.lcZ(8, 10, "cell_topup_page.plans"), " "));
        }
      }
      function C(e, t) {
        if (
          (1 & e &&
            (d.TgZ(0, "ion-toolbar", 31),
            d._UZ(1, "app-operator-status-banner", 32),
            d.qZA()),
          2 & e)
        ) {
          const e = d.oxw();
          (d.xp6(1),
            d.Q6J(
              "status",
              null == e.providerSelected ? null : e.providerSelected.status,
            ));
        }
      }
      function S(e, t) {
        if ((1 & e && d._UZ(0, "img", 10), 2 & e)) {
          const e = d.oxw(3);
          d.Q6J(
            "src",
            null == e.providerSelected ? null : e.providerSelected.logo_url,
            d.LSH,
          );
        }
      }
      function O(e, t) {
        if (
          (1 & e &&
            (d.TgZ(0, "div", 35),
            d.TgZ(1, "ion-label"),
            d._uU(2),
            d.ALo(3, "translate"),
            d.qZA(),
            d.YNc(4, S, 1, 1, "img", 36),
            d.qZA()),
          2 & e)
        ) {
          const e = d.oxw(2);
          (d.xp6(2),
            d.hij(" ", d.lcZ(3, 2, "cell_topup_page.select_qty"), " "),
            d.xp6(2),
            d.Q6J(
              "ngIf",
              e.contactSelected &&
                e.providerSelected &&
                (e.providerTopupList.length || e.providerBundlesList.length),
            ));
        }
      }
      function P(e, t) {
        if ((1 & e && d._UZ(0, "img", 10), 2 & e)) {
          const e = d.oxw(3);
          d.Q6J(
            "src",
            null == e.providerSelected ? null : e.providerSelected.logo_url,
            d.LSH,
          );
        }
      }
      function Z(e, t) {
        if (
          (1 & e &&
            (d.TgZ(0, "div", 35),
            d.TgZ(1, "ion-label"),
            d._uU(2),
            d.ALo(3, "translate"),
            d.qZA(),
            d.YNc(4, P, 1, 1, "img", 36),
            d.qZA()),
          2 & e)
        ) {
          const e = d.oxw(2);
          (d.xp6(2),
            d.hij(" ", d.lcZ(3, 2, "cell_topup_page.select_plan"), " "),
            d.xp6(2),
            d.Q6J(
              "ngIf",
              e.contactSelected &&
                e.providerSelected &&
                (e.providerTopupList.length || e.providerBundlesList.length),
            ));
        }
      }
      function M(e, t) {
        if (
          (1 & e &&
            (d.TgZ(0, "ion-toolbar", 33),
            d.YNc(1, O, 5, 4, "div", 34),
            d.YNc(2, Z, 5, 4, "div", 34),
            d.qZA()),
          2 & e)
        ) {
          const e = d.oxw();
          (d.xp6(1),
            d.Q6J("ngIf", e.sendTopupTypeSelected == e.topupTypes.TOPUP.type),
            d.xp6(1),
            d.Q6J("ngIf", e.sendTopupTypeSelected == e.topupTypes.BUNDLE.type));
        }
      }
      function A(e, t) {
        (1 & e &&
          (d.TgZ(0, "ion-toolbar"),
          d.TgZ(1, "ion-col", 37),
          d.TgZ(2, "div"),
          d.TgZ(3, "ion-label", 35),
          d._uU(4),
          d.ALo(5, "translate"),
          d.qZA(),
          d.qZA(),
          d.qZA(),
          d.qZA()),
          2 & e &&
            (d.xp6(4), d.Oqu(d.lcZ(5, 1, "cell_topup_page.select_operator"))));
      }
      const k = function (e) {
        return { active: e };
      };
      function w(e, t) {
        if (1 & e) {
          const e = d.EpF();
          (d.TgZ(0, "ion-card", 40),
            d.NdJ("click", function () {
              const t = d.CHM(e).$implicit;
              return (d.oxw(2).providerSelected = t);
            }),
            d.TgZ(1, "ion-row", 41),
            d.TgZ(2, "ion-col", 42),
            d.TgZ(3, "div"),
            d.TgZ(4, "div", 43),
            d._UZ(5, "img", 10),
            d.qZA(),
            d.qZA(),
            d.qZA(),
            d.TgZ(6, "ion-col", 42),
            d.TgZ(7, "div"),
            d._UZ(8, "ion-img", 44),
            d.qZA(),
            d.qZA(),
            d.TgZ(9, "ion-col", 45),
            d.TgZ(10, "div", 46),
            d.TgZ(11, "h2", 47),
            d._uU(12),
            d.qZA(),
            d.qZA(),
            d.qZA(),
            d.qZA(),
            d.qZA());
        }
        if (2 & e) {
          const e = t.$implicit,
            n = d.oxw(2);
          (d.Q6J(
            "ngClass",
            d.VKq(
              4,
              k,
              (null == n.providerSelected
                ? null
                : n.providerSelected.provider_code) == e.provider_code,
            ),
          ),
            d.xp6(5),
            d.Q6J(
              "src",
              (null == n.providerSelected
                ? null
                : n.providerSelected.provider_code) == e.provider_code
                ? "../assets/imgs/checkbox_selected.svg"
                : "../assets/imgs/checkbox.svg",
              d.LSH,
            ),
            d.xp6(3),
            d.Q6J("src", e.logo_url),
            d.xp6(4),
            d.hij(" ", e.name, ""));
        }
      }
      function q(e, t) {
        if (
          (1 & e &&
            (d.TgZ(0, "ion-col", 38),
            d.YNc(1, w, 13, 6, "ion-card", 39),
            d.qZA()),
          2 & e)
        ) {
          const e = d.oxw();
          (d.xp6(1),
            d.Q6J("ngForOf", e.providerList)("ngForTrackBy", e.trackByFn));
        }
      }
      function L(e, t) {
        if ((1 & e && d._UZ(0, "h1", 58), 2 & e)) {
          const e = d.oxw().$implicit;
          d.Q6J("innerHTML", e.display_title, d.oJD);
        }
      }
      function I(e, t) {
        if ((1 & e && d._UZ(0, "p", 58), 2 & e)) {
          const e = d.oxw().$implicit;
          d.Q6J("innerHTML", e.display_subtitle, d.oJD);
        }
      }
      function U(e, t) {
        if (
          (1 & e &&
            (d.TgZ(0, "div", 59),
            d._UZ(1, "ion-badge", 60),
            d.TgZ(2, "div", 61),
            d.TgZ(3, "h2", 62),
            d._uU(4),
            d.qZA(),
            d.TgZ(5, "h2", 63),
            d._uU(6),
            d.qZA(),
            d.qZA(),
            d.qZA()),
          2 & e)
        ) {
          const e = d.oxw().$implicit;
          (d.xp6(1),
            d.Q6J("innerHTML", e.discount_label, d.oJD),
            d.xp6(3),
            d.hij(" ", e.display_discount, " "),
            d.xp6(2),
            d.Oqu(e.display_price));
        }
      }
      function E(e, t) {
        if (
          (1 & e &&
            (d.TgZ(0, "div"), d.TgZ(1, "h2", 63), d._uU(2), d.qZA(), d.qZA()),
          2 & e)
        ) {
          const e = d.oxw().$implicit;
          (d.xp6(2), d.Oqu(e.display_price));
        }
      }
      const B = function (e) {
        return { hasDiscount: e };
      };
      function J(e, t) {
        if (1 & e) {
          const e = d.EpF();
          (d.TgZ(0, "ion-card", 52),
            d.NdJ("click", function (t) {
              const n = d.CHM(e),
                o = n.$implicit,
                i = n.index;
              return d.oxw(2).changeFaceValue(o, i, t);
            }),
            d.TgZ(1, "ion-row", 53),
            d.TgZ(2, "ion-col", 54),
            d.TgZ(3, "ion-row"),
            d.TgZ(4, "ion-col", 37),
            d.YNc(5, L, 1, 1, "h1", 55),
            d.YNc(6, I, 1, 1, "p", 55),
            d.qZA(),
            d.qZA(),
            d.qZA(),
            d.TgZ(7, "ion-col", 56),
            d.YNc(8, U, 7, 3, "div", 57),
            d.YNc(9, E, 3, 1, "div", 15),
            d.qZA(),
            d.qZA(),
            d.qZA());
        }
        if (2 & e) {
          const e = t.$implicit,
            n = t.index,
            o = d.oxw(2);
          (d.Q6J("id", "TOPUP-" + n)(
            "ngClass",
            d.VKq(
              7,
              k,
              n === o.faceValueSelectedIndex &&
                o.sendTopupTypeSelected === o.topupTypes.TOPUP.type,
            ),
          ),
            d.xp6(5),
            d.Q6J("ngIf", e.display_title && "" != e.display_title),
            d.xp6(1),
            d.Q6J("ngIf", e.display_subtitle),
            d.xp6(1),
            d.Q6J("ngClass", d.VKq(9, B, e.display_discount)),
            d.xp6(1),
            d.Q6J("ngIf", e.display_discount),
            d.xp6(1),
            d.Q6J("ngIf", !e.display_discount));
        }
      }
      function F(e, t) {
        if (
          (1 & e &&
            (d.TgZ(0, "ion-col", 37, 48),
            d.TgZ(2, "div", 49, 50),
            d.YNc(4, J, 10, 11, "ion-card", 51),
            d.qZA(),
            d.qZA()),
          2 & e)
        ) {
          const e = d.oxw();
          (d.xp6(4),
            d.Q6J("ngForOf", e.providerTopupList)("ngForTrackBy", e.trackByFn));
        }
      }
      function N(e, t) {
        if ((1 & e && (d._UZ(0, "h2", 78), d.ALo(1, "uppercase")), 2 & e)) {
          const e = d.oxw().$implicit;
          d.Q6J("innerHTML", d.lcZ(1, 1, e.display_title), d.oJD);
        }
      }
      function Q(e, t) {
        if ((1 & e && d._UZ(0, "h2", 79), 2 & e)) {
          const e = d.oxw().$implicit;
          d.Q6J("innerHTML", e.display_discount, d.oJD);
        }
      }
      function V(e, t) {
        if ((1 & e && d._UZ(0, "h2", 80), 2 & e)) {
          const e = d.oxw().$implicit;
          d.Q6J("innerHTML", e.display_price, d.oJD);
        }
      }
      function z(e, t) {
        if (1 & e) {
          const e = d.EpF();
          (d.TgZ(0, "ion-card", 68),
            d.NdJ("click", function (t) {
              const n = d.CHM(e),
                o = n.$implicit,
                i = n.index;
              return d.oxw(2).changeFaceValue(o, i, t);
            }),
            d.TgZ(1, "ion-row", 69),
            d.TgZ(2, "ion-col", 70),
            d.TgZ(3, "div"),
            d.TgZ(4, "div", 43),
            d._UZ(5, "img", 71),
            d.qZA(),
            d.qZA(),
            d.qZA(),
            d.TgZ(6, "ion-col", 72),
            d.TgZ(7, "div", 46),
            d.YNc(8, N, 2, 3, "h2", 73),
            d._UZ(9, "h2", 74),
            d._UZ(10, "div", 75),
            d.YNc(11, Q, 1, 1, "h2", 76),
            d.YNc(12, V, 1, 1, "h2", 77),
            d.qZA(),
            d.qZA(),
            d.qZA(),
            d.qZA());
        }
        if (2 & e) {
          const e = t.$implicit,
            n = t.index,
            o = d.oxw(2);
          (d.Q6J("id", "BUNDLE-" + n)(
            "ngClass",
            d.VKq(
              7,
              k,
              n === o.faceValueSelectedIndex &&
                o.sendTopupTypeSelected === o.topupTypes.BUNDLE.type,
            ),
          ),
            d.xp6(5),
            d.Q6J(
              "src",
              n === o.faceValueSelectedIndex &&
                o.sendTopupTypeSelected === o.topupTypes.BUNDLE.type
                ? "../assets/imgs/checkbox_selected.svg"
                : "../assets/imgs/checkbox.svg",
              d.LSH,
            ),
            d.xp6(3),
            d.Q6J("ngIf", e.display_title && "" != e.display_title),
            d.xp6(1),
            d.Q6J("innerHTML", e.display_subtitle, d.oJD),
            d.xp6(2),
            d.Q6J("ngIf", e.display_discount),
            d.xp6(1),
            d.Q6J("ngIf", e.display_price));
        }
      }
      function Y(e, t) {
        if (
          (1 & e &&
            (d.TgZ(0, "ion-col", 37, 64),
            d.TgZ(2, "div", 65, 66),
            d.YNc(4, z, 13, 9, "ion-card", 67),
            d.qZA(),
            d.qZA()),
          2 & e)
        ) {
          const e = d.oxw();
          (d.xp6(4),
            d.Q6J("ngForOf", e.providerBundlesList)(
              "ngForTrackBy",
              e.trackByFn,
            ));
        }
      }
      function D(e, t) {
        if (1 & e) {
          const e = d.EpF();
          (d.TgZ(0, "ion-button", 81),
            d.NdJ("click", function () {
              return (d.CHM(e), d.oxw().addTopUp());
            }),
            d._UZ(1, "ion-icon", 82),
            d._uU(2),
            d.ALo(3, "translate"),
            d.qZA());
        }
        if (2 & e) {
          const e = d.oxw();
          (d.ekj("visible", e.faceValueSelected),
            d.Q6J("disabled", e.isOperatorDisconnected),
            d.xp6(2),
            d.hij(" ", d.lcZ(3, 4, "cell_topup_page.add_to_cart"), " "));
        }
      }
      function H(e, t) {
        if (1 & e) {
          const e = d.EpF();
          (d.TgZ(0, "ion-button", 83),
            d.NdJ("click", function () {
              return (d.CHM(e), d.oxw().selectProvider());
            }),
            d._uU(1),
            d.ALo(2, "translate"),
            d.qZA());
        }
        if (2 & e) {
          const e = d.oxw();
          (d.Q6J("disabled", !e.providerSelected),
            d.xp6(1),
            d.hij(" ", d.lcZ(2, 2, "cell_topup_page.continue"), " "));
        }
      }
      const j = function (e) {
          return { "header-bg": e };
        },
        $ = [
          {
            path: "",
            component: (() => {
              class e {
                constructor(e, t, n, o, i, c, s, r, a) {
                  ((this.route = e),
                    (this.navCtrl = t),
                    (this._translate = n),
                    (this._utilsService = o),
                    (this._topupService = i),
                    (this._analyticsService = c),
                    (this.platform = s),
                    (this.cdr = r),
                    (this.alertCtrl = a),
                    (this.scrollHeader = !1),
                    (this.topups = []),
                    (this.topupTypes = {
                      MOBILE: { type: "MOBILE" },
                      NAUTA: { type: "NAUTA" },
                      TOPUP: { type: "TOPUP" },
                      BUNDLE: { type: "BUNDLE" },
                    }),
                    (this.contactSelected = null),
                    (this.providerSelected = null),
                    (this.faceValueSelected = null),
                    (this.faceValueSelectedIndex = null),
                    (this.providerList = []),
                    (this.providerTopupList = []),
                    (this.providerBundlesList = []),
                    (this.currentTopupType = this.topupTypes.MOBILE),
                    (this.sendTopupTypeSelected = this.topupTypes.TOPUP.type),
                    (this.onBackButtonEvent = null),
                    (this.destroy$ = new l.xQ()));
                }
                get isOperatorDisconnected() {
                  return !!(
                    this.providerSelected &&
                    this.providerSelected.status &&
                    this.providerSelected.status.is_disconnected
                  );
                }
                ngOnInit() {}
                ionViewWillEnter() {
                  return (0, r.mG)(this, void 0, void 0, function* () {
                    (this.getTranslations(),
                      this.route.queryParams
                        .pipe((0, p.R)(this.destroy$))
                        .subscribe((e) => {
                          ((this.contactSelected = e.contact_selected),
                            (this.providerSelected = e.provider_selected),
                            (this.currentTopupType =
                              "NAUTA" === e.type
                                ? this.topupTypes.NAUTA
                                : this.topupTypes.MOBILE),
                            "object" != typeof this.contactSelected
                              ? this.navCtrl.navigateRoot("/home")
                              : (this.loadTopups(),
                                this.providerSelected
                                  ? this.selectProvider()
                                  : ((this.providerList = e.provider_list),
                                    (this.selectOperator = !1))),
                            this.cdr.markForCheck());
                        }),
                      this.platform.ready().then(() => {
                        this.onBackButtonEvent =
                          this.platform.backButton.subscribeWithPriority(
                            1,
                            (e) => {
                              this.goBack();
                            },
                          );
                      }));
                  });
                }
                ionViewDidEnter() {
                  this.contactSelected &&
                    "object" == typeof this.contactSelected &&
                    (this._analyticsService.setFirebaseScreenName(
                      "topup_prices",
                      "CellTopupPage_Prices",
                    ),
                    this._analyticsService.logFirebaseEvent(
                      this._analyticsService.CUSTOM_EVENTS
                        .RR_PAGE_VIEW_TOPUP_PRICES,
                    ),
                    this.logContentViewEvent(this.route.snapshot.queryParams));
                }
                ngOnDestroy() {
                  (this.onBackButtonEvent.unsubscribe(),
                    this.destroy$.next(),
                    this.destroy$.complete());
                }
                loadTopups() {
                  this._topupService.getTopups().then((e) => {
                    ((this.topups = e), this.cdr.markForCheck());
                  });
                }
                selectProvider() {
                  let e = null;
                  for (let t = 0; t < this.contactSelected.info.length; t++)
                    if (
                      this.contactSelected.info[
                        t
                      ].provider.name.toUpperCase() ===
                      this.providerSelected.name.toUpperCase()
                    )
                      for (
                        let n = 0;
                        n < this.contactSelected.info[t].prices.length;
                        n++
                      ) {
                        switch (this.contactSelected.info[t].transfer_type) {
                          case this.topupTypes.TOPUP.type:
                            this.providerTopupList.push(
                              this.contactSelected.info[t].prices[n],
                            );
                            break;
                          case this.topupTypes.BUNDLE.type:
                            (this.contactSelected.info[t].prices[n]
                              .showBundleInTopupList &&
                              this.providerTopupList.push(
                                this.contactSelected.info[t].prices[n],
                              ),
                              this.providerBundlesList.push(
                                this.contactSelected.info[t].prices[n],
                              ));
                        }
                        this.contactSelected.info[t]
                          .force_topup_type_selected &&
                          (e = this.contactSelected.info[t].transfer_type);
                      }
                  (this.setTopupType(e),
                    !1 === this.selectOperator && (this.selectOperator = !0));
                }
                segmentTopupTypeChanged(e) {
                  this.setTopupType(e.detail.value);
                }
                setTopupType(e) {
                  (e
                    ? (this.sendTopupTypeSelected = e)
                    : this.providerBundlesList.length
                      ? this.providerTopupList.length ||
                        (this.sendTopupTypeSelected =
                          this.topupTypes.BUNDLE.type)
                      : (this.sendTopupTypeSelected =
                          this.topupTypes.TOPUP.type),
                    (this.faceValueSelected = null),
                    (this.faceValueSelectedIndex = null),
                    this.setDefaultValue());
                }
                setDefaultValue() {
                  if (this.sendTopupTypeSelected === this.topupTypes.TOPUP.type)
                    for (let e = 0; e < this.providerTopupList.length; e++)
                      this.providerTopupList[e].is_default &&
                        ((this.faceValueSelected = this.providerTopupList[e]),
                        (this.faceValueSelectedIndex = e));
                  else
                    for (let e = 0; e < this.providerBundlesList.length; e++)
                      this.providerBundlesList[e].is_default &&
                        ((this.faceValueSelected = this.providerBundlesList[e]),
                        (this.faceValueSelectedIndex = e),
                        setTimeout(() => {
                          this.setScrollPosition(e);
                        }, 50));
                }
                changeFaceValue(e, t, n) {
                  ((this.faceValueSelected = e),
                    (this.faceValueSelectedIndex = t));
                }
                setScrollPosition(e, t = !1) {
                  let n,
                    o,
                    i = document.getElementById(
                      `${this.sendTopupTypeSelected}-${e}`,
                    ).offsetTop,
                    c = this.content.el.offsetHeight;
                  ((n = i > 0.3 * c ? i - 0.3 * c : 0),
                    (o = t ? 200 : 0),
                    this.content.scrollToPoint(null, n, o));
                }
                addTopUp() {
                  return (0, r.mG)(this, void 0, void 0, function* () {
                    if (this.isOperatorDisconnected) {
                      const e = this.providerSelected.status;
                      return void (yield (yield this.alertCtrl.create({
                        cssClass: "custom-alert",
                        header:
                          e.title ||
                          this._translate.instant(
                            "cell_topup_page.operator_unavailable_title",
                          ),
                        message:
                          e.message ||
                          this._translate.instant(
                            "cell_topup_page.operator_unavailable_msg",
                          ),
                        buttons: [
                          {
                            text: this._translate.instant(
                              "cell_topup_page.operator_unavailable_accept",
                            ),
                            cssClass: "custom-alert-accept-btn",
                          },
                        ],
                      })).present());
                    }
                    let e = {
                      faceValueSelected: this.faceValueSelected,
                      contactSelected: this.contactSelected,
                      providerSelected: this.providerSelected,
                      sendTopupTypeSelected: this.sendTopupTypeSelected,
                    };
                    this._topupService
                      .removeTopup(this.contactSelected)
                      .then((t) => {
                        this._topupService.addTopup(e).then((t) => {
                          ((this.contactSelected = null),
                            this.cdr.markForCheck(),
                            this.logAddToCartEvent(e),
                            this._analyticsService.trackCustomerIoEvent(
                              "cart_product_selected",
                              {
                                product_type: "topup",
                                topup_type: e.sendTopupTypeSelected || "TOPUP",
                                country: e.contactSelected.country_code,
                                amount: e.faceValueSelected.face_value,
                                receive_amount:
                                  e.faceValueSelected.received_value,
                                received_text:
                                  e.faceValueSelected.received_message || "",
                                sku_code: e.faceValueSelected.sku_code || "",
                                operator: e.providerSelected.name,
                              },
                            ),
                            sessionStorage.setItem("rr_cart_added", "1"),
                            this.goToSummary());
                        });
                      });
                  });
                }
                goBack() {
                  !0 === this.selectOperator
                    ? this.resetOperator()
                    : this.navCtrl.navigateBack("/topup-contact", {
                        queryParams: { type: this.currentTopupType.type },
                      });
                }
                resetOperator() {
                  ((this.providerSelected = null),
                    (this.selectOperator = !1),
                    (this.providerTopupList = []),
                    (this.providerBundlesList = []));
                }
                goToSummary() {
                  this.navCtrl.navigateForward("/topup-summary", {
                    queryParams: { type: this.currentTopupType.type },
                  });
                }
                onScroll(e) {
                  ((this.scrollHeader = e.detail.scrollTop >= a.V),
                    this.cdr.markForCheck());
                }
                getTranslations() {
                  (this._translate
                    .get("cell_topup_page.nauta")
                    .subscribe((e) => {
                      ((this.nautaTxt = e), this.cdr.markForCheck());
                    }),
                    this._translate
                      .get("cell_topup_page.mobile")
                      .subscribe((e) => {
                        ((this.mobileTxt = e), this.cdr.markForCheck());
                      }),
                    this._translate
                      .get("cell_topup_page.recharge2")
                      .subscribe((e) => {
                        ((this.rechargeTxt = e), this.cdr.markForCheck());
                      }),
                    this._translate
                      .get("cell_topup_page.added")
                      .subscribe((e) => {
                        ((this.addedTxt = e), this.cdr.markForCheck());
                      }),
                    this._translate
                      .get("cell_topup_page.nauta2")
                      .subscribe((e) => {
                        ((this.nauta2Txt = e), this.cdr.markForCheck());
                      }),
                    this._translate
                      .get("cell_topup_page.number")
                      .subscribe((e) => {
                        ((this.numberTxt = e), this.cdr.markForCheck());
                      }),
                    this._translate
                      .get("cell_topup_page.nauta_email")
                      .subscribe((e) => {
                        ((this.nautaEmail = e), this.cdr.markForCheck());
                      }),
                    this._translate
                      .get("cell_topup_page.nauta_topup")
                      .subscribe((e) => {
                        ((this.nautaTopup = e), this.cdr.markForCheck());
                      }),
                    this._translate
                      .get("cell_topup_page.mobile_topup")
                      .subscribe((e) => {
                        ((this.mobileTopup = e), this.cdr.markForCheck());
                      }));
                }
                goToSupportChat() {
                  this._utilsService.openSupportChat();
                }
                getFlagEmoji(e) {
                  return this._utilsService.getFlagEmoji(e);
                }
                logContentViewEvent(e) {
                  const t = {
                    items: [
                      this._topupService.getTopupInfoForAnalyticService(
                        e,
                        "FIREBASE",
                        "view_item",
                      ),
                    ],
                  };
                  this._analyticsService.logFirebaseEvent(
                    this._analyticsService.FIREBASE_EVENTS.VIEW_ITEM,
                    t,
                  );
                  let n = this._topupService.getTopupInfoForAnalyticService(
                    e,
                    "FACEBOOK",
                    "fb_mobile_content_view",
                  );
                  this._analyticsService.logFacebookEvent(
                    this._analyticsService.FACEBOOK_EVENTS.CONTENT_VIEW,
                    n,
                  );
                }
                logAddToCartEvent(e) {
                  const t = {
                    currency: e.faceValueSelected.local_currency,
                    value: e.faceValueSelected.price_after_discount,
                    items: [
                      this._topupService.getTopupInfoForAnalyticService(
                        e,
                        "FIREBASE",
                      ),
                    ],
                  };
                  this._analyticsService.logFirebaseEvent(
                    this._analyticsService.FIREBASE_EVENTS.ADD_TO_CART,
                    t,
                  );
                  const n = this._topupService.getTopupInfoForAnalyticService(
                    e,
                    "FACEBOOK",
                    "fb_mobile_add_to_cart",
                  );
                  this._analyticsService.logFacebookEvent(
                    this._analyticsService.FACEBOOK_EVENTS.ADD_TO_CART,
                    n,
                  );
                }
                trackByFn(e, t) {
                  return (null == t ? void 0 : t.id) || e;
                }
              }
              return (
                (e.ɵfac = function (t) {
                  return new (t || e)(
                    d.Y36(s.gz),
                    d.Y36(c.SH),
                    d.Y36(u.sK),
                    d.Y36(g.F),
                    d.Y36(h.F),
                    d.Y36(_.y),
                    d.Y36(c.t4),
                    d.Y36(d.sBO),
                    d.Y36(c.Br),
                  );
                }),
                (e.ɵcmp = d.Xpm({
                  type: e,
                  selectors: [["app-topup-prices"]],
                  viewQuery: function (e, t) {
                    if ((1 & e && d.Gf(c.W2, 5), 2 & e)) {
                      let e;
                      d.iGM((e = d.CRH())) && (t.content = e.first);
                    }
                  },
                  decls: 31,
                  vars: 18,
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
                    [1, "title-contact-name"],
                    ["class", "avatar-flag", 4, "ngIf"],
                    [1, "title-contact-phone"],
                    ["slot", "end"],
                    [1, "cart-button", 3, "click"],
                    [3, "src"],
                    ["slot", "end", "class", "cart-badge", 4, "ngIf"],
                    [
                      "class",
                      "custom-toolbar-searchbar segment-toolbar",
                      4,
                      "ngIf",
                    ],
                    ["class", "osb-toolbar", 4, "ngIf"],
                    [
                      "class",
                      "custom-toolbar-searchbar",
                      "style",
                      "margin-bottom: 0px;",
                      4,
                      "ngIf",
                    ],
                    [4, "ngIf"],
                    ["fullscreen", "true", 3, "scrollEvents", "ionScroll"],
                    [
                      "size",
                      "12",
                      "class",
                      "ion-no-padding ion-padding-top",
                      4,
                      "ngIf",
                    ],
                    ["size", "12", 4, "ngIf"],
                    ["id", "footer-add-topup", 1, "ion-no-border"],
                    [
                      "class",
                      "custom-btn custom-blue-btn rr-slide-up",
                      3,
                      "visible",
                      "disabled",
                      "click",
                      4,
                      "ngIf",
                    ],
                    [
                      "class",
                      "custom-btn custom-blue-btn",
                      3,
                      "disabled",
                      "click",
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
                    [1, "avatar-flag"],
                    ["slot", "end", 1, "cart-badge"],
                    [1, "custom-toolbar-searchbar", "segment-toolbar"],
                    ["size", "12", 1, "ion-no-padding"],
                    [1, "rr-segmented"],
                    ["type", "button", 1, "rr-seg-item", 3, "click"],
                    [1, "osb-toolbar"],
                    [3, "status"],
                    [1, "custom-toolbar-searchbar", 2, "margin-bottom", "0px"],
                    ["class", "section-title", 4, "ngIf"],
                    [1, "section-title"],
                    [3, "src", 4, "ngIf"],
                    ["size", "12"],
                    ["size", "12", 1, "ion-no-padding", "ion-padding-top"],
                    [
                      "class",
                      "custom-card select-provider",
                      3,
                      "ngClass",
                      "click",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [
                      1,
                      "custom-card",
                      "select-provider",
                      3,
                      "ngClass",
                      "click",
                    ],
                    [
                      1,
                      "h-100",
                      2,
                      "display",
                      "flex",
                      "align-content",
                      "center",
                    ],
                    ["size", "3"],
                    [1, "checkbox-container"],
                    [
                      2,
                      "max-width",
                      "62px!important",
                      "max-height",
                      "62px!important",
                      3,
                      "src",
                    ],
                    ["size", "6"],
                    [1, "text-container"],
                    [1, "first-line"],
                    ["balanceContainer", ""],
                    [1, "send-balance-container"],
                    ["sendBalance", ""],
                    [
                      "class",
                      "custom-card send-balance",
                      3,
                      "id",
                      "ngClass",
                      "click",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [
                      1,
                      "custom-card",
                      "send-balance",
                      3,
                      "id",
                      "ngClass",
                      "click",
                    ],
                    [1, "h-100", "w-100"],
                    ["size", "9", 1, "currency-box"],
                    [3, "innerHTML", 4, "ngIf"],
                    ["size", "3", 1, "price-box", 3, "ngClass"],
                    ["class", "discount-container", 4, "ngIf"],
                    [3, "innerHTML"],
                    [1, "discount-container"],
                    ["color", "warning", 3, "innerHTML"],
                    [1, "price-container"],
                    [1, "price-before-discount"],
                    [1, "price"],
                    ["planContainer", ""],
                    [1, "select-plan-container"],
                    ["selectPlan", ""],
                    [
                      "class",
                      "custom-card select-plan",
                      3,
                      "id",
                      "ngClass",
                      "click",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [
                      1,
                      "custom-card",
                      "select-plan",
                      3,
                      "id",
                      "ngClass",
                      "click",
                    ],
                    [1, "h-100"],
                    ["size", "2"],
                    ["alt", "", 3, "src"],
                    ["size", "10"],
                    ["class", "first-line", 3, "innerHTML", 4, "ngIf"],
                    [1, "second-line", 3, "innerHTML"],
                    [1, "separator-line"],
                    [
                      "class",
                      "price-before-discount",
                      "style",
                      "font-size: 14px!important; text-align: center!important;",
                      3,
                      "innerHTML",
                      4,
                      "ngIf",
                    ],
                    ["class", "third-line", 3, "innerHTML", 4, "ngIf"],
                    [1, "first-line", 3, "innerHTML"],
                    [
                      1,
                      "price-before-discount",
                      2,
                      "font-size",
                      "14px!important",
                      "text-align",
                      "center!important",
                      3,
                      "innerHTML",
                    ],
                    [1, "third-line", 3, "innerHTML"],
                    [
                      1,
                      "custom-btn",
                      "custom-blue-btn",
                      "rr-slide-up",
                      3,
                      "disabled",
                      "click",
                    ],
                    ["name", "cart-outline", "slot", "start"],
                    [
                      1,
                      "custom-btn",
                      "custom-blue-btn",
                      3,
                      "disabled",
                      "click",
                    ],
                  ],
                  template: function (e, t) {
                    (1 & e &&
                      (d.TgZ(0, "ion-header", 0),
                      d.TgZ(1, "ion-toolbar"),
                      d.TgZ(2, "ion-buttons", 1),
                      d.TgZ(3, "ion-button", 2),
                      d.NdJ("click", function () {
                        return t.goBack();
                      }),
                      d._UZ(4, "ion-icon", 3),
                      d.qZA(),
                      d.qZA(),
                      d.TgZ(5, "ion-title", 4),
                      d.TgZ(6, "span", 5),
                      d.YNc(7, v, 3, 3, "span", 6),
                      d._uU(8),
                      d.qZA(),
                      d.TgZ(9, "span", 7),
                      d._uU(10),
                      d.qZA(),
                      d.qZA(),
                      d.TgZ(11, "ion-buttons", 8),
                      d.TgZ(12, "ion-button", 9),
                      d.NdJ("click", function () {
                        return t.topups.length ? t.goToSummary() : null;
                      }),
                      d.TgZ(13, "div"),
                      d._UZ(14, "ion-icon", 10),
                      d.YNc(15, x, 2, 1, "ion-badge", 11),
                      d.qZA(),
                      d.qZA(),
                      d.qZA(),
                      d.qZA(),
                      d.YNc(16, y, 9, 12, "ion-toolbar", 12),
                      d.YNc(17, C, 2, 1, "ion-toolbar", 13),
                      d.YNc(18, M, 3, 2, "ion-toolbar", 14),
                      d.YNc(19, A, 6, 3, "ion-toolbar", 15),
                      d.qZA(),
                      d.TgZ(20, "ion-content", 16),
                      d.NdJ("ionScroll", function (e) {
                        return t.onScroll(e);
                      }),
                      d.TgZ(21, "ion-row"),
                      d.YNc(22, q, 2, 2, "ion-col", 17),
                      d.qZA(),
                      d.YNc(23, F, 5, 2, "ion-col", 18),
                      d.YNc(24, Y, 5, 2, "ion-col", 18),
                      d.qZA(),
                      d.TgZ(25, "ion-footer", 19),
                      d.YNc(26, D, 4, 6, "ion-button", 20),
                      d.YNc(27, H, 3, 4, "ion-button", 21),
                      d.qZA(),
                      d.TgZ(28, "ion-fab", 22),
                      d.TgZ(29, "ion-fab-button", 23),
                      d.NdJ("click", function () {
                        return t.goToSupportChat();
                      }),
                      d._UZ(30, "img", 24),
                      d.qZA(),
                      d.qZA()),
                      2 & e &&
                        (d.Q6J("ngClass", d.VKq(16, j, t.scrollHeader)),
                        d.xp6(7),
                        d.Q6J("ngIf", t.contactSelected),
                        d.xp6(1),
                        d.hij(
                          " ",
                          null == t.contactSelected
                            ? null
                            : t.contactSelected.name,
                          " ",
                        ),
                        d.xp6(2),
                        d.hij(
                          " ",
                          null != t.contactSelected &&
                            t.contactSelected.phone_code
                            ? "+" +
                                (null == t.contactSelected
                                  ? null
                                  : t.contactSelected.phone_number)
                            : null == t.contactSelected
                              ? null
                              : t.contactSelected.phone_number,
                          " ",
                        ),
                        d.xp6(4),
                        d.Q6J(
                          "src",
                          t.topups.length
                            ? "assets/imgs/cart_added.svg"
                            : "assets/imgs/cart.svg",
                        ),
                        d.xp6(1),
                        d.Q6J("ngIf", t.topups.length),
                        d.xp6(1),
                        d.Q6J(
                          "ngIf",
                          t.contactSelected &&
                            t.providerSelected &&
                            t.providerTopupList.length &&
                            t.providerBundlesList.length,
                        ),
                        d.xp6(1),
                        d.Q6J(
                          "ngIf",
                          null == t.providerSelected
                            ? null
                            : t.providerSelected.status,
                        ),
                        d.xp6(1),
                        d.Q6J(
                          "ngIf",
                          t.contactSelected &&
                            t.providerSelected &&
                            (t.providerTopupList.length ||
                              t.providerBundlesList.length),
                        ),
                        d.xp6(1),
                        d.Q6J(
                          "ngIf",
                          t.contactSelected &&
                            !t.providerTopupList.length &&
                            !t.providerBundlesList.length,
                        ),
                        d.xp6(1),
                        d.Q6J("scrollEvents", !0),
                        d.xp6(2),
                        d.Q6J(
                          "ngIf",
                          t.contactSelected &&
                            !t.providerTopupList.length &&
                            !t.providerBundlesList.length,
                        ),
                        d.xp6(1),
                        d.Q6J(
                          "ngIf",
                          t.contactSelected &&
                            t.providerSelected &&
                            t.providerTopupList.length &&
                            t.sendTopupTypeSelected == t.topupTypes.TOPUP.type,
                        ),
                        d.xp6(1),
                        d.Q6J(
                          "ngIf",
                          t.contactSelected &&
                            t.providerSelected &&
                            t.providerBundlesList.length &&
                            t.sendTopupTypeSelected == t.topupTypes.BUNDLE.type,
                        ),
                        d.xp6(2),
                        d.Q6J(
                          "ngIf",
                          (t.sendTopupTypeSelected == t.topupTypes.TOPUP.type &&
                            t.providerTopupList.length) ||
                            (t.sendTopupTypeSelected ==
                              t.topupTypes.BUNDLE.type &&
                              t.providerBundlesList.length),
                        ),
                        d.xp6(1),
                        d.Q6J(
                          "ngIf",
                          t.contactSelected &&
                            !t.providerTopupList.length &&
                            !t.providerBundlesList.length,
                        )));
                  },
                  directives: [
                    c.Gu,
                    o.mk,
                    c.sr,
                    c.Sm,
                    c.YG,
                    c.gu,
                    c.wd,
                    o.O5,
                    c.W2,
                    c.Nd,
                    c.fr,
                    c.IJ,
                    c.W4,
                    c.yp,
                    c.wI,
                    m,
                    c.Q$,
                    o.sg,
                    c.PM,
                    c.Xz,
                  ],
                  pipes: [T.W, u.X$, o.gd],
                  styles: [
                    '@charset "UTF-8";ion-content[_ngcontent-%COMP%]{--background: var(--default-gray-gradient)}.no-scroll[_ngcontent-%COMP%]{--overflow: hidden}ion-title[_ngcontent-%COMP%]   .title-contact-name[_ngcontent-%COMP%]{font-weight:bold}ion-title[_ngcontent-%COMP%]   .title-contact-phone[_ngcontent-%COMP%]{display:block;font-size:16px;color:var(--ion-color-gray-alt)}ion-title[_ngcontent-%COMP%]   .title-contact-flag[_ngcontent-%COMP%]{width:15px!important;height:15px!important;display:inline-block;position:relative;top:2px;border-radius:50%;background-size:cover;background-position:center}ion-item.standalone-item[_ngcontent-%COMP%]{--inner-padding-end: 0px;align-items:center;display:flex;position:relative}ion-item.standalone-item[_ngcontent-%COMP%]   h2[_ngcontent-%COMP%]{font-size:16px;font-weight:bold}ion-item.standalone-item[_ngcontent-%COMP%]   p[_ngcontent-%COMP%]{font-size:16px;color:var(--ion-color-gray-alt)}ion-item.standalone-item[_ngcontent-%COMP%]   ion-avatar[_ngcontent-%COMP%]{height:50px;width:50px}ion-item.standalone-item[_ngcontent-%COMP%]   ion-avatar[_ngcontent-%COMP%]   div[_ngcontent-%COMP%]{position:absolute;width:26px;height:26px;top:60px;left:12px;border-radius:50%;background:white;box-shadow:var(--default-btn-shadow);display:flex;align-items:center;justify-content:center}ion-item.standalone-item[_ngcontent-%COMP%]   ion-thumbnail[_ngcontent-%COMP%]   img[_ngcontent-%COMP%]{-o-object-fit:contain;object-fit:contain}ion-item.standalone-item[_ngcontent-%COMP%]::part(native){padding-inline-start:0;background:transparent;height:6em}.custom-card[_ngcontent-%COMP%]{margin:1em 0;border-radius:15px;border:1px solid var(--ion-color-light);background:rgba(255,255,255,.6);box-shadow:none;padding:3px}.custom-card.active[_ngcontent-%COMP%]{background:#FFF;box-shadow:var(--default-btn-shadow);border:2px solid var(--ion-color-primary)}.custom-card[_ngcontent-%COMP%]:first-child{margin-top:0}.send-balance-container[_ngcontent-%COMP%], .select-plan-container[_ngcontent-%COMP%]{margin-top:-.5em;padding-bottom:1vh}.price-before-discount[_ngcontent-%COMP%]{font-size:11px;text-decoration:line-through;color:var(--ion-color-darkgray-alt);font-weight:500;margin:2px 0;text-align:center}.send-balance[_ngcontent-%COMP%]{width:100%;min-height:5em;display:flex;align-items:center}.send-balance[_ngcontent-%COMP%]   .currency-box[_ngcontent-%COMP%]{display:flex;align-content:center;flex-wrap:wrap}.send-balance[_ngcontent-%COMP%]   .currency-box[_ngcontent-%COMP%]   h1[_ngcontent-%COMP%]{font-size:16px;font-weight:bold;color:#1e1946;margin:0}.send-balance[_ngcontent-%COMP%]   .currency-box[_ngcontent-%COMP%]   p[_ngcontent-%COMP%]{font-size:14px;color:var(--ion-color-darkgray-alt);margin:0;display:-webkit-box;-webkit-line-clamp:3;-webkit-box-orient:vertical;overflow:hidden;text-overflow:ellipsis;max-height:4.9em}.send-balance[_ngcontent-%COMP%]   .price-box[_ngcontent-%COMP%]{display:flex;justify-content:center;align-items:center;border-left:1px dotted var(--ion-color-light-alt)}.send-balance[_ngcontent-%COMP%]   .price-box[_ngcontent-%COMP%]   .price[_ngcontent-%COMP%]{font-size:12px;font-weight:bold;color:var(--ion-color-primary);margin:0;text-align:center}.send-balance[_ngcontent-%COMP%]   .price-box[_ngcontent-%COMP%]   .price.currency[_ngcontent-%COMP%]{font-size:13px;font-weight:500;color:var(--ion-color-primary)}.send-balance[_ngcontent-%COMP%]   .price-box.hasDiscount[_ngcontent-%COMP%]{border-left:none}.send-balance[_ngcontent-%COMP%]   .price-box[_ngcontent-%COMP%]   .discount-container[_ngcontent-%COMP%]{text-align:center}.send-balance[_ngcontent-%COMP%]   .price-box[_ngcontent-%COMP%]   .discount-container[_ngcontent-%COMP%]   ion-badge[_ngcontent-%COMP%]{font-size:9px;border-radius:10px;padding:5px 7px;margin-bottom:-1em}.send-balance[_ngcontent-%COMP%]   .price-box[_ngcontent-%COMP%]   .discount-container[_ngcontent-%COMP%]   .price-container[_ngcontent-%COMP%]{background:#f0f0f0;border-radius:7px;padding:1em .2em .5em;margin-bottom:.2em}.send-balance[_ngcontent-%COMP%]   .price-box[_ngcontent-%COMP%]   .discount-container[_ngcontent-%COMP%]   .price-before-discount[_ngcontent-%COMP%]{margin-bottom:5px}.send-balance.active[_ngcontent-%COMP%]   .currency-box[_ngcontent-%COMP%]   p[_ngcontent-%COMP%]{-webkit-line-clamp:100;max-height:-moz-fit-content;max-height:fit-content}.select-plan[_ngcontent-%COMP%]{padding:5px 0}.select-plan[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]{display:flex;justify-content:center;align-items:center}.select-plan[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]   h2[_ngcontent-%COMP%]{margin-top:0;margin-bottom:0;text-align:left}.select-plan[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]   h2.first-line[_ngcontent-%COMP%]{font-size:16px;font-weight:bold;color:#1e1946;margin-bottom:.5em}.select-plan[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]   h2.second-line[_ngcontent-%COMP%]{font-size:14px;color:var(--ion-color-darkgray-alt)}.select-plan[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]   h2.third-line[_ngcontent-%COMP%]{font-size:18px;font-weight:bold;text-align:center;background:#F5F5F5;padding:.45em;border-radius:10px;color:#6466e9!important}.select-plan[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]   .separator-line[_ngcontent-%COMP%]{margin-top:.8em;margin-bottom:.8em;border-bottom:1px dashed var(--ion-color-light-alt)}.select-plan[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]:nth-child(1)   div[_ngcontent-%COMP%]:first-child{align-items:center;display:flex;text-align:center}.select-plan[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]:nth-child(2)   .text-container[_ngcontent-%COMP%]{padding-right:.5em}.select-provider[_ngcontent-%COMP%]{height:76px}.select-provider[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]{display:flex;justify-content:center;align-items:center}.select-provider[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]   h2[_ngcontent-%COMP%]{margin-top:0;margin-bottom:0;color:#1e1946;font-size:18px;font-weight:bold;text-align:center}.select-provider[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]:nth-child(1)   div[_ngcontent-%COMP%]:first-child{align-items:center;display:flex;text-align:center}.segment-toolbar[_ngcontent-%COMP%]{--min-height: 54px;margin-bottom:12px}.osb-toolbar[_ngcontent-%COMP%]{--min-height: 0;--padding-top: 0;--padding-bottom: 0;--padding-start: 0;--padding-end: 0;--inner-padding-end: 0}.section-title[_ngcontent-%COMP%]{display:flex;align-items:center}.section-title[_ngcontent-%COMP%]   img[_ngcontent-%COMP%]{position:absolute;right:0px;max-height:30px;max-width:20%}ion-content[_ngcontent-%COMP%]::part(scroll){padding-bottom:100px}',
                  ],
                  changeDetection: 0,
                })),
                e
              );
            })(),
          },
        ];
      let R = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = d.oAB({ type: e })),
          (e.ɵinj = d.cJS({ imports: [[s.Bz.forChild($)], s.Bz] })),
          e
        );
      })();
      var K = n(22522);
      let W = (() => {
          class e {}
          return (
            (e.ɵfac = function (t) {
              return new (t || e)();
            }),
            (e.ɵmod = d.oAB({ type: e })),
            (e.ɵinj = d.cJS({ imports: [[o.ez, c.Pc]] })),
            e
          );
        })(),
        G = (() => {
          class e {}
          return (
            (e.ɵfac = function (t) {
              return new (t || e)();
            }),
            (e.ɵmod = d.oAB({ type: e })),
            (e.ɵinj = d.cJS({
              imports: [[o.ez, i.u5, c.Pc, R, u.aw, K.D, W]],
            })),
            e
          );
        })();
    },
  },
]);
