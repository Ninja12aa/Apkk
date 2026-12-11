package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8057S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f8058T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f8059U;

    public /* synthetic */ a(int i5, Object obj, Object obj2) {
        this.f8057S = i5;
        this.f8058T = obj;
        this.f8059U = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8057S) {
            case 0:
                ((CustomThreadFactory) this.f8058T).lambda$newThread$0((Runnable) this.f8059U);
                break;
            case 1:
                DelegatingScheduledExecutorService.lambda$schedule$3((Callable) this.f8058T, (DelegatingScheduledFuture.Completer) this.f8059U);
                break;
            default:
                ((LimitedConcurrencyExecutor) this.f8058T).lambda$decorate$0((Runnable) this.f8059U);
                break;
        }
    }
}
