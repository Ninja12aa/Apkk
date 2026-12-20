package com.google.maps.android.ktx.utils.kml;

import aa.k;
import android.content.Context;
import com.google.android.gms.maps.GoogleMap;
import com.google.maps.android.collections.GroundOverlayManager;
import com.google.maps.android.collections.MarkerManager;
import com.google.maps.android.collections.PolygonManager;
import com.google.maps.android.collections.PolylineManager;
import com.google.maps.android.data.Renderer;
import com.google.maps.android.data.kml.KmlLayer;
import java.io.InputStream;

/* loaded from: classes2.dex */
public final class KmlKt {
    public static final KmlLayer kmlLayer(GoogleMap googleMap, int i10, Context context, MarkerManager markerManager, PolygonManager polygonManager, PolylineManager polylineManager, GroundOverlayManager groundOverlayManager, Renderer.ImagesCache imagesCache) {
        k.f(googleMap, "map");
        k.f(context, "context");
        k.f(markerManager, "markerManager");
        k.f(polygonManager, "polygonManager");
        k.f(polylineManager, "polylineManager");
        k.f(groundOverlayManager, "groundOverlayManager");
        return new KmlLayer(googleMap, i10, context, markerManager, polygonManager, polylineManager, groundOverlayManager, imagesCache);
    }

    public static /* synthetic */ KmlLayer kmlLayer$default(GoogleMap googleMap, int i10, Context context, MarkerManager markerManager, PolygonManager polygonManager, PolylineManager polylineManager, GroundOverlayManager groundOverlayManager, Renderer.ImagesCache imagesCache, int i11, Object obj) {
        MarkerManager markerManager2 = (i11 & 8) != 0 ? new MarkerManager(googleMap) : markerManager;
        PolygonManager polygonManager2 = (i11 & 16) != 0 ? new PolygonManager(googleMap) : polygonManager;
        PolylineManager polylineManager2 = (i11 & 32) != 0 ? new PolylineManager(googleMap) : polylineManager;
        GroundOverlayManager groundOverlayManager2 = (i11 & 64) != 0 ? new GroundOverlayManager(googleMap) : groundOverlayManager;
        Renderer.ImagesCache imagesCache2 = (i11 & 128) != 0 ? null : imagesCache;
        k.f(googleMap, "map");
        k.f(context, "context");
        k.f(markerManager2, "markerManager");
        k.f(polygonManager2, "polygonManager");
        k.f(polylineManager2, "polylineManager");
        k.f(groundOverlayManager2, "groundOverlayManager");
        return new KmlLayer(googleMap, i10, context, markerManager2, polygonManager2, polylineManager2, groundOverlayManager2, imagesCache2);
    }

    public static final KmlLayer kmlLayer(GoogleMap googleMap, InputStream inputStream, Context context, MarkerManager markerManager, PolygonManager polygonManager, PolylineManager polylineManager, GroundOverlayManager groundOverlayManager, Renderer.ImagesCache imagesCache) {
        k.f(googleMap, "map");
        k.f(inputStream, "stream");
        k.f(context, "context");
        k.f(markerManager, "markerManager");
        k.f(polygonManager, "polygonManager");
        k.f(polylineManager, "polylineManager");
        k.f(groundOverlayManager, "groundOverlayManager");
        return new KmlLayer(googleMap, inputStream, context, markerManager, polygonManager, polylineManager, groundOverlayManager, imagesCache);
    }

    public static /* synthetic */ KmlLayer kmlLayer$default(GoogleMap googleMap, InputStream inputStream, Context context, MarkerManager markerManager, PolygonManager polygonManager, PolylineManager polylineManager, GroundOverlayManager groundOverlayManager, Renderer.ImagesCache imagesCache, int i10, Object obj) {
        MarkerManager markerManager2 = (i10 & 8) != 0 ? new MarkerManager(googleMap) : markerManager;
        PolygonManager polygonManager2 = (i10 & 16) != 0 ? new PolygonManager(googleMap) : polygonManager;
        PolylineManager polylineManager2 = (i10 & 32) != 0 ? new PolylineManager(googleMap) : polylineManager;
        GroundOverlayManager groundOverlayManager2 = (i10 & 64) != 0 ? new GroundOverlayManager(googleMap) : groundOverlayManager;
        Renderer.ImagesCache imagesCache2 = (i10 & 128) != 0 ? null : imagesCache;
        k.f(googleMap, "map");
        k.f(inputStream, "stream");
        k.f(context, "context");
        k.f(markerManager2, "markerManager");
        k.f(polygonManager2, "polygonManager");
        k.f(polylineManager2, "polylineManager");
        k.f(groundOverlayManager2, "groundOverlayManager");
        return new KmlLayer(googleMap, inputStream, context, markerManager2, polygonManager2, polylineManager2, groundOverlayManager2, imagesCache2);
    }
}
