package io.reactivex.internal.operators.observable;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableInternalHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class CallableC2942p0<T> implements Callable<Uc.a<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.k<T> f30251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f30253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeUnit f30254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Fc.r f30255e;

    public CallableC2942p0(Fc.k<T> kVar, int i10, long j10, TimeUnit timeUnit, Fc.r rVar) {
        this.f30251a = kVar;
        this.f30252b = i10;
        this.f30253c = j10;
        this.f30254d = timeUnit;
        this.f30255e = rVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f30251a.replay(this.f30252b, this.f30253c, this.f30254d, this.f30255e);
    }
}
