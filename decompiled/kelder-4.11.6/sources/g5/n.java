package g5;

import R4.p;
import X2.AbstractC0323t;

/* loaded from: classes.dex */
public final class n extends K4.h implements p {

    /* renamed from: S, reason: collision with root package name */
    public int f9859S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ Object f9860T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ f5.f f9861U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(f5.f fVar, I4.f fVar2) {
        super(2, fVar2);
        this.f9861U = fVar;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        n nVar = new n(this.f9861U, fVar);
        nVar.f9860T = obj;
        return nVar;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((n) create(obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f9859S;
        if (i5 == 0) {
            AbstractC0323t.b(obj);
            Object obj2 = this.f9860T;
            this.f9859S = 1;
            if (this.f9861U.emit(obj2, this) == aVar) {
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
