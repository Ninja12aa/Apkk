package com.google.android.gms.internal.mlkit_vision_common;

import com.google.android.gms.location.places.Place;
import com.google.firebase.encoders.annotations.Encodable;

@Encodable
/* loaded from: classes.dex */
public final class zzfs {
    private final zzgx zza;
    private final zzfp zzb;
    private final zzfl zzc;

    /* synthetic */ zzfs(zzfr zzfrVar, zzfq zzfqVar) {
        zzgx zzgxVar;
        zzfp zzfpVar;
        zzfl zzflVar;
        zzgxVar = zzfrVar.zza;
        this.zza = zzgxVar;
        zzfpVar = zzfrVar.zzb;
        this.zzb = zzfpVar;
        zzflVar = zzfrVar.zzc;
        this.zzc = zzflVar;
    }

    @zzak(zza = 1)
    public final zzgx zza() {
        return this.zza;
    }

    @zzak(zza = 2)
    public final zzfp zzb() {
        return this.zzb;
    }

    @zzak(zza = Place.TYPE_HOSPITAL)
    public final zzfl zzc() {
        return this.zzc;
    }
}
