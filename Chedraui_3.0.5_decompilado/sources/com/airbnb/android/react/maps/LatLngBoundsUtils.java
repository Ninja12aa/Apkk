package com.airbnb.android.react.maps;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* loaded from: classes.dex */
public class LatLngBoundsUtils {
    public static boolean BoundsAreDifferent(LatLngBounds a, LatLngBounds b) {
        LatLng center = a.getCenter();
        double d = center.latitude;
        double d2 = center.longitude;
        double d3 = a.northeast.latitude - a.southwest.latitude;
        double d4 = a.northeast.longitude - a.southwest.longitude;
        LatLng center2 = b.getCenter();
        double d5 = center2.latitude;
        double d6 = center2.longitude;
        double d7 = b.northeast.latitude - b.southwest.latitude;
        double d8 = b.northeast.longitude - b.southwest.longitude;
        double LatitudeEpsilon = LatitudeEpsilon(a, b);
        double LongitudeEpsilon = LongitudeEpsilon(a, b);
        return different(d, d5, LatitudeEpsilon) || different(d2, d6, LongitudeEpsilon) || different(d3, d7, LatitudeEpsilon) || different(d4, d8, LongitudeEpsilon);
    }

    private static boolean different(double a, double b, double epsilon) {
        return Math.abs(a - b) > epsilon;
    }

    private static double LatitudeEpsilon(LatLngBounds a, LatLngBounds b) {
        return Math.min(Math.abs(a.northeast.latitude - a.southwest.latitude), Math.abs(b.northeast.latitude - b.southwest.latitude)) / 2560.0d;
    }

    private static double LongitudeEpsilon(LatLngBounds a, LatLngBounds b) {
        return Math.min(Math.abs(a.northeast.longitude - a.southwest.longitude), Math.abs(b.northeast.longitude - b.southwest.longitude)) / 2560.0d;
    }
}
