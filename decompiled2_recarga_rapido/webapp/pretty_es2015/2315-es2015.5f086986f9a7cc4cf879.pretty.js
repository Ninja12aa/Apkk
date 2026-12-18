"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [2315, 9990, 7311],
  {
    18692: function (t, e, n) {
      n.d(e, {
        K: function () {
          return r;
        },
      });
      var i = n(38583),
        s = n(3679),
        o = n(5469),
        a = n(94490),
        c = n(22522),
        l = n(88720);
      let r = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = l.oAB({ type: t })),
          (t.ɵinj = l.cJS({ imports: [[i.ez, s.u5, s.UX, o.aw, a.Pc, c.D]] })),
          t
        );
      })();
    },
    39449: function (t, e, n) {
      n.d(e, {
        S: function () {
          return d;
        },
      });
      var i = n(38583),
        s = n(3679),
        o = n(5469),
        a = n(94490),
        c = n(22522),
        l = n(57311),
        r = n(18692),
        h = n(88720);
      let d = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = h.oAB({ type: t })),
          (t.ɵinj = h.cJS({
            imports: [
              [i.ez, s.u5, s.UX, o.aw, a.Pc, c.D, l.AddCardModalModule, r.K],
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
            return _;
          },
        }));
      var i = n(38583),
        s = n(3679),
        o = n(5469),
        a = n(94490),
        c = n(34481),
        l = n(96750),
        r = n(88720);
      const h = [{ path: "", component: l.l }];
      let d = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = r.oAB({ type: t })),
          (t.ɵinj = r.cJS({ imports: [[c.Bz.forChild(h)], c.Bz] })),
          t
        );
      })();
      var u = n(80680),
        m = n(93319),
        p = n(22522),
        g = n(18692);
      let _ = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = r.oAB({ type: t })),
          (t.ɵinj = r.cJS({
            imports: [[i.ez, s.u5, s.UX, o.aw, a.Pc, d, u.J7, m.UV, p.D, g.K]],
          })),
          t
        );
      })();
    },
    59990: function (t, e, n) {
      (n.r(e),
        n.d(e, {
          AddFundsPageModule: function () {
            return _;
          },
        }));
      var i = n(38583),
        s = n(3679),
        o = n(5469),
        a = n(94490),
        c = n(34481),
        l = n(58393),
        r = n(88720);
      const h = [{ path: "", component: l.n }];
      let d = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = r.oAB({ type: t })),
          (t.ɵinj = r.cJS({ imports: [[c.Bz.forChild(h)], c.Bz] })),
          t
        );
      })();
      var u = n(39449),
        m = n(22522),
        p = n(73814),
        g = n(76373);
      let _ = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = r.oAB({ type: t })),
          (t.ɵinj = r.cJS({
            imports: [
              [
                i.ez,
                s.u5,
                s.UX,
                o.aw,
                a.Pc,
                d,
                u.S,
                m.D,
                p.CardVerificationPageModule,
                g.CardVerification3dsPageModule,
              ],
            ],
          })),
          t
        );
      })();
    },
    2315: function (t, e, n) {
      (n.r(e),
        n.d(e, {
          CallsPageModule: function () {
            return rt;
          },
        }));
      var i = n(38583),
        s = n(3679),
        o = n(5469),
        a = n(94490),
        c = n(34481),
        l = n(97582),
        r = n(43649),
        h = n(39602),
        d = n(85650),
        u = n(59908),
        m = n(68384),
        p = n(65656),
        g = n(58393),
        _ = n(19115),
        C = n(78749),
        v = n(79765),
        f = n(46782),
        y = n(88720),
        b = n(64687),
        S = n(87566),
        T = n(47293),
        Z = n(88270),
        A = n(56046),
        w = n(49736),
        x = n(48129),
        E = n(14005),
        N = n(67208),
        M = n(99656),
        q = n(69930);
      const P = ["clickToCall"];
      function k(t, e) {
        1 & t && y._UZ(0, "ion-spinner", 22);
      }
      function L(t, e) {
        if (1 & t) {
          const t = y.EpF();
          (y.ynx(0),
            y.TgZ(1, "div", 23),
            y.NdJ("click", function () {
              return (y.CHM(t), y.oxw().openAddFundsModal());
            }),
            y.TgZ(2, "span"),
            y._uU(3),
            y.ALo(4, "translate"),
            y.qZA(),
            y.TgZ(5, "span"),
            y._uU(6),
            y.ALo(7, "number"),
            y.qZA(),
            y.qZA(),
            y.TgZ(8, "div", 24),
            y.NdJ("click", function () {
              return (y.CHM(t), y.oxw().openAddFundsModal());
            }),
            y._UZ(9, "ion-icon", 25),
            y.qZA(),
            y.BQk());
        }
        if (2 & t) {
          const t = y.oxw();
          (y.xp6(3),
            y.hij("", y.lcZ(4, 3, "calls_page.balance"), ":"),
            y.xp6(3),
            y.AsE(
              "",
              t.currency_symbol,
              "",
              y.xi3(7, 5, t.balance, "1.2-2"),
              "",
            ));
        }
      }
      function R(t, e) {
        if (1 & t) {
          const t = y.EpF();
          (y.TgZ(0, "app-recent-contacts-slider", 38),
            y.NdJ("contactTap", function (e) {
              return (y.CHM(t), y.oxw(2).onRecentContactTap(e));
            })("clearTap", function () {
              return (y.CHM(t), y.oxw(2).onClearRecentTap());
            }),
            y.qZA());
        }
        if (2 & t) {
          const t = y.oxw(2);
          y.Q6J("contacts", t.recentContacts)("loading", t.recentLoading)(
            "skeletonCount",
            t.recentSkeletonCount,
          )("loadingContact", t.contactToCall)("showClear", !0);
        }
      }
      function J(t, e) {
        (1 & t &&
          (y.TgZ(0, "ion-item", 39),
          y.TgZ(1, "ion-avatar", 40),
          y._UZ(2, "ion-skeleton-text", 41),
          y.qZA(),
          y.TgZ(3, "ion-label"),
          y._UZ(4, "ion-skeleton-text", 42),
          y._UZ(5, "ion-skeleton-text", 43),
          y.qZA(),
          y.TgZ(6, "ion-note", 5),
          y._UZ(7, "ion-skeleton-text", 44),
          y.qZA(),
          y.qZA()),
          2 & t &&
            (y.xp6(2),
            y.Q6J("animated", !0),
            y.xp6(2),
            y.Q6J("animated", !0),
            y.xp6(1),
            y.Q6J("animated", !0),
            y.xp6(2),
            y.Q6J("animated", !0)));
      }
      const F = function (t) {
        return { isNew: t };
      };
      function O(t, e) {
        if (1 & t) {
          const t = y.EpF();
          (y.TgZ(0, "ion-item-sliding", 45),
            y.NdJ("ionDrag", function (e) {
              return (y.CHM(t), y.oxw(2).onDragStart(e));
            }),
            y.TgZ(1, "ion-item", 46),
            y.TgZ(2, "ion-avatar", 47),
            y.TgZ(3, "span", 48),
            y._uU(4),
            y.ALo(5, "flagEmoji"),
            y.qZA(),
            y.qZA(),
            y.TgZ(6, "ion-label"),
            y.TgZ(7, "h2"),
            y._uU(8),
            y.ALo(9, "titleCase"),
            y.qZA(),
            y.TgZ(10, "p"),
            y._uU(11),
            y.qZA(),
            y.qZA(),
            y.TgZ(12, "ion-note", 49),
            y.TgZ(13, "div"),
            y.TgZ(14, "ion-button", 50),
            y.NdJ("click", function () {
              const e = y.CHM(t).$implicit;
              return y.oxw(2).showCallTypeConfirm(e, null);
            }),
            y._UZ(15, "ion-icon", 51),
            y.qZA(),
            y.TgZ(16, "ion-button", 52),
            y._UZ(17, "ion-icon", 53),
            y.qZA(),
            y.qZA(),
            y.qZA(),
            y.qZA(),
            y.TgZ(18, "ion-item-options"),
            y.TgZ(19, "ion-item-option", 54),
            y.TgZ(20, "ion-note", 49),
            y.TgZ(21, "div", 55),
            y.TgZ(22, "ion-button", 56),
            y.NdJ("pointerup", function () {
              const e = y.CHM(t).$implicit,
                n = y.oxw(2);
              return n.contactToCall ? null : n.removeContact(e);
            }),
            y._UZ(23, "ion-icon", 57),
            y.qZA(),
            y.qZA(),
            y.qZA(),
            y.qZA(),
            y.qZA(),
            y.qZA());
        }
        if (2 & t) {
          const t = e.$implicit,
            n = y.oxw(2);
          (y.xp6(1),
            y.Q6J("ngClass", y.VKq(13, F, null == t ? null : t.isNew)),
            y.xp6(3),
            y.Oqu(y.lcZ(5, 9, null == t ? null : t.country_code)),
            y.xp6(4),
            y.Oqu(y.lcZ(9, 11, t.name)),
            y.xp6(3),
            y.AsE("", t.phone_code ? "+" : "", "", t.phone_number, ""),
            y.xp6(3),
            y.MGl("id", "contact_", t.id, ""),
            y.Q6J("hidden", n.contactToCall && n.contactToCall.id == t.id)(
              "disabled",
              n.contactToCall && n.contactToCall.id != t.id,
            ),
            y.xp6(2),
            y.Q6J("hidden", !n.contactToCall || n.contactToCall.id != t.id));
        }
      }
      const I = function () {
        return [1, 2, 3, 4, 5, 6];
      };
      function U(t, e) {
        if (1 & t) {
          const t = y.EpF();
          (y.TgZ(0, "div"),
            y.YNc(1, R, 1, 5, "app-recent-contacts-slider", 26),
            y.TgZ(2, "div", 27),
            y._UZ(3, "div", 28),
            y.TgZ(4, "span", 29),
            y._uU(5),
            y.qZA(),
            y.qZA(),
            y.TgZ(6, "ion-list", 30),
            y.YNc(7, J, 8, 4, "ion-item", 31),
            y.qZA(),
            y.TgZ(8, "ion-list", 32),
            y.YNc(9, O, 24, 15, "ion-item-sliding", 33),
            y.TgZ(10, "a", 34, 35),
            y._uU(12),
            y.ALo(13, "translate"),
            y.qZA(),
            y.qZA(),
            y.TgZ(14, "ion-infinite-scroll", 36),
            y.NdJ("ionInfinite", function (e) {
              return (y.CHM(t), y.oxw().loadMoreContacts(e));
            }),
            y._UZ(15, "ion-infinite-scroll-content", 37),
            y.qZA(),
            y.qZA());
        }
        if (2 & t) {
          const t = y.oxw();
          (y.xp6(1),
            y.Q6J(
              "ngIf",
              !t.searchString && (t.recentLoading || t.recentContacts.length),
            ),
            y.xp6(1),
            y.Q6J("hidden", null == t.contacts || t.contacts.length),
            y.xp6(3),
            y.hij(
              " ",
              t.contactsFull ? t.noContactsFoundTxt : t.noContactsCallTxt,
              " ",
            ),
            y.xp6(1),
            y.Q6J("hidden", null !== t.contacts),
            y.xp6(1),
            y.Q6J("ngForOf", y.DdM(14, I)),
            y.xp6(2),
            y.Q6J("ngForOf", t.contacts)("ngForTrackBy", t.trackByFn),
            y.xp6(1),
            y.Q6J(
              "href",
              t.contactToCall && t.contactToCall.access_number
                ? "tel:" + t.contactToCall.access_number
                : "/#/calls",
              y.LSH,
            )("hidden", !0),
            y.xp6(2),
            y.hij(" ", y.lcZ(13, 12, "calls_page.click_to_call"), " "),
            y.xp6(2),
            y.Q6J("currentLen", t.contacts ? t.contacts.length : 0)(
              "totalLen",
              t.contactsFilteredTotal,
            ));
        }
      }
      function Q(t, e) {
        (1 & t &&
          (y.TgZ(0, "ion-item"),
          y.TgZ(1, "ion-avatar", 1),
          y._UZ(2, "ion-img", 62),
          y.qZA(),
          y.TgZ(3, "ion-label"),
          y.TgZ(4, "div", 63),
          y._UZ(5, "h2"),
          y._UZ(6, "h3"),
          y.qZA(),
          y.qZA(),
          y.TgZ(7, "ion-note", 5),
          y._UZ(8, "div", 64),
          y.qZA(),
          y.qZA()),
          2 & t &&
            (y.xp6(2), y.Q6J("src", "assets/imgs/fake_placeholder.png")));
      }
      function B(t, e) {
        if (
          (1 & t && (y.TgZ(0, "h2"), y._uU(1), y.ALo(2, "titleCase"), y.qZA()),
          2 & t)
        ) {
          const t = y.oxw().$implicit;
          (y.xp6(1), y.Oqu(y.lcZ(2, 1, t.contact_name)));
        }
      }
      function G(t, e) {
        if ((1 & t && (y.TgZ(0, "h2"), y._uU(1), y.qZA()), 2 & t)) {
          const t = y.oxw().$implicit;
          (y.xp6(1), y.hij("+", t.to, ""));
        }
      }
      function Y(t, e) {
        if ((1 & t && (y.TgZ(0, "p"), y._uU(1), y.qZA()), 2 & t)) {
          const t = y.oxw().$implicit;
          (y.xp6(1), y.hij("+", t.to, ""));
        }
      }
      function V(t, e) {
        if (
          (1 & t &&
            (y.TgZ(0, "p", 69),
            y._UZ(1, "ion-icon", 70),
            y._uU(2),
            y.ALo(3, "date"),
            y._UZ(4, "ion-icon", 71),
            y._uU(5),
            y.ALo(6, "number"),
            y.qZA()),
          2 & t)
        ) {
          const t = y.oxw().$implicit;
          (y.xp6(2),
            y.hij(" ", y.xi3(3, 2, t.callTime, "MMM d, h:mm a"), " \xa0 "),
            y.xp6(3),
            y.hij(" ", y.xi3(6, 5, t.talk_min, "1.0-0"), " min "));
        }
      }
      function H(t, e) {
        if (
          (1 & t &&
            (y.TgZ(0, "p", 69),
            y._UZ(1, "ion-icon", 70),
            y._uU(2),
            y.ALo(3, "date"),
            y.ALo(4, "date"),
            y._UZ(5, "br"),
            y._UZ(6, "ion-icon", 71),
            y._uU(7),
            y.ALo(8, "number"),
            y.qZA()),
          2 & t)
        ) {
          const t = y.oxw().$implicit;
          (y.xp6(2),
            y.AsE(
              " ",
              y.xi3(3, 3, t.callTime, "MMM d, yyyy"),
              " ",
              y.xi3(4, 6, t.callTime, "h:mm a"),
              " ",
            ),
            y.xp6(5),
            y.hij(" ", y.xi3(8, 9, t.talk_min, "1.0-0"), " min "));
        }
      }
      function D(t, e) {
        if (1 & t) {
          const t = y.EpF();
          (y.TgZ(0, "ion-button", 72),
            y.NdJ("click", function () {
              y.CHM(t);
              const e = y.oxw().$implicit;
              return y.oxw(2).showCallTypeConfirm(e.contact, e.id);
            }),
            y._UZ(1, "ion-icon", 51),
            y.qZA());
        }
        if (2 & t) {
          const t = y.oxw().$implicit,
            e = y.oxw(2);
          (y.MGl("id", "contact_", t.contact ? t.contact.id : "unknown", ""),
            y.Q6J("disabled", e.contactToCall && t.id != e.recentCallId));
        }
      }
      function j(t, e) {
        1 & t &&
          (y.TgZ(0, "ion-button", 73), y._UZ(1, "ion-icon", 53), y.qZA());
      }
      function $(t, e) {
        if (1 & t) {
          const t = y.EpF();
          (y.TgZ(0, "ion-item-sliding", 45),
            y.NdJ("ionDrag", function (e) {
              return (y.CHM(t), y.oxw(2).onDragStart(e));
            }),
            y.TgZ(1, "ion-item", 65),
            y.TgZ(2, "ion-avatar", 47),
            y.TgZ(3, "span", 48),
            y._uU(4),
            y.ALo(5, "flagEmoji"),
            y.qZA(),
            y.qZA(),
            y.TgZ(6, "ion-label"),
            y.YNc(7, B, 3, 3, "h2", 7),
            y.YNc(8, G, 2, 1, "h2", 7),
            y.YNc(9, Y, 2, 1, "p", 7),
            y.YNc(10, V, 7, 8, "p", 66),
            y.ALo(11, "date"),
            y.YNc(12, H, 9, 12, "p", 66),
            y.ALo(13, "date"),
            y.qZA(),
            y.TgZ(14, "ion-note", 49),
            y.TgZ(15, "div"),
            y.YNc(16, D, 2, 2, "ion-button", 67),
            y.YNc(17, j, 2, 0, "ion-button", 68),
            y.qZA(),
            y.qZA(),
            y.qZA(),
            y.TgZ(18, "ion-item-options"),
            y.TgZ(19, "ion-item-option", 54),
            y.TgZ(20, "ion-note", 49),
            y.TgZ(21, "div"),
            y.TgZ(22, "ion-button", 56),
            y.NdJ("pointerup", function () {
              const e = y.CHM(t).$implicit;
              return y.oxw(2).hideCallHistory(e.id);
            }),
            y._UZ(23, "ion-icon", 57),
            y.qZA(),
            y.qZA(),
            y.qZA(),
            y.qZA(),
            y.qZA(),
            y.qZA());
        }
        if (2 & t) {
          const t = e.$implicit,
            n = y.oxw(2);
          (y.xp6(4),
            y.Oqu(y.lcZ(5, 8, null == t ? null : t.destination)),
            y.xp6(3),
            y.Q6J("ngIf", t.contact_name),
            y.xp6(1),
            y.Q6J("ngIf", !t.contact_name),
            y.xp6(1),
            y.Q6J("ngIf", t.contact_name),
            y.xp6(1),
            y.Q6J("ngIf", y.xi3(11, 10, t.callTime, "yyyy") == n.currentYear),
            y.xp6(2),
            y.Q6J("ngIf", y.xi3(13, 13, t.callTime, "yyyy") != n.currentYear),
            y.xp6(4),
            y.Q6J("ngIf", !n.contactToCall || t.id != n.recentCallId),
            y.xp6(1),
            y.Q6J("ngIf", n.contactToCall && t.id == n.recentCallId));
        }
      }
      const K = function () {
        return [1, 2, 3];
      };
      function z(t, e) {
        if (1 & t) {
          const t = y.EpF();
          (y.TgZ(0, "div"),
            y.TgZ(1, "div", 27),
            y._UZ(2, "div", 58),
            y.TgZ(3, "span", 29),
            y._uU(4),
            y.ALo(5, "translate"),
            y.qZA(),
            y.qZA(),
            y.TgZ(6, "ion-list", 59),
            y.YNc(7, Q, 9, 1, "ion-item", 60),
            y.qZA(),
            y.TgZ(8, "ion-list", 61),
            y.YNc(9, $, 24, 16, "ion-item-sliding", 33),
            y.TgZ(10, "ion-infinite-scroll", 36),
            y.NdJ("ionInfinite", function (e) {
              return (y.CHM(t), y.oxw().loadMoreHistory(e));
            }),
            y._UZ(11, "ion-infinite-scroll-content", 37),
            y.qZA(),
            y.TgZ(12, "a", 34, 35),
            y._uU(14),
            y.ALo(15, "translate"),
            y.qZA(),
            y.qZA(),
            y.qZA());
        }
        if (2 & t) {
          const t = y.oxw();
          (y.xp6(1),
            y.Q6J("hidden", null == t.history || t.history.length),
            y.xp6(3),
            y.hij(" ", y.lcZ(5, 12, "calls_page.dont_have_call_history"), " "),
            y.xp6(2),
            y.Q6J("hidden", null !== t.history),
            y.xp6(1),
            y.Q6J("ngForOf", y.DdM(16, K)),
            y.xp6(1),
            y.Q6J("hidden", null == t.history || !t.history.length),
            y.xp6(1),
            y.Q6J("ngForOf", t.history)("ngForTrackBy", t.trackByFn),
            y.xp6(1),
            y.Q6J("currentLen", t.history ? t.history.length : 0)(
              "totalLen",
              t.historyTotal,
            ),
            y.xp6(2),
            y.Q6J(
              "href",
              t.contactToCall && t.contactToCall.access_number
                ? "tel:" + t.contactToCall.access_number
                : "/#/calls",
              y.LSH,
            )("hidden", !0),
            y.xp6(2),
            y.hij(" ", y.lcZ(15, 14, "calls_page.click_to_call"), " "));
        }
      }
      const W = function (t) {
          return { "header-bg": t };
        },
        { Example: X } = m.Plugins,
        tt = [
          {
            path: "",
            component: (() => {
              class t {
                constructor(t, e, n, i, s, o, a, c, h, d, u, m, p, g) {
                  ((this.navCtrl = t),
                    (this.alertCtrl = e),
                    (this.platform = n),
                    (this.modalCtrl = i),
                    (this.actionSheetCtrl = s),
                    (this.callNumber = o),
                    (this.zone = a),
                    (this.androidPermissions = c),
                    (this._contactService = h),
                    (this._utilsService = d),
                    (this._fundsService = u),
                    (this._callService = m),
                    (this._translate = p),
                    (this._analyticsService = g),
                    (this.currentYear = null),
                    (this.views = {
                      recentCalls: { view: "recentCalls" },
                      contacts: { view: "contacts" },
                    }),
                    (this.currentView = this.views.contacts.view),
                    (this.contacts = null),
                    (this.contactsFull = null),
                    (this.contactsFiltered = []),
                    (this.contactsFilteredTotal = 0),
                    (this.PAGE_SIZE = 10),
                    (this.history = null),
                    (this.historyTotal = -1),
                    (this.balance = null),
                    (this.contactToCall = null),
                    (this.recentCallId = null),
                    (this.userPhoneNumber = null),
                    (this.countryCode = null),
                    (this.currency_symbol = ""),
                    (this.countryList = []),
                    (this.historyLimit = 20),
                    (this.historyOffset = 0),
                    (this.showMore = !0),
                    (this.searchString = ""),
                    (this.phoneNumberUtil = r.PhoneNumberUtil.getInstance()),
                    (this.availableCallingMethods = []),
                    (this.onAddContactSuccess = null),
                    (this.onRefreshBalance = null),
                    (this.onValidatePhoneNumberClose = null),
                    (this.onValidatePhoneNumberSuccess = null),
                    (this.onResumeEvent = null),
                    (this.onBackButtonEvent = null),
                    (this.scrollHeader = !1),
                    (this.emptyContactsAnimation = null),
                    (this.androidOpenedPermissionSettings = !1),
                    (this.recentContacts = []),
                    (this.recentLoading = !1),
                    (this.recentSkeletonCount = 0),
                    (this.RECENT_KEY = "rr_recent_contacts_CALLS"),
                    (this.CONTACTS_CACHE_KEY = "rr_contacts_cache_CALLS"),
                    (this.destroy$ = new v.xQ()),
                    (this.viewLeave$ = new v.xQ()),
                    (this.swipeCheckArmed = !1),
                    this.getTranslations(),
                    (this.currentYear = new Date().getFullYear()),
                    this.loadHistory(),
                    this.loadBalance(),
                    this._utilsService
                      .getConfig(!0)
                      .pipe((0, f.R)(this.destroy$))
                      .subscribe((t) => {
                        ((this.userPhoneNumber = t.userPhoneNumber),
                          (this.countryCode = t.country_code),
                          (this.currency_symbol = t.currency_symbol),
                          (this.countryList = t.all_country_list),
                          (this.availableCallingMethods =
                            t.availableCallingMethods));
                      }),
                    (this.onAddContactSuccess =
                      this._contactService.onAddContactSuccess.subscribe(
                        (t) => {
                          (this._analyticsService.logFirebaseEvent(
                            this._analyticsService.CUSTOM_EVENTS
                              .RR_CALLS_CONTACT_ADDED,
                          ),
                            (!this.contactsFull || !this.contactsFull.length) &&
                              (this._contactService.markSwipeTutorialPending(),
                              (this.swipeCheckArmed = !1)),
                            this.loadContacts(),
                            (this.currentView = this.views.contacts.view),
                            this.loadHistory());
                        },
                      )),
                    (this.onRefreshBalance =
                      this._fundsService.onRefreshBalance.subscribe((t) => {
                        this.loadBalance();
                      })),
                    (this.onValidatePhoneNumberClose =
                      this._callService.onValidatePhoneNumberClose.subscribe(
                        (t) => {
                          this.contactToCall = null;
                        },
                      )),
                    (this.onValidatePhoneNumberSuccess =
                      this._callService.onValidatePhoneNumberSuccess.subscribe(
                        (t) => {
                          ((this.userPhoneNumber = t.userPhoneNumber),
                            this.showCallTypeConfirm(
                              this.contactToCall,
                              this.recentCallId,
                            ),
                            (this.contactToCall = null));
                        },
                      )),
                    this.platform.ready().then(() => {
                      ((this.onResumeEvent = this.platform.resume.subscribe(
                        () => {
                          this.zone.run(() =>
                            (0, l.mG)(this, void 0, void 0, function* () {
                              const t = this;
                              (setTimeout(function () {
                                (t.loadHistory(!0), t.loadBalance());
                              }, 7e3),
                                this.androidOpenedPermissionSettings &&
                                  ((this.androidOpenedPermissionSettings = !1),
                                  (yield this.androidPermissions.checkPermission(
                                    this.androidPermissions.PERMISSION
                                      .RECORD_AUDIO,
                                  )).hasPermission &&
                                    (yield this._utilsService.showSuccessAlert(
                                      this._translate.instant(
                                        "calls_page.mic_permission_granted_msg",
                                      ),
                                      this._translate.instant(
                                        "calls_page.mic_permission_granted_title",
                                      ),
                                    ))));
                            }),
                          );
                        },
                      )),
                        (this.onBackButtonEvent =
                          this.platform.backButton.subscribeWithPriority(
                            1,
                            (t) =>
                              (0, l.mG)(this, void 0, void 0, function* () {
                                this.currentView == this.views.recentCalls.view
                                  ? (this.currentView =
                                      this.views.contacts.view)
                                  : yield this.goToHome();
                              }),
                          )));
                    }));
                }
                ngOnInit() {}
                ionViewWillEnter() {
                  (this.loadContacts(), this.closeSliding());
                }
                ionViewWillLeave() {
                  (this.viewLeave$.next(), (this.swipeCheckArmed = !1));
                }
                ionViewDidEnter() {
                  (this._analyticsService.setFirebaseScreenName(
                    "calls",
                    "CallsPage",
                  ),
                    this._analyticsService.logFirebaseEvent(
                      this._analyticsService.CUSTOM_EVENTS.RR_PAGE_VIEW_CALLS,
                    ),
                    (this.swipeCheckArmed = !0),
                    this.maybeShowSwipeHint());
                }
                ngOnDestroy() {
                  (this.onAddContactSuccess.unsubscribe(),
                    this.onRefreshBalance.unsubscribe(),
                    this.onValidatePhoneNumberClose.unsubscribe(),
                    this.onValidatePhoneNumberSuccess.unsubscribe(),
                    this.onResumeEvent.unsubscribe(),
                    this.onBackButtonEvent.unsubscribe(),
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
                showEmptyCallsAnimation() {
                  setTimeout(function () {
                    lottie.loadAnimation({
                      container: document.getElementById(
                        "empty-calls-animation",
                      ),
                      renderer: "svg",
                      loop: !0,
                      autoplay: !0,
                      path: "../../../assets/animations/empty_calls.json",
                    });
                  }, 100);
                }
                onScroll(t) {
                  this.scrollHeader = t.detail.scrollTop >= d.V;
                }
                loadBalance() {
                  this._fundsService
                    .getBalance()
                    .pipe((0, f.R)(this.viewLeave$))
                    .subscribe((t) => {
                      this.balance = parseFloat(t.balance);
                    });
                }
                loadContacts() {
                  if (!this.contactsFull) {
                    const t = this.loadContactsFromCache();
                    t && t.length
                      ? ((this.contactsFull = t),
                        this.applyContactsView(),
                        this.loadRecentContacts())
                      : this.initRecentSkeleton();
                  }
                  this._contactService
                    .findContacts(
                      { order_by: "name", order_direction: "ASC" },
                      !1,
                    )
                    .pipe((0, f.R)(this.viewLeave$))
                    .subscribe((t) => {
                      ((this.contactsFull = t),
                        this.saveContactsCache(t),
                        this.applyContactsView(),
                        this.loadRecentContacts(),
                        this.showEmptyContactsAnimation(),
                        this.maybeShowSwipeHint());
                    });
                }
                maybeShowSwipeHint() {
                  !this.swipeCheckArmed ||
                    !this.contactsFull ||
                    !this.contactsFull.length ||
                    !this._contactService.shouldShowSwipeTutorial() ||
                    ((this.swipeCheckArmed = !1), this.presentSwipeHintModal());
                }
                presentSwipeHintModal() {
                  return (0, l.mG)(this, void 0, void 0, function* () {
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
                        component: C.t,
                        cssClass: "swipe-hint-modal custom-transparent-modal",
                        backdropDismiss: !1,
                        componentProps: { fakeContacts: e },
                      });
                    (yield n.present(),
                      yield n.onDidDismiss(),
                      this._contactService.markSwipeTutorialShown());
                  });
                }
                applyContactsView() {
                  const t = (this.searchString || "").trim().toLowerCase(),
                    e = this.contactsFull || [];
                  ((this.contactsFiltered = t
                    ? e.filter(
                        (e) =>
                          e.name.toLowerCase().includes(t) ||
                          e.phone_number.toLowerCase().includes(t) ||
                          ("+" + e.phone_number.toLowerCase()).includes(t),
                      )
                    : [...e]),
                    (this.contactsFilteredTotal = this.contactsFiltered.length),
                    (this.contacts = this.contactsFiltered.slice(
                      0,
                      this.PAGE_SIZE,
                    )));
                }
                loadMoreContacts(t) {
                  const e = (
                    this.contactsFiltered.length
                      ? this.contactsFiltered
                      : this.contactsFull || []
                  ).slice(
                    this.contacts.length,
                    this.contacts.length + this.PAGE_SIZE,
                  );
                  ((this.contacts = [...this.contacts, ...e]),
                    t.target.complete());
                }
                removeContact(t) {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    const e = this;
                    yield (yield this.alertCtrl.create({
                      cssClass: "custom-alert",
                      header: this._translate.instant(
                        "calls_page.remove_contact_header",
                      ),
                      message:
                        this._translate.instant(
                          "calls_page.remove_contact_msg_1",
                        ) +
                        t.name +
                        this._translate.instant(
                          "calls_page.remove_contact_msg_2",
                        ),
                      buttons: [
                        {
                          text: this._translate.instant(
                            "calls_page.remove_contact_btn_1",
                          ),
                          cssClass: "custom-alert-cancel-btn",
                          handler: () => {},
                        },
                        {
                          text: this._translate.instant(
                            "calls_page.remove_contact_btn_2",
                          ),
                          cssClass: "custom-alert-accept-btn",
                          handler: () =>
                            (0, l.mG)(this, void 0, void 0, function* () {
                              (yield e._utilsService.showLoading(),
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
                                      e._utilsService.dismissLoading());
                                  },
                                  (t) => {
                                    (e._utilsService.dismissLoading(),
                                      e._utilsService.showErrorAlert(
                                        e._utilsService.messages.GENERAL_ERROR,
                                      ));
                                  },
                                ));
                            }),
                        },
                      ],
                    })).present();
                  });
                }
                segmentChanged(t) {
                  (this.closeSliding(),
                    t.detail.value == this.views.recentCalls.view
                      ? this.loadHistory(!0)
                      : (this.loadContacts(),
                        (this.emptyContactsAnimation = null),
                        this.showEmptyContactsAnimation()));
                }
                loadHistory(t = !1) {
                  (t &&
                    this.historyOffset > 0 &&
                    ((this.historyLimit = 10), (this.historyOffset = 0)),
                    null != this.history &&
                      !this.history.length &&
                      (this.history = null),
                    this._contactService
                      .getCallHistory(this.historyLimit, this.historyOffset)
                      .pipe((0, f.R)(this.viewLeave$))
                      .subscribe((t) => {
                        ((this.history = t.data),
                          (this.historyTotal =
                            "number" == typeof t.total ? t.total : -1),
                          this.history.length >= t.total &&
                            (this.showMore = !1),
                          this.showEmptyCallsAnimation());
                      }));
                }
                loadMoreHistory(t) {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    ((this.historyOffset = this.history.length),
                      this._contactService
                        .getCallHistory(this.historyLimit, this.historyOffset)
                        .pipe((0, f.R)(this.viewLeave$))
                        .subscribe(
                          (e) => {
                            for (let t = 0; t < e.data.length; t++)
                              this.history.push(e.data[t]);
                            ("number" == typeof e.total &&
                              (this.historyTotal = e.total),
                              this.history.length >= e.total &&
                                (this.showMore = !1),
                              t && t.target.complete());
                          },
                          (e) =>
                            (0, l.mG)(this, void 0, void 0, function* () {
                              (t && t.target.complete(),
                                yield this._utilsService.showErrorAlert(
                                  this._utilsService.messages.GENERAL_ERROR,
                                ));
                            }),
                        ));
                  });
                }
                startACall(t, e = !1) {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    const n = this;
                    if (!t)
                      return void (yield this._utilsService.showErrorAlert(
                        this._translate.instant("calls_page.err_msg_1") +
                          this._translate.instant("calls_page.err_msg_2"),
                      ));
                    this.contactToCall = t;
                    let i = { contact_id: t.id, is_wifi_call: e };
                    yield this._utilsService.showLoading();
                    let s = null;
                    try {
                      ((s = yield this._contactService
                        .addDirectDial(i)
                        .toPromise()),
                        this._utilsService.dismissLoading());
                    } catch (o) {
                      (this._utilsService.dismissLoading(),
                        (this.contactToCall = null),
                        yield this._utilsService.showErrorAlert(
                          this._utilsService.messages.GENERAL_ERROR,
                        ));
                    }
                    switch (s.action) {
                      case "SUCCESS":
                        (this.updateContactAccessNumber(s.contact),
                          (this.contactToCall = s.contact));
                        let i = this.clickToCallLink.nativeElement;
                        e
                          ? (this._analyticsService.logFirebaseEvent(
                              this._analyticsService.CUSTOM_EVENTS
                                .RR_CALLS_WIFI_BEGINS,
                            ),
                            this._analyticsService.trackCustomerIoEvent(
                              "call_initiated",
                              {
                                contact_id: t.id,
                                country: t.country_code || "",
                              },
                            ),
                            yield this.openWifiCallModal(t),
                            (n.contactToCall = null))
                          : (this._analyticsService.logFirebaseEvent(
                              this._analyticsService.CUSTOM_EVENTS
                                .RR_CALLS_DID_BEGINS,
                            ),
                            this._analyticsService.trackCustomerIoEvent(
                              "call_initiated",
                              {
                                contact_id: t.id,
                                country: t.country_code || "",
                              },
                            ),
                            this.platform.is("android")
                              ? this.callNumber
                                  .callNumber(
                                    this.contactToCall.access_number,
                                    !0,
                                  )
                                  .then((t) => {
                                    n.contactToCall = null;
                                  })
                                  .catch((t) => {
                                    setTimeout(() => {
                                      (i.click(), (n.contactToCall = null));
                                    });
                                  })
                              : setTimeout(() => {
                                  (i.click(), (n.contactToCall = null));
                                }));
                        break;
                      case "NEED_TO_ADD_FUNDS":
                        ((this.contactToCall = null),
                          this._analyticsService.trackCustomerIoEvent(
                            "insufficient_balance",
                            { action: "call" },
                          ),
                          yield this.presentInsufficientFundsAlert());
                        break;
                      default:
                        ((this.contactToCall = null),
                          yield this._utilsService.showErrorAlert(
                            this._utilsService.messages.GENERAL_ERROR,
                          ));
                    }
                  });
                }
                updateContactAccessNumber(t) {
                  for (let e = 0; e < this.contacts.length; e++)
                    if (this.contacts[e].id === t.id) {
                      ((this.contacts[e].access_number = t.access_number),
                        (this.contacts[e].access_number_intl =
                          t.access_number_intl));
                      break;
                    }
                }
                openValidatePhoneNumberModal() {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    (yield this._utilsService.showLoading(!0),
                      yield (yield this.modalCtrl.create({
                        component: _.l,
                        cssClass: "addFundsModal custom-transparent-modal",
                        componentProps: {
                          data: {
                            countryCode: this.countryCode,
                            canSkipVerification: !0,
                          },
                        },
                      })).present(),
                      yield this._utilsService.dismissLoading());
                  });
                }
                openAddContactModal() {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    (yield this._utilsService.showLoading(!0),
                      yield (yield this.modalCtrl.create({
                        component: p.f,
                        cssClass: "add-card-sheet custom-transparent-modal",
                        componentProps: {
                          modalTitle: this._translate.instant(
                            "calls_page.new_contact_header",
                          ),
                          onlyCountries: [],
                          countryList: this.countryList,
                          isNautaContact: !1,
                          showContinueButton: !1,
                          allowOnlyMobileNumbers: !1,
                          dismissLoadingAfterSave: !0,
                        },
                      })).present(),
                      this.cancelSearch(),
                      yield this._utilsService.dismissLoading(),
                      this.scrollToTop(),
                      this.closeSliding());
                  });
                }
                openAddFundsModal() {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    yield (yield this.modalCtrl.create({
                      component: g.n,
                      cssClass: "addFundsModal custom-transparent-modal",
                      componentProps: { data: {} },
                    })).present();
                  });
                }
                goToSupportChat() {
                  this._utilsService.openSupportChat();
                }
                goToHome() {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    yield this.navCtrl.navigateRoot("home");
                  });
                }
                presentInsufficientFundsAlert() {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    yield (yield this.alertCtrl.create({
                      cssClass: "custom-alert",
                      header: this._translate.instant(
                        "calls_page.funds_header",
                      ),
                      message: this._translate.instant("calls_page.funds_msg"),
                      buttons: [
                        {
                          text: this._translate.instant(
                            "calls_page.funds_btn_1",
                          ),
                          cssClass: "custom-alert-cancel-btn",
                          handler: () => {},
                        },
                        {
                          text: this._translate.instant(
                            "calls_page.funds_btn_2",
                          ),
                          cssClass: "custom-alert-accept-btn",
                          handler: () =>
                            (0, l.mG)(this, void 0, void 0, function* () {
                              yield this.openAddFundsModal();
                            }),
                        },
                      ],
                    })).present();
                  });
                }
                hideCallHistory(t) {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    const e = this;
                    yield (yield this.alertCtrl.create({
                      cssClass: "custom-alert",
                      header: this._translate.instant(
                        "calls_page.hide_call_header",
                      ),
                      message: this._translate.instant(
                        "calls_page.hide_call_msg",
                      ),
                      buttons: [
                        {
                          text: this._translate.instant(
                            "calls_page.hide_call_btn_1",
                          ),
                          cssClass: "custom-alert-cancel-btn",
                          handler: () => {},
                        },
                        {
                          text: this._translate.instant(
                            "calls_page.hide_call_btn_2",
                          ),
                          cssClass: "custom-alert-accept-btn",
                          handler: () =>
                            (0, l.mG)(this, void 0, void 0, function* () {
                              (yield e._utilsService.showLoading(),
                                e._callService.archiveCallHistory(t).subscribe(
                                  (n) => {
                                    (e._utilsService.dismissLoading(),
                                      e.history.forEach((n, i) => {
                                        n.id === t && e.history.splice(i, 1);
                                      }));
                                  },
                                  (t) =>
                                    (0, l.mG)(
                                      this,
                                      void 0,
                                      void 0,
                                      function* () {
                                        (e._utilsService.dismissLoading(),
                                          yield e._utilsService.showErrorAlert(
                                            e._utilsService.messages
                                              .GENERAL_ERROR,
                                          ));
                                      },
                                    ),
                                ));
                            }),
                        },
                      ],
                    })).present();
                  });
                }
                onSearch(t) {
                  ((this.searchString = (t.target.value || "").trim()),
                    this.applyContactsView());
                }
                cancelSearch() {
                  this.searchString.length &&
                    ((this.searchString = ""), this.applyContactsView());
                }
                showCallTypeConfirm(t, e) {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    ((this.recentCallId = e),
                      (this.contactToCall = t),
                      t && this.saveRecentContact(t),
                      (yield this._utilsService.getConfig(!0).toPromise())
                        .isPhoneNumberValidated
                        ? this.availableCallingMethods.length > 1
                          ? ((this.contactToCall = null),
                            yield (yield this.actionSheetCtrl.create({
                              header: this._translate.instant(
                                "calls_page.call_type_header",
                              ),
                              subHeader: this._translate.instant(
                                "calls_page.call_type_subheader",
                              ),
                              mode: "ios",
                              cssClass: "my-custom-class",
                              translucent: !0,
                              animated: !0,
                              buttons: [
                                {
                                  text: this._translate.instant(
                                    "calls_page.call_type_btn_1",
                                  ),
                                  handler: () =>
                                    (0, l.mG)(
                                      this,
                                      void 0,
                                      void 0,
                                      function* () {
                                        this.startACall(t, !1);
                                      },
                                    ),
                                },
                                {
                                  text: this._translate.instant(
                                    "calls_page.call_type_btn_2",
                                  ),
                                  handler: () =>
                                    (0, l.mG)(
                                      this,
                                      void 0,
                                      void 0,
                                      function* () {
                                        this.startACall(t, !0);
                                      },
                                    ),
                                },
                              ],
                            })).present())
                          : this.availableCallingMethods.find(
                                (t) => "wifi" === t,
                              )
                            ? this.startACall(t, !0)
                            : this.startACall(t, !1)
                        : yield this.openValidatePhoneNumberModal(),
                      this.closeSliding());
                  });
                }
                openWifiCallModal(t) {
                  return (0, l.mG)(this, void 0, void 0, function* () {
                    const e = yield this.modalCtrl.create({
                        component: h.u,
                        componentProps: {
                          userPhoneNumber: this.userPhoneNumber,
                          contact: t,
                        },
                        id: "WifiCallPage",
                      }),
                      n = yield this.alertCtrl.create({
                        header: this._translate.instant(
                          "calls_page.mic_permission_alert_title",
                        ),
                        message: this.platform.is("android")
                          ? this._translate.instant(
                              "calls_page.mic_permission_alert_msg_android",
                            )
                          : this._translate.instant(
                              "calls_page.mic_permission_alert_msg_ios",
                            ),
                        cssClass: "custom-alert",
                        buttons: [
                          {
                            text: this._translate.instant(
                              "calls_page.mic_permission_alert_btn_cancel",
                            ),
                            cssClass: "custom-alert-cancel-btn",
                            handler: () => {},
                          },
                          {
                            text: this._translate.instant(
                              "calls_page.mic_permission_alert_btn_settings",
                            ),
                            cssClass: "custom-alert-accept-btn",
                            handler: () =>
                              (0, l.mG)(this, void 0, void 0, function* () {
                                this.platform.is("android")
                                  ? ((this.androidOpenedPermissionSettings =
                                      !0),
                                    yield u.QR.openAndroid({
                                      option: u.ux.ApplicationDetails,
                                    }))
                                  : yield u.QR.openIOS({ option: u.$$.App });
                              }),
                          },
                        ],
                      });
                    if (this.platform.is("android"))
                      try {
                        (yield this.androidPermissions.checkPermission(
                          this.androidPermissions.PERMISSION.RECORD_AUDIO,
                        )).hasPermission ||
                        (yield this.androidPermissions.requestPermission(
                          this.androidPermissions.PERMISSION.RECORD_AUDIO,
                        )).hasPermission
                          ? yield e.present()
                          : yield n.present();
                      } catch (i) {
                        yield this._utilsService.showErrorAlert(
                          this._translate.instant(
                            "calls_page.mic_permission_error",
                          ),
                        );
                      }
                    else
                      try {
                        (yield X.checkRecordPermission()).granted
                          ? yield e.present()
                          : yield n.present();
                      } catch (i) {
                        yield this._utilsService.showErrorAlert(
                          this._translate.instant(
                            "calls_page.mic_permission_error",
                          ),
                        );
                      }
                  });
                }
                getTranslations() {
                  (this._translate
                    .get("calls_page.no_contacts_to_call")
                    .pipe((0, f.R)(this.destroy$))
                    .subscribe((t) => (this.noContactsCallTxt = t)),
                    this._translate
                      .get("calls_page.no_contacts_found")
                      .pipe((0, f.R)(this.destroy$))
                      .subscribe((t) => (this.noContactsFoundTxt = t)));
                }
                getFlagEmoji(t) {
                  return this._utilsService.getFlagEmoji(t);
                }
                trackByFn(t, e) {
                  return e.id;
                }
                scrollToTop(t = 400) {
                  setTimeout(
                    () =>
                      (0, l.mG)(this, void 0, void 0, function* () {
                        this.content.scrollToTop &&
                          (yield this.content.scrollToTop(300));
                      }),
                    t,
                  );
                }
                onDragStart(t) {
                  const e = t.detail.ratio,
                    n = t.target.querySelector("ion-item"),
                    i = e > 0.5 ? Math.max(0.5, 1 - (e - 0.5)) : 1;
                  (1 !== i && (n.style.pointerEvents = "visible"),
                    i > 0.7
                      ? ((n.parentElement.querySelector(
                          ".remove-btn",
                        ).style.visibility = "hidden"),
                        (n.parentElement.querySelector(
                          ".btn-remove-text",
                        ).style.visibility = "hidden"))
                      : ((n.parentElement.querySelector(
                          ".remove-btn",
                        ).style.visibility = "visible"),
                        (n.parentElement.querySelector(
                          ".btn-remove-text",
                        ).style.visibility = "visible")));
                }
                closeSliding() {
                  var t;
                  null ===
                    (t = document.querySelectorAll(".contact_item")[0]) ||
                    void 0 === t ||
                    t.parentElement.closeOpened();
                }
                saveRecentContact(t) {
                  try {
                    let e = JSON.parse(
                      localStorage.getItem(this.RECENT_KEY) || "[]",
                    );
                    ((e = e.filter((e) => e.phone_number !== t.phone_number)),
                      e.unshift({
                        id: t.id,
                        name: t.name,
                        phone_number: t.phone_number,
                        country_code: t.country_code,
                        phone_code: t.phone_code,
                      }),
                      e.length > 8 && (e = e.slice(0, 8)),
                      localStorage.setItem(this.RECENT_KEY, JSON.stringify(e)));
                  } catch (e) {}
                }
                loadRecentContacts() {
                  try {
                    const t = JSON.parse(
                      localStorage.getItem(this.RECENT_KEY) || "[]",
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
                      localStorage.getItem(this.RECENT_KEY) || "[]",
                    );
                    ((this.recentSkeletonCount = t.length),
                      (this.recentLoading = t.length > 0));
                  } catch (t) {
                    ((this.recentSkeletonCount = 0), (this.recentLoading = !1));
                  }
                }
                removeFromRecentContacts(t) {
                  try {
                    let e = JSON.parse(
                      localStorage.getItem(this.RECENT_KEY) || "[]",
                    );
                    ((e = e.filter((e) => e.phone_number !== t.phone_number)),
                      localStorage.setItem(this.RECENT_KEY, JSON.stringify(e)));
                  } catch (e) {}
                  this.recentContacts = this.recentContacts.filter(
                    (e) => e.phone_number !== t.phone_number,
                  );
                }
                onRecentContactTap(t) {
                  this.contactToCall || this.showCallTypeConfirm(t, null);
                }
                onClearRecentTap() {
                  return (0, l.mG)(this, void 0, void 0, function* () {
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
                            "calls_page.remove_contact_btn_1",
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
                    localStorage.removeItem(this.RECENT_KEY);
                  } catch (t) {}
                  this.recentContacts = [];
                }
                saveContactsCache(t) {
                  try {
                    localStorage.setItem(
                      this.CONTACTS_CACHE_KEY,
                      JSON.stringify(t),
                    );
                  } catch (e) {}
                }
                loadContactsFromCache() {
                  try {
                    const t = localStorage.getItem(this.CONTACTS_CACHE_KEY);
                    return t ? JSON.parse(t) : null;
                  } catch (t) {
                    return null;
                  }
                }
              }
              return (
                (t.ɵfac = function (e) {
                  return new (e || t)(
                    y.Y36(a.SH),
                    y.Y36(a.Br),
                    y.Y36(a.t4),
                    y.Y36(a.IN),
                    y.Y36(a.BX),
                    y.Y36(b.X),
                    y.Y36(y.R0b),
                    y.Y36(S.r),
                    y.Y36(T.y),
                    y.Y36(Z.F),
                    y.Y36(A.B),
                    y.Y36(w.M),
                    y.Y36(o.sK),
                    y.Y36(x.y),
                  );
                }),
                (t.ɵcmp = y.Xpm({
                  type: t,
                  selectors: [["app-calls"]],
                  viewQuery: function (t, e) {
                    if (
                      (1 & t && (y.Gf(P, 5), y.Gf(a.ju, 5), y.Gf(a.W2, 5)),
                      2 & t)
                    ) {
                      let t;
                      (y.iGM((t = y.CRH())) && (e.clickToCallLink = t.first),
                        y.iGM((t = y.CRH())) && (e.infiniteScroll = t.first),
                        y.iGM((t = y.CRH())) && (e.content = t.first));
                    }
                  },
                  decls: 34,
                  vars: 35,
                  consts: [
                    [3, "ngClass"],
                    ["slot", "start"],
                    ["menu", "main-content", 1, "menu-btn"],
                    ["src", "assets/imgs/menu_outline.svg"],
                    [2, "padding", "0px"],
                    ["slot", "end"],
                    ["name", "bubbles", "color", "light", 4, "ngIf"],
                    [4, "ngIf"],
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
                      "placeholder",
                      "disabled",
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
                    [1, "switchCurrentView", 3, "ngSwitch"],
                    [4, "ngSwitchCase"],
                    [3, "hidden"],
                    [
                      1,
                      "add-contact",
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
                    ["name", "bubbles", "color", "light"],
                    [1, "balance-btn", 3, "click"],
                    [1, "balance-icon", 3, "click"],
                    ["name", "add-circle", "color", "primary", "slot", "end"],
                    [
                      "loadingKey",
                      "id",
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
                    [3, "href", "hidden"],
                    ["clickToCall", ""],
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
                    [
                      "loadingKey",
                      "id",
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
                    ["slot", "end", 1, "end-btn-container"],
                    [1, "add-btn", 3, "id", "hidden", "disabled", "click"],
                    ["src", "assets/imgs/call.svg"],
                    [1, "add-btn", 3, "hidden"],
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
                    [1, "remove-btn", 3, "pointerup"],
                    ["src", "assets/imgs/trash_action.svg"],
                    ["id", "empty-calls-animation", 1, "no-results-animation"],
                    [1, "fake-avatar-list", 3, "hidden"],
                    [4, "ngFor", "ngForOf"],
                    [1, "contacts-list", 3, "hidden"],
                    [3, "src"],
                    [1, "fake-avatar-item"],
                    [1, "fake-btn"],
                    ["lines", "none", 1, "custom-avatar-item", "contact_item"],
                    ["class", "datetime", 4, "ngIf"],
                    [
                      "class",
                      "add-btn",
                      3,
                      "id",
                      "disabled",
                      "click",
                      4,
                      "ngIf",
                    ],
                    ["class", "add-btn", 4, "ngIf"],
                    [1, "datetime"],
                    ["name", "calendar-outline"],
                    ["name", "time-outline"],
                    [1, "add-btn", 3, "id", "disabled", "click"],
                    [1, "add-btn"],
                  ],
                  template: function (t, e) {
                    (1 & t &&
                      (y.TgZ(0, "ion-header", 0),
                      y.TgZ(1, "ion-toolbar"),
                      y.TgZ(2, "ion-buttons", 1),
                      y.TgZ(3, "ion-menu-button", 2),
                      y._UZ(4, "ion-icon", 3),
                      y.qZA(),
                      y.qZA(),
                      y.TgZ(5, "ion-title", 4),
                      y._uU(6),
                      y.ALo(7, "translate"),
                      y.qZA(),
                      y.TgZ(8, "ion-buttons", 5),
                      y.YNc(9, k, 1, 0, "ion-spinner", 6),
                      y.YNc(10, L, 10, 8, "ng-container", 7),
                      y.qZA(),
                      y.qZA(),
                      y.TgZ(11, "ion-toolbar", 8),
                      y.TgZ(12, "ion-col", 9),
                      y.TgZ(13, "div", 10),
                      y.TgZ(14, "button", 11),
                      y.NdJ("click", function () {
                        return (
                          (e.currentView = e.views.contacts.view),
                          e.segmentChanged({
                            detail: { value: e.views.contacts.view },
                          })
                        );
                      }),
                      y._uU(15),
                      y.ALo(16, "translate"),
                      y.qZA(),
                      y.TgZ(17, "button", 11),
                      y.NdJ("click", function () {
                        return (
                          (e.currentView = e.views.recentCalls.view),
                          e.segmentChanged({
                            detail: { value: e.views.recentCalls.view },
                          })
                        );
                      }),
                      y._uU(18),
                      y.ALo(19, "translate"),
                      y.qZA(),
                      y.qZA(),
                      y.qZA(),
                      y.qZA(),
                      y.TgZ(20, "ion-toolbar", 12),
                      y.TgZ(21, "ion-searchbar", 13),
                      y.NdJ("ngModelChange", function (t) {
                        return (e.searchString = t);
                      })("ionInput", function (t) {
                        return e.onSearch(t);
                      })("ionClear", function () {
                        return e.cancelSearch();
                      }),
                      y.ALo(22, "translate"),
                      y.qZA(),
                      y.qZA(),
                      y.qZA(),
                      y.TgZ(23, "ion-content", 14),
                      y.NdJ("ionScroll", function (t) {
                        return e.onScroll(t);
                      }),
                      y.TgZ(24, "div", 15),
                      y.YNc(25, U, 16, 15, "div", 16),
                      y.YNc(26, z, 16, 17, "div", 16),
                      y.qZA(),
                      y.qZA(),
                      y.TgZ(27, "ion-footer", 17),
                      y.TgZ(28, "ion-button", 18),
                      y.NdJ("click", function () {
                        return e.openAddContactModal();
                      }),
                      y._uU(29),
                      y.ALo(30, "translate"),
                      y.qZA(),
                      y.qZA(),
                      y.TgZ(31, "ion-fab", 19),
                      y.TgZ(32, "ion-fab-button", 20),
                      y.NdJ("click", function () {
                        return e.goToSupportChat();
                      }),
                      y._UZ(33, "img", 21),
                      y.qZA(),
                      y.qZA()),
                      2 & t &&
                        (y.Q6J("ngClass", y.VKq(33, W, e.scrollHeader)),
                        y.xp6(6),
                        y.hij(" ", y.lcZ(7, 23, "calls_page.calls"), " "),
                        y.xp6(3),
                        y.Q6J("ngIf", null === e.balance),
                        y.xp6(1),
                        y.Q6J("ngIf", null !== e.balance),
                        y.xp6(3),
                        y.Udp(
                          "--seg-x",
                          e.currentView === e.views.recentCalls.view
                            ? "100%"
                            : "0%",
                        ),
                        y.xp6(1),
                        y.ekj(
                          "active",
                          e.currentView === e.views.contacts.view,
                        ),
                        y.xp6(1),
                        y.hij(" ", y.lcZ(16, 25, "calls_page.contacts"), " "),
                        y.xp6(2),
                        y.ekj(
                          "active",
                          e.currentView === e.views.recentCalls.view,
                        ),
                        y.xp6(1),
                        y.hij(" ", y.lcZ(19, 27, "calls_page.recent"), " "),
                        y.xp6(2),
                        y.Q6J(
                          "hidden",
                          e.currentView !== e.views.contacts.view,
                        ),
                        y.xp6(1),
                        y.Q6J("ngModel", e.searchString)(
                          "placeholder",
                          y.lcZ(22, 29, "calls_page.search_contact"),
                        )(
                          "disabled",
                          null == e.contacts ||
                            (0 == e.contacts.length &&
                              0 == e.contactsFull.length),
                        ),
                        y.xp6(2),
                        y.Q6J("scrollEvents", !0),
                        y.xp6(1),
                        y.Q6J("ngSwitch", e.currentView),
                        y.xp6(1),
                        y.Q6J("ngSwitchCase", e.views.contacts.view),
                        y.xp6(1),
                        y.Q6J("ngSwitchCase", e.views.recentCalls.view),
                        y.xp6(1),
                        y.Q6J("hidden", null == e.contacts),
                        y.xp6(1),
                        y.Q6J("disabled", e.contactToCall),
                        y.xp6(1),
                        y.hij(
                          " ",
                          y.lcZ(30, 31, "calls_page.new_contact"),
                          " ",
                        )));
                  },
                  directives: [
                    a.Gu,
                    i.mk,
                    a.sr,
                    a.Sm,
                    a.fG,
                    a.gu,
                    a.wd,
                    i.O5,
                    a.wI,
                    a.VI,
                    a.j9,
                    s.JJ,
                    s.On,
                    a.W2,
                    i.RF,
                    i.n9,
                    a.fr,
                    a.YG,
                    a.IJ,
                    a.W4,
                    a.PQ,
                    a.q_,
                    i.sg,
                    a.ju,
                    E.M,
                    a.MB,
                    N.g,
                    a.Ie,
                    a.BJ,
                    a.CK,
                    a.Q$,
                    a.uN,
                    a.td,
                    a.IK,
                    a.u8,
                    a.Xz,
                  ],
                  pipes: [o.X$, i.JJ, M.W, q.r, i.uU],
                  styles: [
                    "ion-header[_ngcontent-%COMP%]   .toolbar-title-default[_ngcontent-%COMP%]{--min-height: 70px}ion-header[_ngcontent-%COMP%]   .custom-toolbar-searchbar[_ngcontent-%COMP%]{padding-right:0;padding-left:0;padding-top:0}ion-content[_ngcontent-%COMP%]{--padding-top: 0px}[_nghost-%COMP%]     app-recent-contacts-slider .recent-contacts-section{padding:25px 0 5px}.contacts-list[_ngcontent-%COMP%]{background:transparent}ion-item.custom-avatar-item[_ngcontent-%COMP%]{--inner-padding-end: 0px;--min-height: 0;align-items:center;display:flex;position:relative}ion-item.custom-avatar-item[_ngcontent-%COMP%]   p.datetime[_ngcontent-%COMP%]{font-size:11px!important}ion-item.custom-avatar-item[_ngcontent-%COMP%]::part(native){padding-inline-start:0;background:transparent;height:auto;min-height:0;padding-top:10px;padding-bottom:10px}ion-item.custom-avatar-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]{padding:0;padding-inline-start:0;margin-inline-start:0;align-items:center;display:flex}ion-item.custom-avatar-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]   p[_ngcontent-%COMP%]{margin-top:5px;font-size:11px;text-align:center}ion-item.custom-avatar-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]   ion-spinner[_ngcontent-%COMP%]{margin-right:10px;margin-left:10px}.segment-toolbar[_ngcontent-%COMP%]{--min-height: 54px;margin-bottom:12px}ion-content[_ngcontent-%COMP%]::part(scroll){padding-bottom:100px}",
                  ],
                })),
                t
              );
            })(),
          },
        ];
      let et = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = y.oAB({ type: t })),
          (t.ɵinj = y.cJS({ imports: [[c.Bz.forChild(tt)], c.Bz] })),
          t
        );
      })();
      var nt = n(98894),
        it = n(22522),
        st = n(59990),
        ot = n(73464),
        at = n(1588),
        ct = n(90367),
        lt = n(38378);
      let rt = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = y.oAB({ type: t })),
          (t.ɵinj = y.cJS({
            imports: [
              [
                i.ez,
                s.u5,
                s.UX,
                o.aw,
                a.Pc,
                et,
                nt.ValidatePhoneNumberPageModule,
                it.D,
                st.AddFundsPageModule,
                ot.WifiCallPageModule,
                at.AddContactPageModule,
                ct.v,
                lt.l,
              ],
            ],
          })),
          t
        );
      })();
    },
  },
]);
