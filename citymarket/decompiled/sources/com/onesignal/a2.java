package com.onesignal;

import com.onesignal.w3;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class a2 {

    /* renamed from: a, reason: collision with root package name */
    private long f24912a;

    /* renamed from: b, reason: collision with root package name */
    private int f24913b;

    /* renamed from: c, reason: collision with root package name */
    private int f24914c;

    /* renamed from: d, reason: collision with root package name */
    private long f24915d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f24916e;

    a2() {
        this.f24912a = -1L;
        this.f24913b = 0;
        this.f24914c = 1;
        this.f24915d = 0L;
        this.f24916e = false;
    }

    int a() {
        return this.f24913b;
    }

    long b() {
        return this.f24912a;
    }

    void c() {
        this.f24913b++;
    }

    boolean d() {
        if (this.f24912a < 0) {
            return true;
        }
        long currentTimeMillis = w3.z0().getCurrentTimeMillis() / 1000;
        long j10 = currentTimeMillis - this.f24912a;
        w3.a(w3.w.DEBUG, "OSInAppMessage lastDisplayTime: " + this.f24912a + " currentTimeInSeconds: " + currentTimeMillis + " diffInSeconds: " + j10 + " displayDelay: " + this.f24915d);
        return j10 >= this.f24915d;
    }

    public boolean e() {
        return this.f24916e;
    }

    void f(int i10) {
        this.f24913b = i10;
    }

    void g(a2 a2Var) {
        h(a2Var.b());
        f(a2Var.a());
    }

    void h(long j10) {
        this.f24912a = j10;
    }

    boolean i() {
        boolean z10 = this.f24913b < this.f24914c;
        w3.a(w3.w.DEBUG, "OSInAppMessage shouldDisplayAgain: " + z10);
        return z10;
    }

    public String toString() {
        return "OSInAppMessageDisplayStats{lastDisplayTime=" + this.f24912a + ", displayQuantity=" + this.f24913b + ", displayLimit=" + this.f24914c + ", displayDelay=" + this.f24915d + '}';
    }

    a2(int i10, long j10) {
        this.f24914c = 1;
        this.f24915d = 0L;
        this.f24916e = false;
        this.f24913b = i10;
        this.f24912a = j10;
    }

    a2(JSONObject jSONObject) {
        long intValue;
        this.f24912a = -1L;
        this.f24913b = 0;
        this.f24914c = 1;
        this.f24915d = 0L;
        this.f24916e = true;
        Object obj = jSONObject.get("limit");
        Object obj2 = jSONObject.get("delay");
        if (obj instanceof Integer) {
            this.f24914c = ((Integer) obj).intValue();
        }
        if (obj2 instanceof Long) {
            intValue = ((Long) obj2).longValue();
        } else if (!(obj2 instanceof Integer)) {
            return;
        } else {
            intValue = ((Integer) obj2).intValue();
        }
        this.f24915d = intValue;
    }
}
