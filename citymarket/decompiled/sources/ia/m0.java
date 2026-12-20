package ia;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes3.dex */
public final class m0 extends y0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: h, reason: collision with root package name */
    public static final m0 f29412h;

    /* renamed from: i, reason: collision with root package name */
    private static final long f29413i;

    static {
        Long l10;
        m0 m0Var = new m0();
        f29412h = m0Var;
        x0.b0(m0Var, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l10 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l10 = 1000L;
        }
        f29413i = timeUnit.toNanos(l10.longValue());
    }

    private m0() {
    }

    private final synchronized void Q0() {
        if (X0()) {
            debugStatus = 3;
            L0();
            notifyAll();
        }
    }

    private final synchronized Thread U0() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean W0() {
        return debugStatus == 4;
    }

    private final boolean X0() {
        int i10 = debugStatus;
        return i10 == 2 || i10 == 3;
    }

    private final synchronized boolean Y0() {
        if (X0()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    private final void Z0() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // ia.y0
    public void E0(Runnable runnable) {
        if (W0()) {
            Z0();
        }
        super.E0(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean I0;
        b2.f29373a.d(this);
        c.a();
        try {
            if (!Y0()) {
                if (I0) {
                    return;
                } else {
                    return;
                }
            }
            long j10 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long r02 = r0();
                if (r02 == Long.MAX_VALUE) {
                    c.a();
                    long nanoTime = System.nanoTime();
                    if (j10 == Long.MAX_VALUE) {
                        j10 = f29413i + nanoTime;
                    }
                    long j11 = j10 - nanoTime;
                    if (j11 <= 0) {
                        _thread = null;
                        Q0();
                        c.a();
                        if (I0()) {
                            return;
                        }
                        y0();
                        return;
                    }
                    r02 = ea.g.d(r02, j11);
                } else {
                    j10 = Long.MAX_VALUE;
                }
                if (r02 > 0) {
                    if (X0()) {
                        _thread = null;
                        Q0();
                        c.a();
                        if (I0()) {
                            return;
                        }
                        y0();
                        return;
                    }
                    c.a();
                    LockSupport.parkNanos(this, r02);
                }
            }
        } finally {
            _thread = null;
            Q0();
            c.a();
            if (!I0()) {
                y0();
            }
        }
    }

    @Override // ia.y0, ia.x0
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // ia.z0
    protected Thread y0() {
        Thread thread = _thread;
        return thread == null ? U0() : thread;
    }
}
