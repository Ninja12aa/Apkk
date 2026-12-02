package r1;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.zau;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class w implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {

    /* renamed from: b, reason: collision with root package name */
    public final Api f14516b;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f14517e;

    /* renamed from: f, reason: collision with root package name */
    private zau f14518f;

    public w(Api api, boolean z6) {
        this.f14516b = api;
        this.f14517e = z6;
    }

    private final zau b() {
        t1.e.n(this.f14518f, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        return this.f14518f;
    }

    public final void a(zau zauVar) {
        this.f14518f = zauVar;
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        b().onConnected(bundle);
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        b().O(connectionResult, this.f14516b, this.f14517e);
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int i6) {
        b().onConnectionSuspended(i6);
    }
}
