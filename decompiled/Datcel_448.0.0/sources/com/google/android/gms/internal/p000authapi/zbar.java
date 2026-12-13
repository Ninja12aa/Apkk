package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.internal.InterfaceC0547f;
import com.google.android.gms.common.api.internal.InterfaceC0556o;
import com.google.android.gms.common.internal.AbstractC0576k;
import com.google.android.gms.common.internal.C0573h;
import o3.t;
import u3.C1285d;

/* loaded from: classes.dex */
public final class zbar extends AbstractC0576k {
    private final Bundle zba;

    public zbar(Context context, Looper looper, t tVar, C0573h c0573h, InterfaceC0547f interfaceC0547f, InterfaceC0556o interfaceC0556o) {
        super(context, looper, 212, c0573h, interfaceC0547f, interfaceC0556o);
        this.zba = new Bundle();
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        return queryLocalInterface instanceof zbw ? (zbw) queryLocalInterface : new zbw(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final C1285d[] getApiFeatures() {
        return zbas.zbi;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final Bundle getGetServiceRequestExtraArgs() {
        return this.zba;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 17895000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final boolean getUseDynamicLookup() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final boolean usesClientTelemetry() {
        return true;
    }
}
