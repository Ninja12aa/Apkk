package Q7;

import x7.C1496e;
import z7.C1573g;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class G0 extends V7.s {

    /* renamed from: e, reason: collision with root package name */
    public final ThreadLocal f5525e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public G0(InterfaceC1572f interfaceC1572f, z7.k kVar) {
        super(interfaceC1572f, kVar.get(r0) == null ? kVar.plus(r0) : kVar);
        H0 h02 = H0.f5526a;
        this.f5525e = new ThreadLocal();
        if (interfaceC1572f.getContext().get(C1573g.f18073a) instanceof A) {
            return;
        }
        Object l = V7.a.l(kVar, null);
        V7.a.f(kVar, l);
        S(kVar, l);
    }

    public final boolean R() {
        boolean z8 = this.threadLocalIsSet && this.f5525e.get() == null;
        this.f5525e.remove();
        return !z8;
    }

    public final void S(z7.k kVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f5525e.set(new C1496e(kVar, obj));
    }

    @Override // V7.s, Q7.u0
    public final void h(Object obj) {
        if (this.threadLocalIsSet) {
            C1496e c1496e = (C1496e) this.f5525e.get();
            if (c1496e != null) {
                V7.a.f((z7.k) c1496e.f17658a, c1496e.f17659b);
            }
            this.f5525e.remove();
        }
        Object r9 = E.r(obj);
        InterfaceC1572f interfaceC1572f = this.f7150d;
        z7.k context = interfaceC1572f.getContext();
        Object l = V7.a.l(context, null);
        G0 w9 = l != V7.a.f7117f ? E.w(interfaceC1572f, context, l) : null;
        try {
            this.f7150d.resumeWith(r9);
            if (w9 == null || w9.R()) {
                V7.a.f(context, l);
            }
        } catch (Throwable th) {
            if (w9 == null || w9.R()) {
                V7.a.f(context, l);
            }
            throw th;
        }
    }
}
