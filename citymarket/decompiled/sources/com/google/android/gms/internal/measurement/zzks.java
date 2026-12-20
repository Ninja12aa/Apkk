package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzks implements zzkr {
    public static final zzfh<Boolean> zza;
    public static final zzfh<Boolean> zzb;

    static {
        zzff zzffVar = new zzff(zzey.zza("com.google.android.gms.measurement"));
        zza = zzffVar.zzb("measurement.androidId.delete_feature", true);
        zzb = zzffVar.zzb("measurement.log_androidId_enabled", false);
    }

    @Override // com.google.android.gms.internal.measurement.zzkr
    public final boolean zza() {
        return zza.zze().booleanValue();
    }
}
