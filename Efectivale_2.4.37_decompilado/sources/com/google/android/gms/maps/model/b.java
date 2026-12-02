package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        IBinder iBinder = null;
        boolean z6 = false;
        float f6 = 0.0f;
        float f7 = 0.0f;
        boolean z7 = true;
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
                                f7 = u1.a.A(parcel, C);
                            }
                        } else {
                            z7 = u1.a.v(parcel, C);
                        }
                    } else {
                        f6 = u1.a.A(parcel, C);
                    }
                } else {
                    z6 = u1.a.v(parcel, C);
                }
            } else {
                iBinder = u1.a.D(parcel, C);
            }
        }
        u1.a.t(parcel, M);
        return new TileOverlayOptions(iBinder, z6, f6, z7, f7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new TileOverlayOptions[i6];
    }
}
