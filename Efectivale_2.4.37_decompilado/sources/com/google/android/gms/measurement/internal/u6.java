package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class u6 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f8686b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ z6 f8687e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u6(z6 z6Var, boolean z6) {
        this.f8687e = z6Var;
        this.f8686b = z6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean o6 = this.f8687e.f8546a.o();
        boolean n6 = this.f8687e.f8546a.n();
        this.f8687e.f8546a.k(this.f8686b);
        if (n6 == this.f8686b) {
            this.f8687e.f8546a.b().v().b("Default data collection state already set to", Boolean.valueOf(this.f8686b));
        }
        if (this.f8687e.f8546a.o() == o6 || this.f8687e.f8546a.o() != this.f8687e.f8546a.n()) {
            this.f8687e.f8546a.b().x().c("Default data collection is different than actual status", Boolean.valueOf(this.f8686b), Boolean.valueOf(o6));
        }
        this.f8687e.P();
    }
}
