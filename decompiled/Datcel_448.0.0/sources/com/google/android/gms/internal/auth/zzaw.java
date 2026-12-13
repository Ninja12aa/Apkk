package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import o4.AbstractC1032b;

/* loaded from: classes.dex */
public final class zzaw implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int Y3 = AbstractC1032b.Y(parcel);
        int i9 = 0;
        String str = null;
        int i10 = 0;
        while (parcel.dataPosition() < Y3) {
            int readInt = parcel.readInt();
            char c3 = (char) readInt;
            if (c3 == 1) {
                i9 = AbstractC1032b.N(readInt, parcel);
            } else if (c3 == 2) {
                str = AbstractC1032b.k(readInt, parcel);
            } else if (c3 != 3) {
                AbstractC1032b.W(readInt, parcel);
            } else {
                i10 = AbstractC1032b.N(readInt, parcel);
            }
        }
        AbstractC1032b.p(Y3, parcel);
        return new zzav(i9, str, i10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i9) {
        return new zzav[i9];
    }
}
