package N1;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: WorkerWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class E implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f4892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G f4893b;

    public E(G g10, ListenableFuture listenableFuture) {
        this.f4893b = g10;
        this.f4892a = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f4893b.f4913q.f16131a instanceof androidx.work.impl.utils.futures.a.c) {
            return;
        }
        try {
            this.f4892a.get();
            androidx.work.l.e().a(G.f4896s, "Starting work for " + this.f4893b.f4901e.f8451c);
            G g10 = this.f4893b;
            g10.f4913q.m(g10.f4902f.startWork());
        } catch (Throwable th) {
            this.f4893b.f4913q.l(th);
        }
    }
}
