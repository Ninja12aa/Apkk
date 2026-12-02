package io.flutter.plugins.googlemaps;

import androidx.lifecycle.AbstractC0718p;
import c5.InterfaceC0783a;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1087n implements InterfaceC0783a, d5.a {

    /* renamed from: H, reason: collision with root package name */
    public AbstractC0718p f8210H;

    @Override // d5.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.f8210H = activityPluginBinding.a().getLifecycle();
    }

    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        io.flutter.plugin.platform.q qVar = flutterPlugin$FlutterPluginBinding.f7748d;
        C1083k c1083k = new C1083k(flutterPlugin$FlutterPluginBinding.f7746b, flutterPlugin$FlutterPluginBinding.f7745a, new A2.f(28, this));
        HashMap hashMap = (HashMap) qVar.f7943L;
        if (hashMap.containsKey("plugins.flutter.dev/google_maps_android")) {
            return;
        }
        hashMap.put("plugins.flutter.dev/google_maps_android", c1083k);
    }

    @Override // d5.a
    public final void onDetachedFromActivity() {
        this.f8210H = null;
    }

    @Override // d5.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f8210H = null;
    }

    @Override // d5.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
    }
}
