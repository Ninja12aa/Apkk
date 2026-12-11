package g5;

import R4.p;
import X2.AbstractC0269j4;
import X2.AbstractC0323t;
import c5.AbstractC0767v;
import c5.EnumC0766u;
import c5.InterfaceC0765t;
import e5.q;
import f5.C;
import f5.C1328d;

/* loaded from: classes.dex */
public final class b extends K4.h implements p {

    /* renamed from: S, reason: collision with root package name */
    public int f9835S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ Object f9836T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ f5.f f9837U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ C1328d f9838V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f5.f fVar, C1328d c1328d, I4.f fVar2) {
        super(2, fVar2);
        this.f9837U = fVar;
        this.f9838V = c1328d;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        b bVar = new b(this.f9837U, this.f9838V, fVar);
        bVar.f9836T = obj;
        return bVar;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((InterfaceC0765t) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f9835S;
        F4.p pVar = F4.p.f1660a;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0323t.b(obj);
            return pVar;
        }
        AbstractC0323t.b(obj);
        InterfaceC0765t interfaceC0765t = (InterfaceC0765t) this.f9836T;
        C1328d c1328d = this.f9838V;
        int i6 = c1328d.f8839T;
        if (i6 == -3) {
            i6 = -2;
        }
        EnumC0766u enumC0766u = EnumC0766u.f6638T;
        p cVar = new c(c1328d, null);
        q qVar = new q(AbstractC0767v.l(interfaceC0765t, c1328d.f8838S), AbstractC0269j4.a(i6, c1328d.f8840U, 4));
        qVar.V(enumC0766u, qVar, cVar);
        this.f9835S = 1;
        Object c6 = C.c(this.f9837U, qVar, true, this);
        if (c6 != aVar) {
            c6 = pVar;
        }
        return c6 == aVar ? aVar : pVar;
    }
}
