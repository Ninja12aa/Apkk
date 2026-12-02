package P5;

import s5.C1678f;
import x5.AbstractC1903c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m0 extends U5.r {

    /* renamed from: X, reason: collision with root package name */
    public final ThreadLocal f3807X;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m0(v5.j jVar, AbstractC1903c abstractC1903c) {
        super(abstractC1903c, r0);
        v5.j jVar2;
        n0 n0Var = n0.f3810H;
        if (jVar.c(n0Var) == null) {
            jVar2 = jVar.H(n0Var);
        } else {
            jVar2 = jVar;
        }
        this.f3807X = new ThreadLocal();
        if (!(abstractC1903c.getContext().c(v5.f.f13849H) instanceof r)) {
            Object m6 = U5.b.m(jVar, null);
            U5.b.g(jVar, m6);
            a0(jVar, m6);
        }
    }

    @Override // U5.r
    public final void X() {
        Z();
    }

    public final boolean Y() {
        boolean z3;
        if (this.threadLocalIsSet && this.f3807X.get() == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f3807X.remove();
        return !z3;
    }

    public final void Z() {
        if (this.threadLocalIsSet) {
            C1678f c1678f = (C1678f) this.f3807X.get();
            if (c1678f != null) {
                U5.b.g((v5.j) c1678f.f12839H, c1678f.f12840L);
            }
            this.f3807X.remove();
        }
    }

    public final void a0(v5.j jVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f3807X.set(new C1678f(jVar, obj));
    }

    @Override // U5.r, P5.a0
    public final void k(Object obj) {
        Z();
        Object i6 = AbstractC0603x.i(obj);
        v5.e eVar = this.f4528Q;
        v5.j context = eVar.getContext();
        m0 m0Var = null;
        Object m6 = U5.b.m(context, null);
        if (m6 != U5.b.f4494d) {
            m0Var = AbstractC0603x.n(eVar, context, m6);
        }
        try {
            eVar.resumeWith(i6);
            if (m0Var != null && !m0Var.Y()) {
                return;
            }
            U5.b.g(context, m6);
        } catch (Throwable th) {
            if (m0Var == null || m0Var.Y()) {
                U5.b.g(context, m6);
            }
            throw th;
        }
    }
}
