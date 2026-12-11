package C0;

import X2.AbstractC0323t;

/* loaded from: classes.dex */
public final class P extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public int f557S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ Object f558T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ T f559U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(T t3, I4.f fVar) {
        super(2, fVar);
        this.f559U = t3;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        P p6 = new P(this.f559U, fVar);
        p6.f558T = obj;
        return p6;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((P) create((g0) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f557S;
        if (i5 == 0) {
            AbstractC0323t.b(obj);
            g0 g0Var = (g0) this.f558T;
            this.f557S = 1;
            if (T.c(this.f559U, g0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0323t.b(obj);
        }
        return F4.p.f1660a;
    }
}
