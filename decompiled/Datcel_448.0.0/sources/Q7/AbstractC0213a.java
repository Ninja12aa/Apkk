package Q7;

import a.AbstractC0345a;
import x7.C1498g;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: Q7.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0213a extends u0 implements InterfaceC1572f, C {

    /* renamed from: c, reason: collision with root package name */
    public final z7.k f5549c;

    public AbstractC0213a(z7.k kVar, boolean z8) {
        super(z8);
        z((InterfaceC0226g0) kVar.get(B.f5504b));
        this.f5549c = kVar.plus(this);
    }

    @Override // Q7.u0
    public final void H(Object obj) {
        if (!(obj instanceof C0242v)) {
            P(obj);
        } else {
            C0242v c0242v = (C0242v) obj;
            O(c0242v.f5616a, C0242v.f5615b.get(c0242v) != 0);
        }
    }

    public final void Q(D d4, AbstractC0213a abstractC0213a, I7.p pVar) {
        Object invoke;
        int ordinal = d4.ordinal();
        if (ordinal == 0) {
            t2.c.D(pVar, abstractC0213a, this);
            return;
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                kotlin.jvm.internal.k.f(pVar, "<this>");
                AbstractC0345a.m(AbstractC0345a.e(pVar, abstractC0213a, this)).resumeWith(C1502k.f17666a);
                return;
            }
            if (ordinal != 3) {
                throw new B6.b();
            }
            try {
                z7.k kVar = this.f5549c;
                Object l = V7.a.l(kVar, null);
                try {
                    if (pVar instanceof B7.a) {
                        kotlin.jvm.internal.v.b(2, pVar);
                        invoke = pVar.invoke(abstractC0213a, this);
                    } else {
                        invoke = AbstractC0345a.x(pVar, abstractC0213a, this);
                    }
                    V7.a.f(kVar, l);
                    if (invoke != A7.a.f168a) {
                        resumeWith(invoke);
                    }
                } catch (Throwable th) {
                    V7.a.f(kVar, l);
                    throw th;
                }
            } catch (Throwable th2) {
                resumeWith(p8.a.e(th2));
            }
        }
    }

    @Override // Q7.C
    public final z7.k a() {
        return this.f5549c;
    }

    @Override // z7.InterfaceC1572f
    public final z7.k getContext() {
        return this.f5549c;
    }

    @Override // Q7.u0
    public final String m() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // z7.InterfaceC1572f
    public final void resumeWith(Object obj) {
        Throwable a2 = C1498g.a(obj);
        if (a2 != null) {
            obj = new C0242v(a2, false);
        }
        Object D8 = D(obj);
        if (D8 == E.f5514e) {
            return;
        }
        h(D8);
    }

    @Override // Q7.u0
    public final void y(B6.b bVar) {
        E.l(bVar, this.f5549c);
    }

    public void P(Object obj) {
    }

    public void O(Throwable th, boolean z8) {
    }
}
