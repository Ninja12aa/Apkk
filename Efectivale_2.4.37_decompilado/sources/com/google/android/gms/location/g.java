package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.location.zzdh;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        String str = "";
        ArrayList arrayList = null;
        int i6 = 0;
        String str2 = null;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            int u6 = u1.a.u(C);
            if (u6 != 1) {
                if (u6 != 2) {
                    if (u6 != 3) {
                        if (u6 != 4) {
                            u1.a.L(parcel, C);
                        } else {
                            str2 = u1.a.o(parcel, C);
                        }
                    } else {
                        str = u1.a.o(parcel, C);
                    }
                } else {
                    i6 = u1.a.E(parcel, C);
                }
            } else {
                arrayList = u1.a.s(parcel, C, zzdh.CREATOR);
            }
        }
        u1.a.t(parcel, M);
        return new GeofencingRequest(arrayList, i6, str, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new GeofencingRequest[i6];
    }
}
