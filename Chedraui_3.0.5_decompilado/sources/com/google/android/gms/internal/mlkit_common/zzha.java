package com.google.android.gms.internal.mlkit_common;

/* compiled from: com.google.mlkit:common@@17.2.0 */
/* loaded from: classes.dex */
public final class zzha {
    private zzhl zza;
    private Long zzb;
    private zzgu zzc;
    private Long zzd;
    private zzhb zze;
    private Long zzf;

    public static /* synthetic */ zzgu zza(zzha zzhaVar) {
        return zzhaVar.zzc;
    }

    public static /* synthetic */ zzhb zzh(zzha zzhaVar) {
        return zzhaVar.zze;
    }

    public static /* synthetic */ zzhl zzj(zzha zzhaVar) {
        return zzhaVar.zza;
    }

    public static /* synthetic */ Long zzk(zzha zzhaVar) {
        return zzhaVar.zzb;
    }

    public static /* synthetic */ Long zzl(zzha zzhaVar) {
        return zzhaVar.zzd;
    }

    public static /* synthetic */ Long zzm(zzha zzhaVar) {
        return zzhaVar.zzf;
    }

    public final zzha zzb(Long l) {
        this.zzf = l;
        return this;
    }

    public final zzha zzc(zzhb zzhbVar) {
        this.zze = zzhbVar;
        return this;
    }

    public final zzha zzd(zzgu zzguVar) {
        this.zzc = zzguVar;
        return this;
    }

    public final zzha zze(Long l) {
        this.zzd = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzha zzf(zzhl zzhlVar) {
        this.zza = zzhlVar;
        return this;
    }

    public final zzha zzg(Long l) {
        this.zzb = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzhc zzi() {
        return new zzhc(this, null);
    }
}
