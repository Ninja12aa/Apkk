package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableMergeWithCompletable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class N0<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.c f29485b;

    /* JADX INFO: compiled from: ObservableMergeWithCompletable.java */
    public static final class a<T> extends AtomicInteger implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicReference<Gc.b> f29487b = new AtomicReference<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C0355a f29488c = new C0355a(this);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Tc.b f29489d = new Tc.b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f29490e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile boolean f29491f;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.N0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableMergeWithCompletable.java */
        public static final class C0355a extends AtomicReference<Gc.b> implements Fc.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final a<?> f29492a;

            public C0355a(a<?> aVar) {
                this.f29492a = aVar;
            }

            @Override // Fc.b, Fc.h
            public final void onComplete() {
                a<?> aVar = this.f29492a;
                aVar.f29491f = true;
                if (aVar.f29490e) {
                    Tc.g.a(aVar.f29486a, aVar, aVar.f29489d);
                }
            }

            @Override // Fc.b, Fc.h
            public final void onError(Throwable th) {
                a<?> aVar = this.f29492a;
                DisposableHelper.dispose(aVar.f29487b);
                Tc.g.b(aVar.f29486a, th, aVar, aVar.f29489d);
            }

            @Override // Fc.b, Fc.h
            public final void onSubscribe(Gc.b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }
        }

        public a(Fc.q<? super T> qVar) {
            this.f29486a = qVar;
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this.f29487b);
            DisposableHelper.dispose(this.f29488c);
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29490e = true;
            if (this.f29491f) {
                Tc.g.a(this.f29486a, this, this.f29489d);
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            DisposableHelper.dispose(this.f29487b);
            Tc.g.b(this.f29486a, th, this, this.f29489d);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            Tc.g.c(this.f29486a, t10, this, this.f29489d);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this.f29487b, bVar);
        }
    }

    public N0(Fc.k<T> kVar, Fc.c cVar) {
        super(kVar);
        this.f29485b = cVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        a aVar = new a(qVar);
        qVar.onSubscribe(aVar);
        this.f29856a.subscribe(aVar);
        this.f29485b.a(aVar.f29488c);
    }
}
