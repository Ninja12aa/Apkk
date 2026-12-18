"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [4163],
  {
    66781: function (t, e, n) {
      n.d(e, {
        p: function () {
          return r;
        },
      });
      var i = n(40825),
        o = n(88720),
        s = n(39075);
      let r = (() => {
        class t {
          constructor(t) {
            ((this.sanitizer = t), (this.cardsList = i));
          }
          transform(t) {
            if (!t) return "";
            const e = t.toUpperCase();
            if ("APPLE_PAY" === e) return "assets/imgs/apple-pay.svg";
            if ("GOOGLE_PAY" === e) return "assets/imgs/google-pay2.svg";
            if ("PAYPAL" === e) return "assets/imgs/paypal-logo.svg";
            const n = [
              "AMEX",
              "AMERICAN EXPRESS",
              "AMERICANEXPRESS",
              "AMERICAN-EXPRESS",
              "AMERICAN_EXPRESS",
            ].includes(e)
              ? "AMEX"
              : e;
            return this.sanitizer.bypassSecurityTrustResourceUrl(
              this.cardsList[n],
            );
          }
        }
        return (
          (t.ɵfac = function (e) {
            return new (e || t)(o.Y36(s.H7, 16));
          }),
          (t.ɵpipe = o.Yjl({ name: "cardIcon", type: t, pure: !0 })),
          t
        );
      })();
    },
    94163: function (t, e, n) {
      (n.r(e),
        n.d(e, {
          TopupContactPageModule: function () {
            return Tt;
          },
        }));
      var i = n(38583),
        o = n(3679),
        s = n(94490),
        r = n(34481),
        a = n(97582),
        c = n(85650),
        l = n(50970),
        p = n(65656),
        u = n(78749),
        h = n(79765),
        d = n(46782),
        g = n(15257),
        _ = n(88720),
        m = n(5469),
        y = n(47293),
        v = n(88270),
        b = n(71276),
        C = n(48129),
        f = n(68132),
        T = n(67208),
        A = n(14005),
        Z = n(99656),
        x = n(69930),
        S = n(66781);
      function w(t, e) {
        if (1 & t) {
          const t = _.EpF();
          (_.TgZ(0, "ion-button", 22),
            _.NdJ("click", function () {
              return (_.CHM(t), _.oxw().refreshHistoryView());
            }),
            _.TgZ(1, "div"),
            _._UZ(2, "ion-icon", 23),
            _.qZA(),
            _.qZA());
        }
      }
      function L(t, e) {
        if ((1 & t && (_.TgZ(0, "ion-badge", 26), _._uU(1), _.qZA()), 2 & t)) {
          const t = _.oxw(2);
          (_.xp6(1), _.hij(" ", t.topups.length, " "));
        }
      }
      function E(t, e) {
        if (1 & t) {
          const t = _.EpF();
          (_.TgZ(0, "ion-button", 22),
            _.NdJ("click", function () {
              return (_.CHM(t), _.oxw().goToSummary());
            }),
            _.TgZ(1, "div"),
            _._UZ(2, "ion-icon", 24),
            _.YNc(3, L, 2, 1, "ion-badge", 25),
            _.qZA(),
            _.qZA());
        }
        if (2 & t) {
          const t = _.oxw();
          (_.xp6(2),
            _.Q6J(
              "src",
              t.topups.length
                ? "assets/imgs/cart_added.svg"
                : "assets/imgs/cart.svg",
            ),
            _.xp6(1),
            _.Q6J("ngIf", t.topups.length));
        }
      }
      function O(t, e) {
        if ((1 & t && (_.TgZ(0, "ion-badge", 26), _._uU(1), _.qZA()), 2 & t)) {
          const t = _.oxw(2);
          (_.xp6(1), _.hij(" ", t.topups.length, " "));
        }
      }
      function P(t, e) {
        if (1 & t) {
          const t = _.EpF();
          (_.TgZ(0, "ion-button", 22),
            _.NdJ("click", function () {
              _.CHM(t);
              const e = _.oxw();
              return e.topups.length ? e.goToSummary() : null;
            }),
            _.TgZ(1, "div"),
            _._UZ(2, "ion-icon", 24),
            _.YNc(3, O, 2, 1, "ion-badge", 25),
            _.qZA(),
            _.qZA());
        }
        if (2 & t) {
          const t = _.oxw();
          (_.xp6(2),
            _.Q6J(
              "src",
              t.topups.length
                ? "assets/imgs/cart_added.svg"
                : "assets/imgs/cart.svg",
            ),
            _.xp6(1),
            _.Q6J("ngIf", t.topups.length));
        }
      }
      function M(t, e) {
        if (1 & t) {
          const t = _.EpF();
          (_.TgZ(0, "app-recent-contacts-slider", 36),
            _.NdJ("contactTap", function (e) {
              return (_.CHM(t), _.oxw(2).onRecentContactTap(e));
            })("clearTap", function () {
              return (_.CHM(t), _.oxw(2).onClearRecentTap());
            }),
            _.qZA());
        }
        if (2 & t) {
          const t = _.oxw(2);
          _.Q6J("contacts", t.recentContacts)("loading", t.recentLoading)(
            "skeletonCount",
            t.recentSkeletonCount,
          )(
            "loadingContact",
            t.contactLoadingFromRecents ? t.contactLoading : null,
          )("showClear", !0);
        }
      }
      function F(t, e) {
        (1 & t &&
          (_.TgZ(0, "ion-item", 37),
          _.TgZ(1, "ion-avatar", 38),
          _._UZ(2, "ion-skeleton-text", 39),
          _.qZA(),
          _.TgZ(3, "ion-label"),
          _._UZ(4, "ion-skeleton-text", 40),
          _._UZ(5, "ion-skeleton-text", 41),
          _.qZA(),
          _.TgZ(6, "ion-note", 5),
          _._UZ(7, "ion-skeleton-text", 42),
          _.qZA(),
          _.qZA()),
          2 & t &&
            (_.xp6(2),
            _.Q6J("animated", !0),
            _.xp6(2),
            _.Q6J("animated", !0),
            _.xp6(1),
            _.Q6J("animated", !0),
            _.xp6(2),
            _.Q6J("animated", !0)));
      }
      function I(t, e) {
        if ((1 & t && (_.TgZ(0, "p"), _._uU(1), _.qZA()), 2 & t)) {
          const t = _.oxw().$implicit;
          (_.xp6(1), _.Oqu("+" + t.phone_number));
        }
      }
      function k(t, e) {
        if ((1 & t && (_.TgZ(0, "p", 59), _._uU(1), _.qZA()), 2 & t)) {
          const t = _.oxw().$implicit;
          (_.xp6(1), _.hij(" ", t.phone_number, " "));
        }
      }
      function N(t, e) {
        1 & t && _._UZ(0, "ion-icon", 60);
      }
      function U(t, e) {
        1 & t && _._UZ(0, "ion-icon", 61);
      }
      const q = function (t) {
          return { isNew: t };
        },
        J = function (t, e) {
          return { disabled: t, isOnCart: e };
        },
        R = function (t) {
          return { disabled: t };
        };
      function H(t, e) {
        if (1 & t) {
          const t = _.EpF();
          (_.TgZ(0, "ion-item-sliding", 43),
            _.NdJ("ionDrag", function (e) {
              return (_.CHM(t), _.oxw(2).onDragStart(e));
            }),
            _.TgZ(1, "ion-item", 44),
            _.TgZ(2, "ion-avatar", 45),
            _.TgZ(3, "span", 46),
            _._uU(4),
            _.ALo(5, "flagEmoji"),
            _.qZA(),
            _.qZA(),
            _.TgZ(6, "ion-label"),
            _.TgZ(7, "h2"),
            _._uU(8),
            _.ALo(9, "titleCase"),
            _.qZA(),
            _.YNc(10, I, 2, 1, "p", 47),
            _.YNc(11, k, 2, 1, "p", 48),
            _.qZA(),
            _.TgZ(12, "ion-note", 49),
            _.TgZ(13, "div"),
            _.TgZ(14, "ion-button", 50),
            _.NdJ("click", function () {
              const e = _.CHM(t).$implicit,
                n = _.oxw(2);
              return e.isOnCart || n.contactLoading
                ? n.contactLoading
                  ? null
                  : n.goToSummary()
                : n.selectContact(e);
            }),
            _.YNc(15, N, 1, 0, "ion-icon", 51),
            _.YNc(16, U, 1, 0, "ion-icon", 52),
            _.qZA(),
            _.TgZ(17, "ion-button", 53),
            _._UZ(18, "ion-icon", 54),
            _.qZA(),
            _.qZA(),
            _.qZA(),
            _.qZA(),
            _.TgZ(19, "ion-item-options"),
            _.TgZ(20, "ion-item-option", 55),
            _.TgZ(21, "ion-note", 49),
            _.TgZ(22, "div", 56),
            _.TgZ(23, "ion-button", 57),
            _.NdJ("pointerup", function () {
              const e = _.CHM(t).$implicit,
                n = _.oxw(2);
              return n.contactLoading ? null : n.removeContact(e);
            }),
            _._UZ(24, "ion-icon", 58),
            _.qZA(),
            _.qZA(),
            _.qZA(),
            _.qZA(),
            _.qZA(),
            _.qZA());
        }
        if (2 & t) {
          const t = e.$implicit,
            n = _.oxw(2);
          (_.xp6(1),
            _.Q6J("ngClass", _.VKq(18, q, null == t ? null : t.isNew)),
            _.xp6(3),
            _.Oqu(_.lcZ(5, 14, null == t ? null : t.country_code)),
            _.xp6(4),
            _.Oqu(_.lcZ(9, 16, t.name)),
            _.xp6(2),
            _.Q6J("ngIf", t.phone_code),
            _.xp6(1),
            _.Q6J("ngIf", !t.phone_code),
            _.xp6(3),
            _.Q6J(
              "ngClass",
              _.WLB(20, J, t.isOnCart || n.contactLoading, t.isOnCart),
            )(
              "hidden",
              n.contactLoading &&
                n.contactLoading.phone_number == t.phone_number,
            )("disabled", n.contactLoading),
            _.xp6(1),
            _.Q6J("ngIf", t.isOnCart),
            _.xp6(1),
            _.Q6J("ngIf", !t.isOnCart),
            _.xp6(1),
            _.Q6J(
              "hidden",
              null == n.contactLoading ||
                n.contactLoading.phone_number != t.phone_number,
            )("disabled", n.contactLoading),
            _.xp6(6),
            _.Q6J("ngClass", _.VKq(23, R, n.contactLoading))(
              "disabled",
              n.contactLoading,
            ));
        }
      }
      function Q(t, e) {
        if (1 & t) {
          const t = _.EpF();
          (_.TgZ(0, "ion-infinite-scroll", 62),
            _.NdJ("ionInfinite", function (e) {
              return (_.CHM(t), _.oxw(2).loadMoreContacts(e));
            }),
            _._UZ(1, "ion-infinite-scroll-content", 63),
            _.qZA());
        }
        if (2 & t) {
          const t = _.oxw(2);
          _.Q6J("currentLen", t.contacts.length)(
            "totalLen",
            t.contactsFilteredTotal,
          );
        }
      }
      const Y = function () {
        return [1, 2, 3, 4, 5, 6];
      };
      function G(t, e) {
        if (
          (1 & t &&
            (_.ynx(0),
            _.YNc(1, M, 1, 5, "app-recent-contacts-slider", 27),
            _.TgZ(2, "div", 28),
            _._UZ(3, "div", 29),
            _.TgZ(4, "span", 30),
            _._uU(5),
            _.ALo(6, "translate"),
            _.qZA(),
            _.qZA(),
            _.TgZ(7, "ion-list", 31),
            _.YNc(8, F, 8, 4, "ion-item", 32),
            _.qZA(),
            _.TgZ(9, "ion-list", 33),
            _.YNc(10, H, 25, 25, "ion-item-sliding", 34),
            _.qZA(),
            _.YNc(11, Q, 2, 2, "ion-infinite-scroll", 35),
            _.BQk()),
          2 & t)
        ) {
          const t = _.oxw();
          (_.xp6(1),
            _.Q6J(
              "ngIf",
              !t.searchString && (t.recentLoading || t.recentContacts.length),
            ),
            _.xp6(1),
            _.Q6J("hidden", !t.contactsFull.length || t.contacts.length),
            _.xp6(3),
            _.hij(" ", _.lcZ(6, 8, "cell_topup_page.no_contacts_found"), " "),
            _.xp6(2),
            _.Q6J("hidden", t.contactsFull.length),
            _.xp6(1),
            _.Q6J("ngForOf", _.DdM(10, Y)),
            _.xp6(2),
            _.Q6J("ngForOf", t.contacts)("ngForTrackBy", t.trackByFn),
            _.xp6(1),
            _.Q6J("ngIf", t.currentTopupType.type != t.topupTypes.NAUTA.type));
        }
      }
      function D(t, e) {
        (1 & t &&
          (_.TgZ(0, "div", 70),
          _.TgZ(1, "div", 71),
          _.TgZ(2, "div", 72),
          _._UZ(3, "ion-skeleton-text", 39),
          _.qZA(),
          _.TgZ(4, "div", 73),
          _.TgZ(5, "div", 74),
          _._UZ(6, "ion-skeleton-text", 75),
          _._UZ(7, "ion-skeleton-text", 76),
          _.qZA(),
          _._UZ(8, "ion-skeleton-text", 77),
          _.qZA(),
          _.qZA(),
          _.TgZ(9, "div", 78),
          _._UZ(10, "ion-skeleton-text", 79),
          _._UZ(11, "ion-skeleton-text", 80),
          _._UZ(12, "ion-skeleton-text", 81),
          _.qZA(),
          _.qZA()),
          2 & t &&
            (_.xp6(3),
            _.Q6J("animated", !0),
            _.xp6(3),
            _.Q6J("animated", !0),
            _.xp6(1),
            _.Q6J("animated", !0),
            _.xp6(1),
            _.Q6J("animated", !0),
            _.xp6(2),
            _.Q6J("animated", !0),
            _.xp6(1),
            _.Q6J("animated", !0),
            _.xp6(1),
            _.Q6J("animated", !0)));
      }
      const $ = function () {
        return [0, 1, 2];
      };
      function V(t, e) {
        (1 & t && (_.TgZ(0, "div", 68), _.YNc(1, D, 13, 7, "div", 69), _.qZA()),
          2 & t && (_.xp6(1), _.Q6J("ngForOf", _.DdM(1, $))));
      }
      function B(t, e) {
        (1 & t &&
          (_.TgZ(0, "div", 82),
          _._UZ(1, "div", 83),
          _.TgZ(2, "span", 30),
          _._uU(3),
          _.ALo(4, "translate"),
          _.qZA(),
          _.qZA()),
          2 & t &&
            (_.xp6(3),
            _.hij(
              " ",
              _.lcZ(4, 1, "cell_topup_history_page.dont_have_recharge_history"),
              " ",
            )));
      }
      function j(t, e) {
        if (
          (1 & t && (_.TgZ(0, "span", 97), _._uU(1), _.ALo(2, "date"), _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit;
          (_.xp6(1),
            _.hij(" ", _.xi3(2, 1, t.created_at, "MMM d, h:mm a"), " "));
        }
      }
      function X(t, e) {
        if (
          (1 & t && (_.TgZ(0, "span", 97), _._uU(1), _.ALo(2, "date"), _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit;
          (_.xp6(1),
            _.hij(" ", _.xi3(2, 1, t.created_at, "MMM d, yyyy, h:mm a"), " "));
        }
      }
      function z(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "span", 98), _._uU(1), _.ALo(2, "translate"), _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit;
          (_.xp6(1),
            _.AsE(
              " ",
              t.products.length,
              " ",
              _.lcZ(
                2,
                2,
                1 === t.products.length
                  ? "cell_topup_history_page.recharge_count_one"
                  : "cell_topup_history_page.recharge_count_many",
              ),
              " ",
            ));
        }
      }
      function K(t, e) {
        if ((1 & t && (_.TgZ(0, "span", 99), _._uU(1), _.qZA()), 2 & t)) {
          const t = _.oxw().$implicit;
          (_.xp6(1),
            _.lnq(
              " ",
              t.currency_symbol,
              "",
              t.totalPay,
              " ",
              t.currency,
              " ",
            ));
        }
      }
      function W(t, e) {
        if ((1 & t && (_.TgZ(0, "span", 100), _._uU(1), _.qZA()), 2 & t)) {
          const t = _.oxw().$implicit;
          (_.xp6(1), _.hij(" ", t.card_brand.toUpperCase(), " "));
        }
      }
      function tt(t, e) {
        if ((1 & t && (_.TgZ(0, "span", 101), _._uU(1), _.qZA()), 2 & t)) {
          const t = _.oxw().$implicit;
          (_.xp6(1), _.hij("\xb7 ", t.card_last4, ""));
        }
      }
      function et(t, e) {
        if (1 & t) {
          const t = _.EpF();
          (_.TgZ(0, "ion-button", 102),
            _.NdJ("click", function () {
              _.CHM(t);
              const e = _.oxw().$implicit;
              return _.oxw(2).openHistoryActions(e);
            }),
            _.ALo(1, "translate"),
            _._UZ(2, "ion-icon", 103),
            _.qZA());
        }
        2 & t &&
          _.uIk(
            "aria-label",
            _.lcZ(1, 1, "cell_topup_history_page.more_options"),
          );
      }
      function nt(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "p", 130),
            _._UZ(1, "ion-icon", 61),
            _._UZ(2, "span", 115),
            _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit;
          (_.xp6(2), _.Q6J("innerHTML", t.display_receive, _.oJD));
        }
      }
      function it(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "p", 131),
            _._UZ(1, "ion-icon", 132),
            _._UZ(2, "span", 115),
            _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit;
          (_.xp6(2), _.Q6J("innerHTML", t.display_bonus, _.oJD));
        }
      }
      function ot(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "p", 131),
            _._UZ(1, "ion-icon", 132),
            _.TgZ(2, "span"),
            _._uU(3),
            _.ALo(4, "translate"),
            _._UZ(5, "span", 115),
            _.qZA(),
            _.qZA()),
          2 & t)
        ) {
          const t = _.oxw().$implicit;
          (_.xp6(3),
            _.hij("", _.lcZ(4, 2, "cell_topup_history_page.bonus"), " "),
            _.xp6(2),
            _.Q6J("innerHTML", t.bonus_description, _.oJD));
        }
      }
      function st(t, e) {
        if (1 & t) {
          const t = _.EpF();
          (_.TgZ(0, "a", 133),
            _.NdJ("click", function () {
              _.CHM(t);
              const e = _.oxw().$implicit;
              return _.oxw(3).copyPin(e.topupPin);
            }),
            _._UZ(1, "ion-icon", 116),
            _._uU(2),
            _.ALo(3, "translate"),
            _.qZA());
        }
        2 & t &&
          (_.xp6(2),
          _.hij(" ", _.lcZ(3, 1, "cell_topup_history_page.copy_pin"), " "));
      }
      function rt(t, e) {
        1 & t && _._UZ(0, "ion-spinner", 137);
      }
      function at(t, e) {
        1 & t && _._UZ(0, "ion-icon", 138);
      }
      function ct(t, e) {
        if (1 & t) {
          const t = _.EpF();
          (_.TgZ(0, "ion-button", 134),
            _.NdJ("click", function () {
              _.CHM(t);
              const e = _.oxw().$implicit;
              return _.oxw(3).rechargeAgain(e);
            }),
            _.YNc(1, rt, 1, 0, "ion-spinner", 135),
            _.YNc(2, at, 1, 0, "ion-icon", 136),
            _._uU(3),
            _.ALo(4, "translate"),
            _.qZA());
        }
        if (2 & t) {
          const t = _.oxw().$implicit,
            e = _.oxw(3);
          (_.Q6J("disabled", !!e.contactLoading),
            _.xp6(1),
            _.Q6J(
              "ngIf",
              (null == e.contactLoading
                ? null
                : e.contactLoading.phone_number) === t.phone_number,
            ),
            _.xp6(1),
            _.Q6J(
              "ngIf",
              (null == e.contactLoading
                ? null
                : e.contactLoading.phone_number) !== t.phone_number,
            ),
            _.xp6(1),
            _.hij(
              " ",
              _.lcZ(4, 4, "cell_topup_history_page.recharge_again"),
              " ",
            ));
        }
      }
      function lt(t, e) {
        if (1 & t) {
          const t = _.EpF();
          (_.TgZ(0, "ion-button", 139),
            _.NdJ("click", function () {
              _.CHM(t);
              const e = _.oxw(4);
              return e.contactLoading ? null : e.goToSummary();
            }),
            _._UZ(1, "ion-icon", 140),
            _._uU(2),
            _.ALo(3, "translate"),
            _.qZA());
        }
        if (2 & t) {
          const t = _.oxw(4);
          (_.Q6J("disabled", !!t.contactLoading),
            _.xp6(2),
            _.hij(" ", _.lcZ(3, 2, "cell_topup_page.added"), " "));
        }
      }
      function pt(t, e) {
        1 & t && _._UZ(0, "div", 141);
      }
      function ut(t, e) {
        if (1 & t) {
          const t = _.EpF();
          (_.TgZ(0, "div", 104),
            _.TgZ(1, "header", 105),
            _.TgZ(2, "div", 106),
            _.TgZ(3, "span", 46),
            _._uU(4),
            _.ALo(5, "flagEmoji"),
            _.qZA(),
            _.qZA(),
            _.TgZ(6, "div", 107),
            _.TgZ(7, "div", 108),
            _._UZ(8, "h3", 109),
            _.TgZ(9, "div", 110),
            _.TgZ(10, "div", 111),
            _.TgZ(11, "span", 112),
            _._uU(12),
            _.qZA(),
            _.TgZ(13, "span", 113),
            _._uU(14),
            _.qZA(),
            _.qZA(),
            _.qZA(),
            _.qZA(),
            _.TgZ(15, "p", 114),
            _.NdJ("click", function () {
              const e = _.CHM(t).$implicit;
              return _.oxw(3).copyPhone(e);
            }),
            _._UZ(16, "span", 115),
            _._UZ(17, "ion-icon", 116),
            _.qZA(),
            _.qZA(),
            _.qZA(),
            _.TgZ(18, "div", 117),
            _.TgZ(19, "p", 118),
            _._UZ(20, "ion-icon", 119),
            _._UZ(21, "span", 115),
            _.qZA(),
            _.YNc(22, nt, 3, 1, "p", 120),
            _.YNc(23, it, 3, 1, "p", 121),
            _.YNc(24, ot, 6, 4, "p", 121),
            _.YNc(25, st, 4, 3, "a", 122),
            _.TgZ(26, "div", 123),
            _.TgZ(27, "div", 124),
            _.TgZ(28, "ion-badge", 125),
            _.NdJ("click", function () {
              const e = _.CHM(t).$implicit,
                n = _.oxw().$implicit;
              return _.oxw(2).presentStatusHelp(e.status, n, e);
            }),
            _._UZ(29, "ion-icon", 126),
            _._uU(30),
            _.qZA(),
            _.qZA(),
            _.YNc(31, ct, 5, 6, "ion-button", 127),
            _.YNc(32, lt, 4, 4, "ion-button", 128),
            _.qZA(),
            _.qZA(),
            _.YNc(33, pt, 1, 0, "div", 129),
            _.qZA());
        }
        if (2 & t) {
          const t = e.$implicit,
            n = e.last,
            i = _.oxw().$implicit,
            o = _.oxw(2);
          (_.xp6(4),
            _.Oqu(_.lcZ(5, 16, null == t ? null : t.country_code)),
            _.xp6(4),
            _.Q6J("innerHTML", t.contact_name, _.oJD),
            _.xp6(4),
            _.AsE("", i.currency_symbol, "", t.price, ""),
            _.xp6(2),
            _.Oqu(i.currency),
            _.xp6(2),
            _.Q6J(
              "innerHTML",
              (t.phone_code ? "+" : "") + t.phone_number,
              _.oJD,
            ),
            _.xp6(5),
            _.Q6J("innerHTML", t.carrier_name, _.oJD),
            _.xp6(1),
            _.Q6J("ngIf", t.display_receive),
            _.xp6(1),
            _.Q6J("ngIf", t.display_receive && t.display_bonus),
            _.xp6(1),
            _.Q6J(
              "ngIf",
              !t.display_receive && !t.display_bonus && t.bonus_description,
            ),
            _.xp6(1),
            _.Q6J("ngIf", t.isTopupPin && t.topupPin),
            _.xp6(3),
            _.s9C("color", o.getStatusColorFromStatus(t.status)),
            _.xp6(2),
            _.hij(" ", o.getStatusTextFromStatus(t), " "),
            _.xp6(1),
            _.Q6J("ngIf", o.canRechargeAgain(t) && !o.isProductInCart(t)),
            _.xp6(1),
            _.Q6J("ngIf", o.canRechargeAgain(t) && o.isProductInCart(t)),
            _.xp6(1),
            _.Q6J("ngIf", !n));
        }
      }
      function ht(t, e) {
        if (
          (1 & t &&
            (_.TgZ(0, "article", 84),
            _.TgZ(1, "header", 85),
            _.TgZ(2, "div", 86),
            _.YNc(3, j, 3, 4, "span", 87),
            _.ALo(4, "date"),
            _.YNc(5, X, 3, 4, "span", 87),
            _.ALo(6, "date"),
            _.YNc(7, z, 3, 4, "span", 88),
            _.qZA(),
            _.TgZ(8, "div", 89),
            _.YNc(9, K, 2, 3, "span", 90),
            _.TgZ(10, "div", 91),
            _._UZ(11, "img", 92),
            _.ALo(12, "cardIcon"),
            _.YNc(13, W, 2, 1, "span", 93),
            _.YNc(14, tt, 2, 1, "span", 94),
            _.qZA(),
            _.qZA(),
            _.YNc(15, et, 3, 3, "ion-button", 95),
            _.qZA(),
            _.YNc(16, ut, 34, 18, "div", 96),
            _.qZA()),
          2 & t)
        ) {
          const t = e.$implicit,
            n = _.oxw(2);
          (_.xp6(3),
            _.Q6J("ngIf", _.xi3(4, 10, t.created_at, "yyyy") == n.currentYear),
            _.xp6(2),
            _.Q6J("ngIf", _.xi3(6, 13, t.created_at, "yyyy") != n.currentYear),
            _.xp6(2),
            _.Q6J("ngIf", null == t.products ? null : t.products.length),
            _.xp6(2),
            _.Q6J("ngIf", t.totalPay),
            _.xp6(2),
            _.Q6J("src", _.lcZ(12, 16, t.card_brand), _.LSH),
            _.xp6(2),
            _.Q6J(
              "ngIf",
              "VISA" !=
                (null == t.card_brand ? null : t.card_brand.toUpperCase()) &&
                "MASTERCARD" !=
                  (null == t.card_brand ? null : t.card_brand.toUpperCase()) &&
                "DISCOVER" !=
                  (null == t.card_brand ? null : t.card_brand.toUpperCase()) &&
                "DINERSCLUB" !=
                  (null == t.card_brand ? null : t.card_brand.toUpperCase()) &&
                "UNIONPAY" !=
                  (null == t.card_brand ? null : t.card_brand.toUpperCase()) &&
                "JCB" !=
                  (null == t.card_brand ? null : t.card_brand.toUpperCase()) &&
                "AMERICAN EXPRESS" !=
                  (null == t.card_brand ? null : t.card_brand.toUpperCase()) &&
                "AMERICAN-EXPRESS" !=
                  (null == t.card_brand ? null : t.card_brand.toUpperCase()) &&
                "AMERICAN_EXPRESS" !=
                  (null == t.card_brand ? null : t.card_brand.toUpperCase()) &&
                "AMEX" !=
                  (null == t.card_brand ? null : t.card_brand.toUpperCase()) &&
                "APPLE_PAY" !=
                  (null == t.card_brand ? null : t.card_brand.toUpperCase()) &&
                "GOOGLE_PAY" !=
                  (null == t.card_brand ? null : t.card_brand.toUpperCase()) &&
                "PAYPAL" !=
                  (null == t.card_brand ? null : t.card_brand.toUpperCase()),
            ),
            _.xp6(1),
            _.Q6J(
              "ngIf",
              t.card_last4 &&
                "APPLE_PAY" !=
                  (null == t.card_brand ? null : t.card_brand.toUpperCase()) &&
                "GOOGLE_PAY" !=
                  (null == t.card_brand ? null : t.card_brand.toUpperCase()) &&
                "PAYPAL" !=
                  (null == t.card_brand ? null : t.card_brand.toUpperCase()),
            ),
            _.xp6(1),
            _.Q6J("ngIf", n.canHideHistory(t)),
            _.xp6(1),
            _.Q6J("ngForOf", t.products)("ngForTrackBy", n.trackByHistoryFn));
        }
      }
      function dt(t, e) {
        if (1 & t) {
          const t = _.EpF();
          (_.TgZ(0, "ion-infinite-scroll", 62),
            _.NdJ("ionInfinite", function (e) {
              return (_.CHM(t), _.oxw(2).loadMoreRechargeHistory(e));
            }),
            _._UZ(1, "ion-infinite-scroll-content", 63),
            _.qZA());
        }
        if (2 & t) {
          const t = _.oxw(2);
          _.Q6J("currentLen", t.history.length)("totalLen", t.historyTotal);
        }
      }
      function gt(t, e) {
        if (
          (1 & t &&
            (_.ynx(0),
            _.YNc(1, V, 2, 2, "div", 64),
            _.YNc(2, B, 5, 3, "div", 65),
            _.TgZ(3, "div", 66),
            _.YNc(4, ht, 17, 18, "article", 67),
            _.qZA(),
            _.YNc(5, dt, 2, 2, "ion-infinite-scroll", 35),
            _.BQk()),
          2 & t)
        ) {
          const t = _.oxw();
          (_.xp6(1),
            _.Q6J(
              "ngIf",
              t.isLoadingHistory && t.history && 0 === t.history.length,
            ),
            _.xp6(1),
            _.Q6J(
              "ngIf",
              !t.isLoadingHistory && t.history && 0 === t.history.length,
            ),
            _.xp6(2),
            _.Q6J("ngForOf", t.history)("ngForTrackBy", t.trackByHistoryFn),
            _.xp6(1),
            _.Q6J(
              "ngIf",
              t.currentView === t.views.history.view && t.history.length > 0,
            ));
        }
      }
      const _t = function (t) {
          return { "header-bg": t };
        },
        mt = [
          {
            path: "",
            component: (() => {
              class t {
                constructor(t, e, n, i, o, s, r, c, l, p, u, g) {
                  ((this.route = t),
                    (this.navCtrl = e),
                    (this.platform = n),
                    (this.modalCtrl = i),
                    (this._translate = o),
                    (this._contactService = s),
                    (this._utilsService = r),
                    (this._topupService = c),
                    (this._analyticsService = l),
                    (this.alertCtrl = p),
                    (this.actionSheetCtrl = u),
                    (this._orderService = g),
                    (this.scrollHeader = !1),
                    (this.topupTypes = {
                      MOBILE: { type: "MOBILE" },
                      NAUTA: { type: "NAUTA" },
                      TOPUP: { type: "TOPUP" },
                      BUNDLE: { type: "BUNDLE" },
                    }),
                    (this.currentTopupType = this.topupTypes.MOBILE),
                    (this.views = {
                      contacts: { view: "contacts" },
                      history: { view: "history" },
                    }),
                    (this.currentView = this.views.contacts.view),
                    (this.contacts = []),
                    (this.contactsFull = []),
                    (this.contactsFiltered = []),
                    (this.contactsFilteredTotal = 0),
                    (this.PAGE_SIZE = 10),
                    (this.contactLoading = null),
                    (this.contactLoadingFromRecents = !1),
                    (this.contactSelected = null),
                    (this.providerSelected = null),
                    (this.faceValueSelected = null),
                    (this.providerList = []),
                    (this.providerTopupList = []),
                    (this.providerBundlesList = []),
                    (this.searchString = ""),
                    (this.topups = []),
                    (this.topupAvailableCountries = []),
                    (this.currency = ""),
                    (this.currency_symbol = ""),
                    (this.countryList = []),
                    (this.newCardProvider = null),
                    (this.loadingData = !1),
                    (this.onAddContactSuccess = null),
                    (this.onAddContactModalClose = null),
                    (this.routeQueryParamsListener = null),
                    (this.emptyContactsAnimation = null),
                    (this.recentContacts = []),
                    (this.recentLoading = !1),
                    (this.recentSkeletonCount = 0),
                    (this.history = []),
                    (this.historyLimit = 10),
                    (this.historyOffset = 0),
                    (this.historyTotal = -1),
                    (this.isLoadingHistory = !1),
                    (this.historyLoaded = !1),
                    (this.currentYear = new Date().getFullYear().toString()),
                    (this.emptyTopupHistoryAnimation = null),
                    (this.RECENT_KEY_PREFIX = "rr_recent_contacts_"),
                    (this.CONTACTS_CACHE_PREFIX = "rr_contacts_cache_"),
                    (this.destroy$ = new h.xQ()),
                    (this.viewLeave$ = new h.xQ()),
                    (this.swipeCheckArmed = !1),
                    this.route.queryParams
                      .pipe((0, d.R)(this.destroy$))
                      .subscribe((t) => {
                        this.currentTopupType =
                          "NAUTA" === t.type
                            ? this.topupTypes.NAUTA
                            : this.topupTypes.MOBILE;
                        const e =
                          this.lastTypeVisited &&
                          this.lastTypeVisited != t.type;
                        (e && this.reload(),
                          (this.lastTypeVisited = t.type),
                          this.checkType(t.type).then((t) => {
                            this.loadingData || this.loadData();
                          }),
                          t.view === this.views.history.view
                            ? this.onSegmentChange(this.views.history.view)
                            : e &&
                              this.currentView === this.views.history.view &&
                              this.loadRechargeHistory(
                                this.historyLimit,
                                this.historyOffset,
                                !0,
                              ));
                      }),
                    (this.onAddContactSuccess =
                      this._contactService.onAddContactSuccess.subscribe((t) =>
                        (0, a.mG)(this, void 0, void 0, function* () {
                          (this._analyticsService.logFirebaseEvent(
                            this._analyticsService.CUSTOM_EVENTS
                              .RR_TOPUP_CONTACT_ADDED,
                          ),
                            (!this.contactsFull || !this.contactsFull.length) &&
                              (this._contactService.markSwipeTutorialPending(),
                              (this.swipeCheckArmed = !1)),
                            this.loadContacts(t.contact, !0));
                        }),
                      )),
                    (this.onAddContactModalClose =
                      this._contactService.onAddContactModalClose.subscribe(
                        (t) => {
                          this.contacts.length || this.goToHome();
                        },
                      )));
                }
                ionViewDidEnter() {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    ((this.providerSelected = null),
                      this.loadTopups(),
                      this.contacts.length && this.setIsOnCart(),
                      this.getTranslations(),
                      this.closeSliding(),
                      (this.swipeCheckArmed = !0),
                      this.maybeShowSwipeHint(),
                      this.platform.ready().then(() => {
                        (this._analyticsService.setFirebaseScreenName(
                          "topup",
                          "CellTopupPage",
                        ),
                          this._analyticsService.logFirebaseEvent(
                            this._analyticsService.CUSTOM_EVENTS
                              .RR_PAGE_VIEW_TOPUP_CONTACTS,
                          ));
                      }));
                  });
                }
                ionViewWillLeave() {
                  (this.viewLeave$.next(), (this.swipeCheckArmed = !1));
                }
                ionViewDidLeave() {
                  this.loadRecentContacts();
                }
                ngOnDestroy() {
                  (this.destroyAllSubscribers(),
                    this.destroy$.next(),
                    this.destroy$.complete(),
                    this.viewLeave$.next(),
                    this.viewLeave$.complete());
                }
                showEmptyContactsAnimation() {
                  const t = this;
                  this.emptyContactsAnimation ||
                    setTimeout(function () {
                      t.emptyContactsAnimation = lottie.loadAnimation({
                        container: document.getElementById(
                          "empty-contacts-animation",
                        ),
                        renderer: "svg",
                        loop: !0,
                        autoplay: !0,
                        path: "../../../assets/animations/empty_contacts.json",
                      });
                    }, 100);
                }
                reload() {
                  ((this.contacts.length = 0),
                    (this.contacts = []),
                    (this.contactsFull.length = 0),
                    (this.contactsFull = []),
                    (this.contactsFiltered = []),
                    (this.contactsFilteredTotal = 0),
                    (this.recentContacts = []),
                    (this.recentLoading = !1),
                    (this.recentSkeletonCount = 0),
                    (this.history = []),
                    (this.historyLoaded = !1),
                    (this.historyOffset = 0),
                    (this.historyTotal = -1));
                }
                applyContactsView() {
                  const t = (this.searchString || "").trim().toLowerCase();
                  ((this.contactsFiltered = t
                    ? this.contactsFull.filter(
                        (e) =>
                          e.name.toLowerCase().includes(t) ||
                          e.phone_number.toLowerCase().includes(t) ||
                          ("+" + e.phone_number.toLowerCase()).includes(t),
                      )
                    : [...this.contactsFull]),
                    (this.contactsFilteredTotal = this.contactsFiltered.length),
                    (this.contacts =
                      this.currentTopupType.type == this.topupTypes.NAUTA.type
                        ? [...this.contactsFiltered]
                        : this.contactsFiltered.slice(0, this.PAGE_SIZE)));
                }
                checkType(t) {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    t !== this._topupService.getLastType() &&
                      this._topupService.clearTopups();
                  });
                }
                loadTopups() {
                  this._topupService.getTopups().then((t) => {
                    this.topups = t;
                  });
                }
                loadData(t = !0) {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    if (((this.loadingData = !0), !this.contactsFull.length)) {
                      const t = this.loadContactsFromCache();
                      t && t.length
                        ? ((this.contactsFull = t),
                          this.applyContactsView(),
                          this.loadRecentContacts())
                        : this.initRecentSkeleton();
                    }
                    (this._utilsService
                      .getConfig(!0)
                      .pipe((0, d.R)(this.viewLeave$))
                      .subscribe((e) => {
                        ((this.currency = e.currency),
                          (this.currency_symbol = e.currency_symbol),
                          (this.countryList = e.all_country_list),
                          (this.topupAvailableCountries =
                            e.topupAvailableCountries),
                          (this.newCardProvider = e.cardProvider
                            ? e.cardProvider
                            : l.y.cardProviders.CONVERGE),
                          t && this.loadContacts(null, !1));
                      }),
                      this.loadTopups(),
                      setTimeout(() => {
                        this.loadingData = !1;
                      }, 500));
                  });
                }
                loadContacts(t = null, e = !0) {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    const n = this;
                    (e && (yield this._utilsService.showLoading()),
                      this._contactService
                        .findContacts(
                          {
                            order_by: "name",
                            order_direction: "ASC",
                            type: this.currentTopupType.type,
                          },
                          !1,
                        )
                        .pipe((0, d.R)(this.viewLeave$))
                        .subscribe(
                          (e) => {
                            (e.length || this.contactsFull.length
                              ? e.length &&
                                ((this.contactsFull = e),
                                this.saveContactsCache(e),
                                this.applyContactsView(),
                                this.loadRecentContacts(),
                                this.showEmptyContactsAnimation(),
                                this.loadLastTopupHistory(t))
                              : this.openAddContactModal(),
                              setTimeout(function () {
                                (n.setIsOnCart(), n.maybeShowSwipeHint());
                              }, 500),
                              this._utilsService.dismissLoading());
                          },
                          (t) => {
                            this._utilsService.dismissLoading();
                          },
                        ),
                      e && this._utilsService.dismissLoading());
                  });
                }
                setIsOnCart() {
                  this.contacts.forEach((t) => {
                    t.isOnCart = !1;
                  });
                  const t = this.contacts.reduce(
                    (t, e) => ((t[e.phone_number] = e), t),
                    {},
                  );
                  (this.topups.forEach((e) => {
                    const n = t[e.contactSelected.phone_number];
                    n && (n.isOnCart = !0);
                  }),
                    this.recentContacts.forEach((t) => {
                      t.isOnCart = this.topups.some(
                        (e) =>
                          e.contactSelected.phone_number === t.phone_number,
                      );
                    }));
                }
                loadLastTopupHistory(t = null) {
                  this._topupService.getLastTopupHistory().subscribe((e) => {
                    for (let n = 0; n < e.data.length; n++)
                      for (let i = 0; i < this.contactsFull.length; i++)
                        (e.data[n].phone_number ==
                          this.contactsFull[i].phone_number &&
                          (this.contactsFull[i].lastTopupDate =
                            e.data[n].created_at),
                          t &&
                            t.phone_number == e.data[n].phone_number &&
                            (t.lastTopupDate = e.data[n].created_at));
                    t && this.selectContact(t);
                  });
                }
                selectContact(t, e = !1) {
                  const n = this;
                  (!e && t.lastTopupDate
                    ? ((this.contactLoading = t),
                      this._topupService.getLastTopupHistory().subscribe((e) =>
                        (0, a.mG)(this, void 0, void 0, function* () {
                          for (let i = 0; i < e.data.length; i++)
                            if (e.data[i].phone_number == t.phone_number) {
                              t.lastTopupDate = e.data[i].created_at;
                              let o = e.data[i].minDiff;
                              if (null !== o && o <= 60) {
                                ((n.contactLoading = null),
                                  (n.contactLoadingFromRecents = !1),
                                  yield n.presentContactRechargedRecentlyAlert(
                                    t,
                                    o,
                                  ));
                                break;
                              }
                              this.selectContactApproved(t);
                              break;
                            }
                        }),
                      ))
                    : this.selectContactApproved(t),
                    setTimeout(() => {}, 300));
                }
                selectContactApproved(t) {
                  ((this.providerList.length = 0),
                    (this.contactLoading = t),
                    this._topupService
                      .getNumberInfo({ phone_number: t.phone_number })
                      .subscribe(
                        (e) =>
                          (0, a.mG)(this, void 0, void 0, function* () {
                            if (!e.length)
                              return (
                                (this.contactLoading = null),
                                (this.contactLoadingFromRecents = !1),
                                this._utilsService.dismissLoading(),
                                void (yield this._utilsService.showErrorAlert(
                                  this._translate.instant(
                                    "cell_topup_page.err_msg_1",
                                  ) +
                                    t.phone_number +
                                    this._translate.instant(
                                      "cell_topup_page.err_msg_2",
                                    ),
                                ))
                              );
                            ((this.contactSelected = t),
                              (this.contactSelected.info = e));
                            for (let t = 0; t < e.length; t++) {
                              let n = !1;
                              for (let i = 0; i < this.providerList.length; i++)
                                if (
                                  this.providerList[i].name.toUpperCase() ===
                                    e[t].provider.name.toUpperCase() &&
                                  this.providerList[
                                    i
                                  ].transfer_type.toUpperCase() !==
                                    e[t].provider.transfer_type.toUpperCase()
                                ) {
                                  n = !0;
                                  break;
                                }
                              n || this.providerList.push(e[t].provider);
                            }
                            (1 === this.providerList.length &&
                              (this.providerSelected = this.providerList[0]),
                              (this.contactLoading = null),
                              (this.contactLoadingFromRecents = !1),
                              this._utilsService.dismissLoading(),
                              this.saveRecentContact(t),
                              this.goToOrder());
                          }),
                        (t) =>
                          (0, a.mG)(this, void 0, void 0, function* () {
                            ((this.contactLoading = null),
                              (this.contactLoadingFromRecents = !1),
                              this._utilsService.dismissLoading(),
                              yield this._utilsService.showErrorAlert(
                                this._utilsService.messages.GENERAL_ERROR,
                              ));
                          }),
                      ));
                }
                presentContactRechargedRecentlyAlert(t, e) {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    const n =
                      this.currentTopupType.type == this.topupTypes.MOBILE.type
                        ? this.numberTxt
                        : this.nautaEmail;
                    e < 2
                      ? (this._utilsService.dismissLoading(),
                        yield (yield this.alertCtrl.create({
                          cssClass: "custom-alert",
                          header: this._translate.instant(
                            "cell_topup_page.contact_recharge_header",
                          ),
                          message:
                            this._translate.instant(
                              "cell_topup_page.contact_recharge_msg_1",
                            ) +
                            n +
                            " <strong>" +
                            (t.phone_code
                              ? "+" + t.phone_number
                              : t.phone_number) +
                            " (" +
                            t.name +
                            ")" +
                            this._translate.instant(
                              "cell_topup_page.contact_recharge_msg_2",
                            ),
                          buttons: [
                            {
                              text: this._translate.instant(
                                "cell_topup_page.contact_recharge_btn_1",
                              ),
                              cssClass: "custom-alert-cancel-btn",
                              handler: () => {
                                this.onSegmentChange(this.views.history.view);
                              },
                            },
                            {
                              text: this._translate.instant(
                                "cell_topup_page.contact_recharge_btn_2",
                              ),
                              cssClass: "custom-alert-accept-btn",
                              handler: () => {},
                            },
                          ],
                        })).present())
                      : yield (yield this.alertCtrl.create({
                          cssClass: "custom-alert",
                          header: this._translate.instant(
                            "cell_topup_page.contact_recharge_2_header",
                          ),
                          message:
                            this._translate.instant(
                              "cell_topup_page.contact_recharge_2_msg_1",
                            ) +
                            n +
                            " <strong>" +
                            (t.phone_code
                              ? "+" + t.phone_number
                              : t.phone_number) +
                            " (" +
                            t.name +
                            ")" +
                            this._translate.instant(
                              "cell_topup_page.contact_recharge_2_msg_2",
                            ) +
                            e +
                            this._translate.instant(
                              "cell_topup_page.contact_recharge_2_msg_3",
                            ),
                          buttons: [
                            {
                              text: this._translate.instant(
                                "cell_topup_page.contact_recharge_2_btn_1",
                              ),
                              cssClass: "custom-alert-cancel-btn",
                              handler: () => {
                                this._utilsService.dismissLoading();
                              },
                            },
                            {
                              text: this._translate.instant(
                                "cell_topup_page.contact_recharge_2_btn_2",
                              ),
                              cssClass: "custom-alert-accept-btn",
                              handler: () => {
                                this.selectContact(t, !0);
                              },
                            },
                          ],
                        })).present();
                  });
                }
                removeContact(t) {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    const e = this;
                    yield (yield this.alertCtrl.create({
                      cssClass: "custom-alert",
                      header: this._translate.instant(
                        "cell_topup_page.remove_contact_header",
                      ),
                      message:
                        this._translate.instant(
                          "cell_topup_page.remove_contact_msg",
                        ) +
                        t.name +
                        "</strong>?",
                      buttons: [
                        {
                          text: this._translate.instant(
                            "cell_topup_page.remove_contact_btn_1",
                          ),
                          cssClass: "custom-alert-cancel-btn",
                          handler: () => {},
                        },
                        {
                          text: this._translate.instant(
                            "cell_topup_page.remove_contact_btn_2",
                          ),
                          cssClass: "custom-alert-accept-btn",
                          handler: () =>
                            (0, a.mG)(this, void 0, void 0, function* () {
                              (yield this._utilsService.showLoading(),
                                yield e.removeTopup(t, !0),
                                e._contactService.removeContact(t.id).subscribe(
                                  (n) => {
                                    for (let i = 0; i < e.contacts.length; i++)
                                      e.contacts[i].id == t.id &&
                                        e.contacts.splice(i, 1);
                                    for (
                                      let i = 0;
                                      i < e.contactsFull.length;
                                      i++
                                    )
                                      e.contactsFull[i].id == t.id &&
                                        e.contactsFull.splice(i, 1);
                                    (e.removeFromRecentContacts(t),
                                      e.saveContactsCache(e.contactsFull),
                                      e.applyContactsView(),
                                      e._utilsService.dismissLoading(),
                                      e.contactsFull.length ||
                                        e.openAddContactModal());
                                  },
                                  (t) => {
                                    e._utilsService.showErrorAlert(
                                      e._utilsService.messages.GENERAL_ERROR,
                                    );
                                  },
                                ));
                            }),
                        },
                      ],
                    })).present();
                  });
                }
                removeTopup(t, e) {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    e
                      ? this._topupService.removeTopup(t)
                      : yield (yield this.alertCtrl.create({
                          cssClass: "custom-alert",
                          header: this._translate.instant(
                            "cell_topup_page.remove_topup_header",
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
                                    0 == t.length && this.resetForm();
                                  });
                                });
                              },
                            },
                          ],
                        })).present();
                  });
                }
                goToSummary() {
                  const t = {
                    queryParams: { type: this.currentTopupType.type },
                  };
                  (this.destroyAllSubscribers(),
                    this.navCtrl.navigateForward("/topup-summary", t));
                }
                goToOrder() {
                  (this.cancelSearch(),
                    this._analyticsService.trackCustomerIoEvent(
                      "cart_started",
                      {
                        product_type: "topup",
                        country: this.contactSelected.country_code,
                      },
                    ));
                  const t = {
                    queryParams: {
                      contact_selected: this.contactSelected,
                      provider_selected: this.providerSelected,
                      type: this.currentTopupType.type,
                      provider_list: this.providerList,
                    },
                  };
                  (this.destroyAllSubscribers(),
                    this.navCtrl.navigateForward("/topup-prices", t));
                }
                goToHome() {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    yield this.navCtrl.navigateBack("home");
                  });
                }
                openAddContactModal() {
                  var t, e;
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    if (
                      ((this.contactLoading = !0),
                      !(null === (t = this.countryList) || void 0 === t
                        ? void 0
                        : t.length) ||
                        !(null === (e = this.topupAvailableCountries) ||
                        void 0 === e
                          ? void 0
                          : e.length))
                    ) {
                      yield this._utilsService.showLoading();
                      try {
                        const t = yield this._utilsService
                          .getConfig()
                          .pipe((0, g.q)(1))
                          .toPromise();
                        ((this.currency = t.currency),
                          (this.currency_symbol = t.currency_symbol),
                          (this.countryList = t.all_country_list),
                          (this.topupAvailableCountries =
                            t.topupAvailableCountries),
                          (this.newCardProvider =
                            t.cardProvider || l.y.cardProviders.CONVERGE));
                      } catch (n) {
                        return (
                          this._utilsService.dismissLoading(),
                          (this.contactLoading = !1),
                          void (yield this._utilsService.showErrorAlert(
                            this._utilsService.messages.GENERAL_ERROR,
                          ))
                        );
                      }
                      this._utilsService.dismissLoading();
                    }
                    (yield (yield this.modalCtrl.create({
                      component: p.f,
                      cssClass: "add-card-sheet custom-transparent-modal",
                      componentProps: {
                        modalTitle:
                          this.currentTopupType.type ==
                          this.topupTypes.NAUTA.type
                            ? this.nautaTopup
                            : this.mobileTopup,
                        onlyCountries: this.topupAvailableCountries,
                        countryList: this.countryList,
                        isNautaContact:
                          this.currentTopupType.type ==
                          this.topupTypes.NAUTA.type,
                        showContinueButton: !0,
                        allowOnlyMobileNumbers: !0,
                        dismissLoadingAfterSave: !1,
                      },
                    })).present(),
                      this.cancelSearch(),
                      (this.contactLoading = !1),
                      this.scrollToTop(),
                      this.closeSliding());
                  });
                }
                resetForm() {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    ((this.contactSelected = null),
                      (this.providerSelected = null),
                      (this.faceValueSelected = null),
                      (this.providerList.length = 0),
                      (this.providerTopupList.length = 0),
                      (this.providerBundlesList.length = 0));
                  });
                }
                onScroll(t) {
                  this.scrollHeader = t.detail.scrollTop >= c.V;
                }
                scrollToTop(t = 400) {
                  setTimeout(
                    () =>
                      (0, a.mG)(this, void 0, void 0, function* () {
                        this.content.scrollToTop &&
                          (yield this.content.scrollToTop(300));
                      }),
                    t,
                  );
                }
                scrollToBottom() {
                  setTimeout(
                    () =>
                      (0, a.mG)(this, void 0, void 0, function* () {
                        this.content.scrollToBottom &&
                          (yield this.content.scrollToBottom(400));
                      }),
                    600,
                  );
                }
                onSearch(t) {
                  ((this.searchString = (t.target.value || "").trim()),
                    this.applyContactsView());
                }
                cancelSearch() {
                  this.searchString.length &&
                    ((this.searchString = ""), this.applyContactsView());
                }
                getTranslations() {
                  (this._translate
                    .get("cell_topup_page.recharge2")
                    .subscribe((t) => (this.rechargeTxt = t)),
                    this._translate
                      .get("cell_topup_page.added")
                      .subscribe((t) => (this.addedTxt = t)),
                    this._translate
                      .get("cell_topup_page.nauta2")
                      .subscribe((t) => (this.nauta2Txt = t)),
                    this._translate
                      .get("cell_topup_page.number")
                      .subscribe((t) => (this.numberTxt = t)),
                    this._translate
                      .get("cell_topup_page.nauta_email")
                      .subscribe((t) => (this.nautaEmail = t)),
                    this._translate
                      .get("cell_topup_page.nauta_topup")
                      .subscribe((t) => (this.nautaTopup = t)),
                    this._translate
                      .get("cell_topup_page.mobile_topup")
                      .subscribe((t) => (this.mobileTopup = t)));
                }
                goToSupportChat() {
                  this._utilsService.openSupportChat();
                }
                destroyAllSubscribers() {
                  (this.onAddContactSuccess &&
                    this.onAddContactSuccess.unsubscribe(),
                    this.onAddContactModalClose &&
                      this.onAddContactModalClose.unsubscribe());
                }
                getFlagEmoji(t) {
                  return this._utilsService.getFlagEmoji(t);
                }
                trackByFn(t, e) {
                  return e.id;
                }
                loadMoreContacts(t) {
                  const e = (
                    this.contactsFiltered.length
                      ? this.contactsFiltered
                      : this.contactsFull
                  ).slice(
                    this.contacts.length,
                    this.contacts.length + this.PAGE_SIZE,
                  );
                  ((this.contacts = [...this.contacts, ...e]),
                    this.setIsOnCart(),
                    t.target.complete());
                }
                closeSliding() {
                  var t;
                  null ===
                    (t = document.querySelectorAll(".contact_item")[0]) ||
                    void 0 === t ||
                    t.parentElement.closeOpened();
                }
                onRecentContactTap(t) {
                  t.isOnCart || this.contactLoading
                    ? this.contactLoading || this.goToSummary()
                    : ((this.contactLoadingFromRecents = !0),
                      this.selectContact(t));
                }
                saveRecentContact(t) {
                  try {
                    const e =
                      this.RECENT_KEY_PREFIX + this.currentTopupType.type;
                    let n = JSON.parse(localStorage.getItem(e) || "[]");
                    ((n = n.filter((e) => e.phone_number !== t.phone_number)),
                      n.unshift({
                        id: t.id,
                        name: t.name,
                        phone_number: t.phone_number,
                        country_code: t.country_code,
                        phone_code: t.phone_code,
                      }),
                      n.length > 8 && (n = n.slice(0, 8)),
                      localStorage.setItem(e, JSON.stringify(n)));
                  } catch (e) {}
                }
                loadRecentContacts() {
                  try {
                    const t = JSON.parse(
                      localStorage.getItem(
                        this.RECENT_KEY_PREFIX + this.currentTopupType.type,
                      ) || "[]",
                    );
                    this.recentContacts = t
                      .filter((t) =>
                        this.contactsFull.some(
                          (e) => e.phone_number === t.phone_number,
                        ),
                      )
                      .map(
                        (t) =>
                          this.contactsFull.find(
                            (e) => e.phone_number === t.phone_number,
                          ) || t,
                      );
                  } catch (t) {
                    this.recentContacts = [];
                  }
                  this.recentLoading = !1;
                }
                initRecentSkeleton() {
                  try {
                    const t = JSON.parse(
                      localStorage.getItem(
                        this.RECENT_KEY_PREFIX + this.currentTopupType.type,
                      ) || "[]",
                    );
                    ((this.recentSkeletonCount = t.length),
                      (this.recentLoading = t.length > 0));
                  } catch (t) {
                    ((this.recentSkeletonCount = 0), (this.recentLoading = !1));
                  }
                }
                removeFromRecentContacts(t) {
                  try {
                    const e =
                      this.RECENT_KEY_PREFIX + this.currentTopupType.type;
                    let n = JSON.parse(localStorage.getItem(e) || "[]");
                    ((n = n.filter((e) => e.phone_number !== t.phone_number)),
                      localStorage.setItem(e, JSON.stringify(n)));
                  } catch (e) {}
                  this.recentContacts = this.recentContacts.filter(
                    (e) => e.phone_number !== t.phone_number,
                  );
                }
                maybeShowSwipeHint() {
                  !this.swipeCheckArmed ||
                    !this.contactsFull ||
                    !this.contactsFull.length ||
                    !this._contactService.shouldShowSwipeTutorial() ||
                    ((this.swipeCheckArmed = !1), this.presentSwipeHintModal());
                }
                presentSwipeHintModal() {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    yield new Promise((t) => setTimeout(t, 500));
                    const t =
                        this._translate.currentLang ||
                        this._translate.getDefaultLang() ||
                        "en",
                      e = this._contactService.buildSwipeTutorialContacts(
                        this.contactsFull,
                        t,
                      ),
                      n = yield this.modalCtrl.create({
                        component: u.t,
                        cssClass: "swipe-hint-modal custom-transparent-modal",
                        backdropDismiss: !1,
                        componentProps: { fakeContacts: e },
                      });
                    (yield n.present(),
                      yield n.onDidDismiss(),
                      this._contactService.markSwipeTutorialShown());
                  });
                }
                onDragStart(t) {
                  const e = t.detail.ratio,
                    n = t.target.querySelector("ion-item"),
                    i = e > 0.5 ? Math.max(0.5, 1 - (e - 0.5)) : 1;
                  1 !== i && (n.style.pointerEvents = "visible");
                  const o = n.parentElement.querySelector(".remove-btn");
                  o && (o.style.visibility = i > 0.7 ? "hidden" : "visible");
                }
                onClearRecentTap() {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    yield (yield this.alertCtrl.create({
                      cssClass: "custom-alert",
                      header: this._translate.instant(
                        "calls_page.clear_recent_header",
                      ),
                      message: this._translate.instant(
                        "calls_page.clear_recent_msg",
                      ),
                      buttons: [
                        {
                          text: this._translate.instant(
                            "cell_topup_page.contact_recharge_2_btn_1",
                          ),
                          cssClass: "custom-alert-cancel-btn",
                          handler: () => {},
                        },
                        {
                          text: this._translate.instant(
                            "calls_page.clear_recent_btn_confirm",
                          ),
                          cssClass: "custom-alert-accept-btn",
                          handler: () => {
                            this.clearRecentContacts();
                          },
                        },
                      ],
                    })).present();
                  });
                }
                clearRecentContacts() {
                  try {
                    localStorage.removeItem(
                      this.RECENT_KEY_PREFIX + this.currentTopupType.type,
                    );
                  } catch (t) {}
                  this.recentContacts = [];
                }
                saveContactsCache(t) {
                  try {
                    localStorage.setItem(
                      this.CONTACTS_CACHE_PREFIX + this.currentTopupType.type,
                      JSON.stringify(t),
                    );
                  } catch (e) {}
                }
                loadContactsFromCache() {
                  try {
                    const t = localStorage.getItem(
                      this.CONTACTS_CACHE_PREFIX + this.currentTopupType.type,
                    );
                    return t ? JSON.parse(t) : null;
                  } catch (t) {
                    return null;
                  }
                }
                onSegmentChange(t) {
                  ((this.currentView = t),
                    t === this.views.history.view &&
                      !this.historyLoaded &&
                      this.loadRechargeHistory(
                        this.historyLimit,
                        this.historyOffset,
                      ));
                }
                loadRechargeHistory(t, e, n = !1) {
                  ((this.isLoadingHistory = !0),
                    this._topupService
                      .getHistory(t, e, this.currentTopupType.type)
                      .subscribe(
                        (t) => {
                          ((this.history = t.data),
                            (this.historyTotal =
                              "number" == typeof t.total ? t.total : -1),
                            this._utilsService.dismissLoading(),
                            (this.isLoadingHistory = !1),
                            (this.historyLoaded = !0),
                            n && this._utilsService.scrollToTop(this.content),
                            this.showEmptyTopupHistoryAnimation());
                        },
                        () => {
                          (this._utilsService.dismissLoading(),
                            (this.isLoadingHistory = !1));
                        },
                      ));
                }
                loadMoreRechargeHistory(t) {
                  ((this.historyOffset = this.history.length),
                    this._topupService
                      .getHistory(
                        2 * this.historyLimit,
                        this.historyOffset,
                        this.currentTopupType.type,
                      )
                      .subscribe(
                        (e) => {
                          (this.history.push(...e.data),
                            "number" == typeof e.total &&
                              (this.historyTotal = e.total),
                            t.target.complete());
                        },
                        () =>
                          (0, a.mG)(this, void 0, void 0, function* () {
                            (t.target.complete(),
                              yield this._utilsService.showErrorAlert(
                                this._utilsService.messages.GENERAL_ERROR,
                              ));
                          }),
                      ));
                }
                refreshHistoryView() {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    (yield this._utilsService.showLoading(),
                      (this.historyOffset = 0),
                      this.loadRechargeHistory(
                        this.historyLimit,
                        this.historyOffset,
                        !0,
                      ));
                  });
                }
                showEmptyTopupHistoryAnimation() {
                  this.emptyTopupHistoryAnimation ||
                    setTimeout(() => {
                      const t = document.getElementById(
                        "empty-topup-history-animation",
                      );
                      !t ||
                        (this.emptyTopupHistoryAnimation = lottie.loadAnimation(
                          {
                            container: t,
                            renderer: "svg",
                            loop: !0,
                            autoplay: !0,
                            path: "../../../assets/animations/empty_topup_history.json",
                          },
                        ));
                    }, 100);
                }
                getStatusTextFromStatus(t) {
                  switch (t.status) {
                    case "CANCELLED":
                      return this._translate.instant(
                        "cell_topup_history_page.status_cancelled",
                      );
                    case "SUCCESS":
                      let e = this._translate.instant(
                        "cell_topup_history_page.status_recharge",
                      );
                      return (
                        t.isTopupPin &&
                          t.topupPinInfo &&
                          (e += `: ${t.topupPinInfo}`),
                        e
                      );
                    case "WAIT_FOR_PROMO":
                      return t.not_process_until_display;
                    case "PENDING":
                      return this._translate.instant(
                        "cell_topup_history_page.status_pending",
                      );
                    case "SENT":
                      let n = this._translate.instant(
                        "cell_topup_history_page.status_sent",
                      );
                      return (
                        t.isTopupPin &&
                          t.topupPinInfo &&
                          (n += `: ${t.topupPinInfo}`),
                        n
                      );
                  }
                }
                getStatusColorFromStatus(t) {
                  return {
                    CANCELLED: "dark",
                    SUCCESS: "success",
                    WAIT_FOR_PROMO: "warning",
                    PENDING: "danger",
                    SENT: "",
                  }[t];
                }
                canHideHistory(t) {
                  return t.products.every((t) =>
                    ["CANCELLED", "SUCCESS"].includes(t.status),
                  );
                }
                openHistoryActions(t) {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    yield (yield this.actionSheetCtrl.create({
                      mode: "ios",
                      cssClass: "rr-history-actions",
                      buttons: [
                        {
                          text: this._translate.instant(
                            "cell_topup_history_page.hide_order",
                          ),
                          role: "destructive",
                          handler: () => {
                            this.confirmHideHistory(t.id);
                          },
                        },
                        {
                          text: this._translate.instant(
                            "cell_topup_history_page.hide_btn_1",
                          ),
                          role: "cancel",
                        },
                      ],
                    })).present();
                  });
                }
                confirmHideHistory(t) {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    yield (yield this.alertCtrl.create({
                      cssClass: "custom-alert",
                      header: this._translate.instant(
                        "cell_topup_history_page.hide_history_header",
                      ),
                      message: this._translate.instant(
                        "cell_topup_history_page.hide_history_msg",
                      ),
                      buttons: [
                        {
                          text: this._translate.instant(
                            "cell_topup_history_page.hide_btn_1",
                          ),
                          cssClass: "custom-alert-cancel-btn",
                          role: "cancel",
                        },
                        {
                          text: this._translate.instant(
                            "cell_topup_history_page.hide_btn_2",
                          ),
                          cssClass: "custom-alert-accept-btn",
                          handler: () => this.archiveOrderHistory(t),
                        },
                      ],
                    })).present();
                  });
                }
                archiveOrderHistory(t) {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    (yield this._utilsService.showLoading(),
                      this._orderService.archiveOrder(t).subscribe({
                        next: () => {
                          ((this.history = this.history.filter(
                            (e) => e.id !== t,
                          )),
                            this._utilsService.dismissLoading());
                        },
                        error: () => this._utilsService.dismissLoading(),
                      }));
                  });
                }
                presentStatusHelp(t, e, n) {
                  return (0, a.mG)(this, void 0, void 0, function* () {
                    const i = {
                      CANCELLED: `${this._translate.instant("cell_topup_history_page.status_help_cancelled_1")}${e.card_brand.toUpperCase()} - ${e.card_last4}</strong>${this._translate.instant("cell_topup_history_page.status_help_cancelled_2")}`,
                      SUCCESS: `${this._translate.instant("cell_topup_history_page.status_help_success_1")}${n.carrier_name}</strong>. ${this._translate.instant("cell_topup_history_page.status_help_success_2")}`,
                      WAIT_FOR_PROMO: this._translate.instant(
                        "cell_topup_history_page.status_help_promo",
                      ),
                      PENDING: this._translate.instant(
                        "cell_topup_history_page.status_help_pending",
                      ),
                      SENT: `${this._translate.instant("cell_topup_history_page.status_help_sent_1")}${this._translate.instant("cell_topup_history_page.status_help_sent_2")}${n.carrier_name}${this._translate.instant("cell_topup_history_page.status_help_sent_3")}`,
                    };
                    yield (yield this.alertCtrl.create({
                      cssClass: "custom-alert",
                      header: this.getStatusTextFromStatus(n).toUpperCase(),
                      message: i[t],
                      buttons: [
                        {
                          text: this._translate.instant(
                            "cell_topup_history_page.status_help_btn_1",
                          ),
                          cssClass: "custom-alert-accept-btn",
                        },
                      ],
                    })).present();
                  });
                }
                copyPin(t) {
                  this._utilsService.copyText(t);
                }
                copyPhone(t) {
                  (null == t ? void 0 : t.phone_number) &&
                    this._utilsService.copyText(
                      (t.phone_code ? "+" : "") + t.phone_number,
                      "utils_service.phone_copied",
                    );
                }
                trackByHistoryFn(t, e) {
                  return (null == e ? void 0 : e.id) || t;
                }
                canRechargeAgain(t) {
                  return (
                    !!(null == t ? void 0 : t.status) &&
                    !["CREATED", "ERROR"].includes(t.status)
                  );
                }
                isProductInCart(t) {
                  var e;
                  return (
                    !(
                      !(null == t ? void 0 : t.phone_number) ||
                      !(null === (e = this.topups) || void 0 === e
                        ? void 0
                        : e.length)
                    ) &&
                    this.topups.some((e) => {
                      var n;
                      return (
                        (null ===
                          (n = null == e ? void 0 : e.contactSelected) ||
                        void 0 === n
                          ? void 0
                          : n.phone_number) === t.phone_number
                      );
                    })
                  );
                }
                rechargeAgain(t) {
                  if (
                    this.contactLoading ||
                    !(null == t ? void 0 : t.phone_number)
                  )
                    return;
                  this._analyticsService.logFirebaseEvent(
                    this._analyticsService.CUSTOM_EVENTS
                      .RR_TOPUP_RECHARGE_AGAIN,
                  );
                  const e = this.contactsFull.find(
                    (e) => e.phone_number === t.phone_number,
                  ) || {
                    id: null,
                    phone_number: t.phone_number,
                    phone_code: t.phone_code,
                    country_code: t.country_code,
                    name: this.stripHtml(t.contact_name),
                  };
                  this.selectContact(e);
                }
                stripHtml(t) {
                  if (!t) return "";
                  const e = document.createElement("div");
                  return (
                    (e.innerHTML = t),
                    (e.textContent || e.innerText || "").trim()
                  );
                }
              }
              return (
                (t.ɵfac = function (e) {
                  return new (e || t)(
                    _.Y36(r.gz),
                    _.Y36(s.SH),
                    _.Y36(s.t4),
                    _.Y36(s.IN),
                    _.Y36(m.sK),
                    _.Y36(y.y),
                    _.Y36(v.F),
                    _.Y36(b.F),
                    _.Y36(C.y),
                    _.Y36(s.Br),
                    _.Y36(s.BX),
                    _.Y36(f.p),
                  );
                }),
                (t.ɵcmp = _.Xpm({
                  type: t,
                  selectors: [["app-topup-contact"]],
                  viewQuery: function (t, e) {
                    if ((1 & t && (_.Gf(s.W2, 5), _.Gf(s.ju, 5)), 2 & t)) {
                      let t;
                      (_.iGM((t = _.CRH())) && (e.content = t.first),
                        _.iGM((t = _.CRH())) && (e.infiniteScroll = t.first));
                    }
                  },
                  decls: 37,
                  vars: 41,
                  consts: [
                    [3, "ngClass"],
                    ["slot", "start"],
                    ["menu", "main-content", 1, "menu-btn"],
                    ["src", "assets/imgs/menu_outline.svg"],
                    [2, "padding", "0px"],
                    ["slot", "end"],
                    ["class", "cart-button", 3, "click", 4, "ngIf"],
                    [1, "segment-toolbar"],
                    ["size", "12", 1, "ion-no-padding"],
                    [1, "rr-segmented"],
                    ["type", "button", 1, "rr-seg-item", 3, "click"],
                    ["mode", "ios", 1, "custom-toolbar-searchbar", 3, "hidden"],
                    [
                      "search-icon",
                      "assets/imgs/search.svg",
                      "show-clear-button",
                      "always",
                      1,
                      "custom-searchbar",
                      3,
                      "ngModel",
                      "disabled",
                      "placeholder",
                      "ngModelChange",
                      "ionInput",
                      "ionClear",
                    ],
                    [
                      "fullscreen",
                      "true",
                      1,
                      "ion-padding",
                      "rr-ds-v2",
                      3,
                      "scrollEvents",
                      "ionScroll",
                    ],
                    [3, "ngSwitch"],
                    [4, "ngSwitchCase"],
                    [3, "hidden"],
                    [
                      1,
                      "custom-btn",
                      "custom-blue-btn",
                      3,
                      "ngClass",
                      "disabled",
                      "click",
                    ],
                    ["name", "person-add-outline", "slot", "start"],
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
                    [1, "cart-button", 3, "click"],
                    ["name", "refresh"],
                    [3, "src"],
                    ["slot", "end", "class", "cart-badge", 4, "ngIf"],
                    ["slot", "end", 1, "cart-badge"],
                    [
                      "loadingKey",
                      "phone_number",
                      3,
                      "contacts",
                      "loading",
                      "skeletonCount",
                      "loadingContact",
                      "showClear",
                      "contactTap",
                      "clearTap",
                      4,
                      "ngIf",
                    ],
                    [1, "no-results-container", 3, "hidden"],
                    [
                      "id",
                      "empty-contacts-animation",
                      1,
                      "no-results-animation",
                      "show-with-fade-in",
                    ],
                    [1, "data-notfound-text"],
                    [1, "rr-contacts-skeleton", 3, "hidden"],
                    ["lines", "none", 4, "ngFor", "ngForOf"],
                    [1, "contacts-list"],
                    [3, "ionDrag", 4, "ngFor", "ngForOf", "ngForTrackBy"],
                    [
                      "rrInfiniteScrollGuard",
                      "",
                      "threshold",
                      "250px",
                      3,
                      "currentLen",
                      "totalLen",
                      "ionInfinite",
                      4,
                      "ngIf",
                    ],
                    [
                      "loadingKey",
                      "phone_number",
                      3,
                      "contacts",
                      "loading",
                      "skeletonCount",
                      "loadingContact",
                      "showClear",
                      "contactTap",
                      "clearTap",
                    ],
                    ["lines", "none"],
                    ["slot", "start", 1, "rr-sk-avatar"],
                    [3, "animated"],
                    [1, "rr-sk-name", 3, "animated"],
                    [1, "rr-sk-phone", 3, "animated"],
                    [1, "rr-sk-cta", 3, "animated"],
                    [3, "ionDrag"],
                    [
                      "lines",
                      "none",
                      1,
                      "custom-avatar-item",
                      "contact_item",
                      3,
                      "ngClass",
                    ],
                    ["slot", "start", 1, "rr-avatar", "rr-avatar--list"],
                    [1, "rr-avatar-flag"],
                    [4, "ngIf"],
                    ["style", "font-size: 13px", 4, "ngIf"],
                    ["slot", "end", 1, "end-btn-container"],
                    [1, "add-btn", 3, "ngClass", "hidden", "disabled", "click"],
                    ["src", "assets/imgs/cart_added.svg", 4, "ngIf"],
                    ["src", "assets/imgs/topups_action.svg", 4, "ngIf"],
                    [1, "add-btn", 3, "hidden", "disabled"],
                    [
                      "name",
                      "sync-outline",
                      1,
                      "rotate-icon",
                      2,
                      "font-size",
                      "20px",
                      "color",
                      "var(--ion-color-primary)",
                    ],
                    ["color", "darkgray", "expandable", ""],
                    [1, "ion-text-center"],
                    [1, "remove-btn", 3, "ngClass", "disabled", "pointerup"],
                    ["src", "assets/imgs/trash_action.svg"],
                    [2, "font-size", "13px"],
                    ["src", "assets/imgs/cart_added.svg"],
                    ["src", "assets/imgs/topups_action.svg"],
                    [
                      "rrInfiniteScrollGuard",
                      "",
                      "threshold",
                      "250px",
                      3,
                      "currentLen",
                      "totalLen",
                      "ionInfinite",
                    ],
                    ["loadingSpinner", "dots"],
                    ["class", "rr-history-skeleton", 4, "ngIf"],
                    ["class", "no-results-container", 4, "ngIf"],
                    [1, "rr-history-list"],
                    [
                      "class",
                      "rr-history-card",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [1, "rr-history-skeleton"],
                    ["class", "rr-sk-card", 4, "ngFor", "ngForOf"],
                    [1, "rr-sk-card"],
                    [1, "rr-sk-head"],
                    [1, "rr-sk-avatar"],
                    [1, "rr-sk-head-text"],
                    [1, "rr-sk-title-row"],
                    [1, "sk-w55", "sk-h14", 3, "animated"],
                    [1, "sk-w20", "sk-h14", 3, "animated"],
                    [1, "sk-w45", "sk-h11", 3, "animated"],
                    [1, "rr-sk-body"],
                    [1, "sk-w60", "sk-h11", 3, "animated"],
                    [1, "sk-w50", "sk-h11", 3, "animated"],
                    [1, "sk-cta", 3, "animated"],
                    [1, "no-results-container"],
                    [
                      "id",
                      "empty-topup-history-animation",
                      1,
                      "no-results-animation",
                    ],
                    [1, "rr-history-card"],
                    [1, "rr-card-summary"],
                    [1, "rr-summary-col", "rr-summary-col--meta"],
                    ["class", "rr-pay-date", 4, "ngIf"],
                    ["class", "rr-pay-count", 4, "ngIf"],
                    [1, "rr-summary-col", "rr-summary-col--payment"],
                    ["class", "rr-card-total", 4, "ngIf"],
                    [1, "rr-pay-chip"],
                    ["alt", "", 1, "rr-pay-icon", 3, "src"],
                    ["class", "rr-pay-brand", 4, "ngIf"],
                    ["class", "rr-pay-last4", 4, "ngIf"],
                    [
                      "class",
                      "rr-hide-btn",
                      "fill",
                      "clear",
                      3,
                      "click",
                      4,
                      "ngIf",
                    ],
                    [
                      "class",
                      "rr-product",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [1, "rr-pay-date"],
                    [1, "rr-pay-count"],
                    [1, "rr-card-total"],
                    [1, "rr-pay-brand"],
                    [1, "rr-pay-last4"],
                    ["fill", "clear", 1, "rr-hide-btn", 3, "click"],
                    ["slot", "icon-only", "name", "ellipsis-vertical"],
                    [1, "rr-product"],
                    [1, "rr-product-head"],
                    [1, "rr-avatar"],
                    [1, "rr-head-text"],
                    [1, "rr-head-title-row"],
                    [1, "rr-name", 3, "innerHTML"],
                    [1, "rr-price-col"],
                    [1, "rr-price"],
                    [1, "rr-amount"],
                    [1, "rr-currency"],
                    [
                      "role",
                      "button",
                      "aria-label",
                      "Copy phone number",
                      1,
                      "rr-phone",
                      3,
                      "click",
                    ],
                    [3, "innerHTML"],
                    ["name", "copy-outline"],
                    [1, "rr-product-body"],
                    [1, "rr-meta-line", "rr-carrier"],
                    ["name", "globe-outline"],
                    ["class", "rr-meta-line rr-receive", 4, "ngIf"],
                    ["class", "rr-meta-line rr-bonus", 4, "ngIf"],
                    ["class", "rr-copy-pin", 3, "click", 4, "ngIf"],
                    [1, "rr-product-footer"],
                    [1, "rr-status-row"],
                    [
                      "mode",
                      "ios",
                      1,
                      "rr-status-badge",
                      "rr-status-badge--inline",
                      3,
                      "color",
                      "click",
                    ],
                    ["name", "alert-circle-outline"],
                    [
                      "class",
                      "rr-recharge-again",
                      "mode",
                      "md",
                      3,
                      "disabled",
                      "click",
                      4,
                      "ngIf",
                    ],
                    [
                      "class",
                      "rr-recharge-again rr-recharge-again--in-cart",
                      "mode",
                      "md",
                      3,
                      "disabled",
                      "click",
                      4,
                      "ngIf",
                    ],
                    ["class", "rr-product-divider", 4, "ngIf"],
                    [1, "rr-meta-line", "rr-receive"],
                    [1, "rr-meta-line", "rr-bonus"],
                    ["name", "gift-outline"],
                    [1, "rr-copy-pin", 3, "click"],
                    [
                      "mode",
                      "md",
                      1,
                      "rr-recharge-again",
                      3,
                      "disabled",
                      "click",
                    ],
                    ["slot", "start", "name", "crescent", 4, "ngIf"],
                    [
                      "slot",
                      "start",
                      "src",
                      "assets/imgs/topups_action.svg",
                      4,
                      "ngIf",
                    ],
                    ["slot", "start", "name", "crescent"],
                    ["slot", "start", "src", "assets/imgs/topups_action.svg"],
                    [
                      "mode",
                      "md",
                      1,
                      "rr-recharge-again",
                      "rr-recharge-again--in-cart",
                      3,
                      "disabled",
                      "click",
                    ],
                    ["slot", "start", "src", "assets/imgs/cart_added.svg"],
                    [1, "rr-product-divider"],
                  ],
                  template: function (t, e) {
                    (1 & t &&
                      (_.TgZ(0, "ion-header", 0),
                      _.TgZ(1, "ion-toolbar"),
                      _.TgZ(2, "ion-buttons", 1),
                      _.TgZ(3, "ion-menu-button", 2),
                      _._UZ(4, "ion-icon", 3),
                      _.qZA(),
                      _.qZA(),
                      _.TgZ(5, "ion-title", 4),
                      _.TgZ(6, "span"),
                      _._uU(7),
                      _.ALo(8, "translate"),
                      _.qZA(),
                      _.qZA(),
                      _.TgZ(9, "ion-buttons", 5),
                      _.YNc(10, w, 3, 0, "ion-button", 6),
                      _.YNc(11, E, 4, 2, "ion-button", 6),
                      _.YNc(12, P, 4, 2, "ion-button", 6),
                      _.qZA(),
                      _.qZA(),
                      _.TgZ(13, "ion-toolbar", 7),
                      _.TgZ(14, "ion-col", 8),
                      _.TgZ(15, "div", 9),
                      _.TgZ(16, "button", 10),
                      _.NdJ("click", function () {
                        return e.onSegmentChange(e.views.contacts.view);
                      }),
                      _._uU(17),
                      _.ALo(18, "translate"),
                      _.qZA(),
                      _.TgZ(19, "button", 10),
                      _.NdJ("click", function () {
                        return e.onSegmentChange(e.views.history.view);
                      }),
                      _._uU(20),
                      _.ALo(21, "translate"),
                      _.qZA(),
                      _.qZA(),
                      _.qZA(),
                      _.qZA(),
                      _.TgZ(22, "ion-toolbar", 11),
                      _.TgZ(23, "ion-searchbar", 12),
                      _.NdJ("ngModelChange", function (t) {
                        return (e.searchString = t);
                      })("ionInput", function (t) {
                        return e.onSearch(t);
                      })("ionClear", function () {
                        return e.cancelSearch();
                      }),
                      _.ALo(24, "translate"),
                      _.qZA(),
                      _.qZA(),
                      _.qZA(),
                      _.TgZ(25, "ion-content", 13),
                      _.NdJ("ionScroll", function (t) {
                        return e.onScroll(t);
                      }),
                      _.TgZ(26, "div", 14),
                      _.YNc(27, G, 12, 11, "ng-container", 15),
                      _.YNc(28, gt, 6, 5, "ng-container", 15),
                      _.qZA(),
                      _.qZA(),
                      _.TgZ(29, "ion-footer", 16),
                      _.TgZ(30, "ion-button", 17),
                      _.NdJ("click", function () {
                        return e.openAddContactModal();
                      }),
                      _._UZ(31, "ion-icon", 18),
                      _._uU(32),
                      _.ALo(33, "translate"),
                      _.qZA(),
                      _.qZA(),
                      _.TgZ(34, "ion-fab", 19),
                      _.TgZ(35, "ion-fab-button", 20),
                      _.NdJ("click", function () {
                        return e.goToSupportChat();
                      }),
                      _._UZ(36, "img", 21),
                      _.qZA(),
                      _.qZA()),
                      2 & t &&
                        (_.Q6J("ngClass", _.VKq(37, _t, e.scrollHeader)),
                        _.xp6(7),
                        _.hij(
                          " ",
                          _.lcZ(
                            8,
                            27,
                            e.currentTopupType.type == e.topupTypes.NAUTA.type
                              ? "cell_topup_page.nauta_recharge"
                              : "cell_topup_page.mobile_recharge",
                          ),
                          " ",
                        ),
                        _.xp6(3),
                        _.Q6J(
                          "ngIf",
                          e.currentView === e.views.history.view &&
                            !e.topups.length,
                        ),
                        _.xp6(1),
                        _.Q6J(
                          "ngIf",
                          e.currentView === e.views.history.view &&
                            e.topups.length,
                        ),
                        _.xp6(1),
                        _.Q6J("ngIf", e.currentView === e.views.contacts.view),
                        _.xp6(3),
                        _.Udp("--seg-items", 2)(
                          "--seg-x",
                          e.currentView === e.views.history.view
                            ? "100%"
                            : "0%",
                        ),
                        _.xp6(1),
                        _.ekj(
                          "active",
                          e.currentView === e.views.contacts.view,
                        ),
                        _.xp6(1),
                        _.hij(
                          " ",
                          _.lcZ(18, 29, "cell_topup_page.contacts"),
                          " ",
                        ),
                        _.xp6(2),
                        _.ekj("active", e.currentView === e.views.history.view),
                        _.xp6(1),
                        _.hij(
                          " ",
                          _.lcZ(21, 31, "cell_topup_page.history"),
                          " ",
                        ),
                        _.xp6(2),
                        _.Q6J(
                          "hidden",
                          e.currentView !== e.views.contacts.view,
                        ),
                        _.xp6(1),
                        _.Q6J("ngModel", e.searchString)(
                          "disabled",
                          e.contactLoading ||
                            (0 == e.contacts.length &&
                              0 == e.contactsFull.length),
                        )(
                          "placeholder",
                          _.lcZ(24, 33, "cell_topup_page.search_contact"),
                        ),
                        _.xp6(2),
                        _.Q6J("scrollEvents", !0),
                        _.xp6(1),
                        _.Q6J("ngSwitch", e.currentView),
                        _.xp6(1),
                        _.Q6J("ngSwitchCase", e.views.contacts.view),
                        _.xp6(1),
                        _.Q6J("ngSwitchCase", e.views.history.view),
                        _.xp6(1),
                        _.Q6J(
                          "hidden",
                          !e.contactsFull.length ||
                            e.currentView !== e.views.contacts.view,
                        ),
                        _.xp6(1),
                        _.Q6J("ngClass", _.VKq(39, R, e.contactLoading))(
                          "disabled",
                          e.contactLoading,
                        ),
                        _.xp6(2),
                        _.hij(
                          " ",
                          _.lcZ(33, 35, "cell_topup_page.new_contact"),
                          " ",
                        )));
                  },
                  directives: [
                    s.Gu,
                    i.mk,
                    s.sr,
                    s.Sm,
                    s.fG,
                    s.gu,
                    s.wd,
                    i.O5,
                    s.wI,
                    s.VI,
                    s.j9,
                    o.JJ,
                    o.On,
                    s.W2,
                    i.RF,
                    i.n9,
                    s.fr,
                    s.YG,
                    s.IJ,
                    s.W4,
                    s.yp,
                    s.q_,
                    i.sg,
                    T.g,
                    s.Ie,
                    s.BJ,
                    s.CK,
                    s.Q$,
                    s.uN,
                    s.td,
                    s.IK,
                    s.u8,
                    s.ju,
                    A.M,
                    s.MB,
                    s.PQ,
                  ],
                  pipes: [m.X$, Z.W, x.r, i.uU, S.p],
                  styles: [
                    "[_nghost-%COMP%]{--rr-p0-bg: #F6F7FB;--rr-p0-surface: #FFFFFF;--rr-p0-text-strong: #0F1728;--rr-p0-text-muted: #6B7280;--rr-p0-hairline: rgba(15, 23, 40, .06);--rr-p0-brand: #6466E9;--rr-p0-brand-deep: #391485;--rr-p0-tab-container: #E9EAF3}.segment-toolbar[_ngcontent-%COMP%]{--min-height: 54px;margin-bottom:12px}.custom-toolbar-searchbar[_ngcontent-%COMP%]   .custom-searchbar[_ngcontent-%COMP%]{--background: var(--rr-p0-surface);--box-shadow: 0 1px 2px rgba(15, 23, 40, .04);--border-radius: 999px}.custom-toolbar-searchbar[_ngcontent-%COMP%]   .custom-searchbar[_ngcontent-%COMP%]   .searchbar-input.sc-ion-searchbar-md[_ngcontent-%COMP%]{background:var(--rr-p0-surface)!important;box-shadow:0 1px 2px #0f17280a!important;border:1px solid var(--rr-p0-hairline)!important}.segment-toolbar[_ngcontent-%COMP%]   .rr-segmented[_ngcontent-%COMP%]{background:var(--rr-p0-tab-container)!important}.segment-toolbar[_ngcontent-%COMP%]   .rr-segmented[_ngcontent-%COMP%]:before{background:var(--rr-p0-surface)!important;box-shadow:0 1px 3px #0f172814,0 4px 10px #0f17280d!important}.segment-toolbar[_ngcontent-%COMP%]   .rr-segmented[_ngcontent-%COMP%]   .rr-seg-item.active[_ngcontent-%COMP%]{color:var(--rr-p0-text-strong)!important}.no-results-container[_ngcontent-%COMP%]   .data-notfound-text[_ngcontent-%COMP%]{color:var(--rr-p0-text-muted)!important;font-weight:500;letter-spacing:.1px}ion-item.custom-avatar-item[_ngcontent-%COMP%]{--inner-padding-end: 0px;--min-height: 0;align-items:center;display:flex;border-bottom:1px dashed var(--ion-color-light-alt);position:relative}ion-item.custom-avatar-item[_ngcontent-%COMP%]   h2[_ngcontent-%COMP%]{font-size:16px;font-weight:bold}ion-item.custom-avatar-item[_ngcontent-%COMP%]   p[_ngcontent-%COMP%]{font-size:16px;color:var(--ion-color-gray-alt)}ion-item.custom-avatar-item[_ngcontent-%COMP%]::part(native){padding-inline-start:0;background:transparent;height:auto;min-height:0;padding-top:10px;padding-bottom:10px}ion-item.custom-avatar-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]{padding:0;padding-inline-start:0;margin-inline-start:0;align-items:center;display:flex}ion-item.custom-avatar-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]   ion-button[_ngcontent-%COMP%]{width:44px;height:44px;border-radius:50%}ion-item.custom-avatar-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]   ion-button.remove-btn[_ngcontent-%COMP%]{--background: white;margin-right:.5em;color:var(--ion-color-gray-alt)}ion-item.custom-avatar-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]   ion-button.add-btn[_ngcontent-%COMP%]{--background: #edeef3;--background-hover: #e3e5ec;--background-activated: #d9dce4;--color: #6466E9;color:#6466e9}ion-item.custom-avatar-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]   ion-button.recharge-btn[_ngcontent-%COMP%]{--background: #edeef3;--color: #6466E9;color:#6466e9}ion-item.custom-avatar-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]   ion-button[_ngcontent-%COMP%]::part(native){border-radius:50%;box-shadow:none}ion-item.custom-avatar-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]   ion-button[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{color:#6466e9;font-size:20px}ion-item.custom-avatar-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]   ion-button.disabled.isOnCart[_ngcontent-%COMP%]{--background: linear-gradient(262.92deg, #391485 -6.15%, #6466E9 238.72%);--color: #ffffff;color:#fff}ion-item.custom-avatar-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]   ion-button.disabled.isOnCart[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{color:#fff}ion-item.custom-avatar-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]   p[_ngcontent-%COMP%]{margin-top:5px;font-size:11px;text-align:center}ion-item.custom-avatar-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]   ion-spinner[_ngcontent-%COMP%]{margin-right:10px;margin-left:10px}.contacts-list[_ngcontent-%COMP%]{background:transparent}@supports (-webkit-touch-callout: none){@media only screen and (min-device-width: 375px) and (max-device-height: 667px) and (-webkit-device-pixel-ratio: 2){.contacts-list[_ngcontent-%COMP%]{padding-bottom:15vh}}}ion-item.standalone-item[_ngcontent-%COMP%]{--inner-padding-end: 0px;align-items:center;display:flex;position:relative}ion-item.standalone-item[_ngcontent-%COMP%]   h2[_ngcontent-%COMP%]{font-size:16px;font-weight:bold}ion-item.standalone-item[_ngcontent-%COMP%]   p[_ngcontent-%COMP%]{font-size:16px;color:var(--ion-color-gray-alt)}ion-item.standalone-item[_ngcontent-%COMP%]   ion-thumbnail[_ngcontent-%COMP%]   img[_ngcontent-%COMP%]{-o-object-fit:contain;object-fit:contain}ion-item.standalone-item[_ngcontent-%COMP%]::part(native){padding-inline-start:0;background:transparent;height:6em}ion-content[_ngcontent-%COMP%]::part(scroll){padding-bottom:100px}",
                  ],
                })),
                t
              );
            })(),
          },
        ];
      let yt = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = _.oAB({ type: t })),
          (t.ɵinj = _.cJS({ imports: [[r.Bz.forChild(mt)], r.Bz] })),
          t
        );
      })();
      var vt = n(1588),
        bt = n(22522),
        Ct = n(90367),
        ft = n(38378);
      let Tt = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = _.oAB({ type: t })),
          (t.ɵinj = _.cJS({
            imports: [
              [
                i.ez,
                o.u5,
                s.Pc,
                yt,
                m.aw,
                vt.AddContactPageModule,
                bt.D,
                Ct.v,
                ft.l,
              ],
            ],
          })),
          t
        );
      })();
    },
  },
]);
