package P5;

import O2.J7;
import java.util.concurrent.CancellationException;
import x5.AbstractC1903c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class D extends W5.j {

    /* renamed from: M, reason: collision with root package name */
    public int f3750M;

    public D(int i6) {
        super(0L, false);
        this.f3750M = i6;
    }

    public abstract v5.e c();

    public Throwable e(Object obj) {
        C0594n c0594n;
        if (obj instanceof C0594n) {
            c0594n = (C0594n) obj;
        } else {
            c0594n = null;
        }
        if (c0594n == null) {
            return null;
        }
        return c0594n.f3809a;
    }

    public final void h(Throwable th) {
        AbstractC0603x.f(new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th), c().getContext());
    }

    public abstract Object j();

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
    
        r4 = (P5.S) r5.c(P5.C0598s.f3816L);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        m0 m0Var;
        try {
            v5.e c6 = c();
            G5.i.d("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>", c6);
            U5.g gVar = (U5.g) c6;
            AbstractC1903c abstractC1903c = gVar.f4505X;
            Object obj = gVar.f4507Z;
            v5.j context = abstractC1903c.getContext();
            Object m6 = U5.b.m(context, obj);
            S s6 = null;
            if (m6 != U5.b.f4494d) {
                m0Var = AbstractC0603x.n(abstractC1903c, context, m6);
            } else {
                m0Var = null;
            }
            try {
                v5.j context2 = abstractC1903c.getContext();
                Object j = j();
                Throwable e5 = e(j);
                if (e5 == null) {
                    int i6 = this.f3750M;
                    boolean z3 = true;
                    if (i6 != 1 && i6 != 2) {
                        z3 = false;
                    }
                }
                if (s6 != null && !s6.a()) {
                    CancellationException C6 = s6.C();
                    b(C6);
                    abstractC1903c.resumeWith(J7.a(C6));
                } else if (e5 != null) {
                    abstractC1903c.resumeWith(J7.a(e5));
                } else {
                    abstractC1903c.resumeWith(g(j));
                }
                if (m0Var == null || m0Var.Y()) {
                    U5.b.g(context, m6);
                }
            } catch (Throwable th) {
                if (m0Var == null || m0Var.Y()) {
                    U5.b.g(context, m6);
                }
                throw th;
            }
        } catch (B e6) {
            AbstractC0603x.f(e6.f3748H, c().getContext());
        } catch (Throwable th2) {
            h(th2);
        }
    }

    public void b(CancellationException cancellationException) {
    }

    public Object g(Object obj) {
        return obj;
    }
}
