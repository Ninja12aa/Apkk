package r3;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class U extends Y2.S implements ScheduledFuture, ListenableFuture, Future {

    /* renamed from: T, reason: collision with root package name */
    public final r f11638T;

    /* renamed from: U, reason: collision with root package name */
    public final ScheduledFuture f11639U;

    public U(r rVar, ScheduledFuture scheduledFuture) {
        this.f11638T = rVar;
        this.f11639U = scheduledFuture;
    }

    public final boolean a(boolean z2) {
        return this.f11638T.cancel(z2);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        this.f11638T.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        boolean a3 = a(z2);
        if (a3) {
            this.f11639U.cancel(z2);
        }
        return a3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f11639U.compareTo(delayed);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f11638T.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f11639U.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f11638T.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f11638T.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f11638T.get(j, timeUnit);
    }
}
