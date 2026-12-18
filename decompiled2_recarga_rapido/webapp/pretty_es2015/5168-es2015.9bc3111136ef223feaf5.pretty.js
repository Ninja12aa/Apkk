"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [5168],
  {
    85168: function (n, e, t) {
      (t.r(e),
        t.d(e, {
          ExperiencesBookingsPageModule: function () {
            return q;
          },
        }));
      var o = t(38583),
        r = t(3679),
        a = t(94490),
        i = t(5469),
        c = t(34481),
        p = t(88720),
        g = t(34486),
        d = t(72660);
      function l(n, e) {
        1 & n && p._UZ(0, "ion-icon", 34);
      }
      function s(n, e) {
        1 & n && p._UZ(0, "ion-icon", 35);
      }
      function x(n, e) {
        1 & n && p._UZ(0, "ion-icon", 36);
      }
      function _(n, e) {
        (1 & n && (p.TgZ(0, "span"), p._uU(1), p.ALo(2, "translate"), p.qZA()),
          2 & n &&
            (p.xp6(1), p.Oqu(p.lcZ(2, 1, "experiences_page.status_upcoming"))));
      }
      function f(n, e) {
        (1 & n && (p.TgZ(0, "span"), p._uU(1), p.ALo(2, "translate"), p.qZA()),
          2 & n &&
            (p.xp6(1),
            p.Oqu(p.lcZ(2, 1, "experiences_page.status_completed"))));
      }
      function u(n, e) {
        (1 & n && (p.TgZ(0, "span"), p._uU(1), p.ALo(2, "translate"), p.qZA()),
          2 & n &&
            (p.xp6(1),
            p.Oqu(p.lcZ(2, 1, "experiences_page.status_cancelled"))));
      }
      function b(n, e) {
        if (1 & n) {
          const n = p.EpF();
          (p.TgZ(0, "article", 15),
            p.NdJ("click", function () {
              const e = p.CHM(n).$implicit;
              return p.oxw(2).goToDetail(e.ref);
            }),
            p.TgZ(1, "div", 16),
            p._UZ(2, "ion-icon", 17),
            p.qZA(),
            p.TgZ(3, "div", 18),
            p.TgZ(4, "div", 19),
            p.TgZ(5, "span", 20),
            p.YNc(6, l, 1, 0, "ion-icon", 21),
            p.YNc(7, s, 1, 0, "ion-icon", 22),
            p.YNc(8, x, 1, 0, "ion-icon", 23),
            p.YNc(9, _, 3, 3, "span", 24),
            p.YNc(10, f, 3, 3, "span", 24),
            p.YNc(11, u, 3, 3, "span", 24),
            p.qZA(),
            p.qZA(),
            p.TgZ(12, "h3", 25),
            p._uU(13),
            p.qZA(),
            p.TgZ(14, "p", 26),
            p._UZ(15, "ion-icon", 27),
            p._uU(16),
            p.qZA(),
            p.TgZ(17, "div", 28),
            p.TgZ(18, "span", 29),
            p._UZ(19, "ion-icon", 7),
            p._uU(20),
            p.ALo(21, "date"),
            p.qZA(),
            p.TgZ(22, "span", 29),
            p._UZ(23, "ion-icon", 30),
            p._uU(24),
            p.qZA(),
            p.qZA(),
            p.TgZ(25, "div", 31),
            p.TgZ(26, "span", 32),
            p._uU(27),
            p.qZA(),
            p.TgZ(28, "span", 33),
            p._uU(29),
            p.ALo(30, "number"),
            p.qZA(),
            p.qZA(),
            p.qZA(),
            p.qZA());
        }
        if (2 & n) {
          const n = e.$implicit,
            t = p.oxw(2);
          (p.uIk("data-status", n.status),
            p.xp6(1),
            p.uIk("data-gradient", n.gradient),
            p.xp6(4),
            p.uIk("data-status", n.status),
            p.xp6(1),
            p.Q6J("ngIf", "upcoming" === n.status),
            p.xp6(1),
            p.Q6J("ngIf", "completed" === n.status),
            p.xp6(1),
            p.Q6J("ngIf", "cancelled" === n.status),
            p.xp6(1),
            p.Q6J("ngIf", "upcoming" === n.status),
            p.xp6(1),
            p.Q6J("ngIf", "completed" === n.status),
            p.xp6(1),
            p.Q6J("ngIf", "cancelled" === n.status),
            p.xp6(2),
            p.Oqu(n.productTitle),
            p.xp6(3),
            p.Oqu(n.destination),
            p.xp6(4),
            p.AsE(
              "",
              p.xi3(21, 17, n.travelDate, "dd MMM yyyy"),
              " \xb7 ",
              t.fmtTime(n.travelTime),
              "",
            ),
            p.xp6(4),
            p.Oqu(t.paxCount(n)),
            p.xp6(3),
            p.Oqu(n.voucherCode),
            p.xp6(2),
            p.AsE("$", p.xi3(30, 20, n.total, "1.2-2"), " ", n.currency, ""));
        }
      }
      function m(n, e) {
        if (
          (1 & n &&
            (p.TgZ(0, "section", 13),
            p.YNc(1, b, 31, 23, "article", 14),
            p.qZA()),
          2 & n)
        ) {
          const n = p.oxw();
          (p.xp6(1),
            p.Q6J("ngForOf", n.filteredBookings)("ngForTrackBy", n.trackByRef));
        }
      }
      function k(n, e) {
        (1 & n && (p.TgZ(0, "span"), p._uU(1), p.ALo(2, "translate"), p.qZA()),
          2 & n &&
            (p.xp6(1),
            p.Oqu(
              p.lcZ(2, 1, "experiences_page.bookings_empty_upcoming_title"),
            )));
      }
      function h(n, e) {
        (1 & n && (p.TgZ(0, "span"), p._uU(1), p.ALo(2, "translate"), p.qZA()),
          2 & n &&
            (p.xp6(1),
            p.Oqu(
              p.lcZ(2, 1, "experiences_page.bookings_empty_completed_title"),
            )));
      }
      function v(n, e) {
        (1 & n && (p.TgZ(0, "span"), p._uU(1), p.ALo(2, "translate"), p.qZA()),
          2 & n &&
            (p.xp6(1),
            p.Oqu(
              p.lcZ(2, 1, "experiences_page.bookings_empty_cancelled_title"),
            )));
      }
      function O(n, e) {
        (1 & n && (p.TgZ(0, "span"), p._uU(1), p.ALo(2, "translate"), p.qZA()),
          2 & n &&
            (p.xp6(1),
            p.Oqu(p.lcZ(2, 1, "experiences_page.bookings_empty_all_title"))));
      }
      function y(n, e) {
        (1 & n && (p.TgZ(0, "span"), p._uU(1), p.ALo(2, "translate"), p.qZA()),
          2 & n &&
            (p.xp6(1),
            p.Oqu(
              p.lcZ(2, 1, "experiences_page.bookings_empty_upcoming_message"),
            )));
      }
      function C(n, e) {
        (1 & n && (p.TgZ(0, "span"), p._uU(1), p.ALo(2, "translate"), p.qZA()),
          2 & n &&
            (p.xp6(1),
            p.Oqu(
              p.lcZ(2, 1, "experiences_page.bookings_empty_completed_message"),
            )));
      }
      function M(n, e) {
        (1 & n && (p.TgZ(0, "span"), p._uU(1), p.ALo(2, "translate"), p.qZA()),
          2 & n &&
            (p.xp6(1),
            p.Oqu(
              p.lcZ(2, 1, "experiences_page.bookings_empty_cancelled_message"),
            )));
      }
      function P(n, e) {
        (1 & n && (p.TgZ(0, "span"), p._uU(1), p.ALo(2, "translate"), p.qZA()),
          2 & n &&
            (p.xp6(1),
            p.Oqu(p.lcZ(2, 1, "experiences_page.bookings_empty_all_message"))));
      }
      function w(n, e) {
        if (1 & n) {
          const n = p.EpF();
          (p.TgZ(0, "div", 37),
            p.TgZ(1, "div", 38),
            p._UZ(2, "ion-icon", 39),
            p.qZA(),
            p.TgZ(3, "h3", 40),
            p.ynx(4, 41),
            p.YNc(5, k, 3, 3, "span", 42),
            p.YNc(6, h, 3, 3, "span", 42),
            p.YNc(7, v, 3, 3, "span", 42),
            p.YNc(8, O, 3, 3, "span", 43),
            p.BQk(),
            p.qZA(),
            p.TgZ(9, "p", 44),
            p.ynx(10, 41),
            p.YNc(11, y, 3, 3, "span", 42),
            p.YNc(12, C, 3, 3, "span", 42),
            p.YNc(13, M, 3, 3, "span", 42),
            p.YNc(14, P, 3, 3, "span", 43),
            p.BQk(),
            p.qZA(),
            p.TgZ(15, "button", 45),
            p.NdJ("click", function () {
              return (p.CHM(n), p.oxw().goExplore());
            }),
            p._uU(16),
            p.ALo(17, "translate"),
            p._UZ(18, "ion-icon", 46),
            p.qZA(),
            p.qZA());
        }
        if (2 & n) {
          const n = p.oxw();
          (p.xp6(4),
            p.Q6J("ngSwitch", n.currentFilter),
            p.xp6(1),
            p.Q6J("ngSwitchCase", "upcoming"),
            p.xp6(1),
            p.Q6J("ngSwitchCase", "completed"),
            p.xp6(1),
            p.Q6J("ngSwitchCase", "cancelled"),
            p.xp6(3),
            p.Q6J("ngSwitch", n.currentFilter),
            p.xp6(1),
            p.Q6J("ngSwitchCase", "upcoming"),
            p.xp6(1),
            p.Q6J("ngSwitchCase", "completed"),
            p.xp6(1),
            p.Q6J("ngSwitchCase", "cancelled"),
            p.xp6(3),
            p.hij(
              " ",
              p.lcZ(17, 9, "experiences_page.bookings_empty_cta"),
              " ",
            ));
        }
      }
      const Z = [
        {
          path: "",
          component: (() => {
            class n {
              constructor(n, e, t) {
                ((this._experiences = n),
                  (this.navCtrl = e),
                  (this.cdr = t),
                  (this.allBookings = []),
                  (this.filteredBookings = []),
                  (this.currentFilter = "all"));
              }
              ngOnInit() {
                this._experiences.getBookings(50, 0).subscribe((n) => {
                  ((this.allBookings = n),
                    this.applyFilter(this.currentFilter));
                });
              }
              applyFilter(n) {
                ((this.currentFilter = n),
                  (this.filteredBookings =
                    "all" === n
                      ? this.allBookings
                      : this.allBookings.filter((e) => e.status === n)),
                  this.cdr.markForCheck());
              }
              fmtTime(n) {
                return this._experiences.formatTime12h(n);
              }
              goToDetail(n) {
                this.navCtrl.navigateForward(
                  `/experiences-booking-detail/${n}`,
                );
              }
              goExplore() {
                this.navCtrl.navigateRoot("/experiences-home");
              }
              paxCount(n) {
                var e, t, o;
                return (
                  ((null === (e = n.pax) || void 0 === e ? void 0 : e.adult) ||
                    0) +
                  ((null === (t = n.pax) || void 0 === t ? void 0 : t.child) ||
                    0) +
                  ((null === (o = n.pax) || void 0 === o ? void 0 : o.infant) ||
                    0)
                );
              }
              trackByRef(n, e) {
                return e.ref;
              }
            }
            return (
              (n.ɵfac = function (e) {
                return new (e || n)(p.Y36(g.D), p.Y36(a.SH), p.Y36(p.sBO));
              }),
              (n.ɵcmp = p.Xpm({
                type: n,
                selectors: [["app-experiences-bookings"]],
                decls: 33,
                vars: 26,
                consts: [
                  [1, "ion-no-border"],
                  ["slot", "start"],
                  ["autoHide", "false"],
                  [1, "exp-bookings-content"],
                  [1, "exp-bookings__filters"],
                  [
                    "type",
                    "button",
                    1,
                    "exp-bookings__filter-chip",
                    3,
                    "click",
                  ],
                  [1, "exp-bookings__filter-count"],
                  ["name", "calendar-outline"],
                  ["name", "checkmark-circle-outline"],
                  ["name", "close-circle-outline"],
                  ["class", "exp-bookings__list", 4, "ngIf"],
                  ["class", "exp-bookings__empty", 4, "ngIf"],
                  ["active", "bookings"],
                  [1, "exp-bookings__list"],
                  [
                    "class",
                    "exp-booking-card",
                    3,
                    "click",
                    4,
                    "ngFor",
                    "ngForOf",
                    "ngForTrackBy",
                  ],
                  [1, "exp-booking-card", 3, "click"],
                  [1, "exp-booking-card__media"],
                  ["name", "image"],
                  [1, "exp-booking-card__body"],
                  [1, "exp-booking-card__header"],
                  [1, "exp-booking-card__status"],
                  ["name", "time", 4, "ngIf"],
                  ["name", "checkmark-circle", 4, "ngIf"],
                  ["name", "close-circle", 4, "ngIf"],
                  [4, "ngIf"],
                  [1, "exp-booking-card__title"],
                  [1, "exp-booking-card__destination"],
                  ["name", "location-outline"],
                  [1, "exp-booking-card__meta"],
                  [1, "exp-booking-card__meta-item"],
                  ["name", "people-outline"],
                  [1, "exp-booking-card__footer"],
                  [1, "exp-booking-card__ref"],
                  [1, "exp-booking-card__total"],
                  ["name", "time"],
                  ["name", "checkmark-circle"],
                  ["name", "close-circle"],
                  [1, "exp-bookings__empty"],
                  [1, "exp-bookings__empty-icon"],
                  ["name", "ticket-outline"],
                  [1, "exp-bookings__empty-title"],
                  [3, "ngSwitch"],
                  [4, "ngSwitchCase"],
                  [4, "ngSwitchDefault"],
                  [1, "exp-bookings__empty-message"],
                  ["type", "button", 1, "exp-bookings__empty-cta", 3, "click"],
                  ["name", "arrow-forward-outline"],
                ],
                template: function (n, e) {
                  (1 & n &&
                    (p.TgZ(0, "ion-header", 0),
                    p.TgZ(1, "ion-toolbar"),
                    p.TgZ(2, "ion-buttons", 1),
                    p._UZ(3, "ion-menu-button", 2),
                    p.qZA(),
                    p.TgZ(4, "ion-title"),
                    p._uU(5),
                    p.ALo(6, "translate"),
                    p.qZA(),
                    p.qZA(),
                    p.qZA(),
                    p.TgZ(7, "ion-content", 3),
                    p.TgZ(8, "section", 4),
                    p.TgZ(9, "button", 5),
                    p.NdJ("click", function () {
                      return e.applyFilter("all");
                    }),
                    p.TgZ(10, "span"),
                    p._uU(11),
                    p.ALo(12, "translate"),
                    p.qZA(),
                    p.TgZ(13, "span", 6),
                    p._uU(14),
                    p.qZA(),
                    p.qZA(),
                    p.TgZ(15, "button", 5),
                    p.NdJ("click", function () {
                      return e.applyFilter("upcoming");
                    }),
                    p._UZ(16, "ion-icon", 7),
                    p.TgZ(17, "span"),
                    p._uU(18),
                    p.ALo(19, "translate"),
                    p.qZA(),
                    p.qZA(),
                    p.TgZ(20, "button", 5),
                    p.NdJ("click", function () {
                      return e.applyFilter("completed");
                    }),
                    p._UZ(21, "ion-icon", 8),
                    p.TgZ(22, "span"),
                    p._uU(23),
                    p.ALo(24, "translate"),
                    p.qZA(),
                    p.qZA(),
                    p.TgZ(25, "button", 5),
                    p.NdJ("click", function () {
                      return e.applyFilter("cancelled");
                    }),
                    p._UZ(26, "ion-icon", 9),
                    p.TgZ(27, "span"),
                    p._uU(28),
                    p.ALo(29, "translate"),
                    p.qZA(),
                    p.qZA(),
                    p.qZA(),
                    p.YNc(30, m, 2, 2, "section", 10),
                    p.YNc(31, w, 19, 11, "div", 11),
                    p.qZA(),
                    p._UZ(32, "app-experiences-tabs", 12)),
                    2 & n &&
                      (p.xp6(5),
                      p.Oqu(
                        p.lcZ(6, 16, "experiences_page.bookings_page_title"),
                      ),
                      p.xp6(4),
                      p.ekj("is-active", "all" === e.currentFilter),
                      p.xp6(2),
                      p.Oqu(
                        p.lcZ(12, 18, "experiences_page.bookings_filter_all"),
                      ),
                      p.xp6(3),
                      p.Oqu(e.allBookings.length),
                      p.xp6(1),
                      p.ekj("is-active", "upcoming" === e.currentFilter),
                      p.xp6(3),
                      p.Oqu(
                        p.lcZ(
                          19,
                          20,
                          "experiences_page.bookings_filter_upcoming",
                        ),
                      ),
                      p.xp6(2),
                      p.ekj("is-active", "completed" === e.currentFilter),
                      p.xp6(3),
                      p.Oqu(
                        p.lcZ(
                          24,
                          22,
                          "experiences_page.bookings_filter_completed",
                        ),
                      ),
                      p.xp6(2),
                      p.ekj("is-active", "cancelled" === e.currentFilter),
                      p.xp6(3),
                      p.Oqu(
                        p.lcZ(
                          29,
                          24,
                          "experiences_page.bookings_filter_cancelled",
                        ),
                      ),
                      p.xp6(2),
                      p.Q6J("ngIf", e.filteredBookings.length),
                      p.xp6(1),
                      p.Q6J("ngIf", !e.filteredBookings.length)));
                },
                directives: [
                  a.Gu,
                  a.sr,
                  a.Sm,
                  a.fG,
                  a.wd,
                  a.W2,
                  a.gu,
                  o.O5,
                  d.k,
                  o.sg,
                  o.RF,
                  o.n9,
                  o.ED,
                ],
                pipes: [i.X$, o.uU, o.JJ],
                styles: [
                  '@charset "UTF-8";[_nghost-%COMP%]{--exp-gutter: 12px;--exp-g1: linear-gradient(135deg, #5550e2 0%, #391485 100%);--exp-g2: linear-gradient(135deg, #FF7E5F 0%, #FEB47B 100%);--exp-g3: linear-gradient(135deg, #43cea2 0%, #185a9d 100%);--exp-g4: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);--exp-g5: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);--exp-g6: linear-gradient(135deg, #fa709a 0%, #fee140 100%);--exp-g7: linear-gradient(135deg, #30cfd0 0%, #330867 100%);--exp-g8: linear-gradient(135deg, #f6d365 0%, #fda085 100%)}.exp-tabs-toolbar[_ngcontent-%COMP%]{--background: #ffffff;--border-style: none;--padding-top: 0;--padding-bottom: 0;--padding-start: 0;--padding-end: 0;border-bottom:1px solid var(--ion-color-light)}.exp-tabs[_ngcontent-%COMP%]{--background: #ffffff;background:#ffffff}.exp-tabs__btn[_ngcontent-%COMP%]{--color: var(--ion-color-medium);--color-checked: var(--ion-color-primary);--indicator-color: var(--ion-color-primary);--indicator-height: 3px;--background: transparent;--background-checked: transparent;--background-hover: rgba(100, 102, 233, .04);font-family:"Averta",var(--ion-font-family);text-transform:none;font-size:14px;font-weight:600;letter-spacing:.2px;min-height:48px}.exp-tabs__btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;margin-bottom:2px}.exp-tabs__btn[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]{margin:0}ion-content.exp-bookings-content[_ngcontent-%COMP%]{--background: #F7F7F7;--padding-bottom: 32px}.exp-tab-pane[_ngcontent-%COMP%]{animation:exp-tab-fade .18s ease-out}@keyframes exp-tab-fade{0%{opacity:0;transform:translateY(4px)}to{opacity:1;transform:translateY(0)}}.exp-hero[_ngcontent-%COMP%]{padding:8px 0 20px}.exp-hero__title[_ngcontent-%COMP%]{font-family:"Averta",var(--ion-font-family);font-size:28px;font-weight:700;color:var(--ion-color-dark);margin:0 0 6px;line-height:1.15;letter-spacing:-.5px}.exp-hero__subtitle[_ngcontent-%COMP%]{font-size:14px;color:var(--ion-color-darkgray-alt);margin:0 0 18px;line-height:1.4}.exp-searchbar[_ngcontent-%COMP%]{display:flex;align-items:stretch;background:#ffffff;border:1px solid var(--rr-input-border);border-radius:var(--rr-input-radius);height:64px;padding:4px;box-shadow:var(--rr-input-shadow)}.exp-searchbar__segment[_ngcontent-%COMP%]{flex:1;display:flex;flex-direction:column;justify-content:center;background:transparent;border:none;padding:0 14px;text-align:left;cursor:pointer;border-radius:var(--rr-input-radius);min-width:0;font-family:"Averta",var(--ion-font-family)}.exp-searchbar__segment--where[_ngcontent-%COMP%]{flex:1.2}.exp-searchbar__segment--when[_ngcontent-%COMP%]{flex:1}.exp-searchbar__label[_ngcontent-%COMP%]{display:block;font-size:10px;font-weight:700;letter-spacing:.4px;text-transform:uppercase;color:var(--ion-color-dark);line-height:1;margin-bottom:4px}.exp-searchbar__input[_ngcontent-%COMP%]{width:100%;border:none;outline:none;background:transparent;font-family:"Averta",var(--ion-font-family);font-size:14px;font-weight:600;color:var(--ion-color-dark)}.exp-searchbar__input[_ngcontent-%COMP%]::-moz-placeholder{color:var(--ion-color-medium);font-weight:400}.exp-searchbar__input[_ngcontent-%COMP%]::placeholder{color:var(--ion-color-medium);font-weight:400}.exp-searchbar__value[_ngcontent-%COMP%]{display:block;font-size:14px;font-weight:600;color:var(--ion-color-dark);line-height:1.2;white-space:nowrap;overflow:hidden;text-overflow:ellipsis}.exp-searchbar__value.is-placeholder[_ngcontent-%COMP%]{color:var(--ion-color-medium);font-weight:400}.exp-searchbar__divider[_ngcontent-%COMP%]{width:1px;background:var(--rr-input-border);margin:12px 0;flex-shrink:0}.exp-searchbar__submit[_ngcontent-%COMP%]{background:var(--ion-color-primary);color:#fff;border:none;width:48px;height:48px;border-radius:50%;display:inline-flex;align-items:center;justify-content:center;cursor:pointer;margin:auto 4px;box-shadow:var(--blue-box-shadow)}.exp-searchbar__submit[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:22px}.exp-categories[_ngcontent-%COMP%]{margin:0 0 4px}.exp-categories__scroller[_ngcontent-%COMP%]{display:flex;grid-gap:8px;gap:8px;padding:4px 0 12px;overflow-x:auto;-webkit-overflow-scrolling:touch;scrollbar-width:none}.exp-categories__scroller[_ngcontent-%COMP%]::-webkit-scrollbar{display:none}.exp-chip[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:6px;gap:6px;padding:8px 14px;background:#ffffff;border:1px solid var(--rr-input-border);border-radius:999px;font-family:"Averta",var(--ion-font-family);font-size:13px;font-weight:600;color:var(--ion-color-darkgray-alt);white-space:nowrap;cursor:pointer;flex-shrink:0;height:38px}.exp-chip[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:16px}.exp-chip.is-active[_ngcontent-%COMP%]{background:var(--ion-color-dark);border-color:var(--ion-color-dark);color:#fff}.exp-section[_ngcontent-%COMP%]{padding:8px 0 24px}.exp-section__header[_ngcontent-%COMP%]{display:flex;align-items:flex-end;justify-content:space-between;grid-gap:16px;gap:16px;margin-bottom:14px}.exp-section__heading[_ngcontent-%COMP%]{min-width:0;flex:1}.exp-section__eyebrow[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:4px;gap:4px;font-size:11px;font-weight:700;letter-spacing:.4px;text-transform:uppercase;color:var(--ion-color-primary);margin-bottom:4px}.exp-section__eyebrow[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:13px}.exp-section__title[_ngcontent-%COMP%]{font-family:"Averta",var(--ion-font-family);font-size:20px;font-weight:700;color:var(--ion-color-dark);margin:0 0 2px;line-height:1.2;letter-spacing:-.3px}.exp-section__subtitle[_ngcontent-%COMP%]{font-size:13px;color:var(--ion-color-darkgray-alt);margin:0;line-height:1.4}.exp-section--inspired[_ngcontent-%COMP%]{background:rgba(100,102,233,.1);margin:0 0 8px;padding:20px 0 20px var(--exp-gutter)}.exp-carousel[_ngcontent-%COMP%]{display:flex;grid-gap:12px;gap:12px;overflow-x:auto;scroll-snap-type:x mandatory;-webkit-overflow-scrolling:touch;scrollbar-width:none;padding:0 var(--exp-gutter) 4px 0}.exp-carousel[_ngcontent-%COMP%]::-webkit-scrollbar{display:none}.exp-carousel[_ngcontent-%COMP%]   .exp-product-card[_ngcontent-%COMP%]{width:260px;flex-shrink:0;scroll-snap-align:start}.exp-destinations[_ngcontent-%COMP%]{display:grid;grid-template-columns:repeat(2,1fr);grid-gap:12px;gap:12px}.exp-destination-card[_ngcontent-%COMP%]{position:relative;display:block;border-radius:16px;overflow:hidden;text-decoration:none;color:inherit;background:#ffffff;box-shadow:0 2px 4px #00000014;aspect-ratio:1/1.15;cursor:pointer}.exp-destination-card__media[_ngcontent-%COMP%]{position:absolute;inset:0}.exp-destination-card__image[_ngcontent-%COMP%]{width:100%;height:100%;display:flex;align-items:center;justify-content:center;color:#ffffff59;font-size:64px}.exp-destination-card__image[data-gradient="1"][_ngcontent-%COMP%]{background:var(--exp-g1)}.exp-destination-card__image[data-gradient="2"][_ngcontent-%COMP%]{background:var(--exp-g2)}.exp-destination-card__image[data-gradient="3"][_ngcontent-%COMP%]{background:var(--exp-g3)}.exp-destination-card__image[data-gradient="4"][_ngcontent-%COMP%]{background:var(--exp-g4)}.exp-destination-card__image[data-gradient="5"][_ngcontent-%COMP%]{background:var(--exp-g5)}.exp-destination-card__image[data-gradient="6"][_ngcontent-%COMP%]{background:var(--exp-g6)}.exp-destination-card__image[data-gradient="7"][_ngcontent-%COMP%]{background:var(--exp-g7)}.exp-destination-card__image[data-gradient="8"][_ngcontent-%COMP%]{background:var(--exp-g8)}.exp-destination-card__overlay[_ngcontent-%COMP%]{position:absolute;inset:0;background:linear-gradient(to top,rgba(0,0,0,.75) 0%,rgba(0,0,0,.1) 60%,transparent 100%)}.exp-destination-card__content[_ngcontent-%COMP%]{position:absolute;inset:auto 0 0 0;padding:14px;color:#fff;z-index:1}.exp-destination-card__name[_ngcontent-%COMP%]{font-family:"Averta",var(--ion-font-family);font-size:18px;font-weight:700;margin:0 0 2px;line-height:1.2}.exp-destination-card__country[_ngcontent-%COMP%]{font-size:12px;font-weight:500;color:#ffffffd9;margin:0 0 8px}.exp-destination-card__meta[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;grid-gap:8px;gap:8px;font-size:11px;font-weight:600}.exp-destination-card__count[_ngcontent-%COMP%]{background:rgba(255,255,255,.22);backdrop-filter:blur(4px);padding:4px 8px;border-radius:999px}.exp-destination-card__price[_ngcontent-%COMP%]   strong[_ngcontent-%COMP%]{font-weight:700}.exp-products-grid[_ngcontent-%COMP%]{display:grid;grid-template-columns:1fr;grid-gap:16px;gap:16px}.exp-product-card[_ngcontent-%COMP%]{background:#ffffff;border-radius:16px;overflow:hidden;box-shadow:0 2px 4px #00000014;cursor:pointer;display:flex;flex-direction:column}.exp-product-card__media[_ngcontent-%COMP%]{position:relative;aspect-ratio:16/11;background:var(--ion-color-light);overflow:hidden}.exp-product-card__image[_ngcontent-%COMP%]{width:100%;height:100%;background:linear-gradient(135deg,#c7c7c7 0%,#e8e8e8 50%,#c7c7c7 100%);display:flex;align-items:center;justify-content:center;color:#fff9;font-size:48px}.exp-product-card__image[data-gradient="1"][_ngcontent-%COMP%]{background:var(--exp-g1)}.exp-product-card__image[data-gradient="2"][_ngcontent-%COMP%]{background:var(--exp-g2)}.exp-product-card__image[data-gradient="3"][_ngcontent-%COMP%]{background:var(--exp-g3)}.exp-product-card__image[data-gradient="4"][_ngcontent-%COMP%]{background:var(--exp-g4)}.exp-product-card__image[data-gradient="5"][_ngcontent-%COMP%]{background:var(--exp-g5)}.exp-product-card__image[data-gradient="6"][_ngcontent-%COMP%]{background:var(--exp-g6)}.exp-product-card__image[data-gradient="7"][_ngcontent-%COMP%]{background:var(--exp-g7)}.exp-product-card__image[data-gradient="8"][_ngcontent-%COMP%]{background:var(--exp-g8)}.exp-product-card__fav[_ngcontent-%COMP%]{position:absolute;top:10px;right:10px;background:rgba(255,255,255,.95);border:none;width:36px;height:36px;border-radius:50%;display:flex;align-items:center;justify-content:center;color:var(--ion-color-dark);cursor:pointer;box-shadow:0 2px 4px #00000014}.exp-product-card__fav[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px}.exp-product-card__fav.is-active[_ngcontent-%COMP%]{color:var(--ion-color-secondary)}.exp-product-card__badge[_ngcontent-%COMP%]{position:absolute;top:12px;left:12px;background:#ffffff;color:var(--ion-color-dark);font-size:11px;font-weight:700;padding:5px 10px;border-radius:999px;box-shadow:0 2px 4px #00000014}.exp-product-card__badge--purple[_ngcontent-%COMP%]{background:var(--ion-color-primary);color:#fff}.exp-product-card__body[_ngcontent-%COMP%]{padding:12px 14px 14px;display:flex;flex-direction:column;grid-gap:8px;gap:8px;flex:1}.exp-product-card__rating[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:4px;gap:4px;font-size:12px;font-weight:600;color:var(--ion-color-dark)}.exp-product-card__rating[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{color:#ff8a00;font-size:14px}.exp-product-card__rating-count[_ngcontent-%COMP%]{color:var(--ion-color-medium);font-weight:400}.exp-product-card__title[_ngcontent-%COMP%]{font-family:"Averta",var(--ion-font-family);font-size:14px;font-weight:700;color:var(--ion-color-dark);margin:0;line-height:1.3;display:-webkit-box;-webkit-line-clamp:2;-webkit-box-orient:vertical;overflow:hidden;min-height:36px}.exp-product-card__destination[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:4px;gap:4px;font-size:12px;color:var(--ion-color-darkgray-alt);margin:0}.exp-product-card__destination[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:13px;color:var(--ion-color-medium)}.exp-product-card__tags[_ngcontent-%COMP%]{display:flex;flex-wrap:wrap;grid-gap:6px;gap:6px}.exp-product-card__tag[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:3px;gap:3px;font-size:11px;font-weight:600;color:#2c9b69;background:rgba(44,155,105,.1);padding:3px 7px;border-radius:999px}.exp-product-card__tag[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:12px}.exp-product-card__footer[_ngcontent-%COMP%]{display:flex;align-items:flex-end;justify-content:space-between;margin-top:auto;padding-top:6px;grid-gap:8px;gap:8px}.exp-product-card__duration[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:3px;gap:3px;font-size:12px;color:var(--ion-color-darkgray-alt);font-weight:500}.exp-product-card__duration[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:13px;color:var(--ion-color-medium)}.exp-product-card__price[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:flex-end;line-height:1.1}.exp-product-card__price-label[_ngcontent-%COMP%]{font-size:10px;color:var(--ion-color-medium);text-transform:lowercase;font-weight:500}.exp-product-card__price-amount[_ngcontent-%COMP%]{font-family:"Averta",var(--ion-font-family);font-size:18px;font-weight:700;color:var(--ion-color-dark);letter-spacing:-.3px}.exp-product-card__price-unit[_ngcontent-%COMP%]{font-size:10px;color:var(--ion-color-medium);font-weight:500}.exp-cta[_ngcontent-%COMP%]{margin:24px var(--exp-gutter) 16px;border-radius:24px;background:var(--default-blue-gradient);overflow:hidden}.exp-cta__inner[_ngcontent-%COMP%]{padding:28px 24px;text-align:center;color:#fff}.exp-cta__icon[_ngcontent-%COMP%]{font-size:40px;color:#fffffff2;margin-bottom:8px}.exp-cta__title[_ngcontent-%COMP%]{font-family:"Averta",var(--ion-font-family);font-size:20px;font-weight:700;margin:0 0 6px;letter-spacing:-.3px;line-height:1.2}.exp-cta__subtitle[_ngcontent-%COMP%]{font-size:13px;color:#ffffffd9;margin:0 0 18px;line-height:1.4}.exp-cta__btn[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:8px;gap:8px;background:#ffffff;color:var(--ion-color-primary);border:none;font-family:"Averta",var(--ion-font-family);font-size:var(--rr-btn-font-size);font-weight:var(--rr-btn-font-weight);letter-spacing:var(--rr-btn-letter-spacing);padding:12px 22px;border-radius:var(--rr-btn-radius-pill);cursor:pointer;height:48px}.exp-cta__btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:16px}.exp-calendar[_ngcontent-%COMP%]{position:fixed;inset:0;z-index:10000;display:none}.exp-calendar.is-open[_ngcontent-%COMP%]{display:block}.exp-calendar__backdrop[_ngcontent-%COMP%]{position:absolute;inset:0;background:rgba(0,0,0,.5)}.exp-calendar__sheet[_ngcontent-%COMP%]{position:absolute;inset:auto 0 0 0;background:#ffffff;border-radius:22px 22px 0 0;padding:12px 16px 20px;max-height:97vh;max-height:var(--modal-height-large, 97vh);overflow-y:auto;box-shadow:0 -8px 28px #00000029;animation:exp-sheet-up .25s ease-out}.exp-calendar__handle[_ngcontent-%COMP%]{width:36px;height:4px;background:var(--ion-color-light-alt);border-radius:999px;margin:0 auto 12px}.exp-calendar__header[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;margin-bottom:12px}.exp-calendar__title[_ngcontent-%COMP%]{font-family:"Averta",var(--ion-font-family);font-size:18px;font-weight:700;color:var(--ion-color-dark);margin:0}.exp-calendar__close[_ngcontent-%COMP%]{background:var(--ion-color-light);border:none;width:36px;height:36px;border-radius:50%;display:inline-flex;align-items:center;justify-content:center;color:var(--ion-color-darkgray-alt);cursor:pointer}.exp-calendar__close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px}.exp-calendar__nav[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;margin-bottom:12px}.exp-calendar__nav-btn[_ngcontent-%COMP%]{background:transparent;border:1px solid var(--rr-input-border);width:36px;height:36px;border-radius:50%;display:inline-flex;align-items:center;justify-content:center;color:var(--ion-color-dark);cursor:pointer}.exp-calendar__nav-btn[_ngcontent-%COMP%]:disabled{opacity:.35;cursor:not-allowed}.exp-calendar__nav-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px}.exp-calendar__nav-title[_ngcontent-%COMP%]{font-family:"Averta",var(--ion-font-family);font-size:16px;font-weight:700;color:var(--ion-color-dark);margin:0;text-transform:capitalize}.exp-calendar__weekdays[_ngcontent-%COMP%]{display:grid;grid-template-columns:repeat(7,1fr);grid-gap:4px;gap:4px;margin-bottom:6px}.exp-calendar__weekdays[_ngcontent-%COMP%]   span[_ngcontent-%COMP%]{text-align:center;font-size:11px;font-weight:600;color:var(--ion-color-medium);text-transform:uppercase;letter-spacing:.3px;padding:6px 0}.exp-calendar__grid[_ngcontent-%COMP%]{display:grid;grid-template-columns:repeat(7,1fr);grid-gap:4px;gap:4px}.exp-calendar__day[_ngcontent-%COMP%]{aspect-ratio:1;display:flex;align-items:center;justify-content:center;background:transparent;border:none;font-family:"Averta",var(--ion-font-family);font-size:14px;font-weight:600;color:var(--ion-color-dark);cursor:pointer;border-radius:8px;position:relative}.exp-calendar__day.is-empty[_ngcontent-%COMP%]{cursor:default;pointer-events:none}.exp-calendar__day.is-past[_ngcontent-%COMP%]{color:var(--ion-color-medium);cursor:not-allowed}.exp-calendar__day.is-today[_ngcontent-%COMP%]{border:2px solid var(--ion-color-primary)}.exp-calendar__day.is-in-range[_ngcontent-%COMP%]{background:rgba(100,102,233,.1);border-radius:0}.exp-calendar__day.is-range-start[_ngcontent-%COMP%]{background:var(--ion-color-primary);color:#fff;border-radius:8px 0 0 8px}.exp-calendar__day.is-range-end[_ngcontent-%COMP%]{background:var(--ion-color-primary);color:#fff;border-radius:0 8px 8px 0}.exp-calendar__day.is-range-start.is-range-end[_ngcontent-%COMP%]{border-radius:8px}.exp-calendar__day.is-selected[_ngcontent-%COMP%]{background:var(--ion-color-primary);color:#fff;border-radius:8px}.exp-calendar__footer[_ngcontent-%COMP%]{display:flex;grid-gap:10px;gap:10px;margin-top:20px;padding-top:16px;border-top:1px solid var(--ion-color-light)}.exp-calendar__btn[_ngcontent-%COMP%]{flex:1;height:var(--rr-btn-height-sm);border-radius:var(--rr-btn-radius-pill);font-family:"Averta",var(--ion-font-family);font-size:var(--rr-btn-font-size);font-weight:var(--rr-btn-font-weight);letter-spacing:var(--rr-btn-letter-spacing);cursor:pointer;border:1.5px solid transparent}.exp-calendar__btn--ghost[_ngcontent-%COMP%]{background:transparent;border-color:var(--ion-color-light-alt);color:var(--ion-color-dark)}.exp-calendar__btn--primary[_ngcontent-%COMP%]{background:var(--ion-color-primary);border-color:var(--ion-color-primary);color:#fff}.exp-calendar__btn[_ngcontent-%COMP%]:disabled{opacity:.4;cursor:not-allowed}@keyframes exp-sheet-up{0%{transform:translateY(100%)}to{transform:translateY(0)}}.exp-bookings__filters[_ngcontent-%COMP%]{display:flex;grid-gap:8px;gap:8px;padding:14px 0 12px;overflow-x:auto;-webkit-overflow-scrolling:touch;scrollbar-width:none}.exp-bookings__filters[_ngcontent-%COMP%]::-webkit-scrollbar{display:none}.exp-bookings__filter-chip[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:6px;gap:6px;padding:8px 14px;background:#ffffff;border:1px solid var(--rr-input-border);border-radius:999px;font-family:"Averta",var(--ion-font-family);font-size:13px;font-weight:600;color:var(--ion-color-darkgray-alt);white-space:nowrap;cursor:pointer;flex-shrink:0;height:38px}.exp-bookings__filter-chip[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:16px}.exp-bookings__filter-chip.is-active[_ngcontent-%COMP%]{background:var(--ion-color-dark);border-color:var(--ion-color-dark);color:#fff}.exp-bookings__filter-count[_ngcontent-%COMP%]{display:inline-flex;align-items:center;justify-content:center;background:var(--ion-color-light);color:var(--ion-color-darkgray-alt);border-radius:999px;padding:2px 7px;font-size:11px;font-weight:700;min-width:18px}.exp-bookings__filter-chip.is-active[_ngcontent-%COMP%]   .exp-bookings__filter-count[_ngcontent-%COMP%]{background:rgba(255,255,255,.2);color:#fff}.exp-bookings__list[_ngcontent-%COMP%]{padding:6px 0 0;display:flex;flex-direction:column;grid-gap:12px;gap:12px}.exp-booking-card[_ngcontent-%COMP%]{display:grid;grid-template-columns:96px 1fr;background:#ffffff;border:1px solid var(--rr-input-border);border-radius:16px;overflow:hidden;cursor:pointer}.exp-booking-card[data-status=cancelled][_ngcontent-%COMP%]{opacity:.78}.exp-booking-card__media[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:center;color:#ffffff59;font-size:36px}.exp-booking-card__media[data-gradient="1"][_ngcontent-%COMP%]{background:var(--exp-g1)}.exp-booking-card__media[data-gradient="2"][_ngcontent-%COMP%]{background:var(--exp-g2)}.exp-booking-card__media[data-gradient="3"][_ngcontent-%COMP%]{background:var(--exp-g3)}.exp-booking-card__media[data-gradient="4"][_ngcontent-%COMP%]{background:var(--exp-g4)}.exp-booking-card__media[data-gradient="5"][_ngcontent-%COMP%]{background:var(--exp-g5)}.exp-booking-card__media[data-gradient="6"][_ngcontent-%COMP%]{background:var(--exp-g6)}.exp-booking-card__media[data-gradient="7"][_ngcontent-%COMP%]{background:var(--exp-g7)}.exp-booking-card__media[data-gradient="8"][_ngcontent-%COMP%]{background:var(--exp-g8)}.exp-booking-card__body[_ngcontent-%COMP%]{padding:12px 14px;display:flex;flex-direction:column;grid-gap:4px;gap:4px;min-width:0}.exp-booking-card__header[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;margin-bottom:2px}.exp-booking-card__status[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:4px;gap:4px;padding:3px 8px;border-radius:999px;font-size:10px;font-weight:700;text-transform:uppercase;letter-spacing:.3px}.exp-booking-card__status[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:12px}.exp-booking-card__status[data-status=upcoming][_ngcontent-%COMP%]{background:rgba(100,102,233,.1);color:var(--ion-color-primary)}.exp-booking-card__status[data-status=completed][_ngcontent-%COMP%]{background:rgba(44,155,105,.1);color:#2c9b69}.exp-booking-card__status[data-status=cancelled][_ngcontent-%COMP%]{background:rgba(231,76,60,.1);color:#e74c3c}.exp-booking-card__title[_ngcontent-%COMP%]{font-family:"Averta",var(--ion-font-family);font-size:14px;font-weight:700;color:var(--ion-color-dark);margin:0;line-height:1.3;display:-webkit-box;-webkit-line-clamp:2;-webkit-box-orient:vertical;overflow:hidden}.exp-booking-card__destination[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:4px;gap:4px;font-size:12px;color:var(--ion-color-darkgray-alt);margin:0}.exp-booking-card__destination[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:13px;color:var(--ion-color-medium)}.exp-booking-card__meta[_ngcontent-%COMP%]{display:flex;flex-wrap:wrap;grid-gap:4px 10px;gap:4px 10px;margin-top:2px}.exp-booking-card__meta-item[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:4px;gap:4px;font-size:11px;color:var(--ion-color-darkgray-alt);font-weight:500}.exp-booking-card__meta-item[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:13px;color:var(--ion-color-medium)}.exp-booking-card__footer[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;margin-top:6px;padding-top:8px;border-top:1px solid var(--ion-color-light)}.exp-booking-card__ref[_ngcontent-%COMP%]{font-size:10px;color:var(--ion-color-medium);font-weight:700;letter-spacing:.3px}.exp-booking-card__total[_ngcontent-%COMP%]{font-family:"Averta",var(--ion-font-family);font-size:14px;font-weight:700;color:var(--ion-color-dark)}.exp-bookings__empty[_ngcontent-%COMP%]{padding:48px 0;text-align:center}.exp-bookings__empty-icon[_ngcontent-%COMP%]{width:72px;height:72px;border-radius:50%;background:rgba(100,102,233,.1);color:var(--ion-color-primary);display:inline-flex;align-items:center;justify-content:center;margin-bottom:16px}.exp-bookings__empty-icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:32px}.exp-bookings__empty-title[_ngcontent-%COMP%]{font-family:"Averta",var(--ion-font-family);font-size:18px;font-weight:700;color:var(--ion-color-dark);margin:0 0 8px;letter-spacing:-.2px}.exp-bookings__empty-message[_ngcontent-%COMP%]{font-size:14px;color:var(--ion-color-darkgray-alt);margin:0 0 22px;line-height:1.4}.exp-bookings__empty-cta[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:6px;gap:6px;color:#fff;background:var(--ion-color-primary);padding:12px 22px;border-radius:var(--rr-btn-radius-pill);font-family:"Averta",var(--ion-font-family);font-size:var(--rr-btn-font-size);font-weight:var(--rr-btn-font-weight);letter-spacing:var(--rr-btn-letter-spacing);border:none;cursor:pointer}.exp-bookings__empty-cta[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:16px}',
                ],
                changeDetection: 0,
              })),
              n
            );
          })(),
        },
      ];
      let A = (() => {
        class n {}
        return (
          (n.ɵfac = function (e) {
            return new (e || n)();
          }),
          (n.ɵmod = p.oAB({ type: n })),
          (n.ɵinj = p.cJS({ imports: [[c.Bz.forChild(Z)], c.Bz] })),
          n
        );
      })();
      var z = t(95145);
      let q = (() => {
        class n {}
        return (
          (n.ɵfac = function (e) {
            return new (e || n)();
          }),
          (n.ɵmod = p.oAB({ type: n })),
          (n.ɵinj = p.cJS({ imports: [[o.ez, r.u5, a.Pc, A, i.aw, z.S]] })),
          n
        );
      })();
    },
  },
]);
