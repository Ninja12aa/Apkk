package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzjj implements Runnable {
    final /* synthetic */ zzki zza;
    final /* synthetic */ Runnable zzb;

    zzjj(zzjl zzjlVar, zzki zzkiVar, Runnable runnable) {
        this.zza = zzkiVar;
        this.zzb = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzH();
        this.zza.zzG(this.zzb);
        this.zza.zzC();
    }
}
