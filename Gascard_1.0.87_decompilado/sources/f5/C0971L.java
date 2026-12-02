package f5;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.L, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0971L implements io.flutter.plugin.common.d {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ A2.f f7515H;

    public C0971L(A2.f fVar) {
        this.f7515H = fVar;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        A2.f fVar = this.f7515H;
        if (((io.flutter.plugin.editing.i) fVar.f35L) == null) {
            return;
        }
        String str = methodCall.f7810a;
        Object obj = methodCall.f7811b;
        if (!str.equals("SpellCheck.initiateSpellCheck")) {
            ((io.flutter.plugin.common.a) result).b();
            return;
        }
        try {
            ArrayList arrayList = (ArrayList) obj;
            ((io.flutter.plugin.editing.i) fVar.f35L).a((String) arrayList.get(0), (String) arrayList.get(1), (io.flutter.plugin.common.a) result);
        } catch (IllegalStateException e5) {
            ((io.flutter.plugin.common.a) result).c("error", e5.getMessage(), null);
        }
    }
}
