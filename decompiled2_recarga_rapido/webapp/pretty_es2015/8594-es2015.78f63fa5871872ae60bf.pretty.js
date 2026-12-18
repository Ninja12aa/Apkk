"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [8594],
  {
    28594: function (t, e, a) {
      (a.r(e),
        a.d(e, {
          create: function () {
            return r;
          },
        }));
      var n = {};
      ((function t(e, a, n, r) {
        var o = !!(
            e.Worker &&
            e.Blob &&
            e.Promise &&
            e.OffscreenCanvas &&
            e.OffscreenCanvasRenderingContext2D &&
            e.HTMLCanvasElement &&
            e.HTMLCanvasElement.prototype.transferControlToOffscreen &&
            e.URL &&
            e.URL.createObjectURL
          ),
          i = "function" == typeof Path2D && "function" == typeof DOMMatrix,
          l = (function () {
            if (!e.OffscreenCanvas) return !1;
            try {
              var t = new OffscreenCanvas(1, 1),
                a = t.getContext("2d");
              a.fillRect(0, 0, 1, 1);
              var n = t.transferToImageBitmap();
              a.createPattern(n, "no-repeat");
            } catch (r) {
              return !1;
            }
            return !0;
          })();
        function s() {}
        function c(t) {
          var n = a.exports.Promise,
            r = void 0 !== n ? n : e.Promise;
          return "function" == typeof r ? new r(t) : (t(s, s), null);
        }
        var f,
          h,
          u,
          d =
            ((f = l),
            (h = new Map()),
            {
              transform: function (t) {
                if (f) return t;
                if (h.has(t)) return h.get(t);
                var e = new OffscreenCanvas(t.width, t.height);
                return (e.getContext("2d").drawImage(t, 0, 0), h.set(t, e), e);
              },
              clear: function () {
                h.clear();
              },
            }),
          m = (function () {
            var t,
              e,
              a = Math.floor(1e3 / 60),
              n = {},
              r = 0;
            return (
              "function" == typeof requestAnimationFrame &&
              "function" == typeof cancelAnimationFrame
                ? ((t = function (t) {
                    var e = Math.random();
                    return (
                      (n[e] = requestAnimationFrame(function o(i) {
                        r === i || r + a - 1 < i
                          ? ((r = i), delete n[e], t())
                          : (n[e] = requestAnimationFrame(o));
                      })),
                      e
                    );
                  }),
                  (e = function (t) {
                    n[t] && cancelAnimationFrame(n[t]);
                  }))
                : ((t = function (t) {
                    return setTimeout(t, a);
                  }),
                  (e = function (t) {
                    return clearTimeout(t);
                  })),
              { frame: t, cancel: e }
            );
          })(),
          p = (function () {
            var e,
              a,
              r = {};
            return function () {
              if (e) return e;
              if (!n && o) {
                var i = [
                  "var CONFETTI, SIZE = {}, module = {};",
                  "(" + t.toString() + ")(this, module, true, SIZE);",
                  "onmessage = function(msg) {",
                  "  if (msg.data.options) {",
                  "    CONFETTI(msg.data.options).then(function () {",
                  "      if (msg.data.callback) {",
                  "        postMessage({ callback: msg.data.callback });",
                  "      }",
                  "    });",
                  "  } else if (msg.data.reset) {",
                  "    CONFETTI && CONFETTI.reset();",
                  "  } else if (msg.data.resize) {",
                  "    SIZE.width = msg.data.resize.width;",
                  "    SIZE.height = msg.data.resize.height;",
                  "  } else if (msg.data.canvas) {",
                  "    SIZE.width = msg.data.canvas.width;",
                  "    SIZE.height = msg.data.canvas.height;",
                  "    CONFETTI = module.exports.create(msg.data.canvas);",
                  "  }",
                  "}",
                ].join("\n");
                try {
                  e = new Worker(URL.createObjectURL(new Blob([i])));
                } catch (l) {
                  return (
                    "undefined" != typeof console &&
                      "function" == typeof console.warn &&
                      console.warn("\ud83c\udf8a Could not load worker", l),
                    null
                  );
                }
                !(function (t) {
                  function e(e, a) {
                    t.postMessage({ options: e || {}, callback: a });
                  }
                  ((t.init = function (e) {
                    var a = e.transferControlToOffscreen();
                    t.postMessage({ canvas: a }, [a]);
                  }),
                    (t.fire = function (n, o, i) {
                      if (a) return (e(n, null), a);
                      var l = Math.random().toString(36).slice(2);
                      return (a = c(function (o) {
                        function s(e) {
                          e.data.callback === l &&
                            (delete r[l],
                            t.removeEventListener("message", s),
                            (a = null),
                            d.clear(),
                            i(),
                            o());
                        }
                        (t.addEventListener("message", s),
                          e(n, l),
                          (r[l] = s.bind(null, { data: { callback: l } })));
                      }));
                    }),
                    (t.reset = function () {
                      for (var e in (t.postMessage({ reset: !0 }), r))
                        (r[e](), delete r[e]);
                    }));
                })(e);
              }
              return e;
            };
          })(),
          g = {
            particleCount: 50,
            angle: 90,
            spread: 45,
            startVelocity: 45,
            decay: 0.9,
            gravity: 1,
            drift: 0,
            ticks: 200,
            x: 0.5,
            y: 0.5,
            shapes: ["square", "circle"],
            zIndex: 100,
            colors: [
              "#26ccff",
              "#a25afd",
              "#ff5e7e",
              "#88ff5a",
              "#fcff42",
              "#ffa62d",
              "#ff36ff",
            ],
            disableForReducedMotion: !1,
            scalar: 1,
          };
        function b(t, e, a) {
          return (function (t, e) {
            return e ? e(t) : t;
          })(
            t &&
              (function (t) {
                return null != t;
              })(t[e])
              ? t[e]
              : g[e],
            a,
          );
        }
        function M(t) {
          return t < 0 ? 0 : Math.floor(t);
        }
        function v(t, e) {
          return Math.floor(Math.random() * (e - t)) + t;
        }
        function y(t) {
          return parseInt(t, 16);
        }
        function w(t) {
          return t.map(x);
        }
        function x(t) {
          var e = String(t).replace(/[^0-9a-f]/gi, "");
          return (
            e.length < 6 && (e = e[0] + e[0] + e[1] + e[1] + e[2] + e[2]),
            {
              r: y(e.substring(0, 2)),
              g: y(e.substring(2, 4)),
              b: y(e.substring(4, 6)),
            }
          );
        }
        function C(t) {
          ((t.width = document.documentElement.clientWidth),
            (t.height = document.documentElement.clientHeight));
        }
        function I(t) {
          var e = t.getBoundingClientRect();
          ((t.width = e.width), (t.height = e.height));
        }
        function T(t) {
          var e = t.angle * (Math.PI / 180),
            a = t.spread * (Math.PI / 180);
          return {
            x: t.x,
            y: t.y,
            wobble: 10 * Math.random(),
            wobbleSpeed: Math.min(0.11, 0.1 * Math.random() + 0.05),
            velocity: 0.5 * t.startVelocity + Math.random() * t.startVelocity,
            angle2D: -e + (0.5 * a - Math.random() * a),
            tiltAngle: (0.5 * Math.random() + 0.25) * Math.PI,
            color: t.color,
            shape: t.shape,
            tick: 0,
            totalTicks: t.ticks,
            decay: t.decay,
            drift: t.drift,
            random: Math.random() + 2,
            tiltSin: 0,
            tiltCos: 0,
            wobbleX: 0,
            wobbleY: 0,
            gravity: 3 * t.gravity,
            ovalScalar: 0.6,
            scalar: t.scalar,
            flat: t.flat,
          };
        }
        function E(t, a) {
          var l,
            s = !t,
            f = !!b(a || {}, "resize"),
            h = !1,
            u = b(a, "disableForReducedMotion", Boolean),
            g = o && b(a || {}, "useWorker") ? p() : null,
            y = s ? C : I,
            x = !(!t || !g || !t.__confetti_initialized),
            E =
              "function" == typeof matchMedia &&
              matchMedia("(prefers-reduced-motion)").matches;
          function P(e, a, o) {
            for (
              var s = b(e, "particleCount", M),
                f = b(e, "angle", Number),
                h = b(e, "spread", Number),
                u = b(e, "startVelocity", Number),
                p = b(e, "decay", Number),
                g = b(e, "gravity", Number),
                x = b(e, "drift", Number),
                C = b(e, "colors", w),
                I = b(e, "ticks", Number),
                E = b(e, "shapes"),
                P = b(e, "scalar"),
                S = !!b(e, "flat"),
                k = (function (t) {
                  var e = b(t, "origin", Object);
                  return (
                    (e.x = b(e, "x", Number)),
                    (e.y = b(e, "y", Number)),
                    e
                  );
                })(e),
                O = s,
                B = [],
                A = t.width * k.x,
                F = t.height * k.y;
              O--;
            )
              B.push(
                T({
                  x: A,
                  y: F,
                  angle: f,
                  spread: h,
                  startVelocity: u,
                  color: C[O % C.length],
                  shape: E[v(0, E.length)],
                  ticks: I,
                  decay: p,
                  gravity: g,
                  drift: x,
                  scalar: P,
                  flat: S,
                }),
              );
            return l
              ? l.addFettis(B)
              : ((l = (function (t, e, a, o, l) {
                  var s,
                    f,
                    h = e.slice(),
                    u = t.getContext("2d"),
                    p = c(function (e) {
                      function c() {
                        ((s = f = null),
                          u.clearRect(0, 0, o.width, o.height),
                          d.clear(),
                          l(),
                          e());
                      }
                      ((s = m.frame(function e() {
                        (n &&
                          !(o.width === r.width && o.height === r.height) &&
                          ((o.width = t.width = r.width),
                          (o.height = t.height = r.height)),
                          !o.width &&
                            !o.height &&
                            (a(t), (o.width = t.width), (o.height = t.height)),
                          u.clearRect(0, 0, o.width, o.height),
                          (h = h.filter(function (t) {
                            return (function (t, e) {
                              ((e.x +=
                                Math.cos(e.angle2D) * e.velocity + e.drift),
                                (e.y +=
                                  Math.sin(e.angle2D) * e.velocity + e.gravity),
                                (e.velocity *= e.decay),
                                e.flat
                                  ? ((e.wobble = 0),
                                    (e.wobbleX = e.x + 10 * e.scalar),
                                    (e.wobbleY = e.y + 10 * e.scalar),
                                    (e.tiltSin = 0),
                                    (e.tiltCos = 0),
                                    (e.random = 1))
                                  : ((e.wobble += e.wobbleSpeed),
                                    (e.wobbleX =
                                      e.x + 10 * e.scalar * Math.cos(e.wobble)),
                                    (e.wobbleY =
                                      e.y + 10 * e.scalar * Math.sin(e.wobble)),
                                    (e.tiltAngle += 0.1),
                                    (e.tiltSin = Math.sin(e.tiltAngle)),
                                    (e.tiltCos = Math.cos(e.tiltAngle)),
                                    (e.random = Math.random() + 2)));
                              var a = e.tick++ / e.totalTicks,
                                n = e.x + e.random * e.tiltCos,
                                r = e.y + e.random * e.tiltSin,
                                o = e.wobbleX + e.random * e.tiltCos,
                                l = e.wobbleY + e.random * e.tiltSin;
                              if (
                                ((t.fillStyle =
                                  "rgba(" +
                                  e.color.r +
                                  ", " +
                                  e.color.g +
                                  ", " +
                                  e.color.b +
                                  ", " +
                                  (1 - a) +
                                  ")"),
                                t.beginPath(),
                                i &&
                                  "path" === e.shape.type &&
                                  "string" == typeof e.shape.path &&
                                  Array.isArray(e.shape.matrix))
                              )
                                t.fill(
                                  (function (t, e, a, n, r, o, i) {
                                    var l = new Path2D(t),
                                      s = new Path2D();
                                    s.addPath(l, new DOMMatrix(e));
                                    var c = new Path2D();
                                    return (
                                      c.addPath(
                                        s,
                                        new DOMMatrix([
                                          Math.cos(i) * r,
                                          Math.sin(i) * r,
                                          -Math.sin(i) * o,
                                          Math.cos(i) * o,
                                          a,
                                          n,
                                        ]),
                                      ),
                                      c
                                    );
                                  })(
                                    e.shape.path,
                                    e.shape.matrix,
                                    e.x,
                                    e.y,
                                    0.1 * Math.abs(o - n),
                                    0.1 * Math.abs(l - r),
                                    (Math.PI / 10) * e.wobble,
                                  ),
                                );
                              else if ("bitmap" === e.shape.type) {
                                var s = (Math.PI / 10) * e.wobble,
                                  c = 0.1 * Math.abs(o - n),
                                  f = 0.1 * Math.abs(l - r),
                                  h = e.shape.bitmap.width * e.scalar,
                                  u = e.shape.bitmap.height * e.scalar,
                                  m = new DOMMatrix([
                                    Math.cos(s) * c,
                                    Math.sin(s) * c,
                                    -Math.sin(s) * f,
                                    Math.cos(s) * f,
                                    e.x,
                                    e.y,
                                  ]);
                                m.multiplySelf(new DOMMatrix(e.shape.matrix));
                                var p = t.createPattern(
                                  d.transform(e.shape.bitmap),
                                  "no-repeat",
                                );
                                (p.setTransform(m),
                                  (t.globalAlpha = 1 - a),
                                  (t.fillStyle = p),
                                  t.fillRect(e.x - h / 2, e.y - u / 2, h, u),
                                  (t.globalAlpha = 1));
                              } else if ("circle" === e.shape)
                                t.ellipse
                                  ? t.ellipse(
                                      e.x,
                                      e.y,
                                      Math.abs(o - n) * e.ovalScalar,
                                      Math.abs(l - r) * e.ovalScalar,
                                      (Math.PI / 10) * e.wobble,
                                      0,
                                      2 * Math.PI,
                                    )
                                  : (function (t, e, a, n, r, o, i, l, s) {
                                      (t.save(),
                                        t.translate(e, a),
                                        t.rotate(o),
                                        t.scale(n, r),
                                        t.arc(0, 0, 1, 0, l, void 0),
                                        t.restore());
                                    })(
                                      t,
                                      e.x,
                                      e.y,
                                      Math.abs(o - n) * e.ovalScalar,
                                      Math.abs(l - r) * e.ovalScalar,
                                      (Math.PI / 10) * e.wobble,
                                      0,
                                      2 * Math.PI,
                                    );
                              else if ("star" === e.shape)
                                for (
                                  var g = (Math.PI / 2) * 3,
                                    b = 4 * e.scalar,
                                    M = 8 * e.scalar,
                                    v = e.x,
                                    y = e.y,
                                    w = 5,
                                    x = Math.PI / w;
                                  w--;
                                )
                                  ((v = e.x + Math.cos(g) * M),
                                    (y = e.y + Math.sin(g) * M),
                                    t.lineTo(v, y),
                                    (g += x),
                                    (v = e.x + Math.cos(g) * b),
                                    (y = e.y + Math.sin(g) * b),
                                    t.lineTo(v, y),
                                    (g += x));
                              else
                                (t.moveTo(Math.floor(e.x), Math.floor(e.y)),
                                  t.lineTo(
                                    Math.floor(e.wobbleX),
                                    Math.floor(r),
                                  ),
                                  t.lineTo(Math.floor(o), Math.floor(l)),
                                  t.lineTo(
                                    Math.floor(n),
                                    Math.floor(e.wobbleY),
                                  ));
                              return (
                                t.closePath(),
                                t.fill(),
                                e.tick < e.totalTicks
                              );
                            })(u, t);
                          })).length
                            ? (s = m.frame(e))
                            : c());
                      })),
                        (f = c));
                    });
                  return {
                    addFettis: function (t) {
                      return ((h = h.concat(t)), p);
                    },
                    canvas: t,
                    promise: p,
                    reset: function () {
                      (s && m.cancel(s), f && f());
                    },
                  };
                })(t, B, y, a, o)),
                l.promise);
          }
          function S(a) {
            var n = u || b(a, "disableForReducedMotion", Boolean),
              r = b(a, "zIndex", Number);
            if (n && E)
              return c(function (t) {
                t();
              });
            (s && l
              ? (t = l.canvas)
              : s &&
                !t &&
                ((t = (function (t) {
                  var e = document.createElement("canvas");
                  return (
                    (e.style.position = "fixed"),
                    (e.style.top = "0px"),
                    (e.style.left = "0px"),
                    (e.style.pointerEvents = "none"),
                    (e.style.zIndex = t),
                    e
                  );
                })(r)),
                document.body.appendChild(t)),
              f && !x && y(t));
            var o = { width: t.width, height: t.height };
            function i() {
              if (g) {
                var e = {
                  getBoundingClientRect: function () {
                    if (!s) return t.getBoundingClientRect();
                  },
                };
                return (
                  y(e),
                  void g.postMessage({
                    resize: { width: e.width, height: e.height },
                  })
                );
              }
              o.width = o.height = null;
            }
            function d() {
              ((l = null),
                f && ((h = !1), e.removeEventListener("resize", i)),
                s &&
                  t &&
                  (document.body.contains(t) && document.body.removeChild(t),
                  (t = null),
                  (x = !1)));
            }
            return (
              g && !x && g.init(t),
              (x = !0),
              g && (t.__confetti_initialized = !0),
              f && !h && ((h = !0), e.addEventListener("resize", i, !1)),
              g ? g.fire(a, o, d) : P(a, o, d)
            );
          }
          return (
            (S.reset = function () {
              (g && g.reset(), l && l.reset());
            }),
            S
          );
        }
        function P() {
          return (u || (u = E(null, { useWorker: !0, resize: !0 })), u);
        }
        ((a.exports = function () {
          return P().apply(this, arguments);
        }),
          (a.exports.reset = function () {
            P().reset();
          }),
          (a.exports.create = E),
          (a.exports.shapeFromPath = function (t) {
            if (!i)
              throw new Error(
                "path confetti are not supported in this browser",
              );
            var e, a;
            "string" == typeof t ? (e = t) : ((e = t.path), (a = t.matrix));
            var n = new Path2D(e),
              r = document.createElement("canvas").getContext("2d");
            if (!a) {
              for (
                var o, l, s = 1e3, c = s, f = s, h = 0, u = 0, d = 0;
                d < s;
                d += 2
              )
                for (var m = 0; m < s; m += 2)
                  r.isPointInPath(n, d, m, "nonzero") &&
                    ((c = Math.min(c, d)),
                    (f = Math.min(f, m)),
                    (h = Math.max(h, d)),
                    (u = Math.max(u, m)));
              ((o = h - c), (l = u - f));
              var p = Math.min(10 / o, 10 / l);
              a = [
                p,
                0,
                0,
                p,
                -Math.round(o / 2 + c) * p,
                -Math.round(l / 2 + f) * p,
              ];
            }
            return { type: "path", path: e, matrix: a };
          }),
          (a.exports.shapeFromText = function (t) {
            var e,
              a = 1,
              n = "#000000",
              r =
                '"Apple Color Emoji", "Segoe UI Emoji", "Segoe UI Symbol", "Noto Color Emoji", "EmojiOne Color", "Android Emoji", "Twemoji Mozilla", "system emoji", sans-serif';
            "string" == typeof t
              ? (e = t)
              : ((e = t.text),
                (a = "scalar" in t ? t.scalar : a),
                (r = "fontFamily" in t ? t.fontFamily : r),
                (n = "color" in t ? t.color : n));
            var o = 10 * a,
              i = o + "px " + r,
              l = new OffscreenCanvas(o, o),
              s = l.getContext("2d");
            s.font = i;
            var c = s.measureText(e),
              f = Math.ceil(c.actualBoundingBoxRight + c.actualBoundingBoxLeft),
              h = Math.ceil(
                c.actualBoundingBoxAscent + c.actualBoundingBoxDescent,
              ),
              u = c.actualBoundingBoxLeft + 2,
              d = c.actualBoundingBoxAscent + 2;
            ((f += 4),
              (h += 4),
              ((s = (l = new OffscreenCanvas(f, h)).getContext("2d")).font = i),
              (s.fillStyle = n),
              s.fillText(e, u, d));
            var m = 1 / a;
            return {
              type: "bitmap",
              bitmap: l.transferToImageBitmap(),
              matrix: [m, 0, 0, m, (-f * m) / 2, (-h * m) / 2],
            };
          }));
      })(
        (function () {
          return "undefined" != typeof window
            ? window
            : "undefined" != typeof self
              ? self
              : this || {};
        })(),
        n,
        !1,
      ),
        (e.default = n.exports));
      var r = n.exports.create;
    },
  },
]);
