package io.flutter.plugins.googlemaps;

import p174kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29029a;

    public /* synthetic */ k(int i10) {
        this.f29029a = i10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f29029a) {
            case 0:
                return MapsApi.Companion.codec_delegate$lambda$0();
            default:
                return MapsInspectorApi.Companion.codec_delegate$lambda$0();
        }
    }
}
