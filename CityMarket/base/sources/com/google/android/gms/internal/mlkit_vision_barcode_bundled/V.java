package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class V implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        float fP = 0.0f;
        byte[] bArrB = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                zM = p291s5.b.m(parcel, i10);
            } else if (c10 == 2) {
                bArrB = p291s5.b.b(parcel, i10);
            } else if (c10 == 3) {
                zM2 = p291s5.b.m(parcel, i10);
            } else if (c10 == 4) {
                fP = p291s5.b.p(parcel, i10);
            } else if (c10 != 5) {
                p291s5.b.w(parcel, i10);
            } else {
                zM3 = p291s5.b.m(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new U(zM, bArrB, zM2, fP, zM3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new U[i10];
    }
}
