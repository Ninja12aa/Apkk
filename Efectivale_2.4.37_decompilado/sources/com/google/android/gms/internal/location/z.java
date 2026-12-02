package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        String str = null;
        int i6 = 0;
        short s6 = 0;
        int i7 = 0;
        double d6 = 0.0d;
        double d7 = 0.0d;
        float f6 = 0.0f;
        long j6 = 0;
        int i8 = -1;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 1:
                    str = u1.a.o(parcel, C);
                    break;
                case 2:
                    j6 = u1.a.H(parcel, C);
                    break;
                case 3:
                    s6 = u1.a.J(parcel, C);
                    break;
                case 4:
                    d6 = u1.a.y(parcel, C);
                    break;
                case 5:
                    d7 = u1.a.y(parcel, C);
                    break;
                case 6:
                    f6 = u1.a.A(parcel, C);
                    break;
                case 7:
                    i6 = u1.a.E(parcel, C);
                    break;
                case 8:
                    i7 = u1.a.E(parcel, C);
                    break;
                case 9:
                    i8 = u1.a.E(parcel, C);
                    break;
                default:
                    u1.a.L(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new zzdh(str, i6, s6, d6, d7, f6, j6, i7, i8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new zzdh[i6];
    }
}
