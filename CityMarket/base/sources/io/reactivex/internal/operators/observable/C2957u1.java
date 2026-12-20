package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableSkipLast.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2957u1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30373b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.u1$a */
    /* JADX INFO: compiled from: ObservableSkipLast.java */
    public static final class a<T> extends ArrayDeque<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f30375b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f30376c;

        public a(Fc.q<? super T> qVar, int i10) {
            super(i10);
            this.f30374a = qVar;
            this.f30375b = i10;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30376c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30374a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30374a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f30375b == size()) {
                this.f30374a.onNext(poll());
            }
            offer(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30376c, bVar)) {
                this.f30376c = bVar;
                this.f30374a.onSubscribe(this);
            }
        }
    }

    public C2957u1(Fc.o<T> oVar, int i10) {
        super(oVar);
        this.f30373b = i10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f30373b));
    }
}
