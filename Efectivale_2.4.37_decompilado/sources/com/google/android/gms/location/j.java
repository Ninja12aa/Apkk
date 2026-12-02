package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.internal.location.zzd;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        WorkSource workSource = new WorkSource();
        int i6 = 102;
        long j6 = 3600000;
        long j7 = 600000;
        long j8 = 0;
        long j9 = Long.MAX_VALUE;
        long j10 = Long.MAX_VALUE;
        int i7 = Integer.MAX_VALUE;
        float f6 = 0.0f;
        boolean z6 = false;
        int i8 = 0;
        int i9 = 0;
        boolean z7 = false;
        long j11 = -1;
        String str = null;
        zzd zzdVar = null;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 1:
                    i6 = u1.a.E(parcel, C);
                    break;
                case 2:
                    j6 = u1.a.H(parcel, C);
                    break;
                case 3:
                    j7 = u1.a.H(parcel, C);
                    break;
                case 4:
                default:
                    u1.a.L(parcel, C);
                    break;
                case 5:
                    j9 = u1.a.H(parcel, C);
                    break;
                case 6:
                    i7 = u1.a.E(parcel, C);
                    break;
                case 7:
                    f6 = u1.a.A(parcel, C);
                    break;
                case 8:
                    j8 = u1.a.H(parcel, C);
                    break;
                case 9:
                    z6 = u1.a.v(parcel, C);
                    break;
                case 10:
                    j10 = u1.a.H(parcel, C);
                    break;
                case 11:
                    j11 = u1.a.H(parcel, C);
                    break;
                case 12:
                    i8 = u1.a.E(parcel, C);
                    break;
                case 13:
                    i9 = u1.a.E(parcel, C);
                    break;
                case 14:
                    str = u1.a.o(parcel, C);
                    break;
                case 15:
                    z7 = u1.a.v(parcel, C);
                    break;
                case 16:
                    workSource = (WorkSource) u1.a.n(parcel, C, WorkSource.CREATOR);
                    break;
                case 17:
                    zzdVar = (zzd) u1.a.n(parcel, C, zzd.CREATOR);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new LocationRequest(i6, j6, j7, j8, j9, j10, i7, f6, z6, j11, i8, i9, str, z7, workSource, zzdVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new LocationRequest[i6];
    }
}
