package io.flutter.plugins.googlesignin;

import android.content.Context;
import c5.InterfaceC0783a;
import g5.InterfaceC1012f;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class d implements InterfaceC0783a, d5.a {

    /* renamed from: H, reason: collision with root package name */
    public c f8330H;

    /* renamed from: L, reason: collision with root package name */
    public InterfaceC1012f f8331L;

    /* renamed from: M, reason: collision with root package name */
    public ActivityPluginBinding f8332M;

    @Override // d5.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.f8332M = activityPluginBinding;
        activityPluginBinding.e(this.f8330H);
        this.f8330H.f8326L = activityPluginBinding.f();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, N2.u] */
    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        InterfaceC1012f interfaceC1012f = flutterPlugin$FlutterPluginBinding.f7746b;
        Context context = flutterPlugin$FlutterPluginBinding.f7745a;
        ?? obj = new Object();
        this.f8331L = interfaceC1012f;
        c cVar = new c(context, obj);
        this.f8330H = cVar;
        c.h(interfaceC1012f, cVar);
    }

    @Override // d5.a
    public final void onDetachedFromActivity() {
        this.f8332M.b(this.f8330H);
        this.f8330H.f8326L = null;
        this.f8332M = null;
    }

    @Override // d5.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f8332M.b(this.f8330H);
        this.f8330H.f8326L = null;
        this.f8332M = null;
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f8330H = null;
        InterfaceC1012f interfaceC1012f = this.f8331L;
        if (interfaceC1012f != null) {
            c.h(interfaceC1012f, null);
            this.f8331L = null;
        }
    }

    @Override // d5.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        this.f8332M = activityPluginBinding;
        activityPluginBinding.e(this.f8330H);
        this.f8330H.f8326L = activityPluginBinding.f();
    }
}
