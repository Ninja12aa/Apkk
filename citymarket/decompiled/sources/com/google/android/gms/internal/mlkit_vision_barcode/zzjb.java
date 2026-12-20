package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.location.places.Place;
import com.google.firebase.encoders.annotations.Encodable;

@Encodable
/* loaded from: classes.dex */
public final class zzjb {
    private final zzkk zza;
    private final zziy zzb;
    private final Boolean zzc;
    private final zzjl zzd;
    private final zzeb zze;

    /* synthetic */ zzjb(zzja zzjaVar, zziz zzizVar) {
        zzkk zzkkVar;
        zziy zziyVar;
        Boolean bool;
        zzjl zzjlVar;
        zzeb zzebVar;
        zzkkVar = zzjaVar.zza;
        this.zza = zzkkVar;
        zziyVar = zzjaVar.zzb;
        this.zzb = zziyVar;
        bool = zzjaVar.zzc;
        this.zzc = bool;
        zzjlVar = zzjaVar.zzd;
        this.zzd = zzjlVar;
        zzebVar = zzjaVar.zze;
        this.zze = zzebVar;
    }

    @zzdm(zza = 1)
    public final zzkk zza() {
        return this.zza;
    }

    @zzdm(zza = 2)
    public final zziy zzb() {
        return this.zzb;
    }

    @zzdm(zza = Place.TYPE_FLORIST)
    public final Boolean zzc() {
        return this.zzc;
    }

    @zzdm(zza = 7)
    public final zzjl zzd() {
        return this.zzd;
    }

    @zzdm(zza = 33)
    public final zzeb zze() {
        return this.zze;
    }
}
