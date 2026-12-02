package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzcf;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class o7 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f8515b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f8516e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ zzq f8517f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ boolean f8518g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ zzcf f8519h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ n8 f8520i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o7(n8 n8Var, String str, String str2, zzq zzqVar, boolean z6, zzcf zzcfVar) {
        this.f8520i = n8Var;
        this.f8515b = str;
        this.f8516e = str2;
        this.f8517f = zzqVar;
        this.f8518g = z6;
        this.f8519h = zzcfVar;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x009b: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:156), block:B:44:0x009a */
    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        RemoteException e6;
        Bundle bundle2;
        zzee zzeeVar;
        Bundle bundle3 = new Bundle();
        try {
            try {
                n8 n8Var = this.f8520i;
                zzeeVar = n8Var.f8489d;
                if (zzeeVar == null) {
                    n8Var.f8546a.b().r().c("Failed to get user properties; not connected to service", this.f8515b, this.f8516e);
                    this.f8520i.f8546a.N().F(this.f8519h, bundle3);
                    return;
                }
                t1.e.m(this.f8517f);
                List<zzlc> i02 = zzeeVar.i0(this.f8515b, this.f8516e, this.f8518g, this.f8517f);
                bundle = new Bundle();
                if (i02 != null) {
                    for (zzlc zzlcVar : i02) {
                        String str = zzlcVar.f8908h;
                        if (str != null) {
                            bundle.putString(zzlcVar.f8905e, str);
                        } else {
                            Long l6 = zzlcVar.f8907g;
                            if (l6 != null) {
                                bundle.putLong(zzlcVar.f8905e, l6.longValue());
                            } else {
                                Double d6 = zzlcVar.f8910j;
                                if (d6 != null) {
                                    bundle.putDouble(zzlcVar.f8905e, d6.doubleValue());
                                }
                            }
                        }
                    }
                }
                try {
                    this.f8520i.E();
                    this.f8520i.f8546a.N().F(this.f8519h, bundle);
                } catch (RemoteException e7) {
                    e6 = e7;
                    this.f8520i.f8546a.b().r().c("Failed to get user properties; remote exception", this.f8515b, e6);
                    this.f8520i.f8546a.N().F(this.f8519h, bundle);
                }
            } catch (Throwable th) {
                th = th;
                bundle3 = bundle2;
                this.f8520i.f8546a.N().F(this.f8519h, bundle3);
                throw th;
            }
        } catch (RemoteException e8) {
            bundle = bundle3;
            e6 = e8;
        } catch (Throwable th2) {
            th = th2;
            this.f8520i.f8546a.N().F(this.f8519h, bundle3);
            throw th;
        }
    }
}
