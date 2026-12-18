"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [60],
  {
    86272: function (e, t, n) {
      (n.r(t),
        n.d(t, {
          startTapClick: function () {
            return i;
          },
        }));
      var o = n(71567);
      const i = (e) => {
          let t,
            n,
            i,
            v,
            p = 10 * -u,
            f = 0;
          const L =
              e.getBoolean("animated", !0) && e.getBoolean("rippleEffect", !0),
            m = new WeakMap(),
            h = (e) => {
              ((p = (0, o.q)(e)), g(e));
            },
            E = () => {
              (clearTimeout(v), (v = void 0), n && (b(!1), (n = void 0)));
            },
            w = (e) => {
              n ||
                (void 0 !== t && null !== t.parentElement) ||
                ((t = void 0), k(s(e), e));
            },
            g = (e) => {
              k(void 0, e);
            },
            k = (e, t) => {
              if (e && e === n) return;
              (clearTimeout(v), (v = void 0));
              const { x: i, y: s } = (0, o.p)(t);
              if (n) {
                if (m.has(n)) throw new Error("internal error");
                (n.classList.contains(c) || q(n, i, s), b(!0));
              }
              if (e) {
                const t = m.get(e);
                t && (clearTimeout(t), m.delete(e));
                const n = a(e) ? 0 : d;
                (e.classList.remove(c),
                  (v = setTimeout(() => {
                    (q(e, i, s), (v = void 0));
                  }, n)));
              }
              n = e;
            },
            q = (e, t, n) => {
              ((f = Date.now()), e.classList.add(c));
              const o = L && r(e);
              o && o.addRipple && (T(), (i = o.addRipple(t, n)));
            },
            T = () => {
              void 0 !== i && (i.then((e) => e()), (i = void 0));
            },
            b = (e) => {
              T();
              const t = n;
              if (!t) return;
              const o = l - Date.now() + f;
              if (e && o > 0 && !a(t)) {
                const e = setTimeout(() => {
                  (t.classList.remove(c), m.delete(t));
                }, l);
                m.set(t, e);
              } else t.classList.remove(c);
            },
            S = document;
          (S.addEventListener("ionScrollStart", (e) => {
            ((t = e.target), E());
          }),
            S.addEventListener("ionScrollEnd", () => {
              t = void 0;
            }),
            S.addEventListener("ionGestureCaptured", E),
            S.addEventListener(
              "touchstart",
              (e) => {
                ((p = (0, o.q)(e)), w(e));
              },
              !0,
            ),
            S.addEventListener("touchcancel", h, !0),
            S.addEventListener("touchend", h, !0),
            S.addEventListener(
              "mousedown",
              (e) => {
                const t = (0, o.q)(e) - u;
                p < t && w(e);
              },
              !0,
            ),
            S.addEventListener(
              "mouseup",
              (e) => {
                const t = (0, o.q)(e) - u;
                p < t && g(e);
              },
              !0,
            ));
        },
        s = (e) => {
          if (!e.composedPath) return e.target.closest(".ion-activatable");
          {
            const t = e.composedPath();
            for (let e = 0; e < t.length - 2; e++) {
              const n = t[e];
              if (n.classList && n.classList.contains("ion-activatable"))
                return n;
            }
          }
        },
        a = (e) => e.classList.contains("ion-activatable-instant"),
        r = (e) => {
          if (e.shadowRoot) {
            const t = e.shadowRoot.querySelector("ion-ripple-effect");
            if (t) return t;
          }
          return e.querySelector("ion-ripple-effect");
        },
        c = "ion-activated",
        d = 200,
        l = 200,
        u = 2500;
    },
  },
]);
