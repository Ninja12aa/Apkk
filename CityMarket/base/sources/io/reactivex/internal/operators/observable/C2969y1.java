package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableSubscribeOn.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2969y1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.r f30442b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.y1$a */
    /* JADX INFO: compiled from: ObservableSubscribeOn.java */
    public static final class a<T> extends AtomicReference<Gc.b> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicReference<Gc.b> f30444b = new AtomicReference<>();

        public a(Fc.q<? super T> qVar) {
            this.f30443a = qVar;
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this.f30444b);
            DisposableHelper.dispose(this);
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30443a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30443a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f30443a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this.f30444b, bVar);
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.y1$b */
    /* JADX INFO: compiled from: ObservableSubscribeOn.java */
    public final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a<T> f30445a;

        public b(a<T> aVar) {
            this.f30445a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C2969y1.this.f29856a.subscribe(this.f30445a);
        }
    }

    public C2969y1(Fc.o<T> oVar, Fc.r rVar) {
        super(oVar);
        this.f30442b = rVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        a aVar = new a(qVar);
        qVar.onSubscribe(aVar);
        DisposableHelper.setOnce(aVar, this.f30442b.c(new b(aVar)));
    }
}
