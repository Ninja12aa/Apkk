package G0;

import G4.v;
import R4.p;
import X2.AbstractC0323t;

/* loaded from: classes.dex */
public final class j extends K4.h implements p {

    /* renamed from: S, reason: collision with root package name */
    public int f1699S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ Object f1700T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ K4.h f1701U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j(p pVar, I4.f fVar) {
        super(2, fVar);
        this.f1701U = (K4.h) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [K4.h, R4.p] */
    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        j jVar = new j(this.f1701U, fVar);
        jVar.f1700T = obj;
        return jVar;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((j) create((g) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [K4.h, R4.p] */
    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f1699S;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b bVar = (b) this.f1700T;
            AbstractC0323t.b(obj);
            return bVar;
        }
        AbstractC0323t.b(obj);
        b bVar2 = new b(v.i(((g) this.f1700T).a()), false);
        this.f1700T = bVar2;
        this.f1699S = 1;
        return this.f1701U.invoke(bVar2, this) == aVar ? aVar : bVar2;
    }
}
