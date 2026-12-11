package g5;

import R4.p;
import X2.AbstractC0323t;
import f5.C1328d;
import f5.InterfaceC1329e;

/* loaded from: classes.dex */
public final class d extends K4.h implements p {

    /* renamed from: S, reason: collision with root package name */
    public int f9842S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ Object f9843T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C1328d f9844U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(C1328d c1328d, I4.f fVar) {
        super(2, fVar);
        this.f9844U = c1328d;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        d dVar = new d(this.f9844U, fVar);
        dVar.f9843T = obj;
        return dVar;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((f5.f) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f9842S;
        F4.p pVar = F4.p.f1660a;
        if (i5 == 0) {
            AbstractC0323t.b(obj);
            f5.f fVar = (f5.f) this.f9843T;
            this.f9842S = 1;
            Object collect = ((InterfaceC1329e) this.f9844U.f8842W).collect(fVar, this);
            if (collect != aVar) {
                collect = pVar;
            }
            if (collect == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0323t.b(obj);
        }
        return pVar;
    }
}
