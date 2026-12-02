package P5;

import O2.J7;
import P2.AbstractC0468h;
import kotlin.jvm.functions.Function2;
import s5.AbstractC1680h;
import s5.C1677e;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1901a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0581a extends a0 implements v5.e, InterfaceC0599t {

    /* renamed from: M, reason: collision with root package name */
    public final v5.j f3779M;

    public AbstractC0581a(v5.j jVar, boolean z3) {
        super(z3);
        B((S) jVar.c(C0598s.f3816L));
        this.f3779M = jVar.H(this);
    }

    @Override // P5.a0
    public final void A(C0595o c0595o) {
        AbstractC0603x.f(c0595o, this.f3779M);
    }

    @Override // P5.a0
    public final void M(Object obj) {
        if (obj instanceof C0594n) {
            C0594n c0594n = (C0594n) obj;
            Throwable th = c0594n.f3809a;
            boolean z3 = true;
            if (C0594n.f3808b.get(c0594n) != 1) {
                z3 = false;
            }
            U(th, z3);
            return;
        }
        V(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W(EnumC0601v enumC0601v, AbstractC0581a abstractC0581a, Function2 function2) {
        enumC0601v.getClass();
        int i6 = AbstractC0600u.f3817a[enumC0601v.ordinal()];
        C1686n c1686n = C1686n.f12852a;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        throw new C1677e();
                    }
                    return;
                }
                try {
                    v5.j jVar = this.f3779M;
                    Object m6 = U5.b.m(jVar, null);
                    try {
                        G5.t.b(2, function2);
                        Object invoke = function2.invoke(abstractC0581a, this);
                        if (invoke != EnumC1877a.COROUTINE_SUSPENDED) {
                            resumeWith(invoke);
                            return;
                        }
                        return;
                    } finally {
                        U5.b.g(jVar, m6);
                    }
                } catch (Throwable th) {
                    th = th;
                    return;
                }
            }
            AbstractC0468h.a(((AbstractC1901a) function2).e(abstractC0581a, this)).resumeWith(c1686n);
            return;
        }
        try {
            U5.b.h(c1686n, AbstractC0468h.a(((AbstractC1901a) function2).e(abstractC0581a, this)));
        } finally {
            th = th;
            if (th instanceof B) {
                th = ((B) th).f3748H;
            }
            resumeWith(J7.a(th));
        }
    }

    @Override // P5.InterfaceC0599t
    public final v5.j e() {
        return this.f3779M;
    }

    @Override // v5.e
    public final v5.j getContext() {
        return this.f3779M;
    }

    @Override // P5.a0
    public final String p() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // v5.e
    public final void resumeWith(Object obj) {
        Throwable a6 = AbstractC1680h.a(obj);
        if (a6 != null) {
            obj = new C0594n(a6, false);
        }
        Object I4 = I(obj);
        if (I4 == AbstractC0603x.f3821d) {
            return;
        }
        k(I4);
    }

    public void V(Object obj) {
    }

    public void U(Throwable th, boolean z3) {
    }
}
