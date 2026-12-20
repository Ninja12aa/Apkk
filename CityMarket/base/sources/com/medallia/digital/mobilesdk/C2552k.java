package com.medallia.digital.mobilesdk;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2552k extends A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f24962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private JSONObject f24963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Lifetime f24964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private GroupType f24965f;

    public C2552k(String str, GroupType groupType, Lifetime lifetime, String str2, long j10, String str3) {
        try {
            this.f24960a = str2;
            this.f24964e = lifetime;
            this.f24965f = groupType;
            this.f24962c = j10;
            this.f24961b = str3;
            this.f24963d = new JSONObject(str);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public C2552k(String str, JSONObject jSONObject, GroupType groupType, Lifetime lifetime) {
        this.f24961b = C2638z3.b().a(C2638z3.a.SESSION_ID, "");
        this.f24960a = str;
        this.f24962c = System.currentTimeMillis();
        this.f24964e = lifetime;
        this.f24965f = groupType;
        this.f24963d = jSONObject;
    }

    public C2552k(JSONObject jSONObject, GroupType groupType, Lifetime lifetime, String str, String str2, long j10) {
        try {
            this.f24960a = str;
            this.f24964e = lifetime;
            this.f24965f = groupType;
            this.f24962c = j10;
            this.f24961b = str2;
            this.f24963d = jSONObject;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public String a() {
        return this.f24960a;
    }

    public void a(String str) {
        this.f24961b = str;
    }

    public GroupType b() {
        return this.f24965f;
    }

    public Lifetime c() {
        return this.f24964e;
    }

    public JSONObject d() {
        return this.f24963d;
    }

    public String e() {
        return this.f24961b;
    }

    public long f() {
        return this.f24962c;
    }

    @Override // com.medallia.digital.mobilesdk.A
    public A.a getDataTableObjectType() {
        return A.a.AnalyticsData;
    }

    public String toJsonString() {
        try {
            return "{\"eventName\":" + C2606t1.c(this.f24960a) + ",\"lifetime\":" + C2606t1.c(this.f24964e.toString()) + ",\"groupType\":" + C2606t1.c(this.f24965f.toString()) + ",\"timestamp\":" + this.f24962c + ",\"sessionId\":" + C2606t1.c(this.f24961b) + ",\"payload\":" + this.f24963d.toString() + "}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(C2527f4.a(this.f24962c));
        sb2.append("]");
        JSONObject jSONObject = this.f24963d;
        sb2.append(jSONObject != null ? jSONObject.toString() : "null");
        return sb2.toString();
    }
}
