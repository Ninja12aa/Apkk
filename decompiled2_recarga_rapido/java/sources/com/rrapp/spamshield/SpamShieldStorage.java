package com.rrapp.spamshield;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SpamShieldStorage.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\u00020\u0001:\u0003$%&B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J(\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\fJ0\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000bJ\u0006\u0010\u001b\u001a\u00020\u0007J\u0016\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000fJ\u0016\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fJ\u0006\u0010 \u001a\u00020\tJ\u0006\u0010!\u001a\u00020\tJ\b\u0010\"\u001a\u0004\u0018\u00010#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/rrapp/spamshield/SpamShieldStorage;", "", "prefs", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "size", "", "setBlocklist", "", "numbers", "", "", "meta", "", "Lcom/rrapp/spamshield/SpamShieldStorage$ReputationMeta;", "isBlocked", "e164", "enqueueBlockedEvent", "phone", "verdict", Constants.ScionAnalytics.PARAM_LABEL, "riskScore", "blockedAtMs", "", "drainPendingEvents", "Lorg/json/JSONObject;", "pendingEventCount", "appendBlocked", "setAuth", "token", "baseUrl", "clearAuth", "clearBlocklist", "getAuth", "Lcom/rrapp/spamshield/SpamShieldStorage$AuthCreds;", "ReputationMeta", "AuthCreds", "Companion", "rrapp-capacitor-spam-shield_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes3.dex */
public final class SpamShieldStorage {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_AUTH_BASE_URL = "auth_base_url_v1";
    private static final String KEY_AUTH_TOKEN = "auth_token_v1";
    private static final String KEY_BLOCKLIST = "blocklist_v1";
    private static final String KEY_BLOCKLIST_META = "blocklist_meta_v1";
    private static final String KEY_PENDING_EVENTS = "pending_blocked_events_v1";
    private static final String PREFS_NAME = "spam_shield_v1";
    private final SharedPreferences prefs;

    public /* synthetic */ SpamShieldStorage(SharedPreferences sharedPreferences, DefaultConstructorMarker defaultConstructorMarker) {
        this(sharedPreferences);
    }

    private SpamShieldStorage(SharedPreferences sharedPreferences) {
        this.prefs = sharedPreferences;
    }

    public final int size() {
        String string = this.prefs.getString(KEY_BLOCKLIST, null);
        if (string == null) {
            return 0;
        }
        try {
            return new JSONArray(string).length();
        } catch (JSONException unused) {
            return 0;
        }
    }

    public final void setBlocklist(List<String> numbers, Map<String, ReputationMeta> meta) {
        Intrinsics.checkNotNullParameter(numbers, "numbers");
        Intrinsics.checkNotNullParameter(meta, "meta");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = numbers.iterator();
        while (it.hasNext()) {
            String normalizeE164 = INSTANCE.normalizeE164((String) it.next());
            if (normalizeE164 != null) {
                arrayList.add(normalizeE164);
            }
        }
        List distinct = CollectionsKt.distinct(arrayList);
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = distinct.iterator();
        while (it2.hasNext()) {
            jSONArray.put((String) it2.next());
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ReputationMeta> entry : meta.entrySet()) {
            String key = entry.getKey();
            ReputationMeta value = entry.getValue();
            String normalizeE1642 = INSTANCE.normalizeE164(key);
            if (normalizeE1642 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("verdict", value.getVerdict());
                Object label = value.getLabel();
                if (label == null) {
                    label = JSONObject.NULL;
                }
                jSONObject2.put(Constants.ScionAnalytics.PARAM_LABEL, label);
                jSONObject2.put("risk_score", value.getRiskScore());
                jSONObject.put(normalizeE1642, jSONObject2);
            }
        }
        this.prefs.edit().putString(KEY_BLOCKLIST, jSONArray.toString()).putString(KEY_BLOCKLIST_META, jSONObject.toString()).apply();
    }

    public final ReputationMeta isBlocked(String e164) {
        Intrinsics.checkNotNullParameter(e164, "e164");
        String string = this.prefs.getString(KEY_BLOCKLIST, null);
        if (string == null) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                if (Intrinsics.areEqual(jSONArray.optString(i), e164)) {
                    String string2 = this.prefs.getString(KEY_BLOCKLIST_META, null);
                    if (string2 == null) {
                        return new ReputationMeta("block", null, 0);
                    }
                    try {
                        JSONObject optJSONObject = new JSONObject(string2).optJSONObject(e164);
                        if (optJSONObject == null) {
                            return new ReputationMeta("block", null, 0);
                        }
                        String optString = optJSONObject.optString("verdict", "block");
                        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
                        return new ReputationMeta(optString, optJSONObject.isNull(Constants.ScionAnalytics.PARAM_LABEL) ? null : optJSONObject.optString(Constants.ScionAnalytics.PARAM_LABEL, ""), optJSONObject.optInt("risk_score", 0));
                    } catch (JSONException unused) {
                        return new ReputationMeta("block", null, 0);
                    }
                }
            }
        } catch (JSONException unused2) {
        }
        return null;
    }

    public final void enqueueBlockedEvent(String phone, String verdict, String label, int riskScore, long blockedAtMs) {
        JSONArray jSONArray;
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(verdict, "verdict");
        String string = this.prefs.getString(KEY_PENDING_EVENTS, null);
        try {
            jSONArray = string != null ? new JSONArray(string) : new JSONArray();
        } catch (JSONException unused) {
            jSONArray = new JSONArray();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("phone", phone);
        jSONObject.put("verdict", verdict);
        if (label != null) {
            jSONObject.put(Constants.ScionAnalytics.PARAM_LABEL, label);
        }
        jSONObject.put("risk_score", riskScore);
        jSONObject.put("blocked_at_ms", blockedAtMs);
        jSONArray.put(jSONObject);
        this.prefs.edit().putString(KEY_PENDING_EVENTS, jSONArray.toString()).apply();
    }

    public final List<JSONObject> drainPendingEvents() {
        String string = this.prefs.getString(KEY_PENDING_EVENTS, null);
        if (string == null) {
            return CollectionsKt.emptyList();
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(optJSONObject);
                }
            }
            this.prefs.edit().remove(KEY_PENDING_EVENTS).apply();
            return arrayList;
        } catch (JSONException unused) {
            return CollectionsKt.emptyList();
        }
    }

    public final int pendingEventCount() {
        String string = this.prefs.getString(KEY_PENDING_EVENTS, null);
        if (string == null) {
            return 0;
        }
        try {
            return new JSONArray(string).length();
        } catch (JSONException unused) {
            return 0;
        }
    }

    public final synchronized void appendBlocked(String e164, ReputationMeta meta) {
        JSONArray jSONArray;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(e164, "e164");
        Intrinsics.checkNotNullParameter(meta, "meta");
        String normalizeE164 = INSTANCE.normalizeE164(e164);
        if (normalizeE164 == null) {
            return;
        }
        String string = this.prefs.getString(KEY_BLOCKLIST, null);
        try {
            jSONArray = string != null ? new JSONArray(string) : new JSONArray();
        } catch (JSONException unused) {
            jSONArray = new JSONArray();
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            if (Intrinsics.areEqual(jSONArray.optString(i), normalizeE164)) {
                return;
            }
        }
        jSONArray.put(normalizeE164);
        String string2 = this.prefs.getString(KEY_BLOCKLIST_META, null);
        try {
            jSONObject = string2 != null ? new JSONObject(string2) : new JSONObject();
        } catch (JSONException unused2) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("verdict", meta.getVerdict());
        Object label = meta.getLabel();
        if (label == null) {
            label = JSONObject.NULL;
        }
        jSONObject2.put(Constants.ScionAnalytics.PARAM_LABEL, label);
        jSONObject2.put("risk_score", meta.getRiskScore());
        jSONObject.put(normalizeE164, jSONObject2);
        this.prefs.edit().putString(KEY_BLOCKLIST, jSONArray.toString()).putString(KEY_BLOCKLIST_META, jSONObject.toString()).apply();
    }

    public final void setAuth(String token, String baseUrl) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        this.prefs.edit().putString(KEY_AUTH_TOKEN, token).putString(KEY_AUTH_BASE_URL, baseUrl).apply();
    }

    public final void clearAuth() {
        this.prefs.edit().remove(KEY_AUTH_TOKEN).remove(KEY_AUTH_BASE_URL).apply();
    }

    public final void clearBlocklist() {
        this.prefs.edit().remove(KEY_BLOCKLIST).remove(KEY_BLOCKLIST_META).apply();
    }

    public final AuthCreds getAuth() {
        String string;
        String string2 = this.prefs.getString(KEY_AUTH_TOKEN, null);
        if (string2 == null || (string = this.prefs.getString(KEY_AUTH_BASE_URL, null)) == null || string2.length() == 0 || string.length() == 0) {
            return null;
        }
        return new AuthCreds(string2, string);
    }

    /* compiled from: SpamShieldStorage.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/rrapp/spamshield/SpamShieldStorage$ReputationMeta;", "", "verdict", "", Constants.ScionAnalytics.PARAM_LABEL, "riskScore", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getVerdict", "()Ljava/lang/String;", "getLabel", "getRiskScore", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "rrapp-capacitor-spam-shield_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes3.dex */
    public static final /* data */ class ReputationMeta {
        private final String label;
        private final int riskScore;
        private final String verdict;

        public static /* synthetic */ ReputationMeta copy$default(ReputationMeta reputationMeta, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = reputationMeta.verdict;
            }
            if ((i2 & 2) != 0) {
                str2 = reputationMeta.label;
            }
            if ((i2 & 4) != 0) {
                i = reputationMeta.riskScore;
            }
            return reputationMeta.copy(str, str2, i);
        }

        /* renamed from: component1, reason: from getter */
        public final String getVerdict() {
            return this.verdict;
        }

        /* renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component3, reason: from getter */
        public final int getRiskScore() {
            return this.riskScore;
        }

        public final ReputationMeta copy(String verdict, String label, int riskScore) {
            Intrinsics.checkNotNullParameter(verdict, "verdict");
            return new ReputationMeta(verdict, label, riskScore);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReputationMeta)) {
                return false;
            }
            ReputationMeta reputationMeta = (ReputationMeta) other;
            return Intrinsics.areEqual(this.verdict, reputationMeta.verdict) && Intrinsics.areEqual(this.label, reputationMeta.label) && this.riskScore == reputationMeta.riskScore;
        }

        public int hashCode() {
            int hashCode = this.verdict.hashCode() * 31;
            String str = this.label;
            return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.riskScore;
        }

        public String toString() {
            return "ReputationMeta(verdict=" + this.verdict + ", label=" + this.label + ", riskScore=" + this.riskScore + ")";
        }

        public ReputationMeta(String verdict, String str, int i) {
            Intrinsics.checkNotNullParameter(verdict, "verdict");
            this.verdict = verdict;
            this.label = str;
            this.riskScore = i;
        }

        public final String getVerdict() {
            return this.verdict;
        }

        public final String getLabel() {
            return this.label;
        }

        public final int getRiskScore() {
            return this.riskScore;
        }
    }

    /* compiled from: SpamShieldStorage.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/rrapp/spamshield/SpamShieldStorage$AuthCreds;", "", "token", "", "baseUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getToken", "()Ljava/lang/String;", "getBaseUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "rrapp-capacitor-spam-shield_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes3.dex */
    public static final /* data */ class AuthCreds {
        private final String baseUrl;
        private final String token;

        public static /* synthetic */ AuthCreds copy$default(AuthCreds authCreds, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = authCreds.token;
            }
            if ((i & 2) != 0) {
                str2 = authCreds.baseUrl;
            }
            return authCreds.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        /* renamed from: component2, reason: from getter */
        public final String getBaseUrl() {
            return this.baseUrl;
        }

        public final AuthCreds copy(String token, String baseUrl) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            return new AuthCreds(token, baseUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AuthCreds)) {
                return false;
            }
            AuthCreds authCreds = (AuthCreds) other;
            return Intrinsics.areEqual(this.token, authCreds.token) && Intrinsics.areEqual(this.baseUrl, authCreds.baseUrl);
        }

        public int hashCode() {
            return (this.token.hashCode() * 31) + this.baseUrl.hashCode();
        }

        public String toString() {
            return "AuthCreds(token=" + this.token + ", baseUrl=" + this.baseUrl + ")";
        }

        public AuthCreds(String token, String baseUrl) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            this.token = token;
            this.baseUrl = baseUrl;
        }

        public final String getBaseUrl() {
            return this.baseUrl;
        }

        public final String getToken() {
            return this.token;
        }
    }

    /* compiled from: SpamShieldStorage.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/rrapp/spamshield/SpamShieldStorage$Companion;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_BLOCKLIST", "KEY_BLOCKLIST_META", "KEY_PENDING_EVENTS", "KEY_AUTH_TOKEN", "KEY_AUTH_BASE_URL", "get", "Lcom/rrapp/spamshield/SpamShieldStorage;", "context", "Landroid/content/Context;", "normalizeE164", "raw", "rrapp-capacitor-spam-shield_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SpamShieldStorage get(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(SpamShieldStorage.PREFS_NAME, 0);
            Intrinsics.checkNotNull(sharedPreferences);
            return new SpamShieldStorage(sharedPreferences, null);
        }

        public final String normalizeE164(String raw) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            String str = raw;
            StringBuilder sb = new StringBuilder();
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (Character.isDigit(charAt)) {
                    sb.append(charAt);
                }
            }
            String sb2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
            if (sb2.length() == 0) {
                return null;
            }
            return "+" + sb2;
        }
    }
}
