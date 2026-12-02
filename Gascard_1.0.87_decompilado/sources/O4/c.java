package O4;

import A.j;
import android.net.ConnectivityManager;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements io.flutter.plugin.common.d {

    /* renamed from: H, reason: collision with root package name */
    public final j f3297H;

    public c(j jVar) {
        this.f3297H = jVar;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if ("check".equals(methodCall.f7810a)) {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f3297H.f24L;
            ((io.flutter.plugin.common.a) result).a(j.T(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())));
            return;
        }
        ((io.flutter.plugin.common.a) result).b();
    }
}
