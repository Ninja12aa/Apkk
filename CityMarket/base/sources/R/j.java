package R;

import androidx.camera.core.h0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ImmediateFuture.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class j<V> implements ListenableFuture<V> {

    /* JADX INFO: compiled from: ImmediateFuture.java */
    public static class a<V> extends j<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f6430a;

        public a(Throwable th) {
            this.f6430a = th;
        }

        @Override // java.util.concurrent.Future
        public final V get() throws ExecutionException {
            throw new ExecutionException(this.f6430a);
        }

        public final String toString() {
            return super.toString() + "[status=FAILURE, cause=[" + this.f6430a + "]]";
        }
    }

    /* JADX INFO: compiled from: ImmediateFuture.java */
    public static final class b<V> extends a<V> implements ScheduledFuture<V> {
        public b(Throwable th) {
            super(th);
        }

        @Override // java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
            return -1;
        }

        @Override // java.util.concurrent.Delayed
        public final long getDelay(TimeUnit timeUnit) {
            return 0L;
        }
    }

    /* JADX INFO: compiled from: ImmediateFuture.java */
    public static final class c<V> extends j<V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f6431b = new c(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final V f6432a;

        public c(V v10) {
            this.f6432a = v10;
        }

        @Override // java.util.concurrent.Future
        public final V get() {
            return this.f6432a;
        }

        public final String toString() {
            return super.toString() + "[status=SUCCESS, result=[" + this.f6432a + "]]";
        }
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            h0.c("ImmediateFuture", "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e10);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final V get(long j10, TimeUnit timeUnit) {
        timeUnit.getClass();
        return get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }
}
