package io.flutter.plugins.googlemaps;

import kotlin.Result;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29015a;

    public /* synthetic */ a(int i10) {
        this.f29015a = i10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Result result = (Result) obj;
        switch (this.f29015a) {
            case 0:
                return CirclesController.lambda$onCircleTap$0(result);
            case 1:
                return GoogleMapController.lambda$onMapClick$0(result);
            case 2:
                return GoogleMapController.lambda$onCameraMove$3(result);
            case 3:
                return GroundOverlaysController.lambda$onGroundOverlayTap$0(result);
            case 4:
                return MarkersController.lambda$onMarkerDrag$6(result);
            case 5:
                return MarkersController.lambda$onMarkerDragEnd$7(result);
            default:
                return MarkersController.lambda$onMarkerDragStart$5(result);
        }
    }
}
