package e5;

import X2.AbstractC0323t;
import c5.InterfaceC0765t;

/* loaded from: classes.dex */
public final class l extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public int f8791S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ Object f8792T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ t f8793U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f8794V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(t tVar, Object obj, I4.f fVar) {
        super(2, fVar);
        this.f8793U = tVar;
        this.f8794V = obj;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        l lVar = new l(this.f8793U, this.f8794V, fVar);
        lVar.f8792T = obj;
        return lVar;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((l) create((InterfaceC0765t) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        Object a3;
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f8791S;
        Object obj2 = F4.p.f1660a;
        try {
            if (i5 == 0) {
                AbstractC0323t.b(obj);
                t tVar = this.f8793U;
                Object obj3 = this.f8794V;
                this.f8791S = 1;
                if (tVar.e(this, obj3) == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0323t.b(obj);
            }
            a3 = obj2;
        } catch (Throwable th) {
            a3 = AbstractC0323t.a(th);
        }
        if (a3 instanceof F4.i) {
            obj2 = new h(F4.j.a(a3));
        }
        return new j(obj2);
    }
}
