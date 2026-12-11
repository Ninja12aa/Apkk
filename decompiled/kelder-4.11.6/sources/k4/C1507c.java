package k4;

import X2.AbstractC0358y4;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* renamed from: k4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1507c extends AbstractC0358y4 {

    /* renamed from: T, reason: collision with root package name */
    public final C1506b f10524T;

    /* renamed from: U, reason: collision with root package name */
    public final MethodCall f10525U;

    public C1507c(MethodCall methodCall, MethodChannel.Result result) {
        this.f10525U = methodCall;
        this.f10524T = new C1506b(result);
    }

    @Override // X2.AbstractC0358y4
    public final Object a(String str) {
        return this.f10525U.argument(str);
    }

    @Override // X2.AbstractC0358y4
    public final String b() {
        return this.f10525U.method;
    }

    @Override // X2.AbstractC0358y4
    public final InterfaceC1508d d() {
        return this.f10524T;
    }

    @Override // X2.AbstractC0358y4
    public final boolean g() {
        return this.f10525U.hasArgument("transactionId");
    }
}
