package com.google.maps.android.ktx.utils;

import aa.k;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Polygon;
import com.google.maps.android.PolyUtil;
import com.google.maps.android.SphericalUtil;

/* loaded from: classes2.dex */
public final class PolygonKt {
    public static final boolean contains(Polygon polygon, LatLng latLng) {
        k.f(polygon, "<this>");
        k.f(latLng, "latLng");
        return PolyUtil.containsLocation(latLng, polygon.getPoints(), polygon.isGeodesic());
    }

    public static final double getArea(Polygon polygon) {
        k.f(polygon, "<this>");
        return SphericalUtil.computeArea(polygon.getPoints());
    }

    public static final double getSignedArea(Polygon polygon) {
        k.f(polygon, "<this>");
        return SphericalUtil.computeSignedArea(polygon.getPoints());
    }

    public static final boolean isOnEdge(Polygon polygon, LatLng latLng, double d10) {
        k.f(polygon, "<this>");
        k.f(latLng, "latLng");
        return PolyUtil.isLocationOnEdge(latLng, polygon.getPoints(), polygon.isGeodesic(), d10);
    }

    public static /* synthetic */ boolean isOnEdge$default(Polygon polygon, LatLng latLng, double d10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            d10 = 0.1d;
        }
        k.f(polygon, "<this>");
        k.f(latLng, "latLng");
        return PolyUtil.isLocationOnEdge(latLng, polygon.getPoints(), polygon.isGeodesic(), d10);
    }
}
