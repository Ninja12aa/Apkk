package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements DelegatingScheduledFuture.Resolver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8072a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledExecutorService f8073b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f8074c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f8075d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f8076e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TimeUnit f8077f;

    public /* synthetic */ e(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, long j, long j6, TimeUnit timeUnit, int i5) {
        this.f8072a = i5;
        this.f8073b = delegatingScheduledExecutorService;
        this.f8074c = runnable;
        this.f8075d = j;
        this.f8076e = j6;
        this.f8077f = timeUnit;
    }

    @Override // com.google.firebase.concurrent.DelegatingScheduledFuture.Resolver
    public final ScheduledFuture addCompleter(DelegatingScheduledFuture.Completer completer) {
        ScheduledFuture lambda$scheduleAtFixedRate$8;
        ScheduledFuture lambda$scheduleWithFixedDelay$11;
        switch (this.f8072a) {
            case 0:
                lambda$scheduleAtFixedRate$8 = this.f8073b.lambda$scheduleAtFixedRate$8(this.f8074c, this.f8075d, this.f8076e, this.f8077f, completer);
                return lambda$scheduleAtFixedRate$8;
            default:
                lambda$scheduleWithFixedDelay$11 = this.f8073b.lambda$scheduleWithFixedDelay$11(this.f8074c, this.f8075d, this.f8076e, this.f8077f, completer);
                return lambda$scheduleWithFixedDelay$11;
        }
    }
}
