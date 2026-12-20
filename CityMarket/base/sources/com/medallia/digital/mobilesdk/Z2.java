package com.medallia.digital.mobilesdk;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class Z2 extends A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f24507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Long f24508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Boolean f24509c;

    public Z2(String str, Long l9, Boolean bool) {
        this.f24507a = str;
        this.f24508b = l9;
        this.f24509c = bool;
    }

    public Z2(JSONObject jSONObject) {
        try {
            if (jSONObject.has("id") && !jSONObject.isNull("id")) {
                this.f24507a = jSONObject.getString("id");
            }
            if (jSONObject.has("status") && !jSONObject.isNull("status")) {
                this.f24509c = Boolean.valueOf(jSONObject.getBoolean("status"));
            }
            if (!jSONObject.has("expirationTime") || jSONObject.isNull("expirationTime")) {
                return;
            }
            this.f24508b = Long.valueOf(jSONObject.getLong("expirationTime"));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public Long a() {
        return this.f24508b;
    }

    public String b() {
        return this.f24507a;
    }

    public Boolean c() {
        return this.f24509c;
    }

    @Override // com.medallia.digital.mobilesdk.A
    public A.a getDataTableObjectType() {
        return A.a.QuarantineRule;
    }

    public String toJsonString() {
        try {
            return "{,\"id\":" + C2606t1.c(this.f24507a) + ",\"expirationTime\":" + this.f24508b + ",\"status\":" + this.f24509c + "}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
