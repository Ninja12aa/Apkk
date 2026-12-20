package com.google.maps.android.ktx.utils;

import aa.k;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Polyline;
import com.google.maps.android.PolyUtil;
import com.google.maps.android.SphericalUtil;

/* loaded from: classes2.dex */
public final class PolylineKt {
    public static final boolean contains(Polyline polyline, LatLng latLng, double d10) {
        k.f(polyline, "<this>");
        k.f(latLng, "latLng");
        return PolyUtil.isLocationOnPath(latLng, polyline.getPoints(), polyline.isGeodesic(), d10);
    }

    public static /* synthetic */ boolean contains$default(Polyline polyline, LatLng latLng, double d10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            d10 = 0.1d;
        }
        k.f(polyline, "<this>");
        k.f(latLng, "latLng");
        return PolyUtil.isLocationOnPath(latLng, polyline.getPoints(), polyline.isGeodesic(), d10);
    }

    public static final double getSphericalPathLength(Polyline polyline) {
        k.f(polyline, "<this>");
        return SphericalUtil.computeLength(polyline.getPoints());
    }
}
