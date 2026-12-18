package r1;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.zau;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class w implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {

    /* renamed from: b, reason: collision with root package name */
    public final Api f14513b;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f14514e;

    /* renamed from: f, reason: collision with root package name */
    private zau f14515f;

    public w(Api api, boolean z6) {
        this.f14513b = api;
        this.f14514e = z6;
    }

    private final zau b() {
        t1.e.n(this.f14515f, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        return this.f14515f;
    }

    public final void a(zau zauVar) {
        this.f14515f = zauVar;
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        b().onConnected(bundle);
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        b().O(connectionResult, this.f14513b, this.f14514e);
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int i6) {
        b().onConnectionSuspended(i6);
    }
}
