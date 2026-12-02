package com.google.android.gms.measurement.internal;

import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class p3 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    private final zzeq f8538b;

    /* renamed from: e, reason: collision with root package name */
    private final int f8539e;

    /* renamed from: f, reason: collision with root package name */
    private final Throwable f8540f;

    /* renamed from: g, reason: collision with root package name */
    private final byte[] f8541g;

    /* renamed from: h, reason: collision with root package name */
    private final String f8542h;

    /* renamed from: i, reason: collision with root package name */
    private final Map f8543i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ p3(String str, zzeq zzeqVar, int i6, Throwable th, byte[] bArr, Map map, o3 o3Var) {
        t1.e.m(zzeqVar);
        this.f8538b = zzeqVar;
        this.f8539e = i6;
        this.f8540f = th;
        this.f8541g = bArr;
        this.f8542h = str;
        this.f8543i = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8538b.a(this.f8542h, this.f8539e, this.f8540f, this.f8541g, this.f8543i);
    }
}
