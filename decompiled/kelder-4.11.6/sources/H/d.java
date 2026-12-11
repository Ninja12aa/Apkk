package H;

import X2.K3;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class d implements ListenableFuture {

    /* renamed from: S, reason: collision with root package name */
    public final ListenableFuture f1737S;

    /* renamed from: T, reason: collision with root package name */
    public androidx.concurrent.futures.k f1738T;

    public d(ListenableFuture listenableFuture) {
        listenableFuture.getClass();
        this.f1737S = listenableFuture;
    }

    public static d a(ListenableFuture listenableFuture) {
        return listenableFuture instanceof d ? (d) listenableFuture : new d(listenableFuture);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        this.f1737S.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z2) {
        return this.f1737S.cancel(z2);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.f1737S.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f1737S.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f1737S.isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return this.f1737S.get(j, timeUnit);
    }

    public d() {
        this.f1737S = K3.a(new J3.c(17, this));
    }
}
