package io.sentry.transport;

import java.util.concurrent.locks.AbstractQueuedSynchronizer;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n extends AbstractQueuedSynchronizer {

    /* renamed from: H, reason: collision with root package name */
    public static final /* synthetic */ int f10376H = 0;

    public n() {
        setState(0);
    }

    public static int a(n nVar) {
        return nVar.getState();
    }

    public static void b(n nVar) {
        int state;
        do {
            state = nVar.getState();
        } while (!nVar.compareAndSetState(state, state + 1));
    }

    @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
    public final int tryAcquireShared(int i6) {
        if (getState() == 0) {
            return 1;
        }
        return -1;
    }

    @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
    public final boolean tryReleaseShared(int i6) {
        int state;
        int i7;
        do {
            state = getState();
            if (state == 0) {
                return false;
            }
            i7 = state - 1;
        } while (!compareAndSetState(state, i7));
        if (i7 != 0) {
            return false;
        }
        return true;
    }
}
