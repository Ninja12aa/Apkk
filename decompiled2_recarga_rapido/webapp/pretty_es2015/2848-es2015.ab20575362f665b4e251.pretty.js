"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [2848],
  {
    62848: function (n, t, o) {
      (o.r(t),
        o.d(t, {
          GiftCardHelpPageModule: function () {
            return C;
          },
        }));
      var e = o(38583),
        i = o(3679),
        a = o(5469),
        r = o(94490),
        c = o(34481),
        s = o(85650),
        l = o(88720),
        p = o(88270),
        g = o(77466),
        d = o(49318);
      function f(n, t) {
        1 & n &&
          (l.TgZ(0, "div", 16),
          l.TgZ(1, "div", 17),
          l._UZ(2, "div", 18),
          l._UZ(3, "div", 19),
          l.qZA(),
          l.qZA());
      }
      const u = function () {
        return [1, 2, 3, 4, 5];
      };
      function h(n, t) {
        (1 & n && (l.TgZ(0, "div", 14), l.YNc(1, f, 4, 0, "div", 15), l.qZA()),
          2 & n && (l.xp6(1), l.Q6J("ngForOf", l.DdM(1, u))));
      }
      function x(n, t) {
        if ((1 & n && (l.TgZ(0, "p", 25), l._uU(1), l.qZA()), 2 & n)) {
          const n = l.oxw().$implicit;
          (l.xp6(1), l.Oqu(n.a));
        }
      }
      function q(n, t) {
        if (1 & n) {
          const n = l.EpF();
          (l.TgZ(0, "div", 21),
            l.TgZ(1, "button", 22),
            l.NdJ("click", function () {
              const t = l.CHM(n).index;
              return l.oxw(2).toggleFaq(t);
            }),
            l.TgZ(2, "span"),
            l._uU(3),
            l.qZA(),
            l._UZ(4, "ion-icon", 23),
            l.qZA(),
            l.YNc(5, x, 2, 1, "p", 24),
            l.qZA());
        }
        if (2 & n) {
          const n = t.$implicit;
          (l.ekj("open", n.open),
            l.xp6(3),
            l.Oqu(n.q),
            l.xp6(1),
            l.Q6J(
              "name",
              n.open ? "chevron-up-outline" : "chevron-down-outline",
            ),
            l.xp6(1),
            l.Q6J("ngIf", n.open));
        }
      }
      function b(n, t) {
        if (
          (1 & n &&
            (l.TgZ(0, "div", 14), l.YNc(1, q, 6, 5, "div", 20), l.qZA()),
          2 & n)
        ) {
          const n = l.oxw();
          (l.xp6(1), l.Q6J("ngForOf", n.faqs)("ngForTrackBy", n.trackByFaq));
        }
      }
      const k = function (n) {
          return { "header-bg": n };
        },
        m = [
          {
            path: "",
            component: (() => {
              class n {
                constructor(n, t, o, e) {
                  ((this.navCtrl = n),
                    (this._utilsService = t),
                    (this._giftCardsService = o),
                    (this.cdr = e),
                    (this.scrollHeader = !1),
                    (this.loading = !0),
                    (this.faqs = []));
                }
                ionViewDidEnter() {
                  this.loadFaqs();
                }
                loadFaqs() {
                  ((this.loading = !0),
                    this.cdr.markForCheck(),
                    this._giftCardsService.getVoucherFaqs().subscribe(
                      (n) => {
                        const t = Array.isArray(null == n ? void 0 : n.data)
                          ? n.data
                          : [];
                        ((this.faqs = t.map((n) => ({
                          id: (null == n ? void 0 : n.id) || "",
                          q: (null == n ? void 0 : n.q) || "",
                          a: (null == n ? void 0 : n.a) || "",
                          open: !1,
                        }))),
                          (this.loading = !1),
                          this.cdr.markForCheck());
                      },
                      (n) => {
                        ((this.faqs = []),
                          (this.loading = !1),
                          this.cdr.markForCheck());
                      },
                    ));
                }
                goBack() {
                  this.navCtrl.back();
                }
                toggleFaq(n) {
                  ((this.faqs[n].open = !this.faqs[n].open),
                    this.cdr.markForCheck());
                }
                openChat() {
                  this._utilsService.openSupportChat();
                }
                trackByFaq(n, t) {
                  return t.id || n;
                }
                onScroll(n) {
                  ((this.scrollHeader = n.detail.scrollTop >= s.V),
                    this.cdr.markForCheck());
                }
              }
              return (
                (n.ɵfac = function (t) {
                  return new (t || n)(
                    l.Y36(r.SH),
                    l.Y36(p.F),
                    l.Y36(g.M),
                    l.Y36(l.sBO),
                  );
                }),
                (n.ɵcmp = l.Xpm({
                  type: n,
                  selectors: [["app-gift-card-help"]],
                  viewQuery: function (n, t) {
                    if ((1 & n && l.Gf(r.W2, 5), 2 & n)) {
                      let n;
                      l.iGM((n = l.CRH())) && (t.content = n.first);
                    }
                  },
                  decls: 26,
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
                    ["slot", "end"],
                    [2, "width", "50px"],
                    [1, "ion-padding", 3, "scrollEvents", "ionScroll"],
                    [1, "help-subtitle"],
                    ["class", "faq-list", 4, "ngIf"],
                    [1, "contact-card"],
                    [
                      "expand",
                      "block",
                      1,
                      "custom-btn",
                      "chat-support-btn",
                      3,
                      "click",
                    ],
                    ["name", "chatbubble-ellipses-outline", "slot", "start"],
                    [1, "gc-bottom-tabs"],
                    ["active", "help"],
                    [1, "faq-list"],
                    ["class", "faq-item skel", 4, "ngFor", "ngForOf"],
                    [1, "faq-item", "skel"],
                    [1, "faq-q-skel"],
                    [1, "skel-line", "skel-shimmer"],
                    [1, "skel-icon", "skel-shimmer"],
                    [
                      "class",
                      "faq-item",
                      3,
                      "open",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [1, "faq-item"],
                    ["type", "button", 1, "faq-q", 3, "click"],
                    [3, "name"],
                    ["class", "faq-a", 4, "ngIf"],
                    [1, "faq-a"],
                  ],
                  template: function (n, t) {
                    (1 & n &&
                      (l.TgZ(0, "ion-header", 0),
                      l.TgZ(1, "ion-toolbar"),
                      l.TgZ(2, "ion-buttons", 1),
                      l.TgZ(3, "ion-button", 2),
                      l.NdJ("click", function () {
                        return t.goBack();
                      }),
                      l._UZ(4, "ion-icon", 3),
                      l.qZA(),
                      l.qZA(),
                      l.TgZ(5, "ion-title"),
                      l._uU(6),
                      l.ALo(7, "translate"),
                      l.qZA(),
                      l.TgZ(8, "ion-buttons", 4),
                      l._UZ(9, "ion-button", 5),
                      l.qZA(),
                      l.qZA(),
                      l.qZA(),
                      l.TgZ(10, "ion-content", 6),
                      l.NdJ("ionScroll", function (n) {
                        return t.onScroll(n);
                      }),
                      l.TgZ(11, "h2", 7),
                      l._uU(12),
                      l.ALo(13, "translate"),
                      l.qZA(),
                      l.YNc(14, h, 2, 2, "div", 8),
                      l.YNc(15, b, 2, 2, "div", 8),
                      l.TgZ(16, "div", 9),
                      l.TgZ(17, "h3"),
                      l._uU(18),
                      l.ALo(19, "translate"),
                      l.qZA(),
                      l.TgZ(20, "ion-button", 10),
                      l.NdJ("click", function () {
                        return t.openChat();
                      }),
                      l._UZ(21, "ion-icon", 11),
                      l._uU(22),
                      l.ALo(23, "translate"),
                      l.qZA(),
                      l.qZA(),
                      l.qZA(),
                      l.TgZ(24, "ion-footer", 12),
                      l._UZ(25, "app-gift-card-tabs", 13),
                      l.qZA()),
                      2 & n &&
                        (l.Q6J("ngClass", l.VKq(16, k, t.scrollHeader)),
                        l.xp6(6),
                        l.Oqu(l.lcZ(7, 8, "gift_card_help_page.title")),
                        l.xp6(4),
                        l.Q6J("scrollEvents", !0),
                        l.xp6(2),
                        l.Oqu(l.lcZ(13, 10, "gift_card_help_page.subtitle")),
                        l.xp6(2),
                        l.Q6J("ngIf", t.loading),
                        l.xp6(1),
                        l.Q6J("ngIf", !t.loading && t.faqs.length > 0),
                        l.xp6(3),
                        l.Oqu(
                          l.lcZ(19, 12, "gift_card_help_page.contact_title"),
                        ),
                        l.xp6(4),
                        l.hij(
                          " ",
                          l.lcZ(23, 14, "gift_card_help_page.contact_btn"),
                          " ",
                        )));
                  },
                  directives: [
                    r.Gu,
                    e.mk,
                    r.sr,
                    r.Sm,
                    r.YG,
                    r.gu,
                    r.wd,
                    r.W2,
                    e.O5,
                    r.fr,
                    d.w,
                    e.sg,
                  ],
                  pipes: [a.X$],
                  styles: [
                    '@charset "UTF-8";ion-content[_ngcontent-%COMP%]{--background: #FAFAFC}ion-content[_ngcontent-%COMP%]::part(scroll){padding-bottom:100px}.help-subtitle[_ngcontent-%COMP%]{font-size:13px;font-weight:700;color:var(--ion-color-darkgray-alt);text-transform:uppercase;letter-spacing:.4px;margin:0 0 12px 4px}.faq-list[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:10px;gap:10px;margin-bottom:24px}.faq-item[_ngcontent-%COMP%]{background:#ffffff;border:1px solid #E9ECF4;border-radius:14px;box-shadow:0 1px 4px #0000000a;overflow:hidden;transition:box-shadow .2s ease}.faq-item.open[_ngcontent-%COMP%]{box-shadow:0 4px 14px rgba(var(--ion-color-primary-rgb),.1)}.faq-item.skel[_ngcontent-%COMP%]{pointer-events:none}.faq-q-skel[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;grid-gap:12px;gap:12px;padding:18px 16px}.faq-q-skel[_ngcontent-%COMP%]   .skel-line[_ngcontent-%COMP%]{flex:1;height:12px;border-radius:6px;background:#EEF0F6}.faq-q-skel[_ngcontent-%COMP%]   .skel-icon[_ngcontent-%COMP%]{width:18px;height:18px;border-radius:50%;background:#EEF0F6;flex-shrink:0}.skel-shimmer[_ngcontent-%COMP%]{position:relative;overflow:hidden}.skel-shimmer[_ngcontent-%COMP%]:after{content:"";position:absolute;inset:0;background:linear-gradient(90deg,transparent,rgba(255,255,255,.7),transparent);transform:translate(-100%);animation:skel-shimmer 1.4s ease-in-out infinite}@keyframes skel-shimmer{to{transform:translate(100%)}}.faq-q[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;grid-gap:12px;gap:12px;width:100%;background:transparent;border:0;padding:14px 16px;cursor:pointer;text-align:left}.faq-q[_ngcontent-%COMP%]   span[_ngcontent-%COMP%]{flex:1;font-size:14px;font-weight:700;color:#1d1f28;line-height:1.4}.faq-q[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:var(--ion-color-primary);flex-shrink:0}.faq-a[_ngcontent-%COMP%]{font-size:13px;color:var(--ion-color-darkgray-alt);line-height:1.55;margin:0;padding:0 16px 14px;animation:faqOpen .25s cubic-bezier(.22,1,.36,1)}@keyframes faqOpen{0%{opacity:0;transform:translateY(-4px)}to{opacity:1;transform:translateY(0)}}.contact-card[_ngcontent-%COMP%]{background:#ffffff;border:1px solid #E9ECF4;border-radius:16px;box-shadow:0 1px 6px #0000000d;padding:18px;text-align:center}.contact-card[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{font-size:15px;font-weight:700;color:#1d1f28;margin:12px 0 0}.contact-card[_ngcontent-%COMP%]   ion-button[_ngcontent-%COMP%]{--border-radius: 999px;margin:0;top:25px}.chat-support-btn[_ngcontent-%COMP%]{--background: #F0716B;--background-activated: #D75F5A;--background-hover: #D75F5A;--background-focused: #D75F5A;--color: #ffffff;--box-shadow: 0 8px 18px rgba(240, 113, 107, .3);font-weight:600}',
                  ],
                  changeDetection: 0,
                })),
                n
              );
            })(),
          },
        ];
      let _ = (() => {
        class n {}
        return (
          (n.ɵfac = function (t) {
            return new (t || n)();
          }),
          (n.ɵmod = l.oAB({ type: n })),
          (n.ɵinj = l.cJS({ imports: [[c.Bz.forChild(m)], c.Bz] })),
          n
        );
      })();
      var Z = o(54364);
      let C = (() => {
        class n {}
        return (
          (n.ɵfac = function (t) {
            return new (t || n)();
          }),
          (n.ɵmod = l.oAB({ type: n })),
          (n.ɵinj = l.cJS({ imports: [[e.ez, i.u5, a.aw, r.Pc, _, Z.V]] })),
          n
        );
      })();
    },
  },
]);
