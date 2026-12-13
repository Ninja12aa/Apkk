package com.google.android.gms.internal.auth;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import o4.AbstractC1032b;

/* loaded from: classes.dex */
public final class zzbc implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int Y3 = AbstractC1032b.Y(parcel);
        String str = null;
        int i9 = 0;
        PendingIntent pendingIntent = null;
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
                pendingIntent = (PendingIntent) AbstractC1032b.j(parcel, readInt, PendingIntent.CREATOR);
            }
        }
        AbstractC1032b.p(Y3, parcel);
        return new zzbb(i9, str, pendingIntent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i9) {
        return new zzbb[i9];
    }
}
