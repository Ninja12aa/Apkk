package X0;

import R4.p;
import X2.AbstractC0323t;
import c5.InterfaceC0765t;

/* loaded from: classes.dex */
public final class d extends K4.h implements p {

    /* renamed from: S, reason: collision with root package name */
    public /* synthetic */ Object f3645S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ e f3646T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, I4.f fVar) {
        super(2, fVar);
        this.f3646T = eVar;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        d dVar = new d(this.f3646T, fVar);
        dVar.f3645S = obj;
        return dVar;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        ((d) create((InterfaceC0765t) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
        throw null;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        AbstractC0323t.b(obj);
        throw null;
    }
}
