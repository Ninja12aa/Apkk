package com.google.android.gms.internal.mlkit_vision_face;

/* compiled from: com.google.android.gms:play-services-mlkit-face-detection@@16.2.0 */
/* loaded from: classes.dex */
public final class zzjh {
    private zzim zza;
    private zzii zzb;
    private zzie zzc;
    private Integer zzd;
    private Integer zze;

    public final zzjh zzd(Integer num) {
        this.zzd = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final zzjh zze(zzie zzieVar) {
        this.zzc = zzieVar;
        return this;
    }

    public final zzjh zzf(zzii zziiVar) {
        this.zzb = zziiVar;
        return this;
    }

    public final zzjh zzg(zzim zzimVar) {
        this.zza = zzimVar;
        return this;
    }

    public final zzjh zzh(Integer num) {
        this.zze = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final zzji zzi() {
        return new zzji(this, null);
    }
}
