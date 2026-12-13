
  cordova.define('cordova/plugin_list', function(require, exports, module) {
    module.exports = [
      {
          "id": "cordova-plugin-chooser.Chooser",
          "file": "plugins/cordova-plugin-chooser/www/chooser.js",
          "pluginId": "cordova-plugin-chooser",
        "clobbers": [
          "chooser"
        ]
        },
      {
          "id": "cordova-plugin-inappbrowser.inappbrowser",
          "file": "plugins/cordova-plugin-inappbrowser/www/inappbrowser.js",
          "pluginId": "cordova-plugin-inappbrowser",
        "clobbers": [
          "cordova.InAppBrowser.open"
        ]
        },
      {
          "id": "cordova-plugin-file-opener2.FileOpener2",
          "file": "plugins/cordova-plugin-file-opener2/www/plugins.FileOpener2.js",
          "pluginId": "cordova-plugin-file-opener2",
        "clobbers": [
          "cordova.plugins.fileOpener2"
        ]
        },
      {
          "id": "cordova-plugin-android-permissions.Permissions",
          "file": "plugins/cordova-plugin-android-permissions/www/permissions.js",
          "pluginId": "cordova-plugin-android-permissions",
        "clobbers": [
          "cordova.plugins.permissions"
        ]
        },
      {
          "id": "cordova-plugin-filechooser.FileChooser",
          "file": "plugins/cordova-plugin-filechooser/www/fileChooser.js",
          "pluginId": "cordova-plugin-filechooser",
        "clobbers": [
          "fileChooser"
        ]
        },
      {
          "id": "cordova-plugin-bluetooth-serial.bluetoothSerial",
          "file": "plugins/cordova-plugin-bluetooth-serial/www/bluetoothSerial.js",
          "pluginId": "cordova-plugin-bluetooth-serial",
        "clobbers": [
          "window.bluetoothSerial"
        ]
        }
    ];
    module.exports.metadata =
    // TOP OF METADATA
    {
      "cordova-plugin-android-permissions": "1.1.5",
      "cordova-plugin-bluetooth-serial": "0.4.7",
      "cordova-plugin-chooser": "1.3.1",
      "cordova-plugin-file-opener2": "4.0.0",
      "cordova-plugin-filechooser": "1.2.0",
      "cordova-plugin-inappbrowser": "6.0.1"
    };
    // BOTTOM OF METADATA
    });
    