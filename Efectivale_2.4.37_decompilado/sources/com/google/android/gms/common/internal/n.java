package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n extends t1.u {

    /* renamed from: b, reason: collision with root package name */
    private BaseGmsClient f7452b;

    /* renamed from: e, reason: collision with root package name */
    private final int f7453e;

    public n(BaseGmsClient baseGmsClient, int i6) {
        this.f7452b = baseGmsClient;
        this.f7453e = i6;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void E(int i6, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void R(int i6, IBinder iBinder, Bundle bundle) {
        t1.e.n(this.f7452b, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f7452b.S(i6, iBinder, bundle, this.f7453e);
        this.f7452b = null;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void v0(int i6, IBinder iBinder, zzk zzkVar) {
        BaseGmsClient baseGmsClient = this.f7452b;
        t1.e.n(baseGmsClient, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        t1.e.m(zzkVar);
        BaseGmsClient.h0(baseGmsClient, zzkVar);
        R(i6, iBinder, zzkVar.f7492b);
    }
}
