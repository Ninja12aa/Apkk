package com.google.android.gms.internal.auth;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.common.api.internal.InterfaceC0547f;
import com.google.android.gms.common.api.internal.InterfaceC0556o;
import com.google.android.gms.common.internal.AbstractC0576k;
import com.google.android.gms.common.internal.C0573h;
import m3.AbstractC0988b;
import m3.C0989c;

/* loaded from: classes.dex */
public final class zzbe extends AbstractC0576k {
    private final Bundle zze;

    public zzbe(Context context, Looper looper, C0573h c0573h, C0989c c0989c, InterfaceC0547f interfaceC0547f, InterfaceC0556o interfaceC0556o) {
        super(context, looper, 16, c0573h, interfaceC0547f, interfaceC0556o);
        this.zze = c0989c == null ? new Bundle() : new Bundle(c0989c.f14251a);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.internal.IAuthService");
        return queryLocalInterface instanceof zzbh ? (zzbh) queryLocalInterface : new zzbh(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final Bundle getGetServiceRequestExtraArgs() {
        return this.zze;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.internal.IAuthService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f, com.google.android.gms.common.api.g
    public final boolean requiresSignIn() {
        C0573h clientSettings = getClientSettings();
        clientSettings.getClass();
        if (TextUtils.isEmpty(null)) {
            return false;
        }
        if (clientSettings.f10150c.get(AbstractC0988b.f14249a) == null) {
            return !clientSettings.f10148a.isEmpty();
        }
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final boolean usesClientTelemetry() {
        return true;
    }
}
