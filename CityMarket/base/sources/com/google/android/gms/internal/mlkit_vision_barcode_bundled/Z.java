package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        while (true) {
            float[] fArr = null;
            while (true) {
                if (parcel.dataPosition() >= iX) {
                    p291s5.b.l(parcel, iX);
                    return new Y(fArr);
                }
                int i10 = parcel.readInt();
                if (((char) i10) != 1) {
                    p291s5.b.w(parcel, i10);
                } else {
                    int iV = p291s5.b.v(parcel, i10);
                    int iDataPosition = parcel.dataPosition();
                    if (iV == 0) {
                        break;
                    }
                    float[] fArrCreateFloatArray = parcel.createFloatArray();
                    parcel.setDataPosition(iDataPosition + iV);
                    fArr = fArrCreateFloatArray;
                }
            }
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new Y[i10];
    }
}
