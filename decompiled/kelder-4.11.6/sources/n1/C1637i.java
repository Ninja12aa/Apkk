package n1;

import R4.p;
import X2.AbstractC0293n4;
import X2.AbstractC0323t;
import android.app.Activity;
import e5.r;
import o1.InterfaceC1660a;

/* renamed from: n1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1637i extends K4.h implements p {

    /* renamed from: S, reason: collision with root package name */
    public int f11300S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ Object f11301T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C1630b f11302U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Activity f11303V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1637i(C1630b c1630b, Activity activity, I4.f fVar) {
        super(2, fVar);
        this.f11302U = c1630b;
        this.f11303V = activity;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        C1637i c1637i = new C1637i(this.f11302U, this.f11303V, fVar);
        c1637i.f11301T = obj;
        return c1637i;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C1637i) create((r) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f11300S;
        if (i5 == 0) {
            AbstractC0323t.b(obj);
            r rVar = (r) this.f11301T;
            M.p pVar = new M.p(3, rVar);
            C1630b c1630b = this.f11302U;
            ((InterfaceC1660a) c1630b.f11286c).a(this.f11303V, new X0.c(), pVar);
            E0.a aVar2 = new E0.a(2, c1630b, pVar);
            this.f11300S = 1;
            if (AbstractC0293n4.a(rVar, aVar2, this) == aVar) {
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
