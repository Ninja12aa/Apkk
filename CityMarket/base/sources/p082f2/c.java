package p082f2;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: PermissionHandlerPlugin.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements FlutterPlugin, ActivityAware {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f27231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MethodChannel f27232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActivityPluginBinding f27233c;

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(@NonNull ActivityPluginBinding activityPluginBinding) {
        Activity activity = activityPluginBinding.getActivity();
        d dVar = this.f27231a;
        if (dVar != null) {
            dVar.f27236c = activity;
        }
        this.f27233c = activityPluginBinding;
        activityPluginBinding.addActivityResultListener(dVar);
        this.f27233c.addRequestPermissionsResultListener(this.f27231a);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f27231a = new d(flutterPluginBinding.getApplicationContext());
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        this.f27232b = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "flutter.baseflow.com/permissions/methods");
        this.f27232b.setMethodCallHandler(new b(applicationContext, new a(), this.f27231a, new f()));
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        d dVar = this.f27231a;
        if (dVar != null) {
            dVar.f27236c = null;
        }
        ActivityPluginBinding activityPluginBinding = this.f27233c;
        if (activityPluginBinding != null) {
            activityPluginBinding.removeActivityResultListener(dVar);
            this.f27233c.removeRequestPermissionsResultListener(this.f27231a);
        }
        this.f27233c = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f27232b.setMethodCallHandler(null);
        this.f27232b = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(@NonNull ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
