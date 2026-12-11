package io.sentry.util;

import androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0;
import io.sentry.ISentryLifecycleToken;
import io.sentry.protocol.SentryStackFrame;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes4.dex */
public final class AutoClosableReentrantLock implements ISentryLifecycleToken {
    private static final AtomicReferenceFieldUpdater<AutoClosableReentrantLock, ReentrantLock> LOCK_UPDATER = AtomicReferenceFieldUpdater.newUpdater(AutoClosableReentrantLock.class, ReentrantLock.class, SentryStackFrame.JsonKeys.LOCK);
    private volatile ReentrantLock lock;

    public ISentryLifecycleToken acquire() {
        getOrCreateLock().lock();
        return this;
    }

    @Override // io.sentry.ISentryLifecycleToken, java.lang.AutoCloseable
    public void close() {
        ((ReentrantLock) Objects.requireNonNull(this.lock, "close() called before acquire()")).unlock();
    }

    private ReentrantLock getOrCreateLock() {
        ReentrantLock reentrantLock = this.lock;
        if (reentrantLock != null) {
            return reentrantLock;
        }
        ReentrantLock reentrantLock2 = new ReentrantLock();
        return AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(LOCK_UPDATER, this, null, reentrantLock2) ? reentrantLock2 : (ReentrantLock) Objects.requireNonNull(this.lock, "lock must have been set by the winning thread");
    }

    boolean isLocked() {
        ReentrantLock reentrantLock = this.lock;
        return reentrantLock != null && reentrantLock.isLocked();
    }

    boolean isLockAllocated() {
        return this.lock != null;
    }
}
