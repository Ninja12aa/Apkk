package io.reactivex.observers;

import Fc.q;
import Tc.e;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: DefaultObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<T> implements q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Gc.b f30473a;

    @Override // Fc.q
    public final void onSubscribe(Gc.b bVar) {
        Gc.b bVar2 = this.f30473a;
        Class<?> cls = getClass();
        io.reactivex.internal.functions.a.b(bVar, "next is null");
        if (bVar2 == null) {
            this.f30473a = bVar;
            return;
        }
        bVar.dispose();
        if (bVar2 != DisposableHelper.DISPOSED) {
            e.a(cls);
        }
    }
}
