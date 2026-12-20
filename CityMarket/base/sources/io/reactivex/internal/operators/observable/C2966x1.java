package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableSkipWhile.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2966x1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.o<? super T> f30431b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.x1$a */
    /* JADX INFO: compiled from: ObservableSkipWhile.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.o<? super T> f30433b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f30434c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f30435d;

        public a(Fc.q<? super T> qVar, Ic.o<? super T> oVar) {
            this.f30432a = qVar;
            this.f30433b = oVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30434c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30432a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30432a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            boolean z10 = this.f30435d;
            Fc.q<? super T> qVar = this.f30432a;
            if (z10) {
                qVar.onNext(t10);
                return;
            }
            try {
                if (this.f30433b.test(t10)) {
                    return;
                }
                this.f30435d = true;
                qVar.onNext(t10);
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f30434c.dispose();
                qVar.onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30434c, bVar)) {
                this.f30434c = bVar;
                this.f30432a.onSubscribe(this);
            }
        }
    }

    public C2966x1(Fc.o<T> oVar, Ic.o<? super T> oVar2) {
        super(oVar);
        this.f30431b = oVar2;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f30431b));
    }
}
