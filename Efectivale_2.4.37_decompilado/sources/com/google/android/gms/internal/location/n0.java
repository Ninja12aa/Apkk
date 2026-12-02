package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        List j6 = j0.j();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        zzd zzdVar = null;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 1:
                    i6 = u1.a.E(parcel, C);
                    break;
                case 2:
                    i7 = u1.a.E(parcel, C);
                    break;
                case 3:
                    str = u1.a.o(parcel, C);
                    break;
                case 4:
                    str2 = u1.a.o(parcel, C);
                    break;
                case 5:
                    i8 = u1.a.E(parcel, C);
                    break;
                case 6:
                    str3 = u1.a.o(parcel, C);
                    break;
                case 7:
                    zzdVar = (zzd) u1.a.n(parcel, C, zzd.CREATOR);
                    break;
                case 8:
                    j6 = u1.a.s(parcel, C, Feature.CREATOR);
                    break;
                default:
                    u1.a.L(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new zzd(i6, i7, str, str2, str3, i8, j6, zzdVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new zzd[i6];
    }
}
