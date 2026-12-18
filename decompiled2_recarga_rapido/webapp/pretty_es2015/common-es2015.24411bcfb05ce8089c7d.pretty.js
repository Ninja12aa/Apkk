"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [8592],
  {
    74452: function (t, n, e) {
      e.d(n, {
        T: function () {
          return a;
        },
      });
      var i = e(68384),
        o = e(8239);
      class r extends i.WebPlugin {
        write(t) {
          var n = this;
          return (0, o.Z)(function* () {
            if ("undefined" == typeof navigator || !navigator.clipboard)
              throw n.unavailable(
                "Clipboard API not available in this browser",
              );
            if (void 0 !== t.string) yield n.writeText(t.string);
            else if (t.url) yield n.writeText(t.url);
            else {
              if (!t.image) throw new Error("Nothing to write");
              if ("undefined" == typeof ClipboardItem)
                throw n.unavailable(
                  "Writing images to the clipboard is not supported in this browser",
                );
              try {
                const n = yield (yield fetch(t.image)).blob(),
                  e = new ClipboardItem({ [n.type]: n });
                yield navigator.clipboard.write([e]);
              } catch (e) {
                throw new Error("Failed to write image");
              }
            }
          })();
        }
        read() {
          var t = this;
          return (0, o.Z)(function* () {
            if ("undefined" == typeof navigator || !navigator.clipboard)
              throw t.unavailable(
                "Clipboard API not available in this browser",
              );
            if ("undefined" == typeof ClipboardItem) return t.readText();
            try {
              const n = yield navigator.clipboard.read(),
                e = n[0].types[0],
                i = yield n[0].getType(e);
              return { value: yield t._getBlobData(i, e), type: e };
            } catch (n) {
              return t.readText();
            }
          })();
        }
        readText() {
          var t = this;
          return (0, o.Z)(function* () {
            if (
              "undefined" == typeof navigator ||
              !navigator.clipboard ||
              !navigator.clipboard.readText
            )
              throw t.unavailable(
                "Reading from clipboard not supported in this browser",
              );
            return {
              value: yield navigator.clipboard.readText(),
              type: "text/plain",
            };
          })();
        }
        writeText(t) {
          var n = this;
          return (0, o.Z)(function* () {
            if (
              "undefined" == typeof navigator ||
              !navigator.clipboard ||
              !navigator.clipboard.writeText
            )
              throw n.unavailable(
                "Writting to clipboard not supported in this browser",
              );
            yield navigator.clipboard.writeText(t);
          })();
        }
        _getBlobData(t, n) {
          return new Promise((e, i) => {
            const o = new FileReader();
            (n.includes("image") ? o.readAsDataURL(t) : o.readAsText(t),
              (o.onloadend = () => {
                e(o.result);
              }),
              (o.onerror = (t) => {
                i(t);
              }));
          });
        }
      }
      const a = (0, i.registerPlugin)("Clipboard", { web: () => new r() });
    },
    68225: function (t, n, e) {
      e.d(n, {
        c: function () {
          return a;
        },
      });
      var i = e(23150),
        o = e(52954),
        r = e(39461);
      const a = (t, n) => {
        let e, a;
        const c = (t, i, o) => {
            if ("undefined" == typeof document) return;
            const r = document.elementFromPoint(t, i);
            r && n(r) ? r !== e && (l(), s(r, o)) : l();
          },
          s = (t, n) => {
            ((e = t), a || (a = e));
            const o = e;
            ((0, i.c)(() => o.classList.add("ion-activated")), n());
          },
          l = (t = !1) => {
            if (!e) return;
            const n = e;
            ((0, i.c)(() => n.classList.remove("ion-activated")),
              t && a !== e && e.click(),
              (e = void 0));
          };
        return (0, r.createGesture)({
          el: t,
          gestureName: "buttonActiveDrag",
          threshold: 0,
          onStart: (t) => c(t.currentX, t.currentY, o.a),
          onMove: (t) => c(t.currentX, t.currentY, o.b),
          onEnd: () => {
            (l(!0), (0, o.h)(), (a = void 0));
          },
        });
      };
    },
    27069: function (t, n, e) {
      e.d(n, {
        a: function () {
          return r;
        },
        d: function () {
          return a;
        },
      });
      var i = e(8239),
        o = e(71567);
      const r = (function () {
          var t = (0, i.Z)(function* (t, n, e, i, r) {
            if (t) return t.attachViewToDom(n, e, r, i);
            if ("string" != typeof e && !(e instanceof HTMLElement))
              throw new Error("framework delegate is missing");
            const a =
              "string" == typeof e
                ? n.ownerDocument && n.ownerDocument.createElement(e)
                : e;
            return (
              i && i.forEach((t) => a.classList.add(t)),
              r && Object.assign(a, r),
              n.appendChild(a),
              yield new Promise((t) => (0, o.c)(a, t)),
              a
            );
          });
          return function (n, e, i, o, r) {
            return t.apply(this, arguments);
          };
        })(),
        a = (t, n) => {
          if (n) {
            if (t) return t.removeViewFromDom(n.parentElement, n);
            n.remove();
          }
          return Promise.resolve();
        };
    },
    52954: function (t, n, e) {
      e.d(n, {
        a: function () {
          return r;
        },
        b: function () {
          return a;
        },
        c: function () {
          return o;
        },
        d: function () {
          return s;
        },
        h: function () {
          return c;
        },
      });
      const i = {
          getEngine() {
            const t = window;
            return (
              t.TapticEngine ||
              (t.Capacitor &&
                t.Capacitor.isPluginAvailable("Haptics") &&
                t.Capacitor.Plugins.Haptics)
            );
          },
          available() {
            return !!this.getEngine();
          },
          isCordova: () => !!window.TapticEngine,
          isCapacitor: () => !!window.Capacitor,
          impact(t) {
            const n = this.getEngine();
            if (!n) return;
            const e = this.isCapacitor() ? t.style.toUpperCase() : t.style;
            n.impact({ style: e });
          },
          notification(t) {
            const n = this.getEngine();
            if (!n) return;
            const e = this.isCapacitor() ? t.style.toUpperCase() : t.style;
            n.notification({ style: e });
          },
          selection() {
            this.impact({ style: "light" });
          },
          selectionStart() {
            const t = this.getEngine();
            !t ||
              (this.isCapacitor()
                ? t.selectionStart()
                : t.gestureSelectionStart());
          },
          selectionChanged() {
            const t = this.getEngine();
            !t ||
              (this.isCapacitor()
                ? t.selectionChanged()
                : t.gestureSelectionChanged());
          },
          selectionEnd() {
            const t = this.getEngine();
            !t ||
              (this.isCapacitor() ? t.selectionEnd() : t.gestureSelectionEnd());
          },
        },
        o = () => {
          i.selection();
        },
        r = () => {
          i.selectionStart();
        },
        a = () => {
          i.selectionChanged();
        },
        c = () => {
          i.selectionEnd();
        },
        s = (t) => {
          i.impact(t);
        };
    },
    66575: function (t, n, e) {
      e.d(n, {
        s: function () {
          return i;
        },
      });
      const i = (t) => {
          try {
            if (
              t instanceof
              class {
                constructor(t) {
                  this.value = t;
                }
              }
            )
              return t.value;
            if (!a() || "string" != typeof t || "" === t) return t;
            const n = document.createDocumentFragment(),
              e = document.createElement("div");
            (n.appendChild(e),
              (e.innerHTML = t),
              s.forEach((t) => {
                const e = n.querySelectorAll(t);
                for (let i = e.length - 1; i >= 0; i--) {
                  const t = e[i];
                  t.parentNode ? t.parentNode.removeChild(t) : n.removeChild(t);
                  const a = r(t);
                  for (let n = 0; n < a.length; n++) o(a[n]);
                }
              }));
            const i = r(n);
            for (let t = 0; t < i.length; t++) o(i[t]);
            const c = document.createElement("div");
            c.appendChild(n);
            const l = c.querySelector("div");
            return null !== l ? l.innerHTML : c.innerHTML;
          } catch (n) {
            return (console.error(n), "");
          }
        },
        o = (t) => {
          if (t.nodeType && 1 !== t.nodeType) return;
          for (let e = t.attributes.length - 1; e >= 0; e--) {
            const n = t.attributes.item(e),
              i = n.name;
            if (!c.includes(i.toLowerCase())) {
              t.removeAttribute(i);
              continue;
            }
            const o = n.value;
            null != o &&
              o.toLowerCase().includes("javascript:") &&
              t.removeAttribute(i);
          }
          const n = r(t);
          for (let e = 0; e < n.length; e++) o(n[e]);
        },
        r = (t) => (null != t.children ? t.children : t.childNodes),
        a = () => {
          const t = window,
            n = t && t.Ionic && t.Ionic.config;
          return (
            !n ||
            (n.get
              ? n.get("sanitizerEnabled", !0)
              : !0 === n.sanitizerEnabled || void 0 === n.sanitizerEnabled)
          );
        },
        c = ["class", "id", "href", "src", "name", "slot"],
        s = ["script", "style", "iframe", "meta", "link", "object", "embed"];
    },
    60408: function (t, n, e) {
      e.d(n, {
        S: function () {
          return i;
        },
      });
      const i = {
        bubbles: {
          dur: 1e3,
          circles: 9,
          fn: (t, n, e) => {
            const i = (t * n) / e - t + "ms",
              o = (2 * Math.PI * n) / e;
            return {
              r: 5,
              style: {
                top: 9 * Math.sin(o) + "px",
                left: 9 * Math.cos(o) + "px",
                "animation-delay": i,
              },
            };
          },
        },
        circles: {
          dur: 1e3,
          circles: 8,
          fn: (t, n, e) => {
            const i = n / e,
              o = t * i - t + "ms",
              r = 2 * Math.PI * i;
            return {
              r: 5,
              style: {
                top: 9 * Math.sin(r) + "px",
                left: 9 * Math.cos(r) + "px",
                "animation-delay": o,
              },
            };
          },
        },
        circular: {
          dur: 1400,
          elmDuration: !0,
          circles: 1,
          fn: () => ({
            r: 20,
            cx: 48,
            cy: 48,
            fill: "none",
            viewBox: "24 24 48 48",
            transform: "translate(0,0)",
            style: {},
          }),
        },
        crescent: { dur: 750, circles: 1, fn: () => ({ r: 26, style: {} }) },
        dots: {
          dur: 750,
          circles: 3,
          fn: (t, n) => ({
            r: 6,
            style: {
              left: 9 - 9 * n + "px",
              "animation-delay": -110 * n + "ms",
            },
          }),
        },
        lines: {
          dur: 1e3,
          lines: 12,
          fn: (t, n, e) => ({
            y1: 17,
            y2: 29,
            style: {
              transform: `rotate(${30 * n + (n < 6 ? 180 : -180)}deg)`,
              "animation-delay": (t * n) / e - t + "ms",
            },
          }),
        },
        "lines-small": {
          dur: 1e3,
          lines: 12,
          fn: (t, n, e) => ({
            y1: 12,
            y2: 20,
            style: {
              transform: `rotate(${30 * n + (n < 6 ? 180 : -180)}deg)`,
              "animation-delay": (t * n) / e - t + "ms",
            },
          }),
        },
      };
    },
    61269: function (t, n, e) {
      e.d(n, {
        c: function () {
          return r;
        },
        g: function () {
          return a;
        },
        h: function () {
          return o;
        },
        o: function () {
          return s;
        },
      });
      var i = e(8239);
      const o = (t, n) => null !== n.closest(t),
        r = (t, n) =>
          "string" == typeof t && t.length > 0
            ? Object.assign({ "ion-color": !0, [`ion-color-${t}`]: !0 }, n)
            : n,
        a = (t) => {
          const n = {};
          return (
            ((t) =>
              void 0 !== t
                ? (Array.isArray(t) ? t : t.split(" "))
                    .filter((t) => null != t)
                    .map((t) => t.trim())
                    .filter((t) => "" !== t)
                : [])(t).forEach((t) => (n[t] = !0)),
            n
          );
        },
        c = /^[a-z][a-z0-9+\-.]*:/,
        s = (function () {
          var t = (0, i.Z)(function* (t, n, e, i) {
            if (null != t && "#" !== t[0] && !c.test(t)) {
              const o = document.querySelector("ion-router");
              if (o) return (null != n && n.preventDefault(), o.push(t, e, i));
            }
            return !1;
          });
          return function (n, e, i, o) {
            return t.apply(this, arguments);
          };
        })();
    },
    60682: function (t, n, e) {
      e.d(n, {
        K: function () {
          return a;
        },
      });
      var i = e(88720),
        o = e(94490),
        r = e(5469);
      let a = (() => {
        class t {
          constructor(t, n) {
            ((this.navCtrl = t), (this.cdr = n), (this.active = "shop"));
          }
          go(t) {
            switch (t) {
              case "shop":
                this.navCtrl.navigateRoot("/esim-search");
                break;
              case "esims":
                this.navCtrl.navigateRoot("/esim-history");
                break;
              case "help":
                this.navCtrl.navigateRoot("/esim-help");
            }
          }
        }
        return (
          (t.ɵfac = function (n) {
            return new (n || t)(i.Y36(o.SH), i.Y36(i.sBO));
          }),
          (t.ɵcmp = i.Xpm({
            type: t,
            selectors: [["app-esim-tabs"]],
            inputs: { active: "active" },
            decls: 17,
            vars: 15,
            consts: [
              [1, "tabbar"],
              [1, "tab-btn", 3, "click"],
              ["name", "bag-handle-outline"],
              ["src", "assets/imgs/circle_icon_esim.svg"],
              ["name", "help-circle-outline"],
            ],
            template: function (t, n) {
              (1 & t &&
                (i.TgZ(0, "ion-toolbar"),
                i.TgZ(1, "div", 0),
                i.TgZ(2, "button", 1),
                i.NdJ("click", function () {
                  return n.go("shop");
                }),
                i._UZ(3, "ion-icon", 2),
                i.TgZ(4, "span"),
                i._uU(5),
                i.ALo(6, "translate"),
                i.qZA(),
                i.qZA(),
                i.TgZ(7, "button", 1),
                i.NdJ("click", function () {
                  return n.go("esims");
                }),
                i._UZ(8, "ion-icon", 3),
                i.TgZ(9, "span"),
                i._uU(10),
                i.ALo(11, "translate"),
                i.qZA(),
                i.qZA(),
                i.TgZ(12, "button", 1),
                i.NdJ("click", function () {
                  return n.go("help");
                }),
                i._UZ(13, "ion-icon", 4),
                i.TgZ(14, "span"),
                i._uU(15),
                i.ALo(16, "translate"),
                i.qZA(),
                i.qZA(),
                i.qZA(),
                i.qZA()),
                2 & t &&
                  (i.xp6(2),
                  i.ekj("active", "shop" === n.active),
                  i.xp6(3),
                  i.Oqu(i.lcZ(6, 9, "esim_tabs.shop")),
                  i.xp6(2),
                  i.ekj("active", "esims" === n.active),
                  i.xp6(3),
                  i.Oqu(i.lcZ(11, 11, "esim_tabs.my_esims")),
                  i.xp6(2),
                  i.ekj("active", "help" === n.active),
                  i.xp6(3),
                  i.Oqu(i.lcZ(16, 13, "esim_tabs.help"))));
            },
            directives: [o.sr, o.gu],
            pipes: [r.X$],
            styles: [
              "[_nghost-%COMP%]{display:block;width:100%}.tabbar[_ngcontent-%COMP%]{display:flex;grid-gap:6px;gap:6px;border-radius:16px;margin:6px 12px 0;padding:8px}.tab-btn[_ngcontent-%COMP%]{flex:1 1 0;display:flex;flex-direction:column;align-items:center;grid-gap:4px;gap:4px;border:0;background:transparent;padding:10px 6px;border-radius:12px;color:var(--ion-color-medium);font-weight:600}.tab-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px}.tab-btn[_ngcontent-%COMP%]   span[_ngcontent-%COMP%]{font-size:12px;line-height:1}.tab-btn.active[_ngcontent-%COMP%]{background:#fff;color:var(--ion-color-primary);box-shadow:0 4px 12px #5856d62e;box-shadow:0 4px 12px rgba(var(--ion-color-primary-rgb, 88, 86, 214),.18)}",
            ],
            changeDetection: 0,
          })),
          t
        );
      })();
    },
    95145: function (t, n, e) {
      e.d(n, {
        S: function () {
          return c;
        },
      });
      var i = e(38583),
        o = e(94490),
        r = e(5469),
        a = e(88720);
      let c = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = a.oAB({ type: t })),
          (t.ɵinj = a.cJS({ imports: [[i.ez, o.Pc, r.aw]] })),
          t
        );
      })();
    },
    72660: function (t, n, e) {
      e.d(n, {
        k: function () {
          return a;
        },
      });
      var i = e(88720),
        o = e(94490),
        r = e(5469);
      let a = (() => {
        class t {
          constructor(t) {
            ((this.navCtrl = t), (this.active = "explore"));
          }
          go(t) {
            switch (t) {
              case "explore":
                this.navCtrl.navigateRoot("/experiences-home");
                break;
              case "bookings":
                this.navCtrl.navigateRoot("/experiences-bookings");
            }
          }
        }
        return (
          (t.ɵfac = function (n) {
            return new (n || t)(i.Y36(o.SH));
          }),
          (t.ɵcmp = i.Xpm({
            type: t,
            selectors: [["app-experiences-tabs"]],
            inputs: { active: "active" },
            decls: 12,
            vars: 10,
            consts: [
              [1, "tabbar"],
              [1, "tab-btn", 3, "click"],
              ["name", "compass-outline"],
              ["name", "ticket-outline"],
            ],
            template: function (t, n) {
              (1 & t &&
                (i.TgZ(0, "ion-toolbar"),
                i.TgZ(1, "div", 0),
                i.TgZ(2, "button", 1),
                i.NdJ("click", function () {
                  return n.go("explore");
                }),
                i._UZ(3, "ion-icon", 2),
                i.TgZ(4, "span"),
                i._uU(5),
                i.ALo(6, "translate"),
                i.qZA(),
                i.qZA(),
                i.TgZ(7, "button", 1),
                i.NdJ("click", function () {
                  return n.go("bookings");
                }),
                i._UZ(8, "ion-icon", 3),
                i.TgZ(9, "span"),
                i._uU(10),
                i.ALo(11, "translate"),
                i.qZA(),
                i.qZA(),
                i.qZA(),
                i.qZA()),
                2 & t &&
                  (i.xp6(2),
                  i.ekj("active", "explore" === n.active),
                  i.xp6(3),
                  i.Oqu(i.lcZ(6, 6, "experiences_tabs.explore")),
                  i.xp6(2),
                  i.ekj("active", "bookings" === n.active),
                  i.xp6(3),
                  i.Oqu(i.lcZ(11, 8, "experiences_tabs.bookings"))));
            },
            directives: [o.sr, o.gu],
            pipes: [r.X$],
            styles: [
              "[_nghost-%COMP%]{display:block;width:100%}.tabbar[_ngcontent-%COMP%]{display:flex;grid-gap:6px;gap:6px;border-radius:16px;margin:6px 12px 0;padding:8px}.tab-btn[_ngcontent-%COMP%]{flex:1 1 0;display:flex;flex-direction:column;align-items:center;grid-gap:4px;gap:4px;border:0;background:transparent;padding:10px 6px;border-radius:12px;color:var(--ion-color-medium);font-weight:600}.tab-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px}.tab-btn[_ngcontent-%COMP%]   span[_ngcontent-%COMP%]{font-size:12px;line-height:1}.tab-btn.active[_ngcontent-%COMP%]{background:#ffffff;color:var(--ion-color-primary);box-shadow:0 4px 12px #6466e92e;box-shadow:0 4px 12px rgba(var(--ion-color-primary-rgb, 100, 102, 233),.18)}",
            ],
            changeDetection: 0,
          })),
          t
        );
      })();
    },
    54364: function (t, n, e) {
      e.d(n, {
        V: function () {
          return c;
        },
      });
      var i = e(38583),
        o = e(94490),
        r = e(5469),
        a = e(88720);
      let c = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = a.oAB({ type: t })),
          (t.ɵinj = a.cJS({ imports: [[i.ez, o.Pc, r.aw]] })),
          t
        );
      })();
    },
    49318: function (t, n, e) {
      e.d(n, {
        w: function () {
          return a;
        },
      });
      var i = e(88720),
        o = e(94490),
        r = e(5469);
      let a = (() => {
        class t {
          constructor(t) {
            ((this.navCtrl = t), (this.active = "shop"));
          }
          go(t) {
            switch (t) {
              case "shop":
                this.navCtrl.navigateRoot("/gift-card");
                break;
              case "egifts":
                this.navCtrl.navigateRoot("/gift-card-history");
                break;
              case "help":
                this.navCtrl.navigateRoot("/gift-card-help");
            }
          }
        }
        return (
          (t.ɵfac = function (n) {
            return new (n || t)(i.Y36(o.SH));
          }),
          (t.ɵcmp = i.Xpm({
            type: t,
            selectors: [["app-gift-card-tabs"]],
            inputs: { active: "active" },
            decls: 17,
            vars: 15,
            consts: [
              [1, "tabbar"],
              [1, "tab-btn", 3, "click"],
              ["name", "bag-handle-outline"],
              ["src", "assets/imgs/circle_icon_gift_card.svg"],
              ["name", "help-circle-outline"],
            ],
            template: function (t, n) {
              (1 & t &&
                (i.TgZ(0, "ion-toolbar"),
                i.TgZ(1, "div", 0),
                i.TgZ(2, "button", 1),
                i.NdJ("click", function () {
                  return n.go("shop");
                }),
                i._UZ(3, "ion-icon", 2),
                i.TgZ(4, "span"),
                i._uU(5),
                i.ALo(6, "translate"),
                i.qZA(),
                i.qZA(),
                i.TgZ(7, "button", 1),
                i.NdJ("click", function () {
                  return n.go("egifts");
                }),
                i._UZ(8, "ion-icon", 3),
                i.TgZ(9, "span"),
                i._uU(10),
                i.ALo(11, "translate"),
                i.qZA(),
                i.qZA(),
                i.TgZ(12, "button", 1),
                i.NdJ("click", function () {
                  return n.go("help");
                }),
                i._UZ(13, "ion-icon", 4),
                i.TgZ(14, "span"),
                i._uU(15),
                i.ALo(16, "translate"),
                i.qZA(),
                i.qZA(),
                i.qZA(),
                i.qZA()),
                2 & t &&
                  (i.xp6(2),
                  i.ekj("active", "shop" === n.active),
                  i.xp6(3),
                  i.Oqu(i.lcZ(6, 9, "gift_card_tabs.shop")),
                  i.xp6(2),
                  i.ekj("active", "egifts" === n.active),
                  i.xp6(3),
                  i.Oqu(i.lcZ(11, 11, "gift_card_tabs.my_egifts")),
                  i.xp6(2),
                  i.ekj("active", "help" === n.active),
                  i.xp6(3),
                  i.Oqu(i.lcZ(16, 13, "gift_card_tabs.help"))));
            },
            directives: [o.sr, o.gu],
            pipes: [r.X$],
            styles: [
              "[_nghost-%COMP%]{display:block;width:100%}ion-toolbar[_ngcontent-%COMP%]{--background: #FAFAFC;--border-color: transparent;--border-width: 0;--padding-top: 0;--padding-bottom: 0}.tabbar[_ngcontent-%COMP%]{display:flex;grid-gap:6px;gap:6px;background:#FAFAFC;border-radius:0;margin:0;padding:8px 12px}.tab-btn[_ngcontent-%COMP%]{flex:1 1 0;display:flex;flex-direction:column;align-items:center;grid-gap:4px;gap:4px;border:0;background:transparent;padding:10px 6px;border-radius:12px;color:var(--ion-color-darkgray-alt);font-weight:600;transition:color .15s ease,background .15s ease}.tab-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px}.tab-btn[_ngcontent-%COMP%]   span[_ngcontent-%COMP%]{font-size:12px;line-height:1}.tab-btn.active[_ngcontent-%COMP%]{background:#ffffff;color:var(--ion-color-primary);box-shadow:0 4px 12px rgba(var(--ion-color-primary-rgb),.2)}",
            ],
            changeDetection: 0,
          })),
          t
        );
      })();
    },
    34081: function (t, n, e) {
      e.d(n, {
        k: function () {
          return f;
        },
      });
      var i = e(88720),
        o = e(94490),
        r = e(38583),
        a = e(5469);
      function c(t, n) {
        if (
          (1 & t && (i.TgZ(0, "div", 13), i._UZ(1, "ion-img", 14), i.qZA()),
          2 & t)
        ) {
          const t = i.oxw(2);
          (i.xp6(1), i.Q6J("src", t.brandLogo));
        }
      }
      function s(t, n) {
        if ((1 & t && (i.TgZ(0, "h2", 15), i._uU(1), i.qZA()), 2 & t)) {
          const t = i.oxw(2);
          (i.xp6(1), i.Oqu(t.brandName));
        }
      }
      function l(t, n) {
        if (
          (1 & t &&
            (i.TgZ(0, "div", 10),
            i.YNc(1, c, 2, 1, "div", 11),
            i.YNc(2, s, 2, 1, "h2", 12),
            i.qZA()),
          2 & t)
        ) {
          const t = i.oxw();
          (i.xp6(1),
            i.Q6J("ngIf", t.brandLogo),
            i.xp6(1),
            i.Q6J("ngIf", t.brandName));
        }
      }
      function d(t, n) {
        if (1 & t) {
          const t = i.EpF();
          (i.TgZ(0, "div", 16),
            i.TgZ(1, "button", 17),
            i.NdJ("click", function () {
              return (i.CHM(t), i.oxw().setTab("how"));
            }),
            i._uU(2),
            i.ALo(3, "translate"),
            i.qZA(),
            i.TgZ(4, "button", 17),
            i.NdJ("click", function () {
              return (i.CHM(t), i.oxw().setTab("terms"));
            }),
            i._uU(5),
            i.ALo(6, "translate"),
            i.qZA(),
            i.qZA());
        }
        if (2 & t) {
          const t = i.oxw();
          (i.xp6(1),
            i.ekj("active", "how" === t.activeTab),
            i.xp6(1),
            i.hij(" ", i.lcZ(3, 6, "gift_card_item_page.how_it_works"), " "),
            i.xp6(2),
            i.ekj("active", "terms" === t.activeTab),
            i.xp6(1),
            i.hij(" ", i.lcZ(6, 8, "gift_card_info_modal.terms_title"), " "));
        }
      }
      function g(t, n) {
        if ((1 & t && i._UZ(0, "div", 19), 2 & t)) {
          const t = i.oxw(2);
          i.Q6J("innerHTML", t.description, i.oJD);
        }
      }
      function p(t, n) {
        if ((1 & t && i._UZ(0, "div", 19), 2 & t)) {
          const t = i.oxw(2);
          i.Q6J("innerHTML", t.instructions, i.oJD);
        }
      }
      function u(t, n) {
        if (
          (1 & t &&
            (i.ynx(0),
            i.YNc(1, g, 1, 1, "div", 18),
            i.YNc(2, p, 1, 1, "div", 18),
            i.BQk()),
          2 & t)
        ) {
          const t = i.oxw();
          (i.xp6(1),
            i.Q6J("ngIf", t.description),
            i.xp6(1),
            i.Q6J("ngIf", t.instructions));
        }
      }
      function h(t, n) {
        if ((1 & t && (i.ynx(0), i._UZ(1, "div", 19), i.BQk()), 2 & t)) {
          const t = i.oxw();
          (i.xp6(1), i.Q6J("innerHTML", t.terms, i.oJD));
        }
      }
      let f = (() => {
        class t {
          constructor(t) {
            ((this.modalCtrl = t),
              (this.title = ""),
              (this.brandName = ""),
              (this.brandLogo = ""),
              (this.description = ""),
              (this.instructions = ""),
              (this.terms = ""),
              (this.activeTab = "how"));
          }
          ngOnInit() {
            !this.hasHowContent &&
              this.hasTermsContent &&
              (this.activeTab = "terms");
          }
          get hasHowContent() {
            return !(!this.description && !this.instructions);
          }
          get hasTermsContent() {
            return !!this.terms;
          }
          setTab(t) {
            this.activeTab = t;
          }
          dismiss() {
            this.modalCtrl.dismiss();
          }
        }
        return (
          (t.ɵfac = function (n) {
            return new (n || t)(i.Y36(o.IN));
          }),
          (t.ɵcmp = i.Xpm({
            type: t,
            selectors: [["app-gift-card-info-modal"]],
            inputs: {
              title: "title",
              brandName: "brandName",
              brandLogo: "brandLogo",
              description: "description",
              instructions: "instructions",
              terms: "terms",
            },
            decls: 11,
            vars: 4,
            consts: [
              ["fullscreen", ""],
              [1, "gci-sheet", "modal-sheet-medium"],
              ["aria-hidden", "true", 1, "sheet-handle"],
              ["aria-label", "Close", 1, "gci-close", 3, "click"],
              ["name", "close-outline"],
              ["class", "gci-header", 4, "ngIf"],
              ["class", "gci-tabs", 4, "ngIf"],
              [1, "gci-scroll", "scroll-content"],
              [1, "gci-body"],
              [4, "ngIf"],
              [1, "gci-header"],
              ["class", "gci-brand-logo", 4, "ngIf"],
              ["class", "gci-title", 4, "ngIf"],
              [1, "gci-brand-logo"],
              [3, "src"],
              [1, "gci-title"],
              [1, "gci-tabs"],
              ["type", "button", 1, "gci-tab", 3, "click"],
              ["class", "gci-section-text", 3, "innerHTML", 4, "ngIf"],
              [1, "gci-section-text", 3, "innerHTML"],
            ],
            template: function (t, n) {
              (1 & t &&
                (i.TgZ(0, "ion-content", 0),
                i.TgZ(1, "div", 1),
                i._UZ(2, "div", 2),
                i.TgZ(3, "button", 3),
                i.NdJ("click", function () {
                  return n.dismiss();
                }),
                i._UZ(4, "ion-icon", 4),
                i.qZA(),
                i.YNc(5, l, 3, 2, "div", 5),
                i.YNc(6, d, 7, 10, "div", 6),
                i.TgZ(7, "div", 7),
                i.TgZ(8, "div", 8),
                i.YNc(9, u, 3, 2, "ng-container", 9),
                i.YNc(10, h, 2, 1, "ng-container", 9),
                i.qZA(),
                i.qZA(),
                i.qZA(),
                i.qZA()),
                2 & t &&
                  (i.xp6(5),
                  i.Q6J("ngIf", n.brandName || n.brandLogo),
                  i.xp6(1),
                  i.Q6J("ngIf", n.hasHowContent && n.hasTermsContent),
                  i.xp6(3),
                  i.Q6J("ngIf", "how" === n.activeTab && n.hasHowContent),
                  i.xp6(1),
                  i.Q6J("ngIf", "terms" === n.activeTab && n.hasTermsContent)));
            },
            directives: [o.W2, o.gu, r.O5, o.Xz],
            pipes: [a.X$],
            styles: [
              '@charset "UTF-8";.modal-sheet-small[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-small);height:var(--modal-height-small)}.modal-sheet-small[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .gci-scroll[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-small[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-medium[_ngcontent-%COMP%], .gci-sheet[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-medium);height:var(--modal-height-medium)}.modal-sheet-medium[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .gci-sheet[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .gci-sheet[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .gci-sheet[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .gci-scroll[_ngcontent-%COMP%], .gci-sheet[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%], .gci-sheet[_ngcontent-%COMP%]   .gci-scroll[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-medium[_ngcontent-%COMP%], .gci-sheet[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-large[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-large);height:var(--modal-height-large)}.modal-sheet-large[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .gci-scroll[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-large[_ngcontent-%COMP%]{padding:10px 18px 0}}.sheet-handle[_ngcontent-%COMP%]{width:44px;height:5px;border-radius:9999px;background:#e3e6ef;margin:4px auto 12px;flex-shrink:0;z-index:3}.acf-close[_ngcontent-%COMP%]{position:absolute;right:12px;top:12px;width:30px;height:30px;border-radius:999px;border:0;background:#f3f4f8;box-shadow:0 2px 6px #0f1f440f;display:grid;place-items:center;z-index:4}.acf-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#5e6d8d}.acf-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:2px 2px 0;flex-shrink:0;margin-bottom:.8em}.acf-header[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#6a6cec;background:#f5f6ff;border-radius:10px;padding:6px}.acf-header[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{margin:0;font-size:16px;font-weight:700;color:#1d1f28}.custom-toolbar-searchbar[_ngcontent-%COMP%]{padding-left:0!important;padding-right:0!important}ion-content[_ngcontent-%COMP%]{--background: transparent;position:relative}.gci-sheet[_ngcontent-%COMP%]{display:flex;flex-direction:column}.gci-close[_ngcontent-%COMP%]{position:absolute;top:12px;right:12px;width:32px;height:32px;border-radius:999px;border:0;background:#f3f4f8;color:#5e6d8d;cursor:pointer;display:flex;align-items:center;justify-content:center;z-index:10;box-shadow:0 2px 6px #0f1f440f}.gci-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px}.gci-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:14px;gap:14px;padding:.5em 0 1em;border-bottom:1px solid #E9ECF4;margin-bottom:16px}.gci-brand-logo[_ngcontent-%COMP%]{flex:0 0 48px;width:48px;height:48px;border-radius:12px;border:1px solid #E9ECF4;display:flex;align-items:center;justify-content:center;overflow:hidden;padding:6px;box-sizing:border-box}.gci-brand-logo[_ngcontent-%COMP%]   ion-img[_ngcontent-%COMP%]{width:100%;height:100%;-o-object-fit:contain;object-fit:contain}.gci-title[_ngcontent-%COMP%]{flex:1;font-size:20px;font-weight:800;color:#1d1f28;margin:0;letter-spacing:-.2px;min-width:0}.gci-tabs[_ngcontent-%COMP%]{display:flex;grid-gap:20px;gap:20px;margin:0 0 4px;border-bottom:1px solid #E3E6EF}.gci-tab[_ngcontent-%COMP%]{position:relative;padding:6px 0 12px;background:transparent;border:0;font-size:14px;font-weight:600;color:#9aa2bc;cursor:pointer;-webkit-tap-highlight-color:transparent;transition:color .15s ease}.gci-tab.active[_ngcontent-%COMP%]{color:var(--ion-color-primary)}.gci-tab.active[_ngcontent-%COMP%]:after{content:"";position:absolute;left:0;right:0;bottom:-1px;height:3px;border-radius:999px;background:var(--ion-color-primary)}.gci-scroll[_ngcontent-%COMP%]{flex:1;overflow-y:auto}.gci-body[_ngcontent-%COMP%]{margin-top:15px;padding:0 2px 40px;display:flex;flex-direction:column;grid-gap:16px;gap:16px}.gci-section-title[_ngcontent-%COMP%]{font-size:13px;font-weight:800;color:var(--ion-color-dark);text-transform:uppercase;letter-spacing:.4px;margin:4px 0 0}.gci-section-text[_ngcontent-%COMP%]{font-size:14px;color:var(--ion-color-darkgray-alt);line-height:1.55;margin:0;word-wrap:break-word}.gci-section-text[_ngcontent-%COMP%]     p{margin:0 0 8px}.gci-section-text[_ngcontent-%COMP%]     ol, .gci-section-text[_ngcontent-%COMP%]     ul{padding-left:22px;margin:0}.gci-section-text[_ngcontent-%COMP%]     li{margin-bottom:6px}.gci-section-text[_ngcontent-%COMP%]     strong{color:#1d1f28;font-weight:700}.gci-section-text[_ngcontent-%COMP%]     a{color:var(--ion-color-primary);font-weight:600}',
            ],
          })),
          t
        );
      })();
    },
    52165: function (t, n, e) {
      e.d(n, {
        J: function () {
          return a;
        },
      });
      var i = e(97582),
        o = e(50970),
        r = e(88720);
      let a = (() => {
        class t {
          constructor(t) {
            ((this.zone = t),
              (this.scriptLoaded = !1),
              (this.scriptLoading = !1),
              (this.widgetId = null),
              (this.rendering = !1));
          }
          isDevHost() {
            if ("undefined" == typeof location || "http:" !== location.protocol)
              return !1;
            const t = (location.hostname || "").toLowerCase();
            return "localhost" === t || "127.0.0.1" === t || "::1" === t;
          }
          getSitekey() {
            return this.isDevHost()
              ? t.DEV_TEST_SITEKEY
              : o.y.turnstile.site_key;
          }
          getSize() {
            return this.isDevHost() ? "normal" : "invisible";
          }
          loadScript() {
            return this.scriptLoaded
              ? Promise.resolve()
              : this.scriptLoading
                ? new Promise((t) => {
                    const n = setInterval(() => {
                      this.scriptLoaded && (clearInterval(n), t());
                    }, 100);
                  })
                : ((this.scriptLoading = !0),
                  new Promise((t, n) => {
                    const e = document.createElement("script");
                    ((e.src =
                      "https://challenges.cloudflare.com/turnstile/v0/api.js?render=explicit"),
                      (e.async = !0),
                      (e.defer = !0),
                      (e.onload = () => {
                        ((this.scriptLoaded = !0),
                          (this.scriptLoading = !1),
                          t());
                      }),
                      (e.onerror = () => {
                        ((this.scriptLoading = !1),
                          n(new Error("Failed to load Turnstile script")));
                      }),
                      document.head.appendChild(e));
                  }));
          }
          render(t, n) {
            return (0, i.mG)(this, void 0, void 0, function* () {
              if (!this.rendering)
                return (
                  (this.rendering = !0),
                  this.zone.runOutsideAngular(() =>
                    (0, i.mG)(this, void 0, void 0, function* () {
                      try {
                        for (
                          yield this.loadScript(), this.remove();
                          t.firstChild;
                        )
                          t.removeChild(t.firstChild);
                        this.widgetId = turnstile.render(t, {
                          sitekey: this.getSitekey(),
                          callback: (t) => {
                            this.zone.run(() => n(t));
                          },
                          "expired-callback": () => {
                            this.zone.run(() => n(null));
                          },
                          "error-callback": (t) => {
                            (console.warn("[Turnstile] error-callback:", t),
                              this.zone.run(() => n(null)),
                              "string" == typeof t &&
                                t.startsWith("6") &&
                                setTimeout(() => {
                                  try {
                                    this.reset();
                                  } catch (t) {}
                                }, 800));
                          },
                          theme: "light",
                          size: this.getSize(),
                        });
                      } finally {
                        this.rendering = !1;
                      }
                    }),
                  )
                );
            });
          }
          reset() {
            null != this.widgetId &&
              "undefined" != typeof turnstile &&
              turnstile.reset(this.widgetId);
          }
          remove() {
            if (null != this.widgetId && "undefined" != typeof turnstile) {
              try {
                turnstile.remove(this.widgetId);
              } catch (t) {}
              this.widgetId = null;
            }
          }
        }
        return (
          (t.DEV_TEST_SITEKEY = "1x00000000000000000000AA"),
          (t.ɵfac = function (n) {
            return new (n || t)(r.LFG(r.R0b));
          }),
          (t.ɵprov = r.Yz7({ token: t, factory: t.ɵfac, providedIn: "root" })),
          t
        );
      })();
    },
  },
]);
