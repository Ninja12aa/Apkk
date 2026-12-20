package ia;

import java.util.concurrent.locks.LockSupport;

/* loaded from: classes3.dex */
final class e extends a {

    /* renamed from: c, reason: collision with root package name */
    private final Thread f29386c;

    /* renamed from: d, reason: collision with root package name */
    private final x0 f29387d;

    public e(r9.g gVar, Thread thread, x0 x0Var) {
        super(gVar, true, true);
        this.f29386c = thread;
        this.f29387d = x0Var;
    }

    public final Object H0() {
        c.a();
        try {
            x0 x0Var = this.f29387d;
            if (x0Var != null) {
                x0.b0(x0Var, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    x0 x0Var2 = this.f29387d;
                    long r02 = x0Var2 != null ? x0Var2.r0() : Long.MAX_VALUE;
                    if (O()) {
                        x0 x0Var3 = this.f29387d;
                        if (x0Var3 != null) {
                            x0.w(x0Var3, false, 1, null);
                        }
                        c.a();
                        Object h10 = r1.h(Y());
                        x xVar = h10 instanceof x ? (x) h10 : null;
                        if (xVar == null) {
                            return h10;
                        }
                        throw xVar.f29452a;
                    }
                    c.a();
                    LockSupport.parkNanos(this, r02);
                } catch (Throwable th) {
                    x0 x0Var4 = this.f29387d;
                    if (x0Var4 != null) {
                        x0.w(x0Var4, false, 1, null);
                    }
                    throw th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            x(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            c.a();
            throw th2;
        }
    }

    @Override // ia.q1
    protected boolean d0() {
        return true;
    }

    @Override // ia.q1
    protected void u(Object obj) {
        if (aa.k.a(Thread.currentThread(), this.f29386c)) {
            return;
        }
        Thread thread = this.f29386c;
        c.a();
        LockSupport.unpark(thread);
    }
}
