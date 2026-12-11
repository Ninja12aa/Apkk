package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8068S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledExecutorService f8069T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Runnable f8070U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledFuture.Completer f8071V;

    public /* synthetic */ d(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, DelegatingScheduledFuture.Completer completer, int i5) {
        this.f8068S = i5;
        this.f8069T = delegatingScheduledExecutorService;
        this.f8070U = runnable;
        this.f8071V = completer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8068S) {
            case 0:
                this.f8069T.lambda$scheduleWithFixedDelay$10(this.f8070U, this.f8071V);
                break;
            case 1:
                this.f8069T.lambda$scheduleAtFixedRate$7(this.f8070U, this.f8071V);
                break;
            default:
                this.f8069T.lambda$schedule$1(this.f8070U, this.f8071V);
                break;
        }
    }
}
