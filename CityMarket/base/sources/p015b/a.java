package p015b;

import android.content.Context;
import android.provider.Settings;
import androidx.annotation.NonNull;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: UniqueIdentifierPlugin.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f16179b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MethodChannel f16180a;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f16180a = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "unique_identifier");
        f16179b = flutterPluginBinding.getApplicationContext();
        this.f16180a.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f16180a.setMethodCallHandler(null);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
        if (methodCall.method.equals("getUniqueIdentifier")) {
            result.success(Settings.Secure.getString(f16179b.getContentResolver(), "android_id"));
        } else {
            result.notImplemented();
        }
    }
}
