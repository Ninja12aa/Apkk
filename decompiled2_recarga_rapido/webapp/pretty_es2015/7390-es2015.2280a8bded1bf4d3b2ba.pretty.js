"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [7390],
  {
    7390: function (e, n, t) {
      (t.r(n),
        t.d(n, {
          ActionSheetWeb: function () {
            return i;
          },
        }));
      var o = t(8239),
        c = t(68384);
      class i extends c.WebPlugin {
        showActions(e) {
          return (0, o.Z)(function* () {
            return new Promise((n, t) => {
              let c = document.querySelector("pwa-action-sheet");
              (c ||
                ((c = document.createElement("pwa-action-sheet")),
                document.body.appendChild(c)),
                (c.header = e.title),
                (c.cancelable = !1),
                (c.options = e.options),
                c.addEventListener(
                  "onSelection",
                  (function () {
                    var e = (0, o.Z)(function* (e) {
                      n({ index: e.detail });
                    });
                    return function (n) {
                      return e.apply(this, arguments);
                    };
                  })(),
                ));
            });
          })();
        }
      }
    },
  },
]);
