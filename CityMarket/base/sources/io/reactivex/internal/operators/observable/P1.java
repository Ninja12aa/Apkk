package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: ObservableUnsubscribeOn.java */
/* JADX INFO: loaded from: classes3.dex */
public final class P1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.r f29536b;

    /* JADX INFO: compiled from: ObservableUnsubscribeOn.java */
    public static final class a<T> extends AtomicBoolean implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Fc.r f29538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f29539c;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.P1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableUnsubscribeOn.java */
        public final class RunnableC0358a implements Runnable {
            public RunnableC0358a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                a.this.f29539c.dispose();
            }
        }

        public a(Fc.q<? super T> qVar, Fc.r rVar) {
            this.f29537a = qVar;
            this.f29538b = rVar;
        }

        @Override // Gc.b
        public final void dispose() {
            if (compareAndSet(false, true)) {
                this.f29538b.c(new RunnableC0358a());
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            if (get()) {
                return;
            }
            this.f29537a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (get()) {
                Vc.a.b(th);
            } else {
                this.f29537a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (get()) {
                return;
            }
            this.f29537a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29539c, bVar)) {
                this.f29539c = bVar;
                this.f29537a.onSubscribe(this);
            }
        }
    }

    public P1(Fc.o<T> oVar, Fc.r rVar) {
        super(oVar);
        this.f29536b = rVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29536b));
    }
}
