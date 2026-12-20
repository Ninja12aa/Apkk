package p171kc;

import android.content.Context;
import android.net.ConnectivityManager;
import androidx.annotation.NonNull;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: ConnectivityPlugin.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements FlutterPlugin {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MethodChannel f31098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EventChannel f31099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f31100c;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        this.f31098a = new MethodChannel(binaryMessenger, "dev.fluttercommunity.plus/connectivity");
        this.f31099b = new EventChannel(binaryMessenger, "dev.fluttercommunity.plus/connectivity_status");
        a aVar = new a((ConnectivityManager) applicationContext.getSystemService("connectivity"));
        c cVar = new c(aVar);
        this.f31100c = new b(applicationContext, aVar);
        this.f31098a.setMethodCallHandler(cVar);
        this.f31099b.setStreamHandler(this.f31100c);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f31098a.setMethodCallHandler(null);
        this.f31099b.setStreamHandler(null);
        this.f31100c.onCancel(null);
        this.f31098a = null;
        this.f31099b = null;
        this.f31100c = null;
    }
}
