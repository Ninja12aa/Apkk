package io.flutter.plugins.googlemaps;

import io.flutter.plugins.googlemaps.MapsApi;
import io.flutter.plugins.googlemaps.MapsInitializerApi;
import io.flutter.plugins.googlemaps.MapsInspectorApi;
import io.flutter.plugins.googlemaps.MapsPlatformViewApi;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements R4.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10144S;

    public /* synthetic */ f(int i5) {
        this.f10144S = i5;
    }

    @Override // R4.a
    public final Object invoke() {
        MessagesPigeonCodec codec_delegate$lambda$0;
        MessagesPigeonCodec codec_delegate$lambda$16;
        MessagesPigeonCodec codec_delegate$lambda$02;
        MessagesPigeonCodec codec_delegate$lambda$03;
        MessagesPigeonCodec codec_delegate$lambda$04;
        switch (this.f10144S) {
            case 0:
                codec_delegate$lambda$0 = MapsApi.Companion.codec_delegate$lambda$0();
                return codec_delegate$lambda$0;
            case 1:
                codec_delegate$lambda$16 = MapsCallbackApi.codec_delegate$lambda$16();
                return codec_delegate$lambda$16;
            case 2:
                codec_delegate$lambda$02 = MapsInitializerApi.Companion.codec_delegate$lambda$0();
                return codec_delegate$lambda$02;
            case 3:
                codec_delegate$lambda$03 = MapsInspectorApi.Companion.codec_delegate$lambda$0();
                return codec_delegate$lambda$03;
            default:
                codec_delegate$lambda$04 = MapsPlatformViewApi.Companion.codec_delegate$lambda$0();
                return codec_delegate$lambda$04;
        }
    }
}
