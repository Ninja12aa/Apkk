package G;

import B.B0;
import X2.K3;
import android.os.Handler;
import androidx.concurrent.futures.n;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class d implements RunnableScheduledFuture {

    /* renamed from: S, reason: collision with root package name */
    public final AtomicReference f1669S = new AtomicReference(null);

    /* renamed from: T, reason: collision with root package name */
    public final long f1670T;

    /* renamed from: U, reason: collision with root package name */
    public final Callable f1671U;

    /* renamed from: V, reason: collision with root package name */
    public final n f1672V;

    public d(Handler handler, long j, Callable callable) {
        this.f1670T = j;
        this.f1671U = callable;
        this.f1672V = K3.a(new B0(this, handler, callable));
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        return this.f1672V.cancel(z2);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f1672V.f5597T.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return timeUnit.convert(this.f1670T - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f1672V.f5597T.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f1672V.f5597T.isDone();
    }

    @Override // java.util.concurrent.RunnableScheduledFuture
    public final boolean isPeriodic() {
        return false;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        androidx.concurrent.futures.k kVar = (androidx.concurrent.futures.k) this.f1669S.getAndSet(null);
        if (kVar != null) {
            try {
                kVar.b(this.f1671U.call());
            } catch (Exception e6) {
                kVar.d(e6);
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f1672V.f5597T.get(j, timeUnit);
    }
}
