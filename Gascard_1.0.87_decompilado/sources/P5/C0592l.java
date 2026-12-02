package P5;

import P2.AbstractC0468h;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P5.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0592l extends a0 {
    public final Object U(AbstractC1907g abstractC1907g) {
        Object m6;
        while (true) {
            Object obj = a0.f3780H.get(this);
            if (!(obj instanceof O)) {
                if (!(obj instanceof C0594n)) {
                    m6 = AbstractC0603x.m(obj);
                } else {
                    throw ((C0594n) obj).f3809a;
                }
            } else if (Q(obj) >= 0) {
                X x6 = new X(AbstractC0468h.a(abstractC1907g), this);
                x6.s();
                x6.u(new G(AbstractC0603x.g(this, true, new C0589i(2, x6))));
                m6 = x6.r();
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                break;
            }
        }
        EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
        return m6;
    }
}
