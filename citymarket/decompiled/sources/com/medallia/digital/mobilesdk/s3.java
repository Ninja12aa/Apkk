package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.a0;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class s3 extends a0 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private String f24385a;

    /* renamed from: b, reason: collision with root package name */
    private String f24386b;

    /* renamed from: c, reason: collision with root package name */
    private String f24387c;

    /* renamed from: d, reason: collision with root package name */
    private long f24388d;

    /* renamed from: e, reason: collision with root package name */
    private String f24389e;

    /* renamed from: f, reason: collision with root package name */
    private long f24390f;

    protected s3(String str, String str2, String str3, String str4, long j10, long j11) {
        this.f24385a = str2;
        this.f24386b = str3;
        this.f24387c = str4;
        this.f24388d = j10;
        this.f24389e = str;
        this.f24390f = j11;
    }

    protected String a() {
        return this.f24387c;
    }

    protected String b() {
        return this.f24386b;
    }

    protected long c() {
        return this.f24390f;
    }

    protected long d() {
        return this.f24388d;
    }

    @Override // com.medallia.digital.mobilesdk.a0
    protected a0.a getDataTableObjectType() {
        return a0.a.LocalNotification;
    }

    protected String getFormId() {
        return this.f24389e;
    }

    protected String getTitle() {
        return this.f24385a;
    }

    protected void setFormId(String str) {
        this.f24389e = str;
    }

    protected String toJsonString() {
        try {
            return "{\"formId\":" + j3.c(this.f24389e) + ",\"title\":" + j3.c(this.f24385a) + ",\"body\":" + j3.c(this.f24386b) + ",\"appIconPath\":" + j3.c(this.f24387c) + ",\"expiration\":" + this.f24388d + ",\"delay\":" + this.f24390f + "}";
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    protected s3(JSONObject jSONObject) {
        try {
            if (jSONObject.has("formId") && !jSONObject.isNull("formId")) {
                this.f24389e = jSONObject.getString("formId");
            }
            if (jSONObject.has("title") && !jSONObject.isNull("title")) {
                this.f24385a = jSONObject.getString("title");
            }
            if (jSONObject.has("body") && !jSONObject.isNull("body")) {
                this.f24386b = jSONObject.getString("body");
            }
            if (jSONObject.has("appIconPath") && !jSONObject.isNull("appIconPath")) {
                this.f24387c = jSONObject.getString("appIconPath");
            }
            if (jSONObject.has("expiration") && !jSONObject.isNull("expiration") && !com.google.maps.android.BuildConfig.TRAVIS.equals(jSONObject.get("expiration"))) {
                String string = jSONObject.getString("expiration");
                if (!string.isEmpty()) {
                    this.f24388d = Long.parseLong(string);
                }
            }
            if (!jSONObject.has("delay") || jSONObject.isNull("delay") || com.google.maps.android.BuildConfig.TRAVIS.equals(jSONObject.get("delay"))) {
                return;
            }
            String string2 = jSONObject.getString("delay");
            if (string2.isEmpty()) {
                return;
            }
            this.f24390f = Long.parseLong(string2);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void a(long j10) {
        this.f24390f = j10;
    }

    protected void b(long j10) {
        this.f24388d = j10;
    }

    protected void c(String str) {
        this.f24385a = str;
    }

    protected void a(String str) {
        this.f24387c = str;
    }

    protected void b(String str) {
        this.f24386b = str;
    }
}
