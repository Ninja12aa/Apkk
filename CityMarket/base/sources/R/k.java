package R;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ListFuture.java */
/* JADX INFO: loaded from: classes.dex */
public class k<V> implements ListenableFuture<List<V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<? extends ListenableFuture<? extends V>> f6433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f6434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicInteger f6436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h0.b.d f6437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h0.b.a<List<V>> f6438f;

    /* JADX INFO: compiled from: ListFuture.java */
    public class a implements h0.b.c<List<V>> {
        public a() {
        }

        @Override // h0.b.c
        public final Object f(h0.b.a<List<V>> aVar) {
            k kVar = k.this;
            D0.f.g("The result can only set once!", kVar.f6438f == null);
            kVar.f6438f = aVar;
            return "ListFuture[" + this + "]";
        }
    }

    public k(List<? extends ListenableFuture<? extends V>> list, boolean z10, Executor executor) {
        list.getClass();
        this.f6433a = list;
        this.f6434b = new ArrayList(list.size());
        this.f6435c = z10;
        this.f6436d = new AtomicInteger(list.size());
        this.f6437e = p111h0.b.a(new a());
        c(new l(this), androidx.camera.core.impl.utils.executor.a.a());
        if (this.f6433a.isEmpty()) {
            this.f6438f.a(new ArrayList(this.f6434b));
            return;
        }
        for (int i10 = 0; i10 < this.f6433a.size(); i10++) {
            this.f6434b.add(null);
        }
        List<? extends ListenableFuture<? extends V>> list2 = this.f6433a;
        for (int i11 = 0; i11 < list2.size(); i11++) {
            ListenableFuture<? extends V> listenableFuture = list2.get(i11);
            listenableFuture.c(new m(this, i11, listenableFuture), executor);
        }
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void c(Runnable runnable, Executor executor) {
        this.f6437e.f28629b.c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        List<? extends ListenableFuture<? extends V>> list = this.f6433a;
        if (list != null) {
            Iterator<? extends ListenableFuture<? extends V>> it = list.iterator();
            while (it.hasNext()) {
                it.next().cancel(z10);
            }
        }
        return this.f6437e.cancel(z10);
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        List<? extends ListenableFuture<? extends V>> list = this.f6433a;
        if (list != null && !isDone()) {
            loop0: for (ListenableFuture<? extends V> listenableFuture : list) {
                while (!listenableFuture.isDone()) {
                    try {
                        listenableFuture.get();
                    } catch (Error e10) {
                        throw e10;
                    } catch (InterruptedException e11) {
                        throw e11;
                    } catch (Throwable unused) {
                        if (this.f6435c) {
                            return (List) this.f6437e.f28629b.get();
                        }
                    }
                }
            }
        }
        return (List) this.f6437e.f28629b.get();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) {
        return (List) this.f6437e.f28629b.get(j10, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f6437e.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f6437e.f28629b.isDone();
    }
}
