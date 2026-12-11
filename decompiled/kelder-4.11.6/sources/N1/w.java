package N1;

import B.RunnableC0008c;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.suggestedevents.ViewOnClickListener;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public static final w f2740a = new w();

    /* renamed from: b, reason: collision with root package name */
    public static final List f2741b = G4.l.f("supports_implicit_sdk_logging", "gdpv4_nux_content", "gdpv4_nux_enabled", "android_dialog_configs", "android_sdk_error_categories", "app_events_session_timeout", "app_events_feature_bitmask", "auto_event_mapping_android", "seamless_login", "smart_login_bookmark_icon_url", "smart_login_menu_icon_url", "restrictive_data_filter_params", "aam_rules", "suggested_events_setting", "protected_mode_rules", "auto_log_app_events_default", "auto_log_app_events_enabled", "app_events_config.os_version(" + Build.VERSION.RELEASE + ')');

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f2742c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicReference f2743d = new AtomicReference(EnumC0179u.f2735S);

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f2744e = new ConcurrentLinkedQueue();

    /* renamed from: f, reason: collision with root package name */
    public static volatile boolean f2745f;

    public static JSONObject a() {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(f2741b);
        bundle.putString("fields", TextUtils.join(",", arrayList));
        String str = H1.F.j;
        H1.F p6 = W2.u.p(null, "app", null);
        p6.f1845i = true;
        p6.f1840d = bundle;
        JSONObject jSONObject = p6.c().f1857d;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public static final C0178t b(String str) {
        return (C0178t) f2742c.get(str);
    }

    public static final HashMap c() {
        JSONObject jSONObject;
        String string = H1.w.a().getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0).getString(String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{H1.w.b()}, 1)), null);
        if (!K.y(string)) {
            if (string == null) {
                throw new IllegalStateException("Required value was null.");
            }
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException unused) {
                H1.w wVar = H1.w.f1987a;
                jSONObject = null;
            }
            if (jSONObject != null) {
                return h(jSONObject);
            }
        }
        return null;
    }

    public static final void d() {
        Context a3 = H1.w.a();
        String b2 = H1.w.b();
        boolean y6 = K.y(b2);
        EnumC0179u enumC0179u = EnumC0179u.f2738V;
        w wVar = f2740a;
        AtomicReference atomicReference = f2743d;
        if (y6) {
            atomicReference.set(enumC0179u);
            wVar.j();
            return;
        }
        if (f2742c.containsKey(b2)) {
            atomicReference.set(EnumC0179u.f2737U);
            wVar.j();
            return;
        }
        EnumC0179u enumC0179u2 = EnumC0179u.f2735S;
        EnumC0179u enumC0179u3 = EnumC0179u.f2736T;
        while (true) {
            if (atomicReference.compareAndSet(enumC0179u2, enumC0179u3)) {
                break;
            }
            if (atomicReference.get() != enumC0179u2) {
                while (!atomicReference.compareAndSet(enumC0179u, enumC0179u3)) {
                    if (atomicReference.get() != enumC0179u) {
                        wVar.j();
                        return;
                    }
                }
            }
        }
        H1.w.c().execute(new r(a3, String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{b2}, 1)), b2, 1));
    }

    public static C0178t e(JSONObject jSONObject, String applicationId) {
        boolean z2;
        C0170k c0170k;
        JSONArray jSONArray;
        Long l6;
        String str;
        String str2;
        String str3;
        String str4;
        Long valueOf;
        HashMap hashMap;
        JSONArray optJSONArray;
        String str5;
        EnumSet enumSet;
        String str6;
        E1.a aVar;
        int i5;
        kotlin.jvm.internal.l.f(applicationId, "applicationId");
        JSONArray optJSONArray2 = jSONObject.optJSONArray("android_sdk_error_categories");
        K3.b bVar = C0170k.f2649d;
        String str7 = Constants.NAME;
        E1.a aVar2 = null;
        if (optJSONArray2 == null) {
            c0170k = null;
            z2 = true;
        } else {
            int length = optJSONArray2.length();
            HashMap hashMap2 = null;
            HashMap hashMap3 = null;
            HashMap hashMap4 = null;
            String str8 = null;
            String str9 = null;
            String str10 = null;
            int i6 = 0;
            while (i6 < length) {
                JSONObject optJSONObject = optJSONArray2.optJSONObject(i6);
                if (optJSONObject == null) {
                    jSONArray = optJSONArray2;
                } else {
                    String optString = optJSONObject.optString(Constants.NAME);
                    if (optString == null) {
                        jSONArray = optJSONArray2;
                    } else {
                        jSONArray = optJSONArray2;
                        if (optString.equalsIgnoreCase(ViewOnClickListener.OTHER_EVENT)) {
                            str8 = optJSONObject.optString("recovery_message", null);
                            hashMap2 = K3.b.u(optJSONObject);
                        } else if (optString.equalsIgnoreCase("transient")) {
                            str9 = optJSONObject.optString("recovery_message", null);
                            hashMap3 = K3.b.u(optJSONObject);
                        } else if (optString.equalsIgnoreCase("login_recoverable")) {
                            str10 = optJSONObject.optString("recovery_message", null);
                            hashMap4 = K3.b.u(optJSONObject);
                        }
                    }
                }
                i6++;
                optJSONArray2 = jSONArray;
            }
            z2 = true;
            c0170k = new C0170k(hashMap2, hashMap3, hashMap4, str8, str9, str10);
        }
        if (c0170k == null) {
            c0170k = bVar.s();
        }
        C0170k c0170k2 = c0170k;
        int optInt = jSONObject.optInt("app_events_feature_bitmask", 0);
        boolean z6 = (optInt & 8) != 0 ? z2 : false;
        boolean z7 = (optInt & 16) != 0 ? z2 : false;
        boolean z8 = (optInt & 32) != 0 ? z2 : false;
        JSONArray optJSONArray3 = jSONObject.optJSONArray("auto_event_mapping_android");
        JSONObject optJSONObject2 = jSONObject.optJSONObject("app_events_config");
        boolean optBoolean = jSONObject.optBoolean("supports_implicit_sdk_logging", false);
        String optString2 = jSONObject.optString("gdpv4_nux_content", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        kotlin.jvm.internal.l.e(optString2, "settingsJSON.optString(A…_SETTING_NUX_CONTENT, \"\")");
        jSONObject.optBoolean("gdpv4_nux_enabled", false);
        int optInt2 = jSONObject.optInt("app_events_session_timeout", com.facebook.appevents.internal.Constants.getDefaultAppEventsSessionTimeoutInSeconds());
        EnumSet enumSet2 = G.f2584T;
        long optLong = jSONObject.optLong("seamless_login");
        EnumSet result = EnumSet.noneOf(G.class);
        Iterator it = G.f2584T.iterator();
        while (it.hasNext()) {
            G g2 = (G) it.next();
            if ((g2.f2588S & optLong) != 0) {
                result.add(g2);
            }
        }
        kotlin.jvm.internal.l.e(result, "result");
        JSONObject optJSONObject3 = jSONObject.optJSONObject("android_dialog_configs");
        HashMap hashMap5 = new HashMap();
        if (optJSONObject3 != null && (optJSONArray = optJSONObject3.optJSONArray(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) != null) {
            int length2 = optJSONArray.length();
            int i7 = 0;
            while (i7 < length2) {
                JSONObject optJSONObject4 = optJSONArray.optJSONObject(i7);
                kotlin.jvm.internal.l.e(optJSONObject4, "dialogConfigData.optJSONObject(i)");
                String dialogNameWithFeature = optJSONObject4.optString(str7);
                if (K.y(dialogNameWithFeature)) {
                    str5 = optString2;
                    enumSet = result;
                    str6 = str7;
                    aVar = aVar2;
                } else {
                    kotlin.jvm.internal.l.e(dialogNameWithFeature, "dialogNameWithFeature");
                    List m6 = a5.o.m(dialogNameWithFeature, new String[]{"|"}, 0, 6);
                    if (m6.size() == 2) {
                        String str11 = (String) G4.k.m(m6);
                        String str12 = (String) G4.k.q(m6);
                        if (!K.y(str11) && !K.y(str12)) {
                            String optString3 = optJSONObject4.optString("url");
                            if (!K.y(optString3)) {
                                Uri.parse(optString3);
                            }
                            JSONArray optJSONArray4 = optJSONObject4.optJSONArray("versions");
                            if (optJSONArray4 != null) {
                                int length3 = optJSONArray4.length();
                                int[] iArr = new int[length3];
                                str5 = optString2;
                                int i8 = 0;
                                while (i8 < length3) {
                                    EnumSet enumSet3 = result;
                                    String str13 = str7;
                                    int optInt3 = optJSONArray4.optInt(i8, -1);
                                    if (optInt3 == -1) {
                                        String versionString = optJSONArray4.optString(i8);
                                        if (!K.y(versionString)) {
                                            try {
                                                kotlin.jvm.internal.l.e(versionString, "versionString");
                                                i5 = Integer.parseInt(versionString);
                                            } catch (NumberFormatException unused) {
                                                H1.w wVar = H1.w.f1987a;
                                                i5 = -1;
                                            }
                                            optInt3 = i5;
                                        }
                                    }
                                    iArr[i8] = optInt3;
                                    i8++;
                                    result = enumSet3;
                                    str7 = str13;
                                }
                            } else {
                                str5 = optString2;
                            }
                            enumSet = result;
                            str6 = str7;
                            aVar = new E1.a(str11, str12);
                        }
                    }
                    str5 = optString2;
                    enumSet = result;
                    str6 = str7;
                    aVar = null;
                }
                if (aVar != null) {
                    String str14 = aVar.f1245a;
                    Map map = (Map) hashMap5.get(str14);
                    if (map == null) {
                        map = new HashMap();
                        hashMap5.put(str14, map);
                    }
                    map.put(aVar.f1246b, aVar);
                }
                i7++;
                optString2 = str5;
                result = enumSet;
                str7 = str6;
                aVar2 = null;
            }
        }
        String str15 = optString2;
        EnumSet enumSet4 = result;
        String optString4 = jSONObject.optString("smart_login_bookmark_icon_url");
        kotlin.jvm.internal.l.e(optString4, "settingsJSON.optString(S…_LOGIN_BOOKMARK_ICON_URL)");
        String optString5 = jSONObject.optString("smart_login_menu_icon_url");
        kotlin.jvm.internal.l.e(optString5, "settingsJSON.optString(SMART_LOGIN_MENU_ICON_URL)");
        String optString6 = jSONObject.optString("sdk_update_message");
        kotlin.jvm.internal.l.e(optString6, "settingsJSON.optString(SDK_UPDATE_MESSAGE)");
        String optString7 = jSONObject.optString("aam_rules");
        String optString8 = jSONObject.optString("suggested_events_setting");
        String optString9 = jSONObject.optString("restrictive_data_filter_params");
        JSONArray i9 = i(jSONObject.optJSONObject("protected_mode_rules"), "standard_params");
        JSONArray i10 = i(jSONObject.optJSONObject("protected_mode_rules"), "maca_rules");
        h(jSONObject);
        JSONArray i11 = i(jSONObject.optJSONObject("protected_mode_rules"), "blocklist_events");
        JSONArray i12 = i(jSONObject.optJSONObject("protected_mode_rules"), "redacted_events");
        JSONArray i13 = i(jSONObject.optJSONObject("protected_mode_rules"), "sensitive_params");
        JSONArray i14 = i(jSONObject.optJSONObject("protected_mode_rules"), "standard_params_schema");
        JSONArray i15 = i(jSONObject.optJSONObject("protected_mode_rules"), "standard_params_blocked");
        JSONObject optJSONObject5 = jSONObject.optJSONObject("protected_mode_rules");
        if (optJSONObject5 == null || optJSONObject5.isNull("vvp_config")) {
            l6 = null;
            str = null;
        } else {
            l6 = null;
            str = optJSONObject5.optString("vvp_config", null);
        }
        ArrayList f6 = f(optJSONObject2, AppEventsConstants.EVENT_PARAM_CURRENCY);
        ArrayList f7 = f(optJSONObject2, AppEventsConstants.EVENT_PARAM_VALUE_TO_SUM);
        ArrayList g6 = g(optJSONObject2, false);
        ArrayList g7 = g(optJSONObject2, z2);
        JSONObject optJSONObject6 = jSONObject.optJSONObject("app_events_config");
        if (optJSONObject6 != null) {
            try {
                str2 = optString4;
                str3 = optString5;
                str4 = optString6;
                valueOf = Long.valueOf(optJSONObject6.optLong("iap_manual_and_auto_log_dedup_window_millis"));
                hashMap = hashMap5;
            } catch (Exception unused2) {
            }
            C0178t c0178t = new C0178t(optBoolean, str15, optInt2, enumSet4, hashMap, z6, c0170k2, str2, str3, z7, z8, optJSONArray3, str4, optString7, optString8, optString9, i9, i10, i11, i12, i13, i14, i15, str, f6, f7, g6, g7, valueOf);
            f2742c.put(applicationId, c0178t);
            return c0178t;
        }
        str2 = optString4;
        str3 = optString5;
        str4 = optString6;
        hashMap = hashMap5;
        valueOf = l6;
        C0178t c0178t2 = new C0178t(optBoolean, str15, optInt2, enumSet4, hashMap, z6, c0170k2, str2, str3, z7, z8, optJSONArray3, str4, optString7, optString8, optString9, i9, i10, i11, i12, i13, i14, i15, str, f6, f7, g6, g7, valueOf);
        f2742c.put(applicationId, c0178t2);
        return c0178t2;
    }

    public static ArrayList f(JSONObject jSONObject, String str) {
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
            for (int i5 = 0; i5 < length; i5++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i5);
                if (kotlin.jvm.internal.l.a(jSONObject2.getString(io.flutter.plugins.firebase.crashlytics.Constants.KEY), "prod_keys")) {
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("value");
                    int length2 = jSONArray2.length();
                    for (int i6 = 0; i6 < length2; i6++) {
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i6);
                        if (kotlin.jvm.internal.l.a(jSONObject3.getString(io.flutter.plugins.firebase.crashlytics.Constants.KEY), str)) {
                            JSONArray jSONArray3 = jSONObject3.getJSONArray("value");
                            ArrayList arrayList = new ArrayList();
                            int length3 = jSONArray3.length();
                            for (int i7 = 0; i7 < length3; i7++) {
                                arrayList.add(jSONArray3.getJSONObject(i7).getString("value"));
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

    public static ArrayList g(JSONObject jSONObject, boolean z2) {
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
        for (int i5 = 0; i5 < length; i5++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i5);
            String string = jSONObject2.getString(io.flutter.plugins.firebase.crashlytics.Constants.KEY);
            if ((!kotlin.jvm.internal.l.a(string, "prod_keys") || !z2) && (!kotlin.jvm.internal.l.a(string, "test_keys") || z2)) {
                JSONArray jSONArray2 = jSONObject2.getJSONArray("value");
                int length2 = jSONArray2.length();
                for (int i6 = 0; i6 < length2; i6++) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i6);
                    String string2 = jSONObject3.getString(io.flutter.plugins.firebase.crashlytics.Constants.KEY);
                    if (!kotlin.jvm.internal.l.a(string2, AppEventsConstants.EVENT_PARAM_VALUE_TO_SUM) && !kotlin.jvm.internal.l.a(string2, AppEventsConstants.EVENT_PARAM_CURRENCY)) {
                        JSONArray jSONArray3 = jSONObject3.getJSONArray("value");
                        ArrayList arrayList2 = new ArrayList();
                        int length3 = jSONArray3.length();
                        for (int i7 = 0; i7 < length3; i7++) {
                            try {
                                arrayList2.add(jSONArray3.getJSONObject(i7).getString("value"));
                            } catch (Exception unused2) {
                                return null;
                            }
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(new F4.h(string2, arrayList2));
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
                H1.w wVar = H1.w.f1987a;
            }
        }
        if (!jSONObject.isNull("auto_log_app_events_enabled")) {
            try {
                hashMap.put("auto_log_app_events_enabled", Boolean.valueOf(jSONObject.getBoolean("auto_log_app_events_enabled")));
            } catch (JSONException unused2) {
                H1.w wVar2 = H1.w.f1987a;
            }
        }
        if (hashMap.isEmpty()) {
            return null;
        }
        return hashMap;
    }

    public static JSONArray i(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            return jSONObject.optJSONArray(str);
        }
        return null;
    }

    public static final C0178t k(String applicationId, boolean z2) {
        kotlin.jvm.internal.l.f(applicationId, "applicationId");
        if (!z2) {
            ConcurrentHashMap concurrentHashMap = f2742c;
            if (concurrentHashMap.containsKey(applicationId)) {
                return (C0178t) concurrentHashMap.get(applicationId);
            }
        }
        w wVar = f2740a;
        C0178t e6 = e(a(), applicationId);
        if (applicationId.equals(H1.w.b())) {
            f2743d.set(EnumC0179u.f2737U);
            wVar.j();
        }
        return e6;
    }

    public final synchronized void j() {
        EnumC0179u enumC0179u = (EnumC0179u) f2743d.get();
        if (EnumC0179u.f2735S != enumC0179u && EnumC0179u.f2736T != enumC0179u) {
            C0178t c0178t = (C0178t) f2742c.get(H1.w.b());
            Handler handler = new Handler(Looper.getMainLooper());
            if (EnumC0179u.f2738V == enumC0179u) {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = f2744e;
                    if (concurrentLinkedQueue.isEmpty()) {
                        return;
                    }
                    handler.post(new A.b(20, (InterfaceC0180v) concurrentLinkedQueue.poll()));
                }
            } else {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue2 = f2744e;
                    if (concurrentLinkedQueue2.isEmpty()) {
                        return;
                    }
                    handler.post(new RunnableC0008c(26, (InterfaceC0180v) concurrentLinkedQueue2.poll(), c0178t));
                }
            }
        }
    }
}
