package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class X2 extends R2.a implements Y2 {
    public X2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver", 5);
    }

    @Override // com.google.android.gms.internal.measurement.Y2
    public final void n(Bundle bundle) {
        Parcel K5 = K();
        L2.b(K5, bundle);
        M(K5, 1);
    }
}
