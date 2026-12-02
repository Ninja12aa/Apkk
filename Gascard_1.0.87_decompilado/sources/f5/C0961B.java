package f5;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import j5.C1366a;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0961B implements io.flutter.plugin.common.d {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ V0.a f7497H;

    public C0961B(V0.a aVar) {
        this.f7497H = aVar;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        V0.a aVar = this.f7497H;
        C1366a c1366a = (C1366a) aVar.f4559M;
        if (c1366a != null) {
            String str = methodCall.f7810a;
            Object obj = methodCall.f7811b;
            if (!str.equals("ProcessText.processTextAction")) {
                if (!str.equals("ProcessText.queryTextActions")) {
                    ((io.flutter.plugin.common.a) result).b();
                    return;
                }
                try {
                    ((io.flutter.plugin.common.a) result).a(c1366a.b());
                    return;
                } catch (IllegalStateException e5) {
                    ((io.flutter.plugin.common.a) result).c("error", e5.getMessage(), null);
                    return;
                }
            }
            try {
                ArrayList arrayList = (ArrayList) obj;
                ((C1366a) aVar.f4559M).a((String) arrayList.get(0), (String) arrayList.get(1), ((Boolean) arrayList.get(2)).booleanValue(), (io.flutter.plugin.common.a) result);
            } catch (IllegalStateException e6) {
                ((io.flutter.plugin.common.a) result).c("error", e6.getMessage(), null);
            }
        }
    }
}
