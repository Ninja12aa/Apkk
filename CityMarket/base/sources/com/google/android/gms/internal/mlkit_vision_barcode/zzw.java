package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzw implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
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
                case 2:
                    iS = b.s(parcel, i10);
                    break;
                case 3:
                    iS2 = b.s(parcel, i10);
                    break;
                case 4:
                    iS3 = b.s(parcel, i10);
                    break;
                case 5:
                    iS4 = b.s(parcel, i10);
                    break;
                case 6:
                    iS5 = b.s(parcel, i10);
                    break;
                case 7:
                    iS6 = b.s(parcel, i10);
                    break;
                case '\b':
                    zM = b.m(parcel, i10);
                    break;
                case '\t':
                    strG = b.g(parcel, i10);
                    break;
                default:
                    b.w(parcel, i10);
                    break;
            }
        }
        b.l(parcel, iX);
        return new zzj(iS, iS2, iS3, iS4, iS5, iS6, zM, strG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzj[i10];
    }
}
