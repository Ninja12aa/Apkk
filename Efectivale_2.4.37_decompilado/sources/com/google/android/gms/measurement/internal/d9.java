package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.measurement.zzby;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d9 extends x3 {

    /* renamed from: c, reason: collision with root package name */
    private Handler f8194c;

    /* renamed from: d, reason: collision with root package name */
    protected final c9 f8195d;

    /* renamed from: e, reason: collision with root package name */
    protected final b9 f8196e;

    /* renamed from: f, reason: collision with root package name */
    protected final z8 f8197f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d9(v4 v4Var) {
        super(v4Var);
        this.f8195d = new c9(this);
        this.f8196e = new b9(this);
        this.f8197f = new z8(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void q(d9 d9Var, long j6) {
        d9Var.h();
        d9Var.s();
        d9Var.f8546a.b().v().b("Activity paused, time", Long.valueOf(j6));
        d9Var.f8197f.a(j6);
        if (d9Var.f8546a.z().D()) {
            d9Var.f8196e.b(j6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void r(d9 d9Var, long j6) {
        d9Var.h();
        d9Var.s();
        d9Var.f8546a.b().v().b("Activity resumed, time", Long.valueOf(j6));
        if (d9Var.f8546a.z().D() || d9Var.f8546a.F().f8129q.b()) {
            d9Var.f8196e.c(j6);
        }
        d9Var.f8197f.b();
        c9 c9Var = d9Var.f8195d;
        c9Var.f8173a.h();
        if (!c9Var.f8173a.f8546a.o()) {
            return;
        }
        c9Var.b(c9Var.f8173a.f8546a.c().a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        h();
        if (this.f8194c == null) {
            this.f8194c = new zzby(Looper.getMainLooper());
        }
    }

    @Override // com.google.android.gms.measurement.internal.x3
    protected final boolean n() {
        return false;
    }
}
