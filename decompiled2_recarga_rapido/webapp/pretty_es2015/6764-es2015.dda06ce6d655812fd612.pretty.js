"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [6764],
  {
    26764: function (n, o, r) {
      (r.r(o),
        r.d(o, {
          BrowserWeb: function () {
            return s;
          },
          Browser: function () {
            return i;
          },
        }));
      var e = r(8239),
        t = r(68384);
      class s extends t.WebPlugin {
        constructor() {
          (super(), (this._lastWindow = null));
        }
        open(n) {
          var o = this;
          return (0, e.Z)(function* () {
            o._lastWindow = window.open(n.url, n.windowName || "_blank");
          })();
        }
        close() {
          var n = this;
          return (0, e.Z)(function* () {
            return new Promise((o, r) => {
              null != n._lastWindow
                ? (n._lastWindow.close(), (n._lastWindow = null), o())
                : r("No active window to close!");
            });
          })();
        }
      }
      const i = new s();
    },
  },
]);
