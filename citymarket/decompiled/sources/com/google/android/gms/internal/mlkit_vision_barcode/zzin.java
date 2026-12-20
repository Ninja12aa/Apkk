package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.common.api.Api;

/* loaded from: classes.dex */
public final class zzin {
    private zzio zza;
    private Integer zzb;

    public final zzin zza(zzio zzioVar) {
        this.zza = zzioVar;
        return this;
    }

    public final zzin zzb(Integer num) {
        this.zzb = Integer.valueOf(num.intValue() & Api.BaseClientBuilder.API_PRIORITY_OTHER);
        return this;
    }

    public final zzip zzc() {
        return new zzip(this, null);
    }
}
