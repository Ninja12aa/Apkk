package com.google.maps.android.ktx.utils.geojson;

import aa.k;
import android.content.Context;
import com.google.android.gms.maps.GoogleMap;
import com.google.maps.android.collections.GroundOverlayManager;
import com.google.maps.android.collections.MarkerManager;
import com.google.maps.android.collections.PolygonManager;
import com.google.maps.android.collections.PolylineManager;
import com.google.maps.android.data.geojson.GeoJsonLayer;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class GeoJsonKt {
    public static final GeoJsonLayer geoJsonLayer(GoogleMap googleMap, int i10, Context context, MarkerManager markerManager, PolygonManager polygonManager, PolylineManager polylineManager, GroundOverlayManager groundOverlayManager) {
        k.f(googleMap, "map");
        k.f(context, "context");
        return new GeoJsonLayer(googleMap, i10, context, markerManager, polygonManager, polylineManager, groundOverlayManager);
    }

    public static /* synthetic */ GeoJsonLayer geoJsonLayer$default(GoogleMap googleMap, int i10, Context context, MarkerManager markerManager, PolygonManager polygonManager, PolylineManager polylineManager, GroundOverlayManager groundOverlayManager, int i11, Object obj) {
        MarkerManager markerManager2 = (i11 & 8) != 0 ? null : markerManager;
        PolygonManager polygonManager2 = (i11 & 16) != 0 ? null : polygonManager;
        PolylineManager polylineManager2 = (i11 & 32) != 0 ? null : polylineManager;
        GroundOverlayManager groundOverlayManager2 = (i11 & 64) != 0 ? null : groundOverlayManager;
        k.f(googleMap, "map");
        k.f(context, "context");
        return new GeoJsonLayer(googleMap, i10, context, markerManager2, polygonManager2, polylineManager2, groundOverlayManager2);
    }

    public static final GeoJsonLayer geoJsonLayer(GoogleMap googleMap, JSONObject jSONObject, MarkerManager markerManager, PolygonManager polygonManager, PolylineManager polylineManager, GroundOverlayManager groundOverlayManager) {
        k.f(googleMap, "map");
        k.f(jSONObject, "geoJsonFile");
        return new GeoJsonLayer(googleMap, jSONObject, markerManager, polygonManager, polylineManager, groundOverlayManager);
    }

    public static /* synthetic */ GeoJsonLayer geoJsonLayer$default(GoogleMap googleMap, JSONObject jSONObject, MarkerManager markerManager, PolygonManager polygonManager, PolylineManager polylineManager, GroundOverlayManager groundOverlayManager, int i10, Object obj) {
        MarkerManager markerManager2 = (i10 & 4) != 0 ? null : markerManager;
        PolygonManager polygonManager2 = (i10 & 8) != 0 ? null : polygonManager;
        PolylineManager polylineManager2 = (i10 & 16) != 0 ? null : polylineManager;
        GroundOverlayManager groundOverlayManager2 = (i10 & 32) != 0 ? null : groundOverlayManager;
        k.f(googleMap, "map");
        k.f(jSONObject, "geoJsonFile");
        return new GeoJsonLayer(googleMap, jSONObject, markerManager2, polygonManager2, polylineManager2, groundOverlayManager2);
    }
}
