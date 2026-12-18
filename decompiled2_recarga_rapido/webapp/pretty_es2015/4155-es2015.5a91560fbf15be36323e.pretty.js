"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [4155],
  {
    34155: function (t, n, e) {
      (e.r(n),
        e.d(n, {
          EsimCountriesListModalPageModule: function () {
            return p;
          },
        }));
      var o = e(38583),
        i = e(3679),
        a = e(5469),
        r = e(94490),
        c = e(34481),
        l = e(96537),
        s = e(88720);
      const d = [{ path: "", component: l.o }];
      let g = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = s.oAB({ type: t })),
          (t.ɵinj = s.cJS({ imports: [[c.Bz.forChild(d)], c.Bz] })),
          t
        );
      })();
      var h = e(80680),
        m = e(93319);
      let p = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = s.oAB({ type: t })),
          (t.ɵinj = s.cJS({
            imports: [[o.ez, i.u5, i.UX, a.aw, r.Pc, g, h.J7, m.UV]],
          })),
          t
        );
      })();
    },
    96537: function (t, n, e) {
      e.d(n, {
        o: function () {
          return x;
        },
      });
      var o = e(97582),
        i = e(85650),
        a = e(88720),
        r = e(94490),
        c = e(3679),
        l = e(88270),
        s = e(47293),
        d = e(5469),
        g = e(9570),
        h = e(48129),
        m = e(80680),
        p = e(38583);
      const u = ["countryListComponent"];
      function f(t, n) {
        if (
          (1 & t &&
            (a.TgZ(0, "ion-item"),
            a.TgZ(1, "ion-avatar", 12),
            a.TgZ(2, "div", 13),
            a._uU(3),
            a.qZA(),
            a.qZA(),
            a.TgZ(4, "ion-label"),
            a._uU(5),
            a.qZA(),
            a.qZA()),
          2 & t)
        ) {
          const t = n.$implicit;
          (a.xp6(3), a.Oqu(t.flag), a.xp6(2), a.Oqu(t.name));
        }
      }
      let x = (() => {
        class t {
          constructor(t, n, e, o, i, a, r, c, l, s) {
            ((this.modalCtrl = t),
              (this.formBuilder = n),
              (this.platform = e),
              (this.zone = o),
              (this._utilsService = i),
              (this._contactService = a),
              (this._translate = r),
              (this._secureStorageService = c),
              (this._analyticsService = l),
              (this.cdr = s),
              (this.scrollHeader = !1),
              (this.search = ""),
              (this.modalTitle = ""),
              (this.modalSubtitle = ""),
              (this.countryList = []),
              (this.onBackButtonEvent = null));
          }
          ngOnInit() {}
          ionViewDidEnter() {
            this._analyticsService.logFirebaseEvent(
              this._analyticsService.CUSTOM_EVENTS
                .RR_ESIM_COUNTRIES_LIST_MODAL_OPEN,
            );
          }
          get filteredCountries() {
            const t = this.normalize(this.search);
            return t
              ? this.countryList.filter((n) =>
                  this.normalize(n.name).includes(t),
                )
              : this.countryList;
          }
          normalize(t) {
            return (t || "")
              .toLowerCase()
              .normalize("NFD")
              .replace(/\p{Diacritic}/gu, "");
          }
          trackByIso(t, n) {
            return (null == n ? void 0 : n.iso2) || t;
          }
          dismiss() {
            return (0, o.mG)(this, void 0, void 0, function* () {
              yield this.modalCtrl.dismiss();
            });
          }
          onScroll(t) {
            (t.detail.scrollTop >= i.V
              ? ((this.scrollHeader = !0), console.log(!0))
              : (this.scrollHeader = !1),
              this.cdr.markForCheck());
          }
        }
        return (
          (t.ɵfac = function (n) {
            return new (n || t)(
              a.Y36(r.IN),
              a.Y36(c.qu),
              a.Y36(r.t4),
              a.Y36(a.R0b),
              a.Y36(l.F),
              a.Y36(s.y),
              a.Y36(d.sK),
              a.Y36(g.I),
              a.Y36(h.y),
              a.Y36(a.sBO),
            );
          }),
          (t.ɵcmp = a.Xpm({
            type: t,
            selectors: [["ng-component"]],
            viewQuery: function (t, n) {
              if ((1 & t && a.Gf(u, 5), 2 & t)) {
                let t;
                a.iGM((t = a.CRH())) && (n.countryListComponent = t.first);
              }
            },
            inputs: {
              modalTitle: "modalTitle",
              modalSubtitle: "modalSubtitle",
              countryList: "countryList",
            },
            decls: 15,
            vars: 5,
            consts: [
              ["fullscreen", ""],
              [1, "countries-sheet", "modal-sheet-large"],
              ["aria-hidden", "true", 1, "sheet-handle"],
              [
                "type",
                "button",
                "aria-label",
                "Close",
                1,
                "acf-close",
                3,
                "click",
              ],
              ["name", "close-outline"],
              [1, "acf-header"],
              ["name", "globe-outline", "aria-hidden", "true"],
              [1, "custom-toolbar-searchbar"],
              [
                "placeholder",
                "Search for a country",
                "debounce",
                "120",
                "showClearButton",
                "always",
                1,
                "custom-searchbar",
                3,
                "ngModel",
                "ngModelChange",
              ],
              [1, "acf-scroll"],
              [1, "acf-body"],
              [4, "ngFor", "ngForOf", "ngForTrackBy"],
              ["slot", "start"],
              [1, "flag-emoji"],
            ],
            template: function (t, n) {
              (1 & t &&
                (a.TgZ(0, "ion-content", 0),
                a.TgZ(1, "div", 1),
                a._UZ(2, "div", 2),
                a.TgZ(3, "button", 3),
                a.NdJ("click", function () {
                  return n.dismiss();
                }),
                a._UZ(4, "ion-icon", 4),
                a.qZA(),
                a.TgZ(5, "div", 5),
                a._UZ(6, "ion-icon", 6),
                a.TgZ(7, "h3"),
                a._uU(8),
                a.qZA(),
                a.qZA(),
                a.TgZ(9, "div", 7),
                a.TgZ(10, "ion-searchbar", 8),
                a.NdJ("ngModelChange", function (t) {
                  return (n.search = t);
                }),
                a.qZA(),
                a.qZA(),
                a.TgZ(11, "div", 9),
                a.TgZ(12, "div", 10),
                a.TgZ(13, "ion-list"),
                a.YNc(14, f, 6, 2, "ion-item", 11),
                a.qZA(),
                a.qZA(),
                a.qZA(),
                a.qZA(),
                a.qZA()),
                2 & t &&
                  (a.xp6(8),
                  a.AsE("", n.modalTitle, " (", n.modalSubtitle, ")"),
                  a.xp6(2),
                  a.Q6J("ngModel", n.search),
                  a.xp6(4),
                  a.Q6J("ngForOf", n.filteredCountries)(
                    "ngForTrackBy",
                    n.trackByIso,
                  )));
            },
            directives: [
              r.W2,
              r.gu,
              r.VI,
              r.j9,
              c.JJ,
              c.On,
              m.mh,
              r.q_,
              p.sg,
              r.Ie,
              r.BJ,
              r.Q$,
            ],
            styles: [
              '@charset "UTF-8";.modal-sheet-small[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-small);height:var(--modal-height-small)}.modal-sheet-small[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-small[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-medium[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-medium);height:var(--modal-height-medium)}.modal-sheet-medium[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-medium[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-large[_ngcontent-%COMP%], .countries-sheet[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-large);height:var(--modal-height-large)}.modal-sheet-large[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .countries-sheet[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .countries-sheet[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .countries-sheet[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%], .countries-sheet[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-large[_ngcontent-%COMP%], .countries-sheet[_ngcontent-%COMP%]{padding:10px 18px 0}}.sheet-handle[_ngcontent-%COMP%]{width:44px;height:5px;border-radius:9999px;background:#e3e6ef;margin:4px auto 12px;flex-shrink:0;z-index:3}.acf-close[_ngcontent-%COMP%]{position:absolute;right:12px;top:12px;width:30px;height:30px;border-radius:999px;border:0;background:#f3f4f8;box-shadow:0 2px 6px #0f1f440f;display:grid;place-items:center;z-index:4}.acf-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#5e6d8d}.acf-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:2px 2px 0;flex-shrink:0;margin-bottom:.8em}.acf-header[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#6a6cec;background:#f5f6ff;border-radius:10px;padding:6px}.acf-header[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{margin:0;font-size:16px;font-weight:700;color:#1d1f28}.custom-toolbar-searchbar[_ngcontent-%COMP%]{padding-left:0!important;padding-right:0!important}ion-content[_ngcontent-%COMP%]{--background: transparent;position:relative}.acf-scroll[_ngcontent-%COMP%]{padding-bottom:0}.acf-body[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:10px;gap:10px;padding:4px 2px 0}ion-list[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;background:transparent!important;margin:0}ion-item[_ngcontent-%COMP%]{--background: transparent !important;--inner-border-width: 0;--border-color: transparent !important}ion-item[_ngcontent-%COMP%]   ion-avatar[_ngcontent-%COMP%]{margin-right:0}ion-item[_ngcontent-%COMP%]::part(native){border-bottom:1px solid #E1E5F5}.flag-emoji[_ngcontent-%COMP%]{font-size:16px;text-align:center;line-height:40px}',
            ],
            changeDetection: 0,
          })),
          t
        );
      })();
    },
  },
]);
