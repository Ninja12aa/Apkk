package com.medallia.digital.mobilesdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.z3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2638z3<T> implements InterfaceC2533g4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f25547b = "com.medallia.digital.sharedpreference.SHARED_PREFS_KEY";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f25548c = "customParameterType";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f25549d = "TypeNull";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static C2638z3 f25550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static SharedPreferences f25551f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<a, Object> f25552a = new HashMap<>();

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.z3$a */
    public enum a {
        API_TOKEN,
        ACCESS_TOKEN,
        SESSION_ID,
        PROPERTY_ID,
        SESSION_COUNTER,
        PREVIOUS_SESSION_ID,
        DEVICE_ID,
        CUSTOM_PARAMETERS,
        TARGET_ENGINE,
        UUID,
        LOCAL_CONFIGURATION_TIMESTAMP,
        UUID_URL,
        LENNY,
        LAST_SDK_VERSION,
        LAST_OS_VERSION,
        SDK_KILL_TIMESTAMP,
        SDK_RECOVER_TIMESTAMP,
        IS_SDK_KILLED,
        SHOULD_CHECK_OS,
        SDK_STOPPED,
        MISSING_EVENTS,
        MISSING_EVENTS_V2,
        PREVIOUS_ANALYTICS_V2,
        PREVIOUS_DIGITAL_ANALYTICS,
        PREVIOUS_SEND_USER_JOURNEY,
        INIT_CALLBACK_EVENT,
        IS_BLACKBOX_ENABLED,
        CUSTOM_LOCALE,
        OS_LOCALE,
        CUSTOM_APPEARANCE,
        OS_APPEARANCE,
        IS_DEBUG_FORM,
        IS_ON_DESTROY_CALLED,
        BG_STARTED_TIMESTAMP,
        LN_DISPLAYED_IDS,
        LN_DEFERRED_IDS,
        OCQ_USER_ID,
        OCQ_PREVIOUS_USER_ID,
        OCQ_UUID,
        OCQ_UUID_URL,
        C_UUID
    }

    private C2638z3() {
        if (S1.c().b() != null) {
            f25551f = S1.c().b().getSharedPreferences(f25547b, 0);
        }
    }

    private boolean a(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        if (jSONObject2 != null) {
            try {
                if (jSONObject.isNull(str)) {
                    return false;
                }
                if (!str.equals(f25548c) || (!jSONObject.getString(f25548c).equals(f25549d) && !jSONObject2.getString(f25548c).equals(f25549d))) {
                    return jSONObject.getString(str).equals(jSONObject2.getString(str));
                }
                return true;
            } catch (JSONException e10) {
                J1.c(e10.getMessage());
            }
        }
        return false;
    }

    public static C2638z3 b() {
        if (f25550e == null || f25551f == null) {
            f25550e = new C2638z3();
        }
        return f25550e;
    }

    public int a(a aVar, int i10) {
        return d() ? f25551f.getInt(aVar.toString(), i10) : i10;
    }

    public long a(a aVar, long j10) {
        return d() ? f25551f.getLong(aVar.toString(), j10) : j10;
    }

    public String a(a aVar, String str) {
        return d() ? f25551f.getString(aVar.toString(), str) : str;
    }

    public Set<String> a(a aVar, Set<String> set) {
        return d() ? f25551f.getStringSet(aVar.toString(), set) : set;
    }

    public void a() {
        if (d()) {
            f25551f.edit().clear().commit();
        }
    }

    public void a(Context context) {
        if (context == null) {
            return;
        }
        f25551f = context.getSharedPreferences(f25547b, 0);
    }

    public boolean a(a aVar) {
        if (!d()) {
            return false;
        }
        f25551f.edit().remove(aVar.toString()).commit();
        return true;
    }

    public boolean a(a aVar, JSONArray jSONArray) {
        if (!d() || jSONArray == null || jSONArray.length() == 0) {
            return false;
        }
        if (TextUtils.isEmpty(f25551f.getString(aVar.toString(), null))) {
            f25551f.edit().putString(aVar.toString(), jSONArray.toString()).commit();
            return true;
        }
        JSONArray jSONArrayB = b(aVar);
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                if (jSONObject != null) {
                    int i11 = 0;
                    while (true) {
                        if (i11 >= jSONArrayB.length()) {
                            jSONArrayB.put(jSONObject);
                            break;
                        }
                        JSONObject jSONObject2 = jSONArrayB.getJSONObject(i11);
                        if (a(jSONObject, jSONObject2, Constants.NAME) && a(jSONObject, jSONObject2, f25548c)) {
                            jSONArrayB.put(i11, jSONObject);
                            break;
                        }
                        i11++;
                    }
                }
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        }
        f25551f.edit().putString(aVar.toString(), jSONArrayB.toString()).commit();
        return true;
    }

    public boolean a(a aVar, boolean z10) {
        return d() ? f25551f.getBoolean(aVar.toString(), z10) : z10;
    }

    public JSONArray b(a aVar) {
        if (d() && !TextUtils.isEmpty(f25551f.getString(aVar.toString(), null))) {
            try {
                return new JSONArray(f25551f.getString(aVar.toString(), null));
            } catch (JSONException e10) {
                J1.c(e10.getMessage());
            }
        }
        return null;
    }

    public void b(a aVar, int i10) {
        if (d()) {
            f25551f.edit().putInt(aVar.toString(), i10).commit();
        } else {
            this.f25552a.put(aVar, Integer.valueOf(i10));
        }
    }

    public void b(a aVar, long j10) {
        if (d()) {
            f25551f.edit().putLong(aVar.toString(), j10).commit();
        } else {
            this.f25552a.put(aVar, Long.valueOf(j10));
        }
    }

    public void b(a aVar, String str) {
        if (d()) {
            f25551f.edit().putString(aVar.toString(), str).commit();
        } else {
            this.f25552a.put(aVar, str);
        }
    }

    public void b(a aVar, Set<String> set) {
        if (d()) {
            f25551f.edit().putStringSet(aVar.toString(), set).commit();
        } else {
            this.f25552a.put(aVar, set);
        }
    }

    public void b(a aVar, boolean z10) {
        if (d()) {
            f25551f.edit().putBoolean(aVar.toString(), z10).commit();
        } else {
            this.f25552a.put(aVar, Boolean.valueOf(z10));
        }
    }

    public SharedPreferences c() {
        return f25551f;
    }

    public void c(a aVar, String str) {
        if (!d()) {
            this.f25552a.put(aVar, str);
            return;
        }
        HashSet hashSet = new HashSet(f25551f.getStringSet(aVar.toString(), new HashSet()));
        hashSet.add(str);
        f25551f.edit().putStringSet(aVar.toString(), hashSet).commit();
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2533g4
    public void clearAndDisconnect() {
        J1.a(getClass().getSimpleName());
        a();
        f25551f = null;
        f25550e = null;
    }

    public boolean d() {
        return f25551f != null;
    }

    public void e() {
        if (d()) {
            for (Map.Entry<a, Object> entry : this.f25552a.entrySet()) {
                Object value = entry.getValue();
                if (value instanceof String) {
                    b(entry.getKey(), (String) value);
                } else if (value instanceof Boolean) {
                    b(entry.getKey(), ((Boolean) value).booleanValue());
                } else if (value instanceof Long) {
                    b(entry.getKey(), ((Long) value).longValue());
                } else if (value instanceof Integer) {
                    b(entry.getKey(), ((Integer) value).intValue());
                }
            }
        }
    }
}
