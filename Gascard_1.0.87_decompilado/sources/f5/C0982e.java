package f5;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0982e implements io.flutter.plugin.common.d {

    /* renamed from: H, reason: collision with root package name */
    public Map f7539H = new HashMap();

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ A2.f f7540L;

    public C0982e(A2.f fVar) {
        this.f7540L = fVar;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        C1567k c1567k = (C1567k) this.f7540L.f35L;
        if (c1567k == null) {
            ((io.flutter.plugin.common.a) result).a(this.f7539H);
        } else {
            if (!methodCall.f7810a.equals("getKeyboardState")) {
                ((io.flutter.plugin.common.a) result).b();
                return;
            }
            try {
                this.f7539H = Collections.unmodifiableMap(((V4.C) ((V4.E[]) c1567k.f12438L)[0]).f4671L);
            } catch (IllegalStateException e5) {
                ((io.flutter.plugin.common.a) result).c("error", e5.getMessage(), null);
            }
            ((io.flutter.plugin.common.a) result).a(this.f7539H);
        }
    }
}
