"use strict";
(self.webpackChunkrrAppIonic = self.webpackChunkrrAppIonic || []).push([
  [7346],
  {
    87346: function (e, r, t) {
      (t.r(r),
        t.d(r, {
          SecureStoragePluginWeb: function () {
            return s;
          },
        }));
      var o = t(68384);
      class s extends o.WebPlugin {
        constructor() {
          (super(...arguments),
            (this.PREFIX = "cap_sec_"),
            (this.addPrefix = (e) => this.PREFIX + e),
            (this.removePrefix = (e) => e.replace(this.PREFIX, "")));
        }
        get(e) {
          const r = localStorage.getItem(this.addPrefix(e.key));
          return null !== r
            ? Promise.resolve({ value: atob(r) })
            : Promise.reject("Item with given key does not exist");
        }
        set(e) {
          return (
            localStorage.setItem(this.addPrefix(e.key), btoa(e.value)),
            Promise.resolve({ value: !0 })
          );
        }
        remove(e) {
          return localStorage.getItem(this.addPrefix(e.key))
            ? (localStorage.removeItem(this.addPrefix(e.key)),
              Promise.resolve({ value: !0 }))
            : Promise.reject("Item with given key does not exist");
        }
        clear() {
          for (const e in localStorage)
            0 === e.indexOf(this.PREFIX) && localStorage.removeItem(e);
          return Promise.resolve({ value: !0 });
        }
        keys() {
          const e = Object.keys(localStorage)
            .filter((e) => 0 === e.indexOf(this.PREFIX))
            .map(this.removePrefix);
          return Promise.resolve({ value: e });
        }
        getPlatform() {
          return Promise.resolve({ value: "web" });
        }
      }
    },
  },
]);
