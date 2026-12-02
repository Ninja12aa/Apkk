package L4;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import c5.InterfaceC0783a;
import g5.InterfaceC1012f;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class d implements io.flutter.plugin.common.d, InterfaceC0783a {

    /* renamed from: H, reason: collision with root package name */
    public MethodChannel f1931H;

    /* renamed from: L, reason: collision with root package name */
    public a f1932L;

    /* renamed from: M, reason: collision with root package name */
    public HandlerThread f1933M;

    /* renamed from: Q, reason: collision with root package name */
    public Handler f1934Q;

    public static String a(d dVar, MethodCall methodCall) {
        Map map = (Map) methodCall.f7811b;
        a aVar = dVar.f1932L;
        return ((String) aVar.f1919c) + "_" + ((String) map.get("key"));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [L4.a, java.lang.Object] */
    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        InterfaceC1012f interfaceC1012f = flutterPlugin$FlutterPluginBinding.f7746b;
        Context context = flutterPlugin$FlutterPluginBinding.f7745a;
        try {
            HashMap hashMap = new HashMap();
            ?? obj = new Object();
            obj.f1919c = "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIHNlY3VyZSBzdG9yYWdlCg";
            obj.f1920d = "FlutterSecureStorage";
            obj.f1925i = Boolean.FALSE;
            obj.f1921e = hashMap;
            obj.f1917a = context.getApplicationContext();
            obj.f1918b = StandardCharsets.UTF_8;
            this.f1932L = obj;
            HandlerThread handlerThread = new HandlerThread("com.it_nomads.fluttersecurestorage.worker");
            this.f1933M = handlerThread;
            handlerThread.start();
            this.f1934Q = new Handler(this.f1933M.getLooper());
            MethodChannel methodChannel = new MethodChannel(interfaceC1012f, "plugins.it_nomads.com/flutter_secure_storage");
            this.f1931H = methodChannel;
            methodChannel.b(this);
        } catch (Exception e5) {
            Log.e("FlutterSecureStoragePl", "Registration failed", e5);
        }
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        if (this.f1931H != null) {
            this.f1933M.quitSafely();
            this.f1933M = null;
            this.f1931H.b(null);
            this.f1931H = null;
        }
        this.f1932L = null;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        this.f1934Q.post(new c(this, methodCall, new b((io.flutter.plugin.common.a) result)));
    }
}
