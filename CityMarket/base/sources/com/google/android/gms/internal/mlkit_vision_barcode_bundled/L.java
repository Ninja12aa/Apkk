package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class L implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        String strG5 = null;
        String strG6 = null;
        String strG7 = null;
        String strG8 = null;
        String strG9 = null;
        String strG10 = null;
        String strG11 = null;
        String strG12 = null;
        String strG13 = null;
        String strG14 = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    strG = p291s5.b.g(parcel, i10);
                    break;
                case 2:
                    strG2 = p291s5.b.g(parcel, i10);
                    break;
                case 3:
                    strG3 = p291s5.b.g(parcel, i10);
                    break;
                case 4:
                    strG4 = p291s5.b.g(parcel, i10);
                    break;
                case 5:
                    strG5 = p291s5.b.g(parcel, i10);
                    break;
                case 6:
                    strG6 = p291s5.b.g(parcel, i10);
                    break;
                case 7:
                    strG7 = p291s5.b.g(parcel, i10);
                    break;
                case '\b':
                    strG8 = p291s5.b.g(parcel, i10);
                    break;
                case '\t':
                    strG9 = p291s5.b.g(parcel, i10);
                    break;
                case '\n':
                    strG10 = p291s5.b.g(parcel, i10);
                    break;
                case 11:
                    strG11 = p291s5.b.g(parcel, i10);
                    break;
                case '\f':
                    strG12 = p291s5.b.g(parcel, i10);
                    break;
                case '\r':
                    strG13 = p291s5.b.g(parcel, i10);
                    break;
                case 14:
                    strG14 = p291s5.b.g(parcel, i10);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new r(strG, strG2, strG3, strG4, strG5, strG6, strG7, strG8, strG9, strG10, strG11, strG12, strG13, strG14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new r[i10];
    }
}
