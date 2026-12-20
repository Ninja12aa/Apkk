package io.reactivex.internal.operators.single;

import Fc.k;
import Fc.q;
import Fc.t;
import Fc.u;
import Lc.j;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: SingleToObservable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c<T> extends k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u<? extends T> f30462a;

    /* JADX INFO: compiled from: SingleToObservable.java */
    public static final class a<T> extends j<T> implements t<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f30463c;

        public a(q<? super T> qVar) {
            super(qVar);
        }

        @Override // Lc.j, Gc.b
        public final void dispose() {
            super.dispose();
            this.f30463c.dispose();
        }

        @Override // Fc.t, Fc.b, Fc.h
        public final void onError(Throwable th) {
            if ((get() & 54) != 0) {
                Vc.a.b(th);
            } else {
                lazySet(2);
                this.f4603a.onError(th);
            }
        }

        @Override // Fc.t, Fc.b, Fc.h
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30463c, bVar)) {
                this.f30463c = bVar;
                this.f4603a.onSubscribe(this);
            }
        }
    }

    public c(u<? extends T> uVar) {
        this.f30462a = uVar;
    }

    @Override // Fc.k
    public final void subscribeActual(q<? super T> qVar) {
        this.f30462a.a(new a(qVar));
    }
}
