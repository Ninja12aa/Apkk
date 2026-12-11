package r4;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import kotlin.jvm.internal.l;
import n2.g;

/* renamed from: r4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1724c implements FlutterPlugin {

    /* renamed from: S, reason: collision with root package name */
    public MethodChannel f11700S;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        ConnectivityManager connectivityManager;
        l.f(binding, "binding");
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        l.e(binaryMessenger, "getBinaryMessenger(...)");
        Context applicationContext = binding.getApplicationContext();
        l.e(applicationContext, "getApplicationContext(...)");
        this.f11700S = new MethodChannel(binaryMessenger, "dev.fluttercommunity.plus/network_info");
        Object systemService = applicationContext.getApplicationContext().getSystemService("wifi");
        l.d(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        WifiManager wifiManager = (WifiManager) systemService;
        if (Build.VERSION.SDK_INT >= 31) {
            Object systemService2 = applicationContext.getApplicationContext().getSystemService("connectivity");
            l.d(systemService2, "null cannot be cast to non-null type android.net.ConnectivityManager");
            connectivityManager = (ConnectivityManager) systemService2;
        } else {
            connectivityManager = null;
        }
        C1723b c1723b = new C1723b(new g(4, wifiManager, connectivityManager));
        MethodChannel methodChannel = this.f11700S;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(c1723b);
        } else {
            l.k("methodChannel");
            throw null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        l.f(binding, "binding");
        MethodChannel methodChannel = this.f11700S;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        } else {
            l.k("methodChannel");
            throw null;
        }
    }
}
