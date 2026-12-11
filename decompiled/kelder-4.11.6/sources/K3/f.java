package K3;

import F2.C;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import k3.C1488a;
import k3.C1498k;
import k3.C1504q;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public final l f2278a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f2279b = new AtomicInteger(0);

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f2280c = new AtomicBoolean(false);

    public f(l lVar) {
        this.f2278a = lVar;
    }

    public final C1504q a(final Executor executor, Callable callable, final i1.n nVar) {
        C.j(this.f2279b.get() > 0);
        if (((C1504q) nVar.f9994T).j()) {
            C1504q c1504q = new C1504q();
            c1504q.r();
            return c1504q;
        }
        final C1488a c1488a = new C1488a();
        final C1498k c1498k = new C1498k(c1488a.f10494a);
        this.f2278a.d(new r(this, nVar, c1488a, callable, c1498k, 0), new Executor() { // from class: K3.q
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RuntimeException e6) {
                    if (((C1504q) nVar.f9994T).j()) {
                        c1488a.a();
                    } else {
                        c1498k.a(e6);
                    }
                    throw e6;
                }
            }
        });
        return c1498k.f10495a;
    }
}
