package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableConcatWithCompletable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2961w<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.c f30411b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.w$a */
    /* JADX INFO: compiled from: ObservableConcatWithCompletable.java */
    public static final class a<T> extends AtomicReference<Gc.b> implements Fc.q<T>, Fc.b, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Fc.c f30413b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f30414c;

        public a(Fc.q<? super T> qVar, Fc.c cVar) {
            this.f30412a = qVar;
            this.f30413b = cVar;
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f30414c) {
                this.f30412a.onComplete();
                return;
            }
            this.f30414c = true;
            DisposableHelper.replace(this, null);
            Fc.c cVar = this.f30413b;
            this.f30413b = null;
            cVar.a(this);
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30412a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f30412a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (!DisposableHelper.setOnce(this, bVar) || this.f30414c) {
                return;
            }
            this.f30412a.onSubscribe(this);
        }
    }

    public C2961w(Fc.k<T> kVar, Fc.c cVar) {
        super(kVar);
        this.f30411b = cVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f30411b));
    }
}
