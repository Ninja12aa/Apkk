package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        int i6 = 1;
        int i7 = 1;
        long j6 = -1;
        long j7 = -1;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            int u6 = u1.a.u(C);
            if (u6 != 1) {
                if (u6 != 2) {
                    if (u6 != 3) {
                        if (u6 != 4) {
                            u1.a.L(parcel, C);
                        } else {
                            j7 = u1.a.H(parcel, C);
                        }
                    } else {
                        j6 = u1.a.H(parcel, C);
                    }
                } else {
                    i7 = u1.a.E(parcel, C);
                }
            } else {
                i6 = u1.a.E(parcel, C);
            }
        }
        u1.a.t(parcel, M);
        return new zzac(i6, i7, j6, j7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new zzac[i6];
    }
}
