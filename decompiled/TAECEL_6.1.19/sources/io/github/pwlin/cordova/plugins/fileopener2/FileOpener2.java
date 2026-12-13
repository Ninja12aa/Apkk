package io.github.pwlin.cordova.plugins.fileopener2;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.webkit.MimeTypeMap;
import com.facebook.share.internal.ShareConstants;
import java.io.File;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class FileOpener2 extends CordovaPlugin {
    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        if (str.equals("open")) {
            String string = jSONArray.getString(0);
            String string2 = jSONArray.getString(1);
            boolean z = true;
            if (jSONArray.length() > 2) {
                z = Boolean.valueOf(jSONArray.getBoolean(2));
            }
            _open(string, string2, z, callbackContext);
        } else if (str.equals("uninstall")) {
            _uninstall(jSONArray.getString(0), callbackContext);
        } else if (str.equals("appIsInstalled")) {
            JSONObject jSONObject = new JSONObject();
            if (_appIsInstalled(jSONArray.getString(0))) {
                jSONObject.put("status", PluginResult.Status.OK.ordinal());
                jSONObject.put(ShareConstants.WEB_DIALOG_PARAM_MESSAGE, "Installed");
            } else {
                jSONObject.put("status", PluginResult.Status.NO_RESULT.ordinal());
                jSONObject.put(ShareConstants.WEB_DIALOG_PARAM_MESSAGE, "Not installed");
            }
            callbackContext.success(jSONObject);
        } else {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("status", PluginResult.Status.INVALID_ACTION.ordinal());
            jSONObject2.put(ShareConstants.WEB_DIALOG_PARAM_MESSAGE, "Invalid action");
            callbackContext.error(jSONObject2);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x002f, code lost:
    
        if (r9.trim().equals("") != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void _open(String str, String str2, Boolean bool, CallbackContext callbackContext) throws JSONException {
        Intent intent;
        Uri uriForFile;
        try {
            str = this.webView.getResourceApi().remapUri(Uri.parse(str)).getPath();
        } catch (Exception unused) {
        }
        File file = new File(str);
        if (file.exists()) {
            if (str2 != null) {
                try {
                } catch (ActivityNotFoundException e) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", PluginResult.Status.ERROR.ordinal());
                    jSONObject.put(ShareConstants.WEB_DIALOG_PARAM_MESSAGE, "Activity not found: " + e.getMessage());
                    callbackContext.error(jSONObject);
                    return;
                }
            }
            str2 = _getMimeType(str);
            if (str2.equals("application/vnd.android.package-archive")) {
                intent = new Intent("android.intent.action.INSTALL_PACKAGE");
                if (Build.VERSION.SDK_INT < 24) {
                    uriForFile = Uri.fromFile(file);
                } else {
                    uriForFile = FileProvider.getUriForFile(this.cordova.getActivity().getApplicationContext(), this.cordova.getActivity().getPackageName() + ".fileOpener2.provider", file);
                }
                intent.setDataAndType(uriForFile, str2);
                intent.setFlags(268435457);
            } else {
                intent = new Intent("android.intent.action.VIEW");
                intent.setDataAndType(FileProvider.getUriForFile(this.cordova.getActivity().getApplicationContext(), this.cordova.getActivity().getPackageName() + ".fileOpener2.provider", file), str2);
                intent.setFlags(3);
            }
            if (bool.booleanValue()) {
                this.cordova.getActivity().startActivity(intent);
            } else {
                this.cordova.getActivity().startActivity(Intent.createChooser(intent, "Open File in..."));
            }
            callbackContext.success();
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("status", PluginResult.Status.ERROR.ordinal());
        jSONObject2.put(ShareConstants.WEB_DIALOG_PARAM_MESSAGE, "File not found");
        callbackContext.error(jSONObject2);
    }

    private String _getMimeType(String str) {
        String mimeTypeFromExtension;
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf <= 0 || (mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str.substring(lastIndexOf + 1))) == null) ? "*/*" : mimeTypeFromExtension;
    }

    private void _uninstall(String str, CallbackContext callbackContext) throws JSONException {
        if (_appIsInstalled(str)) {
            Intent intent = new Intent("android.intent.action.UNINSTALL_PACKAGE");
            intent.setData(Uri.parse("package:" + str));
            this.cordova.getActivity().startActivity(intent);
            callbackContext.success();
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", PluginResult.Status.ERROR.ordinal());
        jSONObject.put(ShareConstants.WEB_DIALOG_PARAM_MESSAGE, "This package is not installed");
        callbackContext.error(jSONObject);
    }

    private boolean _appIsInstalled(String str) {
        try {
            this.cordova.getActivity().getPackageManager().getPackageInfo(str, 1);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }
}
