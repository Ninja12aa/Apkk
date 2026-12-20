package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.common.api.Api;

/* loaded from: classes.dex */
public final class zzdy {
    private zzea zza;
    private Integer zzb;
    private zzik zzc;

    public final zzdy zza(zzea zzeaVar) {
        this.zza = zzeaVar;
        return this;
    }

    public final zzdy zzb(Integer num) {
        this.zzb = Integer.valueOf(num.intValue() & Api.BaseClientBuilder.API_PRIORITY_OTHER);
        return this;
    }

    public final zzdy zzc(zzik zzikVar) {
        this.zzc = zzikVar;
        return this;
    }

    public final zzeb zzd() {
        return new zzeb(this, null);
    }
}
