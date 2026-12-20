package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzfo implements Runnable {
    final /* synthetic */ zzgr zza;
    final /* synthetic */ zzfp zzb;

    zzfo(zzfp zzfpVar, zzgr zzgrVar) {
        this.zzb = zzfpVar;
        this.zza = zzgrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfp.zzO(this.zzb, this.zza);
        this.zzb.zza(this.zza.zzg);
    }
}
