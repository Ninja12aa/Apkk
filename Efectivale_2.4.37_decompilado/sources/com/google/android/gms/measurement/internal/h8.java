package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class h8 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzee f8315b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ m8 f8316e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h8(m8 m8Var, zzee zzeeVar) {
        this.f8316e = m8Var;
        this.f8315b = zzeeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f8316e) {
            try {
                this.f8316e.f8445a = false;
                if (!this.f8316e.f8447c.z()) {
                    this.f8316e.f8447c.f8546a.b().v().a("Connected to service");
                    this.f8316e.f8447c.x(this.f8315b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
