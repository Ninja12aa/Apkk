package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        long j6 = 0;
        long j7 = 0;
        boolean z6 = false;
        boolean z7 = false;
        WorkSource workSource = null;
        String str = null;
        int[] iArr = null;
        String str2 = null;
        String str3 = null;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 1:
                    j6 = u1.a.H(parcel, C);
                    break;
                case 2:
                    z6 = u1.a.v(parcel, C);
                    break;
                case 3:
                    workSource = (WorkSource) u1.a.n(parcel, C, WorkSource.CREATOR);
                    break;
                case 4:
                    str = u1.a.o(parcel, C);
                    break;
                case 5:
                    iArr = u1.a.j(parcel, C);
                    break;
                case 6:
                    z7 = u1.a.v(parcel, C);
                    break;
                case 7:
                    str2 = u1.a.o(parcel, C);
                    break;
                case 8:
                    j7 = u1.a.H(parcel, C);
                    break;
                case 9:
                    str3 = u1.a.o(parcel, C);
                    break;
                default:
                    u1.a.L(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new zzb(j6, z6, workSource, str, iArr, z7, str2, j7, str3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new zzb[i6];
    }
}
