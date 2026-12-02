package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzml implements Runnable {
    long zza;
    long zzb;
    final /* synthetic */ zzmm zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzml(zzmm zzmmVar, long j, long j2) {
        this.zzc = zzmmVar;
        this.zza = j;
        this.zzb = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zza.zzl().zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzmo
            @Override // java.lang.Runnable
            public final void run() {
                zzml zzmlVar = zzml.this;
                zzmm zzmmVar = zzmlVar.zzc;
                long j = zzmlVar.zza;
                long j2 = zzmlVar.zzb;
                zzmmVar.zza.zzt();
                zzmmVar.zza.zzj().zzc().zza("Application going to the background");
                zzmmVar.zza.zzk().zzn.zza(true);
                zzmmVar.zza.zza(true);
                if (!zzmmVar.zza.zze().zzv()) {
                    if (zzmmVar.zza.zze().zza(zzbf.zzch)) {
                        zzmmVar.zza.zza(false, false, j2);
                        zzmmVar.zza.zzb.zzb(j2);
                    } else {
                        zzmmVar.zza.zzb.zzb(j2);
                        zzmmVar.zza.zza(false, false, j2);
                    }
                }
                zzmmVar.zza.zzj().zzn().zza("Application backgrounded at: timestamp_millis", Long.valueOf(j));
            }
        });
    }
}
