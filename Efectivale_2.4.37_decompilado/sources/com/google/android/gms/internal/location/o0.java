package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class o0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        Status status = null;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            if (u1.a.u(C) != 1) {
                u1.a.L(parcel, C);
            } else {
                status = (Status) u1.a.n(parcel, C, Status.CREATOR);
            }
        }
        u1.a.t(parcel, M);
        return new zzg(status);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new zzg[i6];
    }
}
