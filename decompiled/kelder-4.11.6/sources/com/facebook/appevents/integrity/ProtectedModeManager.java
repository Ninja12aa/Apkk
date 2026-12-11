package com.facebook.appevents.integrity;

import F4.d;
import N1.C0178t;
import N1.w;
import S1.a;
import X2.AbstractC0317s;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ProtectedModeManager {
    private static final String PROTECTED_MODE_IS_APPLIED_KEY = "pm";
    private static final String PROTECTED_MODE_IS_APPLIED_VALUE = "1";
    private static final String PROTECTED_MODE_METADATA_KEY = "pm_metadata";
    private static boolean enabled;
    private static HashSet<String> standardParams;
    public static final ProtectedModeManager INSTANCE = new ProtectedModeManager();
    private static final d defaultStandardParameterNames$delegate = AbstractC0317s.b(ProtectedModeManager$defaultStandardParameterNames$2.INSTANCE);

    private ProtectedModeManager() {
    }

    private final HashSet<String> convertJSONArrayToHashSet(JSONArray jSONArray) {
        if (!a.b(this) && jSONArray != null) {
            try {
                if (jSONArray.length() != 0) {
                    HashSet<String> hashSet = new HashSet<>();
                    int length = jSONArray.length();
                    for (int i5 = 0; i5 < length; i5++) {
                        String string = jSONArray.getString(i5);
                        l.e(string, "jsonArray.getString(i)");
                        hashSet.add(string);
                    }
                    return hashSet;
                }
            } catch (Throwable th) {
                a.a(this, th);
            }
        }
        return null;
    }

    public static final void disable() {
        if (a.b(ProtectedModeManager.class)) {
            return;
        }
        try {
            enabled = false;
        } catch (Throwable th) {
            a.a(ProtectedModeManager.class, th);
        }
    }

    public static final void enable() {
        if (a.b(ProtectedModeManager.class)) {
            return;
        }
        try {
            enabled = true;
            INSTANCE.loadStandardParams();
        } catch (Throwable th) {
            a.a(ProtectedModeManager.class, th);
        }
    }

    public static final boolean isEnabled() {
        if (a.b(ProtectedModeManager.class)) {
            return false;
        }
        try {
            return enabled;
        } catch (Throwable th) {
            a.a(ProtectedModeManager.class, th);
            return false;
        }
    }

    private final void loadStandardParams() {
        if (a.b(this)) {
            return;
        }
        try {
            C0178t k6 = w.k(H1.w.b(), false);
            if (k6 == null) {
                return;
            }
            HashSet<String> convertJSONArrayToHashSet = convertJSONArrayToHashSet(k6.f2722m);
            if (convertJSONArrayToHashSet == null) {
                convertJSONArrayToHashSet = getDefaultStandardParameterNames();
            }
            standardParams = convertJSONArrayToHashSet;
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public static final void processParametersForProtectedMode(Bundle bundle) {
        if (a.b(ProtectedModeManager.class)) {
            return;
        }
        try {
            if (enabled && bundle != null && !bundle.isEmpty() && standardParams != null) {
                ArrayList<String> arrayList = new ArrayList();
                Set<String> keySet = bundle.keySet();
                l.e(keySet, "parameters.keySet()");
                for (String param : keySet) {
                    HashSet<String> hashSet = standardParams;
                    l.c(hashSet);
                    if (!hashSet.contains(param)) {
                        l.e(param, "param");
                        arrayList.add(param);
                    }
                }
                boolean z2 = false;
                for (String str : arrayList) {
                    if (bundle.containsKey(str)) {
                        bundle.remove(str);
                        z2 = true;
                    }
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cd", z2);
                bundle.putString(PROTECTED_MODE_METADATA_KEY, jSONObject.toString());
                bundle.putString(PROTECTED_MODE_IS_APPLIED_KEY, "1");
            }
        } catch (Throwable th) {
            a.a(ProtectedModeManager.class, th);
        }
    }

    public final HashSet<String> getDefaultStandardParameterNames() {
        if (a.b(this)) {
            return null;
        }
        try {
            return (HashSet) defaultStandardParameterNames$delegate.getValue();
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    public final boolean protectedModeIsApplied(Bundle bundle) {
        if (a.b(this) || bundle == null) {
            return false;
        }
        try {
            if (bundle.containsKey(PROTECTED_MODE_IS_APPLIED_KEY)) {
                if (l.a(bundle.get(PROTECTED_MODE_IS_APPLIED_KEY), "1")) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            a.a(this, th);
            return false;
        }
    }
}
