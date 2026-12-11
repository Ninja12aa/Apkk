package io.flutter.plugins.googlemaps;

import F4.p;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements R4.l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10136S;

    public /* synthetic */ a(int i5) {
        this.f10136S = i5;
    }

    @Override // R4.l
    public final Object invoke(Object obj) {
        p lambda$onCircleTap$0;
        p lambda$onClusterClick$0;
        p lambda$onMapClick$0;
        p lambda$onMapLongClick$1;
        p lambda$onCameraIdle$4;
        p lambda$onCameraMove$3;
        p lambda$onCameraMoveStarted$2;
        p lambda$onGroundOverlayTap$0;
        p lambda$onMarkerDrag$6;
        p lambda$onMarkerTap$4;
        p lambda$onMarkerDragEnd$7;
        p lambda$onInfoWindowTap$8;
        p lambda$onMarkerDragStart$5;
        p lambda$onClusterItemInfoWindowTap$9;
        p lambda$onPolygonTap$0;
        p lambda$onPolylineTap$0;
        F4.j jVar = (F4.j) obj;
        switch (this.f10136S) {
            case 0:
                lambda$onCircleTap$0 = CirclesController.lambda$onCircleTap$0(jVar);
                return lambda$onCircleTap$0;
            case 1:
                lambda$onClusterClick$0 = ClusterManagersController.lambda$onClusterClick$0(jVar);
                return lambda$onClusterClick$0;
            case 2:
                lambda$onMapClick$0 = GoogleMapController.lambda$onMapClick$0(jVar);
                return lambda$onMapClick$0;
            case 3:
                lambda$onMapLongClick$1 = GoogleMapController.lambda$onMapLongClick$1(jVar);
                return lambda$onMapLongClick$1;
            case 4:
                lambda$onCameraIdle$4 = GoogleMapController.lambda$onCameraIdle$4(jVar);
                return lambda$onCameraIdle$4;
            case 5:
                lambda$onCameraMove$3 = GoogleMapController.lambda$onCameraMove$3(jVar);
                return lambda$onCameraMove$3;
            case 6:
                lambda$onCameraMoveStarted$2 = GoogleMapController.lambda$onCameraMoveStarted$2(jVar);
                return lambda$onCameraMoveStarted$2;
            case 7:
                lambda$onGroundOverlayTap$0 = GroundOverlaysController.lambda$onGroundOverlayTap$0(jVar);
                return lambda$onGroundOverlayTap$0;
            case 8:
                lambda$onMarkerDrag$6 = MarkersController.lambda$onMarkerDrag$6(jVar);
                return lambda$onMarkerDrag$6;
            case 9:
                lambda$onMarkerTap$4 = MarkersController.lambda$onMarkerTap$4(jVar);
                return lambda$onMarkerTap$4;
            case 10:
                lambda$onMarkerDragEnd$7 = MarkersController.lambda$onMarkerDragEnd$7(jVar);
                return lambda$onMarkerDragEnd$7;
            case 11:
                lambda$onInfoWindowTap$8 = MarkersController.lambda$onInfoWindowTap$8(jVar);
                return lambda$onInfoWindowTap$8;
            case 12:
                lambda$onMarkerDragStart$5 = MarkersController.lambda$onMarkerDragStart$5(jVar);
                return lambda$onMarkerDragStart$5;
            case 13:
                lambda$onClusterItemInfoWindowTap$9 = MarkersController.lambda$onClusterItemInfoWindowTap$9(jVar);
                return lambda$onClusterItemInfoWindowTap$9;
            case 14:
                lambda$onPolygonTap$0 = PolygonsController.lambda$onPolygonTap$0(jVar);
                return lambda$onPolygonTap$0;
            default:
                lambda$onPolylineTap$0 = PolylinesController.lambda$onPolylineTap$0(jVar);
                return lambda$onPolylineTap$0;
        }
    }
}
