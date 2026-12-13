package U7;

import Q7.C;
import Q7.D;
import Q7.E;
import T7.t;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class c extends B7.i implements I7.p {

    /* renamed from: a, reason: collision with root package name */
    public int f6851a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f6852b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T7.e f6853c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f6854d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(T7.e eVar, e eVar2, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f6853c = eVar;
        this.f6854d = eVar2;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        c cVar = new c(this.f6853c, this.f6854d, interfaceC1572f);
        cVar.f6852b = obj;
        return cVar;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f6851a;
        C1502k c1502k = C1502k.f17666a;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p8.a.B(obj);
            return c1502k;
        }
        p8.a.B(obj);
        C c3 = (C) this.f6852b;
        e eVar = this.f6854d;
        int i10 = eVar.f6859b;
        if (i10 == -3) {
            i10 = -2;
        }
        D d4 = D.f5507b;
        I7.p dVar = new d(eVar, null);
        S7.q qVar = new S7.q(E.q(c3, eVar.f6858a), S7.j.a(i10, eVar.f6860c, 4));
        qVar.Q(d4, qVar, dVar);
        this.f6851a = 1;
        Object b9 = t.b(this.f6853c, qVar, true, this);
        if (b9 != aVar) {
            b9 = c1502k;
        }
        return b9 == aVar ? aVar : c1502k;
    }
}
