package f5;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0986i implements io.flutter.plugin.common.d {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ C0987j f7546H;

    public C0986i(C0987j c0987j) {
        this.f7546H = c0987j;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        C0987j c0987j = this.f7546H;
        if (c0987j.f7547a != null) {
            String str = methodCall.f7810a;
            try {
                if (str.hashCode() == -1307105544 && str.equals("activateSystemCursor")) {
                    try {
                        c0987j.f7547a.f((String) ((HashMap) methodCall.f7811b).get("kind"));
                        ((io.flutter.plugin.common.a) result).a(Boolean.TRUE);
                    } catch (Exception e5) {
                        ((io.flutter.plugin.common.a) result).c("error", "Error when setting cursors: " + e5.getMessage(), null);
                    }
                }
            } catch (Exception e6) {
                ((io.flutter.plugin.common.a) result).c("error", "Unhandled error: " + e6.getMessage(), null);
            }
        }
    }
}
