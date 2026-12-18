"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [5182],
  {
    95182: function (n, e, t) {
      (t.r(e),
        t.d(e, {
          NetworkWeb: function () {
            return s;
          },
          Network: function () {
            return a;
          },
        }));
      var o = t(8239),
        i = t(68384);
      function c() {
        const n =
          window.navigator.connection ||
          window.navigator.mozConnection ||
          window.navigator.webkitConnection;
        let e = "unknown";
        const t = n ? n.type || n.effectiveType : null;
        if (t && "string" == typeof t)
          switch (t) {
            case "bluetooth":
            case "cellular":
            case "slow-2g":
            case "2g":
            case "3g":
              e = "cellular";
              break;
            case "none":
              e = "none";
              break;
            case "ethernet":
            case "wifi":
            case "wimax":
            case "4g":
              e = "wifi";
              break;
            case "other":
            case "unknown":
              e = "unknown";
          }
        return e;
      }
      class s extends i.WebPlugin {
        constructor() {
          (super(),
            (this.handleOnline = () => {
              const n = c();
              this.notifyListeners("networkStatusChange", {
                connected: !0,
                connectionType: n,
              });
            }),
            (this.handleOffline = () => {
              this.notifyListeners("networkStatusChange", {
                connected: !1,
                connectionType: "none",
              });
            }),
            "undefined" != typeof window &&
              (window.addEventListener("online", this.handleOnline),
              window.addEventListener("offline", this.handleOffline)));
        }
        getStatus() {
          var n = this;
          return (0, o.Z)(function* () {
            if (!window.navigator)
              throw n.unavailable(
                "Browser does not support the Network Information API",
              );
            const e = window.navigator.onLine,
              t = c();
            return { connected: e, connectionType: e ? t : "none" };
          })();
        }
      }
      const a = new s();
    },
  },
]);
