package androidx.camera.core.impl.utils.executor;

import R.g;
import R.j;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractExecutorService implements ScheduledExecutorService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f13820a;

    /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
    public class a extends ThreadLocal<ScheduledExecutorService> {
        @Override // java.lang.ThreadLocal
        public final ScheduledExecutorService initialValue() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return androidx.camera.core.impl.utils.executor.a.d();
            }
            if (Looper.myLooper() != null) {
                return new c(new Handler(Looper.myLooper()));
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
    public class b implements Callable<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f13821a;

        public b(c cVar, Runnable runnable) {
            this.f13821a = runnable;
        }

        @Override // java.util.concurrent.Callable
        public final Void call() {
            this.f13821a.run();
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.impl.utils.executor.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
    public static class RunnableScheduledFutureC0182c<V> implements RunnableScheduledFuture<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicReference<h0.b.a<V>> f13822a = new AtomicReference<>(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f13823b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Callable<V> f13824c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final h0.b.d f13825d;

        /* JADX INFO: renamed from: androidx.camera.core.impl.utils.executor.c$c$a */
        /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
        public class a implements h0.b.c<V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Handler f13826a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Callable f13827b;

            /* JADX INFO: renamed from: androidx.camera.core.impl.utils.executor.c$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
            public class RunnableC0183a implements Runnable {
                public RunnableC0183a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    a aVar = a.this;
                    if (RunnableScheduledFutureC0182c.this.f13822a.getAndSet(null) != null) {
                        aVar.f13826a.removeCallbacks(RunnableScheduledFutureC0182c.this);
                    }
                }
            }

            public a(Handler handler, Callable callable) {
                this.f13826a = handler;
                this.f13827b = callable;
            }

            @Override // h0.b.c
            public final Object f(h0.b.a<V> aVar) {
                RunnableC0183a runnableC0183a = new RunnableC0183a();
                androidx.camera.core.impl.utils.executor.b bVarA = androidx.camera.core.impl.utils.executor.a.a();
                p111h0.e<Void> eVar = aVar.f28626c;
                if (eVar != null) {
                    eVar.c(runnableC0183a, bVarA);
                }
                RunnableScheduledFutureC0182c.this.f13822a.set(aVar);
                return "HandlerScheduledFuture-" + this.f13827b.toString();
            }
        }

        public RunnableScheduledFutureC0182c(Handler handler, long j10, Callable<V> callable) {
            this.f13823b = j10;
            this.f13824c = callable;
            this.f13825d = p111h0.b.a(new a(handler, callable));
        }

        @Override // java.util.concurrent.Future
        public final boolean cancel(boolean z10) {
            return this.f13825d.cancel(z10);
        }

        @Override // java.lang.Comparable
        public final int compareTo(Delayed delayed) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
        }

        @Override // java.util.concurrent.Future
        public final V get() {
            return (V) this.f13825d.f28629b.get();
        }

        @Override // java.util.concurrent.Future
        public final V get(long j10, TimeUnit timeUnit) {
            return (V) this.f13825d.f28629b.get(j10, timeUnit);
        }

        @Override // java.util.concurrent.Delayed
        public final long getDelay(TimeUnit timeUnit) {
            return timeUnit.convert(this.f13823b - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        @Override // java.util.concurrent.Future
        public final boolean isCancelled() {
            return this.f13825d.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public final boolean isDone() {
            return this.f13825d.f28629b.isDone();
        }

        @Override // java.util.concurrent.RunnableScheduledFuture
        public final boolean isPeriodic() {
            return false;
        }

        @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
        public final void run() {
            h0.b.a andSet = this.f13822a.getAndSet(null);
            if (andSet != null) {
                try {
                    andSet.a(this.f13824c.call());
                } catch (Exception e10) {
                    andSet.c(e10);
                }
            }
        }
    }

    static {
        new a();
    }

    public c(Handler handler) {
        this.f13820a = handler;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j10, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(c.class.getSimpleName().concat(" cannot be shut down. Use Looper.quitSafely()."));
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Handler handler = this.f13820a;
        if (handler.post(runnable)) {
            return;
        }
        throw new RejectedExecutionException(handler + " is shutting down");
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
        return schedule(new b(this, runnable), j10, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final <V> ScheduledFuture<V> schedule(Callable<V> callable, long j10, TimeUnit timeUnit) {
        long jConvert = TimeUnit.MILLISECONDS.convert(j10, timeUnit) + SystemClock.uptimeMillis();
        Handler handler = this.f13820a;
        RunnableScheduledFutureC0182c runnableScheduledFutureC0182c = new RunnableScheduledFutureC0182c(handler, jConvert, callable);
        if (handler.postAtTime(runnableScheduledFutureC0182c, jConvert)) {
            return runnableScheduledFutureC0182c;
        }
        RejectedExecutionException rejectedExecutionException = new RejectedExecutionException(handler + " is shutting down");
        g.a aVar = g.f6424a;
        return new j.b(rejectedExecutionException);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(c.class.getSimpleName().concat(" does not yet support fixed-rate scheduling."));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(c.class.getSimpleName().concat(" does not yet support fixed-delay scheduling."));
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        throw new UnsupportedOperationException(c.class.getSimpleName().concat(" cannot be shut down. Use Looper.quitSafely()."));
    }

    @Override // java.util.concurrent.ExecutorService
    public final List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException(c.class.getSimpleName().concat(" cannot be shut down. Use Looper.quitSafely()."));
    }
}
