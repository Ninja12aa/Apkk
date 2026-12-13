package com.google.android.gms.internal.auth;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.internal.InterfaceC0547f;
import com.google.android.gms.common.api.internal.InterfaceC0556o;
import com.google.android.gms.common.internal.AbstractC0576k;
import com.google.android.gms.common.internal.C0573h;
import k3.AbstractC0911f;
import u3.C1285d;

/* loaded from: classes.dex */
final class zzi extends AbstractC0576k {
    public zzi(Context context, Looper looper, C0573h c0573h, InterfaceC0547f interfaceC0547f, InterfaceC0556o interfaceC0556o) {
        super(context, looper, 224, c0573h, interfaceC0547f, interfaceC0556o);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.account.data.IGoogleAuthService");
        return queryLocalInterface instanceof zzp ? (zzp) queryLocalInterface : new zzp(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f, com.google.android.gms.common.api.g
    public final void disconnect(String str) {
        Log.w("GoogleAuthSvcClientImpl", "GoogleAuthServiceClientImpl disconnected with reason: ".concat(String.valueOf(str)));
        super.disconnect(str);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final C1285d[] getApiFeatures() {
        return new C1285d[]{AbstractC0911f.f13684c, AbstractC0911f.f13683b, AbstractC0911f.f13682a};
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 17895000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.account.data.IGoogleAuthService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.account.authapi.START";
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
