package com.google.android.gms.location.places;

import com.google.android.gms.location.places.internal.zzy;

/* loaded from: classes2.dex */
public final class zzf extends zzy {
    private final zzg zzn;
    private final zze zzo;

    public zzf(zze zzeVar) {
        this.zzn = null;
        this.zzo = zzeVar;
    }

    @Override // com.google.android.gms.location.places.internal.zzv
    public final void zzb(PlacePhotoMetadataResult placePhotoMetadataResult) {
        this.zzn.setResult((zzg) placePhotoMetadataResult);
    }

    public zzf(zzg zzgVar) {
        this.zzn = zzgVar;
        this.zzo = null;
    }

    @Override // com.google.android.gms.location.places.internal.zzv
    public final void zzb(PlacePhotoResult placePhotoResult) {
        this.zzo.setResult((zze) placePhotoResult);
    }
}
