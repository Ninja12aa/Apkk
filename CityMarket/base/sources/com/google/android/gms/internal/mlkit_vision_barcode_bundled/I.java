package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class I implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        String strG = null;
        int iS = 0;
        int iS2 = 0;
        int iS3 = 0;
        int iS4 = 0;
        int iS5 = 0;
        int iS6 = 0;
        boolean zM = false;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iS = p291s5.b.s(parcel, i10);
                    break;
                case 2:
                    iS2 = p291s5.b.s(parcel, i10);
                    break;
                case 3:
                    iS3 = p291s5.b.s(parcel, i10);
                    break;
                case 4:
                    iS4 = p291s5.b.s(parcel, i10);
                    break;
                case 5:
                    iS5 = p291s5.b.s(parcel, i10);
                    break;
                case 6:
                    iS6 = p291s5.b.s(parcel, i10);
                    break;
                case 7:
                    zM = p291s5.b.m(parcel, i10);
                    break;
                case '\b':
                    strG = p291s5.b.g(parcel, i10);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new C2300o(iS, iS2, iS3, iS4, iS5, iS6, zM, strG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2300o[i10];
    }
}
