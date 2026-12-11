package io.flutter.plugins.googlemaps;

import android.graphics.Bitmap;
import androidx.lifecycle.AbstractC0691p;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugins.googlemaps.MapsPlatformViewApi;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements LifecycleProvider, BasicMessageChannel.MessageHandler {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ Object f10139S;

    public /* synthetic */ c(Object obj) {
        this.f10139S = obj;
    }

    public void a(Bitmap bitmap) {
        GoogleMapController.lambda$takeSnapshot$5((R4.l) this.f10139S, bitmap);
    }

    @Override // io.flutter.plugins.googlemaps.LifecycleProvider
    public AbstractC0691p getLifecycle() {
        AbstractC0691p lambda$onAttachedToEngine$0;
        lambda$onAttachedToEngine$0 = ((GoogleMapsPlugin) this.f10139S).lambda$onAttachedToEngine$0();
        return lambda$onAttachedToEngine$0;
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
    public void onMessage(Object obj, BasicMessageChannel.Reply reply) {
        MapsPlatformViewApi.Companion.setUp$lambda$2$lambda$1((MapsPlatformViewApi) this.f10139S, obj, reply);
    }
}
