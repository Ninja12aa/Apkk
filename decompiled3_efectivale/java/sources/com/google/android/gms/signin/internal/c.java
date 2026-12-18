package com.google.android.gms.signin.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.internal.IAccountAccessor;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class c extends f2.a implements IInterface {
    /* JADX INFO: Access modifiers changed from: package-private */
    public c(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void F0(int i6) {
        Parcel O = O();
        O.writeInt(i6);
        D0(7, O);
    }

    public final void G0(IAccountAccessor iAccountAccessor, int i6, boolean z6) {
        Parcel O = O();
        f2.c.e(O, iAccountAccessor);
        O.writeInt(i6);
        f2.c.c(O, z6);
        D0(9, O);
    }

    public final void H0(zai zaiVar, zae zaeVar) {
        Parcel O = O();
        f2.c.d(O, zaiVar);
        f2.c.e(O, zaeVar);
        D0(12, O);
    }
}
