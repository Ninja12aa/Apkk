package na;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.hardware.Sensor;
import android.os.Build;
import android.util.Base64;
import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.UrlEncodedParser;
import com.google.common.net.HttpHeaders;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class g {
    static Object a(Object obj, Class cls) {
        if (obj == null || !cls.isAssignableFrom(obj.getClass())) {
            return null;
        }
        return cls.cast(obj);
    }

    public static String b(Context context) {
        return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
    }

    static String c(String str) {
        return new String(Base64.decode(str, 2), "UTF-8");
    }

    static String d(boolean z10) {
        return z10 ? UUID.randomUUID().toString() : UUID.randomUUID().toString().replaceAll("-", "");
    }

    public static String e(Boolean[] boolArr) {
        StringBuilder sb2;
        String str;
        if (boolArr == null) {
            return null;
        }
        String str2 = "";
        for (Boolean bool : boolArr) {
            if (bool.booleanValue()) {
                sb2 = new StringBuilder();
                sb2.append(str2);
                str = WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED;
            } else if (!bool.booleanValue()) {
                sb2 = new StringBuilder();
                sb2.append(str2);
                str = WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED;
            }
            sb2.append(str);
            str2 = sb2.toString();
        }
        return str2;
    }

    static List f(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                arrayList.add(String.valueOf(jSONArray.get(i10)));
            }
        }
        return arrayList;
    }

    private static Map g(Map map, Context context) {
        String str = Build.VERSION.RELEASE;
        String str2 = Build.MODEL;
        String packageName = context.getPackageName();
        String b10 = b(context);
        if (!l("5.0.0.release")) {
            map.put("comp_version", "5.0.0.release");
        }
        if (!l(str)) {
            map.put("os_version", str);
        }
        if (!l("Android")) {
            map.put("os_type", "Android");
        }
        if (!l(str2)) {
            map.put("device_model", str2);
        }
        if (!l(packageName)) {
            map.put("app_id", packageName);
        }
        if (!l(b10)) {
            map.put("app_version", b10);
        }
        return map;
    }

    public static JSONObject h(Sensor sensor) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("n", sensor.getName());
        jSONObject.put("v", sensor.getVendor());
        jSONObject.put("pwr", String.format("%.8f", Float.valueOf(sensor.getPower())));
        jSONObject.put("ver", String.valueOf(sensor.getVersion()));
        jSONObject.put("re", String.format("%.8f", Float.valueOf(sensor.getResolution())));
        jSONObject.put("mr", String.format("%.8f", Float.valueOf(sensor.getMaximumRange())));
        jSONObject.put("mec", String.valueOf(sensor.getFifoMaxEventCount()));
        return jSONObject;
    }

    static JSONObject i(JSONObject jSONObject, JSONObject jSONObject2) {
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!jSONObject.has(next)) {
                try {
                    jSONObject.put(next, jSONObject2.opt(next));
                } catch (JSONException e10) {
                    pa.a.b(g.class, 3, e10);
                }
            }
        }
        return jSONObject;
    }

    public static void j(Class cls, Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e10) {
                pa.a.b(cls.getClass(), 3, e10);
            }
        }
    }

    static boolean k(PackageManager packageManager, Intent intent) {
        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        return queryIntentActivities != null && queryIntentActivities.size() > 0;
    }

    static boolean l(Object obj) {
        if (obj == null) {
            return true;
        }
        return obj instanceof String ? ((String) obj).isEmpty() : obj instanceof Long ? ((Long) obj).longValue() == 0 : !(obj instanceof Integer) || ((Integer) obj).intValue() == 0;
    }

    static boolean m(List list, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    static String n(String str) {
        return str.replaceAll(".debug", "").replaceAll(".release", "");
    }

    static List o(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                arrayList.add((Integer) jSONArray.get(i10));
            }
        }
        return arrayList;
    }

    public static Map p(Context context) {
        if (context == null) {
            return null;
        }
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(HttpHeaders.CONTENT_TYPE, "application/json");
            g(hashMap, context);
            return hashMap;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    static JSONArray q(Object obj) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(obj);
        return jSONArray;
    }

    public static Map r(Context context) {
        if (context == null) {
            return null;
        }
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("X-PAYPAL-RESPONSE-DATA-FORMAT", "NV");
            hashMap.put("X-PAYPAL-REQUEST-DATA-FORMAT", "NV");
            hashMap.put("X-PAYPAL-SERVICE-VERSION", "1.0.0");
            hashMap.put(HttpHeaders.CONTENT_TYPE, UrlEncodedParser.CONTENT_TYPE);
            g(hashMap, context);
            return hashMap;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
