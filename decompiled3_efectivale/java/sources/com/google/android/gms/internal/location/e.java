package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationListener;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class e extends g {

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ LocationListener f7643r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, GoogleApiClient googleApiClient, LocationListener locationListener) {
        super(googleApiClient);
        this.f7643r = locationListener;
    }

    @Override // com.google.android.gms.common.api.internal.a
    protected final /* bridge */ /* synthetic */ void q(Api.AnyClient anyClient) {
        ((v) anyClient).q0(com.google.android.gms.common.api.internal.c.b(this.f7643r, LocationListener.class.getSimpleName()), true, h.d(this));
    }
}
