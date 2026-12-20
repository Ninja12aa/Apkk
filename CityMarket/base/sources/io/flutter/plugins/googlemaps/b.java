package io.flutter.plugins.googlemaps;

import kotlin.Result;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29016a;

    public /* synthetic */ b(int i10) {
        this.f29016a = i10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Result result = (Result) obj;
        switch (this.f29016a) {
            case 0:
                return ClusterManagersController.lambda$onClusterClick$0(result);
            case 1:
                return GoogleMapController.lambda$onMapLongClick$1(result);
            case 2:
                return GoogleMapController.lambda$onCameraMoveStarted$2(result);
            case 3:
                return MarkersController.lambda$onClusterItemInfoWindowTap$9(result);
            default:
                return PolygonsController.lambda$onPolygonTap$0(result);
        }
    }
}
