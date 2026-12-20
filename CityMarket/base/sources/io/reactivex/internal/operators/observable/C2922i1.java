package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableRetryWhen.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2922i1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super Fc.k<Throwable>, ? extends Fc.o<?>> f30039b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.i1$a */
    /* JADX INFO: compiled from: ObservableRetryWhen.java */
    public static final class a<T> extends AtomicInteger implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30040a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Xc.c<Throwable> f30043d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Fc.o<T> f30046g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f30047h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicInteger f30041b = new AtomicInteger();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Tc.b f30042c = new Tc.b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final a<T>.C0366a f30044e = new C0366a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final AtomicReference<Gc.b> f30045f = new AtomicReference<>();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.i1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableRetryWhen.java */
        public final class C0366a extends AtomicReference<Gc.b> implements Fc.q<Object> {
            public C0366a() {
            }

            @Override // Fc.q
            public final void onComplete() {
                a aVar = a.this;
                DisposableHelper.dispose(aVar.f30045f);
                Tc.g.a(aVar.f30040a, aVar, aVar.f30042c);
            }

            @Override // Fc.q
            public final void onError(Throwable th) {
                a aVar = a.this;
                DisposableHelper.dispose(aVar.f30045f);
                Tc.g.b(aVar.f30040a, th, aVar, aVar.f30042c);
            }

            @Override // Fc.q
            public final void onNext(Object obj) {
                a.this.a();
            }

            @Override // Fc.q
            public final void onSubscribe(Gc.b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }
        }

        public a(Fc.q<? super T> qVar, Xc.c<Throwable> cVar, Fc.o<T> oVar) {
            this.f30040a = qVar;
            this.f30043d = cVar;
            this.f30046g = oVar;
        }

        public final void a() {
            if (this.f30041b.getAndIncrement() == 0) {
                while (!DisposableHelper.isDisposed(this.f30045f.get())) {
                    if (!this.f30047h) {
                        this.f30047h = true;
                        this.f30046g.subscribe(this);
                    }
                    if (this.f30041b.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this.f30045f);
            DisposableHelper.dispose(this.f30044e);
        }

        @Override // Fc.q
        public final void onComplete() {
            DisposableHelper.dispose(this.f30044e);
            Tc.g.a(this.f30040a, this, this.f30042c);
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30047h = false;
            this.f30043d.onNext(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            Tc.g.c(this.f30040a, t10, this, this.f30042c);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.replace(this.f30045f, bVar);
        }
    }

    public C2922i1(Fc.o<T> oVar, Ic.n<? super Fc.k<Throwable>, ? extends Fc.o<?>> nVar) {
        super(oVar);
        this.f30039b = nVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        Xc.b bVar = new Xc.b(new Xc.a());
        try {
            Fc.o<?> oVarApply = this.f30039b.apply(bVar);
            io.reactivex.internal.functions.a.b(oVarApply, "The handler returned a null ObservableSource");
            Fc.o<?> oVar = oVarApply;
            a aVar = new a(qVar, bVar, this.f29856a);
            qVar.onSubscribe(aVar);
            oVar.subscribe(aVar.f30044e);
            aVar.a();
        } catch (Throwable th) {
            Hc.b.a(th);
            EmptyDisposable.error(th, qVar);
        }
    }
}
