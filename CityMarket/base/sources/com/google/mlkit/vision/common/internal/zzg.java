package com.google.mlkit.vision.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzg implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        int iS = 0;
        int iS2 = 0;
        int iS3 = 0;
        int iS4 = 0;
        long jT = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iS = b.s(parcel, i10);
            } else if (c10 == 2) {
                iS2 = b.s(parcel, i10);
            } else if (c10 == 3) {
                iS3 = b.s(parcel, i10);
            } else if (c10 == 4) {
                jT = b.t(parcel, i10);
            } else if (c10 != 5) {
                b.w(parcel, i10);
            } else {
                iS4 = b.s(parcel, i10);
            }
        }
        b.l(parcel, iX);
        return new VisionImageMetadataParcel(iS, iS2, iS3, jT, iS4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new VisionImageMetadataParcel[i10];
    }
}
