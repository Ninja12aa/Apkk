package io.flutter.plugins.googlemaps;

import java.util.function.Function;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29041a;

    public /* synthetic */ s(int i10) {
        this.f29041a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        String str = (String) obj;
        switch (this.f29041a) {
            case 0:
                return MarkersController.lambda$removeMarkers$3(str);
            default:
                return MarkersController.lambda$addMarkers$0(str);
        }
    }
}
