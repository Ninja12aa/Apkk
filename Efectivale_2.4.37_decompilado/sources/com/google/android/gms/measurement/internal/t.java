package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        Bundle bundle = null;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            if (u1.a.u(C) != 2) {
                u1.a.L(parcel, C);
            } else {
                bundle = u1.a.f(parcel, C);
            }
        }
        u1.a.t(parcel, M);
        return new zzau(bundle);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new zzau[i6];
    }
}
