package C0;

import X2.AbstractC0323t;
import c5.InterfaceC0765t;

/* loaded from: classes.dex */
public final class j0 extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ n0 f650S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(n0 n0Var, I4.f fVar) {
        super(2, fVar);
        this.f650S = n0Var;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        return new j0(this.f650S, fVar);
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((j0) create((InterfaceC0765t) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        AbstractC0323t.b(obj);
        return new Integer(v0.f737b.nativeIncrementAndGetCounterValue(((v0) this.f650S.f699i.getValue()).f738a));
    }
}
