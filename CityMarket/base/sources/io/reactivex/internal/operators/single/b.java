package io.reactivex.internal.operators.single;

import Fc.e;
import Fc.f;
import Fc.t;
import Fc.u;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: SingleToFlowable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b<T> extends e<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u<? extends T> f30460b;

    /* JADX INFO: compiled from: SingleToFlowable.java */
    public static final class a<T> extends Sc.b<T> implements t<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f30461c;

        public a(Ue.b<? super T> bVar) {
            super(bVar);
        }

        @Override // Sc.b, Ue.c
        public final void cancel() {
            super.cancel();
            this.f30461c.dispose();
        }

        @Override // Fc.t, Fc.b, Fc.h
        public final void onError(Throwable th) {
            this.f7901a.onError(th);
        }

        @Override // Fc.t, Fc.b, Fc.h
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30461c, bVar)) {
                this.f30461c = bVar;
                this.f7901a.onSubscribe(this);
            }
        }
    }

    public b(u<? extends T> uVar) {
        this.f30460b = uVar;
    }

    @Override // Fc.e
    public final void b(f fVar) {
        this.f30460b.a(new a(fVar));
    }
}
