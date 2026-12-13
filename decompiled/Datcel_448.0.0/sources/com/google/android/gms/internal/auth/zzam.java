package com.google.android.gms.internal.auth;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.internal.AbstractC0576k;
import com.google.android.gms.common.internal.C0573h;
import k3.AbstractC0911f;
import l3.d;
import l3.e;
import l3.f;
import u3.C1285d;

/* loaded from: classes.dex */
public final class zzam extends AbstractC0576k {
    public zzam(Context context, Looper looper, C0573h c0573h, m mVar, n nVar) {
        super(context, looper, 120, c0573h, mVar, nVar);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final IInterface createServiceInterface(IBinder iBinder) {
        int i9 = e.f14035a;
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.account.IWorkAccountService");
        return queryLocalInterface instanceof f ? (f) queryLocalInterface : new d(iBinder, "com.google.android.gms.auth.account.IWorkAccountService");
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final C1285d[] getApiFeatures() {
        return new C1285d[]{AbstractC0911f.f13685d};
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.account.IWorkAccountService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.account.workaccount.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final boolean usesClientTelemetry() {
        return true;
    }
}
