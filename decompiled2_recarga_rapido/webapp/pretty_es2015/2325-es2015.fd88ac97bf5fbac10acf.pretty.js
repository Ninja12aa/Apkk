"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [2325, 4155, 6782],
  {
    46782: function (n, t, e) {
      e.d(t, {
        R: function () {
          return i;
        },
      });
      var o = e(85345);
      function i(n) {
        return (t) => t.lift(new c(n));
      }
      class c {
        constructor(n) {
          this.notifier = n;
        }
        call(n, t) {
          const e = new a(n),
            i = (0, o.ft)(this.notifier, new o.IY(e));
          return i && !e.seenValue ? (e.add(i), t.subscribe(e)) : e;
        }
      }
      class a extends o.Ds {
        constructor(n) {
          (super(n), (this.seenValue = !1));
        }
        notifyNext() {
          ((this.seenValue = !0), this.complete());
        }
        notifyComplete() {}
      }
    },
    14077: function (n, t, e) {
      e.d(t, {
        W: function () {
          return C;
        },
      });
      var o = e(88720),
        i = e(39075),
        c = e(38583),
        a = e(94490);
      function r(n, t) {
        if ((1 & n && o._UZ(0, "ion-icon", 9), 2 & n)) {
          const n = o.oxw();
          o.Q6J("name", n.iconName);
        }
      }
      function l(n, t) {
        if ((1 & n && o._UZ(0, "ion-icon", 10), 2 & n)) {
          const n = o.oxw();
          o.Q6J("src", n.iconSrc);
        }
      }
      function s(n, t) {
        if ((1 & n && (o.ynx(0), o._UZ(1, "span", 13), o.BQk()), 2 & n)) {
          const n = o.oxw(2);
          (o.xp6(1), o.Q6J("innerHTML", n.safeValueHtml, o.oJD));
        }
      }
      function g(n, t) {
        if ((1 & n && (o.ynx(0), o._uU(1), o.BQk()), 2 & n)) {
          const n = o.oxw(2);
          (o.xp6(1), o.Oqu(n.value));
        }
      }
      function d(n, t) {
        if (
          (1 & n &&
            (o.TgZ(0, "span", 11),
            o.YNc(1, s, 2, 1, "ng-container", 12),
            o.YNc(2, g, 2, 1, "ng-container", 12),
            o.qZA()),
          2 & n)
        ) {
          const n = o.oxw();
          (o.ekj("einfo-value--mono", n.monoValue),
            o.xp6(1),
            o.Q6J("ngIf", n.valueHtml),
            o.xp6(1),
            o.Q6J("ngIf", !n.valueHtml));
        }
      }
      function f(n, t) {
        if ((1 & n && (o.TgZ(0, "span", 14), o._uU(1), o.qZA()), 2 & n)) {
          const n = o.oxw();
          (o.xp6(1), o.Oqu(n.subtext));
        }
      }
      function p(n, t) {
        if ((1 & n && (o.ynx(0), o._UZ(1, "span", 13), o.BQk()), 2 & n)) {
          const n = o.oxw(3);
          (o.xp6(1), o.Q6J("innerHTML", n.safeValueHtml, o.oJD));
        }
      }
      function u(n, t) {
        if ((1 & n && (o.ynx(0), o._uU(1), o.BQk()), 2 & n)) {
          const n = o.oxw(3);
          (o.xp6(1), o.Oqu(n.value));
        }
      }
      function h(n, t) {
        if (
          (1 & n &&
            (o.TgZ(0, "span", 11),
            o.YNc(1, p, 2, 1, "ng-container", 12),
            o.YNc(2, u, 2, 1, "ng-container", 12),
            o.qZA()),
          2 & n)
        ) {
          const n = o.oxw(2);
          (o.ekj("einfo-value--mono", n.monoValue),
            o.xp6(1),
            o.Q6J("ngIf", n.valueHtml),
            o.xp6(1),
            o.Q6J("ngIf", !n.valueHtml));
        }
      }
      function m(n, t) {
        if (1 & n) {
          const n = o.EpF();
          (o.TgZ(0, "button", 17),
            o.NdJ("click", function (t) {
              return (o.CHM(n), o.oxw(2).onCopyClick(t));
            }),
            o._UZ(1, "ion-icon", 18),
            o.qZA());
        }
      }
      function x(n, t) {
        if (
          (1 & n &&
            (o.TgZ(0, "div", 15),
            o.YNc(1, h, 3, 4, "span", 6),
            o.YNc(2, m, 2, 0, "button", 16),
            o.qZA()),
          2 & n)
        ) {
          const n = o.oxw();
          (o.xp6(1),
            o.Q6J("ngIf", "inline" === n.layout),
            o.xp6(1),
            o.Q6J("ngIf", n.copyable));
        }
      }
      let C = (() => {
        class n {
          constructor(n) {
            ((this.sanitizer = n),
              (this.label = ""),
              (this.value = ""),
              (this.valueHtml = !1),
              (this.layout = "inline"),
              (this.copyable = !1),
              (this.clickable = !1),
              (this.monoValue = !1),
              (this.copy = new o.vpe()),
              (this.rowClick = new o.vpe()));
          }
          get safeValueHtml() {
            return this.sanitizer.bypassSecurityTrustHtml(
              String(this.value || ""),
            );
          }
          onCopyClick(n) {
            (n.stopPropagation(), this.copy.emit(String(this.value || "")));
          }
          onRowClick() {
            this.clickable && this.rowClick.emit();
          }
        }
        return (
          (n.ɵfac = function (t) {
            return new (t || n)(o.Y36(i.H7));
          }),
          (n.ɵcmp = o.Xpm({
            type: n,
            selectors: [["app-esim-info-row"]],
            inputs: {
              iconName: "iconName",
              iconSrc: "iconSrc",
              label: "label",
              value: "value",
              valueHtml: "valueHtml",
              subtext: "subtext",
              layout: "layout",
              copyable: "copyable",
              clickable: "clickable",
              monoValue: "monoValue",
            },
            outputs: { copy: "copy", rowClick: "rowClick" },
            decls: 10,
            vars: 10,
            consts: [
              [1, "einfo-row", 3, "click"],
              [1, "einfo-icon"],
              ["aria-hidden", "true", 3, "name", 4, "ngIf"],
              ["aria-hidden", "true", 3, "src", 4, "ngIf"],
              [1, "einfo-body"],
              [1, "einfo-label"],
              ["class", "einfo-value", 3, "einfo-value--mono", 4, "ngIf"],
              ["class", "einfo-subtext", 4, "ngIf"],
              ["class", "einfo-right", 4, "ngIf"],
              ["aria-hidden", "true", 3, "name"],
              ["aria-hidden", "true", 3, "src"],
              [1, "einfo-value"],
              [4, "ngIf"],
              [3, "innerHTML"],
              [1, "einfo-subtext"],
              [1, "einfo-right"],
              [
                "type",
                "button",
                "class",
                "einfo-copy",
                "aria-label",
                "Copy",
                3,
                "click",
                4,
                "ngIf",
              ],
              [
                "type",
                "button",
                "aria-label",
                "Copy",
                1,
                "einfo-copy",
                3,
                "click",
              ],
              ["name", "copy-outline"],
            ],
            template: function (n, t) {
              (1 & n &&
                (o.TgZ(0, "div", 0),
                o.NdJ("click", function () {
                  return t.onRowClick();
                }),
                o.TgZ(1, "div", 1),
                o.YNc(2, r, 1, 1, "ion-icon", 2),
                o.YNc(3, l, 1, 1, "ion-icon", 3),
                o.qZA(),
                o.TgZ(4, "div", 4),
                o.TgZ(5, "span", 5),
                o._uU(6),
                o.qZA(),
                o.YNc(7, d, 3, 4, "span", 6),
                o.YNc(8, f, 2, 1, "span", 7),
                o.qZA(),
                o.YNc(9, x, 3, 2, "div", 8),
                o.qZA()),
                2 & n &&
                  (o.ekj("einfo-row--stacked", "stacked" === t.layout)(
                    "einfo-row--clickable",
                    t.clickable,
                  ),
                  o.xp6(2),
                  o.Q6J("ngIf", t.iconName),
                  o.xp6(1),
                  o.Q6J("ngIf", !t.iconName && t.iconSrc),
                  o.xp6(3),
                  o.Oqu(t.label),
                  o.xp6(1),
                  o.Q6J("ngIf", "stacked" === t.layout),
                  o.xp6(1),
                  o.Q6J("ngIf", t.subtext),
                  o.xp6(1),
                  o.Q6J("ngIf", "inline" === t.layout || t.copyable)));
            },
            directives: [c.O5, a.gu],
            styles: [
              '@charset "UTF-8";.einfo-row[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:12px 14px;background:transparent;border-bottom:1px solid rgba(0,0,0,.05);min-height:52px}.einfo-row[_ngcontent-%COMP%]   .einfo-icon[_ngcontent-%COMP%]{width:32px;height:32px;border-radius:10px;background:#F5F6FF;display:flex;align-items:center;justify-content:center;flex-shrink:0}.einfo-row[_ngcontent-%COMP%]   .einfo-icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#6a6cec}.einfo-row[_ngcontent-%COMP%]   .einfo-body[_ngcontent-%COMP%]{flex:1;display:flex;flex-direction:column;grid-gap:2px;gap:2px;min-width:0}.einfo-row[_ngcontent-%COMP%]   .einfo-label[_ngcontent-%COMP%]{font-size:14px;font-weight:600;color:#3a3d55;letter-spacing:.2px;white-space:nowrap}.einfo-row[_ngcontent-%COMP%]   .einfo-subtext[_ngcontent-%COMP%]{font-size:12px;color:#6b7280;line-height:1.35}.einfo-row[_ngcontent-%COMP%]   .einfo-right[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:8px;gap:8px;margin-left:8px}.einfo-row[_ngcontent-%COMP%]   .einfo-right[_ngcontent-%COMP%]   .einfo-value[_ngcontent-%COMP%]{font-size:14px;font-weight:700;color:#1d1f28;text-align:right;white-space:nowrap;overflow:hidden;text-overflow:ellipsis;max-width:60vw}.einfo-row[_ngcontent-%COMP%]   .einfo-right[_ngcontent-%COMP%]   .einfo-value--mono[_ngcontent-%COMP%]{font-family:"SF Mono","Menlo","Consolas",monospace;font-weight:600}.einfo-row[_ngcontent-%COMP%]   .einfo-right[_ngcontent-%COMP%]   .einfo-copy[_ngcontent-%COMP%]{background:transparent;border:none;padding:4px;display:inline-flex;align-items:center;justify-content:center;color:#6a6cec;cursor:pointer}.einfo-row[_ngcontent-%COMP%]   .einfo-right[_ngcontent-%COMP%]   .einfo-copy[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px}.einfo-row--clickable[_ngcontent-%COMP%]{cursor:pointer;transition:background .15s ease}.einfo-row--clickable[_ngcontent-%COMP%]:active{background:#F8F9FF}.einfo-row--stacked[_ngcontent-%COMP%]{align-items:flex-start;padding:14px 0;background:transparent;border:none;border-radius:0;border-bottom:1px solid rgba(0,0,0,.05);min-height:0;grid-gap:12px;gap:12px}.einfo-row--stacked[_ngcontent-%COMP%]   .einfo-right[_ngcontent-%COMP%]{align-self:center;margin-left:8px}.einfo-row--stacked[_ngcontent-%COMP%]   .einfo-icon[_ngcontent-%COMP%]{width:40px;height:40px;background:rgba(0,0,0,.05);border-radius:8px;margin-top:2px}.einfo-row--stacked[_ngcontent-%COMP%]   .einfo-icon[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#6a6cec;color:var(--ion-color-primary, #6a6cec)}.einfo-row--stacked[_ngcontent-%COMP%]   .einfo-label[_ngcontent-%COMP%]{font-size:11px;font-weight:600;color:#8b8d9e;text-transform:uppercase;letter-spacing:.5px}.einfo-row--stacked[_ngcontent-%COMP%]   .einfo-body[_ngcontent-%COMP%]   .einfo-value[_ngcontent-%COMP%]{font-size:14px;font-weight:600;color:#000000de}.einfo-row--stacked[_ngcontent-%COMP%]   .einfo-body[_ngcontent-%COMP%]   .einfo-value--mono[_ngcontent-%COMP%]{font-family:"SF Mono","Menlo","Consolas",monospace}',
            ],
            changeDetection: 0,
          })),
          n
        );
      })();
    },
    87329: function (n, t, e) {
      e.d(t, {
        U: function () {
          return a;
        },
      });
      var o = e(38583),
        i = e(94490),
        c = e(88720);
      let a = (() => {
        class n {}
        return (
          (n.ɵfac = function (t) {
            return new (t || n)();
          }),
          (n.ɵmod = c.oAB({ type: n })),
          (n.ɵinj = c.cJS({ imports: [[o.ez, i.Pc]] })),
          n
        );
      })();
    },
    43727: function (n, t, e) {
      e.d(t, {
        G: function () {
          return r;
        },
      });
      var o = e(38583),
        i = e(94490),
        c = e(5469),
        a = e(88720);
      let r = (() => {
        class n {}
        return (
          (n.ɵfac = function (t) {
            return new (t || n)();
          }),
          (n.ɵmod = a.oAB({ type: n })),
          (n.ɵinj = a.cJS({ imports: [[o.ez, i.Pc, c.aw]] })),
          n
        );
      })();
    },
    34155: function (n, t, e) {
      (e.r(t),
        e.d(t, {
          EsimCountriesListModalPageModule: function () {
            return u;
          },
        }));
      var o = e(38583),
        i = e(3679),
        c = e(5469),
        a = e(94490),
        r = e(34481),
        l = e(96537),
        s = e(88720);
      const g = [{ path: "", component: l.o }];
      let d = (() => {
        class n {}
        return (
          (n.ɵfac = function (t) {
            return new (t || n)();
          }),
          (n.ɵmod = s.oAB({ type: n })),
          (n.ɵinj = s.cJS({ imports: [[r.Bz.forChild(g)], r.Bz] })),
          n
        );
      })();
      var f = e(80680),
        p = e(93319);
      let u = (() => {
        class n {}
        return (
          (n.ɵfac = function (t) {
            return new (t || n)();
          }),
          (n.ɵmod = s.oAB({ type: n })),
          (n.ɵinj = s.cJS({
            imports: [[o.ez, i.u5, i.UX, c.aw, a.Pc, d, f.J7, p.UV]],
          })),
          n
        );
      })();
    },
    96537: function (n, t, e) {
      e.d(t, {
        o: function () {
          return x;
        },
      });
      var o = e(97582),
        i = e(85650),
        c = e(88720),
        a = e(94490),
        r = e(3679),
        l = e(88270),
        s = e(47293),
        g = e(5469),
        d = e(9570),
        f = e(48129),
        p = e(80680),
        u = e(38583);
      const h = ["countryListComponent"];
      function m(n, t) {
        if (
          (1 & n &&
            (c.TgZ(0, "ion-item"),
            c.TgZ(1, "ion-avatar", 12),
            c.TgZ(2, "div", 13),
            c._uU(3),
            c.qZA(),
            c.qZA(),
            c.TgZ(4, "ion-label"),
            c._uU(5),
            c.qZA(),
            c.qZA()),
          2 & n)
        ) {
          const n = t.$implicit;
          (c.xp6(3), c.Oqu(n.flag), c.xp6(2), c.Oqu(n.name));
        }
      }
      let x = (() => {
        class n {
          constructor(n, t, e, o, i, c, a, r, l, s) {
            ((this.modalCtrl = n),
              (this.formBuilder = t),
              (this.platform = e),
              (this.zone = o),
              (this._utilsService = i),
              (this._contactService = c),
              (this._translate = a),
              (this._secureStorageService = r),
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
            const n = this.normalize(this.search);
            return n
              ? this.countryList.filter((t) =>
                  this.normalize(t.name).includes(n),
                )
              : this.countryList;
          }
          normalize(n) {
            return (n || "")
              .toLowerCase()
              .normalize("NFD")
              .replace(/\p{Diacritic}/gu, "");
          }
          trackByIso(n, t) {
            return (null == t ? void 0 : t.iso2) || n;
          }
          dismiss() {
            return (0, o.mG)(this, void 0, void 0, function* () {
              yield this.modalCtrl.dismiss();
            });
          }
          onScroll(n) {
            (n.detail.scrollTop >= i.V
              ? ((this.scrollHeader = !0), console.log(!0))
              : (this.scrollHeader = !1),
              this.cdr.markForCheck());
          }
        }
        return (
          (n.ɵfac = function (t) {
            return new (t || n)(
              c.Y36(a.IN),
              c.Y36(r.qu),
              c.Y36(a.t4),
              c.Y36(c.R0b),
              c.Y36(l.F),
              c.Y36(s.y),
              c.Y36(g.sK),
              c.Y36(d.I),
              c.Y36(f.y),
              c.Y36(c.sBO),
            );
          }),
          (n.ɵcmp = c.Xpm({
            type: n,
            selectors: [["ng-component"]],
            viewQuery: function (n, t) {
              if ((1 & n && c.Gf(h, 5), 2 & n)) {
                let n;
                c.iGM((n = c.CRH())) && (t.countryListComponent = n.first);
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
            template: function (n, t) {
              (1 & n &&
                (c.TgZ(0, "ion-content", 0),
                c.TgZ(1, "div", 1),
                c._UZ(2, "div", 2),
                c.TgZ(3, "button", 3),
                c.NdJ("click", function () {
                  return t.dismiss();
                }),
                c._UZ(4, "ion-icon", 4),
                c.qZA(),
                c.TgZ(5, "div", 5),
                c._UZ(6, "ion-icon", 6),
                c.TgZ(7, "h3"),
                c._uU(8),
                c.qZA(),
                c.qZA(),
                c.TgZ(9, "div", 7),
                c.TgZ(10, "ion-searchbar", 8),
                c.NdJ("ngModelChange", function (n) {
                  return (t.search = n);
                }),
                c.qZA(),
                c.qZA(),
                c.TgZ(11, "div", 9),
                c.TgZ(12, "div", 10),
                c.TgZ(13, "ion-list"),
                c.YNc(14, m, 6, 2, "ion-item", 11),
                c.qZA(),
                c.qZA(),
                c.qZA(),
                c.qZA(),
                c.qZA()),
                2 & n &&
                  (c.xp6(8),
                  c.AsE("", t.modalTitle, " (", t.modalSubtitle, ")"),
                  c.xp6(2),
                  c.Q6J("ngModel", t.search),
                  c.xp6(4),
                  c.Q6J("ngForOf", t.filteredCountries)(
                    "ngForTrackBy",
                    t.trackByIso,
                  )));
            },
            directives: [
              a.W2,
              a.gu,
              a.VI,
              a.j9,
              r.JJ,
              r.On,
              p.mh,
              a.q_,
              u.sg,
              a.Ie,
              a.BJ,
              a.Q$,
            ],
            styles: [
              '@charset "UTF-8";.modal-sheet-small[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-small);height:var(--modal-height-small)}.modal-sheet-small[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-small[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-medium[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-medium);height:var(--modal-height-medium)}.modal-sheet-medium[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-medium[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-large[_ngcontent-%COMP%], .countries-sheet[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-large);height:var(--modal-height-large)}.modal-sheet-large[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .countries-sheet[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .countries-sheet[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .countries-sheet[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%], .countries-sheet[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-large[_ngcontent-%COMP%], .countries-sheet[_ngcontent-%COMP%]{padding:10px 18px 0}}.sheet-handle[_ngcontent-%COMP%]{width:44px;height:5px;border-radius:9999px;background:#e3e6ef;margin:4px auto 12px;flex-shrink:0;z-index:3}.acf-close[_ngcontent-%COMP%]{position:absolute;right:12px;top:12px;width:30px;height:30px;border-radius:999px;border:0;background:#f3f4f8;box-shadow:0 2px 6px #0f1f440f;display:grid;place-items:center;z-index:4}.acf-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#5e6d8d}.acf-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:2px 2px 0;flex-shrink:0;margin-bottom:.8em}.acf-header[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#6a6cec;background:#f5f6ff;border-radius:10px;padding:6px}.acf-header[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{margin:0;font-size:16px;font-weight:700;color:#1d1f28}.custom-toolbar-searchbar[_ngcontent-%COMP%]{padding-left:0!important;padding-right:0!important}ion-content[_ngcontent-%COMP%]{--background: transparent;position:relative}.acf-scroll[_ngcontent-%COMP%]{padding-bottom:0}.acf-body[_ngcontent-%COMP%]{display:flex;flex-direction:column;grid-gap:10px;gap:10px;padding:4px 2px 0}ion-list[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;background:transparent!important;margin:0}ion-item[_ngcontent-%COMP%]{--background: transparent !important;--inner-border-width: 0;--border-color: transparent !important}ion-item[_ngcontent-%COMP%]   ion-avatar[_ngcontent-%COMP%]{margin-right:0}ion-item[_ngcontent-%COMP%]::part(native){border-bottom:1px solid #E1E5F5}.flag-emoji[_ngcontent-%COMP%]{font-size:16px;text-align:center;line-height:40px}',
            ],
            changeDetection: 0,
          })),
          n
        );
      })();
    },
  },
]);
