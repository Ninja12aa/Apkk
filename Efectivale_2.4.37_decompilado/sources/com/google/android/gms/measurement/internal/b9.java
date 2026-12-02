package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzoe;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b9 {

    /* renamed from: a, reason: collision with root package name */
    protected long f8147a;

    /* renamed from: b, reason: collision with root package name */
    protected long f8148b;

    /* renamed from: c, reason: collision with root package name */
    private final o f8149c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ d9 f8150d;

    public b9(d9 d9Var) {
        this.f8150d = d9Var;
        this.f8149c = new a9(this, d9Var.f8546a);
        long b7 = d9Var.f8546a.c().b();
        this.f8147a = b7;
        this.f8148b = b7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        this.f8149c.b();
        this.f8147a = 0L;
        this.f8148b = 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(long j6) {
        this.f8149c.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c(long j6) {
        this.f8150d.h();
        this.f8149c.b();
        this.f8147a = j6;
        this.f8148b = j6;
    }

    public final boolean d(boolean z6, boolean z7, long j6) {
        this.f8150d.h();
        this.f8150d.i();
        zzoe.zzc();
        if (this.f8150d.f8546a.z().B(null, b3.f8073f0)) {
            if (this.f8150d.f8546a.o()) {
                this.f8150d.f8546a.F().f8127o.b(this.f8150d.f8546a.c().a());
            }
        } else {
            this.f8150d.f8546a.F().f8127o.b(this.f8150d.f8546a.c().a());
        }
        long j7 = j6 - this.f8147a;
        if (!z6 && j7 < 1000) {
            this.f8150d.f8546a.b().v().b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j7));
            return false;
        }
        if (!z7) {
            j7 = j6 - this.f8148b;
            this.f8148b = j6;
        }
        this.f8150d.f8546a.b().v().b("Recording user engagement, ms", Long.valueOf(j7));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j7);
        ba.y(this.f8150d.f8546a.K().s(!this.f8150d.f8546a.z().D()), bundle, true);
        if (!z7) {
            this.f8150d.f8546a.I().u("auto", "_e", bundle);
        }
        this.f8147a = j6;
        this.f8149c.b();
        this.f8149c.d(3600000L);
        return true;
    }
}
