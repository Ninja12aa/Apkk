package io.flutter.plugins.googlemaps;

import com.google.android.gms.maps.model.LatLngBounds;
import java.util.List;

/* loaded from: classes.dex */
interface GoogleMapOptionsSink {
    void setBuildingsEnabled(boolean z2);

    void setCameraTargetBounds(LatLngBounds latLngBounds);

    void setCompassEnabled(boolean z2);

    void setIndoorEnabled(boolean z2);

    void setInitialCircles(List<PlatformCircle> list);

    void setInitialClusterManagers(List<PlatformClusterManager> list);

    void setInitialGroundOverlays(List<PlatformGroundOverlay> list);

    void setInitialHeatmaps(List<PlatformHeatmap> list);

    void setInitialMarkers(List<PlatformMarker> list);

    void setInitialPolygons(List<PlatformPolygon> list);

    void setInitialPolylines(List<PlatformPolyline> list);

    void setInitialTileOverlays(List<PlatformTileOverlay> list);

    void setLiteModeEnabled(boolean z2);

    void setMapStyle(String str);

    void setMapToolbarEnabled(boolean z2);

    void setMapType(int i5);

    void setMinMaxZoomPreference(Float f6, Float f7);

    void setMyLocationButtonEnabled(boolean z2);

    void setMyLocationEnabled(boolean z2);

    void setPadding(float f6, float f7, float f8, float f9);

    void setRotateGesturesEnabled(boolean z2);

    void setScrollGesturesEnabled(boolean z2);

    void setTiltGesturesEnabled(boolean z2);

    void setTrackCameraPosition(boolean z2);

    void setTrafficEnabled(boolean z2);

    void setZoomControlsEnabled(boolean z2);

    void setZoomGesturesEnabled(boolean z2);
}
