package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC1792o5 extends P4 implements InterfaceC1809p5 {
    public AbstractBinderC1792o5() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.P4
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) Q4.a(parcel, Bundle.CREATOR);
        Q4.d(parcel);
        ((BinderC1707j5) this).s(bundle);
        parcel2.writeNoException();
        return true;
    }
}
