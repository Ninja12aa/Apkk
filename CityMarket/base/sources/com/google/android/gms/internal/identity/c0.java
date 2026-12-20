package com.google.android.gms.internal.identity;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        int iS = -1;
        int iS2 = 0;
        short s10 = 0;
        int iS3 = 0;
        long jT = 0;
        float fP = 0.0f;
        double dO = 0.0d;
        double dO2 = 0.0d;
        String strG = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    strG = b.g(parcel, i10);
                    break;
                case 2:
                    jT = b.t(parcel, i10);
                    break;
                case 3:
                    b.y(parcel, i10, 4);
                    s10 = (short) parcel.readInt();
                    break;
                case 4:
                    dO = b.o(parcel, i10);
                    break;
                case 5:
                    dO2 = b.o(parcel, i10);
                    break;
                case 6:
                    fP = b.p(parcel, i10);
                    break;
                case 7:
                    iS2 = b.s(parcel, i10);
                    break;
                case '\b':
                    iS3 = b.s(parcel, i10);
                    break;
                case '\t':
                    iS = b.s(parcel, i10);
                    break;
                default:
                    b.w(parcel, i10);
                    break;
            }
        }
        b.l(parcel, iX);
        return new b0(strG, iS2, s10, dO, dO2, fP, jT, iS3, iS);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new b0[i10];
    }
}
