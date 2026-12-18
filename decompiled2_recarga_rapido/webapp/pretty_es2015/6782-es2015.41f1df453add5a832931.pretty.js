"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [6782],
  {
    46782: function (e, t, n) {
      n.d(t, {
        R: function () {
          return r;
        },
      });
      var s = n(85345);
      function r(e) {
        return (t) => t.lift(new i(e));
      }
      class i {
        constructor(e) {
          this.notifier = e;
        }
        call(e, t) {
          const n = new c(e),
            r = (0, s.ft)(this.notifier, new s.IY(n));
          return r && !n.seenValue ? (n.add(r), t.subscribe(n)) : n;
        }
      }
      class c extends s.Ds {
        constructor(e) {
          (super(e), (this.seenValue = !1));
        }
        notifyNext() {
          ((this.seenValue = !0), this.complete());
        }
        notifyComplete() {}
      }
    },
  },
]);
