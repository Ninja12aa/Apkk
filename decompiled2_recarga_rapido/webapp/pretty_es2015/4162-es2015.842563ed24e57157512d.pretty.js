"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [4162],
  {
    44162: function (e, t, n) {
      (n.r(t),
        n.d(t, {
          ForgotPasswordPageModule: function () {
            return i;
          },
        }));
      var o = n(38583),
        r = n(3679),
        s = n(5469),
        p = n(94490),
        a = n(34481),
        c = n(88720);
      const l = [
        {
          path: "",
          component: (() => {
            class e {
              constructor() {}
            }
            return (
              (e.ɵfac = function (t) {
                return new (t || e)();
              }),
              (e.ɵcmp = c.Xpm({
                type: e,
                selectors: [["app-forgot-password"]],
                decls: 0,
                vars: 0,
                template: function (e, t) {},
                styles: [""],
              })),
              e
            );
          })(),
        },
        {
          path: "step-one",
          loadChildren: () =>
            Promise.all([n.e(8592), n.e(7885)])
              .then(n.bind(n, 37885))
              .then((e) => e.StepOnePageModule),
        },
        {
          path: "step-two",
          loadChildren: () =>
            n
              .e(6095)
              .then(n.bind(n, 86095))
              .then((e) => e.StepTwoPageModule),
        },
        {
          path: "step-three",
          loadChildren: () =>
            Promise.all([n.e(8592), n.e(1172)])
              .then(n.bind(n, 81172))
              .then((e) => e.StepThreePageModule),
        },
      ];
      let u = (() => {
          class e {}
          return (
            (e.ɵfac = function (t) {
              return new (t || e)();
            }),
            (e.ɵmod = c.oAB({ type: e })),
            (e.ɵinj = c.cJS({ imports: [[a.Bz.forChild(l)], a.Bz] })),
            e
          );
        })(),
        i = (() => {
          class e {}
          return (
            (e.ɵfac = function (t) {
              return new (t || e)();
            }),
            (e.ɵmod = c.oAB({ type: e })),
            (e.ɵinj = c.cJS({ imports: [[o.ez, r.u5, r.UX, s.aw, p.Pc, u]] })),
            e
          );
        })();
    },
  },
]);
