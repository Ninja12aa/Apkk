package C0;

import X2.AbstractC0323t;
import c5.InterfaceC0765t;

/* loaded from: classes.dex */
public final class L extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public int f543S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ K4.h f544T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C0046e f545U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public L(R4.p pVar, C0046e c0046e, I4.f fVar) {
        super(2, fVar);
        this.f544T = (K4.h) pVar;
        this.f545U = c0046e;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [K4.h, R4.p] */
    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        return new L(this.f544T, this.f545U, fVar);
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((L) create((InterfaceC0765t) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [K4.h, R4.p] */
    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f543S;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0323t.b(obj);
            return obj;
        }
        AbstractC0323t.b(obj);
        Object obj2 = this.f545U.f622b;
        this.f543S = 1;
        Object invoke = this.f544T.invoke(obj2, this);
        return invoke == aVar ? aVar : invoke;
    }
}
