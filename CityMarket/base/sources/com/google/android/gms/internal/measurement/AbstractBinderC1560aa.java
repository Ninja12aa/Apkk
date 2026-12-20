package com.google.android.gms.internal.measurement;

import W5.C1246k;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import p259q5.C3220u;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.aa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC1560aa extends P4 implements IInterface {
    public AbstractBinderC1560aa() {
        super("com.google.android.gms.phenotype.internal.IGetStorageInfoCallbacks");
    }

    @Override // com.google.android.gms.internal.measurement.P4
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 2) {
            return false;
        }
        Status status = (Status) Q4.a(parcel, Status.CREATOR);
        byte[] bArrCreateByteArray = parcel.createByteArray();
        Q4.d(parcel);
        boolean zT = status.t();
        C1246k c1246k = ((K9) this).f17528e;
        if (!zT) {
            C3220u.b(status, null, c1246k);
            return true;
        }
        try {
            A1 a10 = A1.f17265b;
            int i11 = C1585c1.f17929a;
            C3220u.b(status, C1950xb.A(bArrCreateByteArray, A1.f17266c), c1246k);
            return true;
        } catch (C1603d2 e10) {
            c1246k.c(e10);
            return true;
        }
    }
}
