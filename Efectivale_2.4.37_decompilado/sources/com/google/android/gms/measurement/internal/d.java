package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        String str = null;
        String str2 = null;
        zzlc zzlcVar = null;
        String str3 = null;
        zzaw zzawVar = null;
        zzaw zzawVar2 = null;
        zzaw zzawVar3 = null;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        boolean z6 = false;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 2:
                    str = u1.a.o(parcel, C);
                    break;
                case 3:
                    str2 = u1.a.o(parcel, C);
                    break;
                case 4:
                    zzlcVar = (zzlc) u1.a.n(parcel, C, zzlc.CREATOR);
                    break;
                case 5:
                    j6 = u1.a.H(parcel, C);
                    break;
                case 6:
                    z6 = u1.a.v(parcel, C);
                    break;
                case 7:
                    str3 = u1.a.o(parcel, C);
                    break;
                case 8:
                    zzawVar = (zzaw) u1.a.n(parcel, C, zzaw.CREATOR);
                    break;
                case 9:
                    j7 = u1.a.H(parcel, C);
                    break;
                case 10:
                    zzawVar2 = (zzaw) u1.a.n(parcel, C, zzaw.CREATOR);
                    break;
                case 11:
                    j8 = u1.a.H(parcel, C);
                    break;
                case 12:
                    zzawVar3 = (zzaw) u1.a.n(parcel, C, zzaw.CREATOR);
                    break;
                default:
                    u1.a.L(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new zzac(str, str2, zzlcVar, j6, z6, str3, zzawVar, j7, zzawVar2, j8, zzawVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new zzac[i6];
    }
}
