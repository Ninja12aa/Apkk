package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e6 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f8222b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f8223e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ long f8224f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ Bundle f8225g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ boolean f8226h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ boolean f8227i;

    /* renamed from: j, reason: collision with root package name */
    final /* synthetic */ boolean f8228j;

    /* renamed from: k, reason: collision with root package name */
    final /* synthetic */ String f8229k;

    /* renamed from: l, reason: collision with root package name */
    final /* synthetic */ z6 f8230l;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e6(z6 z6Var, String str, String str2, long j6, Bundle bundle, boolean z6, boolean z7, boolean z8, String str3) {
        this.f8230l = z6Var;
        this.f8222b = str;
        this.f8223e = str2;
        this.f8224f = j6;
        this.f8225g = bundle;
        this.f8226h = z6;
        this.f8227i = z7;
        this.f8228j = z8;
        this.f8229k = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8230l.w(this.f8222b, this.f8223e, this.f8224f, this.f8225g, this.f8226h, this.f8227i, this.f8228j, this.f8229k);
    }
}
