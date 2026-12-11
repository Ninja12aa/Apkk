package c5;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class N extends M implements InterfaceC0771z {

    /* renamed from: U, reason: collision with root package name */
    public final Executor f6577U;

    public N(Executor executor) {
        Method method;
        this.f6577U = executor;
        Method method2 = h5.a.f9910a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = h5.a.f9910a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f6577U;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // c5.InterfaceC0771z
    public final void d(long j, C0754h c0754h) {
        Executor executor = this.f6577U;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(new r3.I(7, this, c0754h), j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e6) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e6);
                U u3 = (U) c0754h.f6613W.f(C0764s.f6636T);
                if (u3 != null) {
                    u3.c(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            c0754h.t(new C0751e(0, scheduledFuture));
        } else {
            RunnableC0768w.f6649b0.d(j, c0754h);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof N) && ((N) obj).f6577U == this.f6577U;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f6577U);
    }

    @Override // c5.r
    public final String toString() {
        return this.f6577U.toString();
    }

    @Override // c5.r
    public final void w(I4.k kVar, Runnable runnable) {
        try {
            this.f6577U.execute(runnable);
        } catch (RejectedExecutionException e6) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e6);
            U u3 = (U) kVar.f(C0764s.f6636T);
            if (u3 != null) {
                u3.c(cancellationException);
            }
            j5.e eVar = E.f6563a;
            j5.d.f10381U.w(kVar, runnable);
        }
    }
}
