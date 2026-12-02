package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        float f6 = 0.0f;
        int i6 = 0;
        int i7 = 0;
        boolean z6 = false;
        StampStyle stampStyle = null;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            int u6 = u1.a.u(C);
            if (u6 != 2) {
                if (u6 != 3) {
                    if (u6 != 4) {
                        if (u6 != 5) {
                            if (u6 != 6) {
                                u1.a.L(parcel, C);
                            } else {
                                stampStyle = (StampStyle) u1.a.n(parcel, C, StampStyle.CREATOR);
                            }
                        } else {
                            z6 = u1.a.v(parcel, C);
                        }
                    } else {
                        i7 = u1.a.E(parcel, C);
                    }
                } else {
                    i6 = u1.a.E(parcel, C);
                }
            } else {
                f6 = u1.a.A(parcel, C);
            }
        }
        u1.a.t(parcel, M);
        return new StrokeStyle(f6, i6, i7, z6, stampStyle);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new StrokeStyle[i6];
    }
}
