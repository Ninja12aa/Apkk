package r3;

import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: r3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1704h implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final r f11672S;

    /* renamed from: T, reason: collision with root package name */
    public final ListenableFuture f11673T;

    public RunnableC1704h(r rVar, ListenableFuture listenableFuture) {
        this.f11672S = rVar;
        this.f11673T = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f11672S.f11687S != this) {
            return;
        }
        if (r.f11685X.b(this.f11672S, this, r.h(this.f11673T))) {
            r.e(this.f11672S, false);
        }
    }
}
