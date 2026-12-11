package h5;

import c5.AbstractC0769x;
import c5.C0754h;
import c5.InterfaceC0771z;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import r3.I;

/* loaded from: classes.dex */
public final class h extends c5.r implements InterfaceC0771z {

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f9928Z = AtomicIntegerFieldUpdater.newUpdater(h.class, "runningWorkers$volatile");

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0771z f9929U;

    /* renamed from: V, reason: collision with root package name */
    public final c5.r f9930V;

    /* renamed from: W, reason: collision with root package name */
    public final int f9931W;

    /* renamed from: X, reason: collision with root package name */
    public final l f9932X;

    /* renamed from: Y, reason: collision with root package name */
    public final Object f9933Y;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public h(c5.r rVar, int i5) {
        InterfaceC0771z interfaceC0771z = rVar instanceof InterfaceC0771z ? (InterfaceC0771z) rVar : null;
        this.f9929U = interfaceC0771z == null ? AbstractC0769x.f6651a : interfaceC0771z;
        this.f9930V = rVar;
        this.f9931W = i5;
        this.f9932X = new l();
        this.f9933Y = new Object();
    }

    @Override // c5.InterfaceC0771z
    public final void d(long j, C0754h c0754h) {
        this.f9929U.d(j, c0754h);
    }

    @Override // c5.r
    public final String toString() {
        return this.f9930V + ".limitedParallelism(" + this.f9931W + ')';
    }

    @Override // c5.r
    public final void w(I4.k kVar, Runnable runnable) {
        this.f9932X.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f9928Z;
        if (atomicIntegerFieldUpdater.get(this) < this.f9931W) {
            synchronized (this.f9933Y) {
                if (atomicIntegerFieldUpdater.get(this) >= this.f9931W) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable z2 = z();
                if (z2 == null) {
                    return;
                }
                try {
                    b.i(this.f9930V, this, new I(16, this, z2, false));
                } catch (Throwable th) {
                    f9928Z.decrementAndGet(this);
                    throw th;
                }
            }
        }
    }

    public final Runnable z() {
        while (true) {
            Runnable runnable = (Runnable) this.f9932X.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f9933Y) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f9928Z;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f9932X.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }
}
