package r3;

import X2.E4;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* loaded from: classes.dex */
public final class N implements ListenableFuture {

    /* renamed from: T, reason: collision with root package name */
    public static final N f11627T = new N(null);

    /* renamed from: U, reason: collision with root package name */
    public static final Q f11628U = new Q(N.class);

    /* renamed from: S, reason: collision with root package name */
    public final Object f11629S;

    public N(Object obj) {
        this.f11629S = obj;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        E4.f(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e6) {
            f11628U.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e6);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f11629S;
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
        return super.toString() + "[status=SUCCESS, result=[" + this.f11629S + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.f11629S;
    }
}
