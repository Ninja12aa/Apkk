package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzyj implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        String strG = null;
        String strG2 = null;
        int iS = 0;
        String strG3 = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iS = b.s(parcel, i10);
            } else if (c10 == 2) {
                strG = b.g(parcel, i10);
            } else if (c10 == 3) {
                strG3 = b.g(parcel, i10);
            } else if (c10 != 4) {
                b.w(parcel, i10);
            } else {
                strG2 = b.g(parcel, i10);
            }
        }
        b.l(parcel, iX);
        return new zzxu(iS, strG, strG3, strG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzxu[i10];
    }
}
