package io.reactivex.internal.operators.observable;

import io.reactivex.internal.util.NotificationLite;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BlockingObservableLatest.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2902c<T> implements Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f29898a;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.c$a */
    /* JADX INFO: compiled from: BlockingObservableLatest.java */
    public static final class a<T> extends io.reactivex.observers.b<Fc.j<T>> implements Iterator<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Fc.j<T> f29899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Semaphore f29900c = new Semaphore(0);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicReference<Fc.j<T>> f29901d = new AtomicReference<>();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            Fc.j<T> jVar = this.f29899b;
            if (jVar != null && NotificationLite.isError(jVar.f2293a)) {
                throw Tc.f.c(this.f29899b.c());
            }
            if (this.f29899b == null) {
                try {
                    this.f29900c.acquire();
                    Fc.j<T> andSet = this.f29901d.getAndSet(null);
                    this.f29899b = andSet;
                    if (NotificationLite.isError(andSet.f2293a)) {
                        throw Tc.f.c(andSet.c());
                    }
                } catch (InterruptedException e10) {
                    dispose();
                    this.f29899b = Fc.j.a(e10);
                    throw Tc.f.c(e10);
                }
            }
            return this.f29899b.d();
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T t10 = (T) this.f29899b.f2293a;
            if (t10 == null || NotificationLite.isError(t10)) {
                t10 = null;
            }
            this.f29899b = null;
            return t10;
        }

        @Override // Fc.q
        public final void onComplete() {
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Vc.a.b(th);
        }

        @Override // Fc.q
        public final void onNext(Object obj) {
            if (this.f29901d.getAndSet((Fc.j) obj) == null) {
                this.f29900c.release();
            }
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }
    }

    public C2902c(Fc.o<T> oVar) {
        this.f29898a = oVar;
    }

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        a aVar = new a();
        Fc.k.wrap(this.f29898a).materialize().subscribe(aVar);
        return aVar;
    }
}
