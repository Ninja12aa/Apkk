package io.invertase.firebase.common;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.core.os.EnvironmentCompat;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import javax.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class SharedUtils {
    private static final String EXPO_CORE_PACKAGE = "expo.core";
    private static final String EXPO_REGISTRY_CLASS = "ModuleRegistry";
    private static final String FLUTTER_CORE_PACKAGE = "io.flutter.plugin.common";
    private static final String FLUTTER_REGISTRY_CLASS = "PluginRegistry";
    private static final String REACT_NATIVE_CORE_PACKAGE = "com.facebook.react.bridge";
    private static final String REACT_NATIVE_REGISTRY_CLASS = "NativeModuleRegistry";
    private static final String RN_DEVSUPPORT_CLASS = "DevSupportManagerImpl";
    private static final String RN_DEVSUPPORT_PACKAGE = "com.facebook.react.devsupport";
    private static final String TAG = "Utils";

    public static int[] rectToIntArray(@Nullable Rect rect) {
        return (rect == null || rect.isEmpty()) ? new int[0] : new int[]{rect.left, rect.top, rect.right, rect.bottom};
    }

    public static int[] pointToIntArray(@Nullable Point point) {
        return point == null ? new int[0] : new int[]{point.x, point.y};
    }

    public static List<int[]> pointsToIntsList(@Nullable Point[] points) {
        if (points == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(points.length);
        for (Point point : points) {
            arrayList.add(pointToIntArray(point));
        }
        return arrayList;
    }

    public static Uri getUri(String uri) {
        Uri parse = Uri.parse(uri);
        return (parse.getScheme() == null || parse.getScheme().isEmpty()) ? Uri.fromFile(new File(uri)) : parse;
    }

    public static WritableMap getExceptionMap(Exception exception) {
        WritableMap createMap = Arguments.createMap();
        String message = exception.getMessage();
        createMap.putString("code", EnvironmentCompat.MEDIA_UNKNOWN);
        createMap.putString("nativeErrorCode", EnvironmentCompat.MEDIA_UNKNOWN);
        createMap.putString("message", message);
        createMap.putString("nativeErrorMessage", message);
        return createMap;
    }

    public static String timestampToUTC(long timestamp) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.ROOT);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat.format(Long.valueOf(timestamp * 1000));
    }

    public static void sendEvent(final ReactContext context, final String eventName, Object body) {
        if (context != null) {
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) context.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(eventName, body);
        } else {
            Log.d(TAG, "Missing context - cannot send event!");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isAppInForeground(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        String shortClassName;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return false;
        }
        ReactNativeFirebaseJSON sharedInstance = ReactNativeFirebaseJSON.getSharedInstance();
        if (sharedInstance.contains("android_background_activity_names")) {
            ArrayList<String> arrayValue = sharedInstance.getArrayValue("android_background_activity_names");
            if (arrayValue.size() != 0) {
                if (Build.VERSION.SDK_INT >= 21) {
                    List<ActivityManager.AppTask> appTasks = activityManager.getAppTasks();
                    if (appTasks.size() > 0) {
                        ActivityManager.RecentTaskInfo taskInfo = appTasks.get(0).getTaskInfo();
                        if (Build.VERSION.SDK_INT >= 23) {
                            shortClassName = taskInfo.baseActivity.getShortClassName();
                        } else if (taskInfo.origActivity != null) {
                            shortClassName = taskInfo.origActivity.getShortClassName();
                        } else {
                            shortClassName = taskInfo.baseIntent.getComponent().getShortClassName();
                        }
                        if (!"".equals(shortClassName) && arrayValue.contains(shortClassName)) {
                            return false;
                        }
                    }
                    shortClassName = "";
                    if (!"".equals(shortClassName)) {
                        return false;
                    }
                } else {
                    List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
                    if (runningTasks.size() > 0) {
                        shortClassName = runningTasks.get(0).topActivity.getShortClassName();
                        if (!"".equals(shortClassName)) {
                        }
                    }
                    shortClassName = "";
                    if (!"".equals(shortClassName)) {
                    }
                }
            }
        }
        String packageName = context.getPackageName();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.equals(packageName)) {
                try {
                    return ((ReactContext) context).getLifecycleState() == LifecycleState.RESUMED;
                } catch (ClassCastException unused) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int getResId(Context ctx, String resName) {
        int identifier = ctx.getResources().getIdentifier(resName, "string", ctx.getPackageName());
        if (identifier == 0) {
            Log.e(TAG, "resource " + resName + " could not be found");
        }
        return identifier;
    }

    public static Boolean reactNativeHasDevSupport() {
        return hasPackageClass(RN_DEVSUPPORT_PACKAGE, RN_DEVSUPPORT_CLASS);
    }

    public static Boolean isExpo() {
        return hasPackageClass(EXPO_CORE_PACKAGE, EXPO_REGISTRY_CLASS);
    }

    public static Boolean isFlutter() {
        return hasPackageClass(FLUTTER_CORE_PACKAGE, FLUTTER_REGISTRY_CLASS);
    }

    public static Boolean isReactNative() {
        return Boolean.valueOf(!isExpo().booleanValue() && hasPackageClass(REACT_NATIVE_CORE_PACKAGE, REACT_NATIVE_REGISTRY_CLASS).booleanValue());
    }

    public static Boolean hasPackageClass(String packageName, String className) {
        try {
            Class.forName(packageName + "." + className);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static WritableMap jsonObjectToWritableMap(JSONObject jsonObject) throws JSONException {
        Iterator<String> keys = jsonObject.keys();
        WritableMap createMap = Arguments.createMap();
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = jsonObject.get(next);
            if ((obj instanceof Float) || (obj instanceof Double)) {
                createMap.putDouble(next, jsonObject.getDouble(next));
            } else if (obj instanceof Number) {
                createMap.putInt(next, jsonObject.getInt(next));
            } else if (obj instanceof String) {
                createMap.putString(next, jsonObject.getString(next));
            } else if (obj instanceof JSONObject) {
                createMap.putMap(next, jsonObjectToWritableMap(jsonObject.getJSONObject(next)));
            } else if (obj instanceof JSONArray) {
                createMap.putArray(next, jsonArrayToWritableArray(jsonObject.getJSONArray(next)));
            } else if (obj == JSONObject.NULL) {
                createMap.putNull(next);
            }
        }
        return createMap;
    }

    public static WritableArray jsonArrayToWritableArray(JSONArray jsonArray) throws JSONException {
        WritableArray createArray = Arguments.createArray();
        for (int i = 0; i < jsonArray.length(); i++) {
            Object obj = jsonArray.get(i);
            if ((obj instanceof Float) || (obj instanceof Double)) {
                createArray.pushDouble(jsonArray.getDouble(i));
            } else if (obj instanceof Number) {
                createArray.pushInt(jsonArray.getInt(i));
            } else if (obj instanceof String) {
                createArray.pushString(jsonArray.getString(i));
            } else if (obj instanceof JSONObject) {
                createArray.pushMap(jsonObjectToWritableMap(jsonArray.getJSONObject(i)));
            } else if (obj instanceof JSONArray) {
                createArray.pushArray(jsonArrayToWritableArray(jsonArray.getJSONArray(i)));
            } else if (obj == JSONObject.NULL) {
                createArray.pushNull();
            }
        }
        return createArray;
    }

    public static WritableMap mapToWritableMap(Map<String, Object> value) {
        WritableMap createMap = Arguments.createMap();
        for (Map.Entry<String, Object> entry : value.entrySet()) {
            mapPutValue(entry.getKey(), entry.getValue(), createMap);
        }
        return createMap;
    }

    private static WritableArray listToWritableArray(List<Object> objects) {
        WritableArray createArray = Arguments.createArray();
        Iterator<Object> it = objects.iterator();
        while (it.hasNext()) {
            arrayPushValue(it.next(), createArray);
        }
        return createArray;
    }

    public static void arrayPushValue(@Nullable Object value, WritableArray array) {
        if (value == null || value == JSONObject.NULL) {
            array.pushNull();
            return;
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
            case 146015330:
                if (name.equals("org.json.JSONArray$1")) {
                    c = 2;
                    break;
                }
                break;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    c = 3;
                    break;
                }
                break;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    c = 4;
                    break;
                }
                break;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    c = 5;
                    break;
                }
                break;
            case 1195259493:
                if (name.equals("java.lang.String")) {
                    c = 6;
                    break;
                }
                break;
            case 1614941136:
                if (name.equals("org.json.JSONObject$1")) {
                    c = 7;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                array.pushInt(((Integer) value).intValue());
                return;
            case 1:
                array.pushDouble(((Float) value).floatValue());
                return;
            case 2:
                try {
                    array.pushArray(jsonArrayToWritableArray((JSONArray) value));
                    return;
                } catch (JSONException unused) {
                    array.pushNull();
                    return;
                }
            case 3:
                array.pushBoolean(((Boolean) value).booleanValue());
                return;
            case 4:
                array.pushDouble(((Long) value).longValue());
                return;
            case 5:
                array.pushDouble(((Double) value).doubleValue());
                return;
            case 6:
                array.pushString((String) value);
                return;
            case 7:
                try {
                    array.pushMap(jsonObjectToWritableMap((JSONObject) value));
                    return;
                } catch (JSONException unused2) {
                    array.pushNull();
                    return;
                }
            default:
                if (List.class.isAssignableFrom(value.getClass())) {
                    array.pushArray(listToWritableArray((List) value));
                    return;
                }
                if (Map.class.isAssignableFrom(value.getClass())) {
                    array.pushMap(mapToWritableMap((Map) value));
                    return;
                }
                Log.d(TAG, "utils:arrayPushValue:unknownType:" + name);
                array.pushNull();
                return;
        }
    }

    public static void mapPutValue(String key, @Nullable Object value, WritableMap map) {
        if (value == null || value == JSONObject.NULL) {
            map.putNull(key);
            return;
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
            case 146015330:
                if (name.equals("org.json.JSONArray$1")) {
                    c = 2;
                    break;
                }
                break;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    c = 3;
                    break;
                }
                break;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    c = 4;
                    break;
                }
                break;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    c = 5;
                    break;
                }
                break;
            case 1195259493:
                if (name.equals("java.lang.String")) {
                    c = 6;
                    break;
                }
                break;
            case 1614941136:
                if (name.equals("org.json.JSONObject$1")) {
                    c = 7;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                map.putInt(key, ((Integer) value).intValue());
                return;
            case 1:
                map.putDouble(key, ((Float) value).floatValue());
                return;
            case 2:
                try {
                    map.putArray(key, jsonArrayToWritableArray((JSONArray) value));
                    return;
                } catch (JSONException unused) {
                    map.putNull(key);
                    return;
                }
            case 3:
                map.putBoolean(key, ((Boolean) value).booleanValue());
                return;
            case 4:
                map.putDouble(key, ((Long) value).longValue());
                return;
            case 5:
                map.putDouble(key, ((Double) value).doubleValue());
                return;
            case 6:
                map.putString(key, (String) value);
                return;
            case 7:
                try {
                    map.putMap(key, jsonObjectToWritableMap((JSONObject) value));
                    return;
                } catch (JSONException unused2) {
                    map.putNull(key);
                    return;
                }
            default:
                if (List.class.isAssignableFrom(value.getClass())) {
                    map.putArray(key, listToWritableArray((List) value));
                    return;
                }
                if (Map.class.isAssignableFrom(value.getClass())) {
                    map.putMap(key, mapToWritableMap((Map) value));
                    return;
                }
                Log.d(TAG, "utils:mapPutValue:unknownType:" + name);
                map.putNull(key);
                return;
        }
    }

    public static WritableMap readableMapToWritableMap(ReadableMap map) {
        WritableMap createMap = Arguments.createMap();
        createMap.merge(map);
        return createMap;
    }
}
