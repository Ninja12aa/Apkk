package Y2;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.SystemClock;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugins.firebase.analytics.Constants;
import java.math.BigInteger;
import l4.C1560b;
import l4.C1561c;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class N {

    /* renamed from: a, reason: collision with root package name */
    public static JSONObject f4547a;

    /* renamed from: b, reason: collision with root package name */
    public static JSONObject f4548b;

    /* renamed from: c, reason: collision with root package name */
    public static JSONObject f4549c;

    public static JSONObject a(JSONObject jSONObject) {
        NetworkInfo activeNetworkInfo;
        JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
        jSONObject2.put(ViewHierarchyConstants.ID_KEY, o4.d.d(C1561c.c()));
        if (o4.b.f11435d == null) {
            o4.b.b();
        }
        jSONObject2.put("user_agent", o4.b.f11435d);
        jSONObject2.put("ip", o4.b.a());
        String str = "?";
        try {
            activeNetworkInfo = ((ConnectivityManager) C1561c.c().getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception unused) {
        }
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            if (activeNetworkInfo.getType() != 1) {
                if (activeNetworkInfo.getType() == 0) {
                    switch (activeNetworkInfo.getSubtype()) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                        case 16:
                            str = "2G";
                            break;
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                        case 17:
                            str = "3G";
                            break;
                        case 13:
                        case IWLAN_VALUE:
                        case LTE_CA_VALUE:
                            str = "4G";
                            break;
                        case 20:
                            str = "5G";
                            break;
                    }
                }
            } else {
                str = "WIFI";
            }
            jSONObject2.put("network", str);
            jSONObject2.put("session", C1561c.f10735o);
            jSONObject2.put("locale", C1561c.c().getResources().getConfiguration().getLocales().get(0).toLanguageTag());
            jSONObject2.put("ts", System.currentTimeMillis() - SystemClock.elapsedRealtime());
            return jSONObject2;
        }
        str = "-";
        jSONObject2.put("network", str);
        jSONObject2.put("session", C1561c.f10735o);
        jSONObject2.put("locale", C1561c.c().getResources().getConfiguration().getLocales().get(0).toLanguageTag());
        jSONObject2.put("ts", System.currentTimeMillis() - SystemClock.elapsedRealtime());
        return jSONObject2;
    }

    public static void b(JSONObject jSONObject, m4.c cVar) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("device");
            if (cVar == null || jSONObject2 == null) {
                PackageManager packageManager = o4.b.f11432a;
                jSONObject2.put("version", Build.VERSION.SDK_INT + FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                jSONObject2.remove("os_version");
                return;
            }
            PackageManager packageManager2 = o4.b.f11432a;
            jSONObject2.put("os_version", Build.VERSION.SDK_INT + FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
            jSONObject2.remove("version");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static JSONObject c() {
        o4.d.a("Y2.N");
        JSONObject jSONObject = f4547a;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            C1560b c1560b = C1561c.f10733m;
            if (c1560b == null) {
                jSONObject2.put("app_id", C1561c.b());
            } else {
                jSONObject2.put("tiktok_app_id", c1560b == null ? new BigInteger(AppEventsConstants.EVENT_PARAM_VALUE_NO) : c1560b.f10716e);
            }
            if (C1561c.j.get()) {
                C1560b c1560b2 = C1561c.f10733m;
                jSONObject2.put("test_event_code", c1560b2 == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : c1560b2.f10714c);
            }
            jSONObject2.put("event_source", "APP_EVENTS_SDK");
            f4547a = jSONObject2;
            return jSONObject2;
        } catch (Exception e6) {
            m4.l.a(2, "Y2.N", e6);
            JSONObject jSONObject3 = new JSONObject();
            f4547a = jSONObject3;
            return jSONObject3;
        }
    }

    public static JSONObject d(m4.c cVar) {
        JSONObject jSONObject = new JSONObject(f(cVar).toString());
        m4.u uVar = cVar.f10958Y;
        uVar.getClass();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("anonymous_id", uVar.f10999S);
        } catch (Exception e6) {
            m4.l.a(2, "m4.u", e6);
        }
        jSONObject.put("user", jSONObject2);
        return jSONObject;
    }

    public static JSONObject e() {
        JSONObject jSONObject = f4548b;
        if (jSONObject != null) {
            jSONObject.put("device", a(jSONObject.getJSONObject("device")));
            return f4548b;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject(f(null).getJSONObject("app").toString());
        jSONObject3.put("app_namespace", o4.b.f11433b.packageName);
        jSONObject2.put("app", jSONObject3);
        jSONObject2.put("library", f(null).get("library"));
        jSONObject2.put("device", a(f(null).getJSONObject("device")));
        jSONObject2.put("log_extra", (Object) null);
        f4548b = jSONObject2;
        return jSONObject2;
    }

    public static JSONObject f(m4.c cVar) {
        int i5;
        long longVersionCode;
        String str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        JSONObject jSONObject = f4549c;
        if (jSONObject != null) {
            b(jSONObject, cVar);
            return f4549c;
        }
        long currentTimeMillis = System.currentTimeMillis();
        try {
            m4.e a3 = C1561c.a();
            JSONObject c6 = o4.d.c(Long.valueOf(currentTimeMillis));
            a3.getClass();
            m4.e.f(c6, "did_start");
            C1560b c1560b = C1561c.f10733m;
            r5 = c1560b == null ? false : c1560b.f10720i ? m4.m.a(C1561c.c()) : null;
            long currentTimeMillis2 = System.currentTimeMillis();
            JSONObject put = o4.d.c(Long.valueOf(currentTimeMillis2)).put("latency", currentTimeMillis2 - currentTimeMillis);
            String str2 = r5.f1791T;
            JSONObject put2 = put.put(FirebaseAnalytics.Param.SUCCESS, (str2 == null || str2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING) ? false : true);
            C1561c.a().getClass();
            m4.e.f(put2, "did_end");
        } catch (Exception unused) {
        }
        JSONObject jSONObject2 = new JSONObject();
        if (!(C1561c.f10733m == null)) {
            jSONObject2.put(ViewHierarchyConstants.ID_KEY, C1561c.b());
        }
        jSONObject2.put(Constants.NAME, o4.b.f11434c.getApplicationInfo().loadLabel(o4.b.f11432a).toString());
        PackageInfo packageInfo = o4.b.f11433b;
        jSONObject2.put("namespace", packageInfo.packageName);
        PackageInfo packageInfo2 = o4.b.f11433b;
        jSONObject2.put("version", packageInfo2 == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : packageInfo2.versionName);
        StringBuilder sb = new StringBuilder();
        if (Build.VERSION.SDK_INT >= 28) {
            longVersionCode = packageInfo.getLongVersionCode();
            i5 = (int) longVersionCode;
        } else {
            i5 = packageInfo.versionCode;
        }
        sb.append(i5);
        sb.append(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        jSONObject2.put(InAppPurchaseConstants.METHOD_BUILD, sb.toString());
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("platform", "Android");
        if (r5 != null) {
            jSONObject3.put("gaid", r5.f1791T);
        }
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put(Constants.NAME, "tiktok/" + m4.p.f10993h);
        jSONObject4.put("version", "1.3.7");
        JSONObject jSONObject5 = new JSONObject();
        C1560b c1560b2 = C1561c.f10733m;
        if (c1560b2 != null) {
            str = c1560b2.f10714c;
        }
        jSONObject2.put("tiktok_app_id", str);
        jSONObject5.put("app", jSONObject2);
        jSONObject5.put("library", jSONObject4);
        jSONObject5.put("device", jSONObject3);
        jSONObject5.put("locale", C1561c.c().getResources().getConfiguration().getLocales().get(0).toLanguageTag());
        jSONObject5.put("ip", o4.b.a());
        if (o4.b.f11435d == null) {
            o4.b.b();
        }
        String str3 = o4.b.f11435d;
        if (str3 != null) {
            jSONObject5.put("user_agent", str3);
        }
        f4549c = jSONObject5;
        b(jSONObject5, cVar);
        return f4549c;
    }
}
