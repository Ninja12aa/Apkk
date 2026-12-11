package io.flutter.plugins.googlemaps;

import java.util.List;
import java.util.function.Function;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10152a;

    public /* synthetic */ j(int i5) {
        this.f10152a = i5;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        List lambda$removeMarkers$3;
        List lambda$addMarkers$0;
        List lambda$changeMarkers$1;
        List lambda$changeMarkers$2;
        String str = (String) obj;
        switch (this.f10152a) {
            case 0:
                lambda$removeMarkers$3 = MarkersController.lambda$removeMarkers$3(str);
                return lambda$removeMarkers$3;
            case 1:
                lambda$addMarkers$0 = MarkersController.lambda$addMarkers$0(str);
                return lambda$addMarkers$0;
            case 2:
                lambda$changeMarkers$1 = MarkersController.lambda$changeMarkers$1(str);
                return lambda$changeMarkers$1;
            default:
                lambda$changeMarkers$2 = MarkersController.lambda$changeMarkers$2(str);
                return lambda$changeMarkers$2;
        }
    }
}
