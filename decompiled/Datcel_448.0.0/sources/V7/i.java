package V7;

import I.RunnableC0054c;
import Q7.A;
import Q7.C0234m;
import Q7.E0;
import Q7.G;
import Q7.J;
import Q7.O;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class i extends A implements J {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7130u = AtomicIntegerFieldUpdater.newUpdater(i.class, "runningWorkers$volatile");

    /* renamed from: c, reason: collision with root package name */
    public final X7.l f7131c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7132d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ J f7133e;

    /* renamed from: f, reason: collision with root package name */
    public final l f7134f;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* renamed from: t, reason: collision with root package name */
    public final Object f7135t;

    /* JADX WARN: Multi-variable type inference failed */
    public i(X7.l lVar, int i9) {
        this.f7131c = lVar;
        this.f7132d = i9;
        J j9 = lVar instanceof J ? (J) lVar : null;
        this.f7133e = j9 == null ? G.f5524a : j9;
        this.f7134f = new l();
        this.f7135t = new Object();
    }

    @Override // Q7.J
    public final void a(long j9, C0234m c0234m) {
        this.f7133e.a(j9, c0234m);
    }

    @Override // Q7.J
    public final O b(long j9, E0 e02, z7.k kVar) {
        return this.f7133e.b(j9, e02, kVar);
    }

    @Override // Q7.A
    public final void c(z7.k kVar, Runnable runnable) {
        this.f7134f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7130u;
        if (atomicIntegerFieldUpdater.get(this) < this.f7132d) {
            synchronized (this.f7135t) {
                if (atomicIntegerFieldUpdater.get(this) >= this.f7132d) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable e9 = e();
                if (e9 == null) {
                    return;
                }
                this.f7131c.c(this, new RunnableC0054c(8, this, e9, false));
            }
        }
    }

    public final Runnable e() {
        while (true) {
            Runnable runnable = (Runnable) this.f7134f.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f7135t) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7130u;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f7134f.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }
}
