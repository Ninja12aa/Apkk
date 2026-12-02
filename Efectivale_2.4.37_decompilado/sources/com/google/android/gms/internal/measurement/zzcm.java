package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzcm implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        long j6 = 0;
        long j7 = 0;
        boolean z6 = false;
        String str = null;
        String str2 = null;
        String str3 = null;
        Bundle bundle = null;
        String str4 = null;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 1:
                    j6 = u1.a.H(parcel, C);
                    break;
                case 2:
                    j7 = u1.a.H(parcel, C);
                    break;
                case 3:
                    z6 = u1.a.v(parcel, C);
                    break;
                case 4:
                    str = u1.a.o(parcel, C);
                    break;
                case 5:
                    str2 = u1.a.o(parcel, C);
                    break;
                case 6:
                    str3 = u1.a.o(parcel, C);
                    break;
                case 7:
                    bundle = u1.a.f(parcel, C);
                    break;
                case 8:
                    str4 = u1.a.o(parcel, C);
                    break;
                default:
                    u1.a.L(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new zzcl(j6, j7, z6, str, str2, str3, bundle, str4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new zzcl[i6];
    }
}
