package com.google.android.gms.internal.measurement;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class zzdt implements Runnable {
    final long zzh;
    final long zzi;
    final boolean zzj;
    final /* synthetic */ zzee zzk;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdt(zzee zzeeVar, boolean z6) {
        this.zzk = zzeeVar;
        this.zzh = zzeeVar.zza.a();
        this.zzi = zzeeVar.zza.b();
        this.zzj = z6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z6;
        z6 = this.zzk.zzh;
        if (z6) {
            zzb();
            return;
        }
        try {
            zza();
        } catch (Exception e6) {
            this.zzk.zzS(e6, false, this.zzj);
            zzb();
        }
    }

    abstract void zza();

    protected void zzb() {
    }
}
