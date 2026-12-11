package r3;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class H extends G {

    /* renamed from: a0, reason: collision with root package name */
    public final ListenableFuture f11621a0;

    public H(ListenableFuture listenableFuture) {
        this.f11621a0 = listenableFuture;
    }

    @Override // r3.r, com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        this.f11621a0.addListener(runnable, executor);
    }

    @Override // r3.r, java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        return this.f11621a0.cancel(z2);
    }

    @Override // r3.r, java.util.concurrent.Future
    public final Object get() {
        return this.f11621a0.get();
    }

    @Override // r3.r, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f11621a0.isCancelled();
    }

    @Override // r3.r, java.util.concurrent.Future
    public final boolean isDone() {
        return this.f11621a0.isDone();
    }

    @Override // r3.r
    public final String toString() {
        return this.f11621a0.toString();
    }

    @Override // r3.r, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f11621a0.get(j, timeUnit);
    }
}
