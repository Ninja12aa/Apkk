package com.onesignal;

import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class r2 {

    /* renamed from: a, reason: collision with root package name */
    private f7.c f25543a;

    /* renamed from: b, reason: collision with root package name */
    private JSONArray f25544b;

    /* renamed from: c, reason: collision with root package name */
    private String f25545c;

    /* renamed from: d, reason: collision with root package name */
    private long f25546d;

    /* renamed from: e, reason: collision with root package name */
    private Float f25547e;

    public r2(f7.c cVar, JSONArray jSONArray, String str, long j10, float f10) {
        this.f25543a = cVar;
        this.f25544b = jSONArray;
        this.f25545c = str;
        this.f25546d = j10;
        this.f25547e = Float.valueOf(f10);
    }

    public static r2 a(i7.b bVar) {
        JSONArray jSONArray;
        i7.e b10;
        f7.c cVar = f7.c.UNATTRIBUTED;
        if (bVar.b() != null) {
            i7.d b11 = bVar.b();
            if (b11.a() != null && b11.a().b() != null && b11.a().b().length() > 0) {
                cVar = f7.c.DIRECT;
                b10 = b11.a();
            } else if (b11.b() != null && b11.b().b() != null && b11.b().b().length() > 0) {
                cVar = f7.c.INDIRECT;
                b10 = b11.b();
            }
            jSONArray = b10.b();
            return new r2(cVar, jSONArray, bVar.a(), bVar.c(), bVar.d());
        }
        jSONArray = null;
        return new r2(cVar, jSONArray, bVar.a(), bVar.c(), bVar.d());
    }

    public f7.c b() {
        return this.f25543a;
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = this.f25544b;
        if (jSONArray != null && jSONArray.length() > 0) {
            jSONObject.put("notification_ids", this.f25544b);
        }
        jSONObject.put("id", this.f25545c);
        if (this.f25547e.floatValue() > 0.0f) {
            jSONObject.put("weight", this.f25547e);
        }
        long j10 = this.f25546d;
        if (j10 > 0) {
            jSONObject.put("timestamp", j10);
        }
        return jSONObject;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        r2 r2Var = (r2) obj;
        return this.f25543a.equals(r2Var.f25543a) && this.f25544b.equals(r2Var.f25544b) && this.f25545c.equals(r2Var.f25545c) && this.f25546d == r2Var.f25546d && this.f25547e.equals(r2Var.f25547e);
    }

    public int hashCode() {
        int i10 = 1;
        Object[] objArr = {this.f25543a, this.f25544b, this.f25545c, Long.valueOf(this.f25546d), this.f25547e};
        for (int i11 = 0; i11 < 5; i11++) {
            Object obj = objArr[i11];
            i10 = (i10 * 31) + (obj == null ? 0 : obj.hashCode());
        }
        return i10;
    }

    public String toString() {
        return "OutcomeEvent{session=" + this.f25543a + ", notificationIds=" + this.f25544b + ", name='" + this.f25545c + "', timestamp=" + this.f25546d + ", weight=" + this.f25547e + '}';
    }
}
