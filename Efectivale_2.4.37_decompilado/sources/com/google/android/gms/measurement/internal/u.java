package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class u implements Parcelable.Creator {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(zzaw zzawVar, Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.v(parcel, 2, zzawVar.f8900b, false);
        u1.b.t(parcel, 3, zzawVar.f8901e, i6, false);
        u1.b.v(parcel, 4, zzawVar.f8902f, false);
        u1.b.q(parcel, 5, zzawVar.f8903g);
        u1.b.b(parcel, a7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        String str = null;
        zzau zzauVar = null;
        String str2 = null;
        long j6 = 0;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            int u6 = u1.a.u(C);
            if (u6 != 2) {
                if (u6 != 3) {
                    if (u6 != 4) {
                        if (u6 != 5) {
                            u1.a.L(parcel, C);
                        } else {
                            j6 = u1.a.H(parcel, C);
                        }
                    } else {
                        str2 = u1.a.o(parcel, C);
                    }
                } else {
                    zzauVar = (zzau) u1.a.n(parcel, C, zzau.CREATOR);
                }
            } else {
                str = u1.a.o(parcel, C);
            }
        }
        u1.a.t(parcel, M);
        return new zzaw(str, zzauVar, str2, j6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new zzaw[i6];
    }
}
