package com.google.android.gms.common.api.internal;

import android.os.Handler;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n0 implements BaseGmsClient.ConnectionProgressReportCallbacks, zacs {

    /* renamed from: a, reason: collision with root package name */
    private final Api.Client f7250a;

    /* renamed from: b, reason: collision with root package name */
    private final r1.b f7251b;

    /* renamed from: c, reason: collision with root package name */
    private IAccountAccessor f7252c = null;

    /* renamed from: d, reason: collision with root package name */
    private Set f7253d = null;

    /* renamed from: e, reason: collision with root package name */
    private boolean f7254e = false;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ b f7255f;

    public n0(b bVar, Api.Client client, r1.b bVar2) {
        this.f7255f = bVar;
        this.f7250a = client;
        this.f7251b = bVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        IAccountAccessor iAccountAccessor;
        if (this.f7254e && (iAccountAccessor = this.f7252c) != null) {
            this.f7250a.e(iAccountAccessor, this.f7253d);
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks
    public final void a(ConnectionResult connectionResult) {
        Handler handler;
        handler = this.f7255f.f7133n;
        handler.post(new m0(this, connectionResult));
    }

    @Override // com.google.android.gms.common.api.internal.zacs
    public final void b(ConnectionResult connectionResult) {
        Map map;
        map = this.f7255f.f7129j;
        k0 k0Var = (k0) map.get(this.f7251b);
        if (k0Var != null) {
            k0Var.E(connectionResult);
        }
    }

    @Override // com.google.android.gms.common.api.internal.zacs
    public final void c(IAccountAccessor iAccountAccessor, Set set) {
        if (iAccountAccessor != null && set != null) {
            this.f7252c = iAccountAccessor;
            this.f7253d = set;
            h();
        } else {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            b(new ConnectionResult(4));
        }
    }
}
