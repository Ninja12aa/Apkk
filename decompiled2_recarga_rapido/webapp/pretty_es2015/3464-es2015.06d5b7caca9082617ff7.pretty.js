"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [3464],
  {
    73464: function (n, e, t) {
      (t.r(e),
        t.d(e, {
          WifiCallPageModule: function () {
            return h;
          },
        }));
      var i = t(38583),
        o = t(3679),
        l = t(5469),
        s = t(94490),
        c = t(34481),
        a = t(39602),
        r = t(88720);
      const d = [{ path: "", component: a.u }];
      let g = (() => {
          class n {}
          return (
            (n.ɵfac = function (e) {
              return new (e || n)();
            }),
            (n.ɵmod = r.oAB({ type: n })),
            (n.ɵinj = r.cJS({ imports: [[c.Bz.forChild(d)], c.Bz] })),
            n
          );
        })(),
        h = (() => {
          class n {}
          return (
            (n.ɵfac = function (e) {
              return new (e || n)();
            }),
            (n.ɵmod = r.oAB({ type: n })),
            (n.ɵinj = r.cJS({ imports: [[i.ez, o.u5, l.aw, s.Pc, g]] })),
            n
          );
        })();
    },
    39602: function (n, e, t) {
      t.d(e, {
        u: function () {
          return N;
        },
      });
      var i = t(97582),
        o = t(68384),
        l = t(63848),
        s = t(88720),
        c = t(94490),
        a = t(5469),
        r = t(49736),
        d = t(88270),
        g = t(48129),
        h = t(38583);
      function u(n, e) {
        if (
          (1 & n &&
            (s.TgZ(0, "div", 10),
            s.TgZ(1, "ion-label", 11),
            s._uU(2),
            s.qZA(),
            s.qZA()),
          2 & n)
        ) {
          const n = s.oxw();
          (s.xp6(2), s.hij(" ", n.keyboardDialedNumber, " "));
        }
      }
      function m(n, e) {
        if ((1 & n && (s.TgZ(0, "ion-label", 15), s._uU(1), s.qZA()), 2 & n)) {
          const n = s.oxw(2);
          (s.xp6(1), s.hij(" ", n.callDuration, " "));
        }
      }
      function C(n, e) {
        (1 & n &&
          (s.TgZ(0, "span", 15), s._uU(1), s.ALo(2, "translate"), s.qZA()),
          2 & n &&
            (s.xp6(1),
            s.hij(" ", s.lcZ(2, 1, "wifi_call_modal.calling_label"), " ")));
      }
      function p(n, e) {
        (1 & n && (s.TgZ(0, "span"), s._uU(1), s.ALo(2, "translate"), s.qZA()),
          2 & n &&
            (s.xp6(1),
            s.hij(
              " ",
              s.lcZ(2, 1, "wifi_call_modal.reconnecting_label"),
              " ",
            )));
      }
      function f(n, e) {
        if (
          (1 & n &&
            (s.TgZ(0, "ion-label"),
            s.YNc(1, C, 3, 3, "span", 14),
            s.YNc(2, p, 3, 3, "span", 3),
            s._UZ(3, "ion-spinner", 16),
            s.qZA()),
          2 & n)
        ) {
          const n = s.oxw(2);
          (s.xp6(1),
            s.Q6J("ngIf", !n.isCallReconnecting),
            s.xp6(1),
            s.Q6J("ngIf", n.isCallReconnecting));
        }
      }
      function v(n, e) {
        if (
          (1 & n &&
            (s.TgZ(0, "div", 10),
            s.TgZ(1, "ion-label", 12),
            s._uU(2),
            s.qZA(),
            s.TgZ(3, "ion-label", 13),
            s._uU(4),
            s.qZA(),
            s.YNc(5, m, 2, 1, "ion-label", 14),
            s.YNc(6, f, 4, 2, "ion-label", 3),
            s.qZA()),
          2 & n)
        ) {
          const n = s.oxw();
          (s.xp6(2),
            s.hij(" ", n.contact.name, " "),
            s.xp6(2),
            s.hij(" +", n.contact.phone_number, " "),
            s.xp6(1),
            s.Q6J("ngIf", n.callDurationSeconds > 0 && !n.isCallReconnecting),
            s.xp6(1),
            s.Q6J("ngIf", 0 == n.callDurationSeconds || n.isCallReconnecting));
        }
      }
      function b(n, e) {
        1 & n && (s.TgZ(0, "div"), s._UZ(1, "img", 23), s.qZA());
      }
      function _(n, e) {
        1 & n && (s.TgZ(0, "div"), s._UZ(1, "img", 24), s.qZA());
      }
      function y(n, e) {
        1 & n && (s.TgZ(0, "div"), s._UZ(1, "img", 25), s.qZA());
      }
      function k(n, e) {
        1 & n && (s.TgZ(0, "div"), s._UZ(1, "img", 26), s.qZA());
      }
      const Z = function (n) {
        return { "action-button-on": n };
      };
      function A(n, e) {
        if (1 & n) {
          const n = s.EpF();
          (s.TgZ(0, "div", 17),
            s.TgZ(1, "div", 18),
            s.TgZ(2, "ion-fab-button", 19),
            s.NdJ("click", function () {
              return (s.CHM(n), s.oxw().handleMicrophoneClick());
            }),
            s.YNc(3, b, 2, 0, "div", 3),
            s.YNc(4, _, 2, 0, "div", 3),
            s.qZA(),
            s.TgZ(5, "ion-label", 20),
            s._uU(6),
            s.ALo(7, "translate"),
            s.qZA(),
            s.qZA(),
            s.TgZ(8, "div", 18),
            s.TgZ(9, "ion-fab-button", 21),
            s.NdJ("click", function () {
              return (s.CHM(n), s.oxw().handleKeyboardVisibility());
            }),
            s.TgZ(10, "div"),
            s._UZ(11, "img", 22),
            s.qZA(),
            s.qZA(),
            s.TgZ(12, "ion-label", 20),
            s._uU(13),
            s.ALo(14, "translate"),
            s.qZA(),
            s.qZA(),
            s.TgZ(15, "div", 18),
            s.TgZ(16, "ion-fab-button", 19),
            s.NdJ("click", function () {
              return (s.CHM(n), s.oxw().handleSpeakerClick());
            }),
            s.YNc(17, y, 2, 0, "div", 3),
            s.YNc(18, k, 2, 0, "div", 3),
            s.qZA(),
            s.TgZ(19, "ion-label", 20),
            s._uU(20),
            s.ALo(21, "translate"),
            s.qZA(),
            s.qZA(),
            s.qZA());
        }
        if (2 & n) {
          const n = s.oxw();
          (s.xp6(2),
            s.Q6J("ngClass", s.VKq(18, Z, n.isMicrophoneButtonPressed))(
              "disabled",
              !n.isCallActive,
            ),
            s.xp6(1),
            s.Q6J("ngIf", !n.isMicrophoneButtonPressed),
            s.xp6(1),
            s.Q6J("ngIf", n.isMicrophoneButtonPressed),
            s.xp6(2),
            s.Oqu(s.lcZ(7, 12, "wifi_call_modal.silence_btn")),
            s.xp6(3),
            s.Q6J("disabled", !n.isCallActive),
            s.xp6(4),
            s.Oqu(s.lcZ(14, 14, "wifi_call_modal.keyboard_btn")),
            s.xp6(3),
            s.Q6J("ngClass", s.VKq(20, Z, n.isSpeakerButtonPressed))(
              "disabled",
              !n.isCallActive,
            ),
            s.xp6(1),
            s.Q6J("ngIf", !n.isSpeakerButtonPressed),
            s.xp6(1),
            s.Q6J("ngIf", n.isSpeakerButtonPressed),
            s.xp6(2),
            s.Oqu(s.lcZ(21, 16, "wifi_call_modal.speaker_btn")));
        }
      }
      function x(n, e) {
        (1 & n &&
          (s.TgZ(0, "div"),
          s.TgZ(1, "ion-row", 27),
          s.TgZ(2, "div", 28),
          s._UZ(3, "ion-icon", 29),
          s.TgZ(4, "div"),
          s._uU(5),
          s.ALo(6, "translate"),
          s.qZA(),
          s.qZA(),
          s.qZA(),
          s.qZA()),
          2 & n &&
            (s.xp6(5),
            s.hij(" ", s.lcZ(6, 1, "wifi_call_modal.wifi_disclaimer"), " ")));
      }
      function P(n, e) {
        if (1 & n) {
          const n = s.EpF();
          (s.TgZ(0, "div", 32),
            s.NdJ("click", function () {
              const e = s.CHM(n).$implicit;
              return s.oxw(2).onKeyboardDialing(e);
            }),
            s._UZ(1, "ion-ripple-effect"),
            s._uU(2),
            s.qZA());
        }
        if (2 & n) {
          const n = e.$implicit;
          (s.xp6(2), s.Oqu(n));
        }
      }
      const L = function () {
        return ["1", "2", "3", "4", "5", "6", "7", "8", "9", "*", "0", "#"];
      };
      function O(n, e) {
        (1 & n && (s.TgZ(0, "div", 30), s.YNc(1, P, 3, 1, "div", 31), s.qZA()),
          2 & n && (s.xp6(1), s.Q6J("ngForOf", s.DdM(1, L))));
      }
      function M(n, e) {
        1 & n && s._UZ(0, "img", 33);
      }
      function w(n, e) {
        1 & n && s._UZ(0, "ion-icon", 34);
      }
      function T(n, e) {
        if (1 & n) {
          const n = s.EpF();
          (s.TgZ(0, "span", 35),
            s.NdJ("click", function () {
              return (s.CHM(n), s.oxw().handleKeyboardVisibility());
            }),
            s._uU(1),
            s.ALo(2, "translate"),
            s.qZA());
        }
        2 & n &&
          (s.xp6(1), s.Oqu(s.lcZ(2, 1, "wifi_call_modal.hide_keyboard")));
      }
      const { Voice: D, Example: R } = o.Plugins;
      let N = (() => {
        class n {
          constructor(n, e, t, i, o, l, s, c, a) {
            ((this.modalCtrl = n),
              (this.alertCtrl = e),
              (this.platform = t),
              (this._translate = i),
              (this._callService = o),
              (this._utilsService = l),
              (this._analyticsService = s),
              (this.ngZone = c),
              (this.cdr = a),
              (this.twilioAccessToken = null),
              (this.isMicrophoneButtonPressed = !1),
              (this.isSpeakerButtonPressed = !1),
              (this.isKeyboardPresent = !1),
              (this.keyboardDialedNumber = ""),
              (this.isCallActive = !1),
              (this.isCallReconnecting = !1),
              (this.callDurationSeconds = 0),
              (this.callDuration = null),
              this.platform.is("ios")
                ? this.registerIOSListeners()
                : this.registerAndroidListeners());
          }
          ngOnInit() {}
          ionViewDidEnter() {
            return (0, i.mG)(this, void 0, void 0, function* () {
              (this._analyticsService.logFirebaseEvent(
                this._analyticsService.CUSTOM_EVENTS.RR_WIFI_CALL_MODAL_OPEN,
              ),
                yield this.setWifiCallToken(),
                this.makeCall());
            });
          }
          ngOnDestroy() {
            (this.destroyAndroidListeners(), this.destroyIOSListeners());
          }
          registerAndroidListeners() {
            ((this.onCallRingingListener = D.addListener("onRinging", () => {
              (console.log("****Event onRinging****"),
                this.ngZone.run(() => {
                  ((this.isCallActive = !0), this.cdr.markForCheck());
                }));
            })),
              (this.onCallConnectedAListener = D.addListener(
                "onConnected",
                () => {
                  const n = this;
                  (setTimeout(function () {
                    n.callTimer();
                  }, 1e4),
                    console.log("****Event onConnected****"));
                },
              )),
              (this.onCallConnectFailureListener = D.addListener(
                "onConnectFailure",
                () =>
                  (0, i.mG)(this, void 0, void 0, function* () {
                    (console.log("****Event onConnectFailure****"),
                      yield this.showCallErrorAlert(),
                      (yield this.modalCtrl.getTop()) &&
                        (yield this.modalCtrl.dismiss()));
                  }),
              )),
              (this.onCallDisconnectedListener = D.addListener(
                "onDisconnected",
                () =>
                  (0, i.mG)(this, void 0, void 0, function* () {
                    (console.log("****Event onCallDisconnectedListener****"),
                      (yield this.modalCtrl.getTop()) &&
                        (yield this.dismiss()));
                  }),
              )),
              (this.onCallCallQualityWarningsChangedListener = D.addListener(
                "onCallQualityWarningsChanged",
                () => {
                  console.log("****Event onCallQualityWarningsChanged****");
                },
              )),
              (this.onCallReconnectingListener = D.addListener(
                "onReconnecting",
                () => {
                  (console.log("****Event onReconnecting****"),
                    this.ngZone.run(() => {
                      ((this.isCallReconnecting = !0), this.cdr.markForCheck());
                    }));
                },
              )),
              (this.onCallReconnectedListener = D.addListener(
                "onReconnected",
                () => {
                  (console.log("****Event onReconnected****"),
                    this.ngZone.run(() => {
                      ((this.isCallReconnecting = !1), this.cdr.markForCheck());
                    }));
                },
              )));
          }
          registerIOSListeners() {
            ((this.onCallDidStartRingingListener = R.addListener(
              "onCallDidStartRinging",
              () => {
                (console.log("****Event onRinging****"),
                  this.ngZone.run(() => {
                    ((this.isCallActive = !0), this.cdr.markForCheck());
                  }));
              },
            )),
              (this.onCallConnectedListener = R.addListener(
                "onCallConnected",
                () => {
                  const n = this;
                  (setTimeout(function () {
                    n.callTimer();
                  }, 1e4),
                    console.log("****Event onCallConnected****"));
                },
              )),
              (this.onCallDidFailToConnectListener = R.addListener(
                "onCallDidFailToConnect",
                () =>
                  (0, i.mG)(this, void 0, void 0, function* () {
                    (console.log("****Event onCallDidFailToConnect****"),
                      yield this.showCallErrorAlert(),
                      (yield this.modalCtrl.getTop()) &&
                        (yield this.dismiss()));
                  }),
              )),
              (this.onCallDidDisconnectListener = R.addListener(
                "onCallDidDisconnect",
                () =>
                  (0, i.mG)(this, void 0, void 0, function* () {
                    (console.log("****Event onCallDidDisconnect****"),
                      (yield this.modalCtrl.getTop()) &&
                        (yield this.dismiss()));
                  }),
              )),
              (this.onCallDidReceiveQualityWarningsListener = R.addListener(
                "onCallDidReceiveQualityWarnings",
                (n) => {
                  console.log("****Event onCallDidReceiveQualityWarnings****");
                },
              )),
              (this.onCallIsReconnectingListener = R.addListener(
                "onCallIsReconnecting",
                () =>
                  (0, i.mG)(this, void 0, void 0, function* () {
                    (console.log("****Event onReconnecting****"),
                      this.ngZone.run(() => {
                        ((this.isCallReconnecting = !0),
                          this.cdr.markForCheck());
                      }));
                  }),
              )),
              (this.onCallDidReconnectListener = R.addListener(
                "onCallDidReconnect",
                () =>
                  (0, i.mG)(this, void 0, void 0, function* () {
                    this.ngZone.run(() => {
                      ((this.isCallReconnecting = !1), this.cdr.markForCheck());
                    });
                  }),
              )));
          }
          destroyAndroidListeners() {
            (this.onCallRingingListener && this.onCallRingingListener.remove(),
              this.onCallConnectFailureListener &&
                this.onCallConnectFailureListener.remove(),
              this.onCallConnectedAListener &&
                this.onCallConnectedAListener.remove(),
              this.onCallReconnectingListener &&
                this.onCallReconnectingListener.remove(),
              this.onCallReconnectedListener &&
                this.onCallReconnectedListener.remove(),
              this.onCallDisconnectedListener &&
                this.onCallDisconnectedListener.remove(),
              this.onCallCallQualityWarningsChangedListener &&
                this.onCallCallQualityWarningsChangedListener.remove());
          }
          destroyIOSListeners() {
            (this.onCallDidStartRingingListener &&
              this.onCallDidStartRingingListener.remove(),
              this.onCallConnectedListener &&
                this.onCallConnectedListener.remove(),
              this.onCallDidFailToConnectListener &&
                this.onCallDidFailToConnectListener.remove(),
              this.onCallDidDisconnectListener &&
                this.onCallDidDisconnectListener.remove(),
              this.onCallIsReconnectingListener &&
                this.onCallIsReconnectingListener.remove(),
              this.onCallDidReconnectListener &&
                this.onCallDidReconnectListener.remove());
          }
          setWifiCallToken() {
            return (0, i.mG)(this, void 0, void 0, function* () {
              let n = yield this._callService.getWifiCallToken().toPromise();
              this.twilioAccessToken = n.token;
            });
          }
          callTimer() {
            setInterval(() => {
              (this.callDurationSeconds++,
                (this.callDuration = new Date(1e3 * this.callDurationSeconds)
                  .toISOString()
                  .substring(14, 19)),
                this.cdr.markForCheck());
            }, 1e3);
          }
          handleMicrophoneClick() {
            this.isCallActive &&
              ((this.isMicrophoneButtonPressed =
                !this.isMicrophoneButtonPressed),
              this.platform.is("android") ? D.microphone() : R.muteCall());
          }
          handleKeyboardVisibility() {
            setTimeout(() => {
              ((this.isKeyboardPresent = !this.isKeyboardPresent),
                (this.keyboardDialedNumber = ""),
                this.cdr.markForCheck());
            }, 200);
          }
          onKeyboardDialing(n) {
            return (0, i.mG)(this, void 0, void 0, function* () {
              this.keyboardDialedNumber = this.keyboardDialedNumber + n;
              const e = `${n}`;
              yield ((n) =>
                (0, i.mG)(this, void 0, void 0, function* () {
                  try {
                    this.platform.is("android")
                      ? D.sendDigit({ digit: n })
                      : R.sendDigit({ digit: n });
                  } catch (e) {
                    yield this.showCallErrorAlert();
                  }
                }))(e);
            });
          }
          handleSpeakerClick() {
            return (0, i.mG)(this, void 0, void 0, function* () {
              this.isCallActive &&
                ((this.isSpeakerButtonPressed = !this.isSpeakerButtonPressed),
                this.isSpeakerButtonPressed
                  ? this.platform.is("android")
                    ? D.speaker()
                    : R.speaker()
                  : this.platform.is("android")
                    ? D.earpiece()
                    : R.speaker());
            });
          }
          handleCancelCallClick() {
            return (0, i.mG)(this, void 0, void 0, function* () {
              try {
                ((this.isCallActive = !1),
                  (this.isMicrophoneButtonPressed = !1),
                  (this.isSpeakerButtonPressed = !1),
                  this.platform.is("android") ? D.cancel() : R.cancel());
              } catch (n) {
                console.log(n);
              }
              yield this.dismiss();
            });
          }
          makeCall() {
            return (0, i.mG)(this, void 0, void 0, function* () {
              this.platform.is("android")
                ? yield this.startCallAndroid()
                : this.platform.is("ios") && (yield this.startCallIOS());
            });
          }
          startCallAndroid() {
            return (0, i.mG)(this, void 0, void 0, function* () {
              const n = `+${this.userPhoneNumber}`,
                e = `+${this.contact.phone_number}`,
                t = this.twilioAccessToken,
                o = yield this._callService
                  .getCallReportActivityUrl()
                  .toPromise();
              yield ((n, e, t, o) =>
                (0, i.mG)(this, void 0, void 0, function* () {
                  try {
                    (yield D.sendAccessToken({ accessToken: t }),
                      yield D.call({
                        fromNumber: n,
                        callNumber: e,
                        accessToken: t,
                        reportActivityUrl: o,
                      }));
                  } catch (i) {
                    yield this.showCallErrorAlert();
                  }
                }))(n, e, t, o);
            });
          }
          startCallIOS() {
            return (0, i.mG)(this, void 0, void 0, function* () {
              ((n, e, t, o, l) => {
                (0, i.mG)(this, void 0, void 0, function* () {
                  try {
                    yield R.call({
                      fromNumber: n,
                      callNumber: e,
                      callName: t,
                      accessToken: o,
                      reportActivityUrl: l,
                    });
                  } catch (i) {
                    yield this.showCallErrorAlert();
                  }
                });
              })(
                `+${this.userPhoneNumber}`,
                `+${this.contact.phone_number}`,
                `${this.contact.name}`,
                this.twilioAccessToken,
                yield this._callService.getCallReportActivityUrl().toPromise(),
              );
            });
          }
          showCallErrorAlert() {
            return (0, i.mG)(this, void 0, void 0, function* () {
              yield this._utilsService.showErrorAlert(
                this._translate.instant("wifi_call_modal.call_error_msg"),
                this._translate.instant("wifi_call_modal.call_error_header"),
              );
            });
          }
          dismiss() {
            return (0, i.mG)(this, void 0, void 0, function* () {
              ((yield l.Z.getStatus()).connected ||
                (yield this._utilsService.showNetworkErrorLoading(),
                yield this._utilsService.showNetworkErrorToast("bottom", !0)),
                yield this.modalCtrl.dismiss());
            });
          }
        }
        return (
          (n.ɵfac = function (e) {
            return new (e || n)(
              s.Y36(c.IN),
              s.Y36(c.Br),
              s.Y36(c.t4),
              s.Y36(a.sK),
              s.Y36(r.M),
              s.Y36(d.F),
              s.Y36(g.y),
              s.Y36(s.R0b),
              s.Y36(s.sBO),
            );
          }),
          (n.ɵcmp = s.Xpm({
            type: n,
            selectors: [["app-wifi-call"]],
            inputs: {
              userPhoneNumber: "userPhoneNumber",
              contact: "contact",
              recentCall: "recentCall",
            },
            decls: 15,
            vars: 9,
            consts: [
              [1, "main-container"],
              ["class", "data-container", 4, "ngIf"],
              ["class", "options-container", 4, "ngIf"],
              [4, "ngIf"],
              ["class", "keyboard-container", 4, "ngIf"],
              [1, "cancel-call-container"],
              [1, "cancel-call-button", 3, "disabled", "click"],
              [
                "class",
                "action-button-icon",
                "src",
                "../../../assets/imgs/call-end.svg",
                4,
                "ngIf",
              ],
              [
                "class",
                "rotate-icon",
                "color",
                "light",
                "name",
                "sync-outline",
                "style",
                "font-size: 2em",
                4,
                "ngIf",
              ],
              ["class", "hide-btn", 3, "click", 4, "ngIf"],
              [1, "data-container"],
              ["id", "keyboard-number"],
              ["id", "contact-name"],
              ["id", "contact-phone-number"],
              ["class", "call-status", 4, "ngIf"],
              [1, "call-status"],
              [
                "name",
                "dots",
                "color",
                "darkgray-alt",
                2,
                "position",
                "relative",
                "top",
                "0.6em",
              ],
              [1, "options-container"],
              [1, "option"],
              [
                1,
                "action-button",
                "action-button-off",
                3,
                "ngClass",
                "disabled",
                "click",
              ],
              [1, "call-action-label"],
              [
                1,
                "action-button",
                "action-button-off",
                "ripple-color",
                3,
                "disabled",
                "click",
              ],
              [
                "src",
                "../../../assets/imgs/keyboard-off.svg",
                1,
                "action-button-icon",
              ],
              [
                "src",
                "../../../assets/imgs/mic-off.svg",
                1,
                "action-button-icon",
              ],
              [
                "src",
                "../../../assets/imgs/mic-on.svg",
                1,
                "action-button-icon",
              ],
              [
                "src",
                "../../../assets/imgs/speaker-off.svg",
                1,
                "action-button-icon",
              ],
              [
                "src",
                "../../../assets/imgs/speaker-on.svg",
                1,
                "action-button-icon",
              ],
              [1, "small-text-container"],
              [1, "small-text"],
              ["name", "information-circle-outline", "color", "medium"],
              [1, "keyboard-container"],
              [
                "class",
                "key ripple-parent ion-activatable",
                3,
                "click",
                4,
                "ngFor",
                "ngForOf",
              ],
              [1, "key", "ripple-parent", "ion-activatable", 3, "click"],
              [
                "src",
                "../../../assets/imgs/call-end.svg",
                1,
                "action-button-icon",
              ],
              [
                "color",
                "light",
                "name",
                "sync-outline",
                1,
                "rotate-icon",
                2,
                "font-size",
                "2em",
              ],
              [1, "hide-btn", 3, "click"],
            ],
            template: function (n, e) {
              (1 & n &&
                (s.TgZ(0, "ion-header"),
                s._UZ(1, "ion-toolbar"),
                s.qZA(),
                s.TgZ(2, "ion-content"),
                s.TgZ(3, "div", 0),
                s.YNc(4, u, 3, 1, "div", 1),
                s.YNc(5, v, 7, 4, "div", 1),
                s.YNc(6, A, 22, 22, "div", 2),
                s.YNc(7, x, 7, 3, "div", 3),
                s.YNc(8, O, 2, 2, "div", 4),
                s.TgZ(9, "div", 5),
                s.TgZ(10, "div"),
                s.TgZ(11, "ion-fab-button", 6),
                s.NdJ("click", function () {
                  return e.handleCancelCallClick();
                }),
                s.YNc(12, M, 1, 0, "img", 7),
                s.YNc(13, w, 1, 0, "ion-icon", 8),
                s.qZA(),
                s.YNc(14, T, 3, 3, "span", 9),
                s.qZA(),
                s.qZA(),
                s.qZA(),
                s.qZA()),
                2 & n &&
                  (s.xp6(4),
                  s.Q6J("ngIf", e.keyboardDialedNumber.length),
                  s.xp6(1),
                  s.Q6J("ngIf", !e.keyboardDialedNumber.length),
                  s.xp6(1),
                  s.Q6J("ngIf", !e.isKeyboardPresent),
                  s.xp6(1),
                  s.Q6J("ngIf", !e.isKeyboardPresent),
                  s.xp6(1),
                  s.Q6J("ngIf", e.isKeyboardPresent),
                  s.xp6(3),
                  s.Q6J("disabled", !e.isCallActive),
                  s.xp6(1),
                  s.Q6J("ngIf", e.isCallActive),
                  s.xp6(1),
                  s.Q6J("ngIf", !e.isCallActive),
                  s.xp6(1),
                  s.Q6J("ngIf", e.isKeyboardPresent)));
            },
            directives: [
              c.Gu,
              c.sr,
              c.W2,
              h.O5,
              c.W4,
              c.Q$,
              c.PQ,
              h.mk,
              c.Nd,
              c.gu,
              h.sg,
              c.H$,
            ],
            pipes: [a.X$],
            styles: [
              "#contact-name[_ngcontent-%COMP%]{font-size:2em;white-space:nowrap;overflow:hidden;text-overflow:ellipsis;max-width:100%}#keyboard-number[_ngcontent-%COMP%]{font-size:2.5em;max-width:100%}#contact-phone-number[_ngcontent-%COMP%]{font-size:1em;color:#455876}.call-status[_ngcontent-%COMP%]{color:#455876;font-size:1.2em}.main-container[_ngcontent-%COMP%]{height:100%;display:flex;flex-direction:column;align-items:center;justify-content:center}.data-container[_ngcontent-%COMP%]{display:flex;flex:2;flex-direction:column;justify-content:center;align-items:center;max-width:100%;padding:0 20px}.options-container[_ngcontent-%COMP%]{width:100%;display:flex;flex:2;flex-direction:row;justify-content:space-evenly}.option[_ngcontent-%COMP%]{display:flex;flex-direction:column;align-items:center}.action-button[_ngcontent-%COMP%]{height:6em;width:6em;padding:5%;--box-shadow: none}.action-button-off[_ngcontent-%COMP%]{--background: #FFFFFF}.action-button-on[_ngcontent-%COMP%]{--background: #222E42}.action-button-icon[_ngcontent-%COMP%]{width:2em;height:2em}.cancel-call-container[_ngcontent-%COMP%]{display:flex;flex:1;justify-content:center;align-items:center;margin:0 0 1em}.cancel-call-container[_ngcontent-%COMP%] > div[_ngcontent-%COMP%]{position:relative}.cancel-call-container[_ngcontent-%COMP%] > div[_ngcontent-%COMP%]   .hide-btn[_ngcontent-%COMP%]{position:absolute;right:-100px;top:30px}.cancel-call-container[_ngcontent-%COMP%] > div[_ngcontent-%COMP%]   .delete-btn[_ngcontent-%COMP%]{position:absolute;left:-100px;top:15px}.cancel-call-container[_ngcontent-%COMP%] > div[_ngcontent-%COMP%]   .delete-btn[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:2.5em}.cancel-call-button[_ngcontent-%COMP%]{height:5.15em;width:5.15em;--background: #F05D5E;--box-shadow: none}ion-fab-button[_ngcontent-%COMP%]   div[_ngcontent-%COMP%]{display:flex;justify-content:center;align-items:center;width:100%;height:100%}ion-fab-button[_ngcontent-%COMP%]   div[_ngcontent-%COMP%]   img[_ngcontent-%COMP%]{width:2.29em;height:2.29em}.call-action-label[_ngcontent-%COMP%]{font-size:12px;margin-top:5px}.keyboard-container[_ngcontent-%COMP%]{display:grid;grid-template-columns:repeat(3,1fr);grid-column-gap:1em;-moz-column-gap:1em;column-gap:1em;margin:1em 0}.keyboard-container[_ngcontent-%COMP%]   .key[_ngcontent-%COMP%]{background:white;border-radius:50%;color:#000;padding:.6em .9em;margin-bottom:.5em;font-size:1.8em;font-weight:bold}.small-text-container[_ngcontent-%COMP%]{margin-top:2em;margin-bottom:1em;font-size:13px;color:var(--ion-color-gray-alt);padding:1.5em .7em;background:#e9eafc;border-radius:10px;box-sizing:border-box;width:23em;position:relative;bottom:4em}.small-text-container[_ngcontent-%COMP%]   .small-text[_ngcontent-%COMP%]{color:var(--ion-color-darkgray-alt)}.small-text-container[_ngcontent-%COMP%]   .small-text[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{display:inline-block;width:15%;vertical-align:top;font-size:1.5em}.small-text-container[_ngcontent-%COMP%]   .small-text[_ngcontent-%COMP%]   div[_ngcontent-%COMP%]{width:85%;display:inline-block}.small-text-container[_ngcontent-%COMP%]   .small-text[_ngcontent-%COMP%]   div[_ngcontent-%COMP%]   .highlight[_ngcontent-%COMP%]{font-weight:bold;color:var(--ion-color-tertiary)}.ripple-parent[_ngcontent-%COMP%]{position:relative;overflow:hidden}.ripple-color[_ngcontent-%COMP%]{--ripple-color: black}",
            ],
            changeDetection: 0,
          })),
          n
        );
      })();
    },
  },
]);
