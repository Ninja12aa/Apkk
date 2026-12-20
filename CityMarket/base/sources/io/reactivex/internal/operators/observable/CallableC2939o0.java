package io.reactivex.internal.operators.observable;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableInternalHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class CallableC2939o0<T> implements Callable<Uc.a<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.k<T> f30195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30196b;

    public CallableC2939o0(Fc.k<T> kVar, int i10) {
        this.f30195a = kVar;
        this.f30196b = i10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f30195a.replay(this.f30196b);
    }
}
