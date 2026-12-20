package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzqb {
    private Long zza;
    private Long zzb;
    private Long zzc;
    private Long zzd;
    private Long zze;
    private Long zzf;

    public final zzqb zza(Long l9) {
        this.zzc = Long.valueOf(l9.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzqb zzb(Long l9) {
        this.zzd = Long.valueOf(l9.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzqb zzc(Long l9) {
        this.zza = Long.valueOf(l9.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzqb zzd(Long l9) {
        this.zze = Long.valueOf(l9.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzqb zze(Long l9) {
        this.zzb = Long.valueOf(l9.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzqb zzf(Long l9) {
        this.zzf = Long.valueOf(l9.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzqd zzg() {
        return new zzqd(this, null);
    }
}
