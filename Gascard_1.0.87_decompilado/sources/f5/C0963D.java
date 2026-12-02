package f5;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0963D implements io.flutter.plugin.common.d {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ C0964E f7500H;

    public C0963D(C0964E c0964e) {
        this.f7500H = c0964e;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.f7810a;
        Object obj = methodCall.f7811b;
        boolean equals = str.equals("get");
        C0964E c0964e = this.f7500H;
        if (!equals) {
            if (!str.equals("put")) {
                ((io.flutter.plugin.common.a) result).b();
                return;
            } else {
                c0964e.f7502b = (byte[]) obj;
                ((io.flutter.plugin.common.a) result).a(null);
                return;
            }
        }
        c0964e.f7506f = true;
        if (!c0964e.f7505e && c0964e.f7501a) {
            c0964e.f7504d = (io.flutter.plugin.common.a) result;
        } else {
            ((io.flutter.plugin.common.a) result).a(C0964E.a(c0964e.f7502b));
        }
    }
}
