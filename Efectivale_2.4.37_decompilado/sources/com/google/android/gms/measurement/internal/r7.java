package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class r7 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AtomicReference f8607b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ zzq f8608e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ n8 f8609f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r7(n8 n8Var, AtomicReference atomicReference, zzq zzqVar) {
        this.f8609f = n8Var;
        this.f8607b = atomicReference;
        this.f8608e = zzqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        zzee zzeeVar;
        AtomicReference atomicReference2;
        synchronized (this.f8607b) {
            try {
                try {
                } catch (RemoteException e6) {
                    this.f8609f.f8546a.b().r().b("Failed to get app instance id", e6);
                    atomicReference = this.f8607b;
                }
                if (!this.f8609f.f8546a.F().q().i(g.ANALYTICS_STORAGE)) {
                    this.f8609f.f8546a.b().x().a("Analytics storage consent denied; will not get app instance id");
                    this.f8609f.f8546a.I().C(null);
                    this.f8609f.f8546a.F().f8119g.b(null);
                    this.f8607b.set(null);
                    atomicReference2 = this.f8607b;
                } else {
                    n8 n8Var = this.f8609f;
                    zzeeVar = n8Var.f8489d;
                    if (zzeeVar == null) {
                        n8Var.f8546a.b().r().a("Failed to get app instance id");
                        atomicReference2 = this.f8607b;
                    } else {
                        t1.e.m(this.f8608e);
                        this.f8607b.set(zzeeVar.u(this.f8608e));
                        String str = (String) this.f8607b.get();
                        if (str != null) {
                            this.f8609f.f8546a.I().C(str);
                            this.f8609f.f8546a.F().f8119g.b(str);
                        }
                        this.f8609f.E();
                        atomicReference = this.f8607b;
                        atomicReference.notify();
                        return;
                    }
                }
                atomicReference2.notify();
            } catch (Throwable th) {
                this.f8607b.notify();
                throw th;
            }
        }
    }
}
