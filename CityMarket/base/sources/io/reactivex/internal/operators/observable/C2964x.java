package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableConcatWithMaybe.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2964x<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.i<? extends T> f30426b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.x$a */
    /* JADX INFO: compiled from: ObservableConcatWithMaybe.java */
    public static final class a<T> extends AtomicReference<Gc.b> implements Fc.q<T>, Fc.h<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30427a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Fc.i<? extends T> f30428b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f30429c;

        public a(Fc.q<? super T> qVar, Fc.i<? extends T> iVar) {
            this.f30427a = qVar;
            this.f30428b = iVar;
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f30429c) {
                this.f30427a.onComplete();
                return;
            }
            this.f30429c = true;
            DisposableHelper.replace(this, null);
            Fc.i<? extends T> iVar = this.f30428b;
            this.f30428b = null;
            iVar.a(this);
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30427a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f30427a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (!DisposableHelper.setOnce(this, bVar) || this.f30429c) {
                return;
            }
            this.f30427a.onSubscribe(this);
        }

        @Override // Fc.h
        public final void onSuccess(T t10) {
            Fc.q<? super T> qVar = this.f30427a;
            qVar.onNext(t10);
            qVar.onComplete();
        }
    }

    public C2964x(Fc.k<T> kVar, Fc.i<? extends T> iVar) {
        super(kVar);
        this.f30426b = iVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f30426b));
    }
}
