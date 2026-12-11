package com.facebook.appevents.integrity;

import N1.C0178t;
import N1.K;
import N1.w;
import S1.a;
import android.os.Bundle;
import java.util.HashSet;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final class BannedParamManager {
    private static final String BANNED_PARAMS_KEY = "_bannedParams";
    public static final BannedParamManager INSTANCE = new BannedParamManager();
    private static HashSet<String> bannedParamsConfig = new HashSet<>();
    private static boolean enabled;

    private BannedParamManager() {
    }

    public static final void disable() {
        if (a.b(BannedParamManager.class)) {
            return;
        }
        try {
            enabled = false;
            bannedParamsConfig = new HashSet<>();
        } catch (Throwable th) {
            a.a(BannedParamManager.class, th);
        }
    }

    public static final void enable() {
        if (a.b(BannedParamManager.class)) {
            return;
        }
        try {
            if (enabled) {
                return;
            }
            INSTANCE.loadConfigs();
            enabled = !bannedParamsConfig.isEmpty();
        } catch (Throwable th) {
            a.a(BannedParamManager.class, th);
        }
    }

    private final void loadConfigs() {
        if (a.b(this)) {
            return;
        }
        try {
            C0178t k6 = w.k(H1.w.b(), false);
            if (k6 == null) {
                return;
            }
            bannedParamsConfig = loadSet(k6.f2728s);
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    private final HashSet<String> loadSet(JSONArray jSONArray) {
        try {
            if (a.b(this)) {
                return null;
            }
            try {
                HashSet<String> e6 = K.e(jSONArray);
                return e6 == null ? new HashSet<>() : e6;
            } catch (Exception unused) {
                return new HashSet<>();
            }
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    public static final void processFilterBannedParams(Bundle bundle) {
        if (a.b(BannedParamManager.class)) {
            return;
        }
        try {
            if (enabled && bundle != null) {
                JSONArray jSONArray = new JSONArray();
                for (String str : bannedParamsConfig) {
                    if (bundle.containsKey(str)) {
                        bundle.remove(str);
                        jSONArray.put(str);
                    }
                }
                if (jSONArray.length() > 0) {
                    bundle.putString(BANNED_PARAMS_KEY, jSONArray.toString());
                }
            }
        } catch (Throwable th) {
            a.a(BannedParamManager.class, th);
        }
    }
}
