package U5;

import P5.A;
import P5.AbstractC0605z;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends P5.r implements A {

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4508Z = AtomicIntegerFieldUpdater.newUpdater(h.class, "runningWorkers$volatile");

    /* renamed from: M, reason: collision with root package name */
    public final P5.r f4509M;

    /* renamed from: Q, reason: collision with root package name */
    public final int f4510Q;

    /* renamed from: X, reason: collision with root package name */
    public final l f4511X;

    /* renamed from: Y, reason: collision with root package name */
    public final Object f4512Y;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public h(P5.r rVar, int i6) {
        A a6;
        if (rVar instanceof A) {
            a6 = (A) rVar;
        } else {
            a6 = null;
        }
        if (a6 == null) {
            int i7 = AbstractC0605z.f3829a;
        }
        this.f4509M = rVar;
        this.f4510Q = i6;
        this.f4511X = new l();
        this.f4512Y = new Object();
    }

    @Override // P5.r
    public final void N(v5.j jVar, Runnable runnable) {
        this.f4511X.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4508Z;
        if (atomicIntegerFieldUpdater.get(this) < this.f4510Q) {
            synchronized (this.f4512Y) {
                if (atomicIntegerFieldUpdater.get(this) >= this.f4510Q) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable R3 = R();
                if (R3 != null) {
                    try {
                        b.i(this.f4509M, this, new K.h(this, R3, 2, false));
                    } catch (Throwable th) {
                        f4508Z.decrementAndGet(this);
                        throw th;
                    }
                }
            }
        }
    }

    public final Runnable R() {
        while (true) {
            Runnable runnable = (Runnable) this.f4511X.d();
            if (runnable == null) {
                synchronized (this.f4512Y) {
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4508Z;
                    atomicIntegerFieldUpdater.decrementAndGet(this);
                    if (this.f4511X.c() == 0) {
                        return null;
                    }
                    atomicIntegerFieldUpdater.incrementAndGet(this);
                }
            } else {
                return runnable;
            }
        }
    }

    @Override // P5.r
    public final String toString() {
        return this.f4509M + ".limitedParallelism(" + this.f4510Q + ')';
    }
}
