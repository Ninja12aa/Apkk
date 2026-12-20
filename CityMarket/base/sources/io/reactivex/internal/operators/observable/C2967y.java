package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableConcatWithSingle.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2967y<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.u<? extends T> f30436b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.y$a */
    /* JADX INFO: compiled from: ObservableConcatWithSingle.java */
    public static final class a<T> extends AtomicReference<Gc.b> implements Fc.q<T>, Fc.t<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30437a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Fc.u<? extends T> f30438b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f30439c;

        public a(Fc.q<? super T> qVar, Fc.u<? extends T> uVar) {
            this.f30437a = qVar;
            this.f30438b = uVar;
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30439c = true;
            DisposableHelper.replace(this, null);
            Fc.u<? extends T> uVar = this.f30438b;
            this.f30438b = null;
            uVar.a(this);
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30437a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f30437a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (!DisposableHelper.setOnce(this, bVar) || this.f30439c) {
                return;
            }
            this.f30437a.onSubscribe(this);
        }

        @Override // Fc.t, Fc.h
        public final void onSuccess(T t10) {
            Fc.q<? super T> qVar = this.f30437a;
            qVar.onNext(t10);
            qVar.onComplete();
        }
    }

    public C2967y(Fc.k<T> kVar, Fc.u<? extends T> uVar) {
        super(kVar);
        this.f30436b = uVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f30436b));
    }
}
