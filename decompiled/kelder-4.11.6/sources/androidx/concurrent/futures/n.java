package androidx.concurrent.futures;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class n implements ListenableFuture {

    /* renamed from: S, reason: collision with root package name */
    public final WeakReference f5596S;

    /* renamed from: T, reason: collision with root package name */
    public final m f5597T = new m(this);

    public n(k kVar) {
        this.f5596S = new WeakReference(kVar);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        this.f5597T.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        k kVar = (k) this.f5596S.get();
        boolean cancel = this.f5597T.cancel(z2);
        if (cancel && kVar != null) {
            kVar.f5591a = null;
            kVar.f5592b = null;
            kVar.f5593c.set(null);
        }
        return cancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f5597T.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f5597T.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f5597T.isDone();
    }

    public final String toString() {
        return this.f5597T.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f5597T.get(j, timeUnit);
    }
}
