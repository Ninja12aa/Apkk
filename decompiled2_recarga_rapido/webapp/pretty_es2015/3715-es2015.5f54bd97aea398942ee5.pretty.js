"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [3715],
  {
    53715: function (e, r, s) {
      (s.r(r),
        s.d(r, {
          AppTrackingTransparencyWeb: function () {
            return n;
          },
        }));
      var t = s(68384);
      class n extends t.WebPlugin {
        getStatus() {
          return Promise.resolve({ status: "authorized" });
        }
        requestPermission() {
          return Promise.resolve({ status: "authorized" });
        }
      }
    },
  },
]);
