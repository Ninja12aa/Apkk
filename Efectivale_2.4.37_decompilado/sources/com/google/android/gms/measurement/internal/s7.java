package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzcf;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class s7 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzq f8647b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ zzcf f8648e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ n8 f8649f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s7(n8 n8Var, zzq zzqVar, zzcf zzcfVar) {
        this.f8649f = n8Var;
        this.f8647b = zzqVar;
        this.f8648e = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v4 v4Var;
        zzee zzeeVar;
        String str = null;
        try {
            try {
                if (!this.f8649f.f8546a.F().q().i(g.ANALYTICS_STORAGE)) {
                    this.f8649f.f8546a.b().x().a("Analytics storage consent denied; will not get app instance id");
                    this.f8649f.f8546a.I().C(null);
                    this.f8649f.f8546a.F().f8119g.b(null);
                    v4Var = this.f8649f.f8546a;
                } else {
                    n8 n8Var = this.f8649f;
                    zzeeVar = n8Var.f8489d;
                    if (zzeeVar == null) {
                        n8Var.f8546a.b().r().a("Failed to get app instance id");
                        v4Var = this.f8649f.f8546a;
                    } else {
                        t1.e.m(this.f8647b);
                        str = zzeeVar.u(this.f8647b);
                        if (str != null) {
                            this.f8649f.f8546a.I().C(str);
                            this.f8649f.f8546a.F().f8119g.b(str);
                        }
                        this.f8649f.E();
                        v4Var = this.f8649f.f8546a;
                    }
                }
            } catch (RemoteException e6) {
                this.f8649f.f8546a.b().r().b("Failed to get app instance id", e6);
                v4Var = this.f8649f.f8546a;
            }
            v4Var.N().J(this.f8648e, str);
        } catch (Throwable th) {
            this.f8649f.f8546a.N().J(this.f8648e, null);
            throw th;
        }
    }
}
