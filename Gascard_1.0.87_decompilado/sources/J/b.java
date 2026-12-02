package J;

import O2.AbstractC0161a6;
import a0.m;
import android.os.Handler;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements RunnableScheduledFuture {

    /* renamed from: H, reason: collision with root package name */
    public final AtomicReference f1508H = new AtomicReference(null);

    /* renamed from: L, reason: collision with root package name */
    public final long f1509L;

    /* renamed from: M, reason: collision with root package name */
    public final Callable f1510M;

    /* renamed from: Q, reason: collision with root package name */
    public final m f1511Q;

    public b(Handler handler, long j, Callable callable) {
        this.f1509L = j;
        this.f1510M = callable;
        this.f1511Q = AbstractC0161a6.a(new C1567k(this, handler, callable));
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        return this.f1511Q.cancel(z3);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f1511Q.f5390L.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return timeUnit.convert(this.f1509L - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f1511Q.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f1511Q.f5390L.isDone();
    }

    @Override // java.util.concurrent.RunnableScheduledFuture
    public final boolean isPeriodic() {
        return false;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        a0.i iVar = (a0.i) this.f1508H.getAndSet(null);
        if (iVar != null) {
            try {
                iVar.a(this.f1510M.call());
            } catch (Exception e5) {
                iVar.b(e5);
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f1511Q.f5390L.get(j, timeUnit);
    }
}
