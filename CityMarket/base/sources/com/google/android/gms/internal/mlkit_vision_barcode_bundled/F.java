package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class F implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        boolean zM = false;
        W w10 = null;
        Y y10 = null;
        boolean zM2 = false;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                w10 = (W) p291s5.b.f(parcel, i10, W.CREATOR);
            } else if (c10 == 2) {
                y10 = (Y) p291s5.b.f(parcel, i10, Y.CREATOR);
            } else if (c10 == 3) {
                zM = p291s5.b.m(parcel, i10);
            } else if (c10 != 4) {
                p291s5.b.w(parcel, i10);
            } else {
                zM2 = p291s5.b.m(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new E(w10, y10, zM, zM2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new E[i10];
    }
}
