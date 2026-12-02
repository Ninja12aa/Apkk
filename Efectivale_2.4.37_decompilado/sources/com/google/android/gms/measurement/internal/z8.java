package com.google.android.gms.measurement.internal;

import android.os.Handler;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class z8 {

    /* renamed from: a, reason: collision with root package name */
    private y8 f8881a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ d9 f8882b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z8(d9 d9Var) {
        this.f8882b = d9Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(long j6) {
        Handler handler;
        this.f8881a = new y8(this, this.f8882b.f8546a.c().a(), j6);
        handler = this.f8882b.f8194c;
        handler.postDelayed(this.f8881a, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        Handler handler;
        this.f8882b.h();
        y8 y8Var = this.f8881a;
        if (y8Var != null) {
            handler = this.f8882b.f8194c;
            handler.removeCallbacks(y8Var);
        }
        this.f8882b.f8546a.F().f8129q.a(false);
    }
}
