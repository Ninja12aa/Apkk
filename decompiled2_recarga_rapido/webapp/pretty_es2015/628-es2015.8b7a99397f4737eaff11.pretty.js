"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [628],
  {
    50628: function (t, e, n) {
      (n.r(e),
        n.d(e, {
          GiftCardHistoryPageModule: function () {
            return tt;
          },
        }));
      var o = n(38583),
        i = n(3679),
        r = n(5469),
        s = n(94490),
        a = n(34481),
        c = n(97582),
        l = n(85650),
        d = n(34081),
        g = n(88720),
        p = n(88270);
      function h(t, e) {
        if (
          (1 & t && (g.TgZ(0, "div", 16), g._UZ(1, "ion-img", 17), g.qZA()),
          2 & t)
        ) {
          const t = g.oxw();
          (g.xp6(1), g.Q6J("src", t.brandLogo));
        }
      }
      function f(t, e) {
        if ((1 & t && (g.TgZ(0, "span", 18), g._uU(1), g.qZA()), 2 & t)) {
          const t = g.oxw();
          (g.xp6(1), g.Oqu(t.amountLabel));
        }
      }
      function u(t, e) {
        if (1 & t) {
          const t = g.EpF();
          (g.TgZ(0, "div", 20),
            g.TgZ(1, "span", 21),
            g._uU(2),
            g.ALo(3, "translate"),
            g.qZA(),
            g.TgZ(4, "button", 22),
            g.NdJ("click", function () {
              g.CHM(t);
              const e = g.oxw(2);
              return e.copy(e.pin);
            }),
            g.TgZ(5, "span", 23),
            g._uU(6),
            g.qZA(),
            g._UZ(7, "ion-icon", 24),
            g.qZA(),
            g.TgZ(8, "span", 25),
            g._uU(9),
            g.ALo(10, "translate"),
            g.qZA(),
            g.qZA());
        }
        if (2 & t) {
          const t = g.oxw(2);
          (g.xp6(2),
            g.Oqu(g.lcZ(3, 3, "gift_card_redirect_modal.pin_label")),
            g.xp6(4),
            g.Oqu(t.pin),
            g.xp6(3),
            g.Oqu(g.lcZ(10, 5, "gift_card_redirect_modal.pin_hint")));
        }
      }
      function m(t, e) {
        if (1 & t) {
          const t = g.EpF();
          (g.TgZ(0, "div", 19),
            g.TgZ(1, "div", 20),
            g.TgZ(2, "span", 21),
            g._uU(3),
            g.ALo(4, "translate"),
            g.qZA(),
            g.TgZ(5, "button", 22),
            g.NdJ("click", function () {
              g.CHM(t);
              const e = g.oxw();
              return e.copy(e.code);
            }),
            g.TgZ(6, "span", 23),
            g._uU(7),
            g.qZA(),
            g._UZ(8, "ion-icon", 24),
            g.qZA(),
            g.TgZ(9, "span", 25),
            g._uU(10),
            g.ALo(11, "translate"),
            g.qZA(),
            g.qZA(),
            g.YNc(12, u, 11, 7, "div", 26),
            g.qZA());
        }
        if (2 & t) {
          const t = g.oxw();
          (g.xp6(3),
            g.Oqu(g.lcZ(4, 4, "gift_card_redirect_modal.code_label")),
            g.xp6(4),
            g.Oqu(t.code),
            g.xp6(3),
            g.Oqu(g.lcZ(11, 6, "gift_card_redirect_modal.code_hint")),
            g.xp6(2),
            g.Q6J("ngIf", t.pin));
        }
      }
      const x = function (t) {
        return { brand: t };
      };
      function _(t, e) {
        if (
          (1 & t &&
            (g.TgZ(0, "div", 19),
            g.TgZ(1, "p", 27),
            g._UZ(2, "ion-icon", 28),
            g.TgZ(3, "span"),
            g._uU(4),
            g.ALo(5, "translate"),
            g.qZA(),
            g.qZA(),
            g.TgZ(6, "ul", 29),
            g.TgZ(7, "li"),
            g._UZ(8, "ion-icon", 30),
            g._uU(9),
            g.ALo(10, "translate"),
            g.qZA(),
            g.TgZ(11, "li"),
            g._UZ(12, "ion-icon", 30),
            g._uU(13),
            g.ALo(14, "translate"),
            g.qZA(),
            g.TgZ(15, "li"),
            g._UZ(16, "ion-icon", 30),
            g._uU(17),
            g.ALo(18, "translate"),
            g.qZA(),
            g.qZA(),
            g.qZA()),
          2 & t)
        ) {
          const t = g.oxw();
          (g.xp6(4),
            g.Oqu(
              g.xi3(
                5,
                4,
                "gift_card_redirect_modal.desc",
                g.VKq(13, x, t.brandName),
              ),
            ),
            g.xp6(5),
            g.hij(
              " ",
              g.lcZ(10, 7, "gift_card_redirect_modal.bullet_card"),
              " ",
            ),
            g.xp6(4),
            g.hij(
              " ",
              g.lcZ(14, 9, "gift_card_redirect_modal.bullet_pin"),
              " ",
            ),
            g.xp6(4),
            g.hij(
              " ",
              g.lcZ(18, 11, "gift_card_redirect_modal.bullet_barcode"),
              " ",
            ));
        }
      }
      function b(t, e) {
        (1 & t &&
          (g.ynx(0),
          g._UZ(1, "ion-icon", 31),
          g._uU(2),
          g.ALo(3, "translate"),
          g.BQk()),
          2 & t &&
            (g.xp6(2),
            g.hij(" ", g.lcZ(3, 1, "gift_card_redirect_modal.done"), " ")));
      }
      function v(t, e) {
        (1 & t && (g._UZ(0, "ion-icon", 32), g._uU(1), g.ALo(2, "translate")),
          2 & t &&
            (g.xp6(1),
            g.hij(" ", g.lcZ(2, 1, "gift_card_redirect_modal.continue"), " ")));
      }
      let y = (() => {
        class t {
          constructor(t, e) {
            ((this.modalCtrl = t),
              (this._utilsService = e),
              (this.brandName = ""),
              (this.brandLogo = ""),
              (this.amountLabel = ""),
              (this.code = ""),
              (this.pin = ""));
          }
          get isReveal() {
            return !!this.code;
          }
          cancel() {
            this.modalCtrl.dismiss({ confirmed: !1 });
          }
          confirm() {
            this.modalCtrl.dismiss({ confirmed: !0 });
          }
          copy(t) {
            !t || this._utilsService.copyText(t);
          }
        }
        return (
          (t.ɵfac = function (e) {
            return new (e || t)(g.Y36(s.IN), g.Y36(p.F));
          }),
          (t.ɵcmp = g.Xpm({
            type: t,
            selectors: [["app-gift-card-redirect-modal"]],
            inputs: {
              brandName: "brandName",
              brandLogo: "brandLogo",
              amountLabel: "amountLabel",
              code: "code",
              pin: "pin",
            },
            decls: 20,
            vars: 12,
            consts: [
              ["fullscreen", ""],
              [1, "gcr-sheet", "modal-sheet-small"],
              ["aria-hidden", "true", 1, "sheet-handle"],
              ["aria-label", "Close", 1, "gcr-close", 3, "click"],
              ["name", "close-outline"],
              [1, "gcr-header"],
              ["class", "gcr-logo", 4, "ngIf"],
              [1, "gcr-title-block"],
              [1, "gcr-title"],
              ["class", "gcr-amount", 4, "ngIf"],
              ["class", "gcr-body", 4, "ngIf", "ngIfElse"],
              ["redirectBody", ""],
              [1, "gcr-actions"],
              ["type", "button", 1, "gcr-btn", "gcr-btn--primary", 3, "click"],
              [4, "ngIf", "ngIfElse"],
              ["redirectCta", ""],
              [1, "gcr-logo"],
              [3, "src"],
              [1, "gcr-amount"],
              [1, "gcr-body"],
              [1, "gcr-code-block"],
              [1, "gcr-code-label"],
              ["type", "button", 1, "gcr-code-btn", 3, "click"],
              [1, "gcr-code-value"],
              ["name", "copy-outline"],
              [1, "gcr-code-hint"],
              ["class", "gcr-code-block", 4, "ngIf"],
              [1, "gcr-desc"],
              ["name", "information-circle-outline"],
              [1, "gcr-bullets"],
              ["name", "checkmark-circle-outline"],
              ["name", "checkmark-outline"],
              ["name", "open-outline"],
            ],
            template: function (t, e) {
              if (
                (1 & t &&
                  (g.TgZ(0, "ion-content", 0),
                  g.TgZ(1, "div", 1),
                  g._UZ(2, "div", 2),
                  g.TgZ(3, "button", 3),
                  g.NdJ("click", function () {
                    return e.cancel();
                  }),
                  g._UZ(4, "ion-icon", 4),
                  g.qZA(),
                  g.TgZ(5, "div", 5),
                  g.YNc(6, h, 2, 1, "div", 6),
                  g.TgZ(7, "div", 7),
                  g.TgZ(8, "h2", 8),
                  g._uU(9),
                  g.ALo(10, "translate"),
                  g.qZA(),
                  g.YNc(11, f, 2, 1, "span", 9),
                  g.qZA(),
                  g.qZA(),
                  g.YNc(12, m, 13, 8, "div", 10),
                  g.YNc(13, _, 19, 15, "ng-template", null, 11, g.W1O),
                  g.TgZ(15, "div", 12),
                  g.TgZ(16, "button", 13),
                  g.NdJ("click", function () {
                    return e.confirm();
                  }),
                  g.YNc(17, b, 4, 3, "ng-container", 14),
                  g.YNc(18, v, 3, 3, "ng-template", null, 15, g.W1O),
                  g.qZA(),
                  g.qZA(),
                  g.qZA(),
                  g.qZA()),
                2 & t)
              ) {
                const t = g.MAs(14),
                  n = g.MAs(19);
                (g.xp6(6),
                  g.Q6J("ngIf", e.brandLogo),
                  g.xp6(3),
                  g.Oqu(
                    g.xi3(
                      10,
                      7,
                      "gift_card_redirect_modal.title",
                      g.VKq(10, x, e.brandName),
                    ),
                  ),
                  g.xp6(2),
                  g.Q6J("ngIf", e.amountLabel),
                  g.xp6(1),
                  g.Q6J("ngIf", e.isReveal)("ngIfElse", t),
                  g.xp6(5),
                  g.Q6J("ngIf", e.isReveal)("ngIfElse", n));
              }
            },
            directives: [s.W2, s.gu, o.O5, s.Xz],
            pipes: [r.X$],
            styles: [
              '@charset "UTF-8";.modal-sheet-small[_ngcontent-%COMP%], .gcr-sheet[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-small);height:var(--modal-height-small)}.modal-sheet-small[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .gcr-sheet[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .gcr-sheet[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .gcr-sheet[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%], .gcr-sheet[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-small[_ngcontent-%COMP%], .gcr-sheet[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-medium[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-medium);height:var(--modal-height-medium)}.modal-sheet-medium[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-medium[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-large[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-large);height:var(--modal-height-large)}.modal-sheet-large[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-large[_ngcontent-%COMP%]{padding:10px 18px 0}}.sheet-handle[_ngcontent-%COMP%]{width:44px;height:5px;border-radius:9999px;background:#e3e6ef;margin:4px auto 12px;flex-shrink:0;z-index:3}.acf-close[_ngcontent-%COMP%]{position:absolute;right:12px;top:12px;width:30px;height:30px;border-radius:999px;border:0;background:#f3f4f8;box-shadow:0 2px 6px #0f1f440f;display:grid;place-items:center;z-index:4}.acf-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#5e6d8d}.acf-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:2px 2px 0;flex-shrink:0;margin-bottom:.8em}.acf-header[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#6a6cec;background:#f5f6ff;border-radius:10px;padding:6px}.acf-header[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{margin:0;font-size:16px;font-weight:700;color:#1d1f28}.custom-toolbar-searchbar[_ngcontent-%COMP%]{padding-left:0!important;padding-right:0!important}ion-content[_ngcontent-%COMP%]{--background: transparent;position:relative}.gcr-sheet[_ngcontent-%COMP%]{display:flex;flex-direction:column;padding-bottom:0}.gcr-close[_ngcontent-%COMP%]{position:absolute;top:12px;right:12px;width:32px;height:32px;border-radius:999px;border:0;background:#f3f4f8;color:#5e6d8d;cursor:pointer;display:flex;align-items:center;justify-content:center;z-index:10;box-shadow:0 2px 6px #0f1f440f}.gcr-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px}.gcr-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:14px;gap:14px;padding:1.5em 0 1em;border-bottom:1px solid #E9ECF4;margin-bottom:16px}.gcr-logo[_ngcontent-%COMP%]{flex:0 0 48px;width:48px;height:48px;border-radius:12px;border:1px solid #E9ECF4;display:flex;align-items:center;justify-content:center;overflow:hidden;padding:6px;box-sizing:border-box}.gcr-logo[_ngcontent-%COMP%]   ion-img[_ngcontent-%COMP%]{width:100%;height:100%;-o-object-fit:contain;object-fit:contain}.gcr-title-block[_ngcontent-%COMP%]{flex:1;display:flex;flex-direction:column;grid-gap:2px;gap:2px;min-width:0}.gcr-title[_ngcontent-%COMP%]{font-size:18px;font-weight:800;color:#1d1f28;margin:0;letter-spacing:-.2px}.gcr-amount[_ngcontent-%COMP%]{font-size:13px;font-weight:700;color:var(--ion-color-primary)}.gcr-body[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;display:flex;flex-direction:column;grid-gap:14px;gap:14px;padding-bottom:4px}.gcr-desc[_ngcontent-%COMP%]{display:flex;align-items:flex-start;grid-gap:8px;gap:8px;background:#F1F2FF;border:1px solid #E0E2FF;border-radius:12px;padding:12px 14px;margin:0;font-size:13px;color:var(--ion-color-darkgray-alt);line-height:1.5}.gcr-desc[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:var(--ion-color-primary);flex-shrink:0;margin-top:1px}.gcr-desc[_ngcontent-%COMP%]   span[_ngcontent-%COMP%]{flex:1}.gcr-code-block[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:6px;gap:6px;background:#F1F2FF;border:1px dashed #C7C9F4;border-radius:12px;padding:12px 14px}.gcr-code-label[_ngcontent-%COMP%]{font-size:11px;font-weight:700;color:var(--ion-color-primary);text-transform:uppercase;letter-spacing:.06em}.gcr-code-btn[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;grid-gap:12px;gap:12px;width:100%;background:#ffffff;border:1px solid #E0E2FF;border-radius:10px;padding:12px 14px;cursor:pointer;-webkit-tap-highlight-color:transparent}.gcr-code-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:var(--ion-color-primary);flex-shrink:0}.gcr-code-btn[_ngcontent-%COMP%]:active{background:#F8F9FF}.gcr-code-value[_ngcontent-%COMP%]{flex:1;font-family:"SF Mono",Menlo,Monaco,Consolas,monospace;font-size:16px;font-weight:700;color:#1d1f28;letter-spacing:.04em;text-align:left;word-break:break-all}.gcr-code-hint[_ngcontent-%COMP%]{font-size:11px;color:var(--ion-color-darkgray-alt);line-height:1.4;margin-top:2px}.gcr-bullets[_ngcontent-%COMP%]{list-style:none;margin:0;padding:0;display:flex;flex-direction:column;grid-gap:8px;gap:8px}.gcr-bullets[_ngcontent-%COMP%]   li[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:8px;gap:8px;font-size:13px;color:var(--ion-color-dark);font-weight:500}.gcr-bullets[_ngcontent-%COMP%]   li[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:var(--ion-color-success);flex-shrink:0}.gcr-actions[_ngcontent-%COMP%]{flex-shrink:0;display:flex;grid-gap:10px;gap:10px;margin-top:auto;padding:14px 0 calc(16px + env(safe-area-inset-bottom,0px));background:#ffffff;border-top:1px solid #EEF0F6}.gcr-btn[_ngcontent-%COMP%]{flex:1 1 0;min-width:0;display:inline-flex;align-items:center;justify-content:center;grid-gap:6px;gap:6px;border:0;border-radius:12px;padding:13px 14px;font-size:14px;font-weight:700;cursor:pointer;-webkit-tap-highlight-color:transparent;transition:background .15s ease,transform .12s ease}.gcr-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px}.gcr-btn[_ngcontent-%COMP%]:active{transform:scale(.98)}.gcr-btn.gcr-btn--primary[_ngcontent-%COMP%]{background:var(--ion-color-primary);color:#fff}.gcr-btn.gcr-btn--primary[_ngcontent-%COMP%]:active{background:var(--ion-color-primary-shade)}.gcr-btn.gcr-btn--ghost[_ngcontent-%COMP%]{background:transparent;color:var(--ion-color-darkgray-alt);border:1px solid #E9ECF4}.gcr-btn.gcr-btn--ghost[_ngcontent-%COMP%]:active{background:#F3F4F8}',
            ],
          })),
          t
        );
      })();
      var C = n(28427),
        P = n(16380),
        O = n(77466),
        M = n(48129),
        Z = n(49318);
      function k(t, e) {
        1 & t && g._UZ(0, "ion-spinner", 18);
      }
      function w(t, e) {
        1 & t && g._UZ(0, "ion-icon", 19);
      }
      function T(t, e) {
        1 & t &&
          (g.TgZ(0, "div", 22),
          g.TgZ(1, "div", 23),
          g._UZ(2, "div", 24),
          g.TgZ(3, "div", 25),
          g._UZ(4, "div", 26),
          g._UZ(5, "div", 27),
          g._UZ(6, "div", 28),
          g.qZA(),
          g._UZ(7, "div", 29),
          g.qZA(),
          g._UZ(8, "div", 30),
          g.qZA());
      }
      const A = function () {
        return [1, 2, 3];
      };
      function q(t, e) {
        (1 & t && (g.TgZ(0, "div", 20), g.YNc(1, T, 9, 0, "div", 21), g.qZA()),
          2 & t && (g.xp6(1), g.Q6J("ngForOf", g.DdM(1, A))));
      }
      function I(t, e) {
        if (1 & t) {
          const t = g.EpF();
          (g.TgZ(0, "div", 31),
            g.TgZ(1, "div", 32),
            g._UZ(2, "ion-icon", 33),
            g.qZA(),
            g.TgZ(3, "h3", 34),
            g._uU(4),
            g.ALo(5, "translate"),
            g.qZA(),
            g.TgZ(6, "p", 35),
            g._uU(7),
            g.ALo(8, "translate"),
            g.qZA(),
            g.TgZ(9, "ion-button", 36),
            g.NdJ("click", function () {
              return (g.CHM(t), g.oxw().goToShop());
            }),
            g._uU(10),
            g.ALo(11, "translate"),
            g.qZA(),
            g.qZA());
        }
        2 & t &&
          (g.xp6(4),
          g.Oqu(g.lcZ(5, 3, "gift_card_history_page.empty_title")),
          g.xp6(3),
          g.Oqu(g.lcZ(8, 5, "gift_card_history_page.empty_desc")),
          g.xp6(3),
          g.hij(" ", g.lcZ(11, 7, "gift_card_history_page.browse_btn"), " "));
      }
      function U(t, e) {
        if ((1 & t && g._UZ(0, "ion-img", 52), 2 & t)) {
          const t = g.oxw().$implicit,
            e = g.oxw(2);
          g.Q6J("src", e.getProduct(t).provider_image);
        }
      }
      function F(t, e) {
        if ((1 & t && (g.TgZ(0, "span", 53), g._uU(1), g.qZA()), 2 & t)) {
          const t = g.oxw().$implicit,
            e = g.oxw(2);
          (g.xp6(1), g.Oqu(e.getCountryName(e.getProduct(t))));
        }
      }
      function N(t, e) {
        if ((1 & t && g._UZ(0, "span", 54), 2 & t)) {
          const t = g.oxw().$implicit,
            e = g.oxw(2);
          g.Q6J("innerHTML", e.getProduct(t).display_receive, g.oJD);
        }
      }
      function L(t, e) {
        if ((1 & t && g._UZ(0, "span", 55), 2 & t)) {
          const t = g.oxw().$implicit,
            e = g.oxw(2);
          g.Q6J("innerHTML", e.getProduct(t).display_text, g.oJD);
        }
      }
      function J(t, e) {
        if ((1 & t && (g.TgZ(0, "span", 56), g._uU(1), g.qZA()), 2 & t)) {
          const t = g.oxw().$implicit,
            e = g.oxw(2);
          (g.ekj("history-price--refunded", e.isOrderFullyRefunded(t)),
            g.xp6(1),
            g.Oqu(e.formatPrice(t)));
        }
      }
      function S(t, e) {
        if ((1 & t && (g.TgZ(0, "span", 57), g._uU(1), g.qZA()), 2 & t)) {
          const t = g.oxw().$implicit,
            e = g.oxw(2);
          (g.xp6(1), g.Oqu(e.formatDate(t.created_at)));
        }
      }
      function E(t, e) {
        if (
          (1 & t &&
            (g.TgZ(0, "div", 61),
            g.TgZ(1, "div", 62),
            g._UZ(2, "span", 63),
            g.TgZ(3, "span", 64),
            g._uU(4),
            g.ALo(5, "translate"),
            g.qZA(),
            g.qZA(),
            g.TgZ(6, "p", 65),
            g._UZ(7, "ion-icon", 66),
            g._UZ(8, "span", 67),
            g.qZA(),
            g.qZA()),
          2 & t)
        ) {
          const t = g.oxw(2).$implicit,
            e = g.oxw(2);
          (g.xp6(4),
            g.Oqu(g.lcZ(5, 2, "gift_card_history_page.status_refunded")),
            g.xp6(4),
            g.Q6J("innerHTML", e.getRefundHintHtml(t), g.oJD));
        }
      }
      function z(t, e) {
        if (
          (1 & t &&
            (g.TgZ(0, "div", 68),
            g.TgZ(1, "div", 62),
            g._UZ(2, "span", 69),
            g.TgZ(3, "span", 64),
            g._uU(4),
            g.ALo(5, "translate"),
            g.qZA(),
            g.qZA(),
            g.TgZ(6, "div", 70),
            g._UZ(7, "div", 71),
            g.qZA(),
            g.TgZ(8, "p", 65),
            g._UZ(9, "ion-icon", 72),
            g.TgZ(10, "span"),
            g._uU(11),
            g.ALo(12, "translate"),
            g.qZA(),
            g.qZA(),
            g.qZA()),
          2 & t)
        ) {
          const t = g.oxw().$implicit,
            e = g.oxw().$implicit,
            n = g.oxw(2);
          (g.xp6(4),
            g.Oqu(
              g.lcZ(5, 4, "payment_completed_page.pc_voucher_step_preparing"),
            ),
            g.xp6(3),
            g.Udp("width", n.getProcessingPct(t, e), "%"),
            g.xp6(4),
            g.Oqu(g.lcZ(12, 6, "gift_card_history_page.hint_processing")));
        }
      }
      function R(t, e) {
        if (1 & t) {
          const t = g.EpF();
          (g.TgZ(0, "button", 77),
            g.NdJ("click", function () {
              g.CHM(t);
              const e = g.oxw(2).$implicit;
              return g.oxw(3).openRedemption(e);
            }),
            g._UZ(1, "ion-icon", 78),
            g.TgZ(2, "span"),
            g._uU(3),
            g.ALo(4, "translate"),
            g.qZA(),
            g.qZA());
        }
        2 & t &&
          (g.xp6(3),
          g.Oqu(g.lcZ(4, 1, "cell_topup_history_page.egift_view_card")));
      }
      function Y(t, e) {
        if (1 & t) {
          const t = g.EpF();
          (g.TgZ(0, "button", 77),
            g.NdJ("click", function () {
              g.CHM(t);
              const e = g.oxw(2).$implicit;
              return g.oxw(3).openCardReveal(e);
            }),
            g._UZ(1, "ion-icon", 78),
            g.TgZ(2, "span"),
            g._uU(3),
            g.ALo(4, "translate"),
            g.qZA(),
            g.qZA());
        }
        2 & t &&
          (g.xp6(3),
          g.Oqu(g.lcZ(4, 1, "cell_topup_history_page.egift_view_card")));
      }
      function Q(t, e) {
        if (1 & t) {
          const t = g.EpF();
          (g.TgZ(0, "button", 79),
            g.NdJ("click", function () {
              g.CHM(t);
              const e = g.oxw(2).$implicit;
              return g.oxw(3).openInstructions(e);
            }),
            g._UZ(1, "ion-icon", 80),
            g.TgZ(2, "span"),
            g._uU(3),
            g.ALo(4, "translate"),
            g.qZA(),
            g.qZA());
        }
        2 & t &&
          (g.xp6(3), g.Oqu(g.lcZ(4, 1, "gift_card_summary_page.instructions")));
      }
      function H(t, e) {
        if (1 & t) {
          const t = g.EpF();
          (g.TgZ(0, "button", 81),
            g.NdJ("click", function () {
              g.CHM(t);
              const e = g.oxw(2).$implicit;
              return g.oxw(3).shareCard(e);
            }),
            g.ALo(1, "translate"),
            g._UZ(2, "ion-icon", 82),
            g.qZA());
        }
        2 & t &&
          g.uIk("aria-label", g.lcZ(1, 1, "gift_card_history_page.share_btn"));
      }
      function D(t, e) {
        if (
          (1 & t &&
            (g.TgZ(0, "div", 73),
            g.YNc(1, R, 5, 3, "button", 74),
            g.YNc(2, Y, 5, 3, "button", 74),
            g.YNc(3, Q, 5, 3, "button", 75),
            g.YNc(4, H, 3, 3, "button", 76),
            g.qZA()),
          2 & t)
        ) {
          const t = g.oxw().$implicit,
            e = g.oxw(3);
          (g.xp6(1),
            g.Q6J("ngIf", e.hasRedemptionUrl(t)),
            g.xp6(1),
            g.Q6J("ngIf", !e.hasRedemptionUrl(t) && e.hasCode(t)),
            g.xp6(1),
            g.Q6J("ngIf", !e.isProcessing(t) && e.hasInstructions(t)),
            g.xp6(1),
            g.Q6J("ngIf", e.canShareCard(t)));
        }
      }
      function $(t, e) {
        if (
          (1 & t &&
            (g.ynx(0),
            g.YNc(1, E, 9, 4, "div", 58),
            g.YNc(2, z, 13, 8, "div", 59),
            g.YNc(3, D, 5, 4, "div", 60),
            g.BQk()),
          2 & t)
        ) {
          const t = e.$implicit,
            n = g.oxw(3);
          (g.xp6(1),
            g.Q6J("ngIf", n.isRefunded(t)),
            g.xp6(1),
            g.Q6J("ngIf", n.isProcessing(t)),
            g.xp6(1),
            g.Q6J(
              "ngIf",
              !n.isRefunded(t) &&
                (n.hasRedemptionUrl(t) ||
                  n.hasCode(t) ||
                  n.canShareCard(t) ||
                  (!n.isProcessing(t) && n.hasInstructions(t))),
            ));
        }
      }
      function j(t, e) {
        if (
          (1 & t &&
            (g.TgZ(0, "div", 39),
            g.TgZ(1, "div", 40),
            g.TgZ(2, "div", 41),
            g.YNc(3, U, 1, 1, "ion-img", 42),
            g.qZA(),
            g.TgZ(4, "div", 43),
            g.TgZ(5, "span", 44),
            g._uU(6),
            g.qZA(),
            g.YNc(7, F, 2, 1, "span", 45),
            g.YNc(8, N, 1, 1, "span", 46),
            g.YNc(9, L, 1, 1, "span", 47),
            g.qZA(),
            g.TgZ(10, "div", 48),
            g.YNc(11, J, 2, 3, "span", 49),
            g.YNc(12, S, 2, 1, "span", 50),
            g.qZA(),
            g.qZA(),
            g.YNc(13, $, 4, 3, "ng-container", 51),
            g.qZA()),
          2 & t)
        ) {
          const t = e.$implicit,
            n = g.oxw(2);
          (g.xp6(3),
            g.Q6J("ngIf", n.getProduct(t).provider_image),
            g.xp6(3),
            g.Oqu(n.getProduct(t).provider_name),
            g.xp6(1),
            g.Q6J("ngIf", n.getCountryName(n.getProduct(t))),
            g.xp6(1),
            g.Q6J("ngIf", n.getProduct(t).display_receive),
            g.xp6(1),
            g.Q6J("ngIf", n.getProduct(t).display_text),
            g.xp6(2),
            g.Q6J("ngIf", null != t.totalPay),
            g.xp6(1),
            g.Q6J("ngIf", t.created_at),
            g.xp6(1),
            g.Q6J("ngForOf", t.products));
        }
      }
      function B(t, e) {
        if (
          (1 & t &&
            (g.TgZ(0, "div", 37), g.YNc(1, j, 14, 8, "div", 38), g.qZA()),
          2 & t)
        ) {
          const t = g.oxw();
          (g.xp6(1), g.Q6J("ngForOf", t.egifts)("ngForTrackBy", t.trackByFn));
        }
      }
      function G(t, e) {
        if (1 & t) {
          const t = g.EpF();
          (g.TgZ(0, "ion-infinite-scroll", 83),
            g.NdJ("ionInfinite", function (e) {
              return (g.CHM(t), g.oxw().loadMore(e));
            }),
            g._UZ(1, "ion-infinite-scroll-content", 84),
            g.qZA());
        }
        if (2 & t) {
          const t = g.oxw();
          g.Q6J("disabled", !t.hasMore);
        }
      }
      const V = function (t) {
          return { "header-bg": t };
        },
        K = [
          {
            path: "",
            component: (() => {
              class t {
                constructor(t, e, n, o, i, r, s, a, c) {
                  ((this.navCtrl = t),
                    (this.alertCtrl = e),
                    (this.modalCtrl = n),
                    (this.route = o),
                    (this._translate = i),
                    (this._giftCardsService = r),
                    (this._utilsService = s),
                    (this.cdr = a),
                    (this._analyticsService = c),
                    (this.scrollHeader = !1),
                    (this.egifts = []),
                    (this.total = 0),
                    (this.loading = !0),
                    (this.refreshing = !1),
                    (this.hasMore = !1),
                    (this.pullingText = ""),
                    (this.refreshingText = ""),
                    (this.fromPaymentCompleted = !1),
                    (this.limit = 10),
                    (this.offset = 0),
                    (this.countryNames = {}),
                    (this.progressTimerId = null),
                    (this.PROGRESS_TICK_MS = 5e3),
                    (this.pollTimerId = null),
                    (this.POLL_TICK_MS = 6e4),
                    this.route.queryParams.subscribe((t) => {
                      this.fromPaymentCompleted =
                        "payment_completed" === (null == t ? void 0 : t.from);
                    }));
                }
                ionViewDidEnter() {
                  ((this.pullingText = this._translate.instant(
                    "gift_card_history_page.pull_to_refresh",
                  )),
                    (this.refreshingText = this._translate.instant(
                      "gift_card_history_page.refreshing",
                    )),
                    this.buildCountryNameMap(),
                    this.loadHistory(!0),
                    this.startProgressTicker(),
                    this.startOverduePolling());
                }
                ionViewWillLeave() {
                  (this.stopProgressTicker(), this.stopOverduePolling());
                }
                ngOnDestroy() {
                  (this.stopProgressTicker(), this.stopOverduePolling());
                }
                startProgressTicker() {
                  (this.stopProgressTicker(),
                    (this.progressTimerId = setInterval(
                      () => this.cdr.markForCheck(),
                      this.PROGRESS_TICK_MS,
                    )));
                }
                stopProgressTicker() {
                  this.progressTimerId &&
                    (clearInterval(this.progressTimerId),
                    (this.progressTimerId = null));
                }
                startOverduePolling() {
                  (this.stopOverduePolling(),
                    (this.pollTimerId = setInterval(() => {
                      this.loading ||
                        this.refreshing ||
                        (this.hasOverdueProcessing() && this.refreshHistory());
                    }, this.POLL_TICK_MS)));
                }
                stopOverduePolling() {
                  this.pollTimerId &&
                    (clearInterval(this.pollTimerId),
                    (this.pollTimerId = null));
                }
                hasOverdueProcessing() {
                  const t = Date.now();
                  for (const e of this.egifts) {
                    const n = null == e ? void 0 : e.products;
                    if (Array.isArray(n))
                      for (const e of n) {
                        if (!this.isProcessing(e)) continue;
                        const n = (null == e ? void 0 : e.not_process_until)
                          ? new Date(e.not_process_until).getTime()
                          : NaN;
                        if (Number.isFinite(n) && t >= n) return !0;
                      }
                  }
                  return !1;
                }
                loadHistory(t = !1) {
                  (t &&
                    ((this.offset = 0),
                    (this.egifts = []),
                    (this.loading = !0)),
                    this._giftCardsService
                      .getVoucherHistory(this.limit, this.offset)
                      .subscribe(
                        (e) => {
                          const n = (null == e ? void 0 : e.data) || [];
                          ((this.egifts = t ? n : [...this.egifts, ...n]),
                            (this.total = (null == e ? void 0 : e.total) || 0),
                            (this.hasMore = this.egifts.length < this.total),
                            (this.loading = !1),
                            this.cdr.markForCheck());
                        },
                        (t) => {
                          ((this.loading = !1), this.cdr.markForCheck());
                        },
                      ));
                }
                refreshHistory() {
                  this.loading ||
                    this.refreshing ||
                    ((this.refreshing = !0),
                    this.cdr.markForCheck(),
                    this._giftCardsService
                      .getVoucherHistory(this.limit, 0)
                      .subscribe(
                        (t) => {
                          ((this.egifts = (null == t ? void 0 : t.data) || []),
                            (this.total = (null == t ? void 0 : t.total) || 0),
                            (this.hasMore = this.egifts.length < this.total),
                            (this.offset = 0),
                            (this.refreshing = !1),
                            this.cdr.markForCheck());
                        },
                        (t) => {
                          ((this.refreshing = !1), this.cdr.markForCheck());
                        },
                      ));
                }
                onPullToRefresh(t) {
                  ((this.refreshing = !0),
                    this.cdr.markForCheck(),
                    this._giftCardsService
                      .getVoucherHistory(this.limit, 0)
                      .subscribe(
                        (e) => {
                          var n, o;
                          ((this.egifts = (null == e ? void 0 : e.data) || []),
                            (this.total = (null == e ? void 0 : e.total) || 0),
                            (this.hasMore = this.egifts.length < this.total),
                            (this.offset = 0),
                            (this.refreshing = !1),
                            this.cdr.markForCheck(),
                            null ===
                              (o =
                                null === (n = null == t ? void 0 : t.target) ||
                                void 0 === n
                                  ? void 0
                                  : n.complete) ||
                              void 0 === o ||
                              o.call(n));
                        },
                        (e) => {
                          var n, o;
                          ((this.refreshing = !1),
                            this.cdr.markForCheck(),
                            null ===
                              (o =
                                null === (n = null == t ? void 0 : t.target) ||
                                void 0 === n
                                  ? void 0
                                  : n.complete) ||
                              void 0 === o ||
                              o.call(n));
                        },
                      ));
                }
                loadMore(t) {
                  ((this.offset = this.egifts.length),
                    this._giftCardsService
                      .getVoucherHistory(this.limit, this.offset)
                      .subscribe(
                        (e) => {
                          (this.egifts.push(
                            ...((null == e ? void 0 : e.data) || []),
                          ),
                            (this.hasMore =
                              this.egifts.length <
                              ((null == e ? void 0 : e.total) || 0)),
                            t.target.complete(),
                            this.hasMore || (t.target.disabled = !0),
                            this.cdr.markForCheck());
                        },
                        (e) =>
                          (0, c.mG)(this, void 0, void 0, function* () {
                            (t.target.complete(),
                              yield this._utilsService.showErrorAlert(
                                this._utilsService.messages.GENERAL_ERROR,
                              ));
                          }),
                      ));
                }
                goBack() {
                  this.fromPaymentCompleted
                    ? this.navCtrl.navigateRoot("/gift-card")
                    : this.navCtrl.back();
                }
                goToShop() {
                  this.navCtrl.navigateRoot("/gift-card");
                }
                trackByFn(t, e) {
                  return (null == e ? void 0 : e.id) || t;
                }
                getProduct(t) {
                  var e;
                  return (
                    (null === (e = null == t ? void 0 : t.products) ||
                    void 0 === e
                      ? void 0
                      : e[0]) || {}
                  );
                }
                buildCountryNameMap() {
                  var t, e;
                  const n =
                    null ===
                      (e =
                        null === (t = this._utilsService) || void 0 === t
                          ? void 0
                          : t.config) || void 0 === e
                      ? void 0
                      : e.all_country_list;
                  if (!Array.isArray(n)) return;
                  const o = {};
                  for (const i of n)
                    !(null == i ? void 0 : i.iso2) ||
                      !(null == i ? void 0 : i.name) ||
                      (o[String(i.iso2).toUpperCase()] = String(i.name));
                  this.countryNames = o;
                }
                getCountryName(t) {
                  const e = ((null == t ? void 0 : t.country_code) || "")
                    .toString()
                    .toUpperCase();
                  return e ? this.countryNames[e] || e : "";
                }
                formatDate(t) {
                  if (!t) return "";
                  const e = new Date(t);
                  if (isNaN(e.getTime())) return "";
                  try {
                    return e.toLocaleDateString(void 0, {
                      day: "2-digit",
                      month: "short",
                      year: "numeric",
                    });
                  } catch (n) {
                    return t.substring(0, 10);
                  }
                }
                formatPrice(t) {
                  return null == (null == t ? void 0 : t.totalPay)
                    ? ""
                    : `${t.currency_symbol || "$"}${Number(t.totalPay).toFixed(2)} ${t.currency || ""}`.trim();
                }
                isRefunded(t) {
                  const e = null == t ? void 0 : t.order_product_status;
                  return "REFUNDED" === e || "CANCELLED" === e;
                }
                isProcessing(t) {
                  return (
                    !this.isRefunded(t) &&
                    "SUCCESS" !== (null == t ? void 0 : t.status)
                  );
                }
                getProcessingPct(t, e) {
                  const n =
                      (null == t ? void 0 : t.created_at) ||
                      (null == e ? void 0 : e.created_at),
                    o = n ? new Date(n).getTime() : NaN;
                  if (!Number.isFinite(o)) return 0;
                  const i = null == t ? void 0 : t.not_process_until;
                  let r = i ? new Date(i).getTime() : NaN;
                  (!Number.isFinite(r) || r <= o) && (r = o + 3e5);
                  const s = Date.now() - o;
                  return Math.max(0, Math.min(95, (s / (1.5 * (r - o))) * 95));
                }
                isOrderFullyRefunded(t) {
                  const e = null == t ? void 0 : t.products;
                  return (
                    !(!Array.isArray(e) || 0 === e.length) &&
                    e.every((t) => this.isRefunded(t))
                  );
                }
                getRefundHintHtml(t) {
                  const e = ((null == t ? void 0 : t.card_brand) || "")
                      .toString()
                      .toUpperCase(),
                    n = ((null == t ? void 0 : t.card_last4) || "").toString();
                  let o = null;
                  return (
                    "PAYPAL" === e
                      ? (o = "PayPal")
                      : "APPLE_PAY" === e
                        ? (o = "Apple Pay")
                        : "GOOGLE_PAY" === e && (o = "Google Pay"),
                    o
                      ? this._translate.instant(
                          "gift_card_history_page.refund_hint_wallet",
                          { brand: o },
                        )
                      : this._translate.instant(
                          "gift_card_history_page.refund_hint_card",
                          {
                            brand: e || "CARD",
                            last4: n || "\u2022\u2022\u2022\u2022",
                          },
                        )
                  );
                }
                hasCode(t) {
                  var e;
                  return (
                    "voucher" === (null == t ? void 0 : t.delivery_type) &&
                    !!(null === (e = null == t ? void 0 : t.receipt) ||
                    void 0 === e
                      ? void 0
                      : e.voucherId)
                  );
                }
                getCode(t) {
                  var e;
                  return (
                    (null === (e = null == t ? void 0 : t.receipt) ||
                    void 0 === e
                      ? void 0
                      : e.voucherId) || ""
                  );
                }
                getPin(t) {
                  var e, n;
                  const o =
                    (null === (e = null == t ? void 0 : t.receipt) ||
                    void 0 === e
                      ? void 0
                      : e.pinCode) ||
                    (null === (n = null == t ? void 0 : t.receipt) ||
                    void 0 === n
                      ? void 0
                      : n.pin) ||
                    "";
                  return "string" == typeof o && /^https?:\/\//i.test(o)
                    ? ""
                    : o;
                }
                hasRedemptionUrl(t) {
                  var e;
                  return (
                    "redemptionURL" ===
                      (null == t ? void 0 : t.delivery_type) &&
                    !!(null === (e = null == t ? void 0 : t.receipt) ||
                    void 0 === e
                      ? void 0
                      : e.redemptionUrl)
                  );
                }
                hasInstructions(t) {
                  return !(
                    !(null == t ? void 0 : t.redemptionInstructions) &&
                    !(null == t ? void 0 : t.redemptionTerms)
                  );
                }
                copyCode(t) {
                  this._utilsService.copyText(t);
                }
                canShareCard(t) {
                  return (
                    !this.isRefunded(t) &&
                    !this.isProcessing(t) &&
                    (this.hasCode(t) || this.hasRedemptionUrl(t))
                  );
                }
                shareCard(t) {
                  var e;
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    try {
                      const { value: o } = yield P.m.canShare();
                      if (!o) return;
                      const i = (null == t ? void 0 : t.provider_name) || "",
                        r = (null == t ? void 0 : t.display_receive) || "",
                        s = this._translate.instant(
                          "gift_card_history_page.share_dialog_title",
                        ),
                        a = "https://recargarapido.app.link/download_app";
                      let c,
                        l = "";
                      if (this.hasCode(t))
                        l = this._translate.instant(
                          "gift_card_history_page.share_text_code",
                          { brand: i, value: r, code: this.getCode(t) },
                        );
                      else {
                        if (!this.hasRedemptionUrl(t)) return;
                        ((c =
                          null === (e = null == t ? void 0 : t.receipt) ||
                          void 0 === e
                            ? void 0
                            : e.redemptionUrl),
                          (l = this._translate.instant(
                            "gift_card_history_page.share_text_url",
                            { brand: i, value: r, url: c || "" },
                          )));
                      }
                      yield P.m.share({
                        title: s,
                        dialogTitle: s,
                        text: `${l}\n\n${this._translate.instant("gift_card_history_page.share_signature", { url: a })}`,
                      });
                      try {
                        this._analyticsService.logFirebaseEvent(
                          this._analyticsService.CUSTOM_EVENTS
                            .RR_GIFT_CARD_SHARED,
                          { brand: i, has_code: this.hasCode(t) ? 1 : 0 },
                        );
                      } catch (n) {}
                    } catch (o) {}
                  });
                }
                openRedemption(t) {
                  var e;
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    const n =
                      null === (e = null == t ? void 0 : t.receipt) ||
                      void 0 === e
                        ? void 0
                        : e.redemptionUrl;
                    if (!n) return;
                    const o = yield this.modalCtrl.create({
                      component: y,
                      cssClass:
                        "gift-card-redirect-modal custom-transparent-modal",
                      componentProps: {
                        brandName: (null == t ? void 0 : t.provider_name) || "",
                        brandLogo:
                          (null == t ? void 0 : t.provider_image) || "",
                        amountLabel:
                          (null == t ? void 0 : t.display_receive) || "",
                      },
                    });
                    yield o.present();
                    const { data: i } = yield o.onWillDismiss();
                    (null == i ? void 0 : i.confirmed) &&
                      (yield C.A.open({
                        url: n,
                        presentationStyle: "popover",
                        toolbarColor: "#FAFAFC",
                      }));
                  });
                }
                openCardReveal(t) {
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    const e = this.getCode(t);
                    e &&
                      (yield (yield this.modalCtrl.create({
                        component: y,
                        cssClass:
                          "gift-card-redirect-modal custom-transparent-modal",
                        componentProps: {
                          brandName:
                            (null == t ? void 0 : t.provider_name) || "",
                          brandLogo:
                            (null == t ? void 0 : t.provider_image) || "",
                          amountLabel:
                            (null == t ? void 0 : t.display_receive) || "",
                          code: e,
                          pin: this.getPin(t),
                        },
                      })).present());
                  });
                }
                openInstructions(t) {
                  var e, n;
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    const o = (t) => ("string" == typeof t ? t : ""),
                      i =
                        o(null == t ? void 0 : t.brandDescription) ||
                        o(null == t ? void 0 : t.provider_description);
                    let r =
                        o(null == t ? void 0 : t.redemptionInstructions) ||
                        o(
                          null === (e = null == t ? void 0 : t.receipt) ||
                            void 0 === e
                            ? void 0
                            : e.instructions,
                        ),
                      s =
                        o(null == t ? void 0 : t.redemptionTerms) ||
                        o(
                          null === (n = null == t ? void 0 : t.receipt) ||
                            void 0 === n
                            ? void 0
                            : n.terms,
                        );
                    const a = null == t ? void 0 : t.order_product_id;
                    if (a) {
                      const t = yield this._utilsService.showLoading();
                      try {
                        const e = yield this._giftCardsService
                            .getVoucherInstructions(a)
                            .toPromise(),
                          n = o(null == e ? void 0 : e.instructions),
                          i = o(null == e ? void 0 : e.terms);
                        (n && (r = n), i && (s = i));
                      } catch (c) {
                      } finally {
                        yield t.dismiss();
                      }
                    }
                    (i || r || s) &&
                      (yield (yield this.modalCtrl.create({
                        component: d.k,
                        cssClass:
                          "gift-card-info-modal custom-transparent-modal",
                        componentProps: {
                          title: this._translate.instant(
                            "gift_card_item_page.how_it_works",
                          ),
                          brandName:
                            (null == t ? void 0 : t.provider_name) || "",
                          brandLogo:
                            (null == t ? void 0 : t.provider_image) || "",
                          description: i,
                          instructions: r,
                          terms: s,
                        },
                      })).present());
                  });
                }
                onScroll(t) {
                  ((this.scrollHeader = t.detail.scrollTop >= l.V),
                    this.cdr.markForCheck());
                }
              }
              return (
                (t.ɵfac = function (e) {
                  return new (e || t)(
                    g.Y36(s.SH),
                    g.Y36(s.Br),
                    g.Y36(s.IN),
                    g.Y36(a.gz),
                    g.Y36(r.sK),
                    g.Y36(O.M),
                    g.Y36(p.F),
                    g.Y36(g.sBO),
                    g.Y36(M.y),
                  );
                }),
                (t.ɵcmp = g.Xpm({
                  type: t,
                  selectors: [["app-gift-card-history"]],
                  viewQuery: function (t, e) {
                    if ((1 & t && g.Gf(s.W2, 5), 2 & t)) {
                      let t;
                      g.iGM((t = g.CRH())) && (e.content = t.first);
                    }
                  },
                  decls: 21,
                  vars: 16,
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
                    ["slot", "end"],
                    [
                      "shape",
                      "round",
                      "fill",
                      "solid",
                      1,
                      "circle-btn",
                      "refresh-btn",
                      3,
                      "disabled",
                      "click",
                    ],
                    ["name", "crescent", "color", "primary", 4, "ngIf"],
                    ["name", "refresh-outline", "color", "primary", 4, "ngIf"],
                    [
                      1,
                      "ion-padding",
                      "gc-history-content",
                      3,
                      "scrollEvents",
                      "ionScroll",
                    ],
                    ["slot", "fixed", 3, "ionRefresh"],
                    [
                      "pullingIcon",
                      "chevron-down-circle-outline",
                      "refreshingSpinner",
                      "crescent",
                      1,
                      "gc-refresher",
                      3,
                      "pullingText",
                      "refreshingText",
                    ],
                    ["class", "history-skel", 4, "ngIf"],
                    ["class", "empty-state", 4, "ngIf"],
                    ["class", "history-list", 4, "ngIf"],
                    [
                      "threshold",
                      "30%",
                      3,
                      "disabled",
                      "ionInfinite",
                      4,
                      "ngIf",
                    ],
                    [1, "gc-bottom-tabs"],
                    ["active", "egifts"],
                    ["name", "crescent", "color", "primary"],
                    ["name", "refresh-outline", "color", "primary"],
                    [1, "history-skel"],
                    ["class", "skel-card", 4, "ngFor", "ngForOf"],
                    [1, "skel-card"],
                    [1, "skel-head"],
                    [1, "skel-logo", "skel-shimmer"],
                    [1, "skel-info"],
                    [1, "skel-line", "skel-line--brand", "skel-shimmer"],
                    [1, "skel-line", "skel-line--value", "skel-shimmer"],
                    [1, "skel-line", "skel-line--date", "skel-shimmer"],
                    [1, "skel-price", "skel-shimmer"],
                    [1, "skel-action", "skel-shimmer"],
                    [1, "empty-state"],
                    [1, "empty-icon"],
                    ["name", "gift-outline"],
                    [1, "empty-title"],
                    [1, "empty-desc"],
                    [1, "custom-btn", "custom-blue-btn", 3, "click"],
                    [1, "history-list"],
                    [
                      "class",
                      "history-card",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [1, "history-card"],
                    [1, "history-head"],
                    [1, "history-logo"],
                    [3, "src", 4, "ngIf"],
                    [1, "history-info"],
                    [1, "history-brand"],
                    ["class", "history-country", 4, "ngIf"],
                    ["class", "history-value", 3, "innerHTML", 4, "ngIf"],
                    ["class", "history-text", 3, "innerHTML", 4, "ngIf"],
                    [1, "history-right"],
                    [
                      "class",
                      "history-price",
                      3,
                      "history-price--refunded",
                      4,
                      "ngIf",
                    ],
                    ["class", "history-date", 4, "ngIf"],
                    [4, "ngFor", "ngForOf"],
                    [3, "src"],
                    [1, "history-country"],
                    [1, "history-value", 3, "innerHTML"],
                    [1, "history-text", 3, "innerHTML"],
                    [1, "history-price"],
                    [1, "history-date"],
                    [
                      "class",
                      "redeem-loader redeem-loader--refunded",
                      4,
                      "ngIf",
                    ],
                    ["class", "redeem-loader", 4, "ngIf"],
                    ["class", "redeem-actions", 4, "ngIf"],
                    [1, "redeem-loader", "redeem-loader--refunded"],
                    [1, "redeem-status-row"],
                    [1, "redeem-status-dot", "redeem-status-dot--refunded"],
                    [1, "redeem-status-text"],
                    [1, "redeem-hint"],
                    ["name", "information-circle-outline"],
                    [3, "innerHTML"],
                    [1, "redeem-loader"],
                    [1, "redeem-status-dot"],
                    [1, "redeem-progress"],
                    [1, "redeem-progress-fill"],
                    ["name", "bulb-outline"],
                    [1, "redeem-actions"],
                    [
                      "type",
                      "button",
                      "class",
                      "redeem-btn redeem-btn--primary",
                      3,
                      "click",
                      4,
                      "ngIf",
                    ],
                    [
                      "type",
                      "button",
                      "class",
                      "redeem-btn redeem-btn--ghost",
                      3,
                      "click",
                      4,
                      "ngIf",
                    ],
                    [
                      "type",
                      "button",
                      "class",
                      "redeem-btn redeem-btn--ghost redeem-btn--icon",
                      3,
                      "click",
                      4,
                      "ngIf",
                    ],
                    [
                      "type",
                      "button",
                      1,
                      "redeem-btn",
                      "redeem-btn--primary",
                      3,
                      "click",
                    ],
                    ["name", "card-outline"],
                    [
                      "type",
                      "button",
                      1,
                      "redeem-btn",
                      "redeem-btn--ghost",
                      3,
                      "click",
                    ],
                    ["name", "book-outline"],
                    [
                      "type",
                      "button",
                      1,
                      "redeem-btn",
                      "redeem-btn--ghost",
                      "redeem-btn--icon",
                      3,
                      "click",
                    ],
                    ["name", "share-outline"],
                    ["threshold", "30%", 3, "disabled", "ionInfinite"],
                    ["loadingSpinner", "dots"],
                  ],
                  template: function (t, e) {
                    (1 & t &&
                      (g.TgZ(0, "ion-header", 0),
                      g.TgZ(1, "ion-toolbar"),
                      g.TgZ(2, "ion-buttons", 1),
                      g.TgZ(3, "ion-button", 2),
                      g.NdJ("click", function () {
                        return e.goBack();
                      }),
                      g._UZ(4, "ion-icon", 3),
                      g.qZA(),
                      g.qZA(),
                      g.TgZ(5, "ion-title", 4),
                      g._uU(6),
                      g.ALo(7, "translate"),
                      g.qZA(),
                      g.TgZ(8, "ion-buttons", 5),
                      g.TgZ(9, "ion-button", 6),
                      g.NdJ("click", function () {
                        return e.refreshHistory();
                      }),
                      g.YNc(10, k, 1, 0, "ion-spinner", 7),
                      g.YNc(11, w, 1, 0, "ion-icon", 8),
                      g.qZA(),
                      g.qZA(),
                      g.qZA(),
                      g.qZA(),
                      g.TgZ(12, "ion-content", 9),
                      g.NdJ("ionScroll", function (t) {
                        return e.onScroll(t);
                      }),
                      g.TgZ(13, "ion-refresher", 10),
                      g.NdJ("ionRefresh", function (t) {
                        return e.onPullToRefresh(t);
                      }),
                      g._UZ(14, "ion-refresher-content", 11),
                      g.qZA(),
                      g.YNc(15, q, 2, 2, "div", 12),
                      g.YNc(16, I, 12, 9, "div", 13),
                      g.YNc(17, B, 2, 2, "div", 14),
                      g.YNc(18, G, 2, 1, "ion-infinite-scroll", 15),
                      g.qZA(),
                      g.TgZ(19, "ion-footer", 16),
                      g._UZ(20, "app-gift-card-tabs", 17),
                      g.qZA()),
                      2 & t &&
                        (g.Q6J("ngClass", g.VKq(14, V, e.scrollHeader)),
                        g.xp6(6),
                        g.Oqu(g.lcZ(7, 12, "gift_card_history_page.title")),
                        g.xp6(3),
                        g.Q6J("disabled", e.loading || e.refreshing),
                        g.xp6(1),
                        g.Q6J("ngIf", e.refreshing),
                        g.xp6(1),
                        g.Q6J("ngIf", !e.refreshing),
                        g.xp6(1),
                        g.Q6J("scrollEvents", !0),
                        g.xp6(2),
                        g.Q6J("pullingText", e.pullingText)(
                          "refreshingText",
                          e.refreshingText,
                        ),
                        g.xp6(1),
                        g.Q6J("ngIf", e.loading),
                        g.xp6(1),
                        g.Q6J("ngIf", !e.loading && 0 === e.egifts.length),
                        g.xp6(1),
                        g.Q6J("ngIf", !e.loading && e.egifts.length > 0),
                        g.xp6(1),
                        g.Q6J("ngIf", !e.loading && e.egifts.length > 0)));
                  },
                  directives: [
                    s.Gu,
                    o.mk,
                    s.sr,
                    s.Sm,
                    s.YG,
                    s.gu,
                    s.wd,
                    o.O5,
                    s.W2,
                    s.nJ,
                    s.Wo,
                    s.fr,
                    Z.w,
                    s.PQ,
                    o.sg,
                    s.Xz,
                    s.ju,
                    s.MB,
                  ],
                  pipes: [r.X$],
                  styles: [
                    '@charset "UTF-8";ion-content[_ngcontent-%COMP%]{--background: #FAFAFC}ion-content[_ngcontent-%COMP%]::part(scroll){padding-bottom:100px}.refresh-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:22px;color:var(--ion-color-primary)}.refresh-btn[_ngcontent-%COMP%]   ion-spinner[_ngcontent-%COMP%]{width:20px;height:20px}.history-skel[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:10px;gap:10px;margin-top:8px}.skel-card[_ngcontent-%COMP%]{background:#ffffff;border:1px solid #E9ECF4;border-radius:14px;box-shadow:0 1px 4px #0000000a;padding:14px 16px;display:flex;flex-direction:column;grid-gap:12px;gap:12px}.skel-head[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:14px;gap:14px}.skel-logo[_ngcontent-%COMP%]{flex:0 0 48px;width:48px;height:48px;border-radius:10px}.skel-info[_ngcontent-%COMP%]{flex:1;display:flex;flex-direction:column;grid-gap:6px;gap:6px;min-width:0}.skel-line[_ngcontent-%COMP%]{height:12px;border-radius:6px}.skel-line--brand[_ngcontent-%COMP%]{width:45%;height:14px}.skel-line--value[_ngcontent-%COMP%]{width:30%}.skel-line--date[_ngcontent-%COMP%]{width:38%;height:10px}.skel-price[_ngcontent-%COMP%]{flex-shrink:0;width:64px;height:16px;border-radius:6px}.skel-action[_ngcontent-%COMP%]{height:36px;border-radius:10px;width:55%}.history-list[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:10px;gap:10px;margin-top:8px}.history-card[_ngcontent-%COMP%]{background:#ffffff;border:1px solid #E9ECF4;border-radius:14px;box-shadow:0 1px 4px #0000000a;padding:14px 16px;display:flex;flex-direction:column;grid-gap:12px;gap:12px}.history-head[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:14px;gap:14px}.history-logo[_ngcontent-%COMP%]{flex:0 0 48px;width:48px;height:48px;border-radius:10px;border:1px solid #E9ECF4;display:flex;align-items:center;justify-content:center;overflow:hidden;padding:4px;box-sizing:border-box}.history-logo[_ngcontent-%COMP%]   ion-img[_ngcontent-%COMP%]{width:100%;height:100%;-o-object-fit:contain;object-fit:contain}.history-info[_ngcontent-%COMP%]{flex:1;display:flex;flex-direction:column;grid-gap:2px;gap:2px;min-width:0}.history-info[_ngcontent-%COMP%]   .history-brand[_ngcontent-%COMP%]{font-size:14px;font-weight:700;color:#1d1f28;white-space:nowrap;overflow:hidden;text-overflow:ellipsis}.history-info[_ngcontent-%COMP%]   .history-value[_ngcontent-%COMP%]{font-size:13px;font-weight:700;color:var(--ion-color-primary)}.history-info[_ngcontent-%COMP%]   .history-text[_ngcontent-%COMP%]{font-size:12px;color:#1d1f28;line-height:1.35}.history-info[_ngcontent-%COMP%]   .history-country[_ngcontent-%COMP%]{font-size:11px;color:var(--ion-color-gray-alt)}.history-right[_ngcontent-%COMP%]{flex-shrink:0;display:flex;flex-direction:column;align-items:flex-end;grid-gap:2px;gap:2px}.history-date[_ngcontent-%COMP%]{font-size:11px;color:var(--ion-color-gray-alt)}.history-price[_ngcontent-%COMP%]{font-size:14px;font-weight:700;color:var(--ion-color-dark);flex-shrink:0}.history-price--refunded[_ngcontent-%COMP%]{text-decoration:line-through;color:#6b7280;text-decoration-thickness:2px}.redeem-loader[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:10px;gap:10px;padding:4px 0}.redeem-status-row[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:8px;gap:8px}.redeem-status-dot[_ngcontent-%COMP%]{width:8px;height:8px;border-radius:50%;background:#2dd36f;box-shadow:0 0 #2dd36f80;animation:redeemPulse 1.8s ease-out infinite;flex-shrink:0}.redeem-loader--refunded[_ngcontent-%COMP%]   .redeem-status-text[_ngcontent-%COMP%]{color:#6b7280;text-transform:uppercase;letter-spacing:.4px;font-size:12px}.redeem-loader--refunded[_ngcontent-%COMP%]   .redeem-hint[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{color:#6b7280}.redeem-status-dot--refunded[_ngcontent-%COMP%]{background:#6B7280;box-shadow:none;animation:none}@keyframes redeemPulse{0%{box-shadow:0 0 #2dd36f80}70%{box-shadow:0 0 0 8px #2dd36f00}to{box-shadow:0 0 #2dd36f00}}.redeem-status-text[_ngcontent-%COMP%]{flex:1;font-size:13px;font-weight:700;color:#1d1f28}.redeem-status-eta[_ngcontent-%COMP%]{font-size:11px;font-weight:700;color:var(--ion-color-primary);background:rgba(var(--ion-color-primary-rgb),.1);padding:4px 10px;border-radius:999px;letter-spacing:.2px}.redeem-progress[_ngcontent-%COMP%]{width:100%;height:4px;border-radius:999px;background:#ECEEF4;overflow:hidden}.redeem-progress-fill[_ngcontent-%COMP%]{height:100%;width:0%;background:linear-gradient(90deg,var(--ion-color-primary),var(--ion-color-primary-tint));border-radius:999px;position:relative;overflow:hidden;transition:width 5s linear}.redeem-progress-fill[_ngcontent-%COMP%]:after{content:"";position:absolute;inset:0;background:linear-gradient(90deg,transparent 0%,rgba(255,255,255,.55) 50%,transparent 100%);transform:translate(-100%);animation:redeemProgressShimmer 1.6s linear infinite}@keyframes redeemProgressShimmer{0%{transform:translate(-100%)}to{transform:translate(100%)}}.redeem-hint[_ngcontent-%COMP%]{display:flex;align-items:flex-start;grid-gap:8px;gap:8px;font-size:12px;line-height:1.5;color:var(--ion-color-darkgray-alt);margin:4px 0 0}.redeem-hint[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:16px;color:var(--ion-color-primary);flex-shrink:0;margin-top:1px}.redeem-hint[_ngcontent-%COMP%]   span[_ngcontent-%COMP%]{flex:1}@media (prefers-reduced-motion: reduce){.redeem-progress-fill[_ngcontent-%COMP%]:after, .redeem-status-dot[_ngcontent-%COMP%]{animation:none}}.redeem-code[_ngcontent-%COMP%]{background:linear-gradient(135deg,rgba(var(--ion-color-primary-rgb),.06),rgba(var(--ion-color-primary-rgb),.1));border:1px dashed rgba(var(--ion-color-primary-rgb),.35);border-radius:12px;padding:10px 12px}.redeem-code-label[_ngcontent-%COMP%]{font-size:11px;font-weight:700;color:var(--ion-color-darkgray-alt);text-transform:uppercase;letter-spacing:.4px;margin-bottom:6px}.redeem-code-btn[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;width:100%;background:#ffffff;border:1px solid #E9ECF4;border-radius:10px;padding:10px 12px;cursor:pointer;grid-gap:10px;gap:10px;-webkit-tap-highlight-color:transparent}.redeem-code-btn[_ngcontent-%COMP%]:active{transform:scale(.99)}.redeem-code-btn[_ngcontent-%COMP%]   .redeem-code-value[_ngcontent-%COMP%]{flex:1;font-size:14px;font-weight:700;color:var(--ion-color-primary);letter-spacing:.5px;text-align:left;word-break:break-all}.redeem-code-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:var(--ion-color-primary);flex-shrink:0}.redeem-actions[_ngcontent-%COMP%]{display:flex;flex-wrap:wrap;grid-gap:8px;gap:8px}.redeem-btn[_ngcontent-%COMP%]{display:inline-flex;align-items:center;justify-content:center;grid-gap:6px;gap:6px;flex:1 1 0;min-width:0;border:0;border-radius:50px;padding:9px 14px;font-size:13px;font-weight:700;cursor:pointer;-webkit-tap-highlight-color:transparent;transition:background .15s ease,transform .12s ease}.redeem-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:16px}.redeem-btn[_ngcontent-%COMP%]:active{transform:scale(.98)}.redeem-btn.redeem-btn--primary[_ngcontent-%COMP%]{background:var(--ion-color-primary);color:#fff}.redeem-btn.redeem-btn--primary[_ngcontent-%COMP%]:active{background:var(--ion-color-primary-shade)}.redeem-btn.redeem-btn--ghost[_ngcontent-%COMP%]{background:transparent;color:var(--ion-color-primary);border:1px solid rgba(var(--ion-color-primary-rgb),.2)}.redeem-btn.redeem-btn--ghost[_ngcontent-%COMP%]:active{background:rgba(var(--ion-color-primary-rgb),.06)}.redeem-btn.redeem-btn--icon[_ngcontent-%COMP%]{flex:0 0 auto;width:38px;height:38px;padding:0;margin-left:auto}.redeem-btn.redeem-btn--icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px}.empty-state[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:center;justify-content:center;text-align:center;padding:40px 24px;min-height:60vh;grid-gap:12px;gap:12px}.empty-state[_ngcontent-%COMP%]   .empty-icon[_ngcontent-%COMP%]{width:72px;height:72px;border-radius:50%;background:rgba(var(--ion-color-primary-rgb),.1);display:flex;align-items:center;justify-content:center;margin-bottom:4px}.empty-state[_ngcontent-%COMP%]   .empty-icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:36px;color:var(--ion-color-primary)}.empty-state[_ngcontent-%COMP%]   .empty-title[_ngcontent-%COMP%]{font-size:18px;font-weight:800;color:var(--ion-color-dark);margin:0}.empty-state[_ngcontent-%COMP%]   .empty-desc[_ngcontent-%COMP%]{font-size:14px;color:var(--ion-color-gray-alt);margin:0 0 16px;max-width:280px;line-height:1.5}',
                  ],
                  changeDetection: 0,
                })),
                t
              );
            })(),
          },
        ];
      let W = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = g.oAB({ type: t })),
          (t.ɵinj = g.cJS({ imports: [[a.Bz.forChild(K)], a.Bz] })),
          t
        );
      })();
      var X = n(54364);
      let tt = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = g.oAB({ type: t })),
          (t.ɵinj = g.cJS({ imports: [[o.ez, i.u5, r.aw, s.Pc, W, X.V]] })),
          t
        );
      })();
    },
  },
]);
