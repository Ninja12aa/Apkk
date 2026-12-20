package com.medallia.digital.mobilesdk;

import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class C1 extends A implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f23417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f23418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f23419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f23420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f23421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f23422f;

    public C1(String str, String str2, String str3, String str4, long j10, long j11) {
        this.f23417a = str2;
        this.f23418b = str3;
        this.f23419c = str4;
        this.f23420d = j10;
        this.f23421e = str;
        this.f23422f = j11;
    }

    public C1(JSONObject jSONObject) {
        try {
            if (jSONObject.has("formId") && !jSONObject.isNull("formId")) {
                this.f23421e = jSONObject.getString("formId");
            }
            if (jSONObject.has("title") && !jSONObject.isNull("title")) {
                this.f23417a = jSONObject.getString("title");
            }
            if (jSONObject.has("body") && !jSONObject.isNull("body")) {
                this.f23418b = jSONObject.getString("body");
            }
            if (jSONObject.has("appIconPath") && !jSONObject.isNull("appIconPath")) {
                this.f23419c = jSONObject.getString("appIconPath");
            }
            if (jSONObject.has("expiration") && !jSONObject.isNull("expiration") && !"null".equals(jSONObject.get("expiration"))) {
                String string = jSONObject.getString("expiration");
                if (!string.isEmpty()) {
                    this.f23420d = Long.parseLong(string);
                }
            }
            if (!jSONObject.has("delay") || jSONObject.isNull("delay") || "null".equals(jSONObject.get("delay"))) {
                return;
            }
            String string2 = jSONObject.getString("delay");
            if (string2.isEmpty()) {
                return;
            }
            this.f23422f = Long.parseLong(string2);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public String a() {
        return this.f23419c;
    }

    public void a(long j10) {
        this.f23422f = j10;
    }

    public void a(String str) {
        this.f23419c = str;
    }

    public String b() {
        return this.f23418b;
    }

    public void b(long j10) {
        this.f23420d = j10;
    }

    public void b(String str) {
        this.f23418b = str;
    }

    public long c() {
        return this.f23422f;
    }

    public void c(String str) {
        this.f23417a = str;
    }

    public long d() {
        return this.f23420d;
    }

    @Override // com.medallia.digital.mobilesdk.A
    public A.a getDataTableObjectType() {
        return A.a.LocalNotification;
    }

    public String getFormId() {
        return this.f23421e;
    }

    public String getTitle() {
        return this.f23417a;
    }

    public void setFormId(String str) {
        this.f23421e = str;
    }

    public String toJsonString() {
        try {
            return "{\"formId\":" + C2606t1.c(this.f23421e) + ",\"title\":" + C2606t1.c(this.f23417a) + ",\"body\":" + C2606t1.c(this.f23418b) + ",\"appIconPath\":" + C2606t1.c(this.f23419c) + ",\"expiration\":" + this.f23420d + ",\"delay\":" + this.f23422f + "}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
