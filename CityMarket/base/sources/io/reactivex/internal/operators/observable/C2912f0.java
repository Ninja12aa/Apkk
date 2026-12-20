package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Iterator;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableFromIterable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2912f0<T> extends Fc.k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterable<? extends T> f29950a;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f0$a */
    /* JADX INFO: compiled from: ObservableFromIterable.java */
    public static final class a<T> extends Lc.c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Iterator<? extends T> f29952b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f29953c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f29954d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f29955e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f29956f;

        public a(Fc.q<? super T> qVar, Iterator<? extends T> it) {
            this.f29951a = qVar;
            this.f29952b = it;
        }

        @Override // Kc.f
        public final void clear() {
            this.f29955e = true;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29953c = true;
        }

        @Override // Kc.f
        public final boolean isEmpty() {
            return this.f29955e;
        }

        @Override // Kc.f
        public final T poll() {
            if (this.f29955e) {
                return null;
            }
            boolean z10 = this.f29956f;
            Iterator<? extends T> it = this.f29952b;
            if (!z10) {
                this.f29956f = true;
            } else if (!it.hasNext()) {
                this.f29955e = true;
                return null;
            }
            T next = it.next();
            io.reactivex.internal.functions.a.b(next, "The iterator returned a null value");
            return next;
        }

        @Override // Kc.c
        public final int requestFusion(int i10) {
            this.f29954d = true;
            return 1;
        }
    }

    public C2912f0(Iterable<? extends T> iterable) {
        this.f29950a = iterable;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        try {
            Iterator<? extends T> it = this.f29950a.iterator();
            try {
                if (!it.hasNext()) {
                    EmptyDisposable.complete(qVar);
                    return;
                }
                a aVar = new a(qVar, it);
                qVar.onSubscribe(aVar);
                if (aVar.f29954d) {
                    return;
                }
                while (!aVar.f29953c) {
                    try {
                        T next = aVar.f29952b.next();
                        io.reactivex.internal.functions.a.b(next, "The iterator returned a null value");
                        aVar.f29951a.onNext(next);
                        if (aVar.f29953c) {
                            return;
                        }
                        try {
                            if (!aVar.f29952b.hasNext()) {
                                if (aVar.f29953c) {
                                    return;
                                }
                                aVar.f29951a.onComplete();
                                return;
                            }
                        } catch (Throwable th) {
                            Hc.b.a(th);
                            aVar.f29951a.onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        Hc.b.a(th2);
                        aVar.f29951a.onError(th2);
                        return;
                    }
                }
            } catch (Throwable th3) {
                Hc.b.a(th3);
                EmptyDisposable.error(th3, qVar);
            }
        } catch (Throwable th4) {
            Hc.b.a(th4);
            EmptyDisposable.error(th4, qVar);
        }
    }
}
