package c5;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* renamed from: c5.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0768w extends K implements Runnable {
    private static volatile Thread _thread;

    /* renamed from: b0, reason: collision with root package name */
    public static final RunnableC0768w f6649b0;

    /* renamed from: c0, reason: collision with root package name */
    public static final long f6650c0;
    private static volatile int debugStatus;

    static {
        Long l6;
        RunnableC0768w runnableC0768w = new RunnableC0768w();
        f6649b0 = runnableC0768w;
        runnableC0768w.B(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l6 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l6 = 1000L;
        }
        f6650c0 = timeUnit.toNanos(l6.longValue());
    }

    @Override // c5.L
    public final Thread A() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(f6649b0.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // c5.L
    public final void E(long j, I i5) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // c5.K
    public final void F(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.F(runnable);
    }

    public final synchronized void K() {
        int i5 = debugStatus;
        if (i5 == 2 || i5 == 3) {
            debugStatus = 3;
            K.f6570Y.set(this, null);
            K.f6571Z.set(this, null);
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean I5;
        k0.f6617a.set(this);
        try {
            synchronized (this) {
                int i5 = debugStatus;
                if (i5 == 2 || i5 == 3) {
                    if (I5) {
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
                    long C4 = C();
                    if (C4 == Long.MAX_VALUE) {
                        long nanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = f6650c0 + nanoTime;
                        }
                        long j6 = j - nanoTime;
                        if (j6 <= 0) {
                            _thread = null;
                            K();
                            if (I()) {
                                return;
                            }
                            A();
                            return;
                        }
                        if (C4 > j6) {
                            C4 = j6;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (C4 > 0) {
                        int i6 = debugStatus;
                        if (i6 == 2 || i6 == 3) {
                            _thread = null;
                            K();
                            if (I()) {
                                return;
                            }
                            A();
                            return;
                        }
                        LockSupport.parkNanos(this, C4);
                    }
                }
            }
        } finally {
            _thread = null;
            K();
            if (!I()) {
                A();
            }
        }
    }

    @Override // c5.K, c5.L
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // c5.r
    public final String toString() {
        return "DefaultExecutor";
    }
}
