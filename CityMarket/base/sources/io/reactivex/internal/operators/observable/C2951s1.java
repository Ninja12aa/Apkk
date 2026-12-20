package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableSingleSingle.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2951s1<T> extends Fc.s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<? extends T> f30313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f30314b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.s1$a */
    /* JADX INFO: compiled from: ObservableSingleSingle.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.t<? super T> f30315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f30316b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f30317c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public T f30318d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f30319e;

        public a(Fc.t<? super T> tVar, T t10) {
            this.f30315a = tVar;
            this.f30316b = t10;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30317c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f30319e) {
                return;
            }
            this.f30319e = true;
            T t10 = this.f30318d;
            this.f30318d = null;
            if (t10 == null) {
                t10 = this.f30316b;
            }
            Fc.t<? super T> tVar = this.f30315a;
            if (t10 != null) {
                tVar.onSuccess(t10);
            } else {
                tVar.onError(new NoSuchElementException());
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f30319e) {
                Vc.a.b(th);
            } else {
                this.f30319e = true;
                this.f30315a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f30319e) {
                return;
            }
            if (this.f30318d == null) {
                this.f30318d = t10;
                return;
            }
            this.f30319e = true;
            this.f30317c.dispose();
            this.f30315a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30317c, bVar)) {
                this.f30317c = bVar;
                this.f30315a.onSubscribe(this);
            }
        }
    }

    public C2951s1(Fc.o<? extends T> oVar, T t10) {
        this.f30313a = oVar;
        this.f30314b = t10;
    }

    @Override // Fc.s
    public final void c(Fc.t<? super T> tVar) {
        this.f30313a.subscribe(new a(tVar, this.f30314b));
    }
}
