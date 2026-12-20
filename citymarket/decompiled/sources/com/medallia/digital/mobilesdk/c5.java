package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.a0;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class c5 extends a0 implements Serializable {

    /* renamed from: j, reason: collision with root package name */
    private static final int f23143j = 31;

    /* renamed from: a, reason: collision with root package name */
    private String f23144a;

    /* renamed from: b, reason: collision with root package name */
    private String f23145b;

    /* renamed from: c, reason: collision with root package name */
    private String f23146c;

    /* renamed from: d, reason: collision with root package name */
    private String f23147d;

    /* renamed from: e, reason: collision with root package name */
    private String f23148e;

    /* renamed from: f, reason: collision with root package name */
    private String f23149f;

    /* renamed from: g, reason: collision with root package name */
    private long f23150g;

    /* renamed from: h, reason: collision with root package name */
    private String f23151h;

    /* renamed from: i, reason: collision with root package name */
    private int f23152i;

    c5(String str, String str2, String str3, String str4, String str5, String str6, long j10, String str7, int i10) {
        this.f23144a = str;
        this.f23145b = str2;
        this.f23146c = str3;
        this.f23147d = str4;
        this.f23148e = str5;
        this.f23149f = str6;
        this.f23150g = j10;
        this.f23151h = str7;
        this.f23152i = i10;
    }

    public String a() {
        return this.f23151h;
    }

    public String b() {
        return this.f23145b;
    }

    public String c() {
        return this.f23148e;
    }

    public String d() {
        return this.f23144a;
    }

    public String e() {
        return this.f23146c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c5 c5Var = (c5) obj;
        String str = this.f23144a;
        if (str == null ? c5Var.f23144a != null : !str.equals(c5Var.f23144a)) {
            return false;
        }
        String str2 = this.f23145b;
        if (str2 == null ? c5Var.f23145b != null : !str2.equals(c5Var.f23145b)) {
            return false;
        }
        String str3 = this.f23146c;
        if (str3 == null ? c5Var.f23146c != null : !str3.equals(c5Var.f23146c)) {
            return false;
        }
        String str4 = this.f23147d;
        if (str4 == null ? c5Var.f23147d != null : !str4.equals(c5Var.f23147d)) {
            return false;
        }
        String str5 = this.f23148e;
        if (str5 == null ? c5Var.f23148e != null : !str5.equals(c5Var.f23148e)) {
            return false;
        }
        String str6 = this.f23149f;
        if (str6 == null ? c5Var.f23149f != null : !str6.equals(c5Var.f23149f)) {
            return false;
        }
        String str7 = this.f23151h;
        if (str7 == null ? c5Var.f23151h == null : str7.equals(c5Var.f23151h)) {
            return this.f23150g != c5Var.f23150g;
        }
        return false;
    }

    public String f() {
        return this.f23149f;
    }

    public int g() {
        return this.f23152i;
    }

    @Override // com.medallia.digital.mobilesdk.a0
    protected a0.a getDataTableObjectType() {
        return a0.a.MediaFeedback;
    }

    public String getFormId() {
        return this.f23147d;
    }

    public long h() {
        return this.f23150g;
    }

    public int hashCode() {
        String str = this.f23144a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f23145b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f23146c;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f23147d;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f23148e;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f23149f;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        return (int) (((hashCode6 + (this.f23151h != null ? r2.hashCode() : 0)) * 31) + this.f23150g);
    }

    protected void i() {
        this.f23152i++;
    }

    String toJsonString() {
        try {
            return "{\"mediaCaptureClientCorrelationId\":" + j3.c(this.f23144a) + ",\"feedbackClientCorrelationId\":" + j3.c(this.f23145b) + ",\"mediaPath\":" + j3.c(this.f23146c) + ",\"formId\":" + j3.c(this.f23147d) + ",\"formName\":" + j3.c(this.f23148e) + ",\"mediaType\":" + j3.c(this.f23149f) + ",\"ecId\":" + j3.c(this.f23151h) + ",\"timestamp\":" + this.f23150g + "}";
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    c5(JSONObject jSONObject) {
        try {
            if (jSONObject.has("mediaCaptureClientCorrelationId") && !jSONObject.isNull("mediaCaptureClientCorrelationId")) {
                this.f23144a = jSONObject.getString("mediaCaptureClientCorrelationId");
            }
            if (jSONObject.has("feedbackClientCorrelationId") && !jSONObject.isNull("feedbackClientCorrelationId")) {
                this.f23145b = jSONObject.getString("feedbackClientCorrelationId");
            }
            if (jSONObject.has("mediaPath") && !jSONObject.isNull("mediaPath")) {
                this.f23146c = jSONObject.getString("mediaPath");
            }
            if (jSONObject.has("mediaType") && !jSONObject.isNull("mediaType")) {
                this.f23149f = jSONObject.getString("mediaType");
            }
            if (jSONObject.has("formId") && !jSONObject.isNull("formId")) {
                this.f23147d = jSONObject.getString("formId");
            }
            if (jSONObject.has("formName") && !jSONObject.isNull("formName")) {
                this.f23148e = jSONObject.getString("formName");
            }
            if (jSONObject.has("numberOfRetries") && !jSONObject.isNull("numberOfRetries")) {
                this.f23152i = jSONObject.getInt("numberOfRetries");
            }
            if (jSONObject.has("ecId") && !jSONObject.isNull("ecId")) {
                this.f23151h = jSONObject.getString("ecId");
            }
            if (!jSONObject.has("timestamp") || jSONObject.isNull("timestamp")) {
                return;
            }
            this.f23150g = jSONObject.getLong("timestamp");
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }

    public void a(String str) {
        this.f23145b = str;
    }

    public void b(String str) {
        this.f23146c = str;
    }
}
