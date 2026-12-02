package io.sentry.util;

import io.sentry.ISentryLifecycleToken;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class AutoClosableReentrantLock implements ISentryLifecycleToken {

    /* renamed from: L, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f10390L = AtomicReferenceFieldUpdater.newUpdater(AutoClosableReentrantLock.class, ReentrantLock.class, "H");

    /* renamed from: H, reason: collision with root package name */
    public volatile ReentrantLock f10391H;

    public final void a() {
        ReentrantLock reentrantLock = this.f10391H;
        if (reentrantLock == null) {
            reentrantLock = new ReentrantLock();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10390L;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, null, reentrantLock)) {
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    reentrantLock = this.f10391H;
                    a.s("lock must have been set by the winning thread", reentrantLock);
                    break;
                }
            }
        }
        reentrantLock.lock();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f10391H;
        a.s("close() called before acquire()", reentrantLock);
        reentrantLock.unlock();
    }
}
