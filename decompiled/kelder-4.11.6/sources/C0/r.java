package C0;

import X2.AbstractC0323t;

/* loaded from: classes.dex */
public final class r extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public /* synthetic */ Object f717S;

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        r rVar = new r(2, fVar);
        rVar.f717S = obj;
        return rVar;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((r) create((B0) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        AbstractC0323t.b(obj);
        return Boolean.valueOf(!(((B0) this.f717S) instanceof C0047e0));
    }
}
