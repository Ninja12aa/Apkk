package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class X implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        int iS = 0;
        boolean zM = false;
        while (true) {
            float[] fArr = null;
            while (true) {
                if (parcel.dataPosition() >= iX) {
                    p291s5.b.l(parcel, iX);
                    return new W(fArr, iS, zM);
                }
                int i10 = parcel.readInt();
                char c10 = (char) i10;
                if (c10 == 1) {
                    int iV = p291s5.b.v(parcel, i10);
                    int iDataPosition = parcel.dataPosition();
                    if (iV == 0) {
                        break;
                    }
                    float[] fArrCreateFloatArray = parcel.createFloatArray();
                    parcel.setDataPosition(iDataPosition + iV);
                    fArr = fArrCreateFloatArray;
                } else if (c10 == 2) {
                    iS = p291s5.b.s(parcel, i10);
                } else if (c10 != 3) {
                    p291s5.b.w(parcel, i10);
                } else {
                    zM = p291s5.b.m(parcel, i10);
                }
            }
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new W[i10];
    }
}
