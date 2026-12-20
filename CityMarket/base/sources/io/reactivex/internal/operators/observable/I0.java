package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ObservableLastSingle.java */
/* JADX INFO: loaded from: classes3.dex */
public final class I0<T> extends Fc.s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f29380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f29381b;

    /* JADX INFO: compiled from: ObservableLastSingle.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.t<? super T> f29382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f29383b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f29384c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public T f29385d;

        public a(Fc.t<? super T> tVar, T t10) {
            this.f29382a = tVar;
            this.f29383b = t10;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29384c.dispose();
            this.f29384c = DisposableHelper.DISPOSED;
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29384c = DisposableHelper.DISPOSED;
            T t10 = this.f29385d;
            Fc.t<? super T> tVar = this.f29382a;
            if (t10 != null) {
                this.f29385d = null;
                tVar.onSuccess(t10);
                return;
            }
            T t11 = this.f29383b;
            if (t11 != null) {
                tVar.onSuccess(t11);
            } else {
                tVar.onError(new NoSuchElementException());
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29384c = DisposableHelper.DISPOSED;
            this.f29385d = null;
            this.f29382a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29385d = t10;
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29384c, bVar)) {
                this.f29384c = bVar;
                this.f29382a.onSubscribe(this);
            }
        }
    }

    public I0(Fc.o<T> oVar, T t10) {
        this.f29380a = oVar;
        this.f29381b = t10;
    }

    @Override // Fc.s
    public final void c(Fc.t<? super T> tVar) {
        this.f29380a.subscribe(new a(tVar, this.f29381b));
    }
}
