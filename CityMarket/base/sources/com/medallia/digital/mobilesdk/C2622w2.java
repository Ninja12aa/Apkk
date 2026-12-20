package com.medallia.digital.mobilesdk;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.w2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2622w2 extends A implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f25391j = 31;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f25392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f25394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f25395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f25396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f25397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f25398g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f25399h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f25400i;

    public C2622w2(String str, String str2, String str3, String str4, String str5, String str6, long j10, String str7, int i10) {
        this.f25392a = str;
        this.f25393b = str2;
        this.f25394c = str3;
        this.f25395d = str4;
        this.f25396e = str5;
        this.f25397f = str6;
        this.f25398g = j10;
        this.f25399h = str7;
        this.f25400i = i10;
    }

    public C2622w2(JSONObject jSONObject) {
        try {
            if (jSONObject.has("mediaCaptureClientCorrelationId") && !jSONObject.isNull("mediaCaptureClientCorrelationId")) {
                this.f25392a = jSONObject.getString("mediaCaptureClientCorrelationId");
            }
            if (jSONObject.has("feedbackClientCorrelationId") && !jSONObject.isNull("feedbackClientCorrelationId")) {
                this.f25393b = jSONObject.getString("feedbackClientCorrelationId");
            }
            if (jSONObject.has("mediaPath") && !jSONObject.isNull("mediaPath")) {
                this.f25394c = jSONObject.getString("mediaPath");
            }
            if (jSONObject.has("mediaType") && !jSONObject.isNull("mediaType")) {
                this.f25397f = jSONObject.getString("mediaType");
            }
            if (jSONObject.has("formId") && !jSONObject.isNull("formId")) {
                this.f25395d = jSONObject.getString("formId");
            }
            if (jSONObject.has("formName") && !jSONObject.isNull("formName")) {
                this.f25396e = jSONObject.getString("formName");
            }
            if (jSONObject.has("numberOfRetries") && !jSONObject.isNull("numberOfRetries")) {
                this.f25400i = jSONObject.getInt("numberOfRetries");
            }
            if (jSONObject.has("ecId") && !jSONObject.isNull("ecId")) {
                this.f25399h = jSONObject.getString("ecId");
            }
            if (!jSONObject.has(Constants.TIMESTAMP) || jSONObject.isNull(Constants.TIMESTAMP)) {
                return;
            }
            this.f25398g = jSONObject.getLong(Constants.TIMESTAMP);
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public String a() {
        return this.f25399h;
    }

    public void a(String str) {
        this.f25393b = str;
    }

    public String b() {
        return this.f25393b;
    }

    public void b(String str) {
        this.f25394c = str;
    }

    public String c() {
        return this.f25396e;
    }

    public String d() {
        return this.f25392a;
    }

    public String e() {
        return this.f25394c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C2622w2 c2622w2 = (C2622w2) obj;
            String str = this.f25392a;
            if (str == null ? c2622w2.f25392a != null : !str.equals(c2622w2.f25392a)) {
                return false;
            }
            String str2 = this.f25393b;
            if (str2 == null ? c2622w2.f25393b != null : !str2.equals(c2622w2.f25393b)) {
                return false;
            }
            String str3 = this.f25394c;
            if (str3 == null ? c2622w2.f25394c != null : !str3.equals(c2622w2.f25394c)) {
                return false;
            }
            String str4 = this.f25395d;
            if (str4 == null ? c2622w2.f25395d != null : !str4.equals(c2622w2.f25395d)) {
                return false;
            }
            String str5 = this.f25396e;
            if (str5 == null ? c2622w2.f25396e != null : !str5.equals(c2622w2.f25396e)) {
                return false;
            }
            String str6 = this.f25397f;
            if (str6 == null ? c2622w2.f25397f != null : !str6.equals(c2622w2.f25397f)) {
                return false;
            }
            String str7 = this.f25399h;
            if (str7 == null ? c2622w2.f25399h != null : !str7.equals(c2622w2.f25399h)) {
                return false;
            }
            if (this.f25398g != c2622w2.f25398g) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        return this.f25397f;
    }

    public int g() {
        return this.f25400i;
    }

    @Override // com.medallia.digital.mobilesdk.A
    public A.a getDataTableObjectType() {
        return A.a.MediaFeedback;
    }

    public String getFormId() {
        return this.f25395d;
    }

    public long h() {
        return this.f25398g;
    }

    public int hashCode() {
        String str = this.f25392a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f25393b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f25394c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f25395d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f25396e;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f25397f;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.f25399h;
        return (int) (((long) ((iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31)) + this.f25398g);
    }

    public void i() {
        this.f25400i++;
    }

    public String toJsonString() {
        try {
            return "{\"mediaCaptureClientCorrelationId\":" + C2606t1.c(this.f25392a) + ",\"feedbackClientCorrelationId\":" + C2606t1.c(this.f25393b) + ",\"mediaPath\":" + C2606t1.c(this.f25394c) + ",\"formId\":" + C2606t1.c(this.f25395d) + ",\"formName\":" + C2606t1.c(this.f25396e) + ",\"mediaType\":" + C2606t1.c(this.f25397f) + ",\"ecId\":" + C2606t1.c(this.f25399h) + ",\"timestamp\":" + this.f25398g + "}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
