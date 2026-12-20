package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableRepeatWhen.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2910e1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super Fc.k<Object>, ? extends Fc.o<?>> f29935b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.e1$a */
    /* JADX INFO: compiled from: ObservableRepeatWhen.java */
    public static final class a<T> extends AtomicInteger implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29936a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Xc.c<Object> f29939d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Fc.o<T> f29942g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f29943h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicInteger f29937b = new AtomicInteger();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Tc.b f29938c = new Tc.b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final a<T>.C0365a f29940e = new C0365a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final AtomicReference<Gc.b> f29941f = new AtomicReference<>();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.e1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableRepeatWhen.java */
        public final class C0365a extends AtomicReference<Gc.b> implements Fc.q<Object> {
            public C0365a() {
            }

            @Override // Fc.q
            public final void onComplete() {
                a aVar = a.this;
                DisposableHelper.dispose(aVar.f29941f);
                Tc.g.a(aVar.f29936a, aVar, aVar.f29938c);
            }

            @Override // Fc.q
            public final void onError(Throwable th) {
                a aVar = a.this;
                DisposableHelper.dispose(aVar.f29941f);
                Tc.g.b(aVar.f29936a, th, aVar, aVar.f29938c);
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

        public a(Fc.q<? super T> qVar, Xc.c<Object> cVar, Fc.o<T> oVar) {
            this.f29936a = qVar;
            this.f29939d = cVar;
            this.f29942g = oVar;
        }

        public final void a() {
            if (this.f29937b.getAndIncrement() == 0) {
                while (!DisposableHelper.isDisposed(this.f29941f.get())) {
                    if (!this.f29943h) {
                        this.f29943h = true;
                        this.f29942g.subscribe(this);
                    }
                    if (this.f29937b.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this.f29941f);
            DisposableHelper.dispose(this.f29940e);
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29943h = false;
            this.f29939d.onNext(0);
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            DisposableHelper.dispose(this.f29940e);
            Tc.g.b(this.f29936a, th, this, this.f29938c);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            Tc.g.c(this.f29936a, t10, this, this.f29938c);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.replace(this.f29941f, bVar);
        }
    }

    public C2910e1(Fc.o<T> oVar, Ic.n<? super Fc.k<Object>, ? extends Fc.o<?>> nVar) {
        super(oVar);
        this.f29935b = nVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        Xc.b bVar = new Xc.b(new Xc.a());
        try {
            Fc.o<?> oVarApply = this.f29935b.apply(bVar);
            io.reactivex.internal.functions.a.b(oVarApply, "The handler returned a null ObservableSource");
            Fc.o<?> oVar = oVarApply;
            a aVar = new a(qVar, bVar, this.f29856a);
            qVar.onSubscribe(aVar);
            oVar.subscribe(aVar.f29940e);
            aVar.a();
        } catch (Throwable th) {
            Hc.b.a(th);
            EmptyDisposable.error(th, qVar);
        }
    }
}
