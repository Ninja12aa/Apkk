package io.reactivex.internal.operators.observable;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ObservableInternalHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class B0<T> implements Callable<Uc.a<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.k<T> f29238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f29240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Fc.r f29241d;

    public B0(Fc.k<T> kVar, long j10, TimeUnit timeUnit, Fc.r rVar) {
        this.f29238a = kVar;
        this.f29239b = j10;
        this.f29240c = timeUnit;
        this.f29241d = rVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f29238a.replay(this.f29239b, this.f29240c, this.f29241d);
    }
}
