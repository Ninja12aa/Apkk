"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [2030],
  {
    2030: function (e, t, n) {
      (n.r(t),
        n.d(t, {
          MarketPageModule: function () {
            return f;
          },
        }));
      var o = n(38583),
        i = n(3679),
        r = n(94490),
        a = n(34481),
        s = n(97582),
        l = n(88720),
        c = n(53760),
        h = n(5469),
        p = n(88270),
        d = n(48129),
        g = n(75489);
      const u = [
        {
          path: "",
          component: (() => {
            class e {
              constructor(e, t, n, o, i, r, a, s) {
                ((this.navCtrl = e),
                  (this.platform = t),
                  (this.alertCtrl = n),
                  (this.iab = o),
                  (this._translate = i),
                  (this._utilsService = r),
                  (this._analyticsService = a),
                  (this._authService = s),
                  (this.marketUrl = null),
                  (this.marketMessageBeforeOpen = null),
                  (this.marketForceRegister = !0),
                  (this.api_token_app = null),
                  (this.intervalCheckTokenRef = null),
                  (this.onBrowLoadstartEvent = null),
                  (this.onBrowLoadStopEvent = null),
                  (this.onBrowExitEvent = null),
                  (this.onBackButtonEvent = null),
                  (this.onNeedPageReload = null),
                  (this.onResumeEvent = null),
                  this.platform.ready().then(() => {
                    ((this.onBackButtonEvent =
                      this.platform.backButton.subscribeWithPriority(1, (e) => {
                        this.goToHome();
                      })),
                      (this.onResumeEvent = this.platform.resume.subscribe(
                        () => {
                          this.checkBrowAlive();
                        },
                      )));
                  }),
                  (this.onNeedPageReload =
                    this._utilsService.onNeedPageReload.subscribe((e) => {
                      (this.brow && this.brow.close(),
                        this.goToHomeAndReload());
                    })));
              }
              ionViewWillEnter() {
                return (0, s.mG)(this, void 0, void 0, function* () {
                  yield this.initMarket();
                });
              }
              ionViewDidEnter() {
                (this._analyticsService.setFirebaseScreenName(
                  "market",
                  "MarketPage",
                ),
                  this._analyticsService.logFirebaseEvent(
                    this._analyticsService.CUSTOM_EVENTS.RR_PAGE_VIEW_MARKET,
                  ),
                  this._analyticsService.logFacebookEvent(
                    this._analyticsService.FACEBOOK_EVENTS.CONTENT_VIEW,
                    { fb_content_type: "Market" },
                  ));
              }
              ngOnInit() {}
              ngOnDestroy() {
                var e, t, n, o, i, r;
                (null === (e = this.onBackButtonEvent) ||
                  void 0 === e ||
                  e.unsubscribe(),
                  null === (t = this.onBrowLoadstartEvent) ||
                    void 0 === t ||
                    t.unsubscribe(),
                  null === (n = this.onBrowLoadStopEvent) ||
                    void 0 === n ||
                    n.unsubscribe(),
                  null === (o = this.onBrowExitEvent) ||
                    void 0 === o ||
                    o.unsubscribe(),
                  null === (i = this.onNeedPageReload) ||
                    void 0 === i ||
                    i.unsubscribe(),
                  null === (r = this.onResumeEvent) ||
                    void 0 === r ||
                    r.unsubscribe(),
                  this.intervalCheckTokenRef &&
                    (clearInterval(this.intervalCheckTokenRef),
                    (this.intervalCheckTokenRef = null)));
              }
              checkBrowAlive() {
                if (!this.brow) return;
                const e = new Promise((e, t) =>
                    setTimeout(() => t("timeout"), 2e3),
                  ),
                  t = this.brow.executeScript({ code: "true" });
                Promise.race([t, e]).catch(() => {
                  try {
                    this.brow.close();
                  } catch (e) {}
                  ((this.brow = null),
                    this.intervalCheckTokenRef &&
                      (clearInterval(this.intervalCheckTokenRef),
                      (this.intervalCheckTokenRef = null)),
                    this.goToHome());
                });
              }
              initMarket() {
                return (0, s.mG)(this, void 0, void 0, function* () {
                  const e = yield this._utilsService.getConfig(!1).toPromise(),
                    t = yield this._authService.getToken();
                  ((this.marketUrl = e.marketUrl),
                    (this.marketMessageBeforeOpen = e.marketMessageBeforeOpen),
                    (this.marketForceRegister = e.marketForceRegister));
                  const n = localStorage.getItem("marketMessageBeforeOpen");
                  this.marketMessageBeforeOpen &&
                  this.marketMessageBeforeOpen !== n
                    ? yield (yield this.alertCtrl.create({
                        cssClass: "custom-alert",
                        header: this._translate.instant(
                          "market_page.information",
                        ),
                        message: this.marketMessageBeforeOpen,
                        buttons: [
                          {
                            text: this._translate.instant("market_page.cancel"),
                            role: "cancel",
                            cssClass: "secondary",
                            handler: () => {
                              this.goToHome();
                            },
                          },
                          {
                            text: this._translate.instant(
                              "market_page.continue",
                            ),
                            cssClass: "custom-alert-accept-btn",
                            handler: () => {
                              (localStorage.setItem(
                                "marketMessageBeforeOpen",
                                this.marketMessageBeforeOpen,
                              ),
                                this.openInAppBrowser(t));
                            },
                          },
                        ],
                      })).present()
                    : this.openInAppBrowser(t);
                });
              }
              openInAppBrowser(e) {
                let t = !1;
                try {
                  ((t =
                    "1" ===
                    localStorage.getItem("rr_market_clear_on_next_open")),
                    t &&
                      localStorage.removeItem("rr_market_clear_on_next_open"));
                } catch (o) {}
                let n = this.marketUrl + "?token=" + e;
                ((n +=
                  "&forceRegister=" + (this.marketForceRegister ? "1" : "0")),
                  (this.brow = this.iab.create(n, "_blank", {
                    toolbar: "no",
                    location: "no",
                    fullscreen: "no",
                    zoom: "no",
                    hideurlbar: "yes",
                    hidenavigationbuttons: "yes",
                    presentationstyle: "fullscreen",
                    toolbarcolor: "#176bff",
                    closebuttoncolor: "#ffffff",
                    navigationbuttoncolor: "#ffffff",
                    clearcache: t ? "yes" : "no",
                    clearsessioncache: t ? "yes" : "no",
                  })),
                  (this.onBrowLoadstartEvent = this.brow
                    .on("loadstart")
                    .subscribe((e) => {
                      e.url.includes("/exit-to-app") &&
                        (this.brow && this.brow.close(), this.goToHome());
                    })),
                  (this.onBrowExitEvent = this.brow.on("exit").subscribe(() => {
                    (this.intervalCheckTokenRef &&
                      (clearInterval(this.intervalCheckTokenRef),
                      (this.intervalCheckTokenRef = null)),
                      (this.brow = null),
                      this.goToHome());
                  })),
                  (this.onBrowLoadStopEvent = this.brow
                    .on("loadstop")
                    .subscribe((e) => {
                      this.intervalCheckTokenRef = setInterval(() => {
                        this.brow
                          .executeScript({
                            code: "localStorage.getItem('TOKEN_APP');",
                          })
                          .then((e) => {
                            e[0] &&
                              ((this.api_token_app = e[0]),
                              console.log(this.api_token_app),
                              clearInterval(this.intervalCheckTokenRef));
                          });
                      }, 5e3);
                    })));
              }
              goToHome() {
                this.navCtrl.navigateRoot("/home");
              }
              goToHomeAndReload() {
                this.navCtrl.navigateRoot("/home", {
                  queryParams: { forcePageReload: !0 },
                });
              }
            }
            return (
              (e.ɵfac = function (t) {
                return new (t || e)(
                  l.Y36(r.SH),
                  l.Y36(r.t4),
                  l.Y36(r.Br),
                  l.Y36(c.i),
                  l.Y36(h.sK),
                  l.Y36(p.F),
                  l.Y36(d.y),
                  l.Y36(g.e),
                );
              }),
              (e.ɵcmp = l.Xpm({
                type: e,
                selectors: [["app-market"]],
                decls: 0,
                vars: 0,
                template: function (e, t) {},
                styles: [
                  '@charset "UTF-8";ion-content[_ngcontent-%COMP%]::part(scroll){display:flex;align-items:center;justify-content:center;bottom:0;padding-bottom:0}ion-grid[_ngcontent-%COMP%]{margin-bottom:2em}ion-content[_ngcontent-%COMP%]::part(background){background:linear-gradient(to bottom,#fdfdfd,#ededed)}.logo-container[_ngcontent-%COMP%]{display:flex;justify-content:center;margin-bottom:2rem;width:100%!important}.img-container[_ngcontent-%COMP%]{margin-top:1rem;display:flex;justify-content:center;width:100%}.image-wrapper[_ngcontent-%COMP%]{width:15em;margin:0 auto;position:relative}@keyframes animatedBanner{0%{background-position:0 100%}to{background-position:100% 0}}.loading-placeholder[_ngcontent-%COMP%]{display:block;background:#ededed;border-radius:31.21px;animation:animatedBanner 5s linear infinite}.loading-placeholder[_ngcontent-%COMP%]:before{border-radius:31.21px;content:"";display:block;padding-top:90%;background:#ededed;animation:animatedBar 5s linear infinite}.image-to-load[_ngcontent-%COMP%]{position:absolute;top:0px;max-width:100%;display:block;margin:0 auto;opacity:0;transition:opacity .5s ease-in-out}.title[_ngcontent-%COMP%], .subtitle[_ngcontent-%COMP%]{text-align:center;font-family:"Averta",sans-serif;margin-bottom:0}.title[_ngcontent-%COMP%]{font-size:14px;font-weight:500;margin-top:.5em}.subtitle[_ngcontent-%COMP%]{font-size:.8rem;padding-left:1rem;padding-right:1rem}.ion-text-wrap[_ngcontent-%COMP%]{font-size:12px;color:var(--ion-color-gray-alt);margin-left:2em;line-height:1.3}ion-toggle[_ngcontent-%COMP%]{position:absolute;left:0px;zoom:.6;width:3.5em}ion-footer[_ngcontent-%COMP%]{height:135px!important}.popover-container[_ngcontent-%COMP%]{position:relative;display:inline-block}.popover-trigger[_ngcontent-%COMP%]{cursor:pointer;padding:10px;border:1px solid #ccc;background-color:#f9f9f9}.popover-content[_ngcontent-%COMP%]{position:absolute;z-index:1;bottom:94%;left:3.1em;transform:translate(-50%);background:var(--ion-color-secondary);padding:7px;box-shadow:0 5px 10px #0003;width:5em;border-radius:20px}.popover-content[_ngcontent-%COMP%]   p[_ngcontent-%COMP%]{font-size:12px;margin:0;color:#fff}.popover-content[_ngcontent-%COMP%]:after{content:"";position:absolute;top:1.7em;left:2.1em;margin-left:-5px;border-width:10px;border-style:solid;border-color:var(--ion-color-secondary) transparent transparent transparent}.popover-content[_ngcontent-%COMP%]{display:block}',
                ],
              })),
              e
            );
          })(),
        },
      ];
      let m = (() => {
          class e {}
          return (
            (e.ɵfac = function (t) {
              return new (t || e)();
            }),
            (e.ɵmod = l.oAB({ type: e })),
            (e.ɵinj = l.cJS({ imports: [[a.Bz.forChild(u)], a.Bz] })),
            e
          );
        })(),
        f = (() => {
          class e {}
          return (
            (e.ɵfac = function (t) {
              return new (t || e)();
            }),
            (e.ɵmod = l.oAB({ type: e })),
            (e.ɵinj = l.cJS({ imports: [[o.ez, i.u5, r.Pc, h.aw, m]] })),
            e
          );
        })();
    },
  },
]);
