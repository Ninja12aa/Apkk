package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.location.zzd;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        long j6 = Long.MAX_VALUE;
        int i6 = 0;
        boolean z6 = false;
        String str = null;
        zzd zzdVar = null;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            int u6 = u1.a.u(C);
            if (u6 != 1) {
                if (u6 != 2) {
                    if (u6 != 3) {
                        if (u6 != 4) {
                            if (u6 != 5) {
                                u1.a.L(parcel, C);
                            } else {
                                zzdVar = (zzd) u1.a.n(parcel, C, zzd.CREATOR);
                            }
                        } else {
                            str = u1.a.o(parcel, C);
                        }
                    } else {
                        z6 = u1.a.v(parcel, C);
                    }
                } else {
                    i6 = u1.a.E(parcel, C);
                }
            } else {
                j6 = u1.a.H(parcel, C);
            }
        }
        u1.a.t(parcel, M);
        return new LastLocationRequest(j6, i6, z6, str, zzdVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new LastLocationRequest[i6];
    }
}
