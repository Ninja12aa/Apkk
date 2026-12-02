package p1;

import android.app.Activity;
import android.content.Context;
import c5.InterfaceC0783a;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import io.sentry.hints.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: p1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1537b implements InterfaceC0783a, d5.a {

    /* renamed from: H, reason: collision with root package name */
    public C1538c f12340H;

    /* renamed from: L, reason: collision with root package name */
    public MethodChannel f12341L;

    /* renamed from: M, reason: collision with root package name */
    public ActivityPluginBinding f12342M;

    @Override // d5.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        Activity f2 = activityPluginBinding.f();
        C1538c c1538c = this.f12340H;
        if (c1538c != null) {
            c1538c.f12345M = f2;
        }
        this.f12342M = activityPluginBinding;
        activityPluginBinding.e(c1538c);
        this.f12342M.g(this.f12340H);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [p1.d, java.lang.Object] */
    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        Context context = flutterPlugin$FlutterPluginBinding.f7745a;
        this.f12340H = new C1538c(context);
        MethodChannel methodChannel = new MethodChannel(flutterPlugin$FlutterPluginBinding.f7746b, "flutter.baseflow.com/permissions/methods");
        this.f12341L = methodChannel;
        methodChannel.b(new C1536a(context, new j(14), this.f12340H, new Object()));
    }

    @Override // d5.a
    public final void onDetachedFromActivity() {
        C1538c c1538c = this.f12340H;
        if (c1538c != null) {
            c1538c.f12345M = null;
        }
        ActivityPluginBinding activityPluginBinding = this.f12342M;
        if (activityPluginBinding != null) {
            activityPluginBinding.b(c1538c);
            this.f12342M.d(this.f12340H);
        }
        this.f12342M = null;
    }

    @Override // d5.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f12341L.b(null);
        this.f12341L = null;
    }

    @Override // d5.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
