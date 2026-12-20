package Oc;

import Fc.h;
import Fc.q;
import Lc.j;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: MaybeToObservable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b<T> extends j<T> implements h<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Gc.b f5559c;

    public b(q<? super T> qVar) {
        super(qVar);
    }

    @Override // Lc.j, Gc.b
    public final void dispose() {
        super.dispose();
        this.f5559c.dispose();
    }

    @Override // Fc.h
    public final void onComplete() {
        if ((get() & 54) != 0) {
            return;
        }
        lazySet(2);
        this.f4603a.onComplete();
    }

    @Override // Fc.h
    public final void onError(Throwable th) {
        if ((get() & 54) != 0) {
            Vc.a.b(th);
        } else {
            lazySet(2);
            this.f4603a.onError(th);
        }
    }

    @Override // Fc.h
    public final void onSubscribe(Gc.b bVar) {
        if (DisposableHelper.validate(this.f5559c, bVar)) {
            this.f5559c = bVar;
            this.f4603a.onSubscribe(this);
        }
    }
}
