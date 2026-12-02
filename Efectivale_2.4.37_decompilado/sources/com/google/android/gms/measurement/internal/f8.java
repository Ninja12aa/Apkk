package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzcf;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f8 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f8261b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f8262e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ zzq f8263f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ zzcf f8264g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ n8 f8265h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f8(n8 n8Var, String str, String str2, zzq zzqVar, zzcf zzcfVar) {
        this.f8265h = n8Var;
        this.f8261b = str;
        this.f8262e = str2;
        this.f8263f = zzqVar;
        this.f8264g = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v4 v4Var;
        zzee zzeeVar;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                n8 n8Var = this.f8265h;
                zzeeVar = n8Var.f8489d;
                if (zzeeVar == null) {
                    n8Var.f8546a.b().r().c("Failed to get conditional properties; not connected to service", this.f8261b, this.f8262e);
                    v4Var = this.f8265h.f8546a;
                } else {
                    t1.e.m(this.f8263f);
                    arrayList = ba.v(zzeeVar.Q(this.f8261b, this.f8262e, this.f8263f));
                    this.f8265h.E();
                    v4Var = this.f8265h.f8546a;
                }
            } catch (RemoteException e6) {
                this.f8265h.f8546a.b().r().d("Failed to get conditional properties; remote exception", this.f8261b, this.f8262e, e6);
                v4Var = this.f8265h.f8546a;
            }
            v4Var.N().E(this.f8264g, arrayList);
        } catch (Throwable th) {
            this.f8265h.f8546a.N().E(this.f8264g, arrayList);
            throw th;
        }
    }
}
