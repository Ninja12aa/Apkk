package io.reactivex.internal.operators.observable;

import io.reactivex.internal.util.NotificationLite;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BlockingObservableMostRecent.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2905d<T> implements Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f29913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f29914b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.d$a */
    /* JADX INFO: compiled from: BlockingObservableMostRecent.java */
    public static final class a<T> extends io.reactivex.observers.a<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile Object f29915b;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BlockingObservableMostRecent.java */
        public final class C0364a implements Iterator<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f29916a;

            public C0364a() {
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                Object obj = a.this.f29915b;
                this.f29916a = obj;
                return !NotificationLite.isComplete(obj);
            }

            @Override // java.util.Iterator
            public final T next() {
                try {
                    if (this.f29916a == null) {
                        this.f29916a = a.this.f29915b;
                    }
                    if (NotificationLite.isComplete(this.f29916a)) {
                        throw new NoSuchElementException();
                    }
                    if (NotificationLite.isError(this.f29916a)) {
                        throw Tc.f.c(NotificationLite.getError(this.f29916a));
                    }
                    T t10 = (T) NotificationLite.getValue(this.f29916a);
                    this.f29916a = null;
                    return t10;
                } catch (Throwable th) {
                    this.f29916a = null;
                    throw th;
                }
            }

            @Override // java.util.Iterator
            public final void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }

        public a(T t10) {
            this.f29915b = NotificationLite.next(t10);
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29915b = NotificationLite.complete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29915b = NotificationLite.error(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29915b = NotificationLite.next(t10);
        }
    }

    public C2905d(Fc.o<T> oVar, T t10) {
        this.f29913a = oVar;
        this.f29914b = t10;
    }

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        a aVar = new a(this.f29914b);
        this.f29913a.subscribe(aVar);
        return new a.C0364a();
    }
}
