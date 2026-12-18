"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [3547],
  {
    43547: function (n, e, r) {
      (r.r(e),
        r.d(e, {
          AppLauncherWeb: function () {
            return p;
          },
        }));
      var u = r(8239),
        c = r(68384);
      class p extends c.WebPlugin {
        canOpenUrl(n) {
          return (0, u.Z)(function* () {
            return { value: !0 };
          })();
        }
        openUrl(n) {
          return (0, u.Z)(function* () {
            return (window.open(n.url, "_blank"), { completed: !0 });
          })();
        }
      }
    },
  },
]);
