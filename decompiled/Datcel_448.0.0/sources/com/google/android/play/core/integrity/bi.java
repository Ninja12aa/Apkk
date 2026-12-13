package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
class bi extends v4.p {

    /* renamed from: a, reason: collision with root package name */
    final TaskCompletionSource f10692a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ bn f10693b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.f10693b = bnVar;
        this.f10692a = taskCompletionSource;
    }

    @Override // v4.q
    public final void b(Bundle bundle) {
        this.f10693b.f10701a.d(this.f10692a);
    }

    @Override // v4.q
    public void c(Bundle bundle) {
        this.f10693b.f10701a.d(this.f10692a);
    }

    @Override // v4.q
    public final void d(Bundle bundle) {
        this.f10693b.f10701a.d(this.f10692a);
    }

    @Override // v4.q
    public void e(Bundle bundle) {
        this.f10693b.f10701a.d(this.f10692a);
    }
}
