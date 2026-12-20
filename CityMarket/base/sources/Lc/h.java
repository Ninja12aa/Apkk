package Lc;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: BlockingObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h<T> extends AtomicReference<Gc.b> implements Fc.q<T>, Gc.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f4599b = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Queue<Object> f4600a;

    public h(Queue<Object> queue) {
        this.f4600a = queue;
    }

    @Override // Gc.b
    public final void dispose() {
        if (DisposableHelper.dispose(this)) {
            this.f4600a.offer(f4599b);
        }
    }

    @Override // Fc.q
    public final void onComplete() {
        this.f4600a.offer(NotificationLite.complete());
    }

    @Override // Fc.q
    public final void onError(Throwable th) {
        this.f4600a.offer(NotificationLite.error(th));
    }

    @Override // Fc.q
    public final void onNext(T t10) {
        this.f4600a.offer(NotificationLite.next(t10));
    }

    @Override // Fc.q
    public final void onSubscribe(Gc.b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }
}
