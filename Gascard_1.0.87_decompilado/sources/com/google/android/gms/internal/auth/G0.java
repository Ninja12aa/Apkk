package com.google.android.gms.internal.auth;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import n2.AbstractC1481d;
import v2.AbstractC1844f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class G0 extends AbstractC1844f {
    @Override // v2.AbstractC1844f, t2.InterfaceC1708d
    public final void e(String str) {
        Log.w("GoogleAuthSvcClientImpl", "GoogleAuthServiceClientImpl disconnected with reason: ".concat(String.valueOf(str)));
        super.e(str);
    }

    @Override // v2.AbstractC1844f, t2.InterfaceC1708d
    public final int f() {
        return 17895000;
    }

    @Override // v2.AbstractC1844f
    public final IInterface n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.account.data.IGoogleAuthService");
        if (queryLocalInterface instanceof H0) {
            return (H0) queryLocalInterface;
        }
        return new H2.a(iBinder, "com.google.android.gms.auth.account.data.IGoogleAuthService", 7);
    }

    @Override // v2.AbstractC1844f
    public final s2.d[] o() {
        return new s2.d[]{AbstractC1481d.f12157c, AbstractC1481d.f12156b, AbstractC1481d.f12155a};
    }

    @Override // v2.AbstractC1844f
    public final String r() {
        return "com.google.android.gms.auth.account.data.IGoogleAuthService";
    }

    @Override // v2.AbstractC1844f
    public final String s() {
        return "com.google.android.gms.auth.account.authapi.START";
    }

    @Override // v2.AbstractC1844f
    public final boolean t() {
        return true;
    }

    @Override // v2.AbstractC1844f
    public final boolean v() {
        return true;
    }
}
