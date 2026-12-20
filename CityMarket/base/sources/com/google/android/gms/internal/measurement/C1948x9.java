package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1948x9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        String strG = null;
        byte[] bArrB = null;
        byte[][] bArrC = null;
        byte[][] bArrC2 = null;
        byte[][] bArrC3 = null;
        byte[][] bArrC4 = null;
        int[] iArrD = null;
        byte[][] bArrC5 = null;
        int[] iArrD2 = null;
        byte[][] bArrC6 = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strG = p291s5.b.g(parcel, i10);
                    break;
                case 3:
                    bArrB = p291s5.b.b(parcel, i10);
                    break;
                case 4:
                    bArrC = p291s5.b.c(parcel, i10);
                    break;
                case 5:
                    bArrC2 = p291s5.b.c(parcel, i10);
                    break;
                case 6:
                    bArrC3 = p291s5.b.c(parcel, i10);
                    break;
                case 7:
                    bArrC4 = p291s5.b.c(parcel, i10);
                    break;
                case '\b':
                    iArrD = p291s5.b.d(parcel, i10);
                    break;
                case '\t':
                    bArrC5 = p291s5.b.c(parcel, i10);
                    break;
                case '\n':
                    iArrD2 = p291s5.b.d(parcel, i10);
                    break;
                case 11:
                    bArrC6 = p291s5.b.c(parcel, i10);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new C1931w9(strG, bArrB, bArrC, bArrC2, bArrC3, bArrC4, iArrD, bArrC5, iArrD2, bArrC6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1931w9[i10];
    }
}
