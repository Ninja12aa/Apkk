package c5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class l0 extends Y {

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6619Y = AtomicIntegerFieldUpdater.newUpdater(l0.class, "_state$volatile");

    /* renamed from: W, reason: collision with root package name */
    public final Thread f6620W = Thread.currentThread();

    /* renamed from: X, reason: collision with root package name */
    public F f6621X;
    private volatile /* synthetic */ int _state$volatile;

    public static void m(int i5) {
        throw new IllegalStateException(("Illegal state " + i5).toString());
    }

    @Override // c5.Y
    public final boolean j() {
        return true;
    }

    @Override // c5.Y
    public final void k(Throwable th) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i5;
        do {
            atomicIntegerFieldUpdater = f6619Y;
            i5 = atomicIntegerFieldUpdater.get(this);
            if (i5 != 0) {
                if (i5 == 1 || i5 == 2 || i5 == 3) {
                    return;
                }
                m(i5);
                throw null;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i5, 2));
        this.f6620W.interrupt();
        atomicIntegerFieldUpdater.set(this, 3);
    }

    public final void l() {
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6619Y;
            int i5 = atomicIntegerFieldUpdater.get(this);
            if (i5 != 0) {
                if (i5 != 2) {
                    if (i5 == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        m(i5);
                        throw null;
                    }
                }
            } else if (atomicIntegerFieldUpdater.compareAndSet(this, i5, 1)) {
                F f6 = this.f6621X;
                if (f6 != null) {
                    f6.dispose();
                    return;
                }
                return;
            }
        }
    }
}
