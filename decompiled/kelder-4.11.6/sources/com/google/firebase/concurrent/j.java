package com.google.firebase.concurrent;

import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8085a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f8086b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8087c;

    public /* synthetic */ j(Runnable runnable, Object obj, int i5) {
        this.f8085a = i5;
        this.f8086b = runnable;
        this.f8087c = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object lambda$submit$0;
        Object lambda$submit$02;
        switch (this.f8085a) {
            case 0:
                lambda$submit$0 = LimitedConcurrencyExecutorService.lambda$submit$0(this.f8086b, this.f8087c);
                return lambda$submit$0;
            default:
                lambda$submit$02 = PausableExecutorServiceImpl.lambda$submit$0(this.f8086b, this.f8087c);
                return lambda$submit$02;
        }
    }
}
