package Lc;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FutureObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public final class m<T> extends CountDownLatch implements Fc.q<T>, Future<T>, Gc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T f4613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Throwable f4614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference<Gc.b> f4615c;

    public m() {
        super(1);
        this.f4615c = new AtomicReference<>();
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        DisposableHelper disposableHelper;
        while (true) {
            AtomicReference<Gc.b> atomicReference = this.f4615c;
            Gc.b bVar = atomicReference.get();
            if (bVar == this || bVar == (disposableHelper = DisposableHelper.DISPOSED)) {
                return false;
            }
            do {
                if (atomicReference.compareAndSet(bVar, disposableHelper)) {
                    if (bVar != null) {
                        bVar.dispose();
                    }
                    countDown();
                    return true;
                }
            } while (atomicReference.get() == bVar);
        }
    }

    @Override // Gc.b
    public final void dispose() {
    }

    @Override // java.util.concurrent.Future
    public final T get() throws ExecutionException, InterruptedException {
        if (getCount() != 0) {
            await();
        }
        if (isCancelled()) {
            throw new CancellationException();
        }
        Throwable th = this.f4614b;
        if (th == null) {
            return this.f4613a;
        }
        throw new ExecutionException(th);
    }

    @Override // java.util.concurrent.Future
    public final T get(long j10, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        if (getCount() != 0 && !await(j10, timeUnit)) {
            throw new TimeoutException();
        }
        if (isCancelled()) {
            throw new CancellationException();
        }
        Throwable th = this.f4614b;
        if (th == null) {
            return this.f4613a;
        }
        throw new ExecutionException(th);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return DisposableHelper.isDisposed(this.f4615c.get());
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return getCount() == 0;
    }

    @Override // Fc.q
    public final void onComplete() {
        if (this.f4613a == null) {
            onError(new NoSuchElementException("The source is empty"));
            return;
        }
        while (true) {
            AtomicReference<Gc.b> atomicReference = this.f4615c;
            Gc.b bVar = atomicReference.get();
            if (bVar == this || bVar == DisposableHelper.DISPOSED) {
                return;
            }
            do {
                if (atomicReference.compareAndSet(bVar, this)) {
                    countDown();
                    return;
                }
            } while (atomicReference.get() == bVar);
        }
    }

    @Override // Fc.q
    public final void onError(Throwable th) {
        if (this.f4614b != null) {
            Vc.a.b(th);
            return;
        }
        this.f4614b = th;
        while (true) {
            AtomicReference<Gc.b> atomicReference = this.f4615c;
            Gc.b bVar = atomicReference.get();
            if (bVar == this || bVar == DisposableHelper.DISPOSED) {
                break;
            }
            do {
                if (atomicReference.compareAndSet(bVar, this)) {
                    countDown();
                    return;
                }
            } while (atomicReference.get() == bVar);
        }
        Vc.a.b(th);
    }

    @Override // Fc.q
    public final void onNext(T t10) {
        if (this.f4613a == null) {
            this.f4613a = t10;
        } else {
            this.f4615c.get().dispose();
            onError(new IndexOutOfBoundsException("More than one element received"));
        }
    }

    @Override // Fc.q
    public final void onSubscribe(Gc.b bVar) {
        DisposableHelper.setOnce(this.f4615c, bVar);
    }
}
