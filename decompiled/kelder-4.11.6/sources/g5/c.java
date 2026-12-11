package g5;

import R4.p;
import X2.AbstractC0323t;
import e5.r;
import f5.C1328d;

/* loaded from: classes.dex */
public final class c extends K4.h implements p {

    /* renamed from: S, reason: collision with root package name */
    public int f9839S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ Object f9840T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C1328d f9841U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(C1328d c1328d, I4.f fVar) {
        super(2, fVar);
        this.f9841U = c1328d;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        c cVar = new c(this.f9841U, fVar);
        cVar.f9840T = obj;
        return cVar;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((r) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f9839S;
        if (i5 == 0) {
            AbstractC0323t.b(obj);
            r rVar = (r) this.f9840T;
            this.f9839S = 1;
            if (this.f9841U.c(rVar, this) == aVar) {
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
