package p5;

import android.util.Log;
import c5.InterfaceC0783a;
import e3.m;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: p5.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1552f implements InterfaceC0783a, d5.a {

    /* renamed from: H, reason: collision with root package name */
    public m f12374H;

    @Override // d5.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        m mVar = this.f12374H;
        if (mVar == null) {
            Log.wtf("UrlLauncherPlugin", "urlLauncher was never set.");
        } else {
            mVar.f7336L = activityPluginBinding.f();
        }
    }

    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        m mVar = new m(flutterPlugin$FlutterPluginBinding.f7745a);
        this.f12374H = mVar;
        m.V(flutterPlugin$FlutterPluginBinding.f7746b, mVar);
    }

    @Override // d5.a
    public final void onDetachedFromActivity() {
        m mVar = this.f12374H;
        if (mVar == null) {
            Log.wtf("UrlLauncherPlugin", "urlLauncher was never set.");
        } else {
            mVar.f7336L = null;
        }
    }

    @Override // d5.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        if (this.f12374H == null) {
            Log.wtf("UrlLauncherPlugin", "Already detached from the engine.");
        } else {
            m.V(flutterPlugin$FlutterPluginBinding.f7746b, null);
            this.f12374H = null;
        }
    }

    @Override // d5.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
