package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Iterator;

/* JADX INFO: compiled from: ObservableZipIterable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Z1<T, U, V> extends Fc.k<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.k<? extends T> f29848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterable<U> f29849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.c<? super T, ? super U, ? extends V> f29850c;

    /* JADX INFO: compiled from: ObservableZipIterable.java */
    public static final class a<T, U, V> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super V> f29851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Iterator<U> f29852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Ic.c<? super T, ? super U, ? extends V> f29853c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Gc.b f29854d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f29855e;

        public a(Fc.q<? super V> qVar, Iterator<U> it, Ic.c<? super T, ? super U, ? extends V> cVar) {
            this.f29851a = qVar;
            this.f29852b = it;
            this.f29853c = cVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29854d.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29855e) {
                return;
            }
            this.f29855e = true;
            this.f29851a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29855e) {
                Vc.a.b(th);
            } else {
                this.f29855e = true;
                this.f29851a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            Fc.q<? super V> qVar = this.f29851a;
            Iterator<U> it = this.f29852b;
            if (this.f29855e) {
                return;
            }
            try {
                U next = it.next();
                io.reactivex.internal.functions.a.b(next, "The iterator returned a null value");
                try {
                    V vApply = this.f29853c.apply(t10, next);
                    io.reactivex.internal.functions.a.b(vApply, "The zipper function returned a null value");
                    qVar.onNext(vApply);
                    try {
                        if (it.hasNext()) {
                            return;
                        }
                        this.f29855e = true;
                        this.f29854d.dispose();
                        qVar.onComplete();
                    } catch (Throwable th) {
                        Hc.b.a(th);
                        this.f29855e = true;
                        this.f29854d.dispose();
                        qVar.onError(th);
                    }
                } catch (Throwable th2) {
                    Hc.b.a(th2);
                    this.f29855e = true;
                    this.f29854d.dispose();
                    qVar.onError(th2);
                }
            } catch (Throwable th3) {
                Hc.b.a(th3);
                this.f29855e = true;
                this.f29854d.dispose();
                qVar.onError(th3);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29854d, bVar)) {
                this.f29854d = bVar;
                this.f29851a.onSubscribe(this);
            }
        }
    }

    public Z1(Fc.k<? extends T> kVar, Iterable<U> iterable, Ic.c<? super T, ? super U, ? extends V> cVar) {
        this.f29848a = kVar;
        this.f29849b = iterable;
        this.f29850c = cVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super V> qVar) {
        try {
            Iterator<U> it = this.f29849b.iterator();
            io.reactivex.internal.functions.a.b(it, "The iterator returned by other is null");
            try {
                if (!it.hasNext()) {
                    EmptyDisposable.complete(qVar);
                } else {
                    this.f29848a.subscribe(new a(qVar, it, this.f29850c));
                }
            } catch (Throwable th) {
                Hc.b.a(th);
                EmptyDisposable.error(th, qVar);
            }
        } catch (Throwable th2) {
            Hc.b.a(th2);
            EmptyDisposable.error(th2, qVar);
        }
    }
}
