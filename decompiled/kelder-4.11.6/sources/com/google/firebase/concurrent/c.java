package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8065S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Runnable f8066T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledFuture.Completer f8067U;

    public /* synthetic */ c(Runnable runnable, DelegatingScheduledFuture.Completer completer, int i5) {
        this.f8065S = i5;
        this.f8066T = runnable;
        this.f8067U = completer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8065S) {
            case 0:
                DelegatingScheduledExecutorService.lambda$scheduleWithFixedDelay$9(this.f8066T, this.f8067U);
                break;
            case 1:
                DelegatingScheduledExecutorService.lambda$schedule$0(this.f8066T, this.f8067U);
                break;
            default:
                DelegatingScheduledExecutorService.lambda$scheduleAtFixedRate$6(this.f8066T, this.f8067U);
                break;
        }
    }
}
