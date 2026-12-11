package B1;

import java.util.concurrent.locks.AbstractQueuedSynchronizer;

/* loaded from: classes.dex */
public final class a extends AbstractQueuedSynchronizer {
    private static final long serialVersionUID = 4982264981922014374L;

    /* renamed from: S, reason: collision with root package name */
    public final int f324S = 1;

    public a() {
        setState(1);
    }

    public final int a() {
        return getState();
    }

    public final void b() {
        setState(this.f324S);
    }

    @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
    public final int tryAcquireShared(int i5) {
        return getState() == 0 ? 1 : -1;
    }

    @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
    public final boolean tryReleaseShared(int i5) {
        int state;
        int i6;
        do {
            state = getState();
            if (state == 0) {
                return false;
            }
            i6 = state - 1;
        } while (!compareAndSetState(state, i6));
        return i6 == 0;
    }
}
