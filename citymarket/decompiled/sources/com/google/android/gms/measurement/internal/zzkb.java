package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzkb implements Runnable {
    final /* synthetic */ zzkj zza;
    final /* synthetic */ zzki zzb;

    zzkb(zzki zzkiVar, zzkj zzkjVar) {
        this.zzb = zzkiVar;
        this.zza = zzkjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzki.zzX(this.zzb, this.zza);
        this.zzb.zzc();
    }
}
