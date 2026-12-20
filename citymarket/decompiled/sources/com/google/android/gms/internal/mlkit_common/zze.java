package com.google.android.gms.internal.mlkit_common;

/* loaded from: classes.dex */
public final class zze {
    private final zzah<zzp> zza = zzak.zzk();
    private Boolean zzb;

    private zze() {
    }

    public final zze zza() {
        zzz.zza(this.zzb == null, "A SourcePolicy can only set internal() or external() once.");
        this.zzb = Boolean.TRUE;
        return this;
    }

    public final zze zzb() {
        zzz.zza(this.zzb == null, "A SourcePolicy can only set internal() or external() once.");
        this.zzb = Boolean.FALSE;
        return this;
    }

    public final zzf zzc() {
        Boolean bool = this.zzb;
        if (bool == null) {
            throw new NullPointerException("Must call internal() or external() when building a SourcePolicy.");
        }
        return new zzf(bool.booleanValue(), false, this.zza.zzc(), null);
    }

    /* synthetic */ zze(zzd zzdVar) {
    }
}
