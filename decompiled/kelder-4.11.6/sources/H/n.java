package H;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class n implements ListenableFuture {

    /* renamed from: U, reason: collision with root package name */
    public static final n f1756U = new n(0, null);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1757S;

    /* renamed from: T, reason: collision with root package name */
    public final Object f1758T;

    public /* synthetic */ n(int i5, Object obj) {
        this.f1757S = i5;
        this.f1758T = obj;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        executor.getClass();
        try {
            executor.execute(runnable);
        } catch (RuntimeException e6) {
            B5.a.d("ImmediateFuture", "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e6);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        switch (this.f1757S) {
            case 0:
                return this.f1758T;
            default:
                throw new ExecutionException((Throwable) this.f1758T);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        switch (this.f1757S) {
            case 0:
                return super.toString() + "[status=SUCCESS, result=[" + this.f1758T + "]]";
            default:
                return super.toString() + "[status=FAILURE, cause=[" + ((Throwable) this.f1758T) + "]]";
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return get();
    }
}
