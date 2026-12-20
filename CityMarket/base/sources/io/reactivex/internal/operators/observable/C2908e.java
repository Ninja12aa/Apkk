package io.reactivex.internal.operators.observable;

import io.reactivex.internal.util.NotificationLite;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BlockingObservableNext.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2908e<T> implements Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f29922a;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.e$a */
    /* JADX INFO: compiled from: BlockingObservableNext.java */
    public static final class a<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b<T> f29923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Fc.o<T> f29924b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f29925c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f29926d = true;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f29927e = true;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Throwable f29928f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f29929g;

        public a(Fc.o<T> oVar, b<T> bVar) {
            this.f29924b = oVar;
            this.f29923a = bVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            Throwable th = this.f29928f;
            if (th != null) {
                throw Tc.f.c(th);
            }
            if (!this.f29926d) {
                return false;
            }
            if (this.f29927e) {
                boolean z10 = this.f29929g;
                b<T> bVar = this.f29923a;
                if (!z10) {
                    this.f29929g = true;
                    bVar.f29931c.set(1);
                    new M0(this.f29924b).subscribe(bVar);
                }
                try {
                    bVar.f29931c.set(1);
                    Fc.j jVar = (Fc.j) bVar.f29930b.take();
                    boolean zD = jVar.d();
                    T t10 = (T) jVar.f2293a;
                    if (!zD) {
                        this.f29926d = false;
                        if (t10 == null) {
                            return false;
                        }
                        Throwable thC = jVar.c();
                        this.f29928f = thC;
                        throw Tc.f.c(thC);
                    }
                    this.f29927e = false;
                    if (t10 == null || NotificationLite.isError(t10)) {
                        t10 = null;
                    }
                    this.f29925c = t10;
                } catch (InterruptedException e10) {
                    bVar.dispose();
                    this.f29928f = e10;
                    throw Tc.f.c(e10);
                }
            }
            return true;
        }

        @Override // java.util.Iterator
        public final T next() {
            Throwable th = this.f29928f;
            if (th != null) {
                throw Tc.f.c(th);
            }
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements");
            }
            this.f29927e = true;
            return this.f29925c;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Read only iterator");
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.e$b */
    /* JADX INFO: compiled from: BlockingObservableNext.java */
    public static final class b<T> extends io.reactivex.observers.b<Fc.j<T>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayBlockingQueue f29930b = new ArrayBlockingQueue(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicInteger f29931c = new AtomicInteger();

        @Override // Fc.q
        public final void onComplete() {
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Vc.a.b(th);
        }

        @Override // Fc.q
        public final void onNext(Object obj) {
            Fc.j jVar = (Fc.j) obj;
            if (this.f29931c.getAndSet(0) != 1 && jVar.d()) {
                return;
            }
            while (true) {
                ArrayBlockingQueue arrayBlockingQueue = this.f29930b;
                if (arrayBlockingQueue.offer(jVar)) {
                    return;
                }
                Fc.j jVar2 = (Fc.j) arrayBlockingQueue.poll();
                if (jVar2 != null && !jVar2.d()) {
                    jVar = jVar2;
                }
            }
        }
    }

    public C2908e(Fc.o<T> oVar) {
        this.f29922a = oVar;
    }

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        return new a(this.f29922a, new b());
    }
}
