package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class p extends i {

    /* renamed from: g, reason: collision with root package name */
    public final IBinder f7456g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ BaseGmsClient f7457h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(BaseGmsClient baseGmsClient, int i6, IBinder iBinder, Bundle bundle) {
        super(baseGmsClient, i6, bundle);
        this.f7457h = baseGmsClient;
        this.f7456g = iBinder;
    }

    @Override // com.google.android.gms.common.internal.i
    protected final void f(ConnectionResult connectionResult) {
        if (this.f7457h.f7389v != null) {
            this.f7457h.f7389v.onConnectionFailed(connectionResult);
        }
        this.f7457h.Q(connectionResult);
    }

    @Override // com.google.android.gms.common.internal.i
    protected final boolean g() {
        BaseGmsClient.BaseConnectionCallbacks baseConnectionCallbacks;
        BaseGmsClient.BaseConnectionCallbacks baseConnectionCallbacks2;
        try {
            IBinder iBinder = this.f7456g;
            t1.e.m(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            if (!this.f7457h.J().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + this.f7457h.J() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface x6 = this.f7457h.x(this.f7456g);
            if (x6 != null && (BaseGmsClient.l0(this.f7457h, 2, 4, x6) || BaseGmsClient.l0(this.f7457h, 3, 4, x6))) {
                this.f7457h.f7393z = null;
                BaseGmsClient baseGmsClient = this.f7457h;
                Bundle C = baseGmsClient.C();
                baseConnectionCallbacks = baseGmsClient.f7388u;
                if (baseConnectionCallbacks != null) {
                    baseConnectionCallbacks2 = this.f7457h.f7388u;
                    baseConnectionCallbacks2.onConnected(C);
                    return true;
                }
                return true;
            }
            return false;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
