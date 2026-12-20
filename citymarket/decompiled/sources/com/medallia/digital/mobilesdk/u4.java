package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class u4 {

    /* renamed from: a, reason: collision with root package name */
    private s4 f24462a;

    /* renamed from: b, reason: collision with root package name */
    private s4 f24463b;

    /* renamed from: c, reason: collision with root package name */
    private s4 f24464c;

    /* renamed from: d, reason: collision with root package name */
    private s4 f24465d;

    /* renamed from: e, reason: collision with root package name */
    private s4 f24466e;

    /* renamed from: f, reason: collision with root package name */
    private s4 f24467f;

    /* renamed from: g, reason: collision with root package name */
    private s4 f24468g;

    u4(s4 s4Var) {
        this.f24462a = s4Var;
        this.f24463b = s4Var;
        this.f24464c = s4Var;
        this.f24465d = s4Var;
        this.f24466e = s4Var;
        this.f24467f = s4Var;
        this.f24468g = s4Var;
    }

    protected s4 a() {
        return this.f24462a;
    }

    protected s4 b() {
        return this.f24465d;
    }

    protected s4 c() {
        return this.f24463b;
    }

    protected s4 d() {
        return this.f24464c;
    }

    protected s4 e() {
        return this.f24468g;
    }

    protected s4 f() {
        return this.f24467f;
    }

    protected s4 g() {
        return this.f24466e;
    }

    protected String h() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("{\"accessTokenRequestConfig\":");
            s4 s4Var = this.f24462a;
            String str = com.google.maps.android.BuildConfig.TRAVIS;
            sb2.append(s4Var == null ? com.google.maps.android.BuildConfig.TRAVIS : s4Var.b());
            sb2.append(",\"configurationRequestConfig\":");
            s4 s4Var2 = this.f24463b;
            sb2.append(s4Var2 == null ? com.google.maps.android.BuildConfig.TRAVIS : s4Var2.b());
            sb2.append(",\"feedbackRequestConfig\":");
            s4 s4Var3 = this.f24464c;
            sb2.append(s4Var3 == null ? com.google.maps.android.BuildConfig.TRAVIS : s4Var3.b());
            sb2.append(",\"analyticsRequestConfig\":");
            s4 s4Var4 = this.f24465d;
            sb2.append(s4Var4 == null ? com.google.maps.android.BuildConfig.TRAVIS : s4Var4.b());
            sb2.append(",\"resourcesRequestConfig\":");
            s4 s4Var5 = this.f24466e;
            sb2.append(s4Var5 == null ? com.google.maps.android.BuildConfig.TRAVIS : s4Var5.b());
            sb2.append(",\"ocqRequestConfig\":");
            s4 s4Var6 = this.f24467f;
            sb2.append(s4Var6 == null ? com.google.maps.android.BuildConfig.TRAVIS : s4Var6.b());
            sb2.append(",\"mediaCaptureRequestConfig\":");
            s4 s4Var7 = this.f24468g;
            if (s4Var7 != null) {
                str = s4Var7.b();
            }
            sb2.append(str);
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    u4(JSONObject jSONObject) {
        try {
            if (jSONObject.has("accessTokenRequestConfig") && !jSONObject.isNull("accessTokenRequestConfig")) {
                this.f24462a = new s4(jSONObject.getJSONObject("accessTokenRequestConfig"));
            }
            if (jSONObject.has("configurationRequestConfig") && !jSONObject.isNull("configurationRequestConfig")) {
                this.f24463b = new s4(jSONObject.getJSONObject("configurationRequestConfig"));
            }
            if (jSONObject.has("feedbackRequestConfig") && !jSONObject.isNull("feedbackRequestConfig")) {
                this.f24464c = new s4(jSONObject.getJSONObject("feedbackRequestConfig"));
            }
            if (jSONObject.has("analyticsRequestConfig") && !jSONObject.isNull("analyticsRequestConfig")) {
                this.f24465d = new s4(jSONObject.getJSONObject("analyticsRequestConfig"));
            }
            if (jSONObject.has("ocqRequestConfig") && !jSONObject.isNull("ocqRequestConfig")) {
                this.f24467f = new s4(jSONObject.getJSONObject("ocqRequestConfig"));
            }
            if (jSONObject.has("mediaCaptureRequestConfig") && !jSONObject.isNull("mediaCaptureRequestConfig")) {
                this.f24468g = new s4(jSONObject.getJSONObject("mediaCaptureRequestConfig"));
            }
            if (!jSONObject.has("resourcesRequestConfig") || jSONObject.isNull("resourcesRequestConfig")) {
                return;
            }
            this.f24466e = new s4(jSONObject.getJSONObject("resourcesRequestConfig"));
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }
}
