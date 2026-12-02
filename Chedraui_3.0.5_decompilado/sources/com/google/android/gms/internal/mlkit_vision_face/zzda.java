package com.google.android.gms.internal.mlkit_vision_face;

/* compiled from: com.google.android.gms:play-services-mlkit-face-detection@@16.2.0 */
/* loaded from: classes.dex */
public final class zzda {
    private zzdc zza;
    private Integer zzb;
    private zzhw zzc;

    public final zzda zza(Integer num) {
        this.zzb = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final zzda zzb(zzhw zzhwVar) {
        this.zzc = zzhwVar;
        return this;
    }

    public final zzda zzc(zzdc zzdcVar) {
        this.zza = zzdcVar;
        return this;
    }

    public final zzdd zze() {
        return new zzdd(this, null);
    }
}
