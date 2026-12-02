package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class ga implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        String str = "";
        String str2 = str;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        Boolean bool = null;
        ArrayList arrayList = null;
        String str10 = null;
        String str11 = null;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        boolean z6 = true;
        boolean z7 = true;
        boolean z8 = false;
        int i6 = 0;
        boolean z9 = false;
        long j11 = -2147483648L;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 2:
                    str3 = u1.a.o(parcel, C);
                    break;
                case 3:
                    str4 = u1.a.o(parcel, C);
                    break;
                case 4:
                    str5 = u1.a.o(parcel, C);
                    break;
                case 5:
                    str6 = u1.a.o(parcel, C);
                    break;
                case 6:
                    j6 = u1.a.H(parcel, C);
                    break;
                case 7:
                    j7 = u1.a.H(parcel, C);
                    break;
                case 8:
                    str7 = u1.a.o(parcel, C);
                    break;
                case 9:
                    z6 = u1.a.v(parcel, C);
                    break;
                case 10:
                    z8 = u1.a.v(parcel, C);
                    break;
                case 11:
                    j11 = u1.a.H(parcel, C);
                    break;
                case 12:
                    str8 = u1.a.o(parcel, C);
                    break;
                case 13:
                    j8 = u1.a.H(parcel, C);
                    break;
                case 14:
                    j9 = u1.a.H(parcel, C);
                    break;
                case 15:
                    i6 = u1.a.E(parcel, C);
                    break;
                case 16:
                    z7 = u1.a.v(parcel, C);
                    break;
                case 17:
                case 20:
                default:
                    u1.a.L(parcel, C);
                    break;
                case 18:
                    z9 = u1.a.v(parcel, C);
                    break;
                case 19:
                    str9 = u1.a.o(parcel, C);
                    break;
                case 21:
                    bool = u1.a.w(parcel, C);
                    break;
                case 22:
                    j10 = u1.a.H(parcel, C);
                    break;
                case 23:
                    arrayList = u1.a.q(parcel, C);
                    break;
                case 24:
                    str10 = u1.a.o(parcel, C);
                    break;
                case 25:
                    str = u1.a.o(parcel, C);
                    break;
                case 26:
                    str2 = u1.a.o(parcel, C);
                    break;
                case 27:
                    str11 = u1.a.o(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new zzq(str3, str4, str5, str6, j6, j7, str7, z6, z8, j11, str8, j8, j9, i6, z7, z9, str9, bool, j10, arrayList, str10, str, str2, str11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new zzq[i6];
    }
}
