package com.facebook.appevents.integrity;

import G4.k;
import G4.s;
import G4.u;
import N1.C0178t;
import N1.w;
import S1.a;
import X2.C;
import android.os.Bundle;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class VVPManager {
    private static final String CONTENTS_KEY = "fb_content";
    private static final String ENABLED_KEY = "enabled";
    private static final String EVENT_NAME_SENTINEL = "1";
    private static final String IN_SCOPE_EVENT_NAMES_KEY = "inScopeEventNames";
    private static final String IS_SHADOW_ENABLED_KEY = "isShadowEnabled";
    private static final String KEY_NEGATIVE_REGEX_KEY = "keyNegativeRegex";
    private static final String KEY_REGEX_KEY = "keyRegex";
    public static final int PLACE_CUSTOM_DATA = 1;
    public static final int PLACE_EVENT_NAME = 3;
    private static final String PLACE_KEY = "place";
    private static final String RULES_KEY = "rules";
    private static final String SANITIZED_VALUE = "_removed_";
    private static final String STANDARD_PARAMS_KEY = "standardParams";
    private static final String VALUE_REGEX_KEY = "valueRegex";
    private static final String VP_RP = "vp_rp";
    private static final String VP_RP_EV = "vp_rp_ev";
    private static final String VVP_IS_APPLIED_KEY = "vvp";
    private static final String VVP_IS_APPLIED_VALUE = "1";
    private static final String VVP_METADATA_KEY = "vvp_md";
    private static volatile VVPConfig config;
    private static boolean enabled;
    public static final VVPManager INSTANCE = new VVPManager();
    private static final Set<String> CONTENT_ID_SANITIZE_KEYS = C.b("fb_content_ids", AppEventsConstants.EVENT_PARAM_CONTENT_ID);

    public static final class CompiledRule {
        private final Pattern keyNegativeRegex;
        private final Pattern keyRegex;
        private final int place;
        private final Pattern valueRegex;

        public CompiledRule(int i5, Pattern pattern, Pattern pattern2, Pattern pattern3) {
            this.place = i5;
            this.keyRegex = pattern;
            this.keyNegativeRegex = pattern2;
            this.valueRegex = pattern3;
        }

        public static /* synthetic */ CompiledRule copy$default(CompiledRule compiledRule, int i5, Pattern pattern, Pattern pattern2, Pattern pattern3, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                i5 = compiledRule.place;
            }
            if ((i6 & 2) != 0) {
                pattern = compiledRule.keyRegex;
            }
            if ((i6 & 4) != 0) {
                pattern2 = compiledRule.keyNegativeRegex;
            }
            if ((i6 & 8) != 0) {
                pattern3 = compiledRule.valueRegex;
            }
            return compiledRule.copy(i5, pattern, pattern2, pattern3);
        }

        public final int component1() {
            return this.place;
        }

        public final Pattern component2() {
            return this.keyRegex;
        }

        public final Pattern component3() {
            return this.keyNegativeRegex;
        }

        public final Pattern component4() {
            return this.valueRegex;
        }

        public final CompiledRule copy(int i5, Pattern pattern, Pattern pattern2, Pattern pattern3) {
            return new CompiledRule(i5, pattern, pattern2, pattern3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CompiledRule)) {
                return false;
            }
            CompiledRule compiledRule = (CompiledRule) obj;
            return this.place == compiledRule.place && l.a(this.keyRegex, compiledRule.keyRegex) && l.a(this.keyNegativeRegex, compiledRule.keyNegativeRegex) && l.a(this.valueRegex, compiledRule.valueRegex);
        }

        public final Pattern getKeyNegativeRegex() {
            return this.keyNegativeRegex;
        }

        public final Pattern getKeyRegex() {
            return this.keyRegex;
        }

        public final int getPlace() {
            return this.place;
        }

        public final Pattern getValueRegex() {
            return this.valueRegex;
        }

        public int hashCode() {
            int hashCode = Integer.hashCode(this.place) * 31;
            Pattern pattern = this.keyRegex;
            int hashCode2 = (hashCode + (pattern == null ? 0 : pattern.hashCode())) * 31;
            Pattern pattern2 = this.keyNegativeRegex;
            int hashCode3 = (hashCode2 + (pattern2 == null ? 0 : pattern2.hashCode())) * 31;
            Pattern pattern3 = this.valueRegex;
            return hashCode3 + (pattern3 != null ? pattern3.hashCode() : 0);
        }

        public String toString() {
            return "CompiledRule(place=" + this.place + ", keyRegex=" + this.keyRegex + ", keyNegativeRegex=" + this.keyNegativeRegex + ", valueRegex=" + this.valueRegex + ')';
        }
    }

    public static final class VVPConfig {
        private final Set<String> inScopeEventNames;
        private final boolean isShadowEnabled;
        private final List<CompiledRule> rules;
        private final Set<String> standardParams;

        public VVPConfig(List<CompiledRule> rules, Set<String> standardParams, Set<String> set, boolean z2) {
            l.f(rules, "rules");
            l.f(standardParams, "standardParams");
            this.rules = rules;
            this.standardParams = standardParams;
            this.inScopeEventNames = set;
            this.isShadowEnabled = z2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ VVPConfig copy$default(VVPConfig vVPConfig, List list, Set set, Set set2, boolean z2, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                list = vVPConfig.rules;
            }
            if ((i5 & 2) != 0) {
                set = vVPConfig.standardParams;
            }
            if ((i5 & 4) != 0) {
                set2 = vVPConfig.inScopeEventNames;
            }
            if ((i5 & 8) != 0) {
                z2 = vVPConfig.isShadowEnabled;
            }
            return vVPConfig.copy(list, set, set2, z2);
        }

        public final List<CompiledRule> component1() {
            return this.rules;
        }

        public final Set<String> component2() {
            return this.standardParams;
        }

        public final Set<String> component3() {
            return this.inScopeEventNames;
        }

        public final boolean component4() {
            return this.isShadowEnabled;
        }

        public final VVPConfig copy(List<CompiledRule> rules, Set<String> standardParams, Set<String> set, boolean z2) {
            l.f(rules, "rules");
            l.f(standardParams, "standardParams");
            return new VVPConfig(rules, standardParams, set, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VVPConfig)) {
                return false;
            }
            VVPConfig vVPConfig = (VVPConfig) obj;
            return l.a(this.rules, vVPConfig.rules) && l.a(this.standardParams, vVPConfig.standardParams) && l.a(this.inScopeEventNames, vVPConfig.inScopeEventNames) && this.isShadowEnabled == vVPConfig.isShadowEnabled;
        }

        public final Set<String> getInScopeEventNames() {
            return this.inScopeEventNames;
        }

        public final List<CompiledRule> getRules() {
            return this.rules;
        }

        public final Set<String> getStandardParams() {
            return this.standardParams;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int hashCode = (this.standardParams.hashCode() + (this.rules.hashCode() * 31)) * 31;
            Set<String> set = this.inScopeEventNames;
            int hashCode2 = (hashCode + (set == null ? 0 : set.hashCode())) * 31;
            boolean z2 = this.isShadowEnabled;
            int i5 = z2;
            if (z2 != 0) {
                i5 = 1;
            }
            return hashCode2 + i5;
        }

        public final boolean isShadowEnabled() {
            return this.isShadowEnabled;
        }

        public String toString() {
            return "VVPConfig(rules=" + this.rules + ", standardParams=" + this.standardParams + ", inScopeEventNames=" + this.inScopeEventNames + ", isShadowEnabled=" + this.isShadowEnabled + ')';
        }
    }

    private VVPManager() {
    }

    public static final void disable() {
        if (a.b(VVPManager.class)) {
            return;
        }
        try {
            enabled = false;
        } catch (Throwable th) {
            a.a(VVPManager.class, th);
        }
    }

    public static final void enable() {
        if (a.b(VVPManager.class)) {
            return;
        }
        try {
            enabled = true;
            INSTANCE.loadConfig$facebook_core_release();
        } catch (Throwable th) {
            a.a(VVPManager.class, th);
        }
    }

    public static final boolean isEnabled() {
        if (a.b(VVPManager.class)) {
            return false;
        }
        try {
            return enabled;
        } catch (Throwable th) {
            a.a(VVPManager.class, th);
            return false;
        }
    }

    private final Pattern optRegex(JSONObject jSONObject, String str) {
        if (a.b(this)) {
            return null;
        }
        try {
            if (jSONObject.has(str) && !jSONObject.isNull(str)) {
                String raw = jSONObject.optString(str, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                l.e(raw, "raw");
                if (raw.length() == 0) {
                    return null;
                }
                try {
                    return Pattern.compile(raw, 2);
                } catch (Exception unused) {
                }
            }
            return null;
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    private final Set<String> parseInScopeEventNames(JSONObject jSONObject) {
        JSONArray optJSONArray;
        if (a.b(this)) {
            return null;
        }
        try {
            if (!jSONObject.has(IN_SCOPE_EVENT_NAMES_KEY) || jSONObject.isNull(IN_SCOPE_EVENT_NAMES_KEY) || (optJSONArray = jSONObject.optJSONArray(IN_SCOPE_EVENT_NAMES_KEY)) == null) {
                return null;
            }
            HashSet hashSet = new HashSet();
            int length = optJSONArray.length();
            for (int i5 = 0; i5 < length; i5++) {
                String s6 = optJSONArray.optString(i5, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                l.e(s6, "s");
                if (s6.length() > 0) {
                    hashSet.add(s6);
                }
            }
            return hashSet;
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    private final List<CompiledRule> parseRules(JSONObject jSONObject) {
        CompiledRule compileRule$facebook_core_release;
        if (a.b(this)) {
            return null;
        }
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray(RULES_KEY);
            if (optJSONArray == null) {
                return s.f1729S;
            }
            ArrayList arrayList = new ArrayList();
            int length = optJSONArray.length();
            for (int i5 = 0; i5 < length; i5++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i5);
                if (optJSONObject != null && (compileRule$facebook_core_release = compileRule$facebook_core_release(optJSONObject)) != null) {
                    arrayList.add(compileRule$facebook_core_release);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    private final Set<String> parseStandardParams(JSONObject jSONObject) {
        if (a.b(this)) {
            return null;
        }
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject(STANDARD_PARAMS_KEY);
            if (optJSONObject == null) {
                return u.f1731S;
            }
            HashSet hashSet = new HashSet();
            Iterator<String> keys = optJSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (optJSONObject.optBoolean(next, false)) {
                    hashSet.add(next);
                }
            }
            return hashSet;
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    public static final void processParametersForVVP(String eventName, Bundle bundle) {
        VVPConfig vVPConfig;
        Matcher matcher;
        String obj;
        Matcher matcher2;
        Matcher matcher3;
        Matcher matcher4;
        if (a.b(VVPManager.class)) {
            return;
        }
        try {
            l.f(eventName, "eventName");
            if (enabled && bundle != null && !bundle.isEmpty() && (vVPConfig = config) != null) {
                Set<String> inScopeEventNames = vVPConfig.getInScopeEventNames();
                if (inScopeEventNames == null || inScopeEventNames.isEmpty() || inScopeEventNames.contains(eventName)) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    boolean z2 = false;
                    for (CompiledRule compiledRule : vVPConfig.getRules()) {
                        int place = compiledRule.getPlace();
                        if (place == 1) {
                            Set<String> keySet = bundle.keySet();
                            l.e(keySet, "parameters.keySet()");
                            for (String str : k.t(keySet)) {
                                Object obj2 = bundle.get(str);
                                if (obj2 != null && (obj = obj2.toString()) != null) {
                                    Pattern keyRegex = compiledRule.getKeyRegex();
                                    boolean find = (keyRegex == null || (matcher4 = keyRegex.matcher(str)) == null) ? true : matcher4.find();
                                    Pattern keyNegativeRegex = compiledRule.getKeyNegativeRegex();
                                    boolean z6 = find && !((keyNegativeRegex == null || (matcher3 = keyNegativeRegex.matcher(str)) == null) ? false : matcher3.find());
                                    Pattern valueRegex = compiledRule.getValueRegex();
                                    boolean find2 = (valueRegex == null || (matcher2 = valueRegex.matcher(obj)) == null) ? true : matcher2.find();
                                    if (z6 && find2) {
                                        linkedHashSet.add(str);
                                        z2 = true;
                                    }
                                }
                            }
                        } else if (place == 3 && compiledRule.getKeyRegex() != null && compiledRule.getKeyRegex().matcher(eventName).find()) {
                            Pattern keyNegativeRegex2 = compiledRule.getKeyNegativeRegex();
                            if (!((keyNegativeRegex2 == null || (matcher = keyNegativeRegex2.matcher(eventName)) == null) ? false : matcher.find())) {
                                linkedHashSet2.add(AppEventsConstants.EVENT_PARAM_VALUE_YES);
                                z2 = true;
                            }
                        }
                    }
                    if (z2) {
                        if (!vVPConfig.isShadowEnabled() && !vVPConfig.getStandardParams().isEmpty()) {
                            Set<String> keySet2 = bundle.keySet();
                            l.e(keySet2, "parameters.keySet()");
                            for (String str2 : k.t(keySet2)) {
                                if (!vVPConfig.getStandardParams().contains(str2)) {
                                    if (CONTENT_ID_SANITIZE_KEYS.contains(str2)) {
                                        bundle.putString(str2, SANITIZED_VALUE);
                                    } else {
                                        bundle.remove(str2);
                                    }
                                }
                            }
                            INSTANCE.scrubIdInContentsArray$facebook_core_release(bundle);
                        }
                        bundle.putString(VVP_IS_APPLIED_KEY, AppEventsConstants.EVENT_PARAM_VALUE_YES);
                        if (linkedHashSet.isEmpty() && linkedHashSet2.isEmpty()) {
                            return;
                        }
                        JSONObject jSONObject = new JSONObject();
                        if (!linkedHashSet.isEmpty()) {
                            jSONObject.put(VP_RP, new JSONArray((Collection) k.t(linkedHashSet)));
                        }
                        if (!linkedHashSet2.isEmpty()) {
                            jSONObject.put(VP_RP_EV, new JSONArray((Collection) k.t(linkedHashSet2)));
                        }
                        bundle.putString(VVP_METADATA_KEY, jSONObject.toString());
                    }
                }
            }
        } catch (Throwable th) {
            a.a(VVPManager.class, th);
        }
    }

    public final void clearForTests$facebook_core_release() {
        if (a.b(this)) {
            return;
        }
        try {
            enabled = false;
            config = null;
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public final CompiledRule compileRule$facebook_core_release(JSONObject ruleObj) {
        if (a.b(this)) {
            return null;
        }
        try {
            l.f(ruleObj, "ruleObj");
            int optInt = ruleObj.optInt(PLACE_KEY, -1);
            if (optInt != 1 && optInt != 3) {
                return null;
            }
            Pattern optRegex = optRegex(ruleObj, KEY_REGEX_KEY);
            Pattern optRegex2 = optRegex(ruleObj, KEY_NEGATIVE_REGEX_KEY);
            Pattern optRegex3 = optRegex(ruleObj, VALUE_REGEX_KEY);
            if (optRegex == null && optRegex3 == null) {
                return null;
            }
            return new CompiledRule(optInt, optRegex, optRegex2, optRegex3);
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    public final VVPConfig getConfig$facebook_core_release() {
        if (a.b(this)) {
            return null;
        }
        try {
            return config;
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    public final void loadConfig$facebook_core_release() {
        if (a.b(this)) {
            return;
        }
        try {
            C0178t k6 = w.k(H1.w.b(), false);
            VVPConfig vVPConfig = null;
            String str = k6 != null ? k6.f2729t : null;
            if (str != null && str.length() != 0) {
                vVPConfig = parseConfig$facebook_core_release(str);
            }
            config = vVPConfig;
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public final VVPConfig parseConfig$facebook_core_release(String jsonStr) {
        if (a.b(this)) {
            return null;
        }
        try {
            l.f(jsonStr, "jsonStr");
            try {
                JSONObject jSONObject = new JSONObject(jsonStr);
                if (!jSONObject.optBoolean("enabled", false)) {
                    return null;
                }
                List<CompiledRule> parseRules = parseRules(jSONObject);
                if (parseRules.isEmpty()) {
                    return null;
                }
                return new VVPConfig(parseRules, parseStandardParams(jSONObject), parseInScopeEventNames(jSONObject), jSONObject.optBoolean(IS_SHADOW_ENABLED_KEY, true));
            } catch (JSONException unused) {
                return null;
            }
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    public final void scrubIdInContentsArray$facebook_core_release(Bundle parameters) {
        if (a.b(this)) {
            return;
        }
        try {
            l.f(parameters, "parameters");
            String string = parameters.getString("fb_content");
            if (string == null) {
                return;
            }
            try {
                JSONArray jSONArray = new JSONArray(string);
                int length = jSONArray.length();
                boolean z2 = false;
                for (int i5 = 0; i5 < length; i5++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i5);
                    if (optJSONObject != null && optJSONObject.has(ViewHierarchyConstants.ID_KEY)) {
                        optJSONObject.put(ViewHierarchyConstants.ID_KEY, SANITIZED_VALUE);
                        z2 = true;
                    }
                }
                if (z2) {
                    parameters.putString("fb_content", jSONArray.toString());
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            a.a(this, th);
        }
    }
}
