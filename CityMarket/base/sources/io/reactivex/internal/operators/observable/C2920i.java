package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableAny.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2920i<T> extends AbstractC2896a<T, Boolean> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.o<? super T> f30025b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.i$a */
    /* JADX INFO: compiled from: ObservableAny.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super Boolean> f30026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.o<? super T> f30027b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f30028c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f30029d;

        public a(Fc.q<? super Boolean> qVar, Ic.o<? super T> oVar) {
            this.f30026a = qVar;
            this.f30027b = oVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30028c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f30029d) {
                return;
            }
            this.f30029d = true;
            Boolean bool = Boolean.FALSE;
            Fc.q<? super Boolean> qVar = this.f30026a;
            qVar.onNext(bool);
            qVar.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f30029d) {
                Vc.a.b(th);
            } else {
                this.f30029d = true;
                this.f30026a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f30029d) {
                return;
            }
            try {
                if (this.f30027b.test(t10)) {
                    this.f30029d = true;
                    this.f30028c.dispose();
                    Boolean bool = Boolean.TRUE;
                    Fc.q<? super Boolean> qVar = this.f30026a;
                    qVar.onNext(bool);
                    qVar.onComplete();
                }
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f30028c.dispose();
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30028c, bVar)) {
                this.f30028c = bVar;
                this.f30026a.onSubscribe(this);
            }
        }
    }

    public C2920i(Fc.o<T> oVar, Ic.o<? super T> oVar2) {
        super(oVar);
        this.f30025b = oVar2;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super Boolean> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f30025b));
    }
}
