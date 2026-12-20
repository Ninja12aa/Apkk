package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableReduceSeedSingle.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Z0<T, R> extends Fc.s<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f29841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final R f29842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.c<R, ? super T, R> f29843c;

    /* JADX INFO: compiled from: ObservableReduceSeedSingle.java */
    public static final class a<T, R> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.t<? super R> f29844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.c<R, ? super T, R> f29845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public R f29846c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Gc.b f29847d;

        public a(Fc.t<? super R> tVar, Ic.c<R, ? super T, R> cVar, R r10) {
            this.f29844a = tVar;
            this.f29846c = r10;
            this.f29845b = cVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29847d.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            R r10 = this.f29846c;
            if (r10 != null) {
                this.f29846c = null;
                this.f29844a.onSuccess(r10);
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29846c == null) {
                Vc.a.b(th);
            } else {
                this.f29846c = null;
                this.f29844a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            R r10 = this.f29846c;
            if (r10 != null) {
                try {
                    R rApply = this.f29845b.apply(r10, t10);
                    io.reactivex.internal.functions.a.b(rApply, "The reducer returned a null value");
                    this.f29846c = rApply;
                } catch (Throwable th) {
                    Hc.b.a(th);
                    this.f29847d.dispose();
                    onError(th);
                }
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29847d, bVar)) {
                this.f29847d = bVar;
                this.f29844a.onSubscribe(this);
            }
        }
    }

    public Z0(Fc.o<T> oVar, R r10, Ic.c<R, ? super T, R> cVar) {
        this.f29841a = oVar;
        this.f29842b = r10;
        this.f29843c = cVar;
    }

    @Override // Fc.s
    public final void c(Fc.t<? super R> tVar) {
        this.f29841a.subscribe(new a(tVar, this.f29843c, this.f29842b));
    }
}
