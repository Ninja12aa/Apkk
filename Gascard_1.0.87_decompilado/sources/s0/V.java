package s0;

import O2.J7;
import kotlin.jvm.functions.Function2;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class V extends AbstractC1907g implements Function2 {
    @Override // x5.AbstractC1901a
    public final v5.e e(Object obj, v5.e eVar) {
        return new AbstractC1907g(2, eVar);
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        J7.b(obj);
        return C1686n.f12852a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        V v6 = (V) e((S5.e) obj, (v5.e) obj2);
        C1686n c1686n = C1686n.f12852a;
        v6.h(c1686n);
        return c1686n;
    }
}
