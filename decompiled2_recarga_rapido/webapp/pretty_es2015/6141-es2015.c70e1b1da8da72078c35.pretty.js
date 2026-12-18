"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [6141],
  {
    96141: function (e, n, t) {
      (t.r(n),
        t.d(n, {
          AppWeb: function () {
            return s;
          },
        }));
      var i = t(8239),
        r = t(68384);
      class s extends r.WebPlugin {
        constructor() {
          (super(),
            (this.handleVisibilityChange = () => {
              const e = { isActive: !0 !== document.hidden };
              (this.notifyListeners("appStateChange", e),
                document.hidden
                  ? this.notifyListeners("pause", null)
                  : this.notifyListeners("resume", null));
            }),
            document.addEventListener(
              "visibilitychange",
              this.handleVisibilityChange,
              !1,
            ));
        }
        exitApp() {
          throw this.unimplemented("Not implemented on web.");
        }
        getInfo() {
          var e = this;
          return (0, i.Z)(function* () {
            throw e.unimplemented("Not implemented on web.");
          })();
        }
        getLaunchUrl() {
          return (0, i.Z)(function* () {
            return { url: "" };
          })();
        }
        getState() {
          return (0, i.Z)(function* () {
            return { isActive: !0 !== document.hidden };
          })();
        }
        minimizeApp() {
          var e = this;
          return (0, i.Z)(function* () {
            throw e.unimplemented("Not implemented on web.");
          })();
        }
      }
    },
  },
]);
