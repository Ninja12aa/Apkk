package p174kotlin.reflect.jvm.internal;

import Bd.P;
import Td.h;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p394yd.M;
import p394yd.O;
import p409zd.g;

/* JADX INFO: loaded from: classes3.dex */
public class L0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I0.d f31338a;

    public L0(I0.d dVar) {
        this.f31338a = dVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = I0.d.f31314i;
        I0.d dVar = this.f31338a;
        O oG = dVar.B().w().g();
        if (oG != null) {
            return oG;
        }
        M mW = dVar.B().w();
        g.f38359k3.getClass();
        g.a.C0515a c0515a = g.a.f38361b;
        P pD = h.d(mW, c0515a, c0515a);
        Intrinsics.checkNotNullExpressionValue(pD, "createDefaultSetter(...)");
        return pD;
    }
}
