package o5;

import O2.J7;
import kotlin.jvm.functions.Function2;
import s5.C1686n;
import v0.C1827a;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class v extends AbstractC1907g implements Function2 {

    /* renamed from: X, reason: collision with root package name */
    public /* synthetic */ Object f12304X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ v0.c f12305Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ boolean f12306Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(v0.c cVar, boolean z3, v5.e eVar) {
        super(2, eVar);
        this.f12305Y = cVar;
        this.f12306Z = z3;
    }

    @Override // x5.AbstractC1901a
    public final v5.e e(Object obj, v5.e eVar) {
        v vVar = new v(this.f12305Y, this.f12306Z, eVar);
        vVar.f12304X = obj;
        return vVar;
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        C1827a c1827a = (C1827a) this.f12304X;
        EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        J7.b(obj);
        c1827a.d(this.f12305Y, Boolean.valueOf(this.f12306Z));
        return C1686n.f12852a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        v vVar = (v) e((C1827a) obj, (v5.e) obj2);
        C1686n c1686n = C1686n.f12852a;
        vVar.h(c1686n);
        return c1686n;
    }
}
