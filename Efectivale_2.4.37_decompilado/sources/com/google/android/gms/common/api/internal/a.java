package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a extends BasePendingResult implements BaseImplementation$ResultHolder {

    /* renamed from: p, reason: collision with root package name */
    private final Api.b f7112p;

    /* renamed from: q, reason: collision with root package name */
    private final Api f7113q;

    /* JADX INFO: Access modifiers changed from: protected */
    public a(Api api, GoogleApiClient googleApiClient) {
        super((GoogleApiClient) t1.e.n(googleApiClient, "GoogleApiClient must not be null"));
        t1.e.n(api, "Api must not be null");
        this.f7112p = api.b();
        this.f7113q = api;
    }

    private void v(RemoteException remoteException) {
        a(new Status(8, remoteException.getLocalizedMessage(), (PendingIntent) null));
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation$ResultHolder
    public final void a(Status status) {
        t1.e.b(!status.x0(), "Failed result must not be success");
        Result e6 = e(status);
        i(e6);
        t(e6);
    }

    protected abstract void q(Api.AnyClient anyClient);

    public final Api r() {
        return this.f7113q;
    }

    public final Api.b s() {
        return this.f7112p;
    }

    public final void u(Api.AnyClient anyClient) {
        try {
            q(anyClient);
        } catch (DeadObjectException e6) {
            v(e6);
            throw e6;
        } catch (RemoteException e7) {
            v(e7);
        }
    }

    protected void t(Result result) {
    }
}
