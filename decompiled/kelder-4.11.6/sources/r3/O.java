package r3;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* loaded from: classes.dex */
public final class O extends AbstractOwnableSynchronizer implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final P f11630S;

    public O(P p6) {
        this.f11630S = p6;
    }

    public static void a(O o6, Thread thread) {
        o6.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.f11630S.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
