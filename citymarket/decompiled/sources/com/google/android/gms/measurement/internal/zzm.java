package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzm implements Runnable {
    final /* synthetic */ com.google.android.gms.internal.measurement.zzt zza;
    final /* synthetic */ AppMeasurementDynamiteService zzb;

    zzm(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.zzt zztVar) {
        this.zzb = appMeasurementDynamiteService;
        this.zza = zztVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.zzl().zzah(this.zza, this.zzb.zza.zzE());
    }
}
