package io.reactivex.observers;

import Fc.q;
import Tc.e;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: DisposableObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b<T> implements q<T>, Gc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<Gc.b> f30474a = new AtomicReference<>();

    @Override // Gc.b
    public final void dispose() {
        DisposableHelper.dispose(this.f30474a);
    }

    @Override // Fc.q
    public final void onSubscribe(Gc.b bVar) {
        AtomicReference<Gc.b> atomicReference = this.f30474a;
        Class<?> cls = getClass();
        io.reactivex.internal.functions.a.b(bVar, "next is null");
        while (!atomicReference.compareAndSet(null, bVar)) {
            if (atomicReference.get() != null) {
                bVar.dispose();
                if (atomicReference.get() != DisposableHelper.DISPOSED) {
                    e.a(cls);
                    return;
                }
                return;
            }
        }
    }
}
