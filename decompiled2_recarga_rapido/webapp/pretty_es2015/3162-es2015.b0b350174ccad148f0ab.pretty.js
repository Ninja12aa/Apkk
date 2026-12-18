"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [3162],
  {
    33162: function (t, n, e) {
      (e.r(n),
        e.d(n, {
          SmsPageModule: function () {
            return Y;
          },
        }));
      var o = e(38583),
        s = e(3679),
        i = e(5469),
        c = e(94490),
        a = e(34481),
        r = e(97582),
        l = e(85650),
        h = e(65656),
        d = e(58393),
        u = e(78749),
        m = e(79765),
        p = e(46782),
        g = e(88720),
        _ = e(47293),
        C = e(9531),
        b = e(56046),
        v = e(88270),
        S = e(48129),
        f = e(14005),
        y = e(67208),
        Z = e(99656),
        T = e(69930);
      function A(t, n) {
        1 & t && g._UZ(0, "ion-spinner", 26);
      }
      function w(t, n) {
        if (1 & t) {
          const t = g.EpF();
          (g.ynx(0),
            g.TgZ(1, "div", 27),
            g.NdJ("click", function () {
              return (g.CHM(t), g.oxw().openAddFundsModal());
            }),
            g.TgZ(2, "span"),
            g._uU(3),
            g.ALo(4, "translate"),
            g.qZA(),
            g.TgZ(5, "span"),
            g._uU(6),
            g.ALo(7, "number"),
            g.qZA(),
            g.qZA(),
            g.TgZ(8, "div", 28),
            g.NdJ("click", function () {
              return (g.CHM(t), g.oxw().openAddFundsModal());
            }),
            g._UZ(9, "ion-icon", 29),
            g.qZA(),
            g.BQk());
        }
        if (2 & t) {
          const t = g.oxw();
          (g.xp6(3),
            g.hij("", g.lcZ(4, 3, "sms_page.balance"), ":"),
            g.xp6(3),
            g.AsE(
              "",
              t.currency_symbol,
              "",
              g.xi3(7, 5, t.balance, "1.2-2"),
              "",
            ));
        }
      }
      function x(t, n) {
        if (1 & t) {
          const t = g.EpF();
          (g.TgZ(0, "app-recent-contacts-slider", 30),
            g.NdJ("contactTap", function (n) {
              return (g.CHM(t), g.oxw().onRecentContactTap(n));
            })("clearTap", function () {
              return (g.CHM(t), g.oxw().onClearRecentTap());
            }),
            g.qZA());
        }
        if (2 & t) {
          const t = g.oxw();
          g.Q6J("contacts", t.recentContacts)("loading", t.recentLoading)(
            "skeletonCount",
            t.recentSkeletonCount,
          )("showClear", !0);
        }
      }
      function E(t, n) {
        (1 & t &&
          (g.TgZ(0, "ion-item", 31),
          g.TgZ(1, "ion-avatar", 32),
          g._UZ(2, "ion-skeleton-text", 33),
          g.qZA(),
          g.TgZ(3, "ion-label"),
          g._UZ(4, "ion-skeleton-text", 34),
          g._UZ(5, "ion-skeleton-text", 35),
          g.qZA(),
          g.TgZ(6, "ion-note", 5),
          g._UZ(7, "ion-skeleton-text", 36),
          g.qZA(),
          g.qZA()),
          2 & t &&
            (g.xp6(2),
            g.Q6J("animated", !0),
            g.xp6(2),
            g.Q6J("animated", !0),
            g.xp6(1),
            g.Q6J("animated", !0),
            g.xp6(2),
            g.Q6J("animated", !0)));
      }
      const F = function (t) {
        return { isNew: t };
      };
      function k(t, n) {
        if (1 & t) {
          const t = g.EpF();
          (g.TgZ(0, "ion-item-sliding", 37),
            g.NdJ("ionDrag", function (n) {
              return (g.CHM(t), g.oxw().onDragStart(n));
            }),
            g.TgZ(1, "ion-item", 38),
            g.TgZ(2, "ion-avatar", 39),
            g.TgZ(3, "span", 40),
            g._uU(4),
            g.ALo(5, "flagEmoji"),
            g.qZA(),
            g.qZA(),
            g.TgZ(6, "ion-label"),
            g.TgZ(7, "h2"),
            g._uU(8),
            g.ALo(9, "titleCase"),
            g.qZA(),
            g.TgZ(10, "p"),
            g._uU(11),
            g.qZA(),
            g.TgZ(12, "p", 41),
            g.TgZ(13, "span", 42),
            g._uU(14),
            g.qZA(),
            g.qZA(),
            g.qZA(),
            g.TgZ(15, "ion-note", 43),
            g.TgZ(16, "div"),
            g.TgZ(17, "ion-button", 44),
            g.NdJ("click", function () {
              const n = g.CHM(t).$implicit,
                e = g.oxw();
              return e.goToConversation(n, e.currency_symbol);
            }),
            g._UZ(18, "ion-icon", 45),
            g.qZA(),
            g.qZA(),
            g.qZA(),
            g.qZA(),
            g.TgZ(19, "ion-item-options", 46),
            g.TgZ(20, "ion-item-option", 47),
            g.TgZ(21, "ion-note", 43),
            g.TgZ(22, "div"),
            g.TgZ(23, "ion-button", 48),
            g.NdJ("pointerup", function () {
              const n = g.CHM(t).$implicit;
              return g.oxw().removeContact(n);
            }),
            g._UZ(24, "ion-icon", 49),
            g.qZA(),
            g.qZA(),
            g.qZA(),
            g.qZA(),
            g.qZA(),
            g.qZA());
        }
        if (2 & t) {
          const t = n.$implicit;
          (g.xp6(1),
            g.Q6J("ngClass", g.VKq(11, F, null == t ? null : t.isNew)),
            g.xp6(3),
            g.Oqu(g.lcZ(5, 7, null == t ? null : t.country_code)),
            g.xp6(4),
            g.Oqu(g.lcZ(9, 9, t.contact_name)),
            g.xp6(3),
            g.AsE("", t.phone_code ? "+" : "", "", t.phone_number, ""),
            g.xp6(2),
            g.Q6J("hidden", !t.message),
            g.xp6(1),
            g.Oqu(t.message));
        }
      }
      const q = function (t) {
          return { "header-bg": t };
        },
        M = function () {
          return [1, 2, 3, 4, 5, 6];
        },
        J = [
          {
            path: "",
            component: (() => {
              class t {
                constructor(t, n, e, o, s, i, c, a, l, h) {
                  ((this.alertCtrl = t),
                    (this.navCtrl = n),
                    (this.platform = e),
                    (this.modalCtrl = o),
                    (this._translate = s),
                    (this._contactService = i),
                    (this._smsService = c),
                    (this._fundsService = a),
                    (this._utilsService = l),
                    (this._analyticsService = h),
                    (this.contacts = null),
                    (this.contactsFull = null),
                    (this.contactsFiltered = []),
                    (this.contactsFilteredTotal = 0),
                    (this.PAGE_SIZE = 10),
                    (this.balance = null),
                    (this.currency_symbol = ""),
                    (this.countryList = []),
                    (this.searchString = ""),
                    (this.scrollHeader = !1),
                    (this.onAddContactSuccess = null),
                    (this.onRefreshBalance = null),
                    (this.onBackButtonEvent = null),
                    (this.emptyContactsAnimation = null),
                    (this.recentContacts = []),
                    (this.recentLoading = !1),
                    (this.recentSkeletonCount = 0),
                    (this.RECENT_KEY = "rr_recent_contacts_SMS"),
                    (this.CONTACTS_CACHE_KEY = "rr_contacts_cache_SMS"),
                    (this.destroy$ = new m.xQ()),
                    (this.viewLeave$ = new m.xQ()),
                    (this.swipeCheckArmed = !1),
                    (this.onRefreshBalance =
                      this._fundsService.onRefreshBalance.subscribe((t) => {
                        this.loadBalance();
                      })),
                    (this.onAddContactSuccess =
                      this._contactService.onAddContactSuccess.subscribe(
                        (t) => {
                          (!this.contactsFull || !this.contactsFull.length) &&
                            (this._contactService.markSwipeTutorialPending(),
                            (this.swipeCheckArmed = !1));
                          let n = "";
                          if (this.contacts)
                            for (let e = 0; e < this.contacts.length; e++)
                              this.contacts[e].contact_id == t.contact.id &&
                                ((n = this.contacts[e].message),
                                this.contacts.splice(e, 1));
                          ((t.contact.contact_id = t.contact.id),
                            (t.contact.contact_name = t.contact.name),
                            (t.contact.message = n),
                            (t.contact.isNew = !0),
                            this.contacts && this.contacts.unshift(t.contact),
                            this._smsService
                              .findLatestSms(
                                { order_by: "name", order_direction: "ASC" },
                                !0,
                              )
                              .pipe((0, p.R)(this.destroy$))
                              .subscribe());
                        },
                      )),
                    this.platform.ready().then(() => {
                      this.onBackButtonEvent =
                        this.platform.backButton.subscribeWithPriority(1, (t) =>
                          (0, r.mG)(this, void 0, void 0, function* () {
                            yield this.goToHome();
                          }),
                        );
                    }));
                }
                ionViewDidEnter() {
                  (this._analyticsService.logFirebaseEvent(
                    this._analyticsService.CUSTOM_EVENTS.RR_PAGE_VIEW_SMS,
                  ),
                    this._analyticsService.setFirebaseScreenName(
                      "sms",
                      "SmsPage",
                    ),
                    this.getTranslations(),
                    (this.searchString = ""),
                    this.scrollToTop(0, 0),
                    this.loadData(),
                    this.loadBalance(),
                    this._utilsService
                      .getConfig(!1)
                      .pipe((0, p.R)(this.viewLeave$))
                      .subscribe((t) => {
                        ((this.currency_symbol = t.currency_symbol),
                          (this.countryList = t.all_country_list));
                      }),
                    this.closeSliding(),
                    (this.swipeCheckArmed = !0),
                    this.maybeShowSwipeHint());
                }
                ionViewWillLeave() {
                  (this.viewLeave$.next(), (this.swipeCheckArmed = !1));
                }
                ngOnDestroy() {
                  (this.onAddContactSuccess.unsubscribe(),
                    this.onRefreshBalance.unsubscribe(),
                    this.onBackButtonEvent.unsubscribe(),
                    this.destroy$.next(),
                    this.destroy$.complete(),
                    this.viewLeave$.next(),
                    this.viewLeave$.complete());
                }
                showEmptyContactsAnimation() {
                  const t = this;
                  this.emptyContactsAnimation ||
                    setTimeout(function () {
                      t.emptyContactsAnimation = lottie.loadAnimation({
                        container: document.getElementById(
                          "empty-contacts-animation",
                        ),
                        renderer: "svg",
                        loop: !0,
                        autoplay: !0,
                        path: "../../../assets/animations/empty_contacts.json",
                      });
                    }, 100);
                }
                onScroll(t) {
                  this.scrollHeader = t.detail.scrollTop >= l.V;
                }
                loadBalance() {
                  this._fundsService
                    .getBalance()
                    .pipe((0, p.R)(this.viewLeave$))
                    .subscribe((t) => {
                      this.balance = parseFloat(t.balance);
                    });
                }
                loadData() {
                  return (0, r.mG)(this, void 0, void 0, function* () {
                    const t = this.loadContactsFromCache();
                    (t && t.length
                      ? ((this.contactsFull = t),
                        this.applyContactsView(),
                        this.loadRecentContacts())
                      : ((this.contactsFull = null),
                        (this.contacts = null),
                        this.initRecentSkeleton()),
                      this._smsService
                        .findLatestSms({
                          order_by: "name",
                          order_direction: "ASC",
                        })
                        .pipe((0, p.R)(this.viewLeave$))
                        .subscribe((t) => {
                          ((this.contactsFull = t),
                            this.saveContactsCache(t),
                            this.applyContactsView(),
                            this.loadRecentContacts(),
                            this.showEmptyContactsAnimation(),
                            this.maybeShowSwipeHint());
                        }));
                  });
                }
                maybeShowSwipeHint() {
                  !this.swipeCheckArmed ||
                    !this.contactsFull ||
                    !this.contactsFull.length ||
                    !this._contactService.shouldShowSwipeTutorial() ||
                    ((this.swipeCheckArmed = !1), this.presentSwipeHintModal());
                }
                presentSwipeHintModal() {
                  return (0, r.mG)(this, void 0, void 0, function* () {
                    yield new Promise((t) => setTimeout(t, 500));
                    const t =
                        this._translate.currentLang ||
                        this._translate.getDefaultLang() ||
                        "en",
                      n = this._contactService.buildSwipeTutorialContacts(
                        this.contactsFull,
                        t,
                      ),
                      e = yield this.modalCtrl.create({
                        component: u.t,
                        cssClass: "swipe-hint-modal custom-transparent-modal",
                        backdropDismiss: !1,
                        componentProps: { fakeContacts: n },
                      });
                    (yield e.present(),
                      yield e.onDidDismiss(),
                      this._contactService.markSwipeTutorialShown());
                  });
                }
                applyContactsView() {
                  const t = (this.searchString || "").toLowerCase(),
                    n = this.contactsFull || [];
                  ((this.contactsFiltered = t
                    ? n.filter(
                        (n) =>
                          n.contact_name.toLowerCase().includes(t) ||
                          ("+" + n.phone_number).includes(t),
                      )
                    : [...n]),
                    (this.contactsFilteredTotal = this.contactsFiltered.length),
                    (this.contacts = this.contactsFiltered.slice(
                      0,
                      this.PAGE_SIZE,
                    )));
                }
                loadMore(t) {
                  const n = (
                    this.contactsFiltered.length
                      ? this.contactsFiltered
                      : this.contactsFull || []
                  ).slice(
                    this.contacts.length,
                    this.contacts.length + this.PAGE_SIZE,
                  );
                  ((this.contacts = [...this.contacts, ...n]),
                    t.target.complete());
                }
                removeContact(t) {
                  return (0, r.mG)(this, void 0, void 0, function* () {
                    const n = this;
                    yield (yield this.alertCtrl.create({
                      cssClass: "custom-alert",
                      header: this._translate.instant(
                        "sms_page.remove_contact_header",
                      ),
                      message:
                        this._translate.instant("sms_page.remove_contact_msg") +
                        t.contact_name +
                        "</strong>?",
                      buttons: [
                        {
                          text: this._translate.instant(
                            "sms_page.remove_contact_btn_1",
                          ),
                          cssClass: "custom-alert-cancel-btn",
                          handler: () => {},
                        },
                        {
                          text: this._translate.instant(
                            "sms_page.remove_contact_btn_2",
                          ),
                          cssClass: "custom-alert-accept-btn",
                          handler: () =>
                            (0, r.mG)(this, void 0, void 0, function* () {
                              (yield n._utilsService.showLoading(),
                                n._contactService
                                  .removeContact(t.contact_id)
                                  .subscribe(
                                    (e) => {
                                      n._utilsService.dismissLoading();
                                      for (
                                        let o = 0;
                                        o < n.contacts.length;
                                        o++
                                      )
                                        n.contacts[o].contact_id ==
                                          t.contact_id &&
                                          n.contacts.splice(o, 1);
                                      for (
                                        let o = 0;
                                        o < n.contactsFull.length;
                                        o++
                                      )
                                        n.contactsFull[o].contact_id ==
                                          t.contact_id &&
                                          n.contactsFull.splice(o, 1);
                                      (n.removeFromRecentContacts(t),
                                        n.contactsFull &&
                                          n.saveContactsCache(n.contactsFull),
                                        n.applyContactsView());
                                    },
                                    (t) => {
                                      (n._utilsService.dismissLoading(),
                                        n._utilsService.showErrorAlert(
                                          n._utilsService.messages
                                            .GENERAL_ERROR,
                                        ));
                                    },
                                  ));
                            }),
                        },
                      ],
                    })).present();
                  });
                }
                goToConversation(t, n) {
                  return (0, r.mG)(this, void 0, void 0, function* () {
                    (this.saveRecentContact(t),
                      this.onAddContactSuccess.unsubscribe(),
                      this.onRefreshBalance.unsubscribe(),
                      this.onBackButtonEvent.unsubscribe());
                    const e = {
                      queryParams: {
                        contact_id: t.contact_id,
                        contact_name: t.contact_name,
                        contact_phone_code: t.phone_code,
                        contact_phone_number: t.phone_number,
                        currency_symbol: n,
                      },
                    };
                    yield this.navCtrl.navigateForward("sms-chat", e);
                  });
                }
                openAddContactModal() {
                  return (0, r.mG)(this, void 0, void 0, function* () {
                    (yield this._utilsService.showLoading(!0),
                      yield (yield this.modalCtrl.create({
                        component: h.f,
                        cssClass: "add-card-sheet custom-transparent-modal",
                        componentProps: {
                          countryList: this.countryList,
                          isNautaContact: !1,
                          showContinueButton: !1,
                          allowOnlyMobileNumbers: !0,
                          dismissLoadingAfterSave: !0,
                        },
                      })).present(),
                      this.cancelSearch(),
                      yield this._utilsService.dismissLoading(),
                      this.scrollToTop(),
                      this.closeSliding());
                  });
                }
                openAddFundsModal() {
                  return (0, r.mG)(this, void 0, void 0, function* () {
                    yield (yield this.modalCtrl.create({
                      component: d.n,
                      cssClass: "addFundsModal custom-transparent-modal",
                      componentProps: { data: {} },
                    })).present();
                  });
                }
                goToSupportChat() {
                  this._utilsService.openSupportChat();
                }
                goToHome() {
                  return (0, r.mG)(this, void 0, void 0, function* () {
                    yield this.navCtrl.navigateRoot("home");
                  });
                }
                onSearch(t) {
                  ((this.searchString = (t.target.value || "").trim()),
                    this.applyContactsView());
                }
                cancelSearch() {
                  this.searchString.length &&
                    ((this.searchString = ""), this.applyContactsView());
                }
                getTranslations() {
                  (this._translate
                    .get("sms_page.no_contacts_sms")
                    .pipe((0, p.R)(this.destroy$))
                    .subscribe((t) => (this.noContactsSmsTxt = t)),
                    this._translate
                      .get("sms_page.no_contacts_found")
                      .pipe((0, p.R)(this.destroy$))
                      .subscribe((t) => (this.noContactsTxt = t)));
                }
                getFlagEmoji(t) {
                  return this._utilsService.getFlagEmoji(t);
                }
                trackByFn(t, n) {
                  return n.id;
                }
                scrollToTop(t = 400, n = 300) {
                  setTimeout(
                    () =>
                      (0, r.mG)(this, void 0, void 0, function* () {
                        var t;
                        (null === (t = this.content) || void 0 === t
                          ? void 0
                          : t.scrollToTop) &&
                          (yield this.content.scrollToTop(n));
                      }),
                    t,
                  );
                }
                closeSliding() {
                  var t;
                  null ===
                    (t = document.querySelectorAll(".contact_item")[0]) ||
                    void 0 === t ||
                    t.parentElement.closeOpened();
                }
                onDragStart(t) {
                  const n = t.detail.ratio,
                    e = t.target.querySelector("ion-item"),
                    o = n > 0.5 ? Math.max(0.5, 1 - (n - 0.5)) : 1;
                  (1 !== o && (e.style.pointerEvents = "visible"),
                    o > 0.7
                      ? ((e.parentElement.querySelector(
                          ".remove-btn",
                        ).style.visibility = "hidden"),
                        (e.parentElement.querySelector(
                          ".btn-remove-text",
                        ).style.visibility = "hidden"))
                      : ((e.parentElement.querySelector(
                          ".remove-btn",
                        ).style.visibility = "visible"),
                        (e.parentElement.querySelector(
                          ".btn-remove-text",
                        ).style.visibility = "visible")));
                }
                saveRecentContact(t) {
                  try {
                    let n = JSON.parse(
                      localStorage.getItem(this.RECENT_KEY) || "[]",
                    );
                    ((n = n.filter((n) => n.phone_number !== t.phone_number)),
                      n.unshift({
                        contact_id: t.contact_id,
                        contact_name: t.contact_name,
                        phone_number: t.phone_number,
                        country_code: t.country_code,
                        phone_code: t.phone_code,
                      }),
                      n.length > 8 && (n = n.slice(0, 8)),
                      localStorage.setItem(this.RECENT_KEY, JSON.stringify(n)));
                  } catch (n) {}
                }
                loadRecentContacts() {
                  try {
                    const t = JSON.parse(
                      localStorage.getItem(this.RECENT_KEY) || "[]",
                    );
                    this.recentContacts = t
                      .filter((t) =>
                        this.contactsFull.some(
                          (n) => n.phone_number === t.phone_number,
                        ),
                      )
                      .map(
                        (t) =>
                          this.contactsFull.find(
                            (n) => n.phone_number === t.phone_number,
                          ) || t,
                      );
                  } catch (t) {
                    this.recentContacts = [];
                  }
                  this.recentLoading = !1;
                }
                initRecentSkeleton() {
                  try {
                    const t = JSON.parse(
                      localStorage.getItem(this.RECENT_KEY) || "[]",
                    );
                    ((this.recentSkeletonCount = t.length),
                      (this.recentLoading = t.length > 0));
                  } catch (t) {
                    ((this.recentSkeletonCount = 0), (this.recentLoading = !1));
                  }
                }
                removeFromRecentContacts(t) {
                  try {
                    let n = JSON.parse(
                      localStorage.getItem(this.RECENT_KEY) || "[]",
                    );
                    ((n = n.filter((n) => n.phone_number !== t.phone_number)),
                      localStorage.setItem(this.RECENT_KEY, JSON.stringify(n)));
                  } catch (n) {}
                  this.recentContacts = this.recentContacts.filter(
                    (n) => n.phone_number !== t.phone_number,
                  );
                }
                onRecentContactTap(t) {
                  this.goToConversation(t, this.currency_symbol);
                }
                onClearRecentTap() {
                  return (0, r.mG)(this, void 0, void 0, function* () {
                    yield (yield this.alertCtrl.create({
                      cssClass: "custom-alert",
                      header: this._translate.instant(
                        "calls_page.clear_recent_header",
                      ),
                      message: this._translate.instant(
                        "calls_page.clear_recent_msg",
                      ),
                      buttons: [
                        {
                          text: this._translate.instant(
                            "sms_page.remove_contact_btn_1",
                          ),
                          cssClass: "custom-alert-cancel-btn",
                          handler: () => {},
                        },
                        {
                          text: this._translate.instant(
                            "calls_page.clear_recent_btn_confirm",
                          ),
                          cssClass: "custom-alert-accept-btn",
                          handler: () => {
                            this.clearRecentContacts();
                          },
                        },
                      ],
                    })).present();
                  });
                }
                clearRecentContacts() {
                  try {
                    localStorage.removeItem(this.RECENT_KEY);
                  } catch (t) {}
                  this.recentContacts = [];
                }
                saveContactsCache(t) {
                  try {
                    localStorage.setItem(
                      this.CONTACTS_CACHE_KEY,
                      JSON.stringify(t),
                    );
                  } catch (n) {}
                }
                loadContactsFromCache() {
                  try {
                    const t = localStorage.getItem(this.CONTACTS_CACHE_KEY);
                    return t ? JSON.parse(t) : null;
                  } catch (t) {
                    return null;
                  }
                }
              }
              return (
                (t.ɵfac = function (n) {
                  return new (n || t)(
                    g.Y36(c.Br),
                    g.Y36(c.SH),
                    g.Y36(c.t4),
                    g.Y36(c.IN),
                    g.Y36(i.sK),
                    g.Y36(_.y),
                    g.Y36(C.t),
                    g.Y36(b.B),
                    g.Y36(v.F),
                    g.Y36(S.y),
                  );
                }),
                (t.ɵcmp = g.Xpm({
                  type: t,
                  selectors: [["app-sms"]],
                  viewQuery: function (t, n) {
                    if ((1 & t && (g.Gf(c.W2, 5), g.Gf(c.ju, 5)), 2 & t)) {
                      let t;
                      (g.iGM((t = g.CRH())) && (n.content = t.first),
                        g.iGM((t = g.CRH())) && (n.infiniteScroll = t.first));
                    }
                  },
                  decls: 33,
                  vars: 28,
                  consts: [
                    [3, "ngClass"],
                    ["slot", "start"],
                    ["menu", "main-content", 1, "menu-btn"],
                    ["src", "assets/imgs/menu_outline.svg"],
                    [2, "padding", "0px"],
                    ["slot", "end"],
                    ["name", "bubbles", "color", "light", 4, "ngIf"],
                    [4, "ngIf"],
                    ["mode", "ios", 1, "custom-toolbar-searchbar"],
                    [
                      "search-icon",
                      "assets/imgs/search.svg",
                      "show-clear-button",
                      "always",
                      1,
                      "custom-searchbar",
                      3,
                      "ngModel",
                      "placeholder",
                      "disabled",
                      "ngModelChange",
                      "ionInput",
                      "ionClear",
                    ],
                    [
                      "fullscreen",
                      "true",
                      1,
                      "ion-padding",
                      "rr-ds-v2",
                      3,
                      "scrollEvents",
                      "ionScroll",
                    ],
                    [
                      3,
                      "contacts",
                      "loading",
                      "skeletonCount",
                      "showClear",
                      "contactTap",
                      "clearTap",
                      4,
                      "ngIf",
                    ],
                    [1, "no-results-container", 3, "hidden"],
                    [
                      "id",
                      "empty-contacts-animation",
                      1,
                      "no-results-animation",
                      "show-with-fade-in",
                    ],
                    [1, "data-notfound-text"],
                    [1, "rr-contacts-skeleton", 3, "hidden"],
                    ["lines", "none", 4, "ngFor", "ngForOf"],
                    [1, "contacts-list"],
                    [3, "ionDrag", 4, "ngFor", "ngForOf", "ngForTrackBy"],
                    [
                      "rrInfiniteScrollGuard",
                      "",
                      "threshold",
                      "250px",
                      3,
                      "currentLen",
                      "totalLen",
                      "ionInfinite",
                    ],
                    ["loadingSpinner", "dots"],
                    [3, "hidden"],
                    [
                      1,
                      "add-contact",
                      "custom-btn",
                      "custom-blue-btn",
                      3,
                      "click",
                    ],
                    [
                      "vertical",
                      "bottom",
                      "horizontal",
                      "end",
                      "edge",
                      "",
                      "slot",
                      "fixed",
                    ],
                    [1, "chat-fab-button", "collapsed", 3, "click"],
                    ["src", "../../assets/imgs/user_search.svg"],
                    ["name", "bubbles", "color", "light"],
                    [1, "balance-btn", 3, "click"],
                    [1, "balance-icon", 3, "click"],
                    ["name", "add-circle", "color", "primary", "slot", "end"],
                    [
                      3,
                      "contacts",
                      "loading",
                      "skeletonCount",
                      "showClear",
                      "contactTap",
                      "clearTap",
                    ],
                    ["lines", "none"],
                    ["slot", "start", 1, "rr-sk-avatar"],
                    [3, "animated"],
                    [1, "rr-sk-name", 3, "animated"],
                    [1, "rr-sk-phone", 3, "animated"],
                    [1, "rr-sk-cta", 3, "animated"],
                    [3, "ionDrag"],
                    [
                      "lines",
                      "none",
                      1,
                      "custom-avatar-item",
                      "contact_item",
                      3,
                      "ngClass",
                    ],
                    ["slot", "start", 1, "rr-avatar", "rr-avatar--list"],
                    [1, "rr-avatar-flag"],
                    [2, "font-size", "13px", "font-style", "italic"],
                    [1, "message", 3, "hidden"],
                    ["slot", "end", 1, "end-btn-container"],
                    [1, "add-btn", 3, "click"],
                    ["name", "chatbubbles"],
                    ["side", "end"],
                    ["color", "darkgray", "expandable", ""],
                    [1, "remove-btn", 3, "pointerup"],
                    ["src", "assets/imgs/trash_action.svg"],
                  ],
                  template: function (t, n) {
                    (1 & t &&
                      (g.TgZ(0, "ion-header", 0),
                      g.TgZ(1, "ion-toolbar"),
                      g.TgZ(2, "ion-buttons", 1),
                      g.TgZ(3, "ion-menu-button", 2),
                      g._UZ(4, "ion-icon", 3),
                      g.qZA(),
                      g.qZA(),
                      g.TgZ(5, "ion-title", 4),
                      g._uU(6),
                      g.ALo(7, "translate"),
                      g.qZA(),
                      g.TgZ(8, "ion-buttons", 5),
                      g.YNc(9, A, 1, 0, "ion-spinner", 6),
                      g.YNc(10, w, 10, 8, "ng-container", 7),
                      g.qZA(),
                      g.qZA(),
                      g.TgZ(11, "ion-toolbar", 8),
                      g.TgZ(12, "ion-searchbar", 9),
                      g.NdJ("ngModelChange", function (t) {
                        return (n.searchString = t);
                      })("ionInput", function (t) {
                        return n.onSearch(t);
                      })("ionClear", function () {
                        return n.cancelSearch();
                      }),
                      g.ALo(13, "translate"),
                      g.qZA(),
                      g.qZA(),
                      g.qZA(),
                      g.TgZ(14, "ion-content", 10),
                      g.NdJ("ionScroll", function (t) {
                        return n.onScroll(t);
                      }),
                      g.YNc(15, x, 1, 4, "app-recent-contacts-slider", 11),
                      g.TgZ(16, "div", 12),
                      g._UZ(17, "div", 13),
                      g.TgZ(18, "span", 14),
                      g._uU(19),
                      g.qZA(),
                      g.qZA(),
                      g.TgZ(20, "ion-list", 15),
                      g.YNc(21, E, 8, 4, "ion-item", 16),
                      g.qZA(),
                      g.TgZ(22, "ion-list", 17),
                      g.YNc(23, k, 25, 13, "ion-item-sliding", 18),
                      g.qZA(),
                      g.TgZ(24, "ion-infinite-scroll", 19),
                      g.NdJ("ionInfinite", function (t) {
                        return n.loadMore(t);
                      }),
                      g._UZ(25, "ion-infinite-scroll-content", 20),
                      g.qZA(),
                      g.qZA(),
                      g.TgZ(26, "ion-footer", 21),
                      g.TgZ(27, "ion-button", 22),
                      g.NdJ("click", function () {
                        return n.openAddContactModal();
                      }),
                      g._uU(28),
                      g.ALo(29, "translate"),
                      g.qZA(),
                      g.qZA(),
                      g.TgZ(30, "ion-fab", 23),
                      g.TgZ(31, "ion-fab-button", 24),
                      g.NdJ("click", function () {
                        return n.goToSupportChat();
                      }),
                      g._UZ(32, "img", 25),
                      g.qZA(),
                      g.qZA()),
                      2 & t &&
                        (g.Q6J("ngClass", g.VKq(25, q, n.scrollHeader)),
                        g.xp6(6),
                        g.hij(" ", g.lcZ(7, 19, "sms_page.send_sms"), " "),
                        g.xp6(3),
                        g.Q6J("ngIf", null === n.balance),
                        g.xp6(1),
                        g.Q6J("ngIf", null !== n.balance),
                        g.xp6(2),
                        g.Q6J("ngModel", n.searchString)(
                          "placeholder",
                          g.lcZ(13, 21, "sms_page.search_contact"),
                        )(
                          "disabled",
                          null == n.contacts ||
                            (0 == n.contacts.length &&
                              0 == n.contactsFull.length),
                        ),
                        g.xp6(2),
                        g.Q6J("scrollEvents", !0),
                        g.xp6(1),
                        g.Q6J(
                          "ngIf",
                          !n.searchString &&
                            (n.recentLoading || n.recentContacts.length),
                        ),
                        g.xp6(1),
                        g.Q6J(
                          "hidden",
                          null == n.contacts || n.contacts.length,
                        ),
                        g.xp6(3),
                        g.hij(
                          " ",
                          n.contactsFull ? n.noContactsTxt : n.noContactsSmsTxt,
                          " ",
                        ),
                        g.xp6(1),
                        g.Q6J("hidden", null !== n.contacts),
                        g.xp6(1),
                        g.Q6J("ngForOf", g.DdM(27, M)),
                        g.xp6(2),
                        g.Q6J("ngForOf", n.contacts)(
                          "ngForTrackBy",
                          n.trackByFn,
                        ),
                        g.xp6(1),
                        g.Q6J("currentLen", n.contacts ? n.contacts.length : 0)(
                          "totalLen",
                          n.contactsFilteredTotal,
                        ),
                        g.xp6(2),
                        g.Q6J("hidden", null == n.contacts),
                        g.xp6(2),
                        g.hij(
                          " ",
                          g.lcZ(29, 23, "sms_page.new_contact"),
                          " ",
                        )));
                  },
                  directives: [
                    c.Gu,
                    o.mk,
                    c.sr,
                    c.Sm,
                    c.fG,
                    c.gu,
                    c.wd,
                    o.O5,
                    c.VI,
                    c.j9,
                    s.JJ,
                    s.On,
                    c.W2,
                    c.q_,
                    o.sg,
                    c.ju,
                    f.M,
                    c.MB,
                    c.fr,
                    c.YG,
                    c.IJ,
                    c.W4,
                    c.PQ,
                    y.g,
                    c.Ie,
                    c.BJ,
                    c.CK,
                    c.Q$,
                    c.uN,
                    c.td,
                    c.IK,
                    c.u8,
                  ],
                  pipes: [i.X$, o.JJ, Z.W, T.r],
                  styles: [
                    "ion-content[_ngcontent-%COMP%]{--background: var(--default-gray-gradient) !important}[_nghost-%COMP%]     app-recent-contacts-slider .recent-contacts-section{padding:25px 0 5px}.contacts-list[_ngcontent-%COMP%]{background:transparent}ion-item.custom-avatar-item[_ngcontent-%COMP%]{--inner-padding-end: 0px;--min-height: 0;align-items:center;display:flex;position:relative}ion-item.custom-avatar-item[_ngcontent-%COMP%]::part(native){padding-inline-start:0;background:transparent;height:auto;min-height:0;padding-top:10px;padding-bottom:10px}ion-item.custom-avatar-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]{padding:0;padding-inline-start:0;margin-inline-start:0;align-items:center;display:flex}ion-item.custom-avatar-item[_ngcontent-%COMP%]   .end-btn-container[_ngcontent-%COMP%]   ion-spinner[_ngcontent-%COMP%]{margin-right:10px;margin-left:10px}ion-content[_ngcontent-%COMP%]::part(scroll){padding-bottom:100px}",
                  ],
                })),
                t
              );
            })(),
          },
        ];
      let N = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = g.oAB({ type: t })),
          (t.ɵinj = g.cJS({ imports: [[a.Bz.forChild(J)], a.Bz] })),
          t
        );
      })();
      var R = e(62347),
        L = e(22522),
        O = e(59990),
        B = e(1588),
        I = e(90367),
        P = e(38378);
      let Y = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = g.oAB({ type: t })),
          (t.ɵinj = g.cJS({
            imports: [
              [
                o.ez,
                s.u5,
                i.aw,
                c.Pc,
                N,
                R.SmsChatPageModule,
                L.D,
                O.AddFundsPageModule,
                B.AddContactPageModule,
                I.v,
                P.l,
              ],
            ],
          })),
          t
        );
      })();
    },
  },
]);
