package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        boolean z6 = false;
        int i6 = 0;
        String str = null;
        int i7 = 0;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            int u6 = u1.a.u(C);
            if (u6 != 1) {
                if (u6 != 2) {
                    if (u6 != 3) {
                        if (u6 != 4) {
                            u1.a.L(parcel, C);
                        } else {
                            i6 = u1.a.E(parcel, C);
                        }
                    } else {
                        i7 = u1.a.E(parcel, C);
                    }
                } else {
                    str = u1.a.o(parcel, C);
                }
            } else {
                z6 = u1.a.v(parcel, C);
            }
        }
        u1.a.t(parcel, M);
        return new zzq(z6, str, i7, i6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new zzq[i6];
    }
}
