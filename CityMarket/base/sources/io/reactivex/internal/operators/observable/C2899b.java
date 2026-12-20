package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BlockingObservableIterable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2899b<T> implements Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<? extends T> f29874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29875b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.b$a */
    /* JADX INFO: compiled from: BlockingObservableIterable.java */
    public static final class a<T> extends AtomicReference<Gc.b> implements Fc.q<T>, Iterator<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Qc.c<T> f29876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ReentrantLock f29877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Condition f29878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f29879d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Throwable f29880e;

        public a(int i10) {
            this.f29876a = new Qc.c<>(i10);
            ReentrantLock reentrantLock = new ReentrantLock();
            this.f29877b = reentrantLock;
            this.f29878c = reentrantLock.newCondition();
        }

        public final void a() {
            ReentrantLock reentrantLock = this.f29877b;
            reentrantLock.lock();
            try {
                this.f29878c.signalAll();
            } finally {
                reentrantLock.unlock();
            }
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            while (true) {
                boolean z10 = this.f29879d;
                boolean zIsEmpty = this.f29876a.isEmpty();
                if (z10) {
                    Throwable th = this.f29880e;
                    if (th != null) {
                        throw Tc.f.c(th);
                    }
                    if (zIsEmpty) {
                        return false;
                    }
                }
                if (!zIsEmpty) {
                    return true;
                }
                try {
                    this.f29877b.lock();
                    while (!this.f29879d && this.f29876a.isEmpty()) {
                        try {
                            this.f29878c.await();
                        } catch (Throwable th2) {
                            this.f29877b.unlock();
                            throw th2;
                        }
                    }
                    this.f29877b.unlock();
                } catch (InterruptedException e10) {
                    DisposableHelper.dispose(this);
                    a();
                    throw Tc.f.c(e10);
                }
            }
        }

        @Override // java.util.Iterator
        public final T next() {
            if (hasNext()) {
                return this.f29876a.poll();
            }
            throw new NoSuchElementException();
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29879d = true;
            a();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29880e = th;
            this.f29879d = true;
            a();
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29876a.offer(t10);
            a();
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("remove");
        }
    }

    public C2899b(Fc.o<? extends T> oVar, int i10) {
        this.f29874a = oVar;
        this.f29875b = i10;
    }

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        a aVar = new a(this.f29875b);
        this.f29874a.subscribe(aVar);
        return aVar;
    }
}
