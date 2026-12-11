package com.facebook.appevents.integrity;

import N1.C0178t;
import N1.K;
import N1.w;
import S1.a;
import android.os.Bundle;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class StdParamsEnforcementManager {
    private static boolean enabled;
    public static final StdParamsEnforcementManager INSTANCE = new StdParamsEnforcementManager();
    private static Map<String, HashSet<String>> regexRestrictionsConfig = new HashMap();
    private static Map<String, HashSet<String>> enumRestrictionsConfig = new HashMap();

    private StdParamsEnforcementManager() {
    }

    private final void configureSchemaRestrictions(JSONArray jSONArray) {
        if (a.b(this) || jSONArray == null) {
            return;
        }
        try {
            if (enabled) {
                return;
            }
            int length = jSONArray.length();
            for (int i5 = 0; i5 < length; i5++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i5);
                String key = jSONObject.getString(Constants.KEY);
                if (key != null && key.length() != 0) {
                    try {
                        JSONArray jSONArray2 = jSONObject.getJSONArray("value");
                        int length2 = jSONArray2.length();
                        for (int i6 = 0; i6 < length2; i6++) {
                            boolean z2 = jSONArray2.getJSONObject(i6).getBoolean("require_exact_match");
                            HashSet<String> loadSet = loadSet(jSONArray2.getJSONObject(i6).getJSONArray("potential_matches"));
                            if (z2) {
                                Map<String, HashSet<String>> map = enumRestrictionsConfig;
                                l.e(key, "key");
                                HashSet<String> hashSet = enumRestrictionsConfig.get(key);
                                if (hashSet != null) {
                                    hashSet.addAll(loadSet);
                                    loadSet = hashSet;
                                }
                                map.put(key, loadSet);
                            } else {
                                Map<String, HashSet<String>> map2 = regexRestrictionsConfig;
                                l.e(key, "key");
                                HashSet<String> hashSet2 = regexRestrictionsConfig.get(key);
                                if (hashSet2 != null) {
                                    hashSet2.addAll(loadSet);
                                    loadSet = hashSet2;
                                }
                                map2.put(key, loadSet);
                            }
                        }
                    } catch (Exception unused) {
                        enumRestrictionsConfig.remove(key);
                        regexRestrictionsConfig.remove(key);
                    }
                }
            }
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public static final void disable() {
        if (a.b(StdParamsEnforcementManager.class)) {
            return;
        }
        try {
            enabled = false;
            regexRestrictionsConfig = new HashMap();
            enumRestrictionsConfig = new HashMap();
        } catch (Throwable th) {
            a.a(StdParamsEnforcementManager.class, th);
        }
    }

    public static final void enable() {
        boolean z2;
        if (a.b(StdParamsEnforcementManager.class)) {
            return;
        }
        try {
            if (enabled) {
                return;
            }
            INSTANCE.loadConfigs();
            if (regexRestrictionsConfig.isEmpty() && enumRestrictionsConfig.isEmpty()) {
                z2 = false;
                enabled = z2;
            }
            z2 = true;
            enabled = z2;
        } catch (Throwable th) {
            a.a(StdParamsEnforcementManager.class, th);
        }
    }

    private final boolean isAnyEnumMatched(String str, Set<String> set) {
        if (!a.b(this) && set != null) {
            try {
                if (set.isEmpty()) {
                    return false;
                }
                for (String str2 : set) {
                    Locale locale = Locale.ROOT;
                    String lowerCase = str2.toLowerCase(locale);
                    l.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    String lowerCase2 = str.toLowerCase(locale);
                    l.e(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    if (lowerCase.equals(lowerCase2)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                a.a(this, th);
            }
        }
        return false;
    }

    private final boolean isAnyRegexMatched(String input, Set<String> set) {
        if (!a.b(this) && set != null) {
            try {
                if (set.isEmpty()) {
                    return false;
                }
                for (String pattern : set) {
                    l.f(pattern, "pattern");
                    Pattern compile = Pattern.compile(pattern);
                    l.e(compile, "compile(...)");
                    l.f(input, "input");
                    if (compile.matcher(input).matches()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                a.a(this, th);
            }
        }
        return false;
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
            configureSchemaRestrictions(k6.f2727r);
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

    public static final void processFilterParamSchemaBlocking(Bundle bundle) {
        if (a.b(StdParamsEnforcementManager.class)) {
            return;
        }
        try {
            if (enabled && bundle != null) {
                ArrayList arrayList = new ArrayList();
                for (String key : bundle.keySet()) {
                    String valueOf = String.valueOf(bundle.get(key));
                    boolean z2 = regexRestrictionsConfig.get(key) != null;
                    boolean z6 = enumRestrictionsConfig.get(key) != null;
                    if (z2 || z6) {
                        StdParamsEnforcementManager stdParamsEnforcementManager = INSTANCE;
                        boolean isAnyRegexMatched = stdParamsEnforcementManager.isAnyRegexMatched(valueOf, regexRestrictionsConfig.get(key));
                        boolean isAnyEnumMatched = stdParamsEnforcementManager.isAnyEnumMatched(valueOf, enumRestrictionsConfig.get(key));
                        if (!isAnyRegexMatched && !isAnyEnumMatched) {
                            l.e(key, "key");
                            arrayList.add(key);
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    bundle.remove((String) it.next());
                }
            }
        } catch (Throwable th) {
            a.a(StdParamsEnforcementManager.class, th);
        }
    }
}
