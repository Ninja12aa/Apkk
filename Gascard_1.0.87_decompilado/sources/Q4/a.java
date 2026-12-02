package Q4;

import G5.i;
import H.C0079i;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements io.flutter.plugin.common.d {

    /* renamed from: H, reason: collision with root package name */
    public final C0079i f3868H;

    /* renamed from: L, reason: collision with root package name */
    public final d f3869L;

    public a(C0079i c0079i, d dVar) {
        i.f("manager", dVar);
        this.f3868H = c0079i;
        this.f3869L = dVar;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        i.f("call", methodCall);
        if (methodCall.f7811b instanceof Map) {
            d dVar = this.f3869L;
            dVar.getClass();
            AtomicBoolean atomicBoolean = dVar.f3875L;
            if (atomicBoolean.compareAndSet(true, false)) {
                SharePlusPendingIntent.f7186a = "";
                atomicBoolean.set(false);
                dVar.f3874H = (io.flutter.plugin.common.a) result;
            } else {
                io.flutter.plugin.common.a aVar = dVar.f3874H;
                if (aVar != null) {
                    aVar.a("dev.fluttercommunity.plus/share/unavailable");
                }
                SharePlusPendingIntent.f7186a = "";
                atomicBoolean.set(false);
                dVar.f3874H = (io.flutter.plugin.common.a) result;
            }
            try {
                String str = methodCall.f7810a;
                int hashCode = str.hashCode();
                C0079i c0079i = this.f3868H;
                if (hashCode != -1811378728) {
                    if (hashCode != -743768819) {
                        if (hashCode == 109400031 && str.equals("share")) {
                            Object a6 = methodCall.a("text");
                            i.d("null cannot be cast to non-null type kotlin.String", a6);
                            c0079i.h((String) a6, (String) methodCall.a("subject"));
                            return;
                        }
                    } else if (str.equals("shareUri")) {
                        Object a7 = methodCall.a("uri");
                        i.d("null cannot be cast to non-null type kotlin.String", a7);
                        c0079i.h((String) a7, null);
                        return;
                    }
                } else if (str.equals("shareFiles")) {
                    Object a8 = methodCall.a("paths");
                    i.c(a8);
                    c0079i.i((List) a8, (List) methodCall.a("mimeTypes"), (String) methodCall.a("text"), (String) methodCall.a("subject"));
                    return;
                }
                ((io.flutter.plugin.common.a) result).b();
                return;
            } catch (Throwable th) {
                atomicBoolean.set(true);
                dVar.f3874H = null;
                ((io.flutter.plugin.common.a) result).c("Share failed", th.getMessage(), th);
                return;
            }
        }
        throw new IllegalArgumentException("Map arguments expected");
    }
}
