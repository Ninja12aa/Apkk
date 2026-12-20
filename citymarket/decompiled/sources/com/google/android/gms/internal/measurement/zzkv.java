package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzkv implements zzku {
    public static final zzfh<Boolean> zza;
    public static final zzfh<Boolean> zzb;
    public static final zzfh<Long> zzc;

    static {
        zzff zzffVar = new zzff(zzey.zza("com.google.android.gms.measurement"));
        zza = zzffVar.zzb("measurement.frontend.directly_maybe_log_error_events", false);
        zzb = zzffVar.zzb("measurement.upload.directly_maybe_log_error_events", true);
        zzc = zzffVar.zza("measurement.id.frontend.directly_maybe_log_error_events", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.zzku
    public final boolean zza() {
        return zza.zze().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzku
    public final boolean zzb() {
        return zzb.zze().booleanValue();
    }
}
