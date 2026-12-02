package s0;

import O2.J7;
import kotlin.jvm.functions.Function1;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1648f extends AbstractC1907g implements Function1 {

    /* renamed from: X, reason: collision with root package name */
    public int f12677X;

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        int i6 = this.f12677X;
        if (i6 != 0) {
            if (i6 == 1) {
                J7.b(obj);
                return C1686n.f12852a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        J7.b(obj);
        this.f12677X = 1;
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC1907g abstractC1907g = new AbstractC1907g(1, (v5.e) obj);
        C1686n c1686n = C1686n.f12852a;
        abstractC1907g.h(c1686n);
        return c1686n;
    }
}
