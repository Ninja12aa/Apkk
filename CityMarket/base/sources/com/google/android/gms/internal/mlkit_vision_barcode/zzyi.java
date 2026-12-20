package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzyi implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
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
                    strG = b.g(parcel, i10);
                    break;
                case 2:
                    strG2 = b.g(parcel, i10);
                    break;
                case 3:
                    strG3 = b.g(parcel, i10);
                    break;
                case 4:
                    strG4 = b.g(parcel, i10);
                    break;
                case 5:
                    strG5 = b.g(parcel, i10);
                    break;
                case 6:
                    strG6 = b.g(parcel, i10);
                    break;
                case 7:
                    strG7 = b.g(parcel, i10);
                    break;
                case '\b':
                    strG8 = b.g(parcel, i10);
                    break;
                case '\t':
                    strG9 = b.g(parcel, i10);
                    break;
                case '\n':
                    strG10 = b.g(parcel, i10);
                    break;
                case 11:
                    strG11 = b.g(parcel, i10);
                    break;
                case '\f':
                    strG12 = b.g(parcel, i10);
                    break;
                case '\r':
                    strG13 = b.g(parcel, i10);
                    break;
                case 14:
                    strG14 = b.g(parcel, i10);
                    break;
                default:
                    b.w(parcel, i10);
                    break;
            }
        }
        b.l(parcel, iX);
        return new zzxt(strG, strG2, strG3, strG4, strG5, strG6, strG7, strG8, strG9, strG10, strG11, strG12, strG13, strG14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzxt[i10];
    }
}
