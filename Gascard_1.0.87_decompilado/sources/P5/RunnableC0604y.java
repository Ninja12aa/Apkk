package P5;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P5.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0604y extends J implements Runnable {
    private static volatile Thread _thread;

    /* renamed from: c0, reason: collision with root package name */
    public static final RunnableC0604y f3827c0;

    /* renamed from: d0, reason: collision with root package name */
    public static final long f3828d0;
    private static volatile int debugStatus;

    /* JADX WARN: Type inference failed for: r0v0, types: [P5.y, P5.K, P5.r] */
    static {
        Long l4;
        ?? rVar = new r();
        f3827c0 = rVar;
        rVar.T(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l4 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l4 = 1000L;
        }
        f3828d0 = timeUnit.toNanos(l4.longValue());
    }

    @Override // P5.K
    public final Thread S() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setContextClassLoader(f3827c0.getClass().getClassLoader());
                    thread.setDaemon(true);
                    thread.start();
                }
            }
            return thread;
        }
        return thread2;
    }

    @Override // P5.J
    public final void W(Runnable runnable) {
        if (debugStatus != 4) {
            super.W(runnable);
            return;
        }
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void Y() {
        boolean z3;
        int i6 = debugStatus;
        if (i6 != 2 && i6 != 3) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3) {
            return;
        }
        debugStatus = 3;
        J.f3754Z.set(this, null);
        J.f3755a0.set(this, null);
        notifyAll();
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        boolean z4;
        boolean X6;
        k0.f3800a.set(this);
        try {
            synchronized (this) {
                int i6 = debugStatus;
                if (i6 != 2 && i6 != 3) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    if (!X6) {
                        return;
                    } else {
                        return;
                    }
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long U6 = U();
                    if (U6 == Long.MAX_VALUE) {
                        long nanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = f3828d0 + nanoTime;
                        }
                        long j6 = j - nanoTime;
                        if (j6 <= 0) {
                            _thread = null;
                            Y();
                            if (!X()) {
                                S();
                                return;
                            }
                            return;
                        }
                        if (U6 > j6) {
                            U6 = j6;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (U6 > 0) {
                        int i7 = debugStatus;
                        if (i7 != 2 && i7 != 3) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (z4) {
                            _thread = null;
                            Y();
                            if (!X()) {
                                S();
                                return;
                            }
                            return;
                        }
                        LockSupport.parkNanos(this, U6);
                    }
                }
            }
        } finally {
            _thread = null;
            Y();
            if (!X()) {
                S();
            }
        }
    }

    @Override // P5.J, P5.K
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // P5.r
    public final String toString() {
        return "DefaultExecutor";
    }
}
