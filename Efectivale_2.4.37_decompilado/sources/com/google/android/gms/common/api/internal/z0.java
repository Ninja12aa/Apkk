package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class z0 implements GoogleApiClient.OnConnectionFailedListener {

    /* renamed from: b, reason: collision with root package name */
    public final int f7315b;

    /* renamed from: e, reason: collision with root package name */
    public final GoogleApiClient f7316e;

    /* renamed from: f, reason: collision with root package name */
    public final GoogleApiClient.OnConnectionFailedListener f7317f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ a1 f7318g;

    public z0(a1 a1Var, int i6, GoogleApiClient googleApiClient, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.f7318g = a1Var;
        this.f7315b = i6;
        this.f7316e = googleApiClient;
        this.f7317f = onConnectionFailedListener;
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        "beginFailureResolution for ".concat(String.valueOf(connectionResult));
        this.f7318g.s(connectionResult, this.f7315b);
    }
}
