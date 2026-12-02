package x5;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class w extends d0 implements Runnable {

    @Nullable
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: k, reason: collision with root package name */
    public static final w f15515k;

    /* renamed from: l, reason: collision with root package name */
    private static final long f15516l;

    static {
        Long l6;
        w wVar = new w();
        f15515k = wVar;
        c0.A0(wVar, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l6 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l6 = 1000L;
        }
        f15516l = timeUnit.toNanos(l6.longValue());
    }

    private w() {
    }

    private final synchronized void Q0() {
        if (!T0()) {
            return;
        }
        debugStatus = 3;
        O0();
        notifyAll();
    }

    private final synchronized Thread R0() {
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

    private final boolean S0() {
        if (debugStatus == 4) {
            return true;
        }
        return false;
    }

    private final boolean T0() {
        int i6 = debugStatus;
        if (i6 != 2 && i6 != 3) {
            return false;
        }
        return true;
    }

    private final synchronized boolean U0() {
        if (T0()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    private final void V0() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // x5.e0
    protected Thread E0() {
        Thread thread = _thread;
        if (thread == null) {
            return R0();
        }
        return thread;
    }

    @Override // x5.d0
    public void I0(Runnable runnable) {
        if (S0()) {
            V0();
        }
        super.I0(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean L0;
        q0.f15507a.c(this);
        c.a();
        try {
            if (!U0()) {
                if (!L0) {
                    return;
                } else {
                    return;
                }
            }
            long j6 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long M0 = M0();
                if (M0 == Long.MAX_VALUE) {
                    c.a();
                    long nanoTime = System.nanoTime();
                    if (j6 == Long.MAX_VALUE) {
                        j6 = f15516l + nanoTime;
                    }
                    long j7 = j6 - nanoTime;
                    if (j7 <= 0) {
                        _thread = null;
                        Q0();
                        c.a();
                        if (!L0()) {
                            E0();
                            return;
                        }
                        return;
                    }
                    M0 = v5.d.d(M0, j7);
                } else {
                    j6 = Long.MAX_VALUE;
                }
                if (M0 > 0) {
                    if (T0()) {
                        _thread = null;
                        Q0();
                        c.a();
                        if (!L0()) {
                            E0();
                            return;
                        }
                        return;
                    }
                    c.a();
                    LockSupport.parkNanos(this, M0);
                }
            }
        } finally {
            _thread = null;
            Q0();
            c.a();
            if (!L0()) {
                E0();
            }
        }
    }

    @Override // x5.d0, x5.c0
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
