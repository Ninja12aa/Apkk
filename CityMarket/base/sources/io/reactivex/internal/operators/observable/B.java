package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableCreate.java */
/* JADX INFO: loaded from: classes3.dex */
public final class B<T> extends Fc.k<T> {

    /* JADX INFO: compiled from: ObservableCreate.java */
    public static final class a<T> extends AtomicReference<Gc.b> implements Fc.d, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29237a;

        public a(Fc.q<? super T> qVar) {
            this.f29237a = qVar;
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this);
        }
    }

    public B(Fc.m<T> mVar) {
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        a aVar = new a(qVar);
        qVar.onSubscribe(aVar);
        try {
            throw null;
        } catch (Throwable th) {
            Hc.b.a(th);
            if (DisposableHelper.isDisposed(aVar.get())) {
                Vc.a.b(th);
                return;
            }
            try {
                aVar.f29237a.onError(th);
            } finally {
                DisposableHelper.dispose(aVar);
            }
        }
    }
}
