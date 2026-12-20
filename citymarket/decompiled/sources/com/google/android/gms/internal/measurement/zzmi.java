package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzmi implements zzmh {
    public static final zzfh<Boolean> zza = new zzff(zzey.zza("com.google.android.gms.measurement")).zzb("measurement.ga.ga_app_id", false);

    @Override // com.google.android.gms.internal.measurement.zzmh
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzmh
    public final boolean zzb() {
        return zza.zze().booleanValue();
    }
}
