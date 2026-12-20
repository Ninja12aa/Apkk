package com.google.android.gms.location.places.internal;

import android.os.Parcel;
import com.google.android.gms.location.places.PlacePhotoMetadataResult;
import com.google.android.gms.location.places.PlacePhotoResult;

/* loaded from: classes2.dex */
public abstract class zzy extends com.google.android.gms.internal.places.zzb implements zzv {
    public zzy() {
        super("com.google.android.gms.location.places.internal.IPhotosCallbacks");
    }

    @Override // com.google.android.gms.internal.places.zzb
    protected final boolean dispatchTransaction(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 2) {
            zzb((PlacePhotoResult) com.google.android.gms.internal.places.zze.zzb(parcel, PlacePhotoResult.CREATOR));
            return true;
        }
        if (i10 != 3) {
            return false;
        }
        zzb((PlacePhotoMetadataResult) com.google.android.gms.internal.places.zze.zzb(parcel, PlacePhotoMetadataResult.CREATOR));
        return true;
    }
}
