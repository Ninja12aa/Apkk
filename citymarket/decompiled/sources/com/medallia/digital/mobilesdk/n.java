package com.medallia.digital.mobilesdk;

import org.json.JSONObject;

/* loaded from: classes3.dex */
class n extends h3 {

    /* renamed from: b, reason: collision with root package name */
    private long f23944b;

    /* renamed from: c, reason: collision with root package name */
    private String f23945c;

    protected n(String str) {
        super(str);
        try {
            JSONObject jSONObject = new JSONObject(i3.c(str));
            if (jSONObject.has("propertyId") && !jSONObject.isNull("propertyId")) {
                this.f23944b = jSONObject.getLong("propertyId");
            }
            if (!jSONObject.has("authUrl") || jSONObject.isNull("authUrl")) {
                return;
            }
            this.f23945c = jSONObject.getString("authUrl");
        } catch (Exception unused) {
        }
    }

    protected String b() {
        return this.f23945c;
    }

    protected long c() {
        return this.f23944b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !(obj instanceof n)) {
            return false;
        }
        String a10 = a();
        String a11 = ((n) obj).a();
        return a10 != null ? a10.equals(a11) : a11 == null;
    }

    public int hashCode() {
        if (a() != null) {
            return a().hashCode();
        }
        return 0;
    }

    protected n(String str, long j10, String str2) {
        super(str);
        this.f23944b = j10;
        this.f23945c = str2;
    }
}
