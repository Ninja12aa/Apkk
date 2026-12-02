package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class x implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        LocationRequest locationRequest = null;
        ArrayList arrayList = null;
        String str = null;
        String str2 = null;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        long j6 = Long.MAX_VALUE;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            int u6 = u1.a.u(C);
            if (u6 != 1) {
                if (u6 != 5) {
                    switch (u6) {
                        case 8:
                            z6 = u1.a.v(parcel, C);
                            break;
                        case 9:
                            z7 = u1.a.v(parcel, C);
                            break;
                        case 10:
                            str = u1.a.o(parcel, C);
                            break;
                        case 11:
                            z8 = u1.a.v(parcel, C);
                            break;
                        case 12:
                            z9 = u1.a.v(parcel, C);
                            break;
                        case 13:
                            str2 = u1.a.o(parcel, C);
                            break;
                        case 14:
                            j6 = u1.a.H(parcel, C);
                            break;
                        default:
                            u1.a.L(parcel, C);
                            break;
                    }
                } else {
                    arrayList = u1.a.s(parcel, C, ClientIdentity.CREATOR);
                }
            } else {
                locationRequest = (LocationRequest) u1.a.n(parcel, C, LocationRequest.CREATOR);
            }
        }
        u1.a.t(parcel, M);
        return new zzdd(locationRequest, arrayList, z6, z7, str, z8, z9, str2, j6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new zzdd[i6];
    }
}
