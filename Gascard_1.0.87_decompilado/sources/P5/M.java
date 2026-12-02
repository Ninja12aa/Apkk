package P5;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class M extends L implements A {

    /* renamed from: M, reason: collision with root package name */
    public final Executor f3761M;

    public M(Executor executor) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
        Method method;
        this.f3761M = executor;
        Method method2 = U5.a.f4490a;
        try {
            if (executor instanceof ScheduledThreadPoolExecutor) {
                scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) executor;
            } else {
                scheduledThreadPoolExecutor = null;
            }
            if (scheduledThreadPoolExecutor != null && (method = U5.a.f4490a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // P5.r
    public final void N(v5.j jVar, Runnable runnable) {
        try {
            this.f3761M.execute(runnable);
        } catch (RejectedExecutionException e5) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e5);
            S s6 = (S) jVar.c(C0598s.f3816L);
            if (s6 != null) {
                s6.b(cancellationException);
            }
            W5.f fVar = E.f3751a;
            W5.e.f5007M.N(jVar, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ExecutorService executorService;
        Executor executor = this.f3761M;
        if (executor instanceof ExecutorService) {
            executorService = (ExecutorService) executor;
        } else {
            executorService = null;
        }
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof M) && ((M) obj).f3761M == this.f3761M) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f3761M);
    }

    @Override // P5.r
    public final String toString() {
        return this.f3761M.toString();
    }
}
