"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [4486],
  {
    34486: function (t, e, a) {
      a.d(e, {
        D: function () {
          return g;
        },
      });
      var i = a(91841),
        o = a(25917),
        n = a(35758),
        r = a(94402),
        s = a(88002),
        c = a(5304),
        u = a(9643),
        d = a(43190),
        l = a(50970),
        p = a(88720);
      class g {
        constructor(t) {
          ((this.http = t),
            (this.nearbyCache$ = null),
            (this.popularCache$ = null));
        }
        formatTime12h(t) {
          if (!t || !/^\d{1,2}:\d{2}/.test(t)) return t || "";
          const [e, a] = t.split(":"),
            i = parseInt(e, 10),
            o = (a || "").slice(0, 2).padStart(2, "0");
          return isNaN(i)
            ? t
            : `${0 === i ? 12 : i > 12 ? i - 12 : i}:${o} ${i >= 12 ? "PM" : "AM"}`;
        }
        getHomePayload() {
          const t = this.http.get(g.BASE + "/destinations").pipe(
              (0, s.U)((t) =>
                t && t.destinations && t.destinations.length
                  ? t.destinations
                  : this.mockFeaturedDestinations(),
              ),
              (0, c.K)(() => (0, o.of)(this.mockFeaturedDestinations())),
            ),
            e = this.getInspiredByYou();
          return (0, n.D)([t, e]).pipe(
            (0, s.U)(([t, e]) => ({
              featuredDestinations: t,
              trendingProducts: this.mockTrendingProducts(),
              inspiredByYou: e,
              categories: this.mockCategories(),
            })),
            (0, c.K)(() =>
              (0, o.of)({
                featuredDestinations: this.mockFeaturedDestinations(),
                trendingProducts: this.mockTrendingProducts(),
                inspiredByYou: this.mockInspiredByYou(),
                categories: this.mockCategories(),
              }),
            ),
          );
        }
        getFeaturedDestinations() {
          return this.http.get(g.BASE + "/destinations").pipe(
            (0, s.U)((t) =>
              t && t.destinations
                ? t.destinations
                : this.mockFeaturedDestinations(),
            ),
            (0, c.K)(() => (0, o.of)(this.mockFeaturedDestinations())),
          );
        }
        getTrendingProducts() {
          return (0, o.of)(this.mockTrendingProducts());
        }
        getInspiredByYou() {
          return this.http.get(g.BASE + "/inspired-by-you").pipe(
            (0, s.U)((t) =>
              t && t.products && t.products.length ? t : { products: [] },
            ),
            (0, c.K)(() => (0, o.of)({ products: [] })),
          );
        }
        getCategories() {
          return this.mockCategories();
        }
        autocompleteDestinations(t, e = 8) {
          const a = { q: t, limit: String(e) };
          return this.http
            .get(g.BASE + "/destinations/autocomplete", { params: a })
            .pipe(
              (0, s.U)((t) => (t && t.destinations) || []),
              (0, c.K)(() => (0, o.of)([])),
            );
        }
        getNearbyDestinations() {
          return (
            this.nearbyCache$ ||
              (this.nearbyCache$ = this.http
                .get(g.BASE + "/destinations/nearby")
                .pipe(
                  (0, s.U)((t) => (t && t.destinations) || []),
                  (0, c.K)(() => (0, o.of)([])),
                  (0, u.d)({ bufferSize: 1, refCount: !1 }),
                )),
            this.nearbyCache$
          );
        }
        getPopularDestinations() {
          return (
            this.popularCache$ ||
              (this.popularCache$ = this.http
                .get(g.BASE + "/destinations/popular")
                .pipe(
                  (0, s.U)((t) => (t && t.destinations) || []),
                  (0, c.K)(() => (0, o.of)([])),
                  (0, u.d)({ bufferSize: 1, refCount: !1 }),
                )),
            this.popularCache$
          );
        }
        invalidateSuggestCache() {
          ((this.nearbyCache$ = null), (this.popularCache$ = null));
        }
        search(t) {
          const e = {};
          return (
            Object.keys(t || {}).forEach((a) => {
              const i = t[a];
              null != i &&
                (e[a] = "object" == typeof i ? JSON.stringify(i) : String(i));
            }),
            this.http
              .get(g.BASE + "/search", { params: e })
              .pipe(
                (0, c.K)(() =>
                  (0, o.of)({ totalCount: 0, products: [], nextCursor: null }),
                ),
              )
          );
        }
        getProductDetail(t) {
          return this.isMockProductCode(t)
            ? (0, o.of)(this.mockProductDetail(t))
            : this.http
                .get(g.BASE + "/" + encodeURIComponent(t))
                .pipe((0, c.K)(() => (0, o.of)(this.mockProductDetail(t))));
        }
        getProductReviews(t, e = 1, a = 10) {
          if (this.isMockProductCode(t))
            return (0, o.of)({
              reviews: [],
              ratingBreakdown: { 5: 0, 4: 0, 3: 0, 2: 0, 1: 0 },
              totalCount: 0,
              sources: [],
            });
          const i = { start: String(e), count: String(a) };
          return this.http
            .get(g.BASE + "/" + encodeURIComponent(t) + "/reviews", {
              params: i,
            })
            .pipe(
              (0, c.K)(() =>
                (0, o.of)({
                  reviews: [],
                  ratingBreakdown: { 5: 0, 4: 0, 3: 0, 2: 0, 1: 0 },
                  totalCount: 0,
                  sources: [],
                }),
              ),
            );
        }
        checkAvailability(t, e) {
          return this.isMockProductCode(t)
            ? (0, r.D)(this.mockAvailability(t, e))
            : this.http.post(
                g.BASE + "/" + encodeURIComponent(t) + "/availability",
                JSON.stringify(e),
                { headers: g.JSON_HEADERS },
              );
        }
        getDestinationBySlug(t) {
          return this.http
            .get(g.BASE + "/destinations/by-slug/" + encodeURIComponent(t))
            .pipe(
              (0, s.U)((t) => (t && t.destination) || null),
              (0, c.K)(() =>
                (0, o.of)(
                  this.mockFeaturedDestinations().find((e) => e.slug === t) ||
                    null,
                ),
              ),
            );
        }
        getProductsByDestination(t, e = 50, a = null, i = 1) {
          return this.getDestinationBySlug(t).pipe(
            (0, s.U)((t) => (t && t.ref ? t.ref : null)),
            (0, d.w)((n) => {
              if (!n)
                return (0, o.of)({
                  products: this.mockProductsByDestination(t),
                  totalCount: 0,
                  hasMore: !1,
                });
              const r = { limit: String(e), start: String(i) };
              return (
                a &&
                  (a.q && String(a.q).trim() && (r.q = String(a.q).trim()),
                  a.startDate && (r.startDate = a.startDate),
                  a.endDate && (r.endDate = a.endDate),
                  a.adults && (r.adults = String(a.adults)),
                  a.children && (r.children = String(a.children)),
                  a.infants && (r.infants = String(a.infants)),
                  a.categoryIds &&
                    a.categoryIds.length &&
                    (r.categories = a.categoryIds.join(",")),
                  null != a.priceMin && (r.priceMin = String(a.priceMin)),
                  null != a.priceMax && (r.priceMax = String(a.priceMax)),
                  null != a.durationMax &&
                    (r.durationMax = String(a.durationMax)),
                  null != a.ratingMin && (r.ratingMin = String(a.ratingMin)),
                  a.languages &&
                    a.languages.length &&
                    (r.languages = a.languages.join(",")),
                  a.flags && a.flags.length && (r.flags = a.flags.join(",")),
                  a.startTimeFrom &&
                    (r.startTimeFrom = String(a.startTimeFrom)),
                  a.startTimeTo && (r.startTimeTo = String(a.startTimeTo))),
                this.http
                  .get(
                    g.BASE +
                      "/destinations/" +
                      encodeURIComponent(n) +
                      "/products",
                    { params: r },
                  )
                  .pipe(
                    (0, s.U)((t) => ({
                      products: (t && t.products) || [],
                      totalCount: (t && t.totalCount) || 0,
                      hasMore: !(!t || !t.hasMore),
                      start: (t && t.start) || i,
                    })),
                    (0, c.K)(() =>
                      (0, o.of)({
                        products: [],
                        totalCount: 0,
                        hasMore: !1,
                        start: i,
                      }),
                    ),
                  )
              );
            }),
          );
        }
        createBookingHold(t) {
          return this.http.post(g.BASE + "/booking", JSON.stringify(t), {
            headers: g.JSON_HEADERS,
          });
        }
        confirmBooking(t, e) {
          return this.http.post(
            g.BASE + "/booking/" + encodeURIComponent(t) + "/confirm",
            JSON.stringify(e),
            { headers: g.JSON_HEADERS },
          );
        }
        cancelBooking(t, e = {}) {
          return this.http.post(
            g.BASE + "/booking/" + encodeURIComponent(t) + "/cancel",
            JSON.stringify(e),
            { headers: g.JSON_HEADERS },
          );
        }
        getBookings(t = 20, e = 0) {
          const a = { limit: String(t), offset: String(e) };
          return this.http.get(g.BASE + "/bookings", { params: a }).pipe(
            (0, s.U)((t) =>
              t && t.bookings ? t.bookings : this.mockBookings(),
            ),
            (0, c.K)(() => (0, o.of)(this.mockBookings())),
          );
        }
        getBookingByRef(t) {
          return this.http
            .get(g.BASE + "/booking/" + encodeURIComponent(t))
            .pipe((0, c.K)(() => (0, o.of)(this.mockBookingByRef(t))));
        }
        getBookingQuestions(t) {
          return this.isMockProductCode(t)
            ? (0, o.of)(this.mockBookingQuestions(this.mockProductDetail(t)))
            : this.http
                .get(
                  g.BASE + "/" + encodeURIComponent(t) + "/booking-questions",
                )
                .pipe(
                  (0, s.U)((t) => (t && t.questions) || []),
                  (0, c.K)(() => (0, o.of)([])),
                );
        }
        getStoredCards() {
          return this.mockStoredCards();
        }
        isMockProductCode(t) {
          return "string" == typeof t && 0 === t.indexOf("PRD-");
        }
        mockFeaturedDestinations() {
          return [
            {
              slug: "madrid",
              name: "Madrid",
              country: "Espa\xf1a",
              gradient: 1,
              productCount: 1284,
              leadPrice: 15,
            },
            {
              slug: "punta-cana",
              name: "Punta Cana",
              country: "Rep\xfablica Dominicana",
              gradient: 5,
              productCount: 487,
              leadPrice: 29,
            },
            {
              slug: "cdmx",
              name: "Ciudad de M\xe9xico",
              country: "M\xe9xico",
              gradient: 2,
              productCount: 932,
              leadPrice: 18,
            },
            {
              slug: "nyc",
              name: "Nueva York",
              country: "Estados Unidos",
              gradient: 7,
              productCount: 2150,
              leadPrice: 25,
            },
            {
              slug: "roma",
              name: "Roma",
              country: "Italia",
              gradient: 8,
              productCount: 1567,
              leadPrice: 22,
            },
            {
              slug: "paris",
              name: "Par\xeds",
              country: "Francia",
              gradient: 4,
              productCount: 1903,
              leadPrice: 28,
            },
            {
              slug: "cancun",
              name: "Canc\xfan",
              country: "M\xe9xico",
              gradient: 3,
              productCount: 654,
              leadPrice: 35,
            },
            {
              slug: "cartagena",
              name: "Cartagena",
              country: "Colombia",
              gradient: 6,
              productCount: 312,
              leadPrice: 19,
            },
          ];
        }
        mockTrendingProducts() {
          return [
            "PRD-001",
            "PRD-002",
            "PRD-003",
            "PRD-004",
            "PRD-005",
            "PRD-006",
          ].map((t) => this.mockProductCardSummary(t));
        }
        mockInspiredByYou() {
          return {
            sourceType: "city_home",
            sourceLabel: "Rep\xfablica Dominicana",
            sourceCountryIso: "DO",
            destination: {
              slug: "punta-cana",
              name: "Punta Cana",
              ref: "PRD-DEST",
            },
            products: ["PRD-007", "PRD-008", "PRD-009"].map((t) => {
              const e = this.mockProductCardSummary(t);
              return Object.assign(Object.assign({}, e), {
                images: [],
                image: "",
                heroImage: "",
              });
            }),
          };
        }
        mockCategories() {
          return [
            { slug: "tours", name: "Tours y excursiones", icon: "map-outline" },
            {
              slug: "food",
              name: "Gastronom\xeda",
              icon: "restaurant-outline",
            },
            {
              slug: "water",
              name: "Aventuras acu\xe1ticas",
              icon: "boat-outline",
            },
            {
              slug: "culture",
              name: "Cultura y museos",
              icon: "business-outline",
            },
            { slug: "nature", name: "Naturaleza", icon: "leaf-outline" },
            { slug: "nightlife", name: "Vida nocturna", icon: "wine-outline" },
          ];
        }
        mockProductCardSummary(t) {
          return Object.assign(
            { code: t },
            {
              "PRD-001": {
                title:
                  "Tour por el Palacio Real de Madrid con acceso sin filas",
                destination: "Madrid, Espa\xf1a",
                gradient: 1,
                duration: "2 horas",
                rating: 4.8,
                reviewCount: 3421,
                price: 32,
                tags: ["skip_the_line", "free_cancellation"],
              },
              "PRD-002": {
                title:
                  "Catamar\xe1n a Isla Saona con almuerzo + bebidas ilimitadas",
                destination: "Punta Cana, Rep\xfablica Dominicana",
                gradient: 5,
                duration: "D\xeda completo",
                rating: 4.9,
                reviewCount: 5108,
                price: 89,
                tags: ["instant_confirmation", "most_popular"],
              },
              "PRD-003": {
                title: "Teotihuac\xe1n + Bas\xedlica de Guadalupe + Tlatelolco",
                destination: "Ciudad de M\xe9xico, M\xe9xico",
                gradient: 2,
                duration: "D\xeda completo",
                rating: 4.7,
                reviewCount: 2876,
                price: 65,
                tags: ["best_seller", "free_cancellation"],
              },
              "PRD-004": {
                title: "Estatua de la Libertad + Ellis Island con ferry",
                destination: "Nueva York, Estados Unidos",
                gradient: 7,
                duration: "4 horas",
                rating: 4.6,
                reviewCount: 8932,
                price: 45,
                tags: ["instant_confirmation"],
              },
              "PRD-005": {
                title: "Coliseo, Foro Romano y Palatino: tour guiado",
                destination: "Roma, Italia",
                gradient: 8,
                duration: "3 horas",
                rating: 4.8,
                reviewCount: 12450,
                price: 58,
                tags: ["skip_the_line", "best_seller"],
              },
              "PRD-006": {
                title: "Crucero por el Sena con cena gourmet y vino",
                destination: "Par\xeds, Francia",
                gradient: 4,
                duration: "2.5 horas",
                rating: 4.7,
                reviewCount: 4290,
                price: 112,
                tags: ["free_cancellation"],
              },
              "PRD-007": {
                title: "Buggy aventura por la costa este de Punta Cana",
                destination: "Punta Cana, Rep\xfablica Dominicana",
                gradient: 3,
                duration: "4 horas",
                rating: 4.5,
                reviewCount: 1204,
                price: 75,
                tags: ["instant_confirmation"],
              },
              "PRD-008": {
                title: "Snorkel + cueva natural + playa privada",
                destination: "Bayah\xedbe, Rep\xfablica Dominicana",
                gradient: 6,
                duration: "D\xeda completo",
                rating: 4.8,
                reviewCount: 956,
                price: 95,
                tags: ["free_cancellation"],
              },
              "PRD-009": {
                title: "Tour gastron\xf3mico por Santo Domingo colonial",
                destination: "Santo Domingo, Rep\xfablica Dominicana",
                gradient: 2,
                duration: "3 horas",
                rating: 4.7,
                reviewCount: 318,
                price: 48,
                tags: ["small_group"],
              },
            }[t] || {},
          );
        }
        mockProductDetail(t) {
          const e = this.mockProductCardSummary(t);
          return Object.assign(Object.assign({}, e), {
            destinationSlug: e.destination
              ? e.destination.toLowerCase().replace(/[^a-z0-9]+/g, "-")
              : null,
            heroImage: "",
            gallery: [1, 2, 3, 4],
            priceOriginal: null,
            currency: "USD",
            languages: ["Espa\xf1ol", "English"],
            freeCancellation: !0,
            instantConfirmation: !0,
            mobileVoucher: !0,
            shortDescription:
              "Descripci\xf3n completa de la experiencia con todos los detalles relevantes.",
            highlights: [
              "Punto destacado 1",
              "Punto destacado 2",
              "Punto destacado 3",
            ],
            included: ["Gu\xeda profesional", "Equipo incluido", "Entradas"],
            notIncluded: ["Propinas", "Compras personales"],
            itinerary: [
              {
                time: "09:00",
                title: "Punto de encuentro",
                desc: "Nos vemos en el punto indicado.",
              },
              {
                time: "12:00",
                title: "Recorrido principal",
                desc: "Visita a los lugares m\xe1s importantes.",
              },
              {
                time: "15:00",
                title: "Fin del tour",
                desc: "Regreso al punto de partida.",
              },
            ],
            meetingPoint: {
              type: "meetingPoint",
              description: "Punto a confirmar al momento de reservar.",
            },
            cancellationPolicy:
              "Cancel\xe1 hasta 24 horas antes para reembolso completo.",
            reviews: [
              {
                author: "Viajero verificado",
                date: "Mayo 2026",
                rating: 5,
                title: "Excelente",
                text: "Todo muy bien organizado.",
              },
            ],
            ratingBreakdown: { 5: 72, 4: 20, 3: 5, 2: 2, 1: 1 },
          });
        }
        mockProductsByDestination(t) {
          const e = [
            "PRD-001",
            "PRD-002",
            "PRD-003",
            "PRD-004",
            "PRD-005",
            "PRD-006",
            "PRD-007",
            "PRD-008",
            "PRD-009",
          ].map((t) => this.mockProductCardSummary(t));
          if (!t) return e;
          const a = e.filter(
            (e) =>
              e.destination &&
              -1 !==
                e.destination
                  .toLowerCase()
                  .indexOf(t.replace(/-/g, " ").toLowerCase()),
          );
          return a.length > 0 ? a : e;
        }
        mockBookingQuestions(t) {
          const e = [];
          return (
            t &&
              t.meetingPoint &&
              "pickup" === t.meetingPoint.type &&
              (e.push({
                id: "pickup_hotel",
                type: "text",
                label: "Nombre del hotel donde te aloj\xe1s",
                placeholder: "Ej: Hard Rock Hotel Punta Cana",
                required: !0,
                help: "Necesitamos el nombre exacto para coordinar la recogida.",
              }),
              e.push({
                id: "pickup_room",
                type: "text",
                label: "N\xfamero de habitaci\xf3n (opcional)",
                placeholder: "Ej: 402",
                required: !1,
                help: null,
              })),
            e.push({
              id: "language",
              type: "select",
              label: "Idioma preferido del tour",
              required: !0,
              help: null,
              options: (t && t.languages) || ["Espa\xf1ol", "English"],
            }),
            e.push({
              id: "dietary",
              type: "textarea",
              label: "Restricciones alimentarias o de salud (opcional)",
              placeholder: "Alergias, intolerancias...",
              required: !1,
              help: "Esta informaci\xf3n se comparte con el proveedor.",
            }),
            e
          );
        }
        mockStoredCards() {
          return [
            {
              id: "card_1",
              brand: "visa",
              last4: "4242",
              expMonth: "08",
              expYear: "28",
              isDefault: !0,
            },
            {
              id: "card_2",
              brand: "mastercard",
              last4: "5678",
              expMonth: "11",
              expYear: "27",
              isDefault: !1,
            },
          ];
        }
        mockBookings() {
          return [
            {
              ref: "a1b2c3d4",
              voucherCode: "RR-VTR-A1B2C3D4",
              status: "upcoming",
              productTitle: "Catamar\xe1n a Isla Saona",
              productCode: "PRD-002",
              destination: "Punta Cana, Rep\xfablica Dominicana",
              gradient: 5,
              travelDate: this.daysFromNow(5),
              travelTime: "09:00",
              duration: "D\xeda completo",
              leadTraveler: {
                name: "Angel Torres",
                email: "admin@recargarapido.com",
                phone: "+1 305 555 0123",
              },
              pax: { adult: 2, child: 1, infant: 0 },
              total: 217.62,
              currency: "USD",
              paymentMethod: { brand: "visa", last4: "4242" },
              cancellationDeadline: this.daysFromNow(4),
              meetingPoint: "Recogida desde hoteles en Punta Cana.",
              supplierName: "Caribe Tours DR",
              canCancel: !0,
            },
            {
              ref: "e5f6g7h8",
              voucherCode: "RR-VTR-E5F6G7H8",
              status: "completed",
              productTitle: "Tour por el Palacio Real",
              productCode: "PRD-001",
              destination: "Madrid, Espa\xf1a",
              gradient: 1,
              travelDate: this.daysFromNow(-22),
              travelTime: "10:00",
              duration: "2 horas",
              leadTraveler: {
                name: "Angel Torres",
                email: "admin@recargarapido.com",
                phone: "+1 305 555 0123",
              },
              pax: { adult: 2, child: 0, infant: 0 },
              total: 69.12,
              currency: "USD",
              paymentMethod: { brand: "visa", last4: "4242" },
              cancellationDeadline: this.daysFromNow(-23),
              meetingPoint: "Plaza de Oriente, Madrid.",
              supplierName: "Madrid Tours Premium",
              canCancel: !1,
              reviewable: !0,
            },
          ];
        }
        mockBookingByRef(t) {
          return (
            this.mockBookings().find((e) => e.ref === t) ||
            this.mockBookings()[0]
          );
        }
        mockAvailability(t, e) {
          return new Promise((a) => {
            setTimeout(() => {
              var i, o;
              const n = this.mockProductCardSummary(t),
                r =
                  (null === (i = e.paxMix.find((t) => "ADULT" === t.ageBand)) ||
                  void 0 === i
                    ? void 0
                    : i.numberOfTravelers) || 2,
                s =
                  (null === (o = e.paxMix.find((t) => "CHILD" === t.ageBand)) ||
                  void 0 === o
                    ? void 0
                    : o.numberOfTravelers) || 0,
                c = r * n.price + s * n.price * 0.7,
                u = 0.08 * c;
              a({
                available: !0,
                slots: [
                  {
                    startTime: "09:00",
                    productOptionCode: "STD",
                    totalPrice: c + u,
                    lowStock: !1,
                  },
                  {
                    startTime: "11:30",
                    productOptionCode: "STD",
                    totalPrice: c + u,
                    lowStock: !0,
                  },
                  {
                    startTime: "14:00",
                    productOptionCode: "STD",
                    totalPrice: c + u,
                    lowStock: !1,
                  },
                ],
                paxSubtotal: c,
                tax: u,
                totalPrice: c + u,
                currency: e.currency || "USD",
              });
            }, 800);
          });
        }
        daysFromNow(t) {
          const e = new Date();
          return (e.setDate(e.getDate() + t), e.toISOString().slice(0, 10));
        }
      }
      ((g.BASE = l.y.BASE_HOST + "/experiences"),
        (g.JSON_HEADERS = new i.WM({ "Content-Type": "application/json" })),
        (g.ɵfac = function (t) {
          return new (t || g)(p.LFG(i.eN));
        }),
        (g.ɵprov = p.Yz7({ token: g, factory: g.ɵfac, providedIn: "root" })));
    },
  },
]);
