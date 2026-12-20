package com.medallia.digital.mobilesdk;

/* loaded from: classes3.dex */
class v5 {

    /* renamed from: a, reason: collision with root package name */
    private a f24518a;

    /* renamed from: b, reason: collision with root package name */
    private long f24519b;

    enum a {
        ONCE,
        FREQUENCY
    }

    v5() {
        this.f24518a = a.ONCE;
    }

    protected long a() {
        return this.f24519b;
    }

    protected a b() {
        if (this.f24518a == null) {
            this.f24518a = a.ONCE;
        }
        return this.f24518a;
    }

    v5(long j10) {
        this.f24519b = j10;
        this.f24518a = j10 == 0 ? a.ONCE : a.FREQUENCY;
    }

    protected void a(long j10) {
        this.f24519b = j10;
    }
}
