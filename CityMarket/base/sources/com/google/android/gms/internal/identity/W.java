package com.google.android.gms.internal.identity;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class W implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        IBinder iBinderR = null;
        IBinder iBinderR2 = null;
        PendingIntent pendingIntent = null;
        String strG = null;
        int iS = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iS = b.s(parcel, i10);
            } else if (c10 == 2) {
                iBinderR = b.r(parcel, i10);
            } else if (c10 == 3) {
                iBinderR2 = b.r(parcel, i10);
            } else if (c10 == 4) {
                pendingIntent = (PendingIntent) b.f(parcel, i10, PendingIntent.CREATOR);
            } else if (c10 != 6) {
                b.w(parcel, i10);
            } else {
                strG = b.g(parcel, i10);
            }
        }
        b.l(parcel, iX);
        return new V(iS, iBinderR, iBinderR2, pendingIntent, strG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new V[i10];
    }
}
