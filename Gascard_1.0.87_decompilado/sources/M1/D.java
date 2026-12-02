package M1;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import o4.C1501b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s5.C1678f;
import t1.C1693A;
import t5.AbstractC1728g;
import t5.AbstractC1729h;
import u1.C1778m;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public static final D f1990a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final List f1991b = AbstractC1728g.a(new String[]{"supports_implicit_sdk_logging", "gdpv4_nux_content", "gdpv4_nux_enabled", "android_dialog_configs", "android_sdk_error_categories", "app_events_session_timeout", "app_events_feature_bitmask", "auto_event_mapping_android", "seamless_login", "smart_login_bookmark_icon_url", "smart_login_menu_icon_url", "restrictive_data_filter_params", "aam_rules", "suggested_events_setting", "protected_mode_rules", "auto_log_app_events_default", "auto_log_app_events_enabled", "app_events_config.os_version(" + Build.VERSION.RELEASE + ')'});

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f1992c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicReference f1993d = new AtomicReference(C.NOT_LOADED);

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f1994e = new ConcurrentLinkedQueue();

    /* renamed from: f, reason: collision with root package name */
    public static boolean f1995f;

    public static JSONObject a() {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(f1991b);
        bundle.putString("fields", TextUtils.join(",", arrayList));
        String str = C1693A.j;
        C1693A v6 = C1501b.v(null, "app", null);
        v6.f12884i = true;
        v6.f12879d = bundle;
        JSONObject jSONObject = v6.c().f12896d;
        if (jSONObject == null) {
            return new JSONObject();
        }
        return jSONObject;
    }

    public static final A b(String str) {
        return (A) f1992c.get(str);
    }

    public static final HashMap c() {
        JSONObject jSONObject;
        String string = t1.s.a().getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0).getString(String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{t1.s.b()}, 1)), null);
        if (!T.y(string)) {
            if (string != null) {
                try {
                    jSONObject = new JSONObject(string);
                } catch (JSONException unused) {
                    t1.s sVar = t1.s.f12996a;
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    return h(jSONObject);
                }
            } else {
                throw new IllegalStateException("Required value was null.");
            }
        }
        return null;
    }

    public static final void d() {
        Context a6 = t1.s.a();
        String b6 = t1.s.b();
        boolean y2 = T.y(b6);
        D d6 = f1990a;
        AtomicReference atomicReference = f1993d;
        if (y2) {
            atomicReference.set(C.ERROR);
            d6.j();
            return;
        }
        if (f1992c.containsKey(b6)) {
            atomicReference.set(C.SUCCESS);
            d6.j();
            return;
        }
        C c6 = C.NOT_LOADED;
        C c7 = C.LOADING;
        while (true) {
            if (atomicReference.compareAndSet(c6, c7)) {
                break;
            }
            if (atomicReference.get() != c6) {
                C c8 = C.ERROR;
                C c9 = C.LOADING;
                while (!atomicReference.compareAndSet(c8, c9)) {
                    if (atomicReference.get() != c8) {
                        d6.j();
                        return;
                    }
                }
            }
        }
        t1.s.c().execute(new RunnableC0151x(a6, String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{b6}, 1)), b6));
    }

    public static A e(String str, JSONObject jSONObject) {
        C0142n c0142n;
        String optString;
        JSONArray jSONArray;
        boolean z3;
        boolean z4;
        boolean z6;
        EnumSet enumSet;
        Long valueOf;
        String str2;
        HashMap hashMap;
        String str3;
        EnumSet enumSet2;
        JSONArray optJSONArray;
        String str4;
        String str5;
        EnumSet enumSet3;
        C0153z c0153z;
        int i6;
        G5.i.f("applicationId", str);
        JSONArray optJSONArray2 = jSONObject.optJSONArray("android_sdk_error_categories");
        String str6 = "name";
        C0153z c0153z2 = null;
        if (optJSONArray2 == null) {
            c0142n = null;
        } else {
            int length = optJSONArray2.length();
            HashMap hashMap2 = null;
            HashMap hashMap3 = null;
            HashMap hashMap4 = null;
            String str7 = null;
            String str8 = null;
            String str9 = null;
            int i7 = 0;
            while (i7 < length) {
                JSONObject optJSONObject = optJSONArray2.optJSONObject(i7);
                if (optJSONObject == null || (optString = optJSONObject.optString("name")) == null) {
                    jSONArray = optJSONArray2;
                } else {
                    jSONArray = optJSONArray2;
                    if (optString.equalsIgnoreCase("other")) {
                        str7 = optJSONObject.optString("recovery_message", null);
                        hashMap2 = n1.h.o(optJSONObject);
                    } else if (optString.equalsIgnoreCase("transient")) {
                        str8 = optJSONObject.optString("recovery_message", null);
                        hashMap3 = n1.h.o(optJSONObject);
                    } else if (optString.equalsIgnoreCase("login_recoverable")) {
                        str9 = optJSONObject.optString("recovery_message", null);
                        hashMap4 = n1.h.o(optJSONObject);
                    }
                }
                i7++;
                optJSONArray2 = jSONArray;
            }
            c0142n = new C0142n(hashMap2, hashMap3, hashMap4, str7, str8, str9);
        }
        if (c0142n == null) {
            c0142n = C0142n.f2083d.h();
        }
        C0142n c0142n2 = c0142n;
        int optInt = jSONObject.optInt("app_events_feature_bitmask", 0);
        if ((optInt & 8) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((optInt & 16) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if ((optInt & 32) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        JSONArray optJSONArray3 = jSONObject.optJSONArray("auto_event_mapping_android");
        JSONObject optJSONObject2 = jSONObject.optJSONObject("app_events_config");
        boolean optBoolean = jSONObject.optBoolean("supports_implicit_sdk_logging", false);
        String optString2 = jSONObject.optString("gdpv4_nux_content", "");
        G5.i.e("settingsJSON.optString(A…_SETTING_NUX_CONTENT, \"\")", optString2);
        jSONObject.optBoolean("gdpv4_nux_enabled", false);
        int optInt2 = jSONObject.optInt("app_events_session_timeout", 60);
        N n6 = O.Companion;
        long optLong = jSONObject.optLong("seamless_login");
        n6.getClass();
        EnumSet noneOf = EnumSet.noneOf(O.class);
        enumSet = O.ALL;
        Iterator it = enumSet.iterator();
        while (it.hasNext()) {
            O o6 = (O) it.next();
            if ((o6.b() & optLong) != 0) {
                noneOf.add(o6);
            }
        }
        G5.i.e("result", noneOf);
        JSONObject optJSONObject3 = jSONObject.optJSONObject("android_dialog_configs");
        HashMap hashMap5 = new HashMap();
        if (optJSONObject3 != null && (optJSONArray = optJSONObject3.optJSONArray("data")) != null) {
            int length2 = optJSONArray.length();
            int i8 = 0;
            while (i8 < length2) {
                JSONObject optJSONObject4 = optJSONArray.optJSONObject(i8);
                G5.i.e("dialogConfigData.optJSONObject(i)", optJSONObject4);
                String optString3 = optJSONObject4.optString(str6);
                if (T.y(optString3)) {
                    str4 = str6;
                    c0153z = c0153z2;
                    str5 = optString2;
                    enumSet3 = noneOf;
                } else {
                    G5.i.e("dialogNameWithFeature", optString3);
                    List q6 = O5.h.q(optString3, new String[]{"|"}, 0, 6);
                    if (q6.size() == 2) {
                        String str10 = (String) AbstractC1729h.n(q6);
                        String str11 = (String) AbstractC1729h.r(q6);
                        if (!T.y(str10) && !T.y(str11)) {
                            String optString4 = optJSONObject4.optString("url");
                            if (!T.y(optString4)) {
                                Uri.parse(optString4);
                            }
                            JSONArray optJSONArray4 = optJSONObject4.optJSONArray("versions");
                            if (optJSONArray4 != null) {
                                int length3 = optJSONArray4.length();
                                int[] iArr = new int[length3];
                                str4 = str6;
                                int i9 = 0;
                                while (i9 < length3) {
                                    String str12 = optString2;
                                    EnumSet enumSet4 = noneOf;
                                    int optInt3 = optJSONArray4.optInt(i9, -1);
                                    if (optInt3 == -1) {
                                        String optString5 = optJSONArray4.optString(i9);
                                        if (!T.y(optString5)) {
                                            try {
                                                G5.i.e("versionString", optString5);
                                                i6 = Integer.parseInt(optString5);
                                            } catch (NumberFormatException unused) {
                                                t1.s sVar = t1.s.f12996a;
                                                i6 = -1;
                                            }
                                            optInt3 = i6;
                                        }
                                    }
                                    iArr[i9] = optInt3;
                                    i9++;
                                    optString2 = str12;
                                    noneOf = enumSet4;
                                }
                            } else {
                                str4 = str6;
                            }
                            str5 = optString2;
                            enumSet3 = noneOf;
                            c0153z = new C0153z(str10, str11, false);
                        }
                    }
                    str4 = str6;
                    str5 = optString2;
                    enumSet3 = noneOf;
                    c0153z = null;
                }
                if (c0153z != null) {
                    String str13 = c0153z.f2105a;
                    Map map = (Map) hashMap5.get(str13);
                    if (map == null) {
                        map = new HashMap();
                        hashMap5.put(str13, map);
                    }
                    map.put(c0153z.f2106b, c0153z);
                }
                i8++;
                str6 = str4;
                optString2 = str5;
                noneOf = enumSet3;
                c0153z2 = null;
            }
        }
        String str14 = optString2;
        EnumSet enumSet5 = noneOf;
        String optString6 = jSONObject.optString("smart_login_bookmark_icon_url");
        G5.i.e("settingsJSON.optString(S…_LOGIN_BOOKMARK_ICON_URL)", optString6);
        String optString7 = jSONObject.optString("smart_login_menu_icon_url");
        G5.i.e("settingsJSON.optString(SMART_LOGIN_MENU_ICON_URL)", optString7);
        String optString8 = jSONObject.optString("sdk_update_message");
        G5.i.e("settingsJSON.optString(SDK_UPDATE_MESSAGE)", optString8);
        String optString9 = jSONObject.optString("aam_rules");
        String optString10 = jSONObject.optString("suggested_events_setting");
        String optString11 = jSONObject.optString("restrictive_data_filter_params");
        JSONArray i10 = i("standard_params", jSONObject.optJSONObject("protected_mode_rules"));
        JSONArray i11 = i("maca_rules", jSONObject.optJSONObject("protected_mode_rules"));
        h(jSONObject);
        JSONArray i12 = i("blocklist_events", jSONObject.optJSONObject("protected_mode_rules"));
        JSONArray i13 = i("redacted_events", jSONObject.optJSONObject("protected_mode_rules"));
        JSONArray i14 = i("sensitive_params", jSONObject.optJSONObject("protected_mode_rules"));
        JSONArray i15 = i("standard_params_schema", jSONObject.optJSONObject("protected_mode_rules"));
        JSONArray i16 = i("standard_params_blocked", jSONObject.optJSONObject("protected_mode_rules"));
        ArrayList f2 = f("fb_currency", optJSONObject2);
        ArrayList f6 = f("_valueToSum", optJSONObject2);
        ArrayList g6 = g(optJSONObject2, false);
        ArrayList g7 = g(optJSONObject2, true);
        JSONObject optJSONObject5 = jSONObject.optJSONObject("app_events_config");
        if (optJSONObject5 != null) {
            try {
                valueOf = Long.valueOf(optJSONObject5.optLong("iap_manual_and_auto_log_dedup_window_millis"));
                str2 = optString8;
                hashMap = hashMap5;
                str3 = str14;
                enumSet2 = enumSet5;
            } catch (Exception unused2) {
            }
            A a6 = new A(optBoolean, str3, optInt2, enumSet2, hashMap, z3, c0142n2, optString6, optString7, z4, z6, optJSONArray3, str2, optString9, optString10, optString11, i10, i11, i12, i13, i14, i15, i16, f2, f6, g6, g7, valueOf);
            f1992c.put(str, a6);
            return a6;
        }
        str2 = optString8;
        hashMap = hashMap5;
        str3 = str14;
        enumSet2 = enumSet5;
        valueOf = null;
        A a62 = new A(optBoolean, str3, optInt2, enumSet2, hashMap, z3, c0142n2, optString6, optString7, z4, z6, optJSONArray3, str2, optString9, optString10, optString11, i10, i11, i12, i13, i14, i15, i16, f2, f6, g6, g7, valueOf);
        f1992c.put(str, a62);
        return a62;
    }

    public static ArrayList f(String str, JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject != null) {
            try {
                jSONArray = jSONObject.getJSONArray("iap_manual_and_auto_log_dedup_keys");
            } catch (Exception unused) {
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i6 = 0; i6 < length; i6++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i6);
                if (G5.i.a(jSONObject2.getString("key"), "prod_keys")) {
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("value");
                    int length2 = jSONArray2.length();
                    for (int i7 = 0; i7 < length2; i7++) {
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i7);
                        if (G5.i.a(jSONObject3.getString("key"), str)) {
                            JSONArray jSONArray3 = jSONObject3.getJSONArray("value");
                            ArrayList arrayList = new ArrayList();
                            int length3 = jSONArray3.length();
                            for (int i8 = 0; i8 < length3; i8++) {
                                arrayList.add(jSONArray3.getJSONObject(i8).getString("value"));
                            }
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.addAll(arrayList);
                            return arrayList2;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static ArrayList g(JSONObject jSONObject, boolean z3) {
        JSONArray jSONArray;
        if (jSONObject != null) {
            try {
                jSONArray = jSONObject.getJSONArray("iap_manual_and_auto_log_dedup_keys");
            } catch (Exception unused) {
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        ArrayList arrayList = null;
        for (int i6 = 0; i6 < length; i6++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i6);
            String string = jSONObject2.getString("key");
            if ((!G5.i.a(string, "prod_keys") || !z3) && (!G5.i.a(string, "test_keys") || z3)) {
                JSONArray jSONArray2 = jSONObject2.getJSONArray("value");
                int length2 = jSONArray2.length();
                for (int i7 = 0; i7 < length2; i7++) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i7);
                    String string2 = jSONObject3.getString("key");
                    if (!G5.i.a(string2, "_valueToSum") && !G5.i.a(string2, "fb_currency")) {
                        JSONArray jSONArray3 = jSONObject3.getJSONArray("value");
                        ArrayList arrayList2 = new ArrayList();
                        int length3 = jSONArray3.length();
                        for (int i8 = 0; i8 < length3; i8++) {
                            try {
                                arrayList2.add(jSONArray3.getJSONObject(i8).getString("value"));
                            } catch (Exception unused2) {
                                return null;
                            }
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(new C1678f(string2, arrayList2));
                    }
                }
            }
        }
        return arrayList;
    }

    public static HashMap h(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        if (!jSONObject.isNull("auto_log_app_events_default")) {
            try {
                hashMap.put("auto_log_app_events_default", Boolean.valueOf(jSONObject.getBoolean("auto_log_app_events_default")));
            } catch (JSONException unused) {
                t1.s sVar = t1.s.f12996a;
            }
        }
        if (!jSONObject.isNull("auto_log_app_events_enabled")) {
            try {
                hashMap.put("auto_log_app_events_enabled", Boolean.valueOf(jSONObject.getBoolean("auto_log_app_events_enabled")));
            } catch (JSONException unused2) {
                t1.s sVar2 = t1.s.f12996a;
            }
        }
        if (hashMap.isEmpty()) {
            return null;
        }
        return hashMap;
    }

    public static JSONArray i(String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONArray(str);
        }
        return null;
    }

    public static final A k(String str, boolean z3) {
        G5.i.f("applicationId", str);
        if (!z3) {
            ConcurrentHashMap concurrentHashMap = f1992c;
            if (concurrentHashMap.containsKey(str)) {
                return (A) concurrentHashMap.get(str);
            }
        }
        A e5 = e(str, a());
        if (str.equals(t1.s.b())) {
            f1993d.set(C.SUCCESS);
            f1990a.j();
        }
        return e5;
    }

    public final synchronized void j() {
        C c6 = (C) f1993d.get();
        if (C.NOT_LOADED != c6 && C.LOADING != c6) {
            A a6 = (A) f1992c.get(t1.s.b());
            Handler handler = new Handler(Looper.getMainLooper());
            if (C.ERROR == c6) {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = f1994e;
                    if (!concurrentLinkedQueue.isEmpty()) {
                        handler.post(new B((C1778m) concurrentLinkedQueue.poll()));
                    } else {
                        return;
                    }
                }
            } else {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue2 = f1994e;
                    if (!concurrentLinkedQueue2.isEmpty()) {
                        handler.post(new B((C1778m) concurrentLinkedQueue2.poll(), a6));
                    } else {
                        return;
                    }
                }
            }
        }
    }
}
