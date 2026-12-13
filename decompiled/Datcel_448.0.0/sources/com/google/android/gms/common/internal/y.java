package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class y implements com.google.android.gms.common.api.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.common.api.q f10208a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f10209b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f10210c;

    public y(com.google.android.gms.common.api.q qVar, TaskCompletionSource taskCompletionSource, r rVar) {
        this.f10208a = qVar;
        this.f10209b = taskCompletionSource;
        this.f10210c = rVar;
    }

    @Override // com.google.android.gms.common.api.p
    public final void a(Status status) {
        boolean h9 = status.h();
        TaskCompletionSource taskCompletionSource = this.f10209b;
        if (!h9) {
            taskCompletionSource.setException(D.k(status));
            return;
        }
        taskCompletionSource.setResult(this.f10210c.i(this.f10208a.await(0L, TimeUnit.MILLISECONDS)));
    }
}
