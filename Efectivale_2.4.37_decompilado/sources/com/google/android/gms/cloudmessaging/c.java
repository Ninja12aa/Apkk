package com.google.android.gms.cloudmessaging;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        Intent intent = null;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            if (u1.a.u(C) != 1) {
                u1.a.L(parcel, C);
            } else {
                intent = (Intent) u1.a.n(parcel, C, Intent.CREATOR);
            }
        }
        u1.a.t(parcel, M);
        return new CloudMessage(intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i6) {
        return new CloudMessage[i6];
    }
}
