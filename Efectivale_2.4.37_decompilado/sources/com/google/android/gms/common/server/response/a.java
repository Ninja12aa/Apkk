package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.server.response.FastJsonResponse;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        String str = null;
        String str2 = null;
        zaa zaaVar = null;
        int i6 = 0;
        int i7 = 0;
        boolean z6 = false;
        int i8 = 0;
        boolean z7 = false;
        int i9 = 0;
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
                    z6 = u1.a.v(parcel, C);
                    break;
                case 4:
                    i8 = u1.a.E(parcel, C);
                    break;
                case 5:
                    z7 = u1.a.v(parcel, C);
                    break;
                case 6:
                    str = u1.a.o(parcel, C);
                    break;
                case 7:
                    i9 = u1.a.E(parcel, C);
                    break;
                case 8:
                    str2 = u1.a.o(parcel, C);
                    break;
                case 9:
                    zaaVar = (zaa) u1.a.n(parcel, C, zaa.CREATOR);
                    break;
                default:
                    u1.a.L(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new FastJsonResponse.Field(i6, i7, z6, i8, z7, str, i9, str2, zaaVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new FastJsonResponse.Field[i6];
    }
}
