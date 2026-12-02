package s0;

import O2.J7;
import kotlin.jvm.functions.Function2;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1657o extends AbstractC1907g implements Function2 {

    /* renamed from: X, reason: collision with root package name */
    public /* synthetic */ Object f12713X;

    /* JADX WARN: Type inference failed for: r0v0, types: [v5.e, x5.g, s0.o] */
    @Override // x5.AbstractC1901a
    public final v5.e e(Object obj, v5.e eVar) {
        ?? abstractC1907g = new AbstractC1907g(2, eVar);
        abstractC1907g.f12713X = obj;
        return abstractC1907g;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        J7.b(obj);
        return Boolean.valueOf(!(((X) this.f12713X) instanceof M));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1657o) e((X) obj, (v5.e) obj2)).h(C1686n.f12852a);
    }
}
