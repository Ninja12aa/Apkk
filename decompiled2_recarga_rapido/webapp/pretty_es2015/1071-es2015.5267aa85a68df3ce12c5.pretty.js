"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [1071],
  {
    81071: function (e, n, r) {
      (r.r(n),
        r.d(n, {
          FacebookLoginWeb: function () {
            return s;
          },
        }));
      var t = r(8239),
        o = r(46300);
      class s extends o.Uw {
        initialize(e) {
          var n = this;
          return (0, t.Z)(function* () {
            return (
              yield n.loadScript(e.locale),
              FB.init(Object.assign(Object.assign({}, { version: "v17.0" }), e))
            );
          })();
        }
        loadScript(e) {
          if ("undefined" == typeof document)
            return Promise.reject("document global not found");
          if (document.getElementById("fb")) return Promise.resolve();
          const n = document.getElementsByTagName("head")[0],
            r = document.createElement("script");
          return new Promise((t) => {
            ((r.onload = () => t()),
              (r.defer = !0),
              (r.async = !0),
              (r.id = "fb"),
              (r.src = `https://connect.facebook.net/${null != e ? e : "en_US"}/sdk.js`),
              n.appendChild(r));
          });
        }
        login(e) {
          return (0, t.Z)(function* () {
            return new Promise((n, r) => {
              FB.login(
                (e) => {
                  "connected" === e.status
                    ? n({ accessToken: { token: e.authResponse.accessToken } })
                    : r({ accessToken: { token: null } });
                },
                { scope: e.permissions.join(",") },
              );
            });
          })();
        }
        logout() {
          return (0, t.Z)(function* () {
            return new Promise((e) => FB.logout(() => e()));
          })();
        }
        reauthorize() {
          return (0, t.Z)(function* () {
            return new Promise((e) => FB.reauthorize((n) => e(n)));
          })();
        }
        getCurrentAccessToken() {
          return (0, t.Z)(function* () {
            return new Promise((e, n) => {
              FB.getLoginStatus((r) => {
                "connected" === r.status
                  ? e({
                      accessToken: {
                        applicationId: void 0,
                        declinedPermissions: [],
                        expires: void 0,
                        isExpired: void 0,
                        lastRefresh: void 0,
                        permissions: [],
                        token: r.authResponse.accessToken,
                        userId: r.authResponse.userID,
                      },
                    })
                  : n({ accessToken: { token: null } });
              });
            });
          })();
        }
        getProfile(e) {
          return (0, t.Z)(function* () {
            const n = e.fields.join(",");
            return new Promise((e, r) => {
              FB.api("/me", { fields: n }, (n) => {
                n.error ? r(n.error.message) : e(n);
              });
            });
          })();
        }
        logEvent() {
          return (0, t.Z)(function* () {
            return Promise.resolve();
          })();
        }
        setAutoLogAppEventsEnabled() {
          return (0, t.Z)(function* () {
            return Promise.resolve();
          })();
        }
        setAdvertiserTrackingEnabled() {
          return (0, t.Z)(function* () {
            return Promise.resolve();
          })();
        }
        setAdvertiserIDCollectionEnabled() {
          return (0, t.Z)(function* () {
            return Promise.resolve();
          })();
        }
      }
    },
  },
]);
