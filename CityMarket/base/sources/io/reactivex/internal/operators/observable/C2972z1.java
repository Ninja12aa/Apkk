package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableSwitchIfEmpty.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2972z1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.o<? extends T> f30451b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.z1$a */
    /* JADX INFO: compiled from: ObservableSwitchIfEmpty.java */
    public static final class a<T> implements Fc.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Fc.o<? extends T> f30453b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f30455d = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Jc.d f30454c = new Jc.d();

        public a(Fc.q<? super T> qVar, Fc.o<? extends T> oVar) {
            this.f30452a = qVar;
            this.f30453b = oVar;
        }

        @Override // Fc.q
        public final void onComplete() {
            if (!this.f30455d) {
                this.f30452a.onComplete();
            } else {
                this.f30455d = false;
                this.f30453b.subscribe(this);
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30452a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f30455d) {
                this.f30455d = false;
            }
            this.f30452a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            Jc.d dVar = this.f30454c;
            dVar.getClass();
            DisposableHelper.set(dVar, bVar);
        }
    }

    public C2972z1(Fc.o<T> oVar, Fc.o<? extends T> oVar2) {
        super(oVar);
        this.f30451b = oVar2;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        a aVar = new a(qVar, this.f30451b);
        qVar.onSubscribe(aVar.f30454c);
        this.f29856a.subscribe(aVar);
    }
}
