package p174kotlin.reflect.jvm.internal;

import Bd.O;
import Td.h;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p394yd.M;
import p409zd.g;

/* JADX INFO: loaded from: classes3.dex */
public class J0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I0.c f31318a;

    public J0(I0.c cVar) {
        this.f31318a = cVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = I0.c.f31311i;
        I0.c cVar = this.f31318a;
        O oC = cVar.B().w().c();
        if (oC != null) {
            return oC;
        }
        M mW = cVar.B().w();
        g.f38359k3.getClass();
        O oC2 = h.c(g.a.f38361b, mW);
        Intrinsics.checkNotNullExpressionValue(oC2, "createDefaultGetter(...)");
        return oC2;
    }
}
