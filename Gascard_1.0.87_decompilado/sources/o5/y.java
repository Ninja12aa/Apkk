package o5;

import O2.J7;
import kotlin.jvm.functions.Function2;
import s5.C1686n;
import v0.C1827a;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class y extends AbstractC1907g implements Function2 {

    /* renamed from: X, reason: collision with root package name */
    public /* synthetic */ Object f12316X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ v0.c f12317Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ double f12318Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(v0.c cVar, double d6, v5.e eVar) {
        super(2, eVar);
        this.f12317Y = cVar;
        this.f12318Z = d6;
    }

    @Override // x5.AbstractC1901a
    public final v5.e e(Object obj, v5.e eVar) {
        y yVar = new y(this.f12317Y, this.f12318Z, eVar);
        yVar.f12316X = obj;
        return yVar;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        C1827a c1827a = (C1827a) this.f12316X;
        EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        J7.b(obj);
        c1827a.d(this.f12317Y, new Double(this.f12318Z));
        return C1686n.f12852a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        y yVar = (y) e((C1827a) obj, (v5.e) obj2);
        C1686n c1686n = C1686n.f12852a;
        yVar.h(c1686n);
        return c1686n;
    }
}
