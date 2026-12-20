package com.medallia.digital.mobilesdk;

import org.json.JSONObject;

/* loaded from: classes3.dex */
class b5 {

    /* renamed from: c, reason: collision with root package name */
    private static final int f23082c = 31;

    /* renamed from: a, reason: collision with root package name */
    private String f23083a;

    /* renamed from: b, reason: collision with root package name */
    private String f23084b;

    b5(JSONObject jSONObject) {
        try {
            if (jSONObject.has("key") && !jSONObject.isNull("key")) {
                this.f23083a = jSONObject.getString("key");
            }
            if (!jSONObject.has("presignedUrl") || jSONObject.isNull("presignedUrl")) {
                return;
            }
            this.f23084b = jSONObject.getString("presignedUrl");
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    public String a() {
        return this.f23083a;
    }

    public String b() {
        return this.f23084b;
    }

    protected String c() {
        try {
            return "{\"key\":" + j3.c(this.f23083a) + ",\"presignedUrl\":" + j3.c(this.f23084b) + "}";
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b5 b5Var = (b5) obj;
        String str = this.f23083a;
        if (str == null ? b5Var.f23083a != null : !str.equals(b5Var.f23083a)) {
            return false;
        }
        String str2 = this.f23084b;
        String str3 = b5Var.f23084b;
        if (str2 != null) {
            if (!str2.equals(str3)) {
                return true;
            }
        } else if (str3 != null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        String str = this.f23083a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f23084b;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
