package com.reactnativecommunity.rnpermissions;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.module.annotations.ReactModule;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.Nullable;

@ReactModule(name = RNPermissionsModule.MODULE_NAME)
/* loaded from: classes2.dex */
public class RNPermissionsModule extends ReactContextBaseJavaModule {
    private static final String ERROR_INVALID_ACTIVITY = "E_INVALID_ACTIVITY";
    public static final String MODULE_NAME = "RNPermissions";
    private static final String[][] PERMISSIONS = {new String[]{"ACCEPT_HANDOVER", "android.permission.ACCEPT_HANDOVER"}, new String[]{"ACCESS_BACKGROUND_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION"}, new String[]{"ACCESS_COARSE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, new String[]{"ACCESS_FINE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"ACTIVITY_RECOGNITION", "android.permission.ACTIVITY_RECOGNITION"}, new String[]{"ADD_VOICEMAIL", "com.android.voicemail.permission.ADD_VOICEMAIL"}, new String[]{"ANSWER_PHONE_CALLS", "android.permission.ANSWER_PHONE_CALLS"}, new String[]{"BODY_SENSORS", "android.permission.BODY_SENSORS"}, new String[]{"CALL_PHONE", "android.permission.CALL_PHONE"}, new String[]{"CAMERA", "android.permission.CAMERA"}, new String[]{"GET_ACCOUNTS", "android.permission.GET_ACCOUNTS"}, new String[]{"PROCESS_OUTGOING_CALLS", "android.permission.PROCESS_OUTGOING_CALLS"}, new String[]{"READ_CALENDAR", "android.permission.READ_CALENDAR"}, new String[]{"READ_CALL_LOG", "android.permission.READ_CALL_LOG"}, new String[]{"READ_CONTACTS", "android.permission.READ_CONTACTS"}, new String[]{"READ_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, new String[]{"READ_PHONE_NUMBERS", "android.permission.READ_PHONE_NUMBERS"}, new String[]{"READ_PHONE_STATE", "android.permission.READ_PHONE_STATE"}, new String[]{"READ_SMS", "android.permission.READ_SMS"}, new String[]{"RECEIVE_MMS", "android.permission.RECEIVE_MMS"}, new String[]{"RECEIVE_SMS", "android.permission.RECEIVE_SMS"}, new String[]{"RECEIVE_WAP_PUSH", "android.permission.RECEIVE_WAP_PUSH"}, new String[]{"RECORD_AUDIO", "android.permission.RECORD_AUDIO"}, new String[]{"SEND_SMS", "android.permission.SEND_SMS"}, new String[]{"USE_SIP", "android.permission.USE_SIP"}, new String[]{"WRITE_CALENDAR", "android.permission.WRITE_CALENDAR"}, new String[]{"WRITE_CALL_LOG", "android.permission.WRITE_CALL_LOG"}, new String[]{"WRITE_CONTACTS", "android.permission.WRITE_CONTACTS"}, new String[]{"WRITE_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}};
    private static final String SETTING_NAME = "@RNPermissions:NonRequestables";
    private final SharedPreferences sharedPrefs;

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return MODULE_NAME;
    }

    public RNPermissionsModule(ReactApplicationContext reactContext) {
        super(reactContext);
        this.sharedPrefs = reactContext.getSharedPreferences(SETTING_NAME, 0);
    }

    private boolean fieldExists(final String fieldName) {
        try {
            Manifest.permission.class.getField(fieldName);
            return true;
        } catch (NoSuchFieldException unused) {
            return false;
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    @Nullable
    public Map<String, Object> getConstants() {
        HashMap hashMap = new HashMap();
        WritableArray createArray = Arguments.createArray();
        for (String[] strArr : PERMISSIONS) {
            if (fieldExists(strArr[0])) {
                createArray.pushString(strArr[1]);
            }
        }
        hashMap.put("available", createArray);
        return hashMap;
    }

    @ReactMethod
    public void isNonRequestable(final String permission, final Promise promise) {
        promise.resolve(Boolean.valueOf(this.sharedPrefs.getBoolean(permission, false)));
    }

    @ReactMethod
    public void getNonRequestables(final Promise promise) {
        WritableArray createArray = Arguments.createArray();
        Iterator<Map.Entry<String, ?>> it = this.sharedPrefs.getAll().entrySet().iterator();
        while (it.hasNext()) {
            createArray.pushString(it.next().getKey());
        }
        promise.resolve(createArray);
    }

    @ReactMethod
    public void setNonRequestable(final String permission, final Promise promise) {
        promise.resolve(Boolean.valueOf(this.sharedPrefs.edit().putBoolean(permission, true).commit()));
    }

    @ReactMethod
    public void setNonRequestables(final ReadableArray permissions, final Promise promise) {
        SharedPreferences.Editor edit = this.sharedPrefs.edit();
        for (int i = 0; i < permissions.size(); i++) {
            edit.putBoolean(permissions.getString(i), true);
        }
        promise.resolve(Boolean.valueOf(edit.commit()));
    }

    @ReactMethod
    public void checkNotifications(final Promise promise) {
        boolean areNotificationsEnabled = NotificationManagerCompat.from(getReactApplicationContext()).areNotificationsEnabled();
        WritableMap createMap = Arguments.createMap();
        WritableMap createMap2 = Arguments.createMap();
        if (areNotificationsEnabled) {
            createMap.putString(NotificationCompat.CATEGORY_STATUS, "granted");
        } else {
            createMap.putString(NotificationCompat.CATEGORY_STATUS, "blocked");
        }
        createMap.putMap("settings", createMap2);
        promise.resolve(createMap);
    }

    @ReactMethod
    public void openSettings(final Promise promise) {
        try {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            Intent intent = new Intent();
            String packageName = reactApplicationContext.getPackageName();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.addFlags(268435456);
            intent.setData(Uri.fromParts("package", packageName, null));
            reactApplicationContext.startActivity(intent);
            promise.resolve(true);
        } catch (Exception e) {
            promise.reject(ERROR_INVALID_ACTIVITY, e);
        }
    }
}
