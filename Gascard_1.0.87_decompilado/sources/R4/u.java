package R4;

import P5.V;
import android.app.Activity;
import c5.InterfaceC0783a;
import g5.InterfaceC1012f;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u implements InterfaceC0783a, d5.a {

    /* renamed from: H, reason: collision with root package name */
    public ActivityPluginBinding f3994H;

    /* renamed from: L, reason: collision with root package name */
    public FlutterPlugin$FlutterPluginBinding f3995L;

    /* renamed from: M, reason: collision with root package name */
    public r f3996M;

    /* JADX WARN: Type inference failed for: r13v0, types: [R4.s, java.lang.Object] */
    @Override // d5.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        G5.i.f("activityPluginBinding", activityPluginBinding);
        FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding = this.f3995L;
        G5.i.c(flutterPlugin$FlutterPluginBinding);
        InterfaceC1012f interfaceC1012f = flutterPlugin$FlutterPluginBinding.f7746b;
        G5.i.e("getBinaryMessenger(...)", interfaceC1012f);
        Activity f2 = activityPluginBinding.f();
        G5.i.e("getActivity(...)", f2);
        io.sentry.internal.debugmeta.b bVar = new io.sentry.internal.debugmeta.b(interfaceC1012f);
        ?? obj = new Object();
        V v6 = new V(1, activityPluginBinding, ActivityPluginBinding.class, "addRequestPermissionsResultListener", "addRequestPermissionsResultListener(Lio/flutter/plugin/common/PluginRegistry$RequestPermissionsResultListener;)V", 0, 0, 2);
        FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding2 = this.f3995L;
        G5.i.c(flutterPlugin$FlutterPluginBinding2);
        io.flutter.embedding.engine.renderer.l lVar = flutterPlugin$FlutterPluginBinding2.f7747c;
        G5.i.e("getTextureRegistry(...)", lVar);
        this.f3996M = new r(f2, bVar, interfaceC1012f, obj, v6, lVar);
        this.f3994H = activityPluginBinding;
    }

    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        G5.i.f("binding", flutterPlugin$FlutterPluginBinding);
        this.f3995L = flutterPlugin$FlutterPluginBinding;
    }

    @Override // d5.a
    public final void onDetachedFromActivity() {
        r rVar = this.f3996M;
        if (rVar != null) {
            ActivityPluginBinding activityPluginBinding = this.f3994H;
            G5.i.c(activityPluginBinding);
            MethodChannel methodChannel = rVar.f3983a0;
            if (methodChannel != null) {
                methodChannel.b(null);
            }
            rVar.f3983a0 = null;
            e3.m mVar = rVar.f3984b0;
            if (mVar != null) {
                mVar.U(null);
            }
            rVar.f3984b0 = null;
            ((e3.m) rVar.f3977L.f9934M).U(null);
            m mVar2 = rVar.f3985c0;
            if (mVar2 != null && (mVar2.f3956h != null || mVar2.f3957i != null)) {
                mVar2.c(false);
            }
            rVar.f3985c0 = null;
            t tVar = (t) rVar.f3978M.f3990b;
            if (tVar != null) {
                activityPluginBinding.d(tVar);
            }
        }
        this.f3996M = null;
        this.f3994H = null;
    }

    @Override // d5.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        G5.i.f("binding", flutterPlugin$FlutterPluginBinding);
        this.f3995L = null;
    }

    @Override // d5.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        G5.i.f("binding", activityPluginBinding);
        onAttachedToActivity(activityPluginBinding);
    }
}
