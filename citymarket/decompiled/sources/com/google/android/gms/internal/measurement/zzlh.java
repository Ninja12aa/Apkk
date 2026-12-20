package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzlh implements zzlg {
    public static final zzfh<Boolean> zza;
    public static final zzfh<Boolean> zzb;
    public static final zzfh<Boolean> zzc;
    public static final zzfh<Long> zzd;
    public static final zzfh<Long> zze;

    static {
        zzff zzffVar = new zzff(zzey.zza("com.google.android.gms.measurement"));
        zza = zzffVar.zzb("measurement.client.consent_state_v1", true);
        zzb = zzffVar.zzb("measurement.client.3p_consent_state_v1", true);
        zzc = zzffVar.zzb("measurement.service.consent_state_v1_W36", true);
        zzd = zzffVar.zza("measurement.id.service.consent_state_v1_W36", 0L);
        zze = zzffVar.zza("measurement.service.storage_consent_support_version", 203590L);
    }

    @Override // com.google.android.gms.internal.measurement.zzlg
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzlg
    public final boolean zzb() {
        return zza.zze().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzlg
    public final boolean zzc() {
        return zzb.zze().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzlg
    public final boolean zzd() {
        return zzc.zze().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzlg
    public final long zze() {
        return zze.zze().longValue();
    }
}
