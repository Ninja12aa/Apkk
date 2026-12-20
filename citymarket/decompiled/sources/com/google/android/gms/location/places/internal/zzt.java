package com.google.android.gms.location.places.internal;

import android.os.IInterface;
import com.google.android.gms.location.places.AddPlaceRequest;
import com.google.android.gms.location.places.AutocompleteFilter;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.List;

/* loaded from: classes2.dex */
public interface zzt extends IInterface {
    void zzb(AddPlaceRequest addPlaceRequest, zzau zzauVar, zzx zzxVar);

    void zzb(String str, int i10, int i11, int i12, zzau zzauVar, zzv zzvVar);

    void zzb(String str, zzau zzauVar, zzv zzvVar);

    void zzb(String str, LatLngBounds latLngBounds, int i10, AutocompleteFilter autocompleteFilter, zzau zzauVar, zzx zzxVar);

    void zzb(List<String> list, zzau zzauVar, zzx zzxVar);
}
