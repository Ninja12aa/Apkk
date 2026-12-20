package com.google.android.gms.internal.measurement;

import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Z9 extends P4 implements IInterface {
    public Z9() {
        super("com.google.android.gms.phenotype.internal.IFlagUpdateListener");
    }

    @Override // com.google.android.gms.internal.measurement.P4
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 2) {
            return false;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        Q4.d(parcel);
        M9 m10 = (M9) this;
        m10.f17570e.a(new L9(m10, bArrCreateByteArray));
        return true;
    }
}
