package com.google.maps.android.ktx.utils.collection;

import aa.k;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.maps.android.collections.MarkerManager;
import z9.l;

/* loaded from: classes2.dex */
public final class MarkerManagerKt {
    public static final Marker addMarker(MarkerManager.Collection collection, l lVar) {
        k.f(collection, "<this>");
        k.f(lVar, "optionsActions");
        MarkerOptions markerOptions = new MarkerOptions();
        lVar.j(markerOptions);
        Marker addMarker = collection.addMarker(markerOptions);
        k.e(addMarker, "addMarker");
        return addMarker;
    }
}
