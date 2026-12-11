package c5;

import X2.AbstractC0323t;
import X2.B2;

/* renamed from: c5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0747a extends c0 implements I4.f, InterfaceC0765t {

    /* renamed from: U, reason: collision with root package name */
    public final I4.k f6588U;

    public AbstractC0747a(I4.k kVar, boolean z2) {
        super(z2);
        E((U) kVar.f(C0764s.f6636T));
        this.f6588U = kVar.m(this);
    }

    @Override // c5.c0
    public final void D(F4.f fVar) {
        AbstractC0767v.i(this.f6588U, fVar);
    }

    @Override // c5.c0
    public final void L(Object obj) {
        if (!(obj instanceof C0762p)) {
            U(obj);
        } else {
            C0762p c0762p = (C0762p) obj;
            T(c0762p.f6631a, C0762p.f6630b.get(c0762p) == 1);
        }
    }

    public final void V(EnumC0766u enumC0766u, AbstractC0747a abstractC0747a, R4.p pVar) {
        Object invoke;
        int ordinal = enumC0766u.ordinal();
        F4.p pVar2 = F4.p.f1660a;
        if (ordinal == 0) {
            try {
                h5.b.h(B2.b(B2.a(pVar, abstractC0747a, this)), pVar2);
                return;
            } finally {
                th = th;
                if (th instanceof A) {
                    th = ((A) th).f6559S;
                }
                resumeWith(AbstractC0323t.a(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                kotlin.jvm.internal.l.f(pVar, "<this>");
                B2.b(B2.a(pVar, abstractC0747a, this)).resumeWith(pVar2);
                return;
            }
            if (ordinal != 3) {
                throw new F4.f();
            }
            try {
                I4.k kVar = this.f6588U;
                Object n4 = h5.b.n(kVar, null);
                try {
                    if (pVar instanceof K4.a) {
                        kotlin.jvm.internal.y.b(2, pVar);
                        invoke = pVar.invoke(abstractC0747a, this);
                    } else {
                        invoke = B2.c(pVar, abstractC0747a, this);
                    }
                    h5.b.g(kVar, n4);
                    if (invoke != J4.a.f2168S) {
                        resumeWith(invoke);
                    }
                } catch (Throwable th) {
                    h5.b.g(kVar, n4);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // c5.InterfaceC0765t
    public final I4.k d() {
        return this.f6588U;
    }

    @Override // I4.f
    public final I4.k getContext() {
        return this.f6588U;
    }

    @Override // I4.f
    public final void resumeWith(Object obj) {
        Throwable a3 = F4.j.a(obj);
        if (a3 != null) {
            obj = new C0762p(a3, false);
        }
        Object I5 = I(obj);
        if (I5 == AbstractC0767v.f6644e) {
            return;
        }
        l(I5);
    }

    @Override // c5.c0
    public final String t() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    public void U(Object obj) {
    }

    public void T(Throwable th, boolean z2) {
    }
}
