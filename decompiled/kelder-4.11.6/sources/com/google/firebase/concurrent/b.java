package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements DelegatingScheduledFuture.Resolver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8060a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledExecutorService f8061b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f8062c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimeUnit f8063d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f8064e;

    public /* synthetic */ b(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Object obj, long j, TimeUnit timeUnit, int i5) {
        this.f8060a = i5;
        this.f8061b = delegatingScheduledExecutorService;
        this.f8064e = obj;
        this.f8062c = j;
        this.f8063d = timeUnit;
    }

    @Override // com.google.firebase.concurrent.DelegatingScheduledFuture.Resolver
    public final ScheduledFuture addCompleter(DelegatingScheduledFuture.Completer completer) {
        ScheduledFuture lambda$schedule$2;
        ScheduledFuture lambda$schedule$5;
        switch (this.f8060a) {
            case 0:
                lambda$schedule$2 = this.f8061b.lambda$schedule$2((Runnable) this.f8064e, this.f8062c, this.f8063d, completer);
                return lambda$schedule$2;
            default:
                lambda$schedule$5 = this.f8061b.lambda$schedule$5((Callable) this.f8064e, this.f8062c, this.f8063d, completer);
                return lambda$schedule$5;
        }
    }
}
