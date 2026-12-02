package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzng implements zznd {
    private static final zzgz zza;
    private static final zzgz zzb;

    static {
        zzhh zza2 = new zzhh(zzgw.zza("com.google.android.gms.measurement")).zzb().zza();
        zza = zza2.zza("measurement.consent_regional_defaults.client2", false);
        zzb = zza2.zza("measurement.consent_regional_defaults.service", false);
        zza2.zza("measurement.id.consent_regional_defaults.service", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final boolean zzb() {
        return ((Boolean) zza.zza()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    public final boolean zzc() {
        return ((Boolean) zzb.zza()).booleanValue();
    }
}
