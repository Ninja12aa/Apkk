package com.google.maps.android.ktx.utils;

import aa.k;
import com.google.android.gms.maps.model.LatLng;
import com.google.maps.android.PolyUtil;
import com.google.maps.android.SphericalUtil;
import java.util.List;

/* loaded from: classes2.dex */
public final class LatLngKt {
    public static final double component1(LatLng latLng) {
        k.f(latLng, "<this>");
        return latLng.latitude;
    }

    public static final double component2(LatLng latLng) {
        k.f(latLng, "<this>");
        return latLng.longitude;
    }

    public static final LatLng computeSphericalOffsetOrigin(LatLng latLng, double d10, double d11) {
        k.f(latLng, "<this>");
        return SphericalUtil.computeOffsetOrigin(latLng, d10, d11);
    }

    public static final boolean containsLocation(List<LatLng> list, LatLng latLng, boolean z10) {
        k.f(list, "<this>");
        k.f(latLng, "latLng");
        return PolyUtil.containsLocation(latLng, list, z10);
    }

    public static final boolean isClosedPolygon(List<LatLng> list) {
        k.f(list, "<this>");
        return PolyUtil.isClosedPolygon(list);
    }

    public static final boolean isLocationOnPath(List<LatLng> list, LatLng latLng, boolean z10, double d10) {
        k.f(list, "<this>");
        k.f(latLng, "latLng");
        return PolyUtil.isLocationOnPath(latLng, list, z10, d10);
    }

    public static /* synthetic */ boolean isLocationOnPath$default(List list, LatLng latLng, boolean z10, double d10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            d10 = 0.1d;
        }
        k.f(list, "<this>");
        k.f(latLng, "latLng");
        return PolyUtil.isLocationOnPath(latLng, list, z10, d10);
    }

    public static final boolean isOnEdge(List<LatLng> list, LatLng latLng, boolean z10, double d10) {
        k.f(list, "<this>");
        k.f(latLng, "latLng");
        return PolyUtil.isLocationOnEdge(latLng, list, z10, d10);
    }

    public static /* synthetic */ boolean isOnEdge$default(List list, LatLng latLng, boolean z10, double d10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            d10 = 0.1d;
        }
        k.f(list, "<this>");
        k.f(latLng, "latLng");
        return PolyUtil.isLocationOnEdge(latLng, list, z10, d10);
    }

    public static final String latLngListEncode(List<LatLng> list) {
        k.f(list, "<this>");
        String encode = PolyUtil.encode(list);
        k.e(encode, "encode(this)");
        return encode;
    }

    public static final List<LatLng> simplify(List<LatLng> list, double d10) {
        k.f(list, "<this>");
        List<LatLng> simplify = PolyUtil.simplify(list, d10);
        k.e(simplify, "simplify(this, tolerance)");
        return simplify;
    }

    public static final double sphericalDistance(LatLng latLng, LatLng latLng2) {
        k.f(latLng, "<this>");
        k.f(latLng2, "to");
        return SphericalUtil.computeDistanceBetween(latLng, latLng2);
    }

    public static final double sphericalHeading(LatLng latLng, LatLng latLng2) {
        k.f(latLng, "<this>");
        k.f(latLng2, "toLatLng");
        return SphericalUtil.computeHeading(latLng, latLng2);
    }

    public static final double sphericalPathLength(List<LatLng> list) {
        k.f(list, "<this>");
        return SphericalUtil.computeLength(list);
    }

    public static final double sphericalPolygonArea(List<LatLng> list) {
        k.f(list, "<this>");
        return SphericalUtil.computeArea(list);
    }

    public static final double sphericalPolygonSignedArea(List<LatLng> list) {
        k.f(list, "<this>");
        return SphericalUtil.computeSignedArea(list);
    }

    public static final List<LatLng> toLatLngList(String str) {
        k.f(str, "<this>");
        List<LatLng> decode = PolyUtil.decode(str);
        k.e(decode, "decode(this)");
        return decode;
    }

    public static final LatLng withSphericalLinearInterpolation(LatLng latLng, LatLng latLng2, double d10) {
        k.f(latLng, "<this>");
        k.f(latLng2, "to");
        LatLng interpolate = SphericalUtil.interpolate(latLng, latLng2, d10);
        k.e(interpolate, "interpolate(this, to, fraction)");
        return interpolate;
    }

    public static final LatLng withSphericalOffset(LatLng latLng, double d10, double d11) {
        k.f(latLng, "<this>");
        LatLng computeOffset = SphericalUtil.computeOffset(latLng, d10, d11);
        k.e(computeOffset, "computeOffset(this, distance, heading)");
        return computeOffset;
    }
}
