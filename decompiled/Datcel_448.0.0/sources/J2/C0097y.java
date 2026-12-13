package J2;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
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
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.apache.tika.utils.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p7.C1073K;
import r2.C1197k;
import x7.C1496e;
import z5.C1563d;

/* renamed from: J2.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0097y {

    /* renamed from: a, reason: collision with root package name */
    public static final C0097y f3655a = new C0097y();

    /* renamed from: b, reason: collision with root package name */
    public static final List f3656b = y7.h.K("supports_implicit_sdk_logging", "gdpv4_nux_content", "gdpv4_nux_enabled", "android_dialog_configs", "android_sdk_error_categories", "app_events_session_timeout", "app_events_feature_bitmask", "auto_event_mapping_android", "seamless_login", "smart_login_bookmark_icon_url", "smart_login_menu_icon_url", "restrictive_data_filter_params", "aam_rules", "suggested_events_setting", "protected_mode_rules", "auto_log_app_events_default", "auto_log_app_events_enabled", "app_events_config.os_version(" + Build.VERSION.RELEASE + ')');

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f3657c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicReference f3658d = new AtomicReference(EnumC0096x.f3650a);

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f3659e = new ConcurrentLinkedQueue();

    /* renamed from: f, reason: collision with root package name */
    public static boolean f3660f;

    public static JSONObject a() {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(f3656b);
        bundle.putString("fields", TextUtils.join(",", arrayList));
        String str = q2.z.f15587j;
        q2.z u6 = C1073K.u(null, "app", null);
        u6.f15597i = true;
        u6.f15592d = bundle;
        JSONObject jSONObject = u6.c().f15446d;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public static final C0094v b(String str) {
        return (C0094v) f3657c.get(str);
    }

    public static final HashMap c() {
        JSONObject jSONObject;
        String string = q2.s.a().getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0).getString(String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{q2.s.b()}, 1)), null);
        if (!N.C(string)) {
            if (string == null) {
                throw new IllegalStateException("Required value was null.");
            }
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException unused) {
                q2.s sVar = q2.s.f15565a;
                jSONObject = null;
            }
            if (jSONObject != null) {
                return h(jSONObject);
            }
        }
        return null;
    }

    public static final void d() {
        Context a2 = q2.s.a();
        String b9 = q2.s.b();
        boolean C8 = N.C(b9);
        EnumC0096x enumC0096x = EnumC0096x.f3653d;
        C0097y c0097y = f3655a;
        AtomicReference atomicReference = f3658d;
        if (C8) {
            atomicReference.set(enumC0096x);
            c0097y.j();
            return;
        }
        if (f3657c.containsKey(b9)) {
            atomicReference.set(EnumC0096x.f3652c);
            c0097y.j();
            return;
        }
        EnumC0096x enumC0096x2 = EnumC0096x.f3650a;
        EnumC0096x enumC0096x3 = EnumC0096x.f3651b;
        while (true) {
            if (atomicReference.compareAndSet(enumC0096x2, enumC0096x3)) {
                break;
            }
            if (atomicReference.get() != enumC0096x2) {
                while (!atomicReference.compareAndSet(enumC0096x, enumC0096x3)) {
                    if (atomicReference.get() != enumC0096x) {
                        c0097y.j();
                        return;
                    }
                }
            }
        }
        q2.s.c().execute(new RunnableC0092t(a2, String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{b9}, 1)), b9));
    }

    public static C0094v e(String applicationId, JSONObject jSONObject) {
        boolean z8;
        C0086m c0086m;
        JSONArray jSONArray;
        String str;
        String str2;
        String str3;
        Long valueOf;
        HashMap hashMap;
        JSONArray optJSONArray;
        String str4;
        EnumSet enumSet;
        String str5;
        G0.u uVar;
        int i9;
        kotlin.jvm.internal.k.f(applicationId, "applicationId");
        JSONArray optJSONArray2 = jSONObject.optJSONArray("android_sdk_error_categories");
        C1563d c1563d = C0086m.f3564d;
        String str6 = "name";
        G0.u uVar2 = null;
        if (optJSONArray2 == null) {
            c0086m = null;
            z8 = true;
        } else {
            int length = optJSONArray2.length();
            HashMap hashMap2 = null;
            HashMap hashMap3 = null;
            HashMap hashMap4 = null;
            String str7 = null;
            String str8 = null;
            String str9 = null;
            int i10 = 0;
            while (i10 < length) {
                JSONObject optJSONObject = optJSONArray2.optJSONObject(i10);
                if (optJSONObject == null) {
                    jSONArray = optJSONArray2;
                } else {
                    String optString = optJSONObject.optString("name");
                    if (optString == null) {
                        jSONArray = optJSONArray2;
                    } else {
                        jSONArray = optJSONArray2;
                        if (optString.equalsIgnoreCase("other")) {
                            str7 = optJSONObject.optString("recovery_message", null);
                            hashMap2 = C1563d.o(optJSONObject);
                        } else if (optString.equalsIgnoreCase("transient")) {
                            str8 = optJSONObject.optString("recovery_message", null);
                            hashMap3 = C1563d.o(optJSONObject);
                        } else if (optString.equalsIgnoreCase("login_recoverable")) {
                            str9 = optJSONObject.optString("recovery_message", null);
                            hashMap4 = C1563d.o(optJSONObject);
                        }
                    }
                }
                i10++;
                optJSONArray2 = jSONArray;
            }
            z8 = true;
            c0086m = new C0086m(hashMap2, hashMap3, hashMap4, str7, str8, str9);
        }
        if (c0086m == null) {
            c0086m = c1563d.g();
        }
        C0086m c0086m2 = c0086m;
        int optInt = jSONObject.optInt("app_events_feature_bitmask", 0);
        boolean z9 = (optInt & 8) != 0 ? z8 : false;
        boolean z10 = (optInt & 16) != 0 ? z8 : false;
        boolean z11 = (optInt & 32) != 0 ? z8 : false;
        JSONArray optJSONArray3 = jSONObject.optJSONArray("auto_event_mapping_android");
        JSONObject optJSONObject2 = jSONObject.optJSONObject("app_events_config");
        boolean optBoolean = jSONObject.optBoolean("supports_implicit_sdk_logging", false);
        String optString2 = jSONObject.optString("gdpv4_nux_content", StringUtils.EMPTY);
        kotlin.jvm.internal.k.e(optString2, "settingsJSON.optString(A…_SETTING_NUX_CONTENT, \"\")");
        jSONObject.optBoolean("gdpv4_nux_enabled", false);
        int optInt2 = jSONObject.optInt("app_events_session_timeout", 60);
        EnumSet enumSet2 = J.f3496b;
        long optLong = jSONObject.optLong("seamless_login");
        EnumSet result = EnumSet.noneOf(J.class);
        Iterator it = J.f3496b.iterator();
        while (it.hasNext()) {
            J j9 = (J) it.next();
            if ((j9.f3500a & optLong) != 0) {
                result.add(j9);
            }
        }
        kotlin.jvm.internal.k.e(result, "result");
        JSONObject optJSONObject3 = jSONObject.optJSONObject("android_dialog_configs");
        HashMap hashMap5 = new HashMap();
        if (optJSONObject3 != null && (optJSONArray = optJSONObject3.optJSONArray("data")) != null) {
            int length2 = optJSONArray.length();
            int i11 = 0;
            while (i11 < length2) {
                JSONObject optJSONObject4 = optJSONArray.optJSONObject(i11);
                kotlin.jvm.internal.k.e(optJSONObject4, "dialogConfigData.optJSONObject(i)");
                String dialogNameWithFeature = optJSONObject4.optString(str6);
                if (N.C(dialogNameWithFeature)) {
                    str4 = optString2;
                    enumSet = result;
                    str5 = str6;
                    uVar = uVar2;
                } else {
                    kotlin.jvm.internal.k.e(dialogNameWithFeature, "dialogNameWithFeature");
                    List O5 = P7.h.O(dialogNameWithFeature, new String[]{"|"}, 0, 6);
                    if (O5.size() == 2) {
                        String str10 = (String) y7.g.P(O5);
                        String str11 = (String) y7.g.U(O5);
                        if (!N.C(str10) && !N.C(str11)) {
                            String optString3 = optJSONObject4.optString("url");
                            if (!N.C(optString3)) {
                                Uri.parse(optString3);
                            }
                            JSONArray optJSONArray4 = optJSONObject4.optJSONArray("versions");
                            if (optJSONArray4 != null) {
                                int length3 = optJSONArray4.length();
                                int[] iArr = new int[length3];
                                str4 = optString2;
                                int i12 = 0;
                                while (i12 < length3) {
                                    EnumSet enumSet3 = result;
                                    String str12 = str6;
                                    int optInt3 = optJSONArray4.optInt(i12, -1);
                                    if (optInt3 == -1) {
                                        String versionString = optJSONArray4.optString(i12);
                                        if (!N.C(versionString)) {
                                            try {
                                                kotlin.jvm.internal.k.e(versionString, "versionString");
                                                i9 = Integer.parseInt(versionString);
                                            } catch (NumberFormatException unused) {
                                                q2.s sVar = q2.s.f15565a;
                                                i9 = -1;
                                            }
                                            optInt3 = i9;
                                        }
                                    }
                                    iArr[i12] = optInt3;
                                    i12++;
                                    result = enumSet3;
                                    str6 = str12;
                                }
                            } else {
                                str4 = optString2;
                            }
                            enumSet = result;
                            str5 = str6;
                            uVar = new G0.u(str10, z8 ? 1 : 0, str11);
                        }
                    }
                    str4 = optString2;
                    enumSet = result;
                    str5 = str6;
                    uVar = null;
                }
                if (uVar != null) {
                    String str13 = uVar.f2378b;
                    Map map = (Map) hashMap5.get(str13);
                    if (map == null) {
                        map = new HashMap();
                        hashMap5.put(str13, map);
                    }
                    map.put(uVar.f2379c, uVar);
                }
                i11++;
                optString2 = str4;
                result = enumSet;
                str6 = str5;
                uVar2 = null;
                z8 = true;
            }
        }
        String str14 = optString2;
        EnumSet enumSet4 = result;
        String optString4 = jSONObject.optString("smart_login_bookmark_icon_url");
        kotlin.jvm.internal.k.e(optString4, "settingsJSON.optString(S…_LOGIN_BOOKMARK_ICON_URL)");
        String optString5 = jSONObject.optString("smart_login_menu_icon_url");
        kotlin.jvm.internal.k.e(optString5, "settingsJSON.optString(SMART_LOGIN_MENU_ICON_URL)");
        String optString6 = jSONObject.optString("sdk_update_message");
        kotlin.jvm.internal.k.e(optString6, "settingsJSON.optString(SDK_UPDATE_MESSAGE)");
        String optString7 = jSONObject.optString("aam_rules");
        String optString8 = jSONObject.optString("suggested_events_setting");
        String optString9 = jSONObject.optString("restrictive_data_filter_params");
        JSONArray i13 = i("standard_params", jSONObject.optJSONObject("protected_mode_rules"));
        JSONArray i14 = i("maca_rules", jSONObject.optJSONObject("protected_mode_rules"));
        h(jSONObject);
        JSONArray i15 = i("blocklist_events", jSONObject.optJSONObject("protected_mode_rules"));
        JSONArray i16 = i("redacted_events", jSONObject.optJSONObject("protected_mode_rules"));
        JSONArray i17 = i("sensitive_params", jSONObject.optJSONObject("protected_mode_rules"));
        JSONArray i18 = i("standard_params_schema", jSONObject.optJSONObject("protected_mode_rules"));
        JSONArray i19 = i("standard_params_blocked", jSONObject.optJSONObject("protected_mode_rules"));
        ArrayList f9 = f("fb_currency", optJSONObject2);
        ArrayList f10 = f("_valueToSum", optJSONObject2);
        ArrayList g2 = g(optJSONObject2, false);
        ArrayList g9 = g(optJSONObject2, true);
        JSONObject optJSONObject5 = jSONObject.optJSONObject("app_events_config");
        if (optJSONObject5 != null) {
            try {
                str = optString4;
                str2 = optString5;
                str3 = optString6;
                valueOf = Long.valueOf(optJSONObject5.optLong("iap_manual_and_auto_log_dedup_window_millis"));
                hashMap = hashMap5;
            } catch (Exception unused2) {
            }
            C0094v c0094v = new C0094v(optBoolean, str14, optInt2, enumSet4, hashMap, z9, c0086m2, str, str2, z10, z11, optJSONArray3, str3, optString7, optString8, optString9, i13, i14, i15, i16, i17, i18, i19, f9, f10, g2, g9, valueOf);
            f3657c.put(applicationId, c0094v);
            return c0094v;
        }
        str = optString4;
        str2 = optString5;
        str3 = optString6;
        hashMap = hashMap5;
        valueOf = null;
        C0094v c0094v2 = new C0094v(optBoolean, str14, optInt2, enumSet4, hashMap, z9, c0086m2, str, str2, z10, z11, optJSONArray3, str3, optString7, optString8, optString9, i13, i14, i15, i16, i17, i18, i19, f9, f10, g2, g9, valueOf);
        f3657c.put(applicationId, c0094v2);
        return c0094v2;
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
            for (int i9 = 0; i9 < length; i9++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i9);
                if (kotlin.jvm.internal.k.a(jSONObject2.getString(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR), "prod_keys")) {
                    JSONArray jSONArray2 = jSONObject2.getJSONArray(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                    int length2 = jSONArray2.length();
                    for (int i10 = 0; i10 < length2; i10++) {
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i10);
                        if (kotlin.jvm.internal.k.a(jSONObject3.getString(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR), str)) {
                            JSONArray jSONArray3 = jSONObject3.getJSONArray(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                            ArrayList arrayList = new ArrayList();
                            int length3 = jSONArray3.length();
                            for (int i11 = 0; i11 < length3; i11++) {
                                arrayList.add(jSONArray3.getJSONObject(i11).getString(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR));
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

    public static ArrayList g(JSONObject jSONObject, boolean z8) {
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
        for (int i9 = 0; i9 < length; i9++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i9);
            String string = jSONObject2.getString(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR);
            if ((!kotlin.jvm.internal.k.a(string, "prod_keys") || !z8) && (!kotlin.jvm.internal.k.a(string, "test_keys") || z8)) {
                JSONArray jSONArray2 = jSONObject2.getJSONArray(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                int length2 = jSONArray2.length();
                for (int i10 = 0; i10 < length2; i10++) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i10);
                    String string2 = jSONObject3.getString(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR);
                    if (!kotlin.jvm.internal.k.a(string2, "_valueToSum") && !kotlin.jvm.internal.k.a(string2, "fb_currency")) {
                        JSONArray jSONArray3 = jSONObject3.getJSONArray(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                        ArrayList arrayList2 = new ArrayList();
                        int length3 = jSONArray3.length();
                        for (int i11 = 0; i11 < length3; i11++) {
                            try {
                                arrayList2.add(jSONArray3.getJSONObject(i11).getString(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR));
                            } catch (Exception unused2) {
                                return null;
                            }
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(new C1496e(string2, arrayList2));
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
                q2.s sVar = q2.s.f15565a;
            }
        }
        if (!jSONObject.isNull("auto_log_app_events_enabled")) {
            try {
                hashMap.put("auto_log_app_events_enabled", Boolean.valueOf(jSONObject.getBoolean("auto_log_app_events_enabled")));
            } catch (JSONException unused2) {
                q2.s sVar2 = q2.s.f15565a;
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

    public static final C0094v k(String applicationId, boolean z8) {
        kotlin.jvm.internal.k.f(applicationId, "applicationId");
        if (!z8) {
            ConcurrentHashMap concurrentHashMap = f3657c;
            if (concurrentHashMap.containsKey(applicationId)) {
                return (C0094v) concurrentHashMap.get(applicationId);
            }
        }
        C0097y c0097y = f3655a;
        C0094v e9 = e(applicationId, a());
        if (applicationId.equals(q2.s.b())) {
            f3658d.set(EnumC0096x.f3652c);
            c0097y.j();
        }
        return e9;
    }

    public final synchronized void j() {
        EnumC0096x enumC0096x = (EnumC0096x) f3658d.get();
        if (EnumC0096x.f3650a != enumC0096x && EnumC0096x.f3651b != enumC0096x) {
            C0094v c0094v = (C0094v) f3657c.get(q2.s.b());
            Handler handler = new Handler(Looper.getMainLooper());
            if (EnumC0096x.f3653d == enumC0096x) {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = f3659e;
                    if (concurrentLinkedQueue.isEmpty()) {
                        return;
                    } else {
                        handler.post(new RunnableC0095w((C1197k) concurrentLinkedQueue.poll()));
                    }
                }
            } else {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue2 = f3659e;
                    if (concurrentLinkedQueue2.isEmpty()) {
                        return;
                    } else {
                        handler.post(new RunnableC0095w((C1197k) concurrentLinkedQueue2.poll(), c0094v));
                    }
                }
            }
        }
    }
}
