package Q7;

import I.RunnableC0054c;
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
public final class Z extends Y implements J {

    /* renamed from: c, reason: collision with root package name */
    public final Executor f5548c;

    public Z(Executor executor) {
        Method method;
        this.f5548c = executor;
        Method method2 = V7.c.f7119a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = V7.c.f7119a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // Q7.J
    public final void a(long j9, C0234m c0234m) {
        Executor executor = this.f5548c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(new RunnableC0054c(3, this, c0234m), j9, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e9) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e9);
                InterfaceC0226g0 interfaceC0226g0 = (InterfaceC0226g0) c0234m.f5583e.get(B.f5504b);
                if (interfaceC0226g0 != null) {
                    interfaceC0226g0.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            c0234m.t(new C0231j(scheduledFuture, 0));
        } else {
            F.f5521w.a(j9, c0234m);
        }
    }

    @Override // Q7.J
    public final O b(long j9, E0 e02, z7.k kVar) {
        Executor executor = this.f5548c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(e02, j9, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e9) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e9);
                InterfaceC0226g0 interfaceC0226g0 = (InterfaceC0226g0) kVar.get(B.f5504b);
                if (interfaceC0226g0 != null) {
                    interfaceC0226g0.cancel(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new N(scheduledFuture) : F.f5521w.b(j9, e02, kVar);
    }

    @Override // Q7.A
    public final void c(z7.k kVar, Runnable runnable) {
        try {
            this.f5548c.execute(runnable);
        } catch (RejectedExecutionException e9) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e9);
            InterfaceC0226g0 interfaceC0226g0 = (InterfaceC0226g0) kVar.get(B.f5504b);
            if (interfaceC0226g0 != null) {
                interfaceC0226g0.cancel(cancellationException);
            }
            M.f5530b.c(kVar, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f5548c;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Z) && ((Z) obj).f5548c == this.f5548c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f5548c);
    }

    @Override // Q7.A
    public final String toString() {
        return this.f5548c.toString();
    }
}
