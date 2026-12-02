package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        int i6 = 1000;
        int i7 = 1;
        int i8 = 1;
        long j6 = 0;
        zzac[] zzacVarArr = null;
        boolean z6 = false;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 1:
                    i7 = u1.a.E(parcel, C);
                    break;
                case 2:
                    i8 = u1.a.E(parcel, C);
                    break;
                case 3:
                    j6 = u1.a.H(parcel, C);
                    break;
                case 4:
                    i6 = u1.a.E(parcel, C);
                    break;
                case 5:
                    zzacVarArr = (zzac[]) u1.a.r(parcel, C, zzac.CREATOR);
                    break;
                case 6:
                    z6 = u1.a.v(parcel, C);
                    break;
                default:
                    u1.a.L(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new LocationAvailability(i6, i7, i8, j6, zzacVarArr, z6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new LocationAvailability[i6];
    }
}
