package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class n5 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f8471b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f8472e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f8473f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ long f8474g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ o5 f8475h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n5(o5 o5Var, String str, String str2, String str3, long j6) {
        this.f8475h = o5Var;
        this.f8471b = str;
        this.f8472e = str2;
        this.f8473f = str3;
        this.f8474g = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u9 u9Var;
        u9 u9Var2;
        String str = this.f8471b;
        if (str == null) {
            u9Var2 = this.f8475h.f8510b;
            u9Var2.w(this.f8472e, null);
        } else {
            f7 f7Var = new f7(this.f8473f, str, this.f8474g);
            u9Var = this.f8475h.f8510b;
            u9Var.w(this.f8472e, f7Var);
        }
    }
}
