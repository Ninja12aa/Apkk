package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class R4 extends O4 implements T4 {
    public R4(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.T4
    public final Bundle a1(Bundle bundle) {
        Parcel parcelM3 = M3();
        Q4.b(parcelM3, bundle);
        Parcel parcelL = l(1, parcelM3);
        Bundle bundle2 = (Bundle) Q4.a(parcelL, Bundle.CREATOR);
        parcelL.recycle();
        return bundle2;
    }
}
