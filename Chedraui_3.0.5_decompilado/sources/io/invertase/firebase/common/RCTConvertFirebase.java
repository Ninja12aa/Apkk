package io.invertase.firebase.common;

import android.content.Context;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* loaded from: classes2.dex */
public class RCTConvertFirebase {
    private static String TAG = "RCTConvertFirebase";

    public static Map<String, Object> firebaseAppToMap(FirebaseApp firebaseApp) {
        String name = firebaseApp.getName();
        FirebaseOptions options = firebaseApp.getOptions();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        hashMap3.put(AppMeasurementSdk.ConditionalUserProperty.NAME, name);
        hashMap3.put("automaticDataCollectionEnabled", Boolean.valueOf(firebaseApp.isDataCollectionDefaultEnabled()));
        hashMap2.put("apiKey", options.getApiKey());
        hashMap2.put("appId", options.getApplicationId());
        hashMap2.put("projectId", options.getProjectId());
        hashMap2.put("databaseURL", options.getDatabaseUrl());
        hashMap2.put("gaTrackingId", options.getGaTrackingId());
        hashMap2.put("messagingSenderId", options.getGcmSenderId());
        hashMap2.put("storageBucket", options.getStorageBucket());
        hashMap.put("options", hashMap2);
        hashMap.put("appConfig", hashMap3);
        return hashMap;
    }

    public static WritableMap firebaseAppToWritableMap(FirebaseApp firebaseApp) {
        return Arguments.makeNativeMap(firebaseAppToMap(firebaseApp));
    }

    public static FirebaseApp readableMapToFirebaseApp(ReadableMap options, ReadableMap appConfig, Context context) {
        FirebaseApp initializeApp;
        FirebaseOptions.Builder builder = new FirebaseOptions.Builder();
        String string = appConfig.getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
        builder.setApiKey(options.getString("apiKey"));
        builder.setApplicationId(options.getString("appId"));
        builder.setProjectId(options.getString("projectId"));
        builder.setDatabaseUrl(options.getString("databaseURL"));
        if (options.hasKey("gaTrackingId")) {
            builder.setGaTrackingId(options.getString("gaTrackingId"));
        }
        builder.setStorageBucket(options.getString("storageBucket"));
        builder.setGcmSenderId(options.getString("messagingSenderId"));
        if (string.equals(FirebaseApp.DEFAULT_APP_NAME)) {
            initializeApp = FirebaseApp.initializeApp(context, builder.build());
        } else {
            initializeApp = FirebaseApp.initializeApp(context, builder.build(), string);
        }
        if (appConfig.hasKey("automaticDataCollectionEnabled")) {
            initializeApp.setDataCollectionDefaultEnabled(appConfig.getBoolean("automaticDataCollectionEnabled"));
        }
        if (appConfig.hasKey("automaticResourceManagement")) {
            initializeApp.setAutomaticResourceManagementEnabled(appConfig.getBoolean("automaticResourceManagement"));
        }
        return initializeApp;
    }

    public static WritableMap mapPutValue(String key, @Nullable Object value, WritableMap map) {
        if (value == null) {
            map.putNull(key);
            return map;
        }
        String name = value.getClass().getName();
        name.hashCode();
        char c = 65535;
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    c = 0;
                    break;
                }
                break;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    c = 1;
                    break;
                }
                break;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    c = 2;
                    break;
                }
                break;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    c = 3;
                    break;
                }
                break;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    c = 4;
                    break;
                }
                break;
            case 1195259493:
                if (name.equals("java.lang.String")) {
                    c = 5;
                    break;
                }
                break;
            case 1614941136:
                if (name.equals("org.json.JSONObject$1")) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                map.putInt(key, ((Integer) value).intValue());
                return map;
            case 1:
                map.putDouble(key, ((Float) value).floatValue());
                return map;
            case 2:
                map.putBoolean(key, ((Boolean) value).booleanValue());
                return map;
            case 3:
                map.putDouble(key, ((Long) value).longValue());
                return map;
            case 4:
                map.putDouble(key, ((Double) value).doubleValue());
                return map;
            case 5:
                map.putString(key, (String) value);
                return map;
            case 6:
                map.putString(key, value.toString());
                return map;
            default:
                if (List.class.isAssignableFrom(value.getClass())) {
                    map.putArray(key, Arguments.makeNativeArray((List) value));
                } else if (Map.class.isAssignableFrom(value.getClass())) {
                    WritableMap createMap = Arguments.createMap();
                    for (Map.Entry entry : ((Map) value).entrySet()) {
                        mapPutValue((String) entry.getKey(), entry.getValue(), createMap);
                    }
                    map.putMap(key, createMap);
                } else {
                    Log.d(TAG, "utils:mapPutValue:unknownType:" + name);
                    map.putNull(key);
                }
                return map;
        }
    }

    public static WritableMap readableMapToWritableMap(ReadableMap map) {
        WritableMap createMap = Arguments.createMap();
        createMap.merge(map);
        return createMap;
    }

    public static Map<String, Object> toHashMap(ReadableMap readableMap) {
        return readableMap.toHashMap();
    }

    public static List<Object> toArrayList(ReadableArray readableArray) {
        return readableArray.toArrayList();
    }
}
