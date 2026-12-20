package com.google.android.gms.internal.identity;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class a0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        X x10 = null;
        IBinder iBinderR = null;
        IBinder iBinderR2 = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderR3 = null;
        String strG = null;
        int iS = 1;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iS = b.s(parcel, i10);
                    break;
                case 2:
                    x10 = (X) b.f(parcel, i10, X.CREATOR);
                    break;
                case 3:
                    iBinderR = b.r(parcel, i10);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) b.f(parcel, i10, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderR2 = b.r(parcel, i10);
                    break;
                case 6:
                    iBinderR3 = b.r(parcel, i10);
                    break;
                case 7:
                default:
                    b.w(parcel, i10);
                    break;
                case '\b':
                    strG = b.g(parcel, i10);
                    break;
            }
        }
        b.l(parcel, iX);
        return new Z(iS, x10, iBinderR, iBinderR2, pendingIntent, iBinderR3, strG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new Z[i10];
    }
}
