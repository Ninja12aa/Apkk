package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.play:integrity@@1.2.0 */
/* loaded from: classes3.dex */
final class aq extends com.google.android.play.integrity.internal.r {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f21a;
    final /* synthetic */ ax b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    aq(ax axVar, TaskCompletionSource taskCompletionSource, Context context) {
        super(taskCompletionSource);
        this.b = axVar;
        this.f21a = context;
    }

    @Override // com.google.android.play.integrity.internal.r
    protected final void b() {
        TaskCompletionSource taskCompletionSource;
        taskCompletionSource = this.b.d;
        taskCompletionSource.trySetResult(Boolean.valueOf(com.google.android.play.integrity.internal.ag.a(this.f21a)));
    }
}
