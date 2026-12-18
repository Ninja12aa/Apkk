"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [2938],
  {
    52938: function (t, s, n) {
      (n.r(s),
        n.d(s, {
          SpamShieldHistoryPageModule: function () {
            return b;
          },
        }));
      var i = n(38583),
        o = n(94490),
        e = n(5469),
        r = n(34481),
        a = n(97582),
        c = n(88720),
        l = n(28407);
      function d(t, s) {
        (1 & t &&
          (c.TgZ(0, "div", 15),
          c.TgZ(1, "div", 16),
          c.TgZ(2, "div", 17),
          c.TgZ(3, "div", 18),
          c._UZ(4, "ion-skeleton-text", 19),
          c.qZA(),
          c.TgZ(5, "div", 20),
          c._UZ(6, "ion-skeleton-text", 21),
          c.qZA(),
          c.qZA(),
          c._UZ(7, "ion-skeleton-text", 22),
          c.qZA(),
          c._UZ(8, "ion-skeleton-text", 23),
          c.qZA()),
          2 & t &&
            (c.xp6(4),
            c.Q6J("animated", !0),
            c.xp6(2),
            c.Q6J("animated", !0),
            c.xp6(1),
            c.Q6J("animated", !0),
            c.xp6(1),
            c.Q6J("animated", !0)));
      }
      function h(t, s) {
        if (
          (1 & t && (c.ynx(0), c.YNc(1, d, 9, 4, "div", 14), c.BQk()), 2 & t)
        ) {
          const t = c.oxw();
          (c.xp6(1), c.Q6J("ngForOf", t.skeletonSlots));
        }
      }
      function g(t, s) {
        (1 & t &&
          (c.TgZ(0, "div", 24),
          c._UZ(1, "ion-icon", 25),
          c.TgZ(2, "div", 26),
          c._uU(3),
          c.ALo(4, "translate"),
          c.qZA(),
          c.TgZ(5, "div", 27),
          c._uU(6),
          c.ALo(7, "translate"),
          c.qZA(),
          c.qZA()),
          2 & t &&
            (c.xp6(3),
            c.Oqu(c.lcZ(4, 2, "spam_shield_history.empty_title")),
            c.xp6(3),
            c.Oqu(c.lcZ(7, 4, "spam_shield_history.empty_sub"))));
      }
      function p(t, s) {
        if ((1 & t && (c.TgZ(0, "span", 38), c._uU(1), c.qZA()), 2 & t)) {
          const t = c.oxw().$implicit;
          (c.xp6(1), c.Oqu(t.risk_score));
        }
      }
      function _(t, s) {
        if ((1 & t && (c.TgZ(0, "span", 39), c._uU(1), c.qZA()), 2 & t)) {
          const t = c.oxw().$implicit;
          (c.xp6(1), c.Oqu(t.label));
        }
      }
      function u(t, s) {
        if (
          (1 & t &&
            (c.TgZ(0, "span", 40), c._uU(1), c.ALo(2, "translate"), c.qZA()),
          2 & t)
        ) {
          const t = c.oxw().$implicit;
          (c.xp6(1),
            c.hij(
              " ",
              c.lcZ(2, 1, "spam_shield_history.verdict_" + t.verdict),
              " ",
            ));
        }
      }
      function x(t, s) {
        if (1 & t) {
          const t = c.EpF();
          (c.TgZ(0, "ion-item-sliding"),
            c.TgZ(1, "ion-item", 28),
            c.TgZ(2, "div", 16),
            c.TgZ(3, "div", 17),
            c.TgZ(4, "div", 18),
            c.TgZ(5, "span", 29),
            c._uU(6),
            c.qZA(),
            c.YNc(7, p, 2, 1, "span", 30),
            c.qZA(),
            c.TgZ(8, "div", 20),
            c.YNc(9, _, 2, 1, "span", 31),
            c.YNc(10, u, 3, 3, "span", 32),
            c.qZA(),
            c.qZA(),
            c.TgZ(11, "span", 33),
            c._uU(12),
            c.qZA(),
            c.qZA(),
            c.TgZ(13, "button", 34),
            c.NdJ("click", function () {
              const s = c.CHM(t).$implicit;
              return c.oxw().onWhitelistTap(s);
            }),
            c._UZ(14, "ion-icon", 35),
            c.qZA(),
            c.qZA(),
            c.TgZ(15, "ion-item-options", 36),
            c.TgZ(16, "ion-item-option", 37),
            c.NdJ("click", function () {
              const s = c.CHM(t).$implicit;
              return c.oxw().onWhitelistTap(s);
            }),
            c._uU(17),
            c.ALo(18, "translate"),
            c.qZA(),
            c.qZA(),
            c.qZA());
        }
        if (2 & t) {
          const t = s.$implicit,
            n = c.oxw();
          (c.xp6(6),
            c.Oqu(t.phone),
            c.xp6(1),
            c.Q6J("ngIf", t.risk_score),
            c.xp6(2),
            c.Q6J("ngIf", t.label),
            c.xp6(1),
            c.Q6J("ngIf", !t.label),
            c.xp6(2),
            c.Oqu(n.formatDate(t.blocked_at)),
            c.xp6(5),
            c.hij(
              " ",
              c.lcZ(18, 6, "spam_shield_history.action_whitelist"),
              " ",
            ));
        }
      }
      const f = [
        {
          path: "",
          component: (() => {
            class t {
              constructor(t, s, n, i, o, e) {
                ((this.cdr = t),
                  (this.navCtrl = s),
                  (this.toastCtrl = n),
                  (this.alertCtrl = i),
                  (this.translate = o),
                  (this.spam = e),
                  (this.rows = []),
                  (this.page = 1),
                  (this.isLoading = !1),
                  (this.hasMore = !0),
                  (this.isInitialLoad = !0),
                  (this.initialLoadStart = 0),
                  (this.skeletonSlots = Array.from({ length: 8 })));
              }
              ngOnInit() {
                ((this.initialLoadStart = Date.now()), this.loadPage(1));
              }
              back() {
                this.navCtrl.navigateBack("/spam-shield");
              }
              doRefresh(t) {
                var s;
                return (0, a.mG)(this, void 0, void 0, function* () {
                  ((this.rows = []),
                    (this.page = 1),
                    (this.hasMore = !0),
                    yield this.loadPage(1),
                    (null === (s = null == t ? void 0 : t.target) ||
                    void 0 === s
                      ? void 0
                      : s.complete) && t.target.complete());
                });
              }
              doInfiniteScroll(t) {
                var s, n;
                return (0, a.mG)(this, void 0, void 0, function* () {
                  this.hasMore && !this.isLoading
                    ? (yield this.loadPage(this.page + 1),
                      (null === (n = null == t ? void 0 : t.target) ||
                      void 0 === n
                        ? void 0
                        : n.complete) && t.target.complete())
                    : (null === (s = null == t ? void 0 : t.target) ||
                      void 0 === s
                        ? void 0
                        : s.complete) && t.target.complete();
                });
              }
              loadPage(s) {
                var n;
                return (0, a.mG)(this, void 0, void 0, function* () {
                  ((this.isLoading = !0), this.cdr.markForCheck());
                  try {
                    const i = yield this.spam
                        .loadHistory(s, 50, !1)
                        .toPromise(),
                      o =
                        null !== (n = null == i ? void 0 : i.results) &&
                        void 0 !== n
                          ? n
                          : [];
                    ((this.rows = 1 === s ? o : this.rows.concat(o)),
                      (this.page = s),
                      (this.hasMore = 50 === o.length));
                  } catch (i) {
                    this.hasMore = !1;
                  } finally {
                    if (
                      ((this.isLoading = !1), this.isInitialLoad && 1 === s)
                    ) {
                      const s = Date.now() - this.initialLoadStart,
                        n = t.MIN_SKELETON_MS - s;
                      n > 0
                        ? setTimeout(() => {
                            ((this.isInitialLoad = !1),
                              this.cdr.markForCheck());
                          }, n)
                        : (this.isInitialLoad = !1);
                    }
                    this.cdr.markForCheck();
                  }
                });
              }
              onWhitelistTap(t) {
                return (0, a.mG)(this, void 0, void 0, function* () {
                  yield (yield this.alertCtrl.create({
                    cssClass: "custom-alert",
                    header: this.translate.instant(
                      "spam_shield_history.whitelist_header",
                    ),
                    message: this.translate.instant(
                      "spam_shield_history.whitelist_msg",
                      { phone: t.phone },
                    ),
                    buttons: [
                      {
                        text: this.translate.instant(
                          "spam_shield_history.whitelist_cancel",
                        ),
                        role: "cancel",
                      },
                      {
                        text: this.translate.instant(
                          "spam_shield_history.whitelist_confirm",
                        ),
                        cssClass: "custom-alert-accept-btn",
                        handler: () => {
                          this.confirmWhitelist(t);
                        },
                      },
                    ],
                  })).present();
                });
              }
              confirmWhitelist(t) {
                return (0, a.mG)(this, void 0, void 0, function* () {
                  try {
                    (yield this.spam.whitelistBlockedCall(t.id),
                      (this.rows = this.rows.filter((s) => s.id !== t.id)),
                      this.cdr.markForCheck(),
                      yield this.showToast(
                        "spam_shield_history.whitelist_success",
                        "success",
                      ));
                  } catch (s) {
                    yield this.showToast(
                      "spam_shield_history.whitelist_failed",
                      "danger",
                    );
                  }
                });
              }
              trackById(t, s) {
                return s.id;
              }
              formatDate(t) {
                try {
                  return new Date(t).toLocaleString(void 0, {
                    month: "short",
                    day: "numeric",
                    hour: "2-digit",
                    minute: "2-digit",
                  });
                } catch (s) {
                  return t;
                }
              }
              showToast(t, s) {
                return (0, a.mG)(this, void 0, void 0, function* () {
                  yield (yield this.toastCtrl.create({
                    message: this.translate.instant(t),
                    duration: 2400,
                    position: "top",
                    color: s,
                  })).present();
                });
              }
            }
            return (
              (t.MIN_SKELETON_MS = 400),
              (t.ɵfac = function (s) {
                return new (s || t)(
                  c.Y36(c.sBO),
                  c.Y36(o.SH),
                  c.Y36(o.yF),
                  c.Y36(o.Br),
                  c.Y36(e.sK),
                  c.Y36(l.W),
                );
              }),
              (t.ɵcmp = c.Xpm({
                type: t,
                selectors: [["app-spam-shield-history"]],
                decls: 19,
                vars: 8,
                consts: [
                  [1, "ion-no-border", "ssh-header"],
                  [1, "ssh-toolbar"],
                  ["slot", "start"],
                  ["fill", "clear", 1, "ssh-back", 3, "click"],
                  ["name", "chevron-back-outline", "slot", "icon-only"],
                  [1, "ssh-title"],
                  ["slot", "end"],
                  ["fullscreen", "", 1, "ssh-content"],
                  ["slot", "fixed", 3, "ionRefresh"],
                  [1, "ssh"],
                  [4, "ngIf"],
                  ["class", "ssh__empty", 4, "ngIf"],
                  [4, "ngFor", "ngForOf", "ngForTrackBy"],
                  [3, "disabled", "ionInfinite"],
                  [
                    "class",
                    "ssh__row ssh__row--skeleton",
                    4,
                    "ngFor",
                    "ngForOf",
                  ],
                  [1, "ssh__row", "ssh__row--skeleton"],
                  [1, "ssh__row-body"],
                  [1, "ssh__row-left"],
                  [1, "ssh__row-top"],
                  [1, "ssh__sk-phone", 3, "animated"],
                  [1, "ssh__row-mid"],
                  [1, "ssh__sk-label", 3, "animated"],
                  [1, "ssh__sk-date", 3, "animated"],
                  [1, "ssh__sk-btn", 3, "animated"],
                  [1, "ssh__empty"],
                  ["name", "checkmark-circle-outline"],
                  [1, "ssh__empty-title"],
                  [1, "ssh__empty-sub"],
                  ["lines", "none", 1, "ssh__row"],
                  [1, "ssh__row-phone"],
                  ["class", "ssh__row-risk", 4, "ngIf"],
                  ["class", "ssh__row-label", 4, "ngIf"],
                  ["class", "ssh__row-verdict", 4, "ngIf"],
                  [1, "ssh__row-date"],
                  [
                    "slot",
                    "end",
                    "type",
                    "button",
                    1,
                    "ssh__row-btn",
                    3,
                    "click",
                  ],
                  ["src", "assets/imgs/spam-shield/call-block.svg"],
                  ["side", "end"],
                  ["color", "success", 3, "click"],
                  [1, "ssh__row-risk"],
                  [1, "ssh__row-label"],
                  [1, "ssh__row-verdict"],
                ],
                template: function (t, s) {
                  (1 & t &&
                    (c.TgZ(0, "ion-header", 0),
                    c.TgZ(1, "ion-toolbar", 1),
                    c.TgZ(2, "ion-buttons", 2),
                    c.TgZ(3, "ion-button", 3),
                    c.NdJ("click", function () {
                      return s.back();
                    }),
                    c._UZ(4, "ion-icon", 4),
                    c.qZA(),
                    c.qZA(),
                    c.TgZ(5, "ion-title", 5),
                    c._uU(6),
                    c.ALo(7, "translate"),
                    c.qZA(),
                    c.TgZ(8, "ion-buttons", 6),
                    c._UZ(9, "ion-button"),
                    c.qZA(),
                    c.qZA(),
                    c.qZA(),
                    c.TgZ(10, "ion-content", 7),
                    c.TgZ(11, "ion-refresher", 8),
                    c.NdJ("ionRefresh", function (t) {
                      return s.doRefresh(t);
                    }),
                    c._UZ(12, "ion-refresher-content"),
                    c.qZA(),
                    c.TgZ(13, "div", 9),
                    c.YNc(14, h, 2, 1, "ng-container", 10),
                    c.YNc(15, g, 8, 6, "div", 11),
                    c.YNc(16, x, 19, 8, "ion-item-sliding", 12),
                    c.qZA(),
                    c.TgZ(17, "ion-infinite-scroll", 13),
                    c.NdJ("ionInfinite", function (t) {
                      return s.doInfiniteScroll(t);
                    }),
                    c._UZ(18, "ion-infinite-scroll-content"),
                    c.qZA(),
                    c.qZA()),
                    2 & t &&
                      (c.xp6(6),
                      c.Oqu(c.lcZ(7, 6, "spam_shield_history.header_title")),
                      c.xp6(8),
                      c.Q6J("ngIf", s.isInitialLoad),
                      c.xp6(1),
                      c.Q6J(
                        "ngIf",
                        !s.isInitialLoad && !s.isLoading && 0 === s.rows.length,
                      ),
                      c.xp6(1),
                      c.Q6J("ngForOf", s.rows)("ngForTrackBy", s.trackById),
                      c.xp6(1),
                      c.Q6J("disabled", !s.hasMore)));
                },
                directives: [
                  o.Gu,
                  o.sr,
                  o.Sm,
                  o.YG,
                  o.gu,
                  o.wd,
                  o.W2,
                  o.nJ,
                  o.Wo,
                  i.O5,
                  i.sg,
                  o.ju,
                  o.MB,
                  o.CK,
                  o.td,
                  o.Ie,
                  o.IK,
                  o.u8,
                ],
                pipes: [e.X$],
                styles: [
                  '@charset "UTF-8";[_nghost-%COMP%]{--ss-bg: #fafbfd;--ss-surface: #ffffff;--ss-border: #E7EBF1;--ss-text: #1E1946;--ss-text-dim: rgba(30, 25, 70, .6);--ss-brand: #6466E9;--ss-danger: #eb445a;--ss-success: #2dd36f}[_nghost-%COMP%]   ion-header[_ngcontent-%COMP%]{background:var(--ss-bg)}[_nghost-%COMP%]   ion-header[_ngcontent-%COMP%]:after{display:none!important}[_nghost-%COMP%]   ion-toolbar[_ngcontent-%COMP%]{--background: var(--ss-bg);--color: var(--ss-text);--border-color: transparent;--border-width: 0;--min-height: 52px;--padding-top: env(safe-area-inset-top, 0px)}[_nghost-%COMP%]   ion-toolbar[_ngcontent-%COMP%]   ion-title[_ngcontent-%COMP%], [_nghost-%COMP%]   ion-toolbar[_ngcontent-%COMP%]   ion-button[_ngcontent-%COMP%], [_nghost-%COMP%]   ion-toolbar[_ngcontent-%COMP%]   ion-back-button[_ngcontent-%COMP%]{--color: var(--ss-text);color:var(--ss-text)}.ssh-title[_ngcontent-%COMP%]{font-weight:800;letter-spacing:.2px;color:var(--ss-text)}.ssh-back[_ngcontent-%COMP%]{--color: var(--ss-text)}.ssh-content[_ngcontent-%COMP%]{--background: var(--ss-bg);background:var(--ss-bg)}.ssh[_ngcontent-%COMP%]{padding:20px 0;max-width:640px;margin:0 auto}.ssh__empty[_ngcontent-%COMP%]{text-align:center;padding:60px 20px;color:var(--ss-text-dim)}.ssh__empty[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:56px;color:var(--ss-success);margin-bottom:12px;filter:drop-shadow(0 4px 12px rgba(45,211,111,.2))}.ssh__empty-title[_ngcontent-%COMP%]{font-size:16px;font-weight:700;color:var(--ss-text);margin-bottom:4px}.ssh__empty-sub[_ngcontent-%COMP%]{font-size:13px;color:var(--ss-text-dim)}.ssh__row[_ngcontent-%COMP%]{--background: var(--ss-surface);--border-radius: 16px;--padding-start: 14px;--inner-padding-end: 8px;--min-height: 72px;margin-bottom:8px;border:1px solid var(--ss-border);border-radius:16px;overflow:hidden;box-shadow:0 2px 8px #1e19460a}.ssh__row-body[_ngcontent-%COMP%]{flex:1;display:flex;flex-direction:row;align-items:center;grid-gap:12px;gap:12px;padding:10px 0}.ssh__row-left[_ngcontent-%COMP%]{flex:1;min-width:0;display:flex;flex-direction:column;grid-gap:4px;gap:4px}.ssh__row-top[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:8px;gap:8px}.ssh__row-phone[_ngcontent-%COMP%]{font-size:15px;font-weight:700;color:var(--ss-text);letter-spacing:.4px}.ssh__row-risk[_ngcontent-%COMP%]{padding:2px 8px;border-radius:999px;background:rgba(235,68,90,.1);border:1px solid rgba(235,68,90,.3);color:#b71c2c;font-size:11px;font-weight:700}.ssh__row-mid[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:8px;gap:8px}.ssh__row-label[_ngcontent-%COMP%], .ssh__row-verdict[_ngcontent-%COMP%]{font-size:12px;color:#1e1946bf}.ssh__row-date[_ngcontent-%COMP%]{color:var(--ss-text-dim);font-size:11px;font-weight:500;white-space:nowrap;flex-shrink:0}.ssh__row-btn[_ngcontent-%COMP%]{width:36px;height:36px;border-radius:999px;background:rgba(45,211,111,.1);border:1px solid rgba(45,211,111,.28);color:var(--ss-success);display:flex;align-items:center;justify-content:center}.ssh__row-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px}.ssh__row--skeleton[_ngcontent-%COMP%]{min-height:72px;padding:14px;background:var(--ss-surface);border:1px solid var(--ss-border);border-radius:16px;margin-bottom:8px;box-shadow:0 2px 8px #1e19460a;display:flex;align-items:center;grid-gap:12px;gap:12px}.ssh__row--skeleton[_ngcontent-%COMP%]   .ssh__row-body[_ngcontent-%COMP%]{padding:0}.ssh__row--skeleton[_ngcontent-%COMP%]   ion-skeleton-text[_ngcontent-%COMP%]{--background: rgba(30, 25, 70, .08);--background-rgb: 30, 25, 70;border-radius:6px;margin:0}.ssh__sk-phone[_ngcontent-%COMP%]{width:120px;height:14px}.ssh__sk-label[_ngcontent-%COMP%]{width:90px;height:11px}.ssh__sk-date[_ngcontent-%COMP%]{width:52px;height:11px;flex-shrink:0}.ssh__sk-btn[_ngcontent-%COMP%]{width:36px;height:36px;border-radius:999px!important;flex-shrink:0;--background: rgba(45, 211, 111, .12);--background-rgb: 45, 211, 111}',
                ],
                changeDetection: 0,
              })),
              t
            );
          })(),
        },
      ];
      let m = (() => {
          class t {}
          return (
            (t.ɵfac = function (s) {
              return new (s || t)();
            }),
            (t.ɵmod = c.oAB({ type: t })),
            (t.ɵinj = c.cJS({ imports: [[r.Bz.forChild(f)], r.Bz] })),
            t
          );
        })(),
        b = (() => {
          class t {}
          return (
            (t.ɵfac = function (s) {
              return new (s || t)();
            }),
            (t.ɵmod = c.oAB({ type: t })),
            (t.ɵinj = c.cJS({ imports: [[i.ez, o.Pc, e.aw, m]] })),
            t
          );
        })();
    },
  },
]);
