package com.google.android.gms.internal.mlkit_vision_face;

/* compiled from: com.google.android.gms:play-services-mlkit-face-detection@@16.2.0 */
/* loaded from: classes.dex */
public final class zzdb {
    private zzis zza;
    private Boolean zzb;
    private zzie zzc;
    private Integer zzd;
    private Integer zze;

    public final zzdb zza(Integer num) {
        this.zzd = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final zzdb zzb(zzie zzieVar) {
        this.zzc = zzieVar;
        return this;
    }

    public final zzdb zzc(zzis zzisVar) {
        this.zza = zzisVar;
        return this;
    }

    public final zzdb zzd(Boolean bool) {
        this.zzb = bool;
        return this;
    }

    public final zzdb zze(Integer num) {
        this.zze = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final zzdc zzf() {
        return new zzdc(this, null);
    }
}
