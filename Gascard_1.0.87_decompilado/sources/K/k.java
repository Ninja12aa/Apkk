package K;

import E1.x;
import d3.InterfaceFutureC0908a;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class k implements InterfaceFutureC0908a {

    /* renamed from: M, reason: collision with root package name */
    public static final k f1612M = new k(0, null);

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1613H;

    /* renamed from: L, reason: collision with root package name */
    public final Object f1614L;

    public /* synthetic */ k(int i6, Object obj) {
        this.f1613H = i6;
        this.f1614L = obj;
    }

    @Override // d3.InterfaceFutureC0908a
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        try {
            executor.execute(runnable);
        } catch (RuntimeException e5) {
            x.d("ImmediateFuture", "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e5);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        switch (this.f1613H) {
            case 0:
                return this.f1614L;
            default:
                throw new ExecutionException((Throwable) this.f1614L);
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
        switch (this.f1613H) {
            case 0:
                return super.toString() + "[status=SUCCESS, result=[" + this.f1614L + "]]";
            default:
                return super.toString() + "[status=FAILURE, cause=[" + ((Throwable) this.f1614L) + "]]";
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return get();
    }
}
