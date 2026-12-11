package com.google.firebase.concurrent;

import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final /* synthetic */ class i implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8083a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f8084b;

    public /* synthetic */ i(Runnable runnable, int i5) {
        this.f8083a = i5;
        this.f8084b = runnable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object lambda$submit$1;
        Object lambda$submit$12;
        switch (this.f8083a) {
            case 0:
                lambda$submit$1 = LimitedConcurrencyExecutorService.lambda$submit$1(this.f8084b);
                return lambda$submit$1;
            default:
                lambda$submit$12 = PausableExecutorServiceImpl.lambda$submit$1(this.f8084b);
                return lambda$submit$12;
        }
    }
}
