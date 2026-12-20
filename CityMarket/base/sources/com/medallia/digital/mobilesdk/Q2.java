package com.medallia.digital.mobilesdk;

/* JADX INFO: loaded from: classes3.dex */
class Q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f24201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f24202b;

    public enum a {
        ONCE,
        FREQUENCY
    }

    public Q2() {
        this.f24201a = a.ONCE;
    }

    public Q2(long j10) {
        this.f24202b = j10;
        if (j10 == 0) {
            this.f24201a = a.ONCE;
        } else {
            this.f24201a = a.FREQUENCY;
        }
    }

    public long a() {
        return this.f24202b;
    }

    public void a(long j10) {
        this.f24202b = j10;
    }

    public a b() {
        if (this.f24201a == null) {
            this.f24201a = a.ONCE;
        }
        return this.f24201a;
    }
}
