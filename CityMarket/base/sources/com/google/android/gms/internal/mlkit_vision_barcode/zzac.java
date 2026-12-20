package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzac implements Parcelable.Creator {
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
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strG = b.g(parcel, i10);
                    break;
                case 3:
                    strG2 = b.g(parcel, i10);
                    break;
                case 4:
                    strG3 = b.g(parcel, i10);
                    break;
                case 5:
                    strG4 = b.g(parcel, i10);
                    break;
                case 6:
                    strG5 = b.g(parcel, i10);
                    break;
                case 7:
                    strG6 = b.g(parcel, i10);
                    break;
                case '\b':
                    strG7 = b.g(parcel, i10);
                    break;
                default:
                    b.w(parcel, i10);
                    break;
            }
        }
        b.l(parcel, iX);
        return new zzp(strG, strG2, strG3, strG4, strG5, strG6, strG7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzp[i10];
    }
}
