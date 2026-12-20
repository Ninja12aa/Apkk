package com.google.android.gms.internal.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import p275r5.C3235d;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        long jT = Long.MAX_VALUE;
        LocationRequest locationRequest = null;
        ArrayList arrayListK = null;
        String strG = null;
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        boolean zM4 = false;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                locationRequest = (LocationRequest) b.f(parcel, i10, LocationRequest.CREATOR);
            } else if (c10 == 5) {
                arrayListK = b.k(parcel, i10, C3235d.CREATOR);
            } else if (c10 == '\b') {
                zM = b.m(parcel, i10);
            } else if (c10 != '\t') {
                switch (c10) {
                    case 11:
                        zM3 = b.m(parcel, i10);
                        break;
                    case '\f':
                        zM4 = b.m(parcel, i10);
                        break;
                    case '\r':
                        strG = b.g(parcel, i10);
                        break;
                    case 14:
                        jT = b.t(parcel, i10);
                        break;
                    default:
                        b.w(parcel, i10);
                        break;
                }
            } else {
                zM2 = b.m(parcel, i10);
            }
        }
        b.l(parcel, iX);
        return new X(locationRequest, arrayListK, zM, zM2, zM3, zM4, strG, jT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new X[i10];
    }
}
