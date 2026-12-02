package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        int i6 = 0;
        boolean z6 = false;
        boolean z7 = false;
        IBinder iBinder = null;
        ConnectionResult connectionResult = null;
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
                                z7 = u1.a.v(parcel, C);
                            }
                        } else {
                            z6 = u1.a.v(parcel, C);
                        }
                    } else {
                        connectionResult = (ConnectionResult) u1.a.n(parcel, C, ConnectionResult.CREATOR);
                    }
                } else {
                    iBinder = u1.a.D(parcel, C);
                }
            } else {
                i6 = u1.a.E(parcel, C);
            }
        }
        u1.a.t(parcel, M);
        return new zav(i6, iBinder, connectionResult, z6, z7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new zav[i6];
    }
}
