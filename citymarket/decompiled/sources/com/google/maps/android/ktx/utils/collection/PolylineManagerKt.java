package com.google.maps.android.ktx.utils.collection;

import aa.k;
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.maps.android.collections.PolylineManager;
import z9.l;

/* loaded from: classes2.dex */
public final class PolylineManagerKt {
    public static final Polyline addPolyline(PolylineManager.Collection collection, l lVar) {
        k.f(collection, "<this>");
        k.f(lVar, "optionsActions");
        PolylineOptions polylineOptions = new PolylineOptions();
        lVar.j(polylineOptions);
        Polyline addPolyline = collection.addPolyline(polylineOptions);
        k.e(addPolyline, "this.addPolyline(\n      …ply(optionsActions)\n    )");
        return addPolyline;
    }
}
