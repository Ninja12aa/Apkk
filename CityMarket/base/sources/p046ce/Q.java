package p046ce;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p394yd.C3379q;

/* JADX INFO: loaded from: classes3.dex */
public class Q implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f16761a;

    public Q(W w10) {
        this.f16761a = w10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        C1516o c1516o = this.f16761a.f16767a;
        b bVarA = K.a(c1516o.f16824b, iIntValue);
        boolean z10 = bVarA.f32387c;
        C1514m c1514m = c1516o.f16823a;
        return z10 ? c1514m.b(bVarA) : C3379q.b(c1514m.f16803b, bVarA);
    }
}
