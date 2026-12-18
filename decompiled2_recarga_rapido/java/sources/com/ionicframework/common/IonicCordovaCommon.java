package com.ionicframework.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.internal.ServerProtocol;
import com.twilio.voice.EventKeys;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.Iterator;
import java.util.UUID;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class IonicCordovaCommon extends CordovaPlugin {
    private static final String CUSTOM_PREFS_KEY = "ionicDeployCustomPreferences";
    private static final String PREFS_KEY = "ionicDeploySavedPreferences";
    public static final String TAG = "IonicCordovaCommon";
    private AssetManager assetManager;
    private SharedPreferences prefs;
    private String uuid;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public interface FileOp {
        void run(JSONArray jSONArray, CallbackContext callbackContext) throws Exception;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void initialize(CordovaInterface cordovaInterface, CordovaWebView cordovaWebView) {
        super.initialize(cordovaInterface, cordovaWebView);
        this.prefs = this.cordova.getActivity().getApplicationContext().getSharedPreferences("com.ionic.common.preferences", 0);
        this.assetManager = cordovaInterface.getContext().getAssets();
        this.uuid = this.prefs.getString("uuid", UUID.randomUUID().toString());
        this.prefs.edit().putString("uuid", this.uuid).apply();
    }

    private void threadhelper(final FileOp fileOp, final JSONArray jSONArray, final CallbackContext callbackContext) {
        this.cordova.getThreadPool().execute(new Runnable() { // from class: com.ionicframework.common.IonicCordovaCommon.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    fileOp.run(jSONArray, callbackContext);
                } catch (Exception e) {
                    callbackContext.error(e.getMessage());
                }
            }
        });
    }

    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        if (str.equals("getAppInfo")) {
            getAppInfo(callbackContext);
            return true;
        }
        if (str.equals("getPreferences")) {
            getPreferences(callbackContext);
            return true;
        }
        if (str.equals("setPreferences")) {
            setPreferences(callbackContext, jSONArray.getJSONObject(0));
            return true;
        }
        if (str.equals("configure")) {
            configure(callbackContext, jSONArray.getJSONObject(0));
            return true;
        }
        if (str.equals("copyTo")) {
            copyTo(callbackContext, jSONArray.getJSONObject(0));
            return true;
        }
        if (str.equals("remove")) {
            remove(callbackContext, jSONArray.getJSONObject(0));
            return true;
        }
        if (!str.equals("downloadFile")) {
            return false;
        }
        threadhelper(new FileOp() { // from class: com.ionicframework.common.IonicCordovaCommon.2
            @Override // com.ionicframework.common.IonicCordovaCommon.FileOp
            public void run(JSONArray jSONArray2, CallbackContext callbackContext2) throws JSONException {
                IonicCordovaCommon.this.downloadFile(callbackContext2, jSONArray2.getJSONObject(0));
            }
        }, jSONArray, callbackContext);
        return true;
    }

    private File getDirectory(String str) {
        Context context = this.cordova.getContext();
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1038134325:
                if (str.equals("EXTERNAL")) {
                    c = 0;
                    break;
                }
                break;
            case -564829544:
                if (str.equals("DOCUMENTS")) {
                    c = 1;
                    break;
                }
                break;
            case 2090922:
                if (str.equals("DATA")) {
                    c = 2;
                    break;
                }
                break;
            case 63879010:
                if (str.equals("CACHE")) {
                    c = 3;
                    break;
                }
                break;
            case 1013698023:
                if (str.equals("EXTERNAL_STORAGE")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return context.getExternalFilesDir(null);
            case 1:
                return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS);
            case 2:
                return context.getFilesDir();
            case 3:
                return context.getCacheDir();
            case 4:
                return Environment.getExternalStorageDirectory();
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void copyAssets(String str, String str2) throws IOException {
        String[] strArr;
        int i;
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        InputStream inputStream2 = null;
        try {
            strArr = this.assetManager.list(str);
        } catch (IOException e) {
            Log.e("tag", "Failed to get asset file list.", e);
            strArr = null;
        }
        if (strArr != null) {
            int length = strArr.length;
            while (i < length) {
                String str3 = strArr[i];
                try {
                } catch (IOException e2) {
                    e = e2;
                    inputStream = null;
                    fileOutputStream = null;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = null;
                }
                if (this.assetManager.list(str + DomExceptionUtils.SEPARATOR + str3).length > 0) {
                    File file = new File(str2, str3);
                    file.mkdir();
                    copyAssets(str + DomExceptionUtils.SEPARATOR + str3, file.getPath());
                } else {
                    InputStream open = this.assetManager.open(str + DomExceptionUtils.SEPARATOR + str3);
                    try {
                        File file2 = new File(str2);
                        if (!file2.exists()) {
                            file2.mkdirs();
                        }
                        fileOutputStream = new FileOutputStream(new File(str2, str3));
                        try {
                            copyFile(open, fileOutputStream);
                            if (open != null) {
                                try {
                                    open.close();
                                } catch (IOException unused) {
                                }
                            }
                        } catch (IOException e3) {
                            e = e3;
                            IOException iOException = e;
                            inputStream = open;
                            e = iOException;
                            try {
                                Log.e("tag", "Failed to copy asset file: " + str3, e);
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (IOException unused2) {
                                    }
                                }
                                i = fileOutputStream == null ? i + 1 : 0;
                                fileOutputStream.close();
                            } catch (Throwable th2) {
                                th = th2;
                                inputStream2 = inputStream;
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (IOException unused3) {
                                    }
                                }
                                if (fileOutputStream == null) {
                                    try {
                                        fileOutputStream.close();
                                        throw th;
                                    } catch (IOException unused4) {
                                        throw th;
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            inputStream2 = open;
                            if (inputStream2 != null) {
                            }
                            if (fileOutputStream == null) {
                            }
                        }
                    } catch (IOException e4) {
                        e = e4;
                        fileOutputStream = null;
                    } catch (Throwable th4) {
                        th = th4;
                        fileOutputStream = null;
                    }
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused5) {
                    }
                }
            }
        }
    }

    private void copyFile(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, read);
            }
        }
    }

    public void copyTo(CallbackContext callbackContext, JSONObject jSONObject) throws JSONException {
        Log.d(TAG, "copyTo called with " + jSONObject.toString());
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("source");
            String string = jSONObject.getString(TypedValues.AttributesType.S_TARGET);
            if (jSONObject2.getString("directory").equals("APPLICATION")) {
                copyAssets(jSONObject2.getString("path"), string);
            } else {
                File file = new File(getDirectory(jSONObject2.getString("directory")).getPath() + DomExceptionUtils.SEPARATOR + jSONObject2.getString("path"));
                if (!file.exists()) {
                    PluginResult pluginResult = new PluginResult(PluginResult.Status.ERROR, "source file or directory does not exist");
                    pluginResult.setKeepCallback(false);
                    callbackContext.sendPluginResult(pluginResult);
                    return;
                } else if (file.isDirectory()) {
                    FileUtils.copyDirectory(file, new File(string));
                } else {
                    FileUtils.copyFile(file, new File(string));
                }
            }
            PluginResult pluginResult2 = new PluginResult(PluginResult.Status.OK);
            pluginResult2.setKeepCallback(false);
            callbackContext.sendPluginResult(pluginResult2);
        } catch (Exception e) {
            PluginResult pluginResult3 = new PluginResult(PluginResult.Status.ERROR, e.getMessage());
            pluginResult3.setKeepCallback(false);
            callbackContext.sendPluginResult(pluginResult3);
        }
    }

    public void remove(CallbackContext callbackContext, JSONObject jSONObject) throws JSONException {
        Log.d(TAG, "recursiveRemove called with " + jSONObject.toString());
        File file = new File(jSONObject.getString(TypedValues.AttributesType.S_TARGET));
        if (!file.exists()) {
            PluginResult pluginResult = new PluginResult(PluginResult.Status.ERROR, "file or directory does not exist");
            pluginResult.setKeepCallback(false);
            callbackContext.sendPluginResult(pluginResult);
            return;
        }
        try {
            FileUtils.forceDelete(file);
            PluginResult pluginResult2 = new PluginResult(PluginResult.Status.OK);
            pluginResult2.setKeepCallback(false);
            callbackContext.sendPluginResult(pluginResult2);
        } catch (IOException e) {
            PluginResult pluginResult3 = new PluginResult(PluginResult.Status.ERROR, e.getMessage());
            pluginResult3.setKeepCallback(false);
            callbackContext.sendPluginResult(pluginResult3);
        }
    }

    public void downloadFile(CallbackContext callbackContext, JSONObject jSONObject) throws JSONException {
        Log.d(TAG, "downloadFile called with " + jSONObject.toString());
        String string = jSONObject.getString("url");
        String string2 = jSONObject.getString(TypedValues.AttributesType.S_TARGET);
        try {
            DataInputStream dataInputStream = new DataInputStream(new URL(string).openStream());
            byte[] bArr = new byte[1024];
            File file = new File(string2);
            file.getParentFile().mkdirs();
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            while (true) {
                int read = dataInputStream.read(bArr);
                if (read > 0) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    PluginResult pluginResult = new PluginResult(PluginResult.Status.OK);
                    pluginResult.setKeepCallback(false);
                    callbackContext.sendPluginResult(pluginResult);
                    return;
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "downloadFile error", e);
            PluginResult pluginResult2 = new PluginResult(PluginResult.Status.ERROR, e.getMessage());
            pluginResult2.setKeepCallback(false);
            callbackContext.sendPluginResult(pluginResult2);
        }
    }

    public void getAppInfo(CallbackContext callbackContext) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            PackageInfo packageInfo = this.cordova.getActivity().getPackageManager().getPackageInfo(this.cordova.getActivity().getPackageName(), 0);
            String str = packageInfo.versionName;
            String str2 = packageInfo.packageName;
            int i = packageInfo.versionCode;
            String valueOf = String.valueOf(Build.VERSION.RELEASE);
            jSONObject.put(EventKeys.PLATFORM, "android");
            jSONObject.put("platformVersion", valueOf);
            jSONObject.put(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, i);
            jSONObject.put("binaryVersionCode", i);
            jSONObject.put("bundleName", str2);
            jSONObject.put("bundleVersion", str);
            jSONObject.put("binaryVersionName", str);
            jSONObject.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, this.uuid);
            jSONObject.put("dataDirectory", toDirUrl(this.cordova.getActivity().getFilesDir()));
            Log.d(TAG, "Got package info. Version: " + str + ", bundleName: " + str2 + ", versionCode: " + i);
            PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, jSONObject);
            pluginResult.setKeepCallback(false);
            callbackContext.sendPluginResult(pluginResult);
        } catch (Exception e) {
            Log.e(TAG, "Unable to get package info", e);
            callbackContext.error(e.toString());
        }
    }

    private String getStringResourceByName(String str) {
        AppCompatActivity activity = this.cordova.getActivity();
        return activity.getString(activity.getResources().getIdentifier(str, TypedValues.Custom.S_STRING, activity.getPackageName()));
    }

    public JSONObject getCustomConfig() throws JSONException {
        String string = this.cordova.getActivity().getApplicationContext().getSharedPreferences("com.ionic.deploy.preferences", 0).getString(CUSTOM_PREFS_KEY, null);
        if (string != null) {
            return new JSONObject(string);
        }
        return new JSONObject("{}");
    }

    public void configure(CallbackContext callbackContext, JSONObject jSONObject) throws JSONException {
        Log.i(TAG, "Set custom config called with " + jSONObject.toString());
        SharedPreferences.Editor edit = this.cordova.getActivity().getApplicationContext().getSharedPreferences("com.ionic.deploy.preferences", 0).edit();
        JSONObject customConfig = getCustomConfig();
        mergeObjects(customConfig, jSONObject);
        edit.putString(CUSTOM_PREFS_KEY, customConfig.toString());
        edit.commit();
        Log.i(TAG, "config updated");
        PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, customConfig);
        pluginResult.setKeepCallback(false);
        callbackContext.sendPluginResult(pluginResult);
    }

    public void getPreferences(CallbackContext callbackContext) throws JSONException {
        JSONObject nativeConfig = getNativeConfig();
        JSONObject customConfig = getCustomConfig();
        String string = this.cordova.getActivity().getApplicationContext().getSharedPreferences("com.ionic.deploy.preferences", 0).getString(PREFS_KEY, null);
        if (string != null) {
            Log.i(TAG, "Found saved prefs: " + string);
            JSONObject jSONObject = new JSONObject(string);
            mergeObjects(jSONObject, nativeConfig);
            mergeObjects(jSONObject, customConfig);
            PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, jSONObject);
            pluginResult.setKeepCallback(false);
            callbackContext.sendPluginResult(pluginResult);
            return;
        }
        try {
            nativeConfig.put("updates", new JSONObject("{}"));
            PluginResult pluginResult2 = new PluginResult(PluginResult.Status.OK, nativeConfig);
            pluginResult2.setKeepCallback(false);
            callbackContext.sendPluginResult(pluginResult2);
        } catch (Exception e) {
            Log.e(TAG, "Unable to get preferences", e);
            callbackContext.error(e.toString());
        }
    }

    private JSONObject getNativeConfig() throws JSONException {
        int i;
        int i2;
        String str;
        int i3;
        JSONObject jSONObject = new JSONObject();
        try {
            i = Integer.parseInt(getStringResourceByName("ionic_max_versions"));
        } catch (NumberFormatException unused) {
            i = 2;
        }
        try {
            i2 = Integer.parseInt(getStringResourceByName("ionic_min_background_duration"));
        } catch (NumberFormatException unused2) {
            i2 = 30;
        }
        try {
            PackageInfo packageInfo = this.cordova.getActivity().getPackageManager().getPackageInfo(this.cordova.getActivity().getPackageName(), 0);
            str = packageInfo.versionName;
            i3 = packageInfo.versionCode;
        } catch (Exception e) {
            Log.e(TAG, "Unable to get package info", e);
            str = "unknown";
            i3 = 0;
        }
        String stringResourceByName = getStringResourceByName("ionic_app_id");
        jSONObject.put("appId", stringResourceByName);
        jSONObject.put("disabled", this.preferences.getBoolean("DisableDeploy", false));
        jSONObject.put("channel", getStringResourceByName("ionic_channel_name"));
        jSONObject.put("host", getStringResourceByName("ionic_update_api"));
        jSONObject.put("updateMethod", getStringResourceByName("ionic_update_method"));
        jSONObject.put("maxVersions", i);
        jSONObject.put("minBackgroundDuration", i2);
        jSONObject.put("binaryVersion", str);
        jSONObject.put("binaryVersionName", str);
        jSONObject.put("binaryVersionCode", i3);
        Log.d(TAG, "Got Native Prefs for AppID: " + stringResourceByName);
        return jSONObject;
    }

    private void mergeObjects(JSONObject jSONObject, JSONObject jSONObject2) {
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            try {
                jSONObject.putOpt(next, jSONObject2.opt(next));
            } catch (JSONException unused) {
                Log.d(TAG, "key didn't exist when merging object");
            }
        }
    }

    public void setPreferences(CallbackContext callbackContext, JSONObject jSONObject) {
        Log.i(TAG, "Set preferences called with prefs" + jSONObject.toString());
        SharedPreferences.Editor edit = this.cordova.getActivity().getApplicationContext().getSharedPreferences("com.ionic.deploy.preferences", 0).edit();
        edit.putString(PREFS_KEY, jSONObject.toString());
        edit.commit();
        Log.i(TAG, "preferences updated");
        PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, jSONObject);
        pluginResult.setKeepCallback(false);
        callbackContext.sendPluginResult(pluginResult);
    }

    private static String toDirUrl(File file) {
        return Uri.fromFile(file).toString() + IOUtils.DIR_SEPARATOR_UNIX;
    }
}
