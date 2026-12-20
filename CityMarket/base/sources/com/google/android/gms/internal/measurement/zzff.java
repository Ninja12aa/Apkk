package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public enum zzff {
    STORAGE(zzfg.AD_STORAGE, zzfg.ANALYTICS_STORAGE),
    DMA(zzfg.AD_USER_DATA);

    private final zzfg[] zzc;

    zzff(zzfg... zzfgVarArr) {
        this.zzc = zzfgVarArr;
    }

    public final zzfg[] zza() {
        return this.zzc;
    }

    public final /* synthetic */ zzfg[] zzb() {
        return this.zzc;
    }
}
