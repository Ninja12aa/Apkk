package io.flutter.plugins.googlemaps;

import p174kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29034a;

    public /* synthetic */ n(int i10) {
        this.f29034a = i10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f29034a) {
            case 0:
                return MapsCallbackApi.codec_delegate$lambda$0();
            case 1:
                return MapsInitializerApi.Companion.codec_delegate$lambda$0();
            default:
                return MapsPlatformViewApi.Companion.codec_delegate$lambda$0();
        }
    }
}
