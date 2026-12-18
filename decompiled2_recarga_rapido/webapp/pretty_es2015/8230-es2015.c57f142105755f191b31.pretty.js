"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [8230],
  {
    43727: function (e, n, t) {
      t.d(n, {
        G: function () {
          return s;
        },
      });
      var i = t(38583),
        o = t(94490),
        c = t(5469),
        r = t(88720);
      let s = (() => {
        class e {}
        return (
          (e.ɵfac = function (n) {
            return new (n || e)();
          }),
          (e.ɵmod = r.oAB({ type: e })),
          (e.ɵinj = r.cJS({ imports: [[i.ez, o.Pc, c.aw]] })),
          e
        );
      })();
    },
    38230: function (e, n, t) {
      (t.r(n),
        t.d(n, {
          EsimHelpPageModule: function () {
            return h;
          },
        }));
      var i = t(38583),
        o = t(3679),
        c = t(94490),
        r = t(34481),
        s = t(88720),
        a = t(48129),
        l = t(60682),
        p = t(5469);
      const u = [
        {
          path: "",
          component: (() => {
            class e {
              constructor(e) {
                this._analyticsService = e;
              }
              ngOnInit() {}
              ionViewDidEnter() {
                (this._analyticsService.setFirebaseScreenName(
                  "esim_help",
                  "EsimHelpPage",
                ),
                  this._analyticsService.logFirebaseEvent(
                    this._analyticsService.CUSTOM_EVENTS.RR_PAGE_VIEW_ESIM_HELP,
                  ));
              }
            }
            return (
              (e.ɵfac = function (n) {
                return new (n || e)(s.Y36(a.y));
              }),
              (e.ɵcmp = s.Xpm({
                type: e,
                selectors: [["app-esim-help"]],
                decls: 16,
                vars: 6,
                consts: [
                  ["slot", "start"],
                  ["menu", "main-content", 1, "menu-btn"],
                  ["src", "assets/imgs/menu_outline.svg"],
                  [1, "ion-padding"],
                  [1, "help-container"],
                  ["active", "help"],
                ],
                template: function (e, n) {
                  (1 & e &&
                    (s.TgZ(0, "ion-header"),
                    s.TgZ(1, "ion-toolbar"),
                    s.TgZ(2, "ion-buttons", 0),
                    s.TgZ(3, "ion-menu-button", 1),
                    s._UZ(4, "ion-icon", 2),
                    s.qZA(),
                    s.qZA(),
                    s.TgZ(5, "ion-title"),
                    s._uU(6),
                    s.ALo(7, "translate"),
                    s.qZA(),
                    s.qZA(),
                    s.qZA(),
                    s.TgZ(8, "ion-content", 3),
                    s.TgZ(9, "div", 4),
                    s.TgZ(10, "h2"),
                    s._uU(11),
                    s.ALo(12, "translate"),
                    s.qZA(),
                    s.TgZ(13, "p"),
                    s._uU(14, "Esta es la p\xe1gina de ayuda de eSIM."),
                    s.qZA(),
                    s.qZA(),
                    s.qZA(),
                    s._UZ(15, "app-esim-tabs", 5)),
                    2 & e &&
                      (s.xp6(6),
                      s.hij(" ", s.lcZ(7, 2, "esim_tabs.help"), " "),
                      s.xp6(5),
                      s.Oqu(s.lcZ(12, 4, "esim_tabs.help"))));
                },
                directives: [c.Gu, c.sr, c.Sm, c.fG, c.gu, c.wd, c.W2, l.K],
                pipes: [p.X$],
                styles: [
                  ".help-container[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:center;justify-content:center;height:100%;text-align:center}.help-container[_ngcontent-%COMP%]   h2[_ngcontent-%COMP%]{color:var(--ion-color-primary);margin-bottom:1rem}.help-container[_ngcontent-%COMP%]   p[_ngcontent-%COMP%]{color:var(--ion-color-medium)}",
                ],
              })),
              e
            );
          })(),
        },
      ];
      let m = (() => {
        class e {}
        return (
          (e.ɵfac = function (n) {
            return new (n || e)();
          }),
          (e.ɵmod = s.oAB({ type: e })),
          (e.ɵinj = s.cJS({ imports: [[r.Bz.forChild(u)], r.Bz] })),
          e
        );
      })();
      var g = t(43727);
      let h = (() => {
        class e {}
        return (
          (e.ɵfac = function (n) {
            return new (n || e)();
          }),
          (e.ɵmod = s.oAB({ type: e })),
          (e.ɵinj = s.cJS({ imports: [[i.ez, o.u5, c.Pc, m, g.G, p.aw]] })),
          e
        );
      })();
    },
  },
]);
