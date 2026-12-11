package io.flutter.plugins.googlemaps;

import android.content.Context;
import android.graphics.Rect;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;
import io.flutter.plugin.common.BinaryMessenger;
import java.util.List;

/* loaded from: classes.dex */
class GoogleMapBuilder implements GoogleMapOptionsSink {
    private List<PlatformCircle> initialCircles;
    private List<PlatformClusterManager> initialClusterManagers;
    private List<PlatformGroundOverlay> initialGroundOverlays;
    private List<PlatformHeatmap> initialHeatmaps;
    private List<PlatformMarker> initialMarkers;
    private List<PlatformPolygon> initialPolygons;
    private List<PlatformPolyline> initialPolylines;
    private List<PlatformTileOverlay> initialTileOverlays;
    private String style;
    private final GoogleMapOptions options = new GoogleMapOptions();
    private boolean trackCameraPosition = false;
    private boolean myLocationEnabled = false;
    private boolean myLocationButtonEnabled = false;
    private boolean indoorEnabled = true;
    private boolean trafficEnabled = false;
    private boolean buildingsEnabled = true;
    private Rect padding = new Rect(0, 0, 0, 0);

    public GoogleMapController build(int i5, Context context, BinaryMessenger binaryMessenger, LifecycleProvider lifecycleProvider, PlatformMarkerType platformMarkerType) {
        GoogleMapController googleMapController = new GoogleMapController(i5, context, binaryMessenger, lifecycleProvider, this.options, platformMarkerType);
        googleMapController.init();
        googleMapController.setMyLocationEnabled(this.myLocationEnabled);
        googleMapController.setMyLocationButtonEnabled(this.myLocationButtonEnabled);
        googleMapController.setIndoorEnabled(this.indoorEnabled);
        googleMapController.setTrafficEnabled(this.trafficEnabled);
        googleMapController.setBuildingsEnabled(this.buildingsEnabled);
        googleMapController.setTrackCameraPosition(this.trackCameraPosition);
        googleMapController.setInitialClusterManagers(this.initialClusterManagers);
        googleMapController.setInitialMarkers(this.initialMarkers);
        googleMapController.setInitialPolygons(this.initialPolygons);
        googleMapController.setInitialPolylines(this.initialPolylines);
        googleMapController.setInitialCircles(this.initialCircles);
        googleMapController.setInitialHeatmaps(this.initialHeatmaps);
        Rect rect = this.padding;
        googleMapController.setPadding(rect.top, rect.left, rect.bottom, rect.right);
        googleMapController.setInitialTileOverlays(this.initialTileOverlays);
        googleMapController.setInitialGroundOverlays(this.initialGroundOverlays);
        googleMapController.setMapStyle(this.style);
        return googleMapController;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setBuildingsEnabled(boolean z2) {
        this.buildingsEnabled = z2;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setCameraTargetBounds(LatLngBounds latLngBounds) {
        this.options.f8004h0 = latLngBounds;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setCompassEnabled(boolean z2) {
        this.options.f7994X = Boolean.valueOf(z2);
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setIndoorEnabled(boolean z2) {
        this.indoorEnabled = z2;
    }

    public void setInitialCameraPosition(CameraPosition cameraPosition) {
        this.options.f7992V = cameraPosition;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialCircles(List<PlatformCircle> list) {
        this.initialCircles = list;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialClusterManagers(List<PlatformClusterManager> list) {
        this.initialClusterManagers = list;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialGroundOverlays(List<PlatformGroundOverlay> list) {
        this.initialGroundOverlays = list;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialHeatmaps(List<PlatformHeatmap> list) {
        this.initialHeatmaps = list;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialMarkers(List<PlatformMarker> list) {
        this.initialMarkers = list;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialPolygons(List<PlatformPolygon> list) {
        this.initialPolygons = list;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialPolylines(List<PlatformPolyline> list) {
        this.initialPolylines = list;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialTileOverlays(List<PlatformTileOverlay> list) {
        this.initialTileOverlays = list;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setLiteModeEnabled(boolean z2) {
        this.options.f7999c0 = Boolean.valueOf(z2);
    }

    public void setMapId(String str) {
        this.options.f8007k0 = str;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setMapStyle(String str) {
        this.style = str;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setMapToolbarEnabled(boolean z2) {
        this.options.f8000d0 = Boolean.valueOf(z2);
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setMapType(int i5) {
        this.options.f7991U = i5;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setMinMaxZoomPreference(Float f6, Float f7) {
        if (f6 != null) {
            this.options.f8002f0 = f6;
        }
        if (f7 != null) {
            this.options.f8003g0 = f7;
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setMyLocationButtonEnabled(boolean z2) {
        this.myLocationButtonEnabled = z2;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setMyLocationEnabled(boolean z2) {
        this.myLocationEnabled = z2;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setPadding(float f6, float f7, float f8, float f9) {
        this.padding = new Rect((int) f7, (int) f6, (int) f9, (int) f8);
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setRotateGesturesEnabled(boolean z2) {
        this.options.f7998b0 = Boolean.valueOf(z2);
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setScrollGesturesEnabled(boolean z2) {
        this.options.f7995Y = Boolean.valueOf(z2);
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setTiltGesturesEnabled(boolean z2) {
        this.options.f7997a0 = Boolean.valueOf(z2);
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setTrackCameraPosition(boolean z2) {
        this.trackCameraPosition = z2;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setTrafficEnabled(boolean z2) {
        this.trafficEnabled = z2;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setZoomControlsEnabled(boolean z2) {
        this.options.f7993W = Boolean.valueOf(z2);
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setZoomGesturesEnabled(boolean z2) {
        this.options.f7996Z = Boolean.valueOf(z2);
    }
}
