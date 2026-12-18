"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [6995],
  {
    26995: function (t, n, e) {
      (e.r(n),
        e.d(n, {
          EsimCompatibilityModalPageModule: function () {
            return f;
          },
        }));
      var o = e(38583),
        i = e(3679),
        c = e(5469),
        a = e(94490),
        s = e(34481),
        r = e(66071),
        l = e(88720);
      const p = [{ path: "", component: r.G }];
      let d = (() => {
          class t {}
          return (
            (t.ɵfac = function (n) {
              return new (n || t)();
            }),
            (t.ɵmod = l.oAB({ type: t })),
            (t.ɵinj = l.cJS({ imports: [[s.Bz.forChild(p)], s.Bz] })),
            t
          );
        })(),
        g = (() => {
          class t {}
          return (
            (t.ɵfac = function (n) {
              return new (n || t)();
            }),
            (t.ɵmod = l.oAB({ type: t })),
            (t.ɵinj = l.cJS({ imports: [[o.ez, i.u5, c.aw, a.Pc]] })),
            t
          );
        })();
      var m = e(80680),
        h = e(93319);
      let f = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = l.oAB({ type: t })),
          (t.ɵinj = l.cJS({
            imports: [[o.ez, i.u5, i.UX, c.aw, a.Pc, d, g, m.J7, h.UV]],
          })),
          t
        );
      })();
    },
    66071: function (t, n, e) {
      e.d(n, {
        G: function () {
          return R;
        },
      });
      var o = e(97582),
        i = e(88720),
        c = e(94490),
        a = e(61637),
        s = e(48129),
        r = e(38583),
        l = e(3679),
        p = e(5469);
      function d(t, n) {
        if (1 & t) {
          const t = i.EpF();
          (i.TgZ(0, "button", 15),
            i.NdJ("click", function () {
              const n = i.CHM(t).$implicit;
              return (i.oxw().selectedPlatform = n);
            }),
            i._UZ(1, "ion-icon", 16),
            i._uU(2),
            i.qZA());
        }
        if (2 & t) {
          const t = n.$implicit,
            e = i.oxw();
          (i.ekj("active", e.selectedPlatform === t),
            i.xp6(1),
            i.Q6J("name", "ios" === t ? "logo-apple" : "logo-android"),
            i.xp6(1),
            i.hij(" ", "ios" === t ? "iOS" : "Android", " "));
        }
      }
      function g(t, n) {
        (1 & t &&
          (i.TgZ(0, "div", 17),
          i._UZ(1, "ion-spinner", 18),
          i.TgZ(2, "p"),
          i._uU(3),
          i.ALo(4, "translate"),
          i.qZA(),
          i.qZA()),
          2 & t &&
            (i.xp6(3),
            i.Oqu(
              i.lcZ(4, 1, "esim_supported_devices_modal.loading_devices"),
            )));
      }
      function m(t, n) {
        if ((1 & t && (i.TgZ(0, "p"), i._uU(1), i.qZA()), 2 & t)) {
          const t = i.oxw().$implicit;
          (i.xp6(1), i.Oqu(t.notes));
        }
      }
      function h(t, n) {
        if (
          (1 & t &&
            (i.TgZ(0, "ion-item"),
            i.TgZ(1, "ion-label"),
            i.TgZ(2, "h2"),
            i._uU(3),
            i.qZA(),
            i.YNc(4, m, 2, 1, "p", 14),
            i.qZA(),
            i.qZA()),
          2 & t)
        ) {
          const t = n.$implicit;
          (i.xp6(3), i.Oqu(t.name), i.xp6(1), i.Q6J("ngIf", t.notes));
        }
      }
      function f(t, n) {
        if (
          (1 & t && (i.ynx(0), i.YNc(1, h, 5, 2, "ion-item", 23), i.BQk()),
          2 & t)
        ) {
          const t = i.oxw().$implicit,
            n = i.oxw(2);
          (i.xp6(1),
            i.Q6J("ngForOf", t.devices)("ngForTrackBy", n.trackByIndex));
        }
      }
      function u(t, n) {
        if (1 & t) {
          const t = i.EpF();
          (i.TgZ(0, "div", 20),
            i.TgZ(1, "ion-list-header", 21),
            i.NdJ("click", function () {
              const n = i.CHM(t).$implicit;
              return i.oxw(2).toggleBrand(n.brand);
            }),
            i.TgZ(2, "ion-label"),
            i._uU(3),
            i.qZA(),
            i._UZ(4, "ion-icon", 22),
            i.qZA(),
            i.YNc(5, f, 2, 2, "ng-container", 14),
            i.qZA());
        }
        if (2 & t) {
          const t = n.$implicit,
            e = i.oxw(2);
          (i.ekj("collapsed", e.isBrandCollapsed(t.brand)),
            i.xp6(3),
            i.Oqu(t.brand),
            i.xp6(1),
            i.Q6J(
              "name",
              e.isBrandCollapsed(t.brand)
                ? "chevron-down-outline"
                : "chevron-up-outline",
            ),
            i.xp6(1),
            i.Q6J("ngIf", !e.isBrandCollapsed(t.brand)));
        }
      }
      function x(t, n) {
        (1 & t &&
          (i.TgZ(0, "ion-item"),
          i.TgZ(1, "ion-label", 24),
          i.TgZ(2, "p"),
          i._uU(3),
          i.ALo(4, "translate"),
          i.qZA(),
          i.qZA(),
          i.qZA()),
          2 & t &&
            (i.xp6(3),
            i.Oqu(
              i.lcZ(4, 1, "esim_supported_devices_modal.no_devices_found"),
            )));
      }
      function _(t, n) {
        if (
          (1 & t &&
            (i.TgZ(0, "ion-list"),
            i.YNc(1, u, 6, 5, "div", 19),
            i.YNc(2, x, 5, 3, "ion-item", 14),
            i.qZA()),
          2 & t)
        ) {
          const t = i.oxw();
          (i.xp6(1),
            i.Q6J("ngForOf", t.filteredDevices)("ngForTrackBy", t.trackByFn),
            i.xp6(1),
            i.Q6J(
              "ngIf",
              0 === t.filteredDevices.length && t.supportedDevices,
            ));
        }
      }
      let O = (() => {
        class t {
          constructor(t, n, e, o) {
            ((this.modalCtrl = t),
              (this.eSimService = n),
              (this._analyticsService = e),
              (this.cdr = o),
              (this.supportedDevices = null),
              (this.selectedPlatform = "ios"),
              (this.platforms = ["ios", "android"]),
              (this.search = ""),
              (this.collapsedBrands = { ios: new Set(), android: new Set() }));
          }
          ngOnInit() {
            (this.loadSupportedDevices(),
              this.platforms.includes(this.selectedPlatform) ||
                (this.selectedPlatform = "ios"));
          }
          ionViewDidEnter() {
            this._analyticsService.logFirebaseEvent(
              this._analyticsService.CUSTOM_EVENTS
                .RR_ESIM_SUPPORTED_DEVICES_MODAL_OPEN,
            );
          }
          loadSupportedDevices() {
            this.eSimService.getSupportedEsimDevices().subscribe(
              (t) => {
                ((this.supportedDevices = t), this.cdr.markForCheck());
              },
              (t) => {
                (console.error("Error loading supported devices:", t),
                  (this.supportedDevices = { ios: [], android: [] }),
                  this.cdr.markForCheck());
              },
            );
          }
          get filteredDevices() {
            if (
              !this.supportedDevices ||
              !this.supportedDevices[this.selectedPlatform]
            )
              return [];
            const t = this.supportedDevices[this.selectedPlatform],
              n = this.normalize(this.search);
            if (!Array.isArray(t)) return [];
            const e = [];
            return (
              t.forEach((t) => {
                const o = (null == t ? void 0 : t.brand) || "",
                  i = null == t ? void 0 : t.devices,
                  c = null == t ? void 0 : t.brand_notes;
                if (Array.isArray(i)) {
                  const t = i.filter(
                    (t) =>
                      this.normalize(o).includes(n) ||
                      this.normalize(
                        (null == t ? void 0 : t.name) || "",
                      ).includes(n),
                  );
                  t.length > 0 &&
                    e.push({ brand: o, devices: t, brand_notes: c });
                }
              }),
              e
            );
          }
          normalize(t) {
            return (t || "")
              .toLowerCase()
              .normalize("NFD")
              .replace(/\p{Diacritic}/gu, "");
          }
          trackByIndex(t) {
            return t;
          }
          trackByFn(t, n) {
            return (
              (null == n ? void 0 : n.brand) || (null == n ? void 0 : n.id) || t
            );
          }
          isBrandCollapsed(t) {
            var n;
            return (
              !(this.search && this.search.trim().length > 0) &&
              ((null === (n = this.collapsedBrands[this.selectedPlatform]) ||
              void 0 === n
                ? void 0
                : n.has(t)) ||
                !1)
            );
          }
          toggleBrand(t) {
            const n = this.collapsedBrands[this.selectedPlatform] || new Set();
            (n.has(t) ? n.delete(t) : n.add(t),
              (this.collapsedBrands[this.selectedPlatform] = n),
              this.cdr.markForCheck());
          }
          dismiss() {
            this.modalCtrl.dismiss();
          }
        }
        return (
          (t.ɵfac = function (n) {
            return new (n || t)(
              i.Y36(c.IN),
              i.Y36(a.R),
              i.Y36(s.y),
              i.Y36(i.sBO),
            );
          }),
          (t.ɵcmp = i.Xpm({
            type: t,
            selectors: [["app-esim-supported-devices"]],
            inputs: { selectedPlatform: "selectedPlatform" },
            decls: 19,
            vars: 13,
            consts: [
              ["fullscreen", ""],
              [1, "esim-devices-sheet", "modal-sheet-large"],
              ["aria-hidden", "true", 1, "sheet-handle"],
              ["type", "button", 1, "acf-close", 3, "click"],
              ["name", "close-outline"],
              [1, "acf-header"],
              ["name", "phone-portrait-outline", "aria-hidden", "true"],
              [1, "rr-segmented"],
              [
                "type",
                "button",
                "class",
                "rr-seg-item",
                3,
                "active",
                "click",
                4,
                "ngFor",
                "ngForOf",
                "ngForTrackBy",
              ],
              [1, "custom-toolbar-searchbar"],
              [
                "debounce",
                "120",
                "showClearButton",
                "always",
                1,
                "custom-searchbar",
                3,
                "ngModel",
                "placeholder",
                "ngModelChange",
              ],
              [1, "acf-scroll"],
              [1, "acf-body"],
              ["class", "loading-container", 4, "ngIf"],
              [4, "ngIf"],
              ["type", "button", 1, "rr-seg-item", 3, "click"],
              [3, "name"],
              [1, "loading-container"],
              ["name", "crescent"],
              [
                "class",
                "brand-group",
                3,
                "collapsed",
                4,
                "ngFor",
                "ngForOf",
                "ngForTrackBy",
              ],
              [1, "brand-group"],
              [1, "brand-header", 3, "click"],
              ["aria-hidden", "true", 1, "brand-chevron", 3, "name"],
              [4, "ngFor", "ngForOf", "ngForTrackBy"],
              [1, "ion-text-center"],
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
                i.TgZ(5, "div", 5),
                i._UZ(6, "ion-icon", 6),
                i.TgZ(7, "h3"),
                i._uU(8),
                i.ALo(9, "translate"),
                i.qZA(),
                i.qZA(),
                i.TgZ(10, "div", 7),
                i.YNc(11, d, 3, 4, "button", 8),
                i.qZA(),
                i.TgZ(12, "div", 9),
                i.TgZ(13, "ion-searchbar", 10),
                i.NdJ("ngModelChange", function (t) {
                  return (n.search = t);
                }),
                i.ALo(14, "translate"),
                i.qZA(),
                i.qZA(),
                i.TgZ(15, "div", 11),
                i.TgZ(16, "div", 12),
                i.YNc(17, g, 5, 3, "div", 13),
                i.YNc(18, _, 3, 3, "ion-list", 14),
                i.qZA(),
                i.qZA(),
                i.qZA(),
                i.qZA()),
                2 & t &&
                  (i.xp6(8),
                  i.Oqu(
                    i.lcZ(
                      9,
                      9,
                      "esim_supported_devices_modal.supported_devices_title",
                    ),
                  ),
                  i.xp6(2),
                  i.Udp(
                    "--seg-x",
                    "android" === n.selectedPlatform ? "100%" : "0%",
                  ),
                  i.xp6(1),
                  i.Q6J("ngForOf", n.platforms)("ngForTrackBy", n.trackByIndex),
                  i.xp6(2),
                  i.Q6J("ngModel", n.search)(
                    "placeholder",
                    i.lcZ(
                      14,
                      11,
                      "esim_supported_devices_modal.search_device_placeholder",
                    ),
                  ),
                  i.xp6(4),
                  i.Q6J("ngIf", !n.supportedDevices),
                  i.xp6(1),
                  i.Q6J("ngIf", n.supportedDevices)));
            },
            directives: [
              c.W2,
              c.gu,
              r.sg,
              c.VI,
              c.j9,
              l.JJ,
              l.On,
              r.O5,
              c.PQ,
              c.q_,
              c.yh,
              c.Q$,
              c.Ie,
            ],
            pipes: [p.X$],
            styles: [
              '@charset "UTF-8";.modal-sheet-small[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-small);height:var(--modal-height-small)}.modal-sheet-small[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-small[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-medium[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-medium);height:var(--modal-height-medium)}.modal-sheet-medium[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-medium[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-large[_ngcontent-%COMP%], .esim-devices-sheet[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-large);height:var(--modal-height-large)}.modal-sheet-large[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .esim-devices-sheet[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .esim-devices-sheet[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .esim-devices-sheet[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%], .esim-devices-sheet[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-large[_ngcontent-%COMP%], .esim-devices-sheet[_ngcontent-%COMP%]{padding:10px 18px 0}}.sheet-handle[_ngcontent-%COMP%]{width:44px;height:5px;border-radius:9999px;background:#e3e6ef;margin:4px auto 12px;flex-shrink:0;z-index:3}.acf-close[_ngcontent-%COMP%]{position:absolute;right:12px;top:12px;width:30px;height:30px;border-radius:999px;border:0;background:#f3f4f8;box-shadow:0 2px 6px #0f1f440f;display:grid;place-items:center;z-index:4}.acf-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#5e6d8d}.acf-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:2px 2px 0;flex-shrink:0;margin-bottom:.8em}.acf-header[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#6a6cec;background:#f5f6ff;border-radius:10px;padding:6px}.acf-header[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{margin:0;font-size:16px;font-weight:700;color:#1d1f28}.custom-toolbar-searchbar[_ngcontent-%COMP%]{padding-left:0!important;padding-right:0!important}ion-content[_ngcontent-%COMP%]{--background: transparent;position:relative}.acf-scroll[_ngcontent-%COMP%]{padding-bottom:0}.acf-body[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:10px;gap:10px;padding:4px 2px 0}.loading-container[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:center;justify-content:center;padding:40px 20px}.loading-container[_ngcontent-%COMP%]   ion-spinner[_ngcontent-%COMP%]{margin-bottom:10px;color:#6a6cec}.loading-container[_ngcontent-%COMP%]   p[_ngcontent-%COMP%]{color:#5e6d8d;font-size:14px}ion-list[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;background:transparent!important;margin:0}ion-list-header[_ngcontent-%COMP%]{--background: #f8f9ff;--color: #1d1f28;font-weight:700;font-size:16px;margin-top:10px;border-radius:8px}.brand-header[_ngcontent-%COMP%]{cursor:pointer;display:flex;align-items:center;justify-content:space-between;padding-right:12px;transition:background-color .15s ease}.brand-header[_ngcontent-%COMP%]:active{--background: #eef0ff}.brand-header[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]{flex:1}.brand-header[_ngcontent-%COMP%]   .brand-chevron[_ngcontent-%COMP%]{font-size:18px;color:#5e6d8d;flex-shrink:0;margin-left:8px;transition:transform .2s ease}.brand-group.collapsed[_ngcontent-%COMP%]   .brand-header[_ngcontent-%COMP%]{margin-bottom:0}ion-item[_ngcontent-%COMP%]{--background: transparent !important;--inner-border-width: 0;--border-color: transparent !important}ion-item[_ngcontent-%COMP%]   h2[_ngcontent-%COMP%]{font-weight:400;font-size:15px;color:#1d1f28}ion-item[_ngcontent-%COMP%]   p[_ngcontent-%COMP%]{font-size:11px;color:#5e6d8d;white-space:normal;line-height:15px}ion-item[_ngcontent-%COMP%]::part(native){border-bottom:1px solid #E1E5F5}.brand-notes-item[_ngcontent-%COMP%]{--min-height: auto;--padding-top: 8px;--padding-bottom: 8px;font-style:italic;opacity:.8}.brand-notes[_ngcontent-%COMP%]{font-size:13px;white-space:normal}.rr-segmented[_ngcontent-%COMP%]{margin-bottom:10px}',
            ],
            changeDetection: 0,
          })),
          t
        );
      })();
      var b = e(39075);
      function C(t, n) {
        if (1 & t) {
          const t = i.EpF();
          (i.TgZ(0, "button", 14),
            i.NdJ("click", function () {
              const n = i.CHM(t).$implicit;
              return (i.oxw().selectedPlatform = n);
            }),
            i._UZ(1, "ion-icon", 15),
            i._uU(2),
            i.qZA());
        }
        if (2 & t) {
          const t = n.$implicit,
            e = i.oxw();
          (i.ekj("active", e.selectedPlatform === t),
            i.xp6(1),
            i.Q6J("name", "ios" === t ? "logo-apple" : "logo-android"),
            i.xp6(1),
            i.hij(" ", "ios" === t ? "iOS" : "Android", " "));
        }
      }
      function P(t, n) {
        if ((1 & t && (i.TgZ(0, "div", 25), i._uU(1), i.qZA()), 2 & t)) {
          const t = i.oxw(2).$implicit;
          (i.xp6(1), i.Oqu(t.number));
        }
      }
      function Z(t, n) {
        if ((1 & t && (i.TgZ(0, "h2", 26), i._uU(1), i.qZA()), 2 & t)) {
          const t = i.oxw(2).$implicit;
          (i.xp6(1), i.Oqu(t.title));
        }
      }
      function M(t, n) {
        if (
          (1 & t &&
            (i.TgZ(0, "div", 22),
            i.YNc(1, P, 2, 1, "div", 23),
            i.YNc(2, Z, 2, 1, "h2", 24),
            i.qZA()),
          2 & t)
        ) {
          const t = i.oxw().$implicit;
          (i.xp6(1), i.Q6J("ngIf", t.number), i.xp6(1), i.Q6J("ngIf", t.title));
        }
      }
      function v(t, n) {
        if ((1 & t && i._UZ(0, "p", 31), 2 & t)) {
          const t = i.oxw().$implicit,
            n = i.oxw(4);
          i.Q6J("innerHTML", n.safeHtml(t.html), i.oJD);
        }
      }
      function k(t, n) {
        if ((1 & t && (i.TgZ(0, "div", 32), i._uU(1), i.qZA()), 2 & t)) {
          const t = i.oxw().$implicit;
          (i.xp6(1), i.Oqu(t.value));
        }
      }
      function y(t, n) {
        if (
          (1 & t &&
            (i.TgZ(0, "div", 33),
            i._UZ(1, "ion-icon", 34),
            i.TgZ(2, "span"),
            i._uU(3),
            i.qZA(),
            i.qZA()),
          2 & t)
        ) {
          const t = i.oxw().$implicit;
          (i.ekj("step-chip--success", "success" === t.variant)(
            "step-chip--warn",
            "warn" === t.variant,
          ),
            i.xp6(1),
            i.Q6J(
              "name",
              "success" === t.variant
                ? "checkmark-circle-outline"
                : "alert-circle-outline",
            ),
            i.xp6(2),
            i.Oqu(t.text));
        }
      }
      function w(t, n) {
        if (
          (1 & t &&
            (i.ynx(0),
            i.YNc(1, v, 1, 1, "p", 28),
            i.YNc(2, k, 2, 1, "div", 29),
            i.YNc(3, y, 4, 6, "div", 30),
            i.BQk()),
          2 & t)
        ) {
          const t = n.$implicit;
          (i.xp6(1),
            i.Q6J("ngIf", "text" === t.type),
            i.xp6(1),
            i.Q6J("ngIf", "code_pill" === t.type),
            i.xp6(1),
            i.Q6J("ngIf", "chip" === t.type));
        }
      }
      function A(t, n) {
        if (
          (1 & t &&
            (i.TgZ(0, "div", 27),
            i.YNc(1, w, 4, 3, "ng-container", 21),
            i.qZA()),
          2 & t)
        ) {
          const t = i.oxw().$implicit,
            n = i.oxw(2);
          (i.xp6(1),
            i.Q6J("ngForOf", t.blocks)("ngForTrackBy", n.trackByIndex));
        }
      }
      function q(t, n) {
        if ((1 & t && (i.TgZ(0, "div", 41), i._uU(1), i.qZA()), 2 & t)) {
          const t = i.oxw(2).ngIf;
          (i.xp6(1), i.Oqu(t.title));
        }
      }
      function T(t, n) {
        if (
          (1 & t &&
            (i.TgZ(0, "div", 42),
            i.TgZ(1, "span", 43),
            i._uU(2),
            i.qZA(),
            i.TgZ(3, "span", 44),
            i._uU(4),
            i.qZA(),
            i.qZA()),
          2 & t)
        ) {
          const t = n.$implicit;
          (i.ekj("highlight", t.highlight),
            i.xp6(2),
            i.Oqu(t.label),
            i.xp6(1),
            i.ekj("success", t.success),
            i.xp6(1),
            i.Oqu(t.value));
        }
      }
      function F(t, n) {
        if ((1 & t && (i.TgZ(0, "div", 45), i._uU(1), i.qZA()), 2 & t)) {
          const t = i.oxw(2).ngIf;
          (i.xp6(1), i.Oqu(t.caption));
        }
      }
      function U(t, n) {
        if (
          (1 & t &&
            (i.TgZ(0, "div", 37),
            i.YNc(1, q, 2, 1, "div", 38),
            i.YNc(2, T, 5, 6, "div", 39),
            i.YNc(3, F, 2, 1, "div", 40),
            i.qZA()),
          2 & t)
        ) {
          const t = i.oxw().ngIf,
            n = i.oxw(3);
          (i.xp6(1),
            i.Q6J("ngIf", t.title),
            i.xp6(1),
            i.Q6J("ngForOf", t.rows)("ngForTrackBy", n.trackByIndex),
            i.xp6(1),
            i.Q6J("ngIf", t.caption));
        }
      }
      function I(t, n) {
        if (
          (1 & t &&
            (i.TgZ(0, "div", 48),
            i._UZ(1, "ion-icon", 49),
            i.TgZ(2, "span"),
            i._uU(3),
            i.qZA(),
            i.qZA()),
          2 & t)
        ) {
          const t = i.oxw(2).ngIf;
          (i.xp6(3), i.Oqu(t.back));
        }
      }
      function J(t, n) {
        if (
          (1 & t &&
            (i.TgZ(0, "div", 42),
            i.TgZ(1, "span", 43),
            i._uU(2),
            i.qZA(),
            i.TgZ(3, "span", 44),
            i._uU(4),
            i.qZA(),
            i.qZA()),
          2 & t)
        ) {
          const t = n.$implicit;
          (i.ekj("highlight", t.highlight),
            i.xp6(2),
            i.Oqu(t.label),
            i.xp6(1),
            i.ekj("success", t.success),
            i.xp6(1),
            i.Oqu(t.value));
        }
      }
      function B(t, n) {
        if (
          (1 & t &&
            (i.TgZ(0, "div", 46),
            i.YNc(1, I, 4, 1, "div", 47),
            i.YNc(2, J, 5, 6, "div", 39),
            i.qZA()),
          2 & t)
        ) {
          const t = i.oxw().ngIf,
            n = i.oxw(3);
          (i.xp6(1),
            i.Q6J("ngIf", t.back),
            i.xp6(1),
            i.Q6J("ngForOf", t.rows)("ngForTrackBy", n.trackByIndex));
        }
      }
      function S(t, n) {
        if (
          (1 & t &&
            (i.ynx(0),
            i.YNc(1, U, 4, 4, "div", 35),
            i.YNc(2, B, 3, 3, "div", 36),
            i.BQk()),
          2 & t)
        ) {
          const t = n.ngIf;
          (i.xp6(1),
            i.Q6J("ngIf", "info_panel" === t.type),
            i.xp6(1),
            i.Q6J("ngIf", "settings_panel" === t.type));
        }
      }
      function E(t, n) {
        if ((1 & t && i._UZ(0, "ion-icon", 34), 2 & t)) {
          const t = i.oxw(2).$implicit;
          i.Q6J("name", t.icon);
        }
      }
      function Q(t, n) {
        if (1 & t) {
          const t = i.EpF();
          (i.TgZ(0, "button", 51),
            i.NdJ("click", function (n) {
              i.CHM(t);
              const e = i.oxw().$implicit;
              return i.oxw(3).runAction(e.action, n);
            }),
            i.YNc(1, E, 1, 1, "ion-icon", 52),
            i._uU(2),
            i.qZA());
        }
        if (2 & t) {
          const t = i.oxw().$implicit;
          (i.xp6(1), i.Q6J("ngIf", t.icon), i.xp6(1), i.hij(" ", t.label, " "));
        }
      }
      function z(t, n) {
        if (
          (1 & t && (i.ynx(0), i.YNc(1, Q, 3, 2, "button", 50), i.BQk()), 2 & t)
        ) {
          const t = n.$implicit;
          (i.xp6(1), i.Q6J("ngIf", "cta" === t.type));
        }
      }
      const N = function () {
        return [];
      };
      function L(t, n) {
        if (
          (1 & t &&
            (i.TgZ(0, "article", 17),
            i.YNc(1, M, 3, 2, "div", 18),
            i.YNc(2, A, 2, 2, "div", 19),
            i.YNc(3, S, 3, 2, "ng-container", 20),
            i.YNc(4, z, 2, 1, "ng-container", 21),
            i.qZA()),
          2 & t)
        ) {
          const t = n.$implicit,
            e = i.oxw(2);
          (i.xp6(1),
            i.Q6J("ngIf", t.number || t.title),
            i.xp6(1),
            i.Q6J("ngIf", null == t.blocks ? null : t.blocks.length),
            i.xp6(1),
            i.Q6J("ngIf", t.mock),
            i.xp6(1),
            i.Q6J("ngForOf", t.blocks || i.DdM(5, N))(
              "ngForTrackBy",
              e.trackByIndex,
            ));
        }
      }
      function Y(t, n) {
        if (
          (1 & t && (i.ynx(0), i.YNc(1, L, 5, 6, "article", 16), i.BQk()),
          2 & t)
        ) {
          const t = i.oxw();
          (i.xp6(1),
            i.Q6J("ngForOf", t.stepsForPlatform)(
              "ngForTrackBy",
              t.trackByIndex,
            ));
        }
      }
      function D(t, n) {
        (1 & t &&
          (i.TgZ(0, "div", 27),
          i._UZ(1, "p", 31),
          i.ALo(2, "translate"),
          i._UZ(3, "p", 31),
          i.ALo(4, "translate"),
          i.TgZ(5, "div", 56),
          i._UZ(6, "ion-icon", 57),
          i.TgZ(7, "span"),
          i._uU(8),
          i.ALo(9, "translate"),
          i.qZA(),
          i.qZA(),
          i.qZA()),
          2 & t &&
            (i.xp6(1),
            i.Q6J(
              "innerHTML",
              i.lcZ(2, 3, "compatibility_modal.step2_ios_desc_prefix"),
              i.oJD,
            ),
            i.xp6(2),
            i.Q6J(
              "innerHTML",
              i.lcZ(4, 5, "compatibility_modal.step2_ios_desc_suffix"),
              i.oJD,
            ),
            i.xp6(5),
            i.Oqu(i.lcZ(9, 7, "compatibility_modal.step2_ios_chip"))));
      }
      function $(t, n) {
        (1 & t &&
          (i.TgZ(0, "div", 27),
          i._UZ(1, "p", 31),
          i.ALo(2, "translate"),
          i._UZ(3, "p", 31),
          i.ALo(4, "translate"),
          i.qZA()),
          2 & t &&
            (i.xp6(1),
            i.Q6J(
              "innerHTML",
              i.lcZ(2, 2, "compatibility_modal.step2_android_desc_prefix"),
              i.oJD,
            ),
            i.xp6(2),
            i.Q6J(
              "innerHTML",
              i.lcZ(4, 4, "compatibility_modal.step2_android_desc_suffix"),
              i.oJD,
            )));
      }
      function H(t, n) {
        (1 & t &&
          (i.TgZ(0, "div", 46),
          i.TgZ(1, "div", 48),
          i._UZ(2, "ion-icon", 58),
          i.TgZ(3, "span"),
          i._uU(4),
          i.ALo(5, "translate"),
          i.qZA(),
          i.qZA(),
          i.TgZ(6, "div", 42),
          i.TgZ(7, "span", 43),
          i._uU(8),
          i.ALo(9, "translate"),
          i.qZA(),
          i.TgZ(10, "span", 44),
          i._uU(11),
          i.ALo(12, "translate"),
          i.qZA(),
          i.qZA(),
          i.TgZ(13, "div", 53),
          i.TgZ(14, "span", 43),
          i._uU(15),
          i.ALo(16, "translate"),
          i.qZA(),
          i.TgZ(17, "span", 59),
          i._uU(18),
          i.ALo(19, "translate"),
          i.qZA(),
          i.qZA(),
          i.TgZ(20, "div", 42),
          i.TgZ(21, "span", 43),
          i._uU(22),
          i.ALo(23, "translate"),
          i.qZA(),
          i.TgZ(24, "span", 44),
          i._uU(25),
          i.ALo(26, "translate"),
          i.qZA(),
          i.qZA(),
          i.TgZ(27, "div", 42),
          i.TgZ(28, "span", 43),
          i._uU(29),
          i.ALo(30, "translate"),
          i.qZA(),
          i.TgZ(31, "span", 44),
          i._uU(32, "35 683720 123456 7"),
          i.qZA(),
          i.qZA(),
          i.qZA()),
          2 & t &&
            (i.xp6(4),
            i.Oqu(i.lcZ(5, 8, "compatibility_modal.step2_mock_back")),
            i.xp6(4),
            i.Oqu(i.lcZ(9, 10, "compatibility_modal.step2_mock_carrier_label")),
            i.xp6(3),
            i.Oqu(
              i.lcZ(12, 12, "compatibility_modal.step2_mock_carrier_value"),
            ),
            i.xp6(4),
            i.Oqu(i.lcZ(16, 14, "compatibility_modal.step2_mock_unlock_label")),
            i.xp6(3),
            i.Oqu(i.lcZ(19, 16, "compatibility_modal.step2_ios_chip")),
            i.xp6(4),
            i.Oqu(
              i.lcZ(23, 18, "compatibility_modal.step2_mock_network_label"),
            ),
            i.xp6(3),
            i.Oqu(
              i.lcZ(26, 20, "compatibility_modal.step2_mock_network_value"),
            ),
            i.xp6(4),
            i.Oqu(i.lcZ(30, 22, "compatibility_modal.step2_mock_imei_label"))));
      }
      function j(t, n) {
        if (1 & t) {
          const t = i.EpF();
          (i.TgZ(0, "article", 17),
            i.TgZ(1, "div", 22),
            i.TgZ(2, "div", 25),
            i._uU(3, "1"),
            i.qZA(),
            i.TgZ(4, "h2", 26),
            i._uU(5),
            i.ALo(6, "translate"),
            i.qZA(),
            i.qZA(),
            i.TgZ(7, "div", 27),
            i._UZ(8, "p", 31),
            i.ALo(9, "translate"),
            i.TgZ(10, "div", 32),
            i._uU(11, "*#06#"),
            i.qZA(),
            i._UZ(12, "p", 31),
            i.ALo(13, "translate"),
            i.qZA(),
            i.TgZ(14, "div", 37),
            i.TgZ(15, "div", 41),
            i._uU(16),
            i.ALo(17, "translate"),
            i.qZA(),
            i.TgZ(18, "div", 42),
            i.TgZ(19, "span", 43),
            i._uU(20),
            i.ALo(21, "translate"),
            i.qZA(),
            i.TgZ(22, "span", 44),
            i._uU(23, "3568 3720 1234 567"),
            i.qZA(),
            i.qZA(),
            i.TgZ(24, "div", 42),
            i.TgZ(25, "span", 43),
            i._uU(26),
            i.ALo(27, "translate"),
            i.qZA(),
            i.TgZ(28, "span", 44),
            i._uU(29, "3568 3720 1234 568"),
            i.qZA(),
            i.qZA(),
            i.TgZ(30, "div", 53),
            i.TgZ(31, "span", 43),
            i._uU(32),
            i.ALo(33, "translate"),
            i.qZA(),
            i.TgZ(34, "span", 44),
            i._uU(35, "8904 9032 0000 0888 2600 0123 4567 890"),
            i.qZA(),
            i.qZA(),
            i.TgZ(36, "div", 45),
            i._uU(37),
            i.ALo(38, "translate"),
            i.qZA(),
            i.qZA(),
            i.TgZ(39, "button", 51),
            i.NdJ("click", function (n) {
              return (i.CHM(t), i.oxw().showSupportedDevices(n));
            }),
            i._UZ(40, "ion-icon", 54),
            i._uU(41),
            i.ALo(42, "translate"),
            i.qZA(),
            i.qZA(),
            i.TgZ(43, "article", 17),
            i.TgZ(44, "div", 22),
            i.TgZ(45, "div", 25),
            i._uU(46, "2"),
            i.qZA(),
            i.TgZ(47, "h2", 26),
            i._uU(48),
            i.ALo(49, "translate"),
            i.qZA(),
            i.qZA(),
            i.YNc(50, D, 10, 9, "div", 19),
            i.YNc(51, $, 5, 6, "div", 19),
            i.YNc(52, H, 33, 24, "div", 36),
            i.qZA(),
            i.TgZ(53, "article", 17),
            i.TgZ(54, "div", 22),
            i.TgZ(55, "div", 25),
            i._uU(56, "3"),
            i.qZA(),
            i.TgZ(57, "h2", 26),
            i._uU(58),
            i.ALo(59, "translate"),
            i.qZA(),
            i.qZA(),
            i.TgZ(60, "div", 27),
            i.TgZ(61, "p", 55),
            i._uU(62),
            i.ALo(63, "translate"),
            i.qZA(),
            i.qZA(),
            i.qZA());
        }
        if (2 & t) {
          const t = i.oxw();
          (i.xp6(5),
            i.Oqu(i.lcZ(6, 15, "compatibility_modal.step1_title")),
            i.xp6(3),
            i.Q6J(
              "innerHTML",
              i.lcZ(9, 17, "compatibility_modal.step1_desc_prefix"),
              i.oJD,
            ),
            i.xp6(4),
            i.Q6J(
              "innerHTML",
              i.lcZ(13, 19, "compatibility_modal.step1_desc_suffix"),
              i.oJD,
            ),
            i.xp6(4),
            i.Oqu(i.lcZ(17, 21, "compatibility_modal.step1_mock_title")),
            i.xp6(4),
            i.Oqu(i.lcZ(21, 23, "compatibility_modal.step1_mock_imei")),
            i.xp6(6),
            i.Oqu(i.lcZ(27, 25, "compatibility_modal.step1_mock_imei2")),
            i.xp6(6),
            i.Oqu(i.lcZ(33, 27, "compatibility_modal.step1_mock_eid")),
            i.xp6(5),
            i.Oqu(i.lcZ(38, 29, "compatibility_modal.step1_mock_caption")),
            i.xp6(4),
            i.hij(
              " ",
              i.lcZ(42, 31, "compatibility_modal.show_supported_devices"),
              " ",
            ),
            i.xp6(7),
            i.Oqu(i.lcZ(49, 33, "compatibility_modal.step2_title")),
            i.xp6(2),
            i.Q6J("ngIf", "ios" === t.selectedPlatform),
            i.xp6(1),
            i.Q6J("ngIf", "android" === t.selectedPlatform),
            i.xp6(1),
            i.Q6J("ngIf", "ios" === t.selectedPlatform),
            i.xp6(6),
            i.Oqu(i.lcZ(59, 35, "compatibility_modal.step3_title")),
            i.xp6(4),
            i.Oqu(i.lcZ(63, 37, "compatibility_modal.step3_desc")));
        }
      }
      let R = (() => {
        class t {
          constructor(t, n, e, o, i, c) {
            ((this.modalCtrl = t),
              (this.platform = n),
              (this.eSimService = e),
              (this._analyticsService = o),
              (this.sanitizer = i),
              (this.cdr = c),
              (this.esimCompatibility = {}),
              (this.selectedPlatform = "ios"),
              (this.platforms = ["ios", "android"]));
          }
          ngOnInit() {
            this.detectPlatform();
          }
          ionViewDidEnter() {
            this._analyticsService.logFirebaseEvent(
              this._analyticsService.CUSTOM_EVENTS
                .RR_ESIM_COMPATIBILITY_MODAL_OPEN,
            );
          }
          detectPlatform() {
            this.platform.is("android")
              ? ((this.selectedPlatform = "android"),
                (this.platforms = ["android", "ios"]))
              : ((this.selectedPlatform = "ios"),
                (this.platforms = ["ios", "android"]));
          }
          get steps() {
            const t = this.esimCompatibility && this.esimCompatibility.steps;
            return t && "object" == typeof t ? t : null;
          }
          get stepsForPlatform() {
            const t = this.steps;
            if (!t) return [];
            const n = t[this.selectedPlatform];
            return Array.isArray(n) ? n : [];
          }
          get hasBackendSteps() {
            return this.stepsForPlatform.length > 0;
          }
          get pageHint() {
            const t =
              this.esimCompatibility && this.esimCompatibility.page_hint;
            return "string" == typeof t && "" !== t.trim() ? t : null;
          }
          trackByIndex(t) {
            return t;
          }
          safeHtml(t) {
            return this.sanitizer.bypassSecurityTrustHtml(t || "");
          }
          runAction(t, n) {
            if ((n && n.stopPropagation(), t)) {
              if ("show_supported_devices" === t)
                return void this.showSupportedDevices(n);
              console.warn("[EsimCompatibilityModal] Unknown action:", t);
            }
          }
          showSupportedDevices(t) {
            return (0, o.mG)(this, void 0, void 0, function* () {
              t && (t.stopPropagation(), t.preventDefault());
              try {
                yield (yield this.modalCtrl.create({
                  component: O,
                  componentProps: { selectedPlatform: this.selectedPlatform },
                  cssClass: "add-card-sheet custom-transparent-modal",
                  backdropDismiss: !0,
                })).present();
              } catch (n) {
                console.error(
                  "[EsimCompatibilityModal] showSupportedDevices failed",
                  n,
                );
              }
            });
          }
          dismiss() {
            this.modalCtrl.dismiss();
          }
        }
        return (
          (t.ɵfac = function (n) {
            return new (n || t)(
              i.Y36(c.IN),
              i.Y36(c.t4),
              i.Y36(a.R),
              i.Y36(s.y),
              i.Y36(b.H7),
              i.Y36(i.sBO),
            );
          }),
          (t.ɵcmp = i.Xpm({
            type: t,
            selectors: [["app-esim-compatibility-modal"]],
            inputs: { esimCompatibility: "esimCompatibility" },
            decls: 19,
            vars: 11,
            consts: [
              ["fullscreen", ""],
              [1, "esim-compatibility-sheet", "modal-sheet-large"],
              ["aria-hidden", "true", 1, "sheet-handle"],
              [1, "acf-close", 3, "click"],
              ["name", "close-outline"],
              [1, "acf-header"],
              [1, "modal-title"],
              [1, "page-hint"],
              [1, "rr-segmented"],
              [
                "type",
                "button",
                "class",
                "rr-seg-item",
                3,
                "active",
                "click",
                4,
                "ngFor",
                "ngForOf",
              ],
              [1, "acf-scroll"],
              [1, "acf-body"],
              [4, "ngIf", "ngIfElse"],
              ["fallbackSteps", ""],
              ["type", "button", 1, "rr-seg-item", 3, "click"],
              [3, "name"],
              ["class", "step-card", 4, "ngFor", "ngForOf", "ngForTrackBy"],
              [1, "step-card"],
              ["class", "step-head", 4, "ngIf"],
              ["class", "step-body", 4, "ngIf"],
              [4, "ngIf"],
              [4, "ngFor", "ngForOf", "ngForTrackBy"],
              [1, "step-head"],
              ["class", "step-number", 4, "ngIf"],
              ["class", "step-title", 4, "ngIf"],
              [1, "step-number"],
              [1, "step-title"],
              [1, "step-body"],
              ["class", "step-desc", 3, "innerHTML", 4, "ngIf"],
              ["class", "step-code-pill", 4, "ngIf"],
              [
                "class",
                "step-chip",
                3,
                "step-chip--success",
                "step-chip--warn",
                4,
                "ngIf",
              ],
              [1, "step-desc", 3, "innerHTML"],
              [1, "step-code-pill"],
              [1, "step-chip"],
              ["aria-hidden", "true", 3, "name"],
              ["class", "step-mock step-mock--info", 4, "ngIf"],
              ["class", "step-mock step-mock--settings", 4, "ngIf"],
              [1, "step-mock", "step-mock--info"],
              ["class", "mock-title", 4, "ngIf"],
              [
                "class",
                "mock-row",
                3,
                "highlight",
                4,
                "ngFor",
                "ngForOf",
                "ngForTrackBy",
              ],
              ["class", "mock-caption", 4, "ngIf"],
              [1, "mock-title"],
              [1, "mock-row"],
              [1, "mock-label"],
              [1, "mock-value"],
              [1, "mock-caption"],
              [1, "step-mock", "step-mock--settings"],
              ["class", "mock-back", 4, "ngIf"],
              [1, "mock-back"],
              ["name", "chevron-back-outline", "aria-hidden", "true"],
              ["type", "button", "class", "step-cta", 3, "click", 4, "ngIf"],
              ["type", "button", 1, "step-cta", 3, "click"],
              ["aria-hidden", "true", 3, "name", 4, "ngIf"],
              [1, "mock-row", "highlight"],
              ["name", "phone-portrait-outline"],
              [1, "step-desc"],
              [1, "step-chip", "step-chip--success"],
              ["name", "checkmark-circle-outline"],
              ["name", "chevron-back-outline"],
              [1, "mock-value", "success"],
            ],
            template: function (t, n) {
              if (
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
                  i.TgZ(5, "div", 5),
                  i.TgZ(6, "h1", 6),
                  i._uU(7),
                  i.ALo(8, "translate"),
                  i.qZA(),
                  i.qZA(),
                  i.TgZ(9, "p", 7),
                  i._uU(10),
                  i.ALo(11, "translate"),
                  i.qZA(),
                  i.TgZ(12, "div", 8),
                  i.YNc(13, C, 3, 4, "button", 9),
                  i.qZA(),
                  i.TgZ(14, "div", 10),
                  i.TgZ(15, "div", 11),
                  i.YNc(16, Y, 2, 2, "ng-container", 12),
                  i.YNc(17, j, 64, 39, "ng-template", null, 13, i.W1O),
                  i.qZA(),
                  i.qZA(),
                  i.qZA(),
                  i.qZA()),
                2 & t)
              ) {
                const t = i.MAs(18);
                (i.xp6(7),
                  i.Oqu(i.lcZ(8, 7, "compatibility_modal.page_title")),
                  i.xp6(3),
                  i.Oqu(
                    n.pageHint || i.lcZ(11, 9, "compatibility_modal.page_hint"),
                  ),
                  i.xp6(2),
                  i.Udp(
                    "--seg-x",
                    n.selectedPlatform === n.platforms[1] ? "100%" : "0%",
                  ),
                  i.xp6(1),
                  i.Q6J("ngForOf", n.platforms),
                  i.xp6(3),
                  i.Q6J("ngIf", n.hasBackendSteps)("ngIfElse", t));
              }
            },
            directives: [c.W2, c.gu, r.sg, r.O5],
            pipes: [p.X$],
            styles: [
              '@charset "UTF-8";.modal-sheet-small[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-small);height:var(--modal-height-small)}.modal-sheet-small[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-small[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-medium[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-medium);height:var(--modal-height-medium)}.modal-sheet-medium[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-medium[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-large[_ngcontent-%COMP%], .esim-compatibility-sheet[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-large);height:var(--modal-height-large)}.modal-sheet-large[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .esim-compatibility-sheet[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .esim-compatibility-sheet[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .esim-compatibility-sheet[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%], .esim-compatibility-sheet[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-large[_ngcontent-%COMP%], .esim-compatibility-sheet[_ngcontent-%COMP%]{padding:10px 18px 0}}.sheet-handle[_ngcontent-%COMP%]{width:44px;height:5px;border-radius:9999px;background:#e3e6ef;margin:4px auto 12px;flex-shrink:0;z-index:3}.acf-close[_ngcontent-%COMP%]{position:absolute;right:12px;top:12px;width:30px;height:30px;border-radius:999px;border:0;background:#f3f4f8;box-shadow:0 2px 6px #0f1f440f;display:grid;place-items:center;z-index:4}.acf-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#5e6d8d}.acf-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:2px 2px 0;flex-shrink:0;margin-bottom:.8em}.acf-header[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#6a6cec;background:#f5f6ff;border-radius:10px;padding:6px}.acf-header[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{margin:0;font-size:16px;font-weight:700;color:#1d1f28}.custom-toolbar-searchbar[_ngcontent-%COMP%]{padding-left:0!important;padding-right:0!important}ion-content[_ngcontent-%COMP%]{--background: transparent;position:relative}.acf-close[_ngcontent-%COMP%]{z-index:10}.acf-body[_ngcontent-%COMP%]{padding:0 2px 40px}.acf-header[_ngcontent-%COMP%]{margin-bottom:0}.modal-title[_ngcontent-%COMP%]{padding-right:0;font-size:18px;font-weight:700;color:#1a1a1a;margin:0}.page-hint[_ngcontent-%COMP%]{margin:6px 0 0;padding:0 2px;font-size:13px;color:#6b7280;line-height:1.4}.rr-segmented[_ngcontent-%COMP%]{margin:20px 0 15px}.step-card[_ngcontent-%COMP%]{position:relative;background:#FFFFFF;border:1px solid #EEF0FF;border-radius:16px;padding:16px 16px 18px;margin-bottom:12px;box-shadow:0 1px 2px #0f1f4408;animation:fadeIn .25s ease}.step-card[_ngcontent-%COMP%]   .step-head[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:12px;gap:12px;margin-bottom:10px}.step-card[_ngcontent-%COMP%]   .step-head[_ngcontent-%COMP%]   .step-number[_ngcontent-%COMP%]{width:28px;height:28px;border-radius:999px;background:#ECFDF5;color:#047857;font-weight:700;font-size:14px;display:flex;align-items:center;justify-content:center;flex-shrink:0}.step-card[_ngcontent-%COMP%]   .step-head[_ngcontent-%COMP%]   .step-title[_ngcontent-%COMP%]{font-size:15px;font-weight:700;color:#1d1f28;margin:0;line-height:1.25;flex:1}.step-card[_ngcontent-%COMP%]   .step-body[_ngcontent-%COMP%]{padding-left:4px}.step-card[_ngcontent-%COMP%]   .step-body[_ngcontent-%COMP%]   .step-desc[_ngcontent-%COMP%]{font-size:13px;color:#4b5563;line-height:1.5;margin:6px 0}.step-card[_ngcontent-%COMP%]   .step-body[_ngcontent-%COMP%]   .step-desc[_ngcontent-%COMP%]   strong[_ngcontent-%COMP%]{color:#1d1f28;font-weight:700}.step-card[_ngcontent-%COMP%]   .step-body[_ngcontent-%COMP%]   .step-code-pill[_ngcontent-%COMP%]{display:inline-block;font-family:"SF Mono","Menlo","Consolas",monospace;font-weight:700;font-size:15px;letter-spacing:1px;color:#4338ca;background:#EEF2FF;padding:6px 12px;border-radius:8px;margin:6px 0}.step-card[_ngcontent-%COMP%]   .step-body[_ngcontent-%COMP%]   .step-chip[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:6px;gap:6px;padding:6px 12px;border-radius:999px;font-size:13px;font-weight:600;margin-top:4px}.step-card[_ngcontent-%COMP%]   .step-body[_ngcontent-%COMP%]   .step-chip[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:14px}.step-card[_ngcontent-%COMP%]   .step-body[_ngcontent-%COMP%]   .step-chip--success[_ngcontent-%COMP%]{background:#ECFDF5;color:#047857}.step-card[_ngcontent-%COMP%]   .step-body[_ngcontent-%COMP%]   .step-chip--warn[_ngcontent-%COMP%]{background:#FEF3C7;color:#92400e}.step-card[_ngcontent-%COMP%]   .step-mock[_ngcontent-%COMP%]{margin-top:12px;padding:12px 14px;background:#F8F9FF;border:1px solid #E6E9F9;border-radius:12px}.step-card[_ngcontent-%COMP%]   .step-mock[_ngcontent-%COMP%]   .mock-title[_ngcontent-%COMP%]{font-size:12px;font-weight:700;color:#1d1f28;margin-bottom:8px}.step-card[_ngcontent-%COMP%]   .step-mock[_ngcontent-%COMP%]   .mock-back[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:2px;gap:2px;font-size:12px;color:#4338ca;font-weight:500;margin-bottom:8px}.step-card[_ngcontent-%COMP%]   .step-mock[_ngcontent-%COMP%]   .mock-back[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:14px}.step-card[_ngcontent-%COMP%]   .step-mock[_ngcontent-%COMP%]   .mock-row[_ngcontent-%COMP%]{display:flex;justify-content:space-between;align-items:center;grid-gap:8px;gap:8px;padding:6px 0;border-bottom:1px solid rgba(15,31,68,.06);font-size:12px}.step-card[_ngcontent-%COMP%]   .step-mock[_ngcontent-%COMP%]   .mock-row[_ngcontent-%COMP%]:last-child{border-bottom:none}.step-card[_ngcontent-%COMP%]   .step-mock[_ngcontent-%COMP%]   .mock-row[_ngcontent-%COMP%]   .mock-label[_ngcontent-%COMP%]{color:#6b7280;flex-shrink:0}.step-card[_ngcontent-%COMP%]   .step-mock[_ngcontent-%COMP%]   .mock-row[_ngcontent-%COMP%]   .mock-value[_ngcontent-%COMP%]{color:#1d1f28;font-weight:500;text-align:right;word-break:break-all}.step-card[_ngcontent-%COMP%]   .step-mock[_ngcontent-%COMP%]   .mock-row[_ngcontent-%COMP%]   .mock-value.success[_ngcontent-%COMP%]{color:#047857;font-weight:600}.step-card[_ngcontent-%COMP%]   .step-mock[_ngcontent-%COMP%]   .mock-row.highlight[_ngcontent-%COMP%]{background:#EEF2FF;margin:4px -8px;padding:8px;border-radius:8px;border-bottom:none}.step-card[_ngcontent-%COMP%]   .step-mock[_ngcontent-%COMP%]   .mock-row.highlight[_ngcontent-%COMP%] + .mock-row[_ngcontent-%COMP%]{border-top:none}.step-card[_ngcontent-%COMP%]   .step-mock[_ngcontent-%COMP%]   .mock-row.highlight[_ngcontent-%COMP%]   .mock-value[_ngcontent-%COMP%]{color:#1d1f28;font-weight:700}.step-card[_ngcontent-%COMP%]   .step-mock[_ngcontent-%COMP%]   .mock-caption[_ngcontent-%COMP%]{font-size:11px;color:#6b7280;text-align:center;margin-top:10px}.step-card[_ngcontent-%COMP%]   .step-cta[_ngcontent-%COMP%]{display:flex;align-items:center;justify-content:center;grid-gap:8px;gap:8px;width:100%;margin-top:12px;padding:10px 14px;border:none;border-radius:12px;background:#F3F4F8;color:#4338ca;font-size:14px;font-weight:600;cursor:pointer}.step-card[_ngcontent-%COMP%]   .step-cta[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px}.step-card[_ngcontent-%COMP%]   .step-cta[_ngcontent-%COMP%]:active{background:#E6E9F9}@keyframes fadeIn{0%{opacity:0;transform:translateY(-6px)}to{opacity:1;transform:translateY(0)}}@media screen and (min-width: 670px){.esim-compatibility-sheet[_ngcontent-%COMP%]{max-width:600px;left:50%;transform:translate(-50%)}.modal-title[_ngcontent-%COMP%]{font-size:24px}}',
            ],
            changeDetection: 0,
          })),
          t
        );
      })();
    },
    61637: function (t, n, e) {
      e.d(n, {
        R: function () {
          return s;
        },
      });
      var o = e(91841),
        i = e(88002),
        c = e(50970),
        a = e(88720);
      let s = (() => {
        class t {
          constructor(t) {
            this.http = t;
          }
          getESimOffers(t) {
            let n = new o.LE();
            const e = (t, e) => {
              null != e &&
                "" !== e &&
                "null" !== e &&
                (n = n.set(t, String(e)));
            };
            return (
              e("country", t.country),
              e("region", t.region),
              this.http.get(`${c.y.BASE_HOST}/esim/offers`, { params: n })
            );
          }
          getEsimHistory(t) {
            var n, e;
            let a = new o.LE();
            const s = (t, n) => {
              null != n &&
                "" !== n &&
                "null" !== n &&
                (a = a.set(t, String(n)));
            };
            return (
              s("limit", null !== (n = t.limit) && void 0 !== n ? n : 10),
              s("offset", null !== (e = t.offset) && void 0 !== e ? e : 0),
              s("status", t.status),
              s("eSimId", t.eSimId),
              this.http
                .get(`${c.y.BASE_HOST}/esim/history`, { params: a })
                .pipe(
                  (0, i.U)((t) =>
                    Object.assign(Object.assign({}, t || {}), {
                      data: Array.isArray(null == t ? void 0 : t.data)
                        ? null == t
                          ? void 0
                          : t.data
                        : [],
                    }),
                  ),
                )
            );
          }
          getInstallDetails(t) {
            let n = new o.LE();
            return (
              t && (n = n.set("transactionId", t)),
              this.http.get(`${c.y.BASE_HOST}/esim/install/details`, {
                params: n,
              })
            );
          }
          getSupportedEsimDevices() {
            return this.http.get(
              `${c.y.BASE_HOST}/esim/supported/esim/devices`,
            );
          }
        }
        return (
          (t.ɵfac = function (n) {
            return new (n || t)(a.LFG(o.eN));
          }),
          (t.ɵprov = a.Yz7({ token: t, factory: t.ɵfac, providedIn: "root" })),
          t
        );
      })();
    },
  },
]);
