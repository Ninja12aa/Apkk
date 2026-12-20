package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1880t9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        long jT = 0;
        String strG = null;
        String strG2 = null;
        C1830q9[] c1830q9Arr = null;
        byte[] bArrB = null;
        boolean zM = false;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strG = p291s5.b.g(parcel, i10);
                    break;
                case 3:
                    strG2 = p291s5.b.g(parcel, i10);
                    break;
                case 4:
                    c1830q9Arr = (C1830q9[]) p291s5.b.j(parcel, i10, C1830q9.CREATOR);
                    break;
                case 5:
                    zM = p291s5.b.m(parcel, i10);
                    break;
                case 6:
                    bArrB = p291s5.b.b(parcel, i10);
                    break;
                case 7:
                    jT = p291s5.b.t(parcel, i10);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new C1863s9(strG, strG2, c1830q9Arr, zM, bArrB, jT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1863s9[i10];
    }
}
