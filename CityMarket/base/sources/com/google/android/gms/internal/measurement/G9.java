package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class G9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        int iS = 0;
        int iS2 = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iS = p291s5.b.s(parcel, i10);
            } else if (c10 != 2) {
                p291s5.b.w(parcel, i10);
            } else {
                iS2 = p291s5.b.s(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new F9(iS, iS2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new F9[i10];
    }
}
