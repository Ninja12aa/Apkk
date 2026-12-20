package com.medallia.digital.mobilesdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class c7<T> implements l8 {

    /* renamed from: b, reason: collision with root package name */
    private static final String f23161b = "com.medallia.digital.sharedpreference.SHARED_PREFS_KEY";

    /* renamed from: c, reason: collision with root package name */
    public static final String f23162c = "customParameterType";

    /* renamed from: d, reason: collision with root package name */
    public static final String f23163d = "TypeNull";

    /* renamed from: e, reason: collision with root package name */
    private static c7 f23164e;

    /* renamed from: f, reason: collision with root package name */
    private static SharedPreferences f23165f;

    /* renamed from: a, reason: collision with root package name */
    private final HashMap<a, Object> f23166a = new HashMap<>();

    protected enum a {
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
        NALA,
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

    private c7() {
        if (g4.c().b() != null) {
            f23165f = g4.c().b().getSharedPreferences(f23161b, 0);
        }
    }

    protected static c7 b() {
        if (f23164e == null || f23165f == null) {
            f23164e = new c7();
        }
        return f23164e;
    }

    protected int a(a aVar, int i10) {
        return d() ? f23165f.getInt(aVar.toString(), i10) : i10;
    }

    protected SharedPreferences c() {
        return f23165f;
    }

    @Override // com.medallia.digital.mobilesdk.l8
    public void clearAndDisconnect() {
        z3.a(getClass().getSimpleName());
        a();
        f23165f = null;
        f23164e = null;
    }

    protected boolean d() {
        return f23165f != null;
    }

    protected void e() {
        a key;
        long longValue;
        if (d()) {
            for (Map.Entry<a, Object> entry : this.f23166a.entrySet()) {
                Object value = entry.getValue();
                if (value instanceof String) {
                    b(entry.getKey(), (String) value);
                } else if (value instanceof Boolean) {
                    b(entry.getKey(), ((Boolean) value).booleanValue());
                } else {
                    if (value instanceof Long) {
                        key = entry.getKey();
                        longValue = ((Long) value).longValue();
                    } else if (value instanceof Integer) {
                        key = entry.getKey();
                        longValue = ((Integer) value).intValue();
                    }
                    b(key, longValue);
                }
            }
        }
    }

    protected long a(a aVar, long j10) {
        return d() ? f23165f.getLong(aVar.toString(), j10) : j10;
    }

    protected JSONArray b(a aVar) {
        if (d() && !TextUtils.isEmpty(f23165f.getString(aVar.toString(), null))) {
            try {
                return new JSONArray(f23165f.getString(aVar.toString(), null));
            } catch (JSONException e10) {
                z3.c(e10.getMessage());
            }
        }
        return null;
    }

    protected void c(a aVar, String str) {
        if (!d()) {
            this.f23166a.put(aVar, str);
            return;
        }
        Set<String> stringSet = f23165f.getStringSet(aVar.toString(), new HashSet());
        stringSet.add(str);
        f23165f.edit().putStringSet(aVar.toString(), stringSet).commit();
    }

    protected String a(a aVar, String str) {
        return d() ? f23165f.getString(aVar.toString(), str) : str;
    }

    protected void b(a aVar, int i10) {
        if (d()) {
            f23165f.edit().putInt(aVar.toString(), i10).commit();
        } else {
            this.f23166a.put(aVar, Integer.valueOf(i10));
        }
    }

    protected Set<String> a(a aVar, Set<String> set) {
        return d() ? f23165f.getStringSet(aVar.toString(), set) : set;
    }

    protected void b(a aVar, long j10) {
        if (d()) {
            f23165f.edit().putLong(aVar.toString(), j10).commit();
        } else {
            this.f23166a.put(aVar, Long.valueOf(j10));
        }
    }

    protected void a() {
        if (d()) {
            f23165f.edit().clear().commit();
        }
    }

    protected void b(a aVar, String str) {
        if (d()) {
            f23165f.edit().putString(aVar.toString(), str).commit();
        } else {
            this.f23166a.put(aVar, str);
        }
    }

    protected void a(Context context) {
        if (context == null) {
            return;
        }
        f23165f = context.getSharedPreferences(f23161b, 0);
    }

    protected void b(a aVar, Set<String> set) {
        if (d()) {
            f23165f.edit().putStringSet(aVar.toString(), set).commit();
        } else {
            this.f23166a.put(aVar, set);
        }
    }

    protected boolean a(a aVar) {
        if (!d()) {
            return false;
        }
        f23165f.edit().remove(aVar.toString()).commit();
        return true;
    }

    protected void b(a aVar, boolean z10) {
        if (d()) {
            f23165f.edit().putBoolean(aVar.toString(), z10).commit();
        } else {
            this.f23166a.put(aVar, Boolean.valueOf(z10));
        }
    }

    protected boolean a(a aVar, JSONArray jSONArray) {
        SharedPreferences.Editor putString;
        if (!d() || jSONArray == null || jSONArray.length() == 0) {
            return false;
        }
        if (TextUtils.isEmpty(f23165f.getString(aVar.toString(), null))) {
            putString = f23165f.edit().putString(aVar.toString(), jSONArray.toString());
        } else {
            JSONArray b10 = b(aVar);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i10);
                    if (jSONObject != null) {
                        int i11 = 0;
                        while (true) {
                            if (i11 >= b10.length()) {
                                b10.put(jSONObject);
                                break;
                            }
                            JSONObject jSONObject2 = b10.getJSONObject(i11);
                            if (a(jSONObject, jSONObject2, AppMeasurementSdk.ConditionalUserProperty.NAME) && a(jSONObject, jSONObject2, f23162c)) {
                                b10.put(i11, jSONObject);
                                break;
                            }
                            i11++;
                        }
                    }
                } catch (Exception e10) {
                    z3.c(e10.getMessage());
                }
            }
            putString = f23165f.edit().putString(aVar.toString(), b10.toString());
        }
        putString.commit();
        return true;
    }

    protected boolean a(a aVar, boolean z10) {
        return d() ? f23165f.getBoolean(aVar.toString(), z10) : z10;
    }

    private boolean a(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        if (jSONObject2 != null) {
            try {
                if (jSONObject.isNull(str)) {
                    return false;
                }
                if (!str.equals(f23162c) || (!jSONObject.getString(f23162c).equals(f23163d) && !jSONObject2.getString(f23162c).equals(f23163d))) {
                    return jSONObject.getString(str).equals(jSONObject2.getString(str));
                }
                return true;
            } catch (JSONException e10) {
                z3.c(e10.getMessage());
            }
        }
        return false;
    }
}
