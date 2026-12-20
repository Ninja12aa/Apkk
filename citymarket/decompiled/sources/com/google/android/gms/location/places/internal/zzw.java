package com.google.android.gms.location.places.internal;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.location.places.AddPlaceRequest;
import com.google.android.gms.location.places.AutocompleteFilter;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.List;

/* loaded from: classes2.dex */
public final class zzw extends com.google.android.gms.internal.places.zzc implements zzt {
    zzw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.places.internal.IGooglePlacesService");
    }

    @Override // com.google.android.gms.location.places.internal.zzt
    public final void zzb(AddPlaceRequest addPlaceRequest, zzau zzauVar, zzx zzxVar) {
        Parcel zzb = zzb();
        com.google.android.gms.internal.places.zze.zzb(zzb, addPlaceRequest);
        com.google.android.gms.internal.places.zze.zzb(zzb, zzauVar);
        com.google.android.gms.internal.places.zze.zzb(zzb, zzxVar);
        zzb(14, zzb);
    }

    @Override // com.google.android.gms.location.places.internal.zzt
    public final void zzb(String str, int i10, int i11, int i12, zzau zzauVar, zzv zzvVar) {
        Parcel zzb = zzb();
        zzb.writeString(str);
        zzb.writeInt(i10);
        zzb.writeInt(i11);
        zzb.writeInt(i12);
        com.google.android.gms.internal.places.zze.zzb(zzb, zzauVar);
        com.google.android.gms.internal.places.zze.zzb(zzb, zzvVar);
        zzb(20, zzb);
    }

    @Override // com.google.android.gms.location.places.internal.zzt
    public final void zzb(String str, zzau zzauVar, zzv zzvVar) {
        Parcel zzb = zzb();
        zzb.writeString(str);
        com.google.android.gms.internal.places.zze.zzb(zzb, zzauVar);
        com.google.android.gms.internal.places.zze.zzb(zzb, zzvVar);
        zzb(19, zzb);
    }

    @Override // com.google.android.gms.location.places.internal.zzt
    public final void zzb(String str, LatLngBounds latLngBounds, int i10, AutocompleteFilter autocompleteFilter, zzau zzauVar, zzx zzxVar) {
        Parcel zzb = zzb();
        zzb.writeString(str);
        com.google.android.gms.internal.places.zze.zzb(zzb, latLngBounds);
        zzb.writeInt(i10);
        com.google.android.gms.internal.places.zze.zzb(zzb, autocompleteFilter);
        com.google.android.gms.internal.places.zze.zzb(zzb, zzauVar);
        com.google.android.gms.internal.places.zze.zzb(zzb, zzxVar);
        zzb(28, zzb);
    }

    @Override // com.google.android.gms.location.places.internal.zzt
    public final void zzb(List<String> list, zzau zzauVar, zzx zzxVar) {
        Parcel zzb = zzb();
        zzb.writeStringList(list);
        com.google.android.gms.internal.places.zze.zzb(zzb, zzauVar);
        com.google.android.gms.internal.places.zze.zzb(zzb, zzxVar);
        zzb(17, zzb);
    }
}
