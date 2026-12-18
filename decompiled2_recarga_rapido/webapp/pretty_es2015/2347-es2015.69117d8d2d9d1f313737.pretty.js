"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [2347, 9990, 7311],
  {
    18692: function (t, n, e) {
      e.d(n, {
        K: function () {
          return g;
        },
      });
      var s = e(38583),
        o = e(3679),
        i = e(5469),
        a = e(94490),
        c = e(22522),
        r = e(88720);
      let g = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = r.oAB({ type: t })),
          (t.ɵinj = r.cJS({ imports: [[s.ez, o.u5, o.UX, i.aw, a.Pc, c.D]] })),
          t
        );
      })();
    },
    39449: function (t, n, e) {
      e.d(n, {
        S: function () {
          return d;
        },
      });
      var s = e(38583),
        o = e(3679),
        i = e(5469),
        a = e(94490),
        c = e(22522),
        r = e(57311),
        g = e(18692),
        l = e(88720);
      let d = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = l.oAB({ type: t })),
          (t.ɵinj = l.cJS({
            imports: [
              [s.ez, o.u5, o.UX, i.aw, a.Pc, c.D, r.AddCardModalModule, g.K],
            ],
          })),
          t
        );
      })();
    },
    57311: function (t, n, e) {
      (e.r(n),
        e.d(n, {
          AddCardModalModule: function () {
            return u;
          },
        }));
      var s = e(38583),
        o = e(3679),
        i = e(5469),
        a = e(94490),
        c = e(34481),
        r = e(96750),
        g = e(88720);
      const l = [{ path: "", component: r.l }];
      let d = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = g.oAB({ type: t })),
          (t.ɵinj = g.cJS({ imports: [[c.Bz.forChild(l)], c.Bz] })),
          t
        );
      })();
      var m = e(80680),
        h = e(93319),
        p = e(22522),
        _ = e(18692);
      let u = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = g.oAB({ type: t })),
          (t.ɵinj = g.cJS({
            imports: [[s.ez, o.u5, o.UX, i.aw, a.Pc, d, m.J7, h.UV, p.D, _.K]],
          })),
          t
        );
      })();
    },
    59990: function (t, n, e) {
      (e.r(n),
        e.d(n, {
          AddFundsPageModule: function () {
            return u;
          },
        }));
      var s = e(38583),
        o = e(3679),
        i = e(5469),
        a = e(94490),
        c = e(34481),
        r = e(58393),
        g = e(88720);
      const l = [{ path: "", component: r.n }];
      let d = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = g.oAB({ type: t })),
          (t.ɵinj = g.cJS({ imports: [[c.Bz.forChild(l)], c.Bz] })),
          t
        );
      })();
      var m = e(39449),
        h = e(22522),
        p = e(73814),
        _ = e(76373);
      let u = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = g.oAB({ type: t })),
          (t.ɵinj = g.cJS({
            imports: [
              [
                s.ez,
                o.u5,
                o.UX,
                i.aw,
                a.Pc,
                d,
                m.S,
                h.D,
                p.CardVerificationPageModule,
                _.CardVerification3dsPageModule,
              ],
            ],
          })),
          t
        );
      })();
    },
    62347: function (t, n, e) {
      (e.r(n),
        e.d(n, {
          SmsChatPageModule: function () {
            return B;
          },
        }));
      var s = e(38583),
        o = e(3679),
        i = e(5469),
        a = e(94490),
        c = e(34481),
        r = e(97582),
        g = e(79765),
        l = e(46782),
        d = e(85650),
        m = e(58393),
        h = e(88720),
        p = e(9531),
        _ = e(88270),
        u = e(56046),
        f = e(48129);
      const C = ["chat_input"];
      function M(t, n) {
        1 & t && h._UZ(0, "ion-spinner", 24);
      }
      function P(t, n) {
        if (1 & t) {
          const t = h.EpF();
          (h.ynx(0),
            h.TgZ(1, "div", 25),
            h.NdJ("click", function () {
              return (h.CHM(t), h.oxw().openAddFundsModal());
            }),
            h.TgZ(2, "span"),
            h._uU(3),
            h.ALo(4, "translate"),
            h.qZA(),
            h.TgZ(5, "span"),
            h._uU(6),
            h.ALo(7, "number"),
            h.qZA(),
            h.qZA(),
            h.TgZ(8, "div", 26),
            h.NdJ("click", function () {
              return (h.CHM(t), h.oxw().openAddFundsModal());
            }),
            h._UZ(9, "ion-icon", 27),
            h.qZA(),
            h.BQk());
        }
        if (2 & t) {
          const t = h.oxw();
          (h.xp6(3),
            h.hij("", h.lcZ(4, 3, "sms_page.balance"), ":"),
            h.xp6(3),
            h.AsE(
              "",
              t.currency_symbol,
              "",
              h.xi3(7, 5, t.balance, "1.2-2"),
              "",
            ));
        }
      }
      function v(t, n) {
        1 & t && h._UZ(0, "ion-icon", 36);
      }
      function x(t, n) {
        1 & t && h._UZ(0, "ion-icon", 37);
      }
      function O(t, n) {
        if (
          (1 & t &&
            (h.TgZ(0, "span", 38),
            h._UZ(1, "ion-icon", 39),
            h._uU(2),
            h.ALo(3, "date"),
            h.qZA()),
          2 & t)
        ) {
          const t = h.oxw().$implicit;
          (h.xp6(2),
            h.hij(" ", h.xi3(3, 1, t.created_at, "MMM d, h:mm a"), " "));
        }
      }
      function b(t, n) {
        if (
          (1 & t &&
            (h.TgZ(0, "span", 38),
            h._UZ(1, "ion-icon", 39),
            h._uU(2),
            h.ALo(3, "date"),
            h.ALo(4, "date"),
            h.qZA()),
          2 & t)
        ) {
          const t = h.oxw().$implicit;
          (h.xp6(2),
            h.AsE(
              " ",
              h.xi3(3, 2, t.created_at, "MMM d, yyyy"),
              " ",
              h.xi3(4, 5, t.created_at, "h:mm a"),
              " ",
            ));
        }
      }
      function w(t, n) {
        if (1 & t) {
          const t = h.EpF();
          (h.TgZ(0, "span", 40),
            h.NdJ("click", function () {
              h.CHM(t);
              const n = h.oxw().$implicit;
              return h.oxw().hideSMSHistory(n);
            }),
            h._UZ(1, "ion-icon", 41),
            h.qZA());
        }
      }
      function y(t, n) {
        (1 & t && (h.TgZ(0, "p", 42), h._uU(1), h.ALo(2, "translate"), h.qZA()),
          2 & t &&
            (h.xp6(1),
            h.hij(" ", h.lcZ(2, 1, "sms_chat_page.error_sending"), " ")));
      }
      function Z(t, n) {
        if (
          (1 & t &&
            (h.TgZ(0, "div", 28),
            h.YNc(1, v, 1, 0, "ion-icon", 29),
            h.YNc(2, x, 1, 0, "ion-icon", 30),
            h.TgZ(3, "div", 12),
            h.TgZ(4, "div", 13),
            h._UZ(5, "span", 14),
            h.TgZ(6, "p", 31),
            h._uU(7),
            h.qZA(),
            h.YNc(8, O, 4, 4, "span", 32),
            h.ALo(9, "date"),
            h.YNc(10, b, 5, 8, "span", 32),
            h.ALo(11, "date"),
            h.YNc(12, w, 2, 0, "span", 33),
            h.qZA(),
            h.TgZ(13, "div", 34),
            h.YNc(14, y, 3, 3, "p", 35),
            h.qZA(),
            h.qZA(),
            h.qZA()),
          2 & t)
        ) {
          const t = n.$implicit,
            e = h.oxw();
          (h.xp6(1),
            h.Q6J("ngIf", t.created_at),
            h.xp6(1),
            h.Q6J("ngIf", !t.created_at),
            h.xp6(5),
            h.hij(" ", t.message, " "),
            h.xp6(1),
            h.Q6J(
              "ngIf",
              t.created_at &&
                h.xi3(9, 7, t.created_at, "yyyy") == e.currentYear,
            ),
            h.xp6(2),
            h.Q6J(
              "ngIf",
              t.created_at &&
                h.xi3(11, 10, t.created_at, "yyyy") != e.currentYear,
            ),
            h.xp6(2),
            h.Q6J("ngIf", t.created_at),
            h.xp6(2),
            h.Q6J("ngIf", !t.created_at));
        }
      }
      const A = function (t) {
          return { "header-bg": t };
        },
        S = [
          {
            path: "",
            component: (() => {
              class t {
                constructor(t, n, e, s, o, i, a, c, d, m, h) {
                  ((this.activatedRoute = t),
                    (this.navCtrl = n),
                    (this.ionRoute = e),
                    (this.alertCtrl = s),
                    (this.platform = o),
                    (this.modalCtrl = i),
                    (this._translate = a),
                    (this._smsService = c),
                    (this._utilsService = d),
                    (this._fundsService = m),
                    (this._analyticsService = h),
                    (this.smsMaxLength = 160),
                    (this.currentYear = null),
                    (this.msgList = []),
                    (this.message = ""),
                    (this.sending = !1),
                    (this.contact_id = null),
                    (this.contact_name = null),
                    (this.contact_phone_code = null),
                    (this.contact_phone_number = null),
                    (this.balance = null),
                    (this.currency_symbol = ""),
                    (this.canGoBack = !1),
                    (this.onBackButtonEvent = null),
                    (this.onRefreshBalance = null),
                    (this.scrollHeader = !1),
                    (this.destroy$ = new g.xQ()),
                    (this.viewLeave$ = new g.xQ()),
                    (this.currentYear = new Date().getFullYear()),
                    (this.onRefreshBalance =
                      this._fundsService.onRefreshBalance.subscribe((t) => {
                        this.loadBalance();
                      })),
                    this.activatedRoute.queryParams
                      .pipe((0, l.R)(this.destroy$))
                      .subscribe((t) => {
                        ((this.contact_id = t.contact_id),
                          (this.contact_name = t.contact_name),
                          (this.contact_phone_code = t.contact_phone_code),
                          (this.contact_phone_number = t.contact_phone_number),
                          (this.currency_symbol = t.currency_symbol),
                          this.loadConversation(),
                          this.loadBalance());
                      }),
                    this.platform.ready().then(() =>
                      (0, r.mG)(this, void 0, void 0, function* () {
                        ((this.canGoBack = this.ionRoute.canGoBack()),
                          this.canGoBack ||
                            (yield this.navCtrl.navigateRoot("sms")),
                          (this.onBackButtonEvent =
                            this.platform.backButton.subscribeWithPriority(
                              2,
                              (t) =>
                                (0, r.mG)(this, void 0, void 0, function* () {
                                  yield this.navCtrl.navigateBack("sms");
                                }),
                            )));
                      }),
                    ));
                }
                ionViewWillEnter() {
                  return (0, r.mG)(this, void 0, void 0, function* () {
                    this.getTranslations();
                  });
                }
                ionViewDidEnter() {
                  (this._analyticsService.logFirebaseEvent(
                    this._analyticsService.CUSTOM_EVENTS.RR_PAGE_VIEW_SMS_CHAT,
                  ),
                    this._analyticsService.setFirebaseScreenName(
                      "sms_chat",
                      "SmsChatPage",
                    ),
                    this.resetInputHeight());
                }
                ionViewWillLeave() {
                  this.viewLeave$.next();
                }
                ngOnDestroy() {
                  (this.onRefreshBalance.unsubscribe(),
                    this.onBackButtonEvent.unsubscribe(),
                    this.destroy$.next(),
                    this.destroy$.complete(),
                    this.viewLeave$.next(),
                    this.viewLeave$.complete());
                }
                goBack() {
                  this.navCtrl.navigateBack("/sms");
                }
                loadBalance() {
                  this._fundsService
                    .getBalance()
                    .pipe((0, l.R)(this.viewLeave$))
                    .subscribe((t) => {
                      this.balance = parseFloat(t.balance);
                    });
                }
                onScroll(t) {
                  this.scrollHeader = t.detail.scrollTop >= d.V;
                }
                loadConversation() {
                  return (0, r.mG)(this, void 0, void 0, function* () {
                    (yield this._utilsService.showLoading(),
                      this._smsService
                        .findConversation({
                          contact_id: this.contact_id,
                          phone_code: this.contact_phone_code,
                          phone_number: this.contact_phone_number,
                        })
                        .pipe((0, l.R)(this.viewLeave$))
                        .subscribe(
                          (t) => {
                            ((this.msgList = t),
                              this._utilsService.dismissLoading(),
                              this.scrollToBottom());
                          },
                          (t) => {
                            this._utilsService.dismissLoading();
                          },
                        ));
                  });
                }
                send() {
                  this.sending = !0;
                  let t = {
                    message: this.message,
                    phone_code: this.contact_phone_code,
                    phone_number: this.contact_phone_number,
                    created_at: null,
                  };
                  this._smsService.sendSms(t).subscribe(
                    (n) =>
                      (0, r.mG)(this, void 0, void 0, function* () {
                        if (((this.sending = !1), "ok" == n.status))
                          (this._analyticsService.logFirebaseEvent(
                            this._analyticsService.CUSTOM_EVENTS
                              .RR_SMS_CHAT_SENT,
                          ),
                            this._analyticsService.trackCustomerIoEvent(
                              "sms_sent",
                              { country: this.contact_phone_code || "" },
                            ),
                            (t.created_at = new Date()),
                            (this.message = ""),
                            this.resetInputHeight(),
                            this._fundsService.notifyBalanceRefresh());
                        else if ("LOW_BALANCE" == n.message)
                          return (
                            this._analyticsService.trackCustomerIoEvent(
                              "insufficient_balance",
                              { action: "sms" },
                            ),
                            void (yield this.presentInsufficientFundsAlert())
                          );
                        (this.msgList.push(t), this.scrollToBottom());
                      }),
                    (t) =>
                      (0, r.mG)(this, void 0, void 0, function* () {
                        ((this.sending = !1),
                          yield this._utilsService.showErrorAlert(
                            this._utilsService.messages.GENERAL_ERROR,
                          ));
                      }),
                  );
                }
                onFocus() {
                  this.scrollToBottom(1e3);
                }
                onMessageInput(t) {
                  !t ||
                    (this.message &&
                      this.message.length > this.smsMaxLength &&
                      (this.message = this.message.slice(0, this.smsMaxLength)),
                    this.autoGrow(t));
                }
                autoGrow(t) {
                  ((t.style.height = "auto"),
                    (t.style.height = `${t.scrollHeight}px`));
                }
                resetInputHeight() {
                  var t;
                  const n =
                    null === (t = this.messageInput) || void 0 === t
                      ? void 0
                      : t.nativeElement;
                  !n || this.autoGrow(n);
                }
                scrollToBottom(t = 400) {
                  setTimeout(
                    () =>
                      (0, r.mG)(this, void 0, void 0, function* () {
                        this.content.scrollToBottom &&
                          (yield this.content.scrollToBottom(300));
                      }),
                    t,
                  );
                }
                openAddFundsModal() {
                  return (0, r.mG)(this, void 0, void 0, function* () {
                    yield (yield this.modalCtrl.create({
                      component: m.n,
                      cssClass: "addFundsModal custom-transparent-modal",
                      componentProps: { data: {} },
                    })).present();
                  });
                }
                presentInsufficientFundsAlert() {
                  return (0, r.mG)(this, void 0, void 0, function* () {
                    yield (yield this.alertCtrl.create({
                      cssClass: "custom-alert",
                      header: this._translate.instant(
                        "sms_chat_page.insufficient_founds_header",
                      ),
                      message: this._translate.instant(
                        "sms_chat_page.insufficient_founds_msg",
                      ),
                      buttons: [
                        {
                          text: this._translate.instant(
                            "sms_chat_page.insufficient_founds_btn_1",
                          ),
                          cssClass: "custom-alert-cancel-btn",
                          handler: () => {},
                        },
                        {
                          text: this._translate.instant(
                            "sms_chat_page.insufficient_founds_btn_2",
                          ),
                          cssClass: "custom-alert-accept-btn",
                          handler: () =>
                            (0, r.mG)(this, void 0, void 0, function* () {
                              yield this.openAddFundsModal();
                            }),
                        },
                      ],
                    })).present();
                  });
                }
                hideSMSHistory(t) {
                  return (0, r.mG)(this, void 0, void 0, function* () {
                    const n = this;
                    yield (yield this.alertCtrl.create({
                      cssClass: "custom-alert",
                      header: this._translate.instant(
                        "sms_chat_page.hide_sms_history_header",
                      ),
                      message: this._translate.instant(
                        "sms_chat_page.hide_sms_history_msg",
                      ),
                      buttons: [
                        {
                          text: this._translate.instant(
                            "sms_chat_page.hide_sms_history_btn_1",
                          ),
                          cssClass: "custom-alert-cancel-btn",
                          handler: () => {},
                        },
                        {
                          text: this._translate.instant(
                            "sms_chat_page.hide_sms_history_btn_2",
                          ),
                          cssClass: "custom-alert-accept-btn",
                          handler: () =>
                            (0, r.mG)(this, void 0, void 0, function* () {
                              (yield n._utilsService.showLoading(),
                                n._smsService.deleteSms(t.id).subscribe(
                                  (e) => {
                                    (n._utilsService.dismissLoading(),
                                      n.msgList.forEach((e, s) => {
                                        e.id === t.id && n.msgList.splice(s, 1);
                                      }),
                                      n.scrollToBottom());
                                  },
                                  (t) => {
                                    (n._utilsService.dismissLoading(),
                                      n._utilsService.showErrorAlert(
                                        n._utilsService.messages.GENERAL_ERROR,
                                      ));
                                  },
                                ));
                            }),
                        },
                      ],
                    })).present();
                  });
                }
                getTranslations() {
                  (this._translate
                    .get("sms_chat_page.send_sms")
                    .subscribe((t) => (this.sendSmsTxt = t)),
                    this._translate
                      .get("sms_chat_page.placeholder_1")
                      .subscribe((t) => (this.placeholderSmsTxt = t)));
                }
              }
              return (
                (t.ɵfac = function (n) {
                  return new (n || t)(
                    h.Y36(c.gz),
                    h.Y36(a.SH),
                    h.Y36(a.jP),
                    h.Y36(a.Br),
                    h.Y36(a.t4),
                    h.Y36(a.IN),
                    h.Y36(i.sK),
                    h.Y36(p.t),
                    h.Y36(_.F),
                    h.Y36(u.B),
                    h.Y36(f.y),
                  );
                }),
                (t.ɵcmp = h.Xpm({
                  type: t,
                  selectors: [["app-sms-chat"]],
                  viewQuery: function (t, n) {
                    if ((1 & t && (h.Gf(a.W2, 5), h.Gf(C, 5)), 2 & t)) {
                      let t;
                      (h.iGM((t = h.CRH())) && (n.content = t.first),
                        h.iGM((t = h.CRH())) && (n.messageInput = t.first));
                    }
                  },
                  decls: 34,
                  vars: 20,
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
                    [2, "padding", "0px"],
                    ["slot", "end"],
                    ["name", "bubbles", "color", "light", 4, "ngIf"],
                    [4, "ngIf"],
                    [3, "scrollEvents", "ionScroll"],
                    [1, "message-wrap"],
                    [1, "message", "right", "notification-container"],
                    ["name", "notifications", 1, "iconRight"],
                    [1, "msg-detail"],
                    [1, "msg-content"],
                    [1, "triangle"],
                    [1, "smallText"],
                    ["class", "message right", 4, "ngFor", "ngForOf"],
                    ["id", "smsFooter", 1, "ion-no-border"],
                    [1, "input-wrap"],
                    [
                      "id",
                      "smsTextArea",
                      "maxlength",
                      "160",
                      1,
                      "sms-text-area",
                      3,
                      "ngModel",
                      "disabled",
                      "placeholder",
                      "ngModelChange",
                      "focusin",
                      "input",
                    ],
                    ["chat_input", ""],
                    ["shape", "round", 1, "send-btn", 3, "disabled", "click"],
                    ["name", "send", 3, "hidden"],
                    ["name", "dots", 3, "hidden"],
                    ["name", "bubbles", "color", "light"],
                    [1, "balance-btn", 3, "click"],
                    [1, "balance-icon", 3, "click"],
                    ["name", "add-circle", "color", "primary", "slot", "end"],
                    [1, "message", "right"],
                    [
                      "class",
                      "iconRight",
                      "name",
                      "checkmark-circle-outline",
                      4,
                      "ngIf",
                    ],
                    [
                      "class",
                      "iconRight",
                      "name",
                      "information-circle-outline",
                      "color",
                      "danger",
                      4,
                      "ngIf",
                    ],
                    [1, "msg-txt"],
                    ["class", "msg-date", 4, "ngIf"],
                    ["class", "msg-remove", 3, "click", 4, "ngIf"],
                    [1, "msg-del-button", 2, "height", "53px"],
                    ["class", "msg-error", 4, "ngIf"],
                    ["name", "checkmark-circle-outline", 1, "iconRight"],
                    [
                      "name",
                      "information-circle-outline",
                      "color",
                      "danger",
                      1,
                      "iconRight",
                    ],
                    [1, "msg-date"],
                    ["name", "calendar-outline"],
                    [1, "msg-remove", 3, "click"],
                    ["color", "danger", "name", "trash"],
                    [1, "msg-error"],
                  ],
                  template: function (t, n) {
                    if (1 & t) {
                      const t = h.EpF();
                      (h.TgZ(0, "ion-header", 0),
                        h.TgZ(1, "ion-toolbar"),
                        h.TgZ(2, "ion-buttons", 1),
                        h.TgZ(3, "ion-button", 2),
                        h.NdJ("click", function () {
                          return n.goBack();
                        }),
                        h._UZ(4, "ion-icon", 3),
                        h.qZA(),
                        h.qZA(),
                        h.TgZ(5, "ion-title", 4),
                        h._uU(6),
                        h.qZA(),
                        h.TgZ(7, "ion-buttons", 5),
                        h.YNc(8, M, 1, 0, "ion-spinner", 6),
                        h.YNc(9, P, 10, 8, "ng-container", 7),
                        h.qZA(),
                        h.qZA(),
                        h.qZA(),
                        h.TgZ(10, "ion-content", 8),
                        h.NdJ("ionScroll", function (t) {
                          return n.onScroll(t);
                        }),
                        h.TgZ(11, "div", 9),
                        h.TgZ(12, "div", 10),
                        h._UZ(13, "ion-icon", 11),
                        h.TgZ(14, "div", 12),
                        h.TgZ(15, "div", 13),
                        h._UZ(16, "span", 14),
                        h.TgZ(17, "p", 15),
                        h.TgZ(18, "strong"),
                        h._uU(19),
                        h.ALo(20, "translate"),
                        h.qZA(),
                        h._UZ(21, "br"),
                        h.TgZ(22, "span"),
                        h._uU(23),
                        h.ALo(24, "translate"),
                        h.qZA(),
                        h.qZA(),
                        h.qZA(),
                        h.qZA(),
                        h.qZA(),
                        h.YNc(25, Z, 15, 13, "div", 16),
                        h.qZA(),
                        h.qZA(),
                        h.TgZ(26, "ion-footer", 17),
                        h.TgZ(27, "div", 18),
                        h.TgZ(28, "textarea", 19, 20),
                        h.NdJ("ngModelChange", function (t) {
                          return (n.message = t);
                        })("focusin", function () {
                          return n.onFocus();
                        })("input", function () {
                          h.CHM(t);
                          const e = h.MAs(29);
                          return n.onMessageInput(e);
                        }),
                        h._uU(30, "        "),
                        h.qZA(),
                        h.TgZ(31, "ion-button", 21),
                        h.NdJ("click", function () {
                          return n.send();
                        }),
                        h._UZ(32, "ion-icon", 22),
                        h._UZ(33, "ion-spinner", 23),
                        h.qZA(),
                        h.qZA(),
                        h.qZA());
                    }
                    2 & t &&
                      (h.Q6J("ngClass", h.VKq(18, A, n.scrollHeader)),
                      h.xp6(6),
                      h.Oqu(n.contact_name ? n.contact_name : n.sendSmsTxt),
                      h.xp6(2),
                      h.Q6J("ngIf", null === n.balance),
                      h.xp6(1),
                      h.Q6J("ngIf", null !== n.balance),
                      h.xp6(1),
                      h.Q6J("scrollEvents", !0),
                      h.xp6(9),
                      h.hij(
                        " ",
                        h.lcZ(20, 14, "sms_chat_page.sms_service_only"),
                        " ",
                      ),
                      h.xp6(4),
                      h.hij(" ", h.lcZ(24, 16, "sms_chat_page.res_desc"), " "),
                      h.xp6(2),
                      h.Q6J("ngForOf", n.msgList),
                      h.xp6(3),
                      h.Q6J("ngModel", n.message)("disabled", n.sending)(
                        "placeholder",
                        n.placeholderSmsTxt,
                      ),
                      h.xp6(3),
                      h.Q6J("disabled", "" == n.message || n.sending),
                      h.xp6(1),
                      h.Q6J("hidden", n.sending),
                      h.xp6(1),
                      h.Q6J("hidden", !n.sending));
                  },
                  directives: [
                    a.Gu,
                    s.mk,
                    a.sr,
                    a.Sm,
                    a.YG,
                    a.gu,
                    a.wd,
                    s.O5,
                    a.W2,
                    s.sg,
                    a.fr,
                    o.Fj,
                    o.nD,
                    o.JJ,
                    o.On,
                    a.PQ,
                  ],
                  pipes: [i.X$, s.JJ, s.uU],
                  styles: [
                    "ion-content[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{background-color:#f5f5f5}ion-footer#smsFooter[_ngcontent-%COMP%]{box-shadow:0 0 4px #0000001c;background-color:#fff;height:auto;padding-top:4px;padding-bottom:4px}ion-footer#smsFooter[_ngcontent-%COMP%]   .sms-text-area[_ngcontent-%COMP%]{margin-right:8px;border:none;min-height:48px;height:auto;padding-top:.5em;background:transparent;color:var(--ion-color-dark);flex:1 1 0;width:0;min-width:0;overflow:hidden;resize:none}ion-footer#smsFooter[_ngcontent-%COMP%]   .send-btn[_ngcontent-%COMP%]{position:relative;color:#fff;--padding-start: 0;--padding-end: 0;--background: var(--ion-color-primary);--box-shadow: 0 10px 20px rgba(0, 0, 0, .18);--border-radius: 50%;--border-width: 0;--min-width: 46px !important;--min-height: 46px !important;width:46px!important;height:46px!important;min-width:46px!important;max-width:46px!important;font-size:14px;align-self:center;flex:0 0 46px;margin:0!important;display:inline-flex;justify-content:center;align-items:center}ion-footer#smsFooter[_ngcontent-%COMP%]   .send-btn[_ngcontent-%COMP%]   ion-spinner[_ngcontent-%COMP%]{color:#fff}ion-footer#smsFooter[_ngcontent-%COMP%]   .send-btn[_ngcontent-%COMP%]::part(native){width:46px;height:46px;border-radius:50%;padding:0}.line-breaker[_ngcontent-%COMP%]{white-space:pre-line}.input-wrap[_ngcontent-%COMP%]{padding:10px 20px;display:flex;align-items:flex-end;grid-gap:8px;gap:8px}.message-wrap[_ngcontent-%COMP%]{padding:0 0 0 10px}.message-wrap[_ngcontent-%COMP%]   .message[_ngcontent-%COMP%]{position:relative;padding:7px 0}.message-wrap[_ngcontent-%COMP%]   .message[_ngcontent-%COMP%]   .user-img[_ngcontent-%COMP%]{position:absolute;border-radius:45px;width:45px;height:45px;box-shadow:0 0 2px #0000005c}.message-wrap[_ngcontent-%COMP%]   .message[_ngcontent-%COMP%]   .msg-detail[_ngcontent-%COMP%]{margin-bottom:5px;width:100%;display:inline-block}.message-wrap[_ngcontent-%COMP%]   .message[_ngcontent-%COMP%]   .msg-detail[_ngcontent-%COMP%]   p[_ngcontent-%COMP%]{margin:0;font-size:14px}.message-wrap[_ngcontent-%COMP%]   .message[_ngcontent-%COMP%]   .msg-detail[_ngcontent-%COMP%]   .msg-info[_ngcontent-%COMP%]   p[_ngcontent-%COMP%]{font-size:.8em;color:#888}.message-wrap[_ngcontent-%COMP%]   .message[_ngcontent-%COMP%]   .msg-detail[_ngcontent-%COMP%]   .msg-content[_ngcontent-%COMP%]{position:relative;margin-top:5px;border-radius:5px;padding:8px;color:#222d32;width:auto;max-width:93%;min-width:50%;box-shadow:var(--default-btn-shadow)}.message-wrap[_ngcontent-%COMP%]   .message[_ngcontent-%COMP%]   .msg-detail[_ngcontent-%COMP%]   .msg-content[_ngcontent-%COMP%]   .msg-txt[_ngcontent-%COMP%]{color:var(--ion-color-darkgray-alt);font-weight:normal}.message-wrap[_ngcontent-%COMP%]   .message[_ngcontent-%COMP%]   .msg-detail[_ngcontent-%COMP%]   .msg-content[_ngcontent-%COMP%]   .msg-date[_ngcontent-%COMP%]{color:var(--ion-color-gray-alt);font-weight:normal;font-size:12px}.message-wrap[_ngcontent-%COMP%]   .message[_ngcontent-%COMP%]   .msg-detail[_ngcontent-%COMP%]   .msg-content[_ngcontent-%COMP%]   .msg-remove[_ngcontent-%COMP%]{float:right}.message-wrap[_ngcontent-%COMP%]   .message[_ngcontent-%COMP%]   .msg-detail[_ngcontent-%COMP%]   .msg-content[_ngcontent-%COMP%]   span.triangle[_ngcontent-%COMP%]{background-color:#fff;border-radius:2px;height:8px;width:8px;top:12px;display:block;transform:rotate(45deg);position:absolute}.message-wrap[_ngcontent-%COMP%]   .message.left[_ngcontent-%COMP%]   .user-img[_ngcontent-%COMP%]{left:0}.message-wrap[_ngcontent-%COMP%]   .message.left[_ngcontent-%COMP%]   .msg-detail[_ngcontent-%COMP%]   .msg-content[_ngcontent-%COMP%]{color:#343434}.message-wrap[_ngcontent-%COMP%]   .message.left[_ngcontent-%COMP%]   .msg-detail[_ngcontent-%COMP%]   .msg-content[_ngcontent-%COMP%]   span.triangle[_ngcontent-%COMP%]{border-top-width:0;border-right-width:0;left:-5px}.message-wrap[_ngcontent-%COMP%]   .message.left[_ngcontent-%COMP%]   .msg-content[_ngcontent-%COMP%]{background-color:#fff;float:left}.message-wrap[_ngcontent-%COMP%]   .message.left[_ngcontent-%COMP%]   .msg-detail[_ngcontent-%COMP%]{padding-left:60px}.message-wrap[_ngcontent-%COMP%]   .message.right[_ngcontent-%COMP%]   .msg-detail[_ngcontent-%COMP%]{padding-right:36px}.message-wrap[_ngcontent-%COMP%]   .message.right[_ngcontent-%COMP%]   .msg-detail[_ngcontent-%COMP%]   .msg-info[_ngcontent-%COMP%]{text-align:right}.message-wrap[_ngcontent-%COMP%]   .message.right[_ngcontent-%COMP%]   .user-img[_ngcontent-%COMP%]{right:0}.message-wrap[_ngcontent-%COMP%]   .message.right[_ngcontent-%COMP%]   ion-spinner[_ngcontent-%COMP%]{position:absolute;right:14px;top:18px}.message-wrap[_ngcontent-%COMP%]   .message.right[_ngcontent-%COMP%]   ion-icon.iconRight[_ngcontent-%COMP%]{position:absolute;right:4px;top:18px;font-size:25px;color:var(--ion-color-primary)}.message-wrap[_ngcontent-%COMP%]   .message.right[_ngcontent-%COMP%]   .msg-detail[_ngcontent-%COMP%]   .msg-content[_ngcontent-%COMP%]{background-color:#fff;float:right}.message-wrap[_ngcontent-%COMP%]   .message.right[_ngcontent-%COMP%]   .msg-detail[_ngcontent-%COMP%]   .msg-content[_ngcontent-%COMP%]   span.triangle[_ngcontent-%COMP%]{background-color:#fff;border-bottom-width:0;border-left-width:0;right:-5px}.message-wrap[_ngcontent-%COMP%]   .message.notification-container[_ngcontent-%COMP%]   .iconRight[_ngcontent-%COMP%]{color:var(--ion-color-primary)!important;top:16px}.message-wrap[_ngcontent-%COMP%]   .message.notification-container[_ngcontent-%COMP%]   .msg-detail[_ngcontent-%COMP%]   .msg-content[_ngcontent-%COMP%]{background:var(--ion-color-light)}.message-wrap[_ngcontent-%COMP%]   .message.notification-container[_ngcontent-%COMP%]   .msg-detail[_ngcontent-%COMP%]   .msg-content[_ngcontent-%COMP%]   .triangle[_ngcontent-%COMP%]{background-color:var(--ion-color-light)!important}.message-wrap[_ngcontent-%COMP%]   .message.notification-container[_ngcontent-%COMP%]   .msg-detail[_ngcontent-%COMP%]   .msg-content[_ngcontent-%COMP%]   .smallText[_ngcontent-%COMP%]{font-size:14px}.msg-del-button[_ngcontent-%COMP%]{position:absolute;bottom:-13px;right:30px;font-weight:normal}.msg-del-button[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{position:inherit!important;font-size:14px!important}.msg-del-button[_ngcontent-%COMP%]   .msg-error[_ngcontent-%COMP%]{position:absolute;right:17px;top:12px;font-size:12px!important;font-weight:bold;white-space:nowrap;color:var(--ion-color-danger);margin-top:1.5em!important}.message-input[_ngcontent-%COMP%]{height:100%;margin-right:5px}",
                  ],
                })),
                t
              );
            })(),
          },
        ];
      let T = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = h.oAB({ type: t })),
          (t.ɵinj = h.cJS({ imports: [[c.Bz.forChild(S)], c.Bz] })),
          t
        );
      })();
      var k = e(59990);
      let B = (() => {
        class t {}
        return (
          (t.ɵfac = function (n) {
            return new (n || t)();
          }),
          (t.ɵmod = h.oAB({ type: t })),
          (t.ɵinj = h.cJS({
            imports: [[s.ez, o.u5, i.aw, a.Pc, T, k.AddFundsPageModule]],
          })),
          t
        );
      })();
    },
  },
]);
