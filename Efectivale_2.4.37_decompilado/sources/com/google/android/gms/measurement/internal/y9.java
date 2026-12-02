package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class y9 implements Parcelable.Creator {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(zzlc zzlcVar, Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, zzlcVar.f8904b);
        u1.b.v(parcel, 2, zzlcVar.f8905e, false);
        u1.b.q(parcel, 3, zzlcVar.f8906f);
        u1.b.r(parcel, 4, zzlcVar.f8907g, false);
        u1.b.k(parcel, 5, null, false);
        u1.b.v(parcel, 6, zzlcVar.f8908h, false);
        u1.b.v(parcel, 7, zzlcVar.f8909i, false);
        u1.b.i(parcel, 8, zzlcVar.f8910j, false);
        u1.b.b(parcel, a7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        int i6 = 0;
        String str = null;
        Long l6 = null;
        Float f6 = null;
        String str2 = null;
        String str3 = null;
        Double d6 = null;
        long j6 = 0;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 1:
                    i6 = u1.a.E(parcel, C);
                    break;
                case 2:
                    str = u1.a.o(parcel, C);
                    break;
                case 3:
                    j6 = u1.a.H(parcel, C);
                    break;
                case 4:
                    l6 = u1.a.I(parcel, C);
                    break;
                case 5:
                    f6 = u1.a.B(parcel, C);
                    break;
                case 6:
                    str2 = u1.a.o(parcel, C);
                    break;
                case 7:
                    str3 = u1.a.o(parcel, C);
                    break;
                case 8:
                    d6 = u1.a.z(parcel, C);
                    break;
                default:
                    u1.a.L(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new zzlc(i6, str, j6, l6, f6, str2, str3, d6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new zzlc[i6];
    }
}
