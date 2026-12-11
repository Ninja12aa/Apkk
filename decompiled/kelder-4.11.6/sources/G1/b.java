package G1;

import W2.u;
import android.app.Activity;
import android.content.Context;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes.dex */
public final class b implements FlutterPlugin, ActivityAware {

    /* renamed from: S, reason: collision with root package name */
    public d f1704S;

    /* renamed from: T, reason: collision with root package name */
    public MethodChannel f1705T;

    /* renamed from: U, reason: collision with root package name */
    public ActivityPluginBinding f1706U;

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        Activity activity = activityPluginBinding.getActivity();
        d dVar = this.f1704S;
        if (dVar != null) {
            dVar.f1709U = activity;
        }
        this.f1706U = activityPluginBinding;
        activityPluginBinding.addActivityResultListener(dVar);
        this.f1706U.addRequestPermissionsResultListener(this.f1704S);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f1704S = new d(flutterPluginBinding.getApplicationContext());
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "flutter.baseflow.com/permissions/methods");
        this.f1705T = methodChannel;
        methodChannel.setMethodCallHandler(new a(applicationContext, new L3.a(3), this.f1704S, new u(3)));
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        d dVar = this.f1704S;
        if (dVar != null) {
            dVar.f1709U = null;
        }
        ActivityPluginBinding activityPluginBinding = this.f1706U;
        if (activityPluginBinding != null) {
            activityPluginBinding.removeActivityResultListener(dVar);
            this.f1706U.removeRequestPermissionsResultListener(this.f1704S);
        }
        this.f1706U = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f1705T.setMethodCallHandler(null);
        this.f1705T = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
