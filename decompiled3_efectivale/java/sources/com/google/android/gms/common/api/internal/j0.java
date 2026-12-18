package com.google.android.gms.common.api.internal;

import android.os.Handler;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class j0 implements BaseGmsClient.SignOutCallbacks {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ k0 f7225a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j0(k0 k0Var) {
        this.f7225a = k0Var;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.SignOutCallbacks
    public final void a() {
        Handler handler;
        handler = this.f7225a.f7239p.f7133n;
        handler.post(new i0(this));
    }
}
