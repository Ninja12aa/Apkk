package com.facebook.appevents.aam;

import S1.a;
import a5.o;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class MetadataRule {
    private static final String FIELD_K = "k";
    private static final String FIELD_K_DELIMITER = ",";
    private static final String FIELD_V = "v";
    private final List<String> keyRules;
    private final String name;
    private final String valRule;
    public static final Companion Companion = new Companion(null);
    private static final Set<MetadataRule> rules = new CopyOnWriteArraySet();

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final void constructRules(JSONObject jSONObject) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                JSONObject optJSONObject = jSONObject.optJSONObject(key);
                if (optJSONObject != null) {
                    String k6 = optJSONObject.optString(MetadataRule.FIELD_K);
                    String v3 = optJSONObject.optString(MetadataRule.FIELD_V);
                    l.e(k6, "k");
                    if (k6.length() != 0) {
                        Set access$getRules$cp = MetadataRule.access$getRules$cp();
                        l.e(key, "key");
                        List m6 = o.m(k6, new String[]{MetadataRule.FIELD_K_DELIMITER}, 0, 6);
                        l.e(v3, "v");
                        access$getRules$cp.add(new MetadataRule(key, m6, v3, null));
                    }
                }
            }
        }

        public final Set<String> getEnabledRuleNames() {
            HashSet hashSet = new HashSet();
            Iterator it = MetadataRule.access$getRules$cp().iterator();
            while (it.hasNext()) {
                hashSet.add(((MetadataRule) it.next()).getName());
            }
            return hashSet;
        }

        public final Set<MetadataRule> getRules() {
            return new HashSet(MetadataRule.access$getRules$cp());
        }

        public final void updateRules(String rulesFromServer) {
            l.f(rulesFromServer, "rulesFromServer");
            try {
                MetadataRule.access$getRules$cp().clear();
                constructRules(new JSONObject(rulesFromServer));
            } catch (JSONException unused) {
            }
        }

        private Companion() {
        }
    }

    public /* synthetic */ MetadataRule(String str, List list, String str2, f fVar) {
        this(str, list, str2);
    }

    public static final /* synthetic */ Set access$getRules$cp() {
        if (a.b(MetadataRule.class)) {
            return null;
        }
        try {
            return rules;
        } catch (Throwable th) {
            a.a(MetadataRule.class, th);
            return null;
        }
    }

    public static final Set<String> getEnabledRuleNames() {
        if (a.b(MetadataRule.class)) {
            return null;
        }
        try {
            return Companion.getEnabledRuleNames();
        } catch (Throwable th) {
            a.a(MetadataRule.class, th);
            return null;
        }
    }

    public static final Set<MetadataRule> getRules() {
        if (a.b(MetadataRule.class)) {
            return null;
        }
        try {
            return Companion.getRules();
        } catch (Throwable th) {
            a.a(MetadataRule.class, th);
            return null;
        }
    }

    public static final void updateRules(String str) {
        if (a.b(MetadataRule.class)) {
            return;
        }
        try {
            Companion.updateRules(str);
        } catch (Throwable th) {
            a.a(MetadataRule.class, th);
        }
    }

    public final List<String> getKeyRules() {
        if (a.b(this)) {
            return null;
        }
        try {
            return new ArrayList(this.keyRules);
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    public final String getName() {
        if (a.b(this)) {
            return null;
        }
        try {
            return this.name;
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    public final String getValRule() {
        if (a.b(this)) {
            return null;
        }
        try {
            return this.valRule;
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    private MetadataRule(String str, List<String> list, String str2) {
        this.name = str;
        this.valRule = str2;
        this.keyRules = list;
    }
}
