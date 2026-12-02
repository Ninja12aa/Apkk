package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        Parcel parcel2 = null;
        int i6 = 0;
        zan zanVar = null;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            int u6 = u1.a.u(C);
            if (u6 != 1) {
                if (u6 != 2) {
                    if (u6 != 3) {
                        u1.a.L(parcel, C);
                    } else {
                        zanVar = (zan) u1.a.n(parcel, C, zan.CREATOR);
                    }
                } else {
                    parcel2 = u1.a.l(parcel, C);
                }
            } else {
                i6 = u1.a.E(parcel, C);
            }
        }
        u1.a.t(parcel, M);
        return new SafeParcelResponse(i6, parcel2, zanVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new SafeParcelResponse[i6];
    }
}
