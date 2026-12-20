package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1846r9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        C1982z9[] c1982z9Arr = null;
        int iS = 0;
        String[] strArrH = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                iS = p291s5.b.s(parcel, i10);
            } else if (c10 == 3) {
                c1982z9Arr = (C1982z9[]) p291s5.b.j(parcel, i10, C1982z9.CREATOR);
            } else if (c10 != 4) {
                p291s5.b.w(parcel, i10);
            } else {
                strArrH = p291s5.b.h(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new C1830q9(iS, c1982z9Arr, strArrH);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1830q9[i10];
    }
}
