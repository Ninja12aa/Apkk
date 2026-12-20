package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.a0;
import com.medallia.digital.mobilesdk.c7;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class i extends a0 {

    /* renamed from: a, reason: collision with root package name */
    private String f23600a;

    /* renamed from: b, reason: collision with root package name */
    private String f23601b;

    /* renamed from: c, reason: collision with root package name */
    private long f23602c;

    /* renamed from: d, reason: collision with root package name */
    private JSONObject f23603d;

    /* renamed from: e, reason: collision with root package name */
    private Lifetime f23604e;

    /* renamed from: f, reason: collision with root package name */
    private GroupType f23605f;

    i(String str, GroupType groupType, Lifetime lifetime, String str2, long j10, String str3) {
        try {
            this.f23600a = str2;
            this.f23604e = lifetime;
            this.f23605f = groupType;
            this.f23602c = j10;
            this.f23601b = str3;
            this.f23603d = new JSONObject(str);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    String a() {
        return this.f23600a;
    }

    GroupType b() {
        return this.f23605f;
    }

    Lifetime c() {
        return this.f23604e;
    }

    JSONObject d() {
        return this.f23603d;
    }

    String e() {
        return this.f23601b;
    }

    long f() {
        return this.f23602c;
    }

    @Override // com.medallia.digital.mobilesdk.a0
    protected a0.a getDataTableObjectType() {
        return a0.a.AnalyticsData;
    }

    public String toJsonString() {
        try {
            return "{\"eventName\":" + j3.c(this.f23600a) + ",\"lifetime\":" + j3.c(this.f23604e.toString()) + ",\"groupType\":" + j3.c(this.f23605f.toString()) + ",\"timestamp\":" + this.f23602c + ",\"sessionId\":" + j3.c(this.f23601b) + ",\"payload\":" + this.f23603d.toString() + "}";
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        sb2.append(k8.a(this.f23602c));
        sb2.append("]");
        JSONObject jSONObject = this.f23603d;
        sb2.append(jSONObject != null ? jSONObject.toString() : com.google.maps.android.BuildConfig.TRAVIS);
        return sb2.toString();
    }

    i(String str, JSONObject jSONObject, GroupType groupType, Lifetime lifetime) {
        this.f23601b = c7.b().a(c7.a.SESSION_ID, "");
        this.f23600a = str;
        this.f23602c = System.currentTimeMillis();
        this.f23604e = lifetime;
        this.f23605f = groupType;
        this.f23603d = jSONObject;
    }

    protected void a(String str) {
        this.f23601b = str;
    }

    i(JSONObject jSONObject, GroupType groupType, Lifetime lifetime, String str, String str2, long j10) {
        try {
            this.f23600a = str;
            this.f23604e = lifetime;
            this.f23605f = groupType;
            this.f23602c = j10;
            this.f23601b = str2;
            this.f23603d = jSONObject;
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }
}
