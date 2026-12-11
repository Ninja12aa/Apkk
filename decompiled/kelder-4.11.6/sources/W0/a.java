package W0;

import I4.f;
import K4.h;
import R4.p;
import X0.e;
import X2.AbstractC0323t;
import c5.InterfaceC0765t;

/* loaded from: classes.dex */
public final class a extends h implements p {

    /* renamed from: S, reason: collision with root package name */
    public int f3559S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ d f3560T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, f fVar) {
        super(2, fVar);
        this.f3560T = dVar;
    }

    @Override // K4.a
    public final f create(Object obj, f fVar) {
        return new a(this.f3560T, fVar);
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((a) create((InterfaceC0765t) obj, (f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f3559S;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0323t.b(obj);
            return obj;
        }
        AbstractC0323t.b(obj);
        e eVar = this.f3560T.f3568a;
        this.f3559S = 1;
        Object c6 = eVar.c(this);
        return c6 == aVar ? aVar : c6;
    }
}
