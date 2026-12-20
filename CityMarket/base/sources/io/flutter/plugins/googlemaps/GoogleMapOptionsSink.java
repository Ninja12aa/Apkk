package io.flutter.plugins.googlemaps;

import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
interface GoogleMapOptionsSink {
    void setBuildingsEnabled(boolean z10);

    void setCameraTargetBounds(LatLngBounds latLngBounds);

    void setCompassEnabled(boolean z10);

    void setIndoorEnabled(boolean z10);

    void setInitialCircles(@NonNull List<PlatformCircle> list);

    void setInitialClusterManagers(@NonNull List<PlatformClusterManager> list);

    void setInitialGroundOverlays(@NonNull List<PlatformGroundOverlay> list);

    void setInitialHeatmaps(@NonNull List<PlatformHeatmap> list);

    void setInitialMarkers(@NonNull List<PlatformMarker> list);

    void setInitialPolygons(@NonNull List<PlatformPolygon> list);

    void setInitialPolylines(@NonNull List<PlatformPolyline> list);

    void setInitialTileOverlays(@NonNull List<PlatformTileOverlay> list);

    void setLiteModeEnabled(boolean z10);

    void setMapStyle(String str);

    void setMapToolbarEnabled(boolean z10);

    void setMapType(int i10);

    void setMinMaxZoomPreference(Float f10, Float f11);

    void setMyLocationButtonEnabled(boolean z10);

    void setMyLocationEnabled(boolean z10);

    void setPadding(float f10, float f11, float f12, float f13);

    void setRotateGesturesEnabled(boolean z10);

    void setScrollGesturesEnabled(boolean z10);

    void setTiltGesturesEnabled(boolean z10);

    void setTrackCameraPosition(boolean z10);

    void setTrafficEnabled(boolean z10);

    void setZoomControlsEnabled(boolean z10);

    void setZoomGesturesEnabled(boolean z10);
}
