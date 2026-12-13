package Q7;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public final class F extends W implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: w, reason: collision with root package name */
    public static final F f5521w;

    /* renamed from: x, reason: collision with root package name */
    public static final long f5522x;

    static {
        Long l;
        F f9 = new F();
        f5521w = f9;
        f9.g(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        f5522x = timeUnit.toNanos(l.longValue());
    }

    @Override // Q7.W, Q7.J
    public final O b(long j9, E0 e02, z7.k kVar) {
        long j10 = j9 > 0 ? j9 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j9 : 0L;
        if (j10 >= 4611686018427387903L) {
            return w0.f5617a;
        }
        long nanoTime = System.nanoTime();
        T t5 = new T(j10 + nanoTime, e02);
        n(nanoTime, t5);
        return t5;
    }

    @Override // Q7.X
    public final Thread f() {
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
                thread.setContextClassLoader(F.class.getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // Q7.X
    public final void j(long j9, U u6) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // Q7.W
    public final void k(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.k(runnable);
    }

    public final synchronized void o() {
        int i9 = debugStatus;
        if (i9 == 2 || i9 == 3) {
            debugStatus = 3;
            W.f5541t.set(this, null);
            W.f5542u.set(this, null);
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean m;
        C0.f5505a.set(this);
        try {
            synchronized (this) {
                int i9 = debugStatus;
                if (i9 == 2 || i9 == 3) {
                    if (m) {
                        return;
                    } else {
                        return;
                    }
                }
                debugStatus = 1;
                notifyAll();
                long j9 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long h9 = h();
                    if (h9 == Long.MAX_VALUE) {
                        long nanoTime = System.nanoTime();
                        if (j9 == Long.MAX_VALUE) {
                            j9 = f5522x + nanoTime;
                        }
                        long j10 = j9 - nanoTime;
                        if (j10 <= 0) {
                            _thread = null;
                            o();
                            if (m()) {
                                return;
                            }
                            f();
                            return;
                        }
                        if (h9 > j10) {
                            h9 = j10;
                        }
                    } else {
                        j9 = Long.MAX_VALUE;
                    }
                    if (h9 > 0) {
                        int i10 = debugStatus;
                        if (i10 == 2 || i10 == 3) {
                            _thread = null;
                            o();
                            if (m()) {
                                return;
                            }
                            f();
                            return;
                        }
                        LockSupport.parkNanos(this, h9);
                    }
                }
            }
        } finally {
            _thread = null;
            o();
            if (!m()) {
                f();
            }
        }
    }

    @Override // Q7.W, Q7.X
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
