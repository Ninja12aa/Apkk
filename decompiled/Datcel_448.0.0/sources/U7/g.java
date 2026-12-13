package U7;

import Q7.C0244x;
import Q7.E;
import x7.C1502k;
import z7.C1573g;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class g extends e {

    /* renamed from: d, reason: collision with root package name */
    public final T7.d f6864d;

    public g(T7.d dVar, z7.k kVar, int i9, S7.a aVar) {
        super(kVar, i9, aVar);
        this.f6864d = dVar;
    }

    @Override // U7.e, T7.d
    public final Object E(T7.e eVar, InterfaceC1572f interfaceC1572f) {
        C1502k c1502k = C1502k.f17666a;
        if (this.f6859b == -3) {
            z7.k context = interfaceC1572f.getContext();
            Boolean bool = Boolean.FALSE;
            C0244x c0244x = C0244x.f5619c;
            z7.k kVar = this.f6858a;
            z7.k plus = !((Boolean) kVar.fold(bool, c0244x)).booleanValue() ? context.plus(kVar) : E.h(context, kVar, false);
            if (kotlin.jvm.internal.k.a(plus, context)) {
                Object E8 = this.f6864d.E(eVar, interfaceC1572f);
                A7.a aVar = A7.a.f168a;
                if (E8 != aVar) {
                    E8 = c1502k;
                }
                if (E8 == aVar) {
                    return E8;
                }
            } else {
                C1573g c1573g = C1573g.f18073a;
                if (kotlin.jvm.internal.k.a(plus.get(c1573g), context.get(c1573g))) {
                    z7.k context2 = interfaceC1572f.getContext();
                    if (!(eVar instanceof q)) {
                        eVar = new T7.l(eVar, context2);
                    }
                    Object b9 = k.b(plus, eVar, V7.a.k(plus), new f(this, null), interfaceC1572f);
                    if (b9 == A7.a.f168a) {
                        return b9;
                    }
                }
            }
        }
        Object E9 = super.E(eVar, interfaceC1572f);
        return E9 == A7.a.f168a ? E9 : c1502k;
    }

    @Override // U7.e
    public final Object a(S7.r rVar, InterfaceC1572f interfaceC1572f) {
        Object E8 = this.f6864d.E(new q(rVar), interfaceC1572f);
        A7.a aVar = A7.a.f168a;
        C1502k c1502k = C1502k.f17666a;
        if (E8 != aVar) {
            E8 = c1502k;
        }
        return E8 == aVar ? E8 : c1502k;
    }

    @Override // U7.e
    public final e b(z7.k kVar, int i9, S7.a aVar) {
        return new g(this.f6864d, kVar, i9, aVar);
    }

    @Override // U7.e
    public final String toString() {
        return this.f6864d + " -> " + super.toString();
    }
}
