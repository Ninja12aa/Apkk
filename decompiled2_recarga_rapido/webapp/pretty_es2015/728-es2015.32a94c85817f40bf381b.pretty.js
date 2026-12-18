"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [728],
  {
    50728: function (t, e, n) {
      (n.r(e),
        n.d(e, {
          GiftCardPageModule: function () {
            return Pt;
          },
        }));
      var i = n(38583),
        o = n(3679),
        r = n(5469),
        a = n(94490),
        s = n(34481),
        c = n(97582),
        l = n(85650),
        d = n(79765),
        g = n(77393),
        u = n(33637);
      class p {
        constructor(t, e) {
          ((this.dueTime = t), (this.scheduler = e));
        }
        call(t, e) {
          return e.subscribe(new f(t, this.dueTime, this.scheduler));
        }
      }
      class f extends g.L {
        constructor(t, e, n) {
          (super(t),
            (this.dueTime = e),
            (this.scheduler = n),
            (this.debouncedSubscription = null),
            (this.lastValue = null),
            (this.hasValue = !1));
        }
        _next(t) {
          (this.clearDebounce(),
            (this.lastValue = t),
            (this.hasValue = !0),
            this.add(
              (this.debouncedSubscription = this.scheduler.schedule(
                h,
                this.dueTime,
                this,
              )),
            ));
        }
        _complete() {
          (this.debouncedNext(), this.destination.complete());
        }
        debouncedNext() {
          if ((this.clearDebounce(), this.hasValue)) {
            const { lastValue: t } = this;
            ((this.lastValue = null),
              (this.hasValue = !1),
              this.destination.next(t));
          }
        }
        clearDebounce() {
          const t = this.debouncedSubscription;
          null !== t &&
            (this.remove(t),
            t.unsubscribe(),
            (this.debouncedSubscription = null));
        }
      }
      function h(t) {
        t.debouncedNext();
      }
      var m = n(87519),
        C = n(88720),
        _ = n(88270),
        b = n(77466),
        x = n(48129),
        v = n(51739),
        y = n(68928),
        O = n(22092),
        P = n(80680),
        M = n(49318);
      function Z(t, e) {
        if ((1 & t && C._UZ(0, "img", 14), 2 & t)) {
          const t = C.oxw(2).$implicit;
          C.Q6J("src", t.brandLogo, C.LSH)("alt", t.brandName);
        }
      }
      function k(t, e) {
        if (1 & t) {
          const t = C.EpF();
          (C.TgZ(0, "div", 8),
            C.NdJ("click", function () {
              C.CHM(t);
              const e = C.oxw().$implicit;
              return C.oxw(2).onItemTap(e);
            }),
            C.TgZ(1, "div", 9),
            C.YNc(2, Z, 1, 2, "img", 10),
            C.qZA(),
            C.TgZ(3, "div", 11),
            C.TgZ(4, "div", 12),
            C._uU(5),
            C.qZA(),
            C.TgZ(6, "div", 13),
            C._uU(7),
            C.qZA(),
            C.qZA(),
            C.qZA());
        }
        if (2 & t) {
          const t = C.oxw().$implicit;
          (C.xp6(2),
            C.Q6J("ngIf", t.brandLogo),
            C.xp6(3),
            C.Oqu(t.brandName),
            C.xp6(2),
            C.hij("$", t.faceValueUsd, " USD"));
        }
      }
      function T(t, e) {
        if ((1 & t && C._UZ(0, "img", 14), 2 & t)) {
          const t = C.oxw(2).$implicit;
          C.Q6J("src", t.brandLogo, C.LSH)("alt", t.brandName);
        }
      }
      function w(t, e) {
        if (1 & t) {
          const t = C.EpF();
          (C.TgZ(0, "div", 15),
            C.NdJ("click", function () {
              C.CHM(t);
              const e = C.oxw().$implicit;
              return C.oxw(2).onItemTap(e);
            }),
            C.TgZ(1, "div", 9),
            C.YNc(2, T, 1, 2, "img", 10),
            C.qZA(),
            C.TgZ(3, "div", 11),
            C.TgZ(4, "div", 12),
            C._uU(5),
            C.qZA(),
            C.qZA(),
            C.qZA());
        }
        if (2 & t) {
          const t = C.oxw().$implicit;
          (C.xp6(2), C.Q6J("ngIf", t.brandLogo), C.xp6(3), C.Oqu(t.brandName));
        }
      }
      function A(t, e) {
        if ((1 & t && C._UZ(0, "img", 14), 2 & t)) {
          const t = C.oxw(2).$implicit;
          C.Q6J("src", t.image, C.LSH)("alt", t.name);
        }
      }
      function I(t, e) {
        if ((1 & t && C._UZ(0, "ion-icon", 19), 2 & t)) {
          const t = C.oxw(2).$implicit;
          C.Q6J("name", t.icon);
        }
      }
      function S(t, e) {
        if (1 & t) {
          const t = C.EpF();
          (C.TgZ(0, "div", 16),
            C.NdJ("click", function () {
              C.CHM(t);
              const e = C.oxw().$implicit;
              return C.oxw(2).onItemTap(e);
            }),
            C.TgZ(1, "div", 17),
            C.YNc(2, A, 1, 2, "img", 10),
            C.YNc(3, I, 1, 1, "ion-icon", 18),
            C.qZA(),
            C.TgZ(4, "div", 11),
            C.TgZ(5, "div", 12),
            C._uU(6),
            C.qZA(),
            C.qZA(),
            C.qZA());
        }
        if (2 & t) {
          const t = C.oxw().$implicit;
          (C.xp6(2),
            C.Q6J("ngIf", t.image),
            C.xp6(1),
            C.Q6J("ngIf", !t.image && t.icon),
            C.xp6(3),
            C.Oqu(t.name));
        }
      }
      function L(t, e) {
        if (
          (1 & t &&
            (C.ynx(0),
            C.YNc(1, k, 8, 3, "div", 5),
            C.YNc(2, w, 6, 2, "div", 6),
            C.YNc(3, S, 7, 3, "div", 7),
            C.BQk()),
          2 & t)
        ) {
          const t = e.$implicit;
          (C.xp6(1),
            C.Q6J("ngIf", "CARD" === t.type),
            C.xp6(1),
            C.Q6J("ngIf", "BRAND" === t.type),
            C.xp6(1),
            C.Q6J("ngIf", "CATEGORY" === t.type));
        }
      }
      function E(t, e) {
        if (
          (1 & t &&
            (C.TgZ(0, "div", 1),
            C.TgZ(1, "div", 2),
            C._uU(2),
            C.qZA(),
            C.TgZ(3, "div", 3),
            C.YNc(4, L, 4, 3, "ng-container", 4),
            C.qZA(),
            C.qZA()),
          2 & t)
        ) {
          const t = C.oxw();
          (C.xp6(2),
            C.Oqu(t.section.title),
            C.xp6(2),
            C.Q6J("ngForOf", t.section.items)("ngForTrackBy", t.trackByIndex));
        }
      }
      let q = (() => {
        class t {
          constructor() {
            this.itemTap = new C.vpe();
          }
          trackByIndex(t) {
            return t;
          }
          onItemTap(t) {
            this.itemTap.emit(t);
          }
        }
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵcmp = C.Xpm({
            type: t,
            selectors: [["app-section-slider"]],
            inputs: { section: "section" },
            outputs: { itemTap: "itemTap" },
            decls: 1,
            vars: 1,
            consts: [
              ["class", "section-slider", 4, "ngIf"],
              [1, "section-slider"],
              [1, "section-slider__title"],
              [1, "section-slider__scroller"],
              [4, "ngFor", "ngForOf", "ngForTrackBy"],
              ["class", "tile tile--card", 3, "click", 4, "ngIf"],
              ["class", "tile tile--brand", 3, "click", 4, "ngIf"],
              ["class", "tile tile--category", 3, "click", 4, "ngIf"],
              [1, "tile", "tile--card", 3, "click"],
              [1, "tile__logo"],
              [3, "src", "alt", 4, "ngIf"],
              [1, "tile__body"],
              [1, "tile__brand"],
              [1, "tile__face"],
              [3, "src", "alt"],
              [1, "tile", "tile--brand", 3, "click"],
              [1, "tile", "tile--category", 3, "click"],
              [1, "tile__media"],
              [3, "name", 4, "ngIf"],
              [3, "name"],
            ],
            template: function (t, e) {
              (1 & t && C.YNc(0, E, 5, 3, "div", 0),
                2 & t &&
                  C.Q6J(
                    "ngIf",
                    e.section &&
                      (null == e.section.items ? null : e.section.items.length),
                  ));
            },
            directives: [i.O5, i.sg, a.gu],
            styles: [
              ".section-slider[_ngcontent-%COMP%]{padding:0 8px;margin-bottom:4px;margin-top:20px}.section-slider__title[_ngcontent-%COMP%]{font-size:15px;font-weight:600;color:#122348;color:var(--ion-color-dark, #122348);letter-spacing:-.2px;margin-bottom:10px;margin-left:5px}.section-slider__scroller[_ngcontent-%COMP%]{display:flex;grid-gap:10px;gap:10px;overflow-x:auto;padding:0 16px 6px;scroll-snap-type:x proximity;-webkit-overflow-scrolling:touch}.section-slider__scroller[_ngcontent-%COMP%]::-webkit-scrollbar{display:none}.tile[_ngcontent-%COMP%]{flex:0 0 auto;width:128px;background:#fff;border:1px solid #e6e8ec;border:1px solid var(--ion-color-light-shade, #e6e8ec);border-radius:10px;box-shadow:0 1px 3px #0000000a;overflow:hidden;cursor:pointer;scroll-snap-align:start;transition:transform .12s ease,box-shadow .12s ease}.tile[_ngcontent-%COMP%]:active{transform:scale(.97);box-shadow:0 2px 8px #00000014}.tile__logo[_ngcontent-%COMP%], .tile__media[_ngcontent-%COMP%]{height:84px;display:flex;align-items:center;justify-content:center;border-bottom:1px solid #f7f8fa}.tile__logo[_ngcontent-%COMP%]   img[_ngcontent-%COMP%], .tile__media[_ngcontent-%COMP%]   img[_ngcontent-%COMP%]{max-width:78%;max-height:78%;-o-object-fit:contain;object-fit:contain}.tile__logo[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%], .tile__media[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:40px;color:#3880ff;color:var(--ion-color-primary, #3880ff)}.tile--category[_ngcontent-%COMP%]   .tile__media[_ngcontent-%COMP%]   img[_ngcontent-%COMP%]{max-width:100%;max-height:100%;width:100%;height:100%;-o-object-fit:cover;object-fit:cover}.tile__body[_ngcontent-%COMP%]{padding:8px 10px 10px;text-align:center}.tile__brand[_ngcontent-%COMP%]{font-size:12px;font-weight:600;color:#122348;color:var(--ion-color-dark, #122348);white-space:nowrap;overflow:hidden;text-overflow:ellipsis;line-height:1.2}.tile__face[_ngcontent-%COMP%]{margin-top:4px;font-size:11px;font-weight:500;color:#3880ff;color:var(--ion-color-primary, #3880ff)}",
            ],
            changeDetection: 0,
          })),
          t
        );
      })();
      const F = ["countryListComponent"];
      function N(t, e) {
        if ((1 & t && (C.TgZ(0, "ion-badge", 28), C._uU(1), C.qZA()), 2 & t)) {
          const t = C.oxw();
          (C.xp6(1), C.hij(" ", t.giftCardsInCart.length, " "));
        }
      }
      function J(t, e) {
        if (1 & t) {
          const t = C.EpF();
          (C.TgZ(0, "ion-toolbar"),
            C.TgZ(1, "ion-title", 4),
            C.TgZ(2, "div", 29),
            C._UZ(3, "ion-icon", 30),
            C.TgZ(4, "div"),
            C._uU(5),
            C.ALo(6, "translate"),
            C.TgZ(7, "div", 31),
            C._uU(8),
            C.ALo(9, "translate"),
            C.qZA(),
            C.qZA(),
            C.qZA(),
            C.qZA(),
            C.TgZ(10, "ion-buttons", 5),
            C.TgZ(11, "ion-button", 32),
            C.NdJ("click", function () {
              return (C.CHM(t), C.oxw().closeCountryComponent());
            }),
            C._UZ(12, "ion-icon", 33),
            C.qZA(),
            C.qZA(),
            C.qZA());
        }
        2 & t &&
          (C.xp6(5),
          C.hij(" ", C.lcZ(6, 2, "gift_card_page.search_selected"), " "),
          C.xp6(3),
          C.hij(
            " ",
            C.lcZ(9, 4, "gift_card_page.search_selected_explanation"),
            " ",
          ));
      }
      function U(t, e) {
        1 & t && C._UZ(0, "ion-icon", 34);
      }
      function G(t, e) {
        if (1 & t) {
          const t = C.EpF();
          (C.TgZ(0, "ion-toolbar", 35),
            C.TgZ(1, "ion-searchbar", 36),
            C.NdJ("ionInput", function (e) {
              return (C.CHM(t), C.oxw().onSearch(e));
            })("ionClear", function () {
              return (C.CHM(t), C.oxw().onSearch(""));
            })("ionCancel", function () {
              return (C.CHM(t), C.oxw().onSearch(""));
            }),
            C.ALo(2, "translate"),
            C.qZA(),
            C.qZA());
        }
        2 & t &&
          (C.xp6(1),
          C.Q6J(
            "placeholder",
            C.lcZ(2, 2, "gift_card_page.search_bar_placeholder"),
          )("debounce", 200));
      }
      function Y(t, e) {
        if (1 & t) {
          const t = C.EpF();
          (C.TgZ(0, "app-section-slider", 38),
            C.NdJ("itemTap", function (e) {
              return (C.CHM(t), C.oxw(2).onSectionItemTap(e));
            }),
            C.qZA());
        }
        2 & t && C.Q6J("section", e.$implicit);
      }
      function B(t, e) {
        if (
          (1 & t &&
            (C.ynx(0), C.YNc(1, Y, 1, 1, "app-section-slider", 37), C.BQk()),
          2 & t)
        ) {
          const t = C.oxw();
          (C.xp6(1),
            C.Q6J("ngForOf", t.sections)("ngForTrackBy", t.trackBySection));
        }
      }
      function Q(t, e) {
        if (1 & t) {
          const t = C.EpF();
          (C.TgZ(0, "button", 41),
            C.NdJ("click", function (e) {
              const n = C.CHM(t).$implicit;
              return C.oxw(2).selectCategory(n.slug, e);
            }),
            C._UZ(1, "ion-icon", 44),
            C.TgZ(2, "span"),
            C._uU(3),
            C.qZA(),
            C.qZA());
        }
        if (2 & t) {
          const t = e.$implicit,
            n = C.oxw(2);
          (C.ekj("is-active", n.selectedCategory === t.slug),
            C.xp6(1),
            C.Q6J("name", t.icon),
            C.xp6(2),
            C.Oqu(t.name));
        }
      }
      function R(t, e) {
        if (1 & t) {
          const t = C.EpF();
          (C.TgZ(0, "section", 39),
            C.TgZ(1, "div", 40),
            C.TgZ(2, "button", 41),
            C.NdJ("click", function (e) {
              return (C.CHM(t), C.oxw().selectCategory("all", e));
            }),
            C._UZ(3, "ion-icon", 42),
            C.TgZ(4, "span"),
            C._uU(5),
            C.ALo(6, "translate"),
            C.qZA(),
            C.qZA(),
            C.YNc(7, Q, 4, 4, "button", 43),
            C.qZA(),
            C.qZA());
        }
        if (2 & t) {
          const t = C.oxw();
          (C.xp6(2),
            C.ekj("is-active", "all" === t.selectedCategory),
            C.xp6(3),
            C.Oqu(C.lcZ(6, 5, "gift_card_page.cat_all")),
            C.xp6(2),
            C.Q6J("ngForOf", t.availableCategories)(
              "ngForTrackBy",
              t.trackByCategory,
            ));
        }
      }
      function z(t, e) {
        (1 & t &&
          (C.TgZ(0, "div", 45),
          C.TgZ(1, "ion-grid", 46),
          C.TgZ(2, "ion-row", 47),
          C._UZ(3, "img", 48),
          C.qZA(),
          C.TgZ(4, "ion-row", 49),
          C.TgZ(5, "p", 50),
          C._uU(6),
          C.ALo(7, "translate"),
          C.qZA(),
          C.qZA(),
          C.qZA(),
          C.qZA()),
          2 & t &&
            (C.xp6(6),
            C.hij(" ", C.lcZ(7, 1, "gift_card_page.empty_state_text"), " ")));
      }
      function V(t, e) {
        1 & t &&
          (C.TgZ(0, "ion-col", 53),
          C.TgZ(1, "div", 54),
          C._UZ(2, "div", 55),
          C.TgZ(3, "div", 56),
          C._UZ(4, "div", 57),
          C.qZA(),
          C.qZA(),
          C.qZA());
      }
      function H(t, e) {
        if (
          (1 & t &&
            (C.TgZ(0, "div", 51),
            C.TgZ(1, "ion-row"),
            C.YNc(2, V, 5, 0, "ion-col", 52),
            C.qZA(),
            C.qZA()),
          2 & t)
        ) {
          const t = C.oxw();
          (C.xp6(2), C.Q6J("ngForOf", t.skeletonItems));
        }
      }
      function D(t, e) {
        if (
          (1 & t &&
            (C.TgZ(0, "ion-badge", 66),
            C._UZ(1, "ion-icon", 44),
            C.TgZ(2, "span"),
            C._uU(3),
            C.qZA(),
            C.qZA()),
          2 & t)
        ) {
          const t = C.oxw().$implicit,
            e = C.oxw(2);
          (C.Q6J("title", t.category),
            C.xp6(1),
            C.Q6J("name", e.getCategoryIcon(t.category)),
            C.xp6(2),
            C.Oqu(t.category));
        }
      }
      const j = function (t, e, n) {
          return ["/gift-card", t, e, n];
        },
        $ = function (t) {
          return { "reduce-image": t };
        };
      function K(t, e) {
        if (1 & t) {
          const t = C.EpF();
          (C.TgZ(0, "ion-col", 60),
            C.NdJ("click", function () {
              const e = C.CHM(t),
                n = e.$implicit,
                i = e.index;
              return C.oxw(2).logSelectItemEvent(n, i);
            }),
            C.TgZ(1, "div", 61),
            C.TgZ(2, "ion-card", 62),
            C._UZ(3, "div", 63),
            C.TgZ(4, "div", 64),
            C.TgZ(5, "p"),
            C._uU(6),
            C.qZA(),
            C.qZA(),
            C.qZA(),
            C.YNc(7, D, 4, 3, "ion-badge", 65),
            C._UZ(8, "ion-ripple-effect"),
            C.qZA(),
            C.qZA());
        }
        if (2 & t) {
          const t = e.$implicit;
          (C.Q6J(
            "routerLink",
            C.kEZ(6, j, t.region_code, t.provider_code, t.vendor),
          ),
            C.xp6(3),
            C.Udp("background", "url(" + t.brand_logo + ")"),
            C.Q6J("ngClass", C.VKq(10, $, "ZENDIT" == t.vendor)),
            C.xp6(3),
            C.Oqu(t.brand_name),
            C.xp6(1),
            C.Q6J("ngIf", t.category));
        }
      }
      function W(t, e) {
        if (
          (1 & t &&
            (C.TgZ(0, "div", 58),
            C.TgZ(1, "ion-row"),
            C.YNc(2, K, 9, 12, "ion-col", 59),
            C.qZA(),
            C.qZA()),
          2 & t)
        ) {
          const t = C.oxw();
          (C.xp6(2),
            C.Q6J("ngForOf", t.giftCardsProviderList)(
              "ngForTrackBy",
              t.trackByFn,
            ));
        }
      }
      const X = function (t) {
        return { "header-bg": t };
      };
      let tt = (() => {
        class t {
          constructor(t, e, n, i, r, a) {
            ((this._utilsService = t),
              (this._giftCardService = e),
              (this._analyticsService = n),
              (this.formBuilder = i),
              (this.platform = r),
              (this.navCtrl = a),
              (this.scrollHeader = !1),
              (this.isLoadingCards = !0),
              (this.skeletonItems = Array(8)),
              (this.offset = 0),
              (this.limit = 500),
              (this.hasMoreData = !0),
              (this.currentCountryCode = null),
              (this.userCountryCode = null),
              (this.isLoadingPage = !1),
              (this.onlyCountries = []),
              (this.countryList = []),
              (this.giftCardsProviderList = []),
              (this.giftCardsInCart = []),
              (this.onBackButtonEvent = null),
              (this.countrySelected = !1),
              (this.countryListOptions = { countryList: [] }),
              (this.uiPageSize = 24),
              (this.uiCursor = 0),
              (this.allGiftCardsBuffer = []),
              (this.filteredGiftCardsBuffer = []),
              (this.useClientPager = !0),
              (this.availableCategories = []),
              (this.selectedCategory = "all"),
              (this.sections = []),
              (this.CATEGORY_ICONS = {
                "clothing & accessories": "shirt-outline",
                "gaming & entertainment": "game-controller-outline",
                gaming: "game-controller-outline",
                entertainment: "film-outline",
                "travel & experience": "airplane-outline",
                travel: "airplane-outline",
                restaurant: "restaurant-outline",
                restaurants: "restaurant-outline",
                "digital apps": "apps-outline",
                "general merchandise": "bag-handle-outline",
                shopping: "bag-handle-outline",
                retail: "bag-handle-outline",
                "food & beverage": "fast-food-outline",
                food: "fast-food-outline",
                "home & garden": "home-outline",
                supermarket: "cart-outline",
                groceries: "cart-outline",
                utilities: "flash-outline",
                "health & beauty": "heart-outline",
                beauty: "heart-outline",
                electronics: "hardware-chip-outline",
                "sports & outdoors": "football-outline",
                sports: "football-outline",
                "auto & moto": "car-outline",
              }),
              (this.CATEGORY_PRIORITY = [
                { match: "gaming", rank: 1 },
                { match: "entertainment", rank: 2 },
                { match: "shopping", rank: 3 },
                { match: "retail", rank: 3 },
                { match: "merchandise", rank: 3 },
                { match: "food", rank: 4 },
                { match: "restaurant", rank: 4 },
                { match: "digital", rank: 5 },
                { match: "apps", rank: 5 },
                { match: "travel", rank: 6 },
                { match: "supermarket", rank: 7 },
                { match: "groceries", rank: 7 },
                { match: "health", rank: 8 },
                { match: "beauty", rank: 8 },
                { match: "clothing", rank: 9 },
                { match: "electronics", rank: 10 },
                { match: "sports", rank: 11 },
                { match: "home", rank: 12 },
                { match: "garden", rank: 12 },
                { match: "utilities", rank: 13 },
                { match: "auto", rank: 14 },
                { match: "moto", rank: 14 },
              ]),
              (this.searchTerm = ""),
              (this.searchInput$ = new d.xQ()),
              (this.LAST_COUNTRY_STORAGE_KEY = "gift_card_last_country_iso2"),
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
          categoryRank(t) {
            const e = (t || "").toLowerCase();
            for (const n of this.CATEGORY_PRIORITY)
              if (-1 !== e.indexOf(n.match)) return n.rank;
            return 99;
          }
          getCategoryIcon(t) {
            const e = (t || "").toLowerCase().trim();
            if (!e) return null;
            if (this.CATEGORY_ICONS[e]) return this.CATEGORY_ICONS[e];
            for (const n of Object.keys(this.CATEGORY_ICONS))
              if (-1 !== e.indexOf(n)) return this.CATEGORY_ICONS[n];
            return "pricetag-outline";
          }
          ngOnInit() {
            const t = this._utilsService.config;
            (t
              ? this.applyConfig(t)
              : this._utilsService
                  .getConfig()
                  .subscribe((t) => this.applyConfig(t)),
              this.searchInput$
                .pipe(
                  (function (t, e = u.P) {
                    return (n) => n.lift(new p(t, e));
                  })(200),
                  (0, m.x)(),
                )
                .subscribe((t) => {
                  ((this.searchTerm = t || ""), this.applySearch());
                }));
          }
          applyConfig(t) {
            ((this.countryList = t.all_country_list),
              (this.onlyCountries = t.voucherAvailableCountries),
              (this.userCountryCode = t.country_code || null),
              this.onInitCountryInput(),
              this.loadGiftCardsInCart());
          }
          ionViewDidEnter() {
            (this._analyticsService.setFirebaseScreenName(
              "eGift",
              "GiftCardPage",
            ),
              this._analyticsService.logFirebaseEvent(
                this._analyticsService.CUSTOM_EVENTS.RR_PAGE_VIEW_EGIFT,
              ),
              this._analyticsService.logFacebookEvent(
                this._analyticsService.FACEBOOK_EVENTS.CONTENT_VIEW,
                {
                  fb_content_type: "eGift",
                  country_code: this.currentCountryCode || "",
                },
              ),
              this.loadGiftCardsInCart());
          }
          ngOnDestroy() {
            this.onBackButtonEvent && this.onBackButtonEvent.unsubscribe();
          }
          onInitCountryInput() {
            for (let r = 0; r < this.countryList.length; r++)
              if (
                !this.onlyCountries.length ||
                (this.onlyCountries.length &&
                  -1 !==
                    this.onlyCountries.indexOf(
                      this.countryList[r].iso2.toUpperCase(),
                    ))
              ) {
                let t = {
                  dialCode: this.countryList[r].dialCode,
                  iso2: this.countryList[r].iso2,
                  name:
                    this._utilsService.getFlagEmoji(this.countryList[r].iso2) +
                    " " +
                    this.countryList[r].name,
                  priority: this.countryList[r].priority,
                };
                "CU" === this.countryList[r].iso2.toUpperCase()
                  ? this.countryListOptions.countryList.unshift(t)
                  : this.countryListOptions.countryList.push(t);
              }
            const t = (this.onlyCountries || []).map((t) =>
                (t || "").toUpperCase(),
              ),
              e = (this.readLastSelectedCountry() || "").toUpperCase(),
              n = (this.userCountryCode || "").toUpperCase(),
              i = e && t.includes(e) ? e : n && t.includes(n) ? n : null;
            if (i) {
              const t = this.countryListOptions.countryList.find(
                (t) => (t.iso2 || "").toUpperCase() === i,
              );
              if (t)
                return (
                  this.countryForm.controls.country.setValue(t, {
                    emitEvent: !1,
                  }),
                  void this.onCountrySelected({ value: t })
                );
            }
            this.isLoadingCards = !1;
            const o = this;
            setTimeout(function () {
              o.countryListComponent.open();
            }, 700);
          }
          onCountrySelected(t) {
            ((this.countrySelected = !1),
              (this.isLoadingCards = !0),
              (this.currentCountryCode = t.value.iso2),
              this.persistLastSelectedCountry(this.currentCountryCode),
              (this.offset = 0),
              (this.limit = 500),
              (this.hasMoreData = !0),
              (this.giftCardsProviderList = []),
              (this.allGiftCardsBuffer = []),
              (this.filteredGiftCardsBuffer = []),
              (this.availableCategories = []),
              (this.selectedCategory = "all"),
              (this.sections = []),
              (this.uiCursor = 0),
              (this.searchTerm = ""),
              (this.useClientPager = !0),
              this.loadSectionsForCountry(this.currentCountryCode));
            const e = this._giftCardService.getPreloadedFor(
              this.currentCountryCode,
            );
            if (e && e.length)
              return (
                (this.allGiftCardsBuffer = e.slice()),
                (this.uiCursor = 0),
                this.aggregateCategories(),
                this.applySearch(),
                (this.isLoadingCards = !1),
                (this.countrySelected = !0),
                void this.logViewItemListEvent()
              );
            this.getGiftCardsPage()
              .then(() => {
                ((this.isLoadingCards = !1),
                  (this.countrySelected = !0),
                  this.logViewItemListEvent());
              })
              .catch(() => {
                ((this.isLoadingCards = !1),
                  (this.countrySelected = !0),
                  (this.giftCardsProviderList.length = 0),
                  this._utilsService.showErrorAlert(
                    this._utilsService.messages.GENERAL_ERROR,
                  ));
              });
          }
          getGiftCardsPage(t) {
            return (0, c.mG)(this, void 0, void 0, function* () {
              if (t && this.useClientPager) this.appendNextChunkFromClient(t);
              else {
                if (
                  this.currentCountryCode &&
                  !this.isLoadingPage &&
                  this.hasMoreData
                )
                  return (
                    (this.isLoadingPage = !0),
                    new Promise((e, n) => {
                      this._giftCardService
                        .getGiftCards({
                          countryCode: this.currentCountryCode,
                          offset: this.offset,
                          limit: this.limit,
                        })
                        .subscribe({
                          next: (n) => {
                            const i = n || [];
                            if (this.useClientPager)
                              return (
                                (this.allGiftCardsBuffer = i),
                                (this.uiCursor = 0),
                                this.aggregateCategories(),
                                this.applySearch(),
                                (this.isLoadingPage = !1),
                                void e()
                              );
                            ((this.giftCardsProviderList =
                              this.giftCardsProviderList.concat(i)),
                              (this.offset += i.length),
                              i.length < this.limit && (this.hasMoreData = !1),
                              t &&
                                (t.target.complete(),
                                this.hasMoreData || (t.target.disabled = !0)),
                              (this.isLoadingPage = !1),
                              e());
                          },
                          error: (e) => {
                            (t && t.target.complete(),
                              (this.isLoadingPage = !1),
                              (this.hasMoreData = !1),
                              n(e));
                          },
                        });
                    })
                  );
                t &&
                  ((t.target.disabled = !this.hasMoreData),
                  t.target.complete());
              }
            });
          }
          appendNextChunkFromClient(t) {
            const e = this.getActiveBuffer();
            if (!e.length)
              return (
                (this.hasMoreData = !1),
                void (t && (t.target.complete(), (t.target.disabled = !0)))
              );
            const n = e.slice(this.uiCursor, this.uiCursor + this.uiPageSize);
            ((this.giftCardsProviderList =
              this.giftCardsProviderList.concat(n)),
              (this.uiCursor += n.length),
              (this.hasMoreData = this.uiCursor < e.length),
              t &&
                (t.target.complete(),
                this.hasMoreData || (t.target.disabled = !0)));
          }
          getActiveBuffer() {
            return (this.searchTerm && this.searchTerm.trim().length > 0) ||
              (this.selectedCategory && "all" !== this.selectedCategory)
              ? this.filteredGiftCardsBuffer
              : this.allGiftCardsBuffer.length
                ? this.allGiftCardsBuffer
                : this.giftCardsProviderList;
          }
          aggregateCategories() {
            const t = {};
            for (const e of this.allGiftCardsBuffer) {
              const n = null == e ? void 0 : e.category;
              if (!n) continue;
              const i = n.toLowerCase();
              (t[i] || (t[i] = { count: 0, name: n }), t[i].count++);
            }
            this.availableCategories = Object.keys(t)
              .map((e) => ({
                slug: e,
                name: t[e].name,
                icon: this.CATEGORY_ICONS[e] || "pricetag-outline",
                count: t[e].count,
              }))
              .sort((t, e) => {
                const n = this.categoryRank(t.slug),
                  i = this.categoryRank(e.slug);
                return n !== i ? n - i : e.count - t.count;
              });
          }
          selectCategory(t, e) {
            ((this.selectedCategory = t), this.applySearch());
            const n = null == e ? void 0 : e.currentTarget;
            n &&
              "function" == typeof n.scrollIntoView &&
              n.scrollIntoView({
                behavior: "smooth",
                block: "nearest",
                inline: "center",
              });
          }
          loadSectionsForCountry(t) {
            if (!t) return;
            const e = t;
            this._giftCardService.getSections(t).subscribe({
              next: (t) => {
                this.currentCountryCode === e && (this.sections = t || []);
              },
              error: () => {
                this.sections = [];
              },
            });
          }
          trackBySection(t, e) {
            return e.id;
          }
          onSectionItemTap(t) {
            if (t && t.type) {
              if ("CATEGORY" === t.type) {
                const e = (t.name || "").toLowerCase();
                if (!e) return;
                return (
                  (this.selectedCategory = e),
                  this.applySearch(),
                  void (
                    this.content &&
                    "function" == typeof this.content.scrollToTop &&
                    this.content.scrollToTop(250)
                  )
                );
              }
              t.brandCode &&
                t.vendor &&
                this.currentCountryCode &&
                this.navCtrl.navigateForward(
                  [
                    "/gift-card",
                    this.currentCountryCode,
                    t.brandCode,
                    t.vendor,
                  ],
                  "CARD" === t.type && t.faceValueUsd
                    ? { queryParams: { presetFaceValueUsd: t.faceValueUsd } }
                    : {},
                );
            }
          }
          onSearch(t) {
            var e, n, i, o, r, a, s;
            const c =
              "string" == typeof t
                ? t
                : (null !==
                    (s =
                      null !==
                        (o =
                          null !==
                            (n =
                              null === (e = null == t ? void 0 : t.target) ||
                              void 0 === e
                                ? void 0
                                : e.value) && void 0 !== n
                            ? n
                            : null ===
                                  (i = null == t ? void 0 : t.srcElement) ||
                                void 0 === i
                              ? void 0
                              : i.value) && void 0 !== o
                        ? o
                        : null ===
                              (a =
                                null === (r = t) || void 0 === r
                                  ? void 0
                                  : r.detail) || void 0 === a
                          ? void 0
                          : a.value) && void 0 !== s
                    ? s
                    : ""
                  ).toString();
            ((this.searchTerm = c), this.applySearch());
          }
          clearSearch() {
            this.searchInput$.next("");
          }
          applySearch() {
            let t = this.allGiftCardsBuffer.length
              ? this.allGiftCardsBuffer
              : this.giftCardsProviderList;
            if (
              (this.selectedCategory &&
                "all" !== this.selectedCategory &&
                (t = t.filter(
                  (t) =>
                    ((null == t ? void 0 : t.category) || "").toLowerCase() ===
                    this.selectedCategory,
                )),
              this.searchTerm && this.searchTerm.trim().length > 0)
            ) {
              const e = this.normalizeText(this.searchTerm.trim());
              this._analyticsService.logFacebookEvent(
                this._analyticsService.FACEBOOK_EVENTS.SEARCH,
                {
                  fb_search_string: this.searchTerm.trim(),
                  fb_content_type: "eGift",
                  country_code: this.currentCountryCode || "",
                },
              );
              const n = [],
                i = [];
              for (const o of t) {
                const t = this.normalizeText(
                    (null == o ? void 0 : o.brand_name) || "",
                  ),
                  r = this.normalizeText(
                    (null == o ? void 0 : o.brand_display_name) || "",
                  ),
                  a = this.normalizeText(
                    (null == o ? void 0 : o.provider_code) || "",
                  ),
                  s = t.startsWith(e) || r.startsWith(e) || a.startsWith(e),
                  c = !s && (t.includes(e) || r.includes(e) || a.includes(e));
                s ? n.push(o) : c && i.push(o);
              }
              ((this.filteredGiftCardsBuffer = n.concat(i)),
                (this.useClientPager = !0));
            } else
              this.selectedCategory && "all" !== this.selectedCategory
                ? ((this.filteredGiftCardsBuffer = t),
                  (this.useClientPager = !0))
                : (this.filteredGiftCardsBuffer = []);
            ((this.giftCardsProviderList = []), (this.uiCursor = 0));
            const e = this.getActiveBuffer();
            ((this.hasMoreData = e.length > 0),
              e.length && this.appendNextChunkFromClient());
          }
          loadMore(t) {
            this.useClientPager
              ? this.appendNextChunkFromClient(t)
              : this.getGiftCardsPage(t);
          }
          closeCountryComponent() {
            return (0, c.mG)(this, void 0, void 0, function* () {
              (yield this.countryListComponent.close(),
                this.countryForm.controls.country.value || this.goBack());
            });
          }
          goBack() {
            this.navCtrl.navigateBack("/home");
          }
          loadGiftCardsInCart() {
            this._giftCardService.getGiftCardsInCart().then((t) => {
              this.giftCardsInCart = t;
            });
          }
          goToGiftCardSummary() {
            this.navCtrl.navigateForward("/gift-card-summary", {
              queryParams: {},
            });
          }
          normalizeText(t) {
            return (t || "")
              .normalize("NFD")
              .replace(/[\u0300-\u036f]/g, "")
              .toLowerCase()
              .replace(/[\u2018\u2019'`.,!?:;]/g, "")
              .replace(/\s+/g, " ")
              .trim();
          }
          searchItems(t) {
            let e = t.text.trim().toLowerCase();
            ((e = this.normalizeText(e)),
              t.component.startSearch(),
              (t.component.items = this.countryListOptions.countryList.filter(
                (t) => this.normalizeText(t.name).includes(e),
              )),
              t.component.endSearch());
          }
          trackByFn(t, e) {
            return e.sku_code;
          }
          trackByCategory(t, e) {
            return e.slug;
          }
          readLastSelectedCountry() {
            try {
              return localStorage.getItem(this.LAST_COUNTRY_STORAGE_KEY);
            } catch (t) {
              return null;
            }
          }
          persistLastSelectedCountry(t) {
            if (t)
              try {
                localStorage.setItem(
                  this.LAST_COUNTRY_STORAGE_KEY,
                  t.toUpperCase(),
                );
              } catch (e) {}
          }
          onScroll(t) {
            this.scrollHeader = t.detail.scrollTop >= l.V;
          }
          logViewItemListEvent() {
            const t = Array.isArray(this.giftCardsProviderList)
              ? this.giftCardsProviderList
              : [];
            if (0 === t.length) return;
            const e = `gift_card_country_${this.currentCountryCode || ""}`,
              n = `Gift Cards ${this.currentCountryCode || ""}`.trim(),
              i = t
                .slice(0, 50)
                .map((t, i) => ({
                  item_id: String((null == t ? void 0 : t.provider_code) || ""),
                  item_name: (null == t ? void 0 : t.brand_name) || "",
                  item_category:
                    (null == t ? void 0 : t.category) || "Gift Card",
                  item_list_id: e,
                  item_list_name: n,
                  index: i,
                  item_brand: (null == t ? void 0 : t.brand_name) || "",
                  country_code:
                    (null == t ? void 0 : t.region_code) ||
                    this.currentCountryCode ||
                    "",
                  vendor: (null == t ? void 0 : t.vendor) || "",
                  quantity: 1,
                }));
            this._analyticsService.logFirebaseEvent("view_item_list", {
              item_list_id: e,
              item_list_name: n,
              currency: "USD",
              items: i,
            });
          }
          logSelectItemEvent(t, e) {
            if (!t) return;
            const n = `gift_card_country_${this.currentCountryCode || ""}`,
              i = `Gift Cards ${this.currentCountryCode || ""}`.trim();
            this._analyticsService.logFirebaseEvent("select_item", {
              item_list_id: n,
              item_list_name: i,
              currency: "USD",
              items: [
                {
                  item_id: String((null == t ? void 0 : t.provider_code) || ""),
                  item_name: (null == t ? void 0 : t.brand_name) || "",
                  item_category:
                    (null == t ? void 0 : t.category) || "Gift Card",
                  item_list_id: n,
                  item_list_name: i,
                  index: e,
                  item_brand: (null == t ? void 0 : t.brand_name) || "",
                  country_code:
                    (null == t ? void 0 : t.region_code) ||
                    this.currentCountryCode ||
                    "",
                  vendor: (null == t ? void 0 : t.vendor) || "",
                  quantity: 1,
                },
              ],
            });
          }
        }
        return (
          (t.ɵfac = function (e) {
            return new (e || t)(
              C.Y36(_.F),
              C.Y36(b.M),
              C.Y36(x.y),
              C.Y36(o.qu),
              C.Y36(a.t4),
              C.Y36(a.SH),
            );
          }),
          (t.ɵcmp = C.Xpm({
            type: t,
            selectors: [["app-gift-card"]],
            viewQuery: function (t, e) {
              if ((1 & t && (C.Gf(F, 5), C.Gf(a.W2, 5)), 2 & t)) {
                let t;
                (C.iGM((t = C.CRH())) && (e.countryListComponent = t.first),
                  C.iGM((t = C.CRH())) && (e.content = t.first));
              }
            },
            decls: 37,
            vars: 29,
            consts: [
              [3, "ngClass"],
              ["slot", "start"],
              ["menu", "main-content", 1, "menu-btn"],
              ["src", "assets/imgs/menu_outline.svg"],
              [2, "padding", "0px"],
              ["slot", "end"],
              [1, "cart-button", 3, "disabled", "click"],
              [3, "src"],
              ["slot", "end", "class", "cart-badge", 4, "ngIf"],
              [
                "fullscreen",
                "true",
                1,
                "ion-padding",
                3,
                "scrollEvents",
                "ionScroll",
              ],
              ["novalidate", "", 3, "formGroup"],
              ["size", "12"],
              [1, "ionic-selectable-container"],
              ["position", "stacked", 1, "custom-label"],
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
              ["countryListComponent", ""],
              ["ionicSelectableHeaderTemplate", ""],
              ["ionicSelectableIconTemplate", ""],
              ["class", "custom-toolbar-searchbar", "mode", "ios", 4, "ngIf"],
              [4, "ngIf"],
              ["class", "gc-categories", 4, "ngIf"],
              ["class", "empty-state", 4, "ngIf"],
              ["class", "gift-cards-grid", 4, "ngIf"],
              ["class", "gift-cards-grid rr-fade-in", 4, "ngIf"],
              ["threshold", "100px", 3, "disabled", "ionInfinite"],
              ["loadingSpinner", "bubbles", 3, "loadingText"],
              [1, "gc-bottom-tabs"],
              ["active", "shop"],
              ["slot", "end", 1, "cart-badge"],
              [2, "display", "flex", "align-items", "center", "gap", "10px"],
              ["name", "globe-outline", "aria-hidden", "true"],
              [
                2,
                "font-size",
                "14px",
                "color",
                "#888888",
                "font-weight",
                "400",
              ],
              [1, "circle-btn", 3, "click"],
              ["name", "close-outline"],
              ["name", "caret-down-outline", 1, "rr_ionic-selectable-icon"],
              ["mode", "ios", 1, "custom-toolbar-searchbar"],
              [
                "search-icon",
                "assets/imgs/search.svg",
                "show-clear-button",
                "always",
                1,
                "custom-searchbar",
                3,
                "placeholder",
                "debounce",
                "ionInput",
                "ionClear",
                "ionCancel",
              ],
              [3, "section", "itemTap", 4, "ngFor", "ngForOf", "ngForTrackBy"],
              [3, "section", "itemTap"],
              [1, "gc-categories"],
              [1, "gc-categories__scroller"],
              ["type", "button", 1, "gc-chip", 3, "click"],
              ["name", "sparkles-outline"],
              [
                "type",
                "button",
                "class",
                "gc-chip",
                3,
                "is-active",
                "click",
                4,
                "ngFor",
                "ngForOf",
                "ngForTrackBy",
              ],
              [3, "name"],
              [1, "empty-state"],
              ["fixed", ""],
              [1, "ion-justify-content-center", "ion-align-items-center"],
              ["src", "./../../../assets/imgs/empty_state.svg"],
              [1, "ion-justify-content-center"],
              [1, "description"],
              [1, "gift-cards-grid"],
              ["size", "6", 4, "ngFor", "ngForOf"],
              ["size", "6"],
              [1, "gift-card-skeleton"],
              [1, "skel-logo", "skel-shimmer"],
              [1, "skel-footer"],
              [1, "skel-text", "skel-shimmer"],
              [1, "gift-cards-grid", "rr-fade-in"],
              [
                "size",
                "6",
                3,
                "routerLink",
                "click",
                4,
                "ngFor",
                "ngForOf",
                "ngForTrackBy",
              ],
              ["size", "6", 3, "routerLink", "click"],
              [1, "gift-card-container", "rr-tappable", "ion-activatable"],
              [1, "gift-card"],
              [1, "logo-container", 3, "ngClass"],
              [1, "description-container"],
              ["class", "grid-category-badge", 3, "title", 4, "ngIf"],
              [1, "grid-category-badge", 3, "title"],
            ],
            template: function (t, e) {
              (1 & t &&
                (C.TgZ(0, "ion-header", 0),
                C.TgZ(1, "ion-toolbar"),
                C.TgZ(2, "ion-buttons", 1),
                C.TgZ(3, "ion-menu-button", 2),
                C._UZ(4, "ion-icon", 3),
                C.qZA(),
                C.qZA(),
                C.TgZ(5, "ion-title", 4),
                C._uU(6),
                C.ALo(7, "translate"),
                C.qZA(),
                C.TgZ(8, "ion-buttons", 5),
                C.TgZ(9, "ion-button", 6),
                C.NdJ("click", function () {
                  return e.goToGiftCardSummary();
                }),
                C.TgZ(10, "div"),
                C._UZ(11, "ion-icon", 7),
                C.YNc(12, N, 2, 1, "ion-badge", 8),
                C.qZA(),
                C.qZA(),
                C.qZA(),
                C.qZA(),
                C.qZA(),
                C.TgZ(13, "ion-content", 9),
                C.NdJ("ionScroll", function (t) {
                  return e.onScroll(t);
                }),
                C.TgZ(14, "form", 10),
                C.TgZ(15, "ion-row"),
                C.TgZ(16, "ion-col", 11),
                C.TgZ(17, "div", 12),
                C.TgZ(18, "ion-label", 13),
                C._uU(19),
                C.ALo(20, "translate"),
                C.qZA(),
                C.TgZ(21, "ionic-selectable", 14, 15),
                C.NdJ("onSearch", function (t) {
                  return e.searchItems(t);
                })("onChange", function (t) {
                  return e.onCountrySelected(t);
                }),
                C.ALo(23, "translate"),
                C.YNc(24, J, 13, 6, "ng-template", 16),
                C.YNc(25, U, 1, 0, "ng-template", 17),
                C.qZA(),
                C.qZA(),
                C.qZA(),
                C.qZA(),
                C.qZA(),
                C.YNc(26, G, 3, 4, "ion-toolbar", 18),
                C.YNc(27, B, 2, 2, "ng-container", 19),
                C.YNc(28, R, 8, 7, "section", 20),
                C.YNc(29, z, 8, 3, "div", 21),
                C.YNc(30, H, 3, 1, "div", 22),
                C.YNc(31, W, 3, 2, "div", 23),
                C.TgZ(32, "ion-infinite-scroll", 24),
                C.NdJ("ionInfinite", function (t) {
                  return e.loadMore(t);
                }),
                C._UZ(33, "ion-infinite-scroll-content", 25),
                C.ALo(34, "translate"),
                C.qZA(),
                C.qZA(),
                C.TgZ(35, "ion-footer", 26),
                C._UZ(36, "app-gift-card-tabs", 27),
                C.qZA()),
                2 & t &&
                  (C.Q6J("ngClass", C.VKq(27, X, e.scrollHeader)),
                  C.xp6(6),
                  C.hij(" ", C.lcZ(7, 19, "gift_card_page.title"), "\n"),
                  C.xp6(3),
                  C.Q6J("disabled", !e.giftCardsInCart.length),
                  C.xp6(2),
                  C.Q6J(
                    "src",
                    e.giftCardsInCart.length
                      ? "assets/imgs/cart_added.svg"
                      : "assets/imgs/cart.svg",
                  ),
                  C.xp6(1),
                  C.Q6J("ngIf", e.giftCardsInCart.length),
                  C.xp6(1),
                  C.Q6J("scrollEvents", !0),
                  C.xp6(1),
                  C.Q6J("formGroup", e.countryForm),
                  C.xp6(5),
                  C.hij(
                    " ",
                    C.lcZ(20, 21, "gift_card_page.search_selected"),
                    " ",
                  ),
                  C.xp6(2),
                  C.s9C(
                    "searchPlaceholder",
                    C.lcZ(23, 23, "gift_card_page.search_placeholder"),
                  ),
                  C.Q6J("items", e.countryListOptions.countryList)(
                    "canSearch",
                    !0,
                  ),
                  C.xp6(5),
                  C.Q6J("ngIf", e.countrySelected),
                  C.xp6(1),
                  C.Q6J(
                    "ngIf",
                    e.countrySelected &&
                      (null == e.sections ? null : e.sections.length) &&
                      !e.searchTerm.trim(),
                  ),
                  C.xp6(1),
                  C.Q6J(
                    "ngIf",
                    e.countrySelected &&
                      e.availableCategories.length &&
                      !e.searchTerm.trim(),
                  ),
                  C.xp6(1),
                  C.Q6J(
                    "ngIf",
                    !e.giftCardsProviderList.length && e.countrySelected,
                  ),
                  C.xp6(1),
                  C.Q6J("ngIf", e.isLoadingCards),
                  C.xp6(1),
                  C.Q6J("ngIf", !e.isLoadingCards),
                  C.xp6(1),
                  C.Q6J("disabled", !e.hasMoreData),
                  C.xp6(1),
                  C.s9C("loadingText", C.lcZ(34, 25, "general.loading_more"))));
            },
            directives: [
              a.Gu,
              i.mk,
              a.sr,
              a.Sm,
              a.fG,
              a.gu,
              a.wd,
              a.YG,
              i.O5,
              a.W2,
              o._Y,
              o.JL,
              o.sg,
              a.Nd,
              a.wI,
              a.Q$,
              v.R,
              o.JJ,
              o.u,
              P.mh,
              y.V,
              O.N,
              a.ju,
              a.MB,
              a.fr,
              M.w,
              a.yp,
              a.VI,
              a.j9,
              i.sg,
              q,
              a.jY,
              a.YI,
              s.rH,
              a.PM,
              a.H$,
            ],
            pipes: [r.X$],
            styles: [
              'ion-content[_ngcontent-%COMP%]{--background: var(--default-gray-gradient) !important}ion-content[_ngcontent-%COMP%]::part(scroll){padding-bottom:120px}ion-header[_ngcontent-%COMP%]   .title-default[_ngcontent-%COMP%]{padding-inline:0}.title-container[_ngcontent-%COMP%]{margin-bottom:1rem}.title-container[_ngcontent-%COMP%]   h2[_ngcontent-%COMP%]{font-size:1em;margin:10px 0 0 10px;position:relative;top:.6em}.custom-label[_ngcontent-%COMP%]{font-size:18px;color:var(--ion-color-dark);margin-bottom:0;display:block}.ionic-selectable-container[_ngcontent-%COMP%]{background:var(--ion-color-light);border-radius:60px;margin-bottom:.5em;padding-top:6px;padding-bottom:2px}.ionic-selectable-container[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]{font-size:18px!important;color:var(--ion-color-gray-alt)!important;margin-left:1.5em;margin-bottom:0;line-height:1}.ionic-selectable-container[_ngcontent-%COMP%]   .ionic-selectable[_ngcontent-%COMP%]{padding-left:1.5em;padding-right:1em;min-height:36px!important}.custom-toolbar-searchbar[_ngcontent-%COMP%]{padding-left:0!important;padding-right:0!important;margin-top:0!important;margin-bottom:.25em!important}.custom-toolbar-searchbar[_ngcontent-%COMP%]   .custom-searchbar[_ngcontent-%COMP%]{background:var(--ion-color-light)!important;height:42px}.custom-toolbar-searchbar[_ngcontent-%COMP%]   .custom-searchbar[_ngcontent-%COMP%]::part(container){padding:0}.custom-ngx-intl-tel-input[_ngcontent-%COMP%]{background:var(--ion-color-light);border-radius:60px;padding:.5em;margin-bottom:1em}.custom-ngx-intl-tel-input[_ngcontent-%COMP%]   .wrapper[_ngcontent-%COMP%]{padding-left:.5em}.custom-ngx-intl-tel-input[_ngcontent-%COMP%]   .wrapper[_ngcontent-%COMP%]   .phoneNumber[_ngcontent-%COMP%]{background:none}.custom-ngx-intl-tel-input[_ngcontent-%COMP%]   ion-label[_ngcontent-%COMP%]{margin-left:1em;font-size:14px!important;color:var(--ion-color-gray-alt)!important}.intl-tel-input-container[_ngcontent-%COMP%]{width:100%}.intl-tel-input-container[_ngcontent-%COMP%]   ion-input[_ngcontent-%COMP%]{width:100%}.intl-tel-input-container[_ngcontent-%COMP%]   ion-input[_ngcontent-%COMP%]   input[_ngcontent-%COMP%]{width:100%}.gc-categories[_ngcontent-%COMP%]{margin:20px 0 8px;padding:0 5px}.gc-categories__scroller[_ngcontent-%COMP%]{display:flex;grid-gap:8px;gap:8px;padding:4px 0 8px;overflow-x:auto;-webkit-overflow-scrolling:touch;scrollbar-width:none}.gc-categories__scroller[_ngcontent-%COMP%]::-webkit-scrollbar{display:none}.gc-chip[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:6px;gap:6px;padding:8px 14px;background:#ffffff;border:1px solid var(--rr-input-border);border-radius:999px;font-family:"Averta",var(--ion-font-family);font-size:13px;font-weight:600;color:var(--ion-color-darkgray-alt);white-space:nowrap;cursor:pointer;flex-shrink:0;height:38px}.gc-chip[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:16px}.gc-chip.is-active[_ngcontent-%COMP%]{background:var(--ion-color-dark);border-color:var(--ion-color-dark);color:#fff}.gift-cards-grid[_ngcontent-%COMP%]{margin-top:1em}.gift-cards-grid[_ngcontent-%COMP%]   ion-col[_ngcontent-%COMP%]{padding:5px}.gift-card-skeleton[_ngcontent-%COMP%]{background:#ffffff;border-radius:16px;border:1px solid #E9ECF4;overflow:hidden}.gift-card-skeleton[_ngcontent-%COMP%]   .skel-logo[_ngcontent-%COMP%]{aspect-ratio:3/2;width:100%;border-radius:0;background:#F3F4F8}.gift-card-skeleton[_ngcontent-%COMP%]   .skel-footer[_ngcontent-%COMP%]{padding:10px;border-top:1px solid #E9ECF4}.gift-card-skeleton[_ngcontent-%COMP%]   .skel-footer[_ngcontent-%COMP%]   .skel-text[_ngcontent-%COMP%]{height:12px;border-radius:6px;width:65%;margin:0 auto;background:#F3F4F8}.gift-card-container[_ngcontent-%COMP%]{background:#ffffff;border-radius:16px;border:1px solid #E9ECF4;box-shadow:0 1px 6px #0000000d;overflow:hidden;position:relative;width:100%;transition:transform .15s ease,box-shadow .15s ease}.gift-card-container[_ngcontent-%COMP%]   .grid-category-badge[_ngcontent-%COMP%]{position:absolute;top:6px;right:6px;display:inline-flex;align-items:center;grid-gap:3px;gap:3px;max-width:calc(100% - 12px);background:rgba(255,255,255,.95);color:var(--ion-color-primary);font-size:9px;font-weight:700;letter-spacing:.2px;padding:3px 7px;border-radius:999px;text-transform:capitalize;box-shadow:0 1px 4px #00000014;pointer-events:none;z-index:2}.gift-card-container[_ngcontent-%COMP%]   .grid-category-badge[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:11px;flex-shrink:0}.gift-card-container[_ngcontent-%COMP%]   .grid-category-badge[_ngcontent-%COMP%]   span[_ngcontent-%COMP%]{white-space:nowrap;overflow:hidden;text-overflow:ellipsis}.gift-card-container[_ngcontent-%COMP%]:active{transform:scale(.97);box-shadow:0 4px 14px rgba(var(--ion-color-primary-rgb),.15)}.gift-card-container[_ngcontent-%COMP%]   .gift-card[_ngcontent-%COMP%]{background-color:transparent;border-radius:0;border:none;box-shadow:none;margin:0;padding:0}.gift-card-container[_ngcontent-%COMP%]   .gift-card[_ngcontent-%COMP%]   .logo-container[_ngcontent-%COMP%]{aspect-ratio:3/2;width:100%;margin:0;background-position:center center!important;background-size:72% auto!important;background-repeat:no-repeat!important}.gift-card-container[_ngcontent-%COMP%]   .gift-card[_ngcontent-%COMP%]   .logo-container.reduce-image[_ngcontent-%COMP%]{background-size:58% auto!important}.gift-card-container[_ngcontent-%COMP%]   .gift-card[_ngcontent-%COMP%]   .description-container[_ngcontent-%COMP%]{border-top:1px solid #E9ECF4;padding:8px 10px}.gift-card-container[_ngcontent-%COMP%]   .gift-card[_ngcontent-%COMP%]   .description-container[_ngcontent-%COMP%]   p[_ngcontent-%COMP%]{white-space:nowrap;overflow:hidden;text-overflow:ellipsis;margin:0;font-size:12px;font-weight:600;color:#1d1f28;letter-spacing:.1px;text-align:center}.empty-state[_ngcontent-%COMP%]{height:60vh;width:100%;display:flex;align-items:center;justify-content:center}.empty-state[_ngcontent-%COMP%]   .description[_ngcontent-%COMP%]{color:var(--ion-color-darkgray-alt);font-size:1.2em;text-align:center;margin-right:1em;margin-left:1em;margin-top:1.5em}.gift-card-name[_ngcontent-%COMP%]{font-weight:bold;color:#004a59;text-align:center;margin-bottom:0;font-size:16px;margin-top:1em;position:relative;bottom:1em}.rr_ionic-selectable-icon[_ngcontent-%COMP%]{position:absolute!important;top:2em!important;right:1.1em;color:var(--ion-color-gray-alt)!important}',
            ],
          })),
          t
        );
      })();
      var et = n(34081),
        nt = n(71276);
      function it(t, e) {
        if ((1 & t && (C.TgZ(0, "ion-badge", 13), C._uU(1), C.qZA()), 2 & t)) {
          const t = C.oxw();
          (C.xp6(1), C.hij(" ", t.giftCardsInCart.length, " "));
        }
      }
      function ot(t, e) {
        1 & t &&
          (C.TgZ(0, "div", 21),
          C._UZ(1, "div", 22),
          C._UZ(2, "div", 23),
          C.qZA());
      }
      function rt(t, e) {
        if (
          (1 & t &&
            (C.ynx(0),
            C.TgZ(1, "div", 14),
            C._UZ(2, "div", 15),
            C.TgZ(3, "div", 16),
            C._UZ(4, "div", 17),
            C._UZ(5, "div", 18),
            C.qZA(),
            C.qZA(),
            C._UZ(6, "div", 19),
            C.YNc(7, ot, 3, 0, "div", 20),
            C.BQk()),
          2 & t)
        ) {
          const t = C.oxw();
          (C.xp6(7), C.Q6J("ngForOf", t.skeletonItems));
        }
      }
      function at(t, e) {
        if (
          (1 & t &&
            (C.TgZ(0, "ion-badge", 35),
            C._UZ(1, "ion-icon", 36),
            C.TgZ(2, "span"),
            C._uU(3),
            C.qZA(),
            C.qZA()),
          2 & t)
        ) {
          const t = C.oxw(3);
          (C.xp6(1),
            C.Q6J("name", t.categoryIcon),
            C.xp6(2),
            C.Oqu(null == t.giftCardsList ? null : t.giftCardsList.category));
        }
      }
      function st(t, e) {
        if ((1 & t && (C.TgZ(0, "span", 37), C._uU(1), C.qZA()), 2 & t)) {
          const t = C.oxw(3);
          (C.xp6(1),
            C.Oqu(
              null == t.giftCardsList ? null : t.giftCardsList.countryName,
            ));
        }
      }
      function ct(t, e) {
        if (1 & t) {
          const t = C.EpF();
          (C.TgZ(0, "div", 27),
            C._UZ(1, "div", 28),
            C.TgZ(2, "div", 29),
            C.TgZ(3, "div", 30),
            C._UZ(4, "h2", 31),
            C.YNc(5, at, 4, 2, "ion-badge", 32),
            C.qZA(),
            C.YNc(6, st, 2, 1, "span", 33),
            C.TgZ(7, "a", 34),
            C.NdJ("click", function () {
              return (C.CHM(t), C.oxw(2).showDetails());
            }),
            C._uU(8),
            C.ALo(9, "translate"),
            C.qZA(),
            C.qZA(),
            C.qZA());
        }
        if (2 & t) {
          const t = C.oxw(2);
          (C.xp6(1),
            C.Udp(
              "background",
              "url(" +
                (null == t.giftCardsList ? null : t.giftCardsList.brand_logo) +
                ")",
            ),
            C.xp6(3),
            C.Q6J(
              "innerHTML",
              null == t.giftCardsList ? null : t.giftCardsList.brand_name,
              C.oJD,
            ),
            C.xp6(1),
            C.Q6J(
              "ngIf",
              null == t.giftCardsList ? null : t.giftCardsList.category,
            ),
            C.xp6(1),
            C.Q6J(
              "ngIf",
              null == t.giftCardsList ? null : t.giftCardsList.countryName,
            ),
            C.xp6(2),
            C.Oqu(C.lcZ(9, 6, "gift_card_item_page.see_more_details")));
        }
      }
      function lt(t, e) {
        (1 & t &&
          (C.TgZ(0, "ion-row", 38),
          C.TgZ(1, "h2"),
          C._uU(2),
          C.ALo(3, "translate"),
          C.qZA(),
          C.qZA()),
          2 & t &&
            (C.xp6(2),
            C.hij(
              "",
              C.lcZ(3, 1, "gift_card_item_page.select_card_type"),
              ":",
            )));
      }
      function dt(t, e) {
        if ((1 & t && C._UZ(0, "span", 50), 2 & t)) {
          const t = C.oxw().$implicit;
          C.Q6J("innerHTML", t.display_text, C.oJD);
        }
      }
      function gt(t, e) {
        if ((1 & t && C._UZ(0, "ion-badge", 51), 2 & t)) {
          const t = C.oxw().$implicit;
          C.Q6J("innerHTML", t.discount_label, C.oJD);
        }
      }
      function ut(t, e) {
        if ((1 & t && C._UZ(0, "span", 52), 2 & t)) {
          const t = C.oxw().$implicit;
          C.Q6J("innerHTML", t.display_discount, C.oJD);
        }
      }
      const pt = function (t) {
        return { active: t };
      };
      function ft(t, e) {
        if (1 & t) {
          const t = C.EpF();
          (C.TgZ(0, "div", 39),
            C.NdJ("click", function () {
              const e = C.CHM(t),
                n = e.$implicit,
                i = e.index;
              return C.oxw(2).selectPrice(n, i);
            }),
            C.TgZ(1, "ion-card", 40),
            C.TgZ(2, "div", 41),
            C.TgZ(3, "div", 42),
            C._UZ(4, "span", 43),
            C.TgZ(5, "span", 44),
            C._uU(6),
            C.ALo(7, "translate"),
            C.qZA(),
            C.YNc(8, dt, 1, 1, "span", 45),
            C.qZA(),
            C.TgZ(9, "div", 46),
            C.YNc(10, gt, 1, 1, "ion-badge", 47),
            C.YNc(11, ut, 1, 1, "span", 48),
            C._UZ(12, "span", 49),
            C.TgZ(13, "span", 44),
            C._uU(14),
            C.ALo(15, "translate"),
            C.qZA(),
            C.qZA(),
            C.qZA(),
            C.qZA(),
            C.qZA());
        }
        if (2 & t) {
          const t = e.$implicit,
            n = e.index,
            i = C.oxw(2);
          (C.Q6J("ngClass", C.VKq(14, pt, n === i.selectedPriceIndex)),
            C.xp6(1),
            C.ekj("has-discount", t.display_discount),
            C.xp6(3),
            C.Q6J("innerHTML", t.display_value, C.oJD),
            C.xp6(2),
            C.Oqu(C.lcZ(7, 10, "gift_card_item_page.card_value")),
            C.xp6(2),
            C.Q6J("ngIf", t.display_text),
            C.xp6(2),
            C.Q6J("ngIf", t.discount_label),
            C.xp6(1),
            C.Q6J("ngIf", t.display_discount),
            C.xp6(1),
            C.Q6J("innerHTML", t.display_price, C.oJD),
            C.xp6(2),
            C.Oqu(C.lcZ(15, 12, "gift_card_item_page.you_pay")));
        }
      }
      function ht(t, e) {
        if (
          (1 & t &&
            (C.ynx(0),
            C.YNc(1, ct, 10, 8, "div", 24),
            C.YNc(2, lt, 4, 3, "ion-row", 25),
            C.YNc(3, ft, 16, 16, "div", 26),
            C.BQk()),
          2 & t)
        ) {
          const t = C.oxw();
          (C.xp6(1),
            C.Q6J("ngIf", t.giftCardsList),
            C.xp6(1),
            C.Q6J(
              "ngIf",
              t.giftCardsList &&
                (null == t.giftCardsList
                  ? null
                  : t.giftCardsList.prices.length),
            ),
            C.xp6(1),
            C.Q6J(
              "ngForOf",
              null == t.giftCardsList ? null : t.giftCardsList.prices,
            )("ngForTrackBy", t.trackByIndex));
        }
      }
      function mt(t, e) {
        (1 & t &&
          (C.TgZ(0, "div", 53),
          C.TgZ(1, "div", 54),
          C._UZ(2, "ion-icon", 55),
          C.TgZ(3, "span"),
          C._uU(4),
          C.ALo(5, "translate"),
          C.qZA(),
          C.qZA(),
          C.qZA()),
          2 & t &&
            (C.xp6(4),
            C.Oqu(C.lcZ(5, 1, "gift_card_item_page.no_hidden_fees"))));
      }
      function Ct(t, e) {
        if (1 & t) {
          const t = C.EpF();
          (C.TgZ(0, "ion-button", 56),
            C.NdJ("click", function () {
              C.CHM(t);
              const e = C.oxw();
              return e.addGiftCardToCart(e.selectedPrice);
            }),
            C._UZ(1, "ion-icon", 57),
            C._uU(2),
            C.ALo(3, "translate"),
            C.qZA());
        }
        2 & t &&
          (C.xp6(2),
          C.hij(" ", C.lcZ(3, 1, "gift_card_item_page.add_to_cart"), " "));
      }
      const _t = function (t) {
          return { "header-bg": t };
        },
        bt = [
          { path: "", component: tt },
          {
            path: ":countryCode/:providerId/:vendor",
            component: (() => {
              class t {
                constructor(t, e, n, i, o, r, a, s, c, l) {
                  ((this.navCtrl = t),
                    (this._translate = e),
                    (this._analyticsService = n),
                    (this.alertCtrl = i),
                    (this.modalCtrl = o),
                    (this.platform = r),
                    (this._route = a),
                    (this._giftCardService = s),
                    (this._utilsService = c),
                    (this._topupService = l),
                    (this.scrollHeader = !1),
                    (this.isLoadingCards = !0),
                    (this.skeletonItems = Array(3)),
                    (this.selectedPrice = null),
                    (this.selectedPriceIndex = -1),
                    (this.presetFaceValueUsd = null),
                    (this.giftCardsList = null),
                    (this.giftCardsInCart = []),
                    (this.CATEGORY_ICONS = {
                      "clothing & accessories": "shirt-outline",
                      "gaming & entertainment": "game-controller-outline",
                      gaming: "game-controller-outline",
                      entertainment: "film-outline",
                      "travel & experience": "airplane-outline",
                      travel: "airplane-outline",
                      restaurant: "restaurant-outline",
                      restaurants: "restaurant-outline",
                      "digital apps": "apps-outline",
                      "general merchandise": "bag-handle-outline",
                      shopping: "bag-handle-outline",
                      retail: "bag-handle-outline",
                      "food & beverage": "fast-food-outline",
                      food: "fast-food-outline",
                      "home & garden": "home-outline",
                      supermarket: "cart-outline",
                      groceries: "cart-outline",
                      utilities: "flash-outline",
                      "health & beauty": "heart-outline",
                      beauty: "heart-outline",
                      electronics: "hardware-chip-outline",
                      "sports & outdoors": "football-outline",
                      sports: "football-outline",
                      "auto & moto": "car-outline",
                    }),
                    (this.providerId =
                      this._route.snapshot.paramMap.get("providerId")),
                    (this.countryCode =
                      this._route.snapshot.paramMap.get("countryCode")),
                    (this.vendor =
                      this._route.snapshot.paramMap.get("vendor")));
                  const d =
                    this._route.snapshot.queryParamMap.get(
                      "presetFaceValueUsd",
                    );
                  this.presetFaceValueUsd = null !== d ? parseFloat(d) : null;
                }
                get categoryIcon() {
                  var t;
                  const e = (
                    (null === (t = this.giftCardsList) || void 0 === t
                      ? void 0
                      : t.category) || ""
                  )
                    .toLowerCase()
                    .trim();
                  if (!e) return null;
                  if (this.CATEGORY_ICONS[e]) return this.CATEGORY_ICONS[e];
                  for (const n of Object.keys(this.CATEGORY_ICONS))
                    if (-1 !== e.indexOf(n)) return this.CATEGORY_ICONS[n];
                  return "pricetag-outline";
                }
                ionViewDidEnter() {
                  (this.getGiftCardsByProviderCode(),
                    this.loadGiftCardsInCart(),
                    this.platform.ready().then(() => {
                      (this._analyticsService.setFirebaseScreenName(
                        "eGift_items",
                        "GiftCardPage_Items",
                      ),
                        this._analyticsService.logFirebaseEvent(
                          this._analyticsService.CUSTOM_EVENTS
                            .RR_PAGE_VIEW_EGIFT_ITEMS,
                        ),
                        this._analyticsService.logFacebookEvent(
                          this._analyticsService.FACEBOOK_EVENTS.CONTENT_VIEW,
                          {
                            fb_content_type: "eGift_items",
                            provider_id: this.providerId || "",
                            country_code: this.countryCode || "",
                            vendor: this.vendor || "",
                          },
                        ));
                    }));
                }
                getGiftCardsByProviderCode() {
                  ((this.isLoadingCards = !0),
                    this._giftCardService
                      .getGiftCardsByProviderCode(
                        this.countryCode,
                        this.providerId,
                        this.vendor,
                      )
                      .subscribe(
                        (t) => {
                          var e, n;
                          if (
                            !(null === (e = null == t ? void 0 : t.items) ||
                            void 0 === e
                              ? void 0
                              : e.length)
                          )
                            return (
                              (this.isLoadingCards = !1),
                              this._utilsService.showErrorAlert(
                                this._utilsService.messages.GENERAL_ERROR,
                              ),
                              void this.goBack()
                            );
                          ((this.giftCardsList = t.items[0]),
                            (this.brandDescription =
                              t.items[0].brand_description),
                            (this.redemptionInstructions =
                              null ===
                                (n = t.items[0].redemption_instructions) ||
                              void 0 === n
                                ? void 0
                                : n[0]),
                            (this.isLoadingCards = !1),
                            this.applyPresetFaceValue());
                        },
                        (t) => {
                          ((this.isLoadingCards = !1),
                            this._utilsService.showErrorAlert(
                              this._utilsService.messages.GENERAL_ERROR,
                            ),
                            this.goBack());
                        },
                      ));
                }
                goBack() {
                  this.navCtrl.navigateBack("/gift-card");
                }
                showDetails() {
                  var t, e, n, i;
                  return (0, c.mG)(this, void 0, void 0, function* () {
                    yield (yield this.modalCtrl.create({
                      component: et.k,
                      cssClass: "gift-card-info-modal custom-transparent-modal",
                      componentProps: {
                        title: this._translate.instant(
                          "gift_card_item_page.how_it_works",
                        ),
                        brandName:
                          (null === (t = this.giftCardsList) || void 0 === t
                            ? void 0
                            : t.brand_name) || "",
                        brandLogo:
                          (null === (e = this.giftCardsList) || void 0 === e
                            ? void 0
                            : e.brand_logo) || "",
                        description: this.brandDescription || "",
                        instructions:
                          (null === (n = this.redemptionInstructions) ||
                          void 0 === n
                            ? void 0
                            : n.redemptionInstructions) || "",
                        terms:
                          (null === (i = this.redemptionInstructions) ||
                          void 0 === i
                            ? void 0
                            : i.terms) || "",
                      },
                    })).present();
                  });
                }
                loadGiftCardsInCart() {
                  this._giftCardService.getGiftCardsInCart().then((t) => {
                    this.giftCardsInCart = t;
                  });
                }
                addGiftCardToCart(t) {
                  let e = Object.assign({}, this.giftCardsList);
                  delete e.prices;
                  let n = Object.assign(Object.assign({}, e), t);
                  (this.logAddToCartEvent(n),
                    this._giftCardService.addGiftCardToCart(n),
                    this.goToGiftCardSummary());
                }
                logAddToCartEvent(t) {
                  const e = {
                    currency: t.currency || "USD",
                    value: t.amount || 0,
                    items: [
                      this._giftCardService.getVoucherInfoForAnalyticService(
                        t,
                        "FIREBASE",
                      ),
                    ],
                  };
                  this._analyticsService.logFirebaseEvent(
                    this._analyticsService.FIREBASE_EVENTS.ADD_TO_CART,
                    e,
                  );
                  const n =
                    this._giftCardService.getVoucherInfoForAnalyticService(
                      t,
                      "FACEBOOK",
                      "fb_mobile_add_to_cart",
                    );
                  (this._analyticsService.logFacebookEvent(
                    this._analyticsService.FACEBOOK_EVENTS.ADD_TO_CART,
                    n,
                  ),
                    this._analyticsService.trackCustomerIoEvent(
                      "cart_add_to_cart",
                      {
                        product_type: "gift_card",
                        provider_code: t.provider_code || "",
                        provider_name: t.brand_name || "",
                        sku_code: t.sku_code || "",
                        country_code: t.region_code || this.countryCode || "",
                        vendor: t.vendor || this.vendor || "",
                        face_value: t.face_value || 0,
                        final_price: t.final_price || 0,
                        currency: t.currency || "USD",
                      },
                    ));
                }
                goToGiftCardSummary() {
                  this.navCtrl.navigateForward("/gift-card-summary", {
                    queryParams: {},
                  });
                }
                onScroll(t) {
                  this.scrollHeader = t.detail.scrollTop >= l.V;
                }
                applyPresetFaceValue() {
                  var t;
                  if (
                    null === this.presetFaceValueUsd ||
                    !this.presetFaceValueUsd
                  )
                    return;
                  const e =
                    (null === (t = this.giftCardsList) || void 0 === t
                      ? void 0
                      : t.prices) || [];
                  for (let n = 0; n < e.length; n++) {
                    const t = parseFloat(e[n].face_value);
                    if (
                      !isNaN(t) &&
                      Math.abs(t - this.presetFaceValueUsd) < 0.01
                    )
                      return void this.selectPrice(e[n], n);
                  }
                }
                selectPrice(t, e) {
                  ((this.selectedPrice = t), (this.selectedPriceIndex = e));
                }
                trackByIndex(t) {
                  return t;
                }
              }
              return (
                (t.ɵfac = function (e) {
                  return new (e || t)(
                    C.Y36(a.SH),
                    C.Y36(r.sK),
                    C.Y36(x.y),
                    C.Y36(a.Br),
                    C.Y36(a.IN),
                    C.Y36(a.t4),
                    C.Y36(s.gz),
                    C.Y36(b.M),
                    C.Y36(_.F),
                    C.Y36(nt.F),
                  );
                }),
                (t.ɵcmp = C.Xpm({
                  type: t,
                  selectors: [["app-gift-card-item"]],
                  viewQuery: function (t, e) {
                    if ((1 & t && C.Gf(a.W2, 5), 2 & t)) {
                      let t;
                      C.iGM((t = C.CRH())) && (e.content = t.first);
                    }
                  },
                  decls: 19,
                  vars: 14,
                  consts: [
                    [3, "ngClass"],
                    ["slot", "start"],
                    [
                      "shape",
                      "round",
                      "fill",
                      "solid",
                      1,
                      "circle-btn",
                      3,
                      "click",
                    ],
                    ["src", "assets/imgs/arrow_back.svg"],
                    ["slot", "end"],
                    [1, "cart-button", 3, "disabled", "click"],
                    [3, "src"],
                    ["slot", "end", "class", "cart-badge", 4, "ngIf"],
                    [1, "ion-padding", 3, "scrollEvents", "ionScroll"],
                    [4, "ngIf"],
                    [1, "ion-no-border", "gift-item-footer"],
                    ["class", "trust-badge-wrap", 4, "ngIf"],
                    [
                      "class",
                      "custom-btn custom-blue-btn rr-fade-in",
                      3,
                      "click",
                      4,
                      "ngIf",
                    ],
                    ["slot", "end", 1, "cart-badge"],
                    [1, "skel-brand-header"],
                    [1, "skel-brand-logo", "skel-shimmer"],
                    [1, "skel-brand-info"],
                    [1, "skel-brand-name", "skel-shimmer"],
                    [1, "skel-brand-link", "skel-shimmer"],
                    [1, "skel-section-label", "skel-shimmer"],
                    ["class", "skel-price-row", 4, "ngFor", "ngForOf"],
                    [1, "skel-price-row"],
                    [1, "skel-value-left", "skel-shimmer"],
                    [1, "skel-value-right", "skel-shimmer"],
                    ["class", "brand-header rr-fade-in", 4, "ngIf"],
                    ["class", "title-container", 4, "ngIf"],
                    [
                      "class",
                      "gift-card-container rr-fade-in",
                      3,
                      "ngClass",
                      "click",
                      4,
                      "ngFor",
                      "ngForOf",
                      "ngForTrackBy",
                    ],
                    [1, "brand-header", "rr-fade-in"],
                    [1, "brand-logo"],
                    [1, "brand-info"],
                    [1, "brand-name-row"],
                    [1, "brand-name", 3, "innerHTML"],
                    ["class", "category-badge", 4, "ngIf"],
                    ["class", "brand-country", 4, "ngIf"],
                    [3, "click"],
                    [1, "category-badge"],
                    [3, "name"],
                    [1, "brand-country"],
                    [1, "title-container"],
                    [
                      1,
                      "gift-card-container",
                      "rr-fade-in",
                      3,
                      "ngClass",
                      "click",
                    ],
                    [1, "gift-card"],
                    [1, "footer"],
                    [1, "value-block"],
                    [1, "value", 3, "innerHTML"],
                    [1, "caption-label"],
                    ["class", "subtitle", 3, "innerHTML", 4, "ngIf"],
                    [1, "price-block"],
                    [
                      "class",
                      "discount-badge",
                      "color",
                      "warning",
                      3,
                      "innerHTML",
                      4,
                      "ngIf",
                    ],
                    ["class", "price-before", 3, "innerHTML", 4, "ngIf"],
                    [1, "value", "price-value", 3, "innerHTML"],
                    [1, "subtitle", 3, "innerHTML"],
                    ["color", "warning", 1, "discount-badge", 3, "innerHTML"],
                    [1, "price-before", 3, "innerHTML"],
                    [1, "trust-badge-wrap"],
                    [1, "trust-badge"],
                    ["name", "shield-checkmark-outline"],
                    [
                      1,
                      "custom-btn",
                      "custom-blue-btn",
                      "rr-fade-in",
                      3,
                      "click",
                    ],
                    ["name", "cart-outline", "slot", "start"],
                  ],
                  template: function (t, e) {
                    (1 & t &&
                      (C.TgZ(0, "ion-header", 0),
                      C.TgZ(1, "ion-toolbar"),
                      C.TgZ(2, "ion-buttons", 1),
                      C.TgZ(3, "ion-button", 2),
                      C.NdJ("click", function () {
                        return e.goBack();
                      }),
                      C._UZ(4, "ion-icon", 3),
                      C.qZA(),
                      C.qZA(),
                      C.TgZ(5, "ion-title"),
                      C._uU(6),
                      C.ALo(7, "translate"),
                      C.qZA(),
                      C.TgZ(8, "ion-buttons", 4),
                      C.TgZ(9, "ion-button", 5),
                      C.NdJ("click", function () {
                        return e.goToGiftCardSummary();
                      }),
                      C.TgZ(10, "div"),
                      C._UZ(11, "ion-icon", 6),
                      C.YNc(12, it, 2, 1, "ion-badge", 7),
                      C.qZA(),
                      C.qZA(),
                      C.qZA(),
                      C.qZA(),
                      C.qZA(),
                      C.TgZ(13, "ion-content", 8),
                      C.NdJ("ionScroll", function (t) {
                        return e.onScroll(t);
                      }),
                      C.YNc(14, rt, 8, 1, "ng-container", 9),
                      C.YNc(15, ht, 4, 4, "ng-container", 9),
                      C.qZA(),
                      C.TgZ(16, "ion-footer", 10),
                      C.YNc(17, mt, 6, 3, "div", 11),
                      C.YNc(18, Ct, 4, 3, "ion-button", 12),
                      C.qZA()),
                      2 & t &&
                        (C.Q6J("ngClass", C.VKq(12, _t, e.scrollHeader)),
                        C.xp6(6),
                        C.hij(" ", C.lcZ(7, 10, "gift_card_page.title"), "\n"),
                        C.xp6(3),
                        C.Q6J("disabled", !e.giftCardsInCart.length),
                        C.xp6(2),
                        C.Q6J(
                          "src",
                          e.giftCardsInCart.length
                            ? "assets/imgs/cart_added.svg"
                            : "assets/imgs/cart.svg",
                        ),
                        C.xp6(1),
                        C.Q6J("ngIf", e.giftCardsInCart.length),
                        C.xp6(1),
                        C.Q6J("scrollEvents", !0),
                        C.xp6(1),
                        C.Q6J("ngIf", e.isLoadingCards),
                        C.xp6(1),
                        C.Q6J("ngIf", !e.isLoadingCards),
                        C.xp6(2),
                        C.Q6J(
                          "ngIf",
                          !e.isLoadingCards &&
                            (null == e.giftCardsList ||
                            null == e.giftCardsList.prices
                              ? null
                              : e.giftCardsList.prices.length),
                        ),
                        C.xp6(1),
                        C.Q6J("ngIf", e.selectedPrice)));
                  },
                  directives: [
                    a.Gu,
                    i.mk,
                    a.sr,
                    a.Sm,
                    a.YG,
                    a.gu,
                    a.wd,
                    i.O5,
                    a.W2,
                    a.fr,
                    a.yp,
                    i.sg,
                    a.Nd,
                    a.PM,
                  ],
                  pipes: [r.X$],
                  styles: [
                    'ion-content[_ngcontent-%COMP%]{--background: var(--default-gray-gradient) !important}ion-content[_ngcontent-%COMP%]::part(scroll){padding-bottom:120px}ion-header[_ngcontent-%COMP%]   .title-default[_ngcontent-%COMP%]{padding-inline:0}.title-container[_ngcontent-%COMP%]{margin-bottom:.75rem}.title-container[_ngcontent-%COMP%]   h2[_ngcontent-%COMP%]{font-size:1em;margin:0 0 0 4px;color:var(--ion-color-darkgray-alt)}.skel-brand-header[_ngcontent-%COMP%]{background:#ffffff;border-radius:16px;border:1px solid #E9ECF4;box-shadow:0 1px 6px #0000000d;display:flex;align-items:center;grid-gap:14px;gap:14px;padding:16px;margin-bottom:16px}.skel-brand-header[_ngcontent-%COMP%]   .skel-brand-logo[_ngcontent-%COMP%]{flex:0 0 64px;width:64px;height:64px;border-radius:12px}.skel-brand-header[_ngcontent-%COMP%]   .skel-brand-info[_ngcontent-%COMP%]{flex:1;display:flex;flex-direction:column;grid-gap:8px;gap:8px}.skel-brand-header[_ngcontent-%COMP%]   .skel-brand-info[_ngcontent-%COMP%]   .skel-brand-name[_ngcontent-%COMP%]{height:18px;border-radius:6px;width:55%}.skel-brand-header[_ngcontent-%COMP%]   .skel-brand-info[_ngcontent-%COMP%]   .skel-brand-link[_ngcontent-%COMP%]{height:13px;border-radius:6px;width:35%}.skel-section-label[_ngcontent-%COMP%]{height:14px;border-radius:6px;width:50%;margin:0 4px 12px}.skel-price-row[_ngcontent-%COMP%]{background:#ffffff;border-radius:16px;border:1px solid #E9ECF4;box-shadow:0 1px 6px #0000000d;display:flex;align-items:center;justify-content:space-between;padding:16px;margin-bottom:12px}.skel-price-row[_ngcontent-%COMP%]   .skel-value-left[_ngcontent-%COMP%]{height:22px;border-radius:6px;width:32%}.skel-price-row[_ngcontent-%COMP%]   .skel-value-right[_ngcontent-%COMP%]{height:20px;border-radius:6px;width:22%}.brand-header[_ngcontent-%COMP%]{background:#ffffff;border-radius:16px;border:1px solid #E9ECF4;box-shadow:0 1px 6px #0000000d;display:flex;align-items:center;grid-gap:14px;gap:14px;padding:16px;margin-bottom:16px}.brand-header[_ngcontent-%COMP%]   .brand-logo[_ngcontent-%COMP%]{flex:0 0 64px;width:64px;height:64px;background-position:center center!important;background-repeat:no-repeat!important;background-size:contain!important;border-radius:12px;background-color:#f8f9fc;border:1px solid #E9ECF4}.brand-header[_ngcontent-%COMP%]   .brand-info[_ngcontent-%COMP%]{flex:1;min-width:0}.brand-header[_ngcontent-%COMP%]   .brand-info[_ngcontent-%COMP%]   .brand-name-row[_ngcontent-%COMP%]{display:flex;align-items:center;flex-wrap:wrap;grid-gap:8px;gap:8px;margin-bottom:4px}.brand-header[_ngcontent-%COMP%]   .brand-info[_ngcontent-%COMP%]   .brand-name[_ngcontent-%COMP%]{font-family:"Averta";font-size:18px;font-weight:700;color:#1d1f28;margin:0}.brand-header[_ngcontent-%COMP%]   .brand-info[_ngcontent-%COMP%]   .category-badge[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:4px;gap:4px;background:rgba(105,87,245,.12);color:var(--ion-color-primary);font-size:11px;font-weight:600;padding:4px 9px;border-radius:999px;text-transform:capitalize;letter-spacing:.2px}.brand-header[_ngcontent-%COMP%]   .brand-info[_ngcontent-%COMP%]   .category-badge[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:13px}.brand-header[_ngcontent-%COMP%]   .brand-info[_ngcontent-%COMP%]   .brand-country[_ngcontent-%COMP%]{display:block;font-size:12px;color:var(--ion-color-gray-alt);margin:2px 0 4px}.brand-header[_ngcontent-%COMP%]   .brand-info[_ngcontent-%COMP%]   a[_ngcontent-%COMP%]{font-size:13px;color:var(--ion-color-primary)}.gift-card-container[_ngcontent-%COMP%]{width:100%;margin-bottom:12px;cursor:pointer;transition:transform .12s ease}.gift-card-container[_ngcontent-%COMP%]:active{transform:scale(.98)}.gift-card-container.active[_ngcontent-%COMP%]   .gift-card[_ngcontent-%COMP%]{border:2px solid var(--ion-color-primary);box-shadow:0 4px 14px rgba(var(--ion-color-primary-rgb),.18)}.gift-card-container[_ngcontent-%COMP%]   .gift-card[_ngcontent-%COMP%]{position:relative;border-radius:16px;border:1px solid #E9ECF4;box-shadow:0 1px 6px #0000000d;margin:0;padding:0;overflow:hidden;transition:border .15s ease,box-shadow .15s ease}.gift-card-container[_ngcontent-%COMP%]   .gift-card[_ngcontent-%COMP%]   .footer[_ngcontent-%COMP%]{padding:16px;display:flex;justify-content:space-between;align-items:center;grid-gap:12px;gap:12px}.gift-card-container[_ngcontent-%COMP%]   .gift-card[_ngcontent-%COMP%]   .footer[_ngcontent-%COMP%]   .value-block[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:flex-start;grid-gap:2px;gap:2px;min-width:0;flex:1}.gift-card-container[_ngcontent-%COMP%]   .gift-card[_ngcontent-%COMP%]   .footer[_ngcontent-%COMP%]   .value[_ngcontent-%COMP%]{font-weight:800;color:var(--ion-color-primary);font-size:1.4em;margin:0;line-height:1.1}.gift-card-container[_ngcontent-%COMP%]   .gift-card[_ngcontent-%COMP%]   .footer[_ngcontent-%COMP%]   .caption-label[_ngcontent-%COMP%]{font-size:.7em;font-weight:500;color:var(--ion-color-gray-alt);letter-spacing:.2px;margin-top:2px;line-height:1.1}.gift-card-container[_ngcontent-%COMP%]   .gift-card[_ngcontent-%COMP%]   .footer[_ngcontent-%COMP%]   .subtitle[_ngcontent-%COMP%]{font-size:.78em;font-weight:500;color:#1d1f28;line-height:1.25;word-break:break-word}.gift-card-container[_ngcontent-%COMP%]   .gift-card[_ngcontent-%COMP%]   .footer[_ngcontent-%COMP%]   .price-block[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:flex-end;grid-gap:2px;gap:2px;min-width:0}.gift-card-container[_ngcontent-%COMP%]   .gift-card[_ngcontent-%COMP%]   .footer[_ngcontent-%COMP%]   .discount-badge[_ngcontent-%COMP%]{font-size:.65em;font-weight:700;padding:3px 7px;border-radius:999px;line-height:1.2}.gift-card-container[_ngcontent-%COMP%]   .gift-card[_ngcontent-%COMP%]   .footer[_ngcontent-%COMP%]   .price-before[_ngcontent-%COMP%]{font-size:.8em;color:var(--ion-color-gray-alt);text-decoration:line-through;line-height:1}.gift-card-container[_ngcontent-%COMP%]   .gift-card[_ngcontent-%COMP%]   .footer[_ngcontent-%COMP%]   .price-value[_ngcontent-%COMP%]{color:var(--ion-color-darkgray-alt);font-size:1.2em;font-weight:600}.gift-card-container[_ngcontent-%COMP%]   .gift-card.has-discount[_ngcontent-%COMP%]   .price-value[_ngcontent-%COMP%]{color:var(--ion-color-primary)}.gift-item-footer[_ngcontent-%COMP%]   .trust-badge-wrap[_ngcontent-%COMP%]{width:100%;text-align:center;margin-bottom:8px}.gift-item-footer[_ngcontent-%COMP%]   .trust-badge[_ngcontent-%COMP%]{display:inline-flex;flex-direction:row;align-items:center;grid-gap:6px;gap:6px;padding:6px 12px;background:rgba(var(--ion-color-primary-rgb),.1);border-radius:999px;font-size:12px;font-weight:600;color:var(--ion-color-primary);line-height:1;white-space:nowrap}.gift-item-footer[_ngcontent-%COMP%]   .trust-badge[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:14px;flex-shrink:0}.gift-item-footer[_ngcontent-%COMP%]   .trust-badge[_ngcontent-%COMP%]   span[_ngcontent-%COMP%]{line-height:1}.gift-item-footer[_ngcontent-%COMP%]   ion-button[_ngcontent-%COMP%]{width:80%;margin:0 auto 8px;display:flex}',
                  ],
                })),
                t
              );
            })(),
          },
        ];
      let xt = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = C.oAB({ type: t })),
          (t.ɵinj = C.cJS({ imports: [[s.Bz.forChild(bt)], s.Bz] })),
          t
        );
      })();
      var vt = n(93319),
        yt = n(22522),
        Ot = n(54364);
      let Pt = (() => {
        class t {}
        return (
          (t.ɵfac = function (e) {
            return new (e || t)();
          }),
          (t.ɵmod = C.oAB({ type: t })),
          (t.ɵinj = C.cJS({
            imports: [
              [i.ez, o.u5, o.UX, r.aw, a.Pc, xt, P.J7, vt.UV, yt.D, Ot.V],
            ],
          })),
          t
        );
      })();
    },
  },
]);
