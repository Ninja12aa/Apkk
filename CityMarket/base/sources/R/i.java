package R;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: Futures.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f6429a;

    public i(ListenableFuture listenableFuture) {
        this.f6429a = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6429a.cancel(true);
    }
}
