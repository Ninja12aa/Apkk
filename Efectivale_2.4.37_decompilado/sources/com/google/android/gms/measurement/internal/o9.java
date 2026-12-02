package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class o9 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f8524b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f8525e = "_err";

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ Bundle f8526f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ p9 f8527g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o9(p9 p9Var, String str, String str2, Bundle bundle) {
        this.f8527g = p9Var;
        this.f8524b = str;
        this.f8526f = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8527g.f8559a.k((zzaw) t1.e.m(this.f8527g.f8559a.h0().w0(this.f8524b, this.f8525e, this.f8526f, "auto", this.f8527g.f8559a.c().a(), false, true)), this.f8524b);
    }
}
