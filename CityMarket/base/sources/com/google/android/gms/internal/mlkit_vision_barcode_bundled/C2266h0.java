package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2266h0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        long jT = 0;
        int iS = 0;
        int iS2 = 0;
        int iS3 = 0;
        int iS4 = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iS = p291s5.b.s(parcel, i10);
            } else if (c10 == 2) {
                iS2 = p291s5.b.s(parcel, i10);
            } else if (c10 == 3) {
                iS3 = p291s5.b.s(parcel, i10);
            } else if (c10 == 4) {
                iS4 = p291s5.b.s(parcel, i10);
            } else if (c10 != 5) {
                p291s5.b.w(parcel, i10);
            } else {
                jT = p291s5.b.t(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new C2261g0(iS, iS2, iS3, iS4, jT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2261g0[i10];
    }
}
