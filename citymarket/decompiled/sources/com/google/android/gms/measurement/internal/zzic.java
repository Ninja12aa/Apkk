package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzic implements Runnable {
    final /* synthetic */ long zza;
    final /* synthetic */ zzif zzb;

    zzic(zzif zzifVar, long j10) {
        this.zzb = zzifVar;
        this.zza = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzs.zzB().zzc(this.zza);
        this.zzb.zza = null;
    }
}
