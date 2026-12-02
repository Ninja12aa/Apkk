package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.internal.location.zzd;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        WorkSource workSource = new WorkSource();
        long j6 = Long.MAX_VALUE;
        long j7 = Long.MAX_VALUE;
        int i6 = 0;
        boolean z6 = false;
        int i7 = 0;
        int i8 = 102;
        String str = null;
        zzd zzdVar = null;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 1:
                    j6 = u1.a.H(parcel, C);
                    break;
                case 2:
                    i6 = u1.a.E(parcel, C);
                    break;
                case 3:
                    i8 = u1.a.E(parcel, C);
                    break;
                case 4:
                    j7 = u1.a.H(parcel, C);
                    break;
                case 5:
                    z6 = u1.a.v(parcel, C);
                    break;
                case 6:
                    workSource = (WorkSource) u1.a.n(parcel, C, WorkSource.CREATOR);
                    break;
                case 7:
                    i7 = u1.a.E(parcel, C);
                    break;
                case 8:
                    str = u1.a.o(parcel, C);
                    break;
                case 9:
                    zzdVar = (zzd) u1.a.n(parcel, C, zzd.CREATOR);
                    break;
                default:
                    u1.a.L(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new CurrentLocationRequest(j6, i6, i8, j7, z6, i7, str, workSource, zzdVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new CurrentLocationRequest[i6];
    }
}
