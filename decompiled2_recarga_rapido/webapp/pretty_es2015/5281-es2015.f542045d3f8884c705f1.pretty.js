"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [5281],
  {
    95281: function (e, t, n) {
      (n.r(t),
        n.d(t, {
          createSwipeBackGesture: function () {
            return c;
          },
        }));
      var r = n(71567),
        a = n(39461);
      n(40960);
      const c = (e, t, n, c, o) => {
        const i = e.ownerDocument.defaultView;
        return (0, a.createGesture)({
          el: e,
          gestureName: "goback-swipe",
          gesturePriority: 40,
          threshold: 10,
          canStart: (e) => e.startX <= 50 && t(),
          onStart: n,
          onMove: (e) => {
            c(e.deltaX / i.innerWidth);
          },
          onEnd: (e) => {
            const t = i.innerWidth,
              n = e.deltaX / t,
              a = e.velocityX,
              c = a >= 0 && (a > 0.2 || e.deltaX > t / 2),
              s = (c ? 1 - n : n) * t;
            let u = 0;
            if (s > 5) {
              const e = s / Math.abs(a);
              u = Math.min(e, 540);
            }
            o(c, n <= 0 ? 0.01 : (0, r.k)(0, n, 0.9999), u);
          },
        });
      };
    },
  },
]);
