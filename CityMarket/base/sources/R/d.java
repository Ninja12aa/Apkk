package R;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: FutureChain.java */
/* JADX INFO: loaded from: classes.dex */
public class d<V> implements ListenableFuture<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListenableFuture<V> f6419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h0.b.a<V> f6420b;

    /* JADX INFO: compiled from: FutureChain.java */
    public class a implements h0.b.c<V> {
        public a() {
        }

        @Override // h0.b.c
        public final Object f(h0.b.a<V> aVar) {
            d dVar = d.this;
            D0.f.g("The result can only set once!", dVar.f6420b == null);
            dVar.f6420b = aVar;
            return "FutureChain[" + dVar + "]";
        }
    }

    public d() {
        this.f6419a = p111h0.b.a(new a());
    }

    public d(ListenableFuture<V> listenableFuture) {
        listenableFuture.getClass();
        this.f6419a = listenableFuture;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void c(Runnable runnable, Executor executor) {
        this.f6419a.c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return this.f6419a.cancel(z10);
    }

    @Override // java.util.concurrent.Future
    public V get() {
        return this.f6419a.get();
    }

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) {
        return this.f6419a.get(j10, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f6419a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f6419a.isDone();
    }
}
