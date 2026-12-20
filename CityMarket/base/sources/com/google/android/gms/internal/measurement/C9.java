package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        boolean zM = false;
        String strG = null;
        String strG2 = null;
        C1982z9 c1982z9 = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                strG = p291s5.b.g(parcel, i10);
            } else if (c10 == 3) {
                strG2 = p291s5.b.g(parcel, i10);
            } else if (c10 == 4) {
                c1982z9 = (C1982z9) p291s5.b.f(parcel, i10, C1982z9.CREATOR);
            } else if (c10 != 5) {
                p291s5.b.w(parcel, i10);
            } else {
                zM = p291s5.b.m(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new B9(strG, strG2, c1982z9, zM);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new B9[i10];
    }
}
