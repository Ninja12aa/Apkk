package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EmptyComponent;

/* JADX INFO: compiled from: ObservableDetach.java */
/* JADX INFO: loaded from: classes3.dex */
public final class I<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: compiled from: ObservableDetach.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Fc.q<? super T> f29378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Gc.b f29379b;

        public a(Fc.q<? super T> qVar) {
            this.f29378a = qVar;
        }

        @Override // Gc.b
        public final void dispose() {
            Gc.b bVar = this.f29379b;
            this.f29379b = EmptyComponent.INSTANCE;
            this.f29378a = EmptyComponent.asObserver();
            bVar.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            Fc.q<? super T> qVar = this.f29378a;
            this.f29379b = EmptyComponent.INSTANCE;
            this.f29378a = EmptyComponent.asObserver();
            qVar.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Fc.q<? super T> qVar = this.f29378a;
            this.f29379b = EmptyComponent.INSTANCE;
            this.f29378a = EmptyComponent.asObserver();
            qVar.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29378a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29379b, bVar)) {
                this.f29379b = bVar;
                this.f29378a.onSubscribe(this);
            }
        }
    }

    public I(Fc.o<T> oVar) {
        super(oVar);
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar));
    }
}
