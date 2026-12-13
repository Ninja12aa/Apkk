package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class bl extends bi {

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ bn f10698c;

    /* renamed from: d, reason: collision with root package name */
    private final v4.y f10699d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super(bnVar, taskCompletionSource);
        this.f10698c = bnVar;
        this.f10699d = new v4.y("OnWarmUpIntegrityTokenCallback");
    }

    @Override // com.google.android.play.core.integrity.bi, v4.q
    public final void e(Bundle bundle) {
        k kVar;
        super.e(bundle);
        this.f10699d.b("onWarmUpExpressIntegrityToken", new Object[0]);
        kVar = this.f10698c.f10706f;
        com.google.android.gms.common.api.j a2 = kVar.a(bundle);
        if (a2 != null) {
            this.f10692a.trySetException(a2);
        } else {
            this.f10692a.trySetResult(Long.valueOf(bundle.getLong("warm.up.sid")));
        }
    }
}
