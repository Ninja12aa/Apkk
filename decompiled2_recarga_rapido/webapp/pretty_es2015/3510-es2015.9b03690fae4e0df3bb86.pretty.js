"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [3510, 6782],
  {
    46782: function (t, n, e) {
      e.d(n, {
        R: function () {
          return i;
        },
      });
      var o = e(85345);
      function i(t) {
        return (n) => n.lift(new c(t));
      }
      class c {
        constructor(t) {
          this.notifier = t;
        }
        call(t, n) {
          const e = new a(t),
            i = (0, o.ft)(this.notifier, new o.IY(e));
          return i && !e.seenValue ? (e.add(i), n.subscribe(e)) : e;
        }
      }
      class a extends o.Ds {
        constructor(t) {
          (super(t), (this.seenValue = !1));
        }
        notifyNext() {
          ((this.seenValue = !0), this.complete());
        }
        notifyComplete() {}
      }
    },
    14005: function (t, n, e) {
      e.d(n, {
        M: function () {
          return i;
        },
      });
      var o = e(88720);
      let i = (() => {
        class t {
          constructor(t) {
            ((this.host = t),
              (this.currentLen = 0),
              (this.totalLen = -1),
              (this.searchActive = !1),
              (this.observer = null),
              (this.isFiring = !1),
              (this.isIntersecting = !1),
              (this.lastCurrentLen = 0));
          }
          ngAfterViewInit() {
            ((this.lastCurrentLen = this.currentLen),
              "undefined" != typeof IntersectionObserver &&
                ((this.observer = new IntersectionObserver(
                  (t) => {
                    const n = t[0];
                    !n ||
                      ((this.isIntersecting = n.isIntersecting),
                      n.isIntersecting && this.dispatchIfEligible());
                  },
                  { rootMargin: "400px 0px 400px 0px" },
                )),
                this.observer.observe(this.host.nativeElement)));
          }
          dispatchIfEligible() {
            const t = this.host && this.host.nativeElement;
            !t ||
              t.disabled ||
              this.isFiring ||
              this.searchActive ||
              (this.totalLen >= 0 && this.currentLen >= this.totalLen) ||
              t.dispatchEvent(new CustomEvent("ionInfinite", { bubbles: !1 }));
          }
          onIonInfinite(t) {
            if (this.isFiring) {
              t.stopImmediatePropagation();
              const e = this.host && this.host.nativeElement;
              if (e && "function" == typeof e.complete)
                try {
                  e.complete();
                } catch (n) {}
            } else
              ((this.isFiring = !0),
                clearTimeout(this.safetyTimer),
                (this.safetyTimer = setTimeout(() => {
                  this.isFiring = !1;
                }, 8e3)));
          }
          ngOnChanges() {
            const t = this.host && this.host.nativeElement;
            t &&
              ((t.disabled =
                this.searchActive ||
                (this.totalLen >= 0 && this.currentLen >= this.totalLen)),
              this.currentLen > this.lastCurrentLen &&
                ((this.isFiring = !1),
                clearTimeout(this.safetyTimer),
                this.isIntersecting &&
                  (clearTimeout(this.followupTimer),
                  (this.followupTimer = setTimeout(
                    () => this.dispatchIfEligible(),
                    60,
                  )))),
              (this.lastCurrentLen = this.currentLen));
          }
          ngOnDestroy() {
            (this.observer &&
              (this.observer.disconnect(), (this.observer = null)),
              clearTimeout(this.safetyTimer),
              clearTimeout(this.followupTimer));
          }
        }
        return (
          (t.ɵfac = function (n) {
            return new (n || t)(o.Y36(o.SBq));
          }),
          (t.ɵdir = o.lG2({
            type: t,
            selectors: [["ion-infinite-scroll", "rrInfiniteScrollGuard", ""]],
            hostBindings: function (t, n) {
              1 & t &&
                o.NdJ("ionInfinite", function (t) {
                  return n.onIonInfinite(t);
                });
            },
            inputs: {
              currentLen: "currentLen",
              totalLen: "totalLen",
              searchActive: "searchActive",
            },
            features: [o.TTD],
          })),
          t
        );
      })();
    },
    38378: function (t, n, e) {
      e.d(n, {
        l: function () {
          return i;
        },
      });
      var o = e(88720);
      let i = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = o.oAB({ type: t })),
          (t.ɵinj = o.cJS({})),
          t
        );
      })();
    },
    99656: function (t, n, e) {
      e.d(n, {
        W: function () {
          return i;
        },
      });
      var o = e(88720);
      let i = (() => {
        class t {
          transform(t) {
            return t
              ? t
                  .toUpperCase()
                  .replace(/./g, (t) =>
                    String.fromCodePoint(127397 + t.charCodeAt(0)),
                  )
              : "";
          }
        }
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵpipe = o.Yjl({ name: "flagEmoji", type: t, pure: !0 })),
          t
        );
      })();
    },
    69930: function (t, n, e) {
      e.d(n, {
        r: function () {
          return i;
        },
      });
      var o = e(88720);
      let i = (() => {
        class t {
          transform(t) {
            return (
              t &&
              t
                .toString()
                .toLowerCase()
                .replace(/\b\p{L}/gu, (t) => t.toUpperCase())
            );
          }
        }
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵpipe = o.Yjl({ name: "titleCase", type: t, pure: !0 })),
          t
        );
      })();
    },
    67208: function (t, n, e) {
      e.d(n, {
        g: function () {
          return _;
        },
      });
      var o = e(88720),
        i = e(38583),
        c = e(94490),
        a = e(5469),
        s = e(69930);
      function r(t, n) {
        if (1 & t) {
          const t = o.EpF();
          (o.TgZ(0, "button", 7),
            o.NdJ("click", function () {
              return (o.CHM(t), o.oxw(3).clearTap.emit());
            }),
            o._uU(1),
            o.ALo(2, "translate"),
            o.qZA());
        }
        2 & t &&
          (o.xp6(1),
          o.hij(
            " ",
            o.lcZ(2, 1, "cell_topup_page.recent_contacts_clear"),
            " ",
          ));
      }
      function l(t, n) {
        if (
          (1 & t &&
            (o.ynx(0),
            o.TgZ(1, "p", 5),
            o._uU(2),
            o.ALo(3, "translate"),
            o.qZA(),
            o.YNc(4, r, 3, 3, "button", 6),
            o.BQk()),
          2 & t)
        ) {
          const t = o.oxw(2);
          (o.xp6(2),
            o.Oqu(o.lcZ(3, 2, t.labelKey)),
            o.xp6(2),
            o.Q6J("ngIf", t.showClear && t.contacts.length));
        }
      }
      function g(t, n) {
        1 & t && o._UZ(0, "span", 10);
      }
      function h(t, n) {
        if (
          (1 & t &&
            (o.ynx(0),
            o._UZ(1, "span", 8),
            o.YNc(2, g, 1, 0, "span", 9),
            o.BQk()),
          2 & t)
        ) {
          const t = o.oxw(2);
          (o.xp6(2), o.Q6J("ngIf", t.showClear));
        }
      }
      function p(t, n) {
        1 & t &&
          (o.TgZ(0, "div", 12),
          o._UZ(1, "div", 13),
          o.TgZ(2, "span", 14),
          o._UZ(3, "span", 15),
          o.qZA(),
          o.qZA());
      }
      function d(t, n) {
        if (
          (1 & t && (o.ynx(0), o.YNc(1, p, 4, 0, "div", 11), o.BQk()), 2 & t)
        ) {
          const t = o.oxw(2);
          (o.xp6(1), o.Q6J("ngForOf", t.skeletonArray));
        }
      }
      function f(t, n) {
        1 & t && (o.TgZ(0, "div", 22), o._UZ(1, "ion-icon", 23), o.qZA());
      }
      const m = function (t, n) {
        return { isOnCart: t, "is-loading": n };
      };
      function u(t, n) {
        if (1 & t) {
          const t = o.EpF();
          (o.TgZ(0, "div", 17),
            o.NdJ("click", function () {
              const n = o.CHM(t).$implicit;
              return o.oxw(3).contactTap.emit(n);
            }),
            o.TgZ(1, "div", 18),
            o.TgZ(2, "span", 19),
            o._uU(3),
            o.qZA(),
            o.YNc(4, f, 2, 0, "div", 20),
            o.qZA(),
            o.TgZ(5, "span", 14),
            o.TgZ(6, "span", 21),
            o._uU(7),
            o.ALo(8, "titleCase"),
            o.qZA(),
            o.qZA(),
            o.qZA());
        }
        if (2 & t) {
          const t = n.$implicit,
            e = n.index,
            i = o.oxw(3);
          (o.xp6(1),
            o.Q6J(
              "ngClass",
              o.WLB(6, m, null == t ? null : t.isOnCart, i.isLoading(t)),
            ),
            o.xp6(2),
            o.Oqu(i.initials[e]),
            o.xp6(1),
            o.Q6J("ngIf", null == t ? null : t.isOnCart),
            o.xp6(3),
            o.Oqu(o.lcZ(8, 4, t.name || t.contact_name)));
        }
      }
      function x(t, n) {
        if (
          (1 & t && (o.ynx(0), o.YNc(1, u, 9, 9, "div", 16), o.BQk()), 2 & t)
        ) {
          const t = o.oxw(2);
          (o.xp6(1), o.Q6J("ngForOf", t.contacts));
        }
      }
      function C(t, n) {
        if (
          (1 & t &&
            (o.TgZ(0, "div", 1),
            o.TgZ(1, "div", 2),
            o.YNc(2, l, 5, 4, "ng-container", 3),
            o.YNc(3, h, 3, 1, "ng-container", 3),
            o.qZA(),
            o.TgZ(4, "div", 4),
            o.YNc(5, d, 2, 1, "ng-container", 3),
            o.YNc(6, x, 2, 1, "ng-container", 3),
            o.qZA(),
            o.qZA()),
          2 & t)
        ) {
          const t = o.oxw();
          (o.xp6(2),
            o.Q6J("ngIf", !t.loading),
            o.xp6(1),
            o.Q6J("ngIf", t.loading),
            o.xp6(2),
            o.Q6J("ngIf", t.loading),
            o.xp6(1),
            o.Q6J("ngIf", !t.loading));
        }
      }
      let _ = (() => {
        class t {
          constructor() {
            ((this.contacts = []),
              (this.loadingContact = null),
              (this.loadingKey = "phone_number"),
              (this.labelKey = "cell_topup_page.recent_contacts"),
              (this.loading = !1),
              (this.skeletonCount = 0),
              (this.showClear = !1),
              (this.contactTap = new o.vpe()),
              (this.clearTap = new o.vpe()),
              (this.initials = []));
          }
          ngOnChanges(t) {
            t.contacts &&
              (this.initials = this.computeUniqueInitials(this.contacts || []));
          }
          get skeletonArray() {
            return Array(this.skeletonCount).fill(0);
          }
          isLoading(t) {
            return (
              this.loadingContact &&
              this.loadingContact[this.loadingKey] === t[this.loadingKey]
            );
          }
          computeUniqueInitials(t) {
            const n = new Set(),
              e = [];
            for (const o of t) e.push(this.pickUniqueInitials(o, n));
            return e;
          }
          pickUniqueInitials(t, n) {
            const e = (
              (null == t ? void 0 : t.name) ||
              (null == t ? void 0 : t.contact_name) ||
              ""
            )
              .toString()
              .trim();
            if (!e) {
              const t = this.disambiguateFallback("?", n);
              return (n.add(t), t);
            }
            const o = e.replace(/<[^>]*>/g, "").trim(),
              i = o.split(/\s+/).filter(Boolean),
              c = i[0].charAt(0).toUpperCase(),
              a =
                1 === i.length
                  ? c
                  : c + i[i.length - 1].charAt(0).toUpperCase();
            if (!n.has(a)) return (n.add(a), a);
            const s = o
              .toUpperCase()
              .split("")
              .filter((t) => /[A-Z\xc1\xc9\xcd\xd3\xda\xdc\xd1]/.test(t));
            for (let l = 1; l < s.length; l++) {
              const t = c + s[l];
              if (!n.has(t)) return (n.add(t), t);
            }
            const r = this.disambiguateFallback(c, n);
            return (n.add(r), r);
          }
          disambiguateFallback(t, n) {
            let e = 2;
            for (; n.has(t + e); ) e++;
            return t + e;
          }
        }
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵcmp = o.Xpm({
            type: t,
            selectors: [["app-recent-contacts-slider"]],
            inputs: {
              contacts: "contacts",
              loadingContact: "loadingContact",
              loadingKey: "loadingKey",
              labelKey: "labelKey",
              loading: "loading",
              skeletonCount: "skeletonCount",
              showClear: "showClear",
            },
            outputs: { contactTap: "contactTap", clearTap: "clearTap" },
            features: [o.TTD],
            decls: 1,
            vars: 1,
            consts: [
              ["class", "recent-contacts-section", 4, "ngIf"],
              [1, "recent-contacts-section"],
              [1, "recent-header"],
              [4, "ngIf"],
              [1, "recent-contacts-slider"],
              [1, "recent-label"],
              ["class", "clear-btn", 3, "click", 4, "ngIf"],
              [1, "clear-btn", 3, "click"],
              [1, "skeleton-text", "skeleton-header-label"],
              ["class", "skeleton-text skeleton-header-clear", 4, "ngIf"],
              [1, "skeleton-text", "skeleton-header-clear"],
              ["class", "recent-contact-chip", 4, "ngFor", "ngForOf"],
              [1, "recent-contact-chip"],
              [1, "chip-avatar", "skeleton-avatar"],
              [1, "chip-info"],
              [1, "skeleton-text", "skeleton-name"],
              [
                "class",
                "recent-contact-chip",
                3,
                "click",
                4,
                "ngFor",
                "ngForOf",
              ],
              [1, "recent-contact-chip", 3, "click"],
              [1, "chip-avatar", 3, "ngClass"],
              [1, "chip-avatar-initials"],
              ["class", "cart-overlay", 4, "ngIf"],
              [1, "chip-name"],
              [1, "cart-overlay"],
              ["name", "checkmark-outline"],
            ],
            template: function (t, n) {
              (1 & t && o.YNc(0, C, 7, 4, "div", 0),
                2 & t &&
                  o.Q6J(
                    "ngIf",
                    (n.loading && n.skeletonCount > 0) || n.contacts.length,
                  ));
            },
            directives: [i.O5, i.sg, i.mk, c.gu],
            pipes: [a.X$, s.r],
            styles: [
              '.recent-contacts-section[_ngcontent-%COMP%]{padding:5px 0}.recent-contacts-section[_ngcontent-%COMP%]   .recent-header[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:space-between;margin-bottom:10px}.recent-contacts-section[_ngcontent-%COMP%]   .recent-label[_ngcontent-%COMP%]{font-size:14px;font-weight:600;color:#0f1728;margin:0 0 0 2px;text-transform:none;letter-spacing:-.1px}.recent-contacts-section[_ngcontent-%COMP%]   .clear-btn[_ngcontent-%COMP%]{background:none;border:none;padding:0;font-size:11px;font-weight:600;color:#6466e9;cursor:pointer;-webkit-tap-highlight-color:transparent}.recent-contacts-section[_ngcontent-%COMP%]   .recent-contacts-slider[_ngcontent-%COMP%]{display:flex;overflow-x:auto;grid-gap:14px;gap:14px;padding-bottom:4px;scrollbar-width:none;-webkit-overflow-scrolling:touch}.recent-contacts-section[_ngcontent-%COMP%]   .recent-contacts-slider[_ngcontent-%COMP%]::-webkit-scrollbar{display:none}.recent-contacts-section[_ngcontent-%COMP%]   .recent-contact-chip[_ngcontent-%COMP%]{padding-top:3px;display:flex;flex-direction:column;align-items:center;min-width:62px;max-width:62px;grid-gap:6px;gap:6px;cursor:pointer;-webkit-tap-highlight-color:transparent}.recent-contacts-section[_ngcontent-%COMP%]   .recent-contact-chip[_ngcontent-%COMP%]   .chip-avatar[_ngcontent-%COMP%]{width:44px;height:44px;border-radius:50%;position:relative;background:#F1F2F6;box-shadow:inset 0 0 0 1px #0f17280a;border:1px solid transparent;display:flex;align-items:center;justify-content:center;flex-shrink:0;transition:transform .15s ease}.recent-contacts-section[_ngcontent-%COMP%]   .recent-contact-chip[_ngcontent-%COMP%]   .chip-avatar[_ngcontent-%COMP%]:active{transform:scale(.95)}.recent-contacts-section[_ngcontent-%COMP%]   .recent-contact-chip[_ngcontent-%COMP%]   .chip-avatar[_ngcontent-%COMP%]   .chip-avatar-initials[_ngcontent-%COMP%]{font-size:15px;font-weight:700;letter-spacing:.3px;color:#1a1d2e;line-height:1;text-transform:uppercase}.recent-contacts-section[_ngcontent-%COMP%]   .recent-contact-chip[_ngcontent-%COMP%]   .chip-avatar.isOnCart[_ngcontent-%COMP%]{border-color:#2da86e29;background:#E4F5EC;background:var(--rr-ds-success-tint, #E4F5EC);box-shadow:inset 0 0 0 1px #2da86e29}.recent-contacts-section[_ngcontent-%COMP%]   .recent-contact-chip[_ngcontent-%COMP%]   .chip-avatar.isOnCart[_ngcontent-%COMP%]   .chip-avatar-initials[_ngcontent-%COMP%]{color:#2da86e;color:var(--rr-ds-success, #2DA86E)}.recent-contacts-section[_ngcontent-%COMP%]   .recent-contact-chip[_ngcontent-%COMP%]   .chip-avatar.is-loading[_ngcontent-%COMP%]{border-color:transparent}.recent-contacts-section[_ngcontent-%COMP%]   .recent-contact-chip[_ngcontent-%COMP%]   .chip-avatar.is-loading[_ngcontent-%COMP%]:before{content:"";position:absolute;inset:-2px;border-radius:50%;border:2px solid transparent;border-top-color:#6466e9;border-right-color:#6466e9;animation:chip-spin .65s linear infinite;pointer-events:none}.recent-contacts-section[_ngcontent-%COMP%]   .recent-contact-chip[_ngcontent-%COMP%]   .chip-avatar[_ngcontent-%COMP%]   .cart-overlay[_ngcontent-%COMP%]{position:absolute;bottom:-3px;right:-3px;width:18px;height:18px;border-radius:50%;background:#2DA86E;background:var(--rr-ds-success, #2DA86E);display:flex;align-items:center;justify-content:center;border:1.5px solid white}.recent-contacts-section[_ngcontent-%COMP%]   .recent-contact-chip[_ngcontent-%COMP%]   .chip-avatar[_ngcontent-%COMP%]   .cart-overlay[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:11px;color:#fff;--ionicon-stroke-width: 60px}.recent-contacts-section[_ngcontent-%COMP%]   .recent-contact-chip[_ngcontent-%COMP%]   .chip-info[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:center;grid-gap:3px;gap:3px;width:100%;overflow:hidden}.recent-contacts-section[_ngcontent-%COMP%]   .recent-contact-chip[_ngcontent-%COMP%]   .chip-name[_ngcontent-%COMP%]{flex:1;font-size:10px;font-weight:400;opacity:.75;color:var(--ion-color-dark);overflow:hidden;text-overflow:ellipsis;white-space:nowrap;text-align:center}.skeleton-avatar[_ngcontent-%COMP%]{background:linear-gradient(90deg,#eeeeee 25%,#f6f6f6 50%,#eeeeee 75%);background-size:200% 100%;animation:skeleton-shimmer 1.3s ease-in-out infinite;border:none!important;border-radius:50%!important;box-shadow:none!important}.skeleton-text[_ngcontent-%COMP%]{display:block;border-radius:4px;background:linear-gradient(90deg,#e8e8e8 25%,#f4f4f4 50%,#e8e8e8 75%);background-size:200% 100%;animation:skeleton-shimmer 1.3s ease-in-out infinite}.skeleton-text.skeleton-header-label[_ngcontent-%COMP%]{width:56px;height:10px}.skeleton-text.skeleton-header-clear[_ngcontent-%COMP%]{width:32px;height:10px}.skeleton-text.skeleton-name[_ngcontent-%COMP%]{flex:1;height:9px}@keyframes skeleton-shimmer{0%{background-position:200% 0}to{background-position:-200% 0}}@keyframes chip-spin{to{transform:rotate(360deg)}}',
            ],
          })),
          t
        );
      })();
    },
    90367: function (t, n, e) {
      e.d(n, {
        v: function () {
          return r;
        },
      });
      var o = e(38583),
        i = e(94490),
        c = e(5469),
        a = e(22522),
        s = e(88720);
      let r = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = s.oAB({ type: t })),
          (t.ɵinj = s.cJS({ imports: [[o.ez, i.Pc, c.aw, a.D]] })),
          t
        );
      })();
    },
    78749: function (t, n, e) {
      e.d(n, {
        t: function () {
          return h;
        },
      });
      var o = e(88720),
        i = e(94490),
        c = e(38583),
        a = e(5469),
        s = e(99656);
      function r(t, n) {
        1 & t && (o.TgZ(0, "div", 25), o._UZ(1, "ion-icon", 26), o.qZA());
      }
      function l(t, n) {
        1 & t && (o.TgZ(0, "div", 27), o._UZ(1, "ion-icon", 28), o.qZA());
      }
      function g(t, n) {
        if (
          (1 & t &&
            (o.TgZ(0, "div", 15),
            o.TgZ(1, "div", 16),
            o.TgZ(2, "div", 17),
            o._UZ(3, "ion-icon", 18),
            o.qZA(),
            o.qZA(),
            o.TgZ(4, "div", 19),
            o.TgZ(5, "div", 20),
            o.TgZ(6, "span", 21),
            o._uU(7),
            o.ALo(8, "flagEmoji"),
            o.qZA(),
            o.qZA(),
            o.TgZ(9, "div", 22),
            o.TgZ(10, "h3"),
            o._uU(11),
            o.qZA(),
            o.TgZ(12, "p"),
            o._uU(13),
            o.qZA(),
            o.qZA(),
            o.YNc(14, r, 2, 0, "div", 23),
            o.YNc(15, l, 2, 0, "div", 24),
            o.qZA(),
            o.qZA()),
          2 & t)
        ) {
          const t = n.$implicit,
            e = n.index;
          (o.ekj("shm-animated", 0 === e),
            o.xp6(7),
            o.Oqu(o.lcZ(8, 7, t.countryCode)),
            o.xp6(4),
            o.Oqu(t.name),
            o.xp6(2),
            o.Oqu(t.phone),
            o.xp6(1),
            o.Q6J("ngIf", 0 !== e),
            o.xp6(1),
            o.Q6J("ngIf", 0 === e));
        }
      }
      let h = (() => {
        class t {
          constructor(t) {
            ((this.modalCtrl = t),
              (this.fakeContacts = [
                {
                  name: "Mar\xeda Gonz\xe1lez",
                  countryCode: "CU",
                  phone: "+53 x xxxx-xx",
                },
                {
                  name: "Carlos P\xe9rez",
                  countryCode: "CU",
                  phone: "+53 x xxxx-xx",
                },
                {
                  name: "Ana Rodr\xedguez",
                  countryCode: "CU",
                  phone: "+53 x xxxx-xx",
                },
              ]));
          }
          dismiss() {
            this.modalCtrl.dismiss();
          }
        }
        return (
          (t.ɵfac = function (n) {
            return new (n || t)(o.Y36(i.IN));
          }),
          (t.ɵcmp = o.Xpm({
            type: t,
            selectors: [["app-swipe-hint-modal"]],
            inputs: { fakeContacts: "fakeContacts" },
            decls: 21,
            vars: 10,
            consts: [
              ["fullscreen", ""],
              [1, "shm-sheet", "modal-sheet-medium"],
              ["aria-hidden", "true", 1, "sheet-handle"],
              ["aria-label", "Close", 1, "shm-close", 3, "click"],
              ["name", "close-outline"],
              [1, "shm-header"],
              [1, "shm-icon"],
              ["name", "bulb-outline"],
              [1, "shm-title"],
              [1, "shm-desc"],
              [1, "shm-demo"],
              [1, "shm-list"],
              ["class", "shm-row", 3, "shm-animated", 4, "ngFor", "ngForOf"],
              [1, "shm-footer"],
              ["expand", "block", 1, "shm-cta", 3, "click"],
              [1, "shm-row"],
              [1, "shm-row-bg"],
              [1, "shm-trash"],
              ["src", "assets/imgs/trash_action.svg"],
              [1, "shm-row-fg"],
              [1, "shm-avatar"],
              [1, "shm-flag"],
              [1, "shm-info"],
              ["class", "shm-action", 4, "ngIf"],
              ["class", "shm-hand", "aria-hidden", "true", 4, "ngIf"],
              [1, "shm-action"],
              ["src", "assets/imgs/topups_action.svg"],
              ["aria-hidden", "true", 1, "shm-hand"],
              ["name", "hand-left"],
            ],
            template: function (t, n) {
              (1 & t &&
                (o.TgZ(0, "ion-content", 0),
                o.TgZ(1, "div", 1),
                o._UZ(2, "div", 2),
                o.TgZ(3, "button", 3),
                o.NdJ("click", function () {
                  return n.dismiss();
                }),
                o._UZ(4, "ion-icon", 4),
                o.qZA(),
                o.TgZ(5, "div", 5),
                o.TgZ(6, "div", 6),
                o._UZ(7, "ion-icon", 7),
                o.qZA(),
                o.TgZ(8, "h2", 8),
                o._uU(9),
                o.ALo(10, "translate"),
                o.qZA(),
                o.TgZ(11, "p", 9),
                o._uU(12),
                o.ALo(13, "translate"),
                o.qZA(),
                o.qZA(),
                o.TgZ(14, "div", 10),
                o.TgZ(15, "ion-list", 11),
                o.YNc(16, g, 16, 9, "div", 12),
                o.qZA(),
                o.qZA(),
                o.TgZ(17, "div", 13),
                o.TgZ(18, "ion-button", 14),
                o.NdJ("click", function () {
                  return n.dismiss();
                }),
                o._uU(19),
                o.ALo(20, "translate"),
                o.qZA(),
                o.qZA(),
                o.qZA(),
                o.qZA()),
                2 & t &&
                  (o.xp6(9),
                  o.Oqu(o.lcZ(10, 4, "swipe_hint_modal.title")),
                  o.xp6(3),
                  o.Oqu(o.lcZ(13, 6, "swipe_hint_modal.desc")),
                  o.xp6(4),
                  o.Q6J("ngForOf", n.fakeContacts),
                  o.xp6(3),
                  o.hij(" ", o.lcZ(20, 8, "swipe_hint_modal.cta"), " ")));
            },
            directives: [i.W2, i.gu, i.q_, c.sg, i.YG, c.O5],
            pipes: [a.X$, s.W],
            styles: [
              '@charset "UTF-8";.modal-sheet-small[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-small);height:var(--modal-height-small)}.modal-sheet-small[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-small[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-medium[_ngcontent-%COMP%], .shm-sheet[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-medium);height:var(--modal-height-medium)}.modal-sheet-medium[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .shm-sheet[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .shm-sheet[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .shm-sheet[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%], .shm-sheet[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-medium[_ngcontent-%COMP%], .shm-sheet[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-large[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-large);height:var(--modal-height-large)}.modal-sheet-large[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-large[_ngcontent-%COMP%]{padding:10px 18px 0}}.sheet-handle[_ngcontent-%COMP%]{width:44px;height:5px;border-radius:9999px;background:#e3e6ef;margin:4px auto 12px;flex-shrink:0;z-index:3}.acf-close[_ngcontent-%COMP%]{position:absolute;right:12px;top:12px;width:30px;height:30px;border-radius:999px;border:0;background:#f3f4f8;box-shadow:0 2px 6px #0f1f440f;display:grid;place-items:center;z-index:4}.acf-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#5e6d8d}.acf-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:2px 2px 0;flex-shrink:0;margin-bottom:.8em}.acf-header[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#6a6cec;background:#f5f6ff;border-radius:10px;padding:6px}.acf-header[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{margin:0;font-size:16px;font-weight:700;color:#1d1f28}.custom-toolbar-searchbar[_ngcontent-%COMP%]{padding-left:0!important;padding-right:0!important}[_nghost-%COMP%]{--shm-swipe: 88px}ion-content[_ngcontent-%COMP%]{--background: transparent;position:relative}.shm-sheet[_ngcontent-%COMP%]{padding:8px 20px 24px;overflow:hidden}.shm-close[_ngcontent-%COMP%]{position:absolute;top:10px;right:12px;background:transparent;border:0;padding:6px;color:#888;z-index:5}.shm-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:24px}.shm-header[_ngcontent-%COMP%]{text-align:center;padding:4px 8px 12px;flex-shrink:0}.shm-icon[_ngcontent-%COMP%]{width:56px;height:56px;margin:0 auto 10px;border-radius:50%;background:#ff6b00;background:var(--ion-color-primary, #ff6b00);color:#fff;display:flex;align-items:center;justify-content:center}.shm-icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:28px}.shm-title[_ngcontent-%COMP%]{font-size:18px;font-weight:700;margin:0 0 6px;color:#222}.shm-desc[_ngcontent-%COMP%]{font-size:14px;color:#666;margin:0;line-height:1.35}.shm-demo[_ngcontent-%COMP%]{margin:12px 0 8px;border-radius:12px;background:#f7f7f9;padding:6px 0;flex-shrink:0}.shm-list[_ngcontent-%COMP%]{background:transparent;padding:0}.shm-row[_ngcontent-%COMP%]{position:relative;height:64px;overflow:hidden;margin:4px 8px;border-radius:10px;background:#fff}.shm-row-bg[_ngcontent-%COMP%]{position:absolute;inset:0;background:#4a4a4a;display:flex;justify-content:flex-end;align-items:center;padding-right:18px}.shm-trash[_ngcontent-%COMP%]{width:40px;height:40px;border-radius:50%;background:#e53935;display:flex;align-items:center;justify-content:center}.shm-trash[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{color:#fff;font-size:20px}.shm-row-fg[_ngcontent-%COMP%]{position:absolute;inset:0;background:#fff;display:flex;align-items:center;padding:0 12px;transform:translate(0)}.shm-avatar[_ngcontent-%COMP%]{width:40px;height:40px;border-radius:50%;background:#eee;display:flex;align-items:center;justify-content:center;margin-right:12px;flex:0 0 auto}.shm-flag[_ngcontent-%COMP%]{font-size:22px;line-height:1}.shm-info[_ngcontent-%COMP%]{flex:1;min-width:0}.shm-info[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{font-size:15px;font-weight:600;color:#222;margin:0 0 2px;white-space:nowrap;overflow:hidden;text-overflow:ellipsis}.shm-info[_ngcontent-%COMP%]   p[_ngcontent-%COMP%]{font-size:12px;color:#888;margin:0}.shm-action[_ngcontent-%COMP%]{width:34px;height:34px;border-radius:50%;background:#ff6b00;background:var(--ion-color-primary, #ff6b00);display:flex;align-items:center;justify-content:center}.shm-action[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{color:#fff;font-size:18px}.shm-hand[_ngcontent-%COMP%]{position:absolute;right:14px;top:50%;transform:translateY(-50%);color:#ff6b00;color:var(--ion-color-primary, #ff6b00);animation:shm-hand 3s ease-in-out infinite}.shm-hand[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:26px}.shm-animated[_ngcontent-%COMP%]   .shm-row-fg[_ngcontent-%COMP%]{animation:shm-swipe 3s ease-in-out infinite}@keyframes shm-swipe{0%{transform:translate(0)}25%{transform:translate(calc(-1 * var(--shm-swipe)))}70%{transform:translate(calc(-1 * var(--shm-swipe)))}to{transform:translate(0)}}@keyframes shm-hand{0%{transform:translateY(-50%);opacity:1}25%{transform:translate(calc(-1 * var(--shm-swipe)),-50%);opacity:1}70%{transform:translate(calc(-1 * var(--shm-swipe)),-50%);opacity:.85}to{transform:translateY(-50%);opacity:1}}.shm-footer[_ngcontent-%COMP%]{padding:6px 4px 0;flex-shrink:0}.shm-cta[_ngcontent-%COMP%]{--background: var(--ion-color-primary, #ff6b00);--color: #fff;--border-radius: 10px;height:48px;font-weight:600;text-transform:none;letter-spacing:0;font-size:15px}',
            ],
          })),
          t
        );
      })();
    },
  },
]);
