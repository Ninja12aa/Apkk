package com.medallia.digital.mobilesdk;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2498b extends C2596r1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f24533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f24534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f24535e;

    public C2498b(String str) {
        super(str);
        try {
            JSONObject jSONObject = new JSONObject(C2601s1.c(str));
            if (jSONObject.has("getConfigUrl") && !jSONObject.isNull("getConfigUrl")) {
                this.f24532b = jSONObject.getString("getConfigUrl");
            }
            if (jSONObject.has("createTime") && !jSONObject.isNull("createTime")) {
                this.f24534d = jSONObject.getLong("createTime");
            }
            if (jSONObject.has("ttl") && !jSONObject.isNull("ttl")) {
                this.f24535e = jSONObject.getLong("ttl");
            }
            if (!jSONObject.has("propertyId") || jSONObject.isNull("propertyId")) {
                return;
            }
            this.f24533c = jSONObject.getLong("propertyId");
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public C2498b(String str, String str2, long j10, long j11, long j12) {
        super(str);
        this.f24532b = str2;
        this.f24533c = j10;
        this.f24534d = j11;
        this.f24535e = j12;
    }

    public void a(long j10) {
        this.f24533c = j10;
    }

    public long b() {
        return this.f24534d;
    }

    public String c() {
        return this.f24532b;
    }

    public long d() {
        return this.f24533c;
    }

    public long e() {
        return this.f24535e;
    }
}
