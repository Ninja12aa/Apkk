package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class i0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ j0 f7222b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i0(j0 j0Var) {
        this.f7222b = j0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Api.Client client;
        Api.Client client2;
        k0 k0Var = this.f7222b.f7225a;
        client = k0Var.f7228e;
        client2 = k0Var.f7228e;
        client.f(client2.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
