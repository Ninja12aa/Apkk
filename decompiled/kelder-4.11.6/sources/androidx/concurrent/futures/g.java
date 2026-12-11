package androidx.concurrent.futures;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes.dex */
public final class g implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final j f5586S;

    /* renamed from: T, reason: collision with root package name */
    public final ListenableFuture f5587T;

    public g(j jVar, ListenableFuture listenableFuture) {
        this.f5586S = jVar;
        this.f5587T = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f5586S.value != this) {
            return;
        }
        if (j.ATOMIC_HELPER.b(this.f5586S, this, j.getFutureValue(this.f5587T))) {
            j.complete(this.f5586S);
        }
    }
}
