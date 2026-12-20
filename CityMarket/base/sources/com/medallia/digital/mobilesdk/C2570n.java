package com.medallia.digital.mobilesdk;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2570n extends C2596r1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f25117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f25118c;

    public C2570n(String str) {
        super(str);
        try {
            JSONObject jSONObject = new JSONObject(C2601s1.c(str));
            if (jSONObject.has("propertyId") && !jSONObject.isNull("propertyId")) {
                this.f25117b = jSONObject.getLong("propertyId");
            }
            if (!jSONObject.has("authUrl") || jSONObject.isNull("authUrl")) {
                return;
            }
            this.f25118c = jSONObject.getString("authUrl");
        } catch (Exception unused) {
        }
    }

    public C2570n(String str, long j10, String str2) {
        super(str);
        this.f25117b = j10;
        this.f25118c = str2;
    }

    public String b() {
        return this.f25118c;
    }

    public long c() {
        return this.f25117b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !(obj instanceof C2570n)) {
            return false;
        }
        String strA = a();
        if (strA != null) {
            return strA.equals(((C2570n) obj).a());
        }
        return ((C2570n) obj).a() == null;
    }

    public int hashCode() {
        if (a() != null) {
            return a().hashCode();
        }
        return 0;
    }
}
