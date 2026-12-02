package com.google.maps.android.ktx.utils.geojson;

import android.content.Context;
import com.google.android.gms.maps.GoogleMap;
import com.google.maps.android.collections.GroundOverlayManager;
import com.google.maps.android.collections.MarkerManager;
import com.google.maps.android.collections.PolygonManager;
import com.google.maps.android.collections.PolylineManager;
import com.google.maps.android.data.geojson.GeoJsonLayer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: GeoJson.kt */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aS\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0086\b\u001aI\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0086\b¨\u0006\u0012"}, d2 = {"geoJsonLayer", "Lcom/google/maps/android/data/geojson/GeoJsonLayer;", "map", "Lcom/google/android/gms/maps/GoogleMap;", "resourceId", "", "context", "Landroid/content/Context;", "markerManager", "Lcom/google/maps/android/collections/MarkerManager;", "polygonManager", "Lcom/google/maps/android/collections/PolygonManager;", "polylineManager", "Lcom/google/maps/android/collections/PolylineManager;", "groundOverlayManager", "Lcom/google/maps/android/collections/GroundOverlayManager;", "geoJsonFile", "Lorg/json/JSONObject;", "maps-utils-ktx_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes2.dex */
public final class GeoJsonKt {
    public static /* synthetic */ GeoJsonLayer geoJsonLayer$default(GoogleMap map, JSONObject geoJsonFile, MarkerManager markerManager, PolygonManager polygonManager, PolylineManager polylineManager, GroundOverlayManager groundOverlayManager, int i, Object obj) {
        MarkerManager markerManager2 = (i & 4) != 0 ? null : markerManager;
        PolygonManager polygonManager2 = (i & 8) != 0 ? null : polygonManager;
        PolylineManager polylineManager2 = (i & 16) != 0 ? null : polylineManager;
        GroundOverlayManager groundOverlayManager2 = (i & 32) != 0 ? null : groundOverlayManager;
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(geoJsonFile, "geoJsonFile");
        return new GeoJsonLayer(map, geoJsonFile, markerManager2, polygonManager2, polylineManager2, groundOverlayManager2);
    }

    public static final GeoJsonLayer geoJsonLayer(GoogleMap map, JSONObject geoJsonFile, MarkerManager markerManager, PolygonManager polygonManager, PolylineManager polylineManager, GroundOverlayManager groundOverlayManager) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(geoJsonFile, "geoJsonFile");
        return new GeoJsonLayer(map, geoJsonFile, markerManager, polygonManager, polylineManager, groundOverlayManager);
    }

    public static /* synthetic */ GeoJsonLayer geoJsonLayer$default(GoogleMap map, int i, Context context, MarkerManager markerManager, PolygonManager polygonManager, PolylineManager polylineManager, GroundOverlayManager groundOverlayManager, int i2, Object obj) {
        MarkerManager markerManager2 = (i2 & 8) != 0 ? null : markerManager;
        PolygonManager polygonManager2 = (i2 & 16) != 0 ? null : polygonManager;
        PolylineManager polylineManager2 = (i2 & 32) != 0 ? null : polylineManager;
        GroundOverlayManager groundOverlayManager2 = (i2 & 64) != 0 ? null : groundOverlayManager;
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(context, "context");
        return new GeoJsonLayer(map, i, context, markerManager2, polygonManager2, polylineManager2, groundOverlayManager2);
    }

    public static final GeoJsonLayer geoJsonLayer(GoogleMap map, int i, Context context, MarkerManager markerManager, PolygonManager polygonManager, PolylineManager polylineManager, GroundOverlayManager groundOverlayManager) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(context, "context");
        return new GeoJsonLayer(map, i, context, markerManager, polygonManager, polylineManager, groundOverlayManager);
    }
}
