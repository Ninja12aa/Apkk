package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableSingleMaybe.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2948r1<T> extends Fc.g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f30298a;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.r1$a */
    /* JADX INFO: compiled from: ObservableSingleMaybe.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.h<? super T> f30299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Gc.b f30300b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f30301c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f30302d;

        public a(Fc.h<? super T> hVar) {
            this.f30299a = hVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30300b.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f30302d) {
                return;
            }
            this.f30302d = true;
            T t10 = this.f30301c;
            this.f30301c = null;
            Fc.h<? super T> hVar = this.f30299a;
            if (t10 == null) {
                hVar.onComplete();
            } else {
                hVar.onSuccess(t10);
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f30302d) {
                Vc.a.b(th);
            } else {
                this.f30302d = true;
                this.f30299a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f30302d) {
                return;
            }
            if (this.f30301c == null) {
                this.f30301c = t10;
                return;
            }
            this.f30302d = true;
            this.f30300b.dispose();
            this.f30299a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30300b, bVar)) {
                this.f30300b = bVar;
                this.f30299a.onSubscribe(this);
            }
        }
    }

    public C2948r1(Fc.o<T> oVar) {
        this.f30298a = oVar;
    }

    @Override // Fc.g
    public final void c(Fc.h<? super T> hVar) {
        this.f30298a.subscribe(new a(hVar));
    }
}
