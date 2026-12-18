"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [4236],
  {
    34236: function (e, n, t) {
      (t.r(n),
        t.d(n, {
          ExperiencesBookingDetailPageModule: function () {
            return I;
          },
        }));
      var o = t(38583),
        i = t(3679),
        a = t(94490),
        r = t(5469),
        c = t(34481),
        p = t(97582),
        g = t(88720),
        l = t(34486);
      function d(e, n) {
        1 & e && g._UZ(0, "ion-icon", 30);
      }
      function s(e, n) {
        1 & e && g._UZ(0, "ion-icon", 31);
      }
      function _(e, n) {
        1 & e && g._UZ(0, "ion-icon", 32);
      }
      function x(e, n) {
        (1 & e && (g.TgZ(0, "span"), g._uU(1), g.ALo(2, "translate"), g.qZA()),
          2 & e &&
            (g.xp6(1),
            g.Oqu(g.lcZ(2, 1, "experiences_page.detail_title_completed"))));
      }
      function u(e, n) {
        (1 & e && (g.TgZ(0, "span"), g._uU(1), g.ALo(2, "translate"), g.qZA()),
          2 & e &&
            (g.xp6(1),
            g.Oqu(g.lcZ(2, 1, "experiences_page.detail_title_cancelled"))));
      }
      function f(e, n) {
        (1 & e && (g.TgZ(0, "span"), g._uU(1), g.ALo(2, "translate"), g.qZA()),
          2 & e &&
            (g.xp6(1),
            g.Oqu(g.lcZ(2, 1, "experiences_page.detail_title_upcoming"))));
      }
      function m(e, n) {
        (1 & e && (g.TgZ(0, "span"), g._uU(1), g.ALo(2, "translate"), g.qZA()),
          2 & e &&
            (g.xp6(1),
            g.Oqu(g.lcZ(2, 1, "experiences_page.detail_subtitle_completed"))));
      }
      const Z = function (e) {
        return { date: e };
      };
      function b(e, n) {
        if (
          (1 & e &&
            (g.TgZ(0, "span"),
            g._uU(1),
            g.ALo(2, "translate"),
            g.ALo(3, "date"),
            g.qZA()),
          2 & e)
        ) {
          const e = g.oxw(2);
          (g.xp6(1),
            g.Oqu(
              g.xi3(
                2,
                1,
                "experiences_page.detail_subtitle_cancelled",
                g.VKq(7, Z, g.xi3(3, 4, e.booking.refundedAt, "dd MMM yyyy")),
              ),
            ));
        }
      }
      function h(e, n) {
        (1 & e && (g.TgZ(0, "span"), g._uU(1), g.ALo(2, "translate"), g.qZA()),
          2 & e &&
            (g.xp6(1),
            g.Oqu(g.lcZ(2, 1, "experiences_page.detail_subtitle_upcoming"))));
      }
      function v(e, n) {
        if ((1 & e && g._UZ(0, "span", 53), 2 & e)) {
          const e = n.$implicit,
            t = g.oxw(3);
          g.ekj("is-on", t.isPixelOn(e));
        }
      }
      function A(e, n) {
        if (
          (1 & e &&
            (g.TgZ(0, "section", 33),
            g.TgZ(1, "div", 34),
            g.TgZ(2, "div", 35),
            g._UZ(3, "ion-icon", 32),
            g.TgZ(4, "span"),
            g._uU(5),
            g.ALo(6, "translate"),
            g.qZA(),
            g.qZA(),
            g.TgZ(7, "span", 36),
            g._uU(8),
            g.ALo(9, "translate"),
            g.qZA(),
            g.qZA(),
            g.TgZ(10, "div", 37),
            g.TgZ(11, "h3", 38),
            g._uU(12),
            g.qZA(),
            g.TgZ(13, "p", 39),
            g._UZ(14, "ion-icon", 40),
            g._uU(15),
            g.qZA(),
            g.TgZ(16, "div", 41),
            g.TgZ(17, "div", 42),
            g.TgZ(18, "span", 43),
            g._uU(19),
            g.ALo(20, "translate"),
            g.qZA(),
            g.TgZ(21, "span", 44),
            g._uU(22),
            g.ALo(23, "date"),
            g.qZA(),
            g.qZA(),
            g.TgZ(24, "div", 42),
            g.TgZ(25, "span", 43),
            g._uU(26),
            g.ALo(27, "translate"),
            g.qZA(),
            g.TgZ(28, "span", 44),
            g._uU(29),
            g.qZA(),
            g.qZA(),
            g.TgZ(30, "div", 42),
            g.TgZ(31, "span", 43),
            g._uU(32),
            g.ALo(33, "translate"),
            g.qZA(),
            g.TgZ(34, "span", 44),
            g._uU(35),
            g.qZA(),
            g.qZA(),
            g.TgZ(36, "div", 42),
            g.TgZ(37, "span", 43),
            g._uU(38),
            g.ALo(39, "translate"),
            g.qZA(),
            g.TgZ(40, "span", 44),
            g._uU(41),
            g.qZA(),
            g.qZA(),
            g.qZA(),
            g.TgZ(42, "div", 45),
            g._UZ(43, "span", 46),
            g._UZ(44, "span", 47),
            g._UZ(45, "span", 48),
            g.qZA(),
            g.TgZ(46, "div", 49),
            g.TgZ(47, "div", 50),
            g.YNc(48, v, 1, 2, "span", 51),
            g.qZA(),
            g.TgZ(49, "p", 52),
            g._uU(50),
            g.ALo(51, "translate"),
            g.qZA(),
            g.qZA(),
            g.qZA(),
            g.qZA()),
          2 & e)
        ) {
          const e = g.oxw(2);
          (g.xp6(5),
            g.Oqu(g.lcZ(6, 15, "experiences_page.confirmed_voucher")),
            g.xp6(3),
            g.Oqu(g.lcZ(9, 17, "experiences_page.confirmed_status")),
            g.xp6(4),
            g.Oqu(e.booking.productTitle),
            g.xp6(3),
            g.hij(" ", e.booking.destination, " "),
            g.xp6(4),
            g.Oqu(g.lcZ(20, 19, "experiences_page.confirmed_meta_date")),
            g.xp6(3),
            g.Oqu(g.xi3(23, 21, e.booking.travelDate, "dd MMM yyyy")),
            g.xp6(4),
            g.Oqu(g.lcZ(27, 24, "experiences_page.confirmed_meta_time")),
            g.xp6(3),
            g.Oqu(e.fmtTime(e.booking.travelTime)),
            g.xp6(3),
            g.Oqu(g.lcZ(33, 26, "experiences_page.confirmed_meta_duration")),
            g.xp6(3),
            g.Oqu(e.booking.duration),
            g.xp6(3),
            g.Oqu(g.lcZ(39, 28, "experiences_page.confirmed_meta_pax")),
            g.xp6(3),
            g.Oqu(e.paxLabel()),
            g.xp6(7),
            g.Q6J("ngForOf", e.qrPixels)("ngForTrackBy", e.trackByIndex),
            g.xp6(2),
            g.Oqu(g.lcZ(51, 30, "experiences_page.confirmed_qr_note")));
        }
      }
      function k(e, n) {
        if (
          (1 & e &&
            (g.TgZ(0, "section", 54),
            g.TgZ(1, "div", 55),
            g._UZ(2, "ion-icon", 56),
            g.qZA(),
            g.TgZ(3, "div", 57),
            g.TgZ(4, "h3", 58),
            g._uU(5),
            g.qZA(),
            g.TgZ(6, "p", 59),
            g._UZ(7, "ion-icon", 40),
            g._uU(8),
            g.qZA(),
            g.TgZ(9, "p", 60),
            g._uU(10),
            g.ALo(11, "date"),
            g.qZA(),
            g.qZA(),
            g.qZA()),
          2 & e)
        ) {
          const e = g.oxw(2);
          (g.xp6(1),
            g.uIk("data-gradient", e.booking.gradient),
            g.xp6(4),
            g.Oqu(e.booking.productTitle),
            g.xp6(3),
            g.hij(" ", e.booking.destination, " "),
            g.xp6(2),
            g.lnq(
              " ",
              g.xi3(11, 6, e.booking.travelDate, "dd MMM yyyy"),
              " \xb7 ",
              e.fmtTime(e.booking.travelTime),
              " \xb7 ",
              e.booking.duration,
              " ",
            ));
        }
      }
      function q(e, n) {
        if (
          (1 & e &&
            (g.TgZ(0, "section", 19),
            g.TgZ(1, "h2", 20),
            g._UZ(2, "ion-icon", 61),
            g._uU(3),
            g.ALo(4, "translate"),
            g.qZA(),
            g.TgZ(5, "p", 62),
            g._uU(6),
            g.qZA(),
            g.qZA()),
          2 & e)
        ) {
          const e = g.oxw(2);
          (g.xp6(3),
            g.hij(
              " ",
              g.lcZ(4, 2, "experiences_page.confirmed_meeting_title"),
              " ",
            ),
            g.xp6(3),
            g.Oqu(e.booking.meetingPoint));
        }
      }
      const y = function (e) {
        return { deadline: e };
      };
      function O(e, n) {
        if (
          (1 & e &&
            (g.TgZ(0, "section", 19),
            g.TgZ(1, "h2", 20),
            g._UZ(2, "ion-icon", 63),
            g._uU(3),
            g.ALo(4, "translate"),
            g.qZA(),
            g.TgZ(5, "p", 62),
            g._uU(6),
            g.ALo(7, "translate"),
            g.ALo(8, "date"),
            g.qZA(),
            g.qZA()),
          2 & e)
        ) {
          const e = g.oxw(2);
          (g.xp6(3),
            g.hij(
              " ",
              g.lcZ(4, 2, "experiences_page.confirmed_cancellation_title"),
              " ",
            ),
            g.xp6(3),
            g.Oqu(
              g.xi3(
                7,
                4,
                "experiences_page.confirmed_cancellation_message",
                g.VKq(
                  10,
                  y,
                  g.xi3(8, 7, e.booking.cancellationDeadline, "dd MMM HH:mm"),
                ),
              ),
            ));
        }
      }
      const C = function (e, n, t) {
        return { amount: e, currency: n, card: t };
      };
      function M(e, n) {
        if (
          (1 & e &&
            (g.TgZ(0, "section", 19),
            g.TgZ(1, "h2", 20),
            g._UZ(2, "ion-icon", 64),
            g._uU(3),
            g.ALo(4, "translate"),
            g.qZA(),
            g.TgZ(5, "p", 62),
            g._uU(6),
            g.ALo(7, "translate"),
            g.ALo(8, "number"),
            g.ALo(9, "titlecase"),
            g.qZA(),
            g.qZA()),
          2 & e)
        ) {
          const e = g.oxw(2);
          (g.xp6(3),
            g.hij(
              " ",
              g.lcZ(4, 2, "experiences_page.detail_refund_title"),
              " ",
            ),
            g.xp6(3),
            g.hij(
              " ",
              g.xi3(
                7,
                4,
                "experiences_page.detail_refund_message",
                g.kEZ(
                  12,
                  C,
                  g.xi3(8, 7, e.booking.refundAmount, "1.2-2"),
                  e.booking.currency,
                  g.lcZ(9, 10, e.booking.paymentMethod.brand) +
                    " \xb7\xb7\xb7\xb7 " +
                    e.booking.paymentMethod.last4,
                ),
              ),
              " ",
            ));
        }
      }
      function T(e, n) {
        if (1 & e) {
          const e = g.EpF();
          (g.TgZ(0, "section", 71),
            g.TgZ(1, "button", 72),
            g.NdJ("click", function () {
              return (g.CHM(e), g.oxw(3).confirmCancel());
            }),
            g._UZ(2, "ion-icon", 73),
            g._uU(3),
            g.ALo(4, "translate"),
            g.qZA(),
            g.qZA());
        }
        2 & e &&
          (g.xp6(3),
          g.hij(" ", g.lcZ(4, 1, "experiences_page.detail_cancel_btn"), " "));
      }
      function P(e, n) {
        if (1 & e) {
          const e = g.EpF();
          (g.ynx(0),
            g.TgZ(1, "section", 65),
            g.TgZ(2, "button", 66),
            g.NdJ("click", function () {
              return (g.CHM(e), g.oxw(2).triggerAction("calendar"));
            }),
            g._UZ(3, "ion-icon", 67),
            g.TgZ(4, "span"),
            g._uU(5),
            g.ALo(6, "translate"),
            g.qZA(),
            g.qZA(),
            g.TgZ(7, "button", 66),
            g.NdJ("click", function () {
              return (g.CHM(e), g.oxw(2).triggerAction("download"));
            }),
            g._UZ(8, "ion-icon", 68),
            g.TgZ(9, "span"),
            g._uU(10),
            g.ALo(11, "translate"),
            g.qZA(),
            g.qZA(),
            g.TgZ(12, "button", 66),
            g.NdJ("click", function () {
              return (g.CHM(e), g.oxw(2).triggerAction("share"));
            }),
            g._UZ(13, "ion-icon", 69),
            g.TgZ(14, "span"),
            g._uU(15),
            g.ALo(16, "translate"),
            g.qZA(),
            g.qZA(),
            g.qZA(),
            g.YNc(17, T, 5, 3, "section", 70),
            g.BQk());
        }
        if (2 & e) {
          const e = g.oxw(2);
          (g.xp6(5),
            g.Oqu(g.lcZ(6, 4, "experiences_page.confirmed_action_calendar")),
            g.xp6(5),
            g.Oqu(g.lcZ(11, 6, "experiences_page.confirmed_action_download")),
            g.xp6(5),
            g.Oqu(g.lcZ(16, 8, "experiences_page.confirmed_action_share")),
            g.xp6(2),
            g.Q6J("ngIf", e.booking.canCancel));
        }
      }
      function w(e, n) {
        if (1 & e) {
          const e = g.EpF();
          (g.TgZ(0, "section", 27),
            g.TgZ(1, "button", 74),
            g.NdJ("click", function () {
              return (g.CHM(e), g.oxw(2).leaveReview());
            }),
            g._UZ(2, "ion-icon", 75),
            g._uU(3),
            g.ALo(4, "translate"),
            g.qZA(),
            g.qZA());
        }
        2 & e &&
          (g.xp6(3),
          g.hij(" ", g.lcZ(4, 1, "experiences_page.detail_leave_review"), " "));
      }
      function U(e, n) {
        if (1 & e) {
          const e = g.EpF();
          (g.TgZ(0, "ion-content", 4),
            g.TgZ(1, "section", 5),
            g.TgZ(2, "div", 6),
            g.YNc(3, d, 1, 0, "ion-icon", 7),
            g.YNc(4, s, 1, 0, "ion-icon", 8),
            g.YNc(5, _, 1, 0, "ion-icon", 9),
            g.qZA(),
            g.TgZ(6, "h1", 10),
            g.ynx(7, 11),
            g.YNc(8, x, 3, 3, "span", 12),
            g.YNc(9, u, 3, 3, "span", 12),
            g.YNc(10, f, 3, 3, "span", 13),
            g.BQk(),
            g.qZA(),
            g.TgZ(11, "p", 14),
            g.ynx(12, 11),
            g.YNc(13, m, 3, 3, "span", 12),
            g.YNc(14, b, 4, 9, "span", 12),
            g.YNc(15, h, 3, 3, "span", 13),
            g.BQk(),
            g.qZA(),
            g.TgZ(16, "span", 15),
            g._uU(17),
            g.ALo(18, "translate"),
            g.TgZ(19, "strong"),
            g._uU(20),
            g.qZA(),
            g.qZA(),
            g.qZA(),
            g.YNc(21, A, 52, 32, "section", 16),
            g.YNc(22, k, 12, 9, "section", 17),
            g.YNc(23, q, 7, 4, "section", 18),
            g.YNc(24, O, 9, 12, "section", 18),
            g.YNc(25, M, 10, 16, "section", 18),
            g.TgZ(26, "section", 19),
            g.TgZ(27, "h2", 20),
            g._UZ(28, "ion-icon", 21),
            g._uU(29),
            g.ALo(30, "translate"),
            g.qZA(),
            g.TgZ(31, "div", 22),
            g.TgZ(32, "span", 23),
            g._uU(33),
            g.ALo(34, "translate"),
            g.qZA(),
            g.TgZ(35, "span", 24),
            g._uU(36),
            g.ALo(37, "number"),
            g.qZA(),
            g.qZA(),
            g.TgZ(38, "div", 22),
            g.TgZ(39, "span", 23),
            g._uU(40),
            g.ALo(41, "translate"),
            g.qZA(),
            g.TgZ(42, "span", 24),
            g._uU(43),
            g.ALo(44, "titlecase"),
            g.qZA(),
            g.qZA(),
            g.qZA(),
            g.YNc(45, P, 18, 10, "ng-container", 25),
            g.YNc(46, w, 5, 3, "section", 26),
            g.TgZ(47, "section", 27),
            g.TgZ(48, "button", 28),
            g.NdJ("click", function () {
              return (g.CHM(e), g.oxw().back());
            }),
            g._UZ(49, "ion-icon", 29),
            g._uU(50),
            g.ALo(51, "translate"),
            g.qZA(),
            g.qZA(),
            g.qZA());
        }
        if (2 & e) {
          const e = g.oxw();
          (g.xp6(1),
            g.uIk("data-status", e.booking.status),
            g.xp6(2),
            g.Q6J("ngIf", "completed" === e.booking.status),
            g.xp6(1),
            g.Q6J("ngIf", "cancelled" === e.booking.status),
            g.xp6(1),
            g.Q6J("ngIf", "upcoming" === e.booking.status),
            g.xp6(2),
            g.Q6J("ngSwitch", e.booking.status),
            g.xp6(1),
            g.Q6J("ngSwitchCase", "completed"),
            g.xp6(1),
            g.Q6J("ngSwitchCase", "cancelled"),
            g.xp6(3),
            g.Q6J("ngSwitch", e.booking.status),
            g.xp6(1),
            g.Q6J("ngSwitchCase", "completed"),
            g.xp6(1),
            g.Q6J("ngSwitchCase", "cancelled"),
            g.xp6(3),
            g.hij("", g.lcZ(18, 27, "experiences_page.confirmed_ref"), ": "),
            g.xp6(3),
            g.Oqu(e.booking.voucherCode),
            g.xp6(1),
            g.Q6J("ngIf", "upcoming" === e.booking.status),
            g.xp6(1),
            g.Q6J("ngIf", "upcoming" !== e.booking.status),
            g.xp6(1),
            g.Q6J("ngIf", "upcoming" === e.booking.status),
            g.xp6(1),
            g.Q6J(
              "ngIf",
              "upcoming" === e.booking.status && e.booking.canCancel,
            ),
            g.xp6(1),
            g.Q6J(
              "ngIf",
              "cancelled" === e.booking.status && e.booking.refundAmount,
            ),
            g.xp6(4),
            g.hij(
              " ",
              g.lcZ(30, 29, "experiences_page.confirmed_payment_title"),
              " ",
            ),
            g.xp6(4),
            g.Oqu(g.lcZ(34, 31, "experiences_page.avail_total_label")),
            g.xp6(3),
            g.AsE(
              "$",
              g.xi3(37, 33, e.booking.total, "1.2-2"),
              " ",
              e.booking.currency,
              "",
            ),
            g.xp6(4),
            g.Oqu(g.lcZ(41, 36, "experiences_page.confirmed_paid_with")),
            g.xp6(3),
            g.AsE(
              "",
              g.lcZ(44, 38, e.booking.paymentMethod.brand),
              " \xb7\xb7\xb7\xb7 ",
              e.booking.paymentMethod.last4,
              "",
            ),
            g.xp6(2),
            g.Q6J("ngIf", "upcoming" === e.booking.status),
            g.xp6(1),
            g.Q6J(
              "ngIf",
              "completed" === e.booking.status && e.booking.reviewable,
            ),
            g.xp6(4),
            g.hij(
              " ",
              g.lcZ(51, 40, "experiences_page.detail_back_to_bookings"),
              " ",
            ));
        }
      }
      const L = [
        {
          path: "",
          component: (() => {
            class e {
              constructor(e, n, t, o, i) {
                ((this._experiences = e),
                  (this.navCtrl = n),
                  (this.route = t),
                  (this.alertCtrl = o),
                  (this._translate = i),
                  (this.booking = null),
                  (this.qrPixels = Array.from(
                    { length: 81 },
                    (e, n) => n + 1,
                  )));
              }
              ngOnInit() {
                const e = this.route.snapshot.paramMap.get("ref") || "";
                this.booking = this._experiences.getBookingByRef(e);
              }
              isPixelOn(e) {
                return e % 3 == 0 || e % 5 == 0 || e % 7 == 0;
              }
              paxLabel() {
                var e;
                const n = (null === (e = this.booking) || void 0 === e
                    ? void 0
                    : e.pax) || { adult: 0, child: 0, infant: 0 },
                  t = [];
                return (
                  n.adult > 0 &&
                    t.push(
                      n.adult + " " + (1 === n.adult ? "adulto" : "adultos"),
                    ),
                  n.child > 0 &&
                    t.push(
                      n.child + " " + (1 === n.child ? "ni\xf1o" : "ni\xf1os"),
                    ),
                  n.infant > 0 &&
                    t.push(
                      n.infant +
                        " " +
                        (1 === n.infant ? "beb\xe9" : "beb\xe9s"),
                    ),
                  t.join(", ")
                );
              }
              fmtTime(e) {
                return this._experiences.formatTime12h(e);
              }
              confirmCancel() {
                return (0, p.mG)(this, void 0, void 0, function* () {
                  yield (yield this.alertCtrl.create({
                    header: this._translate.instant(
                      "experiences_page.detail_cancel_dialog_title",
                    ),
                    message: this._translate.instant(
                      "experiences_page.detail_cancel_dialog_message",
                    ),
                    buttons: [
                      {
                        text: this._translate.instant(
                          "experiences_page.detail_cancel_dialog_cancel",
                        ),
                        role: "cancel",
                      },
                      {
                        text: this._translate.instant(
                          "experiences_page.detail_cancel_dialog_confirm",
                        ),
                        role: "destructive",
                        handler: () => {
                          var e;
                          console.log(
                            "Cancelar booking confirmado:",
                            null === (e = this.booking) || void 0 === e
                              ? void 0
                              : e.ref,
                          );
                        },
                      },
                    ],
                  })).present();
                });
              }
              leaveReview() {
                var e;
                console.log(
                  "Abrir review flow",
                  null === (e = this.booking) || void 0 === e ? void 0 : e.ref,
                );
              }
              triggerAction(e) {
                console.log("Action:", e);
              }
              back() {
                this.navCtrl.navigateBack("/experiences-bookings");
              }
              trackByIndex(e) {
                return e;
              }
            }
            return (
              (e.ɵfac = function (n) {
                return new (n || e)(
                  g.Y36(l.D),
                  g.Y36(a.SH),
                  g.Y36(c.gz),
                  g.Y36(a.Br),
                  g.Y36(r.sK),
                );
              }),
              (e.ɵcmp = g.Xpm({
                type: e,
                selectors: [["app-experiences-booking-detail"]],
                decls: 8,
                vars: 4,
                consts: [
                  [1, "ion-no-border"],
                  ["slot", "start"],
                  ["defaultHref", "/experiences-bookings"],
                  ["class", "exp-detail-content", 4, "ngIf"],
                  [1, "exp-detail-content"],
                  [1, "exp-detail__hero"],
                  [1, "exp-detail__circle"],
                  ["name", "checkmark-outline", 4, "ngIf"],
                  ["name", "close-outline", 4, "ngIf"],
                  ["name", "ticket", 4, "ngIf"],
                  [1, "exp-detail__title"],
                  [3, "ngSwitch"],
                  [4, "ngSwitchCase"],
                  [4, "ngSwitchDefault"],
                  [1, "exp-detail__subtitle"],
                  [1, "exp-detail__ref"],
                  ["class", "exp-voucher", 4, "ngIf"],
                  ["class", "exp-detail__summary-card", 4, "ngIf"],
                  ["class", "exp-confirmed__section", 4, "ngIf"],
                  [1, "exp-confirmed__section"],
                  [1, "exp-confirmed__section-title"],
                  ["name", "receipt"],
                  [1, "exp-confirmed__receipt-row"],
                  [1, "exp-confirmed__receipt-label"],
                  [1, "exp-confirmed__receipt-value"],
                  [4, "ngIf"],
                  ["class", "exp-detail__cta-section", 4, "ngIf"],
                  [1, "exp-detail__cta-section"],
                  ["type", "button", 1, "exp-detail__back-btn", 3, "click"],
                  ["name", "arrow-back-outline"],
                  ["name", "checkmark-outline"],
                  ["name", "close-outline"],
                  ["name", "ticket"],
                  [1, "exp-voucher"],
                  [1, "exp-voucher__header"],
                  [1, "exp-voucher__brand"],
                  [1, "exp-voucher__status"],
                  [1, "exp-voucher__body"],
                  [1, "exp-voucher__product"],
                  [1, "exp-voucher__destination"],
                  ["name", "location-outline"],
                  [1, "exp-voucher__meta"],
                  [1, "exp-voucher__meta-item"],
                  [1, "exp-voucher__meta-label"],
                  [1, "exp-voucher__meta-value"],
                  [1, "exp-voucher__divider"],
                  [1, "exp-voucher__notch", "exp-voucher__notch--left"],
                  [1, "exp-voucher__dashline"],
                  [1, "exp-voucher__notch", "exp-voucher__notch--right"],
                  [1, "exp-voucher__qr"],
                  [1, "exp-voucher__qr-code"],
                  [
                    "class",
                    "exp-voucher__qr-pixel",
                    3,
                    "is-on",
                    4,
                    "ngFor",
                    "ngForOf",
                    "ngForTrackBy",
                  ],
                  [1, "exp-voucher__qr-note"],
                  [1, "exp-voucher__qr-pixel"],
                  [1, "exp-detail__summary-card"],
                  [1, "exp-detail__summary-media"],
                  ["name", "image"],
                  [1, "exp-detail__summary-body"],
                  [1, "exp-detail__summary-product"],
                  [1, "exp-detail__summary-destination"],
                  [1, "exp-detail__summary-meta"],
                  ["name", "location"],
                  [1, "exp-confirmed__paragraph"],
                  ["name", "shield-checkmark"],
                  ["name", "reload-circle"],
                  [1, "exp-confirmed__actions"],
                  [
                    "type",
                    "button",
                    1,
                    "exp-confirmed__action-btn",
                    3,
                    "click",
                  ],
                  ["name", "calendar-outline"],
                  ["name", "download-outline"],
                  ["name", "share-social-outline"],
                  ["class", "exp-detail__cancel-section", 4, "ngIf"],
                  [1, "exp-detail__cancel-section"],
                  ["type", "button", 1, "exp-detail__cancel-btn", 3, "click"],
                  ["name", "close-circle-outline"],
                  ["type", "button", 1, "exp-detail__review-btn", 3, "click"],
                  ["name", "star"],
                ],
                template: function (e, n) {
                  (1 & e &&
                    (g.TgZ(0, "ion-header", 0),
                    g.TgZ(1, "ion-toolbar"),
                    g.TgZ(2, "ion-buttons", 1),
                    g._UZ(3, "ion-back-button", 2),
                    g.qZA(),
                    g.TgZ(4, "ion-title"),
                    g._uU(5),
                    g.ALo(6, "translate"),
                    g.qZA(),
                    g.qZA(),
                    g.qZA(),
                    g.YNc(7, U, 52, 42, "ion-content", 3)),
                    2 & e &&
                      (g.xp6(5),
                      g.Oqu(
                        g.lcZ(
                          6,
                          2,
                          "experiences_page.booking_detail_page_title",
                        ),
                      ),
                      g.xp6(2),
                      g.Q6J("ngIf", n.booking)));
                },
                directives: [
                  a.Gu,
                  a.sr,
                  a.Sm,
                  a.oU,
                  a.cs,
                  a.wd,
                  o.O5,
                  a.W2,
                  o.RF,
                  o.n9,
                  o.ED,
                  a.gu,
                  o.sg,
                ],
                pipes: [r.X$, o.JJ, o.rS, o.uU],
                styles: [
                  '[_nghost-%COMP%]{--exp-g1: linear-gradient(135deg, #5550e2 0%, #391485 100%);--exp-g2: linear-gradient(135deg, #FF7E5F 0%, #FEB47B 100%);--exp-g3: linear-gradient(135deg, #43cea2 0%, #185a9d 100%);--exp-g4: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);--exp-g5: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);--exp-g6: linear-gradient(135deg, #fa709a 0%, #fee140 100%);--exp-g7: linear-gradient(135deg, #30cfd0 0%, #330867 100%);--exp-g8: linear-gradient(135deg, #f6d365 0%, #fda085 100%)}ion-content.exp-detail-content[_ngcontent-%COMP%]{--background: #F7F7F7;--padding-bottom: 48px}.exp-detail__hero[_ngcontent-%COMP%]{color:#fff;padding:32px 20px 28px;text-align:center}.exp-detail__hero[data-status=upcoming][_ngcontent-%COMP%]{background:linear-gradient(180deg,#5550e2 0%,#391485 100%)}.exp-detail__hero[data-status=completed][_ngcontent-%COMP%]{background:linear-gradient(180deg,#2c9b69 0%,#1f8757 100%)}.exp-detail__hero[data-status=cancelled][_ngcontent-%COMP%]{background:linear-gradient(180deg,#6b7280 0%,#374151 100%)}.exp-detail__circle[_ngcontent-%COMP%]{width:72px;height:72px;border-radius:50%;background:rgba(255,255,255,.22);display:inline-flex;align-items:center;justify-content:center;margin-bottom:14px}.exp-detail__circle[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:38px;color:#fff}.exp-detail__title[_ngcontent-%COMP%]{font-family:"Averta",var(--ion-font-family);font-size:24px;font-weight:700;margin:0 0 8px;letter-spacing:-.5px}.exp-detail__subtitle[_ngcontent-%COMP%]{font-size:14px;color:#ffffffeb;margin:0 0 14px;line-height:1.4}.exp-detail__ref[_ngcontent-%COMP%]{display:inline-block;background:rgba(255,255,255,.16);backdrop-filter:blur(4px);padding:6px 14px;border-radius:999px;font-size:12px;color:#fffffff2}.exp-detail__ref[_ngcontent-%COMP%]   strong[_ngcontent-%COMP%]{font-weight:700;font-family:"Averta",var(--ion-font-family);letter-spacing:.5px}.exp-voucher[_ngcontent-%COMP%]{margin:-20px 16px 0;background:#ffffff;border-radius:16px;box-shadow:0 4px 8px #0000001f;overflow:hidden}.exp-voucher__header[_ngcontent-%COMP%]{background:var(--ion-color-dark);color:#fff;padding:12px 16px;display:flex;align-items:center;justify-content:space-between}.exp-voucher__brand[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:8px;gap:8px;font-family:"Averta",var(--ion-font-family);font-size:13px;font-weight:700;letter-spacing:.3px;text-transform:uppercase}.exp-voucher__brand[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px}.exp-voucher__status[_ngcontent-%COMP%]{background:#2c9b69;color:#fff;font-size:11px;font-weight:700;letter-spacing:.3px;text-transform:uppercase;padding:4px 10px;border-radius:999px}.exp-voucher__body[_ngcontent-%COMP%]{padding:18px 16px 20px}.exp-voucher__product[_ngcontent-%COMP%]{font-family:"Averta",var(--ion-font-family);font-size:16px;font-weight:700;color:var(--ion-color-dark);margin:0 0 4px;line-height:1.3}.exp-voucher__destination[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:4px;gap:4px;font-size:12px;color:var(--ion-color-darkgray-alt);margin:0 0 16px}.exp-voucher__destination[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{color:var(--ion-color-primary);font-size:14px}.exp-voucher__meta[_ngcontent-%COMP%]{display:grid;grid-template-columns:1fr 1fr;grid-gap:14px;gap:14px;background:var(--ion-color-light);padding:14px;border-radius:16px}.exp-voucher__meta-label[_ngcontent-%COMP%]{display:block;font-size:10px;font-weight:700;letter-spacing:.3px;text-transform:uppercase;color:var(--ion-color-medium);line-height:1.2;margin-bottom:3px}.exp-voucher__meta-value[_ngcontent-%COMP%]{display:block;font-size:13px;font-weight:700;color:var(--ion-color-dark);line-height:1.3}.exp-voucher__divider[_ngcontent-%COMP%]{display:grid;grid-template-columns:18px 1fr 18px;align-items:center;margin:20px -16px 18px}.exp-voucher__notch[_ngcontent-%COMP%]{width:18px;height:18px;border-radius:50%;background:var(--ion-color-light)}.exp-voucher__dashline[_ngcontent-%COMP%]{border-top:2px dashed var(--ion-color-light-alt);margin:0 -4px}.exp-voucher__qr[_ngcontent-%COMP%]{text-align:center}.exp-voucher__qr-code[_ngcontent-%COMP%]{width:140px;height:140px;margin:0 auto 10px;display:grid;grid-template-columns:repeat(9,1fr);grid-gap:1px;gap:1px;padding:8px;background:#ffffff;border:2px solid var(--ion-color-dark);border-radius:8px}.exp-voucher__qr-pixel[_ngcontent-%COMP%]{background:transparent}.exp-voucher__qr-pixel.is-on[_ngcontent-%COMP%]{background:var(--ion-color-dark)}.exp-voucher__qr-note[_ngcontent-%COMP%]{font-size:11px;color:var(--ion-color-medium);margin:0;font-weight:500}.exp-detail__summary-card[_ngcontent-%COMP%]{margin:-20px 16px 8px;background:#ffffff;border-radius:16px;box-shadow:0 4px 8px #0000001f;overflow:hidden;display:grid;grid-template-columns:100px 1fr}.exp-detail__summary-media[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:center;color:#fff6;font-size:36px}.exp-detail__summary-media[data-gradient="1"][_ngcontent-%COMP%]{background:var(--exp-g1)}.exp-detail__summary-media[data-gradient="2"][_ngcontent-%COMP%]{background:var(--exp-g2)}.exp-detail__summary-media[data-gradient="3"][_ngcontent-%COMP%]{background:var(--exp-g3)}.exp-detail__summary-media[data-gradient="4"][_ngcontent-%COMP%]{background:var(--exp-g4)}.exp-detail__summary-media[data-gradient="5"][_ngcontent-%COMP%]{background:var(--exp-g5)}.exp-detail__summary-media[data-gradient="6"][_ngcontent-%COMP%]{background:var(--exp-g6)}.exp-detail__summary-media[data-gradient="7"][_ngcontent-%COMP%]{background:var(--exp-g7)}.exp-detail__summary-media[data-gradient="8"][_ngcontent-%COMP%]{background:var(--exp-g8)}.exp-detail__summary-body[_ngcontent-%COMP%]{padding:14px;min-width:0}.exp-detail__summary-product[_ngcontent-%COMP%]{font-family:"Averta",var(--ion-font-family);font-size:15px;font-weight:700;color:var(--ion-color-dark);margin:0 0 4px;line-height:1.3}.exp-detail__summary-destination[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:4px;gap:4px;font-size:12px;color:var(--ion-color-darkgray-alt);margin:0 0 6px}.exp-detail__summary-destination[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{color:var(--ion-color-primary);font-size:13px}.exp-detail__summary-meta[_ngcontent-%COMP%]{font-size:12px;color:var(--ion-color-medium);margin:0;font-weight:500}.exp-confirmed__section[_ngcontent-%COMP%]{background:#ffffff;margin-top:8px;padding:18px 16px;border-bottom:1px solid var(--ion-color-light)}.exp-confirmed__section[_ngcontent-%COMP%]:last-of-type{border-bottom:none}.exp-confirmed__section-title[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:8px;gap:8px;font-family:"Averta",var(--ion-font-family);font-size:15px;font-weight:700;color:var(--ion-color-dark);margin:0 0 8px}.exp-confirmed__section-title[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{color:var(--ion-color-primary);font-size:20px}.exp-confirmed__paragraph[_ngcontent-%COMP%]{font-size:13px;color:var(--ion-color-darkgray-alt);margin:0;line-height:1.5}.exp-confirmed__receipt-row[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;font-size:14px;padding:6px 0}.exp-confirmed__receipt-label[_ngcontent-%COMP%]{color:var(--ion-color-darkgray-alt)}.exp-confirmed__receipt-value[_ngcontent-%COMP%]{color:var(--ion-color-dark);font-weight:700}.exp-confirmed__actions[_ngcontent-%COMP%]{display:grid;grid-template-columns:repeat(3,1fr);grid-gap:8px;gap:8px;padding:18px 16px 14px}.exp-confirmed__action-btn[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:center;grid-gap:6px;gap:6px;padding:14px 8px;background:#ffffff;border:1.5px solid var(--rr-input-border);border-radius:16px;color:var(--ion-color-dark);font-family:"Averta",var(--ion-font-family);font-size:11px;font-weight:600;cursor:pointer}.exp-confirmed__action-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:22px;color:var(--ion-color-primary)}.exp-detail__cancel-section[_ngcontent-%COMP%]{padding:8px 16px 0;text-align:center}.exp-detail__cancel-btn[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:6px;gap:6px;background:transparent;color:#e74c3c;border:none;font-family:"Averta",var(--ion-font-family);font-size:14px;font-weight:600;padding:10px 18px;cursor:pointer}.exp-detail__cancel-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px}.exp-detail__cta-section[_ngcontent-%COMP%]{padding:8px 16px 0;text-align:center}.exp-detail__review-btn[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:8px;gap:8px;background:#FF8A00;color:#fff;border:none;padding:12px 22px;border-radius:var(--rr-btn-radius-pill);font-family:"Averta",var(--ion-font-family);font-size:var(--rr-btn-font-size);font-weight:var(--rr-btn-font-weight);cursor:pointer}.exp-detail__review-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:16px}.exp-detail__back-btn[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:6px;gap:6px;background:transparent;color:var(--ion-color-primary);border:none;font-family:"Averta",var(--ion-font-family);font-size:14px;font-weight:600;padding:12px 18px;cursor:pointer}.exp-detail__back-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:16px}',
                ],
                changeDetection: 0,
              })),
              e
            );
          })(),
        },
      ];
      let z = (() => {
          class e {}
          return (
            (e.ɵfac = function (n) {
              return new (n || e)();
            }),
            (e.ɵmod = g.oAB({ type: e })),
            (e.ɵinj = g.cJS({ imports: [[c.Bz.forChild(L)], c.Bz] })),
            e
          );
        })(),
        I = (() => {
          class e {}
          return (
            (e.ɵfac = function (n) {
              return new (n || e)();
            }),
            (e.ɵmod = g.oAB({ type: e })),
            (e.ɵinj = g.cJS({ imports: [[o.ez, i.u5, a.Pc, z, r.aw]] })),
            e
          );
        })();
    },
  },
]);
