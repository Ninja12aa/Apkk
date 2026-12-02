package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e9 {

    /* renamed from: a, reason: collision with root package name */
    private final Clock f8236a;

    /* renamed from: b, reason: collision with root package name */
    private long f8237b;

    public e9(Clock clock) {
        t1.e.m(clock);
        this.f8236a = clock;
    }

    public final void a() {
        this.f8237b = 0L;
    }

    public final void b() {
        this.f8237b = this.f8236a.b();
    }

    public final boolean c(long j6) {
        if (this.f8237b == 0 || this.f8236a.b() - this.f8237b >= 3600000) {
            return true;
        }
        return false;
    }
}
