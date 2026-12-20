package io.reactivex.internal.operators.observable;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableInternalHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class CallableC2965x0<T> implements Callable<Uc.a<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.k<T> f30430a;

    public CallableC2965x0(Fc.k<T> kVar) {
        this.f30430a = kVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f30430a.replay();
    }
}
