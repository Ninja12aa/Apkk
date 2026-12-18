"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [8128, 6782],
  {
    46782: function (t, e, n) {
      n.d(e, {
        R: function () {
          return o;
        },
      });
      var i = n(85345);
      function o(t) {
        return (e) => e.lift(new a(t));
      }
      class a {
        constructor(t) {
          this.notifier = t;
        }
        call(t, e) {
          const n = new r(t),
            o = (0, i.ft)(this.notifier, new i.IY(n));
          return o && !n.seenValue ? (n.add(o), e.subscribe(n)) : n;
        }
      }
      class r extends i.Ds {
        constructor(t) {
          (super(t), (this.seenValue = !1));
        }
        notifyNext() {
          ((this.seenValue = !0), this.complete());
        }
        notifyComplete() {}
      }
    },
    43727: function (t, e, n) {
      n.d(e, {
        G: function () {
          return s;
        },
      });
      var i = n(38583),
        o = n(94490),
        a = n(5469),
        r = n(88720);
      let s = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = r.oAB({ type: t })),
          (t.ɵinj = r.cJS({ imports: [[i.ez, o.Pc, a.aw]] })),
          t
        );
      })();
    },
    68128: function (t, e, n) {
      (n.r(e),
        n.d(e, {
          EsimInstallPageModule: function () {
            return Ft;
          },
        }));
      var i = n(38583),
        o = n(3679),
        a = n(5469),
        r = n(94490),
        s = n(34481),
        l = n(97582),
        c = n(79765),
        d = n(46782),
        p = n(74452),
        g = n(85650),
        _ = n(88720),
        u = n(61637),
        x = n(48129),
        b = n(88270);
      function h(t, e) {
        1 & t && _._UZ(0, "span", 6);
      }
      function m(t, e) {
        1 & t && (_.TgZ(0, "span", 7), _._uU(1, "\ud83d\udc49"), _.qZA());
      }
      const f = ["*"];
      let w = (() => {
        class t {
          constructor() {
            ((this.showFinger = !1), (this.bezel = "ios"));
          }
        }
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵcmp = _.Xpm({
            type: t,
            selectors: [["app-phone-mockup"]],
            inputs: { showFinger: "showFinger", bezel: "bezel" },
            ngContentSelectors: f,
            decls: 7,
            vars: 6,
            consts: [
              ["aria-hidden", "true", 1, "phone-mockup"],
              [1, "phone-mockup__crop"],
              [1, "phone-mockup__bezel"],
              ["class", "phone-mockup__camera", 4, "ngIf"],
              [1, "phone-mockup__screen"],
              ["class", "phone-mockup__finger", 4, "ngIf"],
              [1, "phone-mockup__camera"],
              [1, "phone-mockup__finger"],
            ],
            template: function (t, e) {
              (1 & t &&
                (_.F$t(),
                _.TgZ(0, "div", 0),
                _.TgZ(1, "div", 1),
                _.TgZ(2, "div", 2),
                _.YNc(3, h, 1, 0, "span", 3),
                _.TgZ(4, "div", 4),
                _.Hsn(5),
                _.qZA(),
                _.qZA(),
                _.qZA(),
                _.YNc(6, m, 2, 0, "span", 5),
                _.qZA()),
                2 & t &&
                  (_.ekj("phone-mockup--ios", "ios" === e.bezel)(
                    "phone-mockup--android",
                    "android" === e.bezel,
                  ),
                  _.xp6(3),
                  _.Q6J("ngIf", "android" === e.bezel),
                  _.xp6(3),
                  _.Q6J("ngIf", e.showFinger)));
            },
            directives: [i.O5],
            styles: [
              '@charset "UTF-8";.phone-mockup[_ngcontent-%COMP%]{position:relative;width:100%;max-width:280px;margin:0 auto;padding:0 24px;box-sizing:border-box}.phone-mockup[_ngcontent-%COMP%]:before, .phone-mockup[_ngcontent-%COMP%]:after{content:"";position:absolute;left:19px;width:5px;border-radius:3px 0 0 3px;background:linear-gradient(90deg,#B7BDCC 0%,#D5DAE6 100%);box-shadow:-1px 1px 2px #0f1f441a,inset 1px 0 #ffffff80;z-index:2}.phone-mockup[_ngcontent-%COMP%]:before{top:16%;height:9%}.phone-mockup[_ngcontent-%COMP%]:after{top:27%;height:9%}.phone-mockup__crop[_ngcontent-%COMP%]{position:relative;width:100%;aspect-ratio:9/12;min-height:340px;overflow:hidden;border-radius:38px 38px 0 0}.phone-mockup__bezel[_ngcontent-%COMP%]{position:absolute;top:0;left:0;right:0;aspect-ratio:9/15;background:linear-gradient(180deg,#F5F7FB 0%,#E7EBF3 100%);border:1px solid #D5DAE6;border-radius:38px;padding:8px;box-sizing:border-box;box-shadow:0 8px 22px #0f1f441a,inset 0 1px #ffffffe6}.phone-mockup__screen[_ngcontent-%COMP%]{position:relative;width:100%;height:100%;background:#FFFFFF;border:1px solid #C6CCD9;border-radius:28px;overflow:hidden;display:flex;flex-direction:column;box-sizing:border-box}.phone-mockup__finger[_ngcontent-%COMP%]{position:absolute;left:-2px;bottom:15%;font-size:30px;line-height:1;transform:rotate(-10deg);pointer-events:none;z-index:3}.phone-mockup--android[_ngcontent-%COMP%]   .phone-mockup__crop[_ngcontent-%COMP%]{border-radius:30px 30px 0 0}.phone-mockup--android[_ngcontent-%COMP%]   .phone-mockup__bezel[_ngcontent-%COMP%]{border-radius:30px;padding:8px;background:linear-gradient(180deg,#F1F3F7 0%,#DDE1EA 100%);border-color:#cbd0dc}.phone-mockup--android[_ngcontent-%COMP%]   .phone-mockup__screen[_ngcontent-%COMP%]{border-radius:22px;background:#F5F6F7}.phone-mockup--android[_ngcontent-%COMP%]:before, .phone-mockup--android[_ngcontent-%COMP%]:after{left:20px;width:4px;background:linear-gradient(90deg,#B7BDCC 0%,#D5DAE6 100%)}.phone-mockup--android[_ngcontent-%COMP%]:before{top:18%;height:7%}.phone-mockup--android[_ngcontent-%COMP%]:after{top:27%;height:7%}.phone-mockup__camera[_ngcontent-%COMP%]{position:absolute;top:12px;left:50%;transform:translate(-50%);width:6px;height:6px;border-radius:50%;background:#1C1F26;z-index:3;box-shadow:inset 0 0 0 1px #ffffff0d,0 0 0 1px #ffffff80}',
            ],
            changeDetection: 0,
          })),
          t
        );
      })();
      function C(t, e) {
        if (1 & t) {
          const t = _.EpF();
          (_.TgZ(0, "div", 24),
            _.TgZ(1, "ion-button", 25),
            _.NdJ("click", function () {
              return (_.CHM(t), _.oxw(2).onClickAutomaticInstall());
            }),
            _._UZ(2, "ion-icon", 26),
            _._uU(3),
            _.ALo(4, "translate"),
            _.qZA(),
            _.qZA());
        }
        if (2 & t) {
          const t = _.oxw(2);
          (_.xp6(1),
            _.Q6J("disabled", !t.automaticInstallUrl),
            _.xp6(2),
            _.hij(" ", _.lcZ(4, 2, "esim_install.automatic_button"), " "));
        }
      }
      function y(t, e) {
        1 & t && (_.TgZ(0, "div", 27), _._UZ(1, "ion-spinner", 28), _.qZA());
      }
      function Z(t, e) {
        1 & t && _.GkF(0);
      }
      const M = function (t, e) {
        return { steps: t, slidesOpts: e };
      };
      function v(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "div", 12),
            _.TgZ(1, "div", 13),
            _.TgZ(2, "div", 14),
            _.TgZ(3, "div", 15),
            _._UZ(4, "ion-icon", 16),
            _.TgZ(5, "span"),
            _._uU(6),
            _.ALo(7, "translate"),
            _.qZA(),
            _.qZA(),
            _.TgZ(8, "div", 17),
            _._UZ(9, "ion-icon", 18),
            _.TgZ(10, "span"),
            _._uU(11),
            _.ALo(12, "translate"),
            _.qZA(),
            _.qZA(),
            _.qZA(),
            _.TgZ(13, "div", 19),
            _.TgZ(14, "p", 20),
            _._uU(15),
            _.ALo(16, "translate"),
            _.qZA(),
            _.YNc(17, C, 5, 4, "div", 21),
            _.YNc(18, y, 2, 0, "ng-template", null, 22, _.W1O),
            _.qZA(),
            _.qZA(),
            _.YNc(20, Z, 1, 0, "ng-container", 23),
            _.qZA()),
          2 & t)
        ) {
          const t = _.MAs(19),
            e = _.oxw(),
            n = _.MAs(25);
          (_.xp6(6),
            _.Oqu(_.lcZ(7, 7, "esim_install.automatic_title")),
            _.xp6(5),
            _.Oqu(_.lcZ(12, 9, "esim_install.automatic_badge")),
            _.xp6(4),
            _.hij(
              " ",
              _.lcZ(16, 11, "esim_install.automatic_description"),
              " ",
            ),
            _.xp6(2),
            _.Q6J("ngIf", !e.manualDetailsLoading)("ngIfElse", t),
            _.xp6(3),
            _.Q6J("ngTemplateOutlet", n)(
              "ngTemplateOutletContext",
              _.WLB(
                13,
                M,
                e.installStepsByTab.automatic[e.selectedPlatform],
                e.installSlidesOpts,
              ),
            ));
        }
      }
      function A(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "div", 39),
            _._UZ(1, "img", 40),
            _._UZ(2, "img", 41),
            _.qZA()),
          2 & t)
        ) {
          const t = _.oxw(2);
          (_.xp6(1), _.Q6J("src", t.qrCodeBase64, _.LSH));
        }
      }
      function O(t, e) {
        1 & t && (_.TgZ(0, "div", 27), _._UZ(1, "ion-spinner", 28), _.qZA());
      }
      function k(t, e) {
        1 & t && _.GkF(0);
      }
      function P(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "div", 12),
            _.TgZ(1, "div", 29),
            _.TgZ(2, "div", 30),
            _.TgZ(3, "div", 31),
            _._UZ(4, "ion-icon", 32),
            _.TgZ(5, "span"),
            _._uU(6),
            _.ALo(7, "translate"),
            _.qZA(),
            _.qZA(),
            _.qZA(),
            _.TgZ(8, "div", 19),
            _.TgZ(9, "p", 20),
            _._uU(10),
            _.ALo(11, "translate"),
            _.qZA(),
            _.TgZ(12, "div", 33),
            _.YNc(13, A, 3, 1, "div", 34),
            _.YNc(14, O, 2, 0, "ng-template", null, 35, _.W1O),
            _.TgZ(16, "p", 36),
            _._uU(17),
            _.ALo(18, "translate"),
            _.qZA(),
            _.qZA(),
            _.TgZ(19, "div", 37),
            _.TgZ(20, "ion-button", 38),
            _._uU(21),
            _.ALo(22, "translate"),
            _.qZA(),
            _.qZA(),
            _.qZA(),
            _.qZA(),
            _.YNc(23, k, 1, 0, "ng-container", 23),
            _.qZA()),
          2 & t)
        ) {
          const t = _.MAs(15),
            e = _.oxw(),
            n = _.MAs(25);
          (_.xp6(6),
            _.Oqu(_.lcZ(7, 8, "esim_install.qr_title")),
            _.xp6(4),
            _.hij(" ", _.lcZ(11, 10, "esim_install.qr_description"), " "),
            _.xp6(3),
            _.Q6J("ngIf", !e.isLoadingQr)("ngIfElse", t),
            _.xp6(4),
            _.hij(" ", _.lcZ(18, 12, "esim_install.qr_hint"), " "),
            _.xp6(4),
            _.hij(" ", _.lcZ(22, 14, "esim_install.qr_share_button"), " "),
            _.xp6(2),
            _.Q6J("ngTemplateOutlet", n)(
              "ngTemplateOutletContext",
              _.WLB(
                16,
                M,
                e.installStepsByTab.qr[e.selectedPlatform],
                e.installSlidesOpts,
              ),
            ));
        }
      }
      function F(t, e) {
        if (1 & t) {
          const t = _.EpF();
          (_.TgZ(0, "div", 44),
            _.TgZ(1, "div", 45),
            _.TgZ(2, "div", 46),
            _.TgZ(3, "div", 47),
            _._uU(4),
            _.ALo(5, "translate"),
            _.qZA(),
            _.TgZ(6, "div", 48),
            _._uU(7),
            _.qZA(),
            _.qZA(),
            _.TgZ(8, "button", 49),
            _.NdJ("click", function () {
              _.CHM(t);
              const e = _.oxw(2);
              return e.copyManualCode(e.smdpAddress);
            }),
            _._UZ(9, "ion-icon", 50),
            _.qZA(),
            _.qZA(),
            _.TgZ(10, "div", 45),
            _.TgZ(11, "div", 46),
            _.TgZ(12, "div", 47),
            _._uU(13),
            _.ALo(14, "translate"),
            _.qZA(),
            _.TgZ(15, "div", 48),
            _._uU(16),
            _.qZA(),
            _.qZA(),
            _.TgZ(17, "button", 49),
            _.NdJ("click", function () {
              _.CHM(t);
              const e = _.oxw(2);
              return e.copyManualCode(e.activationCode);
            }),
            _._UZ(18, "ion-icon", 50),
            _.qZA(),
            _.qZA(),
            _.qZA());
        }
        if (2 & t) {
          const t = _.oxw(2);
          (_.xp6(4),
            _.Oqu(_.lcZ(5, 4, "esim_install.manual_smdp_label")),
            _.xp6(3),
            _.hij(" ", t.smdpAddress || "\u2014", " "),
            _.xp6(6),
            _.Oqu(_.lcZ(14, 6, "esim_install.manual_activation_label")),
            _.xp6(3),
            _.hij(" ", t.activationCode || "\u2014", " "));
        }
      }
      function q(t, e) {
        1 & t && (_.TgZ(0, "div", 27), _._UZ(1, "ion-spinner", 28), _.qZA());
      }
      function S(t, e) {
        1 & t && _.GkF(0);
      }
      function T(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "div", 12),
            _.TgZ(1, "div", 29),
            _.TgZ(2, "div", 30),
            _.TgZ(3, "div", 31),
            _._UZ(4, "ion-icon", 16),
            _.TgZ(5, "span"),
            _._uU(6),
            _.ALo(7, "translate"),
            _.qZA(),
            _.qZA(),
            _.qZA(),
            _.TgZ(8, "div", 19),
            _.TgZ(9, "p", 20),
            _._uU(10),
            _.ALo(11, "translate"),
            _.qZA(),
            _.YNc(12, F, 19, 8, "div", 42),
            _.YNc(13, q, 2, 0, "ng-template", null, 43, _.W1O),
            _.qZA(),
            _.qZA(),
            _.YNc(15, S, 1, 0, "ng-container", 23),
            _.qZA()),
          2 & t)
        ) {
          const t = _.MAs(14),
            e = _.oxw(),
            n = _.MAs(25);
          (_.xp6(6),
            _.Oqu(_.lcZ(7, 6, "esim_install.manual_title")),
            _.xp6(4),
            _.hij(" ", _.lcZ(11, 8, "esim_install.manual_description"), " "),
            _.xp6(2),
            _.Q6J("ngIf", !e.manualDetailsLoading)("ngIfElse", t),
            _.xp6(3),
            _.Q6J("ngTemplateOutlet", n)(
              "ngTemplateOutletContext",
              _.WLB(
                10,
                M,
                e.installStepsByTab.manual[e.selectedPlatform],
                e.installSlidesOpts,
              ),
            ));
        }
      }
      function I(t, e) {
        if ((1 & t && (_.TgZ(0, "button", 104), _._uU(1), _.qZA()), 2 & t)) {
          const t = _.oxw().$implicit;
          (_.xp6(1), _.Oqu(t.label));
        }
      }
      function E(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "button", 105),
            _._UZ(1, "ion-icon", 106),
            _._uU(2),
            _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit;
          (_.xp6(2), _.hij(" ", t.label, " "));
        }
      }
      function U(t, e) {
        if (
          (1 & t && (_.TgZ(0, "div", 107), _._UZ(1, "ion-icon", 108), _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit;
          (_.xp6(1), _.Q6J("name", t.icon));
        }
      }
      function z(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "div", 109),
            _.TgZ(1, "div", 110),
            _._UZ(2, "ion-icon", 111),
            _.qZA(),
            _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit;
          (_.xp6(1),
            _.Udp("background", t.background),
            _.xp6(1),
            _.Q6J("name", t.icon));
        }
      }
      function Q(t, e) {
        if ((1 & t && (_.TgZ(0, "h3", 112), _._uU(1), _.qZA()), 2 & t)) {
          const t = _.oxw().$implicit;
          (_.Udp("text-align", t.align || null), _.xp6(1), _.Oqu(t.text));
        }
      }
      function D(t, e) {
        if ((1 & t && (_.TgZ(0, "p", 113), _._uU(1), _.qZA()), 2 & t)) {
          const t = _.oxw().$implicit;
          (_.Udp("text-align", t.align || null), _.xp6(1), _.Oqu(t.text));
        }
      }
      function L(t, e) {
        if ((1 & t && _._UZ(0, "span", 116), 2 & t)) {
          const t = e.$implicit,
            n = _.oxw(2).$implicit;
          _.Udp("width", n.widths ? t : "100%");
        }
      }
      function N(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "div", 114), _.YNc(1, L, 1, 2, "span", 115), _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit,
            e = _.oxw(4);
          (_.Udp("width", t.widths ? "92%" : t.width || "60%"),
            _.xp6(1),
            _.Q6J("ngForOf", t.widths || e.range(t.count))(
              "ngForTrackBy",
              e.trackByIndex,
            ));
        }
      }
      function j(t, e) {
        if ((1 & t && (_.TgZ(0, "div", 117), _._uU(1), _.qZA()), 2 & t)) {
          const t = _.oxw().$implicit;
          (_.xp6(1), _.hij(" ", t.text, " "));
        }
      }
      function J(t, e) {
        if ((1 & t && (_.TgZ(0, "span", 125), _._uU(1), _.qZA()), 2 & t)) {
          const t = _.oxw(2).$implicit;
          (_.xp6(1), _.Oqu(t.sublabel));
        }
      }
      function R(t, e) {
        1 & t && _._UZ(0, "ion-icon", 126);
      }
      function Y(t, e) {
        1 & t && _._UZ(0, "ion-icon", 127);
      }
      function B(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "div", 118),
            _.TgZ(1, "span", 119),
            _._uU(2),
            _.qZA(),
            _.TgZ(3, "div", 120),
            _.TgZ(4, "span", 121),
            _._uU(5),
            _.qZA(),
            _.YNc(6, J, 2, 1, "span", 122),
            _.qZA(),
            _.YNc(7, R, 1, 0, "ion-icon", 123),
            _.YNc(8, Y, 1, 0, "ng-template", null, 124, _.W1O),
            _.qZA()),
          2 & t)
        ) {
          const t = _.MAs(9),
            e = _.oxw().$implicit;
          (_.ekj("is-highlighted", e.highlight),
            _.xp6(1),
            _.Udp("background", e.badge_color || "#8E8E93"),
            _.xp6(1),
            _.hij(" ", e.badge_text, " "),
            _.xp6(3),
            _.Oqu(e.label),
            _.xp6(1),
            _.Q6J("ngIf", e.sublabel),
            _.xp6(1),
            _.Q6J("ngIf", e.checkmark)("ngIfElse", t));
        }
      }
      function $(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "div", 128),
            _.TgZ(1, "span", 129),
            _._uU(2),
            _.qZA(),
            _.TgZ(3, "span", 130),
            _._UZ(4, "span", 131),
            _.qZA(),
            _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit;
          (_.xp6(2), _.Oqu(t.label), _.xp6(1), _.ekj("is-on", t.on));
        }
      }
      function H(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "div", 132),
            _._UZ(1, "span", 133),
            _.TgZ(2, "span", 134),
            _._uU(3),
            _.qZA(),
            _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit;
          (_.ekj("is-highlighted", t.highlight),
            _.xp6(1),
            _.ekj("is-selected", t.selected),
            _.xp6(2),
            _.Oqu(t.label));
        }
      }
      function G(t, e) {
        if ((1 & t && (_.TgZ(0, "p", 135), _._uU(1), _.qZA()), 2 & t)) {
          const t = _.oxw().$implicit;
          (_.xp6(1), _.Oqu(t.text));
        }
      }
      function V(t, e) {
        1 & t &&
          (_.TgZ(0, "div", 136),
          _._UZ(1, "span", 137),
          _._UZ(2, "span", 138),
          _._UZ(3, "span", 139),
          _._UZ(4, "span", 140),
          _._UZ(5, "ion-icon", 141),
          _.qZA());
      }
      function W(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "div", 142),
            _.TgZ(1, "span", 143),
            _._uU(2),
            _.qZA(),
            _.TgZ(3, "span", 144),
            _._uU(4),
            _.qZA(),
            _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit;
          (_.xp6(2),
            _.Oqu(t.label),
            _.xp6(1),
            _.ekj("is-placeholder", !t.value),
            _.xp6(1),
            _.hij(" ", t.value || t.placeholder, " "));
        }
      }
      function K(t, e) {
        1 & t && _._UZ(0, "ion-icon", 150);
      }
      function X(t, e) {
        1 & t && _._UZ(0, "ion-icon", 151);
      }
      function tt(t, e) {
        1 & t && _._UZ(0, "ion-icon", 152);
      }
      function et(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "div", 145),
            _.YNc(1, K, 1, 0, "ion-icon", 146),
            _.TgZ(2, "span", 147),
            _._uU(3),
            _.qZA(),
            _.YNc(4, X, 1, 0, "ion-icon", 148),
            _.YNc(5, tt, 1, 0, "ion-icon", 149),
            _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit;
          (_.xp6(1),
            _.Q6J("ngIf", t.back),
            _.xp6(2),
            _.Oqu(t.label),
            _.xp6(1),
            _.Q6J("ngIf", t.search),
            _.xp6(1),
            _.Q6J("ngIf", t.menu));
        }
      }
      function nt(t, e) {
        1 & t &&
          (_.TgZ(0, "div", 153),
          _.TgZ(1, "span", 154),
          _._uU(2, "9:41"),
          _.qZA(),
          _.TgZ(3, "span", 155),
          _._UZ(4, "ion-icon", 156),
          _._UZ(5, "ion-icon", 157),
          _._UZ(6, "ion-icon", 158),
          _.qZA(),
          _.qZA());
      }
      function it(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "div", 159),
            _.TgZ(1, "span", 160),
            _._uU(2),
            _.qZA(),
            _.TgZ(3, "div", 161),
            _.TgZ(4, "span", 162),
            _._uU(5),
            _.qZA(),
            _._UZ(6, "span", 163),
            _.qZA(),
            _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit;
          (_.xp6(2),
            _.Oqu(t.initial || (null == t.name ? null : t.name.charAt(0))),
            _.xp6(3),
            _.Oqu(t.name));
        }
      }
      function ot(t, e) {
        if (
          (1 & t && (_.TgZ(0, "span", 171), _._UZ(1, "ion-icon", 172), _.qZA()),
          2 & t)
        ) {
          const t = _.oxw(2).$implicit;
          (_.Udp("background", t.icon_bg || "#E8EAED"),
            _.xp6(1),
            _.Q6J("name", t.icon));
        }
      }
      function at(t, e) {
        if ((1 & t && (_.TgZ(0, "button", 173), _._uU(1), _.qZA()), 2 & t)) {
          const t = _.oxw(2).$implicit;
          (_.xp6(1), _.hij(" ", t.secondary_cta, " "));
        }
      }
      function rt(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "div", 164),
            _.YNc(1, ot, 2, 3, "span", 165),
            _.TgZ(2, "h4", 166),
            _._uU(3),
            _.qZA(),
            _.TgZ(4, "p", 167),
            _._uU(5),
            _.qZA(),
            _.TgZ(6, "div", 168),
            _.YNc(7, at, 2, 1, "button", 169),
            _.TgZ(8, "button", 170),
            _._uU(9),
            _.qZA(),
            _.qZA(),
            _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit;
          (_.xp6(1),
            _.Q6J("ngIf", t.icon),
            _.xp6(2),
            _.Oqu(t.title),
            _.xp6(2),
            _.Oqu(t.body),
            _.xp6(2),
            _.Q6J("ngIf", t.secondary_cta),
            _.xp6(2),
            _.hij(" ", t.primary_cta, " "));
        }
      }
      function st(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "div", 174),
            _.TgZ(1, "span", 175),
            _._uU(2),
            _.qZA(),
            _.TgZ(3, "div", 176),
            _.TgZ(4, "span", 177),
            _._uU(5),
            _.qZA(),
            _.qZA(),
            _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit;
          (_.xp6(2),
            _.Oqu(t.label),
            _.xp6(2),
            _.ekj("is-placeholder", !t.value),
            _.xp6(1),
            _.hij(" ", t.value || t.placeholder, " "));
        }
      }
      function lt(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "div", 178),
            _._UZ(1, "div", 179),
            _.TgZ(2, "span", 180),
            _._uU(3),
            _.qZA(),
            _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit;
          (_.xp6(3), _.Oqu(t.label));
        }
      }
      function ct(t, e) {
        if ((1 & t && (_.TgZ(0, "span", 187), _._uU(1), _.qZA()), 2 & t)) {
          const t = _.oxw(2).$implicit;
          (_.xp6(1), _.Oqu(t.sublabel));
        }
      }
      function dt(t, e) {
        if (
          (1 & t && (_.TgZ(0, "span", 188), _._UZ(1, "span", 189), _.qZA()),
          2 & t)
        ) {
          const t = _.oxw(2).$implicit;
          _.ekj("is-on", t.toggle_on);
        }
      }
      function pt(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "div", 181),
            _.TgZ(1, "span", 182),
            _._UZ(2, "ion-icon", 172),
            _.qZA(),
            _.TgZ(3, "div", 183),
            _.TgZ(4, "span", 184),
            _._uU(5),
            _.qZA(),
            _.YNc(6, ct, 2, 1, "span", 185),
            _.qZA(),
            _.YNc(7, dt, 2, 2, "span", 186),
            _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit;
          (_.ekj("is-highlighted", t.highlight),
            _.xp6(1),
            _.Udp("background", t.icon_bg || "#E8EAED"),
            _.xp6(1),
            _.Q6J("name", t.icon),
            _.xp6(3),
            _.Oqu(t.label),
            _.xp6(1),
            _.Q6J("ngIf", t.sublabel),
            _.xp6(1),
            _.Q6J("ngIf", t.toggle));
        }
      }
      function gt(t, e) {
        if ((1 & t && (_.TgZ(0, "span", 196), _._uU(1), _.qZA()), 2 & t)) {
          const t = _.oxw(2).$implicit;
          (_.xp6(1), _.Oqu(t.carrier));
        }
      }
      function _t(t, e) {
        if ((1 & t && (_.TgZ(0, "span", 196), _._uU(1), _.qZA()), 2 & t)) {
          const t = _.oxw(2).$implicit;
          (_.xp6(1), _.Oqu(t.phone));
        }
      }
      function ut(t, e) {
        if (
          (1 & t && (_.TgZ(0, "span", 197), _._UZ(1, "span", 198), _.qZA()),
          2 & t)
        ) {
          const t = _.oxw(2).$implicit;
          _.ekj("is-on", t.toggle_on);
        }
      }
      function xt(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "div", 190),
            _.TgZ(1, "span", 191),
            _._uU(2),
            _.qZA(),
            _.TgZ(3, "div", 192),
            _.TgZ(4, "span", 193),
            _._uU(5),
            _.qZA(),
            _.YNc(6, gt, 2, 1, "span", 194),
            _.YNc(7, _t, 2, 1, "span", 194),
            _.qZA(),
            _.YNc(8, ut, 2, 2, "span", 195),
            _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit;
          (_.ekj("is-highlighted", t.highlight),
            _.xp6(1),
            _.Udp("background", t.badge_color || "#1A73E8"),
            _.xp6(1),
            _.hij(" ", t.badge, " "),
            _.xp6(3),
            _.Oqu(t.label),
            _.xp6(1),
            _.Q6J("ngIf", t.carrier),
            _.xp6(1),
            _.Q6J("ngIf", t.phone),
            _.xp6(1),
            _.Q6J("ngIf", void 0 !== t.toggle_on));
        }
      }
      function bt(t, e) {
        if ((1 & t && (_.TgZ(0, "span", 204), _._uU(1), _.qZA()), 2 & t)) {
          const t = _.oxw(2).$implicit;
          (_.xp6(1), _.Oqu(t.description));
        }
      }
      function ht(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "div", 199),
            _._UZ(1, "ion-icon", 200),
            _.TgZ(2, "div", 201),
            _.TgZ(3, "span", 202),
            _._uU(4),
            _.qZA(),
            _.YNc(5, bt, 2, 1, "span", 203),
            _.qZA(),
            _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit;
          (_.ekj("is-highlighted", t.highlight),
            _.xp6(1),
            _.Udp("color", t.icon_color || "#5F6368"),
            _.Q6J("name", t.icon),
            _.xp6(3),
            _.Oqu(t.label),
            _.xp6(1),
            _.Q6J("ngIf", t.description));
        }
      }
      function mt(t, e) {
        (1 & t &&
          (_.ynx(0, 80),
          _.YNc(1, I, 2, 1, "button", 81),
          _.YNc(2, E, 3, 1, "button", 82),
          _.YNc(3, U, 2, 1, "div", 83),
          _.YNc(4, z, 3, 3, "div", 84),
          _.YNc(5, Q, 2, 3, "h3", 85),
          _.YNc(6, D, 2, 3, "p", 86),
          _.YNc(7, N, 2, 4, "div", 87),
          _.YNc(8, j, 2, 1, "div", 88),
          _.YNc(9, B, 10, 9, "div", 89),
          _.YNc(10, $, 5, 3, "div", 90),
          _.YNc(11, H, 4, 5, "div", 91),
          _.YNc(12, G, 2, 1, "p", 92),
          _.YNc(13, V, 6, 0, "div", 93),
          _.YNc(14, W, 5, 4, "div", 94),
          _.YNc(15, et, 6, 4, "div", 95),
          _.YNc(16, nt, 7, 0, "div", 96),
          _.YNc(17, it, 7, 2, "div", 97),
          _.YNc(18, rt, 10, 5, "div", 98),
          _.YNc(19, st, 6, 4, "div", 99),
          _.YNc(20, lt, 4, 1, "div", 100),
          _.YNc(21, pt, 8, 8, "div", 101),
          _.YNc(22, xt, 9, 9, "div", 102),
          _.YNc(23, ht, 6, 7, "div", 103),
          _.BQk()),
          2 & t &&
            (_.Q6J("ngSwitch", e.$implicit.type),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "cancel_bar"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "back_bar"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "hero_icon"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "app_icon"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "title"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "subtitle"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "skeleton_bars"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "section_label"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "list_row"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "toggle_row"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "radio_row"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "caption"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "qr_viewfinder"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "input_field"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "android_topbar"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "status_bar"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "profile_row"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "android_dialog"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "android_input_field"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "android_progress"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "settings_row"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "sim_row"),
            _.xp6(1),
            _.Q6J("ngSwitchCase", "add_row")));
      }
      function ft(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "div", 205),
            _.TgZ(1, "button", 206),
            _._uU(2),
            _.qZA(),
            _.qZA()),
          2 & t)
        ) {
          const t = _.oxw(2).$implicit;
          (_.xp6(2), _.Oqu(t.mockup.cta.label));
        }
      }
      function wt(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "app-phone-mockup", 76),
            _.TgZ(1, "div", 77),
            _.YNc(2, mt, 24, 24, "ng-container", 78),
            _.YNc(3, ft, 3, 1, "div", 79),
            _.qZA(),
            _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit,
            e = _.oxw(2);
          (_.Q6J("bezel", t.mockup.bezel)("showFinger", !1),
            _.xp6(1),
            _.ekj("ios-screen--android", "android" === t.mockup.bezel),
            _.xp6(1),
            _.Q6J("ngForOf", t.mockup.blocks)("ngForTrackBy", e.trackByIndex),
            _.xp6(1),
            _.Q6J("ngIf", t.mockup.cta));
        }
      }
      function Ct(t, e) {
        if ((1 & t && _._UZ(0, "img", 207), 2 & t)) {
          const t = _.oxw(),
            e = t.index;
          _.Q6J(
            "src",
            t.$implicit.img,
            _.LSH,
          )("alt", "eSIM install step " + (e + 1));
        }
      }
      function yt(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "ion-slide"),
            _.TgZ(1, "div", 69),
            _.TgZ(2, "div", 70),
            _.YNc(3, wt, 4, 7, "app-phone-mockup", 71),
            _.YNc(4, Ct, 1, 2, "ng-template", null, 72, _.W1O),
            _.qZA(),
            _.TgZ(6, "div", 73),
            _.TgZ(7, "div", 74),
            _._uU(8),
            _.ALo(9, "translate"),
            _.qZA(),
            _._UZ(10, "p", 75),
            _.qZA(),
            _.qZA(),
            _.qZA()),
          2 & t)
        ) {
          const t = e.$implicit,
            n = e.index,
            i = _.MAs(5);
          (_.xp6(3),
            _.Q6J(
              "ngIf",
              "ios" === (null == t.mockup ? null : t.mockup.bezel) ||
                "android" === (null == t.mockup ? null : t.mockup.bezel),
            )("ngIfElse", i),
            _.xp6(5),
            _.AsE(
              "",
              _.lcZ(9, 5, "esim_install.guide_step_label"),
              " ",
              n + 1,
              "",
            ),
            _.xp6(2),
            _.Q6J("innerHTML", t.text, _.oJD));
        }
      }
      function Zt(t, e) {
        if (1 & t) {
          const t = _.EpF();
          (_.TgZ(0, "div", 51),
            _.TgZ(1, "div", 52),
            _.TgZ(2, "div", 53),
            _._UZ(3, "ion-icon", 54),
            _.TgZ(4, "span"),
            _._uU(5),
            _.ALo(6, "translate"),
            _.qZA(),
            _.qZA(),
            _.TgZ(7, "span", 55),
            _._uU(8),
            _.ALo(9, "translate"),
            _.qZA(),
            _.qZA(),
            _.TgZ(10, "ul", 56),
            _.TgZ(11, "li", 57),
            _._UZ(12, "ion-icon", 58),
            _.TgZ(13, "span", 59),
            _._uU(14),
            _.ALo(15, "translate"),
            _.qZA(),
            _.qZA(),
            _.TgZ(16, "li", 57),
            _._UZ(17, "ion-icon", 60),
            _.TgZ(18, "span", 59),
            _._uU(19),
            _.ALo(20, "translate"),
            _.qZA(),
            _.qZA(),
            _.TgZ(21, "li", 57),
            _._UZ(22, "ion-icon", 61),
            _.TgZ(23, "span", 59),
            _._uU(24),
            _.ALo(25, "translate"),
            _.qZA(),
            _.qZA(),
            _.qZA(),
            _.TgZ(26, "div", 62),
            _.TgZ(27, "button", 63),
            _.NdJ("click", function () {
              return (_.CHM(t), _.oxw().setPlatform("ios"));
            }),
            _._UZ(28, "ion-icon", 64),
            _._uU(29, " iOS "),
            _.qZA(),
            _.TgZ(30, "button", 63),
            _.NdJ("click", function () {
              return (_.CHM(t), _.oxw().setPlatform("android"));
            }),
            _._UZ(31, "ion-icon", 65),
            _._uU(32, " Android "),
            _.qZA(),
            _.TgZ(33, "button", 63),
            _.NdJ("click", function () {
              return (_.CHM(t), _.oxw().setPlatform("pixel"));
            }),
            _._UZ(34, "ion-icon", 66),
            _._uU(35, " G Pixel "),
            _.qZA(),
            _.qZA(),
            _.TgZ(36, "ion-slides", 67),
            _.YNc(37, yt, 11, 7, "ion-slide", 68),
            _.qZA(),
            _.qZA());
        }
        if (2 & t) {
          const t = e.steps,
            n = e.slidesOpts,
            i = _.oxw();
          (_.xp6(5),
            _.Oqu(_.lcZ(6, 18, "esim_install.guide_title")),
            _.xp6(3),
            _.hij(" ", _.lcZ(9, 20, "esim_install.guide_subtitle"), " "),
            _.xp6(6),
            _.hij(" ", _.lcZ(15, 22, "esim_install.guide_step_wifi"), " "),
            _.xp6(5),
            _.hij(
              " ",
              _.lcZ(20, 24, "esim_install.guide_step_no_interrupt"),
              " ",
            ),
            _.xp6(5),
            _.hij(
              " ",
              _.lcZ(25, 26, "esim_install.guide_step_before_trip"),
              " ",
            ),
            _.xp6(2),
            _.Udp(
              "--seg-x",
              "pixel" === i.selectedPlatform
                ? "200%"
                : "android" === i.selectedPlatform
                  ? "100%"
                  : "0%",
            )("--seg-items", 3),
            _.xp6(1),
            _.ekj("active", "ios" === i.selectedPlatform),
            _.xp6(3),
            _.ekj("active", "android" === i.selectedPlatform),
            _.xp6(3),
            _.ekj("active", "pixel" === i.selectedPlatform),
            _.xp6(3),
            _.Q6J("options", n),
            _.xp6(1),
            _.Q6J("ngForOf", t)("ngForTrackBy", i.trackByIndex));
        }
      }
      const Mt = function (t) {
        return { "header-bg": t };
      };
      let vt = (() => {
        class t {
          constructor(t, e, n, i, o, a, r, s) {
            ((this.platform = t),
              (this.navCtrl = e),
              (this.route = n),
              (this.esimService = i),
              (this._analyticsService = o),
              (this._utilsService = a),
              (this._translate = r),
              (this.cdr = s),
              (this.destroy$ = new c.xQ()),
              (this.viewLeave$ = new c.xQ()),
              (this.scrollHeader = !1),
              (this.onBackButtonEvent = null),
              (this.queryParamsSubscription = null),
              (this.transaction_id = null),
              (this.esimName = null),
              (this.data_display = null),
              (this.duration_days_display = null),
              (this.country_code = null),
              (this.smdpAddress = null),
              (this.activationCode = null),
              (this.manualDetailsLoading = !1),
              (this.manualDetailsLoaded = !1),
              (this.loadedTransactionId = null),
              (this.installDetails = null),
              (this.automaticInstallUrl = null),
              (this.installTab = "automatic"),
              (this.qrCodeBase64 = null),
              (this.isLoadingQr = !1),
              (this.selectedPlatform = "ios"),
              (this.nativeIosSteps = [
                {
                  mockup: {
                    bezel: "ios",
                    blocks: [
                      { type: "cancel_bar", label: "Cancelar" },
                      { type: "hero_icon", icon: "wifi-outline" },
                      { type: "title", text: "Activar eSIM" },
                      {
                        type: "subtitle",
                        text: 'Hay una eSIM de "Recarga R\xe1pido" lista para agregarse al iPhone.',
                      },
                    ],
                    cta: { label: "Continuar" },
                    finger: !0,
                  },
                  text: "En la pantalla Activar eSIM <br /> haz clic en <strong>Continuar</strong>.",
                },
                {
                  mockup: {
                    bezel: "ios",
                    blocks: [
                      { type: "hero_icon", icon: "wifi-outline" },
                      {
                        type: "title",
                        text: "Configuraci\xf3n celular finalizada",
                      },
                      { type: "skeleton_bars", count: 2 },
                    ],
                    cta: { label: "Listo" },
                    finger: !0,
                  },
                  text: "En este momento, el plan est\xe1 instalado. <br /> Haz clic en <strong>Listo</strong>.",
                },
                {
                  mockup: {
                    bezel: "ios",
                    blocks: [
                      { type: "back_bar", label: "Atr\xe1s" },
                      { type: "title", text: "Etiquetas de plan de datos" },
                      { type: "skeleton_bars", count: 1, width: "55%" },
                      {
                        type: "section_label",
                        text: "ETIQUETA DE +0 (00) 0000-000",
                      },
                      {
                        type: "list_row",
                        badge_text: "P",
                        badge_color: "#FF9500",
                        label: "Principal",
                      },
                      {
                        type: "section_label",
                        text: "ETIQUETA DE TU PLAN NUEVO Recarga R\xe1pido",
                      },
                      {
                        type: "list_row",
                        badge_text: "S",
                        badge_color: "#5856D6",
                        label: "Secundaria",
                        highlight: !0,
                      },
                    ],
                    cta: { label: "Continuar" },
                    finger: !0,
                  },
                  text: "Selecciona <strong>Secundaria</strong> para la nueva eSIM. <br /> Haz clic en <strong>Continuar</strong>.",
                },
                {
                  mockup: {
                    bezel: "ios",
                    blocks: [
                      { type: "back_bar", label: "Atr\xe1s" },
                      { type: "title", text: "L\xednea predeterminada" },
                      {
                        type: "skeleton_bars",
                        count: 4,
                        widths: ["90%", "70%", "82%", "60%"],
                      },
                      {
                        type: "list_row",
                        badge_text: "P",
                        badge_color: "#FF9500",
                        label: "Principal",
                        checkmark: !0,
                        highlight: !0,
                      },
                      {
                        type: "list_row",
                        badge_text: "H",
                        badge_color: "#5856D6",
                        label: "Recarga R\xe1pido",
                      },
                      {
                        type: "caption",
                        text: "Puedes personalizar esto en Configuraci\xf3n",
                      },
                    ],
                    cta: { label: "Continuar" },
                    finger: !0,
                  },
                  text: "Selecciona <strong>Principal</strong> para seguir recibiendo mensajes y llamadas con tu n\xfamero. <br /> Haz clic en <strong>Continuar</strong>.",
                },
                {
                  mockup: {
                    bezel: "ios",
                    blocks: [
                      { type: "back_bar", label: "Atr\xe1s" },
                      {
                        type: "app_icon",
                        icon: "chatbubble",
                        background: "#4CDA64",
                      },
                      { type: "title", text: "iMessage y FaceTime" },
                      {
                        type: "skeleton_bars",
                        count: 2,
                        widths: ["70%", "50%"],
                      },
                      {
                        type: "list_row",
                        badge_text: "P",
                        badge_color: "#FF9500",
                        label: "Principal",
                        sublabel: "+0 (00) 0000-000",
                        checkmark: !0,
                        highlight: !0,
                      },
                      {
                        type: "list_row",
                        badge_text: "H",
                        badge_color: "#5856D6",
                        label: "Recarga R\xe1pido",
                        sublabel: "Tu nuevo plan",
                      },
                    ],
                    cta: { label: "Continuar" },
                    finger: !0,
                  },
                  text: "Selecciona <strong>Principal</strong> para seguir usando tu n\xfamero en iMessage y FaceTime. <br /> Haz clic en <strong>Continuar</strong>.",
                },
                {
                  mockup: {
                    bezel: "ios",
                    blocks: [
                      { type: "back_bar", label: "Atr\xe1s" },
                      { type: "title", text: "Datos celulares" },
                      {
                        type: "skeleton_bars",
                        count: 3,
                        widths: ["80%", "55%", "65%"],
                      },
                      {
                        type: "list_row",
                        badge_text: "P",
                        badge_color: "#FF9500",
                        label: "Principal",
                      },
                      {
                        type: "list_row",
                        badge_text: "H",
                        badge_color: "#5856D6",
                        label: "Recarga R\xe1pido",
                        checkmark: !0,
                        highlight: !0,
                      },
                      {
                        type: "toggle_row",
                        label: "Permitir cambio de datos celulares",
                        on: !1,
                      },
                    ],
                    cta: { label: "Continuar" },
                    finger: !0,
                  },
                  text: "Selecciona <strong>Recarga R\xe1pido</strong> como l\xednea de datos y deja el toggle apagado. <br /> Haz clic en <strong>Continuar</strong>.",
                },
                {
                  mockup: {
                    bezel: "ios",
                    blocks: [
                      { type: "back_bar", label: "Atr\xe1s" },
                      {
                        type: "title",
                        text: "Actualizar l\xednea preferida de contactos",
                      },
                      { type: "skeleton_bars", count: 1, width: "55%" },
                      {
                        type: "radio_row",
                        label: 'Usar "Principal" como la l\xednea preferida',
                        selected: !0,
                        highlight: !0,
                      },
                      {
                        type: "radio_row",
                        label: 'Usar "Secundaria" como la l\xednea preferida',
                      },
                    ],
                    cta: { label: "Continuar" },
                    finger: !0,
                  },
                  text: "Si te sale este paso, seleccion\xe1 <strong>Principal</strong> como l\xednea preferida. <br /> Haz clic en <strong>Continuar</strong> para finalizar.",
                },
              ]),
              (this.installSlidesOpts = {
                slidesPerView: 1,
                spaceBetween: 12,
                speed: 320,
              }),
              (this.prepQrStep = {
                mockup: {
                  bezel: "ios",
                  blocks: [
                    { type: "cancel_bar", label: "Cancelar" },
                    { type: "title", text: "Escanear c\xf3digo QR" },
                    { type: "qr_viewfinder" },
                    {
                      type: "caption",
                      text: "Alinea el c\xf3digo dentro del recuadro",
                    },
                  ],
                  finger: !0,
                },
                text: "En tu iPhone abre <strong>Ajustes \u2192 Datos celulares \u2192 A\xf1adir eSIM \u2192 Usar c\xf3digo QR</strong> y apunta la c\xe1mara al QR de esta app.",
              }),
              (this.prepManualStep = {
                mockup: {
                  bezel: "ios",
                  blocks: [
                    { type: "back_bar", label: "Atr\xe1s" },
                    { type: "title", text: "Ingresar detalles" },
                    {
                      type: "input_field",
                      label: "SM-DP+ ADDRESS",
                      placeholder: "smdp.recargarapido.com",
                    },
                    {
                      type: "input_field",
                      label: "C\xd3DIGO DE ACTIVACI\xd3N",
                      placeholder: "AB12-CD34-...",
                    },
                  ],
                  cta: { label: "Siguiente" },
                  finger: !0,
                },
                text: "En tu iPhone abre <strong>Ajustes \u2192 Datos celulares \u2192 A\xf1adir eSIM \u2192 Ingresar detalles manualmente</strong> y pega los c\xf3digos desde esta app.",
              }),
              (this.nativePixelSteps = [
                {
                  mockup: {
                    bezel: "android",
                    blocks: [
                      {
                        type: "android_topbar",
                        label: "A\xf1adir eSIM",
                        back: !0,
                      },
                      {
                        type: "android_dialog",
                        title: "\xbfDescargar eSIM?",
                        body: "Se a\xf1adir\xe1 el plan de Recarga R\xe1pido a tu dispositivo.",
                        primary_cta: "Descargar",
                        secondary_cta: "Cancelar",
                      },
                    ],
                    finger: !0,
                  },
                  text: "Cuando aparezca el di\xe1logo, toca <strong>Descargar</strong> para confirmar.",
                },
                {
                  mockup: {
                    bezel: "android",
                    blocks: [
                      { type: "android_topbar", label: "eSIM lista" },
                      {
                        type: "app_icon",
                        icon: "checkmark",
                        background: "#34A853",
                      },
                      { type: "title", text: "eSIM descargada" },
                      {
                        type: "subtitle",
                        text: "Ya pod\xe9s configurar tu nueva l\xednea.",
                      },
                    ],
                    cta: { label: "Continuar" },
                    finger: !0,
                  },
                  text: "La eSIM se descarg\xf3 correctamente. Toca <strong>Continuar</strong>.",
                },
                {
                  mockup: {
                    bezel: "android",
                    blocks: [
                      {
                        type: "android_topbar",
                        label: "Nombre de la l\xednea",
                        back: !0,
                      },
                      {
                        type: "android_input_field",
                        label: "ETIQUETA",
                        value: "Recarga R\xe1pido",
                      },
                      {
                        type: "caption",
                        text: "Pod\xe9s cambiar este nombre en cualquier momento.",
                      },
                    ],
                    cta: { label: "Siguiente" },
                    finger: !0,
                  },
                  text: "As\xedgnale un nombre a tu nueva l\xednea y toca <strong>Siguiente</strong>.",
                },
                {
                  mockup: {
                    bezel: "android",
                    blocks: [
                      {
                        type: "android_topbar",
                        label: "L\xednea de datos",
                        back: !0,
                      },
                      {
                        type: "subtitle",
                        text: "Eleg\xed qu\xe9 l\xednea usar para datos m\xf3viles.",
                      },
                      { type: "radio_row", label: "Principal" },
                      {
                        type: "radio_row",
                        label: "Recarga R\xe1pido",
                        selected: !0,
                        highlight: !0,
                      },
                    ],
                    cta: { label: "Listo" },
                    finger: !0,
                  },
                  text: "Seleccion\xe1 <strong>Recarga R\xe1pido</strong> como l\xednea de datos y toca <strong>Listo</strong>.",
                },
              ]),
              (this.prepQrPixelStep = {
                mockup: {
                  bezel: "android",
                  blocks: [
                    {
                      type: "android_topbar",
                      label: "Escanear c\xf3digo QR",
                      back: !0,
                    },
                    { type: "qr_viewfinder" },
                    {
                      type: "caption",
                      text: "Aline\xe1 el c\xf3digo dentro del recuadro",
                    },
                  ],
                  finger: !0,
                },
                text: "En tu Android abr\xed <strong>Ajustes \u2192 Red e Internet \u2192 SIMs \u2192 A\xf1adir eSIM \u2192 Usar c\xf3digo QR</strong> y apunt\xe1 la c\xe1mara al QR de esta app.",
              }),
              (this.prepManualPixelStep = {
                mockup: {
                  bezel: "android",
                  blocks: [
                    {
                      type: "android_topbar",
                      label: "Ingresar c\xf3digo",
                      back: !0,
                    },
                    {
                      type: "android_input_field",
                      label: "C\xd3DIGO DE ACTIVACI\xd3N",
                      placeholder: "LPA:1$smdp.example.com$AB12-CD34",
                    },
                    {
                      type: "caption",
                      text: "Copi\xe1 el c\xf3digo desde esta app y pegalo aqu\xed.",
                    },
                  ],
                  cta: { label: "Continuar" },
                  finger: !0,
                },
                text: "En tu Android abr\xed <strong>Ajustes \u2192 Red e Internet \u2192 SIMs \u2192 A\xf1adir eSIM \u2192 Ingresar manualmente</strong> y peg\xe1 el c\xf3digo desde esta app.",
              }),
              (this.samsungSettingsStep = {
                mockup: {
                  bezel: "android",
                  blocks: [
                    { type: "status_bar" },
                    { type: "android_topbar", label: "Ajustes", search: !0 },
                    { type: "profile_row", name: "John Doe", initial: "J" },
                    {
                      type: "settings_row",
                      icon: "wifi",
                      icon_bg: "#1A73E8",
                      label: "Conexiones",
                      sublabel: "Wi-Fi \u2022 Bluetooth \u2022 Modo avi\xf3n",
                      highlight: !0,
                    },
                  ],
                },
                text: "01. <strong>Ajustes</strong> \u2192 toca <strong>Conexiones</strong>.",
              }),
              (this.samsungConnectionsStep = {
                mockup: {
                  bezel: "android",
                  blocks: [
                    { type: "status_bar" },
                    {
                      type: "android_topbar",
                      label: "Conexiones",
                      back: !0,
                      search: !0,
                    },
                    {
                      type: "settings_row",
                      icon: "wifi",
                      icon_bg: "#1A73E8",
                      label: "Wi-Fi",
                      sublabel: "Tu red Wi-Fi",
                      toggle: !0,
                      toggle_on: !0,
                    },
                    {
                      type: "settings_row",
                      icon: "cellular-outline",
                      icon_bg: "#5F6368",
                      label: "Redes m\xf3viles",
                    },
                    {
                      type: "settings_row",
                      icon: "card-outline",
                      icon_bg: "#1A73E8",
                      label: "SIM manager",
                      highlight: !0,
                    },
                  ],
                },
                text: "02. Dentro de Conexiones, toca <strong>SIM manager</strong>.",
              }),
              (this.samsungSimManagerStep = {
                mockup: {
                  bezel: "android",
                  blocks: [
                    { type: "status_bar" },
                    { type: "android_topbar", label: "SIM manager", back: !0 },
                    { type: "section_label", text: "SIM CARDS" },
                    {
                      type: "sim_row",
                      badge: "1",
                      badge_color: "#1A73E8",
                      label: "SIM 1",
                      carrier: "Tu operador",
                      phone: "+00 (000) 000-0000",
                      toggle_on: !0,
                    },
                    { type: "section_label", text: "ESIMS" },
                    {
                      type: "add_row",
                      icon: "add-outline",
                      icon_color: "#34A853",
                      label: "A\xf1adir eSIM",
                      description:
                        "Descarga una eSIM para conectarte sin tarjeta f\xedsica.",
                      highlight: !0,
                    },
                  ],
                },
                text: "03. En eSIMs, toca <strong>+ A\xf1adir eSIM</strong>.",
              }),
              (this.samsungAddEsimQrStep = {
                mockup: {
                  bezel: "android",
                  blocks: [
                    { type: "status_bar" },
                    {
                      type: "android_topbar",
                      label: "A\xf1adir eSIM",
                      back: !0,
                    },
                    {
                      type: "subtitle",
                      text: "Escane\xe1 el c\xf3digo QR de tu operador o ingres\xe1 los detalles manualmente.",
                    },
                    {
                      type: "section_label",
                      text: "OTRAS FORMAS DE A\xd1ADIR SIMS",
                    },
                    {
                      type: "add_row",
                      icon: "qr-code-outline",
                      icon_color: "#1A73E8",
                      label: "Escanear c\xf3digo QR",
                      description: "Del proveedor de servicio",
                      highlight: !0,
                    },
                  ],
                },
                text: "04. Toca <strong>Escanear c\xf3digo QR</strong>.",
              }),
              (this.samsungAddEsimManualStep = {
                mockup: {
                  bezel: "android",
                  blocks: [
                    { type: "status_bar" },
                    {
                      type: "android_topbar",
                      label: "A\xf1adir eSIM",
                      back: !0,
                    },
                    {
                      type: "subtitle",
                      text: "Escane\xe1 el c\xf3digo QR de tu operador o ingres\xe1 los detalles manualmente.",
                    },
                    {
                      type: "section_label",
                      text: "OTRAS FORMAS DE A\xd1ADIR SIMS",
                    },
                    {
                      type: "add_row",
                      icon: "qr-code-outline",
                      icon_color: "#5F6368",
                      label: "Escanear c\xf3digo QR",
                      description: "Del proveedor de servicio",
                    },
                    {
                      type: "add_row",
                      icon: "create-outline",
                      icon_color: "#1A73E8",
                      label: "Ingresar manualmente",
                      description: "Peg\xe1 el c\xf3digo de activaci\xf3n",
                      highlight: !0,
                    },
                  ],
                },
                text: "04. Toca <strong>Ingresar manualmente</strong>.",
              }),
              (this.samsungScanQrStep = {
                mockup: {
                  bezel: "android",
                  blocks: [
                    { type: "qr_viewfinder" },
                    {
                      type: "caption",
                      text: "Aline\xe1 el c\xf3digo QR dentro del recuadro.",
                    },
                  ],
                },
                text: "05. Apunt\xe1 la c\xe1mara al c\xf3digo QR de esta app.",
              }),
              (this.samsungManualInputStep = {
                mockup: {
                  bezel: "android",
                  blocks: [
                    { type: "status_bar" },
                    {
                      type: "android_topbar",
                      label: "Ingresar c\xf3digo",
                      back: !0,
                    },
                    {
                      type: "android_input_field",
                      label: "C\xd3DIGO DE ACTIVACI\xd3N",
                      placeholder: "LPA:1$smdp.example.com$AB12-CD34",
                    },
                    {
                      type: "caption",
                      text: "Copi\xe1 el c\xf3digo desde esta app y pegalo aqu\xed.",
                    },
                  ],
                  cta: { label: "Continuar" },
                },
                text: "05. Peg\xe1 el c\xf3digo de activaci\xf3n y toca <strong>Continuar</strong>.",
              }),
              (this.samsungAddConfirmStep = {
                mockup: {
                  bezel: "android",
                  blocks: [
                    { type: "status_bar" },
                    {
                      type: "android_topbar",
                      label: "A\xf1adir eSIM",
                      back: !0,
                    },
                    {
                      type: "app_icon",
                      icon: "add-outline",
                      background: "#1A73E8",
                    },
                    {
                      type: "title",
                      text: "\xbfA\xf1adir Recarga R\xe1pido eSIM?",
                      align: "center",
                    },
                    {
                      type: "subtitle",
                      text: "Esto permitir\xe1 que tu tel\xe9fono se conecte a la red de Recarga R\xe1pido.",
                      align: "center",
                    },
                  ],
                  cta: { label: "A\xf1adir" },
                },
                text: "06. Esper\xe1 que se identifique el plan y toca <strong>A\xf1adir</strong>.",
              }),
              (this.samsungLabelStep = {
                mockup: {
                  bezel: "android",
                  blocks: [
                    { type: "status_bar" },
                    { type: "android_topbar", label: "SIM manager", back: !0 },
                    { type: "section_label", text: "SIM CARDS" },
                    {
                      type: "sim_row",
                      badge: "1",
                      badge_color: "#1A73E8",
                      label: "SIM 1",
                      carrier: "Tu operador",
                      phone: "+00 (000) 000-0000",
                      toggle_on: !0,
                    },
                    { type: "section_label", text: "ESIMS" },
                    {
                      type: "sim_row",
                      badge: "2",
                      badge_color: "#34A853",
                      label: "Recarga R\xe1pido",
                      carrier: "Sin n\xfamero",
                      toggle_on: !0,
                      highlight: !0,
                    },
                  ],
                },
                text: "07. Listo. Toc\xe1 la nueva l\xednea si quer\xe9s renombrarla.",
              }),
              (this.samsungQrFlow = [
                this.samsungSettingsStep,
                this.samsungConnectionsStep,
                this.samsungSimManagerStep,
                this.samsungAddEsimQrStep,
                this.samsungScanQrStep,
                this.samsungAddConfirmStep,
                this.samsungLabelStep,
              ]),
              (this.samsungManualFlow = [
                this.samsungSettingsStep,
                this.samsungConnectionsStep,
                this.samsungSimManagerStep,
                this.samsungAddEsimManualStep,
                this.samsungManualInputStep,
                this.samsungAddConfirmStep,
                this.samsungLabelStep,
              ]),
              (this.samsungAutomaticFlow = [
                this.samsungAddConfirmStep,
                this.samsungLabelStep,
              ]),
              (this.prepQrAndroidStep = this.samsungScanQrStep),
              (this.prepManualAndroidStep = this.samsungManualInputStep),
              (this.nativeAndroidSteps = this.samsungAutomaticFlow),
              this.platform.ready().then(() => {
                this.onBackButtonEvent =
                  this.platform.backButton.subscribeWithPriority(1, () => {
                    this.goBack();
                  });
              }));
          }
          get installStepsByTab() {
            return {
              automatic: {
                ios: this.nativeIosSteps,
                android: this.samsungAutomaticFlow,
                pixel: this.nativePixelSteps,
              },
              qr: {
                ios: [this.prepQrStep, ...this.nativeIosSteps],
                android: this.samsungQrFlow,
                pixel: [this.prepQrPixelStep, ...this.nativePixelSteps],
              },
              manual: {
                ios: [this.prepManualStep, ...this.nativeIosSteps],
                android: this.samsungManualFlow,
                pixel: [this.prepManualPixelStep, ...this.nativePixelSteps],
              },
            };
          }
          setPlatform(t) {
            this.selectedPlatform !== t &&
              ((this.selectedPlatform = t), this.cdr.markForCheck());
          }
          ngOnInit() {
            ((this.selectedPlatform = this.platform.is("android")
              ? "android"
              : "ios"),
              (this.queryParamsSubscription = this.route.queryParams
                .pipe((0, d.R)(this.destroy$))
                .subscribe((t) => {
                  var e, n, i, o, a;
                  const r =
                    null !== (e = null == t ? void 0 : t.transaction_id) &&
                    void 0 !== e
                      ? e
                      : null;
                  (this.transaction_id !== r &&
                    ((this.manualDetailsLoaded = !1),
                    (this.loadedTransactionId = null)),
                    (this.transaction_id = r),
                    (this.esimName =
                      null !== (n = null == t ? void 0 : t.esimName) &&
                      void 0 !== n
                        ? n
                        : null),
                    (this.data_display =
                      null !== (i = null == t ? void 0 : t.data_display) &&
                      void 0 !== i
                        ? i
                        : null),
                    (this.duration_days_display =
                      null !==
                        (o = null == t ? void 0 : t.duration_days_display) &&
                      void 0 !== o
                        ? o
                        : null),
                    (this.country_code =
                      null !== (a = null == t ? void 0 : t.country_code) &&
                      void 0 !== a
                        ? a
                        : null),
                    this.getInstallDetails(),
                    this.cdr.markForCheck());
                })));
          }
          ngOnDestroy() {
            (this.destroy$.next(),
              this.destroy$.complete(),
              this.viewLeave$.next(),
              this.viewLeave$.complete(),
              this.queryParamsSubscription &&
                (this.queryParamsSubscription.unsubscribe(),
                (this.queryParamsSubscription = null)),
              this.onBackButtonEvent &&
                (this.onBackButtonEvent.unsubscribe(),
                (this.onBackButtonEvent = null)));
          }
          ionViewWillLeave() {
            this.viewLeave$.next();
          }
          ionViewDidEnter() {
            (this._analyticsService.setFirebaseScreenName(
              "esim_install",
              "EsimInstallPage",
            ),
              this._analyticsService.logFirebaseEvent(
                this._analyticsService.CUSTOM_EVENTS.RR_PAGE_VIEW_ESIM_INSTALL,
              ));
          }
          setInstallTab(t) {
            ((this.installTab = t),
              "manual" === this.installTab &&
                !this.manualDetailsLoaded &&
                !this.manualDetailsLoading &&
                this.getInstallDetails());
          }
          getInstallDetails() {
            !this.transaction_id ||
              this.manualDetailsLoading ||
              (this.manualDetailsLoaded &&
                this.loadedTransactionId === this.transaction_id) ||
              ((this.manualDetailsLoading = !0),
              (this.isLoadingQr = !0),
              this.esimService
                .getInstallDetails(this.transaction_id)
                .pipe((0, d.R)(this.viewLeave$))
                .subscribe(
                  (t) => {
                    ((this.manualDetailsLoading = !1),
                      (this.isLoadingQr = !1),
                      (this.manualDetailsLoaded = !0),
                      (this.loadedTransactionId = this.transaction_id),
                      (this.installDetails = t || null));
                    const e = this.parseLpa(
                      (null == t ? void 0 : t.lpa) ||
                        (null == t ? void 0 : t.qr_data) ||
                        "",
                    );
                    ((this.smdpAddress =
                      this.normalizeSmdpAddress(
                        null == t ? void 0 : t.smdpAddress,
                      ) ||
                      (null == t ? void 0 : t.rspUrl) ||
                      (null == t ? void 0 : t.rsp_url) ||
                      e.smdpAddress ||
                      null),
                      (this.activationCode =
                        (null == t ? void 0 : t.matchingId) ||
                        (null == t ? void 0 : t.matching_id) ||
                        e.matchingId ||
                        null),
                      (this.qrCodeBase64 = this.normalizeQrImage(
                        (null == t ? void 0 : t.imageBase64) ||
                          (null == t ? void 0 : t.qr_image_base64) ||
                          (null == t ? void 0 : t.zipBase64) ||
                          null,
                      )),
                      (this.automaticInstallUrl =
                        this.resolveAutomaticInstallUrl(t)),
                      this._analyticsService.logFirebaseEvent(
                        this._analyticsService.CUSTOM_EVENTS
                          .RR_ESIM_INSTALL_DETAILS_LOADED,
                        {
                          transaction_id: this.transaction_id || "",
                          install_method: this.automaticInstallUrl
                            ? "automatic_available"
                            : "manual_only",
                        },
                      ),
                      this.cdr.markForCheck());
                  },
                  (t) => {
                    ((this.manualDetailsLoading = !1),
                      (this.isLoadingQr = !1),
                      (this.manualDetailsLoaded = !0),
                      this._analyticsService.logFirebaseEvent(
                        this._analyticsService.CUSTOM_EVENTS
                          .RR_ESIM_INSTALL_DETAILS_FAILED,
                        { transaction_id: this.transaction_id || "" },
                      ),
                      this.cdr.markForCheck(),
                      this.showGeneralError(),
                      this.goBack());
                  },
                ));
          }
          parseLpa(t) {
            if (!t) return { smdpAddress: null, matchingId: null };
            const e = String(t).trim().split("$");
            return e.length >= 3
              ? { smdpAddress: e[1] || null, matchingId: e[2] || null }
              : { smdpAddress: null, matchingId: null };
          }
          normalizeSmdpAddress(t) {
            if (!t) return null;
            const e = String(t).trim();
            return e.toUpperCase().startsWith("LPA:")
              ? this.parseLpa(e).smdpAddress
              : e;
          }
          resolveAutomaticInstallUrl(t) {
            return t
              ? this.platform.is("ios")
                ? t.install_url_ios ||
                  t.appleInstallUrl ||
                  this.buildInstallUrlFromLpa("ios", t.lpa || t.qr_data || null)
                : this.platform.is("android")
                  ? t.install_url_android ||
                    t.androidInstallUrl ||
                    this.buildInstallUrlFromLpa(
                      "android",
                      t.lpa || t.qr_data || null,
                    )
                  : t.install_url_ios ||
                    t.appleInstallUrl ||
                    t.install_url_android ||
                    t.androidInstallUrl ||
                    this.buildInstallUrlFromLpa(
                      "ios",
                      t.lpa || t.qr_data || null,
                    )
              : null;
          }
          buildInstallUrlFromLpa(t, e) {
            if (!e) return null;
            const n = encodeURIComponent(String(e).trim());
            return "android" === t
              ? `https://esimsetup.android.com/esim_qrcode_provisioning?carddata=${n}`
              : `https://esimsetup.apple.com/esim_qrcode_provisioning?carddata=${n}`;
          }
          normalizeQrImage(t) {
            if (!t) return null;
            const e = String(t).trim();
            return e
              ? e.startsWith("data:image") || /^https?:\/\//i.test(e)
                ? e
                : `data:image/png;base64,${e}`
              : null;
          }
          onClickAutomaticInstall() {
            this.manualDetailsLoading ||
              !this.automaticInstallUrl ||
              (this._analyticsService.logFirebaseEvent(
                this._analyticsService.CUSTOM_EVENTS
                  .RR_ESIM_INSTALL_AUTOMATIC_CLICK,
                {
                  transaction_id: this.transaction_id || "",
                  platform: this.platform.is("ios") ? "ios" : "android",
                },
              ),
              this._utilsService.openUrl(this.automaticInstallUrl, "_system"));
          }
          goBack() {
            this.navCtrl.navigateBack("/esim-history");
          }
          onScroll(t) {
            ((this.scrollHeader = t.detail.scrollTop >= g.V),
              this.cdr.markForCheck());
          }
          copyManualCode(t) {
            var e;
            return (0, l.mG)(this, void 0, void 0, function* () {
              if (!t) return;
              const n =
                t === this.smdpAddress
                  ? "smdp_address"
                  : t === this.activationCode
                    ? "activation_code"
                    : "unknown";
              try {
                (yield this.writeToClipboard(t),
                  this._analyticsService.trackCustomerIoEvent(
                    "install_manual_code_copied",
                    {
                      product_type: "esim",
                      transaction_id: this.transaction_id || null,
                      country_code: this.country_code || null,
                      code_kind: n,
                      platform: this.platform.is("ios")
                        ? "ios"
                        : this.platform.is("android")
                          ? "android"
                          : "web",
                    },
                  ),
                  yield this._utilsService.showToast(
                    "bottom",
                    this._translate.instant("utils_service.pin_copied"),
                    [],
                    1800,
                  ));
              } catch (i) {
                yield this._utilsService.showToast(
                  "bottom",
                  (null === (e = this._utilsService.messages) || void 0 === e
                    ? void 0
                    : e.GENERAL_ERROR) || "Error",
                  [],
                  2200,
                );
              }
            });
          }
          writeToClipboard(t) {
            var e;
            return (0, l.mG)(this, void 0, void 0, function* () {
              try {
                return void (yield p.T.write({ string: t }));
              } catch (i) {}
              if (
                null ===
                  (e = null == navigator ? void 0 : navigator.clipboard) ||
                void 0 === e
                  ? void 0
                  : e.writeText
              )
                return void (yield navigator.clipboard.writeText(t));
              const n = document.createElement("textarea");
              ((n.value = t),
                n.setAttribute("readonly", ""),
                (n.style.position = "absolute"),
                (n.style.left = "-9999px"),
                document.body.appendChild(n),
                n.select());
              try {
                if (!document.execCommand("copy"))
                  throw new Error("execCommand copy failed");
              } finally {
                document.body.removeChild(n);
              }
            });
          }
          showGeneralError() {
            var t;
            this._utilsService.showErrorAlert(
              (null === (t = this._utilsService.messages) || void 0 === t
                ? void 0
                : t.GENERAL_ERROR) || "Error",
            );
          }
          trackByIndex(t) {
            return t;
          }
          range(t) {
            return Array.from({ length: Math.max(0, 0 | t) }, (t, e) => e);
          }
        }
        return (
          (t.ɵfac = function (e) {
            return new (e || t)(
              _.Y36(r.t4),
              _.Y36(r.SH),
              _.Y36(s.gz),
              _.Y36(u.R),
              _.Y36(x.y),
              _.Y36(b.F),
              _.Y36(a.sK),
              _.Y36(_.sBO),
            );
          }),
          (t.ɵcmp = _.Xpm({
            type: t,
            selectors: [["app-esim-install"]],
            decls: 26,
            vars: 25,
            consts: [
              [3, "ngClass"],
              ["slot", "start"],
              [
                "shape",
                "round",
                "fill",
                "solid",
                "aria-label",
                "Volver",
                1,
                "circle-btn",
                3,
                "click",
              ],
              ["src", "assets/imgs/arrow_back.svg"],
              [1, "install-header-title"],
              [1, "ion-padding", 3, "scrollEvents", "ionScroll"],
              [1, "install-sheet"],
              [1, "plan-sheet__main"],
              [1, "plan-sheet__tabs"],
              ["type", "button", 1, "plan-sheet__tab", 3, "click"],
              ["class", "plan-sheet__tab-panel", 4, "ngIf"],
              ["installGuideTemplate", ""],
              [1, "plan-sheet__tab-panel"],
              [1, "auto-card"],
              [1, "auto-card__header"],
              [1, "auto-card__title"],
              ["name", "download-outline", 1, "auto-card__title-icon"],
              [1, "auto-card__badge"],
              ["name", "sparkles-outline", 1, "auto-card__badge-icon"],
              [1, "qr-card__body"],
              [1, "qr-card__description"],
              ["class", "install-auto-cta", 4, "ngIf", "ngIfElse"],
              ["loadingAutomaticDetails", ""],
              [4, "ngTemplateOutlet", "ngTemplateOutletContext"],
              [1, "install-auto-cta"],
              [
                "expand",
                "block",
                1,
                "rr-btn",
                "rr-btn--primary",
                "primary-action",
                3,
                "disabled",
                "click",
              ],
              ["name", "download-outline", 1, "icon-install"],
              [
                1,
                "qr-card__qr-placeholder",
                2,
                "display",
                "flex",
                "align-items",
                "center",
                "justify-content",
                "center",
              ],
              ["name", "crescent"],
              [1, "qr-card"],
              [1, "qr-card__header"],
              [1, "qr-card__title"],
              ["name", "qr-code-outline", 1, "qr-card__title-icon"],
              [1, "qr-card__qr-wrapper"],
              ["class", "qr-card__qr-placeholder", 4, "ngIf", "ngIfElse"],
              ["loadingQr", ""],
              [1, "qr-card__qr-hint"],
              [1, "qr-card__share"],
              [
                "expand",
                "block",
                1,
                "rr-btn",
                "rr-btn--primary",
                "primary-action",
              ],
              [1, "qr-card__qr-placeholder"],
              ["alt", "eSIM QR code", 3, "src"],
              [
                "src",
                "assets/imgs/logo-short-r.png",
                "alt",
                "",
                1,
                "qr-logo-decoration",
              ],
              ["class", "manual-codes", 4, "ngIf", "ngIfElse"],
              ["loadingManualDetails", ""],
              [1, "manual-codes"],
              [1, "manual-code-row"],
              [1, "manual-code-row__main"],
              [1, "manual-code-row__label"],
              [1, "manual-code-row__value"],
              ["type", "button", 1, "manual-code-row__copy", 3, "click"],
              ["name", "copy-outline"],
              [1, "install-steps-card"],
              [1, "install-steps-card__header"],
              [1, "install-steps-card__title"],
              [
                "name",
                "phone-portrait-outline",
                1,
                "install-steps-card__title-icon",
              ],
              [1, "install-steps-card__hint"],
              [1, "auto-card__list", "auto-card__list--compact"],
              [1, "auto-card__item", "auto-card__item--compact"],
              [
                "name",
                "wifi-outline",
                1,
                "auto-card__item-icon",
                "auto-card__item-icon--sm",
              ],
              [1, "auto-card__item-text", "auto-card__item-text--sm"],
              [
                "name",
                "flash-off-outline",
                1,
                "auto-card__item-icon",
                "auto-card__item-icon--sm",
              ],
              [
                "name",
                "airplane-outline",
                1,
                "auto-card__item-icon",
                "auto-card__item-icon--md",
              ],
              [1, "rr-segmented", "install-steps-card__platform"],
              ["type", "button", 1, "rr-seg-item", 3, "click"],
              ["name", "logo-apple"],
              ["name", "logo-android"],
              ["name", "logo-google"],
              ["pager", "true", 1, "install-steps-slides", 3, "options"],
              [4, "ngFor", "ngForOf", "ngForTrackBy"],
              [1, "install-step"],
              [1, "install-step__image-wrapper"],
              [3, "bezel", "showFinger", 4, "ngIf", "ngIfElse"],
              ["legacyImg", ""],
              [1, "install-step__caption"],
              [1, "install-step__label"],
              [1, "install-step__text", 3, "innerHTML"],
              [3, "bezel", "showFinger"],
              [1, "ios-screen"],
              [3, "ngSwitch", 4, "ngFor", "ngForOf", "ngForTrackBy"],
              ["class", "ios-screen__cta-wrapper", 4, "ngIf"],
              [3, "ngSwitch"],
              [
                "class",
                "ios-screen__cancel",
                "type",
                "button",
                4,
                "ngSwitchCase",
              ],
              [
                "class",
                "ios-screen__back",
                "type",
                "button",
                4,
                "ngSwitchCase",
              ],
              ["class", "ios-screen__hero", 4, "ngSwitchCase"],
              ["class", "ios-screen__app-icon-wrapper", 4, "ngSwitchCase"],
              [
                "class",
                "ios-screen__title",
                3,
                "text-align",
                4,
                "ngSwitchCase",
              ],
              [
                "class",
                "ios-screen__subtitle",
                3,
                "text-align",
                4,
                "ngSwitchCase",
              ],
              ["class", "ios-screen__skeleton", 3, "width", 4, "ngSwitchCase"],
              ["class", "ios-screen__section-label", 4, "ngSwitchCase"],
              [
                "class",
                "ios-screen__list-row",
                3,
                "is-highlighted",
                4,
                "ngSwitchCase",
              ],
              ["class", "ios-screen__toggle-row", 4, "ngSwitchCase"],
              [
                "class",
                "ios-screen__radio-row",
                3,
                "is-highlighted",
                4,
                "ngSwitchCase",
              ],
              ["class", "ios-screen__caption", 4, "ngSwitchCase"],
              ["class", "ios-screen__qr-viewfinder", 4, "ngSwitchCase"],
              ["class", "ios-screen__input-field", 4, "ngSwitchCase"],
              ["class", "android-topbar", 4, "ngSwitchCase"],
              ["class", "android-statusbar", 4, "ngSwitchCase"],
              ["class", "profile-row", 4, "ngSwitchCase"],
              ["class", "android-dialog", 4, "ngSwitchCase"],
              ["class", "android-input", 4, "ngSwitchCase"],
              ["class", "android-progress", 4, "ngSwitchCase"],
              ["class", "settings-row", 3, "is-highlighted", 4, "ngSwitchCase"],
              ["class", "sim-row", 3, "is-highlighted", 4, "ngSwitchCase"],
              ["class", "add-row", 3, "is-highlighted", 4, "ngSwitchCase"],
              ["type", "button", 1, "ios-screen__cancel"],
              ["type", "button", 1, "ios-screen__back"],
              ["name", "chevron-back-outline", 1, "ios-screen__back-icon"],
              [1, "ios-screen__hero"],
              [1, "ios-screen__hero-icon", 3, "name"],
              [1, "ios-screen__app-icon-wrapper"],
              [1, "ios-screen__app-icon"],
              [1, "ios-screen__app-icon-inner", 3, "name"],
              [1, "ios-screen__title"],
              [1, "ios-screen__subtitle"],
              [1, "ios-screen__skeleton"],
              [
                "class",
                "ios-screen__skeleton-bar",
                3,
                "width",
                4,
                "ngFor",
                "ngForOf",
                "ngForTrackBy",
              ],
              [1, "ios-screen__skeleton-bar"],
              [1, "ios-screen__section-label"],
              [1, "ios-screen__list-row"],
              [1, "ios-screen__list-badge"],
              [1, "ios-screen__list-content"],
              [1, "ios-screen__list-label"],
              ["class", "ios-screen__list-sublabel", 4, "ngIf"],
              [
                "name",
                "checkmark-outline",
                "class",
                "ios-screen__list-check",
                4,
                "ngIf",
                "ngIfElse",
              ],
              ["rowChevron", ""],
              [1, "ios-screen__list-sublabel"],
              ["name", "checkmark-outline", 1, "ios-screen__list-check"],
              [
                "name",
                "chevron-forward-outline",
                1,
                "ios-screen__list-chevron",
              ],
              [1, "ios-screen__toggle-row"],
              [1, "ios-screen__toggle-label"],
              [1, "ios-screen__toggle-switch"],
              [1, "ios-screen__toggle-thumb"],
              [1, "ios-screen__radio-row"],
              [1, "ios-screen__radio-dot"],
              [1, "ios-screen__radio-label"],
              [1, "ios-screen__caption"],
              [1, "ios-screen__qr-viewfinder"],
              [1, "ios-screen__qr-corner", "ios-screen__qr-corner--tl"],
              [1, "ios-screen__qr-corner", "ios-screen__qr-corner--tr"],
              [1, "ios-screen__qr-corner", "ios-screen__qr-corner--bl"],
              [1, "ios-screen__qr-corner", "ios-screen__qr-corner--br"],
              ["name", "qr-code-outline", 1, "ios-screen__qr-icon"],
              [1, "ios-screen__input-field"],
              [1, "ios-screen__input-label"],
              [1, "ios-screen__input-value"],
              [1, "android-topbar"],
              [
                "name",
                "arrow-back-outline",
                "class",
                "android-topbar__back",
                4,
                "ngIf",
              ],
              [1, "android-topbar__title"],
              [
                "name",
                "search-outline",
                "class",
                "android-topbar__action",
                4,
                "ngIf",
              ],
              [
                "name",
                "ellipsis-vertical",
                "class",
                "android-topbar__action",
                4,
                "ngIf",
              ],
              ["name", "arrow-back-outline", 1, "android-topbar__back"],
              ["name", "search-outline", 1, "android-topbar__action"],
              ["name", "ellipsis-vertical", 1, "android-topbar__action"],
              [1, "android-statusbar"],
              [1, "android-statusbar__time"],
              [1, "android-statusbar__icons"],
              ["name", "wifi-outline"],
              ["name", "cellular-outline"],
              ["name", "battery-full-outline"],
              [1, "profile-row"],
              [1, "profile-row__avatar"],
              [1, "profile-row__content"],
              [1, "profile-row__name"],
              [1, "profile-row__sub"],
              [1, "android-dialog"],
              ["class", "android-dialog__icon", 3, "background", 4, "ngIf"],
              [1, "android-dialog__title"],
              [1, "android-dialog__body"],
              [1, "android-dialog__actions"],
              [
                "type",
                "button",
                "class",
                "android-dialog__btn android-dialog__btn--text",
                4,
                "ngIf",
              ],
              [
                "type",
                "button",
                1,
                "android-dialog__btn",
                "android-dialog__btn--primary",
              ],
              [1, "android-dialog__icon"],
              [3, "name"],
              [
                "type",
                "button",
                1,
                "android-dialog__btn",
                "android-dialog__btn--text",
              ],
              [1, "android-input"],
              [1, "android-input__label"],
              [1, "android-input__box"],
              [1, "android-input__value"],
              [1, "android-progress"],
              [1, "android-progress__spinner"],
              [1, "android-progress__label"],
              [1, "settings-row"],
              [1, "settings-row__icon"],
              [1, "settings-row__content"],
              [1, "settings-row__label"],
              ["class", "settings-row__sublabel", 4, "ngIf"],
              ["class", "settings-row__toggle", 3, "is-on", 4, "ngIf"],
              [1, "settings-row__sublabel"],
              [1, "settings-row__toggle"],
              [1, "settings-row__toggle-thumb"],
              [1, "sim-row"],
              [1, "sim-row__badge"],
              [1, "sim-row__content"],
              [1, "sim-row__label"],
              ["class", "sim-row__sub", 4, "ngIf"],
              ["class", "sim-row__toggle", 3, "is-on", 4, "ngIf"],
              [1, "sim-row__sub"],
              [1, "sim-row__toggle"],
              [1, "sim-row__toggle-thumb"],
              [1, "add-row"],
              [1, "add-row__icon", 3, "name"],
              [1, "add-row__content"],
              [1, "add-row__label"],
              ["class", "add-row__desc", 4, "ngIf"],
              [1, "add-row__desc"],
              [1, "ios-screen__cta-wrapper"],
              ["type", "button", 1, "ios-screen__primary-btn"],
              [3, "src", "alt"],
            ],
            template: function (t, e) {
              (1 & t &&
                (_.TgZ(0, "ion-header", 0),
                _.TgZ(1, "ion-toolbar"),
                _.TgZ(2, "ion-buttons", 1),
                _.TgZ(3, "ion-button", 2),
                _.NdJ("click", function () {
                  return e.goBack();
                }),
                _._UZ(4, "ion-icon", 3),
                _.qZA(),
                _.qZA(),
                _.TgZ(5, "ion-title", 4),
                _._uU(6),
                _.ALo(7, "translate"),
                _.qZA(),
                _.qZA(),
                _.qZA(),
                _.TgZ(8, "ion-content", 5),
                _.NdJ("ionScroll", function (t) {
                  return e.onScroll(t);
                }),
                _.TgZ(9, "div", 6),
                _.TgZ(10, "div", 7),
                _.TgZ(11, "div", 8),
                _.TgZ(12, "button", 9),
                _.NdJ("click", function () {
                  return e.setInstallTab("automatic");
                }),
                _._uU(13),
                _.ALo(14, "translate"),
                _.qZA(),
                _.TgZ(15, "button", 9),
                _.NdJ("click", function () {
                  return e.setInstallTab("qr");
                }),
                _._uU(16),
                _.ALo(17, "translate"),
                _.qZA(),
                _.TgZ(18, "button", 9),
                _.NdJ("click", function () {
                  return e.setInstallTab("manual");
                }),
                _._uU(19),
                _.ALo(20, "translate"),
                _.qZA(),
                _.qZA(),
                _.YNc(21, v, 21, 16, "div", 10),
                _.YNc(22, P, 24, 19, "div", 10),
                _.YNc(23, T, 16, 13, "div", 10),
                _.qZA(),
                _.qZA(),
                _.YNc(24, Zt, 38, 28, "ng-template", null, 11, _.W1O),
                _.qZA()),
                2 & t &&
                  (_.Q6J("ngClass", _.VKq(23, Mt, e.scrollHeader)),
                  _.xp6(6),
                  _.hij(" ", _.lcZ(7, 15, "esim_install.page_title"), " "),
                  _.xp6(2),
                  _.Q6J("scrollEvents", !0),
                  _.xp6(4),
                  _.ekj("active", "automatic" === e.installTab),
                  _.xp6(1),
                  _.hij(" ", _.lcZ(14, 17, "esim_install.tab_automatic"), " "),
                  _.xp6(2),
                  _.ekj("active", "qr" === e.installTab),
                  _.xp6(1),
                  _.hij(" ", _.lcZ(17, 19, "esim_install.tab_qr"), " "),
                  _.xp6(2),
                  _.ekj("active", "manual" === e.installTab),
                  _.xp6(1),
                  _.hij(" ", _.lcZ(20, 21, "esim_install.tab_manual"), " "),
                  _.xp6(2),
                  _.Q6J("ngIf", "automatic" === e.installTab),
                  _.xp6(1),
                  _.Q6J("ngIf", "qr" === e.installTab),
                  _.xp6(1),
                  _.Q6J("ngIf", "manual" === e.installTab)));
            },
            directives: [
              r.Gu,
              i.mk,
              r.sr,
              r.Sm,
              r.YG,
              r.gu,
              r.wd,
              r.W2,
              i.O5,
              i.tP,
              r.PQ,
              r.Hr,
              i.sg,
              r.A$,
              w,
              i.RF,
              i.n9,
            ],
            pipes: [a.X$],
            styles: [
              '@charset "UTF-8";.install-header-title[_ngcontent-%COMP%]{padding-right:3em;padding-left:0}.plan-sheet__main[_ngcontent-%COMP%]{padding:0 2px}.install-hero[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:center;text-align:center;padding-bottom:16px}.install-hero__flag[_ngcontent-%COMP%]{width:54px;height:54px;border-radius:50%;background:#F5F6FF;border:1px solid #E3E6EF;display:flex;align-items:center;justify-content:center;margin-bottom:8px;box-shadow:0 1px 4px #6466e91f}.install-hero__flag[_ngcontent-%COMP%]   span[_ngcontent-%COMP%]{font-size:18px;font-weight:700;color:#6466e9}.install-hero__country[_ngcontent-%COMP%]{font-size:20px;font-weight:700;color:#1e1946;margin-bottom:4px}.install-hero__plan[_ngcontent-%COMP%]{font-size:14px;font-weight:600;color:#3a4457;margin-bottom:18px}.install-hero__subtitle[_ngcontent-%COMP%]{font-size:15px;color:#3a4457}.plan-sheet__tabs[_ngcontent-%COMP%]{display:flex;grid-gap:16px;gap:16px;margin:16px 0 4px;border-bottom:1px solid #E3E6EF}.plan-sheet__tab[_ngcontent-%COMP%]{position:relative;padding:6px 0 10px;background:transparent;border:none;font-size:15px;font-weight:600;color:#9aa2bc;cursor:pointer}.plan-sheet__tab.active[_ngcontent-%COMP%]{color:#6a6cec}.plan-sheet__tab.active[_ngcontent-%COMP%]:after{content:"";position:absolute;left:0;right:0;bottom:-1px;height:3px;border-radius:999px;background:#6A6CEC}.plan-sheet__tab-panel[_ngcontent-%COMP%]{padding-top:10px}.auto-card[_ngcontent-%COMP%]{background:#FFFFFF;border-radius:22px;border:1px solid #E3E6F0;padding:14px 16px 28px;box-shadow:0 2px 6px #0f1f440a}.auto-card__header[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;grid-gap:5px;gap:5px;margin-bottom:10px}.auto-card__title[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:8px;gap:8px;font-size:15px;font-weight:700;color:#1e1946}.auto-card__title-icon[_ngcontent-%COMP%]{font-size:20px;color:#6466e9}.auto-card__badge[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:6px;gap:6px;padding:4px 8px;border-radius:999px;background:#F5F6FF;border:1px solid #E3E6F0;font-size:11px;color:#6466e9}.auto-card__badge-icon[_ngcontent-%COMP%]{font-size:14px}.auto-card__body[_ngcontent-%COMP%]{margin-top:4px}.auto-card__info-title[_ngcontent-%COMP%]{font-size:14px;font-weight:700;color:#3a4457;margin-bottom:8px;margin-top:20px}.auto-card__list[_ngcontent-%COMP%]{list-style:none;padding:0;margin:0;display:flex;flex-direction:column;grid-gap:8px;gap:8px}.auto-card__list--compact[_ngcontent-%COMP%]{margin-top:12px;margin-bottom:12px}.auto-card__item[_ngcontent-%COMP%]{display:flex;align-items:flex-start;grid-gap:10px;gap:10px;margin:.3em 0}.auto-card__item--compact[_ngcontent-%COMP%]{margin:0}.auto-card__item-icon[_ngcontent-%COMP%]{font-size:24px;color:#6466e9;margin-top:2px}.auto-card__item-icon--sm[_ngcontent-%COMP%]{font-size:16px}.auto-card__item-icon--md[_ngcontent-%COMP%]{font-size:22px}.auto-card__item-text[_ngcontent-%COMP%]{font-size:13px;line-height:1.4;color:#3a4457}.auto-card__item-text--sm[_ngcontent-%COMP%]{font-size:12px}.install-auto-cta[_ngcontent-%COMP%]{margin-top:18px}ion-button.primary-action[_ngcontent-%COMP%]{font-size:14px;font-weight:600;margin-bottom:10px}ion-button.primary-action[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{margin-right:5px}.qr-card[_ngcontent-%COMP%]{background:#FFFFFF;border-radius:22px;border:1px solid #E3E6F0;padding:14px 16px 28px;box-shadow:0 2px 6px #0f1f440a}.qr-card__header[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;grid-gap:10px;gap:10px;margin-bottom:8px}.qr-card__title[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:8px;gap:8px;font-size:15px;font-weight:700;color:#1e1946}.qr-card__title-icon[_ngcontent-%COMP%]{font-size:20px;color:#6466e9}.qr-card__body[_ngcontent-%COMP%]{margin-top:4px}.qr-card__description[_ngcontent-%COMP%]{font-size:13px;color:#3a4457;margin:12px 0}.manual-codes[_ngcontent-%COMP%]{margin-top:8px;display:flex;flex-direction:column;grid-gap:8px;gap:8px}.manual-code-row[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;grid-gap:8px;gap:8px;padding:10px 12px;border-radius:14px;border:1px solid #E1E5F5;background:#FFFFFF;box-shadow:0 2px 4px #0f1f4408}.manual-code-row__main[_ngcontent-%COMP%]{flex:1;min-width:0;display:flex;flex-direction:column;grid-gap:4px;gap:4px}.manual-code-row__label[_ngcontent-%COMP%]{font-size:13px;font-weight:600;color:#000;text-transform:uppercase;letter-spacing:.06em}.manual-code-row__value[_ngcontent-%COMP%]{font-family:ui-monospace,SFMono-Regular,Menlo,Monaco,Consolas,"Liberation Mono","Courier New",monospace;font-size:12px;color:#7a8499;white-space:nowrap;overflow:hidden;text-overflow:ellipsis}.manual-code-row__copy[_ngcontent-%COMP%]{flex-shrink:0;width:32px;height:32px;border-radius:999px;border:none;background:#F3F4F8;display:flex;align-items:center;justify-content:center;padding:0;box-shadow:0 2px 6px #0f1f440f}.manual-code-row__copy[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#6a6cec}.manual-code-row__copy[_ngcontent-%COMP%]:active{transform:scale(.96)}.qr-card__qr-wrapper[_ngcontent-%COMP%]{background:#F8F9FF;border-radius:18px;padding:14px 12px 12px;text-align:center;border:1px dashed #D7DDE7}.qr-card__qr-placeholder[_ngcontent-%COMP%]{position:relative;display:inline-flex;align-items:center;justify-content:center;background:#FFFFFF;border-radius:18px;padding:8px;margin-bottom:10px}.qr-card__qr-placeholder[_ngcontent-%COMP%]   .qr-logo-decoration[_ngcontent-%COMP%]{position:absolute;top:50%;left:50%;transform:translate(-50%,-50%);width:40px;height:40px;-o-object-fit:contain;object-fit:contain;border-radius:8px;padding:4px;box-shadow:0 2px 4px #0000001a;z-index:10}.qr-card__qr-placeholder[_ngcontent-%COMP%]   img[_ngcontent-%COMP%]{width:100%;height:100%;-o-object-fit:contain;object-fit:contain}.qr-card__qr-placeholder[_ngcontent-%COMP%]   img[_ngcontent-%COMP%]{width:180px;max-width:60vw;display:block}.qr-card__qr-hint[_ngcontent-%COMP%]{font-size:12px;color:#3a4457;margin:0}.qr-card__share[_ngcontent-%COMP%]{margin-top:14px}.qr-share-btn[_ngcontent-%COMP%]{--border-radius: 9999px;font-size:15px;font-weight:600}[_nghost-%COMP%]   ion-content[_ngcontent-%COMP%]{--padding-bottom: 88px}.install-auto-cta[_ngcontent-%COMP%]{left:0;right:0;bottom:0;background:#FAFAFC;z-index:20}.install-steps-card[_ngcontent-%COMP%]{margin-top:14px;margin-bottom:14px;background:#FFFFFF;border-radius:22px;border:1px solid #E3E6F0;padding:14px 16px 5px;box-shadow:0 2px 6px #0f1f440a;position:relative}.install-steps-slides[_ngcontent-%COMP%]   .swiper-pagination[_ngcontent-%COMP%]{position:absolute;left:0;right:0;bottom:0px}.install-steps-card__header[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:2px;gap:2px;margin-bottom:8px}.install-steps-card__title[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:8px;gap:8px;font-size:15px;font-weight:700;color:#1e1946}.install-steps-card__title-icon[_ngcontent-%COMP%]{font-size:20px;color:#6466e9}.install-steps-card__hint[_ngcontent-%COMP%]{font-size:12px;color:#7a8499}.install-steps-slides[_ngcontent-%COMP%]{width:100%;margin-top:4px}.install-step[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:center;text-align:center;grid-gap:8px;gap:8px}.install-steps-card__platform[_ngcontent-%COMP%]{margin:4px 0 12px}.install-step__image-wrapper[_ngcontent-%COMP%]{width:100%;border-radius:22px;margin:0 auto;background:#FBFCFF;display:flex;justify-content:center;padding:12px 0}.install-step__image-wrapper[_ngcontent-%COMP%]   img[_ngcontent-%COMP%]{width:100%;display:block;-o-object-fit:contain;object-fit:contain}.ios-screen[_ngcontent-%COMP%]{flex:0 0 82%;width:100%;min-height:0;display:flex;flex-direction:column;padding:10px 16px 2px;box-sizing:border-box;font-family:-apple-system,BlinkMacSystemFont,"SF Pro Text","Helvetica Neue",sans-serif;overflow:hidden}.ios-screen__cancel[_ngcontent-%COMP%]{align-self:flex-start;background:transparent;border:0;padding:0;color:#007aff;font-size:13px;font-weight:400;cursor:pointer}.ios-screen__hero[_ngcontent-%COMP%]{margin-top:38px;display:flex;justify-content:center;align-items:center;color:#2666f0}.ios-screen__hero-icon[_ngcontent-%COMP%]{font-size:34px;display:block;transform:rotate(180deg)}.ios-screen__app-icon-wrapper[_ngcontent-%COMP%]{margin-top:14px;display:flex;justify-content:center}.ios-screen__app-icon[_ngcontent-%COMP%]{width:38px;height:38px;border-radius:9px;display:flex;align-items:center;justify-content:center;box-shadow:0 2px 4px #0000000f}.ios-screen__app-icon-inner[_ngcontent-%COMP%]{font-size:22px;color:#fff}.ios-screen__title[_ngcontent-%COMP%]{margin:12px 0 6px;text-align:center;font-size:16px;font-weight:700;color:#111827;letter-spacing:-.3px;line-height:1.2}.ios-screen__subtitle[_ngcontent-%COMP%]{margin:0 auto;max-width:92%;text-align:center;font-size:11px;line-height:1.4;color:#4b5563}.ios-screen__skeleton[_ngcontent-%COMP%]{margin:10px auto 0;display:flex;flex-direction:column;align-items:center;grid-gap:4px;gap:4px;width:60%}.ios-screen__skeleton-bar[_ngcontent-%COMP%]{width:100%;height:4px;border-radius:999px;background:#E5E7EB}.ios-screen__back[_ngcontent-%COMP%]{align-self:flex-start;display:inline-flex;align-items:center;grid-gap:2px;gap:2px;background:transparent;border:0;padding:0;color:#007aff;font-size:13px;font-weight:400;cursor:pointer}.ios-screen__back-icon[_ngcontent-%COMP%]{font-size:15px}.ios-screen__section-label[_ngcontent-%COMP%]{margin:10px 6px 4px;font-size:8px;font-weight:500;letter-spacing:.3px;text-transform:uppercase;color:#8e8e93}.ios-screen__list-row[_ngcontent-%COMP%]{margin-top:8px;display:flex;align-items:center;grid-gap:10px;gap:10px;padding:10px 12px;background:#FFFFFF;border-radius:10px;border:1px solid #EBECF0;opacity:.55}.ios-screen__list-row.is-highlighted[_ngcontent-%COMP%]{opacity:1;border-color:#c7cbd9;box-shadow:0 1px 3px #0f1f440f}.ios-screen__list-badge[_ngcontent-%COMP%]{flex:0 0 auto;display:inline-flex;align-items:center;justify-content:center;width:16px;height:16px;border-radius:3px;background:#8E8E93;color:#fff;font-size:9px;font-weight:700;line-height:1}.ios-screen__list-content[_ngcontent-%COMP%]{flex:1 1 auto;display:flex;flex-direction:column;grid-gap:2px;gap:2px;min-width:0}.ios-screen__list-label[_ngcontent-%COMP%]{font-size:12px;font-weight:500;color:#111827}.ios-screen__list-sublabel[_ngcontent-%COMP%]{font-size:9px;color:#8e8e93;line-height:1.2}.ios-screen__list-chevron[_ngcontent-%COMP%]{flex:0 0 auto;font-size:12px;color:#c7c7cc}.ios-screen__list-check[_ngcontent-%COMP%]{flex:0 0 auto;font-size:14px;color:#007aff}.ios-screen__caption[_ngcontent-%COMP%]{margin:14px 4px 0;text-align:center;font-size:9px;line-height:1.35;color:#8e8e93}.ios-screen__toggle-row[_ngcontent-%COMP%]{margin-top:8px;display:flex;align-items:center;justify-content:space-between;grid-gap:10px;gap:10px;padding:10px 12px;background:#FFFFFF;border-radius:10px;border:1px solid #EBECF0}.ios-screen__toggle-label[_ngcontent-%COMP%]{flex:1 1 auto;font-size:11px;font-weight:500;color:#111827}.ios-screen__toggle-switch[_ngcontent-%COMP%]{flex:0 0 auto;position:relative;width:28px;height:16px;border-radius:999px;background:#E5E5EA;transition:background .2s ease}.ios-screen__toggle-switch.is-on[_ngcontent-%COMP%]{background:#34C759}.ios-screen__toggle-thumb[_ngcontent-%COMP%]{position:absolute;top:1px;left:1px;width:14px;height:14px;border-radius:50%;background:#FFFFFF;box-shadow:0 1px 2px #00000026;transition:transform .2s ease}.ios-screen__toggle-switch.is-on[_ngcontent-%COMP%]   .ios-screen__toggle-thumb[_ngcontent-%COMP%]{transform:translate(12px)}.ios-screen__radio-row[_ngcontent-%COMP%]{margin-top:8px;display:flex;align-items:flex-start;grid-gap:10px;gap:10px;padding:10px 12px;background:#FFFFFF;border-radius:10px;border:1px solid #EBECF0;opacity:.55}.ios-screen__radio-row.is-highlighted[_ngcontent-%COMP%]{opacity:1;border-color:#c7cbd9;box-shadow:0 1px 3px #0f1f440f}.ios-screen__radio-dot[_ngcontent-%COMP%]{flex:0 0 auto;position:relative;width:14px;height:14px;border-radius:50%;border:1.5px solid #C7C7CC;margin-top:1px}.ios-screen__radio-dot.is-selected[_ngcontent-%COMP%]{border-color:#007aff}.ios-screen__radio-dot.is-selected[_ngcontent-%COMP%]:after{content:"";position:absolute;top:2px;left:2px;width:7px;height:7px;border-radius:50%;background:#007AFF}.ios-screen__radio-label[_ngcontent-%COMP%]{flex:1 1 auto;font-size:11px;font-weight:500;color:#111827;line-height:1.3}.ios-screen__qr-viewfinder[_ngcontent-%COMP%]{position:relative;margin:16px auto 0;width:78%;aspect-ratio:1/1;background:#1C1C1E;border-radius:6px;display:flex;align-items:center;justify-content:center;overflow:hidden}.ios-screen__qr-corner[_ngcontent-%COMP%]{position:absolute;width:18px;height:18px;border-color:#fff;border-style:solid;border-width:0}.ios-screen__qr-corner--tl[_ngcontent-%COMP%]{top:8px;left:8px;border-top-width:3px;border-left-width:3px;border-top-left-radius:4px}.ios-screen__qr-corner--tr[_ngcontent-%COMP%]{top:8px;right:8px;border-top-width:3px;border-right-width:3px;border-top-right-radius:4px}.ios-screen__qr-corner--bl[_ngcontent-%COMP%]{bottom:8px;left:8px;border-bottom-width:3px;border-left-width:3px;border-bottom-left-radius:4px}.ios-screen__qr-corner--br[_ngcontent-%COMP%]{bottom:8px;right:8px;border-bottom-width:3px;border-right-width:3px;border-bottom-right-radius:4px}.ios-screen__qr-icon[_ngcontent-%COMP%]{font-size:44px;color:#ffffff59}.ios-screen__input-field[_ngcontent-%COMP%]{margin-top:10px;display:flex;flex-direction:column;grid-gap:4px;gap:4px;padding:8px 12px;background:#FFFFFF;border-radius:8px;border:1px solid #EBECF0}.ios-screen__input-label[_ngcontent-%COMP%]{font-size:8px;font-weight:500;letter-spacing:.3px;text-transform:uppercase;color:#8e8e93}.ios-screen__input-value[_ngcontent-%COMP%]{font-family:ui-monospace,SFMono-Regular,Menlo,Monaco,monospace;font-size:11px;color:#111827;white-space:nowrap;overflow:hidden;text-overflow:ellipsis}.ios-screen__input-value.is-placeholder[_ngcontent-%COMP%]{color:#c7c7cc}.ios-screen__cta-wrapper[_ngcontent-%COMP%]{margin-top:auto;padding:10px 4px 0}.ios-screen__primary-btn[_ngcontent-%COMP%]{width:100%;background:#2666F0;color:#fff;border:0;border-radius:12px;padding:11px 14px;font-size:13px;font-weight:600;cursor:pointer}.ios-screen--android[_ngcontent-%COMP%]{--android-primary: #1A73E8;--android-primary-tint: rgba(26, 115, 232, .08);--android-text: #202124;--android-text-secondary: #5F6368;--android-border: #DADCE0;--android-surface: #FFFFFF;--android-surface-alt: #F5F6F7;font-family:"Roboto","Google Sans",-apple-system,sans-serif!important;background:var(--android-surface-alt)}.ios-screen--android[_ngcontent-%COMP%]   .ios-screen__title[_ngcontent-%COMP%]{text-align:left;font-size:17px;font-weight:500;color:var(--android-text);letter-spacing:0;padding:0 4px;margin:14px 0 6px}.ios-screen--android[_ngcontent-%COMP%]   .ios-screen__section-label[_ngcontent-%COMP%]{padding:0 14px;margin:14px 0 2px;color:var(--android-text-secondary);background:transparent}.ios-screen--android[_ngcontent-%COMP%]   .ios-screen__subtitle[_ngcontent-%COMP%]{text-align:left;color:var(--android-text-secondary);max-width:100%;padding:0 4px;font-size:12px;line-height:1.4}.ios-screen--android[_ngcontent-%COMP%]   .ios-screen__caption[_ngcontent-%COMP%]{text-align:left;color:var(--android-text-secondary);padding:0 4px;font-size:10px}.ios-screen--android[_ngcontent-%COMP%]   .ios-screen__list-row[_ngcontent-%COMP%], .ios-screen--android[_ngcontent-%COMP%]   .ios-screen__radio-row[_ngcontent-%COMP%]{border-radius:8px;border-color:var(--android-border)}.ios-screen--android[_ngcontent-%COMP%]   .ios-screen__list-row.is-highlighted[_ngcontent-%COMP%], .ios-screen--android[_ngcontent-%COMP%]   .ios-screen__radio-row.is-highlighted[_ngcontent-%COMP%]{border-color:var(--android-primary);background:var(--android-primary-tint);box-shadow:0 0 0 1px var(--android-primary) inset}.ios-screen--android[_ngcontent-%COMP%]   .ios-screen__radio-dot[_ngcontent-%COMP%]{border-color:#5f6368;width:16px;height:16px}.ios-screen--android[_ngcontent-%COMP%]   .ios-screen__radio-dot.is-selected[_ngcontent-%COMP%]{border-color:var(--android-primary)}.ios-screen--android[_ngcontent-%COMP%]   .ios-screen__radio-dot.is-selected[_ngcontent-%COMP%]:after{background:var(--android-primary);width:8px;height:8px;top:2px;left:2px}.ios-screen--android[_ngcontent-%COMP%]   .ios-screen__list-check[_ngcontent-%COMP%]{color:var(--android-primary)}.ios-screen--android[_ngcontent-%COMP%]   .ios-screen__primary-btn[_ngcontent-%COMP%]{background:var(--android-primary);border-radius:22px;text-transform:uppercase;letter-spacing:.6px;font-weight:500;font-size:12px;padding:11px 16px;box-shadow:0 1px 2px #3c40434d,0 1px 3px 1px #3c404326}.ios-screen--android[_ngcontent-%COMP%]   .ios-screen__toggle-switch.is-on[_ngcontent-%COMP%]{background:var(--android-primary)}.ios-screen--android[_ngcontent-%COMP%]   .ios-screen__app-icon[_ngcontent-%COMP%]{border-radius:8px}.android-topbar[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:12px;gap:12px;padding:8px 4px 10px;margin:0 -2px 2px}.android-topbar__back[_ngcontent-%COMP%]{font-size:16px;color:#202124;color:var(--android-text, #202124)}.android-topbar__title[_ngcontent-%COMP%]{flex:1 1 auto;font-size:14px;font-weight:500;color:#202124;color:var(--android-text, #202124);letter-spacing:.1px;text-align:center}.android-topbar__action[_ngcontent-%COMP%]{font-size:14px;color:#5f6368;color:var(--android-text-secondary, #5F6368)}.android-statusbar[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;padding:0 4px;margin-bottom:4px;font-size:10px;color:#202124;color:var(--android-text, #202124)}.android-statusbar__time[_ngcontent-%COMP%]{font-weight:500}.android-statusbar__icons[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:3px;gap:3px}.android-statusbar__icons[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:11px}.profile-row[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:8px 10px;margin:4px -2px 6px;background:#FFFFFF;background:var(--android-surface, #FFFFFF);border-radius:10px}.profile-row__avatar[_ngcontent-%COMP%]{flex:0 0 auto;width:26px;height:26px;border-radius:50%;background:linear-gradient(135deg,#4285F4,#34A853);color:#fff;font-size:11px;font-weight:600;display:flex;align-items:center;justify-content:center}.profile-row__content[_ngcontent-%COMP%]{flex:1 1 auto;display:flex;flex-direction:column;align-items:flex-start;grid-gap:3px;gap:3px;min-width:0;text-align:left}.profile-row__name[_ngcontent-%COMP%]{font-size:11px;font-weight:500;color:#202124;color:var(--android-text, #202124);text-align:left;align-self:flex-start}.profile-row__sub[_ngcontent-%COMP%]{display:block;width:55%;height:4px;border-radius:2px;background:#E8EAED;align-self:flex-start}.android-dialog[_ngcontent-%COMP%]{position:relative;margin:30px auto 0;padding:18px 20px 10px;background:#FFFFFF;background:var(--android-surface, #FFFFFF);border-radius:16px;box-shadow:0 8px 12px 1px #3c404326,0 3px 12px 2px #3c40431a;width:92%}.android-dialog[_ngcontent-%COMP%]:before{content:"";position:absolute;inset:-60px -20px -80px -20px;background:rgba(0,0,0,.28);z-index:-1;pointer-events:none}.android-dialog__title[_ngcontent-%COMP%]{margin:0 0 12px;font-size:15px;font-weight:500;color:#202124;color:var(--android-text, #202124);letter-spacing:.1px;line-height:1.35}.android-dialog__body[_ngcontent-%COMP%]{margin:0 0 14px;font-size:12px;color:#5f6368;color:var(--android-text-secondary, #5F6368);line-height:1.5}.android-dialog__actions[_ngcontent-%COMP%]{display:flex;justify-content:flex-end;grid-gap:4px;gap:4px}.android-dialog__btn[_ngcontent-%COMP%]{background:transparent;border:0;padding:7px 10px;font-size:10px;font-weight:500;text-transform:uppercase;letter-spacing:.4px;border-radius:4px;cursor:pointer;color:#1a73e8;color:var(--android-primary, #1A73E8);white-space:nowrap;flex:0 0 auto}.android-input[_ngcontent-%COMP%]{margin-top:14px;padding:0 4px}.android-input__label[_ngcontent-%COMP%]{display:block;margin-bottom:6px;font-size:10px;font-weight:500;color:#5f6368;color:var(--android-text-secondary, #5F6368);letter-spacing:.4px;text-transform:uppercase}.android-input__box[_ngcontent-%COMP%]{padding:12px 14px;background:#FFFFFF;background:var(--android-surface, #FFFFFF);border:1px solid #DADCE0;border:1px solid var(--android-border, #DADCE0);border-radius:6px;min-height:24px;transition:border-color .15s ease}.android-input__value[_ngcontent-%COMP%]{font-size:12px;color:#202124;color:var(--android-text, #202124)}.android-input__value.is-placeholder[_ngcontent-%COMP%]{color:#9aa0a6}.android-progress[_ngcontent-%COMP%]{margin:50px auto 0;display:flex;flex-direction:column;align-items:center;grid-gap:16px;gap:16px}.android-progress__spinner[_ngcontent-%COMP%]{width:38px;height:38px;border-radius:50%;border:3px solid #E8EAED;border-top-color:#1a73e8;border-top-color:var(--android-primary, #1A73E8);animation:android-spin .9s linear infinite}.android-progress__label[_ngcontent-%COMP%]{font-size:12px;color:#5f6368;color:var(--android-text-secondary, #5F6368)}@keyframes android-spin{to{transform:rotate(360deg)}}.settings-row[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:8px 10px;margin:4px -2px 0;background:#FFFFFF;background:var(--android-surface, #FFFFFF);border-radius:10px}.settings-row[_ngcontent-%COMP%] + .settings-row[_ngcontent-%COMP%]{margin-top:6px}.settings-row.is-highlighted[_ngcontent-%COMP%]{background:rgba(26,115,232,.06);box-shadow:0 0 0 1px #1a73e8 inset}.settings-row__icon[_ngcontent-%COMP%]{flex:0 0 auto;width:26px;height:26px;border-radius:999px;display:flex;align-items:center;justify-content:center}.settings-row__icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:13px;color:#fff}.settings-row__content[_ngcontent-%COMP%]{flex:1 1 auto;display:flex;flex-direction:column;align-items:flex-start;grid-gap:2px;gap:2px;min-width:0;text-align:left}.settings-row__label[_ngcontent-%COMP%]{font-size:11px;font-weight:500;color:#202124;text-align:left;align-self:flex-start}.settings-row__sublabel[_ngcontent-%COMP%]{font-size:8px;color:#5f6368;line-height:1.3;text-align:left;align-self:flex-start}.settings-row__toggle[_ngcontent-%COMP%]{flex:0 0 auto;position:relative;width:26px;height:14px;border-radius:999px;background:#DADCE0;transition:background .2s ease}.settings-row__toggle.is-on[_ngcontent-%COMP%]{background:#1A73E8}.settings-row__toggle-thumb[_ngcontent-%COMP%]{position:absolute;top:2px;left:2px;width:10px;height:10px;border-radius:50%;background:#FFFFFF;box-shadow:0 1px 2px #0003;transition:transform .2s ease}.settings-row__toggle.is-on[_ngcontent-%COMP%]   .settings-row__toggle-thumb[_ngcontent-%COMP%]{transform:translate(12px)}.sim-row[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:8px 10px;border-radius:10px;background:#FFFFFF;background:var(--android-surface, #FFFFFF);margin:4px -2px 0}.sim-row[_ngcontent-%COMP%] + .sim-row[_ngcontent-%COMP%]{margin-top:6px}.sim-row.is-highlighted[_ngcontent-%COMP%]{box-shadow:0 0 0 1px #1a73e8 inset;background:rgba(26,115,232,.06)}.sim-row__badge[_ngcontent-%COMP%]{flex:0 0 auto;width:18px;height:18px;border-radius:3px;display:flex;align-items:center;justify-content:center;background:#1A73E8;color:#fff;font-size:9px;font-weight:700}.sim-row__content[_ngcontent-%COMP%]{flex:1 1 auto;display:flex;flex-direction:column;align-items:flex-start;grid-gap:1px;gap:1px;min-width:0;text-align:left}.sim-row__label[_ngcontent-%COMP%]{font-size:11px;font-weight:500;color:#202124;text-align:left;align-self:flex-start}.sim-row__sub[_ngcontent-%COMP%]{font-size:8px;color:#5f6368;line-height:1.3;text-align:left;align-self:flex-start}.sim-row__toggle[_ngcontent-%COMP%]{flex:0 0 auto;position:relative;width:26px;height:14px;border-radius:999px;background:#DADCE0}.sim-row__toggle.is-on[_ngcontent-%COMP%]{background:#1A73E8}.sim-row__toggle-thumb[_ngcontent-%COMP%]{position:absolute;top:2px;left:2px;width:10px;height:10px;border-radius:50%;background:#FFFFFF;transition:transform .2s ease}.sim-row__toggle.is-on[_ngcontent-%COMP%]   .sim-row__toggle-thumb[_ngcontent-%COMP%]{transform:translate(12px)}.add-row[_ngcontent-%COMP%]{display:flex;align-items:flex-start;grid-gap:10px;gap:10px;padding:8px 10px;border-radius:10px;background:#FFFFFF;background:var(--android-surface, #FFFFFF);margin:4px -2px 0}.add-row[_ngcontent-%COMP%] + .add-row[_ngcontent-%COMP%]{margin-top:6px}.add-row.is-highlighted[_ngcontent-%COMP%]{background:rgba(26,115,232,.06);box-shadow:0 0 0 1px #1a73e8 inset}.add-row__icon[_ngcontent-%COMP%]{flex:0 0 auto;font-size:18px;margin-top:1px}.add-row__content[_ngcontent-%COMP%]{flex:1 1 auto;display:flex;flex-direction:column;align-items:flex-start;grid-gap:2px;gap:2px;min-width:0;text-align:left}.add-row__label[_ngcontent-%COMP%]{font-size:11px;font-weight:500;color:#202124;text-align:left;align-self:flex-start}.add-row__desc[_ngcontent-%COMP%]{font-size:8px;color:#5f6368;line-height:1.3;text-align:left;align-self:flex-start}.android-dialog__icon[_ngcontent-%COMP%]{display:flex;width:40px;height:40px;border-radius:8px;margin:0 auto 10px;align-items:center;justify-content:center}.android-dialog__icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:22px;color:#fff}.install-step__caption[_ngcontent-%COMP%]{margin-top:6px}.install-step__label[_ngcontent-%COMP%]{font-size:12px;font-weight:700;letter-spacing:.08em;text-transform:uppercase;color:#7a8499;margin-bottom:10px}.install-step__text[_ngcontent-%COMP%]{margin:0 0 10px;font-size:13px;line-height:1.4;color:#3a4457;padding-bottom:25px}.install-steps-slides[_ngcontent-%COMP%]   .swiper-pagination-bullet[_ngcontent-%COMP%]{background:#C7CFEE;opacity:1}.install-steps-slides[_ngcontent-%COMP%]   .swiper-pagination-bullet-active[_ngcontent-%COMP%]{background:#6466E9}',
            ],
            changeDetection: 0,
          })),
          t
        );
      })();
      var At = n(43727);
      const Ot = [{ path: "", component: vt }];
      let kt = (() => {
          class t {}
          return (
            (t.ɵfac = function (e) {
              return new (e || t)();
            }),
            (t.ɵmod = _.oAB({ type: t })),
            (t.ɵinj = _.cJS({ imports: [[s.Bz.forChild(Ot), At.G], s.Bz] })),
            t
          );
        })(),
        Pt = (() => {
          class t {}
          return (
            (t.ɵfac = function (e) {
              return new (e || t)();
            }),
            (t.ɵmod = _.oAB({ type: t })),
            (t.ɵinj = _.cJS({ imports: [[i.ez]] })),
            t
          );
        })(),
        Ft = (() => {
          class t {}
          return (
            (t.ɵfac = function (e) {
              return new (e || t)();
            }),
            (t.ɵmod = _.oAB({ type: t })),
            (t.ɵinj = _.cJS({
              imports: [[i.ez, o.u5, a.aw, r.Pc, kt, At.G, Pt]],
            })),
            t
          );
        })();
    },
    61637: function (t, e, n) {
      n.d(e, {
        R: function () {
          return s;
        },
      });
      var i = n(91841),
        o = n(88002),
        a = n(50970),
        r = n(88720);
      let s = (() => {
        class t {
          constructor(t) {
            this.http = t;
          }
          getESimOffers(t) {
            let e = new i.LE();
            const n = (t, n) => {
              null != n &&
                "" !== n &&
                "null" !== n &&
                (e = e.set(t, String(n)));
            };
            return (
              n("country", t.country),
              n("region", t.region),
              this.http.get(`${a.y.BASE_HOST}/esim/offers`, { params: e })
            );
          }
          getEsimHistory(t) {
            var e, n;
            let r = new i.LE();
            const s = (t, e) => {
              null != e &&
                "" !== e &&
                "null" !== e &&
                (r = r.set(t, String(e)));
            };
            return (
              s("limit", null !== (e = t.limit) && void 0 !== e ? e : 10),
              s("offset", null !== (n = t.offset) && void 0 !== n ? n : 0),
              s("status", t.status),
              s("eSimId", t.eSimId),
              this.http
                .get(`${a.y.BASE_HOST}/esim/history`, { params: r })
                .pipe(
                  (0, o.U)((t) =>
                    Object.assign(Object.assign({}, t || {}), {
                      data: Array.isArray(null == t ? void 0 : t.data)
                        ? null == t
                          ? void 0
                          : t.data
                        : [],
                    }),
                  ),
                )
            );
          }
          getInstallDetails(t) {
            let e = new i.LE();
            return (
              t && (e = e.set("transactionId", t)),
              this.http.get(`${a.y.BASE_HOST}/esim/install/details`, {
                params: e,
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
          (t.ɵfac = function (e) {
            return new (e || t)(r.LFG(i.eN));
          }),
          (t.ɵprov = r.Yz7({ token: t, factory: t.ɵfac, providedIn: "root" })),
          t
        );
      })();
    },
  },
]);
