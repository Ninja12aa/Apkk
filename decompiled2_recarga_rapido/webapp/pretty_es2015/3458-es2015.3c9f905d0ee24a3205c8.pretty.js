"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [3458, 6782],
  {
    46782: function (e, t, n) {
      n.d(t, {
        R: function () {
          return o;
        },
      });
      var i = n(85345);
      function o(e) {
        return (t) => t.lift(new s(e));
      }
      class s {
        constructor(e) {
          this.notifier = e;
        }
        call(e, t) {
          const n = new r(e),
            o = (0, i.ft)(this.notifier, new i.IY(n));
          return o && !n.seenValue ? (n.add(o), t.subscribe(n)) : n;
        }
      }
      class r extends i.Ds {
        constructor(e) {
          (super(e), (this.seenValue = !1));
        }
        notifyNext() {
          ((this.seenValue = !0), this.complete());
        }
        notifyComplete() {}
      }
    },
    99656: function (e, t, n) {
      n.d(t, {
        W: function () {
          return o;
        },
      });
      var i = n(88720);
      let o = (() => {
        class e {
          transform(e) {
            return e
              ? e
                  .toUpperCase()
                  .replace(/./g, (e) =>
                    String.fromCodePoint(127397 + e.charCodeAt(0)),
                  )
              : "";
          }
        }
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵpipe = i.Yjl({ name: "flagEmoji", type: e, pure: !0 })),
          e
        );
      })();
    },
    43727: function (e, t, n) {
      n.d(t, {
        G: function () {
          return a;
        },
      });
      var i = n(38583),
        o = n(94490),
        s = n(5469),
        r = n(88720);
      let a = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = r.oAB({ type: e })),
          (e.ɵinj = r.cJS({ imports: [[i.ez, o.Pc, s.aw]] })),
          e
        );
      })();
    },
    13458: function (e, t, n) {
      (n.r(t),
        n.d(t, {
          EsimSearchPageModule: function () {
            return G;
          },
        }));
      var i = n(38583),
        o = n(3679),
        s = n(5469),
        r = n(93319),
        a = n(80680),
        c = n(94490),
        l = n(34481),
        g = n(97582),
        p = n(79765),
        u = n(46782),
        d = n(85650),
        m = n(88720),
        h = n(88270),
        f = n(48129),
        b = n(51739),
        x = n(68928),
        _ = n(84182),
        C = n(22092),
        v = n(60682),
        y = n(99656);
      const Z = ["countriesListComponent"];
      function O(e, t) {
        (1 & e &&
          (m.TgZ(0, "ion-label", 27), m._uU(1), m.ALo(2, "translate"), m.qZA()),
          2 & e &&
            (m.xp6(1),
            m.hij(" ", m.lcZ(2, 1, "esim_search_page.where_need_esim"), " ")));
      }
      function w(e, t) {
        if (1 & e) {
          const e = m.EpF();
          (m.TgZ(0, "ion-toolbar"),
            m.TgZ(1, "ion-title", 28),
            m.TgZ(2, "div", 29),
            m._UZ(3, "ion-icon", 30),
            m.TgZ(4, "span"),
            m._uU(5),
            m.ALo(6, "translate"),
            m.qZA(),
            m.qZA(),
            m.qZA(),
            m.TgZ(7, "ion-buttons", 31),
            m.TgZ(8, "ion-button", 32),
            m.NdJ("click", function () {
              return (m.CHM(e), m.oxw().closeCountryComponent());
            }),
            m._UZ(9, "ion-icon", 33),
            m.qZA(),
            m.qZA(),
            m.qZA());
        }
        2 & e &&
          (m.xp6(5), m.Oqu(m.lcZ(6, 1, "esim_search_page.where_need_esim")));
      }
      function A(e, t) {
        if ((1 & e && (m.TgZ(0, "ion-label"), m._uU(1), m.qZA()), 2 & e)) {
          const e = t.item;
          (m.xp6(1), m.Oqu(e.name));
        }
      }
      function T(e, t) {
        1 & e && m._UZ(0, "ion-icon", 34);
      }
      function M(e, t) {
        1 & e &&
          (m.TgZ(0, "ion-card", 37),
          m._UZ(1, "ion-skeleton-text", 38),
          m._UZ(2, "ion-skeleton-text", 39),
          m.qZA());
      }
      function k(e, t) {
        if (
          (1 & e &&
            (m.TgZ(0, "div", 35), m.YNc(1, M, 3, 0, "ion-card", 36), m.qZA()),
          2 & e)
        ) {
          const e = m.oxw();
          (m.xp6(1),
            m.Q6J("ngForOf", e.skeletonItems)("ngForTrackBy", e.trackByIndex));
        }
      }
      function P(e, t) {
        if (1 & e) {
          const e = m.EpF();
          (m.TgZ(0, "ion-card", 41),
            m.NdJ("click", function () {
              const t = m.CHM(e).$implicit;
              return m.oxw(2).onGridCountrySelected(t);
            }),
            m.TgZ(1, "div", 42),
            m._uU(2),
            m.ALo(3, "flagEmoji"),
            m.qZA(),
            m.TgZ(4, "div", 43),
            m._uU(5),
            m.qZA(),
            m.qZA());
        }
        if (2 & e) {
          const e = t.$implicit;
          (m.xp6(2),
            m.Oqu(m.lcZ(3, 2, e.iso2)),
            m.xp6(3),
            m.Oqu(e.plainName || e.name));
        }
      }
      function S(e, t) {
        if (
          (1 & e &&
            (m.TgZ(0, "div", 35), m.YNc(1, P, 6, 4, "ion-card", 40), m.qZA()),
          2 & e)
        ) {
          const e = m.oxw();
          (m.xp6(1),
            m.Q6J("ngForOf", e.popularCountries)("ngForTrackBy", e.trackByIso));
        }
      }
      function E(e, t) {
        if (1 & e) {
          const e = m.EpF();
          (m.TgZ(0, "button", 44),
            m.NdJ("click", function () {
              return (m.CHM(e), m.oxw().onMoreDestinations());
            }),
            m.TgZ(1, "span"),
            m._uU(2),
            m.ALo(3, "translate"),
            m.qZA(),
            m._UZ(4, "ion-icon", 45),
            m.qZA());
        }
        2 & e &&
          (m.xp6(2), m.Oqu(m.lcZ(3, 1, "esim_search_page.more_destinations")));
      }
      function L(e, t) {
        1 & e && m._UZ(0, "div", 49);
      }
      function F(e, t) {
        if (1 & e) {
          const e = m.EpF();
          (m.TgZ(0, "ion-card", 47),
            m.NdJ("click", function () {
              const t = m.CHM(e).$implicit;
              return m.oxw(2).onGridRegionSelected(t.code);
            }),
            m.YNc(1, L, 1, 0, "div", 48),
            m.TgZ(2, "div", 43),
            m._uU(3),
            m.qZA(),
            m.qZA());
        }
        if (2 & e) {
          const e = t.$implicit,
            n = m.oxw(2);
          (m.Udp(
            "background-image",
            n.getRegionImage(e.code)
              ? "url(" + n.getRegionImage(e.code) + ")"
              : null,
          ),
            m.ekj("has-bg", n.getRegionImage(e.code)),
            m.xp6(1),
            m.Q6J("ngIf", n.getRegionImage(e.code)),
            m.xp6(2),
            m.Oqu(e.name));
        }
      }
      function q(e, t) {
        if (
          (1 & e &&
            (m.TgZ(0, "div", 35), m.YNc(1, F, 4, 6, "ion-card", 46), m.qZA()),
          2 & e)
        ) {
          const e = m.oxw();
          (m.xp6(1), m.Q6J("ngForOf", e.regions)("ngForTrackBy", e.trackByFn));
        }
      }
      const I = function (e) {
          return { "header-bg": e };
        },
        N = [
          {
            path: "",
            component: (() => {
              class e {
                constructor(e, t, n, i, s) {
                  ((this.navCtrl = e),
                    (this.platform = t),
                    (this.formBuilder = n),
                    (this._utilsService = i),
                    (this._analyticsService = s),
                    (this.destroy$ = new p.xQ()),
                    (this.viewLeave$ = new p.xQ()),
                    (this.scrollHeader = !1),
                    (this.onBackButtonEvent = null),
                    (this.showWelcomePromo = !0),
                    (this.ESIM_WELCOME_PROMO_KEY =
                      "esim_welcome_promo_dismissed"),
                    (this.bannerSrc = ""),
                    (this.bannerFiles = [
                      "esimbanner1.svg",
                      "esimbanner2.svg",
                      "esimbanner3.svg",
                    ]),
                    (this.showCountrySelectionHint = !0),
                    (this.countriesList = []),
                    (this.popularCountriesList = []),
                    (this.onlyCountries = []),
                    (this.countryListOptions = { countryList: [] }),
                    (this.regions = []),
                    (this.REGION_IMAGES = {
                      Global: "assets/imgs/esim-regions/Global.webp",
                      LATAM: "assets/imgs/esim-regions/LATAM.webp",
                      Europe: "assets/imgs/esim-regions/Europa.webp",
                      Asia: "assets/imgs/esim-regions/Asia.webp",
                      "North America":
                        "assets/imgs/esim-regions/NorthAmerica.webp",
                      Caribbean: "assets/imgs/esim-regions/Caribe.webp",
                      Africa: "assets/imgs/esim-regions/Africa.webp",
                      Oceania: "assets/imgs/esim-regions/Oceania.webp",
                      "Middle East":
                        "assets/imgs/esim-regions/MedioOriente.webp",
                      Antarctica: "assets/imgs/esim-regions/Antartida.webp",
                    }),
                    (this.activeDestTab = "countries"),
                    (this.isLoading = !0),
                    (this.maxFeaturedCountries = 6),
                    (this.skeletonItems = Array.from({ length: 6 }).map(
                      (e, t) => t,
                    )),
                    (this.countryForm = this.formBuilder.group({
                      country: ["", [o.kI.required]],
                    })),
                    this.platform.ready().then(() => {
                      this.onBackButtonEvent =
                        this.platform.backButton.subscribeWithPriority(1, () =>
                          this.goBack(),
                        );
                    }));
                }
                getRegionImage(e) {
                  return this.REGION_IMAGES[e] || null;
                }
                ngOnInit() {
                  this.pickRandomBanner();
                  const e =
                    "1" === localStorage.getItem(this.ESIM_WELCOME_PROMO_KEY);
                  this.showWelcomePromo = !e;
                }
                ionViewWillEnter() {
                  this.resetCountrySelector(!1);
                }
                ionViewDidEnter() {
                  (this._analyticsService.setFirebaseScreenName(
                    "esim_search",
                    "EsimSearchPage",
                  ),
                    this._analyticsService.logFirebaseEvent(
                      this._analyticsService.CUSTOM_EVENTS
                        .RR_PAGE_VIEW_ESIM_SEARCH,
                    ));
                }
                ionViewWillLeave() {
                  (this.viewLeave$.next(), this.scrollToTop(450));
                }
                ngAfterViewInit() {
                  ((this.isLoading = !0),
                    this._utilsService
                      .getConfig(!0)
                      .pipe((0, u.R)(this.viewLeave$))
                      .subscribe({
                        next: (e) => {
                          ((this.countriesList = e.all_country_list || []),
                            (this.popularCountriesList =
                              e.esim_popular_countries || []),
                            (this.onlyCountries =
                              e.esimAvailableCountries || []),
                            (this.regions = e.esim_regions || []),
                            this.buildCountryOptions(),
                            (this.isLoading = !1));
                        },
                        error: () => {
                          ((this.countriesList = []),
                            (this.popularCountriesList = []),
                            (this.onlyCountries = []),
                            (this.regions = []),
                            (this.countryListOptions.countryList = []),
                            (this.isLoading = !1),
                            this.showGeneralError());
                        },
                      }));
                }
                ngOnDestroy() {
                  (this.destroy$.next(),
                    this.destroy$.complete(),
                    this.viewLeave$.next(),
                    this.viewLeave$.complete(),
                    this.onBackButtonEvent &&
                      (this.onBackButtonEvent.unsubscribe(),
                      (this.onBackButtonEvent = null)));
                }
                dismissWelcomePromo() {
                  ((this.showWelcomePromo = !1),
                    localStorage.setItem(this.ESIM_WELCOME_PROMO_KEY, "1"));
                }
                pickRandomBanner() {
                  const e = Math.floor(Math.random() * this.bannerFiles.length);
                  this.bannerSrc =
                    "../../../../assets/imgs/" +
                    (this.bannerFiles[e] || this.bannerFiles[0]);
                }
                buildCountryOptions() {
                  const e = [];
                  for (const t of this.countriesList) {
                    const n = String(t.iso2 || "").toUpperCase();
                    if (
                      !this.onlyCountries.length ||
                      this.onlyCountries.includes(n)
                    ) {
                      const i = {
                        dialCode: t.dialCode,
                        iso2: n,
                        name: `${this.getFlagEmoji(t.iso2)} ${t.name}`,
                        priority: t.priority,
                        plainName: t.name || "",
                      };
                      e.push(i);
                    }
                  }
                  this.countryListOptions.countryList = e;
                }
                get popularCountries() {
                  if (
                    !this.popularCountriesList ||
                    !this.popularCountriesList.length
                  )
                    return this.countryListOptions.countryList.slice(
                      0,
                      this.maxFeaturedCountries,
                    );
                  const e = new Set(
                    this.popularCountriesList.map((e) =>
                      String(e || "").toUpperCase(),
                    ),
                  );
                  return this.countryListOptions.countryList
                    .filter((t) => {
                      const n = String(t.iso2 || "").toUpperCase();
                      return e.has(n);
                    })
                    .slice(0, this.maxFeaturedCountries);
                }
                normalizeText(e) {
                  return (e || "")
                    .normalize("NFD")
                    .replace(/[\u0300-\u036f]/g, "")
                    .toLowerCase();
                }
                searchItems(e) {
                  const t = this.normalizeText((e.text || "").trim());
                  (e.component.startSearch(),
                    (e.component.items =
                      this.countryListOptions.countryList.filter((e) =>
                        this.normalizeText(e.name).includes(t),
                      )),
                    e.component.endSearch());
                }
                onCountrySelected(e) {
                  const t = null == e ? void 0 : e.value;
                  !(null == t ? void 0 : t.iso2) ||
                    ((this.showCountrySelectionHint = !1),
                    this._analyticsService.logFacebookEvent(
                      this._analyticsService.FACEBOOK_EVENTS.SEARCH,
                      {
                        fb_search_string: t.plainName || t.name || "",
                        fb_content_type: "eSIM_Country",
                        country_code: t.iso2 || "",
                      },
                    ),
                    this.navCtrl.navigateForward("/esim-plans", {
                      queryParams: {
                        by: "country",
                        code: t.iso2,
                        name: t.plainName || t.name,
                      },
                    }));
                }
                resetCountrySelector(e) {
                  var t;
                  const n =
                    null === (t = this.countryForm) || void 0 === t
                      ? void 0
                      : t.get("country");
                  n &&
                    (n.setValue(null),
                    n.markAsPristine(),
                    n.markAsUntouched(),
                    n.updateValueAndValidity({ emitEvent: !1 }));
                  const i = this.countriesListComponent;
                  i &&
                    ((i.value = null),
                    (i.selectedItems = []),
                    (i.searchText = ""),
                    (i.items = this.countryListOptions.countryList || []),
                    "function" == typeof i.clear && i.clear(),
                    e && "function" == typeof i.close && i.close());
                }
                onGridCountrySelected(e) {
                  this.navCtrl.navigateForward("/esim-plans", {
                    queryParams: {
                      by: "country",
                      code: e.iso2,
                      name: e.plainName || e.name,
                    },
                  });
                }
                onGridRegionSelected(e) {
                  this.navCtrl.navigateForward("/esim-plans", {
                    queryParams: { by: "region", code: e, name: e },
                  });
                }
                onMoreDestinations() {
                  var e, t;
                  null ===
                    (t =
                      null === (e = this.countriesListComponent) || void 0 === e
                        ? void 0
                        : e.open) ||
                    void 0 === t ||
                    t.call(e);
                }
                closeCountryComponent() {
                  var e, t;
                  return (0, g.mG)(this, void 0, void 0, function* () {
                    yield null ===
                      (t =
                        null === (e = this.countriesListComponent) ||
                        void 0 === e
                          ? void 0
                          : e.close) || void 0 === t
                      ? void 0
                      : t.call(e);
                  });
                }
                goBack() {}
                getActiveTab() {
                  return "shop";
                }
                getFlagEmoji(e) {
                  return this._utilsService.getFlagEmoji(e || "");
                }
                onScroll(e) {
                  this.scrollHeader = e.detail.scrollTop >= d.V;
                }
                scrollToTop(e = 0) {
                  setTimeout(
                    () =>
                      (0, g.mG)(this, void 0, void 0, function* () {
                        var e;
                        (null === (e = this.content) || void 0 === e
                          ? void 0
                          : e.scrollToTop) &&
                          (yield this.content.scrollToTop());
                      }),
                    e,
                  );
                }
                trackByIndex(e) {
                  return e;
                }
                trackByIso(e, t) {
                  return (null == t ? void 0 : t.iso2) || e;
                }
                trackByFn(e, t) {
                  return (null == t ? void 0 : t.id) || e;
                }
                showGeneralError() {
                  var e;
                  this._utilsService.showErrorAlert(
                    (null === (e = this._utilsService.messages) || void 0 === e
                      ? void 0
                      : e.GENERAL_ERROR) || "Error",
                  );
                }
              }
              return (
                (e.ɵfac = function (t) {
                  return new (t || e)(
                    m.Y36(c.SH),
                    m.Y36(c.t4),
                    m.Y36(o.qu),
                    m.Y36(h.F),
                    m.Y36(f.y),
                  );
                }),
                (e.ɵcmp = m.Xpm({
                  type: e,
                  selectors: [["app-esim-search"]],
                  viewQuery: function (e, t) {
                    if ((1 & e && (m.Gf(Z, 5), m.Gf(c.W2, 5)), 2 & e)) {
                      let e;
                      (m.iGM((e = m.CRH())) &&
                        (t.countriesListComponent = e.first),
                        m.iGM((e = m.CRH())) && (t.content = e.first));
                    }
                  },
                  decls: 42,
                  vars: 38,
                  consts: [
                    [3, "ngClass"],
                    ["slot", "start"],
                    ["menu", "main-content", 1, "menu-btn"],
                    ["src", "assets/imgs/menu_outline.svg"],
                    [2, "padding-right", "3em", "padding-left", "0"],
                    [1, "ion-padding", 3, "scrollEvents", "ionScroll"],
                    ["novalidate", "", 3, "formGroup"],
                    [1, "ionic-selectable-container", "search-like"],
                    ["class", "search-placeholder", 4, "ngIf"],
                    [
                      "modalCssClass",
                      "selectable-modal custom-transparent-modal",
                      "formControlName",
                      "country",
                      "itemValueField",
                      "iso2",
                      "itemTextField",
                      "name",
                      "searchFailText",
                      "",
                      3,
                      "items",
                      "canSearch",
                      "searchPlaceholder",
                      "onSearch",
                      "onChange",
                    ],
                    ["countriesListComponent", ""],
                    ["ionicSelectableHeaderTemplate", ""],
                    ["ionicSelectableItemTemplate", ""],
                    ["ionicSelectableIconTemplate", ""],
                    [1, "promo-card"],
                    [1, "promo-media"],
                    ["alt", "promo", 3, "src"],
                    [1, "promo-text"],
                    [1, "promo-title"],
                    [1, "promo-subtitle"],
                    [1, "rr-segmented"],
                    ["type", "button", 1, "rr-seg-item", 3, "click"],
                    [1, "destinations-wrapper"],
                    ["class", "cards-grid", 4, "ngIf"],
                    ["class", "more-dests", 3, "click", 4, "ngIf"],
                    [1, "esim-bottom-tabs"],
                    [3, "active"],
                    [1, "search-placeholder"],
                    [2, "padding", "0"],
                    [
                      2,
                      "display",
                      "flex",
                      "align-items",
                      "center",
                      "gap",
                      "10px",
                    ],
                    ["name", "globe-outline", "aria-hidden", "true"],
                    ["slot", "end"],
                    [1, "circle-btn", 3, "click"],
                    ["name", "close-outline"],
                    ["name", "search-outline", 1, "search-like__icon"],
                    [1, "cards-grid"],
                    [
                      "class",
                      "dest-card skeleton",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [1, "dest-card", "skeleton"],
                    ["animated", "", 1, "sk-flag"],
                    ["animated", "", 1, "sk-line"],
                    [
                      "class",
                      "dest-card",
                      3,
                      "click",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [1, "dest-card", 3, "click"],
                    [1, "flag"],
                    [1, "label"],
                    [1, "more-dests", 3, "click"],
                    ["name", "arrow-forward-outline"],
                    [
                      "class",
                      "dest-card region-card",
                      3,
                      "has-bg",
                      "background-image",
                      "click",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [1, "dest-card", "region-card", 3, "click"],
                    ["class", "bg-overlay", 4, "ngIf"],
                    [1, "bg-overlay"],
                  ],
                  template: function (e, t) {
                    if (
                      (1 & e &&
                        (m.TgZ(0, "ion-header", 0),
                        m.TgZ(1, "ion-toolbar"),
                        m.TgZ(2, "ion-buttons", 1),
                        m.TgZ(3, "ion-menu-button", 2),
                        m._UZ(4, "ion-icon", 3),
                        m.qZA(),
                        m.qZA(),
                        m.TgZ(5, "ion-title", 4),
                        m._uU(6),
                        m.ALo(7, "translate"),
                        m.qZA(),
                        m.qZA(),
                        m.qZA(),
                        m.TgZ(8, "ion-content", 5),
                        m.NdJ("ionScroll", function (e) {
                          return t.onScroll(e);
                        }),
                        m.TgZ(9, "form", 6),
                        m.TgZ(10, "div", 7),
                        m.YNc(11, O, 3, 3, "ion-label", 8),
                        m.TgZ(12, "ionic-selectable", 9, 10),
                        m.NdJ("onSearch", function (e) {
                          return t.searchItems(e);
                        })("onChange", function (e) {
                          return t.onCountrySelected(e);
                        }),
                        m.ALo(14, "translate"),
                        m.YNc(15, w, 10, 3, "ng-template", 11),
                        m.YNc(16, A, 2, 1, "ng-template", 12),
                        m.YNc(17, T, 1, 0, "ng-template", 13),
                        m.qZA(),
                        m.qZA(),
                        m.qZA(),
                        m.TgZ(18, "div", 14),
                        m.TgZ(19, "div", 15),
                        m._UZ(20, "img", 16),
                        m.qZA(),
                        m.TgZ(21, "div", 17),
                        m.TgZ(22, "div", 18),
                        m._uU(23),
                        m.ALo(24, "translate"),
                        m.qZA(),
                        m.TgZ(25, "div", 19),
                        m._uU(26),
                        m.ALo(27, "translate"),
                        m.qZA(),
                        m.qZA(),
                        m.qZA(),
                        m.TgZ(28, "div", 20),
                        m.TgZ(29, "button", 21),
                        m.NdJ("click", function () {
                          return (t.activeDestTab = "countries");
                        }),
                        m._uU(30),
                        m.ALo(31, "translate"),
                        m.qZA(),
                        m.TgZ(32, "button", 21),
                        m.NdJ("click", function () {
                          return (t.activeDestTab = "regions");
                        }),
                        m._uU(33),
                        m.ALo(34, "translate"),
                        m.qZA(),
                        m.qZA(),
                        m.TgZ(35, "div", 22),
                        m.YNc(36, k, 2, 2, "div", 23),
                        m.YNc(37, S, 2, 2, "div", 23),
                        m.YNc(38, E, 5, 3, "button", 24),
                        m.YNc(39, q, 2, 2, "div", 23),
                        m.qZA(),
                        m.qZA(),
                        m.TgZ(40, "ion-footer", 25),
                        m._UZ(41, "app-esim-tabs", 26),
                        m.qZA()),
                      2 & e)
                    ) {
                      let e;
                      (m.Q6J("ngClass", m.VKq(36, I, t.scrollHeader)),
                        m.xp6(6),
                        m.Oqu(m.lcZ(7, 24, "esim_search_page.page_title")),
                        m.xp6(2),
                        m.Q6J("scrollEvents", !0),
                        m.xp6(1),
                        m.Q6J("formGroup", t.countryForm),
                        m.xp6(2),
                        m.Q6J(
                          "ngIf",
                          !(
                            null != (e = t.countryForm.get("country")) &&
                            e.value
                          ),
                        ),
                        m.xp6(1),
                        m.s9C(
                          "searchPlaceholder",
                          m.lcZ(
                            14,
                            26,
                            "esim_search_page.country_search_placeholder",
                          ),
                        ),
                        m.Q6J("items", t.countryListOptions.countryList)(
                          "canSearch",
                          !0,
                        ),
                        m.xp6(8),
                        m.Q6J("src", t.bannerSrc, m.LSH),
                        m.xp6(3),
                        m.Oqu(m.lcZ(24, 28, "esim_search_page.promo_title")),
                        m.xp6(3),
                        m.hij(
                          " ",
                          m.lcZ(27, 30, "esim_search_page.promo_subtitle"),
                          " ",
                        ),
                        m.xp6(2),
                        m.Udp(
                          "--seg-x",
                          "regions" === t.activeDestTab ? "100%" : "0%",
                        ),
                        m.xp6(1),
                        m.ekj("active", "countries" === t.activeDestTab),
                        m.xp6(1),
                        m.hij(
                          " ",
                          m.lcZ(31, 32, "esim_search_page.popular_countries"),
                          " ",
                        ),
                        m.xp6(2),
                        m.ekj("active", "regions" === t.activeDestTab),
                        m.xp6(1),
                        m.hij(
                          " ",
                          m.lcZ(34, 34, "esim_search_page.regional_plans"),
                          " ",
                        ),
                        m.xp6(3),
                        m.Q6J(
                          "ngIf",
                          "countries" === t.activeDestTab && t.isLoading,
                        ),
                        m.xp6(1),
                        m.Q6J(
                          "ngIf",
                          "countries" === t.activeDestTab && !t.isLoading,
                        ),
                        m.xp6(1),
                        m.Q6J("ngIf", "countries" === t.activeDestTab),
                        m.xp6(1),
                        m.Q6J("ngIf", "regions" === t.activeDestTab),
                        m.xp6(2),
                        m.Q6J("active", t.getActiveTab()));
                    }
                  },
                  directives: [
                    c.Gu,
                    i.mk,
                    c.sr,
                    c.Sm,
                    c.fG,
                    c.gu,
                    c.wd,
                    c.W2,
                    o._Y,
                    o.JL,
                    o.sg,
                    i.O5,
                    b.R,
                    o.JJ,
                    o.u,
                    a.mh,
                    x.V,
                    _.c,
                    C.N,
                    c.fr,
                    v.K,
                    c.Q$,
                    c.YG,
                    i.sg,
                    c.PM,
                    c.CK,
                  ],
                  pipes: [s.X$, y.W],
                  styles: [
                    '@charset "UTF-8";.ionic-selectable-container[_ngcontent-%COMP%]{position:relative;background:#fff;border-radius:9999px;border:1.5px solid #C7D1E1;height:56px;margin-bottom:14px;padding-right:.25rem}.ionic-selectable-container[_ngcontent-%COMP%]   .search-placeholder[_ngcontent-%COMP%]{position:absolute;top:1.3em;left:1.5em;font-size:14px;color:#3f4d6a}.ionic-selectable-container[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{position:absolute;right:1em;top:.7em;font-size:22px;color:#3f4d6a}.ionic-selectable-container[_ngcontent-%COMP%]   ion-label.custom-label[_ngcontent-%COMP%], .ionic-selectable-container[_ngcontent-%COMP%]   ion-label.custom-label-hint[_ngcontent-%COMP%]{display:none!important}.ionic-selectable-container[_ngcontent-%COMP%]   .ionic-selectable[_ngcontent-%COMP%]{display:flex;align-items:center;height:100%;padding:0 48px 0 18px}.rr_ionic-selectable-icon[_ngcontent-%COMP%]{position:absolute!important;right:16px;top:50%;transform:translateY(-50%);font-size:20px;color:#9aa7bd!important}.ionic-selectable-value-item[_ngcontent-%COMP%]{color:#0f1f44!important;font-weight:700}.destinations-wrapper[_ngcontent-%COMP%]{margin-top:6px}.cards-grid[_ngcontent-%COMP%]{display:grid;grid-template-columns:1fr 1fr;grid-gap:12px;gap:12px;grid-column-gap:0px;-moz-column-gap:0px;column-gap:0px;grid-row-gap:0px;row-gap:0px}.dest-card[_ngcontent-%COMP%]{border-radius:22px;background:#fff;box-shadow:none;border:1px solid #E3E6F0;padding:18px 12px;min-height:106px;display:flex;align-items:center;justify-content:center;flex-direction:column}.dest-card[_ngcontent-%COMP%]   .flag[_ngcontent-%COMP%]{font-size:28px;margin-bottom:8px;line-height:1}.dest-card[_ngcontent-%COMP%]   .label[_ngcontent-%COMP%]{font-weight:700;color:#0f1f44;text-align:center}.dest-card.region-card[_ngcontent-%COMP%]{min-height:120px;position:relative;overflow:hidden;background-color:#0f1f44;background-size:cover;background-position:center;background-repeat:no-repeat;border-color:transparent}.dest-card.region-card[_ngcontent-%COMP%]   .bg-overlay[_ngcontent-%COMP%]{position:absolute;inset:0;background:linear-gradient(180deg,rgba(15,31,68,.15) 0%,rgba(15,31,68,.75) 100%);pointer-events:none}.dest-card.region-card[_ngcontent-%COMP%]   .label[_ngcontent-%COMP%]{position:relative;z-index:1;color:#fff;font-size:16px;text-shadow:0 1px 3px rgba(0,0,0,.35)}.more-dests[_ngcontent-%COMP%]{width:100%;height:48px;margin:18px 0 8px;display:flex;align-items:center;justify-content:center;grid-gap:14px;gap:14px;border-radius:9999px;background:#fff;border:1px solid #5856D6;color:#5856d6;font-weight:500;font-size:18px}.more-dests[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:22px}.dest-card.skeleton[_ngcontent-%COMP%]{align-items:center;justify-content:center}.sk-flag[_ngcontent-%COMP%]{width:40px;height:40px;border-radius:50%;margin-bottom:10px;display:block}.sk-line[_ngcontent-%COMP%]{width:70%;height:14px;border-radius:8px;display:block}.custom-label[_ngcontent-%COMP%]{font-size:18px;color:var(--ion-color-dark);margin-bottom:.5em;display:block}ion-footer.esim-bottom-tabs[_ngcontent-%COMP%]{padding:0;min-height:auto}ion-footer.esim-bottom-tabs[_ngcontent-%COMP%]   app-esim-tabs[_ngcontent-%COMP%]{width:100%}.promo-card[_ngcontent-%COMP%]{position:relative;display:flex;flex-direction:column;align-items:center;justify-content:flex-start;text-align:center;border-radius:22px;background:#fff;border:1px solid #E3E6F0;padding:10px 10px 12px;margin:17px 0 16px;background-image:linear-gradient(-89deg,#F4F5FF .02%,rgba(244,245,255,0) 70%);box-shadow:0 2px 6px #0f1f440a}.promo-close[_ngcontent-%COMP%]{position:absolute;top:10px;right:10px;height:32px;width:32px;border:none;border-radius:50%;background:#F3F4F8;display:flex;align-items:center;justify-content:center;box-shadow:0 2px 6px #0f1f440f;z-index:2}.promo-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#5e6d8d}.promo-media[_ngcontent-%COMP%]{width:100%;display:flex;align-items:center;justify-content:center;margin-bottom:12px}.promo-media[_ngcontent-%COMP%]   img[_ngcontent-%COMP%]{width:9.1em;-o-object-fit:contain;object-fit:contain}.promo-text[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:center;grid-gap:3px;gap:3px;padding:0}.promo-title[_ngcontent-%COMP%]{font-size:16px;font-weight:700;color:#0f1f44;line-height:1.3}.promo-subtitle[_ngcontent-%COMP%]{font-size:13px;color:#455876;line-height:1.4;max-width:90%}@media (max-width: 380px){.promo-card[_ngcontent-%COMP%]{padding:18px 14px 22px}.promo-media[_ngcontent-%COMP%]   img[_ngcontent-%COMP%]{width:8em}.promo-title[_ngcontent-%COMP%]{font-size:16px}.promo-subtitle[_ngcontent-%COMP%]{font-size:13px;max-width:100%}}',
                  ],
                })),
                e
              );
            })(),
          },
        ];
      let B = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = m.oAB({ type: e })),
          (e.ɵinj = m.cJS({ imports: [[l.Bz.forChild(N)], l.Bz] })),
          e
        );
      })();
      var U = n(43727),
        J = n(22522);
      let G = (() => {
        class e {}
        return (
          (e.ɵfac = function (t) {
            return new (t || e)();
          }),
          (e.ɵmod = m.oAB({ type: e })),
          (e.ɵinj = m.cJS({
            imports: [[i.ez, o.u5, o.UX, s.aw, r.UV, a.J7, c.Pc, B, U.G, J.D]],
          })),
          e
        );
      })();
    },
  },
]);
