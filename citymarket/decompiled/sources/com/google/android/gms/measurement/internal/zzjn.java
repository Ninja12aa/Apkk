package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzjn implements Runnable {
    final /* synthetic */ long zza;
    final /* synthetic */ zzju zzb;

    zzjn(zzju zzjuVar, long j10) {
        this.zzb = zzjuVar;
        this.zza = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzju.zzi(this.zzb, this.zza);
    }
}
