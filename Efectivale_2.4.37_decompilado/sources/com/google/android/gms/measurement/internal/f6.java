package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f6 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f8250b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f8251e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ Object f8252f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ long f8253g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ z6 f8254h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f6(z6 z6Var, String str, String str2, Object obj, long j6) {
        this.f8254h = z6Var;
        this.f8250b = str;
        this.f8251e = str2;
        this.f8252f = obj;
        this.f8253g = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8254h.M(this.f8250b, this.f8251e, this.f8252f, this.f8253g);
    }
}
