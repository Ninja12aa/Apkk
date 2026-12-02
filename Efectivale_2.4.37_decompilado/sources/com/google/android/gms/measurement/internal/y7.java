package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzcf;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class y7 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzaw f8845b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f8846e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ zzcf f8847f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ n8 f8848g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y7(n8 n8Var, zzaw zzawVar, String str, zzcf zzcfVar) {
        this.f8848g = n8Var;
        this.f8845b = zzawVar;
        this.f8846e = str;
        this.f8847f = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v4 v4Var;
        zzee zzeeVar;
        byte[] bArr = null;
        try {
            try {
                n8 n8Var = this.f8848g;
                zzeeVar = n8Var.f8489d;
                if (zzeeVar == null) {
                    n8Var.f8546a.b().r().a("Discarding data. Failed to send event to service to bundle");
                    v4Var = this.f8848g.f8546a;
                } else {
                    bArr = zzeeVar.o(this.f8845b, this.f8846e);
                    this.f8848g.E();
                    v4Var = this.f8848g.f8546a;
                }
            } catch (RemoteException e6) {
                this.f8848g.f8546a.b().r().b("Failed to send event to the service to bundle", e6);
                v4Var = this.f8848g.f8546a;
            }
            v4Var.N().G(this.f8847f, bArr);
        } catch (Throwable th) {
            this.f8848g.f8546a.N().G(this.f8847f, bArr);
            throw th;
        }
    }
}
