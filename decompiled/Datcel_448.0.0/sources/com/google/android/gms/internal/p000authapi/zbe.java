package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.internal.AbstractC0576k;
import com.google.android.gms.common.internal.C0573h;
import l5.g;
import m3.C0990d;

/* loaded from: classes.dex */
public final class zbe extends AbstractC0576k {
    private final C0990d zba;

    public zbe(Context context, Looper looper, C0573h c0573h, C0990d c0990d, m mVar, n nVar) {
        super(context, looper, 68, c0573h, mVar, nVar);
        c0990d = c0990d == null ? C0990d.f14252c : c0990d;
        g gVar = new g(3);
        gVar.f14178b = Boolean.FALSE;
        C0990d c0990d2 = C0990d.f14252c;
        c0990d.getClass();
        gVar.f14178b = Boolean.valueOf(c0990d.f14253a);
        gVar.f14179c = c0990d.f14254b;
        gVar.f14179c = zbat.zba();
        this.zba = new C0990d(gVar);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof zbf ? (zbf) queryLocalInterface : new zbf(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final Bundle getGetServiceRequestExtraArgs() {
        C0990d c0990d = this.zba;
        c0990d.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", c0990d.f14253a);
        bundle.putString("log_session_id", c0990d.f14254b);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 12800000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
