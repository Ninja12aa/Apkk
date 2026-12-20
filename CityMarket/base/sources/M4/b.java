package M4;

import Me.c;
import android.app.Activity;
import androidx.annotation.NonNull;
import com.appsflyer.AdRevenueScheme;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import mx.openpay.android.OpCountry;

/* JADX INFO: compiled from: OpenpayBbvaPlugin.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MethodChannel f4653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Activity f4654b;

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(@NonNull ActivityPluginBinding activityPluginBinding) {
        this.f4654b = activityPluginBinding.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "openpay_bbva");
        this.f4653a = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        this.f4654b = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        this.f4654b = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f4653a.setMethodCallHandler(null);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
        OpCountry opCountry;
        String str = (String) methodCall.argument(AdRevenueScheme.COUNTRY);
        if (str.equals("MX")) {
            opCountry = OpCountry.MX;
        } else {
            opCountry = str.equals("CO") ? OpCountry.COL : OpCountry.PE;
        }
        a aVar = new a(new c((String) methodCall.argument("MERCHANT_ID"), (String) methodCall.argument("API_KEY"), (Boolean) methodCall.argument("productionMode"), opCountry));
        if (!methodCall.method.equals("getDeviceId")) {
            result.notImplemented();
            return;
        }
        try {
            result.success(aVar.a(this.f4654b));
        } catch (Exception e10) {
            result.error("Internal error", e10.getMessage(), null);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(@NonNull ActivityPluginBinding activityPluginBinding) {
        this.f4654b = activityPluginBinding.getActivity();
    }
}
