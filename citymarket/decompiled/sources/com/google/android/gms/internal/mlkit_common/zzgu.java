package com.google.android.gms.internal.mlkit_common;

import com.google.android.gms.location.places.Place;
import com.google.firebase.encoders.annotations.Encodable;

@Encodable
/* loaded from: classes.dex */
public final class zzgu {
    private final zzii zza;
    private final zzgr zzb;
    private final zzgy zzc;
    private final zzgk zzd;
    private final zzgc zze;
    private final zzgp zzf;

    /* synthetic */ zzgu(zzgt zzgtVar, zzgs zzgsVar) {
        zzii zziiVar;
        zzgr zzgrVar;
        zzgy zzgyVar;
        zzgk zzgkVar;
        zzgc zzgcVar;
        zzgp zzgpVar;
        zziiVar = zzgtVar.zza;
        this.zza = zziiVar;
        zzgrVar = zzgtVar.zzb;
        this.zzb = zzgrVar;
        zzgyVar = zzgtVar.zzc;
        this.zzc = zzgyVar;
        zzgkVar = zzgtVar.zzd;
        this.zzd = zzgkVar;
        zzgcVar = zzgtVar.zze;
        this.zze = zzgcVar;
        zzgpVar = zzgtVar.zzf;
        this.zzf = zzgpVar;
    }

    @zzbi(zza = 1)
    public final zzii zza() {
        return this.zza;
    }

    @zzbi(zza = 2)
    public final zzgr zzb() {
        return this.zzb;
    }

    @zzbi(zza = 3)
    public final zzgy zzc() {
        return this.zzc;
    }

    @zzbi(zza = Place.TYPE_FUNERAL_HOME)
    public final zzgk zzd() {
        return this.zzd;
    }

    @zzbi(zza = Place.TYPE_FURNITURE_STORE)
    public final zzgc zze() {
        return this.zze;
    }

    @zzbi(zza = Place.TYPE_INSURANCE_AGENCY)
    public final zzgp zzf() {
        return this.zzf;
    }
}
