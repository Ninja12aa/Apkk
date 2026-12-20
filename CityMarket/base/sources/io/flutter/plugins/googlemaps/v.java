package io.flutter.plugins.googlemaps;

import io.flutter.plugin.common.BasicMessageChannel;
import kotlin.Result;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29043b;

    public /* synthetic */ v(Object obj, int i10) {
        this.f29042a = i10;
        this.f29043b = obj;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f29042a) {
            case 0:
                return ((TileProviderController.Worker) this.f29043b).lambda$getTile$0((ResultCompat) obj);
            default:
                return MapsApi.Companion.setUp$lambda$0$0$0((BasicMessageChannel.Reply) this.f29043b, (Result) obj);
        }
    }
}
