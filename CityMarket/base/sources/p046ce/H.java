package p046ce;

import p078ee.F;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.g;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p409zd.c;

/* JADX INFO: loaded from: classes3.dex */
public class H implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J f16732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f16733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F f16734c;

    public H(J j10, g gVar, F f10) {
        this.f16732a = j10;
        this.f16733b = gVar;
        this.f16734c = f10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        J j10 = this.f16732a;
        M mA = j10.a(j10.f16738a.f16825c);
        Intrinsics.c(mA);
        InterfaceC1505d<c, p174kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> interfaceC1505d = j10.f16738a.f16823a.f16806e;
        P returnType = this.f16734c.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        return interfaceC1505d.a(mA, this.f16733b, returnType);
    }
}
