package s0;

import O2.F7;
import O2.J7;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1658p extends AbstractC1907g implements F5.n {

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ int f12714X = 1;

    /* renamed from: Y, reason: collision with root package name */
    public int f12715Y;

    /* renamed from: Z, reason: collision with root package name */
    public /* synthetic */ Object f12716Z;

    public /* synthetic */ C1658p(int i6, v5.e eVar) {
        super(i6, eVar);
    }

    @Override // F5.n
    public final Object a(Object obj, Object obj2, Object obj3) {
        switch (this.f12714X) {
            case 0:
                return new C1658p((D) this.f12716Z, (v5.e) obj3).h(C1686n.f12852a);
            default:
                ((Boolean) obj2).getClass();
                C1658p c1658p = new C1658p(3, (v5.e) obj3);
                c1658p.f12716Z = (F) obj;
                return c1658p.h(C1686n.f12852a);
        }
    }

    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        switch (this.f12714X) {
            case 0:
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                int i6 = this.f12715Y;
                if (i6 != 0) {
                    if (i6 == 1) {
                        J7.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    D d6 = (D) this.f12716Z;
                    this.f12715Y = 1;
                    if (D.a(d6, this) == enumC1877a) {
                        return enumC1877a;
                    }
                }
                return C1686n.f12852a;
            default:
                EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
                int i7 = this.f12715Y;
                if (i7 != 0) {
                    if (i7 == 1) {
                        J7.b(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                J7.b(obj);
                F f2 = (F) this.f12716Z;
                this.f12715Y = 1;
                if (!f2.f12614b.get()) {
                    Object a6 = F7.a(f2.f12613a, new C1665x(f2, null, 1), this);
                    if (a6 == enumC1877a2) {
                        return enumC1877a2;
                    }
                    return a6;
                }
                throw new IllegalStateException("This scope has already been closed.");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1658p(D d6, v5.e eVar) {
        super(3, eVar);
        this.f12716Z = d6;
    }
}
