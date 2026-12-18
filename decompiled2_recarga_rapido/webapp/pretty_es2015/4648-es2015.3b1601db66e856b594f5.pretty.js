"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [4648],
  {
    54648: function (e, r, n) {
      (n.r(r),
        n.d(r, {
          ShareWeb: function () {
            return i;
          },
        }));
      var a = n(8239),
        t = n(68384);
      class i extends t.WebPlugin {
        canShare() {
          return (0, a.Z)(function* () {
            return "undefined" != typeof navigator && navigator.share
              ? { value: !0 }
              : { value: !1 };
          })();
        }
        share(e) {
          var r = this;
          return (0, a.Z)(function* () {
            if ("undefined" == typeof navigator || !navigator.share)
              throw r.unavailable("Share API not available in this browser");
            return (
              yield navigator.share({
                title: e.title,
                text: e.text,
                url: e.url,
              }),
              {}
            );
          })();
        }
      }
    },
  },
]);
