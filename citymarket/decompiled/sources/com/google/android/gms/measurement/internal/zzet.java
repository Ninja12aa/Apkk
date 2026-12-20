package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzet implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzeu zzb;

    zzet(zzeu zzeuVar, boolean z10) {
        this.zzb = zzeuVar;
        this.zza = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzki zzkiVar;
        zzkiVar = this.zzb.zzb;
        zzkiVar.zzW(this.zza);
    }
}
