package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.o2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2579o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C2567m2 f25175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C2567m2 f25176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C2567m2 f25177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C2567m2 f25178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C2567m2 f25179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C2567m2 f25180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C2567m2 f25181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C2567m2 f25182h;

    public C2579o2(C2567m2 c2567m2) {
        this.f25175a = c2567m2;
        this.f25176b = c2567m2;
        this.f25177c = c2567m2;
        this.f25178d = c2567m2;
        this.f25179e = c2567m2;
        this.f25180f = c2567m2;
        this.f25181g = c2567m2;
        this.f25182h = c2567m2;
    }

    public C2579o2(JSONObject jSONObject) {
        try {
            if (jSONObject.has("accessTokenRequestConfig") && !jSONObject.isNull("accessTokenRequestConfig")) {
                this.f25175a = new C2567m2(jSONObject.getJSONObject("accessTokenRequestConfig"));
            }
            if (jSONObject.has("configurationRequestConfig") && !jSONObject.isNull("configurationRequestConfig")) {
                this.f25176b = new C2567m2(jSONObject.getJSONObject("configurationRequestConfig"));
            }
            if (jSONObject.has("feedbackRequestConfig") && !jSONObject.isNull("feedbackRequestConfig")) {
                this.f25177c = new C2567m2(jSONObject.getJSONObject("feedbackRequestConfig"));
            }
            if (jSONObject.has("analyticsRequestConfig") && !jSONObject.isNull("analyticsRequestConfig")) {
                this.f25178d = new C2567m2(jSONObject.getJSONObject("analyticsRequestConfig"));
            }
            if (jSONObject.has("digitalAnalyticsRequestConfig") && !jSONObject.isNull("digitalAnalyticsRequestConfig")) {
                this.f25179e = new C2567m2(jSONObject.getJSONObject("digitalAnalyticsRequestConfig"));
            }
            if (jSONObject.has("ocqRequestConfig") && !jSONObject.isNull("ocqRequestConfig")) {
                this.f25181g = new C2567m2(jSONObject.getJSONObject("ocqRequestConfig"));
            }
            if (jSONObject.has("mediaCaptureRequestConfig") && !jSONObject.isNull("mediaCaptureRequestConfig")) {
                this.f25182h = new C2567m2(jSONObject.getJSONObject("mediaCaptureRequestConfig"));
            }
            if (!jSONObject.has("resourcesRequestConfig") || jSONObject.isNull("resourcesRequestConfig")) {
                return;
            }
            this.f25180f = new C2567m2(jSONObject.getJSONObject("resourcesRequestConfig"));
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public C2567m2 a() {
        return this.f25175a;
    }

    public C2567m2 b() {
        return this.f25178d;
    }

    public C2567m2 c() {
        return this.f25176b;
    }

    public C2567m2 d() {
        return this.f25179e;
    }

    public C2567m2 e() {
        return this.f25177c;
    }

    public C2567m2 f() {
        return this.f25182h;
    }

    public C2567m2 g() {
        return this.f25181g;
    }

    public C2567m2 h() {
        return this.f25180f;
    }

    public String i() {
        try {
            StringBuilder sb2 = new StringBuilder("{\"accessTokenRequestConfig\":");
            C2567m2 c2567m2 = this.f25175a;
            String strB = "null";
            sb2.append(c2567m2 == null ? "null" : c2567m2.b());
            sb2.append(",\"configurationRequestConfig\":");
            C2567m2 c2567m3 = this.f25176b;
            sb2.append(c2567m3 == null ? "null" : c2567m3.b());
            sb2.append(",\"feedbackRequestConfig\":");
            C2567m2 c2567m4 = this.f25177c;
            sb2.append(c2567m4 == null ? "null" : c2567m4.b());
            sb2.append(",\"analyticsRequestConfig\":");
            C2567m2 c2567m5 = this.f25178d;
            sb2.append(c2567m5 == null ? "null" : c2567m5.b());
            sb2.append(",\"resourcesRequestConfig\":");
            C2567m2 c2567m6 = this.f25180f;
            sb2.append(c2567m6 == null ? "null" : c2567m6.b());
            sb2.append(",\"ocqRequestConfig\":");
            C2567m2 c2567m7 = this.f25181g;
            sb2.append(c2567m7 == null ? "null" : c2567m7.b());
            sb2.append(",\"mediaCaptureRequestConfig\":");
            C2567m2 c2567m8 = this.f25182h;
            if (c2567m8 != null) {
                strB = c2567m8.b();
            }
            sb2.append(strB);
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
