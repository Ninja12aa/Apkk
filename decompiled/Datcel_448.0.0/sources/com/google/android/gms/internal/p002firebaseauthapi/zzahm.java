package com.google.android.gms.internal.p002firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import o4.AbstractC1032b;

/* loaded from: classes.dex */
public final class zzahm implements Parcelable.Creator<zzahn> {
    @Override // android.os.Parcelable.Creator
    public final zzahn createFromParcel(Parcel parcel) {
        int Y3 = AbstractC1032b.Y(parcel);
        String str = null;
        String str2 = null;
        Long l = null;
        String str3 = null;
        Long l8 = null;
        while (parcel.dataPosition() < Y3) {
            int readInt = parcel.readInt();
            char c3 = (char) readInt;
            if (c3 == 2) {
                str = AbstractC1032b.k(readInt, parcel);
            } else if (c3 == 3) {
                str2 = AbstractC1032b.k(readInt, parcel);
            } else if (c3 == 4) {
                l = AbstractC1032b.Q(readInt, parcel);
            } else if (c3 == 5) {
                str3 = AbstractC1032b.k(readInt, parcel);
            } else if (c3 != 6) {
                AbstractC1032b.W(readInt, parcel);
            } else {
                l8 = AbstractC1032b.Q(readInt, parcel);
            }
        }
        AbstractC1032b.p(Y3, parcel);
        return new zzahn(str, str2, l, str3, l8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzahn[] newArray(int i9) {
        return new zzahn[i9];
    }
}
