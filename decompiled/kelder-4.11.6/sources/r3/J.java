package r3;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes.dex */
public final class J extends AbstractC1707k implements Runnable {

    /* renamed from: Z, reason: collision with root package name */
    public ListenableFuture f11625Z;

    @Override // r3.r
    public final void c() {
        this.f11625Z = null;
    }

    @Override // r3.r
    public final String k() {
        ListenableFuture listenableFuture = this.f11625Z;
        if (listenableFuture == null) {
            return null;
        }
        return "delegate=[" + listenableFuture + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.f11625Z;
        if (listenableFuture != null) {
            o(listenableFuture);
        }
    }
}
