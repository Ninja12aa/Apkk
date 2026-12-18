package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class q extends i {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ BaseGmsClient f7458g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(BaseGmsClient baseGmsClient, int i6, Bundle bundle) {
        super(baseGmsClient, i6, null);
        this.f7458g = baseGmsClient;
    }

    @Override // com.google.android.gms.common.internal.i
    protected final void f(ConnectionResult connectionResult) {
        if (this.f7458g.y() && BaseGmsClient.m0(this.f7458g)) {
            BaseGmsClient.i0(this.f7458g, 16);
        } else {
            this.f7458g.f7383p.a(connectionResult);
            this.f7458g.Q(connectionResult);
        }
    }

    @Override // com.google.android.gms.common.internal.i
    protected final boolean g() {
        this.f7458g.f7383p.a(ConnectionResult.f7021h);
        return true;
    }
}
