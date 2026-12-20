package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableAll.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2911f<T> extends AbstractC2896a<T, Boolean> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.o<? super T> f29945b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f$a */
    /* JADX INFO: compiled from: ObservableAll.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super Boolean> f29946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.o<? super T> f29947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f29948c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f29949d;

        public a(Fc.q<? super Boolean> qVar, Ic.o<? super T> oVar) {
            this.f29946a = qVar;
            this.f29947b = oVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29948c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29949d) {
                return;
            }
            this.f29949d = true;
            Boolean bool = Boolean.TRUE;
            Fc.q<? super Boolean> qVar = this.f29946a;
            qVar.onNext(bool);
            qVar.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29949d) {
                Vc.a.b(th);
            } else {
                this.f29949d = true;
                this.f29946a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29949d) {
                return;
            }
            try {
                if (this.f29947b.test(t10)) {
                    return;
                }
                this.f29949d = true;
                this.f29948c.dispose();
                Boolean bool = Boolean.FALSE;
                Fc.q<? super Boolean> qVar = this.f29946a;
                qVar.onNext(bool);
                qVar.onComplete();
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f29948c.dispose();
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29948c, bVar)) {
                this.f29948c = bVar;
                this.f29946a.onSubscribe(this);
            }
        }
    }

    public C2911f(Fc.o<T> oVar, Ic.o<? super T> oVar2) {
        super(oVar);
        this.f29945b = oVar2;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super Boolean> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29945b));
    }
}
