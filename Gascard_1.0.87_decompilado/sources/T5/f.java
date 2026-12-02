package T5;

import P5.AbstractC0603x;
import P5.C0596p;
import R5.r;
import s5.C1686n;
import w5.EnumC1877a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f extends e {

    /* renamed from: Q, reason: collision with root package name */
    public final S5.d f4277Q;

    public f(S5.d dVar, v5.j jVar, int i6, R5.a aVar) {
        super(jVar, i6, aVar);
        this.f4277Q = dVar;
    }

    @Override // T5.e
    public final Object a(r rVar, v5.e eVar) {
        Object k6 = this.f4277Q.k(new n(rVar), eVar);
        EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        C1686n c1686n = C1686n.f12852a;
        if (k6 != enumC1877a) {
            k6 = c1686n;
        }
        if (k6 == enumC1877a) {
            return k6;
        }
        return c1686n;
    }

    @Override // T5.e, S5.d
    public final Object k(S5.e eVar, v5.e eVar2) {
        v5.j c6;
        int i6 = this.f4275L;
        C1686n c1686n = C1686n.f12852a;
        if (i6 == -3) {
            v5.j context = eVar2.getContext();
            Boolean bool = Boolean.FALSE;
            C0596p c0596p = new C0596p(0);
            v5.j jVar = this.f4274H;
            if (!((Boolean) jVar.E(bool, c0596p)).booleanValue()) {
                c6 = context.H(jVar);
            } else {
                c6 = AbstractC0603x.c(context, jVar, false);
            }
            if (G5.i.a(c6, context)) {
                Object k6 = this.f4277Q.k(eVar, eVar2);
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                if (k6 != enumC1877a) {
                    k6 = c1686n;
                }
                if (k6 == enumC1877a) {
                    return k6;
                }
            } else {
                v5.f fVar = v5.f.f13849H;
                if (G5.i.a(c6.c(fVar), context.c(fVar))) {
                    v5.j context2 = eVar2.getContext();
                    if (!(eVar instanceof n)) {
                        eVar = new S5.l(eVar, context2);
                    }
                    Object b6 = j.b(c6, eVar, U5.b.l(c6), new d(this, (v5.e) null, 1), eVar2);
                    if (b6 == EnumC1877a.COROUTINE_SUSPENDED) {
                        return b6;
                    }
                }
            }
            return c1686n;
        }
        Object k7 = super.k(eVar, eVar2);
        if (k7 == EnumC1877a.COROUTINE_SUSPENDED) {
            return k7;
        }
        return c1686n;
    }

    @Override // T5.e
    public final String toString() {
        return this.f4277Q + " -> " + super.toString();
    }
}
