package O4;

import A.j;
import android.content.Context;
import android.net.ConnectivityManager;
import c5.InterfaceC0783a;
import e3.m;
import g5.InterfaceC1012f;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodChannel;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class d implements InterfaceC0783a {

    /* renamed from: H, reason: collision with root package name */
    public MethodChannel f3298H;

    /* renamed from: L, reason: collision with root package name */
    public m f3299L;

    /* renamed from: M, reason: collision with root package name */
    public b f3300M;

    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        InterfaceC1012f interfaceC1012f = flutterPlugin$FlutterPluginBinding.f7746b;
        Context context = flutterPlugin$FlutterPluginBinding.f7745a;
        this.f3298H = new MethodChannel(interfaceC1012f, "dev.fluttercommunity.plus/connectivity");
        this.f3299L = new m(interfaceC1012f, "dev.fluttercommunity.plus/connectivity_status");
        j jVar = new j(15, (ConnectivityManager) context.getSystemService("connectivity"));
        c cVar = new c(jVar);
        this.f3300M = new b(context, jVar);
        this.f3298H.b(cVar);
        this.f3299L.U(this.f3300M);
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f3298H.b(null);
        this.f3299L.U(null);
        this.f3300M.onCancel();
        this.f3298H = null;
        this.f3299L = null;
        this.f3300M = null;
    }
}
