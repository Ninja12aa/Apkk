package c5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class T extends Y {

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6582X = AtomicIntegerFieldUpdater.newUpdater(T.class, "_invoked$volatile");

    /* renamed from: W, reason: collision with root package name */
    public final X f6583W;
    private volatile /* synthetic */ int _invoked$volatile;

    public T(X x6) {
        this.f6583W = x6;
    }

    @Override // c5.Y
    public final boolean j() {
        return true;
    }

    @Override // c5.Y
    public final void k(Throwable th) {
        if (f6582X.compareAndSet(this, 0, 1)) {
            this.f6583W.invoke(th);
        }
    }
}
