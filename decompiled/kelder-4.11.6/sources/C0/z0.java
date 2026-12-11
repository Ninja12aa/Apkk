package C0;

import X2.AbstractC0323t;

/* loaded from: classes.dex */
public final class z0 extends K4.h implements R4.p {
    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        return new z0(2, fVar);
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        z0 z0Var = (z0) create((f5.f) obj, (I4.f) obj2);
        F4.p pVar = F4.p.f1660a;
        z0Var.invokeSuspend(pVar);
        return pVar;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        AbstractC0323t.b(obj);
        return F4.p.f1660a;
    }
}
