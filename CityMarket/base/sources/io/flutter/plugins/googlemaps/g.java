package io.flutter.plugins.googlemaps;

import kotlin.Result;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29022a;

    public /* synthetic */ g(int i10) {
        this.f29022a = i10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Result result = (Result) obj;
        switch (this.f29022a) {
            case 0:
                return GoogleMapController.lambda$onCameraIdle$4(result);
            case 1:
                return MarkersController.lambda$onMarkerTap$4(result);
            case 2:
                return MarkersController.lambda$onInfoWindowTap$8(result);
            default:
                return PolylinesController.lambda$onPolylineTap$0(result);
        }
    }
}
