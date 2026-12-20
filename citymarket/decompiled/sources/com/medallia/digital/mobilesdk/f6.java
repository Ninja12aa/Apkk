package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.a0;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class f6 extends a0 {

    /* renamed from: a, reason: collision with root package name */
    String f23428a;

    /* renamed from: b, reason: collision with root package name */
    Long f23429b;

    /* renamed from: c, reason: collision with root package name */
    Boolean f23430c;

    public f6(String str, Long l10, Boolean bool) {
        this.f23428a = str;
        this.f23429b = l10;
        this.f23430c = bool;
    }

    public Long a() {
        return this.f23429b;
    }

    public String b() {
        return this.f23428a;
    }

    public Boolean c() {
        return this.f23430c;
    }

    @Override // com.medallia.digital.mobilesdk.a0
    protected a0.a getDataTableObjectType() {
        return a0.a.QuarantineRule;
    }

    public String toJsonString() {
        try {
            return "{,\"id\":" + j3.c(this.f23428a) + ",\"expirationTime\":" + this.f23429b + ",\"status\":" + this.f23430c + "}";
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    public f6(JSONObject jSONObject) {
        try {
            if (jSONObject.has("id") && !jSONObject.isNull("id")) {
                this.f23428a = jSONObject.getString("id");
            }
            if (jSONObject.has("status") && !jSONObject.isNull("status")) {
                this.f23430c = Boolean.valueOf(jSONObject.getBoolean("status"));
            }
            if (!jSONObject.has("expirationTime") || jSONObject.isNull("expirationTime")) {
                return;
            }
            this.f23429b = Long.valueOf(jSONObject.getLong("expirationTime"));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }
}
