"use strict";
var Es = Object.defineProperty,
  As = Object.defineProperties,
  xs = Object.getOwnPropertyDescriptors,
  fn = Object.getOwnPropertySymbols,
  Ss = Object.prototype.hasOwnProperty,
  Cs = Object.prototype.propertyIsEnumerable,
  hn = (e, t, n) =>
    t in e
      ? Es(e, t, { enumerable: !0, configurable: !0, writable: !0, value: n })
      : (e[t] = n),
  pn = (e, t) => {
    for (var n in t || (t = {})) Ss.call(t, n) && hn(e, n, t[n]);
    if (fn) for (var n of fn(t)) Cs.call(t, n) && hn(e, n, t[n]);
    return e;
  },
  mn = (e, t) => As(e, xs(t));
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [7194],
  {
    37194: function (e, t, n) {
      (n.r(t),
        n.d(t, {
          FirebaseAnalyticsWeb: function () {
            return Cn;
          },
        }));
      var r = n(8239),
        i = n(68384);
      const a = function (e) {
          const t = [];
          let n = 0;
          for (let r = 0; r < e.length; r++) {
            let i = e.charCodeAt(r);
            i < 128
              ? (t[n++] = i)
              : i < 2048
                ? ((t[n++] = (i >> 6) | 192), (t[n++] = (63 & i) | 128))
                : 55296 == (64512 & i) &&
                    r + 1 < e.length &&
                    56320 == (64512 & e.charCodeAt(r + 1))
                  ? ((i =
                      65536 + ((1023 & i) << 10) + (1023 & e.charCodeAt(++r))),
                    (t[n++] = (i >> 18) | 240),
                    (t[n++] = ((i >> 12) & 63) | 128),
                    (t[n++] = ((i >> 6) & 63) | 128),
                    (t[n++] = (63 & i) | 128))
                  : ((t[n++] = (i >> 12) | 224),
                    (t[n++] = ((i >> 6) & 63) | 128),
                    (t[n++] = (63 & i) | 128));
          }
          return t;
        },
        o = {
          byteToCharMap_: null,
          charToByteMap_: null,
          byteToCharMapWebSafe_: null,
          charToByteMapWebSafe_: null,
          ENCODED_VALS_BASE:
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789",
          get ENCODED_VALS() {
            return this.ENCODED_VALS_BASE + "+/=";
          },
          get ENCODED_VALS_WEBSAFE() {
            return this.ENCODED_VALS_BASE + "-_.";
          },
          HAS_NATIVE_SUPPORT: "function" == typeof atob,
          encodeByteArray(e, t) {
            if (!Array.isArray(e))
              throw Error("encodeByteArray takes an array as a parameter");
            this.init_();
            const n = t ? this.byteToCharMapWebSafe_ : this.byteToCharMap_,
              r = [];
            for (let i = 0; i < e.length; i += 3) {
              const t = e[i],
                a = i + 1 < e.length,
                o = a ? e[i + 1] : 0,
                s = i + 2 < e.length,
                c = s ? e[i + 2] : 0;
              let l = ((15 & o) << 2) | (c >> 6),
                u = 63 & c;
              (s || ((u = 64), a || (l = 64)),
                r.push(n[t >> 2], n[((3 & t) << 4) | (o >> 4)], n[l], n[u]));
            }
            return r.join("");
          },
          encodeString(e, t) {
            return this.HAS_NATIVE_SUPPORT && !t
              ? btoa(e)
              : this.encodeByteArray(a(e), t);
          },
          decodeString(e, t) {
            return this.HAS_NATIVE_SUPPORT && !t
              ? atob(e)
              : (function (e) {
                  const t = [];
                  let n = 0,
                    r = 0;
                  for (; n < e.length; ) {
                    const i = e[n++];
                    if (i < 128) t[r++] = String.fromCharCode(i);
                    else if (i > 191 && i < 224) {
                      const a = e[n++];
                      t[r++] = String.fromCharCode(((31 & i) << 6) | (63 & a));
                    } else if (i > 239 && i < 365) {
                      const a =
                        (((7 & i) << 18) |
                          ((63 & e[n++]) << 12) |
                          ((63 & e[n++]) << 6) |
                          (63 & e[n++])) -
                        65536;
                      ((t[r++] = String.fromCharCode(55296 + (a >> 10))),
                        (t[r++] = String.fromCharCode(56320 + (1023 & a))));
                    } else {
                      const a = e[n++],
                        o = e[n++];
                      t[r++] = String.fromCharCode(
                        ((15 & i) << 12) | ((63 & a) << 6) | (63 & o),
                      );
                    }
                  }
                  return t.join("");
                })(this.decodeStringToByteArray(e, t));
          },
          decodeStringToByteArray(e, t) {
            this.init_();
            const n = t ? this.charToByteMapWebSafe_ : this.charToByteMap_,
              r = [];
            for (let i = 0; i < e.length; ) {
              const t = n[e.charAt(i++)],
                a = i < e.length ? n[e.charAt(i)] : 0;
              ++i;
              const o = i < e.length ? n[e.charAt(i)] : 64;
              ++i;
              const c = i < e.length ? n[e.charAt(i)] : 64;
              if ((++i, null == t || null == a || null == o || null == c))
                throw new s();
              (r.push((t << 2) | (a >> 4)),
                64 !== o &&
                  (r.push(((a << 4) & 240) | (o >> 2)),
                  64 !== c && r.push(((o << 6) & 192) | c)));
            }
            return r;
          },
          init_() {
            if (!this.byteToCharMap_) {
              ((this.byteToCharMap_ = {}),
                (this.charToByteMap_ = {}),
                (this.byteToCharMapWebSafe_ = {}),
                (this.charToByteMapWebSafe_ = {}));
              for (let e = 0; e < this.ENCODED_VALS.length; e++)
                ((this.byteToCharMap_[e] = this.ENCODED_VALS.charAt(e)),
                  (this.charToByteMap_[this.byteToCharMap_[e]] = e),
                  (this.byteToCharMapWebSafe_[e] =
                    this.ENCODED_VALS_WEBSAFE.charAt(e)),
                  (this.charToByteMapWebSafe_[this.byteToCharMapWebSafe_[e]] =
                    e),
                  e >= this.ENCODED_VALS_BASE.length &&
                    ((this.charToByteMap_[this.ENCODED_VALS_WEBSAFE.charAt(e)] =
                      e),
                    (this.charToByteMapWebSafe_[this.ENCODED_VALS.charAt(e)] =
                      e)));
            }
          },
        };
      class s extends Error {
        constructor() {
          (super(...arguments), (this.name = "DecodeBase64StringError"));
        }
      }
      const c = function (e) {
          return (function (e) {
            const t = a(e);
            return o.encodeByteArray(t, !0);
          })(e).replace(/\./g, "");
        },
        l = () => {
          try {
            return (
              (function () {
                if ("undefined" != typeof self) return self;
                if ("undefined" != typeof window) return window;
                if ("undefined" != typeof global) return global;
                throw new Error("Unable to locate global object.");
              })().__FIREBASE_DEFAULTS__ ||
              (() => {
                if ("undefined" == typeof process || void 0 === process.env)
                  return;
                const e = process.env.__FIREBASE_DEFAULTS__;
                return e ? JSON.parse(e) : void 0;
              })() ||
              (() => {
                if ("undefined" == typeof document) return;
                let e;
                try {
                  e = document.cookie.match(/__FIREBASE_DEFAULTS__=([^;]+)/);
                } catch (n) {
                  return;
                }
                const t =
                  e &&
                  (function (e) {
                    try {
                      return o.decodeString(e, !0);
                    } catch (t) {
                      console.error("base64Decode failed: ", t);
                    }
                    return null;
                  })(e[1]);
                return t && JSON.parse(t);
              })()
            );
          } catch (K) {
            return void console.info(
              `Unable to get __FIREBASE_DEFAULTS__ due to: ${K}`,
            );
          }
        },
        u = () => {
          var e;
          return null === (e = l()) || void 0 === e ? void 0 : e.config;
        };
      class d {
        constructor() {
          ((this.reject = () => {}),
            (this.resolve = () => {}),
            (this.promise = new Promise((e, t) => {
              ((this.resolve = e), (this.reject = t));
            })));
        }
        wrapCallback(e) {
          return (t, n) => {
            (t ? this.reject(t) : this.resolve(n),
              "function" == typeof e &&
                (this.promise.catch(() => {}),
                1 === e.length ? e(t) : e(t, n)));
          };
        }
      }
      function p() {
        try {
          return "object" == typeof indexedDB;
        } catch (K) {
          return !1;
        }
      }
      function h() {
        return new Promise((e, t) => {
          try {
            let n = !0;
            const r = "validate-browser-context-for-indexeddb-analytics-module",
              i = self.indexedDB.open(r);
            ((i.onsuccess = () => {
              (i.result.close(), n || self.indexedDB.deleteDatabase(r), e(!0));
            }),
              (i.onupgradeneeded = () => {
                n = !1;
              }),
              (i.onerror = () => {
                var e;
                t(
                  (null === (e = i.error) || void 0 === e
                    ? void 0
                    : e.message) || "",
                );
              }));
          } catch (n) {
            t(n);
          }
        });
      }
      class f extends Error {
        constructor(e, t, n) {
          (super(t),
            (this.code = e),
            (this.customData = n),
            (this.name = "FirebaseError"),
            Object.setPrototypeOf(this, f.prototype),
            Error.captureStackTrace &&
              Error.captureStackTrace(this, g.prototype.create));
        }
      }
      class g {
        constructor(e, t, n) {
          ((this.service = e), (this.serviceName = t), (this.errors = n));
        }
        create(e, ...t) {
          const n = t[0] || {},
            r = `${this.service}/${e}`,
            i = this.errors[e],
            a = i
              ? (function (e, t) {
                  return e.replace(m, (e, n) => {
                    const r = t[n];
                    return null != r ? String(r) : `<${n}?>`;
                  });
                })(i, n)
              : "Error";
          return new f(r, `${this.serviceName}: ${a} (${r}).`, n);
        }
      }
      const m = /\{\$([^}]+)}/g;
      function y(e, t) {
        if (e === t) return !0;
        const n = Object.keys(e),
          r = Object.keys(t);
        for (const i of n) {
          if (!r.includes(i)) return !1;
          const n = e[i],
            a = t[i];
          if (b(n) && b(a)) {
            if (!y(n, a)) return !1;
          } else if (n !== a) return !1;
        }
        for (const i of r) if (!n.includes(i)) return !1;
        return !0;
      }
      function b(e) {
        return null !== e && "object" == typeof e;
      }
      function v(e, t = 1e3, n = 2) {
        const r = t * Math.pow(n, e),
          i = Math.round(0.5 * r * (Math.random() - 0.5) * 2);
        return Math.min(144e5, r + i);
      }
      function w(e) {
        return e && e._delegate ? e._delegate : e;
      }
      class I {
        constructor(e, t, n) {
          ((this.name = e),
            (this.instanceFactory = t),
            (this.type = n),
            (this.multipleInstances = !1),
            (this.serviceProps = {}),
            (this.instantiationMode = "LAZY"),
            (this.onInstanceCreated = null));
        }
        setInstantiationMode(e) {
          return ((this.instantiationMode = e), this);
        }
        setMultipleInstances(e) {
          return ((this.multipleInstances = e), this);
        }
        setServiceProps(e) {
          return ((this.serviceProps = e), this);
        }
        setInstanceCreatedCallback(e) {
          return ((this.onInstanceCreated = e), this);
        }
      }
      const E = "[DEFAULT]";
      class S {
        constructor(e, t) {
          ((this.name = e),
            (this.container = t),
            (this.component = null),
            (this.instances = new Map()),
            (this.instancesDeferred = new Map()),
            (this.instancesOptions = new Map()),
            (this.onInitCallbacks = new Map()));
        }
        get(e) {
          const t = this.normalizeInstanceIdentifier(e);
          if (!this.instancesDeferred.has(t)) {
            const e = new d();
            if (
              (this.instancesDeferred.set(t, e),
              this.isInitialized(t) || this.shouldAutoInitialize())
            )
              try {
                const n = this.getOrInitializeService({
                  instanceIdentifier: t,
                });
                n && e.resolve(n);
              } catch (n) {}
          }
          return this.instancesDeferred.get(t).promise;
        }
        getImmediate(e) {
          var t;
          const n = this.normalizeInstanceIdentifier(
              null == e ? void 0 : e.identifier,
            ),
            r =
              null !== (t = null == e ? void 0 : e.optional) &&
              void 0 !== t &&
              t;
          if (!this.isInitialized(n) && !this.shouldAutoInitialize()) {
            if (r) return null;
            throw Error(`Service ${this.name} is not available`);
          }
          try {
            return this.getOrInitializeService({ instanceIdentifier: n });
          } catch (i) {
            if (r) return null;
            throw i;
          }
        }
        getComponent() {
          return this.component;
        }
        setComponent(e) {
          if (e.name !== this.name)
            throw Error(
              `Mismatching Component ${e.name} for Provider ${this.name}.`,
            );
          if (this.component)
            throw Error(`Component for ${this.name} has already been provided`);
          if (((this.component = e), this.shouldAutoInitialize())) {
            if ("EAGER" === e.instantiationMode)
              try {
                this.getOrInitializeService({ instanceIdentifier: E });
              } catch (t) {}
            for (const [e, t] of this.instancesDeferred.entries()) {
              const r = this.normalizeInstanceIdentifier(e);
              try {
                const e = this.getOrInitializeService({
                  instanceIdentifier: r,
                });
                t.resolve(e);
              } catch (n) {}
            }
          }
        }
        clearInstance(e = E) {
          (this.instancesDeferred.delete(e),
            this.instancesOptions.delete(e),
            this.instances.delete(e));
        }
        delete() {
          var e = this;
          return (0, r.Z)(function* () {
            const t = Array.from(e.instances.values());
            yield Promise.all([
              ...t
                .filter((e) => "INTERNAL" in e)
                .map((e) => e.INTERNAL.delete()),
              ...t.filter((e) => "_delete" in e).map((e) => e._delete()),
            ]);
          })();
        }
        isComponentSet() {
          return null != this.component;
        }
        isInitialized(e = E) {
          return this.instances.has(e);
        }
        getOptions(e = E) {
          return this.instancesOptions.get(e) || {};
        }
        initialize(e = {}) {
          const { options: t = {} } = e,
            n = this.normalizeInstanceIdentifier(e.instanceIdentifier);
          if (this.isInitialized(n))
            throw Error(`${this.name}(${n}) has already been initialized`);
          if (!this.isComponentSet())
            throw Error(`Component ${this.name} has not been registered yet`);
          const r = this.getOrInitializeService({
            instanceIdentifier: n,
            options: t,
          });
          for (const [i, a] of this.instancesDeferred.entries())
            n === this.normalizeInstanceIdentifier(i) && a.resolve(r);
          return r;
        }
        onInit(e, t) {
          var n;
          const r = this.normalizeInstanceIdentifier(t),
            i =
              null !== (n = this.onInitCallbacks.get(r)) && void 0 !== n
                ? n
                : new Set();
          (i.add(e), this.onInitCallbacks.set(r, i));
          const a = this.instances.get(r);
          return (
            a && e(a, r),
            () => {
              i.delete(e);
            }
          );
        }
        invokeOnInitCallbacks(e, t) {
          const n = this.onInitCallbacks.get(t);
          if (n)
            for (const i of n)
              try {
                i(e, t);
              } catch (r) {}
        }
        getOrInitializeService({ instanceIdentifier: e, options: t = {} }) {
          let n = this.instances.get(e);
          if (
            !n &&
            this.component &&
            ((n = this.component.instanceFactory(this.container, {
              instanceIdentifier: ((r = e), r === E ? void 0 : r),
              options: t,
            })),
            this.instances.set(e, n),
            this.instancesOptions.set(e, t),
            this.invokeOnInitCallbacks(n, e),
            this.component.onInstanceCreated)
          )
            try {
              this.component.onInstanceCreated(this.container, e, n);
            } catch (i) {}
          var r;
          return n || null;
        }
        normalizeInstanceIdentifier(e = E) {
          return this.component
            ? this.component.multipleInstances
              ? e
              : E
            : e;
        }
        shouldAutoInitialize() {
          return (
            !!this.component && "EXPLICIT" !== this.component.instantiationMode
          );
        }
      }
      class _ {
        constructor(e) {
          ((this.name = e), (this.providers = new Map()));
        }
        addComponent(e) {
          const t = this.getProvider(e.name);
          if (t.isComponentSet())
            throw new Error(
              `Component ${e.name} has already been registered with ${this.name}`,
            );
          t.setComponent(e);
        }
        addOrOverwriteComponent(e) {
          (this.getProvider(e.name).isComponentSet() &&
            this.providers.delete(e.name),
            this.addComponent(e));
        }
        getProvider(e) {
          if (this.providers.has(e)) return this.providers.get(e);
          const t = new S(e, this);
          return (this.providers.set(e, t), t);
        }
        getProviders() {
          return Array.from(this.providers.values());
        }
      }
      const C = [];
      var D = (() => {
        return (
          ((e = D || (D = {}))[(e.DEBUG = 0)] = "DEBUG"),
          (e[(e.VERBOSE = 1)] = "VERBOSE"),
          (e[(e.INFO = 2)] = "INFO"),
          (e[(e.WARN = 3)] = "WARN"),
          (e[(e.ERROR = 4)] = "ERROR"),
          (e[(e.SILENT = 5)] = "SILENT"),
          D
        );
        var e;
      })();
      const A = {
          debug: D.DEBUG,
          verbose: D.VERBOSE,
          info: D.INFO,
          warn: D.WARN,
          error: D.ERROR,
          silent: D.SILENT,
        },
        T = D.INFO,
        O = {
          [D.DEBUG]: "log",
          [D.VERBOSE]: "log",
          [D.INFO]: "info",
          [D.WARN]: "warn",
          [D.ERROR]: "error",
        },
        k = (e, t, ...n) => {
          if (t < e.logLevel) return;
          const r = new Date().toISOString(),
            i = O[t];
          if (!i)
            throw new Error(
              `Attempted to log a message with an invalid logType (value: ${t})`,
            );
          console[i](`[${r}]  ${e.name}:`, ...n);
        };
      class P {
        constructor(e) {
          ((this.name = e),
            (this._logLevel = T),
            (this._logHandler = k),
            (this._userLogHandler = null),
            C.push(this));
        }
        get logLevel() {
          return this._logLevel;
        }
        set logLevel(e) {
          if (!(e in D))
            throw new TypeError(
              `Invalid value "${e}" assigned to \`logLevel\``,
            );
          this._logLevel = e;
        }
        setLogLevel(e) {
          this._logLevel = "string" == typeof e ? A[e] : e;
        }
        get logHandler() {
          return this._logHandler;
        }
        set logHandler(e) {
          if ("function" != typeof e)
            throw new TypeError(
              "Value assigned to `logHandler` must be a function",
            );
          this._logHandler = e;
        }
        get userLogHandler() {
          return this._userLogHandler;
        }
        set userLogHandler(e) {
          this._userLogHandler = e;
        }
        debug(...e) {
          (this._userLogHandler && this._userLogHandler(this, D.DEBUG, ...e),
            this._logHandler(this, D.DEBUG, ...e));
        }
        log(...e) {
          (this._userLogHandler && this._userLogHandler(this, D.VERBOSE, ...e),
            this._logHandler(this, D.VERBOSE, ...e));
        }
        info(...e) {
          (this._userLogHandler && this._userLogHandler(this, D.INFO, ...e),
            this._logHandler(this, D.INFO, ...e));
        }
        warn(...e) {
          (this._userLogHandler && this._userLogHandler(this, D.WARN, ...e),
            this._logHandler(this, D.WARN, ...e));
        }
        error(...e) {
          (this._userLogHandler && this._userLogHandler(this, D.ERROR, ...e),
            this._logHandler(this, D.ERROR, ...e));
        }
      }
      let M, B;
      const $ = new WeakMap(),
        j = new WeakMap(),
        L = new WeakMap(),
        N = new WeakMap(),
        F = new WeakMap();
      let R = {
        get(e, t, n) {
          if (e instanceof IDBTransaction) {
            if ("done" === t) return j.get(e);
            if ("objectStoreNames" === t) return e.objectStoreNames || L.get(e);
            if ("store" === t)
              return n.objectStoreNames[1]
                ? void 0
                : n.objectStore(n.objectStoreNames[0]);
          }
          return Z(e[t]);
        },
        set: (e, t, n) => ((e[t] = n), !0),
        has: (e, t) =>
          (e instanceof IDBTransaction && ("done" === t || "store" === t)) ||
          t in e,
      };
      function x(e) {
        return "function" == typeof e
          ? (function (e) {
              return e !== IDBDatabase.prototype.transaction ||
                "objectStoreNames" in IDBTransaction.prototype
                ? (
                    B ||
                    (B = [
                      IDBCursor.prototype.advance,
                      IDBCursor.prototype.continue,
                      IDBCursor.prototype.continuePrimaryKey,
                    ])
                  ).includes(e)
                  ? function (...t) {
                      return (e.apply(H(this), t), Z($.get(this)));
                    }
                  : function (...t) {
                      return Z(e.apply(H(this), t));
                    }
                : function (t, ...n) {
                    const r = e.call(H(this), t, ...n);
                    return (L.set(r, t.sort ? t.sort() : [t]), Z(r));
                  };
            })(e)
          : (e instanceof IDBTransaction &&
              (function (e) {
                if (j.has(e)) return;
                const t = new Promise((t, n) => {
                  const r = () => {
                      (e.removeEventListener("complete", i),
                        e.removeEventListener("error", a),
                        e.removeEventListener("abort", a));
                    },
                    i = () => {
                      (t(), r());
                    },
                    a = () => {
                      (n(
                        e.error || new DOMException("AbortError", "AbortError"),
                      ),
                        r());
                    };
                  (e.addEventListener("complete", i),
                    e.addEventListener("error", a),
                    e.addEventListener("abort", a));
                });
                j.set(e, t);
              })(e),
            ((e, t) => t.some((t) => e instanceof t))(
              e,
              M ||
                (M = [
                  IDBDatabase,
                  IDBObjectStore,
                  IDBIndex,
                  IDBCursor,
                  IDBTransaction,
                ]),
            )
              ? new Proxy(e, R)
              : e);
      }
      function Z(e) {
        if (e instanceof IDBRequest)
          return (function (e) {
            const t = new Promise((t, n) => {
              const r = () => {
                  (e.removeEventListener("success", i),
                    e.removeEventListener("error", a));
                },
                i = () => {
                  (t(Z(e.result)), r());
                },
                a = () => {
                  (n(e.error), r());
                };
              (e.addEventListener("success", i),
                e.addEventListener("error", a));
            });
            return (
              t
                .then((t) => {
                  t instanceof IDBCursor && $.set(t, e);
                })
                .catch(() => {}),
              F.set(t, e),
              t
            );
          })(e);
        if (N.has(e)) return N.get(e);
        const t = x(e);
        return (t !== e && (N.set(e, t), F.set(t, e)), t);
      }
      const H = (e) => F.get(e);
      function z(
        e,
        t,
        { blocked: n, upgrade: r, blocking: i, terminated: a } = {},
      ) {
        const o = indexedDB.open(e, t),
          s = Z(o);
        return (
          r &&
            o.addEventListener("upgradeneeded", (e) => {
              r(Z(o.result), e.oldVersion, e.newVersion, Z(o.transaction), e);
            }),
          n &&
            o.addEventListener("blocked", (e) =>
              n(e.oldVersion, e.newVersion, e),
            ),
          s
            .then((e) => {
              (a && e.addEventListener("close", () => a()),
                i &&
                  e.addEventListener("versionchange", (e) =>
                    i(e.oldVersion, e.newVersion, e),
                  ));
            })
            .catch(() => {}),
          s
        );
      }
      const V = ["get", "getKey", "getAll", "getAllKeys", "count"],
        U = ["put", "add", "delete", "clear"],
        W = new Map();
      function q(e, t) {
        if (!(e instanceof IDBDatabase) || t in e || "string" != typeof t)
          return;
        if (W.get(t)) return W.get(t);
        const n = t.replace(/FromIndex$/, ""),
          i = t !== n,
          a = U.includes(n);
        if (
          !(n in (i ? IDBIndex : IDBObjectStore).prototype) ||
          (!a && !V.includes(n))
        )
          return;
        const o = (function () {
          var e = (0, r.Z)(function* (e, ...t) {
            const r = this.transaction(e, a ? "readwrite" : "readonly");
            let o = r.store;
            return (
              i && (o = o.index(t.shift())),
              (yield Promise.all([o[n](...t), a && r.done]))[0]
            );
          });
          return function (t) {
            return e.apply(this, arguments);
          };
        })();
        return (W.set(t, o), o);
      }
      var K;
      R = mn(pn({}, (K = R)), {
        get: (e, t, n) => q(e, t) || K.get(e, t, n),
        has: (e, t) => !!q(e, t) || K.has(e, t),
      });
      class G {
        constructor(e) {
          this.container = e;
        }
        getPlatformInfoString() {
          return this.container
            .getProviders()
            .map((e) => {
              if (
                (function (e) {
                  const t = e.getComponent();
                  return "VERSION" === (null == t ? void 0 : t.type);
                })(e)
              ) {
                const t = e.getImmediate();
                return `${t.library}/${t.version}`;
              }
              return null;
            })
            .filter((e) => e)
            .join(" ");
        }
      }
      const J = "@firebase/app",
        X = "0.10.13",
        Y = new P("@firebase/app"),
        Q = "[DEFAULT]",
        ee = {
          [J]: "fire-core",
          "@firebase/app-compat": "fire-core-compat",
          "@firebase/analytics": "fire-analytics",
          "@firebase/analytics-compat": "fire-analytics-compat",
          "@firebase/app-check": "fire-app-check",
          "@firebase/app-check-compat": "fire-app-check-compat",
          "@firebase/auth": "fire-auth",
          "@firebase/auth-compat": "fire-auth-compat",
          "@firebase/database": "fire-rtdb",
          "@firebase/data-connect": "fire-data-connect",
          "@firebase/database-compat": "fire-rtdb-compat",
          "@firebase/functions": "fire-fn",
          "@firebase/functions-compat": "fire-fn-compat",
          "@firebase/installations": "fire-iid",
          "@firebase/installations-compat": "fire-iid-compat",
          "@firebase/messaging": "fire-fcm",
          "@firebase/messaging-compat": "fire-fcm-compat",
          "@firebase/performance": "fire-perf",
          "@firebase/performance-compat": "fire-perf-compat",
          "@firebase/remote-config": "fire-rc",
          "@firebase/remote-config-compat": "fire-rc-compat",
          "@firebase/storage": "fire-gcs",
          "@firebase/storage-compat": "fire-gcs-compat",
          "@firebase/firestore": "fire-fst",
          "@firebase/firestore-compat": "fire-fst-compat",
          "@firebase/vertexai-preview": "fire-vertex",
          "fire-js": "fire-js",
          firebase: "fire-js-all",
        },
        te = new Map(),
        ne = new Map(),
        re = new Map();
      function ie(e, t) {
        try {
          e.container.addComponent(t);
        } catch (n) {
          Y.debug(
            `Component ${t.name} failed to register with FirebaseApp ${e.name}`,
            n,
          );
        }
      }
      function ae(e) {
        const t = e.name;
        if (re.has(t))
          return (
            Y.debug(`There were multiple attempts to register component ${t}.`),
            !1
          );
        re.set(t, e);
        for (const n of te.values()) ie(n, e);
        for (const n of ne.values()) ie(n, e);
        return !0;
      }
      function oe(e, t) {
        const n = e.container
          .getProvider("heartbeat")
          .getImmediate({ optional: !0 });
        return (n && n.triggerHeartbeat(), e.container.getProvider(t));
      }
      const se = new g("app", "Firebase", {
        "no-app":
          "No Firebase App '{$appName}' has been created - call initializeApp() first",
        "bad-app-name": "Illegal App name: '{$appName}'",
        "duplicate-app":
          "Firebase App named '{$appName}' already exists with different options or config",
        "app-deleted": "Firebase App named '{$appName}' already deleted",
        "server-app-deleted": "Firebase Server App has been deleted",
        "no-options":
          "Need to provide options, when not being deployed to hosting via source.",
        "invalid-app-argument":
          "firebase.{$appName}() takes either no argument or a Firebase App instance.",
        "invalid-log-argument":
          "First argument to `onLog` must be null or a function.",
        "idb-open":
          "Error thrown when opening IndexedDB. Original error: {$originalErrorMessage}.",
        "idb-get":
          "Error thrown when reading from IndexedDB. Original error: {$originalErrorMessage}.",
        "idb-set":
          "Error thrown when writing to IndexedDB. Original error: {$originalErrorMessage}.",
        "idb-delete":
          "Error thrown when deleting from IndexedDB. Original error: {$originalErrorMessage}.",
        "finalization-registry-not-supported":
          "FirebaseServerApp deleteOnDeref field defined but the JS runtime does not support FinalizationRegistry.",
        "invalid-server-app-environment":
          "FirebaseServerApp is not for use in browser environments.",
      });
      class ce {
        constructor(e, t, n) {
          ((this._isDeleted = !1),
            (this._options = Object.assign({}, e)),
            (this._config = Object.assign({}, t)),
            (this._name = t.name),
            (this._automaticDataCollectionEnabled =
              t.automaticDataCollectionEnabled),
            (this._container = n),
            this.container.addComponent(new I("app", () => this, "PUBLIC")));
        }
        get automaticDataCollectionEnabled() {
          return (this.checkDestroyed(), this._automaticDataCollectionEnabled);
        }
        set automaticDataCollectionEnabled(e) {
          (this.checkDestroyed(), (this._automaticDataCollectionEnabled = e));
        }
        get name() {
          return (this.checkDestroyed(), this._name);
        }
        get options() {
          return (this.checkDestroyed(), this._options);
        }
        get config() {
          return (this.checkDestroyed(), this._config);
        }
        get container() {
          return this._container;
        }
        get isDeleted() {
          return this._isDeleted;
        }
        set isDeleted(e) {
          this._isDeleted = e;
        }
        checkDestroyed() {
          if (this.isDeleted)
            throw se.create("app-deleted", { appName: this._name });
        }
      }
      function le(e, t, n) {
        var r;
        let i = null !== (r = ee[e]) && void 0 !== r ? r : e;
        n && (i += `-${n}`);
        const a = i.match(/\s|\//),
          o = t.match(/\s|\//);
        if (a || o) {
          const e = [`Unable to register library "${i}" with version "${t}":`];
          return (
            a &&
              e.push(
                `library name "${i}" contains illegal characters (whitespace or "/")`,
              ),
            a && o && e.push("and"),
            o &&
              e.push(
                `version name "${t}" contains illegal characters (whitespace or "/")`,
              ),
            void Y.warn(e.join(" "))
          );
        }
        ae(
          new I(`${i}-version`, () => ({ library: i, version: t }), "VERSION"),
        );
      }
      const ue = "firebase-heartbeat-store";
      let de = null;
      function pe() {
        return (
          de ||
            (de = z("firebase-heartbeat-database", 1, {
              upgrade: (e, t) => {
                if (0 === t)
                  try {
                    e.createObjectStore(ue);
                  } catch (n) {
                    console.warn(n);
                  }
              },
            }).catch((e) => {
              throw se.create("idb-open", { originalErrorMessage: e.message });
            })),
          de
        );
      }
      function he() {
        return (
          (he = (0, r.Z)(function* (e) {
            try {
              const t = (yield pe()).transaction(ue),
                n = yield t.objectStore(ue).get(me(e));
              return (yield t.done, n);
            } catch (t) {
              if (t instanceof f) Y.warn(t.message);
              else {
                const e = se.create("idb-get", {
                  originalErrorMessage: null == t ? void 0 : t.message,
                });
                Y.warn(e.message);
              }
            }
          })),
          he.apply(this, arguments)
        );
      }
      function fe(e, t) {
        return ge.apply(this, arguments);
      }
      function ge() {
        return (
          (ge = (0, r.Z)(function* (e, t) {
            try {
              const n = (yield pe()).transaction(ue, "readwrite");
              (yield n.objectStore(ue).put(t, me(e)), yield n.done);
            } catch (n) {
              if (n instanceof f) Y.warn(n.message);
              else {
                const e = se.create("idb-set", {
                  originalErrorMessage: null == n ? void 0 : n.message,
                });
                Y.warn(e.message);
              }
            }
          })),
          ge.apply(this, arguments)
        );
      }
      function me(e) {
        return `${e.name}!${e.options.appId}`;
      }
      class ye {
        constructor(e) {
          ((this.container = e), (this._heartbeatsCache = null));
          const t = this.container.getProvider("app").getImmediate();
          ((this._storage = new ve(t)),
            (this._heartbeatsCachePromise = this._storage
              .read()
              .then((e) => ((this._heartbeatsCache = e), e))));
        }
        triggerHeartbeat() {
          var e = this;
          return (0, r.Z)(function* () {
            var t, n;
            try {
              const r = e.container
                  .getProvider("platform-logger")
                  .getImmediate()
                  .getPlatformInfoString(),
                i = be();
              return (null ==
                (null === (t = e._heartbeatsCache) || void 0 === t
                  ? void 0
                  : t.heartbeats) &&
                ((e._heartbeatsCache = yield e._heartbeatsCachePromise),
                null ==
                  (null === (n = e._heartbeatsCache) || void 0 === n
                    ? void 0
                    : n.heartbeats))) ||
                e._heartbeatsCache.lastSentHeartbeatDate === i ||
                e._heartbeatsCache.heartbeats.some((e) => e.date === i)
                ? void 0
                : (e._heartbeatsCache.heartbeats.push({ date: i, agent: r }),
                  (e._heartbeatsCache.heartbeats =
                    e._heartbeatsCache.heartbeats.filter((e) => {
                      const t = new Date(e.date).valueOf();
                      return Date.now() - t <= 2592e6;
                    })),
                  e._storage.overwrite(e._heartbeatsCache));
            } catch (r) {
              Y.warn(r);
            }
          })();
        }
        getHeartbeatsHeader() {
          var e = this;
          return (0, r.Z)(function* () {
            var t;
            try {
              if (
                (null === e._heartbeatsCache &&
                  (yield e._heartbeatsCachePromise),
                null ==
                  (null === (t = e._heartbeatsCache) || void 0 === t
                    ? void 0
                    : t.heartbeats) ||
                  0 === e._heartbeatsCache.heartbeats.length)
              )
                return "";
              const n = be(),
                { heartbeatsToSend: r, unsentEntries: i } = (function (
                  e,
                  t = 1024,
                ) {
                  const n = [];
                  let r = e.slice();
                  for (const i of e) {
                    const e = n.find((e) => e.agent === i.agent);
                    if (e) {
                      if ((e.dates.push(i.date), we(n) > t)) {
                        e.dates.pop();
                        break;
                      }
                    } else if (
                      (n.push({ agent: i.agent, dates: [i.date] }), we(n) > t)
                    ) {
                      n.pop();
                      break;
                    }
                    r = r.slice(1);
                  }
                  return { heartbeatsToSend: n, unsentEntries: r };
                })(e._heartbeatsCache.heartbeats),
                a = c(JSON.stringify({ version: 2, heartbeats: r }));
              return (
                (e._heartbeatsCache.lastSentHeartbeatDate = n),
                i.length > 0
                  ? ((e._heartbeatsCache.heartbeats = i),
                    yield e._storage.overwrite(e._heartbeatsCache))
                  : ((e._heartbeatsCache.heartbeats = []),
                    e._storage.overwrite(e._heartbeatsCache)),
                a
              );
            } catch (n) {
              return (Y.warn(n), "");
            }
          })();
        }
      }
      function be() {
        return new Date().toISOString().substring(0, 10);
      }
      class ve {
        constructor(e) {
          ((this.app = e),
            (this._canUseIndexedDBPromise =
              this.runIndexedDBEnvironmentCheck()));
        }
        runIndexedDBEnvironmentCheck() {
          return (0, r.Z)(function* () {
            return (
              !!p() &&
              h()
                .then(() => !0)
                .catch(() => !1)
            );
          })();
        }
        read() {
          var e = this;
          return (0, r.Z)(function* () {
            if (yield e._canUseIndexedDBPromise) {
              const t = yield (function (e) {
                return he.apply(this, arguments);
              })(e.app);
              return (null == t ? void 0 : t.heartbeats)
                ? t
                : { heartbeats: [] };
            }
            return { heartbeats: [] };
          })();
        }
        overwrite(e) {
          var t = this;
          return (0, r.Z)(function* () {
            var n;
            if (yield t._canUseIndexedDBPromise) {
              const r = yield t.read();
              return fe(t.app, {
                lastSentHeartbeatDate:
                  null !== (n = e.lastSentHeartbeatDate) && void 0 !== n
                    ? n
                    : r.lastSentHeartbeatDate,
                heartbeats: e.heartbeats,
              });
            }
          })();
        }
        add(e) {
          var t = this;
          return (0, r.Z)(function* () {
            var n;
            if (yield t._canUseIndexedDBPromise) {
              const r = yield t.read();
              return fe(t.app, {
                lastSentHeartbeatDate:
                  null !== (n = e.lastSentHeartbeatDate) && void 0 !== n
                    ? n
                    : r.lastSentHeartbeatDate,
                heartbeats: [...r.heartbeats, ...e.heartbeats],
              });
            }
          })();
        }
      }
      function we(e) {
        return c(JSON.stringify({ version: 2, heartbeats: e })).length;
      }
      (ae(new I("platform-logger", (e) => new G(e), "PRIVATE")),
        ae(new I("heartbeat", (e) => new ye(e), "PRIVATE")),
        le(J, X, ""),
        le(J, X, "esm2017"),
        le("fire-js", ""));
      const Ie = "@firebase/installations",
        Ee = "w:0.6.9",
        Se = "FIS_v2",
        _e = new g("installations", "Installations", {
          "missing-app-config-values":
            'Missing App configuration value: "{$valueName}"',
          "not-registered": "Firebase Installation is not registered.",
          "installation-not-found": "Firebase Installation not found.",
          "request-failed":
            '{$requestName} request failed with error "{$serverCode} {$serverStatus}: {$serverMessage}"',
          "app-offline": "Could not process request. Application offline.",
          "delete-pending-registration":
            "Can't delete installation while there is a pending registration request.",
        });
      function Ce(e) {
        return e instanceof f && e.code.includes("request-failed");
      }
      function De({ projectId: e }) {
        return `https://firebaseinstallations.googleapis.com/v1/projects/${e}/installations`;
      }
      function Ae(e) {
        return {
          token: e.token,
          requestStatus: 2,
          expiresIn: $e(e.expiresIn),
          creationTime: Date.now(),
        };
      }
      function Te(e, t) {
        return Oe.apply(this, arguments);
      }
      function Oe() {
        return (
          (Oe = (0, r.Z)(function* (e, t) {
            const n = (yield t.json()).error;
            return _e.create("request-failed", {
              requestName: e,
              serverCode: n.code,
              serverMessage: n.message,
              serverStatus: n.status,
            });
          })),
          Oe.apply(this, arguments)
        );
      }
      function ke({ apiKey: e }) {
        return new Headers({
          "Content-Type": "application/json",
          Accept: "application/json",
          "x-goog-api-key": e,
        });
      }
      function Pe(e, { refreshToken: t }) {
        const n = ke(e);
        return (
          n.append(
            "Authorization",
            (function (e) {
              return `${Se} ${e}`;
            })(t),
          ),
          n
        );
      }
      function Me(e) {
        return Be.apply(this, arguments);
      }
      function Be() {
        return (
          (Be = (0, r.Z)(function* (e) {
            const t = yield e();
            return t.status >= 500 && t.status < 600 ? e() : t;
          })),
          Be.apply(this, arguments)
        );
      }
      function $e(e) {
        return Number(e.replace("s", "000"));
      }
      function je(e, t) {
        return Le.apply(this, arguments);
      }
      function Le() {
        return (
          (Le = (0, r.Z)(function* (
            { appConfig: e, heartbeatServiceProvider: t },
            { fid: n },
          ) {
            const r = De(e),
              i = ke(e),
              a = t.getImmediate({ optional: !0 });
            if (a) {
              const e = yield a.getHeartbeatsHeader();
              e && i.append("x-firebase-client", e);
            }
            const o = {
                method: "POST",
                headers: i,
                body: JSON.stringify({
                  fid: n,
                  authVersion: Se,
                  appId: e.appId,
                  sdkVersion: Ee,
                }),
              },
              s = yield Me(() => fetch(r, o));
            if (s.ok) {
              const e = yield s.json();
              return {
                fid: e.fid || n,
                registrationStatus: 2,
                refreshToken: e.refreshToken,
                authToken: Ae(e.authToken),
              };
            }
            throw yield Te("Create Installation", s);
          })),
          Le.apply(this, arguments)
        );
      }
      function Ne(e) {
        return new Promise((t) => {
          setTimeout(t, e);
        });
      }
      const Fe = /^[cdef][\w-]{21}$/;
      function Re() {
        try {
          const e = new Uint8Array(17);
          ((self.crypto || self.msCrypto).getRandomValues(e),
            (e[0] = 112 + (e[0] % 16)));
          const t = (function (e) {
            return (function (e) {
              return btoa(String.fromCharCode(...e))
                .replace(/\+/g, "-")
                .replace(/\//g, "_");
            })(e).substr(0, 22);
          })(e);
          return Fe.test(t) ? t : "";
        } catch (K) {
          return "";
        }
      }
      function xe(e) {
        return `${e.appName}!${e.appId}`;
      }
      const Ze = new Map();
      function He(e, t) {
        const n = xe(e);
        (ze(n, t),
          (function (e, t) {
            const n =
              (!Ve &&
                "BroadcastChannel" in self &&
                ((Ve = new BroadcastChannel("[Firebase] FID Change")),
                (Ve.onmessage = (e) => {
                  ze(e.data.key, e.data.fid);
                })),
              Ve);
            (n && n.postMessage({ key: e, fid: t }),
              0 === Ze.size && Ve && (Ve.close(), (Ve = null)));
          })(n, t));
      }
      function ze(e, t) {
        const n = Ze.get(e);
        if (n) for (const r of n) r(t);
      }
      let Ve = null;
      const Ue = "firebase-installations-store";
      let We = null;
      function qe() {
        return (
          We ||
            (We = z("firebase-installations-database", 1, {
              upgrade: (e, t) => {
                0 === t && e.createObjectStore(Ue);
              },
            })),
          We
        );
      }
      function Ke(e, t) {
        return Ge.apply(this, arguments);
      }
      function Ge() {
        return (
          (Ge = (0, r.Z)(function* (e, t) {
            const n = xe(e),
              r = (yield qe()).transaction(Ue, "readwrite"),
              i = r.objectStore(Ue),
              a = yield i.get(n);
            return (
              yield i.put(t, n),
              yield r.done,
              (!a || a.fid !== t.fid) && He(e, t.fid),
              t
            );
          })),
          Ge.apply(this, arguments)
        );
      }
      function Je(e) {
        return Xe.apply(this, arguments);
      }
      function Xe() {
        return (
          (Xe = (0, r.Z)(function* (e) {
            const t = xe(e),
              n = (yield qe()).transaction(Ue, "readwrite");
            (yield n.objectStore(Ue).delete(t), yield n.done);
          })),
          Xe.apply(this, arguments)
        );
      }
      function Ye(e, t) {
        return Qe.apply(this, arguments);
      }
      function Qe() {
        return (
          (Qe = (0, r.Z)(function* (e, t) {
            const n = xe(e),
              r = (yield qe()).transaction(Ue, "readwrite"),
              i = r.objectStore(Ue),
              a = yield i.get(n),
              o = t(a);
            return (
              void 0 === o ? yield i.delete(n) : yield i.put(o, n),
              yield r.done,
              o && (!a || a.fid !== o.fid) && He(e, o.fid),
              o
            );
          })),
          Qe.apply(this, arguments)
        );
      }
      function et(e) {
        return tt.apply(this, arguments);
      }
      function tt() {
        return (
          (tt = (0, r.Z)(function* (e) {
            let t;
            const n = yield Ye(e.appConfig, (n) => {
              const r = nt(n),
                i = rt(e, r);
              return ((t = i.registrationPromise), i.installationEntry);
            });
            return "" === n.fid
              ? { installationEntry: yield t }
              : { installationEntry: n, registrationPromise: t };
          })),
          tt.apply(this, arguments)
        );
      }
      function nt(e) {
        return ct(e || { fid: Re(), registrationStatus: 0 });
      }
      function rt(e, t) {
        if (0 === t.registrationStatus) {
          if (!navigator.onLine)
            return {
              installationEntry: t,
              registrationPromise: Promise.reject(_e.create("app-offline")),
            };
          const n = {
              fid: t.fid,
              registrationStatus: 1,
              registrationTime: Date.now(),
            },
            r = (function (e, t) {
              return it.apply(this, arguments);
            })(e, n);
          return { installationEntry: n, registrationPromise: r };
        }
        return 1 === t.registrationStatus
          ? { installationEntry: t, registrationPromise: at(e) }
          : { installationEntry: t };
      }
      function it() {
        return (
          (it = (0, r.Z)(function* (e, t) {
            try {
              const n = yield je(e, t);
              return Ke(e.appConfig, n);
            } catch (n) {
              throw (
                Ce(n) && 409 === n.customData.serverCode
                  ? yield Je(e.appConfig)
                  : yield Ke(e.appConfig, {
                      fid: t.fid,
                      registrationStatus: 0,
                    }),
                n
              );
            }
          })),
          it.apply(this, arguments)
        );
      }
      function at(e) {
        return ot.apply(this, arguments);
      }
      function ot() {
        return (
          (ot = (0, r.Z)(function* (e) {
            let t = yield st(e.appConfig);
            for (; 1 === t.registrationStatus; )
              (yield Ne(100), (t = yield st(e.appConfig)));
            if (0 === t.registrationStatus) {
              const { installationEntry: t, registrationPromise: n } =
                yield et(e);
              return n || t;
            }
            return t;
          })),
          ot.apply(this, arguments)
        );
      }
      function st(e) {
        return Ye(e, (e) => {
          if (!e) throw _e.create("installation-not-found");
          return ct(e);
        });
      }
      function ct(e) {
        return (function (e) {
          return (
            1 === e.registrationStatus && e.registrationTime + 1e4 < Date.now()
          );
        })(e)
          ? { fid: e.fid, registrationStatus: 0 }
          : e;
      }
      function lt(e, t) {
        return ut.apply(this, arguments);
      }
      function ut() {
        return (
          (ut = (0, r.Z)(function* (
            { appConfig: e, heartbeatServiceProvider: t },
            n,
          ) {
            const r = dt(e, n),
              i = Pe(e, n),
              a = t.getImmediate({ optional: !0 });
            if (a) {
              const e = yield a.getHeartbeatsHeader();
              e && i.append("x-firebase-client", e);
            }
            const o = {
                method: "POST",
                headers: i,
                body: JSON.stringify({
                  installation: { sdkVersion: Ee, appId: e.appId },
                }),
              },
              s = yield Me(() => fetch(r, o));
            if (s.ok) return Ae(yield s.json());
            throw yield Te("Generate Auth Token", s);
          })),
          ut.apply(this, arguments)
        );
      }
      function dt(e, { fid: t }) {
        return `${De(e)}/${t}/authTokens:generate`;
      }
      function pt(e) {
        return ht.apply(this, arguments);
      }
      function ht() {
        return (
          (ht = (0, r.Z)(function* (e, t = !1) {
            let n;
            const r = yield Ye(e.appConfig, (r) => {
              if (!vt(r)) throw _e.create("not-registered");
              const i = r.authToken;
              if (!t && wt(i)) return r;
              if (1 === i.requestStatus) return ((n = ft(e, t)), r);
              {
                if (!navigator.onLine) throw _e.create("app-offline");
                const t = It(r);
                return ((n = yt(e, t)), t);
              }
            });
            return n ? yield n : r.authToken;
          })),
          ht.apply(this, arguments)
        );
      }
      function ft(e, t) {
        return gt.apply(this, arguments);
      }
      function gt() {
        return (
          (gt = (0, r.Z)(function* (e, t) {
            let n = yield mt(e.appConfig);
            for (; 1 === n.authToken.requestStatus; )
              (yield Ne(100), (n = yield mt(e.appConfig)));
            const r = n.authToken;
            return 0 === r.requestStatus ? pt(e, t) : r;
          })),
          gt.apply(this, arguments)
        );
      }
      function mt(e) {
        return Ye(e, (e) => {
          if (!vt(e)) throw _e.create("not-registered");
          return (function (e) {
            return 1 === e.requestStatus && e.requestTime + 1e4 < Date.now();
          })(e.authToken)
            ? Object.assign(Object.assign({}, e), {
                authToken: { requestStatus: 0 },
              })
            : e;
        });
      }
      function yt(e, t) {
        return bt.apply(this, arguments);
      }
      function bt() {
        return (
          (bt = (0, r.Z)(function* (e, t) {
            try {
              const n = yield lt(e, t),
                r = Object.assign(Object.assign({}, t), { authToken: n });
              return (yield Ke(e.appConfig, r), n);
            } catch (n) {
              if (
                !Ce(n) ||
                (401 !== n.customData.serverCode &&
                  404 !== n.customData.serverCode)
              ) {
                const n = Object.assign(Object.assign({}, t), {
                  authToken: { requestStatus: 0 },
                });
                yield Ke(e.appConfig, n);
              } else yield Je(e.appConfig);
              throw n;
            }
          })),
          bt.apply(this, arguments)
        );
      }
      function vt(e) {
        return void 0 !== e && 2 === e.registrationStatus;
      }
      function wt(e) {
        return (
          2 === e.requestStatus &&
          !(function (e) {
            const t = Date.now();
            return (
              t < e.creationTime || e.creationTime + e.expiresIn < t + 36e5
            );
          })(e)
        );
      }
      function It(e) {
        const t = { requestStatus: 1, requestTime: Date.now() };
        return Object.assign(Object.assign({}, e), { authToken: t });
      }
      function Et() {
        return (
          (Et = (0, r.Z)(function* (e) {
            const t = e,
              { installationEntry: n, registrationPromise: r } = yield et(t);
            return (
              r ? r.catch(console.error) : pt(t).catch(console.error),
              n.fid
            );
          })),
          Et.apply(this, arguments)
        );
      }
      function St() {
        return (
          (St = (0, r.Z)(function* (e, t = !1) {
            const n = e;
            return (yield _t(n), (yield pt(n, t)).token);
          })),
          St.apply(this, arguments)
        );
      }
      function _t(e) {
        return Ct.apply(this, arguments);
      }
      function Ct() {
        return (
          (Ct = (0, r.Z)(function* (e) {
            const { registrationPromise: t } = yield et(e);
            t && (yield t);
          })),
          Ct.apply(this, arguments)
        );
      }
      function Dt(e) {
        return _e.create("missing-app-config-values", { valueName: e });
      }
      const At = "installations";
      (ae(
        new I(
          At,
          (e) => {
            const t = e.getProvider("app").getImmediate(),
              n = (function (e) {
                if (!e || !e.options) throw Dt("App Configuration");
                if (!e.name) throw Dt("App Name");
                const t = ["projectId", "apiKey", "appId"];
                for (const n of t) if (!e.options[n]) throw Dt(n);
                return {
                  appName: e.name,
                  projectId: e.options.projectId,
                  apiKey: e.options.apiKey,
                  appId: e.options.appId,
                };
              })(t);
            return {
              app: t,
              appConfig: n,
              heartbeatServiceProvider: oe(t, "heartbeat"),
              _delete: () => Promise.resolve(),
            };
          },
          "PUBLIC",
        ),
      ),
        ae(
          new I(
            "installations-internal",
            (e) => {
              const t = oe(
                e.getProvider("app").getImmediate(),
                At,
              ).getImmediate();
              return {
                getId: () =>
                  (function (e) {
                    return Et.apply(this, arguments);
                  })(t),
                getToken: (e) =>
                  (function (e) {
                    return St.apply(this, arguments);
                  })(t, e),
              };
            },
            "PRIVATE",
          ),
        ),
        le(Ie, "0.6.9"),
        le(Ie, "0.6.9", "esm2017"));
      const Tt = "analytics",
        Ot = "firebase_id",
        kt =
          "https://firebase.googleapis.com/v1alpha/projects/-/apps/{app-id}/webConfig",
        Pt = "https://www.googletagmanager.com/gtag/js",
        Mt = new P("@firebase/analytics"),
        Bt = new g("analytics", "Analytics", {
          "already-exists":
            "A Firebase Analytics instance with the appId {$id}  already exists. Only one Firebase Analytics instance can be created for each appId.",
          "already-initialized":
            "initializeAnalytics() cannot be called again with different options than those it was initially called with. It can be called again with the same options to return the existing instance, or getAnalytics() can be used to get a reference to the already-initialized instance.",
          "already-initialized-settings":
            "Firebase Analytics has already been initialized.settings() must be called before initializing any Analytics instanceor it will have no effect.",
          "interop-component-reg-failed":
            "Firebase Analytics Interop Component failed to instantiate: {$reason}",
          "invalid-analytics-context":
            "Firebase Analytics is not supported in this environment. Wrap initialization of analytics in analytics.isSupported() to prevent initialization in unsupported environments. Details: {$errorInfo}",
          "indexeddb-unavailable":
            "IndexedDB unavailable or restricted in this environment. Wrap initialization of analytics in analytics.isSupported() to prevent initialization in unsupported environments. Details: {$errorInfo}",
          "fetch-throttle":
            "The config fetch request timed out while in an exponential backoff state. Unix timestamp in milliseconds when fetch request throttling ends: {$throttleEndTimeMillis}.",
          "config-fetch-failed":
            "Dynamic config fetch failed: [{$httpStatus}] {$responseMessage}",
          "no-api-key":
            'The "apiKey" field is empty in the local Firebase config. Firebase Analytics requires this field tocontain a valid API key.',
          "no-app-id":
            'The "appId" field is empty in the local Firebase config. Firebase Analytics requires this field tocontain a valid app ID.',
          "no-client-id": 'The "client_id" field is empty.',
          "invalid-gtag-resource":
            "Trusted Types detected an invalid gtag resource: {$gtagURL}.",
        });
      function $t(e) {
        if (!e.startsWith(Pt)) {
          const t = Bt.create("invalid-gtag-resource", { gtagURL: e });
          return (Mt.warn(t.message), "");
        }
        return e;
      }
      function jt(e) {
        return Promise.all(e.map((e) => e.catch((e) => e)));
      }
      function Lt(e, t) {
        const n = (function (e, t) {
            let n;
            return (
              window.trustedTypes &&
                (n = window.trustedTypes.createPolicy(
                  "firebase-js-sdk-policy",
                  t,
                )),
              n
            );
          })(0, { createScriptURL: $t }),
          r = document.createElement("script"),
          i = `${Pt}?l=${e}&id=${t}`;
        ((r.src = n ? (null == n ? void 0 : n.createScriptURL(i)) : i),
          (r.async = !0),
          document.head.appendChild(r));
      }
      function Nt(e, t, n, r, i, a) {
        return Ft.apply(this, arguments);
      }
      function Ft() {
        return (
          (Ft = (0, r.Z)(function* (e, t, n, r, i, a) {
            const o = r[i];
            try {
              if (o) yield t[o];
              else {
                const e = (yield jt(n)).find((e) => e.measurementId === i);
                e && (yield t[e.appId]);
              }
            } catch (s) {
              Mt.error(s);
            }
            e("config", i, a);
          })),
          Ft.apply(this, arguments)
        );
      }
      function Rt(e, t, n, r, i) {
        return xt.apply(this, arguments);
      }
      function xt() {
        return (
          (xt = (0, r.Z)(function* (e, t, n, r, i) {
            try {
              let a = [];
              if (i && i.send_to) {
                let e = i.send_to;
                Array.isArray(e) || (e = [e]);
                const r = yield jt(n);
                for (const n of e) {
                  const e = r.find((e) => e.measurementId === n),
                    i = e && t[e.appId];
                  if (!i) {
                    a = [];
                    break;
                  }
                  a.push(i);
                }
              }
              (0 === a.length && (a = Object.values(t)),
                yield Promise.all(a),
                e("event", r, i || {}));
            } catch (a) {
              Mt.error(a);
            }
          })),
          xt.apply(this, arguments)
        );
      }
      function Zt(e) {
        const t = window.document.getElementsByTagName("script");
        for (const n of Object.values(t))
          if (n.src && n.src.includes(Pt) && n.src.includes(e)) return n;
        return null;
      }
      const Ht = new (class {
        constructor(e = {}, t = 1e3) {
          ((this.throttleMetadata = e), (this.intervalMillis = t));
        }
        getThrottleMetadata(e) {
          return this.throttleMetadata[e];
        }
        setThrottleMetadata(e, t) {
          this.throttleMetadata[e] = t;
        }
        deleteThrottleMetadata(e) {
          delete this.throttleMetadata[e];
        }
      })();
      function zt(e) {
        return new Headers({ Accept: "application/json", "x-goog-api-key": e });
      }
      function Vt(e) {
        return Ut.apply(this, arguments);
      }
      function Ut() {
        return (
          (Ut = (0, r.Z)(function* (e) {
            var t;
            const { appId: n, apiKey: r } = e,
              i = { method: "GET", headers: zt(r) },
              a = kt.replace("{app-id}", n),
              o = yield fetch(a, i);
            if (200 !== o.status && 304 !== o.status) {
              let e = "";
              try {
                const n = yield o.json();
                (null === (t = n.error) || void 0 === t ? void 0 : t.message) &&
                  (e = n.error.message);
              } catch (s) {}
              throw Bt.create("config-fetch-failed", {
                httpStatus: o.status,
                responseMessage: e,
              });
            }
            return o.json();
          })),
          Ut.apply(this, arguments)
        );
      }
      function Wt(e) {
        return qt.apply(this, arguments);
      }
      function qt() {
        return (
          (qt = (0, r.Z)(function* (e, t = Ht, n) {
            const { appId: i, apiKey: a, measurementId: o } = e.options;
            if (!i) throw Bt.create("no-app-id");
            if (!a) {
              if (o) return { measurementId: o, appId: i };
              throw Bt.create("no-api-key");
            }
            const s = t.getThrottleMetadata(i) || {
                backoffCount: 0,
                throttleEndTimeMillis: Date.now(),
              },
              c = new Yt();
            return (
              setTimeout(
                (0, r.Z)(function* () {
                  c.abort();
                }),
                void 0 !== n ? n : 6e4,
              ),
              Kt({ appId: i, apiKey: a, measurementId: o }, s, c, t)
            );
          })),
          qt.apply(this, arguments)
        );
      }
      function Kt(e, t, n) {
        return Gt.apply(this, arguments);
      }
      function Gt() {
        return (
          (Gt = (0, r.Z)(function* (
            e,
            { throttleEndTimeMillis: t, backoffCount: n },
            r,
            i = Ht,
          ) {
            var a;
            const { appId: o, measurementId: s } = e;
            try {
              yield Jt(r, t);
            } catch (c) {
              if (s)
                return (
                  Mt.warn(
                    `Timed out fetching this Firebase app's measurement ID from the server. Falling back to the measurement ID ${s} provided in the "measurementId" field in the local Firebase config. [${null == c ? void 0 : c.message}]`,
                  ),
                  { appId: o, measurementId: s }
                );
              throw c;
            }
            try {
              const t = yield Vt(e);
              return (i.deleteThrottleMetadata(o), t);
            } catch (c) {
              const t = c;
              if (!Xt(t)) {
                if ((i.deleteThrottleMetadata(o), s))
                  return (
                    Mt.warn(
                      `Failed to fetch this Firebase app's measurement ID from the server. Falling back to the measurement ID ${s} provided in the "measurementId" field in the local Firebase config. [${null == t ? void 0 : t.message}]`,
                    ),
                    { appId: o, measurementId: s }
                  );
                throw c;
              }
              const l =
                  503 ===
                  Number(
                    null === (a = null == t ? void 0 : t.customData) ||
                      void 0 === a
                      ? void 0
                      : a.httpStatus,
                  )
                    ? v(n, i.intervalMillis, 30)
                    : v(n, i.intervalMillis),
                u = {
                  throttleEndTimeMillis: Date.now() + l,
                  backoffCount: n + 1,
                };
              return (
                i.setThrottleMetadata(o, u),
                Mt.debug(`Calling attemptFetch again in ${l} millis`),
                Kt(e, u, r, i)
              );
            }
          })),
          Gt.apply(this, arguments)
        );
      }
      function Jt(e, t) {
        return new Promise((n, r) => {
          const i = Math.max(t - Date.now(), 0),
            a = setTimeout(n, i);
          e.addEventListener(() => {
            (clearTimeout(a),
              r(Bt.create("fetch-throttle", { throttleEndTimeMillis: t })));
          });
        });
      }
      function Xt(e) {
        if (!(e instanceof f && e.customData)) return !1;
        const t = Number(e.customData.httpStatus);
        return 429 === t || 500 === t || 503 === t || 504 === t;
      }
      class Yt {
        constructor() {
          this.listeners = [];
        }
        addEventListener(e) {
          this.listeners.push(e);
        }
        abort() {
          this.listeners.forEach((e) => e());
        }
      }
      let Qt, en;
      function tn() {
        return (
          (tn = (0, r.Z)(function* (e, t, n, r, i) {
            if (i && i.global) e("event", n, r);
            else {
              const i = yield t;
              e(
                "event",
                n,
                Object.assign(Object.assign({}, r), { send_to: i }),
              );
            }
          })),
          tn.apply(this, arguments)
        );
      }
      function nn() {
        return (
          (nn = (0, r.Z)(function* (e, t, n, r) {
            if (r && r.global)
              return (e("set", { user_id: n }), Promise.resolve());
            e("config", yield t, { update: !0, user_id: n });
          })),
          nn.apply(this, arguments)
        );
      }
      function rn() {
        return (
          (rn = (0, r.Z)(function* (e, t, n, r) {
            if (r && r.global) {
              const t = {};
              for (const e of Object.keys(n)) t[`user_properties.${e}`] = n[e];
              return (e("set", t), Promise.resolve());
            }
            e("config", yield t, { update: !0, user_properties: n });
          })),
          rn.apply(this, arguments)
        );
      }
      function an() {
        return (
          (an = (0, r.Z)(function* (e, t) {
            const n = yield e;
            window[`ga-disable-${n}`] = !t;
          })),
          an.apply(this, arguments)
        );
      }
      function on(e) {
        en = e;
      }
      function sn(e) {
        Qt = e;
      }
      function cn() {
        return ln.apply(this, arguments);
      }
      function ln() {
        return (
          (ln = (0, r.Z)(function* () {
            if (!p())
              return (
                Mt.warn(
                  Bt.create("indexeddb-unavailable", {
                    errorInfo:
                      "IndexedDB is not available in this environment.",
                  }).message,
                ),
                !1
              );
            try {
              yield h();
            } catch (K) {
              return (
                Mt.warn(
                  Bt.create("indexeddb-unavailable", {
                    errorInfo: null == K ? void 0 : K.toString(),
                  }).message,
                ),
                !1
              );
            }
            return !0;
          })),
          ln.apply(this, arguments)
        );
      }
      function un() {
        return (
          (un = (0, r.Z)(function* (e, t, n, r, i, a, o) {
            var s;
            const c = Wt(e);
            (c
              .then((t) => {
                ((n[t.measurementId] = t.appId),
                  e.options.measurementId &&
                    t.measurementId !== e.options.measurementId &&
                    Mt.warn(
                      `The measurement ID in the local Firebase config (${e.options.measurementId}) does not match the measurement ID fetched from the server (${t.measurementId}). To ensure analytics events are always sent to the correct Analytics property, update the measurement ID field in the local config or remove it from the local config.`,
                    ));
              })
              .catch((e) => Mt.error(e)),
              t.push(c));
            const l = cn().then((e) => {
                if (e) return r.getId();
              }),
              [u, d] = yield Promise.all([c, l]);
            (Zt(a) || Lt(a, u.measurementId),
              en && (i("consent", "default", en), on(void 0)),
              i("js", new Date()));
            const p =
              null !== (s = null == o ? void 0 : o.config) && void 0 !== s
                ? s
                : {};
            return (
              (p.origin = "firebase"),
              (p.update = !0),
              null != d && (p[Ot] = d),
              i("config", u.measurementId, p),
              Qt && (i("set", Qt), sn(void 0)),
              u.measurementId
            );
          })),
          un.apply(this, arguments)
        );
      }
      class dn {
        constructor(e) {
          this.app = e;
        }
        _delete() {
          return (delete hn[this.app.options.appId], Promise.resolve());
        }
      }
      let hn = {},
        fn = [];
      const gn = {};
      let yn,
        bn,
        vn = "dataLayer",
        wn = !1;
      function In(e, t, n) {
        !(function () {
          const e = [];
          if (
            ((function () {
              const e =
                "object" == typeof chrome
                  ? chrome.runtime
                  : "object" == typeof browser
                    ? browser.runtime
                    : void 0;
              return "object" == typeof e && void 0 !== e.id;
            })() && e.push("This is a browser extension environment."),
            !("undefined" == typeof navigator || !navigator.cookieEnabled) ||
              e.push("Cookies are not available."),
            e.length > 0)
          ) {
            const t = e.map((e, t) => `(${t + 1}) ${e}`).join(" "),
              n = Bt.create("invalid-analytics-context", { errorInfo: t });
            Mt.warn(n.message);
          }
        })();
        const i = e.options.appId;
        if (!i) throw Bt.create("no-app-id");
        if (!e.options.apiKey) {
          if (!e.options.measurementId) throw Bt.create("no-api-key");
          Mt.warn(
            `The "apiKey" field is empty in the local Firebase config. This is needed to fetch the latest measurement ID for this Firebase app. Falling back to the measurement ID ${e.options.measurementId} provided in the "measurementId" field in the local Firebase config.`,
          );
        }
        if (null != hn[i]) throw Bt.create("already-exists", { id: i });
        if (!wn) {
          !(function (e) {
            let t = [];
            Array.isArray(window[e]) ? (t = window[e]) : (window[e] = t);
          })(vn);
          const { wrappedGtag: e, gtagCore: t } = (function (e, t, n, i, a) {
            let o = function (...e) {
              window[i].push(arguments);
            };
            return (
              window[a] && "function" == typeof window[a] && (o = window[a]),
              (window[a] = (function (e, t, n, i) {
                function a() {
                  return (a = (0, r.Z)(function* (r, ...a) {
                    try {
                      if ("event" === r) {
                        const [r, i] = a;
                        yield Rt(e, t, n, r, i);
                      } else if ("config" === r) {
                        const [r, o] = a;
                        yield Nt(e, t, n, i, r, o);
                      } else if ("consent" === r) {
                        const [t, n] = a;
                        e("consent", t, n);
                      } else if ("get" === r) {
                        const [t, n, r] = a;
                        e("get", t, n, r);
                      } else if ("set" === r) {
                        const [t] = a;
                        e("set", t);
                      } else e(r, ...a);
                    } catch (o) {
                      Mt.error(o);
                    }
                  })).apply(this, arguments);
                }
                return function (e) {
                  return a.apply(this, arguments);
                };
              })(o, e, t, n)),
              { gtagCore: o, wrappedGtag: window[a] }
            );
          })(hn, fn, gn, vn, "gtag");
          ((bn = e), (yn = t), (wn = !0));
        }
        return (
          (hn[i] = (function (e, t, n, r, i, a, o) {
            return un.apply(this, arguments);
          })(e, fn, gn, t, yn, vn, n)),
          new dn(e)
        );
      }
      function En(
        e = (function (e = Q) {
          const t = te.get(e);
          if (!t && e === Q && u())
            return (function (e, t = {}) {
              let n;
              "object" != typeof t && (t = { name: t });
              const r = Object.assign(
                  { name: Q, automaticDataCollectionEnabled: !1 },
                  t,
                ),
                i = r.name;
              if ("string" != typeof i || !i)
                throw se.create("bad-app-name", { appName: String(i) });
              if ((n || (n = u()), !n)) throw se.create("no-options");
              const a = te.get(i);
              if (a) {
                if (y(n, a.options) && y(r, a.config)) return a;
                throw se.create("duplicate-app", { appName: i });
              }
              const o = new _(i);
              for (const c of re.values()) o.addComponent(c);
              const s = new ce(n, r, o);
              return (te.set(i, s), s);
            })();
          if (!t) throw se.create("no-app", { appName: e });
          return t;
        })(),
      ) {
        const t = oe((e = w(e)), Tt);
        return t.isInitialized()
          ? t.getImmediate()
          : (function (e, t = {}) {
              const n = oe(e, Tt);
              if (n.isInitialized()) {
                const e = n.getImmediate();
                if (y(t, n.getOptions())) return e;
                throw Bt.create("already-initialized");
              }
              return n.initialize({ options: t });
            })(e);
      }
      function Sn(e, t, n, r) {
        ((e = w(e)),
          (function (e, t, n, r, i) {
            return tn.apply(this, arguments);
          })(bn, hn[e.app.options.appId], t, n, r).catch((e) => Mt.error(e)));
      }
      const _n = "@firebase/analytics";
      (ae(
        new I(
          Tt,
          (e, { options: t }) =>
            In(
              e.getProvider("app").getImmediate(),
              e.getProvider("installations-internal").getImmediate(),
              t,
            ),
          "PUBLIC",
        ),
      ),
        ae(
          new I(
            "analytics-internal",
            function (e) {
              try {
                const t = e.getProvider(Tt).getImmediate();
                return { logEvent: (e, n, r) => Sn(t, e, n, r) };
              } catch (t) {
                throw Bt.create("interop-component-reg-failed", { reason: t });
              }
            },
            "PRIVATE",
          ),
        ),
        le(_n, "0.10.8"),
        le(_n, "0.10.8", "esm2017"));
      class Cn extends i.WebPlugin {
        getAppInstanceId() {
          var e = this;
          return (0, r.Z)(function* () {
            throw e.unimplemented("Not implemented on web.");
          })();
        }
        setUserId(e) {
          return (0, r.Z)(function* () {
            !(function (e, t, n) {
              ((e = w(e)),
                (function (e, t, n, r) {
                  return nn.apply(this, arguments);
                })(bn, hn[e.app.options.appId], t, n).catch((e) =>
                  Mt.error(e),
                ));
            })(En(), e.userId || "");
          })();
        }
        setUserProperty(e) {
          return (0, r.Z)(function* () {
            !(function (e, t, n) {
              ((e = w(e)),
                (function (e, t, n, r) {
                  return rn.apply(this, arguments);
                })(bn, hn[e.app.options.appId], t, n).catch((e) =>
                  Mt.error(e),
                ));
            })(En(), { [e.key]: e.value });
          })();
        }
        setCurrentScreen(e) {
          return (0, r.Z)(function* () {
            Sn(En(), "screen_view", {
              firebase_screen: e.screenName || void 0,
              firebase_screen_class: e.screenClassOverride || void 0,
            });
          })();
        }
        logEvent(e) {
          return (0, r.Z)(function* () {
            Sn(En(), e.name, e.params);
          })();
        }
        setSessionTimeoutDuration(e) {
          var t = this;
          return (0, r.Z)(function* () {
            throw t.unimplemented("Not implemented on web.");
          })();
        }
        setEnabled(e) {
          return (0, r.Z)(function* () {
            !(function (e, t) {
              ((e = w(e)),
                (function (e, t) {
                  return an.apply(this, arguments);
                })(hn[e.app.options.appId], t).catch((e) => Mt.error(e)));
            })(En(), e.enabled);
          })();
        }
        isEnabled() {
          return (0, r.Z)(function* () {
            return { enabled: !0 === window["ga-disable-analyticsId"] };
          })();
        }
        resetAnalyticsData() {
          var e = this;
          return (0, r.Z)(function* () {
            throw e.unimplemented("Not implemented on web.");
          })();
        }
      }
    },
  },
]);
