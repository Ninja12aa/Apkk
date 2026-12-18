package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class j8 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzee f8363b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ m8 f8364e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j8(m8 m8Var, zzee zzeeVar) {
        this.f8364e = m8Var;
        this.f8363b = zzeeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f8364e) {
            try {
                this.f8364e.f8445a = false;
                if (!this.f8364e.f8447c.z()) {
                    this.f8364e.f8447c.f8546a.b().q().a("Connected to remote service");
                    this.f8364e.f8447c.x(this.f8363b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
