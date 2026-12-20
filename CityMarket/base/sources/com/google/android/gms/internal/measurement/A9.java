package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class A9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        boolean zM = false;
        int iS = 0;
        int iS2 = 0;
        int iS3 = 0;
        String strG = null;
        String strG2 = null;
        byte[] bArrB = null;
        double dO = 0.0d;
        long jT = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strG = p291s5.b.g(parcel, i10);
                    break;
                case 3:
                    jT = p291s5.b.t(parcel, i10);
                    break;
                case 4:
                    zM = p291s5.b.m(parcel, i10);
                    break;
                case 5:
                    dO = p291s5.b.o(parcel, i10);
                    break;
                case 6:
                    strG2 = p291s5.b.g(parcel, i10);
                    break;
                case 7:
                    bArrB = p291s5.b.b(parcel, i10);
                    break;
                case '\b':
                    iS = p291s5.b.s(parcel, i10);
                    break;
                case '\t':
                    iS2 = p291s5.b.s(parcel, i10);
                    break;
                case '\n':
                    iS3 = p291s5.b.s(parcel, i10);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new C1982z9(strG, jT, zM, dO, strG2, bArrB, iS, iS2, iS3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1982z9[i10];
    }
}
