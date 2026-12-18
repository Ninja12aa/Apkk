"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [6256],
  {
    76256: function (e, n, o) {
      (o.r(n),
        o.d(n, {
          ChangePasswordPageModule: function () {
            return p;
          },
        }));
      var t = o(38583),
        i = o(3679),
        r = o(5469),
        a = o(94490),
        s = o(34481),
        c = o(1272),
        l = o(88720);
      const d = [{ path: "", component: c.w }];
      let g = (() => {
        class e {}
        return (
          (e.ɵfac = function (n) {
            return new (n || e)();
          }),
          (e.ɵmod = l.oAB({ type: e })),
          (e.ɵinj = l.cJS({ imports: [[s.Bz.forChild(d)], s.Bz] })),
          e
        );
      })();
      var h = o(22522);
      let p = (() => {
        class e {}
        return (
          (e.ɵfac = function (n) {
            return new (n || e)();
          }),
          (e.ɵmod = l.oAB({ type: e })),
          (e.ɵinj = l.cJS({
            imports: [[t.ez, i.u5, i.UX, r.aw, a.Pc, g, h.D]],
          })),
          e
        );
      })();
    },
    1272: function (e, n, o) {
      o.d(n, {
        w: function () {
          return u;
        },
      });
      var t = o(97582),
        i = o(3679),
        r = o(88720),
        a = o(94490),
        s = o(5469),
        c = o(71155),
        l = o(88270),
        d = o(73071),
        g = o(75489),
        h = o(48129),
        p = o(38583);
      function m(e, n) {
        (1 & e &&
          (r.TgZ(0, "span", 19),
          r._UZ(1, "ion-icon", 20),
          r._uU(2),
          r.ALo(3, "translate"),
          r.qZA()),
          2 & e &&
            (r.xp6(2),
            r.hij(
              " ",
              r.lcZ(3, 1, "change_password_modal.password_min_char"),
              " ",
            )));
      }
      function f(e, n) {
        (1 & e &&
          (r.TgZ(0, "span", 19),
          r._UZ(1, "ion-icon", 20),
          r._uU(2),
          r.ALo(3, "translate"),
          r.qZA()),
          2 & e &&
            (r.xp6(2),
            r.hij(
              " ",
              r.lcZ(3, 1, "change_password_modal.password_must_coincide"),
              " ",
            )));
      }
      let u = (() => {
        class e {
          constructor(e, n, o, t, r, a, s, c, l) {
            ((this.modalCtrl = e),
              (this.actionSheetCtrl = n),
              (this.formBuilder = o),
              (this._translate = t),
              (this._languageService = r),
              (this._utilsService = a),
              (this._userService = s),
              (this._authService = c),
              (this._analyticsService = l),
              (this.showPassword = !1),
              (this.showConfirmPassword = !1),
              (this.changePasswordForm = this.formBuilder.group({
                password: ["", [i.kI.required, i.kI.minLength(4)]],
                confirmPassword: ["", [i.kI.required]],
              })));
          }
          ionViewDidEnter() {
            (this._analyticsService.logFirebaseEvent(
              this._analyticsService.CUSTOM_EVENTS
                .RR_CHANGE_PASSWORD_MODAL_OPEN,
            ),
              (this.changePasswordData = this.data));
          }
          changeProfilePassword() {
            return (0, t.mG)(this, void 0, void 0, function* () {
              (yield this._utilsService.showLoading(),
                this._userService
                  .changeProfilePassword({
                    plainPassword:
                      this.changePasswordForm.controls.password.value,
                  })
                  .subscribe(
                    (e) =>
                      (0, t.mG)(this, void 0, void 0, function* () {
                        yield this._authService.logout();
                        const e = {
                          username: this.changePasswordData.username,
                          password:
                            this.changePasswordForm.controls.password.value,
                        };
                        this._authService
                          .login(e, this._languageService.getLanguage())
                          .subscribe(
                            (n) =>
                              (0, t.mG)(this, void 0, void 0, function* () {
                                (yield this._authService.storeToken(n),
                                  yield this.handleCredentialSavePostLogin(
                                    e.username,
                                    e.password,
                                  ),
                                  this._utilsService.dismissLoading(),
                                  this._analyticsService.logFacebookEvent(
                                    this._analyticsService.FACEBOOK_EVENTS
                                      .UPDATE_USER_PROFILE,
                                    { field_updated: "password" },
                                  ),
                                  yield this.modalCtrl.dismiss(),
                                  yield this._utilsService.showSuccessAlert(
                                    this._translate.instant(
                                      "utils_service.password_changed",
                                    ),
                                  ));
                              }),
                            () =>
                              (0, t.mG)(this, void 0, void 0, function* () {
                                (yield this._utilsService.dismissLoading(),
                                  yield this._utilsService.showErrorAlert(
                                    this._utilsService.messages.GENERAL_ERROR,
                                  ));
                              }),
                          );
                      }),
                    (e) =>
                      (0, t.mG)(this, void 0, void 0, function* () {
                        (yield this._utilsService.dismissLoading(),
                          yield this._utilsService.showErrorAlert(
                            this._utilsService.messages.GENERAL_ERROR,
                          ));
                      }),
                  ));
            });
          }
          dismiss() {
            return (0, t.mG)(this, void 0, void 0, function* () {
              yield this.modalCtrl.dismiss();
            });
          }
          handleCredentialSavePostLogin(e, n) {
            return (0, t.mG)(this, void 0, void 0, function* () {
              if (!e || !n) return;
              const o = yield this._authService.storeCredentialsForLogin(e, n);
              (yield this._authService.saveCredentialsLocalWithConsent(e, n),
                "saved" === o &&
                  (yield new Promise((e) => setTimeout(e, 1200))));
            });
          }
        }
        return (
          (e.ɵfac = function (n) {
            return new (n || e)(
              r.Y36(a.IN),
              r.Y36(a.BX),
              r.Y36(i.qu),
              r.Y36(s.sK),
              r.Y36(c.T),
              r.Y36(l.F),
              r.Y36(d.K),
              r.Y36(g.e),
              r.Y36(h.y),
            );
          }),
          (e.ɵcmp = r.Xpm({
            type: e,
            selectors: [["ng-component"]],
            inputs: { data: "data" },
            decls: 34,
            vars: 23,
            consts: [
              ["fullscreen", ""],
              [1, "change-password-sheet", "modal-sheet-small"],
              ["aria-hidden", "true", 1, "sheet-handle"],
              [
                "type",
                "button",
                "aria-label",
                "Close",
                1,
                "cpf-close",
                3,
                "click",
              ],
              ["name", "close-outline"],
              [1, "cpf-header"],
              ["name", "lock-closed-outline", "aria-hidden", "true"],
              [1, "cpf-scroll"],
              [
                "id",
                "changePasswordForm",
                "autocomplete",
                "on",
                "novalidate",
                "",
                1,
                "cpf-form",
                3,
                "formGroup",
                "ngSubmit",
              ],
              [
                "type",
                "email",
                "tabindex",
                "-1",
                "aria-hidden",
                "true",
                "name",
                "username",
                "autocomplete",
                "username",
                2,
                "display",
                "none",
                3,
                "value",
              ],
              [1, "rr-form-body"],
              [1, "rr-form-label-row"],
              [1, "rr-form-label"],
              [1, "rr-form-input"],
              [
                "formControlName",
                "password",
                "name",
                "new-password",
                "id",
                "profile-new-password",
                "autocomplete",
                "new-password",
                "autocapitalize",
                "off",
                "autocorrect",
                "off",
                "spellcheck",
                "false",
                "maxlength",
                "40",
                3,
                "type",
                "ngModel",
                "ngModelChange",
              ],
              [1, "visibility-toggle-1", 3, "name", "click"],
              ["class", "text-error color-danger", 4, "ngIf"],
              [
                "formControlName",
                "confirmPassword",
                "name",
                "confirm-new-password",
                "id",
                "profile-confirm-password",
                "autocomplete",
                "new-password",
                "autocapitalize",
                "off",
                "autocorrect",
                "off",
                "spellcheck",
                "false",
                "maxlength",
                "40",
                3,
                "type",
                "ngModel",
                "ngModelChange",
              ],
              [
                "type",
                "button",
                1,
                "rr-btn",
                "rr-btn--primary",
                3,
                "disabled",
                "click",
              ],
              [1, "text-error", "color-danger"],
              ["name", "close-circle"],
            ],
            template: function (e, n) {
              (1 & e &&
                (r.TgZ(0, "ion-content", 0),
                r.TgZ(1, "div", 1),
                r._UZ(2, "div", 2),
                r.TgZ(3, "button", 3),
                r.NdJ("click", function () {
                  return n.dismiss();
                }),
                r._UZ(4, "ion-icon", 4),
                r.qZA(),
                r.TgZ(5, "div", 5),
                r._UZ(6, "ion-icon", 6),
                r.TgZ(7, "h3"),
                r._uU(8),
                r.ALo(9, "translate"),
                r.qZA(),
                r.qZA(),
                r.TgZ(10, "div", 7),
                r.TgZ(11, "form", 8),
                r.NdJ("ngSubmit", function () {
                  return n.changeProfilePassword();
                }),
                r._UZ(12, "input", 9),
                r.TgZ(13, "div", 10),
                r.TgZ(14, "div", 11),
                r.TgZ(15, "label", 12),
                r._uU(16),
                r.ALo(17, "translate"),
                r.qZA(),
                r.qZA(),
                r.TgZ(18, "div", 13),
                r.TgZ(19, "ion-input", 14),
                r.NdJ("ngModelChange", function (e) {
                  return (n.newPassword = e);
                }),
                r.qZA(),
                r.TgZ(20, "ion-icon", 15),
                r.NdJ("click", function () {
                  return (n.showPassword = !n.showPassword);
                }),
                r.qZA(),
                r.qZA(),
                r.YNc(21, m, 4, 3, "span", 16),
                r.TgZ(22, "div", 11),
                r.TgZ(23, "label", 12),
                r._uU(24),
                r.ALo(25, "translate"),
                r.qZA(),
                r.qZA(),
                r.TgZ(26, "div", 13),
                r.TgZ(27, "ion-input", 17),
                r.NdJ("ngModelChange", function (e) {
                  return (n.confirmPassword = e);
                }),
                r.qZA(),
                r.TgZ(28, "ion-icon", 15),
                r.NdJ("click", function () {
                  return (n.showConfirmPassword = !n.showConfirmPassword);
                }),
                r.qZA(),
                r.qZA(),
                r.YNc(29, f, 4, 3, "span", 16),
                r.qZA(),
                r.qZA(),
                r.qZA(),
                r.qZA(),
                r.qZA(),
                r.TgZ(30, "ion-footer"),
                r.TgZ(31, "ion-button", 18),
                r.NdJ("click", function () {
                  return n.changeProfilePassword();
                }),
                r._uU(32),
                r.ALo(33, "translate"),
                r.qZA(),
                r.qZA()),
                2 & e &&
                  (r.xp6(8),
                  r.Oqu(r.lcZ(9, 15, "change_password_modal.change_password")),
                  r.xp6(3),
                  r.Q6J("formGroup", n.changePasswordForm),
                  r.xp6(1),
                  r.Q6J(
                    "value",
                    (null == n.changePasswordData
                      ? null
                      : n.changePasswordData.username) || "",
                  ),
                  r.xp6(4),
                  r.hij(
                    " ",
                    r.lcZ(17, 17, "change_password_modal.new_password"),
                    " ",
                  ),
                  r.xp6(3),
                  r.Q6J("type", n.showPassword ? "text" : "password")(
                    "ngModel",
                    n.newPassword,
                  ),
                  r.xp6(1),
                  r.Q6J(
                    "name",
                    n.showPassword ? "eye-off-outline" : "eye-outline",
                  ),
                  r.xp6(1),
                  r.Q6J(
                    "ngIf",
                    n.changePasswordForm.controls.password.dirty &&
                      n.changePasswordForm.controls.password.invalid,
                  ),
                  r.xp6(3),
                  r.hij(
                    " ",
                    r.lcZ(25, 19, "change_password_modal.repeat_password"),
                    " ",
                  ),
                  r.xp6(3),
                  r.Q6J("type", n.showConfirmPassword ? "text" : "password")(
                    "ngModel",
                    n.confirmPassword,
                  ),
                  r.xp6(1),
                  r.Q6J(
                    "name",
                    n.showConfirmPassword ? "eye-off-outline" : "eye-outline",
                  ),
                  r.xp6(1),
                  r.Q6J(
                    "ngIf",
                    n.changePasswordForm.controls.confirmPassword.dirty &&
                      n.changePasswordForm.controls.password.valid &&
                      n.newPassword != n.confirmPassword,
                  ),
                  r.xp6(2),
                  r.Q6J(
                    "disabled",
                    n.changePasswordForm.invalid ||
                      n.newPassword != n.confirmPassword,
                  ),
                  r.xp6(1),
                  r.hij(
                    " ",
                    r.lcZ(33, 21, "change_password_modal.change_password"),
                    " ",
                  )));
            },
            directives: [
              a.W2,
              a.gu,
              i._Y,
              i.JL,
              i.sg,
              a.pK,
              a.j9,
              i.JJ,
              i.u,
              i.nD,
              p.O5,
              a.fr,
              a.YG,
            ],
            pipes: [s.X$],
            styles: [
              '@charset "UTF-8";.modal-sheet-small[_ngcontent-%COMP%], .change-password-sheet[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-small);height:var(--modal-height-small)}.modal-sheet-small[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .change-password-sheet[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .change-password-sheet[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .change-password-sheet[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-small[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%], .change-password-sheet[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-small[_ngcontent-%COMP%], .change-password-sheet[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-medium[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-medium);height:var(--modal-height-medium)}.modal-sheet-medium[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-medium[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-medium[_ngcontent-%COMP%]{padding:10px 18px 0}}.modal-sheet-large[_ngcontent-%COMP%]{position:fixed;left:0;right:0;bottom:0;max-height:var(--modal-max-height);min-height:unset;min-height:var(--modal-min-height, unset);border-radius:22px 22px 0 0;background:#ffffff;box-shadow:0 -2px 4px #0000000a,0 -8px 24px #00000014,0 -16px 32px #0000000f;padding:12px 18px 0;overflow:hidden;display:flex;flex-direction:column;transition:height .25s cubic-bezier(.33,1,.68,1);will-change:height;min-height:var(--modal-height-large);height:var(--modal-height-large)}.modal-sheet-large[_ngcontent-%COMP%]   .acf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .cpf-scroll[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .modal-scroll-content[_ngcontent-%COMP%], .modal-sheet-large[_ngcontent-%COMP%]   .scroll-content[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch;padding-bottom:90px}@media (max-width: 380px){.modal-sheet-large[_ngcontent-%COMP%]{padding:10px 18px 0}}.sheet-handle[_ngcontent-%COMP%]{width:44px;height:5px;border-radius:9999px;background:#e3e6ef;margin:4px auto 12px;flex-shrink:0;z-index:3}.acf-close[_ngcontent-%COMP%]{position:absolute;right:12px;top:12px;width:30px;height:30px;border-radius:999px;border:0;background:#f3f4f8;box-shadow:0 2px 6px #0f1f440f;display:grid;place-items:center;z-index:4}.acf-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#5e6d8d}.acf-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:2px 2px 0;flex-shrink:0;margin-bottom:.8em}.acf-header[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#6a6cec;background:#f5f6ff;border-radius:10px;padding:6px}.acf-header[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{margin:0;font-size:16px;font-weight:700;color:#1d1f28}.custom-toolbar-searchbar[_ngcontent-%COMP%]{padding-left:0!important;padding-right:0!important}ion-content[_ngcontent-%COMP%]{--background: transparent;position:relative}.cpf-close[_ngcontent-%COMP%]{position:absolute;right:12px;top:12px;width:30px;height:30px;border-radius:999px;border:0;background:#f3f4f8;box-shadow:0 2px 6px #0f1f440f;display:grid;place-items:center;z-index:4}.cpf-close[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:18px;color:#5e6d8d}.cpf-header[_ngcontent-%COMP%]{display:flex;align-items:center;grid-gap:10px;gap:10px;padding:2px 2px 0;flex-shrink:0;margin-bottom:.8em}.cpf-header[_ngcontent-%COMP%]   ion-icon[_ngcontent-%COMP%]{font-size:20px;color:#6a6cec;background:#f5f6ff;border-radius:10px;padding:6px}.cpf-header[_ngcontent-%COMP%]   h3[_ngcontent-%COMP%]{margin:0;font-size:16px;font-weight:700;color:#1d1f28}.cpf-scroll[_ngcontent-%COMP%]{flex:1;min-height:0;overflow-y:auto;-webkit-overflow-scrolling:touch}.cpf-form[_ngcontent-%COMP%]{display:flex;flex-direction:column;min-height:100%}.rr-form-body[_ngcontent-%COMP%]{display:grid;grid-gap:10px;gap:10px;padding:4px 2px 6px}.rr-form-input[_ngcontent-%COMP%]{display:flex;align-items:center}.rr-form-input[_ngcontent-%COMP%]   ion-input[_ngcontent-%COMP%]{flex:1;--padding-start: 0;--padding-end: 0;height:1.5em;letter-spacing:1px}.rr-form-label[_ngcontent-%COMP%]{font-size:14px;font-weight:600;color:#6a7386;letter-spacing:.2px}.rr-form-label-row[_ngcontent-%COMP%]{display:flex;align-items:center;margin:6px 2px 0}.rr-form-label-row[_ngcontent-%COMP%]   .rr-form-label[_ngcontent-%COMP%]{margin:0}.text-error[_ngcontent-%COMP%]{display:inline-flex;align-items:center;grid-gap:6px;gap:6px;font-size:12px;margin:2px 2px 6px}.visibility-toggle-1[_ngcontent-%COMP%]{font-size:20px;color:var(--ion-color-gray-alt);cursor:pointer;z-index:10;margin-left:12px;margin-right:0}',
            ],
          })),
          e
        );
      })();
    },
  },
]);
