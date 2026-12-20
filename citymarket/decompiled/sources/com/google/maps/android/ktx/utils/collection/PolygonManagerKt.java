package com.google.maps.android.ktx.utils.collection;

import aa.k;
import com.google.android.gms.maps.model.Polygon;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.maps.android.collections.PolygonManager;
import z9.l;

/* loaded from: classes2.dex */
public final class PolygonManagerKt {
    public static final Polygon addPolygon(PolygonManager.Collection collection, l lVar) {
        k.f(collection, "<this>");
        k.f(lVar, "optionsActions");
        PolygonOptions polygonOptions = new PolygonOptions();
        lVar.j(polygonOptions);
        Polygon addPolygon = collection.addPolygon(polygonOptions);
        k.e(addPolygon, "this.addPolygon(\n       …ply(optionsActions)\n    )");
        return addPolygon;
    }
}
