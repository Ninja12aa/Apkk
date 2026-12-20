package io.flutter.plugins.googlemaps;

import O5.C0977c;
import android.graphics.Bitmap;
import androidx.lifecycle.Lifecycle;
import io.flutter.plugin.common.BasicMessageChannel;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements C0977c.p, LifecycleProvider, BasicMessageChannel.MessageHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29021b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f29020a = i10;
        this.f29021b = obj;
    }

    public void a(Bitmap bitmap) {
        GoogleMapController.lambda$takeSnapshot$5((Function1) this.f29021b, bitmap);
    }

    @Override // io.flutter.plugins.googlemaps.LifecycleProvider
    public Lifecycle getLifecycle() {
        return ((GoogleMapsPlugin) this.f29021b).lambda$onAttachedToEngine$0();
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
    public void onMessage(Object obj, BasicMessageChannel.Reply reply) {
        switch (this.f29020a) {
            case 2:
                MapsInitializerApi.Companion.setUp$lambda$1$0((MapsInitializerApi) this.f29021b, obj, reply);
                break;
            default:
                MapsPlatformViewApi.Companion.setUp$lambda$0$0((MapsPlatformViewApi) this.f29021b, obj, reply);
                break;
        }
    }
}
